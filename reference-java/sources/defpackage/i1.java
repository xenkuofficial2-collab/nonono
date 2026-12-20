package defpackage;

import java.nio.ByteBuffer;
import java.util.Date;

/* loaded from: classes2.dex */
public final class i1 extends dr1 {
    public float LjzdkTaiR;
    public long O6GpiiET;
    public int VqSO4Lt;
    public ir1 kYyJL6z;
    public Date qLct9R1Ik;
    public long rGxYDgGQl;
    public Date rj2oTU;
    public long u7AVZt5;
    public double v1apS;

    @Override // defpackage.dr1
    public final void ezDzCv6(ByteBuffer byteBuffer) {
        int i = byteBuffer.get();
        if (i < 0) {
            i += 256;
        }
        this.VqSO4Lt = i;
        byteBuffer.get();
        byteBuffer.get();
        byteBuffer.get();
        if (!this.AAWjF6fH) {
            ul9uLJUM();
        }
        if (this.VqSO4Lt == 1) {
            this.qLct9R1Ik = EffectDef_naDfNLY.Nz1TwXGk(PoseTrack_WFQv2VwP.lfEweIeJ(byteBuffer));
            this.rj2oTU = EffectDef_naDfNLY.Nz1TwXGk(PoseTrack_WFQv2VwP.lfEweIeJ(byteBuffer));
            this.rGxYDgGQl = PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer);
            this.O6GpiiET = PoseTrack_WFQv2VwP.lfEweIeJ(byteBuffer);
        } else {
            this.qLct9R1Ik = EffectDef_naDfNLY.Nz1TwXGk(PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer));
            this.rj2oTU = EffectDef_naDfNLY.Nz1TwXGk(PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer));
            this.rGxYDgGQl = PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer);
            this.O6GpiiET = PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer);
        }
        this.v1apS = PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer);
        byteBuffer.get(new byte[2]);
        this.LjzdkTaiR = ((short) ((r1[1] & 255) | ((short) (65280 & (r1[0] << 8))))) / 256.0f;
        byteBuffer.get();
        byteBuffer.get();
        PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer);
        PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer);
        this.kYyJL6z = new ir1(PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer), PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer), PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer), PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer), PoseTrack_WFQv2VwP.IexGxNR(byteBuffer), PoseTrack_WFQv2VwP.IexGxNR(byteBuffer), PoseTrack_WFQv2VwP.IexGxNR(byteBuffer), PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer), PoseTrack_WFQv2VwP.j8bBm6Bc(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.u7AVZt5 = PoseTrack_WFQv2VwP.nccOKIk2y(byteBuffer);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        sb.append(this.qLct9R1Ik);
        sb.append(";modificationTime=");
        sb.append(this.rj2oTU);
        sb.append(";timescale=");
        sb.append(this.rGxYDgGQl);
        sb.append(";duration=");
        sb.append(this.O6GpiiET);
        sb.append(";rate=");
        sb.append(this.v1apS);
        sb.append(";volume=");
        sb.append(this.LjzdkTaiR);
        sb.append(";matrix=");
        sb.append(this.kYyJL6z);
        sb.append(";nextTrackId=");
        return x81uH1X.ADIKda(this.u7AVZt5, "]", sb);
    }
}
