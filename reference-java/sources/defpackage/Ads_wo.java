package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_wo extends n8 implements go {
    public final int AAWjF6fH;
    public final String ADIKda;

    public Ads_wo(String str, int i) {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        this.ADIKda = str;
        this.AAWjF6fH = i;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.ADIKda);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.AAWjF6fH);
        return true;
    }

    @Override // defpackage.go
    public final int ezDzCv6() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.go
    public final String whjgU() {
        return this.ADIKda;
    }
}
