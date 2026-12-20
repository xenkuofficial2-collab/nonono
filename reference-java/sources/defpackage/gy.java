package defpackage;

import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class gy {
    public static /* synthetic */ boolean f6rOkeW(Unsafe unsafe, fx fxVar, long j, Object obj, Object obj2) {
        while (!c71.f6rOkeW(unsafe, fxVar, j, obj, obj2)) {
            if (unsafe.getObject(fxVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
