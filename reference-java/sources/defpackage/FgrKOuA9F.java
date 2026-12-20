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

/* loaded from: classes.dex */
public abstract class FgrKOuA9F implements h2YQEP {
    public static final EffectDef_gFtJR2g0 LyrUgTu;
    public static final Object wZgCypW;
    public volatile d85VZWqv AAWjF6fH;
    public volatile Object ADIKda;
    public volatile fzy9vWcdn QVd7WzeM;
    public static final boolean ETXmI = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger yzolvGg = Logger.getLogger(FgrKOuA9F.class.getName());

    static {
        EffectDef_gFtJR2g0 mcbdww;
        try {
            mcbdww = new ariISy(AtomicReferenceFieldUpdater.newUpdater(fzy9vWcdn.class, Thread.class, "f6rOkeW"), AtomicReferenceFieldUpdater.newUpdater(fzy9vWcdn.class, fzy9vWcdn.class, "whjgU"), AtomicReferenceFieldUpdater.newUpdater(FgrKOuA9F.class, fzy9vWcdn.class, "QVd7WzeM"), AtomicReferenceFieldUpdater.newUpdater(FgrKOuA9F.class, d85VZWqv.class, "AAWjF6fH"), AtomicReferenceFieldUpdater.newUpdater(FgrKOuA9F.class, Object.class, "ADIKda"));
            th = null;
        } catch (Throwable th) {
            th = th;
            mcbdww = new mcbdwW();
        }
        LyrUgTu = mcbdww;
        if (th != null) {
            yzolvGg.log(Level.SEVERE, "SafeAtomicHelper Net_is broken!", th);
        }
        wZgCypW = new Object();
    }

