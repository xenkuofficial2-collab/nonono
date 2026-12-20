package defpackage;

import android.util.JsonReader;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class dn0 {
    public final JSONObject ezDzCv6;
    public final String f6rOkeW;
    public final JSONObject ul9uLJUM;
    public final String whjgU;

    public dn0(JsonReader jsonReader) {
        JSONObject u7AVZt5 = EffectShapeDefinitions.u7AVZt5(jsonReader);
        this.ul9uLJUM = u7AVZt5;
        this.f6rOkeW = u7AVZt5.optString("ad_html", null);
        this.whjgU = u7AVZt5.optString("ad_base_url", null);
        this.ezDzCv6 = u7AVZt5.optJSONObject("ad_json");
    }
}
