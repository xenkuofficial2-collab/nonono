package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class O95jV2r {
    public static final Graphics_yhKfRoIU UgSSdblux;
    public static final int ezDzCv6;
    public static final String f6rOkeW;
    public static final long l844Z;
    public static final int ul9uLJUM;
    public static final long whjgU;

    static {
        String str;
        int i = Xjz9ZC.f6rOkeW;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f6rOkeW = str;
        whjgU = EffectDef_FnJjO.VqSO4Lt(100000L, "kotlinx.coroutines.scheduler.resolution.ns", 1L, Long.MAX_VALUE);
        int i2 = Xjz9ZC.f6rOkeW;
        if (i2 < 2) {
            i2 = 2;
        }
        ezDzCv6 = EffectDef_FnJjO.qLct9R1Ik(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        ul9uLJUM = EffectDef_FnJjO.qLct9R1Ik(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        l844Z = TimeUnit.SECONDS.toNanos(EffectDef_FnJjO.VqSO4Lt(60L, "kotlinx.coroutines.scheduler.keep.alive.sec", 1L, Long.MAX_VALUE));
        UgSSdblux = Graphics_yhKfRoIU.qLct9R1Ik;
    }
}
