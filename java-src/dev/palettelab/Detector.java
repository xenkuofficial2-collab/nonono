package dev.palettelab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Finds the flat colour shapes and dominant colours in a picture (the editor preview snapshot or a photo).
 * Pure Java on an ARGB int array so it can be tested off-device.
 *
 * Steps: shrink -> trim the empty border around the canvas -> k-means in OKLab -> merge near-identical
 * clusters -> smooth speckle -> connected components = shapes.
 */
public final class Detector {
    private Detector() { }

    public static final class Region {
        public int id;              // 1-based, biggest first
        public int color;           // 0xRRGGBB mean colour of the shape
        public float area;          // share of the (trimmed) picture, 0..1
        public float l, t, r, b;    // bounding box, 0..1 of the trimmed picture
        public boolean flat;        // true when the shape is one solid colour, false for gradients/photos
    }

    public static final class Swatch {
        public int color;           // 0xRRGGBB
        public float share;         // 0..1
    }

    public static final class Result {
        public final List<Region> regions = new ArrayList<Region>();
        public final List<Swatch> swatches = new ArrayList<Swatch>();
        /** Part of the source that was kept after trimming the empty border, in source pixels. */
        public int cropX, cropY, cropW, cropH;
        public int gw, gh;          // grid size used for regionAt
        public int[] regionAt;      // gw*gh, index into regions or -1
    }

    private static final int GRID = 200;

