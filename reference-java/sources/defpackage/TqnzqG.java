package defpackage;

import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.util.Arrays;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.UintMap;

/* loaded from: classes2.dex */
public final class TqnzqG {
    public static final boolean JDp16;
    public static final int YjE2wtb2;
    public static final int wDcZsq;
    public int AAWjF6fH;
    public kk0SKb ETXmI;
    public int[] HFMOOd6dn;
    public int[] LjzdkTaiR;
    public short LyrUgTu;
    public final short O6GpiiET;
    public final I6KXN4LPd QVd7WzeM;
    public int UgSSdblux;
    public ObjArray efpUr;
    public int kYyJL6z;
    public YZzaZ[] l844Z;
    public int nccOKIk2y;
    public int pCMOplmOO;
    public final short rGxYDgGQl;
    public final short rj2oTU;
    public long[] u7AVZt5;
    public final String ul9uLJUM;
    public final short v1apS;
    public short wZgCypW;
    public short yzolvGg;
    public int[] f6rOkeW = null;
    public int whjgU = 0;
    public UintMap ezDzCv6 = null;
    public byte[] ADIKda = new byte[256];
    public final ObjArray K9OlLG = new ObjArray();
    public final ObjArray VqSO4Lt = new ObjArray();
    public final ObjArray qLct9R1Ik = new ObjArray();
    public char[] wG8XtF = new char[64];

