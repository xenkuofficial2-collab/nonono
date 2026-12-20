package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class LyYQMOGGk {
    public int AAWjF6fH;
    public final v01 ADIKda;
    public final ThreadPoolExecutor HFMOOd6dn;
    public long QVd7WzeM;
    public final ArrayBlockingQueue UgSSdblux;
    public final long ezDzCv6;
    public final double f6rOkeW;
    public final int l844Z;
    public final Graphics_VfGLH9F pCMOplmOO;
    public final long ul9uLJUM;
    public final double whjgU;

    public LyYQMOGGk(Graphics_VfGLH9F vfGLH9F, y8Gazsl y8gazsl, v01 v01Var) {
        double d = y8gazsl.ul9uLJUM;
        double d2 = y8gazsl.l844Z;
        this.f6rOkeW = d;
        this.whjgU = d2;
        this.ezDzCv6 = y8gazsl.UgSSdblux * 1000;
        this.pCMOplmOO = vfGLH9F;
        this.ADIKda = v01Var;
        this.ul9uLJUM = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.l844Z = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.UgSSdblux = arrayBlockingQueue;
        this.HFMOOd6dn = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.AAWjF6fH = 0;
        this.QVd7WzeM = 0L;
    }

    public final int f6rOkeW() {
        if (this.QVd7WzeM == 0) {
            this.QVd7WzeM = System.currentTimeMillis();
        }
        int currentTimeMillis = (int) ((System.currentTimeMillis() - this.QVd7WzeM) / this.ezDzCv6);
        int size = this.UgSSdblux.size();
        int i = this.AAWjF6fH;
        int min = size == this.l844Z ? Math.min(100, i + currentTimeMillis) : Math.max(0, i - currentTimeMillis);
        if (this.AAWjF6fH != min) {
            this.AAWjF6fH = min;
            this.QVd7WzeM = System.currentTimeMillis();
        }
        return min;
    }

    public final void whjgU(final ZoK0I6 zoK0I6, final pvwaZB pvwazb) {
        Log.isLoggable("FirebaseCrashlytics", 3);
        final boolean Ads_z = SystemClock.elapsedRealtime() - this.ul9uLJUM < 2000;
        this.pCMOplmOO.K9OlLG(new Kuj6h(zoK0I6.f6rOkeW, lQsc9bML5.QVd7WzeM), new TiGZIM7q() { // from class: Wuu9Cpq
            @Override // defpackage.TiGZIM7q
            public final void whjgU(Exception exc) {
                pvwaZB pvwazb2 = pvwazb;
                if (exc != null) {
                    pvwazb2.whjgU(exc);
                    return;
                }
                if (Ads_z) {
                    boolean z2 = true;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new Graphics_gSRIzyH7(LyYQMOGGk.this, 22, countDownLatch)).start();
                    ExecutorService executorService = hsuLHbC.f6rOkeW;
                    boolean z3 = false;
                    try {
                        long j = 2000000000;
                        long nanoTime = System.nanoTime() + 2000000000;
                        while (true) {
                            try {
                                try {
                                    countDownLatch.await(j, TimeUnit.NANOSECONDS);
                                    break;
                                } catch (InterruptedException unused) {
                                    j = nanoTime - System.nanoTime();
                                    z3 = true;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (z2) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z3) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = z3;
                    }
                }
                pvwazb2.ezDzCv6(zoK0I6);
            }
        });
    }
}
