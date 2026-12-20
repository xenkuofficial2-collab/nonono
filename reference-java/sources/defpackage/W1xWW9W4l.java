package defpackage;

/* loaded from: classes2.dex */
public final class W1xWW9W4l extends L92UM8Ei {
    public long f6rOkeW;
    public PoseTrack_fPHcPXCO whjgU;

    @Override // defpackage.L92UM8Ei
    public final boolean f6rOkeW(xAhCtUKWB xahctukwb) {
        cTdogJy ctdogjy = (cTdogJy) xahctukwb;
        if (this.f6rOkeW >= 0) {
            return false;
        }
        long j = ctdogjy.VqSO4Lt;
        if (j < ctdogjy.qLct9R1Ik) {
            ctdogjy.qLct9R1Ik = j;
        }
        this.f6rOkeW = j;
        return true;
    }

    @Override // defpackage.L92UM8Ei
    public final Skjdi[] whjgU(xAhCtUKWB xahctukwb) {
        long j = this.f6rOkeW;
        this.f6rOkeW = -1L;
        this.whjgU = null;
        return ((cTdogJy) xahctukwb).v1apS(j);
    }
}
