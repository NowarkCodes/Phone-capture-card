# Project status · 2026-11-28
Phase 1A is in progress. Phase 0 is preserved in [the original record](discovery-log.txt). The [inventory](HARDWARE_INVENTORY.md) contains host measurements and owner-reported X6871 settings.
- Completed: Windows inventory, WGC support query, three-frame FFmpeg NVENC attempt, phone identification and dated vendor research.
- Windows open items: one consented capture frame and a compatible H.264 client probe. FFmpeg 9.0.2 requires a newer NVENC API than driver 475.14 supplies.
- Android open items: installed OS/API, app-visible codec table, operative USB function and link speed. No matching present WPD/Android/Infinix interface was found during this update. ADB was absent from PATH, the standard per-user SDK location and configured SDK environment roots checked.
- Next: connect the unlocked phone, authorize USB debugging on the owner's PC, read OS/API with the [audit instructions](experiments/1A/README.md), then inspect USB speed and codec declarations. Physical connection and phone-side consent require the owner.
- Gate: capture each capability or document the specific limitation. Sustained throughput, concurrency, thermal behavior and recording quality require later experiments.
- Repository: initial history on main; no configured remote at setup. Obtain the intended GitHub repository URL before publishing.
- Decisions: [experimental scope and gates](decisions/0001-feasibility.md). No architecture selection or new performance results.
