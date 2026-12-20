package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ry implements y10, x8, z20 {
    public final p10 AAWjF6fH;
    public final zm0 ADIKda;
    public final j20 LyrUgTu;
    public final c20 QVd7WzeM;
    public final AtomicBoolean ETXmI = new AtomicBoolean();
    public final AtomicBoolean yzolvGg = new AtomicBoolean();
    public final AtomicBoolean wZgCypW = new AtomicBoolean();

    public ry(zm0 zm0Var, p10 p10Var, c20 c20Var, j20 j20Var) {
        this.ADIKda = zm0Var;
        this.AAWjF6fH = p10Var;
        this.QVd7WzeM = c20Var;
        this.LyrUgTu = j20Var;
    }

    @Override // defpackage.z20
    public final void JDp16() {
        if (this.ADIKda.l844Z == 4 && this.ETXmI.compareAndSet(false, true)) {
            this.AAWjF6fH.wZgCypW();
        }
    }

    @Override // defpackage.y10
    public final synchronized void l844Z() {
        int i = this.ADIKda.l844Z;
        if (i == 1 || i == 4 || i == 3) {
            return;
        }
        if (this.ETXmI.compareAndSet(false, true)) {
            this.AAWjF6fH.wZgCypW();
        }
    }

    @Override // defpackage.z20
    public final void wZgCypW() {
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        int i = this.ADIKda.l844Z;
        if (i == 1) {
            if (w8Var.AAWjF6fH && this.ETXmI.compareAndSet(false, true)) {
                this.AAWjF6fH.wZgCypW();
            }
        } else if (i == 4 && w8Var.AAWjF6fH && this.wZgCypW.compareAndSet(false, true)) {
            this.LyrUgTu.wZgCypW();
        }
        if (w8Var.AAWjF6fH && this.yzolvGg.compareAndSet(false, true)) {
            c20 c20Var = this.QVd7WzeM;
            synchronized (c20Var) {
                c20Var.jjkMY231E(MLInfer_cn.yzolvGg);
            }
        }
    }
}
