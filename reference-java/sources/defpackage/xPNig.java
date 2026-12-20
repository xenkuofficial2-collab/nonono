package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class xPNig implements HZG6iE9 {
    public final /* synthetic */ PoseTrack_I5TUgJER AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ xPNig(PoseTrack_I5TUgJER i5TUgJER, Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = i5TUgJER;
        this.QVd7WzeM = obj;
        this.ETXmI = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        PoseTrack_I5TUgJER i5TUgJER = this.AAWjF6fH;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                i5TUgJER.pCMOplmOO(obj3, a9wpCYS, PoseTrack_m6rBuRHqC.YjE2wtb2(i2) | 1);
                break;
            default:
                int intValue = num.intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    i5TUgJER.whjgU(obj3, a9wpCYS, Integer.valueOf((i2 >> 6) & 8));
                    break;
                }
        }
        return rHta768t;
    }
}
