package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class d71 extends EffectDef_GrA1D9F {
    public static final Unsafe ETXmI;
    public static final long K9OlLG;
    public static final long LyrUgTu;
    public static final long VqSO4Lt;
    public static final long wZgCypW;
    public static final long yzolvGg;

    static {
        Unsafe YjE2wtb2;
        try {
            try {
                YjE2wtb2 = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    YjE2wtb2 = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, ny.whjgU);
                } catch (Exception unused2) {
                    YjE2wtb2 = YjE2wtb2();
                    Unsafe unsafe = YjE2wtb2;
                }
            }
            try {
                LyrUgTu = YjE2wtb2.objectFieldOffset(f71.class.getDeclaredField("QVd7WzeM"));
                yzolvGg = YjE2wtb2.objectFieldOffset(f71.class.getDeclaredField("AAWjF6fH"));
                wZgCypW = YjE2wtb2.objectFieldOffset(f71.class.getDeclaredField("ADIKda"));
                K9OlLG = YjE2wtb2.objectFieldOffset(e71.class.getDeclaredField("f6rOkeW"));
                VqSO4Lt = YjE2wtb2.objectFieldOffset(e71.class.getDeclaredField("whjgU"));
                ETXmI = YjE2wtb2;
            } catch (NoSuchFieldException e) {
                MLInfer_w0AmcI.wZgCypW(e);
            }
        } catch (Exception e2) {
            MLInfer_w0AmcI.yzolvGg("Could not initialize intrinsics", e2);
        }
    }

    public static /* synthetic */ Unsafe YjE2wtb2() {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final void O6GpiiET(e71 e71Var, e71 e71Var2) {
        ETXmI.putObject(e71Var, VqSO4Lt, e71Var2);
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final w61 efpUr(z61 z61Var) {
        w61 w61Var;
        w61 w61Var2 = w61.ul9uLJUM;
        do {
            w61Var = z61Var.AAWjF6fH;
            if (w61Var2 == w61Var) {
                break;
            }
        } while (!u7AVZt5(z61Var, w61Var, w61Var2));
        return w61Var;
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final boolean kYyJL6z(f71 f71Var, e71 e71Var, e71 e71Var2) {
        return c71.f6rOkeW(ETXmI, f71Var, LyrUgTu, e71Var, e71Var2);
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final e71 nccOKIk2y(z61 z61Var) {
        e71 e71Var;
        e71 e71Var2 = e71.ezDzCv6;
        do {
            e71Var = z61Var.QVd7WzeM;
            if (e71Var2 == e71Var) {
                break;
            }
        } while (!kYyJL6z(z61Var, e71Var, e71Var2));
        return e71Var;
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final void rj2oTU(e71 e71Var, Thread thread) {
        ETXmI.putObject(e71Var, K9OlLG, thread);
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final boolean u7AVZt5(z61 z61Var, w61 w61Var, w61 w61Var2) {
        return c71.f6rOkeW(ETXmI, z61Var, yzolvGg, w61Var, w61Var2);
    }

    @Override // defpackage.EffectDef_GrA1D9F
    public final boolean wG8XtF(f71 f71Var, Object obj, Object obj2) {
        return c71.f6rOkeW(ETXmI, f71Var, wZgCypW, obj, obj2);
    }
}
