package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class x4 extends Thread {
    public final long AAWjF6fH;
    public final WeakReference ADIKda;
    public final CountDownLatch QVd7WzeM = new CountDownLatch(1);
    public boolean ETXmI = false;

    public x4(Ads_Pa5mfgl5 pa5mfgl5, long j) {
        this.ADIKda = new WeakReference(pa5mfgl5);
        this.AAWjF6fH = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Ads_Pa5mfgl5 pa5mfgl5;
        WeakReference weakReference = this.ADIKda;
        try {
            if (this.QVd7WzeM.await(this.AAWjF6fH, TimeUnit.MILLISECONDS) || (pa5mfgl5 = (Ads_Pa5mfgl5) weakReference.get()) == null) {
                return;
            }
            pa5mfgl5.ezDzCv6();
            this.ETXmI = true;
        } catch (InterruptedException unused) {
            Ads_Pa5mfgl5 pa5mfgl52 = (Ads_Pa5mfgl5) weakReference.get();
            if (pa5mfgl52 != null) {
                pa5mfgl52.ezDzCv6();
                this.ETXmI = true;
            }
        }
    }
}
