package defpackage;

import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class l01 implements j01 {
    public final jr1 ezDzCv6;
    public final vw0 f6rOkeW;
    public final ExecutorService l844Z;
    public final f11 ul9uLJUM;
    public final vw0 whjgU;

    public l01(vw0 vw0Var, vw0 vw0Var2, jr1 jr1Var, ExecutorService executorService, f11 f11Var) {
        this.f6rOkeW = vw0Var;
        this.whjgU = vw0Var2;
        this.ezDzCv6 = jr1Var;
        this.ul9uLJUM = f11Var;
        this.l844Z = executorService;
    }

    @Override // defpackage.g01
    public final h2YQEP UgSSdblux(hx0 hx0Var, byte[] bArr) {
        vw0 vw0Var = this.whjgU;
        vw0Var.getClass();
        o81 IexGxNR = PoseTrack_fr1.IexGxNR(new Billing_n5(vw0Var, 13, bArr), vw0Var.whjgU);
        this.ul9uLJUM.l844Z(20305, IexGxNR);
        return PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(IexGxNR), new k01(this, hx0Var, 0), t71.ADIKda);
    }

    @Override // defpackage.j01
    public final o81 ezDzCv6() {
        o81 IexGxNR = PoseTrack_fr1.IexGxNR(kc.HFMOOd6dn, this.l844Z);
        this.ul9uLJUM.l844Z(20312, IexGxNR);
        return IexGxNR;
    }

    @Override // defpackage.g01
    public final c81 f6rOkeW() {
        return PoseTrack_fr1.YjE2wtb2(Boolean.TRUE);
    }

    @Override // defpackage.g01
    public final h2YQEP l844Z(hx0 hx0Var, byte[] bArr, byte[] bArr2) {
        vw0 vw0Var = (vw0) this.ezDzCv6.ul9uLJUM();
        vw0Var.getClass();
        int i = 13;
        o81 IexGxNR = PoseTrack_fr1.IexGxNR(new Billing_n5(vw0Var, i, bArr), vw0Var.whjgU);
        f11 f11Var = this.ul9uLJUM;
        f11Var.l844Z(20307, IexGxNR);
        vw0 vw0Var2 = this.whjgU;
        vw0Var2.getClass();
        o81 IexGxNR2 = PoseTrack_fr1.IexGxNR(new Billing_n5(vw0Var2, i, bArr2), vw0Var2.whjgU);
        f11Var.l844Z(20305, IexGxNR2);
        return PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(new p71(h41.v1apS(new h2YQEP[]{IexGxNR, IexGxNR2}), true)), new k01(this, hx0Var, 1), t71.ADIKda);
    }

    @Override // defpackage.g01
    public final o81 ul9uLJUM() {
        vw0 vw0Var = this.f6rOkeW;
        vw0Var.getClass();
        o81 IexGxNR = PoseTrack_fr1.IexGxNR(new Ads_xk0(6, vw0Var), vw0Var.whjgU);
        this.ul9uLJUM.l844Z(20302, IexGxNR);
        return IexGxNR;
    }

    @Override // defpackage.j01
    public final h2YQEP whjgU() {
        vw0 vw0Var = this.whjgU;
        vw0Var.getClass();
        o81 IexGxNR = PoseTrack_fr1.IexGxNR(new Ads_xk0(6, vw0Var), vw0Var.whjgU);
        this.ul9uLJUM.l844Z(20304, IexGxNR);
        return IexGxNR;
    }
}