    public static Object HFMOOd6dn(h2YQEP h2yqep) {
        Object obj;
        if (h2yqep instanceof FgrKOuA9F) {
            Object obj2 = ((FgrKOuA9F) h2yqep).ADIKda;
            if (!(obj2 instanceof xzWoyMrVq)) {
                return obj2;
            }
            xzWoyMrVq xzwoymrvq = (xzWoyMrVq) obj2;
            return xzwoymrvq.f6rOkeW ? xzwoymrvq.whjgU != null ? new xzWoyMrVq(xzwoymrvq.whjgU, false) : xzWoyMrVq.ul9uLJUM : obj2;
        }
        boolean isCancelled = h2yqep.isCancelled();
        boolean Ads_z = true;
        if ((!ETXmI) && isCancelled) {
            return xzWoyMrVq.ul9uLJUM;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = h2yqep.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = Ads_z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (isCancelled) {
                    return new xzWoyMrVq(e, false);
                }
                return new X2QOe(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + h2yqep, e));
            } catch (ExecutionException e2) {
                return new X2QOe(e2.getCause());
            } catch (Throwable th2) {
                return new X2QOe(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? wZgCypW : obj;
    }

    public static void ezDzCv6(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            yzolvGg.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object ul9uLJUM(Object obj) {
        if (obj instanceof xzWoyMrVq) {
            Throwable th = ((xzWoyMrVq) obj).whjgU;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof X2QOe) {
            throw new ExecutionException(((X2QOe) obj).f6rOkeW);
        }
        if (obj == wZgCypW) {
            return null;
        }
        return obj;
    }

    public static void whjgU(FgrKOuA9F fgrKOuA9F) {
        d85VZWqv d85vzwqv;
        d85VZWqv d85vzwqv2;
        d85VZWqv d85vzwqv3 = null;
        while (true) {
            fzy9vWcdn fzy9vwcdn = fgrKOuA9F.QVd7WzeM;
            if (LyrUgTu.nccOKIk2y(fgrKOuA9F, fzy9vwcdn, fzy9vWcdn.ezDzCv6)) {
                while (fzy9vwcdn != null) {
                    Thread thread = fzy9vwcdn.f6rOkeW;
                    if (thread != null) {
                        fzy9vwcdn.f6rOkeW = null;
                        LockSupport.unpark(thread);
                    }
                    fzy9vwcdn = fzy9vwcdn.whjgU;
                }
                do {
                    d85vzwqv = fgrKOuA9F.AAWjF6fH;
                } while (!LyrUgTu.kYyJL6z(fgrKOuA9F, d85vzwqv, d85VZWqv.ul9uLJUM));
                while (true) {
                    d85vzwqv2 = d85vzwqv3;
                    d85vzwqv3 = d85vzwqv;
                    if (d85vzwqv3 == null) {
                        break;
                    }
                    d85vzwqv = d85vzwqv3.ezDzCv6;
                    d85vzwqv3.ezDzCv6 = d85vzwqv2;
                }
                while (d85vzwqv2 != null) {
                    d85vzwqv3 = d85vzwqv2.ezDzCv6;
                    Runnable runnable = d85vzwqv2.f6rOkeW;
                    if (runnable instanceof tSysnq) {
                        tSysnq tsysnq = (tSysnq) runnable;
                        fgrKOuA9F = tsysnq.ADIKda;
                        if (fgrKOuA9F.ADIKda == tsysnq) {
                            if (LyrUgTu.u7AVZt5(fgrKOuA9F, tsysnq, HFMOOd6dn(tsysnq.AAWjF6fH))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        ezDzCv6(runnable, d85vzwqv2.whjgU);
                    }
                    d85vzwqv2 = d85vzwqv3;
                }
                return;
            }
        }
    }

    public final void ADIKda(fzy9vWcdn fzy9vwcdn) {
        fzy9vwcdn.f6rOkeW = null;
        while (true) {
            fzy9vWcdn fzy9vwcdn2 = this.QVd7WzeM;
            if (fzy9vwcdn2 == fzy9vWcdn.ezDzCv6) {
                return;
            }
            fzy9vWcdn fzy9vwcdn3 = null;
            while (fzy9vwcdn2 != null) {
                fzy9vWcdn fzy9vwcdn4 = fzy9vwcdn2.whjgU;
                if (fzy9vwcdn2.f6rOkeW != null) {
                    fzy9vwcdn3 = fzy9vwcdn2;
                } else if (fzy9vwcdn3 != null) {
                    fzy9vwcdn3.whjgU = fzy9vwcdn4;
                    if (fzy9vwcdn3.f6rOkeW == null) {
                        break;
                    }
                } else if (!LyrUgTu.nccOKIk2y(this, fzy9vwcdn2, fzy9vwcdn4)) {
                    break;
                }
                fzy9vwcdn2 = fzy9vwcdn4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean Ads_z) {
        Object obj = this.ADIKda;
        if (!(obj == null) && !(obj instanceof tSysnq)) {
            return false;
        }
        xzWoyMrVq xzwoymrvq = ETXmI ? new xzWoyMrVq(new CancellationException("Future.cancel() was called."), Ads_z) : Ads_z ? xzWoyMrVq.ezDzCv6 : xzWoyMrVq.ul9uLJUM;
        boolean z2 = false;
        while (true) {
            if (LyrUgTu.u7AVZt5(this, obj, xzwoymrvq)) {
                whjgU(this);
                if (!(obj instanceof tSysnq)) {
                    break;
                }
                h2YQEP h2yqep = ((tSysnq) obj).AAWjF6fH;
                if (!(h2yqep instanceof FgrKOuA9F)) {
                    h2yqep.cancel(Ads_z);
                    break;
                }
                this = (FgrKOuA9F) h2yqep;
                obj = this.ADIKda;
                if (!(obj == null) && !(obj instanceof tSysnq)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.ADIKda;
                if (!(obj instanceof tSysnq)) {
                    return z2;
                }
            }
        }
        return true;
    }

    public final void f6rOkeW(StringBuilder sb) {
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

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        boolean Ads_z;
        fzy9vWcdn fzy9vwcdn = fzy9vWcdn.ezDzCv6;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.ADIKda;
        if ((obj != null) && (!(obj instanceof tSysnq))) {
            return ul9uLJUM(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            fzy9vWcdn fzy9vwcdn2 = this.QVd7WzeM;
            if (fzy9vwcdn2 != fzy9vwcdn) {
                fzy9vWcdn fzy9vwcdn3 = new fzy9vWcdn();
                Ads_z = true;
                do {
                    EffectDef_gFtJR2g0 gftjr2g0 = LyrUgTu;
                    gftjr2g0.CaRhJh1(fzy9vwcdn3, fzy9vwcdn2);
                    if (gftjr2g0.nccOKIk2y(this, fzy9vwcdn2, fzy9vwcdn3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                ADIKda(fzy9vwcdn3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.ADIKda;
                            if ((obj2 != null) && (!(obj2 instanceof tSysnq))) {
                                return ul9uLJUM(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        ADIKda(fzy9vwcdn3);
                    } else {
                        fzy9vwcdn2 = this.QVd7WzeM;
                    }
                } while (fzy9vwcdn2 != fzy9vwcdn);
            }
            return ul9uLJUM(this.ADIKda);
        }
        Ads_z = true;
        while (nanos > 0) {
            Object obj3 = this.ADIKda;
            if ((obj3 != null ? Ads_z : false) && (!(obj3 instanceof tSysnq))) {
                return ul9uLJUM(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String fgrKOuA9F = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(j, "Waited ", " ");
        VqSO4Lt.append(timeUnit.toString().toLowerCase(locale));
        String sb = VqSO4Lt.toString();
        if (nanos + 1000 < 0) {
            String concat = sb.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z2 = (convert == 0 || nanos2 > 1000) ? Ads_z : false;
            if (convert > 0) {
                String str = concat + convert + " " + lowerCase;
                if (z2) {
                    str = str.concat(",");
                }
                concat = str.concat(" ");
            }
            if (z2) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            sb = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(sb.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(v9PYFr2V.ETXmI(sb, " for ", fgrKOuA9F));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ADIKda instanceof xzWoyMrVq;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r2 instanceof tSysnq)) & (this.ADIKda != null);
    }

    @Override // defpackage.h2YQEP
    public final void l844Z(Runnable runnable, Executor executor) {
        executor.getClass();
        d85VZWqv d85vzwqv = this.AAWjF6fH;
        d85VZWqv d85vzwqv2 = d85VZWqv.ul9uLJUM;
        if (d85vzwqv != d85vzwqv2) {
            d85VZWqv d85vzwqv3 = new d85VZWqv(runnable, executor);
            do {
                d85vzwqv3.ezDzCv6 = d85vzwqv;
                if (LyrUgTu.kYyJL6z(this, d85vzwqv, d85vzwqv3)) {
                    return;
                } else {
                    d85vzwqv = this.AAWjF6fH;
                }
            } while (d85vzwqv != d85vzwqv2);
        }
        ezDzCv6(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String pCMOplmOO() {
        Object obj = this.ADIKda;
        if (obj instanceof tSysnq) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            h2YQEP h2yqep = ((tSysnq) obj).AAWjF6fH;
            return H6OWkXZ5h.rGxYDgGQl(h2yqep == this ? "this future" : String.valueOf(h2yqep), "]", sb);
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.ADIKda instanceof xzWoyMrVq) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f6rOkeW(sb);
        } else {
            try {
                str = pCMOplmOO();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                f6rOkeW(sb);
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
        fzy9vWcdn fzy9vwcdn = fzy9vWcdn.ezDzCv6;
        if (!Thread.interrupted()) {
            Object obj2 = this.ADIKda;
            if ((obj2 != null) & (!(obj2 instanceof tSysnq))) {
                return ul9uLJUM(obj2);
            }
            fzy9vWcdn fzy9vwcdn2 = this.QVd7WzeM;
            if (fzy9vwcdn2 != fzy9vwcdn) {
                fzy9vWcdn fzy9vwcdn3 = new fzy9vWcdn();
                do {
                    EffectDef_gFtJR2g0 gftjr2g0 = LyrUgTu;
                    gftjr2g0.CaRhJh1(fzy9vwcdn3, fzy9vwcdn2);
                    if (gftjr2g0.nccOKIk2y(this, fzy9vwcdn2, fzy9vwcdn3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.ADIKda;
                            } else {
                                ADIKda(fzy9vwcdn3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof tSysnq))));
                        return ul9uLJUM(obj);
                    }
                    fzy9vwcdn2 = this.QVd7WzeM;
                } while (fzy9vwcdn2 != fzy9vwcdn);
            }
            return ul9uLJUM(this.ADIKda);
        }
        throw new InterruptedException();
    }
}
