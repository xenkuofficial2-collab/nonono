package defpackage;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public final class UI_a11 implements UI_u01, xw0 {
    public final Context f6rOkeW;
    public final ExecutorService whjgU;
    public NetworkCapabilities ezDzCv6 = null;
    public Network ul9uLJUM = null;

    public UI_a11(Context context, ExecutorService executorService) {
        this.f6rOkeW = context;
        this.whjgU = executorService;
    }

    @Override // defpackage.UI_u01
    public final void ezDzCv6(HashMap hashMap) {
        NetworkCapabilities networkCapabilities;
        long j;
        synchronized (this) {
            networkCapabilities = this.ezDzCv6;
        }
        hashMap.put("ntc", networkCapabilities);
        synchronized (this) {
            try {
                NetworkCapabilities networkCapabilities2 = this.ezDzCv6;
                if (networkCapabilities2 != null) {
                    if (networkCapabilities2.hasTransport(4)) {
                        j = 2;
                    } else if (this.ezDzCv6.hasTransport(1)) {
                        j = 1;
                    } else if (this.ezDzCv6.hasTransport(0)) {
                        j = 0;
                    }
                }
                j = -1;
            } finally {
            }
        }
        hashMap.put("nt", Long.valueOf(j));
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        o81 o81Var = new o81(Executors.callable(new Net_rs0(7, this), null));
        this.whjgU.execute(o81Var);
        return o81Var;
    }

    @Override // defpackage.UI_u01
    public final void ul9uLJUM(HashMap hashMap, Context context, View view) {
    }

    @Override // defpackage.UI_u01
    public final void whjgU(HashMap hashMap) {
    }
}
