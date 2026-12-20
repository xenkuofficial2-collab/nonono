package defpackage;

import android.os.Looper;

/* loaded from: classes2.dex */
public final class oi implements ji, xi {
    public UI_zs ADIKda;

    public static final void wZgCypW(Runnable runnable) {
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            s90.f6rOkeW("runOnUiThread > the UI thread Net_is the main thread, the runnable will be run now");
            runnable.run();
        } else {
            s90.f6rOkeW("runOnUiThread > the UI thread Net_is not the main thread, the runnable will be added to the message queue");
            if (UI_d22.ETXmI.post(runnable)) {
                return;
            }
            s90.HFMOOd6dn("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    @Override // defpackage.xi
    public final void UgSSdblux(String str, yg ygVar) {
        UI_zs zsVar = this.ADIKda;
        if (zsVar != null) {
            zsVar.f14kZkD(str, new ki(this, ygVar));
        }
    }

    @Override // defpackage.xi
    public final void l844Z(String str, yg ygVar) {
        UI_zs zsVar = this.ADIKda;
        if (zsVar != null) {
            zsVar.ChGta(str, new GLRender_qv0(ygVar));
        }
    }

    @Override // defpackage.ji, defpackage.pi
    public final void rj2oTU(String str) {
        s90.f6rOkeW("invokeJavascript on adWebView from js");
        wZgCypW(new li(this, str, 2));
    }
}
