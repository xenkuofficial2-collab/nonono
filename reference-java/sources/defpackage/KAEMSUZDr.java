package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class KAEMSUZDr {
    public static final HashMap f6rOkeW = new HashMap();
    public static final HashMap whjgU = new HashMap();

    public static void f6rOkeW(Constructor constructor, EOXWlpXA eOXWlpXA) {
        try {
            constructor.newInstance(eOXWlpXA).getClass();
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static int whjgU(Class cls) {
        Constructor<?> constructor;
        boolean Ads_z;
        HashMap hashMap = f6rOkeW;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i = 1;
        if (cls.getCanonicalName() != null) {
            int i2 = 0;
            ArrayList arrayList = null;
            try {
                Package r4 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r4 != null ? r4.getName() : "";
                name.getClass();
                if (name.length() != 0) {
                    canonicalName.getClass();
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                canonicalName.getClass();
                String concat = T2AXuk0.udFZ2CUi(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                MLInfer_w0AmcI.wZgCypW(e);
                return 0;
            }
            HashMap hashMap2 = whjgU;
            if (constructor != null) {
                hashMap2.put(cls, Timeline_xc1.LjzdkTaiR(constructor));
            } else {
                Y9mSTD y9mSTD = Y9mSTD.ezDzCv6;
                HashMap hashMap3 = y9mSTD.whjgU;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    Ads_z = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                Ads_z = false;
                                break;
                            }
                            if (((uXMkt) declaredMethods[i3].getAnnotation(uXMkt.class)) != null) {
                                y9mSTD.f6rOkeW(cls, declaredMethods);
                                Ads_z = true;
                                break;
                            }
                            i3++;
                        }
                    } catch (NoClassDefFoundError e2) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
                    }
                }
                if (!Ads_z) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && EOXWlpXA.class.isAssignableFrom(superclass)) {
                        superclass.getClass();
                        if (whjgU(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            obj.getClass();
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class<?>[] interfaces = cls.getInterfaces();
                    interfaces.getClass();
                    int length2 = interfaces.length;
                    while (true) {
                        if (i2 < length2) {
                            Class<?> cls2 = interfaces[i2];
                            if (cls2 != null && EOXWlpXA.class.isAssignableFrom(cls2)) {
                                cls2.getClass();
                                if (whjgU(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                obj2.getClass();
                                arrayList.addAll((Collection) obj2);
                            }
                            i2++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i = 2;
        }
        hashMap.put(cls, Integer.valueOf(i));
        return i;
    }
}
