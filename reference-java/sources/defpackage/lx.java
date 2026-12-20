package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class lx implements dj {
    public final v8 AAWjF6fH;
    public final Context ADIKda;
    public final PowerManager QVd7WzeM;

    public lx(Context context, v8 v8Var) {
        this.ADIKda = context;
        this.AAWjF6fH = v8Var;
        this.QVd7WzeM = (PowerManager) context.getSystemService("power");
    }

    @Override // defpackage.dj
    /* renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    public final JSONObject rGxYDgGQl(nx nxVar) {
        boolean Ads_z;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        w8 w8Var = nxVar.l844Z;
        if (w8Var == null) {
            jSONObject = new JSONObject();
        } else {
            v8 v8Var = this.AAWjF6fH;
            if (v8Var.whjgU == null) {
                throw new JSONException("Active view Info cannot be null.");
            }
            boolean z2 = w8Var.f6rOkeW;
            JSONObject jSONObject3 = new JSONObject();
            JSONObject put = jSONObject3.put("afmaVersion", v8Var.ul9uLJUM).put("activeViewJSON", v8Var.whjgU).put("timestamp", nxVar.ezDzCv6).put("adFormat", v8Var.f6rOkeW).put("hashCode", v8Var.ezDzCv6).put("isMraid", false).put("isStopped", false).put("isPaused", nxVar.whjgU).put("isNative", v8Var.l844Z).put("isScreenOn", this.QVd7WzeM.isInteractive());
            ojGSIEdkY ojgsiedky = h32.YjE2wtb2.ADIKda;
            synchronized (ojgsiedky) {
                Ads_z = ojgsiedky.f6rOkeW;
            }
            JSONObject put2 = put.put("appMuted", Ads_z).put("appVolume", r10.ADIKda.f6rOkeW());
            Context context = this.ADIKda;
            put2.put("deviceVolume", ojGSIEdkY.whjgU(context.getApplicationContext()));
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            JSONObject put3 = jSONObject3.put("windowVisibility", w8Var.whjgU).put("isAttachedToWindow", z2);
            JSONObject jSONObject4 = new JSONObject();
            Rect rect = w8Var.ezDzCv6;
            JSONObject put4 = put3.put("viewBox", jSONObject4.put("top", rect.top).put("bottom", rect.bottom).put("left", rect.left).put("right", rect.right));
            JSONObject jSONObject5 = new JSONObject();
            Rect rect2 = w8Var.ul9uLJUM;
            JSONObject put5 = put4.put("adBox", jSONObject5.put("top", rect2.top).put("bottom", rect2.bottom).put("left", rect2.left).put("right", rect2.right));
            JSONObject jSONObject6 = new JSONObject();
            Rect rect3 = w8Var.l844Z;
            JSONObject put6 = put5.put("globalVisibleBox", jSONObject6.put("top", rect3.top).put("bottom", rect3.bottom).put("left", rect3.left).put("right", rect3.right)).put("globalVisibleBoxVisible", w8Var.UgSSdblux);
            JSONObject jSONObject7 = new JSONObject();
            Rect rect4 = w8Var.HFMOOd6dn;
            JSONObject put7 = put6.put("localVisibleBox", jSONObject7.put("top", rect4.top).put("bottom", rect4.bottom).put("left", rect4.left).put("right", rect4.right)).put("localVisibleBoxVisible", w8Var.pCMOplmOO);
            JSONObject jSONObject8 = new JSONObject();
            Rect rect5 = w8Var.ADIKda;
            put7.put("hitBox", jSONObject8.put("top", rect5.top).put("bottom", rect5.bottom).put("left", rect5.left).put("right", rect5.right)).put("screenDensity", displayMetrics.density);
            jSONObject3.put("isVisible", nxVar.f6rOkeW);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rryIyb)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = w8Var.QVd7WzeM;
                if (list != null) {
                    for (Rect rect6 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect6.top).put("bottom", rect6.bottom).put("left", rect6.left).put("right", rect6.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(nxVar.ul9uLJUM)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
