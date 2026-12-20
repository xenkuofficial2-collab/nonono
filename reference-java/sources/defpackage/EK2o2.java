package defpackage;

/* loaded from: classes.dex */
public final class EK2o2 extends S5IhT {
    public static final Graphics_o35Jb Je7HgT;
    public final ZIqgK A05T2PMh;
    public ZpL5Zt VIhQS3;

    static {
        Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
        int i = FLGa5.LyrUgTu;
        LyrUgTu.O6GpiiET(FLGa5.UgSSdblux);
        LyrUgTu.wG8XtF(1.0f);
        LyrUgTu.YjE2wtb2(1);
        Je7HgT = LyrUgTu;
    }

    public EK2o2(MKA2OqNGg mKA2OqNGg) {
        super(mKA2OqNGg);
        ZIqgK zIqgK = new ZIqgK();
        zIqgK.ETXmI = 0;
        this.A05T2PMh = zIqgK;
        zIqgK.K9OlLG = this;
        this.VIhQS3 = mKA2OqNGg.wZgCypW != null ? new ZpL5Zt(this) : null;
    }

    @Override // defpackage.udNi3OR
    public final int ABtCvv(int i) {
        MediaCodec_y40 rGxYDgGQl = this.LjzdkTaiR.rGxYDgGQl();
        BrWb7v QVd7WzeM = rGxYDgGQl.QVd7WzeM();
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) rGxYDgGQl.AAWjF6fH;
        return QVd7WzeM.ADIKda((S5IhT) mKA2OqNGg.HyZdy.yzolvGg, mKA2OqNGg.yzolvGg(), i);
    }

    @Override // defpackage.S5IhT
    public final void GzHHoVv() {
        if (this.VIhQS3 == null) {
            this.VIhQS3 = new ZpL5Zt(this);
        }
    }

    @Override // defpackage.uOT3x3828
    public final void IlzY9q(long j, float f, dLG4I dlg4i) {
        uvZhFkX(j, f, dlg4i);
        if (this.qLct9R1Ik) {
            return;
        }
        this.LjzdkTaiR.DeqBrqJkz.K9OlLG.DVehOvVpO();
    }

    @Override // defpackage.S5IhT
    public final WPeoRG VlVBNV4cW() {
        return this.A05T2PMh;
    }

    @Override // defpackage.udNi3OR
    public final int VqSO4Lt(int i) {
        MediaCodec_y40 rGxYDgGQl = this.LjzdkTaiR.rGxYDgGQl();
        BrWb7v QVd7WzeM = rGxYDgGQl.QVd7WzeM();
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) rGxYDgGQl.AAWjF6fH;
        return QVd7WzeM.l844Z((S5IhT) mKA2OqNGg.HyZdy.yzolvGg, mKA2OqNGg.yzolvGg(), i);
    }

    @Override // defpackage.udNi3OR
    public final uOT3x3828 efpUr(long j) {
        y5Wb1RRUB(j);
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        vu2EyTO nccOKIk2y = mKA2OqNGg.nccOKIk2y();
        Object[] objArr = nccOKIk2y.ADIKda;
        int i = nccOKIk2y.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            ((MKA2OqNGg) objArr[i2]).DeqBrqJkz.K9OlLG.rGxYDgGQl = RnlZs.QVd7WzeM;
        }
        pyd8GKq(mKA2OqNGg.wDcZsq.ul9uLJUM(this, mKA2OqNGg.yzolvGg(), j));
        Rp8Yo();
        return this;
    }

    @Override // defpackage.udNi3OR
    public final int ezDzCv6(int i) {
        MediaCodec_y40 rGxYDgGQl = this.LjzdkTaiR.rGxYDgGQl();
        BrWb7v QVd7WzeM = rGxYDgGQl.QVd7WzeM();
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) rGxYDgGQl.AAWjF6fH;
        return QVd7WzeM.HFMOOd6dn((S5IhT) mKA2OqNGg.HyZdy.yzolvGg, mKA2OqNGg.yzolvGg(), i);
    }

    @Override // defpackage.v9ecn1GaI
    public final int fOimT(qwnl8a qwnl8aVar) {
        ZpL5Zt zpL5Zt = this.VIhQS3;
        if (zpL5Zt != null) {
            return zpL5Zt.fOimT(qwnl8aVar);
        }
        lw26t lw26tVar = this.LjzdkTaiR.DeqBrqJkz.K9OlLG;
        ACVuT aCVuT = lw26tVar.rDKpR1;
        if (!lw26tVar.O6GpiiET) {
            if (lw26tVar.LyrUgTu.ul9uLJUM == GBHkDJm.ADIKda) {
                aCVuT.UgSSdblux = true;
                if (aCVuT.whjgU) {
                    lw26tVar.wDcZsq = true;
                    lw26tVar.JDp16 = true;
                }
            } else {
                aCVuT.HFMOOd6dn = true;
            }
        }
        lw26tVar.UgSSdblux().rj2oTU = true;
        lw26tVar.BeCsUfuE();
        lw26tVar.UgSSdblux().rj2oTU = false;
        Integer num = (Integer) aCVuT.ADIKda.get(qwnl8aVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.S5IhT
    public final void iOwM6EM(aj7olK aj7olk, OScF1WZ oScF1WZ) {
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        G03L4g f6rOkeW = IB3qeDb.f6rOkeW(mKA2OqNGg);
        vu2EyTO u7AVZt5 = mKA2OqNGg.u7AVZt5();
        Object[] objArr = u7AVZt5.ADIKda;
        int i = u7AVZt5.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) objArr[i2];
            if (mKA2OqNGg2.IexGxNR()) {
                mKA2OqNGg2.ADIKda(aj7olk, oScF1WZ);
            }
        }
        if (((Graphics_x1Yof7A) f6rOkeW).getShowLayoutBounds()) {
            long j = this.QVd7WzeM;
            aj7olk.qLct9R1Ik(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, Je7HgT);
        }
    }

    @Override // defpackage.udNi3OR
    public final int qLct9R1Ik(int i) {
        MediaCodec_y40 rGxYDgGQl = this.LjzdkTaiR.rGxYDgGQl();
        BrWb7v QVd7WzeM = rGxYDgGQl.QVd7WzeM();
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) rGxYDgGQl.AAWjF6fH;
        return QVd7WzeM.f6rOkeW((S5IhT) mKA2OqNGg.HyZdy.yzolvGg, mKA2OqNGg.yzolvGg(), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.S5IhT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void veVFw0SX(e7PLrfMc0 e7plrfmc0, long j, G0TDE g0tde, int i, boolean Ads_z) {
        int i2;
        boolean z2;
        boolean z3;
        boolean Ads_z4;
        long j2 = j;
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        e7PLrfMc0 e7plrfmc02 = e7plrfmc0;
        if (e7plrfmc02.K9OlLG(mKA2OqNGg)) {
            if (sUIDbO(j2)) {
                i2 = i;
                z2 = Ads_z;
                z3 = true;
            } else {
                i2 = i;
                if (i2 == 1 && (Float.floatToRawIntBits(SVzd8(j2, i7GiwZz())) & Integer.MAX_VALUE) < 2139095040) {
                    z3 = true;
                    z2 = false;
                }
            }
            if (z3) {
                return;
            }
            int i3 = g0tde.QVd7WzeM;
            vu2EyTO u7AVZt5 = mKA2OqNGg.u7AVZt5();
            Object[] objArr = u7AVZt5.ADIKda;
            int i4 = u7AVZt5.QVd7WzeM - 1;
            loop0: while (i4 >= 0) {
                MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) objArr[i4];
                if (mKA2OqNGg2.IexGxNR()) {
                    int i5 = i2;
                    Ads_z4 = z2;
                    e7plrfmc02.ETXmI(mKA2OqNGg2, j2, g0tde, i5, Ads_z4);
                    long l844Z = g0tde.l844Z();
                    if (EffectDef_AzTh91e.wG8XtF(l844Z) < TimelineKeyframeEngine.ezDzCv6 && EffectDef_AzTh91e.IexGxNR(l844Z) && !EffectDef_AzTh91e.Nz1TwXGk(l844Z)) {
                        S5IhT s5IhT = (S5IhT) mKA2OqNGg2.HyZdy.yzolvGg;
                        s5IhT.getClass();
                        WPeoRG eV98xC0 = s5IhT.eV98xC0(t4i8nQeR.HFMOOd6dn(16));
                        if (eV98xC0 == null || !eV98xC0.v1apS) {
                            break;
                        }
                        if (!eV98xC0.ADIKda.v1apS) {
                            C7CkTP.whjgU("visitLocalDescendants called on an unattached node");
                        }
                        WPeoRG wPeoRG = eV98xC0.ADIKda;
                        if ((wPeoRG.ETXmI & 16) == 0) {
                            break;
                        }
                        while (wPeoRG != null) {
                            if ((wPeoRG.QVd7WzeM & 16) != 0) {
                                QHaOL qHaOL = wPeoRG;
                                ?? r5 = 0;
                                while (qHaOL != 0) {
                                    if (qHaOL instanceof S75vzb) {
                                        if (((S75vzb) qHaOL).fOimT()) {
                                            g0tde.QVd7WzeM = g0tde.ADIKda.whjgU - 1;
                                        }
                                    } else if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                                        WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                                        int i6 = 0;
                                        qHaOL = qHaOL;
                                        r5 = r5;
                                        while (wPeoRG2 != null) {
                                            if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                                                i6++;
                                                r5 = r5;
                                                if (i6 == 1) {
                                                    qHaOL = wPeoRG2;
                                                } else {
                                                    if (r5 == 0) {
                                                        r5 = new vu2EyTO(new WPeoRG[16]);
                                                    }
                                                    if (qHaOL != 0) {
                                                        r5.ezDzCv6(qHaOL);
                                                        qHaOL = 0;
                                                    }
                                                    r5.ezDzCv6(wPeoRG2);
                                                }
                                            }
                                            wPeoRG2 = wPeoRG2.LyrUgTu;
                                            qHaOL = qHaOL;
                                            r5 = r5;
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    qHaOL = EffectDef_ts0.j8bBm6Bc(r5);
                                }
                            }
                            wPeoRG = wPeoRG.LyrUgTu;
                        }
                        break loop0;
                    }
                } else {
                    Ads_z4 = z2;
                }
                i4--;
                e7plrfmc02 = e7plrfmc0;
                j2 = j;
                z2 = Ads_z4;
                i2 = i;
            }
            g0tde.QVd7WzeM = i3;
            return;
        }
        i2 = i;
        z2 = Ads_z;
        z3 = false;
        if (z3) {
        }
    }

    @Override // defpackage.S5IhT
    public final ECyBJ4 yAWRFT8N() {
        return this.VIhQS3;
    }
}
