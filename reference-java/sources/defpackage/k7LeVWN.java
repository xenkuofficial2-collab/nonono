package defpackage;

import java.Ads_io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class k7LeVWN implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater K9OlLG = AtomicLongFieldUpdater.newUpdater(k7LeVWN.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater VqSO4Lt = AtomicLongFieldUpdater.newUpdater(k7LeVWN.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater qLct9R1Ik = AtomicIntegerFieldUpdater.newUpdater(k7LeVWN.class, "_isTerminated$volatile");
    public static final ba1 rj2oTU = new ba1("NOT_IN_STACK", 3);
    public final int AAWjF6fH;
    public final int ADIKda;
    public final String ETXmI;
    public final h9P2F LyrUgTu;
    public final long QVd7WzeM;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final cICZro wZgCypW;
    public final h9P2F yzolvGg;

    public k7LeVWN(int i, int i2, long j, String str) {
        this.ADIKda = i;
        this.AAWjF6fH = i2;
        this.QVd7WzeM = j;
        this.ETXmI = str;
        if (i < 1) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.AAWjF6fH("Max pool size ", i2, " should be greater than or equals to core pool size ", i));
            throw null;
        }
        if (i2 > 2097150) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.ADIKda(i2, "Max pool size ", " should not exceed maximal supported number Ads_of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.yzolvGg = new h9P2F();
        this.LyrUgTu = new h9P2F();
        this.wZgCypW = new cICZro((i + 1) * 2);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void ezDzCv6(k7LeVWN k7levwn, Runnable runnable, int i) {
        k7levwn.whjgU(runnable, false, (i & 4) == 0);
    }

    public final boolean HFMOOd6dn() {
        k7LeVWN k7levwn;
        ba1 ba1Var;
        int i;
        while (true) {
            long j = K9OlLG.get(this);
            GyrRhc gyrRhc = (GyrRhc) this.wZgCypW.whjgU((int) (2097151 & j));
            if (gyrRhc == null) {
                gyrRhc = null;
                k7levwn = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object ezDzCv6 = gyrRhc.ezDzCv6();
                while (true) {
                    ba1Var = rj2oTU;
                    if (ezDzCv6 == ba1Var) {
                        i = -1;
                        break;
                    }
                    if (ezDzCv6 == null) {
                        i = 0;
                        break;
                    }
                    GyrRhc gyrRhc2 = (GyrRhc) ezDzCv6;
                    i = gyrRhc2.whjgU();
                    if (i != 0) {
                        break;
                    }
                    ezDzCv6 = gyrRhc2.ezDzCv6();
                    j = j;
                }
                if (i >= 0) {
                    k7LeVWN k7levwn2 = this;
                    boolean compareAndSet = K9OlLG.compareAndSet(k7levwn2, j, i | j2);
                    k7levwn = k7levwn2;
                    if (compareAndSet) {
                        gyrRhc.HFMOOd6dn(ba1Var);
                    }
                    this = k7levwn;
                } else {
                    continue;
                }
            }
            if (gyrRhc == null) {
                return false;
            }
            if (GyrRhc.VqSO4Lt.compareAndSet(gyrRhc, -1, 0)) {
                LockSupport.unpark(gyrRhc);
                return true;
            }
            this = k7levwn;
        }
    }

    public final boolean UgSSdblux(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.ADIKda;
        if (i < i2) {
            int f6rOkeW = f6rOkeW();
            if (f6rOkeW == 1 && i2 > 1) {
                f6rOkeW();
            }
            if (f6rOkeW > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        if (r0 == null) goto L33;
     */
    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        JGLz4 jGLz4;
        if (qLct9R1Ik.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            GyrRhc gyrRhc = null;
            GyrRhc gyrRhc2 = currentThread instanceof GyrRhc ? (GyrRhc) currentThread : null;
            if (gyrRhc2 != null && gyrRhc2.K9OlLG == this) {
                gyrRhc = gyrRhc2;
            }
            synchronized (this.wZgCypW) {
                i = (int) (VqSO4Lt.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object whjgU = this.wZgCypW.whjgU(i2);
                    whjgU.getClass();
                    GyrRhc gyrRhc3 = (GyrRhc) whjgU;
                    if (gyrRhc3 != gyrRhc) {
                        while (gyrRhc3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(gyrRhc3);
                            gyrRhc3.join(10000L);
                        }
                        gyrRhc3.ADIKda.ul9uLJUM(this.LyrUgTu);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.LyrUgTu.whjgU();
            this.yzolvGg.whjgU();
            while (true) {
                if (gyrRhc != null) {
                    jGLz4 = gyrRhc.f6rOkeW(true);
                }
                jGLz4 = (JGLz4) this.yzolvGg.ul9uLJUM();
                if (jGLz4 == null && (jGLz4 = (JGLz4) this.LyrUgTu.ul9uLJUM()) == null) {
                    break;
                }
                try {
                    jGLz4.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (gyrRhc != null) {
                gyrRhc.pCMOplmOO(pKfLizuM.yzolvGg);
            }
            K9OlLG.set(this, 0L);
            VqSO4Lt.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ezDzCv6(this, runnable, 6);
    }

    public final int f6rOkeW() {
        synchronized (this.wZgCypW) {
            try {
                if (qLct9R1Ik.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = VqSO4Lt;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.ADIKda) {
                    return 0;
                }
                if (i >= this.AAWjF6fH) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.wZgCypW.whjgU(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                GyrRhc gyrRhc = new GyrRhc(this, i3);
                this.wZgCypW.ezDzCv6(i3, gyrRhc);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                gyrRhc.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        cICZro ciczro = this.wZgCypW;
        int f6rOkeW = ciczro.f6rOkeW();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < f6rOkeW; i6++) {
            GyrRhc gyrRhc = (GyrRhc) ciczro.whjgU(i6);
            if (gyrRhc != null) {
                int ezDzCv6 = gyrRhc.ADIKda.ezDzCv6();
                int ordinal = gyrRhc.QVd7WzeM.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(ezDzCv6);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(ezDzCv6);
                    sb2.append('Ads_b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (ezDzCv6 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(ezDzCv6);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = VqSO4Lt.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.ETXmI);
        sb4.append('@');
        sb4.append(EffectDef_AzTh91e.JDp16(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.ADIKda;
        sb4.append(i7);
        sb4.append(", max = ");
        H6OWkXZ5h.nccOKIk2y(this.AAWjF6fH, i, "}, Worker States {CPU = ", ", blocking = ", sb4);
        H6OWkXZ5h.nccOKIk2y(i2, i3, ", parked = ", ", dormant = ", sb4);
        H6OWkXZ5h.nccOKIk2y(i4, i5, ", terminated = ", "}, running workers queues = ", sb4);
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.yzolvGg.ezDzCv6());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.LyrUgTu.ezDzCv6());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final void ul9uLJUM(GyrRhc gyrRhc, int i, int i2) {
        while (true) {
            long j = K9OlLG.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object ezDzCv6 = gyrRhc.ezDzCv6();
                    while (true) {
                        if (ezDzCv6 == rj2oTU) {
                            i3 = -1;
                            break;
                        }
                        if (ezDzCv6 == null) {
                            i3 = 0;
                            break;
                        }
                        GyrRhc gyrRhc2 = (GyrRhc) ezDzCv6;
                        int whjgU = gyrRhc2.whjgU();
                        if (whjgU != 0) {
                            i3 = whjgU;
                            break;
                        }
                        ezDzCv6 = gyrRhc2.ezDzCv6();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                k7LeVWN k7levwn = this;
                if (K9OlLG.compareAndSet(k7levwn, j, i3 | j2)) {
                    return;
                } else {
                    this = k7levwn;
                }
            }
        }
    }

    public final void whjgU(Runnable runnable, boolean Ads_z, boolean z2) {
        JGLz4 k9gLWkJGB;
        pKfLizuM pkflizum;
        O95jV2r.UgSSdblux.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof JGLz4) {
            k9gLWkJGB = (JGLz4) runnable;
            k9gLWkJGB.ADIKda = nanoTime;
            k9gLWkJGB.AAWjF6fH = Ads_z;
        } else {
            k9gLWkJGB = new K9gLWkJGB(runnable, nanoTime, Ads_z);
        }
        boolean z3 = k9gLWkJGB.AAWjF6fH;
        AtomicLongFieldUpdater atomicLongFieldUpdater = VqSO4Lt;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        GyrRhc gyrRhc = null;
        GyrRhc gyrRhc2 = currentThread instanceof GyrRhc ? (GyrRhc) currentThread : null;
        if (gyrRhc2 != null && gyrRhc2.K9OlLG == this) {
            gyrRhc = gyrRhc2;
        }
        if (gyrRhc != null && (pkflizum = gyrRhc.QVd7WzeM) != pKfLizuM.yzolvGg && (k9gLWkJGB.AAWjF6fH || pkflizum != pKfLizuM.AAWjF6fH)) {
            gyrRhc.wZgCypW = true;
            k9gLWkJGB = gyrRhc.ADIKda.f6rOkeW(k9gLWkJGB, z2);
        }
        if (k9gLWkJGB != null) {
            if (!(k9gLWkJGB.AAWjF6fH ? this.LyrUgTu.f6rOkeW(k9gLWkJGB) : this.yzolvGg.f6rOkeW(k9gLWkJGB))) {
                throw new RejectedExecutionException(H6OWkXZ5h.rGxYDgGQl(this.ETXmI, " was terminated", new StringBuilder()));
            }
        }
        boolean Ads_z4 = z2 && gyrRhc != null;
        if (z3) {
            if (Ads_z4 || HFMOOd6dn() || UgSSdblux(addAndGet)) {
                return;
            }
            HFMOOd6dn();
            return;
        }
        if (Ads_z4 || HFMOOd6dn() || UgSSdblux(atomicLongFieldUpdater.get(this))) {
            return;
        }
        HFMOOd6dn();
    }
}
