package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TjRrM3 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ TjRrM3[] $VALUES;
    public static final TjRrM3 AMPLITUDE;
    public static final TjRrM3 ANGLE;
    public static final TjRrM3 CORNER;
    public static final hSZXmW Companion;
    public static final TjRrM3 DEPTH;
    public static final TjRrM3 HEAD;
    public static final TjRrM3 HEIGHT;
    public static final TjRrM3 HUB;
    public static final TjRrM3 POINTS;
    public static final TjRrM3 SHAFT;
    public static final TjRrM3 STROKE;
    public static final TjRrM3 SWEEP;
    public static final TjRrM3 THICKNESS;
    public static final TjRrM3 TIP;
    public static final TjRrM3 WIDTH;
    private final String id;

    static {
        TjRrM3 tjRrM3 = new TjRrM3("POINTS", 0, "points");
        POINTS = tjRrM3;
        TjRrM3 tjRrM32 = new TjRrM3("DEPTH", 1, "depth");
        DEPTH = tjRrM32;
        TjRrM3 tjRrM33 = new TjRrM3("CORNER", 2, "corner");
        CORNER = tjRrM33;
        TjRrM3 tjRrM34 = new TjRrM3("THICKNESS", 3, "thickness");
        THICKNESS = tjRrM34;
        TjRrM3 tjRrM35 = new TjRrM3("SWEEP", 4, "sweep");
        SWEEP = tjRrM35;
        TjRrM3 tjRrM36 = new TjRrM3("ANGLE", 5, "angle");
        ANGLE = tjRrM36;
        TjRrM3 tjRrM37 = new TjRrM3("HEAD", 6, "head");
        HEAD = tjRrM37;
        TjRrM3 tjRrM38 = new TjRrM3("SHAFT", 7, "shaft");
        SHAFT = tjRrM38;
        TjRrM3 tjRrM39 = new TjRrM3("TIP", 8, "tip");
        TIP = tjRrM39;
        TjRrM3 tjRrM310 = new TjRrM3("AMPLITUDE", 9, "amp");
        AMPLITUDE = tjRrM310;
        TjRrM3 tjRrM311 = new TjRrM3("HUB", 10, "hub");
        HUB = tjRrM311;
        TjRrM3 tjRrM312 = new TjRrM3("WIDTH", 11, "width");
        WIDTH = tjRrM312;
        TjRrM3 tjRrM313 = new TjRrM3("HEIGHT", 12, "height");
        HEIGHT = tjRrM313;
        TjRrM3 tjRrM314 = new TjRrM3("STROKE", 13, "stroke");
        STROKE = tjRrM314;
        TjRrM3[] tjRrM3Arr = {tjRrM3, tjRrM32, tjRrM33, tjRrM34, tjRrM35, tjRrM36, tjRrM37, tjRrM38, tjRrM39, tjRrM310, tjRrM311, tjRrM312, tjRrM313, tjRrM314};
        $VALUES = tjRrM3Arr;
        $ENTRIES = new OymPr(tjRrM3Arr);
        Companion = new hSZXmW();
    }

    public TjRrM3(String str, int i, String str2) {
        this.id = str2;
    }

    public static Da39ps f6rOkeW() {
        return $ENTRIES;
    }

    public static TjRrM3 valueOf(String str) {
        return (TjRrM3) Enum.valueOf(TjRrM3.class, str);
    }

    public static TjRrM3[] values() {
        return (TjRrM3[]) $VALUES.clone();
    }

    public final String getId() {
        return this.id;
    }
}
