package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class cg0 implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final tr1 ul9uLJUM;
    public final tr1 whjgU;

    public /* synthetic */ cg0(tr1 tr1Var, tr1 tr1Var2, tr1 tr1Var3, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
        this.ezDzCv6 = tr1Var2;
        this.ul9uLJUM = tr1Var3;
    }

    public xh0 f6rOkeW() {
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new xh0(jqVar, (Ads_b90) this.whjgU.ul9uLJUM(), (Ads_eb0) this.ezDzCv6.ul9uLJUM(), (ji0) this.ul9uLJUM.ul9uLJUM(), 2);
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        tr1 tr1Var = this.ul9uLJUM;
        tr1 tr1Var2 = this.ezDzCv6;
        tr1 tr1Var3 = this.whjgU;
        switch (i) {
            case 0:
                return new UI_SfPYoFu(16, (tn0) tr1Var3.ul9uLJUM(), (a90) tr1Var2.ul9uLJUM(), (da0) tr1Var.ul9uLJUM());
            case 1:
                return f6rOkeW();
            case 2:
                Context f6rOkeW = ((pu) tr1Var3).f6rOkeW();
                eq eqVar = (eq) tr1Var2.ul9uLJUM();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) tr1Var.ul9uLJUM();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new pi0(f6rOkeW, eqVar, scheduledExecutorService, jqVar);
            case 3:
                rk0 uh0Var = new uh0(0, ((pu) ((wh0) tr1Var3).f6rOkeW).f6rOkeW());
                rk0 rk0Var = (cj0) tr1Var2.ul9uLJUM();
                if (true == ((List) tr1Var.ul9uLJUM()).contains("2")) {
                    uh0Var = rk0Var;
                }
                Graphics_ucfY3hUbt.lfEweIeJ(uh0Var);
                return uh0Var;
            case 4:
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                dj0 dj0Var = new dj0(jqVar2, 2);
                cj0 cj0Var = (cj0) tr1Var3.ul9uLJUM();
                List list = (List) tr1Var2.ul9uLJUM();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) tr1Var.ul9uLJUM();
                if (list.contains("24")) {
                    return new zh0(cj0Var, ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Oibdn4l)).intValue(), scheduledExecutorService2);
                }
                return new zh0(dj0Var, ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Oibdn4l)).intValue(), scheduledExecutorService2);
            case 5:
                rk0 ul9uLJUM = ((gk0) tr1Var3).ul9uLJUM();
                rk0 rk0Var2 = (cj0) tr1Var2.ul9uLJUM();
                if (true == ((List) tr1Var.ul9uLJUM()).contains("29")) {
                    ul9uLJUM = rk0Var2;
                }
                Graphics_ucfY3hUbt.lfEweIeJ(ul9uLJUM);
                return ul9uLJUM;
            case 6:
                return new jz0((Context) tr1Var3.ul9uLJUM(), (zv0) tr1Var2.ul9uLJUM(), (UI_t01) tr1Var.ul9uLJUM());
            case 7:
                return new iz0((Context) tr1Var3.ul9uLJUM(), (ExecutorService) tr1Var2.ul9uLJUM(), (dx0) tr1Var.ul9uLJUM());
            default:
                return new r01((f11) tr1Var2.ul9uLJUM(), ((zv0) tr1Var.ul9uLJUM()).vm8bbaTX().efpUr());
        }
    }
}
