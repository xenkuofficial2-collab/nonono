package defpackage;

import androidx.compose.material3.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_ClAra extends WPeoRG implements iYGErAw52 {
    public fz3a4 LjzdkTaiR;
    public float YjE2wtb2;
    public trRDpaY efpUr;
    public boolean kYyJL6z;
    public boolean nccOKIk2y;
    public xrwK4I u7AVZt5;
    public float wDcZsq;
    public trRDpaY wG8XtF;

    @Override // defpackage.WPeoRG
    public final void UwABhz() {
        EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new WorkMgr_EZX81a(this, (Skjdi) null, 24), 3);
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        float f = EffectDef_merbN6e.rDKpR1;
        int i = 0;
        int i2 = 1;
        float JYycKj = fcxfHPJn.JYycKj(this.nccOKIk2y ? EffectDef_merbN6e.efpUr : ((udni3or.ezDzCv6(uj7tU9.pCMOplmOO(j)) != 0 && udni3or.qLct9R1Ik(uj7tU9.HFMOOd6dn(j)) != 0) || this.kYyJL6z) ? MediaCodec_X5PRUel.f6rOkeW : MediaCodec_X5PRUel.whjgU);
        trRDpaY trrdpay = this.wG8XtF;
        int floatValue = (int) (trrdpay != null ? ((Number) trrdpay.ul9uLJUM()).floatValue() : JYycKj);
        if (!((floatValue >= 0) & (floatValue >= 0))) {
            Fdx0M1wO.f6rOkeW("width and height must be >= 0");
        }
        uOT3x3828 efpUr = udni3or.efpUr(WbezOwy.pCMOplmOO(floatValue, floatValue, floatValue, floatValue));
        float JYycKj2 = fcxfHPJn.JYycKj((MediaCodec_X5PRUel.ul9uLJUM - fcxfHPJn.A05T2PMh(JYycKj)) / 2.0f);
        float JYycKj3 = fcxfHPJn.JYycKj((MediaCodec_X5PRUel.ezDzCv6 - MediaCodec_X5PRUel.f6rOkeW) - MediaCodec_X5PRUel.l844Z);
        boolean Ads_z = this.nccOKIk2y;
        if (Ads_z && this.kYyJL6z) {
            JYycKj2 = JYycKj3 - fcxfHPJn.JYycKj(f);
        } else if (Ads_z && !this.kYyJL6z) {
            JYycKj2 = fcxfHPJn.JYycKj(f);
        } else if (this.kYyJL6z) {
            JYycKj2 = JYycKj3;
        }
        trRDpaY trrdpay2 = this.wG8XtF;
        Skjdi skjdi = null;
        if (!EffectDef_kpF3wsvz.u7AVZt5(trrdpay2 != null ? (Float) trrdpay2.l844Z.getValue() : null, JYycKj)) {
            EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new PoseTrack_iKOj0lx5Y(this, JYycKj, skjdi, i), 3);
        }
        trRDpaY trrdpay3 = this.efpUr;
        if (!EffectDef_kpF3wsvz.u7AVZt5(trrdpay3 != null ? (Float) trrdpay3.l844Z.getValue() : null, JYycKj2)) {
            EffectDef_kpF3wsvz.udFZ2CUi(Wfzx5PyIL(), null, null, new PoseTrack_iKOj0lx5Y(this, JYycKj2, skjdi, i2), 3);
        }
        if (Float.isNaN(this.wDcZsq) && Float.isNaN(this.YjE2wtb2)) {
            this.wDcZsq = JYycKj;
            this.YjE2wtb2 = JYycKj2;
        }
        return fcxfHPJn.Kw4VCW3(floatValue, floatValue, LQieKsISC.ADIKda, new zHCuvYh(efpUr, this, JYycKj2));
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }
}
