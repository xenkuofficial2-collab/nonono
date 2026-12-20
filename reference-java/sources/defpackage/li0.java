package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class li0 implements qk0 {
    public final boolean ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ li0(Object obj, boolean Ads_z, int i) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = Ads_z;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        Object obj2 = this.whjgU;
        boolean Ads_z = this.ezDzCv6;
        switch (i) {
            case 0:
                String str = (String) obj2;
                Bundle bundle = (Bundle) obj;
                if (str != null) {
                    Bundle nccOKIk2y = Graphics_lc1.nccOKIk2y("pii", bundle);
                    nccOKIk2y.putString("afai", str);
                    nccOKIk2y.putBoolean("is_afai_lat", Ads_z);
                    break;
                }
                break;
            case 1:
                Bundle bundle2 = (Bundle) obj;
                bundle2.putString("gct", (String) obj2);
                if (Ads_z) {
                    bundle2.putString("de", "1");
                    break;
                }
                break;
            default:
                Bundle bundle3 = (Bundle) obj;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.z8Yj7)).booleanValue()) {
                    bundle3.putBoolean("app_switched", Ads_z);
                }
                k52 k52Var = (k52) obj2;
                if (k52Var != null) {
                    int i2 = k52Var.ADIKda;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            bundle3.putString("avo", "l");
                            break;
                        }
                    } else {
                        bundle3.putString("avo", "p");
                        break;
                    }
                }
                break;
        }
    }
}
