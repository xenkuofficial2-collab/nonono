package defpackage;

/* loaded from: classes2.dex */
public final class nv1 extends EffectDef_p54LN8d {
    @Override // defpackage.EffectDef_p54LN8d
    public final void M2b6zB(rw1 rw1Var, rw1 rw1Var2) {
        rw1Var.whjgU = rw1Var2;
    }

    @Override // defpackage.EffectDef_p54LN8d
    public final boolean bZnQgG(Billing_xy1 xy1Var, w41 w41Var, w41 w41Var2) {
        synchronized (xy1Var) {
            try {
                if (xy1Var.AAWjF6fH != w41Var) {
                    return false;
                }
                xy1Var.AAWjF6fH = w41Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.EffectDef_p54LN8d
    public final void krCyMP(rw1 rw1Var, Thread thread) {
        rw1Var.f6rOkeW = thread;
    }

    @Override // defpackage.EffectDef_p54LN8d
    public final boolean tbvUv(Billing_xy1 xy1Var, Object obj, Object obj2) {
        synchronized (xy1Var) {
            try {
                if (xy1Var.ADIKda != obj) {
                    return false;
                }
                xy1Var.ADIKda = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.EffectDef_p54LN8d
    public final boolean vMWSEP5G(Billing_xy1 xy1Var, rw1 rw1Var, rw1 rw1Var2) {
        synchronized (xy1Var) {
            try {
                if (xy1Var.QVd7WzeM != rw1Var) {
                    return false;
                }
                xy1Var.QVd7WzeM = rw1Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
