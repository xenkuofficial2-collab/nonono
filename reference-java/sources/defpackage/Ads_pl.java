package defpackage;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_pl extends GHzvEz1v implements ql {
    public Ads_pl(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils", 4);
    }

    @Override // defpackage.ql
    public final void QsFrG(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 4);
    }

    @Override // defpackage.ql
    public final void krCyMP(Intent intent) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, intent);
        WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.ql
    public final void l844Z() {
        WAs82OgJ(ZcicS(), 3);
    }

    @Override // defpackage.ql
    public final void tbvUv(PXDHu pXDHu, yKA2A yka2a) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, yka2a);
        WAs82OgJ(ZcicS, 6);
    }

    @Override // defpackage.ql
    public final void xTazqb(String[] strArr, int[] iArr, PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeStringArray(strArr);
        ZcicS.writeIntArray(iArr);
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 5);
    }
}
