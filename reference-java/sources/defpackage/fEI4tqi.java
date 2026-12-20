package defpackage;

/* loaded from: classes.dex */
public abstract class fEI4tqi {
    public static final xrwK4I f6rOkeW = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7, null);

    public static final de0C1i f6rOkeW(long j, xrwK4I xrwk4i, String str, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        if ((i2 & 2) != 0) {
            xrwk4i = f6rOkeW;
        }
        xrwK4I xrwk4i2 = xrwk4i;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(FLGa5.HFMOOd6dn(j));
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
            UXKMcjV uXKMcjV = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, FLGa5.HFMOOd6dn(j)));
            a9wpCYS.IlzY9q(uXKMcjV);
            NypfFTf = uXKMcjV;
        }
        return eg233.ezDzCv6(new FLGa5(j), (UXKMcjV) NypfFTf, xrwk4i2, null, str2, a9wpCYS, (i << 6) & 57344, 8);
    }
}
