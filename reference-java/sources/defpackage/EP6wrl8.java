package defpackage;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class EP6wrl8 {
    public static final Method f6rOkeW;
    public static final Method whjgU;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        methods.getClass();
        int length = methods.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            method = null;
            if (i2 >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i2];
            if (EffectDef_kpF3wsvz.efpUr(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                if (EffectDef_kpF3wsvz.efpUr(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    break;
                }
            }
            i2++;
        }
        f6rOkeW = method2;
        int length2 = methods.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            Method method3 = methods[i];
            if (EffectDef_kpF3wsvz.efpUr(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
            i++;
        }
        whjgU = method;
    }
}
