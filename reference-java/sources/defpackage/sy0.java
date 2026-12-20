package defpackage;

import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public abstract class sy0 implements ry0 {
    public final dy0 ezDzCv6;
    public final String f6rOkeW;
    public final pfhQSRUnJ l844Z;
    public final p3 ul9uLJUM;
    public final String whjgU;

    public sy0(String str, String str2, p3 p3Var, dy0 dy0Var, pfhQSRUnJ pfhqsrunj) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ul9uLJUM = p3Var;
        this.ezDzCv6 = dy0Var;
        this.l844Z = pfhqsrunj;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        pfhQSRUnJ pfhqsrunj = this.l844Z;
        try {
            pfhqsrunj.f6rOkeW();
            Method whjgU = this.ezDzCv6.whjgU(this.f6rOkeW, this.whjgU);
            if (whjgU != null) {
                f6rOkeW(whjgU, this.ul9uLJUM);
            }
            pfhqsrunj.ezDzCv6();
            return null;
        } finally {
        }
    }

    public abstract void f6rOkeW(Method method, p3 p3Var);
}
