package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Ads_nr extends GHzvEz1v implements ns {
    public Ads_nr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener", 4);
    }

    @Override // defpackage.ns
    public final void WNWt17i(String str, String str2) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        ZcicS.writeString(str2);
        WAs82OgJ(ZcicS, 1);
    }
}
