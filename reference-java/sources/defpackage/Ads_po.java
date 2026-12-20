package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_po extends n8 implements qo {
    public Ads_po() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            whjgU();
        } else if (i == 2) {
            int readInt = parcel.readInt();
            o8.UgSSdblux(parcel);
            v1apS(readInt);
        } else {
            if (i != 3) {
                return false;
            }
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            rGxYDgGQl(q90Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
