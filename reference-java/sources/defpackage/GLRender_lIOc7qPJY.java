package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import java.Ads_io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_lIOc7qPJY {
    public static int AAWjF6fH;
    public static int ADIKda;
    public static final HashMap BeCsUfuE;
    public static int DeqBrqJkz;
    public static int ETXmI;
    public static final Handler HFMOOd6dn;
    public static int HyZdy;
    public static GLRender_V420hsL1o IexGxNR;
    public static final GLRender_eiF65DCY JDp16;
    public static boolean K9OlLG;
    public static final ConcurrentHashMap LjzdkTaiR;
    public static final HashMap LyrUgTu;
    public static volatile Context Nz1TwXGk;
    public static final Graphics_VeIeXWM O6GpiiET;
    public static int QVd7WzeM;
    public static final p92iyYP VqSO4Lt;
    public static final GLRender_jWmbC7V0 YjE2wtb2;
    public static long efpUr;
    public static String j8bBm6Bc;
    public static int jFnKp;
    public static final ConcurrentHashMap kYyJL6z;
    public static int lfEweIeJ;
    public static volatile boolean nccOKIk2y;
    public static int nxY6Wnl;
    public static int pCMOplmOO;
    public static final Object qLct9R1Ik;
    public static final GLRender_iAknp rDKpR1;
    public static long rGxYDgGQl;
    public static final HashMap rj2oTU;
    public static final ExecutorService u7AVZt5;
    public static final DAfRLw udFZ2CUi;
    public static final ConcurrentHashMap v1apS;
    public static int vnhhF08tq;
    public static final HashMap wDcZsq;
    public static boolean wG8XtF;
    public static boolean wZgCypW;
    public static int yzolvGg;
    public static final Map f6rOkeW = P70L5.VIhQS3(new DataModel_yluye("Warna", "thumbnails/sample_color.jpg"), new DataModel_yluye("Keying", "thumbnails/sample_key.jpg"));
    public static final Map whjgU = P70L5.VIhQS3(new DataModel_yluye("rays", "thumbnails/sample_night_market.png"), new DataModel_yluye("haze_flare", "thumbnails/sample_night_market.png"), new DataModel_yluye("lens_flare", "thumbnails/sample_night_market.png"), new DataModel_yluye("edges_colorize", "thumbnails/sample_color.jpg"), new DataModel_yluye("depth_map", "thumbnails/sample_night_market.png"));
    public static final TOx3m ezDzCv6 = new TOx3m(new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f}, EffectDef_kkE67MZZm.wG8XtF(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f), EffectDef_kkE67MZZm.O6GpiiET(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f));
    public static final TOx3m ul9uLJUM = new TOx3m(new float[]{0.28f, 0.28f, 0.72f, 0.72f}, EffectDef_kkE67MZZm.wG8XtF(0.28f, 0.28f, 0.72f, 0.72f), EffectDef_kkE67MZZm.O6GpiiET(0.28f, 0.28f, 0.72f, 0.72f));
    public static final HashMap l844Z = new HashMap();
    public static final TOx3m UgSSdblux = new TOx3m(new float[]{0.1f, 0.37f, 0.9f, 0.63f}, EffectDef_kkE67MZZm.wG8XtF(0.1f, 0.37f, 0.9f, 0.63f), EffectDef_kkE67MZZm.O6GpiiET(0.1f, 0.37f, 0.9f, 0.63f));

    static {
        HandlerThread handlerThread = new HandlerThread("preview-thumbnails");
        handlerThread.start();
        HFMOOd6dn = new Handler(handlerThread.getLooper());
        LyrUgTu = new HashMap();
        VqSO4Lt = new p92iyYP(8);
        qLct9R1Ik = new Object();
        rj2oTU = new HashMap();
        O6GpiiET = new Graphics_VeIeXWM(25165824, 2);
        v1apS = new ConcurrentHashMap();
        LjzdkTaiR = new ConcurrentHashMap();
        kYyJL6z = new ConcurrentHashMap();
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(2, new sQ0XsBTfx(10));
        newFixedThreadPool.getClass();
        u7AVZt5 = newFixedThreadPool;
        YjE2wtb2 = new GLRender_jWmbC7V0(6);
        wDcZsq = new HashMap();
        GLRender_eiF65DCY eif65dcy = new GLRender_eiF65DCY(new HashMap());
        JDp16 = eif65dcy;
        rDKpR1 = eif65dcy.f6rOkeW;
        BeCsUfuE = new HashMap();
        udFZ2CUi = EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new p92iyYP(9));
    }

    public static final void AAWjF6fH(int i, int i2, ObpsH obpsH, float f, int i3) {
        GLRender_iAknp iaknp = rDKpR1;
        GLRender_iAknp.wZgCypW(iaknp, i3);
        iaknp.getClass();
        GLES20.glViewport(0, 0, 256, 256);
        GLES20.glUseProgram(i);
        l844Z(i, i2);
        rDKpR1(f, i, "uTime");
        Set set = b1iij9XcL.f6rOkeW;
        String str = obpsH.f6rOkeW;
        str.getClass();
        rDKpR1(b1iij9XcL.f6rOkeW.contains(str) ? 0.14f : str.equals("dissolve_pixelmosh") ? 0.025f : TimelineKeyframeEngine.ezDzCv6, i, "uMove");
        yzolvGg(i);
    }

    public static Bitmap ADIKda(Context context, String str) {
        Object qTFpCLH;
        try {
            InputStream open = context.getAssets().open(str);
            try {
                qTFpCLH = BitmapFactory.decodeStream(open);
                EffectDef_ts0.DeqBrqJkz(open, null);
            } finally {
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        return (Bitmap) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    public static void ETXmI(int i, FloatBuffer floatBuffer) {
        JDp16.getClass();
        int glGetAttribLocation = GLES20.glGetAttribLocation(i, "aPos");
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(i, "aTex");
        GLRender_iAknp iaknp = rDKpR1;
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        GLRender_iAknp.ezDzCv6(iaknp, glGetAttribLocation, GLRender_yePm35I.f6rOkeW);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
        GLRender_iAknp.ezDzCv6(iaknp, glGetAttribLocation2, floatBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation2);
    }

    public static void HFMOOd6dn(int i) {
        int i2 = jFnKp;
        rDKpR1.getClass();
        GLES20.glUseProgram(i2);
        l844Z(jFnKp, i);
        yzolvGg(jFnKp);
    }

    public static String JDp16(ObpsH obpsH) {
        String str = obpsH.AAWjF6fH;
        if (str != null || (str = (String) whjgU.get(obpsH.f6rOkeW)) != null) {
            return str;
        }
        String str2 = (String) f6rOkeW.get(obpsH.ezDzCv6);
        return str2 == null ? "thumbnails/sample.jpg" : str2;
    }

    public static final int K9OlLG(int[] iArr, int i, int i2, ObpsH obpsH, float f) {
        int i3 = iArr[0];
        GLRender_iAknp iaknp = rDKpR1;
        GLRender_iAknp.wZgCypW(iaknp, i3);
        iaknp.getClass();
        GLES20.glViewport(0, 0, 256, 256);
        GLES20.glUseProgram(i);
        l844Z(i, i2);
        rDKpR1(f, i, "uTime");
        Set set = b1iij9XcL.f6rOkeW;
        String str = obpsH.f6rOkeW;
        str.getClass();
        rDKpR1(b1iij9XcL.f6rOkeW.contains(str) ? 0.14f : str.equals("dissolve_pixelmosh") ? 0.025f : TimelineKeyframeEngine.ezDzCv6, i, "uMove");
        yzolvGg(i);
        return iArr[0];
    }

    public static List LjzdkTaiR(String str) {
        List LjzdkTaiR2;
        if (str.startsWith("anim:")) {
            LjzdkTaiR2 = (List) LjzdkTaiR.get(str);
        } else if (str.startsWith("sample:")) {
            Bitmap bitmap = (Bitmap) v1apS.get(str);
            if (bitmap != null) {
                LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(bitmap);
            }
            LjzdkTaiR2 = null;
        } else {
            Bitmap bitmap2 = (Bitmap) O6GpiiET.get(str);
            if (bitmap2 != null) {
                LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(bitmap2);
            }
            LjzdkTaiR2 = null;
        }
        return LjzdkTaiR2 == null ? (List) kYyJL6z.get(str) : LjzdkTaiR2;
    }

    public static void LyrUgTu(int i) {
        rDKpR1.getClass();
        GLES20.glEnable(3089);
        GLES20.glScissor(0, 0, Token.CATCH, 256);
        HFMOOd6dn(i);
        GLES20.glScissor(Token.WITH, 0, 2, 256);
        GLES20.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glDisable(3089);
    }

    public static int Nz1TwXGk(ObpsH obpsH) {
        int hashCode = obpsH.f6rOkeW.hashCode();
        Iterator it = obpsH.l844Z.iterator();
        while (it.hasNext()) {
            hashCode = (hashCode * 31) + ((Rq51cP) it.next()).f6rOkeW.hashCode();
        }
        int floatToIntBits = Float.floatToIntBits(obpsH.ADIKda) + ((obpsH.pCMOplmOO.name().hashCode() + ((JDp16(obpsH).hashCode() + ((obpsH.HFMOOd6dn().hashCode() + (hashCode * 31)) * 31)) * 31)) * 31);
        wJmQWKH wjmqwkh = obpsH.QVd7WzeM;
        if (wjmqwkh == null) {
            return floatToIntBits;
        }
        dLG4I dlg4i = (dLG4I) wjmqwkh.l844Z;
        int i = ((((floatToIntBits * 31) + wjmqwkh.f6rOkeW) * 31) + (wjmqwkh.ezDzCv6 ? 1 : 0)) * 31;
        Float f = (Float) wjmqwkh.ul9uLJUM;
        return dlg4i.invoke(Float.valueOf(1.0f)).hashCode() + ((dlg4i.invoke(Float.valueOf(TimelineKeyframeEngine.ezDzCv6)).hashCode() + ((i + (f != null ? Float.floatToIntBits(f.floatValue()) : 0)) * 31)) * 31);
    }

    public static OeH2scV0n O6GpiiET(Context context, String str, int i, int i2, boolean Ads_z, boolean z2, dLG4I dlg4i, OeH2scV0n oeH2scV0n) {
        List LjzdkTaiR2;
        DUAqSB1e dUAqSB1e;
        DUAqSB1e dUAqSB1e2;
        DUAqSB1e dUAqSB1e3;
        DUAqSB1e dUAqSB1e4;
        synchronized (qLct9R1Ik) {
            try {
                LjzdkTaiR2 = LjzdkTaiR(str);
                dUAqSB1e = null;
                if (LjzdkTaiR2 == null) {
                    HashMap hashMap = rj2oTU;
                    DUAqSB1e dUAqSB1e5 = (DUAqSB1e) hashMap.get(str);
                    if (dUAqSB1e5 == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        long j = rGxYDgGQl;
                        rGxYDgGQl = 1 + j;
                        dUAqSB1e4 = new DUAqSB1e(applicationContext, str, i, Ads_z, z2, j, oeH2scV0n);
                        hashMap.put(str, dUAqSB1e4);
                        dUAqSB1e3 = dUAqSB1e4;
                    } else {
                        dUAqSB1e3 = null;
                        dUAqSB1e4 = dUAqSB1e5;
                    }
                    if (dUAqSB1e5 == null || i2 > dUAqSB1e4.pCMOplmOO) {
                        dUAqSB1e4.pCMOplmOO = i2;
                    }
                    if (dlg4i != null) {
                        dUAqSB1e4.QVd7WzeM.add(dlg4i);
                    }
                    DUAqSB1e dUAqSB1e6 = dUAqSB1e3;
                    dUAqSB1e2 = dUAqSB1e4;
                    dUAqSB1e = dUAqSB1e6;
                } else {
                    dUAqSB1e2 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (LjzdkTaiR2 != null) {
            if (dlg4i != null) {
                dlg4i.invoke(LjzdkTaiR2);
            }
            return VqSO4Lt;
        }
        if (dUAqSB1e != null) {
            u7AVZt5.execute(new Graphics_lLZOWzJQI(17, dUAqSB1e));
        } else if (i2 > 0) {
            Handler handler = HFMOOd6dn;
            GLRender_jWmbC7V0 jwmbc7v0 = YjE2wtb2;
            handler.removeCallbacks(jwmbc7v0);
            handler.post(jwmbc7v0);
        }
        return (dlg4i == null || dUAqSB1e2 == null) ? VqSO4Lt : new NjTMcn(dUAqSB1e2, 0, dlg4i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x041f A[Catch: all -> 0x03ef, TryCatch #11 {all -> 0x03ef, blocks: (B:105:0x0392, B:106:0x03a0, B:108:0x03a6, B:114:0x03e4, B:116:0x0454, B:123:0x045f, B:125:0x046f, B:127:0x047f, B:128:0x049c, B:130:0x04a5, B:131:0x04b5, B:134:0x04d6, B:139:0x04e5, B:143:0x0524, B:145:0x053f, B:154:0x057d, B:156:0x0592, B:161:0x059b, B:163:0x05a4, B:169:0x05ba, B:171:0x05c8, B:172:0x05cf, B:175:0x05cd, B:188:0x05e5, B:227:0x03f5, B:231:0x0403, B:235:0x040e, B:238:0x0419, B:240:0x041f, B:241:0x043d, B:242:0x044d, B:247:0x03d1), top: B:104:0x0392 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x090b  */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void QVd7WzeM(Context context, ObpsH obpsH, LinkedHashMap linkedHashMap, Integer num, TOx3m tOx3m, float f) {
        float f2;
        int VqSO4Lt2;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        int glGetUniformLocation;
        String str;
        int i4;
        ?? r4;
        int glGetUniformLocation2;
        Iterator it;
        int size;
        int i5;
        int i6;
        int i7;
        float floatValue;
        float floatValue2;
        HashMap hashMap;
        int Ads_i8;
        HashMap hashMap2;
        boolean Ads_z;
        boolean z2;
        String str2;
        int max;
        int UI_i9;
        String str3;
        DAfRLw dAfRLw;
        int intValue;
        boolean z3;
        int i10;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i11;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        int i12;
        Integer num2;
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        float f3 = f;
        rNQUL1DZ rnqul1dz = obpsH.qLct9R1Ik;
        List list = obpsH.l844Z;
        bS5Un bs5un = obpsH.pCMOplmOO;
        float f4 = obpsH.ADIKda;
        String str17 = obpsH.f6rOkeW;
        if (rnqul1dz == rNQUL1DZ.CONTROL || kYyJL6z(obpsH)) {
            return;
        }
        rNQUL1DZ rnqul1dz2 = rNQUL1DZ.PARTICLES;
        int i13 = 6;
        int i14 = 7;
        GLRender_iAknp iaknp = rDKpR1;
        GLRender_eiF65DCY eif65dcy = JDp16;
        int i15 = 1;
        int i16 = 0;
        if (rnqul1dz == rnqul1dz2) {
            HZG6iE9 hZG6iE9 = (HZG6iE9) ggpwETP.f6rOkeW.get(str17);
            if (hZG6iE9 == null) {
                GLRender_V420hsL1o v420hsL1o = IexGxNR;
                if (v420hsL1o == null) {
                    v420hsL1o = new GLRender_V420hsL1o(eif65dcy, new tw5kSC8X(context, new p92iyYP(i14)));
                    IexGxNR = v420hsL1o;
                }
                if (EffectDef_kpF3wsvz.efpUr(str17, "particular")) {
                    iaknp.getClass();
                    GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    GLES20.glClear(16384);
                } else {
                    HFMOOd6dn(VqSO4Lt(context, JDp16(obpsH)));
                }
                iaknp.getClass();
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 1);
                ixiNe ixine = ixiNe.ADIKda;
                v420hsL1o.f6rOkeW(Graphics_yhKfRoIU.vMWSEP5G(256.0f, 256.0f, ixine), ixine, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 256.0f, 256.0f, 3.2f, Graphics_yhKfRoIU.vMWSEP5G(256.0f, 256.0f, ixine), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, obpsH, obpsH.HFMOOd6dn(), new xPgZWIjS(context, i16), null, null);
                GLES20.glDisable(3042);
                GLES20.glBlendFunc(1, 771);
                return;
            }
            HashMap hashMap3 = BeCsUfuE;
            Object obj = hashMap3.get(str17);
            if (obj == null) {
                obj = (XsWV7) hZG6iE9.invoke(eif65dcy, new tw5kSC8X(context, new p92iyYP(i13)));
                hashMap3.put(str17, obj);
            }
            XsWV7 xsWV7 = (XsWV7) obj;
            int VqSO4Lt3 = VqSO4Lt(context, JDp16(obpsH));
            iaknp.getClass();
            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            GLES20.glClear(16384);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            ixiNe ixine2 = ixiNe.ADIKda;
            float[] vMWSEP5G = Graphics_yhKfRoIU.vMWSEP5G(256.0f, 256.0f, ixine2);
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            Matrix.translateM(fArr, 0, -128.0f, -128.0f, TimelineKeyframeEngine.ezDzCv6);
            try {
                qTFpCLH3 = Boolean.valueOf(xsWV7.f6rOkeW(new pAIEn9G6(obpsH, obpsH.HFMOOd6dn(), LQieKsISC.ADIKda, null, vMWSEP5G, vMWSEP5G, ixine2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 256.0f, 256.0f, 1.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, VqSO4Lt3, null, 256, 256, null, 256.0f, 256.0f, fArr, new eLrpWci2(25), new GLRender_s0O4PQGs(VqSO4Lt3, i15))));
            } catch (Throwable th) {
                qTFpCLH3 = new DataModel_QTFpCLH(th);
            }
            if (DataModel_YFwOZ.f6rOkeW(qTFpCLH3) != null) {
                wG8XtF = true;
            }
            iaknp.f6rOkeW(0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glDisable(3042);
            GLES20.glBlendFunc(1, 771);
            return;
        }
        GLRender_iAknp iaknp2 = iaknp;
        if (num != null) {
            f2 = 1.0f;
            VqSO4Lt2 = num.intValue();
        } else {
            f2 = 1.0f;
            VqSO4Lt2 = VqSO4Lt(context, JDp16(obpsH));
        }
        if (rnqul1dz == rNQUL1DZ.SOURCE) {
            Float f5 = (Float) obpsH.HFMOOd6dn().get("blurAmount");
            if (f5 != null) {
                f2 = f5.floatValue();
            }
            try {
                qTFpCLH = Integer.valueOf(eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "precision mediump float; varying vec2 vTex; uniform float uLen;\nvoid main() {\n    float g = smoothstep(0.38, 0.62, vTex.x);\n    gl_FragColor = vec4(uLen * g, 0.0, 0.0, 1.0);\n}"));
            } catch (Throwable th2) {
                qTFpCLH = new DataModel_QTFpCLH(th2);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = r3;
            }
            int intValue2 = ((Number) qTFpCLH).intValue();
            try {
                qTFpCLH2 = Integer.valueOf(eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uPic;\n        uniform sampler2D uVel;\n        uniform sampler2D uVelMax;\n        uniform vec2 uTexel;\n        uniform float uTaps;\n        uniform float uView;\n        varying vec2 vTex;\n        float px(vec2 v) { return length(v / uTexel); }\n        float noise(vec2 p) { return fract(52.9829189 * fract(dot(p, vec2(0.06711056, 0.00583715)))); }\n        void main() {\n            vec2 p = vTex;\n            vec4 c = texture2D(uPic, p);\n            vec2 vp = texture2D(uVel, p).xy;\n            if (uView > 0.5) {\n                gl_FragColor = vec4(0.5 + vp.x * 4.0, 0.5 + vp.y * 4.0, min(1.0, px(vp) / 64.0), 1.0);\n                return;\n            }\n            vec2 vm = texture2D(uVelMax, p).xy;\n            float lm = px(vm);\n            if (lm < 0.5) { gl_FragColor = c; return; }\n            float Graphics_hp = 0.5 * px(vp);\n            float j = noise(gl_FragCoord.xy);\n            vec4 sum = c;\n            float n = 1.0;\n            for (int i = 0; i < 32; i++) {\n                if (float(i) >= uTaps) break;\n                float t = (float(i) + j) / uTaps - 0.5;\n                vec2 q = p + vm * t;\n                float d = abs(t) * lm;\n                float hq = 0.5 * px(texture2D(uVel, q).xy);\n                float w = clamp(max(hq, Graphics_hp) - d + 1.0, 0.0, 1.0);\n                sum += mix(c, texture2D(uPic, q), w);\n                n += 1.0;\n            }\n            gl_FragColor = sum / n;\n        }\n    ")));
            } catch (Throwable th3) {
                qTFpCLH2 = new DataModel_QTFpCLH(th3);
            }
            int intValue3 = ((Number) (qTFpCLH2 instanceof DataModel_QTFpCLH ? 0 : qTFpCLH2)).intValue();
            if (intValue2 == 0 || intValue3 == 0) {
                if (intValue2 != 0) {
                    eif65dcy.getClass();
                    GLES20.glDeleteProgram(intValue2);
                }
                if (intValue3 != 0) {
                    eif65dcy.getClass();
                    GLES20.glDeleteProgram(intValue3);
                }
                wG8XtF = true;
                HFMOOd6dn(VqSO4Lt2);
                return;
            }
            int rj2oTU2 = rj2oTU();
            try {
                GLRender_iAknp.wZgCypW(iaknp2, rj2oTU2);
                iaknp2.getClass();
                GLES20.glViewport(0, 0, 256, 256);
                GLES20.glUseProgram(intValue2);
                rDKpR1(0.09f * f2, intValue2, "uLen");
                yzolvGg(intValue2);
                GLRender_iAknp.wZgCypW(iaknp2, ADIKda);
                GLES20.glViewport(0, 0, 256, 256);
                GLES20.glUseProgram(intValue3);
                int i17 = 0;
                for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye("uPic", Integer.valueOf(VqSO4Lt2)), new DataModel_yluye("uVel", Integer.valueOf(rj2oTU2)), new DataModel_yluye("uVelMax", Integer.valueOf(rj2oTU2)))) {
                    iaknp2.f6rOkeW(i17);
                    GLES20.glBindTexture(3553, ((Number) yluyeVar.AAWjF6fH).intValue());
                    GLES20.glUniform1i(eif65dcy.l844Z(intValue3, (String) yluyeVar.ADIKda), i17);
                    i17++;
                }
                lfEweIeJ(intValue3, "uTexel", 0.00390625f, 0.00390625f);
                rDKpR1(32.0f, intValue3, "uTaps");
                rDKpR1(TimelineKeyframeEngine.ezDzCv6, intValue3, "uView");
                yzolvGg(intValue3);
                eif65dcy.getClass();
                GLES20.glDeleteTextures(1, new int[]{rj2oTU2}, 0);
                GLES20.glDeleteProgram(intValue2);
                GLES20.glDeleteProgram(intValue3);
                iaknp2.f6rOkeW(0);
                return;
            } finally {
                eif65dcy.getClass();
                GLES20.glDeleteTextures(1, new int[]{rj2oTU2}, 0);
                GLES20.glDeleteProgram(intValue2);
                GLES20.glDeleteProgram(intValue3);
                iaknp2.f6rOkeW(0);
            }
        }
        if (rnqul1dz == rNQUL1DZ.TEMPORAL) {
            boolean contains = b1iij9XcL.f6rOkeW.contains(str17);
            if (contains && num == null) {
                VqSO4Lt2 = u7AVZt5(context, JDp16(obpsH));
            }
            wZgCypW(obpsH, VqSO4Lt2, linkedHashMap, f3, contains ? ul9uLJUM : tOx3m);
            return;
        }
        if (GmKBXCKW.f6rOkeW(context, str17)) {
            wG8XtF = true;
            HFMOOd6dn(VqSO4Lt2);
            return;
        }
        if (f4 > TimelineKeyframeEngine.ezDzCv6) {
            GLRender_iAknp.wZgCypW(iaknp2, QVd7WzeM);
            iaknp2.getClass();
            GLES20.glViewport(0, 0, 256, 256);
            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            GLES20.glClear(16384);
            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) (f4 * 256.0f), 0, Token.WITH);
            int i18 = 256 - (Nz1TwXGk2 * 2);
            GLES20.glViewport(Nz1TwXGk2, Nz1TwXGk2, i18, i18);
            GLES20.glUseProgram(jFnKp);
            l844Z(jFnKp, VqSO4Lt2);
            yzolvGg(jFnKp);
            GLES20.glViewport(0, 0, 256, 256);
            VqSO4Lt2 = QVd7WzeM;
        }
        int i19 = VqSO4Lt2;
        String str18 = "uTime";
        String str19 = "uPreMotionOn";
        String str20 = "uWideCopy";
        String str21 = "uCompSize";
        String str22 = "uSrcTexelSize";
        String str23 = "uTexelSize";
        String str24 = "uInput";
        GLRender_eiF65DCY eif65dcy2 = eif65dcy;
        if (!obpsH.wDcZsq) {
            String str25 = "uCompSize";
            String str26 = "uInput";
            String str27 = "uTexelSize";
            String str28 = "uLayerDuration";
            String str29 = "uTime";
            String str30 = "uLocalToUv";
            ObpsH obpsH2 = obpsH;
            String str31 = "uWideCopy";
            String str32 = str17;
            String str33 = "uPreMotionOn";
            String str34 = "uLayerToLocal";
            int i20 = 0;
            ?? r15 = 1;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            XH4K0BqL PnSrZ3uQZ = BVWVeKmIb.PnSrZ3uQZ(list);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = PnSrZ3uQZ.iterator();
            while (true) {
                BKDHLJ bkdhlj = (BKDHLJ) it2;
                if (!((Iterator) bkdhlj.QVd7WzeM).hasNext()) {
                    break;
                }
                Object next = bkdhlj.next();
                Rq51cP rq51cP = (Rq51cP) ((K0nzAmpx) next).whjgU;
                String str35 = rq51cP.ul9uLJUM;
                List<String> list2 = rq51cP.HFMOOd6dn;
                float f6 = rq51cP.l844Z;
                if (str35 != null) {
                    Float UI_f7 = (Float) linkedHashMap2.get(str35);
                    if (UI_f7 != null) {
                        floatValue2 = UI_f7.floatValue();
                    } else {
                        uPO8W l844Z2 = obpsH2.l844Z(str35);
                        Float valueOf = l844Z2 != null ? Float.valueOf(l844Z2.ezDzCv6) : null;
                        floatValue2 = valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                    }
                    if (floatValue2 >= f6) {
                    }
                }
                if (!list2.isEmpty()) {
                    if (!list2.isEmpty()) {
                        for (String str36 : list2) {
                            Float f8 = (Float) linkedHashMap2.get(str36);
                            if (f8 != null) {
                                floatValue = f8.floatValue();
                            } else {
                                uPO8W l844Z3 = obpsH2.l844Z(str36);
                                Float valueOf2 = l844Z3 != null ? Float.valueOf(l844Z3.ezDzCv6) : null;
                                floatValue = valueOf2 != null ? valueOf2.floatValue() : TimelineKeyframeEngine.ezDzCv6;
                            }
                            if (floatValue >= f6) {
                            }
                        }
                    }
                }
                arrayList2.add(next);
            }
            if (arrayList2.isEmpty()) {
                GLRender_iAknp.wZgCypW(iaknp2, ADIKda);
                HFMOOd6dn(i19);
                return;
            }
            int size2 = arrayList2.size();
            int DataModel_i21 = i19;
            int i22 = 0;
            int i23 = 0;
            GLRender_iAknp iaknp3 = iaknp2;
            while (i23 < size2) {
                Object obj2 = arrayList2.get(i23);
                int i24 = i23 + 1;
                int i25 = i22 + 1;
                if (i22 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                K0nzAmpx k0nzAmpx = (K0nzAmpx) obj2;
                int i26 = k0nzAmpx.f6rOkeW;
                Rq51cP rq51cP2 = (Rq51cP) k0nzAmpx.whjgU;
                int i27 = ((arrayList2.size() - r15) - i22) % 2 == 0 ? ADIKda : AAWjF6fH;
                GLRender_iAknp.wZgCypW(iaknp3, i27);
                String str37 = str32;
                int pCMOplmOO2 = pCMOplmOO(i26, str37, rq51cP2.f6rOkeW);
                if (pCMOplmOO2 == 0) {
                    wG8XtF = r15;
                    HFMOOd6dn(DataModel_i21);
                    return;
                }
                iaknp3.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                GLES20.glClear(16384);
                GLES20.glUseProgram(pCMOplmOO2);
                l844Z(pCMOplmOO2, DataModel_i21);
                eif65dcy2.getClass();
                int glGetUniformLocation3 = GLES20.glGetUniformLocation(pCMOplmOO2, "uOriginal");
                if (glGetUniformLocation3 >= 0) {
                    iaknp3.f6rOkeW(r15);
                    i = 3553;
                    GLES20.glBindTexture(3553, i19);
                    GLES20.glUniform1i(glGetUniformLocation3, r15);
                    iaknp3.f6rOkeW(i20);
                } else {
                    i = 3553;
                }
                int i28 = r15;
                String str38 = str26;
                int glGetUniformLocation4 = GLES20.glGetUniformLocation(pCMOplmOO2, str38);
                str26 = str38;
                if (glGetUniformLocation4 >= 0) {
                    iaknp3.f6rOkeW(3);
                    GLES20.glBindTexture(i, i19);
                    GLES20.glUniform1i(glGetUniformLocation4, 3);
                    iaknp3.f6rOkeW(i20);
                }
                String str39 = str27;
                lfEweIeJ(pCMOplmOO2, str39, 0.00390625f, 0.00390625f);
                lfEweIeJ(pCMOplmOO2, "uSrcTexelSize", 0.00390625f, 0.00390625f);
                String str40 = str25;
                lfEweIeJ(pCMOplmOO2, str40, 1080.0f, 1080.0f);
                List<kGSD9xLP> list3 = obpsH2.K9OlLG;
                if (list3 == null || !list3.isEmpty()) {
                    for (kGSD9xLP kgsd9xlp : list3) {
                        i2 = size2;
                        arrayList = arrayList2;
                        if (kgsd9xlp.ul9uLJUM == k2pIL3F2.VISUAL && kgsd9xlp.f6rOkeW(linkedHashMap2, obpsH2)) {
                            iaknp3.f6rOkeW(7);
                            GLES20.glBindTexture(3553, i19);
                            GLES20.glUniform1i(GLES20.glGetUniformLocation(pCMOplmOO2, "uMap"), 7);
                            float Ads_f9 = (str37.equals("dissolve_luma") || str37.equals("lens_flare") || str37.equals("caustics")) ? TimelineKeyframeEngine.ezDzCv6 : f2;
                            rDKpR1(Ads_f9, pCMOplmOO2, "uMapOn");
                            rDKpR1(Ads_f9, pCMOplmOO2, "uMapRequested");
                            i3 = pCMOplmOO2;
                            j8bBm6Bc(i3, "uMapRect", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f);
                            i20 = 0;
                            iaknp3.f6rOkeW(0);
                            float[] fArr2 = tOx3m.f6rOkeW;
                            j8bBm6Bc(i3, "uLayerRect", fArr2[i20], fArr2[i28], fArr2[2], fArr2[3]);
                            int i29 = i3;
                            String str41 = str31;
                            rDKpR1(TimelineKeyframeEngine.ezDzCv6, i29, str41);
                            String str42 = str33;
                            rDKpR1(TimelineKeyframeEngine.ezDzCv6, i29, str42);
                            String str43 = str29;
                            rDKpR1(f3, i29, str43);
                            str25 = str40;
                            String str44 = str28;
                            rDKpR1(3.0f, i29, str44);
                            String str45 = str34;
                            glGetUniformLocation = GLES20.glGetUniformLocation(i29, str45);
                            if (glGetUniformLocation < 0) {
                                float[] fArr3 = tOx3m.whjgU;
                                iaknp3.getClass();
                                str = str41;
                                i4 = i28;
                                r4 = 0;
                                GLES20.glUniformMatrix3fv(glGetUniformLocation, i4, false, fArr3, 0);
                            } else {
                                str = str41;
                                i4 = i28;
                                r4 = 0;
                            }
                            String str46 = str30;
                            glGetUniformLocation2 = GLES20.glGetUniformLocation(i29, str46);
                            if (glGetUniformLocation2 >= 0) {
                                float[] fArr4 = tOx3m.ezDzCv6;
                                iaknp3.getClass();
                                GLES20.glUniformMatrix3fv(glGetUniformLocation2, i4, r4, fArr4, r4);
                            }
                            List list4 = obpsH2.ul9uLJUM;
                            ArrayList arrayList3 = new ArrayList();
                            it = list4.iterator();
                            while (it.hasNext()) {
                                Object next2 = it.next();
                                Iterator it3 = it;
                                if (!obpsH2.nccOKIk2y.contains(((uPO8W) next2).f6rOkeW)) {
                                    arrayList3.add(next2);
                                }
                                it = it3;
                            }
                            size = arrayList3.size();
                            i5 = 0;
                            while (i5 < size) {
                                Object obj3 = arrayList3.get(i5);
                                i5++;
                                uPO8W upo8w = (uPO8W) obj3;
                                int i30 = size;
                                String str47 = str45;
                                GLRender_eiF65DCY eif65dcy3 = eif65dcy2;
                                int l844Z4 = eif65dcy3.l844Z(i29, upo8w.K9OlLG);
                                if (l844Z4 >= 0) {
                                    Float f10 = (Float) linkedHashMap2.get(upo8w.f6rOkeW);
                                    float floatValue3 = f10 != null ? f10.floatValue() : upo8w.ezDzCv6;
                                    iaknp3.getClass();
                                    GLES20.glUniform1f(l844Z4, floatValue3);
                                }
                                eif65dcy2 = eif65dcy3;
                                size = i30;
                                str45 = str47;
                            }
                            str34 = str45;
                            UgSSdblux(i29, linkedHashMap2);
                            int i31 = i27;
                            GLRender_SUeOQ7x sUeOQ7x = new GLRender_SUeOQ7x(i29, 5);
                            int i32 = i19;
                            GLRender_iAknp iaknp4 = rDKpR1;
                            str33 = str42;
                            Object obj4 = iaknp3;
                            GLRender_eiF65DCY eif65dcy4 = eif65dcy2;
                            LinkedHashMap linkedHashMap3 = linkedHashMap2;
                            EffectDef_kpF3wsvz.YjE2wtb2(iaknp4, obpsH, linkedHashMap3, f, sUeOQ7x, null, 0, false, null, 480);
                            obpsH2 = obpsH;
                            linkedHashMap2 = linkedHashMap3;
                            ul9uLJUM(i29, tOx3m);
                            whjgU(i29, obpsH2, linkedHashMap2);
                            ezDzCv6(i29, obpsH2);
                            if (!str37.equals("depth_map")) {
                                HashMap hashMap4 = LyrUgTu;
                                Integer num3 = (Integer) hashMap4.get("thumbnails/sample_night_market_depth.png");
                                if (num3 != null) {
                                    i6 = num3.intValue();
                                } else {
                                    Bitmap ADIKda2 = ADIKda(context, "thumbnails/sample_night_market_depth.png");
                                    if (ADIKda2 != null) {
                                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(ADIKda2, 256, 256, true);
                                        createScaledBitmap.getClass();
                                        int rj2oTU3 = rj2oTU();
                                        GLES20.glBindTexture(3553, rj2oTU3);
                                        GLUtils.texImage2D(3553, 0, createScaledBitmap, 0);
                                        if (!createScaledBitmap.equals(ADIKda2)) {
                                            createScaledBitmap.recycle();
                                        }
                                        ADIKda2.recycle();
                                        hashMap4.put("thumbnails/sample_night_market_depth.png", Integer.valueOf(rj2oTU3));
                                        i6 = rj2oTU3;
                                    }
                                }
                                int glGetUniformLocation5 = GLES20.glGetUniformLocation(i29, "uDepthTex");
                                if (glGetUniformLocation5 >= 0) {
                                    iaknp4.f6rOkeW(6);
                                    GLES20.glBindTexture(3553, i6);
                                    GLES20.glUniform1i(glGetUniformLocation5, 6);
                                    i7 = 0;
                                    iaknp4.f6rOkeW(0);
                                    rDKpR1(3.0f, i29, "uDepthSource");
                                    yzolvGg(i29);
                                    f3 = f;
                                    str32 = str37;
                                    i20 = i7;
                                    str27 = str39;
                                    i23 = i24;
                                    DataModel_i21 = i31;
                                    i22 = i25;
                                    i19 = i32;
                                    arrayList2 = arrayList;
                                    iaknp3 = obj4;
                                    str30 = str46;
                                    eif65dcy2 = eif65dcy4;
                                    str28 = str44;
                                    str29 = str43;
                                    str31 = str;
                                    r15 = 1;
                                    size2 = i2;
                                }
                            }
                            i7 = 0;
                            yzolvGg(i29);
                            f3 = f;
                            str32 = str37;
                            i20 = i7;
                            str27 = str39;
                            i23 = i24;
                            DataModel_i21 = i31;
                            i22 = i25;
                            i19 = i32;
                            arrayList2 = arrayList;
                            iaknp3 = obj4;
                            str30 = str46;
                            eif65dcy2 = eif65dcy4;
                            str28 = str44;
                            str29 = str43;
                            str31 = str;
                            r15 = 1;
                            size2 = i2;
                        } else {
                            i20 = 0;
                            size2 = i2;
                            arrayList2 = arrayList;
                            pCMOplmOO2 = pCMOplmOO2;
                        }
                    }
                }
                i2 = size2;
                arrayList = arrayList2;
                i3 = pCMOplmOO2;
                float[] fArr22 = tOx3m.f6rOkeW;
                j8bBm6Bc(i3, "uLayerRect", fArr22[i20], fArr22[i28], fArr22[2], fArr22[3]);
                int i292 = i3;
                String str412 = str31;
                rDKpR1(TimelineKeyframeEngine.ezDzCv6, i292, str412);
                String str422 = str33;
                rDKpR1(TimelineKeyframeEngine.ezDzCv6, i292, str422);
                String str432 = str29;
                rDKpR1(f3, i292, str432);
                str25 = str40;
                String str442 = str28;
                rDKpR1(3.0f, i292, str442);
                String str452 = str34;
                glGetUniformLocation = GLES20.glGetUniformLocation(i292, str452);
                if (glGetUniformLocation < 0) {
                }
                String str462 = str30;
                glGetUniformLocation2 = GLES20.glGetUniformLocation(i292, str462);
                if (glGetUniformLocation2 >= 0) {
                }
                List list42 = obpsH2.ul9uLJUM;
                ArrayList arrayList32 = new ArrayList();
                it = list42.iterator();
                while (it.hasNext()) {
                }
                size = arrayList32.size();
                i5 = 0;
                while (i5 < size) {
                }
                str34 = str452;
                UgSSdblux(i292, linkedHashMap2);
                int i312 = i27;
                GLRender_SUeOQ7x sUeOQ7x2 = new GLRender_SUeOQ7x(i292, 5);
                int i322 = i19;
                GLRender_iAknp iaknp42 = rDKpR1;
                str33 = str422;
                Object obj42 = iaknp3;
                GLRender_eiF65DCY eif65dcy42 = eif65dcy2;
                LinkedHashMap linkedHashMap32 = linkedHashMap2;
                EffectDef_kpF3wsvz.YjE2wtb2(iaknp42, obpsH, linkedHashMap32, f, sUeOQ7x2, null, 0, false, null, 480);
                obpsH2 = obpsH;
                linkedHashMap2 = linkedHashMap32;
                ul9uLJUM(i292, tOx3m);
                whjgU(i292, obpsH2, linkedHashMap2);
                ezDzCv6(i292, obpsH2);
                if (!str37.equals("depth_map")) {
                }
                i7 = 0;
                yzolvGg(i292);
                f3 = f;
                str32 = str37;
                i20 = i7;
                str27 = str39;
                i23 = i24;
                DataModel_i21 = i312;
                i22 = i25;
                i19 = i322;
                arrayList2 = arrayList;
                iaknp3 = obj42;
                str30 = str462;
                eif65dcy2 = eif65dcy42;
                str28 = str442;
                str29 = str432;
                str31 = str;
                r15 = 1;
                size2 = i2;
            }
            int i33 = i19;
            if (bs5un == bS5Un.SPLIT) {
                LyrUgTu(i33);
                return;
            }
            return;
        }
        int NypfFTf = oq9Xze3p.NypfFTf(list);
        HashMap hashMap5 = new HashMap();
        try {
            Iterator it4 = list.iterator();
            String str48 = "uLayerDuration";
            String str49 = "uLocalToUv";
            String str50 = "uLayerToLocal";
            int i34 = 256;
            int i35 = 0;
            int i36 = i19;
            while (true) {
                if (!it4.hasNext()) {
                    hashMap2 = hashMap5;
                    Ads_z = true;
                    break;
                }
                int i37 = i35 + 1;
                Rq51cP rq51cP3 = (Rq51cP) it4.next();
                String str51 = str18;
                String str52 = rq51cP3.f6rOkeW;
                String str53 = str19;
                float f11 = rq51cP3.whjgU;
                boolean Ads_z4 = rq51cP3.ADIKda;
                int pCMOplmOO3 = pCMOplmOO(i35, str17, str52);
                if (pCMOplmOO3 == 0) {
                    hashMap2 = hashMap5;
                    Ads_z = false;
                    break;
                }
                if (i35 == NypfFTf) {
                    str2 = str17;
                    z2 = Ads_z4;
                    max = 256;
                } else {
                    z2 = Ads_z4;
                    str2 = str17;
                    max = Math.max(2, Math.round(256.0f * f11));
                }
                DAfRLw dAfRLw2 = udFZ2CUi;
                if (i35 == NypfFTf) {
                    intValue = ADIKda;
                    UI_i9 = NypfFTf;
                    str3 = str20;
                    dAfRLw = dAfRLw2;
                } else {
                    Integer valueOf3 = Integer.valueOf(i35);
                    Object obj5 = hashMap5.get(valueOf3);
                    if (obj5 == null) {
                        if (f11 >= f2) {
                            UI_i9 = NypfFTf;
                            if (rq51cP3.pCMOplmOO) {
                            }
                            z3 = false;
                            int rGxYDgGQl2 = rGxYDgGQl(max, max, z3);
                            if (z2) {
                                eif65dcy2.getClass();
                                i10 = rGxYDgGQl2;
                                dAfRLw = dAfRLw2;
                                str3 = str20;
                                GLES20.glTexParameteri(3553, 10241, 9728);
                                GLES20.glTexParameteri(3553, 10240, 9728);
                            } else {
                                i10 = rGxYDgGQl2;
                                str3 = str20;
                                dAfRLw = dAfRLw2;
                            }
                            Integer valueOf4 = Integer.valueOf(i10);
                            hashMap5.put(valueOf3, valueOf4);
                            obj5 = valueOf4;
                        } else {
                            UI_i9 = NypfFTf;
                        }
                        if (!z2 && ((int[]) dAfRLw2.getValue()) != null) {
                            z3 = true;
                            int rGxYDgGQl22 = rGxYDgGQl(max, max, z3);
                            if (z2) {
                            }
                            Integer valueOf42 = Integer.valueOf(i10);
                            hashMap5.put(valueOf3, valueOf42);
                            obj5 = valueOf42;
                        }
                        z3 = false;
                        int rGxYDgGQl222 = rGxYDgGQl(max, max, z3);
                        if (z2) {
                        }
                        Integer valueOf422 = Integer.valueOf(i10);
                        hashMap5.put(valueOf3, valueOf422);
                        obj5 = valueOf422;
                    } else {
                        UI_i9 = NypfFTf;
                        str3 = str20;
                        dAfRLw = dAfRLw2;
                    }
                    intValue = ((Number) obj5).intValue();
                }
                int i38 = intValue;
                GLRender_iAknp.wZgCypW(iaknp2, i38);
                try {
                    iaknp2.getClass();
                    try {
                        GLES20.glViewport(0, 0, max, max);
                        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        GLES20.glClear(16384);
                        GLES20.glUseProgram(pCMOplmOO3);
                        l844Z(pCMOplmOO3, i36);
                        Integer num4 = rq51cP3.ezDzCv6;
                        if (num4 != null && (num2 = (Integer) hashMap5.get(Integer.valueOf(num4.intValue()))) != null) {
                            int intValue4 = num2.intValue();
                            iaknp2.f6rOkeW(2);
                            GLES20.glBindTexture(3553, intValue4);
                            eif65dcy2.getClass();
                            GLES20.glUniform1i(GLES20.glGetUniformLocation(pCMOplmOO3, "uPrev"), 2);
                            iaknp2.f6rOkeW(0);
                        }
                        eif65dcy2.getClass();
                        int glGetUniformLocation6 = GLES20.glGetUniformLocation(pCMOplmOO3, str24);
                        if (glGetUniformLocation6 >= 0) {
                            iaknp2.f6rOkeW(3);
                            GLES20.glBindTexture(3553, i19);
                            GLES20.glUniform1i(glGetUniformLocation6, 3);
                            iaknp2.f6rOkeW(0);
                        }
                        float f12 = f2 / max;
                        lfEweIeJ(pCMOplmOO3, str23, f12, f12);
                        float f13 = f2 / i34;
                        lfEweIeJ(pCMOplmOO3, str22, f13, f13);
                        lfEweIeJ(pCMOplmOO3, str21, 1080.0f, 1080.0f);
                        rDKpR1(((int[]) dAfRLw.getValue()) != null ? f2 : 0.3f, pCMOplmOO3, "uHeadroom");
                        float[] fArr5 = tOx3m.f6rOkeW;
                        try {
                            j8bBm6Bc(pCMOplmOO3, "uLayerRect", fArr5[0], fArr5[1], fArr5[2], fArr5[3]);
                            str4 = str3;
                            rDKpR1(TimelineKeyframeEngine.ezDzCv6, pCMOplmOO3, str4);
                            rDKpR1(TimelineKeyframeEngine.ezDzCv6, pCMOplmOO3, str53);
                            rDKpR1(f, pCMOplmOO3, str51);
                            str5 = str21;
                            str6 = str48;
                            rDKpR1(3.0f, pCMOplmOO3, str6);
                            str7 = str50;
                            int glGetUniformLocation7 = GLES20.glGetUniformLocation(pCMOplmOO3, str7);
                            Integer valueOf5 = Integer.valueOf(glGetUniformLocation7);
                            if (glGetUniformLocation7 < 0) {
                                valueOf5 = null;
                            }
                            if (valueOf5 != null) {
                                int intValue5 = valueOf5.intValue();
                                str8 = str22;
                                str9 = str24;
                                str10 = str51;
                                GLES20.glUniformMatrix3fv(intValue5, 1, false, tOx3m.whjgU, 0);
                            } else {
                                str8 = str22;
                                str9 = str24;
                                str10 = str51;
                            }
                            String str54 = str49;
                            int glGetUniformLocation8 = GLES20.glGetUniformLocation(pCMOplmOO3, str54);
                            Integer valueOf6 = Integer.valueOf(glGetUniformLocation8);
                            if (glGetUniformLocation8 < 0) {
                                valueOf6 = null;
                            }
                            if (valueOf6 != null) {
                                try {
                                    str11 = str23;
                                    i11 = 0;
                                } catch (Throwable th4) {
                                    th = th4;
                                    i11 = 0;
                                }
                                try {
                                    GLES20.glUniformMatrix3fv(valueOf6.intValue(), 1, false, tOx3m.ezDzCv6, 0);
                                } catch (Throwable th5) {
                                    th = th5;
                                    Ads_i8 = i11;
                                    hashMap = hashMap5;
                                    if (!hashMap.isEmpty()) {
                                    }
                                    GLRender_iAknp.wZgCypW(iaknp2, ADIKda);
                                    iaknp2.getClass();
                                    GLES20.glViewport(Ads_i8, Ads_i8, 256, 256);
                                    throw th;
                                }
                            } else {
                                str11 = str23;
                            }
                            List list5 = obpsH.ul9uLJUM;
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it5 = list5.iterator();
                            while (it5.hasNext()) {
                                Object next3 = it5.next();
                                String str55 = str54;
                                Iterator it6 = it5;
                                if (!obpsH.nccOKIk2y.contains(((uPO8W) next3).f6rOkeW)) {
                                    arrayList4.add(next3);
                                }
                                str54 = str55;
                                it5 = it6;
                            }
                            str12 = str54;
                            int size3 = arrayList4.size();
                            int i39 = 0;
                            while (i39 < size3) {
                                Object obj6 = arrayList4.get(i39);
                                int i40 = i39 + 1;
                                uPO8W upo8w2 = (uPO8W) obj6;
                                int i41 = size3;
                                GLRender_eiF65DCY eif65dcy5 = eif65dcy2;
                                try {
                                    int l844Z5 = eif65dcy5.l844Z(pCMOplmOO3, upo8w2.K9OlLG);
                                    if (l844Z5 >= 0) {
                                        eif65dcy2 = eif65dcy5;
                                        i12 = i40;
                                        Float f14 = (Float) linkedHashMap.get(upo8w2.f6rOkeW);
                                        GLES20.glUniform1f(l844Z5, f14 != null ? f14.floatValue() : upo8w2.ezDzCv6);
                                    } else {
                                        eif65dcy2 = eif65dcy5;
                                        i12 = i40;
                                    }
                                    size3 = i41;
                                    i39 = i12;
                                } catch (Throwable th6) {
                                    th = th6;
                                    eif65dcy2 = eif65dcy5;
                                    hashMap = hashMap5;
                                    Ads_i8 = 0;
                                    if (!hashMap.isEmpty()) {
                                        int size4 = hashMap.size();
                                        Collection values = hashMap.values();
                                        values.getClass();
                                        int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(values);
                                        eif65dcy2.getClass();
                                        GLES20.glDeleteTextures(size4, VlVBNV4cW, Ads_i8);
                                    }
                                    GLRender_iAknp.wZgCypW(iaknp2, ADIKda);
                                    iaknp2.getClass();
                                    GLES20.glViewport(Ads_i8, Ads_i8, 256, 256);
                                    throw th;
                                }
                            }
                            UgSSdblux(pCMOplmOO3, linkedHashMap);
                            hashMap = hashMap5;
                            str13 = str11;
                            str14 = str8;
                            str15 = str9;
                            str16 = str10;
                            Ads_i8 = 0;
                        } catch (Throwable th7) {
                            th = th7;
                            hashMap = hashMap5;
                            Ads_i8 = 0;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        Ads_i8 = 0;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    Ads_i8 = 0;
                }
                try {
                    EffectDef_kpF3wsvz.YjE2wtb2(rDKpR1, obpsH, linkedHashMap, f, new GLRender_SUeOQ7x(pCMOplmOO3, 4), null, 0, false, null, 480);
                    ul9uLJUM(pCMOplmOO3, tOx3m);
                    whjgU(pCMOplmOO3, obpsH, linkedHashMap);
                    ezDzCv6(pCMOplmOO3, obpsH);
                    if (z2) {
                        GLES20.glDisable(3024);
                    }
                    yzolvGg(pCMOplmOO3);
                    if (z2) {
                        GLES20.glEnable(3024);
                    }
                    i34 = max;
                    i35 = i37;
                    NypfFTf = UI_i9;
                    hashMap5 = hashMap;
                    i36 = i38;
                    str17 = str2;
                    str49 = str12;
                    str50 = str7;
                    str48 = str6;
                    str18 = str16;
                    str19 = str53;
                    str20 = str4;
                    str21 = str5;
                    str22 = str14;
                    str23 = str13;
                    str24 = str15;
                } catch (Throwable th10) {
                    th = th10;
                    if (!hashMap.isEmpty()) {
                    }
                    GLRender_iAknp.wZgCypW(iaknp2, ADIKda);
                    iaknp2.getClass();
                    GLES20.glViewport(Ads_i8, Ads_i8, 256, 256);
                    throw th;
                }
            }
            if (!hashMap2.isEmpty()) {
                int size5 = hashMap2.size();
                Collection values2 = hashMap2.values();
                values2.getClass();
                int[] VlVBNV4cW2 = BVWVeKmIb.VlVBNV4cW(values2);
                eif65dcy2.getClass();
                GLES20.glDeleteTextures(size5, VlVBNV4cW2, 0);
            }
            GLRender_iAknp.wZgCypW(iaknp2, ADIKda);
            iaknp2.getClass();
            GLES20.glViewport(0, 0, 256, 256);
            if (!Ads_z) {
                wG8XtF = true;
                HFMOOd6dn(i19);
            }
            if (bs5un == bS5Un.SPLIT) {
                LyrUgTu(i19);
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    public static void UgSSdblux(int i, LinkedHashMap linkedHashMap) {
        lfEweIeJ(i, "uLayerBoxPx", 1080.0f, 1080.0f);
        JDp16.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, "uFxInverse");
        if (glGetUniformLocation < 0) {
            return;
        }
        float[] YjE2wtb22 = EffectDef_lpDEzQ097.YjE2wtb2(linkedHashMap, 1080.0f, 1080.0f, 1080.0f, 1080.0f);
        if (YjE2wtb22 == null) {
            YjE2wtb22 = new float[9];
        }
        rDKpR1.getClass();
        GLES20.glUniformMatrix3fv(glGetUniformLocation, 1, false, YjE2wtb22, 0);
    }

    public static int VqSO4Lt(Context context, String str) {
        HashMap hashMap = LyrUgTu;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        Bitmap ADIKda2 = ADIKda(context, str);
        if (ADIKda2 == null) {
            ADIKda2 = !str.equals("thumbnails/sample.jpg") ? ADIKda(context, "thumbnails/sample.jpg") : null;
            if (ADIKda2 == null) {
                ADIKda2 = nccOKIk2y();
            }
        }
        int min = Math.min(ADIKda2.getWidth(), ADIKda2.getHeight());
        Bitmap createBitmap = str.equals("thumbnails/sample_night_market.png") ? Bitmap.createBitmap(ADIKda2, (ADIKda2.getWidth() - min) / 2, (ADIKda2.getHeight() - min) / 2, min, min) : ADIKda2;
        createBitmap.getClass();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 256, 256, true);
        createScaledBitmap.getClass();
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postScale(1.0f, -1.0f, 128.0f, 128.0f);
        Bitmap createBitmap2 = Bitmap.createBitmap(createScaledBitmap, 0, 0, 256, 256, matrix, false);
        createBitmap2.getClass();
        int rj2oTU2 = rj2oTU();
        rDKpR1.getClass();
        GLES20.glBindTexture(3553, rj2oTU2);
        JDp16.getClass();
        GLUtils.texImage2D(3553, 0, createBitmap2, 0);
        if (!createBitmap2.equals(createScaledBitmap)) {
            createBitmap2.recycle();
        }
        if (!createScaledBitmap.equals(createBitmap)) {
            createScaledBitmap.recycle();
        }
        if (!createBitmap.equals(ADIKda2)) {
            createBitmap.recycle();
        }
        ADIKda2.recycle();
        hashMap.put(str, Integer.valueOf(rj2oTU2));
        return rj2oTU2;
    }

    public static OeH2scV0n YjE2wtb2(Context context, ObpsH obpsH, int i, Graphics_EP5YqZ eP5YqZ) {
        if (obpsH.qLct9R1Ik == rNQUL1DZ.CONTROL || kYyJL6z(obpsH)) {
            return VqSO4Lt;
        }
        Context applicationContext = context.getApplicationContext();
        Nz1TwXGk = applicationContext;
        applicationContext.getClass();
        return O6GpiiET(applicationContext, lwH0w.ETXmI("fx:", obpsH.f6rOkeW), Nz1TwXGk(obpsH), i, false, false, eP5YqZ, new GLRender_yfKa3Cq9(24, new Billing_d7QC5z58(applicationContext, 29, obpsH)));
    }

    public static Bitmap efpUr() {
        ByteBuffer order = ByteBuffer.allocateDirect(262144).order(ByteOrder.nativeOrder());
        order.getClass();
        rDKpR1.getClass();
        GLES20.glReadPixels(0, 0, 256, 256, 6408, 5121, order);
        order.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        createBitmap.copyPixelsFromBuffer(order);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postScale(1.0f, -1.0f, 128.0f, 128.0f);
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, 256, 256, matrix, false);
        createBitmap2.getClass();
        return createBitmap2;
    }

    public static void ezDzCv6(int i, ObpsH obpsH) {
        MediaCodec_y40 y40Var = obpsH.VqSO4Lt;
        if (y40Var == null) {
            return;
        }
        GLRender_eiF65DCY eif65dcy = JDp16;
        eif65dcy.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, "uSpectrum");
        if (glGetUniformLocation < 0) {
            return;
        }
        GLRender_iAknp iaknp = rDKpR1;
        iaknp.f6rOkeW(6);
        if (yzolvGg == 0) {
            yzolvGg = EffectDef_uz.VqSO4Lt(eif65dcy, 3553, 9728, 9728, 33071, 33071);
        }
        EffectDef_uz.w1oFEcp8(eif65dcy, yzolvGg, EffectDef_VVuLd.qLct9R1Ik((List) y40Var.QVd7WzeM));
        GLES20.glBindTexture(3553, yzolvGg);
        GLES20.glUniform1i(glGetUniformLocation, 6);
        iaknp.f6rOkeW(0);
    }

    public static int f6rOkeW() {
        if (vnhhF08tq == 0) {
            vnhhF08tq = rj2oTU();
        }
        return vnhhF08tq;
    }

    public static void j8bBm6Bc(int i, String str, float f, float f2, float f3, float f4) {
        JDp16.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        if (glGetUniformLocation >= 0) {
            rDKpR1.getClass();
            GLES20.glUniform4f(glGetUniformLocation, f, f2, f3, f4);
        }
    }

    public static boolean kYyJL6z(ObpsH obpsH) {
        rNQUL1DZ rnqul1dz = obpsH.qLct9R1Ik;
        return rnqul1dz == rNQUL1DZ.REPEATER || rnqul1dz == rNQUL1DZ.REPEATER_MODIFIER;
    }

    public static void l844Z(int i, int i2) {
        rDKpR1.f6rOkeW(0);
        GLES20.glBindTexture(3553, i2);
        JDp16.getClass();
        GLES20.glUniform1i(GLES20.glGetUniformLocation(i, "uTexture"), 0);
    }

    public static void lfEweIeJ(int i, String str, float f, float f2) {
        JDp16.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        if (glGetUniformLocation >= 0) {
            rDKpR1.getClass();
            GLES20.glUniform2f(glGetUniformLocation, f, f2);
        }
    }

    public static Bitmap nccOKIk2y() {
        Bitmap createBitmap = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        createBitmap.eraseColor(-12961214);
        return createBitmap;
    }

    public static int pCMOplmOO(int i, String str, String str2) {
        String K9OlLG2;
        Object qTFpCLH;
        int i2;
        Context context = Nz1TwXGk;
        if (context != null) {
            str2 = GmKBXCKW.ezDzCv6(context, str, i, str2);
        }
        if (str2 == null) {
            return 0;
        }
        if (T2AXuk0.w1oFEcp8(str, "plg:")) {
            K9OlLG2 = str + "#" + i + "#h" + str2.hashCode();
        } else {
            K9OlLG2 = H6OWkXZ5h.K9OlLG(str, "#", i);
        }
        if (EffectDef_kpF3wsvz.efpUr(j8bBm6Bc, K9OlLG2) && (i2 = lfEweIeJ) != 0) {
            return i2;
        }
        int i3 = lfEweIeJ;
        if (i3 != 0) {
            JDp16.getClass();
            GLES20.glDeleteProgram(i3);
        }
        try {
            qTFpCLH = Integer.valueOf(JDp16.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y(str2)));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            qTFpCLH = 0;
        }
        int intValue = ((Number) qTFpCLH).intValue();
        lfEweIeJ = intValue;
        j8bBm6Bc = K9OlLG2;
        return intValue;
    }

    public static void qLct9R1Ik(DUAqSB1e dUAqSB1e, List list, boolean Ads_z) {
        List ChGta;
        synchronized (qLct9R1Ik) {
            try {
                HashMap hashMap = rj2oTU;
                if (hashMap.get(dUAqSB1e.whjgU) == dUAqSB1e) {
                    hashMap.remove(dUAqSB1e.whjgU);
                }
                if (list != null) {
                    if (!dUAqSB1e.QVd7WzeM.isEmpty() || dUAqSB1e.l844Z) {
                        String str = dUAqSB1e.whjgU;
                        if (str.startsWith("anim:")) {
                            LjzdkTaiR.put(str, list);
                        } else if (str.startsWith("sample:")) {
                            v1apS.put(str, list.get(0));
                        } else {
                            O6GpiiET.put(str, list.get(0));
                        }
                    }
                    if (Ads_z) {
                        kYyJL6z.put(dUAqSB1e.whjgU, list);
                    }
                }
                ChGta = BVWVeKmIb.ChGta(dUAqSB1e.QVd7WzeM);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list != null && Ads_z) {
            u7AVZt5.execute(new Graphics_gSRIzyH7(dUAqSB1e, 18, list));
        }
        Iterator it = ChGta.iterator();
        while (it.hasNext()) {
            ((dLG4I) it.next()).invoke(list);
        }
    }

    public static void rDKpR1(float f, int i, String str) {
        int l844Z2 = JDp16.l844Z(i, str);
        if (l844Z2 >= 0) {
            rDKpR1.getClass();
            GLES20.glUniform1f(l844Z2, f);
        }
    }

    public static int rGxYDgGQl(int i, int i2, boolean Ads_z) {
        int[] iArr = Ads_z ? (int[]) udFZ2CUi.getValue() : null;
        return EffectDef_uz.K9OlLG(JDp16, i, i2, iArr != null ? iArr[0] : 6408, iArr != null ? iArr[1] : 5121);
    }

    public static int rj2oTU() {
        return rGxYDgGQl(256, 256, false);
    }

    public static int u7AVZt5(Context context, String str) {
        HashMap hashMap = l844Z;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        Bitmap ADIKda2 = ADIKda(context, str);
        if (ADIKda2 == null && (ADIKda2 = ADIKda(context, "thumbnails/sample.jpg")) == null) {
            ADIKda2 = nccOKIk2y();
        }
        Bitmap createBitmap = Bitmap.createBitmap(256, 256, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        RectF rectF = new RectF(71.68f, 71.68f, 184.32f, 184.32f);
        float max = Math.max(rectF.width() / ADIKda2.getWidth(), rectF.height() / ADIKda2.getHeight());
        Paint paint = new Paint(3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(ADIKda2, tileMode, tileMode);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.postScale(max, max);
        matrix.postTranslate(rectF.centerX() - ((ADIKda2.getWidth() * max) / 2.0f), rectF.centerY() - ((ADIKda2.getHeight() * max) / 2.0f));
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        new Canvas(createBitmap).drawRoundRect(rectF, 8.96f, 8.96f, paint);
        android.graphics.Matrix matrix2 = new android.graphics.Matrix();
        matrix2.postScale(1.0f, -1.0f, 128.0f, 128.0f);
        Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, 256, 256, matrix2, false);
        createBitmap2.getClass();
        int rj2oTU2 = rj2oTU();
        rDKpR1.getClass();
        GLES20.glBindTexture(3553, rj2oTU2);
        JDp16.getClass();
        GLUtils.texImage2D(3553, 0, createBitmap2, 0);
        createBitmap2.recycle();
        createBitmap.recycle();
        ADIKda2.recycle();
        hashMap.put(str, Integer.valueOf(rj2oTU2));
        return rj2oTU2;
    }

    public static void ul9uLJUM(int i, TOx3m tOx3m) {
        rDKpR1(1.0f, i, "uShakeLayerSpace");
        float[] fArr = tOx3m.f6rOkeW;
        float f = fArr[2] - fArr[0];
        float f2 = fArr[3] - fArr[1];
        if (f2 < 0.001f) {
            f2 = 0.001f;
        }
        rDKpR1(f / f2, i, "uShakeAspect");
    }

    public static OeH2scV0n wDcZsq(Context context, ObpsH obpsH, Graphics_EP5YqZ eP5YqZ) {
        Context applicationContext = context.getApplicationContext();
        String JDp162 = JDp16(obpsH);
        applicationContext.getClass();
        return O6GpiiET(applicationContext, "sample:".concat(JDp162), JDp162.hashCode(), 2, true, true, eP5YqZ, new GLRender_guuN48EaH(2, applicationContext, JDp162));
    }

    public static OeH2scV0n wG8XtF(Context context, ObpsH obpsH, int i, Graphics_EP5YqZ eP5YqZ) {
        if (obpsH.qLct9R1Ik == rNQUL1DZ.CONTROL || kYyJL6z(obpsH)) {
            return VqSO4Lt;
        }
        wJmQWKH wjmqwkh = obpsH.QVd7WzeM;
        if (wjmqwkh == null) {
            return VqSO4Lt;
        }
        Context applicationContext = context.getApplicationContext();
        Nz1TwXGk = applicationContext;
        applicationContext.getClass();
        return O6GpiiET(applicationContext, lwH0w.ETXmI("anim:", obpsH.f6rOkeW), Nz1TwXGk(obpsH), i, false, false, eP5YqZ, new GLRender_XMYt1(2, obpsH, applicationContext, wjmqwkh));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void wZgCypW(ObpsH obpsH, int i, LinkedHashMap linkedHashMap, float f, TOx3m tOx3m) {
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr;
        int i6;
        int i7;
        int Ads_i8;
        Object obj;
        long j;
        float f2;
        ObpsH obpsH2 = obpsH;
        float f3 = f;
        Set v1apS2 = MediaCodec_L8WylxF6.v1apS("posterize_time", "echo");
        String str = obpsH2.f6rOkeW;
        List list = obpsH2.l844Z;
        boolean contains = v1apS2.contains(str);
        String str2 = "uTemporalFirst";
        String str3 = "uTemporalFrame";
        GLRender_iAknp iaknp = rDKpR1;
        GLRender_eiF65DCY eif65dcy = JDp16;
        int UI_i9 = 1;
        if (!contains) {
            int whjgU2 = eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "\n        precision highp float;varying vec2 vTex;uniform sampler2D uTexture;uniform float uTime,uMove;\n        void main(){vec2 p=vTex-vec2(sin(uTime*3.14159265),cos(uTime*3.14159265)*0.5)*uMove;\n            gl_FragColor=(p.x<0.0||p.x>1.0||p.y<0.0||p.y>1.0)?vec4(0):texture2D(uTexture,p);}\n    ");
            int pCMOplmOO2 = pCMOplmOO(0, str, ((Rq51cP) list.get(0)).f6rOkeW);
            if (pCMOplmOO2 == 0) {
                wG8XtF = true;
                GLES20.glDeleteProgram(whjgU2);
                HFMOOd6dn(i);
                return;
            }
            int[] iArr2 = new int[4];
            for (int i10 = 0; i10 < 4; i10++) {
                iArr2[i10] = rj2oTU();
            }
            LX3NpR lX3NpR = xqn5bOAtK.f6rOkeW;
            Object obj2 = "dissolve_pixelmosh";
            int i11 = 0;
            int i12 = whjgU2;
            String str4 = "uTemporalNorm";
            List whjgU3 = xqn5bOAtK.whjgU(obpsH2.f6rOkeW, (long) (f3 * 1000.0f), 0L, 30, linkedHashMap);
            try {
                int i13 = iArr2[3];
                AAWjF6fH(i12, i, obpsH2, f3, i13);
                i6 = i13;
                int i14 = 0;
                for (Object obj3 : whjgU3) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    long longValue = ((Number) obj3).longValue();
                    if (EffectDef_kpF3wsvz.efpUr(str, "blur_mocurves")) {
                        Ads_i8 = i13;
                    } else {
                        Ads_i8 = i13;
                        i13 = iArr2[i11];
                        AAWjF6fH(i12, i, obpsH2, longValue / 1000.0f, i13);
                    }
                    int i16 = iArr2[UI_i9];
                    if (i6 == i16) {
                        try {
                            i16 = iArr2[2];
                        } catch (Throwable th) {
                            th = th;
                            i3 = i12;
                            i4 = i11;
                            iArr = iArr2;
                            i5 = 4;
                            GLES20.glDeleteTextures(i5, iArr, i4);
                            GLES20.glDeleteProgram(i3);
                            iaknp.f6rOkeW(i4);
                            throw th;
                        }
                    }
                    GLRender_iAknp.wZgCypW(iaknp, i16);
                    iaknp.getClass();
                    GLES20.glUseProgram(pCMOplmOO2);
                    if (EffectDef_kpF3wsvz.efpUr(str, "holomatrix")) {
                        i6 = i13;
                    }
                    int i17 = pCMOplmOO2;
                    l844Z(i17, i6);
                    iaknp.f6rOkeW(6);
                    GLES20.glBindTexture(3553, i13);
                    GLES20.glUniform1i(GLES20.glGetUniformLocation(i17, str3), 6);
                    rDKpR1(i14 == 0 ? 1.0f : 0.0f, i17, str2);
                    float f4 = i14;
                    String str5 = str4;
                    rDKpR1(f4, i17, str5);
                    rDKpR1(f4 / Math.max(UI_i9, whjgU3.size() - 1), i17, "uTemporalPosition");
                    lfEweIeJ(i17, "uTexelSize", 0.00390625f, 0.00390625f);
                    lfEweIeJ(i17, "uSrcTexelSize", 0.00390625f, 0.00390625f);
                    lfEweIeJ(i17, "uCompSize", 1080.0f, 1080.0f);
                    rDKpR1(f3, i17, "uTime");
                    boolean Ads_z = i11;
                    GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(i17, "uLayerToLocal"), 1, Ads_z, tOx3m.whjgU, Ads_z ? 1 : 0);
                    GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(i17, "uLocalToUv"), 1, Ads_z, tOx3m.ezDzCv6, Ads_z ? 1 : 0);
                    List list2 = obpsH2.ul9uLJUM;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Iterator it2 = it;
                        if (!obpsH2.nccOKIk2y.contains(((uPO8W) next).f6rOkeW)) {
                            arrayList.add(next);
                        }
                        it = it2;
                    }
                    int size = arrayList.size();
                    int i18 = 0;
                    while (i18 < size) {
                        Object obj4 = arrayList.get(i18);
                        i18++;
                        uPO8W upo8w = (uPO8W) obj4;
                        int i19 = size;
                        String str6 = upo8w.K9OlLG;
                        Float f5 = (Float) linkedHashMap.get(upo8w.f6rOkeW);
                        rDKpR1(f5 != null ? f5.floatValue() : upo8w.ezDzCv6, i17, str6);
                        size = i19;
                    }
                    GLRender_iAknp iaknp2 = rDKpR1;
                    int i20 = i16;
                    String str7 = str3;
                    i3 = i12;
                    String str8 = str2;
                    int DataModel_i21 = Ads_i8;
                    long j2 = longValue;
                    obpsH2 = obpsH;
                    try {
                        EffectDef_kpF3wsvz.YjE2wtb2(iaknp2, obpsH2, linkedHashMap, f, new GLRender_SUeOQ7x(i17, 6), null, 0, false, null, 480);
                        ul9uLJUM(i17, tOx3m);
                        if (obpsH2.K9OlLG.isEmpty()) {
                            obj = obj2;
                        } else {
                            iaknp2.f6rOkeW(7);
                            GLES20.glBindTexture(3553, i);
                            GLES20.glUniform1i(GLES20.glGetUniformLocation(i17, "uMap"), 7);
                            obj = obj2;
                            rDKpR1(EffectDef_kpF3wsvz.efpUr(str, obj) ? 0.0f : 1.0f, i17, "uMapOn");
                            rDKpR1(EffectDef_kpF3wsvz.efpUr(str, obj) ? 0.0f : 1.0f, i17, "uMapRequested");
                            j8bBm6Bc(i17, "uMapRect", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f);
                        }
                        if (EffectDef_kpF3wsvz.efpUr(str, "blur_mocurves")) {
                            for (String str9 : oq9Xze3p.w1oFEcp8("centerX", "centerY", "zDist", "rotate", "shiftX", "shiftY")) {
                                if (EffectDef_kpF3wsvz.efpUr(str9, "shiftX")) {
                                    j = j2;
                                    f2 = ((float) Math.sin((j / 1000.0f) * 3.1415927f)) * 100.0f;
                                } else {
                                    j = j2;
                                    Float f6 = (Float) linkedHashMap.get(str9);
                                    if (f6 != null) {
                                        f2 = f6.floatValue();
                                    } else {
                                        uPO8W l844Z2 = obpsH2.l844Z(str9);
                                        l844Z2.getClass();
                                        f2 = l844Z2.ezDzCv6;
                                    }
                                }
                                if (str9.length() > 0) {
                                    str9 = Character.toUpperCase(str9.charAt(0)) + str9.substring(1);
                                }
                                rDKpR1(f2, i17, "uCurve" + str9);
                                j2 = j;
                            }
                            rDKpR1(((float) Math.sin(f * 3.1415927f)) * 100.0f, i17, "uShiftX");
                            rDKpR1(1.0f / whjgU3.size(), i17, "uCurveWeight");
                        }
                        iaknp.f6rOkeW(0);
                        yzolvGg(i17);
                        f3 = f;
                        obj2 = obj;
                        pCMOplmOO2 = i17;
                        i6 = i20;
                        i14 = i15;
                        i12 = i3;
                        str2 = str8;
                        i13 = DataModel_i21;
                        str4 = str5;
                        str3 = str7;
                        i11 = 0;
                        UI_i9 = 1;
                    } catch (Throwable th2) {
                        th = th2;
                        iArr = iArr2;
                        i5 = 4;
                        i4 = 0;
                        GLES20.glDeleteTextures(i5, iArr, i4);
                        GLES20.glDeleteProgram(i3);
                        iaknp.f6rOkeW(i4);
                        throw th;
                    }
                }
                i3 = i12;
                GLRender_iAknp.wZgCypW(iaknp, AAWjF6fH);
                i7 = jFnKp;
            } catch (Throwable th3) {
                th = th3;
                i3 = i12;
            }
            try {
                iaknp.getClass();
                GLES20.glUseProgram(i7);
                l844Z(jFnKp, i6);
                yzolvGg(jFnKp);
                GLES20.glDeleteTextures(4, iArr2, 0);
                GLES20.glDeleteProgram(i3);
                iaknp.f6rOkeW(0);
                return;
            } catch (Throwable th4) {
                th = th4;
                iArr = iArr2;
                i5 = 4;
                i4 = 0;
                GLES20.glDeleteTextures(i5, iArr, i4);
                GLES20.glDeleteProgram(i3);
                iaknp.f6rOkeW(i4);
                throw th;
            }
        }
        String str10 = "uTemporalFrame";
        String str11 = "uTemporalNorm";
        String str12 = "uTemporalFirst";
        int i22 = 4;
        int whjgU4 = eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "\n            precision highp float; varying vec2 vTex;uniform sampler2D uTexture;uniform float uTime;\n            void main(){vec2 p=vTex-vec2(sin(uTime*3.14159265)*0.18,0.0);\n                gl_FragColor=(p.x<0.0||p.x>1.0)?vec4(0):texture2D(uTexture,p);}\n        ");
        int whjgU5 = eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ((Rq51cP) list.get(0)).f6rOkeW);
        int[] iArr3 = new int[4];
        for (int i23 = 0; i23 < 4; i23++) {
            iArr3[i23] = rj2oTU();
        }
        try {
            List list3 = OGAqC.f6rOkeW;
            if (EffectDef_kpF3wsvz.efpUr(str, "posterize_time")) {
                long j3 = (long) (f * 1000.0f);
                try {
                    i2 = K9OlLG(iArr3, whjgU4, i, obpsH2, OGAqC.l844Z(((Float) linkedHashMap.get("frameRate")) != null ? r0.floatValue() : 4.0f, j3, 0L) / 1000.0f);
                } catch (Throwable th5) {
                    th = th5;
                    GLES20.glDeleteTextures(i22, iArr3, 0);
                    GLES20.glDeleteProgram(whjgU4);
                    GLES20.glDeleteProgram(whjgU5);
                    iaknp.f6rOkeW(0);
                    throw th;
                }
            } else {
                ArrayList f6rOkeW2 = OGAqC.f6rOkeW((long) (f * 1000.0f), linkedHashMap);
                int size2 = f6rOkeW2.size();
                float UI_f7 = 0.0f;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i26 < size2) {
                    Object obj5 = f6rOkeW2.get(i26);
                    i26++;
                    int i27 = i24 + 1;
                    if (i24 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    DataModel_yluye yluyeVar = (DataModel_yluye) obj5;
                    int i28 = i24;
                    long longValue2 = ((Number) yluyeVar.ADIKda).longValue();
                    float floatValue = ((Number) yluyeVar.AAWjF6fH).floatValue();
                    int K9OlLG2 = K9OlLG(iArr3, whjgU4, i, obpsH2, longValue2 / 1000.0f);
                    int i29 = iArr3[1];
                    if (i25 == i29) {
                        i29 = iArr3[2];
                    }
                    GLRender_iAknp.wZgCypW(iaknp, i29);
                    iaknp.getClass();
                    GLES20.glUseProgram(whjgU5);
                    if (i25 == 0) {
                        i25 = i;
                    }
                    l844Z(whjgU5, i25);
                    iaknp.f6rOkeW(6);
                    GLES20.glBindTexture(3553, K9OlLG2);
                    String str13 = str10;
                    ArrayList arrayList2 = f6rOkeW2;
                    GLES20.glUniform1i(GLES20.glGetUniformLocation(whjgU5, str13), 6);
                    String str14 = str12;
                    rDKpR1(i28 == 0 ? 1.0f : 0.0f, whjgU5, str14);
                    rDKpR1(floatValue, whjgU5, "uTemporalWeight");
                    String str15 = str11;
                    rDKpR1(UI_f7, whjgU5, str15);
                    str12 = str14;
                    Float f8 = (Float) linkedHashMap.get("operator");
                    rDKpR1(f8 != null ? f8.floatValue() : 5.0f, whjgU5, "uOperator");
                    iaknp.f6rOkeW(0);
                    yzolvGg(whjgU5);
                    UI_f7 += 1.0f;
                    f6rOkeW2 = arrayList2;
                    str10 = str13;
                    str11 = str15;
                    i25 = i29;
                    i24 = i27;
                }
                i2 = i25;
            }
            GLRender_iAknp.wZgCypW(iaknp, AAWjF6fH);
            int i30 = jFnKp;
            iaknp.getClass();
            GLES20.glUseProgram(i30);
            l844Z(jFnKp, i2);
            yzolvGg(jFnKp);
            GLES20.glDeleteTextures(4, iArr3, 0);
            GLES20.glDeleteProgram(whjgU4);
            GLES20.glDeleteProgram(whjgU5);
            iaknp.f6rOkeW(0);
        } catch (Throwable th6) {
            th = th6;
            i22 = 4;
        }
    }

    public static void whjgU(int i, ObpsH obpsH, LinkedHashMap linkedHashMap) {
        UI_uv0 uv0Var = obpsH.wZgCypW;
        if (uv0Var == null) {
            return;
        }
        GLRender_eiF65DCY eif65dcy = JDp16;
        eif65dcy.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, "uLut");
        if (glGetUniformLocation < 0) {
            return;
        }
        GLRender_iAknp iaknp = rDKpR1;
        iaknp.f6rOkeW(5);
        if (ETXmI == 0) {
            ETXmI = EffectDef_uz.VqSO4Lt(eif65dcy, 3553, 9729, 9729, 33071, 33071);
        }
        byte[] bArr = (byte[]) ((SLua6ZE) uv0Var.AAWjF6fH).invoke(linkedHashMap);
        if (bArr.length != 1024) {
            MLInfer_w0AmcI.K9OlLG(lwH0w.pCMOplmOO(bArr.length, "a LUT Net_is 1024 bytes, got "));
            return;
        }
        EffectDef_uz.w1oFEcp8(eif65dcy, ETXmI, bArr);
        GLES20.glBindTexture(3553, ETXmI);
        GLES20.glUniform1i(glGetUniformLocation, 5);
        iaknp.f6rOkeW(0);
    }

    public static void yzolvGg(int i) {
        ETXmI(i, GLRender_yePm35I.whjgU);
    }
}
