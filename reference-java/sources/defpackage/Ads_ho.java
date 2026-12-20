package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_ho extends GHzvEz1v implements jo {
    public Ads_ho(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd", 4);
    }

    @Override // defpackage.jo
    public final void OJjKHmD(sw1 sw1Var, qo qoVar) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, sw1Var);
        o8.l844Z(ZcicS, qoVar);
        WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.jo
    public final void P4R6v(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 5);
    }

    @Override // defpackage.jo
    public final l80 QVd7WzeM() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 12);
        l80 kwUGX = Ads_c10.kwUGX(ofb4fG.readStrongBinder());
        ofb4fG.recycle();
        return kwUGX;
    }

    @Override // defpackage.jo
    public final void WEXH8(mo moVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, moVar);
        WAs82OgJ(ZcicS, 2);
    }

    @Override // defpackage.jo
    public final void iWnsRg(sw1 sw1Var, qo qoVar) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, sw1Var);
        o8.l844Z(ZcicS, qoVar);
        WAs82OgJ(ZcicS, 14);
    }
}
