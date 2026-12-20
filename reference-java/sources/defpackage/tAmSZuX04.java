package defpackage;

/* loaded from: classes.dex */
public final class tAmSZuX04 implements fMBjbmk, ec9d6tqP {
    public final DataModel_V5wTnZ f6rOkeW = EffectDef_lpDEzQ097.Nz1TwXGk(new zJauPX(0));
    public final zJauPX whjgU;

    public tAmSZuX04(zJauPX zjaupx) {
        this.whjgU = zjaupx;
    }

    @Override // defpackage.ec9d6tqP
    public final q5Ppg UgSSdblux() {
        return (q5Ppg) this.f6rOkeW.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tAmSZuX04) {
            return EffectDef_kpF3wsvz.efpUr(((tAmSZuX04) obj).whjgU, this.whjgU);
        }
        return false;
    }

    @Override // defpackage.ec9d6tqP
    public final wdpiQb getKey() {
        return EffectDef_vg0.UgSSdblux;
    }

    public final int hashCode() {
        return this.whjgU.hashCode();
    }

    @Override // defpackage.fMBjbmk
    public final void ul9uLJUM(vjDYg7 vjdyg7) {
        this.f6rOkeW.setValue(new ZCMrCxvb(this.whjgU, (q5Ppg) vjdyg7.whjgU(EffectDef_vg0.UgSSdblux)));
    }
}
