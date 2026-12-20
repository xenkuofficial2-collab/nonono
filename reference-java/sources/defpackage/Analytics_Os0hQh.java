package defpackage;

import android.net.Uri;
import com.alluka.keyflawx.auth.AuthConfig;
import java.net.URL;

/* loaded from: classes2.dex */
public final class Analytics_Os0hQh {
    public final hCgRkHszV f6rOkeW;
    public final URTwCe9Pt whjgU;

    public Analytics_Os0hQh(hCgRkHszV hcgrkhszv, URTwCe9Pt uRTwCe9Pt) {
        hcgrkhszv.getClass();
        uRTwCe9Pt.getClass();
        this.f6rOkeW = hcgrkhszv;
        this.whjgU = uRTwCe9Pt;
    }

    public static final URL f6rOkeW(Analytics_Os0hQh os0hQh) {
        os0hQh.getClass();
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath(AuthConfig.PLATFORM).appendPath("gmp");
        hCgRkHszV hcgrkhszv = os0hQh.f6rOkeW;
        Uri.Builder appendPath2 = appendPath.appendPath(hcgrkhszv.f6rOkeW).appendPath("settings");
        wQM2Kl6 wqm2kl6 = hcgrkhszv.whjgU;
        return new URL(appendPath2.appendQueryParameter("build_version", wqm2kl6.ezDzCv6).appendQueryParameter("display_version", wqm2kl6.whjgU).build().toString());
    }
}
