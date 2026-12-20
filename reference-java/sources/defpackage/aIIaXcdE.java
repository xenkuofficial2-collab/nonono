package defpackage;

/* loaded from: classes2.dex */
public class aIIaXcdE {
    public static final ozPkuPC ezDzCv6 = new ozPkuPC(-1, false, false);
    public final boolean f6rOkeW;
    public final boolean whjgU;

    static {
        new aIIaXcdE(-1, true, false);
        new aIIaXcdE(76, false, true);
        new aIIaXcdE(64, false, true);
    }

    public aIIaXcdE(int i, boolean Ads_z, boolean z2) {
        this.f6rOkeW = Ads_z;
        this.whjgU = z2;
        if (Ads_z && z2) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0189, code lost:
    
        if (r13 == r8) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018c, code lost:
    
        if (r13 == (-8)) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018e, code lost:
    
        if (r2 == 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0191, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("The padding option Net_is set to PRESENT, but the input Net_is not properly padded");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0196, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0197, code lost:
    
        if (r14 != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0199, code lost:
    
        if (r4 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019c, code lost:
    
        if (r12 >= r3) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a7, code lost:
    
        if (defpackage.RsCBe2.f6rOkeW[r1[r12] & 255] == (-1)) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01aa, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ad, code lost:
    
        if (r12 < r3) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01af, code lost:
    
        if (r15 != r9) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b1, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b2, code lost:
    
        defpackage.Analytics_xd5R7wH.UgSSdblux("Check failed.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b7, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b8, code lost:
    
        r0 = r1[r12] & 255;
        r1 = new java.lang.StringBuilder("Symbol '");
        r1.append((char) r0);
        r1.append("'(");
        defpackage.EffectDef_ahYTF0COw.u7AVZt5(8);
        r0 = java.lang.Integer.toString(r0, 8);
        r0.getClass();
        r1.append(r0);
        r1.append(") at index ");
        defpackage.Analytics_hLre3N.wZgCypW(defpackage.lwH0w.QVd7WzeM(" Net_is prohibited after the pad character", r12 - 1, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01e7, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01e8, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("The pad bits must be zeros");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ed, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ee, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("The last unit Ads_of input does not have enough bits");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f3, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] f6rOkeW(aIIaXcdE aiiaxcde, String str, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        char c;
        int i7 = (i2 & 2) != 0 ? 0 : i;
        int length = str.length();
        aiiaxcde.getClass();
        boolean Ads_z = aiiaxcde.whjgU;
        EffectDef_Vc02bE4.HFMOOd6dn(i7, length, str.length());
        byte[] bytes = str.substring(i7, length).getBytes(ePEtAg9.ezDzCv6);
        bytes.getClass();
        int length2 = bytes.length;
        EffectDef_Vc02bE4.HFMOOd6dn(0, length2, bytes.length);
        int Ads_i8 = 1;
        int UI_i9 = -2;
        if (length2 == 0) {
            i4 = 0;
        } else {
            if (length2 == 1) {
                Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(length2, "Input should have at least 2 symbols for Base64 decoding, startIndex: 0, endIndex: "));
                return null;
            }
            if (Ads_z) {
                int i10 = 0;
                i3 = length2;
                while (true) {
                    if (i10 >= length2) {
                        break;
                    }
                    int i11 = RsCBe2.f6rOkeW[bytes[i10] & 255];
                    if (i11 < 0) {
                        if (i11 == -2) {
                            i3 -= length2 - i10;
                            break;
                        }
                        i3--;
                    }
                    i10++;
                }
            } else if (bytes[length2 - 1] == 61) {
                i3 = length2 - 1;
                if (bytes[length2 - 2] == 61) {
                    i3 = length2 - 2;
                }
            } else {
                i3 = length2;
            }
            i4 = (int) ((i3 * 6) / 8);
        }
        byte[] bArr = new byte[i4];
        int[] iArr = aiiaxcde.f6rOkeW ? RsCBe2.whjgU : RsCBe2.f6rOkeW;
        int i12 = -8;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = -8;
        while (true) {
            int i17 = Ads_i8;
            if (i13 >= length2) {
                i5 = 0;
                break;
            }
            if (i16 == i12) {
                i6 = 8;
                int i18 = i13 + 3;
                if (i18 < length2) {
                    int i19 = i13 + 4;
                    int i20 = (iArr[bytes[i13] & 255] << 18) | (iArr[bytes[i13 + 1] & 255] << 12) | (iArr[bytes[i13 + 2] & 255] << 6) | iArr[bytes[i18] & 255];
                    if (i20 >= 0) {
                        bArr[i15] = (byte) (i20 >> 16);
                        int DataModel_i21 = i15 + 2;
                        bArr[i15 + 1] = (byte) (i20 >> 8);
                        i15 += 3;
                        bArr[DataModel_i21] = (byte) i20;
                        Ads_i8 = i17;
                        i13 = i19;
                        UI_i9 = -2;
                        i12 = -8;
                    }
                }
            } else {
                i6 = 8;
            }
            int i22 = bytes[i13] & 255;
            int i23 = iArr[i22];
            if (i23 >= 0) {
                c = '=';
                i13++;
                i14 = (i14 << 6) | i23;
                int i24 = i16 + 6;
                if (i24 >= 0) {
                    bArr[i15] = (byte) (i14 >>> i24);
                    i14 &= (i17 << i24) - 1;
                    i16 -= 2;
                    Ads_i8 = i17;
                    i15++;
                } else {
                    Ads_i8 = i17;
                    i16 = i24;
                }
            } else if (i23 != -2) {
                c = '=';
                if (!Ads_z) {
                    char c2 = (char) i22;
                    EffectDef_ahYTF0COw.u7AVZt5(i6);
                    String num = Integer.toString(i22, i6);
                    num.getClass();
                    throw new IllegalArgumentException("Invalid symbol '" + c2 + "'(" + num + ") at index " + i13);
                }
                i13++;
                Ads_i8 = i17;
            } else {
                if (i16 == -8) {
                    Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i13, "Redundant pad character at index "));
                    return null;
                }
                if (i16 != -6) {
                    if (i16 == -4) {
                        int i25 = i13 + 1;
                        if (Ads_z) {
                            while (i25 < length2) {
                                if (RsCBe2.f6rOkeW[bytes[i25] & 255] != -1) {
                                    break;
                                }
                                i25++;
                            }
                        }
                        if (i25 == length2 || bytes[i25] != 61) {
                            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i25, "Missing one pad character at index "));
                            return null;
                        }
                        i13 = i25 + 1;
                        i5 = i17;
                        UI_i9 = -2;
                    } else if (i16 != -2) {
                        Analytics_xd5R7wH.UgSSdblux("Unreachable");
                        return null;
                    }
                }
                i13++;
                i5 = i17;
                UI_i9 = -2;
            }
            UI_i9 = -2;
            i12 = -8;
        }
    }
}
