package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Trace;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_QLRQuka {
    public final HashMap AAWjF6fH;
    public GLRender_JSgGb7 ADIKda;
    public long ETXmI;
    public final tw5kSC8X HFMOOd6dn;
    public final int[] LyrUgTu;
    public long QVd7WzeM;
    public final GLRender_lntaN UgSSdblux;
    public final xuhRWx0Hg ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public final GLRender_GX4rmNf l844Z;
    public final GLRender_Yh9SB1 pCMOplmOO;
    public final gRCyGQy ul9uLJUM;
    public final int[] wZgCypW;
    public final GLRender_iAknp whjgU;
    public final int[] yzolvGg;

    public GLRender_QLRQuka(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xuhRWx0Hg xuhrwx0hg, gRCyGQy grcygqy, GLRender_GX4rmNf gX4rmNf, GLRender_lntaN lntan, tw5kSC8X tw5ksc8x, GLRender_Yh9SB1 yh9SB1) {
        iaknp.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = iaknp;
        this.ezDzCv6 = xuhrwx0hg;
        this.ul9uLJUM = grcygqy;
        this.l844Z = gX4rmNf;
        this.UgSSdblux = lntan;
        this.HFMOOd6dn = tw5ksc8x;
        this.pCMOplmOO = yh9SB1;
        this.AAWjF6fH = new HashMap();
        this.yzolvGg = new int[]{0};
        this.LyrUgTu = new int[]{1, 2};
        this.wZgCypW = new int[]{2, 1};
    }

    public static final void HFMOOd6dn(GLRender_QLRQuka qLRQuka, guLrxr gulrxr, GLRender_DoSOwRon doSOwRon, String str, Jga6Kqg4 jga6Kqg4) {
        GLRender_iAknp iaknp = qLRQuka.whjgU;
        int UgSSdblux = UgSSdblux(qLRQuka, doSOwRon, str);
        float f = jga6Kqg4.AAWjF6fH;
        float f2 = gulrxr.UgSSdblux;
        float f3 = jga6Kqg4.QVd7WzeM;
        float f4 = gulrxr.HFMOOd6dn;
        float whjgU = jga6Kqg4.whjgU() / f2;
        float f6rOkeW = jga6Kqg4.f6rOkeW() / f4;
        iaknp.getClass();
        GLES20.glUniform4f(UgSSdblux, f / f2, f3 / f4, whjgU, f6rOkeW);
    }

    public static final int UgSSdblux(GLRender_QLRQuka qLRQuka, GLRender_DoSOwRon doSOwRon, String str) {
        HashMap hashMap = qLRQuka.ul9uLJUM.VqSO4Lt;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = Integer.valueOf(GLES20.glGetUniformLocation(doSOwRon.f6rOkeW, str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }

    public static Graphics_IEu2ot f6rOkeW(HZG6iE9 hZG6iE9, wrznDVW wrzndvw, float f, float f2) {
        Object qTFpCLH;
        Object qTFpCLH2;
        Graphics_IEu2ot iEu2ot = (Graphics_IEu2ot) hZG6iE9.invoke(wrzndvw, Float.valueOf(f2));
        if (iEu2ot == null) {
            try {
                qTFpCLH = (Graphics_IEu2ot) hZG6iE9.invoke(wrzndvw, Float.valueOf(f));
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            return (Graphics_IEu2ot) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
        }
        try {
            qTFpCLH2 = (Graphics_IEu2ot) hZG6iE9.invoke(wrzndvw, Float.valueOf(f));
        } catch (Throwable th2) {
            qTFpCLH2 = new DataModel_QTFpCLH(th2);
        }
        Graphics_IEu2ot iEu2ot2 = (Graphics_IEu2ot) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
        if (iEu2ot2 == null) {
            return iEu2ot;
        }
        Bitmap bitmap = iEu2ot2.f6rOkeW;
        int VIhQS3 = EffectDef_vg0.VIhQS3(iEu2ot.f6rOkeW);
        Bitmap bitmap2 = iEu2ot.f6rOkeW;
        bitmap2.getClass();
        int height = bitmap2.getHeight();
        float f3 = iEu2ot.l844Z;
        float f4 = iEu2ot.UgSSdblux;
        boolean Ads_z = ((double) EffectDef_vg0.VIhQS3(bitmap)) * ((double) f3) >= ((double) VIhQS3) * ((double) iEu2ot2.l844Z) && ((double) bitmap.getHeight()) * ((double) f4) >= ((double) height) * ((double) iEu2ot2.UgSSdblux);
        Graphics_IEu2ot iEu2ot3 = Ads_z ? iEu2ot2 : iEu2ot;
        if (!Ads_z) {
            iEu2ot = iEu2ot2;
        }
        Bitmap bitmap3 = iEu2ot.f6rOkeW;
        if (bitmap3 != iEu2ot3.f6rOkeW) {
            bitmap3.getClass();
            bitmap3.recycle();
        }
        return iEu2ot3;
    }

    public static final void l844Z(GLRender_QLRQuka qLRQuka, GLRender_DoSOwRon doSOwRon, String str, String str2, HNN5Y hnn5y) {
        GLRender_iAknp iaknp = qLRQuka.whjgU;
        int UgSSdblux = UgSSdblux(qLRQuka, doSOwRon, str);
        float f = TimelineKeyframeEngine.ezDzCv6;
        float f2 = hnn5y != null ? hnn5y.f6rOkeW : 0.0f;
        float f3 = hnn5y != null ? hnn5y.whjgU : 0.0f;
        float f4 = hnn5y != null ? hnn5y.ezDzCv6 : 0.0f;
        float f5 = hnn5y != null ? hnn5y.ul9uLJUM : 0.0f;
        iaknp.getClass();
        GLES20.glUniform4f(UgSSdblux, f2, f3, f4, f5);
        int UgSSdblux2 = UgSSdblux(qLRQuka, doSOwRon, str2);
        float f6 = hnn5y != null ? hnn5y.l844Z : 0.0f;
        float UI_f7 = hnn5y != null ? hnn5y.UgSSdblux : 0.0f;
        if (hnn5y != null) {
            f = hnn5y.HFMOOd6dn;
        }
        float f8 = hnn5y != null ? hnn5y.pCMOplmOO : 1.0f;
        iaknp.getClass();
        GLES20.glUniform4f(UgSSdblux2, f6, UI_f7, f, f8);
    }

    public static void whjgU(GLRender_QLRQuka qLRQuka, GLRender_DoSOwRon doSOwRon, int i, float[] fArr, float[] fArr2, float f, FloatBuffer floatBuffer, List list, int i2) {
        qLRQuka.l844Z.ezDzCv6(doSOwRon, 3553, i, fArr, fArr2, f, floatBuffer, (i2 & Token.CATCH) != 0 ? null : list, 0);
    }

    public final float ADIKda(int i, long j) {
        int i2 = (((int) j) * 73856093) ^ ((i + 1) * 19349663);
        int i3 = (i2 ^ (i2 >>> 13)) * (-1640531527);
        return ((i3 ^ (i3 >>> 16)) & 65535) / 65536.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x06fb, code lost:
    
        if (r7 == null) goto L285;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0725  */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r6v161, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v163 */
    /* JADX WARN: Type inference failed for: r6v164 */
    /* JADX WARN: Type inference failed for: r6v165 */
    /* JADX WARN: Type inference failed for: r6v169 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6(wrznDVW wrzndvw, yNf4kkN ynf4kkn, Map map, long j, float[] fArr, long j2, int i, List list, float f, float f2) {
        HZG6iE9 hZG6iE9;
        HZG6iE9 hZG6iE92;
        Throwable th;
        float ChGta;
        float f3;
        float f4;
        Throwable th2;
        float f5;
        float f6;
        float UI_f7;
        HZG6iE9 hZG6iE93;
        yNf4kkN f6rOkeW;
        float f8;
        float Ads_f9;
        float f10;
        float f11;
        float f12;
        float f13;
        opqP8Z opqp8z;
        int i2;
        long j3;
        final wrznDVW wrzndvw2;
        GLRender_DoSOwRon doSOwRon;
        guLrxr gulrxr;
        float f14;
        float f15;
        ?? r18;
        final int i3;
        final float f16;
        long j4;
        opqP8Z opqp8z2;
        wrznDVW wrzndvw3;
        guLrxr gulrxr2;
        long j5;
        long j6;
        ArrayList arrayList;
        CxyMMlU[] UgSSdblux;
        char c;
        int i4;
        int i5;
        int i6;
        int i7;
        float f17;
        float[] fArr2;
        float f18;
        float f19;
        yNf4kkN ynf4kkn2;
        TIe1hOChq LjzdkTaiR;
        opqP8Z opqp8z3;
        float f20;
        ArrayList arrayList2;
        bVWC7MU bvwc7mu;
        CxyMMlU[] cxyMMlUArr;
        float[] fArr3;
        List list2;
        bVWC7MU bvwc7mu2;
        char c2;
        float f21;
        yNf4kkN ynf4kkn3;
        CxyMMlU[] cxyMMlUArr2;
        float f22;
        Map M2b6zB;
        dsyn3n ul9uLJUM;
        boolean yzolvGg;
        Iterator it;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        float[] fArr7;
        float f23;
        float f24;
        int min;
        float[] fArr8;
        float[] fArr9;
        float[] fArr10;
        char c3;
        float f25;
        float[] fArr11;
        float[] fArr12;
        float f26;
        float[] fArr13;
        guLrxr gulrxr3;
        float f27;
        float[] fArr14;
        float[] fArr15;
        float f28;
        GLRender_QLRQuka qLRQuka;
        float[] fArr16;
        float[] fArr17;
        float[] fArr18;
        List list3;
        int Ads_i8;
        float f29;
        int length;
        int UI_i9;
        GLRender_DoSOwRon doSOwRon2;
        int i10;
        CxyMMlU[] cxyMMlUArr3;
        float[] fArr19;
        float f30;
        float f31;
        float f32;
        int i11;
        List list4;
        Map map2;
        float[] fArr20;
        CxyMMlU cxyMMlU;
        float[] fArr21;
        char f6rOkeW2;
        char c4;
        Object obj;
        Jga6Kqg4 jga6Kqg4;
        float[] fArr22;
        float[] fArr23;
        int i12;
        float f33;
        float f34;
        float f35;
        float[] fArr24;
        int i13;
        float f36;
        ArrayList arrayList3;
        float f37;
        int QVd7WzeM;
        boolean Ads_z;
        opqP8Z opqp8z4;
        opqP8Z opqp8z5;
        int i14;
        guLrxr gulrxr4;
        opqP8Z opqp8z6;
        float f38;
        GLRender_QLRQuka qLRQuka2 = this;
        wrzndvw.getClass();
        ynf4kkn.getClass();
        map.getClass();
        fArr.getClass();
        yNf4kkN whjgU = ynf4kkn.whjgU();
        GLRender_DoSOwRon doSOwRon3 = qLRQuka2.ul9uLJUM.UgSSdblux;
        if (doSOwRon3 == null || (hZG6iE9 = qLRQuka2.ezDzCv6.udFZ2CUi) == null) {
            return;
        }
        pv pvVar = ccO9W.f6rOkeW;
        String str = whjgU.f6rOkeW;
        str.getClass();
        boolean z2 = false;
        int i15 = 0;
        while (i15 < str.length()) {
            if (!EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(i15))) {
                k2Ltq f6rOkeW3 = wrzndvw.f6rOkeW();
                float whjgU2 = f6rOkeW3.whjgU();
                float f6rOkeW4 = f6rOkeW3.f6rOkeW();
                if (whjgU2 <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW4 <= TimelineKeyframeEngine.ezDzCv6) {
                    return;
                }
                if (Float.isNaN(f)) {
                    m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                    if (m9fuur == null) {
                        m9fuur = wrzndvw.l844Z;
                    }
                    int i16 = (int) whjgU2;
                    int i17 = (int) f6rOkeW4;
                    float f39 = qLRQuka2.ezDzCv6.NypfFTf;
                    m9fuUr m9fuur2 = m9fuur;
                    GLRender_JSgGb7 jSgGb7 = qLRQuka2.ADIKda;
                    if (jSgGb7 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layerHost");
                        throw null;
                    }
                    hZG6iE92 = hZG6iE9;
                    th = null;
                    ChGta = jSgGb7.ChGta(wrzndvw, m9fuur2, i16, i17, 0, f39);
                } else {
                    ChGta = f;
                    hZG6iE92 = hZG6iE9;
                    th = null;
                }
                if (!qLRQuka2.pCMOplmOO.wG8XtF || qLRQuka2.ezDzCv6.NypfFTf <= 1.0f) {
                    f3 = ChGta;
                    f4 = f3;
                } else if (Float.isNaN(f2)) {
                    m9fuUr m9fuur3 = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                    if (m9fuur3 == null) {
                        m9fuur3 = wrzndvw.l844Z;
                    }
                    int i18 = (int) whjgU2;
                    int i19 = (int) f6rOkeW4;
                    float f40 = ChGta;
                    GLRender_JSgGb7 jSgGb72 = qLRQuka2.ADIKda;
                    if (jSgGb72 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layerHost");
                        throw th;
                    }
                    f3 = f40;
                    f4 = jSgGb72.ChGta(wrzndvw, m9fuur3, i18, i19, 0, 1.0f);
                } else {
                    f4 = f2;
                    f3 = ChGta;
                }
                if (whjgU.K9OlLG == null) {
                    th2 = th;
                    f5 = whjgU2;
                    f6 = f6rOkeW4;
                    UI_f7 = 0.0f;
                    hZG6iE93 = hZG6iE92;
                    f6rOkeW = whjgU;
                } else {
                    th2 = th;
                    f5 = whjgU2;
                    f6 = f6rOkeW4;
                    UI_f7 = 0.0f;
                    hZG6iE93 = hZG6iE92;
                    f6rOkeW = yNf4kkN.f6rOkeW(whjgU, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, 2064383);
                }
                final int hashCode = (f6rOkeW.hashCode() * 31) + ((((int) f5) * 73856093) ^ (((int) f6) * 19349663));
                HashMap hashMap = qLRQuka2.AAWjF6fH;
                String str2 = wrzndvw.f6rOkeW;
                Object obj2 = hashMap.get(str2);
                if (obj2 == null) {
                    obj2 = new opqP8Z();
                    hashMap.put(str2, obj2);
                }
                opqP8Z opqp8z7 = (opqP8Z) obj2;
                if (!qLRQuka2.pCMOplmOO.wG8XtF) {
                    float f41 = UI_f7;
                    float f42 = f3;
                    f8 = 1.0f;
                    float f43 = (opqp8z7.HFMOOd6dn != hashCode || opqp8z7.UgSSdblux <= f41) ? f5 * f6 : opqp8z7.UgSSdblux;
                    xIoW1C xiow1c = qLRQuka2.ezDzCv6.f6rOkeW;
                    GLRender_JSgGb7 jSgGb73 = qLRQuka2.ADIKda;
                    if (jSgGb73 == null) {
                        Throwable th3 = th2;
                        EffectDef_kpF3wsvz.IlzY9q("layerHost");
                        throw th3;
                    }
                    float eqTAAq9U7 = jSgGb73.eqTAAq9U7(xiow1c);
                    if (f43 <= f41 || f42 <= eqTAAq9U7) {
                        Ads_f9 = f4;
                        f10 = f42;
                    } else {
                        Ads_f9 = f4;
                        float sqrt = (float) Math.sqrt(4000000.0f / f43);
                        f10 = Math.max(Math.min(f42, (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= f41) ? f41 : (float) Math.pow(2.0d, Math.floor(((Math.log(sqrt) / DExLHK.f6rOkeW) * 2.0d) + 1.0E-4d) / 2.0d)), eqTAAq9U7);
                    }
                } else if (qLRQuka2.ezDzCv6.NypfFTf <= 1.0f) {
                    Ads_f9 = f4;
                    f8 = 1.0f;
                    f10 = f3;
                } else {
                    float f44 = (opqp8z7.HFMOOd6dn != hashCode || opqp8z7.UgSSdblux <= UI_f7) ? f5 * f6 : opqp8z7.UgSSdblux;
                    float f45 = UI_f7;
                    float f46 = f3;
                    if (f44 <= UI_f7 || f46 <= f4) {
                        f8 = 1.0f;
                        opqp8z6 = opqp8z7;
                        f38 = f46;
                    } else {
                        f8 = 1.0f;
                        opqp8z6 = opqp8z7;
                        float sqrt2 = (float) Math.sqrt(4000000.0f / f44);
                        f38 = Math.max(Math.min(f46, (Math.abs(sqrt2) > Float.MAX_VALUE || sqrt2 <= f45) ? f45 : (float) Math.pow(2.0d, Math.floor(((Math.log(sqrt2) / DExLHK.f6rOkeW) * 2.0d) + 1.0E-4d) / 2.0d)), f4);
                    }
                    f10 = (Math.abs(f46) > Float.MAX_VALUE || Float.isNaN(f38)) ? f4 : Math.max(f4, Math.min(f46, f38));
                    opqp8z7 = opqp8z6;
                    Ads_f9 = f4;
                }
                int i20 = (hashCode * 31) + ((int) (1000.0f * f10));
                DataModel_yluye yluyeVar = (DataModel_yluye) opqp8z7.f6rOkeW.HFMOOd6dn(null);
                if (yluyeVar != null) {
                    Graphics_IEu2ot iEu2ot = (Graphics_IEu2ot) yluyeVar.ADIKda;
                    int intValue = ((Number) yluyeVar.AAWjF6fH).intValue();
                    String str3 = whjgU.f6rOkeW;
                    Bitmap bitmap = iEu2ot.f6rOkeW;
                    if (tw5kSC8X.f6rOkeW()) {
                        i2 = 6;
                        j3 = 1;
                        f11 = f10;
                        Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:textAtlasUpload:" + EffectDef_vg0.VIhQS3(bitmap) + "x" + bitmap.getHeight()));
                        try {
                            QVd7WzeM = qLRQuka2.l844Z.QVd7WzeM(bitmap, false);
                        } finally {
                        }
                    } else {
                        f11 = f10;
                        i2 = 6;
                        j3 = 1;
                        QVd7WzeM = qLRQuka2.l844Z.QVd7WzeM(bitmap, false);
                    }
                    int DataModel_i21 = QVd7WzeM;
                    opqp8z = opqp8z7;
                    f12 = f5;
                    f13 = f6;
                    long VIhQS3 = EffectDef_vg0.VIhQS3(bitmap) * bitmap.getHeight() * 4;
                    float width = 0.5f / bitmap.getWidth();
                    float height = 0.5f / bitmap.getHeight();
                    bitmap.recycle();
                    guLrxr gulrxr5 = (guLrxr) opqp8z.ul9uLJUM.remove(Integer.valueOf(intValue));
                    if (gulrxr5 != null) {
                        qLRQuka2.pCMOplmOO(opqp8z, gulrxr5);
                    }
                    guLrxr gulrxr6 = new guLrxr(intValue, DataModel_i21, VIhQS3, iEu2ot.whjgU, iEu2ot.ezDzCv6, iEu2ot.l844Z, iEu2ot.UgSSdblux, iEu2ot.ul9uLJUM, str3, new bVWC7MU(str3, iEu2ot.ETXmI), iEu2ot.HFMOOd6dn, iEu2ot.pCMOplmOO, iEu2ot.ADIKda, width, height, iEu2ot.AAWjF6fH, iEu2ot.QVd7WzeM);
                    long j7 = qLRQuka2.ETXmI + j3;
                    qLRQuka2.ETXmI = j7;
                    gulrxr6.qLct9R1Ik = j7;
                    opqp8z.ul9uLJUM.put(Integer.valueOf(intValue), gulrxr6);
                    qLRQuka2.QVd7WzeM += VIhQS3;
                    int i22 = qLRQuka2.pCMOplmOO.wG8XtF ? 1 : i2;
                    boolean z3 = opqp8z.l844Z != null;
                    while (true) {
                        if (opqp8z.ul9uLJUM.size() <= i22) {
                            Ads_z = z3;
                            break;
                        }
                        Collection values = opqp8z.ul9uLJUM.values();
                        values.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : values) {
                            if (((guLrxr) obj3) != gulrxr6) {
                                arrayList4.add(obj3);
                            }
                        }
                        Iterator it2 = arrayList4.iterator();
                        if (it2.hasNext()) {
                            ?? next = it2.next();
                            if (it2.hasNext()) {
                                long j8 = ((guLrxr) next).qLct9R1Ik;
                                boolean Ads_z4 = next;
                                while (true) {
                                    Object next2 = it2.next();
                                    i14 = i22;
                                    Ads_z = z3;
                                    long j9 = ((guLrxr) next2).qLct9R1Ik;
                                    next = Ads_z4;
                                    if (j8 > j9) {
                                        j8 = j9;
                                        next = next2;
                                    }
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    i22 = i14;
                                    z3 = Ads_z;
                                    Ads_z4 = next;
                                }
                            } else {
                                i14 = i22;
                                Ads_z = z3;
                            }
                            gulrxr4 = next;
                        } else {
                            i14 = i22;
                            Ads_z = z3;
                            gulrxr4 = null;
                        }
                        guLrxr gulrxr7 = gulrxr4;
                        if (gulrxr7 == null) {
                            break;
                        }
                        qLRQuka2.pCMOplmOO(opqp8z, gulrxr7);
                        i22 = i14;
                        z3 = Ads_z;
                    }
                    while (qLRQuka2.QVd7WzeM > 100663296) {
                        guLrxr gulrxr8 = null;
                        opqP8Z opqp8z8 = null;
                        for (Object obj4 : qLRQuka2.AAWjF6fH.values()) {
                            obj4.getClass();
                            opqP8Z opqp8z9 = (opqP8Z) obj4;
                            for (Object obj5 : opqp8z9.ul9uLJUM.values()) {
                                obj5.getClass();
                                guLrxr gulrxr9 = (guLrxr) obj5;
                                if (gulrxr9 == gulrxr6 || gulrxr9 == opqp8z9.l844Z) {
                                    opqp8z4 = opqp8z8;
                                    opqp8z5 = opqp8z9;
                                } else {
                                    if (gulrxr8 != null) {
                                        opqp8z4 = opqp8z8;
                                        opqp8z5 = opqp8z9;
                                        if (gulrxr9.qLct9R1Ik < gulrxr8.qLct9R1Ik) {
                                        }
                                    } else {
                                        opqp8z5 = opqp8z9;
                                    }
                                    gulrxr8 = gulrxr9;
                                    opqp8z8 = opqp8z5;
                                    opqp8z9 = opqp8z8;
                                }
                                opqp8z9 = opqp8z5;
                                opqp8z8 = opqp8z4;
                            }
                        }
                        if (gulrxr8 == null || opqp8z8 == null) {
                            break;
                        } else {
                            qLRQuka2.pCMOplmOO(opqp8z8, gulrxr8);
                        }
                    }
                    if (Ads_z && opqp8z.l844Z == null) {
                        opqp8z.l844Z = gulrxr6;
                    }
                } else {
                    f11 = f10;
                    f12 = f5;
                    f13 = f6;
                    opqp8z = opqp8z7;
                    i2 = 6;
                    j3 = 1;
                }
                if (opqp8z.ezDzCv6 == i20) {
                    return;
                }
                guLrxr gulrxr10 = (guLrxr) opqp8z.ul9uLJUM.get(Integer.valueOf(i20));
                if (gulrxr10 != null) {
                    opqp8z.whjgU = i20;
                    doSOwRon = doSOwRon3;
                    opqp8z2 = opqp8z;
                    gulrxr = gulrxr10;
                    f14 = f12;
                    f15 = f13;
                    r18 = 0;
                    j4 = 0;
                    f16 = f11;
                    i3 = i20;
                    wrzndvw3 = wrzndvw;
                } else {
                    if (opqp8z.whjgU == i20 || qLRQuka2.pCMOplmOO.tGbU5au()) {
                        wrzndvw2 = wrzndvw;
                        if (opqp8z.whjgU != i20) {
                            opqp8z.whjgU = i20;
                            opqp8z.ezDzCv6 = Integer.MIN_VALUE;
                            tw5kSC8X tw5ksc8x = qLRQuka2.HFMOOd6dn;
                            final float f47 = Ads_f9;
                            doSOwRon = doSOwRon3;
                            gulrxr = gulrxr10;
                            f14 = f12;
                            f15 = f13;
                            final HZG6iE9 hZG6iE94 = hZG6iE93;
                            r18 = 0;
                            i3 = i20;
                            final opqP8Z opqp8z10 = opqp8z;
                            f16 = f11;
                            j4 = 0;
                            OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: i7Z4Be
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    Graphics_IEu2ot f6rOkeW5;
                                    Graphics_IEu2ot iEu2ot2;
                                    Bitmap bitmap2;
                                    GLRender_QLRQuka qLRQuka3 = GLRender_QLRQuka.this;
                                    opqP8Z opqp8z11 = opqp8z10;
                                    int i23 = i3;
                                    float f48 = f16;
                                    int i24 = hashCode;
                                    wrznDVW wrzndvw4 = wrzndvw2;
                                    float f49 = f47;
                                    HZG6iE9 hZG6iE95 = hZG6iE94;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    if (!qLRQuka3.ezDzCv6.UhKhm3qDn && opqp8z11.whjgU == i23) {
                                        if (tw5kSC8X.f6rOkeW()) {
                                            Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:textAtlasBuild:" + wrzndvw4.whjgU));
                                            try {
                                                f6rOkeW5 = f48 > f49 ? GLRender_QLRQuka.f6rOkeW(hZG6iE95, wrzndvw4, f48, f49) : (Graphics_IEu2ot) hZG6iE95.invoke(wrzndvw4, Float.valueOf(f48));
                                            } finally {
                                                Trace.endSection();
                                            }
                                        } else {
                                            f6rOkeW5 = f48 > f49 ? GLRender_QLRQuka.f6rOkeW(hZG6iE95, wrzndvw4, f48, f49) : (Graphics_IEu2ot) hZG6iE95.invoke(wrzndvw4, Float.valueOf(f48));
                                        }
                                        if (f6rOkeW5 == null) {
                                            opqp8z11.ezDzCv6 = i23;
                                            qLRQuka3.HFMOOd6dn.ul9uLJUM();
                                            return rHta768t;
                                        }
                                        float VIhQS32 = EffectDef_vg0.VIhQS3(f6rOkeW5.f6rOkeW);
                                        f6rOkeW5.f6rOkeW.getClass();
                                        opqp8z11.UgSSdblux = (VIhQS32 * UI_r6.getHeight()) / (f48 * f48);
                                        opqp8z11.HFMOOd6dn = i24;
                                        DataModel_yluye yluyeVar2 = (DataModel_yluye) opqp8z11.f6rOkeW.HFMOOd6dn(new DataModel_yluye(f6rOkeW5, Integer.valueOf(i23)));
                                        if (yluyeVar2 != null && (iEu2ot2 = (Graphics_IEu2ot) yluyeVar2.ADIKda) != null && (bitmap2 = iEu2ot2.f6rOkeW) != null) {
                                            bitmap2.recycle();
                                        }
                                        qLRQuka3.HFMOOd6dn.ul9uLJUM();
                                    }
                                    return rHta768t;
                                }
                            };
                            qLRQuka2 = this;
                            opqp8z2 = opqp8z10;
                            wrzndvw3 = wrzndvw2;
                            tw5ksc8x.ezDzCv6(0L, oeH2scV0n);
                        }
                    } else {
                        wrzndvw2 = wrzndvw;
                        qLRQuka2.pCMOplmOO.jFnKp(wrzndvw2, "text atlas budget");
                    }
                    doSOwRon = doSOwRon3;
                    opqp8z2 = opqp8z;
                    gulrxr = gulrxr10;
                    f14 = f12;
                    f15 = f13;
                    r18 = 0;
                    j4 = 0;
                    f16 = f11;
                    i3 = i20;
                    wrzndvw3 = wrzndvw2;
                }
                if (gulrxr == null) {
                    gulrxr2 = (guLrxr) opqp8z2.ul9uLJUM.get(Integer.valueOf(i3));
                    if (gulrxr2 == null) {
                        gulrxr2 = opqp8z2.l844Z;
                    }
                } else {
                    gulrxr2 = gulrxr;
                }
                if (gulrxr2 == null || gulrxr2.whjgU == 0 || gulrxr2.ul9uLJUM < f8 || gulrxr2.l844Z < f8 || gulrxr2.UgSSdblux < f8 || gulrxr2.HFMOOd6dn < f8) {
                    qLRQuka2.pCMOplmOO.jFnKp(wrzndvw3, "text atlas missing");
                    return;
                }
                long j10 = qLRQuka2.ETXmI + j3;
                qLRQuka2.ETXmI = j10;
                gulrxr2.qLct9R1Ik = j10;
                opqp8z2.l844Z = gulrxr2;
                int i23 = gulrxr2.f6rOkeW;
                if (i23 != i3) {
                    qLRQuka2.pCMOplmOO.jFnKp(wrzndvw3, lwH0w.yzolvGg("text atlas stale (want ", ", drawn ", i3, ")", i23));
                }
                bVWC7MU bvwc7mu3 = gulrxr2.AAWjF6fH;
                List list5 = whjgU.LyrUgTu;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj6 : list5) {
                    if (((Timeline_xsf5Ve8AE) obj6).ul9uLJUM) {
                        arrayList5.add(obj6);
                    }
                }
                if (i < 0 || !qLRQuka2.ezDzCv6.VqSO4Lt.contains(wrzndvw3.f6rOkeW)) {
                    j5 = j4;
                    j6 = j;
                } else {
                    j5 = j4;
                    j6 = j2;
                }
                float f48 = f16;
                long j11 = j6 - wrzndvw3.pCMOplmOO;
                long j12 = j11 < j5 ? j5 : j11;
                if (tw5kSC8X.f6rOkeW()) {
                    Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:textSolve:" + gulrxr2.pCMOplmOO.size()));
                    try {
                        pv pvVar2 = ccO9W.f6rOkeW;
                        arrayList = arrayList5;
                        UgSSdblux = ccO9W.UgSSdblux(gulrxr2.ADIKda, arrayList, bvwc7mu3, ccO9W.HFMOOd6dn(arrayList5), j12, wrzndvw3.pCMOplmOO, ccO9W.AAWjF6fH(whjgU.HFMOOd6dn), qLRQuka2.ezDzCv6.f6rOkeW.ezDzCv6);
                    } finally {
                    }
                } else {
                    arrayList = arrayList5;
                    pv pvVar3 = ccO9W.f6rOkeW;
                    UgSSdblux = ccO9W.UgSSdblux(gulrxr2.ADIKda, arrayList, bvwc7mu3, ccO9W.HFMOOd6dn(arrayList), j12, wrzndvw3.pCMOplmOO, ccO9W.AAWjF6fH(whjgU.HFMOOd6dn), qLRQuka2.ezDzCv6.f6rOkeW.ezDzCv6);
                }
                CxyMMlU[] cxyMMlUArr4 = UgSSdblux;
                m9fuUr m9fuur4 = (m9fuUr) map.get(wrzndvw3.f6rOkeW);
                if (m9fuur4 == null) {
                    m9fuur4 = wrzndvw3.l844Z;
                }
                char c5 = '\r';
                if (wrzndvw3.ETXmI) {
                    c = '\n';
                    fArr2 = Graphics_yhKfRoIU.CaRhJh1(f14, f15, m9fuur4, qLRQuka2.ezDzCv6.v1apS(qLRQuka2.ezDzCv6.f6rOkeW));
                    i6 = 3;
                    i7 = 2;
                    f17 = TimelineKeyframeEngine.ezDzCv6;
                    i5 = 1;
                    i4 = 0;
                } else {
                    c = '\n';
                    m9fuur4.getClass();
                    float[] IexGxNR = GLRender_Nah0nt.IexGxNR(m9fuur4, f14, f15);
                    float f49 = IexGxNR[0];
                    i4 = 0;
                    i5 = 1;
                    float f50 = IexGxNR[1];
                    float f51 = IexGxNR[2];
                    float f52 = IexGxNR[3];
                    float f53 = IexGxNR[4];
                    float f54 = IexGxNR[5];
                    i6 = 3;
                    float[] fArr25 = new float[16];
                    fArr25[0] = f49;
                    fArr25[1] = f52;
                    i7 = 2;
                    f17 = TimelineKeyframeEngine.ezDzCv6;
                    fArr25[2] = 0.0f;
                    fArr25[3] = 0.0f;
                    fArr25[4] = f50;
                    fArr25[5] = f53;
                    fArr25[i2] = 0.0f;
                    fArr25[7] = 0.0f;
                    fArr25[8] = 0.0f;
                    fArr25[9] = 0.0f;
                    fArr25[10] = f8;
                    fArr25[11] = 0.0f;
                    fArr25[12] = f51;
                    fArr25[13] = f54;
                    fArr25[14] = 0.0f;
                    fArr25[15] = f8;
                    fArr2 = new float[16];
                    Matrix.multiplyMM(fArr2, 0, fArr, 0, fArr25, 0);
                }
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(m9fuur4.UgSSdblux, f17, f8);
                FvyDl fvyDl = whjgU.HFMOOd6dn;
                float f55 = gulrxr2.ul9uLJUM;
                fvyDl.getClass();
                switch (mVQWyj.f6rOkeW[fvyDl.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        f18 = TimelineKeyframeEngine.ezDzCv6;
                        break;
                    case 4:
                    case 5:
                        f18 = f14 - f55;
                        break;
                    case 6:
                        f18 = (f14 - f55) / 2.0f;
                        break;
                    default:
                        Analytics_hLre3N.ADIKda();
                        return;
                }
                float f56 = gulrxr2.l844Z;
                lxsqNz lxsqnz = whjgU.O6GpiiET;
                if (lxsqnz != null && lxsqnz != null && whjgU.K9OlLG == null) {
                    int i24 = z8uvgnw0.f6rOkeW[lxsqnz.whjgU.ordinal()];
                    if (i24 == i5) {
                        f19 = TimelineKeyframeEngine.ezDzCv6;
                    } else if (i24 != i7) {
                        if (i24 != i6) {
                            Analytics_hLre3N.ADIKda();
                            return;
                        }
                        f19 = f15 - f56;
                    }
                    List list6 = gulrxr2.pCMOplmOO;
                    if (whjgU.K9OlLG != null) {
                        BR5hKZl9 whjgU3 = qLRQuka2.ezDzCv6.whjgU(wrzndvw3, j6);
                        ynf4kkn2 = whjgU3 instanceof yNf4kkN ? (yNf4kkN) whjgU3 : r18;
                    }
                    ynf4kkn2 = whjgU;
                    LjzdkTaiR = Graphics_k91.LjzdkTaiR(wrzndvw3, ynf4kkn2);
                    if (LjzdkTaiR != null) {
                        Graphics_gYOzq72AO gyozq72ao = Graphics_IEu2ot.yzolvGg;
                        if (gyozq72ao.u7AVZt5(whjgU) == null) {
                            opqp8z3 = opqp8z2;
                            f20 = j8bBm6Bc;
                            gyozq72ao.nccOKIk2y(whjgU, gulrxr2.ul9uLJUM, gulrxr2.l844Z);
                            if (LjzdkTaiR == null) {
                                cxyMMlUArr = r18;
                                arrayList2 = arrayList;
                                bvwc7mu = bvwc7mu3;
                            } else {
                                ArrayList arrayList6 = arrayList;
                                CxyMMlU[] bZnQgG = Graphics_k91.bZnQgG(gulrxr2.ADIKda, arrayList6, bvwc7mu3, j12, wrzndvw3.pCMOplmOO, whjgU.HFMOOd6dn, qLRQuka2.ezDzCv6.f6rOkeW.ezDzCv6);
                                arrayList2 = arrayList6;
                                bvwc7mu = bvwc7mu3;
                                cxyMMlUArr = bZnQgG;
                            }
                            if (LjzdkTaiR == null) {
                                list2 = iSrlW8ZYG.ADIKda;
                                fArr3 = fArr2;
                            } else {
                                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(list6);
                                ArrayList arrayList7 = new ArrayList();
                                Iterator it3 = udFZ2CUi.iterator();
                                while (true) {
                                    vga4y9f vga4y9fVar = (vga4y9f) it3;
                                    fArr3 = fArr2;
                                    if (vga4y9fVar.QVd7WzeM) {
                                        Object next3 = vga4y9fVar.next();
                                        int intValue2 = ((Number) next3).intValue();
                                        float f57 = f18;
                                        if (intValue2 >= gulrxr2.ADIKda.length() || !bvwc7mu.whjgU.ul9uLJUM(intValue2)) {
                                            bvwc7mu2 = bvwc7mu;
                                        } else {
                                            bvwc7mu2 = bvwc7mu;
                                            if (gulrxr2.ADIKda.charAt(intValue2) != c) {
                                                char charAt = gulrxr2.ADIKda.charAt(intValue2);
                                                c2 = c5;
                                                if (charAt != c2) {
                                                    arrayList7.add(next3);
                                                }
                                                f18 = f57;
                                                c5 = c2;
                                                bvwc7mu = bvwc7mu2;
                                                c = '\n';
                                                fArr2 = fArr3;
                                            }
                                        }
                                        c2 = c5;
                                        f18 = f57;
                                        c5 = c2;
                                        bvwc7mu = bvwc7mu2;
                                        c = '\n';
                                        fArr2 = fArr3;
                                    } else {
                                        list2 = arrayList7;
                                    }
                                }
                            }
                            bVWC7MU bvwc7mu4 = bvwc7mu;
                            f21 = f18;
                            if (LjzdkTaiR == null) {
                                M2b6zB = LQieKsISC.ADIKda;
                                ynf4kkn3 = whjgU;
                                cxyMMlUArr2 = cxyMMlUArr;
                                f22 = f19;
                            } else {
                                LRzXLP lRzXLP = ynf4kkn2.K9OlLG;
                                lRzXLP.getClass();
                                FvyDl fvyDl2 = whjgU.HFMOOd6dn;
                                ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    int intValue3 = ((Number) it4.next()).intValue();
                                    Iterator it5 = it4;
                                    Jga6Kqg4 jga6Kqg42 = (Jga6Kqg4) list6.get(intValue3);
                                    yNf4kkN ynf4kkn4 = whjgU;
                                    float f58 = jga6Kqg42.f6rOkeW;
                                    CxyMMlU[] cxyMMlUArr5 = cxyMMlUArr;
                                    float f59 = f19;
                                    arrayList8.add(new sAD3B3i(f58, jga6Kqg42.ezDzCv6 + f58, jga6Kqg42.ETXmI, cxyMMlUArr5 == null ? TimelineKeyframeEngine.ezDzCv6 : cxyMMlUArr4[intValue3].whjgU - cxyMMlUArr5[intValue3].whjgU));
                                    it4 = it5;
                                    f19 = f59;
                                    whjgU = ynf4kkn4;
                                    cxyMMlUArr = cxyMMlUArr5;
                                }
                                ynf4kkn3 = whjgU;
                                cxyMMlUArr2 = cxyMMlUArr;
                                f22 = f19;
                                Jga6Kqg4 jga6Kqg43 = (Jga6Kqg4) BVWVeKmIb.Jtx7w0m(list6);
                                M2b6zB = P70L5.M2b6zB(BVWVeKmIb.x54gS(list2, Graphics_k91.udFZ2CUi(LjzdkTaiR, lRzXLP, fvyDl2, arrayList8, jga6Kqg43 != null ? Float.valueOf(jga6Kqg43.ETXmI) : r18)));
                            }
                            Map map3 = M2b6zB;
                            pv pvVar4 = ccO9W.f6rOkeW;
                            ul9uLJUM = ccO9W.ul9uLJUM(arrayList2);
                            yzolvGg = ccO9W.yzolvGg(arrayList2);
                            if (gulrxr2.O6GpiiET == ul9uLJUM || gulrxr2.v1apS != yzolvGg || gulrxr2.rj2oTU.length != list6.size()) {
                                int size = list6.size();
                                float[] fArr26 = new float[size];
                                float[] fArr27 = new float[size];
                                float[] fArr28 = new float[size];
                                float[] fArr29 = new float[size];
                                boolean[] zArr = new boolean[size];
                                float[] fArr30 = yzolvGg ? new float[size] : r18;
                                it = list6.iterator();
                                int i25 = i4;
                                while (it.hasNext()) {
                                    Object next4 = it.next();
                                    int i26 = i25 + 1;
                                    if (i25 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw r18;
                                    }
                                    Iterator it6 = it;
                                    Jga6Kqg4 jga6Kqg44 = (Jga6Kqg4) next4;
                                    float[] fArr31 = fArr26;
                                    float f60 = jga6Kqg44.f6rOkeW;
                                    fArr31[i25] = f60;
                                    float f61 = jga6Kqg44.whjgU;
                                    fArr27[i25] = f61;
                                    fArr28[i25] = jga6Kqg44.ezDzCv6 + f60;
                                    fArr29[i25] = jga6Kqg44.ul9uLJUM + f61;
                                    zArr[i25] = jga6Kqg44.l844Z;
                                    if (fArr30 != null) {
                                        fArr30[i25] = jga6Kqg44.ETXmI;
                                    }
                                    it = it6;
                                    fArr26 = fArr31;
                                    i25 = i26;
                                }
                                float[] fArr32 = fArr26;
                                float[] fArr33 = new float[size];
                                float[] fArr34 = new float[size];
                                float[] fArr35 = new float[size];
                                float[] fArr36 = new float[size];
                                pv pvVar5 = ccO9W.f6rOkeW;
                                ccO9W.ETXmI(bvwc7mu4, ul9uLJUM, fArr32, fArr27, fArr28, fArr29, zArr, fArr33, fArr34, fArr30, fArr35, fArr36);
                                gulrxr2.rj2oTU = fArr33;
                                gulrxr2.rGxYDgGQl = fArr34;
                                gulrxr2.O6GpiiET = ul9uLJUM;
                                gulrxr2.v1apS = yzolvGg;
                                gulrxr2.LjzdkTaiR = fArr35;
                                gulrxr2.kYyJL6z = fArr36;
                            }
                            fArr4 = gulrxr2.rj2oTU;
                            fArr5 = gulrxr2.rGxYDgGQl;
                            fArr6 = gulrxr2.LjzdkTaiR;
                            fArr7 = gulrxr2.kYyJL6z;
                            pv pvVar6 = ccO9W.f6rOkeW;
                            DataModel_yluye f6rOkeW5 = ccO9W.f6rOkeW(arrayList2, j6);
                            float floatValue = ((Number) f6rOkeW5.ADIKda).floatValue();
                            float floatValue2 = ((Number) f6rOkeW5.AAWjF6fH).floatValue();
                            f23 = gulrxr2.UgSSdblux;
                            f24 = gulrxr2.HFMOOd6dn;
                            min = Math.min(list6.size(), cxyMMlUArr4.length);
                            fArr8 = new float[16];
                            float[] fArr37 = new float[16];
                            fArr9 = new float[16];
                            float[] fArr38 = new float[16];
                            fArr10 = new float[16];
                            if (LjzdkTaiR == null || ynf4kkn3.ezDzCv6() == null) {
                                c3 = '\r';
                                f25 = f22;
                                fArr11 = fArr5;
                                fArr12 = fArr6;
                                f26 = f23;
                                fArr13 = fArr7;
                                gulrxr3 = gulrxr2;
                                f27 = f24;
                                fArr14 = fArr9;
                                fArr15 = fArr10;
                                f28 = f20;
                                qLRQuka = this;
                                fArr16 = fArr3;
                                fArr17 = fArr8;
                                fArr18 = fArr4;
                                list3 = list;
                                Ads_i8 = min;
                                f29 = f21;
                            } else {
                                c3 = '\r';
                                f25 = f22;
                                fArr11 = fArr5;
                                fArr12 = fArr6;
                                f26 = f23;
                                fArr13 = fArr7;
                                gulrxr3 = gulrxr2;
                                fArr14 = fArr9;
                                opqP8Z opqp8z11 = opqp8z3;
                                yNf4kkN ynf4kkn5 = ynf4kkn3;
                                qLRQuka = this;
                                fArr16 = fArr3;
                                f27 = f24;
                                fArr15 = fArr10;
                                f28 = f20;
                                fArr17 = fArr8;
                                fArr18 = fArr4;
                                list3 = list;
                                Ads_i8 = min;
                                f29 = f21;
                                qLRQuka.ul9uLJUM(opqp8z11, gulrxr3, ynf4kkn5, cxyMMlUArr4, fArr16, f28, f29, f25, f48, list3);
                            }
                            int[] iArr = (gulrxr3.K9OlLG || gulrxr3.QVd7WzeM == null) ? qLRQuka.yzolvGg : gulrxr3.VqSO4Lt ? qLRQuka.wZgCypW : qLRQuka.LyrUgTu;
                            length = iArr.length;
                            UI_i9 = i4;
                            while (UI_i9 < length) {
                                int i27 = iArr[UI_i9];
                                int i28 = i4;
                                while (i28 < Ads_i8) {
                                    int[] iArr2 = iArr;
                                    Jga6Kqg4 jga6Kqg45 = (Jga6Kqg4) list6.get(i28);
                                    int i29 = length;
                                    if (jga6Kqg45.l844Z) {
                                        if (cxyMMlUArr2 == null || (cxyMMlU = cxyMMlUArr2[i28]) == null) {
                                            cxyMMlU = cxyMMlUArr4[i28];
                                        }
                                        cxyMMlUArr3 = cxyMMlUArr4;
                                        if (cxyMMlU.qLct9R1Ik == 0) {
                                            f6rOkeW2 = gulrxr3.ADIKda.charAt(i28);
                                            fArr21 = fArr16;
                                            f30 = f28;
                                        } else {
                                            nAWvZYE nawvzye = W76vKx.f6rOkeW;
                                            fArr21 = fArr16;
                                            f30 = f28;
                                            f6rOkeW2 = W76vKx.f6rOkeW(gulrxr3.ADIKda.charAt(i28), cxyMMlU.qLct9R1Ik, cxyMMlU.rj2oTU);
                                        }
                                        Jga6Kqg4 jga6Kqg46 = f6rOkeW2 != gulrxr3.ADIKda.charAt(i28) ? (Jga6Kqg4) gulrxr3.ETXmI.get(Character.valueOf(f6rOkeW2)) : r18;
                                        if (jga6Kqg46 == null) {
                                            c4 = f6rOkeW2;
                                        } else {
                                            c4 = f6rOkeW2;
                                            float f62 = (jga6Kqg45.ezDzCv6 / 2.0f) + jga6Kqg45.f6rOkeW;
                                            float f63 = jga6Kqg46.ezDzCv6;
                                            float f64 = jga6Kqg45.ETXmI;
                                            jga6Kqg45 = new Jga6Kqg4(f62 - (f63 / 2.0f), jga6Kqg46.whjgU + (f64 - jga6Kqg46.ETXmI), f63, jga6Kqg46.ul9uLJUM, true, jga6Kqg46.UgSSdblux, jga6Kqg46.HFMOOd6dn, jga6Kqg46.pCMOplmOO, jga6Kqg46.ADIKda, jga6Kqg46.AAWjF6fH, jga6Kqg46.QVd7WzeM, f64);
                                        }
                                        if (jga6Kqg46 == null) {
                                            List list7 = gulrxr3.QVd7WzeM;
                                            if (list7 != null) {
                                                obj = list7.get(i28);
                                            } else {
                                                jga6Kqg4 = r18;
                                                if (cxyMMlU.f6rOkeW >= 0.5f || cxyMMlU.ul9uLJUM < 0.01f || cxyMMlU.pCMOplmOO < 0.01f || (i27 == 1 && jga6Kqg4 == null)) {
                                                    doSOwRon2 = doSOwRon;
                                                    i10 = i28;
                                                    f31 = f29;
                                                    f32 = f25;
                                                    i11 = UI_i9;
                                                    list4 = list6;
                                                    map2 = map3;
                                                    fArr20 = fArr37;
                                                    fArr19 = fArr21;
                                                } else {
                                                    float f65 = (fArr12[i28] * floatValue) + fArr18[i28];
                                                    float f66 = (fArr13[i28] * floatValue2) + fArr11[i28];
                                                    float f67 = cxyMMlU.whjgU + f29 + f65;
                                                    i10 = i28;
                                                    float f68 = cxyMMlU.ezDzCv6 + f25 + f66;
                                                    float whjgU4 = (cxyMMlU.K9OlLG * 2.0f) + jga6Kqg45.whjgU();
                                                    Jga6Kqg4 jga6Kqg47 = jga6Kqg4;
                                                    float f6rOkeW6 = (cxyMMlU.VqSO4Lt * 2.0f) + jga6Kqg45.f6rOkeW();
                                                    float f69 = cxyMMlU.ul9uLJUM / 100.0f;
                                                    float f70 = cxyMMlU.pCMOplmOO / 100.0f;
                                                    f31 = f29;
                                                    Matrix.setIdentityM(fArr17, i4);
                                                    SW62Fp7sx sW62Fp7sx = (SW62Fp7sx) map3.get(Integer.valueOf(i10));
                                                    f32 = f25;
                                                    if (sW62Fp7sx != null) {
                                                        i11 = UI_i9;
                                                        list4 = list6;
                                                        map2 = map3;
                                                        Matrix.translateM(fArr17, 0, sW62Fp7sx.f6rOkeW(cxyMMlU.whjgU, cxyMMlU.ezDzCv6) + sW62Fp7sx.f6rOkeW, sW62Fp7sx.whjgU(cxyMMlU.whjgU, cxyMMlU.ezDzCv6) + sW62Fp7sx.whjgU, TimelineKeyframeEngine.ezDzCv6);
                                                        Matrix.rotateM(fArr17, 0, ((float) Math.atan2(sW62Fp7sx.ul9uLJUM, sW62Fp7sx.ezDzCv6)) * 57.295776f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                        Matrix.translateM(fArr17, 0, -sW62Fp7sx.l844Z, -sW62Fp7sx.UgSSdblux, TimelineKeyframeEngine.ezDzCv6);
                                                    } else {
                                                        i11 = UI_i9;
                                                        list4 = list6;
                                                        map2 = map3;
                                                    }
                                                    Matrix.translateM(fArr17, 0, sW62Fp7sx == null ? f67 : cxyMMlU.whjgU + f65, sW62Fp7sx == null ? f68 : cxyMMlU.ezDzCv6 + f66, TimelineKeyframeEngine.ezDzCv6);
                                                    if (Math.abs(cxyMMlU.UgSSdblux) > 0.01f || Math.abs(cxyMMlU.HFMOOd6dn) > 0.01f || Math.abs(cxyMMlU.yzolvGg) > 0.01f) {
                                                        float[] fArr39 = fArr14;
                                                        Matrix.setIdentityM(fArr39, 0);
                                                        fArr39[10] = 0.0f;
                                                        pv pvVar7 = ccO9W.f6rOkeW;
                                                        float f71 = jga6Kqg45.ul9uLJUM * 2.1f;
                                                        if (f71 < 1.0f) {
                                                            f71 = 1.0f;
                                                        }
                                                        fArr39[11] = (-1.0f) / f71;
                                                        float[] fArr40 = fArr37;
                                                        Matrix.multiplyMM(fArr40, 0, fArr17, 0, fArr39, 0);
                                                        fArr22 = fArr40;
                                                        fArr23 = fArr39;
                                                        i12 = 16;
                                                        vgE25n5N.A05T2PMh(fArr22, fArr17, 0, 0, 16);
                                                        float f72 = cxyMMlU.yzolvGg;
                                                        f33 = TimelineKeyframeEngine.ezDzCv6;
                                                        if (f72 != TimelineKeyframeEngine.ezDzCv6) {
                                                            EffectDef_ZbzY8.DeqBrqJkz(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -f72, fArr17);
                                                        }
                                                    } else {
                                                        fArr22 = fArr37;
                                                        fArr23 = fArr14;
                                                        i12 = 16;
                                                        f33 = TimelineKeyframeEngine.ezDzCv6;
                                                    }
                                                    EffectDef_ZbzY8.wDcZsq(fArr17, cxyMMlU.l844Z, f33, f33, 1.0f);
                                                    if (Math.abs(cxyMMlU.UgSSdblux) > 0.01f || Math.abs(cxyMMlU.HFMOOd6dn) > 0.01f) {
                                                        float f73 = cxyMMlU.HFMOOd6dn;
                                                        f34 = 1.0f;
                                                        f35 = TimelineKeyframeEngine.ezDzCv6;
                                                        EffectDef_ZbzY8.wDcZsq(fArr17, f73, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
                                                        EffectDef_ZbzY8.wDcZsq(fArr17, cxyMMlU.UgSSdblux, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                    } else {
                                                        f34 = 1.0f;
                                                        f35 = TimelineKeyframeEngine.ezDzCv6;
                                                    }
                                                    if (cxyMMlU.QVd7WzeM == f35) {
                                                        float[] fArr41 = fArr23;
                                                        fArr20 = fArr22;
                                                        fArr24 = fArr41;
                                                        f36 = f35;
                                                        i13 = 0;
                                                    } else {
                                                        EffectDef_ZbzY8.wDcZsq(fArr17, cxyMMlU.ETXmI, f35, f35, f34);
                                                        Matrix.setIdentityM(fArr22, 0);
                                                        fArr22[4] = -((float) Math.tan(Math.toRadians(cxyMMlU.QVd7WzeM)));
                                                        float[] fArr42 = fArr22;
                                                        Matrix.multiplyMM(fArr23, 0, fArr17, 0, fArr42, 0);
                                                        fArr24 = fArr23;
                                                        fArr20 = fArr42;
                                                        i13 = 0;
                                                        vgE25n5N.A05T2PMh(fArr24, fArr17, 0, 0, i12);
                                                        float f74 = -cxyMMlU.ETXmI;
                                                        f36 = TimelineKeyframeEngine.ezDzCv6;
                                                        f34 = 1.0f;
                                                        EffectDef_ZbzY8.wDcZsq(fArr17, f74, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                    }
                                                    Matrix.scaleM(fArr17, i13, f69, f70, f34);
                                                    float f75 = cxyMMlU.ADIKda;
                                                    if (f75 != f36 || cxyMMlU.AAWjF6fH != f36) {
                                                        EffectDef_ZbzY8.DeqBrqJkz(-f75, -cxyMMlU.AAWjF6fH, f36, fArr17);
                                                    }
                                                    EffectDef_ZbzY8.DeqBrqJkz(((jga6Kqg45.ezDzCv6 / 2.0f) + jga6Kqg45.f6rOkeW) - f65, ((jga6Kqg45.ul9uLJUM / 2.0f) + jga6Kqg45.whjgU) - f66, TimelineKeyframeEngine.ezDzCv6, fArr17);
                                                    EffectDef_ZbzY8.DeqBrqJkz(-(cxyMMlU.K9OlLG + jga6Kqg45.UgSSdblux + (jga6Kqg45.ezDzCv6 / 2.0f)), -(cxyMMlU.VqSO4Lt + jga6Kqg45.HFMOOd6dn + (jga6Kqg45.ul9uLJUM / 2.0f)), TimelineKeyframeEngine.ezDzCv6, fArr17);
                                                    Matrix.scaleM(fArr17, 0, whjgU4, f6rOkeW6, 1.0f);
                                                    Matrix.multiplyMM(fArr38, 0, fArr21, 0, fArr17, 0);
                                                    float[] fArr43 = fArr21;
                                                    float[] fArr44 = fArr15;
                                                    Matrix.setIdentityM(fArr44, 0);
                                                    EffectDef_ZbzY8.DeqBrqJkz(jga6Kqg45.AAWjF6fH / f26, jga6Kqg45.QVd7WzeM / f27, TimelineKeyframeEngine.ezDzCv6, fArr44);
                                                    Matrix.scaleM(fArr44, 0, whjgU4 / f26, f6rOkeW6 / f27, 1.0f);
                                                    if (list3 != null) {
                                                        arrayList3 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                                        Iterator it7 = list3.iterator();
                                                        while (it7.hasNext()) {
                                                            arrayList3.add(((J9QzZ) it7.next()).ezDzCv6(fArr17[0], fArr17[4], fArr17[12], fArr17[1], fArr17[5], fArr17[c3]));
                                                        }
                                                    } else {
                                                        arrayList3 = r18;
                                                    }
                                                    if (gulrxr3.QVd7WzeM == null) {
                                                        float f76 = cxyMMlU.K9OlLG;
                                                        f37 = TimelineKeyframeEngine.ezDzCv6;
                                                        if (f76 <= TimelineKeyframeEngine.ezDzCv6 && cxyMMlU.VqSO4Lt <= TimelineKeyframeEngine.ezDzCv6) {
                                                            GLRender_DoSOwRon doSOwRon4 = doSOwRon;
                                                            whjgU(this, doSOwRon4, gulrxr3.whjgU, fArr38, fArr44, (cxyMMlU.f6rOkeW * f30) / 100.0f, yd76zTXPk.whjgU, arrayList3, 256);
                                                            doSOwRon2 = doSOwRon4;
                                                            fArr15 = fArr44;
                                                            fArr19 = fArr43;
                                                            fArr14 = fArr24;
                                                        }
                                                    } else {
                                                        f37 = TimelineKeyframeEngine.ezDzCv6;
                                                    }
                                                    GLRender_DoSOwRon doSOwRon5 = doSOwRon;
                                                    ArrayList arrayList9 = arrayList3;
                                                    float f77 = (cxyMMlU.f6rOkeW * f30) / 100.0f;
                                                    GLRender_iAknp iaknp = this.whjgU;
                                                    gRCyGQy grcygqy = this.ul9uLJUM;
                                                    doSOwRon2 = doSOwRon5;
                                                    GLRender_DoSOwRon doSOwRon6 = grcygqy.K9OlLG;
                                                    if (doSOwRon6 == null) {
                                                        fArr19 = fArr43;
                                                        fArr15 = fArr44;
                                                        fArr14 = fArr24;
                                                        doSOwRon6 = new GLRender_DoSOwRon(grcygqy, this.f6rOkeW.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", "\n        precision highp float;\n        uniform sampler2D uTexture;\n        uniform float uAlpha;\n        uniform vec4 uCell;\n        uniform vec4 uStrokeCell;\n        uniform vec2 uReach;\n        uniform vec2 uHalfTexel;\n        uniform float uSplit;\n        uniform float uPass;\n        // 1 = the outline sits OVER the body (CENTER / INSIDE outlines): passes run fills first,\n        // and neither the whole glyph nor the outline pass hides any Ads_of the outline under the fill.\n        uniform float uOver;\n        uniform vec4 uFillRgb;\n        uniform vec4 uFillHsb;\n        uniform vec4 uStrokeRgb;\n        uniform vec4 uStrokeHsb;\n        varying vec2 vTex;\n        vec4 ink(vec4 c, vec4 rgb, vec4 hsb) {\n            if (c.a <= 0.0) return vec4(0.0);\n            vec3 r = mix(c.rgb / c.a, rgb.rgb, rgb.a);\n            if (hsb.x != 0.0 || hsb.y != 0.0 || hsb.Ads_z != 0.0) {\n                float Ads_hi = max(r.r, max(r.g, r.Ads_b));\n                float Ads_lo = min(r.r, min(r.g, r.Ads_b));\n                float d = Ads_hi - Ads_lo;\n                float h = 0.0;\n                if (d > 0.000001) {\n                    if (Ads_hi == r.r) h = (r.g-r.Ads_b)/d/6.0;\n                    else if (Ads_hi == r.g) h = ((r.Ads_b-r.r)/d+2.0)/6.0;\n                    else h = ((r.r-r.g)/d+4.0)/6.0;\n                }\n                float s = clamp((Ads_hi == 0.0 ? 0.0 : d/Ads_hi) + hsb.y, 0.0, 1.0);\n                float v = clamp(Ads_hi + hsb.Ads_z, 0.0, 1.0);\n                vec3 p = abs(fract(vec3(h + hsb.x/360.0) + vec3(0.0, 2.0/3.0, 1.0/3.0))*6.0-3.0);\n                r = v * mix(vec3(1.0), clamp(p-1.0, 0.0, 1.0), s);\n            }\n            float a = c.a * hsb.w;\n            return vec4(r*a, a);\n        }\n        vec4 cell(vec4 rect, vec2 p) {\n            if (p.x < 0.0 || p.y < 0.0 || p.x > 1.0 || p.y > 1.0) return vec4(0.0);\n            return texture2D(uTexture, clamp(rect.xy + p*rect.zw,\n                rect.xy + uHalfTexel, rect.xy + rect.zw - uHalfTexel));\n        }\n        vec4 fillAt(vec2 p) { return ink(cell(uCell, p), uFillRgb, uFillHsb); }\n        vec4 strokeAt(vec2 p) {\n            if (uSplit < 0.5) return vec4(0.0);\n            return ink(cell(uStrokeCell, p), uStrokeRgb, uStrokeHsb);\n        }\n        // uPass: 0 = the glyph whole (fill over its own outline); 1 = only its outline, under a\n        // fill pass that follows for EVERY glyph; 2 = only its fill. Passes 1+2 are \"all fills\n        // over all strokes\": Ads_no letter's outline can land on a neighbour's body.\n        vec4 shade(vec4 f, vec4 s, vec4 whole) {\n            if (uPass < 0.5) return (uOver > 0.5 ? s + f*(1.0 - s.a) : whole)*uAlpha;\n            if (uPass > 1.5) return f*uAlpha;\n            if (uOver > 0.5) return s*uAlpha;\n            // The outline pass, scaled so that once this glyph's own fill lands on top the pair\n            // Net_is exactly what the glyph drawn alone (fill over outline, then faded) would be:\n            // a·s·(1-f.a)/(1-a·f.a). At a = 1 that Net_is the full outline (Ads_no seam at the fill's\n            // anti-aliased edge); fading, the outline under its own body drops out.\n            float d = 1.0 - uAlpha*f.a;\n            float k = d > 0.0001 ? min(1.0, (1.0 - f.a)/d) : 1.0;\n            return s*uAlpha*k;\n        }\n        void main() {\n            vec2 p = vTex * (vec2(1.0) + 2.0*uReach) - uReach;\n            if (uReach.x == 0.0 && uReach.y == 0.0) {\n                vec4 f = fillAt(p);\n                vec4 s = strokeAt(p);\n                gl_FragColor = shade(f, s, f + s*(1.0-f.a));\n                return;\n            }\n            vec4 sumF = vec4(0.0);\n            vec4 sumS = vec4(0.0);\n            vec4 sum = vec4(0.0);\n            float weight = 0.0;\n            for (int y = -4; y <= 4; y++) {\n                for (int x = -4; x <= 4; x++) {\n                    if ((uReach.x > 0.0 || x == 0) && (uReach.y > 0.0 || y == 0)) {\n                        vec2 t = vec2(float(x), float(y))/4.0;\n                        float w = exp(-4.5*dot(t,t));\n                        vec4 f = fillAt(p + t*uReach);\n                        vec4 s = strokeAt(p + t*uReach);\n                        sumF += f*w;\n                        sumS += s*w;\n                        sum += (f + s*(1.0-f.a))*w;\n                        weight += w;\n                    }\n                }\n            }\n            gl_FragColor = shade(sumF/weight, sumS/weight, sum/weight);\n        }\n    "));
                                                        grcygqy.K9OlLG = doSOwRon6;
                                                    } else {
                                                        fArr19 = fArr43;
                                                        fArr15 = fArr44;
                                                        fArr14 = fArr24;
                                                    }
                                                    int i30 = doSOwRon6.f6rOkeW;
                                                    iaknp.getClass();
                                                    GLES20.glUseProgram(i30);
                                                    HFMOOd6dn(this, gulrxr3, doSOwRon6, "uCell", jga6Kqg45);
                                                    List list8 = gulrxr3.QVd7WzeM;
                                                    HFMOOd6dn(this, gulrxr3, doSOwRon6, "uStrokeCell", jga6Kqg47 == null ? jga6Kqg45 : jga6Kqg47);
                                                    HNN5Y hnn5y = cxyMMlU.LyrUgTu;
                                                    if (list8 == null) {
                                                        hnn5y = r18;
                                                    }
                                                    l844Z(this, doSOwRon6, "uFillRgb", "uFillHsb", hnn5y);
                                                    HNN5Y hnn5y2 = cxyMMlU.wZgCypW;
                                                    if (list8 == null) {
                                                        hnn5y2 = r18;
                                                    }
                                                    l844Z(this, doSOwRon6, "uStrokeRgb", "uStrokeHsb", hnn5y2);
                                                    int UgSSdblux2 = UgSSdblux(this, doSOwRon6, "uSplit");
                                                    float f78 = jga6Kqg47 != null ? 1.0f : f37;
                                                    iaknp.getClass();
                                                    GLES20.glUniform1f(UgSSdblux2, f78);
                                                    iaknp.getClass();
                                                    GLES20.glUniform1f(UgSSdblux(this, doSOwRon6, "uPass"), i27);
                                                    int UgSSdblux3 = UgSSdblux(this, doSOwRon6, "uOver");
                                                    float f79 = gulrxr3.VqSO4Lt ? 1.0f : f37;
                                                    iaknp.getClass();
                                                    GLES20.glUniform1f(UgSSdblux3, f79);
                                                    int UgSSdblux4 = UgSSdblux(this, doSOwRon6, "uReach");
                                                    float whjgU5 = cxyMMlU.K9OlLG / jga6Kqg45.whjgU();
                                                    float f6rOkeW7 = cxyMMlU.VqSO4Lt / jga6Kqg45.f6rOkeW();
                                                    iaknp.getClass();
                                                    GLES20.glUniform2f(UgSSdblux4, whjgU5, f6rOkeW7);
                                                    int UgSSdblux5 = UgSSdblux(this, doSOwRon6, "uHalfTexel");
                                                    float f80 = gulrxr3.LyrUgTu;
                                                    float f81 = gulrxr3.wZgCypW;
                                                    iaknp.getClass();
                                                    GLES20.glUniform2f(UgSSdblux5, f80, f81);
                                                    whjgU(this, doSOwRon6, gulrxr3.whjgU, fArr38, this.l844Z.AAWjF6fH, f77, yd76zTXPk.whjgU, arrayList9, 256);
                                                }
                                            }
                                        } else {
                                            obj = gulrxr3.yzolvGg.get(Character.valueOf(c4));
                                        }
                                        jga6Kqg4 = (Jga6Kqg4) obj;
                                        if (cxyMMlU.f6rOkeW >= 0.5f) {
                                        }
                                        doSOwRon2 = doSOwRon;
                                        i10 = i28;
                                        f31 = f29;
                                        f32 = f25;
                                        i11 = UI_i9;
                                        list4 = list6;
                                        map2 = map3;
                                        fArr20 = fArr37;
                                        fArr19 = fArr21;
                                    } else {
                                        doSOwRon2 = doSOwRon;
                                        i10 = i28;
                                        cxyMMlUArr3 = cxyMMlUArr4;
                                        fArr19 = fArr16;
                                        f30 = f28;
                                        f31 = f29;
                                        f32 = f25;
                                        i11 = UI_i9;
                                        list4 = list6;
                                        map2 = map3;
                                        fArr20 = fArr37;
                                    }
                                    fArr16 = fArr19;
                                    cxyMMlUArr4 = cxyMMlUArr3;
                                    i28 = i10 + 1;
                                    fArr37 = fArr20;
                                    doSOwRon = doSOwRon2;
                                    iArr = iArr2;
                                    length = i29;
                                    f28 = f30;
                                    f29 = f31;
                                    f25 = f32;
                                    UI_i9 = i11;
                                    list6 = list4;
                                    map3 = map2;
                                    i4 = 0;
                                }
                                UI_i9++;
                                doSOwRon = doSOwRon;
                                i4 = 0;
                            }
                            return;
                        }
                    }
                    opqp8z3 = opqp8z2;
                    f20 = j8bBm6Bc;
                    if (LjzdkTaiR == null) {
                    }
                    if (LjzdkTaiR == null) {
                    }
                    bVWC7MU bvwc7mu42 = bvwc7mu;
                    f21 = f18;
                    if (LjzdkTaiR == null) {
                    }
                    Map map32 = M2b6zB;
                    pv pvVar42 = ccO9W.f6rOkeW;
                    ul9uLJUM = ccO9W.ul9uLJUM(arrayList2);
                    yzolvGg = ccO9W.yzolvGg(arrayList2);
                    if (gulrxr2.O6GpiiET == ul9uLJUM) {
                    }
                    int size2 = list6.size();
                    float[] fArr262 = new float[size2];
                    float[] fArr272 = new float[size2];
                    float[] fArr282 = new float[size2];
                    float[] fArr292 = new float[size2];
                    boolean[] zArr2 = new boolean[size2];
                    if (yzolvGg) {
                    }
                    it = list6.iterator();
                    int i252 = i4;
                    while (it.hasNext()) {
                    }
                    float[] fArr322 = fArr262;
                    float[] fArr332 = new float[size2];
                    float[] fArr342 = new float[size2];
                    float[] fArr352 = new float[size2];
                    float[] fArr362 = new float[size2];
                    pv pvVar52 = ccO9W.f6rOkeW;
                    ccO9W.ETXmI(bvwc7mu42, ul9uLJUM, fArr322, fArr272, fArr282, fArr292, zArr2, fArr332, fArr342, fArr30, fArr352, fArr362);
                    gulrxr2.rj2oTU = fArr332;
                    gulrxr2.rGxYDgGQl = fArr342;
                    gulrxr2.O6GpiiET = ul9uLJUM;
                    gulrxr2.v1apS = yzolvGg;
                    gulrxr2.LjzdkTaiR = fArr352;
                    gulrxr2.kYyJL6z = fArr362;
                    fArr4 = gulrxr2.rj2oTU;
                    fArr5 = gulrxr2.rGxYDgGQl;
                    fArr6 = gulrxr2.LjzdkTaiR;
                    fArr7 = gulrxr2.kYyJL6z;
                    pv pvVar62 = ccO9W.f6rOkeW;
                    DataModel_yluye f6rOkeW52 = ccO9W.f6rOkeW(arrayList2, j6);
                    float floatValue3 = ((Number) f6rOkeW52.ADIKda).floatValue();
                    float floatValue22 = ((Number) f6rOkeW52.AAWjF6fH).floatValue();
                    f23 = gulrxr2.UgSSdblux;
                    f24 = gulrxr2.HFMOOd6dn;
                    min = Math.min(list6.size(), cxyMMlUArr4.length);
                    fArr8 = new float[16];
                    float[] fArr372 = new float[16];
                    fArr9 = new float[16];
                    float[] fArr382 = new float[16];
                    fArr10 = new float[16];
                    if (LjzdkTaiR == null) {
                    }
                    c3 = '\r';
                    f25 = f22;
                    fArr11 = fArr5;
                    fArr12 = fArr6;
                    f26 = f23;
                    fArr13 = fArr7;
                    gulrxr3 = gulrxr2;
                    f27 = f24;
                    fArr14 = fArr9;
                    fArr15 = fArr10;
                    f28 = f20;
                    qLRQuka = this;
                    fArr16 = fArr3;
                    fArr17 = fArr8;
                    fArr18 = fArr4;
                    list3 = list;
                    Ads_i8 = min;
                    f29 = f21;
                    if (gulrxr3.K9OlLG) {
                    }
                    length = iArr.length;
                    UI_i9 = i4;
                    while (UI_i9 < length) {
                    }
                    return;
                }
                f19 = (f15 - f56) / 2.0f;
                List list62 = gulrxr2.pCMOplmOO;
                if (whjgU.K9OlLG != null) {
                }
                ynf4kkn2 = whjgU;
                LjzdkTaiR = Graphics_k91.LjzdkTaiR(wrzndvw3, ynf4kkn2);
                if (LjzdkTaiR != null) {
                }
                opqp8z3 = opqp8z2;
                f20 = j8bBm6Bc;
                if (LjzdkTaiR == null) {
                }
                if (LjzdkTaiR == null) {
                }
                bVWC7MU bvwc7mu422 = bvwc7mu;
                f21 = f18;
                if (LjzdkTaiR == null) {
                }
                Map map322 = M2b6zB;
                pv pvVar422 = ccO9W.f6rOkeW;
                ul9uLJUM = ccO9W.ul9uLJUM(arrayList2);
                yzolvGg = ccO9W.yzolvGg(arrayList2);
                if (gulrxr2.O6GpiiET == ul9uLJUM) {
                }
                int size22 = list62.size();
                float[] fArr2622 = new float[size22];
                float[] fArr2722 = new float[size22];
                float[] fArr2822 = new float[size22];
                float[] fArr2922 = new float[size22];
                boolean[] zArr22 = new boolean[size22];
                if (yzolvGg) {
                }
                it = list62.iterator();
                int i2522 = i4;
                while (it.hasNext()) {
                }
                float[] fArr3222 = fArr2622;
                float[] fArr3322 = new float[size22];
                float[] fArr3422 = new float[size22];
                float[] fArr3522 = new float[size22];
                float[] fArr3622 = new float[size22];
                pv pvVar522 = ccO9W.f6rOkeW;
                ccO9W.ETXmI(bvwc7mu422, ul9uLJUM, fArr3222, fArr2722, fArr2822, fArr2922, zArr22, fArr3322, fArr3422, fArr30, fArr3522, fArr3622);
                gulrxr2.rj2oTU = fArr3322;
                gulrxr2.rGxYDgGQl = fArr3422;
                gulrxr2.O6GpiiET = ul9uLJUM;
                gulrxr2.v1apS = yzolvGg;
                gulrxr2.LjzdkTaiR = fArr3522;
                gulrxr2.kYyJL6z = fArr3622;
                fArr4 = gulrxr2.rj2oTU;
                fArr5 = gulrxr2.rGxYDgGQl;
                fArr6 = gulrxr2.LjzdkTaiR;
                fArr7 = gulrxr2.kYyJL6z;
                pv pvVar622 = ccO9W.f6rOkeW;
                DataModel_yluye f6rOkeW522 = ccO9W.f6rOkeW(arrayList2, j6);
                float floatValue32 = ((Number) f6rOkeW522.ADIKda).floatValue();
                float floatValue222 = ((Number) f6rOkeW522.AAWjF6fH).floatValue();
                f23 = gulrxr2.UgSSdblux;
                f24 = gulrxr2.HFMOOd6dn;
                min = Math.min(list62.size(), cxyMMlUArr4.length);
                fArr8 = new float[16];
                float[] fArr3722 = new float[16];
                fArr9 = new float[16];
                float[] fArr3822 = new float[16];
                fArr10 = new float[16];
                if (LjzdkTaiR == null) {
                }
                c3 = '\r';
                f25 = f22;
                fArr11 = fArr5;
                fArr12 = fArr6;
                f26 = f23;
                fArr13 = fArr7;
                gulrxr3 = gulrxr2;
                f27 = f24;
                fArr14 = fArr9;
                fArr15 = fArr10;
                f28 = f20;
                qLRQuka = this;
                fArr16 = fArr3;
                fArr17 = fArr8;
                fArr18 = fArr4;
                list3 = list;
                Ads_i8 = min;
                f29 = f21;
                if (gulrxr3.K9OlLG) {
                }
                length = iArr.length;
                UI_i9 = i4;
                while (UI_i9 < length) {
                }
                return;
            }
            i15++;
            whjgU = whjgU;
            z2 = false;
        }
    }

    public final void pCMOplmOO(opqP8Z opqp8z, guLrxr gulrxr) {
        HashMap hashMap = opqp8z.ul9uLJUM;
        int i = gulrxr.f6rOkeW;
        if (hashMap.get(Integer.valueOf(i)) == gulrxr) {
            hashMap.remove(Integer.valueOf(i));
        }
        int i2 = gulrxr.whjgU;
        if (i2 != 0) {
            this.l844Z.whjgU(1, new int[]{i2});
        }
        this.QVd7WzeM -= gulrxr.ezDzCv6;
        if (opqp8z.l844Z == gulrxr) {
            opqp8z.l844Z = null;
        }
    }

    public final void ul9uLJUM(opqP8Z opqp8z, guLrxr gulrxr, yNf4kkN ynf4kkn, CxyMMlU[] cxyMMlUArr, float[] fArr, float f, float f2, float f3, float f4, List list) {
        GLRender_DoSOwRon doSOwRon;
        G47j96X g47j96X;
        char c;
        char c2;
        GLRender_DoSOwRon doSOwRon2;
        Bitmap bitmap;
        ArrayList arrayList;
        L5V0TO3 ezDzCv6 = ynf4kkn.ezDzCv6();
        if (ezDzCv6 == null || (doSOwRon = this.ul9uLJUM.UgSSdblux) == null) {
            return;
        }
        List list2 = gulrxr.pCMOplmOO;
        List rGxYDgGQl = Graphics_lc1.rGxYDgGQl(Math.min(list2.size(), cxyMMlUArr.length), new pck673Gn(list2, 8), new pck673Gn(list2, 9), new pck673Gn(list2, 10), new pck673Gn(list2, 11), new Graphics_HFC7p(cxyMMlUArr, 14, list2));
        List HFMOOd6dn = Graphics_lc1.HFMOOd6dn(rGxYDgGQl, ezDzCv6, this.ezDzCv6.nRQYckxJL);
        if (HFMOOd6dn.isEmpty()) {
            g47j96X = null;
        } else {
            Iterator it = HFMOOd6dn.iterator();
            if (!it.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return;
            }
            float f5 = ((G47j96X) it.next()).f6rOkeW;
            while (it.hasNext()) {
                f5 = Math.min(f5, ((G47j96X) it.next()).f6rOkeW);
            }
            Iterator it2 = HFMOOd6dn.iterator();
            if (!it2.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return;
            }
            float f6 = ((G47j96X) it2.next()).whjgU;
            while (it2.hasNext()) {
                f6 = Math.min(f6, ((G47j96X) it2.next()).whjgU);
            }
            Iterator it3 = HFMOOd6dn.iterator();
            if (!it3.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return;
            }
            float UI_f7 = ((G47j96X) it3.next()).ezDzCv6;
            while (it3.hasNext()) {
                UI_f7 = Math.max(UI_f7, ((G47j96X) it3.next()).ezDzCv6);
            }
            Iterator it4 = HFMOOd6dn.iterator();
            if (!it4.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return;
            }
            float f8 = ((G47j96X) it4.next()).ul9uLJUM;
            while (it4.hasNext()) {
                f8 = Math.max(f8, ((G47j96X) it4.next()).ul9uLJUM);
            }
            g47j96X = new G47j96X(f5, f6, UI_f7, f8);
        }
        if (g47j96X == null) {
            return;
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f4, 0.05f, 8.0f);
        int hashCode = ((ezDzCv6.hashCode() + (rGxYDgGQl.hashCode() * 31)) * 31) + ((int) (1000.0f * j8bBm6Bc));
        if (opqp8z.ADIKda != hashCode || opqp8z.pCMOplmOO == 0) {
            OEaAD LjzdkTaiR = Graphics_lc1.LjzdkTaiR(HFMOOd6dn, ezDzCv6, this.ezDzCv6.nRQYckxJL);
            if (LjzdkTaiR == null) {
                return;
            }
            float Ads_f9 = 1.0f / j8bBm6Bc;
            c = 3;
            c2 = 2;
            float f10 = 2.0f * Ads_f9;
            float f11 = (g47j96X.ezDzCv6 - g47j96X.f6rOkeW) + f10;
            float f12 = (g47j96X.ul9uLJUM - g47j96X.whjgU) + f10;
            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(f11 * j8bBm6Bc), 1, 4096);
            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(j8bBm6Bc * f12), 1, 4096);
            doSOwRon2 = doSOwRon;
            int i = (int) ezDzCv6.whjgU;
            float f13 = Nz1TwXGk / f11;
            float f14 = Nz1TwXGk2 / f12;
            float f15 = -(g47j96X.f6rOkeW - Ads_f9);
            float f16 = -(g47j96X.whjgU - Ads_f9);
            try {
                bitmap = Bitmap.createBitmap(Nz1TwXGk, Nz1TwXGk2, Bitmap.Config.ARGB_8888);
                bitmap.getClass();
            } catch (Throwable unused) {
                bitmap = null;
            }
            try {
                Canvas canvas = new Canvas(bitmap);
                canvas.scale(f13, f14);
                canvas.translate(f15, f16);
                Path path = LjzdkTaiR.f6rOkeW;
                Paint paint = new Paint(1);
                paint.setColor(i);
                canvas.drawPath(path, paint);
                if (bitmap == null) {
                    return;
                }
                try {
                    int i2 = opqp8z.pCMOplmOO;
                    if (i2 != 0) {
                        this.l844Z.whjgU(1, new int[]{i2});
                    }
                    opqp8z.pCMOplmOO = this.l844Z.QVd7WzeM(bitmap, false);
                    bitmap.recycle();
                    opqp8z.ADIKda = hashCode;
                    float[] fArr2 = opqp8z.AAWjF6fH;
                    fArr2[0] = g47j96X.f6rOkeW - Ads_f9;
                    fArr2[1] = g47j96X.whjgU - Ads_f9;
                    fArr2[2] = f11;
                    fArr2[3] = f12;
                } catch (Throwable th) {
                    throw th;
                }
            } finally {
                bitmap.recycle();
            }
        } else {
            doSOwRon2 = doSOwRon;
            c = 3;
            c2 = 2;
        }
        if (opqp8z.pCMOplmOO == 0) {
            return;
        }
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = opqp8z.AAWjF6fH;
        Matrix.translateM(fArr3, 0, f2 + fArr4[0], f3 + fArr4[1], TimelineKeyframeEngine.ezDzCv6);
        float[] fArr5 = opqp8z.AAWjF6fH;
        Matrix.scaleM(fArr3, 0, fArr5[c2], fArr5[c], 1.0f);
        float[] fArr6 = new float[16];
        Matrix.multiplyMM(fArr6, 0, fArr, 0, fArr3, 0);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((J9QzZ) it5.next()).ezDzCv6(fArr3[0], fArr3[4], fArr3[12], fArr3[1], fArr3[5], fArr3[13]));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        whjgU(this, doSOwRon2, opqp8z.pCMOplmOO, fArr6, this.l844Z.AAWjF6fH, f, yd76zTXPk.whjgU, arrayList, 256);
    }
}
