package defpackage;

import java.util.Arrays;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class XeFtj {
    public final /* synthetic */ TqnzqG QVd7WzeM;
    public HVxya9[] HFMOOd6dn = null;
    public int[] ezDzCv6 = null;
    public int[] f6rOkeW = null;
    public HVxya9[] l844Z = null;
    public byte[] pCMOplmOO = null;
    public int whjgU = 0;
    public int ul9uLJUM = 0;
    public int UgSSdblux = 0;
    public int ADIKda = 0;
    public boolean AAWjF6fH = false;

    public XeFtj(TqnzqG tqnzqG) {
        this.QVd7WzeM = tqnzqG;
    }

    public final void AAWjF6fH(int i) {
        int i2 = this.ul9uLJUM;
        if (i2 == this.ezDzCv6.length) {
            int[] iArr = new int[Math.max(i2 * 2, 4)];
            System.arraycopy(this.ezDzCv6, 0, iArr, 0, this.ul9uLJUM);
            this.ezDzCv6 = iArr;
        }
        int[] iArr2 = this.ezDzCv6;
        int i3 = this.ul9uLJUM;
        this.ul9uLJUM = i3 + 1;
        iArr2[i3] = i;
    }

    public final long ADIKda() {
        long pCMOplmOO = pCMOplmOO();
        return PoseTrack_hIZMnwM.rj2oTU((int) pCMOplmOO) ? pCMOplmOO : (pCMOplmOO << 32) | (pCMOplmOO() & 16777215);
    }

    public final void ETXmI(int[] iArr, int i, int[] iArr2) {
        byte[] bArr = this.pCMOplmOO;
        int i2 = this.ADIKda;
        int i3 = i2 + 1;
        this.ADIKda = i3;
        bArr[i2] = -1;
        int IexGxNR = TqnzqG.IexGxNR(bArr, i, i3);
        this.ADIKda = IexGxNR;
        this.ADIKda = TqnzqG.IexGxNR(this.pCMOplmOO, iArr.length, IexGxNR);
        LyrUgTu(0, iArr);
        this.ADIKda = TqnzqG.IexGxNR(this.pCMOplmOO, iArr2.length, this.ADIKda);
        LyrUgTu(0, iArr2);
    }

    public final HVxya9 HFMOOd6dn(int i) {
        TqnzqG tqnzqG = this.QVd7WzeM;
        int binarySearch = Arrays.binarySearch(tqnzqG.f6rOkeW, 0, tqnzqG.whjgU, i);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 2;
        }
        if (binarySearch >= tqnzqG.whjgU) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "bad offset: "));
            return null;
        }
        HVxya9 hVxya9 = this.HFMOOd6dn[binarySearch];
        if (i >= hVxya9.whjgU && i < hVxya9.ezDzCv6) {
            return hVxya9;
        }
        Kit.codeBug();
        return hVxya9;
    }

    public final int LyrUgTu(int i, int[] iArr) {
        while (i < iArr.length) {
            this.ADIKda = yzolvGg(iArr[i]);
            i++;
        }
        return this.ADIKda;
    }

    public final void QVd7WzeM(long j) {
        AAWjF6fH((int) (j & 16777215));
        long j2 = j >>> 32;
        if (j2 != 0) {
            AAWjF6fH((int) (j2 & 16777215));
        }
    }

    public final int UgSSdblux(int i, int i2) {
        if (i2 > 4) {
            Analytics_hLre3N.wZgCypW("bad operand size");
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 = (i3 << 8) | (this.QVd7WzeM.ADIKda[i + i4] & 255);
        }
        return i3;
    }

    public final void ezDzCv6(int i, int i2) {
        pCMOplmOO();
        int i3 = this.whjgU;
        if (i >= i3) {
            int i4 = i + 1;
            int[] iArr = new int[i4];
            System.arraycopy(this.f6rOkeW, 0, iArr, 0, i3);
            this.f6rOkeW = iArr;
            this.whjgU = i4;
        }
        this.f6rOkeW[i] = i2;
    }

    public final void f6rOkeW(HVxya9 hVxya9) {
        if (hVxya9.HFMOOd6dn) {
            return;
        }
        hVxya9.HFMOOd6dn = true;
        hVxya9.UgSSdblux = true;
        int i = this.UgSSdblux;
        HVxya9[] hVxya9Arr = this.l844Z;
        if (i == hVxya9Arr.length) {
            HVxya9[] hVxya9Arr2 = new HVxya9[i * 2];
            System.arraycopy(hVxya9Arr, 0, hVxya9Arr2, 0, i);
            this.l844Z = hVxya9Arr2;
        }
        HVxya9[] hVxya9Arr3 = this.l844Z;
        int i2 = this.UgSSdblux;
        this.UgSSdblux = i2 + 1;
        hVxya9Arr3[i2] = hVxya9;
    }

    public final void l844Z(HVxya9 hVxya9) {
        if (hVxya9.whjgU(this.f6rOkeW, this.whjgU, this.ezDzCv6, this.ul9uLJUM, this.QVd7WzeM.QVd7WzeM)) {
            f6rOkeW(hVxya9);
        }
    }

    public final int pCMOplmOO() {
        int[] iArr = this.ezDzCv6;
        int i = this.ul9uLJUM - 1;
        this.ul9uLJUM = i;
        return iArr[i];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x04b5, code lost:
    
        if (r2 != false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x04b8, code lost:
    
        if (r2 != false) goto L198;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0515 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int UgSSdblux;
        int pCMOplmOO;
        int pCMOplmOO2;
        char c;
        int i6;
        int i7;
        while (true) {
            int Ads_i8 = this.UgSSdblux;
            if (Ads_i8 <= 0) {
                return;
            }
            HVxya9[] hVxya9Arr = this.l844Z;
            int UI_i9 = Ads_i8 - 1;
            this.UgSSdblux = UI_i9;
            HVxya9 hVxya9 = hVxya9Arr[UI_i9];
            int i10 = 0;
            hVxya9.HFMOOd6dn = false;
            int i11 = hVxya9.whjgU;
            int i12 = hVxya9.ezDzCv6;
            int[] iArr = hVxya9.ul9uLJUM;
            int[] iArr2 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f6rOkeW = iArr2;
            int[] iArr3 = hVxya9.l844Z;
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
            this.ezDzCv6 = iArr4;
            this.whjgU = this.f6rOkeW.length;
            this.ul9uLJUM = length;
            TqnzqG tqnzqG = this.QVd7WzeM;
            int i13 = tqnzqG.UgSSdblux;
            I6KXN4LPd i6KXN4LPd = tqnzqG.QVd7WzeM;
            boolean Ads_z = 1;
            if (i13 > 1) {
                i2 = Integer.MAX_VALUE;
                i = 0;
                for (int i14 = 0; i14 < tqnzqG.UgSSdblux; i14++) {
                    YZzaZ yZzaZ = tqnzqG.l844Z[i14];
                    if (i12 >= tqnzqG.wDcZsq(yZzaZ.f6rOkeW) && i11 < tqnzqG.wDcZsq(yZzaZ.whjgU)) {
                        i2 = Math.min(i2, i14);
                        i = Math.max(i, i14 + 1);
                    }
                }
            } else {
                i = i13;
                i2 = 0;
            }
            int i15 = 0;
            while (i11 < i12) {
                i15 = tqnzqG.ADIKda[i11] & 255;
                int i16 = Ads_z;
                switch (i15) {
                    case 0:
                    case Token.EMPTY /* 132 */:
                    case Token.METHOD /* 167 */:
                    case Context.VERSION_ES6 /* 200 */:
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                            boolean z2 = this.AAWjF6fH;
                            if (i15 != 254 && i15 != 255) {
                                switch (i15) {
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
                                        break;
                                    case 16:
                                    case 18:
                                        i3 = 2;
                                        UgSSdblux = i3;
                                        break;
                                    case 17:
                                    case 19:
                                    case 20:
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
                                        i3 = 3;
                                        UgSSdblux = i3;
                                        break;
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
                                    case Token.YIELD_STAR /* 169 */:
                                        break;
                                    case Token.EMPTY /* 132 */:
                                        break;
                                    default:
                                        switch (i15) {
                                            case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
                                            case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
                                            case 174:
                                            case 175:
                                            case 176:
                                            case 177:
                                            case 190:
                                            case 191:
                                            case 194:
                                            case 195:
                                            case 196:
                                            case 202:
                                                break;
                                            case 178:
                                            case 179:
                                            case Context.VERSION_1_8 /* 180 */:
                                            case 181:
                                            case 182:
                                            case 183:
                                            case 184:
                                            case 187:
                                            case 189:
                                            case 192:
                                            case 193:
                                            case 198:
                                            case 199:
                                                break;
                                            case 185:
                                            case 186:
                                            case Context.VERSION_ES6 /* 200 */:
                                            case 201:
                                                UgSSdblux = i3;
                                                break;
                                            case 188:
                                                break;
                                            case 197:
                                                i3 = 4;
                                                UgSSdblux = i3;
                                                break;
                                            default:
                                                Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i15, "Bad opcode: "));
                                                break;
                                        }
                                }
                            }
                            i3 = 1;
                            UgSSdblux = i3;
                        }
                        if (this.AAWjF6fH || i15 == 196) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            this.AAWjF6fH = false;
                        }
                        switch (i15) {
                            default:
                                switch (i15) {
                                    case 198:
                                    case 199:
                                    case Context.VERSION_ES6 /* 200 */:
                                        break;
                                    default:
                                        if (i15 == 170) {
                                            int i17 = i11 + 1 + ((~i11) & 3);
                                            int i18 = 4;
                                            l844Z(HFMOOd6dn(UgSSdblux(i17, 4) + i11));
                                            int UgSSdblux2 = (UgSSdblux(i17 + 8, 4) - UgSSdblux(i17 + 4, 4)) + 1;
                                            int i19 = i17 + 12;
                                            int i20 = i6;
                                            while (i20 < UgSSdblux2) {
                                                l844Z(HFMOOd6dn(UgSSdblux((i20 * 4) + i19, i18) + i11));
                                                i20++;
                                                i18 = 4;
                                            }
                                            break;
                                        }
                                        break;
                                }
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
                                l844Z(HFMOOd6dn((tqnzqG.ADIKda[i11] & 255) == 200 ? UgSSdblux(i11 + 1, 4) + i11 : ((short) UgSSdblux(i11 + 1, 2)) + i11));
                                break;
                        }
                        for (i7 = i2; i7 < i; i7++) {
                            YZzaZ yZzaZ2 = tqnzqG.l844Z[i7];
                            int wDcZsq = tqnzqG.wDcZsq(yZzaZ2.f6rOkeW);
                            int wDcZsq2 = tqnzqG.wDcZsq(yZzaZ2.whjgU);
                            if (i11 >= wDcZsq && i11 < wDcZsq2) {
                                HVxya9 HFMOOd6dn = HFMOOd6dn(tqnzqG.wDcZsq(yZzaZ2.ezDzCv6));
                                short s = yZzaZ2.ul9uLJUM;
                                HFMOOd6dn.whjgU(this.f6rOkeW, this.whjgU, new int[]{s == 0 ? PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW("java/lang/Throwable")) : PoseTrack_hIZMnwM.HFMOOd6dn(s)}, 1, tqnzqG.QVd7WzeM);
                                f6rOkeW(HFMOOd6dn);
                            }
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 1:
                        i3 = 5;
                        AAWjF6fH(5);
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                            break;
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 16:
                    case 17:
                    case 21:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        AAWjF6fH(i16);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 9:
                    case 10:
                    case 22:
                    case Token.NEW /* 30 */:
                    case Token.DELPROP /* 31 */:
                    case 32:
                    case Token.GETPROP /* 33 */:
                        AAWjF6fH(4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 11:
                    case 12:
                    case 13:
                    case 23:
                    case Token.GETPROPNOWARN /* 34 */:
                    case Token.SETPROP /* 35 */:
                    case Token.GETELEM /* 36 */:
                    case Token.SETELEM /* 37 */:
                        i4 = 2;
                        AAWjF6fH(i4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 14:
                    case 15:
                    case 24:
                    case Token.CALL /* 38 */:
                    case Token.NAME /* 39 */:
                    case Token.NUMBER /* 40 */:
                    case Token.STRING /* 41 */:
                        i5 = 3;
                        AAWjF6fH(i5);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 18:
                    case 19:
                    case 20:
                        byte Ads_b = (byte) i6KXN4LPd.AAWjF6fH.getInt(i15 == 18 ? UgSSdblux(i11 + 1, 1) : UgSSdblux(i11 + 1, 2), 0);
                        if (Ads_b == 3) {
                            AAWjF6fH(1);
                        } else if (Ads_b == 4) {
                            AAWjF6fH(2);
                        } else if (Ads_b == 5) {
                            AAWjF6fH(4);
                        } else if (Ads_b == 6) {
                            AAWjF6fH(3);
                        } else if (Ads_b != 8) {
                            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(Ads_b, "bad const type "));
                            break;
                        } else {
                            AAWjF6fH(PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW("java/lang/String")));
                        }
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 25:
                        whjgU(UgSSdblux(i11 + 1, this.AAWjF6fH ? 2 : 1));
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.NULL /* 42 */:
                    case Token.THIS /* 43 */:
                    case Token.FALSE /* 44 */:
                    case 45:
                        whjgU(i15 - 42);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.SHEQ /* 46 */:
                    case Token.RETHROW /* 51 */:
                    case Token.IN /* 52 */:
                    case Token.INSTANCEOF /* 53 */:
                    case Token.ASSIGN_BITAND /* 96 */:
                    case 100:
                    case Token.ASSIGN_MOD /* 104 */:
                    case Token.OR /* 108 */:
                    case Token.DOT /* 112 */:
                    case 120:
                    case Token.DO /* 122 */:
                    case Token.BREAK /* 124 */:
                    case Token.VAR /* 126 */:
                    case Token.CATCH /* 128 */:
                    case 130:
                    case Token.COLONCOLON /* 148 */:
                    case Token.XML /* 149 */:
                    case 150:
                    case Token.XMLATTR /* 151 */:
                    case Token.XMLEND /* 152 */:
                        pCMOplmOO();
                        pCMOplmOO();
                        i16 = 1;
                        AAWjF6fH(i16);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.SHNE /* 47 */:
                    case Token.ASSIGN_LSH /* 97 */:
                    case Token.ASSIGN_SUB /* 101 */:
                    case 105:
                    case Token.AND /* 109 */:
                    case Token.FUNCTION /* 113 */:
                    case Token.WHILE /* 121 */:
                    case Token.FOR /* 123 */:
                    case Token.CONTINUE /* 125 */:
                    case Token.WITH /* 127 */:
                    case Token.FINALLY /* 129 */:
                    case Token.RESERVED /* 131 */:
                        pCMOplmOO();
                        pCMOplmOO();
                        AAWjF6fH(4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.REGEXP /* 48 */:
                    case Token.ASSIGN_RSH /* 98 */:
                    case Token.ASSIGN_MUL /* 102 */:
                    case Token.HOOK /* 106 */:
                    case 110:
                    case Token.EXPORT /* 114 */:
                        pCMOplmOO();
                        pCMOplmOO();
                        i4 = 2;
                        AAWjF6fH(i4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.BINDNAME /* 49 */:
                    case Token.ASSIGN_URSH /* 99 */:
                    case Token.ASSIGN_DIV /* 103 */:
                    case Token.COLON /* 107 */:
                    case Token.DEC /* 111 */:
                    case Token.IMPORT /* 115 */:
                        pCMOplmOO();
                        pCMOplmOO();
                        i5 = 3;
                        AAWjF6fH(i5);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.THROW /* 50 */:
                        pCMOplmOO();
                        String str = (String) i6KXN4LPd.ADIKda.getObject(pCMOplmOO() >>> 8);
                        if (str.charAt(0) != '[') {
                            Analytics_xd5R7wH.UgSSdblux("bad array type");
                            break;
                        } else {
                            AAWjF6fH(PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW(TqnzqG.YjE2wtb2(str.substring(Ads_z ? 1 : 0)))));
                            i3 = 5;
                            UgSSdblux = 0;
                            if (UgSSdblux == 0) {
                            }
                            if (this.AAWjF6fH) {
                            }
                            i6 = 0;
                            switch (i15) {
                            }
                            while (i7 < i) {
                            }
                            i11 += UgSSdblux;
                            i10 = i6;
                            Ads_z = 1;
                        }
                        break;
                    case Token.LOCAL_LOAD /* 54 */:
                        ezDzCv6(UgSSdblux(i11 + 1, this.AAWjF6fH ? 2 : 1), 1);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.GETVAR /* 55 */:
                        ezDzCv6(UgSSdblux(i11 + 1, this.AAWjF6fH ? 2 : 1), 4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.SETVAR /* 56 */:
                        ezDzCv6(UgSSdblux(i11 + 1, this.AAWjF6fH ? 2 : 1), 2);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.CATCH_SCOPE /* 57 */:
                        ezDzCv6(UgSSdblux(i11 + 1, this.AAWjF6fH ? 2 : 1), 3);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ENUM_INIT_KEYS /* 58 */:
                        int UgSSdblux3 = UgSSdblux(i11 + 1, this.AAWjF6fH ? 2 : 1);
                        int pCMOplmOO3 = pCMOplmOO();
                        int DataModel_i21 = this.whjgU;
                        if (UgSSdblux3 >= DataModel_i21) {
                            int i22 = UgSSdblux3 + 1;
                            int[] iArr5 = new int[i22];
                            System.arraycopy(this.f6rOkeW, 0, iArr5, 0, DataModel_i21);
                            this.f6rOkeW = iArr5;
                            this.whjgU = i22;
                        }
                        this.f6rOkeW[UgSSdblux3] = pCMOplmOO3;
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ENUM_INIT_VALUES /* 59 */:
                    case Token.ENUM_INIT_ARRAY /* 60 */:
                    case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                    case Token.ENUM_NEXT /* 62 */:
                        boolean z3 = Ads_z ? 1 : 0;
                        ezDzCv6(i15 - 59, Ads_z ? 1 : 0);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ENUM_ID /* 63 */:
                    case Token.THISFN /* 64 */:
                    case Token.RETURN_RESULT /* 65 */:
                    case Token.ARRAYLIT /* 66 */:
                        boolean Ads_z4 = Ads_z ? 1 : 0;
                        ezDzCv6(i15 - 63, 4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.OBJECTLIT /* 67 */:
                    case Token.GET_REF /* 68 */:
                    case Token.SET_REF /* 69 */:
                    case Token.DEL_REF /* 70 */:
                        boolean z5 = Ads_z ? 1 : 0;
                        ezDzCv6(i15 - 67, 2);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.REF_CALL /* 71 */:
                    case Token.REF_SPECIAL /* 72 */:
                    case Token.YIELD /* 73 */:
                    case Token.STRICT_SETNAME /* 74 */:
                        boolean z6 = Ads_z ? 1 : 0;
                        ezDzCv6(i15 - 71, 3);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.EXP /* 75 */:
                    case Token.DEFAULTNAMESPACE /* 76 */:
                    case Token.ESCXMLATTR /* 77 */:
                    case Token.ESCXMLTEXT /* 78 */:
                        boolean z7 = Ads_z ? 1 : 0;
                        int i23 = i15 - 75;
                        int pCMOplmOO4 = pCMOplmOO();
                        int i24 = this.whjgU;
                        if (i23 >= i24) {
                            int i25 = i15 - 74;
                            int[] iArr6 = new int[i25];
                            System.arraycopy(this.f6rOkeW, 0, iArr6, 0, i24);
                            this.f6rOkeW = iArr6;
                            this.whjgU = i25;
                        }
                        this.f6rOkeW[i23] = pCMOplmOO4;
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.REF_MEMBER /* 79 */:
                    case Token.REF_NS_MEMBER /* 80 */:
                    case Token.REF_NAME /* 81 */:
                    case Token.REF_NS_NAME /* 82 */:
                    case 83:
                    case Token.TRY /* 84 */:
                    case Token.SEMI /* 85 */:
                    case Token.LB /* 86 */:
                        boolean z8 = Ads_z ? 1 : 0;
                        pCMOplmOO();
                        pCMOplmOO();
                        pCMOplmOO();
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.RB /* 87 */:
                    case Token.TO_OBJECT /* 153 */:
                    case Token.TO_DOUBLE /* 154 */:
                    case Token.GET /* 155 */:
                    case Token.SET /* 156 */:
                    case Token.LET /* 157 */:
                    case Token.CONST /* 158 */:
                    case 179:
                    case 194:
                    case 195:
                    case 198:
                    case 199:
                        boolean z9 = Ads_z ? 1 : 0;
                        pCMOplmOO();
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.LC /* 88 */:
                        boolean z10 = Ads_z ? 1 : 0;
                        ADIKda();
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.RC /* 89 */:
                        boolean z11 = Ads_z ? 1 : 0;
                        int pCMOplmOO5 = pCMOplmOO();
                        AAWjF6fH(pCMOplmOO5);
                        AAWjF6fH(pCMOplmOO5);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.LP /* 90 */:
                        boolean z12 = Ads_z ? 1 : 0;
                        int pCMOplmOO6 = pCMOplmOO();
                        int pCMOplmOO7 = pCMOplmOO();
                        AAWjF6fH(pCMOplmOO6);
                        AAWjF6fH(pCMOplmOO7);
                        AAWjF6fH(pCMOplmOO6);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.RP /* 91 */:
                        boolean z13 = Ads_z ? 1 : 0;
                        int pCMOplmOO8 = pCMOplmOO();
                        long ADIKda = ADIKda();
                        AAWjF6fH(pCMOplmOO8);
                        QVd7WzeM(ADIKda);
                        AAWjF6fH(pCMOplmOO8);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.COMMA /* 92 */:
                        boolean z14 = Ads_z ? 1 : 0;
                        long ADIKda2 = ADIKda();
                        QVd7WzeM(ADIKda2);
                        QVd7WzeM(ADIKda2);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 93:
                        boolean z15 = Ads_z ? 1 : 0;
                        long ADIKda3 = ADIKda();
                        int pCMOplmOO9 = pCMOplmOO();
                        QVd7WzeM(ADIKda3);
                        AAWjF6fH(pCMOplmOO9);
                        QVd7WzeM(ADIKda3);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ASSIGN_BITOR /* 94 */:
                        boolean z16 = Ads_z ? 1 : 0;
                        long ADIKda4 = ADIKda();
                        long ADIKda5 = ADIKda();
                        QVd7WzeM(ADIKda4);
                        QVd7WzeM(ADIKda5);
                        QVd7WzeM(ADIKda4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ASSIGN_BITXOR /* 95 */:
                        boolean z17 = Ads_z ? 1 : 0;
                        int pCMOplmOO10 = pCMOplmOO();
                        int pCMOplmOO11 = pCMOplmOO();
                        AAWjF6fH(pCMOplmOO10);
                        AAWjF6fH(pCMOplmOO11);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.IF /* 116 */:
                    case Token.LOOP /* 136 */:
                    case Token.JSR /* 139 */:
                    case Token.USE_STACK /* 142 */:
                    case Token.LOCAL_BLOCK /* 145 */:
                    case Token.SET_REF_OP /* 146 */:
                    case Token.DOTDOT /* 147 */:
                    case 190:
                    case 193:
                        pCMOplmOO();
                        i16 = 1;
                        AAWjF6fH(i16);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ELSE /* 117 */:
                    case Token.BLOCK /* 133 */:
                    case 140:
                    case Token.SETPROP_OP /* 143 */:
                        pCMOplmOO();
                        AAWjF6fH(4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.SWITCH /* 118 */:
                    case Token.LABEL /* 134 */:
                    case Token.EXPR_VOID /* 137 */:
                    case Token.SETELEM_OP /* 144 */:
                        pCMOplmOO();
                        i4 = 2;
                        AAWjF6fH(i4);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.CASE /* 119 */:
                    case Token.TARGET /* 135 */:
                    case Token.EXPR_RESULT /* 138 */:
                    case Token.TYPEOFNAME /* 141 */:
                        pCMOplmOO();
                        i5 = 3;
                        AAWjF6fH(i5);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.SETCONST /* 159 */:
                    case 160:
                    case Token.ARRAYCOMP /* 161 */:
                    case Token.LETEXPR /* 162 */:
                    case Token.WITHEXPR /* 163 */:
                    case Token.DEBUGGER /* 164 */:
                    case Token.COMMENT /* 165 */:
                    case Token.GENEXPR /* 166 */:
                    case 181:
                        boolean z18 = Ads_z ? 1 : 0;
                        pCMOplmOO();
                        pCMOplmOO();
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.ARROW /* 168 */:
                    case Token.YIELD_STAR /* 169 */:
                    case Token.TEMPLATE_CHARS /* 171 */:
                    case 197:
                    default:
                        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i15, "bad opcode: "));
                        break;
                    case 170:
                        boolean z19 = Ads_z ? 1 : 0;
                        int i26 = i11 + 1 + ((~i11) & 3);
                        UgSSdblux = ((((UgSSdblux(i26 + 8, 4) - UgSSdblux(i26 + 4, 4)) + 4) * 4) + i26) - i11;
                        pCMOplmOO();
                        i3 = 5;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
                    case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
                    case 174:
                    case 175:
                    case 176:
                    case 177:
                        boolean z20 = Ads_z ? 1 : 0;
                        this.ul9uLJUM = i10;
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 178:
                        boolean z21 = Ads_z ? 1 : 0;
                        AAWjF6fH(PoseTrack_hIZMnwM.K9OlLG(TqnzqG.YjE2wtb2(((F7gJZig) i6KXN4LPd.ADIKda.getObject(UgSSdblux(i11 + 1, 2))).ezDzCv6), i6KXN4LPd));
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case Context.VERSION_1_8 /* 180 */:
                        boolean z22 = Ads_z ? 1 : 0;
                        pCMOplmOO();
                        AAWjF6fH(PoseTrack_hIZMnwM.K9OlLG(TqnzqG.YjE2wtb2(((F7gJZig) i6KXN4LPd.ADIKda.getObject(UgSSdblux(i11 + 1, 2))).ezDzCv6), i6KXN4LPd));
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 182:
                    case 183:
                    case 184:
                    case 185:
                        boolean z23 = Ads_z ? 1 : 0;
                        F7gJZig f7gJZig = (F7gJZig) i6KXN4LPd.ADIKda.getObject(UgSSdblux(i11 + 1, 2));
                        String str2 = f7gJZig.ezDzCv6;
                        String str3 = f7gJZig.whjgU;
                        int HyZdy = TqnzqG.HyZdy(str2) >>> 16;
                        for (int i27 = 0; i27 < HyZdy; i27++) {
                            pCMOplmOO();
                        }
                        if (i15 != 184 && ((pCMOplmOO2 = (pCMOplmOO = pCMOplmOO()) & 255) == 8 || pCMOplmOO2 == 6)) {
                            if (!"<init>".equals(str3)) {
                                Analytics_xd5R7wH.UgSSdblux("bad instance");
                                break;
                            } else {
                                int HFMOOd6dn2 = pCMOplmOO2 == 8 ? PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW(f7gJZig.f6rOkeW)) : PoseTrack_hIZMnwM.HFMOOd6dn(tqnzqG.rGxYDgGQl);
                                int[] iArr7 = this.f6rOkeW;
                                int i28 = this.whjgU;
                                int i29 = 0;
                                while (i29 < i28) {
                                    int i30 = HFMOOd6dn2;
                                    if (iArr7[i29] == pCMOplmOO) {
                                        iArr7[i29] = i30;
                                    }
                                    i29++;
                                    HFMOOd6dn2 = i30;
                                }
                                int i31 = HFMOOd6dn2;
                                int[] iArr8 = this.ezDzCv6;
                                int i32 = this.ul9uLJUM;
                                for (int i33 = 0; i33 < i32; i33++) {
                                    if (iArr8[i33] == pCMOplmOO) {
                                        iArr8[i33] = i31;
                                    }
                                }
                            }
                        }
                        String YjE2wtb2 = TqnzqG.YjE2wtb2(str2.substring(str2.indexOf(41) + 1));
                        if (!YjE2wtb2.equals("V")) {
                            AAWjF6fH(PoseTrack_hIZMnwM.K9OlLG(YjE2wtb2, i6KXN4LPd));
                        }
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 186:
                        String str4 = (String) i6KXN4LPd.ADIKda.getObject(UgSSdblux(i11 + 1, 2));
                        int HyZdy2 = TqnzqG.HyZdy(str4) >>> 16;
                        boolean z24 = Ads_z ? 1 : 0;
                        for (int i34 = i10; i34 < HyZdy2; i34++) {
                            pCMOplmOO();
                        }
                        String YjE2wtb22 = TqnzqG.YjE2wtb2(str4.substring(str4.indexOf(41) + 1));
                        if (!YjE2wtb22.equals("V")) {
                            AAWjF6fH(PoseTrack_hIZMnwM.K9OlLG(YjE2wtb22, i6KXN4LPd));
                        }
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 187:
                        AAWjF6fH(((65535 & i11) << 8) | 8);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 188:
                        pCMOplmOO();
                        switch (tqnzqG.ADIKda[i11 + 1]) {
                            case 4:
                                c = 'Z';
                                break;
                            case 5:
                                c = 'C';
                                break;
                            case 6:
                                c = 'F';
                                break;
                            case 7:
                                c = 'D';
                                break;
                            case 8:
                                c = 'B';
                                break;
                            case 9:
                                c = 'S';
                                break;
                            case 10:
                                c = 'I';
                                break;
                            case 11:
                                c = 'J';
                                break;
                            default:
                                Analytics_hLre3N.wZgCypW("bad operand");
                                break;
                        }
                        AAWjF6fH(PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW("[" + c)));
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 189:
                        String str5 = (String) i6KXN4LPd.ADIKda.getObject(UgSSdblux(i11 + 1, 2));
                        pCMOplmOO();
                        AAWjF6fH(PoseTrack_hIZMnwM.HFMOOd6dn(i6KXN4LPd.f6rOkeW("[L" + str5 + ';')));
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 191:
                        int pCMOplmOO12 = pCMOplmOO();
                        this.ul9uLJUM = i10;
                        AAWjF6fH(pCMOplmOO12);
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 192:
                        pCMOplmOO();
                        AAWjF6fH(PoseTrack_hIZMnwM.HFMOOd6dn(UgSSdblux(i11 + 1, 2)));
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                    case 196:
                        this.AAWjF6fH = Ads_z;
                        i3 = 5;
                        UgSSdblux = 0;
                        if (UgSSdblux == 0) {
                        }
                        if (this.AAWjF6fH) {
                        }
                        i6 = 0;
                        switch (i15) {
                        }
                        while (i7 < i) {
                        }
                        i11 += UgSSdblux;
                        i10 = i6;
                        Ads_z = 1;
                        break;
                }
                return;
            }
            if (i15 != 167 && i15 != 191 && i15 != 200 && i15 != 176 && i15 != 177) {
                switch (i15) {
                    case 170:
                    case Token.TEMPLATE_CHARS /* 171 */:
                    case Token.TEMPLATE_LITERAL_SUBST /* 172 */:
                    case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
                    case 174:
                        break;
                    default:
                        int i35 = hVxya9.f6rOkeW + 1;
                        HVxya9[] hVxya9Arr2 = this.HFMOOd6dn;
                        if (i35 < hVxya9Arr2.length) {
                            l844Z(hVxya9Arr2[i35]);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public final void whjgU(int i) {
        int i2 = i < this.whjgU ? this.f6rOkeW[i] : 0;
        int i3 = i2 & 255;
        if (i3 == 7 || i3 == 6 || i3 == 8 || i3 == 5) {
            AAWjF6fH(i2);
        } else {
            Analytics_xd5R7wH.UgSSdblux(lwH0w.AAWjF6fH("bad local variable type: ", i2, " at index: ", i));
        }
    }

    public final int yzolvGg(int i) {
        int i2 = i & 255;
        byte[] bArr = this.pCMOplmOO;
        int i3 = this.ADIKda;
        int i4 = i3 + 1;
        this.ADIKda = i4;
        bArr[i3] = (byte) i2;
        if (i2 == 7 || i2 == 8) {
            this.ADIKda = TqnzqG.IexGxNR(bArr, i >>> 8, i4);
        }
        return this.ADIKda;
    }
}
