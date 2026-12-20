package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WorkMgr_zkJmhO implements ICRoRX9Qm {
    public static final /* synthetic */ int LyrUgTu = 0;
    public final Context ADIKda;
    public final PoseTrack_SidGeT8 ETXmI;
    public final WorkMgr_UtE8I3HR0 yzolvGg;
    public final HashMap AAWjF6fH = new HashMap();
    public final Object QVd7WzeM = new Object();

    static {
        DepthMeshTextureRenderer.A05T2PMh("CommandHandler");
    }

    public WorkMgr_zkJmhO(Context context, PoseTrack_SidGeT8 sidGeT8, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        this.ADIKda = context;
        this.ETXmI = sidGeT8;
        this.yzolvGg = utE8I3HR0;
    }

    public static eXpGV3HnN ezDzCv6(Intent intent) {
        return new eXpGV3HnN(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void ul9uLJUM(Intent intent, eXpGV3HnN expgv3hnn) {
        intent.putExtra("KEY_WORKSPEC_ID", expgv3hnn.f6rOkeW);
        intent.putExtra("KEY_WORKSPEC_GENERATION", expgv3hnn.whjgU);
    }

    public final void f6rOkeW(Intent intent, int i, WorkMgr_OgKx9F5m ogKx9F5m) {
        List<tWQNJN> list;
        String action = intent.getAction();
        int i2 = 4;
        int i3 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            Objects.toString(intent);
            wDcZsq.getClass();
            Context context = this.ADIKda;
            IIwK4 iIwK4 = new IIwK4(context, this.ETXmI, i, ogKx9F5m);
            ArrayList AAWjF6fH = ogKx9F5m.yzolvGg.ezDzCv6.rGxYDgGQl().AAWjF6fH();
            int i4 = WorkMgr_jKHip.f6rOkeW;
            int size = AAWjF6fH.size();
            boolean Ads_z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean Ads_z4 = false;
            int i5 = 0;
            while (i5 < size) {
                Object obj = AAWjF6fH.get(i5);
                i5++;
                Eq0h9UWZu eq0h9UWZu = ((WorkMgr_JfxwV) obj).AAWjF6fH;
                Ads_z |= eq0h9UWZu.ul9uLJUM;
                z2 |= eq0h9UWZu.whjgU;
                z3 |= eq0h9UWZu.l844Z;
                Ads_z4 |= eq0h9UWZu.f6rOkeW != 1;
                if (Ads_z && z2 && z3 && Ads_z4) {
                    break;
                }
            }
            int i6 = ConstraintProxyUpdateReceiver.f6rOkeW;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", Ads_z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", Ads_z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(AAWjF6fH.size());
            iIwK4.f6rOkeW.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int size2 = AAWjF6fH.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = AAWjF6fH.get(i7);
                i7++;
                WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) obj2;
                if (currentTimeMillis >= jfxwV.f6rOkeW() && (!jfxwV.whjgU() || iIwK4.ezDzCv6.f6rOkeW(jfxwV))) {
                    arrayList.add(jfxwV);
                }
            }
            int size3 = arrayList.size();
            while (i3 < size3) {
                Object obj3 = arrayList.get(i3);
                i3++;
                WorkMgr_JfxwV jfxwV2 = (WorkMgr_JfxwV) obj3;
                String str = jfxwV2.f6rOkeW;
                eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(jfxwV2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                ul9uLJUM(intent3, VqSO4Lt);
                DepthMeshTextureRenderer.wDcZsq().getClass();
                ((OfzvRP) ogKx9F5m.AAWjF6fH).ul9uLJUM.execute(new UI_ddjPYwV(ogKx9F5m, intent3, iIwK4.whjgU, i2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
            Objects.toString(intent);
            wDcZsq2.getClass();
            ogKx9F5m.yzolvGg.l844Z();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.ADIKda;
            eXpGV3HnN ezDzCv6 = ezDzCv6(intent);
            DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
            ezDzCv6.toString();
            wDcZsq3.getClass();
            WorkDatabase workDatabase = ogKx9F5m.yzolvGg.ezDzCv6;
            workDatabase.ezDzCv6();
            try {
                WorkMgr_JfxwV LyrUgTu2 = workDatabase.rGxYDgGQl().LyrUgTu(ezDzCv6.f6rOkeW);
                if (LyrUgTu2 == null) {
                    DepthMeshTextureRenderer wDcZsq4 = DepthMeshTextureRenderer.wDcZsq();
                    ezDzCv6.toString();
                    wDcZsq4.getClass();
                    return;
                }
                if (cJndfciT.whjgU(LyrUgTu2.whjgU)) {
                    DepthMeshTextureRenderer wDcZsq5 = DepthMeshTextureRenderer.wDcZsq();
                    ezDzCv6.toString();
                    wDcZsq5.getClass();
                    return;
                }
                long f6rOkeW = LyrUgTu2.f6rOkeW();
                if (LyrUgTu2.whjgU()) {
                    DepthMeshTextureRenderer wDcZsq6 = DepthMeshTextureRenderer.wDcZsq();
                    ezDzCv6.toString();
                    wDcZsq6.getClass();
                    WorkMgr_AnHWUD.whjgU(context2, workDatabase, ezDzCv6, f6rOkeW);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((OfzvRP) ogKx9F5m.AAWjF6fH).ul9uLJUM.execute(new UI_ddjPYwV(ogKx9F5m, intent4, i, i2));
                } else {
                    DepthMeshTextureRenderer wDcZsq7 = DepthMeshTextureRenderer.wDcZsq();
                    ezDzCv6.toString();
                    wDcZsq7.getClass();
                    WorkMgr_AnHWUD.whjgU(context2, workDatabase, ezDzCv6, f6rOkeW);
                }
                workDatabase.wZgCypW();
                return;
            } finally {
                workDatabase.QVd7WzeM();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.QVd7WzeM) {
                try {
                    eXpGV3HnN ezDzCv62 = ezDzCv6(intent);
                    DepthMeshTextureRenderer wDcZsq8 = DepthMeshTextureRenderer.wDcZsq();
                    ezDzCv62.toString();
                    wDcZsq8.getClass();
                    if (this.AAWjF6fH.containsKey(ezDzCv62)) {
                        DepthMeshTextureRenderer wDcZsq9 = DepthMeshTextureRenderer.wDcZsq();
                        ezDzCv62.toString();
                        wDcZsq9.getClass();
                    } else {
                        WorkMgr_dcaFPmVK dcafpmvk = new WorkMgr_dcaFPmVK(this.ADIKda, i, ogKx9F5m, this.yzolvGg.LyrUgTu(ezDzCv62));
                        this.AAWjF6fH.put(ezDzCv62, dcafpmvk);
                        dcafpmvk.ezDzCv6();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                DepthMeshTextureRenderer wDcZsq10 = DepthMeshTextureRenderer.wDcZsq();
                intent.toString();
                wDcZsq10.getClass();
                return;
            } else {
                eXpGV3HnN ezDzCv63 = ezDzCv6(intent);
                boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                DepthMeshTextureRenderer wDcZsq11 = DepthMeshTextureRenderer.wDcZsq();
                intent.toString();
                wDcZsq11.getClass();
                whjgU(ezDzCv63, z5);
                return;
            }
        }
        WorkMgr_UtE8I3HR0 utE8I3HR0 = this.yzolvGg;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int Ads_i8 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            tWQNJN ETXmI = utE8I3HR0.ETXmI(new eXpGV3HnN(string, Ads_i8));
            list = arrayList2;
            if (ETXmI != null) {
                arrayList2.add(ETXmI);
                list = arrayList2;
            }
        } else {
            list = utE8I3HR0.yzolvGg(string);
        }
        for (tWQNJN twqnjn : list) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            Analytics_xm xmVar = ogKx9F5m.qLct9R1Ik;
            xmVar.getClass();
            twqnjn.getClass();
            xmVar.QVd7WzeM(twqnjn, -512);
            eXpGV3HnN expgv3hnn = twqnjn.f6rOkeW;
            Context context3 = this.ADIKda;
            WorkDatabase workDatabase2 = ogKx9F5m.yzolvGg.ezDzCv6;
            int UI_i9 = WorkMgr_AnHWUD.f6rOkeW;
            UI_ktUO5n5xH K9OlLG = workDatabase2.K9OlLG();
            zMrbncyEP ezDzCv64 = K9OlLG.ezDzCv6(expgv3hnn);
            if (ezDzCv64 != null) {
                WorkMgr_AnHWUD.f6rOkeW(context3, expgv3hnn, ezDzCv64.ezDzCv6);
                DepthMeshTextureRenderer wDcZsq12 = DepthMeshTextureRenderer.wDcZsq();
                expgv3hnn.toString();
                wDcZsq12.getClass();
                String str2 = expgv3hnn.f6rOkeW;
                int i10 = expgv3hnn.whjgU;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) K9OlLG.AAWjF6fH;
                workDatabase_Impl.whjgU();
                WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) K9OlLG.ETXmI;
                iIivHb f6rOkeW2 = yezjerm.f6rOkeW();
                if (str2 == null) {
                    f6rOkeW2.rj2oTU(1);
                } else {
                    f6rOkeW2.l844Z(1, str2);
                }
                f6rOkeW2.pCMOplmOO(2, i10);
                workDatabase_Impl.ezDzCv6();
                try {
                    f6rOkeW2.f6rOkeW();
                    workDatabase_Impl.wZgCypW();
                } finally {
                    workDatabase_Impl.QVd7WzeM();
                    yezjerm.ezDzCv6(f6rOkeW2);
                }
            }
            ogKx9F5m.whjgU(expgv3hnn, false);
        }
    }

    @Override // defpackage.ICRoRX9Qm
    public final void whjgU(eXpGV3HnN expgv3hnn, boolean Ads_z) {
        synchronized (this.QVd7WzeM) {
            try {
                WorkMgr_dcaFPmVK dcafpmvk = (WorkMgr_dcaFPmVK) this.AAWjF6fH.remove(expgv3hnn);
                this.yzolvGg.ETXmI(expgv3hnn);
                if (dcafpmvk != null) {
                    dcafpmvk.ul9uLJUM(Ads_z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
