package defpackage;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class h9 implements ValueCallback {
    public final /* synthetic */ WebView ezDzCv6;
    public final /* synthetic */ WorkMgr_Kbtp3P f6rOkeW;
    public final /* synthetic */ boolean ul9uLJUM;
    public final /* synthetic */ e9 whjgU;

    public /* synthetic */ h9(WorkMgr_Kbtp3P kbtp3P, e9 e9Var, WebView webView, boolean Ads_z) {
        this.f6rOkeW = kbtp3P;
        this.whjgU = e9Var;
        this.ezDzCv6 = webView;
        this.ul9uLJUM = Ads_z;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        UI_i9 i9Var = (UI_i9) this.f6rOkeW.ETXmI;
        e9 e9Var = this.whjgU;
        WebView webView = this.ezDzCv6;
        String str = (String) obj;
        boolean Ads_z = this.ul9uLJUM;
        i9Var.getClass();
        synchronized (e9Var.HFMOOd6dn) {
            e9Var.yzolvGg--;
        }
        try {
            boolean z2 = true;
            if (!TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("text");
                if (i9Var.v1apS || TextUtils.isEmpty(webView.getTitle())) {
                    e9Var.f6rOkeW(optString, Ads_z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String title = webView.getTitle();
                    StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 1 + String.valueOf(optString).length());
                    sb.append(title);
                    sb.append("\n");
                    sb.append(optString);
                    e9Var.f6rOkeW(sb.toString(), Ads_z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            synchronized (e9Var.HFMOOd6dn) {
                if (e9Var.yzolvGg != 0) {
                    z2 = false;
                }
            }
            if (z2) {
                i9Var.ETXmI.HyZdy(e9Var);
            }
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.ezDzCv6("Json string may be malformed.");
        } catch (Throwable th) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(3);
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ContentFetchTask.processWebViewContent", th);
        }
    }
}
