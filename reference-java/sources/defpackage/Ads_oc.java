package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_oc extends n8 implements yc {
    public Ads_oc() {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            wZgCypW();
        } else {
            if (i != 2) {
                return false;
            }
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            oJkJtN(q90Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
