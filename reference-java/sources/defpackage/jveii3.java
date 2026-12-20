package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class jveii3 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ jveii3[] $VALUES;
    public static final jveii3 IN;
    public static final jveii3 IN_OUT;
    public static final jveii3 OUT;

    static {
        jveii3 jveii3Var = new jveii3("OUT", 0);
        OUT = jveii3Var;
        jveii3 jveii3Var2 = new jveii3("IN", 1);
        IN = jveii3Var2;
        jveii3 jveii3Var3 = new jveii3("IN_OUT", 2);
        IN_OUT = jveii3Var3;
        jveii3[] jveii3VarArr = {jveii3Var, jveii3Var2, jveii3Var3};
        $VALUES = jveii3VarArr;
        $ENTRIES = new OymPr(jveii3VarArr);
    }

    public static jveii3 valueOf(String str) {
        return (jveii3) Enum.valueOf(jveii3.class, str);
    }

    public static jveii3[] values() {
        return (jveii3[]) $VALUES.clone();
    }
}
