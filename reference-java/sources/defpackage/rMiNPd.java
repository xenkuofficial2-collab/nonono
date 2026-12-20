package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class rMiNPd {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ rMiNPd[] $VALUES;
    public static final rMiNPd ADJUSTMENT;
    public static final rMiNPd AUDIO;
    public static final rMiNPd CAMERA;
    public static final rMiNPd GROUP;
    public static final rMiNPd IMAGE;
    public static final rMiNPd LIGHT;
    public static final rMiNPd MODEL3D;
    public static final rMiNPd NULL;
    public static final rMiNPd SHAPE;
    public static final rMiNPd SOLID;
    public static final rMiNPd TEXT;
    public static final rMiNPd VECTOR;
    public static final rMiNPd VIDEO;
    private final String displayName;

    static {
        rMiNPd rminpd = new rMiNPd("IMAGE", 0, "Image");
        IMAGE = rminpd;
        rMiNPd rminpd2 = new rMiNPd("VIDEO", 1, "Video");
        VIDEO = rminpd2;
        rMiNPd rminpd3 = new rMiNPd("AUDIO", 2, "Audio");
        AUDIO = rminpd3;
        rMiNPd rminpd4 = new rMiNPd("SHAPE", 3, "Shape");
        SHAPE = rminpd4;
        rMiNPd rminpd5 = new rMiNPd("SOLID", 4, "Solid");
        SOLID = rminpd5;
        rMiNPd rminpd6 = new rMiNPd("TEXT", 5, "Text");
        TEXT = rminpd6;
        rMiNPd rminpd7 = new rMiNPd("NULL", 6, "Null");
        NULL = rminpd7;
        rMiNPd rminpd8 = new rMiNPd("ADJUSTMENT", 7, "Adjustment");
        ADJUSTMENT = rminpd8;
        rMiNPd rminpd9 = new rMiNPd("GROUP", 8, "Group");
        GROUP = rminpd9;
        rMiNPd rminpd10 = new rMiNPd("CAMERA", 9, "Camera");
        CAMERA = rminpd10;
        rMiNPd rminpd11 = new rMiNPd("LIGHT", 10, "Light");
        LIGHT = rminpd11;
        rMiNPd rminpd12 = new rMiNPd("VECTOR", 11, "Vector");
        VECTOR = rminpd12;
        rMiNPd rminpd13 = new rMiNPd("MODEL3D", 12, "3D Model");
        MODEL3D = rminpd13;
        rMiNPd[] rminpdArr = {rminpd, rminpd2, rminpd3, rminpd4, rminpd5, rminpd6, rminpd7, rminpd8, rminpd9, rminpd10, rminpd11, rminpd12, rminpd13};
        $VALUES = rminpdArr;
        $ENTRIES = new OymPr(rminpdArr);
    }

    public rMiNPd(String str, int i, String str2) {
        this.displayName = str2;
    }

    public static rMiNPd valueOf(String str) {
        return (rMiNPd) Enum.valueOf(rMiNPd.class, str);
    }

    public static rMiNPd[] values() {
        return (rMiNPd[]) $VALUES.clone();
    }

    public final String f6rOkeW() {
        return this.displayName;
    }
}
