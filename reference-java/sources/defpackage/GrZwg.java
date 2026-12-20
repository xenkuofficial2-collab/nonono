package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GrZwg {
    public static final GrZwg ETXmI;
    public static final /* synthetic */ GrZwg[] LyrUgTu;
    public static final Model3D_ts1 QVd7WzeM;
    public static final /* synthetic */ OymPr wZgCypW;
    public static final GrZwg yzolvGg;
    public final int AAWjF6fH;
    public final String ADIKda;

    static {
        GrZwg grZwg = new GrZwg("P720", 0, "720p", 720);
        ETXmI = grZwg;
        GrZwg grZwg2 = new GrZwg("P1080", 1, "1080p", 1080);
        yzolvGg = grZwg2;
        GrZwg[] grZwgArr = {grZwg, grZwg2, new GrZwg("UHD4K", 2, "4K", 2160)};
        LyrUgTu = grZwgArr;
        wZgCypW = new OymPr(grZwgArr);
        QVd7WzeM = new Model3D_ts1(21);
    }

    public GrZwg(String str, int i, String str2, int i2) {
        this.ADIKda = str2;
        this.AAWjF6fH = i2;
    }

    public static GrZwg valueOf(String str) {
        return (GrZwg) Enum.valueOf(GrZwg.class, str);
    }

    public static GrZwg[] values() {
        return (GrZwg[]) LyrUgTu.clone();
    }
}
