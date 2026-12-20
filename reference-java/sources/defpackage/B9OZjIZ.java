package defpackage;

/* loaded from: classes2.dex */
public final class B9OZjIZ implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ prLbgvk ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public B9OZjIZ(int i, prLbgvk prlbgvk, Object obj) {
        this.ADIKda = prlbgvk;
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        int intValue = ((Number) obj2).intValue();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
            this.ADIKda.whjgU(this.AAWjF6fH, this.QVd7WzeM, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
