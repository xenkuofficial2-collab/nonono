package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public abstract class i71 extends u71 implements Runnable {
    public static final /* synthetic */ int qLct9R1Ik = 0;
    public h2YQEP K9OlLG;
    public Object VqSO4Lt;

    public i71(h2YQEP h2yqep, Object obj) {
        h2yqep.getClass();
        this.K9OlLG = h2yqep;
        this.VqSO4Lt = obj;
    }

    @Override // defpackage.z61
    public final void HFMOOd6dn() {
        wZgCypW(this.K9OlLG);
        this.K9OlLG = null;
        this.VqSO4Lt = null;
    }

    public abstract Object O6GpiiET(Object obj, Object obj2);

    @Override // defpackage.z61
    public final String pCMOplmOO() {
        String str;
        h2YQEP h2yqep = this.K9OlLG;
        Object obj = this.VqSO4Lt;
        String pCMOplmOO = super.pCMOplmOO();
        if (h2yqep != null) {
            String obj2 = h2yqep.toString();
            str = lwH0w.LyrUgTu("inputFuture=[", obj2, "], ", new StringBuilder(obj2.length() + 16));
        } else {
            str = "";
        }
        if (obj == null) {
            if (pCMOplmOO != null) {
                return str.concat(pCMOplmOO);
            }
            return null;
        }
        int length = str.length();
        String obj3 = obj.toString();
        return x81uH1X.wZgCypW(new StringBuilder(obj3.length() + length + 10 + 1), str, "function=[", obj3, "]");
    }

    public abstract void rGxYDgGQl(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        h2YQEP h2yqep = this.K9OlLG;
        Object obj = this.VqSO4Lt;
        if (((this.ADIKda instanceof t61) | (h2yqep == null)) || (obj == null)) {
            return;
        }
        this.K9OlLG = null;
        if (h2yqep.isCancelled()) {
            LyrUgTu(h2yqep);
            return;
        }
        try {
            try {
                Object O6GpiiET = O6GpiiET(obj, PoseTrack_fr1.UhKhm3qDn(h2yqep));
                this.VqSO4Lt = null;
                rGxYDgGQl(O6GpiiET);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    ul9uLJUM(th);
                } finally {
                    this.VqSO4Lt = null;
                }
            }
        } catch (Error e) {
            ul9uLJUM(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            ul9uLJUM(e2.getCause());
        } catch (Exception e3) {
            ul9uLJUM(e3);
        }
    }
}
