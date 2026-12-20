package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.webkit.WebView;
import java.Ads_io.PrintWriter;
import java.Ads_io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class bn implements dn {
    public static dn LjzdkTaiR;
    public static dn O6GpiiET;
    public static Boolean kYyJL6z;
    public static final Object rGxYDgGQl = new Object();
    public static dn v1apS;
    public final Object AAWjF6fH;
    public boolean ADIKda;
    public final Object ETXmI;
    public Object K9OlLG;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public Object VqSO4Lt;
    public Object qLct9R1Ik;
    public Object rj2oTU;
    public final Object wZgCypW;
    public final Object yzolvGg;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bn(Context context, vQk05GH vqk05gh) {
        PackageInfo packageInfo;
        qc qcVar;
        g5 g5Var;
        String str;
        this.AAWjF6fH = new Object();
        this.ETXmI = new WeakHashMap();
        this.yzolvGg = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new y9q3WS4ut()));
        this.qLct9R1Ik = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.QVd7WzeM = context;
        this.LyrUgTu = vqk05gh;
        String str2 = null;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UyMHhyIR3)).booleanValue()) {
            PtZjJ ptZjJ = pj0.whjgU;
            if (context != null && context.getApplicationInfo() != null) {
                try {
                    packageInfo = F2hTx.f6rOkeW(context).ezDzCv6(0, context.getApplicationInfo().packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                this.wZgCypW = packageInfo;
                qcVar = PoseTrack_tc.bUTzCtRc;
                g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    str = "unknown";
                } else {
                    PtZjJ ptZjJ2 = pj0.whjgU;
                    str = Locale.getDefault().getCountry();
                }
                this.K9OlLG = str;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    str2 = "unknown";
                } else {
                    Context context2 = (Context) this.QVd7WzeM;
                    PtZjJ ptZjJ3 = pj0.whjgU;
                    if (context2 != null) {
                        try {
                            PackageInfo ezDzCv6 = F2hTx.f6rOkeW(context2).ezDzCv6(Token.CATCH, "com.android.vending");
                            if (ezDzCv6 != null) {
                                str2 = Integer.toString(ezDzCv6.versionCode);
                            }
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                }
                this.VqSO4Lt = str2;
                if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bYC1S3WX)).intValue() <= 0) {
                    this.rj2oTU = new HashSet();
                    return;
                }
                return;
            }
        }
        packageInfo = null;
        this.wZgCypW = packageInfo;
        qcVar = PoseTrack_tc.bUTzCtRc;
        g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
        }
        this.K9OlLG = str;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
        }
        this.VqSO4Lt = str2;
        if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bYC1S3WX)).intValue() <= 0) {
        }
    }

    public static dn ADIKda(Context context) {
        synchronized (rGxYDgGQl) {
            try {
                if (v1apS == null) {
                    qc qcVar = PoseTrack_tc.hATUL;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.A4AtsLm)).booleanValue() && context != null) {
                            v1apS = new bn(context, vQk05GH.f6rOkeW());
                        }
                    }
                    byte Ads_b = 0;
                    v1apS = new MLInfer_cn(Ads_b, Ads_b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v1apS;
    }

    public static dn HFMOOd6dn(Context context) {
        synchronized (rGxYDgGQl) {
            try {
                if (O6GpiiET == null) {
                    if (wZgCypW(context)) {
                        O6GpiiET = new bn(context, vQk05GH.f6rOkeW());
                    } else {
                        byte Ads_b = 0;
                        O6GpiiET = new MLInfer_cn(Ads_b, Ads_b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return O6GpiiET;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0017, B:10:0x0029, B:13:0x003d, B:15:0x0043, B:18:0x005e, B:19:0x0077, B:21:0x007e), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dn pCMOplmOO(Context context, vQk05GH vqk05gh) {
        boolean Ads_z;
        synchronized (rGxYDgGQl) {
            try {
                if (LjzdkTaiR == null) {
                    byte Ads_b = 0;
                    if (((Boolean) ud.ezDzCv6.udFZ2CUi()).booleanValue()) {
                        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.A4AtsLm)).booleanValue() || ((Boolean) ud.f6rOkeW.udFZ2CUi()).booleanValue()) {
                            Ads_z = true;
                            if (!wZgCypW(context)) {
                                bn bnVar = new bn(context, vqk05gh);
                                bnVar.K9OlLG();
                                Thread.setDefaultUncaughtExceptionHandler(new zm(bnVar, Thread.getDefaultUncaughtExceptionHandler(), 0));
                                LjzdkTaiR = bnVar;
                            } else if (!Ads_z || context == null) {
                                LjzdkTaiR = new MLInfer_cn(Ads_b, Ads_b);
                            } else {
                                bn bnVar2 = new bn(context, vqk05gh);
                                bnVar2.ADIKda = true;
                                bnVar2.K9OlLG();
                                Thread.setDefaultUncaughtExceptionHandler(new zm(bnVar2, Thread.getDefaultUncaughtExceptionHandler(), 0));
                                LjzdkTaiR = bnVar2;
                            }
                        }
                    }
                    Ads_z = false;
                    if (!wZgCypW(context)) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return LjzdkTaiR;
    }

    public static boolean wZgCypW(Context context) {
        if (context != null) {
            synchronized (rGxYDgGQl) {
                try {
                    if (kYyJL6z == null) {
                        kYyJL6z = Boolean.valueOf(Ads_k3.HFMOOd6dn.l844Z.nextInt(100) < ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zp1t5)).intValue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (kYyJL6z.booleanValue()) {
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.A4AtsLm)).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String yzolvGg(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    @Override // defpackage.dn
    public void AAWjF6fH(String str, Throwable th) {
        if (this.ADIKda) {
            return;
        }
        QVd7WzeM(th, str, 1.0f);
    }

    public void ETXmI(Runnable runnable) {
        O6GpiiET(new Graphics_d10(this, 18, runnable));
    }

    public void K9OlLG() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.AAWjF6fH) {
            ((WeakHashMap) this.ETXmI).put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new zm(this, thread.getUncaughtExceptionHandler(), 1));
    }

    public void LyrUgTu(Throwable th) {
        Context context;
        SharedPreferences sharedPreferences;
        HashSet hashSet = (HashSet) this.rj2oTU;
        if (th != null) {
            boolean Ads_z = false;
            boolean z2 = false;
            for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
                for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                    Ads_z |= pj0.wZgCypW(stackTraceElement.getClassName());
                    z2 |= bn.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            int intValue = ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bYC1S3WX)).intValue();
            if (intValue > 0) {
                if (hashSet.size() >= intValue) {
                    return;
                }
                String ul9uLJUM = pj0.ul9uLJUM(yzolvGg(th), "SHA-256");
                if (ul9uLJUM == null) {
                    ul9uLJUM = "";
                }
                if (hashSet.contains(ul9uLJUM)) {
                    return;
                } else {
                    hashSet.add(ul9uLJUM);
                }
            }
            if (!Ads_z || z2) {
                return;
            }
            if (!this.ADIKda) {
                AAWjF6fH("", th);
            }
            if (((AtomicBoolean) this.qLct9R1Ik).getAndSet(true) || !((Boolean) ud.ezDzCv6.udFZ2CUi()).booleanValue() || (sharedPreferences = (context = (Context) this.QVd7WzeM).getSharedPreferences("admob", 0)) == null) {
                return;
            }
            sharedPreferences.edit().putInt("crash_without_write", PoseTrack_hIZMnwM.j8bBm6Bc(context, "crash_without_write") + 1).commit();
        }
    }

    public void O6GpiiET(Runnable runnable) {
        ((Handler) ((ht0) this.AAWjF6fH).f6rOkeW()).post(new PMJX5iu(2, runnable));
    }

    @Override // defpackage.dn
    public void QVd7WzeM(Throwable th, String str, float f) {
        Throwable th2;
        String str2;
        boolean Ads_z;
        String str3;
        ActivityManager.MemoryInfo ADIKda;
        Context context = (Context) this.QVd7WzeM;
        if (this.ADIKda) {
            return;
        }
        PtZjJ ptZjJ = pj0.whjgU;
        if (((Boolean) ne.l844Z.udFZ2CUi()).booleanValue()) {
            th2 = th;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable th3 = th; th3 != null; th3 = th3.getCause()) {
                linkedList.push(th3);
            }
            th2 = null;
            while (!linkedList.isEmpty()) {
                Throwable th4 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th4.getStackTrace();
                boolean z2 = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.U1vIYi)).booleanValue() && stackTrace != null && stackTrace.length == 0 && pj0.wZgCypW(th4.getClass().getName());
                ArrayList arrayList = new ArrayList();
                arrayList.add(new StackTraceElement(th4.getClass().getName(), "<filtered>", "<filtered>", 1));
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (pj0.wZgCypW(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        z2 = true;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (!TextUtils.isEmpty(className) && (className.startsWith("android.") || className.startsWith("java."))) {
                            arrayList.add(stackTraceElement);
                        } else {
                            arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                        }
                    }
                }
                if (z2) {
                    th2 = th2 == null ? new Throwable(th4.getMessage()) : new Throwable(th4.getMessage(), th2);
                    th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
            }
        }
        if (th2 != null) {
            String name = th.getClass().getName();
            String yzolvGg = yzolvGg(th);
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.GrwSxj)).booleanValue() || (str2 = pj0.ul9uLJUM(yzolvGg(th), "SHA-256")) == null) {
                str2 = "";
            }
            double d = f;
            double random = Math.random();
            int i = f > TimelineKeyframeEngine.ezDzCv6 ? (int) (1.0f / f) : 1;
            if (random < d) {
                ArrayList arrayList2 = new ArrayList();
                try {
                    Ads_z = F2hTx.f6rOkeW(context).ul9uLJUM();
                } catch (Throwable unused) {
                    s90.l844Z();
                    Ads_z = false;
                }
                try {
                    str3 = context.getPackageName();
                } catch (Throwable unused2) {
                    s90.HFMOOd6dn("Cannot obtain package name, proceeding.");
                    str3 = "unknown";
                }
                Uri.Builder appendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(Ads_z)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
                String str4 = Build.MANUFACTURER;
                String str5 = Build.MODEL;
                if (!str5.startsWith(str4)) {
                    str5 = lwH0w.LyrUgTu(str4, " ", str5, new StringBuilder(String.valueOf(str4).length() + 1 + str5.length()));
                }
                Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("device", str5);
                vQk05GH vqk05gh = (vQk05GH) this.LyrUgTu;
                Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("js", vqk05gh.ADIKda).appendQueryParameter("appid", str3).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", yzolvGg);
                g5 g5Var = g5.l844Z;
                UI_SfPYoFu sfPYoFu = g5Var.f6rOkeW;
                Ads_sc scVar = g5Var.ezDzCv6;
                Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter("eids", TextUtils.join(",", sfPYoFu.kYyJL6z())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "982601081").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i)).appendQueryParameter("pb_tm", String.valueOf(ne.ezDzCv6.udFZ2CUi()));
                eOtbc5OOe.whjgU.getClass();
                Uri.Builder appendQueryParameter5 = appendQueryParameter4.appendQueryParameter("gmscv", String.valueOf(eOtbc5OOe.f6rOkeW(context))).appendQueryParameter("lite", true != vqk05gh.yzolvGg ? "0" : "1");
                if (!TextUtils.isEmpty(str2)) {
                    appendQueryParameter5.appendQueryParameter("hash", str2);
                }
                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.jum9Kn)).booleanValue() && (ADIKda = pj0.ADIKda(context)) != null) {
                    appendQueryParameter5.appendQueryParameter("available_memory", Long.toString(ADIKda.availMem));
                    appendQueryParameter5.appendQueryParameter("total_memory", Long.toString(ADIKda.totalMem));
                    appendQueryParameter5.appendQueryParameter("is_low_memory", true != ADIKda.lowMemory ? "0" : "1");
                }
                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.bUTzCtRc)).booleanValue()) {
                    String str6 = (String) this.K9OlLG;
                    if (!TextUtils.isEmpty(str6)) {
                        appendQueryParameter5.appendQueryParameter("countrycode", str6);
                    }
                    String str7 = (String) this.VqSO4Lt;
                    if (!TextUtils.isEmpty(str7)) {
                        appendQueryParameter5.appendQueryParameter("psv", str7);
                    }
                    PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                    if (currentWebViewPackage != null) {
                        appendQueryParameter5.appendQueryParameter("wvvc", Integer.toString(currentWebViewPackage.versionCode));
                        appendQueryParameter5.appendQueryParameter("wvvn", currentWebViewPackage.versionName);
                        appendQueryParameter5.appendQueryParameter("wvpn", currentWebViewPackage.packageName);
                    }
                }
                PackageInfo packageInfo = (PackageInfo) this.wZgCypW;
                if (packageInfo != null) {
                    appendQueryParameter5.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                    appendQueryParameter5.appendQueryParameter("appvn", packageInfo.versionName);
                }
                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.C2nVV)).booleanValue()) {
                    String AAWjF6fH = pj0.AAWjF6fH(context);
                    appendQueryParameter5.appendQueryParameter("uev", AAWjF6fH != null ? AAWjF6fH : "");
                }
                arrayList2.add(appendQueryParameter5.toString());
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((ExecutorService) this.yzolvGg).execute(new Ads_z71(new Net_w32(context, null), 25, (String) obj));
                }
            }
        }
    }

    public boolean UgSSdblux(Analytics_hLre3N hlre3n) {
        PoseTrack_oDNS4kQnt odns4kqnt = PoseTrack_oDNS4kQnt.yzolvGg;
        PoseTrack_tjtcvTYgF tjtcvtygf = (PoseTrack_tjtcvTYgF) this.QVd7WzeM;
        jzU7eHT jzu7eht = (jzU7eHT) this.ETXmI;
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) this.yzolvGg;
        boolean Ads_z = this.ADIKda;
        AtomicReference atomicReference = (AtomicReference) this.K9OlLG;
        try {
            int ordinal = ((PoseTrack_oDNS4kQnt) atomicReference.get()).ordinal();
            PoseTrack_oDNS4kQnt odns4kqnt2 = PoseTrack_oDNS4kQnt.ETXmI;
            switch (ordinal) {
                case 0:
                    throw new IllegalStateException("The paused composition Net_is invalid because Ads_of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    if (Ads_z) {
                        a9wpCYS.nccOKIk2y = 100;
                        a9wpCYS.u7AVZt5 = true;
                    }
                    try {
                        this.VqSO4Lt = jzu7eht.whjgU(tjtcvtygf, hlre3n, (HZG6iE9) this.LyrUgTu);
                        PoseTrack_oDNS4kQnt odns4kqnt3 = PoseTrack_oDNS4kQnt.QVd7WzeM;
                        if (!lwH0w.u7AVZt5(atomicReference, odns4kqnt3, odns4kqnt2)) {
                            brlA9J.whjgU("Unexpected state change from: " + odns4kqnt3 + " to: " + odns4kqnt2 + '.');
                        }
                        if (((Kbp5XgXS7) this.VqSO4Lt).HFMOOd6dn()) {
                            ul9uLJUM();
                        }
                        return ezDzCv6();
                    } finally {
                        if (Ads_z) {
                            a9wpCYS.LjzdkTaiR();
                        }
                    }
                case 3:
                    if (!lwH0w.u7AVZt5(atomicReference, odns4kqnt2, odns4kqnt)) {
                        brlA9J.whjgU("Unexpected state change from: " + odns4kqnt2 + " to: " + odns4kqnt + '.');
                    }
                    try {
                        this.VqSO4Lt = jzu7eht.yzolvGg(tjtcvtygf, hlre3n, (Kbp5XgXS7) this.VqSO4Lt);
                        if (((Kbp5XgXS7) this.VqSO4Lt).HFMOOd6dn()) {
                            ul9uLJUM();
                        }
                        return ezDzCv6();
                    } finally {
                        if (!lwH0w.u7AVZt5(atomicReference, odns4kqnt, odns4kqnt2)) {
                            brlA9J.whjgU("Unexpected state change from: " + odns4kqnt + " to: " + odns4kqnt2 + '.');
                        }
                    }
                case 4:
                    PoseTrack_ozfQRXd.ul9uLJUM("Recursive call to resume()");
                    throw new FVZOGnye(2, (byte) 0);
                case 5:
                    throw new IllegalStateException("Pausable composition Net_is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new FVZOGnye(false);
            }
        } catch (Exception e) {
            atomicReference.set(PoseTrack_oDNS4kQnt.ADIKda);
            throw e;
        }
    }

    public List VqSO4Lt() {
        dFMsijD dfmsijd;
        boolean isAvailable;
        Spatializer spatializer;
        boolean isEnabled;
        List spatializedChannelMasks;
        int i = Build.VERSION.SDK_INT;
        if (i < 32 || (dfmsijd = (dFMsijD) this.K9OlLG) == null) {
            d41 d41Var = h41.AAWjF6fH;
            return l51.yzolvGg;
        }
        Spatializer spatializer2 = (Spatializer) dfmsijd.AAWjF6fH;
        if (spatializer2 != null && dfmsijd.ADIKda) {
            isAvailable = spatializer2.isAvailable();
            if (isAvailable && (spatializer = (Spatializer) dfmsijd.AAWjF6fH) != null) {
                isEnabled = spatializer.isEnabled();
                if (isEnabled) {
                    if (i < 36) {
                        return h41.VqSO4Lt(252);
                    }
                    Spatializer spatializer3 = (Spatializer) dfmsijd.AAWjF6fH;
                    spatializer3.getClass();
                    spatializedChannelMasks = hz.ezDzCv6(spatializer3).getSpatializedChannelMasks();
                    return spatializedChannelMasks;
                }
            }
        }
        d41 d41Var2 = h41.AAWjF6fH;
        return l51.yzolvGg;
    }

    public boolean ezDzCv6() {
        return ((PoseTrack_oDNS4kQnt) ((AtomicReference) this.K9OlLG).get()).compareTo(PoseTrack_oDNS4kQnt.LyrUgTu) >= 0;
    }

    public void f6rOkeW() {
        AtomicReference atomicReference = (AtomicReference) this.K9OlLG;
        try {
            switch (((PoseTrack_oDNS4kQnt) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition Net_is invalid because Ads_of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    whjgU();
                    PoseTrack_oDNS4kQnt odns4kqnt = PoseTrack_oDNS4kQnt.LyrUgTu;
                    PoseTrack_oDNS4kQnt odns4kqnt2 = PoseTrack_oDNS4kQnt.wZgCypW;
                    if (lwH0w.u7AVZt5(atomicReference, odns4kqnt, odns4kqnt2)) {
                        return;
                    }
                    brlA9J.whjgU("Unexpected state change from: " + odns4kqnt + " to: " + odns4kqnt2 + '.');
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new FVZOGnye(false);
            }
        } catch (Exception e) {
            atomicReference.set(PoseTrack_oDNS4kQnt.ADIKda);
            throw e;
        }
    }

    public void l844Z() {
        AtomicReference atomicReference = (AtomicReference) this.K9OlLG;
        Object obj = atomicReference.get();
        PoseTrack_oDNS4kQnt odns4kqnt = PoseTrack_oDNS4kQnt.ETXmI;
        if (obj == odns4kqnt) {
            return;
        }
        PoseTrack_oDNS4kQnt odns4kqnt2 = PoseTrack_oDNS4kQnt.LyrUgTu;
        if (lwH0w.u7AVZt5(atomicReference, odns4kqnt2, odns4kqnt)) {
            return;
        }
        brlA9J.whjgU("Unexpected state change from: " + odns4kqnt2 + " to: " + odns4kqnt + '.');
    }

    public void qLct9R1Ik(u02 u02Var) {
        if (!this.ADIKda || u02Var.equals((u02) this.VqSO4Lt)) {
            return;
        }
        this.VqSO4Lt = u02Var;
        p32 p32Var = (p32) ((Billing_jm) this.AAWjF6fH).AAWjF6fH;
        p32Var.l844Z();
        u02 u02Var2 = p32Var.l844Z;
        if (u02Var2 == null || u02Var.equals(u02Var2)) {
            return;
        }
        p32Var.l844Z = u02Var;
        kc0 kc0Var = p32Var.ezDzCv6;
        if (kc0Var != null) {
            kc0Var.ezDzCv6(-1, lz1.AAWjF6fH);
            kc0Var.ul9uLJUM();
        }
    }

    public void rGxYDgGQl() {
        Iterator it = ((CopyOnWriteArrayList) this.yzolvGg).iterator();
        while (it.hasNext()) {
            tdjJqA9 tdjjqa9 = (tdjJqA9) it.next();
            ((Handler) ((ht0) tdjjqa9.whjgU.AAWjF6fH).f6rOkeW()).post(new Net_rs0(22, tdjjqa9));
        }
    }

    public void rj2oTU() {
        List VqSO4Lt = VqSO4Lt();
        Context context = (Context) this.QVd7WzeM;
        kz kzVar = (kz) this.rj2oTU;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.qLct9R1Ik;
        l51 l51Var = u02.l844Z;
        qLct9R1Ik(u02.f6rOkeW(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), kzVar, audioDeviceInfo, VqSO4Lt));
    }

    public void ul9uLJUM() {
        AtomicReference atomicReference = (AtomicReference) this.K9OlLG;
        PoseTrack_oDNS4kQnt odns4kqnt = PoseTrack_oDNS4kQnt.ETXmI;
        PoseTrack_oDNS4kQnt odns4kqnt2 = PoseTrack_oDNS4kQnt.LyrUgTu;
        if (lwH0w.u7AVZt5(atomicReference, odns4kqnt, odns4kqnt2)) {
            return;
        }
        brlA9J.whjgU("Unexpected state change from: " + odns4kqnt + " to: " + odns4kqnt2 + '.');
    }

    public void whjgU() {
        synchronized (this.AAWjF6fH) {
            try {
                ((AfPiZ) this.rj2oTU).f6rOkeW((UI_Yo2Pv) this.wZgCypW, (PoseTrack_d2cKHXQx) this.qLct9R1Ik);
                ((PoseTrack_d2cKHXQx) this.qLct9R1Ik).ezDzCv6();
                ((PoseTrack_d2cKHXQx) this.qLct9R1Ik).ul9uLJUM();
            } finally {
                ((PoseTrack_d2cKHXQx) this.qLct9R1Ik).whjgU();
                ((PoseTrack_tjtcvTYgF) this.QVd7WzeM).u7AVZt5 = null;
            }
        }
    }

    public bn(Context context, String str, Intent intent, f5 f5Var) {
        this.ETXmI = new ArrayList();
        this.yzolvGg = new CopyOnWriteArrayList();
        this.QVd7WzeM = context;
        this.K9OlLG = str;
        this.LyrUgTu = intent;
        this.wZgCypW = f5Var;
        this.AAWjF6fH = EffectDef_z3JbSK.rGxYDgGQl(new f91(str, 5));
        this.VqSO4Lt = new YWP8n3(1, this);
    }

    public bn(Context context, Billing_jm jmVar, kz kzVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.QVd7WzeM = applicationContext;
        this.AAWjF6fH = jmVar;
        this.rj2oTU = kzVar;
        this.qLct9R1Ik = audioDeviceInfo;
        String str = to0.f6rOkeW;
        Looper myLooper = Looper.myLooper();
        Handler handler = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper, null);
        this.ETXmI = handler;
        this.yzolvGg = new x02(this);
        this.LyrUgTu = new YBWyI1m(8, this);
        l51 l51Var = u02.l844Z;
        String str2 = Build.MANUFACTURER;
        Uri uriFor = (str2.equals("Amazon") || str2.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.wZgCypW = uriFor != null ? new z02(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public bn(PoseTrack_tjtcvTYgF tjtcvtygf, jzU7eHT jzu7eht, PoseTrack_A9wpCYS a9wpCYS, p0kxOuM p0kxoum, HZG6iE9 hZG6iE9, boolean Ads_z, UI_Yo2Pv yo2Pv, Object obj) {
        this.QVd7WzeM = tjtcvtygf;
        this.ETXmI = jzu7eht;
        this.yzolvGg = a9wpCYS;
        this.LyrUgTu = hZG6iE9;
        this.ADIKda = Ads_z;
        this.wZgCypW = yo2Pv;
        this.AAWjF6fH = obj;
        this.K9OlLG = new AtomicReference(PoseTrack_oDNS4kQnt.QVd7WzeM);
        Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
        kbp5XgXS7.getClass();
        this.VqSO4Lt = kbp5XgXS7;
        PoseTrack_d2cKHXQx d2ckhxqx = new PoseTrack_d2cKHXQx();
        d2ckhxqx.HFMOOd6dn(p0kxoum, a9wpCYS.wDcZsq());
        this.qLct9R1Ik = d2ckhxqx;
        this.rj2oTU = new AfPiZ(yo2Pv.QVd7WzeM);
    }
}
