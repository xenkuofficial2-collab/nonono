package defpackage;

/* loaded from: classes2.dex */
public final class j02 {
    public final /* synthetic */ k02 HFMOOd6dn;
    public boolean UgSSdblux;
    public long ezDzCv6;
    public final String f6rOkeW;
    public boolean l844Z;
    public final w52 ul9uLJUM;
    public int whjgU;

    public j02(k02 k02Var, String str, int i, w52 w52Var) {
        this.HFMOOd6dn = k02Var;
        this.f6rOkeW = str;
        this.whjgU = i;
        this.ezDzCv6 = w52Var == null ? -1L : w52Var.ul9uLJUM;
        if (w52Var == null || !w52Var.whjgU()) {
            return;
        }
        this.ul9uLJUM = w52Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r9.f6rOkeW()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(g8 g8Var, g8 g8Var2) {
        w52 w52Var;
        int i = this.whjgU;
        if (i < g8Var.f6rOkeW()) {
            k02 k02Var = this.HFMOOd6dn;
            o7 o7Var = k02Var.f6rOkeW;
            g8Var.whjgU(i, o7Var, 0L);
            for (int i2 = o7Var.QVd7WzeM; i2 <= o7Var.ETXmI; i2++) {
                int l844Z = g8Var2.l844Z(g8Var.UgSSdblux(i2));
                if (l844Z != -1) {
                    i = g8Var2.ul9uLJUM(l844Z, k02Var.whjgU, false).ezDzCv6;
                    break;
                }
            }
            i = -1;
        }
        this.whjgU = i;
        return i != -1 && ((w52Var = this.ul9uLJUM) == null || g8Var2.l844Z(w52Var.f6rOkeW) != -1);
    }

    public final boolean whjgU(ty1 ty1Var) {
        w52 w52Var = ty1Var.ul9uLJUM;
        if (w52Var == null) {
            return this.whjgU != ty1Var.ezDzCv6;
        }
        long j = this.ezDzCv6;
        if (j == -1) {
            return false;
        }
        long j2 = w52Var.ul9uLJUM;
        if (j2 > j) {
            return true;
        }
        w52 w52Var2 = this.ul9uLJUM;
        if (w52Var2 == null) {
            return false;
        }
        g8 g8Var = ty1Var.whjgU;
        int l844Z = g8Var.l844Z(w52Var.f6rOkeW);
        int l844Z2 = g8Var.l844Z(w52Var2.f6rOkeW);
        long j3 = w52Var2.ul9uLJUM;
        int i = w52Var2.whjgU;
        if (j2 < j3 || l844Z < l844Z2) {
            return false;
        }
        if (l844Z > l844Z2) {
            return true;
        }
        if (!w52Var.whjgU()) {
            int i2 = w52Var.l844Z;
            return i2 == -1 || i2 > i;
        }
        int i3 = w52Var.whjgU;
        int i4 = w52Var.ezDzCv6;
        if (i3 <= i) {
            return i3 == i && i4 > w52Var2.ezDzCv6;
        }
        return true;
    }
}
