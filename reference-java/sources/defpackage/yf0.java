package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class yf0 extends Ads_wf0 {
    public final te0 AAWjF6fH;
    public final ag0 ADIKda;
    public final ViewGroup HFMOOd6dn;
    public final m20 UgSSdblux;
    public final Ads_rg0 ezDzCv6;
    public final Ads_cv f6rOkeW;
    public final MediaCodec_y40 l844Z;
    public final b30 pCMOplmOO;
    public final l30 ul9uLJUM;
    public final y00 whjgU;

    public yf0(Ads_cv cvVar, y00 y00Var, Ads_rg0 rg0Var, l30 l30Var, MediaCodec_y40 y40Var, m20 m20Var, ViewGroup viewGroup, b30 b30Var, ag0 ag0Var, te0 te0Var) {
        this.f6rOkeW = cvVar;
        this.whjgU = y00Var;
        this.ezDzCv6 = rg0Var;
        this.ul9uLJUM = l30Var;
        this.l844Z = y40Var;
        this.UgSSdblux = m20Var;
        this.HFMOOd6dn = viewGroup;
        this.pCMOplmOO = b30Var;
        this.ADIKda = ag0Var;
        this.AAWjF6fH = te0Var;
    }

    @Override // defpackage.Ads_wf0
    public final vo0 ezDzCv6(mn0 mn0Var, Bundle bundle, zm0 zm0Var, in0 in0Var) {
        y00 y00Var = this.whjgU;
        y00Var.whjgU = mn0Var;
        y00Var.ezDzCv6 = bundle;
        y00Var.l844Z = new UI_SfPYoFu(9, in0Var, zm0Var, this.ADIKda);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VE9pta3)).booleanValue()) {
            y00Var.UgSSdblux = this.AAWjF6fH;
        }
        Ads_cv cvVar = this.f6rOkeW.whjgU;
        y00 y00Var2 = new y00(y00Var);
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(this.UgSSdblux, this.pCMOplmOO);
        zk zkVar = new zk(2, this.HFMOOd6dn);
        l30 l30Var = this.ul9uLJUM;
        Graphics_ucfY3hUbt.BeCsUfuE(l30Var, l30.class);
        Ads_rg0 rg0Var = this.ezDzCv6;
        Graphics_ucfY3hUbt.BeCsUfuE(rg0Var, Ads_rg0.class);
        zk zkVar2 = new zk(7);
        MediaCodec_y40 y40Var = this.l844Z;
        Graphics_ucfY3hUbt.BeCsUfuE(y40Var, MediaCodec_y40.class);
        xz xzVar = (xz) new hv(cvVar, zkVar, y40Var, new MLInfer_cn(17, (byte) 0), l30Var, y00Var2, zkVar2, rg0Var, rzxh6a5, null, null).rGxYDgGQl.ul9uLJUM();
        return xzVar.ezDzCv6(xzVar.whjgU());
    }
}
