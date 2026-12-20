package defpackage;

/* loaded from: classes2.dex */
public final class j7 extends s7 {
    public final long pCMOplmOO;

    public j7(v6 v6Var, p3 p3Var, long j, int i) {
        super(v6Var, "GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", p3Var, i, 25);
        this.pCMOplmOO = j;
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        long longValue = ((Long) this.l844Z.invoke(null, null)).longValue();
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            p3Var.whjgU();
            ((g4) p3Var.AAWjF6fH).Jtx7w0m(longValue);
            long j = this.pCMOplmOO;
            if (j != 0) {
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).kpJ6UDC(longValue - j);
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).nccOKIk2y(j);
            }
        }
    }
}
