package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class pqWKCi4q {
    public static final Locale f6rOkeW = Locale.ROOT;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    public static String ezDzCv6(Object obj) {
        if (obj == 0) {
            return "null";
        }
        try {
            obj = ul9uLJUM(obj);
            return obj;
        } catch (RuntimeException e) {
            return whjgU(obj, e);
        }
    }

    public static void f6rOkeW(StringBuilder sb, long j, boolean Ads_z) {
        if (j == 0) {
            sb.append("0");
            return;
        }
        String str = Ads_z ? "0123456789ABCDEF" : "0123456789abcdef";
        for (int numberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(j)) & (-4); numberOfLeadingZeros >= 0; numberOfLeadingZeros -= 4) {
            sb.append(str.charAt((int) ((j >>> numberOfLeadingZeros) & 15)));
        }
    }

    public static String ul9uLJUM(Object obj) {
        return !obj.getClass().isArray() ? String.valueOf(obj) : obj instanceof int[] ? Arrays.toString((int[]) obj) : obj instanceof long[] ? Arrays.toString((long[]) obj) : obj instanceof byte[] ? Arrays.toString((byte[]) obj) : obj instanceof char[] ? Arrays.toString((char[]) obj) : obj instanceof short[] ? Arrays.toString((short[]) obj) : obj instanceof float[] ? Arrays.toString((float[]) obj) : obj instanceof double[] ? Arrays.toString((double[]) obj) : obj instanceof boolean[] ? Arrays.toString((boolean[]) obj) : Arrays.toString((Object[]) obj);
    }

    public static String whjgU(Object obj, RuntimeException runtimeException) {
        String simpleName;
        try {
            simpleName = runtimeException.toString();
        } catch (RuntimeException e) {
            simpleName = e.getClass().getSimpleName();
        }
        StringBuilder sb = new StringBuilder("{");
        sb.append(obj.getClass().getName());
        sb.append("@");
        sb.append(System.identityHashCode(obj));
        sb.append(": ");
        return H6OWkXZ5h.rGxYDgGQl(simpleName, "}", sb);
    }
}
