package defpackage;

/* loaded from: classes.dex */
public final class PoseTrack_kuJfbbBj extends QHaOL implements p2qBjXAnJ, WC03US, eMW3Cfj, vGZr0, dKlOwe {
    public static final as1 JDp16 = new as1(23);
    public S5IhT YjE2wtb2;
    public BJYb9yTA efpUr;
    public final dLG4I nccOKIk2y;
    public fz3a4 u7AVZt5;
    public final WQHbpS wDcZsq;
    public PoseTrack_Zfyyh2riz wG8XtF;

    public PoseTrack_kuJfbbBj(fz3a4 fz3a4Var, int i, SLua6ZE sLua6ZE) {
        this.u7AVZt5 = fz3a4Var;
        this.nccOKIk2y = sLua6ZE;
        WQHbpS wQHbpS = new WQHbpS(i, 4, new Ww9PdhNP(2, this, PoseTrack_kuJfbbBj.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 0, 5));
        SVzd8(wQHbpS);
        this.wDcZsq = wQHbpS;
    }

    public final void GzHHoVv(fz3a4 fz3a4Var, iUNvx iunvx) {
        if (!this.v1apS) {
            fz3a4Var.whjgU(iunvx);
            return;
        }
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) ((AW1fgN) Wfzx5PyIL()).ADIKda.O6GpiiET(Graphics_k91.VqSO4Lt);
        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new WorkMgr_AkL4EL2G4(fz3a4Var, iunvx, lbpc7rgt0 != null ? lbpc7rgt0.ETXmI(new Graphics_LOUczobE(fz3a4Var, 14, iunvx)) : null, (Skjdi) null, 29), 3);
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        EffectDef_P7QN3tBz.lfEweIeJ(this, new Q4tmNhX(eyVXRY, 28, this));
        PoseTrack_Zfyyh2riz zfyyh2riz = (PoseTrack_Zfyyh2riz) eyVXRY.ADIKda;
        if (this.wDcZsq.MknLd6D().whjgU()) {
            PoseTrack_Zfyyh2riz zfyyh2riz2 = this.wG8XtF;
            if (zfyyh2riz2 != null) {
                zfyyh2riz2.whjgU();
            }
            if (zfyyh2riz != null) {
                zfyyh2riz.f6rOkeW();
            } else {
                zfyyh2riz = null;
            }
            this.wG8XtF = zfyyh2riz;
        }
    }

    @Override // defpackage.dKlOwe
    public final Object VqSO4Lt() {
        return JDp16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final sUaom5 VyNX2() {
        dKlOwe dklowe;
        wCoRN wcorn;
        if (this.v1apS) {
            if (!this.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG = this.ADIKda.yzolvGg;
            MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(this);
            loop0: while (true) {
                if (tGbU5au == null) {
                    dklowe = null;
                    break;
                }
                if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 262144) != 0) {
                    while (wPeoRG != null) {
                        if ((wPeoRG.QVd7WzeM & 262144) != 0) {
                            QHaOL qHaOL = wPeoRG;
                            ?? r4 = 0;
                            while (qHaOL != 0) {
                                if (qHaOL instanceof dKlOwe) {
                                    dklowe = (dKlOwe) qHaOL;
                                    if (sUaom5.kYyJL6z == dklowe.VqSO4Lt()) {
                                        break loop0;
                                    }
                                } else if ((qHaOL.QVd7WzeM & 262144) != 0 && (qHaOL instanceof QHaOL)) {
                                    WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                                    int i = 0;
                                    qHaOL = qHaOL;
                                    r4 = r4;
                                    while (wPeoRG2 != null) {
                                        if ((wPeoRG2.QVd7WzeM & 262144) != 0) {
                                            i++;
                                            r4 = r4;
                                            if (i == 1) {
                                                qHaOL = wPeoRG2;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (qHaOL != 0) {
                                                    r4.ezDzCv6(qHaOL);
                                                    qHaOL = 0;
                                                }
                                                r4.ezDzCv6(wPeoRG2);
                                            }
                                        }
                                        wPeoRG2 = wPeoRG2.LyrUgTu;
                                        qHaOL = qHaOL;
                                        r4 = r4;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                qHaOL = EffectDef_ts0.j8bBm6Bc(r4);
                            }
                        }
                        wPeoRG = wPeoRG.yzolvGg;
                    }
                }
                tGbU5au = tGbU5au.O6GpiiET();
                wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
            }
            if (dklowe instanceof sUaom5) {
                return (sUaom5) dklowe;
            }
        }
        return null;
    }

    @Override // defpackage.WC03US
    public final void WfEYtijf(S5IhT s5IhT) {
        sUaom5 VyNX2;
        this.YjE2wtb2 = s5IhT;
        if (this.wDcZsq.MknLd6D().whjgU()) {
            if (!s5IhT.VlVBNV4cW().v1apS) {
                sUaom5 VyNX22 = VyNX2();
                if (VyNX22 != null) {
                    VyNX22.SVzd8(null);
                    return;
                }
                return;
            }
            S5IhT s5IhT2 = this.YjE2wtb2;
            if (s5IhT2 == null || !s5IhT2.VlVBNV4cW().v1apS || (VyNX2 = VyNX2()) == null) {
                return;
            }
            VyNX2.SVzd8(this.YjE2wtb2);
        }
    }

    @Override // defpackage.p2qBjXAnJ
    public final void YjE2wtb2(ve0l8Zy8R ve0l8zy8r) {
        boolean whjgU = this.wDcZsq.MknLd6D().whjgU();
        VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
        y2rNGlqb y2rnglqb = bY4lO.QVd7WzeM;
        VI0YGtRVO vI0YGtRVO = PoseTrack_OftZSR.f6rOkeW[4];
        ve0l8zy8r.ETXmI(y2rnglqb, Boolean.valueOf(whjgU));
        ve0l8zy8r.ETXmI(cSlMYE7u.v1apS, new mVN6m5(null, new UI_PxYfQ(0, this, PoseTrack_kuJfbbBj.class, "requestFocus", "requestFocus()Z", 0, 0, 12)));
    }

    public final void eqTAAq9U7(fz3a4 fz3a4Var) {
        BJYb9yTA bJYb9yTA;
        if (EffectDef_kpF3wsvz.efpUr(this.u7AVZt5, fz3a4Var)) {
            return;
        }
        fz3a4 fz3a4Var2 = this.u7AVZt5;
        if (fz3a4Var2 != null && (bJYb9yTA = this.efpUr) != null) {
            fz3a4Var2.whjgU(new eQB6ViE84(bJYb9yTA));
        }
        this.efpUr = null;
        this.u7AVZt5 = fz3a4Var;
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }

    @Override // defpackage.WPeoRG
    public final void jdqpC() {
        PoseTrack_Zfyyh2riz zfyyh2riz = this.wG8XtF;
        if (zfyyh2riz != null) {
            zfyyh2riz.whjgU();
        }
        this.wG8XtF = null;
    }
}
