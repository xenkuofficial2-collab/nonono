package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class yo {
    public final xo ezDzCv6;
    public final jo f6rOkeW;
    public final long ul9uLJUM = System.currentTimeMillis();
    public final Context whjgU;

    public yo(Context context, String str) {
        new AtomicLong();
        this.whjgU = context.getApplicationContext();
        t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
        Ads_nj njVar = new Ads_nj();
        t1Var.getClass();
        this.f6rOkeW = (jo) new Ads_cNgyf2(t1Var, context, str, njVar).ul9uLJUM(context, false);
        this.ezDzCv6 = new xo();
    }

    public static void f6rOkeW(Context context, String str, EOjDpU eOjDpU, ub0 ub0Var) {
        GLRender_Nah0nt.rGxYDgGQl(context, "Context cannot be null.");
        GLRender_Nah0nt.rGxYDgGQl(str, "AdUnitId cannot be null.");
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) yd.QVd7WzeM.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                o4.whjgU.execute(new UI_Ym8an(context, str, eOjDpU, ub0Var, 5));
                return;
            }
        }
        new yo(context, str).whjgU(eOjDpU.f6rOkeW, ub0Var);
    }

    public final void whjgU(nc0 nc0Var, ub0 ub0Var) {
        try {
            jo joVar = this.f6rOkeW;
            if (joVar != null) {
                nc0Var.yzolvGg = this.ul9uLJUM;
                joVar.iWnsRg(as1.VqSO4Lt(this.whjgU, nc0Var), new uo(ub0Var, this, 1));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
