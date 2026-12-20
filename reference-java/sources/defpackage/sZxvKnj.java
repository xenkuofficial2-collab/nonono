package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class sZxvKnj implements Runnable {
    public final eXpGV3HnN AAWjF6fH;
    public final im72muif ADIKda;

    public sZxvKnj(im72muif im72muifVar, eXpGV3HnN expgv3hnn) {
        this.ADIKda = im72muifVar;
        this.AAWjF6fH = expgv3hnn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.ADIKda.ul9uLJUM) {
            try {
                if (((sZxvKnj) this.ADIKda.whjgU.remove(this.AAWjF6fH)) != null) {
                    WorkMgr_dcaFPmVK dcafpmvk = (WorkMgr_dcaFPmVK) this.ADIKda.ezDzCv6.remove(this.AAWjF6fH);
                    if (dcafpmvk != null) {
                        eXpGV3HnN expgv3hnn = this.AAWjF6fH;
                        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                        Objects.toString(expgv3hnn);
                        wDcZsq.getClass();
                        dcafpmvk.K9OlLG.execute(new WorkMgr_lSsztxI(dcafpmvk, 0));
                    }
                } else {
                    DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                    this.AAWjF6fH.toString();
                    wDcZsq2.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
