
<div align="center">

<img src="src/main/resources/assets/shulkerslots/icon.png" width="128" alt="Shulker Slots Logo">

# Shulker Slots

**Your inventory. Your loadouts. Your adventure.**

A lightweight Fabric mod that expands your inventory with nine dedicated Shulker Box slots and seamless inventory loadout switching.

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-green)
![Fabric](https://img.shields.io/badge/Loader-Fabric-blue)
![Version](https://img.shields.io/badge/Version-0.1.0--beta-purple)
![License](https://img.shields.io/badge/License-MIT-yellow)
![Environment](https://img.shields.io/badge/Environment-Client%20%26%20Server-orange)

</div>

---

## Overview

Shulker Slots transforms ordinary Shulker Boxes into portable, interchangeable inventory loadouts.

Instead of constantly placing Shulker Boxes on the ground to access their contents, players can equip up to nine Shulker Boxes directly above their vanilla inventory and switch between them with a single right-click.

Designed to feel like a natural extension of Minecraft's inventory, Shulker Slots preserves vanilla gameplay while making inventory management faster and more convenient.

## Features

- Nine dedicated Shulker Box inventory slots.
- Instant inventory loadout switching.
- Automatic preservation of your original inventory.
- Support for all vanilla Shulker Box colors.
- Persistent storage across sessions and server restarts.
- Active loadout selection indicator.
- Resource pack compatible selection texture.
- Nested Shulker Box protection.
- Vanilla-compatible death and KeepInventory handling.
- Independent multiplayer inventories.
- No additional keybinds.
- No new items, blocks, or crafting recipes.

## How to Use

### Equipping a Shulker Box

1. Obtain a Shulker Box through normal gameplay.
2. Open your player inventory.
3. Place the Shulker Box into one of the nine dedicated slots above your inventory.

### Activating a Loadout

Right-click an equipped Shulker Box with an empty cursor.

Your current 27-slot main inventory is automatically saved and replaced with the contents of the selected Shulker Box.

The active Shulker Box is highlighted by a selection indicator.

### Switching Loadouts

Right-click another equipped Shulker Box to switch directly to its contents.

Changes made to your previous loadout are automatically saved.

### Returning to Your Default Inventory

Right-click the currently active Shulker Box again.

Its contents are saved, and your original inventory is restored.

### Removing a Shulker Box

Inactive Shulker Boxes can be removed normally.

An active Shulker Box must be deactivated before it can be removed.

## Inventory Behavior

Only the 27 main inventory slots are affected by loadout switching.

The following remain unchanged:

- Hotbar
- Equipped armor
- Offhand
- Crafting grid

Your original inventory is preserved while a Shulker loadout is active.

## Nested Shulker Protection

Shulker Boxes and other items that cannot normally be stored inside container items are prevented from being saved inside an active Shulker Box.

When switching or deactivating a loadout:

- Incompatible items are transferred to your default inventory.
- If there is insufficient space, remaining items are dropped on the ground.
- Loadout switching continues normally.

This preserves vanilla Shulker Box storage restrictions without interrupting gameplay.

## Death and KeepInventory

### KeepInventory Disabled

When a player dies:

- The currently loaded inventory drops normally.
- Equipped Shulker Boxes are dropped.
- The backed-up default inventory is dropped.
- The active loadout selection is reset.

The active Shulker Box itself is empty because its contents are already represented by the player's loaded inventory.

### KeepInventory Enabled

When KeepInventory is enabled:

- Equipped Shulker Boxes are preserved.
- The current loadout is preserved.
- The backed-up default inventory is preserved.
- The active selection is restored after respawning.

## Game Mode Support

| Game Mode | Support |
| --- | --- |
| Survival | Supported |
| Hardcore | Supported by design; not independently tested |
| Adventure | Supported |
| Creative | Loadout interaction disabled |
| Spectator | Loadout interaction disabled |

Existing loadouts are preserved when transitioning between game modes during normal gameplay.

## Installation

### Requirements

| Dependency | Version |
| --- | --- |
| Minecraft | 26.3 |
| Fabric Loader | 0.20.1 or newer |
| Fabric API | 0.168.0 or newer |
| Java | 25 or newer |

### Singleplayer

1. Install Fabric Loader.
2. Install the appropriate Fabric API version.
3. Place Fabric API and Shulker Slots into your `mods` folder.
4. Launch Minecraft using the Fabric profile.

### Multiplayer

Shulker Slots must be installed on both the client and server.

1. Install Fabric on your dedicated server.
2. Place Fabric API and Shulker Slots into the server's `mods` folder.
3. Install the same mod versions on connecting clients.
4. Start the server and connect normally.

## Compatibility and Testing

Shulker Slots is designed around Minecraft's vanilla inventory system.

The initial beta has been tested with:

- Singleplayer worlds.
- Local dedicated Fabric servers.
- Multiple simultaneous players.
- Authenticated multiplayer with online-mode enabled.
- Standalone Fabric clients using the packaged release JAR.
- Standalone Fabric servers using the packaged release JAR.
- Server restarts.
- Player disconnects and reconnects.
- Overworld, Nether, and End transitions.
- KeepInventory enabled and disabled.
- Resource pack selection texture customization.
- Rapid loadout switching.
- Inventory interaction and duplication attempts.

### Release Validation

| Test Category | Results |
| --- | --- |
| Nested Shulker protection | 53/53 passed |
| Multiplayer development testing | 79/79 passed |
| Standalone client acceptance | 23/23 passed |
| Standalone authenticated server acceptance | 14/14 passed |

All planned runtime acceptance tests for version 0.1.0-beta have been completed successfully.

## Known Limitations

Shulker Slots is currently in beta.

- Creative and Spectator loadout interaction is unsupported.
- Shift-clicking into or out of dedicated slots is unsupported.
- Compatibility with other inventory-modifying mods is unverified.
- Large-scale production multiplayer environments have not yet been tested.
- Hardcore mode has not been independently tested.
- Minecraft versions other than 26.3 are not officially supported.

### Administrative Commands

The vanilla `/clear` command retains its original behavior.

It clears the player's accessible vanilla inventory, including currently loaded Shulker contents, but does not clear dedicated Shulker slots or the backed-up default inventory.

Server administrators should account for this behavior when managing player inventories.

## Building from Source

Clone the repository:

```sh
git clone https://github.com/Shulker-Dev/shulker-slots.git
cd shulker-slots
```

Build on Windows:

```sh
gradlew.bat build
```

Build on Linux or macOS:

```sh
./gradlew build
```

The compiled JAR will be located in:

```text
build/libs/
```

Java 25 is required for development.

## Bug Reports and Contributions

Found a bug, compatibility issue, or potential duplication exploit?

Please open an issue on GitHub:

https://github.com/Shulker-Dev/shulker-slots/issues

Include your Minecraft version, Fabric version, mod version, reproduction steps, and relevant logs.

Community contributions and pull requests are welcome.

## 💜 Support Development

Shulker Slots is completely free and open source.

If you enjoy the mod and want to support future development, consider buying me a coffee!

[![Ko-fi](https://img.shields.io/badge/Support%20me%20on-Ko--fi-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white)](https://ko-fi.com/horsenator)

All support is entirely optional and greatly appreciated!

## License

The Shulker Slots software is licensed under the MIT License.

See [LICENSE](LICENSE) for details.

Copyright (c) 2026 Shulker Dev.

---

<div align="center">

**Developed by Shulker Dev**

Built for players who want more inventory flexibility without losing the vanilla Minecraft experience.

</div>
