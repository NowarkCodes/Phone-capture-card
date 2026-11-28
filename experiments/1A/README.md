# Hardware audit
**Objective and hypothesis.** Identify which parts of the existing Windows/X6871 pair can support a silent 720p30 SDR trial. Capability declarations justify experiments. Performance requires independent measurements.

**Configuration and evidence.** See config/audit.txt, ../../HARDWARE_INVENTORY.md, timestamped Windows results and logs/capability-checks.txt. Keep raw diagnostic dumps local. Record date, firmware, tool versions, port/cable and function with each repeat.

**Windows.** From the repository root run `powershell.exe -NoProfile -File .\experiments\1A\src\windows-audit.ps1`. Read the dated JSON under results. WGC support and the failed NVENC client probe are documented. A real frame and compatible encoder client are pending.

**First phone check.** In Android Studio open Tools → SDK Manager (More Actions → SDK Manager from Welcome), note Android SDK Location, select SDK Tools → Android SDK Platform-Tools → Apply. Connect the unlocked phone directly by data cable. In Settings enable developer options by tapping Build number seven times, then enable USB debugging. Accept the authorization prompt on your own PC. In PowerShell switch to the platform-tools directory inside the displayed SDK location. Run:

```powershell
.\adb.exe version
.\adb.exe -d get-state
.\adb.exe -d shell getprop ro.product.model
.\adb.exe -d shell getprop ro.build.version.release
.\adb.exe -d shell getprop ro.build.version.sdk
```

Expect device, model, Android release and numeric API. Report these with port, cable and USB mode. On unauthorized, unlock and accept the prompt. On no device, check that a data function such as file transfer appears, try an existing known data cable/direct port and inspect Windows Device Manager for an Android driver. A charge indication alone is inconclusive. Use the manufacturer's driver if needed. [Platform-Tools](https://developer.android.com/tools/releases/platform-tools) · [ADB setup](https://developer.android.com/tools/adb) · [OEM USB drivers](https://developer.android.com/studio/run/oem-usb)

**After authorization.** In Microsoft USBView select the phone's current connection. Record Device Bus Speed or operating-at-SuperSpeed flags plus active USB function, without the serial. If only a descriptor revision or controller capability appears, mark current speed unknown. SDK installer → Debugging Tools for Windows supplies USBView. [Microsoft instructions](https://learn.microsoft.com/en-us/windows-hardware/drivers/debugger/usbview)

**Codec inventory, after confirming Android API.** Android Studio → New Project → Empty Views Activity, Java, package org.example.codecaudit, minimum SDK 23, compile SDK 29 or later. Create this disposable project outside the repository. Replace the generated MainActivity.java under app/src/main/java/org/example/codecaudit/ with src/MainActivity.java from this experiment. Keep the generated launcher manifest and build files. Select the authorized phone and Run. No camera, storage or network permissions are needed. The selectable text reports video codecs in each direction. Save the AVC encoder block, then HEVC, VP9 and AV1 rows if present, with date and API. Android constants 2130708361 and 2135033992 denote Surface and flexible YUV420. Profile and level numbers are codec-specific. Size/rate flags and profiles are separate declarations; validate a specific combination in 1D. [CodecCapabilities](https://developer.android.com/reference/android/media/MediaCodecInfo.CodecCapabilities) · [Profile and level constants](https://developer.android.com/reference/android/media/MediaCodecInfo.CodecProfileLevel)

**Exit and analysis.** For each item retain a reading or explicit limitation: host inventory, live capture, encoder client result, OS/API, codec declaration and physical link. No hardware-AVC entry would narrow the raw-encoding trial; an absent or unauthorized device blocks collection but says nothing about codecs. Actual throughput, simultaneous codecs, sustained temperatures and quality remain later measurements. Current conclusion and next action are in ../../PROJECT_STATUS.md.
