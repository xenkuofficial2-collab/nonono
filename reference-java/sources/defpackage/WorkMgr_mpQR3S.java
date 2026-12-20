package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class WorkMgr_mpQR3S implements Pfw1zVquz, ICRoRX9Qm {
    public static final /* synthetic */ int qLct9R1Ik = 0;
    public final cFE5auiGH AAWjF6fH;
    public final WorkMgr_w6epFAJOX ADIKda;
    public eXpGV3HnN ETXmI;
    public final R37qge K9OlLG;
    public final HashMap LyrUgTu;
    public final Object QVd7WzeM = new Object();
    public SystemForegroundService VqSO4Lt;
    public final HashMap wZgCypW;
    public final LinkedHashMap yzolvGg;

    static {
        DepthMeshTextureRenderer.A05T2PMh("SystemFgDispatcher");
    }

    public WorkMgr_mpQR3S(Context context) {
        WorkMgr_w6epFAJOX whjgU = WorkMgr_w6epFAJOX.whjgU(context);
        this.ADIKda = whjgU;
        this.AAWjF6fH = whjgU.ul9uLJUM;
        this.ETXmI = null;
        this.yzolvGg = new LinkedHashMap();
        this.wZgCypW = new HashMap();
        this.LyrUgTu = new HashMap();
        this.K9OlLG = new R37qge(whjgU.AAWjF6fH);
        whjgU.UgSSdblux.f6rOkeW(this);
    }

    public static Intent ezDzCv6(Context context, eXpGV3HnN expgv3hnn, bNDn8 bndn8) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", bndn8.f6rOkeW);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", bndn8.whjgU);
        intent.putExtra("KEY_NOTIFICATION", bndn8.ezDzCv6);
        intent.putExtra("KEY_WORKSPEC_ID", expgv3hnn.f6rOkeW);
        intent.putExtra("KEY_GENERATION", expgv3hnn.whjgU);
        return intent;
    }

    public static Intent ul9uLJUM(Context context, eXpGV3HnN expgv3hnn, bNDn8 bndn8) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", expgv3hnn.f6rOkeW);
        intent.putExtra("KEY_GENERATION", expgv3hnn.whjgU);
        intent.putExtra("KEY_NOTIFICATION_ID", bndn8.f6rOkeW);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", bndn8.whjgU);
        intent.putExtra("KEY_NOTIFICATION", bndn8.ezDzCv6);
        return intent;
    }

    public final void UgSSdblux() {
        this.VqSO4Lt = null;
        synchronized (this.QVd7WzeM) {
            try {
                Iterator it = this.wZgCypW.values().iterator();
                while (it.hasNext()) {
                    ((lbPc7RGt0) it.next()).f6rOkeW(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ADIKda.UgSSdblux.l844Z(this);
    }

    @Override // defpackage.Pfw1zVquz
    public final void f6rOkeW(WorkMgr_JfxwV jfxwV, BRJ3OYtB bRJ3OYtB) {
        if (bRJ3OYtB instanceof f4633) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(jfxwV);
            WorkMgr_w6epFAJOX w6epfajox = this.ADIKda;
            cFE5auiGH cfe5auigh = w6epfajox.ul9uLJUM;
            WorkMgr_QuMH90fp quMH90fp = w6epfajox.UgSSdblux;
            tWQNJN twqnjn = new tWQNJN(VqSO4Lt);
            quMH90fp.getClass();
            cfe5auigh.f6rOkeW(new UI_ns5W4r(quMH90fp, twqnjn, true, -512));
        }
    }

    public final void l844Z(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        eXpGV3HnN expgv3hnn = new eXpGV3HnN(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        DepthMeshTextureRenderer.wDcZsq().getClass();
        if (notification == null || this.VqSO4Lt == null) {
            return;
        }
        bNDn8 bndn8 = new bNDn8(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.yzolvGg;
        linkedHashMap.put(expgv3hnn, bndn8);
        if (this.ETXmI == null) {
            this.ETXmI = expgv3hnn;
            SystemForegroundService systemForegroundService = this.VqSO4Lt;
            systemForegroundService.AAWjF6fH.post(new WorkMgr_FedBq(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = this.VqSO4Lt;
        systemForegroundService2.AAWjF6fH.post(new UI_ddjPYwV(systemForegroundService2, intExtra, notification, 5));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((bNDn8) ((Map.Entry) it.next()).getValue()).whjgU;
        }
        bNDn8 bndn82 = (bNDn8) linkedHashMap.get(this.ETXmI);
        if (bndn82 != null) {
            SystemForegroundService systemForegroundService3 = this.VqSO4Lt;
            systemForegroundService3.AAWjF6fH.post(new WorkMgr_FedBq(systemForegroundService3, bndn82.f6rOkeW, bndn82.ezDzCv6, i));
        }
    }

    @Override // defpackage.ICRoRX9Qm
    public final void whjgU(eXpGV3HnN expgv3hnn, boolean Ads_z) {
        Map.Entry entry;
        synchronized (this.QVd7WzeM) {
            try {
                lbPc7RGt0 lbpc7rgt0 = ((WorkMgr_JfxwV) this.LyrUgTu.remove(expgv3hnn)) != null ? (lbPc7RGt0) this.wZgCypW.remove(expgv3hnn) : null;
                if (lbpc7rgt0 != null) {
                    lbpc7rgt0.f6rOkeW(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bNDn8 bndn8 = (bNDn8) this.yzolvGg.remove(expgv3hnn);
        int i = 1;
        if (expgv3hnn.equals(this.ETXmI)) {
            if (this.yzolvGg.size() > 0) {
                Iterator it = this.yzolvGg.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.ETXmI = (eXpGV3HnN) entry.getKey();
                if (this.VqSO4Lt != null) {
                    bNDn8 bndn82 = (bNDn8) entry.getValue();
                    SystemForegroundService systemForegroundService = this.VqSO4Lt;
                    systemForegroundService.AAWjF6fH.post(new WorkMgr_FedBq(systemForegroundService, bndn82.f6rOkeW, bndn82.ezDzCv6, bndn82.whjgU));
                    SystemForegroundService systemForegroundService2 = this.VqSO4Lt;
                    systemForegroundService2.AAWjF6fH.post(new WorkMgr_MmKZ60O(systemForegroundService2, bndn82.f6rOkeW, i));
                }
            } else {
                this.ETXmI = null;
            }
        }
        SystemForegroundService systemForegroundService3 = this.VqSO4Lt;
        if (bndn8 == null || systemForegroundService3 == null) {
            return;
        }
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        expgv3hnn.toString();
        wDcZsq.getClass();
        systemForegroundService3.AAWjF6fH.post(new WorkMgr_MmKZ60O(systemForegroundService3, bndn8.f6rOkeW, i));
    }
}
