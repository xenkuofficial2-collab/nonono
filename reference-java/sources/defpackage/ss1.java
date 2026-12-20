package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ss1 implements pTHZBN5D, satMbpofb, ZjqFA47PD, pb3dsSK, Ko0TMs, xN5HsWy5r, XoJ7yTU9t {
    public final /* synthetic */ int ADIKda;
    public static final ss1 AAWjF6fH = new ss1(0);
    public static final ss1 QVd7WzeM = new ss1(1);
    public static final ss1 ETXmI = new ss1(2);
    public static final ss1 yzolvGg = new ss1(3);
    public static final ss1 LyrUgTu = new ss1(4);
    public static final ss1 wZgCypW = new ss1(5);
    public static final ss1 K9OlLG = new ss1(6);
    public static final ss1 VqSO4Lt = new ss1(7);
    public static final ss1 qLct9R1Ik = new ss1(8);
    public static final ss1 rj2oTU = new ss1(9);

    public ss1() {
        this.ADIKda = 24;
        new ArrayList();
        new HashMap();
    }

    public static final void ADIKda(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = iArr2[i];
        iArr2[i] = i3 + 1;
        iArr[i3] = i2;
    }

    public static final void ETXmI(float[] fArr, DataModel_EyVXRY eyVXRY, int i, float f) {
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = (4 * i) + i2;
            Hgara hgara = (Hgara) eyVXRY.ADIKda;
            int i4 = hgara.f6rOkeW[i3] & 255;
            fArr[i4] = (hgara.whjgU[i3] * f) + fArr[i4];
        }
    }

    public static cABbVyey9 HFMOOd6dn(r6tv99dhV r6tv99dhv, Timeline_DK9QFO dk9qfo, HZG6iE9 hZG6iE9, int i) {
        return new cABbVyey9(hZG6iE9, r6tv99dhv, dk9qfo, false, (i & 16) == 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0377, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x037b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x037f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Hgara pCMOplmOO(oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, OeH2scV0n oeH2scV0n, dLG4I dlg4i, Map map, int i) {
        int i2;
        boolean Ads_z;
        dLG4I dlg4i2;
        int[] iArr;
        dLG4I dlg4i3;
        Map map2;
        ArrayList arrayList;
        int i3;
        List list;
        int i4;
        DataModel_EyVXRY eyVXRY;
        int i5;
        H2ruV h2ruV;
        int[] iArr2;
        float[] fArr;
        UI_pgcbZE pgcbze;
        int i6;
        ArrayList arrayList2;
        int i7;
        dLG4I qvlrds = (i & 16) != 0 ? new qvLrDS(16) : dlg4i;
        Map map3 = (i & 32) != 0 ? LQieKsISC.ADIKda : map;
        oc864ebag.getClass();
        ArrayList arrayList3 = oc864ebag.f6rOkeW;
        int[] iArr3 = oc864ebag.whjgU;
        oeH2scV0n.getClass();
        map3.getClass();
        List list2 = qojzkaVar.f6rOkeW;
        if (list2.isEmpty()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int size = arrayList3.size();
        x2H0KUDb1 ABtCvv = EffectDef_IbZHUkiv.ABtCvv(arrayList3);
        H2ruV h2ruV2 = ABtCvv.f6rOkeW;
        float f = h2ruV2.f6rOkeW;
        float ezDzCv6 = ABtCvv.ezDzCv6() * 1.0E-5f;
        float max = Math.max(ezDzCv6 * ezDzCv6, 1.0E-12f);
        UI_pgcbZE pgcbze2 = new UI_pgcbZE(oc864ebag, oeH2scV0n);
        MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(qojzkaVar, ABtCvv.ezDzCv6());
        ArrayList arrayList4 = (ArrayList) khwfzl.QVd7WzeM;
        float max2 = Math.max(ABtCvv.ezDzCv6() / 24.0f, 1.0E-5f);
        WorkMgr_kKz4q[] kkz4qArr = new WorkMgr_kKz4q[15625];
        DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
        int Ads_i8 = size * 4;
        eyVXRY2.ADIKda = new Hgara(new byte[Ads_i8], new float[Ads_i8]);
        int size2 = list2.size();
        float[] fArr2 = new float[size2];
        int[] iArr4 = new int[4];
        Collection values = map3.values();
        if ((values instanceof Collection) && values.isEmpty()) {
            Ads_z = false;
            i2 = 1;
        } else {
            Iterator it = values.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i2 = 1;
                    Ads_z = false;
                    break;
                }
                i2 = 1;
                Iterator it2 = it;
                if (!EffectDef_kpF3wsvz.efpUr((sWgXv) it.next(), new sWgXv())) {
                    Ads_z = true;
                    break;
                }
                it = it2;
            }
        }
        int size3 = list2.size();
        boolean z2 = Ads_z;
        double[] dArr = new double[size3];
        ArrayList arrayList5 = arrayList4;
        int UI_i9 = 0;
        while (true) {
            int[] iArr5 = pgcbze2.f6rOkeW;
            if (UI_i9 >= size) {
                dLG4I dlg4i4 = qvlrds;
                List list3 = list2;
                int i10 = size;
                DataModel_EyVXRY eyVXRY3 = eyVXRY2;
                int[] iArr6 = iArr4;
                int i11 = i10 + 1;
                int[] iArr7 = new int[i11];
                int i12 = -1;
                int efpUr = EffectDef_P7QN3tBz.efpUr(0, iArr3.length - 1, 3);
                if (efpUr >= 0) {
                    int i13 = 0;
                    while (true) {
                        if (i13 % 12288 == 0) {
                            oeH2scV0n.f6rOkeW();
                        }
                        int i14 = iArr5[iArr3[i13]];
                        int i15 = iArr5[iArr3[i13 + 1]];
                        int i16 = iArr5[iArr3[i13 + 2]];
                        int i17 = i14 + 1;
                        iArr7[i17] = iArr7[i17] + 2;
                        int i18 = i15 + 1;
                        iArr7[i18] = iArr7[i18] + 2;
                        int i19 = i16 + 1;
                        iArr7[i19] = iArr7[i19] + 2;
                        if (i13 == efpUr) {
                            break;
                        }
                        i13 += 3;
                    }
                }
                int i20 = i2;
                if (i20 <= i10) {
                    while (true) {
                        iArr7[i20] = iArr7[i20] + iArr7[i20 - 1];
                        if (i20 == i10) {
                            break;
                        }
                        i20++;
                    }
                }
                int[] iArr8 = new int[iArr7[i10]];
                int[] copyOf = Arrays.copyOf(iArr7, i11);
                int efpUr2 = EffectDef_P7QN3tBz.efpUr(0, iArr3.length - 1, 3);
                if (efpUr2 >= 0) {
                    int DataModel_i21 = 0;
                    while (true) {
                        if (DataModel_i21 % 12288 == 0) {
                            oeH2scV0n.f6rOkeW();
                        }
                        int i22 = iArr5[iArr3[DataModel_i21]];
                        int i23 = iArr5[iArr3[DataModel_i21 + 1]];
                        int i24 = iArr5[iArr3[DataModel_i21 + 2]];
                        ADIKda(i22, i23, iArr8, copyOf);
                        ADIKda(i22, i24, iArr8, copyOf);
                        ADIKda(i23, i22, iArr8, copyOf);
                        ADIKda(i23, i24, iArr8, copyOf);
                        ADIKda(i24, i22, iArr8, copyOf);
                        ADIKda(i24, i23, iArr8, copyOf);
                        if (DataModel_i21 == efpUr2) {
                            break;
                        }
                        DataModel_i21 += 3;
                    }
                }
                Hgara hgara = new Hgara(new byte[Ads_i8], new float[Ads_i8]);
                int size4 = list3.size();
                float[] fArr3 = new float[size4];
                int i25 = 0;
                while (i25 < 3) {
                    int i26 = 0;
                    while (i26 < i10) {
                        float f2 = 0.5f;
                        if (i26 % 2048 == 0) {
                            oeH2scV0n.f6rOkeW();
                            dlg4i2 = dlg4i4;
                            dlg4i2.invoke(Float.valueOf(((((i26 / i10) + i25) * 0.45f) / 3.0f) + 0.5f));
                        } else {
                            dlg4i2 = dlg4i4;
                        }
                        if (iArr5[i26] == i26) {
                            Arrays.fill(fArr3, 0, size4, TimelineKeyframeEngine.ezDzCv6);
                            int i27 = i26 + 1;
                            int i28 = iArr7[i27] - iArr7[i26];
                            ETXmI(fArr3, eyVXRY3, i26, i28 == 0 ? 1.0f : 0.5f);
                            int i29 = iArr7[i26];
                            int i30 = iArr7[i27];
                            while (i29 < i30) {
                                float f3 = f2;
                                ETXmI(fArr3, eyVXRY3, iArr8[i29], f3 / i28);
                                i29++;
                                f2 = f3;
                            }
                            iArr = iArr6;
                            Arrays.fill(iArr, 0, 4, i12);
                            for (int i31 = 0; i31 < size4; i31++) {
                                int i32 = iArr[3];
                                if (i32 < 0 || fArr3[i31] > fArr3[i32]) {
                                    int i33 = 3;
                                    while (i33 > 0) {
                                        int i34 = iArr[i33 - 1];
                                        if (i34 >= 0 && fArr3[i31] <= fArr3[i34]) {
                                            break;
                                        }
                                        iArr[i33] = i34;
                                        i33--;
                                    }
                                    iArr[i33] = i31;
                                }
                            }
                            float f4 = TimelineKeyframeEngine.ezDzCv6;
                            for (int i35 = 0; i35 < 4; i35++) {
                                int i36 = iArr[i35];
                                if (i36 >= 0) {
                                    f4 += fArr3[i36];
                                }
                            }
                            int i37 = 0;
                            for (int i38 = 4; i37 < i38; i38 = 4) {
                                int i39 = (i26 * 4) + i37;
                                hgara.f6rOkeW[i39] = (byte) Math.max(0, iArr[i37]);
                                float[] fArr4 = hgara.whjgU;
                                int i40 = iArr[i37];
                                fArr4[i39] = i40 < 0 ? TimelineKeyframeEngine.ezDzCv6 : fArr3[i40] / f4;
                                i37++;
                            }
                        } else {
                            iArr = iArr6;
                        }
                        i26++;
                        iArr6 = iArr;
                        dlg4i4 = dlg4i2;
                        i12 = -1;
                    }
                    Hgara hgara2 = (Hgara) eyVXRY3.ADIKda;
                    eyVXRY3.ADIKda = hgara;
                    i25++;
                    hgara = hgara2;
                    i12 = -1;
                }
                dLG4I dlg4i5 = dlg4i4;
                for (int i41 = 0; i41 < i10; i41++) {
                    if (i41 % 4096 == 0) {
                        oeH2scV0n.f6rOkeW();
                    }
                    int i42 = iArr5[i41];
                    if (i42 != i41) {
                        int i43 = i42 * 4;
                        byte[] bArr = ((Hgara) eyVXRY3.ADIKda).f6rOkeW;
                        int i44 = i41 * 4;
                        int i45 = i43 + 4;
                        vgE25n5N.UhKhm3qDn(i44, i43, i45, bArr, bArr);
                        float[] fArr5 = ((Hgara) eyVXRY3.ADIKda).whjgU;
                        vgE25n5N.A05T2PMh(fArr5, fArr5, i44, i43, i45);
                    }
                }
                dlg4i5.invoke(Float.valueOf(1.0f));
                return (Hgara) eyVXRY3.ADIKda;
            }
            if (UI_i9 % 2048 == 0) {
                oeH2scV0n.f6rOkeW();
                qvlrds.invoke(Float.valueOf(((UI_i9 * 0.35f) / size) + 0.15f));
            }
            if (iArr5[UI_i9] == UI_i9) {
                H2ruV h2ruV3 = ((bLo1z0) arrayList3.get(UI_i9)).f6rOkeW;
                arrayList = arrayList3;
                i3 = UI_i9;
                Arrays.fill(fArr2, 0, size2, Float.POSITIVE_INFINITY);
                Arrays.fill(iArr4, 0, 4, 0);
                if (z2) {
                    fArr = fArr2;
                    pgcbze = pgcbze2;
                    double max3 = Math.max(Math.pow(ABtCvv.ezDzCv6(), 2.0d), 1.0E-12d);
                    int size5 = list2.size();
                    int i46 = 0;
                    while (i46 < size5) {
                        double d = max3;
                        sWgXv swgxv = (sWgXv) map3.get(((nQ7HfUn) list2.get(i46)).f6rOkeW);
                        if (swgxv == null) {
                            swgxv = new sWgXv();
                        }
                        Map map4 = map3;
                        float f5 = swgxv.f6rOkeW;
                        dArr[i46] = Math.pow((Math.max(khwfzl.yzolvGg(i46, h2ruV3), max) / d) / (f5 * f5), (-2.0d) / swgxv.whjgU);
                        i46++;
                        max3 = d;
                        list2 = list2;
                        map3 = map4;
                    }
                    map2 = map3;
                    list = list2;
                    int i47 = 0;
                    for (int i48 = 0; i48 < size3; i48++) {
                        int min = Math.min(i47, 3);
                        if (i47 < 4 || dArr[i48] > dArr[iArr4[3]]) {
                            while (min > 0) {
                                double d2 = dArr[i48];
                                int i49 = iArr4[min - 1];
                                if (d2 <= dArr[i49]) {
                                    break;
                                }
                                iArr4[min] = i49;
                                min--;
                            }
                            iArr4[min] = i48;
                            i47 = Math.min(i47 + 1, 4);
                        }
                    }
                    Iterator it3 = EffectDef_p54LN8d.rinpGNjq6(0, i47).iterator();
                    double d3 = 0.0d;
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it3;
                        if (!vga4y9fVar.QVd7WzeM) {
                            break;
                        }
                        d3 += dArr[iArr4[vga4y9fVar.nextInt()]];
                    }
                    int i50 = 0;
                    while (i50 < i47) {
                        Hgara hgara3 = (Hgara) eyVXRY2.ADIKda;
                        byte[] bArr2 = hgara3.f6rOkeW;
                        int DataModel_i51 = (i3 * 4) + i50;
                        int UI_i52 = i50;
                        int i53 = iArr4[UI_i52];
                        bArr2[DataModel_i51] = (byte) i53;
                        double d4 = d3;
                        hgara3.whjgU[DataModel_i51] = (float) (dArr[i53] / d4);
                        i50 = UI_i52 + 1;
                        i47 = i47;
                        d3 = d4;
                    }
                    dlg4i3 = qvlrds;
                    i4 = size;
                    eyVXRY = eyVXRY2;
                    i5 = size2;
                    h2ruV = h2ruV2;
                    iArr2 = iArr4;
                } else {
                    map2 = map3;
                    list = list2;
                    fArr = fArr2;
                    pgcbze = pgcbze2;
                    h2ruV3.getClass();
                    float f6 = h2ruV3.f6rOkeW;
                    float UI_f7 = h2ruV2.ezDzCv6;
                    float f8 = h2ruV2.whjgU;
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor((f6 - f) / max2), 0, 24);
                    i4 = size;
                    int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor((h2ruV3.whjgU - f8) / max2), 0, 24);
                    DataModel_EyVXRY eyVXRY4 = eyVXRY2;
                    int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor((h2ruV3.ezDzCv6 - UI_f7) / max2), 0, 24);
                    int i54 = (((Nz1TwXGk3 * 25) + Nz1TwXGk2) * 25) + Nz1TwXGk;
                    WorkMgr_kKz4q kkz4q = kkz4qArr[i54];
                    if (kkz4q == null) {
                        float Ads_f9 = (Nz1TwXGk * max2) + f;
                        float f10 = (Nz1TwXGk2 * max2) + f8;
                        float f11 = (Nz1TwXGk3 * max2) + UI_f7;
                        if (Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(f10) > Float.MAX_VALUE || Math.abs(f11) > Float.MAX_VALUE) {
                            break;
                        }
                        if (Math.abs(max2) > Float.MAX_VALUE || Math.abs(max2) > Float.MAX_VALUE || Math.abs(max2) > Float.MAX_VALUE) {
                            break;
                        }
                        float f12 = Ads_f9 + max2;
                        float f13 = f10 + max2;
                        float f14 = f11 + max2;
                        if (Math.abs(f12) > Float.MAX_VALUE || Math.abs(f13) > Float.MAX_VALUE || Math.abs(f14) > Float.MAX_VALUE) {
                            break;
                        }
                        int size6 = arrayList5.size();
                        float[] fArr6 = new float[size6];
                        i5 = size2;
                        int i55 = 0;
                        while (i55 < size6) {
                            H2ruV h2ruV4 = h2ruV2;
                            ArrayList arrayList6 = arrayList5;
                            int i56 = i55;
                            float f15 = Float.POSITIVE_INFINITY;
                            for (GKECKGG gkeckgg : (List) arrayList6.get(i55)) {
                                ArrayList arrayList7 = arrayList6;
                                int i57 = size6;
                                H2ruV h2ruV5 = gkeckgg.f6rOkeW;
                                int i58 = size3;
                                H2ruV h2ruV6 = gkeckgg.whjgU;
                                dLG4I dlg4i6 = qvlrds;
                                float qLct9R1Ik2 = MediaCodec_khwFzL.qLct9R1Ik(gkeckgg, h2ruV5.f6rOkeW, h2ruV6.f6rOkeW, Ads_f9, f12);
                                float qLct9R1Ik3 = MediaCodec_khwFzL.qLct9R1Ik(gkeckgg, h2ruV5.whjgU, h2ruV6.whjgU, f10, f13);
                                float qLct9R1Ik4 = MediaCodec_khwFzL.qLct9R1Ik(gkeckgg, h2ruV5.ezDzCv6, h2ruV6.ezDzCv6, f11, f14);
                                f15 = Math.min(f15, (qLct9R1Ik4 * qLct9R1Ik4) + (qLct9R1Ik3 * qLct9R1Ik3) + (qLct9R1Ik2 * qLct9R1Ik2));
                                size6 = i57;
                                arrayList6 = arrayList7;
                                size3 = i58;
                                iArr4 = iArr4;
                                qvlrds = dlg4i6;
                            }
                            ArrayList arrayList8 = arrayList6;
                            fArr6[i56] = f15;
                            i55 = i56 + 1;
                            h2ruV2 = h2ruV4;
                            arrayList5 = arrayList8;
                        }
                        dlg4i3 = qvlrds;
                        h2ruV = h2ruV2;
                        iArr2 = iArr4;
                        i6 = size3;
                        arrayList2 = arrayList5;
                        kkz4q = new WorkMgr_kKz4q(BVWVeKmIb.pKfbhz1(vgE25n5N.ICM9sxe(fArr6), new g46pSFz(0, fArr6)), 2, fArr6);
                        kkz4qArr[i54] = kkz4q;
                    } else {
                        dlg4i3 = qvlrds;
                        i5 = size2;
                        h2ruV = h2ruV2;
                        iArr2 = iArr4;
                        i6 = size3;
                        arrayList2 = arrayList5;
                    }
                    Iterator it4 = ((List) kkz4q.AAWjF6fH).iterator();
                    int i59 = 0;
                    while (it4.hasNext()) {
                        int intValue = ((Number) it4.next()).intValue();
                        if (i59 == 4) {
                            i7 = 3;
                            if (((float[]) kkz4q.QVd7WzeM)[intValue] > fArr[iArr2[3]]) {
                                break;
                            }
                        } else {
                            i7 = 3;
                        }
                        float yzolvGg2 = khwfzl.yzolvGg(intValue, h2ruV3);
                        fArr[intValue] = yzolvGg2;
                        int min2 = Math.min(i59, i7);
                        if (i59 < 4 || yzolvGg2 < fArr[iArr2[i7]]) {
                            while (min2 > 0) {
                                int i60 = iArr2[min2 - 1];
                                if (yzolvGg2 >= fArr[i60]) {
                                    break;
                                }
                                iArr2[min2] = i60;
                                min2--;
                            }
                            iArr2[min2] = intValue;
                            i59 = Math.min(i59 + 1, 4);
                        }
                    }
                    double d5 = 0.0d;
                    for (int i61 = 0; i61 < i59; i61++) {
                        double max4 = Math.max(fArr[iArr2[i61]], max);
                        double d6 = 1.0d / (max4 * max4);
                        Hgara hgara4 = (Hgara) eyVXRY4.ADIKda;
                        int i62 = (i3 * 4) + i61;
                        hgara4.f6rOkeW[i62] = (byte) iArr2[i61];
                        hgara4.whjgU[i62] = (float) d6;
                        d5 += d6;
                    }
                    eyVXRY = eyVXRY4;
                    for (int i63 = 0; i63 < 4; i63++) {
                        ((Hgara) eyVXRY.ADIKda).whjgU[(i3 * 4) + i63] = (float) (r3[UI_r6] / d5);
                    }
                    UI_i9 = i3 + 1;
                    eyVXRY2 = eyVXRY;
                    arrayList3 = arrayList;
                    pgcbze2 = pgcbze;
                    fArr2 = fArr;
                    size = i4;
                    list2 = list;
                    map3 = map2;
                    size2 = i5;
                    h2ruV2 = h2ruV;
                    arrayList5 = arrayList2;
                    size3 = i6;
                    iArr4 = iArr2;
                    qvlrds = dlg4i3;
                }
            } else {
                dlg4i3 = qvlrds;
                map2 = map3;
                arrayList = arrayList3;
                i3 = UI_i9;
                list = list2;
                i4 = size;
                eyVXRY = eyVXRY2;
                i5 = size2;
                h2ruV = h2ruV2;
                iArr2 = iArr4;
                fArr = fArr2;
                pgcbze = pgcbze2;
            }
            i6 = size3;
            arrayList2 = arrayList5;
            UI_i9 = i3 + 1;
            eyVXRY2 = eyVXRY;
            arrayList3 = arrayList;
            pgcbze2 = pgcbze;
            fArr2 = fArr;
            size = i4;
            list2 = list;
            map3 = map2;
            size2 = i5;
            h2ruV2 = h2ruV;
            arrayList5 = arrayList2;
            size3 = i6;
            iArr4 = iArr2;
            qvlrds = dlg4i3;
        }
    }

    public static lfMxK yzolvGg(long j, long j2, Timeline_DK9QFO dk9qfo, PoseTrack_gUo9vfan guo9vfan, hykPaUvU hykpauvu, String str) {
        guo9vfan.getClass();
        str.getClass();
        long j3 = j;
        PoseTrack_gUo9vfan K9OlLG2 = Timeline_an1.K9OlLG(j2, j3, dk9qfo, EffectDef_kg2B870dM.wG8XtF(guo9vfan, str, j, hykpauvu, dk9qfo), hykpauvu, str);
        List list = Model3D_mH4x0fxI.f6rOkeW;
        List<byduVZTB> l844Z = Model3D_mH4x0fxI.l844Z(K9OlLG2);
        if (l844Z == null || !l844Z.isEmpty()) {
            for (byduVZTB byduvztb : l844Z) {
                if (!hykpauvu.UgSSdblux(str, byduvztb.f6rOkeW).isEmpty() || (dk9qfo != null && dk9qfo.f6rOkeW(str, byduvztb.f6rOkeW))) {
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(l844Z, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                    for (byduVZTB byduvztb2 : l844Z) {
                        String str2 = byduvztb2.f6rOkeW;
                        List list2 = Model3D_mH4x0fxI.f6rOkeW;
                        Timeline_DK9QFO dk9qfo2 = dk9qfo;
                        long j4 = j3;
                        linkedHashMap.put(str2, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(hykpauvu, str, byduvztb2, j4, dk9qfo2)));
                        j3 = j4;
                        dk9qfo = dk9qfo2;
                    }
                    List list3 = Model3D_mH4x0fxI.f6rOkeW;
                    return new lfMxK(Model3D_mH4x0fxI.ADIKda(K9OlLG2, linkedHashMap), true, 28);
                }
            }
        }
        List list4 = Model3D_mH4x0fxI.f6rOkeW;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        return new lfMxK(Model3D_mH4x0fxI.HFMOOd6dn(EffectDef_kg2B870dM.JDp16(K9OlLG2, lQieKsISC), lQieKsISC), false, 30);
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        return PoseTrack_RG1xsfDXV.wZgCypW(Boolean.TRUE);
    }

    @Override // defpackage.satMbpofb
    public void QVd7WzeM(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, int[] iArr2) {
        EffectDef_kpF3wsvz.rinpGNjq6(i, iArr, iArr2, false);
    }

    @Override // defpackage.pTHZBN5D
    public void UgSSdblux(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, bf7HG bf7hg, int[] iArr2) {
        if (bf7hg == bf7HG.ADIKda) {
            EffectDef_kpF3wsvz.rinpGNjq6(i, iArr, iArr2, false);
        } else {
            EffectDef_kpF3wsvz.rinpGNjq6(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.pTHZBN5D, defpackage.satMbpofb
    public float ezDzCv6() {
        return TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // defpackage.ZjqFA47PD
    public byte[] f6rOkeW(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return uw7CYgKW.f6rOkeW;
    }

    @Override // defpackage.XoJ7yTU9t
    public String l844Z() {
        return null;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 11:
                return "Arrangement#SpaceEvenly";
            case 15:
                return "Empty";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.pb3dsSK
    public long ul9uLJUM(long j, long j2) {
        float max = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        int i = DYAS1.f6rOkeW;
        return floatToRawIntBits;
    }

    @Override // defpackage.XoJ7yTU9t
    public void whjgU() {
    }

    public /* synthetic */ ss1(int i) {
        this.ADIKda = i;
    }
}
