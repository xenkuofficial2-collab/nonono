package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_w80 extends GHzvEz1v implements x90 {
    public Ads_w80(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController", 4);
    }

    @Override // defpackage.x90
    public final float ADIKda() {
        throw null;
    }

    @Override // defpackage.x90
    public final void IuQVpu28a(Ads_ha0 ha0Var) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, ha0Var);
        WAs82OgJ(ZcicS, 8);
    }

    @Override // defpackage.x90
    public final float pCMOplmOO() {
        throw null;
    }

    @Override // defpackage.x90
    public final Ads_ha0 qLct9R1Ik() {
        Ads_ha0 ha0Var;
        Parcel ofb4fG = ofb4fG(ZcicS(), 11);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            ha0Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            ha0Var = queryLocalInterface instanceof Ads_ha0 ? (Ads_ha0) queryLocalInterface : new Ads_ha0(readStrongBinder);
        }
        ofb4fG.recycle();
        return ha0Var;
    }

    @Override // defpackage.x90
    public final float yzolvGg() {
        throw null;
    }
}
