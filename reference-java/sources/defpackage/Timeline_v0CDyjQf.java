package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class Timeline_v0CDyjQf {
    public final HashMap ezDzCv6;
    public final HyAptSK f6rOkeW;
    public final long ul9uLJUM;
    public final HashMap whjgU;

    public Timeline_v0CDyjQf(HyAptSK hyAptSK, HashMap hashMap, HashMap hashMap2, long j) {
        hyAptSK.getClass();
        this.f6rOkeW = hyAptSK;
        this.whjgU = hashMap;
        this.ezDzCv6 = hashMap2;
        this.ul9uLJUM = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline_v0CDyjQf)) {
            return false;
        }
        Timeline_v0CDyjQf v0cdyjqf = (Timeline_v0CDyjQf) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, v0cdyjqf.f6rOkeW) && this.whjgU.equals(v0cdyjqf.whjgU) && this.ezDzCv6.equals(v0cdyjqf.ezDzCv6) && this.ul9uLJUM == v0cdyjqf.ul9uLJUM;
    }

    public final int hashCode() {
        return Long.hashCode(this.ul9uLJUM) + ((this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CopiedEffect(instance=" + this.f6rOkeW + ", keyframesByParamId=" + this.whjgU + ", expressionsByParamId=" + this.ezDzCv6 + ", sourceInPointMs=" + this.ul9uLJUM + ")";
    }
}
