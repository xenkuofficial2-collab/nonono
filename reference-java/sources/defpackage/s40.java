package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class s40 extends fx implements i30 {
    public i30 K9OlLG;
    public ScheduledFuture VqSO4Lt;

    public static void AAWjF6fH(s40 s40Var) {
        nw nwVar;
        nw nwVar2 = null;
        while (true) {
            s40Var.getClass();
            for (cx lfEweIeJ = fx.wZgCypW.lfEweIeJ(s40Var); lfEweIeJ != null; lfEweIeJ = lfEweIeJ.whjgU) {
                Thread thread = lfEweIeJ.f6rOkeW;
                if (thread != null) {
                    lfEweIeJ.f6rOkeW = null;
                    LockSupport.unpark(thread);
                }
            }
            i30 i30Var = s40Var.K9OlLG;
            if ((s40Var.ADIKda instanceof kw) & (i30Var != null)) {
                Object obj = s40Var.ADIKda;
                i30Var.cancel((obj instanceof kw) && ((kw) obj).f6rOkeW);
            }
            ScheduledFuture scheduledFuture = s40Var.VqSO4Lt;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            s40Var.K9OlLG = null;
            s40Var.VqSO4Lt = null;
            nw nwVar3 = nwVar2;
            nw rDKpR1 = fx.wZgCypW.rDKpR1(s40Var);
            nw nwVar4 = nwVar3;
            while (rDKpR1 != null) {
                nw nwVar5 = rDKpR1.ezDzCv6;
                rDKpR1.ezDzCv6 = nwVar4;
                nwVar4 = rDKpR1;
                rDKpR1 = nwVar5;
            }
            while (nwVar4 != null) {
                Runnable runnable = nwVar4.f6rOkeW;
                nwVar = nwVar4.ezDzCv6;
                Objects.requireNonNull(runnable);
                if (runnable instanceof lw) {
                    lw lwVar = (lw) runnable;
                    s40Var = lwVar.ADIKda;
                    if (s40Var.ADIKda == lwVar) {
                        if (fx.wZgCypW.jFnKp(s40Var, lwVar, pCMOplmOO(lwVar.AAWjF6fH))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = nwVar4.whjgU;
                    Objects.requireNonNull(executor);
                    QVd7WzeM(runnable, executor);
                }
                nwVar4 = nwVar;
            }
            return;
            nwVar2 = nwVar;
        }
    }

    public static boolean HFMOOd6dn(Object obj) {
        return !(obj instanceof lw);
    }

    public static void QVd7WzeM(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            fx.yzolvGg.whjgU().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", H6OWkXZ5h.rj2oTU("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    public static Object ezDzCv6(Object obj) {
        if (obj instanceof kw) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((kw) obj).whjgU);
            throw cancellationException;
        }
        if (obj instanceof mw) {
            throw new ExecutionException(((mw) obj).f6rOkeW);
        }
        if (obj == fx.ETXmI) {
            return null;
        }
        return obj;
    }

    public static Object pCMOplmOO(i30 i30Var) {
        Object obj;
        Throwable whjgU;
        if (i30Var instanceof s40) {
            Object obj2 = ((s40) i30Var).ADIKda;
            if (obj2 instanceof kw) {
                kw kwVar = (kw) obj2;
                if (kwVar.f6rOkeW) {
                    Throwable th = kwVar.whjgU;
                    obj2 = th != null ? new kw(th, false) : kw.ul9uLJUM;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((i30Var instanceof fx) && (whjgU = ((fx) i30Var).whjgU()) != null) {
            return new mw(whjgU);
        }
        boolean isCancelled = i30Var.isCancelled();
        boolean Ads_z = true;
        if ((!fx.LyrUgTu) && isCancelled) {
            kw kwVar2 = kw.ul9uLJUM;
            Objects.requireNonNull(kwVar2);
            return kwVar2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = i30Var.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new mw(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = Ads_z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new mw(e);
            } catch (CancellationException e3) {
                return !isCancelled ? new mw(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(i30Var)), e3)) : new kw(e3, false);
            } catch (ExecutionException e4) {
                return isCancelled ? new kw(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(i30Var)), e4), false) : new mw(e4.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return isCancelled ? new kw(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(i30Var))), false) : obj == null ? fx.ETXmI : obj;
    }

    public final void ADIKda(StringBuilder sb) {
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (Ads_z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // defpackage.i30
    public final void UgSSdblux(Runnable runnable, Executor executor) {
        nw nwVar;
        nw nwVar2 = nw.ul9uLJUM;
        if (executor == null) {
            Analytics_hLre3N.HFMOOd6dn("Executor was null.");
            return;
        }
        if (!isDone() && (nwVar = this.AAWjF6fH) != nwVar2) {
            nw nwVar3 = new nw(runnable, executor);
            do {
                nwVar3.ezDzCv6 = nwVar;
                if (fx.wZgCypW.BeCsUfuE(this, nwVar, nwVar3)) {
                    return;
                } else {
                    nwVar = this.AAWjF6fH;
                }
            } while (nwVar != nwVar2);
        }
        QVd7WzeM(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean Ads_z) {
        kw kwVar;
        Object obj = this.ADIKda;
        if (!(obj instanceof lw) && !(obj == null)) {
            return false;
        }
        if (fx.LyrUgTu) {
            kwVar = new kw(new CancellationException("Future.cancel() was called."), Ads_z);
        } else {
            kwVar = Ads_z ? kw.ezDzCv6 : kw.ul9uLJUM;
            Objects.requireNonNull(kwVar);
        }
        boolean z2 = false;
        while (true) {
            if (fx.wZgCypW.jFnKp(this, obj, kwVar)) {
                AAWjF6fH(this);
                if (!(obj instanceof lw)) {
                    break;
                }
                i30 i30Var = ((lw) obj).AAWjF6fH;
                if (!(i30Var instanceof s40)) {
                    i30Var.cancel(Ads_z);
                    break;
                }
                this = (s40) i30Var;
                obj = this.ADIKda;
                if (!(obj == null) && !(obj instanceof lw)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.ADIKda;
                if (HFMOOd6dn(obj)) {
                    return z2;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        cx cxVar = cx.ezDzCv6;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.ADIKda;
        if ((obj != null) && HFMOOd6dn(obj)) {
            return ezDzCv6(obj);
        }
        long j3 = 0;
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            cx cxVar2 = this.QVd7WzeM;
            if (cxVar2 != cxVar) {
                cx cxVar3 = new cx();
                while (true) {
                    EffectDef_kkE67MZZm kke67mzzm = fx.wZgCypW;
                    kke67mzzm.j8bBm6Bc(cxVar3, cxVar2);
                    if (kke67mzzm.HyZdy(this, cxVar2, cxVar3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                f6rOkeW(cxVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.ADIKda;
                            if ((obj2 != null) && HFMOOd6dn(obj2)) {
                                return ezDzCv6(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        f6rOkeW(cxVar3);
                    } else {
                        long j4 = j3;
                        cxVar2 = this.QVd7WzeM;
                        if (cxVar2 == cxVar) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.ADIKda;
            Objects.requireNonNull(obj3);
            return ezDzCv6(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.ADIKda;
            if ((obj4 != null) && HFMOOd6dn(obj4)) {
                return ezDzCv6(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String s40Var = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < j2) {
            String concat = str.concat(" (plus ");
            long j5 = -nanos;
            long convert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(convert);
            boolean Ads_z = convert == j2 || nanos2 > 1000;
            if (convert > j2) {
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
        throw new TimeoutException(v9PYFr2V.ETXmI(str, " for ", s40Var));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ADIKda instanceof kw;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.ADIKda;
        return (obj != null) & HFMOOd6dn(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String concat;
        boolean Ads_z;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.ADIKda instanceof kw) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            ADIKda(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.ADIKda;
            if (obj instanceof lw) {
                sb.append(", setFuture=[");
                i30 i30Var = ((lw) obj).AAWjF6fH;
                try {
                    if (i30Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(i30Var);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    concat = ul9uLJUM();
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (concat != null) {
                    if (!concat.isEmpty()) {
                        Ads_z = false;
                        if (Ads_z) {
                            concat = null;
                        }
                        if (concat != null) {
                            sb.append(", info=[");
                            sb.append(concat);
                            sb.append("]");
                        }
                    }
                }
                Ads_z = true;
                if (Ads_z) {
                }
                if (concat != null) {
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                ADIKda(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final String ul9uLJUM() {
        i30 i30Var = this.K9OlLG;
        ScheduledFuture scheduledFuture = this.VqSO4Lt;
        if (i30Var == null) {
            return null;
        }
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("inputFuture=[", i30Var.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return VqSO4Lt + ", remaining delay=[" + delay + " ms]";
            }
        }
        return VqSO4Lt;
    }

    @Override // defpackage.fx
    public final Throwable whjgU() {
        if (!(this instanceof s40)) {
            return null;
        }
        Object obj = this.ADIKda;
        if (obj instanceof mw) {
            return ((mw) obj).f6rOkeW;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        cx cxVar = cx.ezDzCv6;
        if (!Thread.interrupted()) {
            Object obj2 = this.ADIKda;
            if ((obj2 != null) & HFMOOd6dn(obj2)) {
                return ezDzCv6(obj2);
            }
            cx cxVar2 = this.QVd7WzeM;
            if (cxVar2 != cxVar) {
                cx cxVar3 = new cx();
                do {
                    EffectDef_kkE67MZZm kke67mzzm = fx.wZgCypW;
                    kke67mzzm.j8bBm6Bc(cxVar3, cxVar2);
                    if (kke67mzzm.HyZdy(this, cxVar2, cxVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.ADIKda;
                            } else {
                                f6rOkeW(cxVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & HFMOOd6dn(obj)));
                        return ezDzCv6(obj);
                    }
                    cxVar2 = this.QVd7WzeM;
                } while (cxVar2 != cxVar);
            }
            Object obj3 = this.ADIKda;
            Objects.requireNonNull(obj3);
            return ezDzCv6(obj3);
        }
        throw new InterruptedException();
    }
}
