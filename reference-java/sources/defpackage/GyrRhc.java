package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class GyrRhc extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater VqSO4Lt = AtomicIntegerFieldUpdater.newUpdater(GyrRhc.class, "workerCtl$volatile");
    public final DataModel_EyVXRY AAWjF6fH;
    public final DcTWFH76M ADIKda;
    public long ETXmI;
    public final /* synthetic */ k7LeVWN K9OlLG;
    public int LyrUgTu;
    public pKfLizuM QVd7WzeM;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    public boolean wZgCypW;
    private volatile /* synthetic */ int workerCtl$volatile;
    public long yzolvGg;

    public GyrRhc(k7LeVWN k7levwn, int i) {
        this.K9OlLG = k7levwn;
        setDaemon(true);
        setContextClassLoader(k7LeVWN.class.getClassLoader());
        this.ADIKda = new DcTWFH76M();
        this.AAWjF6fH = new DataModel_EyVXRY();
        this.QVd7WzeM = pKfLizuM.ETXmI;
        this.nextParkedWorker = k7LeVWN.rj2oTU;
        int nanoTime = (int) System.nanoTime();
        this.LyrUgTu = nanoTime == 0 ? 42 : nanoTime;
        UgSSdblux(i);
    }

    public final JGLz4 ADIKda(int i) {
        JGLz4 jGLz4;
        long ADIKda;
        AtomicLongFieldUpdater atomicLongFieldUpdater = k7LeVWN.VqSO4Lt;
        k7LeVWN k7levwn = this.K9OlLG;
        int i2 = (int) (atomicLongFieldUpdater.get(k7levwn) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int ul9uLJUM = ul9uLJUM(i2);
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            ul9uLJUM++;
            if (ul9uLJUM > i2) {
                ul9uLJUM = 1;
            }
            GyrRhc gyrRhc = (GyrRhc) k7levwn.wZgCypW.whjgU(ul9uLJUM);
            if (gyrRhc != null && gyrRhc != this) {
                DcTWFH76M dcTWFH76M = gyrRhc.ADIKda;
                if (i == 3) {
                    jGLz4 = dcTWFH76M.UgSSdblux();
                } else {
                    dcTWFH76M.getClass();
                    int i4 = DcTWFH76M.ul9uLJUM.get(dcTWFH76M);
                    int i5 = DcTWFH76M.ezDzCv6.get(dcTWFH76M);
                    boolean Ads_z = i == 1;
                    while (i4 != i5 && (!Ads_z || DcTWFH76M.l844Z.get(dcTWFH76M) != 0)) {
                        int i6 = i4 + 1;
                        jGLz4 = dcTWFH76M.pCMOplmOO(i4, Ads_z);
                        if (jGLz4 != null) {
                            break;
                        }
                        i4 = i6;
                    }
                    jGLz4 = null;
                }
                DataModel_EyVXRY eyVXRY = this.AAWjF6fH;
                if (jGLz4 != null) {
                    eyVXRY.ADIKda = jGLz4;
                    ADIKda = -1;
                } else {
                    ADIKda = dcTWFH76M.ADIKda(i, eyVXRY);
                }
                if (ADIKda == -1) {
                    JGLz4 jGLz42 = (JGLz4) eyVXRY.ADIKda;
                    eyVXRY.ADIKda = null;
                    return jGLz42;
                }
                if (ADIKda > 0) {
                    j = Math.min(j, ADIKda);
                }
            }
        }
        if (j == Long.MAX_VALUE) {
            j = 0;
        }
        this.yzolvGg = j;
        return null;
    }

    public final void HFMOOd6dn(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final void UgSSdblux(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.K9OlLG.ETXmI);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final Object ezDzCv6() {
        return this.nextParkedWorker;
    }

    public final JGLz4 f6rOkeW(boolean Ads_z) {
        JGLz4 l844Z;
        JGLz4 l844Z2;
        long j;
        pKfLizuM pkflizum = this.QVd7WzeM;
        k7LeVWN k7levwn = this.K9OlLG;
        DcTWFH76M dcTWFH76M = this.ADIKda;
        pKfLizuM pkflizum2 = pKfLizuM.ADIKda;
        if (pkflizum != pkflizum2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = k7LeVWN.VqSO4Lt;
            do {
                j = atomicLongFieldUpdater.get(k7levwn);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    JGLz4 HFMOOd6dn = dcTWFH76M.HFMOOd6dn();
                    return (HFMOOd6dn == null && (HFMOOd6dn = (JGLz4) k7levwn.LyrUgTu.ul9uLJUM()) == null) ? ADIKda(1) : HFMOOd6dn;
                }
            } while (!k7LeVWN.VqSO4Lt.compareAndSet(k7levwn, j, j - 4398046511104L));
            this.QVd7WzeM = pkflizum2;
        }
        if (Ads_z) {
            boolean z2 = ul9uLJUM(k7levwn.ADIKda * 2) == 0;
            if (z2 && (l844Z2 = l844Z()) != null) {
                return l844Z2;
            }
            JGLz4 l844Z3 = dcTWFH76M.l844Z();
            if (l844Z3 != null) {
                return l844Z3;
            }
            if (!z2 && (l844Z = l844Z()) != null) {
                return l844Z;
            }
        } else {
            JGLz4 l844Z4 = l844Z();
            if (l844Z4 != null) {
                return l844Z4;
            }
        }
        return ADIKda(3);
    }

    public final JGLz4 l844Z() {
        int ul9uLJUM = ul9uLJUM(2);
        k7LeVWN k7levwn = this.K9OlLG;
        h9P2F h9p2f = k7levwn.LyrUgTu;
        h9P2F h9p2f2 = k7levwn.yzolvGg;
        if (ul9uLJUM == 0) {
            JGLz4 jGLz4 = (JGLz4) h9p2f2.ul9uLJUM();
            return jGLz4 != null ? jGLz4 : (JGLz4) h9p2f.ul9uLJUM();
        }
        JGLz4 jGLz42 = (JGLz4) h9p2f.ul9uLJUM();
        return jGLz42 != null ? jGLz42 : (JGLz4) h9p2f2.ul9uLJUM();
    }

    public final boolean pCMOplmOO(pKfLizuM pkflizum) {
        pKfLizuM pkflizum2 = this.QVd7WzeM;
        boolean Ads_z = pkflizum2 == pKfLizuM.ADIKda;
        if (Ads_z) {
            k7LeVWN.VqSO4Lt.addAndGet(this.K9OlLG, 4398046511104L);
        }
        if (pkflizum2 != pkflizum) {
            this.QVd7WzeM = pkflizum;
        }
        return Ads_z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        loop0: while (true) {
            boolean Ads_z = false;
            while (k7LeVWN.qLct9R1Ik.get(this.K9OlLG) == 0) {
                pKfLizuM pkflizum = this.QVd7WzeM;
                pKfLizuM pkflizum2 = pKfLizuM.yzolvGg;
                if (pkflizum == pkflizum2) {
                    break loop0;
                }
                JGLz4 f6rOkeW = f6rOkeW(this.wZgCypW);
                if (f6rOkeW != null) {
                    this.yzolvGg = 0L;
                    k7LeVWN k7levwn = this.K9OlLG;
                    this.ETXmI = 0L;
                    if (this.QVd7WzeM == pKfLizuM.QVd7WzeM) {
                        this.QVd7WzeM = pKfLizuM.AAWjF6fH;
                    }
                    if (f6rOkeW.AAWjF6fH) {
                        if (pCMOplmOO(pKfLizuM.AAWjF6fH) && !k7levwn.HFMOOd6dn() && !k7levwn.UgSSdblux(k7LeVWN.VqSO4Lt.get(k7levwn))) {
                            k7levwn.HFMOOd6dn();
                        }
                        try {
                            f6rOkeW.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        k7LeVWN.VqSO4Lt.addAndGet(k7levwn, -2097152L);
                        if (this.QVd7WzeM != pkflizum2) {
                            this.QVd7WzeM = pKfLizuM.ETXmI;
                        }
                    } else {
                        try {
                            f6rOkeW.run();
                        } catch (Throwable th2) {
                            Thread currentThread2 = Thread.currentThread();
                            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th2);
                        }
                    }
                } else {
                    this.wZgCypW = false;
                    if (this.yzolvGg == 0) {
                        Object obj = this.nextParkedWorker;
                        ba1 ba1Var = k7LeVWN.rj2oTU;
                        if (obj != ba1Var) {
                            VqSO4Lt.set(this, -1);
                            while (this.nextParkedWorker != k7LeVWN.rj2oTU) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = VqSO4Lt;
                                if (atomicIntegerFieldUpdater.get(this) == -1) {
                                    k7LeVWN k7levwn2 = this.K9OlLG;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = k7LeVWN.qLct9R1Ik;
                                    if (atomicIntegerFieldUpdater2.get(k7levwn2) != 0) {
                                        break;
                                    }
                                    pKfLizuM pkflizum3 = this.QVd7WzeM;
                                    pKfLizuM pkflizum4 = pKfLizuM.yzolvGg;
                                    if (pkflizum3 == pkflizum4) {
                                        break;
                                    }
                                    pCMOplmOO(pKfLizuM.QVd7WzeM);
                                    Thread.interrupted();
                                    if (this.ETXmI == 0) {
                                        j = 2097151;
                                        this.ETXmI = System.nanoTime() + this.K9OlLG.QVd7WzeM;
                                    } else {
                                        j = 2097151;
                                    }
                                    LockSupport.parkNanos(this.K9OlLG.QVd7WzeM);
                                    if (System.nanoTime() - this.ETXmI >= 0) {
                                        this.ETXmI = 0L;
                                        k7LeVWN k7levwn3 = this.K9OlLG;
                                        synchronized (k7levwn3.wZgCypW) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater2.get(k7levwn3) != 0)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = k7LeVWN.VqSO4Lt;
                                                    if (((int) (atomicLongFieldUpdater.get(k7levwn3) & j)) > k7levwn3.ADIKda) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i = this.indexInArray;
                                                            UgSSdblux(0);
                                                            k7levwn3.ul9uLJUM(this, i, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(k7levwn3) & j);
                                                            if (andDecrement != i) {
                                                                Object whjgU = k7levwn3.wZgCypW.whjgU(andDecrement);
                                                                whjgU.getClass();
                                                                GyrRhc gyrRhc = (GyrRhc) whjgU;
                                                                k7levwn3.wZgCypW.ezDzCv6(i, gyrRhc);
                                                                gyrRhc.UgSSdblux(i);
                                                                k7levwn3.ul9uLJUM(gyrRhc, andDecrement, i);
                                                            }
                                                            k7levwn3.wZgCypW.ezDzCv6(andDecrement, null);
                                                            this.QVd7WzeM = pkflizum4;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            k7LeVWN k7levwn4 = this.K9OlLG;
                            if (this.nextParkedWorker == ba1Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = k7LeVWN.K9OlLG;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(k7levwn4);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = k7levwn4.wZgCypW.whjgU((int) (j2 & 2097151));
                                    k7LeVWN k7levwn5 = k7levwn4;
                                    if (k7LeVWN.K9OlLG.compareAndSet(k7levwn5, j2, ((j2 + 2097152) & (-2097152)) | i2)) {
                                        break;
                                    } else {
                                        k7levwn4 = k7levwn5;
                                    }
                                }
                            }
                        }
                    } else if (Ads_z) {
                        pCMOplmOO(pKfLizuM.QVd7WzeM);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.yzolvGg);
                        this.yzolvGg = 0L;
                    } else {
                        Ads_z = true;
                    }
                }
            }
            break loop0;
        }
        pCMOplmOO(pKfLizuM.yzolvGg);
    }

    public final int ul9uLJUM(int i) {
        int i2 = this.LyrUgTu;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.LyrUgTu = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final int whjgU() {
        return this.indexInArray;
    }
}
