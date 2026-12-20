package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class dwPVNkpZ3 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ dwPVNkpZ3[] $VALUES;
    public static final dwPVNkpZ3 AS_TYPED;
    public static final dwPVNkpZ3 LOWER;
    public static final dwPVNkpZ3 TITLE;
    public static final dwPVNkpZ3 UPPER;

    static {
        dwPVNkpZ3 dwpvnkpz3 = new dwPVNkpZ3("AS_TYPED", 0);
        AS_TYPED = dwpvnkpz3;
        dwPVNkpZ3 dwpvnkpz32 = new dwPVNkpZ3("UPPER", 1);
        UPPER = dwpvnkpz32;
        dwPVNkpZ3 dwpvnkpz33 = new dwPVNkpZ3("LOWER", 2);
        LOWER = dwpvnkpz33;
        dwPVNkpZ3 dwpvnkpz34 = new dwPVNkpZ3("TITLE", 3);
        TITLE = dwpvnkpz34;
        dwPVNkpZ3[] dwpvnkpz3Arr = {dwpvnkpz3, dwpvnkpz32, dwpvnkpz33, dwpvnkpz34};
        $VALUES = dwpvnkpz3Arr;
        $ENTRIES = new OymPr(dwpvnkpz3Arr);
    }

    public static Da39ps f6rOkeW() {
        return $ENTRIES;
    }

    public static dwPVNkpZ3 valueOf(String str) {
        return (dwPVNkpZ3) Enum.valueOf(dwPVNkpZ3.class, str);
    }

    public static dwPVNkpZ3[] values() {
        return (dwPVNkpZ3[]) $VALUES.clone();
    }
}
