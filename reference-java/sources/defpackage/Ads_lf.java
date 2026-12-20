package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_lf extends GHzvEz1v implements nf {
    public Ads_lf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate", 4);
    }

    @Override // defpackage.nf
    public final void X9AvorPge(PXDHu pXDHu, String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 1);
    }

    @Override // defpackage.nf
    public final void a38pU(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 7);
    }

    @Override // defpackage.nf
    public final PXDHu efpUr(String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        return cJndfciT.wZgCypW(ofb4fG(ZcicS, 2));
    }

    @Override // defpackage.nf
    public final void hRCPsn(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 6);
    }

    @Override // defpackage.nf
    public final void jLEBeR(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 9);
    }

    @Override // defpackage.nf
    public final void pEOZpdvmo(PXDHu pXDHu) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        WAs82OgJ(ZcicS, 3);
    }

    @Override // defpackage.nf
    public final void rHZZw(Pb4JcqXq pb4JcqXq, int i) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pb4JcqXq);
        ZcicS.writeInt(i);
        WAs82OgJ(ZcicS, 5);
    }

    @Override // defpackage.nf
    public final void y5Wb1RRUB(gf gfVar) {
        Parcel ZcicS = ZcicS();
        ClassLoader classLoader = o8.f6rOkeW;
        ZcicS.writeStrongBinder(null);
        WAs82OgJ(ZcicS, 8);
    }
}
