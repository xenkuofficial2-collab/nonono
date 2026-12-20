package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class rq0 {
    public final ku HFMOOd6dn;
    public final lp0 UgSSdblux;
    public final i81 ezDzCv6;
    public final Context f6rOkeW;
    public final pq0 l844Z;
    public final Net_w32 ul9uLJUM;
    public final Executor whjgU;

    public rq0(Context context, jq jqVar, i81 i81Var, Net_w32 w32Var, pq0 pq0Var, lp0 lp0Var, ku kuVar) {
        this.f6rOkeW = context;
        this.whjgU = jqVar;
        this.ezDzCv6 = i81Var;
        this.ul9uLJUM = w32Var;
        this.l844Z = pq0Var;
        this.UgSSdblux = lp0Var;
        this.HFMOOd6dn = kuVar;
    }

    public final void f6rOkeW(List list, zk zkVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            whjgU((String) it.next(), zkVar, null, null);
        }
    }

    public final void whjgU(String str, zk zkVar, kp0 kp0Var, h20 h20Var) {
        h2YQEP whjgU;
        hp0 hp0Var = null;
        if (lp0.f6rOkeW() && ((Boolean) vd.ul9uLJUM.udFZ2CUi()).booleanValue()) {
            hp0Var = hp0.pCMOplmOO(this.f6rOkeW, 14);
            hp0Var.f6rOkeW();
        }
        hp0 hp0Var2 = hp0Var;
        if (zkVar != null) {
            whjgU = new Graphics_VfGLH9F((xx1) zkVar.AAWjF6fH, this.ul9uLJUM, this.ezDzCv6, this.l844Z, this.HFMOOd6dn, 18).rj2oTU(str);
        } else {
            whjgU = this.ezDzCv6.whjgU(new Billing_n5(this, 12, str));
        }
        whjgU.l844Z(new Ads_z71(whjgU, 0, new UI_ktUO5n5xH(this, hp0Var2, kp0Var, h20Var, false, 20)), this.whjgU);
    }
}
