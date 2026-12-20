package dev.palettelab;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Pure-Java port of palette.html (no Android dependencies, so it can be unit-tested on a JVM).
 * All colour math is OKLCH; see docs/PORTING_SPEC.md. Behaviour is checked against the original
 * JavaScript by test/run_tests.sh.
 */
public final class PaletteCore {
    private PaletteCore() {}

    public static final class Palette {
        public String name;
        public String mood;
        public int n;
        public double d;
        public boolean readable;
        public String[] cols;
    }

    private static final class Pub {
        String name, mood;
        int n, o;
        int[][] rgb;
    }

    private static final class Prof {
        final String n, m;
        final double l0, l1, c, h;
        final double[] fix;
        Prof(String n, String m, double l0, double l1, double c, double h, double[] fix) {
            this.n = n; this.m = m; this.l0 = l0; this.l1 = l1; this.c = c; this.h = h; this.fix = fix;
        }
    }

    // ---- tables copied verbatim from palette.html ----
    private static final String[] HARM_NAMES = {"Analogous", "Complementary", "Triad", "Split", "Tetrad", "Mono", "Wide", "Drift"};
    private static final double[][] HARM = {
        {0, -25, 25, -50, 50, 12}, {0, 180, 15, 195, -15, 165}, {0, 120, 240, 20, 140, 260}, {0, 150, 210, 20, 165, 225},
        {0, 90, 180, 270, 30, 210}, {0, 6, -6, 12, -12, 0}, {0, 60, 120, 180, 240, 300}, {0, 20, 40, 60, 80, 100}};
    private static final Prof[] PROF = {
        new Prof("soft", "Calm", .35, .92, .45, 0, null),
        new Prof("bold", "Bold", .3, .8, 1.3, 0, null),
        new Prof("pastel", "Pastel", .78, .96, .4, 0, null),
        new Prof("deep", "Dark", .15, .65, .8, 0, null),
        new Prof("earth", "Earthy", .3, .85, .5, 40, null),
        new Prof("neon", "Neon", .6, .9, 1.6, 0, null),
        new Prof("retro", "Vintage", .38, .88, .55, 15, null),
        new Prof("text on dark", "Calm", 0, 0, .8, 0, new double[]{.2, .93, .7, .5, .85, .6}),
        new Prof("text on light", "Calm", 0, 0, .8, 0, new double[]{.96, .3, .55, .45, .2, .7})};

    public static final String[] MOODS = {"All", "Easy to read", "Books & art", "Brands", "Screen themes", "Vision research",
        "Calm", "Bold", "Pastel", "Dark", "Earthy", "Neon", "Vintage"};

    // ---- colour helpers ----
    static double lin(double c) { return c <= .04045 ? c / 12.92 : Math.pow((c + .055) / 1.055, 2.4); }
    static double gam(double c) { return c <= .0031308 ? 12.92 * c : 1.055 * Math.pow(c, 1 / 2.4) - .055; }
    static double clamp(double v, double a, double b) { return Math.min(b, Math.max(a, v)); }
    static long round(double v) { return (long) Math.floor(v + .5); } // JS Math.round

    public static boolean validHex(String s) { return s != null && s.matches("^#[0-9a-fA-F]{6}$"); }

    public static int[] h2r(String h) {
        h = h.replace("#", "");
        if (h.length() == 3) {
            StringBuilder sb = new StringBuilder();
            for (char ch : h.toCharArray()) sb.append(ch).append(ch);
            h = sb.toString();
        }
        int n = Integer.parseInt(h, 16);
        return new int[]{(n >> 16) & 255, (n >> 8) & 255, n & 255};
    }

    public static String r2h(int[] a) {
        StringBuilder sb = new StringBuilder("#");
        for (int v : a) { String x = Integer.toHexString(v); if (x.length() < 2) sb.append('0'); sb.append(x); }
        return sb.toString();
    }

