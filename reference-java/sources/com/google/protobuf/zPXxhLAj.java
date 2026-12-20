package com.google.protobuf;

import defpackage.OHcOk;
import defpackage.fYtANAXOh;
import defpackage.lwH0w;
import defpackage.oEssMy;
import defpackage.tobfIrTQ;
import defpackage.ucfY3hUbt;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public abstract class zPXxhLAj {
    public static final char[] f6rOkeW;

    static {
        char[] cArr = new char[80];
        f6rOkeW = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0192, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0194, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a7, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bd, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ezDzCv6(V1u4irID v1u4irID, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean booleanValue;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = v1u4irID.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring = ((String) entry.getKey()).substring(i2);
            if (!substring.endsWith("List") || substring.endsWith("OrBuilderList") || substring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    whjgU(sb, i, substring.substring(0, substring.length() - 4), V1u4irID.invokeOrDie(method2, v1u4irID, new Object[0]));
                    i2 = i3;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                whjgU(sb, i, substring.substring(0, substring.length() - 3), V1u4irID.invokeOrDie(method, v1u4irID, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(substring.substring(0, substring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object invokeOrDie = V1u4irID.invokeOrDie(method4, v1u4irID, new Object[0]);
                    if (method5 == null) {
                        booleanValue = true;
                        if (invokeOrDie instanceof Boolean) {
                            equals = !((Boolean) invokeOrDie).booleanValue();
                        } else if (!(invokeOrDie instanceof Integer)) {
                            if (!(invokeOrDie instanceof Float)) {
                                if (!(invokeOrDie instanceof Double)) {
                                    equals = invokeOrDie instanceof String ? invokeOrDie.equals("") : invokeOrDie instanceof OHcOk ? invokeOrDie.equals(OHcOk.AAWjF6fH) : !(invokeOrDie instanceof fYtANAXOh) ? false : false;
                                }
                            }
                        }
                        if (equals) {
                            booleanValue = false;
                        }
                    } else {
                        booleanValue = ((Boolean) V1u4irID.invokeOrDie(method5, v1u4irID, new Object[0])).booleanValue();
                    }
                    if (booleanValue) {
                        whjgU(sb, i, substring, invokeOrDie);
                    }
                }
            }
            i2 = i3;
        }
        if (v1u4irID instanceof K1RHrz) {
            Iterator QVd7WzeM = ((K1RHrz) v1u4irID).extensions.QVd7WzeM();
            while (QVd7WzeM.hasNext()) {
                Map.Entry entry2 = (Map.Entry) QVd7WzeM.next();
                whjgU(sb, i, lwH0w.QVd7WzeM("]", ((tobfIrTQ) entry2.getKey()).AAWjF6fH, new StringBuilder("[")), entry2.getValue());
            }
        }
        oEssMy oessmy = v1u4irID.unknownFields;
        if (oessmy != null) {
            for (int i5 = 0; i5 < oessmy.f6rOkeW; i5++) {
                whjgU(sb, i, String.valueOf(oessmy.whjgU[i5] >>> 3), oessmy.ezDzCv6[i5]);
            }
        }
    }

    public static void f6rOkeW(StringBuilder sb, int i) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f6rOkeW, 0, i2);
            i -= i2;
        }
    }

    public static void whjgU(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                whjgU(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                whjgU(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        f6rOkeW(sb, i);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(ucfY3hUbt.v1apS(OHcOk.ETXmI((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof OHcOk) {
            sb.append(": \"");
            sb.append(ucfY3hUbt.v1apS((OHcOk) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof V1u4irID) {
            sb.append(" {");
            ezDzCv6((V1u4irID) obj, sb, i + 2);
            sb.append("\n");
            f6rOkeW(sb, i);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        whjgU(sb, i3, "key", entry.getKey());
        whjgU(sb, i3, ES6Iterator.VALUE_PROPERTY, entry.getValue());
        sb.append("\n");
        f6rOkeW(sb, i);
        sb.append("}");
    }
}
