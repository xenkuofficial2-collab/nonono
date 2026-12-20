package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Looper;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import java.Ads_io.File;
import java.Ads_io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class UI_du1 implements Runnable, UI_a6 {
    public static final long kYyJL6z = System.currentTimeMillis();
    public boolean ETXmI;
    public final dt0 K9OlLG;
    public int LjzdkTaiR;
    public final boolean LyrUgTu;
    public final boolean O6GpiiET;
    public Context VqSO4Lt;
    public final Context qLct9R1Ik;
    public final vQk05GH rGxYDgGQl;
    public vQk05GH rj2oTU;
    public final ExecutorService wZgCypW;
    public final boolean yzolvGg;
    public final Vector ADIKda = new Vector();
    public final AtomicReference AAWjF6fH = new AtomicReference();
    public final AtomicReference QVd7WzeM = new AtomicReference();
    public final CountDownLatch v1apS = new CountDownLatch(1);

    public UI_du1(Context context, vQk05GH vqk05gh) {
        this.VqSO4Lt = context;
        this.qLct9R1Ik = context;
        this.rj2oTU = vqk05gh;
        this.rGxYDgGQl = vqk05gh;
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        this.wZgCypW = newCachedThreadPool;
        qc qcVar = PoseTrack_tc.WTB4YtcMm;
        g5 g5Var = g5.l844Z;
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        this.O6GpiiET = booleanValue;
        this.K9OlLG = dt0.f6rOkeW(context, newCachedThreadPool, booleanValue);
        qc qcVar2 = PoseTrack_tc.fhnNz6;
        Ads_sc scVar = g5Var.ezDzCv6;
        this.yzolvGg = ((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue();
        this.LyrUgTu = ((Boolean) scVar.f6rOkeW(PoseTrack_tc.pkDLI9)).booleanValue();
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.HB8Lld)).booleanValue()) {
            this.LjzdkTaiR = 2;
        } else {
            this.LjzdkTaiR = 1;
        }
        if (!((Boolean) scVar.f6rOkeW(PoseTrack_tc.PuxKoQsCl)).booleanValue()) {
            this.ETXmI = ETXmI();
        }
        if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.x1kkxOVU)).booleanValue()) {
            kq.f6rOkeW.execute(this);
            return;
        }
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            kq.f6rOkeW.execute(this);
        } else {
            run();
        }
    }

    public static final UI_y5 K9OlLG(Context context, vQk05GH vqk05gh, boolean Ads_z, boolean z2) {
        UI_y5 yzolvGg;
        x2 wDcZsq = y2.wDcZsq();
        wDcZsq.whjgU();
        ((y2) wDcZsq.AAWjF6fH).rDKpR1(Ads_z);
        String str = vqk05gh.ADIKda;
        wDcZsq.whjgU();
        ((y2) wDcZsq.AAWjF6fH).JDp16(str);
        y2 y2Var = (y2) wDcZsq.ezDzCv6();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        synchronized (UI_y5.class) {
            nt0 nt0Var = new nt0();
            nt0Var.whjgU = false;
            byte Ads_b = (byte) (nt0Var.UgSSdblux | 1);
            nt0Var.ezDzCv6 = true;
            nt0Var.ul9uLJUM = 100L;
            nt0Var.l844Z = 300L;
            nt0Var.UgSSdblux = (byte) (((byte) (((byte) (((byte) (((byte) (Ads_b | 2)) | 4)) | 8)) | 16)) | 32);
            String nccOKIk2y = y2Var.nccOKIk2y();
            if (nccOKIk2y == null) {
                throw new NullPointerException("Null clientVersion");
            }
            nt0Var.f6rOkeW = nccOKIk2y;
            nt0Var.whjgU = y2Var.efpUr();
            nt0Var.UgSSdblux = (byte) (nt0Var.UgSSdblux | 1);
            yzolvGg = UI_y5.yzolvGg(context, Executors.newCachedThreadPool(), nt0Var.f6rOkeW(), z2);
        }
        return yzolvGg;
    }

    public final boolean AAWjF6fH() {
        try {
            this.v1apS.await();
            return true;
        } catch (InterruptedException unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
            return false;
        }
    }

    @Override // defpackage.UI_a6
    public final String ADIKda(Context context, View view, Activity activity) {
        qc qcVar = PoseTrack_tc.PYxtPZ;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        try {
            if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                UI_a6 wZgCypW = wZgCypW();
                if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.k3arClo)).booleanValue()) {
                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                    UI_d22.AAWjF6fH(view, 2);
                }
                return wZgCypW != null ? wZgCypW.ADIKda(context, view, activity) : "";
            }
            if (!AAWjF6fH()) {
                return "";
            }
            UI_a6 wZgCypW2 = wZgCypW();
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.k3arClo)).booleanValue()) {
                UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                UI_d22.AAWjF6fH(view, 2);
            }
            return wZgCypW2 != null ? wZgCypW2.ADIKda(context, view, activity) : "";
        } catch (NullPointerException unused) {
            return "";
        }
    }

    public final boolean ETXmI() {
        Context context = this.VqSO4Lt;
        l10 l10Var = new l10(16, this);
        UI_iu0 iu0Var = new UI_iu0(context, vt0.whjgU(context, this.K9OlLG), l10Var, ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bvXUS)).booleanValue());
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (UI_iu0.LyrUgTu) {
            try {
                l8 O6GpiiET = iu0Var.O6GpiiET(1);
                if (O6GpiiET == null) {
                    iu0Var.rj2oTU(4025, currentTimeMillis);
                    return false;
                }
                File ETXmI = iu0Var.ETXmI(O6GpiiET.nccOKIk2y());
                if (!new File(ETXmI, "pcam.jar").exists()) {
                    iu0Var.rj2oTU(4026, currentTimeMillis);
                    return false;
                }
                if (new File(ETXmI, "pcbc").exists()) {
                    iu0Var.rj2oTU(5019, currentTimeMillis);
                    return true;
                }
                iu0Var.rj2oTU(4027, currentTimeMillis);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.UI_a6
    public final void HFMOOd6dn(View view) {
        UI_a6 wZgCypW = wZgCypW();
        if (wZgCypW != null) {
            try {
                wZgCypW.HFMOOd6dn(view);
            } catch (NullPointerException unused) {
            }
        }
    }

    public final void LyrUgTu(boolean Ads_z) {
        String str = this.rj2oTU.ADIKda;
        Context context = this.VqSO4Lt;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        x2 wDcZsq = y2.wDcZsq();
        wDcZsq.whjgU();
        ((y2) wDcZsq.AAWjF6fH).rDKpR1(Ads_z);
        wDcZsq.whjgU();
        ((y2) wDcZsq.AAWjF6fH).JDp16(str);
        JFQRMx jFQRMx = new JFQRMx((y2) wDcZsq.ezDzCv6());
        synchronized (MLInfer_b6.class) {
            if (!MLInfer_b6.lfEweIeJ) {
                MLInfer_b6.j8bBm6Bc = System.currentTimeMillis() / 1000;
                MLInfer_b6.JDp16 = MLInfer_b6.wZgCypW(context, jFQRMx.AAWjF6fH);
                MLInfer_b6.Nz1TwXGk = g6.K9OlLG(context);
                ExecutorService executorService = MLInfer_b6.JDp16.whjgU;
                MLInfer_b6.IexGxNR = e7.f6rOkeW(context, executorService);
                MLInfer_b6.BeCsUfuE = new UI_L6QQSU2yD();
                g6 g6Var = new g6(context, executorService);
                MLInfer_b6.HyZdy = g6Var;
                MLInfer_b6.jFnKp = new UI_SfPYoFu(context, executorService, (l3) jFQRMx.ETXmI, g6Var);
                MLInfer_b6.lfEweIeJ = true;
            }
        }
        this.AAWjF6fH.set(new MLInfer_b6(context, jFQRMx));
    }

    public final String QVd7WzeM(Context context) {
        UI_a6 wZgCypW;
        if (!AAWjF6fH() || (wZgCypW = wZgCypW()) == null) {
            return "";
        }
        yzolvGg();
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            return wZgCypW.UgSSdblux(context);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // defpackage.UI_a6
    public final String UgSSdblux(Context context) {
        return QVd7WzeM(context);
    }

    @Override // defpackage.UI_a6
    public final String ezDzCv6(Context context, String str, View view, Activity activity) {
        if (!AAWjF6fH()) {
            return "";
        }
        UI_a6 wZgCypW = wZgCypW();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.k3arClo)).booleanValue()) {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            UI_d22.AAWjF6fH(view, 4);
        }
        if (wZgCypW == null) {
            return "";
        }
        yzolvGg();
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            return wZgCypW.ezDzCv6(context, str, view, activity);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // defpackage.UI_a6
    public final void f6rOkeW(int i, int i2, int i3) {
        UI_a6 wZgCypW = wZgCypW();
        if (wZgCypW == null) {
            this.ADIKda.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            yzolvGg();
            try {
                wZgCypW.f6rOkeW(i, i2, i3);
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // defpackage.UI_a6
    public final void l844Z(StackTraceElement[] stackTraceElementArr) {
        UI_a6 wZgCypW;
        UI_a6 wZgCypW2;
        try {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.X9AvorPge)).booleanValue()) {
                if (this.v1apS.getCount() != 0 || (wZgCypW2 = wZgCypW()) == null) {
                    return;
                }
                wZgCypW2.l844Z(stackTraceElementArr);
                return;
            }
            if (!AAWjF6fH() || (wZgCypW = wZgCypW()) == null) {
                return;
            }
            wZgCypW.l844Z(stackTraceElementArr);
        } catch (NullPointerException unused) {
        }
    }

    @Override // defpackage.UI_a6
    public final String pCMOplmOO(Context context, String str, View view) {
        return ezDzCv6(context, str, view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean Ads_z;
        try {
            qc qcVar = PoseTrack_tc.PuxKoQsCl;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                this.ETXmI = ETXmI();
            }
            boolean z2 = this.rj2oTU.ETXmI;
            boolean z3 = false;
            if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ArC5gVS)).booleanValue() && z2) {
                z3 = true;
            }
            if (((!this.yzolvGg || this.ETXmI) ? this.LjzdkTaiR : 1) == 1) {
                LyrUgTu(z3);
                if (this.LjzdkTaiR == 2) {
                    this.wZgCypW.execute(new kl(this, z3, 3));
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    UI_y5 K9OlLG = K9OlLG(this.VqSO4Lt, this.rj2oTU, z3, this.O6GpiiET);
                    this.QVd7WzeM.set(K9OlLG);
                    if (this.LyrUgTu) {
                        synchronized (K9OlLG) {
                            Ads_z = K9OlLG.u7AVZt5;
                        }
                        if (!Ads_z) {
                            this.LjzdkTaiR = 1;
                            LyrUgTu(z3);
                        }
                    }
                } catch (NullPointerException e) {
                    this.LjzdkTaiR = 1;
                    LyrUgTu(z3);
                    this.K9OlLG.ezDzCv6(2031, System.currentTimeMillis() - currentTimeMillis, e);
                }
            }
            this.v1apS.countDown();
            this.VqSO4Lt = null;
            this.rj2oTU = null;
        } catch (Throwable th) {
            this.v1apS.countDown();
            this.VqSO4Lt = null;
            this.rj2oTU = null;
            throw th;
        }
    }

    @Override // defpackage.UI_a6
    public final String ul9uLJUM(Context context) {
        try {
            return (String) PoseTrack_fr1.IexGxNR(new Billing_n5(this, 17, context), this.wZgCypW).get(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.a38pU)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            String str = this.rGxYDgGQl.ADIKda;
            long j = kYyJL6z;
            String str2 = "E";
            try {
                m4 nccOKIk2y = n4.nccOKIk2y();
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).wG8XtF(str);
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).efpUr("0.933379543");
                String packageName = context.getPackageName();
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).wDcZsq(packageName);
                long currentTimeMillis = (System.currentTimeMillis() - j) / 1000;
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).rDKpR1(currentTimeMillis);
                long currentTimeMillis2 = System.currentTimeMillis() / 1000;
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).YjE2wtb2(currentTimeMillis2);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mQ8Xg)).booleanValue()) {
                    try {
                        Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                        if (signatureArr != null && signatureArr.length > 0) {
                            byte[] digest = MessageDigest.getInstance("SHA-1").digest(signatureArr[0].toByteArray());
                            StringBuilder sb = new StringBuilder();
                            for (byte Ads_b : digest) {
                                String hexString = Integer.toHexString(Ads_b & 255);
                                if (hexString.length() == 1) {
                                    sb.append('0');
                                }
                                sb.append(hexString);
                            }
                            str2 = Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 11);
                        }
                    } catch (Exception unused3) {
                    }
                    nccOKIk2y.whjgU();
                    ((n4) nccOKIk2y.AAWjF6fH).lfEweIeJ(str2);
                }
                try {
                    long j2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                    nccOKIk2y.whjgU();
                    ((n4) nccOKIk2y.AAWjF6fH).JDp16(j2);
                } catch (PackageManager.NameNotFoundException unused4) {
                    nccOKIk2y.whjgU();
                    ((n4) nccOKIk2y.AAWjF6fH).JDp16(-1L);
                }
                j5 whjgU = o5.whjgU(null, ((n4) nccOKIk2y.ezDzCv6()).whjgU());
                whjgU.whjgU();
                ((k5) whjgU.AAWjF6fH).YjE2wtb2(5);
                whjgU.whjgU();
                ((k5) whjgU.AAWjF6fH).wDcZsq(2);
                return Base64.encodeToString(((k5) whjgU.ezDzCv6()).whjgU(), 11);
            } catch (UnsupportedEncodingException | GeneralSecurityException unused5) {
                return Integer.toString(7);
            }
        }
    }

    public final UI_a6 wZgCypW() {
        return ((!this.yzolvGg || this.ETXmI) ? this.LjzdkTaiR : 1) == 2 ? (UI_a6) this.QVd7WzeM.get() : (UI_a6) this.AAWjF6fH.get();
    }

    @Override // defpackage.UI_a6
    public final void whjgU(MotionEvent motionEvent) {
        UI_a6 wZgCypW = wZgCypW();
        if (wZgCypW == null) {
            this.ADIKda.add(new Object[]{motionEvent});
            return;
        }
        yzolvGg();
        try {
            wZgCypW.whjgU(motionEvent);
        } catch (NullPointerException unused) {
        }
    }

    public final void yzolvGg() {
        UI_a6 wZgCypW = wZgCypW();
        Vector vector = this.ADIKda;
        if (vector.isEmpty() || wZgCypW == null) {
            return;
        }
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            Object[] objArr = (Object[]) it.next();
            try {
                int length = objArr.length;
                if (length == 1) {
                    wZgCypW.whjgU((MotionEvent) objArr[0]);
                } else if (length == 3) {
                    wZgCypW.f6rOkeW(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
                }
            } catch (NullPointerException unused) {
            }
        }
        vector.clear();
    }
}
