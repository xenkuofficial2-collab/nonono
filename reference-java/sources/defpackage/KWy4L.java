package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class KWy4L implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ KWy4L(int i, long j, String str) {
        this.AAWjF6fH = str;
        this.QVd7WzeM = j;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_dw.ezDzCv6(this.AAWjF6fH, this.QVd7WzeM, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                break;
            default:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(1 & intValue, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PoseTrack_SOH0xex.whjgU(this.AAWjF6fH, null, this.QVd7WzeM, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24576, 0, 262122);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ KWy4L(long j, String str) {
        this.AAWjF6fH = str;
        this.QVd7WzeM = j;
    }
}
