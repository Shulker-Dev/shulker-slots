
<div align="center">

<img src="src/main/resources/assets/shulkerslots/icon.png" width="128" alt="Shulker Slots Logo">

# Shulker Slots

**Your inventory. Your loadouts. Your adventure.**

A lightweight Fabric mod that expands your inventory with nine dedicated Shulker Box slots and seamless inventory loadout switching.

![Minecraft](https://img.shields.io/badge/Minecraft-26.2%20%7C%2026.3-green)
![Fabric](https://img.shields.io/badge/Loader-Fabric-blue)
![Version](https://img.shields.io/badge/Version-0.1.1-purple)
![License](https://img.shields.io/badge/License-MIT-yellow)
![Environment](https://img.shields.io/badge/Environment-Client%20%26%20Server-orange)

</div>

---

## Overview

Shulker Slots transforms ordinary Shulker Boxes into portable, interchangeable inventory loadouts.

Instead of constantly placing Shulker Boxes on the ground to access their contents, players can equip up to nine Shulker Boxes directly above their vanilla inventory and switch between them with a single right-click.

With up to 243 additional storage slots across nine equipped Shulker Boxes, players can organize building materials, redstone supplies, equipment, exploration gear, and more into dedicated portable loadouts.

Designed to feel like a natural extension of Minecraft's inventory, Shulker Slots preserves vanilla gameplay while making inventory management faster and more convenient.

## Supported Versions

Shulker Slots maintains separate builds for Minecraft 26.2 and 26.3.

| Minecraft | Mod Version | Fabric Loader | Fabric API |
|---|---|---|---|
| 26.2 | 0.1.1+26.2 | 0.20.1 | 0.161.1+26.2 |
| 26.3 | 0.1.1-beta | 0.20.1 or newer | 0.168.0 or newer |

**Important:** Download the build matching your Minecraft version. The 26.2 and 26.3 builds are not interchangeable.

- [Minecraft 26.2 source](https://github.com/Shulker-Dev/shulker-slots/tree/26.2)
- [Minecraft 26.3 source](https://github.com/Shulker-Dev/shulker-slots/tree/26.3)
- [GitHub Releases](https://github.com/Shulker-Dev/shulker-slots/releases)

Java 25 or newer is required.

## Features

- Nine dedicated Shulker Box inventory slots.
- Up to 243 additional portable storage slots.
- Instant inventory loadout switching.
- Automatic preservation of your original inventory.
- Support for all vanilla Shulker Box colors.
- Persistent storage across sessions and server restarts.
- Active loadout selection indicator.
- Resource pack compatible selection texture.
- Nested Shulker Box protection.
- Vanilla-compatible death and KeepInventory handling.
- Independent multiplayer inventories.
- Optional direct item insertion with Easy Shulker Boxes.
- Tested compatibility with Mouse Tweaks and Traveler's Backpack on Minecraft 26.3.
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

Right-click another equipped Shulker Box with an empty cursor to switch directly to its contents.

Changes made to your previous loadout are automatically saved.

### Returning to Your Default Inventory

Right-click the currently active Shulker Box again with an empty cursor.

Its contents are saved, and your original inventory is restored.

### Removing a Shulker Box

Inactive Shulker Boxes can be removed normally.

An active Shulker Box must be deactivated before it can be removed.

### Direct Item Insertion

When Easy Shulker Boxes is installed, items can be inserted directly into inactive equipped Shulker Boxes without activating their loadouts.

1. Pick up an item or stack of items with your cursor.
2. Right-click an inactive equipped Shulker Box.
3. The items are automatically inserted into the selected Shulker Box.

Direct insertion:

- Merges matching item stacks.
- Respects maximum stack sizes.
- Preserves item components, enchantments, and custom names.
- Fills available storage slots.
- Leaves excess items on the cursor when storage capacity is reached.
- Prevents insertion into the active Shulker Box.
- Rejects nested Shulker Boxes and incompatible container items.

Right-clicking an equipped Shulker Box with an empty cursor continues to activate or deactivate its loadout normally.

Easy Shulker Boxes is optional. Shulker Slots retains its normal functionality without it.

For multiplayer direct insertion support, install Easy Shulker Boxes and its required dependencies on both the client and server.

## Inventory Behavior

Only the 27 main inventory slots are affected by loadout switching.

The following remain unchanged:

- Hotbar
- Equipped armor
- Offhand
- Crafting grid

Your original inventory is preserved while a Shulker loadout is active.

### Shift-Click Support

Shift-click behavior differs between the two Minecraft builds:

- **Minecraft 26.2:** Shift-click transfers into and out of dedicated Shulker slots are supported.
- **Minecraft 26.3:** Shift-click transfers involving dedicated Shulker slots are currently unsupported.

Normal inventory shift-click behavior remains available.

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
|---|---|
| Survival | Supported |
| Hardcore | Supported by design; not independently tested |
| Adventure | Supported |
| Creative | Loadout interaction disabled |
| Spectator | Loadout interaction disabled |

Existing loadouts are preserved when transitioning between game modes during normal gameplay.

## Installation

### Requirements

Install the dependencies matching your Minecraft version from the Supported Versions table above.

### Singleplayer

1. Install Fabric Loader.
2. Install the matching Fabric API version.
3. Place Fabric API and the matching Shulker Slots JAR into your `mods` folder.
4. Launch Minecraft using the Fabric profile.

### Multiplayer

Shulker Slots must be installed on both the client and server.

1. Install Fabric on your dedicated server.
2. Place Fabric API and Shulker Slots into the server's `mods` folder.
3. Install the same mod versions on connecting clients.
4. Start the server and connect normally.

## Mod Compatibility

Shulker Slots is designed around Minecraft's vanilla inventory system and aims to coexist with popular inventory and storage mods.

### Tested Mods — Minecraft 26.3

| Mod | Tested Version | Compatibility |
|---|---|---|
| Easy Shulker Boxes | 26.3.4 | Tested with direct insertion integration |
| Mouse Tweaks | Minecraft 26.3 compatible build | Tested |
| Traveler's Backpack | 11.4.7 | Tested |
| Traveler's Backpack Simple Upgrading | 1.0.1 | Tested |

Supporting libraries included where required during compatibility testing:

| Library | Tested Version |
|---|---|
| Puzzles Lib | 26.3.19 |
| Forge Config API Port | 26.3.1 |
| Item Interactions | 26.3.5, bundled with Easy Shulker Boxes |

These optional compatibility mods and libraries are not required to use Shulker Slots independently.

### Easy Shulker Boxes

Version 0.1.1-beta introduces optional direct item insertion into inactive equipped Shulker Boxes.

A dedicated insertion handler manages these interactions on the server to prevent unsafe inventory modifications.

This release also fixes an item deletion issue discovered during compatibility testing with Easy Shulker Boxes.

Normal Easy Shulker Boxes interactions with Shulker Boxes in vanilla inventory slots remain available.

Advanced Easy Shulker Boxes interactions, including precision extraction and specialized dragging behavior, are not implemented for dedicated Shulker Slots.

### Mouse Tweaks

Normal Mouse Tweaks inventory interactions remain functional.

Inactive equipped Shulker Boxes may be removed using supported scroll-wheel interactions.

Active Shulker Boxes remain protected against removal.

Scrolling Shulker Boxes into dedicated slots is not supported.

### Traveler's Backpack

Traveler's Backpack and Traveler's Backpack Simple Upgrading have been tested alongside Shulker Slots.

Validated interactions include:

- Backpack equipment and inventory access.
- Backpack storage and item transfers.
- Loadout switching while wearing a backpack.
- Backpack upgrades.
- Inventory persistence.
- Death and KeepInventory behavior.
- Combined interactions with Easy Shulker Boxes and Mouse Tweaks.

**Compatibility testing note:** The detailed third-party compatibility results below apply to the Minecraft 26.3 development and regression testing. They should not be interpreted as completed compatibility certification for Minecraft 26.2.

## Compatibility and Testing

### Minecraft 26.3 Validation

Shulker Slots 26.3 has been tested in:

- Singleplayer worlds.
- Local dedicated Fabric servers.
- Multiple simultaneous players during core multiplayer testing.
- Authenticated multiplayer with online-mode enabled.
- Standalone Fabric clients using packaged JARs.
- Standalone Fabric servers using packaged JARs.
- Server restarts.
- Player disconnects and reconnects.
- Overworld, Nether, and End transitions.
- KeepInventory enabled and disabled.
- Resource pack selection texture customization.
- Rapid loadout switching.
- Inventory interaction and duplication attempts.
- Individual and combined third-party mod configurations.

#### Initial Release Validation

| Test Category | Results |
|---|---|
| Nested Shulker protection | 53/53 passed |
| Multiplayer development testing | 79/79 passed |
| Standalone client acceptance | 23/23 passed |
| Standalone authenticated server acceptance | 14/14 passed |
| **Total** | **169 passing checks** |

#### Version 0.1.1-beta Compatibility Validation

| Test Category | Results |
|---|---|
| Item loss prevention | 12/12 passed |
| Easy Shulker Boxes direct insertion | 28/28 passed |
| Standalone regression | 12/12 passed |
| Controlled persistence | 11/11 passed |
| Easy Shulker Boxes dedicated multiplayer | 30/30 passed |
| Mouse Tweaks initial compatibility | 20/20 passed |
| Mouse Tweaks regression | 20/20 passed |
| Traveler's Backpack and Simple Upgrading | 29/29 passed |
| Combined singleplayer | 36/36 passed |
| Combined dedicated multiplayer | 35/35 passed |
| **Total** | **233 passing checks** |

The final combined compatibility rounds completed successfully without reported item loss, duplication, crashes, or inventory synchronization issues.

Testing included Fabric API 0.168.0 and 0.169.0.

These results represent manual validation across development and regression test rounds. They do not guarantee compatibility with every possible mod configuration.

### Minecraft 26.2 Backport Validation

The 26.2 backport underwent manual gameplay regression testing.

Validated behavior included:

- Normal item pickup and placement.
- Normal item removal.
- Active Shulker slot protection.
- Loadout switching.
- Occupied-slot protection.
- Persistence after relogging.
- Death and respawn behavior.
- Shift-click transfers into and out of dedicated Shulker slots.
- Correct transfer behavior without routing items into the crafting grid.

The 26.2 build completed a successful clean Gradle build.

This validation is separate from the extensive 26.3 third-party compatibility testing above.

## Known Limitations

- Creative and Spectator loadout interaction is unsupported.
- Advanced Easy Shulker Boxes interactions are not implemented for dedicated slots.
- Direct insertion into dedicated slots requires Easy Shulker Boxes.
- Mouse Tweaks scroll-wheel insertion into dedicated slots is unsupported.
- Minecraft 26.3 does not currently support shift-click transfers involving dedicated Shulker slots.
- Compatibility with inventory-modifying mods outside the documented test configurations is unverified.
- Simultaneous multiplayer interactions with the combined third-party mod configuration have not been independently tested.
- Large-scale production multiplayer environments have not yet been tested.
- Hardcore mode has not been independently tested.

During standalone 26.3 regression testing, a temporary visual anomaly was observed in which equipped Shulker Boxes appeared empty after loading. Their contents were confirmed to remain intact when the boxes were removed. Subsequent controlled persistence testing did not reproduce the issue.

Please report this behavior if encountered.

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

Select the desired Minecraft version branch:

```sh
git switch 26.2
```

or:

```sh
git switch 26.3
```

Build on Windows:

```cmd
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

Java 25 or newer is required for development.

## Bug Reports and Contributions

Found a bug, compatibility issue, or potential duplication exploit?

Please open an issue on GitHub:

https://github.com/Shulker-Dev/shulker-slots/issues

Include your Minecraft version, Fabric version, mod version, reproduction steps, installed mods, and relevant logs.

Community contributions and pull requests are welcome.

## 💰 Support Development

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
