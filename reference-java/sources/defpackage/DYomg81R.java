package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class DYomg81R {
    public final List ezDzCv6;
    public final String f6rOkeW;
    public final boolean ul9uLJUM;
    public final String whjgU;

    public DYomg81R(String str, String str2, List list, boolean Ads_z) {
        str.getClass();
        str2.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = list;
        this.ul9uLJUM = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DYomg81R)) {
            return false;
        }
        DYomg81R dYomg81R = (DYomg81R) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, dYomg81R.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, dYomg81R.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, dYomg81R.ezDzCv6) && this.ul9uLJUM == dYomg81R.ul9uLJUM;
    }

    public final String f6rOkeW() {
        return this.f6rOkeW;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ul9uLJUM) + x81uH1X.l844Z(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), this.ezDzCv6, 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("KfLane(label=", this.f6rOkeW, ", scope=", this.whjgU, ", times=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", isAnimatorLane=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final List whjgU() {
        return this.ezDzCv6;
    }
}
