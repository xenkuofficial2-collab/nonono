package defpackage;

import java.util.Arrays;
import java.util.Collection;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Q7qeeeH2N {
    public int HFMOOd6dn;
    public int UgSSdblux;
    public int pCMOplmOO;
    public long[] f6rOkeW = aJJ4oDESN.f6rOkeW;
    public Object[] whjgU = EffectDef_AzTh91e.ADIKda;
    public long[] ezDzCv6 = Timeline_vOY1MgJ.UgSSdblux;
    public int ul9uLJUM = Integer.MAX_VALUE;
    public int l844Z = Integer.MAX_VALUE;

    public Q7qeeeH2N(int i) {
        if (i >= 0) {
            UgSSdblux(aJJ4oDESN.ul9uLJUM(i));
        } else {
            Analytics_hLre3N.wZgCypW("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean ADIKda(Collection collection) {
        collection.getClass();
        Object[] objArr = this.whjgU;
        int i = this.HFMOOd6dn;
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
                            int i5 = (i2 << 3) + i4;
                            if (!BVWVeKmIb.IlzY9q(collection, objArr[i5])) {
                                pCMOplmOO(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return i != this.HFMOOd6dn;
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
    public final boolean HFMOOd6dn(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & Token.WITH;
        int i4 = this.UgSSdblux;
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
            pCMOplmOO(i);
        }
        return Ads_z;
    }

    public final void UgSSdblux(int i) {
        long[] jArr;
        long[] jArr2;
        int max = i > 0 ? Math.max(7, aJJ4oDESN.ezDzCv6(i)) : 0;
        this.UgSSdblux = max;
        if (max == 0) {
            jArr = aJJ4oDESN.f6rOkeW;
        } else {
            int i2 = ((max + 15) & (-8)) >> 3;
            long[] jArr3 = new long[i2];
            Arrays.fill(jArr3, 0, i2, -9187201950435737472L);
            jArr = jArr3;
        }
        this.f6rOkeW = jArr;
        int i3 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.pCMOplmOO = aJJ4oDESN.f6rOkeW(this.UgSSdblux) - this.HFMOOd6dn;
        this.whjgU = max == 0 ? EffectDef_AzTh91e.ADIKda : new Object[max];
        if (max == 0) {
            jArr2 = Timeline_vOY1MgJ.UgSSdblux;
        } else {
            long[] jArr4 = new long[max];
            Arrays.fill(jArr4, 0, max, 4611686018427387903L);
            jArr2 = jArr4;
        }
        this.ezDzCv6 = jArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Q7qeeeH2N)) {
            return false;
        }
        Q7qeeeH2N q7qeeeH2N = (Q7qeeeH2N) obj;
        if (q7qeeeH2N.HFMOOd6dn != this.HFMOOd6dn) {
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
                        if ((255 & j) < 128 && !q7qeeeH2N.ezDzCv6(objArr[(i << 3) + i3])) {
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
        int i4 = this.UgSSdblux;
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
        int i = this.HFMOOd6dn;
        int ul9uLJUM = ul9uLJUM(obj);
        this.whjgU[ul9uLJUM] = obj;
        long[] jArr = this.ezDzCv6;
        int i2 = this.ul9uLJUM;
        jArr[ul9uLJUM] = (i2 & 2147483647L) | 4611686016279904256L;
        if (i2 != Integer.MAX_VALUE) {
            jArr[i2] = ((ul9uLJUM & 2147483647L) << 31) | (jArr[i2] & (-4611686016279904257L));
        }
        this.ul9uLJUM = ul9uLJUM;
        if (this.l844Z == Integer.MAX_VALUE) {
            this.l844Z = ul9uLJUM;
        }
        return this.HFMOOd6dn != i;
    }

    public final int hashCode() {
        int i = (this.UgSSdblux * 31) + this.HFMOOd6dn;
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
        int i2 = this.UgSSdblux;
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
        this.HFMOOd6dn--;
        long[] jArr = this.f6rOkeW;
        int i2 = this.UgSSdblux;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.whjgU[i] = null;
        long[] jArr2 = this.ezDzCv6;
        long j2 = jArr2[i];
        int i5 = (int) ((j2 >> 31) & 2147483647L);
        int i6 = (int) (j2 & 2147483647L);
        if (i5 != Integer.MAX_VALUE) {
            jArr2[i5] = (jArr2[i5] & (-2147483648L)) | (i6 & 2147483647L);
        } else {
            this.ul9uLJUM = i6;
        }
        if (i6 != Integer.MAX_VALUE) {
            jArr2[i6] = ((i5 & 2147483647L) << 31) | (jArr2[i6] & (-4611686016279904257L));
        } else {
            this.l844Z = i5;
        }
        jArr2[i] = 4611686018427387903L;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.whjgU;
        long[] jArr = this.ezDzCv6;
        int i = this.l844Z;
        int i2 = 0;
        while (true) {
            if (i == Integer.MAX_VALUE) {
                sb.append((CharSequence) "]");
                break;
            }
            int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i2++;
            i = i3;
        }
        return sb.toString();
    }

    public final int ul9uLJUM(Object obj) {
        int i;
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i2 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & Token.WITH;
        int i6 = this.UgSSdblux;
        int i7 = i4 & i6;
        int Ads_i8 = 0;
        while (true) {
            long[] jArr3 = this.f6rOkeW;
            int UI_i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j5 = ((jArr3[UI_i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr3[UI_i9] >>> i10);
            long j6 = i5;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
            while (j8 != 0) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i7) & i6;
                int i11 = i2;
                if (EffectDef_kpF3wsvz.efpUr(this.whjgU[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i2 = i11;
            }
            int i12 = i2;
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                int l844Z = l844Z(i4);
                long j9 = 255;
                if (this.pCMOplmOO != 0 || ((this.f6rOkeW[l844Z >> 3] >> ((l844Z & 7) << 3)) & 255) == 254) {
                    i = 0;
                    j = j6;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i13 = this.UgSSdblux;
                    if (i13 > 8) {
                        c = 31;
                        j3 = 128;
                        if (Long.compareUnsigned(this.HFMOOd6dn * 32, i13 * 25) <= 0) {
                            long[] jArr4 = this.f6rOkeW;
                            if (jArr4 == null) {
                                i = 0;
                                j = j6;
                                j2 = 255;
                            } else {
                                int i14 = this.UgSSdblux;
                                Object[] objArr = this.whjgU;
                                long[] jArr5 = this.ezDzCv6;
                                long[] jArr6 = new long[i14];
                                Arrays.fill(jArr6, 0, i14, 9223372034707292159L);
                                i = 0;
                                int i15 = (i14 + 7) >> 3;
                                int i16 = 0;
                                while (i16 < i15) {
                                    long j10 = j9;
                                    long j11 = jArr4[i16] & (-9187201950435737472L);
                                    int i17 = i16;
                                    jArr4[i17] = ((~j11) + (j11 >>> 7)) & (-72340172838076674L);
                                    i16 = i17 + 1;
                                    j9 = j10;
                                }
                                j2 = j9;
                                int length = jArr4.length;
                                int i18 = length - 1;
                                int i19 = length - 2;
                                jArr4[i19] = (jArr4[i19] & 72057594037927935L) | (-72057594037927936L);
                                jArr4[i18] = jArr4[0];
                                int i20 = 0;
                                while (i20 != i14) {
                                    int DataModel_i21 = i20 >> 3;
                                    int i22 = (i20 & 7) << 3;
                                    long j12 = (jArr4[DataModel_i21] >> i22) & j2;
                                    if (j12 != 128 && j12 == 254) {
                                        Object obj2 = objArr[i20];
                                        int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i12;
                                        int i23 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                        int l844Z2 = l844Z(i23);
                                        int i24 = i23 & i14;
                                        if (((l844Z2 - i24) & i14) / 8 == ((i20 - i24) & i14) / 8) {
                                            int i25 = i14;
                                            Object[] objArr2 = objArr;
                                            jArr4[DataModel_i21] = (jArr4[DataModel_i21] & (~(j2 << i22))) | ((r17 & Token.WITH) << i22);
                                            if (jArr6[i20] == 9223372034707292159L) {
                                                long j13 = i20;
                                                jArr6[i20] = j13 | (j13 << 32);
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i20++;
                                            i14 = i25;
                                            objArr = objArr2;
                                        } else {
                                            int i26 = i14;
                                            Object[] objArr3 = objArr;
                                            int i27 = l844Z2 >> 3;
                                            long j14 = jArr4[i27];
                                            int i28 = (l844Z2 & 7) << 3;
                                            if (((j14 >> i28) & j2) == 128) {
                                                jArr4[i27] = (j14 & (~(j2 << i28))) | ((r17 & Token.WITH) << i28);
                                                jArr4[DataModel_i21] = (jArr4[DataModel_i21] & (~(j2 << i22))) | (128 << i22);
                                                objArr3[l844Z2] = objArr3[i20];
                                                objArr3[i20] = null;
                                                jArr5[l844Z2] = jArr5[i20];
                                                jArr5[i20] = 4611686018427387903L;
                                                int i29 = (int) ((jArr6[i20] >> 32) & 4294967295L);
                                                if (i29 != Integer.MAX_VALUE) {
                                                    j4 = j6;
                                                    jArr6[i29] = l844Z2 | (jArr6[i29] & (-4294967296L));
                                                    jArr6[i20] = (jArr6[i20] & 4294967295L) | (-4294967296L);
                                                } else {
                                                    j4 = j6;
                                                    jArr6[i20] = 9223372032559808512L | l844Z2;
                                                }
                                                jArr6[l844Z2] = (i20 << 32) | 2147483647L;
                                            } else {
                                                j4 = j6;
                                                jArr4[i27] = ((r17 & Token.WITH) << i28) | (j14 & (~(j2 << i28)));
                                                Object obj3 = objArr3[l844Z2];
                                                objArr3[l844Z2] = objArr3[i20];
                                                objArr3[i20] = obj3;
                                                long j15 = jArr5[l844Z2];
                                                jArr5[l844Z2] = jArr5[i20];
                                                jArr5[i20] = j15;
                                                int i30 = (int) ((jArr6[i20] >> 32) & 4294967295L);
                                                if (i30 != Integer.MAX_VALUE) {
                                                    long j16 = l844Z2;
                                                    jArr6[i30] = (jArr6[i30] & (-4294967296L)) | j16;
                                                    jArr6[i20] = (jArr6[i20] & 4294967295L) | (j16 << 32);
                                                } else {
                                                    long j17 = l844Z2;
                                                    jArr6[i20] = j17 | (j17 << 32);
                                                    i30 = i20;
                                                }
                                                jArr6[l844Z2] = (i30 << 32) | i20;
                                                i20--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i20++;
                                            i14 = i26;
                                            objArr = objArr3;
                                            j6 = j4;
                                        }
                                    } else {
                                        i20++;
                                    }
                                }
                                j = j6;
                                this.pCMOplmOO = aJJ4oDESN.f6rOkeW(this.UgSSdblux) - this.HFMOOd6dn;
                                long[] jArr7 = this.ezDzCv6;
                                int length2 = jArr7.length;
                                for (int i31 = 0; i31 < length2; i31++) {
                                    long j18 = jArr7[i31];
                                    jArr7[i31] = (((j18 & (-4611686018427387904L)) | (((int) ((j18 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r4] & 4294967295L))) << 31) | (((int) (j18 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[UI_r6] & 4294967295L));
                                }
                                int i32 = this.ul9uLJUM;
                                if (i32 != Integer.MAX_VALUE) {
                                    this.ul9uLJUM = (int) (jArr6[i32] & 4294967295L);
                                }
                                int i33 = this.l844Z;
                                if (i33 != Integer.MAX_VALUE) {
                                    this.l844Z = (int) (jArr6[i33] & 4294967295L);
                                }
                            }
                            l844Z = l844Z(i4);
                        }
                    } else {
                        c = 31;
                        j3 = 128;
                    }
                    i = 0;
                    j = j6;
                    j2 = 255;
                    int whjgU = aJJ4oDESN.whjgU(this.UgSSdblux);
                    long[] jArr8 = this.f6rOkeW;
                    Object[] objArr4 = this.whjgU;
                    long[] jArr9 = this.ezDzCv6;
                    int i34 = this.UgSSdblux;
                    int[] iArr = new int[i34];
                    UgSSdblux(whjgU);
                    long[] jArr10 = this.f6rOkeW;
                    Object[] objArr5 = this.whjgU;
                    long[] jArr11 = this.ezDzCv6;
                    int i35 = this.UgSSdblux;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr8[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j3) {
                            Object obj4 = objArr4[i36];
                            int hashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i12;
                            int i37 = hashCode3 ^ (hashCode3 << 16);
                            int l844Z3 = l844Z(i37 >>> 7);
                            jArr = jArr10;
                            jArr2 = jArr8;
                            long j19 = i37 & Token.WITH;
                            int i38 = l844Z3 >> 3;
                            int i39 = (l844Z3 & 7) << 3;
                            long j20 = (jArr[i38] & (~(255 << i39))) | (j19 << i39);
                            jArr[i38] = j20;
                            jArr[(((l844Z3 - 7) & i35) + (i35 & 7)) >> 3] = j20;
                            objArr5[l844Z3] = obj4;
                            jArr11[l844Z3] = jArr9[i36];
                            iArr[i36] = l844Z3;
                        } else {
                            jArr = jArr10;
                            jArr2 = jArr8;
                        }
                        i36++;
                        jArr8 = jArr2;
                        jArr10 = jArr;
                    }
                    long[] jArr12 = this.ezDzCv6;
                    int length3 = jArr12.length;
                    for (int i40 = 0; i40 < length3; i40++) {
                        long DataModel_j21 = jArr12[i40];
                        jArr12[i40] = (((DataModel_j21 & (-4611686018427387904L)) | (((int) ((DataModel_j21 >> c) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r4])) << c) | (((int) (DataModel_j21 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[UI_r6]);
                    }
                    int i41 = this.ul9uLJUM;
                    if (i41 != Integer.MAX_VALUE) {
                        this.ul9uLJUM = iArr[i41];
                    }
                    int i42 = this.l844Z;
                    if (i42 != Integer.MAX_VALUE) {
                        this.l844Z = iArr[i42];
                    }
                    l844Z = l844Z(i4);
                }
                this.HFMOOd6dn++;
                int i43 = this.pCMOplmOO;
                long[] jArr13 = this.f6rOkeW;
                int i44 = l844Z >> 3;
                long j22 = jArr13[i44];
                int i45 = (l844Z & 7) << 3;
                if (((j22 >> i45) & j2) == j3) {
                    i = 1;
                }
                this.pCMOplmOO = i43 - i;
                int i46 = this.UgSSdblux;
                long j23 = (j22 & (~(j2 << i45))) | (j << i45);
                jArr13[i44] = j23;
                jArr13[(((l844Z - 7) & i46) + (i46 & 7)) >> 3] = j23;
                return l844Z;
            }
            Ads_i8 += 8;
            i7 = (i7 + Ads_i8) & i6;
            i2 = i12;
        }
    }

    public final void whjgU() {
        this.HFMOOd6dn = 0;
        long[] jArr = this.f6rOkeW;
        if (jArr != aJJ4oDESN.f6rOkeW) {
            vgE25n5N.JYycKj(-9187201950435737472L, jArr);
            long[] jArr2 = this.f6rOkeW;
            int i = this.UgSSdblux;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        vgE25n5N.WfEYtijf(0, this.UgSSdblux, null, this.whjgU);
        vgE25n5N.JYycKj(4611686018427387903L, this.ezDzCv6);
        this.ul9uLJUM = Integer.MAX_VALUE;
        this.l844Z = Integer.MAX_VALUE;
        this.pCMOplmOO = aJJ4oDESN.f6rOkeW(this.UgSSdblux) - this.HFMOOd6dn;
    }
}
