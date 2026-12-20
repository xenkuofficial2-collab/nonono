package defpackage;

/* loaded from: classes.dex */
public final class k4hyHiqu extends WPeoRG implements iYGErAw52, PncqM, iYghCe {
    public int LjzdkTaiR;
    public OScF1WZ YjE2wtb2;
    public float kYyJL6z;
    public final RYpepIW lfEweIeJ;
    public final DataModel_V5wTnZ wDcZsq;
    public gmEdy1 wG8XtF;
    public final DataModel_rDGEZzxE u7AVZt5 = new DataModel_rDGEZzxE(0);
    public final DataModel_rDGEZzxE nccOKIk2y = new DataModel_rDGEZzxE(0);
    public final DataModel_V5wTnZ efpUr = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
    public final DataModel_V5wTnZ JDp16 = EffectDef_lpDEzQ097.Nz1TwXGk(new whfHucR9());
    public final trRDpaY rDKpR1 = EffectDef_P7QN3tBz.whjgU(TimelineKeyframeEngine.ezDzCv6);

    public k4hyHiqu(int i, Analytics_hLre3N hlre3n, float f) {
        this.LjzdkTaiR = i;
        this.kYyJL6z = f;
        this.wDcZsq = EffectDef_lpDEzQ097.Nz1TwXGk(hlre3n);
        this.lfEweIeJ = EffectDef_lpDEzQ097.rj2oTU(new Billing_d7QC5z58(hlre3n, 12, this));
    }

