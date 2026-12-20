package defpackage;

/* loaded from: classes.dex */
public final class cqIpW5OJ extends EffectDef_s4 {
    public final xDn4fNikm BeCsUfuE;
    public final boolean jFnKp;

    public cqIpW5OJ(xDn4fNikm xdn4fnikm, boolean Ads_z) {
        this.BeCsUfuE = xdn4fnikm;
        this.jFnKp = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqIpW5OJ)) {
            return false;
        }
        cqIpW5OJ cqipw5oj = (cqIpW5OJ) obj;
        return this.BeCsUfuE.equals(cqipw5oj.BeCsUfuE) && this.jFnKp == cqipw5oj.jFnKp;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.jFnKp) + (this.BeCsUfuE.hashCode() * 31);
    }

    public final String toString() {
        return "Handle(ref=" + this.BeCsUfuE + ", out=" + this.jFnKp + ")";
    }
}
