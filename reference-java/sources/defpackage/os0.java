package defpackage;

import android.os.Build;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class os0 {
    public final String f6rOkeW;
    public long ezDzCv6 = System.nanoTime();
    public int ul9uLJUM = 1;
    public LFZQT whjgU = new LFZQT(null);

    public os0(String str) {
        this.f6rOkeW = str;
    }

    public final void UgSSdblux(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        vs0.whjgU(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        Graphics_yhKfRoIU.YjE2wtb2.VyNX2(ezDzCv6(), "setLastActivity", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView ezDzCv6() {
        return (WebView) this.whjgU.get();
    }

    public void f6rOkeW() {
    }

    public final void l844Z(MLInfer_pr0 pr0Var, Ads_VXsn68o vXsn68o, JSONObject jSONObject) {
        String str;
        String str2 = pr0Var.HFMOOd6dn;
        JSONObject jSONObject2 = new JSONObject();
        vs0.whjgU(jSONObject2, "environment", "app");
        vs0.whjgU(jSONObject2, "adSessionType", (or0) vXsn68o.wZgCypW);
        JSONObject jSONObject3 = new JSONObject();
        String str3 = Build.MANUFACTURER;
        String str4 = Build.MODEL;
        vs0.whjgU(jSONObject3, "deviceType", lwH0w.LyrUgTu(str3, "; ", str4, new StringBuilder(String.valueOf(str3).length() + 2 + String.valueOf(str4).length())));
        vs0.whjgU(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        vs0.whjgU(jSONObject3, "os", "Android");
        vs0.whjgU(jSONObject2, "deviceInfo", jSONObject3);
        int krCyMP = EffectDef_ts0.krCyMP();
        if (krCyMP == 1) {
            str = "ctv";
        } else if (krCyMP == 2) {
            str = "mobile";
        } else {
            if (krCyMP != 3) {
                throw null;
            }
            str = "other";
        }
        vs0.whjgU(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        vs0.whjgU(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        MediaCodec_y40 y40Var = (MediaCodec_y40) vXsn68o.AAWjF6fH;
        vs0.whjgU(jSONObject4, "partnerName", (String) y40Var.AAWjF6fH);
        vs0.whjgU(jSONObject4, "partnerVersion", (String) y40Var.QVd7WzeM);
        vs0.whjgU(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        vs0.whjgU(jSONObject5, "libraryVersion", "1.6.9-google_20260729");
        vs0.whjgU(jSONObject5, "appId", js0.AAWjF6fH.ADIKda.getApplicationContext().getPackageName());
        vs0.whjgU(jSONObject2, "app", jSONObject5);
        String str5 = (String) vXsn68o.LyrUgTu;
        if (str5 != null) {
            vs0.whjgU(jSONObject2, "contentUrl", str5);
        }
        String str6 = (String) vXsn68o.ADIKda;
        if (str6 != null) {
            vs0.whjgU(jSONObject2, "customReferenceData", str6);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList((ArrayList) vXsn68o.ETXmI).iterator();
        if (!it.hasNext()) {
            Graphics_yhKfRoIU.YjE2wtb2.VyNX2(ezDzCv6(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
        } else {
            it.next().getClass();
            Analytics_hLre3N.K9OlLG();
        }
    }

    public void ul9uLJUM(MLInfer_pr0 pr0Var, Ads_VXsn68o vXsn68o) {
        l844Z(pr0Var, vXsn68o, null);
    }

    public void whjgU() {
        this.whjgU.clear();
    }
}
