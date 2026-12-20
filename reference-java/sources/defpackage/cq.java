package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class cq {
    public boolean AAWjF6fH;
    public JSONObject HFMOOd6dn;
    public long UgSSdblux;
    public String l844Z;
    public boolean pCMOplmOO;
    public String ul9uLJUM;
    public final ArrayList f6rOkeW = new ArrayList();
    public final ArrayList whjgU = new ArrayList();
    public final HashMap ezDzCv6 = new HashMap();
    public final ArrayList ADIKda = new ArrayList();

    public cq(long j, String str) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        this.ul9uLJUM = "";
        this.pCMOplmOO = false;
        this.AAWjF6fH = false;
        this.l844Z = str;
        this.UgSSdblux = j;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.HFMOOd6dn = new JSONObject(str);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.CIozqj9)).booleanValue() && f6rOkeW()) {
                return;
            }
            if (this.HFMOOd6dn.optInt("status", -1) != 1) {
                this.pCMOplmOO = false;
                int i = s90.whjgU;
                s90.HFMOOd6dn("App settings could not be fetched successfully.");
                return;
            }
            this.pCMOplmOO = true;
            this.ul9uLJUM = this.HFMOOd6dn.optString("app_id");
            JSONArray optJSONArray2 = this.HFMOOd6dn.optJSONArray("ad_unit_id_settings");
            if (optJSONArray2 != null) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    JSONObject jSONObject = optJSONArray2.getJSONObject(i2);
                    String optString = jSONObject.optString("format");
                    String optString2 = jSONObject.optString("ad_unit_id");
                    if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                        if ("interstitial".equalsIgnoreCase(optString)) {
                            this.whjgU.add(optString2);
                        } else if (("rewarded".equalsIgnoreCase(optString) || "rewarded_interstitial".equals(optString)) && (optJSONObject3 = jSONObject.optJSONObject("mediation_config")) != null) {
                            this.ezDzCv6.put(optString2, new mj(optJSONObject3));
                        }
                    }
                }
            }
            JSONArray optJSONArray3 = this.HFMOOd6dn.optJSONArray("persistable_banner_ad_unit_ids");
            if (optJSONArray3 != null) {
                for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                    this.f6rOkeW.add(optJSONArray3.optString(i3));
                }
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.eD3O29)).booleanValue() && (optJSONObject2 = this.HFMOOd6dn.optJSONObject("common_settings")) != null && (optJSONArray = optJSONObject2.optJSONArray("loeid")) != null) {
                for (int i4 = 0; i4 < optJSONArray.length(); i4++) {
                    this.ADIKda.add(optJSONArray.get(i4).toString());
                }
            }
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bzfNCpUGK)).booleanValue() || (optJSONObject = this.HFMOOd6dn.optJSONObject("common_settings")) == null) {
                return;
            }
            this.AAWjF6fH = optJSONObject.optBoolean("is_prefetching_enabled", false);
        } catch (JSONException e) {
            int i5 = s90.whjgU;
            s90.AAWjF6fH(5);
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AppSettings.parseAppSettingsJson", e);
        }
    }

    public final long ezDzCv6() {
        qc qcVar = PoseTrack_tc.Xp7Kvkm;
        g5 g5Var = g5.l844Z;
        long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(qcVar)).longValue();
        qc qcVar2 = PoseTrack_tc.wJeV5k;
        Ads_sc scVar = g5Var.ezDzCv6;
        return (!((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue() || TextUtils.isEmpty(this.l844Z)) ? longValue : this.HFMOOd6dn.optLong("cache_ttl_sec", ((Long) scVar.f6rOkeW(qcVar)).longValue());
    }

    public final boolean f6rOkeW() {
        if (whjgU()) {
            return false;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Ogv7kGi)).booleanValue()) {
            h32 h32Var = h32.YjE2wtb2;
            da0 da0Var = h32Var.pCMOplmOO.ADIKda;
            if (da0Var != null) {
                Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                f6rOkeW.kYyJL6z("action", "cld_reset");
                f6rOkeW.kYyJL6z("cld_lut_ms", String.valueOf(this.UgSSdblux));
                h32Var.QVd7WzeM.getClass();
                f6rOkeW.kYyJL6z("event_timestamp", String.valueOf(System.currentTimeMillis()));
                f6rOkeW.kYyJL6z("cld_ttl_sec", String.valueOf(ezDzCv6()));
                f6rOkeW.nccOKIk2y();
            }
        }
        this.f6rOkeW.clear();
        this.whjgU.clear();
        this.ezDzCv6.clear();
        this.ul9uLJUM = "";
        this.l844Z = "";
        this.HFMOOd6dn = null;
        this.pCMOplmOO = false;
        this.ADIKda.clear();
        this.AAWjF6fH = false;
        return true;
    }

    public final boolean whjgU() {
        if (!TextUtils.isEmpty(this.l844Z) && this.HFMOOd6dn != null) {
            long ezDzCv6 = ezDzCv6();
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (ezDzCv6 >= 0) {
                long j = this.UgSSdblux;
                if (j > currentTimeMillis || (currentTimeMillis - j) / 1000 > ezDzCv6) {
                    return false;
                }
            }
        }
        return true;
    }
}
