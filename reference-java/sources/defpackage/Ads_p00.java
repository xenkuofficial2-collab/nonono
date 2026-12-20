package defpackage;

import android.content.Context;
import android.os.IBinder;

/* loaded from: classes2.dex */
public final class Ads_p00 {
    public tIomBPYCO f6rOkeW;

    public final synchronized tIomBPYCO f6rOkeW(Context context) {
        tIomBPYCO tiombpyco = this.f6rOkeW;
        if (tiombpyco != null) {
            return tiombpyco;
        }
        tIomBPYCO asInterface = Ads_v6Dte1.asInterface((IBinder) context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.ads.internal.client.hsdp.HsdpDeepLinkServiceWrapper").getConstructor(null).newInstance(null));
        this.f6rOkeW = asInterface;
        return asInterface;
    }
}
