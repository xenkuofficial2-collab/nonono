package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class BigI2PrZs {
    public static gchGcLaB f6rOkeW(int i) {
        Object obj;
        Iterator<E> it = gchGcLaB.f6rOkeW().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((gchGcLaB) obj).whjgU() == i) {
                break;
            }
        }
        gchGcLaB gchgclab = (gchGcLaB) obj;
        return gchgclab == null ? gchGcLaB.NORMAL : gchgclab;
    }
}
