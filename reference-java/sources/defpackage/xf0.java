package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class xf0 extends Ads_wf0 {
    public final l30 ezDzCv6;
    public final Ads_cv f6rOkeW;
    public final te0 l844Z;
    public final ag0 ul9uLJUM;
    public final y00 whjgU;

    public xf0(Ads_cv cvVar, y00 y00Var, l30 l30Var, ag0 ag0Var, te0 te0Var) {
        this.f6rOkeW = cvVar;
        this.whjgU = y00Var;
        this.ezDzCv6 = l30Var;
        this.ul9uLJUM = ag0Var;
        this.l844Z = te0Var;
    }

    @Override // defpackage.Ads_wf0
    public final vo0 ezDzCv6(mn0 mn0Var, Bundle bundle, zm0 zm0Var, in0 in0Var) {
        y00 y00Var = this.whjgU;
        y00Var.whjgU = mn0Var;
        y00Var.ezDzCv6 = bundle;
        y00Var.l844Z = new UI_SfPYoFu(9, in0Var, zm0Var, this.ul9uLJUM);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VE9pta3)).booleanValue()) {
            y00Var.UgSSdblux = this.l844Z;
        }
        Ads_cv cvVar = this.f6rOkeW.whjgU;
        y00 y00Var2 = new y00(y00Var);
        l30 l30Var = this.ezDzCv6;
        Graphics_ucfY3hUbt.BeCsUfuE(l30Var, l30.class);
        xz f6rOkeW = new fv(cvVar, new MLInfer_cn(17, (byte) 0), l30Var, y00Var2, new zk(7), null, null).f6rOkeW();
        return f6rOkeW.ezDzCv6(f6rOkeW.whjgU());
    }
}
