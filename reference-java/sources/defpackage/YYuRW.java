package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class YYuRW {
    public static final gUgBW1mY f6rOkeW = new gUgBW1mY(7);
    public static final LinkedHashMap whjgU = new LinkedHashMap();

    public static F8KzipiH ezDzCv6(rENLZK renlzk, double[] dArr) {
        List<int[]> list = renlzk.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (int[] iArr : list) {
            int length = iArr.length * 2;
            float[] fArr = new float[length];
            for (int i = 0; i < length; i++) {
                fArr[i] = (float) dArr[(i % 2) + (iArr[i / 2] * 2)];
            }
            arrayList.add(fArr);
        }
        return new F8KzipiH(renlzk, dArr, Graphics_yhKfRoIU.DeqBrqJkz(arrayList, JVpAf.ADIKda));
    }

    public static final double[] f6rOkeW(double[] dArr, double[] dArr2, double[] dArr3, double d) {
        int length = dArr.length;
        double[] dArr4 = new double[length];
        int i = 0;
        while (i < length) {
            dArr4[i] = (float) x81uH1X.f6rOkeW(dArr2[i], dArr3[i / 2], r7, dArr[i]);
            i++;
            d = d;
        }
        return dArr4;
    }

    public static final double l844Z(double[] dArr, int i, int i2, int i3) {
        int i4 = i2 * 2;
        double d = dArr[i4];
        int i5 = i * 2;
        double d2 = dArr[i5];
        int i6 = i3 * 2;
        double d3 = dArr[i6 + 1];
        double d4 = dArr[i5 + 1];
        return ((d3 - d4) * (d - d2)) - ((dArr[i6] - d2) * (dArr[i4 + 1] - d4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static F8KzipiH ul9uLJUM(ct5DDcp ct5ddcp, float f, String str) {
        double d;
        boolean Ads_z;
        F8KzipiH ezDzCv6;
        boolean z2;
        boolean z3;
        gUgBW1mY gugbw1my;
        double d2;
        int i;
        List list;
        int i2;
        int[] iArr;
        LinkedHashMap linkedHashMap = whjgU;
        ct5ddcp.getClass();
        str.getClass();
        int JYycKj = ModelVideoImportPipeline.JYycKj(10000.0f * f);
        aKLFkBT aklfkbt = new aKLFkBT(ct5ddcp, JYycKj, str);
        gUgBW1mY gugbw1my2 = f6rOkeW;
        gugbw1my2.DeqBrqJkz();
        try {
            F8KzipiH f8KzipiH = (F8KzipiH) linkedHashMap.remove(aklfkbt);
            if (f8KzipiH != null) {
                linkedHashMap.put(aklfkbt, f8KzipiH);
                gugbw1my2.A05T2PMh();
                return f8KzipiH;
            }
            gugbw1my2.A05T2PMh();
            rENLZK f6rOkeW2 = ct5ddcp.f6rOkeW();
            double d3 = JYycKj / 10000.0d;
            final double[] dArr = f6rOkeW2.f6rOkeW;
            double[] dArr2 = new double[dArr.length];
            final Net_bTOPMZH btopmzh = new Net_bTOPMZH(f6rOkeW2, dArr);
            List list2 = f6rOkeW2.whjgU;
            Iterator it = list2.iterator();
            while (true) {
                int i3 = 1;
                if (!it.hasNext()) {
                    break;
                }
                int[] iArr2 = (int[]) it.next();
                int length = iArr2.length;
                int i4 = 0;
                while (i4 < length) {
                    int i5 = iArr2[((iArr2.length + i4) - i3) % iArr2.length];
                    final int i6 = iArr2[i4];
                    int i7 = i4 + 1;
                    int Ads_i8 = iArr2[i7 % iArr2.length];
                    int UI_i9 = i6 * 2;
                    double d4 = dArr[UI_i9];
                    int i10 = i5 * 2;
                    double d5 = d4 - dArr[i10];
                    int i11 = UI_i9 + 1;
                    double d6 = dArr[i11];
                    double d7 = dArr[i10 + i3];
                    int i12 = i3;
                    double[] dArr3 = dArr;
                    double d8 = d6 - d7;
                    int i13 = Ads_i8 * 2;
                    double Ads_d9 = dArr3[i13] - d4;
                    double Graphics_d10 = dArr3[i13 + 1] - d6;
                    double sqrt = Math.sqrt((d8 * d8) + (d5 * d5));
                    double sqrt2 = Math.sqrt((Graphics_d10 * Graphics_d10) + (Ads_d9 * Ads_d9));
                    if (sqrt != 0.0d && sqrt2 != 0.0d) {
                        double UI_d11 = (-d8) / sqrt;
                        double d12 = d5 / sqrt;
                        double d13 = UI_d11 - (Graphics_d10 / sqrt2);
                        double d14 = (Ads_d9 / sqrt2) + d12;
                        double d15 = (d12 * d14) + (UI_d11 * d13);
                        if (d15 > 1.0E-8d) {
                            double d16 = (d13 * d3) / d15;
                            double d17 = (d14 * d3) / d15;
                            double sqrt3 = Math.sqrt((d17 * d17) + (d16 * d16));
                            if (sqrt3 != 0.0d) {
                                final double d18 = d16 / sqrt3;
                                final double d19 = d17 / sqrt3;
                                gugbw1my = gugbw1my2;
                                d2 = d3;
                                double d20 = d2 * 4.0d;
                                double min = Math.min(sqrt3, d20) / 0.45d;
                                double d21 = dArr3[UI_i9];
                                Net_bTOPMZH btopmzh2 = btopmzh;
                                double UI_d22 = (d18 * min) + d21;
                                double d23 = (min * d19) + dArr3[i11];
                                final DataModel_mkEWRG mkewrg = new DataModel_mkEWRG();
                                mkewrg.ADIKda = Double.POSITIVE_INFINITY;
                                i = i12;
                                btopmzh = btopmzh2;
                                dArr = dArr3;
                                list = list2;
                                i2 = length;
                                iArr = iArr2;
                                btopmzh.LyrUgTu(Math.min(d21, UI_d22), Math.min(dArr3[i11], d23), Math.max(dArr3[UI_i9], UI_d22), Math.max(dArr3[i11], d23), new dLG4I() { // from class: PbItLeR4J
                                    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a0, code lost:
                                    
                                        if (r0 <= 1.00000001d) goto L14;
                                     */
                                    @Override // defpackage.dLG4I
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final Object invoke(Object obj) {
                                        double whjgU2;
                                        int intValue = ((Integer) obj).intValue();
                                        Net_bTOPMZH btopmzh3 = Net_bTOPMZH.this;
                                        int i14 = ((int[]) btopmzh3.ADIKda)[intValue];
                                        int i15 = ((int[]) btopmzh3.AAWjF6fH)[intValue];
                                        int i16 = i6;
                                        if (i14 != i16 && i15 != i16) {
                                            DataModel_mkEWRG mkewrg2 = mkewrg;
                                            double d24 = mkewrg2.ADIKda;
                                            int i17 = i15 * 2;
                                            double[] dArr4 = dArr;
                                            int i18 = i14 * 2;
                                            double d25 = dArr4[i17] - dArr4[i18];
                                            double d26 = dArr4[i17 + 1];
                                            int i19 = i18 + 1;
                                            double d27 = d26 - dArr4[i19];
                                            double d28 = d18;
                                            double d29 = d19;
                                            double d30 = (d28 * d27) - (d29 * d25);
                                            if (Math.abs(d30) > Math.sqrt((d27 * d27) + (d25 * d25)) * 1.0E-10d) {
                                                int i20 = i16 * 2;
                                                double d31 = dArr4[i18] - dArr4[i20];
                                                double d32 = dArr4[i19] - dArr4[i20 + 1];
                                                whjgU2 = H6OWkXZ5h.whjgU(d32, d25, d27 * d31, d30);
                                                double whjgU3 = H6OWkXZ5h.whjgU(d32, d28, d31 * d29, d30);
                                                if (whjgU2 > 1.0E-7d) {
                                                    if (whjgU3 >= -1.0E-8d) {
                                                    }
                                                }
                                            }
                                            whjgU2 = Double.POSITIVE_INFINITY;
                                            mkewrg2.ADIKda = Math.min(d24, whjgU2);
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                });
                                double min2 = Math.min(d20, mkewrg.ADIKda * 0.45d);
                                if (sqrt3 > min2) {
                                    double d24 = min2 / sqrt3;
                                    d16 *= d24;
                                    d17 *= d24;
                                }
                                dArr2[UI_i9] = d16;
                                dArr2[i11] = d17;
                                list2 = list;
                                gugbw1my2 = gugbw1my;
                                i3 = i;
                                i4 = i7;
                                d3 = d2;
                                iArr2 = iArr;
                                length = i2;
                            }
                        }
                    }
                    gugbw1my = gugbw1my2;
                    d2 = d3;
                    iArr = iArr2;
                    i2 = length;
                    dArr = dArr3;
                    i = i12;
                    list = list2;
                    list2 = list;
                    gugbw1my2 = gugbw1my;
                    i3 = i;
                    i4 = i7;
                    d3 = d2;
                    iArr2 = iArr;
                    length = i2;
                }
            }
            gUgBW1mY gugbw1my3 = gugbw1my2;
            List<int[]> list3 = list2;
            boolean Ads_z4 = true;
            int length2 = dArr.length / 2;
            double[] dArr4 = new double[length2];
            int i14 = 0;
            while (true) {
                d = 1.0d;
                if (i14 >= length2) {
                    break;
                }
                dArr4[i14] = 1.0d;
                i14++;
            }
            int i15 = 0;
            loop3: while (true) {
                if (i15 < 24) {
                    double[] f6rOkeW3 = f6rOkeW(dArr, dArr2, dArr4, d);
                    boolean[] whjgU2 = whjgU(f6rOkeW2, f6rOkeW3);
                    for (boolean z5 : whjgU2) {
                        if (z5) {
                            boolean[] copyOf = Arrays.copyOf(whjgU2, whjgU2.length);
                            for (int[] iArr3 : list3) {
                                int length3 = iArr3.length;
                                int i16 = 0;
                                while (i16 < length3) {
                                    if (whjgU2[iArr3[i16]]) {
                                        int length4 = (iArr3.length + i16) - (Ads_z4 ? 1 : 0);
                                        z3 = Ads_z4 ? 1 : 0;
                                        copyOf[iArr3[length4 % iArr3.length]] = z3;
                                        copyOf[iArr3[(i16 + 1) % iArr3.length]] = z3;
                                    } else {
                                        z3 = Ads_z4 ? 1 : 0;
                                    }
                                    i16++;
                                    Ads_z4 = z3;
                                }
                            }
                            boolean z6 = Ads_z4 ? 1 : 0;
                            for (int i17 = 0; i17 < length2; i17++) {
                                if (copyOf[i17]) {
                                    dArr4[i17] = dArr4[i17] * 0.5d;
                                }
                            }
                            i15++;
                            Ads_z4 = z6;
                            d = 1.0d;
                        }
                    }
                    Ads_z = Ads_z4;
                    ezDzCv6 = ezDzCv6(f6rOkeW2, f6rOkeW3);
                    break loop3;
                }
                Ads_z = Ads_z4;
                int i18 = 0;
                double d25 = 1.0d;
                loop10: while (true) {
                    if (i18 >= 20) {
                        ezDzCv6 = ezDzCv6(f6rOkeW2, Arrays.copyOf(dArr, dArr.length));
                        break;
                    }
                    double[] f6rOkeW4 = f6rOkeW(dArr, dArr2, dArr4, d25);
                    for (boolean z7 : whjgU(f6rOkeW2, f6rOkeW4)) {
                        if (z7) {
                            break;
                        }
                    }
                    ezDzCv6 = ezDzCv6(f6rOkeW2, f6rOkeW4);
                    break loop10;
                    d25 *= 0.5d;
                    i18++;
                }
            }
            gugbw1my3.DeqBrqJkz();
            try {
                F8KzipiH f8KzipiH2 = (F8KzipiH) linkedHashMap.remove(aklfkbt);
                if (f8KzipiH2 != null) {
                    linkedHashMap.put(aklfkbt, f8KzipiH2);
                    ezDzCv6 = f8KzipiH2;
                } else {
                    linkedHashMap.put(aklfkbt, ezDzCv6);
                    while (true) {
                        if (linkedHashMap.size() <= 64) {
                            ?? UI_r6 = Ads_z;
                            if (linkedHashMap.size() <= UI_r6) {
                                break;
                            }
                            Collection values = linkedHashMap.values();
                            values.getClass();
                            Iterator it2 = values.iterator();
                            int i19 = 0;
                            while (it2.hasNext()) {
                                i19 += ((F8KzipiH) it2.next()).whjgU.length;
                            }
                            z2 = UI_r6;
                            if (i19 <= 65536) {
                                break;
                            }
                        } else {
                            z2 = Ads_z;
                        }
                        Set keySet = linkedHashMap.keySet();
                        keySet.getClass();
                        linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                        Ads_z = z2;
                    }
                }
                gugbw1my3.A05T2PMh();
                return ezDzCv6;
            } catch (Throwable th) {
                gugbw1my3.A05T2PMh();
                throw th;
            }
        } catch (Throwable th2) {
            gugbw1my2.A05T2PMh();
            throw th2;
        }
    }

    public static boolean[] whjgU(rENLZK renlzk, double[] dArr) {
        double[] dArr2 = dArr;
        double[] dArr3 = renlzk.f6rOkeW;
        boolean[] zArr = new boolean[dArr2.length / 2];
        List<int[]> list = renlzk.whjgU;
        Iterator it = list.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            int[] iArr = (int[]) it.next();
            int length = iArr.length;
            while (i < length) {
                int i2 = iArr[i];
                i++;
                int i3 = iArr[i % iArr.length];
                int i4 = i3 * 2;
                int i5 = i2 * 2;
                double d = (dArr3[i4] - dArr3[i5]) * (dArr2[i4] - dArr2[i5]);
                int i6 = i4 + 1;
                int i7 = i5 + 1;
                if (x81uH1X.LjzdkTaiR(dArr3[i6], dArr3[i7], dArr2[i6] - dArr2[i7], d) <= 0.0d) {
                    zArr[i2] = true;
                    zArr[i3] = true;
                }
            }
        }
        Net_bTOPMZH btopmzh = new Net_bTOPMZH(renlzk, dArr2);
        int[] iArr2 = (int[]) btopmzh.ADIKda;
        int length2 = iArr2.length;
        int Ads_i8 = 0;
        while (Ads_i8 < length2) {
            btopmzh.LyrUgTu(((double[]) btopmzh.QVd7WzeM)[Ads_i8], ((double[]) btopmzh.ETXmI)[Ads_i8], ((double[]) btopmzh.yzolvGg)[Ads_i8], ((double[]) btopmzh.LyrUgTu)[Ads_i8], new RKVTklf(btopmzh, Ads_i8, iArr2[Ads_i8], ((int[]) btopmzh.AAWjF6fH)[Ads_i8], dArr2, zArr));
            Ads_i8++;
            dArr2 = dArr;
        }
        for (int[] iArr3 : list) {
            int length3 = iArr3.length * 2;
            double[] dArr4 = new double[length3];
            for (int UI_i9 = 0; UI_i9 < length3; UI_i9++) {
                dArr4[UI_i9] = dArr3[(UI_i9 % 2) + (iArr3[UI_i9 / 2] * 2)];
            }
            int length4 = iArr3.length * 2;
            double[] dArr5 = new double[length4];
            for (int i10 = 0; i10 < length4; i10++) {
                dArr5[i10] = dArr[(i10 % 2) + (iArr3[i10 / 2] * 2)];
            }
            if (Graphics_yhKfRoIU.K9OlLG(dArr5) * Graphics_yhKfRoIU.K9OlLG(dArr4) <= 0.0d) {
                int length5 = iArr3.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length5) {
                        for (int i12 : iArr3) {
                            zArr[i12] = true;
                        }
                    } else {
                        if (zArr[iArr3[i11]]) {
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        return zArr;
    }
}
