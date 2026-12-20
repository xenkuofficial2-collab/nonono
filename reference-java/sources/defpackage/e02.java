package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class e02 {
    public static HandlerThread ADIKda;
    public static final Object HFMOOd6dn = new Object();
    public static e02 pCMOplmOO;
    public final long UgSSdblux;
    public volatile PtZjJ ezDzCv6;
    public final HashMap f6rOkeW = new HashMap();
    public final long l844Z;
    public final UI_ld9AgrP2i ul9uLJUM;
    public final Context whjgU;

    public e02(Context context, Looper looper) {
        ac0 ac0Var = new ac0(2, this);
        this.whjgU = context.getApplicationContext();
        PtZjJ ptZjJ = new PtZjJ(looper, ac0Var, 2);
        Looper.getMainLooper();
        this.ezDzCv6 = ptZjJ;
        this.ul9uLJUM = UI_ld9AgrP2i.ADIKda();
        this.l844Z = 5000L;
        this.UgSSdblux = 300000L;
    }

    public static e02 f6rOkeW(Context context) {
        synchronized (HFMOOd6dn) {
            try {
                if (pCMOplmOO == null) {
                    pCMOplmOO = new e02(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pCMOplmOO;
    }

    public final void ezDzCv6(String str, ServiceConnection serviceConnection, boolean Ads_z) {
        ay1 ay1Var = new ay1(str, Ads_z);
        GLRender_Nah0nt.rGxYDgGQl(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f6rOkeW;
        synchronized (hashMap) {
            try {
                az1 az1Var = (az1) hashMap.get(ay1Var);
                if (az1Var == null) {
                    String ay1Var2 = ay1Var.toString();
                    StringBuilder sb = new StringBuilder(ay1Var2.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(ay1Var2);
                    throw new IllegalStateException(sb.toString());
                }
                if (!az1Var.f6rOkeW.containsKey(serviceConnection)) {
                    String ay1Var3 = ay1Var.toString();
                    StringBuilder sb2 = new StringBuilder(ay1Var3.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(ay1Var3);
                    throw new IllegalStateException(sb2.toString());
                }
                az1Var.f6rOkeW.remove(serviceConnection);
                if (az1Var.f6rOkeW.isEmpty()) {
                    this.ezDzCv6.sendMessageDelayed(this.ezDzCv6.obtainMessage(0, ay1Var), this.l844Z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final NmSZyOoG whjgU(ay1 ay1Var, j90 j90Var, String str, Executor executor) {
        NmSZyOoG nmSZyOoG;
        HashMap hashMap = this.f6rOkeW;
        synchronized (hashMap) {
            try {
                az1 az1Var = (az1) hashMap.get(ay1Var);
                if (executor == null) {
                    executor = null;
                }
                if (az1Var == null) {
                    az1Var = new az1(this, ay1Var);
                    az1Var.f6rOkeW.put(j90Var, j90Var);
                    nmSZyOoG = az1Var.f6rOkeW(str, executor);
                    hashMap.put(ay1Var, az1Var);
                } else {
                    this.ezDzCv6.removeMessages(0, ay1Var);
                    if (az1Var.f6rOkeW.containsKey(j90Var)) {
                        String ay1Var2 = ay1Var.toString();
                        StringBuilder sb = new StringBuilder(ay1Var2.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(ay1Var2);
                        throw new IllegalStateException(sb.toString());
                    }
                    az1Var.f6rOkeW.put(j90Var, j90Var);
                    int i = az1Var.whjgU;
                    if (i == 1) {
                        j90Var.onServiceConnected(az1Var.UgSSdblux, az1Var.ul9uLJUM);
                    } else if (i == 2) {
                        nmSZyOoG = az1Var.f6rOkeW(str, executor);
                    }
                    nmSZyOoG = null;
                }
                if (az1Var.ezDzCv6) {
                    return NmSZyOoG.LyrUgTu;
                }
                if (nmSZyOoG == null) {
                    nmSZyOoG = new NmSZyOoG(-1, null, null);
                }
                return nmSZyOoG;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
