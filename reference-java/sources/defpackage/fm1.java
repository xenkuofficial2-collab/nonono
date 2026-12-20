package defpackage;

import java.Ads_io.Closeable;
import java.Ads_io.EOFException;
import java.Ads_io.StringReader;
import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class fm1 implements Closeable {
    public final StringReader ADIKda;
    public long K9OlLG;
    public int[] O6GpiiET;
    public int VqSO4Lt;
    public int[] qLct9R1Ik;
    public String[] rGxYDgGQl;
    public final char[] AAWjF6fH = new char[1024];
    public int QVd7WzeM = 0;
    public int ETXmI = 0;
    public int yzolvGg = 0;
    public int LyrUgTu = 0;
    public int wZgCypW = 0;
    public int rj2oTU = 1;

    public fm1(StringReader stringReader) {
        int[] iArr = new int[32];
        this.qLct9R1Ik = iArr;
        iArr[0] = 6;
        this.rGxYDgGQl = new String[32];
        this.O6GpiiET = new int[32];
        this.ADIKda = stringReader;
    }

    public final void AAWjF6fH(int i) {
        int i2 = this.rj2oTU;
        if (i2 - 1 >= 1280) {
            String ezDzCv6 = ezDzCv6();
            throw new orx3nr(H6OWkXZ5h.rGxYDgGQl("Nesting limit 1280 reached", ezDzCv6, new StringBuilder(ezDzCv6.length() + 26)));
        }
        int[] iArr = this.qLct9R1Ik;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.qLct9R1Ik = Arrays.copyOf(iArr, i3);
            this.O6GpiiET = Arrays.copyOf(this.O6GpiiET, i3);
            this.rGxYDgGQl = (String[]) Arrays.copyOf(this.rGxYDgGQl, i3);
        }
        int[] iArr2 = this.qLct9R1Ik;
        int i4 = this.rj2oTU;
        this.rj2oTU = i4 + 1;
        iArr2[i4] = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0049, code lost:
    
        yzolvGg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x004c, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String ADIKda() {
        char[] cArr;
        String sb;
        int i = 0;
        int i2 = 0;
        StringBuilder sb2 = null;
        while (true) {
            int i3 = this.QVd7WzeM + i2;
            int i4 = this.ETXmI;
            cArr = this.AAWjF6fH;
            if (i3 < i4) {
                char c = cArr[i3];
                if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                    if (c != '#') {
                        if (c != ',') {
                            if (c != '/' && c != '=') {
                                if (c != '{' && c != '}' && c != ':') {
                                    if (c != ';') {
                                        switch (c) {
                                            case Token.RP /* 91 */:
                                            case ']':
                                                break;
                                            case Token.COMMA /* 92 */:
                                                break;
                                            default:
                                                i2++;
                                                continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (i2 >= 1024) {
                if (sb2 == null) {
                    sb2 = new StringBuilder(Math.max(i2, 16));
                }
                sb2.append(cArr, this.QVd7WzeM, i2);
                this.QVd7WzeM += i2;
                if (QVd7WzeM(1)) {
                    i2 = 0;
                }
            } else if (QVd7WzeM(i2 + 1)) {
            }
        }
        i = i2;
        int i5 = this.QVd7WzeM;
        if (sb2 == null) {
            sb = new String(cArr, i5, i);
        } else {
            sb2.append(cArr, i5, i);
            sb = sb2.toString();
        }
        this.QVd7WzeM += i;
        return sb;
    }

    public final int ETXmI(boolean Ads_z) {
        int i = this.QVd7WzeM;
        int i2 = this.ETXmI;
        while (true) {
            if (i == i2) {
                this.QVd7WzeM = i;
                if (!QVd7WzeM(1)) {
                    if (Ads_z) {
                        throw new EOFException("End Ads_of input".concat(ezDzCv6()));
                    }
                    return -1;
                }
                i = this.QVd7WzeM;
                i2 = this.ETXmI;
            }
            int i3 = i + 1;
            char c = this.AAWjF6fH[i];
            if (c == '\n') {
                this.yzolvGg++;
                this.LyrUgTu = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    if (c != '#') {
                        this.QVd7WzeM = i3;
                        return c;
                    }
                    this.QVd7WzeM = i3;
                    yzolvGg();
                    throw null;
                }
                this.QVd7WzeM = i3;
                if (i3 == i2) {
                    this.QVd7WzeM = i;
                    boolean QVd7WzeM = QVd7WzeM(2);
                    this.QVd7WzeM++;
                    if (!QVd7WzeM) {
                        return 47;
                    }
                }
                yzolvGg();
                throw null;
            }
            i = i3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0116, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r4 + r4, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0122, code lost:
    
        r1.append(r7, r3, r4);
        r11.QVd7WzeM = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ca, code lost:
    
        LyrUgTu("Malformed Unicode escape \\u".concat(new java.lang.String(r7, r11.QVd7WzeM, 4)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00da, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0112, code lost:
    
        r4 = r2 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0114, code lost:
    
        if (r1 != null) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String HFMOOd6dn(char c) {
        int i;
        StringBuilder sb = null;
        loop0: do {
            int i2 = this.QVd7WzeM;
            int i3 = this.ETXmI;
            int i4 = i2;
            while (true) {
                char[] cArr = this.AAWjF6fH;
                if (i2 >= i3) {
                    break;
                }
                int i5 = i2 + 1;
                char c2 = cArr[i2];
                if (c2 == c) {
                    int i6 = (i5 - i4) - 1;
                    this.QVd7WzeM = i5;
                    if (sb == null) {
                        return new String(cArr, i4, i6);
                    }
                    sb.append(cArr, i4, i6);
                    return sb.toString();
                }
                char c3 = '\n';
                if (c2 == '\\') {
                    int i7 = i5 - i4;
                    int Ads_i8 = i7 - 1;
                    this.QVd7WzeM = i5;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i7 + i7, 16));
                    }
                    sb.append(cArr, i4, Ads_i8);
                    if (this.QVd7WzeM == this.ETXmI && !QVd7WzeM(1)) {
                        LyrUgTu("Unterminated escape sequence");
                        throw null;
                    }
                    int UI_i9 = this.QVd7WzeM;
                    int i10 = UI_i9 + 1;
                    this.QVd7WzeM = i10;
                    char c4 = cArr[UI_i9];
                    if (c4 == '\n') {
                        this.yzolvGg++;
                        this.LyrUgTu = i10;
                    } else if (c4 != '\"' && c4 != '\'' && c4 != '/' && c4 != '\\') {
                        if (c4 == 'Ads_b') {
                            c3 = '\Ads_b';
                        } else if (c4 == 'f') {
                            c3 = '\f';
                        } else if (c4 != 'n') {
                            if (c4 == 'r') {
                                c3 = '\r';
                            } else if (c4 == 't') {
                                c3 = '\t';
                            } else {
                                if (c4 != 'u') {
                                    LyrUgTu("Invalid escape sequence");
                                    throw null;
                                }
                                if (UI_i9 + 5 > this.ETXmI && !QVd7WzeM(4)) {
                                    LyrUgTu("Unterminated escape sequence");
                                    throw null;
                                }
                                int i11 = this.QVd7WzeM;
                                int i12 = i11 + 4;
                                int i13 = 0;
                                while (i11 < i12) {
                                    int i14 = i13 << 4;
                                    char c5 = cArr[i11];
                                    if (c5 >= '0' && c5 <= '9') {
                                        i = c5 - '0';
                                    } else if (c5 >= 'a' && c5 <= 'f') {
                                        i = c5 - 'W';
                                    } else {
                                        if (c5 < 'A' || c5 > 'F') {
                                            break loop0;
                                        }
                                        i = c5 - '7';
                                    }
                                    i13 = i + i14;
                                    i11++;
                                }
                                this.QVd7WzeM += 4;
                                c3 = (char) i13;
                            }
                        }
                        sb.append(c3);
                        i4 = this.QVd7WzeM;
                        i3 = this.ETXmI;
                        i2 = i4;
                    }
                    c3 = c4;
                    sb.append(c3);
                    i4 = this.QVd7WzeM;
                    i3 = this.ETXmI;
                    i2 = i4;
                } else {
                    if (c2 == '\n') {
                        this.yzolvGg++;
                        this.LyrUgTu = i5;
                    }
                    i2 = i5;
                }
            }
        } while (QVd7WzeM(1));
        LyrUgTu("Unterminated string");
        throw null;
    }

    public final void LyrUgTu(String str) {
        String ezDzCv6 = ezDzCv6();
        throw new orx3nr(lwH0w.LyrUgTu(str, ezDzCv6, "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json", new StringBuilder(str.length() + ezDzCv6.length() + 79)));
    }

    public final boolean QVd7WzeM(int i) {
        int i2;
        int i3 = this.LyrUgTu;
        int i4 = this.QVd7WzeM;
        this.LyrUgTu = i3 - i4;
        int i5 = this.ETXmI;
        char[] cArr = this.AAWjF6fH;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.ETXmI = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.ETXmI = 0;
        }
        this.QVd7WzeM = 0;
        do {
            int i7 = this.ETXmI;
            int read = this.ADIKda.read(cArr, i7, 1024 - i7);
            if (read == -1) {
                return false;
            }
            i2 = this.ETXmI + read;
            this.ETXmI = i2;
            if (this.yzolvGg == 0 && this.LyrUgTu == 0 && i2 > 0 && cArr[0] == 65279) {
                this.QVd7WzeM++;
                this.LyrUgTu = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final boolean UgSSdblux(char c) {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case Token.RP /* 91 */:
                        case ']':
                            return false;
                        case Token.COMMA /* 92 */:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        yzolvGg();
        throw null;
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.wZgCypW = 0;
        this.qLct9R1Ik[0] = 8;
        this.rj2oTU = 1;
        this.ADIKda.close();
    }

    public final String ezDzCv6() {
        int i = this.yzolvGg + 1;
        int i2 = this.QVd7WzeM - this.LyrUgTu;
        StringBuilder sb = new StringBuilder("$");
        for (int i3 = 0; i3 < this.rj2oTU; i3++) {
            int i4 = this.qLct9R1Ik[i3];
            switch (i4) {
                case 1:
                case 2:
                    int i5 = this.O6GpiiET[i3];
                    sb.append('[');
                    sb.append(i5);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.rGxYDgGQl[i3];
                    if (str != null) {
                        sb.append(str);
                        break;
                    } else {
                        break;
                    }
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(H6OWkXZ5h.wZgCypW("Unknown scope value: ", i4, new StringBuilder(String.valueOf(i4).length() + 21)));
            }
        }
        int i6 = i2 + 1;
        String sb2 = sb.toString();
        int length = String.valueOf(i).length();
        int length2 = String.valueOf(i6).length();
        StringBuilder sb3 = new StringBuilder(sb2.length() + length2 + length + 17 + 6);
        cJndfciT.O6GpiiET(i, i6, " at line ", " column ", sb3);
        return H6OWkXZ5h.rGxYDgGQl(" path ", sb2, sb3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01b1, code lost:
    
        if (UgSSdblux(r13) == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01b4, code lost:
    
        if (r7 != 2) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01b6, code lost:
    
        if (r8 == 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01bc, code lost:
    
        if (r9 != Long.MIN_VALUE) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01be, code lost:
    
        if (EffectDef_r20 == 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c7, code lost:
    
        if (r9 != 0) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01c9, code lost:
    
        if (UI_r6 != 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01cf, code lost:
    
        r9 = -r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01d0, code lost:
    
        r26.K9OlLG = r9;
        r26.QVd7WzeM += r4;
        r7 = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01d9, code lost:
    
        r26.wZgCypW = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01cc, code lost:
    
        if (UI_r6 == 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c3, code lost:
    
        UI_r6 = EffectDef_r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c1, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01dc, code lost:
    
        if (r7 == 2) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01df, code lost:
    
        if (r7 == 4) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e2, code lost:
    
        if (r7 != 7) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e4, code lost:
    
        r26.VqSO4Lt = r4;
        r7 = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0221 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int f6rOkeW() {
        int ETXmI;
        String str;
        String str2;
        int i;
        int i2;
        char c;
        int i3;
        int i4;
        int[] iArr = this.qLct9R1Ik;
        int i5 = this.rj2oTU;
        int i6 = i5 - 1;
        int i7 = iArr[i6];
        int Ads_i8 = 3;
        int UI_i9 = 0;
        int i10 = 1;
        if (i7 == 1) {
            iArr[i6] = 2;
        } else {
            if (i7 != 2) {
                if (i7 == 3 || i7 == 5) {
                    iArr[i6] = 4;
                    if (i7 != 5 || (ETXmI = ETXmI(true)) == 44) {
                        int ETXmI2 = ETXmI(true);
                        if (ETXmI2 == 34) {
                            Ads_i8 = 13;
                        } else {
                            if (ETXmI2 == 39) {
                                yzolvGg();
                                throw null;
                            }
                            if (ETXmI2 != 125) {
                                yzolvGg();
                                throw null;
                            }
                            if (i7 == 5) {
                                LyrUgTu("Expected name");
                                throw null;
                            }
                        }
                    } else {
                        if (ETXmI == 59) {
                            yzolvGg();
                            throw null;
                        }
                        if (ETXmI != 125) {
                            LyrUgTu("Unterminated object");
                            throw null;
                        }
                    }
                    Ads_i8 = 2;
                } else if (i7 == 4) {
                    iArr[i6] = 5;
                    int ETXmI3 = ETXmI(true);
                    if (ETXmI3 != 58) {
                        if (ETXmI3 == 61) {
                            yzolvGg();
                            throw null;
                        }
                        LyrUgTu("Expected ':'");
                        throw null;
                    }
                } else if (i7 == 6) {
                    iArr[i5 - 1] = 7;
                } else if (i7 == 7) {
                    if (ETXmI(false) != -1) {
                        yzolvGg();
                        throw null;
                    }
                    Ads_i8 = 17;
                } else if (i7 == 8) {
                    Analytics_xd5R7wH.UgSSdblux("JsonReader Net_is closed");
                    return 0;
                }
                this.wZgCypW = Ads_i8;
                return Ads_i8;
            }
            int ETXmI4 = ETXmI(true);
            if (ETXmI4 != 44) {
                if (ETXmI4 == 59) {
                    yzolvGg();
                    throw null;
                }
                if (ETXmI4 != 93) {
                    LyrUgTu("Unterminated array");
                    throw null;
                }
                Ads_i8 = 4;
                this.wZgCypW = Ads_i8;
                return Ads_i8;
            }
        }
        int ETXmI5 = ETXmI(true);
        if (ETXmI5 != 34) {
            if (ETXmI5 == 39) {
                yzolvGg();
                throw null;
            }
            if (ETXmI5 != 44 && ETXmI5 != 59) {
                if (ETXmI5 != 91) {
                    if (ETXmI5 != 93) {
                        if (ETXmI5 != 123) {
                            int i11 = this.QVd7WzeM - 1;
                            this.QVd7WzeM = i11;
                            char[] cArr = this.AAWjF6fH;
                            char c2 = cArr[i11];
                            if (c2 == 't' || c2 == 'T') {
                                str = "TRUE";
                                str2 = "true";
                                i = 5;
                            } else if (c2 == 'f' || c2 == 'F') {
                                str = "FALSE";
                                str2 = "false";
                                i = 6;
                            } else if (c2 == 'n' || c2 == 'N') {
                                str = "NULL";
                                str2 = "null";
                                i = 7;
                            } else {
                                i = 0;
                                i2 = 0;
                                if (i == 0) {
                                    return i;
                                }
                                int i12 = this.QVd7WzeM;
                                int i13 = this.ETXmI;
                                int i14 = 1;
                                int i15 = i2;
                                int i16 = i15;
                                int i17 = i16;
                                long j = 0;
                                while (true) {
                                    if (i12 + i15 == i13) {
                                        if (i15 == 1024) {
                                            break;
                                        }
                                        if (!QVd7WzeM(i15 + 1)) {
                                            break;
                                        }
                                        i12 = this.QVd7WzeM;
                                        i13 = this.ETXmI;
                                    }
                                    char c3 = cArr[i12 + i15];
                                    if (c3 != '+') {
                                        if (c3 == 'E' || c3 == 'e') {
                                            if (i16 != 2 && i16 != 4) {
                                                break;
                                            }
                                            i16 = 5;
                                            i15++;
                                        } else if (c3 != '-') {
                                            if (c3 == '.') {
                                                if (i16 != 2) {
                                                    break;
                                                }
                                                i16 = 3;
                                                i15++;
                                            } else {
                                                if (c3 < '0' || c3 > '9') {
                                                    break;
                                                }
                                                if (i16 == 1 || i16 == 0) {
                                                    j = -(c3 - '0');
                                                    i16 = 2;
                                                } else if (i16 == 2) {
                                                    if (i14 == 0) {
                                                        i3 = i2;
                                                    } else {
                                                        if (j == 0) {
                                                            break;
                                                        }
                                                        i3 = 1;
                                                    }
                                                    long j2 = (10 * j) - (c3 - '0');
                                                    i14 = i3 & ((j > -922337203685477580L || (j == -922337203685477580L && j2 < -922337203685477580L)) ? 1 : i2);
                                                    j = j2;
                                                } else if (i16 == 3) {
                                                    i16 = 4;
                                                } else if (i16 == 5 || i16 == 6) {
                                                    i16 = 7;
                                                }
                                                i15++;
                                            }
                                        } else if (i16 == 0) {
                                            i16 = 1;
                                            i17 = 1;
                                            i15++;
                                        } else {
                                            if (i16 != 5) {
                                                break;
                                            }
                                            i16 = 6;
                                            i15++;
                                        }
                                        if (i4 == 0) {
                                            return i4;
                                        }
                                        if (UgSSdblux(cArr[this.QVd7WzeM])) {
                                            yzolvGg();
                                            throw null;
                                        }
                                        LyrUgTu("Expected value");
                                        throw null;
                                    }
                                    if (i16 != 5) {
                                        break;
                                    }
                                    i16 = 6;
                                    i15++;
                                }
                                i4 = i2;
                                if (i4 == 0) {
                                }
                            }
                            int i18 = 0;
                            while (true) {
                                int length = str2.length();
                                int i19 = this.QVd7WzeM;
                                i2 = UI_i9;
                                int i20 = this.ETXmI;
                                if (i18 < length) {
                                    if ((i19 + i18 >= i20 && !QVd7WzeM(i18 + 1)) || ((c = cArr[this.QVd7WzeM + i18]) != str2.charAt(i18) && c != str.charAt(i18))) {
                                        break;
                                    }
                                    i18++;
                                    UI_i9 = i2;
                                } else if ((i19 + length >= i20 && !QVd7WzeM(length + 1)) || !UgSSdblux(cArr[this.QVd7WzeM + length])) {
                                    this.QVd7WzeM += length;
                                    this.wZgCypW = i;
                                }
                            }
                            i = i2;
                            if (i == 0) {
                            }
                        } else {
                            Ads_i8 = 1;
                        }
                    } else if (i7 == 1) {
                        Ads_i8 = 4;
                    }
                }
            }
            if (i7 == 1 || i7 == 2) {
                yzolvGg();
                throw null;
            }
            LyrUgTu("Unexpected value");
            throw null;
        }
        Ads_i8 = 9;
        this.wZgCypW = Ads_i8;
        return Ads_i8;
    }

    public final IllegalStateException qLct9R1Ik(String str) {
        int ul9uLJUM = ul9uLJUM();
        String YjE2wtb2 = PoseTrack_qaKvrPKX.YjE2wtb2(ul9uLJUM());
        String ezDzCv6 = ezDzCv6();
        int efpUr = cJndfciT.efpUr(str.length() + 18, ezDzCv6.length(), YjE2wtb2);
        String concat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(ul9uLJUM == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb = new StringBuilder(concat.length() + efpUr + 5);
        x81uH1X.O6GpiiET(sb, "Expected ", str, " but was ", YjE2wtb2);
        return new IllegalStateException(lwH0w.LyrUgTu(ezDzCv6, "\nSee ", concat, sb));
    }

    public final String toString() {
        return fm1.class.getSimpleName().concat(ezDzCv6());
    }

    public final int ul9uLJUM() {
        int i = this.wZgCypW;
        if (i == 0) {
            i = f6rOkeW();
        }
        switch (i) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    public final String whjgU() {
        String str;
        int i = this.wZgCypW;
        if (i == 0) {
            i = f6rOkeW();
        }
        if (i == 10) {
            str = ADIKda();
        } else if (i == 8) {
            str = HFMOOd6dn('\'');
        } else if (i == 9) {
            str = HFMOOd6dn('\"');
        } else if (i == 11) {
            str = null;
        } else if (i == 15) {
            str = Long.toString(this.K9OlLG);
        } else {
            if (i != 16) {
                throw qLct9R1Ik("a string");
            }
            str = new String(this.AAWjF6fH, this.QVd7WzeM, this.VqSO4Lt);
            this.QVd7WzeM += this.VqSO4Lt;
        }
        this.wZgCypW = 0;
        int[] iArr = this.O6GpiiET;
        int i2 = this.rj2oTU - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public final void yzolvGg() {
        LyrUgTu("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }
}
