package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class l30 {
    public final Object AAWjF6fH;
    public final Object ADIKda;
    public final Object ETXmI;
    public final Object HFMOOd6dn;
    public Object K9OlLG;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object UgSSdblux;
    public final Object ezDzCv6;
    public final Object f6rOkeW;
    public final Object l844Z;
    public final Object pCMOplmOO;
    public final Object ul9uLJUM;
    public final Object wZgCypW;
    public final Object whjgU;
    public final Object yzolvGg;

    public /* synthetic */ l30(k30 k30Var) {
        this.f6rOkeW = (HashSet) k30Var.ezDzCv6;
        this.whjgU = (HashSet) k30Var.ul9uLJUM;
        this.ul9uLJUM = (HashSet) k30Var.UgSSdblux;
        this.l844Z = (HashSet) k30Var.HFMOOd6dn;
        this.ezDzCv6 = (HashSet) k30Var.l844Z;
        this.UgSSdblux = (HashSet) k30Var.pCMOplmOO;
        this.HFMOOd6dn = (HashSet) k30Var.f6rOkeW;
        this.pCMOplmOO = (HashSet) k30Var.ADIKda;
        this.ADIKda = (HashSet) k30Var.ETXmI;
        this.AAWjF6fH = (HashSet) k30Var.AAWjF6fH;
        this.QVd7WzeM = (HashSet) k30Var.QVd7WzeM;
        this.ETXmI = (HashSet) k30Var.yzolvGg;
        this.wZgCypW = (pl0) k30Var.wZgCypW;
        this.yzolvGg = (HashSet) k30Var.LyrUgTu;
        this.LyrUgTu = (HashSet) k30Var.whjgU;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f6rOkeW(sGIX2ZGR2 sgix2zgr2, gA2SNIbCA ga2snibca) {
        int i;
        boolean[] zArr;
        boolean Ads_z;
        float[] fArr;
        float[] fArr2;
        gA2SNIbCA ga2snibca2 = ga2snibca;
        float[] fArr3 = (float[]) this.l844Z;
        float[] fArr4 = (float[]) this.ezDzCv6;
        float[] fArr5 = (float[]) this.ul9uLJUM;
        boolean[] zArr2 = (boolean[]) this.UgSSdblux;
        float[] fArr6 = (float[]) this.whjgU;
        float[] fArr7 = (float[]) this.f6rOkeW;
        int[] iArr = sgix2zgr2.UgSSdblux;
        boolean[] zArr3 = sgix2zgr2.ADIKda;
        String[] strArr = sgix2zgr2.ul9uLJUM;
        HashMap hashMap = ga2snibca2.f6rOkeW;
        int i2 = sgix2zgr2.f6rOkeW;
        int i3 = 0;
        while (i3 < i2) {
            tCN3uD tcn3ud = zArr3[i3] ? (tCN3uD) hashMap.get(strArr[i3]) : null;
            zArr2[i3] = false;
            if (tcn3ud == null) {
                int i4 = iArr[i3];
                fArr = fArr3;
                fArr2 = fArr4;
                for (int i5 = 0; i5 < 3; i5++) {
                    fArr7[(i3 * 3) + i5] = i4 >= 0 ? fArr7[(i4 * 3) + i5] : 0.0f;
                }
                fArr5[i3] = 1.0f;
            } else {
                fArr = fArr3;
                fArr2 = fArr4;
                int i6 = i3 * 3;
                H2ruV h2ruV = tcn3ud.f6rOkeW;
                fArr7[i6] = h2ruV.f6rOkeW;
                fArr7[i6 + 1] = h2ruV.whjgU;
                fArr7[i6 + 2] = h2ruV.ezDzCv6;
                int i7 = i3 * 9;
                H2ruV h2ruV2 = tcn3ud.whjgU;
                float f = h2ruV2.f6rOkeW;
                fArr2[i7] = f;
                int Ads_i8 = i7 + 1;
                float f2 = h2ruV2.whjgU;
                fArr2[Ads_i8] = f2;
                float f3 = h2ruV2.ezDzCv6;
                fArr2[i7 + 2] = f3;
                int UI_i9 = i7 + 3;
                H2ruV h2ruV3 = tcn3ud.ezDzCv6;
                float f4 = h2ruV3.f6rOkeW;
                fArr2[UI_i9] = f4;
                float f5 = h2ruV3.whjgU;
                fArr2[i7 + 4] = f5;
                int i10 = i7 + 5;
                float f6 = h2ruV3.ezDzCv6;
                fArr2[i10] = f6;
                int i11 = i7 + 6;
                H2ruV h2ruV4 = tcn3ud.ul9uLJUM;
                float UI_f7 = h2ruV4.f6rOkeW;
                fArr2[i11] = UI_f7;
                int i12 = i7 + 7;
                float f8 = h2ruV4.whjgU;
                fArr2[i12] = f8;
                float Ads_f9 = h2ruV4.ezDzCv6;
                fArr2[i7 + 8] = Ads_f9;
                fArr5[i3] = (((f5 * f) - (f2 * f4)) * Ads_f9) + ((((f3 * f4) - (f * f6)) * f8) + (((f2 * f6) - (f3 * f5)) * UI_f7)) < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
            }
            i3++;
            fArr3 = fArr;
            fArr4 = fArr2;
        }
        float[] fArr8 = fArr3;
        float[] fArr9 = fArr4;
        int i13 = 0;
        while (i13 < i2) {
            if (!zArr3[i13] || hashMap.get(strArr[i13]) == null) {
                zArr = zArr2;
            } else {
                int i14 = sgix2zgr2.HFMOOd6dn[i13];
                int i15 = iArr[i13];
                if (i14 >= 0 && hashMap.get(strArr[i14]) != null) {
                    for (int i16 = 0; i16 < 3; i16++) {
                        fArr6[(i13 * 3) + i16] = fArr7[(i14 * 3) + i16];
                    }
                    zArr = zArr2;
                } else if (i15 >= 0) {
                    int i17 = 0;
                    while (i17 < 3) {
                        int i18 = (i13 * 3) + i17;
                        float f10 = fArr7[i18];
                        fArr6[i18] = v9PYFr2V.whjgU(f10, fArr7[(i15 * 3) + i17], 0.7f, f10);
                        i17++;
                        zArr2 = zArr2;
                    }
                    zArr = zArr2;
                } else {
                    zArr = zArr2;
                    H2ruV h2ruV5 = (H2ruV) ga2snibca2.whjgU.get(strArr[i13]);
                    Ads_z = h2ruV5 != null;
                    if (h2ruV5 != null) {
                        int i19 = i13 * 3;
                        float f11 = fArr7[i19] - h2ruV5.f6rOkeW;
                        float f12 = fArr7[i19 + 1] - h2ruV5.whjgU;
                        float f13 = fArr7[i19 + 2] - h2ruV5.ezDzCv6;
                        float sqrt = ((float) Math.sqrt((f13 * f13) + (f12 * f12) + (f11 * f11))) * 0.7f;
                        int i20 = 0;
                        while (i20 < 3) {
                            int DataModel_i21 = i19 + i20;
                            float f14 = sqrt;
                            fArr6[DataModel_i21] = (fArr9[H6OWkXZ5h.l844Z(i13, 9, 3, i20)] * f14) + fArr7[DataModel_i21];
                            i20++;
                            sqrt = f14;
                        }
                    }
                    if (!Ads_z) {
                        int i22 = i13 * 3;
                        float f15 = fArr6[i22] - fArr7[i22];
                        int i23 = i22 + 1;
                        float f16 = fArr6[i23] - fArr7[i23];
                        int i24 = i22 + 2;
                        float f17 = fArr6[i24] - fArr7[i24];
                        float sqrt2 = (float) Math.sqrt((f17 * f17) + (f16 * f16) + (f15 * f15));
                        fArr8[i13] = sqrt2;
                        zArr[i13] = sqrt2 > 1.0E-5f && Math.abs(sqrt2) <= Float.MAX_VALUE;
                    }
                }
                Ads_z = true;
                if (!Ads_z) {
                }
            }
            i13++;
            ga2snibca2 = ga2snibca;
            zArr2 = zArr;
        }
        int i25 = sgix2zgr2.wZgCypW;
        int i26 = 0;
        while (i26 < i25) {
            tCN3uD tcn3ud2 = (tCN3uD) hashMap.get(sgix2zgr2.K9OlLG[i26]);
            ((boolean[]) this.ETXmI)[i26] = tcn3ud2 != null;
            if (tcn3ud2 != null) {
                float[] fArr10 = sgix2zgr2.VqSO4Lt;
                float[] fArr11 = (float[]) this.AAWjF6fH;
                int i27 = i26 * 3;
                H2ruV h2ruV6 = tcn3ud2.f6rOkeW;
                float f18 = h2ruV6.f6rOkeW;
                H2ruV h2ruV7 = tcn3ud2.whjgU;
                float f19 = h2ruV7.f6rOkeW;
                float f20 = (fArr10[i27] * f19) + f18;
                H2ruV h2ruV8 = tcn3ud2.ezDzCv6;
                float f21 = h2ruV8.f6rOkeW;
                int i28 = i27 + 1;
                float f22 = (fArr10[i28] * f21) + f20;
                H2ruV h2ruV9 = tcn3ud2.ul9uLJUM;
                float f23 = h2ruV9.f6rOkeW;
                int i29 = i27 + 2;
                fArr11[i27] = (fArr10[i29] * f23) + f22;
                i = i25;
                float f24 = h2ruV6.whjgU;
                float f25 = h2ruV7.whjgU;
                float f26 = (fArr10[i27] * f25) + f24;
                float f27 = h2ruV8.whjgU;
                float f28 = (fArr10[i28] * f27) + f26;
                float f29 = h2ruV9.whjgU;
                fArr11[i28] = (fArr10[i29] * f29) + f28;
                float f30 = h2ruV6.ezDzCv6;
                float f31 = h2ruV7.ezDzCv6;
                float f32 = (fArr10[i27] * f31) + f30;
                float f33 = h2ruV8.ezDzCv6;
                float f34 = (fArr10[i28] * f33) + f32;
                float f35 = h2ruV9.ezDzCv6;
                fArr11[i29] = (fArr10[i29] * f35) + f34;
                if (sgix2zgr2.rj2oTU[i26]) {
                    float[] fArr12 = sgix2zgr2.rGxYDgGQl;
                    float[] fArr13 = (float[]) this.QVd7WzeM;
                    fArr13[i27] = (f23 * fArr12[i29]) + (f21 * fArr12[i28]) + (f19 * fArr12[i27]) + f18;
                    fArr13[i28] = (f29 * fArr12[i29]) + (fArr12[i28] * f27) + (fArr12[i27] * f25) + f24;
                    fArr13[i29] = (f35 * fArr12[i29]) + (f33 * fArr12[i28]) + (f31 * fArr12[i27]) + f30;
                }
            } else {
                i = i25;
            }
            i26++;
            i25 = i;
        }
    }

    public l30(sGIX2ZGR2 sgix2zgr2) {
        int i = sgix2zgr2.f6rOkeW;
        int i2 = i * 3;
        this.f6rOkeW = new float[i2];
        this.whjgU = new float[i2];
        this.ezDzCv6 = new float[i * 9];
        this.ul9uLJUM = new float[i];
        this.l844Z = new float[i];
        this.UgSSdblux = new boolean[i];
        this.HFMOOd6dn = new float[i2];
        int i3 = i * 4;
        this.pCMOplmOO = new double[i3];
        this.ADIKda = new double[i3];
        int i4 = sgix2zgr2.wZgCypW;
        int i5 = i4 * 3;
        this.AAWjF6fH = new float[i5];
        this.QVd7WzeM = new float[i5];
        this.ETXmI = new boolean[i4];
        this.yzolvGg = new double[4];
        this.LyrUgTu = new double[4];
        this.wZgCypW = new float[3];
        this.K9OlLG = new float[3];
    }
}
