package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class Analytics_VTCCSLK {
    public static final Pattern HFMOOd6dn = Pattern.compile("[^\\p{Alnum}]");
    public static final String pCMOplmOO = Pattern.quote("/");
    public Analytics_tpxJK UgSSdblux;
    public final String ezDzCv6;
    public final g91 f6rOkeW;
    public final Graphics_VfGLH9F l844Z;
    public final oPISZ ul9uLJUM;
    public final Context whjgU;

    public Analytics_VTCCSLK(Context context, String str, oPISZ opisz, Graphics_VfGLH9F vfGLH9F) {
        if (context == null) {
            Analytics_hLre3N.wZgCypW("appContext must not be null");
            throw null;
        }
        if (str == null) {
            Analytics_hLre3N.wZgCypW("appIdentifier must not be null");
            throw null;
        }
        this.whjgU = context;
        this.ezDzCv6 = str;
        this.ul9uLJUM = opisz;
        this.l844Z = vfGLH9F;
        this.f6rOkeW = new g91();
    }

    public final synchronized Analytics_tpxJK ezDzCv6() {
        String str;
        Analytics_tpxJK tpxjk = this.UgSSdblux;
        if (tpxjk != null && (tpxjk.whjgU != null || !this.l844Z.LyrUgTu())) {
            return this.UgSSdblux;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        SharedPreferences sharedPreferences = this.whjgU.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.l844Z.LyrUgTu()) {
            YKbtek whjgU = whjgU(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (whjgU.f6rOkeW == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                whjgU = new YKbtek(str, null);
            }
            if (Objects.equals(whjgU.f6rOkeW, string)) {
                this.UgSSdblux = new Analytics_tpxJK(sharedPreferences.getString("crashlytics.installation.id", null), whjgU.f6rOkeW, whjgU.whjgU);
            } else {
                this.UgSSdblux = new Analytics_tpxJK(f6rOkeW(sharedPreferences, whjgU.f6rOkeW), whjgU.f6rOkeW, whjgU.whjgU);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.UgSSdblux = new Analytics_tpxJK(f6rOkeW(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.UgSSdblux = new Analytics_tpxJK(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        Objects.toString(this.UgSSdblux);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.UgSSdblux;
    }

    public final synchronized String f6rOkeW(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = HFMOOd6dn.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final String ul9uLJUM() {
        String str;
        g91 g91Var = this.f6rOkeW;
        Context context = this.whjgU;
        synchronized (g91Var) {
            try {
                if (g91Var.whjgU == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    g91Var.whjgU = installerPackageName;
                }
                str = "".equals(g91Var.whjgU) ? null : g91Var.whjgU;
            } finally {
            }
        }
        return str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(1:3)|4|(7:15|16|7|8|9|10|11)|6|7|8|9|10|11) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final YKbtek whjgU(boolean Ads_z) {
        String str;
        if (Looper.getMainLooper().isCurrentThread()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
        oPISZ opisz = this.ul9uLJUM;
        String str2 = null;
        if (Ads_z) {
            try {
                str = ((UHTL4) PoseTrack_RG1xsfDXV.ADIKda(((Net_H9416mMY) opisz).ul9uLJUM())).f6rOkeW;
            } catch (Exception unused) {
            }
            str2 = (String) PoseTrack_RG1xsfDXV.ADIKda(((Net_H9416mMY) opisz).ezDzCv6());
            return new YKbtek(str2, str);
        }
        str = null;
        str2 = (String) PoseTrack_RG1xsfDXV.ADIKda(((Net_H9416mMY) opisz).ezDzCv6());
        return new YKbtek(str2, str);
    }
}
