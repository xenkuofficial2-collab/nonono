package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public class Billing_rcvRrKq {
    public volatile il AAWjF6fH;
    public volatile lrnaTp ADIKda;
    public final Context HFMOOd6dn;
    public final EffectDef_b7 JDp16;
    public boolean K9OlLG;
    public boolean LjzdkTaiR;
    public boolean LyrUgTu;
    public boolean O6GpiiET;
    public boolean QVd7WzeM;
    public volatile NcFkgVSma UgSSdblux;
    public boolean VqSO4Lt;
    public ExecutorService YjE2wtb2;
    public ip efpUr;
    public final String ezDzCv6;
    public boolean kYyJL6z;
    public final boolean nccOKIk2y;
    public final Analytics_xm pCMOplmOO;
    public boolean qLct9R1Ik;
    public boolean rGxYDgGQl;
    public boolean rj2oTU;
    public final Graphics_gYOzq72AO u7AVZt5;
    public final String ul9uLJUM;
    public boolean v1apS;
    public final Long wDcZsq;
    public volatile cIa0MIvb wG8XtF;
    public boolean wZgCypW;
    public boolean yzolvGg;
    public final Object f6rOkeW = new Object();
    public volatile int whjgU = 0;
    public final Handler l844Z = new Handler(Looper.getMainLooper());
    public int ETXmI = 0;

    public Billing_rcvRrKq(Graphics_gYOzq72AO gyozq72ao, Context context, BillingSubscriptionManager zrEd35, ypkVH ypkvh) {
        int i = ip.QVd7WzeM;
        this.efpUr = ru.qLct9R1Ik;
        long nextLong = new Random().nextLong();
        this.wDcZsq = Long.valueOf(nextLong);
        this.JDp16 = h8.f6rOkeW;
        this.ezDzCv6 = "9.1.0";
        String yzolvGg = yzolvGg();
        this.ul9uLJUM = yzolvGg;
        this.HFMOOd6dn = context.getApplicationContext();
        mu1 nccOKIk2y = nu1.nccOKIk2y();
        nccOKIk2y.pCMOplmOO();
        if (yzolvGg != null) {
            nccOKIk2y.whjgU();
            nu1.u7AVZt5((nu1) nccOKIk2y.AAWjF6fH, yzolvGg);
        }
        nccOKIk2y.HFMOOd6dn(this.HFMOOd6dn.getPackageName());
        nccOKIk2y.whjgU();
        nu1.wDcZsq((nu1) nccOKIk2y.AAWjF6fH, nextLong);
        boolean Ads_z = ypkvh.ul9uLJUM;
        nccOKIk2y.whjgU();
        nu1.LjzdkTaiR((nu1) nccOKIk2y.AAWjF6fH, Ads_z);
        nccOKIk2y.ezDzCv6(Build.VERSION.SDK_INT);
        nccOKIk2y.UgSSdblux();
        VqSO4Lt(nccOKIk2y, context);
        try {
            nccOKIk2y.ul9uLJUM(this.HFMOOd6dn.getPackageManager().getPackageInfo(this.HFMOOd6dn.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
        this.pCMOplmOO = new Analytics_xm(this.HFMOOd6dn, (nu1) nccOKIk2y.f6rOkeW());
        if (zrEd35 == null) {
            int i2 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
        }
        this.UgSSdblux = new NcFkgVSma(this.HFMOOd6dn, zrEd35, this.pCMOplmOO);
        this.u7AVZt5 = gyozq72ao;
        this.HFMOOd6dn.getPackageName();
        this.nccOKIk2y = ypkvh.ul9uLJUM;
    }

    public static void K9OlLG(Billing_rcvRrKq rcvrrkq, int i) {
        if (i != 0) {
            rcvrrkq.efpUr(0);
            return;
        }
        synchronized (rcvrrkq.f6rOkeW) {
            try {
                if (rcvrrkq.whjgU == 3) {
                    return;
                }
                rcvrrkq.efpUr(2);
                NcFkgVSma ncFkgVSma = rcvrrkq.UgSSdblux != null ? rcvrrkq.UgSSdblux : null;
                if (ncFkgVSma != null) {
                    boolean Ads_z = rcvrrkq.O6GpiiET;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    ncFkgVSma.whjgU = Ads_z;
                    b62 b62Var = (b62) ncFkgVSma.UgSSdblux;
                    Context context = (Context) ncFkgVSma.ezDzCv6;
                    b62Var.f6rOkeW(context, intentFilter2);
                    boolean z2 = ncFkgVSma.whjgU;
                    b62 b62Var2 = (b62) ncFkgVSma.l844Z;
                    if (!z2) {
                        b62Var2.f6rOkeW(context, intentFilter);
                        return;
                    }
                    synchronized (b62Var2) {
                        try {
                            if (b62Var2.f6rOkeW) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(b62Var2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != b62Var2.whjgU ? 4 : 2);
                            } else {
                                context.registerReceiver(b62Var2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            b62Var2.f6rOkeW = true;
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    public static Future UgSSdblux(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future submit = executorService.submit(callable);
            handler.postDelayed(new Ads_z71(submit, 18, runnable), (long) (j * 0.95d));
            return submit;
        } catch (Exception unused) {
            Billing_xl.pCMOplmOO("BillingClient");
            return null;
        }
    }

    public static final void VqSO4Lt(mu1 mu1Var, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i = (int) (memoryInfo.totalMem / 1048576);
                mu1Var.whjgU();
                nu1.v1apS((nu1) mu1Var.AAWjF6fH, i);
                String str = Build.BRAND;
                mu1Var.whjgU();
                nu1.qLct9R1Ik((nu1) mu1Var.AAWjF6fH);
                String str2 = Build.MODEL;
                mu1Var.whjgU();
                nu1.O6GpiiET((nu1) mu1Var.AAWjF6fH);
                String str3 = Build.MANUFACTURER;
                mu1Var.whjgU();
                nu1.rGxYDgGQl((nu1) mu1Var.AAWjF6fH);
                String str4 = Build.FINGERPRINT;
                mu1Var.whjgU();
                nu1.rj2oTU((nu1) mu1Var.AAWjF6fH);
            }
        } catch (RuntimeException unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public static /* bridge */ /* synthetic */ void wZgCypW(Billing_rcvRrKq rcvrrkq, int i) {
        rcvrrkq.ETXmI = i;
        rcvrrkq.kYyJL6z = i >= 28;
        rcvrrkq.LjzdkTaiR = i >= 26;
        rcvrrkq.v1apS = i >= 24;
        rcvrrkq.O6GpiiET = i >= 21;
        rcvrrkq.rGxYDgGQl = i >= 20;
        rcvrrkq.rj2oTU = i >= 19;
        rcvrrkq.qLct9R1Ik = i >= 17;
        rcvrrkq.VqSO4Lt = i >= 16;
        rcvrrkq.K9OlLG = i >= 15;
        rcvrrkq.wZgCypW = i >= 14;
        rcvrrkq.LyrUgTu = i >= 9;
        rcvrrkq.yzolvGg = i >= 6;
    }

    public static String yzolvGg() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final BemFWjc AAWjF6fH() {
        int[] iArr = {0, 3};
        synchronized (this.f6rOkeW) {
            for (int i = 0; i < 2; i++) {
                if (this.whjgU == iArr[i]) {
                    return Billing_l20.AAWjF6fH;
                }
            }
            return Billing_l20.pCMOplmOO;
        }
    }

    public final BemFWjc ADIKda(int i) {
        Billing_xl.HFMOOd6dn("BillingClient", "Service connection Net_is valid. No need to re-initialize.");
        it1 VqSO4Lt = lt1.VqSO4Lt();
        VqSO4Lt.whjgU();
        lt1.K9OlLG((lt1) VqSO4Lt.AAWjF6fH, 6);
        bw1 K9OlLG = ew1.K9OlLG();
        K9OlLG.whjgU();
        ew1.O6GpiiET((ew1) K9OlLG.AAWjF6fH);
        K9OlLG.ezDzCv6(i > 0);
        K9OlLG.ul9uLJUM(i);
        VqSO4Lt.whjgU();
        lt1.O6GpiiET((lt1) VqSO4Lt.AAWjF6fH, (ew1) K9OlLG.f6rOkeW());
        u7AVZt5((lt1) VqSO4Lt.f6rOkeW());
        return Billing_l20.ADIKda;
    }

    public final void ETXmI() {
        if (TextUtils.isEmpty(null)) {
            this.HFMOOd6dn.getPackageName();
        }
    }

    public final Handler HFMOOd6dn() {
        return Looper.myLooper() == null ? this.l844Z : new Handler(Looper.myLooper());
    }

    public final boolean JDp16() {
        boolean Ads_z;
        synchronized (this.f6rOkeW) {
            try {
                Ads_z = false;
                if (this.whjgU == 2 && this.ADIKda != null && this.AAWjF6fH != null) {
                    Ads_z = true;
                }
            } finally {
            }
        }
        return Ads_z;
    }

    public final void LjzdkTaiR(int i, BemFWjc bemFWjc, String str, long j, boolean Ads_z) {
        try {
            int i2 = j00.f6rOkeW;
            try {
                this.pCMOplmOO.JDp16(j00.whjgU(i, 2, bemFWjc, str, vt1.BROADCAST_ACTION_UNSPECIFIED), this.ETXmI, j, Ads_z);
            } catch (Throwable unused) {
                Billing_xl.pCMOplmOO("BillingClient");
            }
        } catch (Throwable unused2) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final void LyrUgTu(UI_UCRH6ME ucrh6me, BemFWjc bemFWjc, int i, Exception exc) {
        Billing_xl.pCMOplmOO("BillingClient");
        O6GpiiET(i, 3, bemFWjc, j00.f6rOkeW(exc));
        ucrh6me.LjzdkTaiR(bemFWjc);
    }

    public final void O6GpiiET(int i, int i2, BemFWjc bemFWjc, String str) {
        try {
            int i3 = j00.f6rOkeW;
            kYyJL6z(j00.whjgU(i, i2, bemFWjc, str, vt1.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final i30 QVd7WzeM(int i) {
        if (!this.nccOKIk2y || JDp16()) {
            Billing_xl.HFMOOd6dn("BillingClient", "Already connected or not opted into auto reconnection.");
            return new s20(Billing_l20.ADIKda);
        }
        mz1 mz1Var = new mz1();
        mz1Var.ezDzCv6 = new j42();
        g32 g32Var = new g32(mz1Var);
        mz1Var.whjgU = g32Var;
        mz1Var.f6rOkeW = EffectDef_Vc02bE4.class;
        try {
            wG8XtF(new Analytics_xm(this, mz1Var, false, 18), i);
            mz1Var.f6rOkeW = "reconnectIfNeeded";
            return g32Var;
        } catch (Exception e) {
            g32Var.f6rOkeW(e);
            return g32Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void YjE2wtb2() {
        synchronized (this.f6rOkeW) {
            if (this.AAWjF6fH != null) {
                try {
                    try {
                        this.HFMOOd6dn.unbindService(this.AAWjF6fH);
                    } finally {
                        this.ADIKda = null;
                        this.AAWjF6fH = null;
                    }
                } catch (Throwable unused) {
                    Billing_xl.pCMOplmOO("BillingClient");
                    this.ADIKda = null;
                    this.AAWjF6fH = null;
                }
            }
        }
    }

    public final void efpUr(int i) {
        synchronized (this.f6rOkeW) {
            try {
                if (this.whjgU == 3) {
                    return;
                }
                int i2 = this.whjgU;
                Billing_xl.HFMOOd6dn("BillingClient", "Setting clientState from " + (i2 != 0 ? i2 != 1 ? i2 != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED") + " to " + (i != 0 ? i != 1 ? i != 2 ? "CLOSED" : "CONNECTED" : "CONNECTING" : "DISCONNECTED"));
                this.whjgU = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ezDzCv6(Ads_rg0 rg0Var, UI_ld9AgrP2i ld9agrp2i) {
        if (UgSSdblux(new UI_Vf3bI(6, this, ld9agrp2i, rg0Var), 30000L, new Graphics_d10(this, 20, ld9agrp2i), HFMOOd6dn(), l844Z()) == null) {
            BemFWjc AAWjF6fH = AAWjF6fH();
            rj2oTU(25, 7, AAWjF6fH);
            rk rkVar = km.AAWjF6fH;
            mr mrVar = mr.yzolvGg;
            AAWjF6fH.getClass();
            PoseTrack_fPHcPXCO fphcpxco = (PoseTrack_fPHcPXCO) ld9agrp2i.AAWjF6fH;
            if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                fphcpxco.resumeWith(new DataModel_yluye(AAWjF6fH, mrVar));
            }
        }
    }

    public void f6rOkeW(z81 z81Var, UI_UCRH6ME ucrh6me) {
        if (UgSSdblux(new UI_Vf3bI(3, this, ucrh6me, z81Var), 30000L, new Graphics_d10(this, 14, ucrh6me), HFMOOd6dn(), l844Z()) == null) {
            BemFWjc AAWjF6fH = AAWjF6fH();
            rj2oTU(25, 3, AAWjF6fH);
            ucrh6me.LjzdkTaiR(AAWjF6fH);
        }
    }

    public final void kYyJL6z(ft1 ft1Var) {
        try {
            Analytics_xm xmVar = this.pCMOplmOO;
            int i = this.ETXmI;
            xmVar.getClass();
            try {
                mu1 mu1Var = (mu1) ((nu1) xmVar.AAWjF6fH).ETXmI();
                mu1Var.whjgU();
                nu1.YjE2wtb2((nu1) mu1Var.AAWjF6fH, i);
                xmVar.AAWjF6fH = (nu1) mu1Var.f6rOkeW();
                xmVar.LyrUgTu(ft1Var);
            } catch (Throwable unused) {
                Billing_xl.pCMOplmOO("BillingLogger");
            }
        } catch (Throwable unused2) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final synchronized ExecutorService l844Z() {
        try {
            if (this.YjE2wtb2 == null) {
                this.YjE2wtb2 = Executors.newFixedThreadPool(Billing_xl.f6rOkeW, new t6(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.YjE2wtb2;
    }

    public final void nccOKIk2y(int i, int i2, BemFWjc bemFWjc) {
        try {
            int i3 = j00.f6rOkeW;
            ct1 ct1Var = (ct1) j00.whjgU(i, 6, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED).ETXmI();
            bw1 K9OlLG = ew1.K9OlLG();
            K9OlLG.ezDzCv6(i2 > 0);
            K9OlLG.ul9uLJUM(i2);
            ct1Var.ul9uLJUM(K9OlLG);
            kYyJL6z((ft1) ct1Var.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final WorkMgr_w0 pCMOplmOO(BemFWjc bemFWjc, int i, Exception exc) {
        Billing_xl.pCMOplmOO("BillingClient");
        O6GpiiET(i, 7, bemFWjc, j00.f6rOkeW(exc));
        return new WorkMgr_w0(bemFWjc.f6rOkeW, bemFWjc.ezDzCv6, new ArrayList(), new ArrayList());
    }

    public final MediaCodec_khwFzL qLct9R1Ik(BemFWjc bemFWjc, int i, Exception exc) {
        O6GpiiET(i, 9, bemFWjc, j00.f6rOkeW(exc));
        Billing_xl.pCMOplmOO("BillingClient");
        return new MediaCodec_khwFzL((Object) bemFWjc, (Object) null, false, 22);
    }

    public final void rDKpR1(BemFWjc bemFWjc) {
        if (Thread.interrupted()) {
            return;
        }
        this.l844Z.post(new Ads_z71(this, 15, bemFWjc));
    }

    public final void rGxYDgGQl(int i, BemFWjc bemFWjc, long j) {
        try {
            int i2 = j00.f6rOkeW;
            try {
                this.pCMOplmOO.u7AVZt5(j00.whjgU(i, 2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED), this.ETXmI, j);
            } catch (Throwable unused) {
                Billing_xl.pCMOplmOO("BillingClient");
            }
        } catch (Throwable unused2) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final void rj2oTU(int i, int i2, BemFWjc bemFWjc) {
        try {
            int i3 = j00.f6rOkeW;
            kYyJL6z(j00.whjgU(i, i2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final void u7AVZt5(lt1 lt1Var) {
        try {
            Analytics_xm xmVar = this.pCMOplmOO;
            int i = this.ETXmI;
            xmVar.getClass();
            try {
                mu1 mu1Var = (mu1) ((nu1) xmVar.AAWjF6fH).ETXmI();
                mu1Var.whjgU();
                nu1.YjE2wtb2((nu1) mu1Var.AAWjF6fH, i);
                nu1 nu1Var = (nu1) mu1Var.f6rOkeW();
                xmVar.AAWjF6fH = nu1Var;
                try {
                    xmVar.BeCsUfuE(lt1Var, nu1Var);
                } catch (Throwable unused) {
                    Billing_xl.pCMOplmOO("BillingLogger");
                }
            } catch (Throwable unused2) {
                Billing_xl.pCMOplmOO("BillingLogger");
            }
        } catch (Throwable unused3) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public void ul9uLJUM(Model3D_ts1 ts1Var) {
        wG8XtF(ts1Var, 0);
    }

    public final void v1apS(int i, BemFWjc bemFWjc, long j, boolean Ads_z) {
        try {
            int i2 = j00.f6rOkeW;
            try {
                this.pCMOplmOO.JDp16(j00.whjgU(i, 2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED), this.ETXmI, j, Ads_z);
            } catch (Throwable unused) {
                Billing_xl.pCMOplmOO("BillingClient");
            }
        } catch (Throwable unused2) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final boolean wDcZsq(long j) {
        long max;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        EffectDef_b7 b7Var = this.JDp16;
        if (b7Var == null) {
            Analytics_hLre3N.HFMOOd6dn("ticker");
            return false;
        }
        long rDKpR1 = b7Var.rDKpR1();
        int i = PoseTrack_RG1xsfDXV.ul9uLJUM;
        long j2 = j;
        for (int i2 = 1; i2 <= i; i2++) {
            try {
                max = Math.max(0L, j2);
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                Billing_xl.pCMOplmOO("BillingClient");
            }
            if (max <= 0) {
                int i3 = Billing_xl.f6rOkeW;
                Log.isLoggable("BillingClient", 5);
                return JDp16();
            }
            int i4 = ((BemFWjc) QVd7WzeM(i2).get(max, timeUnit)).f6rOkeW;
            if (i4 == 0) {
                Billing_xl.HFMOOd6dn("BillingClient", "Reconnection succeeded with result: " + i4);
                return JDp16();
            }
            int i5 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
            j2 = j - (((b7Var.rDKpR1() - rDKpR1) + 0) / 1000000);
            long pow = ((long) Math.pow(2.0d, i2 - 1)) * 1000;
            if (j2 < pow) {
                Log.isLoggable("BillingClient", 5);
                return JDp16();
            }
            if (i2 < i && pow > 0) {
                try {
                    Thread.sleep(pow);
                    j2 = j - (((b7Var.rDKpR1() - rDKpR1) + 0) / 1000000);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    Billing_xl.pCMOplmOO("BillingClient");
                }
            }
        }
        int i6 = Billing_xl.f6rOkeW;
        Log.isLoggable("BillingClient", 5);
        return JDp16();
    }

    public final void wG8XtF(cIa0MIvb cia0mivb, int i) {
        int i2;
        BemFWjc bemFWjc;
        BemFWjc bemFWjc2;
        synchronized (this.f6rOkeW) {
            try {
                if (JDp16()) {
                    bemFWjc = ADIKda(i);
                } else {
                    if (this.whjgU == 1) {
                        int i3 = Billing_xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        bemFWjc2 = Billing_l20.ul9uLJUM;
                        nccOKIk2y(37, i, bemFWjc2);
                    } else if (this.whjgU == 3) {
                        int i4 = Billing_xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        bemFWjc2 = Billing_l20.AAWjF6fH;
                        nccOKIk2y(38, i, bemFWjc2);
                    } else {
                        efpUr(1);
                        if (i == 0) {
                            this.wG8XtF = cia0mivb;
                            i = 0;
                        }
                        YjE2wtb2();
                        Billing_xl.HFMOOd6dn("BillingClient", "Starting in-app billing setup.");
                        this.AAWjF6fH = new il(this, cia0mivb, i);
                        il ilVar = this.AAWjF6fH;
                        synchronized (ilVar.l844Z.f6rOkeW) {
                            df dfVar = ilVar.whjgU;
                            dfVar.QVd7WzeM = 0L;
                            dfVar.AAWjF6fH = false;
                            dfVar.ezDzCv6();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> queryIntentServices = this.HFMOOd6dn.getPackageManager().queryIntentServices(intent, 0);
                        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                            i2 = 40;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    Log.isLoggable("BillingClient", 5);
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.ezDzCv6);
                                    synchronized (this.f6rOkeW) {
                                        try {
                                            if (this.whjgU == 2) {
                                                bemFWjc = ADIKda(i);
                                            } else if (this.whjgU != 1) {
                                                Log.isLoggable("BillingClient", 5);
                                                bemFWjc2 = Billing_l20.AAWjF6fH;
                                                nccOKIk2y(105, i, bemFWjc2);
                                            } else {
                                                il ilVar2 = this.AAWjF6fH;
                                                if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.HFMOOd6dn.bindService(intent2, ilVar2, 1) : this.HFMOOd6dn.bindService(intent2, 1, l844Z(), ilVar2)) {
                                                    Billing_xl.HFMOOd6dn("BillingClient", "Service was bonded successfully.");
                                                    bemFWjc = null;
                                                } else {
                                                    Log.isLoggable("BillingClient", 5);
                                                    i2 = 39;
                                                }
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                Log.isLoggable("BillingClient", 5);
                            }
                        }
                        efpUr(0);
                        Billing_xl.HFMOOd6dn("BillingClient", "Billing service unavailable on device.");
                        BemFWjc bemFWjc3 = Billing_l20.whjgU;
                        nccOKIk2y(i2, i, bemFWjc3);
                        bemFWjc = bemFWjc3;
                    }
                    bemFWjc = bemFWjc2;
                }
            } finally {
            }
        }
        if (bemFWjc != null) {
            cia0mivb.l844Z(bemFWjc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0710 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0321  */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v23, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [VuecU] */
    /* JADX WARN: Type inference failed for: r6v8, types: [VuecU] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BemFWjc whjgU(Activity activity, final dFMsijD dfmsijd) {
        Object obj;
        boolean Ads_z;
        String str;
        String str2;
        long j;
        boolean z2;
        String str3;
        BemFWjc bemFWjc;
        ?? UI_r6;
        BemFWjc bemFWjc2;
        BemFWjc f6rOkeW;
        long j2;
        boolean z3;
        Future UgSSdblux;
        boolean Ads_z4;
        long j3;
        boolean z5;
        long j4;
        boolean z6;
        long j5;
        Object obj2;
        int f6rOkeW2;
        int i;
        boolean z7;
        int i2;
        long j6;
        String str4;
        String str5;
        String str6;
        ArrayList arrayList;
        boolean z8;
        long nextLong = new Random().nextLong();
        if (this.UgSSdblux == null || ((BillingSubscriptionManager) this.UgSSdblux.ul9uLJUM) == null) {
            BemFWjc bemFWjc3 = Billing_l20.qLct9R1Ik;
            rGxYDgGQl(12, bemFWjc3, nextLong);
            return bemFWjc3;
        }
        long j7 = PoseTrack_RG1xsfDXV.whjgU;
        try {
            if (Build.VERSION.SDK_INT < 29) {
                j7 = 0;
            }
            int i3 = ((BemFWjc) QVd7WzeM(1).get(j7, TimeUnit.MILLISECONDS)).f6rOkeW;
            if (i3 == 0) {
                Billing_xl.HFMOOd6dn("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                int i4 = Billing_xl.f6rOkeW;
                Log.isLoggable("BillingClient", 5);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            Billing_xl.pCMOplmOO("BillingClient");
        }
        if (!JDp16()) {
            BemFWjc bemFWjc4 = Billing_l20.AAWjF6fH;
            rGxYDgGQl(2, bemFWjc4, nextLong);
            rDKpR1(bemFWjc4);
            return bemFWjc4;
        }
        Object obj3 = this.f6rOkeW;
        synchronized (obj3) {
            try {
                try {
                    if (this.AAWjF6fH != null) {
                        obj = obj3;
                        Ads_z = this.AAWjF6fH.ul9uLJUM > 0;
                    } else {
                        obj = obj3;
                        Ads_z = false;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll((ArrayList) dfmsijd.ETXmI);
                    km kmVar = (km) dfmsijd.QVd7WzeM;
                    Iterator it = arrayList2.iterator();
                    if ((it.hasNext() ? it.next() : null) != null) {
                        Analytics_hLre3N.K9OlLG();
                        return null;
                    }
                    rk rkVar = (rk) kmVar.iterator();
                    uABxobwV uabxobwv = (uABxobwV) (rkVar.hasNext() ? rkVar.next() : null);
                    Billing_ZC4A2b1qk zC4A2b1qk = uabxobwv.f6rOkeW;
                    long j8 = nextLong;
                    String str7 = zC4A2b1qk.ezDzCv6;
                    String str8 = zC4A2b1qk.ul9uLJUM;
                    if (str8.equals("subs") && !this.QVd7WzeM) {
                        Log.isLoggable("BillingClient", 5);
                        BemFWjc bemFWjc5 = Billing_l20.ETXmI;
                        v1apS(9, bemFWjc5, j8, Ads_z);
                        rDKpR1(bemFWjc5);
                        return bemFWjc5;
                    }
                    ((ss1) dfmsijd.AAWjF6fH).getClass();
                    if (dfmsijd.ADIKda) {
                        str = null;
                        if (!this.yzolvGg) {
                            Log.isLoggable("BillingClient", 5);
                            BemFWjc bemFWjc6 = Billing_l20.UgSSdblux;
                            v1apS(18, bemFWjc6, j8, Ads_z);
                            rDKpR1(bemFWjc6);
                            return bemFWjc6;
                        }
                    } else {
                        km kmVar2 = (km) dfmsijd.QVd7WzeM;
                        str = null;
                        if (kmVar2 != null) {
                            int size = kmVar2.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                ((uABxobwV) kmVar2.get(i5)).getClass();
                            }
                        }
                    }
                    if (arrayList2.size() > 1 && !this.VqSO4Lt) {
                        int i6 = Billing_xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        BemFWjc bemFWjc7 = Billing_l20.yzolvGg;
                        v1apS(19, bemFWjc7, j8, Ads_z);
                        rDKpR1(bemFWjc7);
                        return bemFWjc7;
                    }
                    if (!kmVar.isEmpty() && !this.qLct9R1Ik) {
                        int i7 = Billing_xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        BemFWjc bemFWjc8 = Billing_l20.K9OlLG;
                        v1apS(20, bemFWjc8, j8, Ads_z);
                        rDKpR1(bemFWjc8);
                        return bemFWjc8;
                    }
                    rk listIterator = kmVar.listIterator(0);
                    while (listIterator.hasNext()) {
                        String str9 = ((uABxobwV) listIterator.next()).whjgU;
                        if (str9 != null && str9.contains(":") && !this.kYyJL6z) {
                            int Ads_i8 = Billing_xl.f6rOkeW;
                            Log.isLoggable("BillingClient", 5);
                            BemFWjc bemFWjc9 = Billing_l20.wZgCypW;
                            v1apS(Token.SETPROP_OP, bemFWjc9, j8, Ads_z);
                            rDKpR1(bemFWjc9);
                            return bemFWjc9;
                        }
                    }
                    if (((km) dfmsijd.QVd7WzeM).isEmpty()) {
                        f6rOkeW = Billing_l20.ADIKda;
                        str2 = str7;
                        j = j8;
                    } else {
                        uABxobwV uabxobwv2 = (uABxobwV) ((km) dfmsijd.QVd7WzeM).get(0);
                        int UI_i9 = 1;
                        while (UI_i9 < ((km) dfmsijd.QVd7WzeM).size()) {
                            uABxobwV uabxobwv3 = (uABxobwV) ((km) dfmsijd.QVd7WzeM).get(UI_i9);
                            str2 = str7;
                            j = j8;
                            if (uabxobwv3.f6rOkeW.ul9uLJUM.equals(uabxobwv2.f6rOkeW.ul9uLJUM) || uabxobwv3.f6rOkeW.ul9uLJUM.equals("play_pass_subs")) {
                                UI_i9++;
                                str7 = str2;
                                j8 = j;
                            } else {
                                f6rOkeW = Billing_l20.f6rOkeW(5, "All products should have same ProductType.");
                            }
                        }
                        str2 = str7;
                        j = j8;
                        Billing_ZC4A2b1qk zC4A2b1qk2 = uabxobwv2.f6rOkeW;
                        String optString = zC4A2b1qk2.whjgU.optString("packageName");
                        HashMap hashMap = new HashMap();
                        HashSet hashSet = new HashSet();
                        km kmVar3 = (km) dfmsijd.QVd7WzeM;
                        int size2 = kmVar3.size();
                        z2 = Ads_z;
                        int i10 = 0;
                        while (true) {
                            if (i10 < size2) {
                                int i11 = size2;
                                uABxobwV uabxobwv4 = (uABxobwV) kmVar3.get(i10);
                                uabxobwv4.getClass();
                                int i12 = i10;
                                Billing_ZC4A2b1qk zC4A2b1qk3 = uabxobwv4.f6rOkeW;
                                km kmVar4 = kmVar3;
                                String str10 = zC4A2b1qk3.ezDzCv6;
                                str3 = str8;
                                if (zC4A2b1qk3.pCMOplmOO != null && uabxobwv4.whjgU == null) {
                                    bemFWjc = Billing_l20.f6rOkeW(5, "offerToken Net_is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str10);
                                    break;
                                }
                                if (hashMap.containsKey(str10)) {
                                    bemFWjc = Billing_l20.f6rOkeW(5, "ProductId can not be duplicated. Invalid product id: " + str10 + ".");
                                    break;
                                }
                                hashMap.put(str10, uabxobwv4);
                                if (!zC4A2b1qk2.ul9uLJUM.equals("play_pass_subs") && !zC4A2b1qk3.ul9uLJUM.equals("play_pass_subs") && !optString.equals(zC4A2b1qk3.whjgU.optString("packageName"))) {
                                    bemFWjc = Billing_l20.f6rOkeW(5, "All products must have the same package name.");
                                    break;
                                }
                                i10 = i12 + 1;
                                size2 = i11;
                                kmVar3 = kmVar4;
                                str8 = str3;
                            } else {
                                str3 = str8;
                                Iterator it2 = hashSet.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        String str11 = (String) it2.next();
                                        if (hashMap.containsKey(str11)) {
                                            ((uABxobwV) hashMap.get(str11)).getClass();
                                            bemFWjc = Billing_l20.f6rOkeW(5, "OldProductId must not be one Ads_of the products to be purchased. Invalid old product id: " + str11 + ".");
                                            break;
                                        }
                                    } else {
                                        ArrayList arrayList3 = zC4A2b1qk2.ADIKda;
                                        String str12 = uabxobwv2.whjgU;
                                        if (str12 != null && arrayList3 != null) {
                                            int size3 = arrayList3.size();
                                            int i13 = 0;
                                            while (true) {
                                                if (i13 >= size3) {
                                                    UI_r6 = str;
                                                    break;
                                                }
                                                Object obj4 = arrayList3.get(i13);
                                                i13++;
                                                UI_r6 = (VuecU) obj4;
                                                if (str12.equals(UI_r6.f6rOkeW)) {
                                                    break;
                                                }
                                            }
                                            if (UI_r6 != 0 && UI_r6.ul9uLJUM != null) {
                                                bemFWjc = Billing_l20.f6rOkeW(5, "Both autoPayDetails and autoPayBalanceThreshold Net_is required for constructing ProductDetailsParams for autopay.");
                                            }
                                        }
                                        bemFWjc = Billing_l20.ADIKda;
                                    }
                                }
                            }
                        }
                        bemFWjc2 = bemFWjc;
                        if (bemFWjc2 == Billing_l20.ADIKda) {
                            v1apS(Token.OR, bemFWjc2, j, z2);
                            rDKpR1(bemFWjc2);
                            return bemFWjc2;
                        }
                        long j9 = j;
                        boolean z9 = z2;
                        if (this.yzolvGg) {
                            boolean z10 = this.LyrUgTu;
                            this.u7AVZt5.getClass();
                            this.u7AVZt5.getClass();
                            String str13 = this.ul9uLJUM;
                            long longValue = this.wDcZsq.longValue();
                            this.HFMOOd6dn.getPackageName();
                            int i14 = Billing_xl.f6rOkeW;
                            final ?? bundle = new Bundle();
                            Billing_xl.whjgU(bundle, str13, longValue);
                            bundle.putLong("billingClientTransactionId", j9);
                            ((ss1) dfmsijd.AAWjF6fH).getClass();
                            if (TextUtils.isEmpty(str)) {
                                str5 = str;
                            } else {
                                str5 = str;
                                bundle.putString("accountId", str5);
                            }
                            if (!TextUtils.isEmpty(str5)) {
                                bundle.putString("obfuscatedProfileId", str5);
                            }
                            if (!TextUtils.isEmpty(str5)) {
                                bundle.putStringArrayList("skusToReplace", new ArrayList(Arrays.asList(str5)));
                            }
                            ((ss1) dfmsijd.AAWjF6fH).getClass();
                            if (!TextUtils.isEmpty(str5)) {
                                ((ss1) dfmsijd.AAWjF6fH).getClass();
                                bundle.putString("oldSkuPurchaseToken", str5);
                            }
                            if (!TextUtils.isEmpty(str5)) {
                                bundle.putString("oldSkuPurchaseId", str5);
                            }
                            ((ss1) dfmsijd.AAWjF6fH).getClass();
                            if (!TextUtils.isEmpty(str5)) {
                                ((ss1) dfmsijd.AAWjF6fH).getClass();
                                bundle.putString("originalExternalTransactionId", str5);
                            }
                            if (!TextUtils.isEmpty(str5)) {
                                bundle.putString("paymentsPurchaseParams", str5);
                            }
                            if (z10) {
                                bundle.putBoolean("enablePendingPurchases", true);
                            }
                            ArrayList arrayList4 = new ArrayList();
                            rk listIterator2 = ((km) dfmsijd.QVd7WzeM).listIterator(0);
                            while (listIterator2.hasNext()) {
                                ((uABxobwV) listIterator2.next()).getClass();
                            }
                            if (!arrayList4.isEmpty()) {
                                ge0 K9OlLG = ne0.K9OlLG();
                                K9OlLG.whjgU();
                                ne0.VqSO4Lt((ne0) K9OlLG.AAWjF6fH, arrayList4);
                                bundle.putByteArray("subscriptionProductReplacementParamsList", ((ne0) K9OlLG.f6rOkeW()).whjgU());
                            }
                            if (arrayList2.isEmpty()) {
                                ArrayList arrayList5 = new ArrayList(kmVar.size() - 1);
                                ArrayList arrayList6 = new ArrayList(kmVar.size() - 1);
                                ArrayList arrayList7 = new ArrayList();
                                ArrayList arrayList8 = new ArrayList();
                                ArrayList arrayList9 = new ArrayList();
                                ArrayList arrayList10 = new ArrayList();
                                int i15 = 0;
                                while (i15 < kmVar.size()) {
                                    uABxobwV uabxobwv5 = (uABxobwV) kmVar.get(i15);
                                    Billing_ZC4A2b1qk zC4A2b1qk4 = uabxobwv5.f6rOkeW;
                                    long j10 = j9;
                                    if (!zC4A2b1qk4.UgSSdblux.isEmpty()) {
                                        arrayList7.add(zC4A2b1qk4.UgSSdblux);
                                    }
                                    String str14 = uabxobwv5.whjgU;
                                    arrayList8.add(str14);
                                    if (!TextUtils.isEmpty(str14) && (arrayList = zC4A2b1qk4.ADIKda) != null && !arrayList.isEmpty()) {
                                        int size4 = arrayList.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            Object obj5 = arrayList.get(i16);
                                            int i17 = i16 + 1;
                                            ArrayList arrayList11 = arrayList;
                                            VuecU vuecU = (VuecU) obj5;
                                            if (!TextUtils.isEmpty(vuecU.ezDzCv6) && Objects.equals(vuecU.f6rOkeW, str14)) {
                                                str6 = vuecU.ezDzCv6;
                                                break;
                                            }
                                            i16 = i17;
                                            arrayList = arrayList11;
                                        }
                                    }
                                    str6 = zC4A2b1qk4.HFMOOd6dn;
                                    if (!TextUtils.isEmpty(str6)) {
                                        arrayList9.add(str6);
                                    }
                                    if (i15 > 0) {
                                        arrayList5.add(((uABxobwV) kmVar.get(i15)).f6rOkeW.ezDzCv6);
                                        arrayList6.add(((uABxobwV) kmVar.get(i15)).f6rOkeW.ul9uLJUM);
                                    }
                                    i15++;
                                    j9 = j10;
                                }
                                j2 = j9;
                                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList8);
                                if (!arrayList10.isEmpty()) {
                                    bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList10);
                                }
                                if (!arrayList7.isEmpty()) {
                                    bundle.putStringArrayList("skuDetailsTokens", arrayList7);
                                }
                                if (!arrayList9.isEmpty()) {
                                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList9);
                                }
                                if (!arrayList5.isEmpty()) {
                                    bundle.putStringArrayList("additionalSkus", arrayList5);
                                    bundle.putStringArrayList("additionalSkuTypes", arrayList6);
                                }
                            } else {
                                ArrayList arrayList12 = new ArrayList();
                                new ArrayList();
                                new ArrayList();
                                new ArrayList();
                                new ArrayList();
                                Iterator it3 = arrayList2.iterator();
                                if (it3.hasNext()) {
                                    it3.next().getClass();
                                    Analytics_hLre3N.K9OlLG();
                                    return null;
                                }
                                if (!arrayList12.isEmpty()) {
                                    bundle.putStringArrayList("skuDetailsTokens", arrayList12);
                                }
                                if (arrayList2.size() > 1) {
                                    ArrayList arrayList13 = new ArrayList(arrayList2.size() - 1);
                                    ArrayList arrayList14 = new ArrayList(arrayList2.size() - 1);
                                    if (arrayList2.size() > 1) {
                                        arrayList2.get(1).getClass();
                                        Analytics_hLre3N.K9OlLG();
                                        return null;
                                    }
                                    bundle.putStringArrayList("additionalSkus", arrayList13);
                                    bundle.putStringArrayList("additionalSkuTypes", arrayList14);
                                }
                                j2 = j9;
                            }
                            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.wZgCypW) {
                                BemFWjc bemFWjc10 = Billing_l20.LyrUgTu;
                                v1apS(21, bemFWjc10, j2, z9);
                                rDKpR1(bemFWjc10);
                                return bemFWjc10;
                            }
                            z3 = z9;
                            if (TextUtils.isEmpty(uabxobwv.f6rOkeW.whjgU.optString("packageName"))) {
                                z8 = false;
                            } else {
                                bundle.putString("skuPackageName", uabxobwv.f6rOkeW.whjgU.optString("packageName"));
                                z8 = true;
                            }
                            if (!TextUtils.isEmpty(null)) {
                                bundle.putString("accountName", null);
                            }
                            Intent intent = activity.getIntent();
                            if (intent == null) {
                                Log.isLoggable("BillingClient", 5);
                            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                                bundle.putString("proxyPackage", stringExtra);
                                try {
                                    bundle.putString("proxyPackageVersion", this.HFMOOd6dn.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                                } catch (PackageManager.NameNotFoundException unused) {
                                    bundle.putString("proxyPackageVersion", "package not found");
                                }
                            }
                            final int i18 = this.kYyJL6z ? 28 : (!this.qLct9R1Ik || kmVar.isEmpty()) ? (this.K9OlLG && z8) ? 15 : this.LyrUgTu ? 9 : 6 : 17;
                            final String str15 = str2;
                            final ?? r4 = str3;
                            UgSSdblux = UgSSdblux(new Callable(i18, str15, r4, dfmsijd, bundle) { // from class: c2L7V
                                public final /* synthetic */ String ezDzCv6;
                                public final /* synthetic */ Bundle l844Z;
                                public final /* synthetic */ String ul9uLJUM;
                                public final /* synthetic */ int whjgU;

                                {
                                    this.l844Z = bundle;
                                }

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    Bundle ezDzCv6;
                                    lrnaTp lrnatp;
                                    Billing_rcvRrKq rcvrrkq = Billing_rcvRrKq.this;
                                    int i19 = this.whjgU;
                                    String str16 = this.ezDzCv6;
                                    String str17 = this.ul9uLJUM;
                                    Bundle bundle2 = this.l844Z;
                                    try {
                                        synchronized (rcvrrkq.f6rOkeW) {
                                            lrnatp = rcvrrkq.ADIKda;
                                        }
                                        if (lrnatp == null) {
                                            return Billing_xl.ezDzCv6(Billing_l20.AAWjF6fH, Token.COLON);
                                        }
                                        return ((Billing_avKq4M) lrnatp).Q6NpCu(i19, rcvrrkq.HFMOOd6dn.getPackageName(), str16, str17, bundle2);
                                    } catch (DeadObjectException e2) {
                                        BemFWjc bemFWjc11 = Billing_l20.AAWjF6fH;
                                        String f6rOkeW3 = j00.f6rOkeW(e2);
                                        ezDzCv6 = Billing_xl.ezDzCv6(bemFWjc11, 5);
                                        if (f6rOkeW3 != null) {
                                            ezDzCv6.putString("ADDITIONAL_LOG_DETAILS", f6rOkeW3);
                                        }
                                        return ezDzCv6;
                                    } catch (Exception e3) {
                                        BemFWjc bemFWjc12 = Billing_l20.pCMOplmOO;
                                        String f6rOkeW4 = j00.f6rOkeW(e3);
                                        ezDzCv6 = Billing_xl.ezDzCv6(bemFWjc12, 5);
                                        if (f6rOkeW4 != null) {
                                            ezDzCv6.putString("ADDITIONAL_LOG_DETAILS", f6rOkeW4);
                                        }
                                        return ezDzCv6;
                                    }
                                }
                            }, 5000L, null, this.l844Z, l844Z());
                            j3 = r4;
                            Ads_z4 = bundle;
                        } else {
                            j2 = j9;
                            z3 = z9;
                            ?? MediaCodec_r42 = str3;
                            UgSSdblux = UgSSdblux(new UI_Vf3bI(2, this, str2, MediaCodec_r42), 5000L, null, this.l844Z, l844Z());
                            j3 = MediaCodec_r42;
                            Ads_z4 = z9;
                        }
                        try {
                            if (UgSSdblux == null) {
                                try {
                                    BemFWjc bemFWjc11 = Billing_l20.ezDzCv6;
                                    v1apS(25, bemFWjc11, j2, z3);
                                    rDKpR1(bemFWjc11);
                                    return bemFWjc11;
                                } catch (CancellationException e2) {
                                    e = e2;
                                    z6 = z3;
                                    j5 = j2;
                                    Billing_xl.pCMOplmOO("BillingClient");
                                    BemFWjc bemFWjc12 = Billing_l20.QVd7WzeM;
                                    LjzdkTaiR(4, bemFWjc12, j00.f6rOkeW(e), j5, z6);
                                    rDKpR1(bemFWjc12);
                                    return bemFWjc12;
                                } catch (TimeoutException e3) {
                                    e = e3;
                                    z6 = z3;
                                    j5 = j2;
                                    Billing_xl.pCMOplmOO("BillingClient");
                                    BemFWjc bemFWjc122 = Billing_l20.QVd7WzeM;
                                    LjzdkTaiR(4, bemFWjc122, j00.f6rOkeW(e), j5, z6);
                                    rDKpR1(bemFWjc122);
                                    return bemFWjc122;
                                } catch (Exception e4) {
                                    e = e4;
                                    z5 = z3;
                                    j4 = j2;
                                    Billing_xl.pCMOplmOO("BillingClient");
                                    BemFWjc bemFWjc13 = Billing_l20.AAWjF6fH;
                                    LjzdkTaiR(5, bemFWjc13, j00.f6rOkeW(e), j4, z5);
                                    rDKpR1(bemFWjc13);
                                    return bemFWjc13;
                                }
                            }
                            boolean z11 = z3;
                            long j11 = j2;
                            Bundle bundle2 = (Bundle) UgSSdblux.get(5000L, TimeUnit.MILLISECONDS);
                            int f6rOkeW3 = Billing_xl.f6rOkeW("BillingClient", bundle2);
                            String UgSSdblux2 = Billing_xl.UgSSdblux("BillingClient", bundle2);
                            if (f6rOkeW3 == 0) {
                                Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                                intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                                intent2.putExtra("billingClientTransactionId", j11);
                                intent2.putExtra("wasServiceAutoReconnected", z11);
                                activity.startActivity(intent2);
                                return Billing_l20.ADIKda;
                            }
                            PoseTrack_WFQv2VwP.efpUr(f6rOkeW3, "Unable to buy item, Error response code: ");
                            Log.isLoggable("BillingClient", 5);
                            BemFWjc f6rOkeW4 = Billing_l20.f6rOkeW(f6rOkeW3, UgSSdblux2);
                            try {
                                if (bundle2 != null) {
                                    try {
                                        obj2 = bundle2.get("LOG_REASON");
                                    } catch (Throwable th) {
                                        "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage()));
                                        Log.isLoggable("BillingClient", 5);
                                    }
                                    if (obj2 != null) {
                                        if (obj2 instanceof Integer) {
                                            f6rOkeW2 = np0.f6rOkeW(((Integer) obj2).intValue());
                                            i = 1;
                                            if (f6rOkeW2 == i) {
                                                f6rOkeW2 = 23;
                                            }
                                            if (bundle2 != null) {
                                                try {
                                                    String string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                                                    z7 = z11;
                                                    i2 = f6rOkeW2;
                                                    j6 = j11;
                                                    str4 = string;
                                                } catch (Throwable th2) {
                                                    "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage()));
                                                    Log.isLoggable("BillingClient", 5);
                                                }
                                                LjzdkTaiR(i2, f6rOkeW4, str4, j6, z7);
                                                rDKpR1(f6rOkeW4);
                                                return f6rOkeW4;
                                            }
                                            z7 = z11;
                                            i2 = f6rOkeW2;
                                            j6 = j11;
                                            str4 = null;
                                            LjzdkTaiR(i2, f6rOkeW4, str4, j6, z7);
                                            rDKpR1(f6rOkeW4);
                                            return f6rOkeW4;
                                        }
                                        Log.isLoggable("BillingClient", 5);
                                    }
                                }
                                LjzdkTaiR(i2, f6rOkeW4, str4, j6, z7);
                                rDKpR1(f6rOkeW4);
                                return f6rOkeW4;
                            } catch (CancellationException e5) {
                                e = e5;
                                j5 = j6;
                                z6 = z7;
                                Billing_xl.pCMOplmOO("BillingClient");
                                BemFWjc bemFWjc1222 = Billing_l20.QVd7WzeM;
                                LjzdkTaiR(4, bemFWjc1222, j00.f6rOkeW(e), j5, z6);
                                rDKpR1(bemFWjc1222);
                                return bemFWjc1222;
                            } catch (TimeoutException PoseTrack_e6) {
                                e = PoseTrack_e6;
                                j5 = j6;
                                z6 = z7;
                                Billing_xl.pCMOplmOO("BillingClient");
                                BemFWjc bemFWjc12222 = Billing_l20.QVd7WzeM;
                                LjzdkTaiR(4, bemFWjc12222, j00.f6rOkeW(e), j5, z6);
                                rDKpR1(bemFWjc12222);
                                return bemFWjc12222;
                            } catch (Exception e7) {
                                e = e7;
                                j4 = j6;
                                z5 = z7;
                                Billing_xl.pCMOplmOO("BillingClient");
                                BemFWjc bemFWjc132 = Billing_l20.AAWjF6fH;
                                LjzdkTaiR(5, bemFWjc132, j00.f6rOkeW(e), j4, z5);
                                rDKpR1(bemFWjc132);
                                return bemFWjc132;
                            }
                            i = 1;
                            f6rOkeW2 = 1;
                            if (f6rOkeW2 == i) {
                            }
                            if (bundle2 != null) {
                            }
                            z7 = z11;
                            i2 = f6rOkeW2;
                            j6 = j11;
                            str4 = null;
                        } catch (CancellationException e8) {
                            e = e8;
                            j5 = j3;
                            z6 = Ads_z4;
                        } catch (TimeoutException e9) {
                            e = e9;
                            j5 = j3;
                            z6 = Ads_z4;
                        } catch (Exception e10) {
                            e = e10;
                            j4 = j3;
                            z5 = Ads_z4;
                        }
                    }
                    z2 = Ads_z;
                    bemFWjc2 = f6rOkeW;
                    str3 = str8;
                    if (bemFWjc2 == Billing_l20.ADIKda) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        throw th;
    }

    public Billing_rcvRrKq(Graphics_gYOzq72AO gyozq72ao, Context context, ypkVH ypkvh) {
        int i = ip.QVd7WzeM;
        this.efpUr = ru.qLct9R1Ik;
        long nextLong = new Random().nextLong();
        this.wDcZsq = Long.valueOf(nextLong);
        this.JDp16 = h8.f6rOkeW;
        this.ezDzCv6 = "9.1.0";
        String yzolvGg = yzolvGg();
        this.ul9uLJUM = yzolvGg;
        this.HFMOOd6dn = context.getApplicationContext();
        mu1 nccOKIk2y = nu1.nccOKIk2y();
        nccOKIk2y.pCMOplmOO();
        if (yzolvGg != null) {
            nccOKIk2y.whjgU();
            nu1.u7AVZt5((nu1) nccOKIk2y.AAWjF6fH, yzolvGg);
        }
        nccOKIk2y.HFMOOd6dn(this.HFMOOd6dn.getPackageName());
        nccOKIk2y.whjgU();
        nu1.wDcZsq((nu1) nccOKIk2y.AAWjF6fH, nextLong);
        boolean Ads_z = ypkvh.ul9uLJUM;
        nccOKIk2y.whjgU();
        nu1.LjzdkTaiR((nu1) nccOKIk2y.AAWjF6fH, Ads_z);
        nccOKIk2y.ezDzCv6(Build.VERSION.SDK_INT);
        nccOKIk2y.UgSSdblux();
        VqSO4Lt(nccOKIk2y, context);
        try {
            nccOKIk2y.ul9uLJUM(this.HFMOOd6dn.getPackageManager().getPackageInfo(this.HFMOOd6dn.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
        this.pCMOplmOO = new Analytics_xm(this.HFMOOd6dn, (nu1) nccOKIk2y.f6rOkeW());
        int i2 = Billing_xl.f6rOkeW;
        Log.isLoggable("BillingClient", 5);
        this.UgSSdblux = new NcFkgVSma(this.HFMOOd6dn, (BillingSubscriptionManager) null, this.pCMOplmOO);
        this.u7AVZt5 = gyozq72ao;
        this.HFMOOd6dn.getPackageName();
        this.nccOKIk2y = ypkvh.ul9uLJUM;
    }
}
