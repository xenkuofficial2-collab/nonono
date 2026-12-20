package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class kcU0z {
    public final HZG6iE9 ADIKda;
    public final HZG6iE9 HFMOOd6dn;
    public final Integer UgSSdblux;
    public final long ezDzCv6;
    public final long f6rOkeW;
    public final Integer l844Z;
    public final int pCMOplmOO;
    public final String ul9uLJUM;
    public final long whjgU;

    public kcU0z(long j, long j2, long j3, String str, Integer num, Integer num2, HZG6iE9 hZG6iE9, int i, HZG6iE9 hZG6iE92) {
        str.getClass();
        hZG6iE92.getClass();
        this.f6rOkeW = j;
        this.whjgU = j2;
        this.ezDzCv6 = j3;
        this.ul9uLJUM = str;
        this.l844Z = num;
        this.UgSSdblux = num2;
        this.HFMOOd6dn = hZG6iE9;
        this.pCMOplmOO = i;
        this.ADIKda = hZG6iE92;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kcU0z)) {
            return false;
        }
        kcU0z kcu0z = (kcU0z) obj;
        return this.f6rOkeW == kcu0z.f6rOkeW && this.whjgU == kcu0z.whjgU && this.ezDzCv6 == kcu0z.ezDzCv6 && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, kcu0z.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, kcu0z.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, kcu0z.UgSSdblux) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, kcu0z.HFMOOd6dn) && this.pCMOplmOO == kcu0z.pCMOplmOO && EffectDef_kpF3wsvz.efpUr(this.ADIKda, kcu0z.ADIKda);
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(x81uH1X.UgSSdblux(this.ezDzCv6, x81uH1X.UgSSdblux(this.whjgU, Long.hashCode(this.f6rOkeW) * 31, 31), 31), 31, this.ul9uLJUM);
        Integer num = this.l844Z;
        int hashCode = (ETXmI + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.UgSSdblux;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        HZG6iE9 hZG6iE9 = this.HFMOOd6dn;
        return this.ADIKda.hashCode() + lwH0w.ezDzCv6(this.pCMOplmOO, (hashCode2 + (hZG6iE9 != null ? hZG6iE9.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(this.f6rOkeW, "TemporalContext(time=", ", inPoint=");
        VqSO4Lt.append(this.whjgU);
        x81uH1X.rGxYDgGQl(VqSO4Lt, ", outPoint=", this.ezDzCv6, ", hostId=");
        VqSO4Lt.append(this.ul9uLJUM);
        VqSO4Lt.append(", holdSpace=");
        VqSO4Lt.append(this.l844Z);
        VqSO4Lt.append(", sampleSpace=");
        VqSO4Lt.append(this.UgSSdblux);
        VqSO4Lt.append(", still=");
        VqSO4Lt.append(this.HFMOOd6dn);
        VqSO4Lt.append(", indexOffset=");
        VqSO4Lt.append(this.pCMOplmOO);
        VqSO4Lt.append(", draw=");
        VqSO4Lt.append(this.ADIKda);
        VqSO4Lt.append(")");
        return VqSO4Lt.toString();
    }

    public /* synthetic */ kcU0z(long j, long j2, long j3, String str, Integer num, Integer num2, prEQb preqb, int i, HZG6iE9 hZG6iE9, int i2) {
        this(j, j2, j3, str, num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? null : preqb, (i2 & Token.CATCH) != 0 ? 0 : i, hZG6iE9);
    }
}
