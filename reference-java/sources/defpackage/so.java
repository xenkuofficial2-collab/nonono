package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class so {
    public final xo ezDzCv6;
    public final jo f6rOkeW;
    public final long ul9uLJUM;
    public final Context whjgU;

    public so(Context context, String str) {
        t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
        Ads_nj njVar = new Ads_nj();
        t1Var.getClass();
        jo joVar = (jo) new Ads_cNgyf2(t1Var, context, str, njVar).ul9uLJUM(context, false);
        this.ul9uLJUM = System.currentTimeMillis();
        new AtomicLong();
        this.whjgU = context.getApplicationContext();
        new AtomicReference(str);
        this.f6rOkeW = joVar;
        this.ezDzCv6 = new xo();
    }

    public static void f6rOkeW(Context context, String str, EOjDpU eOjDpU, JeXLXLO jeXLXLO) {
        GLRender_Nah0nt.rGxYDgGQl(context, "Context cannot be null.");
        GLRender_Nah0nt.rGxYDgGQl(str, "AdUnitId cannot be null.");
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) yd.QVd7WzeM.udFZ2CUi()).booleanValue()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue()) {
                o4.whjgU.execute(new UI_Ym8an(context, str, eOjDpU, jeXLXLO, 7));
                return;
            }
        }
        s90.ezDzCv6("Loading on UI thread");
        new so(context, str).ezDzCv6(eOjDpU.f6rOkeW, jeXLXLO);
    }

    public final void ezDzCv6(nc0 nc0Var, JeXLXLO jeXLXLO) {
        try {
            jo joVar = this.f6rOkeW;
            if (joVar != null) {
                nc0Var.yzolvGg = this.ul9uLJUM;
                joVar.OJjKHmD(as1.VqSO4Lt(this.whjgU, nc0Var), new uo(jeXLXLO, this, 0));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    public final void whjgU(Activity activity, ioOCTPw iooctpw) {
        xo xoVar = this.ezDzCv6;
        xoVar.AAWjF6fH = iooctpw;
        if (activity == null) {
            s90.HFMOOd6dn("The activity for show Net_is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            jo joVar = this.f6rOkeW;
            if (joVar != null) {
                joVar.WEXH8(xoVar);
                joVar.P4R6v(new Pb4JcqXq(activity));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
