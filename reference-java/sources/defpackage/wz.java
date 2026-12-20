package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class wz extends Billing_rcvRrKq {
    public volatile ScheduledExecutorService IexGxNR;
    public volatile ic2VA Nz1TwXGk;
    public volatile e5 j8bBm6Bc;
    public volatile int lfEweIeJ;
    public final Context rDKpR1;

    public wz(Graphics_gYOzq72AO gyozq72ao, Context context, ypkVH ypkvh) {
        super(gyozq72ao, context, ypkvh);
        this.lfEweIeJ = 0;
        this.rDKpR1 = context;
    }

    public final void BeCsUfuE(int i, int i2, BemFWjc bemFWjc) {
        int i3 = j00.f6rOkeW;
        ft1 whjgU = j00.whjgU(i, i2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(whjgU, "ApiFailure should not be null");
        this.pCMOplmOO.LyrUgTu(whjgU);
    }

    public final i30 IexGxNR(int i) {
        int i2 = 0;
        if (!Nz1TwXGk()) {
            int i3 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClientTesting", 5);
            BeCsUfuE(94, 28, Billing_l20.f6rOkeW(-1, "Billing Override Service connection Net_is disconnected."));
            return new s20(0);
        }
        pv pvVar = new pv(this, i, i2);
        mz1 mz1Var = new mz1();
        mz1Var.ezDzCv6 = new j42();
        g32 g32Var = new g32(mz1Var);
        mz1Var.whjgU = g32Var;
        mz1Var.f6rOkeW = pv.class;
        try {
            pvVar.QVd7WzeM(mz1Var);
            mz1Var.f6rOkeW = "billingOverrideService.getBillingOverride";
            return g32Var;
        } catch (Exception e) {
            g32Var.f6rOkeW(e);
            return g32Var;
        }
    }

    public final synchronized boolean Nz1TwXGk() {
        if (this.lfEweIeJ == 2 && this.j8bBm6Bc != null) {
            if (this.Nz1TwXGk != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.Billing_rcvRrKq
    public final void ezDzCv6(Ads_rg0 rg0Var, UI_ld9AgrP2i ld9agrp2i) {
        jFnKp(7, new ndJKljr9(2, ld9agrp2i), new WorkMgr_Kbtp3P(14, this, rg0Var, ld9agrp2i));
    }

    @Override // defpackage.Billing_rcvRrKq
    public final void f6rOkeW(z81 z81Var, UI_UCRH6ME ucrh6me) {
        jFnKp(3, new ndJKljr9(3, ucrh6me), new WorkMgr_Kbtp3P(16, this, z81Var, ucrh6me));
    }

    public final void jFnKp(int i, ndJKljr9 ndjkljr9, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        i30 IexGxNR = IexGxNR(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.IexGxNR == null) {
                    this.IexGxNR = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.IexGxNR;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!IexGxNR.isDone()) {
            s40 s40Var = new s40();
            s40Var.K9OlLG = IexGxNR;
            Net_uc ucVar = new Net_uc();
            ucVar.AAWjF6fH = s40Var;
            s40Var.VqSO4Lt = scheduledExecutorService.schedule(ucVar, 28500L, timeUnit);
            IexGxNR.UgSSdblux(ucVar, vz.ADIKda);
            IexGxNR = s40Var;
        }
        kYvkGUN kyvkgun = new kYvkGUN(this, i, ndjkljr9, runnable);
        IexGxNR.UgSSdblux(new Graphics_d10(IexGxNR, 0, kyvkgun), l844Z());
    }

    @Override // defpackage.Billing_rcvRrKq
    public final void ul9uLJUM(Model3D_ts1 ts1Var) {
        synchronized (this) {
            if (Nz1TwXGk()) {
                Billing_xl.HFMOOd6dn("BillingClientTesting", "Billing Override Service connection Net_is valid. No need to re-initialize.");
                int i = j00.f6rOkeW;
                lt1 ezDzCv6 = j00.ezDzCv6(26, vt1.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(ezDzCv6, "ApiSuccess should not be null");
                Analytics_xm xmVar = this.pCMOplmOO;
                xmVar.getClass();
                try {
                    xmVar.BeCsUfuE(ezDzCv6, (nu1) xmVar.AAWjF6fH);
                } catch (Throwable unused) {
                    Billing_xl.pCMOplmOO("BillingLogger");
                }
            } else {
                int i2 = 1;
                if (this.lfEweIeJ == 1) {
                    int i3 = Billing_xl.f6rOkeW;
                    Log.isLoggable("BillingClientTesting", 5);
                } else {
                    int i4 = 3;
                    if (this.lfEweIeJ == 3) {
                        int i5 = Billing_xl.f6rOkeW;
                        Log.isLoggable("BillingClientTesting", 5);
                        BeCsUfuE(38, 26, Billing_l20.f6rOkeW(-1, "Billing Override Service connection Net_is disconnected."));
                    } else {
                        this.lfEweIeJ = 1;
                        Billing_xl.HFMOOd6dn("BillingClientTesting", "Starting Billing Override Service setup.");
                        this.Nz1TwXGk = new ic2VA(i4, this);
                        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                        Context context = this.rDKpR1;
                        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                    Log.isLoggable("BillingClientTesting", 5);
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    if (context.bindService(intent2, this.Nz1TwXGk, 1)) {
                                        Billing_xl.HFMOOd6dn("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                    } else {
                                        Log.isLoggable("BillingClientTesting", 5);
                                    }
                                }
                                i2 = 39;
                            }
                        }
                        this.lfEweIeJ = 0;
                        Billing_xl.HFMOOd6dn("BillingClientTesting", "Billing Override Service unavailable on device.");
                        BeCsUfuE(i2, 26, Billing_l20.f6rOkeW(2, "Billing Override Service unavailable on device."));
                    }
                }
            }
        }
        wG8XtF(ts1Var, 0);
    }

    @Override // defpackage.Billing_rcvRrKq
    public final BemFWjc whjgU(Activity activity, dFMsijD dfmsijd) {
        int i = 0;
        try {
            i = ((Integer) IexGxNR(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException unused) {
            BeCsUfuE(Token.ASSIGN_MUL, 28, Billing_l20.rj2oTU);
            Billing_xl.pCMOplmOO("BillingClientTesting");
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            BeCsUfuE(95, 28, Billing_l20.rj2oTU);
            Billing_xl.pCMOplmOO("BillingClientTesting");
        }
        if (i > 0) {
            BemFWjc f6rOkeW = Billing_l20.f6rOkeW(i, "Billing override value was set by a license tester.");
            BeCsUfuE(93, 2, f6rOkeW);
            rDKpR1(f6rOkeW);
            return f6rOkeW;
        }
        try {
            return super.whjgU(activity, dfmsijd);
        } catch (Exception unused2) {
            BemFWjc bemFWjc = Billing_l20.pCMOplmOO;
            BeCsUfuE(Token.ASSIGN_DIV, 2, bemFWjc);
            Billing_xl.pCMOplmOO("BillingClientTesting");
            return bemFWjc;
        }
    }

    public wz(Graphics_gYOzq72AO gyozq72ao, Context context, BillingSubscriptionManager zrEd35, ypkVH ypkvh) {
        super(gyozq72ao, context, zrEd35, ypkvh);
        this.lfEweIeJ = 0;
        this.rDKpR1 = context;
    }
}