    @Override // defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return udni3or.ezDzCv6(Integer.MAX_VALUE);
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        gmEdy1 gmedy1 = this.wG8XtF;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        this.wG8XtF = null;
        OScF1WZ oScF1WZ = this.YjE2wtb2;
        if (oScF1WZ != null) {
            ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getGraphicsContext().f6rOkeW(oScF1WZ);
            this.YjE2wtb2 = null;
        }
    }

    public final void MknLd6D() {
        gmEdy1 gmedy1 = this.wG8XtF;
        Skjdi skjdi = null;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        if (this.v1apS) {
            this.wG8XtF = EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new YxwFqnhGZ(gmedy1, this, skjdi, 29), 3);
        }
    }

    @Override // defpackage.iYghCe
    public final void Nz1TwXGk(EuNWYEeI euNWYEeI) {
        this.efpUr.setValue(Boolean.valueOf(euNWYEeI.f6rOkeW()));
    }

    @Override // defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return udni3or.ABtCvv(Integer.MAX_VALUE);
    }

    public final float SVzd8() {
        float signum = Math.signum(this.kYyJL6z);
        int ordinal = EffectDef_ts0.tGbU5au(this).lfEweIeJ.ordinal();
        int i = 1;
        if (ordinal != 0) {
            if (ordinal != 1) {
                Analytics_hLre3N.ADIKda();
                return TimelineKeyframeEngine.ezDzCv6;
            }
            i = -1;
        }
        return signum * i;
    }

    @Override // defpackage.iYGErAw52
    public final int UgSSdblux(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return udni3or.qLct9R1Ik(i);
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        OScF1WZ oScF1WZ = this.YjE2wtb2;
        Rj2299 graphicsContext = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getGraphicsContext();
        if (oScF1WZ != null) {
            graphicsContext.f6rOkeW(oScF1WZ);
        }
        this.YjE2wtb2 = graphicsContext.whjgU();
        MknLd6D();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0078, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007a, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        if (((java.lang.Number) r1.ul9uLJUM()).floatValue() > tDwmhV29()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0076, code lost:
    
        if (((java.lang.Number) r1.ul9uLJUM()).floatValue() > ((tDwmhV29() + r10.HFMOOd6dn()) - r8.HFMOOd6dn())) goto L15;
     */
    @Override // defpackage.PncqM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bZnQgG(T77YT68 t77yt68) {
        boolean Ads_z;
        long j;
        IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
        trRDpaY trrdpay = this.rDKpR1;
        float SVzd8 = SVzd8() * ((Number) trrdpay.ul9uLJUM()).floatValue();
        float SVzd82 = SVzd8();
        DataModel_rDGEZzxE rdgezzxe = this.nccOKIk2y;
        DataModel_rDGEZzxE rdgezzxe2 = this.u7AVZt5;
        boolean z2 = SVzd82 != 1.0f ? ((Number) trrdpay.ul9uLJUM()).floatValue() < ((float) rdgezzxe.HFMOOd6dn()) : ((Number) trrdpay.ul9uLJUM()).floatValue() < ((float) rdgezzxe2.HFMOOd6dn());
        if (SVzd8() == 1.0f) {
        }
        float tDwmhV29 = SVzd8() == 1.0f ? tDwmhV29() + rdgezzxe2.HFMOOd6dn() : (-rdgezzxe2.HFMOOd6dn()) - tDwmhV29();
        float intBitsToFloat = Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L));
        OScF1WZ oScF1WZ = this.YjE2wtb2;
        if (oScF1WZ != null) {
            j = 4294967295L;
            oScF1WZ.UgSSdblux(t77yt68, t77yt68.getLayoutDirection(), (rdgezzxe2.HFMOOd6dn() << 32) | (ModelVideoImportPipeline.JYycKj(intBitsToFloat) & 4294967295L), new Graphics_a7iScCOR0(6, t77yt68, t77yt68.AAWjF6fH, new knpFlr2(17, t77yt68)));
        } else {
            j = 4294967295L;
        }
        float HFMOOd6dn = rdgezzxe.HFMOOd6dn() + SVzd8;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & j));
        UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
        long kYyJL6z = un0Var.kYyJL6z();
        un0Var.rGxYDgGQl().HFMOOd6dn();
        try {
            ((UI_UCRH6ME) un0Var.AAWjF6fH).pCMOplmOO(SVzd8, TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn, intBitsToFloat2, 1);
            OScF1WZ oScF1WZ2 = this.YjE2wtb2;
            if (oScF1WZ2 != null) {
                if (z2) {
                    EffectDef_mkhcLAB.j8bBm6Bc(t77yt68, oScF1WZ2);
                }
                if (Ads_z) {
                    ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(tDwmhV29, TimelineKeyframeEngine.ezDzCv6);
                    try {
                        EffectDef_mkhcLAB.j8bBm6Bc(t77yt68, oScF1WZ2);
                        ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(-tDwmhV29, -0.0f);
                    } finally {
                    }
                }
                v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
            }
            if (z2) {
                t77yt68.whjgU();
            }
            if (Ads_z) {
                ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(tDwmhV29, TimelineKeyframeEngine.ezDzCv6);
                try {
                    t77yt68.whjgU();
                    ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(-tDwmhV29, -0.0f);
                } finally {
                }
            }
            v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
        } catch (Throwable th) {
            v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
            throw th;
        }
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        uOT3x3828 efpUr = udni3or.efpUr(uj7tU9.f6rOkeW(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        int HFMOOd6dn = WbezOwy.HFMOOd6dn(efpUr.ADIKda, j);
        DataModel_rDGEZzxE rdgezzxe = this.nccOKIk2y;
        rdgezzxe.ADIKda(HFMOOd6dn);
        this.u7AVZt5.ADIKda(efpUr.ADIKda);
        return fcxfHPJn.Kw4VCW3(rdgezzxe.HFMOOd6dn(), efpUr.AAWjF6fH, LQieKsISC.ADIKda, new Graphics_EP5YqZ(efpUr, 6, this));
    }

    public final int tDwmhV29() {
        return ((Number) this.lfEweIeJ.getValue()).intValue();
    }

    @Override // defpackage.iYGErAw52
    public final int y5Wb1RRUB(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return 0;
    }
}
