package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class qw0 implements ow0 {
    public final Executor f6rOkeW;
    public final PriorityQueue whjgU = new PriorityQueue();

    public qw0(Executor executor) {
        this.f6rOkeW = executor;
    }

    @Override // defpackage.ow0
    public final void f6rOkeW(Runnable runnable, long j) {
        if (j <= 0) {
            this.f6rOkeW.execute(runnable);
            return;
        }
        rw0 rw0Var = new rw0(runnable, SystemClock.elapsedRealtime() + j);
        PriorityQueue priorityQueue = this.whjgU;
        synchronized (priorityQueue) {
            priorityQueue.add(rw0Var);
        }
    }

    @Override // defpackage.ow0
    public final void ul9uLJUM() {
        PriorityQueue priorityQueue = this.whjgU;
        synchronized (priorityQueue) {
            try {
                if (priorityQueue.isEmpty()) {
                    return;
                }
                PriorityQueue priorityQueue2 = new PriorityQueue();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                for (rw0 rw0Var = (rw0) priorityQueue.peek(); rw0Var != null && rw0Var.AAWjF6fH <= elapsedRealtime; rw0Var = (rw0) priorityQueue.peek()) {
                    priorityQueue2.add(rw0Var);
                }
                Iterator it = priorityQueue2.iterator();
                while (it.hasNext()) {
                    try {
                        this.f6rOkeW.execute(((rw0) it.next()).ADIKda);
                    } catch (RuntimeException unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
