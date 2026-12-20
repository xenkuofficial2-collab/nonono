package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class h00 implements pr1 {
    public final wu ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 0;
    public final or1 ul9uLJUM;
    public final pu whjgU;

    public h00(pu puVar, wu wuVar, or1 or1Var) {
        this.whjgU = puVar;
        this.ezDzCv6 = wuVar;
        this.ul9uLJUM = or1Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        or1 or1Var = this.ul9uLJUM;
        wu wuVar = this.ezDzCv6;
        pu puVar = this.whjgU;
        switch (i) {
            case 0:
                Context f6rOkeW = puVar.f6rOkeW();
                lp0 lp0Var = (lp0) or1Var.ul9uLJUM();
                vQk05GH f6rOkeW2 = wuVar.f6rOkeW();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new g00(f6rOkeW, lp0Var, f6rOkeW2, jqVar);
            default:
                ej VqSO4Lt = new PoseTrack_BwRocq(13).VqSO4Lt(puVar.f6rOkeW(), wuVar.f6rOkeW(), (lp0) or1Var.ul9uLJUM());
                Graphics_ucfY3hUbt.lfEweIeJ(VqSO4Lt);
                return VqSO4Lt;
        }
    }

    public h00(pu puVar, or1 or1Var, wu wuVar) {
        this.whjgU = puVar;
        this.ul9uLJUM = or1Var;
        this.ezDzCv6 = wuVar;
    }
}
