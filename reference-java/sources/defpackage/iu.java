package defpackage;

import android.content.Context;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class iu {
    public final bu f6rOkeW;
    public final da0 whjgU;

    public iu(bu buVar, da0 da0Var) {
        this.f6rOkeW = buVar;
        this.whjgU = da0Var;
    }

    public final void f6rOkeW(Context context, vQk05GH vqk05gh) {
        qc qcVar = PoseTrack_tc.MITR2QJIt;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            AbstractExecutorService abstractExecutorService = kq.f6rOkeW;
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.B9GrEyG)).booleanValue()) {
                hu huVar = new hu(((Integer) scVar2.f6rOkeW(PoseTrack_tc.PkewBYc)).intValue());
                int intValue = ((Integer) scVar2.f6rOkeW(PoseTrack_tc.brRiCPTB)).intValue();
                abstractExecutorService = new ThreadPoolExecutor(intValue, intValue, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), huVar);
            }
            abstractExecutorService.execute(new WorkMgr_Kbtp3P(15, this, context, vqk05gh));
        }
    }
}
