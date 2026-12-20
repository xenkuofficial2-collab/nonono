package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes2.dex */
public final class FdMfeRGkf implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ UI_FuAjQFs3g AAWjF6fH;
    public final /* synthetic */ Activity ADIKda;

    public FdMfeRGkf(UI_FuAjQFs3g fuAjQFs3g, Activity activity) {
        this.ADIKda = activity;
        this.AAWjF6fH = fuAjQFs3g;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (activity == this.ADIKda) {
            this.AAWjF6fH.ul9uLJUM();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (activity == this.ADIKda) {
            this.AAWjF6fH.ul9uLJUM();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
