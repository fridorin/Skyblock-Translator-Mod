<h1 align="center">SkyBlock Translator</h1>

<p align="center">
  <a href="https://modrinth.com/mod/skyblock-translator/versions"><img alt="Modrinth" src="https://img.shields.io/modrinth/dt/IryQN0Fj?label=Modrinth&amp;color=16a34a"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/releases/latest"><img alt="Release" src="https://img.shields.io/github/v/release/fridorin/Skyblock-Translator-Mod"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/actions/workflows/release.yml"><img alt="Build" src="https://img.shields.io/github/actions/workflow/status/fridorin/Skyblock-Translator-Mod/release.yml?branch=main&amp;label=build"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/graphs/contributors"><img alt="Contributors" src="https://img.shields.io/github/contributors/fridorin/Skyblock-Translator-Mod"></a><br>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/issues"><img alt="Issues" src="https://img.shields.io/github/issues/fridorin/Skyblock-Translator-Mod"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/badge/license-MIT-2563eb"></a>
  <a href="https://fabricmc.net/use/installer/"><img alt="Fabric" src="https://img.shields.io/badge/loader-Fabric-c9ad7b"></a>
</p>

<p align="center">
  <a href="README.md">English</a> · <a href="README_ru.md">Русский</a> · <a href="README_fr.md">Français</a> · <a href="README_vi.md">Tiếng Việt</a>
</p>

SkyBlock Translator is a client-side Fabric mod for Hypixel SkyBlock. Read quest dialogue, compare items and follow party chat in your language. Keep the English names you use to search the Auction House and translate only the descriptions. No server installation is needed.

