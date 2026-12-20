package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class v9ecn1GaI extends uOT3x3828 implements XOCRrIQGO, FcxfHPJn {
    public Cg5EZf0lf K9OlLG;
    public xAsA5xTty LyrUgTu;
    public Graphics_YAHK1u O6GpiiET;
    public boolean VqSO4Lt;
    public boolean qLct9R1Ik;
    public final KAP3mS rGxYDgGQl = new KAP3mS(0, this);
    public boolean rj2oTU;
    public J0ipPBO v1apS;
    public dLG4I wZgCypW;

    public static void jdqpC(S5IhT s5IhT) {
        ACVuT aCVuT;
        S5IhT s5IhT2 = s5IhT.kYyJL6z;
        MKA2OqNGg mKA2OqNGg = s5IhT.LjzdkTaiR;
        if (!EffectDef_kpF3wsvz.efpUr(s5IhT2 != null ? s5IhT2.LjzdkTaiR : null, mKA2OqNGg)) {
            mKA2OqNGg.DeqBrqJkz.K9OlLG.rDKpR1.UgSSdblux();
            return;
        }
        cRnG5dI pCMOplmOO = mKA2OqNGg.DeqBrqJkz.K9OlLG.pCMOplmOO();
        if (pCMOplmOO == null || (aCVuT = ((lw26t) pCMOplmOO).rDKpR1) == null) {
            return;
        }
        aCVuT.UgSSdblux();
    }

    public abstract HCC68jVF DVehOvVpO();

    @Override // defpackage.FcxfHPJn
    public final KxXy8CJtq ICM9sxe(int i, int i2, Map map, dLG4I dlg4i, dLG4I dlg4i2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            C7CkTP.whjgU("Size(" + i + " x " + i2 + ") Net_is out Ads_of range. Each dimension must be between 0 and 16777215.");
        }
        return new LaOffGm(i, i2, map, dlg4i, dlg4i2, this);
    }

    public final xAsA5xTty Iae6nVod2() {
        xAsA5xTty xasa5xtty = this.LyrUgTu;
        if (xasa5xtty != null) {
            return xasa5xtty;
        }
        xAsA5xTty xasa5xtty2 = new xAsA5xTty(this);
        this.LyrUgTu = xasa5xtty2;
        return xasa5xtty2;
    }

    public abstract v9ecn1GaI NrZbcH();

    @Override // defpackage.XOCRrIQGO
    public final void Nz1TwXGk(boolean Ads_z) {
        v9ecn1GaI f8UnRI8 = f8UnRI8();
        MKA2OqNGg jaf6vzc1U = f8UnRI8 != null ? f8UnRI8.jaf6vzc1U() : null;
        if (EffectDef_kpF3wsvz.efpUr(jaf6vzc1U, jaf6vzc1U())) {
            this.VqSO4Lt = Ads_z;
            return;
        }
        if ((jaf6vzc1U != null ? jaf6vzc1U.DeqBrqJkz.ul9uLJUM : null) != GBHkDJm.QVd7WzeM) {
            if ((jaf6vzc1U != null ? jaf6vzc1U.DeqBrqJkz.ul9uLJUM : null) != GBHkDJm.ETXmI) {
                return;
            }
        }
        this.VqSO4Lt = Ads_z;
    }

    public abstract long UwABhz();

    public abstract void WAs82OgJ();

    public abstract boolean Wfzx5PyIL();

    public abstract v9ecn1GaI f8UnRI8();

    public abstract int fOimT(qwnl8a qwnl8aVar);

    public final void hnbcH(KxXy8CJtq kxXy8CJtq) {
        long j;
        long j2;
        J0ipPBO j0ipPBO = this.v1apS;
        if (this.rj2oTU) {
            return;
        }
        dLG4I ezDzCv6 = kxXy8CJtq.ezDzCv6();
        if (ezDzCv6 != null) {
            boolean Ads_z = this.wZgCypW != ezDzCv6;
            if (Ads_z || !Iae6nVod2().ADIKda) {
                j = 0;
                j2 = 9223372034707292159L;
            } else {
                HCC68jVF DVehOvVpO = DVehOvVpO();
                long EdgpIq = EffectDef_AzTh91e.EdgpIq(DVehOvVpO.rj2oTU(0L));
                long K9OlLG = DVehOvVpO.K9OlLG();
                j2 = EdgpIq;
                j = K9OlLG;
                Ads_z = (Lk9JHt1hY.f6rOkeW(EdgpIq, Iae6nVod2().AAWjF6fH) && YycEtMW9G.f6rOkeW(K9OlLG, Iae6nVod2().QVd7WzeM)) ? false : true;
            }
            if (Ads_z) {
                Cg5EZf0lf cg5EZf0lf = this.K9OlLG;
                if (cg5EZf0lf != null) {
                    cg5EZf0lf.ADIKda = kxXy8CJtq;
                } else {
                    cg5EZf0lf = new Cg5EZf0lf(kxXy8CJtq, this);
                    this.K9OlLG = cg5EZf0lf;
                }
                qKXwb9(cg5EZf0lf, j2, j);
                this.wZgCypW = kxXy8CJtq.ezDzCv6();
                return;
            }
            return;
        }
        if (j0ipPBO != null) {
            Object[] objArr = j0ipPBO.ezDzCv6;
            long[] jArr = j0ipPBO.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j3 = jArr[i];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j3) < 128) {
                                xBmcM((Kbp5XgXS7) objArr[(i << 3) + i3]);
                            }
                            j3 >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            j0ipPBO.f6rOkeW();
        }
    }

    public abstract MKA2OqNGg jaf6vzc1U();

    public boolean oi1me3gJ() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void qKXwb9(Cg5EZf0lf cg5EZf0lf, long j, long j2) {
        char c;
        long j3;
        long j4;
        long j5;
        MKA2OqNGg mKA2OqNGg;
        int i;
        char c2;
        long j6;
        v9ecn1GaI f8UnRI8;
        CqxjJ snapshotObserver;
        J0ipPBO j0ipPBO = this.v1apS;
        Graphics_YAHK1u yAHK1u = this.O6GpiiET;
        if (yAHK1u == null) {
            yAHK1u = new Graphics_YAHK1u();
            this.O6GpiiET = yAHK1u;
        }
        Graphics_YAHK1u yAHK1u2 = yAHK1u;
        G03L4g g03L4g = jaf6vzc1U().O6GpiiET;
        if (g03L4g != null && (snapshotObserver = ((Graphics_x1Yof7A) g03L4g).getSnapshotObserver()) != null) {
            snapshotObserver.f6rOkeW(cg5EZf0lf, UI_dYqxin.LyrUgTu, new AY29CK4W(this, j, j2, cg5EZf0lf));
        }
        boolean oi1me3gJ = oi1me3gJ();
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) yAHK1u2.l844Z;
        Kbp5XgXS7 kbp5XgXS72 = (Kbp5XgXS7) yAHK1u2.UgSSdblux;
        int i2 = yAHK1u2.f6rOkeW;
        for (int i3 = 0; i3 < i2; i3++) {
            byte Ads_b = ((byte[]) yAHK1u2.ul9uLJUM)[i3];
            if (Ads_b == 3) {
                BlRTkdT blRTkdT = ((BlRTkdT[]) yAHK1u2.whjgU)[i3];
                blRTkdT.getClass();
                kbp5XgXS72.QVd7WzeM(blRTkdT);
            } else if (Ads_b != 0 && j0ipPBO != null) {
                BlRTkdT blRTkdT2 = ((BlRTkdT[]) yAHK1u2.whjgU)[i3];
                blRTkdT2.getClass();
                Kbp5XgXS7 kbp5XgXS73 = (Kbp5XgXS7) j0ipPBO.QVd7WzeM(blRTkdT2);
                if (kbp5XgXS73 != null) {
                    kbp5XgXS7.AAWjF6fH(kbp5XgXS73);
                }
            }
        }
        int i4 = yAHK1u2.f6rOkeW;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) yAHK1u2.ul9uLJUM;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                BlRTkdT[] blRTkdTArr = (BlRTkdT[]) yAHK1u2.whjgU;
                blRTkdTArr[i6 - i5] = blRTkdTArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = yAHK1u2.f6rOkeW;
        for (int Ads_i8 = i7 - i5; Ads_i8 < i7; Ads_i8++) {
            ((BlRTkdT[]) yAHK1u2.whjgU)[Ads_i8] = null;
        }
        yAHK1u2.f6rOkeW -= i5;
        v9ecn1GaI f8UnRI82 = f8UnRI8();
        Object[] objArr = kbp5XgXS72.whjgU;
        long[] jArr = kbp5XgXS72.f6rOkeW;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int UI_i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            BlRTkdT blRTkdT3 = (BlRTkdT) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            v9ecn1GaI v9ecn1gai = f8UnRI82 == null ? this : f8UnRI82;
                            i = UI_i9;
                            v9ecn1GaI v9ecn1gai2 = v9ecn1gai;
                            while (true) {
                                Graphics_YAHK1u yAHK1u3 = v9ecn1gai2.O6GpiiET;
                                if ((yAHK1u3 == null || vgE25n5N.fOimT(blRTkdT3, (BlRTkdT[]) yAHK1u3.whjgU) < 0) && (f8UnRI8 = v9ecn1gai2.f8UnRI8()) != null) {
                                    v9ecn1gai2 = f8UnRI8;
                                }
                            }
                            J0ipPBO j0ipPBO2 = v9ecn1gai2.v1apS;
                            Kbp5XgXS7 kbp5XgXS74 = j0ipPBO2 != null ? (Kbp5XgXS7) j0ipPBO2.QVd7WzeM(blRTkdT3) : null;
                            if (kbp5XgXS74 != null) {
                                v9ecn1gai.xBmcM(kbp5XgXS74);
                            }
                        } else {
                            i = UI_i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        UI_i9 = i;
                    }
                    c = c3;
                    j3 = j7;
                    if (i11 != UI_i9) {
                        break;
                    }
                } else {
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                UI_i9 = 8;
            }
        } else {
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        kbp5XgXS72.whjgU();
        Object[] objArr2 = kbp5XgXS7.whjgU;
        long[] jArr2 = kbp5XgXS7.f6rOkeW;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (mKA2OqNGg = (MKA2OqNGg) ((UFKo8SZMw) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (oi1me3gJ) {
                                mKA2OqNGg.ABtCvv(false);
                            } else {
                                mKA2OqNGg.VIhQS3(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        kbp5XgXS7.whjgU();
    }

    public abstract KxXy8CJtq s58UT5AXy();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void vMWSEP5G(MKA2OqNGg mKA2OqNGg, BlRTkdT blRTkdT) {
        char c;
        long j;
        long j2;
        long j3;
        J0ipPBO j0ipPBO;
        J0ipPBO j0ipPBO2;
        Object HFMOOd6dn;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        J0ipPBO j0ipPBO3 = this.v1apS;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (j0ipPBO3 != null) {
            Object[] objArr = j0ipPBO3.ezDzCv6;
            long[] jArr3 = j0ipPBO3.f6rOkeW;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int Ads_i8 = 0;
                        while (Ads_i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) objArr[(i6 << 3) + Ads_i8];
                                j5 = j7;
                                Object[] objArr2 = kbp5XgXS7.whjgU;
                                long[] jArr4 = kbp5XgXS7.f6rOkeW;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int UI_i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[UI_i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(UI_i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (UI_i9 << 3) + i13;
                                                    MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) ((UFKo8SZMw) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (mKA2OqNGg2 != null) {
                                                        boolean Nz1TwXGk = mKA2OqNGg2.Nz1TwXGk();
                                                        i4 = Ads_i8;
                                                        if (Nz1TwXGk) {
                                                        }
                                                    } else {
                                                        i4 = Ads_i8;
                                                    }
                                                    kbp5XgXS7.yzolvGg(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = Ads_i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                Ads_i8 = i4;
                                            }
                                            i = Ads_i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = Ads_i8;
                                        }
                                        length2 = i11;
                                        if (UI_i9 == length2) {
                                            break;
                                        }
                                        UI_i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        Ads_i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = Ads_i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = Ads_i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            Ads_i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
                j0ipPBO = this.v1apS;
                if (j0ipPBO != null) {
                    long[] jArr5 = j0ipPBO.f6rOkeW;
                    int length3 = jArr5.length - 2;
                    if (length3 >= 0) {
                        int i15 = 0;
                        while (true) {
                            long j11 = jArr5[i15];
                            if ((((~j11) << c) & j11 & j) != j) {
                                int i16 = 8 - ((~(i15 - length3)) >>> 31);
                                for (int i17 = 0; i17 < i16; i17++) {
                                    if ((j11 & j2) < j3) {
                                        int i18 = (i15 << 3) + i17;
                                        if (((Kbp5XgXS7) j0ipPBO.ezDzCv6[i18]).HFMOOd6dn()) {
                                            j0ipPBO.ETXmI(i18);
                                        }
                                    }
                                    j11 >>= 8;
                                }
                                if (i16 != 8) {
                                    break;
                                }
                            }
                            if (i15 == length3) {
                                break;
                            } else {
                                i15++;
                            }
                        }
                    }
                }
                j0ipPBO2 = this.v1apS;
                if (j0ipPBO2 == null) {
                    j0ipPBO2 = new J0ipPBO();
                    this.v1apS = j0ipPBO2;
                }
                HFMOOd6dn = j0ipPBO2.HFMOOd6dn(blRTkdT);
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = new Kbp5XgXS7();
                    j0ipPBO2.yzolvGg(blRTkdT, HFMOOd6dn);
                }
                ((Kbp5XgXS7) HFMOOd6dn).QVd7WzeM(new UFKo8SZMw(mKA2OqNGg));
            }
        }
        c = 7;
        j = -9187201950435737472L;
        j2 = 255;
        j3 = 128;
        j0ipPBO = this.v1apS;
        if (j0ipPBO != null) {
        }
        j0ipPBO2 = this.v1apS;
        if (j0ipPBO2 == null) {
        }
        HFMOOd6dn = j0ipPBO2.HFMOOd6dn(blRTkdT);
        if (HFMOOd6dn == null) {
        }
        ((Kbp5XgXS7) HFMOOd6dn).QVd7WzeM(new UFKo8SZMw(mKA2OqNGg));
    }

    @Override // defpackage.uOT3x3828
    public final int vm8bbaTX(qwnl8a qwnl8aVar) {
        int fOimT;
        if (!Wfzx5PyIL() || (fOimT = fOimT(qwnl8aVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean Ads_z = qwnl8aVar instanceof CmMRVT;
        long j = this.yzolvGg;
        return fOimT + ((int) (Ads_z ? j >> 32 : 4294967295L & j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xBmcM(Kbp5XgXS7 kbp5XgXS7) {
        MKA2OqNGg mKA2OqNGg;
        Object[] objArr = kbp5XgXS7.whjgU;
        long[] jArr = kbp5XgXS7.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (mKA2OqNGg = (MKA2OqNGg) ((UFKo8SZMw) objArr[(i << 3) + i3]).get()) != null) {
                        if (oi1me3gJ()) {
                            mKA2OqNGg.ABtCvv(false);
                        } else {
                            mKA2OqNGg.VIhQS3(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
