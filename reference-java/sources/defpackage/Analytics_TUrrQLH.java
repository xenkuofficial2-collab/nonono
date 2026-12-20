package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.system.OsConstants;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.FilenameFilter;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.OutputStreamWriter;
import java.Ads_io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public final class Analytics_TUrrQLH {
    public static final RuaAP qLct9R1Ik = new RuaAP(1);
    public static final Charset rj2oTU = Charset.forName("UTF-8");
    public final QbB3Yj AAWjF6fH;
    public final WorkMgr_kKz4q ADIKda;
    public final fcNDybMR ETXmI;
    public final Ads_VXsn68o HFMOOd6dn;
    public Waw5eRKpW LyrUgTu;
    public final Ia6ML QVd7WzeM;
    public final Analytics_VTCCSLK UgSSdblux;
    public final WorkMgr_kKz4q ezDzCv6;
    public final Context f6rOkeW;
    public final UI_un0 l844Z;
    public final Net_bTOPMZH pCMOplmOO;
    public final Ads_VXsn68o ul9uLJUM;
    public final Graphics_VfGLH9F whjgU;
    public final Graphics_vIPEtc6 yzolvGg;
    public final pvwaZB wZgCypW = new pvwaZB();
    public final pvwaZB K9OlLG = new pvwaZB();
    public final pvwaZB VqSO4Lt = new pvwaZB();

    public Analytics_TUrrQLH(Context context, Analytics_VTCCSLK vtccslk, Graphics_VfGLH9F vfGLH9F, Ads_VXsn68o vXsn68o, WorkMgr_kKz4q kkz4q, Net_bTOPMZH btopmzh, Ads_VXsn68o vXsn68o2, WorkMgr_kKz4q kkz4q2, Graphics_vIPEtc6 vipetc6, QbB3Yj qbB3Yj, Ia6ML ia6ML, fcNDybMR fcndybmr, UI_un0 un0Var) {
        new AtomicBoolean(false);
        this.f6rOkeW = context;
        this.UgSSdblux = vtccslk;
        this.whjgU = vfGLH9F;
        this.HFMOOd6dn = vXsn68o;
        this.ezDzCv6 = kkz4q;
        this.pCMOplmOO = btopmzh;
        this.ul9uLJUM = vXsn68o2;
        this.ADIKda = kkz4q2;
        this.AAWjF6fH = qbB3Yj;
        this.QVd7WzeM = ia6ML;
        this.ETXmI = fcndybmr;
        this.yzolvGg = vipetc6;
        this.l844Z = un0Var;
    }

    public static w42 f6rOkeW(Analytics_TUrrQLH tUrrQLH) {
        w42 QVd7WzeM;
        tUrrQLH.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : Ads_VXsn68o.HFMOOd6dn(((File) tUrrQLH.HFMOOd6dn.QVd7WzeM).listFiles(qLct9R1Ik))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    QVd7WzeM = PoseTrack_RG1xsfDXV.wZgCypW(null);
                } catch (ClassNotFoundException unused) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    QVd7WzeM = PoseTrack_RG1xsfDXV.QVd7WzeM(new ceo5Uc(tUrrQLH, parseLong), new ScheduledThreadPoolExecutor(1));
                }
                arrayList.add(QVd7WzeM);
            } catch (NumberFormatException unused2) {
                file.getName();
            }
            file.delete();
        }
        return PoseTrack_RG1xsfDXV.O6GpiiET(arrayList);
    }

    public final void HFMOOd6dn() {
        try {
            String UgSSdblux = UgSSdblux();
            if (UgSSdblux != null) {
                try {
                    ((dFMsijD) this.ul9uLJUM.yzolvGg).pCMOplmOO("com.crashlytics.version-control-info", UgSSdblux);
                } catch (IllegalArgumentException e) {
                    Context context = this.f6rOkeW;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e;
                        }
                    }
                }
            }
        } catch (IOException unused) {
        }
    }

    public final String UgSSdblux() {
        Context context = this.f6rOkeW;
        int rDKpR1 = EffectDef_wUzRf.rDKpR1(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = rDKpR1 == 0 ? null : context.getResources().getString(rDKpR1);
        if (string != null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return Base64.encodeToString(string.getBytes(rj2oTU), 0);
        }
        ClassLoader classLoader = Analytics_TUrrQLH.class.getClassLoader();
        InputStream resourceAsStream = classLoader == null ? null : classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            return null;
        }
        try {
            Log.isLoggable("FirebaseCrashlytics", 3);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                resourceAsStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void ezDzCv6(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        int i;
        Integer num;
        Map unmodifiableMap;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Log.isLoggable("FirebaseCrashlytics", 3);
        Locale locale = Locale.US;
        Analytics_VTCCSLK vtccslk = this.UgSSdblux;
        Net_bTOPMZH btopmzh = this.pCMOplmOO;
        zVoOaR zvooar = new zVoOaR(vtccslk.ezDzCv6, (String) btopmzh.LyrUgTu, (String) btopmzh.wZgCypW, vtccslk.ezDzCv6().f6rOkeW, H6OWkXZ5h.f6rOkeW(((String) btopmzh.ETXmI) != null ? 4 : 1), (Analytics_xm) btopmzh.K9OlLG);
        String str5 = Build.VERSION.RELEASE;
        String str6 = Build.VERSION.CODENAME;
        Bxt0u bxt0u = new Bxt0u(EffectDef_wUzRf.jFnKp());
        Context context = this.f6rOkeW;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        mS2YSoj1h ms2ysoj1h = mS2YSoj1h.ADIKda;
        String str7 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str7)) {
            Log.isLoggable("FirebaseCrashlytics", 2);
        } else {
            mS2YSoj1h ms2ysoj1h2 = (mS2YSoj1h) mS2YSoj1h.AAWjF6fH.get(str7.toLowerCase(locale));
            if (ms2ysoj1h2 != null) {
                ms2ysoj1h = ms2ysoj1h2;
            }
        }
        int ordinal = ms2ysoj1h.ordinal();
        String str8 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long LyrUgTu = EffectDef_wUzRf.LyrUgTu(context);
        boolean BeCsUfuE = EffectDef_wUzRf.BeCsUfuE();
        int wG8XtF = EffectDef_wUzRf.wG8XtF();
        String str9 = Build.MANUFACTURER;
        String str10 = Build.PRODUCT;
        jtl937Zg2 jtl937zg2 = new jtl937Zg2(ordinal, availableProcessors, LyrUgTu, blockCount, BeCsUfuE, wG8XtF);
        QbB3Yj qbB3Yj = this.AAWjF6fH;
        VAqjX vAqjX = new VAqjX(zvooar, bxt0u, jtl937zg2);
        qbB3Yj.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        qbB3Yj.f6rOkeW.f6rOkeW(new C8L3r(str, currentTimeMillis, vAqjX));
        if (!bool.booleanValue() || str == null) {
            str2 = str9;
            str3 = str8;
            str4 = str10;
            i = 4;
        } else {
            Ads_VXsn68o vXsn68o = this.ul9uLJUM;
            synchronized (((String) vXsn68o.ADIKda)) {
                vXsn68o.ADIKda = str;
                EGfFHTl eGfFHTl = (EGfFHTl) ((AtomicMarkableReference) ((dFMsijD) vXsn68o.ETXmI).AAWjF6fH).getReference();
                synchronized (eGfFHTl) {
                    unmodifiableMap = Collections.unmodifiableMap(new HashMap(eGfFHTl.f6rOkeW));
                }
                str3 = str8;
                str2 = str9;
                str4 = str10;
                i = 4;
                ((oTeQW) ((UI_un0) vXsn68o.QVd7WzeM).QVd7WzeM).f6rOkeW(new WorkMgr_XfxWtpDvZ(vXsn68o, str, unmodifiableMap, ((bz8BEpgZV) vXsn68o.LyrUgTu).f6rOkeW(), 2));
            }
        }
        WorkMgr_kKz4q kkz4q = this.ADIKda;
        ((XoJ7yTU9t) kkz4q.QVd7WzeM).whjgU();
        kkz4q.QVd7WzeM = WorkMgr_kKz4q.ETXmI;
        if (str != null) {
            kkz4q.QVd7WzeM = new DTZ75S(((Ads_VXsn68o) kkz4q.AAWjF6fH).ezDzCv6(str, "userlog"));
        }
        this.ETXmI.f6rOkeW(str);
        Graphics_vIPEtc6 vipetc6 = this.yzolvGg;
        dNXb2UIQd dnxb2uiqd = (dNXb2UIQd) vipetc6.ADIKda;
        Charset charset = HMR9uBz.f6rOkeW;
        yOTtfOg9 yottfog9 = new yOTtfOg9();
        yottfog9.f6rOkeW = "20.1.0";
        Net_bTOPMZH btopmzh2 = dnxb2uiqd.ezDzCv6;
        String str11 = (String) btopmzh2.ADIKda;
        if (str11 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null gmpAppId");
            return;
        }
        yottfog9.whjgU = str11;
        Analytics_VTCCSLK vtccslk2 = dnxb2uiqd.whjgU;
        String str12 = vtccslk2.ezDzCv6().f6rOkeW;
        if (str12 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null installationUuid");
            return;
        }
        yottfog9.ul9uLJUM = str12;
        yottfog9.l844Z = vtccslk2.ezDzCv6().whjgU;
        yottfog9.UgSSdblux = vtccslk2.ezDzCv6().ezDzCv6;
        String str13 = (String) btopmzh2.LyrUgTu;
        if (str13 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null buildVersion");
            return;
        }
        yottfog9.pCMOplmOO = str13;
        String str14 = (String) btopmzh2.wZgCypW;
        if (str14 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null displayVersion");
            return;
        }
        yottfog9.ADIKda = str14;
        yottfog9.ezDzCv6 = i;
        yottfog9.yzolvGg = (byte) (yottfog9.yzolvGg | 1);
        CVBR7HuT7 cVBR7HuT7 = new CVBR7HuT7();
        cVBR7HuT7.UgSSdblux = false;
        byte Ads_b = (byte) (cVBR7HuT7.yzolvGg | 2);
        cVBR7HuT7.ul9uLJUM = currentTimeMillis;
        cVBR7HuT7.yzolvGg = (byte) (Ads_b | 1);
        if (str == null) {
            Analytics_hLre3N.HFMOOd6dn("Null identifier");
            return;
        }
        cVBR7HuT7.whjgU = str;
        String str15 = dNXb2UIQd.HFMOOd6dn;
        if (str15 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null generator");
            return;
        }
        cVBR7HuT7.f6rOkeW = str15;
        String str16 = vtccslk2.ezDzCv6;
        if (str16 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null identifier");
            return;
        }
        String str17 = vtccslk2.ezDzCv6().f6rOkeW;
        Analytics_xm xmVar = (Analytics_xm) btopmzh2.K9OlLG;
        if (((AssetMgmt_rZXh6A5) xmVar.QVd7WzeM) == null) {
            xmVar.QVd7WzeM = new AssetMgmt_rZXh6A5(xmVar);
        }
        AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) xmVar.QVd7WzeM;
        String str18 = (String) rzxh6a5.ADIKda;
        if (rzxh6a5 == null) {
            xmVar.QVd7WzeM = new AssetMgmt_rZXh6A5(xmVar);
        }
        cVBR7HuT7.HFMOOd6dn = new yJB7jtL(str16, str13, str14, str17, str18, (String) ((AssetMgmt_rZXh6A5) xmVar.QVd7WzeM).AAWjF6fH);
        ASMwgA0Mi aSMwgA0Mi = new ASMwgA0Mi();
        aSMwgA0Mi.f6rOkeW = 3;
        aSMwgA0Mi.l844Z = (byte) (aSMwgA0Mi.l844Z | 1);
        if (str5 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null version");
            return;
        }
        aSMwgA0Mi.whjgU = str5;
        if (str6 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null buildVersion");
            return;
        }
        aSMwgA0Mi.ezDzCv6 = str6;
        aSMwgA0Mi.ul9uLJUM = EffectDef_wUzRf.jFnKp();
        aSMwgA0Mi.l844Z = (byte) (aSMwgA0Mi.l844Z | 2);
        cVBR7HuT7.ADIKda = aSMwgA0Mi.f6rOkeW();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i2 = 7;
        if (!TextUtils.isEmpty(str7) && (num = (Integer) dNXb2UIQd.UgSSdblux.get(str7.toLowerCase(locale))) != null) {
            i2 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long LyrUgTu2 = EffectDef_wUzRf.LyrUgTu(dnxb2uiqd.f6rOkeW);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean BeCsUfuE2 = EffectDef_wUzRf.BeCsUfuE();
        int wG8XtF2 = EffectDef_wUzRf.wG8XtF();
        inQDhbToG inqdhbtog = new inQDhbToG();
        inqdhbtog.f6rOkeW = i2;
        byte b2 = (byte) (inqdhbtog.AAWjF6fH | 1);
        inqdhbtog.AAWjF6fH = b2;
        if (str3 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null model");
            return;
        }
        inqdhbtog.whjgU = str3;
        inqdhbtog.ezDzCv6 = availableProcessors2;
        inqdhbtog.ul9uLJUM = LyrUgTu2;
        inqdhbtog.l844Z = blockCount2;
        inqdhbtog.UgSSdblux = BeCsUfuE2;
        inqdhbtog.HFMOOd6dn = wG8XtF2;
        inqdhbtog.AAWjF6fH = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str19 = str2;
        if (str19 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null manufacturer");
            return;
        }
        inqdhbtog.pCMOplmOO = str19;
        String str20 = str4;
        if (str20 == null) {
            Analytics_hLre3N.HFMOOd6dn("Null modelClass");
            return;
        }
        inqdhbtog.ADIKda = str20;
        cVBR7HuT7.AAWjF6fH = inqdhbtog.f6rOkeW();
        cVBR7HuT7.ETXmI = 3;
        cVBR7HuT7.yzolvGg = (byte) (cVBR7HuT7.yzolvGg | 4);
        yottfog9.AAWjF6fH = cVBR7HuT7.f6rOkeW();
        Analytics_fWQCqv f6rOkeW = yottfog9.f6rOkeW();
        Ads_VXsn68o vXsn68o2 = ((AekjZoDu) vipetc6.AAWjF6fH).whjgU;
        f36T7i3fl f36t7i3fl = f6rOkeW.QVd7WzeM;
        if (f36t7i3fl == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return;
        }
        String str21 = ((BOQiG8iC0) f36t7i3fl).whjgU;
        try {
            AekjZoDu.HFMOOd6dn.getClass();
            AekjZoDu.HFMOOd6dn(vXsn68o2.ezDzCv6(str21, "report"), MLInfer_UrjbLyl7b.f6rOkeW.ezDzCv6(f6rOkeW));
            File ezDzCv6 = vXsn68o2.ezDzCv6(str21, "start-time");
            long j = ((BOQiG8iC0) f36t7i3fl).ul9uLJUM;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(ezDzCv6), AekjZoDu.l844Z);
            try {
                outputStreamWriter.write("");
                ezDzCv6.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException unused) {
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    public final String l844Z() {
        NavigableSet ul9uLJUM = ((AekjZoDu) this.yzolvGg.AAWjF6fH).ul9uLJUM();
        if (ul9uLJUM.isEmpty()) {
            return null;
        }
        return (String) ul9uLJUM.first();
    }

    public final void pCMOplmOO(w42 w42Var) {
        w42 w42Var2;
        w42 vnhhF08tq;
        pvwaZB pvwazb = this.wZgCypW;
        Ads_VXsn68o vXsn68o = ((AekjZoDu) this.yzolvGg.AAWjF6fH).whjgU;
        int i = 2;
        if (Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o.yzolvGg).listFiles()).isEmpty() && Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o.LyrUgTu).listFiles()).isEmpty() && Ads_VXsn68o.HFMOOd6dn(((File) vXsn68o.wZgCypW).listFiles()).isEmpty()) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            pvwazb.ezDzCv6(Boolean.FALSE);
            return;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Graphics_VfGLH9F vfGLH9F = this.whjgU;
        if (vfGLH9F.LyrUgTu()) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            pvwazb.ezDzCv6(Boolean.FALSE);
            vnhhF08tq = PoseTrack_RG1xsfDXV.wZgCypW(Boolean.TRUE);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 3);
            Log.isLoggable("FirebaseCrashlytics", 2);
            pvwazb.ezDzCv6(Boolean.TRUE);
            synchronized (vfGLH9F.QVd7WzeM) {
                w42Var2 = ((pvwaZB) vfGLH9F.ETXmI).f6rOkeW;
            }
            ss1 ss1Var = new ss1(17);
            w42Var2.getClass();
            LyJpA2v7m lyJpA2v7m = nOrPDso.f6rOkeW;
            w42 w42Var3 = new w42();
            w42Var2.whjgU.HFMOOd6dn(new y41(lyJpA2v7m, ss1Var, w42Var3));
            w42Var2.VqSO4Lt();
            Log.isLoggable("FirebaseCrashlytics", 3);
            vnhhF08tq = Timeline_vOY1MgJ.vnhhF08tq(w42Var3, this.K9OlLG.f6rOkeW);
        }
        vnhhF08tq.QVd7WzeM((oTeQW) this.l844Z.AAWjF6fH, new v01(this, w42Var, false, i));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [LC87ENiK9] */
    public final void ul9uLJUM(final String str) {
        ProfilingTrigger build;
        ProfilingTrigger build2;
        ExecutorService executorService = (ExecutorService) ((oTeQW) this.l844Z.QVd7WzeM).AAWjF6fH;
        ProfilingManager whjgU = ni0ZkjnhL.whjgU(this.f6rOkeW.getSystemService(ni0ZkjnhL.ezDzCv6()));
        build = s31xavi.ul9uLJUM().build();
        build2 = s31xavi.pCMOplmOO().build();
        Object[] objArr = {build, build2};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        whjgU.addProfilingTriggers(Collections.unmodifiableList(arrayList));
        whjgU.registerForAllProfilingResults(executorService, new Consumer() { // from class: LC87ENiK9
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                int triggerType;
                Analytics_TUrrQLH tUrrQLH = Analytics_TUrrQLH.this;
                String str2 = str;
                triggerType = ((ProfilingResult) obj2).getTriggerType();
                String str3 = triggerType == 8 ? "trigger-type-anomaly" : triggerType == 7 ? "trigger-type-oom" : "trigger-type-unknown";
                try {
                    if (tUrrQLH.HFMOOd6dn.ezDzCv6(str2, str3).createNewFile()) {
                        return;
                    }
                    Log.isLoggable("FirebaseCrashlytics", 3);
                } catch (IOException unused) {
                    "Unable to touch trigger file ".concat(str3);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0699 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0475 A[LOOP:1: B:66:0x0475->B:68:0x047b, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x049f  */
    /* JADX WARN: Type inference failed for: r33v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [int] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(boolean Ads_z, MLInfer_uJAF4F ujaf4f, boolean z2) {
        QbB3Yj qbB3Yj;
        String str;
        Ads_VXsn68o vXsn68o;
        ArrayList arrayList;
        int i;
        boolean z3;
        String str2;
        Ads_VXsn68o vXsn68o2;
        NavigableSet<String> ul9uLJUM;
        int size;
        String substring;
        String UgSSdblux;
        boolean Ads_z4;
        String[] list;
        List historicalProcessExitReasons;
        List historicalProcessExitReasons2;
        List list2;
        ApplicationExitInfo wZgCypW;
        String str3;
        int importance;
        String processName;
        int reason;
        long timestamp;
        int pid;
        long pss;
        long rss;
        List list3;
        InputStream traceInputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        QbB3Yj qbB3Yj2 = this.AAWjF6fH;
        String str4 = "activity";
        Context context = this.f6rOkeW;
        Ads_VXsn68o vXsn68o3 = this.HFMOOd6dn;
        UI_un0.ETXmI();
        Graphics_vIPEtc6 vipetc6 = this.yzolvGg;
        ArrayList arrayList2 = new ArrayList(((AekjZoDu) vipetc6.AAWjF6fH).ul9uLJUM());
        if (arrayList2.size() <= Ads_z) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            return;
        }
        String str5 = (String) arrayList2.get(Ads_z == true ? 1 : 0);
        int i2 = 4;
        if (!z2 || !ujaf4f.HFMOOd6dn().whjgU.whjgU) {
            qbB3Yj = qbB3Yj2;
            str = "activity";
            vXsn68o = vXsn68o3;
            arrayList = arrayList2;
            i = 2;
            Log.isLoggable("FirebaseCrashlytics", 2);
        } else if (Build.VERSION.SDK_INT >= 30) {
            historicalProcessExitReasons2 = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons2.size() != 0) {
                WorkMgr_kKz4q kkz4q = new WorkMgr_kKz4q(vXsn68o3);
                kkz4q.QVd7WzeM = WorkMgr_kKz4q.ETXmI;
                if (str5 != null) {
                    kkz4q.QVd7WzeM = new DTZ75S(vXsn68o3.ezDzCv6(str5, "userlog"));
                }
                UI_un0 un0Var = this.l844Z;
                o2Sz4x o2sz4x = new o2Sz4x(vXsn68o3);
                Ads_VXsn68o vXsn68o4 = new Ads_VXsn68o(str5, vXsn68o3, un0Var);
                ((EGfFHTl) ((AtomicMarkableReference) ((dFMsijD) vXsn68o4.ETXmI).AAWjF6fH).getReference()).ezDzCv6(o2sz4x.ezDzCv6(str5, false));
                ((EGfFHTl) ((AtomicMarkableReference) ((dFMsijD) vXsn68o4.yzolvGg).AAWjF6fH).getReference()).ezDzCv6(o2sz4x.ezDzCv6(str5, true));
                ((AtomicMarkableReference) vXsn68o4.wZgCypW).set(o2sz4x.ul9uLJUM(str5), false);
                bz8BEpgZV bz8bepgzv = (bz8BEpgZV) vXsn68o4.LyrUgTu;
                File ezDzCv6 = vXsn68o3.ezDzCv6(str5, "rollouts-state");
                if (!ezDzCv6.exists() || ezDzCv6.length() == 0) {
                    qbB3Yj = qbB3Yj2;
                    if (ezDzCv6.exists() && ezDzCv6.delete()) {
                        ezDzCv6.getAbsolutePath();
                    }
                    list2 = Collections.EMPTY_LIST;
                } else {
                    try {
                        fileInputStream2 = new FileInputStream(ezDzCv6);
                        try {
                            try {
                                list2 = o2Sz4x.whjgU(EffectDef_wUzRf.rinpGNjq6(fileInputStream2));
                                list2.toString();
                                qbB3Yj = qbB3Yj2;
                            } catch (Exception unused) {
                                qbB3Yj = qbB3Yj2;
                            }
                            try {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                EffectDef_wUzRf.qLct9R1Ik(fileInputStream2);
                            } catch (Exception unused2) {
                                o2Sz4x.UgSSdblux(ezDzCv6);
                                EffectDef_wUzRf.qLct9R1Ik(fileInputStream2);
                                list2 = Collections.EMPTY_LIST;
                                bz8bepgzv.whjgU(list2);
                                final int i3 = 1;
                                wZgCypW = vipetc6.wZgCypW(str5, historicalProcessExitReasons2, new Predicate() { // from class: oct3Sj
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        int reason2;
                                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
                                        switch (i3) {
                                            case 0:
                                                boolean z5 = applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM");
                                                boolean z6 = applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL;
                                                if (z5 || z6) {
                                                    break;
                                                }
                                                break;
                                            default:
                                                reason2 = applicationExitInfo.getReason();
                                                if (reason2 == 6) {
                                                    break;
                                                }
                                                break;
                                        }
                                        return true;
                                    }
                                });
                                if (wZgCypW != null) {
                                }
                                i = 2;
                                if (z2) {
                                    Log.isLoggable("FirebaseCrashlytics", i);
                                    qbB3Yj.f6rOkeW().getClass();
                                }
                                if (Build.VERSION.SDK_INT >= 37) {
                                }
                                if (Ads_z == 0) {
                                }
                                long currentTimeMillis = System.currentTimeMillis() / 1000;
                                AekjZoDu aekjZoDu = (AekjZoDu) vipetc6.AAWjF6fH;
                                vXsn68o2 = aekjZoDu.whjgU;
                                vXsn68o2.f6rOkeW(".com.google.firebase.crashlytics");
                                vXsn68o2.f6rOkeW(".com.google.firebase.crashlytics-ndk");
                                if (!((String) vXsn68o2.ADIKda).isEmpty()) {
                                }
                                ul9uLJUM = aekjZoDu.ul9uLJUM();
                                if (str2 != null) {
                                }
                                if (ul9uLJUM.size() > 8) {
                                }
                                while (UI_r6.hasNext()) {
                                }
                                yvIgG yvigg = aekjZoDu.ezDzCv6.HFMOOd6dn().f6rOkeW;
                                ArrayList ezDzCv62 = aekjZoDu.ezDzCv6();
                                size = ezDzCv62.size();
                                if (size > 4) {
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            EffectDef_wUzRf.qLct9R1Ik(fileInputStream);
                            throw th;
                        }
                    } catch (Exception unused3) {
                        qbB3Yj = qbB3Yj2;
                        fileInputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                        EffectDef_wUzRf.qLct9R1Ik(fileInputStream);
                        throw th;
                    }
                }
                bz8bepgzv.whjgU(list2);
                final int i32 = 1;
                wZgCypW = vipetc6.wZgCypW(str5, historicalProcessExitReasons2, new Predicate() { // from class: oct3Sj
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        int reason2;
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
                        switch (i32) {
                            case 0:
                                boolean z5 = applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM");
                                boolean z6 = applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL;
                                if (z5 || z6) {
                                    break;
                                }
                                break;
                            default:
                                reason2 = applicationExitInfo.getReason();
                                if (reason2 == 6) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                });
                if (wZgCypW != null) {
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    str = "activity";
                    vXsn68o = vXsn68o3;
                    arrayList = arrayList2;
                } else {
                    dNXb2UIQd dnxb2uiqd = (dNXb2UIQd) vipetc6.ADIKda;
                    try {
                        traceInputStream = wZgCypW.getTraceInputStream();
                    } catch (IOException e) {
                        wZgCypW.toString();
                        e.toString();
                    }
                    if (traceInputStream != null) {
                        str3 = Graphics_vIPEtc6.ETXmI(traceInputStream);
                        D5f8X5 d5f8X5 = new D5f8X5();
                        importance = wZgCypW.getImportance();
                        d5f8X5.ul9uLJUM = importance;
                        d5f8X5.AAWjF6fH = (byte) (d5f8X5.AAWjF6fH | 4);
                        processName = wZgCypW.getProcessName();
                        if (processName != null) {
                            Analytics_hLre3N.HFMOOd6dn("Null processName");
                            return;
                        }
                        d5f8X5.whjgU = processName;
                        reason = wZgCypW.getReason();
                        d5f8X5.ezDzCv6 = reason;
                        d5f8X5.AAWjF6fH = (byte) (d5f8X5.AAWjF6fH | 2);
                        timestamp = wZgCypW.getTimestamp();
                        d5f8X5.HFMOOd6dn = timestamp;
                        d5f8X5.AAWjF6fH = (byte) (d5f8X5.AAWjF6fH | 32);
                        pid = wZgCypW.getPid();
                        d5f8X5.f6rOkeW = pid;
                        d5f8X5.AAWjF6fH = (byte) (d5f8X5.AAWjF6fH | 1);
                        pss = wZgCypW.getPss();
                        d5f8X5.l844Z = pss;
                        d5f8X5.AAWjF6fH = (byte) (d5f8X5.AAWjF6fH | 8);
                        rss = wZgCypW.getRss();
                        d5f8X5.UgSSdblux = rss;
                        d5f8X5.AAWjF6fH = (byte) (d5f8X5.AAWjF6fH | 16);
                        d5f8X5.pCMOplmOO = str3;
                        X5c7aE f6rOkeW = d5f8X5.f6rOkeW();
                        int i4 = dnxb2uiqd.f6rOkeW.getResources().getConfiguration().orientation;
                        fHKXuHB fhkxuhb = new fHKXuHB();
                        fhkxuhb.whjgU = "anr";
                        long j = f6rOkeW.HFMOOd6dn;
                        fhkxuhb.f6rOkeW = j;
                        fhkxuhb.HFMOOd6dn = (byte) (fhkxuhb.HFMOOd6dn | 1);
                        Net_bTOPMZH btopmzh = dnxb2uiqd.ezDzCv6;
                        if (!dnxb2uiqd.l844Z.HFMOOd6dn().whjgU.ezDzCv6 || ((ArrayList) btopmzh.QVd7WzeM).size() <= 0) {
                            str = "activity";
                            vXsn68o = vXsn68o3;
                            arrayList = arrayList2;
                            list3 = null;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) btopmzh.QVd7WzeM;
                            arrayList = arrayList2;
                            int size2 = arrayList4.size();
                            vXsn68o = vXsn68o3;
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj = arrayList4.get(i5);
                                int i6 = i5 + 1;
                                ArrayList arrayList5 = arrayList4;
                                TGjiI tGjiI = (TGjiI) obj;
                                String str6 = tGjiI.f6rOkeW;
                                if (str6 == null) {
                                    Analytics_hLre3N.HFMOOd6dn("Null libraryName");
                                    return;
                                }
                                int i7 = size2;
                                String str7 = tGjiI.whjgU;
                                if (str7 == null) {
                                    Analytics_hLre3N.HFMOOd6dn("Null arch");
                                    return;
                                }
                                String str8 = tGjiI.ezDzCv6;
                                if (str8 == null) {
                                    Analytics_hLre3N.HFMOOd6dn("Null buildId");
                                    return;
                                }
                                arrayList3.add(new MW7oT(str7, str6, str8));
                                arrayList4 = arrayList5;
                                i5 = i6;
                                size2 = i7;
                                str4 = str4;
                            }
                            str = str4;
                            list3 = Collections.unmodifiableList(arrayList3);
                        }
                        D5f8X5 d5f8X52 = new D5f8X5();
                        d5f8X52.ul9uLJUM = f6rOkeW.ul9uLJUM;
                        byte Ads_b = (byte) (d5f8X52.AAWjF6fH | 4);
                        d5f8X52.AAWjF6fH = Ads_b;
                        String str9 = f6rOkeW.whjgU;
                        if (str9 == null) {
                            Analytics_hLre3N.HFMOOd6dn("Null processName");
                            return;
                        }
                        d5f8X52.whjgU = str9;
                        d5f8X52.ezDzCv6 = f6rOkeW.ezDzCv6;
                        d5f8X52.HFMOOd6dn = j;
                        d5f8X52.f6rOkeW = f6rOkeW.f6rOkeW;
                        d5f8X52.l844Z = f6rOkeW.l844Z;
                        d5f8X52.UgSSdblux = f6rOkeW.UgSSdblux;
                        d5f8X52.AAWjF6fH = (byte) (((byte) (((byte) (((byte) (((byte) (Ads_b | 2)) | 32)) | 1)) | 8)) | 16);
                        d5f8X52.pCMOplmOO = f6rOkeW.pCMOplmOO;
                        d5f8X52.ADIKda = list3;
                        X5c7aE f6rOkeW2 = d5f8X52.f6rOkeW();
                        int Ads_i8 = f6rOkeW2.ul9uLJUM;
                        Boolean valueOf = Boolean.valueOf(Ads_i8 != 100);
                        String str10 = f6rOkeW2.whjgU;
                        int UI_i9 = f6rOkeW2.f6rOkeW;
                        str10.getClass();
                        xEp0Zl xep0zl = new xEp0Zl();
                        xep0zl.f6rOkeW = str10;
                        xep0zl.whjgU = UI_i9;
                        byte b2 = (byte) (xep0zl.l844Z | 1);
                        xep0zl.ezDzCv6 = Ads_i8;
                        xep0zl.ul9uLJUM = false;
                        xep0zl.l844Z = (byte) (((byte) (b2 | 2)) | 4);
                        gHCoHol9H f6rOkeW3 = xep0zl.f6rOkeW();
                        UcNYi51T l844Z = dNXb2UIQd.l844Z();
                        List f6rOkeW4 = dnxb2uiqd.f6rOkeW();
                        if (f6rOkeW4 == null) {
                            Analytics_hLre3N.HFMOOd6dn("Null binaries");
                            return;
                        }
                        fhkxuhb.ezDzCv6 = new SKnBT6R(new G8HCX73(null, null, f6rOkeW2, null, l844Z, f6rOkeW4), null, null, valueOf, f6rOkeW3, null, i4);
                        fhkxuhb.ul9uLJUM = dnxb2uiqd.whjgU(i4);
                        NJ5EkSD f6rOkeW5 = fhkxuhb.f6rOkeW();
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        ((AekjZoDu) vipetc6.AAWjF6fH).l844Z(Graphics_vIPEtc6.AAWjF6fH(Graphics_vIPEtc6.ul9uLJUM(f6rOkeW5, kkz4q, vXsn68o4, Collections.EMPTY_MAP), vXsn68o4), str5, true);
                    }
                    str3 = null;
                    D5f8X5 d5f8X53 = new D5f8X5();
                    importance = wZgCypW.getImportance();
                    d5f8X53.ul9uLJUM = importance;
                    d5f8X53.AAWjF6fH = (byte) (d5f8X53.AAWjF6fH | 4);
                    processName = wZgCypW.getProcessName();
                    if (processName != null) {
                    }
                }
                i = 2;
            } else {
                qbB3Yj = qbB3Yj2;
                str = "activity";
                vXsn68o = vXsn68o3;
                arrayList = arrayList2;
                i = 2;
                Log.isLoggable("FirebaseCrashlytics", 2);
            }
        } else {
            qbB3Yj = qbB3Yj2;
            str = "activity";
            vXsn68o = vXsn68o3;
            arrayList = arrayList2;
            i = 2;
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        if (z2 && qbB3Yj.ezDzCv6()) {
            Log.isLoggable("FirebaseCrashlytics", i);
            qbB3Yj.f6rOkeW().getClass();
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(str);
            RuaAP ruaAP = new RuaAP(2);
            vXsn68o.getClass();
            File file = new File((File) vXsn68o.ETXmI, str5);
            file.mkdirs();
            final int i10 = 0;
            List list4 = (List) Ads_VXsn68o.HFMOOd6dn(file.listFiles(ruaAP)).stream().map(new MLInfer_NHyKVyq6j(i10)).filter(new vJGe4u1(0)).collect(Collectors.toList());
            historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            Optional findFirst = list4.stream().findFirst();
            if (!findFirst.isPresent()) {
                findFirst = vipetc6.wZgCypW(str5, historicalProcessExitReasons, new Predicate() { // from class: oct3Sj
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        int reason2;
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj2;
                        switch (i10) {
                            case 0:
                                boolean z5 = applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM");
                                boolean z6 = applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL;
                                if (z5 || z6) {
                                    break;
                                }
                                break;
                            default:
                                reason2 = applicationExitInfo.getReason();
                                if (reason2 == 6) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }) != null ? Optional.Ads_of(7) : Optional.empty();
                Objects.requireNonNull(findFirst);
            }
            findFirst.ifPresent(new MLInfer_L9IenaSa(vipetc6, 2, str5));
        }
        if (Ads_z == 0) {
            z3 = false;
            str2 = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.ETXmI.f6rOkeW(null);
            str2 = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() / 1000;
        AekjZoDu aekjZoDu2 = (AekjZoDu) vipetc6.AAWjF6fH;
        vXsn68o2 = aekjZoDu2.whjgU;
        vXsn68o2.f6rOkeW(".com.google.firebase.crashlytics");
        vXsn68o2.f6rOkeW(".com.google.firebase.crashlytics-ndk");
        if (!((String) vXsn68o2.ADIKda).isEmpty()) {
            vXsn68o2.f6rOkeW(".com.google.firebase.crashlytics.files.v1");
            final String str11 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) vXsn68o2.AAWjF6fH;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: YXqYpXr
                @Override // java.Ads_io.FilenameFilter
                public final boolean accept(File file3, String str12) {
                    return str12.startsWith(str11);
                }
            })) != null) {
                int length = list.length;
                for (?? r9 = z3; r9 < length; r9++) {
                    vXsn68o2.f6rOkeW(list[r9]);
                }
            }
        }
        ul9uLJUM = aekjZoDu2.ul9uLJUM();
        if (str2 != null) {
            ul9uLJUM.remove(str2);
        }
        if (ul9uLJUM.size() > 8) {
            while (ul9uLJUM.size() > 8) {
                String str12 = (String) ul9uLJUM.last();
                Log.isLoggable("FirebaseCrashlytics", 3);
                Ads_VXsn68o.UgSSdblux(new File((File) vXsn68o2.ETXmI, str12));
                ul9uLJUM.remove(str12);
            }
        }
        for (String str13 : ul9uLJUM) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            MLInfer_UrjbLyl7b urjbLyl7b = AekjZoDu.HFMOOd6dn;
            RuaAP ruaAP2 = AekjZoDu.ADIKda;
            File file3 = new File((File) vXsn68o2.ETXmI, str13);
            file3.mkdirs();
            List<File> HFMOOd6dn = Ads_VXsn68o.HFMOOd6dn(file3.listFiles(ruaAP2));
            if (HFMOOd6dn.isEmpty()) {
                Log.isLoggable("FirebaseCrashlytics", 2);
            } else {
                Collections.sort(HFMOOd6dn);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : HFMOOd6dn) {
                    try {
                        UgSSdblux = AekjZoDu.UgSSdblux(file4);
                        urjbLyl7b.getClass();
                    } catch (IOException unused4) {
                        Objects.toString(file4);
                    }
                    try {
                        JsonReader jsonReader = new JsonReader(new StringReader(UgSSdblux));
                        try {
                            NJ5EkSD ezDzCv63 = MLInfer_UrjbLyl7b.ezDzCv6(jsonReader);
                            jsonReader.close();
                            arrayList6.add(aekjZoDu2.f6rOkeW(str13, ezDzCv63));
                            if (!z5) {
                                String name = file4.getName();
                                if (!name.startsWith("event") || !name.endsWith("_")) {
                                    Ads_z4 = z3;
                                    z5 = Ads_z4;
                                }
                            }
                            Ads_z4 = true;
                            z5 = Ads_z4;
                        } finally {
                        }
                    } catch (IllegalStateException e2) {
                        throw new IOException(e2);
                    }
                }
                if (!arrayList6.isEmpty()) {
                    String ul9uLJUM2 = new o2Sz4x(vXsn68o2).ul9uLJUM(str13);
                    GLRender_lv1 lv1Var = aekjZoDu2.ul9uLJUM.whjgU;
                    synchronized (lv1Var) {
                        if (Objects.equals((String) lv1Var.QVd7WzeM, str13)) {
                            substring = (String) lv1Var.ETXmI;
                        } else {
                            Ads_VXsn68o vXsn68o5 = (Ads_VXsn68o) lv1Var.AAWjF6fH;
                            RuaAP ruaAP3 = GLRender_lv1.LyrUgTu;
                            File file5 = new File((File) vXsn68o5.ETXmI, str13);
                            file5.mkdirs();
                            List HFMOOd6dn2 = Ads_VXsn68o.HFMOOd6dn(file5.listFiles(ruaAP3));
                            substring = HFMOOd6dn2.isEmpty() ? null : ((File) Collections.min(HFMOOd6dn2, GLRender_lv1.wZgCypW)).getName().substring(i2);
                        }
                    }
                    File ezDzCv64 = vXsn68o2.ezDzCv6(str13, "report");
                    try {
                        String UgSSdblux2 = AekjZoDu.UgSSdblux(ezDzCv64);
                        urjbLyl7b.getClass();
                        Analytics_fWQCqv pCMOplmOO = MLInfer_UrjbLyl7b.pCMOplmOO(UgSSdblux2);
                        yOTtfOg9 f6rOkeW6 = pCMOplmOO.f6rOkeW();
                        f36T7i3fl f36t7i3fl = pCMOplmOO.QVd7WzeM;
                        if (f36t7i3fl != null) {
                            try {
                                CVBR7HuT7 f6rOkeW7 = f36t7i3fl.f6rOkeW();
                                f6rOkeW7.l844Z = Long.valueOf(currentTimeMillis2);
                                f6rOkeW7.UgSSdblux = z5;
                                try {
                                    f6rOkeW7.yzolvGg = (byte) (f6rOkeW7.yzolvGg | 2);
                                    if (ul9uLJUM2 != null) {
                                        f6rOkeW7.pCMOplmOO = new sCCzA1Xy(ul9uLJUM2);
                                    }
                                    f6rOkeW6.AAWjF6fH = f6rOkeW7.f6rOkeW();
                                } catch (IOException unused5) {
                                    Objects.toString(ezDzCv64);
                                    Ads_VXsn68o.UgSSdblux(new File((File) vXsn68o2.ETXmI, str13));
                                    i2 = 4;
                                }
                            } catch (IOException unused6) {
                            }
                        }
                        Analytics_fWQCqv f6rOkeW8 = f6rOkeW6.f6rOkeW();
                        yOTtfOg9 f6rOkeW9 = f6rOkeW8.f6rOkeW();
                        f6rOkeW9.HFMOOd6dn = substring;
                        f36T7i3fl f36t7i3fl2 = f6rOkeW8.QVd7WzeM;
                        if (f36t7i3fl2 != null) {
                            CVBR7HuT7 f6rOkeW10 = f36t7i3fl2.f6rOkeW();
                            f6rOkeW10.ezDzCv6 = substring;
                            f6rOkeW9.AAWjF6fH = f6rOkeW10.f6rOkeW();
                        }
                        Analytics_fWQCqv f6rOkeW11 = f6rOkeW9.f6rOkeW();
                        f36T7i3fl f36t7i3fl3 = f6rOkeW11.QVd7WzeM;
                        if (f36t7i3fl3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        yOTtfOg9 f6rOkeW12 = f6rOkeW11.f6rOkeW();
                        CVBR7HuT7 f6rOkeW13 = f36t7i3fl3.f6rOkeW();
                        f6rOkeW13.QVd7WzeM = arrayList6;
                        f6rOkeW12.AAWjF6fH = f6rOkeW13.f6rOkeW();
                        Analytics_fWQCqv f6rOkeW14 = f6rOkeW12.f6rOkeW();
                        f36T7i3fl f36t7i3fl4 = f6rOkeW14.QVd7WzeM;
                        if (f36t7i3fl4 != null) {
                            try {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                AekjZoDu.HFMOOd6dn(z5 ? new File((File) vXsn68o2.LyrUgTu, ((BOQiG8iC0) f36t7i3fl4).whjgU) : new File((File) vXsn68o2.yzolvGg, ((BOQiG8iC0) f36t7i3fl4).whjgU), MLInfer_UrjbLyl7b.f6rOkeW.ezDzCv6(f6rOkeW14));
                            } catch (IOException unused7) {
                            }
                        }
                    } catch (IOException unused8) {
                    }
                    Objects.toString(ezDzCv64);
                }
                Ads_VXsn68o.UgSSdblux(new File((File) vXsn68o2.ETXmI, str13));
                i2 = 4;
            }
            Ads_VXsn68o.UgSSdblux(new File((File) vXsn68o2.ETXmI, str13));
            i2 = 4;
        }
        yvIgG yvigg2 = aekjZoDu2.ezDzCv6.HFMOOd6dn().f6rOkeW;
        ArrayList ezDzCv622 = aekjZoDu2.ezDzCv6();
        size = ezDzCv622.size();
        if (size > 4) {
            return;
        }
        Iterator it = ezDzCv622.subList(4, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }
}
