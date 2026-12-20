package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_vj extends GHzvEz1v implements IInterface {
    public Ads_vj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd", 4);
    }

    public final boolean ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    public final PXDHu ubMtR() {
        return cJndfciT.wZgCypW(ofb4fG(ZcicS(), 1));
    }
}
