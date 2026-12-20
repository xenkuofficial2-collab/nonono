package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class EXhmJ6I implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;

    public /* synthetic */ EXhmJ6I(int i, int i2, dLG4I dlg4i, String str, boolean Ads_z) {
        this.ADIKda = i2;
        this.AAWjF6fH = str;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = dlg4i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        dLG4I dlg4i = this.ETXmI;
        boolean Ads_z = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                PoseTrack_Hcag4.yzolvGg(str, Ads_z, dlg4i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 1:
                EffectDef_ts0.qLct9R1Ik(str, Ads_z, dlg4i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 2:
                EffectDef_sTjtLM2WD.wZgCypW(str, Ads_z, dlg4i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                EffectDef_sTjtLM2WD.yzolvGg(str, Ads_z, dlg4i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }
}
