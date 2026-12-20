package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Y9mSTD {
    public static final Y9mSTD ezDzCv6 = new Y9mSTD();
    public final HashMap f6rOkeW = new HashMap();
    public final HashMap whjgU = new HashMap();

    public static void whjgU(HashMap hashMap, G7et9MSB g7et9MSB, uWFZd8 uwfzd8, Class cls) {
        uWFZd8 uwfzd82 = (uWFZd8) hashMap.get(g7et9MSB);
        if (uwfzd82 == null || uwfzd8 == uwfzd82) {
            if (uwfzd82 == null) {
                hashMap.put(g7et9MSB, uwfzd8);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + g7et9MSB.whjgU.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + uwfzd82 + ", new value " + uwfzd8);
    }

    public final sEduaKnb f6rOkeW(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f6rOkeW;
        if (superclass != null) {
            sEduaKnb seduaknb = (sEduaKnb) hashMap2.get(superclass);
            if (seduaknb == null) {
                seduaknb = f6rOkeW(superclass, null);
            }
            hashMap.putAll(seduaknb.whjgU);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            sEduaKnb seduaknb2 = (sEduaKnb) hashMap2.get(cls2);
            if (seduaknb2 == null) {
                seduaknb2 = f6rOkeW(cls2, null);
            }
            for (Map.Entry entry : seduaknb2.whjgU.entrySet()) {
                whjgU(hashMap, (G7et9MSB) entry.getKey(), (uWFZd8) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean Ads_z = false;
        for (Method method : methodArr) {
            uXMkt uxmkt = (uXMkt) method.getAnnotation(uXMkt.class);
            if (uxmkt != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!fQrfCTWK.class.isAssignableFrom(parameterTypes[0])) {
                        Analytics_hLre3N.wZgCypW("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                uWFZd8 value = uxmkt.value();
                if (parameterTypes.length > 1) {
                    if (!uWFZd8.class.isAssignableFrom(parameterTypes[1])) {
                        Analytics_hLre3N.wZgCypW("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (value != uWFZd8.ON_ANY) {
                        Analytics_hLre3N.wZgCypW("Second arg Net_is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    Analytics_hLre3N.wZgCypW("cannot have more than 2 params");
                    return null;
                }
                whjgU(hashMap, new G7et9MSB(i, method), value, cls);
                Ads_z = true;
            }
        }
        sEduaKnb seduaknb3 = new sEduaKnb(hashMap);
        hashMap2.put(cls, seduaknb3);
        this.whjgU.put(cls, Boolean.valueOf(Ads_z));
        return seduaknb3;
    }
}
