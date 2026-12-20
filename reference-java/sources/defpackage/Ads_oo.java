package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_oo extends GHzvEz1v implements qo {
    public Ads_oo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback", 4);
    }

    @Override // defpackage.qo
    public final void rGxYDgGQl(Ads_q90 q90Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, q90Var);
        WAs82OgJ(ZcicS, 3);
    }

    @Override // defpackage.qo
    public final void v1apS(int i) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeInt(i);
        WAs82OgJ(ZcicS, 2);
    }

    @Override // defpackage.qo
    public final void whjgU() {
        WAs82OgJ(ZcicS(), 1);
    }
}