    public static Result run(int[] px, int w, int h) {
        Result res = new Result();
        res.cropX = 0; res.cropY = 0; res.cropW = w; res.cropH = h;
        if (px == null || w < 2 || h < 2) { res.gw = res.gh = 0; res.regionAt = new int[0]; return res; }

        // ---- 1. shrink to a small grid (box average) ----
        float sc = Math.min(1f, (float) GRID / Math.max(w, h));
        int gw = Math.max(2, Math.round(w * sc)), gh = Math.max(2, Math.round(h * sc));
        int[] g = new int[gw * gh];
        for (int y = 0; y < gh; y++) {
            int y0 = y * h / gh, y1 = Math.max(y0 + 1, (y + 1) * h / gh);
            int sy = Math.max(1, (y1 - y0) / 3);
            for (int x = 0; x < gw; x++) {
                int x0 = x * w / gw, x1 = Math.max(x0 + 1, (x + 1) * w / gw);
                int sx = Math.max(1, (x1 - x0) / 3);
                int r = 0, gg = 0, b = 0, n = 0;
                for (int yy = y0; yy < y1; yy += sy) for (int xx = x0; xx < x1; xx += sx) {
                    int c = px[yy * w + xx];
                    r += (c >> 16) & 255; gg += (c >> 8) & 255; b += c & 255; n++;
                }
                g[y * gw + x] = ((r / n) << 16) | ((gg / n) << 8) | (b / n);
            }
        }

        // ---- 2. trim the border that is one flat colour (empty canvas surround / letterbox) ----
        int tx0 = 0, ty0 = 0, tx1 = gw, ty1 = gh;
        int ref = cornerRef(g, gw, gh);
        int[] rowN = new int[gh], colN = new int[gw];
        for (int y = 0; y < gh; y++) for (int x = 0; x < gw; x++)
            if (rgbDist(g[y * gw + x], ref) > 26) { rowN[y]++; colN[x]++; }
        int rowMin = Math.max(1, gw / 50), colMin = Math.max(1, gh / 50);
        int fy0 = -1, fy1 = -1, fx0 = -1, fx1 = -1;
        for (int y = 0; y < gh; y++) if (rowN[y] >= rowMin) { if (fy0 < 0) fy0 = y; fy1 = y + 1; }
        for (int x = 0; x < gw; x++) if (colN[x] >= colMin) { if (fx0 < 0) fx0 = x; fx1 = x + 1; }
        if (fy0 >= 0 && fx0 >= 0) {
            long keep = (long) (fx1 - fx0) * (fy1 - fy0);
            if (keep >= 0.08 * gw * gh && keep < gw * gh) { tx0 = fx0; ty0 = fy0; tx1 = fx1; ty1 = fy1; }
        }
        if (tx0 != 0 || ty0 != 0 || tx1 != gw || ty1 != gh) {
            int nw = tx1 - tx0, nh = ty1 - ty0;
            int[] ng = new int[nw * nh];
            for (int y = 0; y < nh; y++) System.arraycopy(g, (y + ty0) * gw + tx0, ng, y * nw, nw);
            res.cropX = Math.round(tx0 * (float) w / gw);
            res.cropY = Math.round(ty0 * (float) h / gh);
            res.cropW = Math.max(1, Math.min(w - res.cropX, Math.round(nw * (float) w / gw)));
            res.cropH = Math.max(1, Math.min(h - res.cropY, Math.round(nh * (float) h / gh)));
            g = ng; gw = nw; gh = nh;
        }
        final int n = gw * gh;
        res.gw = gw; res.gh = gh;

        // ---- 3. OKLab ----
        float[] L = new float[n], A = new float[n], B = new float[n];
        for (int i = 0; i < n; i++) oklab(g[i], L, A, B, i);

        // ---- 4. k-means ----
        int K = 8;
        float[] cl = new float[K], ca = new float[K], cb = new float[K];
        int[] lab = new int[n];
        long seed = 12345;
        int first = n / 2;
        cl[0] = L[first]; ca[0] = A[first]; cb[0] = B[first];
        float[] best = new float[n];
        Arrays.fill(best, Float.MAX_VALUE);
        int k = 1;
        for (; k < K; k++) {
            double sum = 0;
            for (int i = 0; i < n; i++) {
                float d = d2(L[i], A[i], B[i], cl[k - 1], ca[k - 1], cb[k - 1]);
                if (d < best[i]) best[i] = d;
                sum += best[i];
            }
            if (sum < 1e-6) break;
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            double target = ((seed >>> 11) / (double) (1L << 53)) * sum, acc = 0;
            int pick = n - 1;
            for (int i = 0; i < n; i++) { acc += best[i]; if (acc >= target) { pick = i; break; } }
            cl[k] = L[pick]; ca[k] = A[pick]; cb[k] = B[pick];
        }
        K = k;
        int[] cnt = new int[K];
        for (int it = 0; it < 10; it++) {
            float[] sl = new float[K], sa = new float[K], sb = new float[K];
            Arrays.fill(cnt, 0);
            for (int i = 0; i < n; i++) {
                int bk = 0; float bd = Float.MAX_VALUE;
                for (int c = 0; c < K; c++) {
                    float d = d2(L[i], A[i], B[i], cl[c], ca[c], cb[c]);
                    if (d < bd) { bd = d; bk = c; }
                }
                lab[i] = bk; cnt[bk]++; sl[bk] += L[i]; sa[bk] += A[i]; sb[bk] += B[i];
            }
            for (int c = 0; c < K; c++) if (cnt[c] > 0) { cl[c] = sl[c] / cnt[c]; ca[c] = sa[c] / cnt[c]; cb[c] = sb[c] / cnt[c]; }
        }

        // ---- 5. merge clusters that look the same ----
        int[] map = new int[K];
        for (int c = 0; c < K; c++) map[c] = c;
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int a = 0; a < K; a++) {
                if (map[a] != a || cnt[a] == 0) continue;
                for (int b2 = a + 1; b2 < K; b2++) {
                    if (map[b2] != b2 || cnt[b2] == 0) continue;
                    if (d2(cl[a], ca[a], cb[a], cl[b2], ca[b2], cb[b2]) < 0.045f * 0.045f) {
                        int tot = cnt[a] + cnt[b2];
                        cl[a] = (cl[a] * cnt[a] + cl[b2] * cnt[b2]) / tot;
                        ca[a] = (ca[a] * cnt[a] + ca[b2] * cnt[b2]) / tot;
                        cb[a] = (cb[a] * cnt[a] + cb[b2] * cnt[b2]) / tot;
                        cnt[a] = tot; cnt[b2] = 0; map[b2] = a; changed = true;
                    }
                }
            }
        }
        for (int i = 0; i < n; i++) { int c = lab[i]; while (map[c] != c) c = map[c]; lab[i] = c; }

        // ---- 6. smooth speckle: 3x3 majority ----
        int[] sm = lab.clone();
        int[] vote = new int[K];
        for (int y = 1; y < gh - 1; y++) for (int x = 1; x < gw - 1; x++) {
            Arrays.fill(vote, 0);
            for (int dy = -1; dy <= 1; dy++) for (int dx = -1; dx <= 1; dx++) vote[lab[(y + dy) * gw + x + dx]]++;
            int bc = lab[y * gw + x], bv = vote[bc];
            for (int c = 0; c < K; c++) if (vote[c] > bv + 1) { bv = vote[c]; bc = c; }
            sm[y * gw + x] = bc;
        }
        lab = sm;

        // ---- 7. swatches (dominant colours) ----
        int[] pc = new int[K];
        long[] sr = new long[K], sg = new long[K], sbb = new long[K];
        for (int i = 0; i < n; i++) {
            int c = lab[i]; pc[c]++;
            sr[c] += (g[i] >> 16) & 255; sg[c] += (g[i] >> 8) & 255; sbb[c] += g[i] & 255;
        }
        for (int c = 0; c < K; c++) {
            if (pc[c] < n * 0.012) continue;
            Swatch s = new Swatch();
            s.share = pc[c] / (float) n;
            s.color = ((int) (sr[c] / pc[c]) << 16) | ((int) (sg[c] / pc[c]) << 8) | (int) (sbb[c] / pc[c]);
            res.swatches.add(s);
        }
        Collections.sort(res.swatches, new Comparator<Swatch>() {
            public int compare(Swatch a, Swatch b) { return Float.compare(b.share, a.share); }
        });

        // ---- 8. shapes = connected blobs of one cluster ----
        int[] comp = new int[n];
        Arrays.fill(comp, -1);
        int[] stack = new int[n];
        List<int[]> raw = new ArrayList<int[]>(); // {cluster, cells, x0,y0,x1,y1, id}
        List<float[]> sums = new ArrayList<float[]>();
        int minCells = Math.max(10, (int) (n * 0.005));
        int nid = 0;
        for (int s0 = 0; s0 < n; s0++) {
            if (comp[s0] != -1) continue;
            int c = lab[s0], sp = 0, cells = 0;
            int x0 = gw, y0 = gh, x1 = 0, y1 = 0;
            long r = 0, gg = 0, bl = 0;
            stack[sp++] = s0; comp[s0] = nid;
            while (sp > 0) {
                int i = stack[--sp];
                int x = i % gw, y = i / gw;
                cells++;
                if (x < x0) x0 = x; if (x + 1 > x1) x1 = x + 1;
                if (y < y0) y0 = y; if (y + 1 > y1) y1 = y + 1;
                r += (g[i] >> 16) & 255; gg += (g[i] >> 8) & 255; bl += g[i] & 255;
                if (x > 0 && comp[i - 1] == -1 && lab[i - 1] == c) { comp[i - 1] = nid; stack[sp++] = i - 1; }
                if (x < gw - 1 && comp[i + 1] == -1 && lab[i + 1] == c) { comp[i + 1] = nid; stack[sp++] = i + 1; }
                if (y > 0 && comp[i - gw] == -1 && lab[i - gw] == c) { comp[i - gw] = nid; stack[sp++] = i - gw; }
                if (y < gh - 1 && comp[i + gw] == -1 && lab[i + gw] == c) { comp[i + gw] = nid; stack[sp++] = i + gw; }
            }
            raw.add(new int[]{c, cells, x0, y0, x1, y1, nid});
            sums.add(new float[]{r / (float) cells, gg / (float) cells, bl / (float) cells});
            nid++;
        }
        List<Integer> order = new ArrayList<Integer>();
        for (int i = 0; i < raw.size(); i++) {
            int[] q = raw.get(i);
            int bw = q[4] - q[2], bh = q[5] - q[3];
            if (q[1] < minCells) continue;
            if (bw < 3 || bh < 3) continue;                                        // sliver
            if (q[1] < 0.12 * bw * bh && q[1] < 0.06 * n) continue;                 // thin outline / antialias ring
            order.add(i);
        }
        final List<int[]> rawF = raw;
        Collections.sort(order, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) { return rawF.get(b)[1] - rawF.get(a)[1]; }
        });
        if (order.size() > 14) order = new ArrayList<Integer>(order.subList(0, 14));
        int[] compToRegion = new int[raw.size()];
        Arrays.fill(compToRegion, -1);
        for (int ri = 0; ri < order.size(); ri++) {
            int ci = order.get(ri);
            int[] q = raw.get(ci);
            float[] m = sums.get(ci);
            Region rg = new Region();
            rg.id = ri + 1;
            rg.color = (Math.round(m[0]) << 16) | (Math.round(m[1]) << 8) | Math.round(m[2]);
            rg.area = q[1] / (float) n;
            rg.l = q[2] / (float) gw; rg.t = q[3] / (float) gh; rg.r = q[4] / (float) gw; rg.b = q[5] / (float) gh;
            // flat = pixels stay close to the shape's own mean colour
            float[] ml = new float[1], ma = new float[1], mb = new float[1];
            oklab(rg.color, ml, ma, mb, 0);
            double dev = 0; int cc = 0;
            for (int i = 0; i < n; i++) if (comp[i] == q[6]) { dev += Math.sqrt(d2(L[i], A[i], B[i], ml[0], ma[0], mb[0])); cc++; }
            rg.flat = cc > 0 && dev / cc < 0.03;
            res.regions.add(rg);
            compToRegion[ci] = ri;
        }
        res.regionAt = new int[n];
        for (int i = 0; i < n; i++) res.regionAt[i] = compToRegion[comp[i]];
        return res;
    }

    // ------------------------------------------------------------------ helpers

    private static int cornerRef(int[] g, int gw, int gh) {
        int[] pts = {0, gw - 1, (gh - 1) * gw, gh * gw - 1};
        int[] r = new int[4], gg = new int[4], b = new int[4];
        for (int i = 0; i < 4; i++) { r[i] = (g[pts[i]] >> 16) & 255; gg[i] = (g[pts[i]] >> 8) & 255; b[i] = g[pts[i]] & 255; }
        Arrays.sort(r); Arrays.sort(gg); Arrays.sort(b);
        return (((r[1] + r[2]) / 2) << 16) | (((gg[1] + gg[2]) / 2) << 8) | ((b[1] + b[2]) / 2);
    }

    private static int rgbDist(int a, int b) {
        int dr = ((a >> 16) & 255) - ((b >> 16) & 255), dg = ((a >> 8) & 255) - ((b >> 8) & 255), db = (a & 255) - (b & 255);
        return (int) Math.sqrt(dr * dr + dg * dg + db * db);
    }

    private static float d2(float l1, float a1, float b1, float l2, float a2, float b2) {
        float dl = l1 - l2, da = a1 - a2, db = b1 - b2;
        return dl * dl + da * da + db * db;
    }

    private static float lin(int v) {
        float c = v / 255f;
        return c <= 0.04045f ? c / 12.92f : (float) Math.pow((c + 0.055f) / 1.055f, 2.4f);
    }

    private static void oklab(int rgb, float[] L, float[] A, float[] B, int i) {
        float r = lin((rgb >> 16) & 255), g = lin((rgb >> 8) & 255), b = lin(rgb & 255);
        float l = (float) Math.cbrt(0.4122214708f * r + 0.5363325363f * g + 0.0514459929f * b);
        float m = (float) Math.cbrt(0.2119034982f * r + 0.6806995451f * g + 0.1073969566f * b);
        float s = (float) Math.cbrt(0.0883024619f * r + 0.2817188376f * g + 0.6299787005f * b);
        L[i] = 0.2104542553f * l + 0.7936177850f * m - 0.0040720468f * s;
        A[i] = 1.9779984951f * l - 2.4285922050f * m + 0.4505937099f * s;
        B[i] = 0.0259040371f * l + 0.7827717662f * m - 0.8086757660f * s;
    }
}
