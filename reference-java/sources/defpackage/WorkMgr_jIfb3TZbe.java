package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class WorkMgr_jIfb3TZbe implements Kd08E8H2 {
    public static final /* synthetic */ int LyrUgTu = 0;
    public final JobScheduler AAWjF6fH;
    public final Context ADIKda;
    public final WorkDatabase ETXmI;
    public final WorkMgr_QAg4WUUv QVd7WzeM;
    public final NUGcc17J yzolvGg;

    static {
        DepthMeshTextureRenderer.A05T2PMh("SystemJobScheduler");
    }

    public WorkMgr_jIfb3TZbe(Context context, WorkDatabase workDatabase, NUGcc17J nUGcc17J) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        WorkMgr_QAg4WUUv qAg4WUUv = new WorkMgr_QAg4WUUv(context, nUGcc17J.ezDzCv6);
        this.ADIKda = context;
        this.AAWjF6fH = jobScheduler;
        this.QVd7WzeM = qAg4WUUv;
        this.ETXmI = workDatabase;
        this.yzolvGg = nUGcc17J;
    }

    public static eXpGV3HnN UgSSdblux(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new eXpGV3HnN(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static void f6rOkeW(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable unused) {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i));
            wDcZsq.getClass();
        }
    }

    public static ArrayList whjgU(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable unused) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void HFMOOd6dn(WorkMgr_JfxwV jfxwV, int i) {
        int i2;
        JobScheduler jobScheduler = this.AAWjF6fH;
        WorkMgr_QAg4WUUv qAg4WUUv = this.QVd7WzeM;
        qAg4WUUv.getClass();
        Eq0h9UWZu eq0h9UWZu = jfxwV.AAWjF6fH;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", jfxwV.f6rOkeW);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", jfxwV.rGxYDgGQl);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", jfxwV.ezDzCv6());
        JobInfo.Builder builder = new JobInfo.Builder(i, qAg4WUUv.f6rOkeW);
        boolean Ads_z = eq0h9UWZu.whjgU;
        Set<aGfEy52Y> set = eq0h9UWZu.pCMOplmOO;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(Ads_z);
        boolean z2 = eq0h9UWZu.ezDzCv6;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        int i3 = eq0h9UWZu.f6rOkeW;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30 || i3 != 6) {
            int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i3);
            if (YjE2wtb2 != 0) {
                if (YjE2wtb2 != 1) {
                    if (YjE2wtb2 != 2) {
                        i2 = 3;
                        if (YjE2wtb2 != 3) {
                            i2 = 4;
                            if (YjE2wtb2 != 4) {
                                DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                                switch (i3) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        wDcZsq.getClass();
                                        break;
                                    default:
                                        throw null;
                                }
                            }
                        }
                    } else {
                        i2 = 2;
                    }
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(jfxwV.yzolvGg, jfxwV.ETXmI == 2 ? 0 : 1);
        }
        long f6rOkeW = jfxwV.f6rOkeW();
        qAg4WUUv.whjgU.getClass();
        long max = Math.max(f6rOkeW - System.currentTimeMillis(), 0L);
        if (i4 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!jfxwV.VqSO4Lt) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (aGfEy52Y agfey52y : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(agfey52y.f6rOkeW, agfey52y.whjgU ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(eq0h9UWZu.UgSSdblux);
            extras.setTriggerContentMaxDelay(eq0h9UWZu.HFMOOd6dn);
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(eq0h9UWZu.ul9uLJUM);
        extras.setRequiresStorageNotLow(eq0h9UWZu.l844Z);
        Object[] objArr = jfxwV.QVd7WzeM > 0;
        Object[] objArr2 = max > 0;
        if (Build.VERSION.SDK_INT >= 31 && jfxwV.VqSO4Lt && objArr == false && objArr2 == false) {
            extras.setExpedited(true);
        }
        JobInfo build = extras.build();
        DepthMeshTextureRenderer.wDcZsq().getClass();
        try {
            if (jobScheduler.schedule(build) == 0) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                if (jfxwV.VqSO4Lt && jfxwV.qLct9R1Ik == 1) {
                    jfxwV.VqSO4Lt = false;
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    HFMOOd6dn(jfxwV, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList whjgU = whjgU(this.ADIKda, jobScheduler);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; Ads_we have %d tracked jobs in our DB; our Configuration limit Net_is %d.", Integer.valueOf(whjgU != null ? whjgU.size() : 0), Integer.valueOf(this.ETXmI.rGxYDgGQl().AAWjF6fH().size()), Integer.valueOf(this.yzolvGg.ADIKda));
            DepthMeshTextureRenderer.wDcZsq().getClass();
            throw new IllegalStateException(format, e);
        } catch (Throwable unused) {
            DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
            jfxwV.toString();
            wDcZsq2.getClass();
        }
    }

    @Override // defpackage.Kd08E8H2
    public final boolean ezDzCv6() {
        return true;
    }

    @Override // defpackage.Kd08E8H2
    public final void l844Z(WorkMgr_JfxwV... jfxwVArr) {
        int intValue;
        NUGcc17J nUGcc17J = this.yzolvGg;
        WorkDatabase workDatabase = this.ETXmI;
        final GLRender_qv0 qv0Var = new GLRender_qv0(workDatabase);
        for (WorkMgr_JfxwV jfxwV : jfxwVArr) {
            workDatabase.ezDzCv6();
            try {
                WorkMgr_JfxwV LyrUgTu2 = workDatabase.rGxYDgGQl().LyrUgTu(jfxwV.f6rOkeW);
                if (LyrUgTu2 == null) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    workDatabase.wZgCypW();
                } else if (LyrUgTu2.whjgU != 1) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    workDatabase.wZgCypW();
                } else {
                    eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(jfxwV);
                    zMrbncyEP ezDzCv6 = workDatabase.K9OlLG().ezDzCv6(VqSO4Lt);
                    if (ezDzCv6 != null) {
                        intValue = ezDzCv6.ezDzCv6;
                    } else {
                        nUGcc17J.getClass();
                        final int i = nUGcc17J.HFMOOd6dn;
                        Object LyrUgTu3 = ((WorkDatabase) qv0Var.ADIKda).LyrUgTu(new Callable() { // from class: rd13F
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = (WorkDatabase) GLRender_qv0.this.ADIKda;
                                Long ADIKda = workDatabase2.ETXmI().ADIKda("next_job_scheduler_id");
                                int i2 = 0;
                                int longValue = ADIKda != null ? (int) ADIKda.longValue() : 0;
                                workDatabase2.ETXmI().AAWjF6fH(new f77t8IELi("next_job_scheduler_id", Long.valueOf(longValue == Integer.MAX_VALUE ? 0 : longValue + 1)));
                                if (longValue < 0 || longValue > i) {
                                    workDatabase2.ETXmI().AAWjF6fH(new f77t8IELi("next_job_scheduler_id", 1L));
                                } else {
                                    i2 = longValue;
                                }
                                return Integer.valueOf(i2);
                            }
                        });
                        LyrUgTu3.getClass();
                        intValue = ((Number) LyrUgTu3).intValue();
                    }
                    if (ezDzCv6 == null) {
                        workDatabase.K9OlLG().l844Z(new zMrbncyEP(VqSO4Lt.f6rOkeW, VqSO4Lt.whjgU, intValue));
                    }
                    HFMOOd6dn(jfxwV, intValue);
                    workDatabase.wZgCypW();
                }
            } finally {
                workDatabase.QVd7WzeM();
            }
        }
    }

    @Override // defpackage.Kd08E8H2
    public final void ul9uLJUM(String str) {
        ArrayList arrayList;
        Context context = this.ADIKda;
        JobScheduler jobScheduler = this.AAWjF6fH;
        ArrayList whjgU = whjgU(context, jobScheduler);
        int i = 0;
        if (whjgU == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = whjgU.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = whjgU.get(i2);
                i2++;
                JobInfo jobInfo = (JobInfo) obj;
                eXpGV3HnN UgSSdblux = UgSSdblux(jobInfo);
                if (UgSSdblux != null && str.equals(UgSSdblux.f6rOkeW)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            f6rOkeW(jobScheduler, ((Integer) obj2).intValue());
        }
        UI_ktUO5n5xH K9OlLG = this.ETXmI.K9OlLG();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) K9OlLG.AAWjF6fH;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) K9OlLG.yzolvGg;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        if (str == null) {
            f6rOkeW.rj2oTU(1);
        } else {
            f6rOkeW.l844Z(1, str);
        }
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
        } finally {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
        }
    }
}
