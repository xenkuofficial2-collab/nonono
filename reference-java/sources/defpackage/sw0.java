package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class sw0 implements ow0 {
    public final ScheduledExecutorService f6rOkeW = Executors.newSingleThreadScheduledExecutor();

    @Override // defpackage.ow0
    public final void f6rOkeW(Runnable runnable, long j) {
        this.f6rOkeW.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // defpackage.ow0
    public final void ul9uLJUM() {
    }
}
