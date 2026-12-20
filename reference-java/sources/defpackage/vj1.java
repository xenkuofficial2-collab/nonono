package defpackage;

import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class vj1 extends he1 {
    public static final BigInteger HFMOOd6dn = BigInteger.valueOf(65537);
    public final int UgSSdblux;
    public final ba1 ezDzCv6;
    public final int f6rOkeW;
    public final uj1 l844Z;
    public final uj1 ul9uLJUM;
    public final BigInteger whjgU;

    public vj1(int i, BigInteger bigInteger, ba1 ba1Var, uj1 uj1Var, uj1 uj1Var2, int i2) {
        this.f6rOkeW = i;
        this.whjgU = bigInteger;
        this.ezDzCv6 = ba1Var;
        this.ul9uLJUM = uj1Var;
        this.l844Z = uj1Var2;
        this.UgSSdblux = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vj1)) {
            return false;
        }
        vj1 vj1Var = (vj1) obj;
        return vj1Var.f6rOkeW == this.f6rOkeW && Objects.equals(vj1Var.whjgU, this.whjgU) && vj1Var.ezDzCv6 == this.ezDzCv6 && vj1Var.ul9uLJUM == this.ul9uLJUM && vj1Var.l844Z == this.l844Z && vj1Var.UgSSdblux == this.UgSSdblux;
    }

    @Override // defpackage.e91
    public final boolean f6rOkeW() {
        return this.ezDzCv6 != ba1.rGxYDgGQl;
    }

    public final int hashCode() {
        return Objects.hash(vj1.class, Integer.valueOf(this.f6rOkeW), this.whjgU, this.ezDzCv6, this.ul9uLJUM, this.l844Z, Integer.valueOf(this.UgSSdblux));
    }

    public final String toString() {
        String valueOf = String.valueOf(this.ezDzCv6);
        String valueOf2 = String.valueOf(this.ul9uLJUM);
        String valueOf3 = String.valueOf(this.l844Z);
        String valueOf4 = String.valueOf(this.whjgU);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        int length3 = valueOf3.length();
        int i = this.UgSSdblux;
        int length4 = String.valueOf(i).length();
        int length5 = valueOf4.length();
        int i2 = this.f6rOkeW;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 17 + length3 + 19 + length4 + 18 + length5 + 6 + String.valueOf(i2).length() + 13);
        x81uH1X.O6GpiiET(sb, "RSA SSA PSS Parameters (variant: ", valueOf, ", signature hashType: ", valueOf2);
        sb.append(", mgf1 hashType: ");
        sb.append(valueOf3);
        sb.append(", saltLengthBytes: ");
        sb.append(i);
        sb.append(", publicExponent: ");
        sb.append(valueOf4);
        sb.append(", and ");
        sb.append(i2);
        sb.append("-bit modulus)");
        return sb.toString();
    }
}
