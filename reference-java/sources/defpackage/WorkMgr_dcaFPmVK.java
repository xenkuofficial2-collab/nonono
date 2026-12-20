package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WorkMgr_dcaFPmVK implements Pfw1zVquz {
    public final int AAWjF6fH;
    public final Context ADIKda;
    public final WorkMgr_OgKx9F5m ETXmI;
    public final ZZggHg K9OlLG;
    public final Object LyrUgTu;
    public final ypHWXh O6GpiiET;
    public final eXpGV3HnN QVd7WzeM;
    public final LyJpA2v7m VqSO4Lt;
    public PowerManager.WakeLock qLct9R1Ik;
    public final tWQNJN rGxYDgGQl;
    public boolean rj2oTU;
    public volatile ZArS6CTfJ v1apS;
    public int wZgCypW;
    public final R37qge yzolvGg;

    static {
        DepthMeshTextureRenderer.A05T2PMh("DelayMetCommandHandler");
    }

    public WorkMgr_dcaFPmVK(Context context, int i, WorkMgr_OgKx9F5m ogKx9F5m, tWQNJN twqnjn) {
        this.ADIKda = context;
        this.AAWjF6fH = i;
        this.ETXmI = ogKx9F5m;
        this.QVd7WzeM = twqnjn.f6rOkeW;
        this.rGxYDgGQl = twqnjn;
        vjrotf vjrotfVar = ogKx9F5m.yzolvGg.AAWjF6fH;
        OfzvRP ofzvRP = (OfzvRP) ogKx9F5m.AAWjF6fH;
        this.K9OlLG = ofzvRP.f6rOkeW;
        this.VqSO4Lt = ofzvRP.ul9uLJUM;
        this.O6GpiiET = ofzvRP.whjgU;
        this.yzolvGg = new R37qge(vjrotfVar);
        this.rj2oTU = false;
        this.wZgCypW = 0;
        this.LyrUgTu = new Object();
    }

    public final void ezDzCv6() {
        String str = this.QVd7WzeM.f6rOkeW;
        this.qLct9R1Ik = DjrdD.f6rOkeW(this.ADIKda, str + " (" + this.AAWjF6fH + ")");
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        Objects.toString(this.qLct9R1Ik);
        wDcZsq.getClass();
        this.qLct9R1Ik.acquire();
        WorkMgr_JfxwV LyrUgTu = this.ETXmI.yzolvGg.ezDzCv6.rGxYDgGQl().LyrUgTu(str);
        if (LyrUgTu == null) {
            this.K9OlLG.execute(new WorkMgr_lSsztxI(this, 0));
            return;
        }
        boolean whjgU = LyrUgTu.whjgU();
        this.rj2oTU = whjgU;
        if (whjgU) {
            this.v1apS = AKjqNSzP.f6rOkeW(this.yzolvGg, LyrUgTu, this.O6GpiiET, this);
        } else {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            this.K9OlLG.execute(new WorkMgr_lSsztxI(this, 1));
        }
    }

    @Override // defpackage.Pfw1zVquz
    public final void f6rOkeW(WorkMgr_JfxwV jfxwV, BRJ3OYtB bRJ3OYtB) {
        boolean Ads_z = bRJ3OYtB instanceof qGw80CP;
        ZZggHg zZggHg = this.K9OlLG;
        if (Ads_z) {
            zZggHg.execute(new WorkMgr_lSsztxI(this, 1));
        } else {
            zZggHg.execute(new WorkMgr_lSsztxI(this, 0));
        }
    }

    public final void ul9uLJUM(boolean Ads_z) {
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        eXpGV3HnN expgv3hnn = this.QVd7WzeM;
        Objects.toString(expgv3hnn);
        wDcZsq.getClass();
        whjgU();
        int i = this.AAWjF6fH;
        WorkMgr_OgKx9F5m ogKx9F5m = this.ETXmI;
        LyJpA2v7m lyJpA2v7m = this.VqSO4Lt;
        Context context = this.ADIKda;
        if (Ads_z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            WorkMgr_zkJmhO.ul9uLJUM(intent, expgv3hnn);
            lyJpA2v7m.execute(new UI_ddjPYwV(ogKx9F5m, intent, i, 4));
        }
        if (this.rj2oTU) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            lyJpA2v7m.execute(new UI_ddjPYwV(ogKx9F5m, intent2, i, 4));
        }
    }

    public final void whjgU() {
        synchronized (this.LyrUgTu) {
            try {
                if (this.v1apS != null) {
                    this.v1apS.f6rOkeW(null);
                }
                this.ETXmI.QVd7WzeM.f6rOkeW(this.QVd7WzeM);
                PowerManager.WakeLock wakeLock = this.qLct9R1Ik;
                if (wakeLock != null && wakeLock.isHeld()) {
                    DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                    Objects.toString(this.qLct9R1Ik);
                    Objects.toString(this.QVd7WzeM);
                    wDcZsq.getClass();
                    this.qLct9R1Ik.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
