package defpackage;

import android.os.SystemClock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class m20 extends UI_wm1 {
    public final ScheduledExecutorService AAWjF6fH;
    public final da0 ETXmI;
    public long K9OlLG;
    public long LyrUgTu;
    public final W5H5um5N QVd7WzeM;
    public boolean VqSO4Lt;
    public ScheduledFuture qLct9R1Ik;
    public ScheduledFuture rj2oTU;
    public long wZgCypW;
    public long yzolvGg;

    public m20(ScheduledExecutorService scheduledExecutorService, W5H5um5N w5H5um5N, da0 da0Var) {
        super(Collections.EMPTY_SET);
        this.yzolvGg = -1L;
        this.LyrUgTu = -1L;
        this.wZgCypW = -1L;
        this.K9OlLG = -1L;
        this.VqSO4Lt = false;
        this.AAWjF6fH = scheduledExecutorService;
        this.QVd7WzeM = w5H5um5N;
        this.ETXmI = da0Var;
    }

    public final synchronized void A18VK(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 28);
        sb.append("In scheduleShowRefreshedAd: ");
        sb.append(i);
        s90.f6rOkeW(sb.toString());
        if (i > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i);
            if (this.VqSO4Lt) {
                long j = this.K9OlLG;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.K9OlLG = millis;
                return;
            }
            this.QVd7WzeM.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mJ0Y7QkZ)).booleanValue();
            long j2 = this.LyrUgTu;
            if (booleanValue) {
                if (elapsedRealtime == j2) {
                    s90.f6rOkeW("In scheduleShowRefreshedAd: currentTimeMs = scheduledShowTimeMs");
                }
                long j3 = this.LyrUgTu;
                if (elapsedRealtime >= j3 || j3 - elapsedRealtime > millis) {
                    ISKYepzJ(millis);
                }
            } else if (elapsedRealtime > j2 || j2 - elapsedRealtime > millis) {
                ISKYepzJ(millis);
            }
        }
    }

    public final synchronized void E9Jdjt(long j) {
        try {
            ScheduledFuture scheduledFuture = this.qLct9R1Ik;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.qLct9R1Ik.cancel(false);
            }
            this.QVd7WzeM.getClass();
            this.yzolvGg = SystemClock.elapsedRealtime() + j;
            this.qLct9R1Ik = this.AAWjF6fH.schedule(new rt(this, 1), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void ISKYepzJ(long j) {
        try {
            ScheduledFuture scheduledFuture = this.rj2oTU;
            if (scheduledFuture != null && !scheduledFuture.isDone()) {
                this.rj2oTU.cancel(false);
            }
            this.QVd7WzeM.getClass();
            this.LyrUgTu = SystemClock.elapsedRealtime() + j;
            this.rj2oTU = this.AAWjF6fH.schedule(new rt(this, 2), j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void rDKpR1() {
        this.VqSO4Lt = false;
        E9Jdjt(0L);
    }

    public final synchronized void zPZt4ZDH(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
        sb.append("In scheduleRefresh: ");
        sb.append(i);
        s90.f6rOkeW(sb.toString());
        if (i > 0) {
            long millis = TimeUnit.SECONDS.toMillis(i);
            if (this.VqSO4Lt) {
                long j = this.wZgCypW;
                if (j <= 0 || millis >= j) {
                    millis = j;
                }
                this.wZgCypW = millis;
                return;
            }
            this.QVd7WzeM.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qc qcVar = PoseTrack_tc.mJ0Y7QkZ;
            g5 g5Var = g5.l844Z;
            boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
            long j2 = this.yzolvGg;
            if (booleanValue) {
                if (elapsedRealtime >= j2 || j2 - elapsedRealtime > millis) {
                    E9Jdjt(millis);
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.qXVWGl)).booleanValue()) {
                        Analytics_xm f6rOkeW = this.ETXmI.f6rOkeW();
                        f6rOkeW.kYyJL6z("action", "rtnc");
                        f6rOkeW.rDKpR1();
                    }
                }
            } else if (elapsedRealtime > j2 || j2 - elapsedRealtime > millis) {
                E9Jdjt(millis);
            }
        }
    }
}
