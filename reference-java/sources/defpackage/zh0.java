package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class zh0 implements rk0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 0;
    public final Object ul9uLJUM;
    public final long whjgU;

    public zh0(W5H5um5N w5H5um5N, mn0 mn0Var, long j) {
        this.ezDzCv6 = w5H5um5N;
        this.ul9uLJUM = mn0Var;
        this.whjgU = j;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        int i = this.f6rOkeW;
        Object obj = this.ul9uLJUM;
        Object obj2 = this.ezDzCv6;
        switch (i) {
            case 0:
                ((W5H5um5N) obj2).getClass();
                return PoseTrack_fr1.YjE2wtb2(new ai0((mn0) obj, System.currentTimeMillis(), this.whjgU));
            default:
                h2YQEP f6rOkeW = ((rk0) obj2).f6rOkeW();
                TimeUnit timeUnit = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.SdXBdlhcv)).booleanValue() ? TimeUnit.MICROSECONDS : TimeUnit.MILLISECONDS;
                long j = this.whjgU;
                if (j > 0) {
                    f6rOkeW = PoseTrack_fr1.DeqBrqJkz(f6rOkeW, j, timeUnit, (ScheduledExecutorService) obj);
                }
                return PoseTrack_fr1.HyZdy(f6rOkeW, Throwable.class, new th(8, this), kq.pCMOplmOO);
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 4;
            default:
                return ((rk0) this.ezDzCv6).ul9uLJUM();
        }
    }

    public zh0(rk0 rk0Var, long j, ScheduledExecutorService scheduledExecutorService) {
        this.ezDzCv6 = rk0Var;
        this.whjgU = j;
        this.ul9uLJUM = scheduledExecutorService;
    }
}
