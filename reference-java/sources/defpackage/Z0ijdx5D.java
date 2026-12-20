package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Z0ijdx5D {
    public final boolean AAWjF6fH;
    public final boolean ADIKda;
    public final float HFMOOd6dn;
    public final float QVd7WzeM;
    public final float UgSSdblux;
    public final List ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final float pCMOplmOO;
    public final List ul9uLJUM;
    public final String whjgU;

    public Z0ijdx5D(String str, String str2, List list, List list2, float f, float f2, float f3, float f4, boolean Ads_z, boolean z2, float f5) {
        int nextInt;
        int intValue;
        str.getClass();
        str2.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = list;
        this.ul9uLJUM = list2;
        this.l844Z = f;
        this.UgSSdblux = f2;
        this.HFMOOd6dn = f3;
        this.pCMOplmOO = f4;
        this.ADIKda = Ads_z;
        this.AAWjF6fH = z2;
        this.QVd7WzeM = f5;
        int length = str.length();
        if (1 <= length && length < 17) {
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (('a' > charAt || charAt >= '{') && ('0' > charAt || charAt >= ':')) {
                        break;
                    } else {
                        i++;
                    }
                } else if (!FrFCZD.M2b6zB(str2) && str2.length() <= 80) {
                    int size = list.size();
                    if (1 <= size && size < 257) {
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            loop1: while (it.hasNext()) {
                                String str3 = (String) it.next();
                                str3.getClass();
                                if (str3.length() <= 0) {
                                    break;
                                }
                                for (int i2 = 0; i2 < str3.length(); i2++) {
                                    if (!Character.isDigit(str3.charAt(i2))) {
                                        break loop1;
                                    }
                                }
                            }
                        }
                        if (BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(this.ezDzCv6)).size() == this.ezDzCv6.size()) {
                            if (this.ul9uLJUM.size() == this.ezDzCv6.size()) {
                                Iterable udFZ2CUi = oq9Xze3p.udFZ2CUi(this.ul9uLJUM);
                                if (!(udFZ2CUi instanceof Collection) || !((Collection) udFZ2CUi).isEmpty()) {
                                    Iterator it2 = udFZ2CUi.iterator();
                                    do {
                                        vga4y9f vga4y9fVar = (vga4y9f) it2;
                                        if (vga4y9fVar.QVd7WzeM) {
                                            nextInt = vga4y9fVar.nextInt();
                                            intValue = ((Number) this.ul9uLJUM.get(nextInt)).intValue();
                                            if (-1 > intValue) {
                                                break;
                                            }
                                        }
                                    } while (intValue < nextInt);
                                }
                                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(Float.valueOf(this.l844Z), Float.valueOf(this.UgSSdblux), Float.valueOf(this.HFMOOd6dn), Float.valueOf(this.QVd7WzeM));
                                if (!w1oFEcp8.isEmpty()) {
                                    Iterator it3 = w1oFEcp8.iterator();
                                    while (it3.hasNext()) {
                                        float floatValue = ((Number) it3.next()).floatValue();
                                        if (Math.abs(floatValue) > Float.MAX_VALUE || TimelineKeyframeEngine.ezDzCv6 > floatValue || floatValue > 100.0f) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            throw null;
                                        }
                                    }
                                }
                                if (Math.abs(this.pCMOplmOO) <= Float.MAX_VALUE) {
                                    float f6 = this.pCMOplmOO;
                                    if (TimelineKeyframeEngine.ezDzCv6 <= f6 && f6 <= 20000.0f) {
                                        return;
                                    }
                                }
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                throw null;
                            }
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            throw null;
                        }
                    }
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public static Z0ijdx5D f6rOkeW(Z0ijdx5D z0ijdx5D, String str, float f, float f2, float f3, float f4, boolean Ads_z, boolean z2, float f5, int i) {
        String str2 = z0ijdx5D.f6rOkeW;
        if ((i & 2) != 0) {
            str = z0ijdx5D.whjgU;
        }
        String str3 = str;
        List list = z0ijdx5D.ezDzCv6;
        List list2 = z0ijdx5D.ul9uLJUM;
        if ((i & 16) != 0) {
            f = z0ijdx5D.l844Z;
        }
        float f6 = f;
        float UI_f7 = (i & 32) != 0 ? z0ijdx5D.UgSSdblux : f2;
        float f8 = (i & 64) != 0 ? z0ijdx5D.HFMOOd6dn : f3;
        float Ads_f9 = (i & Token.CATCH) != 0 ? z0ijdx5D.pCMOplmOO : f4;
        boolean z3 = (i & 256) != 0 ? z0ijdx5D.ADIKda : Ads_z;
        boolean Ads_z4 = (i & 512) != 0 ? z0ijdx5D.AAWjF6fH : z2;
        float f10 = (i & 1024) != 0 ? z0ijdx5D.QVd7WzeM : f5;
        z0ijdx5D.getClass();
        str2.getClass();
        str3.getClass();
        return new Z0ijdx5D(str2, str3, list, list2, f6, UI_f7, f8, Ads_f9, z3, Ads_z4, f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z0ijdx5D)) {
            return false;
        }
        Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, z0ijdx5D.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, z0ijdx5D.whjgU) && this.ezDzCv6.equals(z0ijdx5D.ezDzCv6) && this.ul9uLJUM.equals(z0ijdx5D.ul9uLJUM) && Float.compare(this.l844Z, z0ijdx5D.l844Z) == 0 && Float.compare(this.UgSSdblux, z0ijdx5D.UgSSdblux) == 0 && Float.compare(this.HFMOOd6dn, z0ijdx5D.HFMOOd6dn) == 0 && Float.compare(this.pCMOplmOO, z0ijdx5D.pCMOplmOO) == 0 && this.ADIKda == z0ijdx5D.ADIKda && this.AAWjF6fH == z0ijdx5D.AAWjF6fH && Float.compare(this.QVd7WzeM, z0ijdx5D.QVd7WzeM) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.QVd7WzeM) + cJndfciT.yzolvGg(cJndfciT.yzolvGg(lwH0w.whjgU(this.pCMOplmOO, lwH0w.whjgU(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, x81uH1X.l844Z(x81uH1X.l844Z(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), this.ezDzCv6, 31), this.ul9uLJUM, 31), 31), 31), 31), 31), 31, this.ADIKda), 31, this.AAWjF6fH);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelSpring(id=", this.f6rOkeW, ", name=", this.whjgU, ", bones=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", parents=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", stiffness=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.l844Z, ", drag=", this.UgSSdblux, ", gravity=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.HFMOOd6dn, ", radius=", this.pCMOplmOO, ", collide=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", enabled=");
        kYyJL6z.append(this.AAWjF6fH);
        kYyJL6z.append(", weight=");
        return H6OWkXZ5h.v1apS(kYyJL6z, this.QVd7WzeM, ")");
    }
}
