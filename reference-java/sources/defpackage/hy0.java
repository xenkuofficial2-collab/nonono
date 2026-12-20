package defpackage;

import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class hy0 implements ry0 {
    public final f11 ezDzCv6;
    public final Map f6rOkeW;
    public final long l844Z;
    public final pfhQSRUnJ ul9uLJUM;
    public final p3 whjgU;

    public hy0(p3 p3Var, Map map, zv0 zv0Var, f11 f11Var) {
        this.f6rOkeW = map;
        this.whjgU = p3Var;
        this.ezDzCv6 = f11Var;
        this.ul9uLJUM = f11Var.f6rOkeW(Token.DOT);
        this.l844Z = zv0Var.QsFrG();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        pfhQSRUnJ pfhqsrunj;
        g4 g4Var;
        try {
            try {
                try {
                    try {
                        try {
                            this.ul9uLJUM.f6rOkeW();
                            h2YQEP h2yqep = (h2YQEP) this.f6rOkeW.get("gs");
                            if (h2yqep != null && (g4Var = (g4) h2yqep.get(this.l844Z, TimeUnit.MILLISECONDS)) != null) {
                                p3 p3Var = this.whjgU;
                                synchronized (p3Var) {
                                    h5 ZcicS = g4Var.ZcicS();
                                    p3Var.whjgU();
                                    ((g4) p3Var.AAWjF6fH).rhcemTaC(ZcicS);
                                    long DVehOvVpO = g4Var.DVehOvVpO();
                                    p3Var.whjgU();
                                    ((g4) p3Var.AAWjF6fH).CaRhJh1(DVehOvVpO);
                                }
                            }
                            pfhqsrunj = this.ul9uLJUM;
                        } catch (ClassCastException e) {
                            pfhQSRUnJ pfhqsrunj2 = this.ul9uLJUM;
                            pfhqsrunj2.whjgU(e);
                            pfhqsrunj2.ezDzCv6();
                            return null;
                        }
                    } catch (TimeoutException unused) {
                        this.ezDzCv6.whjgU(Token.WITH);
                        pfhqsrunj = this.ul9uLJUM;
                    }
                } catch (InterruptedException unused2) {
                    Thread.currentThread().interrupt();
                    pfhqsrunj = this.ul9uLJUM;
                }
                pfhqsrunj.ezDzCv6();
                return null;
            } catch (ExecutionException e2) {
                e = e2;
                Throwable cause = e.getCause();
                pfhQSRUnJ pfhqsrunj3 = this.ul9uLJUM;
                if (cause != null) {
                    e = cause;
                }
                pfhqsrunj3.whjgU(e);
                pfhqsrunj3.ezDzCv6();
                return null;
            }
        } catch (Throwable th) {
            this.ul9uLJUM.ezDzCv6();
            throw th;
        }
    }
}
