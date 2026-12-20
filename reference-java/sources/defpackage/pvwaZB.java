package defpackage;

/* loaded from: classes2.dex */
public final class pvwaZB {
    public final w42 f6rOkeW = new w42();

    public pvwaZB(g6 g6Var) {
        zk zkVar = new zk(20, this);
        g6Var.getClass();
        ((w42) g6Var.AAWjF6fH).ul9uLJUM(nOrPDso.f6rOkeW, new UI_uv0(g6Var, zkVar));
    }

    public final void ezDzCv6(Object obj) {
        this.f6rOkeW.yzolvGg(obj);
    }

    public final void f6rOkeW(Object obj) {
        this.f6rOkeW.ETXmI(obj);
    }

    public final void whjgU(Exception exc) {
        w42 w42Var = this.f6rOkeW;
        w42Var.getClass();
        GLRender_Nah0nt.rGxYDgGQl(exc, "Exception must not be null");
        synchronized (w42Var.f6rOkeW) {
            try {
                if (w42Var.ezDzCv6) {
                    return;
                }
                w42Var.ezDzCv6 = true;
                w42Var.UgSSdblux = exc;
                w42Var.whjgU.QVd7WzeM(w42Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public pvwaZB() {
    }
}
