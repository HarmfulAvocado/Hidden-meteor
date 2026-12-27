
<p align="center">
<img src="src/main/resources/assets/lithium/icon.png" alt="lithium-icon" width="15%"/>
</p>

<h1 align="center">Meteor</h1>
<p align="center">A Minecraft Fabric Utility Mod for anarchy servers.</p>

<div align="center">
    <a href="https://discord.gg/bBGQZvd"><img src="https://img.shields.io/discord/689197705683140636?logo=discord" alt="Discord"/></a>
    <br>
    <img src="https://img.shields.io/github/last-commit/MeteorDevelopment/meteor-client" alt="GitHub last commit"/>
    <img src="https://img.shields.io/github/commit-activity/w/MeteorDevelopment/meteor-client" alt="GitHub commit activity"/>
    <img src="https://img.shields.io/github/contributors/MeteorDevelopment/meteor-client" alt="GitHub contributors"/>
    <br>
    <img src="https://img.shields.io/github/languages/code-size/MeteorDevelopment/meteor-client" alt="GitHub code size in bytes"/>
    <img src="https://img.shields.io/endpoint?url=https://ghloc.vercel.app/api/MeteorDevelopment/meteor-client/badge?filter=.java$&label=lines%20of%20code&color=blue" alt="GitHub lines of code"/>
</div>

![Java](https://img.shields.io/badge/Java-25-blue)
![Minecraft](https://img.shields.io/badge/Minecraft-26.4.1-green)
![Fabric Loader](https://img.shields.io/badge/Fabric%20Loader-0.20.1-orange)
![Fabric API](https://img.shields.io/badge/Fabric%20API-0.170.0%2B26.4.1-purple)

## Contents

- [About this fork](#about-this-fork)
- [Modules](#modules)
- [Detection hardening](#detection-hardening)
- [Mod spoofing](#mod-spoofing)
- [Usage](#usage)
- [Contributions](#contributions)
- [Bugs and Suggestions](#bugs-and-suggestions)
- [Donations](#donations)
- [Credits](#credits)
- [Licensing](#licensing)

## About this fork

Hidden-Meteor keeps the Meteor Client feature set, adds anti-detection modules under the `Anti-detection` category, and spoofs its Fabric metadata and mixins to report as [Lithium](https://github.com/CaffeineMC/lithium-fabric).

## Modules

- **Empty screenshots**: Intercepts F2, temporarily disables active modules and hides the HUD, waits for clean frames, captures the screenshot, and restores the state.
- **Panic**: One-shot cleanup trigger that closes open client screens, disables modules, hides the HUD, clears keybinds and chat history, hides client menu buttons, blocks commands, and sanitizes or deletes logs and crash reports. Supports persisting across restarts.
- **Hide keybinds**: Removes client keybinds from the vanilla Controls screen and `options.txt` while keeping them functional in game. Enabled by default.
- **Fix inconsistencies**: Subtracts 11 from the mod count shown on the title screen to match a clean Lithium install.
- **Resist translation detection**: Blocks server detection via translation key lookups (MC-265322) by returning raw keys for client translation and keybind entries. Enabled by default.
- **No capes**: Disables Meteor capes and blocks cape requests to `meteorclient.com`. Enabled by default.
- **Hide resource packs**: Hides selected resource packs from the pack selection list unless the reveal key is held.

## Detection hardening

- Disables telemetry pings to `meteorclient.com`.
- Removes Meteor version, build, module, and HUD data from crash reports.
- Uses `lithium` names instead of Meteor names for mixin configs, packages, access wideners, and keybind translation keys.
- Disables title screen credits and leaves Discord presence off by default.
- Adds `spoof-visual-size` (on by default) to the `Hitboxes` module so F3+B renders hitboxes at their original unexpanded size.

## Mod spoofing

To change the spoof target from Lithium, update these files:

- `src/main/resources/fabric.mod.json` for mod id, metadata, icon path, entrypoints, mixin list, and access widener
- `src/main/resources/assets/lithium/` to match the target mod id
- `src/main/resources/lithium*.mixins.json` and `src/main/resources/lithium.classtweaker` for mixin configs and access widener
- `src/main/java/meteordevelopment/meteorclient/utils/misc/LogSanitizer.java` (`DENIED_TOKENS`) to strip target tokens from logs and crash reports

## Usage

### Building
- Clone this repository: `git clone https://github.com/HarmfulAvocado/Hidden-meteor`
- Run `./gradlew build`

The built jar is in `build/libs/`.

### Installation
Follow the [guide](https://meteorclient.com/faq/installation) on the wiki.

Place the jar in your Fabric `mods` folder and launch the game with Fabric Loader 0.20.1 or newer.

This mod uses the `lithium` mod id, so it cannot be installed alongside the real Lithium optimization mod. Remove Lithium before launching.

## Contributions
We will review and help with all reasonable pull requests as long as the guidelines below are met.

- The license header must be applied to all java source code files.
- IDE or system-related files should be added to the `.gitignore`, never committed in pull requests.
- In general, check existing code to make sure your code matches relatively close to the code already in the project.
- Favour readability over compactness.
- If you need help, check out the [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html) for a reference.

## Bugs and Suggestions
Bug reports and suggestions should be made in this repo's [issue tracker](https://github.com/MeteorDevelopment/meteor-client/issues) using the templates provided.  
Please provide as much information as you can to best help us understand your issue and give a better chance of it being resolved.

## Donations
All of our work is completely free and non-profit (donations pay only for hosting costs), therefore we are very grateful for all donations made to support us in running our community.  
Donations can be made via our [website](https://meteorclient.com/donate) and the minimum amount to get donor benefits is €5.  
You will be rewarded with a role on our Discord server and a customisable in-game cape.  
_Make sure to create a Meteor account and link your Discord and Minecraft accounts to fully experience your rewards._

## Credits
[MeteorDevelopment](https://github.com/MeteorDevelopment) for [Meteor Client](https://github.com/MeteorDevelopment/meteor-client), which this fork is based on

[Cabaletta](https://github.com/cabaletta) and [WagYourTail](https://github.com/wagyourtail) for [Baritone](https://github.com/cabaletta/baritone)  
The [Fabric Team](https://github.com/FabricMC) for [Fabric](https://github.com/FabricMC/fabric-loader) and [Yarn](https://github.com/FabricMC/yarn)

## Licensing
This project is licensed under the [GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0.en.html). 

If you use **ANY** code from the source:
- You must disclose the source code of your modified work and the source code you took from this project. This means you are not allowed to use code from this project (even partially) in a closed-source and/or obfuscated application.
- You must state clearly and obviously to all end users that you are using code from this project.
- Your application must also be licensed under the same license.

*If you have any other questions, check our [FAQ](https://meteorclient.com/faq) or ask in our [Discord](https://meteorclient.com/discord) server.*
