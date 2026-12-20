package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class g81 extends EffectDef_swMCD5Wa implements ScheduledFuture, h2YQEP, Future {
    public final ScheduledFuture ETXmI;
    public final z61 QVd7WzeM;

    public g81(z61 z61Var, ScheduledFuture scheduledFuture) {
        this.QVd7WzeM = z61Var;
        this.ETXmI = scheduledFuture;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean Ads_z) {
        boolean cancel = this.QVd7WzeM.cancel(Ads_z);
        if (cancel) {
            this.ETXmI.cancel(Ads_z);
        }
        return cancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.ETXmI.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.QVd7WzeM.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.ETXmI.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.QVd7WzeM.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.QVd7WzeM.isDone();
    }

    @Override // defpackage.EffectDef_swMCD5Wa
    public final /* synthetic */ Object j8bBm6Bc() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.h2YQEP
    public final void l844Z(Runnable runnable, Executor executor) {
        this.QVd7WzeM.l844Z(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.QVd7WzeM.get(j, timeUnit);
    }
}
