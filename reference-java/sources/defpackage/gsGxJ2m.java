package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public class gsGxJ2m {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6rOkeW = AtomicReferenceFieldUpdater.newUpdater(gsGxJ2m.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long whjgU = eRfEIjhl.f6rOkeW.objectFieldOffset(gsGxJ2m.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new fBywi(8, false);

    public final int ezDzCv6() {
        f6rOkeW.getClass();
        fBywi fbywi = (fBywi) eRfEIjhl.f6rOkeW.getObjectVolatile(this, whjgU);
        fbywi.getClass();
        long j = fBywi.UgSSdblux.get(fbywi);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final boolean f6rOkeW(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6rOkeW;
            atomicReferenceFieldUpdater.getClass();
            fBywi fbywi = (fBywi) eRfEIjhl.f6rOkeW.getObjectVolatile(this, whjgU);
            int f6rOkeW2 = fbywi.f6rOkeW(runnable);
            if (f6rOkeW2 == 0) {
                return true;
            }
            if (f6rOkeW2 == 1) {
                v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, fbywi, fbywi.ul9uLJUM());
            } else if (f6rOkeW2 == 2) {
                return false;
            }
        }
    }

    public final Object ul9uLJUM() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6rOkeW;
            atomicReferenceFieldUpdater.getClass();
            fBywi fbywi = (fBywi) eRfEIjhl.f6rOkeW.getObjectVolatile(this, whjgU);
            Object l844Z = fbywi.l844Z();
            if (l844Z != fBywi.HFMOOd6dn) {
                return l844Z;
            }
            v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, fbywi, fbywi.ul9uLJUM());
        }
    }

    public final void whjgU() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6rOkeW;
            atomicReferenceFieldUpdater.getClass();
            fBywi fbywi = (fBywi) eRfEIjhl.f6rOkeW.getObjectVolatile(this, whjgU);
            if (fbywi.ezDzCv6()) {
                return;
            } else {
                v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, fbywi, fbywi.ul9uLJUM());
            }
        }
    }
}
