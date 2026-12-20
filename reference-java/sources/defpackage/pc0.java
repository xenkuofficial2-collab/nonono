package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class pc0 {
    public static final Pattern K9OlLG = Pattern.compile("\\?");
    public final rq0 AAWjF6fH;
    public final ba0 ADIKda;
    public final Object ETXmI = new Object();
    public final String HFMOOd6dn;
    public List LyrUgTu;
    public final o20 QVd7WzeM;
    public final ScheduledExecutorService UgSSdblux;
    public final vQk05GH ezDzCv6;
    public final Ads_cv f6rOkeW;
    public final Executor l844Z;
    public final kp0 pCMOplmOO;
    public final mn0 ul9uLJUM;
    public Bundle wZgCypW;
    public final Context whjgU;
    public String yzolvGg;

    public pc0(Ads_cv cvVar, Context context, vQk05GH vqk05gh, mn0 mn0Var, jq jqVar, String str, kp0 kp0Var, ba0 ba0Var, un unVar, ScheduledExecutorService scheduledExecutorService, rq0 rq0Var, o20 o20Var) {
        this.f6rOkeW = cvVar;
        this.whjgU = context;
        this.ezDzCv6 = vqk05gh;
        this.ul9uLJUM = mn0Var;
        this.l844Z = jqVar;
        this.HFMOOd6dn = str;
        this.pCMOplmOO = kp0Var;
        this.ADIKda = ba0Var;
        this.UgSSdblux = scheduledExecutorService;
        this.AAWjF6fH = rq0Var;
        this.QVd7WzeM = o20Var;
    }

    public final String ezDzCv6(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.HFMOOd6dn));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            String concat = "Failed to update the ad types for rendering. ".concat(e.toString());
            int i = s90.whjgU;
            s90.HFMOOd6dn(concat);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z61 f6rOkeW(String str, String str2) {
        h2YQEP YjE2wtb2;
        String str3;
        String str4;
        String str5 = "";
        if (TextUtils.isEmpty(str)) {
            return PoseTrack_fr1.j8bBm6Bc(new dg0(15, "Invalid ad string."));
        }
        Context context = this.whjgU;
        hp0 pCMOplmOO = hp0.pCMOplmOO(context, 11);
        pCMOplmOO.f6rOkeW();
        ej VqSO4Lt = h32.YjE2wtb2.qLct9R1Ik.VqSO4Lt(context, this.ezDzCv6, this.f6rOkeW.ezDzCv6());
        Graphics_eUIIUBuip euiiubuip = EffectDef_gFtJR2g0.l844Z;
        UI_gj f6rOkeW = VqSO4Lt.f6rOkeW("google.afma.response.normalize", euiiubuip, euiiubuip);
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wAMCTqx)).booleanValue();
        int i = 7;
        Executor executor = this.l844Z;
        ba0 ba0Var = this.ADIKda;
        if (booleanValue) {
            try {
                str3 = str;
            } catch (JSONException unused) {
                str3 = str;
            }
            try {
                JSONObject jSONObject = new JSONObject(str3);
                this.yzolvGg = jSONObject.optString("fetch_url", "");
                this.LyrUgTu = EffectShapeDefinitions.rj2oTU(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
            } catch (JSONException unused2) {
                int i2 = s90.whjgU;
                s90.HFMOOd6dn("Invalid ad response.");
                str4 = this.yzolvGg;
                List list = this.LyrUgTu;
                if (TextUtils.isEmpty(str4)) {
                }
                int i3 = 6;
                g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(YjE2wtb2, new th(i, str2), executor), new c5(this, i3, f6rOkeW), executor), new th(i3, this), executor);
                EffectDef_s4NUsDJA4.jFnKp(nxY6Wnl, this.pCMOplmOO, pCMOplmOO, false);
                nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, 0, new Billing_jm(7, this)), kq.pCMOplmOO);
                return nxY6Wnl;
            }
            str4 = this.yzolvGg;
            List list2 = this.LyrUgTu;
            if (TextUtils.isEmpty(str4)) {
                ba0Var.whjgU("sst", "2");
                qc qcVar = PoseTrack_tc.wglSLK;
                g5 g5Var = g5.l844Z;
                Ads_sc scVar = g5Var.ezDzCv6;
                Ads_sc scVar2 = g5Var.ezDzCv6;
                String str6 = (String) scVar.f6rOkeW(qcVar);
                int i4 = 10;
                if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.Nn31NjBs)).booleanValue()) {
                    Pattern pattern = K9OlLG;
                    DataModel_i21 i21Var = new DataModel_i21(pattern);
                    pattern.matcher("").getClass();
                    PoseTrack_ATPsxy9L.Je7HgT(!r1.matches(), "The pattern may not match the empty string: %s", i21Var);
                    List VqSO4Lt2 = new JFQRMx(new MediaCodec_q20(i4, i21Var)).VqSO4Lt(str4);
                    if (VqSO4Lt2.size() < 2) {
                        YjE2wtb2 = PoseTrack_fr1.j8bBm6Bc(new dg0(1, "Invalid fetch URL."));
                    } else {
                        str5 = (String) VqSO4Lt2.get(1);
                        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                        str4 = Uri.parse(str4).buildUpon().query(null).build().toString();
                    }
                }
                YjE2wtb2 = PoseTrack_fr1.HyZdy((v71) PoseTrack_fr1.DeqBrqJkz(v71.rj2oTU(kq.f6rOkeW.whjgU(new Billing_n5(this, i4, new md0(str4, 60000, new HashMap(), str5.getBytes(StandardCharsets.UTF_8), str6)))), ((Integer) scVar2.f6rOkeW(PoseTrack_tc.w0C8eZN)).intValue(), TimeUnit.MILLISECONDS, this.UgSSdblux), Exception.class, new c5(this, i, list2), executor);
            } else {
                YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(str3);
                ba0Var.whjgU("sst", "1");
            }
        } else {
            YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(str);
            ba0Var.whjgU("sst", "1");
        }
        int i32 = 6;
        g71 nxY6Wnl2 = PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.nxY6Wnl(YjE2wtb2, new th(i, str2), executor), new c5(this, i32, f6rOkeW), executor), new th(i32, this), executor);
        EffectDef_s4NUsDJA4.jFnKp(nxY6Wnl2, this.pCMOplmOO, pCMOplmOO, false);
        nxY6Wnl2.l844Z(new Ads_z71(nxY6Wnl2, 0, new Billing_jm(7, this)), kq.pCMOplmOO);
        return nxY6Wnl2;
    }

    public final void whjgU(int i) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qYNPmCh)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, this.ADIKda, cJndfciT.l844Z(i));
        }
    }
}
