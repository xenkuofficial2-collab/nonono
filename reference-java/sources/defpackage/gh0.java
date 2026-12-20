package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class gh0 {
    public static gh0 QVd7WzeM;
    public ly ADIKda;
    public yd0 ezDzCv6;
    public yd0 f6rOkeW;
    public yd0 whjgU;
    public final Object ul9uLJUM = new Object();
    public boolean UgSSdblux = false;
    public boolean HFMOOd6dn = false;
    public final Object pCMOplmOO = new Object();
    public final vyN3r6 AAWjF6fH = new vyN3r6(new ArrayList());
    public final ArrayList l844Z = new ArrayList();

    static {
        new HashSet(Arrays.asList(PIWWIs.APP_OPEN_AD, PIWWIs.INTERSTITIAL, PIWWIs.REWARDED));
    }

    public static Graphics_eUIIUBuip f6rOkeW(List list) {
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        while (true) {
            int i = 26;
            if (!it.hasNext()) {
                return new Graphics_eUIIUBuip(i);
            }
            hashMap.put(((uh) it.next()).ADIKda, new QU1NFV(26));
        }
    }

    public static gh0 ul9uLJUM() {
        gh0 gh0Var;
        synchronized (gh0.class) {
            try {
                if (QVd7WzeM == null) {
                    QVd7WzeM = new gh0();
                }
                gh0Var = QVd7WzeM;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gh0Var;
    }

    public final void ezDzCv6() {
        ly lyVar = this.ADIKda;
        if (lyVar == null) {
            return;
        }
        try {
            lyVar.whjgU();
            this.ADIKda.ybHySMqe(new Pb4JcqXq(null), null);
        } catch (RemoteException unused) {
            s90.AAWjF6fH(5);
        }
    }

    public final rqIh4a2 l844Z() {
        synchronized (this.pCMOplmOO) {
            byte Ads_b = 0;
            GLRender_Nah0nt.O6GpiiET("MobileAds.initialize() must be called prior to getting initialization status.", this.ADIKda != null);
            ly lyVar = this.ADIKda;
            int i = 19;
            if (lyVar == null) {
                return new MLInfer_cn(i, Ads_b);
            }
            try {
                return f6rOkeW(lyVar.LyrUgTu());
            } catch (RemoteException unused) {
                s90.ul9uLJUM("Unable to get Initialization status.");
                return new MLInfer_cn(i, Ads_b);
            }
        }
    }

    public final void whjgU(Context context) {
        if (this.ADIKda == null) {
            this.ADIKda = (ly) new Ads_z(Ads_k3.HFMOOd6dn.whjgU, context).ul9uLJUM(context, false);
        }
    }
}
