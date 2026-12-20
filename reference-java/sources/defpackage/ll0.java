package defpackage;

import java.util.Arrays;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ll0 implements rk0 {
    public final ScheduledExecutorService ezDzCv6;
    public final eq f6rOkeW;
    public final int l844Z;
    public final jq ul9uLJUM;
    public final boolean whjgU;

    public ll0(eq eqVar, boolean Ads_z, jq jqVar, ScheduledExecutorService scheduledExecutorService, int i) {
        this.f6rOkeW = eqVar;
        this.whjgU = Ads_z;
        this.ul9uLJUM = jqVar;
        this.ezDzCv6 = scheduledExecutorService;
        this.l844Z = i;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        qc qcVar = PoseTrack_tc.ezTY0;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && this.whjgU) {
            return PoseTrack_fr1.YjE2wtb2(new ci0(null, 6));
        }
        if (!Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.XjrT0j)).split(",")).contains(String.valueOf(this.l844Z))) {
            return PoseTrack_fr1.YjE2wtb2(new ci0(null, 6));
        }
        c81 c81Var = c81.AAWjF6fH;
        xUr1Qlpx xur1qlpx = xUr1Qlpx.rGxYDgGQl;
        jq jqVar = this.ul9uLJUM;
        return PoseTrack_fr1.jFnKp(PoseTrack_fr1.DeqBrqJkz(PoseTrack_fr1.vnhhF08tq(c81Var, xur1qlpx, jqVar), ((Long) re.whjgU.udFZ2CUi()).longValue(), TimeUnit.MILLISECONDS, this.ezDzCv6), Exception.class, new N8jPnP9z(7, this), jqVar);
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return 50;
    }
}
