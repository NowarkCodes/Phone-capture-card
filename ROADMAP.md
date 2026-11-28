# Roadmap
| Stage | Dependency and exit evidence |
|---|---|
| 0 Discovery | Identify alternatives, bandwidth budget and falsifiable performance gates. Recorded. |
| 1A Audit | Inventory existing PC, phone, tools, physical link and usable/declared capabilities or their documented limitations. |
| 1B Local baseline | With audited PC, repeat a representative game workload with capture off, x264 and each usable local hardware encoder. Match quality and record run variation. |
| 1C Transport | With audited connection, measure PC-to-phone application payload, stalls and host cost. Select feasible profiles or record rejection for this path. |
| 1D Android encoder | With an identified codec, feed synthetic timestamped frames, validate file, color, pacing and sustained operation. Independent of PC capture. |
| 1E Integration | Combine qualifying stages. Isolate capture, conversion, readback and send costs before enabling end-to-end recording. Test bounded queues and file integrity. |
| 1F Comparison | Compare viable paths against 1B at matched quality. Apply the original gates and replicate before generalization. |
| Prototype | After evidence of value, make a reproducible recording workflow with synchronized audio. |
| MVP | Verify pairing, controls, recoverable recording and setup on representative low-end hardware. |
| Alpha / beta | Expand tested compatibility and usability; qualify replay or streaming separately. |
| Production | Document supported configurations and verify reliability, privacy, distribution and license obligations. |
