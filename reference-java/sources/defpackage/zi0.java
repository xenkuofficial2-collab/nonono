package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class zi0 implements qk0 {
    public final double f6rOkeW;
    public final boolean whjgU;

    public zi0(double d, boolean Ads_z) {
        this.f6rOkeW = d;
        this.whjgU = Ads_z;
    }

    @Override // defpackage.qk0
    public final /* bridge */ /* synthetic */ void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle nccOKIk2y = Graphics_lc1.nccOKIk2y("device", bundle);
        bundle.putBundle("device", nccOKIk2y);
        Bundle nccOKIk2y2 = Graphics_lc1.nccOKIk2y("battery", nccOKIk2y);
        nccOKIk2y.putBundle("battery", nccOKIk2y2);
        nccOKIk2y2.putBoolean("is_charging", this.whjgU);
        nccOKIk2y2.putDouble("battery_level", this.f6rOkeW);
    }
}
