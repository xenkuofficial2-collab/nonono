package defpackage;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class cj0 implements rk0 {
    public final da0 HFMOOd6dn;
    public final long UgSSdblux;
    public final W5H5um5N ezDzCv6;
    public final rk0 l844Z;
    public final Executor ul9uLJUM;
    public final AtomicReference f6rOkeW = new AtomicReference();
    public final AtomicReference whjgU = new AtomicReference(Boolean.FALSE);

    public cj0(rk0 rk0Var, long j, W5H5um5N w5H5um5N, jq jqVar, da0 da0Var) {
        this.ezDzCv6 = w5H5um5N;
        this.l844Z = rk0Var;
        this.UgSSdblux = j;
        this.ul9uLJUM = jqVar;
        this.HFMOOd6dn = da0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
    
        if (r3 < android.os.SystemClock.elapsedRealtime()) goto L8;
     */
    @Override // defpackage.rk0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h2YQEP f6rOkeW() {
        aj0 aj0Var;
        qc qcVar = PoseTrack_tc.EKl9N;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.zx489t)).booleanValue() && !((Boolean) this.whjgU.getAndSet(Boolean.TRUE)).booleanValue()) {
                iq iqVar = kq.ul9uLJUM;
                bj0 bj0Var = new bj0(this, 1);
                long j = this.UgSSdblux;
                iqVar.scheduleWithFixedDelay(bj0Var, j, j, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    AtomicReference atomicReference = this.f6rOkeW;
                    aj0 aj0Var2 = (aj0) atomicReference.get();
                    if (aj0Var2 == null) {
                        h2YQEP f6rOkeW = this.l844Z.f6rOkeW();
                        atomicReference.set(new aj0(f6rOkeW, this.UgSSdblux, this.ezDzCv6));
                        return f6rOkeW;
                    }
                    if (!((Boolean) this.whjgU.get()).booleanValue()) {
                        W5H5um5N w5H5um5N = aj0Var2.ezDzCv6;
                        long j2 = aj0Var2.whjgU;
                        w5H5um5N.getClass();
                        if (j2 < SystemClock.elapsedRealtime()) {
                            h2YQEP h2yqep = aj0Var2.f6rOkeW;
                            rk0 rk0Var = this.l844Z;
                            aj0 aj0Var3 = new aj0(rk0Var.f6rOkeW(), this.UgSSdblux, this.ezDzCv6);
                            this.f6rOkeW.set(aj0Var3);
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.j2qnGGAf)).booleanValue()) {
                                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.RAhG6CWS4)).booleanValue()) {
                                    Analytics_xm f6rOkeW2 = this.HFMOOd6dn.f6rOkeW();
                                    f6rOkeW2.kYyJL6z("action", "scs");
                                    f6rOkeW2.kYyJL6z("sid", String.valueOf(rk0Var.ul9uLJUM()));
                                    f6rOkeW2.nccOKIk2y();
                                }
                                return h2yqep;
                            }
                            aj0Var = aj0Var3;
                        }
                    }
                    aj0Var = aj0Var2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            AtomicReference atomicReference2 = this.f6rOkeW;
            aj0Var = (aj0) atomicReference2.get();
            if (aj0Var != null) {
                W5H5um5N w5H5um5N2 = aj0Var.ezDzCv6;
                long j3 = aj0Var.whjgU;
                w5H5um5N2.getClass();
            }
            rk0 rk0Var2 = this.l844Z;
            aj0 aj0Var4 = new aj0(rk0Var2.f6rOkeW(), this.UgSSdblux, this.ezDzCv6);
            atomicReference2.set(aj0Var4);
            aj0Var = aj0Var4;
        }
        return aj0Var.f6rOkeW;
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        return this.l844Z.ul9uLJUM();
    }
}
