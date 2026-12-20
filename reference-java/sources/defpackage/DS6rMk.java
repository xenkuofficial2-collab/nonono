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
public final class DS6rMk extends jDmW6C1 {
    public static Object ADIKda(DS6rMk dS6rMk) {
        Object obj;
        boolean Ads_z = false;
        while (true) {
            try {
                obj = dS6rMk.get();
                break;
            } catch (InterruptedException unused) {
                Ads_z = true;
            } catch (Throwable th) {
                if (Ads_z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (Ads_z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void HFMOOd6dn(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            jDmW6C1.yzolvGg.f6rOkeW().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object pCMOplmOO(Object obj) {
        if (obj instanceof dJ29Ls) {
            Throwable th = ((dJ29Ls) obj).f6rOkeW;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof rowSkq) {
            throw new ExecutionException(((rowSkq) obj).f6rOkeW);
        }
        if (obj == jDmW6C1.ETXmI) {
            return null;
        }
        return obj;
    }

    public static void ul9uLJUM(DS6rMk dS6rMk) {
        dS6rMk.getClass();
        for (it9ld1Tm jFnKp = jDmW6C1.wZgCypW.jFnKp(dS6rMk); jFnKp != null; jFnKp = jFnKp.whjgU) {
            Thread thread = jFnKp.f6rOkeW;
            if (thread != null) {
                jFnKp.f6rOkeW = null;
                LockSupport.unpark(thread);
            }
        }
        gcgsiH BeCsUfuE = jDmW6C1.wZgCypW.BeCsUfuE(dS6rMk);
        gcgsiH gcgsih = null;
        while (BeCsUfuE != null) {
            gcgsiH gcgsih2 = BeCsUfuE.ezDzCv6;
            BeCsUfuE.ezDzCv6 = gcgsih;
            gcgsih = BeCsUfuE;
            BeCsUfuE = gcgsih2;
        }
        while (gcgsih != null) {
            gcgsiH gcgsih3 = gcgsih.ezDzCv6;
            Runnable runnable = gcgsih.f6rOkeW;
            Objects.requireNonNull(runnable);
            Executor executor = gcgsih.whjgU;
            Objects.requireNonNull(executor);
            HFMOOd6dn(runnable, executor);
            gcgsih = gcgsih3;
        }
    }

    @Override // java.util.concurrent.Future
    /* renamed from: AAWjF6fH, reason: merged with bridge method [inline-methods] */
    public final boolean isDone() {
        return this.ADIKda != null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean Ads_z) {
        dJ29Ls dj29ls;
        Object obj = this.ADIKda;
        if (obj != null) {
            return false;
        }
        if (jDmW6C1.LyrUgTu) {
            dj29ls = new dJ29Ls(new CancellationException("Future.cancel() was called."), Ads_z);
        } else {
            dj29ls = Ads_z ? dJ29Ls.whjgU : dJ29Ls.ezDzCv6;
            Objects.requireNonNull(dj29ls);
        }
        if (!jDmW6C1.wZgCypW.YjE2wtb2(this, obj, dj29ls)) {
            return false;
        }
        ul9uLJUM(this);
        return true;
    }

    public final void ezDzCv6(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        long j2;
        it9ld1Tm it9ld1tm = it9ld1Tm.ezDzCv6;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.ADIKda;
        if (obj != null) {
            return pCMOplmOO(obj);
        }
        long j3 = 0;
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            it9ld1Tm it9ld1tm2 = this.QVd7WzeM;
            if (it9ld1tm2 != it9ld1tm) {
                it9ld1Tm it9ld1tm3 = new it9ld1Tm();
                while (true) {
                    EffectDef_IbZHUkiv ibZHUkiv = jDmW6C1.wZgCypW;
                    ibZHUkiv.vm8bbaTX(it9ld1tm3, it9ld1tm2);
                    if (ibZHUkiv.wDcZsq(this, it9ld1tm2, it9ld1tm3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                f6rOkeW(it9ld1tm3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.ADIKda;
                            if (obj2 != null) {
                                return pCMOplmOO(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        f6rOkeW(it9ld1tm3);
                    } else {
                        long j4 = j3;
                        it9ld1tm2 = this.QVd7WzeM;
                        if (it9ld1tm2 == it9ld1tm) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.ADIKda;
            Objects.requireNonNull(obj3);
            return pCMOplmOO(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.ADIKda;
            if (obj4 != null) {
                return pCMOplmOO(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String dS6rMk = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(j, "Waited ", " ");
        VqSO4Lt.append(timeUnit.toString().toLowerCase(locale));
        String sb = VqSO4Lt.toString();
        if (nanos + 1000 < j2) {
            String concat = sb.concat(" (plus ");
            long j5 = -nanos;
            long convert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(convert);
            boolean Ads_z = convert == j2 || nanos2 > 1000;
            if (convert > j2) {
                String str = concat + convert + " " + lowerCase;
                if (Ads_z) {
                    str = str.concat(",");
                }
                concat = str.concat(" ");
            }
            if (Ads_z) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            sb = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(sb.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(v9PYFr2V.ETXmI(sb, " for ", dS6rMk));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.ADIKda instanceof dJ29Ls;
    }

    @Override // defpackage.h2YQEP
    public final void l844Z(Runnable runnable, Executor executor) {
        gcgsiH gcgsih;
        gcgsiH gcgsih2 = gcgsiH.ul9uLJUM;
        if (executor == null) {
            Analytics_hLre3N.HFMOOd6dn("Executor was null.");
            return;
        }
        if (!isDone() && (gcgsih = this.AAWjF6fH) != gcgsih2) {
            gcgsiH gcgsih3 = new gcgsiH(runnable, executor);
            do {
                gcgsih3.ezDzCv6 = gcgsih;
                if (jDmW6C1.wZgCypW.wG8XtF(this, gcgsih, gcgsih3)) {
                    return;
                } else {
                    gcgsih = this.AAWjF6fH;
                }
            } while (gcgsih != gcgsih2);
        }
        HFMOOd6dn(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.ADIKda instanceof dJ29Ls) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            whjgU(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                str = null;
                if (this instanceof ScheduledFuture) {
                    str2 = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    if (!str2.isEmpty()) {
                        str = str2;
                    }
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                str = "Exception thrown from implementation: " + th.getClass();
            }
            if (str != null) {
                sb.append(", info=[");
                sb.append(str);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                whjgU(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final void whjgU(StringBuilder sb) {
        try {
            Object ADIKda = ADIKda(this);
            sb.append("SUCCESS, result=[");
            ezDzCv6(sb, ADIKda);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        Object obj;
        it9ld1Tm it9ld1tm = it9ld1Tm.ezDzCv6;
        if (!Thread.interrupted()) {
            Object obj2 = this.ADIKda;
            if (obj2 != null) {
                return pCMOplmOO(obj2);
            }
            it9ld1Tm it9ld1tm2 = this.QVd7WzeM;
            if (it9ld1tm2 != it9ld1tm) {
                it9ld1Tm it9ld1tm3 = new it9ld1Tm();
                do {
                    EffectDef_IbZHUkiv ibZHUkiv = jDmW6C1.wZgCypW;
                    ibZHUkiv.vm8bbaTX(it9ld1tm3, it9ld1tm2);
                    if (ibZHUkiv.wDcZsq(this, it9ld1tm2, it9ld1tm3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.ADIKda;
                            } else {
                                f6rOkeW(it9ld1tm3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return pCMOplmOO(obj);
                    }
                    it9ld1tm2 = this.QVd7WzeM;
                } while (it9ld1tm2 != it9ld1tm);
            }
            Object obj3 = this.ADIKda;
            Objects.requireNonNull(obj3);
            return pCMOplmOO(obj3);
        }
        throw new InterruptedException();
    }
}
