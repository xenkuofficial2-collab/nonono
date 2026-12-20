package defpackage;

/* loaded from: classes.dex */
public final class cOhUU {
    public final eLs9D HFMOOd6dn;
    public final float UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final String whjgU;

    public cOhUU(String str, String str2, String str3, float f, float f2, float f3, eLs9D els9d) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = f;
        this.l844Z = f2;
        this.UgSSdblux = f3;
        this.HFMOOd6dn = els9d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cOhUU)) {
            return false;
        }
        cOhUU cohuu = (cOhUU) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, cohuu.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, cohuu.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, cohuu.ezDzCv6) && Float.compare(this.ul9uLJUM, cohuu.ul9uLJUM) == 0 && Float.compare(this.l844Z, cohuu.l844Z) == 0 && Float.compare(this.UgSSdblux, cohuu.UgSSdblux) == 0 && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, cohuu.HFMOOd6dn);
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), 31), 31), 31);
        eLs9D els9d = this.HFMOOd6dn;
        return whjgU + (els9d == null ? 0 : els9d.hashCode());
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ExpressionParam(ownerId=", this.f6rOkeW, ", id=", this.whjgU, ", name=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", base=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", min=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.l844Z, ", max=", this.UgSSdblux, ", physics=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
