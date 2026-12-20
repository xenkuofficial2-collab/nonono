package defpackage;

import android.content.Context;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class ypkVH {
    public volatile BillingSubscriptionManager ezDzCv6;
    public volatile Graphics_gYOzq72AO f6rOkeW;
    public volatile boolean ul9uLJUM;
    public final Context whjgU;

    public /* synthetic */ ypkVH(Context context) {
        this.whjgU = context;
    }

    public final boolean f6rOkeW() {
        try {
            Context context = this.whjgU;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), Token.CATCH).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception unused) {
            Billing_xl.pCMOplmOO("BillingClient");
            return false;
        }
    }
}
