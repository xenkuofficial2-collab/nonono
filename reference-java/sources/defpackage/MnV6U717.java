package defpackage;

import java.util.Arrays;
import java.util.NoSuchElementException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class MnV6U717 {
    public int UgSSdblux;
    public int[] ezDzCv6;
    public long[] f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public Object[] whjgU;

    public MnV6U717(int i) {
        this.f6rOkeW = aJJ4oDESN.f6rOkeW;
        this.whjgU = EffectDef_AzTh91e.ADIKda;
        this.ezDzCv6 = LIxaRrq7.f6rOkeW;
        if (i >= 0) {
            UgSSdblux(aJJ4oDESN.ul9uLJUM(i));
        } else {
            Analytics_hLre3N.wZgCypW("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void HFMOOd6dn(int i) {
        this.l844Z--;
        long[] jArr = this.f6rOkeW;
        int i2 = this.ul9uLJUM;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.whjgU[i] = null;
    }

    public final void UgSSdblux(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, aJJ4oDESN.ezDzCv6(i)) : 0;
        this.ul9uLJUM = max;
        if (max == 0) {
            jArr = aJJ4oDESN.f6rOkeW;
        } else {
            int i2 = ((max + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.f6rOkeW = jArr;
        int i3 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
        this.whjgU = new Object[max];
        this.ezDzCv6 = new int[max];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MnV6U717)) {
            return false;
        }
        MnV6U717 mnV6U717 = (MnV6U717) obj;
        if (mnV6U717.l844Z != this.l844Z) {
            return false;
        }
        Object[] objArr = this.whjgU;
        int[] iArr = this.ezDzCv6;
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
                            int i5 = iArr[i4];
                            int ul9uLJUM = mnV6U717.ul9uLJUM(obj2);
                            if (ul9uLJUM < 0 || i5 != mnV6U717.ezDzCv6[ul9uLJUM]) {
                                break loop0;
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

    public final int ezDzCv6(Object obj) {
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
                int whjgU = whjgU(i4);
                long j8 = 255;
                if (this.UgSSdblux != 0 || ((this.f6rOkeW[whjgU >> 3] >> ((whjgU & 7) << 3)) & 255) == 254) {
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
                            int[] iArr = this.ezDzCv6;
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
                            long j11 = 72057594037927935L;
                            jArr4[i20] = (jArr4[i20] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[y5Wb1RRUB] = jArr4[0];
                            int DataModel_i21 = 0;
                            while (DataModel_i21 != i16) {
                                int i22 = DataModel_i21 >> 3;
                                int i23 = (DataModel_i21 & 7) << 3;
                                long j12 = (jArr4[i22] >> i23) & j;
                                if (j12 != 128 && j12 == 254) {
                                    Object obj2 = objArr2[DataModel_i21];
                                    int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i13;
                                    int i24 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int whjgU2 = whjgU(i24);
                                    int i25 = i24 & i16;
                                    long j13 = j11;
                                    if (((whjgU2 - i25) & i16) / 8 == ((DataModel_i21 - i25) & i16) / i19) {
                                        jArr4[i22] = ((r8 & Token.WITH) << i23) | (jArr4[i22] & (~(j << i23)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j13) | Long.MIN_VALUE;
                                        DataModel_i21++;
                                        i19 = i19;
                                        j11 = j13;
                                    } else {
                                        int i26 = i19;
                                        int i27 = whjgU2 >> 3;
                                        long j14 = jArr4[i27];
                                        int i28 = (whjgU2 & 7) << 3;
                                        if (((j14 >> i28) & j) == 128) {
                                            i = i16;
                                            objArr = objArr2;
                                            jArr4[i27] = ((~(j << i28)) & j14) | ((r8 & Token.WITH) << i28);
                                            jArr4[i22] = (jArr4[i22] & (~(j << i23))) | (128 << i23);
                                            objArr[whjgU2] = objArr[DataModel_i21];
                                            objArr[DataModel_i21] = null;
                                            iArr[whjgU2] = iArr[DataModel_i21];
                                            iArr[DataModel_i21] = 0;
                                        } else {
                                            i = i16;
                                            objArr = objArr2;
                                            jArr4[i27] = ((r8 & Token.WITH) << i28) | ((~(j << i28)) & j14);
                                            Object obj3 = objArr[whjgU2];
                                            objArr[whjgU2] = objArr[DataModel_i21];
                                            objArr[DataModel_i21] = obj3;
                                            int i29 = iArr[whjgU2];
                                            iArr[whjgU2] = iArr[DataModel_i21];
                                            iArr[DataModel_i21] = i29;
                                            DataModel_i21--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j13) | Long.MIN_VALUE;
                                        DataModel_i21++;
                                        i16 = i;
                                        i19 = i26;
                                        j11 = j13;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    DataModel_i21++;
                                }
                            }
                            this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
                            whjgU = whjgU(i4);
                        }
                    }
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                    int whjgU3 = aJJ4oDESN.whjgU(this.ul9uLJUM);
                    long[] jArr5 = this.f6rOkeW;
                    Object[] objArr3 = this.whjgU;
                    int[] iArr2 = this.ezDzCv6;
                    int i30 = this.ul9uLJUM;
                    UgSSdblux(whjgU3);
                    long[] jArr6 = this.f6rOkeW;
                    Object[] objArr4 = this.whjgU;
                    int[] iArr3 = this.ezDzCv6;
                    int i31 = this.ul9uLJUM;
                    int i32 = 0;
                    while (i32 < i30) {
                        if (((jArr5[i32 >> 3] >> ((i32 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i32];
                            int hashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i13;
                            int i33 = hashCode3 ^ (hashCode3 << 16);
                            int whjgU4 = whjgU(i33 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j15 = i33 & Token.WITH;
                            int i34 = whjgU4 >> 3;
                            int i35 = (whjgU4 & 7) << 3;
                            long j16 = (jArr[i34] & (~(255 << i35))) | (j15 << i35);
                            jArr[i34] = j16;
                            jArr[(((whjgU4 - 7) & i31) + (i31 & 7)) >> 3] = j16;
                            objArr4[whjgU4] = obj4;
                            iArr3[whjgU4] = iArr2[i32];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i32++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    whjgU = whjgU(i4);
                }
                this.l844Z++;
                int i36 = this.UgSSdblux;
                long[] jArr7 = this.f6rOkeW;
                int i37 = whjgU >> 3;
                long j17 = jArr7[i37];
                int i38 = (whjgU & 7) << 3;
                this.UgSSdblux = i36 - (((j17 >> i38) & j) == j3 ? 1 : 0);
                int i39 = this.ul9uLJUM;
                long j18 = (j17 & (~(j << i38))) | (j2 << i38);
                jArr7[i37] = j18;
                jArr7[(((whjgU - 7) & i39) + (i39 & 7)) >> 3] = j18;
                return ~whjgU;
            }
            Ads_i8 += 8;
            i7 = (i7 + Ads_i8) & i6;
            i5 = i11;
            i2 = i13;
        }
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
        vgE25n5N.WfEYtijf(0, this.ul9uLJUM, null, this.whjgU);
        this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
    }

    public final int hashCode() {
        Object[] objArr = this.whjgU;
        int[] iArr = this.ezDzCv6;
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
                        i2 += Integer.hashCode(iArr[i5]) ^ (obj != null ? obj.hashCode() : 0);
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

    public final int l844Z(Object obj) {
        int ul9uLJUM = ul9uLJUM(obj);
        if (ul9uLJUM >= 0) {
            return this.ezDzCv6[ul9uLJUM];
        }
        throw new NoSuchElementException("There Net_is Ads_no key " + obj + " in the map");
    }

    public final void pCMOplmOO(int i, Object obj) {
        int ezDzCv6 = ezDzCv6(obj);
        if (ezDzCv6 < 0) {
            ezDzCv6 = ~ezDzCv6;
        }
        this.whjgU[ezDzCv6] = obj;
        this.ezDzCv6[ezDzCv6] = i;
    }

    public final String toString() {
        if (this.l844Z == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.whjgU;
        int[] iArr = this.ezDzCv6;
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
                            int i6 = iArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i6);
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

    public final int ul9uLJUM(Object obj) {
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & Token.WITH;
        int i4 = this.ul9uLJUM;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.f6rOkeW;
            int i7 = i6 >> 3;
            int Ads_i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - Ads_i8)) & ((-Ads_i8) >> 63)) | (jArr[i7] >>> Ads_i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final int whjgU(int i) {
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

    public /* synthetic */ MnV6U717() {
        this(6);
    }
}
