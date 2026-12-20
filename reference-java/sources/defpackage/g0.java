package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import org.mozilla.javascript.Context;

/* loaded from: classes2.dex */
public final class g0 extends Thread {
    public static final boolean wZgCypW = v0.f6rOkeW;
    public final BlockingQueue AAWjF6fH;
    public final BlockingQueue ADIKda;
    public volatile boolean ETXmI = false;
    public final UI_uv0 LyrUgTu;
    public final HRz2F9a QVd7WzeM;
    public final UI_ktUO5n5xH yzolvGg;

    public g0(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, HRz2F9a hRz2F9a, UI_uv0 uv0Var) {
        this.ADIKda = priorityBlockingQueue;
        this.AAWjF6fH = priorityBlockingQueue2;
        this.QVd7WzeM = hRz2F9a;
        this.LyrUgTu = uv0Var;
        this.yzolvGg = new UI_ktUO5n5xH(this, priorityBlockingQueue2, uv0Var);
    }

    public final void f6rOkeW() {
        q0 q0Var = (q0) this.ADIKda.take();
        q0Var.f6rOkeW("cache-queue-take");
        q0Var.ezDzCv6();
        try {
            synchronized (q0Var.yzolvGg) {
            }
            HRz2F9a hRz2F9a = this.QVd7WzeM;
            f0 f6rOkeW = hRz2F9a.f6rOkeW(q0Var.ul9uLJUM());
            if (f6rOkeW == null) {
                q0Var.f6rOkeW("cache-miss");
                if (!this.yzolvGg.LyrUgTu(q0Var)) {
                    this.AAWjF6fH.put(q0Var);
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                boolean Ads_z = false;
                if (f6rOkeW.l844Z < currentTimeMillis) {
                    q0Var.f6rOkeW("cache-hit-expired");
                    q0Var.qLct9R1Ik = f6rOkeW;
                    if (!this.yzolvGg.LyrUgTu(q0Var)) {
                        this.AAWjF6fH.put(q0Var);
                    }
                } else {
                    q0Var.f6rOkeW("cache-hit");
                    dFMsijD pCMOplmOO = q0Var.pCMOplmOO(new m0(Context.VERSION_ES6, f6rOkeW.f6rOkeW, f6rOkeW.HFMOOd6dn, false));
                    q0Var.f6rOkeW("cache-hit-parsed");
                    if (!(((s0) pCMOplmOO.ETXmI) == null)) {
                        q0Var.f6rOkeW("cache-parsing-failed");
                        String ul9uLJUM = q0Var.ul9uLJUM();
                        synchronized (hRz2F9a) {
                            try {
                                f0 f6rOkeW2 = hRz2F9a.f6rOkeW(ul9uLJUM);
                                if (f6rOkeW2 != null) {
                                    f6rOkeW2.UgSSdblux = 0L;
                                    f6rOkeW2.l844Z = 0L;
                                    hRz2F9a.whjgU(ul9uLJUM, f6rOkeW2);
                                }
                            } finally {
                            }
                        }
                        q0Var.qLct9R1Ik = null;
                        if (!this.yzolvGg.LyrUgTu(q0Var)) {
                            this.AAWjF6fH.put(q0Var);
                        }
                    } else if (f6rOkeW.UgSSdblux < currentTimeMillis) {
                        q0Var.f6rOkeW("cache-hit-refresh-needed");
                        q0Var.qLct9R1Ik = f6rOkeW;
                        pCMOplmOO.ADIKda = true;
                        boolean LyrUgTu = this.yzolvGg.LyrUgTu(q0Var);
                        UI_uv0 uv0Var = this.LyrUgTu;
                        if (LyrUgTu) {
                            uv0Var.QVd7WzeM(q0Var, pCMOplmOO, null);
                        } else {
                            uv0Var.QVd7WzeM(q0Var, pCMOplmOO, new Ads_z71(this, q0Var, Ads_z, 17));
                        }
                    } else {
                        this.LyrUgTu.QVd7WzeM(q0Var, pCMOplmOO, null);
                    }
                }
            }
            q0Var.ezDzCv6();
        } catch (Throwable th) {
            q0Var.ezDzCv6();
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (wZgCypW) {
            v0.f6rOkeW("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.QVd7WzeM.ul9uLJUM();
        while (true) {
            try {
                f6rOkeW();
            } catch (InterruptedException unused) {
                if (this.ETXmI) {
                    Thread.currentThread().interrupt();
                    return;
                }
                v0.whjgU("Ignoring spurious interrupt Ads_of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
