package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes2.dex */
public final class s71 extends j71 {
    public r71 kYyJL6z;

    @Override // defpackage.z61
    public final void ETXmI() {
        r71 r71Var = this.kYyJL6z;
        if (r71Var != null) {
            r71Var.HFMOOd6dn();
        }
    }

    @Override // defpackage.j71
    public final void kYyJL6z(int i, Object obj) {
    }

    @Override // defpackage.j71
    public final void rj2oTU(int i) {
        this.rGxYDgGQl = null;
        if (i == 1) {
            this.kYyJL6z = null;
        }
    }

    @Override // defpackage.j71
    public final void u7AVZt5() {
        r71 r71Var = this.kYyJL6z;
        if (r71Var != null) {
            try {
                r71Var.QVd7WzeM.execute(r71Var);
            } catch (RejectedExecutionException e) {
                r71Var.ETXmI.ul9uLJUM(e);
            }
        }
    }
}
