package defpackage;

/* loaded from: classes.dex */
public final class iwGtx {
    public final VjcHj f6rOkeW;
    public final VjcHj whjgU;

    public iwGtx(VjcHj vjcHj, VjcHj vjcHj2) {
        this.f6rOkeW = vjcHj;
        this.whjgU = vjcHj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwGtx)) {
            return false;
        }
        iwGtx iwgtx = (iwGtx) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, iwgtx.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, iwgtx.whjgU);
    }

    public final int hashCode() {
        VjcHj vjcHj = this.f6rOkeW;
        int hashCode = (vjcHj == null ? 0 : vjcHj.hashCode()) * 31;
        VjcHj vjcHj2 = this.whjgU;
        return hashCode + (vjcHj2 != null ? vjcHj2.hashCode() : 0);
    }

    public final String toString() {
        return "Icon(position=" + this.f6rOkeW + ", target=" + this.whjgU + ")";
    }
}
