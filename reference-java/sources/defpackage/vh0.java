package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class vh0 implements qk0 {
    public final /* synthetic */ int f6rOkeW;
    public final boolean whjgU;

    public /* synthetic */ vh0(int i, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = Ads_z;
    }

    @Override // defpackage.qk0
    public final /* bridge */ /* synthetic */ void wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        boolean Ads_z = this.whjgU;
        switch (i) {
            case 0:
                ((Bundle) obj).putString("adid_p", true != Ads_z ? "0" : "1");
                break;
            case 1:
                ((Bundle) obj).putBoolean("ibrr", Ads_z);
                break;
            case 2:
                ((Bundle) obj).putBoolean("is_gbid", Ads_z);
                break;
            default:
                Bundle bundle = (Bundle) obj;
                if (Ads_z) {
                    bundle.putBoolean("sdk_prefetch", true);
                    break;
                }
                break;
        }
    }
}
