package defpackage;

import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class J0ipPBO {
    public int UgSSdblux;
    public Object[] ezDzCv6;
    public long[] f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public Object[] whjgU;

    public J0ipPBO(int i) {
        this.f6rOkeW = aJJ4oDESN.f6rOkeW;
        Object[] objArr = EffectDef_AzTh91e.ADIKda;
        this.whjgU = objArr;
        this.ezDzCv6 = objArr;
        if (i >= 0) {
            pCMOplmOO(aJJ4oDESN.ul9uLJUM(i));
        } else {
            Analytics_hLre3N.wZgCypW("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean AAWjF6fH() {
        return this.l844Z != 0;
    }

    public final boolean ADIKda() {
        return this.l844Z == 0;
    }

    public final Object ETXmI(int i) {
        this.l844Z--;
        long[] jArr = this.f6rOkeW;
        int i2 = this.ul9uLJUM;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.whjgU[i] = null;
        Object[] objArr = this.ezDzCv6;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object HFMOOd6dn(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & Token.WITH;
        int i5 = this.ul9uLJUM;
        int i6 = i3 >>> 7;
        loop0: while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.f6rOkeW;
            int Ads_i8 = i7 >> 3;
            int UI_i9 = (i7 & 7) << 3;
            long j = ((jArr[Ads_i8 + 1] << (64 - UI_i9)) & ((-UI_i9) >> 63)) | (jArr[Ads_i8] >>> UI_i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            return this.ezDzCv6[i];
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object QVd7WzeM(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & Token.WITH;
        int i5 = this.ul9uLJUM;
        int i6 = i3 >>> 7;
        loop0: while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.f6rOkeW;
            int Ads_i8 = i7 >> 3;
            int UI_i9 = (i7 & 7) << 3;
            long j = ((jArr[Ads_i8 + 1] << (64 - UI_i9)) & ((-UI_i9) >> 63)) | (jArr[Ads_i8] >>> UI_i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            return ETXmI(i);
        }
        return null;
    }

    public final int UgSSdblux(Object obj) {
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        Object[] objArr;
        int i2 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & Token.WITH;
        int i6 = this.ul9uLJUM;
        int i7 = i4 & i6;
        int Ads_i8 = 0;
        while (true) {
            long[] jArr3 = this.f6rOkeW;
            int UI_i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr3[UI_i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr3[UI_i9] >>> i10);
            long j5 = i5;
            int i11 = i5;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                int i12 = i2;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i2 = i12;
            }
            int i13 = i2;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int l844Z = l844Z(i4);
                long j8 = 255;
                if (this.UgSSdblux != 0 || ((this.f6rOkeW[l844Z >> 3] >> ((l844Z & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                } else {
                    int i14 = this.ul9uLJUM;
                    if (i14 > 8) {
                        int i15 = 8;
                        if (Long.compareUnsigned(this.l844Z * 32, i14 * 25) <= 0) {
                            long[] jArr4 = this.f6rOkeW;
                            int i16 = this.ul9uLJUM;
                            Object[] objArr2 = this.whjgU;
                            Object[] objArr3 = this.ezDzCv6;
                            j3 = 128;
                            int i17 = (i16 + 7) >> 3;
                            int i18 = 0;
                            while (i18 < i17) {
                                long j9 = j8;
                                long j10 = jArr4[i18] & (-9187201950435737472L);
                                jArr4[i18] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i18++;
                                i15 = i15;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int i19 = i15;
                            int y5Wb1RRUB = vgE25n5N.y5Wb1RRUB(jArr4);
                            int i20 = y5Wb1RRUB - 1;
                            jArr4[i20] = (jArr4[i20] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[y5Wb1RRUB] = jArr4[0];
                            int DataModel_i21 = 0;
                            while (DataModel_i21 != i16) {
                                int i22 = DataModel_i21 >> 3;
                                int i23 = (DataModel_i21 & 7) << 3;
                                long j11 = (jArr4[i22] >> i23) & j;
                                if (j11 != 128 && j11 == 254) {
                                    Object obj2 = objArr2[DataModel_i21];
                                    int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i13;
                                    int i24 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int l844Z2 = l844Z(i24);
                                    int i25 = i24 & i16;
                                    if (((l844Z2 - i25) & i16) / i19 == ((DataModel_i21 - i25) & i16) / i19) {
                                        jArr4[i22] = ((r8 & Token.WITH) << i23) | (jArr4[i22] & (~(j << i23)));
                                        jArr4[jArr4.length - 1] = jArr4[0];
                                        DataModel_i21++;
                                        i19 = i19;
                                    } else {
                                        int i26 = i19;
                                        int i27 = l844Z2 >> 3;
                                        long j12 = jArr4[i27];
                                        int i28 = (l844Z2 & 7) << 3;
                                        if (((j12 >> i28) & j) == 128) {
                                            i = i16;
                                            objArr = objArr2;
                                            jArr4[i27] = ((~(j << i28)) & j12) | ((r8 & Token.WITH) << i28);
                                            jArr4[i22] = (jArr4[i22] & (~(j << i23))) | (128 << i23);
                                            objArr[l844Z2] = objArr[DataModel_i21];
                                            objArr[DataModel_i21] = null;
                                            objArr3[l844Z2] = objArr3[DataModel_i21];
                                            objArr3[DataModel_i21] = null;
                                        } else {
                                            i = i16;
                                            objArr = objArr2;
                                            jArr4[i27] = ((r8 & Token.WITH) << i28) | ((~(j << i28)) & j12);
                                            Object obj3 = objArr[l844Z2];
                                            objArr[l844Z2] = objArr[DataModel_i21];
                                            objArr[DataModel_i21] = obj3;
                                            Object obj4 = objArr3[l844Z2];
                                            objArr3[l844Z2] = objArr3[DataModel_i21];
                                            objArr3[DataModel_i21] = obj4;
                                            DataModel_i21--;
                                        }
                                        jArr4[jArr4.length - 1] = jArr4[0];
                                        DataModel_i21++;
                                        i19 = i26;
                                        i16 = i;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    DataModel_i21++;
                                }
                            }
                            this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
                            l844Z = l844Z(i4);
                        }
                    }
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                    int whjgU = aJJ4oDESN.whjgU(this.ul9uLJUM);
                    long[] jArr5 = this.f6rOkeW;
                    Object[] objArr4 = this.whjgU;
                    Object[] objArr5 = this.ezDzCv6;
                    int i29 = this.ul9uLJUM;
                    pCMOplmOO(whjgU);
                    long[] jArr6 = this.f6rOkeW;
                    Object[] objArr6 = this.whjgU;
                    Object[] objArr7 = this.ezDzCv6;
                    int i30 = this.ul9uLJUM;
                    int i31 = 0;
                    while (i31 < i29) {
                        if (((jArr5[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                            Object obj5 = objArr4[i31];
                            int hashCode3 = (obj5 != null ? obj5.hashCode() : 0) * i13;
                            int i32 = hashCode3 ^ (hashCode3 << 16);
                            int l844Z3 = l844Z(i32 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j13 = i32 & Token.WITH;
                            int i33 = l844Z3 >> 3;
                            int i34 = (l844Z3 & 7) << 3;
                            long j14 = (jArr[i33] & (~(255 << i34))) | (j13 << i34);
                            jArr[i33] = j14;
                            jArr[(((l844Z3 - 7) & i30) + (i30 & 7)) >> 3] = j14;
                            objArr6[l844Z3] = obj5;
                            objArr7[l844Z3] = objArr5[i31];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i31++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    l844Z = l844Z(i4);
                }
                this.l844Z++;
                int i35 = this.UgSSdblux;
                long[] jArr7 = this.f6rOkeW;
                int i36 = l844Z >> 3;
                long j15 = jArr7[i36];
                int i37 = (l844Z & 7) << 3;
                this.UgSSdblux = i35 - (((j15 >> i37) & j) == j3 ? 1 : 0);
                int i38 = this.ul9uLJUM;
                long j16 = (j15 & (~(j << i37))) | (j2 << i37);
                jArr7[i36] = j16;
                jArr7[(((l844Z - 7) & i38) + (i38 & 7)) >> 3] = j16;
                return ~l844Z;
            }
            Ads_i8 += 8;
            i7 = (i7 + Ads_i8) & i6;
            i5 = i11;
            i2 = i13;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J0ipPBO)) {
            return false;
        }
        J0ipPBO j0ipPBO = (J0ipPBO) obj;
        if (j0ipPBO.l844Z != this.l844Z) {
            return false;
        }
        Object[] objArr = this.whjgU;
        Object[] objArr2 = this.ezDzCv6;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (j0ipPBO.HFMOOd6dn(obj2) != null || !j0ipPBO.ezDzCv6(obj2)) {
                                    break loop0;
                                }
                            } else if (!obj3.equals(j0ipPBO.HFMOOd6dn(obj2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ezDzCv6(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & Token.WITH;
        int i4 = this.ul9uLJUM;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f6rOkeW;
            int i7 = i5 >> 3;
            int Ads_i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - Ads_i8)) & ((-Ads_i8) >> 63)) | (jArr[i7] >>> Ads_i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    public final void f6rOkeW() {
        this.l844Z = 0;
        long[] jArr = this.f6rOkeW;
        if (jArr != aJJ4oDESN.f6rOkeW) {
            vgE25n5N.JYycKj(-9187201950435737472L, jArr);
            long[] jArr2 = this.f6rOkeW;
            int i = this.ul9uLJUM;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        vgE25n5N.WfEYtijf(0, this.ul9uLJUM, null, this.ezDzCv6);
        vgE25n5N.WfEYtijf(0, this.ul9uLJUM, null, this.whjgU);
        this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
    }

    public final int hashCode() {
        Object[] objArr = this.whjgU;
        Object[] objArr2 = this.ezDzCv6;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = (i << 3) + i4;
                        Object obj = objArr[i5];
                        Object obj2 = objArr2[i5];
                        i2 += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return i2;
                }
            }
            if (i == length) {
                return i2;
            }
            i++;
        }
    }

    public final int l844Z(int i) {
        int i2 = this.ul9uLJUM;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.f6rOkeW;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final void pCMOplmOO(int i) {
        long[] jArr;
        Object[] objArr = EffectDef_AzTh91e.ADIKda;
        int max = i > 0 ? Math.max(7, aJJ4oDESN.ezDzCv6(i)) : 0;
        this.ul9uLJUM = max;
        if (max == 0) {
            jArr = aJJ4oDESN.f6rOkeW;
        } else {
            int i2 = ((max + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            int i3 = max >> 3;
            long j = 255 << ((max & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j)) | j;
            jArr = jArr2;
        }
        this.f6rOkeW = jArr;
        this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
        this.whjgU = max == 0 ? objArr : new Object[max];
        if (max != 0) {
            objArr = new Object[max];
        }
        this.ezDzCv6 = objArr;
    }

    public final String toString() {
        if (ADIKda()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.whjgU;
        Object[] objArr2 = this.ezDzCv6;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i2++;
                            if (i2 < this.l844Z) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean ul9uLJUM(Object obj) {
        Object[] objArr = this.ezDzCv6;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && EffectDef_kpF3wsvz.efpUr(obj, objArr[(i << 3) + i3])) {
                            return true;
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean whjgU(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & Token.WITH;
        int i4 = this.ul9uLJUM;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f6rOkeW;
            int i7 = i5 >> 3;
            int Ads_i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - Ads_i8)) & ((-Ads_i8) >> 63)) | (jArr[i7] >>> Ads_i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    public final void yzolvGg(Object obj, Object obj2) {
        int UgSSdblux = UgSSdblux(obj);
        if (UgSSdblux < 0) {
            UgSSdblux = ~UgSSdblux;
        }
        this.whjgU[UgSSdblux] = obj;
        this.ezDzCv6[UgSSdblux] = obj2;
    }

    public /* synthetic */ J0ipPBO() {
        this(6);
    }
}
