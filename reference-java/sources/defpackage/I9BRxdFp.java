package defpackage;

import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public abstract class I9BRxdFp {
    public static final GLRender_lv1 f6rOkeW;

    static {
        GLRender_lv1 lv1Var = null;
        try {
            Object invoke = Class.forName("sun.misc.SharedSecrets").getMethod("getJavaLangAccess", null).invoke(null, null);
            Method method = Class.forName("sun.misc.JavaLangAccess").getMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
            Method method2 = Class.forName("sun.misc.JavaLangAccess").getMethod("getStackTraceDepth", Throwable.class);
            ((Integer) method2.invoke(invoke, new Throwable())).getClass();
            lv1Var = new GLRender_lv1(11, invoke, method, method2);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
        }
        f6rOkeW = lv1Var;
    }

    public static StackTraceElement f6rOkeW(Class cls, Throwable th, int i) {
        StackTraceElement O6GpiiET;
        if (i < 0) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "skip count cannot be negative: "));
            return null;
        }
        GLRender_lv1 lv1Var = f6rOkeW;
        StackTraceElement[] stackTrace = lv1Var != null ? null : th.getStackTrace();
        boolean Ads_z = false;
        while (true) {
            if (lv1Var != null) {
                try {
                    O6GpiiET = lv1Var.O6GpiiET(i, th);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                O6GpiiET = stackTrace[i];
            }
            if (cls.getName().equals(O6GpiiET.getClassName())) {
                Ads_z = true;
            } else if (Ads_z) {
                return O6GpiiET;
            }
            i++;
        }
    }
}
