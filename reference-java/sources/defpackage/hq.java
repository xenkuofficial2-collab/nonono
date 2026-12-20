package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class hq {
    public Context ezDzCv6;
    public jq f6rOkeW;
    public da0 whjgU;
    public final AtomicBoolean ul9uLJUM = new AtomicBoolean(false);
    public final AtomicBoolean l844Z = new AtomicBoolean(false);
    public long UgSSdblux = -1;
    public long HFMOOd6dn = -1;

    public final void f6rOkeW(jq jqVar, da0 da0Var, Context context) {
        if (this.ul9uLJUM.getAndSet(true)) {
            return;
        }
        this.f6rOkeW = jqVar;
        this.whjgU = da0Var;
        qc qcVar = PoseTrack_tc.CzTLs;
        g5 g5Var = g5.l844Z;
        this.UgSSdblux = ((Long) g5Var.ezDzCv6.f6rOkeW(qcVar)).longValue();
        this.HFMOOd6dn = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.yRmmncVe)).longValue();
        this.ezDzCv6 = context;
    }
}
