package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import defpackage.D0BRswPjp;
import defpackage.k3;
import defpackage.nj;
import defpackage.ql;
import defpackage.s90;
import defpackage.t1;

/* loaded from: classes.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            t1 t1Var = k3.HFMOOd6dn.whjgU;
            nj njVar = new nj();
            t1Var.getClass();
            ((ql) new D0BRswPjp(t1Var, this, njVar).ul9uLJUM(this, false)).krCyMP(intent);
        } catch (RemoteException e) {
            s90.ul9uLJUM("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }
}
