package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class jQytd8o implements Runnable {
    public final /* synthetic */ nq7dCf AAWjF6fH;
    public final /* synthetic */ MLInfer_uJAF4F ADIKda;
    public final /* synthetic */ Runnable ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ jQytd8o(MLInfer_uJAF4F ujaf4f, nq7dCf nq7dcf, int i, Runnable runnable) {
        this.ADIKda = ujaf4f;
        this.AAWjF6fH = nq7dcf;
        this.QVd7WzeM = i;
        this.ETXmI = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final nq7dCf nq7dcf = this.AAWjF6fH;
        final int i = this.QVd7WzeM;
        Runnable runnable = this.ETXmI;
        final MLInfer_uJAF4F ujaf4f = this.ADIKda;
        pcD6QGD1 pcd6qgd1 = (pcD6QGD1) ujaf4f.wZgCypW;
        try {
            try {
                pcD6QGD1 pcd6qgd12 = (pcD6QGD1) ujaf4f.ETXmI;
                Objects.requireNonNull(pcd6qgd12);
                pcd6qgd1.HFMOOd6dn(new cLD1B(pcd6qgd12, 0));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) ujaf4f.AAWjF6fH).getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    pcd6qgd1.HFMOOd6dn(new JMynTU3J() { // from class: GCQXn
                        @Override // defpackage.JMynTU3J
                        public final Object l844Z() {
                            ((UI_un0) MLInfer_uJAF4F.this.yzolvGg).wG8XtF(nq7dcf, i + 1, false);
                            return null;
                        }
                    });
                } else {
                    ujaf4f.ADIKda(nq7dcf, i);
                }
                runnable.run();
            } catch (QVdyMR unused) {
                ((UI_un0) ujaf4f.yzolvGg).wG8XtF(nq7dcf, i + 1, false);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
