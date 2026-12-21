# Severed Chains DS

**A dual-screen Android port of [Severed Chains](https://github.com/Legend-of-Dragoon-Modding/Severed-Chains) for the AYN Thor.** Play *The Legend of Dragoon* on the upper screen with the built-in controller. Use the lower touchscreen to check turn order, use items, look up enemy drops, track XP and Stardust, and explore connected rooms.

![Severed Chains DS title screen on the AYN Thor](docs/screenshots/thor-ds-title.png)

> [!IMPORTANT]
> This is an unofficial fork. The original Severed Chains team and the Legend of Dragoon Modding community do not maintain or endorse it. Please [report DS issues here](https://github.com/unmonk/Severed-Chains-DS/issues).

## Getting started

1. Install the Android APK from [Severed Chains DS releases](https://github.com/unmonk/Severed-Chains-DS/releases) when available, or build it locally with `./gradlew :android:assembleDebug`. The debug APK is in `android/build/dist/debug/Severed Chains DS.apk`.
2. Follow the first-launch setup to add your own *The Legend of Dragoon* disc images (ISO or BIN). The app extracts game data locally. Disc images are not included.
3. Turn on both Thor displays. In the game, open **Options → Graphics → Second screen** and enable it. This setting is off by default. Restart the game if the dashboard hasn't appeared.
4. Start or load a campaign. The dashboard fills in when the game has party data. Tap the **gear** on the lower screen to choose which information appears on each display.

The APK requires Android 8.0 or newer and a 64-bit ARM or x86 device. The DS layout is designed for the Thor's physical controls. In the Thor's native controller mode, leave **Gamepad Button Labels** on **Auto**. With default bindings, **A** confirms and **B** goes back. The virtual gamepad overlay is disabled.

## Using the lower screen

### Battle and party

| Battle dashboard | Character sheet |
| --- | --- |
| ![Meru's active turn marked by a gold dot and border, with enemy HP and a portrait turn queue](docs/screenshots/thor-dot.png) | ![Dart's mastered Blazing Dynamo, equipment and three turns of Speed Up](docs/screenshots/thor-speed.png) |

- **Find the active character** by the gold dot beside their name and the bright outline around their row. The enemy panel shows HP, elements and weaknesses.
- **Tap a party row** to see the equipped Addition's level, XP, hit count, SP and damage. A star marks mastery. The sheet also lists ailments and timed effects. Tap **Party** to return.
- **Choose where battle information appears** using **Turn Order Display** and **Upper Battle Status Bar** in dashboard settings. Hiding the upper status bar moves the command icons down. Opening a character sheet restores the upper battle HUD while the party rows are covered.

During short transitions the dashboard keeps the last party snapshot for up to five seconds. It clears the turn marker, enemy list and forecast immediately.

### Inventory and field items

| Inventory shortcuts | Choosing a target |
| --- | --- |
| ![Items sorted into All, Field, Battle and Pinned tabs with quantities and effects](docs/screenshots/thor-inventory.png) | ![Sun Rhapsody target selection showing Dart at zero MP and Meru and Kongol at full MP](docs/screenshots/thor-use.png) |

Tap **Items** below the party rows or turn order. Check the box beside an item to add it to **Pinned**. Use **Field** or **Battle** to see where each item works.

During exploration, tap an item's **name** to see who can use it. Check HP, MP and SP before tapping a character. **Tapping a target uses one item immediately.** For group items, confirm the whole party. **Cancel** returns to the list without using anything. In combat, use the main battle menu to spend a turn on an item.

### Bestiary and XP Tracker

| Enemy rewards | Party experience |
| --- | --- |
| ![Puck in the Forbidden Land awards 90 XP and 36 gold with a 2% chance to drop a Dancer's Ring](docs/screenshots/thor-loot.png) | ![Kongol needs 887 XP for his next level and has reached the maximum Dragoon level](docs/screenshots/thor-progress.png) |

- **Bestiary** records enemies you encounter while the dashboard is connected. Each entry shows the last area, maximum HP, element, weakness, XP, gold and item drop chances. If you see **Encounter again for rewards**, fight that enemy again to update the entry.
- **XP Tracker** shows each active character's regular and Dragoon levels. The bars compare total XP with the next threshold. Read **to next** for the exact amount still needed. **MAX** marks a completed level track.

Tap **Party** to return to the dashboard. Item pins and Bestiary entries are stored locally and shared across campaigns.

### Equipment and Stardust

| Equipment comparison | Stardust tracker |
| --- | --- |
| ![Dart's Bandit's Ring compared with an Active Ring, showing a 20-point speed loss](docs/screenshots/thor-compare.png) | ![Missing Only filter showing ten remaining Stardust with location hints](docs/screenshots/thor-stardust.png) |

- **Tap an equipment slot** on a character sheet to compare the current item with compatible items in your inventory. **Previous** and **Next** cycle through alternatives. The numbers compare base item stats. Use the main equipment menu to change gear.
- **Tap the Stardust counter** beside your gold to browse all 50 pickups. Select **Missing Only** to see hints for the ones you still need. If the counter is hidden, enable **Exploration Header** in dashboard settings.

### Room maps and world atlas

| Previously visited room | Exploring the map |
| --- | --- |
| ![Forbidden Land room 398 with a save point and a link to the next room](docs/screenshots/linked-map.png) | Tap **Map** to see the current room. The white dot tracks your position. **Zoom In** follows you and **Fit Room** shows the full layout. Tap **Rooms** to cycle through explored rooms, **Current** to return, or **Atlas** for the world view. |

Tap a marker for details. **S** marks a save point, **T** a treasure object, `>` an exit, **X** a blocked path and **$** a shop or inn. Tapping a linked exit previews the visited destination without moving your character.

The map learns connections as you explore the current area. Room history is temporary. Floors sharing a room can overlap in the top-down view. Some scripted exits and rewards may be missing, and a treasure marker does not indicate whether the chest is open.

## About the project

Severed Chains is a fan-made Java rebuild of *The Legend of Dragoon*. Engine credit goes to the [Legend of Dragoon Modding community](https://github.com/Legend-of-Dragoon-Modding/Severed-Chains). See the [player guide](https://legendofdragoon.org/projects/severed-chains/) and [community Discord](https://discord.com/channels/307164262063669248/318595603636551701) for the original project. DS builds on the [Android port](https://github.com/dracinn/Severed-Chains-Android).

## Bundled mods

- **Dragoon Modifier** — the official difficulty and customization mod. Pick from several difficulty modes (including Hard and Hell), show monster HP bars, enable enrage bonuses, and more.
- **Dragoon XP Share** — party members on the bench who have a dragoon spirit gain a share of dragoon XP too, adjustable in the config.
- **Additional Additions** — registers custom additions made with the [Additional Additions Editor](https://github.com/Legend-of-Dragoon-Modding/Additional-Additions-Editor); drop the exported `.json` files in `mods/additional_additions` under the app folder.
- **Icon Turn Order** — the turn-order display from Dragoon Modifier as a standalone mod, with player and monster portrait icons in battle.
- **Lloyd Mod** — adds Lloyd as a playable character, with his own spells, menus and battle scripts. Can't wait for him to join? Enter the Konami Code on the submap — **up, up, down, down, left, right, left, right, B, A** — to add him to the party early.
- **Stardust Indicator** — this fork's own mod: a pulsing gold sparkle marks every uncollected stardust on the submap, and a Stardust Tracker entry in the Goods menu shows which ones you've found and which are still out there, so you never miss one.
- **Save Point Heal** — this fork's own mod: opening the save menu at a save point restores your active party's HP and MP — Lloyd included when the Lloyd Mod is enabled.

Dragoon Modifier and Additional Additions are the [LoD Modding community](https://github.com/Legend-of-Dragoon-Modding)'s own mods; Icon Turn Order and Lloyd Mod are by [Zychronix](https://github.com/Zychronix). All are vendored and kept up to date with their upstream sources. Stardust Indicator is maintained in this repo under `own_mods/`.

## Saves and disc images

Game data normally lives in the app's private storage, which isn't reachable without root — so once you grant storage access, `Documents/Severed Chains/` gets two public folders:
- `Saves` — your campaign saves live here once access is granted, so you can back them up, restore them, and keep them even if the app is uninstalled. Saves made before granting access are moved across automatically on next launch.
- `ISOs` — disc images are detected here automatically: the setup screen and the unpacker scan it alongside the internal folder. Discs picked through the file picker are copied into `ISOs` when access is granted (and ones already inside the app move across on next launch), so you can add, remove, or replace them from a file manager or PC.

To grant access: the setup screen asks once on first run, and its **Enable access** button is always there as a fallback (or grant *All files access* for Severed Chains in system Settings → Apps → Special app access). Uses *All files access* on Android 11+ and the legacy storage permission on Android 9 and below (Android 10 sits in the scoped-storage gap — its file-manager route doesn't apply). If access is revoked while saves live in `Saves`, the game falls back to its internal folder — re-grant to see them again.


For background on the Android port — rendering, storage, compatibility work, built-in mods and more — see [CHANGES_FROM_UPSTREAM.md](CHANGES_FROM_UPSTREAM.md).

## If the game won't start

Severed Chains renders with OpenGL ES 3.2, with an automatic fallback to a compatibility mode on GPUs that don't fully support it (e.g. older Mali). If the app closes itself while starting up, **just open it again** — a launch that dies mid-initialization is remembered, and the next one automatically retries in the safer mode.

If it still won't start:

- Try the **Compatibility renderer** toggle on the setup screen — it switches to the GLES 3.1 path (no geometry shader) on next launch, which works around GPU drivers that mishandle them. Already past setup? Re-open it with `adb shell am start -n com.legendofdragoon.severedchains/legend.game.android.MainActivity --ez force_setup true`, or test the mode directly with `--ez force_es31 true`.
- Try the **ANGLE** graphics driver: enable Developer Options, then *Developer options → Preferred graphics driver → select Severed Chains → ANGLE*. This runs OpenGL on top of Vulkan and often works around broken vendor drivers.
- Report the problem with the logs in `Documents/Severed Chains/logs/` — crash and debug logs there include your device model, GPU, and driver versions, which is what's needed to support new hardware.

## Crash reports

If the game crashes, the next launch offers to send the crash log as a GitHub issue — **Always send** to do it automatically from then on, **Send once**, or **Never send**. Reports go through a small relay that deduplicates by crash signature, so repeats become comments on the existing issue instead of new ones. They include your device model, Android version, and the crash log — never saves or personal files.

Logs stay on your device under `Documents/Severed Chains/logs/` either way and can always be shared manually (e.g. on Discord) if the upload fails or you'd rather not send. No Google Play Services required, so it works on handhelds like Retroid and Odin too.
