package defpackage;

/* loaded from: classes.dex */
public final class Zddpd {
    public final rMiNPd ezDzCv6;
    public final String f6rOkeW;
    public final boolean l844Z;
    public final boolean ul9uLJUM;
    public final String whjgU;

    public Zddpd(String str, String str2, rMiNPd rminpd, boolean Ads_z, boolean z2) {
        str.getClass();
        str2.getClass();
        rminpd.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = rminpd;
        this.ul9uLJUM = Ads_z;
        this.l844Z = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Zddpd)) {
            return false;
        }
        Zddpd zddpd = (Zddpd) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, zddpd.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, zddpd.whjgU) && this.ezDzCv6 == zddpd.ezDzCv6 && this.ul9uLJUM == zddpd.ul9uLJUM && this.l844Z == zddpd.l844Z;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.l844Z) + cJndfciT.yzolvGg((this.ezDzCv6.hashCode() + cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU)) * 31, 31, this.ul9uLJUM);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("SceneMemberRow(id=", this.f6rOkeW, ", name=", this.whjgU, ", type=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", isText3D=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", selected=");
        return x81uH1X.K9OlLG(kYyJL6z, this.l844Z, ")");
    }
}
