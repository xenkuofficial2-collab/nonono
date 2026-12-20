package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class k2pIL3F2 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ k2pIL3F2[] $VALUES;
    public static final k2pIL3F2 ANY;
    public static final k2pIL3F2 AUDIO;
    public static final k2pIL3F2 PATH;
    public static final k2pIL3F2 TRANSFORM;
    public static final k2pIL3F2 VISUAL;

    static {
        k2pIL3F2 k2pil3f2 = new k2pIL3F2("AUDIO", 0);
        AUDIO = k2pil3f2;
        k2pIL3F2 k2pil3f22 = new k2pIL3F2("VISUAL", 1);
        VISUAL = k2pil3f22;
        k2pIL3F2 k2pil3f23 = new k2pIL3F2("ANY", 2);
        ANY = k2pil3f23;
        k2pIL3F2 k2pil3f24 = new k2pIL3F2("TRANSFORM", 3);
        TRANSFORM = k2pil3f24;
        k2pIL3F2 k2pil3f25 = new k2pIL3F2("PATH", 4);
        PATH = k2pil3f25;
        k2pIL3F2[] k2pil3f2Arr = {k2pil3f2, k2pil3f22, k2pil3f23, k2pil3f24, k2pil3f25};
        $VALUES = k2pil3f2Arr;
        $ENTRIES = new OymPr(k2pil3f2Arr);
    }

    public static k2pIL3F2 valueOf(String str) {
        return (k2pIL3F2) Enum.valueOf(k2pIL3F2.class, str);
    }

    public static k2pIL3F2[] values() {
        return (k2pIL3F2[]) $VALUES.clone();
    }
}
