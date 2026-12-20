package defpackage;

import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Gd97N extends Jl9j4PdX {
    public int UgSSdblux;

    public Gd97N(int i) {
        this.f6rOkeW = aJJ4oDESN.f6rOkeW;
        this.whjgU = LIxaRrq7.f6rOkeW;
        this.ezDzCv6 = EffectDef_AzTh91e.ADIKda;
        if (i >= 0) {
            UgSSdblux(aJJ4oDESN.ul9uLJUM(i));
        } else {
            Analytics_hLre3N.wZgCypW("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object HFMOOd6dn(int i) {
        int i2;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & Token.WITH;
        int i5 = this.ul9uLJUM;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.f6rOkeW;
            int Ads_i8 = i6 >> 3;
            int UI_i9 = (i6 & 7) << 3;
            long j = ((jArr[Ads_i8 + 1] << (64 - UI_i9)) & ((-UI_i9) >> 63)) | (jArr[Ads_i8] >>> UI_i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.whjgU[i2] == i) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (i2 < 0) {
            return null;
        }
        this.l844Z--;
        long[] jArr2 = this.f6rOkeW;
        int i10 = this.ul9uLJUM;
        int i11 = i2 >> 3;
        int i12 = (i2 & 7) << 3;
        long j4 = (jArr2[i11] & (~(255 << i12))) | (254 << i12);
        jArr2[i11] = j4;
        jArr2[(((i2 - 7) & i10) + (i10 & 7)) >> 3] = j4;
        Object[] objArr = this.ezDzCv6;
        Object obj = objArr[i2];
        objArr[i2] = null;
        return obj;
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
        this.whjgU = new int[max];
        this.ezDzCv6 = new Object[max];
    }

    public final void ezDzCv6() {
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
        this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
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

    public final void pCMOplmOO(int i, Object obj) {
        int ul9uLJUM = ul9uLJUM(i);
        this.whjgU[ul9uLJUM] = i;
        this.ezDzCv6[ul9uLJUM] = obj;
    }

    public final int ul9uLJUM(int i) {
        long j;
        long j2;
        int i2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int[] iArr;
        Object[] objArr;
        int i3;
        int i4 = -862048943;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i5 = hashCode ^ (hashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & Token.WITH;
        int Ads_i8 = this.ul9uLJUM;
        int UI_i9 = i6 & Ads_i8;
        int i10 = 0;
        while (true) {
            long[] jArr3 = this.f6rOkeW;
            int i11 = UI_i9 >> 3;
            int i12 = (UI_i9 & 7) << 3;
            int i13 = 1;
            long j4 = ((jArr3[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr3[i11] >>> i12);
            long j5 = i7;
            int i14 = i10;
            int i15 = 0;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int numberOfTrailingZeros = (UI_i9 + (Long.numberOfTrailingZeros(j7) >> 3)) & Ads_i8;
                int i16 = i4;
                int i17 = i15;
                if (this.whjgU[numberOfTrailingZeros] == i) {
                    return numberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i4 = i16;
                i15 = i17;
            }
            int i18 = i4;
            int i19 = i15;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int l844Z = l844Z(i6);
                long j8 = 255;
                if (this.UgSSdblux != 0 || ((this.f6rOkeW[l844Z >> 3] >> ((l844Z & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    i2 = 1;
                    j3 = 128;
                } else {
                    int i20 = this.ul9uLJUM;
                    if (i20 > 8) {
                        j3 = 128;
                        if (Long.compareUnsigned(this.l844Z * 32, i20 * 25) <= 0) {
                            long[] jArr4 = this.f6rOkeW;
                            int DataModel_i21 = this.ul9uLJUM;
                            int[] iArr2 = this.whjgU;
                            Object[] objArr2 = this.ezDzCv6;
                            int i22 = (DataModel_i21 + 7) >> 3;
                            int i23 = i19;
                            while (i23 < i22) {
                                long j9 = j8;
                                long j10 = jArr4[i23] & (-9187201950435737472L);
                                jArr4[i23] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i23++;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int y5Wb1RRUB = vgE25n5N.y5Wb1RRUB(jArr4);
                            int i24 = y5Wb1RRUB - 1;
                            long j11 = 72057594037927935L;
                            jArr4[i24] = (jArr4[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[y5Wb1RRUB] = jArr4[i19];
                            int i25 = i19;
                            while (i25 != DataModel_i21) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j12 = (jArr4[i26] >> i27) & j;
                                if (j12 != 128 && j12 == 254) {
                                    int hashCode2 = Integer.hashCode(iArr2[i25]) * i18;
                                    int i28 = hashCode2 ^ (hashCode2 << 16);
                                    int i29 = i28 >>> 7;
                                    int l844Z2 = l844Z(i29);
                                    int i30 = i29 & DataModel_i21;
                                    if (((l844Z2 - i30) & DataModel_i21) / 8 == ((i25 - i30) & DataModel_i21) / 8) {
                                        long j13 = j11;
                                        jArr4[i26] = ((i28 & Token.WITH) << i27) | ((~(j << i27)) & jArr4[i26]);
                                        jArr4[jArr4.length - i13] = (jArr4[i19] & j13) | Long.MIN_VALUE;
                                        i25++;
                                        j11 = j13;
                                    } else {
                                        long j14 = j11;
                                        int i31 = l844Z2 >> 3;
                                        long j15 = jArr4[i31];
                                        int i32 = (l844Z2 & 7) << 3;
                                        if (((j15 >> i32) & j) == 128) {
                                            i3 = i13;
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr4[i31] = ((~(j << i32)) & j15) | ((i28 & Token.WITH) << i32);
                                            jArr4[i26] = (jArr4[i26] & (~(j << i27))) | (128 << i27);
                                            iArr[l844Z2] = iArr[i25];
                                            iArr[i25] = i19;
                                            objArr[l844Z2] = objArr[i25];
                                            objArr[i25] = null;
                                        } else {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            i3 = i13;
                                            jArr4[i31] = ((i28 & Token.WITH) << i32) | ((~(j << i32)) & j15);
                                            int i33 = iArr[l844Z2];
                                            iArr[l844Z2] = iArr[i25];
                                            iArr[i25] = i33;
                                            Object obj = objArr[l844Z2];
                                            objArr[l844Z2] = objArr[i25];
                                            objArr[i25] = obj;
                                            i25--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i19] & j14) | Long.MIN_VALUE;
                                        i25++;
                                        j11 = j14;
                                        i13 = i3;
                                        iArr2 = iArr;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i25++;
                                }
                            }
                            i2 = i13;
                            this.UgSSdblux = aJJ4oDESN.f6rOkeW(this.ul9uLJUM) - this.l844Z;
                            l844Z = l844Z(i6);
                        }
                    } else {
                        j3 = 128;
                    }
                    j = 255;
                    j2 = j5;
                    i2 = 1;
                    int whjgU = aJJ4oDESN.whjgU(this.ul9uLJUM);
                    long[] jArr5 = this.f6rOkeW;
                    int[] iArr3 = this.whjgU;
                    Object[] objArr3 = this.ezDzCv6;
                    int i34 = this.ul9uLJUM;
                    UgSSdblux(whjgU);
                    long[] jArr6 = this.f6rOkeW;
                    int[] iArr4 = this.whjgU;
                    Object[] objArr4 = this.ezDzCv6;
                    int i35 = this.ul9uLJUM;
                    int i36 = i19;
                    while (i36 < i34) {
                        if (((jArr5[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j3) {
                            int i37 = iArr3[i36];
                            int hashCode3 = Integer.hashCode(i37) * i18;
                            int i38 = hashCode3 ^ (hashCode3 << 16);
                            int l844Z3 = l844Z(i38 >>> 7);
                            long j16 = i38 & Token.WITH;
                            int i39 = l844Z3 >> 3;
                            int i40 = (l844Z3 & 7) << 3;
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j17 = (jArr6[i39] & (~(255 << i40))) | (j16 << i40);
                            jArr[i39] = j17;
                            jArr[(((l844Z3 - 7) & i35) + (i35 & 7)) >> 3] = j17;
                            iArr4[l844Z3] = i37;
                            objArr4[l844Z3] = objArr3[i36];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i36++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    l844Z = l844Z(i6);
                }
                this.l844Z++;
                int i41 = this.UgSSdblux;
                long[] jArr7 = this.f6rOkeW;
                int i42 = l844Z >> 3;
                long j18 = jArr7[i42];
                int i43 = (l844Z & 7) << 3;
                if (((j18 >> i43) & j) != j3) {
                    i2 = i19;
                }
                this.UgSSdblux = i41 - i2;
                int i44 = this.ul9uLJUM;
                long j19 = (j18 & (~(j << i43))) | (j2 << i43);
                jArr7[i42] = j19;
                jArr7[(((l844Z - 7) & i44) + (i44 & 7)) >> 3] = j19;
                return l844Z;
            }
            i10 = i14 + 8;
            UI_i9 = (UI_i9 + i10) & Ads_i8;
            i4 = i18;
        }
    }

    public /* synthetic */ Gd97N() {
        this(6);
    }
}
