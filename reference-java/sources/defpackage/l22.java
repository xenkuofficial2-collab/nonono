package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class l22 {
    public final g8 ezDzCv6;
    public final i42 f6rOkeW;
    public final w52 ul9uLJUM;
    public final DataModel_m61 whjgU;

    public /* synthetic */ l22(Graphics_hp hpVar) {
        this.f6rOkeW = (i42) hpVar.AAWjF6fH;
        this.whjgU = (DataModel_m61) hpVar.QVd7WzeM;
        this.ezDzCv6 = (g8) hpVar.ETXmI;
        this.ul9uLJUM = (w52) hpVar.yzolvGg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l22)) {
            return false;
        }
        l22 l22Var = (l22) obj;
        return this.f6rOkeW.equals(l22Var.f6rOkeW) && Objects.equals(this.whjgU, l22Var.whjgU) && this.ezDzCv6.equals(l22Var.ezDzCv6) && Objects.equals(this.ul9uLJUM, l22Var.ul9uLJUM);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 961;
        DataModel_m61 m61Var = this.whjgU;
        int hashCode2 = this.ezDzCv6.hashCode() + ((hashCode + (m61Var == null ? 0 : m61Var.hashCode())) * 31);
        w52 w52Var = this.ul9uLJUM;
        return (hashCode2 * 31) + (w52Var != null ? w52Var.hashCode() : 0);
    }
}