    /** sRGB -> OKLCH [L, C, H(deg)] */
    public static double[] r2l(int[] c) {
        double r = lin(c[0] / 255.0), g = lin(c[1] / 255.0), b = lin(c[2] / 255.0);
        double l = Math.cbrt(.4122214708 * r + .5363325363 * g + .0514459929 * b);
        double m = Math.cbrt(.2119034982 * r + .6806995451 * g + .1073969566 * b);
        double s = Math.cbrt(.0883024619 * r + .2817188376 * g + .6299787005 * b);
        double L = .2104542553 * l + .793617785 * m - .0040720468 * s;
        double A = 1.9779984951 * l - 2.428592205 * m + .4505937099 * s;
        double B = .0259040371 * l + .7827717662 * m - .808675766 * s;
        return new double[]{L, Math.hypot(A, B), (Math.atan2(B, A) * 180 / Math.PI + 360) % 360};
    }

    /** OKLCH -> sRGB, gamut-mapped by shrinking chroma x0.93 (same rule as the web version). */
    public static int[] l2r(double L, double C, double H) {
        for (;;) {
            double a = C * Math.cos(H * Math.PI / 180), b = C * Math.sin(H * Math.PI / 180);
            double l = Math.pow(L + .3963377774 * a + .2158037573 * b, 3);
            double m = Math.pow(L - .1055613458 * a - .0638541728 * b, 3);
            double s = Math.pow(L - .0894841775 * a - 1.291485548 * b, 3);
            double[] v = {4.0767416621 * l - 3.3077115913 * m + .2309699292 * s,
                -1.2684380046 * l + 2.6097574011 * m - .3413193965 * s,
                -.0041960863 * l - .7034186147 * m + 1.707614701 * s};
            boolean ok = C < .002;
            if (!ok) { ok = true; for (double x : v) if (!(x >= -.001 && x <= 1.001)) { ok = false; break; } }
            if (ok) {
                int[] out = new int[3];
                for (int i = 0; i < 3; i++) out[i] = (int) round(255 * gam(clamp(v[i], 0, 1)));
                return out;
            }
            C *= .93;
        }
    }

    static double lum(int[] c) { return .2126 * lin(c[0] / 255.0) + .7152 * lin(c[1] / 255.0) + .0722 * lin(c[2] / 255.0); }
    public static double contrast(int[] a, int[] b) {
        double x = lum(a), y = lum(b);
        return (Math.max(x, y) + .05) / (Math.min(x, y) + .05);
    }
    /** Readable text colour (black or white) for a background hex. */
    public static boolean inkIsBlack(String hex) {
        int[] c = h2r(hex);
        return contrast(c, new int[]{0, 0, 0}) > contrast(c, new int[]{255, 255, 255});
    }

    private static boolean readable(int[][] r, int n) {
        return n >= 5 ? contrast(r[0], r[1]) >= 4.5 && contrast(r[0], r[n - 1]) >= 3 : contrast(r[0], r[1]) >= 4.5;
    }

    // ---- published palettes ----
    private static List<Pub> PUB;
    private static float[] LAB;

