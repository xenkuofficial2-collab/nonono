package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class kwxop {
    public final boolean HFMOOd6dn;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final Map l844Z;
    public final Map ul9uLJUM;
    public final String whjgU;

    public kwxop(String str, String str2, String str3, Map map, Map map2, String str4, boolean Ads_z) {
        str2.getClass();
        str3.getClass();
        map.getClass();
        map2.getClass();
        str4.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = map;
        this.l844Z = map2;
        this.UgSSdblux = str4;
        this.HFMOOd6dn = Ads_z;
        if (FrFCZD.M2b6zB(str) || FrFCZD.EdgpIq(str, ':')) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (!oq9Xze3p.w1oFEcp8("standard", "matcap", "toon", "unlit").contains(str3)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (!oq9Xze3p.w1oFEcp8("OPAQUE", "MASK", "BLEND").contains(str4)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        if (map.size() <= 64) {
            Collection values = map.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    if (Math.abs(((Number) it.next()).floatValue()) > Float.MAX_VALUE) {
                        break;
                    }
                }
            }
            if (this.l844Z.size() <= 8) {
                return;
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public static kwxop f6rOkeW(kwxop kwxopVar, String str, String str2, String str3, Map map, Map map2, String str4, boolean Ads_z, int i) {
        if ((i & 1) != 0) {
            str = kwxopVar.f6rOkeW;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = kwxopVar.whjgU;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = kwxopVar.ezDzCv6;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            map = kwxopVar.ul9uLJUM;
        }
        Map map3 = map;
        if ((i & 16) != 0) {
            map2 = kwxopVar.l844Z;
        }
        Map map4 = map2;
        if ((i & 32) != 0) {
            str4 = kwxopVar.UgSSdblux;
        }
        String str8 = str4;
        if ((i & 64) != 0) {
            Ads_z = kwxopVar.HFMOOd6dn;
        }
        kwxopVar.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        map3.getClass();
        map4.getClass();
        str8.getClass();
        return new kwxop(str5, str6, str7, map3, map4, str8, Ads_z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kwxop)) {
            return false;
        }
        kwxop kwxopVar = (kwxop) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, kwxopVar.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, kwxopVar.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, kwxopVar.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, kwxopVar.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, kwxopVar.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, kwxopVar.UgSSdblux) && this.HFMOOd6dn == kwxopVar.HFMOOd6dn;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.HFMOOd6dn) + cJndfciT.ETXmI(cJndfciT.LyrUgTu(this.l844Z, cJndfciT.LyrUgTu(this.ul9uLJUM, cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), 31), 31), 31, this.UgSSdblux);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelMaterial(id=", this.f6rOkeW, ", name=", this.whjgU, ", shader=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", values=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", textures=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", alphaMode=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", doubleSided=");
        return x81uH1X.K9OlLG(kYyJL6z, this.HFMOOd6dn, ")");
    }

    public final Map whjgU() {
        return this.l844Z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ kwxop(String str, String str2, String str3, Map map, Map map2, String str4, int i) {
        this(str, r2, r3, r10 != 0 ? r11 : map, (i & 16) != 0 ? r11 : map2, (i & 32) != 0 ? "OPAQUE" : str4, false);
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "standard" : str3;
        int i2 = i & 8;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
    }
}
