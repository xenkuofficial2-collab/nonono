package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class d7 {
    public final double ezDzCv6;
    public final String f6rOkeW;
    public final int l844Z;
    public final double ul9uLJUM;
    public final double whjgU;

    public d7(String str, double d, double d2, double d3, int i) {
        this.f6rOkeW = str;
        this.ezDzCv6 = d;
        this.whjgU = d2;
        this.ul9uLJUM = d3;
        this.l844Z = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d7)) {
            return false;
        }
        d7 d7Var = (d7) obj;
        return EffectDef_mkhcLAB.IexGxNR(this.f6rOkeW, d7Var.f6rOkeW) && this.whjgU == d7Var.whjgU && this.ezDzCv6 == d7Var.ezDzCv6 && this.l844Z == d7Var.l844Z && Double.compare(this.ul9uLJUM, d7Var.ul9uLJUM) == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6rOkeW, Double.valueOf(this.whjgU), Double.valueOf(this.ezDzCv6), Double.valueOf(this.ul9uLJUM), Integer.valueOf(this.l844Z)});
    }

    public final String toString() {
        MediaCodec_y40 y40Var = new MediaCodec_y40(this);
        y40Var.l844Z(this.f6rOkeW, "name");
        y40Var.l844Z(Double.valueOf(this.ezDzCv6), "minBound");
        y40Var.l844Z(Double.valueOf(this.whjgU), "maxBound");
        y40Var.l844Z(Double.valueOf(this.ul9uLJUM), "percent");
        y40Var.l844Z(Integer.valueOf(this.l844Z), "count");
        return y40Var.toString();
    }
}
