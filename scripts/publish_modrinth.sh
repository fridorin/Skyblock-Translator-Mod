#!/usr/bin/env bash
set -euo pipefail

api=https://api.modrinth.com/v2
project=IryQN0Fj
agent='fridorin/Skyblock-Translator-Mod (GitHub Actions)'
jar=(release_jars/*"+mc${MINECRAFT_BUILD}.jar")
if [[ ${#jar[@]} -ne 1 || ! -f "${jar[0]}" ]]; then
    echo "Expected exactly one Minecraft $MINECRAFT_BUILD release jar." >&2
    exit 1
fi
checksum=$(sha512sum "${jar[0]}")

dependencies=$(jq -n '[
    {project_id: "P7dR8mSH", dependency_type: "required"},
    {project_id: "1eAoo2KR", dependency_type: "required"},
    {project_id: "mOgUt4GM", dependency_type: "optional"}
]')
existing=$(curl --fail --silent --show-error --connect-timeout 10 --max-time 60 --retry 3 --user-agent "$agent" \
    "$api/project/$project/version?include_changelog=false" |
    jq -ce --arg version "$MODRINTH_VERSION" '
      map(select(.version_number == $version)) |
      if length <= 1 then .[0] // {}
      else error("Multiple Modrinth versions use this version number")
      end')

verify_version() {
    jq -e --arg digest "${checksum%% *}" --argjson dependencies "$dependencies" \
      --arg version "$MODRINTH_VERSION" --arg releases "$MINECRAFT_RELEASES" '
      .version_number == $version and .status == "listed" and .loaders == ["fabric"] and
      (.game_versions | sort) == ($releases | split("\n") | sort) and
      any(.files[]; .primary and .hashes.sha512 == $digest) and
      (.dependencies as $actual | all($dependencies[]; . as $expected |
        any($actual[]; .project_id == $expected.project_id
          and .dependency_type == $expected.dependency_type
          and .version_id == $expected.version_id)))' > /dev/null
}

if [[ "$existing" != '{}' ]]; then
    if ! verify_version <<< "$existing"; then
        echo "Modrinth already has $MODRINTH_VERSION with different files or metadata." >&2
        exit 1
    fi
    echo "$MODRINTH_VERSION is already published on Modrinth."
    exit 0
fi

: "${MODRINTH_TOKEN:?Missing MODRINTH_TOKEN repository secret}"
metadata=$(jq -cn --arg project "$project" --arg version "$MODRINTH_VERSION" \
    --arg name "SkyBlock Translator $RELEASE_TAG (Minecraft $MINECRAFT_BUILD)" \
    --rawfile changelog "release-notes/$RELEASE_TAG.md" --arg releases "$MINECRAFT_RELEASES" \
    --argjson dependencies "$dependencies" '{
        project_id: $project,
        name: $name,
        version_number: $version,
        changelog: $changelog,
        game_versions: ($releases | split("\n")),
        version_type: "release",
        status: "listed",
        loaders: ["fabric"],
        featured: true,
        dependencies: $dependencies,
        file_parts: ["jar"],
        primary_file: "jar"
      }')
curl --fail-with-body --silent --show-error --connect-timeout 10 --max-time 120 --user-agent "$agent" \
    --header "Authorization: $MODRINTH_TOKEN" --form-string "data=$metadata" \
    --form "jar=@${jar[0]};type=application/java-archive" "$api/version" | verify_version
echo "Published $MODRINTH_VERSION on Modrinth."
