package com.google.android.gms.ads;

import android.os.RemoteException;
import defpackage.Nah0nt;
import defpackage.gh0;
import defpackage.ly;
import defpackage.s90;
import defpackage.yd0;

/* loaded from: classes.dex */
public class MobileAds {
    private static void setPlugin(String str) {
        gh0 ul9uLJUM = gh0.ul9uLJUM();
        synchronized (ul9uLJUM.pCMOplmOO) {
            Nah0nt.O6GpiiET("MobileAds.initialize() must be called prior to setting the plugin.", ul9uLJUM.ADIKda != null);
            ly lyVar = ul9uLJUM.ADIKda;
            if (lyVar == null) {
                return;
            }
            try {
                lyVar.w1oFEcp8(str);
            } catch (RemoteException unused) {
                s90.l844Z();
            }
        }
    }

    private static void stop() {
        gh0 ul9uLJUM = gh0.ul9uLJUM();
        synchronized (ul9uLJUM.ul9uLJUM) {
            ul9uLJUM.HFMOOd6dn = false;
            ul9uLJUM.UgSSdblux = false;
            ul9uLJUM.l844Z.clear();
        }
        synchronized (ul9uLJUM.pCMOplmOO) {
            try {
                ly lyVar = ul9uLJUM.ADIKda;
                if (lyVar != null) {
                    lyVar.UhKhm3qDn();
                }
            } catch (RemoteException unused) {
                s90.l844Z();
            }
            ul9uLJUM.ADIKda = null;
            yd0 yd0Var = ul9uLJUM.f6rOkeW;
            if (yd0Var != null) {
                yd0Var.ETXmI();
                ul9uLJUM.f6rOkeW = null;
            }
            yd0 yd0Var2 = ul9uLJUM.whjgU;
            if (yd0Var2 != null) {
                yd0Var2.ETXmI();
                ul9uLJUM.whjgU = null;
            }
            yd0 yd0Var3 = ul9uLJUM.ezDzCv6;
            if (yd0Var3 != null) {
                yd0Var3.ETXmI();
                ul9uLJUM.ezDzCv6 = null;
            }
        }
    }
}
