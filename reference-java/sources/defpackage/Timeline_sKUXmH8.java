package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Timeline_sKUXmH8 {
    public static final List f6rOkeW = Timeline_xc1.LjzdkTaiR(new kwxop("default", (String) null, (String) null, (Map) null, (Map) null, (String) null, Token.VAR));
    public static final AT7YH2do whjgU = new AT7YH2do((String) null, TimelineKeyframeEngine.ezDzCv6, 0, (H2ruV) null, (moqyAYg) null, (List) null, (w3fDSVV) null, false, (LP8aN) null, 1023);
    public static final float ezDzCv6 = 0.016666668f;
    public static final gUgBW1mY ul9uLJUM = new gUgBW1mY(7);
    public static final LinkedHashMap l844Z = new LinkedHashMap();
    public static final LinkedHashMap UgSSdblux = new LinkedHashMap();
    public static final H2ruV HFMOOd6dn = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);

    public static int AAWjF6fH(PoseTrack_gUo9vfan guo9vfan, String str, long j, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo) {
        guo9vfan.getClass();
        str.getClass();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        List list = guo9vfan.nccOKIk2y;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Z0ijdx5D.f6rOkeW((Z0ijdx5D) it.next(), null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, false, TimelineKeyframeEngine.ezDzCv6, 1023));
        }
        int hashCode = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW, null, whjgU, null, null, null, null, null, null, null, null, null, arrayList, null, 100660991).hashCode();
        xfipftt.ADIKda = hashCode;
        xfipftt.ADIKda = Long.hashCode(j) + (hashCode * 31);
        List list2 = Model3D_mH4x0fxI.f6rOkeW;
        for (byduVZTB byduvztb : Model3D_mH4x0fxI.l844Z(guo9vfan)) {
            boolean Ads_z = byduvztb.ul9uLJUM;
            String str2 = byduvztb.f6rOkeW;
            if (!Ads_z && !T2AXuk0.w1oFEcp8(str2, "light:")) {
                String str3 = null;
                if (str2.startsWith("spring:")) {
                    String RB9Whqf = FrFCZD.RB9Whqf(FrFCZD.IlzY9q(str2, "spring:"), ':', "");
                    if (EffectDef_AzTh91e.QsFrG(RB9Whqf)) {
                        if (str2.equals("spring:" + RB9Whqf + ":weight")) {
                            str3 = RB9Whqf;
                        }
                    }
                }
                if (str3 == null) {
                    QVd7WzeM(xfipftt, hykpauvu, str, dk9qfo, str2);
                }
            }
        }
        QVd7WzeM(xfipftt, hykpauvu, str, dk9qfo, "time:remap");
        return xfipftt.ADIKda;
    }

    public static void ADIKda(double d, double d2, double d3, double d4, double d5, double d6, double d7, float[] fArr) {
        double f6rOkeW2 = lwH0w.f6rOkeW(d3, d6, d2 * d7, 2.0d);
        double f6rOkeW3 = lwH0w.f6rOkeW(d, d7, d3 * d5, 2.0d);
        double f6rOkeW4 = lwH0w.f6rOkeW(d2, d5, d * d6, 2.0d);
        fArr[0] = (float) x81uH1X.nccOKIk2y(d3, f6rOkeW3, d2 * f6rOkeW4, (d4 * f6rOkeW2) + d5);
        fArr[1] = (float) x81uH1X.nccOKIk2y(d, f6rOkeW4, d3 * f6rOkeW2, (d4 * f6rOkeW3) + d6);
        fArr[2] = (float) x81uH1X.nccOKIk2y(d2, f6rOkeW2, d * f6rOkeW3, (d4 * f6rOkeW4) + d7);
    }

    public static void ETXmI(l30 l30Var, int i, int i2, float f, float f2, float f3) {
        double d;
        double[] dArr = (double[]) l30Var.pCMOplmOO;
        float[] fArr = (float[]) l30Var.wZgCypW;
        double d2 = fArr[0];
        double d3 = fArr[1];
        double d4 = fArr[2];
        double d5 = f;
        double d6 = f2;
        double d7 = f3;
        double[] dArr2 = (double[]) l30Var.LyrUgTu;
        double sqrt = Math.sqrt((d4 * d4) + (d3 * d3) + (d2 * d2));
        double sqrt2 = Math.sqrt((d7 * d7) + (d6 * d6) + (d5 * d5));
        if (sqrt <= 1.0E-12d || sqrt2 <= 1.0E-12d) {
            dArr2[0] = 0.0d;
            dArr2[1] = 0.0d;
            dArr2[2] = 0.0d;
            dArr2[3] = 1.0d;
        } else {
            double d8 = d2 / sqrt;
            double Ads_d9 = d3 / sqrt;
            double Graphics_d10 = d4 / sqrt;
            double UI_d11 = d5 / sqrt2;
            double d12 = d6 / sqrt2;
            double d13 = d7 / sqrt2;
            double d14 = (Graphics_d10 * d13) + (Ads_d9 * d12) + (d8 * UI_d11) + 1.0d;
            if (d14 > 1.0E-6d) {
                double d15 = (Ads_d9 * d13) - (Graphics_d10 * d12);
                double d16 = (Graphics_d10 * UI_d11) - (d13 * d8);
                double d17 = (d8 * d12) - (Ads_d9 * UI_d11);
                double sqrt3 = Math.sqrt((d14 * d14) + (d17 * d17) + (d16 * d16) + (d15 * d15));
                dArr2[0] = d15 / sqrt3;
                dArr2[1] = d16 / sqrt3;
                dArr2[2] = d17 / sqrt3;
                dArr2[3] = d14 / sqrt3;
            } else {
                if (Math.abs(d8) < 0.9d) {
                    d8 = -Ads_d9;
                    d = 0.0d;
                } else {
                    d = -Graphics_d10;
                    Graphics_d10 = 0.0d;
                }
                double sqrt4 = Math.sqrt((d8 * d8) + (Graphics_d10 * Graphics_d10) + (d * d));
                dArr2[0] = d / sqrt4;
                dArr2[1] = Graphics_d10 / sqrt4;
                dArr2[2] = d8 / sqrt4;
                dArr2[3] = 0.0d;
            }
        }
        if (i2 >= 0) {
            UgSSdblux(i2 * 4, i * 4, dArr2, dArr, dArr);
            return;
        }
        for (int i3 = 0; i3 < 4; i3++) {
            dArr[(i * 4) + i3] = dArr2[i3];
        }
    }

    public static void HFMOOd6dn(ksW7aw ksw7aw, Q33UId q33UId) {
        gUgBW1mY gugbw1my = ul9uLJUM;
        gugbw1my.DeqBrqJkz();
        try {
            ArrayList arrayList = ksw7aw.l844Z;
            arrayList.add(q33UId);
            while (arrayList.size() > 3) {
                arrayList.remove(0);
            }
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public static final void QVd7WzeM(DataModel_xFIPftT xfipftt, hykPaUvU hykpauvu, String str, Timeline_DK9QFO dk9qfo, String str2) {
        int hashCode = str2.hashCode() + (xfipftt.ADIKda * 31);
        xfipftt.ADIKda = hashCode;
        int hashCode2 = hykpauvu.UgSSdblux(str, str2).hashCode() + (hashCode * 31);
        xfipftt.ADIKda = hashCode2;
        int i = hashCode2 * 31;
        boolean Ads_z = false;
        if (dk9qfo != null && dk9qfo.f6rOkeW(str, str2)) {
            Ads_z = true;
        }
        xfipftt.ADIKda = Boolean.hashCode(Ads_z) + i;
    }

    public static void UgSSdblux(int i, int i2, double[] dArr, double[] dArr2, double[] dArr3) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        double d5 = dArr2[i];
        double d6 = dArr2[i + 1];
        double d7 = dArr2[i + 2];
        double d8 = dArr2[i + 3];
        dArr3[i2] = ((d2 * d7) + ((d * d8) + (d4 * d5))) - (d3 * d6);
        dArr3[i2 + 1] = (d3 * d5) + (d2 * d8) + ((d4 * d6) - (d * d7));
        dArr3[i2 + 2] = (d3 * d8) + (((d * d6) + (d4 * d7)) - (d2 * d5));
        dArr3[i2 + 3] = (((d4 * d8) - (d * d5)) - (d2 * d6)) - (d3 * d7);
    }

    public static void ezDzCv6(l30 l30Var, int i, int i2) {
        float[] fArr = (float[]) l30Var.wZgCypW;
        int i3 = i * 3;
        float f = ((float[]) l30Var.l844Z)[i];
        float[] fArr2 = (float[]) l30Var.whjgU;
        float f2 = fArr2[i3];
        float[] fArr3 = (float[]) l30Var.f6rOkeW;
        float f3 = (f2 - fArr3[i3]) / f;
        int i4 = i3 + 1;
        float f4 = (fArr2[i4] - fArr3[i4]) / f;
        int i5 = i3 + 2;
        float f5 = (fArr2[i5] - fArr3[i5]) / f;
        if (i2 >= 0) {
            double[] dArr = (double[]) l30Var.pCMOplmOO;
            int i6 = i2 * 4;
            ADIKda(dArr[i6], dArr[i6 + 1], dArr[i6 + 2], dArr[i6 + 3], f3, f4, f5, fArr);
        } else {
            fArr[0] = f3;
            fArr[1] = f4;
            fArr[2] = f5;
        }
    }

    public static DataModel_yluye f6rOkeW(PoseTrack_gUo9vfan guo9vfan, String str, long j, long j2, int i, dLG4I dlg4i, VyuNBw vyuNBw, boolean Ads_z, boolean z2, int i2) {
        NujhqI nujhqI;
        LinkedHashMap linkedHashMap;
        int i3 = 0;
        boolean z3 = (i2 & 256) != 0 ? false : z2;
        long j3 = (i2 & 512) != 0 ? 6000000L : Long.MAX_VALUE;
        LinkedHashMap linkedHashMap2 = UgSSdblux;
        guo9vfan.getClass();
        str.getClass();
        List list = guo9vfan.nccOKIk2y;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj;
            if (z0ijdx5D.AAWjF6fH && !z0ijdx5D.ezDzCv6.isEmpty()) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty() && !arrayList.isEmpty()) {
            int size = arrayList.size();
            while (true) {
                if (i3 >= size) {
                    break;
                }
                Object obj2 = arrayList.get(i3);
                i3++;
                if (((Z0ijdx5D) obj2).QVd7WzeM > TimelineKeyframeEngine.ezDzCv6) {
                    if (j >= j2) {
                        NujhqI nujhqI2 = new NujhqI(str, i, j, j2, guo9vfan);
                        gUgBW1mY gugbw1my = ul9uLJUM;
                        gugbw1my.DeqBrqJkz();
                        try {
                            PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) linkedHashMap2.remove(nujhqI2);
                            if (guo9vfan2 != null) {
                                linkedHashMap2.put(nujhqI2, guo9vfan2);
                                return new DataModel_yluye(guo9vfan2, Boolean.TRUE);
                            }
                            if (z3 && !Ads_z) {
                                return new DataModel_yluye(guo9vfan, Boolean.FALSE);
                            }
                            DataModel_yluye yzolvGg = yzolvGg(guo9vfan, str, j, j2, i, dlg4i, vyuNBw, Ads_z, j3);
                            PoseTrack_gUo9vfan guo9vfan3 = guo9vfan;
                            if (yzolvGg == null) {
                                return new DataModel_yluye(guo9vfan3, Boolean.TRUE);
                            }
                            Map map = (Map) yzolvGg.ADIKda;
                            if (!((Boolean) yzolvGg.AAWjF6fH).booleanValue()) {
                                return new DataModel_yluye(guo9vfan3, Boolean.FALSE);
                            }
                            map.getClass();
                            if (map.isEmpty()) {
                                linkedHashMap = linkedHashMap2;
                                nujhqI = nujhqI2;
                            } else {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap(guo9vfan3.rGxYDgGQl);
                                for (Map.Entry entry : map.entrySet()) {
                                    String str2 = (String) entry.getKey();
                                    double[] dArr = (double[]) entry.getValue();
                                    H2ruV h2ruV = (H2ruV) linkedHashMap3.get(str2);
                                    if (h2ruV != null || linkedHashMap3.size() < 1024) {
                                        if (h2ruV == null) {
                                            h2ruV = HFMOOd6dn;
                                        }
                                        H2ruV nccOKIk2y = Graphics_k91.nccOKIk2y(Graphics_k91.BeCsUfuE(Graphics_k91.NypfFTf(h2ruV), dArr));
                                        if (Math.abs(nccOKIk2y.f6rOkeW) <= Float.MAX_VALUE && Math.abs(nccOKIk2y.whjgU) <= Float.MAX_VALUE && Math.abs(nccOKIk2y.ezDzCv6) <= Float.MAX_VALUE) {
                                            linkedHashMap3.put(str2, nccOKIk2y);
                                        }
                                    }
                                }
                                nujhqI = nujhqI2;
                                linkedHashMap = linkedHashMap2;
                                guo9vfan3 = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, linkedHashMap3, null, null, null, null, null, null, null, 133693439);
                            }
                            gugbw1my.DeqBrqJkz();
                            try {
                                linkedHashMap.put(nujhqI, guo9vfan3);
                                while (linkedHashMap.size() > 24) {
                                    Set keySet = linkedHashMap.keySet();
                                    keySet.getClass();
                                    linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                }
                                gugbw1my.A05T2PMh();
                                return new DataModel_yluye(guo9vfan3, Boolean.TRUE);
                            } finally {
                            }
                        } finally {
                        }
                    }
                }
            }
        }
        return new DataModel_yluye(guo9vfan, Boolean.TRUE);
    }

    public static void l844Z(sGIX2ZGR2 sgix2zgr2, l30 l30Var, int i, float[] fArr) {
        float[] fArr2 = (float[]) l30Var.wZgCypW;
        float[] fArr3 = (float[]) l30Var.f6rOkeW;
        float[] fArr4 = (float[]) l30Var.HFMOOd6dn;
        int i2 = sgix2zgr2.UgSSdblux[i];
        int i3 = i * 3;
        if (i2 < 0) {
            for (int i4 = 0; i4 < 3; i4++) {
                int i5 = i3 + i4;
                fArr4[i5] = fArr3[i5];
            }
            return;
        }
        if (!sgix2zgr2.pCMOplmOO[i] && ((boolean[]) l30Var.UgSSdblux)[i2]) {
            for (int i6 = 0; i6 < 3; i6++) {
                fArr4[i3 + i6] = fArr[(i2 * 3) + i6];
            }
            return;
        }
        double[] dArr = (double[]) l30Var.pCMOplmOO;
        int i7 = i2 * 4;
        int Ads_i8 = i2 * 3;
        ADIKda(dArr[i7], dArr[i7 + 1], dArr[i7 + 2], dArr[i7 + 3], fArr3[i3] - fArr3[Ads_i8], fArr3[i3 + 1] - fArr3[Ads_i8 + 1], fArr3[i3 + 2] - fArr3[Ads_i8 + 2], fArr2);
        for (int UI_i9 = 0; UI_i9 < 3; UI_i9++) {
            fArr4[i3 + UI_i9] = fArr4[Ads_i8 + UI_i9] + fArr2[UI_i9];
        }
    }

    public static void pCMOplmOO(l30 l30Var, int i, float f) {
        float[] fArr = (float[]) l30Var.K9OlLG;
        int i2 = 0;
        float f2 = fArr[0];
        float[] fArr2 = (float[]) l30Var.HFMOOd6dn;
        float f3 = f2 - fArr2[i];
        float f4 = fArr[1] - fArr2[i + 1];
        float f5 = fArr[2] - fArr2[i + 2];
        float f6 = f5 * f5;
        float sqrt = (float) Math.sqrt(f6 + (f4 * f4) + (f3 * f3));
        if (sqrt <= 1.0E-5f * f || Math.abs(sqrt) > Float.MAX_VALUE) {
            while (i2 < 3) {
                fArr[i2] = (((float[]) l30Var.wZgCypW)[i2] * f) + fArr2[i + i2];
                i2++;
            }
            return;
        }
        while (i2 < 3) {
            float UI_f7 = fArr2[i + i2];
            fArr[i2] = (((fArr[i2] - UI_f7) / sqrt) * f) + UI_f7;
            i2++;
        }
    }

    public static J3bWI ul9uLJUM(VyuNBw vyuNBw, PoseTrack_gUo9vfan guo9vfan, long j, long j2, List list, boolean Ads_z) {
        Object qTFpCLH;
        Float f;
        float rDKpR1;
        try {
            guo9vfan.getClass();
            R7ZJN QVd7WzeM = EffectDef_lr.QVd7WzeM(guo9vfan);
            if (QVd7WzeM != null) {
                HsZSY hsZSY = guo9vfan.qLct9R1Ik;
                Float f2 = hsZSY.l844Z;
                float f3 = QVd7WzeM.ezDzCv6;
                if (f2 != null) {
                    rDKpR1 = EffectDef_lr.rDKpR1(hsZSY, f2.floatValue() / 1000.0f, f3);
                } else {
                    long j3 = j2 - j;
                    rDKpR1 = EffectDef_lr.rDKpR1(hsZSY, ((Math.max(0L, j3) / 1000.0f) * hsZSY.whjgU) + hsZSY.ul9uLJUM, f3);
                }
                f = Float.valueOf(rDKpR1);
            } else {
                f = null;
            }
            qTFpCLH = vyuNBw.ADIKda(guo9vfan, f, list, Ads_z);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            qTFpCLH = rDFDM.f6rOkeW;
        }
        return (J3bWI) qTFpCLH;
    }

    public static void whjgU(double[] dArr, int i, int i2) {
        if (i2 >= 0) {
            for (int i3 = 0; i3 < 4; i3++) {
                dArr[(i * 4) + i3] = dArr[(i2 * 4) + i3];
            }
            return;
        }
        int i4 = i * 4;
        dArr[i4] = 0.0d;
        dArr[i4 + 1] = 0.0d;
        dArr[i4 + 2] = 0.0d;
        dArr[i4 + 3] = 1.0d;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x036a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DataModel_yluye yzolvGg(PoseTrack_gUo9vfan guo9vfan, String str, long j, long j2, int i, dLG4I dlg4i, VyuNBw vyuNBw, boolean Ads_z, long j3) {
        DataModel_yluye yluyeVar;
        long j4;
        int i2;
        Object next;
        long j5;
        float[] fArr;
        int i3;
        double[] dArr;
        double[] dArr2;
        char c;
        gA2SNIbCA ga2snibca;
        ArrayList arrayList;
        float f;
        float[] fArr2;
        float[] fArr3;
        l30 l30Var;
        int i4;
        l30 l30Var2;
        float[] fArr4;
        float[] fArr5;
        double[] dArr3;
        double d;
        ArrayList arrayList2;
        Object obj;
        J3bWI ul9uLJUM2;
        gA2SNIbCA ga2snibca2;
        int i5;
        float[] fArr6;
        int i6;
        Y5GUatxY y5GUatxY;
        double[] dArr4;
        float f2;
        gA2SNIbCA ga2snibca3;
        rDFDM rdfdm;
        int i7;
        ArrayList arrayList3;
        double[] dArr5;
        l30 l30Var3;
        float f3;
        gA2SNIbCA ga2snibca4;
        rDFDM rdfdm2;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        ArrayList arrayList4;
        double[] dArr6;
        float f4;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float sqrt;
        LinkedHashMap linkedHashMap = l844Z;
        guo9vfan.getClass();
        List list = guo9vfan.efpUr;
        str.getClass();
        vyuNBw.getClass();
        List list2 = guo9vfan.nccOKIk2y;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list2) {
            Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj2;
            if (z0ijdx5D.AAWjF6fH && !z0ijdx5D.ezDzCv6.isEmpty()) {
                arrayList5.add(obj2);
            }
        }
        boolean isEmpty = arrayList5.isEmpty();
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        if (isEmpty || j < j2) {
            return new DataModel_yluye(lQieKsISC, Boolean.TRUE);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList5.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj3 = arrayList5.get(i12);
            i12++;
            linkedHashSet.addAll(((Z0ijdx5D) obj3).ezDzCv6);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((WTz79Z) it.next()).whjgU);
        }
        List ChGta = BVWVeKmIb.ChGta(linkedHashSet);
        J3bWI ul9uLJUM3 = ul9uLJUM(vyuNBw, guo9vfan, j2, j, ChGta, Ads_z);
        boolean z2 = ul9uLJUM3 instanceof gA2SNIbCA;
        rDFDM rdfdm3 = rDFDM.f6rOkeW;
        Y5GUatxY y5GUatxY2 = Y5GUatxY.f6rOkeW;
        if (z2) {
            gA2SNIbCA ga2snibca5 = (gA2SNIbCA) ul9uLJUM3;
            gUgBW1mY gugbw1my = ul9uLJUM;
            gugbw1my.DeqBrqJkz();
            try {
                JGFRjM2a5 jGFRjM2a5 = new JGFRjM2a5(str, i);
                ksW7aw ksw7aw = (ksW7aw) linkedHashMap.remove(jGFRjM2a5);
                if (ksw7aw != null) {
                    linkedHashMap.put(jGFRjM2a5, ksw7aw);
                } else {
                    ksw7aw = new ksW7aw();
                    linkedHashMap.put(jGFRjM2a5, ksw7aw);
                    while (linkedHashMap.size() > 8) {
                        Set keySet = linkedHashMap.keySet();
                        keySet.getClass();
                        linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                    }
                }
                ArrayList arrayList6 = ksw7aw.l844Z;
                HashMap hashMap = ksw7aw.whjgU;
                gugbw1my.A05T2PMh();
                gugbw1my.DeqBrqJkz();
                try {
                    sGIX2ZGR2 sgix2zgr2 = ksw7aw.f6rOkeW;
                    gugbw1my.A05T2PMh();
                    yluyeVar = null;
                    long j6 = 0;
                    if (sgix2zgr2 == null) {
                        i2 = 0;
                        J3bWI ul9uLJUM4 = ul9uLJUM(vyuNBw, (PoseTrack_gUo9vfan) dlg4i.invoke(Long.valueOf(j2 + ((long) Math.rint(0.0d)))), j2, j2 + ((long) Math.rint(0.0d)), ChGta, Ads_z);
                        if (ul9uLJUM4 instanceof gA2SNIbCA) {
                            gA2SNIbCA ga2snibca6 = (gA2SNIbCA) ul9uLJUM4;
                            sGIX2ZGR2 sgix2zgr22 = new sGIX2ZGR2(arrayList5, list, ga2snibca6);
                            l30 l30Var4 = new l30(sgix2zgr22);
                            l30Var4.f6rOkeW(sgix2zgr22, ga2snibca6);
                            int i13 = sgix2zgr22.f6rOkeW;
                            int i14 = i13 * 3;
                            float[] fArr7 = new float[i14];
                            Q33UId q33UId = new Q33UId(0L, fArr7, new float[i14]);
                            int i15 = 0;
                            while (i15 < i13) {
                                long j7 = j6;
                                for (int i16 = 0; i16 < 3; i16++) {
                                    float f10 = ((boolean[]) l30Var4.UgSSdblux)[i15] ? ((float[]) l30Var4.whjgU)[(i15 * 3) + i16] : ((float[]) l30Var4.f6rOkeW)[(i15 * 3) + i16];
                                    int i17 = (i15 * 3) + i16;
                                    fArr7[i17] = f10;
                                    q33UId.ezDzCv6[i17] = f10;
                                }
                                i15++;
                                j6 = j7;
                            }
                            j4 = j6;
                            gugbw1my.DeqBrqJkz();
                            try {
                                sGIX2ZGR2 sgix2zgr23 = ksw7aw.f6rOkeW;
                                if (sgix2zgr23 == null) {
                                    ksw7aw.f6rOkeW = sgix2zgr22;
                                    hashMap.put(Long.valueOf(j4), q33UId);
                                    ksw7aw.ezDzCv6 = (fArr7.length * 2) + ksw7aw.ezDzCv6;
                                    sgix2zgr2 = sgix2zgr22;
                                } else {
                                    sgix2zgr2 = sgix2zgr23;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else {
                            if (ul9uLJUM4.equals(y5GUatxY2)) {
                                return new DataModel_yluye(lQieKsISC, Boolean.FALSE);
                            }
                            if (!ul9uLJUM4.equals(rdfdm3)) {
                                Analytics_hLre3N.ADIKda();
                                return null;
                            }
                        }
                    } else {
                        j4 = 0;
                        i2 = 0;
                    }
                    sGIX2ZGR2 sgix2zgr24 = sgix2zgr2;
                    int[] iArr = sgix2zgr24.l844Z;
                    int[] iArr2 = sgix2zgr24.UgSSdblux;
                    int i18 = sgix2zgr24.f6rOkeW;
                    l30 l30Var5 = new l30(sgix2zgr24);
                    double[] dArr7 = (double[]) l30Var5.ADIKda;
                    double[] dArr8 = (double[]) l30Var5.yzolvGg;
                    float[] fArr8 = (float[]) l30Var5.HFMOOd6dn;
                    double[] dArr9 = (double[]) l30Var5.pCMOplmOO;
                    boolean[] zArr = (boolean[]) l30Var5.UgSSdblux;
                    float[] fArr9 = (float[]) l30Var5.wZgCypW;
                    double[] dArr10 = dArr9;
                    double d2 = (j - j2) / 16.666666666666668d;
                    long floor = (long) Math.floor(d2);
                    long j8 = floor + 1;
                    double[] dArr11 = dArr8;
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((float) (d2 - floor), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    gugbw1my.DeqBrqJkz();
                    try {
                        ArrayList arrayList7 = new ArrayList();
                        float f11 = 1.0f;
                        int size2 = arrayList6.size();
                        int i19 = i2;
                        while (i19 < size2) {
                            int i20 = size2;
                            Object obj4 = arrayList6.get(i19);
                            int DataModel_i21 = i19 + 1;
                            LQieKsISC lQieKsISC2 = lQieKsISC;
                            double[] dArr12 = dArr7;
                            if (((Q33UId) obj4).f6rOkeW <= j8) {
                                arrayList7.add(obj4);
                            }
                            size2 = i20;
                            i19 = DataModel_i21;
                            lQieKsISC = lQieKsISC2;
                            dArr7 = dArr12;
                        }
                        LQieKsISC lQieKsISC3 = lQieKsISC;
                        double[] dArr13 = dArr7;
                        Iterator it2 = arrayList7.iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                long j9 = ((Q33UId) next).f6rOkeW;
                                while (true) {
                                    Object next2 = it2.next();
                                    Iterator it3 = it2;
                                    long j10 = j9;
                                    j9 = ((Q33UId) next2).f6rOkeW;
                                    if (j10 < j9) {
                                        next = next2;
                                    } else {
                                        j9 = j10;
                                    }
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    l30Var5 = l30Var5;
                                    i18 = i18;
                                    it2 = it3;
                                }
                            }
                        } else {
                            next = null;
                        }
                        Q33UId q33UId2 = (Q33UId) next;
                        long j11 = -1;
                        for (Object obj5 : hashMap.keySet()) {
                            obj5.getClass();
                            long longValue = ((Number) obj5).longValue();
                            if (j11 + 1 <= longValue && longValue <= j8) {
                                j11 = longValue;
                            }
                        }
                        if (q33UId2 != null) {
                            j5 = j11;
                            if (q33UId2.f6rOkeW >= j5) {
                                arrayList6.remove(q33UId2);
                                fArr = q33UId2.ezDzCv6;
                                float[] fArr10 = q33UId2.whjgU;
                                long nanoTime = !Ads_z ? j4 : System.nanoTime();
                                int i22 = i2;
                                int i23 = i22;
                                while (q33UId2.f6rOkeW < j8 && (Ads_z || (i22 < 600 && (i22 <= 0 || System.nanoTime() - nanoTime < j3)))) {
                                    long rint = j2 + ((long) Math.rint((q33UId2.f6rOkeW + 1) * 16.666666666666668d));
                                    c = 1;
                                    fArr2 = fArr;
                                    PoseTrack_gUo9vfan guo9vfan2 = (PoseTrack_gUo9vfan) dlg4i.invoke(Long.valueOf(rint));
                                    float f12 = j8bBm6Bc;
                                    double[] dArr14 = dArr10;
                                    double[] dArr15 = dArr11;
                                    ul9uLJUM2 = ul9uLJUM(vyuNBw, guo9vfan2, j2, rint, ChGta, Ads_z);
                                    if (!(ul9uLJUM2 instanceof gA2SNIbCA)) {
                                        ga2snibca2 = (gA2SNIbCA) ul9uLJUM2;
                                        i5 = i23;
                                    } else {
                                        if (!ul9uLJUM2.equals(y5GUatxY2)) {
                                            if (ul9uLJUM2.equals(rdfdm3)) {
                                                HFMOOd6dn(ksw7aw, q33UId2);
                                                return null;
                                            }
                                            Analytics_hLre3N.ADIKda();
                                            return null;
                                        }
                                        ga2snibca2 = null;
                                        i5 = 1;
                                    }
                                    if (ga2snibca2 != null) {
                                        f = f12;
                                        ga2snibca = ga2snibca5;
                                        fArr3 = fArr10;
                                        i3 = i18;
                                        l30Var = l30Var5;
                                        arrayList = arrayList5;
                                        dArr = dArr14;
                                        dArr2 = dArr15;
                                        i23 = i5;
                                        break;
                                    }
                                    l30Var5.f6rOkeW(sgix2zgr24, ga2snibca2);
                                    float[] fArr11 = (float[]) l30Var5.K9OlLG;
                                    int i24 = i22;
                                    int i25 = i2;
                                    while (i25 < i18) {
                                        l844Z(sgix2zgr24, l30Var5, i25, fArr10);
                                        float[] fArr12 = fArr10;
                                        int i26 = iArr2[i25];
                                        int i27 = i5;
                                        int i28 = i25 * 3;
                                        if (zArr[i25]) {
                                            int i29 = iArr[i25];
                                            fArr6 = fArr11;
                                            float f13 = ((float[]) l30Var5.l844Z)[i25];
                                            ezDzCv6(l30Var5, i25, i26);
                                            float f14 = f11 - sgix2zgr24.ETXmI[i29];
                                            i6 = i25;
                                            float f15 = sgix2zgr24.AAWjF6fH[i29] * f13;
                                            float f16 = ezDzCv6;
                                            float f17 = f15 * f16;
                                            y5GUatxY = y5GUatxY2;
                                            float f18 = fArr12[i28];
                                            dArr4 = dArr15;
                                            fArr6[i2] = (fArr9[i2] * f17) + v9PYFr2V.whjgU(f18, fArr2[i28], f14, f18);
                                            int i30 = i28 + 1;
                                            float f19 = fArr12[i30];
                                            fArr6[1] = v9PYFr2V.wG8XtF(f13, sgix2zgr24.QVd7WzeM[i29], f16, (fArr9[1] * f17) + v9PYFr2V.whjgU(f19, fArr2[i30], f14, f19));
                                            int i31 = i28 + 2;
                                            float f20 = fArr12[i31];
                                            fArr6[2] = (fArr9[2] * f17) + v9PYFr2V.whjgU(f20, fArr2[i31], f14, f20);
                                            pCMOplmOO(l30Var5, i28, f13);
                                            if (sgix2zgr24.LyrUgTu[i29]) {
                                                int i32 = sgix2zgr24.wZgCypW;
                                                int i33 = i2;
                                                while (i33 < i32) {
                                                    if (((boolean[]) l30Var5.ETXmI)[i33]) {
                                                        Ads_i8 = i31;
                                                        float f21 = sgix2zgr24.qLct9R1Ik[i33] + sgix2zgr24.yzolvGg[i29];
                                                        float[] fArr13 = (float[]) l30Var5.AAWjF6fH;
                                                        int i34 = i33 * 3;
                                                        float f22 = fArr13[i34];
                                                        int i35 = i34 + 1;
                                                        float f23 = fArr13[i35];
                                                        int i36 = i34 + 2;
                                                        float f24 = fArr13[i36];
                                                        UI_i9 = i32;
                                                        if (sgix2zgr24.rj2oTU[i33]) {
                                                            float[] fArr14 = (float[]) l30Var5.QVd7WzeM;
                                                            float f25 = fArr14[i34] - f22;
                                                            float f26 = fArr14[i35] - f23;
                                                            float f27 = fArr14[i36] - f24;
                                                            float f28 = (f27 * f27) + (f26 * f26) + (f25 * f25);
                                                            if (f28 > 1.0E-12f) {
                                                                i11 = i33;
                                                                dArr6 = dArr14;
                                                                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc((((fArr6[2] - f24) * f27) + v9PYFr2V.whjgU(fArr6[1], f23, f26, (fArr6[i2] - f22) * f25)) / f28, TimelineKeyframeEngine.ezDzCv6, f11);
                                                                f22 = (f25 * j8bBm6Bc2) + f22;
                                                                f4 = (f26 * j8bBm6Bc2) + f23;
                                                                f24 = (f27 * j8bBm6Bc2) + f24;
                                                                f5 = f22;
                                                                f6 = f24;
                                                                UI_f7 = fArr6[i2] - f5;
                                                                i10 = i18;
                                                                f8 = fArr6[1] - f4;
                                                                f3 = f12;
                                                                Ads_f9 = fArr6[2] - f6;
                                                                arrayList4 = arrayList5;
                                                                ga2snibca4 = ga2snibca5;
                                                                rdfdm2 = rdfdm3;
                                                                sqrt = (float) Math.sqrt((Ads_f9 * Ads_f9) + (f8 * f8) + (UI_f7 * UI_f7));
                                                                if (sqrt < f21 && sqrt >= 1.0E-12f) {
                                                                    fArr6[i2] = H6OWkXZ5h.ezDzCv6(UI_f7, sqrt, f21, f5);
                                                                    fArr6[1] = H6OWkXZ5h.ezDzCv6(f8, sqrt, f21, f4);
                                                                    fArr6[2] = H6OWkXZ5h.ezDzCv6(Ads_f9, sqrt, f21, f6);
                                                                    pCMOplmOO(l30Var5, i28, f13);
                                                                }
                                                            }
                                                        }
                                                        i11 = i33;
                                                        dArr6 = dArr14;
                                                        f4 = f23;
                                                        f5 = f22;
                                                        f6 = f24;
                                                        UI_f7 = fArr6[i2] - f5;
                                                        i10 = i18;
                                                        f8 = fArr6[1] - f4;
                                                        f3 = f12;
                                                        Ads_f9 = fArr6[2] - f6;
                                                        arrayList4 = arrayList5;
                                                        ga2snibca4 = ga2snibca5;
                                                        rdfdm2 = rdfdm3;
                                                        sqrt = (float) Math.sqrt((Ads_f9 * Ads_f9) + (f8 * f8) + (UI_f7 * UI_f7));
                                                        if (sqrt < f21) {
                                                            fArr6[i2] = H6OWkXZ5h.ezDzCv6(UI_f7, sqrt, f21, f5);
                                                            fArr6[1] = H6OWkXZ5h.ezDzCv6(f8, sqrt, f21, f4);
                                                            fArr6[2] = H6OWkXZ5h.ezDzCv6(Ads_f9, sqrt, f21, f6);
                                                            pCMOplmOO(l30Var5, i28, f13);
                                                        }
                                                    } else {
                                                        f3 = f12;
                                                        ga2snibca4 = ga2snibca5;
                                                        rdfdm2 = rdfdm3;
                                                        Ads_i8 = i31;
                                                        UI_i9 = i32;
                                                        i10 = i18;
                                                        i11 = i33;
                                                        arrayList4 = arrayList5;
                                                        dArr6 = dArr14;
                                                    }
                                                    i33 = i11 + 1;
                                                    i31 = Ads_i8;
                                                    f12 = f3;
                                                    arrayList5 = arrayList4;
                                                    ga2snibca5 = ga2snibca4;
                                                    i32 = UI_i9;
                                                    dArr14 = dArr6;
                                                    i18 = i10;
                                                    rdfdm3 = rdfdm2;
                                                    f11 = 1.0f;
                                                }
                                            }
                                            f2 = f12;
                                            ga2snibca3 = ga2snibca5;
                                            rdfdm = rdfdm3;
                                            int i37 = i31;
                                            i7 = i18;
                                            arrayList3 = arrayList5;
                                            dArr5 = dArr14;
                                            for (int i38 = i2; i38 < 3; i38++) {
                                                int i39 = i28 + i38;
                                                fArr2[i39] = fArr12[i39];
                                                fArr12[i39] = fArr6[i38];
                                            }
                                            float f29 = fArr6[i2] - fArr8[i28];
                                            float f30 = fArr6[1] - fArr8[i30];
                                            float f31 = fArr6[2] - fArr8[i37];
                                            l30 l30Var6 = l30Var5;
                                            ETXmI(l30Var6, i6, i26, f29, f30, f31);
                                            l30Var3 = l30Var6;
                                        } else {
                                            whjgU(dArr14, i25, i26);
                                            f2 = f12;
                                            ga2snibca3 = ga2snibca5;
                                            rdfdm = rdfdm3;
                                            y5GUatxY = y5GUatxY2;
                                            i7 = i18;
                                            i6 = i25;
                                            l30Var3 = l30Var5;
                                            arrayList3 = arrayList5;
                                            dArr5 = dArr14;
                                            dArr4 = dArr15;
                                            fArr6 = fArr11;
                                        }
                                        i25 = i6 + 1;
                                        l30Var5 = l30Var3;
                                        i5 = i27;
                                        fArr10 = fArr12;
                                        fArr11 = fArr6;
                                        y5GUatxY2 = y5GUatxY;
                                        f12 = f2;
                                        arrayList5 = arrayList3;
                                        ga2snibca5 = ga2snibca3;
                                        dArr15 = dArr4;
                                        dArr14 = dArr5;
                                        i18 = i7;
                                        rdfdm3 = rdfdm;
                                        f11 = 1.0f;
                                    }
                                    float f32 = f12;
                                    gA2SNIbCA ga2snibca7 = ga2snibca5;
                                    rDFDM rdfdm4 = rdfdm3;
                                    Y5GUatxY y5GUatxY3 = y5GUatxY2;
                                    float[] fArr15 = fArr10;
                                    int i40 = i18;
                                    l30 l30Var7 = l30Var5;
                                    ArrayList arrayList8 = arrayList5;
                                    double[] dArr16 = dArr14;
                                    double[] dArr17 = dArr15;
                                    int i41 = i5;
                                    q33UId2.f6rOkeW++;
                                    i22 = i24 + 1;
                                    gugbw1my.DeqBrqJkz();
                                    try {
                                        ksw7aw.f6rOkeW(q33UId2);
                                        gugbw1my.A05T2PMh();
                                        l30Var5 = l30Var7;
                                        i23 = i41;
                                        fArr10 = fArr15;
                                        fArr = fArr2;
                                        y5GUatxY2 = y5GUatxY3;
                                        j8bBm6Bc = f32;
                                        arrayList5 = arrayList8;
                                        ga2snibca5 = ga2snibca7;
                                        dArr11 = dArr17;
                                        dArr10 = dArr16;
                                        i18 = i40;
                                        rdfdm3 = rdfdm4;
                                        f11 = 1.0f;
                                    } finally {
                                    }
                                }
                                fArr2 = fArr;
                                ga2snibca = ga2snibca5;
                                i3 = i18;
                                l30Var = l30Var5;
                                arrayList = arrayList5;
                                f = j8bBm6Bc;
                                dArr = dArr10;
                                dArr2 = dArr11;
                                c = 1;
                                fArr3 = fArr10;
                                if (q33UId2.f6rOkeW >= j8 || i23 != 0) {
                                    HFMOOd6dn(ksw7aw, q33UId2);
                                    return new DataModel_yluye(lQieKsISC3, Boolean.FALSE);
                                }
                                l30Var.f6rOkeW(sgix2zgr24, ga2snibca);
                                int i42 = sgix2zgr24.whjgU;
                                float[] fArr16 = new float[i42];
                                int i43 = i2;
                                while (i43 < i42) {
                                    int size3 = arrayList.size();
                                    int i44 = i2;
                                    while (true) {
                                        if (i44 >= size3) {
                                            arrayList2 = arrayList;
                                            obj = null;
                                            break;
                                        }
                                        arrayList2 = arrayList;
                                        obj = arrayList2.get(i44);
                                        i44++;
                                        if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj).f6rOkeW, sgix2zgr24.ezDzCv6[i43])) {
                                            break;
                                        }
                                        arrayList = arrayList2;
                                    }
                                    Z0ijdx5D z0ijdx5D2 = (Z0ijdx5D) obj;
                                    fArr16[i43] = EffectDef_p54LN8d.j8bBm6Bc(z0ijdx5D2 != null ? z0ijdx5D2.QVd7WzeM : TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0f;
                                    i43++;
                                    arrayList = arrayList2;
                                }
                                int i45 = i3 * 3;
                                float[] fArr17 = new float[i45];
                                for (int i46 = i2; i46 < i45; i46++) {
                                    float f33 = fArr2[i46];
                                    fArr17[i46] = v9PYFr2V.whjgU(fArr3[i46], f33, f, f33);
                                }
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                int i47 = i2;
                                int i48 = i3;
                                while (i47 < i48) {
                                    l844Z(sgix2zgr24, l30Var, i47, fArr17);
                                    int i49 = iArr2[i47];
                                    if (zArr[i47]) {
                                        double[] dArr18 = dArr13;
                                        ezDzCv6(l30Var, i47, i49);
                                        int i50 = i47 * 3;
                                        float f34 = fArr17[i50] - fArr8[i50];
                                        int DataModel_i51 = i50 + 1;
                                        int UI_i52 = i50 + 2;
                                        l30 l30Var8 = l30Var;
                                        i4 = i47;
                                        ETXmI(l30Var8, i4, i49, f34, fArr17[DataModel_i51] - fArr8[DataModel_i51], fArr17[UI_i52] - fArr8[UI_i52]);
                                        l30Var2 = l30Var8;
                                        double[] dArr19 = (double[]) l30Var2.LyrUgTu;
                                        double d3 = fArr16[iArr[i4]];
                                        double d4 = dArr19[i2];
                                        fArr4 = fArr17;
                                        double d5 = dArr19[c];
                                        double d6 = dArr19[2];
                                        fArr5 = fArr16;
                                        double d7 = dArr19[3];
                                        if (d7 < 0.0d) {
                                            d4 = -d4;
                                            d5 = -d5;
                                            d6 = -d6;
                                            d7 = -d7;
                                        }
                                        if (d3 >= 1.0d) {
                                            dArr2[i2] = d4;
                                            dArr2[c] = d5;
                                            dArr2[2] = d6;
                                            dArr2[3] = d7;
                                        } else {
                                            double d8 = d5;
                                            double sqrt2 = Math.sqrt((d6 * d6) + (d5 * d5) + (d4 * d4));
                                            if (d3 <= 0.0d || sqrt2 < 1.0E-12d) {
                                                dArr2[i2] = 0.0d;
                                                dArr2[c] = 0.0d;
                                                dArr2[2] = 0.0d;
                                                dArr2[3] = 1.0d;
                                            } else {
                                                double atan2 = Math.atan2(sqrt2, d7) * d3;
                                                double sin = Math.sin(atan2) / sqrt2;
                                                dArr2[i2] = d4 * sin;
                                                dArr2[c] = d8 * sin;
                                                dArr2[2] = d6 * sin;
                                                dArr2[3] = Math.cos(atan2);
                                            }
                                        }
                                        if (i49 >= 0) {
                                            dArr3 = dArr2;
                                            UgSSdblux(i49 * 4, i4 * 4, dArr3, dArr18, dArr18);
                                        } else {
                                            dArr3 = dArr2;
                                            for (int i53 = i2; i53 < 4; i53++) {
                                                dArr18[(i4 * 4) + i53] = dArr3[i53];
                                            }
                                        }
                                        double Ads_d9 = dArr3[i2];
                                        double Graphics_d10 = dArr3[c];
                                        double UI_d11 = dArr3[2];
                                        double d12 = dArr3[3];
                                        if ((UI_d11 * UI_d11) + (Graphics_d10 * Graphics_d10) + (Ads_d9 * Ads_d9) > 1.0E-14d) {
                                            if (i49 >= 0) {
                                                int i54 = i49 * 4;
                                                d = d12;
                                                dArr13 = dArr18;
                                                ADIKda(-dArr18[i54], -dArr18[i54 + 1], -dArr13[i54 + 2], dArr13[i54 + 3], Ads_d9, Graphics_d10, UI_d11, fArr9);
                                            } else {
                                                d = d12;
                                                dArr13 = dArr18;
                                                fArr9[i2] = (float) Ads_d9;
                                                fArr9[c] = (float) Graphics_d10;
                                                fArr9[2] = (float) UI_d11;
                                            }
                                            int i55 = i4 * 9;
                                            double d13 = ((float[]) l30Var2.ul9uLJUM)[i4];
                                            float[] fArr18 = (float[]) l30Var2.ezDzCv6;
                                            float f35 = fArr18[i55];
                                            float f36 = fArr9[i2];
                                            float f37 = (fArr18[i55 + 1] * fArr9[c]) + (f35 * f36);
                                            float f38 = fArr18[i55 + 2];
                                            float f39 = fArr9[2];
                                            double d14 = ((fArr18[i55 + 5] * f39) + (fArr18[i55 + 4] * r13) + (fArr18[i55 + 3] * f36)) * d13;
                                            double[] dArr20 = new double[4];
                                            dArr20[i2] = ((f38 * f39) + f37) * d13;
                                            dArr20[c] = d14;
                                            dArr20[2] = ((fArr18[i55 + 8] * f39) + (fArr18[i55 + 7] * r13) + (fArr18[i55 + 6] * f36)) * d13;
                                            dArr20[3] = d;
                                            if (!Graphics_k91.rDKpR1(1.0E-4d, dArr20)) {
                                                String str2 = sgix2zgr24.ul9uLJUM[i4];
                                                double[] dArr21 = (double[]) linkedHashMap2.get(str2);
                                                if (dArr21 != null) {
                                                    dArr20 = Graphics_k91.BeCsUfuE(dArr21, dArr20);
                                                }
                                                linkedHashMap2.put(str2, dArr20);
                                            }
                                        } else {
                                            dArr13 = dArr18;
                                        }
                                    } else {
                                        whjgU(dArr, i47, i49);
                                        whjgU(dArr13, i47, i49);
                                        fArr4 = fArr17;
                                        fArr5 = fArr16;
                                        i4 = i47;
                                        dArr3 = dArr2;
                                        l30Var2 = l30Var;
                                    }
                                    l30 l30Var9 = l30Var2;
                                    i47 = i4 + 1;
                                    l30Var = l30Var9;
                                    fArr16 = fArr5;
                                    dArr2 = dArr3;
                                    fArr17 = fArr4;
                                }
                                HFMOOd6dn(ksw7aw, q33UId2);
                                return new DataModel_yluye(linkedHashMap2, Boolean.TRUE);
                            }
                        } else {
                            j5 = j11;
                        }
                        Q33UId q33UId3 = (Q33UId) P70L5.EdgpIq(Long.valueOf(j5), hashMap);
                        long j12 = q33UId3.f6rOkeW;
                        float[] fArr19 = q33UId3.whjgU;
                        float[] copyOf = Arrays.copyOf(fArr19, fArr19.length);
                        float[] fArr20 = q33UId3.ezDzCv6;
                        q33UId2 = new Q33UId(j12, copyOf, Arrays.copyOf(fArr20, fArr20.length));
                        fArr = q33UId2.ezDzCv6;
                        float[] fArr102 = q33UId2.whjgU;
                        long nanoTime2 = !Ads_z ? j4 : System.nanoTime();
                        int i222 = i2;
                        int i232 = i222;
                        while (q33UId2.f6rOkeW < j8) {
                            long rint2 = j2 + ((long) Math.rint((q33UId2.f6rOkeW + 1) * 16.666666666666668d));
                            c = 1;
                            fArr2 = fArr;
                            PoseTrack_gUo9vfan guo9vfan22 = (PoseTrack_gUo9vfan) dlg4i.invoke(Long.valueOf(rint2));
                            float f122 = j8bBm6Bc;
                            double[] dArr142 = dArr10;
                            double[] dArr152 = dArr11;
                            ul9uLJUM2 = ul9uLJUM(vyuNBw, guo9vfan22, j2, rint2, ChGta, Ads_z);
                            if (!(ul9uLJUM2 instanceof gA2SNIbCA)) {
                            }
                            if (ga2snibca2 != null) {
                            }
                        }
                        fArr2 = fArr;
                        ga2snibca = ga2snibca5;
                        i3 = i18;
                        l30Var = l30Var5;
                        arrayList = arrayList5;
                        f = j8bBm6Bc;
                        dArr = dArr10;
                        dArr2 = dArr11;
                        c = 1;
                        fArr3 = fArr102;
                        if (q33UId2.f6rOkeW >= j8) {
                        }
                        HFMOOd6dn(ksw7aw, q33UId2);
                        return new DataModel_yluye(lQieKsISC3, Boolean.FALSE);
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        yluyeVar = null;
        if (ul9uLJUM3.equals(y5GUatxY2)) {
            return new DataModel_yluye(lQieKsISC, Boolean.FALSE);
        }
        if (!ul9uLJUM3.equals(rdfdm3)) {
            Analytics_hLre3N.ADIKda();
            return null;
        }
        return yluyeVar;
    }
}
