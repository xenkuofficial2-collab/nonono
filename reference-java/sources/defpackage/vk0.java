package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class vk0 implements qk0 {
    public final int f6rOkeW;
    public final int whjgU;

    public vk0(int i, int i2) {
        this.f6rOkeW = i;
        this.whjgU = i2;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        int i;
        Bundle bundle = (Bundle) obj;
        int i2 = this.f6rOkeW;
        if (i2 == -1 || (i = this.whjgU) == -1) {
            return;
        }
        bundle.putInt("sessions_without_flags", i2);
        bundle.putInt("crashes_without_flags", i);
        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
        if (g5.l844Z.ezDzCv6.AAWjF6fH) {
            bundle.putBoolean("did_reset", true);
        }
    }
}
