package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_fo extends GHzvEz1v implements go {
    public Ads_fo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem", 4);
    }

    @Override // defpackage.go
    public final int ezDzCv6() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 2);
        int readInt = ofb4fG.readInt();
        ofb4fG.recycle();
        return readInt;
    }

    @Override // defpackage.go
    public final String whjgU() {
        Parcel ofb4fG = ofb4fG(ZcicS(), 1);
        String readString = ofb4fG.readString();
        ofb4fG.recycle();
        return readString;
    }
}
