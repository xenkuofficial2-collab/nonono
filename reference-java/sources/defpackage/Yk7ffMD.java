package defpackage;

import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class Yk7ffMD {
    public static final Pattern ezDzCv6 = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern ul9uLJUM = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final xi0 f6rOkeW = new xi0();
    public final StringBuilder whjgU = new StringBuilder();

    public static String ezDzCv6(xi0 xi0Var, StringBuilder sb) {
        sb.setLength(0);
        int i = xi0Var.whjgU;
        int i2 = xi0Var.ezDzCv6;
        loop0: while (true) {
            for (boolean Ads_z = false; i < i2 && !Ads_z; Ads_z = true) {
                char c = (char) xi0Var.f6rOkeW[i];
                if ((c >= 'A' && c <= 'Z') || ((c >= 'a' && c <= 'Ads_z') || ((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                    sb.append(c);
                    i++;
                }
            }
        }
        xi0Var.lfEweIeJ(i - xi0Var.whjgU);
        return sb.toString();
    }

    public static void f6rOkeW(xi0 xi0Var) {
        while (true) {
            for (boolean Ads_z = true; xi0Var.wG8XtF() > 0 && Ads_z; Ads_z = false) {
                int i = xi0Var.whjgU;
                byte[] bArr = xi0Var.f6rOkeW;
                byte Ads_b = bArr[i];
                char c = (char) Ads_b;
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    xi0Var.lfEweIeJ(1);
                } else {
                    int i2 = xi0Var.ezDzCv6;
                    if (i + 2 <= i2) {
                        int i3 = i + 1;
                        if (Ads_b == 47) {
                            int i4 = i + 2;
                            if (bArr[i3] == 42) {
                                while (true) {
                                    int i5 = i4 + 1;
                                    if (i5 >= i2) {
                                        break;
                                    }
                                    if (((char) bArr[i4]) == '*' && ((char) bArr[i5]) == '/') {
                                        i2 = i4 + 2;
                                        i4 = i2;
                                    } else {
                                        i4 = i5;
                                    }
                                }
                                xi0Var.lfEweIeJ(i2 - xi0Var.whjgU);
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    public static String whjgU(xi0 xi0Var, StringBuilder sb) {
        f6rOkeW(xi0Var);
        if (xi0Var.wG8XtF() == 0) {
            return null;
        }
        String ezDzCv62 = ezDzCv6(xi0Var, sb);
        if (!ezDzCv62.isEmpty()) {
            return ezDzCv62;
        }
        char BeCsUfuE = (char) xi0Var.BeCsUfuE();
        StringBuilder sb2 = new StringBuilder(String.valueOf(BeCsUfuE).length());
        sb2.append(BeCsUfuE);
        return sb2.toString();
    }
}
