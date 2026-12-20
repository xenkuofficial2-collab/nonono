package defpackage;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public abstract class h8 {
    public static final EffectDef_b7 f6rOkeW;

    static {
        EffectDef_b7 b7Var;
        try {
            SystemClock.elapsedRealtimeNanos();
            b7Var = new EffectDef_b7(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            b7Var = new EffectDef_b7(1);
        }
        f6rOkeW = b7Var;
    }
}
