package defpackage;

/* loaded from: classes.dex */
public final class L1iBhssN extends EffectDef_s4 {
    public final xDn4fNikm BeCsUfuE;

    public L1iBhssN(xDn4fNikm xdn4fnikm) {
        this.BeCsUfuE = xdn4fnikm;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L1iBhssN) && this.BeCsUfuE.equals(((L1iBhssN) obj).BeCsUfuE);
    }

    public final int hashCode() {
        return this.BeCsUfuE.hashCode();
    }

    public final String toString() {
        return "Vertex(ref=" + this.BeCsUfuE + ")";
    }
}
