package defpackage;

import android.os.Looper;

/* loaded from: classes2.dex */
public abstract class gjPy5 {
    public static final long f6rOkeW;

    static {
        long j;
        try {
            j = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            j = -1;
        }
        f6rOkeW = j;
    }
}
