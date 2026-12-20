package com.alluka.keyflawx.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import defpackage.MPkTA3x;
import defpackage.SpeIa36AK;
import defpackage.YEM40JkT;
import defpackage.bqjV57Y;
import defpackage.f3UpLYpsfx;
import defpackage.varqfz4;
import defpackage.zoc2E;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class PanelLayoutPersistence {
    public static volatile float CGCJaHsiIM = -1.0f;
    public static volatile boolean GNJJJSAf = false;
    public static volatile float UHRdfFZU = -1.0f;
    public static volatile float gF9zmS4 = -1.0f;
    public static final PanelLayoutPersistence VjuiSz15 = new PanelLayoutPersistence();
    public static final Map GKq38MfC = Collections.synchronizedMap(new WeakHashMap());

    public static boolean CGCJaHsiIM() {
        Resources resources;
        Configuration configuration;
        try {
            return varqfz4.f6rOkeW();
        } catch (Throwable unused) {
            try {
                Context UHRdfFZU2 = UHRdfFZU();
                if (UHRdfFZU2 == null || (resources = UHRdfFZU2.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
                    return false;
                }
                return configuration.orientation == 2;
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static Context UHRdfFZU() {
        try {
            Activity GKq38MfC2 = f3UpLYpsfx.GKq38MfC();
            if (GKq38MfC2 != null) {
                return GKq38MfC2;
            }
        } catch (Throwable unused) {
        }
        try {
            Object invoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            if (invoke instanceof Context) {
                return (Context) invoke;
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static float VjuiSz15() {
        Resources resources;
        DisplayMetrics displayMetrics;
        try {
            Context UHRdfFZU2 = UHRdfFZU();
            if (UHRdfFZU2 == null || (resources = UHRdfFZU2.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                return 2.75f;
            }
            float f = displayMetrics.density;
            Float valueOf = Float.valueOf(f);
            if (f <= 0.1f) {
                valueOf = null;
            }
            if (valueOf != null) {
                return valueOf.floatValue();
            }
            return 2.75f;
        } catch (Throwable unused) {
            return 2.75f;
        }
    }

    public static final void clearCurrentPreviewHeight() {
        VjuiSz15.GNJJJSAf();
        if (CGCJaHsiIM()) {
            UHRdfFZU = -1.0f;
            gF9zmS4("keyflaw_panel_land_preview_h_dp", -1.0f);
        } else {
            gF9zmS4 = -1.0f;
            gF9zmS4("keyflaw_panel_portrait_preview_h_dp", -1.0f);
        }
    }

    public static final void clearLandscapeRightWidthDp() {
        CGCJaHsiIM = -1.0f;
        GNJJJSAf = true;
        gF9zmS4("keyflaw_panel_land_right_width_dp", -1.0f);
    }

    public static void gF9zmS4(String str, float f) {
        Context UHRdfFZU2;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        try {
            Context UHRdfFZU3 = UHRdfFZU();
            if (UHRdfFZU3 == null || (UHRdfFZU2 = UHRdfFZU3.getApplicationContext()) == null) {
                UHRdfFZU2 = UHRdfFZU();
            }
            if (UHRdfFZU2 != null && (sharedPreferences = UHRdfFZU2.getSharedPreferences("keyflow_settings", 0)) != null && (edit = sharedPreferences.edit()) != null) {
                if (f <= MPkTA3x.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
                    edit.remove(str);
                } else {
                    edit.putFloat(str, f);
                }
                edit.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static final zoc2E loadLandscapeRightWidthDp() {
        VjuiSz15.GNJJJSAf();
        float f = CGCJaHsiIM;
        if (f <= MPkTA3x.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
            return null;
        }
        return new zoc2E(YEM40JkT.gF9zmS4(f, 250.0f, 640.0f));
    }

    public static final void saveLandscapeRightWidthDp(float f) {
        if (Math.abs(f) > Float.MAX_VALUE || f <= MPkTA3x.ezDzCv6) {
            return;
        }
        float gF9zmS42 = YEM40JkT.gF9zmS4(f, 250.0f, 640.0f);
        CGCJaHsiIM = gF9zmS42;
        GNJJJSAf = true;
        gF9zmS4("keyflaw_panel_land_right_width_dp", gF9zmS42);
    }

    public static final void savePreviewHeightPx(int i) {
        if (i <= 0) {
            return;
        }
        VjuiSz15.GNJJJSAf();
        boolean CGCJaHsiIM2 = CGCJaHsiIM();
        float VjuiSz152 = i / VjuiSz15();
        if (Math.abs(VjuiSz152) > Float.MAX_VALUE || VjuiSz152 <= MPkTA3x.ezDzCv6) {
            return;
        }
        if (CGCJaHsiIM2) {
            UHRdfFZU = VjuiSz152;
            gF9zmS4("keyflaw_panel_land_preview_h_dp", VjuiSz152);
        } else {
            gF9zmS4 = VjuiSz152;
            gF9zmS4("keyflaw_panel_portrait_preview_h_dp", VjuiSz152);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
    
        if (r0 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0095, code lost:
    
        r4 = 400.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0097, code lost:
    
        if (r0 != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void syncPreviewHeight(bqjV57Y bqjv57y) {
        int i;
        int i2;
        int i3;
        if (bqjv57y == null) {
            return;
        }
        VjuiSz15.GNJJJSAf();
        boolean CGCJaHsiIM2 = CGCJaHsiIM();
        Map map = GKq38MfC;
        Boolean bool = (Boolean) map.get(bqjv57y);
        if (bool == null || !bool.equals(Boolean.valueOf(CGCJaHsiIM2))) {
            map.put(bqjv57y, Boolean.valueOf(CGCJaHsiIM2));
            bqjv57y.whjgU = 0;
            float f = CGCJaHsiIM2 ? UHRdfFZU : gF9zmS4;
            if (f <= MPkTA3x.ezDzCv6 || Math.abs(f) > Float.MAX_VALUE) {
                bqjv57y.f6rOkeW.setValue(null);
                return;
            }
            float VjuiSz152 = VjuiSz15();
            float f2 = 820.0f;
            try {
                Context UHRdfFZU2 = UHRdfFZU();
                Resources resources = UHRdfFZU2 != null ? UHRdfFZU2.getResources() : null;
                Configuration configuration = resources != null ? resources.getConfiguration() : null;
                DisplayMetrics displayMetrics = resources != null ? resources.getDisplayMetrics() : null;
                if (displayMetrics != null && displayMetrics.density > 0.1f && (i2 = displayMetrics.heightPixels) > 0 && (i3 = displayMetrics.widthPixels) > 0) {
                    f2 = (CGCJaHsiIM2 ? Math.min(i3, i2) : Math.max(i3, i2)) / displayMetrics.density;
                } else if (configuration != null && (i = configuration.screenHeightDp) > 0) {
                    f2 = i;
                }
            } catch (Throwable unused) {
            }
            float f3 = 0.2f * f2;
            if (f3 < 110.0f) {
                f3 = 110.0f;
            }
            float f4 = f2 * 0.72f;
            float f5 = 20.0f + f3;
            if (f4 < f5) {
                f4 = f5;
            }
            int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(YEM40JkT.gF9zmS4(f, f3, f4) * VjuiSz152);
            if (DPcYq08IPM < 1) {
                DPcYq08IPM = 1;
            }
            bqjv57y.ul9uLJUM = DPcYq08IPM;
            bqjv57y.ezDzCv6 = DPcYq08IPM;
            bqjv57y.f6rOkeW.setValue(Integer.valueOf(DPcYq08IPM));
        }
    }

    public final void GNJJJSAf() {
        Context UHRdfFZU2;
        if (GNJJJSAf) {
            return;
        }
        synchronized (this) {
            if (GNJJJSAf) {
                return;
            }
            try {
                Context UHRdfFZU3 = UHRdfFZU();
                if (UHRdfFZU3 == null || (UHRdfFZU2 = UHRdfFZU3.getApplicationContext()) == null) {
                    UHRdfFZU2 = UHRdfFZU();
                }
                SharedPreferences sharedPreferences = UHRdfFZU2 != null ? UHRdfFZU2.getSharedPreferences("keyflow_settings", 0) : null;
                if (sharedPreferences != null) {
                    CGCJaHsiIM = sharedPreferences.getFloat("keyflaw_panel_land_right_width_dp", -1.0f);
                    gF9zmS4 = sharedPreferences.getFloat("keyflaw_panel_portrait_preview_h_dp", -1.0f);
                    UHRdfFZU = sharedPreferences.getFloat("keyflaw_panel_land_preview_h_dp", -1.0f);
                }
            } catch (Throwable unused) {
            }
            GNJJJSAf = true;
        }
    }
}
