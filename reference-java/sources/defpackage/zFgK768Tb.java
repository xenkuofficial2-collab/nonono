package defpackage;

/* loaded from: classes2.dex */
public final class zFgK768Tb {
    public final boolean UgSSdblux;
    public final long ezDzCv6;
    public final String f6rOkeW;
    public final boolean l844Z;
    public final boolean ul9uLJUM;
    public final String whjgU;

    public zFgK768Tb(String str, String str2, long j, boolean Ads_z, boolean z2, int i) {
        Ads_z = (i & 8) != 0 ? false : Ads_z;
        z2 = (i & 16) != 0 ? true : z2;
        boolean z3 = (i & 32) != 0;
        str.getClass();
        str2.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = j;
        this.ul9uLJUM = Ads_z;
        this.l844Z = z2;
        this.UgSSdblux = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zFgK768Tb)) {
            return false;
        }
        zFgK768Tb zfgk768tb = (zFgK768Tb) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, zfgk768tb.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, zfgk768tb.whjgU) && this.ezDzCv6 == zfgk768tb.ezDzCv6 && this.ul9uLJUM == zfgk768tb.ul9uLJUM && this.l844Z == zfgk768tb.l844Z && this.UgSSdblux == zfgk768tb.UgSSdblux;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.UgSSdblux) + cJndfciT.yzolvGg(cJndfciT.yzolvGg(x81uH1X.UgSSdblux(this.ezDzCv6, cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31), 31, this.ul9uLJUM), 31, this.l844Z);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ColorPickerTarget(id=", this.f6rOkeW, ", label=", this.whjgU, ", color=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", allowNone=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", hasAlpha=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", zeroIsUnset=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
