# Thor implementation checklist

Work in order. Each item depends on the preceding checkpoint.

- [x] 1. Run the Thor display probe. Capture display diagnostics and verify independent lower output alongside the game and test focus with simulated controller events. Record the working API and launcher settings before proceeding.
- [x] 2. Add opt-in display lifecycle management. Verify release and reconnection across ten sleep/wake and ten background/resume cycles in the probe. Test multiple targets and removal.
- [ ] 2a. Verified the saved Graphics setting after game restart. Still check physical controller play and independent lower-panel power cycling in the game.
- [x] 3. Build the dashboard with fixtures. Check one to three members, zero HP, long names, missing art and a full turn strip on the actual lower display. Require legible values without clipping.
- [x] 4. Connect live party snapshots. Verified world map, field, menu, party replacement, title clearing, save loading, healing, battle damage and battle exit on Thor. Sampling requires an attached panel.
- [x] 4a. Verified Dragoon transformation (Blue Sea Dragoon), element glow, and live SP/HP changes in a 3-character Forbidden Land battle on Thor.
- [x] 5. Route Icon Turn Order to the lower screen after its first draw. Verified targeting, repeated turns, KO, battle exit, fallback and reconnection. Simulated forced turns.
- [ ] 5a. Verified simultaneous enemies and both providers enabled on Thor. Still verify a live interrupt and in-battle mod disabling where available.
- [x] 6. Mirror built-in TurnOrderMod. Verified built-in alone (with targeting and multiple enemies) and both providers enabled (Icon Turn Order priority, upper overlays hidden) with no extra prediction calls.
- [x] 7. Add routing preferences. Implemented Turn Order routing (Lower Only / Both Screens / Upper Only) and Upper Battle Status Bar hiding via touch-accessible Dashboard Settings, with automatic primary fallback on disconnect.
- [x] 8. Run gradlew.bat :android:patchStagedSources :android:assembleDebug and repeat patching with --rerun-tasks. Verify shared and vendored trees unchanged and APK contains no discs.
- [ ] 9. Compare frame times and memory over matched ten-minute Thor battles with dashboard off/on under system GLES and bundled ANGLE where available. Investigate sustained regressions. Smoke-test a single-screen phone and confirm unchanged HUD and controls.

## Later Thor work

- [x] Second-screen additions (batch 1): original PS1 character portraits, Dragoon level and element-colored badges/frames, location/chapter header, Gold, Stardust, and Legend of Dragoon beveled blue-panel styling.
- [x] Second-screen additions (batch 2): Battle Enemy Info panel (HP bars, icons, element & weakness badges), World Map / Endiness Atlas view, touch-accessible Dashboard Settings, and automatic upper-screen Battle Status Bar hiding.
- [ ] Hide the virtual button overlay in the Thor build. Match prompts to the actual Thor controller mapping and verify confirm, cancel, face and shoulder buttons in menus and battles.
- [x] Remove the Android built-with-Devin credit and add DS branding to the main menu using the game menu style.
- [x] Explore RetroAchievements casual/softcore support for Severed Chains Android.


## RetroAchievements softcore feasibility

The [official integration guide](https://github.com/RetroAchievements/rcheevos/wiki/rc_client-integration) describes disabling hardcore with rc_client_set_hardcore_enabled(client, 0). The client still needs game identification, login, HTTP transport and a memory reader evaluated every game frame.

Severed Chains stores gameplay in Java objects. CharacterData2c uses registry IDs and a map for Additions where the PS1 used arrays. PartyFeed samples every 100 ms and stops without a display. It cannot supply frame-accurate PS1 memory. No account connection or unlock submission was attempted.

- [ ] Confirm with RetroAchievements maintainers whether a native rebuild can use the PlayStation set or needs a separate set. Verify supported disc identities and obtain the actual conditions before estimating coverage.
- [ ] Prototype offline reads for a story flag, a collectible and a transient battle condition. Compare against reference gameplay across loads, disc changes and mods. Run on the simulation thread independently of the dashboard. Keep submissions disabled until compatibility is established.
- [ ] For a lower-risk first feature, show read-only earned and locked achievements on the lower panel. Distinguish online progress from local milestones.
