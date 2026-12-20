package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.util.Locale;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Ads_rn {
    public final String AAWjF6fH;
    public final String ADIKda;
    public final int ETXmI;
    public final boolean HFMOOd6dn;
    public final String LyrUgTu;
    public final float QVd7WzeM;
    public final boolean UgSSdblux;
    public final boolean ezDzCv6;
    public int f6rOkeW;
    public final String l844Z;
    public final boolean pCMOplmOO;
    public final boolean ul9uLJUM;
    public int whjgU;
    public final int yzolvGg;

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(1:3)(1:35)|4|(1:6)(1:34)|7|(3:28|29|(7:31|10|11|12|(1:14)|16|(2:20|21)(1:23)))|9|10|11|12|(0)|16|(1:24)(3:18|20|21)) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00af A[Catch: Exception -> 0x00d7, TRY_LEAVE, TryCatch #1 {Exception -> 0x00d7, blocks: (B:12:0x00a1, B:14:0x00af), top: B:11:0x00a1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Ads_rn(Context context) {
        ActivityInfo activityInfo;
        PackageInfo ezDzCv6;
        String sb;
        Resources resources;
        DisplayMetrics displayMetrics;
        PackageInfo ezDzCv62;
        PackageManager packageManager = context.getPackageManager();
        PoseTrack_tc.f6rOkeW(context);
        whjgU(context);
        ezDzCv6(context);
        ul9uLJUM(context);
        Locale locale = Locale.getDefault();
        this.ezDzCv6 = l844Z(packageManager, "geo:0,0?q=donuts") != null;
        this.ul9uLJUM = l844Z(packageManager, "http://www.google.com") != null;
        this.l844Z = locale.getCountry();
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        this.UgSSdblux = pj0.VqSO4Lt();
        this.HFMOOd6dn = EffectDef_mkhcLAB.w1oFEcp8(context);
        this.pCMOplmOO = EffectDef_mkhcLAB.tGbU5au(context);
        this.ADIKda = locale.getLanguage();
        ResolveInfo l844Z = l844Z(packageManager, "market://details?id=com.google.android.gms.ads");
        String str = null;
        if (l844Z != null && (activityInfo = l844Z.activityInfo) != null) {
            try {
                ezDzCv6 = F2hTx.f6rOkeW(context).ezDzCv6(0, activityInfo.packageName);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (ezDzCv6 != null) {
                int i = ezDzCv6.versionCode;
                String str2 = activityInfo.packageName;
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 1 + String.valueOf(str2).length());
                sb2.append(i);
                sb2.append(".");
                sb2.append(str2);
                sb = sb2.toString();
                this.AAWjF6fH = sb;
                ezDzCv62 = F2hTx.f6rOkeW(context).ezDzCv6(Token.CATCH, "com.android.vending");
                if (ezDzCv62 != null) {
                    int i2 = ezDzCv62.versionCode;
                    String str3 = ezDzCv62.packageName;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 1 + String.valueOf(str3).length());
                    sb3.append(i2);
                    sb3.append(".");
                    sb3.append(str3);
                    str = sb3.toString();
                }
                this.LyrUgTu = str;
                resources = context.getResources();
                if (resources == null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    this.QVd7WzeM = displayMetrics.density;
                    this.ETXmI = displayMetrics.widthPixels;
                    this.yzolvGg = displayMetrics.heightPixels;
                }
                return;
            }
        }
        sb = null;
        this.AAWjF6fH = sb;
        ezDzCv62 = F2hTx.f6rOkeW(context).ezDzCv6(Token.CATCH, "com.android.vending");
        if (ezDzCv62 != null) {
        }
        this.LyrUgTu = str;
        resources = context.getResources();
        if (resources == null) {
            return;
        }
        this.QVd7WzeM = displayMetrics.density;
        this.ETXmI = displayMetrics.widthPixels;
        this.yzolvGg = displayMetrics.heightPixels;
    }

    public static ResolveInfo l844Z(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), Parser.ARGC_LIMIT);
        } catch (Throwable th) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("DeviceInfo.getResolveInfo", th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6(Context context) {
        int networkType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        telephonyManager.getNetworkOperator();
        if (EffectDef_t4.K9OlLG()) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HHd6iUr)).booleanValue()) {
                networkType = 0;
                this.whjgU = networkType;
                telephonyManager.getPhoneType();
                this.f6rOkeW = -2;
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                if (UI_d22.ezDzCv6(context)) {
                    return;
                }
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    this.f6rOkeW = activeNetworkInfo.getType();
                    activeNetworkInfo.getDetailedState().ordinal();
                } else {
                    this.f6rOkeW = -1;
                }
                connectivityManager.isActiveNetworkMetered();
                return;
            }
        }
        networkType = telephonyManager.getNetworkType();
        this.whjgU = networkType;
        telephonyManager.getPhoneType();
        this.f6rOkeW = -2;
        UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
        if (UI_d22.ezDzCv6(context)) {
        }
    }

    public final sn f6rOkeW() {
        return new sn(this.ezDzCv6, this.ul9uLJUM, this.l844Z, this.UgSSdblux, this.HFMOOd6dn, this.pCMOplmOO, this.ADIKda, this.AAWjF6fH, this.LyrUgTu, this.f6rOkeW, this.whjgU, this.QVd7WzeM, this.ETXmI, this.yzolvGg);
    }

    public final void ul9uLJUM(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent registerReceiver = (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WYmajH)).booleanValue() || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
        if (registerReceiver != null) {
            registerReceiver.getIntExtra("status", -1);
            registerReceiver.getIntExtra("level", -1);
            registerReceiver.getIntExtra("scale", -1);
        }
    }

    public final void whjgU(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null) {
            try {
                audioManager.getMode();
                audioManager.isMusicActive();
                audioManager.isSpeakerphoneOn();
                audioManager.getStreamVolume(3);
                audioManager.getRingerMode();
                audioManager.getStreamVolume(2);
            } catch (Throwable th) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("DeviceInfo.gatherAudioInfo", th);
            }
        }
    }

    public Ads_rn(Context context, sn snVar) {
        PoseTrack_tc.f6rOkeW(context);
        whjgU(context);
        ezDzCv6(context);
        ul9uLJUM(context);
        String str = Build.FINGERPRINT;
        String str2 = Build.DEVICE;
        gd.f6rOkeW(context);
        this.ezDzCv6 = snVar.f6rOkeW;
        this.ul9uLJUM = snVar.whjgU;
        this.l844Z = snVar.ezDzCv6;
        this.UgSSdblux = snVar.ul9uLJUM;
        this.HFMOOd6dn = snVar.l844Z;
        this.pCMOplmOO = snVar.UgSSdblux;
        this.ADIKda = snVar.HFMOOd6dn;
        this.AAWjF6fH = snVar.pCMOplmOO;
        this.LyrUgTu = snVar.ADIKda;
        this.QVd7WzeM = snVar.ETXmI;
        this.ETXmI = snVar.yzolvGg;
        this.yzolvGg = snVar.LyrUgTu;
    }
}
