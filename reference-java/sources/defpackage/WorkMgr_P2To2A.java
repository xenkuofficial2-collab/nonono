package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* loaded from: classes.dex */
public final class WorkMgr_P2To2A implements Runnable {
    public final WorkMgr_OgKx9F5m AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ WorkMgr_P2To2A(WorkMgr_OgKx9F5m ogKx9F5m, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ogKx9F5m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LyJpA2v7m lyJpA2v7m;
        WorkMgr_P2To2A p2To2A;
        boolean isEmpty;
        boolean isEmpty2;
        switch (this.ADIKda) {
            case 0:
                synchronized (this.AAWjF6fH.wZgCypW) {
                    WorkMgr_OgKx9F5m ogKx9F5m = this.AAWjF6fH;
                    ogKx9F5m.K9OlLG = (Intent) ogKx9F5m.wZgCypW.get(0);
                }
                Intent intent = this.AAWjF6fH.K9OlLG;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.AAWjF6fH.K9OlLG.getIntExtra("KEY_START_ID", 0);
                    DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                    int i = WorkMgr_OgKx9F5m.rj2oTU;
                    Objects.toString(this.AAWjF6fH.K9OlLG);
                    wDcZsq.getClass();
                    PowerManager.WakeLock f6rOkeW = DjrdD.f6rOkeW(this.AAWjF6fH.ADIKda, action + " (" + intExtra + ")");
                    int i2 = 1;
                    try {
                        try {
                            DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                            f6rOkeW.toString();
                            wDcZsq2.getClass();
                            f6rOkeW.acquire();
                            WorkMgr_OgKx9F5m ogKx9F5m2 = this.AAWjF6fH;
                            ogKx9F5m2.LyrUgTu.f6rOkeW(ogKx9F5m2.K9OlLG, intExtra, ogKx9F5m2);
                            DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                            f6rOkeW.toString();
                            wDcZsq3.getClass();
                            f6rOkeW.release();
                            WorkMgr_OgKx9F5m ogKx9F5m3 = this.AAWjF6fH;
                            lyJpA2v7m = ((OfzvRP) ogKx9F5m3.AAWjF6fH).ul9uLJUM;
                            p2To2A = new WorkMgr_P2To2A(ogKx9F5m3, i2);
                        } catch (Throwable unused) {
                            DepthMeshTextureRenderer wDcZsq4 = DepthMeshTextureRenderer.wDcZsq();
                            int i3 = WorkMgr_OgKx9F5m.rj2oTU;
                            wDcZsq4.getClass();
                            DepthMeshTextureRenderer wDcZsq5 = DepthMeshTextureRenderer.wDcZsq();
                            f6rOkeW.toString();
                            wDcZsq5.getClass();
                            f6rOkeW.release();
                            WorkMgr_OgKx9F5m ogKx9F5m4 = this.AAWjF6fH;
                            lyJpA2v7m = ((OfzvRP) ogKx9F5m4.AAWjF6fH).ul9uLJUM;
                            p2To2A = new WorkMgr_P2To2A(ogKx9F5m4, i2);
                        }
                        lyJpA2v7m.execute(p2To2A);
                        return;
                    } catch (Throwable th) {
                        DepthMeshTextureRenderer wDcZsq6 = DepthMeshTextureRenderer.wDcZsq();
                        int i4 = WorkMgr_OgKx9F5m.rj2oTU;
                        f6rOkeW.toString();
                        wDcZsq6.getClass();
                        f6rOkeW.release();
                        WorkMgr_OgKx9F5m ogKx9F5m5 = this.AAWjF6fH;
                        ((OfzvRP) ogKx9F5m5.AAWjF6fH).ul9uLJUM.execute(new WorkMgr_P2To2A(ogKx9F5m5, i2));
                        throw th;
                    }
                }
                return;
            default:
                WorkMgr_OgKx9F5m ogKx9F5m6 = this.AAWjF6fH;
                DepthMeshTextureRenderer.wDcZsq().getClass();
                WorkMgr_OgKx9F5m.ezDzCv6();
                synchronized (ogKx9F5m6.wZgCypW) {
                    try {
                        if (ogKx9F5m6.K9OlLG != null) {
                            DepthMeshTextureRenderer wDcZsq7 = DepthMeshTextureRenderer.wDcZsq();
                            Objects.toString(ogKx9F5m6.K9OlLG);
                            wDcZsq7.getClass();
                            if (!((Intent) ogKx9F5m6.wZgCypW.remove(0)).equals(ogKx9F5m6.K9OlLG)) {
                                throw new IllegalStateException("Dequeue-d command Net_is not the first.");
                            }
                            ogKx9F5m6.K9OlLG = null;
                        }
                        ZZggHg zZggHg = ((OfzvRP) ogKx9F5m6.AAWjF6fH).f6rOkeW;
                        WorkMgr_zkJmhO zkjmho = ogKx9F5m6.LyrUgTu;
                        synchronized (zkjmho.QVd7WzeM) {
                            isEmpty = zkjmho.AAWjF6fH.isEmpty();
                        }
                        if (isEmpty && ogKx9F5m6.wZgCypW.isEmpty()) {
                            synchronized (zZggHg.ETXmI) {
                                isEmpty2 = zZggHg.ADIKda.isEmpty();
                            }
                            if (isEmpty2) {
                                DepthMeshTextureRenderer.wDcZsq().getClass();
                                SystemAlarmService systemAlarmService = ogKx9F5m6.VqSO4Lt;
                                if (systemAlarmService != null) {
                                    systemAlarmService.f6rOkeW();
                                }
                            }
                        }
                        if (!ogKx9F5m6.wZgCypW.isEmpty()) {
                            ogKx9F5m6.ul9uLJUM();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
