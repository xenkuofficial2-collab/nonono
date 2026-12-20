package defpackage;

import android.os.Parcel;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Ads_vn extends n8 {
    public final int AAWjF6fH;
    public final String ADIKda;

    public Ads_vn(String str, int i) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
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

    public final boolean equals(Object obj) {
        if (!(obj instanceof Ads_vn)) {
            return false;
        }
        Ads_vn vnVar = (Ads_vn) obj;
        if (Objects.equals(this.ADIKda, vnVar.ADIKda)) {
            if (Integer.valueOf(this.AAWjF6fH).equals(Integer.valueOf(vnVar.AAWjF6fH))) {
                return true;
            }
        }
        return false;
    }
}
