package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import androidx.webkit.ProfileStore;
import java.Ads_io.IOException;
import java.Ads_io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Queue;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final /* synthetic */ class Net_uc implements Runnable {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Net_uc() {
        this.ADIKda = 29;
    }

    private final void UgSSdblux() {
        n10 n10Var = (n10) this.AAWjF6fH;
        synchronized (n10Var) {
            int i = s90.whjgU;
            s90.ul9uLJUM("Timeout waiting for show call succeed to be called.");
            n10Var.pKfbhz1(new q40("Timeout for show call succeed."));
            n10Var.ETXmI = true;
        }
    }

    private final /* synthetic */ void ezDzCv6() {
        g00 g00Var = (g00) this.AAWjF6fH;
        PoseTrack_hIZMnwM.lfEweIeJ(g00Var.QVd7WzeM);
        g00Var.K9OlLG = true;
    }

    private final void f6rOkeW() {
        UI_yx yxVar = (UI_yx) this.AAWjF6fH;
        cg cgVar = yxVar.VqSO4Lt.ul9uLJUM;
        if (cgVar == null) {
            return;
        }
        try {
            mi miVar = (mi) yxVar.rj2oTU.ul9uLJUM();
            Pb4JcqXq pb4JcqXq = new Pb4JcqXq(yxVar.ETXmI);
            Parcel ZcicS = cgVar.ZcicS();
            o8.l844Z(ZcicS, miVar);
            o8.l844Z(ZcicS, pb4JcqXq);
            cgVar.WAs82OgJ(ZcicS, 1);
        } catch (RemoteException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    private final /* synthetic */ void l844Z() {
        w00 w00Var = (w00) this.AAWjF6fH;
        synchronized (w00Var.ADIKda) {
            try {
                if (w00Var.qLct9R1Ik) {
                    return;
                }
                w00Var.qLct9R1Ik = true;
                w00Var.f6rOkeW();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final /* synthetic */ void ul9uLJUM() {
        o00 o00Var = (o00) this.AAWjF6fH;
        synchronized (o00Var) {
            try {
                l81 l81Var = o00Var.LyrUgTu;
                if (l81Var.isDone()) {
                    return;
                }
                l81Var.ezDzCv6(Boolean.TRUE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final /* synthetic */ void whjgU() {
        ((ez) this.AAWjF6fH).ezDzCv6 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashMap linkedHashMap;
        String f6rOkeW;
        da0 da0Var;
        ActivityManager.MemoryInfo ADIKda;
        g5 g5Var;
        long longValue;
        long intValue;
        boolean booleanValue;
        g5 g5Var2;
        long j;
        long j2;
        long j3;
        long j4;
        ProfileStore profileStore;
        boolean Ads_z;
        i30 i30Var;
        mw mwVar;
        ProfileStore profileStore2 = null;
        boolean z2 = true;
        char c = 1;
        switch (this.ADIKda) {
            case 0:
                MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.AAWjF6fH;
                ujaf4f.getClass();
                while (true) {
                    try {
                        bd bdVar = (bd) ((ArrayBlockingQueue) ujaf4f.AAWjF6fH).take();
                        ad whjgU = bdVar.whjgU();
                        if (!TextUtils.isEmpty(whjgU.ADIKda)) {
                            LinkedHashMap linkedHashMap2 = (LinkedHashMap) ujaf4f.QVd7WzeM;
                            synchronized (bdVar.ezDzCv6) {
                                h32.YjE2wtb2.pCMOplmOO.f6rOkeW();
                                linkedHashMap = bdVar.whjgU;
                            }
                            ujaf4f.rj2oTU(ujaf4f.VqSO4Lt(linkedHashMap2, linkedHashMap), whjgU);
                        }
                    } catch (InterruptedException unused) {
                        int i = s90.whjgU;
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
            case 1:
                bn bnVar = (bn) ((ic2VA) this.AAWjF6fH).whjgU;
                if (((IInterface) bnVar.rj2oTU) != null) {
                    Log.isLoggable("ServiceConnMgrImpl", 4);
                    IInterface iInterface = (IInterface) bnVar.rj2oTU;
                    iInterface.getClass();
                    iInterface.asBinder().unlinkToDeath((YWP8n3) bnVar.VqSO4Lt, 0);
                    bnVar.rj2oTU = null;
                    bnVar.rGxYDgGQl();
                }
                bnVar.ADIKda = false;
                return;
            case 2:
                fd fdVar = (fd) this.AAWjF6fH;
                Context context = fdVar.ezDzCv6;
                if (fdVar.UgSSdblux != null || context == null || (f6rOkeW = w1fUr94ul.f6rOkeW(context)) == null || f6rOkeW.equals(context.getPackageName())) {
                    return;
                }
                fdVar.f6rOkeW = context.getApplicationContext();
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(f6rOkeW)) {
                    intent.setPackage(f6rOkeW);
                }
                context.bindService(intent, fdVar, 33);
                return;
            case 3:
                ((id) this.AAWjF6fH).ul9uLJUM();
                return;
            case 4:
                ((sg) this.AAWjF6fH).f6rOkeW();
                return;
            case 5:
                JCr8p jCr8p = (JCr8p) this.AAWjF6fH;
                if (((Ads_ca) jCr8p.ADIKda) == null) {
                    return;
                }
                ((Ads_ca) jCr8p.ADIKda).wZgCypW();
                Binder.flushPendingCommands();
                return;
            case 6:
                try {
                    ((Billing_rcvRrKq) ((Analytics_xm) this.AAWjF6fH).QVd7WzeM).wG8XtF.ADIKda();
                    return;
                } catch (Throwable unused2) {
                    Billing_xl.pCMOplmOO("BillingClient");
                    return;
                }
            case 7:
                il ilVar = (il) this.AAWjF6fH;
                Billing_rcvRrKq rcvrrkq = ilVar.l844Z;
                rcvrrkq.efpUr(0);
                BemFWjc bemFWjc = Billing_l20.QVd7WzeM;
                rcvrrkq.nccOKIk2y(24, ilVar.ul9uLJUM, bemFWjc);
                ilVar.ul9uLJUM(bemFWjc);
                return;
            case 8:
                ((AtomicBoolean) ((Ads_VXsn68o) this.AAWjF6fH).LyrUgTu).set(false);
                return;
            case 9:
                ((AtomicBoolean) this.AAWjF6fH).getAndSet(true);
                return;
            case 10:
                hq hqVar = (hq) this.AAWjF6fH;
                while (hqVar.l844Z.get()) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    UI_d22.ETXmI.post(new Net_uc(9, atomicBoolean));
                    try {
                        Thread.sleep(hqVar.UgSSdblux);
                        if (!atomicBoolean.get()) {
                            qc qcVar = PoseTrack_tc.SWovo0uRZ;
                            Ads_sc scVar = g5.l844Z.ezDzCv6;
                            if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() && (da0Var = hqVar.whjgU) != null) {
                                Analytics_xm f6rOkeW2 = da0Var.f6rOkeW();
                                f6rOkeW2.kYyJL6z("action", "panr");
                                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.zs92pkwM)).booleanValue() && (ADIKda = pj0.ADIKda(hqVar.ezDzCv6)) != null) {
                                    f6rOkeW2.kYyJL6z("mem_avl", String.valueOf(ADIKda.availMem));
                                    f6rOkeW2.kYyJL6z("mem_tt", String.valueOf(ADIKda.totalMem));
                                    f6rOkeW2.kYyJL6z("low_m", true != ADIKda.lowMemory ? "0" : "1");
                                }
                                f6rOkeW2.rDKpR1();
                            }
                            if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.iUuhCJp)).booleanValue()) {
                                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                                GWv0u gWv0u = new GWv0u("Potential ANR detected", 12);
                                gWv0u.setStackTrace(stackTrace);
                                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.xSHCvGQ)).booleanValue()) {
                                    bn.ADIKda(hqVar.ezDzCv6).QVd7WzeM(gWv0u, "AnrWatchdog", ((Integer) scVar.f6rOkeW(PoseTrack_tc.u7QQRBvi)).intValue() / 100.0f);
                                } else {
                                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AnrWatchdog", gWv0u);
                                }
                            }
                        }
                        do {
                            try {
                                Thread.sleep(hqVar.HFMOOd6dn);
                            } catch (InterruptedException unused3) {
                                Thread.currentThread().interrupt();
                            }
                        } while (!atomicBoolean.get());
                    } catch (InterruptedException unused4) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                return;
            case 11:
                ((xq) this.AAWjF6fH).ETXmI();
                return;
            case 12:
                h32.YjE2wtb2.efpUr.ADIKda.remove((ur) this.AAWjF6fH);
                return;
            case 13:
                gs gsVar = (gs) this.AAWjF6fH;
                String rGxYDgGQl = gs.rGxYDgGQl(gsVar.yzolvGg);
                try {
                    qc qcVar2 = PoseTrack_tc.nATouEU;
                    g5Var = g5.l844Z;
                    longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(qcVar2)).longValue() * 1000;
                    intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.efpUr)).intValue();
                    booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue();
                } catch (Exception e) {
                    String str = gsVar.yzolvGg;
                    String message = e.getMessage();
                    String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str, " Exception: ", message);
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn(wZgCypW);
                    h32.YjE2wtb2.pCMOplmOO.l844Z("VideoStreamExoPlayerCache.preload", e);
                    gsVar.HFMOOd6dn();
                    gsVar.qLct9R1Ik(gsVar.yzolvGg, rGxYDgGQl, "error", gs.O6GpiiET(e, "error"));
                }
                synchronized (gsVar) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    if (System.currentTimeMillis() - gsVar.VqSO4Lt > longValue) {
                        StringBuilder sb = new StringBuilder(String.valueOf(longValue).length() + 27);
                        sb.append("Timeout reached. Limit: ");
                        sb.append(longValue);
                        sb.append(" ms");
                        throw new IOException(sb.toString());
                    }
                    if (gsVar.LyrUgTu) {
                        throw new IOException("Abort requested before buffering finished. ");
                    }
                    if (!gsVar.wZgCypW) {
                        ry1 ry1Var = gsVar.ETXmI.wZgCypW;
                        if (!(ry1Var != null)) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long A18VK = ry1Var.A18VK();
                        if (A18VK > 0) {
                            long ISKYepzJ = gsVar.ETXmI.wZgCypW.ISKYepzJ();
                            if (ISKYepzJ != gsVar.qLct9R1Ik) {
                                boolean z3 = ISKYepzJ > 0;
                                g5Var2 = g5Var;
                                String str2 = gsVar.yzolvGg;
                                if (booleanValue) {
                                    rs rsVar = gsVar.ETXmI;
                                    j4 = (rsVar.efpUr == null || !rsVar.efpUr.kYyJL6z) ? rsVar.rj2oTU : 0L;
                                } else {
                                    j4 = -1;
                                }
                                j = ISKYepzJ;
                                j2 = intValue;
                                j3 = A18VK;
                                pj0.whjgU.post(new xr(gsVar, str2, rGxYDgGQl, j, j3, j4, booleanValue ? gsVar.ETXmI.K9OlLG() : -1L, booleanValue ? gsVar.ETXmI.VqSO4Lt() : -1L, z3, rs.YjE2wtb2.get(), rs.wDcZsq.get()));
                                gsVar.qLct9R1Ik = j;
                            } else {
                                j = ISKYepzJ;
                                j2 = intValue;
                                j3 = A18VK;
                                g5Var2 = g5Var;
                            }
                            if (j >= j3) {
                                pj0.whjgU.post(new bs(gsVar, gsVar.yzolvGg, rGxYDgGQl, j3));
                            } else if (gsVar.ETXmI.rj2oTU >= j2 && j > 0) {
                            }
                        } else {
                            g5Var2 = g5Var;
                        }
                        UI_d22.ETXmI.postDelayed(new Net_uc(13, gsVar), ((Long) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.OR3ZV9Ue)).longValue());
                        return;
                    }
                    h32.YjE2wtb2.efpUr.ADIKda.remove(gsVar.K9OlLG);
                    return;
                }
            case 14:
                UI_lt ltVar = ((Graphics_xt) this.AAWjF6fH).ADIKda;
                UI_l8wZe l8wze = ltVar.ADIKda.VIhQS3;
                l8wze.ezDzCv6 = true;
                if (l8wze.whjgU) {
                    l8wze.whjgU();
                }
                UI_qPOQV9uC nRQYckxJL = ltVar.ADIKda.nRQYckxJL();
                if (nRQYckxJL != null) {
                    nRQYckxJL.rGxYDgGQl.removeView(nRQYckxJL.LyrUgTu);
                    nRQYckxJL.HEa3aGKs(true);
                    return;
                }
                return;
            case 15:
                int i3 = Graphics_xt.udFZ2CUi;
                MLInfer_uJAF4F f6rOkeW3 = h32.YjE2wtb2.pCMOplmOO.f6rOkeW();
                String str3 = (String) this.AAWjF6fH;
                if (((HashSet) f6rOkeW3.K9OlLG).contains(str3)) {
                    return;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("sdkVersion", (String) f6rOkeW3.wZgCypW);
                linkedHashMap3.put("Ads_ue", str3);
                f6rOkeW3.rj2oTU(f6rOkeW3.VqSO4Lt((LinkedHashMap) f6rOkeW3.QVd7WzeM, linkedHashMap3), null);
                return;
            case 16:
                UI_ap apVar = h32.YjE2wtb2.kYyJL6z;
                MLInfer_pr0 pr0Var = ((le0) this.AAWjF6fH).f6rOkeW;
                apVar.getClass();
                UI_ap.VqSO4Lt(new ie0(pr0Var, c == true ? 1 : 0));
                return;
            case 17:
                iu iuVar = (iu) this.AAWjF6fH;
                da0 da0Var2 = iuVar.whjgU;
                h32.YjE2wtb2.QVd7WzeM.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                bu buVar = iuVar.f6rOkeW;
                buVar.getClass();
                if (!PoseTrack_m6rBuRHqC.rj2oTU("MULTI_PROFILE")) {
                    int i4 = s90.whjgU;
                    s90.ezDzCv6("WebViewFeature.MULTI_PROFILE Net_is not supported");
                    return;
                }
                try {
                    profileStore = (ProfileStore) ProfileStore.class.getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e2) {
                    String valueOf = String.valueOf(e2.getMessage());
                    int i5 = s90.whjgU;
                    s90.ezDzCv6("Unable to get ProfileStore instance: ".concat(valueOf));
                    try {
                        profileStore = (ProfileStore) Class.forName("androidx.webkit.ProfileStore$-CC").getDeclaredMethod("getInstance", null).invoke(null, null);
                    } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e3) {
                        s90.ezDzCv6("Unable to get ProfileStore instance: ".concat(String.valueOf(e3.getMessage())));
                    }
                }
                profileStore2 = profileStore;
                if (profileStore2 == null) {
                    int i6 = s90.whjgU;
                    s90.HFMOOd6dn("WebViewCompat failure: No instance");
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UQmw74)).booleanValue()) {
                        Analytics_xm f6rOkeW4 = da0Var2.f6rOkeW();
                        f6rOkeW4.kYyJL6z("action", "webview_p_f");
                        f6rOkeW4.kYyJL6z("webview_p_f", "No instance");
                        f6rOkeW4.nccOKIk2y();
                        return;
                    }
                    return;
                }
                buVar.f6rOkeW = profileStore2.getOrCreateProfile("GMA_WEBVIEW_PROFILE");
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UQmw74)).booleanValue()) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                    Analytics_xm f6rOkeW5 = da0Var2.f6rOkeW();
                    f6rOkeW5.kYyJL6z("action", "webview_p_l");
                    f6rOkeW5.kYyJL6z("webview_p_l", Long.toString(elapsedRealtime2));
                    f6rOkeW5.nccOKIk2y();
                    return;
                }
                return;
            case 18:
                ((ku) this.AAWjF6fH).whjgU();
                return;
            case 19:
                Ads_nv nvVar = (Ads_nv) this.AAWjF6fH;
                AtomicReference atomicReference = nvVar.QVd7WzeM;
                String str4 = (String) nvVar.f6rOkeW.get();
                if (str4 == null) {
                    return;
                }
                int size = ((Queue) atomicReference.get()).size();
                for (int i7 = 0; i7 < size; i7++) {
                    em1 em1Var = (em1) ((Queue) atomicReference.get()).poll();
                    if (em1Var != null) {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URI(str4).toURL().openConnection();
                            httpURLConnection.setRequestProperty("User-Agent", WebSettings.getDefaultUserAgent(nvVar.whjgU));
                            httpURLConnection.setConnectTimeout(10000);
                            httpURLConnection.setReadTimeout(30000);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setRequestProperty("Content-Type", "application/protobuf");
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            int ezDzCv6 = em1Var.ezDzCv6();
                            Logger logger = yz1.wZgCypW;
                            if (ezDzCv6 > 4096) {
                                ezDzCv6 = 4096;
                            }
                            yz1 yz1Var = new yz1(outputStream, ezDzCv6);
                            em1Var.f6rOkeW(yz1Var);
                            if (yz1Var.yzolvGg > 0) {
                                yz1Var.YjE2wtb2();
                            }
                            int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode != 200 && responseCode != 204) {
                                if (httpURLConnection.getErrorStream() != null) {
                                    new Scanner(httpURLConnection.getErrorStream()).useDelimiter("\\A").next();
                                }
                                ((Queue) atomicReference.get()).add(em1Var);
                            }
                        } catch (IOException e4) {
                            "Fail to ping metrics reporting URL: ".concat(String.valueOf(e4.getMessage()));
                            ((Queue) atomicReference.get()).add(em1Var);
                        } catch (URISyntaxException e5) {
                            e5.getMessage();
                        }
                    }
                }
                return;
            case 20:
                ec0 ec0Var = (ec0) this.AAWjF6fH;
                ec0Var.getClass();
                try {
                    ms1 ms1Var = ec0Var.ul9uLJUM;
                    ms1Var.ADIKda();
                    synchronized (ms1Var.f6rOkeW) {
                        Ads_z = ms1Var.JDp16;
                    }
                    if (Ads_z) {
                        return;
                    }
                    dc0 dc0Var = ec0Var.whjgU;
                    dc0Var.whjgU = new Graphics_o35Jb(dc0Var.f6rOkeW);
                    dc0Var.f6rOkeW(new z30(ec0Var));
                    return;
                } catch (Exception PoseTrack_e6) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DljGSvp)).booleanValue()) {
                        if (ec0Var.UgSSdblux == null) {
                            ec0Var.UgSSdblux = bn.ADIKda(ec0Var.f6rOkeW);
                        }
                        ec0Var.UgSSdblux.AAWjF6fH("InstallReferrerUnsampled.initializeAndReport", PoseTrack_e6);
                        return;
                    } else {
                        if (ec0Var.l844Z == null) {
                            ec0Var.l844Z = bn.HFMOOd6dn(ec0Var.f6rOkeW);
                        }
                        ec0Var.l844Z.AAWjF6fH("InstallReferrer.initializeAndReport", PoseTrack_e6);
                        return;
                    }
                }
            case 21:
                ((jx) this.AAWjF6fH).whjgU.ul9uLJUM.QVd7WzeM();
                return;
            case 22:
                ox oxVar = ((jx) this.AAWjF6fH).whjgU.ul9uLJUM;
                synchronized (oxVar) {
                    oxVar.whjgU();
                    oxVar.VqSO4Lt = true;
                }
                return;
            case 23:
                f6rOkeW();
                return;
            case 24:
                whjgU();
                return;
            case 25:
                ezDzCv6();
                return;
            case 26:
                ul9uLJUM();
                return;
            case 27:
                l844Z();
                return;
            case 28:
                UgSSdblux();
                return;
            default:
                s40 s40Var = (s40) this.AAWjF6fH;
                if (s40Var == null || (i30Var = s40Var.K9OlLG) == null) {
                    return;
                }
                this.AAWjF6fH = null;
                if (i30Var.isDone()) {
                    Object obj = s40Var.ADIKda;
                    if (obj == null) {
                        if (i30Var.isDone()) {
                            if (fx.wZgCypW.jFnKp(s40Var, null, s40.pCMOplmOO(i30Var))) {
                                s40.AAWjF6fH(s40Var);
                                return;
                            }
                            return;
                        }
                        lw lwVar = new lw(s40Var, i30Var);
                        if (fx.wZgCypW.jFnKp(s40Var, null, lwVar)) {
                            try {
                                i30Var.UgSSdblux(lwVar, vz.ADIKda);
                                return;
                            } catch (Throwable th) {
                                try {
                                    mwVar = new mw(th);
                                } catch (Error | Exception unused5) {
                                    mwVar = mw.whjgU;
                                }
                                fx.wZgCypW.jFnKp(s40Var, lwVar, mwVar);
                                return;
                            }
                        }
                        obj = s40Var.ADIKda;
                    }
                    if (obj instanceof kw) {
                        i30Var.cancel(((kw) obj).f6rOkeW);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = s40Var.VqSO4Lt;
                    s40Var.VqSO4Lt = null;
                    String str5 = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str5 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (fx.wZgCypW.jFnKp(s40Var, null, new mw(new i40(str5, 0)))) {
                                s40.AAWjF6fH(s40Var);
                            }
                            throw th2;
                        }
                    }
                    if (fx.wZgCypW.jFnKp(s40Var, null, new mw(new i40(str5 + ": " + i30Var.toString(), 0)))) {
                        s40.AAWjF6fH(s40Var);
                    }
                    return;
                } finally {
                    i30Var.cancel(true);
                }
        }
    }

    public /* synthetic */ Net_uc(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }
}
