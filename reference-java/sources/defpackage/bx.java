package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class bx extends EffectDef_kkE67MZZm {
    public static final long ETXmI;
    public static final long K9OlLG;
    public static final long LyrUgTu;
    public static final Unsafe QVd7WzeM;
    public static final long wZgCypW;
    public static final long yzolvGg;

    static {
        Unsafe DeqBrqJkz;
        try {
            try {
                DeqBrqJkz = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    DeqBrqJkz = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new ny(0));
                } catch (Exception unused2) {
                    DeqBrqJkz = DeqBrqJkz();
                    Unsafe unsafe = DeqBrqJkz;
                }
            }
            try {
                yzolvGg = DeqBrqJkz.objectFieldOffset(fx.class.getDeclaredField("QVd7WzeM"));
                ETXmI = DeqBrqJkz.objectFieldOffset(fx.class.getDeclaredField("AAWjF6fH"));
                LyrUgTu = DeqBrqJkz.objectFieldOffset(fx.class.getDeclaredField("ADIKda"));
                wZgCypW = DeqBrqJkz.objectFieldOffset(cx.class.getDeclaredField("f6rOkeW"));
                K9OlLG = DeqBrqJkz.objectFieldOffset(cx.class.getDeclaredField("whjgU"));
                QVd7WzeM = DeqBrqJkz;
            } catch (NoSuchFieldException e) {
                MLInfer_w0AmcI.wZgCypW(e);
            }
        } catch (Exception e2) {
            MLInfer_w0AmcI.yzolvGg("Could not initialize intrinsics", e2);
        }
    }

    public static /* synthetic */ Unsafe DeqBrqJkz() {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean BeCsUfuE(s40 s40Var, nw nwVar, nw nwVar2) {
        return gy.f6rOkeW(QVd7WzeM, s40Var, ETXmI, nwVar, nwVar2);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean HyZdy(fx fxVar, cx cxVar, cx cxVar2) {
        return gy.f6rOkeW(QVd7WzeM, fxVar, yzolvGg, cxVar, cxVar2);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final void Nz1TwXGk(cx cxVar, Thread thread) {
        QVd7WzeM.putObject(cxVar, wZgCypW, thread);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final void j8bBm6Bc(cx cxVar, cx cxVar2) {
        QVd7WzeM.putObject(cxVar, K9OlLG, cxVar2);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean jFnKp(fx fxVar, Object obj, Object obj2) {
        return gy.f6rOkeW(QVd7WzeM, fxVar, LyrUgTu, obj, obj2);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final cx lfEweIeJ(s40 s40Var) {
        cx cxVar;
        cx cxVar2 = cx.ezDzCv6;
        do {
            cxVar = s40Var.QVd7WzeM;
            if (cxVar2 == cxVar) {
                break;
            }
        } while (!HyZdy(s40Var, cxVar, cxVar2));
        return cxVar;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final nw rDKpR1(s40 s40Var) {
        nw nwVar;
        nw nwVar2 = nw.ul9uLJUM;
        do {
            nwVar = s40Var.AAWjF6fH;
            if (nwVar2 == nwVar) {
                break;
            }
        } while (!BeCsUfuE(s40Var, nwVar, nwVar2));
        return nwVar;
    }
}
