package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class z61 extends f71 {
    public static Object AAWjF6fH(Object obj) {
        if (obj instanceof t61) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((t61) obj).whjgU);
            throw cancellationException;
        }
        if (obj instanceof v61) {
            throw new ExecutionException(((v61) obj).f6rOkeW);
        }
        if (obj == f71.ETXmI) {
            return null;
        }
        return obj;
    }

    public static Object ADIKda(h2YQEP h2yqep) {
        Object obj;
        Throwable whjgU;
        if (h2yqep instanceof x61) {
            Object obj2 = ((z61) h2yqep).ADIKda;
            if (obj2 instanceof t61) {
                t61 t61Var = (t61) obj2;
                if (t61Var.f6rOkeW) {
                    Throwable th = t61Var.whjgU;
                    obj2 = th != null ? new t61(th, false) : t61.ul9uLJUM;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((h2yqep instanceof f71) && (whjgU = ((f71) h2yqep).whjgU()) != null) {
            return new v61(whjgU);
        }
        boolean isCancelled = h2yqep.isCancelled();
        boolean Ads_z = true;
        if ((!f71.LyrUgTu) && isCancelled) {
            t61 t61Var2 = t61.ul9uLJUM;
            Objects.requireNonNull(t61Var2);
            return t61Var2;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = h2yqep.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new v61(e);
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
                return new v61(e);
            } catch (CancellationException e3) {
                return !isCancelled ? new v61(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(h2yqep)), e3)) : new t61(e3, false);
            } catch (ExecutionException e4) {
                return isCancelled ? new t61(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(h2yqep)), e4), false) : new v61(e4.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!isCancelled) {
            return obj == null ? f71.ETXmI : obj;
        }
        String valueOf = String.valueOf(h2yqep);
        StringBuilder sb = new StringBuilder(valueOf.length() + 84);
        sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
        sb.append(valueOf);
        return new t61(new IllegalArgumentException(sb.toString()), false);
    }

    public static void K9OlLG(z61 z61Var, boolean Ads_z) {
        w61 w61Var = null;
        while (true) {
            for (e71 nccOKIk2y = f71.wZgCypW.nccOKIk2y(z61Var); nccOKIk2y != null; nccOKIk2y = nccOKIk2y.whjgU) {
                Thread thread = nccOKIk2y.f6rOkeW;
                if (thread != null) {
                    nccOKIk2y.f6rOkeW = null;
                    LockSupport.unpark(thread);
                }
            }
            if (Ads_z) {
                z61Var.ETXmI();
            }
            z61Var.HFMOOd6dn();
            w61 w61Var2 = w61Var;
            w61 efpUr = f71.wZgCypW.efpUr(z61Var);
            w61 w61Var3 = w61Var2;
            while (efpUr != null) {
                w61 w61Var4 = efpUr.ezDzCv6;
                efpUr.ezDzCv6 = w61Var3;
                w61Var3 = efpUr;
                efpUr = w61Var4;
            }
            while (w61Var3 != null) {
                Runnable runnable = w61Var3.f6rOkeW;
                w61Var = w61Var3.ezDzCv6;
                Objects.requireNonNull(runnable);
                if (runnable instanceof u61) {
                    u61 u61Var = (u61) runnable;
                    z61Var = u61Var.ADIKda;
                    if (z61Var.ADIKda == u61Var) {
                        if (f71.wZgCypW.wG8XtF(z61Var, u61Var, ADIKda(u61Var.AAWjF6fH))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = w61Var3.whjgU;
                    Objects.requireNonNull(executor);
                    qLct9R1Ik(runnable, executor);
                }
                w61Var3 = w61Var;
            }
            return;
            Ads_z = false;
        }
    }

    public static boolean QVd7WzeM(Object obj) {
        return !(obj instanceof u61);
    }

    public static void qLct9R1Ik(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger whjgU = f71.yzolvGg.whjgU();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            whjgU.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", x81uH1X.wZgCypW(new StringBuilder(valueOf.length() + 57 + valueOf2.length()), "RuntimeException while executing runnable ", valueOf, " with executor ", valueOf2), (Throwable) e);
        }
    }

    public void ETXmI() {
    }

    public void HFMOOd6dn() {
    }

    public final void LyrUgTu(h2YQEP h2yqep) {
        v61 v61Var;
        h2yqep.getClass();
        Object obj = this.ADIKda;
        if (obj == null) {
            if (h2yqep.isDone()) {
                if (f71.wZgCypW.wG8XtF(this, null, ADIKda(h2yqep))) {
                    K9OlLG(this, false);
                    return;
                }
                return;
            }
            u61 u61Var = new u61(this, h2yqep);
            if (f71.wZgCypW.wG8XtF(this, null, u61Var)) {
                try {
                    h2yqep.l844Z(u61Var, t71.ADIKda);
                    return;
                } catch (Throwable th) {
                    try {
                        v61Var = new v61(th);
                    } catch (Error | Exception unused) {
                        v61Var = v61.whjgU;
                    }
                    f71.wZgCypW.wG8XtF(this, u61Var, v61Var);
                    return;
                }
            }
            obj = this.ADIKda;
        }
        if (obj instanceof t61) {
            h2yqep.cancel(((t61) obj).f6rOkeW);
        }
    }

    public final void VqSO4Lt(StringBuilder sb) {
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

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean Ads_z) {
        t61 t61Var;
        Object obj = this.ADIKda;
        if (!(obj instanceof u61) && !(obj == null)) {
            return false;
        }
        if (f71.LyrUgTu) {
            t61Var = new t61(new CancellationException("Future.cancel() was called."), Ads_z);
        } else {
            t61Var = Ads_z ? t61.ezDzCv6 : t61.ul9uLJUM;
            Objects.requireNonNull(t61Var);
        }
        boolean z2 = false;
        while (true) {
            if (f71.wZgCypW.wG8XtF(this, obj, t61Var)) {
                K9OlLG(this, Ads_z);
                if (!(obj instanceof u61)) {
                    break;
                }
                h2YQEP h2yqep = ((u61) obj).AAWjF6fH;
                if (!(h2yqep instanceof x61)) {
                    h2yqep.cancel(Ads_z);
                    break;
                }
                this = (z61) h2yqep;
                obj = this.ADIKda;
                if (!(obj == null) && !(obj instanceof u61)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.ADIKda;
                if (QVd7WzeM(obj)) {
                    return z2;
                }
            }
        }
        return true;
    }

    public boolean ezDzCv6(Object obj) {
        if (obj == null) {
            obj = f71.ETXmI;
        }
        if (!f71.wZgCypW.wG8XtF(this, null, obj)) {
            return false;
        }
        K9OlLG(this, false);
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        long j2;
        boolean Ads_z;
        e71 e71Var = e71.ezDzCv6;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.ADIKda;
        if ((obj != null) && QVd7WzeM(obj)) {
            return AAWjF6fH(obj);
        }
        long j3 = 0;
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            e71 e71Var2 = this.QVd7WzeM;
            if (e71Var2 != e71Var) {
                e71 e71Var3 = new e71();
                Ads_z = true;
                while (true) {
                    EffectDef_GrA1D9F grA1D9F = f71.wZgCypW;
                    grA1D9F.O6GpiiET(e71Var3, e71Var2);
                    if (grA1D9F.kYyJL6z(this, e71Var2, e71Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                f6rOkeW(e71Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.ADIKda;
                            if ((obj2 != null) && QVd7WzeM(obj2)) {
                                return AAWjF6fH(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        f6rOkeW(e71Var3);
                    } else {
                        long j4 = j3;
                        e71Var2 = this.QVd7WzeM;
                        if (e71Var2 == e71Var) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.ADIKda;
            Objects.requireNonNull(obj3);
            return AAWjF6fH(obj3);
        }
        j2 = 0;
        Ads_z = true;
        while (nanos > j2) {
            Object obj4 = this.ADIKda;
            if ((obj4 != null ? Ads_z : false) && QVd7WzeM(obj4)) {
                return AAWjF6fH(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String z61Var = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        x81uH1X.rGxYDgGQl(sb, "Waited ", j, " ");
        sb.append(lowerCase2);
        String sb2 = sb.toString();
        if (nanos + 1000 < j2) {
            String concat = sb2.concat(" (plus ");
            long j5 = -nanos;
            long convert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(convert);
            boolean z2 = (convert == j2 || nanos2 > 1000) ? Ads_z : false;
            if (convert > j2) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(convert).length() + concat.length() + 1 + String.valueOf(lowerCase).length());
                x81uH1X.rGxYDgGQl(sb3, concat, convert, " ");
                sb3.append(lowerCase);
                String sb4 = sb3.toString();
                if (z2) {
                    sb4 = sb4.concat(",");
                }
                concat = sb4.concat(" ");
            }
            if (z2) {
                concat = v9PYFr2V.wZgCypW(new StringBuilder(String.valueOf(nanos2).length() + concat.length() + 13), concat, nanos2, " nanoseconds ");
            }
            sb2 = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(sb2.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(lwH0w.LyrUgTu(sb2, " for ", z61Var, new StringBuilder(sb2.length() + 5 + String.valueOf(z61Var).length())));
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.ADIKda instanceof t61;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.ADIKda;
        return (obj != null) & QVd7WzeM(obj);
    }

    @Override // defpackage.h2YQEP
    public void l844Z(Runnable runnable, Executor executor) {
        w61 w61Var;
        w61 w61Var2 = w61.ul9uLJUM;
        PoseTrack_ATPsxy9L.tGbU5au(runnable, "Runnable was null.");
        PoseTrack_ATPsxy9L.tGbU5au(executor, "Executor was null.");
        if (!isDone() && (w61Var = this.AAWjF6fH) != w61Var2) {
            w61 w61Var3 = new w61(runnable, executor);
            do {
                w61Var3.ezDzCv6 = w61Var;
                if (f71.wZgCypW.u7AVZt5(this, w61Var, w61Var3)) {
                    return;
                } else {
                    w61Var = this.AAWjF6fH;
                }
            } while (w61Var != w61Var2);
        }
        qLct9R1Ik(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pCMOplmOO() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        return v9PYFr2V.wZgCypW(new StringBuilder(String.valueOf(delay).length() + 21), "remaining delay=[", delay, " ms]");
    }

    public String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            VqSO4Lt(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.ADIKda;
            if (obj instanceof u61) {
                sb.append(", setFuture=[");
                h2YQEP h2yqep = ((u61) obj).AAWjF6fH;
                try {
                    if (h2yqep == this) {
                        sb.append("this future");
                    } else {
                        sb.append(h2yqep);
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
                    concat = pCMOplmOO();
                    if (PoseTrack_m6rBuRHqC.Nz1TwXGk(concat)) {
                        concat = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (concat != null) {
                    sb.append(", info=[");
                    sb.append(concat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                VqSO4Lt(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean ul9uLJUM(Throwable th) {
        if (!f71.wZgCypW.wG8XtF(this, null, new v61(th))) {
            return false;
        }
        K9OlLG(this, false);
        return true;
    }

    public final void wZgCypW(Future future) {
        if ((future != null) && (this.ADIKda instanceof t61)) {
            future.cancel(yzolvGg());
        }
    }

    @Override // defpackage.f71
    public final Throwable whjgU() {
        if (!(this instanceof x61)) {
            return null;
        }
        Object obj = this.ADIKda;
        if (obj instanceof v61) {
            return ((v61) obj).f6rOkeW;
        }
        return null;
    }

    public final boolean yzolvGg() {
        Object obj = this.ADIKda;
        return (obj instanceof t61) && ((t61) obj).f6rOkeW;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        Object obj;
        e71 e71Var = e71.ezDzCv6;
        if (!Thread.interrupted()) {
            Object obj2 = this.ADIKda;
            if ((obj2 != null) & QVd7WzeM(obj2)) {
                return AAWjF6fH(obj2);
            }
            e71 e71Var2 = this.QVd7WzeM;
            if (e71Var2 != e71Var) {
                e71 e71Var3 = new e71();
                do {
                    EffectDef_GrA1D9F grA1D9F = f71.wZgCypW;
                    grA1D9F.O6GpiiET(e71Var3, e71Var2);
                    if (grA1D9F.kYyJL6z(this, e71Var2, e71Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.ADIKda;
                            } else {
                                f6rOkeW(e71Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & QVd7WzeM(obj)));
                        return AAWjF6fH(obj);
                    }
                    e71Var2 = this.QVd7WzeM;
                } while (e71Var2 != e71Var);
            }
            Object obj3 = this.ADIKda;
            Objects.requireNonNull(obj3);
            return AAWjF6fH(obj3);
        }
        throw new InterruptedException();
    }
}
