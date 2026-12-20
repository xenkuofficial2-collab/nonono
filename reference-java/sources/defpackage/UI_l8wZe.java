package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class UI_l8wZe {
    public final Object UgSSdblux;
    public boolean ezDzCv6;
    public boolean f6rOkeW;
    public Object l844Z;
    public final Object ul9uLJUM;
    public boolean whjgU;

    public UI_l8wZe(GYt7G gYt7G, Object obj, boolean Ads_z, MQJI7Wx mQJI7Wx, boolean z2) {
        this.ul9uLJUM = gYt7G;
        this.f6rOkeW = Ads_z;
        this.l844Z = mQJI7Wx;
        this.whjgU = z2;
        this.UgSSdblux = obj;
        this.ezDzCv6 = true;
    }

    public Object f6rOkeW() {
        if (this.f6rOkeW) {
            return null;
        }
        Object obj = this.UgSSdblux;
        if (obj != null) {
            return obj;
        }
        PoseTrack_ozfQRXd.ul9uLJUM("Unexpected form Ads_of a provided value");
        Analytics_xd5R7wH.AAWjF6fH();
        return null;
    }

    public void whjgU() {
        ViewTreeObserver viewTreeObserver;
        View decorView;
        Graphics_st stVar = (Graphics_st) this.UgSSdblux;
        if (this.f6rOkeW) {
            return;
        }
        Activity activity = (Activity) this.l844Z;
        ViewTreeObserver viewTreeObserver2 = null;
        if (activity != null) {
            Window window = activity.getWindow();
            ViewTreeObserver viewTreeObserver3 = (window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getViewTreeObserver();
            if (viewTreeObserver3 != null) {
                viewTreeObserver3.addOnGlobalLayoutListener(stVar);
            }
        }
        Graphics_st stVar2 = (Graphics_st) this.ul9uLJUM;
        UI_ap apVar = h32.YjE2wtb2.wG8XtF;
        UI_sq sqVar = new UI_sq(stVar2, stVar);
        View view = (View) ((WeakReference) sqVar.ADIKda).get();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            sqVar.zPZt4ZDH(viewTreeObserver2);
        }
        this.f6rOkeW = true;
    }

    public UI_l8wZe(Activity activity, Graphics_st stVar, Graphics_st stVar2) {
        this.l844Z = activity;
        this.ul9uLJUM = stVar;
        this.UgSSdblux = stVar2;
    }
}
