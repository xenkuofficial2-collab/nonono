package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class S1YgpHT implements HZG6iE9 {
    public final /* synthetic */ de0C1i AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ S1YgpHT(pgHyA2 pghya2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = pghya2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        de0C1i de0c1i = this.AAWjF6fH;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                EffectDef_SzY3wFc.pCMOplmOO(de0c1i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 1:
                num.getClass();
                EffectDef_SzY3wFc.ul9uLJUM(de0c1i, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            case 2:
                int intValue = num.intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    EffectDef_SzY3wFc.pCMOplmOO(de0c1i, a9wpCYS, 0);
                    break;
                }
            default:
                int intValue2 = num.intValue();
                if (!a9wpCYS.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    EffectDef_SzY3wFc.ul9uLJUM(de0c1i, a9wpCYS, 0);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ S1YgpHT(de0C1i de0c1i, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = de0c1i;
    }
}
