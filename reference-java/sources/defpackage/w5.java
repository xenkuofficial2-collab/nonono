package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class w5 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ p7 AAWjF6fH;
    public final Activity ADIKda;

    public w5(p7 p7Var, Activity activity) {
        Objects.requireNonNull(p7Var);
        this.AAWjF6fH = p7Var;
        this.ADIKda = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        p7 p7Var = this.AAWjF6fH;
        Dialog dialog = p7Var.HFMOOd6dn;
        AtomicReference atomicReference = p7Var.ETXmI;
        if (dialog == null || !p7Var.yzolvGg) {
            return;
        }
        dialog.setOwnerActivity(activity);
        gl glVar = p7Var.whjgU;
        if (glVar != null) {
            glVar.f6rOkeW = activity;
        }
        w5 w5Var = (w5) atomicReference.getAndSet(null);
        if (w5Var != null) {
            w5Var.AAWjF6fH.f6rOkeW.unregisterActivityLifecycleCallbacks(w5Var);
            w5 w5Var2 = new w5(p7Var, activity);
            p7Var.f6rOkeW.registerActivityLifecycleCallbacks(w5Var2);
            atomicReference.set(w5Var2);
        }
        Dialog dialog2 = p7Var.HFMOOd6dn;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Dialog dialog;
        if (activity != this.ADIKda) {
            return;
        }
        boolean isChangingConfigurations = activity.isChangingConfigurations();
        p7 p7Var = this.AAWjF6fH;
        if (isChangingConfigurations && p7Var.yzolvGg && (dialog = p7Var.HFMOOd6dn) != null) {
            dialog.dismiss();
            return;
        }
        ft0 ft0Var = new ft0(3, "Activity Net_is destroyed.");
        Dialog dialog2 = p7Var.HFMOOd6dn;
        if (dialog2 != null) {
            dialog2.dismiss();
            p7Var.HFMOOd6dn = null;
        }
        p7Var.whjgU.f6rOkeW = null;
        w5 w5Var = (w5) p7Var.ETXmI.getAndSet(null);
        if (w5Var != null) {
            w5Var.AAWjF6fH.f6rOkeW.unregisterActivityLifecycleCallbacks(w5Var);
        }
        dnhQuq5 dnhquq5 = (dnhQuq5) p7Var.QVd7WzeM.getAndSet(null);
        if (dnhquq5 == null) {
            return;
        }
        p7Var.ul9uLJUM(ft0Var);
        ft0Var.f6rOkeW();
        dnhquq5.f6rOkeW();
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
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
