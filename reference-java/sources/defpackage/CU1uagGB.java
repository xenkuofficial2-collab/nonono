package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract class CU1uagGB extends w72Vm implements CEVfw {
    public static final /* synthetic */ AtomicReferenceFieldUpdater K9OlLG;
    public static final /* synthetic */ AtomicIntegerFieldUpdater VqSO4Lt;
    public static final /* synthetic */ long qLct9R1Ik;
    public static final /* synthetic */ long rj2oTU;
    public static final /* synthetic */ AtomicReferenceFieldUpdater wZgCypW = AtomicReferenceFieldUpdater.newUpdater(CU1uagGB.class, Object.class, "_queue$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        rj2oTU = unsafe.objectFieldOffset(CU1uagGB.class.getDeclaredField("_queue$volatile"));
        K9OlLG = AtomicReferenceFieldUpdater.newUpdater(CU1uagGB.class, Object.class, "_delayed$volatile");
        qLct9R1Ik = unsafe.objectFieldOffset(CU1uagGB.class.getDeclaredField("_delayed$volatile"));
        VqSO4Lt = AtomicIntegerFieldUpdater.newUpdater(CU1uagGB.class, "_isCompleted$volatile");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean BeCsUfuE(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, rj2oTU);
            if (VqSO4Lt.get(this) != 0) {
                return false;
            }
            if (objectVolatile == null) {
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, null, runnable)) {
                    break;
                }
            } else if (objectVolatile instanceof fBywi) {
                fBywi fbywi = (fBywi) objectVolatile;
                int f6rOkeW = fbywi.f6rOkeW(runnable);
                if (f6rOkeW == 0) {
                    break;
                }
                if (f6rOkeW == 1) {
                    v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, fbywi.ul9uLJUM());
                } else if (f6rOkeW == 2) {
                    break;
                }
            } else {
                if (objectVolatile == GLRender_Nah0nt.ul9uLJUM) {
                    break;
                }
                fBywi fbywi2 = new fBywi(8, true);
                fbywi2.f6rOkeW((Runnable) objectVolatile);
                fbywi2.f6rOkeW(runnable);
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, fbywi2)) {
                    break;
                }
            }
        }
        return false;
    }

    public final boolean DeqBrqJkz() {
        JAvXTOIr7 jAvXTOIr7 = this.yzolvGg;
        if (jAvXTOIr7 != null ? jAvXTOIr7.isEmpty() : true) {
            K9OlLG.getClass();
            Unsafe unsafe = eRfEIjhl.f6rOkeW;
            Zpwokw zpwokw = (Zpwokw) unsafe.getObjectVolatile(this, qLct9R1Ik);
            if (zpwokw != null && mauqOA.whjgU.get(zpwokw) != 0) {
                return false;
            }
            wZgCypW.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, rj2oTU);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fBywi) {
                    long j = fBywi.UgSSdblux.get((fBywi) objectVolatile);
                    return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == GLRender_Nah0nt.ul9uLJUM) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract Thread HyZdy();

    public final void IexGxNR() {
        iDKvz idkvz;
        K9OlLG.getClass();
        Zpwokw zpwokw = (Zpwokw) eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
        if (zpwokw == null || mauqOA.whjgU.get(zpwokw) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (zpwokw) {
                try {
                    iDKvz[] idkvzArr = zpwokw.f6rOkeW;
                    iDKvz idkvz2 = idkvzArr != null ? idkvzArr[0] : null;
                    if (idkvz2 != null) {
                        idkvz = ((nanoTime - idkvz2.ADIKda) > 0L ? 1 : ((nanoTime - idkvz2.ADIKda) == 0L ? 0 : -1)) >= 0 ? BeCsUfuE(idkvz2) : false ? zpwokw.whjgU(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (idkvz != null);
    }

    @Override // defpackage.w72Vm
    public final long JDp16() {
        if (rDKpR1()) {
            return 0L;
        }
        IexGxNR();
        Runnable j8bBm6Bc = j8bBm6Bc();
        if (j8bBm6Bc == null) {
            return jFnKp();
        }
        j8bBm6Bc.run();
        return 0L;
    }

    public final void NypfFTf(long j, iDKvz idkvz) {
        Thread HyZdy;
        int w1oFEcp8 = w1oFEcp8(j, idkvz);
        if (w1oFEcp8 == 0) {
            if (!UhKhm3qDn(idkvz) || Thread.currentThread() == (HyZdy = HyZdy())) {
                return;
            }
            LockSupport.unpark(HyZdy);
            return;
        }
        if (w1oFEcp8 == 1) {
            nxY6Wnl(j, idkvz);
        } else {
            if (w1oFEcp8 == 2) {
                return;
            }
            Analytics_xd5R7wH.UgSSdblux("unexpected result");
        }
    }

    public void Nz1TwXGk(Runnable runnable) {
        IexGxNR();
        if (!BeCsUfuE(runnable)) {
            soQN6a7y8.rGxYDgGQl.Nz1TwXGk(runnable);
            return;
        }
        Thread HyZdy = HyZdy();
        if (Thread.currentThread() != HyZdy) {
            LockSupport.unpark(HyZdy);
        }
    }

    public final boolean UhKhm3qDn(iDKvz idkvz) {
        K9OlLG.getClass();
        Zpwokw zpwokw = (Zpwokw) eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
        if (zpwokw != null) {
            synchronized (zpwokw) {
                iDKvz[] idkvzArr = zpwokw.f6rOkeW;
                r0 = idkvzArr != null ? idkvzArr[0] : null;
            }
        }
        return r0 == idkvz;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Runnable j8bBm6Bc() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, rj2oTU);
            if (objectVolatile == null) {
                break;
            }
            if (objectVolatile instanceof fBywi) {
                fBywi fbywi = (fBywi) objectVolatile;
                Object l844Z = fbywi.l844Z();
                if (l844Z != fBywi.HFMOOd6dn) {
                    return (Runnable) l844Z;
                }
                v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, fbywi.ul9uLJUM());
            } else {
                if (objectVolatile == GLRender_Nah0nt.ul9uLJUM) {
                    break;
                }
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, null)) {
                    return (Runnable) objectVolatile;
                }
            }
        }
    }

    public final long jFnKp() {
        iDKvz idkvz;
        JAvXTOIr7 jAvXTOIr7 = this.yzolvGg;
        if (((jAvXTOIr7 == null || jAvXTOIr7.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
            wZgCypW.getClass();
            Unsafe unsafe = eRfEIjhl.f6rOkeW;
            Object objectVolatile = unsafe.getObjectVolatile(this, rj2oTU);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fBywi) {
                    long j = fBywi.UgSSdblux.get((fBywi) objectVolatile);
                    if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (objectVolatile == GLRender_Nah0nt.ul9uLJUM) {
                    return Long.MAX_VALUE;
                }
            }
            K9OlLG.getClass();
            Zpwokw zpwokw = (Zpwokw) unsafe.getObjectVolatile(this, qLct9R1Ik);
            if (zpwokw != null) {
                synchronized (zpwokw) {
                    iDKvz[] idkvzArr = zpwokw.f6rOkeW;
                    idkvz = idkvzArr != null ? idkvzArr[0] : null;
                }
                if (idkvz != null) {
                    long nanoTime = idkvz.ADIKda - System.nanoTime();
                    if (nanoTime >= 0) {
                        return nanoTime;
                    }
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    @Override // defpackage.FNuV1kd
    public final void kYyJL6z(URTwCe9Pt uRTwCe9Pt, Runnable runnable) {
        Nz1TwXGk(runnable);
    }

    public final void lfEweIeJ() {
        ba1 ba1Var = GLRender_Nah0nt.ul9uLJUM;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wZgCypW;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, rj2oTU);
            if (objectVolatile == null) {
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, null, ba1Var)) {
                    return;
                }
            } else if (objectVolatile instanceof fBywi) {
                ((fBywi) objectVolatile).ezDzCv6();
                return;
            } else {
                if (objectVolatile == ba1Var) {
                    return;
                }
                fBywi fbywi = new fBywi(8, true);
                fbywi.f6rOkeW((Runnable) objectVolatile);
                if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, objectVolatile, fbywi)) {
                    return;
                }
            }
        }
    }

    public void nxY6Wnl(long j, iDKvz idkvz) {
        soQN6a7y8.rGxYDgGQl.NypfFTf(j, idkvz);
    }

    @Override // defpackage.CEVfw
    public final void qLct9R1Ik(long j, PoseTrack_fPHcPXCO fphcpxco) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            JelJUjwl jelJUjwl = new JelJUjwl(this, j2 + nanoTime, fphcpxco);
            NypfFTf(nanoTime, jelJUjwl);
            fphcpxco.v1apS(new PoseTrack_hLKjRV1Af(2, jelJUjwl));
        }
    }

    @Override // defpackage.w72Vm
    public void shutdown() {
        ffyVhVy.f6rOkeW.set(null);
        VqSO4Lt.set(this, 1);
        lfEweIeJ();
        while (JDp16() <= 0) {
        }
        vnhhF08tq();
    }

    public final void udFZ2CUi() {
        wZgCypW.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        unsafe.putObjectVolatile(this, rj2oTU, (Object) null);
        K9OlLG.getClass();
        unsafe.putObjectVolatile(this, qLct9R1Ik, (Object) null);
    }

    @Override // defpackage.CEVfw
    public rdD7DNZX7 ul9uLJUM(long j, wW5EYZ ww5eyz, URTwCe9Pt uRTwCe9Pt) {
        return BRacUfxp.f6rOkeW.ul9uLJUM(j, ww5eyz, uRTwCe9Pt);
    }

    public final void vnhhF08tq() {
        iDKvz whjgU;
        long nanoTime = System.nanoTime();
        while (true) {
            K9OlLG.getClass();
            Zpwokw zpwokw = (Zpwokw) eRfEIjhl.f6rOkeW.getObjectVolatile(this, qLct9R1Ik);
            if (zpwokw == null) {
                return;
            }
            synchronized (zpwokw) {
                whjgU = mauqOA.whjgU.get(zpwokw) > 0 ? zpwokw.whjgU(0) : null;
            }
            if (whjgU == null) {
                return;
            } else {
                nxY6Wnl(nanoTime, whjgU);
            }
        }
    }

    public final int w1oFEcp8(long j, iDKvz idkvz) {
        if (VqSO4Lt.get(this) != 0) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K9OlLG;
        atomicReferenceFieldUpdater.getClass();
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        long j2 = qLct9R1Ik;
        Zpwokw zpwokw = (Zpwokw) unsafe.getObjectVolatile(this, j2);
        if (zpwokw == null) {
            Zpwokw zpwokw2 = new Zpwokw();
            zpwokw2.ezDzCv6 = j;
            v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, this, null, zpwokw2);
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            objectVolatile.getClass();
            zpwokw = (Zpwokw) objectVolatile;
        }
        return idkvz.whjgU(j, zpwokw, this);
    }
}
