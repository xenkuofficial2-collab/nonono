package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yggopN {
    public static final yggopN AAWjF6fH;
    public static final yggopN ADIKda;
    public static final /* synthetic */ yggopN[] QVd7WzeM;

    static {
        yggopN yggopn = new yggopN("BoundReached", 0);
        ADIKda = yggopn;
        yggopN yggopn2 = new yggopN("Finished", 1);
        AAWjF6fH = yggopn2;
        QVd7WzeM = new yggopN[]{yggopn, yggopn2};
    }

    public static yggopN valueOf(String str) {
        return (yggopN) Enum.valueOf(yggopN.class, str);
    }

    public static yggopN[] values() {
        return (yggopN[]) QVd7WzeM.clone();
    }
}
