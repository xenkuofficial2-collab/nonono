package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_bo0 extends n8 implements f50 {
    public Ads_bo0() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public static f50 kwUGX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        return queryLocalInterface instanceof f50 ? (f50) queryLocalInterface : new Ads_n40(iBinder);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            o8.UgSSdblux(parcel);
            parcel2.writeNoException();
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        ClassLoader classLoader = o8.f6rOkeW;
        parcel2.writeInt(1);
        return true;
    }

    @Override // defpackage.f50
    public final boolean ezDzCv6() {
        return true;
    }

    @Override // defpackage.f50
    public final void oqUbWdr(c32 c32Var) {
    }
}
