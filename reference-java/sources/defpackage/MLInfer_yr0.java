package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.amazon.privacypass.callback.AttestAPICallback;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public final class MLInfer_yr0 implements wr0 {
    public final Context f6rOkeW;
    public final zr0 whjgU;

    public MLInfer_yr0(Context context) {
        this.f6rOkeW = context;
        this.whjgU = zr0.f6rOkeW(context);
    }

    public final void f6rOkeW(yc0 yc0Var) {
        boolean hasSystemFeature;
        boolean Ads_z;
        Map map;
        zr0 zr0Var = this.whjgU;
        if (zr0Var.whjgU != null) {
            Ads_z = zr0Var.whjgU.booleanValue();
        } else {
            synchronized (zr0Var) {
                try {
                    if (zr0Var.whjgU != null) {
                        hasSystemFeature = zr0Var.whjgU.booleanValue();
                    } else {
                        if (zr0Var.whjgU()) {
                            try {
                                PackageManager packageManager = zr0Var.ezDzCv6.getPackageManager();
                                if (packageManager == null) {
                                    zr0Var.whjgU = Boolean.FALSE;
                                } else {
                                    hasSystemFeature = packageManager.hasSystemFeature("com.amazon.privacypass");
                                    zr0Var.whjgU = Boolean.valueOf(hasSystemFeature);
                                }
                            } catch (SecurityException unused) {
                                zr0Var.whjgU = Boolean.FALSE;
                            } catch (Exception unused2) {
                                zr0Var.whjgU = Boolean.FALSE;
                            }
                        } else {
                            zr0Var.whjgU = Boolean.FALSE;
                        }
                        Ads_z = false;
                    }
                    Ads_z = hasSystemFeature;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (Ads_z && (map = (Map) yc0Var.AAWjF6fH) != null) {
            String str = (String) map.get("verifierurl");
            String str2 = (String) ((Map) yc0Var.AAWjF6fH).get(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
            if (str2 == null || str2.trim().isEmpty()) {
                str2 = "1.0";
            }
            if (str == null || str.trim().isEmpty()) {
                return;
            }
            try {
                new URL(str);
                if (!str.startsWith("https://")) {
                    if (!str.startsWith("http://")) {
                        return;
                    }
                }
                PrivacyPass.getInstance(this.f6rOkeW).attest(new VerificationContext(Collections.singletonList(str)), (AttestAPICallback) null, str2);
            } catch (IllegalArgumentException | MalformedURLException | Exception unused3) {
            }
        }
    }
}
