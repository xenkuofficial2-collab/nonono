package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class d90 {
    public final Executor ezDzCv6;
    public JSONObject l844Z;
    public boolean ul9uLJUM;
    public JSONObject whjgU;
    public final ConcurrentHashMap f6rOkeW = new ConcurrentHashMap();
    public final AtomicBoolean UgSSdblux = new AtomicBoolean(false);

    public d90(jq jqVar) {
        this.ezDzCv6 = jqVar;
    }

    public final synchronized void f6rOkeW() {
        JSONObject jSONObject;
        Map map;
        try {
            this.ul9uLJUM = true;
            cq LyrUgTu = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu();
            if (LyrUgTu != null && (jSONObject = LyrUgTu.HFMOOd6dn) != null) {
                this.whjgU = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.XIhlB)).booleanValue() ? jSONObject.optJSONObject("common_settings") : null;
                this.l844Z = jSONObject.optJSONObject("ad_unit_patterns");
                JSONArray optJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("ad_unit_id");
                            String optString2 = optJSONObject.optString("format");
                            JSONObject optJSONObject2 = optJSONObject.optJSONObject("request_signals");
                            if (optString != null && optJSONObject2 != null && optString2 != null) {
                                ConcurrentHashMap concurrentHashMap = this.f6rOkeW;
                                if (concurrentHashMap.containsKey(optString2)) {
                                    map = (Map) concurrentHashMap.get(optString2);
                                } else {
                                    ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                                    concurrentHashMap.put(optString2, concurrentHashMap2);
                                    map = concurrentHashMap2;
                                }
                                map.put(optString, optJSONObject2);
                            }
                        }
                    }
                }
            }
        } finally {
        }
    }
}
