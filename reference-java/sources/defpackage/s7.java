package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public abstract class s7 implements Callable {
    public final int HFMOOd6dn;
    public final int UgSSdblux;
    public final String ezDzCv6;
    public final v6 f6rOkeW;
    public Method l844Z;
    public final p3 ul9uLJUM;
    public final String whjgU;

    public s7(v6 v6Var, String str, String str2, p3 p3Var, int i, int i2) {
        this.f6rOkeW = v6Var;
        this.whjgU = str;
        this.ezDzCv6 = str2;
        this.ul9uLJUM = p3Var;
        this.UgSSdblux = i;
        this.HFMOOd6dn = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i;
        try {
            long nanoTime = System.nanoTime();
            v6 v6Var = this.f6rOkeW;
            Method ul9uLJUM = v6Var.ul9uLJUM(this.whjgU, this.ezDzCv6);
            this.l844Z = ul9uLJUM;
            if (ul9uLJUM == null) {
                return null;
            }
            f6rOkeW();
            z5 z5Var = v6Var.QVd7WzeM;
            if (z5Var == null || (i = this.UgSSdblux) == Integer.MIN_VALUE) {
                return null;
            }
            z5Var.f6rOkeW(this.HFMOOd6dn, i, (System.nanoTime() - nanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public abstract void f6rOkeW();
}
