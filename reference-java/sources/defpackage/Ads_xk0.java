package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class Ads_xk0 implements Callable {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ Ads_xk0(c81 c81Var) {
        this.f6rOkeW = 2;
        c81 c81Var2 = c81.AAWjF6fH;
        this.whjgU = c81Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:73|(2:76|74)|77|78|(3:135|136|(25:138|139|140|141|142|82|83|(18:85|86|87|(1:89)(3:126|(1:128)|129)|90|91|(3:94|(3:97|(11:100|101|102|(1:123)(1:106)|107|(2:109|(1:111)(1:121))(1:122)|112|(1:114)(1:120)|(1:116)(1:119)|117|118)(1:99)|95)|124)|125|102|(1:104)|123|107|(0)(0)|112|(0)(0)|(0)(0)|117|118)|131|87|(0)(0)|90|91|(3:94|(1:95)|124)|125|102|(0)|123|107|(0)(0)|112|(0)(0)|(0)(0)|117|118))|80|81|82|83|(0)|131|87|(0)(0)|90|91|(0)|125|102|(0)|123|107|(0)(0)|112|(0)(0)|(0)(0)|117|118) */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0242 A[Catch: Exception -> 0x026e, TRY_LEAVE, TryCatch #1 {Exception -> 0x026e, blocks: (B:83:0x0234, B:85:0x0242), top: B:82:0x0234 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02d0  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        ActivityInfo activityInfo;
        PackageInfo ezDzCv6;
        boolean Ads_z;
        String sb;
        String str;
        qc qcVar;
        g5 g5Var;
        String str2;
        List<ResolveInfo> queryIntentActivities;
        boolean z2;
        int i;
        PackageInfo ezDzCv62;
        int i2;
        boolean z3;
        int i3;
        Object apply;
        int i4 = 1;
        int i5 = 0;
        String str3 = null;
        switch (this.f6rOkeW) {
            case 0:
                xh0 xh0Var = (xh0) this.whjgU;
                Context context = (Context) xh0Var.ezDzCv6;
                PackageManager packageManager = context.getPackageManager();
                Locale locale = Locale.getDefault();
                ResolveInfo resolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=donuts")), Parser.ARGC_LIMIT);
                ResolveInfo resolveActivity2 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com")), Parser.ARGC_LIMIT);
                String country = locale.getCountry();
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                boolean VqSO4Lt = pj0.VqSO4Lt();
                boolean w1oFEcp8 = EffectDef_mkhcLAB.w1oFEcp8(context);
                boolean tGbU5au = EffectDef_mkhcLAB.tGbU5au(context);
                String language = locale.getLanguage();
                ArrayList arrayList = new ArrayList();
                LocaleList localeList = LocaleList.getDefault();
                for (int i6 = 0; i6 < localeList.size(); i6++) {
                    arrayList.add(localeList.get(i6).getLanguage());
                }
                ResolveInfo resolveActivity3 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.android.gms.ads")), Parser.ARGC_LIMIT);
                if (resolveActivity3 != null && (activityInfo = resolveActivity3.activityInfo) != null) {
                    try {
                        ezDzCv6 = F2hTx.f6rOkeW(context).ezDzCv6(0, activityInfo.packageName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (ezDzCv6 != null) {
                        int i7 = ezDzCv6.versionCode;
                        String str4 = activityInfo.packageName;
                        Ads_z = true;
                        try {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i7).length() + 1 + String.valueOf(str4).length());
                            sb2.append(i7);
                            sb2.append(".");
                            sb2.append(str4);
                            sb = sb2.toString();
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        ezDzCv62 = F2hTx.f6rOkeW(context).ezDzCv6(Token.CATCH, "com.android.vending");
                        if (ezDzCv62 != null) {
                            int Ads_i8 = ezDzCv62.versionCode;
                            String str5 = ezDzCv62.packageName;
                            StringBuilder sb3 = new StringBuilder(String.valueOf(Ads_i8).length() + 1 + String.valueOf(str5).length());
                            sb3.append(Ads_i8);
                            sb3.append(".");
                            sb3.append(str5);
                            str = sb3.toString();
                            String str6 = Build.FINGERPRINT;
                            String language2 = Locale.getDefault().getLanguage();
                            qcVar = PoseTrack_tc.V0lNCJI;
                            g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                pw j8bBm6Bc = UI_d22.j8bBm6Bc(context);
                                String str7 = j8bBm6Bc.ADIKda;
                                str3 = j8bBm6Bc.AAWjF6fH;
                                str2 = str7;
                            } else {
                                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.OJBakbOE)).booleanValue()) {
                                    language2 = UI_d22.j8bBm6Bc(context).ADIKda;
                                }
                                str2 = language2;
                            }
                            String str8 = str3;
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                            ResolveInfo resolveActivity4 = packageManager.resolveActivity(intent, 0);
                            queryIntentActivities = packageManager.queryIntentActivities(intent, Parser.ARGC_LIMIT);
                            if (queryIntentActivities != null && resolveActivity4 != null) {
                                for (i = 0; i < queryIntentActivities.size(); i++) {
                                    if (resolveActivity4.activityInfo.name.equals(queryIntentActivities.get(i).activityInfo.name)) {
                                        z2 = resolveActivity4.activityInfo.packageName.equals(EffectDef_L2rF0s4.Nz1TwXGk(context));
                                        UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                                        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                                        qc qcVar2 = PoseTrack_tc.btfjPLm;
                                        Ads_sc scVar = g5.l844Z.ezDzCv6;
                                        boolean Ads_z4 = (((Boolean) scVar.f6rOkeW(qcVar2)).booleanValue() || !UI_d22.ul9uLJUM(context)) ? false : Ads_z;
                                        String AAWjF6fH = !((Boolean) scVar.f6rOkeW(PoseTrack_tc.fEbMuq)).booleanValue() ? ((Boolean) scVar.f6rOkeW(PoseTrack_tc.HJSUd)).booleanValue() ? (String) xh0Var.l844Z : pj0.AAWjF6fH(context) : "";
                                        boolean z5 = resolveActivity2 == null ? Ads_z : false;
                                        boolean z6 = resolveActivity == null ? Ads_z : false;
                                        fc0 fc0Var = (fc0) xh0Var.whjgU;
                                        String str9 = Build.MODEL;
                                        return new wk0(z6, z5, country, VqSO4Lt, w1oFEcp8, tGbU5au, language, arrayList, sb, str, z2, availableBytes, Ads_z4, AAWjF6fH, Build.VERSION.SDK_INT, str2, str8, fc0Var.f6rOkeW());
                                    }
                                }
                            }
                            z2 = false;
                            UI_d22 d22Var22 = h32.YjE2wtb2.ezDzCv6;
                            long availableBytes2 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                            qc qcVar22 = PoseTrack_tc.btfjPLm;
                            Ads_sc scVar2 = g5.l844Z.ezDzCv6;
                            if (((Boolean) scVar2.f6rOkeW(qcVar22)).booleanValue()) {
                            }
                            String AAWjF6fH2 = !((Boolean) scVar2.f6rOkeW(PoseTrack_tc.fEbMuq)).booleanValue() ? ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.HJSUd)).booleanValue() ? (String) xh0Var.l844Z : pj0.AAWjF6fH(context) : "";
                            if (resolveActivity2 == null) {
                            }
                            if (resolveActivity == null) {
                            }
                            fc0 fc0Var2 = (fc0) xh0Var.whjgU;
                            String str92 = Build.MODEL;
                            return new wk0(z6, z5, country, VqSO4Lt, w1oFEcp8, tGbU5au, language, arrayList, sb, str, z2, availableBytes2, Ads_z4, AAWjF6fH2, Build.VERSION.SDK_INT, str2, str8, fc0Var2.f6rOkeW());
                        }
                        str = null;
                        String str62 = Build.FINGERPRINT;
                        String language22 = Locale.getDefault().getLanguage();
                        qcVar = PoseTrack_tc.V0lNCJI;
                        g5Var = g5.l844Z;
                        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        }
                        String str82 = str3;
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                        ResolveInfo resolveActivity42 = packageManager.resolveActivity(intent2, 0);
                        queryIntentActivities = packageManager.queryIntentActivities(intent2, Parser.ARGC_LIMIT);
                        if (queryIntentActivities != null) {
                            while (i < queryIntentActivities.size()) {
                            }
                        }
                        z2 = false;
                        UI_d22 d22Var222 = h32.YjE2wtb2.ezDzCv6;
                        long availableBytes22 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                        qc qcVar222 = PoseTrack_tc.btfjPLm;
                        Ads_sc scVar22 = g5.l844Z.ezDzCv6;
                        if (((Boolean) scVar22.f6rOkeW(qcVar222)).booleanValue()) {
                        }
                        String AAWjF6fH22 = !((Boolean) scVar22.f6rOkeW(PoseTrack_tc.fEbMuq)).booleanValue() ? ((Boolean) scVar22.f6rOkeW(PoseTrack_tc.HJSUd)).booleanValue() ? (String) xh0Var.l844Z : pj0.AAWjF6fH(context) : "";
                        if (resolveActivity2 == null) {
                        }
                        if (resolveActivity == null) {
                        }
                        fc0 fc0Var22 = (fc0) xh0Var.whjgU;
                        String str922 = Build.MODEL;
                        return new wk0(z6, z5, country, VqSO4Lt, w1oFEcp8, tGbU5au, language, arrayList, sb, str, z2, availableBytes22, Ads_z4, AAWjF6fH22, Build.VERSION.SDK_INT, str2, str82, fc0Var22.f6rOkeW());
                    }
                }
                Ads_z = true;
                sb = null;
                ezDzCv62 = F2hTx.f6rOkeW(context).ezDzCv6(Token.CATCH, "com.android.vending");
                if (ezDzCv62 != null) {
                }
                str = null;
                String str622 = Build.FINGERPRINT;
                String language222 = Locale.getDefault().getLanguage();
                qcVar = PoseTrack_tc.V0lNCJI;
                g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                }
                String str822 = str3;
                Intent intent22 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
                ResolveInfo resolveActivity422 = packageManager.resolveActivity(intent22, 0);
                queryIntentActivities = packageManager.queryIntentActivities(intent22, Parser.ARGC_LIMIT);
                if (queryIntentActivities != null) {
                }
                z2 = false;
                UI_d22 d22Var2222 = h32.YjE2wtb2.ezDzCv6;
                long availableBytes222 = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
                qc qcVar2222 = PoseTrack_tc.btfjPLm;
                Ads_sc scVar222 = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar222.f6rOkeW(qcVar2222)).booleanValue()) {
                }
                String AAWjF6fH222 = !((Boolean) scVar222.f6rOkeW(PoseTrack_tc.fEbMuq)).booleanValue() ? ((Boolean) scVar222.f6rOkeW(PoseTrack_tc.HJSUd)).booleanValue() ? (String) xh0Var.l844Z : pj0.AAWjF6fH(context) : "";
                if (resolveActivity2 == null) {
                }
                if (resolveActivity == null) {
                }
                fc0 fc0Var222 = (fc0) xh0Var.whjgU;
                String str9222 = Build.MODEL;
                return new wk0(z6, z5, country, VqSO4Lt, w1oFEcp8, tGbU5au, language, arrayList, sb, str, z2, availableBytes222, Ads_z4, AAWjF6fH222, Build.VERSION.SDK_INT, str2, str822, fc0Var222.f6rOkeW());
            case 1:
                Context context2 = ((ki0) this.whjgU).ezDzCv6;
                TelephonyManager telephonyManager = (TelephonyManager) context2.getSystemService("phone");
                String networkOperator = telephonyManager.getNetworkOperator();
                int phoneType = telephonyManager.getPhoneType();
                h32 h32Var = h32.YjE2wtb2;
                UI_d22 d22Var3 = h32Var.ezDzCv6;
                int UI_i9 = -1;
                if (UI_d22.ezDzCv6(context2)) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        int type = activeNetworkInfo.getType();
                        UI_i9 = activeNetworkInfo.getDetailedState().ordinal();
                        i3 = type;
                    } else {
                        i3 = -1;
                    }
                    z3 = connectivityManager.isActiveNetworkMetered();
                    i2 = i3;
                } else {
                    i2 = -2;
                    z3 = false;
                }
                return new yk0(networkOperator, i2, h32Var.UgSSdblux.ul9uLJUM(context2), phoneType, z3, UI_i9);
            case 2:
                String str10 = (String) ((c81) this.whjgU).ADIKda;
                c81 c81Var = c81.AAWjF6fH;
                return new fj0(str10, i4, str3);
            case 3:
                return new bk0(3, (List) ((ni0) this.whjgU).ezDzCv6);
            case 4:
                ((uo0) this.whjgU).mo310f6rOkeW();
                return null;
            case 5:
                Context context3 = (Context) ((PoseTrack_BwRocq) this.whjgU).ADIKda;
                return PoseTrack_fr1.wG8XtF(context3, context3.getPackageName(), Integer.toString(context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionCode));
            case 6:
                vw0 vw0Var = (vw0) this.whjgU;
                synchronized (vw0Var) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(vw0Var.f6rOkeW);
                        try {
                            apply = vw0Var.ezDzCv6.YjE2wtb2(fileInputStream);
                            fileInputStream.close();
                        } finally {
                        }
                    } catch (FileNotFoundException unused3) {
                        apply = vw0Var.ezDzCv6.UgSSdblux();
                    } catch (IOException e) {
                        apply = vw0Var.ul9uLJUM.apply(new tw0(e));
                    } catch (tw0 e2) {
                        apply = vw0Var.ul9uLJUM.apply(e2);
                    }
                }
                return apply;
            case 7:
                UI_ox0 ox0Var = (UI_ox0) this.whjgU;
                ((ux0) ox0Var.ezDzCv6.ul9uLJUM()).f6rOkeW();
                ((dy0) ox0Var.whjgU.ul9uLJUM()).f6rOkeW();
                return null;
            case 8:
                return ((jr1) this.whjgU).ul9uLJUM();
            case 9:
                UI_w01 w01Var = (UI_w01) this.whjgU;
                N8jPnP9z n8jPnP9z = new N8jPnP9z(13, w01Var);
                synchronized (w01Var) {
                    f11 f11Var = w01Var.whjgU;
                    h71 vnhhF08tq = PoseTrack_fr1.vnhhF08tq(GLRender_Nah0nt.lfEweIeJ(new v01(w01Var.f6rOkeW, i5, w01Var.ezDzCv6)), n8jPnP9z, w01Var.ul9uLJUM);
                    f11Var.l844Z(52, vnhhF08tq);
                    w01Var.UgSSdblux = vnhhF08tq;
                }
                return "";
            case 10:
                UI_d11 d11Var = (UI_d11) this.whjgU;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                d11Var.f6rOkeW.registerReceiver(d11Var, intentFilter);
                return null;
            default:
                oj0 oj0Var = UI_d22.ETXmI;
                UI_d22 d22Var4 = h32.YjE2wtb2.ezDzCv6;
                return UI_d22.wZgCypW((Uri) this.whjgU);
        }
    }

    public /* synthetic */ Ads_xk0(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }
}
