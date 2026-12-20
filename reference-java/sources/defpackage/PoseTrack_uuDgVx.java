package defpackage;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public abstract class PoseTrack_uuDgVx extends QHaOL implements S75vzb, RGrZI0c, p2qBjXAnJ, dKlOwe, eMW3Cfj, vGZr0 {
    public static final as1 NypfFTf = new as1(10);
    public e0TR9usRJ BeCsUfuE;
    public fz3a4 DeqBrqJkz;
    public long HyZdy;
    public Vn6PGL IexGxNR;
    public OeH2scV0n JDp16;
    public sBrs9isV1 Nz1TwXGk;
    public wiscaxPx YjE2wtb2;
    public boolean efpUr;
    public PoseTrack_QktTpJUK j8bBm6Bc;
    public final Jj0Ta0fwS jFnKp;
    public stz05GaaK lfEweIeJ;
    public stz05GaaK nccOKIk2y;
    public boolean nxY6Wnl;
    public final PoseTrack_kuJfbbBj rDKpR1;
    public fz3a4 u7AVZt5;
    public final as1 udFZ2CUi;
    public gmEdy1 vnhhF08tq;
    public boolean wDcZsq;
    public String wG8XtF;

    public PoseTrack_uuDgVx(fz3a4 fz3a4Var, stz05GaaK stz05gaak, boolean Ads_z, boolean z2, String str, wiscaxPx wiscaxpx, OeH2scV0n oeH2scV0n) {
        this.u7AVZt5 = fz3a4Var;
        this.nccOKIk2y = stz05gaak;
        this.efpUr = Ads_z;
        this.wG8XtF = str;
        this.YjE2wtb2 = wiscaxpx;
        this.wDcZsq = z2;
        this.JDp16 = oeH2scV0n;
        this.rDKpR1 = new PoseTrack_kuJfbbBj(fz3a4Var, 0, new SLua6ZE(1, this, PoseTrack_uuDgVx.class, "onFocusChange", "onFocusChange(Z)V", 0, 0, 0));
        int i = SCvPocCo.f6rOkeW;
        this.jFnKp = new Jj0Ta0fwS(6);
        this.HyZdy = 0L;
        fz3a4 fz3a4Var2 = this.u7AVZt5;
        this.DeqBrqJkz = fz3a4Var2;
        this.nxY6Wnl = fz3a4Var2 == null;
        this.udFZ2CUi = NypfFTf;
    }

    public void ChGta() {
    }

    public abstract void Dvw0y(KeyEvent keyEvent);

    @Override // defpackage.RGrZI0c
    public final boolean ETXmI(KeyEvent keyEvent) {
        return false;
    }

    public void GzHHoVv(ve0l8Zy8R ve0l8zy8r) {
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        yAWRFT8N();
        if (this.DeqBrqJkz == null) {
            this.u7AVZt5 = null;
        }
        sBrs9isV1 sbrs9isv1 = this.Nz1TwXGk;
        if (sbrs9isv1 != null) {
            tDwmhV29(sbrs9isv1);
        }
        this.Nz1TwXGk = null;
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        if (this.efpUr) {
            EffectDef_P7QN3tBz.lfEweIeJ(this, new PoseTrack_mnVpqW(this, 0));
        }
    }

    @Override // defpackage.p2qBjXAnJ
    public final boolean NrZbcH() {
        return true;
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        IlzY9q();
        if (!this.nxY6Wnl) {
            VlVBNV4cW();
        }
        if (this.wDcZsq) {
            SVzd8(this.rDKpR1);
        }
    }

    public final void VlVBNV4cW() {
        if (this.Nz1TwXGk != null) {
            return;
        }
        stz05GaaK stz05gaak = this.efpUr ? this.lfEweIeJ : this.nccOKIk2y;
        if (stz05gaak != null) {
            if (this.u7AVZt5 == null) {
                this.u7AVZt5 = new fz3a4();
            }
            this.rDKpR1.eqTAAq9U7(this.u7AVZt5);
            fz3a4 fz3a4Var = this.u7AVZt5;
            fz3a4Var.getClass();
            sBrs9isV1 f6rOkeW = stz05gaak.f6rOkeW(fz3a4Var);
            SVzd8(f6rOkeW);
            this.Nz1TwXGk = f6rOkeW;
        }
    }

    @Override // defpackage.dKlOwe
    public final Object VqSO4Lt() {
        return this.udFZ2CUi;
    }

    public abstract PoseTrack_QktTpJUK VyNX2();

    @Override // defpackage.p2qBjXAnJ
    public final void YjE2wtb2(ve0l8Zy8R ve0l8zy8r) {
        wiscaxPx wiscaxpx = this.YjE2wtb2;
        if (wiscaxpx != null) {
            PoseTrack_OftZSR.l844Z(ve0l8zy8r, wiscaxpx.f6rOkeW);
        }
        String str = this.wG8XtF;
        PoseTrack_mnVpqW mnvpqw = new PoseTrack_mnVpqW(this, 1);
        VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
        ve0l8zy8r.ETXmI(cSlMYE7u.whjgU, new mVN6m5(str, mnvpqw));
        if (this.wDcZsq) {
            this.rDKpR1.YjE2wtb2(ve0l8zy8r);
        } else {
            ve0l8zy8r.ETXmI(bY4lO.ADIKda, RHta768t.f6rOkeW);
        }
        GzHHoVv(ve0l8zy8r);
    }

    public abstract boolean eV98xC0(KeyEvent keyEvent);

    public void efpUr(X2nRp x2nRp, gLc475y7 glc475y7, long j) {
        PoseTrack_QktTpJUK VyNX2;
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.HyZdy = (Float.floatToRawIntBits((int) (j2 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L);
        VlVBNV4cW();
        if (this.wDcZsq && glc475y7 == gLc475y7.AAWjF6fH) {
            int i = x2nRp.l844Z;
            Skjdi skjdi = null;
            if (i == 4) {
                EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new M09eq0G1(this, skjdi, 0), 3);
            } else if (i == 5) {
                EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new M09eq0G1(this, skjdi, 1), 3);
            }
        }
        if (this.j8bBm6Bc == null && (VyNX2 = VyNX2()) != null) {
            SVzd8(VyNX2);
            this.j8bBm6Bc = VyNX2;
        }
        PoseTrack_QktTpJUK qktTpJUK = this.j8bBm6Bc;
        if (qktTpJUK != null) {
            qktTpJUK.efpUr(x2nRp, glc475y7, j);
        }
    }

    public final boolean eqTAAq9U7() {
        DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
        EffectDef_sTjtLM2WD.rDKpR1(this, GnQz4.kYyJL6z, new Graphics_EvuP78JL3(9, tXEfk3));
        if (tXEfk3.ADIKda) {
            return true;
        }
        int i = eLDVFXS.whjgU;
        ViewParent parent = Timeline_lw0.RJNeFuOXC(this).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    public final void i7GiwZz() {
        fz3a4 fz3a4Var = this.u7AVZt5;
        if (fz3a4Var != null) {
            gmEdy1 gmedy1 = this.vnhhF08tq;
            Skjdi skjdi = null;
            if (gmedy1 == null || !gmedy1.whjgU()) {
                Vn6PGL vn6PGL = this.IexGxNR;
                if (vn6PGL != null) {
                    EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new TTrd5D(vn6PGL, fz3a4Var, skjdi, 0), 3);
                }
            } else {
                gmEdy1 gmedy12 = this.vnhhF08tq;
                if (gmedy12 != null) {
                    gmedy12.f6rOkeW(null);
                }
            }
            this.IexGxNR = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077 A[RETURN] */
    @Override // defpackage.RGrZI0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j8bBm6Bc(KeyEvent keyEvent) {
        boolean Ads_z;
        VlVBNV4cW();
        long rDKpR1 = EffectDef_ahYTF0COw.rDKpR1(keyEvent);
        boolean z2 = this.wDcZsq;
        int i = 2;
        Skjdi skjdi = null;
        Jj0Ta0fwS jj0Ta0fwS = this.jFnKp;
        int i2 = 1;
        if (!z2 || EffectDef_ahYTF0COw.jFnKp(keyEvent) != 2 || !MediaCodec_X5PRUel.ETXmI(keyEvent)) {
            if (this.wDcZsq && EffectDef_ahYTF0COw.jFnKp(keyEvent) == 1 && MediaCodec_X5PRUel.ETXmI(keyEvent)) {
                Vn6PGL vn6PGL = (Vn6PGL) jj0Ta0fwS.UgSSdblux(rDKpR1);
                if (vn6PGL != null) {
                    if (this.u7AVZt5 != null) {
                        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new izqyVazTG(this, vn6PGL, skjdi, i), 3);
                    }
                    Dvw0y(keyEvent);
                }
                if (vn6PGL != null) {
                    return true;
                }
            }
            return false;
        }
        if (jj0Ta0fwS.whjgU(rDKpR1)) {
            Ads_z = false;
        } else {
            Vn6PGL vn6PGL2 = new Vn6PGL(this.HyZdy);
            jj0Ta0fwS.HFMOOd6dn(rDKpR1, vn6PGL2);
            if (this.u7AVZt5 != null) {
                EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new izqyVazTG(this, vn6PGL2, skjdi, i2), 3);
            }
            Ads_z = true;
        }
        if (!eV98xC0(keyEvent) && !Ads_z) {
            return false;
        }
    }

    public void jFnKp() {
        e0TR9usRJ e0tr9usrj;
        fz3a4 fz3a4Var = this.u7AVZt5;
        if (fz3a4Var != null && (e0tr9usrj = this.BeCsUfuE) != null) {
            fz3a4Var.whjgU(new CqWp6(e0tr9usrj));
        }
        this.BeCsUfuE = null;
        PoseTrack_QktTpJUK qktTpJUK = this.j8bBm6Bc;
        if (qktTpJUK != null) {
            qktTpJUK.jFnKp();
        }
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (r3.Nz1TwXGk == null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mEMVIKn1G(fz3a4 fz3a4Var, stz05GaaK stz05gaak, boolean Ads_z, boolean z2, String str, wiscaxPx wiscaxpx, OeH2scV0n oeH2scV0n) {
        boolean z3;
        sBrs9isV1 sbrs9isv1;
        boolean Ads_z4 = true;
        if (EffectDef_kpF3wsvz.efpUr(this.DeqBrqJkz, fz3a4Var)) {
            z3 = false;
        } else {
            yAWRFT8N();
            this.DeqBrqJkz = fz3a4Var;
            this.u7AVZt5 = fz3a4Var;
            z3 = true;
        }
        if (!EffectDef_kpF3wsvz.efpUr(this.nccOKIk2y, stz05gaak)) {
            this.nccOKIk2y = stz05gaak;
            z3 = true;
        }
        if (this.efpUr != Ads_z) {
            this.efpUr = Ads_z;
            if (Ads_z) {
                IlzY9q();
            }
            z3 = true;
        }
        boolean z5 = this.wDcZsq;
        PoseTrack_kuJfbbBj kujfbbbj = this.rDKpR1;
        if (z5 != z2) {
            if (z2) {
                SVzd8(kujfbbbj);
            } else {
                tDwmhV29(kujfbbbj);
                yAWRFT8N();
            }
            PoseTrack_uoUWWh.QVd7WzeM(this);
            this.wDcZsq = z2;
        }
        if (!EffectDef_kpF3wsvz.efpUr(this.wG8XtF, str)) {
            this.wG8XtF = str;
            PoseTrack_uoUWWh.QVd7WzeM(this);
        }
        if (!EffectDef_kpF3wsvz.efpUr(this.YjE2wtb2, wiscaxpx)) {
            this.YjE2wtb2 = wiscaxpx;
            PoseTrack_uoUWWh.QVd7WzeM(this);
        }
        this.JDp16 = oeH2scV0n;
        boolean z6 = this.nxY6Wnl;
        fz3a4 fz3a4Var2 = this.DeqBrqJkz;
        if (z6 != (fz3a4Var2 == null)) {
            boolean z7 = fz3a4Var2 == null;
            this.nxY6Wnl = z7;
            if (!z7) {
            }
        }
        Ads_z4 = z3;
        if (Ads_z4 && ((sbrs9isv1 = this.Nz1TwXGk) != null || !this.nxY6Wnl)) {
            if (sbrs9isv1 != null) {
                tDwmhV29(sbrs9isv1);
            }
            this.Nz1TwXGk = null;
            VlVBNV4cW();
        }
        kujfbbbj.eqTAAq9U7(this.u7AVZt5);
    }

    public final void yAWRFT8N() {
        fz3a4 fz3a4Var = this.u7AVZt5;
        Jj0Ta0fwS jj0Ta0fwS = this.jFnKp;
        if (fz3a4Var != null) {
            Vn6PGL vn6PGL = this.IexGxNR;
            if (vn6PGL != null) {
                fz3a4Var.whjgU(new PHSQKfgDR(vn6PGL));
            }
            e0TR9usRJ e0tr9usrj = this.BeCsUfuE;
            if (e0tr9usrj != null) {
                fz3a4Var.whjgU(new CqWp6(e0tr9usrj));
            }
            Object[] objArr = jj0Ta0fwS.ezDzCv6;
            long[] jArr = jj0Ta0fwS.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                fz3a4Var.whjgU(new PHSQKfgDR((Vn6PGL) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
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
        }
        this.IexGxNR = null;
        this.BeCsUfuE = null;
        jj0Ta0fwS.f6rOkeW();
    }
}
