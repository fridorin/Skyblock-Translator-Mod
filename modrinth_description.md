# SkyBlock Translator

Follow quests, compare gear and keep up with party chat in your language. SkyBlock Translator is a client-side Fabric mod for Hypixel SkyBlock. You can translate item descriptions while keeping the original English names for Auction House searches.

## What you can translate

- **Chat and quests** — Choose which channels to translate, including party, guild, co-op and NPC dialogue. Show translations below the original, in parentheses or in place of plain messages. Clickable originals stay available.
- **Items and menus** — Translate inventory titles, item lore, rarity, enchantments and abilities. Hold **Shift** to see an item’s original tooltip.
- **World and HUD** — Toggle mob names, NPC names, holograms, the Tab list and the scoreboard separately. Filters let you skip damage numbers, cooldowns and Bazaar prices.
- **Outgoing messages** — Turn on English drafts to review and edit your translation before sending it. Private message translation and outgoing drafts are off by default.

## Getting started

**Version 1.5.0** supports Minecraft 1.21.11, 26.1.2, 26.2, 26.3, 26.4 and 26.4.1 on Fabric.

1. Install [Fabric Loader](https://fabricmc.net/use/installer/), [Fabric API](https://modrinth.com/mod/fabric-api) and [YetAnotherConfigLib](https://modrinth.com/mod/yacl) for your Minecraft version.
2. Place the matching SkyBlock Translator JAR in your instance’s `mods` folder.
3. Press **K** or run `/translator`. Under **Translation**, select your language and save. The default is Russian.

## Online and offline translation

The mod checks its dictionaries first. Russian, French and Vietnamese dictionaries are included. Save personal corrections in **Cache & Info** or suggest a change on GitHub. Dictionary updates preserve your edits.

**By default, Google Free receives text missing from the dictionaries.** You can restrict access separately for chat, NPCs, tooltips and world text. Other providers include DeepL, Microsoft Translator, Yandex Cloud, Google Cloud, MyMemory, LibreTranslate, OpenAI, Gemini and DeepSeek. Some require an API key and may charge for usage.

For dictionaries alone, enable **Block internet requests**. For **experimental offline translation**, download a language pair under **Translation** before blocking requests, then select **Bergamot**. The download prompt shows the total size. English to Russian takes about 20.8 MB. No separate software is needed. English drafts require the reverse model.

[Full guide and commands](https://github.com/fridorin/Skyblock-Translator-Mod/blob/main/README.md) · [Changelog](https://github.com/fridorin/Skyblock-Translator-Mod/blob/main/release-notes/v1.5.0.md) · [Report a bug](https://github.com/fridorin/Skyblock-Translator-Mod/issues) · [Hypixel rules](https://support.hypixel.net/hc/en-us/articles/6472550754962-Hypixel-Allowed-Modifications)

*Generative AI assisted with code, tests, dictionary entries and documentation. Offline translation uses Mozilla’s neural models.*
