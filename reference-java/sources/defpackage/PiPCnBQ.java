package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PiPCnBQ {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ PiPCnBQ[] $VALUES;
    public static final PiPCnBQ ANCHOR_X;
    public static final PiPCnBQ ANCHOR_Y;
    public static final PiPCnBQ OPACITY;
    public static final PiPCnBQ POSITION_X;
    public static final PiPCnBQ POSITION_Y;
    public static final PiPCnBQ POSITION_Z;
    public static final PiPCnBQ ROTATION;
    public static final PiPCnBQ ROTATION_X;
    public static final PiPCnBQ ROTATION_Y;
    public static final PiPCnBQ SCALE_X;
    public static final PiPCnBQ SCALE_Y;
    private final float defaultValue;
    private final String displayName;
    private final float maxValue;
    private final float minValue;
    private final float step;
    private final String unit;

    static {
        PiPCnBQ piPCnBQ = new PiPCnBQ("POSITION_X", 0, "Position X", "px", TimelineKeyframeEngine.ezDzCv6, -2.1474836E9f, 2.1474836E9f, 1.0f);
        POSITION_X = piPCnBQ;
        PiPCnBQ piPCnBQ2 = new PiPCnBQ("POSITION_Y", 1, "Position Y", "px", TimelineKeyframeEngine.ezDzCv6, -2.1474836E9f, 2.1474836E9f, 1.0f);
        POSITION_Y = piPCnBQ2;
        PiPCnBQ piPCnBQ3 = new PiPCnBQ("POSITION_Z", 2, "Position Z", "px", TimelineKeyframeEngine.ezDzCv6, -2.1474836E9f, 2.1474836E9f, 1.0f);
        POSITION_Z = piPCnBQ3;
        PiPCnBQ piPCnBQ4 = new PiPCnBQ("SCALE_X", 3, "Scale X", "%", 100.0f, -10000.0f, 10000.0f, 0.5f);
        SCALE_X = piPCnBQ4;
        PiPCnBQ piPCnBQ5 = new PiPCnBQ("SCALE_Y", 4, "Scale Y", "%", 100.0f, -10000.0f, 10000.0f, 0.5f);
        SCALE_Y = piPCnBQ5;
        PiPCnBQ piPCnBQ6 = new PiPCnBQ("ROTATION", 5, "Rotation", "°", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, 1.0f);
        ROTATION = piPCnBQ6;
        PiPCnBQ piPCnBQ7 = new PiPCnBQ("ROTATION_X", 6, "Rotation X", "°", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, 1.0f);
        ROTATION_X = piPCnBQ7;
        PiPCnBQ piPCnBQ8 = new PiPCnBQ("ROTATION_Y", 7, "Rotation Y", "°", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, 1.0f);
        ROTATION_Y = piPCnBQ8;
        PiPCnBQ piPCnBQ9 = new PiPCnBQ("OPACITY", 8, "Opacity", "%", 100.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f, 0.5f);
        OPACITY = piPCnBQ9;
        PiPCnBQ piPCnBQ10 = new PiPCnBQ("ANCHOR_X", 9, "Anchor X", "%", 50.0f, -2.1474836E9f, 2.1474836E9f, 0.5f);
        ANCHOR_X = piPCnBQ10;
        PiPCnBQ piPCnBQ11 = new PiPCnBQ("ANCHOR_Y", 10, "Anchor Y", "%", 50.0f, -2.1474836E9f, 2.1474836E9f, 0.5f);
        ANCHOR_Y = piPCnBQ11;
        PiPCnBQ[] piPCnBQArr = {piPCnBQ, piPCnBQ2, piPCnBQ3, piPCnBQ4, piPCnBQ5, piPCnBQ6, piPCnBQ7, piPCnBQ8, piPCnBQ9, piPCnBQ10, piPCnBQ11};
        $VALUES = piPCnBQArr;
        $ENTRIES = new OymPr(piPCnBQArr);
    }

    public PiPCnBQ(String str, int i, String str2, String str3, float f, float f2, float f3, float f4) {
        this.displayName = str2;
        this.unit = str3;
        this.defaultValue = f;
        this.minValue = f2;
        this.maxValue = f3;
        this.step = f4;
    }

    public static Da39ps ezDzCv6() {
        return $ENTRIES;
    }

    public static PiPCnBQ valueOf(String str) {
        return (PiPCnBQ) Enum.valueOf(PiPCnBQ.class, str);
    }

    public static PiPCnBQ[] values() {
        return (PiPCnBQ[]) $VALUES.clone();
    }

    public final String f6rOkeW() {
        return this.displayName;
    }

    public final float l844Z() {
        return this.minValue;
    }

    public final float ul9uLJUM() {
        return this.maxValue;
    }

    public final yLL1s whjgU() {
        return new yLL1s((int) this.minValue, (int) this.maxValue, 1);
    }
}
