package defpackage;

import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public abstract class s61 extends u71 implements Runnable {
    public static final /* synthetic */ int rj2oTU = 0;
    public h2YQEP K9OlLG;
    public Class VqSO4Lt;
    public Object qLct9R1Ik;

    public s61(h2YQEP h2yqep, Class cls, Object obj) {
        h2yqep.getClass();
        this.K9OlLG = h2yqep;
        this.VqSO4Lt = cls;
        this.qLct9R1Ik = obj;
    }

    @Override // defpackage.z61
    public final void HFMOOd6dn() {
        wZgCypW(this.K9OlLG);
        this.K9OlLG = null;
        this.VqSO4Lt = null;
        this.qLct9R1Ik = null;
    }

    public abstract Object O6GpiiET(Object obj, Throwable th);

    @Override // defpackage.z61
    public final String pCMOplmOO() {
        String str;
        h2YQEP h2yqep = this.K9OlLG;
        Class cls = this.VqSO4Lt;
        Object obj = this.qLct9R1Ik;
        String pCMOplmOO = super.pCMOplmOO();
        if (h2yqep != null) {
            String obj2 = h2yqep.toString();
            str = lwH0w.LyrUgTu("inputFuture=[", obj2, "], ", new StringBuilder(obj2.length() + 16));
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (pCMOplmOO != null) {
                return str.concat(pCMOplmOO);
            }
            return null;
        }
        int length = str.length();
        String obj3 = cls.toString();
        int length2 = obj3.length();
        String obj4 = obj.toString();
        StringBuilder sb = new StringBuilder(obj4.length() + length + 15 + length2 + 13 + 1);
        x81uH1X.O6GpiiET(sb, str, "exceptionType=[", obj3, "], fallback=[");
        return H6OWkXZ5h.rGxYDgGQl(obj4, "]", sb);
    }

    public abstract void rGxYDgGQl(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        h2YQEP h2yqep = this.K9OlLG;
        Class cls = this.VqSO4Lt;
        Object obj2 = this.qLct9R1Ik;
        if (((obj2 == null) || ((h2yqep == null) | (cls == null))) || (this.ADIKda instanceof t61)) {
            return;
        }
        this.K9OlLG = null;
        try {
            th = h2yqep instanceof f71 ? ((f71) h2yqep).whjgU() : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                String valueOf = String.valueOf(h2yqep.getClass());
                String valueOf2 = String.valueOf(e.getClass());
                StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 19 + 16);
                x81uH1X.O6GpiiET(sb, "Future type ", valueOf, " threw ", valueOf2);
                sb.append(" without a cause");
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            obj = PoseTrack_fr1.UhKhm3qDn(h2yqep);
            if (th != null) {
                ezDzCv6(obj);
                return;
            }
            if (!cls.isInstance(th)) {
                LyrUgTu(h2yqep);
                return;
            }
            try {
                Object O6GpiiET = O6GpiiET(obj2, th);
                this.VqSO4Lt = null;
                this.qLct9R1Ik = null;
                rGxYDgGQl(O6GpiiET);
                return;
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    ul9uLJUM(th2);
                    return;
                } finally {
                    this.VqSO4Lt = null;
                    this.qLct9R1Ik = null;
                }
            }
        }
        obj = null;
        if (th != null) {
        }
    }
}
