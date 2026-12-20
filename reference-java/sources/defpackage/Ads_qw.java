package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class Ads_qw extends n8 implements gx {
    public static gx asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
        return queryLocalInterface instanceof gx ? (gx) queryLocalInterface : new cw(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo", 4);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            hj0 liteSdkVersion = getLiteSdkVersion();
            parcel2.writeNoException();
            o8.ul9uLJUM(parcel2, liteSdkVersion);
            return true;
        }
        if (i != 2) {
            return false;
        }
        pj adapterCreator = getAdapterCreator();
        parcel2.writeNoException();
        o8.l844Z(parcel2, adapterCreator);
        return true;
    }
}
