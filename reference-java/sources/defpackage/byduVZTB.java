package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class byduVZTB {
    public final float HFMOOd6dn;
    public final float UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final boolean pCMOplmOO;
    public final boolean ul9uLJUM;
    public final String whjgU;

    public /* synthetic */ byduVZTB(float f, float f2, float f3, int i, String str, String str2, String str3) {
        this(str, str2, str3, false, f, (i & 32) != 0 ? TimelineKeyframeEngine.ezDzCv6 : f2, (i & 64) != 0 ? 1.0f : f3, (i & Token.CATCH) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof byduVZTB)) {
            return false;
        }
        byduVZTB byduvztb = (byduVZTB) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, byduvztb.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, byduvztb.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, byduvztb.ezDzCv6) && this.ul9uLJUM == byduvztb.ul9uLJUM && Float.compare(this.l844Z, byduvztb.l844Z) == 0 && Float.compare(this.UgSSdblux, byduvztb.UgSSdblux) == 0 && Float.compare(this.HFMOOd6dn, byduvztb.HFMOOd6dn) == 0 && this.pCMOplmOO == byduvztb.pCMOplmOO;
    }

    public final String f6rOkeW() {
        return this.f6rOkeW;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.pCMOplmOO) + lwH0w.whjgU(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, cJndfciT.yzolvGg(cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), 31, this.ul9uLJUM), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelEditProperty(channelId=", this.f6rOkeW, ", ownerId=", this.whjgU, ", paramId=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", material=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", base=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.l844Z, ", min=", this.UgSSdblux, ", max=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(", holdOnly=");
        kYyJL6z.append(this.pCMOplmOO);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final boolean whjgU() {
        return this.pCMOplmOO;
    }

    public byduVZTB(String str, String str2, String str3, boolean Ads_z, float f, float f2, float f3, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = Ads_z;
        this.l844Z = f;
        this.UgSSdblux = f2;
        this.HFMOOd6dn = f3;
        this.pCMOplmOO = z2;
    }
}
