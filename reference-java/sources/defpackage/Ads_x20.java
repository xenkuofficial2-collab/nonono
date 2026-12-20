package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class Ads_x20 extends n8 implements j30 {
    public Ads_x20() {
        super("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
        o8.UgSSdblux(parcel);
        tPiw8(q90Var);
        parcel2.writeNoException();
        return true;
    }
}
