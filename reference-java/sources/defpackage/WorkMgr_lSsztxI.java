package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class WorkMgr_lSsztxI implements Runnable {
    public final /* synthetic */ WorkMgr_dcaFPmVK AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ WorkMgr_lSsztxI(WorkMgr_dcaFPmVK dcafpmvk, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dcafpmvk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        boolean Ads_z = true;
        WorkMgr_dcaFPmVK dcafpmvk = this.AAWjF6fH;
        switch (i) {
            case 0:
                int i2 = dcafpmvk.AAWjF6fH;
                LyJpA2v7m lyJpA2v7m = dcafpmvk.VqSO4Lt;
                Context context = dcafpmvk.ADIKda;
                WorkMgr_OgKx9F5m ogKx9F5m = dcafpmvk.ETXmI;
                eXpGV3HnN expgv3hnn = dcafpmvk.QVd7WzeM;
                if (dcafpmvk.wZgCypW >= 2) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    return;
                }
                dcafpmvk.wZgCypW = 2;
                DepthMeshTextureRenderer.wDcZsq().getClass();
                Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                WorkMgr_zkJmhO.ul9uLJUM(intent, expgv3hnn);
                lyJpA2v7m.execute(new UI_ddjPYwV(ogKx9F5m, intent, i2, 4));
                WorkMgr_QuMH90fp quMH90fp = ogKx9F5m.ETXmI;
                String str = expgv3hnn.f6rOkeW;
                synchronized (quMH90fp.QVd7WzeM) {
                    if (quMH90fp.ezDzCv6(str) == null) {
                        Ads_z = false;
                    }
                }
                if (!Ads_z) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    return;
                }
                DepthMeshTextureRenderer.wDcZsq().getClass();
                Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent2.setAction("ACTION_SCHEDULE_WORK");
                WorkMgr_zkJmhO.ul9uLJUM(intent2, expgv3hnn);
                lyJpA2v7m.execute(new UI_ddjPYwV(ogKx9F5m, intent2, i2, 4));
                return;
            default:
                if (dcafpmvk.wZgCypW != 0) {
                    DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                    Objects.toString(dcafpmvk.QVd7WzeM);
                    wDcZsq.getClass();
                    return;
                }
                dcafpmvk.wZgCypW = 1;
                DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                Objects.toString(dcafpmvk.QVd7WzeM);
                wDcZsq2.getClass();
                if (!dcafpmvk.ETXmI.ETXmI.pCMOplmOO(dcafpmvk.rGxYDgGQl, null)) {
                    dcafpmvk.whjgU();
                    return;
                }
                im72muif im72muifVar = dcafpmvk.ETXmI.QVd7WzeM;
                eXpGV3HnN expgv3hnn2 = dcafpmvk.QVd7WzeM;
                synchronized (im72muifVar.ul9uLJUM) {
                    DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                    Objects.toString(expgv3hnn2);
                    wDcZsq3.getClass();
                    im72muifVar.f6rOkeW(expgv3hnn2);
                    sZxvKnj szxvknj = new sZxvKnj(im72muifVar, expgv3hnn2);
                    im72muifVar.whjgU.put(expgv3hnn2, szxvknj);
                    im72muifVar.ezDzCv6.put(expgv3hnn2, dcafpmvk);
                    ((Handler) im72muifVar.f6rOkeW.ADIKda).postDelayed(szxvknj, 600000L);
                }
                return;
        }
    }
}
