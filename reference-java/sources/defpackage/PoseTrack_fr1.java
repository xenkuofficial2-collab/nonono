package defpackage;

import android.content.Context;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.StrictMode;
import android.os.Trace;
import androidx.compose.foundation.ScrollingLayoutElement;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class PoseTrack_fr1 {
    public static PKZt48 UgSSdblux;
    public static PKZt48 ezDzCv6;
    public static Method l844Z;
    public static long ul9uLJUM;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public PoseTrack_fr1(String str, int i) {
        this.f6rOkeW = i;
        switch (i) {
            case 1:
                this.whjgU = Logger.getLogger(str);
                break;
            default:
                this.whjgU = str;
                break;
        }
    }

    public static MediaCodec_khwFzL AAWjF6fH(String str) {
        Object obj;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(str);
                int i = 0;
                Iterator it = EffectDef_p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount()).iterator();
                while (true) {
                    if (!((vga4y9f) it).QVd7WzeM) {
                        obj = null;
                        break;
                    }
                    obj = ((vga4y9f) it).next();
                    String string = mediaExtractor.getTrackFormat(((Number) obj).intValue()).getString("mime");
                    if (string != null && string.startsWith("video/")) {
                        break;
                    }
                }
                Integer num = (Integer) obj;
                if (num == null) {
                    try {
                        mediaExtractor.release();
                    } catch (Throwable unused) {
                    }
                    return null;
                }
                mediaExtractor.selectTrack(num.intValue());
                long[] jArr = new long[1024];
                long[] jArr2 = new long[64];
                int i2 = 0;
                while (true) {
                    long sampleTime = mediaExtractor.getSampleTime();
                    if (sampleTime < 0) {
                        break;
                    }
                    if (i == jArr.length) {
                        jArr = Arrays.copyOf(jArr, i * 2);
                    }
                    int i3 = i + 1;
                    jArr[i] = sampleTime;
                    if ((mediaExtractor.getSampleFlags() & 1) != 0) {
                        if (i2 == jArr2.length) {
                            jArr2 = Arrays.copyOf(jArr2, i2 * 2);
                        }
                        jArr2[i2] = sampleTime;
                        i2++;
                    }
                    if (!mediaExtractor.advance()) {
                        i = i3;
                        break;
                    }
                    i = i3;
                }
                MediaCodec_khwFzL LjzdkTaiR = Graphics_eUIIUBuip.LjzdkTaiR(Arrays.copyOf(jArr, i), Arrays.copyOf(jArr2, i2));
                try {
                    mediaExtractor.release();
                } catch (Throwable unused2) {
                }
                return LjzdkTaiR;
            } catch (Throwable unused3) {
                return null;
            }
        } catch (Exception unused4) {
            mediaExtractor.release();
            return null;
        } catch (Throwable th) {
            try {
                mediaExtractor.release();
            } catch (Throwable unused5) {
            }
            throw th;
        }
    }

    public static double[] ADIKda(float f, float f2, float f3) {
        double radians = Math.toRadians(f) * 0.5d;
        double radians2 = Math.toRadians(f2) * 0.5d;
        double radians3 = Math.toRadians(f3) * 0.5d;
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double cos2 = Math.cos(radians2);
        double sin2 = Math.sin(radians2);
        double cos3 = Math.cos(radians3);
        double sin3 = Math.sin(radians3);
        double d = cos3 * cos2;
        double d2 = sin3 * sin2;
        double d3 = cos3 * sin2;
        double d4 = sin3 * cos2;
        return new double[]{(d2 * sin) + (d * cos), (d * sin) - (d2 * cos), (d4 * sin) + (d3 * cos), (d4 * cos) - (d3 * sin)};
    }

    public static o81 BeCsUfuE(n71 n71Var, Executor executor) {
        o81 o81Var = new o81();
        o81Var.K9OlLG = new n81(o81Var, n71Var);
        executor.execute(o81Var);
        return o81Var;
    }

    public static h2YQEP DeqBrqJkz(h2YQEP h2yqep, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (h2yqep.isDone()) {
            return h2yqep;
        }
        m81 m81Var = new m81();
        m81Var.K9OlLG = h2yqep;
        Net_rs0 rs0Var = new Net_rs0();
        rs0Var.AAWjF6fH = m81Var;
        m81Var.VqSO4Lt = scheduledExecutorService.schedule(rs0Var, j, timeUnit);
        h2yqep.l844Z(rs0Var, t71.ADIKda);
        return m81Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    public static float[] ETXmI(float f, float f2, float f3, float f4, float f5, float f6, float UI_f7) {
        int i;
        ?? r18;
        int i2 = 0;
        boolean Ads_z = true;
        boolean z2 = f == f4;
        boolean z3 = f2 == f5;
        boolean Ads_z4 = f3 == f6;
        if (z2 && z3 && Ads_z4) {
            return new float[]{f, f2, f3};
        }
        if (!z2 && z3 && Ads_z4) {
            return new float[]{LyrUgTu(f, f4, UI_f7), f2, f3};
        }
        if (z2 && !z3 && Ads_z4) {
            return new float[]{f, LyrUgTu(f2, f5, UI_f7), f3};
        }
        if (z2 && z3 && !Ads_z4) {
            return new float[]{f, f2, LyrUgTu(f3, f6, UI_f7)};
        }
        if (UI_f7 == TimelineKeyframeEngine.ezDzCv6) {
            return new float[]{f, f2, f3};
        }
        if (UI_f7 == 1.0f) {
            return new float[]{f4, f5, f6};
        }
        double[] ADIKda = ADIKda(f, f2, f3);
        double[] ADIKda2 = ADIKda(f4, f5, f6);
        double d = (ADIKda[3] * ADIKda2[3]) + (ADIKda[2] * ADIKda2[2]) + (ADIKda[1] * ADIKda2[1]) + (ADIKda[0] * ADIKda2[0]);
        if (d < 0.0d) {
            for (int i3 = 0; i3 < 4; i3++) {
                ADIKda2[i3] = -ADIKda2[i3];
            }
            d = -d;
        }
        double[] dArr = new double[4];
        if (d > 0.9999995d) {
            int i4 = 0;
            while (i4 < 4) {
                double d2 = ADIKda[i4];
                dArr[i4] = ((ADIKda2[i4] - d2) * UI_f7) + d2;
                i4++;
                i2 = i2;
                Ads_z = Ads_z;
            }
            i = i2;
            r18 = Ads_z;
        } else {
            i = 0;
            r18 = 1;
            double acos = Math.acos(d);
            double sin = Math.sin(acos);
            double d3 = UI_f7;
            double sin2 = Math.sin((1.0d - d3) * acos) / sin;
            double sin3 = Math.sin(d3 * acos) / sin;
            for (int i5 = 0; i5 < 4; i5++) {
                dArr[i5] = (ADIKda2[i5] * sin3) + (ADIKda[i5] * sin2);
            }
        }
        double d4 = dArr[i];
        double d5 = dArr[r18];
        double d6 = (d5 * d5) + (d4 * d4);
        double d7 = dArr[2];
        double d8 = (d7 * d7) + d6;
        double Ads_d9 = dArr[3];
        double sqrt = Math.sqrt((Ads_d9 * Ads_d9) + d8);
        for (int i6 = i; i6 < 4; i6++) {
            dArr[i6] = dArr[i6] / sqrt;
        }
        double Graphics_d10 = dArr[i];
        double UI_d11 = dArr[r18];
        double d12 = dArr[2];
        double d13 = dArr[3];
        double d14 = d12 * d12;
        double d15 = d13 * d13;
        double d16 = UI_d11 * d12;
        double d17 = Graphics_d10 * d13;
        double d18 = (d16 - d17) * 2.0d;
        double d19 = UI_d11 * d13;
        double d20 = Graphics_d10 * d12;
        double d21 = (d16 + d17) * 2.0d;
        double UI_d22 = UI_d11 * UI_d11;
        double d23 = d12 * d13;
        double d24 = Graphics_d10 * UI_d11;
        double d25 = (d23 - d24) * 2.0d;
        double d26 = (d23 + d24) * 2.0d;
        double[] dArr2 = new double[9];
        dArr2[i] = 1.0d - ((d14 + d15) * 2.0d);
        dArr2[r18] = d18;
        dArr2[2] = (d19 + d20) * 2.0d;
        dArr2[3] = d21;
        dArr2[4] = 1.0d - ((UI_d22 + d15) * 2.0d);
        dArr2[5] = d25;
        dArr2[6] = (d19 - d20) * 2.0d;
        dArr2[7] = d26;
        dArr2[8] = 1.0d - ((UI_d22 + d14) * 2.0d);
        return PoseTrack_ATPsxy9L.VqSO4Lt(dArr2);
    }

    public static Object EdgpIq(pq pqVar) {
        try {
            return Graphics_ucfY3hUbt.JDp16(pqVar);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new GHYEctFv((Error) e.getCause());
            }
            throw new FVZOGnye(13, e.getCause());
        }
    }

    public static boolean HFMOOd6dn() {
        if (Build.VERSION.SDK_INT >= 29) {
            return QebejtG.f6rOkeW();
        }
        try {
            if (l844Z == null) {
                ul9uLJUM = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                l844Z = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) l844Z.invoke(null, Long.valueOf(ul9uLJUM))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            MLInfer_w0AmcI.wZgCypW(cause);
            return false;
        }
    }

    public static q61 HyZdy(h2YQEP h2yqep, Class cls, o71 o71Var, Executor executor) {
        int i = s61.rj2oTU;
        q61 q61Var = new q61(h2yqep, cls, o71Var);
        h2yqep.l844Z(q61Var, EffectDef_bapWYK.LjzdkTaiR(executor, q61Var));
        return q61Var;
    }

    public static o81 IexGxNR(Callable callable, Executor executor) {
        o81 o81Var = new o81(callable);
        executor.execute(o81Var);
        return o81Var;
    }

    public static xxxBs8 K9OlLG(xxxBs8 xxxbs8, i54hsDt i54hsdt) {
        return yzolvGg(xxxbs8, i54hsdt, true);
    }

    public static void LjzdkTaiR(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeStringList(list);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static float LyrUgTu(float f, float f2, float f3) {
        float f4 = (f2 - f) % 360.0f;
        if (f4 > 180.0f) {
            f4 -= 360.0f;
        } else if (f4 < -180.0f) {
            f4 += 360.0f;
        }
        return (f4 * f3) + f;
    }

    public static GLRender_NOXDWhz NypfFTf(Iterable iterable) {
        d41 d41Var = h41.AAWjF6fH;
        iterable.getClass();
        h41 O6GpiiET = h41.O6GpiiET((Collection) iterable);
        GLRender_NOXDWhz nOXDWhz = new GLRender_NOXDWhz();
        nOXDWhz.ADIKda = true;
        nOXDWhz.AAWjF6fH = O6GpiiET;
        return nOXDWhz;
    }

    public static void Nz1TwXGk(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static void O6GpiiET(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeString(str);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static final i54hsDt QVd7WzeM(PoseTrack_A9wpCYS a9wpCYS) {
        Object[] objArr = new Object[0];
        boolean l844Z2 = a9wpCYS.l844Z(0);
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (l844Z2 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new t8uXYFVy(15);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        return (i54hsDt) MediaCodec_L8WylxF6.VqSO4Lt(objArr, i54hsDt.ADIKda, (OeH2scV0n) NypfFTf, a9wpCYS, 0);
    }

    public static final Zmx3Uz2p UgSSdblux(TYxuuP tYxuuP, int i) {
        Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
        long j = tYxuuP.whjgU;
        return zmx3Uz2p.subSequence(Math.max(0, daAp3zg.UgSSdblux(j) - i), daAp3zg.UgSSdblux(j));
    }

    public static Object UhKhm3qDn(Future future) {
        if (future.isDone()) {
            return Graphics_ucfY3hUbt.JDp16(future);
        }
        Analytics_xd5R7wH.UgSSdblux(PoseTrack_uoUWWh.LjzdkTaiR("Future was expected to be done: %s", future));
        return null;
    }

    public static void VqSO4Lt(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeBundle(bundle);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static c81 YjE2wtb2(Object obj) {
        return obj == null ? c81.AAWjF6fH : new c81(obj);
    }

    public static VOwvWeb efpUr(VOwvWeb vOwvWeb, String[] strArr, Map map) {
        int length;
        int i = 0;
        if (vOwvWeb == null) {
            if (strArr == null) {
                return null;
            }
            int length2 = strArr.length;
            if (length2 == 1) {
                return (VOwvWeb) map.get(strArr[0]);
            }
            if (length2 > 1) {
                VOwvWeb vOwvWeb2 = new VOwvWeb();
                while (i < length2) {
                    vOwvWeb2.ul9uLJUM((VOwvWeb) map.get(strArr[i]));
                    i++;
                }
                return vOwvWeb2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                vOwvWeb.ul9uLJUM((VOwvWeb) map.get(strArr[0]));
                return vOwvWeb;
            }
            if (strArr != null && (length = strArr.length) > 1) {
                while (i < length) {
                    vOwvWeb.ul9uLJUM((VOwvWeb) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return vOwvWeb;
    }

    public static void ezDzCv6(String str) {
        if (str.length() > 127) {
            str = str.substring(0, Token.WITH);
        }
        Trace.beginSection(str);
    }

    public static int f6rOkeW(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static b81 j8bBm6Bc(Throwable th) {
        th.getClass();
        b81 b81Var = new b81();
        b81Var.ul9uLJUM(th);
        return b81Var;
    }

    public static r61 jFnKp(h2YQEP h2yqep, Class cls, h21 h21Var, Executor executor) {
        int i = s61.rj2oTU;
        r61 r61Var = new r61(h2yqep, cls, h21Var);
        h2yqep.l844Z(r61Var, EffectDef_bapWYK.LjzdkTaiR(executor, r61Var));
        return r61Var;
    }

    public static void kYyJL6z(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static final Zmx3Uz2p l844Z(TYxuuP tYxuuP, int i) {
        Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
        long j = tYxuuP.whjgU;
        return zmx3Uz2p.subSequence(daAp3zg.l844Z(j), Math.min(daAp3zg.l844Z(j) + i, tYxuuP.f6rOkeW.AAWjF6fH.length()));
    }

    public static PoseTrack_fr1 lfEweIeJ(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new PoseTrack_fr1(cls.getSimpleName(), 0) : new PoseTrack_fr1(cls.getSimpleName(), 1);
    }

    public static Object nccOKIk2y(Context context, Callable callable) {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return callable.call();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th) {
            s90.l844Z();
            bn.HFMOOd6dn(context).AAWjF6fH("StrictModeUtil.runWithLaxStrictMode", th);
            return null;
        }
    }

    public static g71 nxY6Wnl(h2YQEP h2yqep, o71 o71Var, Executor executor) {
        int i = i71.qLct9R1Ik;
        g71 g71Var = new g71(h2yqep, o71Var);
        h2yqep.l844Z(g71Var, EffectDef_bapWYK.LjzdkTaiR(executor, g71Var));
        return g71Var;
    }

    public static boolean pCMOplmOO(byte Ads_b) {
        return Ads_b > -65;
    }

    public static void qLct9R1Ik(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeByteArray(bArr);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static int rDKpR1(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void rGxYDgGQl(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static void rj2oTU(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeStrongBinder(iBinder);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static void u7AVZt5(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static p71 udFZ2CUi(ArrayList arrayList) {
        return new p71(h41.O6GpiiET(arrayList), true);
    }

    public static final Zmx3Uz2p ul9uLJUM(TYxuuP tYxuuP) {
        Zmx3Uz2p zmx3Uz2p = tYxuuP.f6rOkeW;
        long j = tYxuuP.whjgU;
        zmx3Uz2p.getClass();
        return zmx3Uz2p.subSequence(daAp3zg.UgSSdblux(j), daAp3zg.l844Z(j));
    }

    public static void v1apS(Parcel parcel, int i, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int rDKpR1 = rDKpR1(parcel, i);
        parcel.writeStringArray(strArr);
        Nz1TwXGk(parcel, rDKpR1);
    }

    public static h71 vnhhF08tq(h2YQEP h2yqep, h21 h21Var, Executor executor) {
        int i = i71.qLct9R1Ik;
        h71 h71Var = new h71(h2yqep, h21Var);
        h2yqep.l844Z(h71Var, EffectDef_bapWYK.LjzdkTaiR(executor, h71Var));
        return h71Var;
    }

    public static h2YQEP w1oFEcp8(h2YQEP h2yqep) {
        if (h2yqep.isDone()) {
            return h2yqep;
        }
        a81 a81Var = new a81();
        a81Var.K9OlLG = h2yqep;
        h2yqep.l844Z(a81Var, t71.ADIKda);
        return a81Var;
    }

    public static void wDcZsq(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static g4 wG8XtF(Context context, String str, String str2) {
        g4 g4Var;
        try {
            g4Var = (g4) ((LinkedBlockingQueue) new Graphics_VfGLH9F(context, str, str2).yzolvGg).poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            g4Var = null;
        }
        return g4Var == null ? Graphics_VfGLH9F.v1apS() : g4Var;
    }

    public static m9fuUr wZgCypW(m9fuUr m9fuur, m9fuUr m9fuur2, float f) {
        m9fuur.getClass();
        m9fuur2.getClass();
        float[] ETXmI = ETXmI(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, m9fuur2.AAWjF6fH, m9fuur2.QVd7WzeM, m9fuur2.l844Z, f);
        float f2 = m9fuur.f6rOkeW;
        float whjgU = v9PYFr2V.whjgU(m9fuur2.f6rOkeW, f2, f, f2);
        float f3 = m9fuur.whjgU;
        float whjgU2 = v9PYFr2V.whjgU(m9fuur2.whjgU, f3, f, f3);
        float f4 = m9fuur.ezDzCv6;
        float whjgU3 = v9PYFr2V.whjgU(m9fuur2.ezDzCv6, f4, f, f4);
        float f5 = m9fuur.ul9uLJUM;
        float whjgU4 = v9PYFr2V.whjgU(m9fuur2.ul9uLJUM, f5, f, f5);
        float f6 = ETXmI[2];
        float UI_f7 = m9fuur.UgSSdblux;
        float whjgU5 = v9PYFr2V.whjgU(m9fuur2.UgSSdblux, UI_f7, f, UI_f7);
        float f8 = m9fuur.HFMOOd6dn;
        float whjgU6 = v9PYFr2V.whjgU(m9fuur2.HFMOOd6dn, f8, f, f8);
        float Ads_f9 = m9fuur.pCMOplmOO;
        float whjgU7 = v9PYFr2V.whjgU(m9fuur2.pCMOplmOO, Ads_f9, f, Ads_f9);
        float f10 = m9fuur.ADIKda;
        return new m9fuUr(whjgU, whjgU2, whjgU3, whjgU4, f6, whjgU5, whjgU6, whjgU7, v9PYFr2V.whjgU(m9fuur2.ADIKda, f10, f, f10), ETXmI[0], ETXmI[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x03dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ib3rYY whjgU(ib3rYY ib3ryy, long j) {
        Iterator it;
        int i;
        int i2;
        boolean Ads_z;
        double d;
        Iterator it2;
        double d2;
        Iterator it3;
        int i3;
        double d3;
        ib3rYY ib3ryy2 = ib3ryy;
        List list = ib3ryy2.ADIKda;
        if (list == null || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (((q6SFg92) it4.next()).ezDzCv6) {
                    ArrayList Dvw0y = BVWVeKmIb.Dvw0y(ib3ryy2.pCMOplmOO);
                    Iterator it5 = list.iterator();
                    int i4 = 0;
                    boolean z2 = false;
                    while (it5.hasNext()) {
                        q6SFg92 q6sfg92 = (q6SFg92) it5.next();
                        boolean z3 = q6sfg92.ezDzCv6;
                        List list2 = q6sfg92.ul9uLJUM;
                        if (z3) {
                            if (q6sfg92.QVd7WzeM) {
                                List bZnQgG = BVWVeKmIb.bZnQgG(list2);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : bZnQgG) {
                                    String str = (String) obj;
                                    if (!Dvw0y.isEmpty()) {
                                        int size = Dvw0y.size();
                                        int i5 = i4;
                                        while (true) {
                                            if (i5 < size) {
                                                Object obj2 = Dvw0y.get(i5);
                                                i5++;
                                                if (((u6rhnCywH) obj2).f6rOkeW.equals(str)) {
                                                    arrayList.add(obj);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (arrayList.size() >= 2) {
                                    int size2 = Dvw0y.size();
                                    int i6 = i4;
                                    int i7 = i6;
                                    while (true) {
                                        if (i7 >= size2) {
                                            i6 = -1;
                                            break;
                                        }
                                        Object obj3 = Dvw0y.get(i7);
                                        i7++;
                                        if (((u6rhnCywH) obj3).f6rOkeW.equals(arrayList.get(i4))) {
                                            break;
                                        }
                                        i6++;
                                    }
                                    if (((u6rhnCywH) Dvw0y.get(i6)).ezDzCv6 == Djsh1Uwy.MOVE) {
                                        Dvw0y.set(i6, u6rhnCywH.f6rOkeW((u6rhnCywH) Dvw0y.get(i6), null, null, Djsh1Uwy.STIFF, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 1019));
                                        z2 = true;
                                    }
                                }
                            }
                            double d4 = 0.0d;
                            if (q6sfg92.ETXmI == vuVu21O4x.PHYSICS) {
                                i2 = i4;
                                Ads_z = z2;
                                double d5 = q6sfg92.K9OlLG;
                                d = Math.abs(d5) <= Double.MAX_VALUE ? EffectDef_p54LN8d.lfEweIeJ(d5, 0.0d, 1.0d) : 0.0d;
                            } else {
                                i2 = i4;
                                Ads_z = z2;
                                d = 1.0d;
                            }
                            if (d > 0.0d) {
                                int Ads_i8 = q6sfg92.AAWjF6fH;
                                List<String> bZnQgG2 = BVWVeKmIb.bZnQgG(list2);
                                i = i2;
                                ArrayList arrayList2 = new ArrayList();
                                for (String str2 : bZnQgG2) {
                                    int size3 = Dvw0y.size();
                                    double d6 = d4;
                                    int UI_i9 = i;
                                    int i10 = UI_i9;
                                    while (true) {
                                        if (UI_i9 >= size3) {
                                            i10 = -1;
                                            break;
                                        }
                                        Object obj4 = Dvw0y.get(UI_i9);
                                        UI_i9++;
                                        if (((u6rhnCywH) obj4).f6rOkeW.equals(str2)) {
                                            break;
                                        }
                                        i10++;
                                    }
                                    Integer valueOf = Integer.valueOf(i10);
                                    if (i10 < 0) {
                                        valueOf = null;
                                    }
                                    if (valueOf != null) {
                                        arrayList2.add(valueOf);
                                    }
                                    d4 = d6;
                                }
                                double d7 = d4;
                                if (arrayList2.size() >= 2) {
                                    double lfEweIeJ = ((EffectDef_p54LN8d.lfEweIeJ(q6sfg92.UgSSdblux, 0.0d, 90.0d) * 3.141592653589793d) / 180.0d) * d;
                                    if (lfEweIeJ != d7) {
                                        int size4 = arrayList2.size() - 1;
                                        double[] dArr = new double[arrayList2.size()];
                                        if (1 <= size4) {
                                            int i11 = 1;
                                            d2 = d7;
                                            while (true) {
                                                u6rhnCywH u6rhncywh = (u6rhnCywH) Dvw0y.get(((Number) arrayList2.get(i11 - 1)).intValue());
                                                u6rhnCywH u6rhncywh2 = (u6rhnCywH) Dvw0y.get(((Number) arrayList2.get(i11)).intValue());
                                                it2 = it5;
                                                d2 += Math.hypot(u6rhncywh2.ul9uLJUM - u6rhncywh.ul9uLJUM, u6rhncywh2.l844Z - u6rhncywh.l844Z);
                                                dArr[i11] = d2;
                                                if (i11 == size4) {
                                                    break;
                                                }
                                                i11++;
                                                it5 = it2;
                                            }
                                        } else {
                                            it2 = it5;
                                            d2 = d7;
                                        }
                                        if (1 <= size4) {
                                            int i12 = 1;
                                            while (true) {
                                                if (d2 > 1.0E-6d) {
                                                    d3 = dArr[i12] / d2;
                                                    it3 = it2;
                                                } else {
                                                    it3 = it2;
                                                    d3 = i12 / size4;
                                                }
                                                dArr[i12] = d3;
                                                if (i12 == size4) {
                                                    break;
                                                }
                                                i12++;
                                                it2 = it3;
                                            }
                                        } else {
                                            it3 = it2;
                                        }
                                        double d8 = j / 1000.0d;
                                        double lfEweIeJ2 = EffectDef_p54LN8d.lfEweIeJ(q6sfg92.l844Z, 0.0d, 5.0d);
                                        Iterator it6 = it3;
                                        double lfEweIeJ3 = EffectDef_p54LN8d.lfEweIeJ(q6sfg92.HFMOOd6dn, 0.0d, 2.0d);
                                        double lfEweIeJ4 = EffectDef_p54LN8d.lfEweIeJ(q6sfg92.pCMOplmOO, 0.5d, 4.0d);
                                        double lfEweIeJ5 = EffectDef_p54LN8d.lfEweIeJ(q6sfg92.ADIKda, 0.0d, 1.0d);
                                        double Ads_d9 = Ads_i8;
                                        double Graphics_d10 = 0.6180339887d * Ads_d9;
                                        double floor = (Graphics_d10 - Math.floor(Graphics_d10)) * 6.283185307179586d;
                                        double UI_d11 = (Ads_d9 * 0.7548776662d) + 0.31d;
                                        double floor2 = (UI_d11 - Math.floor(UI_d11)) * 6.283185307179586d;
                                        int size5 = arrayList2.size();
                                        double[] dArr2 = new double[size5];
                                        int i13 = i;
                                        while (i13 < size5) {
                                            double[] dArr3 = dArr2;
                                            int i14 = i13;
                                            dArr3[i14] = ((u6rhnCywH) Dvw0y.get(((Number) arrayList2.get(i13)).intValue())).UgSSdblux;
                                            i13 = i14 + 1;
                                            dArr2 = dArr3;
                                        }
                                        double[] dArr4 = dArr2;
                                        int size6 = arrayList2.size();
                                        double[] dArr5 = new double[size6];
                                        int i15 = i;
                                        while (i15 < size6) {
                                            double[] dArr6 = dArr5;
                                            dArr6[i15] = ((u6rhnCywH) Dvw0y.get(((Number) arrayList2.get(i15)).intValue())).HFMOOd6dn;
                                            i15++;
                                            size6 = size6;
                                            dArr5 = dArr6;
                                        }
                                        double[] dArr7 = dArr5;
                                        double d12 = dArr4[i];
                                        double d13 = dArr7[i];
                                        if (1 <= size4) {
                                            double d14 = d12;
                                            int i16 = 1;
                                            int i17 = i;
                                            double d15 = d7;
                                            double d16 = d13;
                                            while (true) {
                                                int i18 = i16 - 1;
                                                double d17 = dArr[i18];
                                                it = it6;
                                                double d18 = dArr[i16];
                                                double d19 = (d17 + d18) / 2.0d;
                                                i3 = i17;
                                                double d20 = 0.7d * lfEweIeJ5;
                                                d15 = x81uH1X.f6rOkeW(lfEweIeJ, Math.pow(d18, lfEweIeJ4) - Math.pow(dArr[i18], lfEweIeJ4), ((Math.sin(((((1.618d * lfEweIeJ2) * d8) - ((1.3d * lfEweIeJ3) * d19)) * 6.283185307179586d) + floor2) * d20) + Math.sin((((lfEweIeJ2 * d8) - (lfEweIeJ3 * d19)) * 6.283185307179586d) + floor)) / (d20 + 1.0d), d15);
                                                double d21 = dArr4[i16] - dArr4[i18];
                                                double UI_d22 = dArr7[i16] - dArr7[i18];
                                                double cos = Math.cos(d15);
                                                double sin = Math.sin(d15);
                                                double d23 = lfEweIeJ4;
                                                double nccOKIk2y = x81uH1X.nccOKIk2y(UI_d22, sin, d21 * cos, d14);
                                                double d24 = (UI_d22 * cos) + (d21 * sin) + d16;
                                                int intValue = ((Number) arrayList2.get(i16)).intValue();
                                                ArrayList arrayList3 = arrayList2;
                                                float f = (float) nccOKIk2y;
                                                float f2 = (float) d24;
                                                if (Math.abs(f) <= Float.MAX_VALUE && Math.abs(f2) <= Float.MAX_VALUE && (f != ((u6rhnCywH) Dvw0y.get(intValue)).UgSSdblux || f2 != ((u6rhnCywH) Dvw0y.get(intValue)).HFMOOd6dn)) {
                                                    Dvw0y.set(intValue, u6rhnCywH.f6rOkeW((u6rhnCywH) Dvw0y.get(intValue), null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f2, false, null, null, 927));
                                                    i3 = 1;
                                                }
                                                if (i16 == size4) {
                                                    break;
                                                }
                                                i16++;
                                                arrayList2 = arrayList3;
                                                d14 = nccOKIk2y;
                                                lfEweIeJ4 = d23;
                                                it6 = it;
                                                d16 = d24;
                                                i17 = i3;
                                            }
                                            if (i3 != 0) {
                                                z2 = true;
                                            }
                                        } else {
                                            it = it6;
                                            i3 = i;
                                            if (i3 != 0) {
                                            }
                                        }
                                    }
                                }
                                it = it5;
                                i3 = i;
                                if (i3 != 0) {
                                }
                            } else {
                                it = it5;
                                i = i2;
                            }
                            z2 = Ads_z;
                        } else {
                            it = it5;
                            i = i4;
                        }
                        i4 = i;
                        it5 = it;
                    }
                    if (z2) {
                        return ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, Dvw0y, null, 383);
                    }
                } else {
                    ib3ryy2 = ib3ryy;
                }
            }
        }
        return ib3ryy;
    }

    public static xxxBs8 yzolvGg(xxxBs8 xxxbs8, i54hsDt i54hsdt, boolean Ads_z) {
        return MediaCodec_X5PRUel.yzolvGg(xxxbs8, i54hsdt, Ads_z ? m2OfPOg7.ADIKda : m2OfPOg7.AAWjF6fH, true, null, i54hsdt.ezDzCv6, true, null, null).l844Z(new ScrollingLayoutElement(i54hsdt, Ads_z));
    }

    public final void JDp16(String str) {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                new StringBuilder(str.length() + ((String) obj).length() + 1);
                break;
            default:
                ((Logger) obj).logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
                break;
        }
    }
}
