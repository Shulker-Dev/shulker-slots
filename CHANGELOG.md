\# Changelog



All notable changes to Shulker Slots are documented in this file.



\## \[0.1.1-beta] - 2026-12-09



\### Added



\- Optional integration with Easy Shulker Boxes.

\- Direct item insertion into inactive equipped Shulker Boxes.

\- Automatic merging of matching item stacks.

\- Partial insertion when available storage capacity is limited.

\- Preservation of item components, enchantments, and custom names.

\- Server-side validation of direct insertion interactions.

\- Expanded mod compatibility documentation.



\### Fixed



\- Fixed a critical item deletion issue when interacting with dedicated Shulker slots while Easy Shulker Boxes was installed.

\- Prevented unsafe third-party item interaction overrides on dedicated slots.

\- Protected active Shulker Boxes against direct insertion.

\- Prevented direct insertion of nested Shulker Boxes and incompatible container items.



\### Compatibility



Tested with:



\- Easy Shulker Boxes 26.3.4

\- Mouse Tweaks

\- Traveler's Backpack 11.4.7

\- Traveler's Backpack Simple Upgrading 1.0.1

\- Puzzles Lib 26.3.19

\- Forge Config API Port 26.3.1

\- Fabric API 0.168.0 and 0.169.0



Completed 233 passing manual compatibility and regression checks across individual and combined mod configurations.



Final singleplayer and dedicated server compatibility rounds completed without reported item loss or duplication.



\### Known Limitations



\- Advanced Easy Shulker Boxes interactions are not supported in dedicated slots.

\- Mouse Tweaks scroll-wheel insertion into dedicated slots is unsupported.

\- Simultaneous multiplayer interactions with the combined third-party mod configuration remain untested.

\- A previously observed visual storage anomaly remains unreproduced.

\- Creative and Spectator loadout interactions remain unsupported.



\## \[0.1.0-beta] - 2026-12-08



\### Initial Public Beta



\- Nine dedicated Shulker Box inventory slots.

\- Instant inventory loadout switching.

\- Automatic preservation and restoration of the default inventory.

\- Active loadout selection indicator.

\- Support for all vanilla Shulker Box colors.

\- Persistent storage across sessions and server restarts.

\- Nested Shulker Box protection.

\- Death and KeepInventory handling.

\- Independent multiplayer inventories.

\- Resource pack compatible selection texture.

\- Survival and Adventure mode support.

\- No additional items, blocks, recipes, or keybinds.



\### Supported Environment



\- Minecraft 26.3

\- Fabric Loader 0.20.1 or newer

\- Fabric API 0.168.0 or newer

\- Java 25 or newer



\[0.1.1-beta]: https://github.com/Shulker-Dev/shulker-slots/releases/tag/v0.1.1-beta

\[0.1.0-beta]: https://github.com/Shulker-Dev/shulker-slots/releases/tag/v0.1.0-beta

