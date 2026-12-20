package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cOQBi {
    public final long UgSSdblux;
    public final ArrayList ezDzCv6;
    public final utsFAYc f6rOkeW;
    public final int[] l844Z;
    public final int ul9uLJUM;
    public final ArrayList whjgU;

    public cOQBi(utsFAYc utsfayc, ArrayList arrayList, ArrayList arrayList2, int i, int[] iArr) {
        utsfayc.getClass();
        this.f6rOkeW = utsfayc;
        this.whjgU = arrayList;
        this.ezDzCv6 = arrayList2;
        this.ul9uLJUM = i;
        this.l844Z = iArr;
        long length = (i * 56) + (iArr.length * 4);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WJW4q wJW4q = (WJW4q) obj;
            long length2 = ((wJW4q.ezDzCv6.length + wJW4q.ul9uLJUM.length + wJW4q.HFMOOd6dn.length + wJW4q.pCMOplmOO.length + wJW4q.ADIKda.length + wJW4q.AAWjF6fH.length + wJW4q.QVd7WzeM.length + wJW4q.wZgCypW.length) * 8) + ((wJW4q.f6rOkeW.length + wJW4q.whjgU.length + wJW4q.l844Z.length + wJW4q.UgSSdblux.length) * 4);
            Graphics_o35Jb o35jb = wJW4q.VqSO4Lt;
            long j = 0;
            long wZgCypW = length2 + (o35jb != null ? o35jb.wZgCypW() : 0L);
            Graphics_o35Jb o35jb2 = wJW4q.qLct9R1Ik;
            if (o35jb2 != null) {
                j = o35jb2.wZgCypW();
            }
            length += wZgCypW + j;
        }
        this.UgSSdblux = length;
    }

    public static void f6rOkeW(WJW4q wJW4q, int i, double[] dArr, senvlkI senvlki) {
        int[] iArr = wJW4q.l844Z;
        double[] dArr2 = wJW4q.ADIKda;
        double[] dArr3 = wJW4q.pCMOplmOO;
        int i2 = iArr[i];
        if (i2 < 0) {
            senvlki.HFMOOd6dn = dArr3[i];
            senvlki.pCMOplmOO = dArr2[i];
            return;
        }
        double d = wJW4q.AAWjF6fH[i];
        double d2 = wJW4q.QVd7WzeM[i];
        if (wJW4q.ETXmI[i]) {
            double d3 = senvlki.ezDzCv6[i2];
            double d4 = senvlki.ul9uLJUM[i2];
            double d5 = senvlki.l844Z[i2];
            double f6rOkeW = lwH0w.f6rOkeW(d5, d2, d4 * d, d3);
            d2 = ((d4 * d2) + (d5 * d)) * d3;
            d = f6rOkeW;
        }
        int i3 = i2 * 2;
        double d6 = dArr[i3] + d;
        senvlki.HFMOOd6dn = d6;
        senvlki.pCMOplmOO = dArr[i3 + 1] + d2;
        if (Math.abs(d6) > Double.MAX_VALUE || Math.abs(senvlki.pCMOplmOO) > Double.MAX_VALUE) {
            senvlki.HFMOOd6dn = dArr3[i];
            senvlki.pCMOplmOO = dArr2[i];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x031d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(double[] dArr, senvlkI senvlki, float[] fArr) {
        double[] dArr2;
        utsFAYc utsfayc;
        int i;
        int i2;
        int i3;
        Graphics_o35Jb o35jb;
        double[] dArr3;
        int i4;
        double d;
        double d2;
        double d3;
        double d4;
        int i5;
        double d5;
        double[] dArr4;
        double d6;
        double[] dArr5 = dArr;
        dArr5.getClass();
        senvlki.getClass();
        double[] dArr6 = senvlki.whjgU;
        double[] dArr7 = senvlki.UgSSdblux;
        double[] dArr8 = senvlki.f6rOkeW;
        if (senvlki.K9OlLG < this.ul9uLJUM) {
            Analytics_hLre3N.wZgCypW("scratch too small");
            return;
        }
        utsFAYc utsfayc2 = this.f6rOkeW;
        float[] fArr2 = utsfayc2.f6rOkeW;
        int i6 = 2;
        int whjgU = utsfayc2.whjgU() * 2;
        if (fArr.length < whjgU) {
            Analytics_hLre3N.wZgCypW("out too small");
            return;
        }
        int length = dArr5.length;
        ArrayList arrayList = this.whjgU;
        if (length < arrayList.size() * 2) {
            Analytics_hLre3N.wZgCypW("targets too small");
            return;
        }
        for (int i7 = 0; i7 < whjgU; i7++) {
            fArr[i7] = fArr2[i7];
        }
        int size = arrayList.size();
        boolean Ads_z = dArr5.length >= size * 4;
        int Ads_i8 = 0;
        while (Ads_i8 < size) {
            double d7 = Ads_z ? dArr5[(Ads_i8 * 2) + (size * 2)] : 0.0d;
            if (Ads_z) {
                i5 = 0;
                d5 = dArr5[H6OWkXZ5h.l844Z(Ads_i8, i6, size * 2, 1)];
            } else {
                i5 = 0;
                d5 = 1.0d;
            }
            if (Math.abs(d7) > Double.MAX_VALUE) {
                d7 = 0.0d;
            }
            if (Math.abs(d5) > Double.MAX_VALUE || d5 <= 0.0d) {
                d5 = 1.0d;
            }
            double[] dArr9 = senvlki.l844Z;
            double[] dArr10 = senvlki.ul9uLJUM;
            dArr8[Ads_i8] = (3.141592653589793d * d7) / 180.0d;
            senvlki.ezDzCv6[Ads_i8] = d5;
            if (d5 == 1.0d) {
                dArr4 = dArr9;
                d6 = 0.0d;
            } else {
                int UI_i9 = i5;
                while (d5 > 1.5d) {
                    d5 *= 0.5d;
                    UI_i9++;
                }
                while (d5 < 0.75d) {
                    d5 *= 2.0d;
                    UI_i9--;
                }
                double d8 = (d5 - 1.0d) / (d5 + 1.0d);
                double Ads_d9 = d8 * d8;
                double Graphics_d10 = d8 * 2.0d * ((((((((((((((((((Ads_d9 / 19.0d) + 0.058823529411764705d) * Ads_d9) + 0.06666666666666667d) * Ads_d9) + 0.07692307692307693d) * Ads_d9) + 0.09090909090909091d) * Ads_d9) + 0.1111111111111111d) * Ads_d9) + 0.14285714285714285d) * Ads_d9) + 0.2d) * Ads_d9) + 0.3333333333333333d) * Ads_d9) + 1.0d);
                dArr4 = dArr9;
                d6 = (UI_i9 * 0.6931471805599453d) + Graphics_d10;
            }
            dArr6[Ads_i8] = d6;
            if (d7 == 0.0d) {
                dArr10[Ads_i8] = 1.0d;
                dArr4[Ads_i8] = 0.0d;
            } else {
                EffectDef_a21.DeqBrqJkz(dArr8[Ads_i8], dArr7);
                dArr10[Ads_i8] = dArr7[i5];
                dArr4[Ads_i8] = dArr7[1];
            }
            Ads_i8++;
            i6 = 2;
        }
        ArrayList arrayList2 = this.ezDzCv6;
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj = arrayList2.get(i10);
            int i11 = i10 + 1;
            WJW4q wJW4q = (WJW4q) obj;
            float[] fArr3 = utsfayc2.f6rOkeW;
            int[] iArr = wJW4q.f6rOkeW;
            boolean[] zArr = wJW4q.LyrUgTu;
            double[] dArr11 = wJW4q.HFMOOd6dn;
            int[] iArr2 = wJW4q.UgSSdblux;
            ArrayList arrayList3 = arrayList2;
            int[] iArr3 = wJW4q.yzolvGg;
            int length2 = iArr.length;
            double[] dArr12 = dArr6;
            int[] iArr4 = wJW4q.l844Z;
            double[] dArr13 = dArr8;
            int length3 = iArr4.length;
            int i12 = wJW4q.K9OlLG;
            if (i12 != 0) {
                utsfayc = utsfayc2;
                if (i12 != 1) {
                    Graphics_o35Jb o35jb2 = wJW4q.qLct9R1Ik;
                    if (o35jb2 == null) {
                        dArr2 = dArr7;
                    } else {
                        i = size2;
                        boolean z2 = i12 == 2;
                        double[] dArr14 = senvlki.AAWjF6fH;
                        boolean z3 = z2;
                        double[] dArr15 = senvlki.wZgCypW;
                        i2 = i11;
                        double[] dArr16 = senvlki.LyrUgTu;
                        double[] dArr17 = senvlki.yzolvGg;
                        double[] dArr18 = senvlki.ADIKda;
                        double UI_d11 = wJW4q.rj2oTU;
                        double d12 = wJW4q.rGxYDgGQl;
                        if (z3) {
                            Graphics_o35Jb o35jb3 = wJW4q.VqSO4Lt;
                            if (o35jb3 == null) {
                                dArr2 = dArr7;
                            } else {
                                int i13 = length2 * 2;
                                dArr3 = dArr11;
                                for (int i14 = 0; i14 < i13; i14++) {
                                    dArr14[i14] = 0.0d;
                                }
                                int i15 = 0;
                                while (i15 < length3) {
                                    f6rOkeW(wJW4q, i15, dArr5, senvlki);
                                    int i16 = i15;
                                    int i17 = 0;
                                    while (i17 < 3) {
                                        int i18 = (i16 * 3) + i17;
                                        int i19 = iArr2[i18];
                                        double d13 = dArr3[i18] * UI_d11;
                                        int i20 = i19 * 2;
                                        dArr14[i20] = (senvlki.HFMOOd6dn * d13) + dArr14[i20];
                                        int DataModel_i21 = i20 + 1;
                                        dArr14[DataModel_i21] = (d13 * senvlki.pCMOplmOO) + dArr14[DataModel_i21];
                                        i17++;
                                        length3 = length3;
                                        o35jb2 = o35jb2;
                                    }
                                    i15 = i16 + 1;
                                    length3 = length3;
                                    o35jb2 = o35jb2;
                                }
                                i3 = length3;
                                o35jb = o35jb2;
                                o35jb3.JDp16(dArr14, dArr18, dArr17);
                            }
                        } else {
                            i3 = length3;
                            o35jb = o35jb2;
                            dArr3 = dArr11;
                        }
                        int length4 = iArr3.length;
                        boolean Ads_z4 = false;
                        for (int i22 = 0; i22 < length4; i22++) {
                            int i23 = iArr3[i22];
                            if (dArr12[i23] != 0.0d || (zArr[i22] && dArr13[i23] != 0.0d)) {
                                Ads_z4 = true;
                            }
                        }
                        double[] dArr19 = senvlki.QVd7WzeM;
                        double[] dArr20 = senvlki.ETXmI;
                        for (int i24 = 0; i24 < length2; i24++) {
                            dArr19[i24] = 0.0d;
                            dArr20[i24] = 0.0d;
                        }
                        int[] iArr5 = wJW4q.whjgU;
                        int length5 = iArr5.length / 3;
                        boolean z5 = Ads_z4;
                        double[] dArr21 = wJW4q.ezDzCv6;
                        int i25 = 0;
                        while (i25 < length5) {
                            int i26 = i25 * 3;
                            int i27 = iArr5[i26];
                            int i28 = iArr5[i26 + 1];
                            int i29 = iArr5[i26 + 2];
                            if (z3) {
                                int i30 = i27 * 2;
                                double d14 = dArr18[i30];
                                double d15 = dArr18[i30 + 1];
                                int i31 = i28 * 2;
                                double d16 = dArr18[i31];
                                double d17 = dArr18[i31 + 1];
                                int i32 = i29 * 2;
                                double d18 = dArr18[i32];
                                double d19 = dArr18[i32 + 1];
                                double d20 = ((d14 + d16) + d18) / 3.0d;
                                double d21 = ((d15 + d17) + d19) / 3.0d;
                                int i33 = i25 * 6;
                                double UI_d22 = dArr21[i33];
                                double d23 = dArr21[i33 + 1];
                                double d24 = dArr21[i33 + 2];
                                double d25 = dArr21[i33 + 3];
                                double d26 = dArr21[i33 + 4];
                                double d27 = dArr21[i33 + 5];
                                double d28 = d14 - d20;
                                double d29 = d15 - d21;
                                double d30 = d16 - d20;
                                double d31 = d17 - d21;
                                double d32 = d18 - d20;
                                double d33 = d19 - d21;
                                double d34 = (d27 * d33) + (d26 * d32) + (d25 * d31) + (d24 * d30) + (d23 * d29) + (UI_d22 * d28);
                                double d35 = ((d26 * d33) + (((d24 * d31) + ((UI_d22 * d29) - (d23 * d28))) - (d25 * d30))) - (d27 * d32);
                                double d36 = (d35 * d35) + (d34 * d34);
                                i4 = length5;
                                double d37 = wJW4q.ul9uLJUM[i25] * 1.0E-9d;
                                if (d36 > d37 * d37) {
                                    double sqrt = Math.sqrt(d36);
                                    d2 = d34 / sqrt;
                                    d = d35 / sqrt;
                                    double[] dArr22 = dArr18;
                                    int i34 = i3;
                                    if (z5) {
                                        double d38 = 0.0d;
                                        double d39 = 0.0d;
                                        int i35 = 0;
                                        while (i35 < length4) {
                                            int i36 = i35;
                                            double d40 = wJW4q.wZgCypW[(i36 * i4) + i25];
                                            int i37 = iArr3[i36];
                                            if (zArr[i36]) {
                                                d38 = (dArr13[i37] * d40) + d38;
                                            }
                                            d39 = (d40 * dArr12[i37]) + d39;
                                            i35 = i36 + 1;
                                        }
                                        if (d38 != 0.0d) {
                                            EffectDef_a21.DeqBrqJkz(d38, dArr7);
                                            double d41 = dArr7[0];
                                            double d42 = dArr7[1];
                                            double d43 = (d2 * d41) - (d * d42);
                                            d = (d2 * d42) + (d * d41);
                                            d2 = d43;
                                        }
                                        if (d39 != 0.0d) {
                                            double floor = Math.floor((d39 / 0.6931471805599453d) + 0.5d);
                                            double d44 = d39 - (floor * 0.6931471805599453d);
                                            double d45 = (((((((((((((((((((((((((d44 / 13.0d) + 1.0d) * (d44 / 12.0d)) + 1.0d) * (d44 / 11.0d)) + 1.0d) * (d44 / 10.0d)) + 1.0d) * (d44 / 9.0d)) + 1.0d) * (d44 / 8.0d)) + 1.0d) * (d44 / 7.0d)) + 1.0d) * (d44 / 6.0d)) + 1.0d) * (d44 / 5.0d)) + 1.0d) * (d44 / 4.0d)) + 1.0d) * (d44 / 3.0d)) + 1.0d) * (d44 / 2.0d)) + 1.0d) * d44) + 1.0d;
                                            int i38 = (int) floor;
                                            while (i38 > 0) {
                                                d45 *= 2.0d;
                                                i38--;
                                            }
                                            while (i38 < 0) {
                                                d45 *= 0.5d;
                                                i38++;
                                            }
                                            d4 = d;
                                            d3 = d45;
                                            int i39 = iArr[i27];
                                            int i40 = iArr[i28];
                                            int i41 = iArr[i29];
                                            int i42 = i39 * 2;
                                            double[] dArr23 = dArr7;
                                            double d46 = fArr3[i42];
                                            double d47 = fArr3[i42 + 1];
                                            int i43 = i40 * 2;
                                            double d48 = fArr3[i43];
                                            double d49 = fArr3[i43 + 1];
                                            int i44 = i41 * 2;
                                            double UI_d50 = fArr3[i44];
                                            double d51 = fArr3[i44 + 1];
                                            double MediaCodec_d52 = d48 - d46;
                                            double d53 = d49 - d47;
                                            double f6rOkeW = lwH0w.f6rOkeW(d4, d53, d2 * MediaCodec_d52, d3);
                                            double d54 = ((d53 * d2) + (MediaCodec_d52 * d4)) * d3;
                                            dArr19[i28] = dArr19[i28] + f6rOkeW;
                                            dArr20[i28] = dArr20[i28] + d54;
                                            dArr19[i27] = dArr19[i27] - f6rOkeW;
                                            dArr20[i27] = dArr20[i27] - d54;
                                            double d55 = UI_d50 - d48;
                                            double d56 = d51 - d49;
                                            double f6rOkeW2 = lwH0w.f6rOkeW(d4, d56, d2 * d55, d3);
                                            double d57 = ((d56 * d2) + (d55 * d4)) * d3;
                                            dArr19[i29] = dArr19[i29] + f6rOkeW2;
                                            dArr20[i29] = dArr20[i29] + d57;
                                            dArr19[i28] = dArr19[i28] - f6rOkeW2;
                                            dArr20[i28] = dArr20[i28] - d57;
                                            double d58 = d46 - UI_d50;
                                            double d59 = d47 - d51;
                                            double f6rOkeW3 = lwH0w.f6rOkeW(d4, d59, d2 * d58, d3);
                                            double UI_d60 = ((d2 * d59) + (d4 * d58)) * d3;
                                            dArr19[i27] = dArr19[i27] + f6rOkeW3;
                                            dArr20[i27] = dArr20[i27] + UI_d60;
                                            dArr19[i29] = dArr19[i29] - f6rOkeW3;
                                            dArr20[i29] = dArr20[i29] - UI_d60;
                                            i25++;
                                            dArr7 = dArr23;
                                            length5 = i4;
                                            dArr18 = dArr22;
                                            i3 = i34;
                                            length4 = length4;
                                        }
                                    }
                                    d3 = 1.0d;
                                    d4 = d;
                                    int i392 = iArr[i27];
                                    int i402 = iArr[i28];
                                    int i412 = iArr[i29];
                                    int i422 = i392 * 2;
                                    double[] dArr232 = dArr7;
                                    double d462 = fArr3[i422];
                                    double d472 = fArr3[i422 + 1];
                                    int i432 = i402 * 2;
                                    double d482 = fArr3[i432];
                                    double d492 = fArr3[i432 + 1];
                                    int i442 = i412 * 2;
                                    double d502 = fArr3[i442];
                                    double d512 = fArr3[i442 + 1];
                                    double d522 = d482 - d462;
                                    double d532 = d492 - d472;
                                    double f6rOkeW4 = lwH0w.f6rOkeW(d4, d532, d2 * d522, d3);
                                    double d542 = ((d532 * d2) + (d522 * d4)) * d3;
                                    dArr19[i28] = dArr19[i28] + f6rOkeW4;
                                    dArr20[i28] = dArr20[i28] + d542;
                                    dArr19[i27] = dArr19[i27] - f6rOkeW4;
                                    dArr20[i27] = dArr20[i27] - d542;
                                    double d552 = d502 - d482;
                                    double d562 = d512 - d492;
                                    double f6rOkeW22 = lwH0w.f6rOkeW(d4, d562, d2 * d552, d3);
                                    double d572 = ((d562 * d2) + (d552 * d4)) * d3;
                                    dArr19[i29] = dArr19[i29] + f6rOkeW22;
                                    dArr20[i29] = dArr20[i29] + d572;
                                    dArr19[i28] = dArr19[i28] - f6rOkeW22;
                                    dArr20[i28] = dArr20[i28] - d572;
                                    double d582 = d462 - d502;
                                    double d592 = d472 - d512;
                                    double f6rOkeW32 = lwH0w.f6rOkeW(d4, d592, d2 * d582, d3);
                                    double d602 = ((d2 * d592) + (d4 * d582)) * d3;
                                    dArr19[i27] = dArr19[i27] + f6rOkeW32;
                                    dArr20[i27] = dArr20[i27] + d602;
                                    dArr19[i29] = dArr19[i29] - f6rOkeW32;
                                    dArr20[i29] = dArr20[i29] - d602;
                                    i25++;
                                    dArr7 = dArr232;
                                    length5 = i4;
                                    dArr18 = dArr22;
                                    i3 = i34;
                                    length4 = length4;
                                }
                            } else {
                                i4 = length5;
                            }
                            d = 0.0d;
                            d2 = 1.0d;
                            double[] dArr222 = dArr18;
                            int i342 = i3;
                            if (z5) {
                            }
                            d3 = 1.0d;
                            d4 = d;
                            int i3922 = iArr[i27];
                            int i4022 = iArr[i28];
                            int i4122 = iArr[i29];
                            int i4222 = i3922 * 2;
                            double[] dArr2322 = dArr7;
                            double d4622 = fArr3[i4222];
                            double d4722 = fArr3[i4222 + 1];
                            int i4322 = i4022 * 2;
                            double d4822 = fArr3[i4322];
                            double d4922 = fArr3[i4322 + 1];
                            int i4422 = i4122 * 2;
                            double d5022 = fArr3[i4422];
                            double d5122 = fArr3[i4422 + 1];
                            double d5222 = d4822 - d4622;
                            double d5322 = d4922 - d4722;
                            double f6rOkeW42 = lwH0w.f6rOkeW(d4, d5322, d2 * d5222, d3);
                            double d5422 = ((d5322 * d2) + (d5222 * d4)) * d3;
                            dArr19[i28] = dArr19[i28] + f6rOkeW42;
                            dArr20[i28] = dArr20[i28] + d5422;
                            dArr19[i27] = dArr19[i27] - f6rOkeW42;
                            dArr20[i27] = dArr20[i27] - d5422;
                            double d5522 = d5022 - d4822;
                            double d5622 = d5122 - d4922;
                            double f6rOkeW222 = lwH0w.f6rOkeW(d4, d5622, d2 * d5522, d3);
                            double d5722 = ((d5622 * d2) + (d5522 * d4)) * d3;
                            dArr19[i29] = dArr19[i29] + f6rOkeW222;
                            dArr20[i29] = dArr20[i29] + d5722;
                            dArr19[i28] = dArr19[i28] - f6rOkeW222;
                            dArr20[i28] = dArr20[i28] - d5722;
                            double d5822 = d4622 - d5022;
                            double d5922 = d4722 - d5122;
                            double f6rOkeW322 = lwH0w.f6rOkeW(d4, d5922, d2 * d5822, d3);
                            double d6022 = ((d2 * d5922) + (d4 * d5822)) * d3;
                            dArr19[i27] = dArr19[i27] + f6rOkeW322;
                            dArr20[i27] = dArr20[i27] + d6022;
                            dArr19[i29] = dArr19[i29] - f6rOkeW322;
                            dArr20[i29] = dArr20[i29] - d6022;
                            i25++;
                            dArr7 = dArr2322;
                            length5 = i4;
                            dArr18 = dArr222;
                            i3 = i342;
                            length4 = length4;
                        }
                        dArr2 = dArr7;
                        int i45 = 0;
                        while (i45 < i3) {
                            f6rOkeW(wJW4q, i45, dArr5, senvlki);
                            int i46 = 0;
                            while (i46 < 3) {
                                int i47 = (i45 * 3) + i46;
                                int i48 = iArr2[i47];
                                double d61 = dArr3[i47] * d12;
                                double[] dArr24 = dArr19;
                                dArr24[i48] = (senvlki.HFMOOd6dn * d61) + dArr19[i48];
                                dArr20[i48] = (d61 * senvlki.pCMOplmOO) + dArr20[i48];
                                i46++;
                                dArr19 = dArr24;
                                i45 = i45;
                            }
                            i45++;
                            dArr5 = dArr;
                        }
                        Graphics_o35Jb o35jb4 = o35jb;
                        o35jb4.JDp16(dArr19, dArr16, dArr17);
                        o35jb4.JDp16(dArr20, dArr15, dArr17);
                        for (int i49 = 0; i49 < length2; i49++) {
                            int i50 = iArr[i49] * 2;
                            fArr[i50] = (float) dArr16[i49];
                            fArr[i50 + 1] = (float) dArr15[i49];
                        }
                    }
                } else {
                    dArr2 = dArr7;
                    i = size2;
                    i2 = i11;
                    double d62 = 0.0d;
                    double d63 = 0.0d;
                    int DataModel_i51 = 0;
                    for (int UI_i52 = 0; UI_i52 < length3; UI_i52++) {
                        int i53 = iArr4[UI_i52];
                        if (i53 >= 0) {
                            int i54 = i53 * 2;
                            double d64 = dArr[i54] + wJW4q.AAWjF6fH[UI_i52];
                            double d65 = dArr[i54 + 1] + wJW4q.QVd7WzeM[UI_i52];
                            if (Math.abs(d64) <= Double.MAX_VALUE && Math.abs(d65) <= Double.MAX_VALUE) {
                                d62 += d64 - wJW4q.pCMOplmOO[UI_i52];
                                d63 += d65 - wJW4q.ADIKda[UI_i52];
                                DataModel_i51++;
                            }
                        }
                    }
                    if (DataModel_i51 != 0) {
                        double d66 = DataModel_i51;
                        double d67 = d62 / d66;
                        double d68 = d63 / d66;
                        for (int i55 : iArr) {
                            int i56 = i55 * 2;
                            fArr[i56] = (float) (fArr3[i56] + d67);
                            fArr[i56 + 1] = (float) (fArr3[r1] + d68);
                        }
                    }
                }
                size2 = i;
                dArr5 = dArr;
                arrayList2 = arrayList3;
                dArr6 = dArr12;
                dArr8 = dArr13;
                utsfayc2 = utsfayc;
                i10 = i2;
                dArr7 = dArr2;
            } else {
                dArr2 = dArr7;
                utsfayc = utsfayc2;
            }
            i = size2;
            i2 = i11;
            size2 = i;
            dArr5 = dArr;
            arrayList2 = arrayList3;
            dArr6 = dArr12;
            dArr8 = dArr13;
            utsfayc2 = utsfayc;
            i10 = i2;
            dArr7 = dArr2;
        }
    }
}
