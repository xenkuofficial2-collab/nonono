package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class lzfJt10 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ lzfJt10[] $VALUES;
    public static final lzfJt10 CAP;
    public static final int CAP_BUTT = 0;
    public static final int CAP_ROUND = 1;
    public static final int CAP_SQUARE = 2;
    public static final XfopDPwu Companion;
    public static final lzfJt10 DASH;
    public static final lzfJt10 DASH_OFFSET;
    public static final lzfJt10 GAP;
    public static final lzfJt10 JOIN;
    public static final int JOIN_BEVEL = 2;
    public static final int JOIN_MITER = 0;
    public static final int JOIN_ROUND = 1;
    public static final lzfJt10 STROKE_WIDTH;
    public static final lzfJt10 TAPER_EASE;
    public static final lzfJt10 TAPER_END;
    public static final lzfJt10 TAPER_START;
    public static final lzfJt10 TRIM_END;
    public static final lzfJt10 TRIM_OFFSET;
    public static final lzfJt10 TRIM_START;

    /* renamed from: default, reason: not valid java name */
    private final float f1default;
    private final String id;
    private final float max;
    private final float min;
    private final UDE2xvbm unit;

    static {
        UDE2xvbm uDE2xvbm = UDE2xvbm.PIXELS;
        lzfJt10 lzfjt10 = new lzfJt10("STROKE_WIDTH", 0, "strokeWidth", TimelineKeyframeEngine.ezDzCv6, 200.0f, 6.0f, uDE2xvbm);
        STROKE_WIDTH = lzfjt10;
        UDE2xvbm uDE2xvbm2 = UDE2xvbm.CHOICE;
        lzfJt10 lzfjt102 = new lzfJt10("CAP", 1, "cap", TimelineKeyframeEngine.ezDzCv6, 2.0f, 1.0f, uDE2xvbm2);
        CAP = lzfjt102;
        lzfJt10 lzfjt103 = new lzfJt10("JOIN", 2, "join", TimelineKeyframeEngine.ezDzCv6, 2.0f, 1.0f, uDE2xvbm2);
        JOIN = lzfjt103;
        lzfJt10 lzfjt104 = new lzfJt10("DASH", 3, "dash", TimelineKeyframeEngine.ezDzCv6, 500.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm);
        DASH = lzfjt104;
        lzfJt10 lzfjt105 = new lzfJt10("GAP", 4, "gap", TimelineKeyframeEngine.ezDzCv6, 500.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm);
        GAP = lzfjt105;
        lzfJt10 lzfjt106 = new lzfJt10("DASH_OFFSET", 5, "dashOffset", -1000.0f, 1000.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm);
        DASH_OFFSET = lzfjt106;
        UDE2xvbm uDE2xvbm3 = UDE2xvbm.PERCENT;
        lzfJt10 lzfjt107 = new lzfJt10("TAPER_START", 6, "taperStart", TimelineKeyframeEngine.ezDzCv6, 100.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm3);
        TAPER_START = lzfjt107;
        lzfJt10 lzfjt108 = new lzfJt10("TAPER_END", 7, "taperEnd", TimelineKeyframeEngine.ezDzCv6, 100.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm3);
        TAPER_END = lzfjt108;
        lzfJt10 lzfjt109 = new lzfJt10("TAPER_EASE", 8, "taperEase", TimelineKeyframeEngine.ezDzCv6, 100.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm3);
        TAPER_EASE = lzfjt109;
        lzfJt10 lzfjt1010 = new lzfJt10("TRIM_START", 9, "trimStart", TimelineKeyframeEngine.ezDzCv6, 100.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm3);
        TRIM_START = lzfjt1010;
        lzfJt10 lzfjt1011 = new lzfJt10("TRIM_END", 10, "trimEnd", TimelineKeyframeEngine.ezDzCv6, 100.0f, 100.0f, uDE2xvbm3);
        TRIM_END = lzfjt1011;
        lzfJt10 lzfjt1012 = new lzfJt10("TRIM_OFFSET", 11, "trimOffset", -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, UDE2xvbm.DEGREES);
        TRIM_OFFSET = lzfjt1012;
        lzfJt10[] lzfjt10Arr = {lzfjt10, lzfjt102, lzfjt103, lzfjt104, lzfjt105, lzfjt106, lzfjt107, lzfjt108, lzfjt109, lzfjt1010, lzfjt1011, lzfjt1012};
        $VALUES = lzfjt10Arr;
        $ENTRIES = new OymPr(lzfjt10Arr);
        Companion = new XfopDPwu();
    }

    public lzfJt10(String str, int i, String str2, float f, float f2, float f3, UDE2xvbm uDE2xvbm) {
        this.id = str2;
        this.min = f;
        this.max = f2;
        this.f1default = f3;
        this.unit = uDE2xvbm;
    }

    public static lzfJt10 valueOf(String str) {
        return (lzfJt10) Enum.valueOf(lzfJt10.class, str);
    }

    public static lzfJt10[] values() {
        return (lzfJt10[]) $VALUES.clone();
    }

    public static Da39ps whjgU() {
        return $ENTRIES;
    }

    public final float ezDzCv6() {
        return this.max;
    }

    public final float f6rOkeW() {
        return this.f1default;
    }

    public final String getId() {
        return this.id;
    }

    public final UDE2xvbm l844Z() {
        return this.unit;
    }

    public final float ul9uLJUM() {
        return this.min;
    }
}
