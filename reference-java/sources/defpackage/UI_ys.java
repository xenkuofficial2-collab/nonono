package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class UI_ys extends WebChromeClient {
    public final UI_lt f6rOkeW;

    public UI_ys(UI_lt ltVar) {
        this.f6rOkeW = ltVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Context whjgU(WebView webView) {
        if (!(webView instanceof UI_zs)) {
            return webView.getContext();
        }
        UI_zs zsVar = (UI_zs) webView;
        Activity pCMOplmOO = zsVar.pCMOplmOO();
        return pCMOplmOO != null ? pCMOplmOO : zsVar.getContext();
    }

    public final boolean f6rOkeW(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean Ads_z) {
        Graphics_xt xtVar;
        y4 y4Var;
        try {
            UI_lt ltVar = this.f6rOkeW;
            if (ltVar != null && (xtVar = ltVar.ADIKda.v1apS) != null && (y4Var = xtVar.JDp16) != null && y4Var != null && !y4Var.f6rOkeW()) {
                StringBuilder sb = new StringBuilder(str.length() + 9 + String.valueOf(str3).length() + 2);
                sb.append("window.");
                sb.append(str);
                sb.append("('");
                sb.append(str3);
                sb.append("')");
                y4Var.whjgU(sb.toString());
                return false;
            }
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            AlertDialog.Builder QVd7WzeM = UI_d22.QVd7WzeM(context);
            QVd7WzeM.setTitle(str2);
            if (!Ads_z) {
                QVd7WzeM.setMessage(str3).setPositiveButton(R.string.Ads_ok, new ws(jsResult, 1)).setNegativeButton(R.string.cancel, new ws(jsResult, 0)).setOnCancelListener(new Oj5adOSk(2, jsResult)).create().show();
                return true;
            }
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            TextView textView = new TextView(context);
            textView.setText(str3);
            EditText editText = new EditText(context);
            editText.setText(str4);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            QVd7WzeM.setView(linearLayout).setPositiveButton(R.string.Ads_ok, new UI_Do1fNAo9(jsPromptResult, 1, editText)).setNegativeButton(R.string.cancel, new s5v6GhhX(4, jsPromptResult)).setOnCancelListener(new Oj5adOSk(3, jsPromptResult)).create().show();
            return true;
        } catch (WindowManager.BadTokenException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof UI_zs)) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        UI_qPOQV9uC nRQYckxJL = ((UI_zs) webView).nRQYckxJL();
        if (nRQYckxJL != null) {
            nRQYckxJL.wZgCypW();
        } else {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Tried to close an AdWebView not associated with an overlay.");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String message = consoleMessage.message();
        String sourceId = consoleMessage.sourceId();
        int lineNumber = consoleMessage.lineNumber();
        int length = String.valueOf(message).length();
        StringBuilder sb = new StringBuilder(v9PYFr2V.ul9uLJUM(length + 6 + String.valueOf(sourceId).length(), 1, String.valueOf(lineNumber).length(), 1));
        x81uH1X.O6GpiiET(sb, "JS: ", message, " (", sourceId);
        String LyrUgTu = x81uH1X.LyrUgTu(sb, ":", lineNumber, ")");
        if (LyrUgTu.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i = xs.f6rOkeW[consoleMessage.messageLevel().ordinal()];
        if (i == 1) {
            int i2 = s90.whjgU;
            s90.ul9uLJUM(LyrUgTu);
        } else if (i == 2) {
            int i3 = s90.whjgU;
            s90.HFMOOd6dn(LyrUgTu);
        } else if (i == 3 || i == 4) {
            int i4 = s90.whjgU;
            s90.UgSSdblux(LyrUgTu);
        } else if (i != 5) {
            int i5 = s90.whjgU;
            s90.UgSSdblux(LyrUgTu);
        } else {
            int i6 = s90.whjgU;
            s90.ezDzCv6(LyrUgTu);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean Ads_z, boolean z2, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        Graphics_xt xtVar = this.f6rOkeW.ADIKda.v1apS;
        if (xtVar != null) {
            webView2.setWebViewClient(xtVar);
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        long j4 = 5242880 - j3;
        if (j4 <= 0) {
            quotaUpdater.updateQuota(j);
            return;
        }
        if (j == 0) {
            if (j2 > j4 || j2 > 1048576) {
                j2 = 0;
            }
        } else if (j2 == 0) {
            j2 = Math.min(Math.min(131072L, j4) + j, 1048576L);
        } else {
            if (j2 <= Math.min(1048576 - j, j4)) {
                j += j2;
            }
            j2 = j;
        }
        quotaUpdater.updateQuota(j2);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str, false, true);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jQ5FNQp)).booleanValue()) {
                int i = s90.whjgU;
                s90.ezDzCv6("AdWebChromeClient.onGeolocationPermissionsShowPrompt()");
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        UI_qPOQV9uC nRQYckxJL = this.f6rOkeW.ADIKda.nRQYckxJL();
        if (nRQYckxJL != null) {
            nRQYckxJL.wG8XtF();
        } else {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Could not get ad overlay when hiding custom view.");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return f6rOkeW(whjgU(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return f6rOkeW(whjgU(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return f6rOkeW(whjgU(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return f6rOkeW(whjgU(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        UI_qPOQV9uC nRQYckxJL = this.f6rOkeW.ADIKda.nRQYckxJL();
        if (nRQYckxJL == null) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
            return;
        }
        Activity activity = nRQYckxJL.AAWjF6fH;
        FrameLayout frameLayout = new FrameLayout(activity);
        nRQYckxJL.K9OlLG = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        nRQYckxJL.K9OlLG.addView(view, -1, -1);
        activity.setContentView(nRQYckxJL.K9OlLG);
        nRQYckxJL.efpUr = true;
        nRQYckxJL.VqSO4Lt = customViewCallback;
        nRQYckxJL.wZgCypW = true;
        nRQYckxJL.nxY6Wnl(i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
