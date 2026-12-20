package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DKOdLT {
    public static final /* synthetic */ DKOdLT[] AAWjF6fH;
    public static final DKOdLT ADIKda;

    static {
        DKOdLT dKOdLT = new DKOdLT("DEFAULT", 0);
        ADIKda = dKOdLT;
        AAWjF6fH = new DKOdLT[]{dKOdLT, new DKOdLT("SIGNED", 1), new DKOdLT("FIXED", 2)};
    }

    public static DKOdLT valueOf(String str) {
        return (DKOdLT) Enum.valueOf(DKOdLT.class, str);
    }

    public static DKOdLT[] values() {
        return (DKOdLT[]) AAWjF6fH.clone();
    }
}
