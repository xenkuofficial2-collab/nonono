package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* loaded from: classes2.dex */
public abstract class Ads_ln extends n8 implements mn {
    public Ads_ln() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) o8.whjgU(parcel, ParcelFileDescriptor.CREATOR);
            o8.UgSSdblux(parcel);
            oBrRiE0vj(parcelFileDescriptor);
        } else if (i == 2) {
            b5 b5Var = (b5) o8.whjgU(parcel, b5.CREATOR);
            o8.UgSSdblux(parcel);
            YaynioL8(b5Var);
        } else {
            if (i != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) o8.whjgU(parcel, ParcelFileDescriptor.CREATOR);
            pn pnVar = (pn) o8.whjgU(parcel, pn.CREATOR);
            o8.UgSSdblux(parcel);
            IBQujCqNK(parcelFileDescriptor2, pnVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
