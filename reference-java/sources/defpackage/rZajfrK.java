package defpackage;

/* loaded from: classes2.dex */
public final class rZajfrK {
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final Integer ul9uLJUM;
    public final String whjgU;

    public rZajfrK(String str, String str2, String str3, Integer num) {
        str2.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rZajfrK)) {
            return false;
        }
        rZajfrK rzajfrk = (rZajfrK) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, rzajfrk.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, rzajfrk.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, rzajfrk.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, rzajfrk.ul9uLJUM);
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU);
        String str = this.ezDzCv6;
        int hashCode = (ETXmI + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.ul9uLJUM;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("PluginIssue(code=", this.f6rOkeW, ", message=", this.whjgU, ", file=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", line=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public /* synthetic */ rZajfrK(String str, String str2, int i, String str3) {
        this(str, str2, (i & 4) != 0 ? null : str3, (Integer) null);
    }
}
