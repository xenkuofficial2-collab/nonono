package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;

/* loaded from: classes2.dex */
public class gs0 implements Application.ActivityLifecycleCallbacks {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public fs0 QVd7WzeM;

    public void ezDzCv6(boolean Ads_z) {
    }

    public final boolean f6rOkeW() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        return runningAppProcessInfo.importance == 100 || whjgU();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ul9uLJUM(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ul9uLJUM(f6rOkeW());
    }

    public final void ul9uLJUM(boolean Ads_z) {
        if (this.AAWjF6fH != Ads_z) {
            this.AAWjF6fH = Ads_z;
            if (this.ADIKda) {
                ezDzCv6(Ads_z);
                fs0 fs0Var = this.QVd7WzeM;
                if (fs0Var != null) {
                    fs0Var.whjgU(Ads_z);
                }
            }
        }
    }

    public boolean whjgU() {
        return false;
    }
}
