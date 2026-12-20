package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.mozilla.javascript.ES6Iterator;

/* loaded from: classes2.dex */
public abstract class xn1 {
    public static final char[] f6rOkeW;

    static {
        char[] cArr = new char[80];
        f6rOkeW = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void ezDzCv6(StringBuilder sb, int i) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f6rOkeW, 0, i2);
            i -= i2;
        }
    }

    public static void f6rOkeW(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                f6rOkeW(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f6rOkeW(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        ezDzCv6(sb, i);
        int i2 = 0;
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char charAt = str.charAt(i3);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (!(obj instanceof String)) {
            if (obj instanceof pm1) {
                sb.append(": \"");
                String[] strArr = ko1.f6rOkeW;
                sb.append(ko1.f6rOkeW(((pm1) obj).l844Z()));
                sb.append('\"');
                return;
            }
            if (obj instanceof en1) {
                sb.append(" {");
                whjgU((en1) obj, sb, i + 2);
                sb.append("\n");
                ezDzCv6(sb, i);
                sb.append("}");
                return;
            }
            if (!(obj instanceof Map.Entry)) {
                sb.append(": ");
                sb.append(obj);
                return;
            }
            int i4 = i + 2;
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            f6rOkeW(sb, i4, "key", entry.getKey());
            f6rOkeW(sb, i4, ES6Iterator.VALUE_PROPERTY, entry.getValue());
            sb.append("\n");
            ezDzCv6(sb, i);
            sb.append("}");
            return;
        }
        sb.append(": \"");
        String str2 = (String) obj;
        String[] strArr2 = ko1.f6rOkeW;
        int length = str2.length();
        StringBuilder sb3 = null;
        int i5 = 0;
        while (true) {
            if (i2 < length) {
                char charAt2 = str2.charAt(i2);
                if (charAt2 > 127) {
                    str2 = ko1.f6rOkeW(str2.getBytes(StandardCharsets.UTF_8));
                    break;
                }
                int i6 = i2 + 1;
                String str3 = ko1.f6rOkeW[charAt2];
                if (str3 != null) {
                    if (sb3 == null) {
                        sb3 = new StringBuilder(length + 16);
                    }
                    if (i5 < i2) {
                        sb3.append((CharSequence) str2, i5, i2);
                    }
                    sb3.append(str3);
                    i5 = i6;
                }
                i2 = i6;
            } else if (sb3 != null) {
                if (i5 < length) {
                    sb3.append((CharSequence) str2, i5, length);
                }
                str2 = sb3.toString();
            }
        }
        sb.append(str2);
        sb.append('\"');
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x017e, code lost:
    
        if (((java.lang.Boolean) r7).booleanValue() == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0180, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x018e, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a0, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b6, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ce, code lost:
    
        if (r13 != false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void whjgU(en1 en1Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean booleanValue;
        boolean equals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = en1Var.getClass().getDeclaredMethods();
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
                    f6rOkeW(sb, i, substring.substring(0, substring.length() - 4), en1.AAWjF6fH(method2, en1Var, new Object[0]));
                    i2 = i3;
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                f6rOkeW(sb, i, substring.substring(0, substring.length() - 3), en1.AAWjF6fH(method, en1Var, new Object[0]));
            } else if (hashSet.contains("set".concat(substring)) && (!substring.endsWith("Bytes") || !treeMap.containsKey("get".concat(substring.substring(0, substring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object AAWjF6fH = en1.AAWjF6fH(method4, en1Var, new Object[0]);
                    if (method5 != null) {
                        booleanValue = ((Boolean) en1.AAWjF6fH(method5, en1Var, new Object[0])).booleanValue();
                    } else if (!(AAWjF6fH instanceof Boolean)) {
                        if (!(AAWjF6fH instanceof Integer)) {
                            if (!(AAWjF6fH instanceof Float)) {
                                if (!(AAWjF6fH instanceof Double)) {
                                    if (AAWjF6fH instanceof String) {
                                        equals = AAWjF6fH.equals("");
                                    } else if (AAWjF6fH instanceof pm1) {
                                        equals = AAWjF6fH.equals(pm1.AAWjF6fH);
                                    } else {
                                        booleanValue = !(AAWjF6fH instanceof hm1) ? true : true;
                                    }
                                }
                            }
                        }
                    }
                    if (booleanValue) {
                        f6rOkeW(sb, i, substring, AAWjF6fH);
                    }
                }
            }
            i2 = i3;
        }
        no1 no1Var = en1Var.zzt;
        if (no1Var != null) {
            for (int i5 = 0; i5 < no1Var.f6rOkeW; i5++) {
                f6rOkeW(sb, i, String.valueOf(no1Var.whjgU[i5] >>> 3), no1Var.ezDzCv6[i5]);
            }
        }
    }
}
