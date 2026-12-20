package com.angkin.keyflow;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import com.eureka.keytools.ToolsOverlay;
import defpackage.AW1fgN;
import defpackage.Ac1xaIjt9;
import defpackage.BfODZc;
import defpackage.D6XXVv2Lc;
import defpackage.FrFCZD;
import defpackage.Hd3XeHM;
import defpackage.I5TUgJER;
import defpackage.IR1o9YFUW;
import defpackage.KOgUSif;
import defpackage.KVd62hH5;
import defpackage.L0li8;
import defpackage.LFDtkYYx;
import defpackage.LP68i51;
import defpackage.MPkTA3x;
import defpackage.Mw1GEbyG;
import defpackage.MxOrvpb7;
import defpackage.N1wyc;
import defpackage.NYQxJsd;
import defpackage.QJYaQJypl;
import defpackage.QKMLIJF3;
import defpackage.QTFpCLH;
import defpackage.QU1NFV;
import defpackage.T2AXuk0;
import defpackage.TPDmsCDd;
import defpackage.VyuNBw;
import defpackage.XG3j23Tea;
import defpackage.YNwxC7nU;
import defpackage.ZrEd35;
import defpackage.ahYTF0COw;
import defpackage.bW8tfPp;
import defpackage.c3510L;
import defpackage.czmLhNTR;
import defpackage.dsWbGlE;
import defpackage.gSRIzyH7;
import defpackage.gUgBW1mY;
import defpackage.gYBOG;
import defpackage.gYOzq72AO;
import defpackage.hLre3N;
import defpackage.jsGAsd;
import defpackage.kg2B870dM;
import defpackage.kpF3wsvz;
import defpackage.merbN6e;
import defpackage.mr6Lo5i;
import defpackage.nz7Qygf;
import defpackage.p2R7XI;
import defpackage.p54LN8d;
import defpackage.qaKvrPKX;
import defpackage.qv0;
import defpackage.r20;
import defpackage.rQxAQQ;
import defpackage.rcvRrKq;
import defpackage.rlfZEZGe;
import defpackage.s4NUsDJA4;
import defpackage.t1WXl4G;
import defpackage.t4;
import defpackage.tFO73nW;
import defpackage.ts1;
import defpackage.uz;
import defpackage.wz;
import defpackage.xQzMTix;
import defpackage.xc1;
import defpackage.yVa0xUh;
import defpackage.ypkVH;
import defpackage.zB4Pml1Uz;
import java.io.File;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MainActivity extends tFO73nW {
    /* JADX WARN: Can't wrap try/catch for region: R(18:10|11|12|(4:81|82|(1:84)(1:87)|85)(1:14)|15|(1:17)|18|(1:20)|21|(3:23|(1:25)(1:31)|(2:27|28)(2:29|30))|33|34|(5:36|37|38|(1:40)(5:42|(1:64)(1:50)|51|(1:55)|(3:58|59|(1:61)))|41)|73|74|(1:76)|77|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
    
        if (defpackage.T2AXuk0.BeCsUfuE(r1, ".kf", true) != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00d0, code lost:
    
        r8 = new defpackage.QTFpCLH(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ETXmI(Intent intent) {
        Uri data;
        Object qTFpCLH;
        if (!kpF3wsvz.efpUr(intent != null ? intent.getAction() : null, "android.intent.action.VIEW") || (data = intent.getData()) == null) {
            return;
        }
        boolean z = false;
        try {
            Cursor query = getContentResolver().query(data, new String[]{"_display_name"}, null, null, null);
            if (query != null) {
                try {
                    qTFpCLH = query.moveToFirst() ? query.getString(0) : null;
                    query.close();
                } finally {
                }
            } else {
                qTFpCLH = null;
            }
        } catch (Throwable th) {
            qTFpCLH = new QTFpCLH(th);
        }
        String str = (String) (qTFpCLH instanceof QTFpCLH ? null : qTFpCLH);
        if (str == null) {
            str = data.getLastPathSegment();
        }
        if (str != null) {
            if (T2AXuk0.BeCsUfuE(str, ".kfpreset", true)) {
                z = true;
            }
            if (z) {
                L0li8.f6rOkeW.setValue(data);
                return;
            } else {
                xQzMTix.f6rOkeW.setValue(data);
                return;
            }
        }
        InputStream openInputStream = getContentResolver().openInputStream(data);
        if (openInputStream != null) {
            try {
                byte[] bArr = new byte[16];
                int read = openInputStream.read(bArr);
                if (read > 0) {
                    int i = 3;
                    if (read < 3 || bArr[0] != -17 || bArr[1] != -69 || bArr[2] != -65) {
                        i = 0;
                    }
                    while (i < read && ahYTF0COw.nxY6Wnl((char) bArr[i])) {
                        i++;
                    }
                    if (i < read) {
                        if (bArr[i] == 123) {
                            z = true;
                        }
                    }
                }
                openInputStream.close();
            } finally {
            }
        }
        Object qTFpCLH2 = Boolean.valueOf(z);
        Object obj = Boolean.FALSE;
        if (qTFpCLH2 instanceof QTFpCLH) {
            qTFpCLH2 = obj;
        }
        z = ((Boolean) qTFpCLH2).booleanValue();
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:3:0x0007, B:4:0x0022, B:6:0x0028, B:10:0x0039, B:12:0x003d, B:13:0x003f, B:83:0x005d, B:86:0x0063, B:22:0x0080, B:24:0x009b, B:29:0x00b3, B:30:0x00c6, B:32:0x00cf, B:36:0x00db, B:38:0x00e3, B:39:0x00f1, B:45:0x0105, B:48:0x0112, B:50:0x0116, B:54:0x012c, B:56:0x0139, B:57:0x013e, B:59:0x0142, B:60:0x0147, B:62:0x014b, B:79:0x0153, B:16:0x0068, B:18:0x0072, B:91:0x0057, B:82:0x0051), top: B:2:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:3:0x0007, B:4:0x0022, B:6:0x0028, B:10:0x0039, B:12:0x003d, B:13:0x003f, B:83:0x005d, B:86:0x0063, B:22:0x0080, B:24:0x009b, B:29:0x00b3, B:30:0x00c6, B:32:0x00cf, B:36:0x00db, B:38:0x00e3, B:39:0x00f1, B:45:0x0105, B:48:0x0112, B:50:0x0116, B:54:0x012c, B:56:0x0139, B:57:0x013e, B:59:0x0142, B:60:0x0147, B:62:0x014b, B:79:0x0153, B:16:0x0068, B:18:0x0072, B:91:0x0057, B:82:0x0051), top: B:2:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0139 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:3:0x0007, B:4:0x0022, B:6:0x0028, B:10:0x0039, B:12:0x003d, B:13:0x003f, B:83:0x005d, B:86:0x0063, B:22:0x0080, B:24:0x009b, B:29:0x00b3, B:30:0x00c6, B:32:0x00cf, B:36:0x00db, B:38:0x00e3, B:39:0x00f1, B:45:0x0105, B:48:0x0112, B:50:0x0116, B:54:0x012c, B:56:0x0139, B:57:0x013e, B:59:0x0142, B:60:0x0147, B:62:0x014b, B:79:0x0153, B:16:0x0068, B:18:0x0072, B:91:0x0057, B:82:0x0051), top: B:2:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0142 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:3:0x0007, B:4:0x0022, B:6:0x0028, B:10:0x0039, B:12:0x003d, B:13:0x003f, B:83:0x005d, B:86:0x0063, B:22:0x0080, B:24:0x009b, B:29:0x00b3, B:30:0x00c6, B:32:0x00cf, B:36:0x00db, B:38:0x00e3, B:39:0x00f1, B:45:0x0105, B:48:0x0112, B:50:0x0116, B:54:0x012c, B:56:0x0139, B:57:0x013e, B:59:0x0142, B:60:0x0147, B:62:0x014b, B:79:0x0153, B:16:0x0068, B:18:0x0072, B:91:0x0057, B:82:0x0051), top: B:2:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014b A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:3:0x0007, B:4:0x0022, B:6:0x0028, B:10:0x0039, B:12:0x003d, B:13:0x003f, B:83:0x005d, B:86:0x0063, B:22:0x0080, B:24:0x009b, B:29:0x00b3, B:30:0x00c6, B:32:0x00cf, B:36:0x00db, B:38:0x00e3, B:39:0x00f1, B:45:0x0105, B:48:0x0112, B:50:0x0116, B:54:0x012c, B:56:0x0139, B:57:0x013e, B:59:0x0142, B:60:0x0147, B:62:0x014b, B:79:0x0153, B:16:0x0068, B:18:0x0072, B:91:0x0057, B:82:0x0051), top: B:2:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void attachBaseContext(Context context) {
        Object obj;
        Configuration configuration;
        Object obj2;
        yVa0xUh yva0xuh;
        Configuration configuration2;
        int i;
        int i2;
        Object qTFpCLH;
        Display display;
        Display.Mode mode;
        Float f;
        Float f2;
        int JYycKj;
        int i3;
        int i4;
        int i5;
        context.getClass();
        super.attachBaseContext(context);
        try {
            QU1NFV qu1nfv = yVa0xUh.QVd7WzeM;
            String string = ((SharedPreferences) merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).getString("ui_scale", null);
            qu1nfv.getClass();
            Iterator it = yVa0xUh.LyrUgTu.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    if (((yVa0xUh) obj2).ADIKda.equals(string)) {
                        break;
                    }
                }
            }
            yva0xuh = (yVa0xUh) obj2;
            if (yva0xuh == null) {
                yva0xuh = yVa0xUh.ETXmI;
            }
            configuration2 = context.getResources().getConfiguration();
            i = configuration2.densityDpi;
            i2 = DisplayMetrics.DENSITY_DEVICE_STABLE;
        } catch (Throwable th) {
            obj = new QTFpCLH(th);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                qTFpCLH = context.getDisplay();
            } catch (Throwable th2) {
                qTFpCLH = new QTFpCLH(th2);
            }
            if (qTFpCLH instanceof QTFpCLH) {
                qTFpCLH = null;
            }
            display = (Display) qTFpCLH;
            if (display != null) {
                if (i > 0 && display != null) {
                    display.getRealSize(new Point());
                    float f3 = i;
                    float min = (Math.min(r11.x, r11.y) * 160) / f3;
                    mode = display.getMode();
                    if (mode != null) {
                        int min2 = Math.min(mode.getPhysicalWidth(), mode.getPhysicalHeight());
                        Integer valueOf = Integer.valueOf(min2);
                        if (min2 <= 0 || i2 <= 0) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            f = Float.valueOf((valueOf.intValue() * 160) / i2);
                            yva0xuh.getClass();
                            f2 = yva0xuh.AAWjF6fH;
                            float f4 = 1.0f;
                            if (f2 != null) {
                                float floatValue = f2.floatValue();
                                if (min > MPkTA3x.ezDzCv6) {
                                    float max = Math.max((f == null || f.floatValue() <= MPkTA3x.ezDzCv6) ? 1.0f : min / Math.max(f.floatValue(), 384.0f), 1.0f);
                                    float f5 = max * floatValue;
                                    if (floatValue < 1.0f) {
                                        f4 = f5 > 2.0f ? 2.0f : f5;
                                    } else {
                                        float max2 = Math.max(min / 320.0f, max);
                                        if (f5 > max2) {
                                            f5 = max2;
                                        }
                                        f4 = p54LN8d.j8bBm6Bc(f5, 1.0f, 2.0f);
                                    }
                                }
                            }
                            JYycKj = QJYaQJypl.JYycKj(f3 * f4);
                            N1wyc.AAWjF6fH = new czmLhNTR(yva0xuh, f4, i, QJYaQJypl.JYycKj(min), JYycKj);
                            if (JYycKj != i && JYycKj > 0) {
                                float f6 = JYycKj / f3;
                                Configuration configuration3 = new Configuration();
                                configuration3.densityDpi = JYycKj;
                                i3 = configuration2.screenWidthDp;
                                if (i3 > 0) {
                                    configuration3.screenWidthDp = (int) (i3 / f6);
                                }
                                i4 = configuration2.screenHeightDp;
                                if (i4 > 0) {
                                    configuration3.screenHeightDp = (int) (i4 / f6);
                                }
                                i5 = configuration2.smallestScreenWidthDp;
                                obj = configuration3;
                                if (i5 > 0) {
                                    configuration3.smallestScreenWidthDp = (int) (i5 / f6);
                                    obj = configuration3;
                                }
                                configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
                                if (configuration != null) {
                                    try {
                                        applyOverrideConfiguration(configuration);
                                        return;
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                return;
                            }
                            obj = null;
                            configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
                            if (configuration != null) {
                            }
                        }
                    }
                    f = null;
                    yva0xuh.getClass();
                    f2 = yva0xuh.AAWjF6fH;
                    float f42 = 1.0f;
                    if (f2 != null) {
                    }
                    JYycKj = QJYaQJypl.JYycKj(f3 * f42);
                    N1wyc.AAWjF6fH = new czmLhNTR(yva0xuh, f42, i, QJYaQJypl.JYycKj(min), JYycKj);
                    if (JYycKj != i) {
                        float f62 = JYycKj / f3;
                        Configuration configuration32 = new Configuration();
                        configuration32.densityDpi = JYycKj;
                        i3 = configuration2.screenWidthDp;
                        if (i3 > 0) {
                        }
                        i4 = configuration2.screenHeightDp;
                        if (i4 > 0) {
                        }
                        i5 = configuration2.smallestScreenWidthDp;
                        obj = configuration32;
                        if (i5 > 0) {
                        }
                        configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
                        if (configuration != null) {
                        }
                    }
                    obj = null;
                    configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
                    if (configuration != null) {
                    }
                }
                N1wyc.AAWjF6fH = null;
                obj = null;
                configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
                if (configuration != null) {
                }
            }
        }
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (i > 0) {
            display.getRealSize(new Point());
            float f32 = i;
            float min3 = (Math.min(r11.x, r11.y) * 160) / f32;
            mode = display.getMode();
            if (mode != null) {
            }
            f = null;
            yva0xuh.getClass();
            f2 = yva0xuh.AAWjF6fH;
            float f422 = 1.0f;
            if (f2 != null) {
            }
            JYycKj = QJYaQJypl.JYycKj(f32 * f422);
            N1wyc.AAWjF6fH = new czmLhNTR(yva0xuh, f422, i, QJYaQJypl.JYycKj(min3), JYycKj);
            if (JYycKj != i) {
            }
            obj = null;
            configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
            if (configuration != null) {
            }
        }
        N1wyc.AAWjF6fH = null;
        obj = null;
        configuration = (Configuration) (obj instanceof QTFpCLH ? null : obj);
        if (configuration != null) {
        }
    }

    @Override // defpackage.tFO73nW, android.app.Activity
    public final void onCreate(Bundle bundle) {
        rcvRrKq wzVar;
        zB4Pml1Uz zb4pml1uz;
        String string;
        String string2;
        InstallSourceInfo installSourceInfo;
        String installingPackageName;
        String initiatingPackageName;
        super.onCreate(bundle);
        ToolsOverlay.attach(this);
        xc1.ADIKda = "1.7.0";
        xc1.AAWjF6fH = 41;
        xc1.QVd7WzeM = "2026-11-26";
        Thread.setDefaultUncaughtExceptionHandler(new rlfZEZGe(getApplicationContext(), Thread.getDefaultUncaughtExceptionHandler()));
        Context applicationContext = getApplicationContext();
        r20.wZgCypW = applicationContext;
        if (r20.K9OlLG == null) {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("keyflow_settings", 0);
            String string3 = sharedPreferences.getString("gpuRenderer", null);
            if (string3 == null || FrFCZD.M2b6zB(string3)) {
                string3 = null;
            }
            if (string3 != null) {
                String string4 = sharedPreferences.getString("gpuVendor", "");
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = sharedPreferences.getString("gpuVersion", "");
                r20.K9OlLG = new LP68i51(string3, string4, string5 != null ? string5 : "");
            }
        }
        HashSet hashSet = jsGAsd.f6rOkeW;
        try {
            p2R7XI f6rOkeW = p2R7XI.f6rOkeW();
            f6rOkeW.ezDzCv6("build_date", xc1.QVd7WzeM);
            String[] strArr = Build.SUPPORTED_ABIS;
            strArr.getClass();
            String str = strArr.length == 0 ? null : strArr[0];
            if (str == null) {
                str = "unknown";
            }
            f6rOkeW.ezDzCv6("abi", str);
            String VIhQS3 = r20.VIhQS3();
            if (VIhQS3 != null) {
                f6rOkeW.ezDzCv6("gpu", VIhQS3);
            }
            String rDKpR1 = t4.rDKpR1(this);
            if (FrFCZD.M2b6zB(rDKpR1)) {
                rDKpR1 = null;
            }
            if (rDKpR1 != null) {
                f6rOkeW.ezDzCv6("tester", rDKpR1);
            }
            String str2 = "none";
            PackageManager packageManager = getPackageManager();
            String packageName = getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                installSourceInfo = packageManager.getInstallSourceInfo(packageName);
                installSourceInfo.getClass();
                installingPackageName = installSourceInfo.getInstallingPackageName();
                if (installingPackageName == null) {
                    installingPackageName = "none";
                }
                f6rOkeW.ezDzCv6("installer", installingPackageName);
                initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                if (initiatingPackageName != null) {
                    str2 = initiatingPackageName;
                }
                f6rOkeW.ezDzCv6("installer_from", str2);
            } else {
                String installerPackageName = packageManager.getInstallerPackageName(packageName);
                if (installerPackageName != null) {
                    str2 = installerPackageName;
                }
                f6rOkeW.ezDzCv6("installer", str2);
            }
        } catch (Throwable unused) {
        }
        mr6Lo5i mr6lo5i = mr6Lo5i.f6rOkeW;
        File file = new File(getCacheDir(), "waveforms");
        mr6Lo5i.ADIKda = file;
        mr6Lo5i.HFMOOd6dn.execute(new KOgUSif(file, 0));
        gYBOG gybog = gYBOG.f6rOkeW;
        File file2 = new File(getCacheDir(), "filmstrips");
        gYBOG.AAWjF6fH = file2;
        gYBOG.pCMOplmOO.execute(new KOgUSif(file2, 2));
        File file3 = D6XXVv2Lc.f6rOkeW;
        File file4 = new File(getCacheDir(), "optimized");
        File file5 = new File(file4, "v2");
        D6XXVv2Lc.f6rOkeW = file5;
        D6XXVv2Lc.ul9uLJUM.execute(new gSRIzyH7(file4, 16, file5));
        Context applicationContext2 = getApplicationContext();
        VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
        applicationContext2.getClass();
        rQxAQQ jFnKp = XG3j23Tea.jFnKp(applicationContext2);
        File cacheDir = applicationContext2.getCacheDir();
        cacheDir.getClass();
        File filesDir = applicationContext2.getFilesDir();
        filesDir.getClass();
        Ac1xaIjt9.f6rOkeW = new QKMLIJF3(jFnKp, cacheDir, filesDir);
        Context applicationContext3 = getApplicationContext();
        applicationContext3.getClass();
        rQxAQQ jFnKp2 = XG3j23Tea.jFnKp(applicationContext3);
        jFnKp2.getClass();
        if (!(kg2B870dM.ezDzCv6 instanceof KVd62hH5)) {
            kg2B870dM.ezDzCv6 = new KVd62hH5(jFnKp2);
        }
        t1WXl4G.whjgU.ul9uLJUM(this);
        ZrEd35 zrEd35 = ZrEd35.f6rOkeW;
        bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
        gUgBW1mY gugbw1my = nz7Qygf.AAWjF6fH;
        gugbw1my.DeqBrqJkz();
        try {
            if (nz7Qygf.ADIKda == null) {
                SharedPreferences sharedPreferences2 = getApplicationContext().getSharedPreferences("keyflow_entitlements", 0);
                nz7Qygf.ADIKda = new qv0(sharedPreferences2);
                nz7Qygf.l844Z = sharedPreferences2.getBoolean("pro_active", false);
                if (nz7Qygf.l844Z && (string = sharedPreferences2.getString("pro_receipt", null)) != null && (string2 = sharedPreferences2.getString("pro_signature", null)) != null) {
                    zb4pml1uz = new zB4Pml1Uz(string, string2);
                    nz7Qygf.UgSSdblux = zb4pml1uz;
                    bW8tfPp bw8tfpp2 = nz7Qygf.HFMOOd6dn;
                    Long valueOf = Long.valueOf(sharedPreferences2.getLong("verified_at", 0L));
                    bw8tfpp2.getClass();
                    bw8tfpp2.AAWjF6fH(null, valueOf);
                    nz7Qygf.ezDzCv6();
                }
                zb4pml1uz = null;
                nz7Qygf.UgSSdblux = zb4pml1uz;
                bW8tfPp bw8tfpp22 = nz7Qygf.HFMOOd6dn;
                Long valueOf2 = Long.valueOf(sharedPreferences2.getLong("verified_at", 0L));
                bw8tfpp22.getClass();
                bw8tfpp22.AAWjF6fH(null, valueOf2);
                nz7Qygf.ezDzCv6();
            }
            gugbw1my.A05T2PMh();
            if (ZrEd35.ezDzCv6 == null) {
                Context applicationContext4 = getApplicationContext();
                AW1fgN aW1fgN = ZrEd35.whjgU;
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                kpF3wsvz.udFZ2CUi(aW1fgN, Mw1GEbyG.QVd7WzeM, null, new LFDtkYYx(applicationContext4, null, 0), 2);
                Context applicationContext5 = getApplicationContext();
                ypkVH ypkvh = new ypkVH(applicationContext5);
                ypkvh.ezDzCv6 = zrEd35;
                ypkvh.f6rOkeW = new gYOzq72AO(2);
                ypkvh.ul9uLJUM = true;
                if (applicationContext5 == null) {
                    hLre3N.wZgCypW("Please provide a valid Context.");
                    return;
                }
                if (ypkvh.ezDzCv6 == null) {
                    hLre3N.wZgCypW("Please provide a valid listener for purchases updates.");
                    return;
                }
                if (ypkvh.f6rOkeW == null) {
                    hLre3N.wZgCypW("Pending purchases for one-time products must be supported.");
                    return;
                }
                ypkvh.f6rOkeW.getClass();
                ZrEd35 zrEd352 = ypkvh.ezDzCv6;
                gYOzq72AO gyozq72ao = ypkvh.f6rOkeW;
                if (zrEd352 != null) {
                    ZrEd35 zrEd353 = ypkvh.ezDzCv6;
                    wzVar = ypkvh.f6rOkeW() ? new wz(gyozq72ao, applicationContext5, zrEd353, ypkvh) : new rcvRrKq(gyozq72ao, applicationContext5, zrEd353, ypkvh);
                } else {
                    wzVar = ypkvh.f6rOkeW() ? new wz(gyozq72ao, applicationContext5, ypkvh) : new rcvRrKq(gyozq72ao, applicationContext5, ypkvh);
                }
                ZrEd35.ezDzCv6 = wzVar;
                bW8tfPp bw8tfpp3 = ZrEd35.ul9uLJUM;
                IR1o9YFUW iR1o9YFUW = IR1o9YFUW.ADIKda;
                bw8tfpp3.getClass();
                bw8tfpp3.AAWjF6fH(null, iR1o9YFUW);
                wzVar.ul9uLJUM(new ts1(12));
            }
            MxOrvpb7.jFnKp = false;
            if (TPDmsCDd.ezDzCv6.compareAndSet(false, true)) {
                Thread thread = new Thread(new KOgUSif(getFilesDir(), 1), "orphan-file-sweep");
                thread.setPriority(1);
                thread.start();
            }
            if (bundle == null) {
                ETXmI(getIntent());
            }
            I5TUgJER i5TUgJER = uz.whjgU;
            ViewGroup.LayoutParams layoutParams = Hd3XeHM.f6rOkeW;
            View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
            YNwxC7nU yNwxC7nU = childAt instanceof YNwxC7nU ? (YNwxC7nU) childAt : null;
            if (yNwxC7nU != null) {
                yNwxC7nU.setParentCompositionContext(null);
                yNwxC7nU.setContent(i5TUgJER);
                return;
            }
            YNwxC7nU yNwxC7nU2 = new YNwxC7nU(this);
            yNwxC7nU2.setParentCompositionContext(null);
            yNwxC7nU2.setContent(i5TUgJER);
            View decorView = getWindow().getDecorView();
            if (BfODZc.YjE2wtb2(decorView) == null) {
                decorView.setTag(com.eureka.keytools.R.id.view_tree_lifecycle_owner, this);
            }
            if (s4NUsDJA4.AAWjF6fH(decorView) == null) {
                decorView.setTag(com.eureka.keytools.R.id.view_tree_view_model_store_owner, this);
            }
            if (qaKvrPKX.yzolvGg(decorView) == null) {
                decorView.setTag(com.eureka.keytools.R.id.view_tree_saved_state_registry_owner, this);
            }
            setContentView(yNwxC7nU2, Hd3XeHM.f6rOkeW);
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    @Override // defpackage.tFO73nW, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        ETXmI(intent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        ZrEd35 zrEd35 = ZrEd35.f6rOkeW;
        if (ZrEd35.ezDzCv6 == null) {
            return;
        }
        kpF3wsvz.udFZ2CUi(ZrEd35.whjgU, null, null, new dsWbGlE(2, null, 2), 3);
    }
}
