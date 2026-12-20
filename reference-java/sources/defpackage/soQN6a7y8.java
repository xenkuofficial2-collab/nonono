package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class soQN6a7y8 extends CU1uagGB implements Runnable {
    public static final long O6GpiiET;
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final soQN6a7y8 rGxYDgGQl;

    static {
        Long l;
        soQN6a7y8 soqn6a7y8 = new soQN6a7y8();
        rGxYDgGQl = soqn6a7y8;
        soqn6a7y8.wDcZsq(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        O6GpiiET = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    public final synchronized void EdgpIq() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            udFZ2CUi();
            notifyAll();
        }
    }

    @Override // defpackage.CU1uagGB
    public final Thread HyZdy() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(rGxYDgGQl.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.CU1uagGB
    public final void Nz1TwXGk(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion Ads_of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.Nz1TwXGk(runnable);
    }

    @Override // defpackage.CU1uagGB
    public final void nxY6Wnl(long j, iDKvz idkvz) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion Ads_of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean DeqBrqJkz;
        ffyVhVy.f6rOkeW.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    if (DeqBrqJkz) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long JDp16 = JDp16();
                    if (JDp16 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = O6GpiiET + nanoTime;
                        }
                        long j2 = j - nanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            EdgpIq();
                            if (DeqBrqJkz()) {
                                return;
                            }
                            HyZdy();
                            return;
                        }
                        if (JDp16 > j2) {
                            JDp16 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (JDp16 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            EdgpIq();
                            if (DeqBrqJkz()) {
                                return;
                            }
                            HyZdy();
                            return;
                        }
                        LockSupport.parkNanos(this, JDp16);
                    }
                }
            }
        } finally {
            _thread = null;
            EdgpIq();
            if (!DeqBrqJkz()) {
                HyZdy();
            }
        }
    }

    @Override // defpackage.CU1uagGB, defpackage.w72Vm
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.FNuV1kd
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // defpackage.CU1uagGB, defpackage.CEVfw
    public final rdD7DNZX7 ul9uLJUM(long j, wW5EYZ ww5eyz, URTwCe9Pt uRTwCe9Pt) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return cIgPAVRt.ADIKda;
        }
        long nanoTime = System.nanoTime();
        yysiE yysie = new yysiE(j2 + nanoTime, ww5eyz);
        NypfFTf(nanoTime, yysie);
        return yysie;
    }
}
