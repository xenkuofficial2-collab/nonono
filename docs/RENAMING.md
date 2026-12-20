# Class renaming: what's actually known vs guessed

1,488 of ~11,450 obfuscated top-level classes were renamed. Three confidence tiers — check which
one a name falls into before trusting it:

## Tier 1 — Specific, verified (11 classes)
Traced by hand: followed what `MainActivity` calls, read the decompiled Java, matched library
API calls and string literals to confirm purpose. High confidence.
`TimelineKeyframeEngine`, `EffectShapeDefinitions`, `DepthMeshTextureRenderer`,
`ModelVideoImportPipeline`, `AssetFileNaming`, `PoseLandmarkData`, `BillingSubscriptionManager`,
`VideoFileProbe`, `DeviceTrustCheck`, `BitmapEffectRenderer_Merged`, `AudioDecodeAAC_Merged`
(the last two are R8-merged — mix real app code with unrelated library internals under one name).

## Tier 2 — Category only, NOT specific purpose (1,477 classes)
Renamed `<Category>_<originalObfuscatedName>` — e.g. `Graphics_Ac1xaIjt9`. This means static
analysis found evidence (an API call, a string literal) that the class belongs to that *category*
(graphics, pose tracking, ads, etc.) — it does NOT mean its specific function is known. Don't
read "UI_xyz" as "this is definitely the settings screen" — it means "this touches
Android UI APIs somewhere." Useful for filtering what to open, not a confirmed spec.

## Tier 3 — Untouched (~9,960 classes)
No distinguishing evidence found. Still their original random names. This is most of the app —
expect to trace these the same way Tier 1 was done: read what calls them, check `reference-java/`,
confirm with evidence before renaming.

See `reports/rename_map.csv` for the full old→new mapping, and `reports/class_categories.csv`
for the evidence behind every category assignment.