    /** Parse the compact pack: entries "S<name>|rrggbb...;" where S = W Wada, M Met, B ColorBrewer, R brands, S screen themes. */
    public static synchronized void loadPack(String pack) {
        List<Pub> pubs = new ArrayList<Pub>();
        List<Float> labs = new ArrayList<Float>();
        int o = 0;
        for (String e : pack.trim().split(";")) {
            if (e.length() == 0) continue;
            int bar = e.indexOf('|');
            if (bar < 0) continue;
            String h = e.substring(0, bar), c = e.substring(bar + 1);
            String mood;
            switch (h.charAt(0)) {
                case 'W': case 'M': mood = "Books & art"; break;
                case 'B': mood = "Vision research"; break;
                case 'R': mood = "Brands"; break;
                default: mood = "Screen themes";
            }
            int n = c.length() / 6;
            Pub p = new Pub();
            p.name = h.substring(1); p.mood = mood; p.n = n; p.o = o; p.rgb = new int[n][];
            for (int i = 0; i < n; i++) {
                p.rgb[i] = h2r(c.substring(i * 6, i * 6 + 6));
                double[] lch = r2l(p.rgb[i]);
                labs.add((float) lch[0]);
                labs.add((float) (lch[1] * Math.cos(lch[2] * Math.PI / 180)));
                labs.add((float) (lch[1] * Math.sin(lch[2] * Math.PI / 180)));
            }
            o += n;
            pubs.add(p);
        }
        float[] arr = new float[labs.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = labs.get(i);
        PUB = pubs; LAB = arr;
    }

    public static int publishedCount() { return PUB == null ? 0 : PUB.size(); }

    private static double[] ab(double[] lch) {
        return new double[]{lch[0], lch[1] * Math.cos(lch[2] * Math.PI / 180), lch[1] * Math.sin(lch[2] * Math.PI / 180)};
    }

    /** Generate ~384 palettes from the base colour plus every published palette, closest to the base first. */
    public static List<Palette> gen(String base) {
        int[] bc = h2r(base);
        double[] lch0 = r2l(bc);
        double L0 = lch0[0], C0 = lch0[1], H0 = lch0[2];
        double[] bab = ab(lch0);
        List<Palette> out = new ArrayList<Palette>();
        for (int hi = 0; hi < HARM.length; hi++) {
            double[] an = HARM[hi];
            for (Prof p : PROF) {
                for (int n = 4; n <= 6; n++) {
                    int altMax = p.fix != null ? 1 : 2;
                    for (int alt = 0; alt < altMax; alt++) {
                        double[][] cols = new double[n][];
                        for (int i = 0; i < n; i++) {
                            double t = n > 1 ? (double) i / (n - 1) : 0;
                            double L = p.fix != null ? p.fix[i] : p.l0 + (p.l1 - p.l0) * t;
                            cols[i] = new double[]{L,
                                clamp(Math.max(C0, .03) * p.c * (.8 + .4 * Math.sin(i * 2.1)), .02, .37),
                                (H0 + an[i] + p.h + 360) % 360};
                        }
                        if (alt == 1) {
                            double[][] o = new double[n][];
                            int k = 0;
                            for (int i = 0, j = n - 1; i <= j; i++, j--) { o[k++] = cols[i]; if (i != j) o[k++] = cols[j]; }
                            cols = o;
                        }
                        int[][] rgb = new int[n][];
                        for (int i = 0; i < n; i++) rgb[i] = l2r(cols[i][0], cols[i][1], cols[i][2]);
                        int bi = 0; double bd = 9;
                        for (int i = 0; i < n; i++) {
                            double[] q = ab(r2l(rgb[i]));
                            double d = hypot3(q[0] - bab[0], q[1] - bab[1], q[2] - bab[2]);
                            if (d < bd) { bd = d; bi = i; }
                        }
                        rgb[bi] = bc;
                        Palette pal = new Palette();
                        pal.name = HARM_NAMES[hi] + " " + p.n; pal.mood = p.m; pal.n = n; pal.d = bd;
                        pal.readable = readable(rgb, n);
                        pal.cols = hexes(rgb);
                        out.add(pal);
                    }
                }
            }
        }
        if (PUB != null) {
            for (Pub P : PUB) {
                int bi = 0; double bd = 9;
                for (int k = 0; k < P.n; k++) {
                    int j = (P.o + k) * 3;
                    double dl = LAB[j] - bab[0], da = LAB[j + 1] - bab[1], db = LAB[j + 2] - bab[2];
                    double d = dl * dl + da * da + db * db;
                    if (d < bd) { bd = d; bi = k; }
                }
                int[][] rgb = P.rgb.clone();
                rgb[bi] = bc;
                Palette pal = new Palette();
                pal.name = P.name; pal.mood = P.mood; pal.n = P.n; pal.d = Math.sqrt(bd);
                pal.readable = readable(rgb, P.n);
                pal.cols = hexes(rgb);
                out.add(pal);
            }
        }
        Collections.sort(out, new Comparator<Palette>() { // stable, like JS Array.sort
            public int compare(Palette a, Palette b) { return Double.compare(a.d, b.d); }
        });
        return out;
    }

    private static double hypot3(double a, double b, double c) { return Math.sqrt(a * a + b * b + c * c); }

    private static String[] hexes(int[][] rgb) {
        String[] s = new String[rgb.length];
        for (int i = 0; i < s.length; i++) s[i] = r2h(rgb[i]);
        return s;
    }

    // ---- exports ----
    public static String exportHex(List<String> cols) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cols.size(); i++) { if (i > 0) sb.append(", "); sb.append(cols.get(i).toUpperCase()); }
        return sb.toString();
    }

    public static String exportCss(List<String> cols) {
        StringBuilder sb = new StringBuilder(":root{\n");
        for (int i = 0; i < cols.size(); i++) sb.append("  --color-").append(i + 1).append(": ").append(cols.get(i)).append(";\n");
        return sb.append("}").toString();
    }

    private static String num4(int v) {
        BigDecimal x = new BigDecimal(String.format(java.util.Locale.US, "%.4f", v / 255.0)).stripTrailingZeros();
        String s = x.toPlainString();
        return s;
    }

    /** ExtendScript that adds one guide solid per colour along the bottom 10% of the active comp. */
    public static String exportAeScript(List<String> cols) {
        StringBuilder arr = new StringBuilder("[");
        for (int i = 0; i < cols.size(); i++) {
            int[] c = h2r(cols.get(i));
            if (i > 0) arr.append(',');
            arr.append('[').append(num4(c[0])).append(',').append(num4(c[1])).append(',').append(num4(c[2])).append(']');
        }
        arr.append(']');
        return "var c=app.project.activeItem;\n"
            + "if(!(c instanceof CompItem)){alert(\"Open a composition first.\");}else{\n"
            + "app.beginUndoGroup(\"Place palette\");\n"
            + "var cols=" + arr + ";\n"
            + "var w=c.width/cols.length,h=Math.round(c.height*0.1);\n"
            + "for(var i=0;i<cols.length;i++){var l=c.layers.addSolid(cols[i],\"Color \"+(i+1),Math.round(w),h,1);\n"
            + "l.property(\"Position\").setValue([w*(i+0.5),c.height-h/2]);l.guideLayer=true;}\n"
            + "app.endUndoGroup();}";
    }

    /** Adobe Swatch Exchange (.ase): ASEF 1.0, one global RGB colour block per swatch. */
    public static byte[] exportAse(List<String> cols) {
        try {
            ByteArrayOutputStream blocks = new ByteArrayOutputStream();
            DataOutputStream bo = new DataOutputStream(blocks);
            for (int i = 0; i < cols.size(); i++) {
                String nm = "Color " + (i + 1);
                ByteArrayOutputStream body = new ByteArrayOutputStream();
                DataOutputStream d = new DataOutputStream(body);
                d.writeShort(nm.length() + 1);
                for (char ch : nm.toCharArray()) d.writeShort(ch);
                d.writeShort(0);
                d.writeBytes("RGB ");
                int[] c = h2r(cols.get(i));
                for (int v : c) d.writeFloat(v / 255f);
                d.writeShort(0);
                bo.writeShort(1);
                bo.writeInt(body.size());
                bo.write(body.toByteArray());
            }
            ByteArrayOutputStream all = new ByteArrayOutputStream();
            DataOutputStream ao = new DataOutputStream(all);
            ao.writeBytes("ASEF");
            ao.writeShort(1); ao.writeShort(0);
            ao.writeInt(cols.size());
            ao.write(blocks.toByteArray());
            return all.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
