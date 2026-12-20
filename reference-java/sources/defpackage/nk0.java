package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class nk0 implements qk0 {
    public final int HFMOOd6dn;
    public final int UgSSdblux;
    public final String ezDzCv6;
    public final boolean f6rOkeW;
    public final int l844Z;
    public final String pCMOplmOO;
    public final boolean ul9uLJUM;
    public final boolean whjgU;

    public nk0(int i, int i2, int i3, String str, String str2, boolean Ads_z, boolean z2, boolean z3) {
        this.f6rOkeW = Ads_z;
        this.whjgU = z2;
        this.ezDzCv6 = str;
        this.ul9uLJUM = z3;
        this.l844Z = i;
        this.UgSSdblux = i2;
        this.HFMOOd6dn = i3;
        this.pCMOplmOO = str2;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putString("js", this.ezDzCv6);
        bundle.putBoolean("is_nonagon", true);
        qc qcVar = PoseTrack_tc.nwFVZElZ;
        g5 g5Var = g5.l844Z;
        bundle.putString("extra_caps", (String) g5Var.ezDzCv6.f6rOkeW(qcVar));
        bundle.putInt("target_api", this.l844Z);
        bundle.putInt("dv", this.UgSSdblux);
        bundle.putInt("UI_lv", this.HFMOOd6dn);
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.goRyDhFb)).booleanValue()) {
            String str = this.pCMOplmOO;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle nccOKIk2y = Graphics_lc1.nccOKIk2y("sdk_env", bundle);
        nccOKIk2y.putBoolean("Ads_mf", ((Boolean) ae.HFMOOd6dn.udFZ2CUi()).booleanValue());
        nccOKIk2y.putBoolean("instant_app", this.f6rOkeW);
        nccOKIk2y.putBoolean("lite", this.whjgU);
        nccOKIk2y.putBoolean("is_privileged_process", this.ul9uLJUM);
        bundle.putBundle("sdk_env", nccOKIk2y);
        Bundle nccOKIk2y2 = Graphics_lc1.nccOKIk2y("build_meta", nccOKIk2y);
        nccOKIk2y2.putString("cl", "982601081");
        nccOKIk2y2.putString("rapid_rc", "dev");
        nccOKIk2y2.putString("rapid_rollup", "HEAD");
        nccOKIk2y.putBundle("build_meta", nccOKIk2y2);
    }
}
