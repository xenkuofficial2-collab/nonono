package defpackage;

import android.app.ActivityManager;
import android.os.Build;

/* loaded from: classes2.dex */
public abstract class nh0 {
    public static final boolean f6rOkeW;

    static {
        ClassLoader classLoader;
        char[] cArr = xi0.ul9uLJUM;
        boolean Ads_z = true;
        if (!EffectDef_p54LN8d.y5Wb1RRUB(Build.FINGERPRINT, "robolectric") && (((classLoader = xi0.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            Ads_z = false;
        }
        f6rOkeW = Ads_z;
    }
}
