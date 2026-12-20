package defpackage;

/* loaded from: classes.dex */
public final class zTqZADWNS {
    public final iE1Yf3yp f6rOkeW;
    public final Integer whjgU;

    public zTqZADWNS(iE1Yf3yp ie1yf3yp, Integer num) {
        this.f6rOkeW = ie1yf3yp;
        this.whjgU = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zTqZADWNS)) {
            return false;
        }
        zTqZADWNS ztqzadwns = (zTqZADWNS) obj;
        return this.f6rOkeW.equals(ztqzadwns.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, ztqzadwns.whjgU);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        Integer num = this.whjgU;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Key(stamp=" + this.f6rOkeW + ", clip=" + this.whjgU + ")";
    }
}
