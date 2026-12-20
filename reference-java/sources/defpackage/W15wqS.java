package defpackage;

/* loaded from: classes.dex */
public final class W15wqS extends EffectDef_t4 {
    public final xDn4fNikm K9OlLG;

    public W15wqS(xDn4fNikm xdn4fnikm) {
        this.K9OlLG = xdn4fnikm;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W15wqS) && this.K9OlLG.equals(((W15wqS) obj).K9OlLG);
    }

    public final int hashCode() {
        return this.K9OlLG.hashCode();
    }

    public final String toString() {
        return "Vertex(ref=" + this.K9OlLG + ")";
    }
}