    static {
        int i;
        byte[] bArr;
        InputStream inputStream = null;
        try {
            try {
                inputStream = TqnzqG.class.getResourceAsStream("ClassFileWriter.class");
                if (inputStream == null) {
                    inputStream = ClassLoader.getSystemResourceAsStream("org/mozilla/classfile/ClassFileWriter.class");
                }
                bArr = new byte[8];
                int i2 = 0;
                while (i2 < 8) {
                    int read = inputStream.read(bArr, i2, 8 - i2);
                    if (read < 0) {
                        throw new IOException();
                    }
                    i2 += read;
                }
                i = (bArr[4] << 8) | (bArr[5] & 255);
            } catch (IOException unused) {
                return;
            }
        } catch (Exception unused2) {
            i = 0;
        } catch (Throwable th) {
            th = th;
            i = 0;
        }
        try {
            int i3 = (bArr[7] & 255) | (bArr[6] << 8);
            wDcZsq = i;
            YjE2wtb2 = i3;
            JDp16 = i3 >= 50;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Exception unused3) {
            wDcZsq = i;
            YjE2wtb2 = 48;
            JDp16 = false;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th2) {
            th = th2;
            wDcZsq = i;
            YjE2wtb2 = 48;
            JDp16 = false;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    public TqnzqG(String str, String str2, String str3) {
        this.ul9uLJUM = str;
        I6KXN4LPd i6KXN4LPd = new I6KXN4LPd();
        i6KXN4LPd.whjgU = new UintMap();
        i6KXN4LPd.ezDzCv6 = new ObjToIntMap();
        i6KXN4LPd.ul9uLJUM = new ObjToIntMap();
        i6KXN4LPd.l844Z = new ObjToIntMap();
        i6KXN4LPd.UgSSdblux = new ObjToIntMap();
        new ObjToIntMap();
        i6KXN4LPd.ADIKda = new UintMap();
        i6KXN4LPd.AAWjF6fH = new UintMap();
        i6KXN4LPd.f6rOkeW = this;
        i6KXN4LPd.pCMOplmOO = 1;
        i6KXN4LPd.QVd7WzeM = new byte[256];
        i6KXN4LPd.HFMOOd6dn = 0;
        this.QVd7WzeM = i6KXN4LPd;
        this.rGxYDgGQl = i6KXN4LPd.f6rOkeW(str);
        this.O6GpiiET = i6KXN4LPd.f6rOkeW(str2);
        if (str3 != null) {
            this.v1apS = i6KXN4LPd.ezDzCv6(str3);
        }
        this.rj2oTU = (short) 33;
    }

    public static int BeCsUfuE(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
        return i2 + 4;
    }

    public static int DeqBrqJkz(int i) {
        if (i == 254 || i == 255) {
            return 0;
        }
        switch (i) {
            case 0:
            case Token.SHNE /* 47 */:
            case Token.BINDNAME /* 49 */:
            case Token.ASSIGN_BITXOR /* 95 */:
            case Token.IF /* 116 */:
            case Token.ELSE /* 117 */:
            case Token.SWITCH /* 118 */:
            case Token.CASE /* 119 */:
            case Token.EMPTY /* 132 */:
            case Token.LABEL /* 134 */:
            case Token.EXPR_RESULT /* 138 */:
            case Token.JSR /* 139 */:
            case Token.SETPROP_OP /* 143 */:
            case Token.LOCAL_BLOCK /* 145 */:
            case Token.SET_REF_OP /* 146 */:
            case Token.DOTDOT /* 147 */:
            case Token.METHOD /* 167 */:
            case Token.YIELD_STAR /* 169 */:
            case 177:
            case 178:
            case 179:
            case 184:
            case 186:
            case 188:
            case 189:
            case 190:
            case 192:
            case 193:
            case 196:
            case Context.VERSION_ES6 /* 200 */:
            case 202:
                return 0;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 12:
            case 13:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 23:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case Token.GETPROPNOWARN /* 34 */:
            case Token.SETPROP /* 35 */:
            case Token.GETELEM /* 36 */:
            case Token.SETELEM /* 37 */:
            case Token.NULL /* 42 */:
            case Token.THIS /* 43 */:
            case Token.FALSE /* 44 */:
            case 45:
            case Token.RC /* 89 */:
            case Token.LP /* 90 */:
            case Token.RP /* 91 */:
            case Token.BLOCK /* 133 */:
            case Token.TARGET /* 135 */:
            case 140:
            case Token.TYPEOFNAME /* 141 */:
            case Token.ARROW /* 168 */:
            case 187:
            case 197:
            case 201:
                return 1;
            case 9:
            case 10:
            case 14:
            case 15:
            case 20:
            case 22:
            case 24:
            case Token.NEW /* 30 */:
            case Token.DELPROP /* 31 */:
            case 32:
            case Token.GETPROP /* 33 */:
            case Token.CALL /* 38 */:
            case Token.NAME /* 39 */:
            case Token.NUMBER /* 40 */:
            case Token.STRING /* 41 */:
            case Token.COMMA /* 92 */:
            case 93:
            case Token.ASSIGN_BITOR /* 94 */:
                return 2;
            case Token.SHEQ /* 46 */:
            case Token.REGEXP /* 48 */:
            case Token.THROW /* 50 */:
            case Token.RETHROW /* 51 */:
            case Token.IN /* 52 */:
            case Token.INSTANCEOF /* 53 */:
            case Token.LOCAL_LOAD /* 54 */:
            case Token.SETVAR /* 56 */:
            case Token.ENUM_INIT_KEYS /* 58 */:
            case Token.ENUM_INIT_VALUES /* 59 */:
            case Token.ENUM_INIT_ARRAY /* 60 */:
            case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
            case Token.ENUM_NEXT /* 62 */:
            case Token.OBJECTLIT /* 67 */:
            case Token.GET_REF /* 68 */:
            case Token.SET_REF /* 69 */:
            case Token.DEL_REF /* 70 */:
            case Token.EXP /* 75 */:
            case Token.DEFAULTNAMESPACE /* 76 */:
            case Token.ESCXMLATTR /* 77 */:
            case Token.ESCXMLTEXT /* 78 */:
            case Token.RB /* 87 */:
            case Token.ASSIGN_BITAND /* 96 */:
            case Token.ASSIGN_RSH /* 98 */:
            case 100:
            case Token.ASSIGN_MUL /* 102 */:
            case Token.ASSIGN_MOD /* 104 */:
            case Token.HOOK /* 106 */:
            case Token.OR /* 108 */:
            case 110:
            case Token.DOT /* 112 */:
            case Token.EXPORT /* 114 */:
            case 120:
            case Token.WHILE /* 121 */:
            case Token.DO /* 122 */:
            case Token.FOR /* 123 */:
            case Token.BREAK /* 124 */:
            case Token.CONTINUE /* 125 */:
            case Token.VAR /* 126 */:
            case Token.CATCH /* 128 */:
            case 130:
            case Token.LOOP /* 136 */:
            case Token.EXPR_VOID /* 137 */:
            case Token.USE_STACK /* 142 */:
            case Token.SETELEM_OP /* 144 */:
            case Token.XML /* 149 */:
            case 150:
            case Token.TO_OBJECT /* 153 */:
            case Token.TO_DOUBLE /* 154 */:
            case Token.GET /* 155 */:
            case Token.SET /* 156 */:
            case Token.LET /* 157 */:
            case Token.CONST /* 158 */:
            case 170:
            case Token.TEMPLATE_CHARS /* 171 */:
            case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
            case 174:
            case 176:
            case Context.VERSION_1_8 /* 180 */:
            case 181:
            case 182:
            case 183:
            case 185:
            case 191:
            case 194:
            case 195:
            case 198:
            case 199:
                return -1;
            case Token.GETVAR /* 55 */:
            case Token.CATCH_SCOPE /* 57 */:
            case Token.ENUM_ID /* 63 */:
            case Token.THISFN /* 64 */:
            case Token.RETURN_RESULT /* 65 */:
            case Token.ARRAYLIT /* 66 */:
            case Token.REF_CALL /* 71 */:
            case Token.REF_SPECIAL /* 72 */:
            case Token.YIELD /* 73 */:
            case Token.STRICT_SETNAME /* 74 */:
            case Token.LC /* 88 */:
            case Token.ASSIGN_LSH /* 97 */:
            case Token.ASSIGN_URSH /* 99 */:
            case Token.ASSIGN_SUB /* 101 */:
            case Token.ASSIGN_DIV /* 103 */:
            case 105:
            case Token.COLON /* 107 */:
            case Token.AND /* 109 */:
            case Token.DEC /* 111 */:
            case Token.FUNCTION /* 113 */:
            case Token.IMPORT /* 115 */:
            case Token.WITH /* 127 */:
            case Token.FINALLY /* 129 */:
            case Token.RESERVED /* 131 */:
            case Token.SETCONST /* 159 */:
            case 160:
            case Token.ARRAYCOMP /* 161 */:
            case Token.LETEXPR /* 162 */:
            case Token.WITHEXPR /* 163 */:
            case Token.DEBUGGER /* 164 */:
            case Token.COMMENT /* 165 */:
            case Token.GENEXPR /* 166 */:
            case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
            case 175:
                return -2;
            case Token.REF_MEMBER /* 79 */:
            case Token.REF_NAME /* 81 */:
            case 83:
            case Token.TRY /* 84 */:
            case Token.SEMI /* 85 */:
            case Token.LB /* 86 */:
            case Token.COLONCOLON /* 148 */:
            case Token.XMLATTR /* 151 */:
            case Token.XMLEND /* 152 */:
                return -3;
            case Token.REF_NS_MEMBER /* 80 */:
            case Token.REF_NS_NAME /* 82 */:
                return -4;
            default:
                Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Bad opcode: "));
                return 0;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:68:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int HyZdy(String str) {
        int i;
        boolean Ads_z;
        boolean z2;
        int length = str.length();
        int lastIndexOf = str.lastIndexOf(41);
        if (3 <= length && str.charAt(0) == '(') {
            boolean z3 = true;
            if (1 <= lastIndexOf && (i = lastIndexOf + 1) < length) {
                int i2 = 1;
                int i3 = 0;
                int i4 = 0;
                while (i2 != lastIndexOf) {
                    char charAt = str.charAt(i2);
                    if (charAt != 'F') {
                        if (charAt != 'L') {
                            if (charAt != 'S' && charAt != 'I') {
                                if (charAt != 'J') {
                                    if (charAt != 'Z') {
                                        if (charAt != '[') {
                                            switch (charAt) {
                                            }
                                            if (Ads_z) {
                                                char charAt2 = str.charAt(i);
                                                if (charAt2 != 'F' && charAt2 != 'L' && charAt2 != 'S') {
                                                    if (charAt2 != 'V') {
                                                        if (charAt2 != 'I') {
                                                            if (charAt2 != 'J') {
                                                                if (charAt2 != 'Z' && charAt2 != '[') {
                                                                    switch (charAt2) {
                                                                        case Token.GET_REF /* 68 */:
                                                                            break;
                                                                        case Token.ARRAYLIT /* 66 */:
                                                                        case Token.OBJECTLIT /* 67 */:
                                                                            break;
                                                                        default:
                                                                            Ads_z = false;
                                                                            break;
                                                                    }
                                                                }
                                                            }
                                                            i3++;
                                                        }
                                                    }
                                                    if (Ads_z) {
                                                        return (i4 << 16) | (65535 & i3);
                                                    }
                                                }
                                                i3++;
                                                if (Ads_z) {
                                                }
                                            }
                                        } else {
                                            i2++;
                                            char charAt3 = str.charAt(i2);
                                            while (charAt3 == '[') {
                                                i2++;
                                                charAt3 = str.charAt(i2);
                                            }
                                            if (charAt3 != 'F') {
                                                if (charAt3 != 'L') {
                                                    if (charAt3 != 'S' && charAt3 != 'Z' && charAt3 != 'I' && charAt3 != 'J') {
                                                        switch (charAt3) {
                                                        }
                                                    }
                                                }
                                            }
                                            i3--;
                                            i4++;
                                            i2++;
                                            continue;
                                        }
                                        Ads_z = false;
                                        if (Ads_z) {
                                        }
                                    }
                                }
                                i3--;
                            }
                        }
                        i3--;
                        i4++;
                        z2 = z3;
                        int indexOf = str.indexOf(59, i2 + 1);
                        if (i2 + 2 <= indexOf && indexOf < lastIndexOf) {
                            i2 = indexOf + 1;
                            z3 = z2;
                        }
                        Ads_z = false;
                        if (Ads_z) {
                        }
                    }
                    z2 = z3;
                    i3--;
                    i4++;
                    i2++;
                    z3 = z2;
                }
                Ads_z = z3;
                if (Ads_z) {
                }
            }
        }
        Analytics_hLre3N.wZgCypW("Bad parameter signature: ".concat(str));
        return 0;
    }

    public static int IexGxNR(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
        return i2 + 2;
    }

    public static String YjE2wtb2(String str) {
        char charAt = str.charAt(0);
        if (charAt == 'F') {
            return str;
        }
        if (charAt == 'L') {
            return str.substring(1, str.length() - 1);
        }
        if (charAt == 'S' || charAt == 'V' || charAt == 'I' || charAt == 'J' || charAt == 'Z' || charAt == '[') {
            return str;
        }
        switch (charAt) {
            case Token.ARRAYLIT /* 66 */:
            case Token.OBJECTLIT /* 67 */:
            case Token.GET_REF /* 68 */:
                return str;
            default:
                Analytics_hLre3N.wZgCypW("bad descriptor:".concat(str));
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] f6rOkeW(TqnzqG tqnzqG) {
        int i;
        int[] iArr = new int[tqnzqG.wZgCypW];
        kk0SKb kk0skb = tqnzqG.ETXmI;
        if ((kk0skb.l844Z & 8) == 0) {
            if ("<init>".equals(kk0skb.f6rOkeW)) {
                iArr[0] = 6;
            } else {
                iArr[0] = PoseTrack_hIZMnwM.HFMOOd6dn(tqnzqG.rGxYDgGQl);
            }
            i = 1;
        } else {
            i = 0;
        }
        String str = tqnzqG.ETXmI.whjgU;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(41);
        if (indexOf != 0 || indexOf2 < 0) {
            Analytics_hLre3N.wZgCypW("bad method type");
            return null;
        }
        int i2 = indexOf + 1;
        StringBuilder sb = new StringBuilder();
        while (i2 < indexOf2) {
            char charAt = str.charAt(i2);
            if (charAt != 'F') {
                if (charAt == 'L') {
                    int indexOf3 = str.indexOf(59, i2) + 1;
                    sb.append(str.substring(i2, indexOf3));
                    i2 = indexOf3;
                } else if (charAt != 'S' && charAt != 'I' && charAt != 'J' && charAt != 'Z') {
                    if (charAt != '[') {
                        switch (charAt) {
                        }
                    } else {
                        sb.append('[');
                        i2++;
                    }
                }
                int K9OlLG = PoseTrack_hIZMnwM.K9OlLG(YjE2wtb2(sb.toString()), tqnzqG.QVd7WzeM);
                int i3 = i + 1;
                iArr[i] = K9OlLG;
                i = !PoseTrack_hIZMnwM.rj2oTU(K9OlLG) ? i + 2 : i3;
                sb.setLength(0);
            }
            sb.append(str.charAt(i2));
            i2++;
            int K9OlLG2 = PoseTrack_hIZMnwM.K9OlLG(YjE2wtb2(sb.toString()), tqnzqG.QVd7WzeM);
            int i32 = i + 1;
            iArr[i] = K9OlLG2;
            if (!PoseTrack_hIZMnwM.rj2oTU(K9OlLG2)) {
            }
            sb.setLength(0);
        }
        return iArr;
    }

    public static void wG8XtF(int i) {
        throw new IllegalStateException(i < 0 ? lwH0w.pCMOplmOO(i, "Stack underflow: ") : lwH0w.pCMOplmOO(i, "Too big stack: "));
    }

    public final void AAWjF6fH(String str, int i, int i2, int i3) {
        if ((i & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            Analytics_hLre3N.wZgCypW("Bad startLabel");
            return;
        }
        if ((i2 & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            Analytics_hLre3N.wZgCypW("Bad endLabel");
            return;
        }
        if ((i3 & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
            Analytics_hLre3N.wZgCypW("Bad handlerLabel");
            return;
        }
        short f6rOkeW = str == null ? (short) 0 : this.QVd7WzeM.f6rOkeW(str);
        YZzaZ yZzaZ = new YZzaZ();
        yZzaZ.f6rOkeW = i;
        yZzaZ.whjgU = i2;
        yZzaZ.ezDzCv6 = i3;
        yZzaZ.ul9uLJUM = f6rOkeW;
        int i4 = this.UgSSdblux;
        if (i4 == 0) {
            this.l844Z = new YZzaZ[4];
        } else {
            YZzaZ[] yZzaZArr = this.l844Z;
            if (i4 == yZzaZArr.length) {
                YZzaZ[] yZzaZArr2 = new YZzaZ[i4 * 2];
                System.arraycopy(yZzaZArr, 0, yZzaZArr2, 0, i4);
                this.l844Z = yZzaZArr2;
            }
        }
        this.l844Z[i4] = yZzaZ;
        this.UgSSdblux = i4 + 1;
    }

    public final void ADIKda(int i) {
        NypfFTf(38, 24, i);
    }

    public final void ETXmI(int i) {
        NypfFTf(26, 21, i);
    }

    public final void HFMOOd6dn(int i) {
        NypfFTf(42, 25, i);
    }

    public final void JDp16(int i) {
        if (i >= 0) {
            Analytics_hLre3N.wZgCypW("Bad label, Ads_no biscuit");
            return;
        }
        int i2 = i & Integer.MAX_VALUE;
        if (i2 > this.kYyJL6z) {
            Analytics_hLre3N.wZgCypW("Bad label");
            return;
        }
        int[] iArr = this.LjzdkTaiR;
        if (iArr[i2] == -1) {
            iArr[i2] = this.AAWjF6fH;
        } else {
            Analytics_xd5R7wH.UgSSdblux("Can only mark label once");
        }
    }

    public final void K9OlLG(String str) {
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        int ezDzCv6 = i6KXN4LPd.ezDzCv6(str) & 65535;
        UintMap uintMap = i6KXN4LPd.whjgU;
        int i = uintMap.getInt(ezDzCv6, -1);
        if (i == -1) {
            i = i6KXN4LPd.pCMOplmOO;
            i6KXN4LPd.pCMOplmOO = i + 1;
            i6KXN4LPd.ul9uLJUM(3);
            byte[] bArr = i6KXN4LPd.QVd7WzeM;
            int i2 = i6KXN4LPd.HFMOOd6dn;
            int i3 = i2 + 1;
            i6KXN4LPd.HFMOOd6dn = i3;
            bArr[i2] = 8;
            i6KXN4LPd.HFMOOd6dn = IexGxNR(bArr, ezDzCv6, i3);
            uintMap.put(ezDzCv6, i);
        }
        i6KXN4LPd.AAWjF6fH.put(i, 8);
        ul9uLJUM(18, i);
    }

    public final void LjzdkTaiR(int i) {
        if (JDp16) {
            int[] iArr = this.f6rOkeW;
            if (iArr == null) {
                this.f6rOkeW = new int[4];
            } else {
                int length = iArr.length;
                int i2 = this.whjgU;
                if (length == i2) {
                    int[] iArr2 = new int[i2 * 2];
                    System.arraycopy(iArr, 0, iArr2, 0, i2);
                    this.f6rOkeW = iArr2;
                }
            }
            int[] iArr3 = this.f6rOkeW;
            int i3 = this.whjgU;
            this.whjgU = i3 + 1;
            iArr3[i3] = i;
        }
    }

    public final void LyrUgTu(short s) {
        if (this.ETXmI == null) {
            Analytics_hLre3N.wZgCypW("No method to stop");
            return;
        }
        int i = this.pCMOplmOO;
        if (i == 0) {
            this.HFMOOd6dn = new int[16];
        } else {
            int[] iArr = this.HFMOOd6dn;
            if (i == iArr.length) {
                int[] iArr2 = new int[i * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                this.HFMOOd6dn = iArr2;
            }
        }
        this.HFMOOd6dn[i] = (this.AAWjF6fH << 16) + s;
        this.pCMOplmOO = i + 1;
    }

    public final void NypfFTf(int i, int i2, int i3) {
        if (i3 == 0) {
            ezDzCv6(i);
            return;
        }
        if (i3 == 1) {
            ezDzCv6(i + 1);
            return;
        }
        if (i3 == 2) {
            ezDzCv6(i + 2);
        } else if (i3 != 3) {
            ul9uLJUM(i2, i3);
        } else {
            ezDzCv6(i + 3);
        }
    }

    public final void Nz1TwXGk(int i) {
        LjzdkTaiR(this.AAWjF6fH);
        this.ezDzCv6.put(this.AAWjF6fH, i);
        jFnKp(i, -1, this.AAWjF6fH);
    }

    public final void O6GpiiET(boolean Ads_z) {
        ezDzCv6(Ads_z ? 4 : 3);
    }

    public final void QVd7WzeM(String str, String str2, short s) {
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        short ezDzCv6 = i6KXN4LPd.ezDzCv6(str);
        short ezDzCv62 = i6KXN4LPd.ezDzCv6(str2);
        IeQVN1wV ieQVN1wV = new IeQVN1wV();
        ieQVN1wV.f6rOkeW = ezDzCv6;
        ieQVN1wV.whjgU = ezDzCv62;
        ieQVN1wV.ezDzCv6 = s;
        this.VqSO4Lt.add(ieQVN1wV);
    }

    public final void UgSSdblux(String str, String str2, int i, String str3) {
        int i2;
        int DeqBrqJkz = DeqBrqJkz(i) + this.yzolvGg;
        char charAt = str3.charAt(0);
        int i3 = (charAt == 'J' || charAt == 'D') ? 2 : 1;
        switch (i) {
            case 178:
            case Context.VERSION_1_8 /* 180 */:
                i2 = DeqBrqJkz + i3;
                break;
            case 179:
            case 181:
                i2 = DeqBrqJkz - i3;
                break;
            default:
                Analytics_hLre3N.wZgCypW("bad opcode for field reference");
                return;
        }
        if (i2 < 0 || 32767 < i2) {
            wG8XtF(i2);
            throw null;
        }
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        i6KXN4LPd.getClass();
        F7gJZig f7gJZig = new F7gJZig(str, str2, str3);
        ObjToIntMap objToIntMap = i6KXN4LPd.ul9uLJUM;
        int i4 = objToIntMap.get(f7gJZig, -1);
        if (i4 == -1) {
            short whjgU = i6KXN4LPd.whjgU(str2, str3);
            short f6rOkeW = i6KXN4LPd.f6rOkeW(str);
            i6KXN4LPd.ul9uLJUM(5);
            byte[] bArr = i6KXN4LPd.QVd7WzeM;
            int i5 = i6KXN4LPd.HFMOOd6dn;
            int i6 = i5 + 1;
            i6KXN4LPd.HFMOOd6dn = i6;
            bArr[i5] = 9;
            int IexGxNR = IexGxNR(bArr, f6rOkeW, i6);
            i6KXN4LPd.HFMOOd6dn = IexGxNR;
            i6KXN4LPd.HFMOOd6dn = IexGxNR(i6KXN4LPd.QVd7WzeM, whjgU, IexGxNR);
            i4 = i6KXN4LPd.pCMOplmOO;
            i6KXN4LPd.pCMOplmOO = i4 + 1;
            objToIntMap.put(f7gJZig, i4);
        }
        i6KXN4LPd.ADIKda.put(i4, f7gJZig);
        i6KXN4LPd.AAWjF6fH.put(i4, 9);
        u7AVZt5(i);
        nccOKIk2y((short) i4);
        short s = (short) i2;
        this.yzolvGg = s;
        if (i2 > this.LyrUgTu) {
            this.LyrUgTu = s;
        }
    }

    public final void VqSO4Lt() {
        ezDzCv6(42);
    }

    public final void efpUr() {
        int i = this.yzolvGg - 1;
        if (i < 0 || 32767 < i) {
            wG8XtF(i);
            throw null;
        }
        short s = (short) i;
        this.yzolvGg = s;
        if (i > this.LyrUgTu) {
            this.LyrUgTu = s;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6(int i) {
        if (i != 254 && i != 255) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 26:
                case 27:
                case 28:
                case 29:
                case Token.NEW /* 30 */:
                case Token.DELPROP /* 31 */:
                case 32:
                case Token.GETPROP /* 33 */:
                case Token.GETPROPNOWARN /* 34 */:
                case Token.SETPROP /* 35 */:
                case Token.GETELEM /* 36 */:
                case Token.SETELEM /* 37 */:
                case Token.CALL /* 38 */:
                case Token.NAME /* 39 */:
                case Token.NUMBER /* 40 */:
                case Token.STRING /* 41 */:
                case Token.NULL /* 42 */:
                case Token.THIS /* 43 */:
                case Token.FALSE /* 44 */:
                case 45:
                case Token.SHEQ /* 46 */:
                case Token.SHNE /* 47 */:
                case Token.REGEXP /* 48 */:
                case Token.BINDNAME /* 49 */:
                case Token.THROW /* 50 */:
                case Token.RETHROW /* 51 */:
                case Token.IN /* 52 */:
                case Token.INSTANCEOF /* 53 */:
                case Token.ENUM_INIT_VALUES /* 59 */:
                case Token.ENUM_INIT_ARRAY /* 60 */:
                case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                case Token.ENUM_NEXT /* 62 */:
                case Token.ENUM_ID /* 63 */:
                case Token.THISFN /* 64 */:
                case Token.RETURN_RESULT /* 65 */:
                case Token.ARRAYLIT /* 66 */:
                case Token.OBJECTLIT /* 67 */:
                case Token.GET_REF /* 68 */:
                case Token.SET_REF /* 69 */:
                case Token.DEL_REF /* 70 */:
                case Token.REF_CALL /* 71 */:
                case Token.REF_SPECIAL /* 72 */:
                case Token.YIELD /* 73 */:
                case Token.STRICT_SETNAME /* 74 */:
                case Token.EXP /* 75 */:
                case Token.DEFAULTNAMESPACE /* 76 */:
                case Token.ESCXMLATTR /* 77 */:
                case Token.ESCXMLTEXT /* 78 */:
                case Token.REF_MEMBER /* 79 */:
                case Token.REF_NS_MEMBER /* 80 */:
                case Token.REF_NAME /* 81 */:
                case Token.REF_NS_NAME /* 82 */:
                case 83:
                case Token.TRY /* 84 */:
                case Token.SEMI /* 85 */:
                case Token.LB /* 86 */:
                case Token.RB /* 87 */:
                case Token.LC /* 88 */:
                case Token.RC /* 89 */:
                case Token.LP /* 90 */:
                case Token.RP /* 91 */:
                case Token.COMMA /* 92 */:
                case 93:
                case Token.ASSIGN_BITOR /* 94 */:
                case Token.ASSIGN_BITXOR /* 95 */:
                case Token.ASSIGN_BITAND /* 96 */:
                case Token.ASSIGN_LSH /* 97 */:
                case Token.ASSIGN_RSH /* 98 */:
                case Token.ASSIGN_URSH /* 99 */:
                case 100:
                case Token.ASSIGN_SUB /* 101 */:
                case Token.ASSIGN_MUL /* 102 */:
                case Token.ASSIGN_DIV /* 103 */:
                case Token.ASSIGN_MOD /* 104 */:
                case 105:
                case Token.HOOK /* 106 */:
                case Token.COLON /* 107 */:
                case Token.OR /* 108 */:
                case Token.AND /* 109 */:
                case 110:
                case Token.DEC /* 111 */:
                case Token.DOT /* 112 */:
                case Token.FUNCTION /* 113 */:
                case Token.EXPORT /* 114 */:
                case Token.IMPORT /* 115 */:
                case Token.IF /* 116 */:
                case Token.ELSE /* 117 */:
                case Token.SWITCH /* 118 */:
                case Token.CASE /* 119 */:
                case 120:
                case Token.WHILE /* 121 */:
                case Token.DO /* 122 */:
                case Token.FOR /* 123 */:
                case Token.BREAK /* 124 */:
                case Token.CONTINUE /* 125 */:
                case Token.VAR /* 126 */:
                case Token.WITH /* 127 */:
                case Token.CATCH /* 128 */:
                case Token.FINALLY /* 129 */:
                case 130:
                case Token.RESERVED /* 131 */:
                case Token.BLOCK /* 133 */:
                case Token.LABEL /* 134 */:
                case Token.TARGET /* 135 */:
                case Token.LOOP /* 136 */:
                case Token.EXPR_VOID /* 137 */:
                case Token.EXPR_RESULT /* 138 */:
                case Token.JSR /* 139 */:
                case 140:
                case Token.TYPEOFNAME /* 141 */:
                case Token.USE_STACK /* 142 */:
                case Token.SETPROP_OP /* 143 */:
                case Token.SETELEM_OP /* 144 */:
                case Token.LOCAL_BLOCK /* 145 */:
                case Token.SET_REF_OP /* 146 */:
                case Token.DOTDOT /* 147 */:
                case Token.COLONCOLON /* 148 */:
                case Token.XML /* 149 */:
                case 150:
                case Token.XMLATTR /* 151 */:
                case Token.XMLEND /* 152 */:
                case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
                case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
                case 174:
                case 175:
                case 176:
                case 177:
                    break;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case Token.LOCAL_LOAD /* 54 */:
                case Token.GETVAR /* 55 */:
                case Token.SETVAR /* 56 */:
                case Token.CATCH_SCOPE /* 57 */:
                case Token.ENUM_INIT_KEYS /* 58 */:
                case Token.EMPTY /* 132 */:
                case Token.TO_OBJECT /* 153 */:
                case Token.TO_DOUBLE /* 154 */:
                case Token.GET /* 155 */:
                case Token.SET /* 156 */:
                case Token.LET /* 157 */:
                case Token.CONST /* 158 */:
                case Token.SETCONST /* 159 */:
                case 160:
                case Token.ARRAYCOMP /* 161 */:
                case Token.LETEXPR /* 162 */:
                case Token.WITHEXPR /* 163 */:
                case Token.DEBUGGER /* 164 */:
                case Token.COMMENT /* 165 */:
                case Token.GENEXPR /* 166 */:
                case Token.METHOD /* 167 */:
                case Token.ARROW /* 168 */:
                case Token.YIELD_STAR /* 169 */:
                case 170:
                case Token.TEMPLATE_CHARS /* 171 */:
                case 178:
                case 179:
                case Context.VERSION_1_8 /* 180 */:
                case 181:
                case 182:
                case 183:
                case 184:
                case 185:
                    Analytics_hLre3N.wZgCypW("Unexpected operands");
                    return;
                default:
                    switch (i) {
                        case 187:
                        case 188:
                        case 189:
                        case 192:
                        case 193:
                        case 197:
                        case 198:
                        case 199:
                        case Context.VERSION_ES6 /* 200 */:
                        case 201:
                            break;
                        case 190:
                        case 191:
                        case 194:
                        case 195:
                        case 196:
                        case 202:
                            break;
                        default:
                            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Bad opcode: "));
                            return;
                    }
            }
        }
        int DeqBrqJkz = DeqBrqJkz(i) + this.yzolvGg;
        if (DeqBrqJkz < 0 || 32767 < DeqBrqJkz) {
            wG8XtF(DeqBrqJkz);
            throw null;
        }
        u7AVZt5(i);
        short s = (short) DeqBrqJkz;
        this.yzolvGg = s;
        if (DeqBrqJkz > this.LyrUgTu) {
            this.LyrUgTu = s;
        }
        if (i == 191) {
            LjzdkTaiR(this.AAWjF6fH);
        }
    }

    public final void j8bBm6Bc(int i, int i2, int i3) {
        if (i3 < 0 || i3 > this.LyrUgTu) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i3, "Bad stack index: "));
            return;
        }
        this.yzolvGg = (short) i3;
        LjzdkTaiR(this.AAWjF6fH);
        this.ezDzCv6.put(this.AAWjF6fH, i);
        jFnKp(i, i2, this.AAWjF6fH);
    }

    public final void jFnKp(int i, int i2, int i3) {
        int i4;
        if (i3 < 0 || (i4 = this.AAWjF6fH) < i3) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i3, "Bad jump target: "));
            return;
        }
        if (i2 < -1) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "Bad case index: "));
            return;
        }
        int i5 = (~i) & 3;
        int u7AVZt5 = i2 < 0 ? i + 1 + i5 : x81uH1X.u7AVZt5(i2, 3, 4, i + 1 + i5);
        if (i < 0 || ((i4 - 16) - i5) - 1 < i) {
            Analytics_hLre3N.wZgCypW(v9PYFr2V.HFMOOd6dn(i, " Net_is outside a possible range Ads_of tableswitch in already generated code"));
            return;
        }
        byte[] bArr = this.ADIKda;
        if ((bArr[i] & 255) != 170) {
            Analytics_hLre3N.wZgCypW(v9PYFr2V.HFMOOd6dn(i, " Net_is not offset Ads_of tableswitch statement"));
        } else {
            if (u7AVZt5 < 0 || i4 < u7AVZt5 + 4) {
                throw new n7zOQLxI(lwH0w.pCMOplmOO(i2, "Too big case index: "));
            }
            BeCsUfuE(bArr, i3 - i, u7AVZt5);
        }
    }

