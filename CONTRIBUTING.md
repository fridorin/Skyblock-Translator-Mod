# Contributing to SkyBlock Translator

## Translations

For a single correction, open **K → Cache & Info → Check or edit a translation**. Include only public game text. Review the GitHub issue before submitting it.

For a dictionary pull request, edit the same entries in `dictionaries/` and `src/main/resources/assets/skyblock_translator/dictionary/`. The first copy serves updates. The second ships in the JAR. Use UTF-8 JSON with unique keys. Keep placeholders and formatting codes intact.

```json
{
  "strength": "Сила",
  "r:^You found (\\d+) coins!$": "Вы нашли $1 монет!"
}
```

Prefix Java regular expressions with `r:`. Escape backslashes in JSON. Test a matching line and a similar line that should stay unchanged. Avoid nested repetition on untrusted chat text.

## Build and verify

Use JDK 25 with a Java 21 toolchain for Minecraft 1.21.11 and Python 3.11+. On Windows use `gradlew.bat`. Edit the shared sources in `src/`. Stonecutter generates the per-version sources.

```sh
python scripts/check_project.py
./gradlew :1.21.11:build :26.1.2:build :26.2:build :26.3:build :26.4:build :26.4.1:build
python scripts/check_jars.py --collect build/release
./gradlew :26.4.1:runClient
```

Provider tests use a loopback HTTP server. For the optional inference test, set `SBT_BERGAMOT_TEST_DIR` to an installed `config/skyblock_translator/bergamot` directory containing English → Russian. Tests never download a model.

The [catalog](src/main/resources/assets/skyblock_translator/bergamot.json) pins byte count, SHA-256 and path for each [Mozilla model asset](https://firefox.settings.services.mozilla.com/v1/buckets/main/collections/translations-models/records). Keep all parts of a direction on the same release. Test new model formats in both directions before updating pins.

## Automatic releases

Update [the version matrix](stonecutter.properties.toml), the README tables, [Modrinth copy](modrinth_description.md) and `release-notes/v<version>.md` together. Pull requests run checks. A push to `main` with a new version triggers the [release workflow](.github/workflows/release.yml). It builds all targets, creates the GitHub tag and release with checksums, uploads the matching JARs to Modrinth and synchronizes the description.

Configure the repository secret `MODRINTH_TOKEN` once with **Create versions** and **Write projects**. Keep tokens, player configs and caches out of commits and issue reports.
