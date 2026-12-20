package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NwgEerz {
    public static final NwgEerz AAWjF6fH;
    public static final Graphics_gYOzq72AO ADIKda;
    public static final /* synthetic */ OymPr ETXmI;
    public static final /* synthetic */ NwgEerz[] QVd7WzeM;

    static {
        NwgEerz nwgEerz = new NwgEerz("POSITION", 0);
        NwgEerz nwgEerz2 = new NwgEerz("FIT", 1);
        NwgEerz[] nwgEerzArr = {nwgEerz, nwgEerz2, new NwgEerz("STRETCH", 2)};
        QVd7WzeM = nwgEerzArr;
        ETXmI = new OymPr(nwgEerzArr);
        ADIKda = new Graphics_gYOzq72AO(6);
        AAWjF6fH = nwgEerz2;
    }

    public static NwgEerz valueOf(String str) {
        return (NwgEerz) Enum.valueOf(NwgEerz.class, str);
    }

    public static NwgEerz[] values() {
        return (NwgEerz[]) QVd7WzeM.clone();
    }
}
