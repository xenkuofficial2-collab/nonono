package defpackage;

/* loaded from: classes.dex */
public final class Tz2dfeM implements HZG6iE9 {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ HZG6iE9 ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Tz2dfeM(long j, Object obj, HZG6iE9 hZG6iE9, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = j;
        this.QVd7WzeM = obj;
        this.ETXmI = hZG6iE9;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.QVd7WzeM;
        int i2 = 2;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Number) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    EffectDef_gFtJR2g0.wZgCypW(this.AAWjF6fH, ((UCCmvy) a9wpCYS.QVd7WzeM(YRG76mwM.f6rOkeW)).yzolvGg, EffectDef_ahYTF0COw.ABtCvv(417635459, new PoseTrack_xxMXqPJ((zFzmRRpJ) obj3, i2, (PoseTrack_I5TUgJER) this.ETXmI), a9wpCYS), a9wpCYS, 384);
                    break;
                }
            default:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Number) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    UI_s6jImW7A.ezDzCv6(this.AAWjF6fH, (k9aSAXlAz) obj3, this.ETXmI, a9wpCYS2, 0);
                    break;
                }
        }
        return rHta768t;
    }
}
