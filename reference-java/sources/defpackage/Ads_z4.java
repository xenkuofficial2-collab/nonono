package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_z4 extends n8 implements q7 {
    public final HgJy4y4c ADIKda;

    public Ads_z4(HgJy4y4c hgJy4y4c) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.ADIKda = hgJy4y4c;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        wZgCypW();
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.q7
    public final void wZgCypW() {
        this.ADIKda.qKXwb9();
    }
}
