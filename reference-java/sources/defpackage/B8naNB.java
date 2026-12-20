package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class B8naNB {
    public final int ezDzCv6;
    public final long f6rOkeW;
    public final ArrayList ul9uLJUM;
    public final long whjgU;

    public B8naNB(long j, long j2, int i, ArrayList arrayList) {
        this.f6rOkeW = j;
        this.whjgU = j2;
        this.ezDzCv6 = i;
        this.ul9uLJUM = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B8naNB)) {
            return false;
        }
        B8naNB b8naNB = (B8naNB) obj;
        return this.f6rOkeW == b8naNB.f6rOkeW && this.whjgU == b8naNB.whjgU && this.ezDzCv6 == b8naNB.ezDzCv6 && this.ul9uLJUM.equals(b8naNB.ul9uLJUM);
    }

    public final int hashCode() {
        return this.ul9uLJUM.hashCode() + lwH0w.ezDzCv6(this.ezDzCv6, x81uH1X.UgSSdblux(this.whjgU, Long.hashCode(this.f6rOkeW) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(this.f6rOkeW, "BakedTiming(inMs=", ", outMs=");
        VqSO4Lt.append(this.whjgU);
        VqSO4Lt.append(", fps=");
        VqSO4Lt.append(this.ezDzCv6);
        VqSO4Lt.append(", sourceMs=");
        VqSO4Lt.append(this.ul9uLJUM);
        VqSO4Lt.append(")");
        return VqSO4Lt.toString();
    }
}
