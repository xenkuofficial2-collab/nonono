package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class U9p57 implements h2YQEP {
    public final DS6rMk AAWjF6fH = new DS6rMk();
    public final ASQ5gIfx ADIKda;
    public boolean QVd7WzeM;

    public U9p57(ASQ5gIfx aSQ5gIfx) {
        this.ADIKda = aSQ5gIfx;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean Ads_z) {
        if (!this.AAWjF6fH.cancel(Ads_z)) {
            return false;
        }
        this.ADIKda.f6rOkeW(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj = this.AAWjF6fH.get();
        if (obj instanceof RIfHI8DX) {
            throw new CancellationException().initCause(((RIfHI8DX) obj).f6rOkeW);
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        boolean Ads_z;
        Object obj;
        if (this.AAWjF6fH.ADIKda instanceof dJ29Ls) {
            return true;
        }
        if (this.AAWjF6fH.isDone() && !this.QVd7WzeM) {
            try {
                DS6rMk dS6rMk = this.AAWjF6fH;
                boolean z2 = false;
                while (true) {
                    try {
                        obj = dS6rMk.get();
                        break;
                    } catch (InterruptedException unused) {
                        z2 = true;
                    } catch (Throwable th) {
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                Ads_z = obj instanceof RIfHI8DX;
            } catch (CancellationException unused2) {
                Ads_z = true;
            } catch (ExecutionException unused3) {
                this.QVd7WzeM = true;
                Ads_z = false;
            }
            if (Ads_z) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.AAWjF6fH.isDone();
    }

    @Override // defpackage.h2YQEP
    public final void l844Z(Runnable runnable, Executor executor) {
        this.AAWjF6fH.l844Z(runnable, executor);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        DS6rMk dS6rMk = this.AAWjF6fH;
        if (dS6rMk.isDone()) {
            boolean Ads_z = false;
            while (true) {
                try {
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
                } catch (CancellationException unused2) {
                    sb.append("CANCELLED");
                } catch (ExecutionException e) {
                    sb.append("FAILURE, cause=[" + e.getCause() + ']');
                } catch (Throwable th2) {
                    sb.append("UNKNOWN, cause=[" + th2.getClass() + " thrown from get()]");
                }
            }
            if (Ads_z) {
                Thread.currentThread().interrupt();
            }
            if (obj instanceof RIfHI8DX) {
                sb.append("CANCELLED, cause=[" + ((RIfHI8DX) obj).f6rOkeW + ']');
            } else {
                sb.append("SUCCESS, result=[" + obj + ']');
            }
        } else {
            sb.append("PENDING, delegate=[" + dS6rMk + ']');
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        Object obj = this.AAWjF6fH.get(j, timeUnit);
        if (obj instanceof RIfHI8DX) {
            throw new CancellationException().initCause(((RIfHI8DX) obj).f6rOkeW);
        }
        return obj;
    }
}
