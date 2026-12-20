package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes3.dex */
public abstract class KOyQsxOS extends Us6wzSBVu1 {
    /* JADX WARN: Removed duplicated region for block: B:120:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean UycxZ1sk(String str) {
        char c;
        boolean Ads_z;
        boolean z2;
        int charAt;
        int charAt2;
        int i;
        boolean z3;
        boolean Ads_z4;
        boolean z5 = true;
        int length = str.length() - 1;
        int i2 = 0;
        while (true) {
            c = ' ';
            if (i2 > length || str.charAt(i2) > ' ') {
                break;
            }
            i2++;
        }
        if (i2 <= length) {
            while (length > i2 && str.charAt(length) <= ' ') {
                length--;
            }
            if (str.charAt(i2) == '+' || str.charAt(i2) == '-') {
                i2++;
            }
            if (i2 <= length) {
                if (str.charAt(i2) == '0') {
                    int i3 = i2 + 1;
                    if (i3 > length) {
                        return true;
                    }
                    if ((str.charAt(i3) | ' ') == 120) {
                        int i4 = i2 + 2;
                        int i5 = i4;
                        while (true) {
                            if (i5 > length) {
                                Ads_z = z5;
                                break;
                            }
                            Ads_z = z5;
                            if (((str.charAt(i5) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i5++;
                            z5 = Ads_z;
                        }
                        boolean z6 = i4 != i5 ? Ads_z : false;
                        if (i5 <= length) {
                            if (str.charAt(i5) == '.') {
                                int i6 = i5 + 1;
                                int i7 = i6;
                                while (i7 <= length) {
                                    char c2 = c;
                                    if (((str.charAt(i7) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                                        break;
                                    }
                                    i7++;
                                    c = c2;
                                }
                                Ads_z4 = i6 != i7 ? Ads_z : false;
                                i5 = i7;
                            } else {
                                Ads_z4 = false;
                            }
                            if (z6 || Ads_z4) {
                                i2 = i5;
                                if (i2 != -1 && i2 <= length) {
                                    z2 = Ads_z;
                                    if (!z2) {
                                        int Ads_i8 = i2;
                                        while (Ads_i8 <= length && ((str.charAt(Ads_i8) - '0') & 65535) < 10) {
                                            Ads_i8++;
                                        }
                                        boolean z7 = i2 != Ads_i8 ? Ads_z : false;
                                        if (Ads_i8 > length) {
                                            i2 = Ads_i8;
                                        } else {
                                            if (str.charAt(Ads_i8) == '.') {
                                                int UI_i9 = Ads_i8 + 1;
                                                i = UI_i9;
                                                while (i <= length && ((str.charAt(i) - '0') & 65535) < 10) {
                                                    i++;
                                                }
                                                if (UI_i9 != i) {
                                                    z3 = Ads_z;
                                                    if (!z7 || z3) {
                                                        i2 = i;
                                                    } else {
                                                        String str2 = length == i + 2 ? "NaN" : length == i + 7 ? "Infinity" : null;
                                                        i2 = (str2 != null && DtCPkAhvHS.b41aE3Xw6x(str, str2, i, false) == i) ? length + 1 : -1;
                                                    }
                                                }
                                            } else {
                                                i = Ads_i8;
                                            }
                                            z3 = false;
                                            if (z7) {
                                            }
                                            i2 = i;
                                        }
                                        if (i2 != -1) {
                                            if (i2 > length) {
                                                return Ads_z;
                                            }
                                        }
                                    }
                                    int i10 = i2 + 1;
                                    charAt = str.charAt(i2) | ' ';
                                    if (charAt != (z2 ? Token.DOT : Token.ASSIGN_SUB)) {
                                        if (!z2 && ((charAt == 102 || charAt == 100) && i10 > length)) {
                                            return Ads_z;
                                        }
                                    } else if (i10 <= length && ((str.charAt(i10) != '+' && str.charAt(i10) != '-') || (i10 = i2 + 2) <= length)) {
                                        while (i10 <= length && ((str.charAt(i10) - '0') & 65535) < 10) {
                                            i10++;
                                        }
                                        if (i10 > length) {
                                            return Ads_z;
                                        }
                                        if (i10 == length && ((charAt2 = str.charAt(i10) | ' ') == 102 || charAt2 == 100)) {
                                            return Ads_z;
                                        }
                                    }
                                }
                            }
                        }
                        i2 = -1;
                        if (i2 != -1) {
                            z2 = Ads_z;
                            if (!z2) {
                            }
                            int i102 = i2 + 1;
                            charAt = str.charAt(i2) | ' ';
                            if (charAt != (z2 ? Token.DOT : Token.ASSIGN_SUB)) {
                            }
                        }
                    }
                }
                Ads_z = true;
                z2 = false;
                if (!z2) {
                }
                int i1022 = i2 + 1;
                charAt = str.charAt(i2) | ' ';
                if (charAt != (z2 ? Token.DOT : Token.ASSIGN_SUB)) {
                }
            }
        }
        return false;
    }
}
