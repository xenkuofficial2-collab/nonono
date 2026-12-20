package defpackage;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ilvUW61U {
    public static final Date pCMOplmOO = new Date(0);
    public final JSONArray HFMOOd6dn;
    public final long UgSSdblux;
    public final Date ezDzCv6;
    public final JSONObject f6rOkeW;
    public final JSONObject l844Z;
    public final JSONArray ul9uLJUM;
    public final JSONObject whjgU;

    public ilvUW61U(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j, JSONArray jSONArray2) {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.whjgU = jSONObject;
        this.ezDzCv6 = date;
        this.ul9uLJUM = jSONArray;
        this.l844Z = jSONObject2;
        this.UgSSdblux = j;
        this.HFMOOd6dn = jSONArray2;
        this.f6rOkeW = jSONObject3;
    }

    public static ilvUW61U f6rOkeW(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = optJSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        return new ilvUW61U(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), optJSONArray);
    }

    public static MediaCodec_rgehlSVK ul9uLJUM() {
        MediaCodec_rgehlSVK rgehlsvk = new MediaCodec_rgehlSVK();
        rgehlsvk.whjgU = new JSONObject();
        rgehlsvk.ul9uLJUM = pCMOplmOO;
        rgehlsvk.l844Z = new JSONArray();
        rgehlsvk.ezDzCv6 = new JSONObject();
        rgehlsvk.f6rOkeW = 0L;
        rgehlsvk.UgSSdblux = new JSONArray();
        return rgehlsvk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ilvUW61U) {
            return this.f6rOkeW.toString().equals(((ilvUW61U) obj).f6rOkeW.toString());
        }
        return false;
    }

    public final HashMap ezDzCv6() {
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            JSONArray jSONArray = this.HFMOOd6dn;
            if (i >= jSONArray.length()) {
                return hashMap;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                String string3 = jSONArray2.getString(i2);
                if (!hashMap.containsKey(string3)) {
                    hashMap.put(string3, new HashMap());
                }
                Map map = (Map) hashMap.get(string3);
                if (map != null) {
                    map.put(string, string2);
                }
            }
            i++;
        }
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return this.f6rOkeW.toString();
    }

    public final HashMap whjgU() {
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            JSONArray jSONArray = this.ul9uLJUM;
            if (i >= jSONArray.length()) {
                return hashMap;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject.has("affectedParameterKeys") && !jSONObject.getString("experimentId").startsWith("rollout")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    hashMap.put(jSONArray2.getString(i2), jSONObject);
                }
            }
            i++;
        }
    }
}
