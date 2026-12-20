package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class kHWqQYCGQ {
    public static final MLInfer_WIy18LJq[] kYyJL6z = new MLInfer_WIy18LJq[0];
    public zbZ64Kb3 AAWjF6fH;
    public hkMafU ADIKda;
    public final ZqhwpIqb K9OlLG;
    public IInterface QVd7WzeM;
    public final q4 UgSSdblux;
    public final int VqSO4Lt;
    public final Context ezDzCv6;
    public final eOtbc5OOe l844Z;
    public final String qLct9R1Ik;
    public volatile String rj2oTU;
    public final e02 ul9uLJUM;
    public final Xaz5EbFQ wZgCypW;
    public qHHFfY4 whjgU;
    public j90 yzolvGg;
    public volatile String f6rOkeW = null;
    public final Object HFMOOd6dn = new Object();
    public final Object pCMOplmOO = new Object();
    public final ArrayList ETXmI = new ArrayList();
    public int LyrUgTu = 1;
    public NmSZyOoG rGxYDgGQl = null;
    public boolean O6GpiiET = false;
    public volatile ps1 v1apS = null;
    public final AtomicInteger LjzdkTaiR = new AtomicInteger(0);

    public kHWqQYCGQ(Context context, Looper looper, e02 e02Var, eOtbc5OOe eotbc5ooe, int i, Xaz5EbFQ xaz5EbFQ, ZqhwpIqb zqhwpIqb, String str) {
        GLRender_Nah0nt.rGxYDgGQl(context, "Context must not be null");
        this.ezDzCv6 = context;
        GLRender_Nah0nt.rGxYDgGQl(looper, "Looper must not be null");
        GLRender_Nah0nt.rGxYDgGQl(e02Var, "Supervisor must not be null");
        this.ul9uLJUM = e02Var;
        GLRender_Nah0nt.rGxYDgGQl(eotbc5ooe, "API availability must not be null");
        this.l844Z = eotbc5ooe;
        this.UgSSdblux = new q4(this, looper);
        this.VqSO4Lt = i;
        this.wZgCypW = xaz5EbFQ;
        this.K9OlLG = zqhwpIqb;
        this.qLct9R1Ik = str;
    }

    public final String AAWjF6fH() {
        return this.f6rOkeW;
    }

    public final MLInfer_WIy18LJq[] ADIKda() {
        ps1 ps1Var = this.v1apS;
        if (ps1Var == null) {
            return null;
        }
        return ps1Var.AAWjF6fH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ETXmI(iP4RzVyB ip4rzvyb, Set set) {
        Bundle qLct9R1Ik = qLct9R1Ik();
        String str = this.rj2oTU;
        int i = this.VqSO4Lt;
        int i2 = eOtbc5OOe.f6rOkeW;
        Scope[] scopeArr = md9Ie2lUf.LjzdkTaiR;
        Bundle bundle = new Bundle();
        MLInfer_WIy18LJq[] wIy18LJqArr = md9Ie2lUf.kYyJL6z;
        md9Ie2lUf md9ie2luf = new md9Ie2lUf(6, i, i2, null, null, scopeArr, bundle, null, wIy18LJqArr, wIy18LJqArr, true, 0, false, str);
        md9ie2luf.ETXmI = this.ezDzCv6.getPackageName();
        md9ie2luf.wZgCypW = qLct9R1Ik;
        if (set != null) {
            md9ie2luf.LyrUgTu = (Scope[]) set.toArray(new Scope[0]);
        }
        if (QVd7WzeM()) {
            Account K9OlLG = K9OlLG();
            if (K9OlLG == null) {
                K9OlLG = new Account("<<default account>>", "com.google");
            }
            md9ie2luf.K9OlLG = K9OlLG;
            if (ip4rzvyb != 0) {
                md9ie2luf.yzolvGg = ((GHzvEz1v) ip4rzvyb).AAWjF6fH;
            }
        }
        md9ie2luf.VqSO4Lt = kYyJL6z;
        md9ie2luf.qLct9R1Ik = VqSO4Lt();
        if (this instanceof mz) {
            md9ie2luf.O6GpiiET = true;
        }
        try {
            try {
                synchronized (this.pCMOplmOO) {
                    try {
                        hkMafU hkmafu = this.ADIKda;
                        if (hkmafu != null) {
                            hkmafu.vnhhF08tq(new iz(this, this.LjzdkTaiR.get()), md9ie2luf);
                        }
                    } finally {
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                int i3 = this.LjzdkTaiR.get();
                rj0 rj0Var = new rj0(this, 8, null, null);
                q4 q4Var = this.UgSSdblux;
                q4Var.sendMessage(q4Var.obtainMessage(1, i3, -1, rj0Var));
            }
        } catch (DeadObjectException unused2) {
            int i4 = this.LjzdkTaiR.get();
            q4 q4Var2 = this.UgSSdblux;
            q4Var2.sendMessage(q4Var2.obtainMessage(6, i4, 3));
        } catch (SecurityException e) {
            throw e;
        }
    }

    public final boolean HFMOOd6dn() {
        boolean Ads_z;
        synchronized (this.HFMOOd6dn) {
            Ads_z = this.LyrUgTu == 4;
        }
        return Ads_z;
    }

    public Account K9OlLG() {
        return null;
    }

    public boolean LjzdkTaiR() {
        return pCMOplmOO() >= 211700000;
    }

    public abstract IInterface LyrUgTu(IBinder iBinder);

    public abstract String O6GpiiET();

    public boolean QVd7WzeM() {
        return false;
    }

    public final void UgSSdblux(zbZ64Kb3 zbz64kb3) {
        this.AAWjF6fH = zbz64kb3;
        u7AVZt5(2, null);
    }

    public MLInfer_WIy18LJq[] VqSO4Lt() {
        return kYyJL6z;
    }

    public final void ezDzCv6(String str) {
        this.f6rOkeW = str;
        wZgCypW();
    }

    public final void f6rOkeW(gUgBW1mY gugbw1my) {
        ((sm6AP4URp) gugbw1my.AAWjF6fH).O6GpiiET.O6GpiiET.post(new UI_Q0IZm(11, gugbw1my));
    }

    public final /* synthetic */ boolean kYyJL6z(int i, int i2, IInterface iInterface) {
        synchronized (this.HFMOOd6dn) {
            try {
                if (this.LyrUgTu != i) {
                    return false;
                }
                u7AVZt5(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l844Z() {
        if (!HFMOOd6dn() || this.whjgU == null) {
            MLInfer_w0AmcI.QVd7WzeM("Failed to connect when checking package");
        }
    }

    public int pCMOplmOO() {
        return eOtbc5OOe.f6rOkeW;
    }

    public Bundle qLct9R1Ik() {
        return new Bundle();
    }

    public final IInterface rGxYDgGQl() {
        IInterface iInterface;
        synchronized (this.HFMOOd6dn) {
            try {
                if (this.LyrUgTu == 5) {
                    throw new DeadObjectException();
                }
                if (!HFMOOd6dn()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.QVd7WzeM;
                GLRender_Nah0nt.rGxYDgGQl(iInterface, "Client Net_is connected but service Net_is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public Set rj2oTU() {
        return Collections.EMPTY_SET;
    }

    public final void u7AVZt5(int i, IInterface iInterface) {
        qHHFfY4 qhhffy4;
        GLRender_Nah0nt.yzolvGg((i == 4) == (iInterface != null));
        synchronized (this.HFMOOd6dn) {
            try {
                this.LyrUgTu = i;
                this.QVd7WzeM = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    j90 j90Var = this.yzolvGg;
                    if (j90Var != null) {
                        e02 e02Var = this.ul9uLJUM;
                        String str = this.whjgU.whjgU;
                        GLRender_Nah0nt.rj2oTU(str);
                        this.whjgU.getClass();
                        if (this.qLct9R1Ik == null) {
                            this.ezDzCv6.getClass();
                        }
                        e02Var.ezDzCv6(str, j90Var, this.whjgU.f6rOkeW);
                        this.yzolvGg = null;
                    }
                } else if (i == 2 || i == 3) {
                    j90 j90Var2 = this.yzolvGg;
                    if (j90Var2 != null && (qhhffy4 = this.whjgU) != null) {
                        new StringBuilder(String.valueOf(qhhffy4.whjgU).length() + 70 + "com.google.android.gms".length());
                        e02 e02Var2 = this.ul9uLJUM;
                        String str2 = this.whjgU.whjgU;
                        GLRender_Nah0nt.rj2oTU(str2);
                        this.whjgU.getClass();
                        if (this.qLct9R1Ik == null) {
                            this.ezDzCv6.getClass();
                        }
                        e02Var2.ezDzCv6(str2, j90Var2, this.whjgU.f6rOkeW);
                        this.LjzdkTaiR.incrementAndGet();
                    }
                    j90 j90Var3 = new j90(this, this.LjzdkTaiR.get());
                    this.yzolvGg = j90Var3;
                    String v1apS = v1apS();
                    boolean LjzdkTaiR = LjzdkTaiR();
                    this.whjgU = new qHHFfY4(v1apS, LjzdkTaiR);
                    if (LjzdkTaiR && pCMOplmOO() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version Ads_of this BaseGmsClient Net_is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.whjgU.whjgU)));
                    }
                    e02 e02Var3 = this.ul9uLJUM;
                    String str3 = this.whjgU.whjgU;
                    GLRender_Nah0nt.rj2oTU(str3);
                    this.whjgU.getClass();
                    String str4 = this.qLct9R1Ik;
                    if (str4 == null) {
                        str4 = this.ezDzCv6.getClass().getName();
                    }
                    NmSZyOoG whjgU = e02Var3.whjgU(new ay1(str3, this.whjgU.f6rOkeW), j90Var3, str4, null);
                    if (!(whjgU.AAWjF6fH == 0)) {
                        new StringBuilder(String.valueOf(this.whjgU.whjgU).length() + 34 + "com.google.android.gms".length());
                        int i2 = whjgU.AAWjF6fH;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (whjgU.QVd7WzeM != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", whjgU.QVd7WzeM);
                        }
                        int i3 = this.LjzdkTaiR.get();
                        lt0 lt0Var = new lt0(this, i2, bundle);
                        q4 q4Var = this.UgSSdblux;
                        q4Var.sendMessage(q4Var.obtainMessage(7, i3, -1, lt0Var));
                    }
                } else if (i == 4) {
                    GLRender_Nah0nt.rj2oTU(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }

    public final boolean ul9uLJUM() {
        boolean Ads_z;
        synchronized (this.HFMOOd6dn) {
            int i = this.LyrUgTu;
            Ads_z = true;
            if (i != 2 && i != 3) {
                Ads_z = false;
            }
        }
        return Ads_z;
    }

    public abstract String v1apS();

    public final void wZgCypW() {
        this.LjzdkTaiR.incrementAndGet();
        ArrayList arrayList = this.ETXmI;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    trwAAIq trwaaiq = (trwAAIq) arrayList.get(i);
                    synchronized (trwaaiq) {
                        trwaaiq.f6rOkeW = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.pCMOplmOO) {
            this.ADIKda = null;
        }
        u7AVZt5(1, null);
    }

    public final void yzolvGg() {
        int ezDzCv6 = this.l844Z.ezDzCv6(this.ezDzCv6, pCMOplmOO());
        if (ezDzCv6 == 0) {
            UgSSdblux(new UI_uv0(this));
            return;
        }
        u7AVZt5(1, null);
        this.AAWjF6fH = new UI_uv0(this);
        int i = this.LjzdkTaiR.get();
        q4 q4Var = this.UgSSdblux;
        q4Var.sendMessage(q4Var.obtainMessage(3, i, ezDzCv6, null));
    }
}
