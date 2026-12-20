package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class bCU4c2 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ bCU4c2[] $VALUES;
    public static final bCU4c2 POSITION;
    public static final bCU4c2 SIMILARITY;

    static {
        bCU4c2 bcu4c2 = new bCU4c2("POSITION", 0);
        POSITION = bcu4c2;
        bCU4c2 bcu4c22 = new bCU4c2("SIMILARITY", 1);
        SIMILARITY = bcu4c22;
        bCU4c2[] bcu4c2Arr = {bcu4c2, bcu4c22};
        $VALUES = bcu4c2Arr;
        $ENTRIES = new OymPr(bcu4c2Arr);
    }

    public static Da39ps f6rOkeW() {
        return $ENTRIES;
    }

    public static bCU4c2 valueOf(String str) {
        return (bCU4c2) Enum.valueOf(bCU4c2.class, str);
    }

    public static bCU4c2[] values() {
        return (bCU4c2[]) $VALUES.clone();
    }
}
