package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes2.dex */
public abstract class Ads_um extends n8 implements vm {
    public static vm kwUGX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        return queryLocalInterface instanceof vm ? (vm) queryLocalInterface : new tm(iBinder, "com.google.android.gms.ads.internal.query.IUpdateUrlsCallback", 4);
    }
}
