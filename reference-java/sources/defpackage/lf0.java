package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class lf0 implements oe0 {
    public final ba0 AAWjF6fH;
    public final Graphics_he0 ADIKda;
    public final Object ETXmI;
    public final ah HFMOOd6dn;
    public final da0 QVd7WzeM;
    public final vQk05GH UgSSdblux;
    public final r80 ezDzCv6;
    public final Executor l844Z;
    public final mn0 ul9uLJUM;
    public final Context whjgU;
    public final /* synthetic */ int f6rOkeW = 0;
    public final boolean pCMOplmOO = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tTXWGp4)).booleanValue();

    public lf0(Context context, vQk05GH vqk05gh, mn0 mn0Var, Executor executor, kv kvVar, r80 r80Var, ah ahVar, Graphics_he0 he0Var, ba0 ba0Var, da0 da0Var) {
        this.whjgU = context;
        this.ul9uLJUM = mn0Var;
        this.ETXmI = kvVar;
        this.l844Z = executor;
        this.UgSSdblux = vqk05gh;
        this.ezDzCv6 = r80Var;
        this.HFMOOd6dn = ahVar;
        this.ADIKda = he0Var;
        this.AAWjF6fH = ba0Var;
        this.QVd7WzeM = da0Var;
    }

    @Override // defpackage.oe0
    public final boolean f6rOkeW(in0 in0Var, zm0 zm0Var) {
        switch (this.f6rOkeW) {
            case 0:
                dn0 dn0Var = zm0Var.rj2oTU;
                if (dn0Var != null && dn0Var.f6rOkeW != null) {
                    break;
                }
                break;
            default:
                dn0 dn0Var2 = zm0Var.rj2oTU;
                if (dn0Var2 != null && dn0Var2.f6rOkeW != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.oe0
    public final h2YQEP whjgU(in0 in0Var, zm0 zm0Var) {
        int i = this.f6rOkeW;
        Executor executor = this.l844Z;
        switch (i) {
            case 0:
                g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new UI_xfa2X5Hye(this, zm0Var, in0Var, new UI_ap(16), 8), executor);
                nxY6Wnl.l844Z(new UI_Xmx261(11), executor);
                return nxY6Wnl;
            default:
                g71 nxY6Wnl2 = PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new UI_xfa2X5Hye(this, zm0Var, in0Var, new UI_ap(16), 10), executor);
                nxY6Wnl2.l844Z(new UI_Xmx261(12), executor);
                return nxY6Wnl2;
        }
    }

    public lf0(Context context, vQk05GH vqk05gh, mn0 mn0Var, Executor executor, rv rvVar, r80 r80Var, ah ahVar, Graphics_he0 he0Var, ba0 ba0Var, da0 da0Var) {
        this.whjgU = context;
        this.ul9uLJUM = mn0Var;
        this.ETXmI = rvVar;
        this.l844Z = executor;
        this.UgSSdblux = vqk05gh;
        this.ezDzCv6 = r80Var;
        this.HFMOOd6dn = ahVar;
        this.ADIKda = he0Var;
        this.AAWjF6fH = ba0Var;
        this.QVd7WzeM = da0Var;
    }
}
