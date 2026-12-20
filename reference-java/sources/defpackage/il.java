package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class il implements ServiceConnection {
    public final df ezDzCv6;
    public final cIa0MIvb f6rOkeW;
    public final /* synthetic */ Billing_rcvRrKq l844Z;
    public final int ul9uLJUM;
    public final df whjgU;

    public il(Billing_rcvRrKq rcvrrkq, cIa0MIvb cia0mivb, int i) {
        this.l844Z = rcvrrkq;
        EffectDef_b7 b7Var = rcvrrkq.JDp16;
        this.whjgU = new df(b7Var);
        this.ezDzCv6 = new df(b7Var);
        this.f6rOkeW = cia0mivb;
        this.ul9uLJUM = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void UgSSdblux(Exception exc, boolean Ads_z) {
        int i;
        int i2;
        Billing_xl.pCMOplmOO("BillingClient");
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 91;
        } else if (exc instanceof RemoteException) {
            i2 = 90;
        } else {
            if (!(exc instanceof SecurityException)) {
                i = 42;
                String f6rOkeW = !v9PYFr2V.f6rOkeW(i, 42) ? j00.f6rOkeW(exc) : null;
                this.l844Z.efpUr(0);
                whjgU(!z2 ? Billing_l20.AAWjF6fH : Billing_l20.pCMOplmOO, i, f6rOkeW, Ads_z, 0);
                ul9uLJUM(!z2 ? Billing_l20.AAWjF6fH : Billing_l20.pCMOplmOO);
            }
            i2 = 92;
        }
        i = i2;
        String f6rOkeW2 = !v9PYFr2V.f6rOkeW(i, 42) ? j00.f6rOkeW(exc) : null;
        this.l844Z.efpUr(0);
        whjgU(!z2 ? Billing_l20.AAWjF6fH : Billing_l20.pCMOplmOO, i, f6rOkeW2, Ads_z, 0);
        ul9uLJUM(!z2 ? Billing_l20.AAWjF6fH : Billing_l20.pCMOplmOO);
    }

    public final void ezDzCv6(int i, boolean Ads_z) {
        try {
            Long f6rOkeW = f6rOkeW(Ads_z);
            Billing_rcvRrKq rcvrrkq = this.l844Z;
            if (!Ads_z) {
                uv1 K9OlLG = wv1.K9OlLG();
                mt1 VqSO4Lt = qt1.VqSO4Lt();
                VqSO4Lt.whjgU();
                qt1.K9OlLG((qt1) VqSO4Lt.AAWjF6fH, 0);
                VqSO4Lt.whjgU();
                qt1.rGxYDgGQl((qt1) VqSO4Lt.AAWjF6fH, i);
                K9OlLG.whjgU();
                wv1.VqSO4Lt((wv1) K9OlLG.AAWjF6fH, (qt1) VqSO4Lt.f6rOkeW());
                if (f6rOkeW != null) {
                    long longValue = f6rOkeW.longValue();
                    K9OlLG.whjgU();
                    wv1.qLct9R1Ik((wv1) K9OlLG.AAWjF6fH, longValue);
                }
                rcvrrkq.pCMOplmOO.Nz1TwXGk((wv1) K9OlLG.f6rOkeW());
                return;
            }
            it1 VqSO4Lt2 = lt1.VqSO4Lt();
            VqSO4Lt2.whjgU();
            lt1.K9OlLG((lt1) VqSO4Lt2.AAWjF6fH, 6);
            bw1 K9OlLG2 = ew1.K9OlLG();
            int i2 = this.ul9uLJUM;
            K9OlLG2.ezDzCv6(i2 > 0);
            K9OlLG2.ul9uLJUM(i2);
            K9OlLG2.whjgU();
            ew1.rGxYDgGQl((ew1) K9OlLG2.AAWjF6fH, i);
            if (f6rOkeW != null) {
                long longValue2 = f6rOkeW.longValue();
                K9OlLG2.whjgU();
                ew1.rj2oTU((ew1) K9OlLG2.AAWjF6fH, longValue2);
            }
            VqSO4Lt2.whjgU();
            lt1.O6GpiiET((lt1) VqSO4Lt2.AAWjF6fH, (ew1) K9OlLG2.f6rOkeW());
            rcvrrkq.u7AVZt5((lt1) VqSO4Lt2.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }

    public final Long f6rOkeW(boolean Ads_z) {
        Billing_rcvRrKq rcvrrkq = this.l844Z;
        try {
            if (Ads_z) {
                synchronized (rcvrrkq.f6rOkeW) {
                    try {
                        df dfVar = this.whjgU;
                        if (!dfVar.AAWjF6fH) {
                            return null;
                        }
                        long rDKpR1 = ((EffectDef_b7) dfVar.yzolvGg).rDKpR1();
                        if (!dfVar.AAWjF6fH) {
                            throw new IllegalStateException("This stopwatch Net_is already stopped.");
                        }
                        dfVar.AAWjF6fH = false;
                        long j = (rDKpR1 - dfVar.ETXmI) + dfVar.QVd7WzeM;
                        dfVar.QVd7WzeM = j;
                        return Long.valueOf(j / 1000000);
                    } finally {
                    }
                }
            }
            synchronized (rcvrrkq.f6rOkeW) {
                try {
                    df dfVar2 = this.ezDzCv6;
                    if (!dfVar2.AAWjF6fH) {
                        return null;
                    }
                    long rDKpR12 = ((EffectDef_b7) dfVar2.yzolvGg).rDKpR1();
                    if (!dfVar2.AAWjF6fH) {
                        throw new IllegalStateException("This stopwatch Net_is already stopped.");
                    }
                    dfVar2.AAWjF6fH = false;
                    long j2 = (rDKpR12 - dfVar2.ETXmI) + dfVar2.QVd7WzeM;
                    dfVar2.QVd7WzeM = j2;
                    return Long.valueOf(j2 / 1000000);
                } finally {
                }
            }
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
            return null;
        }
        Billing_xl.pCMOplmOO("BillingClient");
        return null;
    }

    public final void l844Z(Exception exc, boolean Ads_z, int i) {
        Billing_xl.pCMOplmOO("BillingClient");
        boolean z2 = exc instanceof DeadObjectException;
        int i2 = z2 ? Token.EMPTY : exc instanceof RemoteException ? Token.LABEL : exc instanceof SecurityException ? Token.BLOCK : Token.RESERVED;
        String f6rOkeW = j00.f6rOkeW(exc);
        this.l844Z.efpUr(0);
        whjgU(z2 ? Billing_l20.AAWjF6fH : Billing_l20.pCMOplmOO, i2, f6rOkeW, Ads_z, i);
        ul9uLJUM(z2 ? Billing_l20.AAWjF6fH : Billing_l20.pCMOplmOO);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean Ads_z;
        boolean z2;
        int i = Billing_xl.f6rOkeW;
        Log.isLoggable("BillingClient", 5);
        try {
            Billing_rcvRrKq rcvrrkq = this.l844Z;
            synchronized (rcvrrkq.f6rOkeW) {
                Ads_z = true;
                z2 = rcvrrkq.whjgU == 1;
            }
            Analytics_xm xmVar = rcvrrkq.pCMOplmOO;
            if (z2) {
                ct1 rj2oTU = ft1.rj2oTU();
                rj2oTU.whjgU();
                ft1.qLct9R1Ik((ft1) rj2oTU.AAWjF6fH, 6);
                mt1 VqSO4Lt = qt1.VqSO4Lt();
                VqSO4Lt.whjgU();
                qt1.v1apS((qt1) VqSO4Lt.AAWjF6fH, 110);
                rj2oTU.ezDzCv6(VqSO4Lt);
                bw1 K9OlLG = ew1.K9OlLG();
                int i2 = this.ul9uLJUM;
                if (i2 <= 0) {
                    Ads_z = false;
                }
                K9OlLG.ezDzCv6(Ads_z);
                K9OlLG.ul9uLJUM(i2);
                rj2oTU.ul9uLJUM(K9OlLG);
                xmVar.LyrUgTu((ft1) rj2oTU.f6rOkeW());
            } else {
                tt1 K9OlLG2 = tt1.K9OlLG();
                xmVar.getClass();
                try {
                    ev1 qLct9R1Ik = gv1.qLct9R1Ik();
                    qLct9R1Ik.ezDzCv6((nu1) xmVar.AAWjF6fH);
                    qLct9R1Ik.whjgU();
                    gv1.O6GpiiET((gv1) qLct9R1Ik.AAWjF6fH, K9OlLG2);
                    ((GLRender_NOXDWhz) xmVar.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
                } catch (Throwable unused) {
                    Billing_xl.pCMOplmOO("BillingLogger");
                }
            }
        } catch (Throwable unused2) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
        Billing_rcvRrKq rcvrrkq2 = this.l844Z;
        synchronized (rcvrrkq2.f6rOkeW) {
            if (rcvrrkq2.whjgU != 3 && rcvrrkq2.whjgU != 0) {
                rcvrrkq2.efpUr(0);
                rcvrrkq2.YjE2wtb2();
                try {
                    this.f6rOkeW.ADIKda();
                } catch (Throwable unused3) {
                    Billing_xl.pCMOplmOO("BillingClient");
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        lrnaTp avkq4m;
        Billing_xl.HFMOOd6dn("BillingClient", "Billing service connected.");
        Billing_rcvRrKq rcvrrkq = this.l844Z;
        synchronized (rcvrrkq.f6rOkeW) {
            try {
                if (rcvrrkq.whjgU == 3) {
                    return;
                }
                int i = C32x7kzom.AAWjF6fH;
                if (iBinder == null) {
                    avkq4m = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    avkq4m = queryLocalInterface instanceof lrnaTp ? (lrnaTp) queryLocalInterface : new Billing_avKq4M(iBinder, "com.android.vending.billing.IInAppBillingService", 3);
                }
                rcvrrkq.ADIKda = avkq4m;
                if (Billing_rcvRrKq.UgSSdblux(new PoseTrack_e6(2, this), 30000L, new Net_uc(7, this), rcvrrkq.HFMOOd6dn(), rcvrrkq.l844Z()) == null) {
                    int i2 = this.ul9uLJUM;
                    BemFWjc AAWjF6fH = rcvrrkq.AAWjF6fH();
                    rcvrrkq.nccOKIk2y(25, i2, AAWjF6fH);
                    ul9uLJUM(AAWjF6fH);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean Ads_z;
        boolean z2;
        int i = Billing_xl.f6rOkeW;
        Log.isLoggable("BillingClient", 5);
        try {
            Billing_rcvRrKq rcvrrkq = this.l844Z;
            synchronized (rcvrrkq.f6rOkeW) {
                Ads_z = true;
                z2 = rcvrrkq.whjgU == 1;
            }
            Analytics_xm xmVar = rcvrrkq.pCMOplmOO;
            if (z2) {
                ct1 rj2oTU = ft1.rj2oTU();
                rj2oTU.whjgU();
                ft1.qLct9R1Ik((ft1) rj2oTU.AAWjF6fH, 6);
                mt1 VqSO4Lt = qt1.VqSO4Lt();
                VqSO4Lt.whjgU();
                qt1.v1apS((qt1) VqSO4Lt.AAWjF6fH, Token.AND);
                rj2oTU.ezDzCv6(VqSO4Lt);
                bw1 K9OlLG = ew1.K9OlLG();
                int i2 = this.ul9uLJUM;
                if (i2 <= 0) {
                    Ads_z = false;
                }
                K9OlLG.ezDzCv6(Ads_z);
                K9OlLG.ul9uLJUM(i2);
                rj2oTU.ul9uLJUM(K9OlLG);
                xmVar.LyrUgTu((ft1) rj2oTU.f6rOkeW());
            } else {
                zv1 K9OlLG2 = zv1.K9OlLG();
                xmVar.getClass();
                if (K9OlLG2 != null) {
                    try {
                        ev1 qLct9R1Ik = gv1.qLct9R1Ik();
                        qLct9R1Ik.ezDzCv6((nu1) xmVar.AAWjF6fH);
                        qLct9R1Ik.whjgU();
                        gv1.VqSO4Lt((gv1) qLct9R1Ik.AAWjF6fH, K9OlLG2);
                        ((GLRender_NOXDWhz) xmVar.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
                    } catch (Throwable unused) {
                        Billing_xl.pCMOplmOO("BillingLogger");
                    }
                }
            }
        } catch (Throwable unused2) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
        Billing_rcvRrKq rcvrrkq2 = this.l844Z;
        synchronized (rcvrrkq2.f6rOkeW) {
            try {
                if (PoseTrack_RG1xsfDXV.l844Z) {
                    if (rcvrrkq2.whjgU != 3 && rcvrrkq2.whjgU != 0) {
                        df dfVar = this.ezDzCv6;
                        dfVar.QVd7WzeM = 0L;
                        dfVar.AAWjF6fH = false;
                        dfVar.ezDzCv6();
                    }
                    return;
                }
                df dfVar2 = this.ezDzCv6;
                dfVar2.QVd7WzeM = 0L;
                dfVar2.AAWjF6fH = false;
                dfVar2.ezDzCv6();
                if (rcvrrkq2.whjgU == 3) {
                    return;
                }
                rcvrrkq2.efpUr(0);
                try {
                    this.f6rOkeW.ADIKda();
                } catch (Throwable unused3) {
                    Billing_xl.pCMOplmOO("BillingClient");
                }
            } finally {
            }
        }
    }

    public final void ul9uLJUM(BemFWjc bemFWjc) {
        Billing_rcvRrKq rcvrrkq = this.l844Z;
        synchronized (rcvrrkq.f6rOkeW) {
            try {
                if (rcvrrkq.whjgU == 3) {
                    return;
                }
                try {
                    this.f6rOkeW.l844Z(bemFWjc);
                } catch (Throwable unused) {
                    Billing_xl.pCMOplmOO("BillingClient");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void whjgU(BemFWjc bemFWjc, int i, String str, boolean Ads_z, int i2) {
        try {
            mt1 VqSO4Lt = qt1.VqSO4Lt();
            int i3 = bemFWjc.f6rOkeW;
            VqSO4Lt.whjgU();
            qt1.K9OlLG((qt1) VqSO4Lt.AAWjF6fH, i3);
            String str2 = bemFWjc.ezDzCv6;
            VqSO4Lt.whjgU();
            qt1.rj2oTU((qt1) VqSO4Lt.AAWjF6fH, str2);
            VqSO4Lt.whjgU();
            qt1.v1apS((qt1) VqSO4Lt.AAWjF6fH, i);
            VqSO4Lt.whjgU();
            qt1.rGxYDgGQl((qt1) VqSO4Lt.AAWjF6fH, i2);
            if (str != null) {
                VqSO4Lt.whjgU();
                qt1.qLct9R1Ik((qt1) VqSO4Lt.AAWjF6fH, str);
            }
            Long f6rOkeW = f6rOkeW(Ads_z);
            Billing_rcvRrKq rcvrrkq = this.l844Z;
            if (!Ads_z) {
                uv1 K9OlLG = wv1.K9OlLG();
                K9OlLG.whjgU();
                wv1.VqSO4Lt((wv1) K9OlLG.AAWjF6fH, (qt1) VqSO4Lt.f6rOkeW());
                if (f6rOkeW != null) {
                    long longValue = f6rOkeW.longValue();
                    K9OlLG.whjgU();
                    wv1.qLct9R1Ik((wv1) K9OlLG.AAWjF6fH, longValue);
                }
                rcvrrkq.pCMOplmOO.Nz1TwXGk((wv1) K9OlLG.f6rOkeW());
                return;
            }
            bw1 K9OlLG2 = ew1.K9OlLG();
            int i4 = this.ul9uLJUM;
            K9OlLG2.ezDzCv6(i4 > 0);
            K9OlLG2.ul9uLJUM(i4);
            K9OlLG2.whjgU();
            ew1.rGxYDgGQl((ew1) K9OlLG2.AAWjF6fH, i2);
            if (f6rOkeW != null) {
                long longValue2 = f6rOkeW.longValue();
                K9OlLG2.whjgU();
                ew1.rj2oTU((ew1) K9OlLG2.AAWjF6fH, longValue2);
            }
            ct1 rj2oTU = ft1.rj2oTU();
            rj2oTU.ezDzCv6(VqSO4Lt);
            rj2oTU.whjgU();
            ft1.qLct9R1Ik((ft1) rj2oTU.AAWjF6fH, 6);
            rj2oTU.ul9uLJUM(K9OlLG2);
            rcvrrkq.kYyJL6z((ft1) rj2oTU.f6rOkeW());
        } catch (Throwable unused) {
            Billing_xl.pCMOplmOO("BillingClient");
        }
    }
}
