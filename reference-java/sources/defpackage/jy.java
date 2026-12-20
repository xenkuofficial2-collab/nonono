package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class jy implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final tr1 whjgU;

    public /* synthetic */ jy(tr1 tr1Var, tr1 tr1Var2, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
        this.ezDzCv6 = tr1Var2;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        tr1 tr1Var = this.ezDzCv6;
        tr1 tr1Var2 = this.whjgU;
        switch (i) {
            case 0:
                return new kp(((pu) tr1Var2).f6rOkeW(), ((b10) tr1Var).f6rOkeW().HFMOOd6dn);
            case 1:
                return new c00((f00) tr1Var2.ul9uLJUM(), ((b10) tr1Var).f6rOkeW());
            case 2:
                return new kp(((pu) tr1Var2).f6rOkeW(), ((b10) tr1Var).f6rOkeW().HFMOOd6dn);
            case 3:
                ld ldVar = (ld) tr1Var2.ul9uLJUM();
                W5H5um5N w5H5um5N = (W5H5um5N) tr1Var.ul9uLJUM();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new Graphics_x60(ldVar, w5H5um5N, jqVar);
            case 4:
                return new na0((la0) tr1Var2.ul9uLJUM(), (Ads_cv) tr1Var.ul9uLJUM());
            case 5:
                return new hc0(((pu) tr1Var2).f6rOkeW(), (da0) tr1Var.ul9uLJUM());
            case 6:
                return new xc0(((pu) tr1Var2).f6rOkeW(), (Analytics_lp) tr1Var.ul9uLJUM());
            case 7:
                return new zh0((cj0) tr1Var2.ul9uLJUM(), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.o0ZUlGl)).intValue(), (ScheduledExecutorService) tr1Var.ul9uLJUM());
            case 8:
                return new zh0((cj0) tr1Var2.ul9uLJUM(), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.vHLkArS)).intValue(), (ScheduledExecutorService) tr1Var.ul9uLJUM());
            case 9:
                Analytics_lp lpVar = (Analytics_lp) tr1Var2.ul9uLJUM();
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                return new fi0(3, lpVar, jqVar2, ((pu) tr1Var).f6rOkeW());
            case 10:
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) tr1Var2.ul9uLJUM();
                ((pu) tr1Var).f6rOkeW();
                return new uh0(7, scheduledExecutorService);
            case 11:
                return new Ads_xn0(((pu) tr1Var2).f6rOkeW(), ((xu) tr1Var).ul9uLJUM());
            case 12:
                return new cp0(((pu) tr1Var2).f6rOkeW(), (kp0) tr1Var.ul9uLJUM());
            default:
                return new o01((ExecutorService) tr1Var2.ul9uLJUM(), (f11) tr1Var.ul9uLJUM());
        }
    }
}
