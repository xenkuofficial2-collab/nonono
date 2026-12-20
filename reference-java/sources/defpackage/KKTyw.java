package defpackage;

/* loaded from: classes.dex */
public final class KKTyw extends EffectDef_Vc02bE4 {
    public final xDn4fNikm efpUr;

    public KKTyw(xDn4fNikm xdn4fnikm) {
        xdn4fnikm.getClass();
        this.efpUr = xdn4fnikm;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KKTyw) && EffectDef_kpF3wsvz.efpUr(this.efpUr, ((KKTyw) obj).efpUr);
    }

    public final int hashCode() {
        return this.efpUr.hashCode();
    }

    public final String toString() {
        return "Vertex(ref=" + this.efpUr + ")";
    }

    @Override // defpackage.EffectDef_Vc02bE4
    public final xDn4fNikm u7AVZt5() {
        return this.efpUr;
    }
}
