package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.D0BRswPjp;
import defpackage.KZiv2iC9;
import defpackage.Pb4JcqXq;
import defpackage.Vrbos;
import defpackage.k3;
import defpackage.nj;
import defpackage.qY5ToOl;
import defpackage.ql;
import defpackage.t1;
import defpackage.yKA2A;
import defpackage.z3SpmYI;

/* loaded from: classes.dex */
public class OfflineNotificationPoster extends Worker {
    public final ql LyrUgTu;

    public OfflineNotificationPoster(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        t1 t1Var = k3.HFMOOd6dn.whjgU;
        nj njVar = new nj();
        t1Var.getClass();
        this.LyrUgTu = (ql) new D0BRswPjp(t1Var, context, njVar).ul9uLJUM(context, false);
    }

    @Override // androidx.work.Worker
    public final Vrbos doWork() {
        try {
            this.LyrUgTu.tbvUv(new Pb4JcqXq(getApplicationContext()), new yKA2A(getInputData().whjgU("uri"), getInputData().whjgU("gws_query_id"), getInputData().whjgU("image_url")));
            return new qY5ToOl(z3SpmYI.whjgU);
        } catch (RemoteException unused) {
            return new KZiv2iC9();
        }
    }
}
