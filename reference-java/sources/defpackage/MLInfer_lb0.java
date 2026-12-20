package defpackage;

import com.google.mediapipe.framework.AssetCacheDbHelper;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class MLInfer_lb0 {
    public final boolean HFMOOd6dn;
    public final int UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final int ul9uLJUM;
    public final String whjgU;

    public MLInfer_lb0(String str, String str2, String str3, int i, String str4, int i2, boolean Ads_z) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = i;
        this.l844Z = str4;
        this.UgSSdblux = i2;
        this.HFMOOd6dn = Ads_z;
    }

    public final JSONObject f6rOkeW() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.f6rOkeW);
        jSONObject.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, this.ezDzCv6);
        qc qcVar = PoseTrack_tc.rNdqki;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            jSONObject.put("sdkVersion", this.whjgU);
        }
        jSONObject.put("status", this.ul9uLJUM);
        jSONObject.put("description", this.l844Z);
        jSONObject.put("initializationLatencyMillis", this.UgSSdblux);
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.p6neFw)).booleanValue()) {
            jSONObject.put("supportsInitialization", this.HFMOOd6dn);
        }
        return jSONObject;
    }
}
