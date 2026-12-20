package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class lx0 implements xw0 {
    public final AtomicReference UgSSdblux = new AtomicReference();
    public final dx0 ezDzCv6;
    public final zv0 f6rOkeW;
    public final f11 l844Z;
    public final ExecutorService ul9uLJUM;
    public final kx0 whjgU;

    public lx0(zv0 zv0Var, kx0 kx0Var, dx0 dx0Var, ExecutorService executorService, f11 f11Var) {
        this.f6rOkeW = zv0Var;
        this.whjgU = kx0Var;
        this.ezDzCv6 = dx0Var;
        this.ul9uLJUM = executorService;
        this.l844Z = f11Var;
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        zv0 zv0Var = this.f6rOkeW;
        int jFnKp = zv0Var.jFnKp();
        boolean NypfFTf = zv0Var.NypfFTf();
        kx0 kx0Var = this.whjgU;
        kx0Var.getClass();
        v71 rj2oTU = v71.rj2oTU(PoseTrack_fr1.IexGxNR(new jx0(kx0Var, jFnKp), kx0Var.l844Z));
        M5e2D m5e2D = M5e2D.wZgCypW;
        t71 t71Var = t71.ADIKda;
        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(rj2oTU, m5e2D, t71Var);
        if (NypfFTf && jFnKp != kx0Var.HFMOOd6dn) {
            nxY6Wnl = PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.jFnKp(v71.rj2oTU(nxY6Wnl), Throwable.class, xUr1Qlpx.u7AVZt5, t71Var), new th(kx0Var), t71Var);
        }
        h71 vnhhF08tq = PoseTrack_fr1.vnhhF08tq(v71.rj2oTU(nxY6Wnl), new N8jPnP9z(10, this), t71Var);
        vnhhF08tq.l844Z(new Ads_z71(vnhhF08tq, 0, new zk(13, this)), this.ul9uLJUM);
        return vnhhF08tq;
    }
}
