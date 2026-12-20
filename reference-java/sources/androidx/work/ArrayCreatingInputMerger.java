package androidx.work;

import defpackage.Ca41iXcC1;
import defpackage.gUgBW1mY;
import defpackage.hLre3N;
import defpackage.kpF3wsvz;
import defpackage.z3SpmYI;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ArrayCreatingInputMerger extends Ca41iXcC1 {
    @Override // defpackage.Ca41iXcC1
    public final z3SpmYI f6rOkeW(ArrayList arrayList) {
        Object newInstance;
        gUgBW1mY gugbw1my = new gUgBW1mY(5);
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Map unmodifiableMap = Collections.unmodifiableMap(((z3SpmYI) obj).f6rOkeW);
            unmodifiableMap.getClass();
            for (Map.Entry entry : unmodifiableMap.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Class cls = value != null ? value.getClass() : String.class;
                Object obj2 = hashMap.get(str);
                str.getClass();
                if (obj2 != null) {
                    Class<?> cls2 = obj2.getClass();
                    if (cls2.equals(cls)) {
                        value.getClass();
                        int length = Array.getLength(obj2);
                        int length2 = Array.getLength(value);
                        Class<?> componentType = obj2.getClass().getComponentType();
                        componentType.getClass();
                        Object newInstance2 = Array.newInstance(componentType, length + length2);
                        System.arraycopy(obj2, 0, newInstance2, 0, length);
                        System.arraycopy(value, 0, newInstance2, length, length2);
                        newInstance2.getClass();
                        value = newInstance2;
                        value.getClass();
                        hashMap.put(str, value);
                    } else {
                        if (!kpF3wsvz.efpUr(cls2.getComponentType(), cls)) {
                            hLre3N.whjgU();
                            return null;
                        }
                        int length3 = Array.getLength(obj2);
                        newInstance = Array.newInstance(cls, length3 + 1);
                        System.arraycopy(obj2, 0, newInstance, 0, length3);
                        Array.set(newInstance, length3, value);
                        newInstance.getClass();
                        value = newInstance;
                        value.getClass();
                        hashMap.put(str, value);
                    }
                } else if (cls.isArray()) {
                    value.getClass();
                    hashMap.put(str, value);
                } else {
                    newInstance = Array.newInstance(cls, 1);
                    Array.set(newInstance, 0, value);
                    newInstance.getClass();
                    value = newInstance;
                    value.getClass();
                    hashMap.put(str, value);
                }
            }
        }
        gugbw1my.ABtCvv(hashMap);
        z3SpmYI z3spmyi = new z3SpmYI((HashMap) gugbw1my.AAWjF6fH);
        z3SpmYI.ezDzCv6(z3spmyi);
        return z3spmyi;
    }
}
