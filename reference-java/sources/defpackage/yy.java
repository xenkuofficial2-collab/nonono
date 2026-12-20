package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes2.dex */
public abstract class yy {
    public static final Handler f6rOkeW = new Handler(Looper.getMainLooper());
    public static final oTeQW whjgU = new oTeQW();

    public static void f6rOkeW() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux("Method must be call on main thread.");
    }
}
