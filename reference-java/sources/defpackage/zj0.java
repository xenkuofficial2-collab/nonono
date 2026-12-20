package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class zj0 implements qk0 {
    public final boolean ezDzCv6;
    public final String f6rOkeW;
    public final boolean l844Z;
    public final boolean ul9uLJUM;
    public final boolean whjgU;

    public zj0(String str, boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4) {
        this.f6rOkeW = str;
        this.whjgU = Ads_z;
        this.ezDzCv6 = z2;
        this.ul9uLJUM = z3;
        this.l844Z = Ads_z4;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.f6rOkeW;
        if (!str.isEmpty()) {
            bundle.putString("inspector_extras", str);
        }
        boolean Ads_z = this.whjgU;
        bundle.putInt("test_mode", Ads_z ? 1 : 0);
        boolean z2 = this.ezDzCv6;
        bundle.putInt("linked_device", z2 ? 1 : 0);
        if (Ads_z || z2) {
            qc qcVar = PoseTrack_tc.l4kDbf2Yf;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                bundle.putInt("risd", !this.ul9uLJUM ? 1 : 0);
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.igWi8J)).booleanValue()) {
                bundle.putBoolean("collect_response_logs", this.l844Z);
            }
        }
    }
}
