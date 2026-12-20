package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class l7wYZH {
    public final Map HFMOOd6dn;
    public final boolean UgSSdblux;
    public final List ezDzCv6;
    public final String f6rOkeW;
    public final jKjpnh l844Z;
    public final EXaioM pCMOplmOO;
    public final etFoia ul9uLJUM;
    public final String whjgU;

    public l7wYZH(String str, String str2, List list, etFoia etfoia, jKjpnh jkjpnh, boolean Ads_z, Map map, EXaioM eXaioM) {
        str2.getClass();
        list.getClass();
        etfoia.getClass();
        jkjpnh.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = list;
        this.ul9uLJUM = etfoia;
        this.l844Z = jkjpnh;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = map;
        this.pCMOplmOO = eXaioM;
    }

    public static l7wYZH f6rOkeW(l7wYZH l7wyzh, String str, String str2, List list, etFoia etfoia, jKjpnh jkjpnh, boolean Ads_z, Map map, EXaioM eXaioM, int i) {
        if ((i & 1) != 0) {
            str = l7wyzh.f6rOkeW;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = l7wyzh.whjgU;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            list = l7wyzh.ezDzCv6;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            etfoia = l7wyzh.ul9uLJUM;
        }
        etFoia etfoia2 = etfoia;
        if ((i & 16) != 0) {
            jkjpnh = l7wyzh.l844Z;
        }
        jKjpnh jkjpnh2 = jkjpnh;
        if ((i & 32) != 0) {
            Ads_z = l7wyzh.UgSSdblux;
        }
        boolean z2 = Ads_z;
        Map map2 = (i & 64) != 0 ? l7wyzh.HFMOOd6dn : map;
        EXaioM eXaioM2 = (i & Token.CATCH) != 0 ? l7wyzh.pCMOplmOO : eXaioM;
        l7wyzh.getClass();
        str3.getClass();
        str4.getClass();
        list2.getClass();
        etfoia2.getClass();
        jkjpnh2.getClass();
        map2.getClass();
        return new l7wYZH(str3, str4, list2, etfoia2, jkjpnh2, z2, map2, eXaioM2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7wYZH)) {
            return false;
        }
        l7wYZH l7wyzh = (l7wYZH) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, l7wyzh.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, l7wyzh.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, l7wyzh.ezDzCv6) && this.ul9uLJUM == l7wyzh.ul9uLJUM && this.l844Z == l7wyzh.l844Z && this.UgSSdblux == l7wyzh.UgSSdblux && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, l7wyzh.HFMOOd6dn) && EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, l7wyzh.pCMOplmOO);
    }

    public final boolean ezDzCv6() {
        if (this.l844Z == jKjpnh.NONE) {
            return false;
        }
        EXaioM eXaioM = this.pCMOplmOO;
        return eXaioM != null ? eXaioM.whjgU != null : !whjgU().isEmpty();
    }

    public final int hashCode() {
        int LyrUgTu = cJndfciT.LyrUgTu(this.HFMOOd6dn, cJndfciT.yzolvGg((this.l844Z.hashCode() + ((this.ul9uLJUM.hashCode() + x81uH1X.l844Z(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), this.ezDzCv6, 31)) * 31)) * 31, 31, this.UgSSdblux), 31);
        EXaioM eXaioM = this.pCMOplmOO;
        return LyrUgTu + (eXaioM == null ? 0 : eXaioM.hashCode());
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("LayerMask(id=", this.f6rOkeW, ", name=", this.whjgU, ", contours=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", fillRule=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", mode=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", inverted=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", params=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(", roto=");
        kYyJL6z.append(this.pCMOplmOO);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final boolean ul9uLJUM() {
        return this.pCMOplmOO != null;
    }

    public final ArrayList whjgU() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.ezDzCv6) {
            List<VlqFMIt> list = ((TIe1hOChq) obj).f6rOkeW;
            if (list.size() < 3) {
                if (list.size() == 2 && !list.isEmpty()) {
                    for (VlqFMIt vlqFMIt : list) {
                        if (!vlqFMIt.whjgU() && !vlqFMIt.ezDzCv6()) {
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public /* synthetic */ l7wYZH(String str, List list, EXaioM eXaioM, int i) {
        this(EffectDef_yk.UhKhm3qDn(), str, (i & 4) != 0 ? iSrlW8ZYG.ADIKda : list, etFoia.NON_ZERO, jKjpnh.ADD, false, LQieKsISC.ADIKda, (i & Token.CATCH) != 0 ? null : eXaioM);
    }
}