**[Download · Modrinth](https://modrinth.com/mod/skyblock-translator/versions)** · [GitHub Releases](https://github.com/fridorin/Skyblock-Translator-Mod/releases) · [1.5.0](release-notes/v1.5.0.md) · [MIT](LICENSE)

[Features](#features) · [Installation](#install) · [Settings](#settings) · [Commands](#commands) · [Translation & privacy](#privacy) · [Dictionaries](#dictionaries) · [Troubleshooting](#help) · [Development](#development)

**First launch** — Russian is selected by default. Google Free receives text missing from the dictionaries. For offline play, open **K → Translation** and block internet requests.

<a id="features"></a>

## Features

| In game | What you can translate |
| --- | --- |
| Chat | Public, party, guild, officer, co-op and system messages. Private messages are off by default. |
| Quests and world | NPC dialogue in chat, NPC and mob names, floating holograms. |
| Items | Names, lore, rarity, enchantments and abilities. Names and descriptions have separate controls. |
| Interface | Inventory titles, player list (Tab) and sidebar scoreboard. The scoreboard is off by default. |
| Writing in English | Optional editable drafts for outgoing chat. You decide when to send. |

**Examples from the three bundled dictionaries**

| English | Русский | Français | Tiếng Việt |
| --- | --- | --- | --- |
| Strength | Сила | Force | Sức mạnh |
| Defense | Защита | Défense | Phòng thủ |
| Your inventory is full! | Инвентарь заполнен! | Votre inventaire est plein ! | Túi đồ của bạn đã đầy! |

<a id="install"></a>

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) **0.19.5+**. Minecraft 26.4 and 26.4.1 require **0.20.0+**.
2. Get the mod from [Modrinth](https://modrinth.com/mod/skyblock-translator/versions), plus [Fabric API](https://modrinth.com/mod/fabric-api) and [YetAnotherConfigLib](https://modrinth.com/mod/yacl) (YACL). Match all three JARs to your Minecraft version and put them in the instance’s `mods` folder. [Mod Menu](https://modrinth.com/mod/modmenu) is optional.
3. Press **K** or run `/translator`. Under **Translation**, pick your language and save. The defaults are Russian and Hypixel only.

| Minecraft | Java | Fabric API ≥ | YACL ≥ |
| --- | --- | --- | --- |
| 1.21.11 | 21 | 0.141.7 | 3.8.2 |
| 26.1.2 | 25 | 0.155.5 | 3.9.12 |
| 26.2 | 25 | 0.161.2 | 3.9.12 |
| 26.3 | 25 | 0.170.0 | 3.9.12 |
| 26.4 | 25 | 0.170.1 | 3.9.12 |
| 26.4.1 | 25 | 0.170.1 | 3.9.12 |

<a id="settings"></a>

## Settings

Settings open with **K**, via Mod Menu or with `/translator`. Settings use the Minecraft language (English, French or Russian, with English as fallback). The translation target is separate.

| Tab | What to change |
| --- | --- |
| Translation | Language, provider, API keys, model downloads, permission per category, dictionary updates and AI request limit. |
| Main | Enable the mod, restrict it to Hypixel, pause with Shift, or bind a toggle key. The toggle is unassigned initially. |
| Chat | Channels, NPC dialogue, original on hover, display mode and outgoing drafts. |
| Game World | Toggle NPC names, mob names, holograms and the Tab list independently. |
| Interface | Keep item tooltips enabled and disable item names to translate lore while keeping English search terms. Set titles and scoreboard here. |
| Filters | Skip cooldowns, damage numbers, mod prefixes, dungeon stats, Slayer alerts, lobby activity, click prompts, Bazaar/BIN prices, IDs, addresses and dates. |
| Cache & Info | Clear stored results, reload files, inspect a dictionary rule, save a correction or report a bug. |

### Chat display and controls

- Four layouts are available. Separate Line and Append Below put the translation on a new line. Inline adds parentheses. Replace Original keeps interactive originals visible. Hover over the translation to read the original when hover text is enabled.
- With Shift bypass enabled, hold **Shift** before hovering over an item to read the original. Existing chat history stays unchanged.
- Outgoing translation is off by default. Turn it on to review an editable English draft before sending. Reopen it with `/translator draft`. “Draft every message” includes English messages. Slash commands bypass translation.

<a id="commands"></a>

## Commands

The prefix is `/translator` or `/переводчик`. These commands run on the client. For `toggle`, choose one option from the row.

| Command | Effect |
| --- | --- |
| `/translator` | Open settings. |
| `/translator toggle chat`, `toggle npc`, `toggle outgoing` | Toggle incoming chat, NPC dialogue or English drafts. |
| `/translator toggle tooltips`, `toggle titles`, `toggle scoreboard` | Toggle item tooltips, inventory titles or the sidebar. |
| `/translator setlang fr` | Set the target language. Use `ru`, `fr`, `vi` or another supported code. `en` disables translation. |
| `/translator setprovider BERGAMOT` | Select a provider by ID. Enter any required key in settings. |
| `/translator lookup Strength` | Check which dictionary supplies an exact match. |
| `/translator add Strength = Force` | Save or overwrite a personal entry. |
| `/translator copy-hand` | Copy the held item’s original tooltip to the clipboard as a JSON template. |
| `/translator update` | Fetch the current shared dictionary from GitHub (`ru`, `fr`, `vi`). |
| `/translator reload` | Reread settings and dictionaries after editing files. |
| `/translator clear-cache` | Clear cached translations and rendered text. |
| `/translator draft` | Reopen the pending English draft. |
| `/translator test` | Check the selected service with a sample phrase. An online test may use quota. |
| `/translator status` | Show language, provider, dictionary size, pending work and last error. |

**Provider IDs for `setprovider`**

| Service | ID |
| --- | --- |
| Google Free / Cloud | `GOOGLE_FREE`, `GOOGLE_CLOUD` |
| DeepL API Free / Pro | `DEEPL_FREE`, `DEEPL_PRO` |
| Microsoft Translator / Yandex Cloud | `AZURE`, `YANDEX` |
| LibreTranslate / MyMemory | `LIBRETRANSLATE`, `MYMEMORY` |
| OpenAI / Gemini / DeepSeek | `OPENAI`, `GEMINI`, `DEEPSEEK` |
| Bergamot | `BERGAMOT` |

<a id="privacy"></a>

## Translation & privacy

The mod checks dictionaries first. **By default, Google Free receives unmatched text.** Under **K → Translation**, control provider access for chat, NPCs, tooltips and world text separately. For dictionaries alone, keep Google Free selected and enable **Block internet requests**. This also pauses dictionary updates.

### Offline translation · experimental

1. With internet requests allowed, pick your language and click **Download from English**. Review the total size before confirming. English → Russian uses about **20.8 MB**.
2. Download the reverse direction only if you want English drafts.
3. Select **Bergamot**, block internet requests, save and run `/translator test`.

The Mozilla catalog offers 57 targets from English and 59 sources into English. Availability varies by direction. The mod checks file sizes and SHA-256, runs inference on one background thread and unloads the model after 45 seconds of inactivity. No separate apps or runtimes are required. Long or unsupported lines may stay untranslated. To remove the downloads, close Minecraft and delete `config/skyblock_translator/bergamot/`.

### Online services

- **No key** — Google Free (unofficial, may temporarily block requests) or MyMemory (500 bytes per request). Both put text in the request URL.
- **API key** — Google Cloud, DeepL API Free / Pro, Yandex Cloud, Microsoft Translator (Azure), LibreTranslate. Use `key@region` for regional Azure resources.
- **Optional AI** — OpenAI, Gemini and DeepSeek use your own keys and may bill by token. They share a default limit of 12 requests per minute. Set a spending cap with your provider.

Keys are stored in plain text in `config.json`. Keep this file private. Google fallback is off by default and never applies to Bergamot or AI providers.

<a id="dictionaries"></a>

## Dictionaries

Open **K → Cache & Info → Check or edit a translation**. Enter the English line to see which rule matched. Enter your correction and save locally, or use `/translator add Strength = Force`.

Personal entries in `config/skyblock_translator/user_dictionary.json` take priority across all languages. Run `/translator reload` after editing the file. Russian, French and Vietnamese dictionaries update from GitHub. Updates replace downloaded copies and keep personal entries intact.

**Suggest on GitHub** opens a prefilled issue. Remove private details first. GitHub receives both fields and the language code when you open the page. You choose whether to submit it. A maintainer reviews suggestions before inclusion.

### Files and custom rules

In `config/skyblock_translator/`, `config.json` holds preferences, `dictionary_<lang>.json` is a downloaded snapshot and `cache_v3_<lang>.json` stores reusable results. Cache entries normally expire after seven days. Chat and NPC text stay off disk by default. Drafts are never written to the translation cache.

For an item with many lines, use `/translator copy-hand`, fill in the values and merge them into `user_dictionary.json`. Empty values are ignored. Here the first rule matches a name. The second uses a Java regular expression to preserve a changing number. Enable regular expressions under **Main** for `r:` rules.

```json
{
  "training sword": "Épée d’entraînement",
  "r:^Defense: (\\d+)$": "Défense : $1"
}
```

<a id="help"></a>

## Troubleshooting

| Symptom | First check |
| --- | --- |
| Nothing changes | Check `/translator status`, the Hypixel restriction, Shift and the selected language. Then test a bundled entry with `/translator lookup Strength`. |
| Only some lines translate | Check the channel, filters and provider permission. Try `/translator test`. Missing models, unsupported languages and service limits can leave the original visible. |
| A correction has no effect | Reload files, inspect the matching rule and check personal overrides before clearing the cache. |

**[Report a bug](https://github.com/fridorin/Skyblock-Translator-Mod/issues)** — Include Minecraft, mod and dependency versions, the provider, steps to reproduce and a sanitized example. Remove keys and private messages.

Check the [Hypixel rules](https://support.hypixel.net/hc/en-us/articles/6472550754962-Hypixel-Allowed-Modifications) before playing.

<a id="development"></a>

## Development

Stonecutter builds all Minecraft targets from the same [Java sources](src/main/java/ru/fridorin/translator/TranslatorModClient.java). [Mixins](src/main/java/ru/fridorin/translator/mixin/ItemStackMixin.java) intercept text in the client. [Translation services](src/main/java/ru/fridorin/translator/service/TranslationService.java) handle filters, dictionary matching, local inference and provider calls. [Screens](src/main/java/ru/fridorin/translator/gui/TranslatorConfigScreen.java) and [configuration](src/main/java/ru/fridorin/translator/config/TranslatorConfig.java) control these paths.

Build and test one target with JDK 25. On Windows replace `./gradlew` with `gradlew.bat`.

```sh
./gradlew :26.4.1:build
./gradlew :26.4.1:runClient
```

The JAR is in `versions/26.4.1/build/libs/`. See [Contributing](CONTRIBUTING.md) for all targets, dictionary checks and automatic releases. Thanks to Ngô Trung Kiên for the [Vietnamese dictionary](https://github.com/fridorin/Skyblock-Translator-Mod/pull/5).