    public final int kYyJL6z(int i, int i2) {
        byte[] bArr;
        if (i > i2) {
            throw new n7zOQLxI("Bad bounds: " + i + ' ' + i2);
        }
        int DeqBrqJkz = DeqBrqJkz(170) + this.yzolvGg;
        if (DeqBrqJkz < 0 || 32767 < DeqBrqJkz) {
            wG8XtF(DeqBrqJkz);
            throw null;
        }
        int i3 = (~this.AAWjF6fH) & 3;
        int v1apS = v1apS((((i2 - i) + 4) * 4) + i3 + 1);
        int i4 = v1apS + 1;
        this.ADIKda[v1apS] = -86;
        while (true) {
            bArr = this.ADIKda;
            if (i3 == 0) {
                break;
            }
            bArr[i4] = 0;
            i3--;
            i4++;
        }
        BeCsUfuE(this.ADIKda, i2, BeCsUfuE(bArr, i, i4 + 4));
        short s = (short) DeqBrqJkz;
        this.yzolvGg = s;
        if (DeqBrqJkz > this.LyrUgTu) {
            this.LyrUgTu = s;
        }
        return v1apS;
    }

    public final void l844Z(int i, String str) {
        int DeqBrqJkz = DeqBrqJkz(i) + this.yzolvGg;
        if (DeqBrqJkz < 0 || 32767 < DeqBrqJkz) {
            wG8XtF(DeqBrqJkz);
            throw null;
        }
        if (i != 187 && i != 189 && i != 192 && i != 193) {
            Analytics_hLre3N.wZgCypW("bad opcode for class reference");
            return;
        }
        short f6rOkeW = this.QVd7WzeM.f6rOkeW(str);
        u7AVZt5(i);
        nccOKIk2y(f6rOkeW);
        short s = (short) DeqBrqJkz;
        this.yzolvGg = s;
        if (DeqBrqJkz > this.LyrUgTu) {
            this.LyrUgTu = s;
        }
    }

