package defpackage;

import java.util.HashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class kGSD9xLP {
    public final Set UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final k2pIL3F2 ul9uLJUM;
    public final String whjgU;

    public /* synthetic */ kGSD9xLP(String str, String str2, String str3, k2pIL3F2 k2pil3f2, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? k2pIL3F2.AUDIO : k2pil3f2, null, u3kuG.ADIKda);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kGSD9xLP)) {
            return false;
        }
        kGSD9xLP kgsd9xlp = (kGSD9xLP) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, kgsd9xlp.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, kgsd9xlp.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, kgsd9xlp.ezDzCv6) && this.ul9uLJUM == kgsd9xlp.ul9uLJUM && EffectDef_kpF3wsvz.efpUr(this.l844Z, kgsd9xlp.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, kgsd9xlp.UgSSdblux);
    }

    public final boolean f6rOkeW(HashMap hashMap, ObpsH obpsH) {
        obpsH.getClass();
        String str = this.l844Z;
        if (str == null) {
            return true;
        }
        Float f = (Float) hashMap.get(str);
        if (f == null) {
            uPO8W l844Z = obpsH.l844Z(str);
            f = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
            if (f == null) {
                return true;
            }
        }
        return this.UgSSdblux.contains(Integer.valueOf(Math.round(f.floatValue())));
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU);
        String str = this.ezDzCv6;
        int hashCode = (this.ul9uLJUM.hashCode() + ((ETXmI + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.l844Z;
        return this.UgSSdblux.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("LayerRefSpec(id=", this.f6rOkeW, ", label=", this.whjgU, ", group=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", kind=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", shownForChoice=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", shownForValues=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public kGSD9xLP(String str, String str2, String str3, k2pIL3F2 k2pil3f2, String str4, Set set) {
        str.getClass();
        k2pil3f2.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = k2pil3f2;
        this.l844Z = str4;
        this.UgSSdblux = set;
    }
}
