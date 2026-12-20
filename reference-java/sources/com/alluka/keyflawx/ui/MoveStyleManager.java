package com.alluka.keyflawx.ui;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.SpeIa36AK;
import defpackage.V5wTnZ;
import defpackage.lpDEzQ097;

/* loaded from: classes3.dex */
public final class MoveStyleManager {
    public static volatile String CGCJaHsiIM = "keyflawx";
    public static volatile boolean GNJJJSAf;
    public static final MoveStyleManager VjuiSz15 = new MoveStyleManager();
    public static volatile V5wTnZ gF9zmS4;

    public static final String CGCJaHsiIM(Context context) {
        MoveStyleManager moveStyleManager = VjuiSz15;
        moveStyleManager.VjuiSz15(context);
        try {
            Object value = moveStyleManager.GNJJJSAf().getValue();
            String str = value instanceof String ? (String) value : null;
            return str == null ? CGCJaHsiIM : str;
        } catch (Throwable unused) {
            return CGCJaHsiIM;
        }
    }

    public static final void UHRdfFZU(Context context, String str) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        String str2 = str.equals("transform") ? "transform" : "keyflawx";
        synchronized (VjuiSz15) {
            CGCJaHsiIM = str2;
            GNJJJSAf = true;
            try {
                Context gF9zmS42 = gF9zmS4(context);
                if (gF9zmS42 != null && (sharedPreferences = gF9zmS42.getSharedPreferences("keyflow_settings", 0)) != null && (edit = sharedPreferences.edit()) != null && (putString = edit.putString("keyflaw_move_style", str2)) != null) {
                    putString.apply();
                }
            } catch (Throwable unused) {
            }
            try {
                VjuiSz15.GNJJJSAf().setValue(str2);
            } catch (Throwable unused2) {
            }
        }
    }

    public static Context gF9zmS4(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            return applicationContext == null ? context : applicationContext;
        }
        try {
            Object invoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            if (invoke instanceof Context) {
                return (Context) invoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final boolean observeIsTransformStyle() {
        return SpeIa36AK.GNJJJSAf(CGCJaHsiIM(null), "transform");
    }

    public final V5wTnZ GNJJJSAf() {
        V5wTnZ v5wTnZ = gF9zmS4;
        if (v5wTnZ == null) {
            synchronized (this) {
                v5wTnZ = gF9zmS4;
                if (v5wTnZ == null) {
                    v5wTnZ = lpDEzQ097.Nz1TwXGk(CGCJaHsiIM);
                    gF9zmS4 = v5wTnZ;
                }
            }
        }
        SpeIa36AK.CGCJaHsiIM(v5wTnZ);
        return v5wTnZ;
    }

    public final void VjuiSz15(Context context) {
        if (GNJJJSAf) {
            return;
        }
        synchronized (this) {
            if (GNJJJSAf) {
                return;
            }
            Context gF9zmS42 = gF9zmS4(context);
            String str = "keyflawx";
            if (gF9zmS42 != null) {
                try {
                    SharedPreferences sharedPreferences = gF9zmS42.getSharedPreferences("keyflow_settings", 0);
                    if (SpeIa36AK.GNJJJSAf(sharedPreferences != null ? sharedPreferences.getString("keyflaw_move_style", "keyflawx") : null, "transform")) {
                        str = "transform";
                    }
                } catch (Throwable unused) {
                }
            }
            CGCJaHsiIM = str;
            GNJJJSAf = true;
        }
    }
}