    public final void lfEweIeJ(int i, int i2) {
        LjzdkTaiR(this.AAWjF6fH);
        this.ezDzCv6.put(this.AAWjF6fH, i);
        jFnKp(i, i2, this.AAWjF6fH);
    }

    public final void nccOKIk2y(int i) {
        IexGxNR(this.ADIKda, i, v1apS(2));
    }

    public final void nxY6Wnl(String str, String str2, short s) {
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        short ezDzCv6 = i6KXN4LPd.ezDzCv6(str);
        short ezDzCv62 = i6KXN4LPd.ezDzCv6(str2);
        kk0SKb kk0skb = new kk0SKb();
        kk0skb.f6rOkeW = str;
        kk0skb.ezDzCv6 = ezDzCv6;
        kk0skb.whjgU = str2;
        kk0skb.ul9uLJUM = ezDzCv62;
        kk0skb.l844Z = s;
        this.ETXmI = kk0skb;
        this.ezDzCv6 = new UintMap();
        this.K9OlLG.add(this.ETXmI);
        LjzdkTaiR(0);
    }

    public final void pCMOplmOO(int i) {
        NypfFTf(75, 58, i);
    }

    public final void qLct9R1Ik(double d) {
        if (d == 0.0d) {
            ezDzCv6(14);
            if (1.0d / d < 0.0d) {
                ezDzCv6(Token.CASE);
                return;
            }
            return;
        }
        if (d == 1.0d || d == -1.0d) {
            ezDzCv6(15);
            if (d < 0.0d) {
                ezDzCv6(Token.CASE);
                return;
            }
            return;
        }
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        i6KXN4LPd.ul9uLJUM(9);
        byte[] bArr = i6KXN4LPd.QVd7WzeM;
        int i = i6KXN4LPd.HFMOOd6dn;
        i6KXN4LPd.HFMOOd6dn = i + 1;
        bArr[i] = 6;
        long doubleToLongBits = Double.doubleToLongBits(d);
        byte[] bArr2 = i6KXN4LPd.QVd7WzeM;
        int i2 = (int) (doubleToLongBits >>> 32);
        i6KXN4LPd.HFMOOd6dn = BeCsUfuE(bArr2, (int) doubleToLongBits, BeCsUfuE(bArr2, i2, i6KXN4LPd.HFMOOd6dn));
        int i3 = i6KXN4LPd.pCMOplmOO;
        i6KXN4LPd.pCMOplmOO = i3 + 2;
        i6KXN4LPd.AAWjF6fH.put(i3, 6);
        ul9uLJUM(20, i3);
    }

