package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class bA9T4NubU implements GDlMcAC {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ bA9T4NubU(bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bcoboemnl;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ss1 ss1Var = FIgRr.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.AAWjF6fH;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
        int intValue = ((Integer) obj3).intValue();
        ((elyh0W) obj).getClass();
        int i2 = intValue & 17;
        switch (i) {
            case 0:
                if (!a9wpCYS.EdgpIq(intValue & 1, i2 != 16)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    gTp5B gtp5b = (gTp5B) bcoboemnl.getValue();
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf == ss1Var) {
                        NypfFTf = new UI_b87gYzZ(bcoboemnl, 14);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_b22.ETXmI(gtp5b, (dLG4I) NypfFTf, a9wpCYS, 48);
                    break;
                }
            default:
                if (!a9wpCYS.EdgpIq(intValue & 1, i2 != 16)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    Object NypfFTf2 = a9wpCYS.NypfFTf();
                    if (NypfFTf2 == ss1Var) {
                        NypfFTf2 = new PnLjT(bcoboemnl, 6);
                        a9wpCYS.IlzY9q(NypfFTf2);
                    }
                    EffectDef_b22.LyrUgTu((OeH2scV0n) NypfFTf2, null, a9wpCYS, 6, 2);
                    break;
                }
        }
        return rHta768t;
    }
}
