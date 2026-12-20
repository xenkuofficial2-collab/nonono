# Performance notes

## Applied (batch 1) — identical output, less work
- `GLRender_qcMlACWN.HyZdy()`: per-byte `ByteBuffer.get(i)` copy loop replaced with one bulk `get(byte[])`.
- `GLRender_aj514aF.HFMOOd6dn()`: removed `glFinish()` that sat directly before `glReadPixels` (which already waits).

## Candidates, not yet applied (static analysis only — profile on a device first)
- `GLRender_aj514aF` / `lIOc7qPJY.efpUr`: `allocateDirect` on every call -> reuse one buffer.
- `sjskmuBh`: byte-by-byte zeroing of a buffer that `glReadPixels` overwrites anyway.
- `lntaN`: blocking `glReadPixels` in the render path -> PBO + fence readback.
- No frame cache was found: add a bounded LRU of rendered preview frames.

`PreRenderCacheManager` is only a redraw trigger, not a cache.
