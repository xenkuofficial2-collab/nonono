package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class MASAH {
    public final Boolean AAWjF6fH;
    public final String ADIKda;
    public final Boolean ETXmI;
    public final Double HFMOOd6dn;
    public final List LyrUgTu;
    public final String QVd7WzeM;
    public final Double UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final Double l844Z;
    public final Integer pCMOplmOO;
    public final Double ul9uLJUM;
    public final List wZgCypW;
    public final String whjgU;
    public final String yzolvGg;

    public MASAH(String str, String str2, String str3, Double d, Double d2, Double d3, Double d4, Integer num, String str4, Boolean bool, String str5, Boolean bool2, String str6, List list, List list2) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = d;
        this.l844Z = d2;
        this.UgSSdblux = d3;
        this.HFMOOd6dn = d4;
        this.pCMOplmOO = num;
        this.ADIKda = str4;
        this.AAWjF6fH = bool;
        this.QVd7WzeM = str5;
        this.ETXmI = bool2;
        this.yzolvGg = str6;
        this.LyrUgTu = list;
        this.wZgCypW = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MASAH)) {
            return false;
        }
        MASAH masah = (MASAH) obj;
        return this.f6rOkeW.equals(masah.f6rOkeW) && this.whjgU.equals(masah.whjgU) && this.ezDzCv6.equals(masah.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, masah.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, masah.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, masah.UgSSdblux) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, masah.HFMOOd6dn) && EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, masah.pCMOplmOO) && EffectDef_kpF3wsvz.efpUr(this.ADIKda, masah.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, masah.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, masah.QVd7WzeM) && EffectDef_kpF3wsvz.efpUr(this.ETXmI, masah.ETXmI) && EffectDef_kpF3wsvz.efpUr(this.yzolvGg, masah.yzolvGg) && EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, masah.LyrUgTu) && EffectDef_kpF3wsvz.efpUr(this.wZgCypW, masah.wZgCypW);
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6);
        Double d = this.ul9uLJUM;
        int hashCode = (ETXmI + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.l844Z;
        int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.UgSSdblux;
        int hashCode3 = (hashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.HFMOOd6dn;
        int hashCode4 = (hashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Integer num = this.pCMOplmOO;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.ADIKda;
        int hashCode6 = (hashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.AAWjF6fH;
        int hashCode7 = (hashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.QVd7WzeM;
        int hashCode8 = (hashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.ETXmI;
        int hashCode9 = (hashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.yzolvGg;
        int hashCode10 = (hashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.LyrUgTu;
        int hashCode11 = (hashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.wZgCypW;
        return hashCode11 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("PluginParamJson(id=", this.f6rOkeW, ", label=", this.whjgU, ", type=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", default=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", min=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", max=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", displayScale=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(", decimals=");
        kYyJL6z.append(this.pCMOplmOO);
        kYyJL6z.append(", group=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", holdOnly=");
        kYyJL6z.append(this.AAWjF6fH);
        kYyJL6z.append(", hiddenWhenOn=");
        kYyJL6z.append(this.QVd7WzeM);
        kYyJL6z.append(", angleTurns=");
        kYyJL6z.append(this.ETXmI);
        kYyJL6z.append(", shownForChoice=");
        kYyJL6z.append(this.yzolvGg);
        kYyJL6z.append(", shownForValues=");
        kYyJL6z.append(this.LyrUgTu);
        kYyJL6z.append(", options=");
        return cJndfciT.rj2oTU(kYyJL6z, this.wZgCypW, ")");
    }
}
