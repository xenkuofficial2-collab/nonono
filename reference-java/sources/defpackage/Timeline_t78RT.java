package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Display;
import com.alluka.keyflawx.auth.AuthConfig;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Timeline_t78RT implements eal0ih, uv2HvE, l3RCqHWn, djjszFd, MQJI7Wx, kSsNXz1 {
    public final /* synthetic */ int ADIKda;
    public static final Timeline_t78RT AAWjF6fH = new Timeline_t78RT(1);
    public static final /* synthetic */ Timeline_t78RT QVd7WzeM = new Timeline_t78RT(2);
    public static final Timeline_t78RT ETXmI = new Timeline_t78RT(3);
    public static final Timeline_t78RT yzolvGg = new Timeline_t78RT(4);
    public static final Timeline_t78RT LyrUgTu = new Timeline_t78RT(10);
    public static final /* synthetic */ Timeline_t78RT wZgCypW = new Timeline_t78RT(13);
    public static final Timeline_t78RT K9OlLG = new Timeline_t78RT(14);
    public static final Timeline_t78RT VqSO4Lt = new Timeline_t78RT(15);
    public static final Timeline_t78RT qLct9R1Ik = new Timeline_t78RT(16);
    public static final Timeline_t78RT rj2oTU = new Timeline_t78RT(18);
    public static final Timeline_t78RT rGxYDgGQl = new Timeline_t78RT(20);
    public static final Timeline_t78RT O6GpiiET = new Timeline_t78RT(21);
    public static final MLInfer_w0AmcI v1apS = new MLInfer_w0AmcI(25);
    public static final MLInfer_w0AmcI LjzdkTaiR = new MLInfer_w0AmcI(26);
    public static final Timeline_t78RT kYyJL6z = new Timeline_t78RT(24);
    public static final Timeline_t78RT u7AVZt5 = new Timeline_t78RT(25);
    public static final Timeline_t78RT nccOKIk2y = new Timeline_t78RT(26);
    public static final Timeline_t78RT efpUr = new Timeline_t78RT(27);
    public static final Timeline_t78RT wG8XtF = new Timeline_t78RT(28);
    public static final Timeline_t78RT YjE2wtb2 = new Timeline_t78RT(29);

    public /* synthetic */ Timeline_t78RT(int i) {
        this.ADIKda = i;
    }

    public static byte[] A05T2PMh(String str) {
        Object qTFpCLH;
        try {
            File file = new File(str);
            if (!file.isFile()) {
                file = null;
            }
            qTFpCLH = file != null ? GQ54eJClC.hnbcH(file) : null;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        return (byte[]) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    public static ArrayList AAWjF6fH(String str) {
        str.getClass();
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(EffectDef_ts0.WfEYtijf(str, "xyz".charAt(i)));
        }
        return arrayList;
    }

    public static float ABtCvv(hykPaUvU hykpauvu, wrznDVW wrzndvw, long j) {
        String str = wrzndvw.f6rOkeW;
        float yzolvGg2 = EffectDef_s4NUsDJA4.yzolvGg(wrzndvw, j);
        hykpauvu.getClass();
        str.getClass();
        return DepthMeshTextureRenderer.lfEweIeJ(hykpauvu.UgSSdblux(str, "time:remap"), j, yzolvGg2);
    }

    public static final float ADIKda(hykPaUvU hykpauvu, String str, String str2, boolean Ads_z, float f, float f2, float f3, long j) {
        float f4;
        long j2;
        List UgSSdblux = hykpauvu.UgSSdblux(str, str2);
        if (Ads_z) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
            Iterator it = UgSSdblux.iterator();
            while (it.hasNext()) {
                arrayList.add(AXn6vn2N.f6rOkeW((AXn6vn2N) it.next(), null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.HOLD, null, null, 0, null, null, null, null, 2039));
            }
            UgSSdblux = arrayList;
            j2 = j;
            f4 = f;
        } else {
            f4 = f;
            j2 = j;
        }
        return EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux, j2, f4), f2, f3);
    }

    public static final H2ruV BeCsUfuE(int i, float[] fArr) {
        int i2 = i * 4;
        return new H2ruV(fArr[i2], fArr[i2 + 1], fArr[i2 + 2]);
    }

    public static m9fuUr CaRhJh1(dLG4I dlg4i) {
        return new m9fuUr(((Number) dlg4i.invoke(PiPCnBQ.POSITION_X)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.POSITION_Y)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.SCALE_X)).floatValue() / 100.0f, ((Number) dlg4i.invoke(PiPCnBQ.SCALE_Y)).floatValue() / 100.0f, ((Number) dlg4i.invoke(PiPCnBQ.ROTATION)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.OPACITY)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.ANCHOR_X)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.ANCHOR_Y)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.POSITION_Z)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.ROTATION_X)).floatValue(), ((Number) dlg4i.invoke(PiPCnBQ.ROTATION_Y)).floatValue());
    }

    public static H2ruV DeqBrqJkz(F6ohoFf f6ohoFf, int i, int i2, H2ruV h2ruV) {
        float atan2;
        float f;
        f6ohoFf.getClass();
        h2ruV.getClass();
        wCoRN wcorn = f6ohoFf.f6rOkeW;
        if (i < 0) {
            return null;
        }
        String[] strArr = (String[]) wcorn.qLct9R1Ik;
        if (i >= strArr.length || i2 < 0 || i2 >= strArr.length) {
            return null;
        }
        int[] iArr = (int[]) wcorn.ETXmI;
        if (strArr[i] == null || strArr[i2] == null || !vgE25n5N.w1oFEcp8(i, iArr) || !vgE25n5N.w1oFEcp8(i2, iArr)) {
            return null;
        }
        float[] nxY6Wnl = nxY6Wnl(wcorn, i);
        float[] nxY6Wnl2 = nxY6Wnl(wcorn, i2);
        float[] wG8XtF2 = wG8XtF();
        wG8XtF2[0] = -1.0f;
        float[] fArr = new float[16];
        nRQYckxJL(h2ruV, fArr, 0);
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.BeCsUfuE(rDKpR1(nxY6Wnl2), DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.BeCsUfuE(wG8XtF2, DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.BeCsUfuE(nxY6Wnl, fArr), rDKpR1(nxY6Wnl))), wG8XtF2)), nxY6Wnl2);
        float asin = (float) Math.asin(EffectDef_p54LN8d.j8bBm6Bc(-BeCsUfuE[2], -1.0f, 1.0f));
        if (Math.abs((float) Math.cos(asin)) > 1.0E-5f) {
            f = (float) Math.atan2(BeCsUfuE[6], BeCsUfuE[10]);
            atan2 = (float) Math.atan2(BeCsUfuE[1], BeCsUfuE[0]);
        } else {
            atan2 = (float) Math.atan2(-BeCsUfuE[4], BeCsUfuE[5]);
            f = TimelineKeyframeEngine.ezDzCv6;
        }
        return new H2ruV(f * 57.29578f, asin * 57.29578f, atan2 * 57.29578f);
    }

    public static gJtZui6 ETXmI(djjszFd djjszfd, UI_ld9AgrP2i ld9agrp2i, AW1fgN aW1fgN, OeH2scV0n oeH2scV0n) {
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        int i = 15;
        Skjdi skjdi = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new gJtZui6(new UixmBi(djjszfd, new PoseTrack_mJxlXbh(17, aW1fgN), oeH2scV0n), Timeline_xc1.LjzdkTaiR(new YxwFqnhGZ(isrlw8zyg, skjdi, i)), ld9agrp2i, aW1fgN);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new gJtZui6(new UixmBi(djjszfd, PoseTrack_b2K87u.jFnKp, oeH2scV0n), Timeline_xc1.LjzdkTaiR(new YxwFqnhGZ(isrlw8zyg, skjdi, i)), ld9agrp2i, aW1fgN);
        }
    }

    public static void EdgpIq(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && EffectDef_kpF3wsvz.efpUr(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            Analytics_hLre3N.LyrUgTu(parentFile, "Failed to delete conflicting file: ");
            return;
        }
        if (parentFile.isDirectory()) {
            return;
        }
        try {
            Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
        } catch (Exception e) {
            throw new IOException("Failed to create directory: " + parentFile, e);
        }
    }

    public static PoseTrack_gUo9vfan HFMOOd6dn(Timeline_CIEeezFy cIEeezFy, String str) {
        Object obj;
        str.getClass();
        Iterator it = cIEeezFy.f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                break;
            }
        }
        wrznDVW wrzndvw = (wrznDVW) obj;
        BR5hKZl9 bR5hKZl9 = wrzndvw != null ? wrzndvw.ul9uLJUM : null;
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef != null) {
            return upkbnef.f6rOkeW;
        }
        return null;
    }

    public static m9fuUr HyZdy(hykPaUvU hykpauvu, String str, long j, Timeline_DK9QFO dk9qfo) {
        hykpauvu.getClass();
        str.getClass();
        return CaRhJh1(new Graphics_GAs1bXeO(3, j, hykpauvu, str, dk9qfo));
    }

    public static H2ruV IexGxNR(F6ohoFf f6ohoFf, float[] fArr, H2ruV h2ruV) {
        Object qTFpCLH;
        Object qTFpCLH2;
        float sqrt;
        f6ohoFf.getClass();
        h2ruV.getClass();
        float[] fArr2 = f6ohoFf.whjgU;
        float VqSO4Lt2 = VqSO4Lt(fArr2);
        if (Math.abs(VqSO4Lt2) <= Float.MAX_VALUE && Math.abs(VqSO4Lt2) >= 1.0E-12f) {
            float f = VqSO4Lt2 < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
            float jFnKp = jFnKp(BeCsUfuE(0, fArr2), h2ruV);
            float jFnKp2 = jFnKp(BeCsUfuE(1, fArr2), h2ruV);
            float jFnKp3 = jFnKp(BeCsUfuE(2, fArr2), h2ruV);
            if (Math.abs(jFnKp) > Float.MAX_VALUE || Math.abs(jFnKp2) > Float.MAX_VALUE || Math.abs(jFnKp3) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            } else {
                float f2 = jFnKp * f;
                float f3 = jFnKp2 * f;
                float f4 = jFnKp3 * f;
                if (Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE || Math.abs(f4) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                    return null;
                }
                if ((f4 * f4) + (f3 * f3) + (f2 * f2) >= 1.0E-20f) {
                    try {
                        qTFpCLH = LjzdkTaiR(0, fArr);
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = null;
                    }
                    tCN3uD tcn3ud = (tCN3uD) qTFpCLH;
                    if (tcn3ud != null) {
                        H2ruV h2ruV2 = tcn3ud.whjgU;
                        float f5 = (h2ruV2.ezDzCv6 * f4) + (h2ruV2.whjgU * f3) + (h2ruV2.f6rOkeW * f2);
                        H2ruV h2ruV3 = tcn3ud.ezDzCv6;
                        float f6 = (h2ruV3.ezDzCv6 * f4) + (h2ruV3.whjgU * f3) + (h2ruV3.f6rOkeW * f2);
                        H2ruV h2ruV4 = tcn3ud.ul9uLJUM;
                        float UI_f7 = (h2ruV4.ezDzCv6 * f4) + (h2ruV4.whjgU * f3) + (h2ruV4.f6rOkeW * f2);
                        if (Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                            return null;
                        }
                        try {
                            sqrt = (float) Math.sqrt((UI_f7 * UI_f7) + (f6 * f6) + (f5 * f5));
                        } catch (Throwable th2) {
                            qTFpCLH2 = new DataModel_QTFpCLH(th2);
                        }
                        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
                            throw new IllegalArgumentException("Degenerate model normal");
                        }
                        float f8 = 1.0f / sqrt;
                        qTFpCLH2 = new H2ruV(f5 * f8, f6 * f8, UI_f7 * f8);
                        return (H2ruV) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
                    }
                }
            }
        }
        return null;
    }

    public static H2ruV Je7HgT(double[] dArr, H2ruV h2ruV) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        double d5 = h2ruV.f6rOkeW;
        double d6 = h2ruV.whjgU;
        double d7 = h2ruV.ezDzCv6;
        double f6rOkeW = lwH0w.f6rOkeW(d3, d6, d2 * d7, 2.0d);
        double f6rOkeW2 = lwH0w.f6rOkeW(d, d7, d3 * d5, 2.0d);
        double f6rOkeW3 = lwH0w.f6rOkeW(d2, d5, d * d6, 2.0d);
        return new H2ruV((float) x81uH1X.nccOKIk2y(d3, f6rOkeW2, d2 * f6rOkeW3, (d4 * f6rOkeW) + d5), (float) x81uH1X.nccOKIk2y(d, f6rOkeW3, d3 * f6rOkeW, (d4 * f6rOkeW2) + d6), (float) x81uH1X.nccOKIk2y(d2, f6rOkeW, d * f6rOkeW2, (d4 * f6rOkeW3) + d7));
    }

    public static void K9OlLG(String str) {
        Object qTFpCLH;
        File file = new File(str);
        if (file.exists()) {
            try {
                qTFpCLH = Boolean.valueOf(GQ54eJClC.Jtx7w0m(file));
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            Object obj = Boolean.FALSE;
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = obj;
            }
            if (((Boolean) qTFpCLH).booleanValue()) {
                file.exists();
            }
        }
    }

    public static tCN3uD LjzdkTaiR(int i, float[] fArr) {
        fArr.getClass();
        int i2 = i * 16;
        float f = fArr[i2];
        float f2 = fArr[i2 + 1];
        float f3 = fArr[i2 + 2];
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float sqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Degenerate model normal");
            return null;
        }
        float f4 = 1.0f / sqrt;
        H2ruV h2ruV = new H2ruV(f * f4, f2 * f4, f3 * f4);
        float f5 = fArr[4 + i2];
        float f6 = fArr[i2 + 5];
        float UI_f7 = fArr[i2 + 6];
        if (Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        H2ruV l844Z = h2ruV.l844Z((h2ruV.ezDzCv6 * UI_f7) + (h2ruV.whjgU * f6) + (h2ruV.f6rOkeW * f5));
        H2ruV UgSSdblux = new H2ruV(f5 - l844Z.f6rOkeW, f6 - l844Z.whjgU, UI_f7 - l844Z.ezDzCv6).UgSSdblux();
        return new tCN3uD(new H2ruV(fArr[i2 + 12], fArr[i2 + 13], fArr[i2 + 14]), h2ruV, UgSSdblux, h2ruV.whjgU(UgSSdblux));
    }

    public static boolean LyrUgTu(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        int i = 0;
        int i2 = 0;
        while (i < bArr.length && i2 < bArr2.length) {
            int i3 = i + 1;
            int i4 = bArr[i] & 255;
            if (i4 < 128) {
                int i5 = i4 + 1;
                i = i3 + i5;
                if (i > bArr.length) {
                    break;
                }
                int min = Math.min(i5, bArr2.length - i2);
                vgE25n5N.UhKhm3qDn(i2, i3, i3 + min, bArr, bArr2);
                i2 += min;
            } else {
                if (i3 >= bArr.length) {
                    break;
                }
                i += 2;
                byte Ads_b = bArr[i3];
                int min2 = Math.min(i4 - 125, bArr2.length - i2) + i2;
                Arrays.fill(bArr2, i2, min2, Ads_b);
                i2 = min2;
            }
        }
        return i2 == bArr2.length;
    }

    public static boolean M2b6zB(String str, byte[] bArr) {
        Object qTFpCLH;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            GQ54eJClC.Kw4VCW3(file, bArr);
            qTFpCLH = Boolean.TRUE;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
        return ((Boolean) qTFpCLH).booleanValue();
    }

    public static BeJiz NypfFTf(String str) {
        str.getClass();
        boolean nRQYckxJL = FrFCZD.nRQYckxJL(str);
        if (nRQYckxJL) {
            str = FrFCZD.VIhQS3(1, str);
        }
        int OR3ZV9Ue = FrFCZD.OR3ZV9Ue(str, '/');
        if (OR3ZV9Ue <= 0 || OR3ZV9Ue == str.length() - 1) {
            return null;
        }
        String substring = str.substring(0, OR3ZV9Ue);
        String substring2 = str.substring(OR3ZV9Ue + 1);
        if (substring.length() > 64 || substring2.length() > 64) {
            return null;
        }
        for (int i = 0; i < substring.length(); i++) {
            char charAt = substring.charAt(i);
            if (!Character.isLetterOrDigit(charAt) && charAt != '-' && charAt != '_') {
                return null;
            }
        }
        if (substring2.equals("$on")) {
            if (nRQYckxJL) {
                return new BeJiz(substring, substring2, true);
            }
            return null;
        }
        for (int i2 = 0; i2 < substring2.length(); i2++) {
            char charAt2 = substring2.charAt(i2);
            if (!Character.isLetterOrDigit(charAt2) && charAt2 != '_') {
                return null;
            }
        }
        return new BeJiz(substring, substring2, nRQYckxJL);
    }

    public static final void Nz1TwXGk(ArrayList arrayList, File file, String str) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                String name = str.length() == 0 ? file2.getName() : v9PYFr2V.ETXmI(str, "/", file2.getName());
                if (file2.isDirectory()) {
                    name.getClass();
                    Nz1TwXGk(arrayList, file2, name);
                } else if (file2.isFile()) {
                    arrayList.add(name);
                }
            }
        }
    }

    public static byte[] O6GpiiET(byte[] bArr) {
        int i;
        int length = bArr.length;
        To5tjQ to5tjQ = new To5tjQ((length / 8) + 16, 1);
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = -1;
        int i2 = 0;
        while (i2 < length) {
            byte Ads_b = bArr[i2];
            int i3 = 1;
            while (true) {
                i = i2 + i3;
                if (i >= length || i3 >= 130 || bArr[i] != Ads_b) {
                    break;
                }
                i3++;
            }
            if (i3 >= 3) {
                v1apS(xfipftt, to5tjQ, bArr, i2);
                to5tjQ.f6rOkeW(i3 + Token.CONTINUE);
                to5tjQ.f6rOkeW(Ads_b);
            } else if (xfipftt.ADIKda < 0) {
                xfipftt.ADIKda = i2;
            }
            i2 = i;
        }
        v1apS(xfipftt, to5tjQ, bArr, length);
        return Arrays.copyOf(to5tjQ.AAWjF6fH, to5tjQ.QVd7WzeM);
    }

    public static H2ruV QVd7WzeM(int i, float[] fArr) {
        int i2 = i * 4;
        return new H2ruV(fArr[i2], fArr[i2 + 1], fArr[i2 + 2]);
    }

    public static float QsFrG(hykPaUvU hykpauvu, wrznDVW wrzndvw, long j) {
        hykpauvu.getClass();
        List UgSSdblux = hykpauvu.UgSSdblux(wrzndvw.f6rOkeW, "time:remap");
        if (UgSSdblux.size() < 2) {
            return 1.0f;
        }
        long j2 = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(UgSSdblux)).AAWjF6fH;
        long j3 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(UgSSdblux)).AAWjF6fH;
        if (j3 - j2 >= 40) {
            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j, j2 + 20, j3 - 20);
            float ABtCvv = (ABtCvv(hykpauvu, wrzndvw, BeCsUfuE + 20) - ABtCvv(hykpauvu, wrzndvw, BeCsUfuE - 20)) / 40.0f;
            if (Math.abs(ABtCvv) <= Float.MAX_VALUE) {
                return ABtCvv;
            }
            return 1.0f;
        }
        if (UgSSdblux.size() < 2) {
            return 1.0f;
        }
        float f = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(UgSSdblux)).AAWjF6fH - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(UgSSdblux)).AAWjF6fH;
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return 1.0f;
        }
        float f2 = (((AXn6vn2N) BVWVeKmIb.Kw4VCW3(UgSSdblux)).QVd7WzeM - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(UgSSdblux)).QVd7WzeM) / f;
        if (Math.abs(f2) <= Float.MAX_VALUE) {
            return f2;
        }
        return 1.0f;
    }

    public static H2ruV UhKhm3qDn(float[] fArr, H2ruV h2ruV) {
        fArr.getClass();
        h2ruV.getClass();
        H2ruV qLct9R1Ik2 = qLct9R1Ik(fArr, h2ruV);
        float f = fArr[12];
        float f2 = fArr[13];
        float f3 = fArr[14];
        if (Math.abs(f) <= Float.MAX_VALUE && Math.abs(f2) <= Float.MAX_VALUE && Math.abs(f3) <= Float.MAX_VALUE) {
            return new H2ruV(qLct9R1Ik2.f6rOkeW + f, qLct9R1Ik2.whjgU + f2, qLct9R1Ik2.ezDzCv6 + f3);
        }
        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x011c, code lost:
    
        if (r30.f6rOkeW(r25, r13) != true) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_wD4niY6G VIhQS3(Timeline_CIEeezFy cIEeezFy, String str, AQxJ86p36 aQxJ86p36, String str2, long j, Timeline_DK9QFO dk9qfo) {
        Ary37 ary37;
        z55NQeg z55nqeg;
        byduVZTB byduvztb;
        int i = 0;
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 0);
        str.getClass();
        aQxJ86p36.getClass();
        LinkedHashMap linkedHashMap = aQxJ86p36.whjgU;
        str2.getClass();
        PoseTrack_gUo9vfan HFMOOd6dn = HFMOOd6dn(cIEeezFy, str);
        if (HFMOOd6dn == null || (ary37 = (Ary37) linkedHashMap.get(str2)) == null) {
            return null;
        }
        ArrayList AAWjF6fH2 = AAWjF6fH(str2);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(AAWjF6fH2, 10));
        int size = AAWjF6fH2.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            String str3 = (String) AAWjF6fH2.get(i2);
            List list = Model3D_mH4x0fxI.f6rOkeW;
            str3.getClass();
            DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str3);
            if (vm8bbaTX != null) {
                String str4 = (String) vm8bbaTX.ADIKda;
                char charValue = ((Character) vm8bbaTX.AAWjF6fH).charValue();
                if (linkedHashMap.containsKey(str4)) {
                    H2ruV h2ruV = (H2ruV) HFMOOd6dn.rGxYDgGQl.get(str4);
                    if (h2ruV == null) {
                        h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    }
                    float f = charValue != 'x' ? charValue != 'y' ? h2ruV.ezDzCv6 : h2ruV.whjgU : h2ruV.f6rOkeW;
                    byduvztb = new byduVZTB(f, Math.min(-720.0f, f), Math.max(720.0f, f), Token.CATCH, str3, str4, x81uH1X.AAWjF6fH("rotation.", charValue));
                    byduvztb.getClass();
                    arrayList.add(Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(qf9sqxl, str, byduvztb, j, dk9qfo)));
                    i2 = i3;
                }
            }
            byduvztb = null;
            byduvztb.getClass();
            arrayList.add(Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(qf9sqxl, str, byduvztb, j, dk9qfo)));
            i2 = i3;
        }
        H2ruV h2ruV2 = new H2ruV(((Number) arrayList.get(0)).floatValue(), ((Number) arrayList.get(1)).floatValue(), ((Number) arrayList.get(2)).floatValue());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size2 = AAWjF6fH2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj = AAWjF6fH2.get(i4);
            i4++;
            String str5 = (String) obj;
            Map map = (Map) cIEeezFy.nccOKIk2y.get(str5);
            if (map == null || (z55nqeg = (z55NQeg) map.get(str)) == null || !z55nqeg.ezDzCv6()) {
                linkedHashSet.add(obj);
            }
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size3 = AAWjF6fH2.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj2 = AAWjF6fH2.get(i5);
            i5++;
            if (!qf9sqxl.UgSSdblux(str, (String) obj2).isEmpty()) {
                linkedHashSet2.add(obj2);
            }
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        int size4 = AAWjF6fH2.size();
        while (i < size4) {
            Object obj3 = AAWjF6fH2.get(i);
            i++;
            List UgSSdblux = qf9sqxl.UgSSdblux(str, (String) obj3);
            if (!UgSSdblux.isEmpty()) {
                Iterator it = UgSSdblux.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((AXn6vn2N) it.next()).AAWjF6fH == j) {
                        linkedHashSet3.add(obj3);
                        break;
                    }
                }
            }
        }
        return new PoseTrack_wD4niY6G(ary37, h2ruV2, linkedHashSet, linkedHashSet2, linkedHashSet3);
    }

    public static float VqSO4Lt(float[] fArr) {
        fArr.getClass();
        H2ruV whjgU = QVd7WzeM(1, fArr).whjgU(QVd7WzeM(2, fArr));
        H2ruV QVd7WzeM2 = QVd7WzeM(0, fArr);
        return (QVd7WzeM2.ezDzCv6 * whjgU.ezDzCv6) + (QVd7WzeM2.whjgU * whjgU.whjgU) + (QVd7WzeM2.f6rOkeW * whjgU.f6rOkeW);
    }

    public static final H2ruV YjE2wtb2(float f, H2ruV h2ruV, H2ruV h2ruV2) {
        H2ruV ezDzCv6 = h2ruV2.ezDzCv6(h2ruV.l844Z(wDcZsq(h2ruV2, h2ruV)));
        float sqrt = (float) Math.sqrt(wDcZsq(ezDzCv6, ezDzCv6));
        if (sqrt > f) {
            return ezDzCv6.l844Z(1.0f / sqrt);
        }
        return null;
    }

    public static nqDRk efpUr(yNf4kkN ynf4kkn, long j, long j2, float f, dLG4I dlg4i, int i) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint.Join join;
        dLG4I dlg4i2 = (i & 32) != 0 ? H7oSE.wZgCypW : dlg4i;
        float ezDzCv6 = XVlhE5l1x.ezDzCv6(ynf4kkn, f);
        Zp39t zp39t = ynf4kkn.rj2oTU;
        p6aM5 f6rOkeW = oyfZxCmGD.f6rOkeW(ynf4kkn);
        Paint paint4 = null;
        if (XVlhE5l1x.whjgU(ynf4kkn)) {
            paint = nccOKIk2y(ynf4kkn, f6rOkeW != null ? FLGa5.whjgU : j, f);
        } else {
            paint = null;
        }
        if (ezDzCv6 > TimelineKeyframeEngine.ezDzCv6) {
            paint2 = nccOKIk2y(ynf4kkn, j2, f);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(ezDzCv6);
            int i2 = hzJkMl6k.f6rOkeW[ynf4kkn.rGxYDgGQl.ordinal()];
            if (i2 == 1) {
                join = Paint.Join.ROUND;
            } else if (i2 == 2) {
                join = Paint.Join.MITER;
            } else {
                if (i2 != 3) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                join = Paint.Join.BEVEL;
            }
            paint2.setStrokeJoin(join);
            paint2.setStrokeMiter(4.0f);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            if (zp39t == Zp39t.INSIDE) {
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            }
        } else {
            paint2 = null;
        }
        boolean Ads_z = paint2 != null && zp39t == Zp39t.INSIDE;
        if (paint2 != null && paint == null && zp39t == Zp39t.OUTSIDE) {
            paint3 = nccOKIk2y(ynf4kkn, FLGa5.whjgU, f);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        } else {
            paint3 = null;
        }
        Paint nccOKIk2y2 = Ads_z ? nccOKIk2y(ynf4kkn, FLGa5.whjgU, f) : null;
        if (Ads_z && paint != null) {
            paint4 = new Paint(paint);
            paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        }
        return new nqDRk(paint2, paint, paint3, EffectDef_lr.NypfFTf(ynf4kkn, f) + EffectDef_p54LN8d.j8bBm6Bc(ynf4kkn.whjgU * f * 0.25f, 1.0f, 256.0f), f6rOkeW, dlg4i2, zp39t, nccOKIk2y2, paint4);
    }

    public static G47j96X j8bBm6Bc(wrznDVW wrzndvw, float f) {
        float wG8XtF2;
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (bR5hKZl9 instanceof yNf4kkN) {
            wG8XtF2 = EffectDef_lr.udFZ2CUi((yNf4kkN) bR5hKZl9, f);
        } else if (bR5hKZl9 instanceof dqe5KkZ) {
            dqe5KkZ dqe5kkz = (dqe5KkZ) bR5hKZl9;
            yToyNaXI ytoynaxi = dqe5kkz.f6rOkeW;
            yToyNaXI ytoynaxi2 = yToyNaXI.LINE;
            float f2 = dqe5kkz.ul9uLJUM;
            if (ytoynaxi == ytoynaxi2) {
                if (f2 < 2.0f) {
                    f2 = 2.0f;
                }
            } else if (f2 <= TimelineKeyframeEngine.ezDzCv6 || (dqe5kkz.ezDzCv6 >>> 24) == 0) {
                f2 = 0.0f;
            }
            if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                wG8XtF2 = (f2 / 2.0f) + 1.0f;
            }
            wG8XtF2 = 0.0f;
        } else {
            if (bR5hKZl9 instanceof I3SCFW) {
                wG8XtF2 = EffectDef_lpDEzQ097.wG8XtF((I3SCFW) bR5hKZl9);
            }
            wG8XtF2 = 0.0f;
        }
        float f3 = -wG8XtF2;
        return new G47j96X(f3, f3, f6rOkeW.whjgU() + wG8XtF2, f6rOkeW.f6rOkeW() + wG8XtF2);
    }

    public static final float jFnKp(H2ruV h2ruV, H2ruV h2ruV2) {
        return (h2ruV.ezDzCv6 * h2ruV2.ezDzCv6) + (h2ruV.whjgU * h2ruV2.whjgU) + (h2ruV.f6rOkeW * h2ruV2.f6rOkeW);
    }

    public static double[] kYyJL6z(H2ruV h2ruV, H2ruV h2ruV2, H2ruV h2ruV3) {
        double[] oi1me3gJ;
        h2ruV.getClass();
        double[] oi1me3gJ2 = oi1me3gJ(h2ruV);
        if (oi1me3gJ2 != null && (oi1me3gJ = oi1me3gJ(h2ruV2)) != null) {
            double d = oi1me3gJ2[0];
            double d2 = oi1me3gJ[0];
            double d3 = oi1me3gJ2[1];
            double d4 = oi1me3gJ[1];
            double d5 = oi1me3gJ2[2];
            double d6 = oi1me3gJ[2];
            double d7 = (d5 * d6) + (d3 * d4) + (d * d2) + 1.0d;
            if (d7 > 1.0E-6d) {
                double d8 = (d3 * d6) - (d5 * d4);
                double Ads_d9 = (d5 * d2) - (d6 * d);
                double Graphics_d10 = (d * d4) - (d3 * d2);
                double sqrt = Math.sqrt((d7 * d7) + (Graphics_d10 * Graphics_d10) + (Ads_d9 * Ads_d9) + (d8 * d8));
                return new double[]{d8 / sqrt, Ads_d9 / sqrt, Graphics_d10 / sqrt, d7 / sqrt};
            }
            double[] u7AVZt52 = u7AVZt5(oi1me3gJ2, h2ruV3 != null ? oi1me3gJ(h2ruV3) : null);
            if (u7AVZt52 == null) {
                u7AVZt52 = u7AVZt5(oi1me3gJ2, Math.abs(oi1me3gJ2[0]) < 0.9d ? new double[]{1.0d, 0.0d, 0.0d} : new double[]{0.0d, 1.0d, 0.0d});
                if (u7AVZt52 == null) {
                    Analytics_hLre3N.wZgCypW("Required value was null.");
                    return null;
                }
            }
            return new double[]{u7AVZt52[0], u7AVZt52[1], u7AVZt52[2], 0.0d};
        }
        return new double[]{0.0d, 0.0d, 0.0d, 1.0d};
    }

    public static String lfEweIeJ(String str, String str2, boolean Ads_z) {
        str.getClass();
        str2.getClass();
        return Ads_z ? cJndfciT.VqSO4Lt(str, "/", str2, "#") : v9PYFr2V.ETXmI(str, "/", str2);
    }

    public static void nRQYckxJL(H2ruV h2ruV, float[] fArr, int i) {
        h2ruV.getClass();
        fArr.getClass();
        float f = h2ruV.f6rOkeW * 0.017453292f;
        float f2 = h2ruV.whjgU * 0.017453292f;
        float f3 = h2ruV.ezDzCv6 * 0.017453292f;
        double d = f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        double d2 = f2;
        float cos2 = (float) Math.cos(d2);
        float sin2 = (float) Math.sin(d2);
        double d3 = f3;
        float cos3 = (float) Math.cos(d3);
        float sin3 = (float) Math.sin(d3);
        Arrays.fill(fArr, i, i + 16, TimelineKeyframeEngine.ezDzCv6);
        fArr[i] = cos3 * cos2;
        fArr[i + 1] = sin3 * cos2;
        fArr[i + 2] = -sin2;
        float f4 = cos3 * sin2;
        fArr[i + 4] = (f4 * sin) - (sin3 * cos);
        float f5 = sin2 * sin3;
        fArr[i + 5] = (cos3 * cos) + (f5 * sin);
        fArr[i + 6] = cos2 * sin;
        fArr[i + 8] = (sin3 * sin) + (f4 * cos);
        fArr[i + 9] = (f5 * cos) - (cos3 * sin);
        fArr[i + 10] = cos2 * cos;
        fArr[i + 15] = 1.0f;
    }

    public static Paint nccOKIk2y(yNf4kkN ynf4kkn, long j, float f) {
        float f2 = ynf4kkn.whjgU;
        int i = 1;
        Paint paint = new Paint(1);
        gchGcLaB gchgclab = ynf4kkn.UgSSdblux;
        boolean Ads_z = gchgclab.whjgU() >= 600;
        boolean z2 = ynf4kkn.yzolvGg == GaJFt2E.ITALIC;
        Context context = aXXR203aB.f6rOkeW;
        Typeface whjgU = aXXR203aB.whjgU(ynf4kkn.AAWjF6fH);
        if (whjgU == null) {
            whjgU = Typeface.DEFAULT;
        }
        if (Ads_z && z2) {
            i = 3;
        } else if (!Ads_z) {
            i = z2 ? 2 : 0;
        }
        int whjgU2 = gchgclab.whjgU();
        if (whjgU2 != 400 && whjgU2 != 700 && Build.VERSION.SDK_INT >= 28) {
            whjgU = Typeface.create(whjgU, whjgU2, z2);
        } else if (i != 0) {
            whjgU = Typeface.create(whjgU, i);
        }
        paint.setTypeface(whjgU);
        paint.setTextSize(f * f2);
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        if (f2 > TimelineKeyframeEngine.ezDzCv6) {
            f3 = ynf4kkn.ETXmI / f2;
        }
        paint.setLetterSpacing(f3);
        paint.setFontFeatureSettings("liga 0, clig 0, dlig 0");
        paint.setColor(Timeline_an1.nRQYckxJL(j));
        return paint;
    }

    public static final float[] nxY6Wnl(wCoRN wcorn, int i) {
        int i2 = i * 16;
        float[] fArr = (float[]) wcorn.wZgCypW;
        float f = fArr[i2];
        float f2 = fArr[i2 + 1];
        float f3 = fArr[i2 + 2];
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float sqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Degenerate model normal");
            return null;
        }
        float f4 = 1.0f / sqrt;
        H2ruV h2ruV = new H2ruV(f * f4, f2 * f4, f3 * f4);
        float[] fArr2 = (float[]) wcorn.wZgCypW;
        float f5 = fArr2[4 + i2];
        float f6 = fArr2[i2 + 5];
        float UI_f7 = fArr2[i2 + 6];
        if (Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f8 = h2ruV.f6rOkeW;
        float Ads_f9 = h2ruV.whjgU;
        float f10 = h2ruV.ezDzCv6;
        H2ruV l844Z = h2ruV.l844Z((f10 * UI_f7) + (Ads_f9 * f6) + (f8 * f5));
        H2ruV UgSSdblux = new H2ruV(f5 - l844Z.f6rOkeW, f6 - l844Z.whjgU, UI_f7 - l844Z.ezDzCv6).UgSSdblux();
        H2ruV whjgU = h2ruV.whjgU(UgSSdblux);
        return new float[]{f8, Ads_f9, f10, TimelineKeyframeEngine.ezDzCv6, UgSSdblux.f6rOkeW, UgSSdblux.whjgU, UgSSdblux.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, whjgU.f6rOkeW, whjgU.whjgU, whjgU.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    }

    public static double[] oi1me3gJ(H2ruV h2ruV) {
        double d = h2ruV.f6rOkeW;
        double d2 = h2ruV.whjgU;
        double d3 = h2ruV.ezDzCv6;
        double sqrt = Math.sqrt((d3 * d3) + (d2 * d2) + (d * d));
        if (sqrt > 1.0E-12d) {
            return new double[]{d / sqrt, d2 / sqrt, d3 / sqrt};
        }
        return null;
    }

    public static YgQpSj pCMOplmOO(Timeline_CIEeezFy cIEeezFy, String str, AQxJ86p36 aQxJ86p36, long j, boolean Ads_z, Timeline_DK9QFO dk9qfo) {
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 0);
        str.getClass();
        aQxJ86p36.getClass();
        if (j >= 0 && HFMOOd6dn(cIEeezFy, str) != null) {
            return new YgQpSj(Analytics_js1.LyrUgTu(cIEeezFy, str, j, qf9sqxl, dk9qfo, null, Ads_z, 32), aQxJ86p36);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static H2ruV qLct9R1Ik(float[] fArr, H2ruV h2ruV) {
        fArr.getClass();
        h2ruV.getClass();
        return QVd7WzeM(0, fArr).l844Z(h2ruV.f6rOkeW).ul9uLJUM(QVd7WzeM(1, fArr).l844Z(h2ruV.whjgU)).ul9uLJUM(QVd7WzeM(2, fArr).l844Z(h2ruV.ezDzCv6));
    }

    public static float[] rDKpR1(float[] fArr) {
        float VqSO4Lt2 = VqSO4Lt(fArr);
        if (Math.abs(VqSO4Lt2) <= 1.0E-10f) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(QVd7WzeM(1, fArr).whjgU(QVd7WzeM(2, fArr)), QVd7WzeM(2, fArr).whjgU(QVd7WzeM(0, fArr)), QVd7WzeM(0, fArr).whjgU(QVd7WzeM(1, fArr)));
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
        Iterator it = w1oFEcp8.iterator();
        while (it.hasNext()) {
            arrayList.add(((H2ruV) it.next()).l844Z(1.0f / VqSO4Lt2));
        }
        float[] fArr2 = {((H2ruV) arrayList.get(0)).f6rOkeW, ((H2ruV) arrayList.get(1)).f6rOkeW, ((H2ruV) arrayList.get(2)).f6rOkeW, TimelineKeyframeEngine.ezDzCv6, ((H2ruV) arrayList.get(0)).whjgU, ((H2ruV) arrayList.get(1)).whjgU, ((H2ruV) arrayList.get(2)).whjgU, TimelineKeyframeEngine.ezDzCv6, ((H2ruV) arrayList.get(0)).ezDzCv6, ((H2ruV) arrayList.get(1)).ezDzCv6, ((H2ruV) arrayList.get(2)).ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        float f = -fArr[12];
        float f2 = -fArr[13];
        float f3 = -fArr[14];
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        H2ruV ul9uLJUM = QVd7WzeM(0, fArr2).l844Z(f).ul9uLJUM(QVd7WzeM(1, fArr2).l844Z(f2)).ul9uLJUM(QVd7WzeM(2, fArr2).l844Z(f3));
        fArr2[12] = ul9uLJUM.f6rOkeW;
        fArr2[13] = ul9uLJUM.whjgU;
        fArr2[14] = ul9uLJUM.ezDzCv6;
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float rGxYDgGQl(hykPaUvU hykpauvu, String str, String str2, uPO8W upo8w, long j, Timeline_DK9QFO dk9qfo) {
        hykPaUvU hykpauvu2;
        String str3;
        uPO8W upo8w2;
        float f;
        Float f2;
        Double d;
        String str4 = str;
        hykpauvu.getClass();
        str4.getClass();
        str2.getClass();
        upo8w.getClass();
        float f3 = upo8w.l844Z;
        float f4 = upo8w.ul9uLJUM;
        String str5 = upo8w.f6rOkeW;
        if (dk9qfo != null) {
            String yzolvGg2 = x81uH1X.yzolvGg(str5, "fx:", str2, ":", str5);
            z55NQeg z55nqeg = (z55NQeg) dk9qfo.whjgU.invoke(str4, yzolvGg2);
            if (z55nqeg != null) {
                z55NQeg z55nqeg2 = z55nqeg.ezDzCv6() ? z55nqeg : null;
                if (z55nqeg2 != null) {
                    float rGxYDgGQl2 = rGxYDgGQl(hykpauvu, str4, str2, upo8w, j, null);
                    str4 = str4;
                    hykpauvu2 = hykpauvu;
                    str3 = str2;
                    List whjgU = dk9qfo.whjgU(hykpauvu2, str4, yzolvGg2, z55nqeg2, j, Timeline_xc1.LjzdkTaiR(Double.valueOf(rGxYDgGQl2)), BVWVeKmIb.pKfbhz1(hykpauvu2.UgSSdblux(str4, yzolvGg2), new hmdnWs(9)), new UI_vCrHxP(hykpauvu2, str4, str2, upo8w, 25));
                    if (whjgU != null && (d = (Double) BVWVeKmIb.Jtx7w0m(whjgU)) != null) {
                        f2 = Float.valueOf((float) d.doubleValue());
                        if (f2 != null) {
                            return EffectDef_p54LN8d.j8bBm6Bc(f2.floatValue(), f4, f3);
                        }
                    }
                    f2 = null;
                    if (f2 != null) {
                    }
                }
            }
            hykpauvu2 = hykpauvu;
            str3 = str2;
            f2 = null;
            if (f2 != null) {
            }
        } else {
            hykpauvu2 = hykpauvu;
            str3 = str2;
        }
        List UgSSdblux = hykpauvu2.UgSSdblux(str4, x81uH1X.yzolvGg(str5, "fx:", str3, ":", str5));
        Float f6rOkeW = hykpauvu2.f6rOkeW(str4, str3, str5);
        if (f6rOkeW != null) {
            f = f6rOkeW.floatValue();
            upo8w2 = upo8w;
        } else {
            upo8w2 = upo8w;
            f = upo8w2.ezDzCv6;
        }
        if (upo8w2.QVd7WzeM) {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
            Iterator it = UgSSdblux.iterator();
            while (it.hasNext()) {
                arrayList.add(AXn6vn2N.f6rOkeW((AXn6vn2N) it.next(), null, 0L, TimelineKeyframeEngine.ezDzCv6, d24Zke.HOLD, null, null, 0, null, null, null, null, 2039));
            }
            UgSSdblux = arrayList;
        }
        return EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux, j, f), f4, f3);
    }

    public static void rinpGNjq6(float[] fArr, int i, double[] dArr) {
        fArr.getClass();
        int i2 = 0;
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        double d5 = d2 * d2;
        double d6 = d3 * d3;
        double d7 = 1.0d - ((d5 + d6) * 2.0d);
        double d8 = d * d2;
        double Ads_d9 = d3 * d4;
        double Graphics_d10 = (d8 - Ads_d9) * 2.0d;
        double UI_d11 = d * d3;
        double d12 = d2 * d4;
        double d13 = (UI_d11 + d12) * 2.0d;
        double d14 = (d8 + Ads_d9) * 2.0d;
        double d15 = d * d;
        double d16 = 1.0d - ((d15 + d6) * 2.0d);
        double d17 = d2 * d3;
        double d18 = d * d4;
        double d19 = (d17 - d18) * 2.0d;
        double d20 = (UI_d11 - d12) * 2.0d;
        double d21 = (d17 + d18) * 2.0d;
        double UI_d22 = 1.0d - ((d15 + d5) * 2.0d);
        for (int i3 = 3; i2 < i3; i3 = 3) {
            int i4 = (i2 * 4) + i;
            double d23 = fArr[i4];
            int i5 = i4 + 1;
            double d24 = fArr[i5];
            int i6 = i4 + 2;
            int i7 = i2;
            double d25 = fArr[i6];
            fArr[i4] = (float) ((d13 * d25) + (Graphics_d10 * d24) + (d7 * d23));
            fArr[i5] = (float) ((d19 * d25) + (d16 * d24) + (d14 * d23));
            fArr[i6] = (float) ((UI_d22 * d25) + (d24 * d21) + (d23 * d20));
            i2 = i7 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0505 A[LOOP:1: B:169:0x0503->B:170:0x0505, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0518 A[LOOP:2: B:173:0x0516->B:174:0x0518, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x052b A[LOOP:3: B:177:0x0529->B:178:0x052b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x053e A[LOOP:4: B:181:0x053c->B:182:0x053e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0551 A[LOOP:5: B:185:0x054f->B:186:0x0551, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0564 A[LOOP:6: B:189:0x0562->B:190:0x0564, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0577 A[LOOP:7: B:193:0x0575->B:194:0x0577, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0650 A[LOOP:19: B:439:0x064e->B:440:0x0650, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x05ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void rj2oTU(GH189hEdB gH189hEdB, wrznDVW wrzndvw, Graphics_NMJWMwF nMJWMwF, umLoksz umloksz, dLG4I dlg4i, OeH2scV0n oeH2scV0n, VflyhM vflyhM, long j, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, int i) {
        int i2;
        p6aM5 p6am5;
        int i3;
        FvyDl fvyDl;
        ArrayList arrayList;
        float f;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        float floatValue;
        int i12;
        QM13DLl5f qM13DLl5f;
        ArrayList arrayList2;
        float[] fArr;
        TIe1hOChq tIe1hOChq;
        Matrix matrix;
        QM13DLl5f qM13DLl5f2;
        int i13;
        float[] fArr2;
        float[] fArr3;
        float f2;
        Matrix matrix2;
        float f3;
        float f4;
        float f5;
        float f6;
        float UI_f7;
        int i14;
        int i15;
        QM13DLl5f qM13DLl5f3;
        float f8;
        char charAt;
        CxyMMlU cxyMMlU;
        nqDRk nqdrk;
        QM13DLl5f qM13DLl5f4;
        List list;
        ArrayList arrayList3;
        Iterator it;
        int i16;
        int i17;
        int i18;
        int i19;
        Matrix matrix3;
        float[] fArr4;
        CxyMMlU[] cxyMMlUArr;
        int i20;
        String str2;
        float Ads_f9;
        float f10;
        int DataModel_i21;
        char c;
        long j2;
        Bitmap whjgU;
        long j3;
        long j4;
        gH189hEdB.getClass();
        wrzndvw.getClass();
        nMJWMwF.getClass();
        umloksz.getClass();
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        float whjgU2 = f6rOkeW.whjgU();
        float f6rOkeW2 = f6rOkeW.f6rOkeW();
        if (whjgU2 <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2 <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (bR5hKZl9 instanceof uPkbNEF) {
            return;
        }
        rt0wCs rt0wcs = null;
        r19 = null;
        nyPG7 nypg7 = null;
        rt0wcs = null;
        if ((bR5hKZl9 instanceof dqe5KkZ) || (bR5hKZl9 instanceof I3SCFW) || (bR5hKZl9 instanceof osrqzj57)) {
            gH189hEdB.getClass();
            bR5hKZl9.getClass();
            if (bR5hKZl9 instanceof dqe5KkZ) {
                dqe5KkZ dqe5kkz = (dqe5KkZ) bR5hKZl9;
                long j5 = dqe5kkz.ezDzCv6;
                long j6 = dqe5kkz.whjgU;
                long j7 = ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(j6)))).f6rOkeW;
                long j8 = ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(j5)))).f6rOkeW;
                yToyNaXI ytoynaxi = dqe5kkz.f6rOkeW;
                yToyNaXI ytoynaxi2 = yToyNaXI.LINE;
                float f11 = dqe5kkz.ul9uLJUM;
                if (ytoynaxi == ytoynaxi2) {
                    if (f11 < 2.0f) {
                        f11 = 2.0f;
                    }
                } else if (f11 <= TimelineKeyframeEngine.ezDzCv6 || (j5 >>> 24) == 0) {
                    f11 = 0.0f;
                }
                p6aM5 f6rOkeW3 = oyfZxCmGD.f6rOkeW(bR5hKZl9);
                LfEb3 VIhQS3 = f6rOkeW3 != null ? EffectDef_ts0.VIhQS3(f6rOkeW3, whjgU2, f6rOkeW2, dlg4i) : null;
                OEaAD ul9uLJUM = EffectDef_s4NUsDJA4.ul9uLJUM(dqe5kkz, whjgU2, f6rOkeW2);
                if (ul9uLJUM == null) {
                    float f12 = f6rOkeW2 / 2.0f;
                    long floatToRawIntBits = (Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(f12) & 4294967295L) | (Float.floatToRawIntBits(whjgU2) << 32);
                    if (VIhQS3 != null) {
                        gH189hEdB.OR3ZV9Ue(VIhQS3, floatToRawIntBits, floatToRawIntBits2, f11, (r17 & 64) != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                        return;
                    } else {
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j7, floatToRawIntBits, floatToRawIntBits2, f11, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        return;
                    }
                }
                if (VIhQS3 != null) {
                    GH189hEdB.tGbU5au(gH189hEdB, ul9uLJUM, VIhQS3, TimelineKeyframeEngine.ezDzCv6, null, 60);
                } else if ((j6 >>> 24) != 0) {
                    GH189hEdB.vw9q9qHLp(gH189hEdB, ul9uLJUM, j7, TimelineKeyframeEngine.ezDzCv6, null, 60);
                }
                if (f11 > TimelineKeyframeEngine.ezDzCv6) {
                    GH189hEdB.vw9q9qHLp(gH189hEdB, ul9uLJUM, j8, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f11, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                    return;
                }
                return;
            }
            if (!(bR5hKZl9 instanceof I3SCFW)) {
                if (bR5hKZl9 instanceof osrqzj57) {
                    p6aM5 f6rOkeW4 = oyfZxCmGD.f6rOkeW(bR5hKZl9);
                    if (f6rOkeW4 != null) {
                        GH189hEdB.KGq6Kc274(gH189hEdB, EffectDef_ts0.VIhQS3(f6rOkeW4, whjgU2, f6rOkeW2, dlg4i), 0L, (Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        return;
                    } else {
                        GH189hEdB.IexGxNR(gH189hEdB, ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(((osrqzj57) bR5hKZl9).f6rOkeW)))).f6rOkeW, 0L, (Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        return;
                    }
                }
                return;
            }
            I3SCFW i3scfw = (I3SCFW) bR5hKZl9;
            long j9 = i3scfw.l844Z;
            List LjzdkTaiR2 = EffectDef_lpDEzQ097.LjzdkTaiR(i3scfw);
            if (LjzdkTaiR2.isEmpty()) {
                return;
            }
            OEaAD EdgpIq = EffectDef_lpDEzQ097.EdgpIq(LjzdkTaiR2, i3scfw.UgSSdblux);
            p6aM5 f6rOkeW5 = oyfZxCmGD.f6rOkeW(bR5hKZl9);
            LfEb3 VIhQS32 = f6rOkeW5 != null ? EffectDef_ts0.VIhQS3(f6rOkeW5, whjgU2, f6rOkeW2, dlg4i) : null;
            if (i3scfw.ADIKda && !EffectDef_lpDEzQ097.JDp16(i3scfw)) {
                rt0wcs = EffectDef_lpDEzQ097.NypfFTf(i3scfw);
            }
            if (rt0wcs == null) {
                EffectDef_z3JbSK.pCMOplmOO(VIhQS32, gH189hEdB, EdgpIq, bR5hKZl9, dlg4i);
                if (EffectDef_lpDEzQ097.JDp16(i3scfw)) {
                    GH189hEdB.vw9q9qHLp(gH189hEdB, EffectDef_lpDEzQ097.UhKhm3qDn(i3scfw, LjzdkTaiR2), ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(j9)))).f6rOkeW, TimelineKeyframeEngine.ezDzCv6, null, 60);
                    return;
                }
                rt0wCs NypfFTf = EffectDef_lpDEzQ097.NypfFTf(i3scfw);
                if (NypfFTf != null) {
                    GH189hEdB.vw9q9qHLp(gH189hEdB, EdgpIq, ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(j9)))).f6rOkeW, TimelineKeyframeEngine.ezDzCv6, NypfFTf, 52);
                    return;
                }
                return;
            }
            long j10 = ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(j9)))).f6rOkeW;
            if ((i3scfw.ul9uLJUM >>> 24) != 0 || ((p6am5 = i3scfw.pCMOplmOO) != null && p6am5.f6rOkeW)) {
                GH189hEdB.vw9q9qHLp(gH189hEdB, EdgpIq, j10, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                EffectDef_z3JbSK.pCMOplmOO(VIhQS32, gH189hEdB, EdgpIq, bR5hKZl9, dlg4i);
                return;
            }
            UI_un0 krCyMP = gH189hEdB.krCyMP();
            long kYyJL6z2 = krCyMP.kYyJL6z();
            krCyMP.rGxYDgGQl().HFMOOd6dn();
            try {
                ((UI_UCRH6ME) krCyMP.AAWjF6fH).l844Z(EdgpIq, 0);
                GH189hEdB.vw9q9qHLp(gH189hEdB, EdgpIq, j10, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                return;
            } finally {
            }
        }
        int i22 = 5;
        if (bR5hKZl9 instanceof bDB2c) {
            Bitmap whjgU3 = nMJWMwF.whjgU(((bDB2c) bR5hKZl9).whjgU, umloksz, (int) Math.max(whjgU2, f6rOkeW2), new Graphics_e2XuJ(i22, oeH2scV0n));
            if (whjgU3 != null) {
                GH189hEdB.rinpGNjq6(gH189hEdB, new Graphics_d1CbL(whjgU3), 0L, 0L, 0L, (((int) whjgU2) << 32) | (((int) f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 0, 1006);
                return;
            } else {
                GH189hEdB.IexGxNR(gH189hEdB, FLGa5.ezDzCv6(FLGa5.ul9uLJUM, 0.3f), 0L, (Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return;
            }
        }
        long j11 = 0;
        char c2 = '\r';
        int i23 = 6;
        if (bR5hKZl9 instanceof FLGIkr) {
            if (hZG6iE92 != null) {
                j2 = ((Number) hZG6iE92.invoke(wrzndvw, Long.valueOf(j))).longValue();
                DataModel_i21 = i2;
                c = 4;
            } else {
                DataModel_i21 = i2;
                c = 4;
                j2 = (j - wrzndvw.pCMOplmOO) + ((FLGIkr) bR5hKZl9).UgSSdblux;
            }
            long j12 = j2;
            FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
            long j13 = fLGIkr.l844Z;
            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j12, 0L, j13 < 0 ? 0L : j13);
            if (hZG6iE9 == null || (whjgU = (Bitmap) hZG6iE9.invoke(fLGIkr.whjgU, Long.valueOf(BeCsUfuE))) == null) {
                String str3 = fLGIkr.pCMOplmOO;
                whjgU = str3 != null ? nMJWMwF.whjgU(str3, umloksz, (int) Math.max(whjgU2, f6rOkeW2), new Graphics_e2XuJ(i23, oeH2scV0n)) : null;
            }
            nyPG7 nypg72 = fLGIkr.ADIKda;
            if (nypg72 != null && nypg72.ezDzCv6()) {
                nypg7 = nypg72;
            }
            if (whjgU == null || nypg7 == null) {
                if (whjgU != null) {
                    GH189hEdB.rinpGNjq6(gH189hEdB, new Graphics_d1CbL(whjgU), 0L, 0L, 0L, (((int) whjgU2) << 32) | (((int) f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 0, 1006);
                    return;
                }
                GH189hEdB.IexGxNR(gH189hEdB, XcKdE5p6S.K9OlLG, 0L, (Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                long j14 = XcKdE5p6S.rDKpR1;
                GH189hEdB.IexGxNR(gH189hEdB, j14, 0L, (Float.floatToRawIntBits(whjgU2) << 32) | (Float.floatToRawIntBits(f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(2.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                float min = Math.min(whjgU2, f6rOkeW2) * 0.25f;
                if (min > 5.0f) {
                    OEaAD f6rOkeW6 = Z4fwu.f6rOkeW();
                    float f13 = whjgU2 / 2.0f;
                    float f14 = f6rOkeW2 / 2.0f;
                    float f15 = min / 2.0f;
                    float f16 = f13 - f15;
                    f6rOkeW6.AAWjF6fH(f16, f14 - f15);
                    f6rOkeW6.ADIKda(f13 + f15, f14);
                    f6rOkeW6.ADIKda(f16, f14 + f15);
                    f6rOkeW6.UgSSdblux();
                    GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW6, j14, TimelineKeyframeEngine.ezDzCv6, null, 60);
                    return;
                }
                return;
            }
            if (whjgU2 <= TimelineKeyframeEngine.ezDzCv6 || DataModel_i21 <= 0) {
                return;
            }
            float[] fArr5 = new float[6];
            nypg7.ul9uLJUM().f6rOkeW(BeCsUfuE, fArr5);
            float f17 = fArr5[0];
            float f18 = (fArr5[1] * whjgU2) / f6rOkeW2;
            float f19 = (fArr5[3] * f6rOkeW2) / whjgU2;
            float f20 = fArr5[c];
            float f21 = fArr5[2] * whjgU2;
            float f22 = fArr5[5] * f6rOkeW2;
            float f23 = (f17 * f20) - (f18 * f19);
            if (Math.abs(f23) < 1.0E-9f) {
                return;
            }
            float f24 = f20 / f23;
            float f25 = (-f18) / f23;
            float f26 = (-f19) / f23;
            float f27 = f17 / f23;
            float[] f6rOkeW7 = NpRM5k.f6rOkeW();
            f6rOkeW7[0] = f24;
            f6rOkeW7[c] = f25;
            f6rOkeW7[12] = -((f25 * f22) + (f24 * f21));
            f6rOkeW7[1] = f26;
            f6rOkeW7[5] = f27;
            f6rOkeW7[13] = -((f27 * f22) + (f26 * f21));
            UI_un0 krCyMP2 = gH189hEdB.krCyMP();
            long kYyJL6z3 = krCyMP2.kYyJL6z();
            krCyMP2.rGxYDgGQl().HFMOOd6dn();
            try {
                ((UI_UCRH6ME) krCyMP2.AAWjF6fH).pCMOplmOO(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, whjgU2, f6rOkeW2, 1);
                UI_un0 krCyMP3 = gH189hEdB.krCyMP();
                long kYyJL6z4 = krCyMP3.kYyJL6z();
                krCyMP3.rGxYDgGQl().HFMOOd6dn();
                try {
                    ((UI_un0) ((UI_UCRH6ME) krCyMP3.AAWjF6fH).AAWjF6fH).rGxYDgGQl().AAWjF6fH(f6rOkeW7);
                    j3 = kYyJL6z3;
                } catch (Throwable th) {
                    th = th;
                    j3 = kYyJL6z3;
                }
                try {
                    try {
                        GH189hEdB.rinpGNjq6(gH189hEdB, new Graphics_d1CbL(whjgU), 0L, 0L, 0L, (((int) whjgU2) << 32) | (((int) f6rOkeW2) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 0, 1006);
                        try {
                            krCyMP3.rGxYDgGQl().VqSO4Lt();
                            krCyMP3.rDKpR1(kYyJL6z4);
                            v9PYFr2V.kYyJL6z(krCyMP2, j3);
                        } catch (Throwable th2) {
                            th = th2;
                            j3 = j3;
                            v9PYFr2V.kYyJL6z(krCyMP2, j3);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j3 = j3;
                        j4 = kYyJL6z4;
                        try {
                            krCyMP3.rGxYDgGQl().VqSO4Lt();
                            krCyMP3.rDKpR1(j4);
                            throw th;
                        } catch (Throwable th4) {
                            th = th4;
                            v9PYFr2V.kYyJL6z(krCyMP2, j3);
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j4 = kYyJL6z4;
                    krCyMP3.rGxYDgGQl().VqSO4Lt();
                    krCyMP3.rDKpR1(j4);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                j3 = kYyJL6z3;
            }
        } else {
            int i24 = 4;
            wrznDVW wrzndvw2 = wrzndvw;
            if ((bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof CHcog) || (bR5hKZl9 instanceof xnXlp) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof p1HJVeMJ1) || (bR5hKZl9 instanceof WqvhZ9)) {
                return;
            }
            if (!(bR5hKZl9 instanceof yNf4kkN)) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            yNf4kkN ynf4kkn = (yNf4kkN) bR5hKZl9;
            if (vflyhM == null) {
                return;
            }
            yNf4kkN whjgU4 = ynf4kkn.whjgU();
            FvyDl fvyDl2 = whjgU4.HFMOOd6dn;
            List list2 = whjgU4.LyrUgTu;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : list2) {
                if (((Timeline_xsf5Ve8AE) obj).ul9uLJUM) {
                    arrayList4.add(obj);
                }
            }
            boolean JDp16 = Graphics_k91.JDp16(wrzndvw2);
            float RB9Whqf = gH189hEdB.RB9Whqf(EffectDef_swMCD5Wa.kYyJL6z(1));
            List list3 = XVlhE5l1x.f6rOkeW;
            long j15 = ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(whjgU4.ezDzCv6)))).f6rOkeW;
            boolean whjgU5 = XVlhE5l1x.whjgU(whjgU4);
            long j16 = ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(whjgU4.ul9uLJUM)))).f6rOkeW;
            float ezDzCv6 = XVlhE5l1x.ezDzCv6(whjgU4, RB9Whqf);
            float udFZ2CUi = EffectDef_lr.udFZ2CUi(whjgU4, RB9Whqf);
            p6aM5 f6rOkeW8 = oyfZxCmGD.f6rOkeW(whjgU4);
            WQyzhWFgF wQyzhWFgF = new WQyzhWFgF();
            wQyzhWFgF.whjgU = j15;
            wQyzhWFgF.f6rOkeW = whjgU5;
            wQyzhWFgF.UgSSdblux = j16;
            wQyzhWFgF.ul9uLJUM = ezDzCv6;
            wQyzhWFgF.l844Z = udFZ2CUi;
            wQyzhWFgF.HFMOOd6dn = f6rOkeW8;
            wQyzhWFgF.pCMOplmOO = dlg4i;
            wQyzhWFgF.ADIKda = Zp39t.OUTSIDE;
            wQyzhWFgF.ezDzCv6 = 1;
            Zp39t zp39t = whjgU4.rj2oTU;
            zp39t.getClass();
            wQyzhWFgF.ADIKda = zp39t;
            int i25 = ZwO7Ev.whjgU[whjgU4.rGxYDgGQl.ordinal()];
            if (i25 == 1) {
                i3 = 1;
            } else if (i25 == 2) {
                i3 = 0;
            } else {
                if (i25 != 3) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
                i3 = 2;
            }
            wQyzhWFgF.ezDzCv6 = i3;
            k9aSAXlAz jdqpC = Graphics_yhKfRoIU.jdqpC(whjgU4, j15, !arrayList4.isEmpty() || JDp16);
            if (arrayList4.isEmpty() && !JDp16) {
                QM13DLl5f f6rOkeW9 = VflyhM.f6rOkeW(vflyhM, whjgU4.f6rOkeW, jdqpC, Graphics_yhKfRoIU.efpUr(whjgU4), 988);
                float f28 = (int) (f6rOkeW9.ezDzCv6 >> 32);
                fvyDl2.getClass();
                switch (mVQWyj.f6rOkeW[fvyDl2.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        f10 = 0.0f;
                        break;
                    case 4:
                    case 5:
                        f10 = whjgU2 - f28;
                        break;
                    case 6:
                        f10 = (whjgU2 - f28) / 2.0f;
                        break;
                    default:
                        Analytics_hLre3N.ADIKda();
                        return;
                }
                long floatToRawIntBits3 = (Float.floatToRawIntBits(Graphics_yhKfRoIU.O6GpiiET(whjgU4, f6rOkeW2, (int) (r9 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
                BitmapEffectRenderer_Merged.LjzdkTaiR(gH189hEdB, whjgU4, f6rOkeW9, floatToRawIntBits3, RB9Whqf, dlg4i, new nPYtsYGf(15));
                BitmapEffectRenderer_Merged.kYyJL6z(floatToRawIntBits3, gH189hEdB, wQyzhWFgF, f6rOkeW9);
                return;
            }
            String str4 = whjgU4.f6rOkeW;
            int i26 = (int) whjgU2;
            if (i26 < 1) {
                i26 = 1;
            }
            long j17 = wrzndvw2.pCMOplmOO;
            long j18 = j - j17;
            long j19 = j18 < 0 ? 0L : j18;
            int i27 = i26;
            nqDRk efpUr2 = efpUr(whjgU4, j15, j16, RB9Whqf, dlg4i, 16);
            if (!JDp16) {
                wrzndvw2 = null;
            }
            if (str4.length() == 0) {
                return;
            }
            int length = str4.length();
            QM13DLl5f f6rOkeW10 = VflyhM.f6rOkeW(vflyhM, str4, jdqpC, Graphics_yhKfRoIU.efpUr(whjgU4), 988);
            k7lr2I k7lr2i = f6rOkeW10.whjgU;
            long j20 = f6rOkeW10.ezDzCv6;
            float f29 = i27;
            float f30 = (int) (j20 >> 32);
            fvyDl2.getClass();
            switch (mVQWyj.f6rOkeW[fvyDl2.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    fvyDl = fvyDl2;
                    arrayList = arrayList4;
                    f = 0.0f;
                    float f31 = (int) (j20 & 4294967295L);
                    float O6GpiiET2 = Graphics_yhKfRoIU.O6GpiiET(whjgU4, f6rOkeW2, f31);
                    efpUr2.ezDzCv6(f30, f31);
                    pv pvVar = ccO9W.f6rOkeW;
                    bVWC7MU ADIKda = ccO9W.ADIKda(str4, Graphics_yhKfRoIU.f8UnRI8(f6rOkeW10));
                    kYvkGUN kyvkgun = ADIKda.whjgU;
                    long DataModel_j21 = j19;
                    CxyMMlU[] UgSSdblux = ccO9W.UgSSdblux(str4, arrayList, ADIKda, ccO9W.HFMOOd6dn(arrayList), DataModel_j21, j17, ccO9W.AAWjF6fH(fvyDl), i);
                    str = str4;
                    ArrayList arrayList5 = arrayList;
                    float[] fArr6 = new float[length];
                    i4 = 0;
                    while (i4 < length) {
                        int i28 = i4;
                        fArr6[i28] = UgSSdblux[i28].f6rOkeW;
                        i4 = i28 + 1;
                    }
                    float[] fArr7 = new float[length];
                    i5 = 0;
                    while (i5 < length) {
                        int i29 = i5;
                        fArr7[i29] = UgSSdblux[i29].whjgU;
                        i5 = i29 + 1;
                    }
                    float[] fArr8 = new float[length];
                    i6 = 0;
                    while (i6 < length) {
                        int i30 = i6;
                        fArr8[i30] = UgSSdblux[i30].ezDzCv6;
                        i6 = i30 + 1;
                    }
                    float[] fArr9 = new float[length];
                    i7 = 0;
                    while (i7 < length) {
                        int i31 = i7;
                        fArr9[i31] = UgSSdblux[i31].ul9uLJUM;
                        i7 = i31 + 1;
                    }
                    float[] fArr10 = new float[length];
                    FvyDl fvyDl3 = fvyDl;
                    Ads_i8 = 0;
                    while (Ads_i8 < length) {
                        int i32 = Ads_i8;
                        fArr10[i32] = UgSSdblux[i32].pCMOplmOO;
                        Ads_i8 = i32 + 1;
                    }
                    float[] fArr11 = new float[length];
                    UI_i9 = 0;
                    while (UI_i9 < length) {
                        int i33 = UI_i9;
                        fArr11[i33] = UgSSdblux[i33].l844Z;
                        UI_i9 = i33 + 1;
                    }
                    boolean[] zArr = new boolean[length];
                    for (i10 = 0; i10 < length; i10++) {
                        zArr[i10] = UgSSdblux[i10].ezDzCv6();
                    }
                    float[] fArr12 = new float[length];
                    float[] fArr13 = new float[length];
                    float[] fArr14 = new float[length];
                    float[] fArr15 = new float[length];
                    float[] fArr16 = new float[length];
                    float[] fArr17 = new float[length];
                    boolean[] zArr2 = new boolean[length];
                    pv pvVar2 = ccO9W.f6rOkeW;
                    float[] fArr18 = ccO9W.yzolvGg(arrayList5) ? new float[length] : null;
                    float f32 = O6GpiiET2;
                    float f33 = f;
                    i11 = 0;
                    int i34 = 0;
                    while (i11 < str.length()) {
                        char charAt2 = str.charAt(i11);
                        int i35 = i34 + 1;
                        if (kyvkgun.ul9uLJUM(i34)) {
                            i20 = i11;
                            try {
                                G47j96X f6rOkeW11 = wycap.f6rOkeW(f6rOkeW10, i34, ((int[]) kyvkgun.ETXmI)[i34]);
                                str2 = str;
                                float f34 = f6rOkeW11.ul9uLJUM;
                                float f35 = f6rOkeW11.ezDzCv6;
                                float f36 = f6rOkeW11.f6rOkeW;
                                fArr14[i34] = f36;
                                fArr15[i34] = f6rOkeW11.whjgU;
                                fArr16[i34] = f35;
                                fArr17[i34] = f34;
                                zArr2[i34] = !EffectDef_ahYTF0COw.nxY6Wnl(charAt2) && f35 - f36 >= 0.1f;
                                if (fArr18 != null) {
                                    try {
                                        List list4 = XVlhE5l1x.f6rOkeW;
                                        Ads_f9 = XVlhE5l1x.f6rOkeW(f6rOkeW10, k7lr2i.ul9uLJUM(i34));
                                    } catch (Exception unused) {
                                        Ads_f9 = f34;
                                    }
                                    fArr18[i34] = Ads_f9;
                                }
                            } catch (Exception unused2) {
                            }
                            i11 = i20 + 1;
                            i34 = i35;
                            str = str2;
                        } else {
                            i20 = i11;
                        }
                        str2 = str;
                        i11 = i20 + 1;
                        i34 = i35;
                        str = str2;
                    }
                    String str5 = str;
                    float[] fArr19 = new float[length];
                    float[] fArr20 = new float[length];
                    pv pvVar3 = ccO9W.f6rOkeW;
                    ccO9W.ETXmI(ADIKda, ccO9W.ul9uLJUM(arrayList5), fArr14, fArr15, fArr16, fArr17, zArr2, fArr12, fArr13, fArr18, fArr19, fArr20);
                    DataModel_yluye f6rOkeW12 = ccO9W.f6rOkeW(arrayList5, j17 + DataModel_j21);
                    floatValue = ((Number) f6rOkeW12.ADIKda).floatValue();
                    float floatValue2 = ((Number) f6rOkeW12.AAWjF6fH).floatValue();
                    if (floatValue == TimelineKeyframeEngine.ezDzCv6 || floatValue2 != TimelineKeyframeEngine.ezDzCv6) {
                        for (i12 = 0; i12 < length; i12++) {
                            fArr12[i12] = (fArr19[i12] * floatValue) + fArr12[i12];
                            fArr13[i12] = (fArr20[i12] * floatValue2) + fArr13[i12];
                        }
                    }
                    if (wrzndvw2 == null) {
                        arrayList2 = arrayList5;
                        BitmapEffectRenderer_Merged.LjzdkTaiR(gH189hEdB, whjgU4, f6rOkeW10, (Float.floatToRawIntBits(f32) & 4294967295L) | (Float.floatToRawIntBits(f33) << 32), gH189hEdB.RB9Whqf(EffectDef_swMCD5Wa.kYyJL6z(1)), (dLG4I) wQyzhWFgF.pCMOplmOO, new XtY40Oh6S(6, fArr6, fArr9, fArr10));
                        qM13DLl5f = f6rOkeW10;
                    } else {
                        qM13DLl5f = f6rOkeW10;
                        arrayList2 = arrayList5;
                    }
                    float[] fArr21 = new float[8];
                    float[] fArr22 = new float[8];
                    Matrix matrix4 = new Matrix();
                    List list5 = XVlhE5l1x.f6rOkeW;
                    Paint paint = efpUr2.f6rOkeW;
                    List list6 = (paint != null || efpUr2.whjgU == null) ? XVlhE5l1x.f6rOkeW : (paint == null || efpUr2.HFMOOd6dn == Zp39t.OUTSIDE) ? XVlhE5l1x.whjgU : XVlhE5l1x.ezDzCv6;
                    if (wrzndvw2 != null) {
                        BR5hKZl9 bR5hKZl92 = wrzndvw2.ul9uLJUM;
                        fArr = fArr9;
                        tIe1hOChq = Graphics_k91.LjzdkTaiR(wrzndvw2, bR5hKZl92 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl92 : null);
                    } else {
                        fArr = fArr9;
                        tIe1hOChq = null;
                    }
                    if (tIe1hOChq == null) {
                        QM13DLl5f qM13DLl5f5 = qM13DLl5f;
                        nqDRk nqdrk2 = efpUr2;
                        float[] fArr23 = fArr21;
                        Matrix matrix5 = matrix4;
                        List list7 = list6;
                        String str6 = str5;
                        int i36 = 0;
                        while (i36 < length) {
                            char charAt3 = str6.charAt(i36);
                            if (zArr[i36] && charAt3 != '\n' && charAt3 != '\r' && !EffectDef_ahYTF0COw.nxY6Wnl(charAt3)) {
                                Iterator it2 = list7.iterator();
                                while (it2.hasNext()) {
                                    int intValue = ((Number) it2.next()).intValue();
                                    int i37 = 0;
                                    while (i37 < length) {
                                        if (!kyvkgun.ul9uLJUM(i37) || zArr[i37] || (charAt = str6.charAt(i37)) == '\n' || charAt == '\r' || EffectDef_ahYTF0COw.nxY6Wnl(charAt)) {
                                            i14 = intValue;
                                            i15 = i37;
                                            qM13DLl5f3 = qM13DLl5f5;
                                            f8 = f32;
                                        } else {
                                            float f37 = f32;
                                            int i38 = intValue;
                                            int i39 = i37;
                                            QM13DLl5f qM13DLl5f6 = qM13DLl5f5;
                                            BitmapEffectRenderer_Merged.O6GpiiET(gH189hEdB, i39, f33, f37, nqdrk2, qM13DLl5f6, str6, 100.0f, ((int[]) kyvkgun.ETXmI)[i37], null, i38);
                                            i15 = i39;
                                            f8 = f37;
                                            qM13DLl5f3 = qM13DLl5f6;
                                            i14 = i38;
                                        }
                                        qM13DLl5f5 = qM13DLl5f3;
                                        f32 = f8;
                                        intValue = i14;
                                        i37 = i15 + 1;
                                    }
                                    float f38 = f32;
                                    int i40 = intValue;
                                    QM13DLl5f qM13DLl5f7 = qM13DLl5f5;
                                    int i41 = 0;
                                    int i42 = 0;
                                    while (i41 < str6.length()) {
                                        char charAt4 = str6.charAt(i41);
                                        int i43 = i42 + 1;
                                        boolean ul9uLJUM2 = kyvkgun.ul9uLJUM(i42);
                                        Iterator it3 = it2;
                                        int[] iArr = (int[]) kyvkgun.ETXmI;
                                        if (ul9uLJUM2 && zArr[i42] && charAt4 != '\n' && charAt4 != '\r' && fArr6[i42] >= 0.5f && fArr[i42] >= 0.01f && fArr10[i42] >= 0.01f) {
                                            try {
                                                G47j96X f6rOkeW13 = wycap.f6rOkeW(qM13DLl5f7, i42, iArr[i42]);
                                                matrix2 = matrix5;
                                                f3 = f6rOkeW13.ul9uLJUM;
                                                f4 = f6rOkeW13.whjgU;
                                                f5 = f6rOkeW13.f6rOkeW;
                                                f6 = f6rOkeW13.ezDzCv6;
                                                UI_f7 = f6 - f5;
                                            } catch (Exception unused3) {
                                            }
                                            if (UI_f7 < 0.1f || EffectDef_ahYTF0COw.nxY6Wnl(charAt4)) {
                                                qM13DLl5f2 = qM13DLl5f7;
                                                i13 = length;
                                                fArr2 = fArr23;
                                                fArr3 = fArr10;
                                                f2 = f38;
                                                matrix = matrix2;
                                                i41++;
                                                qM13DLl5f7 = qM13DLl5f2;
                                                length = i13;
                                                fArr23 = fArr2;
                                                i42 = i43;
                                                it2 = it3;
                                                matrix5 = matrix;
                                                fArr10 = fArr3;
                                                f38 = f2;
                                                j11 = 0;
                                            } else {
                                                float f39 = f3 - f4;
                                                float f40 = ((UI_f7 / 2.0f) + f5) - fArr12[i42];
                                                float f41 = ((f39 / 2.0f) + f4) - fArr13[i42];
                                                if (UgSSdblux[i42].whjgU()) {
                                                    pv pvVar4 = ccO9W.f6rOkeW;
                                                    float[] fArr24 = fArr23;
                                                    boolean l844Z = ccO9W.l844Z(UgSSdblux[i42], UI_f7, f39, f33 + fArr12[i42] + fArr7[i42], f38 + fArr13[i42] + fArr8[i42], fArr24, f40, f41);
                                                    fArr2 = fArr24;
                                                    if (l844Z) {
                                                        float f42 = f33 + f5;
                                                        float f43 = f38 + f4;
                                                        float f44 = f33 + f6;
                                                        float f45 = f38 + f3;
                                                        fArr22[0] = f42;
                                                        fArr22[1] = f43;
                                                        fArr22[2] = f44;
                                                        fArr22[3] = f43;
                                                        fArr22[4] = f44;
                                                        fArr22[5] = f45;
                                                        fArr22[6] = f42;
                                                        fArr22[7] = f45;
                                                        if (matrix2.setPolyToPoly(fArr22, 0, fArr2, 0, 4)) {
                                                            aj7olK rGxYDgGQl2 = gH189hEdB.krCyMP().rGxYDgGQl();
                                                            rGxYDgGQl2.getClass();
                                                            Canvas canvas = Graphics_Huh3c.f6rOkeW;
                                                            Canvas canvas2 = ((Graphics_YU2hfiI) rGxYDgGQl2).f6rOkeW;
                                                            int save = canvas2.save();
                                                            canvas2.concat(matrix2);
                                                            QM13DLl5f qM13DLl5f8 = qM13DLl5f7;
                                                            BitmapEffectRenderer_Merged.O6GpiiET(gH189hEdB, i42, f33, f38, nqdrk2, qM13DLl5f8, str6, fArr6[i42], iArr[i42], UgSSdblux[i42], i40);
                                                            canvas2.restoreToCount(save);
                                                            matrix = matrix2;
                                                            i13 = length;
                                                            fArr2 = fArr2;
                                                            fArr3 = fArr10;
                                                            f2 = f38;
                                                            qM13DLl5f2 = qM13DLl5f8;
                                                        } else {
                                                            matrix = matrix2;
                                                            qM13DLl5f2 = qM13DLl5f7;
                                                            i13 = length;
                                                            fArr2 = fArr2;
                                                            fArr3 = fArr10;
                                                            f2 = f38;
                                                        }
                                                    } else {
                                                        qM13DLl5f2 = qM13DLl5f7;
                                                        i13 = length;
                                                        fArr3 = fArr10;
                                                        f2 = f38;
                                                        matrix = matrix2;
                                                    }
                                                } else {
                                                    QM13DLl5f qM13DLl5f9 = qM13DLl5f7;
                                                    int i44 = i42;
                                                    UI_un0 krCyMP4 = gH189hEdB.krCyMP();
                                                    i13 = length;
                                                    fArr2 = fArr23;
                                                    long kYyJL6z5 = krCyMP4.kYyJL6z();
                                                    krCyMP4.rGxYDgGQl().HFMOOd6dn();
                                                    try {
                                                        UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP4.AAWjF6fH;
                                                        matrix = matrix2;
                                                        fArr3 = fArr10;
                                                        ucrh6me.wG8XtF(f33 + fArr12[i44] + fArr7[i44], f38 + fArr13[i44] + fArr8[i44]);
                                                        nqDRk nqdrk3 = nqdrk2;
                                                        long j22 = j11;
                                                        ucrh6me.kYyJL6z(j22, fArr11[i44]);
                                                        f2 = f38;
                                                        ucrh6me.u7AVZt5(fArr[i44] / 100.0f, fArr3[i44] / 100.0f, j22);
                                                        int i45 = i40;
                                                        String str7 = str6;
                                                        BitmapEffectRenderer_Merged.O6GpiiET(gH189hEdB, i44, -fArr12[i44], -fArr13[i44], nqdrk3, qM13DLl5f9, str7, fArr6[i44], iArr[i44], UgSSdblux[i44], i45);
                                                        nqdrk2 = nqdrk3;
                                                        qM13DLl5f2 = qM13DLl5f9;
                                                        str6 = str7;
                                                        i40 = i45;
                                                    } finally {
                                                    }
                                                }
                                                i41++;
                                                qM13DLl5f7 = qM13DLl5f2;
                                                length = i13;
                                                fArr23 = fArr2;
                                                i42 = i43;
                                                it2 = it3;
                                                matrix5 = matrix;
                                                fArr10 = fArr3;
                                                f38 = f2;
                                                j11 = 0;
                                            }
                                        }
                                        matrix = matrix5;
                                        qM13DLl5f2 = qM13DLl5f7;
                                        i13 = length;
                                        fArr2 = fArr23;
                                        fArr3 = fArr10;
                                        f2 = f38;
                                        i41++;
                                        qM13DLl5f7 = qM13DLl5f2;
                                        length = i13;
                                        fArr23 = fArr2;
                                        i42 = i43;
                                        it2 = it3;
                                        matrix5 = matrix;
                                        fArr10 = fArr3;
                                        f38 = f2;
                                        j11 = 0;
                                    }
                                    qM13DLl5f5 = qM13DLl5f7;
                                    f32 = f38;
                                    it2 = it2;
                                    j11 = 0;
                                }
                                return;
                            }
                            qM13DLl5f5 = qM13DLl5f5;
                            i36++;
                            length = length;
                            fArr23 = fArr23;
                            matrix5 = matrix5;
                            fArr10 = fArr10;
                            f32 = f32;
                            j11 = 0;
                        }
                        BitmapEffectRenderer_Merged.kYyJL6z((Float.floatToRawIntBits(f33) << 32) | (Float.floatToRawIntBits(f32) & 4294967295L), gH189hEdB, wQyzhWFgF, qM13DLl5f5);
                        return;
                    }
                    wrzndvw2.getClass();
                    BR5hKZl9 bR5hKZl93 = wrzndvw2.ul9uLJUM;
                    bR5hKZl93.getClass();
                    yNf4kkN ynf4kkn2 = (yNf4kkN) bR5hKZl93;
                    CxyMMlU[] bZnQgG = Graphics_k91.bZnQgG(str5, arrayList2, ADIKda, DataModel_j21, j17, fvyDl3, i);
                    yLL1s vm8bbaTX = FrFCZD.vm8bbaTX(str5);
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it4 = vm8bbaTX.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it4;
                        nqDRk nqdrk4 = efpUr2;
                        if (!vga4y9fVar.QVd7WzeM) {
                            float[] fArr25 = fArr22;
                            CxyMMlU[] cxyMMlUArr2 = bZnQgG;
                            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                            int size = arrayList6.size();
                            int i46 = 0;
                            while (i46 < size) {
                                Object obj2 = arrayList6.get(i46);
                                i46++;
                                int intValue2 = ((Number) obj2).intValue();
                                arrayList7.add(wycap.f6rOkeW(qM13DLl5f, intValue2, ((int[]) kyvkgun.ETXmI)[intValue2]));
                            }
                            LRzXLP lRzXLP = ynf4kkn2.K9OlLG;
                            lRzXLP.getClass();
                            ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                            int size2 = arrayList6.size();
                            int i47 = 0;
                            int i48 = 0;
                            while (i48 < size2) {
                                Object obj3 = arrayList6.get(i48);
                                i48++;
                                int i49 = i47 + 1;
                                if (i47 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                int i50 = size2;
                                int intValue3 = ((Number) obj3).intValue();
                                float[] fArr26 = fArr21;
                                Matrix matrix6 = matrix4;
                                float f46 = ((G47j96X) arrayList7.get(i47)).f6rOkeW;
                                float f47 = ((G47j96X) arrayList7.get(i47)).ezDzCv6;
                                List list8 = XVlhE5l1x.f6rOkeW;
                                List list9 = list6;
                                arrayList8.add(new sAD3B3i(f46, f47, XVlhE5l1x.f6rOkeW(qM13DLl5f, k7lr2i.ul9uLJUM(intValue3)), cxyMMlUArr2 == null ? 0.0f : UgSSdblux[intValue3].whjgU - cxyMMlUArr2[intValue3].whjgU));
                                size2 = i50;
                                list6 = list9;
                                fArr21 = fArr26;
                                i47 = i49;
                                matrix4 = matrix6;
                            }
                            float[] fArr27 = fArr21;
                            Matrix matrix7 = matrix4;
                            List udFZ2CUi2 = Graphics_k91.udFZ2CUi(tIe1hOChq, lRzXLP, fvyDl3, arrayList8, Float.valueOf(qM13DLl5f.ul9uLJUM));
                            Iterator it5 = list6.iterator();
                            while (it5.hasNext()) {
                                int intValue4 = ((Number) it5.next()).intValue();
                                int size3 = arrayList6.size();
                                int DataModel_i51 = 0;
                                int UI_i52 = 0;
                                while (UI_i52 < size3) {
                                    Object obj4 = arrayList6.get(UI_i52);
                                    int i53 = UI_i52 + 1;
                                    int i54 = DataModel_i51 + 1;
                                    if (DataModel_i51 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    int intValue5 = ((Number) obj4).intValue();
                                    G47j96X g47j96X = (G47j96X) arrayList7.get(DataModel_i51);
                                    if (cxyMMlUArr2 == null || (cxyMMlU = cxyMMlUArr2[intValue5]) == null) {
                                        cxyMMlU = UgSSdblux[intValue5];
                                    }
                                    if (EffectDef_ahYTF0COw.nxY6Wnl(str5.charAt(intValue5))) {
                                        nqdrk = nqdrk4;
                                        qM13DLl5f4 = qM13DLl5f;
                                    } else {
                                        float f48 = g47j96X.ezDzCv6;
                                        qM13DLl5f4 = qM13DLl5f;
                                        float f49 = g47j96X.whjgU;
                                        float f50 = g47j96X.ul9uLJUM;
                                        float f51 = g47j96X.f6rOkeW;
                                        float f52 = f48 - f51;
                                        if (f52 >= 0.1f) {
                                            float f53 = cxyMMlU.f6rOkeW;
                                            float f54 = cxyMMlU.ezDzCv6;
                                            arrayList3 = arrayList7;
                                            float f55 = cxyMMlU.whjgU;
                                            if (f53 >= 0.5f) {
                                                it = it5;
                                                if (cxyMMlU.ul9uLJUM < 0.01f || cxyMMlU.pCMOplmOO < 0.01f) {
                                                    nqdrk = nqdrk4;
                                                    list = udFZ2CUi2;
                                                    i16 = intValue4;
                                                    i17 = size3;
                                                    i18 = i53;
                                                    i19 = i54;
                                                    matrix3 = matrix7;
                                                    fArr4 = fArr27;
                                                    matrix7 = matrix3;
                                                    fArr27 = fArr4;
                                                    nqdrk4 = nqdrk;
                                                    arrayList7 = arrayList3;
                                                    udFZ2CUi2 = list;
                                                    size3 = i17;
                                                    qM13DLl5f = qM13DLl5f4;
                                                    UI_i52 = i18;
                                                    DataModel_i51 = i19;
                                                    i24 = 4;
                                                    intValue4 = i16;
                                                    it5 = it;
                                                } else {
                                                    pv pvVar5 = ccO9W.f6rOkeW;
                                                    int i55 = intValue4;
                                                    fArr4 = fArr27;
                                                    if (ccO9W.l844Z(cxyMMlU, f52, f50 - f49, fArr12[intValue5] + f55, fArr13[intValue5] + f54, fArr27, Float.intBitsToFloat((int) (g47j96X.whjgU() >> 32)) - fArr12[intValue5], Float.intBitsToFloat((int) (g47j96X.whjgU() & 4294967295L)) - fArr13[intValue5])) {
                                                        SW62Fp7sx sW62Fp7sx = (SW62Fp7sx) udFZ2CUi2.get(DataModel_i51);
                                                        int i56 = 0;
                                                        for (int i57 = i24; i56 < i57; i57 = 4) {
                                                            int i58 = i56 * 2;
                                                            List list10 = udFZ2CUi2;
                                                            float f56 = fArr4[i58];
                                                            int i59 = i58 + 1;
                                                            float[] fArr28 = fArr4;
                                                            float f57 = fArr28[i59];
                                                            int i60 = size3;
                                                            float f58 = sW62Fp7sx.f6rOkeW;
                                                            int i61 = i56;
                                                            float f59 = sW62Fp7sx.UgSSdblux;
                                                            int i62 = i53;
                                                            float f60 = sW62Fp7sx.ul9uLJUM;
                                                            int i63 = intValue5;
                                                            float f61 = sW62Fp7sx.l844Z;
                                                            int i64 = i54;
                                                            float f62 = sW62Fp7sx.ezDzCv6;
                                                            fArr28[i58] = sW62Fp7sx.f6rOkeW(f55, f54) + (v9PYFr2V.whjgU(f56, f61, f62, f58) - ((f57 - f59) * f60));
                                                            fArr28[i59] = sW62Fp7sx.whjgU(f55, f54) + v9PYFr2V.whjgU(f57, f59, f62, v9PYFr2V.whjgU(f56, f61, f60, sW62Fp7sx.whjgU));
                                                            i56 = i61 + 1;
                                                            fArr4 = fArr28;
                                                            intValue5 = i63;
                                                            udFZ2CUi2 = list10;
                                                            size3 = i60;
                                                            i53 = i62;
                                                            i54 = i64;
                                                        }
                                                        list = udFZ2CUi2;
                                                        float[] fArr29 = fArr4;
                                                        i17 = size3;
                                                        i18 = i53;
                                                        int i65 = intValue5;
                                                        i19 = i54;
                                                        fArr25[0] = f51;
                                                        fArr25[1] = f49;
                                                        float f63 = g47j96X.ezDzCv6;
                                                        fArr25[2] = f63;
                                                        fArr25[3] = f49;
                                                        fArr25[4] = f63;
                                                        fArr25[5] = f50;
                                                        fArr25[6] = f51;
                                                        fArr25[7] = f50;
                                                        Matrix matrix8 = matrix7;
                                                        matrix3 = matrix8;
                                                        fArr4 = fArr29;
                                                        if (matrix8.setPolyToPoly(fArr25, 0, fArr29, 0, 4)) {
                                                            aj7olK rGxYDgGQl3 = gH189hEdB.krCyMP().rGxYDgGQl();
                                                            rGxYDgGQl3.getClass();
                                                            Canvas canvas3 = Graphics_Huh3c.f6rOkeW;
                                                            Canvas canvas4 = ((Graphics_YU2hfiI) rGxYDgGQl3).f6rOkeW;
                                                            int save2 = canvas4.save();
                                                            canvas4.concat(matrix3);
                                                            nqDRk nqdrk5 = nqdrk4;
                                                            BitmapEffectRenderer_Merged.O6GpiiET(gH189hEdB, i65, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, nqdrk5, qM13DLl5f4, str5, cxyMMlU.f6rOkeW, ((int[]) kyvkgun.ETXmI)[i65], cxyMMlU, i55);
                                                            nqdrk = nqdrk5;
                                                            i16 = i55;
                                                            canvas4.restoreToCount(save2);
                                                        } else {
                                                            nqdrk = nqdrk4;
                                                            i16 = i55;
                                                        }
                                                    } else {
                                                        nqdrk = nqdrk4;
                                                        i16 = i55;
                                                        list = udFZ2CUi2;
                                                        i17 = size3;
                                                        i18 = i53;
                                                        i19 = i54;
                                                        matrix3 = matrix7;
                                                    }
                                                    matrix7 = matrix3;
                                                    fArr27 = fArr4;
                                                    nqdrk4 = nqdrk;
                                                    arrayList7 = arrayList3;
                                                    udFZ2CUi2 = list;
                                                    size3 = i17;
                                                    qM13DLl5f = qM13DLl5f4;
                                                    UI_i52 = i18;
                                                    DataModel_i51 = i19;
                                                    i24 = 4;
                                                    intValue4 = i16;
                                                    it5 = it;
                                                }
                                            } else {
                                                nqdrk = nqdrk4;
                                                list = udFZ2CUi2;
                                                it = it5;
                                                i16 = intValue4;
                                                i17 = size3;
                                                i18 = i53;
                                                i19 = i54;
                                                matrix3 = matrix7;
                                                fArr4 = fArr27;
                                                matrix7 = matrix3;
                                                fArr27 = fArr4;
                                                nqdrk4 = nqdrk;
                                                arrayList7 = arrayList3;
                                                udFZ2CUi2 = list;
                                                size3 = i17;
                                                qM13DLl5f = qM13DLl5f4;
                                                UI_i52 = i18;
                                                DataModel_i51 = i19;
                                                i24 = 4;
                                                intValue4 = i16;
                                                it5 = it;
                                            }
                                        } else {
                                            nqdrk = nqdrk4;
                                        }
                                    }
                                    list = udFZ2CUi2;
                                    arrayList3 = arrayList7;
                                    it = it5;
                                    i16 = intValue4;
                                    i17 = size3;
                                    i18 = i53;
                                    i19 = i54;
                                    matrix3 = matrix7;
                                    fArr4 = fArr27;
                                    matrix7 = matrix3;
                                    fArr27 = fArr4;
                                    nqdrk4 = nqdrk;
                                    arrayList7 = arrayList3;
                                    udFZ2CUi2 = list;
                                    size3 = i17;
                                    qM13DLl5f = qM13DLl5f4;
                                    UI_i52 = i18;
                                    DataModel_i51 = i19;
                                    i24 = 4;
                                    intValue4 = i16;
                                    it5 = it;
                                }
                                i24 = 4;
                            }
                            return;
                        }
                        Object next = vga4y9fVar.next();
                        int intValue6 = ((Number) next).intValue();
                        float[] fArr30 = fArr22;
                        if (kyvkgun.ul9uLJUM(intValue6)) {
                            cxyMMlUArr = bZnQgG;
                            if (str5.charAt(intValue6) != '\n' && str5.charAt(intValue6) != c2) {
                                arrayList6.add(next);
                            }
                        } else {
                            cxyMMlUArr = bZnQgG;
                        }
                        efpUr2 = nqdrk4;
                        bZnQgG = cxyMMlUArr;
                        fArr22 = fArr30;
                        c2 = '\r';
                    }
                    break;
                case 4:
                case 5:
                    f = f29 - f30;
                    fvyDl = fvyDl2;
                    arrayList = arrayList4;
                    float f312 = (int) (j20 & 4294967295L);
                    float O6GpiiET22 = Graphics_yhKfRoIU.O6GpiiET(whjgU4, f6rOkeW2, f312);
                    efpUr2.ezDzCv6(f30, f312);
                    pv pvVar6 = ccO9W.f6rOkeW;
                    bVWC7MU ADIKda2 = ccO9W.ADIKda(str4, Graphics_yhKfRoIU.f8UnRI8(f6rOkeW10));
                    kYvkGUN kyvkgun2 = ADIKda2.whjgU;
                    long j212 = j19;
                    CxyMMlU[] UgSSdblux2 = ccO9W.UgSSdblux(str4, arrayList, ADIKda2, ccO9W.HFMOOd6dn(arrayList), j212, j17, ccO9W.AAWjF6fH(fvyDl), i);
                    str = str4;
                    ArrayList arrayList52 = arrayList;
                    float[] fArr62 = new float[length];
                    i4 = 0;
                    while (i4 < length) {
                    }
                    float[] fArr72 = new float[length];
                    i5 = 0;
                    while (i5 < length) {
                    }
                    float[] fArr82 = new float[length];
                    i6 = 0;
                    while (i6 < length) {
                    }
                    float[] fArr92 = new float[length];
                    i7 = 0;
                    while (i7 < length) {
                    }
                    float[] fArr102 = new float[length];
                    FvyDl fvyDl32 = fvyDl;
                    Ads_i8 = 0;
                    while (Ads_i8 < length) {
                    }
                    float[] fArr112 = new float[length];
                    UI_i9 = 0;
                    while (UI_i9 < length) {
                    }
                    boolean[] zArr3 = new boolean[length];
                    while (i10 < length) {
                    }
                    float[] fArr122 = new float[length];
                    float[] fArr132 = new float[length];
                    float[] fArr142 = new float[length];
                    float[] fArr152 = new float[length];
                    float[] fArr162 = new float[length];
                    float[] fArr172 = new float[length];
                    boolean[] zArr22 = new boolean[length];
                    pv pvVar22 = ccO9W.f6rOkeW;
                    if (ccO9W.yzolvGg(arrayList52)) {
                    }
                    float f322 = O6GpiiET22;
                    float f332 = f;
                    i11 = 0;
                    int i342 = 0;
                    while (i11 < str.length()) {
                    }
                    String str52 = str;
                    float[] fArr192 = new float[length];
                    float[] fArr202 = new float[length];
                    pv pvVar32 = ccO9W.f6rOkeW;
                    ccO9W.ETXmI(ADIKda2, ccO9W.ul9uLJUM(arrayList52), fArr142, fArr152, fArr162, fArr172, zArr22, fArr122, fArr132, fArr18, fArr192, fArr202);
                    DataModel_yluye f6rOkeW122 = ccO9W.f6rOkeW(arrayList52, j17 + j212);
                    floatValue = ((Number) f6rOkeW122.ADIKda).floatValue();
                    float floatValue22 = ((Number) f6rOkeW122.AAWjF6fH).floatValue();
                    if (floatValue == TimelineKeyframeEngine.ezDzCv6) {
                        break;
                    }
                    while (i12 < length) {
                    }
                    if (wrzndvw2 == null) {
                    }
                    float[] fArr212 = new float[8];
                    float[] fArr222 = new float[8];
                    Matrix matrix42 = new Matrix();
                    List list52 = XVlhE5l1x.f6rOkeW;
                    Paint paint2 = efpUr2.f6rOkeW;
                    if (paint2 != null) {
                        break;
                    }
                    if (wrzndvw2 != null) {
                    }
                    if (tIe1hOChq == null) {
                    }
                    break;
                case 6:
                    f = (f29 - f30) / 2.0f;
                    fvyDl = fvyDl2;
                    arrayList = arrayList4;
                    float f3122 = (int) (j20 & 4294967295L);
                    float O6GpiiET222 = Graphics_yhKfRoIU.O6GpiiET(whjgU4, f6rOkeW2, f3122);
                    efpUr2.ezDzCv6(f30, f3122);
                    pv pvVar62 = ccO9W.f6rOkeW;
                    bVWC7MU ADIKda22 = ccO9W.ADIKda(str4, Graphics_yhKfRoIU.f8UnRI8(f6rOkeW10));
                    kYvkGUN kyvkgun22 = ADIKda22.whjgU;
                    long j2122 = j19;
                    CxyMMlU[] UgSSdblux22 = ccO9W.UgSSdblux(str4, arrayList, ADIKda22, ccO9W.HFMOOd6dn(arrayList), j2122, j17, ccO9W.AAWjF6fH(fvyDl), i);
                    str = str4;
                    ArrayList arrayList522 = arrayList;
                    float[] fArr622 = new float[length];
                    i4 = 0;
                    while (i4 < length) {
                    }
                    float[] fArr722 = new float[length];
                    i5 = 0;
                    while (i5 < length) {
                    }
                    float[] fArr822 = new float[length];
                    i6 = 0;
                    while (i6 < length) {
                    }
                    float[] fArr922 = new float[length];
                    i7 = 0;
                    while (i7 < length) {
                    }
                    float[] fArr1022 = new float[length];
                    FvyDl fvyDl322 = fvyDl;
                    Ads_i8 = 0;
                    while (Ads_i8 < length) {
                    }
                    float[] fArr1122 = new float[length];
                    UI_i9 = 0;
                    while (UI_i9 < length) {
                    }
                    boolean[] zArr32 = new boolean[length];
                    while (i10 < length) {
                    }
                    float[] fArr1222 = new float[length];
                    float[] fArr1322 = new float[length];
                    float[] fArr1422 = new float[length];
                    float[] fArr1522 = new float[length];
                    float[] fArr1622 = new float[length];
                    float[] fArr1722 = new float[length];
                    boolean[] zArr222 = new boolean[length];
                    pv pvVar222 = ccO9W.f6rOkeW;
                    if (ccO9W.yzolvGg(arrayList522)) {
                    }
                    float f3222 = O6GpiiET222;
                    float f3322 = f;
                    i11 = 0;
                    int i3422 = 0;
                    while (i11 < str.length()) {
                    }
                    String str522 = str;
                    float[] fArr1922 = new float[length];
                    float[] fArr2022 = new float[length];
                    pv pvVar322 = ccO9W.f6rOkeW;
                    ccO9W.ETXmI(ADIKda22, ccO9W.ul9uLJUM(arrayList522), fArr1422, fArr1522, fArr1622, fArr1722, zArr222, fArr1222, fArr1322, fArr18, fArr1922, fArr2022);
                    DataModel_yluye f6rOkeW1222 = ccO9W.f6rOkeW(arrayList522, j17 + j2122);
                    floatValue = ((Number) f6rOkeW1222.ADIKda).floatValue();
                    float floatValue222 = ((Number) f6rOkeW1222.AAWjF6fH).floatValue();
                    if (floatValue == TimelineKeyframeEngine.ezDzCv6) {
                    }
                    while (i12 < length) {
                    }
                    if (wrzndvw2 == null) {
                    }
                    float[] fArr2122 = new float[8];
                    float[] fArr2222 = new float[8];
                    Matrix matrix422 = new Matrix();
                    List list522 = XVlhE5l1x.f6rOkeW;
                    Paint paint22 = efpUr2.f6rOkeW;
                    if (paint22 != null) {
                    }
                    if (wrzndvw2 != null) {
                    }
                    if (tIe1hOChq == null) {
                    }
                    break;
                default:
                    Analytics_hLre3N.ADIKda();
                    return;
            }
        }
    }

    public static float tGbU5au(hykPaUvU hykpauvu, String str, PiPCnBQ piPCnBQ, long j, Timeline_DK9QFO dk9qfo) {
        hykPaUvU hykpauvu2;
        String str2;
        long j2;
        Timeline_DK9QFO dk9qfo2;
        float f;
        List HFMOOd6dn;
        Double d;
        z55NQeg z55nqeg;
        Double d2;
        hykpauvu.getClass();
        str.getClass();
        piPCnBQ.getClass();
        if (dk9qfo != null) {
            BeBZNROm.ETXmI.getClass();
            BeBZNROm pCMOplmOO = as1.pCMOplmOO(piPCnBQ);
            Float f2 = null;
            if (pCMOplmOO == null || (z55nqeg = (z55NQeg) dk9qfo.whjgU.invoke(str, pCMOplmOO.ADIKda)) == null || !z55nqeg.ezDzCv6()) {
                hykpauvu2 = hykpauvu;
                str2 = str;
                j2 = j;
                dk9qfo2 = dk9qfo;
                BeBZNROm yzolvGg2 = as1.yzolvGg(piPCnBQ);
                if (yzolvGg2 != null && (HFMOOd6dn = dk9qfo2.HFMOOd6dn(hykpauvu2, str2, yzolvGg2, j2)) != null && (d = (Double) BVWVeKmIb.rhcemTaC(HFMOOd6dn, yzolvGg2.QVd7WzeM.indexOf(piPCnBQ))) != null) {
                    double doubleValue = d.doubleValue();
                    if (w2wWJv6Pl.f6rOkeW.contains(piPCnBQ)) {
                        doubleValue /= 100.0d;
                    }
                    f2 = Float.valueOf((float) doubleValue);
                }
            } else {
                hykpauvu2 = hykpauvu;
                str2 = str;
                j2 = j;
                dk9qfo2 = dk9qfo;
                List HFMOOd6dn2 = dk9qfo2.HFMOOd6dn(hykpauvu2, str2, pCMOplmOO, j2);
                if (HFMOOd6dn2 != null && (d2 = (Double) BVWVeKmIb.Jtx7w0m(HFMOOd6dn2)) != null) {
                    double doubleValue2 = d2.doubleValue();
                    if (w2wWJv6Pl.f6rOkeW.contains(piPCnBQ)) {
                        doubleValue2 /= 100.0d;
                    }
                    f2 = Float.valueOf((float) doubleValue2);
                }
            }
            if (f2 != null) {
                return f2.floatValue();
            }
        } else {
            hykpauvu2 = hykpauvu;
            str2 = str;
            j2 = j;
            dk9qfo2 = dk9qfo;
        }
        hdYbi.QVd7WzeM.getClass();
        List l844Z = hykpauvu2.l844Z(str2, Model3D_ts1.yzolvGg(piPCnBQ));
        if (l844Z == null) {
            l844Z = iSrlW8ZYG.ADIKda;
        }
        PiPCnBQ piPCnBQ2 = PiPCnBQ.SCALE_Y;
        if (piPCnBQ == piPCnBQ2 && l844Z.isEmpty()) {
            Float HFMOOd6dn3 = hykpauvu2.HFMOOd6dn(str2, piPCnBQ2);
            if (HFMOOd6dn3 != null) {
                return HFMOOd6dn3.floatValue();
            }
            return tGbU5au(hykpauvu2, str2, PiPCnBQ.SCALE_X, j2, dk9qfo2);
        }
        Float HFMOOd6dn4 = hykpauvu2.HFMOOd6dn(str2, piPCnBQ);
        if (HFMOOd6dn4 != null) {
            f = HFMOOd6dn4.floatValue();
        } else {
            int i = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
            f = (i == 1 || i == 2) ? 100.0f : i != 3 ? (i == 4 || i == 5) ? 0.5f : TimelineKeyframeEngine.ezDzCv6 : 1.0f;
        }
        return DepthMeshTextureRenderer.lfEweIeJ(l844Z, j2, f);
    }

    public static final double[] u7AVZt5(double[] dArr, double[] dArr2) {
        if (dArr2 == null) {
            return null;
        }
        double d = (dArr2[2] * dArr[2]) + (dArr2[1] * dArr[1]) + (dArr2[0] * dArr[0]);
        double[] dArr3 = new double[3];
        for (int i = 0; i < 3; i++) {
            dArr3[i] = dArr2[i] - (dArr[i] * d);
        }
        double d2 = dArr3[0];
        double d3 = dArr3[1];
        double d4 = (d3 * d3) + (d2 * d2);
        double d5 = dArr3[2];
        double sqrt = Math.sqrt((d5 * d5) + d4);
        if (sqrt <= 1.0E-6d) {
            return null;
        }
        double[] dArr4 = new double[3];
        for (int i2 = 0; i2 < 3; i2++) {
            dArr4[i2] = dArr3[i2] / sqrt;
        }
        return dArr4;
    }

    public static final float[] udFZ2CUi(Map map, Gs0LuPN gs0LuPN, String str, int i, float[] fArr) {
        float[] fArr2 = (float[]) map.get(str);
        if (fArr2 != null) {
            return fArr2;
        }
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu(str);
        if (LyrUgTu2 == null) {
            return fArr;
        }
        if (LyrUgTu2.f6rOkeW.size() != i) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float[] fArr3 = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            float whjgU = (float) LyrUgTu2.whjgU(i2);
            if (Math.abs(whjgU) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            fArr3[i2] = whjgU;
        }
        return fArr3;
    }

    public static final void v1apS(DataModel_xFIPftT xfipftt, To5tjQ to5tjQ, byte[] bArr, int i) {
        int i2 = xfipftt.ADIKda;
        while (i2 >= 0 && i2 < i) {
            int min = Math.min(Token.CATCH, i - i2);
            to5tjQ.f6rOkeW(min - 1);
            int i3 = min + i2;
            while (i2 < i3) {
                to5tjQ.f6rOkeW(bArr[i2]);
                i2++;
            }
            i2 = i3;
        }
        xfipftt.ADIKda = -1;
    }

    public static long vm8bbaTX(hykPaUvU hykpauvu, wrznDVW wrzndvw, long j) {
        hykpauvu.getClass();
        wrzndvw.getClass();
        lHeGSFXII K9OlLG2 = EffectDef_s4NUsDJA4.K9OlLG(wrzndvw);
        if (K9OlLG2 == null) {
            return j;
        }
        String str = wrzndvw.f6rOkeW;
        str.getClass();
        if (hykpauvu.UgSSdblux(str, "time:remap").isEmpty()) {
            return EffectDef_s4NUsDJA4.yzolvGg(wrzndvw, j);
        }
        long j2 = K9OlLG2.f6rOkeW;
        if (j2 <= 0) {
            j2 = Long.MAX_VALUE;
        }
        return EffectDef_p54LN8d.BeCsUfuE(Math.round(ABtCvv(hykpauvu, wrzndvw, j)), 0L, j2);
    }

    public static float[] vnhhF08tq(Gs0LuPN gs0LuPN, Map map) {
        gs0LuPN.getClass();
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        char c = 15;
        char c2 = 11;
        char c3 = 7;
        if (linkedHashMap.containsKey("matrix")) {
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8("translation", "rotation", "scale");
            if (!w1oFEcp8.isEmpty()) {
                Iterator it = w1oFEcp8.iterator();
                while (it.hasNext()) {
                    if (linkedHashMap.containsKey((String) it.next())) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                }
            }
            float[] udFZ2CUi = udFZ2CUi(map, gs0LuPN, "matrix", 16, wG8XtF());
            if (udFZ2CUi[3] == TimelineKeyframeEngine.ezDzCv6 && udFZ2CUi[7] == TimelineKeyframeEngine.ezDzCv6 && udFZ2CUi[11] == TimelineKeyframeEngine.ezDzCv6 && udFZ2CUi[15] == 1.0f) {
                return udFZ2CUi;
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float[] udFZ2CUi2 = udFZ2CUi(map, gs0LuPN, "translation", 3, new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
        float[] udFZ2CUi3 = udFZ2CUi(map, gs0LuPN, "scale", 3, new float[]{1.0f, 1.0f, 1.0f});
        float[] udFZ2CUi4 = udFZ2CUi(map, gs0LuPN, "rotation", 4, new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f});
        int length = udFZ2CUi4.length;
        double d = 0.0d;
        int i = 0;
        while (i < length) {
            float f = udFZ2CUi4[i];
            d += f * f;
            i++;
            c3 = c3;
            c = c;
            c2 = c2;
        }
        char c4 = c;
        char c5 = c2;
        char UI_c6 = c3;
        if (Math.abs(d - 1.0d) >= 1.0E-4d) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float f2 = udFZ2CUi4[0];
        float f3 = udFZ2CUi4[1];
        float f4 = udFZ2CUi4[2];
        float f5 = udFZ2CUi4[3];
        float f6 = 2.0f * f3;
        float UI_f7 = f6 * f3;
        float f8 = 2.0f * f4;
        float Ads_f9 = f8 * f4;
        float f10 = udFZ2CUi3[0];
        float f11 = ((1.0f - UI_f7) - Ads_f9) * f10;
        float f12 = 2.0f * f2;
        float f13 = f3 * f12;
        float f14 = f8 * f5;
        float f15 = (f13 + f14) * f10;
        float f16 = f12 * f4;
        float f17 = f6 * f5;
        float f18 = (f16 - f17) * f10;
        float f19 = f13 - f14;
        float f20 = udFZ2CUi3[1];
        float f21 = 1.0f - (f2 * f12);
        float f22 = (f21 - Ads_f9) * f20;
        float f23 = f6 * f4;
        float f24 = f12 * f5;
        float f25 = (f23 + f24) * f20;
        float f26 = udFZ2CUi3[2];
        float f27 = (f16 + f17) * f26;
        float f28 = (f23 - f24) * f26;
        float f29 = (f21 - UI_f7) * f26;
        float f30 = udFZ2CUi2[0];
        float f31 = udFZ2CUi2[1];
        float f32 = udFZ2CUi2[2];
        float[] fArr = new float[16];
        fArr[0] = f11;
        fArr[1] = f15;
        fArr[2] = f18;
        fArr[3] = 0.0f;
        fArr[4] = f19 * f20;
        fArr[5] = f22;
        fArr[6] = f25;
        fArr[UI_c6] = 0.0f;
        fArr[8] = f27;
        fArr[9] = f28;
        fArr[10] = f29;
        fArr[c5] = 0.0f;
        fArr[12] = f30;
        fArr[13] = f31;
        fArr[14] = f32;
        fArr[c4] = 1.0f;
        return fArr;
    }

    public static double[] w1oFEcp8(double d, double[] dArr) {
        dArr.getClass();
        if (d >= 1.0d) {
            return dArr;
        }
        double[] YjE2wtb22 = Graphics_k91.YjE2wtb2();
        if (d < 0.0d) {
            d = 0.0d;
        }
        return Graphics_k91.Je7HgT(d, YjE2wtb22, dArr);
    }

    public static final float wDcZsq(H2ruV h2ruV, H2ruV h2ruV2) {
        return (h2ruV.ezDzCv6 * h2ruV2.ezDzCv6) + (h2ruV.whjgU * h2ruV2.whjgU) + (h2ruV.f6rOkeW * h2ruV2.f6rOkeW);
    }

    public static float[] wG8XtF() {
        return new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    }

    public static double wZgCypW(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = (d2 * d2) + (d * d);
        double d4 = dArr[2];
        return ((Math.atan2(Math.sqrt((d4 * d4) + d3), Math.abs(dArr[3])) * 2.0d) * 180.0d) / 3.141592653589793d;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object JDp16(Context context, Uri uri, float f, ZoQjxgQI zoQjxgQI) {
        PSnm4CcBp pSnm4CcBp;
        int i;
        CancellationException cancellationException;
        DataModel_EyVXRY eyVXRY;
        aYvwq5I ayvwq5i;
        if (zoQjxgQI instanceof PSnm4CcBp) {
            pSnm4CcBp = (PSnm4CcBp) zoQjxgQI;
            int i2 = pSnm4CcBp.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pSnm4CcBp.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = pSnm4CcBp.AAWjF6fH;
                i = pSnm4CcBp.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    try {
                        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                        Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                        ap4dXKC ap4dxkc = new ap4dXKC(context, uri, eyVXRY2, f, null);
                        pSnm4CcBp.ADIKda = eyVXRY2;
                        pSnm4CcBp.ETXmI = 1;
                        Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, ap4dxkc, pSnm4CcBp);
                        cHVQD chvqd = cHVQD.ADIKda;
                        return K54fJgGL == chvqd ? chvqd : K54fJgGL;
                    } catch (CancellationException e) {
                        cancellationException = e;
                        eyVXRY = eyVXRY2;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eyVXRY = pSnm4CcBp.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    } catch (CancellationException e2) {
                        cancellationException = e2;
                    }
                }
                ayvwq5i = (aYvwq5I) eyVXRY.ADIKda;
                if (ayvwq5i != null) {
                    throw cancellationException;
                }
                Set set = Model3D_q6eSUR5E.f6rOkeW;
                BR5hKZl9 bR5hKZl9 = ayvwq5i.f6rOkeW.ul9uLJUM;
                bR5hKZl9.getClass();
                PoseTrack_gUo9vfan guo9vfan = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                ArrayList Iae6nVod2 = BVWVeKmIb.Iae6nVod2(guo9vfan.AAWjF6fH.values(), guo9vfan.whjgU);
                int size = Iae6nVod2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = Iae6nVod2.get(i3);
                    i3++;
                    new File((String) obj2).delete();
                }
                throw cancellationException;
            }
        }
        pSnm4CcBp = new PSnm4CcBp(this, zoQjxgQI);
        Object obj3 = pSnm4CcBp.AAWjF6fH;
        i = pSnm4CcBp.ETXmI;
        if (i != 0) {
        }
        ayvwq5i = (aYvwq5I) eyVXRY.ADIKda;
        if (ayvwq5i != null) {
        }
    }

    @Override // defpackage.MQJI7Wx
    public boolean UgSSdblux(Object obj, Object obj2) {
        return obj == obj2;
    }

    public long WfEYtijf() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        Object ADIKda = t1Var.ADIKda(new oOwmwT(WmKiLjjMF.class, Executor.class));
        ADIKda.getClass();
        return new ypHWXh((Executor) ADIKda);
    }

    @Override // defpackage.djjszFd
    public Object f6rOkeW() {
        return new wcMtE16(true);
    }

    @Override // defpackage.djjszFd
    public Object l844Z(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            uw9Rlp wZgCypW2 = uw9Rlp.wZgCypW(fileInputStream);
            wcMtE16 wcmte16 = new wcMtE16(false);
            TrnL6TD[] trnL6TDArr = (TrnL6TD[]) Arrays.copyOf(new TrnL6TD[0], 0);
            wcmte16.whjgU();
            if (trnL6TDArr.length > 0) {
                TrnL6TD trnL6TD = trnL6TDArr[0];
                throw null;
            }
            Map yzolvGg2 = wZgCypW2.yzolvGg();
            yzolvGg2.getClass();
            for (Map.Entry entry : yzolvGg2.entrySet()) {
                String str = (String) entry.getKey();
                UXcma1O0j uXcma1O0j = (UXcma1O0j) entry.getValue();
                str.getClass();
                uXcma1O0j.getClass();
                int YjE2wtb22 = uXcma1O0j.YjE2wtb2();
                switch (YjE2wtb22 == 0 ? -1 : ySirIMP2.f6rOkeW[v9PYFr2V.YjE2wtb2(YjE2wtb22)]) {
                    case -1:
                        throw new PNYoZZd("Value case Net_is null.", null);
                    case 0:
                    default:
                        Analytics_hLre3N.ADIKda();
                        return null;
                    case 1:
                        wcmte16.ul9uLJUM(new ippwg(str), Boolean.valueOf(uXcma1O0j.rGxYDgGQl()));
                        break;
                    case 2:
                        wcmte16.ul9uLJUM(new ippwg(str), Float.valueOf(uXcma1O0j.kYyJL6z()));
                        break;
                    case 3:
                        wcmte16.ul9uLJUM(new ippwg(str), Double.valueOf(uXcma1O0j.LjzdkTaiR()));
                        break;
                    case 4:
                        wcmte16.ul9uLJUM(new ippwg(str), Integer.valueOf(uXcma1O0j.u7AVZt5()));
                        break;
                    case 5:
                        wcmte16.ul9uLJUM(new ippwg(str), Long.valueOf(uXcma1O0j.nccOKIk2y()));
                        break;
                    case 6:
                        ippwg ippwgVar = new ippwg(str);
                        String efpUr2 = uXcma1O0j.efpUr();
                        efpUr2.getClass();
                        wcmte16.ul9uLJUM(ippwgVar, efpUr2);
                        break;
                    case 7:
                        ippwg ippwgVar2 = new ippwg(str);
                        yNnLs LyrUgTu2 = uXcma1O0j.wG8XtF().LyrUgTu();
                        LyrUgTu2.getClass();
                        wcmte16.ul9uLJUM(ippwgVar2, BVWVeKmIb.veVFw0SX(LyrUgTu2));
                        break;
                    case 8:
                        ippwg ippwgVar3 = new ippwg(str);
                        T7GWHzI O6GpiiET2 = uXcma1O0j.O6GpiiET();
                        int size = O6GpiiET2.size();
                        if (size == 0) {
                            bArr = rrq6Us.whjgU;
                        } else {
                            byte[] bArr2 = new byte[size];
                            O6GpiiET2.ETXmI(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        wcmte16.ul9uLJUM(ippwgVar3, bArr);
                        break;
                    case 9:
                        throw new PNYoZZd("Value not set.", null);
                }
            }
            return new wcMtE16(new LinkedHashMap(wcmte16.f6rOkeW()), true);
        } catch (aQyFXlK e) {
            throw new PNYoZZd("Unable to parse preferences proto.", e);
        }
    }

    public rm0 nATouEU(Looper looper, Handler.Callback callback) {
        return new rm0(new Handler(looper, callback));
    }

    public String toString() {
        switch (this.ADIKda) {
            case 18:
                return "ReferentialEqualityPolicy";
            case 21:
                return "Start";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.eal0ih
    public Rect ul9uLJUM(Activity activity) {
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!activity.isInMultiWindowMode()) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", AuthConfig.PLATFORM);
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
                return rect;
            }
            int i2 = rect.right + dimensionPixelSize;
            if (i2 == point.x) {
                rect.right = i2;
            }
        }
        return rect;
    }

    @Override // defpackage.djjszFd
    public void whjgU(Object obj, thljBJY thljbjy) {
        b8G2emmL f6rOkeW;
        Map f6rOkeW2 = ((wcMtE16) obj).f6rOkeW();
        AY3s0A4y LyrUgTu2 = uw9Rlp.LyrUgTu();
        for (Map.Entry entry : f6rOkeW2.entrySet()) {
            ippwg ippwgVar = (ippwg) entry.getKey();
            Object value = entry.getValue();
            String str = ippwgVar.f6rOkeW;
            if (value instanceof Boolean) {
                hOOeORbL wDcZsq = UXcma1O0j.wDcZsq();
                boolean booleanValue = ((Boolean) value).booleanValue();
                wDcZsq.ezDzCv6();
                UXcma1O0j.VqSO4Lt((UXcma1O0j) wDcZsq.AAWjF6fH, booleanValue);
                f6rOkeW = wDcZsq.f6rOkeW();
            } else if (value instanceof Float) {
                hOOeORbL wDcZsq2 = UXcma1O0j.wDcZsq();
                float floatValue = ((Number) value).floatValue();
                wDcZsq2.ezDzCv6();
                UXcma1O0j.qLct9R1Ik((UXcma1O0j) wDcZsq2.AAWjF6fH, floatValue);
                f6rOkeW = wDcZsq2.f6rOkeW();
            } else if (value instanceof Double) {
                hOOeORbL wDcZsq3 = UXcma1O0j.wDcZsq();
                double doubleValue = ((Number) value).doubleValue();
                wDcZsq3.ezDzCv6();
                UXcma1O0j.wZgCypW((UXcma1O0j) wDcZsq3.AAWjF6fH, doubleValue);
                f6rOkeW = wDcZsq3.f6rOkeW();
            } else if (value instanceof Integer) {
                hOOeORbL wDcZsq4 = UXcma1O0j.wDcZsq();
                int intValue = ((Number) value).intValue();
                wDcZsq4.ezDzCv6();
                UXcma1O0j.rj2oTU((UXcma1O0j) wDcZsq4.AAWjF6fH, intValue);
                f6rOkeW = wDcZsq4.f6rOkeW();
            } else if (value instanceof Long) {
                hOOeORbL wDcZsq5 = UXcma1O0j.wDcZsq();
                long longValue = ((Number) value).longValue();
                wDcZsq5.ezDzCv6();
                UXcma1O0j.ETXmI((UXcma1O0j) wDcZsq5.AAWjF6fH, longValue);
                f6rOkeW = wDcZsq5.f6rOkeW();
            } else if (value instanceof String) {
                hOOeORbL wDcZsq6 = UXcma1O0j.wDcZsq();
                wDcZsq6.ezDzCv6();
                UXcma1O0j.yzolvGg((UXcma1O0j) wDcZsq6.AAWjF6fH, (String) value);
                f6rOkeW = wDcZsq6.f6rOkeW();
            } else if (value instanceof Set) {
                hOOeORbL wDcZsq7 = UXcma1O0j.wDcZsq();
                ilq05 wZgCypW2 = BzKwk.wZgCypW();
                wZgCypW2.ezDzCv6();
                BzKwk.ETXmI((BzKwk) wZgCypW2.AAWjF6fH, (Set) value);
                wDcZsq7.ezDzCv6();
                UXcma1O0j.LyrUgTu((UXcma1O0j) wDcZsq7.AAWjF6fH, (BzKwk) wZgCypW2.f6rOkeW());
                f6rOkeW = wDcZsq7.f6rOkeW();
            } else {
                if (!(value instanceof byte[])) {
                    Analytics_xd5R7wH.UgSSdblux("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                hOOeORbL wDcZsq8 = UXcma1O0j.wDcZsq();
                byte[] bArr = (byte[]) value;
                T7GWHzI pCMOplmOO = T7GWHzI.pCMOplmOO(bArr, 0, bArr.length);
                wDcZsq8.ezDzCv6();
                UXcma1O0j.K9OlLG((UXcma1O0j) wDcZsq8.AAWjF6fH, pCMOplmOO);
                f6rOkeW = wDcZsq8.f6rOkeW();
            }
            LyrUgTu2.getClass();
            str.getClass();
            LyrUgTu2.ezDzCv6();
            uw9Rlp.ETXmI((uw9Rlp) LyrUgTu2.AAWjF6fH).put(str, (UXcma1O0j) f6rOkeW);
        }
        uw9Rlp uw9rlp = (uw9Rlp) LyrUgTu2.f6rOkeW();
        int f6rOkeW3 = uw9rlp.f6rOkeW(null);
        Logger logger = AWlPVa7dD.UgSSdblux;
        if (f6rOkeW3 > 4096) {
            f6rOkeW3 = 4096;
        }
        AWlPVa7dD aWlPVa7dD = new AWlPVa7dD(thljbjy, f6rOkeW3);
        uw9rlp.whjgU(aWlPVa7dD);
        if (aWlPVa7dD.ul9uLJUM > 0) {
            aWlPVa7dD.QVd7WzeM();
        }
    }

    @Override // defpackage.kSsNXz1
    public long yzolvGg(ZsGXTw2sM zsGXTw2sM, int i) {
        String str = ((QM13DLl5f) zsGXTw2sM.yzolvGg).f6rOkeW.f6rOkeW.AAWjF6fH;
        return PoseTrack_ATPsxy9L.HFMOOd6dn(EffectShapeDefinitions.ul9uLJUM(str, i), EffectShapeDefinitions.ezDzCv6(str, i));
    }
}
