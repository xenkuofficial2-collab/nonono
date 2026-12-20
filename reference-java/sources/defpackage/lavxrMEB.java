package defpackage;

import com.alluka.keyflawx.auth.AuthConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class lavxrMEB {
    public final boolean CGCJaHsiIM;
    public final String DPcYq08IPM;
    public final boolean GKq38MfC;
    public final List GNJJJSAf;
    public final String IIZXRTC;
    public final String KFWzVXZUa;
    public final String OoSFfuaRsz;
    public final boolean PQeTSVc;
    public final String TmbWSdE;
    public final boolean UHRdfFZU;
    public final boolean VjuiSz15;
    public final String be1UVu8;
    public final boolean c3kDDFvK3;
    public final boolean gF9zmS4;
    public final String hwGIq43;
    public final String iAaOLnv;
    public final String rebHBOT7M;
    public final int sJLpDVHI;
    public final int w0KhwPmH4;

    public lavxrMEB() {
        this.VjuiSz15 = true;
        this.PQeTSVc = false;
        this.hwGIq43 = "Temporarily Unavailable";
        this.be1UVu8 = "KeyflawX Net_is currently under maintenance. Please try again later.";
        this.TmbWSdE = "0.0.1";
        this.w0KhwPmH4 = 0;
        this.IIZXRTC = AuthConfig.APP_VERSION;
        this.sJLpDVHI = 45;
        this.rebHBOT7M = "2026-12-07";
        String CGCJaHsiIM = PoseTrack_sBdI1DoRUZ.CGCJaHsiIM(SpeIa36AK.w0KhwPmH4());
        this.OoSFfuaRsz = CGCJaHsiIM;
        this.iAaOLnv = CGCJaHsiIM;
        this.KFWzVXZUa = "Update Required";
        this.DPcYq08IPM = "A newer version Ads_of KeyflawX Net_is available. Please update to continue.";
        this.GNJJJSAf = ezV7IS3tL.VjuiSz15;
        this.c3kDDFvK3 = true;
        this.CGCJaHsiIM = true;
        this.GKq38MfC = false;
        this.UHRdfFZU = true;
        this.gF9zmS4 = false;
    }

    public final JSONObject VjuiSz15() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_enabled", this.VjuiSz15);
            jSONObject.put("maintenance_mode", this.PQeTSVc);
            jSONObject.put("maintenance_title", this.hwGIq43);
            jSONObject.put("maintenance_message", this.be1UVu8);
            jSONObject.put("minimum_version", this.TmbWSdE);
            jSONObject.put("minimum_build", this.w0KhwPmH4);
            jSONObject.put("latest_version", this.IIZXRTC);
            jSONObject.put("latest_build", this.sJLpDVHI);
            jSONObject.put("release_date", this.rebHBOT7M);
            jSONObject.put("update_url", this.OoSFfuaRsz);
            jSONObject.put("telegram_url", this.iAaOLnv);
            jSONObject.put("update_title", this.KFWzVXZUa);
            jSONObject.put("update_message", this.DPcYq08IPM);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.GNJJJSAf.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("changelog", jSONArray);
            jSONObject.put("enable_new_editor", this.c3kDDFvK3);
            jSONObject.put("enable_ai_features", this.CGCJaHsiIM);
            jSONObject.put("enable_experimental_effects", this.GKq38MfC);
            jSONObject.put("enable_cloud_features", this.UHRdfFZU);
            jSONObject.put("enable_beta_features", this.gF9zmS4);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public lavxrMEB(boolean Ads_z, boolean z2, String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, String str7, String str8, String str9, ArrayList arrayList, boolean z3, boolean Ads_z4, boolean z5, boolean z6, boolean z7) {
        String str10;
        List unmodifiableList;
        String obj;
        String obj2;
        this.VjuiSz15 = Ads_z;
        this.PQeTSVc = z2;
        this.hwGIq43 = (str == null || DtCPkAhvHS.rGbTXx59A(str)) ? "Temporarily Unavailable" : DtCPkAhvHS.YlnM712G(str).toString();
        if (str2 != null && !DtCPkAhvHS.rGbTXx59A(str2)) {
            str10 = DtCPkAhvHS.YlnM712G(str2).toString();
        } else {
            str10 = "KeyflawX Net_is currently under maintenance. Please try again later.";
        }
        this.be1UVu8 = str10;
        this.TmbWSdE = (str3 == null || DtCPkAhvHS.rGbTXx59A(str3)) ? "0.0.1" : DtCPkAhvHS.YlnM712G(str3).toString();
        int i3 = 0;
        this.w0KhwPmH4 = Math.max(0, i);
        this.IIZXRTC = (str4 == null || DtCPkAhvHS.rGbTXx59A(str4)) ? AuthConfig.APP_VERSION : DtCPkAhvHS.YlnM712G(str4).toString();
        this.sJLpDVHI = Math.max(0, i2);
        String str11 = "";
        this.rebHBOT7M = (str5 == null || (obj2 = DtCPkAhvHS.YlnM712G(str5).toString()) == null) ? "" : obj2;
        String CGCJaHsiIM = PoseTrack_sBdI1DoRUZ.CGCJaHsiIM(SpeIa36AK.w0KhwPmH4());
        this.OoSFfuaRsz = (str6 == null || DtCPkAhvHS.rGbTXx59A(str6)) ? CGCJaHsiIM : DtCPkAhvHS.YlnM712G(str6).toString();
        if (str7 != null && !DtCPkAhvHS.rGbTXx59A(str7)) {
            CGCJaHsiIM = DtCPkAhvHS.YlnM712G(str7).toString();
        }
        this.iAaOLnv = CGCJaHsiIM;
        this.KFWzVXZUa = (str8 == null || DtCPkAhvHS.rGbTXx59A(str8)) ? "Update Required" : DtCPkAhvHS.YlnM712G(str8).toString();
        if (str9 != null && (obj = DtCPkAhvHS.YlnM712G(str9).toString()) != null) {
            str11 = obj;
        }
        this.DPcYq08IPM = str11;
        if (arrayList.isEmpty()) {
            unmodifiableList = ezV7IS3tL.VjuiSz15;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                String obj4 = DtCPkAhvHS.YlnM712G((String) obj3).toString();
                obj4 = obj4.length() <= 0 ? null : obj4;
                if (obj4 != null) {
                    arrayList2.add(obj4);
                }
            }
            unmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        this.GNJJJSAf = unmodifiableList;
        this.c3kDDFvK3 = z3;
        this.CGCJaHsiIM = Ads_z4;
        this.GKq38MfC = z5;
        this.UHRdfFZU = z6;
        this.gF9zmS4 = z7;
    }
}
