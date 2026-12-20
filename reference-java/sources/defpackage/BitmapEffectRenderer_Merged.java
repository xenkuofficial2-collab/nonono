package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.eureka.keytools.R;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.ObjectInputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class BitmapEffectRenderer_Merged implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public static PKZt48 ADIKda;

    public BitmapEffectRenderer_Merged() {
        new ConcurrentHashMap();
    }

    public static void A05T2PMh(Context context, boolean Ads_z) {
        if (Ads_z) {
            int i = s90.whjgU;
            s90.UgSSdblux("This request Net_is sent from a test device.");
            return;
        }
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        String ezDzCv6 = pj0.ezDzCv6(context);
        String LyrUgTu = lwH0w.LyrUgTu("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"", ezDzCv6, "\")) to get test ads on this device.", new StringBuilder(String.valueOf(ezDzCv6).length() + Token.ASSIGN_MUL));
        int i2 = s90.whjgU;
        s90.UgSSdblux(LyrUgTu);
    }

    public static final LinkedHashSet AAWjF6fH(byte[] bArr) {
        bArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                for (int i = 0; i < readInt; i++) {
                    Uri parse = Uri.parse(objectInputStream.readUTF());
                    boolean readBoolean = objectInputStream.readBoolean();
                    parse.getClass();
                    linkedHashSet.add(new aGfEy52Y(readBoolean, parse));
                }
                objectInputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                EffectDef_ts0.DeqBrqJkz(byteArrayInputStream, th);
                throw th2;
            }
        }
        byteArrayInputStream.close();
        return linkedHashSet;
    }

    public static void ABtCvv(bd bdVar, zc zcVar, String... strArr) {
        if (zcVar == null) {
            return;
        }
        h32.YjE2wtb2.QVd7WzeM.getClass();
        bdVar.f6rOkeW(zcVar, SystemClock.elapsedRealtime(), strArr);
    }

    public static final Paint BeCsUfuE(nqDRk nqdrk, float f) {
        Paint paint;
        if (f <= 0.004f || (paint = nqdrk.whjgU) == null) {
            return null;
        }
        int j8bBm6Bc = (int) (EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * paint.getAlpha());
        Paint paint2 = new Paint(paint);
        paint2.setShader(null);
        paint2.setColorFilter(null);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-16777216);
        paint2.setAlpha(j8bBm6Bc);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        return paint2;
    }

    public static float[] DeqBrqJkz(float[] fArr, float[] fArr2) {
        fArr.getClass();
        fArr2.getClass();
        float[] Nz1TwXGk = Nz1TwXGk(fArr2);
        if (Nz1TwXGk != null) {
            return DepthMeshTextureRenderer.BeCsUfuE(fArr, Nz1TwXGk);
        }
        return null;
    }

    public static void EdgpIq(File file, byte[] bArr) {
        file.getClass();
        int i = n41.QVd7WzeM;
        FileOutputStream fileOutputStream = new FileOutputStream(file, s51.qLct9R1Ik.contains(h61.ADIKda));
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static final void HFMOOd6dn(XCDBAfzn xCDBAfzn, float... fArr) {
        xCDBAfzn.UgSSdblux(fArr[0], fArr[1]);
        for (int i = 2; i < fArr.length; i += 2) {
            xCDBAfzn.l844Z(fArr[i], fArr[i + 1]);
        }
        xCDBAfzn.whjgU();
    }

    public static H2ruV HyZdy(float[] fArr, H2ruV h2ruV) {
        h2ruV.getClass();
        float[] fArr2 = new float[4];
        for (int i = 0; i < 4; i++) {
            fArr2[i] = (fArr[i + 8] * h2ruV.ezDzCv6) + (fArr[i + 4] * h2ruV.whjgU) + (fArr[i] * h2ruV.f6rOkeW) + fArr[i + 12];
        }
        return new H2ruV(fArr2[0], fArr2[1], fArr2[2]);
    }

    public static JPznM1 IexGxNR(JPznM1 jPznM1, float[] fArr) {
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(fArr, jPznM1.f6rOkeW);
        cGMDuv8 cgmduv8 = jPznM1.ezDzCv6;
        List<KluSSK> list = cgmduv8.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (KluSSK kluSSK : list) {
            H2ruV vw9q9qHLp = EffectDef_wMIEmhTEE.vw9q9qHLp(fArr, kluSSK.whjgU);
            float f = vw9q9qHLp.f6rOkeW;
            float f2 = vw9q9qHLp.whjgU;
            float f3 = (f2 * f2) + (f * f);
            float f4 = vw9q9qHLp.ezDzCv6;
            float sqrt = (float) Math.sqrt((f4 * f4) + f3);
            arrayList.add(KluSSK.f6rOkeW(kluSSK, sqrt > 1.0E-6f ? vw9q9qHLp.l844Z(1.0f / sqrt) : kluSSK.whjgU, TimelineKeyframeEngine.ezDzCv6, null, HyZdy(fArr, kluSSK.UgSSdblux), TimelineKeyframeEngine.ezDzCv6, 477));
        }
        float[] RB9Whqf = EffectDef_wMIEmhTEE.RB9Whqf(BeCsUfuE);
        cGMDuv8 f6rOkeW = cGMDuv8.f6rOkeW(cgmduv8, arrayList);
        float f5 = -jPznM1.ul9uLJUM;
        A9fVfH659 a9fVfH659 = jPznM1.UgSSdblux;
        return JPznM1.f6rOkeW(jPznM1, BeCsUfuE, RB9Whqf, f6rOkeW, f5, null, a9fVfH659 != null ? A9fVfH659.f6rOkeW(a9fVfH659, DepthMeshTextureRenderer.BeCsUfuE(a9fVfH659.whjgU, fArr), null, 61) : null, 16);
    }

    public static final int JDp16(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.ADIKda(i, "Could not convert ", " to BackoffPolicy"));
        return 0;
    }

    public static void Je7HgT(String str) {
        if (str.length() <= 10000) {
            return;
        }
        String substring = str.substring(0, 30);
        throw new NumberFormatException(lwH0w.LyrUgTu("Number string too large: ", substring, "...", new StringBuilder(substring.length() + 28)));
    }

    public static final int K9OlLG(float f, DataModel_EyVXRY eyVXRY, int i, int i2) {
        if (f == TimelineKeyframeEngine.ezDzCv6) {
            return 0;
        }
        return EffectDef_p54LN8d.Nz1TwXGk((int) Math.rint((((float[]) eyVXRY.ADIKda)[(i * 4) + i2] / f) * 255.0f), 0, 255);
    }

    public static final void LjzdkTaiR(GH189hEdB gH189hEdB, yNf4kkN ynf4kkn, QM13DLl5f qM13DLl5f, long j, float f, dLG4I dlg4i, dLG4I dlg4i2) {
        OEaAD LjzdkTaiR;
        L5V0TO3 ezDzCv6 = ynf4kkn.ezDzCv6();
        if (ezDzCv6 == null) {
            return;
        }
        List list = XVlhE5l1x.f6rOkeW;
        L5V0TO3 ezDzCv62 = ynf4kkn.ezDzCv6();
        if (ezDzCv62 == null) {
            LjzdkTaiR = null;
        } else {
            String str = qM13DLl5f.f6rOkeW.f6rOkeW.AAWjF6fH;
            kYvkGUN kyvkgun = new kYvkGUN(str);
            int length = str.length();
            float[] fArr = new float[length];
            float[] fArr2 = new float[length];
            float[] fArr3 = new float[length];
            float[] fArr4 = new float[length];
            boolean[] zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (kyvkgun.ul9uLJUM(i) && !EffectDef_ahYTF0COw.nxY6Wnl(charAt)) {
                    try {
                        G47j96X f6rOkeW = wycap.f6rOkeW(qM13DLl5f, i, ((int[]) kyvkgun.ETXmI)[i]);
                        fArr[i] = f6rOkeW.f6rOkeW;
                        fArr2[i] = f6rOkeW.whjgU;
                        fArr3[i] = f6rOkeW.ezDzCv6;
                        fArr4[i] = f6rOkeW.ul9uLJUM;
                        zArr[i] = true;
                    } catch (Exception unused) {
                    }
                }
            }
            LjzdkTaiR = Graphics_lc1.LjzdkTaiR(Graphics_lc1.HFMOOd6dn(Graphics_lc1.rGxYDgGQl(length, new f2cltZm(2, fArr), new f2cltZm(3, fArr2), new f2cltZm(4, fArr3), new f2cltZm(5, fArr4), new Graphics_HFC7p(zArr, 19, dlg4i2)), ezDzCv62, f), ezDzCv62, f);
        }
        if (LjzdkTaiR == null) {
            return;
        }
        UI_un0 krCyMP = gH189hEdB.krCyMP();
        long kYyJL6z = krCyMP.kYyJL6z();
        krCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            ((UI_UCRH6ME) krCyMP.AAWjF6fH).wG8XtF(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            GH189hEdB.vw9q9qHLp(gH189hEdB, LjzdkTaiR, ((FLGa5) dlg4i.invoke(new FLGa5(Timeline_an1.ezDzCv6(ezDzCv6.whjgU)))).f6rOkeW, TimelineKeyframeEngine.ezDzCv6, null, 60);
        } finally {
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
        }
    }

    public static String NypfFTf(int i) {
        return i == 0 ? "Clamp" : i == 1 ? "Repeated" : i == 2 ? "Mirror" : i == 3 ? "Decal" : "Unknown";
    }

    public static float[] Nz1TwXGk(float[] fArr) {
        fArr.getClass();
        if (fArr.length != 16) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        double[] dArr = new double[16];
        for (int i = 0; i < 16; i++) {
            dArr[i] = fArr[i];
        }
        double d = dArr[5];
        double d2 = dArr[10];
        double d3 = dArr[15];
        double d4 = dArr[11];
        double d5 = dArr[14];
        double d6 = dArr[9];
        double d7 = dArr[6];
        double d8 = dArr[7];
        double f6rOkeW = x81uH1X.f6rOkeW(d6, d8, d5, (((d * d2) * d3) - ((d * d4) * d5)) - ((d6 * d7) * d3));
        double Ads_d9 = dArr[13];
        double f6rOkeW2 = x81uH1X.f6rOkeW(Ads_d9, d7, d4, f6rOkeW) - ((Ads_d9 * d8) * d2);
        double Graphics_d10 = dArr[4];
        double UI_d11 = -Graphics_d10;
        double d12 = Graphics_d10 * d4;
        double d13 = dArr[8];
        double d14 = d13 * d7;
        double d15 = d13 * d8;
        double d16 = dArr[12];
        double d17 = d16 * d7;
        double d18 = d16 * d8;
        double d19 = (d18 * d2) + ((((d14 * d3) + ((d12 * d5) + ((UI_d11 * d2) * d3))) - (d15 * d5)) - (d17 * d4));
        double d20 = ((Graphics_d10 * d6) * d3) - (d12 * Ads_d9);
        double d21 = d13 * d;
        double UI_d22 = d16 * d;
        double d23 = ((UI_d22 * d4) + ((d15 * Ads_d9) + (d20 - (d21 * d3)))) - (d18 * d6);
        double f6rOkeW3 = (d17 * d6) + ((((d21 * d5) + x81uH1X.f6rOkeW(Graphics_d10, d2, Ads_d9, (UI_d11 * d6) * d5)) - (d14 * Ads_d9)) - (UI_d22 * d2));
        double d24 = dArr[1];
        double d25 = -d24;
        double f6rOkeW4 = x81uH1X.f6rOkeW(d24, d4, d5, d25 * d2 * d3);
        double d26 = dArr[2];
        double d27 = d6 * d26;
        double d28 = dArr[3];
        double d29 = d6 * d28;
        double d30 = Ads_d9 * d26;
        double d31 = Ads_d9 * d28;
        double d32 = (d31 * d2) + ((((d27 * d3) + f6rOkeW4) - (d29 * d5)) - (d30 * d4));
        double d33 = dArr[0];
        double d34 = d33 * d2;
        double d35 = d33 * d4;
        double d36 = d13 * d26;
        double d37 = d13 * d28;
        double d38 = d16 * d26;
        double d39 = d16 * d28;
        double d40 = ((d38 * d4) + ((d37 * d5) + (((d34 * d3) - (d35 * d5)) - (d36 * d3)))) - (d39 * d2);
        double d41 = -d33;
        double d42 = d13 * d24;
        double d43 = d16 * d24;
        double d44 = (d39 * d6) + ((((d42 * d3) + ((d35 * Ads_d9) + ((d41 * d6) * d3))) - (d37 * Ads_d9)) - (d43 * d4));
        double d45 = ((d43 * d2) + ((d36 * Ads_d9) + ((((d33 * d6) * d5) - (d34 * Ads_d9)) - (d42 * d5)))) - (d38 * d6);
        double d46 = d24 * d8;
        double d47 = d * d26;
        double d48 = d * d28;
        double d49 = ((d30 * d8) + ((d48 * d5) + ((((d24 * d7) * d3) - (d46 * d5)) - (d47 * d3)))) - (d31 * d7);
        double UI_d50 = d33 * d8;
        double d51 = Graphics_d10 * d26;
        double MediaCodec_d52 = Graphics_d10 * d28;
        double d53 = (d39 * d7) + ((((d51 * d3) + ((UI_d50 * d5) + ((d41 * d7) * d3))) - (MediaCodec_d52 * d5)) - (d38 * d8));
        double d54 = d33 * d;
        double d55 = Graphics_d10 * d24;
        double d56 = ((d43 * d8) + ((MediaCodec_d52 * Ads_d9) + (((d54 * d3) - (UI_d50 * Ads_d9)) - (d3 * d55)))) - (d39 * d);
        double d57 = d41 * d;
        double d58 = d33 * d7;
        double[] dArr2 = {f6rOkeW2, d32, d49, (d29 * d7) + ((((d47 * d4) + ((d46 * d2) + ((d25 * d7) * d4))) - (d48 * d2)) - (d27 * d8)), d19, d40, d53, ((d36 * d8) + ((MediaCodec_d52 * d2) + (((d58 * d4) - (UI_d50 * d2)) - (d51 * d4)))) - (d37 * d7), d23, d44, d56, (d37 * d) + ((((d4 * d55) + ((UI_d50 * d6) + (d57 * d4))) - (MediaCodec_d52 * d6)) - (d8 * d42)), f6rOkeW3, d45, (d38 * d) + ((((d5 * d55) + ((d58 * Ads_d9) + (d57 * d5))) - (Ads_d9 * d51)) - (d43 * d7)), ((d42 * d7) + ((d51 * d6) + (((d54 * d2) - (d58 * d6)) - (d55 * d2)))) - (d36 * d)};
        double d59 = (d28 * dArr2[12]) + (d26 * dArr2[8]) + (dArr2[4] * d24) + (d33 * dArr2[0]);
        if (Math.abs(d59) <= Double.MAX_VALUE && Math.abs(d59) >= 1.0E-18d) {
            float[] fArr2 = new float[16];
            for (int i2 = 0; i2 < 16; i2++) {
                fArr2[i2] = (float) (dArr2[i2] / d59);
            }
            for (int i3 = 0; i3 < 16; i3++) {
                if (Math.abs(fArr2[i3]) <= Float.MAX_VALUE) {
                }
            }
            return fArr2;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x05cd, code lost:
    
        if (r29 < 1.0f) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0129, code lost:
    
        if (r15.ezDzCv6() == true) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x05f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void O6GpiiET(GH189hEdB gH189hEdB, final int i, float f, float f2, nqDRk nqdrk, QM13DLl5f qM13DLl5f, final String str, float f3, final int i2, CxyMMlU cxyMMlU, int i3) {
        float f4;
        nqDRk nqdrk2;
        int i4;
        Zp39t zp39t;
        Paint paint;
        Paint paint2;
        int i5;
        int i6;
        int i7;
        float f5;
        int Ads_i8;
        int saveLayerAlpha;
        Paint paint3;
        int saveLayer;
        MaskFilter maskFilter;
        int UI_i9;
        float f6;
        Bitmap bitmap;
        Bitmap bitmap2;
        int[] iArr;
        int i10;
        int i11;
        HNN5Y hnn5y;
        HNN5Y hnn5y2;
        Zp39t zp39t2;
        boolean Ads_z;
        float UI_f7;
        Bitmap bitmap3;
        int[] iArr2;
        int i12;
        float[] fArr;
        int i13;
        float whjgU;
        int i14;
        float[] fArr2;
        int[] iArr3;
        float f8;
        float Ads_f9;
        float f10;
        float f11;
        Paint paint4 = nqdrk.ezDzCv6;
        final Paint paint5 = nqdrk.f6rOkeW;
        Zp39t zp39t3 = nqdrk.HFMOOd6dn;
        try {
            G47j96X f6rOkeW = wycap.f6rOkeW(qM13DLl5f, i, i2);
            float f12 = f6rOkeW.ul9uLJUM;
            float f13 = f6rOkeW.ezDzCv6;
            float f14 = f6rOkeW.whjgU;
            float f15 = f6rOkeW.f6rOkeW;
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            Paint paint6 = nqdrk.pCMOplmOO;
            float f16 = nqdrk.ul9uLJUM;
            final Paint paint7 = nqdrk.whjgU;
            if (paint5 == null && paint7 == null && paint4 == null) {
                return;
            }
            int ul9uLJUM = k7lr2i.ul9uLJUM(i);
            final int HFMOOd6dn = qM13DLl5f.HFMOOd6dn(ul9uLJUM);
            final int ezDzCv6 = k7lr2i.ezDzCv6(ul9uLJUM, false);
            if (i < HFMOOd6dn || i >= ezDzCv6) {
                return;
            }
            aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
            rGxYDgGQl.getClass();
            Canvas canvas = Graphics_Huh3c.f6rOkeW;
            final Canvas canvas2 = ((Graphics_YU2hfiI) rGxYDgGQl).f6rOkeW;
            final float f17 = f + f15;
            final float f6rOkeW2 = XVlhE5l1x.f6rOkeW(qM13DLl5f, ul9uLJUM) + f2;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f3 / 100.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            if (cxyMMlU != null) {
                int i15 = cxyMMlU.qLct9R1Ik;
                float f18 = cxyMMlU.VqSO4Lt;
                float f19 = cxyMMlU.K9OlLG;
                HNN5Y hnn5y3 = cxyMMlU.wZgCypW;
                HNN5Y hnn5y4 = cxyMMlU.LyrUgTu;
                if (hnn5y4 == null && hnn5y3 == null && f19 <= TimelineKeyframeEngine.ezDzCv6 && f18 <= TimelineKeyframeEngine.ezDzCv6 && i15 == 0) {
                    f4 = f;
                    nqdrk2 = nqdrk;
                    i4 = i3;
                    zp39t = zp39t3;
                    paint = paint6;
                    paint2 = paint7;
                    i7 = 1;
                    i5 = 255;
                    i6 = 0;
                } else {
                    G47j96X f6rOkeW3 = wycap.f6rOkeW(qM13DLl5f, i, i2);
                    float f20 = f6rOkeW3.f6rOkeW;
                    float f21 = f6rOkeW3.ezDzCv6;
                    int ul9uLJUM2 = k7lr2i.ul9uLJUM(i);
                    float f6rOkeW4 = XVlhE5l1x.f6rOkeW(qM13DLl5f, ul9uLJUM2) + f2;
                    nAWvZYE nawvzye = W76vKx.f6rOkeW;
                    char f6rOkeW5 = W76vKx.f6rOkeW(str.charAt(i), i15, cxyMMlU.rj2oTU);
                    String valueOf = f6rOkeW5 == str.charAt(i) ? null : String.valueOf(f6rOkeW5);
                    if (paint7 != null) {
                        paint3 = paint7;
                    } else if (paint5 == null) {
                        return;
                    } else {
                        paint3 = paint5;
                    }
                    float measureText = valueOf != null ? paint3.measureText(valueOf) : f21 - f20;
                    float f22 = (((f21 - f20) - measureText) / 2.0f) + f + f20;
                    float f23 = f16 + f19;
                    float f24 = f16 + f18;
                    float f25 = f22 - f23;
                    float f26 = f6rOkeW3.whjgU;
                    float f27 = (f2 + f26) - f24;
                    float f28 = (f23 * 2.0f) + measureText;
                    float f29 = (f24 * 2.0f) + (f6rOkeW3.ul9uLJUM - f26);
                    nqdrk.whjgU(f, f2);
                    boolean z2 = hnn5y4 != null ? true : true;
                    if ((hnn5y3 == null || hnn5y3.ezDzCv6() != z2) && f19 == f18) {
                        aj7olK rGxYDgGQl2 = gH189hEdB.krCyMP().rGxYDgGQl();
                        rGxYDgGQl2.getClass();
                        final Canvas canvas3 = ((Graphics_YU2hfiI) rGxYDgGQl2).f6rOkeW;
                        RectF rectF = new RectF(f25, f27, f28 + f25, f29 + f27);
                        final int i16 = 2;
                        final Graphics_JxBnA7jSu jxBnA7jSu = new Graphics_JxBnA7jSu(valueOf, str, i, i2, qM13DLl5f, ul9uLJUM2, f22, f6rOkeW4);
                        BlurMaskFilter blurMaskFilter = f19 > TimelineKeyframeEngine.ezDzCv6 ? new BlurMaskFilter(f19 / 3.0f, BlurMaskFilter.Blur.NORMAL) : null;
                        int saveLayerAlpha2 = j8bBm6Bc < 1.0f ? canvas3.saveLayerAlpha(rectF, EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc * 255.0f), 0, 255)) : -1;
                        try {
                            if (zp39t3 != Zp39t.OUTSIDE) {
                                final int i17 = 1;
                                if (i3 != 1 && paint7 != null) {
                                    rGxYDgGQl(blurMaskFilter, paint7, hnn5y4, new OeH2scV0n() { // from class: N997oymRs
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i18 = i17;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            Paint paint8 = paint7;
                                            Canvas canvas4 = canvas3;
                                            Graphics_JxBnA7jSu jxBnA7jSu2 = jxBnA7jSu;
                                            switch (i18) {
                                                case 0:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 1:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 2:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 3:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                default:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    });
                                }
                                if (i3 != 2 && paint5 != null) {
                                    if (paint6 != null) {
                                        maskFilter = null;
                                        r30 = canvas3.saveLayer(rectF, null);
                                    } else {
                                        maskFilter = null;
                                    }
                                    saveLayer = r30;
                                    if (paint6 != null) {
                                        try {
                                            paint6.setMaskFilter(blurMaskFilter);
                                            jxBnA7jSu.invoke(canvas3, paint6);
                                            paint6.setMaskFilter(maskFilter);
                                        } finally {
                                        }
                                    }
                                    final int i18 = 0;
                                    rGxYDgGQl(blurMaskFilter, paint5, hnn5y3, new OeH2scV0n() { // from class: N997oymRs
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i182 = i18;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            Paint paint8 = paint5;
                                            Canvas canvas4 = canvas3;
                                            Graphics_JxBnA7jSu jxBnA7jSu2 = jxBnA7jSu;
                                            switch (i182) {
                                                case 0:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 1:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 2:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 3:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                default:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    });
                                    if (saveLayer >= 0) {
                                        canvas3.restoreToCount(saveLayer);
                                    }
                                }
                                if (saveLayerAlpha2 >= 0) {
                                    canvas3.restoreToCount(saveLayerAlpha2);
                                    return;
                                }
                                return;
                            }
                            if (i3 == 1 && paint5 != null) {
                                Paint BeCsUfuE = BeCsUfuE(nqdrk, 1.0f - j8bBm6Bc);
                                saveLayer = BeCsUfuE != null ? canvas3.saveLayer(rectF, null) : -1;
                                try {
                                    rGxYDgGQl(blurMaskFilter, paint5, hnn5y3, new OeH2scV0n() { // from class: N997oymRs
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i182 = i16;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            Paint paint8 = paint5;
                                            Canvas canvas4 = canvas3;
                                            Graphics_JxBnA7jSu jxBnA7jSu2 = jxBnA7jSu;
                                            switch (i182) {
                                                case 0:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 1:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 2:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 3:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                default:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    });
                                    if (BeCsUfuE != null) {
                                        BeCsUfuE.setMaskFilter(blurMaskFilter);
                                        jxBnA7jSu.invoke(canvas3, BeCsUfuE);
                                    }
                                    if (saveLayer >= 0) {
                                        canvas3.restoreToCount(saveLayer);
                                    }
                                } finally {
                                    if (saveLayer >= 0) {
                                        canvas3.restoreToCount(saveLayer);
                                    }
                                }
                            }
                            if (i3 == 0 && paint5 != null) {
                                int saveLayer2 = canvas3.saveLayer(rectF, null);
                                try {
                                    final int i19 = 3;
                                    rGxYDgGQl(blurMaskFilter, paint5, hnn5y3, new OeH2scV0n() { // from class: N997oymRs
                                        @Override // defpackage.OeH2scV0n
                                        public final Object f6rOkeW() {
                                            int i182 = i19;
                                            RHta768t rHta768t = RHta768t.f6rOkeW;
                                            Paint paint8 = paint5;
                                            Canvas canvas4 = canvas3;
                                            Graphics_JxBnA7jSu jxBnA7jSu2 = jxBnA7jSu;
                                            switch (i182) {
                                                case 0:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 1:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 2:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                case 3:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                                default:
                                                    jxBnA7jSu2.invoke(canvas4, paint8);
                                                    break;
                                            }
                                            return rHta768t;
                                        }
                                    });
                                    Paint paint8 = new Paint(paint7 == null ? paint5 : paint7);
                                    paint8.setShader(null);
                                    paint8.setColorFilter(null);
                                    paint8.setMaskFilter(blurMaskFilter);
                                    paint8.setStyle(Paint.Style.FILL);
                                    paint8.setColor(-16777216);
                                    paint8.setAlpha(255);
                                    paint8.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                    jxBnA7jSu.invoke(canvas3, paint8);
                                } finally {
                                    canvas3.restoreToCount(saveLayer2);
                                }
                            }
                            if (i3 != 1 && paint7 != null) {
                                final int i20 = 4;
                                rGxYDgGQl(blurMaskFilter, paint7, hnn5y4, new OeH2scV0n() { // from class: N997oymRs
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        int i182 = i20;
                                        RHta768t rHta768t = RHta768t.f6rOkeW;
                                        Paint paint82 = paint7;
                                        Canvas canvas4 = canvas3;
                                        Graphics_JxBnA7jSu jxBnA7jSu2 = jxBnA7jSu;
                                        switch (i182) {
                                            case 0:
                                                jxBnA7jSu2.invoke(canvas4, paint82);
                                                break;
                                            case 1:
                                                jxBnA7jSu2.invoke(canvas4, paint82);
                                                break;
                                            case 2:
                                                jxBnA7jSu2.invoke(canvas4, paint82);
                                                break;
                                            case 3:
                                                jxBnA7jSu2.invoke(canvas4, paint82);
                                                break;
                                            default:
                                                jxBnA7jSu2.invoke(canvas4, paint82);
                                                break;
                                        }
                                        return rHta768t;
                                    }
                                });
                            }
                            if (saveLayerAlpha2 >= 0) {
                                canvas3.restoreToCount(saveLayerAlpha2);
                                return;
                            }
                            return;
                        } finally {
                        }
                        if (saveLayerAlpha2 >= 0) {
                            canvas3.restoreToCount(saveLayerAlpha2);
                        }
                    }
                    String str2 = valueOf;
                    HNN5Y hnn5y5 = hnn5y4;
                    float min = Math.min(1.0f, 1024.0f / Math.max(f28, f29));
                    int ceil = (int) Math.ceil(f28 * min);
                    int DataModel_i21 = ceil < 1 ? 1 : ceil;
                    int ceil2 = (int) Math.ceil(f29 * min);
                    int i22 = ceil2 < 1 ? 1 : ceil2;
                    float f30 = min;
                    HNN5Y hnn5y6 = hnn5y3;
                    Zp39t zp39t4 = zp39t3;
                    Bitmap VqSO4Lt = VqSO4Lt(DataModel_i21, i22, f30, f25, f27, nqdrk, i3, str2, str, i, i2, qM13DLl5f, ul9uLJUM2, f22, f6rOkeW4, false);
                    if (paint5 == null || i3 == 2) {
                        UI_i9 = i3;
                        f6 = f27;
                        bitmap = null;
                    } else {
                        f6 = f27;
                        bitmap = VqSO4Lt(DataModel_i21, i22, f30, f25, f6, nqdrk, i3, str2, str, i, i2, qM13DLl5f, ul9uLJUM2, f22, f6rOkeW4, true);
                        UI_i9 = i3;
                    }
                    int i23 = DataModel_i21 * i22;
                    try {
                        int[] iArr4 = new int[i23];
                        VqSO4Lt.getPixels(iArr4, 0, DataModel_i21, 0, 0, DataModel_i21, i22);
                        Bitmap bitmap4 = VqSO4Lt;
                        int[] iArr5 = iArr4;
                        if (bitmap == null) {
                            bitmap2 = bitmap;
                            i10 = DataModel_i21;
                            i11 = i22;
                            iArr = null;
                        } else {
                            try {
                                Bitmap bitmap5 = bitmap;
                                iArr = new int[i23];
                                try {
                                    bitmap5.getPixels(iArr, 0, DataModel_i21, 0, 0, DataModel_i21, i22);
                                    bitmap2 = bitmap5;
                                    i10 = DataModel_i21;
                                    i11 = i22;
                                } catch (Throwable th) {
                                    th = th;
                                    bitmap2 = bitmap5;
                                    if (bitmap2 != null) {
                                    }
                                    bitmap4.recycle();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bitmap2 = bitmap;
                            }
                        }
                        try {
                            DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                            eyVXRY.ADIKda = new float[i23 * 4];
                            float[] fArr3 = new float[4];
                            float[] fArr4 = new float[4];
                            int i24 = 0;
                            while (i24 < i23) {
                                try {
                                    rj2oTU(iArr5[i24], hnn5y5, fArr3);
                                    if (iArr != null) {
                                        hnn5y = hnn5y5;
                                        hnn5y2 = hnn5y6;
                                        rj2oTU(iArr[i24], hnn5y2, fArr4);
                                    } else {
                                        hnn5y = hnn5y5;
                                        hnn5y2 = hnn5y6;
                                    }
                                    if (paint5 != null) {
                                        hnn5y6 = hnn5y2;
                                        zp39t2 = zp39t4;
                                        if (zp39t2 != Zp39t.OUTSIDE) {
                                            Ads_z = true;
                                            if (UI_i9 != 1) {
                                                UI_f7 = f30;
                                                bitmap3 = bitmap4;
                                                iArr2 = iArr5;
                                                int i25 = 0;
                                                while (i25 < 4) {
                                                    float[] fArr5 = (float[]) eyVXRY.ADIKda;
                                                    int i26 = (i24 * 4) + i25;
                                                    if (Ads_z) {
                                                        i12 = i25;
                                                        whjgU = fArr4[i25];
                                                        fArr = fArr5;
                                                        i13 = i26;
                                                    } else {
                                                        i12 = i25;
                                                        fArr = fArr5;
                                                        i13 = i26;
                                                        whjgU = x81uH1X.whjgU(1.0f - j8bBm6Bc, fArr3[3], 1.0f, fArr4[i25]);
                                                    }
                                                    fArr[i13] = whjgU;
                                                    i25 = i12 + 1;
                                                }
                                            } else if (UI_i9 != 2) {
                                                UI_f7 = f30;
                                                int i27 = 0;
                                                while (i27 < 4) {
                                                    float[] fArr6 = (float[]) eyVXRY.ADIKda;
                                                    int i28 = (i24 * 4) + i27;
                                                    if (Ads_z) {
                                                        i14 = i27;
                                                        f8 = fArr4[i14];
                                                        fArr2 = fArr6;
                                                        Ads_f9 = fArr3[i14];
                                                        VqSO4Lt = bitmap4;
                                                        try {
                                                            f10 = fArr4[3];
                                                            iArr3 = iArr5;
                                                            f11 = 1.0f;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            bitmap4 = VqSO4Lt;
                                                            if (bitmap2 != null) {
                                                                bitmap2.recycle();
                                                            }
                                                            bitmap4.recycle();
                                                            throw th;
                                                        }
                                                    } else {
                                                        i14 = i27;
                                                        fArr2 = fArr6;
                                                        VqSO4Lt = bitmap4;
                                                        iArr3 = iArr5;
                                                        f8 = fArr3[i14];
                                                        Ads_f9 = fArr4[i14];
                                                        f10 = fArr3[3];
                                                        f11 = 1.0f;
                                                    }
                                                    fArr2[i28] = v9PYFr2V.whjgU(f11, f10, Ads_f9, f8);
                                                    i27 = i14 + 1;
                                                    iArr5 = iArr3;
                                                    bitmap4 = VqSO4Lt;
                                                }
                                                bitmap3 = bitmap4;
                                                iArr2 = iArr5;
                                            } else {
                                                UI_f7 = f30;
                                                bitmap3 = bitmap4;
                                                iArr2 = iArr5;
                                                for (int i29 = 0; i29 < 4; i29++) {
                                                    ((float[]) eyVXRY.ADIKda)[(i24 * 4) + i29] = fArr3[i29];
                                                }
                                            }
                                            i24++;
                                            f30 = UI_f7;
                                            iArr5 = iArr2;
                                            zp39t4 = zp39t2;
                                            hnn5y5 = hnn5y;
                                            bitmap4 = bitmap3;
                                        }
                                    } else {
                                        hnn5y6 = hnn5y2;
                                        zp39t2 = zp39t4;
                                    }
                                    Ads_z = false;
                                    if (UI_i9 != 1) {
                                    }
                                    i24++;
                                    f30 = UI_f7;
                                    iArr5 = iArr2;
                                    zp39t4 = zp39t2;
                                    hnn5y5 = hnn5y;
                                    bitmap4 = bitmap3;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (bitmap2 != null) {
                                    }
                                    bitmap4.recycle();
                                    throw th;
                                }
                            }
                            float f31 = f30;
                            VqSO4Lt = bitmap4;
                            int[] iArr6 = iArr5;
                            wZgCypW(eyVXRY, i11, i10, f19 * f31, true);
                            wZgCypW(eyVXRY, i11, i10, f18 * f31, false);
                            for (int i30 = 0; i30 < i23; i30++) {
                                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(((float[]) eyVXRY.ADIKda)[(i30 * 4) + 3], TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                iArr6[i30] = K9OlLG(j8bBm6Bc2, eyVXRY, i30, 2) | (((int) Math.rint(j8bBm6Bc2 * 255.0f)) << 24) | (K9OlLG(j8bBm6Bc2, eyVXRY, i30, 0) << 16) | (K9OlLG(j8bBm6Bc2, eyVXRY, i30, 1) << 8);
                            }
                            VqSO4Lt.setPixels(iArr6, 0, i10, 0, 0, i10, i11);
                            bitmap4 = VqSO4Lt;
                            aj7olK rGxYDgGQl3 = gH189hEdB.krCyMP().rGxYDgGQl();
                            rGxYDgGQl3.getClass();
                            Canvas canvas4 = Graphics_Huh3c.f6rOkeW;
                            Canvas canvas5 = ((Graphics_YU2hfiI) rGxYDgGQl3).f6rOkeW;
                            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc * 255.0f), 0, 255);
                            canvas5.getClass();
                            RectF rectF2 = new RectF(f25, f6, f25 + f28, f6 + f29);
                            Paint paint9 = new Paint();
                            paint9.setAlpha(Nz1TwXGk);
                            paint9.setFilterBitmap(true);
                            canvas5.drawBitmap(bitmap4, (Rect) null, rectF2, paint9);
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                            bitmap4.recycle();
                            return;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        bitmap2 = bitmap;
                    }
                }
            } else {
                f4 = f;
                nqdrk2 = nqdrk;
                i4 = i3;
                zp39t = zp39t3;
                paint = paint6;
                paint2 = paint7;
                i5 = 255;
                i6 = 0;
                i7 = 1;
            }
            if (i4 == i7 && zp39t != Zp39t.OUTSIDE) {
                if (paint5 == null) {
                    return;
                }
                if (paint == null) {
                    v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint5, j8bBm6Bc);
                    return;
                }
                int saveLayerAlpha3 = canvas2.saveLayerAlpha(f17 - f16, (f2 + f14) - f16, (f13 - f15) + f17 + f16, f2 + f12 + f16, EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc * 255.0f), i6, i5));
                v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint, 1.0f);
                v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint5, 1.0f);
                canvas2.restoreToCount(saveLayerAlpha3);
                return;
            }
            Paint paint10 = paint;
            if (i4 == 1) {
                if (paint5 == null) {
                    return;
                }
                nqdrk2.whjgU(f4, f2);
                Paint BeCsUfuE2 = BeCsUfuE(nqdrk2, 1.0f - j8bBm6Bc);
                if (BeCsUfuE2 == null) {
                    v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint5, j8bBm6Bc);
                    return;
                }
                int saveLayerAlpha4 = canvas2.saveLayerAlpha(f17 - f16, (f2 + f14) - f16, (f13 - f15) + f17 + f16, f2 + f12 + f16, EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc * 255.0f), i6, i5));
                v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint5, 1.0f);
                v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, BeCsUfuE2, 1.0f);
                canvas2.restoreToCount(saveLayerAlpha4);
                return;
            }
            if (i4 == 2) {
                nqdrk2.whjgU(f4, f2);
                if (paint2 != null) {
                    v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint2, j8bBm6Bc);
                    return;
                }
                return;
            }
            Paint paint11 = paint2;
            if (paint4 == null && paint10 == null) {
                if (paint5 == null || paint11 == null) {
                    f5 = 1.0f;
                } else {
                    f5 = 1.0f;
                }
                Ads_i8 = i6;
                saveLayerAlpha = Ads_i8 != 0 ? canvas2.saveLayerAlpha(f17 - f16, (f2 + f14) - f16, (f13 - f15) + f17 + f16, f2 + f12 + f16, EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc * 255.0f), i6, i5)) : -1;
                float f32 = Ads_i8 == 0 ? f5 : j8bBm6Bc;
                nqdrk2.whjgU(f4, f2);
                final float f33 = f32;
                nqdrk2.f6rOkeW(new dLG4I() { // from class: sINII
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        Paint paint12 = (Paint) obj;
                        paint12.getClass();
                        BitmapEffectRenderer_Merged.v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint12, f33);
                        return RHta768t.f6rOkeW;
                    }
                });
                if (saveLayerAlpha < 0) {
                    canvas2.restoreToCount(saveLayerAlpha);
                    return;
                }
                return;
            }
            f5 = 1.0f;
            Ads_i8 = 1;
            saveLayerAlpha = Ads_i8 != 0 ? canvas2.saveLayerAlpha(f17 - f16, (f2 + f14) - f16, (f13 - f15) + f17 + f16, f2 + f12 + f16, EffectDef_p54LN8d.Nz1TwXGk((int) (j8bBm6Bc * 255.0f), i6, i5)) : -1;
            if (Ads_i8 == 0) {
            }
            nqdrk2.whjgU(f4, f2);
            final float f332 = f32;
            nqdrk2.f6rOkeW(new dLG4I() { // from class: sINII
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj) {
                    Paint paint12 = (Paint) obj;
                    paint12.getClass();
                    BitmapEffectRenderer_Merged.v1apS(canvas2, str, i, i2, HFMOOd6dn, ezDzCv6, f17, f6rOkeW2, paint12, f332);
                    return RHta768t.f6rOkeW;
                }
            });
            if (saveLayerAlpha < 0) {
            }
        } catch (Exception unused) {
        }
    }

    public static final float UgSSdblux(float f, float f2, double d, float f3, double d2) {
        return (float) ((Math.sin(d2 + d) * f2 * f3) + f);
    }

    public static void UhKhm3qDn(int i, String str, Throwable th) {
        String wZgCypW = H6OWkXZ5h.wZgCypW("Ad failed to load : ", i, new StringBuilder(String.valueOf(i).length() + 20));
        int i2 = s90.whjgU;
        s90.UgSSdblux(wZgCypW);
        s90.whjgU();
        if (i == 3) {
            return;
        }
        h32.YjE2wtb2.pCMOplmOO.l844Z(str, th);
    }

    public static void VIhQS3(File file) {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        Analytics_hLre3N.ETXmI("Unable to create parent directories Ads_of ".concat(file.toString()));
    }

    public static final Bitmap VqSO4Lt(int i, int i2, float f, float f2, float f3, nqDRk nqdrk, int i3, String str, String str2, int i4, int i5, QM13DLl5f qM13DLl5f, int i6, float f4, float f5, boolean Ads_z) {
        Canvas canvas;
        Paint paint;
        String str3;
        int i7;
        int Ads_i8;
        QM13DLl5f qM13DLl5f2;
        int UI_i9;
        float f6;
        float UI_f7;
        String str4;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        Canvas canvas2 = new Canvas(createBitmap);
        canvas2.scale(f, f);
        canvas2.translate(-f2, -f3);
        if (Ads_z) {
            Paint paint2 = nqdrk.f6rOkeW;
            if (paint2 != null) {
                Paint paint3 = nqdrk.pCMOplmOO;
                if (paint3 != null) {
                    str3 = str2;
                    i7 = i4;
                    Ads_i8 = i5;
                    qM13DLl5f2 = qM13DLl5f;
                    UI_i9 = i6;
                    f6 = f4;
                    UI_f7 = f5;
                    canvas = canvas2;
                    str4 = str;
                    qLct9R1Ik(str4, canvas, str3, i7, Ads_i8, qM13DLl5f2, UI_i9, f6, UI_f7, paint3);
                    paint = paint2;
                } else {
                    canvas = canvas2;
                    paint = paint2;
                    str3 = str2;
                    i7 = i4;
                    Ads_i8 = i5;
                    qM13DLl5f2 = qM13DLl5f;
                    UI_i9 = i6;
                    f6 = f4;
                    UI_f7 = f5;
                    str4 = str;
                }
                qLct9R1Ik(str4, canvas, str3, i7, Ads_i8, qM13DLl5f2, UI_i9, f6, UI_f7, paint);
                Canvas canvas3 = canvas;
                if (i3 != 1 && nqdrk.HFMOOd6dn == Zp39t.OUTSIDE) {
                    Paint paint4 = new Paint(paint);
                    paint4.setShader(null);
                    paint4.setStyle(Paint.Style.FILL);
                    paint4.setColor(-16777216);
                    paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    qLct9R1Ik(str, canvas3, str2, i4, i5, qM13DLl5f, i6, f4, f5, paint4);
                    return createBitmap;
                }
            }
        } else {
            Paint paint5 = nqdrk.whjgU;
            if (paint5 != null) {
                qLct9R1Ik(str, canvas2, str2, i4, i5, qM13DLl5f, i6, f4, f5, paint5);
            }
        }
        return createBitmap;
    }

    public static final fQrfCTWK YjE2wtb2(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            fQrfCTWK fqrfctwk = tag instanceof fQrfCTWK ? (fQrfCTWK) tag : null;
            if (fqrfctwk != null) {
                return fqrfctwk;
            }
            Object qLct9R1Ik = Graphics_lc1.qLct9R1Ik(view);
            view = qLct9R1Ik instanceof View ? (View) qLct9R1Ik : null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    public static gy9h6v4x efpUr(List list, nAQQfTi9 naqqfti9) {
        List<r5si7mVN> list2;
        float f;
        r5si7mVN r5si7mvn;
        DataModel_yluye yluyeVar;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.pCMOplmOO(xke4AdRM.f6rOkeW)) {
                arrayList.add(new YyhVdtUrz(xke4AdRM));
            } else if (JmgJQgjg.ADIKda(xke4AdRM.f6rOkeW) && !arrayList.isEmpty()) {
                ((YyhVdtUrz) BVWVeKmIb.Kw4VCW3(arrayList)).whjgU.add(xke4AdRM);
            }
        }
        if (arrayList.isEmpty()) {
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            return new gy9h6v4x(isrlw8zyg, null, 0.5f, isrlw8zyg);
        }
        int i = 0;
        int i2 = 1024;
        Dg554EJZ VqSO4Lt = Timeline_lw0.VqSO4Lt((YyhVdtUrz) arrayList.get(0), naqqfti9, 1024);
        int size = arrayList.size();
        int i3 = 1;
        int i4 = 1;
        while (true) {
            list2 = VqSO4Lt.f6rOkeW;
            if (i4 >= size) {
                break;
            }
            Dg554EJZ VqSO4Lt2 = Timeline_lw0.VqSO4Lt((YyhVdtUrz) arrayList.get(i4), naqqfti9, Math.max(i3, i2 / Math.max(i3, list2.size())));
            List list3 = VqSO4Lt2.f6rOkeW;
            ArrayList arrayList2 = new ArrayList(list3.size() * list2.size());
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((r5si7mVN) it2.next()).l844Z(naqqfti9.whjgU(), naqqfti9.UgSSdblux()));
            }
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                r5si7mVN r5si7mvn2 = (r5si7mVN) it3.next();
                FLai6z l844Z = r5si7mvn2.l844Z(naqqfti9.whjgU(), naqqfti9.UgSSdblux());
                int size2 = arrayList3.size();
                int i5 = i;
                while (i5 < size2) {
                    Object obj = arrayList3.get(i5);
                    i5++;
                    int i6 = i3;
                    FLai6z fLai6z = (FLai6z) obj;
                    int i7 = i;
                    r5si7mVN r5si7mvn3 = new r5si7mVN(arrayList2.size());
                    float f2 = l844Z.f6rOkeW;
                    float f3 = l844Z.whjgU;
                    float f4 = l844Z.ezDzCv6;
                    float f5 = l844Z.ul9uLJUM;
                    float f6 = l844Z.l844Z;
                    float UI_f7 = l844Z.UgSSdblux;
                    ArrayList arrayList4 = arrayList3;
                    float[] fArr = new float[6];
                    fArr[i7] = f2;
                    fArr[i6] = f3;
                    fArr[2] = f4;
                    fArr[3] = f5;
                    fArr[4] = f6;
                    fArr[5] = UI_f7;
                    float f8 = fLai6z.f6rOkeW;
                    float Ads_f9 = fLai6z.whjgU;
                    float f10 = fLai6z.ezDzCv6;
                    float f11 = fLai6z.ul9uLJUM;
                    float f12 = fLai6z.l844Z;
                    float f13 = fLai6z.UgSSdblux;
                    Iterator it4 = it3;
                    float[] fArr2 = new float[6];
                    fArr2[i7] = f8;
                    fArr2[i6] = Ads_f9;
                    fArr2[2] = f10;
                    fArr2[3] = f11;
                    fArr2[4] = f12;
                    fArr2[5] = f13;
                    float[] udFZ2CUi = Timeline_lw0.udFZ2CUi(fArr, fArr2);
                    r5si7mvn3.whjgU = udFZ2CUi[i7];
                    r5si7mvn3.ezDzCv6 = udFZ2CUi[i6];
                    r5si7mvn3.ul9uLJUM = udFZ2CUi[2];
                    r5si7mvn3.l844Z = udFZ2CUi[3];
                    r5si7mvn3.UgSSdblux = udFZ2CUi[4];
                    r5si7mvn3.HFMOOd6dn = udFZ2CUi[5];
                    r5si7mvn3.f6rOkeW(naqqfti9.whjgU(), naqqfti9.UgSSdblux());
                    if (fLai6z.VqSO4Lt != null || l844Z.VqSO4Lt != null) {
                        float[] efpUr = Timeline_lw0.efpUr(l844Z);
                        float[] efpUr2 = Timeline_lw0.efpUr(fLai6z);
                        float[] fArr3 = new float[16];
                        for (int Ads_i8 = i7; Ads_i8 < 16; Ads_i8++) {
                            int UI_i9 = Ads_i8 % 4;
                            int i10 = (Ads_i8 / 4) * 4;
                            fArr3[Ads_i8] = (efpUr[UI_i9 + 12] * efpUr2[i10 + 3]) + (efpUr[UI_i9 + 8] * efpUr2[i10 + 2]) + (efpUr[UI_i9 + 4] * efpUr2[i10 + 1]) + (efpUr[UI_i9] * efpUr2[i10]);
                        }
                        r5si7mvn3.wDcZsq = fArr3;
                    }
                    r5si7mvn3.kYyJL6z = fLai6z.rj2oTU + l844Z.rj2oTU;
                    r5si7mvn3.LyrUgTu = fLai6z.HFMOOd6dn * l844Z.HFMOOd6dn;
                    float f14 = fLai6z.QVd7WzeM;
                    if (f14 > TimelineKeyframeEngine.ezDzCv6) {
                        r5si7mvn = r5si7mvn3;
                        r5si7mvn.pCMOplmOO(fLai6z.pCMOplmOO, fLai6z.ADIKda, fLai6z.AAWjF6fH, f14, fLai6z.ETXmI);
                    } else {
                        r5si7mvn = r5si7mvn3;
                    }
                    float f15 = l844Z.QVd7WzeM;
                    if (f15 > TimelineKeyframeEngine.ezDzCv6) {
                        r5si7mvn.pCMOplmOO(l844Z.pCMOplmOO, l844Z.ADIKda, l844Z.AAWjF6fH, f15, l844Z.ETXmI);
                    }
                    r5si7mVN r5si7mvn4 = r5si7mvn;
                    float f16 = fLai6z.yzolvGg;
                    if (f16 > TimelineKeyframeEngine.ezDzCv6) {
                        r5si7mvn4.rGxYDgGQl = f16;
                        awtYwvbE AAWjF6fH2 = naqqfti9.AAWjF6fH(fLai6z.LyrUgTu, fLai6z.wZgCypW);
                        if (AAWjF6fH2 != null) {
                            float f17 = l844Z.f6rOkeW;
                            float f18 = l844Z.whjgU;
                            float f19 = l844Z.ezDzCv6;
                            float f20 = l844Z.ul9uLJUM;
                            float f21 = l844Z.l844Z;
                            float f22 = l844Z.UgSSdblux;
                            float[] fArr4 = new float[6];
                            fArr4[i7] = f17;
                            fArr4[i6] = f18;
                            fArr4[2] = f19;
                            fArr4[3] = f20;
                            fArr4[4] = f21;
                            fArr4[5] = f22;
                            yluyeVar = Timeline_lw0.LyrUgTu(AAWjF6fH2.f6rOkeW, AAWjF6fH2.whjgU, fArr4);
                        } else {
                            yluyeVar = null;
                        }
                        awtYwvbE LyrUgTu = yluyeVar != null ? naqqfti9.LyrUgTu(((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar.AAWjF6fH).floatValue()) : null;
                        r5si7mvn4.O6GpiiET = LyrUgTu != null ? LyrUgTu.f6rOkeW : fLai6z.LyrUgTu;
                        r5si7mvn4.v1apS = LyrUgTu != null ? LyrUgTu.whjgU : fLai6z.wZgCypW;
                    }
                    float f23 = r5si7mvn2.rGxYDgGQl;
                    if (f23 > TimelineKeyframeEngine.ezDzCv6) {
                        r5si7mvn4.rGxYDgGQl = Math.max(r5si7mvn4.rGxYDgGQl, f23);
                        r5si7mvn4.O6GpiiET = r5si7mvn2.O6GpiiET;
                        r5si7mvn4.v1apS = r5si7mvn2.v1apS;
                    }
                    int i11 = fLai6z.K9OlLG;
                    if (i11 <= 0) {
                        i11 = l844Z.K9OlLG > 0 ? VqSO4Lt.UgSSdblux.size() + l844Z.K9OlLG : i7;
                    }
                    r5si7mvn4.LjzdkTaiR = i11;
                    arrayList2.add(r5si7mvn4);
                    i3 = i6;
                    i = i7;
                    arrayList3 = arrayList4;
                    it3 = it4;
                }
            }
            int i12 = i;
            int i13 = i3;
            ?? r17 = (VqSO4Lt.whjgU || VqSO4Lt2.whjgU) ? i13 : i12;
            String str = VqSO4Lt2.ezDzCv6;
            i4++;
            VqSO4Lt = new Dg554EJZ(arrayList2, r17, str == null ? VqSO4Lt.ezDzCv6 : str, (str != null ? VqSO4Lt2 : VqSO4Lt).ul9uLJUM, VqSO4Lt2.l844Z, BVWVeKmIb.UwABhz(VqSO4Lt2.UgSSdblux, VqSO4Lt.UgSSdblux));
            i3 = i13;
            i = i12;
            i2 = 1024;
        }
        int i14 = i3;
        int i15 = 2;
        float f24 = TimelineKeyframeEngine.ezDzCv6;
        int vMWSEP5G = Timeline_lw0.vMWSEP5G(i, "timeEdge", ((YyhVdtUrz) arrayList.get(i)).f6rOkeW.whjgU);
        float ETXmI = naqqfti9.ETXmI();
        float pCMOplmOO = naqqfti9.pCMOplmOO();
        for (r5si7mVN r5si7mvn5 : list2) {
            float f25 = r5si7mvn5.kYyJL6z;
            if (f25 == f24) {
                f = f24;
            } else if (r5si7mvn5.LyrUgTu <= f24) {
                f = f24;
                r5si7mvn5.kYyJL6z = f;
            } else {
                f = f24;
                float f26 = ETXmI - f25;
                if (pCMOplmOO <= f || (f26 >= f && f26 <= pCMOplmOO)) {
                    if (f26 < f) {
                        if (vMWSEP5G == 2) {
                            r5si7mvn5.LyrUgTu = f;
                            r5si7mvn5.kYyJL6z = f;
                        } else {
                            f26 = f;
                        }
                    }
                    r5si7mvn5.kYyJL6z = ETXmI - f26;
                } else {
                    if (vMWSEP5G == i14) {
                        f26 -= ((float) Math.floor(f26 / pCMOplmOO)) * pCMOplmOO;
                    } else if (vMWSEP5G != i15) {
                        f26 = EffectDef_p54LN8d.j8bBm6Bc(f26, f, pCMOplmOO);
                    } else {
                        r5si7mvn5.LyrUgTu = f;
                        r5si7mvn5.kYyJL6z = f;
                    }
                    r5si7mvn5.kYyJL6z = ETXmI - f26;
                }
            }
            f24 = f;
            i15 = 2;
            i14 = 1;
        }
        int i16 = VqSO4Lt.l844Z;
        if (i16 == 1) {
            list2 = new lfRFENUDn(list2);
        } else if (i16 == 2) {
            list2 = BVWVeKmIb.pKfbhz1(list2, new sYPHYbc(7));
        }
        ?? arrayList5 = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((r5si7mVN) it5.next()).l844Z(naqqfti9.whjgU(), naqqfti9.UgSSdblux()));
        }
        if (!arrayList5.isEmpty()) {
            int size3 = arrayList5.size();
            while (true) {
                if (i >= size3) {
                    break;
                }
                Object obj2 = arrayList5.get(i);
                i++;
                if (((FLai6z) obj2).VqSO4Lt != null) {
                    arrayList5 = BVWVeKmIb.pKfbhz1(arrayList5, new sYPHYbc(8));
                    break;
                }
            }
        }
        return new gy9h6v4x(arrayList5, VqSO4Lt.ezDzCv6, VqSO4Lt.ul9uLJUM, VqSO4Lt.UgSSdblux);
    }

    public static final float ezDzCv6(float f, long j, long j2, long j3) {
        double d = j;
        double d2 = j3 - d;
        double d3 = j2 - d;
        if (d3 < 1.0d) {
            d3 = 1.0d;
        }
        return (((float) EffectDef_p54LN8d.lfEweIeJ(d2 / d3, 0.0d, 1.0d)) * f) + 1.0f;
    }

    public static final int j8bBm6Bc(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i == 5) {
            return 6;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.ADIKda(i, "Could not convert ", " to State"));
        return 0;
    }

    public static float[] jFnKp(float f, float[] fArr) {
        if (Nz1TwXGk(fArr) == null) {
            return null;
        }
        float[] fArr2 = {TimelineKeyframeEngine.ezDzCv6, -1.0f, TimelineKeyframeEngine.ezDzCv6, f};
        float[] fArr3 = new float[4];
        for (int i = 0; i < 4; i++) {
            Iterator it = new yLL1s(0, 3, 1).iterator();
            double d = 0.0d;
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    int nextInt = vga4y9fVar.nextInt();
                    d += fArr2[nextInt] * r14[(i * 4) + nextInt];
                }
            }
            fArr3[i] = (float) d;
        }
        float f2 = fArr3[0];
        float f3 = fArr3[1];
        float f4 = (f3 * f3) + (f2 * f2);
        float f5 = fArr3[2];
        float sqrt = (float) Math.sqrt((f5 * f5) + f4);
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt < 1.0E-12f) {
            return null;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            if (Math.abs(fArr3[i2]) > Float.MAX_VALUE) {
                return null;
            }
        }
        float[] fArr4 = new float[4];
        for (int i3 = 0; i3 < 4; i3++) {
            fArr4[i3] = fArr3[i3] / sqrt;
        }
        return fArr4;
    }

    public static void kYyJL6z(long j, GH189hEdB gH189hEdB, WQyzhWFgF wQyzhWFgF, QM13DLl5f qM13DLl5f) {
        float f = wQyzhWFgF.ul9uLJUM;
        boolean Ads_z = wQyzhWFgF.f6rOkeW;
        float f2 = wQyzhWFgF.l844Z;
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            u7AVZt5(j, gH189hEdB, wQyzhWFgF, qM13DLl5f);
            return;
        }
        rt0wCs rt0wcs = new rt0wCs(f, 4.0f, 1, wQyzhWFgF.ezDzCv6, null, 16);
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i) - f2;
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i2) - f2;
        float intBitsToFloat3 = Float.intBitsToFloat(i);
        long j2 = qM13DLl5f.ezDzCv6;
        float f3 = (int) (j2 >> 32);
        float f4 = (int) (4294967295L & j2);
        G47j96X g47j96X = new G47j96X(intBitsToFloat, intBitsToFloat2, intBitsToFloat3 + f3 + f2, Float.intBitsToFloat(i2) + f4 + f2);
        int i3 = KJpNV64k.f6rOkeW[((Zp39t) wQyzhWFgF.ADIKda).ordinal()];
        if (i3 == 1) {
            if (Ads_z) {
                u7AVZt5(j, gH189hEdB, wQyzhWFgF, qM13DLl5f);
            }
            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, wQyzhWFgF.UgSSdblux, j, 1.0f, rt0wcs, 0, 176);
            return;
        }
        ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
        if (i3 == 2) {
            Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
            LyrUgTu.rj2oTU(1.0f);
            gH189hEdB.krCyMP().rGxYDgGQl().ETXmI(g47j96X, LyrUgTu);
            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, FLGa5.whjgU, j, TimelineKeyframeEngine.ezDzCv6, ytmfren3v, 0, 184);
            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, wQyzhWFgF.UgSSdblux, j, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 5, 56);
            if (Ads_z) {
                p6aM5 p6am5 = (p6aM5) wQyzhWFgF.HFMOOd6dn;
                if (p6am5 == null) {
                    EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, wQyzhWFgF.whjgU, j, TimelineKeyframeEngine.ezDzCv6, ytmfren3v, 4, 56);
                } else {
                    EffectDef_lpDEzQ097.O6GpiiET(gH189hEdB, qM13DLl5f, EffectDef_ts0.VIhQS3(p6am5, f3, f4, (dLG4I) wQyzhWFgF.pCMOplmOO), j, 56);
                }
            }
            gH189hEdB.krCyMP().rGxYDgGQl().VqSO4Lt();
            return;
        }
        if (i3 != 3) {
            Analytics_hLre3N.ADIKda();
            return;
        }
        if (Ads_z) {
            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, wQyzhWFgF.UgSSdblux, j, 1.0f, rt0wcs, 0, 176);
            u7AVZt5(j, gH189hEdB, wQyzhWFgF, qM13DLl5f);
            return;
        }
        Graphics_o35Jb LyrUgTu2 = EffectDef_IbZHUkiv.LyrUgTu();
        LyrUgTu2.rj2oTU(1.0f);
        gH189hEdB.krCyMP().rGxYDgGQl().ETXmI(g47j96X, LyrUgTu2);
        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, wQyzhWFgF.UgSSdblux, j, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 0, 184);
        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, FLGa5.whjgU, j, TimelineKeyframeEngine.ezDzCv6, ytmfren3v, 0, 56);
        gH189hEdB.krCyMP().rGxYDgGQl().VqSO4Lt();
    }

    public static final float l844Z(float f, float f2, double d, float f3, double d2) {
        return (float) ((Math.cos(d2 + d) * f2 * f3) + f);
    }

    public static final int lfEweIeJ(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.ADIKda(i, "Could not convert ", " to OutOfQuotaPolicy"));
        return 0;
    }

    public static Integer nccOKIk2y(Map map) {
        map.getClass();
        int JYycKj = ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "layout", 2.0f));
        if (JYycKj == 2) {
            return Integer.valueOf(ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "rows", 5.0f)) * ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "columns", 5.0f)));
        }
        if (JYycKj == 8) {
            return null;
        }
        if (JYycKj != 11) {
            return Integer.valueOf(ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "count", 8.0f)));
        }
        return Integer.valueOf(ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "layers", 3.0f)) * ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "rows", 5.0f)) * ModelVideoImportPipeline.JYycKj(Timeline_lw0.UhKhm3qDn(map, "columns", 5.0f)));
    }

    public static float[] nxY6Wnl(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = 1.0f - ((f * 2.0f) * f);
        float f6 = f * (-2.0f);
        float UI_f7 = f6 * f2;
        float f8 = f6 * f3;
        float Ads_f9 = 1.0f - ((f2 * 2.0f) * f2);
        float f10 = f2 * (-2.0f);
        float f11 = f10 * f3;
        return new float[]{f5, UI_f7, f8, TimelineKeyframeEngine.ezDzCv6, UI_f7, Ads_f9, f11, TimelineKeyframeEngine.ezDzCv6, f8, f11, 1.0f - ((2.0f * f3) * f3), TimelineKeyframeEngine.ezDzCv6, f6 * f4, f10 * f4, f3 * (-2.0f) * f4, 1.0f};
    }

    public static final void pCMOplmOO(XCDBAfzn xCDBAfzn, float f, float f2, float f3) {
        if (f3 <= TimelineKeyframeEngine.ezDzCv6) {
            HFMOOd6dn(xCDBAfzn, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, f, f2, TimelineKeyframeEngine.ezDzCv6, f2);
            return;
        }
        float f4 = TimelineKeyframeEngine.ezDzCv6 + f3;
        xCDBAfzn.UgSSdblux(f4, TimelineKeyframeEngine.ezDzCv6);
        float f5 = f - f3;
        xCDBAfzn.l844Z(f5, TimelineKeyframeEngine.ezDzCv6);
        xCDBAfzn.f6rOkeW(f5, f4, f3, f3, -1.5707963267948966d, 1.5707963267948966d, false);
        float f6 = f2 - f3;
        xCDBAfzn.l844Z(f, f6);
        xCDBAfzn.f6rOkeW(f5, f6, f3, f3, 0.0d, 1.5707963267948966d, false);
        xCDBAfzn.l844Z(f4, f2);
        xCDBAfzn.f6rOkeW(f4, f6, f3, f3, 1.5707963267948966d, 1.5707963267948966d, false);
        xCDBAfzn.l844Z(TimelineKeyframeEngine.ezDzCv6, f4);
        xCDBAfzn.f6rOkeW(f4, f4, f3, f3, 3.141592653589793d, 1.5707963267948966d, false);
        xCDBAfzn.whjgU();
    }

    public static final void qLct9R1Ik(String str, Canvas canvas, String str2, int i, int i2, QM13DLl5f qM13DLl5f, int i3, float f, float f2, Paint paint) {
        if (str == null) {
            canvas.drawTextRun((CharSequence) str2, i, i2, qM13DLl5f.HFMOOd6dn(i3), qM13DLl5f.whjgU.ezDzCv6(i3, false), f, f2, false, paint);
        } else {
            canvas.drawText(str, f, f2, paint);
        }
    }

    public static final int rDKpR1(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return 6;
        }
        Analytics_hLre3N.wZgCypW(lwH0w.ADIKda(i, "Could not convert ", " to NetworkType"));
        return 0;
    }

    public static final void rGxYDgGQl(BlurMaskFilter blurMaskFilter, Paint paint, HNN5Y hnn5y, OeH2scV0n oeH2scV0n) {
        ColorFilter colorFilter = paint.getColorFilter();
        MaskFilter maskFilter = paint.getMaskFilter();
        if (hnn5y != null) {
            try {
                if (hnn5y.ezDzCv6()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                float f = hnn5y.ul9uLJUM;
                float f2 = 1.0f - f;
                paint.setColorFilter(new ColorMatrixColorFilter(new float[]{f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, hnn5y.f6rOkeW * f * 255.0f, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, hnn5y.whjgU * f * 255.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, f * hnn5y.ezDzCv6 * 255.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, hnn5y.pCMOplmOO, TimelineKeyframeEngine.ezDzCv6}));
            } catch (Throwable th) {
                paint.setColorFilter(colorFilter);
                paint.setMaskFilter(maskFilter);
                throw th;
            }
        }
        if (blurMaskFilter != null) {
            paint.setMaskFilter(blurMaskFilter);
        }
        oeH2scV0n.f6rOkeW();
        paint.setColorFilter(colorFilter);
        paint.setMaskFilter(maskFilter);
    }

    public static final void rj2oTU(int i, HNN5Y hnn5y, float[] fArr) {
        float f = ((i >>> 16) & 255) / 255.0f;
        float f2 = ((i >>> 8) & 255) / 255.0f;
        float f3 = (i & 255) / 255.0f;
        float f4 = (((i >>> 24) & 255) / 255.0f) * (hnn5y != null ? hnn5y.pCMOplmOO : 1.0f);
        if (hnn5y != null) {
            hnn5y.f6rOkeW(f, f2, f3, fArr);
        } else {
            fArr[0] = f;
            fArr[1] = f2;
            fArr[2] = f3;
        }
        fArr[0] = fArr[0] * f4;
        fArr[1] = fArr[1] * f4;
        fArr[2] = fArr[2] * f4;
        fArr[3] = f4;
    }

    public static final void u7AVZt5(long j, GH189hEdB gH189hEdB, WQyzhWFgF wQyzhWFgF, QM13DLl5f qM13DLl5f) {
        p6aM5 p6am5 = (p6aM5) wQyzhWFgF.HFMOOd6dn;
        if (p6am5 == null) {
            EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, wQyzhWFgF.whjgU, j, 1.0f, ytMFren3v.f6rOkeW, 0, 176);
        } else {
            long j2 = qM13DLl5f.ezDzCv6;
            EffectDef_lpDEzQ097.O6GpiiET(gH189hEdB, qM13DLl5f, EffectDef_ts0.VIhQS3(p6am5, (int) (j2 >> 32), (int) (j2 & 4294967295L), (dLG4I) wQyzhWFgF.pCMOplmOO), j, 176);
        }
    }

    public static DataModel_yluye udFZ2CUi(long j, int i, int i2) {
        if (i < 1 || i2 < 1 || j <= 0) {
            return null;
        }
        double min = Math.min(1.0d, Math.sqrt(j / ((UI_r6 * r7) * 10)));
        int i3 = (int) (((i + 1) / 2) * min);
        int i4 = (int) (((i2 + 1) / 2) * min);
        if (i3 < 16 || i4 < 16) {
            return null;
        }
        return new DataModel_yluye(Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public static final float ul9uLJUM(LinkedHashMap linkedHashMap, dqe5KkZ dqe5kkz, TjRrM3 tjRrM3) {
        kMVczY kmvczy = (kMVczY) linkedHashMap.get(tjRrM3);
        if (kmvczy != null) {
            return PoseTrack_qaKvrPKX.O6GpiiET(dqe5kkz, kmvczy);
        }
        switch (W3zzWZ.whjgU[tjRrM3.ordinal()]) {
            case 1:
                break;
            case 2:
            case 8:
                break;
            case 3:
            case 6:
            case 12:
            case 13:
            case 14:
                break;
            case 4:
                break;
            case 5:
                break;
            case 7:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            default:
                Analytics_hLre3N.ADIKda();
                break;
        }
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static final void v1apS(Canvas canvas, String str, int i, int i2, int i3, int i4, float f, float f2, Paint paint, float f3) {
        int alpha = paint.getAlpha();
        if (f3 < 1.0f) {
            paint.setAlpha((int) (alpha * f3));
        }
        canvas.drawTextRun((CharSequence) str, i, i2, i3, i4, f, f2, false, paint);
        paint.setAlpha(alpha);
    }

    public static final int vnhhF08tq(int i) {
        if (i == 0) {
            throw null;
        }
        int YjE2wtb2 = v9PYFr2V.YjE2wtb2(i);
        if (YjE2wtb2 == 0) {
            return 0;
        }
        int i2 = 1;
        if (YjE2wtb2 != 1) {
            i2 = 2;
            if (YjE2wtb2 != 2) {
                i2 = 3;
                if (YjE2wtb2 != 3) {
                    i2 = 4;
                    if (YjE2wtb2 != 4) {
                        if (YjE2wtb2 == 5) {
                            return 5;
                        }
                        Analytics_hLre3N.ADIKda();
                        return 0;
                    }
                }
            }
        }
        return i2;
    }

    public static BigDecimal w1oFEcp8(String str) {
        Je7HgT(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    public static final PKZt48 wDcZsq() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = lwH0w.HFMOOd6dn(12.0f, 17.27f, 18.18f, 21.0f);
        HFMOOd6dn.ADIKda(-1.64f, -7.03f);
        HFMOOd6dn.pCMOplmOO(22.0f, 9.24f);
        HFMOOd6dn.ADIKda(-7.19f, -0.61f);
        HFMOOd6dn.pCMOplmOO(12.0f, 2.0f);
        HFMOOd6dn.pCMOplmOO(9.19f, 8.63f);
        HFMOOd6dn.pCMOplmOO(2.0f, 9.24f);
        HFMOOd6dn.ADIKda(5.46f, 4.73f);
        HFMOOd6dn.pCMOplmOO(5.82f, 21.0f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU = d5fsfvv1s.whjgU();
        ADIKda = whjgU;
        return whjgU;
    }

    public static float wG8XtF(float f, float f2) {
        return (1.25f - EffectDef_p54LN8d.j8bBm6Bc(f2, TimelineKeyframeEngine.ezDzCv6, 1.0f)) * Math.max(f, 1.0f);
    }

    public static final void wZgCypW(DataModel_EyVXRY eyVXRY, int i, int i2, float f, boolean Ads_z) {
        float f2;
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        float[] fArr = new float[((float[]) eyVXRY.ADIKda).length];
        int i3 = 9;
        float[] fArr2 = new float[9];
        int i4 = 0;
        while (true) {
            f2 = 4.0f;
            if (i4 >= 9) {
                break;
            }
            float f3 = (i4 - 4) / 4.0f;
            fArr2[i4] = (float) Math.exp((-4.5f) * f3 * f3);
            i4++;
        }
        float OOSfM96gc = vgE25n5N.OOSfM96gc(fArr2);
        int i5 = 0;
        while (i5 < i) {
            int i6 = 0;
            while (i6 < i2) {
                int i7 = 0;
                while (i7 < i3) {
                    int floor = (int) Math.floor(r13);
                    float f4 = ((((i7 - 4) * f) / f2) + (Ads_z ? i6 : i5)) - floor;
                    int Ads_i8 = 0;
                    while (Ads_i8 < 2) {
                        int UI_i9 = Ads_z ? floor + Ads_i8 : i6;
                        int i10 = Ads_z ? i5 : floor + Ads_i8;
                        if (UI_i9 >= 0 && UI_i9 < i2 && i10 >= 0 && i10 < i) {
                            float f5 = (fArr2[i7] / OOSfM96gc) * (Ads_i8 == 0 ? 1.0f - f4 : f4);
                            for (int i11 = 0; i11 < 4; i11++) {
                                int i12 = (((i5 * i2) + i6) * 4) + i11;
                                fArr[i12] = (((float[]) eyVXRY.ADIKda)[(((i10 * i2) + UI_i9) * 4) + i11] * f5) + fArr[i12];
                            }
                        }
                        Ads_i8++;
                    }
                    i7++;
                    i3 = 9;
                    f2 = 4.0f;
                }
                i6++;
                i3 = 9;
                f2 = 4.0f;
            }
            i5++;
            i3 = 9;
            f2 = 4.0f;
        }
        eyVXRY.ADIKda = fArr;
    }

    public static final void whjgU(EXaioM eXaioM, DataModel_yluye yluyeVar, dihi0xo dihi0xoVar, Long l, String str, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        long j;
        long j2;
        yluyeVar.getClass();
        str.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-835780807);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(eXaioM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(yluyeVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(dihi0xoVar) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(l) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 131072 : Parser.ARGC_LIMIT;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            long longValue = ((Number) yluyeVar.ADIKda).longValue();
            long longValue2 = ((Number) yluyeVar.AAWjF6fH).longValue();
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(eXaioM.ul9uLJUM(), a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            xxxBs8 pCMOplmOO = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 30.0f);
            boolean Ads_z = (57344 & i2) == 16384;
            Object NypfFTf = a9wpCYS.NypfFTf();
            boolean z2 = Ads_z;
            Object obj = FIgRr.f6rOkeW;
            if (z2 || NypfFTf == obj) {
                NypfFTf = new dJXlO9avQ(str, 5);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW = PoseTrack_JJERC.f6rOkeW(pCMOplmOO, false, (dLG4I) NypfFTf);
            Long valueOf = Long.valueOf(longValue);
            Long valueOf2 = Long.valueOf(longValue2);
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.UgSSdblux(longValue) | a9wpCYS.UgSSdblux(longValue2) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf2 == obj) {
                NypfFTf2 = new PoseTrack_eDn4e(longValue, longValue2, nxY6Wnl2, nxY6Wnl);
                j = longValue;
                j2 = longValue2;
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                j = longValue;
                j2 = longValue2;
            }
            xxxBs8 whjgU = PoseTrack_xSvDYbMr.whjgU(f6rOkeW, valueOf, valueOf2, (PointerInputEventHandler) NypfFTf2);
            boolean UgSSdblux = a9wpCYS.UgSSdblux(j) | a9wpCYS.UgSSdblux(j2) | a9wpCYS.ADIKda(eXaioM) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (UgSSdblux || NypfFTf3 == obj) {
                Object qRkBa2TK = new QRkBa2TK(eXaioM, dihi0xoVar, j, j2, l, 1);
                a9wpCYS.IlzY9q(qRkBa2TK);
                NypfFTf3 = qRkBa2TK;
            }
            EffectDef_wUzRf.f6rOkeW(whjgU, (dLG4I) NypfFTf3, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new IvNNCZXV(eXaioM, yluyeVar, dihi0xoVar, l, str, dlg4i, i);
        }
    }

    public abstract Typeface ETXmI(Context context, EOUJD[] eoujdArr, int i);

    public abstract Typeface LyrUgTu(Context context, Resources resources, int i, String str);

    public abstract Typeface QVd7WzeM(Context context, OBIHl oBIHl, Resources resources, int i);

    public Typeface yzolvGg(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }
}
