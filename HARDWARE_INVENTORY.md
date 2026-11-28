# Test hardware · 2026-11-28
| Source | Observation |
|---|---|
| Windows host queries | Ryzen 7 1700, 8 cores/16 threads; two 8 GiB modules reporting configured speed 3000; GT 730 PCI 10DE:1287, 4096 MiB, driver 475.14; Windows 10 Pro x64 build 19045, 1920×1080 60 Hz. GPU memory technology unverified. |
| Host runtime | WGC IsSupported returned true. FFmpeg 9.0.2 could not initialize NVENC with the installed driver. Hardware encoder status unresolved. |
| Phone settings, transcribed by owner | Infinix GT 20 Pro X6871, Dimensity 8200 Ultimate, 8 GB physical RAM plus 8 GB extended virtual RAM; 256 GB storage, approximately 190 GB used and 66 GB available. |
| Phone settings, transcribed by owner | 5000 mAh; 1080×2436; rear 108 MP OIS + 2 MP + 2 MP and front 32 MP; XOS 15.1.2.180, build 15.1.2.180SP05(IN001PF001AZ), hardware V1.2. Android release/API pending. |
| Infinix India model specification | Mali-G610 MC6, Wi-Fi 6, UFS 3.1, Type-C and OTG. Rear camera advertises 4K60. |
| MediaTek base 8200 family | 64-bit 1+3+4 Arm cores, AVC/HEVC encoding, AVC/HEVC/VP9/AV1 playback. Detailed interpretation in research. |
| Android declarations on this unit | Awaiting codec list and OS/API. |
| Physical path / measured media | Awaiting cable, port, hub, USB function and current negotiated speed. Application throughput, sustained encoder speed and storage writes unmeasured. |

[Phone research](research/x6871.md) · [Host observations](experiments/1A/logs/capability-checks.txt)