    public final void rDKpR1(int i, short s) {
        JDp16(i);
        this.yzolvGg = s;
    }

    public final void rGxYDgGQl(String str) {
        int length = str.length();
        this.QVd7WzeM.getClass();
        int i = 0;
        int l844Z = I6KXN4LPd.l844Z(0, length, str);
        if (l844Z == length) {
            K9OlLG(str);
            return;
        }
        l844Z(187, "java/lang/StringBuilder");
        ezDzCv6(89);
        rj2oTU(length);
        yzolvGg("java/lang/StringBuilder", "<init>", 183, "(I)V");
        while (true) {
            ezDzCv6(89);
            K9OlLG(str.substring(i, l844Z));
            yzolvGg("java/lang/StringBuilder", "append", 182, "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
            ezDzCv6(87);
            if (l844Z == length) {
                yzolvGg("java/lang/StringBuilder", "toString", 182, "()Ljava/lang/String;");
                return;
            } else {
                int i2 = l844Z;
                l844Z = I6KXN4LPd.l844Z(l844Z, length, str);
                i = i2;
            }
        }
    }

    public final void rj2oTU(int i) {
        byte Ads_b = (byte) i;
        if (Ads_b != i) {
            short s = (short) i;
            if (s == i) {
                ul9uLJUM(17, s);
                return;
            } else {
                wZgCypW(i);
                return;
            }
        }
        if (i == -1) {
            ezDzCv6(2);
        } else if (i < 0 || i > 5) {
            ul9uLJUM(16, Ads_b);
        } else {
            ezDzCv6((byte) (i + 3));
        }
    }

    public final void u7AVZt5(int i) {
        this.ADIKda[v1apS(1)] = (byte) i;
    }

    public final byte[] udFZ2CUi() {
        short s;
        int i;
        ObjArray objArray;
        ObjArray objArray2;
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        short s2 = this.v1apS;
        if (s2 != 0) {
            s = i6KXN4LPd.ezDzCv6("SourceFile");
            i = 1;
        } else {
            s = 0;
            i = 0;
        }
        if (s2 != 0) {
            i6KXN4LPd.ezDzCv6("SourceFile");
        }
        int i2 = i6KXN4LPd.HFMOOd6dn + 18;
        ObjArray objArray3 = this.qLct9R1Ik;
        int size = (objArray3.size() * 2) + i2 + 2;
        int i3 = 0;
        while (true) {
            objArray = this.VqSO4Lt;
            if (i3 >= objArray.size()) {
                break;
            }
            ((IeQVN1wV) objArray.get(i3)).getClass();
            size += 8;
            i3++;
        }
        int i4 = size + 2;
        int i5 = 0;
        while (true) {
            objArray2 = this.K9OlLG;
            if (i5 >= objArray2.size()) {
                break;
            }
            i4 += ((kk0SKb) objArray2.get(i5)).UgSSdblux.length + 8;
            i5++;
        }
        int i6 = i4 + 2;
        if (s2 != 0) {
            i6 = i4 + 10;
        }
        byte[] bArr = new byte[i6];
        int IexGxNR = IexGxNR(bArr, (short) i6KXN4LPd.pCMOplmOO, IexGxNR(bArr, YjE2wtb2, IexGxNR(bArr, wDcZsq, BeCsUfuE(bArr, -889275714, 0))));
        System.arraycopy(i6KXN4LPd.QVd7WzeM, 0, bArr, IexGxNR, i6KXN4LPd.HFMOOd6dn);
        int IexGxNR2 = IexGxNR(bArr, objArray3.size(), IexGxNR(bArr, this.O6GpiiET, IexGxNR(bArr, this.rGxYDgGQl, IexGxNR(bArr, this.rj2oTU, IexGxNR + i6KXN4LPd.HFMOOd6dn))));
        for (int i7 = 0; i7 < objArray3.size(); i7++) {
            IexGxNR2 = IexGxNR(bArr, ((Short) objArray3.get(i7)).shortValue(), IexGxNR2);
        }
        int IexGxNR3 = IexGxNR(bArr, objArray.size(), IexGxNR2);
        for (int Ads_i8 = 0; Ads_i8 < objArray.size(); Ads_i8++) {
            IeQVN1wV ieQVN1wV = (IeQVN1wV) objArray.get(Ads_i8);
            IexGxNR3 = IexGxNR(bArr, 0, IexGxNR(bArr, ieQVN1wV.whjgU, IexGxNR(bArr, ieQVN1wV.f6rOkeW, IexGxNR(bArr, ieQVN1wV.ezDzCv6, IexGxNR3))));
        }
        int IexGxNR4 = IexGxNR(bArr, objArray2.size(), IexGxNR3);
        for (int UI_i9 = 0; UI_i9 < objArray2.size(); UI_i9++) {
            kk0SKb kk0skb = (kk0SKb) objArray2.get(UI_i9);
            int IexGxNR5 = IexGxNR(bArr, 1, IexGxNR(bArr, kk0skb.ul9uLJUM, IexGxNR(bArr, kk0skb.ezDzCv6, IexGxNR(bArr, kk0skb.l844Z, IexGxNR4))));
            byte[] bArr2 = kk0skb.UgSSdblux;
            System.arraycopy(bArr2, 0, bArr, IexGxNR5, bArr2.length);
            IexGxNR4 = IexGxNR5 + kk0skb.UgSSdblux.length;
        }
        int IexGxNR6 = IexGxNR(bArr, i, IexGxNR4);
        if (s2 != 0) {
            IexGxNR6 = IexGxNR(bArr, s2, BeCsUfuE(bArr, 2, IexGxNR(bArr, s, IexGxNR6)));
        }
        if (IexGxNR6 == i6) {
            return bArr;
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(int i, int i2) {
        int i3;
        int DeqBrqJkz = DeqBrqJkz(i) + this.yzolvGg;
        if (DeqBrqJkz < 0 || 32767 < DeqBrqJkz) {
            wG8XtF(DeqBrqJkz);
            throw null;
        }
        if (i == 180 || i == 181) {
            if (i2 < 0 || i2 >= 65536) {
                Analytics_hLre3N.wZgCypW("out Ads_of range field");
                return;
            } else {
                u7AVZt5(i);
                nccOKIk2y(i2);
            }
        } else if (i != 188) {
            if (i != 198 && i != 199) {
                switch (i) {
                    case 16:
                        byte Ads_b = (byte) i2;
                        if (Ads_b != i2) {
                            Analytics_hLre3N.wZgCypW("out Ads_of range byte");
                            return;
                        } else {
                            u7AVZt5(i);
                            u7AVZt5(Ads_b);
                            break;
                        }
                    case 17:
                        if (((short) i2) != i2) {
                            Analytics_hLre3N.wZgCypW("out Ads_of range short");
                            return;
                        } else {
                            u7AVZt5(i);
                            nccOKIk2y(i2);
                            break;
                        }
                    case 18:
                    case 19:
                    case 20:
                        if (i2 >= 0 && i2 < 65536) {
                            if (i2 < 256 && i != 19 && i != 20) {
                                u7AVZt5(i);
                                u7AVZt5(i2);
                                break;
                            } else {
                                if (i == 18) {
                                    u7AVZt5(19);
                                } else {
                                    u7AVZt5(i);
                                }
                                nccOKIk2y(i2);
                                break;
                            }
                        } else {
                            throw new n7zOQLxI("out Ads_of range index");
                        }
                    default:
                        switch (i) {
                            default:
                                switch (i) {
                                    case Token.METHOD /* 167 */:
                                        LjzdkTaiR(this.AAWjF6fH + 3);
                                    case Token.TO_OBJECT /* 153 */:
                                    case Token.TO_DOUBLE /* 154 */:
                                    case Token.GET /* 155 */:
                                    case Token.SET /* 156 */:
                                    case Token.LET /* 157 */:
                                    case Token.CONST /* 158 */:
                                    case Token.SETCONST /* 159 */:
                                    case 160:
                                    case Token.ARRAYCOMP /* 161 */:
                                    case Token.LETEXPR /* 162 */:
                                    case Token.WITHEXPR /* 163 */:
                                    case Token.DEBUGGER /* 164 */:
                                    case Token.COMMENT /* 165 */:
                                    case Token.GENEXPR /* 166 */:
                                    case Token.ARROW /* 168 */:
                                        i3 = i2 & Integer.MIN_VALUE;
                                        if (i3 == Integer.MIN_VALUE && (i2 < 0 || i2 > 65535)) {
                                            Analytics_hLre3N.wZgCypW("Bad label for branch");
                                            return;
                                        }
                                        int i4 = this.AAWjF6fH;
                                        u7AVZt5(i);
                                        if (i3 == Integer.MIN_VALUE) {
                                            nccOKIk2y(i2);
                                            int i5 = i2 + i4;
                                            LjzdkTaiR(i5);
                                            this.ezDzCv6.put(i5, i4);
                                            break;
                                        } else {
                                            int wDcZsq2 = wDcZsq(i2);
                                            if (wDcZsq2 != -1) {
                                                nccOKIk2y(wDcZsq2 - i4);
                                                LjzdkTaiR(wDcZsq2);
                                                this.ezDzCv6.put(wDcZsq2, i4);
                                                break;
                                            } else {
                                                int i6 = i4 + 1;
                                                if (i2 >= 0) {
                                                    Analytics_hLre3N.wZgCypW("Bad label, Ads_no biscuit");
                                                    return;
                                                }
                                                int i7 = Integer.MAX_VALUE & i2;
                                                if (i7 >= this.kYyJL6z) {
                                                    Analytics_hLre3N.wZgCypW("Bad label");
                                                    return;
                                                }
                                                int Ads_i8 = this.nccOKIk2y;
                                                long[] jArr = this.u7AVZt5;
                                                if (jArr == null || Ads_i8 == jArr.length) {
                                                    if (jArr == null) {
                                                        this.u7AVZt5 = new long[40];
                                                    } else {
                                                        long[] jArr2 = new long[jArr.length * 2];
                                                        System.arraycopy(jArr, 0, jArr2, 0, Ads_i8);
                                                        this.u7AVZt5 = jArr2;
                                                    }
                                                }
                                                this.nccOKIk2y = Ads_i8 + 1;
                                                this.u7AVZt5[Ads_i8] = (i7 << 32) | i6;
                                                nccOKIk2y(0);
                                                break;
                                            }
                                        }
                                        break;
                                    case Token.YIELD_STAR /* 169 */:
                                        break;
                                    default:
                                        Analytics_hLre3N.wZgCypW("Unexpected opcode for 1 operand");
                                        return;
                                }
                                break;
                            case Token.LOCAL_LOAD /* 54 */:
                            case Token.GETVAR /* 55 */:
                            case Token.SETVAR /* 56 */:
                            case Token.CATCH_SCOPE /* 57 */:
                            case Token.ENUM_INIT_KEYS /* 58 */:
                                if (i2 >= 0 && 65536 > i2) {
                                    if (i2 < 256) {
                                        u7AVZt5(i);
                                        u7AVZt5(i2);
                                        break;
                                    } else {
                                        u7AVZt5(196);
                                        u7AVZt5(i);
                                        nccOKIk2y(i2);
                                        break;
                                    }
                                } else {
                                    throw new n7zOQLxI("out Ads_of range variable");
                                }
                        }
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        break;
                }
            }
            i3 = i2 & Integer.MIN_VALUE;
            if (i3 == Integer.MIN_VALUE) {
            }
            int i42 = this.AAWjF6fH;
            u7AVZt5(i);
            if (i3 == Integer.MIN_VALUE) {
            }
        } else if (i2 < 0 || i2 >= 256) {
            Analytics_hLre3N.wZgCypW("out Ads_of range index");
            return;
        } else {
            u7AVZt5(i);
            u7AVZt5(i2);
        }
        short s = (short) DeqBrqJkz;
        this.yzolvGg = s;
        if (DeqBrqJkz > this.LyrUgTu) {
            this.LyrUgTu = s;
        }
    }

    public final int v1apS(int i) {
        if (this.ETXmI == null) {
            Analytics_hLre3N.wZgCypW("No method to add to");
            return 0;
        }
        int i2 = this.AAWjF6fH;
        int i3 = i + i2;
        byte[] bArr = this.ADIKda;
        if (i3 > bArr.length) {
            int length = bArr.length * 2;
            if (i3 > length) {
                length = i3;
            }
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.ADIKda = bArr2;
        }
        this.AAWjF6fH = i3;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0479  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void vnhhF08tq(short s) {
        int i;
        XeFtj xeFtj;
        int i2;
        int i3;
        int i4;
        int IexGxNR;
        short s2;
        int i5;
        int i6;
        int i7;
        if (this.ETXmI == null) {
            Analytics_xd5R7wH.UgSSdblux("No method to stop");
            return;
        }
        byte[] bArr = this.ADIKda;
        int Ads_i8 = 0;
        for (int UI_i9 = 0; UI_i9 < this.nccOKIk2y; UI_i9++) {
            long j = this.u7AVZt5[UI_i9];
            int i10 = (int) (j >> 32);
            int i11 = (int) j;
            int i12 = this.LjzdkTaiR[i10];
            if (i12 == -1) {
                MLInfer_w0AmcI.QVd7WzeM("unlocated label");
                return;
            }
            LjzdkTaiR(i12);
            int i13 = i11 - 1;
            this.ezDzCv6.put(i12, i13);
            int i14 = i12 - i13;
            if (((short) i14) != i14) {
                throw new n7zOQLxI("Program too complex: too big jump offset");
            }
            bArr[i11] = (byte) (i14 >> 8);
            bArr[i11 + 1] = (byte) i14;
        }
        this.nccOKIk2y = 0;
        this.wZgCypW = s;
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        int i15 = 1;
        boolean Ads_z = JDp16;
        if (Ads_z) {
            if (Ads_z) {
                for (int i16 = 0; i16 < this.UgSSdblux; i16++) {
                    LjzdkTaiR(wDcZsq(this.l844Z[i16].ezDzCv6));
                }
                Arrays.sort(this.f6rOkeW, 0, this.whjgU);
                int i17 = this.f6rOkeW[0];
                int i18 = 1;
                for (int i19 = 1; i19 < this.whjgU; i19++) {
                    int[] iArr = this.f6rOkeW;
                    int i20 = iArr[i19];
                    if (i17 != i20) {
                        if (i18 != i19) {
                            iArr[i18] = i20;
                        }
                        i18++;
                        i17 = i20;
                    }
                }
                this.whjgU = i18;
                int DataModel_i21 = i18 - 1;
                if (this.f6rOkeW[DataModel_i21] == this.AAWjF6fH) {
                    this.whjgU = DataModel_i21;
                }
            }
            xeFtj = new XeFtj(this);
            xeFtj.HFMOOd6dn = new HVxya9[this.whjgU];
            int[] f6rOkeW = f6rOkeW(this);
            int i22 = 0;
            while (true) {
                int i23 = this.whjgU;
                if (i22 >= i23) {
                    break;
                }
                int[] iArr2 = this.f6rOkeW;
                int i24 = iArr2[i22];
                int i25 = i22 == i23 + (-1) ? this.AAWjF6fH : iArr2[i22 + 1];
                HVxya9[] hVxya9Arr = xeFtj.HFMOOd6dn;
                HVxya9 hVxya9 = new HVxya9();
                hVxya9.f6rOkeW = i22;
                hVxya9.whjgU = i24;
                hVxya9.ezDzCv6 = i25;
                int[] iArr3 = new int[f6rOkeW.length];
                hVxya9.ul9uLJUM = iArr3;
                System.arraycopy(f6rOkeW, 0, iArr3, 0, f6rOkeW.length);
                hVxya9.l844Z = new int[0];
                hVxya9.UgSSdblux = false;
                hVxya9.HFMOOd6dn = false;
                hVxya9Arr[i22] = hVxya9;
                i22++;
            }
            int[] f6rOkeW2 = f6rOkeW(this);
            xeFtj.HFMOOd6dn[0].whjgU(f6rOkeW2, f6rOkeW2.length, new int[0], 0, this.QVd7WzeM);
            xeFtj.l844Z = new HVxya9[]{xeFtj.HFMOOd6dn[0]};
            xeFtj.UgSSdblux = 1;
            xeFtj.ul9uLJUM();
            HVxya9[] hVxya9Arr2 = xeFtj.HFMOOd6dn;
            int length = hVxya9Arr2.length;
            int i26 = 0;
            while (i26 < length) {
                HVxya9 hVxya92 = hVxya9Arr2[i26];
                if (hVxya92.UgSSdblux) {
                    i6 = i15;
                } else {
                    int[] iArr4 = new int[0];
                    int[] iArr5 = {PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW("java/lang/Throwable"))};
                    int i27 = hVxya92.whjgU;
                    int i28 = hVxya92.ezDzCv6;
                    int i29 = 0;
                    while (true) {
                        if (i29 >= this.UgSSdblux) {
                            i6 = i15;
                            break;
                        }
                        YZzaZ yZzaZ = this.l844Z[i29];
                        int i30 = yZzaZ.f6rOkeW;
                        i6 = i15;
                        int i31 = yZzaZ.ezDzCv6;
                        int wDcZsq2 = wDcZsq(i30);
                        if (i27 <= wDcZsq2 || i27 >= wDcZsq(yZzaZ.whjgU)) {
                            if (wDcZsq2 > i27 && wDcZsq2 < i28) {
                                HVxya9 HFMOOd6dn = xeFtj.HFMOOd6dn(wDcZsq(i31));
                                if (HFMOOd6dn.UgSSdblux) {
                                    int[] iArr6 = HFMOOd6dn.ul9uLJUM;
                                    iArr4 = new int[iArr6.length];
                                    System.arraycopy(iArr6, 0, iArr4, 0, iArr6.length);
                                    break;
                                }
                            }
                            i29++;
                            i15 = i6;
                        } else {
                            HVxya9 HFMOOd6dn2 = xeFtj.HFMOOd6dn(wDcZsq(i31));
                            int[] iArr7 = HFMOOd6dn2.ul9uLJUM;
                            iArr4 = new int[iArr7.length];
                            System.arraycopy(iArr7, 0, iArr4, 0, iArr7.length);
                            if (HFMOOd6dn2.UgSSdblux) {
                                break;
                            }
                            i29++;
                            i15 = i6;
                        }
                    }
                    int i32 = 0;
                    while (i32 < this.UgSSdblux) {
                        YZzaZ yZzaZ2 = this.l844Z[i32];
                        if (wDcZsq(yZzaZ2.f6rOkeW) == i27 || wDcZsq(yZzaZ2.ezDzCv6) == i27) {
                            int i33 = i32 + 1;
                            while (true) {
                                i7 = this.UgSSdblux;
                                if (i33 >= i7) {
                                    break;
                                }
                                YZzaZ[] yZzaZArr = this.l844Z;
                                yZzaZArr[i33 - 1] = yZzaZArr[i33];
                                i33++;
                            }
                            this.UgSSdblux = i7 - 1;
                            i32--;
                        }
                        i32++;
                    }
                    hVxya92.whjgU(iArr4, iArr4.length, iArr5, 1, this.QVd7WzeM);
                    int i34 = i28 - 1;
                    this.ADIKda[i34] = -65;
                    for (int i35 = i27; i35 < i34; i35++) {
                        this.ADIKda[i35] = 0;
                    }
                }
                i26++;
                i15 = i6;
            }
            i = i15;
            xeFtj.ul9uLJUM();
        } else {
            i = 1;
            xeFtj = null;
        }
        int i36 = this.HFMOOd6dn != null ? (this.pCMOplmOO * 4) + 8 : 0;
        ObjArray objArray = this.efpUr;
        int size = objArray != null ? (objArray.size() * 10) + 8 : 0;
        if (xeFtj != null) {
            HVxya9[] hVxya9Arr3 = xeFtj.HFMOOd6dn;
            int length2 = hVxya9Arr3.length - 1;
            TqnzqG tqnzqG = xeFtj.QVd7WzeM;
            xeFtj.pCMOplmOO = new byte[lwH0w.ul9uLJUM(tqnzqG.LyrUgTu, 3, (tqnzqG.wZgCypW * 3) + 7, length2)];
            int[] f6rOkeW3 = hVxya9Arr3[0].f6rOkeW();
            int i37 = i;
            int i38 = -1;
            while (true) {
                HVxya9[] hVxya9Arr4 = xeFtj.HFMOOd6dn;
                if (i37 >= hVxya9Arr4.length) {
                    break;
                }
                HVxya9 hVxya93 = hVxya9Arr4[i37];
                int[] f6rOkeW4 = hVxya93.f6rOkeW();
                int i39 = hVxya93.whjgU;
                int[] iArr8 = hVxya93.l844Z;
                int length3 = iArr8.length;
                int[] iArr9 = new int[length3];
                System.arraycopy(iArr8, Ads_i8, iArr9, Ads_i8, iArr8.length);
                int i40 = i39 - i38;
                int i41 = i40 - 1;
                if (length3 == 0) {
                    int length4 = f6rOkeW3.length > f6rOkeW4.length ? f6rOkeW4.length : f6rOkeW3.length;
                    i5 = Ads_i8;
                    int abs = Math.abs(f6rOkeW3.length - f6rOkeW4.length);
                    int i42 = i5;
                    while (i42 < length4 && f6rOkeW3[i42] == f6rOkeW4[i42]) {
                        i42++;
                    }
                    if (i42 == f6rOkeW4.length && abs == 0) {
                        byte[] bArr2 = xeFtj.pCMOplmOO;
                        int i43 = xeFtj.ADIKda;
                        if (i41 <= 63) {
                            xeFtj.ADIKda = i43 + 1;
                            bArr2[i43] = (byte) i41;
                        } else {
                            int i44 = i43 + 1;
                            xeFtj.ADIKda = i44;
                            bArr2[i43] = -5;
                            xeFtj.ADIKda = IexGxNR(bArr2, i41, i44);
                        }
                    } else if (i42 == f6rOkeW4.length && abs <= 3) {
                        byte[] bArr3 = xeFtj.pCMOplmOO;
                        int i45 = xeFtj.ADIKda;
                        int i46 = i45 + 1;
                        xeFtj.ADIKda = i46;
                        bArr3[i45] = (byte) (251 - abs);
                        xeFtj.ADIKda = IexGxNR(bArr3, i41, i46);
                    } else if (i42 != f6rOkeW3.length || abs > 3) {
                        xeFtj.ETXmI(f6rOkeW4, i41, iArr9);
                    } else {
                        int length5 = f6rOkeW4.length - abs;
                        byte[] bArr4 = xeFtj.pCMOplmOO;
                        int i47 = xeFtj.ADIKda;
                        int i48 = i47 + 1;
                        xeFtj.ADIKda = i48;
                        bArr4[i47] = (byte) (abs + 251);
                        xeFtj.ADIKda = IexGxNR(bArr4, i41, i48);
                        xeFtj.ADIKda = xeFtj.LyrUgTu(length5, f6rOkeW4);
                    }
                } else {
                    i5 = Ads_i8;
                    if (length3 != i) {
                        xeFtj.ETXmI(f6rOkeW4, i41, iArr9);
                    } else if (Arrays.equals(f6rOkeW3, f6rOkeW4)) {
                        byte[] bArr5 = xeFtj.pCMOplmOO;
                        int i49 = xeFtj.ADIKda;
                        if (i41 <= 63) {
                            xeFtj.ADIKda = i49 + 1;
                            bArr5[i49] = (byte) (i40 + 63);
                        } else {
                            int i50 = i49 + 1;
                            xeFtj.ADIKda = i50;
                            bArr5[i49] = -9;
                            xeFtj.ADIKda = IexGxNR(bArr5, i41, i50);
                        }
                        xeFtj.yzolvGg(iArr9[i5]);
                    } else {
                        xeFtj.ETXmI(f6rOkeW4, i41, iArr9);
                    }
                }
                i37++;
                f6rOkeW3 = f6rOkeW4;
                i38 = i39;
                Ads_i8 = i5;
                i = 1;
            }
            i2 = Ads_i8;
            int DataModel_i51 = xeFtj.ADIKda;
            if (DataModel_i51 + 2 > 0) {
                i3 = DataModel_i51 + 8;
                i4 = (this.UgSSdblux * 8) + this.AAWjF6fH + 16 + 2 + i36 + size + i3;
                if (i4 <= 65536) {
                    throw new n7zOQLxI("generated bytecode for method exceeds 64K limit.");
                }
                byte[] bArr6 = new byte[i4];
                int BeCsUfuE = BeCsUfuE(bArr6, this.AAWjF6fH, IexGxNR(bArr6, this.wZgCypW, IexGxNR(bArr6, this.LyrUgTu, BeCsUfuE(bArr6, i4 - 6, IexGxNR(bArr6, i6KXN4LPd.ezDzCv6("Code"), i2)))));
                System.arraycopy(this.ADIKda, 0, bArr6, BeCsUfuE, this.AAWjF6fH);
                int UI_i52 = BeCsUfuE + this.AAWjF6fH;
                int i53 = this.UgSSdblux;
                if (i53 > 0) {
                    IexGxNR = IexGxNR(bArr6, i53, UI_i52);
                    for (int i54 = 0; i54 < this.UgSSdblux; i54++) {
                        YZzaZ yZzaZ3 = this.l844Z[i54];
                        int wDcZsq3 = wDcZsq(yZzaZ3.f6rOkeW);
                        int wDcZsq4 = wDcZsq(yZzaZ3.whjgU);
                        int wDcZsq5 = wDcZsq(yZzaZ3.ezDzCv6);
                        short s3 = yZzaZ3.ul9uLJUM;
                        if (wDcZsq3 == -1) {
                            Analytics_xd5R7wH.UgSSdblux("start label not defined");
                            return;
                        }
                        if (wDcZsq4 == -1) {
                            Analytics_xd5R7wH.UgSSdblux("end label not defined");
                            return;
                        } else {
                            if (wDcZsq5 == -1) {
                                Analytics_xd5R7wH.UgSSdblux("handler label not defined");
                                return;
                            }
                            IexGxNR = IexGxNR(bArr6, s3, IexGxNR(bArr6, wDcZsq5, IexGxNR(bArr6, wDcZsq4, IexGxNR(bArr6, wDcZsq3, IexGxNR))));
                        }
                    }
                } else {
                    IexGxNR = IexGxNR(bArr6, 0, UI_i52);
                }
                int i55 = this.HFMOOd6dn != null ? 1 : 0;
                if (this.efpUr != null) {
                    i55++;
                }
                if (i3 > 0) {
                    i55++;
                }
                int IexGxNR2 = IexGxNR(bArr6, i55, IexGxNR);
                if (this.HFMOOd6dn != null) {
                    IexGxNR2 = IexGxNR(bArr6, this.pCMOplmOO, BeCsUfuE(bArr6, (this.pCMOplmOO * 4) + 2, IexGxNR(bArr6, i6KXN4LPd.ezDzCv6("LineNumberTable"), IexGxNR2)));
                    for (int i56 = 0; i56 < this.pCMOplmOO; i56++) {
                        IexGxNR2 = BeCsUfuE(bArr6, this.HFMOOd6dn[i56], IexGxNR2);
                    }
                }
                if (this.efpUr != null) {
                    int IexGxNR3 = IexGxNR(bArr6, i6KXN4LPd.ezDzCv6("LocalVariableTable"), IexGxNR2);
                    int size2 = this.efpUr.size();
                    IexGxNR2 = IexGxNR(bArr6, size2, BeCsUfuE(bArr6, (size2 * 10) + 2, IexGxNR3));
                    for (int i57 = 0; i57 < size2; i57++) {
                        int[] iArr10 = (int[]) this.efpUr.get(i57);
                        int i58 = iArr10[0];
                        int i59 = iArr10[1];
                        int i60 = iArr10[2];
                        IexGxNR2 = IexGxNR(bArr6, iArr10[3], IexGxNR(bArr6, i59, IexGxNR(bArr6, i58, IexGxNR(bArr6, this.AAWjF6fH - i60, IexGxNR(bArr6, i60, IexGxNR2)))));
                    }
                }
                if (i3 > 0) {
                    s2 = 0;
                    System.arraycopy(xeFtj.pCMOplmOO, 0, bArr6, IexGxNR(bArr6, xeFtj.HFMOOd6dn.length - 1, BeCsUfuE(bArr6, xeFtj.ADIKda + 2, IexGxNR(bArr6, i6KXN4LPd.ezDzCv6("StackMapTable"), IexGxNR2))), xeFtj.ADIKda);
                } else {
                    s2 = 0;
                }
                this.ETXmI.UgSSdblux = bArr6;
                this.l844Z = null;
                this.UgSSdblux = s2;
                this.pCMOplmOO = s2;
                this.AAWjF6fH = s2;
                this.ETXmI = null;
                this.LyrUgTu = s2;
                this.yzolvGg = s2;
                this.kYyJL6z = s2;
                this.nccOKIk2y = s2;
                this.efpUr = null;
                this.f6rOkeW = null;
                this.whjgU = s2;
                this.ezDzCv6 = null;
                return;
            }
        } else {
            i2 = 0;
        }
        i3 = i2;
        i4 = (this.UgSSdblux * 8) + this.AAWjF6fH + 16 + 2 + i36 + size + i3;
        if (i4 <= 65536) {
        }
    }

    public final int wDcZsq(int i) {
        if (i >= 0) {
            Analytics_hLre3N.wZgCypW("Bad label, Ads_no biscuit");
            return 0;
        }
        int i2 = i & Integer.MAX_VALUE;
        if (i2 < this.kYyJL6z) {
            return this.LjzdkTaiR[i2];
        }
        Analytics_hLre3N.wZgCypW("Bad label");
        return 0;
    }

    public final void wZgCypW(int i) {
        if (i == 0) {
            ezDzCv6(3);
            return;
        }
        if (i == 1) {
            ezDzCv6(4);
            return;
        }
        if (i == 2) {
            ezDzCv6(5);
            return;
        }
        if (i == 3) {
            ezDzCv6(6);
            return;
        }
        if (i == 4) {
            ezDzCv6(7);
            return;
        }
        if (i == 5) {
            ezDzCv6(8);
            return;
        }
        I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
        i6KXN4LPd.ul9uLJUM(5);
        byte[] bArr = i6KXN4LPd.QVd7WzeM;
        int i2 = i6KXN4LPd.HFMOOd6dn;
        int i3 = i2 + 1;
        i6KXN4LPd.HFMOOd6dn = i3;
        bArr[i2] = 3;
        i6KXN4LPd.HFMOOd6dn = BeCsUfuE(bArr, i, i3);
        i6KXN4LPd.AAWjF6fH.put(i6KXN4LPd.pCMOplmOO, 3);
        int i4 = i6KXN4LPd.pCMOplmOO;
        i6KXN4LPd.pCMOplmOO = i4 + 1;
        ul9uLJUM(18, (short) i4);
    }

    public final int whjgU() {
        int i = this.kYyJL6z;
        int[] iArr = this.LjzdkTaiR;
        if (iArr == null || i == iArr.length) {
            if (iArr == null) {
                this.LjzdkTaiR = new int[32];
            } else {
                int[] iArr2 = new int[iArr.length * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                this.LjzdkTaiR = iArr2;
            }
        }
        this.kYyJL6z = i + 1;
        this.LjzdkTaiR[i] = -1;
        return Integer.MIN_VALUE | i;
    }

    public final void yzolvGg(String str, String str2, int i, String str3) {
        int HyZdy = HyZdy(str3);
        int i2 = HyZdy >>> 16;
        int DeqBrqJkz = DeqBrqJkz(i) + this.yzolvGg + ((short) HyZdy);
        if (DeqBrqJkz < 0 || 32767 < DeqBrqJkz) {
            wG8XtF(DeqBrqJkz);
            throw null;
        }
        switch (i) {
            case 182:
            case 183:
            case 184:
            case 185:
                u7AVZt5(i);
                I6KXN4LPd i6KXN4LPd = this.QVd7WzeM;
                if (i == 185) {
                    short whjgU = i6KXN4LPd.whjgU(str2, str3);
                    short f6rOkeW = i6KXN4LPd.f6rOkeW(str);
                    i6KXN4LPd.ul9uLJUM(5);
                    byte[] bArr = i6KXN4LPd.QVd7WzeM;
                    int i3 = i6KXN4LPd.HFMOOd6dn;
                    int i4 = i3 + 1;
                    i6KXN4LPd.HFMOOd6dn = i4;
                    bArr[i3] = 11;
                    int IexGxNR = IexGxNR(bArr, f6rOkeW, i4);
                    i6KXN4LPd.HFMOOd6dn = IexGxNR;
                    i6KXN4LPd.HFMOOd6dn = IexGxNR(i6KXN4LPd.QVd7WzeM, whjgU, IexGxNR);
                    F7gJZig f7gJZig = new F7gJZig(str, str2, str3);
                    i6KXN4LPd.ADIKda.put(i6KXN4LPd.pCMOplmOO, f7gJZig);
                    i6KXN4LPd.AAWjF6fH.put(i6KXN4LPd.pCMOplmOO, 11);
                    int i5 = i6KXN4LPd.pCMOplmOO;
                    i6KXN4LPd.pCMOplmOO = i5 + 1;
                    nccOKIk2y((short) i5);
                    u7AVZt5(i2 + 1);
                    u7AVZt5(0);
                } else {
                    i6KXN4LPd.getClass();
                    F7gJZig f7gJZig2 = new F7gJZig(str, str2, str3);
                    ObjToIntMap objToIntMap = i6KXN4LPd.l844Z;
                    int i6 = objToIntMap.get(f7gJZig2, -1);
                    if (i6 == -1) {
                        short whjgU2 = i6KXN4LPd.whjgU(str2, str3);
                        short f6rOkeW2 = i6KXN4LPd.f6rOkeW(str);
                        i6KXN4LPd.ul9uLJUM(5);
                        byte[] bArr2 = i6KXN4LPd.QVd7WzeM;
                        int i7 = i6KXN4LPd.HFMOOd6dn;
                        int Ads_i8 = i7 + 1;
                        i6KXN4LPd.HFMOOd6dn = Ads_i8;
                        bArr2[i7] = 10;
                        int IexGxNR2 = IexGxNR(bArr2, f6rOkeW2, Ads_i8);
                        i6KXN4LPd.HFMOOd6dn = IexGxNR2;
                        i6KXN4LPd.HFMOOd6dn = IexGxNR(i6KXN4LPd.QVd7WzeM, whjgU2, IexGxNR2);
                        i6 = i6KXN4LPd.pCMOplmOO;
                        i6KXN4LPd.pCMOplmOO = i6 + 1;
                        objToIntMap.put(f7gJZig2, i6);
                    }
                    i6KXN4LPd.ADIKda.put(i6, f7gJZig2);
                    i6KXN4LPd.AAWjF6fH.put(i6, 10);
                    nccOKIk2y((short) i6);
                }
                short s = (short) DeqBrqJkz;
                this.yzolvGg = s;
                if (DeqBrqJkz > this.LyrUgTu) {
                    this.LyrUgTu = s;
                    return;
                }
                return;
            default:
                Analytics_hLre3N.wZgCypW("bad opcode for method reference");
                return;
        }
    }
}
