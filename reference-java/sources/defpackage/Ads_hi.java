package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class Ads_hi extends u0UCnMtVZ {
    public final mi ezDzCv6;
    public final Context f6rOkeW;
    public final long ul9uLJUM;
    public final as1 whjgU;

    public Ads_hi(Context context, String str) {
        Ads_nj njVar = new Ads_nj();
        this.ul9uLJUM = System.currentTimeMillis();
        new AtomicLong();
        this.f6rOkeW = context;
        new AtomicReference(str);
        this.whjgU = as1.rj2oTU;
        t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
        c12 c12Var = new c12();
        t1Var.getClass();
        this.ezDzCv6 = (mi) new Ads_kn0D4CL(t1Var, context, c12Var, str, njVar).ul9uLJUM(context, false);
    }

    public final void ezDzCv6(nc0 nc0Var, Timeline_lw0 lw0Var) {
        try {
            mi miVar = this.ezDzCv6;
            if (miVar != null) {
                nc0Var.yzolvGg = this.ul9uLJUM;
                as1 as1Var = this.whjgU;
                Context context = this.f6rOkeW;
                as1Var.getClass();
                miVar.vw9q9qHLp(as1.VqSO4Lt(context, nc0Var), new a51(lw0Var, this));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            lw0Var.VIhQS3(new O2U4fKawy(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }

    @Override // defpackage.u0UCnMtVZ
    public final void whjgU(Activity activity) {
        if (activity == null) {
            s90.HFMOOd6dn("The activity for show Net_is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            mi miVar = this.ezDzCv6;
            if (miVar != null) {
                miVar.oths3(new Pb4JcqXq(activity));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
