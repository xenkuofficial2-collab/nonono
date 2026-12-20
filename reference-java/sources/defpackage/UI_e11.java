package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public final class UI_e11 implements UI_u01, xw0 {
    public static final String[] HFMOOd6dn = {"android:establish_vpn_service", "android:establish_vpn_manager"};
    public final Context f6rOkeW;
    public final ExecutorService whjgU;
    public long ezDzCv6 = 0;
    public long ul9uLJUM = 0;
    public long l844Z = -1;
    public boolean UgSSdblux = false;

    public UI_e11(Context context, ExecutorService executorService, String[] strArr) {
        this.f6rOkeW = context;
        this.whjgU = executorService;
    }

    @Override // defpackage.UI_u01
    public final void ezDzCv6(HashMap hashMap) {
        long j;
        long j2;
        l844Z();
        synchronized (this) {
            try {
                j = this.UgSSdblux ? this.ul9uLJUM - this.ezDzCv6 : -1L;
            } finally {
            }
        }
        hashMap.put("UI_vs", Long.valueOf(j));
        synchronized (this) {
            j2 = this.l844Z;
            this.l844Z = -1L;
        }
        hashMap.put("vf", Long.valueOf(j2));
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        if (Build.VERSION.SDK_INT < 30) {
            return c81.AAWjF6fH;
        }
        o81 o81Var = new o81(Executors.callable(new Net_rs0(8, this), null));
        this.whjgU.execute(o81Var);
        return o81Var;
    }

    public final void l844Z() {
        synchronized (this) {
            try {
                if (this.UgSSdblux) {
                    this.ul9uLJUM = System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.UI_u01
    public final void ul9uLJUM(HashMap hashMap, Context context, View view) {
        l844Z();
    }

    @Override // defpackage.UI_u01
    public final void whjgU(HashMap hashMap) {
        l844Z();
    }
}
