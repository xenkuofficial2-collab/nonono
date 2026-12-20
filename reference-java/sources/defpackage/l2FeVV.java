package defpackage;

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

/* loaded from: classes.dex */
public abstract class l2FeVV {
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
    public static void ezDzCv6(b8G2emmL b8g2emml, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean booleanValue;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = b8g2emml.getClass().getDeclaredMethods();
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
                    whjgU(sb, i, substring.substring(0, substring.length() - 4), b8G2emmL.l844Z(method2, b8g2emml, new Object[0]));
                    i2 = i3;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                whjgU(sb, i, substring.substring(0, substring.length() - 3), b8G2emmL.l844Z(method, b8g2emml, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(substring.substring(0, substring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object l844Z = b8G2emmL.l844Z(method4, b8g2emml, new Object[0]);
                    if (method5 == null) {
                        booleanValue = true;
                        if (l844Z instanceof Boolean) {
                            equals = !((Boolean) l844Z).booleanValue();
                        } else if (!(l844Z instanceof Integer)) {
                            if (!(l844Z instanceof Float)) {
                                if (!(l844Z instanceof Double)) {
                                    equals = l844Z instanceof String ? l844Z.equals("") : l844Z instanceof T7GWHzI ? l844Z.equals(T7GWHzI.QVd7WzeM) : !(l844Z instanceof AXBD2JJD) ? false : false;
                                }
                            }
                        }
                        if (equals) {
                            booleanValue = false;
                        }
                    } else {
                        booleanValue = ((Boolean) b8G2emmL.l844Z(method5, b8g2emml, new Object[0])).booleanValue();
                    }
                    if (booleanValue) {
                        whjgU(sb, i, substring, l844Z);
                    }
                }
            }
            i2 = i3;
        }
        rYogPn ryogpn = b8g2emml.unknownFields;
        if (ryogpn != null) {
            for (int i5 = 0; i5 < ryogpn.f6rOkeW; i5++) {
                whjgU(sb, i, String.valueOf(ryogpn.whjgU[i5] >>> 3), ryogpn.ezDzCv6[i5]);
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
            T7GWHzI t7GWHzI = T7GWHzI.QVd7WzeM;
            sb.append(EffectDef_L2rF0s4.YjE2wtb2(new T7GWHzI(((String) obj).getBytes(rrq6Us.f6rOkeW))));
            sb.append('\"');
            return;
        }
        if (obj instanceof T7GWHzI) {
            sb.append(": \"");
            sb.append(EffectDef_L2rF0s4.YjE2wtb2((T7GWHzI) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof b8G2emmL) {
            sb.append(" {");
            ezDzCv6((b8G2emmL) obj, sb, i + 2);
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
