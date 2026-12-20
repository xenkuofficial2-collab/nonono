package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_d50 implements UI_x50 {
    public final y50 AAWjF6fH;
    public final Context ADIKda;
    public sz BeCsUfuE;
    public final y4 DeqBrqJkz;
    public final b80 ETXmI;
    public final f60 HyZdy;
    public final f10 K9OlLG;
    public final W5H5um5N LjzdkTaiR;
    public final UI_c6 LyrUgTu;
    public final ox O6GpiiET;
    public final JSONObject QVd7WzeM;
    public final b40 VqSO4Lt;
    public final kp0 efpUr;
    public final h20 jFnKp;
    public final UI_a40 kYyJL6z;
    public final u80 nccOKIk2y;
    public final q00 nxY6Wnl;
    public final zm0 qLct9R1Ik;
    public final mn0 rGxYDgGQl;
    public final vQk05GH rj2oTU;
    public final rq0 u7AVZt5;
    public final UI_h60 v1apS;
    public boolean wDcZsq;
    public final Graphics_he0 wG8XtF;
    public final p10 wZgCypW;
    public final UI_u50 yzolvGg;
    public boolean YjE2wtb2 = false;
    public boolean JDp16 = false;
    public boolean rDKpR1 = false;
    public Point lfEweIeJ = new Point();
    public Point j8bBm6Bc = new Point();
    public long Nz1TwXGk = 0;
    public long IexGxNR = 0;

    public UI_d50(Context context, y50 y50Var, JSONObject jSONObject, b80 b80Var, UI_u50 u50Var, UI_c6 c6Var, p10 p10Var, f10 f10Var, b40 b40Var, zm0 zm0Var, vQk05GH vqk05gh, mn0 mn0Var, ox oxVar, UI_h60 h60Var, W5H5um5N w5H5um5N, UI_a40 a40Var, rq0 rq0Var, kp0 kp0Var, Graphics_he0 he0Var, u80 u80Var, f60 f60Var, h20 h20Var, y4 y4Var, q00 q00Var) {
        this.ADIKda = context;
        this.AAWjF6fH = y50Var;
        this.QVd7WzeM = jSONObject;
        this.ETXmI = b80Var;
        this.yzolvGg = u50Var;
        this.LyrUgTu = c6Var;
        this.wZgCypW = p10Var;
        this.K9OlLG = f10Var;
        this.VqSO4Lt = b40Var;
        this.qLct9R1Ik = zm0Var;
        this.rj2oTU = vqk05gh;
        this.rGxYDgGQl = mn0Var;
        this.O6GpiiET = oxVar;
        this.v1apS = h60Var;
        this.LjzdkTaiR = w5H5um5N;
        this.kYyJL6z = a40Var;
        this.u7AVZt5 = rq0Var;
        this.efpUr = kp0Var;
        this.wG8XtF = he0Var;
        this.nccOKIk2y = u80Var;
        this.HyZdy = f60Var;
        this.jFnKp = h20Var;
        this.DeqBrqJkz = y4Var;
        this.nxY6Wnl = q00Var;
    }

    @Override // defpackage.UI_x50
    public final void AAWjF6fH(View view) {
        this.lfEweIeJ = new Point();
        this.j8bBm6Bc = new Point();
        if (view != null) {
            UI_a40 a40Var = this.kYyJL6z;
            synchronized (a40Var) {
                WeakHashMap weakHashMap = a40Var.AAWjF6fH;
                if (weakHashMap.containsKey(view)) {
                    ((UI_y8) weakHashMap.get(view)).rGxYDgGQl.remove(a40Var);
                    weakHashMap.remove(view);
                }
            }
        }
        this.wDcZsq = false;
    }

    @Override // defpackage.UI_x50
    public final void ADIKda() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.QVd7WzeM);
            EffectDef_L2rF0s4.jFnKp(this.ETXmI.f6rOkeW("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression", kq.pCMOplmOO);
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    @Override // defpackage.UI_x50
    public final JSONObject ETXmI(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        JSONObject ezDzCv6 = ezDzCv6(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.rDKpR1 && this.QVd7WzeM.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (ezDzCv6 != null) {
                jSONObject.put("nas", ezDzCv6);
            }
            return jSONObject;
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
            return jSONObject;
        }
    }

    @Override // defpackage.UI_x50
    public final boolean HFMOOd6dn() {
        return this.QVd7WzeM.optBoolean("allow_custom_click_gesture", false);
    }

    @Override // defpackage.UI_x50
    public final void K9OlLG() {
        nccOKIk2y(null, null, null, null, null, null, false, null);
    }

    public final String LjzdkTaiR(View view, Map map) {
        if (map != null && view != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int VqSO4Lt = this.yzolvGg.VqSO4Lt();
        if (VqSO4Lt == 1) {
            return "1099";
        }
        if (VqSO4Lt == 2) {
            return "2099";
        }
        if (VqSO4Lt != 6) {
            return null;
        }
        return "3099";
    }

    @Override // defpackage.UI_x50
    public final void LyrUgTu() {
        View view;
        if (this.QVd7WzeM.optBoolean("custom_one_point_five_click_enabled", false)) {
            UI_h60 h60Var = this.v1apS;
            if (h60Var.QVd7WzeM == null || h60Var.LyrUgTu == null) {
                return;
            }
            h60Var.yzolvGg = null;
            h60Var.LyrUgTu = null;
            WeakReference weakReference = h60Var.wZgCypW;
            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                view.setClickable(false);
                view.setOnClickListener(null);
                h60Var.wZgCypW = null;
            }
            try {
                fg fgVar = h60Var.QVd7WzeM;
                fgVar.WAs82OgJ(fgVar.ZcicS(), 2);
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // defpackage.UI_x50
    public final boolean Nz1TwXGk() {
        if (u7AVZt5() == 0) {
            return true;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue()) {
            return this.rGxYDgGQl.AAWjF6fH.qLct9R1Ik;
        }
        return true;
    }

    @Override // defpackage.UI_x50
    public final boolean O6GpiiET(Bundle bundle) {
        if (wZgCypW("impression_reporting")) {
            return nccOKIk2y(null, null, null, null, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Thgr2pem)).booleanValue() ? efpUr(null) : null, Ads_k3.HFMOOd6dn.f6rOkeW.ETXmI(bundle, null), false, null);
        }
        int i = s90.whjgU;
        s90.ul9uLJUM("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
        return false;
    }

    @Override // defpackage.UI_x50
    public final void QVd7WzeM(fg fgVar) {
        if (!this.QVd7WzeM.optBoolean("custom_one_point_five_click_enabled", false)) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        UI_h60 h60Var = this.v1apS;
        b80 b80Var = h60Var.ADIKda;
        h60Var.QVd7WzeM = fgVar;
        PoseTrack_vg vgVar = h60Var.ETXmI;
        if (vgVar != null) {
            b80Var.ezDzCv6("/unconfirmedClick", vgVar);
        }
        PoseTrack_vg vgVar2 = new PoseTrack_vg(h60Var, 4, fgVar);
        h60Var.ETXmI = vgVar2;
        b80Var.whjgU("/unconfirmedClick", vgVar2);
    }

    @Override // defpackage.UI_x50
    public final void UgSSdblux(sz szVar) {
        this.BeCsUfuE = szVar;
    }

    @Override // defpackage.UI_x50
    public final void VqSO4Lt(Bundle bundle) {
        if (bundle == null) {
            int i = s90.whjgU;
            s90.ezDzCv6("Touch event data Net_is null. No touch event Net_is reported.");
        } else {
            if (!wZgCypW("touch_reporting")) {
                int i2 = s90.whjgU;
                s90.ul9uLJUM("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
                return;
            }
            this.LyrUgTu.whjgU.f6rOkeW((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), bundle.getInt("duration_ms"));
            kYyJL6z();
        }
    }

    public final void YjE2wtb2() {
        try {
            sz szVar = this.BeCsUfuE;
            if (szVar != null) {
                szVar.WAs82OgJ(szVar.ZcicS(), 1);
            }
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    public final String efpUr(View view) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.MlWa5Jurj)).booleanValue()) {
            return null;
        }
        try {
            return this.LyrUgTu.whjgU.ADIKda(this.ADIKda, view, null);
        } catch (Exception unused) {
            int i = s90.whjgU;
            s90.ul9uLJUM("Exception getting data.");
            return null;
        }
    }

    @Override // defpackage.UI_x50
    public final JSONObject ezDzCv6(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.ADIKda;
        JSONObject JDp16 = EffectDef_sZJ9jWcP.JDp16(context, map, map2, view, scaleType);
        JSONObject wG8XtF = EffectDef_sZJ9jWcP.wG8XtF(context, view);
        JSONObject YjE2wtb2 = EffectDef_sZJ9jWcP.YjE2wtb2(view);
        JSONObject wDcZsq = EffectDef_sZJ9jWcP.wDcZsq(context, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", JDp16);
            jSONObject.put("ad_view_signal", wG8XtF);
            jSONObject.put("scroll_view_signal", YjE2wtb2);
            jSONObject.put("lock_screen_signal", wDcZsq);
            return jSONObject;
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
            return null;
        }
    }

    @Override // defpackage.UI_x50
    public final void f6rOkeW(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        this.lfEweIeJ = new Point();
        this.j8bBm6Bc = new Point();
        if (!this.wDcZsq) {
            this.kYyJL6z.zPZt4ZDH(view);
            this.wDcZsq = true;
        }
        view.setOnTouchListener(onTouchListener);
        view.setClickable(true);
        view.setOnClickListener(onClickListener);
        ox oxVar = this.O6GpiiET;
        oxVar.getClass();
        oxVar.qLct9R1Ik = new WeakReference(this);
        boolean nccOKIk2y = EffectDef_sZJ9jWcP.nccOKIk2y(this.rj2oTU.QVd7WzeM);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (view2 != null) {
                    if (nccOKIk2y) {
                        view2.setOnTouchListener(onTouchListener);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
        if (map2 != null) {
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                View view3 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view3 != null) {
                    if (nccOKIk2y) {
                        view3.setOnTouchListener(onTouchListener);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    @Override // defpackage.UI_x50
    public final void jFnKp() {
        b80 b80Var = this.ETXmI;
        synchronized (b80Var) {
            h71 h71Var = b80Var.LyrUgTu;
            if (h71Var == null) {
                return;
            }
            to toVar = new to(16);
            h71Var.l844Z(new Ads_z71(h71Var, 0, toVar), b80Var.l844Z);
            b80Var.LyrUgTu = null;
        }
    }

    public final void kYyJL6z() {
        y4 y4Var;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aVT8UTdKa)).booleanValue() || (y4Var = this.DeqBrqJkz) == null) {
            return;
        }
        y4Var.whjgU = true;
    }

    @Override // defpackage.UI_x50
    public final void l844Z() {
        this.rDKpR1 = true;
    }

    @Override // defpackage.UI_x50
    public final void lfEweIeJ(String str) {
        wG8XtF(null, null, null, null, null, str, null, null, false, false);
    }

    public final boolean nccOKIk2y(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean Ads_z, View view) {
        q00 q00Var;
        zm0 zm0Var = this.qLct9R1Ik;
        Context context = this.ADIKda;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.QVd7WzeM);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            qc qcVar = PoseTrack_tc.MlWa5Jurj;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", Ads_z);
            jSONObject6.put("screen", EffectDef_sZJ9jWcP.Nz1TwXGk(context));
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.DbGQX10CH)).booleanValue() && (q00Var = this.nxY6Wnl) != null) {
                AtomicLong atomicLong = q00Var.f6rOkeW;
                if (atomicLong.get() > 0) {
                    jSONObject6.put("placement_id", atomicLong.get());
                }
            }
            boolean booleanValue = ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.ESM3nLVWx)).booleanValue();
            b80 b80Var = this.ETXmI;
            if (booleanValue) {
                b80Var.whjgU("/clickRecorded", new b50(this, 1));
            } else {
                b80Var.whjgU("/logScionEvent", new b50(this, 0));
            }
            b80Var.whjgU("/nativeImpression", new PoseTrack_vg(this, view));
            b80Var.whjgU("/nativeImpressionFlowControl", new c50(this, this.u7AVZt5, zm0Var.qKXwb9, this.efpUr));
            EffectDef_L2rF0s4.jFnKp(b80Var.f6rOkeW("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression", kq.pCMOplmOO);
            if (!this.YjE2wtb2) {
                this.YjE2wtb2 = h32.YjE2wtb2.wZgCypW.ul9uLJUM(context, this.rj2oTU.ADIKda, zm0Var.YjE2wtb2.toString(), this.rGxYDgGQl.HFMOOd6dn);
            }
            return true;
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
            return false;
        }
    }

    @Override // defpackage.UI_x50
    public final void pCMOplmOO(View view, View view2, Map map, Map map2, boolean Ads_z, ImageView.ScaleType scaleType) {
        Context context = this.ADIKda;
        JSONObject JDp16 = EffectDef_sZJ9jWcP.JDp16(context, map, map2, view2, scaleType);
        JSONObject wG8XtF = EffectDef_sZJ9jWcP.wG8XtF(context, view2);
        JSONObject YjE2wtb2 = EffectDef_sZJ9jWcP.YjE2wtb2(view2);
        JSONObject wDcZsq = EffectDef_sZJ9jWcP.wDcZsq(context, view2);
        String LjzdkTaiR = LjzdkTaiR(view, map);
        wG8XtF(true == ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aRYAXi1y)).booleanValue() ? view2 : view, wG8XtF, JDp16, YjE2wtb2, wDcZsq, LjzdkTaiR, EffectDef_sZJ9jWcP.lfEweIeJ(LjzdkTaiR, context, this.j8bBm6Bc, this.lfEweIeJ), null, Ads_z, false);
    }

    @Override // defpackage.UI_x50
    public final void qLct9R1Ik(e20 e20Var) {
        Ads_ei0 ei0Var;
        Ads_ei0 ei0Var2;
        kp0 kp0Var = this.efpUr;
        zm0 zm0Var = this.qLct9R1Ik;
        rq0 rq0Var = this.u7AVZt5;
        try {
            if (this.JDp16) {
                return;
            }
            if (e20Var == null) {
                UI_u50 u50Var = this.yzolvGg;
                synchronized (u50Var) {
                    ei0Var = u50Var.HFMOOd6dn;
                }
                if (ei0Var != null) {
                    this.JDp16 = true;
                    synchronized (u50Var) {
                        ei0Var2 = u50Var.HFMOOd6dn;
                    }
                    rq0Var.whjgU(ei0Var2.AAWjF6fH, zm0Var.qKXwb9, kp0Var, null);
                    YjE2wtb2();
                    return;
                }
            }
            this.JDp16 = true;
            rq0Var.whjgU(e20Var.ezDzCv6(), zm0Var.qKXwb9, kp0Var, null);
            YjE2wtb2();
        } catch (RemoteException e) {
            int i = s90.whjgU;
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // defpackage.UI_x50
    public final void rGxYDgGQl(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.ADIKda;
        nccOKIk2y(EffectDef_sZJ9jWcP.wG8XtF(context, view), EffectDef_sZJ9jWcP.JDp16(context, map, map2, view, scaleType), EffectDef_sZJ9jWcP.YjE2wtb2(view), EffectDef_sZJ9jWcP.wDcZsq(context, view), efpUr(view), null, EffectDef_sZJ9jWcP.j8bBm6Bc(context, this.qLct9R1Ik), view);
    }

    @Override // defpackage.UI_x50
    public final void rj2oTU(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.ADIKda;
        JSONObject JDp16 = EffectDef_sZJ9jWcP.JDp16(context, map, map2, view, scaleType);
        JSONObject wG8XtF = EffectDef_sZJ9jWcP.wG8XtF(context, view);
        JSONObject YjE2wtb2 = EffectDef_sZJ9jWcP.YjE2wtb2(view);
        JSONObject wDcZsq = EffectDef_sZJ9jWcP.wDcZsq(context, view);
        boolean j8bBm6Bc = EffectDef_sZJ9jWcP.j8bBm6Bc(context, this.qLct9R1Ik);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.QVd7WzeM);
            jSONObject.put("asset_view_signal", JDp16);
            jSONObject.put("ad_view_signal", wG8XtF);
            jSONObject.put("scroll_view_signal", YjE2wtb2);
            jSONObject.put("lock_screen_signal", wDcZsq);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.MlWa5Jurj)).booleanValue()) {
                jSONObject.put("view_signals", efpUr(view));
            }
            jSONObject.put("policy_validator_enabled", j8bBm6Bc);
            jSONObject.put("screen", EffectDef_sZJ9jWcP.Nz1TwXGk(context));
            EffectDef_L2rF0s4.jFnKp(this.ETXmI.f6rOkeW("google.afma.nativeAds.handleNativeAdSignalsLogging", jSONObject), "Error during performing handleNativeAdSignalsLogging", kq.pCMOplmOO);
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    @Override // defpackage.UI_x50
    public final int u7AVZt5() {
        ye yeVar = this.rGxYDgGQl.AAWjF6fH;
        if (yeVar == null) {
            return 0;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue()) {
            return yeVar.VqSO4Lt;
        }
        return 0;
    }

    @Override // defpackage.UI_x50
    public final void ul9uLJUM(Bundle bundle) {
        if (bundle == null) {
            int i = s90.whjgU;
            s90.ezDzCv6("Click data Net_is null. No click Net_is reported.");
        } else if (wZgCypW("click_reporting")) {
            Bundle bundle2 = bundle.getBundle("click_signal");
            wG8XtF(null, null, null, null, null, bundle2 != null ? bundle2.getString("asset_id") : null, null, Ads_k3.HFMOOd6dn.f6rOkeW.ETXmI(bundle, null), false, false);
        } else {
            int i2 = s90.whjgU;
            s90.ul9uLJUM("The ad slot cannot handle external click events. You must be part Ads_of the allow list to be able to report your click events.");
        }
    }

    @Override // defpackage.UI_x50
    public final void v1apS(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        this.lfEweIeJ = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.LjzdkTaiR.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        this.IexGxNR = currentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.nccOKIk2y.f6rOkeW = motionEvent;
            this.Nz1TwXGk = currentTimeMillis;
            this.j8bBm6Bc = this.lfEweIeJ;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Point point = this.lfEweIeJ;
        obtain.setLocation(point.x, point.y);
        this.LyrUgTu.whjgU.whjgU(obtain);
        obtain.recycle();
        kYyJL6z();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:2|3|(1:5)(1:80)|6|(1:79)(1:10)|11|87|16|(2:91|(22:23|24|(1:28)|29|(1:33)|(1:35)|36|(1:38)|39|40|41|42|(1:44)|45|46|(1:50)|51|(1:55)|56|(3:58|(1:60)|(1:62))|63|64))|73|24|(2:26|28)|29|(2:31|33)|(0)|36|(0)|39|40|41|42|(0)|45|46|(2:48|50)|51|(2:53|55)|56|(0)|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010c, code lost:
    
        r14 = defpackage.s90.whjgU;
        defpackage.s90.l844Z();
        r14 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6 A[Catch: JSONException -> 0x01a7, TryCatch #2 {JSONException -> 0x01a7, blocks: (B:3:0x000a, B:6:0x004d, B:8:0x007b, B:11:0x0082, B:12:0x0087, B:15:0x008a, B:16:0x008b, B:18:0x0091, B:21:0x0094, B:24:0x009f, B:26:0x00a8, B:28:0x00b0, B:29:0x00b5, B:31:0x00c5, B:33:0x00cf, B:35:0x00d6, B:36:0x00db, B:39:0x00ea, B:46:0x0112, B:48:0x012c, B:50:0x0132, B:51:0x0137, B:53:0x0147, B:55:0x014d, B:56:0x0152, B:58:0x017e, B:60:0x0186, B:62:0x018e, B:63:0x0193, B:67:0x010c, B:72:0x009e, B:78:0x01a6, B:14:0x0088, B:42:0x00f0, B:44:0x00f6, B:45:0x00fb, B:20:0x0092), top: B:2:0x000a, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6 A[Catch: Exception -> 0x010c, TryCatch #1 {Exception -> 0x010c, blocks: (B:42:0x00f0, B:44:0x00f6, B:45:0x00fb), top: B:41:0x00f0, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017e A[Catch: JSONException -> 0x01a7, TryCatch #2 {JSONException -> 0x01a7, blocks: (B:3:0x000a, B:6:0x004d, B:8:0x007b, B:11:0x0082, B:12:0x0087, B:15:0x008a, B:16:0x008b, B:18:0x0091, B:21:0x0094, B:24:0x009f, B:26:0x00a8, B:28:0x00b0, B:29:0x00b5, B:31:0x00c5, B:33:0x00cf, B:35:0x00d6, B:36:0x00db, B:39:0x00ea, B:46:0x0112, B:48:0x012c, B:50:0x0132, B:51:0x0137, B:53:0x0147, B:55:0x014d, B:56:0x0152, B:58:0x017e, B:60:0x0186, B:62:0x018e, B:63:0x0193, B:67:0x010c, B:72:0x009e, B:78:0x01a6, B:14:0x0088, B:42:0x00f0, B:44:0x00f6, B:45:0x00fb, B:20:0x0092), top: B:2:0x000a, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void wG8XtF(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6, boolean Ads_z, boolean z2) {
        List list;
        boolean z3;
        qc qcVar;
        g5 g5Var;
        JSONObject optJSONObject;
        Ads_ei0 ei0Var;
        W5H5um5N w5H5um5N = this.LjzdkTaiR;
        UI_u50 u50Var = this.yzolvGg;
        JSONObject jSONObject7 = this.QVd7WzeM;
        try {
            kYyJL6z();
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("ad", jSONObject7);
            jSONObject8.put("asset_view_signal", jSONObject2);
            jSONObject8.put("ad_view_signal", jSONObject);
            jSONObject8.put("click_signal", jSONObject5);
            jSONObject8.put("scroll_view_signal", jSONObject3);
            jSONObject8.put("lock_screen_signal", jSONObject4);
            y50 y50Var = this.AAWjF6fH;
            jSONObject8.put("has_custom_click_handler", ((yf) y50Var.HFMOOd6dn.get(u50Var.HFMOOd6dn())) != null);
            jSONObject8.put("provided_signals", jSONObject6);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("asset_id", str);
            jSONObject9.put("template", u50Var.VqSO4Lt());
            jSONObject9.put("view_aware_api_used", Ads_z);
            ye yeVar = this.rGxYDgGQl.AAWjF6fH;
            jSONObject9.put("custom_mute_requested", yeVar != null && yeVar.wZgCypW);
            synchronized (u50Var) {
                list = u50Var.UgSSdblux;
            }
            if (!list.isEmpty()) {
                synchronized (u50Var) {
                    ei0Var = u50Var.HFMOOd6dn;
                }
                if (ei0Var != null) {
                    z3 = true;
                    jSONObject9.put("custom_mute_enabled", z3);
                    if (this.v1apS.QVd7WzeM != null && jSONObject7.optBoolean("custom_one_point_five_click_enabled", false)) {
                        jSONObject9.put("custom_one_point_five_click_eligible", true);
                    }
                    w5H5um5N.getClass();
                    jSONObject9.put("timestamp", System.currentTimeMillis());
                    if (this.rDKpR1 && this.QVd7WzeM.optBoolean("allow_custom_click_gesture", false)) {
                        jSONObject9.put("custom_click_gesture_eligible", true);
                    }
                    if (z2) {
                        jSONObject9.put("is_custom_click_gesture", true);
                    }
                    jSONObject9.put("has_custom_click_handler", ((yf) y50Var.HFMOOd6dn.get(u50Var.HFMOOd6dn())) != null);
                    optJSONObject = jSONObject7.optJSONObject("tracking_urls_and_actions");
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                    }
                    String str2 = this.LyrUgTu.whjgU.pCMOplmOO(this.ADIKda, optJSONObject.optString("click_string"), view);
                    jSONObject9.put("click_signals", str2);
                    jSONObject9.put("open_chrome_custom_tab", true);
                    qcVar = PoseTrack_tc.RULIFB5Z;
                    g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && EffectDef_t4.K9OlLG()) {
                        jSONObject9.put("try_fallback_for_deep_link", true);
                    }
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.TtszB3WS)).booleanValue() && EffectDef_t4.K9OlLG()) {
                        jSONObject9.put("in_app_link_handling_for_android_11_enabled", true);
                    }
                    jSONObject8.put("click", jSONObject9);
                    JSONObject jSONObject10 = new JSONObject();
                    long currentTimeMillis = System.currentTimeMillis();
                    jSONObject10.put("time_from_last_touch_down", currentTimeMillis - this.Nz1TwXGk);
                    jSONObject10.put("time_from_last_touch", currentTimeMillis - this.IexGxNR);
                    jSONObject8.put("touch_signal", jSONObject10);
                    if (this.qLct9R1Ik.whjgU()) {
                        JSONObject jSONObject11 = (JSONObject) jSONObject7.get("tracking_urls_and_actions");
                        String string = jSONObject11 != null ? jSONObject11.getString("gws_query_id") : null;
                        if (string != null) {
                            this.wG8XtF.kwUGX(string, u50Var);
                        }
                    }
                    EffectDef_L2rF0s4.jFnKp(this.ETXmI.f6rOkeW("google.afma.nativeAds.handleClick", jSONObject8), "Error during performing handleClick", kq.pCMOplmOO);
                }
            }
            z3 = false;
            jSONObject9.put("custom_mute_enabled", z3);
            if (this.v1apS.QVd7WzeM != null) {
                jSONObject9.put("custom_one_point_five_click_eligible", true);
            }
            w5H5um5N.getClass();
            jSONObject9.put("timestamp", System.currentTimeMillis());
            if (this.rDKpR1) {
                jSONObject9.put("custom_click_gesture_eligible", true);
            }
            if (z2) {
            }
            jSONObject9.put("has_custom_click_handler", ((yf) y50Var.HFMOOd6dn.get(u50Var.HFMOOd6dn())) != null);
            optJSONObject = jSONObject7.optJSONObject("tracking_urls_and_actions");
            if (optJSONObject == null) {
            }
            String str22 = this.LyrUgTu.whjgU.pCMOplmOO(this.ADIKda, optJSONObject.optString("click_string"), view);
            jSONObject9.put("click_signals", str22);
            jSONObject9.put("open_chrome_custom_tab", true);
            qcVar = PoseTrack_tc.RULIFB5Z;
            g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                jSONObject9.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.TtszB3WS)).booleanValue()) {
                jSONObject9.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject8.put("click", jSONObject9);
            JSONObject jSONObject102 = new JSONObject();
            long currentTimeMillis2 = System.currentTimeMillis();
            jSONObject102.put("time_from_last_touch_down", currentTimeMillis2 - this.Nz1TwXGk);
            jSONObject102.put("time_from_last_touch", currentTimeMillis2 - this.IexGxNR);
            jSONObject8.put("touch_signal", jSONObject102);
            if (this.qLct9R1Ik.whjgU()) {
            }
            EffectDef_L2rF0s4.jFnKp(this.ETXmI.f6rOkeW("google.afma.nativeAds.handleClick", jSONObject8), "Error during performing handleClick", kq.pCMOplmOO);
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    public final boolean wZgCypW(String str) {
        JSONObject optJSONObject = this.QVd7WzeM.optJSONObject("allow_pub_event_reporting");
        return optJSONObject != null && optJSONObject.optBoolean(str, false);
    }

    @Override // defpackage.UI_x50
    public final void whjgU(View view) {
        if (!this.QVd7WzeM.optBoolean("custom_one_point_five_click_enabled", false)) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        } else {
            if (view == null) {
                return;
            }
            UI_h60 h60Var = this.v1apS;
            view.setOnClickListener(h60Var);
            view.setClickable(true);
            h60Var.wZgCypW = new WeakReference(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    @Override // defpackage.UI_x50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void yzolvGg(View view, View view2, Map map, Map map2, boolean Ads_z, ImageView.ScaleType scaleType, int i) {
        boolean z2;
        boolean z3;
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.QVd7WzeM;
        if (jSONObject2.optBoolean("allow_sdk_custom_click_gesture", false)) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.B5Ls0)).booleanValue()) {
                z2 = true;
                if (!z2) {
                    if (!this.rDKpR1) {
                        int i2 = s90.whjgU;
                        s90.ezDzCv6("Custom click reporting failed. enableCustomClickGesture Net_is not set.");
                        return;
                    } else if (!jSONObject2.optBoolean("allow_custom_click_gesture", false)) {
                        int i3 = s90.whjgU;
                        s90.ezDzCv6("Custom click reporting failed. Ad unit id not in the allow list.");
                        return;
                    }
                }
                Context context = this.ADIKda;
                JSONObject JDp16 = EffectDef_sZJ9jWcP.JDp16(context, map, map2, view2, scaleType);
                JSONObject wG8XtF = EffectDef_sZJ9jWcP.wG8XtF(context, view2);
                JSONObject YjE2wtb2 = EffectDef_sZJ9jWcP.YjE2wtb2(view2);
                z3 = z2;
                JSONObject wDcZsq = EffectDef_sZJ9jWcP.wDcZsq(context, view2);
                String LjzdkTaiR = LjzdkTaiR(view, map);
                JSONObject lfEweIeJ = EffectDef_sZJ9jWcP.lfEweIeJ(LjzdkTaiR, context, this.j8bBm6Bc, this.lfEweIeJ);
                if (z3) {
                    try {
                        Point point = this.j8bBm6Bc;
                        Point point2 = this.lfEweIeJ;
                        try {
                            jSONObject = new JSONObject();
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                JSONObject jSONObject4 = new JSONObject();
                                if (point != null) {
                                    jSONObject3.put("x", point.x);
                                    jSONObject3.put("y", point.y);
                                }
                                if (point2 != null) {
                                    jSONObject4.put("x", point2.x);
                                    jSONObject4.put("y", point2.y);
                                }
                                jSONObject.put("start_point", jSONObject3);
                                jSONObject.put("end_point", jSONObject4);
                                jSONObject.put("duration_ms", i);
                            } catch (Exception unused) {
                                int i4 = s90.whjgU;
                                s90.l844Z();
                                jSONObject2.put("custom_click_gesture_signal", jSONObject);
                                wG8XtF(view2, wG8XtF, JDp16, YjE2wtb2, wDcZsq, LjzdkTaiR, lfEweIeJ, null, Ads_z, true);
                            }
                        } catch (Exception unused2) {
                            jSONObject = null;
                        }
                        jSONObject2.put("custom_click_gesture_signal", jSONObject);
                    } catch (JSONException e) {
                        int i5 = s90.whjgU;
                        s90.l844Z();
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("FirstPartyNativeAdCore.performCustomClickGesture", e);
                    }
                }
                wG8XtF(view2, wG8XtF, JDp16, YjE2wtb2, wDcZsq, LjzdkTaiR, lfEweIeJ, null, Ads_z, true);
            }
        }
        z2 = false;
        if (!z2) {
        }
        Context context2 = this.ADIKda;
        JSONObject JDp162 = EffectDef_sZJ9jWcP.JDp16(context2, map, map2, view2, scaleType);
        JSONObject wG8XtF2 = EffectDef_sZJ9jWcP.wG8XtF(context2, view2);
        JSONObject YjE2wtb22 = EffectDef_sZJ9jWcP.YjE2wtb2(view2);
        z3 = z2;
        JSONObject wDcZsq2 = EffectDef_sZJ9jWcP.wDcZsq(context2, view2);
        String LjzdkTaiR2 = LjzdkTaiR(view, map);
        JSONObject lfEweIeJ2 = EffectDef_sZJ9jWcP.lfEweIeJ(LjzdkTaiR2, context2, this.j8bBm6Bc, this.lfEweIeJ);
        if (z3) {
        }
        wG8XtF(view2, wG8XtF2, JDp162, YjE2wtb22, wDcZsq2, LjzdkTaiR2, lfEweIeJ2, null, Ads_z, true);
    }
}
