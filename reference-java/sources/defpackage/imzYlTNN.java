package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.UI_KqPft3b6;

/* loaded from: classes.dex */
public abstract class imzYlTNN {
    /* JADX WARN: Multi-variable type inference failed */
    public static void f6rOkeW(Activity activity, uWFZd8 uwfzd8) {
        jS1gP9Y HFMOOd6dn;
        uwfzd8.getClass();
        if (!(activity instanceof fQrfCTWK) || (HFMOOd6dn = ((fQrfCTWK) activity).HFMOOd6dn()) == null) {
            return;
        }
        HFMOOd6dn.ul9uLJUM(uwfzd8);
    }

    public static void whjgU(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            UI_KqPft3b6.MediaCodec_X5PRUel.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new UI_KqPft3b6.MediaCodec_X5PRUel());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new UI_KqPft3b6(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
