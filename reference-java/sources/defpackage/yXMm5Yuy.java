package defpackage;

/* loaded from: classes.dex */
public final class yXMm5Yuy implements EFNhD8tqv, fMBjbmk, ec9d6tqP {
    public final DataModel_V5wTnZ ezDzCv6;
    public final q5Ppg f6rOkeW;
    public final DataModel_V5wTnZ whjgU;

    public yXMm5Yuy(q5Ppg q5ppg) {
        this.f6rOkeW = q5ppg;
        this.whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(q5ppg);
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(q5ppg);
    }

    @Override // defpackage.ec9d6tqP
    public final q5Ppg UgSSdblux() {
        return (q5Ppg) this.ezDzCv6.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yXMm5Yuy) {
            return EffectDef_kpF3wsvz.efpUr(((yXMm5Yuy) obj).f6rOkeW, this.f6rOkeW);
        }
        return false;
    }

    @Override // defpackage.EFNhD8tqv
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        DataModel_V5wTnZ v5wTnZ = this.whjgU;
        int ul9uLJUM = ((q5Ppg) v5wTnZ.getValue()).ul9uLJUM(fcxfHPJn, fcxfHPJn.getLayoutDirection());
        int f6rOkeW = ((q5Ppg) v5wTnZ.getValue()).f6rOkeW(fcxfHPJn);
        int whjgU = ((q5Ppg) v5wTnZ.getValue()).whjgU(fcxfHPJn, fcxfHPJn.getLayoutDirection()) + ul9uLJUM;
        int ezDzCv6 = ((q5Ppg) v5wTnZ.getValue()).ezDzCv6(fcxfHPJn) + f6rOkeW;
        uOT3x3828 efpUr = udni3or.efpUr(WbezOwy.ADIKda(j, -whjgU, -ezDzCv6));
        return fcxfHPJn.Kw4VCW3(WbezOwy.HFMOOd6dn(efpUr.ADIKda + whjgU, j), WbezOwy.UgSSdblux(efpUr.AAWjF6fH + ezDzCv6, j), LQieKsISC.ADIKda, new BGFxbl(efpUr, ul9uLJUM, f6rOkeW, 0));
    }

    @Override // defpackage.ec9d6tqP
    public final wdpiQb getKey() {
        return EffectDef_vg0.UgSSdblux;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.fMBjbmk
    public final void ul9uLJUM(vjDYg7 vjdyg7) {
        q5Ppg q5ppg = (q5Ppg) vjdyg7.whjgU(EffectDef_vg0.UgSSdblux);
        q5Ppg q5ppg2 = this.f6rOkeW;
        this.whjgU.setValue(new UcXcJfg(q5ppg2, q5ppg));
        this.ezDzCv6.setValue(new ZCMrCxvb(q5ppg, q5ppg2));
    }
}
