package defpackage;

import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class n10 extends UI_wm1 implements k10 {
    public final ScheduledExecutorService AAWjF6fH;
    public boolean ETXmI;
    public ScheduledFuture QVd7WzeM;

    public n10(m10 m10Var, Set set, jq jqVar, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.ETXmI = false;
        this.AAWjF6fH = scheduledExecutorService;
        ojng3(m10Var, jqVar);
    }

    @Override // defpackage.k10
    public final void pKfbhz1(q40 q40Var) {
        if (this.ETXmI) {
            return;
        }
        ScheduledFuture scheduledFuture = this.QVd7WzeM;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        jjkMY231E(new zk(3, q40Var));
    }

    @Override // defpackage.k10
    public final void wDcZsq(Ads_q90 q90Var) {
        jjkMY231E(new g6(29, q90Var));
    }

    @Override // defpackage.k10
    public final void whjgU() {
        jjkMY231E(to.AAWjF6fH);
    }

    public final void zPZt4ZDH() {
        this.QVd7WzeM = this.AAWjF6fH.schedule(new Net_uc(28, this), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BEo3CeU)).intValue(), TimeUnit.MILLISECONDS);
    }
}
