package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class EAVuhBs {
    public final ns1 AAWjF6fH;
    public final rq0 ADIKda;
    public final Graphics_u90 ETXmI;
    public final boolean HFMOOd6dn;
    public final NlXgJi QVd7WzeM;
    public final ja0 UgSSdblux;
    public final UI_c6 ezDzCv6;
    public final Context f6rOkeW;
    public final int l844Z;
    public final jq pCMOplmOO = kq.UgSSdblux;
    public final UI_nn0 ul9uLJUM;
    public final WebView whjgU;

    public EAVuhBs(WebView webView, UI_c6 c6Var, ja0 ja0Var, rq0 rq0Var, UI_nn0 nn0Var, ns1 ns1Var, NlXgJi nlXgJi, Graphics_u90 u90Var) {
        this.whjgU = webView;
        Context context = webView.getContext();
        this.f6rOkeW = context;
        this.ezDzCv6 = c6Var;
        this.UgSSdblux = ja0Var;
        PoseTrack_tc.f6rOkeW(context);
        qc qcVar = PoseTrack_tc.gMsaley1b;
        g5 g5Var = g5.l844Z;
        this.l844Z = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
        this.HFMOOd6dn = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.yTQFys)).booleanValue();
        this.ADIKda = rq0Var;
        this.ul9uLJUM = nn0Var;
        this.AAWjF6fH = ns1Var;
        this.QVd7WzeM = nlXgJi;
        this.ETXmI = u90Var;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        try {
            h32 h32Var = h32.YjE2wtb2;
            h32Var.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String pCMOplmOO = this.ezDzCv6.whjgU.pCMOplmOO(this.f6rOkeW, str, this.whjgU);
            if (this.HFMOOd6dn) {
                h32Var.QVd7WzeM.getClass();
                EffectDef_swMCD5Wa.HyZdy(this.UgSSdblux, "csg", new Pair("clat", String.valueOf(System.currentTimeMillis() - currentTimeMillis)));
            }
            return pCMOplmOO;
        } catch (RuntimeException e) {
            int i = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("TaggingLibraryJsInterface.getClickSignals", e);
            return "";
        }
    }

    @JavascriptInterface
    public String getClickSignalsWithTimeout(String str, int i) {
        if (i <= 0) {
            String wZgCypW = H6OWkXZ5h.wZgCypW("Invalid timeout for getting click signals. Timeout=", i, new StringBuilder(String.valueOf(i).length() + 51));
            int i2 = s90.whjgU;
            s90.ul9uLJUM(wZgCypW);
            return "";
        }
        try {
            return (String) kq.f6rOkeW.whjgU(new Billing_n5(this, 2, str)).get(Math.min(i, this.l844Z), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            int i3 = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("TaggingLibraryJsInterface.getClickSignalsWithTimeout", e);
            return e instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public String getQueryInfo() {
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        String uuid = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        f8 f8Var = new f8(this, uuid);
        if (((Boolean) fe.l844Z.udFZ2CUi()).booleanValue()) {
            this.AAWjF6fH.f6rOkeW(this.whjgU, f8Var);
            return uuid;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hjjDEj)).booleanValue()) {
            this.pCMOplmOO.execute(new WorkMgr_Kbtp3P(10, this, bundle, f8Var));
            return uuid;
        }
        WorkMgr_ODfsaj.QVd7WzeM(this.f6rOkeW, new EOjDpU((kvO9QgP) new kvO9QgP(1).x54gS(bundle)), f8Var);
        return uuid;
    }

    @JavascriptInterface
    public String getViewSignals() {
        try {
            h32 h32Var = h32.YjE2wtb2;
            h32Var.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String ADIKda = this.ezDzCv6.whjgU.ADIKda(this.f6rOkeW, this.whjgU, null);
            if (this.HFMOOd6dn) {
                h32Var.QVd7WzeM.getClass();
                EffectDef_swMCD5Wa.HyZdy(this.UgSSdblux, "vsg", new Pair("vlat", String.valueOf(System.currentTimeMillis() - currentTimeMillis)));
            }
            return ADIKda;
        } catch (RuntimeException e) {
            int i = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("TaggingLibraryJsInterface.getViewSignals", e);
            return "";
        }
    }

    @JavascriptInterface
    public String getViewSignalsWithTimeout(int i) {
        if (i <= 0) {
            String wZgCypW = H6OWkXZ5h.wZgCypW("Invalid timeout for getting view signals. Timeout=", i, new StringBuilder(String.valueOf(i).length() + 50));
            int i2 = s90.whjgU;
            s90.ul9uLJUM(wZgCypW);
            return "";
        }
        try {
            return (String) kq.f6rOkeW.whjgU(new PoseTrack_e6(1, this)).get(Math.min(i, this.l844Z), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            int i3 = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("TaggingLibraryJsInterface.getViewSignalsWithTimeout", e);
            return e instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public void recordClick(String str) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.FUVvZxWGi)).booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        kq.f6rOkeW.execute(new Ads_z71(this, 21, str));
    }

    @JavascriptInterface
    public void reportTouchEvent(String str) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i2 = jSONObject.getInt("x");
            int i3 = jSONObject.getInt("y");
            int i4 = jSONObject.getInt("duration_ms");
            float f = (float) jSONObject.getDouble("force");
            int i5 = jSONObject.getInt("type");
            if (i5 != 0) {
                i = 1;
                if (i5 != 1) {
                    i = 2;
                    if (i5 != 2) {
                        i = 3;
                        if (i5 != 3) {
                            i = -1;
                        }
                    }
                }
            } else {
                i = 0;
            }
            try {
                this.ezDzCv6.whjgU.whjgU(MotionEvent.obtain(0L, i4, i, i2, i3, f, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (JSONException e) {
                e = e;
                int i6 = s90.whjgU;
                s90.l844Z();
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("TaggingLibraryJsInterface.reportTouchEvent", e);
            }
        } catch (RuntimeException | JSONException e2) {
            e = e2;
        }
    }
}
