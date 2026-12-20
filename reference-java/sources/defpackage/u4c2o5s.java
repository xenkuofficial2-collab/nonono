package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class u4c2o5s {
    public final Map AAWjF6fH;
    public final Map ADIKda;
    public final Double ETXmI;
    public final List HFMOOd6dn;
    public final String QVd7WzeM;
    public final List UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final List l844Z;
    public final ArrayList pCMOplmOO;
    public final List ul9uLJUM;
    public final String whjgU;

    public u4c2o5s(String str, String str2, String str3, List list, List list2, List list3, List list4, ArrayList arrayList, Map map, Map map2, String str4, Double d) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = list;
        this.l844Z = list2;
        this.UgSSdblux = list3;
        this.HFMOOd6dn = list4;
        this.pCMOplmOO = arrayList;
        this.ADIKda = map;
        this.AAWjF6fH = map2;
        this.QVd7WzeM = str4;
        this.ETXmI = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u4c2o5s)) {
            return false;
        }
        u4c2o5s u4c2o5sVar = (u4c2o5s) obj;
        return this.f6rOkeW.equals(u4c2o5sVar.f6rOkeW) && this.whjgU.equals(u4c2o5sVar.whjgU) && this.ezDzCv6.equals(u4c2o5sVar.ezDzCv6) && this.ul9uLJUM.equals(u4c2o5sVar.ul9uLJUM) && this.l844Z.equals(u4c2o5sVar.l844Z) && this.UgSSdblux.equals(u4c2o5sVar.UgSSdblux) && this.HFMOOd6dn.equals(u4c2o5sVar.HFMOOd6dn) && this.pCMOplmOO.equals(u4c2o5sVar.pCMOplmOO) && this.ADIKda.equals(u4c2o5sVar.ADIKda) && this.AAWjF6fH.equals(u4c2o5sVar.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, u4c2o5sVar.QVd7WzeM) && EffectDef_kpF3wsvz.efpUr(this.ETXmI, u4c2o5sVar.ETXmI);
    }

    public final int hashCode() {
        int LyrUgTu = cJndfciT.LyrUgTu(this.AAWjF6fH, cJndfciT.LyrUgTu(this.ADIKda, (this.pCMOplmOO.hashCode() + x81uH1X.l844Z(x81uH1X.l844Z(x81uH1X.l844Z(x81uH1X.l844Z(cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), this.ul9uLJUM, 31), this.l844Z, 31), this.UgSSdblux, 31), this.HFMOOd6dn, 31)) * 31, 31), 31);
        String str = this.QVd7WzeM;
        int hashCode = (LyrUgTu + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.ETXmI;
        return hashCode + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("PluginEffectJson(id=", this.f6rOkeW, ", name=", this.whjgU, ", category=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", params=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", colors=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", points=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", presets=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(", passes=");
        kYyJL6z.append(this.pCMOplmOO);
        kYyJL6z.append(", newInstanceValues=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", thumbnailValues=");
        kYyJL6z.append(this.AAWjF6fH);
        kYyJL6z.append(", thumbnailStyle=");
        kYyJL6z.append(this.QVd7WzeM);
        kYyJL6z.append(", thumbnailInset=");
        kYyJL6z.append(this.ETXmI);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
