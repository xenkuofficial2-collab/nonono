package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class UI_c11 implements UI_u01 {
    public long f6rOkeW = -1;
    public long whjgU = -1;
    public long ezDzCv6 = -1;
    public long ul9uLJUM = -1;
    public long l844Z = -1;
    public long UgSSdblux = -1;
    public long HFMOOd6dn = -1;
    public long pCMOplmOO = -1;
    public final long ADIKda = SystemClock.uptimeMillis();

    public static boolean f6rOkeW(View view) {
        try {
            if (view.getClass().getName().contains("DebugGestureViewWrapper")) {
                view = ((ViewGroup) view).getChildAt(0);
            }
            Object invoke = view.getClass().getMethod("getAdConfiguration", null).invoke(view, null);
            Integer num = (Integer) invoke.getClass().getField("adType").get(invoke);
            num.intValue();
            String str = (String) invoke.getClass().getMethod("adTypeToString", Integer.TYPE).invoke(null, num);
            if (str.contains("INTERSTITIAL") || str.contains("APP_OPEN")) {
                return true;
            }
            return str.contains("REWARDED");
        } catch (NullPointerException | ReflectiveOperationException | SecurityException unused) {
            return false;
        }
    }

    @Override // defpackage.UI_u01
    public final synchronized void ezDzCv6(HashMap hashMap) {
        this.whjgU = this.f6rOkeW;
        this.f6rOkeW = SystemClock.uptimeMillis();
        l844Z(hashMap);
    }

    public final void l844Z(HashMap hashMap) {
        hashMap.put("tcq", Long.valueOf(this.f6rOkeW));
        hashMap.put("tpq", Long.valueOf(this.whjgU));
        hashMap.put("tcc", Long.valueOf(this.HFMOOd6dn));
        hashMap.put("tpc", Long.valueOf(this.pCMOplmOO));
        hashMap.put("tpv", Long.valueOf(this.ul9uLJUM));
        hashMap.put("tcv", Long.valueOf(this.ezDzCv6));
        hashMap.put("tchv", Long.valueOf(this.l844Z));
        hashMap.put("tphv", Long.valueOf(this.UgSSdblux));
        hashMap.put("tst", Long.valueOf(this.ADIKda));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        if (f6rOkeW(r8) != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x0013, B:6:0x0019, B:8:0x0020, B:13:0x0093, B:14:0x0095, B:19:0x0045, B:21:0x004c, B:23:0x0052, B:25:0x005b, B:27:0x0061, B:29:0x006c, B:32:0x008e, B:34:0x0088, B:36:0x0027, B:39:0x0032, B:41:0x003b, B:43:0x003f), top: B:2:0x0001, inners: #1 }] */
    @Override // defpackage.UI_u01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void ul9uLJUM(HashMap hashMap, Context context, View view) {
        boolean isUiContext;
        try {
            this.ul9uLJUM = this.ezDzCv6;
            this.ezDzCv6 = SystemClock.uptimeMillis();
            long j = this.l844Z;
            if (j != -1) {
                this.UgSSdblux = j;
            }
            DisplayMetrics displayMetrics = null;
            if (Build.VERSION.SDK_INT >= 33) {
                isUiContext = context.isUiContext();
                if (!isUiContext) {
                    if (displayMetrics == null) {
                        int i = displayMetrics.widthPixels * displayMetrics.heightPixels;
                        if (view != null && view.getVisibility() == 0 && view.getAlpha() > TimelineKeyframeEngine.ezDzCv6 && (!view.isShown() || view.getGlobalVisibleRect(new Rect()))) {
                            int min = Math.min(view.getWidth(), displayMetrics.widthPixels) * Math.min(view.getHeight(), displayMetrics.heightPixels);
                            if (min + min < i) {
                                if (min == 0) {
                                }
                            }
                            this.l844Z = this.ezDzCv6;
                            l844Z(hashMap);
                        }
                    }
                    this.l844Z = -1L;
                    l844Z(hashMap);
                }
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                displayMetrics = new DisplayMetrics();
                try {
                    defaultDisplay.getRealMetrics(displayMetrics);
                } catch (NoSuchMethodError unused) {
                    defaultDisplay.getMetrics(displayMetrics);
                }
            }
            if (displayMetrics == null) {
            }
            this.l844Z = -1L;
            l844Z(hashMap);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.UI_u01
    public final synchronized void whjgU(HashMap hashMap) {
        this.pCMOplmOO = this.HFMOOd6dn;
        this.HFMOOd6dn = SystemClock.uptimeMillis();
        l844Z(hashMap);
    }
}
