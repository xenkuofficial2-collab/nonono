package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class KQK6ir extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ de0C1i A05T2PMh;
    public efpfma AAWjF6fH;
    public final /* synthetic */ de0C1i ABtCvv;
    public Graphics_bERKTYS2P ADIKda;
    public final /* synthetic */ jAL4kp1Rj BeCsUfuE;
    public final /* synthetic */ jAL4kp1Rj CaRhJh1;
    public final /* synthetic */ jAL4kp1Rj DeqBrqJkz;
    public xMFYJ ETXmI;
    public final /* synthetic */ DataModel_ku1nCC8J EdgpIq;
    public final /* synthetic */ jAL4kp1Rj HyZdy;
    public final /* synthetic */ jAL4kp1Rj IexGxNR;
    public final /* synthetic */ HZG6iE9 JDp16;
    public final /* synthetic */ LeA3oG Je7HgT;
    public final /* synthetic */ Context K9OlLG;
    public final /* synthetic */ U1246QOy6 LjzdkTaiR;
    public float LyrUgTu;
    public final /* synthetic */ bcOBOeMNL M2b6zB;
    public final /* synthetic */ jAL4kp1Rj NypfFTf;
    public final /* synthetic */ NVU1I76T Nz1TwXGk;
    public final /* synthetic */ xIoW1C O6GpiiET;
    public wrznDVW QVd7WzeM;
    public final /* synthetic */ jAL4kp1Rj QsFrG;
    public final /* synthetic */ bcOBOeMNL UhKhm3qDn;
    public final /* synthetic */ N1fObMQ VIhQS3;
    public final /* synthetic */ FLGIkr VqSO4Lt;
    public final /* synthetic */ clnTCv2M YjE2wtb2;
    public final /* synthetic */ String efpUr;
    public final /* synthetic */ jAL4kp1Rj j8bBm6Bc;
    public final /* synthetic */ jAL4kp1Rj jFnKp;
    public final /* synthetic */ boolean kYyJL6z;
    public final /* synthetic */ t5tKsKVF0 lfEweIeJ;
    public final /* synthetic */ jAL4kp1Rj nRQYckxJL;
    public final /* synthetic */ long nccOKIk2y;
    public final /* synthetic */ jAL4kp1Rj nxY6Wnl;
    public final /* synthetic */ jAL4kp1Rj oi1me3gJ;
    public final /* synthetic */ long qLct9R1Ik;
    public final /* synthetic */ BiWD0 rDKpR1;
    public final /* synthetic */ DataModel_ku1nCC8J rGxYDgGQl;
    public final /* synthetic */ jAL4kp1Rj rinpGNjq6;
    public final /* synthetic */ long rj2oTU;
    public final /* synthetic */ DataModel_ku1nCC8J tGbU5au;
    public final /* synthetic */ Set u7AVZt5;
    public final /* synthetic */ jAL4kp1Rj udFZ2CUi;
    public final /* synthetic */ m9fuUr v1apS;
    public final /* synthetic */ jAL4kp1Rj vm8bbaTX;
    public final /* synthetic */ jAL4kp1Rj vnhhF08tq;
    public final /* synthetic */ jAL4kp1Rj w1oFEcp8;
    public final /* synthetic */ umLoksz wDcZsq;
    public final /* synthetic */ crDOFXJO wG8XtF;
    public int wZgCypW;
    public Graphics_LOUczobE yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public KQK6ir(Context context, FLGIkr fLGIkr, long j, long j2, DataModel_ku1nCC8J ku1ncc8j, xIoW1C xiow1c, m9fuUr m9fuur, U1246QOy6 u1246QOy6, boolean Ads_z, Set set, long j3, String str, crDOFXJO crdofxjo, clnTCv2M clntcv2m, umLoksz umloksz, HZG6iE9 hZG6iE9, BiWD0 biWD0, t5tKsKVF0 t5tkskvf0, jAL4kp1Rj jal4kp1rj, NVU1I76T nvu1i76t, jAL4kp1Rj jal4kp1rj2, jAL4kp1Rj jal4kp1rj3, jAL4kp1Rj jal4kp1rj4, jAL4kp1Rj jal4kp1rj5, jAL4kp1Rj jal4kp1rj6, jAL4kp1Rj jal4kp1rj7, jAL4kp1Rj jal4kp1rj8, jAL4kp1Rj jal4kp1rj9, jAL4kp1Rj jal4kp1rj10, jAL4kp1Rj jal4kp1rj11, bcOBOeMNL bcoboemnl, DataModel_ku1nCC8J ku1ncc8j2, de0C1i de0c1i, de0C1i de0c1i2, N1fObMQ n1fObMQ, LeA3oG leA3oG, jAL4kp1Rj jal4kp1rj12, jAL4kp1Rj jal4kp1rj13, jAL4kp1Rj jal4kp1rj14, jAL4kp1Rj jal4kp1rj15, jAL4kp1Rj jal4kp1rj16, jAL4kp1Rj jal4kp1rj17, DataModel_ku1nCC8J ku1ncc8j3, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.K9OlLG = context;
        this.VqSO4Lt = fLGIkr;
        this.qLct9R1Ik = j;
        this.rj2oTU = j2;
        this.rGxYDgGQl = ku1ncc8j;
        this.O6GpiiET = xiow1c;
        this.v1apS = m9fuur;
        this.LjzdkTaiR = u1246QOy6;
        this.kYyJL6z = Ads_z;
        this.u7AVZt5 = set;
        this.nccOKIk2y = j3;
        this.efpUr = str;
        this.wG8XtF = crdofxjo;
        this.YjE2wtb2 = clntcv2m;
        this.wDcZsq = umloksz;
        this.JDp16 = hZG6iE9;
        this.rDKpR1 = biWD0;
        this.lfEweIeJ = t5tkskvf0;
        this.j8bBm6Bc = jal4kp1rj;
        this.Nz1TwXGk = nvu1i76t;
        this.IexGxNR = jal4kp1rj2;
        this.BeCsUfuE = jal4kp1rj3;
        this.jFnKp = jal4kp1rj4;
        this.HyZdy = jal4kp1rj5;
        this.DeqBrqJkz = jal4kp1rj6;
        this.nxY6Wnl = jal4kp1rj7;
        this.vnhhF08tq = jal4kp1rj8;
        this.udFZ2CUi = jal4kp1rj9;
        this.NypfFTf = jal4kp1rj10;
        this.w1oFEcp8 = jal4kp1rj11;
        this.UhKhm3qDn = bcoboemnl;
        this.EdgpIq = ku1ncc8j2;
        this.ABtCvv = de0c1i;
        this.A05T2PMh = de0c1i2;
        this.VIhQS3 = n1fObMQ;
        this.Je7HgT = leA3oG;
        this.nRQYckxJL = jal4kp1rj12;
        this.vm8bbaTX = jal4kp1rj13;
        this.QsFrG = jal4kp1rj14;
        this.CaRhJh1 = jal4kp1rj15;
        this.rinpGNjq6 = jal4kp1rj16;
        this.oi1me3gJ = jal4kp1rj17;
        this.tGbU5au = ku1ncc8j3;
        this.M2b6zB = bcoboemnl2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x052c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BCsz433tW QVd7WzeM(float f, xIoW1C xiow1c, wrznDVW wrzndvw, long j, dLG4I dlg4i, Vn9Rmp9Cb vn9Rmp9Cb, xMFYJ xmfyj, elzyV elzyv, boolean Ads_z) {
        LEH3aiY[] lEH3aiYArr;
        Object next;
        BCsz433tW bCsz433tW;
        LEH3aiY lEH3aiY;
        double[] dArr;
        long j2;
        double[] dArr2;
        double d;
        double[][] dArr3;
        int i;
        ArrayList arrayList;
        LEH3aiY[] lEH3aiYArr2;
        long[] jArr;
        ArrayList arrayList2;
        LEH3aiY lEH3aiY2;
        int i2;
        elzyV elzyv2;
        double[] dArr4;
        double[] dArr5;
        int i3;
        int i4;
        elzyV elzyv3;
        double[] dArr6;
        LEH3aiY[] lEH3aiYArr3;
        double[] dArr7;
        int i5;
        dLG4I dlg4i2 = dlg4i;
        int i6 = xiow1c.ezDzCv6;
        long j3 = wrzndvw.pCMOplmOO;
        long ezDzCv6 = wrzndvw.ezDzCv6(j);
        vn9Rmp9Cb.getClass();
        ArrayList arrayList3 = vn9Rmp9Cb.ul9uLJUM;
        long[] jArr2 = vn9Rmp9Cb.f6rOkeW;
        xmfyj.getClass();
        double d2 = xmfyj.ul9uLJUM;
        boolean z2 = xmfyj.ezDzCv6;
        double d3 = xmfyj.whjgU;
        dlg4i2.getClass();
        long[] jArr3 = jArr2;
        LEH3aiY[] lEH3aiYArr4 = vn9Rmp9Cb.whjgU;
        double d4 = d2;
        int length = lEH3aiYArr4.length;
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, length);
        ArrayList arrayList4 = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            lEH3aiYArr = lEH3aiYArr4;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            Object next2 = vga4y9fVar.next();
            if (lEH3aiYArr[((Number) next2).intValue()] != null) {
                arrayList4.add(next2);
            }
            lEH3aiYArr4 = lEH3aiYArr;
        }
        if (arrayList4.isEmpty()) {
            bCsz433tW = null;
        } else {
            double tan = (f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
            double[] dArr8 = {-1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d};
            int i7 = 1;
            double d5 = 0.0d;
            int Ads_i8 = 3;
            double d6 = 1.0d;
            double[] dArr9 = {Math.cos(d3), -Math.sin(d3), 0.0d, Math.sin(d3), Math.cos(d3), 0.0d, 0.0d, 0.0d, 1.0d};
            LEH3aiY[] lEH3aiYArr5 = new LEH3aiY[length];
            int size = arrayList4.size();
            int UI_i9 = 0;
            while (UI_i9 < size) {
                Object obj = arrayList4.get(UI_i9);
                UI_i9++;
                int intValue = ((Number) obj).intValue();
                double d7 = d5;
                LEH3aiY lEH3aiY3 = lEH3aiYArr[intValue];
                lEH3aiY3.getClass();
                double[] dArr10 = lEH3aiY3.f6rOkeW;
                double[] dArr11 = lEH3aiY3.whjgU;
                if (z2) {
                    dArr10 = EffectDef_kpF3wsvz.ABtCvv(EffectDef_kpF3wsvz.ABtCvv(dArr8, dArr10), dArr8);
                    i5 = i7;
                    double[] dArr12 = new double[Ads_i8];
                    dArr12[0] = -dArr11[0];
                    dArr12[i5] = dArr11[i5];
                    dArr12[2] = dArr11[2];
                    dArr11 = dArr12;
                } else {
                    i5 = i7;
                }
                double[] dArr13 = dArr9;
                lEH3aiYArr5[intValue] = new LEH3aiY(EffectDef_kpF3wsvz.ABtCvv(dArr9, dArr10), EffectDef_kpF3wsvz.VIhQS3(dArr13, dArr11[0], dArr11[i5], dArr11[2]));
                dArr9 = dArr13;
                d5 = d7;
                i7 = i5;
                Ads_i8 = 3;
            }
            int i10 = i7;
            double d8 = d5;
            ArrayList arrayList5 = arrayList3;
            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
            int size2 = arrayList5.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList5.get(i11);
                i11++;
                VLVvieiBG vLVvieiBG = (VLVvieiBG) obj2;
                if (z2) {
                    dArr7 = new double[3];
                    lEH3aiYArr3 = lEH3aiYArr5;
                    dArr7[0] = -vLVvieiBG.f6rOkeW;
                    dArr7[i10] = vLVvieiBG.whjgU;
                    dArr7[2] = vLVvieiBG.ezDzCv6;
                } else {
                    lEH3aiYArr3 = lEH3aiYArr5;
                    dArr7 = new double[3];
                    dArr7[0] = vLVvieiBG.f6rOkeW;
                    dArr7[i10] = vLVvieiBG.whjgU;
                    dArr7[2] = vLVvieiBG.ezDzCv6;
                }
                arrayList6.add(dArr7);
                lEH3aiYArr5 = lEH3aiYArr3;
            }
            LEH3aiY[] lEH3aiYArr6 = lEH3aiYArr5;
            double Ads_d9 = vn9Rmp9Cb.ezDzCv6 * xmfyj.f6rOkeW;
            long longValue = ((Number) dlg4i2.invoke(Long.valueOf(j3))).longValue() * 1000;
            Iterator it2 = arrayList4.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long abs = Math.abs(jArr3[((Number) next).intValue()] - longValue);
                    while (true) {
                        Object next3 = it2.next();
                        long abs2 = Math.abs(jArr3[((Number) next3).intValue()] - longValue);
                        if (abs > abs2) {
                            next = next3;
                            abs = abs2;
                        }
                        if (!it2.hasNext()) {
                            break;
                        }
                        dlg4i2 = dlg4i;
                        i6 = i6;
                        longValue = longValue;
                        arrayList4 = arrayList4;
                        arrayList6 = arrayList6;
                        jArr3 = jArr3;
                        d4 = d4;
                        lEH3aiYArr6 = lEH3aiYArr6;
                    }
                }
            } else {
                next = null;
            }
            next.getClass();
            int intValue2 = ((Number) next).intValue();
            LEH3aiY lEH3aiY4 = lEH3aiYArr6[intValue2];
            lEH3aiY4.getClass();
            ArrayList arrayList7 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            int i12 = 0;
            while (it3.hasNext()) {
                int i13 = i12 + 1;
                VLVvieiBG vLVvieiBG2 = (VLVvieiBG) it3.next();
                if (intValue2 >= vLVvieiBG2.ul9uLJUM && intValue2 <= vLVvieiBG2.l844Z) {
                    double Graphics_d10 = lEH3aiY4.ezDzCv6(((double[]) arrayList6.get(i12))[0], ((double[]) arrayList6.get(i12))[i10], ((double[]) arrayList6.get(i12))[2])[2];
                    if (Graphics_d10 > d8) {
                        arrayList7.add(Double.valueOf(Graphics_d10));
                    }
                }
                i12 = i13;
            }
            if (arrayList7.isEmpty()) {
                int size3 = arrayList6.size();
                int i14 = 0;
                while (i14 < size3) {
                    Object obj3 = arrayList6.get(i14);
                    i14++;
                    double[] dArr14 = (double[]) obj3;
                    double UI_d11 = lEH3aiY4.ezDzCv6(dArr14[0], dArr14[i10], dArr14[2])[2];
                    if (UI_d11 > d8) {
                        arrayList7.add(Double.valueOf(UI_d11));
                    }
                }
            }
            ZX2rm3VDs.QsFrG(arrayList7);
            if (!arrayList7.isEmpty()) {
                Object obj4 = arrayList7.get(arrayList7.size() / 2);
                obj4.getClass();
                d6 = ((Number) obj4).doubleValue();
            }
            double d12 = tan / d6;
            double[][] dArr15 = new double[length][];
            int size4 = arrayList4.size();
            int i15 = 0;
            double[] dArr16 = null;
            while (i15 < size4) {
                int i16 = i15 + 1;
                int intValue3 = ((Number) arrayList4.get(i15)).intValue();
                LEH3aiY lEH3aiY5 = lEH3aiYArr6[intValue3];
                lEH3aiY5.getClass();
                double[] dArr17 = lEH3aiY5.f6rOkeW;
                if (Ads_z) {
                    d = d4;
                    dArr3 = dArr15;
                    i = size4;
                    arrayList = arrayList5;
                    int i17 = intValue2;
                    lEH3aiYArr2 = lEH3aiYArr6;
                    jArr = jArr3;
                    double[] dArr18 = dArr16;
                    arrayList2 = arrayList4;
                    lEH3aiY2 = lEH3aiY4;
                    i2 = i6;
                    double[] ABtCvv = EffectDef_kpF3wsvz.ABtCvv(dArr17, EffectDef_kpF3wsvz.tbvUv(lEH3aiY2.f6rOkeW));
                    double[] dArr19 = lEH3aiY2.whjgU;
                    double[] VIhQS3 = EffectDef_kpF3wsvz.VIhQS3(ABtCvv, dArr19[0], dArr19[i10], dArr19[2]);
                    double[] dArr20 = new double[3];
                    int i18 = 0;
                    for (int i19 = 3; i18 < i19; i19 = 3) {
                        dArr20[i18] = (lEH3aiY5.whjgU[i18] - VIhQS3[i18]) * d12;
                        i18++;
                    }
                    double d13 = (ABtCvv[2] * tan) + dArr20[0];
                    dArr20[0] = d13;
                    double d14 = (ABtCvv[5] * tan) + dArr20[i10];
                    dArr20[i10] = d14;
                    double d15 = (ABtCvv[8] * tan) + dArr20[2];
                    dArr20[2] = d15;
                    double[] A05T2PMh = EffectDef_kpF3wsvz.A05T2PMh(ABtCvv, d13, d14, d15);
                    if (elzyv != null) {
                        dArr4 = elzyv.f6rOkeW(-A05T2PMh[0], -A05T2PMh[i10], -A05T2PMh[2]);
                        elzyv2 = elzyv;
                    } else {
                        elzyv2 = elzyv;
                        dArr4 = new double[3];
                        dArr4[0] = -A05T2PMh[0];
                        dArr4[i10] = -A05T2PMh[i10];
                        dArr4[2] = -A05T2PMh[2];
                    }
                    double d16 = dArr4[0];
                    double d17 = dArr4[i10];
                    double d18 = dArr4[2];
                    double[] tbvUv = EffectDef_kpF3wsvz.tbvUv(ABtCvv);
                    if (elzyv2 != null) {
                        tbvUv = elzyv2.whjgU(tbvUv);
                    }
                    double[] efpUr = EffectDef_r20.efpUr(tbvUv, dArr18);
                    double d19 = d18 + tan;
                    double d20 = -efpUr[2];
                    double d21 = -efpUr[i10];
                    double UI_d22 = efpUr[0];
                    double[] dArr21 = new double[6];
                    dArr21[0] = d16;
                    dArr21[i10] = d17;
                    dArr21[2] = d19;
                    dArr21[3] = d20;
                    dArr21[4] = d21;
                    dArr21[5] = UI_d22;
                    dArr3[intValue3] = dArr21;
                    intValue2 = i17;
                    dArr16 = efpUr;
                } else {
                    double[] f6rOkeW = lEH3aiY5.f6rOkeW();
                    if (elzyv != null) {
                        double d23 = d4;
                        dArr5 = dArr17;
                        d = d23;
                        arrayList = arrayList5;
                        i3 = intValue2;
                        lEH3aiYArr2 = lEH3aiYArr6;
                        i4 = 6;
                        jArr = jArr3;
                        dArr6 = dArr16;
                        arrayList2 = arrayList4;
                        lEH3aiY2 = lEH3aiY4;
                        double[][] dArr22 = dArr15;
                        elzyv3 = elzyv;
                        dArr3 = dArr22;
                        i = size4;
                        f6rOkeW = elzyv3.f6rOkeW(f6rOkeW[0], f6rOkeW[i10], f6rOkeW[2]);
                    } else {
                        d = d4;
                        dArr3 = dArr15;
                        i = size4;
                        dArr5 = dArr17;
                        arrayList = arrayList5;
                        i3 = intValue2;
                        lEH3aiYArr2 = lEH3aiYArr6;
                        i4 = 6;
                        jArr = jArr3;
                        elzyv3 = elzyv;
                        dArr6 = dArr16;
                        arrayList2 = arrayList4;
                        lEH3aiY2 = lEH3aiY4;
                    }
                    dArr5.getClass();
                    double d24 = dArr5[0];
                    double d25 = dArr5[3];
                    double d26 = dArr5[i4];
                    double d27 = dArr5[i10];
                    double d28 = dArr5[4];
                    double d29 = dArr5[7];
                    double d30 = dArr5[2];
                    double d31 = dArr5[5];
                    double d32 = dArr5[8];
                    int i20 = i4;
                    double[] dArr23 = new double[9];
                    dArr23[0] = d24;
                    dArr23[i10] = d25;
                    dArr23[2] = d26;
                    dArr23[3] = d27;
                    dArr23[4] = d28;
                    dArr23[5] = d29;
                    dArr23[i20] = d30;
                    dArr23[7] = d31;
                    dArr23[8] = d32;
                    if (elzyv3 != null) {
                        dArr23 = elzyv3.whjgU(dArr23);
                    }
                    double[] efpUr2 = EffectDef_r20.efpUr(dArr23, dArr6);
                    double d33 = f6rOkeW[0];
                    double d34 = f6rOkeW[i10];
                    double d35 = f6rOkeW[2] + tan;
                    i2 = i6;
                    double d36 = -efpUr2[2];
                    double d37 = -efpUr2[i10];
                    double d38 = efpUr2[0];
                    double[] dArr24 = new double[i20];
                    dArr24[0] = d33;
                    dArr24[i10] = d34;
                    dArr24[2] = d35;
                    dArr24[3] = d36;
                    dArr24[4] = d37;
                    dArr24[5] = d38;
                    dArr3[intValue3] = dArr24;
                    dArr16 = efpUr2;
                    intValue2 = i3;
                }
                i15 = i16;
                d4 = d;
                dArr15 = dArr3;
                size4 = i;
                arrayList5 = arrayList;
                i6 = i2;
                lEH3aiY4 = lEH3aiY2;
                arrayList4 = arrayList2;
                jArr3 = jArr;
                lEH3aiYArr6 = lEH3aiYArr2;
            }
            long[] jArr4 = jArr3;
            double d39 = d4;
            double[][] dArr25 = dArr15;
            ArrayList arrayList8 = arrayList4;
            ArrayList arrayList9 = arrayList5;
            int DataModel_i21 = intValue2;
            LEH3aiY lEH3aiY6 = lEH3aiY4;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i6, i10, 240);
            ArrayList arrayList10 = new ArrayList();
            long j4 = ((Nz1TwXGk * j3) / 1000) - 1;
            long j5 = 0;
            if (j4 < 0) {
                j4 = 0;
            }
            while (true) {
                long j6 = j5;
                long floor = (long) Math.floor(((j4 * 1000.0d) / (Nz1TwXGk < 1 ? 1 : Nz1TwXGk)) + 0.5d);
                if (floor >= ezDzCv6) {
                    break;
                }
                long j7 = j4 + 1;
                if (floor >= j3) {
                    long longValue2 = ((Number) dlg4i2.invoke(Long.valueOf(floor))).longValue();
                    if (jArr4.length == 0) {
                        j2 = j7;
                    } else {
                        int length2 = jArr4.length;
                        int i22 = 0;
                        while (true) {
                            if (i22 >= length2) {
                                j2 = j7;
                                i22 = -1;
                                break;
                            }
                            j2 = j7;
                            long j8 = -jArr4[i22];
                            long j9 = j8 / 1000;
                            if (j8 % 1000 != j6 && (j8 ^ 1000) < j6) {
                                j9--;
                            }
                            if ((-j9) >= longValue2) {
                                break;
                            }
                            i22++;
                            j7 = j2;
                        }
                        if (i22 >= 0) {
                            dArr2 = dArr25[i22];
                        } else {
                            int length3 = jArr4.length;
                            int i23 = length3 - 1;
                            long j10 = i23 > 0 ? (jArr4[i23] - jArr4[length3 - 2]) / 1000 : 40L;
                            long j11 = -jArr4[i23];
                            long j12 = j11 / 1000;
                            if (j11 % 1000 != j6 && (j11 ^ 1000) < j6) {
                                j12--;
                            }
                            if (longValue2 - (-j12) <= j10 + 1) {
                                dArr2 = dArr25[i23];
                            }
                        }
                        if (dArr2 == null) {
                            arrayList10.add(new RjEJB(floor, (float) dArr2[0], (float) dArr2[1], (float) dArr2[2], (float) dArr2[3], (float) dArr2[4], (float) dArr2[5]));
                        }
                    }
                    dArr2 = null;
                    if (dArr2 == null) {
                    }
                } else {
                    j2 = j7;
                }
                dlg4i2 = dlg4i;
                j5 = j6;
                j4 = j2;
            }
            float f2 = (float) (Ads_d9 / tan);
            double d40 = f2;
            double d41 = 0.1d / d40;
            double d42 = 0.1d / (d40 * tan);
            double d43 = 180.0d;
            List v1apS = EffectDef_r20.v1apS(d41, (d42 * 180.0d) / 3.141592653589793d, arrayList10);
            ArrayList arrayList11 = new ArrayList(arrayList6.size());
            Iterator it4 = arrayList9.iterator();
            int i24 = 0;
            while (it4.hasNext()) {
                int i25 = i24 + 1;
                VLVvieiBG vLVvieiBG3 = (VLVvieiBG) it4.next();
                if (Ads_z) {
                    lEH3aiY = lEH3aiY6;
                    dArr = lEH3aiY.ezDzCv6(((double[]) arrayList6.get(i24))[0], ((double[]) arrayList6.get(i24))[1], ((double[]) arrayList6.get(i24))[2]);
                } else {
                    lEH3aiY = lEH3aiY6;
                    dArr = new double[]{((double[]) arrayList6.get(i24))[0] / d12, ((double[]) arrayList6.get(i24))[1] / d12, (((double[]) arrayList6.get(i24))[2] + tan) / d12};
                }
                double[] f6rOkeW2 = (elzyv == null ? elzyV.ul9uLJUM : elzyv).f6rOkeW(d12 * dArr[0], d12 * dArr[1], (dArr[2] * d12) - tan);
                double d44 = d43;
                double d45 = f6rOkeW2[0];
                ArrayList arrayList12 = arrayList6;
                double d46 = f6rOkeW2[1];
                Iterator it5 = it4;
                double d47 = f6rOkeW2[2];
                if (Math.abs(d45) <= Double.MAX_VALUE && Math.abs(d46) <= Double.MAX_VALUE && Math.abs(d47) <= Double.MAX_VALUE) {
                    arrayList11.add(new IT7vTij4((float) d45, (float) d46, (float) d47, jArr4[vLVvieiBG3.ul9uLJUM] / 1000, jArr4[vLVvieiBG3.l844Z] / 1000, (float) (vLVvieiBG3.UgSSdblux * d39), vLVvieiBG3.HFMOOd6dn));
                }
                arrayList6 = arrayList12;
                it4 = it5;
                i24 = i25;
                d43 = d44;
                lEH3aiY6 = lEH3aiY;
            }
            double d48 = d43;
            int size5 = arrayList11.size();
            ArrayList arrayList13 = arrayList11;
            if (size5 > 1500) {
                arrayList13 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(arrayList11, new Z7Ehm3(11)), 1500);
            }
            bCsz433tW = new BCsz433tW(v1apS, f2, (float) (((Math.atan((f / 2.0d) / Ads_d9) * 2.0d) * d48) / 3.141592653589793d), arrayList13, jArr4[DataModel_i21] / 1000, jArr4[((Number) BVWVeKmIb.K54fJgGL(arrayList8)).intValue()] / 1000, jArr4[((Number) BVWVeKmIb.Kw4VCW3(arrayList8)).intValue()] / 1000, (float) (vn9Rmp9Cb.UgSSdblux * d39), vn9Rmp9Cb.l844Z);
        }
        if (bCsz433tW != null) {
            return bCsz433tW;
        }
        throw new YRCaO6ay(bsm5SQgf.AAWjF6fH);
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new KQK6ir(this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, this.M2b6zB, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((KQK6ir) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x051a, code lost:
    
        if (r13.f6rOkeW() == getContext().O6GpiiET(r2)) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0542, code lost:
    
        if (r13.f6rOkeW() == getContext().O6GpiiET(r2)) goto L152;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0410 A[Catch: all -> 0x0152, Xeavt0k7 -> 0x0156, YRCaO6ay -> 0x015a, CancellationException -> 0x015f, TryCatch #8 {Xeavt0k7 -> 0x0156, YRCaO6ay -> 0x015a, CancellationException -> 0x015f, all -> 0x0152, blocks: (B:13:0x03fc, B:15:0x0410, B:17:0x0421, B:22:0x0434, B:59:0x0399, B:63:0x0130, B:64:0x0137, B:66:0x0140, B:70:0x0165, B:76:0x017c, B:78:0x01ae, B:80:0x01ba, B:82:0x01c0, B:84:0x01c9, B:85:0x01cd, B:87:0x01d6, B:89:0x01e8, B:93:0x01f5, B:96:0x01fb, B:99:0x020b, B:101:0x0212, B:102:0x0216, B:104:0x0220, B:109:0x023c, B:111:0x0240, B:112:0x0246, B:114:0x024a, B:116:0x0250, B:118:0x025a, B:119:0x02e3, B:121:0x02e9, B:124:0x02f4, B:129:0x02f8, B:131:0x0315, B:133:0x035e, B:143:0x03c7, B:146:0x0204, B:166:0x011f), top: B:165:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0421 A[Catch: all -> 0x0152, Xeavt0k7 -> 0x0156, YRCaO6ay -> 0x015a, CancellationException -> 0x015f, TryCatch #8 {Xeavt0k7 -> 0x0156, YRCaO6ay -> 0x015a, CancellationException -> 0x015f, all -> 0x0152, blocks: (B:13:0x03fc, B:15:0x0410, B:17:0x0421, B:22:0x0434, B:59:0x0399, B:63:0x0130, B:64:0x0137, B:66:0x0140, B:70:0x0165, B:76:0x017c, B:78:0x01ae, B:80:0x01ba, B:82:0x01c0, B:84:0x01c9, B:85:0x01cd, B:87:0x01d6, B:89:0x01e8, B:93:0x01f5, B:96:0x01fb, B:99:0x020b, B:101:0x0212, B:102:0x0216, B:104:0x0220, B:109:0x023c, B:111:0x0240, B:112:0x0246, B:114:0x024a, B:116:0x0250, B:118:0x025a, B:119:0x02e3, B:121:0x02e9, B:124:0x02f4, B:129:0x02f8, B:131:0x0315, B:133:0x035e, B:143:0x03c7, B:146:0x0204, B:166:0x011f), top: B:165:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0527 A[Catch: all -> 0x0500, TryCatch #0 {all -> 0x0500, blocks: (B:39:0x051d, B:41:0x0527, B:42:0x0530, B:45:0x052c, B:50:0x04e2, B:33:0x0502, B:48:0x0546), top: B:2:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x052c A[Catch: all -> 0x0500, TryCatch #0 {all -> 0x0500, blocks: (B:39:0x051d, B:41:0x0527, B:42:0x0530, B:45:0x052c, B:50:0x04e2, B:33:0x0502, B:48:0x0546), top: B:2:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x020b A[Catch: all -> 0x0152, Xeavt0k7 -> 0x0156, YRCaO6ay -> 0x015a, CancellationException -> 0x015f, TryCatch #8 {Xeavt0k7 -> 0x0156, YRCaO6ay -> 0x015a, CancellationException -> 0x015f, all -> 0x0152, blocks: (B:13:0x03fc, B:15:0x0410, B:17:0x0421, B:22:0x0434, B:59:0x0399, B:63:0x0130, B:64:0x0137, B:66:0x0140, B:70:0x0165, B:76:0x017c, B:78:0x01ae, B:80:0x01ba, B:82:0x01c0, B:84:0x01c9, B:85:0x01cd, B:87:0x01d6, B:89:0x01e8, B:93:0x01f5, B:96:0x01fb, B:99:0x020b, B:101:0x0212, B:102:0x0216, B:104:0x0220, B:109:0x023c, B:111:0x0240, B:112:0x0246, B:114:0x024a, B:116:0x0250, B:118:0x025a, B:119:0x02e3, B:121:0x02e9, B:124:0x02f4, B:129:0x02f8, B:131:0x0315, B:133:0x035e, B:143:0x03c7, B:146:0x0204, B:166:0x011f), top: B:165:0x011f }] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        clnTCv2M clntcv2m;
        xIoW1C xiow1c;
        U1246QOy6 u1246QOy6;
        t5tKsKVF0 t5tkskvf0;
        DataModel_ku1nCC8J ku1ncc8j;
        Set set;
        crDOFXJO crdofxjo;
        String str;
        FLGIkr fLGIkr;
        Object K54fJgGL;
        cHVQD chvqd;
        Graphics_bERKTYS2P berktys2p;
        efpfma efpfmaVar;
        Object obj2;
        U1246QOy6 u1246QOy62;
        Context context;
        String str2;
        t5tKsKVF0 t5tkskvf02;
        List list;
        BiWD0 biWD0;
        t5tKsKVF0 t5tkskvf03;
        boolean Ads_z;
        elzyV elzyv;
        Object K54fJgGL2;
        wrznDVW wrzndvw;
        xMFYJ xmfyj;
        Graphics_LOUczobE lOUczobE;
        float f;
        int i;
        Object obj3;
        boolean z2;
        Object K54fJgGL3;
        wrznDVW wrzndvw2;
        xMFYJ xmfyj2;
        Graphics_LOUczobE lOUczobE2;
        float f2;
        BCsz433tW QVd7WzeM;
        boolean z3;
        crDOFXJO crdofxjo2;
        elzyV O6GpiiET;
        DataModel_ku1nCC8J ku1ncc8j2 = this.rGxYDgGQl;
        Graphics_k91 k91Var = Graphics_k91.VqSO4Lt;
        int i2 = this.wZgCypW;
        t5tKsKVF0 t5tkskvf04 = this.lfEweIeJ;
        BiWD0 biWD02 = this.rDKpR1;
        Context context2 = this.K9OlLG;
        Set set2 = this.u7AVZt5;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str3 = this.efpUr;
        clnTCv2M clntcv2m2 = this.YjE2wtb2;
        xIoW1C xiow1c2 = this.O6GpiiET;
        FLGIkr fLGIkr2 = this.VqSO4Lt;
        U1246QOy6 u1246QOy63 = this.LjzdkTaiR;
        crDOFXJO crdofxjo3 = this.wG8XtF;
        cHVQD chvqd2 = cHVQD.ADIKda;
        try {
            try {
                try {
                    try {
                    } finally {
                        if (crdofxjo3.f6rOkeW() == getContext().O6GpiiET(k91Var)) {
                            crdofxjo3.ul9uLJUM();
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Xeavt0k7 unused) {
            } catch (YRCaO6ay e2) {
                e = e2;
            } catch (Throwable unused2) {
            }
        } catch (Xeavt0k7 unused3) {
            clntcv2m = clntcv2m2;
        } catch (YRCaO6ay e3) {
            e = e3;
            clntcv2m = clntcv2m2;
        } catch (Throwable unused4) {
            clntcv2m = clntcv2m2;
        }
        if (i2 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
            xfipftt.ADIKda = -1;
            xiow1c = xiow1c2;
            u1246QOy6 = u1246QOy63;
            Graphics_bERKTYS2P berktys2p2 = new Graphics_bERKTYS2P(xfipftt, this.wDcZsq, crdofxjo3, str3, 9);
            efpfma efpfmaVar2 = new efpfma(19);
            String str4 = fLGIkr2.whjgU;
            try {
                long j = this.qLct9R1Ik;
                t5tkskvf0 = t5tkskvf04;
                long j2 = this.rj2oTU + 1;
                this.ADIKda = berktys2p2;
                this.AAWjF6fH = efpfmaVar2;
                ku1ncc8j = ku1ncc8j2;
                this.wZgCypW = 1;
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                set = set2;
                crdofxjo = crdofxjo3;
                clntcv2m = clntcv2m2;
                str = str3;
                fLGIkr = fLGIkr2;
                try {
                    zy34s3 zy34s3Var = new zy34s3(str4, j, j2, true, context2, berktys2p2, efpfmaVar2, null);
                    context2 = context2;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, zy34s3Var, this);
                    chvqd = chvqd2;
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                    berktys2p = berktys2p2;
                    efpfmaVar = efpfmaVar2;
                } catch (Xeavt0k7 unused5) {
                    crdofxjo3 = crdofxjo;
                    crdofxjo3.l844Z(new oBVjY(clntcv2m.CagVe()));
                } catch (YRCaO6ay e4) {
                    e = e4;
                    crdofxjo3 = crdofxjo;
                    crdofxjo3.l844Z(new oBVjY(e.f6rOkeW() != bsm5SQgf.ADIKda ? clntcv2m.HumColm() : clntcv2m.N9ubIm()));
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Throwable unused6) {
                    crdofxjo3 = crdofxjo;
                    crdofxjo3.l844Z(new oBVjY(clntcv2m.A18VK()));
                }
            } catch (Xeavt0k7 unused7) {
                clntcv2m = clntcv2m2;
                crdofxjo3 = crdofxjo3;
                crdofxjo3.l844Z(new oBVjY(clntcv2m.CagVe()));
            } catch (YRCaO6ay PoseTrack_e6) {
                e = PoseTrack_e6;
                clntcv2m = clntcv2m2;
                crdofxjo3 = crdofxjo3;
                crdofxjo3.l844Z(new oBVjY(e.f6rOkeW() != bsm5SQgf.ADIKda ? clntcv2m.HumColm() : clntcv2m.N9ubIm()));
            } catch (CancellationException e7) {
                throw e7;
            } catch (Throwable unused8) {
                clntcv2m = clntcv2m2;
                crdofxjo3 = crdofxjo3;
                crdofxjo3.l844Z(new oBVjY(clntcv2m.A18VK()));
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    float f3 = this.LyrUgTu;
                    Graphics_LOUczobE lOUczobE3 = this.yzolvGg;
                    xmfyj2 = this.ETXmI;
                    wrznDVW wrzndvw3 = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    lOUczobE2 = lOUczobE3;
                    t5tkskvf03 = t5tkskvf04;
                    biWD0 = biWD02;
                    set = set2;
                    clntcv2m = clntcv2m2;
                    context = context2;
                    xiow1c = xiow1c2;
                    wrzndvw2 = wrzndvw3;
                    z2 = true;
                    K54fJgGL3 = obj;
                    f2 = f3;
                    crdofxjo = crdofxjo3;
                    long j3 = this.nccOKIk2y;
                    xmfyj2.getClass();
                    QVd7WzeM = QVd7WzeM(f2, xiow1c, wrzndvw2, j3, lOUczobE2, (Vn9Rmp9Cb) K54fJgGL3, new xMFYJ(1.0d, 0.0d, false, xmfyj2.ul9uLJUM / xmfyj2.f6rOkeW), null, false);
                    z3 = z2;
                    Timeline_G5BExk.oqUbWdr(this.j8bBm6Bc, this.nccOKIk2y, this.YjE2wtb2, this.rGxYDgGQl, context, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, biWD0, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, t5tkskvf03, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, this.M2b6zB, xiow1c, this.JDp16, this.efpUr, QVd7WzeM, set, z3);
                    crdofxjo2 = crdofxjo;
                    crdofxjo2.l844Z(QN0A0bX.f6rOkeW);
                    if (crdofxjo2.f6rOkeW() == getContext().O6GpiiET(k91Var)) {
                    }
                    return rHta768t;
                }
                if (i2 != 3) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                float f4 = this.LyrUgTu;
                Graphics_LOUczobE lOUczobE4 = this.yzolvGg;
                xMFYJ xmfyj3 = this.ETXmI;
                wrznDVW wrzndvw4 = this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                lOUczobE = lOUczobE4;
                t5tkskvf03 = t5tkskvf04;
                biWD0 = biWD02;
                set = set2;
                xmfyj = xmfyj3;
                clntcv2m = clntcv2m2;
                context = context2;
                xiow1c = xiow1c2;
                wrzndvw = wrzndvw4;
                Ads_z = true;
                u1246QOy62 = u1246QOy63;
                elzyv = null;
                K54fJgGL2 = obj;
                f = f4;
                crdofxjo = crdofxjo3;
                Vn9Rmp9Cb vn9Rmp9Cb = (Vn9Rmp9Cb) K54fJgGL2;
                QVd7WzeM = QVd7WzeM(f, xiow1c, wrzndvw, this.nccOKIk2y, lOUczobE, vn9Rmp9Cb, xmfyj, null, true);
                O6GpiiET = u1246QOy62 == null ? EffectDef_p54LN8d.O6GpiiET(QVd7WzeM.f6rOkeW(), u1246QOy62.ezDzCv6, f) : elzyv;
                if (O6GpiiET != null) {
                    QVd7WzeM = QVd7WzeM(f, xiow1c, wrzndvw, this.nccOKIk2y, lOUczobE, vn9Rmp9Cb, xmfyj, O6GpiiET, true);
                }
                z3 = O6GpiiET != null ? Ads_z : false;
                Timeline_G5BExk.oqUbWdr(this.j8bBm6Bc, this.nccOKIk2y, this.YjE2wtb2, this.rGxYDgGQl, context, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, biWD0, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, t5tkskvf03, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, this.M2b6zB, xiow1c, this.JDp16, this.efpUr, QVd7WzeM, set, z3);
                crdofxjo2 = crdofxjo;
                crdofxjo2.l844Z(QN0A0bX.f6rOkeW);
                if (crdofxjo2.f6rOkeW() == getContext().O6GpiiET(k91Var)) {
                    crdofxjo2.ul9uLJUM();
                    return rHta768t;
                }
                return rHta768t;
            }
            efpfma efpfmaVar3 = this.AAWjF6fH;
            Graphics_bERKTYS2P berktys2p3 = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            efpfmaVar = efpfmaVar3;
            str = str3;
            ku1ncc8j = ku1ncc8j2;
            t5tkskvf0 = t5tkskvf04;
            set = set2;
            berktys2p = berktys2p3;
            clntcv2m = clntcv2m2;
            xiow1c = xiow1c2;
            fLGIkr = fLGIkr2;
            chvqd = chvqd2;
            u1246QOy6 = u1246QOy63;
            K54fJgGL = obj;
            crdofxjo = crdofxjo3;
        }
        IP4dvpDs iP4dvpDs = (IP4dvpDs) K54fJgGL;
        Iterator it = ku1ncc8j.iterator();
        while (true) {
            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) it;
            if (!l3yuamda6.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = l3yuamda6.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).HFMOOd6dn(), str)) {
                break;
            }
        }
        wrznDVW wrzndvw5 = (wrznDVW) obj2;
        if (wrzndvw5 == null) {
            if (crdofxjo.f6rOkeW() == getContext().O6GpiiET(k91Var)) {
                crdofxjo.ul9uLJUM();
                return rHta768t;
            }
            return rHta768t;
        }
        float ul9uLJUM = xiow1c.ul9uLJUM();
        float ezDzCv6 = xiow1c.ezDzCv6();
        xMFYJ yzolvGg = Timeline_lw0.A05T2PMh(this.v1apS, fLGIkr.ezDzCv6, fLGIkr.ul9uLJUM, iP4dvpDs.ezDzCv6(), iP4dvpDs.whjgU(), ul9uLJUM, ezDzCv6).yzolvGg();
        if (yzolvGg == null) {
            throw new YRCaO6ay(bsm5SQgf.AAWjF6fH);
        }
        Graphics_LOUczobE lOUczobE5 = new Graphics_LOUczobE(this.JDp16, 5, wrzndvw5);
        u1246QOy62 = u1246QOy6;
        if (u1246QOy62 != null && (str2 = u1246QOy62.whjgU()) != null && !ku1ncc8j.isEmpty()) {
            Iterator it2 = ku1ncc8j.iterator();
            while (true) {
                l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) it2;
                if (!l3yuamda62.hasNext()) {
                    break;
                }
                wrznDVW wrzndvw6 = (wrznDVW) l3yuamda62.next();
                context = context2;
                if (EffectDef_kpF3wsvz.efpUr(wrzndvw6.HFMOOd6dn(), str2)) {
                    DataModel_eQlr9C eqlr9c = pE6DD.f6rOkeW;
                    if (wrzndvw6.ul9uLJUM instanceof Qcmk62) {
                        break;
                    }
                }
                context2 = context;
            }
            if (this.kYyJL6z || str2 == null) {
                t5tkskvf02 = t5tkskvf0;
                list = iSrlW8ZYG.ADIKda;
            } else {
                t5tkskvf02 = t5tkskvf0;
                list = Timeline_G5BExk.owLafKR(biWD02, t5tkskvf02, str2);
            }
            List list2 = list;
            if (u1246QOy62 != null) {
                int i3 = 2;
                if (list2.size() >= 2) {
                    Iterator it3 = ku1ncc8j.iterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) it3;
                        if (!l3yuamda63.hasNext()) {
                            i = i3;
                            obj3 = null;
                            break;
                        }
                        obj3 = l3yuamda63.next();
                        i = i3;
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).HFMOOd6dn(), str2)) {
                            break;
                        }
                        i3 = i;
                    }
                    wrznDVW wrzndvw7 = (wrznDVW) obj3;
                    BR5hKZl9 l844Z = wrzndvw7 != null ? wrzndvw7.l844Z() : null;
                    Qcmk62 qcmk62 = l844Z instanceof Qcmk62 ? (Qcmk62) l844Z : null;
                    float f5 = qcmk62 != null ? qcmk62.f6rOkeW : 1.0f;
                    Set set3 = set;
                    IP4dvpDs HFMOOd6dn = EffectDef_z3JbSK.HFMOOd6dn(iP4dvpDs.ul9uLJUM(set3), yzolvGg, ul9uLJUM, ezDzCv6);
                    biWD0 = biWD02;
                    LEH3aiY[] wZgCypW = EffectDef_z3JbSK.wZgCypW(list2, f5, ezDzCv6, iP4dvpDs.f6rOkeW(), xiow1c.whjgU(), wrzndvw5.pCMOplmOO, wrzndvw5.ezDzCv6(this.nccOKIk2y), lOUczobE5);
                    set = set3;
                    t5tkskvf03 = t5tkskvf02;
                    double tan = (ezDzCv6 / 2.0d) / Math.tan((((float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(20.0d)) / EffectDef_p54LN8d.j8bBm6Bc(new ixiNe(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f5, 191).HFMOOd6dn, 0.05f, 20.0f))) * 2.0d)) * 3.141592653589793d) / 360.0d);
                    List list3 = u1246QOy62.ezDzCv6;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list3) {
                        if (((IT7vTij4) obj4).HFMOOd6dn >= 0) {
                            arrayList.add(obj4);
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(EffectDef_p54LN8d.wDcZsq(P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10)), 16));
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj5 = arrayList.get(i4);
                        i4++;
                        IT7vTij4 iT7vTij4 = (IT7vTij4) obj5;
                        LEH3aiY[] lEH3aiYArr = wZgCypW;
                        Integer num = new Integer(iT7vTij4.HFMOOd6dn);
                        int i5 = size;
                        double f6rOkeW = iT7vTij4.f6rOkeW();
                        double whjgU = iT7vTij4.whjgU();
                        double ezDzCv62 = iT7vTij4.ezDzCv6();
                        double[] dArr = new double[3];
                        dArr[0] = f6rOkeW;
                        dArr[1] = whjgU;
                        dArr[i] = ezDzCv62;
                        DataModel_yluye LjzdkTaiR = MediaCodec_L8WylxF6.LjzdkTaiR(num, dArr);
                        linkedHashMap.put(LjzdkTaiR.ezDzCv6(), LjzdkTaiR.ul9uLJUM());
                        arrayList = arrayList;
                        size = i5;
                        wZgCypW = lEH3aiYArr;
                    }
                    LEH3aiY[] lEH3aiYArr2 = wZgCypW;
                    z2 = true;
                    boolean Ads_z4 = u1246QOy62.UgSSdblux;
                    double f6rOkeW2 = yzolvGg.f6rOkeW();
                    this.ADIKda = null;
                    this.AAWjF6fH = null;
                    this.QVd7WzeM = wrzndvw5;
                    this.ETXmI = yzolvGg;
                    this.yzolvGg = lOUczobE5;
                    this.LyrUgTu = ezDzCv6;
                    this.wZgCypW = i;
                    NYQxJsd nYQxJsd2 = c3510L.f6rOkeW;
                    K54fJgGL3 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new Timeline_aaVCTY(HFMOOd6dn, berktys2p, tan, f6rOkeW2, efpfmaVar, lEH3aiYArr2, linkedHashMap, Ads_z4, null), this);
                    if (K54fJgGL3 == chvqd) {
                        return chvqd;
                    }
                    wrzndvw2 = wrzndvw5;
                    xmfyj2 = yzolvGg;
                    lOUczobE2 = lOUczobE5;
                    f2 = ezDzCv6;
                    long j32 = this.nccOKIk2y;
                    xmfyj2.getClass();
                    QVd7WzeM = QVd7WzeM(f2, xiow1c, wrzndvw2, j32, lOUczobE2, (Vn9Rmp9Cb) K54fJgGL3, new xMFYJ(1.0d, 0.0d, false, xmfyj2.ul9uLJUM / xmfyj2.f6rOkeW), null, false);
                    z3 = z2;
                    Timeline_G5BExk.oqUbWdr(this.j8bBm6Bc, this.nccOKIk2y, this.YjE2wtb2, this.rGxYDgGQl, context, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, biWD0, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, t5tkskvf03, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, this.M2b6zB, xiow1c, this.JDp16, this.efpUr, QVd7WzeM, set, z3);
                    crdofxjo2 = crdofxjo;
                    crdofxjo2.l844Z(QN0A0bX.f6rOkeW);
                    if (crdofxjo2.f6rOkeW() == getContext().O6GpiiET(k91Var)) {
                    }
                    return rHta768t;
                }
            }
            biWD0 = biWD02;
            t5tkskvf03 = t5tkskvf02;
            Ads_z = true;
            elzyv = null;
            this.ADIKda = null;
            this.AAWjF6fH = null;
            this.QVd7WzeM = wrzndvw5;
            this.ETXmI = yzolvGg;
            this.yzolvGg = lOUczobE5;
            this.LyrUgTu = ezDzCv6;
            this.wZgCypW = 3;
            NYQxJsd nYQxJsd3 = c3510L.f6rOkeW;
            K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new JmGljJ(iP4dvpDs, set, berktys2p, efpfmaVar, null, 1), this);
            if (K54fJgGL2 != chvqd) {
                wrzndvw = wrzndvw5;
                xmfyj = yzolvGg;
                lOUczobE = lOUczobE5;
                f = ezDzCv6;
                Vn9Rmp9Cb vn9Rmp9Cb2 = (Vn9Rmp9Cb) K54fJgGL2;
                QVd7WzeM = QVd7WzeM(f, xiow1c, wrzndvw, this.nccOKIk2y, lOUczobE, vn9Rmp9Cb2, xmfyj, null, true);
                if (u1246QOy62 == null) {
                }
                if (O6GpiiET != null) {
                }
                z3 = O6GpiiET != null ? Ads_z : false;
                Timeline_G5BExk.oqUbWdr(this.j8bBm6Bc, this.nccOKIk2y, this.YjE2wtb2, this.rGxYDgGQl, context, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, this.jFnKp, this.HyZdy, this.DeqBrqJkz, this.nxY6Wnl, this.vnhhF08tq, this.udFZ2CUi, this.NypfFTf, biWD0, this.w1oFEcp8, this.UhKhm3qDn, this.EdgpIq, this.ABtCvv, this.A05T2PMh, t5tkskvf03, this.VIhQS3, this.Je7HgT, this.nRQYckxJL, this.vm8bbaTX, this.QsFrG, this.CaRhJh1, this.rinpGNjq6, this.oi1me3gJ, this.tGbU5au, this.M2b6zB, xiow1c, this.JDp16, this.efpUr, QVd7WzeM, set, z3);
                crdofxjo2 = crdofxjo;
                crdofxjo2.l844Z(QN0A0bX.f6rOkeW);
                if (crdofxjo2.f6rOkeW() == getContext().O6GpiiET(k91Var)) {
                }
                return rHta768t;
            }
            return chvqd;
        }
        context = context2;
        str2 = null;
        if (this.kYyJL6z) {
        }
        t5tkskvf02 = t5tkskvf0;
        list = iSrlW8ZYG.ADIKda;
        List list22 = list;
        if (u1246QOy62 != null) {
        }
        biWD0 = biWD02;
        t5tkskvf03 = t5tkskvf02;
        Ads_z = true;
        elzyv = null;
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = wrzndvw5;
        this.ETXmI = yzolvGg;
        this.yzolvGg = lOUczobE5;
        this.LyrUgTu = ezDzCv6;
        this.wZgCypW = 3;
        NYQxJsd nYQxJsd32 = c3510L.f6rOkeW;
        K54fJgGL2 = EffectDef_kpF3wsvz.K54fJgGL(Mw1GEbyG.QVd7WzeM, new JmGljJ(iP4dvpDs, set, berktys2p, efpfmaVar, null, 1), this);
        if (K54fJgGL2 != chvqd) {
        }
        return chvqd;
    }
}
