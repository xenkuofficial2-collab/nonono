package defpackage;

/* loaded from: classes.dex */
public final class cNbomBmrU implements mcuUQ {
    public final mcuUQ f6rOkeW;
    public final VNaCvmTkS whjgU;

    public cNbomBmrU(mcuUQ mcuuq) {
        mcuuq.getClass();
        this.f6rOkeW = mcuuq;
        this.whjgU = new VNaCvmTkS(mcuuq.ul9uLJUM());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && cNbomBmrU.class == obj.getClass() && EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((cNbomBmrU) obj).f6rOkeW);
    }

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        if (yAHK1u.QVd7WzeM()) {
            return yAHK1u.LyrUgTu(this.f6rOkeW);
        }
        return null;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return this.whjgU;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        if (obj != null) {
            bpNwn.ETXmI(this.f6rOkeW, obj);
        } else {
            bpNwn.ADIKda();
        }
    }
}
