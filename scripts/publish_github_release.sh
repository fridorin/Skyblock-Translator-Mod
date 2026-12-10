#!/usr/bin/env bash
set -euo pipefail

tag_ref="refs/tags/$RELEASE_TAG"
remote_tag_commit() {
    git ls-remote --tags origin "$tag_ref" "$tag_ref^{}" |
        awk -v ref="$tag_ref" '$2 == ref { tag=$1 } $2 == ref "^{}" { commit=$1 } END { print (commit ? commit : tag) }'
}

target=$(remote_tag_commit)
if [[ -n "$target" && "$target" != "$GITHUB_SHA" ]]; then
    echo "$RELEASE_TAG already belongs to $target. This commit reuses the same mod version."
    exit 0
fi

release=$(gh api --paginate --slurp "repos/$GITHUB_REPOSITORY/releases?per_page=100" |
    jq -ce --arg tag "$RELEASE_TAG" '
      [.[][] | select(.tag_name == $tag)] |
      if length <= 1 then .[0] // {}
      else error("Multiple releases use this tag")
      end')
if [[ "$release" == '{}' ]]; then
    gh release create "$RELEASE_TAG" --draft --target "$GITHUB_SHA" \
        --title "SkyBlock Translator $RELEASE_TAG" --notes-file "release-notes/$RELEASE_TAG.md"
    draft=true
else
    draft=$(jq -r '.draft' <<< "$release")
    if [[ -z "$target" ]]; then
        if ! jq -e --arg sha "$GITHUB_SHA" '.draft and .target_commitish == $sha' <<< "$release" > /dev/null; then
            echo "Release $RELEASE_TAG does not have a draft for $GITHUB_SHA or a matching tag." >&2
            exit 1
        fi
    fi
fi

if [[ "$draft" == true ]]; then
    gh release upload "$RELEASE_TAG" release_jars/* --clobber
fi

download=$(mktemp -d)
trap 'rm -rf -- "$download"' EXIT
gh release download "$RELEASE_TAG" --dir "$download"
diff -u <(cut -c 67- release_jars/SHA256SUMS.txt | sort) \
    <(cut -c 67- "$download/SHA256SUMS.txt" | sort)
(cd "$download" && sha256sum --strict --check SHA256SUMS.txt)

if [[ "$draft" == true ]]; then
    cmp release_jars/SHA256SUMS.txt "$download/SHA256SUMS.txt"
    gh release edit "$RELEASE_TAG" --draft=false --notes-file "release-notes/$RELEASE_TAG.md"
fi
if [[ "$(remote_tag_commit)" != "$GITHUB_SHA" ]]; then
    echo "The published tag $RELEASE_TAG does not resolve to $GITHUB_SHA." >&2
    exit 1
fi
echo 'publish=true' >> "$GITHUB_OUTPUT"
