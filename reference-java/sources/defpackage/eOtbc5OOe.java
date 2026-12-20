package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.eureka.keytools.R;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import java.util.Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public class eOtbc5OOe {
    public static final int f6rOkeW;
    public static final eOtbc5OOe whjgU;

    static {
        int i = mIuZtFwRG.ezDzCv6;
        f6rOkeW = 12451000;
        whjgU = new eOtbc5OOe();
    }

    public static int f6rOkeW(Context context) {
        int i = mIuZtFwRG.ezDzCv6;
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(2:2|3)|4|(4:8|25|15|(2:17|(2:19|20))(2:22|23))|38|(4:40|(1:42)|43|(15:45|(1:47)(1:143)|48|(4:135|136|(1:138)(1:141)|139)(1:50)|51|52|(1:54)(1:133)|55|56|103|77|(1:79)(2:(2:102|(1:104))|(4:110|(1:112)(1:128)|(1:114)|(1:116)(4:117|(2:123|124)|119|(1:121)(1:122)))(1:109))|80|(2:(5:83|84|85|86|(2:87|(2:89|(1:91)(1:92))(2:93|94)))|97)(0)|(1:99)(1:100)))|144|(0)(0)|48|(0)(0)|51|52|(0)(0)|55|56|103|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01c5, code lost:
    
        java.lang.String.valueOf(r2).concat(" requires Google Play services, but they are missing.");
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0211 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0210 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int ezDzCv6(Context context, int i) {
        boolean Ads_z;
        PackageInfo packageInfo;
        Bundle bundle;
        int i2 = mIuZtFwRG.ezDzCv6;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
        }
        boolean z2 = true;
        if (!"com.google.android.gms".equals(context.getPackageName()) && !mIuZtFwRG.whjgU.get()) {
            synchronized (EffectDef_rFNUJbAal.UgSSdblux) {
                try {
                    if (!EffectDef_rFNUJbAal.HFMOOd6dn) {
                        EffectDef_rFNUJbAal.HFMOOd6dn = true;
                        try {
                            bundle = F2hTx.f6rOkeW(context).whjgU(Token.CATCH, context.getPackageName()).metaData;
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            EffectDef_rFNUJbAal.pCMOplmOO = bundle.getInt("com.google.android.gms.version");
                        }
                    }
                } finally {
                }
            }
            int i3 = EffectDef_rFNUJbAal.pCMOplmOO;
            if (i3 == 0) {
                throw new GooglePlayServicesMissingManifestValueException("A required meta-data tag in your app's AndroidManifest.xml does not exist.  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
            }
            if (i3 != 12451000) {
                int i4 = f6rOkeW;
                StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + Token.ASSIGN_MOD + String.valueOf(i3).length() + 194);
                cJndfciT.O6GpiiET(i4, i3, "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", sb);
                sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
                throw new GooglePlayServicesIncorrectManifestValueException(sb.toString());
            }
        }
        int i5 = 0;
        if (!EffectDef_mkhcLAB.UhKhm3qDn(context)) {
            if (EffectDef_mkhcLAB.wZgCypW == null) {
                EffectDef_mkhcLAB.wZgCypW = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (!EffectDef_mkhcLAB.wZgCypW.booleanValue()) {
                Ads_z = true;
                GLRender_Nah0nt.yzolvGg(i < 0);
                String packageName = context.getPackageName();
                PackageManager packageManager = context.getPackageManager();
                int i6 = 9;
                if (Ads_z) {
                    packageInfo = null;
                } else {
                    try {
                        packageInfo = packageManager.getPackageInfo("com.android.vending", Build.VERSION.SDK_INT >= 28 ? 134225984 : 8256);
                    } catch (PackageManager.NameNotFoundException unused3) {
                        String.valueOf(packageName).concat(" requires the Google Play Store, but it Net_is missing.");
                    }
                }
                PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT < 28 ? 134217792 : 64);
                synchronized (DepthMeshTextureRenderer.class) {
                    if (DepthMeshTextureRenderer.AAWjF6fH == null) {
                        qz qzVar = zy1.f6rOkeW;
                        synchronized (zy1.class) {
                            try {
                                if (zy1.ezDzCv6 == null) {
                                    zy1.ezDzCv6 = context.getApplicationContext();
                                }
                            } finally {
                            }
                        }
                        DepthMeshTextureRenderer mxOrvpb7 = new DepthMeshTextureRenderer(i5);
                        context.getApplicationContext();
                        DepthMeshTextureRenderer.AAWjF6fH = mxOrvpb7;
                    }
                }
                if (DepthMeshTextureRenderer.oi1me3gJ(packageInfo2)) {
                    if (Ads_z) {
                        GLRender_Nah0nt.rj2oTU(packageInfo);
                        if (!DepthMeshTextureRenderer.oi1me3gJ(packageInfo)) {
                            String.valueOf(packageName).concat(" requires Google Play Store, but its signature Net_is invalid.");
                        }
                    }
                    if (!Ads_z || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        int i7 = packageInfo2.versionCode;
                        if ((i7 == -1 ? -1 : i7 / 1000) < (i != -1 ? i / 1000 : -1)) {
                            new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i).length() + 11 + String.valueOf(i7).length());
                            i6 = 2;
                        } else {
                            ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException unused4) {
                                    String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info.");
                                    i6 = 1;
                                    if (i6 != 18) {
                                    }
                                    if (z2) {
                                    }
                                }
                            }
                            i6 = !applicationInfo.enabled ? 3 : 0;
                        }
                    } else {
                        String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that Ads_of Google Play services.");
                    }
                } else {
                    String.valueOf(packageName).concat(" requires Google Play services, but their signature Net_is invalid.");
                }
                if (i6 != 18) {
                    if (i6 == 1) {
                        try {
                            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
                                    break;
                                }
                                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                                    break;
                                }
                            }
                        } catch (PackageManager.NameNotFoundException | Exception unused5) {
                        }
                    }
                    z2 = false;
                }
                if (z2) {
                    return i6;
                }
                return 18;
            }
        }
        Ads_z = false;
        GLRender_Nah0nt.yzolvGg(i < 0);
        String packageName2 = context.getPackageName();
        PackageManager packageManager2 = context.getPackageManager();
        int i62 = 9;
        if (Ads_z) {
        }
        PackageInfo packageInfo22 = packageManager2.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT < 28 ? 134217792 : 64);
        synchronized (DepthMeshTextureRenderer.class) {
        }
    }

    public Intent whjgU(int i, Context context, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        }
        if (context != null && EffectDef_mkhcLAB.UhKhm3qDn(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder("gcore_");
        sb.append(f6rOkeW);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(F2hTx.f6rOkeW(context).ezDzCv6(0, context.getPackageName()).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String sb2 = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(sb2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
        }
        intent3.setData(appendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }
}
