package defpackage;

/* loaded from: classes.dex */
public final class IoanmKr extends QHaOL implements eMW3Cfj, vGZr0 {
    public boolean BeCsUfuE;
    public UI_VipWXoCM IexGxNR;
    public boolean JDp16;
    public cywOSi90 Nz1TwXGk;
    public fz3a4 YjE2wtb2;
    public boolean efpUr;
    public sBrs9isV1 j8bBm6Bc;
    public PoseTrack_LdR6VJ lfEweIeJ;
    public m2OfPOg7 nccOKIk2y;
    public UI_VipWXoCM rDKpR1;
    public BjKJWH u7AVZt5;
    public Pis48 wDcZsq;
    public dM6j60 wG8XtF;

    @Override // defpackage.sBrs9isV1
    public final void ABtCvv() {
        boolean VyNX2 = VyNX2();
        if (this.BeCsUfuE != VyNX2) {
            this.BeCsUfuE = VyNX2;
            BjKJWH bjKJWH = this.u7AVZt5;
            m2OfPOg7 m2ofpog7 = this.nccOKIk2y;
            boolean Ads_z = this.JDp16;
            UI_VipWXoCM vipWXoCM = Ads_z ? this.IexGxNR : this.rDKpR1;
            eqTAAq9U7(vipWXoCM, this.wDcZsq, this.wG8XtF, this.YjE2wtb2, m2ofpog7, bjKJWH, Ads_z, this.efpUr);
        }
    }

    public final void GzHHoVv() {
        sBrs9isV1 sbrs9isv1 = this.j8bBm6Bc;
        if (sbrs9isv1 != null) {
            if (((WPeoRG) sbrs9isv1).ADIKda.v1apS) {
                return;
            }
            SVzd8(sbrs9isv1);
            return;
        }
        if (this.JDp16) {
            EffectDef_P7QN3tBz.lfEweIeJ(this, new GLRender_N2FX9(26, this));
        }
        UI_VipWXoCM vipWXoCM = this.JDp16 ? this.IexGxNR : this.rDKpR1;
        if (vipWXoCM != null) {
            QHaOL qHaOL = vipWXoCM.ADIKda;
            if (qHaOL.ADIKda.v1apS) {
                return;
            }
            SVzd8(qHaOL);
            this.j8bBm6Bc = qHaOL;
        }
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        sBrs9isV1 sbrs9isv1 = this.j8bBm6Bc;
        if (sbrs9isv1 != null) {
            tDwmhV29(sbrs9isv1);
        }
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        cywOSi90 cywosi90 = (cywOSi90) GLRender_Nah0nt.u7AVZt5(this, PIkosALTu.f6rOkeW);
        if (EffectDef_kpF3wsvz.efpUr(cywosi90, this.Nz1TwXGk)) {
            return;
        }
        this.Nz1TwXGk = cywosi90;
        this.IexGxNR = null;
        sBrs9isV1 sbrs9isv1 = this.j8bBm6Bc;
        if (sbrs9isv1 != null) {
            tDwmhV29(sbrs9isv1);
        }
        this.j8bBm6Bc = null;
        GzHHoVv();
        PoseTrack_LdR6VJ ldR6VJ = this.lfEweIeJ;
        if (ldR6VJ != null) {
            BjKJWH bjKJWH = this.u7AVZt5;
            m2OfPOg7 m2ofpog7 = this.nccOKIk2y;
            UI_VipWXoCM vipWXoCM = this.JDp16 ? this.IexGxNR : this.rDKpR1;
            ldR6VJ.mEMVIKn1G(vipWXoCM, this.wDcZsq, this.wG8XtF, this.YjE2wtb2, m2ofpog7, bjKJWH, this.efpUr, this.BeCsUfuE);
        }
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        this.BeCsUfuE = VyNX2();
        GzHHoVv();
        if (this.lfEweIeJ == null) {
            BjKJWH bjKJWH = this.u7AVZt5;
            UI_VipWXoCM vipWXoCM = this.JDp16 ? this.IexGxNR : this.rDKpR1;
            PoseTrack_LdR6VJ ldR6VJ = new PoseTrack_LdR6VJ(vipWXoCM, this.wDcZsq, this.wG8XtF, this.YjE2wtb2, this.nccOKIk2y, bjKJWH, this.efpUr, this.BeCsUfuE);
            SVzd8(ldR6VJ);
            this.lfEweIeJ = ldR6VJ;
        }
    }

    public final boolean VyNX2() {
        return (this.v1apS ? EffectDef_ts0.tGbU5au(this).lfEweIeJ : bf7HG.ADIKda) != bf7HG.AAWjF6fH || this.nccOKIk2y == m2OfPOg7.ADIKda;
    }

    public final void eqTAAq9U7(UI_VipWXoCM vipWXoCM, Pis48 pis48, dM6j60 dm6j60, fz3a4 fz3a4Var, m2OfPOg7 m2ofpog7, BjKJWH bjKJWH, boolean Ads_z, boolean z2) {
        boolean z3;
        this.u7AVZt5 = bjKJWH;
        this.nccOKIk2y = m2ofpog7;
        boolean Ads_z4 = true;
        if (this.JDp16 != Ads_z) {
            this.JDp16 = Ads_z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (EffectDef_kpF3wsvz.efpUr(this.rDKpR1, vipWXoCM)) {
            Ads_z4 = false;
        } else {
            this.rDKpR1 = vipWXoCM;
        }
        if (z3 || (Ads_z4 && !Ads_z)) {
            sBrs9isV1 sbrs9isv1 = this.j8bBm6Bc;
            if (sbrs9isv1 != null) {
                tDwmhV29(sbrs9isv1);
            }
            this.j8bBm6Bc = null;
            GzHHoVv();
        }
        this.efpUr = z2;
        this.wG8XtF = dm6j60;
        this.YjE2wtb2 = fz3a4Var;
        this.wDcZsq = pis48;
        boolean VyNX2 = VyNX2();
        this.BeCsUfuE = VyNX2;
        PoseTrack_LdR6VJ ldR6VJ = this.lfEweIeJ;
        if (ldR6VJ != null) {
            ldR6VJ.mEMVIKn1G(this.JDp16 ? this.IexGxNR : this.rDKpR1, pis48, dm6j60, fz3a4Var, m2ofpog7, bjKJWH, z2, VyNX2);
        }
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }
}
