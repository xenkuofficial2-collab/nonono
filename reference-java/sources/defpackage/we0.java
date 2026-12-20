package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class we0 implements oe0 {
    public final da0 AAWjF6fH;
    public final ba0 ADIKda;
    public final boolean HFMOOd6dn = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tTXWGp4)).booleanValue();
    public final ah UgSSdblux;
    public final mn0 ezDzCv6;
    public final fv f6rOkeW;
    public final vQk05GH l844Z;
    public final Graphics_he0 pCMOplmOO;
    public final Executor ul9uLJUM;
    public final r80 whjgU;

    public we0(fv fvVar, Executor executor, r80 r80Var, mn0 mn0Var, vQk05GH vqk05gh, ah ahVar, Graphics_he0 he0Var, ba0 ba0Var, da0 da0Var) {
        this.f6rOkeW = fvVar;
        this.ul9uLJUM = executor;
        this.whjgU = r80Var;
        this.ezDzCv6 = mn0Var;
        this.l844Z = vqk05gh;
        this.UgSSdblux = ahVar;
        this.pCMOplmOO = he0Var;
        this.ADIKda = ba0Var;
        this.AAWjF6fH = da0Var;
    }

    @Override // defpackage.oe0
    public final boolean f6rOkeW(in0 in0Var, zm0 zm0Var) {
        dn0 dn0Var = zm0Var.rj2oTU;
        return (dn0Var == null || dn0Var.f6rOkeW == null) ? false : true;
    }

    @Override // defpackage.oe0
    public final h2YQEP whjgU(in0 in0Var, zm0 zm0Var) {
        UI_ap apVar = new UI_ap(16);
        c81 c81Var = c81.AAWjF6fH;
        UI_xfa2X5Hye xfa2x5hye = new UI_xfa2X5Hye(this, zm0Var, in0Var, apVar, 4);
        Executor executor = this.ul9uLJUM;
        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(c81Var, xfa2x5hye, executor);
        nxY6Wnl.l844Z(new UI_Xmx261(10), executor);
        return nxY6Wnl;
    }
}
