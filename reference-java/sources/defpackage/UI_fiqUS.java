package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class UI_fiqUS extends WPeoRG implements WC03US, PncqM, p2qBjXAnJ, vGZr0 {
    public Graphics_e2XuJ LjzdkTaiR;
    public RIs4oPKOG efpUr;
    public PoseTrack_FNca4Px kYyJL6z;
    public aUIWPV lfEweIeJ;
    public View nccOKIk2y;
    public YycEtMW9G rDKpR1;
    public UI_ogtn1Z u7AVZt5;
    public RYpepIW wDcZsq;
    public LSwgB wG8XtF;
    public final DataModel_V5wTnZ YjE2wtb2 = new DataModel_V5wTnZ(null, DepthMeshTextureRenderer.lfEweIeJ);
    public long JDp16 = 9205357640488583168L;

    public UI_fiqUS(Graphics_e2XuJ e2xuj, PoseTrack_FNca4Px fNca4Px, UI_ogtn1Z ogtn1z) {
        this.LjzdkTaiR = e2xuj;
        this.kYyJL6z = fNca4Px;
        this.u7AVZt5 = ogtn1z;
    }

    public final void GzHHoVv() {
        RIs4oPKOG rIs4oPKOG;
        LSwgB lSwgB = this.wG8XtF;
        if (lSwgB == null || (rIs4oPKOG = this.efpUr) == null) {
            return;
        }
        UI_hq6Cz hq6cz = (UI_hq6Cz) lSwgB;
        long ezDzCv6 = hq6cz.ezDzCv6();
        YycEtMW9G yycEtMW9G = this.rDKpR1;
        if (yycEtMW9G != null && ezDzCv6 == yycEtMW9G.f6rOkeW) {
            return;
        }
        this.kYyJL6z.invoke(new Z6fZ8Q(rIs4oPKOG.v1apS(EffectDef_VVuLd.w1oFEcp8(hq6cz.ezDzCv6()))));
        this.rDKpR1 = new YycEtMW9G(hq6cz.ezDzCv6());
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        LSwgB lSwgB = this.wG8XtF;
        if (lSwgB != null) {
            ((UI_hq6Cz) lSwgB).whjgU();
        }
        this.wG8XtF = null;
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        EffectDef_P7QN3tBz.lfEweIeJ(this, new mlKLdAF(this, 0));
    }

    public final void MknLd6D() {
        RIs4oPKOG rIs4oPKOG = this.efpUr;
        if (rIs4oPKOG == null) {
            rIs4oPKOG = EffectDef_ts0.tGbU5au(this).rDKpR1;
            this.efpUr = rIs4oPKOG;
        }
        long j = ((GXIrryl0) this.LjzdkTaiR.invoke(rIs4oPKOG)).f6rOkeW;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & SVzd8()) == 9205357640488583168L) {
            this.JDp16 = 9205357640488583168L;
            LSwgB lSwgB = this.wG8XtF;
            if (lSwgB != null) {
                ((UI_hq6Cz) lSwgB).whjgU();
                return;
            }
            return;
        }
        this.JDp16 = GXIrryl0.pCMOplmOO(SVzd8(), j);
        if (this.wG8XtF == null) {
            tDwmhV29();
        }
        LSwgB lSwgB2 = this.wG8XtF;
        if (lSwgB2 != null) {
            lSwgB2.f6rOkeW(this.JDp16, 9205357640488583168L);
        }
        GzHHoVv();
    }

    public final long SVzd8() {
        if (this.wDcZsq == null) {
            this.wDcZsq = EffectDef_lpDEzQ097.rj2oTU(new mlKLdAF(this, 2));
        }
        RYpepIW rYpepIW = this.wDcZsq;
        if (rYpepIW != null) {
            return ((GXIrryl0) rYpepIW.getValue()).f6rOkeW;
        }
        return 9205357640488583168L;
    }

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        IlzY9q();
        this.lfEweIeJ = EffectDef_kpF3wsvz.whjgU(0, 7, null);
        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, Pi26iq7t.ETXmI, new WorkMgr_EZX81a(this, (Skjdi) null, 9), 1);
    }

    @Override // defpackage.WC03US
    public final void WfEYtijf(S5IhT s5IhT) {
        this.YjE2wtb2.setValue(s5IhT);
    }

    @Override // defpackage.p2qBjXAnJ
    public final void YjE2wtb2(ve0l8Zy8R ve0l8zy8r) {
        ve0l8zy8r.ETXmI(mIliQjoMj.f6rOkeW, new mlKLdAF(this, 1));
    }

    @Override // defpackage.PncqM
    public final void bZnQgG(T77YT68 t77yt68) {
        t77yt68.whjgU();
        aUIWPV auiwpv = this.lfEweIeJ;
        if (auiwpv != null) {
            auiwpv.qLct9R1Ik(RHta768t.f6rOkeW);
        }
    }

    public final void tDwmhV29() {
        LSwgB lSwgB = this.wG8XtF;
        if (lSwgB != null) {
            ((UI_hq6Cz) lSwgB).whjgU();
        }
        View view = this.nccOKIk2y;
        if (view == null) {
            view = Timeline_lw0.RJNeFuOXC(this);
        }
        this.nccOKIk2y = view;
        RIs4oPKOG rIs4oPKOG = this.efpUr;
        if (rIs4oPKOG == null) {
            rIs4oPKOG = EffectDef_ts0.tGbU5au(this).rDKpR1;
        }
        this.efpUr = rIs4oPKOG;
        this.wG8XtF = this.u7AVZt5.whjgU(view, rIs4oPKOG);
        GzHHoVv();
    }
}
