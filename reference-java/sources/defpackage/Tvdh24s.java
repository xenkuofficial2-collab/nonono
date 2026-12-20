package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class Tvdh24s {
    public static final Object ezDzCv6;
    public static final aTQs3 f6rOkeW = new aTQs3(16);
    public static final ZFJHZ41h ul9uLJUM;
    public static final ThreadPoolExecutor whjgU;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new fTo5hQ(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        whjgU = threadPoolExecutor;
        ezDzCv6 = new Object();
        ul9uLJUM = new ZFJHZ41h(0);
    }

    public static String f6rOkeW(List list, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((XuDD69K2) list.get(i2)).l844Z);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #1 {all -> 0x00b5, all -> 0x0074, all -> 0x00a6, NameNotFoundException -> 0x00ab, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0018, B:11:0x001c, B:16:0x004e, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:26:0x0070, B:28:0x0091, B:31:0x009d, B:36:0x0075, B:37:0x0078, B:38:0x0079, B:41:0x008c, B:44:0x00a7, B:45:0x00aa, B:47:0x002b, B:49:0x0033, B:52:0x0037, B:54:0x003b, B:56:0x0046, B:65:0x00ab, B:25:0x006a, B:40:0x0086), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[Catch: all -> 0x00b5, TRY_ENTER, TryCatch #1 {all -> 0x00b5, all -> 0x0074, all -> 0x00a6, NameNotFoundException -> 0x00ab, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0018, B:11:0x001c, B:16:0x004e, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:26:0x0070, B:28:0x0091, B:31:0x009d, B:36:0x0075, B:37:0x0078, B:38:0x0079, B:41:0x008c, B:44:0x00a7, B:45:0x00aa, B:47:0x002b, B:49:0x0033, B:52:0x0037, B:54:0x003b, B:56:0x0046, B:65:0x00ab, B:25:0x006a, B:40:0x0086), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #1 {all -> 0x00b5, all -> 0x0074, all -> 0x00a6, NameNotFoundException -> 0x00ab, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0018, B:11:0x001c, B:16:0x004e, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:26:0x0070, B:28:0x0091, B:31:0x009d, B:36:0x0075, B:37:0x0078, B:38:0x0079, B:41:0x008c, B:44:0x00a7, B:45:0x00aa, B:47:0x002b, B:49:0x0033, B:52:0x0037, B:54:0x003b, B:56:0x0046, B:65:0x00ab, B:25:0x006a, B:40:0x0086), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d A[Catch: all -> 0x00b5, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00b5, all -> 0x0074, all -> 0x00a6, NameNotFoundException -> 0x00ab, blocks: (B:3:0x0007, B:5:0x000f, B:10:0x0018, B:11:0x001c, B:16:0x004e, B:19:0x0057, B:21:0x005d, B:23:0x0063, B:26:0x0070, B:28:0x0091, B:31:0x009d, B:36:0x0075, B:37:0x0078, B:38:0x0079, B:41:0x008c, B:44:0x00a7, B:45:0x00aa, B:47:0x002b, B:49:0x0033, B:52:0x0037, B:54:0x003b, B:56:0x0046, B:65:0x00ab, B:25:0x006a, B:40:0x0086), top: B:2:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BSw04AUW7 whjgU(String str, Context context, List list, int i) {
        Typeface typeface;
        int i2;
        Typeface ETXmI;
        aTQs3 atqs3 = f6rOkeW;
        PoseTrack_fr1.ezDzCv6("getFontSync");
        try {
            typeface = (Typeface) atqs3.f6rOkeW(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return new BSw04AUW7(-1);
        } catch (Throwable th) {
            throw th;
        } finally {
        }
        if (typeface != null) {
            return new BSw04AUW7(typeface);
        }
        Q87EWmj f6rOkeW2 = aHZwOolX.f6rOkeW(context, list);
        List list2 = f6rOkeW2.whjgU;
        int i3 = f6rOkeW2.f6rOkeW;
        if (i3 != 0) {
            if (i3 == 1) {
                i2 = -2;
                if (i2 == 0) {
                    return new BSw04AUW7(i2);
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    EOUJD[] eoujdArr = (EOUJD[]) list2.get(0);
                    BitmapEffectRenderer_Merged bfODZc = cog5hp36.f6rOkeW;
                    PoseTrack_fr1.ezDzCv6("TypefaceCompat.createFromFontInfo");
                    ETXmI = cog5hp36.f6rOkeW.ETXmI(context, eoujdArr, i);
                    Trace.endSection();
                    if (ETXmI != null) {
                        return new BSw04AUW7(-3);
                    }
                    atqs3.whjgU(str, ETXmI);
                    return new BSw04AUW7(ETXmI);
                }
                BitmapEffectRenderer_Merged bfODZc2 = cog5hp36.f6rOkeW;
                PoseTrack_fr1.ezDzCv6("TypefaceCompat.createFromFontInfoWithFallback");
                ETXmI = cog5hp36.f6rOkeW.yzolvGg(context, list2, i);
                Trace.endSection();
                if (ETXmI != null) {
                }
            }
            i2 = -3;
            if (i2 == 0) {
            }
        } else {
            EOUJD[] eoujdArr2 = (EOUJD[]) list2.get(0);
            if (eoujdArr2 != null && eoujdArr2.length != 0) {
                int length = eoujdArr2.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        i2 = 0;
                        break;
                    }
                    int i5 = eoujdArr2[i4].l844Z;
                    if (i5 == 0) {
                        i4++;
                    } else if (i5 >= 0) {
                        i2 = i5;
                    }
                }
                if (i2 == 0) {
                }
            }
            i2 = 1;
            if (i2 == 0) {
            }
        }
    }
}
