package defpackage;

/* loaded from: classes.dex */
public final class Iobgjo {
    public final rMiNPd ezDzCv6;
    public final String f6rOkeW;
    public final boolean ul9uLJUM;
    public final String whjgU;

    public Iobgjo(String str, String str2, rMiNPd rminpd, boolean Ads_z) {
        str.getClass();
        str2.getClass();
        rminpd.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = rminpd;
        this.ul9uLJUM = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Iobgjo)) {
            return false;
        }
        Iobgjo iobgjo = (Iobgjo) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, iobgjo.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, iobgjo.whjgU) && this.ezDzCv6 == iobgjo.ezDzCv6 && this.ul9uLJUM == iobgjo.ul9uLJUM;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ul9uLJUM) + ((this.ezDzCv6.hashCode() + cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU)) * 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ParentLayerOption(id=", this.f6rOkeW, ", name=", this.whjgU, ", type=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", eligible=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
