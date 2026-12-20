package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class yk0 implements qk0 {
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final boolean l844Z;
    public final int ul9uLJUM;
    public final int whjgU;

    public yk0(String str, int i, int i2, int i3, boolean Ads_z, int i4) {
        this.f6rOkeW = str;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = i3;
        this.l844Z = Ads_z;
        this.UgSSdblux = i4;
    }

    @Override // defpackage.qk0
    public final /* bridge */ /* synthetic */ void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        Graphics_lc1.JDp16(bundle, "carrier", this.f6rOkeW, !TextUtils.isEmpty(r0));
        int i = this.whjgU;
        Graphics_lc1.lfEweIeJ(bundle, "cnt", i, i != -2);
        bundle.putInt("gnt", this.ezDzCv6);
        bundle.putInt("pt", this.ul9uLJUM);
        Bundle nccOKIk2y = Graphics_lc1.nccOKIk2y("device", bundle);
        bundle.putBundle("device", nccOKIk2y);
        Bundle nccOKIk2y2 = Graphics_lc1.nccOKIk2y("network", nccOKIk2y);
        nccOKIk2y.putBundle("network", nccOKIk2y2);
        nccOKIk2y2.putInt("active_network_state", this.UgSSdblux);
        nccOKIk2y2.putBoolean("active_network_metered", this.l844Z);
    }
}
