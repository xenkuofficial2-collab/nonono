package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vvBYCvMfL {
    public final UI_vCrHxP HFMOOd6dn;
    public final ArrayList UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final String ul9uLJUM;
    public final String whjgU;

    public vvBYCvMfL(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, UI_vCrHxP vcrhxp) {
        str.getClass();
        str5.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = str4;
        this.l844Z = str5;
        this.UgSSdblux = arrayList;
        this.HFMOOd6dn = vcrhxp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vvBYCvMfL) {
            vvBYCvMfL vvbycvmfl = (vvBYCvMfL) obj;
            return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, vvbycvmfl.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, vvbycvmfl.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, vvbycvmfl.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, vvbycvmfl.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, vvbycvmfl.l844Z) && this.UgSSdblux.equals(vvbycvmfl.UgSSdblux) && this.HFMOOd6dn == vvbycvmfl.HFMOOd6dn;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        String str = this.whjgU;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ezDzCv6;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ul9uLJUM;
        return this.HFMOOd6dn.hashCode() + ((this.UgSSdblux.hashCode() + cJndfciT.ETXmI((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.l844Z)) * 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("EffectLayerRefRowData(label=", this.f6rOkeW, ", group=", this.whjgU, ", currentId=");
        x81uH1X.O6GpiiET(kYyJL6z, this.ezDzCv6, ", autoName=", this.ul9uLJUM, ", autoLabel=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", options=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", onPick=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
