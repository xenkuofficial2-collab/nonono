package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_nf0 extends n8 implements nk {
    public final re0 ADIKda;

    public Ads_nf0(bf0 bf0Var, re0 re0Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
        this.ADIKda = re0Var;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        re0 re0Var = this.ADIKda;
        if (i == 2) {
            ((jf0) re0Var.ezDzCv6).pCMOplmOO();
        } else if (i == 3) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            ((jf0) re0Var.ezDzCv6).LhNpRwR(0, readString);
        } else {
            if (i != 4) {
                return false;
            }
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            rGxYDgGQl(q90Var);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.nk
    public final void rGxYDgGQl(Ads_q90 q90Var) {
        ((jf0) this.ADIKda.ezDzCv6).aAVitH(q90Var);
    }
}
