package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_jp extends GHzvEz1v implements oq {
    public Ads_jp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloader", 4);
    }

    @Override // defpackage.oq
    public final void HB8Lld(Ads_nj njVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, njVar);
        WAs82OgJ(ZcicS, 8);
    }

    @Override // defpackage.oq
    public final void nxY6Wnl(int i) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeInt(i);
        WAs82OgJ(ZcicS, 18);
    }
}
