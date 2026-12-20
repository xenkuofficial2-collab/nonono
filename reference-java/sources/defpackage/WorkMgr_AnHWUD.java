package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* loaded from: classes.dex */
public abstract class WorkMgr_AnHWUD {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        DepthMeshTextureRenderer.A05T2PMh("Alarms");
    }

    public static void f6rOkeW(Context context, eXpGV3HnN expgv3hnn, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i2 = WorkMgr_zkJmhO.LyrUgTu;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        WorkMgr_zkJmhO.ul9uLJUM(intent, expgv3hnn);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        expgv3hnn.toString();
        wDcZsq.getClass();
        alarmManager.cancel(service);
    }

    public static void whjgU(Context context, WorkDatabase workDatabase, eXpGV3HnN expgv3hnn, long j) {
        UI_ktUO5n5xH K9OlLG = workDatabase.K9OlLG();
        zMrbncyEP ezDzCv6 = K9OlLG.ezDzCv6(expgv3hnn);
        if (ezDzCv6 != null) {
            int i = ezDzCv6.ezDzCv6;
            f6rOkeW(context, expgv3hnn, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            int i2 = WorkMgr_zkJmhO.LyrUgTu;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            WorkMgr_zkJmhO.ul9uLJUM(intent, expgv3hnn);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                CCKR8t.f6rOkeW(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object LyrUgTu = workDatabase.LyrUgTu(new WorkMgr_qeJE77ACV(3, new GLRender_qv0(workDatabase)));
        LyrUgTu.getClass();
        int intValue = ((Number) LyrUgTu).intValue();
        K9OlLG.l844Z(new zMrbncyEP(expgv3hnn.f6rOkeW, expgv3hnn.whjgU, intValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        int i3 = WorkMgr_zkJmhO.LyrUgTu;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        WorkMgr_zkJmhO.ul9uLJUM(intent2, expgv3hnn);
        PendingIntent service2 = PendingIntent.getService(context, intValue, intent2, 201326592);
        if (alarmManager2 != null) {
            CCKR8t.f6rOkeW(alarmManager2, 0, j, service2);
        }
    }
}
