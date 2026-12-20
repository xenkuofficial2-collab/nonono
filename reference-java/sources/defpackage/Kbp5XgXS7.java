package defpackage;

import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Kbp5XgXS7 {
    public int ezDzCv6;
    public long[] f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public Object[] whjgU;

    public Kbp5XgXS7(int i) {
        this.f6rOkeW = aJJ4oDESN.f6rOkeW;
        this.whjgU = EffectDef_AzTh91e.ADIKda;
        if (i >= 0) {
            UgSSdblux(aJJ4oDESN.ul9uLJUM(i));
        } else {
            Analytics_hLre3N.wZgCypW("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void AAWjF6fH(Kbp5XgXS7 kbp5XgXS7) {
        kbp5XgXS7.getClass();
        Object[] objArr = kbp5XgXS7.whjgU;
        long[] jArr = kbp5XgXS7.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        QVd7WzeM(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ADIKda(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & Token.WITH;
        int i5 = this.ezDzCv6;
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
                } else {
                    j3 &= j3 - 1;
                }
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            yzolvGg(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ETXmI(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & Token.WITH;
        int i4 = this.ezDzCv6;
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
        boolean Ads_z = i >= 0;
        if (Ads_z) {
            yzolvGg(i);
        }
        return Ads_z;
    }

    public final boolean HFMOOd6dn() {
        return this.ul9uLJUM == 0;
    }

    public final void QVd7WzeM(Object obj) {
        this.whjgU[ul9uLJUM(obj)] = obj;
    }

    public final void UgSSdblux(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, aJJ4oDESN.ezDzCv6(i)) : 0;
        this.ezDzCv6 = max;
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
        this.l844Z = aJJ4oDESN.f6rOkeW(this.ezDzCv6) - this.ul9uLJUM;
        this.whjgU = max == 0 ? EffectDef_AzTh91e.ADIKda : new Object[max];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Kbp5XgXS7)) {
            return false;
        }
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) obj;
        if (kbp5XgXS7.ul9uLJUM != this.ul9uLJUM) {
            return false;
        }
        Object[] objArr = this.whjgU;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !kbp5XgXS7.ezDzCv6(objArr[(i << 3) + i3])) {
                            return false;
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
        int i4 = this.ezDzCv6;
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

    public final boolean f6rOkeW(Object obj) {
        int i = this.ul9uLJUM;
        this.whjgU[ul9uLJUM(obj)] = obj;
        return this.ul9uLJUM != i;
    }

    public final int hashCode() {
        int i = (this.ezDzCv6 * 31) + this.ul9uLJUM;
        Object[] objArr = this.whjgU;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i2 << 3) + i4];
                            if (!EffectDef_kpF3wsvz.efpUr(obj, this)) {
                                i += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return i;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public final int l844Z(int i) {
        int i2 = this.ezDzCv6;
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

    public final boolean pCMOplmOO() {
        return this.ul9uLJUM != 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.whjgU;
        long[] jArr = this.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i4];
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
                            i2++;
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
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public final int ul9uLJUM(Object obj) {
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        Object[] objArr;
        int i2;
        int i3 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = hashCode ^ (hashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & Token.WITH;
        int i7 = this.ezDzCv6;
        int Ads_i8 = i5 & i7;
        int UI_i9 = 0;
        while (true) {
            long[] jArr3 = this.f6rOkeW;
            int i10 = Ads_i8 >> 3;
            int i11 = (Ads_i8 & 7) << 3;
            long j4 = ((jArr3[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr3[i10] >>> i11);
            long j5 = i6;
            int i12 = i6;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int numberOfTrailingZeros = (Ads_i8 + (Long.numberOfTrailingZeros(j7) >> 3)) & i7;
                int i13 = i3;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i3 = i13;
            }
            int i14 = i3;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int l844Z = l844Z(i5);
                long j8 = 255;
                if (this.l844Z != 0 || ((this.f6rOkeW[l844Z >> 3] >> ((l844Z & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                } else {
                    int i15 = this.ezDzCv6;
                    if (i15 > 8) {
                        int i16 = 8;
                        if (Long.compareUnsigned(this.ul9uLJUM * 32, i15 * 25) <= 0) {
                            long[] jArr4 = this.f6rOkeW;
                            int i17 = this.ezDzCv6;
                            Object[] objArr2 = this.whjgU;
                            int i18 = (i17 + 7) >> 3;
                            int i19 = 0;
                            j3 = 128;
                            while (i19 < i18) {
                                long j9 = j8;
                                long j10 = jArr4[i19] & (-9187201950435737472L);
                                jArr4[i19] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i19++;
                                i16 = i16;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int i20 = i16;
                            int y5Wb1RRUB = vgE25n5N.y5Wb1RRUB(jArr4);
                            int DataModel_i21 = y5Wb1RRUB - 1;
                            long j11 = 72057594037927935L;
                            jArr4[DataModel_i21] = (jArr4[DataModel_i21] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[y5Wb1RRUB] = jArr4[0];
                            int i22 = 0;
                            while (i22 != i17) {
                                int i23 = i22 >> 3;
                                int i24 = (i22 & 7) << 3;
                                long j12 = (jArr4[i23] >> i24) & j;
                                if (j12 != 128 && j12 == 254) {
                                    Object obj2 = objArr2[i22];
                                    int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i14;
                                    int i25 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int l844Z2 = l844Z(i25);
                                    int i26 = i25 & i17;
                                    if (((l844Z2 - i26) & i17) / i20 == ((i22 - i26) & i17) / i20) {
                                        long j13 = j11;
                                        jArr4[i23] = ((r7 & Token.WITH) << i24) | ((~(j << i24)) & jArr4[i23]);
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j13) | Long.MIN_VALUE;
                                        i22++;
                                        j11 = j13;
                                    } else {
                                        long j14 = j11;
                                        int i27 = l844Z2 >> 3;
                                        long j15 = jArr4[i27];
                                        int i28 = (l844Z2 & 7) << 3;
                                        if (((j15 >> i28) & j) == 128) {
                                            i2 = i20;
                                            i = i17;
                                            objArr = objArr2;
                                            jArr4[i27] = ((~(j << i28)) & j15) | ((r7 & Token.WITH) << i28);
                                            jArr4[i23] = (jArr4[i23] & (~(j << i24))) | (128 << i24);
                                            objArr[l844Z2] = objArr[i22];
                                            objArr[i22] = null;
                                        } else {
                                            i = i17;
                                            objArr = objArr2;
                                            i2 = i20;
                                            jArr4[i27] = ((r7 & Token.WITH) << i28) | ((~(j << i28)) & j15);
                                            Object obj3 = objArr[l844Z2];
                                            objArr[l844Z2] = objArr[i22];
                                            objArr[i22] = obj3;
                                            i22--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j14) | Long.MIN_VALUE;
                                        i22++;
                                        j11 = j14;
                                        i20 = i2;
                                        i17 = i;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i22++;
                                }
                            }
                            this.l844Z = aJJ4oDESN.f6rOkeW(this.ezDzCv6) - this.ul9uLJUM;
                            l844Z = l844Z(i5);
                        }
                    }
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                    int whjgU = aJJ4oDESN.whjgU(this.ezDzCv6);
                    long[] jArr5 = this.f6rOkeW;
                    Object[] objArr3 = this.whjgU;
                    int i29 = this.ezDzCv6;
                    UgSSdblux(whjgU);
                    long[] jArr6 = this.f6rOkeW;
                    Object[] objArr4 = this.whjgU;
                    int i30 = this.ezDzCv6;
                    int i31 = 0;
                    while (i31 < i29) {
                        if (((jArr5[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i31];
                            int hashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i14;
                            int i32 = hashCode3 ^ (hashCode3 << 16);
                            int l844Z3 = l844Z(i32 >>> 7);
                            long j16 = i32 & Token.WITH;
                            int i33 = l844Z3 >> 3;
                            int i34 = (l844Z3 & 7) << 3;
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j17 = (jArr6[i33] & (~(255 << i34))) | (j16 << i34);
                            jArr[i33] = j17;
                            jArr[(((l844Z3 - 7) & i30) + (i30 & 7)) >> 3] = j17;
                            objArr4[l844Z3] = obj4;
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i31++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    l844Z = l844Z(i5);
                }
                this.ul9uLJUM++;
                int i35 = this.l844Z;
                long[] jArr7 = this.f6rOkeW;
                int i36 = l844Z >> 3;
                long j18 = jArr7[i36];
                int i37 = (l844Z & 7) << 3;
                this.l844Z = i35 - (((j18 >> i37) & j) == j3 ? 1 : 0);
                int i38 = this.ezDzCv6;
                long j19 = (j18 & (~(j << i37))) | (j2 << i37);
                jArr7[i36] = j19;
                jArr7[(((l844Z - 7) & i38) + (i38 & 7)) >> 3] = j19;
                return l844Z;
            }
            UI_i9 += 8;
            Ads_i8 = (Ads_i8 + UI_i9) & i7;
            i6 = i12;
            i3 = i14;
        }
    }

    public final void whjgU() {
        this.ul9uLJUM = 0;
        long[] jArr = this.f6rOkeW;
        if (jArr != aJJ4oDESN.f6rOkeW) {
            vgE25n5N.JYycKj(-9187201950435737472L, jArr);
            long[] jArr2 = this.f6rOkeW;
            int i = this.ezDzCv6;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        vgE25n5N.WfEYtijf(0, this.ezDzCv6, null, this.whjgU);
        this.l844Z = aJJ4oDESN.f6rOkeW(this.ezDzCv6) - this.ul9uLJUM;
    }

    public final void yzolvGg(int i) {
        this.ul9uLJUM--;
        long[] jArr = this.f6rOkeW;
        int i2 = this.ezDzCv6;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.whjgU[i] = null;
    }

    public /* synthetic */ Kbp5XgXS7() {
        this(6);
    }
}
