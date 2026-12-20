package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class v11 {
    public static final x91 ezDzCv6 = new x91("OverlayDisplayService");
    public static final Intent ul9uLJUM = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");
    public final Ads_zlwsdO f6rOkeW;
    public final String whjgU;

    public v11(Context context) {
        if (y11.f6rOkeW(context)) {
            this.f6rOkeW = new Ads_zlwsdO(context.getApplicationContext(), ezDzCv6, ul9uLJUM);
        } else {
            this.f6rOkeW = null;
        }
        this.whjgU = context.getPackageName();
    }

    public static boolean ezDzCv6(Billing_jm jmVar, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!whjgU((String) it.next())) {
                return true;
            }
        }
        ezDzCv6.ezDzCv6(str, new Object[0]);
        byte Ads_b = (byte) (((byte) (((byte) (0 | 1)) | 2)) | 1);
        if (Ads_b == 3) {
            jmVar.l844Z(new p11(8160, null, 0, null));
            return false;
        }
        StringBuilder sb = new StringBuilder();
        if ((Ads_b & 1) == 0) {
            sb.append(" statusCode");
        }
        if ((Ads_b & 2) == 0) {
            sb.append(" uiMode");
        }
        Analytics_xd5R7wH.UgSSdblux("Missing required properties:".concat(sb.toString()));
        return false;
    }

    public static boolean whjgU(String str) {
        if (str == null) {
            str = "";
        }
        return str.trim().isEmpty();
    }

    public final void f6rOkeW(q11 q11Var, Billing_jm jmVar, int i) {
        Ads_zlwsdO zlwsdo = this.f6rOkeW;
        if (zlwsdo == null) {
            ezDzCv6.ezDzCv6("error: %s", "Play Store not found.");
        } else if (ezDzCv6(jmVar, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(q11Var.f6rOkeW, q11Var.whjgU))) {
            zlwsdo.QVd7WzeM(new UI_qs(zlwsdo, 29, new UI_bWaezeV(this, q11Var, i, jmVar, 3)));
        }
    }
}
