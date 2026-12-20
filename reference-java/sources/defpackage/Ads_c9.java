package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_c9 extends n8 implements m9 {
    public Ads_c9() {
        super("com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                wZgCypW();
                break;
            case 2:
                int readInt = parcel.readInt();
                o8.UgSSdblux(parcel);
                kYyJL6z(readInt);
                break;
            case 3:
                break;
            case 4:
                whjgU();
                break;
            case 5:
                ezDzCv6();
                break;
            case 6:
                l844Z();
                break;
            case 7:
                AAWjF6fH();
                break;
            case 8:
                Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
                o8.UgSSdblux(parcel);
                wDcZsq(q90Var);
                break;
            case 9:
                HFMOOd6dn();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
