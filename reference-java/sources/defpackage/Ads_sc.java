package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.StrictMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_sc implements SharedPreferences.OnSharedPreferenceChangeListener {
    public Context HFMOOd6dn;
    public final Object f6rOkeW = new Object();
    public final ConditionVariable whjgU = new ConditionVariable();
    public volatile boolean ezDzCv6 = false;
    public volatile boolean ul9uLJUM = false;
    public SharedPreferences l844Z = null;
    public Bundle UgSSdblux = new Bundle();
    public JSONObject pCMOplmOO = new JSONObject();
    public boolean ADIKda = false;
    public boolean AAWjF6fH = false;

    public final Object f6rOkeW(qc qcVar) {
        if (!this.whjgU.block(5000L)) {
            synchronized (this.f6rOkeW) {
                try {
                    if (!this.ul9uLJUM) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } finally {
                }
            }
        }
        if (!this.ezDzCv6 || this.l844Z == null || this.AAWjF6fH) {
            synchronized (this.f6rOkeW) {
                if (this.ezDzCv6 && this.l844Z != null && !this.AAWjF6fH) {
                }
                return qcVar.ezDzCv6();
            }
        }
        int i = qcVar.f6rOkeW;
        if (i != 2) {
            if (i == 1 && this.pCMOplmOO.has(qcVar.whjgU)) {
                return qcVar.f6rOkeW(this.pCMOplmOO);
            }
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return qcVar.whjgU(this.l844Z);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }
        Bundle bundle = this.UgSSdblux;
        if (bundle == null) {
            return qcVar.ezDzCv6();
        }
        switch (qcVar.l844Z) {
            case 0:
                String str = qcVar.whjgU;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str)) ? Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(str))) : (Boolean) qcVar.ezDzCv6();
            case 1:
                String str2 = qcVar.whjgU;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str2)) ? Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(str2))) : (Integer) qcVar.ezDzCv6();
            case 2:
                String str3 = qcVar.whjgU;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str3)) ? Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(str3))) : (Long) qcVar.ezDzCv6();
            case 3:
                String str4 = qcVar.whjgU;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str4)) ? Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(str4))) : (Float) qcVar.ezDzCv6();
            default:
                String str5 = qcVar.whjgU;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str5)) ? bundle.getString("com.google.android.gms.ads.flag.".concat(str5)) : (String) qcVar.ezDzCv6();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (!"flag_configuration".equals(str) || sharedPreferences == null) {
            return;
        }
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                String string = sharedPreferences.getString("flag_configuration", "{}");
                StrictMode.setThreadPolicy(threadPolicy);
                this.pCMOplmOO = new JSONObject(string);
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicy);
                throw th;
            }
        } catch (JSONException unused) {
        }
    }

    public final Object whjgU(qc qcVar) {
        return (this.ezDzCv6 || this.ul9uLJUM) ? f6rOkeW(qcVar) : qcVar.ezDzCv6();
    }
}
