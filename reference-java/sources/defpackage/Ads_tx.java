package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Ads_tx extends GHzvEz1v implements ly {
    public Ads_tx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager", 4);
    }

    @Override // defpackage.ly
    public final List LyrUgTu() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 13);
        ArrayList createTypedArrayList = ofb4fG.createTypedArrayList(uh.CREATOR);
        ofb4fG.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.ly
    public final void UhKhm3qDn() {
        WAs82OgJ(ZcicS(), 19);
    }

    @Override // defpackage.ly
    public final void Zy8sLeM(bp0 bp0Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, bp0Var);
        WAs82OgJ(ZcicS, 14);
    }

    @Override // defpackage.ly
    public final void hpecdqBCZ(pj pjVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pjVar);
        WAs82OgJ(ZcicS, 11);
    }

    @Override // defpackage.ly
    public final void jjkMY231E(ai aiVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, aiVar);
        WAs82OgJ(ZcicS, 12);
    }

    @Override // defpackage.ly
    public final void w1oFEcp8(String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        WAs82OgJ(ZcicS, 18);
    }

    @Override // defpackage.ly
    public final void whjgU() {
        WAs82OgJ(ZcicS(), 1);
    }

    @Override // defpackage.ly
    public final void ybHySMqe(PXDHu pXDHu, String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(null);
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 6);
    }
}
