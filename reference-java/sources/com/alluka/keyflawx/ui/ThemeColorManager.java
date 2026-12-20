package com.alluka.keyflawx.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.X5PRUel;
import defpackage.AE05qdu;
import defpackage.Ag92vGOx1;
import defpackage.FLGa5;
import defpackage.GH189hEdB;
import defpackage.MPkTA3x;
import defpackage.OEaAD;
import defpackage.QSmcwHoKz;
import defpackage.R9hGpsRM;
import defpackage.SpeIa36AK;
import defpackage.T6lqm57d;
import defpackage.XcKdE5p6S;
import defpackage.YEM40JkT;
import defpackage.an1;
import defpackage.bapWYK;
import defpackage.dw;
import defpackage.f3UpLYpsfx;
import defpackage.kw71SC;
import defpackage.mwICN;
import defpackage.n0s969e;
import defpackage.pThg53;
import defpackage.rfDOEE8y6;
import defpackage.rt0wCs;
import defpackage.tIm1TTabZ;
import defpackage.tjvwl;
import defpackage.tkGRjv;
import defpackage.xxxBs8;
import defpackage.y62iNt;
import defpackage.ytMFren3v;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class ThemeColorManager {
    public static volatile boolean CGCJaHsiIM = false;
    public static volatile int DPcYq08IPM = -2500135;
    public static volatile boolean G6qHT2S = false;
    public static volatile rt0wCs GEi5BTC = null;
    public static volatile boolean GKq38MfC = false;
    public static volatile boolean GNJJJSAf = false;
    public static volatile int IIZXRTC = -1;
    public static volatile int KFWzVXZUa = -4671304;
    public static volatile int OoSFfuaRsz = -1;
    public static volatile int PQeTSVc = -14540254;
    public static Field Pklcmu2 = null;
    public static volatile float RgszFzzQd = -1.0f;
    public static volatile int TmbWSdE = -3355444;
    public static volatile int UHRdfFZU = -1;
    public static volatile T6lqm57d UycxZ1sk = null;
    public static Class b41aE3Xw6x = null;
    public static volatile int be1UVu8 = -12763843;
    public static volatile int c3kDDFvK3 = -1;
    public static volatile boolean gF9zmS4 = false;
    public static volatile int hwGIq43 = -15724526;
    public static volatile int iAaOLnv = -1;
    public static volatile int oS1pctgTVU = -1644826;
    public static Field rGbTXx59A = null;
    public static volatile int rebHBOT7M = -657931;
    public static volatile int sJLpDVHI = -2697514;
    public static volatile int w0KhwPmH4 = -1644826;
    public static volatile int wMfnL4Ss = -2697514;
    public static final ThemeColorManager VjuiSz15 = new ThemeColorManager();
    public static final ConcurrentHashMap f7PKgqLlb0 = new ConcurrentHashMap();
    public static final Map oNyrbkj3mb = Collections.synchronizedMap(new WeakHashMap());
    public static final ThreadLocal Zzys6L4 = new ThreadLocal();

    public static void CGCJaHsiIM() {
        try {
            long Pklcmu22 = Pklcmu2(GKq38MfC ? -1 : c3kDDFvK3);
            pThg53.whjgU = new R9hGpsRM(Pklcmu22, FLGa5.ezDzCv6(Pklcmu22, 0.4f));
        } catch (Throwable unused) {
        }
    }

    public static final boolean DPcYq08IPM(int i) {
        return Math.max(Color.red(i), Math.max(Color.green(i), Color.blue(i))) <= 48;
    }

    public static Activity G6qHT2S(Context context) {
        try {
            Activity pCMOplmOO = bapWYK.pCMOplmOO(context);
            if (pCMOplmOO != null) {
                return pCMOplmOO;
            }
        } catch (Throwable unused) {
        }
        return context instanceof Activity ? (Activity) context : f3UpLYpsfx.GKq38MfC();
    }

    public static double GEi5BTC(int i) {
        return (oS1pctgTVU(Color.blue(i) / 255.0d) * 0.0722d) + (oS1pctgTVU(Color.green(i) / 255.0d) * 0.7152d) + (oS1pctgTVU(Color.red(i) / 255.0d) * 0.2126d);
    }

    public static final int GKq38MfC(int i, int i2, float f) {
        float gF9zmS42 = YEM40JkT.gF9zmS4(f, MPkTA3x.ezDzCv6, 1.0f);
        float f2 = 1.0f - gF9zmS42;
        return Color.argb(255, c3kDDFvK3(SpeIa36AK.DPcYq08IPM((Color.red(i2) * gF9zmS42) + (Color.red(i) * f2))), c3kDDFvK3(SpeIa36AK.DPcYq08IPM((Color.green(i2) * gF9zmS42) + (Color.green(i) * f2))), c3kDDFvK3(SpeIa36AK.DPcYq08IPM((Color.blue(i2) * gF9zmS42) + (Color.blue(i) * f2))));
    }

    public static void GNJJJSAf() {
        long Pklcmu22 = Pklcmu2(OoSFfuaRsz);
        long Pklcmu23 = Pklcmu2(oS1pctgTVU);
        long Pklcmu24 = Pklcmu2(GKq38MfC(IIZXRTC, -1513240, 0.3f));
        rGbTXx59A("uQ1bq0", "f6rOkeW", Pklcmu22);
        rGbTXx59A("NsY7FF5b", "ezDzCv6", Pklcmu23);
        rGbTXx59A("D6AMB", "HFMOOd6dn", Pklcmu22);
        rGbTXx59A("dU0AlgD", "f6rOkeW", Pklcmu22);
        rGbTXx59A("dU0AlgD", "ezDzCv6", Pklcmu24);
        rGbTXx59A("zo2DwT", "f6rOkeW", Pklcmu22);
        rGbTXx59A("EyfMofd", "fzZ6OQ2f", Pklcmu22);
        rGbTXx59A("cg1V1", "cXGPd", Pklcmu23);
        rGbTXx59A("OeGQObE9", "URJ8dKDdJ", Pklcmu22);
        rGbTXx59A("gPvzX6gmo", "fzZ6OQ2f", Pklcmu22);
        rGbTXx59A("gPvzX6gmo", "cXGPd", Pklcmu24);
        rGbTXx59A("yT2v9N", "fzZ6OQ2f", Pklcmu22);
    }

    public static final xxxBs8 IIZXRTC(xxxBs8 xxxbs8, boolean z, float f, float f2) {
        if (xxxbs8 == null) {
            xxxbs8 = Ag92vGOx1.f6rOkeW;
        }
        try {
            xxxbs8 = X5PRUel.LyrUgTu(K1RHrz.wZgCypW(xxxbs8, f), f2);
        } catch (Throwable unused) {
        }
        if (!z) {
            return xxxbs8;
        }
        VjuiSz15.hwGIq43();
        gF9zmS4 = true;
        try {
            tjvwl whjgU = kw71SC.whjgU(f < 40.0f ? 7.0f : 8.0f);
            xxxBs8 kYyJL6z = dw.kYyJL6z(xxxbs8, whjgU);
            xxxbs8 = GKq38MfC ? androidx.compose.foundation.X5PRUel.whjgU(kYyJL6z, Pklcmu2(-14671836), whjgU).l844Z(new BorderModifierNodeElement(1.5f, new T6lqm57d(Pklcmu2(-1)), whjgU)) : KFWzVXZUa(c3kDDFvK3) ? kYyJL6z.l844Z(new BorderModifierNodeElement(1.5f, new T6lqm57d(Pklcmu2(-1)), whjgU)) : androidx.compose.foundation.X5PRUel.whjgU(kYyJL6z, Pklcmu2(GKq38MfC(-15461354, c3kDDFvK3, 0.22f)), whjgU).l844Z(new BorderModifierNodeElement(1.5f, new T6lqm57d(Pklcmu2(c3kDDFvK3)), whjgU));
        } catch (Throwable unused2) {
        }
        gF9zmS4 = false;
        return xxxbs8;
    }

    public static final boolean KFWzVXZUa(int i) {
        return Math.min(Color.red(i), Math.min(Color.green(i), Color.blue(i))) >= 220;
    }

    public static boolean OoSFfuaRsz(int i) {
        return i == (OoSFfuaRsz & 16777215) || i == (oS1pctgTVU & 16777215) || i == (wMfnL4Ss & 16777215);
    }

    public static final long Pklcmu2(int i) {
        return an1.ezDzCv6(i & 4294967295L);
    }

    public static void RgszFzzQd(int i) {
        int i2 = i | (-16777216);
        boolean DPcYq08IPM2 = DPcYq08IPM(i2);
        GKq38MfC = DPcYq08IPM2;
        c3kDDFvK3 = i2;
        hwGIq43 = sJLpDVHI(i2);
        if (DPcYq08IPM2) {
            sJLpDVHI = GKq38MfC(i2, -1, 0.12f);
            IIZXRTC = GKq38MfC(i2, -1, 0.85f);
            be1UVu8 = GKq38MfC(-15592942, i2, 0.28f);
            PQeTSVc = GKq38MfC(-15987700, -1, 0.08f);
            w0KhwPmH4 = i2;
            TmbWSdE = GKq38MfC(i2, -1, 0.08f);
            rebHBOT7M = -2500135;
            iAaOLnv = -1;
            DPcYq08IPM = -3881788;
            KFWzVXZUa = -6645094;
            OoSFfuaRsz = be1UVu8(i2, 0);
            oS1pctgTVU = be1UVu8(w0KhwPmH4, 1);
            wMfnL4Ss = be1UVu8(sJLpDVHI, 2);
        } else {
            sJLpDVHI = GKq38MfC(i2, -16777216, 0.16f);
            IIZXRTC = GKq38MfC(i2, -1, 0.24f);
            be1UVu8 = GKq38MfC(-15592942, i2, 0.28f);
            PQeTSVc = GKq38MfC(-15987700, i2, 0.16f);
            GKq38MfC(i2, -1, 0.14f);
            w0KhwPmH4 = GKq38MfC(i2, -16777216, 0.1f);
            TmbWSdE = GKq38MfC(i2, -16777216, 0.2f);
            rebHBOT7M = GKq38MfC(i2, -1, 0.3f);
            iAaOLnv = GKq38MfC(i2, -1, 0.42f);
            DPcYq08IPM = GKq38MfC(i2, -15198184, 0.16f);
            KFWzVXZUa = GKq38MfC(i2, -15461356, 0.3f);
            OoSFfuaRsz = c3kDDFvK3;
            oS1pctgTVU = w0KhwPmH4;
            wMfnL4Ss = sJLpDVHI;
        }
        KeyflawUiKit.VjuiSz15 = c3kDDFvK3;
        KeyflawUiKit.GNJJJSAf = sJLpDVHI;
        KeyflawUiKit.CGCJaHsiIM = IIZXRTC;
        KeyflawUiKit.gF9zmS4 = PQeTSVc;
        KeyflawUiKit.UHRdfFZU = hwGIq43;
    }

    public static final String TmbWSdE(int i) {
        return String.format(Locale.US, "#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i & 16777215)}, 1));
    }

    public static void UHRdfFZU() {
        try {
            tIm1TTabZ.LjzdkTaiR = Pklcmu2(OoSFfuaRsz);
            tIm1TTabZ.kYyJL6z = Pklcmu2(wMfnL4Ss);
            tIm1TTabZ.u7AVZt5 = Pklcmu2(IIZXRTC);
            tIm1TTabZ.nccOKIk2y = Pklcmu2(OoSFfuaRsz);
            tIm1TTabZ.efpUr = Pklcmu2(be1UVu8);
            tIm1TTabZ.j8bBm6Bc = Pklcmu2(oS1pctgTVU);
            tIm1TTabZ.Nz1TwXGk = Pklcmu2(TmbWSdE);
            tIm1TTabZ.IexGxNR = Pklcmu2(rebHBOT7M);
            tIm1TTabZ.BeCsUfuE = Pklcmu2(iAaOLnv);
            tIm1TTabZ.jFnKp = Pklcmu2(DPcYq08IPM);
            tIm1TTabZ.HyZdy = Pklcmu2(KFWzVXZUa);
        } catch (Throwable unused) {
        }
    }

    public static int UycxZ1sk(Context context) {
        SharedPreferences sharedPreferences;
        try {
            Context b41aE3Xw6x2 = b41aE3Xw6x(context);
            if (b41aE3Xw6x2 != null && (sharedPreferences = b41aE3Xw6x2.getSharedPreferences("keyflow_settings", 0)) != null && sharedPreferences.contains("keyflaw_primary_color_rgb")) {
                return sharedPreferences.getInt("keyflaw_primary_color_rgb", -1) | (-16777216);
            }
        } catch (Throwable unused) {
        }
        return -1;
    }

    public static final void VjuiSz15() {
        if (CGCJaHsiIM) {
            return;
        }
        CGCJaHsiIM = true;
        try {
            UHRdfFZU();
            gF9zmS4();
            CGCJaHsiIM();
            GNJJJSAf();
            try {
                f3UpLYpsfx.sJLpDVHI.post(new rfDOEE8y6(10));
            } catch (Throwable unused) {
            }
        } finally {
            CGCJaHsiIM = false;
        }
    }

    public static final xxxBs8 applyActiveCardOutline(xxxBs8 xxxbs8, boolean z) {
        if (!z || xxxbs8 == null) {
            return xxxbs8;
        }
        try {
            VjuiSz15.PQeTSVc();
            QSmcwHoKz w0KhwPmH42 = w0KhwPmH4(xxxbs8, 0);
            if (w0KhwPmH42 == null) {
                w0KhwPmH42 = kw71SC.whjgU(MPkTA3x.ezDzCv6);
            }
            return xxxbs8.l844Z(new BorderModifierNodeElement(1.25f, new T6lqm57d(Pklcmu2(iAaOLnv())), w0KhwPmH42));
        } catch (Throwable unused) {
            return xxxbs8;
        }
    }

    public static final xxxBs8 applyActivePropertyOutline(xxxBs8 xxxbs8, boolean z, QSmcwHoKz qSmcwHoKz) {
        if (!z || xxxbs8 == null) {
            return xxxbs8;
        }
        if (qSmcwHoKz == null) {
            try {
                qSmcwHoKz = kw71SC.whjgU(MPkTA3x.ezDzCv6);
            } catch (Throwable unused) {
                return xxxbs8;
            }
        }
        return xxxbs8.l844Z(new BorderModifierNodeElement(1.5f, new T6lqm57d(Pklcmu2(iAaOLnv())), qSmcwHoKz));
    }

    public static final xxxBs8 applyActiveSubChipOutline(xxxBs8 xxxbs8, boolean z, QSmcwHoKz qSmcwHoKz) {
        if (!z || xxxbs8 == null) {
            return xxxbs8;
        }
        if (qSmcwHoKz == null) {
            try {
                qSmcwHoKz = kw71SC.whjgU(MPkTA3x.ezDzCv6);
            } catch (Throwable unused) {
                return xxxbs8;
            }
        }
        return xxxbs8.l844Z(new BorderModifierNodeElement(1.0f, new T6lqm57d(Pklcmu2(f7PKgqLlb0(iAaOLnv(), 216))), qSmcwHoKz));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x002e, code lost:
    
        if (r5 == defpackage.vg0.l844Z) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:30:0x002c, B:18:0x0045, B:20:0x004b, B:21:0x0057, B:13:0x0030, B:15:0x003a, B:27:0x003f), top: B:29:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final xxxBs8 applyDarkAccentOutline(xxxBs8 xxxbs8, long j, QSmcwHoKz qSmcwHoKz) {
        T6lqm57d t6lqm57d;
        if (gF9zmS4 || !GKq38MfC || xxxbs8 == null || j == 16) {
            return xxxbs8;
        }
        int i = (int) (j >>> 32);
        if (Color.alpha(i) < 180) {
            return xxxbs8;
        }
        ThemeColorManager themeColorManager = VjuiSz15;
        if (!OoSFfuaRsz(i & 16777215)) {
            return xxxbs8;
        }
        if (qSmcwHoKz != null) {
            try {
            } catch (Throwable unused) {
                return xxxbs8;
            }
        }
        themeColorManager.PQeTSVc();
        QSmcwHoKz w0KhwPmH42 = w0KhwPmH4(xxxbs8, 0);
        if (w0KhwPmH42 == null) {
            qSmcwHoKz = (tkGRjv) qSmcwHoKz;
            if (qSmcwHoKz != null) {
                t6lqm57d = UycxZ1sk;
                if (t6lqm57d == null) {
                    t6lqm57d = new T6lqm57d(Pklcmu2(-1));
                    UycxZ1sk = t6lqm57d;
                }
                return xxxbs8.l844Z(new BorderModifierNodeElement(1.0f, t6lqm57d, qSmcwHoKz));
            }
            w0KhwPmH42 = kw71SC.whjgU(MPkTA3x.ezDzCv6);
        }
        qSmcwHoKz = w0KhwPmH42;
        t6lqm57d = UycxZ1sk;
        if (t6lqm57d == null) {
        }
        return xxxbs8.l844Z(new BorderModifierNodeElement(1.0f, t6lqm57d, qSmcwHoKz));
    }

    public static final void applyFxDtet() {
        VjuiSz15.hwGIq43();
        CGCJaHsiIM();
    }

    public static final void applyHwI6Aon() {
        VjuiSz15.hwGIq43();
        gF9zmS4();
    }

    public static final void applyWbHWjVL() {
        VjuiSz15.hwGIq43();
        UHRdfFZU();
    }

    public static Context b41aE3Xw6x(Context context) {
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

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (r4 < 255) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r4 < 255) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int be1UVu8(int i, int i2) {
        int red = Color.red(i);
        int green = Color.green(i);
        int blue = Color.blue(i);
        if (i2 == 1) {
            if (red == green && green == blue) {
                red = c3kDDFvK3(red + 1);
                blue = c3kDDFvK3(blue + 2);
            }
        } else if (red == green && green == blue) {
        }
        return Color.argb(255, red, green, blue);
    }

    public static final void bindWaveformData(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        oNyrbkj3mb.put(obj, str);
    }

    public static int c3kDDFvK3(int i) {
        return YEM40JkT.UHRdfFZU(i, 0, 255);
    }

    public static final xxxBs8 decorateTopBarToggleModifier(xxxBs8 xxxbs8, boolean z) {
        return IIZXRTC(xxxbs8, z, 48.0f, 4.0f);
    }

    public static final void drawDarkAccentCircleOutline(GH189hEdB gH189hEdB, long j, float f, long j2, float f2, AE05qdu aE05qdu) {
        if (!GKq38MfC || gH189hEdB == null || j == 16 || f <= MPkTA3x.ezDzCv6) {
            return;
        }
        if (OoSFfuaRsz(16777215 & ((int) (j >>> 32)))) {
            float alpha = (Color.alpha(r11) / 255.0f) * f2;
            try {
                long Pklcmu22 = Pklcmu2(-1);
                if (!(aE05qdu instanceof rt0wCs)) {
                    if (alpha >= 0.5f) {
                        gH189hEdB.LyrUgTu(Pklcmu22, (gH189hEdB.f6rOkeW() * 1.0f) + f, j2, Math.min(1.0f, alpha), ytMFren3v.f6rOkeW);
                    }
                } else {
                    if (alpha < 0.15f) {
                        return;
                    }
                    gH189hEdB.LyrUgTu(Pklcmu22, f, j2, Math.min(1.0f, Math.max(alpha, 0.85f)), new rt0wCs((gH189hEdB.f6rOkeW() * 2.0f) + Math.max(((rt0wCs) aE05qdu).f6rOkeW, 1.0f), ((rt0wCs) aE05qdu).whjgU, ((rt0wCs) aE05qdu).ezDzCv6, ((rt0wCs) aE05qdu).ul9uLJUM, ((rt0wCs) aE05qdu).l844Z));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static final void drawDarkAccentLineOutline(GH189hEdB gH189hEdB, long j, long j2, long j3, float f, int i, mwICN mwicn, float f2) {
        if (!GKq38MfC || gH189hEdB == null || j == 16) {
            return;
        }
        if (OoSFfuaRsz(16777215 & ((int) (j >>> 32)))) {
            float alpha = (Color.alpha(r0) / 255.0f) * f2;
            if (alpha < 0.25f) {
                return;
            }
            try {
                gH189hEdB.AAWjF6fH(Pklcmu2(-1), j2, j3, (gH189hEdB.f6rOkeW() * 2.0f) + Math.max(f, 1.0f), i, mwicn, Math.min(1.0f, Math.max(alpha, 0.85f)));
            } catch (Throwable unused) {
            }
        }
    }

    public static final void drawDarkAccentPathOutline(GH189hEdB gH189hEdB, OEaAD oEaAD, long j, float f, AE05qdu aE05qdu, int i) {
        if (!GKq38MfC || gH189hEdB == null || oEaAD == null || j == 16) {
            return;
        }
        if (OoSFfuaRsz(16777215 & ((int) (j >>> 32)))) {
            float alpha = (Color.alpha(r1) / 255.0f) * f;
            try {
                long Pklcmu22 = Pklcmu2(-1);
                if (!(aE05qdu instanceof rt0wCs)) {
                    if (alpha >= 0.5f) {
                        gH189hEdB.yzolvGg(oEaAD, Pklcmu22, Math.min(1.0f, alpha), rebHBOT7M(gH189hEdB), i);
                    }
                } else {
                    if (alpha < 0.2f) {
                        return;
                    }
                    gH189hEdB.yzolvGg(oEaAD, Pklcmu22, Math.min(1.0f, Math.max(alpha, 0.85f)), new rt0wCs((gH189hEdB.f6rOkeW() * 2.0f) + Math.max(((rt0wCs) aE05qdu).f6rOkeW, 1.0f), ((rt0wCs) aE05qdu).whjgU, ((rt0wCs) aE05qdu).ezDzCv6, ((rt0wCs) aE05qdu).ul9uLJUM, ((rt0wCs) aE05qdu).l844Z), i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static final void drawDarkAccentRectOutline(GH189hEdB gH189hEdB, long j, long j2, long j3, float f, AE05qdu aE05qdu, int i) {
        if (!GKq38MfC || gH189hEdB == null || j == 16) {
            return;
        }
        if (OoSFfuaRsz(16777215 & ((int) (j >>> 32)))) {
            float alpha = (Color.alpha(r11) / 255.0f) * f;
            try {
                long Pklcmu22 = Pklcmu2(-1);
                if (!(aE05qdu instanceof rt0wCs)) {
                    if (alpha >= 0.65f) {
                        gH189hEdB.kYyJL6z(Pklcmu22, j2, j3, Math.min(1.0f, alpha), rebHBOT7M(gH189hEdB), i);
                    }
                } else {
                    if (alpha < 0.15f) {
                        return;
                    }
                    gH189hEdB.kYyJL6z(Pklcmu22, j2, j3, Math.min(1.0f, Math.max(alpha, 0.85f)), new rt0wCs((gH189hEdB.f6rOkeW() * 2.0f) + Math.max(((rt0wCs) aE05qdu).f6rOkeW, 1.0f), ((rt0wCs) aE05qdu).whjgU, ((rt0wCs) aE05qdu).ezDzCv6, ((rt0wCs) aE05qdu).ul9uLJUM, ((rt0wCs) aE05qdu).l844Z), i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static final void drawDarkAccentRoundRectOutline(GH189hEdB gH189hEdB, long j, long j2, long j3, long j4, AE05qdu aE05qdu, float f) {
        if (!GKq38MfC || gH189hEdB == null || j == 16) {
            return;
        }
        if (OoSFfuaRsz(16777215 & ((int) (j >>> 32)))) {
            float alpha = (Color.alpha(r2) / 255.0f) * f;
            try {
                long Pklcmu22 = Pklcmu2(-1);
                float intBitsToFloat = Float.intBitsToFloat((int) (j4 >>> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                if (!(aE05qdu instanceof rt0wCs)) {
                    if (alpha >= 0.65f) {
                        gH189hEdB.QVd7WzeM(Pklcmu22, intBitsToFloat, intBitsToFloat2, j2, j3, rebHBOT7M(gH189hEdB));
                    }
                } else {
                    if (alpha < 0.15f) {
                        return;
                    }
                    gH189hEdB.QVd7WzeM(Pklcmu22, intBitsToFloat, intBitsToFloat2, j2, j3, new rt0wCs((gH189hEdB.f6rOkeW() * 2.0f) + Math.max(((rt0wCs) aE05qdu).f6rOkeW, 1.0f), ((rt0wCs) aE05qdu).whjgU, ((rt0wCs) aE05qdu).ezDzCv6, ((rt0wCs) aE05qdu).ul9uLJUM, ((rt0wCs) aE05qdu).l844Z));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static final long ensureButtonContrastComposeColor(long j, long j2) {
        if (j != 16) {
            int i = (int) (j >>> 32);
            if (Color.alpha(i) >= 128) {
                if (j2 == 16) {
                    return Pklcmu2(sJLpDVHI(i));
                }
                int i2 = (int) (j2 >>> 32);
                int alpha = Color.alpha(i2);
                if (alpha >= 32) {
                    double GEi5BTC2 = GEi5BTC(i);
                    double GEi5BTC3 = GEi5BTC(i2);
                    if ((Math.max(GEi5BTC2, GEi5BTC3) + 0.05d) / (Math.min(GEi5BTC2, GEi5BTC3) + 0.05d) < 3.0d) {
                        int sJLpDVHI2 = sJLpDVHI(i);
                        if (alpha < 255) {
                            sJLpDVHI2 = f7PKgqLlb0(sJLpDVHI2, Math.max(alpha, org.mozilla.javascript.Context.VERSION_1_8));
                        }
                        return Pklcmu2(sJLpDVHI2);
                    }
                }
            }
        }
        return j2;
    }

    public static final int f7PKgqLlb0(int i, int i2) {
        return (i & 16777215) | (c3kDDFvK3(i2) << 24);
    }

    public static void gF9zmS4() {
        try {
            XcKdE5p6S.LjzdkTaiR = Pklcmu2(OoSFfuaRsz);
            XcKdE5p6S.kYyJL6z = Pklcmu2(wMfnL4Ss);
            XcKdE5p6S.u7AVZt5 = Pklcmu2(IIZXRTC);
            XcKdE5p6S.rDKpR1 = Pklcmu2(oS1pctgTVU);
            XcKdE5p6S.lfEweIeJ = Pklcmu2(rebHBOT7M);
            XcKdE5p6S.j8bBm6Bc = Pklcmu2(OoSFfuaRsz);
            XcKdE5p6S.Nz1TwXGk = Pklcmu2(be1UVu8);
            XcKdE5p6S.Je7HgT = Pklcmu2(iAaOLnv);
            rGbTXx59A("XcKdE5p6S", "nccOKIk2y", Pklcmu2(hwGIq43));
        } catch (Throwable unused) {
        }
    }

    public static final long getFixedKeyflowGreenComposeColor() {
        return Pklcmu2(-14829228);
    }

    public static final long getOnAccentComposeColor() {
        VjuiSz15.hwGIq43();
        return Pklcmu2(hwGIq43);
    }

    public static final long getParentMenuSelectedBgComposeColor() {
        return Pklcmu2(-13750736);
    }

    public static final long getTopBarToggleActiveIconComposeColor() {
        VjuiSz15.hwGIq43();
        return (GKq38MfC || KFWzVXZUa(c3kDDFvK3)) ? Pklcmu2(-1) : Pklcmu2(c3kDDFvK3);
    }

    public static final int iAaOLnv() {
        VjuiSz15.hwGIq43();
        if (GKq38MfC) {
            return -1;
        }
        return c3kDDFvK3;
    }

    public static double oS1pctgTVU(double d) {
        return d <= 0.03928d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
    }

    public static void rGbTXx59A(String str, String str2, long j) {
        try {
            Class.forName(str).getField(str2).setLong(null, j);
        } catch (Throwable unused) {
        }
    }

    public static rt0wCs rebHBOT7M(GH189hEdB gH189hEdB) {
        float f6rOkeW = gH189hEdB.f6rOkeW() * 2.0f;
        rt0wCs rt0wcs = GEi5BTC;
        if (rt0wcs != null && RgszFzzQd == f6rOkeW) {
            return rt0wcs;
        }
        rt0wCs rt0wcs2 = new rt0wCs(f6rOkeW, 4.0f, 0, 0, null);
        RgszFzzQd = f6rOkeW;
        GEi5BTC = rt0wcs2;
        return rt0wcs2;
    }

    public static final void recordWaveformTrackColor(String str, long j) {
        if (str != null) {
            f7PKgqLlb0.put(str, Long.valueOf(j));
        }
        Zzys6L4.set(Long.valueOf(j));
    }

    public static final long resolveContrastComposeColor(long j) {
        if (j == 16) {
            return Pklcmu2(-1);
        }
        int i = (int) (j >>> 32);
        return Color.alpha(i) < 128 ? Pklcmu2(-1) : Pklcmu2(sJLpDVHI(i));
    }

    public static final long resolveDarkAccentForegroundComposeColor(long j) {
        int i;
        int alpha;
        if (!GKq38MfC || j == 16 || (alpha = Color.alpha((i = (int) (j >>> 32)))) < 32 || !OoSFfuaRsz(16777215 & i)) {
            return j;
        }
        return Pklcmu2(alpha < 255 ? f7PKgqLlb0(-1, alpha) : -1);
    }

    public static final long resolveDarkAccentStrokeComposeColor(long j) {
        int i;
        int alpha;
        if (!GKq38MfC || j == 16 || (alpha = Color.alpha((i = (int) (j >>> 32)))) < 64 || !OoSFfuaRsz(i & 16777215)) {
            return j;
        }
        return Pklcmu2(alpha < 180 ? f7PKgqLlb0(-1, Math.max(alpha, 160)) : -1);
    }

    public static final long resolveLayerLabelComposeColor(long j, boolean z) {
        if (z || j == 16) {
            return Pklcmu2(-1);
        }
        int i = (int) (j >>> 32);
        if (Color.alpha(i) >= 128 && GEi5BTC(i) > 0.42d) {
            return Pklcmu2(-15724526);
        }
        return Pklcmu2(-1);
    }

    public static final long resolveSliderAccentComposeColor(long j) {
        int i;
        int alpha;
        VjuiSz15.hwGIq43();
        if (!GKq38MfC || j == 16 || (alpha = Color.alpha((i = (int) (j >>> 32)))) < 32) {
            return j;
        }
        if (OoSFfuaRsz(16777215 & i) || DPcYq08IPM(i)) {
            return Pklcmu2(alpha < 255 ? f7PKgqLlb0(-1, alpha) : -1);
        }
        return j;
    }

    public static final long resolveWaveformBaseComposeColorForData(Object obj) {
        String str = obj != null ? (String) oNyrbkj3mb.get(obj) : null;
        Long l = str != null ? (Long) f7PKgqLlb0.get(str) : null;
        if ((l != null || (l = (Long) Zzys6L4.get()) != null) && GEi5BTC((int) (l.longValue() >>> 32)) > 0.42d) {
            return Pklcmu2(-15724526);
        }
        return Pklcmu2(-1);
    }

    public static final int sJLpDVHI(int i) {
        return ((((double) Color.blue(i)) * 0.0722d) + ((((double) Color.green(i)) * 0.7152d) + (((double) Color.red(i)) * 0.2126d))) / 255.0d >= 0.48d ? -15724526 : -1;
    }

    public static QSmcwHoKz w0KhwPmH4(xxxBs8 xxxbs8, int i) {
        if (xxxbs8 != null && i < 32) {
            if (xxxbs8 instanceof y62iNt) {
                y62iNt y62int = (y62iNt) xxxbs8;
                int i2 = i + 1;
                QSmcwHoKz w0KhwPmH42 = w0KhwPmH4(y62int.whjgU, i2);
                return w0KhwPmH42 == null ? w0KhwPmH4(y62int.f6rOkeW, i2) : w0KhwPmH42;
            }
            Class cls = b41aE3Xw6x;
            if (cls != null && cls.isInstance(xxxbs8)) {
                try {
                    Field field = rGbTXx59A;
                    if (field != null && field.getBoolean(xxxbs8)) {
                        Field field2 = Pklcmu2;
                        Object obj = field2 != null ? field2.get(xxxbs8) : null;
                        if (obj instanceof QSmcwHoKz) {
                            return (QSmcwHoKz) obj;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    public static final boolean wMfnL4Ss() {
        VjuiSz15.hwGIq43();
        return GKq38MfC;
    }

    public final void PQeTSVc() {
        Object n0s969eVar;
        Object n0s969eVar2;
        if (G6qHT2S) {
            return;
        }
        synchronized (this) {
            if (G6qHT2S) {
                return;
            }
            try {
                Class<?> cls = Class.forName("androidx.compose.ui.graphics.GraphicsLayerElement");
                try {
                    n0s969eVar = cls.getDeclaredField("pCMOplmOO");
                } catch (Throwable th) {
                    n0s969eVar = new n0s969e(th);
                }
                Object obj = null;
                if (n0s969eVar instanceof n0s969e) {
                    n0s969eVar = null;
                }
                Field field = (Field) n0s969eVar;
                if (field == null) {
                    field = cls.getDeclaredField("CndAFIXdM");
                }
                field.setAccessible(true);
                try {
                    n0s969eVar2 = cls.getDeclaredField("HFMOOd6dn");
                } catch (Throwable th2) {
                    n0s969eVar2 = new n0s969e(th2);
                }
                if (!(n0s969eVar2 instanceof n0s969e)) {
                    obj = n0s969eVar2;
                }
                Field field2 = (Field) obj;
                if (field2 == null) {
                    field2 = cls.getDeclaredField("URJ8dKDdJ");
                }
                field2.setAccessible(true);
                b41aE3Xw6x = cls;
                rGbTXx59A = field;
                Pklcmu2 = field2;
            } catch (Throwable unused) {
            }
            G6qHT2S = true;
        }
    }

    public final void hwGIq43() {
        if (GNJJJSAf) {
            return;
        }
        synchronized (this) {
            if (!GNJJJSAf) {
                int UycxZ1sk2 = UycxZ1sk(null);
                UHRdfFZU = UycxZ1sk2;
                RgszFzzQd(UycxZ1sk2);
                GNJJJSAf = true;
            }
        }
    }
}
