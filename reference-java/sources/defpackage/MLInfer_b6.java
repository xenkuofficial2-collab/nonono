package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.mediapipe.proto.CalculatorProto;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.Ads_io.PrintWriter;
import java.Ads_io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class MLInfer_b6 implements UI_a6 {
    public static UI_L6QQSU2yD BeCsUfuE;
    public static g6 HyZdy;
    public static e7 IexGxNR;
    public static volatile v6 JDp16;
    public static g6 Nz1TwXGk;
    public static long j8bBm6Bc;
    public static UI_SfPYoFu jFnKp;
    public static boolean lfEweIeJ;
    public static final Object rDKpR1 = new Object();
    public MotionEvent ADIKda;
    public float LjzdkTaiR;
    public float O6GpiiET;
    public final JFQRMx YjE2wtb2;
    public final DisplayMetrics efpUr;
    public float kYyJL6z;
    public double qLct9R1Ik;
    public double rGxYDgGQl;
    public double rj2oTU;
    public float v1apS;
    public UI_y6 wDcZsq;
    public final Ads_rg0 wG8XtF;
    public final LinkedList AAWjF6fH = new LinkedList();
    public long QVd7WzeM = 0;
    public long ETXmI = 0;
    public long yzolvGg = 0;
    public long LyrUgTu = 0;
    public long wZgCypW = 0;
    public long K9OlLG = 0;
    public long VqSO4Lt = 0;
    public boolean u7AVZt5 = false;
    public boolean nccOKIk2y = false;

    public MLInfer_b6(Context context, JFQRMx jFQRMx) {
        try {
            o5.f6rOkeW();
            this.efpUr = context.getResources().getDisplayMetrics();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LhNpRwR)).booleanValue()) {
                this.wG8XtF = new Ads_rg0(26);
            }
        } catch (Throwable unused) {
        }
        new HashMap();
        this.YjE2wtb2 = jFQRMx;
    }

    public static w6 K9OlLG(v6 v6Var, MotionEvent motionEvent, DisplayMetrics displayMetrics) {
        Method ul9uLJUM = v6Var.ul9uLJUM("1WS46w6qhkjg1yOC9LTNOop94+h8drfE/O3fC8dzVsG5k2MkfCMstnaKyykUqjSN", "+/4LPu3KTzAdgyypjgq+RhO2PMLvLQ0ssyh7FFHX9HU=");
        if (ul9uLJUM == null || motionEvent == null) {
            throw new p6();
        }
        try {
            return new w6((String) ul9uLJUM.invoke(null, motionEvent, displayMetrics));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new p6(e);
        }
    }

    public static final void qLct9R1Ik(List list) {
        ExecutorService executorService;
        if (JDp16 == null || (executorService = JDp16.whjgU) == null || list.isEmpty()) {
            return;
        }
        try {
            executorService.invokeAll(list, ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.yNIvh7A)).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            StringWriter stringWriter = new StringWriter();
            e.printStackTrace(new PrintWriter(stringWriter));
            stringWriter.toString();
        }
    }

    public static v6 wZgCypW(Context context, boolean Ads_z) {
        if (JDp16 == null) {
            synchronized (rDKpR1) {
                try {
                    if (JDp16 == null) {
                        v6 f6rOkeW = v6.f6rOkeW(context, Ads_z, HyZdy);
                        if (f6rOkeW.LyrUgTu) {
                            try {
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Cbmg8HJ)).booleanValue()) {
                                    f6rOkeW.ezDzCv6("bfw5IHsKaCfsUR8ZsMZaZX2nD1/L2wbGGcnXyH/M2lJLhchh0T+80186x5aftws2", "i8mAdwbsd68hBaSQrE+z2u+th3TYAPVhYQrCCL6Gk2A=", new Class[0]);
                                }
                            } catch (IllegalStateException unused) {
                            }
                            f6rOkeW.ezDzCv6("12aV5CsAoy5fVyoKI8rv1Fb9/odLGOnRl5PggltGjYjyyskhW5fwpVEWgWmYsJQu", "XIsUH/ICKFxo+Zu8mpDkLnONAiVOrcYjrRZjBOznm+M=", Context.class);
                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.yotYfLty)).booleanValue()) {
                                f6rOkeW.ezDzCv6("Dsuuh9zFUNR9eujY9ForFH3HnvHSyJZ6IpD+mYwKs8+2A4HbkgDuy2K4/YuRYYuE", "Pl1vP1sFHPI7fmZyCJQA2haTl6Y/gtqwJVzNcK/duUw=", new Class[0]);
                            }
                            f6rOkeW.ezDzCv6("1bSMI9gtrb/6DFih4hkOd9khQZ24/v9AA5GSj7Q51UAxl5p5xEQJQqApre3l/qe1", "sKQcJmt2Y5CCra93mMKp8imJbWnEO7kxeAvbY1EsgKo=", Context.class);
                            f6rOkeW.ezDzCv6("OMIkKkze+2oS5rKE0AgnXxEyEgkFs1kR2zAHokfUBSjbvOKi2WmToSQD7cE9iakR", "JlWZq3R71evFvCoApPRiHmYv3OARdN7jQdew17n0tIs=", Context.class);
                            f6rOkeW.ezDzCv6("fUOZxUYRWSrmCYljRXALaL4mtJY2kforh1a9OtEVbPk4fsIvQVwzLFav+rB7f2tx", "fWNSdz1TkY6OkzXsM9q0GiRgZuxFRMq5z60cr8yn5EA=", Context.class);
                            f6rOkeW.ezDzCv6("iRn9mXRBQFygYtwSEOdoYDhrSS0taZLlsRBLj4dS5mtUOXsnmQdi372xgnOVvbyG", "y6ljlrSa0fq6gt6x8YEbpSYBGVIsTMQBTIn4PX93OQU=", Context.class);
                            Class cls = Boolean.TYPE;
                            f6rOkeW.ezDzCv6("oV5C//Ksoskol477gFUb2RWueLgQXI+NjeJFuX7QNxfQYH3xMswhWcYG8FvnmINo", "Gm5Esq6QJvfaQzK+JcnYzv9G4I8+p+Ggtol6TUc2QQc=", Context.class, cls);
                            f6rOkeW.ezDzCv6("O8qfkV4xiwXPHiRd2hJ4MmfnNAmVkjY5RlomMTcyKvcjXsKUKdcw5SdTGzigSGvF", "Ho2oXpvwAH2wkTK/qQg7551UqKcxBHGQPl8v/EyXYgQ=", Context.class);
                            f6rOkeW.ezDzCv6("FyVzDtLpepPODM8rHCqlpJ7mRF4hOLizoQ7m+OELl5heeUSWM0ddA07DvIt274Yp", "Ze5bQm636R9gguAR8HfthID2Ye3jtW2CtZF5SdDl7G4=", Context.class);
                            f6rOkeW.ezDzCv6("1WS46w6qhkjg1yOC9LTNOop94+h8drfE/O3fC8dzVsG5k2MkfCMstnaKyykUqjSN", "+/4LPu3KTzAdgyypjgq+RhO2PMLvLQ0ssyh7FFHX9HU=", MotionEvent.class, DisplayMetrics.class);
                            f6rOkeW.ezDzCv6("Jcq9U2mtFVanVe7guIv467FNLJrv5fSCoJDBA+m1ih0PmlNWGbWlNpgr0CfNhKXj", "lfTSaeHgGXcPM+R6RHTujE6IyLkRM6nPU3+Ji2AWDI4=", MotionEvent.class, DisplayMetrics.class);
                            f6rOkeW.ezDzCv6("GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", new Class[0]);
                            f6rOkeW.ezDzCv6("a1bl2YBsMX8ZEuh7Sv9mAYHDtkJKMbhmkeCE0yHazhDqHtE6BFZ+lcW5byAL/cKe", "lj7uKl20Z39le8FFlGLjX0UxKMr0Ru+oOKgfaN7408I=", new Class[0]);
                            f6rOkeW.ezDzCv6("2b0e/8kjL/JJaZQF+qskNLXwBtDvq9td5KivSMoLh+S5/XNjSHz7CAAxVtNPdCQT", "bgWvsXamVnI491RFt5WDaLbzxI4oxEjQdP0Cd+Kk7dY=", new Class[0]);
                            f6rOkeW.ezDzCv6("eyBYeoGjEgfxCFt0zBq150mjeuYBZZfRFjwfGjyxK5zsnU3NgxYxzLWRWzJttpW0", "PgfPBTz/xAC8BcaE7LzXUISk9rXlu5fG+DY0yfrGG7A=", new Class[0]);
                            f6rOkeW.ezDzCv6("/JTivgRoct9ikgssPIiQVzCI0kNPYiayO78jO5/dem1ZrF7Yt5UwETss7pIj1ois", "vigwgBhnlQhzvrsrA0nJteS1TlzLnPhKS3FDHvdvPUw=", new Class[0]);
                            f6rOkeW.ezDzCv6("yqbsjshUWeXWCmXix2S4X8f061MbNeryT6W/PbupOEHLPKjx/EpzXhDLNyWloRp7", "cftsF+P0KaORnSr1rqTMLuenqLHeL16vZ1HXshLqxJc=", new Class[0]);
                            f6rOkeW.ezDzCv6("5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", Context.class, cls, String.class);
                            f6rOkeW.ezDzCv6("GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=", StackTraceElement[].class);
                            f6rOkeW.ezDzCv6("VzDqK2Qhy8m7H6PB3RHMrYQm7t7BOqRME2wj8aNqSR2BjSd40n1j7ifz58mO7qiY", "hfynBEe6dOlNQP0Wi5l4Y33EmMRACcuQi8Wz4tphvls=", View.class, DisplayMetrics.class, cls, cls);
                            f6rOkeW.ezDzCv6("+itqyWABhjkXWCrP+LwEc7+wh38E9mu5dWERZiHrTPoJ6fPCVtHVwfYISIenqwzi", "LLeJbxD3ywwWaUj9EY4DZz0z20ls4UWdNUANUE/kGMo=", Context.class, cls);
                            f6rOkeW.ezDzCv6("QyYMDi1LgA5BLpFAKlMkwtyQ7ImSzOvajxXj984RYUAaZnlZhFCfUXIG8OVC2W7R", "1ge5AUvIi0iL/j5B0zvENe2mm1b5DmQtOieWYx8cLeo=", View.class, Activity.class, cls);
                            Class cls2 = Long.TYPE;
                            f6rOkeW.ezDzCv6("uSD+CiV7I7tsadG9ogkeFViGtrSRVJxupLuHakWX5hwAfRBTyhysGKuyr4wnj+1s", "ixbxgJnXLn8A0/JkQkN6ZoXaTnLM2gufE7Jz4GvMA7k=", cls2);
                            f6rOkeW.ezDzCv6("3AhSPry/E1fYNbnF2O83WMVkZBW0B8/z3oPj99Oii/90cvunh/rZO+lax0shEYak", "OKFACVZrXxQ1sI0SAr7pfIH1wzltllJwYiKIbizZ+Ads_ng=", new Class[0]);
                            f6rOkeW.ezDzCv6("jEkShiaVCdbWK5K8KFjNS1GKPCqZ+IFEh2TRJcT/Iu2xFgvEe75qCwilibBDhYE9", "KKcbzxEcE2MWwd1xH2pvw3sTr922MugNg6p/ZAuVV8s=", Context.class);
                            f6rOkeW.ezDzCv6("mvEeCdbKl0UtetArsSPQA7SJ2bQ+/xbTKTNUfbWs4GUJ+C8cYcWlIBETlZPzous2", "HNEOxj5vLj+LgSL0J7uuzLYxZkAV3VVT7cUL+NRJ4IQ=", Context.class);
                            f6rOkeW.ezDzCv6("doPNhtWFgjK86AYDqjLnkjmRU6pVmlnTYvKAFVlvd1J+haSnVQfplqwhHFumdMPj", "JZhG+MCqbcF5vZPXuiPwkxfhXvLZOSaUPhCvw50g47U=", NetworkCapabilities.class, cls2, cls2);
                            f6rOkeW.ezDzCv6("GPSX0oVi73Ib8ecKWrSO3VUHY/Mu2TTTkcz/0tATF/nBEKf0stmuRgI/3NEubSXp", "0ZzYmiv0qxgWNUCiGggnRm3zxanwNQmqihAv5i6tqkg=", List.class);
                            f6rOkeW.ezDzCv6("E/sg0vUYFi5Bw2LDcnUx8YELJ5gJbWpKSsyXBS4wtTA0vM6aRXc8TfjEIpMXOBOU", "C6Zx/ReDfes3xuOLYM/P73Od5EVB6nq/3rtPt/P4yDY=", cls2, cls2, cls2, cls2);
                        }
                        JDp16 = f6rOkeW;
                    }
                } finally {
                }
            }
        }
        return JDp16;
    }

    public final p3 AAWjF6fH(Context context) {
        long j;
        e7 e7Var = IexGxNR;
        if (e7Var != null && e7Var.ul9uLJUM) {
            e7Var.whjgU = System.currentTimeMillis();
        }
        UI_L6QQSU2yD l6QQSU2yD = BeCsUfuE;
        l6QQSU2yD.whjgU = l6QQSU2yD.f6rOkeW;
        l6QQSU2yD.f6rOkeW = SystemClock.uptimeMillis();
        p3 OOSfM96gc = g4.OOSfM96gc();
        JFQRMx jFQRMx = this.YjE2wtb2;
        String str = (String) jFQRMx.QVd7WzeM;
        if (!TextUtils.isEmpty(str)) {
            OOSfM96gc.whjgU();
            ((g4) OOSfM96gc.AAWjF6fH).jaf6vzc1U(str);
        }
        v6 wZgCypW = wZgCypW(context, jFQRMx.AAWjF6fH);
        if (wZgCypW.whjgU != null) {
            int l844Z = wZgCypW.l844Z();
            ArrayList arrayList = new ArrayList();
            if (wZgCypW.LyrUgTu) {
                arrayList.add(new h7(wZgCypW, OOSfM96gc, l844Z, context, (l3) jFQRMx.ETXmI, jFnKp));
                arrayList.add(new j7(wZgCypW, OOSfM96gc, j8bBm6Bc, l844Z));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 3));
                arrayList.add(new UI_f7(wZgCypW, OOSfM96gc, l844Z, context));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 4));
                arrayList.add(new g7(wZgCypW, OOSfM96gc, l844Z, context));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 7));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 9));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 10));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 0));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 2));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 13));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 6));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 12));
                arrayList.add(new m7(wZgCypW, OOSfM96gc, l844Z));
                e7 e7Var2 = IexGxNR;
                long j2 = -1;
                if (e7Var2 != null) {
                    long j3 = e7Var2.ul9uLJUM ? e7Var2.whjgU - e7Var2.f6rOkeW : -1L;
                    long j4 = e7Var2.ezDzCv6;
                    e7Var2.ezDzCv6 = -1L;
                    j2 = j3;
                    j = j4;
                } else {
                    j = -1;
                }
                arrayList.add(new l7(wZgCypW, OOSfM96gc, l844Z, Nz1TwXGk, j2, j));
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 11));
                i7 i7Var = new i7(wZgCypW, "mvEeCdbKl0UtetArsSPQA7SJ2bQ+/xbTKTNUfbWs4GUJ+C8cYcWlIBETlZPzous2", "HNEOxj5vLj+LgSL0J7uuzLYxZkAV3VVT7cUL+NRJ4IQ=", OOSfM96gc, l844Z, 76, 8);
                OOSfM96gc = OOSfM96gc;
                arrayList.add(i7Var);
                arrayList.add(new i7(wZgCypW, OOSfM96gc, l844Z, 5));
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.yotYfLty)).booleanValue()) {
                    i7 i7Var2 = new i7(wZgCypW, "Dsuuh9zFUNR9eujY9ForFH3HnvHSyJZ6IpD+mYwKs8+2A4HbkgDuy2K4/YuRYYuE", "Pl1vP1sFHPI7fmZyCJQA2haTl6Y/gtqwJVzNcK/duUw=", OOSfM96gc, l844Z, 82, 1);
                    OOSfM96gc = OOSfM96gc;
                    arrayList.add(i7Var2);
                }
            } else {
                OOSfM96gc.HFMOOd6dn(16384L);
            }
            qLct9R1Ik(arrayList);
        }
        return OOSfM96gc;
    }

    @Override // defpackage.UI_a6
    public final String ADIKda(Context context, View view, Activity activity) {
        return LyrUgTu(context, null, 2, view, activity);
    }

    public final long ETXmI(StackTraceElement[] stackTraceElementArr) {
        Method ul9uLJUM = JDp16.ul9uLJUM("GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=");
        if (ul9uLJUM == null || stackTraceElementArr == null) {
            throw new p6();
        }
        try {
            return new f6((String) ul9uLJUM.invoke(null, stackTraceElementArr)).UgSSdblux.longValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new p6(e);
        }
    }

    @Override // defpackage.UI_a6
    public final void HFMOOd6dn(View view) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TPBS1O)).booleanValue()) {
            if (this.wDcZsq == null) {
                v6 v6Var = JDp16;
                this.wDcZsq = new UI_y6(v6Var.f6rOkeW, v6Var.wZgCypW);
            }
            this.wDcZsq.f6rOkeW(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String LyrUgTu(Context context, String str, int i, View view, Activity activity) {
        z5 z5Var;
        String str2;
        boolean Ads_z;
        int i2;
        Exception exc;
        p3 p3Var;
        int i3;
        int i4;
        int i5;
        byte[] whjgU;
        int i6;
        int i7 = i;
        long currentTimeMillis = System.currentTimeMillis();
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ybHySMqe)).booleanValue();
        if (booleanValue) {
            z5Var = JDp16 != null ? JDp16.QVd7WzeM : null;
            str2 = "be";
        } else {
            z5Var = null;
            str2 = null;
        }
        try {
            if (i7 == 3) {
                try {
                    e7 e7Var = IexGxNR;
                    if (e7Var != null && e7Var.ul9uLJUM) {
                        e7Var.whjgU = System.currentTimeMillis();
                    }
                    UI_L6QQSU2yD l6QQSU2yD = BeCsUfuE;
                    l6QQSU2yD.pCMOplmOO = l6QQSU2yD.HFMOOd6dn;
                    l6QQSU2yD.HFMOOd6dn = SystemClock.uptimeMillis();
                    p3Var = g4.OOSfM96gc();
                    JFQRMx jFQRMx = this.YjE2wtb2;
                    String str3 = (String) jFQRMx.QVd7WzeM;
                    if (!TextUtils.isEmpty(str3)) {
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).jaf6vzc1U(str3);
                    }
                    i3 = 3;
                    VqSO4Lt(wZgCypW(context, jFQRMx.AAWjF6fH), p3Var, view, activity, true, context);
                    try {
                        this.u7AVZt5 = true;
                        i6 = 1002;
                    } catch (Exception e) {
                        exc = e;
                        Ads_z = true;
                        i2 = 2;
                        if (booleanValue && z5Var != null) {
                            if (i7 != i3) {
                                i5 = PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER;
                            } else if (i7 == i2) {
                                i5 = 1009;
                            } else {
                                i4 = 1001;
                                i7 = Ads_z ? 1 : 0;
                                z5Var.f6rOkeW(i4, -1, System.currentTimeMillis() - currentTimeMillis, str2, exc);
                            }
                            i4 = i5;
                            z5Var.f6rOkeW(i4, -1, System.currentTimeMillis() - currentTimeMillis, str2, exc);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (p3Var != null) {
                        }
                        return Integer.toString(5);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i3 = 3;
                    Ads_z = true;
                    i2 = 2;
                    exc = e;
                    p3Var = null;
                    if (booleanValue) {
                        if (i7 != i3) {
                        }
                        i4 = i5;
                        z5Var.f6rOkeW(i4, -1, System.currentTimeMillis() - currentTimeMillis, str2, exc);
                    }
                    long currentTimeMillis22 = System.currentTimeMillis();
                    if (p3Var != null) {
                    }
                    return Integer.toString(5);
                }
            } else {
                i3 = 3;
                if (i7 == 2) {
                    e7 e7Var2 = IexGxNR;
                    if (e7Var2 != null && e7Var2.ul9uLJUM) {
                        e7Var2.whjgU = System.currentTimeMillis();
                    }
                    BeCsUfuE.whjgU(context, view);
                    p3Var = g4.OOSfM96gc();
                    JFQRMx jFQRMx2 = this.YjE2wtb2;
                    String str4 = (String) jFQRMx2.QVd7WzeM;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).jaf6vzc1U(str4);
                    VqSO4Lt(wZgCypW(context, jFQRMx2.AAWjF6fH), p3Var, view, activity, false, context);
                    i6 = 1008;
                } else {
                    p3Var = AAWjF6fH(context);
                    i6 = 1000;
                }
            }
            if (!booleanValue || z5Var == null) {
                Ads_z = true;
                i2 = 2;
            } else {
                try {
                    i2 = 2;
                    Ads_z = true;
                } catch (Exception e3) {
                    e = e3;
                    Ads_z = true;
                    i2 = 2;
                }
                try {
                    z5Var.f6rOkeW(i6, -1, System.currentTimeMillis() - currentTimeMillis, str2, null);
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    if (booleanValue) {
                    }
                    long currentTimeMillis222 = System.currentTimeMillis();
                    if (p3Var != null) {
                    }
                    return Integer.toString(5);
                }
            }
        } catch (Exception e5) {
            e = e5;
        }
        long currentTimeMillis2222 = System.currentTimeMillis();
        if (p3Var != null) {
            try {
                if (((g4) p3Var.ezDzCv6()).ul9uLJUM(null) != 0) {
                    g4 g4Var = (g4) p3Var.ezDzCv6();
                    Charset charset = o5.f6rOkeW;
                    j5 whjgU2 = o5.whjgU(str, g4Var.whjgU());
                    if (whjgU2 == null) {
                        p3 OOSfM96gc = g4.OOSfM96gc();
                        OOSfM96gc.HFMOOd6dn(4096L);
                        whjgU = o5.ul9uLJUM(((g4) OOSfM96gc.ezDzCv6()).whjgU(), str, Ads_z);
                    } else {
                        whjgU = ((k5) whjgU2.ezDzCv6()).whjgU();
                    }
                    String encodeToString = Base64.encodeToString(whjgU, 11);
                    if (!booleanValue || z5Var == null) {
                        return encodeToString;
                    }
                    z5Var.f6rOkeW(i7 == i3 ? 1006 : i7 == i2 ? 1010 : 1004, -1, System.currentTimeMillis() - currentTimeMillis2222, str2, null);
                    return encodeToString;
                }
            } catch (Exception PoseTrack_e6) {
                String num = Integer.toString(7);
                if (!booleanValue || z5Var == null) {
                    return num;
                }
                z5Var.f6rOkeW(i7 == i3 ? 1007 : i7 == i2 ? 1011 : CalculatorProto.CalculatorGraphConfig.Node.EXTERNAL_INPUT_FIELD_NUMBER, -1, System.currentTimeMillis() - currentTimeMillis2222, str2, PoseTrack_e6);
                return num;
            }
        }
        return Integer.toString(5);
    }

    public final w6 QVd7WzeM(MotionEvent motionEvent) {
        Method ul9uLJUM = JDp16.ul9uLJUM("Jcq9U2mtFVanVe7guIv467FNLJrv5fSCoJDBA+m1ih0PmlNWGbWlNpgr0CfNhKXj", "lfTSaeHgGXcPM+R6RHTujE6IyLkRM6nPU3+Ji2AWDI4=");
        if (ul9uLJUM == null || motionEvent == null) {
            throw new p6();
        }
        try {
            return new w6((String) ul9uLJUM.invoke(null, motionEvent, this.efpUr));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new p6(e);
        }
    }

    @Override // defpackage.UI_a6
    public final String UgSSdblux(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return LyrUgTu(context, null, 1, null, null);
        }
        Analytics_xd5R7wH.UgSSdblux("The caller must not be called from the UI thread.");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.List] */
    public final void VqSO4Lt(v6 v6Var, p3 p3Var, View view, Activity activity, boolean Ads_z, Context context) {
        g5 g5Var;
        long j;
        long j2;
        long j3;
        MotionEvent motionEvent;
        ArrayList arrayList;
        if (v6Var.LyrUgTu) {
            synchronized (this) {
                try {
                    try {
                        w6 K9OlLG = K9OlLG(v6Var, this.ADIKda, this.efpUr);
                        Long l = K9OlLG.l844Z;
                        if (l != null) {
                            long longValue = l.longValue();
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).xBmcM(longValue);
                        }
                        Long l2 = K9OlLG.UgSSdblux;
                        if (l2 != null) {
                            long longValue2 = l2.longValue();
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).WAs82OgJ(longValue2);
                        }
                        Long l3 = K9OlLG.HFMOOd6dn;
                        if (l3 != null) {
                            long longValue3 = l3.longValue();
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).mGCpGuKJ(longValue3);
                        }
                        if (this.nccOKIk2y) {
                            Long l4 = K9OlLG.pCMOplmOO;
                            if (l4 != null) {
                                long longValue4 = l4.longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).j8bBm6Bc(longValue4);
                            }
                            Long l5 = K9OlLG.ADIKda;
                            if (l5 != null) {
                                long longValue5 = l5.longValue();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).Nz1TwXGk(longValue5);
                            }
                        }
                    } catch (p6 unused) {
                    }
                    c4 nccOKIk2y = d4.nccOKIk2y();
                    if (this.QVd7WzeM > 0) {
                        DisplayMetrics displayMetrics = this.efpUr;
                        if ((displayMetrics == null || displayMetrics.density == TimelineKeyframeEngine.ezDzCv6) ? false : true) {
                            long Je7HgT = Timeline_lEaEuxc.Je7HgT(this.qLct9R1Ik, displayMetrics);
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).DeqBrqJkz(Je7HgT);
                            long Je7HgT2 = Timeline_lEaEuxc.Je7HgT(this.LjzdkTaiR - this.O6GpiiET, this.efpUr);
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).nxY6Wnl(Je7HgT2);
                            long Je7HgT3 = Timeline_lEaEuxc.Je7HgT(this.kYyJL6z - this.v1apS, this.efpUr);
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).vnhhF08tq(Je7HgT3);
                            long Je7HgT4 = Timeline_lEaEuxc.Je7HgT(this.O6GpiiET, this.efpUr);
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).w1oFEcp8(Je7HgT4);
                            long Je7HgT5 = Timeline_lEaEuxc.Je7HgT(this.v1apS, this.efpUr);
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).UhKhm3qDn(Je7HgT5);
                            if (this.nccOKIk2y && (motionEvent = this.ADIKda) != null) {
                                long Je7HgT6 = Timeline_lEaEuxc.Je7HgT(((this.O6GpiiET - this.LjzdkTaiR) + motionEvent.getRawX()) - this.ADIKda.getX(), this.efpUr);
                                if (Je7HgT6 != 0) {
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).udFZ2CUi(Je7HgT6);
                                }
                                long Je7HgT7 = Timeline_lEaEuxc.Je7HgT(((this.v1apS - this.kYyJL6z) + this.ADIKda.getRawY()) - this.ADIKda.getY(), this.efpUr);
                                if (Je7HgT7 != 0) {
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).NypfFTf(Je7HgT7);
                                }
                            }
                        }
                    }
                    try {
                        w6 QVd7WzeM = QVd7WzeM(this.ADIKda);
                        Long l6 = QVd7WzeM.l844Z;
                        if (l6 != null) {
                            long longValue6 = l6.longValue();
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).efpUr(longValue6);
                        }
                        Long l7 = QVd7WzeM.UgSSdblux;
                        if (l7 != null) {
                            long longValue7 = l7.longValue();
                            nccOKIk2y.whjgU();
                            ((d4) nccOKIk2y.AAWjF6fH).wG8XtF(longValue7);
                        }
                        long longValue8 = QVd7WzeM.HFMOOd6dn.longValue();
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).Nz1TwXGk(longValue8);
                        if (this.nccOKIk2y) {
                            Long l8 = QVd7WzeM.ADIKda;
                            if (l8 != null) {
                                long longValue9 = l8.longValue();
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).YjE2wtb2(longValue9);
                            }
                            Long l9 = QVd7WzeM.pCMOplmOO;
                            if (l9 != null) {
                                long longValue10 = l9.longValue();
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).rDKpR1(longValue10);
                            }
                            Long l10 = QVd7WzeM.AAWjF6fH;
                            if (l10 != null) {
                                int i = l10.longValue() != 0 ? 2 : 1;
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).j8bBm6Bc(i);
                            }
                            long j4 = this.ETXmI;
                            if (j4 > 0) {
                                DisplayMetrics displayMetrics2 = this.efpUr;
                                Long valueOf = displayMetrics2 != null && (displayMetrics2.density > TimelineKeyframeEngine.ezDzCv6 ? 1 : (displayMetrics2.density == TimelineKeyframeEngine.ezDzCv6 ? 0 : -1)) != 0 ? Long.valueOf(Math.round(this.VqSO4Lt / j4)) : null;
                                if (valueOf != null) {
                                    long longValue11 = valueOf.longValue();
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).wDcZsq(longValue11);
                                } else {
                                    nccOKIk2y.whjgU();
                                    ((d4) nccOKIk2y.AAWjF6fH).JDp16();
                                }
                                long round = Math.round(this.K9OlLG / this.ETXmI);
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).lfEweIeJ(round);
                            }
                            Long l11 = QVd7WzeM.yzolvGg;
                            if (l11 != null) {
                                long longValue12 = l11.longValue();
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).BeCsUfuE(longValue12);
                            }
                            Long l12 = QVd7WzeM.LyrUgTu;
                            if (l12 != null) {
                                long longValue13 = l12.longValue();
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).IexGxNR(longValue13);
                            }
                            Long l13 = QVd7WzeM.wZgCypW;
                            if (l13 != null) {
                                int i2 = l13.longValue() != 0 ? 2 : 1;
                                nccOKIk2y.whjgU();
                                ((d4) nccOKIk2y.AAWjF6fH).jFnKp(i2);
                            }
                        }
                    } catch (p6 unused2) {
                    }
                    long j5 = this.wZgCypW;
                    if (j5 > 0) {
                        nccOKIk2y.whjgU();
                        ((d4) nccOKIk2y.AAWjF6fH).HyZdy(j5);
                    }
                    d4 d4Var = (d4) nccOKIk2y.ezDzCv6();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).VIhQS3(d4Var);
                    long j6 = this.QVd7WzeM;
                    if (j6 > 0) {
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).jFnKp(j6);
                    }
                    long j7 = this.ETXmI;
                    if (j7 > 0) {
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).BeCsUfuE(j7);
                    }
                    long j8 = this.yzolvGg;
                    if (j8 > 0) {
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).IexGxNR(j8);
                    }
                    long j9 = this.LyrUgTu;
                    if (j9 > 0) {
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).HyZdy(j9);
                    }
                    try {
                        LinkedList linkedList = this.AAWjF6fH;
                        int size = linkedList.size() - 1;
                        if (size > 0) {
                            p3Var.whjgU();
                            ((g4) p3Var.AAWjF6fH).vm8bbaTX();
                            for (int i3 = 0; i3 < size; i3++) {
                                w6 K9OlLG2 = K9OlLG(JDp16, (MotionEvent) linkedList.get(i3), this.efpUr);
                                c4 nccOKIk2y2 = d4.nccOKIk2y();
                                long longValue14 = K9OlLG2.l844Z.longValue();
                                nccOKIk2y2.whjgU();
                                ((d4) nccOKIk2y2.AAWjF6fH).efpUr(longValue14);
                                long longValue15 = K9OlLG2.UgSSdblux.longValue();
                                nccOKIk2y2.whjgU();
                                ((d4) nccOKIk2y2.AAWjF6fH).wG8XtF(longValue15);
                                d4 d4Var2 = (d4) nccOKIk2y2.ezDzCv6();
                                p3Var.whjgU();
                                ((g4) p3Var.AAWjF6fH).Je7HgT(d4Var2);
                            }
                        }
                    } catch (p6 unused3) {
                        p3Var.whjgU();
                        ((g4) p3Var.AAWjF6fH).vm8bbaTX();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList = arrayList2;
            if (v6Var.whjgU != null) {
                int l844Z = v6Var.l844Z();
                qc qcVar = PoseTrack_tc.d15MIt;
                g5 g5Var2 = g5.l844Z;
                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    arrayList2.add(new h7(v6Var, p3Var, l844Z, context, (l3) this.YjE2wtb2.ETXmI, jFnKp));
                    arrayList2.add(new g7(v6Var, p3Var, l844Z, context));
                    arrayList2.add(new UI_f7(v6Var, p3Var, l844Z, context));
                    arrayList2.add(new i7(v6Var, p3Var, l844Z, 4));
                    e7 e7Var = IexGxNR;
                    if (e7Var != null) {
                        if (e7Var.ul9uLJUM) {
                            g5Var = g5Var2;
                            j3 = e7Var.whjgU - e7Var.f6rOkeW;
                        } else {
                            g5Var = g5Var2;
                            j3 = -1;
                        }
                        long j10 = e7Var.ezDzCv6;
                        e7Var.ezDzCv6 = -1L;
                        j2 = j3;
                        j = j10;
                    } else {
                        g5Var = g5Var2;
                        j = -1;
                        j2 = -1;
                    }
                    arrayList2.add(new l7(v6Var, p3Var, l844Z, Nz1TwXGk, j2, j));
                    arrayList2.add(new i7(v6Var, p3Var, l844Z, 11));
                } else {
                    g5Var = g5Var2;
                }
                arrayList2.add(new Billing_n5(v6Var, 1, p3Var));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 3));
                arrayList2.add(new j7(v6Var, p3Var, j8bBm6Bc, l844Z));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 0));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 9));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 10));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 2));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 7));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 13));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 6));
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 12));
                arrayList2.add(new UI_k7(v6Var, p3Var, l844Z, new Throwable().getStackTrace()));
                arrayList2.add(new UI_k7(v6Var, p3Var, l844Z, view));
                arrayList2.add(new m7(v6Var, p3Var, l844Z));
                g5 g5Var3 = g5Var;
                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.aiTr9M)).booleanValue()) {
                    arrayList2.add(new UI_f7(v6Var, p3Var, l844Z, view, activity));
                }
                arrayList2.add(new i7(v6Var, p3Var, l844Z, 5));
                if (Ads_z) {
                    arrayList = arrayList2;
                    if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.TPBS1O)).booleanValue()) {
                        arrayList2.add(new UI_n7(v6Var, p3Var, l844Z, this.wDcZsq));
                        arrayList = arrayList2;
                    }
                } else {
                    arrayList2.add(new UI_k7(v6Var, p3Var, l844Z, BeCsUfuE));
                    arrayList2.add(new UI_k7(v6Var, p3Var, l844Z, this.wG8XtF));
                    arrayList = arrayList2;
                }
            }
        } else {
            p3Var.HFMOOd6dn(16384L);
            arrayList = Arrays.asList(new Billing_n5(v6Var, 1, p3Var));
        }
        qLct9R1Ik(arrayList);
    }

    @Override // defpackage.UI_a6
    public final String ezDzCv6(Context context, String str, View view, Activity activity) {
        return LyrUgTu(context, str, 3, view, activity);
    }

    @Override // defpackage.UI_a6
    public final synchronized void f6rOkeW(int i, int i2, int i3) {
        try {
            if (this.ADIKda != null) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.FDUUqOx)).booleanValue()) {
                    yzolvGg();
                } else {
                    this.ADIKda.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.efpUr;
            if (displayMetrics != null) {
                float f = displayMetrics.density;
                this.ADIKda = MotionEvent.obtain(0L, i3, 1, i * f, i2 * f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, 0);
            } else {
                this.ADIKda = null;
            }
            this.nccOKIk2y = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.UI_a6
    public final void l844Z(StackTraceElement[] stackTraceElementArr) {
        Ads_rg0 rg0Var;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.LhNpRwR)).booleanValue() || (rg0Var = this.wG8XtF) == null) {
            return;
        }
        rg0Var.AAWjF6fH = new ArrayList(Arrays.asList(stackTraceElementArr));
    }

    @Override // defpackage.UI_a6
    public final String pCMOplmOO(Context context, String str, View view) {
        return LyrUgTu(context, str, 3, view, null);
    }

    @Override // defpackage.UI_a6
    public final String ul9uLJUM(Context context) {
        return "19";
    }

    @Override // defpackage.UI_a6
    public final synchronized void whjgU(MotionEvent motionEvent) {
        Long l;
        try {
            if (this.u7AVZt5) {
                yzolvGg();
                this.u7AVZt5 = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.qLct9R1Ik = 0.0d;
                this.rj2oTU = motionEvent.getRawX();
                this.rGxYDgGQl = motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = motionEvent.getRawX();
                double rawY = motionEvent.getRawY();
                double d = rawX - this.rj2oTU;
                double d2 = rawY - this.rGxYDgGQl;
                this.qLct9R1Ik += Math.sqrt((d2 * d2) + (d * d));
                this.rj2oTU = rawX;
                this.rGxYDgGQl = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 == 1) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        this.ADIKda = obtain;
                        LinkedList linkedList = this.AAWjF6fH;
                        linkedList.add(obtain);
                        if (linkedList.size() > 6) {
                            ((MotionEvent) linkedList.remove()).recycle();
                        }
                        this.yzolvGg++;
                        this.wZgCypW = ETXmI(new Throwable().getStackTrace());
                    } else if (action2 == 2) {
                        this.ETXmI += motionEvent.getHistorySize() + 1;
                        w6 QVd7WzeM = QVd7WzeM(motionEvent);
                        Long l2 = QVd7WzeM.pCMOplmOO;
                        if (l2 != null && QVd7WzeM.QVd7WzeM != null) {
                            this.K9OlLG = l2.longValue() + QVd7WzeM.QVd7WzeM.longValue() + this.K9OlLG;
                        }
                        if (this.efpUr != null && (l = QVd7WzeM.ADIKda) != null && QVd7WzeM.ETXmI != null) {
                            this.VqSO4Lt = l.longValue() + QVd7WzeM.ETXmI.longValue() + this.VqSO4Lt;
                        }
                    } else if (action2 == 3) {
                        this.LyrUgTu++;
                    }
                } catch (p6 unused) {
                }
            } else {
                this.O6GpiiET = motionEvent.getX();
                this.v1apS = motionEvent.getY();
                this.LjzdkTaiR = motionEvent.getRawX();
                this.kYyJL6z = motionEvent.getRawY();
                this.QVd7WzeM++;
            }
            this.nccOKIk2y = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void yzolvGg() {
        this.wZgCypW = 0L;
        this.QVd7WzeM = 0L;
        this.ETXmI = 0L;
        this.yzolvGg = 0L;
        this.LyrUgTu = 0L;
        this.K9OlLG = 0L;
        this.VqSO4Lt = 0L;
        LinkedList linkedList = this.AAWjF6fH;
        if (linkedList.isEmpty()) {
            MotionEvent motionEvent = this.ADIKda;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        }
        this.ADIKda = null;
    }
}
