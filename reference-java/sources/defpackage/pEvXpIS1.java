package defpackage;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class pEvXpIS1 {
    public static final HashSet ezDzCv6 = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));
    public final StringBuilder f6rOkeW;
    public boolean whjgU = false;

    public pEvXpIS1(StringBuilder sb) {
        this.f6rOkeW = sb;
    }

    public static int whjgU(int i, String str) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt < ' ' || charAt == '\"' || charAt == '\\') {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void f6rOkeW(Object obj, String str) {
        boolean Ads_z = this.whjgU;
        StringBuilder sb = this.f6rOkeW;
        if (Ads_z) {
            sb.append(' ');
        } else {
            if (sb.length() > 0) {
                sb.append((sb.length() > 1000 || sb.indexOf("\n") != -1) ? '\n' : ' ');
            }
            sb.append("[CONTEXT ");
            this.whjgU = true;
        }
        sb.append(str);
        sb.append('=');
        if (obj == null) {
            sb.append(true);
            return;
        }
        if (ezDzCv6.contains(obj.getClass())) {
            sb.append(obj);
            return;
        }
        sb.append('\"');
        String obj2 = obj.toString();
        int i = 0;
        while (true) {
            int whjgU = whjgU(i, obj2);
            if (whjgU == -1) {
                sb.append((CharSequence) obj2, i, obj2.length());
                sb.append('\"');
                return;
            }
            sb.append((CharSequence) obj2, i, whjgU);
            i = whjgU + 1;
            char charAt = obj2.charAt(whjgU);
            if (charAt == '\t') {
                charAt = 't';
            } else if (charAt == '\n') {
                charAt = 'n';
            } else if (charAt == '\r') {
                charAt = 'r';
            } else if (charAt != '\"' && charAt != '\\') {
                sb.append((char) 65533);
            }
            sb.append("\\");
            sb.append(charAt);
        }
    }
}
