package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_d9 extends n8 implements ns {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public final epYvk ADIKda;

    public Ads_d9(epYvk epyvk) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.ADIKda = epyvk;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        o8.UgSSdblux(parcel);
        WNWt17i(readString, readString2);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ns
    public final void WNWt17i(String str, String str2) {
        this.ADIKda.wDcZsq(str, str2);
    }
}
