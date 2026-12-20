package defpackage;

/* loaded from: classes.dex */
public final class whm5RL9xi extends NQEN9 {
    public final String f6rOkeW;
    public final mNIwt whjgU;

    public whm5RL9xi(String str, mNIwt mniwt) {
        this.f6rOkeW = str;
        this.whjgU = mniwt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof whm5RL9xi)) {
            return false;
        }
        whm5RL9xi whm5rl9xi = (whm5RL9xi) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, whm5rl9xi.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, whm5rl9xi.whjgU);
    }

    @Override // defpackage.NQEN9
    public final mNIwt f6rOkeW() {
        return this.whjgU;
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        mNIwt mniwt = this.whjgU;
        return (hashCode + (mniwt != null ? mniwt.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return lwH0w.K9OlLG(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f6rOkeW, ')');
    }
}
