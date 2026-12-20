package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class Upe8kmUnO {
    public int HFMOOd6dn;
    public int UgSSdblux;
    public int ezDzCv6;
    public double[] f6rOkeW;
    public int[] l844Z;
    public int[] ul9uLJUM;
    public double[] whjgU;

    public static final void ul9uLJUM(DataModel_xFIPftT xfipftt, DataModel_EyVXRY eyVXRY, int i, int i2) {
        int i3 = xfipftt.ADIKda + 2;
        int[] iArr = (int[]) eyVXRY.ADIKda;
        if (i3 > iArr.length) {
            eyVXRY.ADIKda = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = (int[]) eyVXRY.ADIKda;
        int i4 = xfipftt.ADIKda;
        int i5 = i4 + 1;
        xfipftt.ADIKda = i5;
        iArr2[i4] = i;
        xfipftt.ADIKda = i4 + 2;
        iArr2[i5] = i2;
    }

    public final void HFMOOd6dn(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int[] iArr = this.ul9uLJUM;
        int Ads_i8 = i * 3;
        iArr[Ads_i8] = i2;
        int UI_i9 = Ads_i8 + 1;
        iArr[UI_i9] = i3;
        int i10 = Ads_i8 + 2;
        iArr[i10] = i4;
        int[] iArr2 = this.l844Z;
        iArr2[Ads_i8] = i5;
        iArr2[UI_i9] = i6;
        iArr2[i10] = i7;
    }

    public final void UgSSdblux(int i, int i2, int i3) {
        if (i < 0) {
            return;
        }
        for (int i4 = 0; i4 < 3; i4++) {
            int[] iArr = this.l844Z;
            int i5 = (3 * i) + i4;
            if (iArr[i5] == i2) {
                iArr[i5] = i3;
                return;
            }
        }
        Analytics_xd5R7wH.UgSSdblux("adjacency broken");
    }

    public final int ezDzCv6(double d, double d2) {
        double d3;
        boolean Ads_z;
        int i;
        int i2;
        int i3 = this.HFMOOd6dn;
        int i4 = 0;
        int i5 = 0;
        while (i4 < 100000) {
            i4++;
            int i6 = 0;
            while (true) {
                if (i6 >= 3) {
                    d3 = 0.0d;
                    Ads_z = false;
                    break;
                }
                int i7 = (i6 + i5) % 3;
                int[] iArr = this.ul9uLJUM;
                int Ads_i8 = i3 * 3;
                int UI_i9 = iArr[((i7 + 1) % 3) + Ads_i8];
                int i10 = iArr[((i7 + 2) % 3) + Ads_i8];
                double[] dArr = this.f6rOkeW;
                double d4 = dArr[UI_i9];
                d3 = 0.0d;
                double[] dArr2 = this.whjgU;
                double d5 = dArr2[UI_i9];
                if (((d2 - d5) * (dArr[i10] - d4)) - ((d - d4) * (dArr2[i10] - d5)) < 0.0d) {
                    i3 = this.l844Z[Ads_i8 + i7];
                    i5++;
                    Ads_z = true;
                    break;
                }
                i6++;
            }
            if (!Ads_z) {
                for (int i11 = 0; i11 < 3; i11++) {
                    int i12 = this.ul9uLJUM[(i3 * 3) + i11];
                    if (Math.abs(this.f6rOkeW[i12] - d) < 1.0E-9d && Math.abs(this.whjgU[i12] - d2) < 1.0E-9d) {
                        return i12;
                    }
                }
                int i13 = this.ezDzCv6;
                double[] dArr3 = this.f6rOkeW;
                if (i13 >= dArr3.length) {
                    this.f6rOkeW = Arrays.copyOf(dArr3, dArr3.length * 2);
                    double[] dArr4 = this.whjgU;
                    this.whjgU = Arrays.copyOf(dArr4, dArr4.length * 2);
                }
                double[] dArr5 = this.f6rOkeW;
                int i14 = this.ezDzCv6;
                dArr5[i14] = d;
                this.whjgU[i14] = d2;
                this.ezDzCv6 = i14 + 1;
                int i15 = 0;
                int i16 = -1;
                while (i15 < 3) {
                    int[] iArr2 = this.ul9uLJUM;
                    int i17 = i3 * 3;
                    int i18 = i15 + 1;
                    int i19 = iArr2[(i18 % 3) + i17];
                    int i20 = iArr2[((i15 + 2) % 3) + i17];
                    double[] dArr6 = this.f6rOkeW;
                    double d6 = dArr6[i20];
                    double d7 = dArr6[i19];
                    double d8 = d6 - d7;
                    double[] dArr7 = this.whjgU;
                    double Ads_d9 = dArr7[i20];
                    double Graphics_d10 = dArr7[i19];
                    double UI_d11 = Ads_d9 - Graphics_d10;
                    if (Math.abs(((d2 - Graphics_d10) * d8) - ((d - d7) * UI_d11)) <= ((UI_d11 * UI_d11) + (d8 * d8)) * 1.0E-12d) {
                        i16 = i15;
                    }
                    i15 = i18;
                }
                DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                eyVXRY.ADIKda = new int[64];
                DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                int[] iArr3 = this.ul9uLJUM;
                if (i16 < 0) {
                    int DataModel_i21 = i3 * 3;
                    int i22 = iArr3[DataModel_i21];
                    int i23 = DataModel_i21 + 1;
                    int i24 = iArr3[i23];
                    int i25 = DataModel_i21 + 2;
                    int i26 = iArr3[i25];
                    int[] iArr4 = this.l844Z;
                    int i27 = iArr4[DataModel_i21];
                    int i28 = iArr4[i23];
                    int i29 = iArr4[i25];
                    int l844Z = l844Z();
                    int l844Z2 = l844Z();
                    HFMOOd6dn(i3, i22, i24, i14, l844Z, l844Z2, i29);
                    int i30 = i3;
                    HFMOOd6dn(l844Z, i24, i26, i14, l844Z2, i30, i27);
                    HFMOOd6dn(l844Z2, i26, i22, i14, i30, l844Z, i28);
                    UgSSdblux(i27, i30, l844Z);
                    UgSSdblux(i28, i30, l844Z2);
                    ul9uLJUM(xfipftt, eyVXRY, i30, 2);
                    ul9uLJUM(xfipftt, eyVXRY, l844Z, 2);
                    ul9uLJUM(xfipftt, eyVXRY, l844Z2, 2);
                    this.HFMOOd6dn = i30;
                    i = i14;
                } else {
                    int i31 = i3 * 3;
                    int i32 = i31 + i16;
                    int i33 = iArr3[i32];
                    int i34 = ((i16 + 1) % 3) + i31;
                    int i35 = i16;
                    int i36 = iArr3[i34];
                    int i37 = ((i35 + 2) % 3) + i31;
                    int i38 = iArr3[i37];
                    int[] iArr5 = this.l844Z;
                    int i39 = iArr5[i34];
                    int i40 = iArr5[i37];
                    int i41 = iArr5[i32];
                    if (i41 < 0) {
                        Analytics_xd5R7wH.UgSSdblux("point on hull edge");
                        return 0;
                    }
                    int i42 = 0;
                    while (true) {
                        if (i42 >= 3) {
                            i42 = -1;
                            break;
                        }
                        if (this.l844Z[(i41 * 3) + i42] == i3) {
                            break;
                        }
                        i42++;
                    }
                    int i43 = i41 * 3;
                    int i44 = this.ul9uLJUM[i43 + i42];
                    int[] iArr6 = this.l844Z;
                    int i45 = iArr6[((i42 + 2) % 3) + i43];
                    int i46 = iArr6[((i42 + 1) % 3) + i43];
                    int l844Z3 = l844Z();
                    int l844Z4 = l844Z();
                    HFMOOd6dn(i3, i33, i36, i14, l844Z4, i41, i40);
                    int i47 = i3;
                    HFMOOd6dn(i41, i33, i14, i38, l844Z3, i39, i47);
                    HFMOOd6dn(l844Z3, i44, i38, i14, i41, l844Z4, i45);
                    HFMOOd6dn(l844Z4, i44, i14, i36, i47, i46, l844Z3);
                    i = i14;
                    UgSSdblux(i39, i47, i41);
                    UgSSdblux(i45, i41, l844Z3);
                    UgSSdblux(i46, i41, l844Z4);
                    ul9uLJUM(xfipftt, eyVXRY, i47, 2);
                    ul9uLJUM(xfipftt, eyVXRY, i41, 1);
                    ul9uLJUM(xfipftt, eyVXRY, l844Z3, 2);
                    ul9uLJUM(xfipftt, eyVXRY, l844Z4, 1);
                    this.HFMOOd6dn = i47;
                }
                while (true) {
                    int i48 = xfipftt.ADIKda;
                    if (i48 <= 0) {
                        return i;
                    }
                    int[] iArr7 = (int[]) eyVXRY.ADIKda;
                    int i49 = i48 - 1;
                    xfipftt.ADIKda = i49;
                    int i50 = iArr7[i49];
                    int DataModel_i51 = i48 - 2;
                    xfipftt.ADIKda = DataModel_i51;
                    int UI_i52 = iArr7[DataModel_i51];
                    int i53 = UI_i52 * 3;
                    int i54 = i53 + i50;
                    if (this.ul9uLJUM[i54] == i && (i2 = this.l844Z[i54]) >= 0) {
                        int i55 = 0;
                        while (true) {
                            if (i55 >= 3) {
                                i55 = -1;
                                break;
                            }
                            if (this.l844Z[(i2 * 3) + i55] == UI_i52) {
                                break;
                            }
                            i55++;
                        }
                        int[] iArr8 = this.ul9uLJUM;
                        int i56 = i2 * 3;
                        int i57 = iArr8[i56 + i55];
                        int i58 = iArr8[i53];
                        int i59 = iArr8[i53 + 1];
                        int i60 = iArr8[i53 + 2];
                        double[] dArr8 = this.f6rOkeW;
                        double d12 = dArr8[i58];
                        double[] dArr9 = this.whjgU;
                        double d13 = dArr9[i58];
                        double d14 = dArr8[i59];
                        double d15 = dArr9[i59];
                        double d16 = dArr8[i60];
                        double d17 = dArr9[i60];
                        double d18 = dArr8[i57];
                        double d19 = dArr9[i57];
                        double d20 = d12 - d18;
                        double d21 = d13 - d19;
                        double UI_d22 = d14 - d18;
                        double d23 = d15 - d19;
                        double d24 = d16 - d18;
                        double d25 = d17 - d19;
                        if ((((d20 * d23) - (UI_d22 * d21)) * ((d25 * d25) + (d24 * d24))) + (((d24 * d21) - (d20 * d25)) * ((d23 * d23) + (UI_d22 * UI_d22))) + lwH0w.f6rOkeW(d24, d23, UI_d22 * d25, (d21 * d21) + (d20 * d20)) > d3) {
                            int i61 = iArr8[i54];
                            int i62 = ((i50 + 1) % 3) + i53;
                            int i63 = iArr8[i62];
                            int i64 = ((i50 + 2) % 3) + i53;
                            int i65 = iArr8[i64];
                            int[] iArr9 = this.l844Z;
                            int i66 = iArr9[i62];
                            int i67 = iArr9[i64];
                            int i68 = iArr9[((i55 + 1) % 3) + i56];
                            int i69 = iArr9[((i55 + 2) % 3) + i56];
                            HFMOOd6dn(UI_i52, i61, i63, i57, i68, i2, i67);
                            HFMOOd6dn(i2, i61, i57, i65, i69, i66, UI_i52);
                            UgSSdblux(i68, i2, UI_i52);
                            UgSSdblux(i66, UI_i52, i2);
                            ul9uLJUM(xfipftt, eyVXRY, UI_i52, 0);
                            ul9uLJUM(xfipftt, eyVXRY, i2, 0);
                        }
                    }
                }
            } else if (i3 < 0) {
                Analytics_xd5R7wH.UgSSdblux("walked off the hull");
                return 0;
            }
        }
        Analytics_xd5R7wH.UgSSdblux("walk did not terminate");
        return 0;
    }

    public final Graphics_o35Jb f6rOkeW(ArrayList arrayList, double[] dArr) {
        int i;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            i = 2;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            double[] dArr2 = (double[]) obj;
            int length = dArr2.length / 2;
            int[] iArr = new int[length];
            int i4 = 0;
            while (i4 < length) {
                int i5 = i4 * 2;
                iArr[i4] = ezDzCv6(dArr2[i5], dArr2[i5 + 1]);
                i4++;
                i3 = i3;
            }
            arrayList3.add(iArr);
        }
        int length2 = dArr.length / 2;
        for (int i6 = 0; i6 < length2; i6++) {
            int i7 = i6 * 2;
            ezDzCv6(dArr[i7], dArr[i7 + 1]);
        }
        int Ads_i8 = 0;
        while (true) {
            long[] whjgU = whjgU();
            arrayList2 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            int UI_i9 = 0;
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList3.get(i10);
                i10++;
                int[] iArr2 = (int[]) obj2;
                int[] iArr3 = new int[iArr2.length * i];
                int length3 = iArr2.length;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length3) {
                    int i13 = iArr2[i11];
                    i11++;
                    int i14 = i;
                    int i15 = iArr2[i11 % iArr2.length];
                    int i16 = i12 + 2;
                    int i17 = Ads_i8;
                    if (i16 > iArr3.length) {
                        iArr3 = Arrays.copyOf(iArr3, iArr3.length * 2);
                    }
                    int i18 = i12 + 1;
                    iArr3[i12] = i13;
                    ArrayList arrayList4 = arrayList3;
                    if (i13 == i15 || Graphics_ucfY3hUbt.LjzdkTaiR(Graphics_ucfY3hUbt.rj2oTU(i13, i15), whjgU)) {
                        i12 = i18;
                    } else {
                        double[] dArr3 = this.f6rOkeW;
                        double d = (dArr3[i13] + dArr3[i15]) / 2.0d;
                        double[] dArr4 = this.whjgU;
                        iArr3[i18] = ezDzCv6(d, (dArr4[i13] + dArr4[i15]) / 2.0d);
                        UI_i9++;
                        i12 = i16;
                    }
                    Ads_i8 = i17;
                    arrayList3 = arrayList4;
                    i = i14;
                }
                arrayList2.add(Arrays.copyOf(iArr3, i12));
                Ads_i8 = Ads_i8;
            }
            int i19 = Ads_i8;
            i2 = i;
            if (UI_i9 == 0) {
                break;
            }
            Ads_i8 = i19 + 1;
            if (Ads_i8 >= 20) {
                long[] whjgU2 = whjgU();
                Iterator it = arrayList2.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    int[] iArr4 = (int[]) next;
                    int length4 = iArr4.length;
                    int i20 = 0;
                    while (i20 < length4) {
                        int DataModel_i21 = iArr4[i20];
                        i20++;
                        if (!Graphics_ucfY3hUbt.LjzdkTaiR(Graphics_ucfY3hUbt.rj2oTU(DataModel_i21, iArr4[i20 % iArr4.length]), whjgU2)) {
                            return null;
                        }
                    }
                }
            } else {
                arrayList3 = arrayList2;
                i = i2;
            }
        }
        int i22 = this.ezDzCv6 - 3;
        double[] dArr5 = new double[i22];
        double[] dArr6 = new double[i22];
        for (int i23 = 0; i23 < i22; i23++) {
            int i24 = i23 + 3;
            dArr5[i23] = this.f6rOkeW[i24];
            dArr6[i23] = this.whjgU[i24];
        }
        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size3 = arrayList2.size();
        int i25 = 0;
        while (i25 < size3) {
            Object obj3 = arrayList2.get(i25);
            i25++;
            int length5 = ((int[]) obj3).length;
            int[] iArr5 = new int[length5];
            for (int i26 = 0; i26 < length5; i26++) {
                iArr5[i26] = r3[i26] - 3;
            }
            arrayList5.add(iArr5);
        }
        int i27 = this.UgSSdblux;
        int i28 = 0;
        int i29 = 0;
        while (i28 < i27) {
            int[] iArr6 = this.ul9uLJUM;
            int i30 = i28 * 3;
            int i31 = i2;
            if (iArr6[i30] > i31 && iArr6[i30 + 1] > i31 && iArr6[i30 + 2] > i31) {
                i29++;
            }
            i28++;
            i2 = 2;
        }
        int[] iArr7 = new int[i29 * 3];
        int i32 = this.UgSSdblux;
        int i33 = 0;
        for (int i34 = 0; i34 < i32; i34++) {
            int[] iArr8 = this.ul9uLJUM;
            int i35 = i34 * 3;
            int i36 = iArr8[i35];
            int i37 = iArr8[i35 + 1];
            int i38 = iArr8[i35 + 2];
            if (i36 > 2 && i37 > 2 && i38 > 2) {
                iArr7[i33] = i36 - 3;
                int i39 = i33 + 2;
                iArr7[i33 + 1] = i37 - 3;
                i33 += 3;
                iArr7[i39] = i38 - 3;
            }
        }
        return new Graphics_o35Jb(dArr5, dArr6, i22, iArr7, arrayList5);
    }

    public final int l844Z() {
        int i = (this.UgSSdblux + 1) * 3;
        int[] iArr = this.ul9uLJUM;
        if (i > iArr.length) {
            this.ul9uLJUM = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.l844Z;
            this.l844Z = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int i2 = this.UgSSdblux;
        this.UgSSdblux = i2 + 1;
        int[] iArr3 = this.ul9uLJUM;
        int i3 = i2 * 3;
        iArr3[i3] = 0;
        int i4 = i3 + 1;
        iArr3[i4] = 0;
        int i5 = i3 + 2;
        iArr3[i5] = 0;
        int[] iArr4 = this.l844Z;
        iArr4[i3] = -1;
        iArr4[i4] = -1;
        iArr4[i5] = -1;
        return i2;
    }

    public final long[] whjgU() {
        int i = this.UgSSdblux;
        long[] jArr = new long[i * 3];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int[] iArr = this.ul9uLJUM;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            int i6 = iArr[i4 + 1];
            int i7 = iArr[i4 + 2];
            jArr[i2] = Graphics_ucfY3hUbt.rj2oTU(i5, i6);
            int Ads_i8 = i2 + 2;
            jArr[i2 + 1] = Graphics_ucfY3hUbt.rj2oTU(i6, i7);
            i2 += 3;
            jArr[Ads_i8] = Graphics_ucfY3hUbt.rj2oTU(i7, i5);
        }
        vgE25n5N.ZcicS(jArr);
        return jArr;
    }
}
