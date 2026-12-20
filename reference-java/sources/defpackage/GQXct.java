package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GQXct {
    public static final GQXct AAWjF6fH;
    public static final /* synthetic */ GQXct[] ETXmI;
    public static final GQXct QVd7WzeM;
    public static final /* synthetic */ OymPr yzolvGg;
    public final VlEiRPE ADIKda;

    static {
        GQXct gQXct = new GQXct("ACTIVE_CAMERA", 0, new VlEiRPE(0, 0, 100));
        AAWjF6fH = gQXct;
        GQXct gQXct2 = new GQXct("CUSTOM", 1, new VlEiRPE(-35, 25, 160));
        QVd7WzeM = gQXct2;
        GQXct[] gQXctArr = {gQXct, gQXct2, new GQXct("TOP", 2, new VlEiRPE(0, 70, 160)), new GQXct("LEFT", 3, new VlEiRPE(-70, 0, 160))};
        ETXmI = gQXctArr;
        yzolvGg = new OymPr(gQXctArr);
    }

    public GQXct(String str, int i, VlEiRPE vlEiRPE) {
        this.ADIKda = vlEiRPE;
    }

    public static GQXct valueOf(String str) {
        return (GQXct) Enum.valueOf(GQXct.class, str);
    }

    public static GQXct[] values() {
        return (GQXct[]) ETXmI.clone();
    }

    public final ixiNe f6rOkeW(float f, VlEiRPE vlEiRPE) {
        vlEiRPE.getClass();
        if (whjgU()) {
            return this == QVd7WzeM ? vlEiRPE.f6rOkeW(f) : this.ADIKda.f6rOkeW(f);
        }
        return null;
    }

    public final boolean whjgU() {
        return this != AAWjF6fH;
    }
}
