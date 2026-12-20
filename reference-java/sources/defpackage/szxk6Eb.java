package defpackage;

/* loaded from: classes.dex */
public final class szxk6Eb implements HZG6iE9 {
    public final /* synthetic */ HZG6iE9 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ PoseTrack_I5TUgJER QVd7WzeM;

    public /* synthetic */ szxk6Eb(HZG6iE9 hZG6iE9, PoseTrack_I5TUgJER i5TUgJER, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = hZG6iE9;
        this.QVd7WzeM = i5TUgJER;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_I5TUgJER i5TUgJER = this.QVd7WzeM;
        HZG6iE9 hZG6iE9 = this.AAWjF6fH;
        int i2 = 0;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Number) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    if (hZG6iE9 == null) {
                        a9wpCYS.rinpGNjq6(-1102039173);
                    } else {
                        a9wpCYS.rinpGNjq6(795734342);
                        hZG6iE9.invoke(a9wpCYS, 0);
                    }
                    a9wpCYS.VqSO4Lt(false);
                    i5TUgJER.invoke(a9wpCYS, 0);
                    break;
                }
            default:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Number) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    Avma1e avma1e = PoseTrack_Ae1Rkn.f6rOkeW;
                    PoseTrack_Ae1Rkn.whjgU(EffectDef_ahYTF0COw.ABtCvv(-459506658, new szxk6Eb(hZG6iE9, i5TUgJER, i2), a9wpCYS2), a9wpCYS2, 438);
                    break;
                }
        }
        return rHta768t;
    }
}
