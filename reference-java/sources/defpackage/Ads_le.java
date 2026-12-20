package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class Ads_le extends n8 implements ef {
    public Ads_le() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            sw1 sw1Var = (sw1) o8.whjgU(parcel, sw1.CREATOR);
            o8.UgSSdblux(parcel);
            SVzd8(sw1Var);
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            String ezDzCv6 = ezDzCv6();
            parcel2.writeNoException();
            parcel2.writeString(ezDzCv6);
            return true;
        }
        if (i == 3) {
            boolean l844Z = l844Z();
            parcel2.writeNoException();
            ClassLoader classLoader = o8.f6rOkeW;
            parcel2.writeInt(l844Z ? 1 : 0);
            return true;
        }
        if (i == 4) {
            String HFMOOd6dn = HFMOOd6dn();
            parcel2.writeNoException();
            parcel2.writeString(HFMOOd6dn);
            return true;
        }
        if (i != 5) {
            return false;
        }
        sw1 sw1Var2 = (sw1) o8.whjgU(parcel, sw1.CREATOR);
        int readInt = parcel.readInt();
        o8.UgSSdblux(parcel);
        FDUUqOx(sw1Var2, readInt);
        parcel2.writeNoException();
        return true;
    }
}
