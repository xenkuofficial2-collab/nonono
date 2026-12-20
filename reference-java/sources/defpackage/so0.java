package defpackage;

import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class so0 implements g9 {
    public final Executor AAWjF6fH;
    public final ScheduledExecutorService ADIKda;
    public final HashMap QVd7WzeM = new HashMap();
    public boolean ETXmI = false;

    public so0(ScheduledExecutorService scheduledExecutorService, jq jqVar) {
        this.ADIKda = scheduledExecutorService;
        this.AAWjF6fH = jqVar;
    }

    public final synchronized void f6rOkeW(Runnable runnable, long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (!this.ETXmI) {
                    h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(this);
                    this.ETXmI = true;
                }
                h32.YjE2wtb2.QVd7WzeM.getClass();
                ro0 ro0Var = new ro0(this, runnable, System.currentTimeMillis() + j);
                ScheduledFuture<?> schedule = this.ADIKda.schedule(new UI_n50(26, ro0Var), j, timeUnit);
                ro0Var.ezDzCv6 = schedule;
                this.QVd7WzeM.put(schedule, ro0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g9
    public final void rinpGNjq6(boolean Ads_z) {
        if (Ads_z) {
            this.AAWjF6fH.execute(new UI_n50(27, this));
        }
    }
}
