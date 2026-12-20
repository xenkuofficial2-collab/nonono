package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class hIGUDEr implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I QVd7WzeM;

    public /* synthetic */ hIGUDEr(boolean Ads_z, dLG4I dlg4i, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = dlg4i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        dLG4I dlg4i = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                EffectDef_dw.whjgU(Ads_z, dlg4i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                ModelVideoImportPipeline.wZgCypW(Ads_z, dlg4i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
        }
        return rHta768t;
    }
}
