package defpackage;

/* loaded from: classes.dex */
public final class JwzOHoI {
    public final Double HFMOOd6dn;
    public final String UgSSdblux;
    public final Integer ezDzCv6;
    public final String f6rOkeW;
    public final Boolean l844Z;
    public final Boolean ul9uLJUM;
    public final Double whjgU;

    public JwzOHoI(String str, Double d, Integer num, Boolean bool, Boolean bool2, String str2, Double d2) {
        this.f6rOkeW = str;
        this.whjgU = d;
        this.ezDzCv6 = num;
        this.ul9uLJUM = bool;
        this.l844Z = bool2;
        this.UgSSdblux = str2;
        this.HFMOOd6dn = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JwzOHoI)) {
            return false;
        }
        JwzOHoI jwzOHoI = (JwzOHoI) obj;
        return this.f6rOkeW.equals(jwzOHoI.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, jwzOHoI.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, jwzOHoI.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, jwzOHoI.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, jwzOHoI.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, jwzOHoI.UgSSdblux) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, jwzOHoI.HFMOOd6dn);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        Double d = this.whjgU;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.ezDzCv6;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.ul9uLJUM;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.l844Z;
        int hashCode5 = (hashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.UgSSdblux;
        int hashCode6 = (hashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Double d2 = this.HFMOOd6dn;
        return hashCode6 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "PluginPassJson(shader=" + this.f6rOkeW + ", scale=" + this.whjgU + ", prevPass=" + this.ezDzCv6 + ", floatTarget=" + this.ul9uLJUM + ", compOctaves=" + this.l844Z + ", requiredParam=" + this.UgSSdblux + ", requiredMinimum=" + this.HFMOOd6dn + ")";
    }
}
