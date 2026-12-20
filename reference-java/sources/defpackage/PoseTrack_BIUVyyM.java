package defpackage;

/* loaded from: classes.dex */
public final class PoseTrack_BIUVyyM implements d2cnsKyAA {
    public final PoseTrack_IOofOOd[] f6rOkeW;

    public PoseTrack_BIUVyyM(PoseTrack_IOofOOd[] iOofOOdArr) {
        this.f6rOkeW = iOofOOdArr;
    }

    @Override // defpackage.d2cnsKyAA
    public final void f6rOkeW(Throwable th) {
        whjgU();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f6rOkeW + ']';
    }

    public final void whjgU() {
        for (PoseTrack_IOofOOd iOofOOd : this.f6rOkeW) {
            rdD7DNZX7 rdd7dnzx7 = iOofOOd.VqSO4Lt;
            if (rdd7dnzx7 == null) {
                EffectDef_kpF3wsvz.IlzY9q("handle");
                throw null;
            }
            rdd7dnzx7.f6rOkeW();
        }
    }
}
