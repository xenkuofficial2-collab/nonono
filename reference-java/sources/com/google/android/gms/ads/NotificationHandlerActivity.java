package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import defpackage.D0BRswPjp;
import defpackage.k3;
import defpackage.nj;
import defpackage.ql;
import defpackage.s90;
import defpackage.t1;

/* loaded from: classes.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            t1 t1Var = k3.HFMOOd6dn.whjgU;
            nj njVar = new nj();
            t1Var.getClass();
            ql qlVar = (ql) new D0BRswPjp(t1Var, this, njVar).ul9uLJUM(this, false);
            if (qlVar == null) {
                s90.ul9uLJUM("OfflineUtils is null");
            } else {
                qlVar.krCyMP(getIntent());
            }
        } catch (RemoteException e) {
            s90.ul9uLJUM("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}
