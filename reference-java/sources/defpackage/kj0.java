package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class kj0 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public tr1 whjgU;

    public /* synthetic */ kj0() {
        this.f6rOkeW = 19;
    }

    public static void f6rOkeW(kj0 kj0Var, tr1 tr1Var) {
        if (kj0Var.whjgU == null) {
            kj0Var.whjgU = tr1Var;
        } else {
            Analytics_xd5R7wH.ADIKda();
        }
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        Object obj;
        int i = 3;
        int i2 = 4;
        switch (this.f6rOkeW) {
            case 0:
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                dj0 dj0Var = new dj0(jqVar, 0);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.whjgU.ul9uLJUM();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jg6lviN6h)).booleanValue()) {
                    zh0 zh0Var = new zh0(dj0Var, ((Integer) r2.ezDzCv6.f6rOkeW(PoseTrack_tc.XA3eRX)).intValue(), scheduledExecutorService);
                    int i3 = n41.QVd7WzeM;
                    obj = new o41(zh0Var);
                } else {
                    int i4 = n41.QVd7WzeM;
                    obj = s51.qLct9R1Ik;
                }
                Graphics_ucfY3hUbt.lfEweIeJ(obj);
                return obj;
            case 1:
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                return new zh0(new dj0(jqVar2, 1), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hz9TjZ7k)).intValue(), (ScheduledExecutorService) this.whjgU.ul9uLJUM());
            case 2:
                Context f6rOkeW = ((pu) this.whjgU).f6rOkeW();
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new ki0(f6rOkeW, jqVar3, i);
            case 3:
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                return new ki0(jqVar4, ((pu) this.whjgU).f6rOkeW(), i2);
            case 4:
                jq jqVar5 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar5);
                return new ni0(jqVar5, 3, (sb0) this.whjgU.ul9uLJUM());
            case 5:
                return new uh0(4, (ym0) this.whjgU.ul9uLJUM());
            case 6:
                jq jqVar6 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                return new dj0(((pu) this.whjgU).f6rOkeW(), jqVar6);
            case 7:
                jq jqVar7 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar7);
                return new ni0(jqVar7, 4, (pa0) this.whjgU.ul9uLJUM());
            case 8:
                jq jqVar8 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar8);
                return new ki0(jqVar8, ((pu) this.whjgU).f6rOkeW(), 5);
            case 9:
                jq jqVar9 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar9);
                ((pu) this.whjgU).f6rOkeW();
                return new dj0(jqVar9, 4);
            case 10:
                return new pl0((yn0) this.whjgU.ul9uLJUM());
            case 11:
                return new pm0((yn0) this.whjgU.ul9uLJUM());
            case 12:
                return new kp0((lp0) this.whjgU.ul9uLJUM());
            case 13:
                return new kp0((lp0) this.whjgU.ul9uLJUM());
            case 14:
                return new File(new File((File) this.whjgU.ul9uLJUM(), "drgd"), "pcam.jar.tmp");
            case 15:
                return new File(new File((File) this.whjgU.ul9uLJUM(), "ocs"), "pmtd");
            case 16:
                return new File(new File((File) this.whjgU.ul9uLJUM(), "ocs"), "pcbc");
            case 17:
                return new File(new File((File) this.whjgU.ul9uLJUM(), "ocs"), "pcam.jar");
            case 18:
                return new s01((f11) this.whjgU.ul9uLJUM());
            default:
                tr1 tr1Var = this.whjgU;
                if (tr1Var != null) {
                    return tr1Var.ul9uLJUM();
                }
                Analytics_xd5R7wH.ADIKda();
                return null;
        }
    }

    public /* synthetic */ kj0(tr1 tr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
    }
}
