package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* loaded from: classes.dex */
public final /* synthetic */ class WorkMgr_uDCIpd extends igZqu implements YsV9M {
    public static final WorkMgr_uDCIpd VqSO4Lt = new WorkMgr_uDCIpd(6, EffectDef_gFtJR2g0.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // defpackage.YsV9M
    public final Object UgSSdblux(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        NUGcc17J nUGcc17J = (NUGcc17J) obj2;
        cFE5auiGH cfe5auigh = (cFE5auiGH) obj3;
        vjrotf vjrotfVar = (vjrotf) obj5;
        WorkMgr_QuMH90fp quMH90fp = (WorkMgr_QuMH90fp) obj6;
        context.getClass();
        cfe5auigh.getClass();
        vjrotfVar.getClass();
        int i = WorkMgr_bwZjasqjM.f6rOkeW;
        WorkMgr_jIfb3TZbe jifb3tzbe = new WorkMgr_jIfb3TZbe(context, (WorkDatabase) obj4, nUGcc17J);
        SqeX2.f6rOkeW(context, SystemJobService.class, true);
        DepthMeshTextureRenderer.wDcZsq().getClass();
        return oq9Xze3p.w1oFEcp8(jifb3tzbe, new LaTX9(context, nUGcc17J, vjrotfVar, quMH90fp, new Analytics_xm(quMH90fp, cfe5auigh), cfe5auigh));
    }
}
