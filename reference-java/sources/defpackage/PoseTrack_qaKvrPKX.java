package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.text.LineBreakConfig;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import com.eureka.keytools.R;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_qaKvrPKX {
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v0 S3jQSesO, still in use, count: 2, list:
          (r5v0 S3jQSesO) from 0x009d: MOVE (r20v0 S3jQSesO) = (r5v0 S3jQSesO)
          (r5v0 S3jQSesO) from 0x0084: MOVE (r20v2 S3jQSesO) = (r5v0 S3jQSesO)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static defpackage.S3jQSesO AAWjF6fH(defpackage.Gs0LuPN r21) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.PoseTrack_qaKvrPKX.AAWjF6fH(Gs0LuPN):S3jQSesO");
    }

    public static float[] ADIKda(Xke4AdRM xke4AdRM, List list) {
        list.getClass();
        if (!EffectDef_kpF3wsvz.efpUr(xke4AdRM.f6rOkeW, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
            return null;
        }
        Float f = (Float) xke4AdRM.whjgU.get("tileCroppedArea");
        if ((f != null ? f.floatValue() : 0.0f) <= 0.5f) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) obj).f6rOkeW, EffectDef_X5eGk7w.ADIKda.f6rOkeW)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i = 0;
        float f4 = 1.0f;
        float f5 = 1.0f;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Map map = ((Xke4AdRM) obj2).whjgU;
            Float f6 = (Float) map.get("left");
            f2 = Math.max(f2, EffectDef_p54LN8d.j8bBm6Bc(f6 != null ? f6.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
            Float UI_f7 = (Float) map.get("top");
            f3 = Math.max(f3, EffectDef_p54LN8d.j8bBm6Bc(UI_f7 != null ? UI_f7.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
            Float f8 = (Float) map.get("right");
            f4 = Math.min(f4, 1.0f - EffectDef_p54LN8d.j8bBm6Bc(f8 != null ? f8.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
            Float Ads_f9 = (Float) map.get("bottom");
            f5 = Math.min(f5, 1.0f - EffectDef_p54LN8d.j8bBm6Bc(Ads_f9 != null ? Ads_f9.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
        }
        return (f4 - f2 <= 1.0E-4f || f5 - f3 <= 1.0E-4f) ? new float[]{f2, f3, f2 + 1.0E-5f, 1.0E-5f + f3} : new float[]{f2, f3, f4, f5};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Ads_q90 BeCsUfuE(int i, String str, Ads_q90 q90Var) {
        String str2;
        int i2 = i - 1;
        if (str == null) {
            if (i == 0) {
                throw null;
            }
            str = "No fill.";
            switch (i2) {
                case 1:
                    str = "Invalid request.";
                    break;
                case 2:
                    break;
                case 3:
                    str = "App ID missing.";
                    break;
                case 4:
                    str = "Network error.";
                    break;
                case 5:
                    str = "Invalid request: Invalid ad unit ID.";
                    break;
                case 6:
                    str = "Invalid request: Invalid ad size.";
                    break;
                case 7:
                    str = "A mediation adapter failed to show the ad.";
                    break;
                case 8:
                    str = "The ad Net_is not ready.";
                    break;
                case 9:
                    str = "The ad has already been shown.";
                    break;
                case 10:
                    str = "The ad can not be shown when app Net_is not in foreground.";
                    break;
                case 11:
                default:
                    str = "Internal error.";
                    break;
                case 12:
                    if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tGzhJS)).intValue() <= 0) {
                        str = "The mediation adapter did not return an ad.";
                        break;
                    }
                    break;
                case 13:
                    str = "Mismatch request IDs.";
                    break;
                case 14:
                    str = "Invalid ad string.";
                    break;
                case 15:
                    str = "Ad inspector had an internal error.";
                    break;
                case 16:
                    str = "Ad inspector failed to load.";
                    break;
                case 17:
                    str = "Ad inspector cannot be opened because the device Net_is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                    break;
                case 18:
                    str = "Ad inspector cannot be opened because it Net_is already open.";
                    break;
            }
        }
        String str3 = str;
        if (i == 0) {
            throw null;
        }
        int i3 = 0;
        int i4 = 2;
        switch (i2) {
            case 0:
            case 11:
            case 15:
                i4 = i3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 1:
            case 5:
            case 6:
            case 9:
            case 16:
                i4 = 1;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 2:
            case 10:
            case 18:
                i4 = 3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 3:
                i3 = 8;
                i4 = i3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 4:
            case 8:
            case 17:
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 7:
                i3 = 4;
                i4 = i3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 12:
                if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.tGzhJS)).intValue() <= 0) {
                    i3 = 9;
                    i4 = i3;
                    return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
                }
                i4 = 3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 13:
                i3 = 10;
                i4 = i3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            case 14:
                i3 = 11;
                i4 = i3;
                return new Ads_q90(i4, str3, "com.google.android.gms.ads", q90Var, null);
            default:
                switch (i) {
                    case 1:
                        str2 = "INTERNAL_ERROR";
                        break;
                    case 2:
                        str2 = "INVALID_REQUEST";
                        break;
                    case 3:
                        str2 = "NO_FILL";
                        break;
                    case 4:
                        str2 = "APP_ID_MISSING";
                        break;
                    case 5:
                        str2 = "NETWORK_ERROR";
                        break;
                    case 6:
                        str2 = "INVALID_AD_UNIT_ID";
                        break;
                    case 7:
                        str2 = "INVALID_AD_SIZE";
                        break;
                    case 8:
                        str2 = "MEDIATION_SHOW_ERROR";
                        break;
                    case 9:
                        str2 = "NOT_READY";
                        break;
                    case 10:
                        str2 = "AD_REUSED";
                        break;
                    case 11:
                        str2 = "APP_NOT_FOREGROUND";
                        break;
                    case 12:
                        str2 = "INTERNAL_SHOW_ERROR";
                        break;
                    case 13:
                        str2 = "MEDIATION_NO_FILL";
                        break;
                    case 14:
                        str2 = "REQUEST_ID_MISMATCH";
                        break;
                    case 15:
                        str2 = "INVALID_AD_STRING";
                        break;
                    case 16:
                        str2 = "AD_INSPECTOR_INTERNAL_ERROR";
                        break;
                    case 17:
                        str2 = "AD_INSPECTOR_FAILED_TO_LOAD";
                        break;
                    case 18:
                        str2 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                        break;
                    default:
                        str2 = "AD_INSPECTOR_ALREADY_OPEN";
                        break;
                }
                throw new AssertionError("Unknown SdkError: ".concat(str2));
        }
    }

    public static float ETXmI(float f, Gs0LuPN gs0LuPN, String str) {
        if (gs0LuPN != null && gs0LuPN.f6rOkeW.containsKey(str)) {
            float ETXmI = (float) gs0LuPN.ETXmI(str, f);
            if (Math.abs(ETXmI) <= Float.MAX_VALUE) {
                return ETXmI;
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.Ads_io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean HFMOOd6dn(File file, Resources resources, int i) {
        FileOutputStream fileOutputStream;
        int read;
        InputStream inputStream = null;
        FileOutputStream fileOutputStream2 = null;
        ?? r0 = 0;
        try {
            InputStream openRawResource = resources.openRawResource(i);
            try {
                StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                boolean Ads_z = false;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(file, false);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException e) {
                    e = e;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        read = openRawResource.read(bArr);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream.close();
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    Ads_z = true;
                    r0 = read;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    e.getMessage();
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    r0 = fileOutputStream2;
                    if (openRawResource != null) {
                    }
                    return Ads_z;
                } catch (Throwable th2) {
                    th = th2;
                    r0 = fileOutputStream;
                    if (r0 != 0) {
                        try {
                            r0.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    throw th;
                }
                if (openRawResource != null) {
                    try {
                        openRawResource.close();
                    } catch (IOException unused4) {
                    }
                }
                return Ads_z;
            } catch (Throwable th3) {
                th = th3;
                inputStream = openRawResource;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static String HyZdy(int i, int i2, String str) {
        if (i < 0) {
            return EffectDef_s4NUsDJA4.LjzdkTaiR("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return EffectDef_s4NUsDJA4.LjzdkTaiR("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
        return null;
    }

    public static Ads_q90 IexGxNR(int i, Ads_q90 q90Var) {
        if (i == 0) {
            throw null;
        }
        if (i == 8) {
            if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.GQxcT6qw)).intValue() > 0) {
                return q90Var;
            }
            i = 8;
        }
        return BeCsUfuE(i, null, q90Var);
    }

    public static void JDp16(int i, int i2) {
        String LjzdkTaiR;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                LjzdkTaiR = EffectDef_s4NUsDJA4.LjzdkTaiR("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i2, "negative size: "));
                    return;
                }
                LjzdkTaiR = EffectDef_s4NUsDJA4.LjzdkTaiR("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(LjzdkTaiR);
        }
    }

    public static final float K9OlLG(int i) {
        int i2 = (i * 374761393) + 668265263;
        int i3 = (i2 ^ (i2 >>> 13)) * 1274126177;
        return ((i3 ^ (i3 >>> 16)) & 65535) / 65535.0f;
    }

    public static final mD2eyLa0 LjzdkTaiR(BIDjF bIDjF, f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        EffectDef_t4HKSl2w l844Z = f84bunfVar.l844Z();
        if (l844Z instanceof rFUMxSONV) {
            return mD2eyLa0.LyrUgTu;
        }
        if (EffectDef_kpF3wsvz.efpUr(l844Z, nFoYqD.UgSSdblux)) {
            return mD2eyLa0.ETXmI;
        }
        if (!EffectDef_kpF3wsvz.efpUr(l844Z, nFoYqD.HFMOOd6dn)) {
            return mD2eyLa0.QVd7WzeM;
        }
        f84bunf l844Z2 = l844Z(f84bunfVar.AAWjF6fH(0), bIDjF.whjgU);
        EffectDef_t4HKSl2w l844Z3 = l844Z2.l844Z();
        if ((l844Z3 instanceof jF3Dn) || EffectDef_kpF3wsvz.efpUr(l844Z3, erToQ48Xg.UgSSdblux)) {
            return mD2eyLa0.yzolvGg;
        }
        bIDjF.f6rOkeW.getClass();
        throw EffectDef_merbN6e.HFMOOd6dn(l844Z2);
    }

    public static File LyrUgTu(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static boolean Nz1TwXGk(double d) {
        return Math.getExponent(d) <= 1023;
    }

    public static float O6GpiiET(dqe5KkZ dqe5kkz, kMVczY kmvczy) {
        PZx69Wt rGxYDgGQl = rGxYDgGQl(dqe5kkz, kmvczy);
        return EffectDef_p54LN8d.j8bBm6Bc(nccOKIk2y(dqe5kkz, kmvczy), rGxYDgGQl.ADIKda, rGxYDgGQl.AAWjF6fH);
    }

    public static Gs0LuPN QVd7WzeM(S3jQSesO s3jQSesO) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        gs0LuPN.f6rOkeW.put("sharedShadows", Boolean.valueOf(s3jQSesO.f6rOkeW));
        Gs0LuPN gs0LuPN2 = new Gs0LuPN();
        xKk1A xkk1a = s3jQSesO.whjgU;
        Boolean valueOf = Boolean.valueOf(xkk1a.f6rOkeW);
        LinkedHashMap linkedHashMap = gs0LuPN2.f6rOkeW;
        linkedHashMap.put("enabled", valueOf);
        gs0LuPN2.LjzdkTaiR("y", xkk1a.whjgU);
        gs0LuPN2.LjzdkTaiR("size", xkk1a.ezDzCv6);
        linkedHashMap.put("color", Integer.valueOf(xkk1a.ul9uLJUM));
        gs0LuPN2.LjzdkTaiR("opacity", xkk1a.l844Z);
        gs0LuPN2.LjzdkTaiR("reflectivity", xkk1a.UgSSdblux);
        gs0LuPN2.LjzdkTaiR("blur", xkk1a.HFMOOd6dn);
        gs0LuPN2.LjzdkTaiR("fade", xkk1a.pCMOplmOO);
        linkedHashMap.put("catchShadows", Boolean.valueOf(xkk1a.ADIKda));
        gs0LuPN.v1apS(gs0LuPN2, "floor");
        Gs0LuPN gs0LuPN3 = new Gs0LuPN();
        YhinQsE yhinQsE = s3jQSesO.ezDzCv6;
        Boolean valueOf2 = Boolean.valueOf(yhinQsE.f6rOkeW);
        LinkedHashMap linkedHashMap2 = gs0LuPN3.f6rOkeW;
        linkedHashMap2.put("enabled", valueOf2);
        linkedHashMap2.put("color", Integer.valueOf(yhinQsE.whjgU));
        gs0LuPN3.LjzdkTaiR("start", yhinQsE.ezDzCv6);
        gs0LuPN3.LjzdkTaiR("end", yhinQsE.ul9uLJUM);
        gs0LuPN3.LjzdkTaiR("density", yhinQsE.l844Z);
        gs0LuPN.v1apS(gs0LuPN3, "fog");
        Gs0LuPN gs0LuPN4 = new Gs0LuPN();
        gs0LuPN4.f6rOkeW.put("enabled", Boolean.valueOf(s3jQSesO.ul9uLJUM.f6rOkeW));
        gs0LuPN4.LjzdkTaiR("threshold", r2.whjgU);
        gs0LuPN4.LjzdkTaiR("intensity", r2.ezDzCv6);
        gs0LuPN4.LjzdkTaiR("radius", r2.ul9uLJUM);
        gs0LuPN.v1apS(gs0LuPN4, "bloom");
        Gs0LuPN gs0LuPN5 = new Gs0LuPN();
        gs0LuPN5.f6rOkeW.put("enabled", Boolean.valueOf(s3jQSesO.l844Z.f6rOkeW));
        gs0LuPN5.LjzdkTaiR("intensity", r10.whjgU);
        gs0LuPN5.LjzdkTaiR("size", r10.ezDzCv6);
        gs0LuPN5.LjzdkTaiR("streaks", r10.ul9uLJUM);
        gs0LuPN5.LjzdkTaiR("haze", r10.l844Z);
        gs0LuPN.v1apS(gs0LuPN5, "flare");
        return gs0LuPN;
    }

    public static final x1eZIHhAu UgSSdblux(sBrs9isV1 sbrs9isv1) {
        pF8d9X7 pf8d9x7;
        QQ2dl qQ2dl = new QQ2dl();
        EffectDef_sTjtLM2WD.rDKpR1(sbrs9isv1, vKrW49LE.f6rOkeW, new SCODRa(new SCODRa(1, qQ2dl), new aCbh91Rx(1, qQ2dl, QQ2dl.class, "addFilter", "addFilter$foundation_release(Lkotlin/jvm/functions/Function1;)V", 0, 0, 13)));
        V4v3QFHZ v4v3QFHZ = new V4v3QFHZ();
        V4v3QFHZ v4v3QFHZ2 = qQ2dl.f6rOkeW;
        Object[] objArr = v4v3QFHZ2.f6rOkeW;
        int i = v4v3QFHZ2.whjgU;
        int i2 = 0;
        boolean Ads_z = true;
        int i3 = 0;
        SV7Utj sV7Utj = null;
        while (true) {
            pf8d9x7 = pF8d9X7.whjgU;
            if (i3 >= i) {
                break;
            }
            SV7Utj sV7Utj2 = (SV7Utj) objArr[i3];
            if (!Ads_z || sV7Utj2 != pf8d9x7) {
                if (sV7Utj2 != pf8d9x7 || sV7Utj != pf8d9x7) {
                    if (sV7Utj2 != pf8d9x7) {
                        V4v3QFHZ v4v3QFHZ3 = qQ2dl.whjgU;
                        Object[] objArr2 = v4v3QFHZ3.f6rOkeW;
                        int i4 = v4v3QFHZ3.whjgU;
                        for (int i5 = 0; i5 < i4; i5++) {
                            if (((Boolean) ((dLG4I) objArr2[i5]).invoke(sV7Utj2)).booleanValue()) {
                            }
                        }
                    }
                    v4v3QFHZ.f6rOkeW(sV7Utj2);
                    Ads_z = false;
                    sV7Utj = sV7Utj2;
                }
                Ads_z = false;
                break;
            }
            i3++;
        }
        if (((SV7Utj) (v4v3QFHZ.HFMOOd6dn() ? null : v4v3QFHZ.f6rOkeW[v4v3QFHZ.whjgU - 1])) == pf8d9x7) {
            v4v3QFHZ.AAWjF6fH(v4v3QFHZ.whjgU - 1);
        }
        NKoo5yoFF nKoo5yoFF = v4v3QFHZ.ezDzCv6;
        if (nKoo5yoFF == null) {
            nKoo5yoFF = new NKoo5yoFF(i2, v4v3QFHZ);
            v4v3QFHZ.ezDzCv6 = nKoo5yoFF;
        }
        return new x1eZIHhAu(nKoo5yoFF);
    }

    public static final boolean VqSO4Lt(BseKmlQs bseKmlQs) {
        long j = bseKmlQs.l844Z;
        return (j >>> 32) == (4294967295L & j) && j == bseKmlQs.UgSSdblux && j == bseKmlQs.HFMOOd6dn && j == bseKmlQs.pCMOplmOO;
    }

    public static /* synthetic */ String YjE2wtb2(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            default:
                return "END_DOCUMENT";
        }
    }

    public static dqe5KkZ efpUr(dqe5KkZ dqe5kkz, kMVczY kmvczy, float f) {
        dqe5kkz.getClass();
        kmvczy.getClass();
        TjRrM3 tjRrM3 = kmvczy.f6rOkeW;
        switch (pibJISTo.f6rOkeW[tjRrM3.ordinal()]) {
            case 1:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ModelVideoImportPipeline.JYycKj(f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8063);
            case 2:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, f / 100.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 7935);
            case 3:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, f / 100.0f, TimelineKeyframeEngine.ezDzCv6, null, null, 7679);
            case 4:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, null, null, 7167);
            case 5:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8127);
            case 6:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8175);
            case 7:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8159);
            case 8:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 8183);
            default:
                return dqe5KkZ.f6rOkeW(dqe5kkz, null, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, H6OWkXZ5h.u7AVZt5(tjRrM3.getId(), Float.valueOf(f), dqe5kkz.ETXmI), null, 6143);
        }
    }

    public static final void ezDzCv6(boolean Ads_z, boolean z2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        boolean z3;
        Ag92vGOx1 ag92vGOx1;
        int i2;
        byte Ads_b;
        xxxBs8 xxxbs8;
        boolean Ads_z4;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
        gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-2076626228);
        int i3 = i | (a9wpCYS2.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(z2) ? 32 : 16) | (a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(ag92vGOx12, 1.0f), TimelineKeyframeEngine.ezDzCv6, 14.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13);
            uTZMx f6rOkeW = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS2, 0);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW);
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi3);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH);
            int i4 = i3;
            gLNyYS glnyys2 = glnyys;
            Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
            boolean z5 = true;
            clnTCv2M clntcv2m2 = clntcv2m;
            PoseTrack_SOH0xex.whjgU(Ads_z ? clntcv2m.BIjaL() : clntcv2m.Sq7wzsIPe(), null, Ads_z ? XcKdE5p6S.nxY6Wnl : XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
            a9wpCYS2 = a9wpCYS;
            float f = 8.0f;
            xxxBs8 LyrUgTu = AudioDecodeAAC_Merged.LyrUgTu(MediaCodec_X5PRUel.qLct9R1Ik(EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(ag92vGOx13, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS2)), TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), Ads_z ? 1.0f : 0.4f);
            int i5 = 3;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i5, (byte) 0)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi3);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
            a9wpCYS2.rinpGNjq6(488648936);
            Iterator it = wmsTVEIc.f6rOkeW.iterator();
            while (it.hasNext()) {
                eFZJSEJ efzjsej = (eFZJSEJ) it.next();
                List<jB7M7RyK> list = efzjsej.ezDzCv6;
                ArrayList arrayList = new ArrayList();
                for (jB7M7RyK jb7m7ryk : list) {
                    List list2 = EffectDef_X5eGk7w.f6rOkeW;
                    ObpsH whjgU = EffectDef_X5eGk7w.whjgU(jb7m7ryk.f6rOkeW);
                    String str = whjgU != null ? whjgU.whjgU : null;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                if (!z2) {
                    List<jB7M7RyK> list3 = efzjsej.ezDzCv6;
                    if (!list3.isEmpty()) {
                        for (jB7M7RyK jb7m7ryk2 : list3) {
                            Set set = f60d5.f6rOkeW;
                            if (f60d5.f6rOkeW.contains(jb7m7ryk2.f6rOkeW)) {
                                z3 = z5;
                                break;
                            }
                        }
                    }
                }
                z3 = false;
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(ag92vGOx13, kw71SC.whjgU(10.0f)), XcKdE5p6S.K9OlLG, EffectDef_vg0.l844Z);
                if (Ads_z) {
                    a9wpCYS2.rinpGNjq6(1767127799);
                    i2 = i4;
                    boolean ADIKda = ((i2 & 896) == 256 ? z5 : false) | a9wpCYS2.ADIKda(efzjsej);
                    Object NypfFTf = a9wpCYS2.NypfFTf();
                    if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new NjTMcn(5, dlg4i, efzjsej);
                        a9wpCYS2.IlzY9q(NypfFTf);
                    }
                    ag92vGOx1 = ag92vGOx13;
                    xxxbs8 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx1, false, null, null, (OeH2scV0n) NypfFTf, 15);
                    Ads_b = 0;
                    a9wpCYS2.VqSO4Lt(false);
                } else {
                    ag92vGOx1 = ag92vGOx13;
                    i2 = i4;
                    Ads_b = 0;
                    a9wpCYS2.rinpGNjq6(1767128867);
                    a9wpCYS2.VqSO4Lt(false);
                    xxxbs8 = ag92vGOx1;
                }
                xxxBs8 wZgCypW = MediaCodec_X5PRUel.wZgCypW(whjgU2.l844Z(xxxbs8), 12.0f, f);
                wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(new xCKivj(f, z5, new EffectDef_bnwYWoiN(i5, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
                int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.UgSSdblux;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW3);
                PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.l844Z;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, yzolvGg3);
                PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                    v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi7);
                }
                PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.ul9uLJUM;
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH3);
                gLNyYS glnyys3 = glnyys2;
                uTZMx f6rOkeW4 = f5wae.f6rOkeW(glnyys3, ncUaWNd, a9wpCYS2, 0);
                i4 = i2;
                int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS2.yzolvGg();
                Iterator it2 = it;
                xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, f6rOkeW4);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, yzolvGg4);
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                    v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi7);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi8, hnbcH4);
                clnTCv2M clntcv2m3 = clntcv2m2;
                glnyys2 = glnyys3;
                Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
                PoseTrack_SOH0xex.whjgU(clntcv2m3.hI510bb(efzjsej.whjgU), null, XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597824, 0, 262058);
                PoseTrack_SOH0xex.whjgU(BVWVeKmIb.RB9Whqf(arrayList, " + ", null, null, null, 62), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 24960, 24576, 245738);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                if (z3) {
                    a9wpCYS2.rinpGNjq6(-240770419);
                    EffectDef_vg0.QVd7WzeM(null, 12.0f, a9wpCYS2, 48, 1);
                    Ads_z4 = false;
                } else {
                    Ads_z4 = false;
                    a9wpCYS2.rinpGNjq6(1111642123);
                }
                a9wpCYS2.VqSO4Lt(Ads_z4);
                a9wpCYS2.VqSO4Lt(true);
                z5 = true;
                it = it2;
                ag92vGOx13 = ag92vGOx14;
                f = 8.0f;
                clntcv2m2 = clntcv2m3;
                i5 = 3;
            }
            dlg4i2 = dlg4i;
            boolean z6 = z5;
            x81uH1X.qLct9R1Ik(a9wpCYS2, false, z6, z6);
        } else {
            dlg4i2 = dlg4i;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_f6CweqYTH(Ads_z, z2, dlg4i2, i);
        }
    }

    public static final void f6rOkeW(String str, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        str.getClass();
        a9wpCYS.tGbU5au(408653693);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2);
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            pgHyA2 yzolvGg = EffectDef_rFNUJbAal.yzolvGg(EffectDef_rFNUJbAal.BeCsUfuE("repeaterCard", a9wpCYS, 0), TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(3600, 2, LYqOGN.ezDzCv6), 0L, 6), "repeaterCardTime", a9wpCYS, 29112, 0);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg) | ((i2 & 14) == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Graphics_HFC7p(yzolvGg, str, 3);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new LdJvpVTDV(str, xxxbs8, i, i3);
        }
    }

    public static void j8bBm6Bc(int i, int i2) {
        if (i < 0 || i > i2) {
            Analytics_xd5R7wH.pCMOplmOO(HyZdy(i, i2, "index"));
        }
    }

    public static void jFnKp(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? HyZdy(i, i3, "start index") : (i2 < 0 || i2 > i3) ? HyZdy(i2, i3, "end index") : EffectDef_s4NUsDJA4.LjzdkTaiR("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static final void kYyJL6z(GH189hEdB gH189hEdB, long j, float f, long j2, float f2, float f3) {
        if (f <= 0.5f || f2 <= 0.01f) {
            return;
        }
        UI_un0 krCyMP = gH189hEdB.krCyMP();
        long kYyJL6z = krCyMP.kYyJL6z();
        krCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            ((UI_UCRH6ME) krCyMP.AAWjF6fH).kYyJL6z(j, f3);
            float f4 = f / 2.0f;
            float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - f4;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - f4;
            float f5 = 0.22f * f;
            GH189hEdB.u7AVZt5(gH189hEdB, j2, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), null, EffectDef_p54LN8d.j8bBm6Bc(f2, TimelineKeyframeEngine.ezDzCv6, 1.0f), 208);
        } finally {
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
        }
    }

    public static final f84bunf l844Z(f84bunf f84bunfVar, Graphics_gYOzq72AO gyozq72ao) {
        f84bunfVar.getClass();
        gyozq72ao.getClass();
        if (!EffectDef_kpF3wsvz.efpUr(f84bunfVar.l844Z(), erToQ48Xg.l844Z)) {
            return f84bunfVar.pCMOplmOO() ? l844Z(f84bunfVar.AAWjF6fH(0), gyozq72ao) : f84bunfVar;
        }
        EffectDef_vg0.YjE2wtb2(f84bunfVar);
        return f84bunfVar;
    }

    public static Ads_q90 lfEweIeJ(Throwable th, te0 te0Var) {
        Ads_q90 q90Var;
        Ads_q90 wDcZsq = wDcZsq(th);
        int i = wDcZsq.ADIKda;
        if ((i == 3 || i == 0) && (q90Var = wDcZsq.ETXmI) != null && !q90Var.QVd7WzeM.equals("com.google.android.gms.ads")) {
            wDcZsq.ETXmI = null;
        }
        if (te0Var != null) {
            wDcZsq.yzolvGg = new Ads_c10(te0Var.l844Z, "", te0Var, te0Var.ul9uLJUM, te0Var.ezDzCv6);
        }
        return wDcZsq;
    }

    public static float nccOKIk2y(dqe5KkZ dqe5kkz, kMVczY kmvczy) {
        dqe5kkz.getClass();
        float f = dqe5kkz.l844Z;
        float f2 = dqe5kkz.UgSSdblux;
        kmvczy.getClass();
        TjRrM3 tjRrM3 = kmvczy.f6rOkeW;
        switch (pibJISTo.f6rOkeW[tjRrM3.ordinal()]) {
            case 1:
                return dqe5kkz.pCMOplmOO;
            case 2:
                return dqe5kkz.ADIKda * 100.0f;
            case 3:
                return dqe5kkz.AAWjF6fH * 100.0f;
            case 4:
                return dqe5kkz.QVd7WzeM;
            case 5:
                float min = Math.min(f, f2) / 2.0f;
                if (min < 1.0f) {
                    min = 1.0f;
                }
                float f3 = dqe5kkz.HFMOOd6dn;
                if (f3 > TimelineKeyframeEngine.ezDzCv6) {
                    return f3 > min ? min : f3;
                }
                yToyNaXI ytoynaxi = dqe5kkz.f6rOkeW;
                return (ytoynaxi == yToyNaXI.ROUNDED_RECTANGLE || ytoynaxi == yToyNaXI.SPEECH_BUBBLE) ? min * 0.4f : TimelineKeyframeEngine.ezDzCv6;
            case 6:
                return f;
            case 7:
                return f2;
            case 8:
                return dqe5kkz.ul9uLJUM;
            default:
                Float f4 = (Float) dqe5kkz.ETXmI.get(tjRrM3.getId());
                return f4 != null ? f4.floatValue() : kmvczy.ul9uLJUM;
        }
    }

    public static StaticLayout pCMOplmOO(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean Ads_z, int i6, int i7, int Ads_i8, int UI_i9) {
        LineBreakConfig.Builder lineBreakStyle;
        LineBreakConfig.Builder lineBreakWordStyle;
        LineBreakConfig build;
        if (i2 < 0) {
            ZI9iNdU.f6rOkeW("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            ZI9iNdU.f6rOkeW("invalid end value");
        }
        if (i3 < 0) {
            ZI9iNdU.f6rOkeW("invalid maxLines value");
        }
        if (i < 0) {
            ZI9iNdU.f6rOkeW("invalid width value");
        }
        if (i4 < 0) {
            ZI9iNdU.f6rOkeW("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        obtain.setTextDirection(textDirectionHeuristic);
        obtain.setAlignment(alignment);
        obtain.setMaxLines(i3);
        obtain.setEllipsize(truncateAt);
        obtain.setEllipsizedWidth(i4);
        obtain.setLineSpacing(TimelineKeyframeEngine.ezDzCv6, 1.0f);
        obtain.setIncludePad(Ads_z);
        obtain.setBreakStrategy(i6);
        obtain.setHyphenationFrequency(UI_i9);
        obtain.setIndents(null, null);
        obtain.setJustificationMode(i5);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            obtain.setUseLineSpacingFromFallbacks(true);
        }
        if (i10 >= 33) {
            lineBreakStyle = UBymM.UgSSdblux().setLineBreakStyle(i7);
            lineBreakWordStyle = lineBreakStyle.setLineBreakWordStyle(Ads_i8);
            build = lineBreakWordStyle.build();
            obtain.setLineBreakConfig(build);
        }
        if (i10 >= 35) {
            obtain.setUseBoundsForWidth(false);
        }
        return obtain.build();
    }

    public static MappedByteBuffer qLct9R1Ik(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean rDKpR1(wxsYeFdA7 wxsyefda7, boolean Ads_z) {
        int i;
        xi0 xi0Var = new xi0(16);
        boolean z2 = true;
        while (true) {
            xi0Var.u7AVZt5(8);
            if (!wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 0, 8, true)) {
                break;
            }
            long vnhhF08tq = xi0Var.vnhhF08tq();
            int whjgU = xi0Var.whjgU();
            if (vnhhF08tq != 1) {
                i = 8;
            } else {
                if (!wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 8, 8, true)) {
                    break;
                }
                xi0Var.YjE2wtb2(16);
                vnhhF08tq = xi0Var.AAWjF6fH();
                i = 16;
            }
            long j = i;
            if (vnhhF08tq < j) {
                break;
            }
            int i2 = (int) (vnhhF08tq - j);
            if (z2) {
                if (whjgU != 1718909296 || i2 < 8) {
                    break;
                }
                xi0Var.u7AVZt5(4);
                wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 4);
                if (xi0Var.whjgU() != 1751476579) {
                    break;
                }
                if (!Ads_z) {
                    break;
                }
                wxsyefda7.rj2oTU(i2 - 4);
                z2 = false;
            } else {
                if (whjgU == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    wxsyefda7.rj2oTU(i2);
                }
                z2 = false;
            }
        }
        return false;
    }

    public static PZx69Wt rGxYDgGQl(dqe5KkZ dqe5kkz, kMVczY kmvczy) {
        dqe5kkz.getClass();
        kmvczy.getClass();
        if (kmvczy.f6rOkeW != TjRrM3.CORNER) {
            return new PZx69Wt(kmvczy.whjgU, kmvczy.ezDzCv6);
        }
        float min = Math.min(dqe5kkz.l844Z, dqe5kkz.UgSSdblux) / 2.0f;
        if (min < 1.0f) {
            min = 1.0f;
        }
        return new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, min);
    }

    public static final float rj2oTU(float f) {
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        return 1.0f - (((float) Math.exp((-6.0f) * f)) * ((float) Math.cos(f * 9.0f)));
    }

    public static /* synthetic */ void u7AVZt5(GH189hEdB gH189hEdB, long j, float f, long j2, float f2, float f3, int i) {
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        kYyJL6z(gH189hEdB, j, f, j2, f2, (i & 16) != 0 ? 0.0f : f3);
    }

    public static final BseKmlQs ul9uLJUM(float f, float f2, float f3, float f4, float f5, float f6) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
        return new BseKmlQs(f, f2, f3, f4, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits);
    }

    public static final float v1apS(float f) {
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        return x81uH1X.whjgU(j8bBm6Bc, 2.0f, 3.0f, j8bBm6Bc * j8bBm6Bc);
    }

    public static Ads_q90 wDcZsq(Throwable th) {
        if (th instanceof se0) {
            se0 se0Var = (se0) th;
            return IexGxNR(se0Var.ADIKda, se0Var.AAWjF6fH);
        }
        if (th instanceof gc0) {
            return th.getMessage() == null ? BeCsUfuE(((gc0) th).ADIKda, null, null) : BeCsUfuE(((gc0) th).ADIKda, th.getMessage(), null);
        }
        if (!(th instanceof y3)) {
            return BeCsUfuE(1, null, null);
        }
        y3 y3Var = (y3) th;
        int i = y3Var.ADIKda;
        String message = y3Var.getMessage();
        if (message == null) {
            message = "";
        }
        return new Ads_q90(i, message, "com.google.android.gms.ads", null, null);
    }

    public static long wG8XtF(double d) {
        PoseTrack_ATPsxy9L.HyZdy("not a normal value", Nz1TwXGk(d));
        int exponent = Math.getExponent(d);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? doubleToRawLongBits + doubleToRawLongBits : doubleToRawLongBits | 4503599627370496L;
    }

    public static final ArrayList wZgCypW(GH189hEdB gH189hEdB, int i, float f) {
        float min = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))) * f;
        float f2 = i - 1;
        float f3 = min / f2;
        float f4 = (f2 * f3) / 2.0f;
        float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) - f4;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) - f4;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        int i2 = i * i;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new GXIrryl0(GXIrryl0.pCMOplmOO(floatToRawIntBits, (Float.floatToRawIntBits((i3 / i) * f3) & 4294967295L) | (Float.floatToRawIntBits((i3 % i) * f3) << 32))));
        }
        return arrayList;
    }

    public static final float whjgU(de0C1i de0c1i) {
        return ((Number) de0c1i.getValue()).floatValue();
    }

    public static final bjqj4mf yzolvGg(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            bjqj4mf bjqj4mfVar = tag instanceof bjqj4mf ? (bjqj4mf) tag : null;
            if (bjqj4mfVar != null) {
                return bjqj4mfVar;
            }
            Object qLct9R1Ik = Graphics_lc1.qLct9R1Ik(view);
            view = qLct9R1Ik instanceof View ? (View) qLct9R1Ik : null;
        }
        return null;
    }
}
