package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Graphics_g70 {
    public final r80 AAWjF6fH;
    public final Ads_n70 ADIKda;
    public final e80 ETXmI;
    public final Executor HFMOOd6dn;
    public final Graphics_he0 K9OlLG;
    public final rq0 LyrUgTu;
    public final ScheduledExecutorService QVd7WzeM;
    public final ja UgSSdblux;
    public final UI_nn0 VqSO4Lt;
    public final UI_c6 ezDzCv6;
    public final Context f6rOkeW;
    public final MediaCodec_y40 l844Z;
    public final ye pCMOplmOO;
    public final ba0 qLct9R1Ik;
    public final Ads_p00 rGxYDgGQl;
    public final pa0 rj2oTU;
    public final vQk05GH ul9uLJUM;
    public final be0 wZgCypW;
    public final Graphics_x60 whjgU;
    public final da0 yzolvGg;

    public Graphics_g70(Context context, Graphics_x60 x60Var, UI_c6 c6Var, vQk05GH vqk05gh, MediaCodec_y40 y40Var, ja jaVar, jq jqVar, mn0 mn0Var, Ads_n70 n70Var, r80 r80Var, ScheduledExecutorService scheduledExecutorService, da0 da0Var, rq0 rq0Var, be0 be0Var, e80 e80Var, Graphics_he0 he0Var, UI_nn0 nn0Var, ba0 ba0Var, pa0 pa0Var, Ads_p00 p00Var) {
        this.f6rOkeW = context;
        this.whjgU = x60Var;
        this.ezDzCv6 = c6Var;
        this.ul9uLJUM = vqk05gh;
        this.l844Z = y40Var;
        this.UgSSdblux = jaVar;
        this.HFMOOd6dn = jqVar;
        this.pCMOplmOO = mn0Var.AAWjF6fH;
        this.ADIKda = n70Var;
        this.AAWjF6fH = r80Var;
        this.QVd7WzeM = scheduledExecutorService;
        this.yzolvGg = da0Var;
        this.LyrUgTu = rq0Var;
        this.wZgCypW = be0Var;
        this.ETXmI = e80Var;
        this.K9OlLG = he0Var;
        this.VqSO4Lt = nn0Var;
        this.qLct9R1Ik = ba0Var;
        this.rj2oTU = pa0Var;
        this.rGxYDgGQl = p00Var;
    }

    public static final Ads_ei0 UgSSdblux(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("reason");
        String optString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return null;
        }
        return new Ads_ei0(optString, optString2);
    }

    public static Integer ezDzCv6(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("Ads_b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final h2YQEP f6rOkeW(JSONArray jSONArray, boolean Ads_z, boolean z2, int i) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return PoseTrack_fr1.YjE2wtb2(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, this.qLct9R1Ik, cJndfciT.l844Z(i));
        }
        for (int i2 = 0; i2 < length; i2++) {
            arrayList.add(whjgU(jSONArray.optJSONObject(i2), Ads_z, 0));
        }
        return PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.udFZ2CUi(arrayList), xUr1Qlpx.AAWjF6fH, this.HFMOOd6dn);
    }

    public final u71 l844Z(String str, boolean Ads_z, h2YQEP h2yqep) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.l8D8scy7d)).booleanValue()) {
            EffectDef_L2rF0s4.jFnKp(h2yqep, str, this.HFMOOd6dn);
        }
        return Ads_z ? PoseTrack_fr1.nxY6Wnl(h2yqep, new ij(1, h2yqep), kq.pCMOplmOO) : PoseTrack_fr1.HyZdy(h2yqep, Exception.class, new M5e2D(2), kq.pCMOplmOO);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g71 ul9uLJUM(JSONObject jSONObject, zm0 zm0Var, bn0 bn0Var, y4 y4Var, zo zoVar) {
        c12 c12Var;
        String optString = jSONObject.optString("base_url");
        String optString2 = jSONObject.optString("html");
        int i = 0;
        int optInt = jSONObject.optInt("width", 0);
        int optInt2 = jSONObject.optInt("height", 0);
        if (optInt != 0) {
            i = optInt;
        } else if (optInt2 == 0) {
            c12Var = c12.f6rOkeW();
            Ads_n70 n70Var = this.ADIKda;
            n70Var.getClass();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
                cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, n70Var.AAWjF6fH, "native-assets-loading-video-composition-start");
            }
            g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new Ads_e70(n70Var, c12Var, zm0Var, bn0Var, y4Var, zoVar, optString, optString2, 1), n70Var.whjgU);
            return PoseTrack_fr1.nxY6Wnl(nxY6Wnl, new f70(nxY6Wnl, 1), kq.pCMOplmOO);
        }
        c12Var = new c12(this.f6rOkeW, new bbMhSW(i, optInt2));
        Ads_n70 n70Var2 = this.ADIKda;
        n70Var2.getClass();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
        }
        g71 nxY6Wnl2 = PoseTrack_fr1.nxY6Wnl(c81.AAWjF6fH, new Ads_e70(n70Var2, c12Var, zm0Var, bn0Var, y4Var, zoVar, optString, optString2, 1), n70Var2.whjgU);
        return PoseTrack_fr1.nxY6Wnl(nxY6Wnl2, new f70(nxY6Wnl2, 1), kq.pCMOplmOO);
    }

    public final h2YQEP whjgU(JSONObject jSONObject, boolean Ads_z, int i) {
        double d;
        h2YQEP vnhhF08tq;
        if (jSONObject == null) {
            return c81.AAWjF6fH;
        }
        qc qcVar = PoseTrack_tc.gUDwEioZs;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        boolean booleanValue = ((Boolean) scVar.f6rOkeW(qcVar)).booleanValue();
        HashMap hashMap = null;
        if (booleanValue && jSONObject.has((String) scVar2.f6rOkeW(PoseTrack_tc.bGaas))) {
            hashMap = new HashMap();
            for (String str : ((String) scVar2.f6rOkeW(PoseTrack_tc.vMqUwkAlT)).split(",")) {
                try {
                    hashMap.put(str, jSONObject.getString(str));
                } catch (JSONException unused) {
                }
            }
        }
        HashMap hashMap2 = hashMap;
        final String optString = jSONObject.optString("url");
        if (TextUtils.isEmpty(optString) && hashMap2 == null) {
            return c81.AAWjF6fH;
        }
        qc qcVar2 = PoseTrack_tc.iWnsRg;
        g5 g5Var2 = g5.l844Z;
        if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue() && i != 0) {
            cJndfciT.LjzdkTaiR(h32.YjE2wtb2.QVd7WzeM, this.qLct9R1Ik, cJndfciT.l844Z(i));
        }
        final double optDouble = jSONObject.optDouble("scale", 1.0d);
        final boolean optBoolean = jSONObject.optBoolean("is_transparent", true);
        final int optInt = jSONObject.optInt("width", -1);
        final int optInt2 = jSONObject.optInt("height", -1);
        if (Ads_z) {
            d = optDouble;
        } else {
            if (hashMap2 == null) {
                final Graphics_x60 x60Var = this.whjgU;
                Executor executor = x60Var.ezDzCv6;
                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.fYUvDJ)).booleanValue() && optString != null && optString.startsWith("data:")) {
                    vnhhF08tq = PoseTrack_fr1.IexGxNR(new Callable() { // from class: v60
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            Graphics_x60 x60Var2 = Graphics_x60.this;
                            x60Var2.getClass();
                            String str2 = optString;
                            int indexOf = str2.indexOf(",");
                            if (indexOf == -1) {
                                Analytics_hLre3N.wZgCypW("Bad data URL: Ads_no ',' found for base64 data");
                                return null;
                            }
                            if (!str2.substring(0, indexOf).endsWith(";base64")) {
                                Analytics_hLre3N.wZgCypW("Bad data URL: only base64 Net_is supported");
                                return null;
                            }
                            int indexOf2 = str2.indexOf(":");
                            int indexOf3 = str2.indexOf(";");
                            if (indexOf2 != -1 && str2.substring(indexOf2 + 1, indexOf3).startsWith("image/")) {
                                return x60Var2.f6rOkeW(Base64.decode(str2.substring(indexOf + 1), 0), optDouble, optBoolean);
                            }
                            Analytics_hLre3N.wZgCypW("Bad data URL: only image media Net_is supported");
                            return null;
                        }
                    }, executor);
                } else {
                    x60Var.f6rOkeW.getClass();
                    pq pqVar = new pq();
                    ld.f6rOkeW.ADIKda(new wc(optString, pqVar));
                    vnhhF08tq = PoseTrack_fr1.vnhhF08tq(pqVar, new h21() { // from class: w60
                        @Override // defpackage.h21
                        public final /* synthetic */ Object apply(Object obj) {
                            Graphics_x60 x60Var2 = Graphics_x60.this;
                            x60Var2.getClass();
                            return x60Var2.f6rOkeW(((m0) obj).whjgU, optDouble, optBoolean);
                        }
                    }, executor);
                }
                return l844Z("NativeAssetsLoader.loadImage", jSONObject.optBoolean("require"), PoseTrack_fr1.vnhhF08tq(vnhhF08tq, new h21() { // from class: d70
                    @Override // defpackage.h21
                    public final /* synthetic */ Object apply(Object obj) {
                        return new Ads_we(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(optString), optDouble, optInt, optInt2, null);
                    }
                }, this.HFMOOd6dn));
            }
            d = optDouble;
        }
        return PoseTrack_fr1.YjE2wtb2(new Ads_we(null, Uri.parse(optString), d, optInt, optInt2, hashMap2));
    }
}
