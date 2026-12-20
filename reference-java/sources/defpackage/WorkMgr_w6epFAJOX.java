package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkMgr_w6epFAJOX {
    public static WorkMgr_w6epFAJOX ETXmI;
    public static WorkMgr_w6epFAJOX QVd7WzeM;
    public static final Object yzolvGg;
    public final vjrotf AAWjF6fH;
    public BroadcastReceiver.PendingResult ADIKda;
    public final g6 HFMOOd6dn;
    public final WorkMgr_QuMH90fp UgSSdblux;
    public final WorkDatabase ezDzCv6;
    public final Context f6rOkeW;
    public final List l844Z;
    public boolean pCMOplmOO = false;
    public final cFE5auiGH ul9uLJUM;
    public final NUGcc17J whjgU;

    static {
        DepthMeshTextureRenderer.A05T2PMh("WorkManagerImpl");
        QVd7WzeM = null;
        ETXmI = null;
        yzolvGg = new Object();
    }

    public WorkMgr_w6epFAJOX(Context context, final NUGcc17J nUGcc17J, cFE5auiGH cfe5auigh, final WorkDatabase workDatabase, final List list, WorkMgr_QuMH90fp quMH90fp, vjrotf vjrotfVar) {
        Context applicationContext = context.getApplicationContext();
        if (GImc2rR.f6rOkeW(applicationContext)) {
            Analytics_xd5R7wH.UgSSdblux("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        DepthMeshTextureRenderer mxOrvpb7 = new DepthMeshTextureRenderer(9);
        synchronized (DepthMeshTextureRenderer.JDp16) {
            DepthMeshTextureRenderer.rDKpR1 = mxOrvpb7;
        }
        this.f6rOkeW = applicationContext;
        this.ul9uLJUM = cfe5auigh;
        this.ezDzCv6 = workDatabase;
        this.UgSSdblux = quMH90fp;
        this.AAWjF6fH = vjrotfVar;
        this.whjgU = nUGcc17J;
        this.l844Z = list;
        this.HFMOOd6dn = new g6(12, workDatabase);
        final ZZggHg zZggHg = ((OfzvRP) cfe5auigh).f6rOkeW;
        int i = WorkMgr_bwZjasqjM.f6rOkeW;
        quMH90fp.f6rOkeW(new ICRoRX9Qm() { // from class: DVFlysvC
            @Override // defpackage.ICRoRX9Qm
            public final void whjgU(eXpGV3HnN expgv3hnn, boolean Ads_z) {
                zZggHg.execute(new WorkMgr_XfxWtpDvZ(list, expgv3hnn, nUGcc17J, workDatabase, 1));
            }
        });
        cfe5auigh.f6rOkeW(new WorkMgr_SXeOw7Th(applicationContext, this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (defpackage.WorkMgr_w6epFAJOX.ETXmI != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        defpackage.WorkMgr_w6epFAJOX.ETXmI = defpackage.EffectDef_gFtJR2g0.rDKpR1(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        defpackage.WorkMgr_w6epFAJOX.QVd7WzeM = defpackage.WorkMgr_w6epFAJOX.ETXmI;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ezDzCv6(Context context, NUGcc17J nUGcc17J) {
        synchronized (yzolvGg) {
            try {
                WorkMgr_w6epFAJOX w6epfajox = QVd7WzeM;
                if (w6epfajox != null && ETXmI != null) {
                    throw new IllegalStateException("WorkManager Net_is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            } finally {
            }
        }
    }

    public static WorkMgr_w6epFAJOX whjgU(Context context) {
        WorkMgr_w6epFAJOX w6epfajox;
        Object obj = yzolvGg;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    w6epfajox = QVd7WzeM;
                    if (w6epfajox == null) {
                        w6epfajox = ETXmI;
                    }
                }
                return w6epfajox;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (w6epfajox != null) {
            return w6epfajox;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager Net_is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    public final void f6rOkeW(RHzaV3u rHzaV3u) {
        List singletonList = Collections.singletonList(rHzaV3u);
        if (singletonList.isEmpty()) {
            Analytics_hLre3N.wZgCypW("enqueue needs at least one WorkRequest.");
            return;
        }
        Wb0Ld2SK wb0Ld2SK = new Wb0Ld2SK(this, singletonList);
        if (!wb0Ld2SK.l844Z) {
            this.ul9uLJUM.f6rOkeW(new WorkMgr_tQx4CXUq(wb0Ld2SK));
        } else {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            TextUtils.join(", ", wb0Ld2SK.ezDzCv6);
            wDcZsq.getClass();
        }
    }

    public final void l844Z() {
        ArrayList whjgU;
        int i = WorkMgr_jIfb3TZbe.LyrUgTu;
        Context context = this.f6rOkeW;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (whjgU = WorkMgr_jIfb3TZbe.whjgU(context, jobScheduler)) != null && !whjgU.isEmpty()) {
            int size = whjgU.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = whjgU.get(i2);
                i2++;
                WorkMgr_jIfb3TZbe.f6rOkeW(jobScheduler, ((JobInfo) obj).getId());
            }
        }
        WorkDatabase workDatabase = this.ezDzCv6;
        WorkMgr_xPpWBp rGxYDgGQl = workDatabase.rGxYDgGQl();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rGxYDgGQl.f6rOkeW;
        workDatabase_Impl.whjgU();
        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) rGxYDgGQl.yzolvGg;
        iIivHb f6rOkeW = yezjerm.f6rOkeW();
        workDatabase_Impl.ezDzCv6();
        try {
            f6rOkeW.f6rOkeW();
            workDatabase_Impl.wZgCypW();
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
            WorkMgr_bwZjasqjM.whjgU(this.whjgU, workDatabase, this.l844Z);
        } catch (Throwable th) {
            workDatabase_Impl.QVd7WzeM();
            yezjerm.ezDzCv6(f6rOkeW);
            throw th;
        }
    }

    public final void ul9uLJUM() {
        synchronized (yzolvGg) {
            try {
                this.pCMOplmOO = true;
                BroadcastReceiver.PendingResult pendingResult = this.ADIKda;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.ADIKda = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
