package defpackage;

/* loaded from: classes.dex */
public final class UcXcJfg implements q5Ppg {
    public final q5Ppg f6rOkeW;
    public final q5Ppg whjgU;

    public UcXcJfg(q5Ppg q5ppg, q5Ppg q5ppg2) {
        this.f6rOkeW = q5ppg;
        this.whjgU = q5ppg2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UcXcJfg)) {
            return false;
        }
        UcXcJfg ucXcJfg = (UcXcJfg) obj;
        return EffectDef_kpF3wsvz.efpUr(ucXcJfg.f6rOkeW, this.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(ucXcJfg.whjgU, this.whjgU);
    }

    @Override // defpackage.q5Ppg
    public final int ezDzCv6(RIs4oPKOG rIs4oPKOG) {
        int ezDzCv6 = this.f6rOkeW.ezDzCv6(rIs4oPKOG) - this.whjgU.ezDzCv6(rIs4oPKOG);
        if (ezDzCv6 < 0) {
            return 0;
        }
        return ezDzCv6;
    }

    @Override // defpackage.q5Ppg
    public final int f6rOkeW(RIs4oPKOG rIs4oPKOG) {
        int f6rOkeW = this.f6rOkeW.f6rOkeW(rIs4oPKOG) - this.whjgU.f6rOkeW(rIs4oPKOG);
        if (f6rOkeW < 0) {
            return 0;
        }
        return f6rOkeW;
    }

    public final int hashCode() {
        return this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f6rOkeW + " - " + this.whjgU + ')';
    }

    @Override // defpackage.q5Ppg
    public final int ul9uLJUM(RIs4oPKOG rIs4oPKOG, bf7HG bf7hg) {
        int ul9uLJUM = this.f6rOkeW.ul9uLJUM(rIs4oPKOG, bf7hg) - this.whjgU.ul9uLJUM(rIs4oPKOG, bf7hg);
        if (ul9uLJUM < 0) {
            return 0;
        }
        return ul9uLJUM;
    }

    @Override // defpackage.q5Ppg
    public final int whjgU(RIs4oPKOG rIs4oPKOG, bf7HG bf7hg) {
        int whjgU = this.f6rOkeW.whjgU(rIs4oPKOG, bf7hg) - this.whjgU.whjgU(rIs4oPKOG, bf7hg);
        if (whjgU < 0) {
            return 0;
        }
        return whjgU;
    }
}
