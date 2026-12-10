# SkyBlock Translator

Read Hypixel SkyBlock chat, NPC dialogue, and item descriptions in your language. SkyBlock Translator is a client-side Fabric mod.

[Download on Modrinth](https://modrinth.com/mod/skyblock-translator/versions) · [GitHub Releases](https://github.com/fridorin/Skyblock-Translator-Mod/releases) · [Report an issue](https://github.com/fridorin/Skyblock-Translator-Mod/issues)

[![English](https://img.shields.io/badge/English-30363d?style=flat-square)](README.md) [![Русский](https://img.shields.io/badge/%D0%A0%D1%83%D1%81%D1%81%D0%BA%D0%B8%D0%B9-30363d?style=flat-square)](README_ru.md) [![Français](https://img.shields.io/badge/Fran%C3%A7ais-30363d?style=flat-square)](README_fr.md)

[Installation](#installation) · [Features](#features) · [Commands](#commands) · [Providers](#providers) · [Dictionaries](#dictionaries) · [Troubleshooting](#troubleshooting) · [Building](#building) · [Publishing](#publishing)

<a id="installation"></a>
## Installation and supported versions

Install [Fabric Loader](https://fabricmc.net/use/installer/) **0.19.5 or newer**. Download the translator JAR for your exact Minecraft target from [Modrinth](https://modrinth.com/mod/skyblock-translator/versions) or [GitHub Releases](https://github.com/fridorin/Skyblock-Translator-Mod/releases/latest), then place it in `.minecraft/mods`.

Install [Fabric API](https://modrinth.com/mod/fabric-api) and [YetAnotherConfigLib (YACL)](https://modrinth.com/mod/yacl) for the same Minecraft version. [Mod Menu](https://modrinth.com/mod/modmenu) is optional. Install everything in your client’s Minecraft instance.

| Minecraft | Java | Fabric API ≥ | YACL ≥ |
| --- | --- | --- | --- |
| 1.21.11 | 21 | 0.141.7 | 3.8.2 |
| 26.1.2 | 25 | 0.155.4 | 3.9.12 |
| 26.2 | 25 | 0.161.1 | 3.9.12 |
| 26.3 | 25 | 0.169.0 | 3.9.12 |
| 26.4 | 25 | [0.169.3](https://modrinth.com/mod/fabric-api/version/QTMtwM7B) | [3.9.12](https://modrinth.com/mod/yacl/version/f3Fh91cl) |

Minecraft 26.4 requires Fabric Loader **0.20.0 or newer**.

Choose dependency files labeled for your Minecraft version. The table shows the minimum library versions for SkyBlock Translator 1.4.0.

<a id="features"></a>
## Features and settings

- Translate incoming chat, NPC dialogue, item names and lore, inventory titles, entity names, the tab list, and the optional scoreboard.
- Russian and French dictionaries are bundled for offline matches. Other phrases and languages use the selected online provider. The language menu offers 30 languages; provider availability varies.
- Exact user dictionary entries take priority over the downloaded dictionary. Patterns cover common stats and changing numbers.
- Chat modes: `SEPARATE_LINE`, `APPEND`, `INLINE`, `REPLACE`. Click, hover and Shift-click insertion stay on the original text. In `REPLACE`, interactive originals stay visible alongside the translation.
- Hold Shift to bypass new translations when `Disable on Shift` is enabled. This does not retroactively restore already translated chat history.
- Open settings with **K**, `/translator`, or Mod Menu. The toggle hotkey is unassigned until configured. The default target language is Russian.
- `Only on Hypixel` is enabled by default. Disable it deliberately if you want to test in singleplayer or on another server.
- Item names, enchantments, ability names/descriptions and rarity have separate switches. Description detection follows standard blank-line-separated lore sections; custom layouts may differ.
- With outgoing translation enabled, an attempted non-English message becomes an editable English draft. Review it and press **Send**. Use `/translator draft` to reopen a pending draft. Drafts are limited to one per connection, and commands beginning with `/` are sent normally.

Item-name translation can make Auction House/Bazaar searches less convenient. Disable it if you need the original names. Online requests can fail or be rate-limited; offline dictionary matches remain available.

<a id="commands"></a>
## Commands

The Russian alias is `/переводчик`.

| Command | Effect |
| --- | --- |
| `/translator` | Open settings. |
| `/translator toggle chat` | Toggle incoming chat translation. |
| `/translator toggle tooltips` | Toggle item lore translation. |
| `/translator toggle titles` | Toggle inventory titles. |
| `/translator toggle scoreboard` | Toggle scoreboard translation. |
| `/translator toggle npc` | Toggle NPC dialogue. |
| `/translator toggle outgoing` | Toggle outgoing chat translation. |
| `/translator setlang fr` | Set the target language, reload dictionaries and caches. `en` disables translation. |
| `/translator setprovider GOOGLE_FREE` | Select `GOOGLE_FREE`, `DEEPL_FREE` or `YANDEX`. |
| `/translator add Strength = Сила` | Save a custom translation. |
| `/translator lookup Strength` | Look up an exact dictionary entry and its source. |
| `/translator clear-cache` | Clear the translation cache and rendered component cache. |
| `/translator reload` | Reload config, target-language dictionary and user dictionary. |
| `/translator copy-hand` | Copy a JSON template for the held item's original tooltip. |
| `/translator update` | Download the target-language dictionary from GitHub. Only Russian and French are provided in this repository. |
| `/translator test` | Test the selected provider directly with a sample message. |
| `/translator status` | Show language, provider, dictionary state, pending requests and the last error category. |
| `/translator draft` | Reopen the editable outgoing chat draft. |

<a id="providers"></a>
## Providers and privacy

- `GOOGLE_FREE`: keyless Google translation endpoint. It has no availability guarantee and may throttle requests.
- `DEEPL_FREE`: enter a DeepL API Free key in settings. See [DeepL authentication](https://developers.deepl.com/docs/getting-started/auth).
- `YANDEX`: enter a Yandex Cloud API key with Translate permissions. See [Yandex authentication](https://yandex.cloud/en/docs/translate/api-ref/authentication).

Local-only mode uses bundled, downloaded and user dictionaries already on the computer. It pauses online requests, provider tests and dictionary downloads. In online mode, configure network access separately for chat, NPCs, tooltips and world text. Google fallback after a network error or HTTP 5xx is opt-in. Missing keys, authentication failures, quota and rate limits are reported by the selected provider. A new configuration starts with translation of direct messages and outgoing chat disabled. Existing saved settings are preserved. Detected player names, commands and numbers may be masked in the translation pipeline, so treat text sent for translation as potentially identifiable. Keep the local file containing your API key out of bug reports.

The mod operates on the client, but outgoing translation sends ordinary chat messages. No guarantee of server approval or protection from bans is implied. Check [Hypixel's modification rules](https://support.hypixel.net/hc/en-us/articles/6472550754962-Hypixel-Allowed-Modifications).

<a id="dictionaries"></a>
## Dictionaries and configuration

Files are stored under `.minecraft/config/skyblock_translator/`:

- `config.json`: feature switches, target language and provider credentials.
- `user_dictionary.json`: custom translations shared by your selected target languages. Use translations appropriate for the current language.
- `dictionary_ru.json` / `dictionary_fr.json`: the latest downloaded dictionary snapshots. Each successful update replaces its snapshot. The bundled dictionary is used when no valid snapshot exists. Put personal overrides in `user_dictionary.json`. Blank values are ignored.
- `cache_v3_<language>.json`: case-sensitive online cache scoped by requested provider and channel. Direct results expire after seven days and Google fallback results after one minute. Disabling disk storage for chat and NPCs removes those records from all v2 and v3 language caches. Earlier formats are excluded from lookups.

User dictionary diagnostics in settings show the local match, its source and invalid regular-expression replacements. DeepL and Yandex have separate API keys. A legacy key is assigned to the previously selected paid provider when that provider has no key already. A key with no known owner is retained as unassigned and stays out of requests.

Example user dictionary:

```json
{
  "strength": "Сила",
  "r:health: \\+(\\d+)": "Здоровье: +$1"
}
```

`r:` keys are Java regular expressions; replacement groups use `$1`, `$2`, etc. JSON requires escaped backslashes. Invalid patterns/replacement references are skipped. Run `/translator reload` after editing. Contribute global entries through [GitHub pull requests](https://github.com/fridorin/Skyblock-Translator-Mod/pulls); the downloadable and bundled dictionaries must stay identical.

<a id="troubleshooting"></a>
## Troubleshooting

If settings or translations seem wrong, check the target language, feature switches, Shift state and `Only on Hypixel`, then run `/translator reload`. Clear old API translations with `/translator clear-cache`. Use `/translator test` to check the currently selected provider and its credentials.

For startup crashes, use the JAR and dependencies matching your Minecraft version. The scoreboard startup crash in 1.2.0 was fixed in 1.2.1. Update to 1.4.0 for the current compatibility fixes. Attach the Minecraft version, mod/dependency versions and a sanitized crash report to [a new issue](https://github.com/fridorin/Skyblock-Translator-Mod/issues/new).

<a id="building"></a>
## Build and test

Use JDK 25 to run Gradle; Java toolchains provision Java 21 for Minecraft 1.21.11. The Gradle wrapper and dependency downloads require internet access.

```sh
./gradlew :1.21.11:build :26.1.2:build :26.2:build :26.3:build :26.4:build
./gradlew :26.4:runClient
python scripts/check_project.py
python scripts/check_jars.py
python scripts/check_project.py --online
```

The source build uses the dependency versions in `stonecutter.properties.toml`. Run the Python checks with Python 3.11 or newer.

On Windows use `gradlew.bat` instead of `./gradlew`. JARs are written to `versions/<minecraft>/build/libs/`; release files exclude sources/dev JARs. Stonecutter version branches share `src/main`; do not edit generated sources under `versions/*/build`.

<a id="publishing"></a>
## Release maintenance

Set the new version in [stonecutter.properties.toml](stonecutter.properties.toml) and add English release notes in `release-notes/v<version>.md`. When those changes reach `main`, [GitHub Actions](https://github.com/fridorin/Skyblock-Translator-Mod/actions) builds and tests every Minecraft target, then creates the matching tag and GitHub Release with the changelog, JARs and SHA-256 checksums. The same run publishes each verified JAR to Modrinth with the changelog and updates the project description. A version already assigned to an earlier commit is skipped.

Store the Modrinth token as the repository secret `MODRINTH_TOKEN`. Publishing needs `Create versions`; syncing the public description also needs `Write projects`. Never commit the token. The workflow reads [modrinth_description.md](modrinth_description.md) for the public project description.

Licensed under [MIT](LICENSE). See [1.4.0 release notes](release-notes/v1.4.0.md).
