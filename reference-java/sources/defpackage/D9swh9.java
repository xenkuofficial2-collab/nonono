package defpackage;

/* loaded from: classes2.dex */
public final class D9swh9 {
    public final Float ezDzCv6;
    public final float f6rOkeW;
    public final Float ul9uLJUM;
    public final float whjgU;

    public D9swh9(float f, float f2, Float f3, Float f4) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D9swh9)) {
            return false;
        }
        D9swh9 d9swh9 = (D9swh9) obj;
        return Float.compare(this.f6rOkeW, d9swh9.f6rOkeW) == 0 && Float.compare(this.whjgU, d9swh9.whjgU) == 0 && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, d9swh9.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, d9swh9.ul9uLJUM);
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31);
        Float f = this.ezDzCv6;
        int hashCode = (whjgU + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.ul9uLJUM;
        return hashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "PadReadout(x=", ", y=", ", length=");
        LjzdkTaiR.append(this.ezDzCv6);
        LjzdkTaiR.append(", angle=");
        LjzdkTaiR.append(this.ul9uLJUM);
        LjzdkTaiR.append(")");
        return LjzdkTaiR.toString();
    }
}
