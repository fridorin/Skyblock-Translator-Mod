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

SkyBlock Translator est un mod Fabric côté client pour Hypixel SkyBlock. Lisez les dialogues de quête, comparez les objets et suivez le chat du groupe dans votre langue. Gardez les noms anglais pour les recherches aux enchères et traduisez uniquement les descriptions. Aucune installation sur le serveur.

**[Télécharger · Modrinth](https://modrinth.com/mod/skyblock-translator/versions)** · [GitHub Releases](https://github.com/fridorin/Skyblock-Translator-Mod/releases) · [1.5.0](release-notes/v1.5.0.md) · [MIT](LICENSE)

[Fonctionnalités](#features) · [Installation](#install) · [Réglages](#settings) · [Commandes](#commands) · [Traduction et confidentialité](#privacy) · [Dictionnaires](#dictionaries) · [Dépannage](#help) · [Développement](#development)

**Premier lancement** — le russe est sélectionné par défaut. Google Free reçoit les textes absents des dictionnaires. Dans **K → Traduction**, choisissez le français et activez **Bloquer Internet** pour rester hors ligne.

<a id="features"></a>

## Fonctionnalités

| En jeu | Textes traduits |
| --- | --- |
| Chat | Messages publics, groupe, guilde, officiers, coop et annonces système. Les messages privés sont exclus par défaut. |
| Quêtes et monde | Dialogues des PNJ dans le chat, noms des PNJ et des créatures, hologrammes. |
| Objets | Nom, description, rareté, enchantements et capacités. Les noms et les descriptions se règlent séparément. |
| Interface | Titres des inventaires, liste des joueurs (Tab) et tableau des scores latéral, désactivé par défaut. |
| Répondre en anglais | Brouillons facultatifs à relire et corriger avant l’envoi. |

**Exemples des trois dictionnaires intégrés**

| English | Русский | Français | Tiếng Việt |
| --- | --- | --- | --- |
| Strength | Сила | Force | Sức mạnh |
| Defense | Защита | Défense | Phòng thủ |
| Your inventory is full! | Инвентарь заполнен! | Votre inventaire est plein ! | Túi đồ của bạn đã đầy! |

<a id="install"></a>

## Installation

1. Installez [Fabric Loader](https://fabricmc.net/use/installer/) **0.19.5+**. Pour Minecraft 26.4 et 26.4.1, il faut la version **0.20.0+**.
2. Téléchargez le mod sur [Modrinth](https://modrinth.com/mod/skyblock-translator/versions) ainsi que [Fabric API](https://modrinth.com/mod/fabric-api) et [YetAnotherConfigLib](https://modrinth.com/mod/yacl) (YACL). Choisissez les trois JAR pour la même version de Minecraft et placez-les dans le dossier `mods` du profil. [Mod Menu](https://modrinth.com/mod/modmenu) est facultatif.
3. Appuyez sur **K** ou tapez `/translator`. Dans **Traduction**, choisissez le français et enregistrez. Par défaut, la langue cible est le russe et le mod fonctionne uniquement sur Hypixel.

| Minecraft | Java | Fabric API ≥ | YACL ≥ |
| --- | --- | --- | --- |
| 1.21.11 | 21 | 0.141.7 | 3.8.2 |
| 26.1.2 | 25 | 0.155.5 | 3.9.12 |
| 26.2 | 25 | 0.161.2 | 3.9.12 |
| 26.3 | 25 | 0.170.0 | 3.9.12 |
| 26.4 | 25 | 0.170.1 | 3.9.12 |
| 26.4.1 | 25 | 0.170.1 | 3.9.12 |

<a id="settings"></a>

## Réglages

Ouvrez les réglages avec **K**, Mod Menu ou `/translator`. Les menus suivent la langue de Minecraft (français, russe ou anglais, avec repli sur l’anglais). La langue de traduction se choisit séparément.

| Onglet | Réglages |
| --- | --- |
| Traduction | Langue, service, clés API, modèles, accès par catégorie, mises à jour des dictionnaires et limite de requêtes IA. |
| Principal | Activation du mod, restriction à Hypixel, pause avec Maj et raccourcis. Le raccourci marche/arrêt est libre par défaut. |
| Chat | Canaux, dialogues des PNJ, original au survol, affichage et brouillons. |
| Monde du jeu | Activez séparément les noms des PNJ, des créatures, les hologrammes et la liste Tab. |
| Interface | Pour chercher un objet aux enchères, gardez les infobulles et désactivez la traduction des noms. Réglez aussi les titres et les scores. |
| Filtres | Ignorez les délais, dégâts, préfixes des mods, statistiques de donjon, alertes Slayer, arrivées et départs, invites à cliquer, prix Bazaar/BIN, identifiants, adresses et dates. |
| Cache et Infos | Videz le cache, rechargez les fichiers, vérifiez une règle, enregistrez une correction ou signalez un problème. |

### Affichage du chat et commandes clavier

- Quatre modes sont proposés. Ligne séparée et Ajouter en dessous placent la traduction sous le message. En ligne l’ajoute entre parenthèses. Remplacer l’original conserve les messages interactifs. Activez le texte au survol pour relire l’original.
- Si la pause par **Maj** est activée, maintenez la touche avant de survoler un objet pour lire l’original. L’historique du chat reste inchangé.
- La traduction des messages sortants est désactivée par défaut. Activez-la pour relire et modifier un brouillon anglais avant l’envoi. `/translator draft` permet de le rouvrir. Le mode « tous les messages » inclut les textes anglais. Les commandes commençant par `/` sont ignorées.

<a id="commands"></a>

## Commandes

Ces commandes s’exécutent côté client. Le préfixe `/переводчик` remplace aussi `/translator`. Après `toggle`, choisissez une seule option.

| Commande | Effet |
| --- | --- |
| `/translator` | Ouvrir les réglages. |
| `/translator toggle chat`, `toggle npc`, `toggle outgoing` | Activer ou couper le chat entrant, les dialogues des PNJ ou les brouillons. |
| `/translator toggle tooltips`, `toggle titles`, `toggle scoreboard` | Activer ou couper la traduction des infobulles, des titres ou du tableau des scores. |
| `/translator setlang fr` | Choisir la langue cible (`fr`, `ru`, `vi` ou autre code pris en charge). `en` désactive la traduction. |
| `/translator setprovider BERGAMOT` | Choisir un service par identifiant. Saisir la clé dans les réglages. |
| `/translator lookup Strength` | Vérifier la correspondance exacte et son origine. |
| `/translator add Strength = Force` | Ajouter ou remplacer une entrée personnelle. |
| `/translator copy-hand` | Copier l’infobulle originale de l’objet en main principale au format JSON. |
| `/translator update` | Télécharger le dictionnaire actif depuis GitHub (`ru`, `fr`, `vi`). |
| `/translator reload` | Relire les réglages et dictionnaires après modification. |
| `/translator clear-cache` | Effacer les traductions et les textes affichés mis en cache. |
| `/translator draft` | Rouvrir le brouillon anglais en attente. |
| `/translator test` | Tester le service avec une phrase. Un test en ligne peut consommer du quota. |
| `/translator status` | Afficher langue, service, taille du dictionnaire, file d’attente et dernière erreur. |

**Identifiants pour `setprovider`**

| Service | Identifiant |
| --- | --- |
| Google Free / Cloud | `GOOGLE_FREE`, `GOOGLE_CLOUD` |
| DeepL API Free / Pro | `DEEPL_FREE`, `DEEPL_PRO` |
| Microsoft Translator / Yandex Cloud | `AZURE`, `YANDEX` |
| LibreTranslate / MyMemory | `LIBRETRANSLATE`, `MYMEMORY` |
| OpenAI / Gemini / DeepSeek | `OPENAI`, `GEMINI`, `DEEPSEEK` |
| Bergamot | `BERGAMOT` |

<a id="privacy"></a>

## Traduction et confidentialité

Le mod consulte les dictionnaires en premier. **Par défaut, Google Free reçoit les textes inconnus.** Dans **K → Traduction**, réglez séparément l’accès au service pour le chat, les PNJ, les objets et le monde. Pour utiliser uniquement les dictionnaires, gardez Google Free et activez **Bloquer Internet**. Les mises à jour des dictionnaires seront aussi suspendues.

### Traduction hors ligne · expérimental

1. Autorisez les connexions, choisissez votre langue puis **Télécharger depuis l’anglais**. Vérifiez la taille avant de confirmer. L’anglais vers le français nécessite environ **25,9 Mo**.
2. Téléchargez le modèle inverse uniquement pour rédiger des messages en anglais.
3. Sélectionnez **Bergamot**, bloquez Internet, enregistrez et lancez `/translator test`.

Le catalogue Mozilla propose 57 langues cibles depuis l’anglais et 59 langues sources vers l’anglais. Le mod vérifie la taille et la somme SHA-256 de chaque fichier. La traduction utilise un seul fil d’exécution en arrière-plan. Le modèle est libéré après 45 secondes d’inactivité. Aucun autre logiciel à installer. Les lignes trop longues ou non reconnues peuvent rester telles quelles. Pour supprimer les modèles, fermez Minecraft et supprimez `config/skyblock_translator/bergamot/`.

### Services en ligne

- **Sans clé** — Google Free (accès non officiel, blocage temporaire possible) et MyMemory (500 octets par requête). Le texte figure dans l’URL.
- **Avec clé** — Google Cloud, DeepL API Free / Pro, Yandex Cloud, Microsoft Translator (Azure), LibreTranslate. Pour Azure régional, saisissez `clé@région`.
- **IA en option** — OpenAI, Gemini et DeepSeek peuvent facturer les jetons sur votre compte. La limite commune est de 12 requêtes par minute par défaut. Fixez le budget chez votre fournisseur.

Les clés sont conservées en clair dans `config.json`. Ne partagez pas ce fichier. Le recours à Google en cas d’échec est désactivé par défaut et exclut Bergamot et les services d’IA.

<a id="dictionaries"></a>

## Dictionnaires

Dans **K → Cache et Infos → Vérifier ou ajouter une traduction**, saisissez le texte anglais pour vérifier la règle utilisée. Enregistrez votre correction ou tapez `/translator add Strength = Force`.

Les entrées de `config/skyblock_translator/user_dictionary.json` ont priorité pour toutes les langues. Après modification du fichier, tapez `/translator reload`. Les mises à jour depuis GitHub remplacent les dictionnaires téléchargés (français, russe, vietnamien) et conservent vos corrections.

**Proposer sur GitHub** ouvre un formulaire. Retirez les données privées avant de l’ouvrir car GitHub reçoit les deux champs et le code de langue dès l’ouverture. Vous décidez de l’envoyer. Un responsable vérifie chaque proposition avant intégration.

### Fichiers et règles personnalisées

Dans `config/skyblock_translator/`, `config.json` contient les réglages, `dictionary_<lang>.json` le dictionnaire téléchargé et `cache_v3_<lang>.json` les traductions réutilisables. Les entrées expirent normalement après sept jours. Par défaut, le cache disque exclut le chat et les PNJ. Les brouillons en sont toujours exclus.

Pour un objet avec plusieurs lignes, utilisez `/translator copy-hand`, remplissez les valeurs et ajoutez-les à `user_dictionary.json`. Les valeurs vides sont ignorées. La première entrée traduit un nom. La seconde conserve le nombre variable avec `$1`. Activez les expressions régulières dans **Principal** pour les règles `r:`.

```json
{
  "training sword": "Épée d’entraînement",
  "r:^Defense: (\\d+)$": "Défense : $1"
}
```

<a id="help"></a>

## Dépannage

| Problème | À vérifier |
| --- | --- |
| Aucun texte traduit | Vérifiez `/translator status`, la restriction à Hypixel, Maj et la langue. Essayez `/translator lookup Strength`. |
| Certaines lignes restent en anglais | Vérifiez les canaux, les filtres et les autorisations. Essayez `/translator test`. Un modèle manquant, une langue indisponible ou un quota épuisé peuvent laisser le texte intact. |
| Correction sans effet | Rechargez les fichiers et vérifiez la règle retenue et vos entrées personnelles avant de vider le cache. |

**[Signaler un bug](https://github.com/fridorin/Skyblock-Translator-Mod/issues)** — Indiquez les versions du jeu, du mod et des dépendances, le service, les étapes et un exemple anonymisé. Retirez les clés et messages privés.

Consultez les [règles de Hypixel](https://support.hypixel.net/hc/en-us/articles/6472550754962-Hypixel-Allowed-Modifications).

<a id="development"></a>

## Développement

Stonecutter compile toutes les versions depuis les mêmes [sources Java](src/main/java/ru/fridorin/translator/TranslatorModClient.java). Les [mixins](src/main/java/ru/fridorin/translator/mixin/ItemStackMixin.java) interceptent le texte côté client. Les [services](src/main/java/ru/fridorin/translator/service/TranslationService.java) gèrent les filtres, les dictionnaires, le modèle local et les API. Les [écrans](src/main/java/ru/fridorin/translator/gui/TranslatorConfigScreen.java) et la [configuration](src/main/java/ru/fridorin/translator/config/TranslatorConfig.java) pilotent ces fonctions.

Pour compiler et tester une version avec le JDK 25, utilisez ces commandes. Sous Windows, remplacez `./gradlew` par `gradlew.bat`.

```sh
./gradlew :26.4.1:build
./gradlew :26.4.1:runClient
```

Le JAR se trouve dans `versions/26.4.1/build/libs/`. Le [guide de contribution](CONTRIBUTING.md) décrit la compilation complète, les contrôles des dictionnaires et les publications automatiques. Merci à Ngô Trung Kiên pour le [dictionnaire vietnamien](https://github.com/fridorin/Skyblock-Translator-Mod/pull/5).
