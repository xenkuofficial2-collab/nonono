package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class VYOb3qYYf {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ VYOb3qYYf[] $VALUES;
    public static final mBbMGb Companion;
    public static final VYOb3qYYf EXPANSION;
    public static final VYOb3qYYf FEATHER;
    public static final VYOb3qYYf OPACITY;

    /* renamed from: default, reason: not valid java name */
    private final float f0default;
    private final String id;
    private final float max;
    private final float min;
    private final UDE2xvbm unit;

    static {
        UDE2xvbm uDE2xvbm = UDE2xvbm.PIXELS;
        VYOb3qYYf vYOb3qYYf = new VYOb3qYYf("FEATHER", 0, "feather", TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm);
        FEATHER = vYOb3qYYf;
        VYOb3qYYf vYOb3qYYf2 = new VYOb3qYYf("OPACITY", 1, "opacity", TimelineKeyframeEngine.ezDzCv6, 100.0f, 100.0f, UDE2xvbm.PERCENT);
        OPACITY = vYOb3qYYf2;
        VYOb3qYYf vYOb3qYYf3 = new VYOb3qYYf("EXPANSION", 2, "expansion", -1000.0f, 1000.0f, TimelineKeyframeEngine.ezDzCv6, uDE2xvbm);
        EXPANSION = vYOb3qYYf3;
        VYOb3qYYf[] vYOb3qYYfArr = {vYOb3qYYf, vYOb3qYYf2, vYOb3qYYf3};
        $VALUES = vYOb3qYYfArr;
        $ENTRIES = new OymPr(vYOb3qYYfArr);
        Companion = new mBbMGb();
    }

    public VYOb3qYYf(String str, int i, String str2, float f, float f2, float f3, UDE2xvbm uDE2xvbm) {
        this.id = str2;
        this.min = f;
        this.max = f2;
        this.f0default = f3;
        this.unit = uDE2xvbm;
    }

    public static VYOb3qYYf valueOf(String str) {
        return (VYOb3qYYf) Enum.valueOf(VYOb3qYYf.class, str);
    }

    public static VYOb3qYYf[] values() {
        return (VYOb3qYYf[]) $VALUES.clone();
    }

    public static Da39ps whjgU() {
        return $ENTRIES;
    }

    public final float ezDzCv6() {
        return this.max;
    }

    public final float f6rOkeW() {
        return this.f0default;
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
