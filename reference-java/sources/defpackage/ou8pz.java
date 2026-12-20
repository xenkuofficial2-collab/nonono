package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ou8pz {
    public static final ou8pz ETXmI;
    public static final /* synthetic */ ou8pz[] LyrUgTu;
    public static final ss1 QVd7WzeM;
    public static final /* synthetic */ OymPr wZgCypW;
    public static final ou8pz yzolvGg;
    public final double AAWjF6fH;
    public final String ADIKda;

    static {
        ou8pz ou8pzVar = new ou8pz("AUTO", 0, "auto", 1.0d);
        ETXmI = ou8pzVar;
        ou8pz ou8pzVar2 = new ou8pz("LOW", 1, "low", 0.5d);
        ou8pz ou8pzVar3 = new ou8pz("MEDIUM", 2, "medium", 0.75d);
        ou8pz ou8pzVar4 = new ou8pz("HIGH", 3, "high", 1.5d);
        ou8pz ou8pzVar5 = new ou8pz("MAX", 4, "max", 2.0d);
        ou8pz ou8pzVar6 = new ou8pz("CUSTOM", 5, "custom", 1.0d);
        yzolvGg = ou8pzVar6;
        ou8pz[] ou8pzVarArr = {ou8pzVar, ou8pzVar2, ou8pzVar3, ou8pzVar4, ou8pzVar5, ou8pzVar6};
        LyrUgTu = ou8pzVarArr;
        wZgCypW = new OymPr(ou8pzVarArr);
        QVd7WzeM = new ss1(21);
    }

    public ou8pz(String str, int i, String str2, double d) {
        this.ADIKda = str2;
        this.AAWjF6fH = d;
    }

    public static ou8pz valueOf(String str) {
        return (ou8pz) Enum.valueOf(ou8pz.class, str);
    }

    public static ou8pz[] values() {
        return (ou8pz[]) LyrUgTu.clone();
    }
}
