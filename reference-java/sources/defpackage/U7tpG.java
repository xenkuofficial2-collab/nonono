package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class U7tpG {
    public static final U7tpG AAWjF6fH;
    public static final U7tpG ADIKda;
    public static final /* synthetic */ U7tpG[] ETXmI;
    public static final U7tpG QVd7WzeM;

    static {
        U7tpG u7tpG = new U7tpG("Unknown", 0);
        ADIKda = u7tpG;
        U7tpG u7tpG2 = new U7tpG("Dispatching", 1);
        AAWjF6fH = u7tpG2;
        U7tpG u7tpG3 = new U7tpG("NotDispatching", 2);
        QVd7WzeM = u7tpG3;
        ETXmI = new U7tpG[]{u7tpG, u7tpG2, u7tpG3};
    }

    public static U7tpG valueOf(String str) {
        return (U7tpG) Enum.valueOf(U7tpG.class, str);
    }

    public static U7tpG[] values() {
        return (U7tpG[]) ETXmI.clone();
    }
}
