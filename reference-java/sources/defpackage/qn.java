package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class qn {
    public final long AAWjF6fH;
    public final String ADIKda;
    public final boolean ETXmI;
    public final int HFMOOd6dn;
    public final long QVd7WzeM;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final List f6rOkeW;
    public final boolean l844Z;
    public final JSONObject pCMOplmOO;
    public final boolean ul9uLJUM;
    public final String whjgU;
    public final String yzolvGg;

    /* JADX WARN: Removed duplicated region for block: B:18:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qn(JSONObject jSONObject) {
        Long valueOf;
        String optString;
        Long l = -1L;
        this.UgSSdblux = jSONObject.optString("url");
        this.whjgU = jSONObject.optString("base_uri");
        this.ezDzCv6 = jSONObject.optString("post_parameters");
        this.ul9uLJUM = f6rOkeW(jSONObject.optString("drt_include"));
        this.yzolvGg = jSONObject.optString("content_type");
        this.ETXmI = f6rOkeW(jSONObject.optString("use_compression"));
        this.l844Z = f6rOkeW(jSONObject.optString("cookies_include", "true"));
        jSONObject.optString("request_id");
        jSONObject.optString("type");
        String optString2 = jSONObject.optString("errors");
        this.f6rOkeW = optString2 == null ? null : Arrays.asList(optString2.split(","));
        this.HFMOOd6dn = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject optJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.pCMOplmOO = optJSONObject == null ? new JSONObject() : optJSONObject;
        jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.ADIKda = jSONObject.optString("pool_key");
        String optString3 = jSONObject.optString("start_time");
        if (!TextUtils.isEmpty(optString3)) {
            try {
                valueOf = Long.valueOf(optString3);
            } catch (NumberFormatException unused) {
            }
            this.AAWjF6fH = valueOf.longValue();
            optString = jSONObject.optString("end_time");
            if (!TextUtils.isEmpty(optString)) {
                try {
                    l = Long.valueOf(optString);
                } catch (NumberFormatException unused2) {
                }
            }
            this.QVd7WzeM = l.longValue();
        }
        valueOf = l;
        this.AAWjF6fH = valueOf.longValue();
        optString = jSONObject.optString("end_time");
        if (!TextUtils.isEmpty(optString)) {
        }
        this.QVd7WzeM = l.longValue();
    }

    public static boolean f6rOkeW(String str) {
        if (str != null) {
            return str.equals("1") || str.equals("true");
        }
        return false;
    }
}
