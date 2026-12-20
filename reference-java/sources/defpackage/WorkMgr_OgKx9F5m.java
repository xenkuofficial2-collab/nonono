package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WorkMgr_OgKx9F5m implements ICRoRX9Qm {
    public static final /* synthetic */ int rj2oTU = 0;
    public final cFE5auiGH AAWjF6fH;
    public final Context ADIKda;
    public final WorkMgr_QuMH90fp ETXmI;
    public Intent K9OlLG;
    public final WorkMgr_zkJmhO LyrUgTu;
    public final im72muif QVd7WzeM;
    public SystemAlarmService VqSO4Lt;
    public final Analytics_xm qLct9R1Ik;
    public final ArrayList wZgCypW;
    public final WorkMgr_w6epFAJOX yzolvGg;

    static {
        DepthMeshTextureRenderer.A05T2PMh("SystemAlarmDispatcher");
    }

    public WorkMgr_OgKx9F5m(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.ADIKda = applicationContext;
        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(12);
        WorkMgr_w6epFAJOX whjgU = WorkMgr_w6epFAJOX.whjgU(systemAlarmService);
        NUGcc17J nUGcc17J = whjgU.whjgU;
        this.yzolvGg = whjgU;
        this.LyrUgTu = new WorkMgr_zkJmhO(applicationContext, nUGcc17J.ezDzCv6, utE8I3HR0);
        this.QVd7WzeM = new im72muif(nUGcc17J.UgSSdblux);
        WorkMgr_QuMH90fp quMH90fp = whjgU.UgSSdblux;
        this.ETXmI = quMH90fp;
        cFE5auiGH cfe5auigh = whjgU.ul9uLJUM;
        this.AAWjF6fH = cfe5auigh;
        this.qLct9R1Ik = new Analytics_xm(quMH90fp, cfe5auigh);
        quMH90fp.f6rOkeW(this);
        this.wZgCypW = new ArrayList();
        this.K9OlLG = null;
    }

    public static void ezDzCv6() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux("Needs to be invoked on the main thread.");
    }

    public final void f6rOkeW(Intent intent, int i) {
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        Objects.toString(intent);
        wDcZsq.getClass();
        ezDzCv6();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            ezDzCv6();
            synchronized (this.wZgCypW) {
                try {
                    ArrayList arrayList = this.wZgCypW;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.wZgCypW) {
            try {
                boolean isEmpty = this.wZgCypW.isEmpty();
                this.wZgCypW.add(intent);
                if (isEmpty) {
                    ul9uLJUM();
                }
            } finally {
            }
        }
    }

    public final void ul9uLJUM() {
        ezDzCv6();
        PowerManager.WakeLock f6rOkeW = DjrdD.f6rOkeW(this.ADIKda, "ProcessCommand");
        try {
            f6rOkeW.acquire();
            this.yzolvGg.ul9uLJUM.f6rOkeW(new WorkMgr_P2To2A(this, 0));
        } finally {
            f6rOkeW.release();
        }
    }

    @Override // defpackage.ICRoRX9Qm
    public final void whjgU(eXpGV3HnN expgv3hnn, boolean Ads_z) {
        LyJpA2v7m lyJpA2v7m = ((OfzvRP) this.AAWjF6fH).ul9uLJUM;
        int i = WorkMgr_zkJmhO.LyrUgTu;
        Intent intent = new Intent(this.ADIKda, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", Ads_z);
        WorkMgr_zkJmhO.ul9uLJUM(intent, expgv3hnn);
        lyJpA2v7m.execute(new UI_ddjPYwV(this, intent, 0, 4));
    }
}
