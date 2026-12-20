package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_uf extends GHzvEz1v implements tg {
    public Ads_uf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder", 4);
    }

    @Override // defpackage.tg
    public final void ICM9sxe(eg egVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, egVar);
        WAs82OgJ(ZcicS, 10);
    }

    @Override // defpackage.tg
    public final void OgsYTs(String str, ag agVar, yf yfVar) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, agVar);
        o8.l844Z(ZcicS, yfVar);
        WAs82OgJ(ZcicS, 5);
    }

    @Override // defpackage.tg
    public final void kpJ6UDC(ye yeVar) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, yeVar);
        WAs82OgJ(ZcicS, 6);
    }

    @Override // defpackage.tg
    public final ef whjgU() {
        ef ndVar;
        Parcel ofb4fG = ofb4fG(ZcicS(), 1);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            ndVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            ndVar = queryLocalInterface instanceof ef ? (ef) queryLocalInterface : new nd(readStrongBinder, "com.google.android.gms.ads.internal.client.IAdLoader", 4);
        }
        ofb4fG.recycle();
        return ndVar;
    }

    @Override // defpackage.tg
    public final void yNIvh7A(m9 m9Var) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, m9Var);
        WAs82OgJ(ZcicS, 2);
    }
}
