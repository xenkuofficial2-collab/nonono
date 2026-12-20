package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Uj7c5p {
    public static final Uj7c5p AAWjF6fH;
    public static final /* synthetic */ OymPr ETXmI;
    public static final /* synthetic */ Uj7c5p[] QVd7WzeM;
    public final String ADIKda;

    static {
        Uj7c5p uj7c5p = new Uj7c5p("STACK", 0, "Stack");
        AAWjF6fH = uj7c5p;
        Uj7c5p[] uj7c5pArr = {uj7c5p, new Uj7c5p("OBJECTS", 1, "Objects"), new Uj7c5p("PRESETS", 2, "Presets")};
        QVd7WzeM = uj7c5pArr;
        ETXmI = new OymPr(uj7c5pArr);
    }

    public Uj7c5p(String str, int i, String str2) {
        this.ADIKda = str2;
    }

    public static Uj7c5p valueOf(String str) {
        return (Uj7c5p) Enum.valueOf(Uj7c5p.class, str);
    }

    public static Uj7c5p[] values() {
        return (Uj7c5p[]) QVd7WzeM.clone();
    }
}
