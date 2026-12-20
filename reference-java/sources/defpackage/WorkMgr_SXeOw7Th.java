package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkMgr_SXeOw7Th implements Runnable {
    public static final long yzolvGg;
    public final WorkMgr_w6epFAJOX AAWjF6fH;
    public final Context ADIKda;
    public int ETXmI = 0;
    public final g6 QVd7WzeM;

    static {
        DepthMeshTextureRenderer.A05T2PMh("ForceStopRunnable");
        yzolvGg = 315360000000L;
    }

    public WorkMgr_SXeOw7Th(Context context, WorkMgr_w6epFAJOX w6epfajox) {
        this.ADIKda = context.getApplicationContext();
        this.AAWjF6fH = w6epfajox;
        this.QVd7WzeM = w6epfajox.HFMOOd6dn;
    }

    public static void whjgU(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long currentTimeMillis = System.currentTimeMillis() + yzolvGg;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void f6rOkeW() {
        boolean Ads_z;
        int i;
        PendingIntent broadcast;
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        g6 g6Var = this.QVd7WzeM;
        WorkMgr_w6epFAJOX w6epfajox = this.AAWjF6fH;
        WorkDatabase workDatabase = w6epfajox.ezDzCv6;
        NUGcc17J nUGcc17J = w6epfajox.whjgU;
        g6 g6Var2 = w6epfajox.HFMOOd6dn;
        workDatabase = w6epfajox.ezDzCv6;
        int i2 = WorkMgr_jIfb3TZbe.LyrUgTu;
        Context context = this.ADIKda;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList whjgU = WorkMgr_jIfb3TZbe.whjgU(context, jobScheduler);
        UI_ktUO5n5xH K9OlLG = workDatabase.K9OlLG();
        K9OlLG.getClass();
        ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) K9OlLG.AAWjF6fH;
        workDatabase_Impl.whjgU();
        Cursor yzolvGg2 = workDatabase_Impl.yzolvGg(ezDzCv6);
        try {
            ArrayList arrayList = new ArrayList(yzolvGg2.getCount());
            while (yzolvGg2.moveToNext()) {
                arrayList.add(yzolvGg2.isNull(0) ? null : yzolvGg2.getString(0));
            }
            HashSet hashSet = new HashSet(whjgU != null ? whjgU.size() : 0);
            if (whjgU != null && !whjgU.isEmpty()) {
                int size = whjgU.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = whjgU.get(i3);
                    i3++;
                    JobInfo jobInfo = (JobInfo) obj;
                    eXpGV3HnN UgSSdblux = WorkMgr_jIfb3TZbe.UgSSdblux(jobInfo);
                    if (UgSSdblux != null) {
                        hashSet.add(UgSSdblux.f6rOkeW);
                    } else {
                        WorkMgr_jIfb3TZbe.f6rOkeW(jobScheduler, jobInfo.getId());
                    }
                }
            }
            int size2 = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    Ads_z = false;
                    break;
                }
                Object obj2 = arrayList.get(i4);
                i4++;
                if (!hashSet.contains((String) obj2)) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    Ads_z = true;
                    break;
                }
            }
            if (Ads_z) {
                workDatabase.ezDzCv6();
                try {
                    WorkMgr_xPpWBp rGxYDgGQl = workDatabase.rGxYDgGQl();
                    int size3 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList.get(i5);
                        i5++;
                        rGxYDgGQl.wZgCypW(-1L, (String) obj3);
                    }
                    workDatabase.wZgCypW();
                    workDatabase.QVd7WzeM();
                } catch (Throwable th) {
                    throw th;
                }
            }
            WorkMgr_xPpWBp rGxYDgGQl2 = workDatabase.rGxYDgGQl();
            PoseTrack_BwRocq rj2oTU = workDatabase.rj2oTU();
            workDatabase.ezDzCv6();
            try {
                ArrayList ADIKda = rGxYDgGQl2.ADIKda();
                boolean isEmpty = ADIKda.isEmpty();
                if (!isEmpty) {
                    int size4 = ADIKda.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = ADIKda.get(i6);
                        i6++;
                        String str = ((WorkMgr_JfxwV) obj4).f6rOkeW;
                        rGxYDgGQl2.LjzdkTaiR(1, str);
                        rGxYDgGQl2.kYyJL6z(-512, str);
                        rGxYDgGQl2.wZgCypW(-1L, str);
                        isEmpty = isEmpty;
                    }
                }
                boolean z2 = isEmpty;
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) rj2oTU.ADIKda;
                workDatabase_Impl2.whjgU();
                WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) rj2oTU.ETXmI;
                iIivHb f6rOkeW = yezjerm.f6rOkeW();
                workDatabase_Impl2.ezDzCv6();
                try {
                    f6rOkeW.f6rOkeW();
                    workDatabase_Impl2.wZgCypW();
                    workDatabase_Impl2.QVd7WzeM();
                    yezjerm.ezDzCv6(f6rOkeW);
                    workDatabase.wZgCypW();
                    workDatabase.QVd7WzeM();
                    boolean z3 = !z2 || Ads_z;
                    Long ADIKda2 = ((WorkDatabase) g6Var2.AAWjF6fH).ETXmI().ADIKda("reschedule_needed");
                    if (ADIKda2 != null && ADIKda2.longValue() == 1) {
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                        w6epfajox.l844Z();
                        g6Var2.getClass();
                        ((WorkDatabase) g6Var2.AAWjF6fH).ETXmI().AAWjF6fH(new f77t8IELi("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        i = Build.VERSION.SDK_INT;
                        int i7 = i >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        broadcast = PendingIntent.getBroadcast(context, -1, intent, i7);
                    } catch (IllegalArgumentException | SecurityException unused) {
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                    }
                    if (i >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long ADIKda3 = ((WorkDatabase) g6Var.AAWjF6fH).ETXmI().ADIKda("last_force_stop_ms");
                            long longValue = ADIKda3 != null ? ADIKda3.longValue() : 0L;
                            for (int Ads_i8 = 0; Ads_i8 < historicalProcessExitReasons.size(); Ads_i8++) {
                                ApplicationExitInfo ADIKda4 = saBwNACiN.ADIKda(historicalProcessExitReasons.get(Ads_i8));
                                reason = ADIKda4.getReason();
                                if (reason == 10) {
                                    timestamp = ADIKda4.getTimestamp();
                                    if (timestamp >= longValue) {
                                        DepthMeshTextureRenderer.wDcZsq().getClass();
                                        w6epfajox.l844Z();
                                        nUGcc17J.ezDzCv6.getClass();
                                        long currentTimeMillis = System.currentTimeMillis();
                                        g6Var.getClass();
                                        ((WorkDatabase) g6Var.AAWjF6fH).ETXmI().AAWjF6fH(new f77t8IELi("last_force_stop_ms", Long.valueOf(currentTimeMillis)));
                                        return;
                                    }
                                }
                            }
                        }
                    } else if (broadcast == null) {
                        whjgU(context);
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                        w6epfajox.l844Z();
                        nUGcc17J.ezDzCv6.getClass();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        g6Var.getClass();
                        ((WorkDatabase) g6Var.AAWjF6fH).ETXmI().AAWjF6fH(new f77t8IELi("last_force_stop_ms", Long.valueOf(currentTimeMillis2)));
                        return;
                    }
                    if (z3) {
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                        WorkMgr_bwZjasqjM.whjgU(nUGcc17J, workDatabase, w6epfajox.l844Z);
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl2.QVd7WzeM();
                    yezjerm.ezDzCv6(f6rOkeW);
                    throw th2;
                }
            } finally {
                workDatabase.QVd7WzeM();
            }
        } finally {
            yzolvGg2.close();
            ezDzCv6.ul9uLJUM();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean f6rOkeW;
        WorkMgr_w6epFAJOX w6epfajox = this.AAWjF6fH;
        try {
            NUGcc17J nUGcc17J = w6epfajox.whjgU;
            nUGcc17J.getClass();
            boolean isEmpty = TextUtils.isEmpty(null);
            Context context = this.ADIKda;
            if (isEmpty) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                f6rOkeW = true;
            } else {
                f6rOkeW = OwsIfYJ4.f6rOkeW(context, nUGcc17J);
                DepthMeshTextureRenderer.wDcZsq().getClass();
            }
            if (!f6rOkeW) {
                return;
            }
            while (true) {
                try {
                    EffectDef_b7ZaW2Sr.AAWjF6fH(context);
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    try {
                        f6rOkeW();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.ETXmI + 1;
                        this.ETXmI = i;
                        if (i >= 3) {
                            String str = EffectDef_GrA1D9F.AAWjF6fH(context) ? "The file system on the device Net_is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            DepthMeshTextureRenderer.wDcZsq().getClass();
                            IllegalStateException illegalStateException = new IllegalStateException(str, e);
                            w6epfajox.whjgU.getClass();
                            throw illegalStateException;
                        }
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                        try {
                            Thread.sleep(this.ETXmI * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    w6epfajox.whjgU.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            w6epfajox.ul9uLJUM();
        }
    }
}
