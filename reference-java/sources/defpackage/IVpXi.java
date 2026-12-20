package defpackage;

import com.alluka.keyflawx.ui.ThemeColorManager;

/* loaded from: classes.dex */
public final /* synthetic */ class IVpXi implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ OeH2scV0n QVd7WzeM;

    public /* synthetic */ IVpXi(OeH2scV0n oeH2scV0n, boolean Ads_z) {
        this.ADIKda = 0;
        this.QVd7WzeM = oeH2scV0n;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        OeH2scV0n oeH2scV0n = this.QVd7WzeM;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                int i2 = 2;
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    EffectDef_ts0.ADIKda(this.QVd7WzeM, ThemeColorManager.decorateTopBarToggleModifier(null, Ads_z), false, null, null, EffectDef_ahYTF0COw.ABtCvv(-110000003, new PoseTrack_McCPh7(i2, Ads_z), a9wpCYS), a9wpCYS, 1572864, 60);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                PoseTrack_uQ1bq0.HFMOOd6dn(Ads_z, oeH2scV0n, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                ((Integer) obj2).getClass();
                PoseTrack_wQ9Vct4zY.HFMOOd6dn(Ads_z, oeH2scV0n, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(7));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ IVpXi(boolean Ads_z, OeH2scV0n oeH2scV0n, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = oeH2scV0n;
    }
}
