package defpackage;

/* loaded from: classes.dex */
public final class UK0x5 {
    public final Integer ezDzCv6;
    public final String f6rOkeW;
    public final boolean l844Z;
    public final String ul9uLJUM;
    public final String whjgU;

    public UK0x5(String str, String str2, Integer num, String str3, boolean Ads_z) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = num;
        this.ul9uLJUM = str3;
        this.l844Z = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UK0x5)) {
            return false;
        }
        UK0x5 uK0x5 = (UK0x5) obj;
        return this.f6rOkeW.equals(uK0x5.f6rOkeW) && this.whjgU.equals(uK0x5.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, uK0x5.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, uK0x5.ul9uLJUM) && this.l844Z == uK0x5.l844Z;
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU);
        Integer num = this.ezDzCv6;
        int hashCode = (ETXmI + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.ul9uLJUM;
        return Boolean.hashCode(this.l844Z) + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("VideoDecodeFailure(phase=", this.f6rOkeW, ", exception=", this.whjgU, ", errorCode=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", diagnostic=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", refused=");
        return x81uH1X.K9OlLG(kYyJL6z, this.l844Z, ")");
    }
}
