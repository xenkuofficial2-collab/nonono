package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class UI_w40 implements h10, s30 {
    public final Context AAWjF6fH;
    public final kp ADIKda;
    public final View ETXmI;
    public final ka LyrUgTu;
    public final Analytics_lp QVd7WzeM;
    public final zm0 wZgCypW;
    public String yzolvGg;

    public UI_w40(kp kpVar, Context context, Analytics_lp lpVar, WebView webView, ka kaVar, zm0 zm0Var) {
        this.ADIKda = kpVar;
        this.AAWjF6fH = context;
        this.QVd7WzeM = lpVar;
        this.ETXmI = webView;
        this.LyrUgTu = kaVar;
        this.wZgCypW = zm0Var;
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
        if (this.wZgCypW.ofb4fG) {
            this.ADIKda.whjgU(false);
        }
    }

    @Override // defpackage.s30
    public final void HFMOOd6dn() {
        ka kaVar = ka.APP_OPEN;
        ka kaVar2 = this.LyrUgTu;
        if (kaVar2 != kaVar && this.wZgCypW.ofb4fG) {
            Analytics_lp lpVar = this.QVd7WzeM;
            Context context = this.AAWjF6fH;
            String str = "";
            if (lpVar.f6rOkeW(context)) {
                AtomicReference atomicReference = lpVar.HFMOOd6dn;
                if (lpVar.yzolvGg(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                    try {
                        String str2 = (String) lpVar.ADIKda(context, "getCurrentScreenName").invoke(atomicReference.get(), null);
                        if (str2 == null) {
                            str2 = (String) lpVar.ADIKda(context, "getCurrentScreenClass").invoke(atomicReference.get(), null);
                        }
                        if (str2 != null) {
                            str = str2;
                        }
                    } catch (Exception unused) {
                        lpVar.ETXmI("getCurrentScreenName", false);
                    }
                }
            }
            this.yzolvGg = str;
            this.yzolvGg = str.concat(kaVar2 == ka.REWARD_BASED_VIDEO_AD ? "/Rewarded" : "/Interstitial");
        }
    }

    @Override // defpackage.h10
    public final void efpUr() {
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
    }

    @Override // defpackage.s30
    public final void l844Z() {
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
        Analytics_lp lpVar = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        if (lpVar.f6rOkeW(context) && this.wZgCypW.ofb4fG) {
            try {
                lpVar.l844Z(context, lpVar.ul9uLJUM(context), this.ADIKda.QVd7WzeM, vnVar.ADIKda, vnVar.AAWjF6fH);
            } catch (RemoteException unused) {
                int i = s90.whjgU;
                s90.AAWjF6fH(5);
            }
        }
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
        if (this.wZgCypW.ofb4fG) {
            View view = this.ETXmI;
            if (view != null && this.yzolvGg != null) {
                Context context = view.getContext();
                String str = this.yzolvGg;
                Analytics_lp lpVar = this.QVd7WzeM;
                AtomicReference atomicReference = lpVar.pCMOplmOO;
                if (lpVar.f6rOkeW(context) && (context instanceof Activity) && lpVar.yzolvGg(context, "com.google.firebase.analytics.FirebaseAnalytics", atomicReference, false)) {
                    ConcurrentHashMap concurrentHashMap = lpVar.ADIKda;
                    Method method = (Method) concurrentHashMap.get("setCurrentScreen");
                    if (method == null) {
                        try {
                            method = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                            concurrentHashMap.put("setCurrentScreen", method);
                        } catch (Exception unused) {
                            lpVar.ETXmI("setCurrentScreen", false);
                            method = null;
                        }
                    }
                    try {
                        method.invoke(atomicReference.get(), (Activity) context, str, context.getPackageName());
                    } catch (Exception unused2) {
                        lpVar.ETXmI("setCurrentScreen", false);
                    }
                }
            }
            this.ADIKda.whjgU(true);
        }
    }

    @Override // defpackage.h10
    public final void whjgU() {
    }
}
