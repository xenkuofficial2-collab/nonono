package defpackage;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class wt {
    public final GLRender_qv0 f6rOkeW;
    public final Graphics_st whjgU;

    public wt(Graphics_st stVar, GLRender_qv0 qv0Var) {
        this.f6rOkeW = qv0Var;
        this.whjgU = stVar;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            s90.f6rOkeW("Click string Net_is empty, not proceeding.");
            return "";
        }
        Graphics_st stVar = this.whjgU;
        UI_c6 c6Var = stVar.AAWjF6fH;
        if (c6Var == null) {
            s90.f6rOkeW("Signal utils Net_is empty, ignoring.");
            return "";
        }
        UI_a6 a6Var = c6Var.whjgU;
        if (a6Var == null) {
            s90.f6rOkeW("Signals object Net_is empty, ignoring.");
            return "";
        }
        if (stVar.getContext() != null) {
            return a6Var.ezDzCv6(stVar.getContext(), str, stVar, stVar.ADIKda.f6rOkeW);
        }
        s90.f6rOkeW("Context Net_is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignals() {
        Graphics_st stVar = this.whjgU;
        UI_c6 c6Var = stVar.AAWjF6fH;
        if (c6Var == null) {
            s90.f6rOkeW("Signal utils Net_is empty, ignoring.");
            return "";
        }
        UI_a6 a6Var = c6Var.whjgU;
        if (a6Var == null) {
            s90.f6rOkeW("Signals object Net_is empty, ignoring.");
            return "";
        }
        if (stVar.getContext() != null) {
            return a6Var.ADIKda(stVar.getContext(), stVar, stVar.ADIKda.f6rOkeW);
        }
        s90.f6rOkeW("Context Net_is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignalsJson() {
        Graphics_st stVar = this.whjgU;
        PoseTrack_tc.f6rOkeW(stVar.getContext());
        String viewSignals = getViewSignals();
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Y2tFac8KB)).booleanValue()) {
            return viewSignals;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ms", viewSignals);
            Graphics_xt xtVar = stVar.v1apS;
            q00 q00Var = xtVar != null ? xtVar.Nz1TwXGk : null;
            if (q00Var != null) {
                long j = q00Var.f6rOkeW.get();
                if (j > 0) {
                    jSONObject.put("plcmtid", j);
                }
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            s90.whjgU();
            return "";
        }
    }

    @JavascriptInterface
    public void notify(String str) {
        if (!TextUtils.isEmpty(str)) {
            UI_d22.ETXmI.post(new UI_qs(this, 2, str));
        } else {
            int i = s90.whjgU;
            s90.HFMOOd6dn("URL Net_is empty, ignoring message");
        }
    }
}
