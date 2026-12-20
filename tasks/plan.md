# Severed Chains Android on AYN Thor

Keep gameplay, input, menus and essential battle HUD on the upper display. Make the lower display an optional read-only dashboard. Start with party stats and Icon Turn Order, then support the built-in turn order display. Leave shared sources, vendored code and other platforms untouched.

## 1. Prove display routing on the Thor

Use a debug build with a temporary lower-screen test pattern. Record firmware, display IDs, flags, logical bounds, density, rotation and presentation eligibility with adb shell dumpsys display and DisplayManager. Test with the Thor launcher active and the lower panel enabled, disabled and re-enabled. Check whether a launcher setting is needed to free the panel.

Try Android Presentation on the secondary display using its own themed context. Confirm independent content, uninterrupted game ticks, controller focus and touch behavior. If unavailable, test an explicit secondary Activity via ActivityOptions.setLaunchDisplayId and verify both activities can remain active. If neither works, document firmware constraints before building UI. Never assume display ID 1 or select an arbitrary cast target.

## 2. Build an Android-only dashboard

Have MainActivity own a display controller. Register a DisplayListener while started, reconcile on resume and display changes, and dismiss and unsubscribe on stop or removal. Handle invalid displays and failed launches immediately. Start with an opt-in second-screen setting and explicit display selection if ambiguous. Leave ordinary phones unchanged.

Use native Android views with the lower display’s measured bounds. Show three compact party rows with name, level, numeric HP and MP beside bars, SP and available status indicators. Reserve the bottom strip for upcoming turns during combat. Collapse it outside combat. Hide missing fields and empty slots. Clear stale data during title, loading and save changes. Keep the existing GL context, shaders and touch controls on the primary display.

## 3. Feed live data safely

Trace field menu and battle HUD reads before choosing fields. On the game thread copy active party slots from loaded game state outside battle and live combatants during battle. Prefer Android event listeners, using a minimal staged hook only where needed. Publish immutable values through a latest-only reference. Start at 10 Hz for stats, update turns on change and clear immediately on transitions. Bind on the UI thread. Never retain engine entities or GL objects there. Stop sampling when disabled.

## 4. Route mod output

Android already stages third_party/icon-turn-order and its artwork. Inspect IconTurnOrder.onRender and legend.turnorder.TurnOrderMod separately. Capture each enabled provider’s final visible sequence after prediction and filtering, before draw submission. Preserve repeated turns, interrupts, target highlights and existing visibility rules. Never rerun prediction or consume additional random numbers. Map IDs to cached Android bitmaps with readable text fallback. Keep providers separate so future mods can supply their own data.

Begin with mirroring for comparison. Offer Primary, Both and Lower per enabled provider. Default to Primary until the user opts in. For Lower, skip only corresponding draw calls once the dashboard acknowledges the current provider and session. Reset readiness on disconnect, stop, error or battle change. Resume primary drawing next frame on failure. Keep gameplay-critical HUD intact. Use unique, guarded, idempotent android/build.gradle transforms for required hooks.

## 5. Validate and release

Follow the ordered checklist in todo.md. Compare identical saves and actions with the dashboard off and on. Record firmware, settings, screenshots of both displays, frame times and any focus changes. Ship only after the Thor routing and fallback checks pass. Exclude discs, saves and private logs from deliverables.

Android references
- https://developer.android.com/reference/android/app/Presentation
- https://developer.android.com/reference/android/hardware/display/DisplayManager
- https://developer.android.com/reference/android/app/ActivityOptions#setLaunchDisplayId(int)

## Phase 5 routing decision

Once the current second-screen session has drawn Icon Turn Order, hide the primary forecast, including duplicate built-in text. Restore primary rendering on panel loss. Keep the game and mod sources pristine. Future layout options should default to this automatic handoff. Prefer existing game art and visually compatible additions. The Thor-specific touch overlay and physical prompt changes are deferred.
