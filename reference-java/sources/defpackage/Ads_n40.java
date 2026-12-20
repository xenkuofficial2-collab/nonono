package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_n40 extends GHzvEz1v implements f50 {
    public Ads_n40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener", 4);
    }

    @Override // defpackage.f50
    public final boolean ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.f50
    public final void oqUbWdr(c32 c32Var) {
        Parcel ZcicS = ZcicS();
        o8.ezDzCv6(ZcicS, c32Var);
        WAs82OgJ(ZcicS, 1);
    }
}
