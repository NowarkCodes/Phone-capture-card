# ADR 0001 · Evaluate both raw phone encoding and encoded packet reuse
Date: 2026-11-28. Status: Experimental.

**Context and problem.** Moving encoding may relieve a constrained PC, but extracting and sending raw frames can consume the same resources as gameplay. Identify a meaningful win at comparable quality.

**Alternatives.** Raw NV12, host hardware encode with phone-side muxing, conventional local recording, and conditional lightweight compression.

**Decision.** Use single-display silent 720p30 SDR as the first target. Benchmark the raw and encoded paths independently against the best acceptable local baseline and no-recording control. Record the best local hardware configuration actually available.

**Evidence.** API and bandwidth sources, calculations and the original gates are retained in [discovery-log.txt](../discovery-log.txt). Identifying the X6871 adds a test device but no comparative performance result.

**Trade-offs and consequences.** This isolates video costs and delays synchronized audio and UI. Raw NV12 needs 331.776 Mb/s plus margin. The proposed gate is at least 10% lower p99 game frame time beyond run variation, under 0.5% missed recording frames and a stable playable hour at comparable quality. Replicate before generalization.

**Reconsider when** measured readback, transport, thermals, quality or host comparisons invalidate the hypothesis on the target equipment. Keep device-specific failures alongside successful runs.
