package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_af extends n8 implements bf {
    public static bf kwUGX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        return queryLocalInterface instanceof bf ? (bf) queryLocalInterface : new Ads_ze(iBinder);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 2) {
            parcel2.writeNoException();
            parcel2.writeString(((Ads_ue) this).ADIKda);
            return true;
        }
        if (i != 3) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeList(((Ads_ue) this).QVd7WzeM);
        return true;
    }
}
