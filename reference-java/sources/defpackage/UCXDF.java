package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class UCXDF {
    public final BC2Y2x AAWjF6fH;
    public final UI_XLz1l ADIKda;
    public yXJDR7 HFMOOd6dn;
    public boolean UgSSdblux;
    public final V4v3QFHZ ezDzCv6;
    public final WorkMgr_w0 f6rOkeW;
    public boolean l844Z;
    public long pCMOplmOO;
    public boolean ul9uLJUM;
    public final w55HYw6G whjgU;

    public UCXDF() {
        WorkMgr_w0 w0Var = new WorkMgr_w0((char) 0, 12);
        w0Var.QVd7WzeM = new long[192];
        w0Var.ETXmI = new long[192];
        this.f6rOkeW = w0Var;
        this.whjgU = new w55HYw6G();
        this.ezDzCv6 = new V4v3QFHZ();
        this.pCMOplmOO = -1L;
        this.ADIKda = new UI_XLz1l(16, this);
        this.AAWjF6fH = new BC2Y2x();
    }

    public static void ADIKda(MKA2OqNGg mKA2OqNGg) {
        long j;
        S5IhT s5IhT = (S5IhT) mKA2OqNGg.HyZdy.yzolvGg;
        long f6rOkeW = f6rOkeW(s5IhT, 0L);
        long j2 = 9223372034707292159L;
        if (!PoseTrack_WFQv2VwP.ADIKda(f6rOkeW)) {
            mKA2OqNGg.QVd7WzeM = 9223372034707292159L;
            return;
        }
        long ezDzCv6 = Lk9JHt1hY.ezDzCv6(f6rOkeW, s5IhT.j8bBm6Bc);
        MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
        if (O6GpiiET != null) {
            if (!PoseTrack_WFQv2VwP.ADIKda(O6GpiiET.QVd7WzeM)) {
                ADIKda(O6GpiiET);
            }
            long j3 = O6GpiiET.QVd7WzeM;
            if (PoseTrack_WFQv2VwP.ADIKda(j3)) {
                if (O6GpiiET.LyrUgTu) {
                    j = pCMOplmOO(O6GpiiET);
                    O6GpiiET.yzolvGg = j;
                    O6GpiiET.LyrUgTu = false;
                } else {
                    j = O6GpiiET.yzolvGg;
                }
                if (PoseTrack_WFQv2VwP.ADIKda(j)) {
                    j2 = Lk9JHt1hY.ezDzCv6(Lk9JHt1hY.ezDzCv6(j3, j), ezDzCv6);
                }
            }
        } else {
            j2 = ezDzCv6;
        }
        mKA2OqNGg.QVd7WzeM = j2;
    }

    public static long f6rOkeW(S5IhT s5IhT, long j) {
        float[] whjgU;
        int pCMOplmOO;
        BRiN4vv bRiN4vv = s5IhT.udFZ2CUi;
        if (bRiN4vv == null || (pCMOplmOO = PoseTrack_WFQv2VwP.pCMOplmOO((whjgU = ((c4e4WJvLo) bRiN4vv).whjgU()))) == 3) {
            return j;
        }
        if ((pCMOplmOO & 2) == 0) {
            return 9223372034707292159L;
        }
        return EffectDef_AzTh91e.EdgpIq(NpRM5k.whjgU((Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32), whjgU));
    }

    public static long pCMOplmOO(MKA2OqNGg mKA2OqNGg) {
        wCoRN wcorn = mKA2OqNGg.HyZdy;
        S5IhT s5IhT = (S5IhT) wcorn.yzolvGg;
        long j = 0;
        for (S5IhT s5IhT2 = (EK2o2) wcorn.ETXmI; s5IhT2 != null && s5IhT2 != s5IhT; s5IhT2 = s5IhT2.u7AVZt5) {
            long f6rOkeW = f6rOkeW(s5IhT2, j);
            if (Lk9JHt1hY.f6rOkeW(f6rOkeW, 9223372034707292159L)) {
                return 9223372034707292159L;
            }
            j = Lk9JHt1hY.ezDzCv6(f6rOkeW, s5IhT2.j8bBm6Bc);
        }
        return j;
    }

    public final void AAWjF6fH(MKA2OqNGg mKA2OqNGg) {
        int i = mKA2OqNGg.AAWjF6fH & 67108863;
        WorkMgr_w0 w0Var = this.f6rOkeW;
        long[] jArr = (long[]) w0Var.QVd7WzeM;
        int i2 = w0Var.AAWjF6fH;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            if ((((int) jArr[i4]) & 67108863) == i) {
                jArr[i3] = -1;
                jArr[i3 + 1] = -1;
                jArr[i4] = 2305843009213693951L;
                break;
            }
            i3 += 3;
        }
        this.ul9uLJUM = true;
        this.UgSSdblux = true;
    }

    public final void HFMOOd6dn(MKA2OqNGg mKA2OqNGg, boolean Ads_z) {
        long j;
        char c;
        int i;
        lw26t lw26tVar = mKA2OqNGg.DeqBrqJkz.K9OlLG;
        int WfEYtijf = lw26tVar.WfEYtijf();
        int CaRhJh1 = lw26tVar.CaRhJh1();
        long j2 = mKA2OqNGg.QVd7WzeM;
        long j3 = mKA2OqNGg.ETXmI;
        int i2 = (int) (j3 >> 32);
        int i3 = (int) (j3 & 4294967295L);
        ADIKda(mKA2OqNGg);
        long j4 = mKA2OqNGg.QVd7WzeM;
        if (!PoseTrack_WFQv2VwP.ADIKda(j4)) {
            ezDzCv6(mKA2OqNGg, Ads_z);
            return;
        }
        mKA2OqNGg.ETXmI = (CaRhJh1 & 4294967295L) | (WfEYtijf << 32);
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        int i6 = i4 + WfEYtijf;
        int i7 = i5 + CaRhJh1;
        if (!Ads_z && Lk9JHt1hY.f6rOkeW(j4, j2) && i2 == WfEYtijf && i3 == CaRhJh1) {
            return;
        }
        int Ads_i8 = mKA2OqNGg.AAWjF6fH;
        wCoRN wcorn = mKA2OqNGg.HyZdy;
        WorkMgr_w0 w0Var = this.f6rOkeW;
        if (!Ads_z) {
            int UI_i9 = Ads_i8 & 67108863;
            long[] jArr = (long[]) w0Var.QVd7WzeM;
            int i10 = w0Var.AAWjF6fH;
            int i11 = 0;
            while (i11 < jArr.length - 2 && i11 < i10) {
                int i12 = i11 + 2;
                int i13 = i11;
                long j5 = jArr[i12];
                if ((((int) j5) & 67108863) == UI_i9) {
                    long j6 = jArr[i13];
                    jArr[i13] = (i4 << 32) | (i5 & 4294967295L);
                    jArr[i13 + 1] = (i6 << 32) | (i7 & 4294967295L);
                    long j7 = 2305843009213693952L;
                    jArr[i12] = j5 | 2305843009213693952L;
                    if ((i4 - ((int) (j6 >> 32)) != 0) | (i5 - ((int) j6) != 0)) {
                        long j8 = -4503599560261633L;
                        char c2 = 26;
                        long[] jArr2 = (long[]) w0Var.QVd7WzeM;
                        long[] jArr3 = (long[]) w0Var.ETXmI;
                        jArr3[0] = (j5 & (-4503599560261633L)) | (((i13 + 3) & 67108863) << 26);
                        int i14 = 1;
                        while (i14 > 0) {
                            i14--;
                            long j9 = jArr3[i14];
                            int i15 = ((int) j9) & 67108863;
                            int i16 = ((int) (j9 >> c2)) & 67108863;
                            char c3 = 511;
                            int i17 = ((int) (j9 >> 52)) & 511;
                            int length = i17 == 511 ? jArr2.length : i17 + i16;
                            if (i16 < 0) {
                                break;
                            }
                            char c4 = c2;
                            while (i16 < jArr2.length - 2 && i16 < length) {
                                int i18 = i16 + 2;
                                long j10 = jArr2[i18];
                                long j11 = j8;
                                if ((((int) (j10 >> c4)) & 67108863) == i15) {
                                    long j12 = jArr2[i16];
                                    int i19 = i16 + 1;
                                    j = j7;
                                    long j13 = jArr2[i19];
                                    i = i16;
                                    jArr2[i] = ((((int) j12) + r10) & 4294967295L) | ((((int) (j12 >> 32)) + r7) << 32);
                                    jArr2[i19] = ((((int) j13) + r10) & 4294967295L) | ((((int) (j13 >> 32)) + r7) << 32);
                                    jArr2[i18] = j10 | j;
                                    c = 511;
                                    if ((((int) (j10 >> 52)) & 511) > 0) {
                                        jArr3[i14] = (j10 & j11) | (((i + 3) & 67108863) << c4);
                                        i14++;
                                    }
                                } else {
                                    j = j7;
                                    c = c3;
                                    i = i16;
                                }
                                i16 = i + 3;
                                c3 = c;
                                j8 = j11;
                                j7 = j;
                            }
                            c2 = c4;
                            j8 = j8;
                            j7 = j7;
                        }
                    }
                    this.ul9uLJUM = true;
                }
                i11 = i13 + 3;
            }
        }
        MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
        w0Var.kYyJL6z(Ads_i8, i4, i5, i6, i7, O6GpiiET != null ? O6GpiiET.AAWjF6fH : -1, wcorn.pCMOplmOO(1024), wcorn.pCMOplmOO(16));
        this.ul9uLJUM = true;
    }

    public final void QVd7WzeM() {
        yXJDR7 yxjdr7 = this.HFMOOd6dn;
        boolean Ads_z = yxjdr7 != null;
        long j = this.whjgU.whjgU;
        if (j >= 0 || !Ads_z) {
            if (this.pCMOplmOO == j && Ads_z) {
                return;
            }
            if (yxjdr7 != null) {
                Handler handler = PGdUAiT.f6rOkeW;
                PGdUAiT.f6rOkeW.removeCallbacks(yxjdr7);
            }
            Handler handler2 = PGdUAiT.f6rOkeW;
            long currentTimeMillis = System.currentTimeMillis();
            long max = Math.max(j, 16 + currentTimeMillis);
            this.pCMOplmOO = max;
            yXJDR7 yxjdr72 = new yXJDR7(0, this.ADIKda);
            PGdUAiT.f6rOkeW.postDelayed(yxjdr72, max - currentTimeMillis);
            this.HFMOOd6dn = yxjdr72;
        }
    }

    public final void UgSSdblux(MKA2OqNGg mKA2OqNGg) {
        long pCMOplmOO = pCMOplmOO(mKA2OqNGg);
        if (!PoseTrack_WFQv2VwP.ADIKda(pCMOplmOO)) {
            ul9uLJUM(mKA2OqNGg);
            return;
        }
        mKA2OqNGg.yzolvGg = pCMOplmOO;
        mKA2OqNGg.LyrUgTu = false;
        vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            HFMOOd6dn((MKA2OqNGg) objArr[i2], false);
        }
        l844Z(mKA2OqNGg);
    }

    public final void ezDzCv6(MKA2OqNGg mKA2OqNGg, boolean Ads_z) {
        char c;
        boolean z2;
        wCoRN wcorn = mKA2OqNGg.HyZdy;
        S5IhT s5IhT = (S5IhT) wcorn.yzolvGg;
        lw26t lw26tVar = mKA2OqNGg.DeqBrqJkz.K9OlLG;
        int WfEYtijf = lw26tVar.WfEYtijf();
        float CaRhJh1 = lw26tVar.CaRhJh1();
        BC2Y2x bC2Y2x = this.AAWjF6fH;
        bC2Y2x.whjgU = TimelineKeyframeEngine.ezDzCv6;
        bC2Y2x.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
        bC2Y2x.ul9uLJUM = WfEYtijf;
        bC2Y2x.l844Z = CaRhJh1;
        while (true) {
            c = ' ';
            if (s5IhT == null) {
                break;
            }
            BRiN4vv bRiN4vv = s5IhT.udFZ2CUi;
            if (bRiN4vv != null) {
                float[] whjgU = ((c4e4WJvLo) bRiN4vv).whjgU();
                if (!EffectDef_P7QN3tBz.YjE2wtb2(whjgU)) {
                    NpRM5k.ezDzCv6(whjgU, bC2Y2x);
                }
            }
            long j = s5IhT.j8bBm6Bc;
            long floatToRawIntBits = (Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L);
            float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits));
            bC2Y2x.whjgU += intBitsToFloat;
            bC2Y2x.ezDzCv6 += intBitsToFloat2;
            bC2Y2x.ul9uLJUM += intBitsToFloat;
            bC2Y2x.l844Z += intBitsToFloat2;
            s5IhT = s5IhT.u7AVZt5;
        }
        int i = (int) bC2Y2x.whjgU;
        int i2 = (int) bC2Y2x.ezDzCv6;
        int i3 = (int) bC2Y2x.ul9uLJUM;
        int i4 = (int) bC2Y2x.l844Z;
        int i5 = mKA2OqNGg.AAWjF6fH;
        WorkMgr_w0 w0Var = this.f6rOkeW;
        if (!Ads_z) {
            int i6 = i5 & 67108863;
            long[] jArr = (long[]) w0Var.QVd7WzeM;
            int i7 = w0Var.AAWjF6fH;
            int Ads_i8 = 0;
            while (Ads_i8 < jArr.length - 2 && Ads_i8 < i7) {
                int UI_i9 = Ads_i8 + 2;
                char c2 = c;
                WorkMgr_w0 w0Var2 = w0Var;
                long j2 = jArr[UI_i9];
                z2 = true;
                if ((((int) j2) & 67108863) == i6) {
                    jArr[Ads_i8] = (i << c2) | (i2 & 4294967295L);
                    jArr[Ads_i8 + 1] = (i3 << c2) | (i4 & 4294967295L);
                    jArr[UI_i9] = 2305843009213693952L | j2;
                    break;
                } else {
                    Ads_i8 += 3;
                    c = c2;
                    w0Var = w0Var2;
                }
            }
        }
        WorkMgr_w0 w0Var3 = w0Var;
        z2 = true;
        MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
        w0Var3.kYyJL6z(i5, i, i2, i3, i4, O6GpiiET != null ? O6GpiiET.AAWjF6fH : -1, wcorn.pCMOplmOO(1024), wcorn.pCMOplmOO(16));
        this.ul9uLJUM = z2;
    }

    public final void l844Z(MKA2OqNGg mKA2OqNGg) {
        this.ul9uLJUM = true;
        int i = mKA2OqNGg.AAWjF6fH & 67108863;
        WorkMgr_w0 w0Var = this.f6rOkeW;
        long[] jArr = (long[]) w0Var.QVd7WzeM;
        int i2 = w0Var.AAWjF6fH;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            long j = jArr[i4];
            if ((((int) j) & 67108863) == i) {
                jArr[i4] = 2305843009213693952L | j;
                break;
            }
            i3 += 3;
        }
        QVd7WzeM();
    }

    public final void ul9uLJUM(MKA2OqNGg mKA2OqNGg) {
        vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) objArr[i2];
            ezDzCv6(mKA2OqNGg2, false);
            ul9uLJUM(mKA2OqNGg2);
        }
    }

    public final void whjgU() {
        boolean Ads_z;
        long j;
        long j2;
        long j3;
        Handler handler = PGdUAiT.f6rOkeW;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.ul9uLJUM;
        boolean z3 = z2 || this.l844Z;
        WorkMgr_w0 w0Var = this.f6rOkeW;
        w55HYw6G w55hyw6g = this.whjgU;
        if (z2) {
            this.ul9uLJUM = false;
            V4v3QFHZ v4v3QFHZ = this.ezDzCv6;
            j = 128;
            Object[] objArr = v4v3QFHZ.f6rOkeW;
            int i = v4v3QFHZ.whjgU;
            for (int i2 = 0; i2 < i; i2++) {
                ((OeH2scV0n) objArr[i2]).f6rOkeW();
            }
            long[] jArr = (long[]) w0Var.QVd7WzeM;
            int i3 = w0Var.AAWjF6fH;
            j2 = 255;
            for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
                long j4 = jArr[i4 + 2];
                if ((((int) (j4 >> 61)) & 1) != 0) {
                    long j5 = jArr[i4];
                    long j6 = jArr[i4 + 1];
                    if (w55hyw6g.f6rOkeW.whjgU(((int) j4) & 67108863) != null) {
                        Analytics_hLre3N.K9OlLG();
                        return;
                    }
                }
            }
            j3 = -9187201950435737472L;
            Gd97N gd97N = w55hyw6g.f6rOkeW;
            Object[] objArr2 = gd97N.ezDzCv6;
            long[] jArr2 = gd97N.f6rOkeW;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j7 = jArr2[i5];
                    Ads_z = z3;
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((j7 & 255) < 128 && objArr2[(i5 << 3) + i7] != null) {
                                Analytics_hLre3N.K9OlLG();
                                return;
                            }
                            j7 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        }
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    z3 = Ads_z;
                }
            } else {
                Ads_z = z3;
            }
            long[] jArr3 = (long[]) w0Var.QVd7WzeM;
            int Ads_i8 = w0Var.AAWjF6fH;
            for (int UI_i9 = 0; UI_i9 < jArr3.length - 2 && UI_i9 < Ads_i8; UI_i9 += 3) {
                int i10 = UI_i9 + 2;
                jArr3[i10] = jArr3[i10] & (-2305843009213693953L);
            }
        } else {
            Ads_z = z3;
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
        }
        if (this.l844Z) {
            this.l844Z = false;
            Gd97N gd97N2 = w55hyw6g.f6rOkeW;
            Object[] objArr3 = gd97N2.ezDzCv6;
            long[] jArr4 = gd97N2.f6rOkeW;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i11 = 0;
                while (true) {
                    long j8 = jArr4[i11];
                    if ((((~j8) << 7) & j8 & j3) != j3) {
                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((j8 & j2) < j && objArr3[(i11 << 3) + i13] != null) {
                                Analytics_hLre3N.K9OlLG();
                                return;
                            }
                            j8 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        }
                    }
                    if (i11 == length2) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        if (Ads_z) {
            w55hyw6g.getClass();
        }
        if (this.UgSSdblux) {
            this.UgSSdblux = false;
            long[] jArr5 = (long[]) w0Var.QVd7WzeM;
            int i14 = w0Var.AAWjF6fH;
            long[] jArr6 = (long[]) w0Var.ETXmI;
            int i15 = 0;
            for (int i16 = 0; i16 < jArr5.length - 2 && i15 < jArr6.length - 2 && i16 < i14; i16 += 3) {
                int i17 = i16 + 2;
                if (jArr5[i17] != 2305843009213693951L) {
                    jArr6[i15] = jArr5[i16];
                    jArr6[i15 + 1] = jArr5[i16 + 1];
                    jArr6[i15 + 2] = jArr5[i17];
                    i15 += 3;
                }
            }
            w0Var.AAWjF6fH = i15;
            w0Var.QVd7WzeM = jArr6;
            w0Var.ETXmI = jArr5;
        }
        if (w55hyw6g.whjgU <= currentTimeMillis) {
            Gd97N gd97N3 = w55hyw6g.f6rOkeW;
            Object[] objArr4 = gd97N3.ezDzCv6;
            long[] jArr7 = gd97N3.f6rOkeW;
            int length3 = jArr7.length - 2;
            if (length3 >= 0) {
                int i18 = 0;
                while (true) {
                    long j9 = jArr7[i18];
                    if ((((~j9) << 7) & j9 & j3) != j3) {
                        int i19 = 8 - ((~(i18 - length3)) >>> 31);
                        for (int i20 = 0; i20 < i19; i20++) {
                            if ((j9 & j2) < j && objArr4[(i18 << 3) + i20] != null) {
                                Analytics_hLre3N.K9OlLG();
                                return;
                            }
                            j9 >>= 8;
                        }
                        if (i19 != 8) {
                            break;
                        }
                    }
                    if (i18 == length3) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            w55hyw6g.whjgU = -1L;
        }
        if (w55hyw6g.whjgU > 0) {
            QVd7WzeM();
        }
    }
}
