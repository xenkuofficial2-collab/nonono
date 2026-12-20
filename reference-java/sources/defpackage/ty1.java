package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ty1 {
    public final long AAWjF6fH;
    public final long ADIKda;
    public final int HFMOOd6dn;
    public final g8 UgSSdblux;
    public final int ezDzCv6;
    public final long f6rOkeW;
    public final long l844Z;
    public final w52 pCMOplmOO;
    public final w52 ul9uLJUM;
    public final g8 whjgU;

    public ty1(long j, g8 g8Var, int i, w52 w52Var, long j2, g8 g8Var2, int i2, w52 w52Var2, long j3, long j4) {
        this.f6rOkeW = j;
        this.whjgU = g8Var;
        this.ezDzCv6 = i;
        this.ul9uLJUM = w52Var;
        this.l844Z = j2;
        this.UgSSdblux = g8Var2;
        this.HFMOOd6dn = i2;
        this.pCMOplmOO = w52Var2;
        this.ADIKda = j3;
        this.AAWjF6fH = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ty1.class != obj.getClass()) {
            return false;
        }
        ty1 ty1Var = (ty1) obj;
        return this.f6rOkeW == ty1Var.f6rOkeW && this.ezDzCv6 == ty1Var.ezDzCv6 && this.l844Z == ty1Var.l844Z && this.HFMOOd6dn == ty1Var.HFMOOd6dn && this.ADIKda == ty1Var.ADIKda && this.AAWjF6fH == ty1Var.AAWjF6fH && this.whjgU.equals(ty1Var.whjgU) && Objects.equals(this.ul9uLJUM, ty1Var.ul9uLJUM) && Objects.equals(this.UgSSdblux, ty1Var.UgSSdblux) && Objects.equals(this.pCMOplmOO, ty1Var.pCMOplmOO);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f6rOkeW), this.whjgU, Integer.valueOf(this.ezDzCv6), this.ul9uLJUM, Long.valueOf(this.l844Z), this.UgSSdblux, Integer.valueOf(this.HFMOOd6dn), this.pCMOplmOO, Long.valueOf(this.ADIKda), Long.valueOf(this.AAWjF6fH));
    }
}
