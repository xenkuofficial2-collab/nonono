package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public abstract class e81 extends AtomicReference implements Runnable {
    public static final UI_Xmx261 AAWjF6fH;
    public static final UI_Xmx261 ADIKda;

    static {
        int i = 16;
        ADIKda = new UI_Xmx261(i);
        AAWjF6fH = new UI_Xmx261(i);
    }

    public final void HFMOOd6dn() {
        UI_Xmx261 xmx261 = AAWjF6fH;
        UI_Xmx261 xmx2612 = ADIKda;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            d81 d81Var = new d81(this);
            d81Var.f6rOkeW(Thread.currentThread());
            if (compareAndSet(runnable, d81Var)) {
                try {
                    Thread thread = (Thread) runnable;
                    thread.interrupt();
                    if (((Runnable) getAndSet(xmx2612)) == xmx261) {
                        LockSupport.unpark(thread);
                    }
                } catch (Throwable th) {
                    if (((Runnable) getAndSet(xmx2612)) == xmx261) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
    }

    public abstract void UgSSdblux(Throwable th);

    public abstract String ezDzCv6();

    public abstract Object f6rOkeW();

    public abstract void l844Z(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean ul9uLJUM = ul9uLJUM();
            UI_Xmx261 xmx261 = ADIKda;
            if (!ul9uLJUM) {
                try {
                    obj = f6rOkeW();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, xmx261)) {
                            whjgU(currentThread);
                        }
                        UgSSdblux(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(currentThread, xmx261)) {
                            whjgU(currentThread);
                        }
                        l844Z(null);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(currentThread, xmx261)) {
                whjgU(currentThread);
            }
            if (ul9uLJUM) {
                return;
            }
            l844Z(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == ADIKda) {
            str = "running=[DONE]";
        } else if (runnable instanceof d81) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            str = lwH0w.LyrUgTu("running=[RUNNING ON ", name, "]", new StringBuilder(String.valueOf(name).length() + 21));
        } else {
            str = "running=[NOT STARTED YET]";
        }
        String ezDzCv6 = ezDzCv6();
        return lwH0w.LyrUgTu(str, ", ", ezDzCv6, new StringBuilder(str.length() + 2 + String.valueOf(ezDzCv6).length()));
    }

    public abstract boolean ul9uLJUM();

    public final void whjgU(Thread thread) {
        Runnable runnable = (Runnable) get();
        d81 d81Var = null;
        boolean Ads_z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof d81;
            UI_Xmx261 xmx261 = AAWjF6fH;
            if (!z2) {
                if (runnable != xmx261) {
                    break;
                }
            } else {
                d81Var = (d81) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == xmx261 || compareAndSet(runnable, xmx261)) {
                Ads_z = Thread.interrupted() || Ads_z;
                LockSupport.park(d81Var);
            }
            runnable = (Runnable) get();
        }
        if (Ads_z) {
            thread.interrupt();
        }
    }
}
