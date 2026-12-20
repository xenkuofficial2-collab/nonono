package defpackage;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public final class nhEnV {
    public static final fa1 UgSSdblux = new fa1("ExtractorSessionStoreView");
    public final l9r0jK f6rOkeW;
    public final VEpzW l844Z;
    public final SKWcI1I whjgU;
    public final HashMap ezDzCv6 = new HashMap();
    public final ReentrantLock ul9uLJUM = new ReentrantLock();

    public nhEnV(l9r0jK l9r0jk, VEpzW vEpzW, SKWcI1I sKWcI1I) {
        this.f6rOkeW = l9r0jk;
        this.l844Z = vEpzW;
        this.whjgU = sKWcI1I;
    }

    public final AydeUOdMD f6rOkeW(int i) {
        Integer valueOf = Integer.valueOf(i);
        AydeUOdMD aydeUOdMD = (AydeUOdMD) this.ezDzCv6.get(valueOf);
        if (aydeUOdMD != null) {
            return aydeUOdMD;
        }
        throw new iBvBx(String.format("Could not find session %d while trying to get it", valueOf), i);
    }

    public final Object whjgU(hNSQ3YVwM hnsq3yvwm) {
        ReentrantLock reentrantLock = this.ul9uLJUM;
        try {
            reentrantLock.lock();
            return hnsq3yvwm.ezDzCv6();
        } finally {
            reentrantLock.unlock();
        }
    }
}
