package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class az1 implements ServiceConnection {
    public final /* synthetic */ e02 HFMOOd6dn;
    public ComponentName UgSSdblux;
    public boolean ezDzCv6;
    public final ay1 l844Z;
    public IBinder ul9uLJUM;
    public final HashMap f6rOkeW = new HashMap();
    public int whjgU = 2;

    public az1(e02 e02Var, ay1 ay1Var) {
        this.HFMOOd6dn = e02Var;
        this.l844Z = ay1Var;
    }

    public final NmSZyOoG f6rOkeW(String str, Executor executor) {
        try {
            Intent f6rOkeW = oUL1txuP.f6rOkeW(this.HFMOOd6dn.whjgU, this.l844Z);
            this.whjgU = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(sl.f6rOkeW(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                e02 e02Var = this.HFMOOd6dn;
                UI_ld9AgrP2i ld9agrp2i = e02Var.ul9uLJUM;
                Context context = e02Var.whjgU;
                ay1 ay1Var = this.l844Z;
                boolean v1apS = ld9agrp2i.v1apS(context, str, f6rOkeW, this, 4225, executor);
                this.ezDzCv6 = v1apS;
                if (v1apS) {
                    e02Var.ezDzCv6.sendMessageDelayed(e02Var.ezDzCv6.obtainMessage(1, ay1Var), e02Var.UgSSdblux);
                    NmSZyOoG nmSZyOoG = NmSZyOoG.LyrUgTu;
                    StrictMode.setVmPolicy(vmPolicy);
                    return nmSZyOoG;
                }
                this.whjgU = 2;
                try {
                    e02Var.ul9uLJUM.wZgCypW(e02Var.whjgU, this);
                } catch (IllegalArgumentException unused) {
                }
                NmSZyOoG nmSZyOoG2 = new NmSZyOoG(16, null, null);
                StrictMode.setVmPolicy(vmPolicy);
                return nmSZyOoG2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(vmPolicy);
                throw th;
            }
        } catch (lpwnUoA8 e) {
            return e.ADIKda;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        e02 e02Var = this.HFMOOd6dn;
        synchronized (e02Var.f6rOkeW) {
            try {
                e02Var.ezDzCv6.removeMessages(1, this.l844Z);
                this.ul9uLJUM = iBinder;
                this.UgSSdblux = componentName;
                Iterator it = this.f6rOkeW.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.whjgU = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        e02 e02Var = this.HFMOOd6dn;
        synchronized (e02Var.f6rOkeW) {
            try {
                e02Var.ezDzCv6.removeMessages(1, this.l844Z);
                this.ul9uLJUM = null;
                this.UgSSdblux = componentName;
                Iterator it = this.f6rOkeW.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.whjgU = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
