package defpackage;

/* loaded from: classes2.dex */
public final class vIVJbt2 {
    public static final rrUFVOw3 Companion = new rrUFVOw3();
    public final Integer ezDzCv6;
    public final Boolean f6rOkeW;
    public final Long l844Z;
    public final Integer ul9uLJUM;
    public final Double whjgU;

    public /* synthetic */ vIVJbt2(int i, Boolean bool, Double d, Integer num, Integer num2, Long l) {
        if (31 != (i & 31)) {
            EffectDef_ts0.OR3ZV9Ue(i, 31, Analytics_uR5vo8.f6rOkeW.ul9uLJUM());
            throw null;
        }
        this.f6rOkeW = bool;
        this.whjgU = d;
        this.ezDzCv6 = num;
        this.ul9uLJUM = num2;
        this.l844Z = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vIVJbt2)) {
            return false;
        }
        vIVJbt2 vivjbt2 = (vIVJbt2) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, vivjbt2.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, vivjbt2.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, vivjbt2.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, vivjbt2.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, vivjbt2.l844Z);
    }

    public final int hashCode() {
        Boolean bool = this.f6rOkeW;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d = this.whjgU;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.ezDzCv6;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.ul9uLJUM;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.l844Z;
        return hashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f6rOkeW + ", sessionSamplingRate=" + this.whjgU + ", sessionTimeoutSeconds=" + this.ezDzCv6 + ", cacheDurationSeconds=" + this.ul9uLJUM + ", cacheUpdatedTimeSeconds=" + this.l844Z + ')';
    }

    public vIVJbt2(Boolean bool, Double d, Integer num, Integer num2, Long l) {
        this.f6rOkeW = bool;
        this.whjgU = d;
        this.ezDzCv6 = num;
        this.ul9uLJUM = num2;
        this.l844Z = l;
    }
}
