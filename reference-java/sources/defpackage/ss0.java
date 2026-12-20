package defpackage;

import android.content.Context;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ss0 extends os0 {
    public final Map HFMOOd6dn;
    public Long UgSSdblux;
    public WebView l844Z;

    public ss0(String str, Map map) {
        super(str);
        this.UgSSdblux = null;
        this.HFMOOd6dn = map;
    }

    public final void HFMOOd6dn(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String obj = renderProcessGoneDetail.toString();
        String valueOf = String.valueOf(webView);
        new StringBuilder(String.valueOf(obj).length() + 37 + valueOf.length());
        if (ezDzCv6() == webView) {
            this.whjgU = new LFZQT(null);
        }
        if (webView != null) {
            webView.destroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1  */
    @Override // defpackage.os0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW() {
        qs0 qs0Var;
        Iterator it;
        js0 js0Var = js0.AAWjF6fH;
        Context context = js0Var.ADIKda;
        WebView webView = new WebView(context);
        this.l844Z = webView;
        int i = 1;
        webView.getSettings().setJavaScriptEnabled(true);
        byte Ads_b = 0;
        this.l844Z.getSettings().setAllowContentAccess(false);
        this.l844Z.getSettings().setAllowFileAccess(false);
        WebView webView2 = this.l844Z;
        if (PoseTrack_m6rBuRHqC.rj2oTU("WEB_MESSAGE_LISTENER")) {
            if (((ArrayList) xr0.f6rOkeW(js0Var.ADIKda).whjgU()).size() > 0) {
                new v01(webView2, new MLInfer_cn(23, Ads_b)).yzolvGg();
                qs0Var = new qs0(this, i);
                this.l844Z.setWebViewClient(qs0Var);
                this.whjgU = new LFZQT(this.l844Z);
                Graphics_yhKfRoIU.eqTAAq9U7(this.l844Z, null);
                Map map = this.HFMOOd6dn;
                it = map.keySet().iterator();
                if (!it.hasNext()) {
                    this.UgSSdblux = Long.valueOf(System.nanoTime());
                    return;
                } else {
                    map.get((String) it.next()).getClass();
                    Analytics_hLre3N.K9OlLG();
                    return;
                }
            }
        }
        if (((ArrayList) xr0.f6rOkeW(context).whjgU()).size() > 0) {
            qs0Var = new qs0(this, Ads_b);
            this.l844Z.setWebViewClient(qs0Var);
            this.whjgU = new LFZQT(this.l844Z);
            Graphics_yhKfRoIU.eqTAAq9U7(this.l844Z, null);
            Map map2 = this.HFMOOd6dn;
            it = map2.keySet().iterator();
            if (!it.hasNext()) {
            }
        }
        qs0Var = new qs0(this, i);
        this.l844Z.setWebViewClient(qs0Var);
        this.whjgU = new LFZQT(this.l844Z);
        Graphics_yhKfRoIU.eqTAAq9U7(this.l844Z, null);
        Map map22 = this.HFMOOd6dn;
        it = map22.keySet().iterator();
        if (!it.hasNext()) {
        }
    }

    @Override // defpackage.os0
    public final void ul9uLJUM(MLInfer_pr0 pr0Var, Ads_VXsn68o vXsn68o) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap((HashMap) vXsn68o.yzolvGg);
        Iterator it = unmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            l844Z(pr0Var, vXsn68o, jSONObject);
        } else {
            unmodifiableMap.get((String) it.next()).getClass();
            Analytics_hLre3N.K9OlLG();
        }
    }

    @Override // defpackage.os0
    public final void whjgU() {
        super.whjgU();
        new Handler().postDelayed(new Net_rs0(this), Math.max(4000 - (this.UgSSdblux == null ? 4000L : (System.nanoTime() - this.UgSSdblux.longValue()) / 1000000), 2000L));
        this.l844Z = null;
    }
}
