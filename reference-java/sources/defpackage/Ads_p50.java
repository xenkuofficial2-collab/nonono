package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_p50 extends GHzvEz1v implements o60 {
    public Ads_p50(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOutOfContextTester", 4);
    }

    @Override // defpackage.o60
    public final void ElQwYHj(String str, PXDHu pXDHu, PXDHu pXDHu2) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, pXDHu2);
        WAs82OgJ(ZcicS, 1);
    }
}
