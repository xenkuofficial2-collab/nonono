package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public class Billing_xy1 implements i30 {
    public static final EffectDef_p54LN8d LyrUgTu;
    public static final Object wZgCypW;
    public volatile w41 AAWjF6fH;
    public volatile Object ADIKda;
    public volatile rw1 QVd7WzeM;
    public static final boolean ETXmI = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger yzolvGg = Logger.getLogger(Billing_xy1.class.getName());

    static {
        EffectDef_p54LN8d nv1Var;
        try {
            nv1Var = new ls1(AtomicReferenceFieldUpdater.newUpdater(rw1.class, Thread.class, "f6rOkeW"), AtomicReferenceFieldUpdater.newUpdater(rw1.class, rw1.class, "whjgU"), AtomicReferenceFieldUpdater.newUpdater(Billing_xy1.class, rw1.class, "QVd7WzeM"), AtomicReferenceFieldUpdater.newUpdater(Billing_xy1.class, w41.class, "AAWjF6fH"), AtomicReferenceFieldUpdater.newUpdater(Billing_xy1.class, Object.class, "ADIKda"));
            th = null;
        } catch (Throwable th) {
            th = th;
            nv1Var = new nv1();
        }
        Throwable th2 = th;
        LyrUgTu = nv1Var;
        if (th2 != null) {
            yzolvGg.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper Net_is broken!", th2);
        }
        wZgCypW = new Object();
    }

    public static final Object pCMOplmOO(Object obj) {
        if (obj instanceof n90) {
            Throwable th = ((n90) obj).f6rOkeW;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof gt0) {
            throw new ExecutionException(((gt0) obj).f6rOkeW);
        }
        if (obj == wZgCypW) {
            return null;
        }
        return obj;
    }

    public static void ul9uLJUM(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            yzolvGg.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", H6OWkXZ5h.rj2oTU("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    public static void whjgU(Billing_xy1 xy1Var) {
        rw1 rw1Var;
        EffectDef_p54LN8d p54ln8d;
        w41 w41Var;
        w41 w41Var2;
        w41 w41Var3;
        do {
            rw1Var = xy1Var.QVd7WzeM;
            p54ln8d = LyrUgTu;
        } while (!p54ln8d.vMWSEP5G(xy1Var, rw1Var, rw1.ezDzCv6));
        while (true) {
            w41Var = null;
            if (rw1Var == null) {
                break;
            }
            Thread thread = rw1Var.f6rOkeW;
            if (thread != null) {
                rw1Var.f6rOkeW = null;
                LockSupport.unpark(thread);
            }
            rw1Var = rw1Var.whjgU;
        }
        do {
            w41Var2 = xy1Var.AAWjF6fH;
        } while (!p54ln8d.bZnQgG(xy1Var, w41Var2, w41.ul9uLJUM));
        while (true) {
            w41Var3 = w41Var;
            w41Var = w41Var2;
            if (w41Var == null) {
                break;
            }
            w41Var2 = w41Var.ezDzCv6;
            w41Var.ezDzCv6 = w41Var3;
        }
        while (w41Var3 != null) {
            Runnable runnable = w41Var3.f6rOkeW;
            w41 w41Var4 = w41Var3.ezDzCv6;
            ul9uLJUM(runnable, w41Var3.whjgU);
            w41Var3 = w41Var4;
        }
    }

    public final void HFMOOd6dn(rw1 rw1Var) {
        rw1Var.f6rOkeW = null;
        while (true) {
            rw1 rw1Var2 = this.QVd7WzeM;
            if (rw1Var2 != rw1.ezDzCv6) {
                rw1 rw1Var3 = null;
                while (rw1Var2 != null) {
                    rw1 rw1Var4 = rw1Var2.whjgU;
                    if (rw1Var2.f6rOkeW != null) {
                        rw1Var3 = rw1Var2;
                    } else if (rw1Var3 != null) {
                        rw1Var3.whjgU = rw1Var4;
                        if (rw1Var3.f6rOkeW == null) {
                            break;
                        }
                    } else if (!LyrUgTu.vMWSEP5G(this, rw1Var2, rw1Var4)) {
                        break;
                    }
                    rw1Var2 = rw1Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // defpackage.i30
    public final void UgSSdblux(Runnable runnable, Executor executor) {
        executor.getClass();
        w41 w41Var = this.AAWjF6fH;
        w41 w41Var2 = w41.ul9uLJUM;
        if (w41Var != w41Var2) {
            w41 w41Var3 = new w41(runnable, executor);
            do {
                w41Var3.ezDzCv6 = w41Var;
                if (LyrUgTu.bZnQgG(this, w41Var, w41Var3)) {
                    return;
                } else {
                    w41Var = this.AAWjF6fH;
                }
            } while (w41Var != w41Var2);
        }
        ul9uLJUM(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean Ads_z) {
        Object obj = this.ADIKda;
        if (obj != null) {
            return false;
        }
        if (!LyrUgTu.tbvUv(this, obj, ETXmI ? new n90(new CancellationException("Future.cancel() was called.")) : Ads_z ? n90.whjgU : n90.ezDzCv6)) {
            return false;
        }
        whjgU(this);
        return true;
    }

    public final void ezDzCv6(StringBuilder sb) {
        Object obj;
        boolean Ads_z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    Ads_z = true;
                } catch (Throwable th) {
                    if (Ads_z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (Ads_z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f6rOkeW() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.ADIKda;
        if (obj != null) {
            return pCMOplmOO(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            rw1 rw1Var = this.QVd7WzeM;
            rw1 rw1Var2 = rw1.ezDzCv6;
            if (rw1Var != rw1Var2) {
                rw1 rw1Var3 = new rw1();
                do {
                    EffectDef_p54LN8d p54ln8d = LyrUgTu;
                    p54ln8d.M2b6zB(rw1Var3, rw1Var);
                    if (p54ln8d.vMWSEP5G(this, rw1Var, rw1Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                HFMOOd6dn(rw1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.ADIKda;
                            if (obj2 != null) {
                                return pCMOplmOO(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        HFMOOd6dn(rw1Var3);
                    } else {
                        rw1Var = this.QVd7WzeM;
                    }
                } while (rw1Var != rw1Var2);
            }
            return pCMOplmOO(this.ADIKda);
        }
        while (nanos > 0) {
            Object obj3 = this.ADIKda;
            if (obj3 != null) {
                return pCMOplmOO(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String xy1Var = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean Ads_z = true;
            if (convert != 0 && nanos2 <= 1000) {
                Ads_z = false;
            }
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (Ads_z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (Ads_z) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(v9PYFr2V.ETXmI(str, " for ", xy1Var));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ADIKda instanceof n90;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.ADIKda != null;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.ADIKda instanceof n90) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            ezDzCv6(sb);
        } else {
            try {
                concat = f6rOkeW();
            } catch (RuntimeException e) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(concat);
                sb.append("]");
            } else if (isDone()) {
                ezDzCv6(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.ADIKda;
            if (obj2 != null) {
                return pCMOplmOO(obj2);
            }
            rw1 rw1Var = this.QVd7WzeM;
            rw1 rw1Var2 = rw1.ezDzCv6;
            if (rw1Var != rw1Var2) {
                rw1 rw1Var3 = new rw1();
                do {
                    EffectDef_p54LN8d p54ln8d = LyrUgTu;
                    p54ln8d.M2b6zB(rw1Var3, rw1Var);
                    if (p54ln8d.vMWSEP5G(this, rw1Var, rw1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.ADIKda;
                            } else {
                                HFMOOd6dn(rw1Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return pCMOplmOO(obj);
                    }
                    rw1Var = this.QVd7WzeM;
                } while (rw1Var != rw1Var2);
            }
            return pCMOplmOO(this.ADIKda);
        }
        throw new InterruptedException();
    }
}
