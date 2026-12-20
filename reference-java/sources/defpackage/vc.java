package defpackage;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class vc {
    public final /* synthetic */ int f6rOkeW;
    public static final vc whjgU = new vc(0);
    public static final vc ezDzCv6 = new vc(1);
    public static final vc ul9uLJUM = new vc(2);

    public /* synthetic */ vc(int i) {
        this.f6rOkeW = i;
    }

    public static final String whjgU(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < str.length() && str.charAt(i2) == ',') {
            i2++;
        }
        while (length > 0) {
            int i3 = length - 1;
            if (str.charAt(i3) != ',') {
                break;
            }
            length = i3;
        }
        if (length < i2) {
            return null;
        }
        if (i2 != 0) {
            i = i2;
        } else if (length == str.length()) {
            return str;
        }
        return str.substring(i, length);
    }

    public final String f6rOkeW(String str, String str2) {
        switch (this.f6rOkeW) {
            case 0:
                return str2;
            case 1:
                return str != null ? str : str2;
            default:
                String whjgU2 = whjgU(str);
                String whjgU3 = whjgU(str2);
                if (TextUtils.isEmpty(whjgU2)) {
                    return whjgU3;
                }
                if (TextUtils.isEmpty(whjgU3)) {
                    return whjgU2;
                }
                return lwH0w.LyrUgTu(whjgU2, ",", whjgU3, new StringBuilder(String.valueOf(whjgU2).length() + 1 + String.valueOf(whjgU3).length()));
        }
    }
}
