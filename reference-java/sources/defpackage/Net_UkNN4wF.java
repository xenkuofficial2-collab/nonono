package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.Ads_io.BufferedReader;
import java.Ads_io.BufferedWriter;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.Ads_io.OutputStream;
import java.Ads_io.OutputStreamWriter;
import java.lang.Thread;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.JavaAdapter;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.tools.shell.Global;

/* loaded from: classes2.dex */
public final /* synthetic */ class Net_UkNN4wF implements Rkbbp, Ko0TMs, ZNNyVyLl, l3RCqHWn, zMWLs, Iq5AhYq, ContextAction, JMynTU3J, XGjaVQZv {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Net_UkNN4wF(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        return PoseTrack_RG1xsfDXV.wZgCypW((YziMe) this.AAWjF6fH);
    }

    public void ADIKda() {
        HZG6iE9 hZG6iE9 = (HZG6iE9) this.AAWjF6fH;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            PoseTrack_ZdhyOTyW9.pCMOplmOO = BVWVeKmIb.f8UnRI8(PoseTrack_ZdhyOTyW9.pCMOplmOO, hZG6iE9);
        }
    }

    @Override // defpackage.zMWLs
    public Object HFMOOd6dn(w42 w42Var) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 5:
                ((Runnable) obj).run();
                return PoseTrack_RG1xsfDXV.wZgCypW(null);
            case 6:
                return (w42) ((grGlwcCMe) obj).call();
            case 7:
            default:
                ((CountDownLatch) obj).countDown();
                return null;
            case 8:
                return (WmpTJLf) ((w42) obj).pCMOplmOO();
        }
    }

    @Override // defpackage.XGjaVQZv
    public w6bMYA UgSSdblux(ss89Nh ss89nh) {
        Context context = (Context) this.AAWjF6fH;
        String str = (String) ss89nh.AAWjF6fH;
        WorkMgr_w0 w0Var = (WorkMgr_w0) ss89nh.LyrUgTu;
        w0Var.getClass();
        if (str != null && str.length() != 0) {
            return new SNmDGsX(context, str, w0Var, true, true);
        }
        Analytics_hLre3N.wZgCypW("Must set a non-null database name to a configuration that uses the Ads_no backup directory.");
        return null;
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        long j;
        String str;
        String str2;
        String str3;
        Analytics_VTCCSLK vtccslk;
        int i;
        p2R7XI p2r7xi;
        String num;
        w42 w42Var;
        w42 QVd7WzeM;
        NetworkInfo activeNetworkInfo;
        y8Gazsl l844Z;
        long longVersionCode;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.AAWjF6fH;
        int i2 = CrashlyticsRegistrar.ul9uLJUM;
        long currentTimeMillis = System.currentTimeMillis();
        Analytics_xAHeaZ xaheaz = (Analytics_xAHeaZ) t1Var.f6rOkeW(Analytics_xAHeaZ.class);
        oPISZ opisz = (oPISZ) t1Var.f6rOkeW(oPISZ.class);
        llfS79duH AAWjF6fH = t1Var.AAWjF6fH(QbB3Yj.class);
        llfS79duH AAWjF6fH2 = t1Var.AAWjF6fH(kc5ja.class);
        llfS79duH AAWjF6fH3 = t1Var.AAWjF6fH(fUJkroJoT.class);
        ExecutorService executorService = (ExecutorService) t1Var.ADIKda(crashlyticsRegistrar.f6rOkeW);
        ExecutorService executorService2 = (ExecutorService) t1Var.ADIKda(crashlyticsRegistrar.whjgU);
        ExecutorService executorService3 = (ExecutorService) t1Var.ADIKda(crashlyticsRegistrar.ezDzCv6);
        xaheaz.f6rOkeW();
        Context context = xaheaz.f6rOkeW;
        String packageName = context.getPackageName();
        UI_un0 un0Var = new UI_un0(executorService, executorService2);
        Ads_VXsn68o vXsn68o = new Ads_VXsn68o();
        String str4 = ((gHCoHol9H) Graphics_yhKfRoIU.rGxYDgGQl.VIhQS3(context)).f6rOkeW;
        vXsn68o.ADIKda = str4;
        File filesDir = context.getFilesDir();
        vXsn68o.AAWjF6fH = filesDir;
        if (str4.isEmpty()) {
            j = currentTimeMillis;
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            j = currentTimeMillis;
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? EffectDef_wUzRf.Je7HgT(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        Ads_VXsn68o.l844Z(file);
        vXsn68o.QVd7WzeM = file;
        File file2 = new File(file, "open-sessions");
        Ads_VXsn68o.l844Z(file2);
        vXsn68o.ETXmI = file2;
        File file3 = new File(file, "reports");
        Ads_VXsn68o.l844Z(file3);
        vXsn68o.yzolvGg = file3;
        File file4 = new File(file, "priority-reports");
        Ads_VXsn68o.l844Z(file4);
        vXsn68o.LyrUgTu = file4;
        File file5 = new File(file, "native-reports");
        Ads_VXsn68o.l844Z(file5);
        vXsn68o.wZgCypW = file5;
        Graphics_VfGLH9F vfGLH9F = new Graphics_VfGLH9F(xaheaz);
        Analytics_VTCCSLK vtccslk2 = new Analytics_VTCCSLK(context, packageName, opisz, vfGLH9F);
        QbB3Yj qbB3Yj = new QbB3Yj(AAWjF6fH);
        OTe2Efpqy oTe2Efpqy = new OTe2Efpqy(AAWjF6fH2);
        fcNDybMR fcndybmr = new fcNDybMR(vfGLH9F, vXsn68o);
        XpT5l xpT5l = XpT5l.f6rOkeW;
        pM7cIXOB pm7cixob = pM7cIXOB.ADIKda;
        XpT5l xpT5l2 = XpT5l.f6rOkeW;
        nlSvfQ9z f6rOkeW = XpT5l.f6rOkeW(pm7cixob);
        if (f6rOkeW.whjgU != null) {
            pm7cixob.toString();
        } else {
            f6rOkeW.whjgU = fcndybmr;
            pm7cixob.toString();
            f6rOkeW.f6rOkeW.countDown();
        }
        Analytics_VTCCSLK vtccslk3 = vtccslk2;
        Context context2 = context;
        String str5 = str;
        final WorkMgr_xPpWBp xppwbp = new WorkMgr_xPpWBp(xaheaz, vtccslk3, qbB3Yj, vfGLH9F, new HT7MoQF2W(oTe2Efpqy), new HT7MoQF2W(oTe2Efpqy), vXsn68o, fcndybmr, new UI_uv0(13, AAWjF6fH3), un0Var);
        UI_un0 un0Var2 = (UI_un0) xppwbp.LyrUgTu;
        xaheaz.f6rOkeW();
        String str6 = xaheaz.ezDzCv6.whjgU;
        int rDKpR1 = EffectDef_wUzRf.rDKpR1(context2, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (rDKpR1 == 0) {
            rDKpR1 = EffectDef_wUzRf.rDKpR1(context2, "com.crashlytics.android.build_id", "string");
        }
        String string = rDKpR1 != 0 ? context2.getResources().getString(rDKpR1) : null;
        ArrayList arrayList = new ArrayList();
        int rDKpR12 = EffectDef_wUzRf.rDKpR1(context2, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int rDKpR13 = EffectDef_wUzRf.rDKpR1(context2, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int rDKpR14 = EffectDef_wUzRf.rDKpR1(context2, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (rDKpR12 == 0 || rDKpR13 == 0 || rDKpR14 == 0) {
            str3 = str6;
            vtccslk = vtccslk3;
            i = 3;
            String.format("Could not find resources: %d %d %d", Integer.valueOf(rDKpR12), Integer.valueOf(rDKpR13), Integer.valueOf(rDKpR14));
            Log.isLoggable(str5, 3);
        } else {
            String[] stringArray = context2.getResources().getStringArray(rDKpR12);
            String[] stringArray2 = context2.getResources().getStringArray(rDKpR13);
            String[] stringArray3 = context2.getResources().getStringArray(rDKpR14);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i3 = 0;
                while (i3 < stringArray3.length) {
                    int i4 = i3;
                    arrayList.add(new TGjiI(stringArray[i3], stringArray2[i3], stringArray3[i4]));
                    i3 = i4 + 1;
                    vtccslk3 = vtccslk3;
                    str6 = str6;
                }
                str3 = str6;
                vtccslk = vtccslk3;
                i = 3;
            } else {
                str3 = str6;
                vtccslk = vtccslk3;
                String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                i = 3;
                Log.isLoggable(str5, 3);
            }
        }
        Log.isLoggable(str5, i);
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            String str7 = ((TGjiI) obj).f6rOkeW;
            Log.isLoggable(str5, i);
        }
        Analytics_xm xmVar = new Analytics_xm(context2);
        try {
            String packageName2 = context2.getPackageName();
            String ul9uLJUM = vtccslk.ul9uLJUM();
            PackageInfo packageInfo = context2.getPackageManager().getPackageInfo(packageName2, 0);
            if (Build.VERSION.SDK_INT >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
                num = Long.toString(longVersionCode);
            } else {
                num = Integer.toString(packageInfo.versionCode);
            }
            String str8 = num;
            String str9 = packageInfo.versionName;
            if (str9 == null) {
                str9 = "0.0";
            }
            String str10 = str9;
            Net_bTOPMZH btopmzh = new Net_bTOPMZH(str3, string, arrayList, ul9uLJUM, packageName2, str8, str10, xmVar);
            String str11 = str3;
            Log.isLoggable(str5, 2);
            as1 as1Var = new as1(25);
            String ul9uLJUM2 = vtccslk.ul9uLJUM();
            QU1NFV qu1nfv = new QU1NFV(12);
            gUgBW1mY gugbw1my = new gUgBW1mY(9, qu1nfv);
            GLRender_qv0 qv0Var = new GLRender_qv0(vXsn68o);
            Locale locale = Locale.US;
            z81 z81Var = new z81(H6OWkXZ5h.VqSO4Lt("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str11, "/settings"), as1Var);
            String str12 = Build.MANUFACTURER;
            String str13 = Analytics_VTCCSLK.pCMOplmOO;
            String ETXmI = v9PYFr2V.ETXmI(str12.replaceAll(str13, ""), "/", Build.MODEL.replaceAll(str13, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str13, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str13, "");
            int rDKpR15 = EffectDef_wUzRf.rDKpR1(context2, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (rDKpR15 == 0) {
                rDKpR15 = EffectDef_wUzRf.rDKpR1(context2, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {rDKpR15 != 0 ? context2.getResources().getString(rDKpR15) : null, str11, str10, str8};
            ArrayList arrayList2 = new ArrayList();
            int i6 = 0;
            while (i6 < 4) {
                String str14 = strArr[i6];
                Context context3 = context2;
                if (str14 != null) {
                    arrayList2.add(str14.replace("-", "").toLowerCase(Locale.US));
                }
                i6++;
                context2 = context3;
            }
            Context context4 = context2;
            Collections.sort(arrayList2);
            StringBuilder sb2 = new StringBuilder();
            int size2 = arrayList2.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                sb2.append((String) obj2);
            }
            String sb3 = sb2.toString();
            String Je7HgT = sb3.length() > 0 ? EffectDef_wUzRf.Je7HgT(sb3) : null;
            final int Ads_i8 = 1;
            boolean Ads_z = false;
            final MLInfer_uJAF4F ujaf4f = new MLInfer_uJAF4F(context4, new zMijNvmXN(str11, ETXmI, replaceAll, replaceAll2, vtccslk, Je7HgT, str10, str8, H6OWkXZ5h.f6rOkeW(ul9uLJUM2 != null ? 4 : 1)), qu1nfv, gugbw1my, qv0Var, z81Var, vfGLH9F);
            AtomicReference atomicReference = (AtomicReference) ujaf4f.qLct9R1Ik;
            AtomicReference atomicReference2 = (AtomicReference) ujaf4f.VqSO4Lt;
            int UI_i9 = 11;
            if (!((Context) ujaf4f.AAWjF6fH).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zMijNvmXN) ujaf4f.QVd7WzeM).UgSSdblux) || (l844Z = ujaf4f.l844Z(1)) == null) {
                y8Gazsl l844Z2 = ujaf4f.l844Z(3);
                if (l844Z2 != null) {
                    atomicReference2.set(l844Z2);
                    ((pvwaZB) atomicReference.get()).ezDzCv6(l844Z2);
                }
                Graphics_VfGLH9F vfGLH9F2 = (Graphics_VfGLH9F) ujaf4f.K9OlLG;
                w42 w42Var2 = ((pvwaZB) vfGLH9F2.yzolvGg).f6rOkeW;
                synchronized (vfGLH9F2.QVd7WzeM) {
                    w42Var = ((pvwaZB) vfGLH9F2.ETXmI).f6rOkeW;
                }
                QVd7WzeM = Timeline_vOY1MgJ.vnhhF08tq(w42Var2, w42Var).QVd7WzeM((oTeQW) un0Var.AAWjF6fH, new Analytics_xm(ujaf4f, un0Var, Ads_z, UI_i9));
            } else {
                atomicReference2.set(l844Z);
                ((pvwaZB) atomicReference.get()).ezDzCv6(l844Z);
                QVd7WzeM = PoseTrack_RG1xsfDXV.wZgCypW(null);
            }
            QVd7WzeM.ezDzCv6(executorService3, new Analytics_hLre3N(8));
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Ads_VXsn68o vXsn68o2 = (Ads_VXsn68o) xppwbp.pCMOplmOO;
            Context context5 = (Context) xppwbp.f6rOkeW;
            boolean efpUr = EffectDef_wUzRf.efpUr(context5, "com.google.firebase.crashlytics.RequireBuildId", EffectDef_wUzRf.efpUr(context5, "com.crashlytics.RequireBuildId", true));
            String str15 = (String) btopmzh.AAWjF6fH;
            if (!efpUr) {
                Log.isLoggable(str5, 2);
            } else if (TextUtils.isEmpty(str15)) {
                Analytics_xd5R7wH.UgSSdblux("The Crashlytics build ID Net_is missing. This occurs when the Crashlytics Gradle plugin Net_is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            String str16 = new p6viW().f6rOkeW;
            try {
                int i10 = 3;
                xppwbp.l844Z = new WorkMgr_kKz4q("crash_marker", i10, vXsn68o2);
                xppwbp.ul9uLJUM = new WorkMgr_kKz4q("initialization_marker", i10, vXsn68o2);
                Ads_VXsn68o vXsn68o3 = new Ads_VXsn68o(str16, vXsn68o2, un0Var2);
                WorkMgr_kKz4q kkz4q = new WorkMgr_kKz4q(vXsn68o2);
                WorkMgr_kKz4q kkz4q2 = new WorkMgr_kKz4q(new hZLQl867K[]{new Graphics_eUIIUBuip(6)});
                UI_uv0 uv0Var = (UI_uv0) xppwbp.yzolvGg;
                uv0Var.getClass();
                ((llfS79duH) uv0Var.AAWjF6fH).f6rOkeW(new Net_UkNN4wF(UI_i9, new DsgP5lr(vXsn68o3)));
                xppwbp.UgSSdblux = new Analytics_TUrrQLH((Context) xppwbp.f6rOkeW, (Analytics_VTCCSLK) xppwbp.HFMOOd6dn, (Graphics_VfGLH9F) xppwbp.whjgU, (Ads_VXsn68o) xppwbp.pCMOplmOO, (WorkMgr_kKz4q) xppwbp.l844Z, btopmzh, vXsn68o3, kkz4q, Graphics_vIPEtc6.yzolvGg((Context) xppwbp.f6rOkeW, (Analytics_VTCCSLK) xppwbp.HFMOOd6dn, (Ads_VXsn68o) xppwbp.pCMOplmOO, btopmzh, kkz4q, vXsn68o3, kkz4q2, ujaf4f, (v01) xppwbp.ezDzCv6, (fcNDybMR) xppwbp.QVd7WzeM, (UI_un0) xppwbp.LyrUgTu), (QbB3Yj) xppwbp.ETXmI, (HT7MoQF2W) xppwbp.AAWjF6fH, (fcNDybMR) xppwbp.QVd7WzeM, (UI_un0) xppwbp.LyrUgTu);
                WorkMgr_kKz4q kkz4q3 = (WorkMgr_kKz4q) xppwbp.ul9uLJUM;
                Ads_VXsn68o vXsn68o4 = (Ads_VXsn68o) kkz4q3.QVd7WzeM;
                String str17 = (String) kkz4q3.AAWjF6fH;
                vXsn68o4.getClass();
                boolean exists = new File((File) vXsn68o4.QVd7WzeM, str17).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((ExecutorService) ((oTeQW) un0Var2.AAWjF6fH).AAWjF6fH).submit(new WorkMgr_qeJE77ACV(Ads_i8, xppwbp)).get(3L, timeUnit));
                } catch (Exception unused) {
                }
                Analytics_TUrrQLH tUrrQLH = (Analytics_TUrrQLH) xppwbp.UgSSdblux;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((oTeQW) tUrrQLH.l844Z.AAWjF6fH).f6rOkeW(new Graphics_gSRIzyH7(tUrrQLH, 7, str16));
                Waw5eRKpW waw5eRKpW = new Waw5eRKpW(new g6(5, tUrrQLH), ujaf4f, defaultUncaughtExceptionHandler, tUrrQLH.AAWjF6fH);
                tUrrQLH.LyrUgTu = waw5eRKpW;
                Thread.setDefaultUncaughtExceptionHandler(waw5eRKpW);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((Analytics_TUrrQLH) xppwbp.UgSSdblux).ul9uLJUM(str16);
                }
                if (!exists || (context5.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context5.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    Log.isLoggable(str5, 3);
                    final int i11 = 0;
                    ((oTeQW) un0Var2.AAWjF6fH).f6rOkeW(new Runnable() { // from class: RegW8tuU
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i12 = i11;
                            MLInfer_uJAF4F ujaf4f2 = ujaf4f;
                            WorkMgr_xPpWBp xppwbp2 = xppwbp;
                            switch (i12) {
                                case 0:
                                    xppwbp2.ul9uLJUM(ujaf4f2);
                                    break;
                                default:
                                    xppwbp2.ul9uLJUM(ujaf4f2);
                                    break;
                            }
                        }
                    });
                } else {
                    Log.isLoggable(str5, 3);
                    Future<?> submit = ((ExecutorService) ((oTeQW) un0Var2.AAWjF6fH).AAWjF6fH).submit(new Runnable() { // from class: RegW8tuU
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i12 = Ads_i8;
                            MLInfer_uJAF4F ujaf4f2 = ujaf4f;
                            WorkMgr_xPpWBp xppwbp2 = xppwbp;
                            switch (i12) {
                                case 0:
                                    xppwbp2.ul9uLJUM(ujaf4f2);
                                    break;
                                default:
                                    xppwbp2.ul9uLJUM(ujaf4f2);
                                    break;
                            }
                        }
                    });
                    Log.isLoggable(str5, 3);
                    try {
                        submit.get(3L, timeUnit);
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                    } catch (ExecutionException | TimeoutException unused3) {
                    }
                }
            } catch (Exception unused4) {
                xppwbp.UgSSdblux = null;
            }
            p2r7xi = new p2R7XI(xppwbp);
        } catch (PackageManager.NameNotFoundException unused5) {
            p2r7xi = null;
        }
        if (System.currentTimeMillis() - j > 16) {
            Log.isLoggable(str5, 3);
        }
        return p2r7xi;
    }

    @Override // defpackage.Iq5AhYq
    public WM98S7JRC f6rOkeW(String str) {
        kAN64NTt kan64ntt = (kAN64NTt) this.AAWjF6fH;
        WM98S7JRC f6rOkeW = yMqw7iJI.ADIKda.f6rOkeW(str);
        if (f6rOkeW != null) {
            return f6rOkeW;
        }
        yMqw7iJI.ul9uLJUM(kan64ntt.whjgU, str);
        return null;
    }

    @Override // defpackage.JMynTU3J
    public Object l844Z() {
        SQLiteDatabase f6rOkeW;
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 13:
                pcD6QGD1 pcd6qgd1 = (pcD6QGD1) ((MLInfer_uJAF4F) obj).qLct9R1Ik;
                f6rOkeW = pcd6qgd1.f6rOkeW();
                f6rOkeW.beginTransaction();
                try {
                    f6rOkeW.compileStatement("DELETE FROM log_event_dropped").execute();
                    f6rOkeW.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + pcd6qgd1.AAWjF6fH.QVd7WzeM()).execute();
                    f6rOkeW.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                Graphics_hp hpVar = (Graphics_hp) obj;
                f6rOkeW = ((pcD6QGD1) hpVar.QVd7WzeM).f6rOkeW();
                f6rOkeW.beginTransaction();
                try {
                    Cursor rawQuery = f6rOkeW.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (rawQuery.moveToNext()) {
                            GLRender_lv1 f6rOkeW2 = nq7dCf.f6rOkeW();
                            f6rOkeW2.Nz1TwXGk(rawQuery.getString(1));
                            f6rOkeW2.ETXmI = qiHTQ.whjgU(rawQuery.getInt(2));
                            String string = rawQuery.getString(3);
                            f6rOkeW2.QVd7WzeM = string == null ? null : Base64.decode(string, 0);
                            arrayList.add(f6rOkeW2.pCMOplmOO());
                        }
                        rawQuery.close();
                        f6rOkeW.setTransactionSuccessful();
                        f6rOkeW.endTransaction();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            ((UI_un0) hpVar.ETXmI).wG8XtF((nq7dCf) obj2, 1, false);
                        }
                        return null;
                    } catch (Throwable th) {
                        rawQuery.close();
                        throw th;
                    }
                } finally {
                }
        }
    }

    public Graphics_dVNAZ1rfE pCMOplmOO(GLRender_lv1 lv1Var) {
        QWwQGN qWwQGN = (QWwQGN) this.AAWjF6fH;
        URL url = (URL) lv1Var.AAWjF6fH;
        if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4)) {
            String.format("Making request to: %s", url);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(qWwQGN.HFMOOd6dn);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) lv1Var.ETXmI;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    g6 g6Var = qWwQGN.f6rOkeW;
                    Vzlkr vzlkr = (Vzlkr) lv1Var.QVd7WzeM;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    Slu6Pq35 slu6Pq35 = (Slu6Pq35) g6Var.AAWjF6fH;
                    jtlpowkv jtlpowkvVar = new jtlpowkv(bufferedWriter, slu6Pq35.f6rOkeW, slu6Pq35.whjgU, slu6Pq35.ezDzCv6, slu6Pq35.ul9uLJUM);
                    jtlpowkvVar.pCMOplmOO(vzlkr);
                    jtlpowkvVar.AAWjF6fH();
                    jtlpowkvVar.whjgU.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer valueOf = Integer.valueOf(responseCode);
                    if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 4)) {
                        String.format("Status Code: %d", valueOf);
                    }
                    EffectDef_Vc02bE4.yzolvGg("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    EffectDef_Vc02bE4.yzolvGg("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new Graphics_dVNAZ1rfE(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new Graphics_dVNAZ1rfE(responseCode, (URL) null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            Graphics_dVNAZ1rfE dvnaz1rfe = new Graphics_dVNAZ1rfE(responseCode, (URL) null, se0XOqyB.f6rOkeW(new BufferedReader(new InputStreamReader(gZIPInputStream))).f6rOkeW);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return dvnaz1rfe;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ATHxjl | IOException unused) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new Graphics_dVNAZ1rfE(400, (URL) null, 0L);
        } catch (ConnectException | UnknownHostException unused2) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new Graphics_dVNAZ1rfE(500, (URL) null, 0L);
        }
    }

    @Override // org.mozilla.javascript.ContextAction
    public Object run(org.mozilla.javascript.Context context) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 9:
                ((Global) obj).init(context);
                return null;
            default:
                return JavaAdapter.lambda$runScript$1((Script) obj, context);
        }
    }

    @Override // defpackage.ZNNyVyLl
    public void ul9uLJUM(LBGuNyY lBGuNyY) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 3:
                Log.isLoggable("FirebaseCrashlytics", 3);
                ((QbB3Yj) obj).whjgU.set((QbB3Yj) lBGuNyY.get());
                break;
            default:
                DsgP5lr dsgP5lr = (DsgP5lr) obj;
                UI_ktUO5n5xH ktuo5n5xh = ((Analytics_viSpF) ((fUJkroJoT) lBGuNyY.get())).f6rOkeW().QVd7WzeM;
                ((Set) ktuo5n5xh.yzolvGg).add(dsgP5lr);
                w42 whjgU = ((Ynvd67L) ktuo5n5xh.AAWjF6fH).whjgU();
                whjgU.ul9uLJUM((Executor) ktuo5n5xh.ETXmI, new Net_RFYrcIjg(4, ktuo5n5xh, whjgU, dsgP5lr));
                Log.isLoggable("FirebaseCrashlytics", 3);
                break;
        }
    }

    @Override // defpackage.Rkbbp
    public void whjgU(Object obj) {
        ((dLG4I) ((bcOBOeMNL) this.AAWjF6fH).getValue()).invoke(obj);
    }
}
