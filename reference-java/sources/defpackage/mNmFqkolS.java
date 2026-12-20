package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class mNmFqkolS {
    public final double ezDzCv6;
    public final rzbHbRb f6rOkeW;
    public final double ul9uLJUM;
    public final dLG4I whjgU;

    public mNmFqkolS(rzbHbRb rzbhbrb, dLG4I dlg4i) {
        dlg4i.getClass();
        this.f6rOkeW = rzbhbrb;
        this.whjgU = dlg4i;
        double d = rzbhbrb.AAWjF6fH;
        this.ezDzCv6 = d;
        this.ul9uLJUM = rzbhbrb.l844Z * d;
    }

    public static /* synthetic */ DataModel_yluye AAWjF6fH(mNmFqkolS mnmfqkols, qoUEhM qouehm, HashMap hashMap, int[] iArr, ArrayList arrayList, ArrayList arrayList2, double d, boolean Ads_z, boolean z2, int i, int i2) {
        return mnmfqkols.ADIKda(qouehm, hashMap, iArr, arrayList, arrayList2, d, Ads_z, z2, i, false, (i2 & 1024) != 0 ? 1.0E-6d : 1.0E-10d);
    }

    public static final double ETXmI(LEH3aiY lEH3aiY, ArrayList arrayList, int i) {
        return lEH3aiY.ezDzCv6(((double[]) arrayList.get(i))[0], ((double[]) arrayList.get(i))[1], ((double[]) arrayList.get(i))[2])[2];
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final double LyrUgTu(O5ts6 o5ts6, mNmFqkolS mnmfqkols, List list, qoUEhM qouehm, double d) {
        List list2;
        Object qTFpCLH;
        kt3DwK kt3dwk;
        o5ts6.f6rOkeW();
        try {
            list2 = list;
            try {
                qTFpCLH = mnmfqkols.UgSSdblux(qouehm, list2, d, false, true, new PoseTrack_ySJ5HDW(5), new ADtrlR9(15));
            } catch (Throwable th) {
                th = th;
                qTFpCLH = new DataModel_QTFpCLH(th);
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                }
                kt3dwk = (kt3DwK) qTFpCLH;
                if (kt3dwk != null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            list2 = list;
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        kt3dwk = (kt3DwK) qTFpCLH;
        if (kt3dwk != null) {
            return Double.MAX_VALUE;
        }
        double size = kt3dwk.whjgU.size() / list2.size();
        return kt3dwk.UgSSdblux / (size * size);
    }

    public static Double QVd7WzeM(qoUEhM qouehm, int i, LEH3aiY lEH3aiY, int[] iArr, ArrayList arrayList, ArrayList arrayList2) {
        int[] iArr2 = qouehm.l844Z[i];
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        for (int i3 : iArr2) {
            if (iArr[i3] >= 0) {
                arrayList3.add(Integer.valueOf(i3));
            }
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList3.get(i4);
            i4++;
            arrayList4.add(Double.valueOf(ETXmI(lEH3aiY, arrayList, iArr[((Number) obj).intValue()])));
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList4.get(i5);
            i5++;
            if (((Number) obj2).doubleValue() > 0.0d) {
                arrayList5.add(obj2);
            }
        }
        if (arrayList5.size() < 8) {
            yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList2);
            ArrayList arrayList6 = new ArrayList();
            Iterator it = udFZ2CUi.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                Object next = vga4y9fVar.next();
                int intValue = ((Number) next).intValue();
                Object obj3 = arrayList2.get(intValue);
                obj3.getClass();
                if (iArr[((Number) obj3).intValue()] == intValue) {
                    arrayList6.add(next);
                }
            }
            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
            int size3 = arrayList6.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj4 = arrayList6.get(i6);
                i6++;
                arrayList7.add(Double.valueOf(ETXmI(lEH3aiY, arrayList, ((Number) obj4).intValue())));
            }
            arrayList5 = new ArrayList();
            int size4 = arrayList7.size();
            while (i2 < size4) {
                Object obj5 = arrayList7.get(i2);
                i2++;
                if (((Number) obj5).doubleValue() > 0.0d) {
                    arrayList5.add(obj5);
                }
            }
        }
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList5);
        if (kpJ6UDC.isEmpty()) {
            return null;
        }
        return (Double) kpJ6UDC.get(kpJ6UDC.size() / 2);
    }

    public static double l844Z(qoUEhM qouehm, HashMap hashMap, int[] iArr, ArrayList arrayList, double d) {
        double sqrt;
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            LEH3aiY lEH3aiY = (LEH3aiY) entry.getValue();
            for (int i : qouehm.l844Z[intValue]) {
                int i2 = iArr[i];
                if (i2 >= 0) {
                    Object obj = arrayList.get(i2);
                    obj.getClass();
                    double[] dArr = (double[]) obj;
                    double whjgU = qouehm.whjgU(i, intValue);
                    double ezDzCv6 = qouehm.ezDzCv6(i, intValue);
                    lEH3aiY.getClass();
                    double[] ezDzCv62 = lEH3aiY.ezDzCv6(dArr[0], dArr[1], dArr[2]);
                    double d2 = ezDzCv62[2];
                    if (d2 <= 1.0E-9d) {
                        sqrt = Double.POSITIVE_INFINITY;
                    } else {
                        double d3 = ((ezDzCv62[0] * d) / d2) - whjgU;
                        double d4 = ((ezDzCv62[1] * d) / d2) - ezDzCv6;
                        sqrt = Math.sqrt((d4 * d4) + (d3 * d3));
                    }
                    arrayList2.add(Double.valueOf(sqrt));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return Double.MAX_VALUE;
        }
        ZX2rm3VDs.QsFrG(arrayList2);
        Object obj2 = arrayList2.get(arrayList2.size() / 2);
        obj2.getClass();
        return ((Number) obj2).doubleValue();
    }

    public static double ul9uLJUM(qoUEhM qouehm, ArrayList arrayList, int i, int i2) {
        if (arrayList.isEmpty()) {
            return 0.0d;
        }
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i3 = 0; i3 < size; i3++) {
            iCSxP icsxp = (iCSxP) qouehm.ul9uLJUM.get(((Number) arrayList.get(i3)).intValue());
            double ul9uLJUM = icsxp.ul9uLJUM(i2) - icsxp.ul9uLJUM(i);
            double l844Z = icsxp.l844Z(i2) - icsxp.l844Z(i);
            dArr[i3] = Math.sqrt((l844Z * l844Z) + (ul9uLJUM * ul9uLJUM));
        }
        if (size > 1) {
            Arrays.sort(dArr);
        }
        return dArr[size / 2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ba, code lost:
    
        r29[r5] = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void whjgU(qoUEhM qouehm, HashMap hashMap, int[] iArr, ArrayList arrayList, ArrayList arrayList2, double d, double d2) {
        double sqrt;
        Iterator it = arrayList2.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            int intValue = ((Number) it.next()).intValue();
            if (iArr[intValue] == i) {
                iCSxP icsxp = (iCSxP) qouehm.ul9uLJUM.get(intValue);
                Iterator it2 = hashMap.entrySet().iterator();
                double d3 = 0.0d;
                int i3 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        int intValue2 = ((Number) entry.getKey()).intValue();
                        LEH3aiY lEH3aiY = (LEH3aiY) entry.getValue();
                        if (icsxp.whjgU(intValue2)) {
                            Object obj = arrayList.get(i);
                            obj.getClass();
                            double[] dArr = (double[]) obj;
                            double whjgU = qouehm.whjgU(intValue, intValue2);
                            double ezDzCv6 = qouehm.ezDzCv6(intValue, intValue2);
                            lEH3aiY.getClass();
                            double[] ezDzCv62 = lEH3aiY.ezDzCv6(dArr[0], dArr[1], dArr[2]);
                            double d4 = ezDzCv62[2];
                            if (d4 <= 1.0E-9d) {
                                sqrt = Double.POSITIVE_INFINITY;
                            } else {
                                double d5 = ((ezDzCv62[0] * d) / d4) - whjgU;
                                double d6 = ((ezDzCv62[1] * d) / d4) - ezDzCv6;
                                sqrt = Math.sqrt((d6 * d6) + (d5 * d5));
                            }
                            if (Double.isInfinite(sqrt)) {
                                break;
                            }
                            d3 += sqrt;
                            i3++;
                        }
                    } else if (i3 > 0) {
                        if (d3 / i3 <= d2) {
                        }
                    }
                }
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13, types: [double] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Type inference failed for: r31v5 */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r31v8 */
    /* JADX WARN: Type inference failed for: r40v11, types: [double] */
    /* JADX WARN: Type inference failed for: r40v13, types: [double] */
    /* JADX WARN: Type inference failed for: r44v20, types: [double] */
    /* JADX WARN: Type inference failed for: r44v23, types: [double] */
    /* JADX WARN: Type inference failed for: r44v25, types: [double] */
    /* JADX WARN: Type inference failed for: r47v6, types: [double] */
    /* JADX WARN: Type inference failed for: r47v9, types: [double] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r8v29, types: [double] */
    public final DataModel_yluye ADIKda(qoUEhM qouehm, HashMap hashMap, int[] iArr, ArrayList arrayList, ArrayList arrayList2, double d, boolean Ads_z, boolean z2, int i, boolean z3, double d2) {
        boolean Ads_z4;
        rlNNu rlnnu;
        double d3;
        int i2;
        int[] iArr2;
        double d4;
        int[] iArr3;
        int[] iArr4;
        int i3;
        int i4;
        int i5;
        int i6;
        double[] dArr;
        double d5;
        ?? r31;
        int i7;
        ?? r4;
        double[] dArr2;
        int Ads_i8;
        int UI_i9;
        int i10;
        int[] iArr5;
        rlNNu rlnnu2;
        LEH3aiY[] lEH3aiYArr;
        int[] iArr6;
        ArrayList arrayList3;
        double[] dArr3;
        double d6;
        int i11;
        List list;
        LEH3aiY[] lEH3aiYArr2;
        Set keySet = hashMap.keySet();
        keySet.getClass();
        List kpJ6UDC = BVWVeKmIb.kpJ6UDC(keySet);
        DataModel_yluye yluyeVar = null;
        if (kpJ6UDC.isEmpty()) {
            return null;
        }
        HashMap hashMap2 = new HashMap();
        int i12 = 0;
        for (Object obj : kpJ6UDC) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            hashMap2.put(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(i12));
            i12 = i13;
        }
        int size = kpJ6UDC.size();
        LEH3aiY[] lEH3aiYArr3 = new LEH3aiY[size];
        for (int i14 = 0; i14 < size; i14++) {
            Object obj2 = hashMap.get(kpJ6UDC.get(i14));
            obj2.getClass();
            LEH3aiY lEH3aiY = (LEH3aiY) obj2;
            if (z3) {
                lEH3aiY = lEH3aiY.whjgU();
            }
            lEH3aiYArr3[i14] = lEH3aiY;
        }
        boolean[] zArr = new boolean[kpJ6UDC.size()];
        boolean z5 = true;
        zArr[0] = true;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it = arrayList2.iterator();
        int i15 = 0;
        while (true) {
            Ads_z4 = z5;
            if (!it.hasNext()) {
                break;
            }
            int i16 = i15 + 1;
            DataModel_yluye yluyeVar2 = yluyeVar;
            int intValue = ((Number) it.next()).intValue();
            if (iArr[intValue] == i15) {
                iCSxP icsxp = (iCSxP) qouehm.ul9uLJUM.get(intValue);
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : kpJ6UDC) {
                    List list2 = kpJ6UDC;
                    LEH3aiY[] lEH3aiYArr4 = lEH3aiYArr3;
                    if (icsxp.whjgU(((Number) obj3).intValue())) {
                        arrayList7.add(obj3);
                    }
                    kpJ6UDC = list2;
                    lEH3aiYArr3 = lEH3aiYArr4;
                }
                list = kpJ6UDC;
                lEH3aiYArr2 = lEH3aiYArr3;
                if (arrayList7.size() >= 2) {
                    int size2 = arrayList5.size();
                    arrayList4.add(Integer.valueOf(i15));
                    Object obj4 = arrayList.get(i15);
                    obj4.getClass();
                    double[] dArr4 = (double[]) obj4;
                    if (z3) {
                        dArr4 = Arrays.copyOf(dArr4, dArr4.length);
                    }
                    arrayList5.add(dArr4);
                    int size3 = arrayList7.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj5 = arrayList7.get(i17);
                        i17++;
                        int intValue2 = ((Number) obj5).intValue();
                        Object obj6 = hashMap2.get(Integer.valueOf(intValue2));
                        obj6.getClass();
                        arrayList6.add(new SPWLRX(((Number) obj6).intValue(), size2, qouehm.whjgU(intValue, intValue2), qouehm.ezDzCv6(intValue, intValue2)));
                    }
                }
            } else {
                list = kpJ6UDC;
                lEH3aiYArr2 = lEH3aiYArr3;
            }
            z5 = Ads_z4 ? 1 : 0;
            i15 = i16;
            kpJ6UDC = list;
            yluyeVar = yluyeVar2;
            lEH3aiYArr3 = lEH3aiYArr2;
        }
        DataModel_yluye yluyeVar3 = yluyeVar;
        LEH3aiY[] lEH3aiYArr5 = lEH3aiYArr3;
        if (arrayList6.isEmpty()) {
            return yluyeVar3;
        }
        double[][] dArr5 = (double[][]) arrayList5.toArray(new double[0][]);
        LEH3aiY[] lEH3aiYArr6 = lEH3aiYArr5;
        rlNNu rlnnu3 = new rlNNu(lEH3aiYArr6, zArr, dArr5, arrayList6, d, Ads_z, z2, this.ul9uLJUM);
        int i18 = rlnnu3.ADIKda;
        if (i18 == 0 && dArr5.length == 0) {
            rlnnu = rlnnu3;
            d3 = 0.0d;
        } else {
            double f6rOkeW = rlnnu3.f6rOkeW(lEH3aiYArr6, dArr5, rlnnu3.ul9uLJUM);
            int i19 = rlnnu3.HFMOOd6dn + (Ads_z ? 1 : 0);
            int[] iArr7 = new int[arrayList6.size() * i19];
            int[] iArr8 = new int[arrayList6.size()];
            int i20 = 3;
            double[] dArr6 = new double[arrayList6.size() * i19 * 3];
            double d7 = f6rOkeW;
            int DataModel_i21 = 0;
            double d8 = 0.001d;
            while (true) {
                if (DataModel_i21 >= i) {
                    rlnnu = rlnnu3;
                    break;
                }
                int i22 = i18 * i18;
                double[] dArr7 = new double[i22];
                double[] dArr8 = new double[i18];
                int i23 = i20;
                int i24 = DataModel_i21;
                double[] dArr9 = new double[dArr5.length * 9];
                double[] dArr10 = new double[dArr5.length * 3];
                double[] dArr11 = new double[i19 * 2];
                double[] dArr12 = new double[6];
                Iterator it2 = arrayList6.iterator();
                int i25 = 0;
                while (true) {
                    boolean hasNext = it2.hasNext();
                    i2 = rlnnu3.AAWjF6fH;
                    iArr2 = rlnnu3.pCMOplmOO;
                    double[] dArr13 = dArr12;
                    if (!hasNext) {
                        break;
                    }
                    int i26 = i25 + 1;
                    SPWLRX spwlrx = (SPWLRX) it2.next();
                    iArr8[i25] = 0;
                    int i27 = spwlrx.f6rOkeW;
                    int i28 = spwlrx.whjgU;
                    LEH3aiY lEH3aiY2 = lEH3aiYArr6[i27];
                    double[] dArr14 = dArr5[i28];
                    int i29 = i19;
                    double[] VIhQS3 = EffectDef_kpF3wsvz.VIhQS3(lEH3aiY2.f6rOkeW, dArr14[0], dArr14[Ads_z4 ? 1 : 0], dArr14[2]);
                    double Ads_d9 = VIhQS3[0];
                    double[] dArr15 = lEH3aiY2.whjgU;
                    double Graphics_d10 = Ads_d9 + dArr15[0];
                    double UI_d11 = VIhQS3[Ads_z4 ? 1 : 0] + dArr15[Ads_z4 ? 1 : 0];
                    double d12 = VIhQS3[2] + dArr15[2];
                    if (d12 > 1.0E-9d) {
                        double d13 = 1.0d / d12;
                        LEH3aiY[] lEH3aiYArr7 = lEH3aiYArr6;
                        iArr6 = iArr8;
                        double d14 = rlnnu3.ul9uLJUM;
                        double d15 = ((d14 * Graphics_d10) * d13) - spwlrx.ezDzCv6;
                        double d16 = ((d14 * UI_d11) * d13) - spwlrx.ul9uLJUM;
                        double sqrt = Math.sqrt((d16 * d16) + (d15 * d15));
                        double d17 = rlnnu3.UgSSdblux;
                        double d18 = sqrt > d17 ? d17 / sqrt : 1.0d;
                        double d19 = rlnnu3.ul9uLJUM;
                        double d20 = d19 * d13;
                        double d21 = -d19;
                        double UI_d22 = d21 * Graphics_d10 * d13 * d13;
                        double d23 = d21 * UI_d11 * d13 * d13;
                        int i30 = iArr2[spwlrx.f6rOkeW];
                        int i31 = i25 * i29;
                        if (i30 >= 0) {
                            d6 = d23;
                            double d24 = VIhQS3[0];
                            arrayList3 = arrayList6;
                            dArr3 = dArr6;
                            double d25 = VIhQS3[Ads_z4 ? 1 : 0];
                            lEH3aiYArr = lEH3aiYArr7;
                            i10 = size;
                            double d26 = VIhQS3[2];
                            iArr5 = iArr7;
                            rlnnu2 = rlnnu3;
                            double d27 = -d26;
                            double d28 = -d24;
                            double d29 = d20 * 0.0d;
                            dArr11[0] = (UI_d22 * d25) + d29;
                            dArr11[Ads_z4 ? 1 : 0] = (UI_d22 * d28) + (d26 * d20);
                            dArr11[2] = (UI_d22 * 0.0d) + ((-d25) * d20);
                            dArr11[i29] = (d25 * d6) + (d27 * d20);
                            dArr11[i29 + 1] = (d28 * d6) + d29;
                            dArr11[i29 + 2] = (d6 * 0.0d) + (d24 * d20);
                            int i32 = i23;
                            for (int i33 = 0; i33 < i32; i33++) {
                                iArr5[i31 + i33] = i30 + i33;
                            }
                            if (z2) {
                                i11 = 3;
                            } else {
                                dArr11[i32] = d20;
                                dArr11[4] = 0.0d;
                                dArr11[5] = UI_d22;
                                dArr11[i29 + 3] = 0.0d;
                                dArr11[i29 + 4] = d20;
                                dArr11[i29 + 5] = d6;
                                for (int i34 = 3; i34 < 6; i34++) {
                                    iArr5[i31 + i34] = i30 + i34;
                                }
                                i11 = 6;
                            }
                        } else {
                            lEH3aiYArr = lEH3aiYArr7;
                            i10 = size;
                            iArr5 = iArr7;
                            rlnnu2 = rlnnu3;
                            d6 = d23;
                            arrayList3 = arrayList6;
                            dArr3 = dArr6;
                            i11 = 0;
                        }
                        if (Ads_z) {
                            dArr11[i11] = Graphics_d10 * d13;
                            dArr11[i29 + i11] = UI_d11 * d13;
                            iArr5[i31 + i11] = i2;
                            i11++;
                        }
                        double[] dArr16 = lEH3aiY2.f6rOkeW;
                        for (int i35 = 0; i35 < 3; i35++) {
                            int i36 = i35 + 6;
                            dArr13[i35] = (dArr16[i36] * UI_d22) + (dArr16[i35] * d20);
                            int i37 = i35 + 3;
                            dArr13[i37] = (dArr16[i36] * d6) + (dArr16[i37] * d20);
                        }
                        for (int i38 = 0; i38 < i11; i38++) {
                            int i39 = iArr5[i31 + i38];
                            int i40 = i29 + i38;
                            dArr8[i39] = dArr8[i39] - (((dArr11[i40] * d16) + (dArr11[i38] * d15)) * d18);
                            for (int i41 = 0; i41 < i11; i41++) {
                                int i42 = (i39 * i18) + iArr5[i31 + i41];
                                dArr7[i42] = (((dArr11[i40] * dArr11[i29 + i41]) + (dArr11[i38] * dArr11[i41])) * d18) + dArr7[i42];
                            }
                        }
                        int i43 = i28 * 9;
                        for (int i44 = 0; i44 < 3; i44++) {
                            int i45 = (i28 * 3) + i44;
                            int i46 = i44 + 3;
                            dArr10[i45] = dArr10[i45] - (((dArr13[i46] * d16) + (dArr13[i44] * d15)) * d18);
                            for (int i47 = 0; i47 < 3; i47++) {
                                int l844Z = H6OWkXZ5h.l844Z(i44, 3, i43, i47);
                                dArr9[l844Z] = (((dArr13[i46] * dArr13[i47 + 3]) + (dArr13[i44] * dArr13[i47])) * d18) + dArr9[l844Z];
                            }
                        }
                        int i48 = i31 * 3;
                        for (int i49 = 0; i49 < i11; i49++) {
                            for (int i50 = 0; i50 < 3; i50++) {
                                dArr3[H6OWkXZ5h.l844Z(i49, 3, i48, i50)] = ((dArr11[i29 + i49] * dArr13[i50 + 3]) + (dArr11[i49] * dArr13[i50])) * d18;
                            }
                        }
                        iArr6[i25] = i11;
                    } else {
                        i10 = size;
                        iArr5 = iArr7;
                        rlnnu2 = rlnnu3;
                        lEH3aiYArr = lEH3aiYArr6;
                        iArr6 = iArr8;
                        arrayList3 = arrayList6;
                        dArr3 = dArr6;
                    }
                    i25 = i26;
                    dArr12 = dArr13;
                    rlnnu3 = rlnnu2;
                    iArr8 = iArr6;
                    i19 = i29;
                    arrayList6 = arrayList3;
                    dArr6 = dArr3;
                    iArr7 = iArr5;
                    size = i10;
                    lEH3aiYArr6 = lEH3aiYArr;
                    i23 = 3;
                }
                int DataModel_i51 = i19;
                int UI_i52 = size;
                int[] iArr9 = iArr7;
                rlNNu rlnnu4 = rlnnu3;
                LEH3aiY[] lEH3aiYArr8 = lEH3aiYArr6;
                int[] iArr10 = iArr8;
                ArrayList arrayList8 = arrayList6;
                double[] dArr17 = dArr6;
                double d30 = 0.0d;
                for (int i53 = 0; i53 < i18; i53++) {
                    d30 = Math.max(d30, dArr7[(i53 * i18) + i53]);
                }
                double[] copyOf = Arrays.copyOf(dArr7, i22);
                int i54 = 0;
                while (true) {
                    d4 = 1.0E-12d;
                    if (i54 >= i18) {
                        break;
                    }
                    int i55 = (i54 * i18) + i54;
                    copyOf[i55] = (d30 * 1.0E-9d) + (dArr7[i55] * d8) + 1.0E-12d + copyOf[i55];
                    i54++;
                }
                double[] copyOf2 = Arrays.copyOf(dArr8, i18);
                double[][] dArr18 = new double[dArr5.length][];
                int length = dArr5.length;
                int i56 = 0;
                while (true) {
                    rlnnu = rlnnu4;
                    iArr3 = rlnnu.ETXmI;
                    double d31 = d4;
                    iArr4 = rlnnu.QVd7WzeM;
                    if (i56 >= length) {
                        break;
                    }
                    int i57 = i56 + 1;
                    if (iArr4[i57] != iArr4[i56]) {
                        int i58 = i56 * 9;
                        double[] dArr19 = new double[9];
                        int i59 = 0;
                        for (int i60 = 9; i59 < i60; i60 = 9) {
                            dArr19[i59] = dArr9[i58 + i59];
                            i59++;
                        }
                        double d32 = ((z2 ? 0.001d : 1.0E-8d) * (dArr19[0] + dArr19[4] + dArr19[8])) + d31;
                        for (int i61 = 0; i61 < 3; i61++) {
                            int i62 = i61 * 4;
                            double d33 = dArr19[i62];
                            dArr19[i62] = (d8 * d33) + d32 + d33;
                        }
                        double d34 = dArr19[0];
                        double d35 = dArr19[Ads_z4 ? 1 : 0];
                        double d36 = dArr19[2];
                        double d37 = dArr19[4];
                        double d38 = dArr19[5];
                        double d39 = dArr19[8];
                        double d40 = (d37 * d39) - (d38 * d38);
                        double d41 = (d36 * d38) - (d35 * d39);
                        double d42 = (d35 * d38) - (d36 * d37);
                        double d43 = (d36 * d42) + (d35 * d41) + (d34 * d40);
                        if (Math.abs(d43) <= 1.0E-300d || Double.isNaN(d43)) {
                            r31 = dArr18;
                            i7 = length;
                            r4 = yluyeVar3;
                        } else {
                            double d44 = 1.0d / d43;
                            double d45 = (d39 * d34) - (d36 * d36);
                            double d46 = d41 * d44;
                            double d47 = d42 * d44;
                            double d48 = ((d36 * d35) - (d38 * d34)) * d44;
                            r31 = dArr18;
                            i7 = length;
                            double[] dArr20 = new double[9];
                            dArr20[0] = d40 * d44;
                            dArr20[Ads_z4 ? 1 : 0] = d46;
                            dArr20[2] = d47;
                            dArr20[3] = d46;
                            dArr20[4] = d45 * d44;
                            dArr20[5] = d48;
                            dArr20[6] = d47;
                            dArr20[7] = d48;
                            dArr20[8] = ((d34 * d37) - (d35 * d35)) * d44;
                            r4 = dArr20;
                        }
                        if (r4 != 0) {
                            r31[i56] = r4;
                            int i63 = i56 * 3;
                            double d49 = dArr10[i63];
                            double UI_d50 = dArr10[i63 + 1];
                            double d51 = dArr10[i63 + 2];
                            double MediaCodec_d52 = (r4[2] * d51) + (r4[Ads_z4 ? 1 : 0] * UI_d50) + (r4[0] * d49);
                            double d53 = (r4[5] * d51) + (r4[4] * UI_d50) + (r4[3] * d49);
                            double d54 = (r4[8] * d51) + (r4[7] * UI_d50) + (r4[6] * d49);
                            int i64 = iArr4[i56];
                            int i65 = iArr4[i57];
                            double[] dArr21 = r4;
                            while (i64 < i65) {
                                int i66 = iArr3[i64];
                                int i67 = i64;
                                int i68 = iArr10[i66];
                                if (i68 != 0) {
                                    int i69 = i66 * DataModel_i51;
                                    int i70 = i69 * 3;
                                    dArr2 = dArr21;
                                    double[] dArr22 = new double[i68 * 3];
                                    for (int i71 = 0; i71 < i68; i71++) {
                                        int i72 = i71 * 3;
                                        int i73 = i70 + i72;
                                        double d55 = dArr17[i73];
                                        double d56 = dArr17[i73 + 1];
                                        double d57 = dArr17[i73 + 2];
                                        dArr22[i72] = (dArr2[6] * d57) + (dArr2[3] * d56) + (dArr2[0] * d55);
                                        dArr22[i72 + 1] = (dArr2[7] * d57) + (dArr2[4] * d56) + (dArr2[Ads_z4 ? 1 : 0] * d55);
                                        dArr22[i72 + 2] = (dArr2[8] * d57) + (dArr2[5] * d56) + (dArr2[2] * d55);
                                        int i74 = iArr9[i69 + i71];
                                        copyOf2[i74] = copyOf2[i74] - ((d57 * d54) + ((d56 * d53) + (d55 * MediaCodec_d52)));
                                    }
                                    int i75 = iArr4[i56];
                                    int i76 = iArr4[i57];
                                    Ads_i8 = i56;
                                    int i77 = i75;
                                    while (i77 < i76) {
                                        int i78 = iArr3[i77];
                                        int i79 = i76;
                                        int i80 = iArr10[i78];
                                        if (i80 != 0) {
                                            int i81 = i78 * DataModel_i51;
                                            int i82 = i81 * 3;
                                            UI_i9 = i77;
                                            int i83 = 0;
                                            while (i83 < i68) {
                                                int i84 = iArr9[i69 + i83];
                                                int i85 = i83 * 3;
                                                double d58 = dArr22[i85];
                                                double d59 = dArr22[i85 + 1];
                                                double UI_d60 = dArr22[i85 + 2];
                                                int i86 = i68;
                                                for (int i87 = 0; i87 < i80; i87++) {
                                                    int i88 = (i84 * i18) + iArr9[i81 + i87];
                                                    int i89 = (i87 * 3) + i82;
                                                    copyOf[i88] = copyOf[i88] - ((dArr17[i89 + 2] * UI_d60) + ((dArr17[i89 + 1] * d59) + (dArr17[i89] * d58)));
                                                }
                                                i83++;
                                                i68 = i86;
                                            }
                                        } else {
                                            UI_i9 = i77;
                                        }
                                        i77 = UI_i9 + 1;
                                        i76 = i79;
                                        i68 = i68;
                                    }
                                } else {
                                    dArr2 = dArr21;
                                    Ads_i8 = i56;
                                }
                                i64 = i67 + 1;
                                dArr21 = dArr2;
                                i56 = Ads_i8;
                            }
                        }
                    } else {
                        r31 = dArr18;
                        i7 = length;
                    }
                    i56 = i57;
                    d4 = d31;
                    dArr18 = r31;
                    length = i7;
                    rlnnu4 = rlnnu;
                }
                double[][] dArr23 = dArr18;
                double d61 = 1.0E8d;
                double d62 = 10.0d;
                if (i18 > 0 && !EffectDef_kpF3wsvz.wDcZsq(copyOf, i18, copyOf2)) {
                    d8 *= 10.0d;
                    if (d8 > 1.0E8d) {
                        break;
                    }
                    i4 = i18;
                    i3 = UI_i52;
                    DataModel_i21 = i24 + 1;
                    size = i3;
                    rlnnu3 = rlnnu;
                    i18 = i4;
                    iArr8 = iArr10;
                    i19 = DataModel_i51;
                    arrayList6 = arrayList8;
                    dArr6 = dArr17;
                    iArr7 = iArr9;
                    lEH3aiYArr6 = lEH3aiYArr8;
                    i20 = 3;
                } else {
                    i3 = UI_i52;
                    LEH3aiY[] lEH3aiYArr9 = new LEH3aiY[i3];
                    for (int i90 = 0; i90 < i3; i90++) {
                        lEH3aiYArr9[i90] = lEH3aiYArr8[i90].whjgU();
                    }
                    int length2 = dArr5.length;
                    double[][] dArr24 = new double[length2][];
                    int i91 = 0;
                    while (i91 < length2) {
                        double[] dArr25 = dArr5[i91];
                        dArr24[i91] = Arrays.copyOf(dArr25, dArr25.length);
                        i91++;
                        d61 = d61;
                    }
                    double d63 = d61;
                    double d64 = rlnnu.ul9uLJUM;
                    int i92 = 0;
                    while (i92 < i3) {
                        int i93 = iArr2[i92];
                        if (i93 >= 0) {
                            double[] jFnKp = EffectDef_kpF3wsvz.jFnKp(copyOf2[i93], copyOf2[i93 + 1], copyOf2[i93 + 2]);
                            d5 = d62;
                            LEH3aiY lEH3aiY3 = lEH3aiYArr9[i92];
                            double[] ABtCvv = EffectDef_kpF3wsvz.ABtCvv(jFnKp, lEH3aiY3.f6rOkeW);
                            dArr = copyOf2;
                            for (int i94 = 0; i94 < 9; i94++) {
                                lEH3aiY3.f6rOkeW[i94] = ABtCvv[i94];
                            }
                            if (!z2) {
                                double[] dArr26 = lEH3aiY3.whjgU;
                                dArr26[0] = dArr26[0] + dArr[i93 + 3];
                                dArr26[Ads_z4 ? 1 : 0] = dArr26[Ads_z4 ? 1 : 0] + dArr[i93 + 4];
                                dArr26[2] = dArr26[2] + dArr[i93 + 5];
                            }
                        } else {
                            dArr = copyOf2;
                            d5 = d62;
                        }
                        i92++;
                        copyOf2 = dArr;
                        d62 = d5;
                    }
                    double[] dArr27 = copyOf2;
                    double d65 = d62;
                    if (Ads_z) {
                        d64 += dArr27[i2];
                    }
                    int i95 = 0;
                    for (int length3 = dArr5.length; i95 < length3; length3 = i5) {
                        double[] dArr28 = dArr23[i95];
                        if (dArr28 == null) {
                            i5 = length3;
                            i6 = i18;
                        } else {
                            int i96 = i95 * 3;
                            double d66 = dArr10[i96];
                            double d67 = dArr10[i96 + 1];
                            double d68 = dArr10[i96 + 2];
                            int i97 = iArr4[i95];
                            i5 = length3;
                            int i98 = iArr4[i95 + 1];
                            while (i97 < i98) {
                                int i99 = iArr3[i97];
                                int i100 = i99 * DataModel_i51;
                                int i101 = i100 * 3;
                                int i102 = i98;
                                int i103 = iArr10[i99];
                                int i104 = i18;
                                for (int i105 = 0; i105 < i103; i105++) {
                                    double d69 = dArr27[iArr9[i100 + i105]];
                                    int i106 = (i105 * 3) + i101;
                                    d66 -= dArr17[i106] * d69;
                                    d67 -= dArr17[i106 + 1] * d69;
                                    d68 -= dArr17[i106 + 2] * d69;
                                }
                                i97++;
                                i18 = i104;
                                i98 = i102;
                            }
                            i6 = i18;
                            double[] dArr29 = dArr24[i95];
                            double d70 = (dArr28[2] * d68) + (dArr28[Ads_z4 ? 1 : 0] * d67) + (dArr28[0] * d66) + dArr29[0];
                            dArr29[0] = d70;
                            double d71 = (dArr28[5] * d68) + (dArr28[4] * d67) + (dArr28[3] * d66) + dArr29[Ads_z4 ? 1 : 0];
                            dArr29[Ads_z4 ? 1 : 0] = d71;
                            double d72 = (dArr28[8] * d68) + (dArr28[7] * d67) + (dArr28[6] * d66) + dArr29[2];
                            dArr29[2] = d72;
                            if (z2) {
                                double sqrt2 = Math.sqrt((d72 * d72) + (d71 * d71) + (d70 * d70));
                                if (sqrt2 > 0.0d) {
                                    dArr29[0] = dArr29[0] / sqrt2;
                                    dArr29[Ads_z4 ? 1 : 0] = dArr29[Ads_z4 ? 1 : 0] / sqrt2;
                                    dArr29[2] = dArr29[2] / sqrt2;
                                    i95++;
                                    i18 = i6;
                                }
                            }
                        }
                        i95++;
                        i18 = i6;
                    }
                    i4 = i18;
                    if (d64 > 1.0d) {
                        double f6rOkeW2 = rlnnu.f6rOkeW(lEH3aiYArr9, dArr24, d64);
                        if (f6rOkeW2 >= d7) {
                            d8 *= 4.0d;
                            if (d8 > d63) {
                                break;
                            }
                        } else {
                            double d73 = d7 - f6rOkeW2;
                            if (d7 < 1.0E-300d) {
                                d7 = 1.0E-300d;
                            }
                            double d74 = d73 / d7;
                            for (int i107 = 0; i107 < i3; i107++) {
                                vgE25n5N.CaRhJh1(lEH3aiYArr9[i107].f6rOkeW, lEH3aiYArr8[i107].f6rOkeW, 0, 14);
                                vgE25n5N.CaRhJh1(lEH3aiYArr9[i107].whjgU, lEH3aiYArr8[i107].whjgU, 0, 14);
                            }
                            int length4 = dArr5.length;
                            for (int i108 = 0; i108 < length4; i108++) {
                                vgE25n5N.CaRhJh1(dArr24[i108], dArr5[i108], 0, 14);
                            }
                            rlnnu.ul9uLJUM = d64;
                            double max = Math.max(d8 / 3.0d, 1.0E-9d);
                            if (d74 < d2) {
                                d3 = f6rOkeW2;
                                break;
                            }
                            d7 = f6rOkeW2;
                            d8 = max;
                        }
                    } else {
                        d8 *= d65;
                    }
                    DataModel_i21 = i24 + 1;
                    size = i3;
                    rlnnu3 = rlnnu;
                    i18 = i4;
                    iArr8 = iArr10;
                    i19 = DataModel_i51;
                    arrayList6 = arrayList8;
                    dArr6 = dArr17;
                    iArr7 = iArr9;
                    lEH3aiYArr6 = lEH3aiYArr8;
                    i20 = 3;
                }
            }
            d3 = d7;
        }
        return new DataModel_yluye(Double.valueOf(d3), Double.valueOf(rlnnu.ul9uLJUM));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LEH3aiY[] HFMOOd6dn(qoUEhM qouehm, kt3DwK kt3dwk, OeH2scV0n oeH2scV0n) {
        LEH3aiY[] lEH3aiYArr;
        HashMap hashMap;
        qoUEhM qouehm2 = qouehm;
        kt3DwK kt3dwk2 = kt3dwk;
        LEH3aiY[] lEH3aiYArr2 = new LEH3aiY[qouehm2.f6rOkeW.ezDzCv6.length];
        HashMap hashMap2 = kt3dwk2.whjgU;
        int[] iArr = kt3dwk2.ezDzCv6;
        Set keySet = hashMap2.keySet();
        keySet.getClass();
        List<Number> kpJ6UDC = BVWVeKmIb.kpJ6UDC(keySet);
        Iterator it = kpJ6UDC.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            lEH3aiYArr2[intValue] = hashMap2.get(Integer.valueOf(intValue));
        }
        int intValue2 = ((Number) BVWVeKmIb.K54fJgGL(kpJ6UDC)).intValue();
        int intValue3 = ((Number) BVWVeKmIb.Kw4VCW3(kpJ6UDC)).intValue();
        LEH3aiY[] lEH3aiYArr3 = lEH3aiYArr2;
        if (intValue2 > intValue3) {
            return lEH3aiYArr2;
        }
        while (true) {
            if (lEH3aiYArr3[intValue2] == null) {
                if (intValue2 % 16 == 0) {
                    oeH2scV0n.f6rOkeW();
                }
                ListIterator listIterator = kpJ6UDC.listIterator(kpJ6UDC.size());
                while (listIterator.hasPrevious()) {
                    Number number = (Number) listIterator.previous();
                    if (number.intValue() < intValue2) {
                        int intValue4 = number.intValue();
                        for (Number number2 : kpJ6UDC) {
                            if (number2.intValue() > intValue2) {
                                int intValue5 = number2.intValue();
                                double d = (intValue2 - intValue4) / (intValue5 - intValue4);
                                Object obj = hashMap2.get(Integer.valueOf(intValue4));
                                obj.getClass();
                                LEH3aiY lEH3aiY = (LEH3aiY) obj;
                                double[] dArr = lEH3aiY.f6rOkeW;
                                Object obj2 = hashMap2.get(Integer.valueOf(intValue5));
                                obj2.getClass();
                                LEH3aiY lEH3aiY2 = (LEH3aiY) obj2;
                                double[] w1oFEcp8 = EffectDef_kpF3wsvz.w1oFEcp8(EffectDef_kpF3wsvz.ABtCvv(lEH3aiY2.f6rOkeW, EffectDef_kpF3wsvz.tbvUv(dArr)));
                                double[] ABtCvv = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.jFnKp(w1oFEcp8[0] * d, w1oFEcp8[1] * d, w1oFEcp8[2] * d), dArr);
                                double[] f6rOkeW = lEH3aiY.f6rOkeW();
                                double[] f6rOkeW2 = lEH3aiY2.f6rOkeW();
                                double[] dArr2 = new double[3];
                                int i = 0;
                                while (i < 3) {
                                    double d2 = f6rOkeW[i];
                                    int i2 = i;
                                    dArr2[i2] = x81uH1X.LjzdkTaiR(f6rOkeW2[i], d2, d, d2);
                                    i = i2 + 1;
                                }
                                double[] VIhQS3 = EffectDef_kpF3wsvz.VIhQS3(ABtCvv, dArr2[0], dArr2[1], dArr2[2]);
                                lEH3aiYArr = lEH3aiYArr3;
                                hashMap = hashMap2;
                                LEH3aiY lEH3aiY3 = new LEH3aiY(ABtCvv, new double[]{-VIhQS3[0], -VIhQS3[1], -VIhQS3[2]});
                                int[] iArr2 = qouehm2.l844Z[intValue2];
                                ArrayList arrayList = new ArrayList();
                                for (int i3 : iArr2) {
                                    if (iArr[i3] >= 0) {
                                        arrayList.add(Integer.valueOf(i3));
                                    }
                                }
                                if (arrayList.size() >= 8) {
                                    LEH3aiY whjgU = lEH3aiY3.whjgU();
                                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                                    int size = arrayList.size();
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj3 = arrayList.get(i4);
                                        i4++;
                                        arrayList2.add((double[]) kt3dwk2.ul9uLJUM.get(iArr[((Number) obj3).intValue()]));
                                    }
                                    int size2 = arrayList.size();
                                    double[] dArr3 = new double[size2];
                                    for (int i5 = 0; i5 < size2; i5++) {
                                        dArr3[i5] = qouehm2.whjgU(((Number) arrayList.get(i5)).intValue(), intValue2);
                                    }
                                    int size3 = arrayList.size();
                                    double[] dArr4 = new double[size3];
                                    for (int i6 = 0; i6 < size3; i6++) {
                                        dArr4[i6] = qouehm2.ezDzCv6(((Number) arrayList.get(i6)).intValue(), intValue2);
                                    }
                                    double[] HyZdy = Timeline_lEaEuxc.HyZdy(whjgU, arrayList2, dArr3, dArr4, kt3dwk2.f6rOkeW, this.ul9uLJUM, kt3dwk2.l844Z, 12);
                                    int i7 = 0;
                                    for (double d3 : HyZdy) {
                                        if (d3 < this.ezDzCv6 * 3.0d) {
                                            i7++;
                                        }
                                    }
                                    lEH3aiYArr[intValue2] = (i7 < 8 || ((double) i7) < ((double) arrayList.size()) * 0.4d) ? lEH3aiY3 : whjgU;
                                } else {
                                    lEH3aiYArr[intValue2] = lEH3aiY3;
                                }
                            } else {
                                qouehm2 = qouehm;
                                kt3dwk2 = kt3dwk;
                            }
                        }
                        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                        return null;
                    }
                    qouehm2 = qouehm;
                    kt3dwk2 = kt3dwk;
                }
                MLInfer_w0AmcI.rGxYDgGQl("List contains Ads_no element matching the predicate.");
                return null;
            }
            lEH3aiYArr = lEH3aiYArr3;
            hashMap = hashMap2;
            if (intValue2 == intValue3) {
                return lEH3aiYArr;
            }
            intValue2++;
            qouehm2 = qouehm;
            kt3dwk2 = kt3dwk;
            lEH3aiYArr3 = lEH3aiYArr;
            hashMap2 = hashMap;
        }
    }

    public final void K9OlLG(qoUEhM qouehm, int i, HashMap hashMap, int[] iArr, ArrayList arrayList, ArrayList arrayList2, double d, boolean Ads_z) {
        int i2;
        qoUEhM qouehm2 = qouehm;
        HashMap hashMap2 = hashMap;
        LEH3aiY lEH3aiY = (LEH3aiY) hashMap2.get(Integer.valueOf(i));
        if (lEH3aiY == null) {
            return;
        }
        int[] iArr2 = qouehm2.l844Z[i];
        int length = iArr2.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = iArr2[i3];
            if (iArr[i4] < 0) {
                if (Ads_z) {
                    double[] nRQYckxJL = EffectDef_kpF3wsvz.nRQYckxJL(new double[]{qouehm2.whjgU(i4, i) / d, qouehm2.ezDzCv6(i4, i) / d, 1.0d});
                    double[] A05T2PMh = EffectDef_kpF3wsvz.A05T2PMh(lEH3aiY.f6rOkeW, nRQYckxJL[0], nRQYckxJL[1], nRQYckxJL[2]);
                    iArr[i4] = arrayList.size();
                    arrayList.add(A05T2PMh);
                    arrayList2.add(Integer.valueOf(i4));
                } else {
                    iCSxP icsxp = (iCSxP) qouehm2.ul9uLJUM.get(i4);
                    Set keySet = hashMap2.keySet();
                    keySet.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : keySet) {
                        Integer num = (Integer) obj;
                        num.getClass();
                        if (icsxp.whjgU(num.intValue())) {
                            arrayList3.add(obj);
                        }
                    }
                    if (arrayList3.size() >= 2) {
                        i2 = i3;
                        double[] wZgCypW = wZgCypW(qouehm2, i4, arrayList3, hashMap2, d, this.ezDzCv6 * 3.0d);
                        if (wZgCypW != null) {
                            iArr[i4] = arrayList.size();
                            arrayList.add(wZgCypW);
                            arrayList2.add(Integer.valueOf(i4));
                        }
                    }
                }
                i2 = i3;
            } else {
                i2 = i3;
            }
            i3 = i2 + 1;
            qouehm2 = qouehm;
            hashMap2 = hashMap;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:363:0x0c29, code lost:
    
        if (r28[r0].length < 30) goto L319;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kt3DwK UgSSdblux(qoUEhM qouehm, List list, double d, boolean Ads_z, boolean z2, dLG4I dlg4i, OeH2scV0n oeH2scV0n) {
        List ChGta;
        int i;
        int[][] iArr;
        double d2;
        String str;
        int i2;
        ArrayList UwABhz;
        boolean z3;
        double d3;
        int i3;
        int i4;
        ArrayList arrayList;
        qoUEhM qouehm2;
        ArrayList arrayList2;
        double d4;
        int i5;
        ArrayList arrayList3;
        char c;
        DataModel_a9Dr4 a9dr4;
        double d5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        double d6;
        int i10;
        rzbHbRb rzbhbrb;
        int i11;
        DataModel_yluye yluyeVar;
        int size;
        int i12;
        int i13;
        ArrayList arrayList4;
        double[] dArr;
        double[] qLct9R1Ik;
        int i14;
        int[] VlVBNV4cW;
        DataModel_yluye yluyeVar2;
        ArrayList arrayList5;
        int i15;
        char c2;
        Iterator it;
        Integer valueOf;
        int i16;
        List list2;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i17;
        ArrayList arrayList6;
        int[] iArr5;
        int i18;
        int i19;
        ArrayList arrayList7;
        int i20;
        ArrayList arrayList8;
        rzbHbRb rzbhbrb2;
        Object obj;
        CxxXZgLm cxxXZgLm;
        double VqSO4Lt;
        CxxXZgLm cxxXZgLm2;
        DataModel_ghIqyIBc ghiqyibc;
        mNmFqkolS mnmfqkols = this;
        qoUEhM qouehm3 = qouehm;
        List list3 = list;
        rzbHbRb rzbhbrb3 = mnmfqkols.f6rOkeW;
        DataModel_a9Dr4 whjgU = PoseTrack_HQZUzW.whjgU(rzbhbrb3.ADIKda);
        IP4dvpDs iP4dvpDs = qouehm3.f6rOkeW;
        int[][] iArr6 = qouehm3.l844Z;
        double d7 = iP4dvpDs.f6rOkeW;
        double d8 = iP4dvpDs.whjgU;
        double sqrt = Math.sqrt((d8 * d8) + (d7 * d7));
        int DataModel_i21 = 0;
        int i22 = 1;
        char c3 = 6;
        if (list3.size() <= 6) {
            ChGta = BVWVeKmIb.tbvUv(list3);
        } else {
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 6);
            ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            Iterator it2 = rinpGNjq6.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it2;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                arrayList9.add(Integer.valueOf(((Number) list3.get(((list3.size() - 1) * vga4y9fVar.nextInt()) / 6)).intValue()));
            }
            ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList9));
        }
        Iterator it3 = ChGta.iterator();
        Object obj2 = null;
        double Ads_d9 = 0.0d;
        DataModel_ghIqyIBc ghiqyibc2 = null;
        while (true) {
            boolean hasNext = it3.hasNext();
            int i23 = DataModel_i21;
            i = i22;
            int i24 = 2;
            iArr = iArr6;
            d2 = mnmfqkols.ezDzCv6;
            if (!hasNext) {
                break;
            }
            int intValue = ((Number) it3.next()).intValue();
            int i25 = 3;
            int indexOf = list3.indexOf(Integer.valueOf(intValue)) + 1;
            int size2 = list3.size();
            DataModel_ghIqyIBc ghiqyibc3 = ghiqyibc2;
            int i26 = indexOf;
            double Graphics_d10 = Ads_d9;
            int i27 = i23;
            while (true) {
                if (i26 >= size2) {
                    c = c3;
                    a9dr4 = whjgU;
                    d5 = sqrt;
                    i6 = i;
                    break;
                }
                int intValue2 = ((Number) list3.get(i26)).intValue();
                ArrayList f6rOkeW = qouehm3.f6rOkeW(intValue, intValue2);
                if (f6rOkeW.size() < 40) {
                    mnmfqkols = this;
                    a9dr4 = whjgU;
                    d5 = sqrt;
                    i6 = i;
                    c = 6;
                    break;
                }
                if (ul9uLJUM(qouehm3, f6rOkeW, intValue, intValue2) >= 0.02d * sqrt) {
                    int i28 = i27 + 1;
                    if (i27 >= 6) {
                        c = 6;
                        a9dr4 = whjgU;
                        d5 = sqrt;
                        i6 = i;
                        mnmfqkols = this;
                        break;
                    }
                    ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(f6rOkeW, 10));
                    int size3 = f6rOkeW.size();
                    int i29 = i23;
                    while (i29 < size3) {
                        Object obj3 = f6rOkeW.get(i29);
                        i29++;
                        int intValue3 = ((Number) obj3).intValue();
                        arrayList10.add(new C6AEa5tMO(qouehm3.whjgU(intValue3, intValue) / d, qouehm3.ezDzCv6(intValue3, intValue) / d, qouehm3.whjgU(intValue3, intValue2) / d, qouehm3.ezDzCv6(intValue3, intValue2) / d));
                    }
                    double UI_d11 = rzbhbrb3.ul9uLJUM * d2;
                    int size4 = arrayList10.size();
                    List list4 = iSrlW8ZYG.ADIKda;
                    if (size4 < 16) {
                        i7 = i26;
                        i11 = intValue2;
                        arrayList4 = f6rOkeW;
                        i15 = intValue;
                        a9dr4 = whjgU;
                        UI_i9 = size2;
                        d6 = d2;
                        d5 = sqrt;
                        c = 6;
                        rzbhbrb = rzbhbrb3;
                    } else {
                        double d12 = UI_d11 / d;
                        int size5 = arrayList10.size();
                        double d13 = d12 * d12;
                        i7 = i26;
                        int[] iArr7 = new int[8];
                        double d14 = Double.MAX_VALUE;
                        double[] dArr2 = null;
                        int i30 = i23;
                        double d15 = Double.MAX_VALUE;
                        int i31 = 300;
                        while (i30 < i31) {
                            int i32 = i30 + 1;
                            PoseTrack_Ws70Ncn.rGxYDgGQl(whjgU, size5, iArr7);
                            double[] yzolvGg = PoseTrack_Ws70Ncn.yzolvGg(arrayList10, iArr7);
                            if (yzolvGg == null) {
                                iArr5 = iArr7;
                                i18 = intValue2;
                            } else {
                                iArr5 = iArr7;
                                i18 = intValue2;
                                double d16 = 0.0d;
                                int i33 = i23;
                                int i34 = i33;
                                while (i33 < size5) {
                                    int i35 = i33;
                                    double kYyJL6z = PoseTrack_Ws70Ncn.kYyJL6z(yzolvGg, (C6AEa5tMO) arrayList10.get(i33));
                                    if (kYyJL6z < d13) {
                                        d16 += kYyJL6z;
                                        i34++;
                                    } else {
                                        d16 += d13;
                                    }
                                    i33 = i35 + 1;
                                }
                                if (d16 < d15) {
                                    i31 = Math.min(i31, PoseTrack_Ws70Ncn.HFMOOd6dn(i34 / size5, 8));
                                    i30 = i32;
                                    iArr7 = iArr5;
                                    intValue2 = i18;
                                    d15 = d16;
                                    dArr2 = yzolvGg;
                                }
                            }
                            i30 = i32;
                            iArr7 = iArr5;
                            intValue2 = i18;
                        }
                        i11 = intValue2;
                        if (dArr2 != null) {
                            ArrayList arrayList11 = new ArrayList();
                            for (int i36 = i23; i36 < size5; i36++) {
                                if (PoseTrack_Ws70Ncn.kYyJL6z(dArr2, (C6AEa5tMO) arrayList10.get(i36)) < d13) {
                                    arrayList11.add(Integer.valueOf(i36));
                                }
                            }
                            int[] VlVBNV4cW2 = BVWVeKmIb.VlVBNV4cW(arrayList11);
                            if (VlVBNV4cW2.length >= 8) {
                                double[] yzolvGg2 = PoseTrack_Ws70Ncn.yzolvGg(arrayList10, VlVBNV4cW2);
                                if (yzolvGg2 != null) {
                                    dArr2 = yzolvGg2;
                                }
                                ArrayList arrayList12 = new ArrayList();
                                for (int i37 = i23; i37 < size5; i37++) {
                                    if (PoseTrack_Ws70Ncn.kYyJL6z(dArr2, (C6AEa5tMO) arrayList10.get(i37)) < d13) {
                                        arrayList12.add(Integer.valueOf(i37));
                                    }
                                }
                                yluyeVar = new DataModel_yluye(dArr2, BVWVeKmIb.VlVBNV4cW(arrayList12));
                                size = arrayList10.size();
                                int[] iArr8 = new int[4];
                                double[] dArr3 = null;
                                i12 = i23;
                                i13 = 300;
                                while (i12 < i13) {
                                    int i38 = i12 + 1;
                                    PoseTrack_Ws70Ncn.rGxYDgGQl(whjgU, size, iArr8);
                                    double[] VqSO4Lt2 = PoseTrack_Ws70Ncn.VqSO4Lt(arrayList10, iArr8);
                                    if (VqSO4Lt2 == null) {
                                        iArr4 = iArr8;
                                    } else {
                                        iArr4 = iArr8;
                                        double[] qLct9R1Ik2 = PoseTrack_Ws70Ncn.qLct9R1Ik(VqSO4Lt2);
                                        if (qLct9R1Ik2 != null) {
                                            i17 = i38;
                                            arrayList6 = f6rOkeW;
                                            double d17 = 0.0d;
                                            int i39 = i23;
                                            int i40 = i39;
                                            while (i39 < size) {
                                                int i41 = i39;
                                                double nccOKIk2y = PoseTrack_Ws70Ncn.nccOKIk2y(VqSO4Lt2, qLct9R1Ik2, (C6AEa5tMO) arrayList10.get(i39));
                                                if (nccOKIk2y < d13) {
                                                    d17 += nccOKIk2y;
                                                    i40++;
                                                } else {
                                                    d17 += d13;
                                                }
                                                i39 = i41 + 1;
                                            }
                                            if (d17 < d14) {
                                                i13 = Math.min(i13, PoseTrack_Ws70Ncn.HFMOOd6dn(i40 / size, 4));
                                                iArr8 = iArr4;
                                                i12 = i17;
                                                f6rOkeW = arrayList6;
                                                dArr3 = VqSO4Lt2;
                                                d14 = d17;
                                            }
                                            iArr8 = iArr4;
                                            i12 = i17;
                                            f6rOkeW = arrayList6;
                                        }
                                    }
                                    i17 = i38;
                                    arrayList6 = f6rOkeW;
                                    iArr8 = iArr4;
                                    i12 = i17;
                                    f6rOkeW = arrayList6;
                                }
                                arrayList4 = f6rOkeW;
                                dArr = dArr3;
                                if (dArr != null && (qLct9R1Ik = PoseTrack_Ws70Ncn.qLct9R1Ik(dArr)) != null) {
                                    ArrayList arrayList13 = new ArrayList();
                                    for (i14 = i23; i14 < size; i14++) {
                                        if (PoseTrack_Ws70Ncn.nccOKIk2y(dArr, qLct9R1Ik, (C6AEa5tMO) arrayList10.get(i14)) < d13) {
                                            arrayList13.add(Integer.valueOf(i14));
                                        }
                                    }
                                    VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList13);
                                    if (VlVBNV4cW.length >= 8) {
                                        double[] VqSO4Lt3 = PoseTrack_Ws70Ncn.VqSO4Lt(arrayList10, VlVBNV4cW);
                                        if (VqSO4Lt3 != null) {
                                            dArr = VqSO4Lt3;
                                        }
                                        double[] qLct9R1Ik3 = PoseTrack_Ws70Ncn.qLct9R1Ik(dArr);
                                        if (qLct9R1Ik3 != null) {
                                            ArrayList arrayList14 = new ArrayList();
                                            for (int i42 = i23; i42 < size; i42++) {
                                                if (PoseTrack_Ws70Ncn.nccOKIk2y(dArr, qLct9R1Ik3, (C6AEa5tMO) arrayList10.get(i42)) < d13) {
                                                    arrayList14.add(Integer.valueOf(i42));
                                                }
                                            }
                                            yluyeVar2 = new DataModel_yluye(dArr, BVWVeKmIb.VlVBNV4cW(arrayList14));
                                            int length = (yluyeVar != null || (iArr3 = (int[]) yluyeVar.AAWjF6fH) == null) ? i23 : iArr3.length;
                                            int length2 = (yluyeVar2 != null || (iArr2 = (int[]) yluyeVar2.AAWjF6fH) == null) ? i23 : iArr2.length;
                                            ArrayList arrayList15 = new ArrayList();
                                            if (yluyeVar2 != null) {
                                                c2 = 7;
                                                if (length2 >= length * 0.85d) {
                                                    double[] dArr4 = (double[]) yluyeVar2.ADIKda;
                                                    int[] iArr9 = (int[]) yluyeVar2.AAWjF6fH;
                                                    GLRender_lv1 RJNeFuOXC = EffectDef_kpF3wsvz.RJNeFuOXC(dArr4);
                                                    double[] dArr5 = (double[]) RJNeFuOXC.AAWjF6fH;
                                                    double[] tbvUv = EffectDef_kpF3wsvz.tbvUv((double[]) RJNeFuOXC.ETXmI);
                                                    double Nz1TwXGk = EffectDef_kpF3wsvz.Nz1TwXGk(tbvUv) * EffectDef_kpF3wsvz.Nz1TwXGk(dArr5);
                                                    double[] dArr6 = (double[]) RJNeFuOXC.QVd7WzeM;
                                                    double d18 = dArr6[i23];
                                                    double d19 = dArr6[i];
                                                    double d20 = dArr6[i24];
                                                    if (d19 <= 0.0d || d20 <= 0.0d || d18 / d19 < 1.00001d || d19 / d20 < 1.00001d) {
                                                        arrayList5 = arrayList10;
                                                        i15 = intValue;
                                                        a9dr4 = whjgU;
                                                        UI_i9 = size2;
                                                        d6 = d2;
                                                        d5 = sqrt;
                                                        rzbhbrb = rzbhbrb3;
                                                        list2 = list4;
                                                    } else {
                                                        double d21 = d18 * d18;
                                                        double UI_d22 = d19 * d19;
                                                        double d23 = d21 - UI_d22;
                                                        double d24 = d20 * d20;
                                                        double d25 = d21 - d24;
                                                        a9dr4 = whjgU;
                                                        UI_i9 = size2;
                                                        double sqrt2 = Math.sqrt(d23 / d25);
                                                        double d26 = UI_d22 - d24;
                                                        d6 = d2;
                                                        double sqrt3 = Math.sqrt(d26 / d25);
                                                        d5 = sqrt;
                                                        double d27 = -sqrt2;
                                                        double[] dArr7 = new double[4];
                                                        dArr7[i23] = sqrt2;
                                                        dArr7[i] = sqrt2;
                                                        dArr7[i24] = d27;
                                                        dArr7[i25] = d27;
                                                        double d28 = -sqrt3;
                                                        double[] dArr8 = new double[4];
                                                        dArr8[i23] = sqrt3;
                                                        dArr8[i] = d28;
                                                        dArr8[i24] = sqrt3;
                                                        dArr8[i25] = d28;
                                                        ArrayList arrayList16 = new ArrayList(8);
                                                        double d29 = d23 * d26;
                                                        double d30 = d18 + d20;
                                                        double d31 = d30 * d19;
                                                        double sqrt4 = Math.sqrt(d29) / d31;
                                                        double d32 = d18 * d20;
                                                        double d33 = (UI_d22 + d32) / d31;
                                                        double d34 = -sqrt4;
                                                        int i43 = 4;
                                                        double[] dArr9 = new double[4];
                                                        dArr9[i23] = sqrt4;
                                                        dArr9[i] = d34;
                                                        dArr9[i24] = d34;
                                                        dArr9[i25] = sqrt4;
                                                        int i44 = i23;
                                                        while (i44 < i43) {
                                                            double d35 = dArr9[i44];
                                                            double[] dArr10 = dArr8;
                                                            double[] dArr11 = dArr9;
                                                            double[] dArr12 = new double[9];
                                                            dArr12[i23] = d33;
                                                            dArr12[i] = 0.0d;
                                                            dArr12[i24] = -d35;
                                                            dArr12[i25] = 0.0d;
                                                            dArr12[i43] = 1.0d;
                                                            dArr12[5] = 0.0d;
                                                            dArr12[6] = d35;
                                                            dArr12[7] = 0.0d;
                                                            dArr12[8] = d33;
                                                            double[] ABtCvv = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(dArr5, dArr12), tbvUv);
                                                            ArrayList arrayList17 = new ArrayList(9);
                                                            int i45 = i23;
                                                            for (int i46 = 9; i45 < i46; i46 = 9) {
                                                                arrayList17.add(Double.valueOf(ABtCvv[i45] * Nz1TwXGk));
                                                                i45++;
                                                            }
                                                            double[] eqTAAq9U7 = BVWVeKmIb.eqTAAq9U7(arrayList17);
                                                            double d36 = d18 - d20;
                                                            double d37 = dArr7[i44] * d36;
                                                            int i47 = i44;
                                                            double d38 = (-dArr10[i47]) * d36;
                                                            double[] dArr13 = new double[i25];
                                                            dArr13[i23] = d37;
                                                            dArr13[i] = 0.0d;
                                                            dArr13[i24] = d38;
                                                            double[] dArr14 = dArr5;
                                                            arrayList16.add(new DataModel_yluye(eqTAAq9U7, EffectDef_kpF3wsvz.nRQYckxJL(EffectDef_kpF3wsvz.VIhQS3(dArr14, dArr13[i23], dArr13[i], dArr13[i24]))));
                                                            int i48 = i47 + 1;
                                                            dArr5 = dArr14;
                                                            dArr8 = dArr10;
                                                            i43 = 4;
                                                            i25 = 3;
                                                            i44 = i48;
                                                            dArr9 = dArr11;
                                                        }
                                                        double[] dArr15 = dArr5;
                                                        double[] dArr16 = dArr8;
                                                        double d39 = (d18 - d20) * d19;
                                                        double sqrt5 = Math.sqrt(d29) / d39;
                                                        double d40 = (d32 - UI_d22) / d39;
                                                        int i49 = intValue;
                                                        rzbhbrb = rzbhbrb3;
                                                        double d41 = -sqrt5;
                                                        i15 = i49;
                                                        int i50 = 4;
                                                        double[] dArr17 = new double[4];
                                                        dArr17[i23] = sqrt5;
                                                        dArr17[i] = d41;
                                                        dArr17[i24] = d41;
                                                        char c4 = 3;
                                                        dArr17[3] = sqrt5;
                                                        int DataModel_i51 = i23;
                                                        while (DataModel_i51 < i50) {
                                                            double d42 = dArr17[DataModel_i51];
                                                            int UI_i52 = i50;
                                                            double[] dArr18 = tbvUv;
                                                            double[] dArr19 = dArr17;
                                                            double[] dArr20 = new double[9];
                                                            dArr20[i23] = d40;
                                                            dArr20[i] = 0.0d;
                                                            dArr20[i24] = d42;
                                                            dArr20[c4] = 0.0d;
                                                            dArr20[UI_i52] = -1.0d;
                                                            dArr20[5] = 0.0d;
                                                            dArr20[6] = d42;
                                                            dArr20[7] = 0.0d;
                                                            dArr20[8] = -d40;
                                                            double[] ABtCvv2 = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(dArr15, dArr20), dArr18);
                                                            ArrayList arrayList18 = new ArrayList(9);
                                                            int i53 = i23;
                                                            for (int i54 = 9; i53 < i54; i54 = 9) {
                                                                arrayList18.add(Double.valueOf(ABtCvv2[i53] * Nz1TwXGk));
                                                                i53++;
                                                            }
                                                            double[] eqTAAq9U72 = BVWVeKmIb.eqTAAq9U7(arrayList18);
                                                            double d43 = dArr7[DataModel_i51] * d30;
                                                            double d44 = dArr16[DataModel_i51] * d30;
                                                            double[] dArr21 = new double[3];
                                                            dArr21[i23] = d43;
                                                            dArr21[i] = 0.0d;
                                                            dArr21[i24] = d44;
                                                            arrayList16.add(new DataModel_yluye(eqTAAq9U72, EffectDef_kpF3wsvz.nRQYckxJL(EffectDef_kpF3wsvz.VIhQS3(dArr15, dArr21[i23], dArr21[i], dArr21[i24]))));
                                                            DataModel_i51++;
                                                            tbvUv = dArr18;
                                                            dArr17 = dArr19;
                                                            i50 = 4;
                                                            c4 = 3;
                                                        }
                                                        ArrayList arrayList19 = new ArrayList(vughN.nRQYckxJL(arrayList16, 10));
                                                        int size6 = arrayList16.size();
                                                        int i55 = i23;
                                                        while (i55 < size6) {
                                                            Object obj4 = arrayList16.get(i55);
                                                            i55++;
                                                            DataModel_yluye yluyeVar3 = (DataModel_yluye) obj4;
                                                            double[] dArr22 = (double[]) yluyeVar3.ADIKda;
                                                            double[] dArr23 = (double[]) yluyeVar3.AAWjF6fH;
                                                            dArr22.getClass();
                                                            GLRender_lv1 RJNeFuOXC2 = EffectDef_kpF3wsvz.RJNeFuOXC(dArr22);
                                                            double[] dArr24 = (double[]) RJNeFuOXC2.AAWjF6fH;
                                                            double[] dArr25 = (double[]) RJNeFuOXC2.ETXmI;
                                                            double[] ABtCvv3 = EffectDef_kpF3wsvz.ABtCvv(dArr24, EffectDef_kpF3wsvz.tbvUv(dArr25));
                                                            if (EffectDef_kpF3wsvz.Nz1TwXGk(ABtCvv3) < 0.0d) {
                                                                double[] copyOf = Arrays.copyOf(dArr24, 9);
                                                                copyOf[i24] = -copyOf[i24];
                                                                copyOf[5] = -copyOf[5];
                                                                copyOf[8] = -copyOf[8];
                                                                ABtCvv3 = EffectDef_kpF3wsvz.ABtCvv(copyOf, EffectDef_kpF3wsvz.tbvUv(dArr25));
                                                            }
                                                            arrayList19.add(PoseTrack_Ws70Ncn.pCMOplmOO(d12, arrayList10, true, ABtCvv3, dArr23, iArr9));
                                                        }
                                                        arrayList5 = arrayList10;
                                                        list2 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(arrayList19, new sYPHYbc(27)), i24);
                                                    }
                                                    kD6XDyk.rinpGNjq6(list2, arrayList15);
                                                    if (yluyeVar != null || (!arrayList15.isEmpty() && length2 >= length * 0.95d)) {
                                                        i24 = 2;
                                                        c = 6;
                                                    } else {
                                                        double[] dArr26 = (double[]) yluyeVar.ADIKda;
                                                        int[] iArr10 = (int[]) yluyeVar.AAWjF6fH;
                                                        GLRender_lv1 RJNeFuOXC3 = EffectDef_kpF3wsvz.RJNeFuOXC(dArr26);
                                                        double[] dArr27 = (double[]) RJNeFuOXC3.AAWjF6fH;
                                                        double[] dArr28 = (double[]) RJNeFuOXC3.ETXmI;
                                                        if (EffectDef_kpF3wsvz.Nz1TwXGk(dArr27) < 0.0d) {
                                                            ArrayList arrayList20 = new ArrayList(9);
                                                            int i56 = i23;
                                                            for (int i57 = 9; i56 < i57; i57 = 9) {
                                                                arrayList20.add(Double.valueOf(-dArr27[i56]));
                                                                i56++;
                                                            }
                                                            dArr27 = BVWVeKmIb.eqTAAq9U7(arrayList20);
                                                        }
                                                        double d45 = dArr28[i23];
                                                        double d46 = dArr28[4];
                                                        double d47 = dArr28[8];
                                                        double d48 = dArr28[5];
                                                        double d49 = dArr28[c2];
                                                        double f6rOkeW2 = lwH0w.f6rOkeW(d48, d49, d46 * d47, d45);
                                                        double UI_d50 = dArr28[i];
                                                        double d51 = dArr28[3];
                                                        c = 6;
                                                        double MediaCodec_d52 = dArr28[6];
                                                        if ((((d51 * d49) - (d46 * MediaCodec_d52)) * dArr28[2]) + (f6rOkeW2 - (((d47 * d51) - (d48 * MediaCodec_d52)) * UI_d50)) < 0.0d) {
                                                            i16 = 9;
                                                            ArrayList arrayList21 = new ArrayList(9);
                                                            for (int i58 = i23; i58 < 9; i58++) {
                                                                arrayList21.add(Double.valueOf(-dArr28[i58]));
                                                            }
                                                            dArr28 = BVWVeKmIb.eqTAAq9U7(arrayList21);
                                                        } else {
                                                            i16 = 9;
                                                        }
                                                        double[] dArr29 = new double[i16];
                                                        // fill-array-data instruction
                                                        dArr29[0] = 0.0d;
                                                        dArr29[1] = -1.0d;
                                                        dArr29[2] = 0.0d;
                                                        dArr29[3] = 1.0d;
                                                        dArr29[4] = 0.0d;
                                                        dArr29[5] = 0.0d;
                                                        dArr29[6] = 0.0d;
                                                        dArr29[7] = 0.0d;
                                                        dArr29[8] = 1.0d;
                                                        double[] tbvUv2 = EffectDef_kpF3wsvz.tbvUv(dArr28);
                                                        double[] ABtCvv4 = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(dArr27, dArr29), tbvUv2);
                                                        double[] ABtCvv5 = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(dArr27, EffectDef_kpF3wsvz.tbvUv(dArr29)), tbvUv2);
                                                        i24 = 2;
                                                        double d53 = dArr27[2];
                                                        double d54 = dArr27[5];
                                                        double d55 = dArr27[8];
                                                        double[] dArr30 = new double[3];
                                                        dArr30[i23] = d53;
                                                        dArr30[i] = d54;
                                                        dArr30[2] = d55;
                                                        double d56 = -dArr30[i23];
                                                        double d57 = -dArr30[i];
                                                        double d58 = -dArr30[2];
                                                        double[] dArr31 = new double[3];
                                                        dArr31[i23] = d56;
                                                        dArr31[i] = d57;
                                                        dArr31[2] = d58;
                                                        List<DataModel_yluye> w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(ABtCvv4, dArr30), new DataModel_yluye(ABtCvv4, dArr31), new DataModel_yluye(ABtCvv5, dArr30), new DataModel_yluye(ABtCvv5, dArr31));
                                                        ArrayList arrayList22 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                                                        for (DataModel_yluye yluyeVar4 : w1oFEcp8) {
                                                            arrayList22.add(PoseTrack_Ws70Ncn.pCMOplmOO(d12, arrayList5, false, (double[]) yluyeVar4.ADIKda, (double[]) yluyeVar4.AAWjF6fH, iArr10));
                                                        }
                                                        kD6XDyk.rinpGNjq6(BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(arrayList22, new sYPHYbc(26)), i), arrayList15);
                                                    }
                                                    it = arrayList15.iterator();
                                                    if (it.hasNext()) {
                                                        valueOf = null;
                                                    } else {
                                                        valueOf = Integer.valueOf(((CxxXZgLm) it.next()).ezDzCv6.length);
                                                        while (it.hasNext()) {
                                                            Integer valueOf2 = Integer.valueOf(((CxxXZgLm) it.next()).ezDzCv6.length);
                                                            if (valueOf.compareTo(valueOf2) < 0) {
                                                                valueOf = valueOf2;
                                                            }
                                                        }
                                                    }
                                                    if (valueOf != null) {
                                                        int intValue4 = valueOf.intValue();
                                                        ArrayList arrayList23 = new ArrayList();
                                                        int size7 = arrayList15.size();
                                                        int i59 = i23;
                                                        while (i59 < size7) {
                                                            Object obj5 = arrayList15.get(i59);
                                                            i59++;
                                                            if (((CxxXZgLm) obj5).ezDzCv6.length >= intValue4 * 0.6d) {
                                                                arrayList23.add(obj5);
                                                            }
                                                        }
                                                        list4 = BVWVeKmIb.pKfbhz1(arrayList23, new sYPHYbc(28));
                                                    }
                                                } else {
                                                    arrayList5 = arrayList10;
                                                    i15 = intValue;
                                                    a9dr4 = whjgU;
                                                    UI_i9 = size2;
                                                    d6 = d2;
                                                    d5 = sqrt;
                                                }
                                            } else {
                                                arrayList5 = arrayList10;
                                                i15 = intValue;
                                                a9dr4 = whjgU;
                                                UI_i9 = size2;
                                                d6 = d2;
                                                d5 = sqrt;
                                                c2 = 7;
                                            }
                                            rzbhbrb = rzbhbrb3;
                                            if (yluyeVar != null) {
                                            }
                                            i24 = 2;
                                            c = 6;
                                            it = arrayList15.iterator();
                                            if (it.hasNext()) {
                                            }
                                            if (valueOf != null) {
                                            }
                                        }
                                    }
                                }
                                yluyeVar2 = null;
                                if (yluyeVar != null) {
                                }
                                if (yluyeVar2 != null) {
                                }
                                ArrayList arrayList152 = new ArrayList();
                                if (yluyeVar2 != null) {
                                }
                                rzbhbrb = rzbhbrb3;
                                if (yluyeVar != null) {
                                }
                                i24 = 2;
                                c = 6;
                                it = arrayList152.iterator();
                                if (it.hasNext()) {
                                }
                                if (valueOf != null) {
                                }
                            }
                        }
                        yluyeVar = null;
                        size = arrayList10.size();
                        int[] iArr82 = new int[4];
                        double[] dArr32 = null;
                        i12 = i23;
                        i13 = 300;
                        while (i12 < i13) {
                        }
                        arrayList4 = f6rOkeW;
                        dArr = dArr32;
                        if (dArr != null) {
                            ArrayList arrayList132 = new ArrayList();
                            while (i14 < size) {
                            }
                            VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList132);
                            if (VlVBNV4cW.length >= 8) {
                            }
                        }
                        yluyeVar2 = null;
                        if (yluyeVar != null) {
                        }
                        if (yluyeVar2 != null) {
                        }
                        ArrayList arrayList1522 = new ArrayList();
                        if (yluyeVar2 != null) {
                        }
                        rzbhbrb = rzbhbrb3;
                        if (yluyeVar != null) {
                        }
                        i24 = 2;
                        c = 6;
                        it = arrayList1522.iterator();
                        if (it.hasNext()) {
                        }
                        if (valueOf != null) {
                        }
                    }
                    ArrayList arrayList24 = new ArrayList();
                    for (Object obj6 : list4) {
                        if (((CxxXZgLm) obj6).ezDzCv6.length >= Math.max(30, arrayList4.size() / 3)) {
                            arrayList24.add(obj6);
                        }
                    }
                    if (!arrayList24.isEmpty()) {
                        if (arrayList24.size() == 1) {
                            cxxXZgLm = (CxxXZgLm) arrayList24.get(i23);
                            i19 = 1;
                            arrayList8 = arrayList24;
                            rzbhbrb2 = rzbhbrb;
                            arrayList7 = arrayList4;
                            i20 = i11;
                            Ads_i8 = i15;
                        } else {
                            Iterator it4 = arrayList24.iterator();
                            if (it4.hasNext()) {
                                Object next = it4.next();
                                if (it4.hasNext()) {
                                    i19 = 1;
                                    int i60 = i24;
                                    arrayList7 = arrayList4;
                                    i20 = i11;
                                    Ads_i8 = i15;
                                    double VqSO4Lt4 = VqSO4Lt(qouehm, list, Ads_i8, i20, arrayList7, (CxxXZgLm) next, d);
                                    Object obj7 = next;
                                    while (true) {
                                        Object next2 = it4.next();
                                        arrayList8 = arrayList24;
                                        i24 = i60;
                                        rzbhbrb2 = rzbhbrb;
                                        double d59 = VqSO4Lt4;
                                        double VqSO4Lt5 = VqSO4Lt(qouehm, list, Ads_i8, i20, arrayList7, (CxxXZgLm) next2, d);
                                        if (Double.compare(d59, VqSO4Lt5) < 0) {
                                            obj = next2;
                                        } else {
                                            VqSO4Lt5 = d59;
                                            obj = obj7;
                                        }
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        VqSO4Lt4 = VqSO4Lt5;
                                        rzbhbrb = rzbhbrb2;
                                        i60 = i24;
                                        arrayList24 = arrayList8;
                                        obj7 = obj;
                                    }
                                    obj.getClass();
                                    cxxXZgLm = (CxxXZgLm) obj;
                                } else {
                                    i19 = 1;
                                    arrayList8 = arrayList24;
                                    rzbhbrb2 = rzbhbrb;
                                    obj = next;
                                }
                            } else {
                                i19 = 1;
                                arrayList8 = arrayList24;
                                rzbhbrb2 = rzbhbrb;
                                obj = null;
                            }
                            arrayList7 = arrayList4;
                            i20 = i11;
                            Ads_i8 = i15;
                            obj.getClass();
                            cxxXZgLm = (CxxXZgLm) obj;
                        }
                        CxxXZgLm cxxXZgLm3 = cxxXZgLm;
                        if (arrayList8.size() == i19) {
                            mnmfqkols = this;
                            qouehm3 = qouehm;
                            list3 = list;
                            cxxXZgLm2 = cxxXZgLm3;
                            VqSO4Lt = 1.0d;
                        } else {
                            mnmfqkols = this;
                            qouehm3 = qouehm;
                            list3 = list;
                            VqSO4Lt = mnmfqkols.VqSO4Lt(qouehm3, list3, Ads_i8, i20, arrayList7, cxxXZgLm3, d);
                            cxxXZgLm2 = cxxXZgLm3;
                        }
                        int[] iArr11 = cxxXZgLm2.ezDzCv6;
                        double UI_d60 = cxxXZgLm2.l844Z;
                        i10 = i19;
                        double min = Math.min(UI_d60, 6.0d) * iArr11.length * VqSO4Lt;
                        rzbhbrb = rzbhbrb2;
                        if (UI_d60 < rzbhbrb.UgSSdblux || min <= Graphics_d10) {
                            ghiqyibc = ghiqyibc3;
                            min = Graphics_d10;
                        } else {
                            ghiqyibc = new DataModel_ghIqyIBc(Integer.valueOf(Ads_i8), Integer.valueOf(i20), cxxXZgLm2);
                        }
                        if (UI_d60 >= 4.0d) {
                            ghiqyibc2 = ghiqyibc;
                            Ads_d9 = min;
                            rzbhbrb3 = rzbhbrb;
                            i22 = i10;
                            iArr6 = iArr;
                            break;
                        }
                        ghiqyibc3 = ghiqyibc;
                        Graphics_d10 = min;
                    } else {
                        mnmfqkols = this;
                        qouehm3 = qouehm;
                        list3 = list;
                        Ads_i8 = i15;
                        i10 = 1;
                    }
                    i27 = i28;
                } else {
                    mnmfqkols = this;
                    i7 = i26;
                    Ads_i8 = intValue;
                    a9dr4 = whjgU;
                    UI_i9 = size2;
                    d6 = d2;
                    d5 = sqrt;
                    i10 = i;
                    c = 6;
                    rzbhbrb = rzbhbrb3;
                }
                intValue = Ads_i8;
                i26 = i7 + 1;
                rzbhbrb3 = rzbhbrb;
                i = i10;
                c3 = c;
                whjgU = a9dr4;
                d2 = d6;
                size2 = UI_i9;
                sqrt = d5;
                i23 = 0;
                i25 = 3;
            }
            rzbhbrb3 = rzbhbrb3;
            i22 = i6;
            iArr6 = iArr;
            ghiqyibc2 = ghiqyibc3;
            Ads_d9 = Graphics_d10;
            c3 = c;
            whjgU = a9dr4;
            sqrt = d5;
            DataModel_i21 = 0;
        }
        int i61 = (int) d;
        int size8 = list3.size();
        if (ghiqyibc2 != null) {
            Object obj8 = ghiqyibc2.ADIKda;
            Object obj9 = ghiqyibc2.AAWjF6fH;
            CxxXZgLm cxxXZgLm4 = (CxxXZgLm) ghiqyibc2.QVd7WzeM;
            str = obj8 + "-" + obj9 + " good=" + cxxXZgLm4.ezDzCv6.length + " par=" + cxxXZgLm4.l844Z + " H=" + cxxXZgLm4.UgSSdblux;
        } else {
            str = "tripod";
        }
        StringBuilder qLct9R1Ik4 = lwH0w.qLct9R1Ik("f=", " kfs=", i61, " init=", size8);
        qLct9R1Ik4.append(str);
        String sb = qLct9R1Ik4.toString();
        dLG4I dlg4i2 = mnmfqkols.whjgU;
        dlg4i2.invoke(sb);
        boolean Ads_z4 = ghiqyibc2 == null ? i == true ? 1 : 0 : false;
        HashMap hashMap = new HashMap();
        int size9 = qouehm3.ul9uLJUM.size();
        int[] iArr12 = new int[size9];
        for (int i62 = 0; i62 < size9; i62++) {
            iArr12[i62] = -1;
        }
        ArrayList arrayList25 = new ArrayList();
        ArrayList arrayList26 = new ArrayList();
        if (ghiqyibc2 != null) {
            int intValue5 = ((Number) ghiqyibc2.ADIKda).intValue();
            int intValue6 = ((Number) ghiqyibc2.AAWjF6fH).intValue();
            CxxXZgLm cxxXZgLm5 = (CxxXZgLm) ghiqyibc2.QVd7WzeM;
            hashMap.put(Integer.valueOf(intValue5), new LEH3aiY(new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d}, new double[3]));
            hashMap.put(Integer.valueOf(intValue6), new LEH3aiY(cxxXZgLm5.f6rOkeW, cxxXZgLm5.whjgU));
            ArrayList f6rOkeW3 = qouehm3.f6rOkeW(intValue5, intValue6);
            int[] iArr13 = cxxXZgLm5.ezDzCv6;
            int length3 = iArr13.length;
            int i63 = 0;
            while (i63 < length3) {
                int intValue7 = ((Number) f6rOkeW3.get(iArr13[i63])).intValue();
                ArrayList arrayList27 = f6rOkeW3;
                double[] dArr33 = (double[]) cxxXZgLm5.ul9uLJUM.get(i63);
                iArr12[intValue7] = arrayList25.size();
                arrayList25.add(dArr33);
                arrayList26.add(Integer.valueOf(intValue7));
                i63++;
                f6rOkeW3 = arrayList27;
            }
            int indexOf2 = list3.indexOf(Integer.valueOf(intValue5));
            int indexOf3 = list3.indexOf(Integer.valueOf(intValue6));
            UwABhz = BVWVeKmIb.UwABhz(BVWVeKmIb.xBmcM(list3.subList(0, indexOf2)), BVWVeKmIb.UwABhz(list3.subList(indexOf3 + 1, list3.size()), list3.subList(indexOf2 + 1, indexOf3)));
            i2 = 0;
        } else {
            Iterator it5 = list3.iterator();
            if (it5.hasNext()) {
                obj2 = it5.next();
                if (it5.hasNext()) {
                    int length4 = iArr[((Number) obj2).intValue()].length;
                    while (true) {
                        Object next3 = it5.next();
                        int length5 = iArr[((Number) next3).intValue()].length;
                        if (length4 < length5) {
                            obj2 = next3;
                            length4 = length5;
                        }
                        if (!it5.hasNext()) {
                            break;
                        }
                        qouehm3 = qouehm;
                    }
                }
            }
            obj2.getClass();
            int intValue8 = ((Number) obj2).intValue();
            hashMap.put(Integer.valueOf(intValue8), new LEH3aiY(new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d}, new double[3]));
            int[] iArr14 = iArr[intValue8];
            int length6 = iArr14.length;
            int i64 = 0;
            while (i64 < length6) {
                int i65 = iArr14[i64];
                double whjgU2 = qouehm3.whjgU(i65, intValue8) / d;
                double ezDzCv6 = qouehm3.ezDzCv6(i65, intValue8) / d;
                int i66 = intValue8;
                double[] dArr34 = new double[3];
                dArr34[0] = whjgU2;
                dArr34[i == true ? 1 : 0] = ezDzCv6;
                dArr34[2] = 1.0d;
                double[] nRQYckxJL = EffectDef_kpF3wsvz.nRQYckxJL(dArr34);
                iArr12[i65] = arrayList25.size();
                arrayList25.add(nRQYckxJL);
                arrayList26.add(Integer.valueOf(i65));
                i64++;
                intValue8 = i66;
            }
            int indexOf4 = list3.indexOf(Integer.valueOf(intValue8));
            i2 = 0;
            UwABhz = BVWVeKmIb.UwABhz(BVWVeKmIb.xBmcM(list3.subList(0, indexOf4)), list3.subList(indexOf4 + 1, list3.size()));
        }
        ArrayList arrayList28 = UwABhz;
        int[] iArr15 = iArr12;
        HashMap hashMap2 = hashMap;
        ArrayList arrayList29 = arrayList25;
        AAWjF6fH(this, qouehm3, hashMap2, iArr15, arrayList29, arrayList26, d, false, Ads_z4, 10, 1536);
        ArrayList arrayList30 = arrayList26;
        Set keySet = hashMap2.keySet();
        keySet.getClass();
        Object OOSfM96gc = BVWVeKmIb.OOSfM96gc(keySet);
        OOSfM96gc.getClass();
        int intValue9 = ((Number) OOSfM96gc).intValue();
        Set keySet2 = hashMap2.keySet();
        keySet2.getClass();
        Object DVehOvVpO = BVWVeKmIb.DVehOvVpO(keySet2);
        DVehOvVpO.getClass();
        int intValue10 = ((Number) DVehOvVpO).intValue();
        Iterator it6 = arrayList28.iterator();
        int i67 = i2;
        int i68 = i67;
        int i69 = i68;
        int i70 = i69;
        while (it6.hasNext()) {
            int i71 = i67 + 1;
            int intValue11 = ((Number) it6.next()).intValue();
            oeH2scV0n.f6rOkeW();
            int i72 = intValue11 > intValue10 ? i == true ? 1 : 0 : i2;
            int i73 = intValue11 < intValue9 ? i == true ? 1 : 0 : i2;
            if ((i72 == 0 || i69 == 0) && (i73 == 0 || i70 == 0)) {
                boolean z5 = i72;
                boolean z6 = Ads_z4;
                i3 = intValue10;
                ArrayList arrayList31 = arrayList29;
                boolean z7 = i73;
                int[] iArr16 = iArr15;
                HashMap hashMap3 = hashMap2;
                boolean pCMOplmOO = pCMOplmOO(qouehm, intValue11, hashMap3, iArr16, arrayList31, d, z6);
                int i74 = intValue11;
                hashMap2 = hashMap3;
                iArr15 = iArr16;
                arrayList29 = arrayList31;
                if (pCMOplmOO) {
                    i4 = i71;
                    Ads_z4 = z6;
                    arrayList = arrayList30;
                    qouehm2 = qouehm;
                    arrayList2 = arrayList29;
                    d4 = d;
                } else {
                    if (z2) {
                        i4 = i71;
                        arrayList3 = arrayList30;
                        Ads_z4 = z6;
                    } else {
                        i4 = i71;
                        ArrayList arrayList32 = arrayList30;
                        Ads_z4 = z6;
                        boolean f6rOkeW4 = f6rOkeW(qouehm, i74, hashMap2, iArr15, arrayList29, arrayList32, d, Ads_z4);
                        i74 = i74;
                        hashMap2 = hashMap2;
                        iArr15 = iArr15;
                        arrayList29 = arrayList29;
                        arrayList3 = arrayList32;
                        if (f6rOkeW4) {
                            arrayList = arrayList3;
                            qouehm2 = qouehm;
                            d4 = d;
                            arrayList2 = arrayList29;
                        }
                    }
                    dlg4i2.invoke("register failed at kf " + i74 + " (forward=" + z5 + " backward=" + z7 + ")");
                    if (z2) {
                    }
                    if (z5 != 0) {
                        i69 = i == true ? 1 : 0;
                    }
                    if (z7 != 0) {
                        i70 = i == true ? 1 : 0;
                    }
                }
                int[] iArr17 = iArr15;
                HashMap hashMap4 = hashMap2;
                K9OlLG(qouehm2, i74, hashMap4, iArr17, arrayList2, arrayList, d4, Ads_z4);
                hashMap2 = hashMap4;
                iArr15 = iArr17;
                arrayList29 = arrayList2;
                ArrayList arrayList33 = arrayList;
                i68++;
                if (i68 >= (z2 ? 8 : 5)) {
                    i5 = i3;
                    AAWjF6fH(this, qouehm, hashMap2, iArr15, arrayList29, arrayList33, d, false, Ads_z4, z2 ? 5 : 8, 1536);
                    whjgU(qouehm, hashMap2, iArr15, arrayList29, arrayList33, d, d2 * 3.0d);
                    arrayList33 = arrayList33;
                    arrayList29 = arrayList29;
                    iArr15 = iArr15;
                    hashMap2 = hashMap2;
                    i68 = 0;
                } else {
                    i5 = i3;
                }
                i67 = i4;
                dlg4i.invoke(Float.valueOf((i67 / arrayList28.size()) * 0.85f));
                arrayList30 = arrayList33;
                intValue10 = i5;
                i2 = 0;
            } else {
                i4 = i71;
                i3 = intValue10;
                arrayList3 = arrayList30;
            }
            intValue10 = i3;
            arrayList30 = arrayList3;
            i67 = i4;
            i2 = 0;
        }
        ArrayList arrayList34 = arrayList30;
        if (hashMap2.size() < 2) {
            throw new YRCaO6ay(bsm5SQgf.AAWjF6fH);
        }
        AAWjF6fH(this, qouehm, hashMap2, iArr15, arrayList29, arrayList34, d, false, Ads_z4, z2 ? 8 : 12, 1536);
        boolean z8 = Ads_z4;
        HashMap hashMap5 = hashMap2;
        int[] iArr18 = iArr15;
        ArrayList arrayList35 = arrayList29;
        whjgU(qouehm, hashMap5, iArr18, arrayList35, arrayList34, d, d2 * 2.5d);
        ArrayList arrayList36 = arrayList34;
        ArrayList arrayList37 = arrayList35;
        int[] iArr19 = iArr18;
        HashMap hashMap6 = hashMap5;
        if (Ads_z && !z8) {
            DataModel_yluye ADIKda = ADIKda(qouehm, hashMap6, iArr19, arrayList37, arrayList36, d, true, false, 40, true, 1.0E-10d);
            if (ADIKda != null) {
                double d61 = 0.5d * d;
                double d62 = d * 2.0d;
                double doubleValue = ((Number) ADIKda.AAWjF6fH).doubleValue();
                if (d61 <= doubleValue && doubleValue <= d62) {
                    DataModel_yluye AAWjF6fH = AAWjF6fH(this, qouehm, hashMap6, iArr19, arrayList37, arrayList36, d, true, false, 40, 512);
                    double doubleValue2 = AAWjF6fH != null ? ((Number) AAWjF6fH.AAWjF6fH).doubleValue() : d;
                    whjgU(qouehm, hashMap6, iArr19, arrayList37, arrayList36, doubleValue2, 2.0d * d2);
                    arrayList36 = arrayList36;
                    arrayList37 = arrayList37;
                    iArr19 = iArr19;
                    hashMap6 = hashMap6;
                    DataModel_yluye AAWjF6fH2 = AAWjF6fH(this, qouehm, hashMap6, iArr19, arrayList37, arrayList36, doubleValue2, true, false, 15, 512);
                    d3 = AAWjF6fH2 != null ? ((Number) AAWjF6fH2.AAWjF6fH).doubleValue() : doubleValue2;
                    z3 = z8;
                    dlg4i.invoke(Float.valueOf(1.0f));
                    HashMap hashMap7 = hashMap6;
                    int[] iArr20 = iArr19;
                    ArrayList arrayList38 = arrayList37;
                    return new kt3DwK(d3, hashMap7, iArr20, arrayList38, arrayList36, z3, l844Z(qouehm, hashMap7, iArr20, arrayList38, d3));
                }
            }
        } else if (!z2) {
            z3 = z8;
            AAWjF6fH(this, qouehm, hashMap6, iArr19, arrayList37, arrayList36, d, false, z3, 8, 1536);
            d3 = d;
            dlg4i.invoke(Float.valueOf(1.0f));
            HashMap hashMap72 = hashMap6;
            int[] iArr202 = iArr19;
            ArrayList arrayList382 = arrayList37;
            return new kt3DwK(d3, hashMap72, iArr202, arrayList382, arrayList36, z3, l844Z(qouehm, hashMap72, iArr202, arrayList382, d3));
        }
        z3 = z8;
        d3 = d;
        dlg4i.invoke(Float.valueOf(1.0f));
        HashMap hashMap722 = hashMap6;
        int[] iArr2022 = iArr19;
        ArrayList arrayList3822 = arrayList37;
        return new kt3DwK(d3, hashMap722, iArr2022, arrayList3822, arrayList36, z3, l844Z(qouehm, hashMap722, iArr2022, arrayList3822, d3));
    }

    public final double VqSO4Lt(qoUEhM qouehm, List list, int i, int i2, ArrayList arrayList, CxxXZgLm cxxXZgLm, double d) {
        qoUEhM qouehm2 = qouehm;
        HashMap hashMap = new HashMap();
        int[] iArr = cxxXZgLm.ezDzCv6;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            hashMap.put(arrayList.get(iArr[i4]), cxxXZgLm.ul9uLJUM.get(i4));
        }
        int indexOf = list.indexOf(Integer.valueOf(i2));
        int indexOf2 = list.indexOf(Integer.valueOf(i));
        int i5 = 3;
        List tDwmhV29 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.UwABhz(BVWVeKmIb.xBmcM(list.subList(Math.max(0, indexOf2 - 2), indexOf2)), list.subList(indexOf + 1, Math.min(list.size(), indexOf + 3))), 2);
        if (tDwmhV29.isEmpty()) {
            return 1.0d;
        }
        LEH3aiY lEH3aiY = new LEH3aiY(cxxXZgLm.f6rOkeW, cxxXZgLm.whjgU);
        Iterator it = tDwmhV29.iterator();
        int i6 = 0;
        int i7 = 0;
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            int[] iArr2 = qouehm2.l844Z[intValue];
            ArrayList arrayList2 = new ArrayList();
            int length2 = iArr2.length;
            for (int Ads_i8 = i3; Ads_i8 < length2; Ads_i8++) {
                int UI_i9 = iArr2[Ads_i8];
                if (hashMap.containsKey(Integer.valueOf(UI_i9))) {
                    arrayList2.add(Integer.valueOf(UI_i9));
                }
            }
            if (arrayList2.size() >= 8) {
                LEH3aiY whjgU = (intValue < i ? new LEH3aiY(new double[]{1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d}, new double[i5]) : lEH3aiY).whjgU();
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size = arrayList2.size();
                int i10 = i3;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    Object obj2 = hashMap.get(Integer.valueOf(((Number) obj).intValue()));
                    obj2.getClass();
                    arrayList3.add((double[]) obj2);
                }
                int size2 = arrayList2.size();
                double[] dArr = new double[size2];
                for (int i11 = 0; i11 < size2; i11++) {
                    dArr[i11] = qouehm2.whjgU(((Number) arrayList2.get(i11)).intValue(), intValue);
                }
                int size3 = arrayList2.size();
                double[] dArr2 = new double[size3];
                int i12 = 0;
                while (i12 < size3) {
                    dArr2[i12] = qouehm2.ezDzCv6(((Number) arrayList2.get(i12)).intValue(), intValue);
                    i12++;
                    it = it;
                }
                Iterator it2 = it;
                double[] HyZdy = Timeline_lEaEuxc.HyZdy(whjgU, arrayList3, dArr, dArr2, d, this.ul9uLJUM, false, 12);
                i6 += HyZdy.length;
                int length3 = HyZdy.length;
                int i13 = 0;
                int i14 = 0;
                while (i13 < length3) {
                    double[] dArr3 = HyZdy;
                    if (HyZdy[i13] < this.ezDzCv6 * 2.0d) {
                        i14++;
                    }
                    i13++;
                    HyZdy = dArr3;
                }
                i7 += i14;
                if (intValue > i2) {
                    qouehm2 = qouehm;
                    it = it2;
                    lEH3aiY = whjgU;
                } else {
                    qouehm2 = qouehm;
                    it = it2;
                }
                i3 = 0;
                i5 = 3;
            } else {
                qouehm2 = qouehm;
            }
        }
        if (i6 == 0) {
            return 1.0d;
        }
        return i7 / i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList ezDzCv6(qoUEhM qouehm, kt3DwK kt3dwk, LEH3aiY[] lEH3aiYArr) {
        Iterator it;
        double d;
        double[] wZgCypW;
        char c;
        double[] dArr;
        ?? r25;
        int i;
        double d2;
        boolean Ads_z;
        double sqrt;
        char c2;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        int length = lEH3aiYArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            LEH3aiY lEH3aiY = lEH3aiYArr[i2];
            if (lEH3aiY != null) {
                hashMap.put(Integer.valueOf(i2), lEH3aiY);
            }
        }
        Iterator it2 = qouehm.ul9uLJUM.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            int i4 = i3 + 1;
            iCSxP icsxp = (iCSxP) it2.next();
            boolean z2 = true;
            yLL1s yll1s = new yLL1s(icsxp.whjgU, icsxp.ezDzCv6(), 1);
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = yll1s.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it3;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                Object next = vga4y9fVar.next();
                if (hashMap.containsKey(Integer.valueOf(((Number) next).intValue()))) {
                    arrayList2.add(next);
                }
            }
            if (arrayList2.size() >= 2) {
                int[] iArr = kt3dwk.ezDzCv6;
                double d3 = kt3dwk.f6rOkeW;
                int i5 = iArr[i3];
                it = it2;
                double d4 = this.ezDzCv6;
                if (i5 >= 0) {
                    c2 = 2;
                    wZgCypW = (double[]) kt3dwk.ul9uLJUM.get(i5);
                } else {
                    char c3 = 2;
                    if (kt3dwk.l844Z) {
                        int intValue = ((Number) arrayList2.get(arrayList2.size() / 2)).intValue();
                        Object obj = hashMap.get(Integer.valueOf(intValue));
                        obj.getClass();
                        double[] nRQYckxJL = EffectDef_kpF3wsvz.nRQYckxJL(new double[]{qouehm.whjgU(i3, intValue) / d3, qouehm.ezDzCv6(i3, intValue) / d3, 1.0d});
                        wZgCypW = EffectDef_kpF3wsvz.A05T2PMh(((LEH3aiY) obj).f6rOkeW, nRQYckxJL[0], nRQYckxJL[1], nRQYckxJL[2]);
                        c2 = c3;
                    } else {
                        if (arrayList2.size() < 5) {
                            d = d3;
                            wZgCypW = null;
                            c = c3;
                        } else {
                            d = d3;
                            wZgCypW = wZgCypW(qouehm, i3, arrayList2, hashMap, kt3dwk.f6rOkeW, 2.0d * d4);
                            c = c3;
                        }
                        if (wZgCypW != null) {
                            continue;
                        } else {
                            int max = Math.max(1, arrayList2.size() / 12);
                            int size = arrayList2.size() - 1;
                            if (max <= 0) {
                                Analytics_hLre3N.wZgCypW(lwH0w.ADIKda(max, "Step must be positive, was: ", "."));
                                return null;
                            }
                            int efpUr = EffectDef_P7QN3tBz.efpUr(0, size, max);
                            if (efpUr >= 0) {
                                int i6 = 0;
                                int i7 = 0;
                                d2 = 0.0d;
                                while (true) {
                                    Ads_z = z2;
                                    int intValue2 = ((Number) arrayList2.get(i6)).intValue();
                                    dArr = wZgCypW;
                                    Object obj2 = hashMap.get(Integer.valueOf(intValue2));
                                    obj2.getClass();
                                    double whjgU = qouehm.whjgU(i3, intValue2);
                                    double ezDzCv6 = qouehm.ezDzCv6(i3, intValue2);
                                    double[] ezDzCv62 = ((LEH3aiY) obj2).ezDzCv6(dArr[0], dArr[Ads_z ? 1 : 0], dArr[c]);
                                    double d5 = ezDzCv62[c];
                                    if (d5 <= 1.0E-9d) {
                                        sqrt = Double.POSITIVE_INFINITY;
                                    } else {
                                        double d6 = ((ezDzCv62[0] * d) / d5) - whjgU;
                                        double d7 = ((ezDzCv62[Ads_z ? 1 : 0] * d) / d5) - ezDzCv6;
                                        sqrt = Math.sqrt((d7 * d7) + (d6 * d6));
                                    }
                                    d2 += sqrt;
                                    i7++;
                                    if (i6 == efpUr) {
                                        break;
                                    }
                                    i6 += max;
                                    z2 = Ads_z ? 1 : 0;
                                    wZgCypW = dArr;
                                }
                                i = i7;
                                r25 = Ads_z;
                            } else {
                                dArr = wZgCypW;
                                r25 = 1;
                                i = 0;
                                d2 = 0.0d;
                            }
                            double d8 = i > 0 ? d2 / i : 0.0d;
                            if (Math.abs(d8) <= Double.MAX_VALUE && d8 <= d4 * 3.0d) {
                                arrayList.add(new VLVvieiBG(dArr[0], dArr[r25], dArr[c], ((Number) BVWVeKmIb.K54fJgGL(arrayList2)).intValue(), ((Number) BVWVeKmIb.Kw4VCW3(arrayList2)).intValue(), d8, icsxp.f6rOkeW));
                            }
                        }
                        it2 = it;
                        i3 = i4;
                    }
                }
                d = d3;
                c = c2;
                if (wZgCypW != null) {
                }
                it2 = it;
                i3 = i4;
            } else {
                it = it2;
            }
            it2 = it;
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0387, code lost:
    
        if (f6rOkeW(r48, r2, r50, r51, r52, r53, r54, r56) != false) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(qoUEhM qouehm, int i, HashMap hashMap, int[] iArr, ArrayList arrayList, ArrayList arrayList2, double d, boolean Ads_z) {
        Object obj;
        int[][] iArr2;
        Object obj2;
        String str;
        dLG4I dlg4i;
        int i2;
        int i3;
        int i4;
        int i5;
        int nextInt;
        int i6;
        int i7;
        double d2;
        ArrayList arrayList3;
        LEH3aiY lEH3aiY;
        int Ads_i8;
        ArrayList arrayList4;
        int UI_i9;
        String str2;
        dLG4I dlg4i2;
        int i10;
        LEH3aiY lEH3aiY2;
        int i11;
        int i12;
        ArrayList arrayList5;
        double d3;
        double sqrt;
        mNmFqkolS mnmfqkols = this;
        int i13 = i;
        int[][] iArr3 = qouehm.l844Z;
        Set keySet = hashMap.keySet();
        keySet.getClass();
        Iterator it = keySet.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int abs = Math.abs(((Integer) next).intValue() - i13);
                while (true) {
                    Object next2 = it.next();
                    int abs2 = Math.abs(((Integer) next2).intValue() - i13);
                    if (abs > abs2) {
                        next = next2;
                        abs = abs2;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    mnmfqkols = this;
                }
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return false;
        }
        int intValue = num.intValue();
        dLG4I dlg4i3 = mnmfqkols.whjgU;
        if (Ads_z) {
            iArr2 = iArr3;
            obj2 = num;
            str = "kf ";
            dlg4i = dlg4i3;
            i2 = 2;
            i3 = intValue;
            i4 = i13;
        } else {
            LEH3aiY lEH3aiY3 = (LEH3aiY) hashMap.get(num);
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            if (lEH3aiY3 == null) {
                UI_i9 = intValue;
                iArr2 = iArr3;
                obj2 = num;
                str2 = "kf ";
                dlg4i2 = dlg4i3;
                i2 = 2;
            } else {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                i2 = 2;
                ArrayList arrayList9 = qouehm.ul9uLJUM;
                int i14 = 0;
                int[] iArr4 = iArr3[intValue];
                int i15 = 1;
                int length = iArr4.length;
                int i16 = 0;
                while (true) {
                    d2 = 0.0d;
                    if (i16 >= length) {
                        break;
                    }
                    int i17 = i16;
                    int i18 = iArr4[i17];
                    int[][] iArr5 = iArr3;
                    int i19 = iArr[i18];
                    if (i19 >= 0) {
                        double d4 = lEH3aiY3.ezDzCv6(((double[]) arrayList.get(i19))[0], ((double[]) arrayList.get(i19))[1], ((double[]) arrayList.get(i19))[2])[2];
                        if (d4 > 0.0d) {
                            arrayList6.add(Double.valueOf(qouehm.whjgU(i18, intValue)));
                            arrayList7.add(Double.valueOf(qouehm.ezDzCv6(i18, intValue)));
                            arrayList8.add(Double.valueOf(d4));
                        }
                    }
                    i16 = i17 + 1;
                    iArr3 = iArr5;
                }
                iArr2 = iArr3;
                boolean z2 = arrayList8.size() >= 8;
                if (z2) {
                    lEH3aiY = lEH3aiY3;
                    Ads_i8 = intValue;
                    arrayList3 = arrayList8;
                    arrayList4 = arrayList2;
                } else {
                    arrayList3 = arrayList8;
                    Double QVd7WzeM = QVd7WzeM(qouehm, intValue, lEH3aiY3, iArr, arrayList, arrayList2);
                    lEH3aiY = lEH3aiY3;
                    Ads_i8 = intValue;
                    arrayList4 = arrayList2;
                    if (QVd7WzeM != null) {
                        d2 = QVd7WzeM.doubleValue();
                    } else {
                        UI_i9 = Ads_i8;
                        obj2 = num;
                        str2 = "kf ";
                        dlg4i2 = dlg4i3;
                    }
                }
                int size = arrayList3.size();
                double[] dArr = new double[size];
                boolean z3 = z2;
                List mEMVIKn1G = BVWVeKmIb.mEMVIKn1G(oq9Xze3p.udFZ2CUi(arrayList3));
                obj2 = num;
                ArrayList arrayList10 = new ArrayList();
                dlg4i2 = dlg4i3;
                int[] iArr6 = iArr2[Ads_i8];
                str2 = "kf ";
                int length2 = iArr6.length;
                int i20 = 0;
                while (i20 < length2) {
                    int DataModel_i21 = length2;
                    int i22 = iArr6[i20];
                    if (iArr[i22] < 0) {
                        i12 = i20;
                        if (((iCSxP) arrayList9.get(i22)).whjgU(i13)) {
                            double whjgU = qouehm.whjgU(i22, Ads_i8);
                            double ezDzCv6 = qouehm.ezDzCv6(i22, Ads_i8);
                            if (z3) {
                                for (int i23 = i14; i23 < size; i23++) {
                                    double doubleValue = ((Number) arrayList6.get(i23)).doubleValue() - whjgU;
                                    double doubleValue2 = ((Number) arrayList7.get(i23)).doubleValue() - ezDzCv6;
                                    dArr[i23] = (doubleValue2 * doubleValue2) + (doubleValue * doubleValue);
                                }
                                ArrayList arrayList11 = (ArrayList) mEMVIKn1G;
                                i11 = size;
                                if (arrayList11.size() > i15) {
                                    ZX2rm3VDs.CaRhJh1(mEMVIKn1G, new t4kHMQhQ(dArr, i14));
                                }
                                double[] dArr2 = new double[8];
                                int i24 = 0;
                                for (int i25 = 8; i24 < i25; i25 = 8) {
                                    int i26 = i24;
                                    Object obj3 = arrayList3.get(((Number) arrayList11.get(i24)).intValue());
                                    obj3.getClass();
                                    dArr2[i26] = ((Number) obj3).doubleValue();
                                    i24 = i26 + 1;
                                }
                                arrayList5 = arrayList3;
                                Arrays.sort(dArr2);
                                d3 = dArr2[4];
                            } else {
                                i11 = size;
                                arrayList5 = arrayList3;
                                d3 = d2;
                            }
                            double[] dArr3 = lEH3aiY.f6rOkeW;
                            double[] dArr4 = lEH3aiY.whjgU;
                            double[] A05T2PMh = EffectDef_kpF3wsvz.A05T2PMh(dArr3, ((whjgU * d3) / d) - dArr4[0], ((ezDzCv6 * d3) / d) - dArr4[1], d3 - dArr4[2]);
                            iCSxP icsxp = (iCSxP) arrayList9.get(i22);
                            if (!hashMap.isEmpty()) {
                                for (Map.Entry entry : hashMap.entrySet()) {
                                    lEH3aiY2 = lEH3aiY;
                                    int intValue2 = ((Number) entry.getKey()).intValue();
                                    LEH3aiY lEH3aiY4 = (LEH3aiY) entry.getValue();
                                    if (intValue2 == Ads_i8 || !icsxp.whjgU(intValue2)) {
                                        i10 = Ads_i8;
                                    } else {
                                        double whjgU2 = qouehm.whjgU(i22, intValue2);
                                        double ezDzCv62 = qouehm.ezDzCv6(i22, intValue2);
                                        lEH3aiY4.getClass();
                                        double[] ezDzCv63 = lEH3aiY4.ezDzCv6(A05T2PMh[0], A05T2PMh[1], A05T2PMh[2]);
                                        double d5 = ezDzCv63[2];
                                        if (d5 <= 1.0E-9d) {
                                            sqrt = Double.POSITIVE_INFINITY;
                                        } else {
                                            double d6 = ((ezDzCv63[0] * d) / d5) - whjgU2;
                                            double d7 = ((ezDzCv63[1] * d) / d5) - ezDzCv62;
                                            sqrt = Math.sqrt((d7 * d7) + (d6 * d6));
                                        }
                                        i10 = Ads_i8;
                                        if (sqrt <= mnmfqkols.ezDzCv6 * 3.0d) {
                                        }
                                    }
                                    Ads_i8 = i10;
                                    lEH3aiY = lEH3aiY2;
                                }
                            }
                            i10 = Ads_i8;
                            lEH3aiY2 = lEH3aiY;
                            iArr[i22] = arrayList.size();
                            arrayList.add(A05T2PMh);
                            arrayList4.add(Integer.valueOf(i22));
                            arrayList10.add(Integer.valueOf(i22));
                            i20 = i12 + 1;
                            arrayList3 = arrayList5;
                            Ads_i8 = i10;
                            length2 = DataModel_i21;
                            size = i11;
                            lEH3aiY = lEH3aiY2;
                            i14 = 0;
                            i15 = 1;
                            i13 = i;
                        } else {
                            i10 = Ads_i8;
                            lEH3aiY2 = lEH3aiY;
                            i11 = size;
                        }
                    } else {
                        i10 = Ads_i8;
                        lEH3aiY2 = lEH3aiY;
                        i11 = size;
                        i12 = i20;
                    }
                    arrayList5 = arrayList3;
                    i20 = i12 + 1;
                    arrayList3 = arrayList5;
                    Ads_i8 = i10;
                    length2 = DataModel_i21;
                    size = i11;
                    lEH3aiY = lEH3aiY2;
                    i14 = 0;
                    i15 = 1;
                    i13 = i;
                }
                UI_i9 = Ads_i8;
                isrlw8zyg = arrayList10;
            }
            if (isrlw8zyg.isEmpty()) {
                i4 = i;
                i3 = UI_i9;
                dlg4i = dlg4i2;
                str = str2;
            } else {
                i3 = UI_i9;
                i4 = i;
                if (mnmfqkols.pCMOplmOO(qouehm, i, hashMap, iArr, arrayList, d, Ads_z)) {
                    StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik(str2, " registered on ", i4, " depth-prior points from kf ", isrlw8zyg.size());
                    qLct9R1Ik.append(i3);
                    dlg4i2.invoke(qLct9R1Ik.toString());
                    return true;
                }
                dlg4i = dlg4i2;
                str = str2;
                Iterator it2 = isrlw8zyg.iterator();
                while (it2.hasNext()) {
                    iArr[((Number) it2.next()).intValue()] = -1;
                }
            }
        }
        int i27 = i2;
        if (Math.abs(i4 - i3) >= i27) {
            int i28 = (i3 + i4) / i27;
            if (!pCMOplmOO(qouehm, i28, hashMap, iArr, arrayList, d, Ads_z)) {
                i5 = i27;
            }
            K9OlLG(qouehm, i28, hashMap, iArr, arrayList, arrayList2, d, Ads_z);
            return pCMOplmOO(qouehm, i4, hashMap, iArr, arrayList, d, Ads_z) || f6rOkeW(qouehm, i, hashMap, iArr, arrayList, arrayList2, d, Ads_z);
        }
        i5 = i27;
        int i29 = i4;
        int[] iArr7 = iArr2[i29];
        if (iArr7.length < 30) {
            return false;
        }
        Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(Math.min(i3, i29), Math.max(i3, i29));
        if ((rinpGNjq6 instanceof Collection) && ((Collection) rinpGNjq6).isEmpty()) {
            return false;
        }
        Iterator it3 = rinpGNjq6.iterator();
        do {
            vga4y9f vga4y9fVar = (vga4y9f) it3;
            if (!vga4y9fVar.QVd7WzeM) {
                return false;
            }
            nextInt = vga4y9fVar.nextInt();
        } while (qouehm.f6rOkeW(nextInt, nextInt + 1).size() >= 15);
        Object obj4 = hashMap.get(obj2);
        obj4.getClass();
        LEH3aiY whjgU3 = ((LEH3aiY) obj4).whjgU();
        double[] dArr5 = whjgU3.whjgU;
        if (Ads_z) {
            i6 = i3;
        } else {
            int i30 = i3;
            Double QVd7WzeM2 = QVd7WzeM(qouehm, i30, whjgU3, iArr, arrayList, arrayList2);
            i6 = i30;
            if (QVd7WzeM2 == null) {
                return false;
            }
            double doubleValue3 = QVd7WzeM2.doubleValue();
            int length3 = iArr7.length;
            int i31 = 0;
            while (i31 < length3) {
                int i32 = iArr7[i31];
                if (iArr[i32] < 0) {
                    i7 = length3;
                    double[] A05T2PMh2 = EffectDef_kpF3wsvz.A05T2PMh(whjgU3.f6rOkeW, ((qouehm.whjgU(i32, i29) * doubleValue3) / d) - dArr5[0], ((qouehm.ezDzCv6(i32, i29) * doubleValue3) / d) - dArr5[1], doubleValue3 - dArr5[i5]);
                    iArr[i32] = arrayList.size();
                    arrayList.add(A05T2PMh2);
                    arrayList2.add(Integer.valueOf(i32));
                } else {
                    i7 = length3;
                }
                i31++;
                length3 = i7;
            }
        }
        hashMap.put(Integer.valueOf(i29), whjgU3);
        dlg4i.invoke(str + i29 + ": Ads_no track survives from kf " + i6 + " — continued from its camera");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean pCMOplmOO(qoUEhM qouehm, int i, HashMap hashMap, int[] iArr, ArrayList arrayList, double d, boolean Ads_z) {
        Object obj;
        boolean z2;
        double d2;
        int[][] iArr2 = qouehm.l844Z;
        int[] iArr3 = iArr2[i];
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (int i3 : iArr3) {
            if (iArr[i3] >= 0) {
                arrayList2.add(Integer.valueOf(i3));
            }
        }
        int size = arrayList2.size();
        dLG4I dlg4i = this.whjgU;
        char c = '\f';
        if (size < 12) {
            int size2 = arrayList2.size();
            int length = iArr2[i].length;
            StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("kf ", " sees ", i, " Ads_of ", size2);
            qLct9R1Ik.append(length);
            qLct9R1Ik.append(" tracks with a 3D point");
            dlg4i.invoke(qLct9R1Ik.toString());
            return false;
        }
        Set keySet = hashMap.keySet();
        keySet.getClass();
        Iterator it = keySet.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int abs = Math.abs(((Integer) next).intValue() - i);
                while (true) {
                    Object next2 = it.next();
                    int abs2 = Math.abs(((Integer) next2).intValue() - i);
                    if (abs > abs2) {
                        next = next2;
                        abs = abs2;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    c = c;
                    i2 = i2;
                }
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return i2;
        }
        int intValue = num.intValue();
        Object obj2 = hashMap.get(num);
        obj2.getClass();
        LEH3aiY whjgU = ((LEH3aiY) obj2).whjgU();
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size3 = arrayList2.size();
        int i4 = i2;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            arrayList3.add((double[]) arrayList.get(iArr[((Number) obj3).intValue()]));
        }
        int size4 = arrayList2.size();
        double[] dArr = new double[size4];
        for (int i5 = i2; i5 < size4; i5++) {
            dArr[i5] = qouehm.whjgU(((Number) arrayList2.get(i5)).intValue(), i);
        }
        int size5 = arrayList2.size();
        double[] dArr2 = new double[size5];
        for (int i6 = i2; i6 < size5; i6++) {
            dArr2[i6] = qouehm.ezDzCv6(((Number) arrayList2.get(i6)).intValue(), i);
        }
        double[] HyZdy = Timeline_lEaEuxc.HyZdy(whjgU, arrayList3, dArr, dArr2, d, this.ul9uLJUM * 2.0d, Ads_z, 15);
        boolean z3 = true;
        yLL1s yll1s = new yLL1s(0, HyZdy.length - 1, 1);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it2;
            z2 = z3;
            boolean Ads_z4 = vga4y9fVar.QVd7WzeM;
            Iterator it3 = it2;
            d2 = this.ezDzCv6;
            if (!Ads_z4) {
                break;
            }
            Object next3 = vga4y9fVar.next();
            if (HyZdy[((Number) next3).intValue()] < d2 * 6.0d) {
                arrayList4.add(next3);
            }
            z3 = z2;
            it2 = it3;
        }
        if (arrayList4.size() < 12) {
            int size6 = arrayList4.size();
            int size7 = arrayList2.size();
            StringBuilder qLct9R1Ik2 = lwH0w.qLct9R1Ik("kf ", ": ", i, " Ads_of ", size6);
            qLct9R1Ik2.append(size7);
            qLct9R1Ik2.append(" points within 6 px (seeded from kf ");
            qLct9R1Ik2.append(intValue);
            qLct9R1Ik2.append(")");
            dlg4i.invoke(qLct9R1Ik2.toString());
            return false;
        }
        ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
        int size8 = arrayList4.size();
        int i7 = 0;
        while (i7 < size8) {
            Object obj4 = arrayList4.get(i7);
            i7++;
            arrayList5.add((double[]) arrayList3.get(((Number) obj4).intValue()));
            arrayList2 = arrayList2;
        }
        ArrayList arrayList6 = arrayList2;
        int size9 = arrayList4.size();
        double[] dArr3 = new double[size9];
        for (int Ads_i8 = 0; Ads_i8 < size9; Ads_i8++) {
            dArr3[Ads_i8] = dArr[((Number) arrayList4.get(Ads_i8)).intValue()];
        }
        int size10 = arrayList4.size();
        double[] dArr4 = new double[size10];
        for (int UI_i9 = 0; UI_i9 < size10; UI_i9++) {
            dArr4[UI_i9] = dArr2[((Number) arrayList4.get(UI_i9)).intValue()];
        }
        double[] HyZdy2 = Timeline_lEaEuxc.HyZdy(whjgU, arrayList5, dArr3, dArr4, d, this.ul9uLJUM, Ads_z, 12);
        int i10 = 0;
        for (double d3 : HyZdy2) {
            if (d3 < 3.0d * d2) {
                i10++;
            }
        }
        if (i10 >= 12 && i10 >= arrayList6.size() * 0.35d) {
            hashMap.put(Integer.valueOf(i), whjgU);
            return z2;
        }
        int size11 = arrayList6.size();
        StringBuilder qLct9R1Ik3 = lwH0w.qLct9R1Ik("kf ", ": ", i, " inliers Ads_of ", i10);
        qLct9R1Ik3.append(size11);
        qLct9R1Ik3.append(" points (seeded from kf ");
        qLct9R1Ik3.append(intValue);
        qLct9R1Ik3.append(")");
        dlg4i.invoke(qLct9R1Ik3.toString());
        return false;
    }

    public final double[] wZgCypW(qoUEhM qouehm, int i, ArrayList arrayList, HashMap hashMap, double d, double d2) {
        List list;
        double sqrt;
        int i2 = 0;
        char c = 1;
        if (arrayList.size() > 8) {
            double size = (arrayList.size() - 1) / 7.0d;
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 8);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            Iterator it = rinpGNjq6.iterator();
            while (true) {
                if (!((vga4y9f) it).QVd7WzeM) {
                    break;
                }
                arrayList2.add(Integer.valueOf(((Number) arrayList.get((int) (r11.nextInt() * size))).intValue()));
            }
            list = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2));
        } else {
            list = arrayList;
        }
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Object obj = hashMap.get(Integer.valueOf(((Number) it2.next()).intValue()));
            obj.getClass();
            arrayList3.add((LEH3aiY) obj);
        }
        int size2 = list.size();
        double[] dArr = new double[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            dArr[i3] = qouehm.whjgU(i, ((Number) list.get(i3)).intValue()) / d;
        }
        int size3 = list.size();
        double[] dArr2 = new double[size3];
        for (int i4 = 0; i4 < size3; i4++) {
            dArr2[i4] = qouehm.ezDzCv6(i, ((Number) list.get(i4)).intValue()) / d;
        }
        double[] efpUr = PoseTrack_Ws70Ncn.efpUr(arrayList3, dArr, dArr2);
        if (efpUr == null) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
        int size4 = arrayList3.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            arrayList4.add(((LEH3aiY) obj2).f6rOkeW());
        }
        int size5 = arrayList4.size();
        double d3 = 0.0d;
        int i6 = 0;
        while (i6 < size5) {
            int i7 = i6 + 1;
            int size6 = arrayList4.size();
            int Ads_i8 = i7;
            while (Ads_i8 < size6) {
                double d4 = efpUr[i2] - ((double[]) arrayList4.get(i6))[i2];
                double d5 = efpUr[c] - ((double[]) arrayList4.get(i6))[c];
                double d6 = efpUr[2] - ((double[]) arrayList4.get(i6))[2];
                int UI_i9 = i2;
                char c2 = c;
                double[] dArr3 = new double[3];
                dArr3[UI_i9] = d4;
                dArr3[c2] = d5;
                dArr3[2] = d6;
                double[] nRQYckxJL = EffectDef_kpF3wsvz.nRQYckxJL(dArr3);
                double d7 = efpUr[UI_i9] - ((double[]) arrayList4.get(Ads_i8))[UI_i9];
                double d8 = efpUr[c2] - ((double[]) arrayList4.get(Ads_i8))[c2];
                double Ads_d9 = efpUr[2] - ((double[]) arrayList4.get(Ads_i8))[2];
                double[] dArr4 = new double[3];
                dArr4[UI_i9] = d7;
                dArr4[c2] = d8;
                dArr4[2] = Ads_d9;
                d3 = Math.max(d3, (Math.acos(EffectDef_p54LN8d.lfEweIeJ(EffectDef_kpF3wsvz.BeCsUfuE(nRQYckxJL, EffectDef_kpF3wsvz.nRQYckxJL(dArr4)), -1.0d, 1.0d)) * 180.0d) / 3.141592653589793d);
                Ads_i8++;
                i2 = UI_i9;
                c = c2;
            }
            i6 = i7;
        }
        int i10 = i2;
        char c3 = c;
        if (d3 < this.f6rOkeW.HFMOOd6dn) {
            return null;
        }
        int size7 = arrayList.size();
        int i11 = i10;
        while (i11 < size7) {
            Object obj3 = arrayList.get(i11);
            i11++;
            int intValue = ((Number) obj3).intValue();
            Object obj4 = hashMap.get(Integer.valueOf(intValue));
            obj4.getClass();
            LEH3aiY lEH3aiY = (LEH3aiY) obj4;
            double whjgU = qouehm.whjgU(i, intValue);
            double ezDzCv6 = qouehm.ezDzCv6(i, intValue);
            double[] ezDzCv62 = lEH3aiY.ezDzCv6(efpUr[i10], efpUr[c3], efpUr[2]);
            double Graphics_d10 = ezDzCv62[2];
            if (Graphics_d10 <= 1.0E-9d) {
                sqrt = Double.POSITIVE_INFINITY;
            } else {
                double UI_d11 = ((ezDzCv62[i10] * d) / Graphics_d10) - whjgU;
                double d12 = ((ezDzCv62[c3] * d) / Graphics_d10) - ezDzCv6;
                sqrt = Math.sqrt((d12 * d12) + (UI_d11 * UI_d11));
            }
            if (sqrt > d2) {
                return null;
            }
        }
        return efpUr;
    }

    public final List yzolvGg(qoUEhM qouehm) {
        int i;
        Object obj;
        IP4dvpDs iP4dvpDs = qouehm.f6rOkeW;
        int[][] iArr = qouehm.l844Z;
        int length = iP4dvpDs.ezDzCv6.length;
        Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, length).iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            i = 30;
            if (!vga4y9fVar.QVd7WzeM) {
                obj = null;
                break;
            }
            obj = vga4y9fVar.next();
            if (iArr[((Number) obj).intValue()].length >= 30) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return iSrlW8ZYG.ADIKda;
        }
        int intValue = num.intValue();
        double d = iP4dvpDs.f6rOkeW;
        double d2 = iP4dvpDs.whjgU;
        double sqrt = Math.sqrt((d2 * d2) + (d * d));
        int i2 = this.f6rOkeW.pCMOplmOO;
        int max = Math.max(10, ((length + i2) - 1) / i2);
        ArrayList nxY6Wnl = oq9Xze3p.nxY6Wnl(num);
        loop1: while (true) {
            int i3 = intValue;
            intValue++;
            while (intValue < length) {
                ArrayList f6rOkeW = qouehm.f6rOkeW(i3, intValue);
                if (f6rOkeW.size() < i) {
                    int i4 = intValue - 1;
                    if (i4 > i3) {
                        nxY6Wnl.add(Integer.valueOf(i4));
                        i3 = i4;
                    }
                } else {
                    double d3 = sqrt;
                    double size = f6rOkeW.size() / Math.max(1, iArr[i3].length);
                    if (ul9uLJUM(qouehm, f6rOkeW, i3, intValue) > d3 * 0.035d || size < 0.65d || intValue - i3 >= max) {
                        nxY6Wnl.add(Integer.valueOf(intValue));
                        i3 = intValue;
                    }
                    intValue++;
                    sqrt = d3;
                    i = 30;
                }
            }
            nxY6Wnl.add(Integer.valueOf(intValue));
        }
        int i5 = length - 1;
        if (((Number) BVWVeKmIb.Kw4VCW3(nxY6Wnl)).intValue() != i5 && iArr[i5].length >= 12) {
            nxY6Wnl.add(Integer.valueOf(i5));
        }
        return BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(nxY6Wnl)));
    }
}
