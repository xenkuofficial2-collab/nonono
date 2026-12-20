package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class mj {
    public final List f6rOkeW;

    public mj(JSONObject jSONObject) {
        if (s90.AAWjF6fH(2)) {
            s90.f6rOkeW("Mediation Response JSON: ".concat(String.valueOf(jSONObject.toString(2))));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i = -1;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                jj jjVar = new jj(jSONArray.getJSONObject(i2));
                "banner".equalsIgnoreCase(jjVar.ezDzCv6);
                arrayList.add(jjVar);
                if (i < 0) {
                    Iterator it = jjVar.f6rOkeW.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((String) it.next()).equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                                i = i2;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        jSONArray.length();
        this.f6rOkeW = Collections.unmodifiableList(arrayList);
        jSONObject.optString("qdata");
        jSONObject.optInt("fs_model_type", -1);
        jSONObject.optLong("timeout_ms", -1L);
        JSONObject optJSONObject = jSONObject.optJSONObject("settings");
        if (optJSONObject != null) {
            optJSONObject.optLong("ad_network_timeout_millis", -1L);
            Graphics_eUIIUBuip euiiubuip = h32.YjE2wtb2.v1apS;
            Graphics_eUIIUBuip.wG8XtF("click_urls", optJSONObject);
            Graphics_eUIIUBuip.wG8XtF("imp_urls", optJSONObject);
            Graphics_eUIIUBuip.wG8XtF("downloaded_imp_urls", optJSONObject);
            Graphics_eUIIUBuip.wG8XtF("nofill_urls", optJSONObject);
            Graphics_eUIIUBuip.wG8XtF("remote_ping_urls", optJSONObject);
            optJSONObject.optBoolean("render_in_browser", false);
            optJSONObject.optLong("refresh", -1L);
            eo.f6rOkeW(optJSONObject.optJSONArray("rewards"));
            optJSONObject.optBoolean("use_displayed_impression", false);
            optJSONObject.optBoolean("allow_pub_rendered_attribution", false);
            optJSONObject.optBoolean("allow_pub_owned_ad_view", false);
            optJSONObject.optBoolean("allow_custom_click_gesture", false);
        }
    }
}
