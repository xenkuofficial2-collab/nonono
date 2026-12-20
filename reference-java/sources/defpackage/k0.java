package defpackage;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* loaded from: classes2.dex */
public final class k0 extends Thread {
    public final j0 AAWjF6fH;
    public final BlockingQueue ADIKda;
    public volatile boolean ETXmI = false;
    public final HRz2F9a QVd7WzeM;
    public final UI_uv0 yzolvGg;

    public k0(PriorityBlockingQueue priorityBlockingQueue, WorkMgr_UtE8I3HR0 utE8I3HR0, HRz2F9a hRz2F9a, UI_uv0 uv0Var) {
        this.ADIKda = priorityBlockingQueue;
        this.AAWjF6fH = utE8I3HR0;
        this.QVd7WzeM = hRz2F9a;
        this.yzolvGg = uv0Var;
    }

    public final void f6rOkeW() {
        UI_uv0 uv0Var = this.yzolvGg;
        q0 q0Var = (q0) this.ADIKda.take();
        SystemClock.elapsedRealtime();
        q0Var.ezDzCv6();
        int i = 8;
        Object obj = null;
        try {
            try {
                try {
                    q0Var.f6rOkeW("network-queue-take");
                    synchronized (q0Var.yzolvGg) {
                    }
                    TrafficStats.setThreadStatsTag(q0Var.ETXmI);
                    m0 ul9uLJUM = this.AAWjF6fH.ul9uLJUM(q0Var);
                    q0Var.f6rOkeW("network-http-complete");
                    if (ul9uLJUM.l844Z && q0Var.HFMOOd6dn()) {
                        q0Var.whjgU("not-modified");
                        q0Var.QVd7WzeM();
                    } else {
                        dFMsijD pCMOplmOO = q0Var.pCMOplmOO(ul9uLJUM);
                        q0Var.f6rOkeW("network-parse-complete");
                        f0 f0Var = (f0) pCMOplmOO.QVd7WzeM;
                        if (f0Var != null) {
                            this.QVd7WzeM.whjgU(q0Var.ul9uLJUM(), f0Var);
                            q0Var.f6rOkeW("network-cache-written");
                        }
                        synchronized (q0Var.yzolvGg) {
                            q0Var.VqSO4Lt = true;
                        }
                        uv0Var.QVd7WzeM(q0Var, pCMOplmOO, null);
                        q0Var.AAWjF6fH(pCMOplmOO);
                    }
                } catch (s0 e) {
                    SystemClock.elapsedRealtime();
                    uv0Var.getClass();
                    q0Var.f6rOkeW("post-error");
                    ((wQbYB0Rfh) uv0Var.AAWjF6fH).AAWjF6fH.post(new WorkMgr_Kbtp3P(i, q0Var, new dFMsijD(e), obj));
                    q0Var.QVd7WzeM();
                }
            } catch (Exception e2) {
                v0.whjgU("Unhandled exception %s", e2.toString());
                s0 s0Var = new s0(e2);
                SystemClock.elapsedRealtime();
                uv0Var.getClass();
                q0Var.f6rOkeW("post-error");
                ((wQbYB0Rfh) uv0Var.AAWjF6fH).AAWjF6fH.post(new WorkMgr_Kbtp3P(i, q0Var, new dFMsijD(s0Var), obj));
                q0Var.QVd7WzeM();
            }
            q0Var.ezDzCv6();
        } catch (Throwable th) {
            q0Var.ezDzCv6();
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                f6rOkeW();
            } catch (InterruptedException unused) {
                if (this.ETXmI) {
                    Thread.currentThread().interrupt();
                    return;
                }
                v0.whjgU("Ignoring spurious interrupt Ads_of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
