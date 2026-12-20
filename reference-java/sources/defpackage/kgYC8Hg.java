package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class kgYC8Hg {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ kgYC8Hg[] $VALUES;
    public static final kgYC8Hg ANGLE;
    public static final kgYC8Hg CENTER_X;
    public static final kgYC8Hg CENTER_Y;
    public static final LPUaOg Companion;
    public static final kgYC8Hg END;
    public static final kgYC8Hg START;
    private final String id;
    private final float max;
    private final float min;

    static {
        kgYC8Hg kgyc8hg = new kgYC8Hg("ANGLE", 0, "angle", -360.0f, 360.0f);
        ANGLE = kgyc8hg;
        kgYC8Hg kgyc8hg2 = new kgYC8Hg("CENTER_X", 1, "cx", -100.0f, 200.0f);
        CENTER_X = kgyc8hg2;
        kgYC8Hg kgyc8hg3 = new kgYC8Hg("CENTER_Y", 2, "cy", -100.0f, 200.0f);
        CENTER_Y = kgyc8hg3;
        kgYC8Hg kgyc8hg4 = new kgYC8Hg("START", 3, "start", -100.0f, 200.0f);
        START = kgyc8hg4;
        kgYC8Hg kgyc8hg5 = new kgYC8Hg("END", 4, "end", -100.0f, 200.0f);
        END = kgyc8hg5;
        kgYC8Hg[] kgyc8hgArr = {kgyc8hg, kgyc8hg2, kgyc8hg3, kgyc8hg4, kgyc8hg5};
        $VALUES = kgyc8hgArr;
        $ENTRIES = new OymPr(kgyc8hgArr);
        Companion = new LPUaOg();
    }

    public kgYC8Hg(String str, int i, String str2, float f, float f2) {
        this.id = str2;
        this.min = f;
        this.max = f2;
    }

    public static Da39ps f6rOkeW() {
        return $ENTRIES;
    }

    public static kgYC8Hg valueOf(String str) {
        return (kgYC8Hg) Enum.valueOf(kgYC8Hg.class, str);
    }

    public static kgYC8Hg[] values() {
        return (kgYC8Hg[]) $VALUES.clone();
    }

    public final float ezDzCv6() {
        return this.min;
    }

    public final String getId() {
        return this.id;
    }

    public final float whjgU() {
        return this.max;
    }
}
