package defpackage;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes2.dex */
public final class ma0 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final or1 whjgU;

    public /* synthetic */ ma0(or1 or1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = or1Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        or1 or1Var = this.whjgU;
        switch (i) {
            case 0:
                na0 na0Var = (na0) or1Var.ul9uLJUM();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                Set LyrUgTu = MLInfer_cn.LyrUgTu(na0Var, jqVar);
                Graphics_ucfY3hUbt.lfEweIeJ(LyrUgTu);
                return LyrUgTu;
            case 1:
                na0 na0Var2 = (na0) or1Var.ul9uLJUM();
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                Set LyrUgTu2 = MLInfer_cn.LyrUgTu(na0Var2, jqVar2);
                Graphics_ucfY3hUbt.lfEweIeJ(LyrUgTu2);
                return LyrUgTu2;
            case 2:
                jb0 jb0Var = (jb0) or1Var.ul9uLJUM();
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new y30(jb0Var, jqVar3);
            case 3:
                jb0 jb0Var2 = (jb0) or1Var.ul9uLJUM();
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                return new y30(jb0Var2, jqVar4);
            case 4:
                jb0 jb0Var3 = (jb0) or1Var.ul9uLJUM();
                jq jqVar5 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar5);
                return new y30(jb0Var3, jqVar5);
            case 5:
                return new y30((hc0) or1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 6:
                return new y30((hc0) or1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 7:
                return new y30((hc0) or1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 8:
                Context context = (Context) or1Var.ul9uLJUM();
                jq jqVar6 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                return new qc0(context, jqVar6, 0);
            case 9:
                sd0 sd0Var = (sd0) or1Var.ul9uLJUM();
                jq jqVar7 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar7);
                return new y30(sd0Var, jqVar7);
            case 10:
                sd0 sd0Var2 = (sd0) or1Var.ul9uLJUM();
                jq jqVar8 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar8);
                return new y30(sd0Var2, jqVar8);
            case 11:
                return new uh0(6, (String) or1Var.ul9uLJUM());
            case 12:
                return new UI_nn0((UI_c6) or1Var.ul9uLJUM());
            case 13:
                return new y30((Ads_xn0) or1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 14:
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, (ThreadFactory) or1Var.ul9uLJUM()));
                Graphics_ucfY3hUbt.lfEweIeJ(unconfigurableScheduledExecutorService);
                return unconfigurableScheduledExecutorService;
            case 15:
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) or1Var.ul9uLJUM();
                jq jqVar9 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar9);
                return new so0(scheduledExecutorService, jqVar9);
            case 16:
                return new pq0((be0) or1Var.ul9uLJUM());
            case 17:
                return new ux0((f11) or1Var.ul9uLJUM());
            case 18:
                return new UI_c11();
            default:
                return new d02((ja0) or1Var.ul9uLJUM());
        }
    }
}
