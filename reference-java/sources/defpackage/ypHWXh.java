package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ypHWXh extends O7tD5fvr implements CEVfw {
    public final Executor QVd7WzeM;

    public ypHWXh(Executor executor) {
        this.QVd7WzeM = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.QVd7WzeM;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ypHWXh) && ((ypHWXh) obj).QVd7WzeM == this.QVd7WzeM;
    }

    public final int hashCode() {
        return System.identityHashCode(this.QVd7WzeM);
    }

    @Override // defpackage.FNuV1kd
    public final void kYyJL6z(URTwCe9Pt uRTwCe9Pt, Runnable runnable) {
        try {
            this.QVd7WzeM.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            EffectDef_gFtJR2g0.v1apS(uRTwCe9Pt, cancellationException);
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            Mw1GEbyG.QVd7WzeM.kYyJL6z(uRTwCe9Pt, runnable);
        }
    }

    @Override // defpackage.CEVfw
    public final void qLct9R1Ik(long j, PoseTrack_fPHcPXCO fphcpxco) {
        Executor executor = this.QVd7WzeM;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            Graphics_d10 d10Var = new Graphics_d10(this, 4, fphcpxco);
            URTwCe9Pt uRTwCe9Pt = fphcpxco.yzolvGg;
            try {
                scheduledFuture = scheduledExecutorService.schedule(d10Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                EffectDef_gFtJR2g0.v1apS(uRTwCe9Pt, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            fphcpxco.v1apS(new PoseTrack_hLKjRV1Af(0, scheduledFuture));
        } else {
            soQN6a7y8.rGxYDgGQl.qLct9R1Ik(j, fphcpxco);
        }
    }

    @Override // defpackage.FNuV1kd
    public final String toString() {
        return this.QVd7WzeM.toString();
    }

    @Override // defpackage.CEVfw
    public final rdD7DNZX7 ul9uLJUM(long j, wW5EYZ ww5eyz, URTwCe9Pt uRTwCe9Pt) {
        Executor executor = this.QVd7WzeM;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(ww5eyz, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                EffectDef_gFtJR2g0.v1apS(uRTwCe9Pt, cancellationException);
            }
        }
        return scheduledFuture != null ? new rMYyXmq(scheduledFuture) : soQN6a7y8.rGxYDgGQl.ul9uLJUM(j, ww5eyz, uRTwCe9Pt);
    }
}
