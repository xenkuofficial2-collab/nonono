package defpackage;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes2.dex */
public final class rMYyXmq implements rdD7DNZX7 {
    public final ScheduledFuture ADIKda;

    public rMYyXmq(ScheduledFuture scheduledFuture) {
        this.ADIKda = scheduledFuture;
    }

    @Override // defpackage.rdD7DNZX7
    public final void f6rOkeW() {
        this.ADIKda.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.ADIKda + ']';
    }
}
