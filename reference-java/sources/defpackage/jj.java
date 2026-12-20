package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class jj {
    public final String ezDzCv6;
    public final List f6rOkeW;
    public final String whjgU;

    public jj(JSONObject jSONObject) {
        jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        this.f6rOkeW = Collections.unmodifiableList(arrayList);
        jSONObject.optString("allocation_id", null);
        Graphics_eUIIUBuip euiiubuip = h32.YjE2wtb2.v1apS;
        Graphics_eUIIUBuip.wG8XtF("clickurl", jSONObject);
        Graphics_eUIIUBuip.wG8XtF("imp_urls", jSONObject);
        Graphics_eUIIUBuip.wG8XtF("downloaded_imp_urls", jSONObject);
        Graphics_eUIIUBuip.wG8XtF("fill_urls", jSONObject);
        Graphics_eUIIUBuip.wG8XtF("video_start_urls", jSONObject);
        Graphics_eUIIUBuip.wG8XtF("video_complete_urls", jSONObject);
        Graphics_eUIIUBuip.wG8XtF("video_reward_urls", jSONObject);
        jSONObject.optString("transaction_id");
        jSONObject.optString("valid_from_timestamp");
        JSONObject optJSONObject = jSONObject.optJSONObject("ad");
        if (optJSONObject != null) {
            Graphics_eUIIUBuip.wG8XtF("manual_impression_urls", optJSONObject);
        }
        if (optJSONObject != null) {
            optJSONObject.toString();
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("data");
        this.whjgU = optJSONObject2 != null ? optJSONObject2.toString() : null;
        if (optJSONObject2 != null) {
            optJSONObject2.optString("class_name");
        }
        jSONObject.optString("html_template", null);
        jSONObject.optString("ad_base_url", null);
        JSONObject optJSONObject3 = jSONObject.optJSONObject("assets");
        if (optJSONObject3 != null) {
            optJSONObject3.toString();
        }
        Graphics_eUIIUBuip.wG8XtF("template_ids", jSONObject);
        JSONObject optJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        if (optJSONObject4 != null) {
            optJSONObject4.toString();
        }
        this.ezDzCv6 = jSONObject.optString("response_type", null);
        jSONObject.optLong("ad_network_timeout_millis", -1L);
    }
}
