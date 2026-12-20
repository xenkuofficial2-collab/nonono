package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class pq implements h2YQEP {
    public final l81 ADIKda = new l81();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean Ads_z) {
        return this.ADIKda.cancel(Ads_z);
    }

    public final boolean f6rOkeW(Object obj) {
        boolean ezDzCv6 = this.ADIKda.ezDzCv6(obj);
        if (!ezDzCv6) {
            h32.YjE2wtb2.pCMOplmOO.l844Z("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
        }
        return ezDzCv6;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.ADIKda.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ADIKda.ADIKda instanceof t61;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.ADIKda.isDone();
    }

    @Override // defpackage.h2YQEP
    public final void l844Z(Runnable runnable, Executor executor) {
        this.ADIKda.l844Z(runnable, executor);
    }

    public final void whjgU(Throwable th) {
        if (this.ADIKda.ul9uLJUM(th)) {
            return;
        }
        h32.YjE2wtb2.pCMOplmOO.l844Z("SettableFuture", new IllegalStateException("Provided SettableFuture with multiple values."));
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.ADIKda.get(j, timeUnit);
    }
}
