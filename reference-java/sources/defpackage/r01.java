package defpackage;

/* loaded from: classes2.dex */
public final class r01 implements p01 {
    public final f11 f6rOkeW;
    public final long whjgU;

    public r01(f11 f11Var, long j) {
        this.f6rOkeW = f11Var;
        this.whjgU = j;
    }

    @Override // defpackage.p01
    public final boolean f6rOkeW(hx0 hx0Var) {
        f11 f11Var = this.f6rOkeW;
        if (hx0Var == null || hx0Var.equals(hx0.lfEweIeJ())) {
            f11Var.whjgU(20204);
            return false;
        }
        if (EffectDef_sTjtLM2WD.nxY6Wnl((short) hx0Var.efpUr().nccOKIk2y().nccOKIk2y(), hx0Var.efpUr().nccOKIk2y().efpUr(), EffectDef_swMCD5Wa.rDKpR1())) {
            return true;
        }
        f11Var.whjgU(20206);
        return false;
    }

    @Override // defpackage.p01
    public final boolean whjgU(hx0 hx0Var) {
        f11 f11Var = this.f6rOkeW;
        if (hx0Var == null || hx0Var.equals(hx0.lfEweIeJ())) {
            f11Var.whjgU(20202);
            return true;
        }
        if (!EffectDef_sTjtLM2WD.nxY6Wnl((short) hx0Var.efpUr().nccOKIk2y().nccOKIk2y(), hx0Var.efpUr().nccOKIk2y().efpUr(), EffectDef_swMCD5Wa.rDKpR1())) {
            f11Var.whjgU(20205);
            return true;
        }
        boolean Ads_z = hx0Var.efpUr().wG8XtF() - System.currentTimeMillis() <= this.whjgU;
        if (Ads_z) {
            f11Var.whjgU(20203);
        }
        return Ads_z;
    }
}
