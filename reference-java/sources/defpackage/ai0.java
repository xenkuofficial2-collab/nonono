package defpackage;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class ai0 implements qk0 {
    public final long ezDzCv6;
    public final mn0 f6rOkeW;
    public final long whjgU;

    public ai0(mn0 mn0Var, long j, long j2) {
        this.f6rOkeW = mn0Var;
        this.whjgU = j;
        this.ezDzCv6 = j2;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        mn0 mn0Var = this.f6rOkeW;
        sw1 sw1Var = mn0Var.ul9uLJUM;
        int i = sw1Var.JDp16;
        Bundle bundle2 = sw1Var.QVd7WzeM;
        bundle.putInt("http_timeout_millis", i);
        bundle.putString("slotname", mn0Var.HFMOOd6dn);
        int i2 = mn0Var.K9OlLG.AAWjF6fH;
        if (i2 == 0) {
            throw null;
        }
        int i3 = i2 - 1;
        if (i3 == 1) {
            bundle.putBoolean("is_new_rewarded", true);
        } else if (i3 == 2) {
            bundle.putBoolean("is_rewarded_interstitial", true);
        }
        long j = this.whjgU;
        bundle.putLong("start_signals_timestamp", j);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VXtlSxY1)).booleanValue()) {
            bundle.putLong("tsi", j - this.ezDzCv6);
        }
        boolean Ads_z = false;
        Graphics_lc1.j8bBm6Bc(bundle, "is_sdk_preload", true, bundle2.getBoolean("is_sdk_preload", false));
        Graphics_lc1.JDp16(bundle, "prefetch_type", "zenith_v2", bundle2.getBoolean("zenith_v2", false));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        long j2 = sw1Var.AAWjF6fH;
        Graphics_lc1.JDp16(bundle, "cust_age", simpleDateFormat.format(new Date(j2)), j2 != -1);
        if (bundle2 != null) {
            bundle.putBundle("extras", bundle2);
        }
        int i4 = sw1Var.ETXmI;
        Graphics_lc1.lfEweIeJ(bundle, "cust_gender", i4, i4 != -1);
        List list = sw1Var.yzolvGg;
        if (list != null) {
            bundle.putStringArrayList("kw", new ArrayList<>(list));
        }
        int i5 = sw1Var.wZgCypW;
        Graphics_lc1.lfEweIeJ(bundle, "tag_for_child_directed_treatment", i5, i5 != -1);
        if (sw1Var.LyrUgTu) {
            bundle.putBoolean("test_request", true);
        }
        bundle.putInt("ppt_p13n", sw1Var.lfEweIeJ);
        int i6 = sw1Var.ADIKda;
        Graphics_lc1.lfEweIeJ(bundle, "d_imp_hdr", 1, i6 >= 2 && sw1Var.K9OlLG);
        String str = sw1Var.VqSO4Lt;
        Graphics_lc1.JDp16(bundle, "ppid", str, i6 >= 2 && !TextUtils.isEmpty(str));
        Location location = sw1Var.rj2oTU;
        if (location != null) {
            float accuracy = location.getAccuracy() * 1000.0f;
            long time = location.getTime() * 1000;
            double latitude = location.getLatitude() * 1.0E7d;
            double longitude = 1.0E7d * location.getLongitude();
            Bundle bundle3 = new Bundle();
            bundle3.putFloat("radius", accuracy);
            bundle3.putLong("lat", (long) latitude);
            bundle3.putLong("long", (long) longitude);
            bundle3.putLong("time", time);
            bundle.putBundle("uule", bundle3);
        }
        Graphics_lc1.Nz1TwXGk("url", bundle, sw1Var.rGxYDgGQl);
        List list2 = sw1Var.wDcZsq;
        if (list2 != null) {
            bundle.putStringArrayList("neighboring_content_urls", new ArrayList<>(list2));
        }
        Bundle bundle4 = sw1Var.v1apS;
        if (bundle4 != null) {
            bundle.putBundle("custom_targeting", bundle4);
        }
        List list3 = sw1Var.LjzdkTaiR;
        if (list3 != null) {
            bundle.putStringArrayList("category_exclusions", new ArrayList<>(list3));
        }
        Graphics_lc1.Nz1TwXGk("request_agent", bundle, sw1Var.kYyJL6z);
        Graphics_lc1.Nz1TwXGk("request_pkg", bundle, sw1Var.u7AVZt5);
        Graphics_lc1.j8bBm6Bc(bundle, "is_designed_for_families", sw1Var.nccOKIk2y, i6 >= 7);
        if (i6 >= 8) {
            int i7 = sw1Var.wG8XtF;
            Graphics_lc1.lfEweIeJ(bundle, "tag_for_under_age_of_consent", i7, i7 != -1);
            Graphics_lc1.Nz1TwXGk("max_ad_content_rating", bundle, sw1Var.YjE2wtb2);
        }
        int Ads_i8 = sw1Var.IexGxNR;
        Graphics_lc1.lfEweIeJ(bundle, "tfat", Ads_i8, Ads_i8 != -1);
        Bundle bundle5 = mn0Var.l844Z;
        bundle.putInt("plcs", bundle5.getInt("plcs"));
        bundle.putInt("plbs", bundle5.getInt("plbs"));
        Graphics_lc1.Nz1TwXGk("plid", bundle, bundle5.getString("plid"));
        if (mn0Var.v1apS && (sw1Var.efpUr != null || sw1Var.rDKpR1 != null)) {
            Ads_z = true;
        }
        Graphics_lc1.lfEweIeJ(bundle, "s2s_rr", 1, Ads_z);
    }
}
