package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class DtCPkAhvHS extends KOyQsxOS {
    public static boolean G6qHT2S(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    public static boolean GEi5BTC(String str, String str2) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        return str.endsWith(str2);
    }

    public static final boolean Pklcmu2(String str, int i, String str2, int i2, int i3, boolean Ads_z) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        SpeIa36AK.GKq38MfC(str2, "other");
        return !Ads_z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(Ads_z, i, str2, i2, i3);
    }

    public static boolean RgszFzzQd(String str, String str2) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        SpeIa36AK.GKq38MfC(str2, "other");
        return b41aE3Xw6x(str, str2, 0, false) >= 0;
    }

    public static CharSequence YlnM712G(CharSequence charSequence) {
        SpeIa36AK.GKq38MfC(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean Ads_z = false;
        while (i <= length) {
            char charAt = charSequence.charAt(!Ads_z ? i : length);
            boolean z2 = Character.isWhitespace(charAt) || Character.isSpaceChar(charAt);
            if (Ads_z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                Ads_z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static boolean Zzys6L4(String str, String str2) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        SpeIa36AK.GKq38MfC(str2, "prefix");
        return str.startsWith(str2);
    }

    public static final int b41aE3Xw6x(String str, String str2, int i, boolean Ads_z) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        SpeIa36AK.GKq38MfC(str2, "string");
        if (!Ads_z) {
            return str.indexOf(str2, i);
        }
        int length = str.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = str.length();
        if (length > length2) {
            length = length2;
        }
        int i2 = new XrL5nsSubK(i, length, 1).GNJJJSAf;
        if (i > i2) {
            return -1;
        }
        int i3 = i;
        while (true) {
            String str3 = str;
            String str4 = str2;
            boolean z2 = Ads_z;
            if (Pklcmu2(str4, 0, str3, i3, str2.length(), z2)) {
                return i3;
            }
            if (i3 == i2) {
                return -1;
            }
            i3++;
            str2 = str4;
            str = str3;
            Ads_z = z2;
        }
    }

    public static Integer bt1LRXd93(String str) {
        boolean Ads_z;
        int i;
        int i2;
        SpeIa36AK.GKq38MfC(str, "<this>");
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char charAt = str.charAt(0);
        int i4 = -2147483647;
        if (charAt < '0') {
            i = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                Ads_z = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i4 = Integer.MIN_VALUE;
                Ads_z = true;
            }
        } else {
            Ads_z = false;
            i = 0;
        }
        int i5 = -59652323;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if ((i3 < i5 && (i5 != -59652323 || i3 < (i5 = i4 / 10))) || (i2 = i3 * 10) < i4 + digit) {
                return null;
            }
            i3 = i2 - digit;
            i++;
        }
        return Ads_z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
    }

    public static String f7PKgqLlb0(String str) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        int b41aE3Xw6x = b41aE3Xw6x(str, "-", 0, false);
        if (b41aE3Xw6x < 0) {
            return str;
        }
        int length = str.length() - 1;
        if (length < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length);
        int i = 0;
        do {
            sb.append((CharSequence) str, i, b41aE3Xw6x);
            sb.append("");
            i = b41aE3Xw6x + 1;
            if (b41aE3Xw6x >= str.length()) {
                break;
            }
            b41aE3Xw6x = b41aE3Xw6x(str, "-", b41aE3Xw6x + 1, false);
        } while (b41aE3Xw6x > 0);
        sb.append((CharSequence) str, i, str.length());
        String sb2 = sb.toString();
        SpeIa36AK.UHRdfFZU(sb2, "toString(...)");
        return sb2;
    }

    public static List oNyrbkj3mb(String str, String[] strArr) {
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                int b41aE3Xw6x = b41aE3Xw6x(str, str2, 0, false);
                if (b41aE3Xw6x == -1) {
                    return MLInfer_YEM40JkT.be1UVu8(str.toString());
                }
                ArrayList arrayList = new ArrayList(10);
                int i = 0;
                do {
                    arrayList.add(str.subSequence(i, b41aE3Xw6x).toString());
                    i = str2.length() + b41aE3Xw6x;
                    b41aE3Xw6x = b41aE3Xw6x(str, str2, i, false);
                } while (b41aE3Xw6x != -1);
                arrayList.add(str.subSequence(i, str.length()).toString());
                return arrayList;
            }
        }
        List asList = Arrays.asList(strArr);
        SpeIa36AK.UHRdfFZU(asList, "asList(...)");
        Iterable p3tnta9ir = new p3TNta9Ir(new UI_dHa60aAs(str, new lcgGOGoPf(2, asList)));
        ArrayList arrayList2 = new ArrayList(p3tnta9ir instanceof Collection ? ((Collection) p3tnta9ir).size() : 10);
        Iterator it = p3tnta9ir.iterator();
        while (true) {
            zuDoUMCQ zudoumcq = (zuDoUMCQ) it;
            if (!zudoumcq.hasNext()) {
                return arrayList2;
            }
            XrL5nsSubK xrL5nsSubK = (XrL5nsSubK) zudoumcq.next();
            arrayList2.add(str.subSequence(xrL5nsSubK.VjuiSz15, xrL5nsSubK.GNJJJSAf + 1).toString());
        }
    }

    public static boolean rGbTXx59A(String str) {
        SpeIa36AK.GKq38MfC(str, "<this>");
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                return false;
            }
        }
        return true;
    }

    public static String wZxlcMa(String str, char... cArr) {
        CharSequence charSequence;
        SpeIa36AK.GKq38MfC(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char charAt = str.charAt(length);
                int length2 = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        i2 = -1;
                        break;
                    }
                    if (charAt == cArr[i2]) {
                        break;
                    }
                    i2++;
                }
                if (i2 < 0) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        charSequence = "";
        return charSequence.toString();
    }
}
