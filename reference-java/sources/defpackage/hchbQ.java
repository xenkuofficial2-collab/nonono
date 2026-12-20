package defpackage;

import android.content.Context;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class hchbQ {
    public final Context f6rOkeW;
    public final tg whjgU;

    public hchbQ(Context context, String str) {
        GLRender_Nah0nt.rGxYDgGQl(context, "context cannot be null");
        t1 t1Var = Ads_k3.HFMOOd6dn.whjgU;
        Ads_nj njVar = new Ads_nj();
        t1Var.getClass();
        tg tgVar = (tg) new Ads_yGB3nuMOh(t1Var, context, str, njVar).ul9uLJUM(context, false);
        this.f6rOkeW = context;
        this.whjgU = tgVar;
    }

    public final dzCorlQ5 f6rOkeW() {
        Context context = this.f6rOkeW;
        try {
            return new dzCorlQ5(context, this.whjgU.whjgU());
        } catch (RemoteException unused) {
            s90.l844Z();
            return new dzCorlQ5(context, new uk0(new fl0()));
        }
    }

    public final void whjgU(yI89mjw yi89mjw) {
        try {
            tg tgVar = this.whjgU;
            boolean Ads_z = yi89mjw.f6rOkeW;
            boolean z2 = yi89mjw.ezDzCv6;
            int i = yi89mjw.ul9uLJUM;
            eSe10M ese10m = yi89mjw.l844Z;
            tgVar.kpJ6UDC(new ye(4, Ads_z, -1, z2, i, ese10m != null ? new mr0(ese10m) : null, yi89mjw.UgSSdblux, yi89mjw.whjgU, yi89mjw.pCMOplmOO, yi89mjw.HFMOOd6dn, yi89mjw.ADIKda - 1));
        } catch (RemoteException unused) {
            s90.AAWjF6fH(5);
        }
    }
}
