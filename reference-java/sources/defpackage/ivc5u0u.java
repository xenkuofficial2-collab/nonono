package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ivc5u0u {
    public static final /* synthetic */ ivc5u0u[] AAWjF6fH;
    public static final ivc5u0u ADIKda;

    static {
        ivc5u0u ivc5u0uVar = new ivc5u0u("Horizontal", 0);
        ADIKda = ivc5u0uVar;
        AAWjF6fH = new ivc5u0u[]{ivc5u0uVar, new ivc5u0u("Vertical", 1)};
    }

    public static ivc5u0u valueOf(String str) {
        return (ivc5u0u) Enum.valueOf(ivc5u0u.class, str);
    }

    public static ivc5u0u[] values() {
        return (ivc5u0u[]) AAWjF6fH.clone();
    }
}
