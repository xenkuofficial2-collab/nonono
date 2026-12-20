package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class yg0 {
    public JSONObject HFMOOd6dn;
    public final Executor UgSSdblux;
    public final HashMap f6rOkeW = new HashMap();
    public final HashMap whjgU = new HashMap();
    public final HashMap ezDzCv6 = new HashMap();
    public final HashMap ul9uLJUM = new HashMap();
    public final HashMap l844Z = new HashMap();

    public yg0(jq jqVar) {
        this.UgSSdblux = jqVar;
    }

    public static final Bundle AAWjF6fH(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                bundle.putString(next, jSONObject.optString(next, ""));
            }
        }
        return bundle;
    }

    public final synchronized r51 ADIKda(String str) {
        HashMap hashMap;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z)) {
                qc qcVar = PoseTrack_tc.yz5Liz;
                g5 g5Var = g5.l844Z;
                boolean matches = Pattern.matches((String) g5Var.ezDzCv6.f6rOkeW(qcVar), str);
                boolean matches2 = Pattern.matches((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kPbAR), str);
                if (matches) {
                    hashMap = new HashMap(this.l844Z);
                } else if (matches2) {
                    hashMap = new HashMap(this.ul9uLJUM);
                }
                return r51.f6rOkeW(hashMap);
            }
            return r51.ETXmI;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList HFMOOd6dn(JSONObject jSONObject) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            if (jSONObject != null) {
                Bundle AAWjF6fH = AAWjF6fH(jSONObject.optJSONObject("data"));
                JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
                if (optJSONArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i, "");
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList2.add(optString);
                        }
                    }
                    int size = arrayList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        String str = (String) arrayList2.get(i2);
                        whjgU(str);
                        if (((zg0) this.f6rOkeW.get(str)) != null) {
                            arrayList.add(new zg0(str, AAWjF6fH));
                        }
                    }
                }
            }
        } finally {
        }
        return arrayList;
    }

    public final synchronized void UgSSdblux() {
        JSONArray optJSONArray;
        try {
            JSONObject jSONObject = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().HFMOOd6dn;
            if (jSONObject != null) {
                try {
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("ad_unit_id_settings");
                    this.HFMOOd6dn = jSONObject.optJSONObject("ad_unit_patterns");
                    if (optJSONArray2 != null) {
                        for (int i = 0; i < optJSONArray2.length(); i++) {
                            JSONObject jSONObject2 = optJSONArray2.getJSONObject(i);
                            String lowerCase = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.CCFXPF0)).booleanValue() ? jSONObject2.optString("ad_unit_id", "").toLowerCase(Locale.ROOT) : jSONObject2.optString("ad_unit_id", "");
                            String optString = jSONObject2.optString("format", "");
                            ArrayList arrayList = new ArrayList();
                            JSONObject optJSONObject = jSONObject2.optJSONObject("mediation_config");
                            if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("ad_networks")) != null) {
                                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                    arrayList.addAll(HFMOOd6dn(optJSONArray.getJSONObject(i2)));
                                }
                            }
                            pCMOplmOO(optString, lowerCase, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                    s90.whjgU();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void ezDzCv6() {
        this.whjgU.clear();
        this.f6rOkeW.clear();
        this.l844Z.clear();
        this.ul9uLJUM.clear();
        UgSSdblux();
        ul9uLJUM();
        l844Z();
    }

    public final synchronized r51 f6rOkeW(String str, String str2) {
        Map map;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().l844Z) && (map = (Map) this.ezDzCv6.get(str)) != null) {
                List<zg0> list = (List) map.get(str2);
                if (list == null) {
                    String BeCsUfuE = EffectDef_sTjtLM2WD.BeCsUfuE(this.HFMOOd6dn, str2, str);
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.CCFXPF0)).booleanValue()) {
                        BeCsUfuE = BeCsUfuE.toLowerCase(Locale.ROOT);
                    }
                    list = (List) map.get(BeCsUfuE);
                }
                if (list != null) {
                    HashMap hashMap = new HashMap();
                    for (zg0 zg0Var : list) {
                        String str3 = zg0Var.f6rOkeW;
                        if (!hashMap.containsKey(str3)) {
                            hashMap.put(str3, new ArrayList());
                        }
                        ((List) hashMap.get(str3)).add(zg0Var.whjgU);
                    }
                    return r51.f6rOkeW(hashMap);
                }
            }
            return r51.ETXmI;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void l844Z() {
        JSONObject jSONObject;
        try {
            if (!((Boolean) ge.whjgU.udFZ2CUi()).booleanValue()) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TgaWQ)).booleanValue() && (jSONObject = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().HFMOOd6dn) != null) {
                    try {
                        JSONArray jSONArray = jSONObject.getJSONArray("adapter_settings");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            String optString = jSONObject2.optString("adapter_class_name");
                            JSONArray optJSONArray = jSONObject2.optJSONArray("permission_set");
                            if (!TextUtils.isEmpty(optString) && optJSONArray != null) {
                                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                                    JSONObject jSONObject3 = optJSONArray.getJSONObject(i2);
                                    boolean optBoolean = jSONObject3.optBoolean("enable_rendering", false);
                                    boolean optBoolean2 = jSONObject3.optBoolean("collect_secure_signals", false);
                                    boolean optBoolean3 = jSONObject3.optBoolean("collect_secure_signals_on_full_app", false);
                                    String optString2 = jSONObject3.optString("platform");
                                    bh0 bh0Var = new bh0(optString, optBoolean2, optBoolean, optBoolean3, new Bundle());
                                    if (optString2.equals("ADMOB")) {
                                        this.ul9uLJUM.put(optString, bh0Var);
                                    } else if (optString2.equals("AD_MANAGER")) {
                                        this.l844Z.put(optString, bh0Var);
                                    }
                                }
                            }
                        }
                    } catch (JSONException unused) {
                        s90.whjgU();
                    }
                }
            }
        } finally {
        }
    }

    public final synchronized void pCMOplmOO(String str, String str2, ArrayList arrayList) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            HashMap hashMap = this.ezDzCv6;
            Map map = (Map) hashMap.get(str);
            if (map == null) {
                map = new HashMap();
            }
            hashMap.put(str, map);
            List list = (List) map.get(str2);
            if (list == null) {
                list = new ArrayList();
            }
            list.addAll(arrayList);
            map.put(str2, list);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void ul9uLJUM() {
        JSONObject jSONObject;
        if (!((Boolean) ge.HFMOOd6dn.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.v3ytl)).booleanValue() && (jSONObject = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().LyrUgTu().HFMOOd6dn) != null) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray("signal_adapters");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        Bundle AAWjF6fH = AAWjF6fH(jSONObject2.optJSONObject("data"));
                        String optString = jSONObject2.optString("adapter_class_name");
                        boolean optBoolean = jSONObject2.optBoolean("render", false);
                        boolean optBoolean2 = jSONObject2.optBoolean("collect_signals", false);
                        if (!TextUtils.isEmpty(optString)) {
                            this.whjgU.put(optString, new bh0(optString, optBoolean2, optBoolean, true, AAWjF6fH));
                        }
                    }
                } catch (JSONException unused) {
                    s90.whjgU();
                }
            }
        }
    }

    public final synchronized void whjgU(String str) {
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = this.f6rOkeW;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, new zg0(str, new Bundle()));
            }
        }
    }
}
