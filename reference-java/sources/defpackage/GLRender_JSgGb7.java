package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.SystemClock;
import android.os.Trace;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.style.LayerStyleManager;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_JSgGb7 {
    public final GLRender_Yh9SB1 AAWjF6fH;
    public final ConcurrentHashMap.KeySetView ABtCvv;
    public final tw5kSC8X ADIKda;
    public uJBfz2bD BeCsUfuE;
    public GLRender_Cttwo DeqBrqJkz;
    public final GLRender_qv0 ETXmI;
    public final HashMap EdgpIq;
    public final GLRender_co48WC HFMOOd6dn;
    public final HashMap HyZdy;
    public int IexGxNR;
    public final int JDp16;
    public final GLRender_OJUnVTXYQ K9OlLG;
    public final HashSet LjzdkTaiR;
    public final g6 LyrUgTu;
    public long NypfFTf;
    public int Nz1TwXGk;
    public final float[] O6GpiiET;
    public final UI_ld9AgrP2i QVd7WzeM;
    public final GLRender_lntaN UgSSdblux;
    public final HashMap UhKhm3qDn;
    public final igY21M VqSO4Lt;
    public List YjE2wtb2;
    public final Z75PQZ efpUr;
    public final xuhRWx0Hg ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public final ArrayList j8bBm6Bc;
    public final HashMap jFnKp;
    public final HashMap kYyJL6z;
    public final GLRender_GX4rmNf l844Z;
    public final ArrayList lfEweIeJ;
    public final DAfRLw nccOKIk2y;
    public final HashMap nxY6Wnl;
    public final GLRender_QLRQuka pCMOplmOO;
    public final HashSet qLct9R1Ik;
    public final ArrayList rDKpR1;
    public final HashSet rGxYDgGQl;
    public GLRender_J9W19SVh rj2oTU;
    public final DAfRLw u7AVZt5;
    public final HashMap udFZ2CUi;
    public final gRCyGQy ul9uLJUM;
    public long v1apS;
    public final HashMap vnhhF08tq;
    public final HashMap w1oFEcp8;
    public String wDcZsq;
    public final HashMap wG8XtF;
    public final UI_UCRH6ME wZgCypW;
    public final GLRender_iAknp whjgU;
    public final Ads_rg0 yzolvGg;

    public GLRender_JSgGb7(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xuhRWx0Hg xuhrwx0hg, gRCyGQy grcygqy, GLRender_GX4rmNf gX4rmNf, GLRender_lntaN lntan, GLRender_co48WC co48wc, GLRender_QLRQuka qLRQuka, tw5kSC8X tw5ksc8x, xPgZWIjS xpgzwijs, GLRender_Yh9SB1 yh9SB1, UI_ld9AgrP2i ld9agrp2i, GLRender_qv0 qv0Var, Ads_rg0 rg0Var, g6 g6Var, UI_UCRH6ME ucrh6me, GLRender_OJUnVTXYQ oJUnVTXYQ, igY21M igy21m) {
        iaknp.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = iaknp;
        this.ezDzCv6 = xuhrwx0hg;
        this.ul9uLJUM = grcygqy;
        this.l844Z = gX4rmNf;
        this.UgSSdblux = lntan;
        this.HFMOOd6dn = co48wc;
        this.pCMOplmOO = qLRQuka;
        this.ADIKda = tw5ksc8x;
        this.AAWjF6fH = yh9SB1;
        this.QVd7WzeM = ld9agrp2i;
        this.ETXmI = qv0Var;
        this.yzolvGg = rg0Var;
        this.LyrUgTu = g6Var;
        this.wZgCypW = ucrh6me;
        this.K9OlLG = oJUnVTXYQ;
        this.VqSO4Lt = igy21m;
        this.qLct9R1Ik = new HashSet();
        this.rGxYDgGQl = new HashSet();
        this.O6GpiiET = new float[16];
        this.LjzdkTaiR = new HashSet();
        this.kYyJL6z = new HashMap();
        GLRender_c5QDGXyih c5qdgxyih = new GLRender_c5QDGXyih(this, 0);
        JLpte67F jLpte67F = JLpte67F.QVd7WzeM;
        this.u7AVZt5 = EffectDef_t4.qLct9R1Ik(jLpte67F, c5qdgxyih);
        int i = 1;
        this.nccOKIk2y = EffectDef_t4.qLct9R1Ik(jLpte67F, new GLRender_c5QDGXyih(this, i));
        this.efpUr = new Z75PQZ(0);
        this.wG8XtF = new HashMap();
        this.YjE2wtb2 = iSrlW8ZYG.ADIKda;
        this.JDp16 = 4;
        this.rDKpR1 = new ArrayList();
        this.lfEweIeJ = new ArrayList();
        this.j8bBm6Bc = new ArrayList();
        this.BeCsUfuE = new uJBfz2bD(67108864L, new TgrhhHzO4(this, i));
        this.jFnKp = new HashMap();
        this.HyZdy = new HashMap();
        this.nxY6Wnl = new HashMap();
        this.vnhhF08tq = new HashMap();
        this.udFZ2CUi = new HashMap();
        this.w1oFEcp8 = new HashMap();
        this.UhKhm3qDn = new HashMap();
        this.EdgpIq = new HashMap();
        ConcurrentHashMap.KeySetView newKeySet = ConcurrentHashMap.newKeySet();
        newKeySet.getClass();
        this.ABtCvv = newKeySet;
    }

    public static final void AAWjF6fH(HashSet hashSet, Map map, long j, long j2, ArrayList arrayList, List list, wrznDVW wrzndvw) {
        long j3 = j2;
        ArrayList arrayList2 = arrayList;
        String str = wrzndvw.f6rOkeW;
        if (hashSet.add(str)) {
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            if (bR5hKZl9 instanceof p1HJVeMJ1) {
                return;
            }
            if (!(bR5hKZl9 instanceof WqvhZ9)) {
                if (EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE) || !wrzndvw.K9OlLG(j, j3)) {
                    return;
                }
                arrayList2.add(wrzndvw);
                return;
            }
            if (EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE) || !wrzndvw.K9OlLG(j, j3)) {
                return;
            }
            if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                arrayList2.add(wrzndvw);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, str)) {
                    arrayList3.add(obj);
                }
            }
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                AAWjF6fH(hashSet, map, j, j3, arrayList2, list, (wrznDVW) arrayList3.get(i));
                j3 = j3;
                arrayList2 = arrayList2;
            }
        }
    }

    public static final void ADIKda(GLRender_JSgGb7 jSgGb7, int i) {
        jSgGb7.ezDzCv6.w1oFEcp8 = i;
    }

    public static final void DeqBrqJkz(List list, boolean Ads_z, GLRender_JSgGb7 jSgGb7, float f, qZUxm6b qzuxm6b, List list2, Map map, Map map2, float[] fArr, long j, long j2, Map map3, Map map4, int i, float f2, float f3, int i2, int i3) {
        float f4;
        qZUxm6b qzuxm6b2;
        float f5;
        qZUxm6b qzuxm6b3;
        if (Ads_z) {
            jSgGb7.ezDzCv6.jaf6vzc1U++;
        }
        try {
            float f6 = jSgGb7.ezDzCv6.NypfFTf;
            if (jSgGb7.AAWjF6fH.wG8XtF && f > 1.0f) {
                jSgGb7.ezDzCv6.NypfFTf *= f;
            }
            try {
                xuhRWx0Hg xuhrwx0hg = jSgGb7.ezDzCv6;
                qZUxm6b qzuxm6b4 = xuhrwx0hg.l844Z;
                xuhrwx0hg.l844Z = qzuxm6b;
                try {
                    Iterator it = list.subList(i2, i3).iterator();
                    while (it.hasNext()) {
                        try {
                            f5 = f6;
                            qzuxm6b3 = qzuxm6b4;
                        } catch (Throwable th) {
                            th = th;
                            f5 = f6;
                            qzuxm6b3 = qzuxm6b4;
                        }
                        try {
                            HyZdy(jSgGb7, list2, map, map2, fArr, j, j2, map3, map4, i, f2, f3, (NNs2qiH1) it.next());
                            f6 = f5;
                            qzuxm6b4 = qzuxm6b3;
                        } catch (Throwable th2) {
                            th = th2;
                            f4 = f5;
                            qzuxm6b2 = qzuxm6b3;
                            try {
                                jSgGb7.ezDzCv6.l844Z = qzuxm6b2;
                                throw th;
                            } catch (Throwable th3) {
                                th = th3;
                                jSgGb7.ezDzCv6.NypfFTf = f4;
                                throw th;
                            }
                        }
                    }
                    float UI_f7 = f6;
                    qZUxm6b qzuxm6b5 = qzuxm6b4;
                    try {
                        xuhRWx0Hg xuhrwx0hg2 = jSgGb7.ezDzCv6;
                        xuhrwx0hg2.l844Z = qzuxm6b5;
                        xuhrwx0hg2.NypfFTf = UI_f7;
                        if (Ads_z) {
                            xuhrwx0hg2.jaf6vzc1U--;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        f4 = UI_f7;
                        jSgGb7.ezDzCv6.NypfFTf = f4;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    qZUxm6b qzuxm6b6 = qzuxm6b4;
                    f4 = f6;
                    qzuxm6b2 = qzuxm6b6;
                }
            } catch (Throwable th6) {
                th = th6;
                f4 = f6;
            }
        } catch (Throwable th7) {
            if (Ads_z) {
                xuhRWx0Hg xuhrwx0hg3 = jSgGb7.ezDzCv6;
                xuhrwx0hg3.jaf6vzc1U--;
            }
            throw th7;
        }
    }

    public static final void HFMOOd6dn(GLRender_JSgGb7 jSgGb7, qZUxm6b qzuxm6b) {
        jSgGb7.ezDzCv6.l844Z = qzuxm6b;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HyZdy(GLRender_JSgGb7 jSgGb7, List list, Map map, Map map2, float[] fArr, long j, long j2, Map map3, Map map4, int i, float f, float f2, NNs2qiH1 nNs2qiH1) {
        List list2;
        Map map5;
        Map map6;
        float[] fArr2;
        long j3;
        long j4;
        Map map7;
        Map map8;
        int i2;
        NNs2qiH1 nNs2qiH12;
        qZUxm6b qzuxm6b;
        int i3;
        xuhRWx0Hg xuhrwx0hg;
        int i4;
        int i5;
        int i6;
        qZUxm6b qzuxm6b2;
        qZUxm6b qzuxm6b3;
        float[] LjzdkTaiR;
        GLRender_JSgGb7 jSgGb72 = jSgGb7;
        xuhRWx0Hg xuhrwx0hg2 = jSgGb72.ezDzCv6;
        GLRender_iAknp iaknp = jSgGb72.whjgU;
        qZUxm6b qzuxm6b4 = xuhrwx0hg2.l844Z;
        if (qzuxm6b4 != null) {
            float f3 = qzuxm6b4.whjgU;
            float f4 = qzuxm6b4.f6rOkeW;
            int i7 = qzuxm6b4.pCMOplmOO;
            int Ads_i8 = qzuxm6b4.ADIKda;
            int UI_i9 = qzuxm6b4.AAWjF6fH;
            int i10 = qzuxm6b4.HFMOOd6dn;
            if (!qzuxm6b4.yzolvGg) {
                if (!jSgGb72.SVzd8(nNs2qiH1.f6rOkeW, list, map, map2)) {
                    fArr2 = fArr;
                    j3 = j;
                    map5 = map;
                    list2 = list;
                    map6 = map2;
                    nNs2qiH12 = nNs2qiH1;
                    j4 = j2;
                    map7 = map3;
                    map8 = map4;
                    i2 = i;
                    vnhhF08tq(jSgGb72, j3, j4, list2, map7, map8, map6, map5, i2, nNs2qiH12, fArr2);
                }
                qZUxm6b qzuxm6b5 = xuhrwx0hg2.l844Z;
                xuhrwx0hg2.l844Z = null;
                try {
                    int i11 = UI_i9;
                    qzuxm6b = qzuxm6b5;
                    try {
                        float[] fOimT = jSgGb72.fOimT(Timeline_xc1.LjzdkTaiR(nNs2qiH1.f6rOkeW), map3, list, map, map2, jSgGb72.efpUr(), true);
                        xuhrwx0hg2.l844Z = qzuxm6b;
                        if (fOimT != null) {
                            float[] fArr3 = {Math.max(fOimT[0], f4), Math.max(fOimT[1], f3), Math.min(fOimT[2], f4 + qzuxm6b4.ezDzCv6), Math.min(fOimT[3], f3 + qzuxm6b4.ul9uLJUM)};
                            if (fArr3[2] > fArr3[0] && fArr3[3] > fArr3[1] && (LjzdkTaiR = EffectDef_AzTh91e.LjzdkTaiR(f, f2, fArr3)) != null) {
                                float f5 = Ads_i8 / f;
                                float f6 = i11 / f2;
                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(LjzdkTaiR[0] * f5) + i10, 0, Math.max(0, qzuxm6b4.l844Z - Ads_i8));
                                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(i7 - ModelVideoImportPipeline.JYycKj(LjzdkTaiR[1] * f6), 0, Math.max(0, qzuxm6b4.UgSSdblux - i11));
                                if (Nz1TwXGk == i10 && Nz1TwXGk2 == i7) {
                                    i5 = i7;
                                    i3 = i11;
                                    i6 = i10;
                                    xuhrwx0hg = xuhrwx0hg2;
                                    i4 = Ads_i8;
                                    qzuxm6b2 = null;
                                    if (qzuxm6b2 == null) {
                                    }
                                } else {
                                    int i12 = Nz1TwXGk - i10;
                                    int i13 = i7 - Nz1TwXGk2;
                                    float UI_f7 = (i12 / f5) + ((-f) / 2.0f);
                                    float f8 = ((-f2) / 2.0f) + (i13 / f6);
                                    int i14 = qzuxm6b4.ADIKda;
                                    int i15 = qzuxm6b4.AAWjF6fH;
                                    i5 = i7;
                                    i3 = i11;
                                    xuhrwx0hg = xuhrwx0hg2;
                                    i6 = i10;
                                    i4 = Ads_i8;
                                    qzuxm6b2 = new qZUxm6b(UI_f7, f8, f, f2, i14, i15, -i12, i13, i14, i15, f, f2, Nz1TwXGk, Nz1TwXGk2, true);
                                    if (qzuxm6b2 == null) {
                                        xuhRWx0Hg xuhrwx0hg3 = xuhrwx0hg;
                                        int[] iArr = new int[4];
                                        iaknp.getClass();
                                        GLES20.glGetIntegerv(2978, iArr, 0);
                                        iaknp.getClass();
                                        GLES20.glViewport(i6, i5, i4, i3);
                                        try {
                                            qZUxm6b qzuxm6b6 = xuhrwx0hg3.l844Z;
                                            xuhrwx0hg3.l844Z = null;
                                            try {
                                                vnhhF08tq(jSgGb7, j, j2, list, map3, map4, map2, map, i, nNs2qiH1, jSgGb7.efpUr());
                                                int i16 = iArr[0];
                                                int i17 = iArr[1];
                                                int i18 = iArr[2];
                                                int i19 = iArr[3];
                                                iaknp.getClass();
                                                GLES20.glViewport(i16, i17, i18, i19);
                                                return;
                                            } finally {
                                                xuhrwx0hg3.l844Z = qzuxm6b6;
                                            }
                                        } catch (Throwable th) {
                                            int i20 = iArr[0];
                                            int DataModel_i21 = iArr[1];
                                            int i22 = iArr[2];
                                            int i23 = iArr[3];
                                            iaknp.getClass();
                                            GLES20.glViewport(i20, DataModel_i21, i22, i23);
                                            throw th;
                                        }
                                    }
                                    int[] iArr2 = new int[4];
                                    iaknp.getClass();
                                    GLES20.glGetIntegerv(2978, iArr2, 0);
                                    int i24 = qzuxm6b2.QVd7WzeM;
                                    int i25 = qzuxm6b2.ETXmI;
                                    int i26 = qzuxm6b2.l844Z;
                                    int i27 = qzuxm6b2.UgSSdblux;
                                    iaknp.getClass();
                                    GLES20.glViewport(i24, i25, i26, i27);
                                    xuhRWx0Hg xuhrwx0hg4 = xuhrwx0hg;
                                    try {
                                        try {
                                            qZUxm6b qzuxm6b7 = xuhrwx0hg4.l844Z;
                                            xuhrwx0hg4.l844Z = qzuxm6b2;
                                            try {
                                                qzuxm6b3 = qzuxm6b7;
                                                try {
                                                    vnhhF08tq(jSgGb7, j, j2, list, map3, map4, map2, map, i, nNs2qiH1, qzuxm6b2.whjgU(jSgGb7.efpUr()));
                                                    xuhrwx0hg4.l844Z = qzuxm6b3;
                                                    int i28 = iArr2[0];
                                                    int i29 = iArr2[1];
                                                    int i30 = iArr2[2];
                                                    int i31 = iArr2[3];
                                                    iaknp.getClass();
                                                    GLES20.glViewport(i28, i29, i30, i31);
                                                    return;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    xuhrwx0hg4.l844Z = qzuxm6b3;
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                qzuxm6b3 = qzuxm6b7;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            i11 = 0;
                                            int i32 = iArr2[i11];
                                            int i33 = iArr2[1];
                                            int i34 = iArr2[2];
                                            int i35 = iArr2[3];
                                            iaknp.getClass();
                                            GLES20.glViewport(i32, i33, i34, i35);
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        int i322 = iArr2[i11];
                                        int i332 = iArr2[1];
                                        int i342 = iArr2[2];
                                        int i352 = iArr2[3];
                                        iaknp.getClass();
                                        GLES20.glViewport(i322, i332, i342, i352);
                                        throw th;
                                    }
                                }
                            }
                        }
                        i3 = i11;
                        xuhrwx0hg = xuhrwx0hg2;
                        i4 = Ads_i8;
                        i5 = i7;
                        i6 = i10;
                        qzuxm6b2 = null;
                        if (qzuxm6b2 == null) {
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        xuhrwx0hg2.l844Z = qzuxm6b;
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    qzuxm6b = qzuxm6b5;
                }
            }
        }
        jSgGb72 = jSgGb7;
        list2 = list;
        map5 = map;
        map6 = map2;
        fArr2 = fArr;
        j3 = j;
        j4 = j2;
        map7 = map3;
        map8 = map4;
        i2 = i;
        nNs2qiH12 = nNs2qiH1;
        vnhhF08tq(jSgGb72, j3, j4, list2, map7, map8, map6, map5, i2, nNs2qiH12, fArr2);
    }

    public static int Iae6nVod2(wrznDVW wrzndvw, Map map) {
        DSuqhX dSuqhX;
        if ((wrzndvw.ul9uLJUM instanceof WqvhZ9) || (dSuqhX = (DSuqhX) map.get(wrzndvw.f6rOkeW)) == null) {
            return 0;
        }
        return dSuqhX.ul9uLJUM;
    }

    public static final float[] Jtx7w0m(float f, float f2, float[] fArr, float[] fArr2) {
        float[][] fArr3 = xuhRWx0Hg.Iae6nVod2;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        float f6 = -3.4028235E38f;
        boolean Ads_z = false;
        for (int i = 0; i < 4; i++) {
            float[] fArr4 = fArr3[i];
            fArr4.getClass();
            Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr4, 0);
            float UI_f7 = fArr[3];
            if (UI_f7 > 1.0E-6f) {
                float f8 = ((fArr[0] / UI_f7) * f) / 2.0f;
                float Ads_f9 = (((-fArr[1]) / UI_f7) * f2) / 2.0f;
                if (Math.abs(f8) <= Float.MAX_VALUE && Math.abs(Ads_f9) <= Float.MAX_VALUE) {
                    if (f8 < f4) {
                        f4 = f8;
                    }
                    if (f8 > f3) {
                        f3 = f8;
                    }
                    if (Ads_f9 < f5) {
                        f5 = Ads_f9;
                    }
                    if (Ads_f9 > f6) {
                        f6 = Ads_f9;
                    }
                    Ads_z = true;
                }
            }
        }
        if (Ads_z) {
            return new float[]{f4, f5, f3, f6};
        }
        return null;
    }

    public static final boolean QVd7WzeM(wrznDVW wrzndvw) {
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (!(bR5hKZl9 instanceof yNf4kkN)) {
            return false;
        }
        List list = ((yNf4kkN) bR5hKZl9).LyrUgTu;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Timeline_xsf5Ve8AE) it.next()).ul9uLJUM) {
                return true;
            }
        }
        return false;
    }

    public static int Rp8Yo(GLRender_JSgGb7 jSgGb7, List list, float[] fArr, int i, int i2, FvZMtrYmJ fvZMtrYmJ, int i3, int i4, int i5, float[] fArr2, int i6, boolean Ads_z, int i7, Float f, V0kqJS v0kqJS, float[] fArr3, float[] fArr4, int Ads_i8, float[] fArr5, String str, int UI_i9) {
        return jSgGb7.UgSSdblux.VIhQS3(list, fArr, i, i2, fvZMtrYmJ, i3, i4, i5, fArr2, i6, Ads_z, (UI_i9 & 2048) == 0, (UI_i9 & 4096) != 0 ? -1 : i7, (UI_i9 & 8192) != 0 ? null : f, v0kqJS, (32768 & UI_i9) != 0 ? null : fArr3, fArr4, (131072 & UI_i9) != 0 ? 0 : Ads_i8, (UI_i9 & 262144) != 0 ? null : fArr5, str);
    }

    public static final void UgSSdblux(GLRender_JSgGb7 jSgGb7, z47OdpLL4 z47odpll4) {
        jSgGb7.ezDzCv6.WfEYtijf = z47odpll4;
    }

    public static final ArrayList WAs82OgJ(wrznDVW wrzndvw, float f, float[] fArr, GLRender_JSgGb7 jSgGb7, ArrayList arrayList, long j) {
        float f2 = (j - wrzndvw.pCMOplmOO) / 1000.0f;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[3];
        Float vMWSEP5G = vgE25n5N.vMWSEP5G(22, fArr);
        float floatValue = vMWSEP5G != null ? vMWSEP5G.floatValue() : jSgGb7.ezDzCv6.f6rOkeW.f6rOkeW;
        Float vMWSEP5G2 = vgE25n5N.vMWSEP5G(23, fArr);
        return Timeline_vOY1MgJ.UhKhm3qDn(arrayList, f2, f, f3, f4, f5, f6, fArr, floatValue, vMWSEP5G2 != null ? vMWSEP5G2.floatValue() : jSgGb7.ezDzCv6.f6rOkeW.whjgU, jSgGb7.ezDzCv6.f6rOkeW.f6rOkeW, jSgGb7.ezDzCv6.f6rOkeW.whjgU, jSgGb7.ezDzCv6.f6rOkeW.ezDzCv6, true);
    }

    public static /* synthetic */ ynJCihk5 YjE2wtb2(GLRender_JSgGb7 jSgGb7, wrznDVW wrzndvw, Map map, float[] fArr, float f, float f2, boolean Ads_z, float[] fArr2) {
        return jSgGb7.wG8XtF(wrzndvw, map, fArr, f, f2, Ads_z, fArr2, true, null);
    }

    public static int eV98xC0(float f) {
        return (int) Math.ceil(f - 0.001f);
    }

    public static final DataModel_yluye ezDzCv6(GLRender_JSgGb7 jSgGb7) {
        return jSgGb7.ezDzCv6.rGxYDgGQl;
    }

    public static final ixiNe f6rOkeW(GLRender_JSgGb7 jSgGb7) {
        return jSgGb7.ezDzCv6.whjgU;
    }

    public static final void hnbcH(DataModel_xFIPftT xfipftt, GLRender_JSgGb7 jSgGb7, Map map, Map map2, Map map3, long j, List list, Map map4, long j2, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            xfipftt.ADIKda = jSgGb7.AAWjF6fH.O6GpiiET(xfipftt.ADIKda, wrzndvw, map, map2, map3, j);
            if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    wrznDVW wrzndvw2 = (wrznDVW) obj;
                    if (EffectDef_kpF3wsvz.efpUr(wrzndvw2.AAWjF6fH, wrzndvw.f6rOkeW) && !EffectDef_kpF3wsvz.efpUr(map4.get(wrzndvw2.f6rOkeW), Boolean.FALSE) && wrzndvw2.K9OlLG(j, j2)) {
                        arrayList.add(obj);
                    }
                }
                hnbcH(xfipftt, jSgGb7, map, map2, map3, j, list, map4, j2, arrayList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final boolean jFnKp(DataModel_yluye yluyeVar, wrznDVW wrzndvw, GLRender_JSgGb7 jSgGb7, Map map, qZUxm6b qzuxm6b, qZUxm6b qzuxm6b2, float f, float f2, boolean Ads_z, boolean z2, boolean z3, List list, m9fuUr m9fuur, float f3, float f4, float[] fArr, int i, int i2, int i3, int i4, Map map2, long j, ArrayList arrayList, List list2, float[] fArr2, Map map3) {
        float f5;
        float f6;
        float UI_f7;
        float f8;
        ?? r21;
        boolean Ads_z4;
        float[] KGq6Kc274;
        GLRender_lv1 lv1Var;
        float[] IlzY9q;
        float[] fArr3;
        boolean z5;
        GLRender_lv1 lv1Var2;
        wrznDVW wrzndvw2;
        GLRender_JSgGb7 jSgGb72;
        boolean z6;
        float Ads_f9;
        float[] fArr4;
        Map map4;
        float f10;
        GLRender_JSgGb7 jSgGb73 = jSgGb7;
        if (yluyeVar == null || pE6DD.UgSSdblux(wrzndvw) || !jSgGb73.ezDzCv6.rj2oTU.containsKey(wrzndvw.f6rOkeW)) {
            return false;
        }
        List list3 = (List) map.get(wrzndvw.f6rOkeW);
        if (list3 == null) {
            list3 = iSrlW8ZYG.ADIKda;
        }
        boolean z7 = (list3.isEmpty() && qzuxm6b == null) ? false : true;
        if (qzuxm6b2 != null) {
            f6 = qzuxm6b2.f6rOkeW;
            f5 = f;
        } else {
            f5 = f;
            f6 = (-f5) / 2.0f;
        }
        if (qzuxm6b2 != null) {
            f8 = qzuxm6b2.whjgU;
            UI_f7 = f2;
        } else {
            UI_f7 = f2;
            f8 = (-UI_f7) / 2.0f;
        }
        float f11 = f8;
        float f12 = qzuxm6b2 != null ? qzuxm6b2.ezDzCv6 : f5;
        float f13 = qzuxm6b2 != null ? qzuxm6b2.ul9uLJUM : UI_f7;
        if (list3.isEmpty()) {
            KGq6Kc274 = xuhRWx0Hg.xBmcM;
            r21 = 1;
            lv1Var = null;
            Ads_z4 = false;
        } else {
            xuhRWx0Hg xuhrwx0hg = jSgGb73.ezDzCv6;
            qZUxm6b qzuxm6b3 = xuhrwx0hg.l844Z;
            if (Ads_z) {
                xuhrwx0hg.l844Z = qzuxm6b2;
                try {
                    float[] KGq6Kc2742 = jSgGb73.KGq6Kc274(arrayList, map2, list2, fArr2, map3, false);
                    jSgGb73.ezDzCv6.l844Z = qzuxm6b3;
                    KGq6Kc274 = KGq6Kc2742;
                    r21 = 1;
                    Ads_z4 = false;
                } finally {
                }
            } else {
                xuhrwx0hg.l844Z = qzuxm6b2;
                try {
                    ixiNe ixine = xuhrwx0hg.whjgU;
                    DataModel_yluye yluyeVar2 = xuhrwx0hg.rGxYDgGQl;
                    xuhRWx0Hg xuhrwx0hg2 = jSgGb73.ezDzCv6;
                    z47OdpLL4 z47odpll4 = xuhrwx0hg2.WfEYtijf;
                    xuhrwx0hg2.qLct9R1Ik(ixiNe.ADIKda);
                    jSgGb73.ezDzCv6.rGxYDgGQl = null;
                    xuhRWx0Hg xuhrwx0hg3 = jSgGb73.ezDzCv6;
                    xuhrwx0hg3.WfEYtijf = null;
                    xuhrwx0hg3.w1oFEcp8++;
                    r21 = 1;
                    Ads_z4 = false;
                    try {
                        KGq6Kc274 = jSgGb73.KGq6Kc274(arrayList, map2, list2, fArr2, map3, false);
                        jSgGb73.ezDzCv6.l844Z = qzuxm6b3;
                    } finally {
                        xuhRWx0Hg xuhrwx0hg4 = jSgGb73.ezDzCv6;
                        xuhrwx0hg4.w1oFEcp8--;
                        jSgGb73.ubMtR(ixine);
                        jSgGb73.ezDzCv6.rGxYDgGQl = yluyeVar2;
                        jSgGb73.ezDzCv6.WfEYtijf = z47odpll4;
                    }
                } finally {
                }
            }
            if (KGq6Kc274 == null) {
                KGq6Kc274 = xuhRWx0Hg.xBmcM;
            }
            ?? r5 = (z2 || z3 || list != null) ? r21 : Ads_z4 ? 1 : 0;
            if (z2) {
                lv1Var = null;
                IlzY9q = Graphics_yhKfRoIU.RJNeFuOXC(jSgGb73.ezDzCv6.v1apS(jSgGb73.ezDzCv6.f6rOkeW), m9fuur, f6, f11, f12, f13, f3, f4);
            } else {
                lv1Var = null;
                IlzY9q = r5 != 0 ? Graphics_yhKfRoIU.IlzY9q(fArr, m9fuur, f6, f11, f12, f13, f3, f4) : jSgGb73.ezDzCv6.nccOKIk2y;
            }
            if (r5 != 0) {
                KGq6Kc274 = jSgGb73.hRCPsn(KGq6Kc274, IlzY9q);
            }
        }
        xuhRWx0Hg xuhrwx0hg5 = jSgGb73.ezDzCv6;
        int i5 = xuhrwx0hg5.UgSSdblux;
        int i6 = xuhrwx0hg5.HFMOOd6dn;
        try {
            xuhrwx0hg5.UgSSdblux = z7 ? i : i2;
            xuhrwx0hg5.HFMOOd6dn = z7 ? i3 : i4;
            fArr3 = new float[4];
            fArr3[Ads_z4 ? 1 : 0] = f6;
            fArr3[r21] = f11;
            fArr3[2] = f12;
            fArr3[3] = f13;
            z5 = !z7;
            if (z7) {
                try {
                    lv1Var2 = jSgGb73.xBmcM(wrzndvw, list3, j, KGq6Kc274);
                    wrzndvw2 = wrzndvw;
                    jSgGb72 = jSgGb7;
                    z6 = z2;
                    Ads_f9 = f3;
                    f10 = f4;
                    fArr4 = fArr;
                    map4 = map2;
                } catch (Throwable th) {
                    th = th;
                    jSgGb73 = jSgGb7;
                    xuhRWx0Hg xuhrwx0hg6 = jSgGb73.ezDzCv6;
                    xuhrwx0hg6.UgSSdblux = i5;
                    xuhrwx0hg6.HFMOOd6dn = i6;
                    throw th;
                }
            } else {
                lv1Var2 = lv1Var;
                wrzndvw2 = wrzndvw;
                jSgGb72 = jSgGb7;
                z6 = z2;
                Ads_f9 = f3;
                fArr4 = fArr;
                map4 = map2;
                f10 = f4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ynJCihk5 wG8XtF = jSgGb72.wG8XtF(wrzndvw2, map4, fArr4, Ads_f9, f10, z6, fArr3, z5, lv1Var2);
            GLRender_JSgGb7 jSgGb74 = jSgGb72;
            if (wG8XtF != null) {
                Ads_z4 = r21;
            }
            xuhRWx0Hg xuhrwx0hg7 = jSgGb74.ezDzCv6;
            xuhrwx0hg7.UgSSdblux = i5;
            xuhrwx0hg7.HFMOOd6dn = i6;
            return Ads_z4;
        } catch (Throwable th3) {
            th = th3;
            jSgGb73 = jSgGb72;
            xuhRWx0Hg xuhrwx0hg62 = jSgGb73.ezDzCv6;
            xuhrwx0hg62.UgSSdblux = i5;
            xuhrwx0hg62.HFMOOd6dn = i6;
            throw th;
        }
    }

    public static void lfEweIeJ(GLRender_JSgGb7 jSgGb7, GLRender_DoSOwRon doSOwRon, int i, float[] fArr, float[] fArr2, float f, FloatBuffer floatBuffer, List list, int i2) {
        jSgGb7.l844Z.ezDzCv6(doSOwRon, 3553, i, fArr, fArr2, f, floatBuffer, (i2 & Token.CATCH) != 0 ? null : list, 0);
    }

    public static /* synthetic */ void nxY6Wnl(List list, boolean Ads_z, GLRender_JSgGb7 jSgGb7, float f, qZUxm6b qzuxm6b, List list2, Map map, Map map2, float[] fArr, long j, long j2, Map map3, Map map4, int i, float f2, float f3, int i2, int i3) {
        DeqBrqJkz(list, Ads_z, jSgGb7, f, qzuxm6b, list2, map, map2, fArr, j, j2, map3, map4, i, f2, f3, (i3 & 262144) != 0 ? 0 : i2, list.size());
    }

    public static /* synthetic */ DataModel_yluye oi1me3gJ(GLRender_JSgGb7 jSgGb7, int i, int i2, int i3) {
        return jSgGb7.rinpGNjq6(i, i2, i3, false);
    }

    public static final void pCMOplmOO(GLRender_JSgGb7 jSgGb7, DataModel_yluye yluyeVar) {
        jSgGb7.ezDzCv6.rGxYDgGQl = yluyeVar;
    }

    public static float[] qLct9R1Ik(float[] fArr) {
        float f;
        float f2;
        float f3;
        int efpUr = EffectDef_P7QN3tBz.efpUr(0, fArr.length - 1, 2);
        float f4 = Float.MAX_VALUE;
        if (efpUr >= 0) {
            int i = 0;
            f = -3.4028235E38f;
            f2 = -3.4028235E38f;
            f3 = Float.MAX_VALUE;
            while (true) {
                float f5 = fArr[i];
                if (f5 < f4) {
                    f4 = f5;
                }
                if (f5 > f) {
                    f = f5;
                }
                float f6 = fArr[i + 1];
                if (f6 < f3) {
                    f3 = f6;
                }
                if (f6 > f2) {
                    f2 = f6;
                }
                if (i == efpUr) {
                    break;
                }
                i += 2;
            }
        } else {
            f = -3.4028235E38f;
            f2 = -3.4028235E38f;
            f3 = Float.MAX_VALUE;
        }
        return new float[]{f4, f3, f, f2};
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float[] rhcemTaC(Map map, GLRender_JSgGb7 jSgGb7, float f, float f2, List list, Map map2, Map map3, float[] fArr, float[] fArr2, wrznDVW wrzndvw, boolean Ads_z) {
        float[] i7GiwZz;
        Map map4;
        boolean z2;
        lfRFENUDn lfrfenudn;
        char c;
        char c2;
        List list2;
        int i;
        float[] fArr3;
        Map map5;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        m9fuUr m9fuur2 = m9fuur;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        if (bR5hKZl9 instanceof uPkbNEF) {
            return EffectDef_AzTh91e.ETXmI(jSgGb7.pKfbhz1(wrzndvw, ((uPkbNEF) bR5hKZl9).f6rOkeW), m9fuur2, f, f2, jSgGb7.ezDzCv6.whjgU);
        }
        if (bR5hKZl9 instanceof WqvhZ9) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, wrzndvw.f6rOkeW)) {
                    arrayList.add(obj);
                }
            }
            lfRFENUDn lfrfenudn2 = new lfRFENUDn(arrayList);
            if (EffectDef_VVuLd.wDcZsq(wrzndvw) && (i7GiwZz = jSgGb7.i7GiwZz(wrzndvw, jSgGb7.ezDzCv6.Je7HgT)) != null) {
                float f3 = f / 2.0f;
                float f4 = f2 / 2.0f;
                float[] fArr7 = {i7GiwZz[0] - f3, i7GiwZz[1] - f4, i7GiwZz[2] - f3, i7GiwZz[3] - f4};
                map4 = map3;
                z2 = Ads_z;
                lfrfenudn = lfrfenudn2;
                c = 3;
                c2 = 2;
                list2 = list;
                i = 4;
                fArr3 = fArr7;
                map5 = map2;
                fArr4 = fArr;
            } else {
                map4 = map3;
                fArr4 = fArr;
                z2 = Ads_z;
                lfrfenudn = lfrfenudn2;
                c = 3;
                c2 = 2;
                fArr3 = null;
                list2 = list;
                i = 4;
                map5 = map2;
            }
            float[] fOimT = jSgGb7.fOimT(lfrfenudn, map, list2, map5, map4, fArr4, z2);
            if (fOimT == null) {
                if (fArr3 != null) {
                    fArr5 = Arrays.copyOf(fArr3, fArr3.length);
                } else {
                    fArr6 = null;
                    if (fArr6 != null) {
                        if (m9fuur2.f6rOkeW == TimelineKeyframeEngine.ezDzCv6 && m9fuur2.whjgU == TimelineKeyframeEngine.ezDzCv6 && m9fuur2.l844Z == TimelineKeyframeEngine.ezDzCv6 && m9fuur2.ezDzCv6 == 1.0f && m9fuur2.ul9uLJUM == 1.0f) {
                            return fArr6;
                        }
                        float[] y5Wb1RRUB = jSgGb7.y5Wb1RRUB(lfrfenudn, map, list, map3, false);
                        float AAWjF6fH = pE6DD.AAWjF6fH(wrzndvw, y5Wb1RRUB, f / 2.0f);
                        float QVd7WzeM = pE6DD.QVd7WzeM(wrzndvw, y5Wb1RRUB, f2 / 2.0f);
                        float f5 = fArr6[0];
                        float f6 = fArr6[1];
                        return Jtx7w0m(f, f2, fArr2, Graphics_yhKfRoIU.IlzY9q(fArr, m9fuur2, f5, f6, fArr6[c2] - f5, fArr6[c] - f6, AAWjF6fH, QVd7WzeM));
                    }
                }
            } else if (fArr3 == null) {
                fArr5 = Arrays.copyOf(fOimT, fOimT.length);
            } else {
                fArr5 = new float[i];
                fArr5[0] = Math.min(fOimT[0], fArr3[0]);
                fArr5[1] = Math.min(fOimT[1], fArr3[1]);
                fArr5[c2] = Math.max(fOimT[c2], fArr3[c2]);
                fArr5[c] = Math.max(fOimT[c], fArr3[c]);
            }
            fArr6 = fArr5;
            if (fArr6 != null) {
            }
        } else {
            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
            if (f6rOkeW.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                float VlVBNV4cW = Ads_z ? 0.0f : jSgGb7.VlVBNV4cW(wrzndvw, (int) f6rOkeW.whjgU(), (int) f6rOkeW.f6rOkeW());
                float[][] fArr8 = xuhRWx0Hg.Iae6nVod2;
                float[] i7GiwZz2 = UI_s6jImW7A.LyrUgTu(wrzndvw) ? jSgGb7.i7GiwZz(wrzndvw, jSgGb7.ezDzCv6.Je7HgT) : null;
                float UI_f7 = i7GiwZz2 != null ? i7GiwZz2[0] : -VlVBNV4cW;
                float f8 = i7GiwZz2 != null ? i7GiwZz2[1] : -VlVBNV4cW;
                float whjgU = i7GiwZz2 != null ? i7GiwZz2[2] - i7GiwZz2[0] : f6rOkeW.whjgU() + (2.0f * VlVBNV4cW);
                float f6rOkeW2 = i7GiwZz2 != null ? i7GiwZz2[3] - i7GiwZz2[1] : (2.0f * VlVBNV4cW) + f6rOkeW.f6rOkeW();
                return Jtx7w0m(f, f2, fArr2, wrzndvw.ETXmI ? Graphics_yhKfRoIU.krCyMP(jSgGb7.ezDzCv6.v1apS(jSgGb7.ezDzCv6.f6rOkeW), m9fuur2, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), UI_f7, f8, whjgU, f6rOkeW2) : Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur2, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), UI_f7, f8, whjgU, f6rOkeW2));
            }
        }
        return null;
    }

    public static final int ul9uLJUM(GLRender_JSgGb7 jSgGb7) {
        return jSgGb7.ezDzCv6.w1oFEcp8;
    }

    public static Map v1apS(List list, Map map) {
        DSuqhX dSuqhX;
        if (!map.isEmpty()) {
            Iterator it = list.iterator();
            HashMap hashMap = null;
            while (it.hasNext()) {
                wrznDVW wrzndvw = (wrznDVW) it.next();
                String str = wrzndvw.f6rOkeW;
                str.getClass();
                String substring = str.startsWith("⧉clip:") ? str.substring(6) : null;
                if (substring != null && (dSuqhX = (DSuqhX) map.get(substring)) != null) {
                    if (hashMap == null) {
                        hashMap = new HashMap(map);
                    }
                    hashMap.remove(substring);
                    hashMap.put(wrzndvw.f6rOkeW, dSuqhX);
                }
            }
            if (hashMap != null) {
                return hashMap;
            }
        }
        return map;
    }

    public static boolean veVFw0SX(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
            if (whjgU == null || !whjgU.whjgU()) {
                return true;
            }
        }
        return false;
    }

    public static final void vnhhF08tq(GLRender_JSgGb7 jSgGb7, long j, long j2, List list, Map map, Map map2, Map map3, Map map4, int i, NNs2qiH1 nNs2qiH1, float[] fArr) {
        wrznDVW wrzndvw = nNs2qiH1.f6rOkeW;
        List list2 = nNs2qiH1.ul9uLJUM;
        if (list2 == null || nNs2qiH1.f6rOkeW()) {
            if (nNs2qiH1.f6rOkeW()) {
                GLRender_qv0 qv0Var = jSgGb7.ETXmI;
                list2.getClass();
                qv0Var.LyrUgTu(list2, fArr, j, j2, list, map, map2, map3, map4);
            } else {
                boolean Ads_z = wrzndvw.ul9uLJUM instanceof WqvhZ9;
                List list3 = nNs2qiH1.whjgU;
                if (Ads_z) {
                    jSgGb7.IexGxNR(wrzndvw, i + 1, fArr, j, j2, list, map, map2, map3, map4, list3);
                } else {
                    jSgGb7.nRQYckxJL(wrzndvw, fArr, j, j2, list, map, map2, map3, -1L, -1, map4, list3, nNs2qiH1.ezDzCv6);
                }
            }
        }
    }

    public static final z47OdpLL4 whjgU(GLRender_JSgGb7 jSgGb7) {
        return jSgGb7.ezDzCv6.WfEYtijf;
    }

    public final void A05T2PMh(long j, long j2, wrznDVW wrzndvw, List list, Map map, Map map2, Map map3, Map map4) {
        String str;
        ArrayList arrayList;
        Object obj;
        wrzndvw.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.ETXmI.ADIKda;
        xuhRWx0Hg xuhrwx0hg = qcmlacwn.ezDzCv6;
        long j3 = j;
        S3jQSesO rinpGNjq6 = qcmlacwn.rinpGNjq6(wrzndvw, j3);
        String str2 = wrzndvw.f6rOkeW;
        if (rinpGNjq6 == null) {
            return;
        }
        lfRFENUDn lfrfenudn = new lfRFENUDn(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = lfrfenudn.iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it).AAWjF6fH;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            wrznDVW wrzndvw2 = (wrznDVW) previous;
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw2.AAWjF6fH, str2) && (wrzndvw2.ul9uLJUM instanceof uPkbNEF)) {
                xuhrwx0hg.getClass();
                if (xuhRWx0Hg.AAWjF6fH(wrzndvw2, j3, j2, map2, map, map3, map4)) {
                    str = str2;
                    obj = previous;
                    arrayList = arrayList2;
                } else {
                    str = str2;
                    obj = previous;
                    arrayList = arrayList2;
                    if (!qcmlacwn.vm8bbaTX(wrzndvw, wrzndvw2, j, j2, map2, map3)) {
                    }
                }
                arrayList.add(obj);
            } else {
                str = str2;
                arrayList = arrayList2;
            }
            j3 = j;
            str2 = str;
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = arrayList2;
        m9fuUr m9fuur = (m9fuUr) map.get(str2);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        qcmlacwn.LyrUgTu(wrzndvw, rinpGNjq6, arrayList3, list, map, map3, j, m9fuur.UgSSdblux, xuhrwx0hg.l844Z, pE6DD.l844Z(wrzndvw));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ABtCvv(int i, long j, long j2, wrznDVW wrzndvw, DSuqhX dSuqhX, List list, Map map, float[] fArr) {
        int i2;
        int i3;
        boolean Ads_z;
        boolean z2;
        m9fuUr m9fuur;
        int i4;
        k2Ltq k2ltq;
        Object obj;
        VPc94yT vPc94yT;
        Graphics_GjWhc0k gjWhc0k;
        float[] bZnQgG;
        List list2;
        ArrayList arrayList;
        int i5;
        VPc94yT vPc94yT2;
        GLRender_JSgGb7 jSgGb7;
        DSuqhX dSuqhX2;
        float f;
        GLRender_DoSOwRon doSOwRon;
        Voy7nJ yAWRFT8N;
        m9fuUr m9fuur2;
        wGMl1V wgml1v;
        LRzXLP lRzXLP;
        GLRender_DoSOwRon doSOwRon2 = this.ul9uLJUM.UgSSdblux;
        if (doSOwRon2 == null || this.ezDzCv6.A05T2PMh == null) {
            return;
        }
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        int eV98xC0 = eV98xC0(f6rOkeW.whjgU());
        int eV98xC02 = eV98xC0(f6rOkeW.f6rOkeW());
        if (eV98xC0 <= 0 || eV98xC02 <= 0) {
            return;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
        if (ynf4kkn != null && ynf4kkn.f6rOkeW.length() > 0 && Graphics_k91.JDp16(wrzndvw) && Graphics_IEu2ot.yzolvGg.u7AVZt5(ynf4kkn) == null && this.ezDzCv6.udFZ2CUi != null) {
            yNf4kkN kYyJL6z = Graphics_gYOzq72AO.kYyJL6z(ynf4kkn);
            if (!this.ABtCvv.contains(kYyJL6z) && this.AAWjF6fH.tGbU5au() && this.ABtCvv.add(kYyJL6z)) {
                this.yzolvGg.ETXmI(new GLRender_p0i3W26S(15, this, wrzndvw, kYyJL6z));
            }
            this.AAWjF6fH.jFnKp(wrzndvw, "text path layout");
            return;
        }
        if (i >= 0 && this.ezDzCv6.VqSO4Lt.contains(wrzndvw.f6rOkeW)) {
            BR5hKZl9 bR5hKZl92 = wrzndvw.ul9uLJUM;
            yNf4kkN ynf4kkn2 = bR5hKZl92 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl92 : null;
            if (ynf4kkn2 != null) {
                List list3 = ynf4kkn2.LyrUgTu;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list3) {
                    int i6 = eV98xC0;
                    int i7 = eV98xC02;
                    if (((Timeline_xsf5Ve8AE) obj2).ul9uLJUM) {
                        arrayList2.add(obj2);
                    }
                    eV98xC0 = i6;
                    eV98xC02 = i7;
                }
                i2 = eV98xC0;
                i3 = eV98xC02;
                if (!Graphics_k91.JDp16(wrzndvw) || (lRzXLP = ynf4kkn2.K9OlLG) == null || (wgml1v = lRzXLP.HFMOOd6dn) == null) {
                    wgml1v = wGMl1V.ETXmI;
                }
                if (!arrayList2.isEmpty() || !wgml1v.isEmpty()) {
                    wGMl1V Je7HgT = DepthMeshTextureRenderer.Je7HgT(arrayList2, ynf4kkn2.f6rOkeW.length(), wrzndvw.pCMOplmOO, wgml1v);
                    if (!Je7HgT.isEmpty()) {
                        long j3 = Je7HgT.ADIKda;
                        if (j2 <= Je7HgT.AAWjF6fH && j3 <= j2) {
                            Ads_z = true;
                            long j4 = Ads_z ? j2 : j;
                            if (this.ezDzCv6.Nz1TwXGk > 0) {
                                BR5hKZl9 bR5hKZl93 = wrzndvw.ul9uLJUM;
                                if ((bR5hKZl93 instanceof yNf4kkN) || (bR5hKZl93 instanceof dqe5KkZ)) {
                                    z2 = true;
                                    m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                                    if (m9fuur == null) {
                                        m9fuur = wrzndvw.l844Z;
                                    }
                                    int Dvw0y = !Ads_z ? (int) j2 : Dvw0y(wrzndvw, j);
                                    m9fuUr m9fuur3 = m9fuur;
                                    int Ads_i8 = i2;
                                    int UI_i9 = i3;
                                    n7Kbf mEMVIKn1G = mEMVIKn1G(wrzndvw, m9fuur3, Ads_i8, UI_i9, j4, Dvw0y);
                                    int i10 = Ads_i8;
                                    int i11 = UI_i9;
                                    m9fuUr m9fuur4 = m9fuur3;
                                    i4 = mEMVIKn1G.f6rOkeW;
                                    int i12 = mEMVIKn1G.l844Z;
                                    String str = wrzndvw.f6rOkeW;
                                    if (!z2) {
                                        str = H6OWkXZ5h.K9OlLG(str, "#temporal", i4);
                                    } else if (Ads_z) {
                                        str = H6OWkXZ5h.K9OlLG(str, "#", i);
                                    }
                                    if (z2 || this.wG8XtF.containsKey(str)) {
                                        k2ltq = f6rOkeW;
                                    } else {
                                        Set keySet = this.wG8XtF.keySet();
                                        keySet.getClass();
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it = keySet.iterator();
                                        while (it.hasNext()) {
                                            k2Ltq k2ltq2 = f6rOkeW;
                                            Object next = it.next();
                                            Iterator it2 = it;
                                            String str2 = (String) next;
                                            str2.getClass();
                                            if (str2.startsWith(wrzndvw.f6rOkeW + "#temporal")) {
                                                arrayList3.add(next);
                                            }
                                            it = it2;
                                            f6rOkeW = k2ltq2;
                                        }
                                        k2ltq = f6rOkeW;
                                        if (arrayList3.size() >= 33) {
                                            Object K54fJgGL = BVWVeKmIb.K54fJgGL(arrayList3);
                                            K54fJgGL.getClass();
                                            x54gS((String) K54fJgGL);
                                        }
                                    }
                                    HashMap hashMap = this.wG8XtF;
                                    obj = hashMap.get(str);
                                    if (obj == null) {
                                        obj = new VPc94yT();
                                        hashMap.put(str, obj);
                                    }
                                    vPc94yT = (VPc94yT) obj;
                                    boolean z3 = wrzndvw.ul9uLJUM instanceof yNf4kkN;
                                    if (this.AAWjF6fH.wG8XtF) {
                                        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
                                        int i13 = xuhrwx0hg.Nz1TwXGk;
                                        if (!z3 && i13 == 0 && i < 0) {
                                            MLInfer_zvu5c zvu5cVar = xuhrwx0hg.RJNeFuOXC;
                                            String str3 = wrzndvw.f6rOkeW;
                                            float f2 = xuhrwx0hg.NypfFTf;
                                            boolean efpUr = EffectDef_kpF3wsvz.efpUr(xuhrwx0hg.whjgU, xuhrwx0hg.krCyMP);
                                            zvu5cVar.getClass();
                                            str3.getClass();
                                            ((LinkedHashMap) zvu5cVar.AAWjF6fH).put(str3, new kwvNyeB(f2, efpUr));
                                            int i14 = vPc94yT.l844Z;
                                            if (i14 != Integer.MIN_VALUE) {
                                                xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
                                                if (i14 == i4) {
                                                    xuhrwx0hg2.OR3ZV9Ue++;
                                                } else {
                                                    xuhrwx0hg2.JYycKj++;
                                                }
                                                vPc94yT.l844Z = Integer.MIN_VALUE;
                                            }
                                        }
                                    }
                                    if (vPc94yT.ezDzCv6 != i4) {
                                        if (z3 && !this.AAWjF6fH.tGbU5au()) {
                                            this.AAWjF6fH.jFnKp(wrzndvw, "text raster budget");
                                            return;
                                        }
                                        soZGydHlB(vPc94yT, mEMVIKn1G, z3);
                                    }
                                    gjWhc0k = (Graphics_GjWhc0k) vPc94yT.f6rOkeW.HFMOOd6dn(null);
                                    if (gjWhc0k != null) {
                                        Bitmap bitmap = gjWhc0k.f6rOkeW;
                                        if (tw5kSC8X.f6rOkeW()) {
                                            Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:rasterUpload:" + bitmap.getWidth() + "x" + bitmap.getHeight()));
                                            try {
                                                if (vPc94yT.HFMOOd6dn != 0 && vPc94yT.pCMOplmOO == bitmap.getWidth() && vPc94yT.ADIKda == bitmap.getHeight()) {
                                                    GLRender_iAknp iaknp = this.whjgU;
                                                    int i15 = vPc94yT.HFMOOd6dn;
                                                    iaknp.getClass();
                                                    GLES20.glBindTexture(3553, i15);
                                                    GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
                                                } else {
                                                    int i16 = vPc94yT.HFMOOd6dn;
                                                    if (i16 != 0) {
                                                        this.l844Z.whjgU(1, new int[]{i16});
                                                    }
                                                    vPc94yT.HFMOOd6dn = this.l844Z.QVd7WzeM(bitmap, false);
                                                    vPc94yT.pCMOplmOO = bitmap.getWidth();
                                                    vPc94yT.ADIKda = bitmap.getHeight();
                                                }
                                                Bitmap bitmap2 = (Bitmap) vPc94yT.whjgU.HFMOOd6dn(bitmap);
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                vPc94yT.ul9uLJUM = gjWhc0k.whjgU;
                                                vPc94yT.UgSSdblux = gjWhc0k.ezDzCv6;
                                            } finally {
                                                Trace.endSection();
                                            }
                                        } else {
                                            if (vPc94yT.HFMOOd6dn != 0 && vPc94yT.pCMOplmOO == bitmap.getWidth() && vPc94yT.ADIKda == bitmap.getHeight()) {
                                                GLRender_iAknp iaknp2 = this.whjgU;
                                                int i17 = vPc94yT.HFMOOd6dn;
                                                iaknp2.getClass();
                                                GLES20.glBindTexture(3553, i17);
                                                GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
                                            } else {
                                                int i18 = vPc94yT.HFMOOd6dn;
                                                if (i18 != 0) {
                                                    this.l844Z.whjgU(1, new int[]{i18});
                                                }
                                                vPc94yT.HFMOOd6dn = this.l844Z.QVd7WzeM(bitmap, false);
                                                vPc94yT.pCMOplmOO = bitmap.getWidth();
                                                vPc94yT.ADIKda = bitmap.getHeight();
                                            }
                                            Bitmap bitmap3 = (Bitmap) vPc94yT.whjgU.HFMOOd6dn(bitmap);
                                            if (bitmap3 != null) {
                                                bitmap3.recycle();
                                            }
                                            vPc94yT.ul9uLJUM = gjWhc0k.whjgU;
                                            vPc94yT.UgSSdblux = gjWhc0k.ezDzCv6;
                                        }
                                    }
                                    if (vPc94yT.HFMOOd6dn != 0) {
                                        this.AAWjF6fH.jFnKp(wrzndvw, "raster missing");
                                        return;
                                    }
                                    SkK71T skK71T = vPc94yT.UgSSdblux;
                                    SkK71T skK71T2 = (skK71T == null || vPc94yT.ul9uLJUM == i4 || !(wrzndvw.ul9uLJUM instanceof I3SCFW) || this.ezDzCv6.tGbU5au || list != null || (skK71T.f6rOkeW == i10 && skK71T.whjgU == i11 && skK71T.ezDzCv6 == i12 && EffectDef_kpF3wsvz.efpUr((m9fuUr) skK71T.l844Z, m9fuur4))) ? null : skK71T;
                                    wrznDVW wrzndvw2 = skK71T2 != null ? (wrznDVW) skK71T2.ul9uLJUM : wrzndvw;
                                    int i19 = skK71T2 != null ? skK71T2.f6rOkeW : i10;
                                    int i20 = skK71T2 != null ? skK71T2.whjgU : i11;
                                    int DataModel_i21 = skK71T2 != null ? skK71T2.ezDzCv6 : i12;
                                    m9fuUr m9fuur5 = (skK71T2 == null || (m9fuur2 = (m9fuUr) skK71T2.l844Z) == null) ? m9fuur4 : m9fuur2;
                                    k2Ltq f6rOkeW2 = skK71T2 != null ? ((wrznDVW) skK71T2.ul9uLJUM).f6rOkeW() : k2ltq;
                                    float whjgU = f6rOkeW2.whjgU();
                                    float f6rOkeW3 = f6rOkeW2.f6rOkeW();
                                    if (vPc94yT.ul9uLJUM != i4) {
                                        this.AAWjF6fH.jFnKp(wrzndvw, "raster stale");
                                        if (this.ezDzCv6.qKXwb9 || Dvw0y == -1) {
                                            return;
                                        }
                                    }
                                    if (wrzndvw.ETXmI) {
                                        float f3 = -DataModel_i21;
                                        int i22 = DataModel_i21 * 2;
                                        bZnQgG = Graphics_yhKfRoIU.krCyMP(this.ezDzCv6.v1apS(this.ezDzCv6.f6rOkeW), m9fuur5, whjgU, f6rOkeW3, f3, f3, i19 + i22, i22 + i20);
                                    } else {
                                        float f4 = -DataModel_i21;
                                        int i23 = DataModel_i21 * 2;
                                        bZnQgG = Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur5, whjgU, f6rOkeW3, f4, f4, i19 + i23, i23 + i20);
                                    }
                                    float[] fArr2 = bZnQgG;
                                    float f5 = m9fuur4.UgSSdblux * (dSuqhX != null ? dSuqhX.whjgU : 1.0f);
                                    if (list != null) {
                                        list2 = list;
                                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                        Iterator it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            m9fuUr m9fuur6 = m9fuur4;
                                            float f6 = -i12;
                                            int i24 = i12 * 2;
                                            arrayList4.add(((J9QzZ) it3.next()).whjgU(f6, f6, r21 + i24, r24 + i24));
                                            m9fuur4 = m9fuur6;
                                            i10 = i10;
                                            i11 = i11;
                                        }
                                        arrayList = arrayList4;
                                    } else {
                                        list2 = list;
                                        arrayList = null;
                                    }
                                    int i25 = i10;
                                    m9fuUr m9fuur7 = m9fuur4;
                                    int i26 = i11;
                                    float UI_f7 = -DataModel_i21;
                                    int i27 = DataModel_i21 * 2;
                                    int UwABhz = UwABhz(wrzndvw2, m9fuur5, j, UI_f7, UI_f7, i19 + i27, i20 + i27);
                                    if (UwABhz < 0) {
                                        return;
                                    }
                                    if (skK71T2 != null || (yAWRFT8N = yAWRFT8N(wrzndvw, j)) == null) {
                                        i5 = UwABhz;
                                        vPc94yT2 = vPc94yT;
                                        jSgGb7 = this;
                                        dSuqhX2 = dSuqhX;
                                        f = f5;
                                        doSOwRon = doSOwRon2;
                                    } else {
                                        float f8 = i25 + (i12 * 2);
                                        int i28 = vPc94yT.pCMOplmOO;
                                        float Ads_f9 = -i12;
                                        jSgGb7 = this;
                                        vPc94yT2 = vPc94yT;
                                        doSOwRon = doSOwRon2;
                                        boolean EdgpIq = jSgGb7.EdgpIq(yAWRFT8N, wrzndvw, m9fuur7, k2ltq.whjgU(), k2ltq.f6rOkeW(), Ads_f9, Ads_f9, f8, i26 + r2, 3553, vPc94yT.HFMOOd6dn, this.l844Z.AAWjF6fH, yd76zTXPk.whjgU, (i28 <= 0 || f8 <= TimelineKeyframeEngine.ezDzCv6) ? 1.0f : i28 / f8, UwABhz, null, fArr, f5, dSuqhX, list2);
                                        i5 = UwABhz;
                                        f = f5;
                                        dSuqhX2 = dSuqhX;
                                        if (EdgpIq) {
                                            return;
                                        }
                                    }
                                    if (dSuqhX2 == null || dSuqhX2.f6rOkeW == 0 || dSuqhX2.ezDzCv6 <= TimelineKeyframeEngine.ezDzCv6) {
                                        int i29 = vPc94yT2.HFMOOd6dn;
                                        GLRender_GX4rmNf gX4rmNf = jSgGb7.l844Z;
                                        gX4rmNf.ezDzCv6(doSOwRon, 3553, i29, fArr2, gX4rmNf.AAWjF6fH, f, yd76zTXPk.whjgU, arrayList, i5);
                                        return;
                                    } else {
                                        GLRender_DoSOwRon doSOwRon3 = jSgGb7.ul9uLJUM.rj2oTU;
                                        int i30 = vPc94yT2.HFMOOd6dn;
                                        GLRender_GX4rmNf gX4rmNf2 = jSgGb7.l844Z;
                                        gX4rmNf2.ul9uLJUM(doSOwRon3, 3553, i30, fArr2, gX4rmNf2.AAWjF6fH, f, yd76zTXPk.whjgU, dSuqhX2, arrayList, i5);
                                        return;
                                    }
                                }
                            }
                            z2 = false;
                            m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                            if (m9fuur == null) {
                            }
                            int Dvw0y2 = !Ads_z ? (int) j2 : Dvw0y(wrzndvw, j);
                            m9fuUr m9fuur32 = m9fuur;
                            int i82 = i2;
                            int i92 = i3;
                            n7Kbf mEMVIKn1G2 = mEMVIKn1G(wrzndvw, m9fuur32, i82, i92, j4, Dvw0y2);
                            int i102 = i82;
                            int i112 = i92;
                            m9fuUr m9fuur42 = m9fuur32;
                            i4 = mEMVIKn1G2.f6rOkeW;
                            int i122 = mEMVIKn1G2.l844Z;
                            String str4 = wrzndvw.f6rOkeW;
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            k2ltq = f6rOkeW;
                            HashMap hashMap2 = this.wG8XtF;
                            obj = hashMap2.get(str4);
                            if (obj == null) {
                            }
                            vPc94yT = (VPc94yT) obj;
                            boolean MediaCodec_z32 = wrzndvw.ul9uLJUM instanceof yNf4kkN;
                            if (this.AAWjF6fH.wG8XtF) {
                            }
                            if (vPc94yT.ezDzCv6 != i4) {
                            }
                            gjWhc0k = (Graphics_GjWhc0k) vPc94yT.f6rOkeW.HFMOOd6dn(null);
                            if (gjWhc0k != null) {
                            }
                            if (vPc94yT.HFMOOd6dn != 0) {
                            }
                        }
                    }
                }
                Ads_z = false;
                if (Ads_z) {
                }
                if (this.ezDzCv6.Nz1TwXGk > 0) {
                }
                z2 = false;
                m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                if (m9fuur == null) {
                }
                int Dvw0y22 = !Ads_z ? (int) j2 : Dvw0y(wrzndvw, j);
                m9fuUr m9fuur322 = m9fuur;
                int i822 = i2;
                int i922 = i3;
                n7Kbf mEMVIKn1G22 = mEMVIKn1G(wrzndvw, m9fuur322, i822, i922, j4, Dvw0y22);
                int i1022 = i822;
                int i1122 = i922;
                m9fuUr m9fuur422 = m9fuur322;
                i4 = mEMVIKn1G22.f6rOkeW;
                int i1222 = mEMVIKn1G22.l844Z;
                String str42 = wrzndvw.f6rOkeW;
                if (!z2) {
                }
                if (z2) {
                }
                k2ltq = f6rOkeW;
                HashMap hashMap22 = this.wG8XtF;
                obj = hashMap22.get(str42);
                if (obj == null) {
                }
                vPc94yT = (VPc94yT) obj;
                boolean z322 = wrzndvw.ul9uLJUM instanceof yNf4kkN;
                if (this.AAWjF6fH.wG8XtF) {
                }
                if (vPc94yT.ezDzCv6 != i4) {
                }
                gjWhc0k = (Graphics_GjWhc0k) vPc94yT.f6rOkeW.HFMOOd6dn(null);
                if (gjWhc0k != null) {
                }
                if (vPc94yT.HFMOOd6dn != 0) {
                }
            }
        }
        i2 = eV98xC0;
        i3 = eV98xC02;
        Ads_z = false;
        if (Ads_z) {
        }
        if (this.ezDzCv6.Nz1TwXGk > 0) {
        }
        z2 = false;
        m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
        }
        int Dvw0y222 = !Ads_z ? (int) j2 : Dvw0y(wrzndvw, j);
        m9fuUr m9fuur3222 = m9fuur;
        int i8222 = i2;
        int i9222 = i3;
        n7Kbf mEMVIKn1G222 = mEMVIKn1G(wrzndvw, m9fuur3222, i8222, i9222, j4, Dvw0y222);
        int i10222 = i8222;
        int i11222 = i9222;
        m9fuUr m9fuur4222 = m9fuur3222;
        i4 = mEMVIKn1G222.f6rOkeW;
        int i12222 = mEMVIKn1G222.l844Z;
        String str422 = wrzndvw.f6rOkeW;
        if (!z2) {
        }
        if (z2) {
        }
        k2ltq = f6rOkeW;
        HashMap hashMap222 = this.wG8XtF;
        obj = hashMap222.get(str422);
        if (obj == null) {
        }
        vPc94yT = (VPc94yT) obj;
        boolean z3222 = wrzndvw.ul9uLJUM instanceof yNf4kkN;
        if (this.AAWjF6fH.wG8XtF) {
        }
        if (vPc94yT.ezDzCv6 != i4) {
        }
        gjWhc0k = (Graphics_GjWhc0k) vPc94yT.f6rOkeW.HFMOOd6dn(null);
        if (gjWhc0k != null) {
        }
        if (vPc94yT.HFMOOd6dn != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:657:0x0649, code lost:
    
        if (r4.ETXmI(r12, r5) == false) goto L259;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04fd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0cc2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0cc9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0d0f  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0d16  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0d3a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0d45  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0d50  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0d59  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0d6d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0d9f  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0ec0  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0f1f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x11d7  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x11de  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x11e7  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x1287  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x1297  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x129f  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x12da  */
    /* JADX WARN: Removed duplicated region for block: B:397:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x11f2  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x11ea  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x11e3  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0f42  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0f58  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0f72  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0feb  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x11a1  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x11a7  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x11bd  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x118e  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0fd6  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0f63  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0ecd  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0d7e  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0d5e  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0d55  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0d4a  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0d3f  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0d34  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0d12  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0cc5  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x0ca5  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x04df  */
    /* JADX WARN: Type inference failed for: r11v31, types: [float[]] */
    /* JADX WARN: Type inference failed for: r12v15, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v33, types: [qZUxm6b] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r2v92, types: [float[]] */
    /* JADX WARN: Type inference failed for: r9v30, types: [float[]] */
    /* JADX WARN: Type inference failed for: r9v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v34, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BeCsUfuE(wrznDVW wrzndvw, int i, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4, List list2) {
        long j3;
        int[] iArr;
        GLRender_iAknp iaknp;
        m9fuUr m9fuur;
        char c;
        float f;
        float f2;
        char c2;
        float f3;
        ArrayList arrayList;
        float[] y5Wb1RRUB;
        float[] fArr2;
        qZUxm6b qzuxm6b;
        float[] fArr3;
        float f4;
        float f5;
        int i2;
        boolean Ads_z;
        boolean z2;
        int i3;
        int[] iArr2;
        m9fuUr m9fuur2;
        GLRender_iAknp iaknp2;
        float f6;
        GLRender_JSgGb7 jSgGb7;
        float UI_f7;
        float f8;
        qZUxm6b qzuxm6b2;
        int i4;
        int i5;
        float Ads_f9;
        float f10;
        boolean z3;
        int i6;
        qZUxm6b qzuxm6b3;
        boolean Ads_z4;
        DataModel_yluye yluyeVar;
        qZUxm6b qzuxm6b4;
        float f11;
        DataModel_yluye yluyeVar2;
        qZUxm6b qzuxm6b5;
        float f12;
        float[] fArr4;
        boolean z5;
        List list3;
        String str;
        int i7;
        int Ads_i8;
        boolean z6;
        Throwable th;
        ArrayList MknLd6D;
        Iterator it;
        int UI_i9;
        ArrayList arrayList2;
        DataModel_yluye yluyeVar3;
        int i10;
        long j4;
        GLRender_JSgGb7 jSgGb72;
        int i11;
        int i12;
        List list4;
        boolean z7;
        int i13;
        int f6rOkeW;
        int i14;
        int i15;
        boolean z8;
        m9fuUr m9fuur3;
        qZUxm6b qzuxm6b6;
        int i16;
        int vMWSEP5G;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size;
        int i17;
        int i18;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int i19;
        int i20;
        GLRender_JSgGb7 jSgGb73;
        int DataModel_i21;
        boolean ETXmI;
        int i22;
        int i23;
        int i24;
        GLRender_iAknp iaknp3;
        int[] iArr3;
        qZUxm6b qzuxm6b7;
        S3jQSesO s3jQSesO;
        float f13;
        float f14;
        float[] fArr5;
        int i25;
        int i26;
        int i27;
        boolean z9;
        int i28;
        int i29;
        int K9OlLG;
        float[] fArr6;
        ArrayList arrayList7;
        float[] fArr7;
        int i30;
        float[] fArr8;
        FloatBuffer floatBuffer;
        List list5;
        int i31;
        int i32;
        ynJCihk5 ynjcihk5;
        ynJCihk5 ynjcihk52;
        int i33;
        ynJCihk5 ynjcihk53;
        int i34;
        S3jQSesO s3jQSesO2;
        int i35;
        float[] fArr9;
        float[] fArr10;
        List list6;
        ynJCihk5 wG8XtF;
        xuhRWx0Hg xuhrwx0hg;
        int[] iArr4;
        int i36;
        GLRender_JSgGb7 jSgGb74;
        FloatBuffer floatBuffer2;
        int i37;
        float[] fArr11;
        GLRender_iAknp iaknp4;
        float f15;
        int i38;
        int i39;
        int i40;
        float[] fArr12;
        int[] iArr5;
        int i41;
        int i42;
        int i43;
        m9fuUr m9fuur4;
        DSuqhX dSuqhX;
        WDlSSn wDlSSn;
        int nRQYckxJL;
        int i44;
        GLRender_iAknp iaknp5;
        ynJCihk5 ynjcihk54;
        int i45;
        List list7;
        long j5;
        WorkMgr_w0 w0Var;
        DataModel_yluye yluyeVar4;
        ixiNe ixine;
        z47OdpLL4 z47odpll4;
        ynJCihk5 ynjcihk55;
        int i46;
        float[] fArr13;
        int i47;
        float[] fArr14;
        int i48;
        List arrayList8;
        DSuqhX dSuqhX2;
        GLRender_DoSOwRon doSOwRon;
        GLRender_iAknp iaknp6;
        S3jQSesO s3jQSesO3;
        int i49;
        int[] iArr6;
        boolean z10;
        qZUxm6b qzuxm6b8;
        int Je7HgT;
        int i50;
        int DataModel_i51;
        qZUxm6b qzuxm6b9;
        int UI_i52;
        GLRender_iAknp iaknp7;
        qZUxm6b qzuxm6b10;
        int i53;
        float[] fArr15;
        float f16;
        int i54;
        ArrayList arrayList9;
        int i55;
        int i56;
        int i57;
        int i58;
        GLRender_JSgGb7 jSgGb75;
        GLRender_iAknp iaknp8;
        int i59;
        GLRender_JSgGb7 jSgGb76;
        float f17;
        qZUxm6b qzuxm6b11;
        int i60;
        int i61;
        int i62;
        int i63;
        int i64;
        int i65;
        qZUxm6b qzuxm6b12;
        int i66;
        int i67;
        int i68;
        GLRender_JSgGb7 jSgGb77;
        GLRender_iAknp iaknp9;
        int i69;
        int i70;
        int i71;
        List list8;
        float[] f6rOkeW2;
        qZUxm6b qzuxm6b13;
        long j6;
        Map map5;
        Map map6;
        long j7;
        Object obj;
        long j8;
        Map map7;
        Map map8;
        Map map9;
        GLRender_JSgGb7 jSgGb78 = this;
        long j9 = j;
        long j10 = j2;
        Map map10 = map;
        Map map11 = map3;
        int i72 = jSgGb78.JDp16;
        List list9 = iSrlW8ZYG.ADIKda;
        GLRender_iAknp iaknp10 = jSgGb78.whjgU;
        lfRFENUDn JYycKj = BVWVeKmIb.JYycKj(list);
        ArrayList arrayList10 = new ArrayList();
        Iterator it2 = JYycKj.iterator();
        while (true) {
            rjm8YnxOG rjm8ynxog = (rjm8YnxOG) it2;
            if (!rjm8ynxog.hasNext()) {
                break;
            }
            Object next = rjm8ynxog.next();
            wrznDVW wrzndvw2 = (wrznDVW) next;
            if (EffectDef_kpF3wsvz.efpUr(wrzndvw2.UgSSdblux(), wrzndvw.HFMOOd6dn())) {
                if (!(wrzndvw2.l844Z() instanceof WqvhZ9)) {
                    map6 = map10;
                    j7 = j10;
                    obj = next;
                    j8 = j9;
                    map7 = map4;
                    map8 = map11;
                    map9 = map2;
                } else if (EffectDef_kpF3wsvz.efpUr(map2.get(wrzndvw2.HFMOOd6dn()), Boolean.FALSE) || !wrzndvw2.K9OlLG(j9, j10) || jSgGb78.Wfzx5PyIL(wrzndvw2, map10, map11)) {
                    j7 = j10;
                    obj = next;
                    long j11 = j9;
                    map7 = map4;
                    map8 = map11;
                    map9 = map2;
                    map6 = map10;
                    j8 = j11;
                } else {
                    obj = next;
                    j6 = j9;
                    map5 = map10;
                    arrayList10.add(obj);
                }
                boolean s58UT5AXy = jSgGb78.s58UT5AXy(wrzndvw2, j8, j7, map9, map6, map8, map7);
                map5 = map6;
                if (s58UT5AXy) {
                    jSgGb78 = this;
                    j6 = j;
                } else if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw)) {
                    jSgGb78 = this;
                    j6 = j;
                    if (!jSgGb78.R1vdR7EM7(wrzndvw, wrzndvw2, j6, j2, map2, map3)) {
                    }
                } else {
                    jSgGb78 = this;
                    j6 = j;
                }
                arrayList10.add(obj);
            } else {
                j6 = j9;
                map5 = map10;
            }
            j10 = j2;
            map11 = map3;
            map10 = map5;
            j9 = j6;
        }
        long j12 = j9;
        Map map12 = map10;
        if (!jSgGb78.UgSSdblux.IexGxNR.isEmpty()) {
            jSgGb78.UgSSdblux.IexGxNR.remove(wrzndvw.HFMOOd6dn());
        }
        S3jQSesO uvZhFkX = EffectDef_s4NUsDJA4.ETXmI(wrzndvw) ? jSgGb78.uvZhFkX(wrzndvw, j12) : null;
        if (arrayList10.isEmpty() && (uvZhFkX == null || !lZYtqcA.ezDzCv6(uvZhFkX))) {
            return;
        }
        int[] iArr7 = new int[4];
        iaknp10.LyrUgTu(iArr7, 2978, 0);
        int i73 = iArr7[2];
        int i74 = iArr7[3];
        boolean ADIKda = pE6DD.ADIKda(wrzndvw);
        float ul9uLJUM = jSgGb78.ezDzCv6.f6rOkeW.ul9uLJUM();
        float ezDzCv6 = jSgGb78.ezDzCv6.f6rOkeW.ezDzCv6();
        m9fuUr m9fuur5 = (m9fuUr) map12.get(wrzndvw.HFMOOd6dn());
        if (m9fuur5 == null) {
            m9fuur5 = wrzndvw.LyrUgTu();
        }
        boolean ETXmI2 = pE6DD.ETXmI(wrzndvw, m9fuur5, !jSgGb78.OR3ZV9Ue().f6rOkeW());
        m9fuUr m9fuur6 = m9fuur5;
        boolean z11 = (pE6DD.UgSSdblux(wrzndvw) || (m9fuur6.whjgU() == TimelineKeyframeEngine.ezDzCv6 && m9fuur6.ezDzCv6() == TimelineKeyframeEngine.ezDzCv6 && m9fuur6.ul9uLJUM() == TimelineKeyframeEngine.ezDzCv6 && m9fuur6.l844Z() == 1.0f && m9fuur6.UgSSdblux() == 1.0f)) ? false : true;
        if (ADIKda) {
            qZUxm6b qzuxm6b14 = jSgGb78.ezDzCv6.l844Z;
            HFMOOd6dn(jSgGb78, null);
            try {
                iArr = iArr7;
                iaknp = iaknp10;
                m9fuur = m9fuur6;
                c = 0;
                f2 = 0.0f;
                f = ezDzCv6;
                c2 = 1;
                f3 = ul9uLJUM;
                arrayList = arrayList10;
                qzuxm6b13 = qzuxm6b14;
                j3 = j;
                try {
                    float[] KGq6Kc274 = jSgGb78.KGq6Kc274(arrayList, map12, list, jSgGb78.efpUr(), map3, false);
                    HFMOOd6dn(jSgGb78, qzuxm6b13);
                    y5Wb1RRUB = KGq6Kc274 != null ? jSgGb78.nccOKIk2y(f3, f, KGq6Kc274) : null;
                } catch (Throwable th2) {
                    th = th2;
                    HFMOOd6dn(jSgGb78, qzuxm6b13);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                qzuxm6b13 = qzuxm6b14;
            }
        } else {
            j3 = j12;
            iArr = iArr7;
            iaknp = iaknp10;
            m9fuur = m9fuur6;
            c = 0;
            f = ezDzCv6;
            f2 = 0.0f;
            c2 = 1;
            f3 = ul9uLJUM;
            arrayList = arrayList10;
            y5Wb1RRUB = jSgGb78.y5Wb1RRUB(arrayList, map, list, map3, false);
        }
        float f18 = f3 / 2.0f;
        float AAWjF6fH = pE6DD.AAWjF6fH(wrzndvw, y5Wb1RRUB, f18);
        float f19 = f / 2.0f;
        float QVd7WzeM = pE6DD.QVd7WzeM(wrzndvw, y5Wb1RRUB, f19);
        Voy7nJ yAWRFT8N = (uvZhFkX == null && EffectDef_VVuLd.wDcZsq(wrzndvw)) ? jSgGb78.yAWRFT8N(wrzndvw, j3) : null;
        if (yAWRFT8N == null || (f6rOkeW2 = yAWRFT8N.f6rOkeW()) == null) {
            fArr2 = null;
        } else {
            if (EffectDef_VVuLd.rDKpR1(wrzndvw)) {
                float[] fArr16 = new float[4];
                fArr16[c] = Math.min(f6rOkeW2[c], f2);
                fArr16[c2] = Math.min(f6rOkeW2[c2], f2);
                fArr16[2] = Math.max(f6rOkeW2[2], f3);
                fArr16[3] = Math.max(f6rOkeW2[3], f);
                f6rOkeW2 = fArr16;
            }
            float f20 = f6rOkeW2[c] - f18;
            float f21 = f6rOkeW2[c2] - f19;
            float f22 = f6rOkeW2[2] - f18;
            float f23 = f6rOkeW2[3] - f19;
            float[] fArr17 = new float[4];
            fArr17[c] = f20;
            fArr17[c2] = f21;
            fArr17[2] = f22;
            fArr17[3] = f23;
            fArr2 = fArr17;
        }
        qZUxm6b JYycKj2 = JYycKj();
        if (uvZhFkX == null && i < i72 && (z11 || ETXmI2)) {
            qzuxm6b = JYycKj2;
            fArr3 = y5Wb1RRUB;
            f4 = f18;
            f5 = f19;
            i2 = i72;
            z2 = ETXmI2;
            i3 = i73;
            iArr2 = iArr;
            m9fuUr m9fuur7 = m9fuur;
            iaknp2 = iaknp;
            jSgGb7 = this;
            ArrayList arrayList11 = arrayList;
            UI_f7 = f3;
            f8 = f;
            qZUxm6b K54fJgGL = jSgGb7.K54fJgGL(wrzndvw, arrayList11, i3, i74, m9fuur7, z2, AAWjF6fH, QVd7WzeM, ADIKda, list, map, map4, map3, fArr2);
            arrayList = arrayList11;
            i74 = i74;
            m9fuur2 = m9fuur7;
            AAWjF6fH = AAWjF6fH;
            f6 = QVd7WzeM;
            Ads_z = ADIKda;
            qzuxm6b2 = K54fJgGL;
        } else {
            qzuxm6b = JYycKj2;
            fArr3 = y5Wb1RRUB;
            f4 = f18;
            f5 = f19;
            i2 = i72;
            Ads_z = ADIKda;
            z2 = ETXmI2;
            i3 = i73;
            iArr2 = iArr;
            m9fuur2 = m9fuur;
            iaknp2 = iaknp;
            f6 = QVd7WzeM;
            jSgGb7 = this;
            UI_f7 = f3;
            f8 = f;
            qzuxm6b2 = null;
        }
        if (uvZhFkX != null) {
            i4 = i;
            i5 = i3;
            Ads_f9 = AAWjF6fH;
            f10 = f6;
            z3 = z2;
            i6 = i74;
            qzuxm6b3 = null;
        } else if (!jSgGb7.AAWjF6fH.wG8XtF || i >= i2) {
            i4 = i;
            i5 = i3;
            Ads_f9 = AAWjF6fH;
            f10 = f6;
            z3 = z2;
            i6 = i74;
            qzuxm6b3 = qzuxm6b2;
        } else {
            ArrayList arrayList12 = arrayList;
            float f24 = AAWjF6fH;
            float f25 = f6;
            int i75 = i74;
            qzuxm6b3 = jSgGb7.tGbU5au(wrzndvw, qzuxm6b2, i3, i75, m9fuur2, z2, f24, f25, arrayList12, map4, map3, i);
            z3 = z2;
            Ads_f9 = f24;
            f10 = f25;
            arrayList = arrayList12;
            i4 = i;
            i5 = i3;
            i6 = i75;
        }
        if (qzuxm6b3 != null) {
            Ads_z4 = true;
            yluyeVar = jSgGb7.rinpGNjq6(i4, qzuxm6b3.l844Z, qzuxm6b3.UgSSdblux, true);
        } else {
            Ads_z4 = true;
            yluyeVar = null;
        }
        if (qzuxm6b3 == null || yluyeVar == null) {
            qzuxm6b3 = null;
        }
        qZUxm6b qzuxm6b15 = qzuxm6b3 == null ? qzuxm6b : qzuxm6b3;
        int i76 = qzuxm6b3 != null ? qzuxm6b3.l844Z : i5;
        int i77 = qzuxm6b3 != null ? qzuxm6b3.UgSSdblux : i6;
        if (qzuxm6b3 == null || qzuxm6b3 == qzuxm6b2) {
            qzuxm6b4 = qzuxm6b;
            f11 = 1.0f;
        } else {
            qzuxm6b4 = qzuxm6b;
            f11 = Math.min(qzuxm6b3.ADIKda / (qzuxm6b2 != null ? qzuxm6b2.ADIKda : qzuxm6b4 != null ? qzuxm6b4.ADIKda : i5), qzuxm6b3.AAWjF6fH / (qzuxm6b2 != null ? qzuxm6b2.AAWjF6fH : qzuxm6b4 != null ? qzuxm6b4.AAWjF6fH : i6));
        }
        String HFMOOd6dn = wrzndvw.HFMOOd6dn();
        HFMOOd6dn.getClass();
        String substring = T2AXuk0.w1oFEcp8(HFMOOd6dn, "⧉clip:") ? HFMOOd6dn.substring(6) : null;
        if (i4 < (substring != null ? 16 : 4)) {
            if (yluyeVar == null) {
                yluyeVar = oi1me3gJ(jSgGb7, i4, i5, i6);
            }
            yluyeVar2 = yluyeVar;
        } else {
            yluyeVar2 = null;
        }
        if (qzuxm6b3 != null) {
            qzuxm6b5 = qzuxm6b4;
            f12 = Ads_f9;
            fArr4 = qzuxm6b3.whjgU(jSgGb7.efpUr());
        } else {
            qzuxm6b5 = qzuxm6b4;
            f12 = Ads_f9;
            fArr4 = fArr;
        }
        if (uvZhFkX != null) {
            ArrayList arrayList13 = new ArrayList();
            int size2 = arrayList.size();
            int i78 = 0;
            while (i78 < size2) {
                Object obj2 = arrayList.get(i78);
                i78++;
                boolean z12 = Ads_z4;
                if (((wrznDVW) obj2).l844Z() instanceof uPkbNEF) {
                    arrayList13.add(obj2);
                }
                Ads_z4 = z12;
            }
            z5 = Ads_z4;
            list3 = arrayList13;
        } else {
            z5 = Ads_z4;
            list3 = list9;
        }
        if (uvZhFkX != null) {
            ArrayList arrayList14 = new ArrayList();
            int size3 = arrayList.size();
            int i79 = 0;
            while (i79 < size3) {
                Object obj3 = arrayList.get(i79);
                i79++;
                qZUxm6b qzuxm6b16 = qzuxm6b3;
                if (!(((wrznDVW) obj3).l844Z() instanceof uPkbNEF)) {
                    arrayList14.add(obj3);
                }
                qzuxm6b3 = qzuxm6b16;
            }
            arrayList = arrayList14;
        }
        qZUxm6b qzuxm6b17 = qzuxm6b3;
        if (arrayList.isEmpty()) {
            str = substring;
            i7 = i5;
            Ads_i8 = i6;
            z6 = z3;
            MknLd6D = list9;
        } else {
            if (yluyeVar2 == null) {
                str = substring;
                MknLd6D = jSgGb7.MknLd6D(arrayList, map, map3, list, map4, i4 + 1);
                jSgGb7 = this;
            } else {
                str = substring;
                if (Ads_z) {
                    jSgGb7 = this;
                    MknLd6D = jSgGb7.MknLd6D(arrayList, map, map3, list, map4, i4 + 1);
                } else {
                    jSgGb7 = this;
                    ixiNe f6rOkeW3 = f6rOkeW(jSgGb7);
                    DataModel_yluye ezDzCv62 = ezDzCv6(jSgGb7);
                    z47OdpLL4 whjgU = whjgU(jSgGb7);
                    ixiNe ixine2 = ixiNe.ADIKda;
                    EffectDef_merbN6e.YjE2wtb2();
                    jSgGb7.ubMtR(ixiNe.ADIKda);
                    pCMOplmOO(jSgGb7, null);
                    UgSSdblux(jSgGb7, null);
                    ADIKda(jSgGb7, ul9uLJUM(jSgGb7) + 1);
                    i7 = i5;
                    Ads_i8 = i6;
                    z6 = z3;
                    th = null;
                    try {
                        MknLd6D = jSgGb7.MknLd6D(arrayList, map, map3, list, map4, i4 + 1);
                        if (str != null) {
                            ArrayList arrayList15 = new ArrayList();
                            for (Object obj4 : MknLd6D) {
                                if (EffectDef_kpF3wsvz.efpUr(((NNs2qiH1) obj4).f6rOkeW.HFMOOd6dn(), str)) {
                                    arrayList15.add(obj4);
                                }
                            }
                            ArrayList arrayList16 = new ArrayList();
                            for (Object obj5 : MknLd6D) {
                                if (!EffectDef_kpF3wsvz.efpUr(((NNs2qiH1) obj5).f6rOkeW.HFMOOd6dn(), str)) {
                                    arrayList16.add(obj5);
                                }
                            }
                            MknLd6D = BVWVeKmIb.UwABhz(arrayList16, arrayList15);
                        }
                        if (str == null || MknLd6D.isEmpty()) {
                            UI_i9 = 0;
                        } else {
                            it = MknLd6D.iterator();
                            int i80 = 0;
                            while (it.hasNext()) {
                                if (EffectDef_kpF3wsvz.efpUr(((NNs2qiH1) it.next()).f6rOkeW.HFMOOd6dn(), str) && (i80 = i80 + 1) < 0) {
                                    oq9Xze3p.VIhQS3();
                                    throw th;
                                }
                            }
                            UI_i9 = i80;
                        }
                        if (str == null && UI_i9 == 0) {
                            return;
                        }
                        if (uvZhFkX != null) {
                            ArrayList arrayList17 = new ArrayList(vughN.nRQYckxJL(MknLd6D, 10));
                            Iterator it3 = MknLd6D.iterator();
                            while (it3.hasNext()) {
                                arrayList17.add(((NNs2qiH1) it3.next()).f6rOkeW);
                            }
                            arrayList2 = BVWVeKmIb.UwABhz(arrayList17, list3);
                        } else {
                            arrayList2 = new ArrayList(vughN.nRQYckxJL(MknLd6D, 10));
                            Iterator it4 = MknLd6D.iterator();
                            while (it4.hasNext()) {
                                arrayList2.add(((NNs2qiH1) it4.next()).f6rOkeW);
                            }
                        }
                        String str2 = str;
                        GLRender_JSgGb7 jSgGb79 = jSgGb7;
                        int i81 = UI_i9;
                        qZUxm6b qzuxm6b18 = qzuxm6b15;
                        boolean z13 = Ads_z;
                        float f26 = UI_f7;
                        float f27 = f8;
                        qZUxm6b qzuxm6b19 = qzuxm6b5;
                        m9fuUr m9fuur8 = m9fuur2;
                        int i82 = Ads_i8;
                        float f28 = f10;
                        boolean z14 = z6;
                        ArrayList arrayList18 = MknLd6D;
                        ArrayList arrayList19 = arrayList2;
                        List list10 = list3;
                        yluyeVar3 = yluyeVar2;
                        boolean z15 = z11;
                        int i83 = i7;
                        boolean jFnKp = jFnKp(yluyeVar3, wrzndvw, jSgGb79, map4, qzuxm6b17, qzuxm6b18, f26, f27, z13, z14, z15, list2, m9fuur8, f12, f28, fArr, i83, i76, i82, i77, map, j, arrayList19, list, fArr4, map3);
                        qZUxm6b qzuxm6b20 = qzuxm6b18;
                        float f29 = f27;
                        int i84 = i77;
                        float[] fArr18 = fArr4;
                        float f30 = f12;
                        float f31 = f28;
                        int i85 = i76;
                        ArrayList arrayList20 = arrayList19;
                        if (yluyeVar3 == null) {
                            if (yAWRFT8N != null) {
                                jSgGb79.rGxYDgGQl.add(wrzndvw.HFMOOd6dn());
                            }
                            if (uvZhFkX != null) {
                                float f32 = m9fuur8.UgSSdblux;
                                DSuqhX dSuqhX3 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                                jSgGb79.VIhQS3(wrzndvw, uvZhFkX, list10, list, map, map3, j, f32 * (dSuqhX3 != null ? dSuqhX3.whjgU : 1.0f), qzuxm6b20, z13);
                                qzuxm6b20 = qzuxm6b20;
                            }
                            nxY6Wnl(arrayList18, jFnKp, this, f11, qzuxm6b20, list, map4, map3, fArr18, j, j2, map, map2, i, f26, f29, 0, 786432);
                            return;
                        }
                        S3jQSesO s3jQSesO4 = uvZhFkX;
                        float f33 = f11;
                        int intValue = ((Number) yluyeVar3.f6rOkeW()).intValue();
                        int intValue2 = ((Number) yluyeVar3.whjgU()).intValue();
                        if (qzuxm6b19 != null) {
                            i10 = intValue;
                            j4 = qzuxm6b19.ADIKda * qzuxm6b19.AAWjF6fH;
                        } else {
                            i10 = intValue;
                            j4 = i82 * i83;
                        }
                        long j13 = j4;
                        if (jSgGb79.ezDzCv6.Nz1TwXGk == 0) {
                            if (s3jQSesO4 == null) {
                                list8 = list;
                            } else if (!jSgGb79.xiLTFQbO(wrzndvw, list10)) {
                                list8 = list;
                                jSgGb72 = this;
                                i11 = intValue2;
                                i12 = i10;
                                list4 = list10;
                                z7 = !jSgGb72.NrZbcH(Timeline_xc1.LjzdkTaiR(wrzndvw), list8, map4, j) && (qzuxm6b17 == null || ((long) i85) * ((long) i84) <= j13 * 2);
                            }
                            if (!jSgGb72.AAWjF6fH.wG8XtF && f33 > 1.0f && qzuxm6b20 != null) {
                                f6rOkeW = qzuxm6b20.AAWjF6fH + (((qzuxm6b20.wZgCypW * 31) + qzuxm6b20.ADIKda) * 31);
                            } else if (qzuxm6b20 == null) {
                                f6rOkeW = qzuxm6b20.f6rOkeW();
                            } else {
                                i13 = 0;
                                if (z7) {
                                    i14 = i82;
                                    i15 = i83;
                                    z8 = jFnKp;
                                    i16 = 0;
                                    m9fuur3 = m9fuur8;
                                    qzuxm6b6 = qzuxm6b20;
                                } else {
                                    i14 = i82;
                                    i15 = i83;
                                    z8 = jFnKp;
                                    m9fuur3 = m9fuur8;
                                    qzuxm6b6 = qzuxm6b20;
                                    int qKXwb9 = jSgGb72.qKXwb9(arrayList20, list, map, map2, map3, map4, j, j2, i85, i84, z13);
                                    i85 = i85;
                                    i84 = i84;
                                    arrayList20 = arrayList20;
                                    int i86 = (qKXwb9 * 31) + i13;
                                    if (s3jQSesO4 != null) {
                                        jSgGb72 = this;
                                        i86 = (i86 * 31) + jSgGb72.gXH4ys8L(wrzndvw, s3jQSesO4, j, list, map, map3);
                                    } else {
                                        jSgGb72 = this;
                                    }
                                    i16 = i86;
                                }
                                vMWSEP5G = !z7 ? jSgGb72.vMWSEP5G(i16, wrzndvw.HFMOOd6dn()) : 0;
                                if (s3jQSesO4 == null || z7 || jSgGb72.ezDzCv6.Nz1TwXGk > 0 || str2 != null || (f33 > 1.0f && i85 * i84 > j13 * 2)) {
                                    arrayList3 = arrayList20;
                                    arrayList4 = arrayList18;
                                    size = arrayList3.size();
                                } else {
                                    ArrayList arrayList21 = arrayList20;
                                    size = jSgGb72.ElQwYHj(arrayList21, list, map3, map4, j);
                                    arrayList3 = arrayList21;
                                    if (size <= 0 || size >= arrayList18.size()) {
                                        arrayList4 = arrayList18;
                                    } else {
                                        arrayList4 = arrayList18;
                                        List list11 = ((NNs2qiH1) arrayList4.get(size)).ul9uLJUM;
                                        if (list11 != null && ((NNs2qiH1) arrayList4.get(size - 1)).ul9uLJUM == list11) {
                                            while (size < arrayList4.size() && ((NNs2qiH1) arrayList4.get(size)).ul9uLJUM == list11) {
                                                size++;
                                            }
                                        }
                                    }
                                }
                                i17 = size;
                                if (i17 < arrayList3.size()) {
                                    DataModel_i21 = 0;
                                    i18 = i12;
                                    arrayList5 = arrayList3;
                                    arrayList6 = arrayList4;
                                    i19 = i17;
                                    i20 = i16;
                                    jSgGb73 = this;
                                } else {
                                    List subList = arrayList3.subList(i17, arrayList3.size());
                                    i18 = i12;
                                    arrayList5 = arrayList3;
                                    arrayList6 = arrayList4;
                                    i19 = i17;
                                    i20 = i16;
                                    int i87 = i85;
                                    int i88 = i84;
                                    jSgGb73 = this;
                                    int qKXwb92 = jSgGb73.qKXwb9(subList, list, map, map2, map3, map4, j, j2, i87, i88, z13);
                                    i85 = i87;
                                    i84 = i88;
                                    DataModel_i21 = (((qKXwb92 * 31) + i19) * 31) + i13;
                                }
                                int[] iArr8 = new int[1];
                                ?? r12 = iaknp2;
                                r12.LyrUgTu(iArr8, 36006, 0);
                                ETXmI = r12.ETXmI(3089);
                                if (ETXmI) {
                                    r12.pCMOplmOO(3089);
                                }
                                r12.getClass();
                                int krCyMP = jSgGb73.krCyMP();
                                int RJNeFuOXC = jSgGb73.RJNeFuOXC();
                                xuhRWx0Hg xuhrwx0hg2 = jSgGb73.ezDzCv6;
                                xuhrwx0hg2.UgSSdblux = i85;
                                xuhrwx0hg2.HFMOOd6dn = i84;
                                if (vMWSEP5G != 0) {
                                    if (s3jQSesO4 == null) {
                                        i22 = krCyMP;
                                        i23 = RJNeFuOXC;
                                        i50 = i85;
                                        DataModel_i51 = i84;
                                        iaknp6 = r12;
                                        z10 = z13;
                                        qzuxm6b8 = qzuxm6b6;
                                        i49 = 1;
                                        Je7HgT = 0;
                                        s3jQSesO3 = s3jQSesO4;
                                        iArr6 = iArr8;
                                    } else {
                                        qZUxm6b qzuxm6b21 = xuhrwx0hg2.l844Z;
                                        HFMOOd6dn(jSgGb73, qzuxm6b6);
                                        try {
                                            if (z13) {
                                                i22 = krCyMP;
                                                i23 = RJNeFuOXC;
                                                iaknp6 = r12;
                                                s3jQSesO3 = s3jQSesO4;
                                                qzuxm6b9 = qzuxm6b21;
                                                Je7HgT = jSgGb73.Je7HgT(wrzndvw, s3jQSesO3, list4, list, map, map3, j, i85, i84);
                                                i50 = i85;
                                                DataModel_i51 = i84;
                                                iArr6 = iArr8;
                                                z10 = z13;
                                                qzuxm6b8 = qzuxm6b6;
                                                i49 = 1;
                                            } else {
                                                i22 = krCyMP;
                                                i23 = RJNeFuOXC;
                                                iaknp6 = r12;
                                                s3jQSesO3 = s3jQSesO4;
                                                List list12 = list4;
                                                r12 = qzuxm6b21;
                                                ixiNe f6rOkeW4 = f6rOkeW(jSgGb73);
                                                DataModel_yluye ezDzCv63 = ezDzCv6(jSgGb73);
                                                z47OdpLL4 whjgU2 = whjgU(jSgGb73);
                                                ixiNe ixine3 = ixiNe.ADIKda;
                                                EffectDef_merbN6e.YjE2wtb2();
                                                jSgGb73.ubMtR(ixiNe.ADIKda);
                                                pCMOplmOO(jSgGb73, null);
                                                UgSSdblux(jSgGb73, null);
                                                i49 = 1;
                                                ADIKda(jSgGb73, ul9uLJUM(jSgGb73) + 1);
                                                iArr6 = iArr8;
                                                z10 = z13;
                                                qzuxm6b8 = qzuxm6b6;
                                                try {
                                                    Je7HgT = jSgGb73.Je7HgT(wrzndvw, s3jQSesO3, list12, list, map, map3, j, i85, i84);
                                                    i50 = i85;
                                                    DataModel_i51 = i84;
                                                } finally {
                                                }
                                            }
                                            HFMOOd6dn(jSgGb73, qzuxm6b9);
                                        } catch (Throwable th4) {
                                            HFMOOd6dn(jSgGb73, r12);
                                            throw th4;
                                        }
                                    }
                                    int i89 = i18;
                                    GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, i89);
                                    if (i19 >= arrayList5.size()) {
                                        s3jQSesO = s3jQSesO3;
                                        UI_i52 = Je7HgT;
                                        fArr15 = fArr18;
                                        z9 = z10;
                                        iaknp7 = iaknp6;
                                        qzuxm6b10 = qzuxm6b8;
                                        i55 = i50;
                                        i56 = DataModel_i51;
                                        i26 = i15;
                                        i53 = i89;
                                        iArr3 = iArr6;
                                        f16 = f26;
                                        i54 = i19;
                                        arrayList9 = arrayList6;
                                        i27 = i49;
                                        i57 = 0;
                                    } else {
                                        String HFMOOd6dn2 = wrzndvw.HFMOOd6dn();
                                        s3jQSesO = s3jQSesO3;
                                        UI_i52 = Je7HgT;
                                        boolean z16 = z10;
                                        iaknp7 = iaknp6;
                                        ArrayList arrayList22 = arrayList6;
                                        qzuxm6b10 = qzuxm6b8;
                                        i26 = i15;
                                        int i90 = i19;
                                        i53 = i89;
                                        iArr3 = iArr6;
                                        i27 = i49;
                                        APn8W aPn8W = new APn8W(jSgGb73, z16, i90, arrayList22, z8, f33, qzuxm6b10, list, map4, map3, fArr18, j, j2, map, map2, i, f26, f29);
                                        f33 = f33;
                                        fArr15 = fArr18;
                                        f16 = f26;
                                        f29 = f29;
                                        int i91 = DataModel_i51;
                                        z9 = z16;
                                        i54 = i90;
                                        arrayList9 = arrayList22;
                                        int i92 = i50;
                                        int CaRhJh1 = jSgGb73.CaRhJh1(HFMOOd6dn2, DataModel_i21, i92, i91, aPn8W);
                                        i55 = i92;
                                        i56 = i91;
                                        i57 = CaRhJh1;
                                    }
                                    int i93 = i11;
                                    GLRender_iAknp.wZgCypW(jSgGb73.whjgU, i93);
                                    GLRender_iAknp iaknp11 = iaknp7;
                                    iaknp11.qLct9R1Ik(0, 0, i55, i56);
                                    iaknp11.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    iaknp11.l844Z(16384);
                                    int i94 = UI_i52;
                                    if (i94 != 0) {
                                        jSgGb73.VqSO4Lt(i94);
                                    }
                                    if (i57 != 0 || i81 <= 0 || i81 >= arrayList9.size()) {
                                        int i95 = i55;
                                        int i96 = i56;
                                        i11 = i93;
                                        qZUxm6b qzuxm6b22 = qzuxm6b10;
                                        int i97 = i53;
                                        float f34 = f33;
                                        if (i57 == 0) {
                                            if (z9) {
                                                i25 = i97;
                                                iaknp3 = iaknp11;
                                                i58 = i95;
                                                i24 = i96;
                                                nxY6Wnl(arrayList9, z8, jSgGb73, f34, qzuxm6b22, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, 0, 786432);
                                            } else {
                                                i25 = i97;
                                                iaknp3 = iaknp11;
                                                i58 = i95;
                                                i24 = i96;
                                                ixiNe f6rOkeW5 = f6rOkeW(jSgGb73);
                                                DataModel_yluye ezDzCv64 = ezDzCv6(jSgGb73);
                                                z47OdpLL4 whjgU3 = whjgU(jSgGb73);
                                                ixiNe ixine4 = ixiNe.ADIKda;
                                                EffectDef_merbN6e.YjE2wtb2();
                                                jSgGb73.ubMtR(ixiNe.ADIKda);
                                                pCMOplmOO(jSgGb73, null);
                                                UgSSdblux(jSgGb73, null);
                                                ADIKda(jSgGb73, ul9uLJUM(jSgGb73) + 1);
                                                try {
                                                    nxY6Wnl(arrayList9, z8, jSgGb73, f34, qzuxm6b22, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, 0, 786432);
                                                } finally {
                                                }
                                            }
                                            qzuxm6b7 = qzuxm6b22;
                                            fArr5 = fArr15;
                                        } else {
                                            i25 = i97;
                                            iaknp3 = iaknp11;
                                            i58 = i95;
                                            i24 = i96;
                                            if (z9) {
                                                GLRender_JSgGb7 jSgGb710 = jSgGb73;
                                                DeqBrqJkz(arrayList9, z8, jSgGb710, f34, qzuxm6b22, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, 0, i54);
                                                jSgGb75 = jSgGb710;
                                                qzuxm6b7 = qzuxm6b22;
                                                fArr5 = fArr15;
                                                f14 = f16;
                                                f13 = f29;
                                            } else {
                                                ixiNe f6rOkeW6 = f6rOkeW(jSgGb73);
                                                DataModel_yluye ezDzCv65 = ezDzCv6(jSgGb73);
                                                z47OdpLL4 whjgU4 = whjgU(jSgGb73);
                                                ixiNe ixine5 = ixiNe.ADIKda;
                                                EffectDef_merbN6e.YjE2wtb2();
                                                jSgGb73.ubMtR(ixiNe.ADIKda);
                                                pCMOplmOO(jSgGb73, null);
                                                UgSSdblux(jSgGb73, null);
                                                ADIKda(jSgGb73, ul9uLJUM(jSgGb73) + 1);
                                                GLRender_JSgGb7 jSgGb711 = jSgGb73;
                                                try {
                                                    DeqBrqJkz(arrayList9, z8, jSgGb711, f34, qzuxm6b22, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, 0, i54);
                                                    jSgGb75 = jSgGb711;
                                                    qzuxm6b7 = qzuxm6b22;
                                                    fArr5 = fArr15;
                                                    f14 = f16;
                                                    f13 = f29;
                                                } finally {
                                                }
                                            }
                                            GLRender_DoSOwRon doSOwRon2 = jSgGb75.ul9uLJUM.UgSSdblux;
                                            if (doSOwRon2 != null) {
                                                lfEweIeJ(jSgGb75, doSOwRon2, i57, jSgGb75.ezDzCv6.nccOKIk2y, jSgGb75.l844Z.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 384);
                                            }
                                            if (z7 || ICM9sxe()) {
                                                jSgGb73 = this;
                                                i85 = i58;
                                            } else {
                                                jSgGb73 = this;
                                                int i98 = i58;
                                                jSgGb73.jdqpC(i20, i11, i98, i24, wrzndvw.HFMOOd6dn());
                                                i85 = i98;
                                            }
                                        }
                                    } else {
                                        if (z9) {
                                            float f35 = f33;
                                            int i99 = i55;
                                            int i100 = i56;
                                            qZUxm6b qzuxm6b23 = qzuxm6b10;
                                            i59 = i81;
                                            iaknp8 = iaknp11;
                                            GLRender_JSgGb7 jSgGb712 = jSgGb73;
                                            DeqBrqJkz(arrayList9, z8, jSgGb712, f35, qzuxm6b23, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, 0, i59);
                                            jSgGb76 = jSgGb712;
                                            f17 = f35;
                                            qzuxm6b11 = qzuxm6b23;
                                            i61 = i53;
                                            i62 = i99;
                                            i63 = i100;
                                            i64 = i93;
                                            i60 = i;
                                        } else {
                                            int i101 = i55;
                                            iaknp8 = iaknp11;
                                            int i102 = i56;
                                            qZUxm6b qzuxm6b24 = qzuxm6b10;
                                            float f36 = f33;
                                            ixiNe f6rOkeW7 = f6rOkeW(jSgGb73);
                                            DataModel_yluye ezDzCv66 = ezDzCv6(jSgGb73);
                                            z47OdpLL4 whjgU5 = whjgU(jSgGb73);
                                            ixiNe ixine6 = ixiNe.ADIKda;
                                            EffectDef_merbN6e.YjE2wtb2();
                                            jSgGb73.ubMtR(ixiNe.ADIKda);
                                            pCMOplmOO(jSgGb73, null);
                                            UgSSdblux(jSgGb73, null);
                                            ADIKda(jSgGb73, ul9uLJUM(jSgGb73) + 1);
                                            i59 = i81;
                                            GLRender_JSgGb7 jSgGb713 = jSgGb73;
                                            try {
                                                DeqBrqJkz(arrayList9, z8, jSgGb713, f36, qzuxm6b24, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, 0, i59);
                                                jSgGb76 = jSgGb713;
                                                f17 = f36;
                                                qzuxm6b11 = qzuxm6b24;
                                                ADIKda(jSgGb76, ul9uLJUM(jSgGb76) - 1);
                                                jSgGb76.ubMtR(f6rOkeW7);
                                                pCMOplmOO(jSgGb76, ezDzCv66);
                                                UgSSdblux(jSgGb76, whjgU5);
                                                i60 = i;
                                                i61 = i53;
                                                i62 = i101;
                                                i63 = i102;
                                                i64 = i93;
                                            } finally {
                                            }
                                        }
                                        int oths3 = jSgGb76.oths3(i60, i61, i64, i62, i63);
                                        i11 = i64;
                                        int i103 = i62;
                                        int i104 = i63;
                                        int i105 = i61;
                                        if (z9) {
                                            i65 = i105;
                                            qzuxm6b12 = qzuxm6b11;
                                            i66 = oths3;
                                            i67 = i103;
                                            i68 = i104;
                                            nxY6Wnl(arrayList9, z8, this, f17, qzuxm6b12, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, i59, 524288);
                                            jSgGb77 = this;
                                        } else {
                                            i65 = i105;
                                            qzuxm6b12 = qzuxm6b11;
                                            i66 = oths3;
                                            i67 = i103;
                                            i68 = i104;
                                            float f37 = f17;
                                            ixiNe f6rOkeW8 = f6rOkeW(this);
                                            DataModel_yluye ezDzCv67 = ezDzCv6(this);
                                            z47OdpLL4 whjgU6 = whjgU(this);
                                            ixiNe ixine7 = ixiNe.ADIKda;
                                            EffectDef_merbN6e.YjE2wtb2();
                                            ubMtR(ixiNe.ADIKda);
                                            pCMOplmOO(this, null);
                                            UgSSdblux(this, null);
                                            ADIKda(this, ul9uLJUM(this) + 1);
                                            try {
                                                nxY6Wnl(arrayList9, z8, this, f37, qzuxm6b12, list, map4, map3, fArr15, j, j2, map, map2, i, f16, f29, i59, 524288);
                                                jSgGb77 = this;
                                            } catch (Throwable th5) {
                                                ADIKda(this, ul9uLJUM(this) - 1);
                                                ubMtR(f6rOkeW8);
                                                pCMOplmOO(this, ezDzCv67);
                                                UgSSdblux(this, whjgU6);
                                                throw th5;
                                            }
                                        }
                                        int i106 = i66;
                                        if (i106 != 0) {
                                            i71 = i65;
                                            GLRender_iAknp.ul9uLJUM(jSgGb77.whjgU, i71);
                                            iaknp9 = iaknp8;
                                            i69 = i67;
                                            i70 = i68;
                                            iaknp9.qLct9R1Ik(0, 0, i69, i70);
                                            jSgGb77.wZgCypW(i106, 5);
                                        } else {
                                            iaknp9 = iaknp8;
                                            i69 = i67;
                                            i70 = i68;
                                            i71 = i65;
                                        }
                                        qzuxm6b7 = qzuxm6b12;
                                        i25 = i71;
                                        iaknp3 = iaknp9;
                                        fArr5 = fArr15;
                                        i58 = i69;
                                        i24 = i70;
                                    }
                                    f14 = f16;
                                    f13 = f29;
                                    if (z7) {
                                    }
                                    jSgGb73 = this;
                                    i85 = i58;
                                } else {
                                    i22 = krCyMP;
                                    i23 = RJNeFuOXC;
                                    i24 = i84;
                                    iaknp3 = r12;
                                    iArr3 = iArr8;
                                    qzuxm6b7 = qzuxm6b6;
                                    s3jQSesO = s3jQSesO4;
                                    f13 = f29;
                                    f14 = f26;
                                    fArr5 = fArr18;
                                    i25 = i18;
                                    i26 = i15;
                                    i27 = 1;
                                    z9 = z13;
                                }
                                int i107 = vMWSEP5G == 0 ? vMWSEP5G : i11;
                                if (yAWRFT8N != null) {
                                    i29 = i85;
                                    K9OlLG = 0;
                                    i28 = 0;
                                } else {
                                    float f38 = qzuxm6b7 != null ? qzuxm6b7.f6rOkeW : (-f14) / 2.0f;
                                    float f39 = qzuxm6b7 != null ? qzuxm6b7.whjgU : (-f13) / 2.0f;
                                    float f40 = qzuxm6b7 != null ? qzuxm6b7.ezDzCv6 : f14;
                                    float f41 = qzuxm6b7 != null ? qzuxm6b7.ul9uLJUM : f13;
                                    float[] fArr19 = new float[4];
                                    i28 = 0;
                                    fArr19[0] = f4 + f38;
                                    fArr19[i27] = f5 + f39;
                                    fArr19[2] = f40;
                                    fArr19[3] = f41;
                                    int i108 = i85;
                                    i29 = i108;
                                    K9OlLG = jSgGb73.K9OlLG(yAWRFT8N, wrzndvw, i107, i25, i11, i108, i24, fArr19);
                                }
                                int i109 = K9OlLG == 0 ? K9OlLG : i107;
                                if (z9) {
                                    fArr6 = fArr5;
                                    arrayList7 = arrayList5;
                                    fArr7 = null;
                                } else {
                                    qZUxm6b qzuxm6b25 = jSgGb73.ezDzCv6.l844Z;
                                    HFMOOd6dn(jSgGb73, qzuxm6b7);
                                    fArr6 = fArr5;
                                    arrayList7 = arrayList5;
                                    try {
                                        fArr7 = jSgGb73.KGq6Kc274(arrayList7, map, list, fArr6, map3, true);
                                    } finally {
                                    }
                                }
                                float f42 = qzuxm6b7 == null ? qzuxm6b7.f6rOkeW : (-f14) / 2.0f;
                                float f43 = qzuxm6b7 == null ? qzuxm6b7.whjgU : (-f13) / 2.0f;
                                float f44 = qzuxm6b7 == null ? qzuxm6b7.ezDzCv6 : f14;
                                float f45 = qzuxm6b7 == null ? qzuxm6b7.ul9uLJUM : f13;
                                i30 = (z14 && !z15 && list2 == null) ? i28 : i27;
                                if (!z14) {
                                    fArr8 = Graphics_yhKfRoIU.RJNeFuOXC(jSgGb73.XONlhL95(jSgGb73.ezDzCv6.f6rOkeW), m9fuur3, f42, f43, f44, f45, f30, f31);
                                    floatBuffer = yd76zTXPk.ezDzCv6;
                                } else if (i30 != 0) {
                                    fArr8 = Graphics_yhKfRoIU.IlzY9q(fArr, m9fuur3, f42, f43, f44, f45, f30, f31);
                                    floatBuffer = yd76zTXPk.ezDzCv6;
                                } else {
                                    fArr8 = jSgGb73.ezDzCv6.nccOKIk2y;
                                    floatBuffer = yd76zTXPk.whjgU;
                                }
                                float[] fArr20 = fArr8;
                                FloatBuffer floatBuffer3 = floatBuffer;
                                list5 = (List) map4.get(wrzndvw.HFMOOd6dn());
                                if (list5 != null) {
                                    list9 = list5;
                                }
                                S3jQSesO s3jQSesO5 = s3jQSesO;
                                if (!list9.isEmpty() || (s3jQSesO5 != null && jSgGb73.iOwM6EM(s3jQSesO5))) {
                                    i31 = i30;
                                    i32 = i28;
                                    ynjcihk5 = null;
                                    fArr7 = xuhRWx0Hg.xBmcM;
                                } else {
                                    if (z9) {
                                        i31 = i30;
                                        i32 = i28;
                                        ynjcihk5 = null;
                                    } else {
                                        qZUxm6b qzuxm6b26 = jSgGb73.ezDzCv6.l844Z;
                                        HFMOOd6dn(jSgGb73, qzuxm6b7);
                                        try {
                                            ixiNe f6rOkeW9 = f6rOkeW(jSgGb73);
                                            DataModel_yluye ezDzCv68 = ezDzCv6(jSgGb73);
                                            z47OdpLL4 whjgU7 = whjgU(jSgGb73);
                                            ixiNe ixine8 = ixiNe.ADIKda;
                                            EffectDef_merbN6e.YjE2wtb2();
                                            jSgGb73.ubMtR(ixiNe.ADIKda);
                                            pCMOplmOO(jSgGb73, null);
                                            UgSSdblux(jSgGb73, null);
                                            ADIKda(jSgGb73, ul9uLJUM(jSgGb73) + 1);
                                            i31 = i30;
                                            ynjcihk5 = null;
                                            i32 = i28;
                                            try {
                                                float[] KGq6Kc2742 = jSgGb73.KGq6Kc274(arrayList7, map, list, fArr6, map3, true);
                                                HFMOOd6dn(jSgGb73, qzuxm6b26);
                                                fArr7 = KGq6Kc2742;
                                            } finally {
                                            }
                                        } finally {
                                        }
                                    }
                                    if (fArr7 == null) {
                                        fArr7 = xuhRWx0Hg.xBmcM;
                                    }
                                }
                                float[] fArr21 = fArr7;
                                float[] hRCPsn = (i31 != 0 || list9.isEmpty()) ? fArr21 : jSgGb73.hRCPsn(fArr21, fArr20);
                                if (!list9.isEmpty()) {
                                    Iterator it5 = list9.iterator();
                                    while (it5.hasNext()) {
                                        if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it5.next()).whjgU(), EffectDef_X5eGk7w.HFMOOd6dn.ezDzCv6())) {
                                            ynjcihk52 = ModelVideoImportPipeline.nxY6Wnl(fArr21);
                                            break;
                                        }
                                    }
                                }
                                ynjcihk52 = ynjcihk5;
                                if (z14 || z9 || s3jQSesO5 != null) {
                                    i33 = i14;
                                    ynjcihk53 = ynjcihk5;
                                } else {
                                    i33 = i14;
                                    ynjcihk53 = jSgGb73.Kw4VCW3(i33, fArr20);
                                }
                                i34 = (list9.isEmpty() || (qzuxm6b17 != null && jSgGb73.ezDzCv6.rj2oTU.containsKey(wrzndvw.HFMOOd6dn())) || ynjcihk53 != null) ? i27 : i32;
                                float[] fArr22 = new float[4];
                                fArr22[i32] = f42;
                                fArr22[i27] = f43;
                                fArr22[2] = f44;
                                fArr22[3] = f45;
                                if (jSgGb73.ezDzCv6.rj2oTU.containsKey(wrzndvw.HFMOOd6dn())) {
                                    wG8XtF = ynjcihk5;
                                    s3jQSesO2 = s3jQSesO5;
                                } else if (i34 == 0) {
                                    s3jQSesO2 = s3jQSesO5;
                                    wG8XtF = YjE2wtb2(jSgGb73, wrzndvw, map, fArr, f30, f31, z14, fArr22);
                                } else {
                                    s3jQSesO2 = s3jQSesO5;
                                    xuhRWx0Hg xuhrwx0hg3 = jSgGb73.ezDzCv6;
                                    int i110 = i26;
                                    xuhrwx0hg3.UgSSdblux = i110;
                                    xuhrwx0hg3.HFMOOd6dn = i33;
                                    float[] fArr23 = hRCPsn;
                                    i35 = i110;
                                    List list13 = list9;
                                    fArr9 = fArr23;
                                    fArr10 = fArr20;
                                    list6 = list13;
                                    wG8XtF = jSgGb73.wG8XtF(wrzndvw, map, fArr, f30, f31, z14, fArr22, false, jSgGb73.xBmcM(wrzndvw, list13, j, fArr23));
                                    xuhRWx0Hg xuhrwx0hg4 = jSgGb73.ezDzCv6;
                                    xuhrwx0hg4.UgSSdblux = i22;
                                    xuhrwx0hg4.HFMOOd6dn = i23;
                                    if (i34 == 0 || wG8XtF != null) {
                                        jSgGb73.UgSSdblux.O6GpiiET(i35, i33);
                                        xuhrwx0hg = jSgGb73.ezDzCv6;
                                        if (xuhrwx0hg.wG8XtF != 0 && xuhrwx0hg.YjE2wtb2 != 0 && jSgGb73.IlzY9q() != 0 && jSgGb73.bZnQgG() != 0) {
                                            if (jSgGb73.f14kZkD(list6)) {
                                                iArr4 = iArr2;
                                                i36 = i32;
                                            } else {
                                                iArr4 = iArr2;
                                                i36 = jSgGb73.wDcZsq(iArr3[i32], iArr4);
                                            }
                                            GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, jSgGb73.ezDzCv6.wG8XtF);
                                            if (i34 == 0) {
                                                GLRender_iAknp.wZgCypW(jSgGb73.whjgU, jSgGb73.ezDzCv6.YjE2wtb2);
                                                int i111 = i32;
                                                GLRender_iAknp iaknp12 = iaknp3;
                                                iaknp12.qLct9R1Ik(i111, i111, i35, i33);
                                                iaknp12.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                                iaknp12.l844Z(16384);
                                                iaknp12.pCMOplmOO(3042);
                                                GLRender_DoSOwRon doSOwRon3 = jSgGb73.ul9uLJUM.UgSSdblux;
                                                if (doSOwRon3 != null) {
                                                    i32 = i111;
                                                    f15 = 0.0f;
                                                    int i112 = i109;
                                                    float[] fArr24 = fArr10;
                                                    i38 = i35;
                                                    i48 = 3042;
                                                    iaknp4 = iaknp12;
                                                    lfEweIeJ(jSgGb73, doSOwRon3, i112, fArr24, jSgGb73.l844Z.AAWjF6fH, 1.0f, floatBuffer3, null, 384);
                                                    jSgGb74 = jSgGb73;
                                                    i37 = i112;
                                                    fArr11 = fArr24;
                                                    floatBuffer2 = floatBuffer3;
                                                } else {
                                                    i32 = i111;
                                                    f15 = 0.0f;
                                                    floatBuffer2 = floatBuffer3;
                                                    i37 = i109;
                                                    iaknp4 = iaknp12;
                                                    jSgGb74 = jSgGb73;
                                                    fArr11 = fArr10;
                                                    i38 = i35;
                                                    i48 = 3042;
                                                }
                                                iaknp4.AAWjF6fH(i48);
                                                i109 = jSgGb74.ezDzCv6.YjE2wtb2;
                                                i39 = i31;
                                            } else {
                                                jSgGb74 = jSgGb73;
                                                floatBuffer2 = floatBuffer3;
                                                i37 = i109;
                                                fArr11 = fArr10;
                                                iaknp4 = iaknp3;
                                                f15 = TimelineKeyframeEngine.ezDzCv6;
                                                i38 = i35;
                                                i39 = i32;
                                            }
                                            if (list6.isEmpty()) {
                                                if (jSgGb74.OOSfM96gc(list6)) {
                                                    i40 = i39;
                                                    i43 = i32;
                                                    iArr5 = iArr4;
                                                    List list14 = list6;
                                                    iaknp5 = iaknp4;
                                                    ynjcihk54 = ynjcihk53;
                                                    int i113 = i38;
                                                    boolean z17 = z9;
                                                    m9fuUr m9fuur9 = m9fuur3;
                                                    float f46 = f44;
                                                    float f47 = f45;
                                                    i45 = i33;
                                                    WorkMgr_w0 RB9Whqf = jSgGb74.RB9Whqf(wrzndvw, list14, s3jQSesO2 != null ? i27 : i32, z17, i31, qzuxm6b17 != null ? i27 : i43, z14, m9fuur9, f30, f31, fArr21, f42, f43, f46, f47, fArr, i113, i45, j, j2, list, map, map2, map3, map4);
                                                    list7 = list14;
                                                    m9fuur3 = m9fuur9;
                                                    f30 = f30;
                                                    f31 = f31;
                                                    f44 = f46;
                                                    f45 = f47;
                                                    i38 = i113;
                                                    j5 = j2;
                                                    f42 = f42;
                                                    f43 = f43;
                                                    w0Var = RB9Whqf;
                                                } else {
                                                    i40 = i39;
                                                    iArr5 = iArr4;
                                                    list7 = list6;
                                                    iaknp5 = iaknp4;
                                                    i45 = i33;
                                                    ynjcihk54 = ynjcihk53;
                                                    i43 = i32;
                                                    w0Var = null;
                                                    j5 = j2;
                                                }
                                                ixiNe f6rOkeW10 = f6rOkeW(jSgGb74);
                                                DataModel_yluye ezDzCv69 = ezDzCv6(jSgGb74);
                                                z47OdpLL4 whjgU8 = whjgU(jSgGb74);
                                                ixiNe ixine9 = ixiNe.ADIKda;
                                                EffectDef_merbN6e.YjE2wtb2();
                                                jSgGb74.ubMtR(ixiNe.ADIKda);
                                                pCMOplmOO(jSgGb74, null);
                                                UgSSdblux(jSgGb74, null);
                                                ADIKda(jSgGb74, ul9uLJUM(jSgGb74) + 1);
                                                fArr12 = fArr11;
                                                GLRender_JSgGb7 jSgGb714 = jSgGb74;
                                                dSuqhX = null;
                                                try {
                                                    FvZMtrYmJ GzHHoVv = jSgGb714.GzHHoVv(wrzndvw, list7, map, j, -1L, null);
                                                    jSgGb714.OJjKHmD(jSgGb714.nATouEU(wrzndvw, j));
                                                    long ezDzCv610 = wrzndvw.ezDzCv6(j5) - wrzndvw.pCMOplmOO;
                                                    if (ezDzCv610 < 0) {
                                                        ezDzCv610 = 0;
                                                    }
                                                    jSgGb714.pyd8GKq(ezDzCv610 / 1000.0f);
                                                    yluyeVar4 = ezDzCv69;
                                                    float[] fArr25 = fArr9;
                                                    try {
                                                        V0kqJS ZcicS = jSgGb714.ZcicS(wrzndvw, list7, fArr25, map, fArr, list, j, map4);
                                                        if (ynjcihk52 == null) {
                                                            if (ZcicS != null) {
                                                                try {
                                                                    JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                                                                    if (JmgJQgjg.pCMOplmOO(((Xke4AdRM) list7.get(i43)).whjgU())) {
                                                                        ynjcihk55 = ModelVideoImportPipeline.nxY6Wnl(fArr21);
                                                                    }
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    jSgGb74 = this;
                                                                    ixine = f6rOkeW10;
                                                                    z47odpll4 = whjgU8;
                                                                    ADIKda(jSgGb74, ul9uLJUM(jSgGb74) - 1);
                                                                    jSgGb74.ubMtR(ixine);
                                                                    pCMOplmOO(jSgGb74, yluyeVar4);
                                                                    UgSSdblux(jSgGb74, z47odpll4);
                                                                    throw th;
                                                                }
                                                            }
                                                            ynjcihk55 = null;
                                                        } else {
                                                            ynjcihk55 = ynjcihk52;
                                                        }
                                                        int i114 = ynjcihk55 != null ? i37 : i43;
                                                        ?? r13 = wrzndvw.UgSSdblux() == null ? i27 : i43;
                                                        if (w0Var != null) {
                                                            i46 = i38;
                                                            fArr13 = w0Var.rGxYDgGQl();
                                                        } else {
                                                            i46 = i38;
                                                            fArr13 = null;
                                                        }
                                                        int v1apS = w0Var != null ? w0Var.v1apS() : i43;
                                                        if (w0Var != null) {
                                                            i47 = i45;
                                                            fArr14 = w0Var.O6GpiiET();
                                                        } else {
                                                            i47 = i45;
                                                            fArr14 = null;
                                                        }
                                                        ixine = f6rOkeW10;
                                                        jSgGb74 = this;
                                                        m9fuur4 = m9fuur3;
                                                        int i115 = i46;
                                                        try {
                                                            i109 = Rp8Yo(jSgGb74, list7, fArr25, i115, i47, GzHHoVv, i114, i29, i24, ynjcihk55, i36, r13, 0, null, ZcicS, null, fArr13, v1apS, fArr14, wrzndvw.HFMOOd6dn(), 45056);
                                                            i42 = i115;
                                                            i41 = i47;
                                                            ADIKda(jSgGb74, ul9uLJUM(jSgGb74) - 1);
                                                            jSgGb74.ubMtR(ixine);
                                                            pCMOplmOO(jSgGb74, yluyeVar4);
                                                            UgSSdblux(jSgGb74, whjgU8);
                                                            iaknp4 = iaknp5;
                                                            iaknp4.qLct9R1Ik(i43, i43, i42, i41);
                                                            wDlSSn = ynjcihk54;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            z47odpll4 = whjgU8;
                                                            yluyeVar4 = yluyeVar4;
                                                            ADIKda(jSgGb74, ul9uLJUM(jSgGb74) - 1);
                                                            jSgGb74.ubMtR(ixine);
                                                            pCMOplmOO(jSgGb74, yluyeVar4);
                                                            UgSSdblux(jSgGb74, z47odpll4);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        jSgGb74 = jSgGb714;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    jSgGb74 = jSgGb714;
                                                    yluyeVar4 = ezDzCv69;
                                                }
                                            } else {
                                                i40 = i39;
                                                fArr12 = fArr11;
                                                iArr5 = iArr4;
                                                i41 = i33;
                                                i42 = i38;
                                                i43 = i32;
                                                m9fuur4 = m9fuur3;
                                                dSuqhX = null;
                                                wDlSSn = ynjcihk53;
                                            }
                                            int i116 = i109;
                                            if (wDlSSn != null) {
                                                i116 = jSgGb74.JN3AEsbZ(i116, i42, i41, wDlSSn);
                                            }
                                            nRQYckxJL = wG8XtF == null ? jSgGb74.UgSSdblux.nRQYckxJL(i116, i42, i41, wG8XtF, 0) : i116;
                                            i44 = i40;
                                            GLRender_iAknp.ul9uLJUM(jSgGb74.whjgU, iArr3[i43]);
                                            iaknp4.qLct9R1Ik(iArr5[i43], iArr5[i27], iArr5[2], iArr5[3]);
                                            if (ETXmI) {
                                                iaknp4.AAWjF6fH(3089);
                                            }
                                            float[] fArr26 = i44 != 0 ? jSgGb74.ezDzCv6.nccOKIk2y : fArr12;
                                            FloatBuffer floatBuffer4 = i44 != 0 ? yd76zTXPk.whjgU : floatBuffer2;
                                            if (list2 != null) {
                                                if (i44 != 0) {
                                                    arrayList8 = EffectDef_rFNUJbAal.Nz1TwXGk(list2, jSgGb74.NUNRJ(fArr12), f42, f43, f44, f45);
                                                    if (arrayList8 == 0) {
                                                        float f48 = fArr3 != null ? (fArr3[i43] + fArr3[2]) / 2.0f : f30;
                                                        if (fArr3 != null) {
                                                            f31 = (fArr3[i27] + fArr3[3]) / 2.0f;
                                                        }
                                                        float f49 = f31;
                                                        if (!list2.isEmpty()) {
                                                            Iterator it6 = list2.iterator();
                                                            while (it6.hasNext()) {
                                                                if (((J9QzZ) it6.next()).f6rOkeW(f48, f49) < f15) {
                                                                    arrayList8 = Timeline_xc1.LjzdkTaiR(EffectDef_rFNUJbAal.l844Z);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    float f50 = f42;
                                                    float f51 = f43;
                                                    float f52 = f44;
                                                    float f53 = f45;
                                                    arrayList8 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                                    Iterator it7 = list2.iterator();
                                                    while (it7.hasNext()) {
                                                        arrayList8.add(((J9QzZ) it7.next()).whjgU(f50, f51, f52, f53));
                                                    }
                                                }
                                                dSuqhX2 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                                                if (dSuqhX2 != null || dSuqhX2.ul9uLJUM()) {
                                                    dSuqhX2 = dSuqhX;
                                                }
                                                float f54 = m9fuur4.UgSSdblux * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f);
                                                if (dSuqhX2 == null && dSuqhX2.whjgU() != 0 && dSuqhX2.ezDzCv6() > f15) {
                                                    GLRender_DoSOwRon tbvUv = jSgGb74.tbvUv();
                                                    GLRender_GX4rmNf gX4rmNf = jSgGb74.l844Z;
                                                    gX4rmNf.ul9uLJUM(tbvUv, 3553, nRQYckxJL, fArr26, gX4rmNf.AAWjF6fH, f54, floatBuffer4, dSuqhX2, arrayList8, 0);
                                                    return;
                                                } else {
                                                    FloatBuffer floatBuffer5 = floatBuffer4;
                                                    doSOwRon = jSgGb74.ul9uLJUM.UgSSdblux;
                                                    if (doSOwRon == null) {
                                                        lfEweIeJ(jSgGb74, doSOwRon, nRQYckxJL, fArr26, jSgGb74.l844Z.AAWjF6fH, f54, floatBuffer5, arrayList8, 256);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            arrayList8 = dSuqhX;
                                            dSuqhX2 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                                            if (dSuqhX2 != null) {
                                            }
                                            dSuqhX2 = dSuqhX;
                                            float f542 = m9fuur4.UgSSdblux * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f);
                                            if (dSuqhX2 == null) {
                                            }
                                            FloatBuffer floatBuffer52 = floatBuffer4;
                                            doSOwRon = jSgGb74.ul9uLJUM.UgSSdblux;
                                            if (doSOwRon == null) {
                                            }
                                        }
                                    }
                                    jSgGb74 = jSgGb73;
                                    int i117 = i109;
                                    fArr12 = fArr10;
                                    i43 = i32;
                                    m9fuur4 = m9fuur3;
                                    iArr5 = iArr2;
                                    dSuqhX = null;
                                    f15 = TimelineKeyframeEngine.ezDzCv6;
                                    floatBuffer2 = floatBuffer3;
                                    iaknp4 = iaknp3;
                                    i44 = i43;
                                    nRQYckxJL = i117;
                                    GLRender_iAknp.ul9uLJUM(jSgGb74.whjgU, iArr3[i43]);
                                    iaknp4.qLct9R1Ik(iArr5[i43], iArr5[i27], iArr5[2], iArr5[3]);
                                    if (ETXmI) {
                                    }
                                    if (i44 != 0) {
                                    }
                                    if (i44 != 0) {
                                    }
                                    if (list2 != null) {
                                    }
                                    arrayList8 = dSuqhX;
                                    dSuqhX2 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                                    if (dSuqhX2 != null) {
                                    }
                                    dSuqhX2 = dSuqhX;
                                    float f5422 = m9fuur4.UgSSdblux * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f);
                                    if (dSuqhX2 == null) {
                                    }
                                    FloatBuffer floatBuffer522 = floatBuffer4;
                                    doSOwRon = jSgGb74.ul9uLJUM.UgSSdblux;
                                    if (doSOwRon == null) {
                                    }
                                }
                                fArr9 = hRCPsn;
                                fArr10 = fArr20;
                                list6 = list9;
                                i35 = i26;
                                xuhRWx0Hg xuhrwx0hg42 = jSgGb73.ezDzCv6;
                                xuhrwx0hg42.UgSSdblux = i22;
                                xuhrwx0hg42.HFMOOd6dn = i23;
                                if (i34 == 0) {
                                }
                                jSgGb73.UgSSdblux.O6GpiiET(i35, i33);
                                xuhrwx0hg = jSgGb73.ezDzCv6;
                                if (xuhrwx0hg.wG8XtF != 0) {
                                    if (jSgGb73.f14kZkD(list6)) {
                                    }
                                    GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, jSgGb73.ezDzCv6.wG8XtF);
                                    if (i34 == 0) {
                                    }
                                    if (list6.isEmpty()) {
                                    }
                                    int i1162 = i109;
                                    if (wDlSSn != null) {
                                    }
                                    if (wG8XtF == null) {
                                    }
                                    i44 = i40;
                                    GLRender_iAknp.ul9uLJUM(jSgGb74.whjgU, iArr3[i43]);
                                    iaknp4.qLct9R1Ik(iArr5[i43], iArr5[i27], iArr5[2], iArr5[3]);
                                    if (ETXmI) {
                                    }
                                    if (i44 != 0) {
                                    }
                                    if (i44 != 0) {
                                    }
                                    if (list2 != null) {
                                    }
                                    arrayList8 = dSuqhX;
                                    dSuqhX2 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                                    if (dSuqhX2 != null) {
                                    }
                                    dSuqhX2 = dSuqhX;
                                    float f54222 = m9fuur4.UgSSdblux * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f);
                                    if (dSuqhX2 == null) {
                                    }
                                    FloatBuffer floatBuffer5222 = floatBuffer4;
                                    doSOwRon = jSgGb74.ul9uLJUM.UgSSdblux;
                                    if (doSOwRon == null) {
                                    }
                                }
                                jSgGb74 = jSgGb73;
                                int i1172 = i109;
                                fArr12 = fArr10;
                                i43 = i32;
                                m9fuur4 = m9fuur3;
                                iArr5 = iArr2;
                                dSuqhX = null;
                                f15 = TimelineKeyframeEngine.ezDzCv6;
                                floatBuffer2 = floatBuffer3;
                                iaknp4 = iaknp3;
                                i44 = i43;
                                nRQYckxJL = i1172;
                                GLRender_iAknp.ul9uLJUM(jSgGb74.whjgU, iArr3[i43]);
                                iaknp4.qLct9R1Ik(iArr5[i43], iArr5[i27], iArr5[2], iArr5[3]);
                                if (ETXmI) {
                                }
                                if (i44 != 0) {
                                }
                                if (i44 != 0) {
                                }
                                if (list2 != null) {
                                }
                                arrayList8 = dSuqhX;
                                dSuqhX2 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                                if (dSuqhX2 != null) {
                                }
                                dSuqhX2 = dSuqhX;
                                float f542222 = m9fuur4.UgSSdblux * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f);
                                if (dSuqhX2 == null) {
                                }
                                FloatBuffer floatBuffer52222 = floatBuffer4;
                                doSOwRon = jSgGb74.ul9uLJUM.UgSSdblux;
                                if (doSOwRon == null) {
                                }
                            }
                            i13 = f6rOkeW;
                            if (z7) {
                            }
                            if (!z7) {
                            }
                            if (s3jQSesO4 == null) {
                            }
                            arrayList3 = arrayList20;
                            arrayList4 = arrayList18;
                            size = arrayList3.size();
                            i17 = size;
                            if (i17 < arrayList3.size()) {
                            }
                            int[] iArr82 = new int[1];
                            ?? r122 = iaknp2;
                            r122.LyrUgTu(iArr82, 36006, 0);
                            ETXmI = r122.ETXmI(3089);
                            if (ETXmI) {
                            }
                            r122.getClass();
                            int krCyMP2 = jSgGb73.krCyMP();
                            int RJNeFuOXC2 = jSgGb73.RJNeFuOXC();
                            xuhRWx0Hg xuhrwx0hg22 = jSgGb73.ezDzCv6;
                            xuhrwx0hg22.UgSSdblux = i85;
                            xuhrwx0hg22.HFMOOd6dn = i84;
                            if (vMWSEP5G != 0) {
                            }
                            if (vMWSEP5G == 0) {
                            }
                            if (yAWRFT8N != null) {
                            }
                            if (K9OlLG == 0) {
                            }
                            if (z9) {
                            }
                            float f422 = qzuxm6b7 == null ? qzuxm6b7.f6rOkeW : (-f14) / 2.0f;
                            float f432 = qzuxm6b7 == null ? qzuxm6b7.whjgU : (-f13) / 2.0f;
                            if (qzuxm6b7 == null) {
                            }
                            if (qzuxm6b7 == null) {
                            }
                            if (z14) {
                            }
                            if (!z14) {
                            }
                            float[] fArr202 = fArr8;
                            FloatBuffer floatBuffer32 = floatBuffer;
                            list5 = (List) map4.get(wrzndvw.HFMOOd6dn());
                            if (list5 != null) {
                            }
                            S3jQSesO s3jQSesO52 = s3jQSesO;
                            if (list9.isEmpty()) {
                            }
                            i31 = i30;
                            i32 = i28;
                            ynjcihk5 = null;
                            fArr7 = xuhRWx0Hg.xBmcM;
                            float[] fArr212 = fArr7;
                            if (i31 != 0) {
                            }
                            if (!list9.isEmpty()) {
                            }
                            ynjcihk52 = ynjcihk5;
                            if (z14) {
                            }
                            i33 = i14;
                            ynjcihk53 = ynjcihk5;
                            if (list9.isEmpty()) {
                            }
                            float[] fArr222 = new float[4];
                            fArr222[i32] = f422;
                            fArr222[i27] = f432;
                            fArr222[2] = f44;
                            fArr222[3] = f45;
                            if (jSgGb73.ezDzCv6.rj2oTU.containsKey(wrzndvw.HFMOOd6dn())) {
                            }
                            fArr9 = hRCPsn;
                            fArr10 = fArr202;
                            list6 = list9;
                            i35 = i26;
                            xuhRWx0Hg xuhrwx0hg422 = jSgGb73.ezDzCv6;
                            xuhrwx0hg422.UgSSdblux = i22;
                            xuhrwx0hg422.HFMOOd6dn = i23;
                            if (i34 == 0) {
                            }
                            jSgGb73.UgSSdblux.O6GpiiET(i35, i33);
                            xuhrwx0hg = jSgGb73.ezDzCv6;
                            if (xuhrwx0hg.wG8XtF != 0) {
                            }
                            jSgGb74 = jSgGb73;
                            int i11722 = i109;
                            fArr12 = fArr10;
                            i43 = i32;
                            m9fuur4 = m9fuur3;
                            iArr5 = iArr2;
                            dSuqhX = null;
                            f15 = TimelineKeyframeEngine.ezDzCv6;
                            floatBuffer2 = floatBuffer32;
                            iaknp4 = iaknp3;
                            i44 = i43;
                            nRQYckxJL = i11722;
                            GLRender_iAknp.ul9uLJUM(jSgGb74.whjgU, iArr3[i43]);
                            iaknp4.qLct9R1Ik(iArr5[i43], iArr5[i27], iArr5[2], iArr5[3]);
                            if (ETXmI) {
                            }
                            if (i44 != 0) {
                            }
                            if (i44 != 0) {
                            }
                            if (list2 != null) {
                            }
                            arrayList8 = dSuqhX;
                            dSuqhX2 = (DSuqhX) map3.get(wrzndvw.HFMOOd6dn());
                            if (dSuqhX2 != null) {
                            }
                            dSuqhX2 = dSuqhX;
                            float f5422222 = m9fuur4.UgSSdblux * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f);
                            if (dSuqhX2 == null) {
                            }
                            FloatBuffer floatBuffer522222 = floatBuffer4;
                            doSOwRon = jSgGb74.ul9uLJUM.UgSSdblux;
                            if (doSOwRon == null) {
                            }
                        }
                        jSgGb72 = jSgGb79;
                        i11 = intValue2;
                        i12 = i10;
                        list4 = list10;
                        if (!jSgGb72.AAWjF6fH.wG8XtF) {
                        }
                        if (qzuxm6b20 == null) {
                        }
                    } finally {
                    }
                }
            }
            i7 = i5;
            Ads_i8 = i6;
            z6 = z3;
        }
        th = null;
        if (str != null) {
        }
        if (str == null) {
            it = MknLd6D.iterator();
            int i802 = 0;
            while (it.hasNext()) {
            }
            UI_i9 = i802;
            if (str == null) {
            }
            if (uvZhFkX != null) {
            }
            String str22 = str;
            GLRender_JSgGb7 jSgGb792 = jSgGb7;
            int i812 = UI_i9;
            qZUxm6b qzuxm6b182 = qzuxm6b15;
            boolean z132 = Ads_z;
            float f262 = UI_f7;
            float f272 = f8;
            qZUxm6b qzuxm6b192 = qzuxm6b5;
            m9fuUr m9fuur82 = m9fuur2;
            int i822 = Ads_i8;
            float f282 = f10;
            boolean z142 = z6;
            ArrayList arrayList182 = MknLd6D;
            ArrayList arrayList192 = arrayList2;
            List list102 = list3;
            yluyeVar3 = yluyeVar2;
            boolean z152 = z11;
            int i832 = i7;
            boolean jFnKp2 = jFnKp(yluyeVar3, wrzndvw, jSgGb792, map4, qzuxm6b17, qzuxm6b182, f262, f272, z132, z142, z152, list2, m9fuur82, f12, f282, fArr, i832, i76, i822, i77, map, j, arrayList192, list, fArr4, map3);
            qZUxm6b qzuxm6b202 = qzuxm6b182;
            float f292 = f272;
            int i842 = i77;
            float[] fArr182 = fArr4;
            float f302 = f12;
            float f312 = f282;
            int i852 = i76;
            ArrayList arrayList202 = arrayList192;
            if (yluyeVar3 == null) {
            }
        }
        UI_i9 = 0;
        if (str == null) {
        }
        if (uvZhFkX != null) {
        }
        String str222 = str;
        GLRender_JSgGb7 jSgGb7922 = jSgGb7;
        int i8122 = UI_i9;
        qZUxm6b qzuxm6b1822 = qzuxm6b15;
        boolean z1322 = Ads_z;
        float f2622 = UI_f7;
        float f2722 = f8;
        qZUxm6b qzuxm6b1922 = qzuxm6b5;
        m9fuUr m9fuur822 = m9fuur2;
        int i8222 = Ads_i8;
        float f2822 = f10;
        boolean z1422 = z6;
        ArrayList arrayList1822 = MknLd6D;
        ArrayList arrayList1922 = arrayList2;
        List list1022 = list3;
        yluyeVar3 = yluyeVar2;
        boolean z1522 = z11;
        int i8322 = i7;
        boolean jFnKp22 = jFnKp(yluyeVar3, wrzndvw, jSgGb7922, map4, qzuxm6b17, qzuxm6b1822, f2622, f2722, z1322, z1422, z1522, list2, m9fuur822, f12, f2822, fArr, i8322, i76, i8222, i77, map, j, arrayList1922, list, fArr4, map3);
        qZUxm6b qzuxm6b2022 = qzuxm6b1822;
        float f2922 = f2722;
        int i8422 = i77;
        float[] fArr1822 = fArr4;
        float f3022 = f12;
        float f3122 = f2822;
        int i8522 = i76;
        ArrayList arrayList2022 = arrayList1922;
        if (yluyeVar3 == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r10.longValue() != r11) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6 A[LOOP:0: B:41:0x008c->B:49:0x00e6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0108 A[EDGE_INSN: B:50:0x0108->B:51:0x0108 BREAK  A[LOOP:0: B:41:0x008c->B:49:0x00e6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int CaRhJh1(String str, int i, int i2, int i3, APn8W aPn8W) {
        long j;
        int pCMOplmOO;
        Object next;
        Map.Entry entry;
        HXViayZ hXViayZ = (HXViayZ) this.w1oFEcp8.get(str);
        if (hXViayZ == null || hXViayZ.whjgU != i) {
            hXViayZ = null;
        }
        long j2 = 1;
        if (hXViayZ != null && hXViayZ.ul9uLJUM) {
            long j3 = this.NypfFTf + 1;
            this.NypfFTf = j3;
            hXViayZ.ezDzCv6 = j3;
            return hXViayZ.f6rOkeW;
        }
        if (hXViayZ == null) {
            Integer num = (Integer) this.UhKhm3qDn.put(str, Integer.valueOf(i));
            if (num == null || num.intValue() != i) {
                this.EdgpIq.put(str, Long.valueOf(this.v1apS));
                return 0;
            }
            if (this.AAWjF6fH.wG8XtF) {
                Long l = (Long) this.EdgpIq.get(str);
                long j4 = this.v1apS;
                if (l != null) {
                }
            }
        }
        if (hXViayZ != null) {
            pCMOplmOO = hXViayZ.f6rOkeW;
            j = 1;
        } else {
            HXViayZ hXViayZ2 = (HXViayZ) this.w1oFEcp8.remove(str);
            if (hXViayZ2 != null) {
                this.l844Z.whjgU(1, new int[]{hXViayZ2.f6rOkeW});
            }
            while (true) {
                if (this.w1oFEcp8.size() < 2) {
                    j = j2;
                    break;
                }
                Set entrySet = this.w1oFEcp8.entrySet();
                entrySet.getClass();
                Iterator it = entrySet.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j5 = ((HXViayZ) ((Map.Entry) next).getValue()).ezDzCv6;
                        while (true) {
                            Object next2 = it.next();
                            j = j2;
                            long j6 = ((HXViayZ) ((Map.Entry) next2).getValue()).ezDzCv6;
                            if (j5 > j6) {
                                j5 = j6;
                                next = next2;
                            }
                            if (!it.hasNext()) {
                                break;
                            }
                            j2 = j;
                        }
                        entry = (Map.Entry) next;
                        if (entry != null) {
                            break;
                        }
                        this.l844Z.whjgU(1, new int[]{((HXViayZ) entry.getValue()).f6rOkeW});
                        this.w1oFEcp8.remove(entry.getKey());
                        j2 = j;
                    }
                } else {
                    next = null;
                }
                j = j2;
                entry = (Map.Entry) next;
                if (entry != null) {
                }
            }
            pCMOplmOO = this.l844Z.pCMOplmOO(i2, i3, null, "groupTail");
        }
        if (pCMOplmOO != 0) {
            GLRender_iAknp.wZgCypW(this.whjgU, pCMOplmOO);
            this.whjgU.getClass();
            GLES20.glViewport(0, 0, i2, i3);
            this.whjgU.getClass();
            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            this.whjgU.getClass();
            GLES20.glClear(16384);
            xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
            boolean Ads_z = xuhrwx0hg.LjzdkTaiR;
            xuhrwx0hg.LjzdkTaiR = false;
            aPn8W.f6rOkeW();
            xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
            boolean z2 = xuhrwx0hg2.LjzdkTaiR;
            boolean z3 = !z2;
            xuhrwx0hg2.LjzdkTaiR = Ads_z || z2;
            HashMap hashMap = this.w1oFEcp8;
            long j7 = this.NypfFTf + j;
            this.NypfFTf = j7;
            int i4 = pCMOplmOO;
            hashMap.put(str, new HXViayZ(i4, j7, i, z3));
            return i4;
        }
        return 0;
    }

    public final float ChGta(wrznDVW wrzndvw, m9fuUr m9fuur, int i, int i2, int i3, float f) {
        wrzndvw.getClass();
        m9fuur.getClass();
        xIoW1C xiow1c = this.ezDzCv6.f6rOkeW;
        Float f2 = this.ezDzCv6.hnbcH;
        float floatValue = f2 != null ? f2.floatValue() : eqTAAq9U7(xiow1c);
        float QsFrG = Graphics_yhKfRoIU.QsFrG(m9fuur, i, i2, wrzndvw.ETXmI, xiow1c.f6rOkeW, xiow1c.whjgU, this.ezDzCv6.whjgU);
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        boolean Ads_z = (bR5hKZl9 instanceof dqe5KkZ) || (bR5hKZl9 instanceof I3SCFW);
        int i4 = i3 * 2;
        int i5 = i + i4;
        int i6 = i2 + i4;
        float l844Z = EffectDef_FnJjO.l844Z(floatValue, QsFrG, i5, i6, Ads_z);
        if (this.AAWjF6fH.wG8XtF && f > 1.0f) {
            float l844Z2 = EffectDef_FnJjO.l844Z(floatValue * f, QsFrG, i5, i6, Ads_z);
            int YjE2wtb2 = this.UgSSdblux.YjE2wtb2();
            if (i5 <= 0 || i6 <= 0) {
                return Math.max(l844Z, l844Z2);
            }
            float min = Math.min(4096, YjE2wtb2);
            float min2 = Math.min(min / i5, Math.min(min / i6, (float) Math.sqrt(4000000.0d / (i5 * i6))));
            if (Math.abs(l844Z2) <= Float.MAX_VALUE && !Float.isNaN(min2)) {
                return Math.max(l844Z, Math.min(l844Z2, min2));
            }
        }
        return l844Z;
    }

    public final GLRender_wD1oe4 DVehOvVpO(List list, Map map, Map map2) {
        list.getClass();
        map.getClass();
        map2.getClass();
        return new GLRender_wD1oe4(this, list, map, map2, 0);
    }

    public final int Dvw0y(wrznDVW wrzndvw, long j) {
        wGMl1V wgml1v;
        LRzXLP lRzXLP;
        wrzndvw.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
        if (ynf4kkn != null) {
            List list = ynf4kkn.LyrUgTu;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Timeline_xsf5Ve8AE) obj).ul9uLJUM) {
                    arrayList.add(obj);
                }
            }
            if (!Graphics_k91.JDp16(wrzndvw) || (lRzXLP = ynf4kkn.K9OlLG) == null || (wgml1v = lRzXLP.HFMOOd6dn) == null) {
                wgml1v = wGMl1V.ETXmI;
            }
            if (!arrayList.isEmpty() || !wgml1v.isEmpty()) {
                wGMl1V Je7HgT = DepthMeshTextureRenderer.Je7HgT(arrayList, ynf4kkn.f6rOkeW.length(), wrzndvw.pCMOplmOO, wgml1v);
                if (!Je7HgT.isEmpty()) {
                    if (j < Je7HgT.ADIKda) {
                        return -1;
                    }
                    if (j > Je7HgT.AAWjF6fH) {
                        return -2;
                    }
                    int i = (int) (j / this.ezDzCv6.v1apS);
                    if (i >= 0) {
                        return i;
                    }
                }
            }
        }
        return 0;
    }

    public final boolean ETXmI(List list, List list2) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            if (this.ezDzCv6.rj2oTU.containsKey(wrzndvw.f6rOkeW)) {
                return true;
            }
            if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, wrzndvw.f6rOkeW)) {
                        arrayList.add(obj);
                    }
                }
                if (ETXmI(arrayList, list2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean EdgpIq(Voy7nJ voy7nJ, wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6, int i, int i2, float[] fArr, FloatBuffer floatBuffer, float UI_f7, int i3, List list, float[] fArr2, float f8, DSuqhX dSuqhX, List list2) {
        float Ads_f9;
        int f6rOkeW;
        float f10;
        float[] bZnQgG;
        wrzndvw.getClass();
        fArr.getClass();
        floatBuffer.getClass();
        fArr2.getClass();
        GLRender_DoSOwRon doSOwRon = this.ul9uLJUM.UgSSdblux;
        if (doSOwRon != null) {
            GLRender_J9W19SVh j9W19SVh = this.rj2oTU;
            if (j9W19SVh == null) {
                j9W19SVh = tDwmhV29();
                this.rj2oTU = j9W19SVh;
            }
            GLRender_J9W19SVh j9W19SVh2 = j9W19SVh;
            float[] fArr3 = voy7nJ.ul9uLJUM;
            float f11 = fArr3[2] - fArr3[0];
            float f12 = fArr3[3] - fArr3[1];
            if (f11 > TimelineKeyframeEngine.ezDzCv6 && f12 > TimelineKeyframeEngine.ezDzCv6 && Math.abs(f11) <= Float.MAX_VALUE && Math.abs(f12) <= Float.MAX_VALUE) {
                Float f13 = this.ezDzCv6.hnbcH;
                int[] HFMOOd6dn = GLRender_J9W19SVh.HFMOOd6dn(f11, f12, EffectDef_p54LN8d.j8bBm6Bc(Math.min(UI_f7, (f13 != null ? f13.floatValue() : eqTAAq9U7(this.ezDzCv6.f6rOkeW)) * Graphics_yhKfRoIU.QsFrG(m9fuur, f, f2, wrzndvw.ETXmI, this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU, this.ezDzCv6.whjgU)), 0.01f, 64.0f), Math.min(4096, this.UgSSdblux.YjE2wtb2()));
                boolean isEmpty = voy7nJ.l844Z.isEmpty();
                utsFAYc utsfayc = voy7nJ.f6rOkeW;
                if (isEmpty) {
                    Ads_f9 = f12;
                    f6rOkeW = j9W19SVh2.f6rOkeW(utsfayc, voy7nJ.whjgU, voy7nJ.ezDzCv6, fArr3, HFMOOd6dn[0], HFMOOd6dn[1], i, i2, fArr, floatBuffer, f3, f4, f5, f6, i3, list);
                    fArr3 = fArr3;
                } else {
                    Ads_f9 = f12;
                    f6rOkeW = j9W19SVh2.whjgU(utsfayc, voy7nJ.l844Z, fArr3, HFMOOd6dn[0], HFMOOd6dn[1], i, i2, fArr, floatBuffer, f3, f4, f5, f6, i3, list);
                }
                ArrayList arrayList = null;
                if (f6rOkeW == 0) {
                    if (this.AAWjF6fH.wG8XtF || this.ezDzCv6.ABtCvv || this.ezDzCv6.s58UT5AXy) {
                        throw new UbWvtI5(H6OWkXZ5h.VqSO4Lt("Puppet bake target could not be created ('", wrzndvw.whjgU, "')"), null);
                    }
                    this.qLct9R1Ik.add(wrzndvw.f6rOkeW);
                    return false;
                }
                if (wrzndvw.ETXmI) {
                    f10 = Ads_f9;
                    bZnQgG = Graphics_yhKfRoIU.krCyMP(this.ezDzCv6.v1apS(this.ezDzCv6.f6rOkeW), m9fuur, f, f2, fArr3[0], fArr3[1], f11, f10);
                } else {
                    f10 = Ads_f9;
                    bZnQgG = Graphics_yhKfRoIU.bZnQgG(fArr2, m9fuur, f, f2, fArr3[0], fArr3[1], f11, f10);
                }
                float f14 = f10;
                if (list2 != null) {
                    arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((J9QzZ) it.next()).whjgU(fArr3[0], fArr3[1], f11, f14));
                    }
                }
                if (dSuqhX == null || dSuqhX.f6rOkeW == 0 || dSuqhX.ezDzCv6 <= TimelineKeyframeEngine.ezDzCv6) {
                    GLRender_GX4rmNf gX4rmNf = this.l844Z;
                    gX4rmNf.ezDzCv6(doSOwRon, 3553, f6rOkeW, bZnQgG, gX4rmNf.AAWjF6fH, f8, j9W19SVh2.kYyJL6z, arrayList, 0);
                    return true;
                }
                GLRender_DoSOwRon doSOwRon2 = this.ul9uLJUM.rj2oTU;
                GLRender_GX4rmNf gX4rmNf2 = this.l844Z;
                gX4rmNf2.ul9uLJUM(doSOwRon2, 3553, f6rOkeW, bZnQgG, gX4rmNf2.AAWjF6fH, f8, j9W19SVh2.kYyJL6z, dSuqhX, arrayList, 0);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
    
        return r10.size();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int ElQwYHj(ArrayList arrayList, List list, Map map, Map map2, long j) {
        list.getClass();
        int size = arrayList.size();
        while (size > 0) {
            wrznDVW wrzndvw = (wrznDVW) arrayList.get(size - 1);
            wrzndvw.getClass();
            DSuqhX dSuqhX = (DSuqhX) map.get(wrzndvw.f6rOkeW);
            if (pE6DD.VqSO4Lt(wrzndvw) || ((dSuqhX != null && (dSuqhX.ul9uLJUM != 0 || (dSuqhX.f6rOkeW != 0 && dSuqhX.ezDzCv6 > TimelineKeyframeEngine.ezDzCv6))) || this.ETXmI(Timeline_xc1.LjzdkTaiR(wrzndvw), list))) {
                break;
            }
            GLRender_JSgGb7 jSgGb7 = this;
            List list2 = list;
            Map map3 = map2;
            long j2 = j;
            if (jSgGb7.NrZbcH(Timeline_xc1.LjzdkTaiR(wrzndvw), list2, map3, j2)) {
                break;
            }
            size--;
            this = jSgGb7;
            list = list2;
            map2 = map3;
            j = j2;
        }
        return size;
    }

    public final FvZMtrYmJ GzHHoVv(wrznDVW wrzndvw, List list, Map map, long j, long j2, DSuqhX dSuqhX) {
        m9fuUr m9fuur;
        ixiNe ixine;
        GLRender_lntaN lntan = this.UgSSdblux;
        wrzndvw.getClass();
        map.getClass();
        if (!xuhRWx0Hg.UgSSdblux(list)) {
            return null;
        }
        m9fuUr m9fuur2 = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur2 == null) {
            m9fuur2 = wrzndvw.l844Z;
        }
        m9fuUr m9fuur3 = m9fuur2;
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        long j3 = j2 >= 0 ? j2 : j;
        boolean contains = lntan.ezDzCv6.VqSO4Lt.contains(wrzndvw.f6rOkeW);
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (contains && lntan.ezDzCv6.qLct9R1Ik > TimelineKeyframeEngine.ezDzCv6 && j2 < 0) {
            f = (((lntan.ezDzCv6.qLct9R1Ik / 360.0f) * r3.v1apS) / 2.0f) / 1000.0f;
        }
        float f2 = f;
        DataModel_yluye yluyeVar = (DataModel_yluye) lntan.ezDzCv6.rj2oTU.get(wrzndvw.f6rOkeW);
        if (yluyeVar == null || (m9fuur = (m9fuUr) yluyeVar.ADIKda) == null) {
            m9fuur = m9fuur3;
        }
        float whjgU = (f6rOkeW.whjgU() * m9fuur3.HFMOOd6dn) + m9fuur3.f6rOkeW;
        float f6rOkeW2 = (f6rOkeW.f6rOkeW() * m9fuur3.pCMOplmOO) + m9fuur3.whjgU;
        float f3 = m9fuur3.ADIKda;
        float f4 = (j3 - wrzndvw.pCMOplmOO) / 1000.0f;
        float f5 = m9fuur3.UgSSdblux * (dSuqhX != null ? dSuqhX.whjgU : 1.0f);
        float whjgU2 = (f6rOkeW.whjgU() * m9fuur.HFMOOd6dn) + m9fuur.f6rOkeW;
        float f6rOkeW3 = (f6rOkeW.f6rOkeW() * m9fuur.pCMOplmOO) + m9fuur.whjgU;
        float f6 = m9fuur.ADIKda;
        DataModel_yluye yluyeVar2 = lntan.ezDzCv6.rGxYDgGQl;
        if (yluyeVar2 == null || (ixine = (ixiNe) yluyeVar2.ADIKda) == null) {
            ixine = lntan.ezDzCv6.whjgU;
        }
        return new FvZMtrYmJ(whjgU, f6rOkeW2, f3, f4, f5, f2, whjgU2, f6rOkeW3, f6, ixine, wrzndvw, m9fuur3);
    }

    public final Map HumColm(long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        dLG4I dlg4i;
        Map map5;
        Map u7AVZt5;
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        return (!Timeline_vOY1MgJ.LyrUgTu(list) || (dlg4i = this.ezDzCv6.LyrUgTu) == null || (map5 = (Map) dlg4i.invoke(Long.valueOf(j))) == null || (u7AVZt5 = u7AVZt5(map5, j, map2, map3, map4, j2)) == null) ? map : u7AVZt5;
    }

    public final boolean ICM9sxe() {
        return this.ezDzCv6.LjzdkTaiR;
    }

    public final void IexGxNR(final wrznDVW wrzndvw, final int i, final float[] fArr, long j, final long j2, final List list, final Map map, final Map map2, final Map map3, final Map map4, final List list2) {
        long j3;
        wrzndvw.getClass();
        fArr.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        kcU0z kcu0z = xuhrwx0hg.j8bBm6Bc;
        Integer VyNX2 = VyNX2(fArr, list2, -1);
        long j4 = wrzndvw.pCMOplmOO;
        long ezDzCv6 = wrzndvw.ezDzCv6(j2);
        String str = wrzndvw.f6rOkeW;
        Integer num = null;
        if (!ofb4fG((List) map4.get(str)) || VyNX2 == null) {
            j3 = j4;
        } else {
            j3 = j4;
            num = Integer.valueOf(LFT4GofUr(VyNX2.intValue(), wrzndvw, map, map2, map3, map4, j2));
        }
        xuhrwx0hg.j8bBm6Bc = new kcU0z(j, j3, ezDzCv6, str, VyNX2, num, null, 0, new HZG6iE9() { // from class: IYAPoY
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
            
                if (r1 != null) goto L22;
             */
            @Override // defpackage.HZG6iE9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj, Object obj2) {
                Map map5;
                Map map6;
                long j5;
                Map map7;
                long j6;
                Map map8;
                float[] fArr2;
                int i2;
                List list3;
                Map map9;
                long j7;
                ixiNe ixine;
                xuhRWx0Hg xuhrwx0hg2;
                long j8;
                long j9;
                ixiNe ixine2;
                float[] fArr3;
                Map map10;
                Map map11;
                long j10;
                Map map12;
                xuhRWx0Hg xuhrwx0hg3;
                long j11;
                long j12;
                Map map13;
                Xke4AdRM xke4AdRM;
                List list4 = list;
                GLRender_JSgGb7 jSgGb7 = this;
                Map map14 = map4;
                wrznDVW wrzndvw2 = wrzndvw;
                Map map15 = map;
                long j13 = j2;
                Map map16 = map2;
                Map map17 = map3;
                float[] fArr4 = fArr;
                int i3 = i;
                List list5 = list2;
                Long l = (Long) obj;
                Map map18 = map16;
                long longValue = l.longValue();
                int intValue = ((Integer) obj2).intValue();
                List u7AVZt5 = PoseTrack_hIZMnwM.u7AVZt5(list4, longValue, jSgGb7.ezDzCv6.wZgCypW);
                dLG4I dlg4i = jSgGb7.ezDzCv6.BeCsUfuE;
                if (dlg4i == null || (map5 = (Map) dlg4i.invoke(l)) == null) {
                    map5 = map14;
                }
                List list6 = (List) map14.get(wrzndvw2.f6rOkeW);
                boolean efpUr = EffectDef_kpF3wsvz.efpUr((list6 == null || (xke4AdRM = (Xke4AdRM) BVWVeKmIb.rhcemTaC(list6, intValue)) == null) ? null : xke4AdRM.f6rOkeW, "posterize_time");
                dLG4I dlg4i2 = jSgGb7.ezDzCv6.LyrUgTu;
                if (dlg4i2 == null || (map13 = (Map) dlg4i2.invoke(l)) == null) {
                    map6 = map17;
                    j5 = j13;
                    map7 = map5;
                    j6 = longValue;
                } else {
                    map7 = map5;
                    map8 = jSgGb7.u7AVZt5(map13, longValue, map18, map17, map7, j13);
                    map6 = map17;
                    j5 = j13;
                    j6 = longValue;
                }
                map8 = map15;
                String str2 = wrzndvw2.f6rOkeW;
                m9fuUr m9fuur = (m9fuUr) (efpUr ? map8.get(str2) : map15.get(str2));
                if (m9fuur == null) {
                    m9fuur = wrzndvw2.l844Z;
                }
                Map rinpGNjq6 = P70L5.rinpGNjq6(map8, new DataModel_yluye(str2, m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2015)));
                String str3 = wrzndvw2.f6rOkeW;
                Iterable iterable = (List) map7.get(str3);
                if (iterable == null) {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                Map rinpGNjq62 = P70L5.rinpGNjq6(map7, new DataModel_yluye(str3, BVWVeKmIb.tDwmhV29(iterable, intValue)));
                try {
                    try {
                        if (efpUr) {
                            xuhRWx0Hg xuhrwx0hg4 = jSgGb7.ezDzCv6;
                            if (xuhrwx0hg4.w1oFEcp8 == 0) {
                                map9 = rinpGNjq6;
                                fArr2 = fArr4;
                                i2 = i3;
                                long j14 = j5;
                                ixine = xuhrwx0hg4.ul9uLJUM(u7AVZt5, map9, j6, j14, map18);
                                j7 = j14;
                                list3 = u7AVZt5;
                                xuhRWx0Hg xuhrwx0hg5 = jSgGb7.ezDzCv6;
                                if (ixine != null || ixine.equals(xuhrwx0hg5.whjgU)) {
                                    float[] fArr5 = fArr2;
                                    int i4 = i2;
                                    Map map19 = map9;
                                    long j15 = j6;
                                    Map map20 = map6;
                                    Map map21 = map18;
                                    jSgGb7.UgSSdblux.BeCsUfuE(fArr5, j15, j7, list3, map19, map21, map20, rinpGNjq62);
                                    xuhrwx0hg2 = jSgGb7.ezDzCv6;
                                    j8 = xuhrwx0hg2.Je7HgT;
                                    xuhrwx0hg2.Je7HgT = j15;
                                    jSgGb7.BeCsUfuE(wrzndvw2, i4, fArr5, j15, j7, list3, map19, map21, P70L5.rinpGNjq6(map20, new DataModel_yluye(wrzndvw2.f6rOkeW, new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0))), rinpGNjq62, list5);
                                    xuhrwx0hg2.Je7HgT = j8;
                                } else {
                                    ixiNe ixine3 = xuhrwx0hg5.whjgU;
                                    xuhrwx0hg5.whjgU = ixine;
                                    try {
                                        fArr3 = fArr2;
                                        map10 = map18;
                                        map11 = map9;
                                        j10 = j6;
                                        jSgGb7.UgSSdblux.BeCsUfuE(fArr3, j10, j7, list3, map11, map10, map6, rinpGNjq62);
                                        map12 = map6;
                                        xuhrwx0hg3 = jSgGb7.ezDzCv6;
                                        j11 = xuhrwx0hg3.Je7HgT;
                                        xuhrwx0hg3.Je7HgT = j10;
                                        try {
                                        } catch (Throwable th) {
                                            th = th;
                                            j12 = j11;
                                            ixine2 = ixine3;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        ixine2 = ixine3;
                                    }
                                    try {
                                        try {
                                            jSgGb7.BeCsUfuE(wrzndvw2, i2, fArr3, j10, j7, list3, map11, map10, P70L5.rinpGNjq6(map12, new DataModel_yluye(wrzndvw2.f6rOkeW, new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0))), rinpGNjq62, list5);
                                            try {
                                                xuhrwx0hg3.Je7HgT = j11;
                                                xuhrwx0hg5.qLct9R1Ik(ixine3);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                xuhrwx0hg5 = xuhrwx0hg5;
                                                ixine2 = ixine3;
                                                xuhrwx0hg5.qLct9R1Ik(ixine2);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            xuhrwx0hg5 = xuhrwx0hg5;
                                            ixine2 = ixine3;
                                            j12 = j11;
                                            try {
                                                xuhrwx0hg3.Je7HgT = j12;
                                                throw th;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                xuhrwx0hg5.qLct9R1Ik(ixine2);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        j12 = j11;
                                        ixine2 = ixine3;
                                        xuhrwx0hg5 = xuhrwx0hg5;
                                    }
                                }
                                return RHta768t.f6rOkeW;
                            }
                            fArr2 = fArr4;
                        } else {
                            fArr2 = fArr4;
                        }
                        jSgGb7.BeCsUfuE(wrzndvw2, i4, fArr5, j15, j7, list3, map19, map21, P70L5.rinpGNjq6(map20, new DataModel_yluye(wrzndvw2.f6rOkeW, new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0))), rinpGNjq62, list5);
                        xuhrwx0hg2.Je7HgT = j8;
                        return RHta768t.f6rOkeW;
                    } catch (Throwable th7) {
                        th = th7;
                        j9 = j8;
                        xuhrwx0hg2.Je7HgT = j9;
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    j9 = j8;
                }
                i2 = i3;
                long j16 = j6;
                long j17 = j5;
                ixiNe YOD5Gbn6z = jSgGb7.YOD5Gbn6z(u7AVZt5, rinpGNjq6, j16, j17, map18);
                list3 = u7AVZt5;
                map9 = rinpGNjq6;
                j7 = j17;
                map18 = map18;
                j6 = j16;
                ixine = YOD5Gbn6z;
                xuhRWx0Hg xuhrwx0hg52 = jSgGb7.ezDzCv6;
                if (ixine != null) {
                }
                float[] fArr52 = fArr2;
                int i42 = i2;
                Map map192 = map9;
                long j152 = j6;
                Map map202 = map6;
                Map map212 = map18;
                jSgGb7.UgSSdblux.BeCsUfuE(fArr52, j152, j7, list3, map192, map212, map202, rinpGNjq62);
                xuhrwx0hg2 = jSgGb7.ezDzCv6;
                j8 = xuhrwx0hg2.Je7HgT;
                xuhrwx0hg2.Je7HgT = j152;
            }
        }, 192);
        try {
            long j5 = xuhrwx0hg.Je7HgT;
            xuhrwx0hg.Je7HgT = j;
            try {
                BeCsUfuE(wrzndvw, i, fArr, j, j2, list, map, map2, map3, map4, list2);
            } finally {
                xuhrwx0hg.Je7HgT = j5;
            }
        } finally {
            xuhrwx0hg.j8bBm6Bc = kcu0z;
        }
    }

    public final int IlzY9q() {
        return this.ezDzCv6.wDcZsq;
    }

    public final Bitmap JDp16(int i, String str) {
        str.getClass();
        return EffectDef_vg0.u7AVZt5(i, str);
    }

    public final int JN3AEsbZ(int i, int i2, int i3, WDlSSn wDlSSn) {
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        z47OdpLL4 z47odpll4 = xuhrwx0hg.WfEYtijf;
        if (z47odpll4 == null) {
            return i;
        }
        BC2Y2x bC2Y2x = z47odpll4.ul9uLJUM;
        Trace.beginSection("kf:dof");
        try {
            int rGxYDgGQl = rDKpR1().rGxYDgGQl(i, i2, i3, wDlSSn, bC2Y2x);
            Trace.endSection();
            int i4 = xuhrwx0hg.wG8XtF;
            GLRender_iAknp iaknp = this.whjgU;
            GLRender_iAknp.ul9uLJUM(iaknp, i4);
            iaknp.getClass();
            GLES20.glViewport(0, 0, i2, i3);
            return rGxYDgGQl;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final qZUxm6b JYycKj() {
        return this.ezDzCv6.l844Z;
    }

    public final int Je7HgT(wrznDVW wrzndvw, S3jQSesO s3jQSesO, List list, List list2, Map map, Map map2, long j, int i, int i2) {
        wrzndvw.getClass();
        list2.getClass();
        map.getClass();
        return ((GLRender_qcMlACWN) this.ETXmI.ADIKda).wZgCypW(wrzndvw, s3jQSesO, list, list2, map, map2, j, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15, types: [float[]] */
    /* JADX WARN: Type inference failed for: r10v3, types: [float[]] */
    /* JADX WARN: Type inference failed for: r20v1, types: [float[]] */
    /* JADX WARN: Type inference failed for: r21v1, types: [float[]] */
    /* JADX WARN: Type inference failed for: r3v14, types: [float[]] */
    /* JADX WARN: Type inference failed for: r3v9, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v26, types: [float[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qZUxm6b K54fJgGL(wrznDVW wrzndvw, ArrayList arrayList, int i, int i2, m9fuUr m9fuur, boolean Ads_z, float f, float f2, boolean z2, List list, Map map, Map map2, Map map3, float[] fArr) {
        DataModel_yluye yluyeVar;
        ixiNe ixine;
        z47OdpLL4 z47odpll4;
        List list2;
        Map map4;
        qZUxm6b qzuxm6b;
        Map map5;
        float[] fOimT;
        char c;
        qZUxm6b qzuxm6b2;
        float[] fArr2;
        qZUxm6b qzuxm6b3;
        qZUxm6b qzuxm6b4;
        if (!rGxYDgGQl(wrzndvw.f6rOkeW, list, map2, map3)) {
            return null;
        }
        float f3 = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float f4 = this.ezDzCv6.f6rOkeW.whjgU;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        qZUxm6b qzuxm6b5 = xuhrwx0hg.l844Z;
        xuhrwx0hg.l844Z = null;
        try {
            if (z2) {
                fOimT = fOimT(arrayList, map, list, map2, map3, efpUr(), false);
                list2 = list;
                map5 = map2;
                map4 = map3;
                qzuxm6b = null;
            } else {
                ixiNe ixine2 = xuhrwx0hg.whjgU;
                DataModel_yluye yluyeVar2 = xuhrwx0hg.rGxYDgGQl;
                xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
                z47OdpLL4 z47odpll42 = xuhrwx0hg2.WfEYtijf;
                xuhrwx0hg2.qLct9R1Ik(ixiNe.ADIKda);
                this.ezDzCv6.rGxYDgGQl = null;
                xuhRWx0Hg xuhrwx0hg3 = this.ezDzCv6;
                xuhrwx0hg3.WfEYtijf = null;
                xuhrwx0hg3.w1oFEcp8++;
                try {
                    list2 = list;
                    map4 = map3;
                    yluyeVar = yluyeVar2;
                    z47odpll4 = z47odpll42;
                    qzuxm6b = null;
                    map5 = map2;
                    ixine = ixine2;
                    try {
                        fOimT = fOimT(arrayList, map, list2, map5, map4, efpUr(), false);
                        xuhRWx0Hg xuhrwx0hg4 = this.ezDzCv6;
                        xuhrwx0hg4.w1oFEcp8--;
                        ubMtR(ixine);
                        this.ezDzCv6.rGxYDgGQl = yluyeVar;
                        this.ezDzCv6.WfEYtijf = z47odpll4;
                    } catch (Throwable th) {
                        th = th;
                        xuhRWx0Hg xuhrwx0hg5 = this.ezDzCv6;
                        xuhrwx0hg5.w1oFEcp8--;
                        ubMtR(ixine);
                        this.ezDzCv6.rGxYDgGQl = yluyeVar;
                        this.ezDzCv6.WfEYtijf = z47odpll4;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    yluyeVar = yluyeVar2;
                    ixine = ixine2;
                    z47odpll4 = z47odpll42;
                }
            }
            this.ezDzCv6.l844Z = qzuxm6b5;
            if (fOimT == null) {
                if (fArr != null) {
                    qzuxm6b4 = Arrays.copyOf(fArr, fArr.length);
                    c = 0;
                    qzuxm6b2 = qzuxm6b4;
                    if (qzuxm6b2 != null) {
                        return qzuxm6b;
                    }
                    if (qzuxm6b5 != null) {
                        fArr2 = new float[4];
                        float f5 = qzuxm6b5.f6rOkeW;
                        fArr2[c] = f5;
                        float f6 = qzuxm6b5.whjgU;
                        fArr2[1] = f6;
                        fArr2[2] = f5 + qzuxm6b5.ezDzCv6;
                        fArr2[3] = f6 + qzuxm6b5.ul9uLJUM;
                    } else {
                        fArr2 = new float[4];
                        fArr2[c] = (-f3) / 2.0f;
                        fArr2[1] = (-f4) / 2.0f;
                        fArr2[2] = f3 / 2.0f;
                        fArr2[3] = f4 / 2.0f;
                    }
                    if (!Ads_z && fArr == null) {
                        Collection collection = (List) map5.get(wrzndvw.f6rOkeW);
                        if (collection == null) {
                            collection = iSrlW8ZYG.ADIKda;
                        }
                        if (!collection.isEmpty()) {
                            Iterator it = collection.iterator();
                            while (it.hasNext()) {
                                if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it.next()).f6rOkeW, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
                                }
                            }
                        }
                        ?? rinpGNjq6 = EffectDef_AzTh91e.rinpGNjq6(f, f2, m9fuur, fArr2);
                        DataModel_yluye yluyeVar3 = (DataModel_yluye) this.ezDzCv6.rj2oTU.get(wrzndvw.f6rOkeW);
                        qzuxm6b3 = yluyeVar3 != null ? EffectDef_AzTh91e.vm8bbaTX(EffectDef_AzTh91e.vm8bbaTX(rinpGNjq6, EffectDef_AzTh91e.rinpGNjq6(f, f2, (m9fuUr) yluyeVar3.ADIKda, fArr2)), EffectDef_AzTh91e.rinpGNjq6(f, f2, (m9fuUr) yluyeVar3.AAWjF6fH, fArr2)) : rinpGNjq6;
                        int i3 = qzuxm6b5 == null ? qzuxm6b5.ADIKda : i;
                        int i4 = qzuxm6b5 == null ? qzuxm6b5.AAWjF6fH : i2;
                        return EffectDef_AzTh91e.vnhhF08tq(f3, f4, qzuxm6b2, qzuxm6b3, fArr2, yzolvGg(arrayList, list2, map5, map4), i3, i4, Math.min(i3 * 3 * i4, 16777216L), Math.min(this.UgSSdblux.YjE2wtb2(), 8192), 1.0f, false);
                    }
                    qzuxm6b3 = qzuxm6b;
                    if (qzuxm6b5 == null) {
                    }
                    if (qzuxm6b5 == null) {
                    }
                    return EffectDef_AzTh91e.vnhhF08tq(f3, f4, qzuxm6b2, qzuxm6b3, fArr2, yzolvGg(arrayList, list2, map5, map4), i3, i4, Math.min(i3 * 3 * i4, 16777216L), Math.min(this.UgSSdblux.YjE2wtb2(), 8192), 1.0f, false);
                }
                c = 0;
                qzuxm6b2 = qzuxm6b;
                if (qzuxm6b2 != null) {
                }
            } else if (fArr == null) {
                qzuxm6b4 = Arrays.copyOf(fOimT, fOimT.length);
                c = 0;
                qzuxm6b2 = qzuxm6b4;
                if (qzuxm6b2 != null) {
                }
            } else {
                c = 0;
                qzuxm6b2 = new float[]{Math.min(fOimT[0], fArr[0]), Math.min(fOimT[1], fArr[1]), Math.max(fOimT[2], fArr[2]), Math.max(fOimT[3], fArr[3])};
                if (qzuxm6b2 != null) {
                }
            }
        } catch (Throwable th3) {
            this.ezDzCv6.l844Z = qzuxm6b5;
            throw th3;
        }
    }

    public final int K9OlLG(Voy7nJ voy7nJ, wrznDVW wrzndvw, int i, int i2, int i3, int i4, int i5, float[] fArr) {
        char c;
        float f;
        float f2;
        int f6rOkeW;
        GLRender_DoSOwRon doSOwRon = this.ul9uLJUM.UgSSdblux;
        if (doSOwRon != null) {
            GLRender_J9W19SVh j9W19SVh = this.rj2oTU;
            if (j9W19SVh == null) {
                j9W19SVh = tDwmhV29();
                this.rj2oTU = j9W19SVh;
            }
            GLRender_J9W19SVh j9W19SVh2 = j9W19SVh;
            float[] fArr2 = voy7nJ.ul9uLJUM;
            float f3 = fArr2[2] - fArr2[0];
            float f4 = fArr2[3] - fArr2[1];
            if (f3 > TimelineKeyframeEngine.ezDzCv6 && f4 > TimelineKeyframeEngine.ezDzCv6 && Math.abs(f3) <= Float.MAX_VALUE && Math.abs(f4) <= Float.MAX_VALUE) {
                float f5 = fArr[2];
                if (f5 > TimelineKeyframeEngine.ezDzCv6 && fArr[3] > TimelineKeyframeEngine.ezDzCv6) {
                    if (f5 > TimelineKeyframeEngine.ezDzCv6) {
                        c = 2;
                        f = i4 / f5;
                    } else {
                        c = 2;
                        f = 1.0f;
                    }
                    int[] HFMOOd6dn = GLRender_J9W19SVh.HFMOOd6dn(f3, f4, EffectDef_p54LN8d.j8bBm6Bc(f, 0.01f, 64.0f), Math.min(4096, this.UgSSdblux.YjE2wtb2()));
                    boolean isEmpty = voy7nJ.l844Z.isEmpty();
                    utsFAYc utsfayc = voy7nJ.f6rOkeW;
                    if (isEmpty) {
                        f2 = 0.0f;
                        f6rOkeW = j9W19SVh2.f6rOkeW(utsfayc, voy7nJ.whjgU, voy7nJ.ezDzCv6, fArr2, HFMOOd6dn[0], HFMOOd6dn[1], 3553, i, this.l844Z.AAWjF6fH, yd76zTXPk.ezDzCv6, fArr[0], fArr[1], fArr[c], fArr[3], 0, null);
                        fArr2 = fArr2;
                    } else {
                        f2 = 0.0f;
                        f6rOkeW = j9W19SVh2.whjgU(utsfayc, voy7nJ.l844Z, fArr2, HFMOOd6dn[0], HFMOOd6dn[1], 3553, i, this.l844Z.AAWjF6fH, yd76zTXPk.ezDzCv6, fArr[0], fArr[1], fArr[c], fArr[3], 0, null);
                    }
                    if (f6rOkeW == 0) {
                        if (this.AAWjF6fH.wG8XtF || this.ezDzCv6.ABtCvv || this.ezDzCv6.s58UT5AXy) {
                            throw new UbWvtI5(H6OWkXZ5h.VqSO4Lt("Puppet bake target could not be created (group '", wrzndvw.whjgU, "')"), null);
                        }
                        String str = wrzndvw.whjgU;
                        this.qLct9R1Ik.add(wrzndvw.f6rOkeW);
                        return 0;
                    }
                    GLRender_iAknp.ul9uLJUM(this.whjgU, i2);
                    GLRender_iAknp.wZgCypW(this.whjgU, i3);
                    this.whjgU.getClass();
                    GLES20.glViewport(0, 0, i4, i5);
                    this.whjgU.getClass();
                    GLES20.glClearColor(f2, f2, f2, f2);
                    this.whjgU.getClass();
                    GLES20.glClear(16384);
                    this.whjgU.getClass();
                    GLES20.glDisable(3042);
                    xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
                    float[] fArr3 = xuhrwx0hg.pCMOplmOO;
                    xuhrwx0hg.pCMOplmOO = null;
                    try {
                        float[] fArr4 = this.O6GpiiET;
                        EffectDef_ahYTF0COw.vm8bbaTX(fArr2, fArr, fArr4);
                        lfEweIeJ(this, doSOwRon, f6rOkeW, fArr4, this.l844Z.AAWjF6fH, 1.0f, j9W19SVh2.kYyJL6z, null, 384);
                        return i3;
                    } finally {
                        this.ezDzCv6.pCMOplmOO = fArr3;
                        this.whjgU.getClass();
                        GLES20.glEnable(3042);
                    }
                }
            }
        }
        return 0;
    }

    public final float[] KGq6Kc274(ArrayList arrayList, Map map, List list, float[] fArr, Map map2, boolean Ads_z) {
        map.getClass();
        list.getClass();
        fArr.getClass();
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet.add(((wrznDVW) obj).f6rOkeW);
        }
        NAQmzX NypfFTf = (!Ads_z || this.UgSSdblux.IexGxNR.isEmpty()) ? null : this.UgSSdblux.NypfFTf();
        lfRFENUDn lfrfenudn = new lfRFENUDn(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = lfrfenudn.iterator();
        while (true) {
            rjm8YnxOG rjm8ynxog = (rjm8YnxOG) it;
            if (!((ListIterator) rjm8ynxog.AAWjF6fH).hasPrevious()) {
                break;
            }
            Object previous = ((ListIterator) rjm8ynxog.AAWjF6fH).previous();
            if (hashSet.contains(((wrznDVW) previous).f6rOkeW)) {
                arrayList2.add(previous);
            }
        }
        float[] wG8XtF = EffectDef_q6Jrxn.wG8XtF(arrayList2, new xj3g72Mus(this, map2, 3), new H98cZiR(this, NypfFTf, list, map, fArr, map2, Ads_z));
        if (wG8XtF == null) {
            return null;
        }
        float f = wG8XtF[0];
        float f2 = wG8XtF[1];
        float f3 = wG8XtF[2];
        float f4 = wG8XtF[3];
        float[] fArr2 = new float[24];
        float f5 = f3 - f;
        qZUxm6b qzuxm6b = this.ezDzCv6.l844Z;
        fArr2[22] = f5 * (qzuxm6b != null ? qzuxm6b.ezDzCv6 : r9.f6rOkeW.f6rOkeW);
        float f6 = f4 - f2;
        qZUxm6b qzuxm6b2 = this.ezDzCv6.l844Z;
        fArr2[23] = f6 * (qzuxm6b2 != null ? qzuxm6b2.ul9uLJUM : r12.f6rOkeW.whjgU);
        fArr2[0] = f;
        fArr2[1] = f2;
        fArr2[2] = f3;
        fArr2[3] = f4;
        vgE25n5N.A05T2PMh(EffectDef_kkE67MZZm.wG8XtF(f, f2, f3, f4), fArr2, 4, 0, 9);
        vgE25n5N.A05T2PMh(EffectDef_kkE67MZZm.O6GpiiET(f, f2, f3, f4), fArr2, 13, 0, 9);
        return fArr2;
    }

    public final WDlSSn Kw4VCW3(int i, float[] fArr) {
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        z47OdpLL4 z47odpll4 = xuhrwx0hg.WfEYtijf;
        if (z47odpll4 == null) {
            return null;
        }
        float f = xuhrwx0hg.f6rOkeW.whjgU;
        float[] ADIKda = this.l844Z.ADIKda(fArr);
        float f2 = z47odpll4.whjgU;
        float f3 = z47odpll4.f6rOkeW.ul9uLJUM;
        float f4 = z47odpll4.ezDzCv6;
        qZUxm6b qzuxm6b = this.ezDzCv6.l844Z;
        float f5 = qzuxm6b != null ? qzuxm6b.ul9uLJUM : r8.f6rOkeW.whjgU;
        float f6 = TimelineKeyframeEngine.ezDzCv6;
        if (f5 > TimelineKeyframeEngine.ezDzCv6) {
            f6 = i / f5;
        }
        return EffectDef_IbZHUkiv.nRQYckxJL(ADIKda, f2, f3, f4, f, f6);
    }

    public final int LFT4GofUr(int i, wrznDVW wrzndvw, Map map, Map map2, Map map3, Map map4, long j) {
        int LyrUgTu;
        int hashCode;
        GLRender_co48WC co48wc = this.HFMOOd6dn;
        wrzndvw.getClass();
        map.getClass();
        map2.getClass();
        int i2 = i * 31;
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        int hashCode2 = (m9fuur.hashCode() + i2) * 31;
        DSuqhX dSuqhX = (DSuqhX) map3.get(wrzndvw.f6rOkeW);
        int hashCode3 = (co48wc.whjgU.whjgU.hashCode() + ((hashCode2 + (dSuqhX != null ? dSuqhX.hashCode() : 0)) * 31)) * 31;
        xuhRWx0Hg xuhrwx0hg = co48wc.whjgU;
        z47OdpLL4 z47odpll4 = xuhrwx0hg.WfEYtijf;
        int i3 = (hashCode3 + (z47odpll4 != null ? z47odpll4.l844Z : 0)) * 31;
        qZUxm6b qzuxm6b = xuhrwx0hg.l844Z;
        int hashCode4 = Long.hashCode(j) + ((i3 + (qzuxm6b != null ? qzuxm6b.wZgCypW : 0)) * 31);
        if (pE6DD.VqSO4Lt(wrzndvw) || (wrzndvw.ul9uLJUM instanceof WqvhZ9)) {
            hashCode4 = map3.hashCode() + cJndfciT.LyrUgTu(map2, hashCode4 * 31, 31);
        }
        if (co48wc.whjgU.LyrUgTu != null) {
            Collection values = map4.values();
            if (!(values instanceof Collection) || !values.isEmpty()) {
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    if (!EffectDef_sZJ9jWcP.v1apS((List) it.next()).isEmpty()) {
                        break;
                    }
                }
            }
            List list = l2o9aG.f6rOkeW;
            if (!l2o9aG.ezDzCv6((List) map4.get(wrzndvw.f6rOkeW))) {
                if (!xuhRWx0Hg.l844Z((List) map4.get(wrzndvw.f6rOkeW))) {
                    return hashCode4;
                }
                LyrUgTu = cJndfciT.LyrUgTu(map, hashCode4 * 31, 31);
                hashCode = map2.hashCode();
                return hashCode + LyrUgTu;
            }
        }
        LyrUgTu = cJndfciT.LyrUgTu(map, hashCode4 * 31, 31);
        hashCode = map2.hashCode();
        return hashCode + LyrUgTu;
    }

    public final void LjzdkTaiR() {
        GLRender_Cttwo cttwo = this.DeqBrqJkz;
        if (cttwo != null) {
            HashMap hashMap = (HashMap) cttwo.wZgCypW;
            ArrayList jdqpC = BVWVeKmIb.jdqpC(BVWVeKmIb.jdqpC(oq9Xze3p.w1oFEcp8((qaX8s2) cttwo.VqSO4Lt, (qaX8s2) cttwo.qLct9R1Ik), (qaX8s2[]) cttwo.rj2oTU), (qaX8s2[]) cttwo.rGxYDgGQl);
            int size = jdqpC.size();
            int i = 0;
            while (i < size) {
                Object obj = jdqpC.get(i);
                i++;
                qaX8s2 qax8s2 = (qaX8s2) obj;
                int i2 = qax8s2.f6rOkeW;
                if (i2 != 0) {
                    ((TgrhhHzO4) cttwo.ETXmI).invoke(Integer.valueOf(i2));
                }
                qax8s2.f6rOkeW = 0;
                qax8s2.whjgU = 0;
                qax8s2.ezDzCv6 = 0;
            }
            int i3 = cttwo.ADIKda;
            if (i3 != 0) {
                GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
                cttwo.ADIKda = 0;
            }
            Collection<GLRender_s9InD5> values = hashMap.values();
            values.getClass();
            for (GLRender_s9InD5 s9ind5 : values) {
                if (s9ind5 != null) {
                    GLES20.glDeleteProgram(s9ind5.f6rOkeW);
                }
            }
            hashMap.clear();
        }
        this.DeqBrqJkz = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    public final void LyrUgTu(List list, DSuqhX dSuqhX, FvZMtrYmJ fvZMtrYmJ, ynJCihk5 ynjcihk5, boolean Ads_z, UI_ktUO5n5xH ktuo5n5xh, String str, xSpp1 xspp1) {
        ?? r7;
        int i;
        gRCyGQy grcygqy;
        GLRender_lntaN lntan = this.UgSSdblux;
        GLRender_GX4rmNf gX4rmNf = lntan.l844Z;
        gRCyGQy grcygqy2 = lntan.ul9uLJUM;
        xuhRWx0Hg xuhrwx0hg = lntan.ezDzCv6;
        GLRender_iAknp iaknp = lntan.whjgU;
        if (l2o9aG.ezDzCv6(list)) {
            r7 = new ArrayList();
            for (Object obj : list) {
                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                if (!JmgJQgjg.HFMOOd6dn(((Xke4AdRM) obj).f6rOkeW)) {
                    r7.add(obj);
                }
            }
        } else {
            r7 = list;
        }
        if (r7.isEmpty()) {
            return;
        }
        int[] iArr = new int[4];
        iaknp.getClass();
        GLES20.glGetIntegerv(2978, iArr, 0);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        if (i4 <= 0 || i5 <= 0) {
            return;
        }
        List list2 = r7;
        int[] iArr2 = new int[1];
        GLES20.glGetIntegerv(36006, iArr2, 0);
        lntan.O6GpiiET(i4, i5);
        if (xuhrwx0hg.wG8XtF == 0 || xuhrwx0hg.YjE2wtb2 == 0 || xuhrwx0hg.wDcZsq == 0 || xuhrwx0hg.JDp16 == 0) {
            return;
        }
        int HFMOOd6dn = xuhRWx0Hg.VqSO4Lt(list2) ? lntan.HFMOOd6dn(iArr2[0], iArr) : 0;
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        if (glIsEnabled) {
            GLES20.glDisable(3089);
        }
        GLES20.glBindTexture(3553, xuhrwx0hg.YjE2wtb2);
        iaknp.HFMOOd6dn(i2, i3, i4, i5);
        iaknp.getClass();
        GLRender_iAknp.ul9uLJUM(iaknp, xuhrwx0hg.wG8XtF);
        if (xspp1 == null || grcygqy2.O6GpiiET == null) {
            i = 0;
        } else {
            i = lntan.nccOKIk2y;
            if (i == 0 || lntan.efpUr != i4 || lntan.wG8XtF != i5) {
                if (i != 0) {
                    gX4rmNf.whjgU(1, new int[]{i});
                }
                i = gX4rmNf.pCMOplmOO(i4, i5, null, "adjMask");
                lntan.nccOKIk2y = i;
                lntan.efpUr = i4;
                lntan.wG8XtF = i5;
            }
            if (i == 0) {
                i = 0;
            } else {
                GLRender_iAknp.wZgCypW(iaknp, i);
                GLES20.glViewport(0, 0, i4, i5);
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                GLES20.glClear(16384);
                xspp1.f6rOkeW();
            }
        }
        UOvncf nxY6Wnl = ktuo5n5xh != null ? lntan.nxY6Wnl(i4, i5, ktuo5n5xh) : null;
        int i6 = i;
        int i7 = i5;
        int Ads_i8 = i4;
        int VIhQS3 = lntan.VIhQS3(list2, xuhRWx0Hg.xBmcM, Ads_i8, i7, fvZMtrYmJ, 0, 0, 0, null, HFMOOd6dn, Ads_z, false, -1, null, null, null, null, nxY6Wnl != null ? nxY6Wnl.whjgU : 0, nxY6Wnl != null ? nxY6Wnl.f6rOkeW : null, str);
        if (ynjcihk5 != null) {
            VIhQS3 = lntan.nRQYckxJL(VIhQS3, Ads_i8, i7, ynjcihk5, 0);
            i7 = i7;
            Ads_i8 = Ads_i8;
        }
        GLRender_iAknp.ul9uLJUM(iaknp, iArr2[0]);
        GLES20.glViewport(i2, i3, Ads_i8, i7);
        if (glIsEnabled) {
            GLES20.glEnable(3089);
        }
        GLES20.glDisable(3042);
        if (i6 == 0 && dSuqhX.ul9uLJUM()) {
            grcygqy = grcygqy2;
        } else {
            grcygqy = grcygqy2;
            GLRender_W3hUxZ w3hUxZ = grcygqy.O6GpiiET;
            if (w3hUxZ != null) {
                int UI_i9 = w3hUxZ.whjgU;
                int i10 = w3hUxZ.ezDzCv6;
                GLES20.glUseProgram(w3hUxZ.f6rOkeW);
                GLES20.glUniform1f(w3hUxZ.pCMOplmOO, EffectDef_p54LN8d.j8bBm6Bc(dSuqhX.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                GLES20.glUniform1i(w3hUxZ.ADIKda, dSuqhX.f6rOkeW);
                GLES20.glUniform1f(w3hUxZ.AAWjF6fH, EffectDef_p54LN8d.j8bBm6Bc(dSuqhX.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                GLES20.glUniform1i(w3hUxZ.HFMOOd6dn, i6 != 0 ? 1 : 0);
                iaknp.f6rOkeW(0);
                GLES20.glBindTexture(3553, VIhQS3);
                GLES20.glUniform1i(w3hUxZ.ul9uLJUM, 0);
                iaknp.f6rOkeW(1);
                GLES20.glBindTexture(3553, xuhrwx0hg.YjE2wtb2);
                GLES20.glUniform1i(w3hUxZ.l844Z, 1);
                if (i6 != 0) {
                    iaknp.f6rOkeW(2);
                    GLES20.glBindTexture(3553, i6);
                    GLES20.glUniform1i(w3hUxZ.UgSSdblux, 2);
                }
                iaknp.f6rOkeW(0);
                GLES20.glEnableVertexAttribArray(UI_i9);
                GLRender_iAknp.whjgU(iaknp, UI_i9, yd76zTXPk.f6rOkeW);
                GLES20.glEnableVertexAttribArray(i10);
                GLRender_iAknp.whjgU(iaknp, i10, yd76zTXPk.whjgU);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glDisableVertexAttribArray(UI_i9);
                GLES20.glDisableVertexAttribArray(i10);
                GLES20.glEnable(3042);
            }
        }
        GLRender_DoSOwRon doSOwRon = grcygqy.UgSSdblux;
        if (doSOwRon != null) {
            GLRender_lntaN.ETXmI(lntan, doSOwRon, VIhQS3, xuhrwx0hg.nccOKIk2y, gX4rmNf.AAWjF6fH, yd76zTXPk.whjgU);
        }
        GLES20.glEnable(3042);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float M2b6zB(List list, Map map, Map map2, boolean Ads_z) {
        float f;
        int size;
        int i;
        int size2;
        int i2;
        int size3;
        int i3;
        int i4;
        int size4;
        int i5;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Iterable iterable = (List) map.get(((wrznDVW) it.next()).f6rOkeW);
            if (iterable == null) {
                iterable = iSrlW8ZYG.ADIKda;
            }
            kD6XDyk.rinpGNjq6(iterable, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size5 = arrayList.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj = arrayList.get(i6);
            i6++;
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(((Xke4AdRM) obj).f6rOkeW);
            if (whjgU != null) {
                arrayList2.add(whjgU);
            }
        }
        if (arrayList2.isEmpty()) {
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    wrznDVW wrzndvw = (wrznDVW) it2.next();
                    if (!pE6DD.VqSO4Lt(wrzndvw) && !this.ezDzCv6.rj2oTU.containsKey(wrzndvw.f6rOkeW)) {
                    }
                }
            }
            f = TimelineKeyframeEngine.ezDzCv6;
            ArrayList arrayList3 = new ArrayList();
            size = arrayList2.size();
            i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                ObpsH obpsH = (ObpsH) obj2;
                if (obpsH.wDcZsq || obpsH.lfEweIeJ) {
                    arrayList3.add(obj2);
                }
            }
            size2 = arrayList3.size();
            double d = 0.0d;
            i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                double d2 = 0.0d;
                for (Rq51cP rq51cP : ((ObpsH) obj3).l844Z) {
                    d2 += r9 * r9 * ((rq51cP.whjgU >= 1.0f || rq51cP.ADIKda) ? 1.0f : 2.0f);
                }
                d += d2;
            }
            float f2 = f + ((float) d);
            if (!arrayList2.isEmpty()) {
                int size6 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        break;
                    }
                    Object obj4 = arrayList2.get(i7);
                    i7++;
                    if (((ObpsH) obj4).rDKpR1) {
                        f2 += 1.0f;
                        break;
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                int size7 = arrayList2.size();
                int Ads_i8 = 0;
                while (Ads_i8 < size7) {
                    Object obj5 = arrayList2.get(Ads_i8);
                    Ads_i8++;
                    if (((ObpsH) obj5).qLct9R1Ik == rNQUL1DZ.TEMPORAL) {
                        break;
                    }
                }
            }
            if (!list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (ofb4fG((List) map.get(((wrznDVW) it3.next()).f6rOkeW))) {
                        f2 += 36.0f;
                    }
                }
            }
            if (!Ads_z && !arrayList2.isEmpty()) {
                size4 = arrayList2.size();
                i5 = 0;
                while (i5 < size4) {
                    Object obj6 = arrayList2.get(i5);
                    i5++;
                    ObpsH obpsH2 = (ObpsH) obj6;
                    if (!EffectDef_kpF3wsvz.efpUr(obpsH2.f6rOkeW, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
                        String str = obpsH2.f6rOkeW;
                        str.getClass();
                        if ((str.equals("camera_shake") || !Timeline_an1.jFnKp(str)) && !str.equals("stretch_axis") && !EffectDef_kpF3wsvz.efpUr(obpsH2.f6rOkeW, "repeater")) {
                        }
                    }
                    f2 += 1.0f;
                    break;
                }
            }
            size3 = arrayList.size();
            int UI_i9 = 0;
            i3 = 0;
            while (i3 < size3) {
                Object obj7 = arrayList.get(i3);
                i3++;
                Xke4AdRM xke4AdRM = (Xke4AdRM) obj7;
                List list3 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                if (whjgU2 != null) {
                    List list4 = whjgU2.K9OlLG;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj8 : list4) {
                        if (((kGSD9xLP) obj8).ul9uLJUM == k2pIL3F2.VISUAL) {
                            arrayList4.add(obj8);
                        }
                    }
                    List list5 = whjgU2.K9OlLG;
                    if (list5 == null || !list5.isEmpty()) {
                        Iterator it4 = list5.iterator();
                        while (it4.hasNext()) {
                            if (((kGSD9xLP) it4.next()).l844Z != null) {
                                if (!arrayList4.isEmpty()) {
                                    int size8 = arrayList4.size();
                                    i4 = 0;
                                    int i10 = 0;
                                    while (i10 < size8) {
                                        Object obj9 = arrayList4.get(i10);
                                        i10++;
                                        if (xke4AdRM.ul9uLJUM.get(((kGSD9xLP) obj9).f6rOkeW) != null && (i4 = i4 + 1) < 0) {
                                            oq9Xze3p.VIhQS3();
                                            throw null;
                                        }
                                    }
                                    UI_i9 += i4;
                                }
                            }
                        }
                    }
                    i4 = arrayList4.size();
                    UI_i9 += i4;
                }
                i4 = 0;
                UI_i9 += i4;
            }
            float f3 = f2 + UI_i9;
            if (!list.isEmpty()) {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    if (pE6DD.VqSO4Lt((wrznDVW) it5.next())) {
                        f3 += 2.0f;
                        break;
                    }
                }
            }
            if (!list.isEmpty()) {
                return f3;
            }
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                DSuqhX dSuqhX = (DSuqhX) map2.get(((wrznDVW) it6.next()).f6rOkeW);
                if (dSuqhX != null && (dSuqhX.ul9uLJUM != 0 || (dSuqhX.f6rOkeW != 0 && dSuqhX.ezDzCv6 > TimelineKeyframeEngine.ezDzCv6))) {
                    return f3 + 1.0f;
                }
            }
            return f3;
        }
        f = 3.0f;
        ArrayList arrayList32 = new ArrayList();
        size = arrayList2.size();
        i = 0;
        while (i < size) {
        }
        size2 = arrayList32.size();
        double d3 = 0.0d;
        i2 = 0;
        while (i2 < size2) {
        }
        float f22 = f + ((float) d3);
        if (!arrayList2.isEmpty()) {
        }
        if (!arrayList2.isEmpty()) {
        }
        if (!list.isEmpty()) {
        }
        if (!Ads_z) {
            size4 = arrayList2.size();
            i5 = 0;
            while (i5 < size4) {
            }
        }
        size3 = arrayList.size();
        int i92 = 0;
        i3 = 0;
        while (i3 < size3) {
        }
        float f32 = f22 + i92;
        if (!list.isEmpty()) {
        }
        if (!list.isEmpty()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List, jled6n] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.List, jled6n] */
    public final ArrayList MknLd6D(ArrayList arrayList, final Map map, final Map map2, final List list, final Map map3, final int i) {
        HZG6iE9 hZG6iE9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        float[] fArr;
        GLRender_lv1 lv1Var;
        ?? r11;
        float[] fArr2;
        final GLRender_JSgGb7 jSgGb7 = this;
        xnXlp xnxlp = xnXlp.f6rOkeW;
        int i2 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (((wrznDVW) obj).ETXmI) {
                    final float f = jSgGb7.ezDzCv6.f6rOkeW.f6rOkeW;
                    final float f2 = jSgGb7.ezDzCv6.f6rOkeW.whjgU;
                    ixiNe ixine = jSgGb7.ezDzCv6.whjgU;
                    float f3 = ixine.f6rOkeW;
                    float f4 = ixine.whjgU;
                    float hRCPsn = Graphics_yhKfRoIU.hRCPsn(f2);
                    ixiNe ixine2 = jSgGb7.ezDzCv6.whjgU;
                    int i4 = 1;
                    float[] fArr3 = {f3, f4, hRCPsn - ixine2.ezDzCv6};
                    float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine2.ul9uLJUM, ixine2.l844Z, ixine2.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f);
                    HZG6iE9 hZG6iE92 = new HZG6iE9() { // from class: NqtyPKC
                        /* JADX WARN: Code restructure failed: missing block: B:42:0x0185, code lost:
                        
                            if (r3 == 0) goto L60;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r12v5 */
                        /* JADX WARN: Type inference failed for: r12v6 */
                        /* JADX WARN: Type inference failed for: r1v56, types: [java.util.ArrayList] */
                        /* JADX WARN: Type inference failed for: r1v57 */
                        /* JADX WARN: Type inference failed for: r1v60 */
                        /* JADX WARN: Type inference failed for: r3v17, types: [java.util.List] */
                        /* JADX WARN: Type inference failed for: r3v26 */
                        /* JADX WARN: Type inference failed for: r3v27 */
                        /* JADX WARN: Type inference failed for: r3v28 */
                        /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Collection] */
                        /* JADX WARN: Type inference failed for: r3v41, types: [java.util.ArrayList] */
                        @Override // defpackage.HZG6iE9
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj2, Object obj3) {
                            PoseTrack_gUo9vfan guo9vfan;
                            String str;
                            int i5;
                            int i6;
                            H2ruV h2ruV;
                            HbE13TyMD hbE13TyMD;
                            GLRender_qcMlACWN qcmlacwn;
                            List list2;
                            Map map4;
                            long j;
                            ?? r3;
                            int i7;
                            List list3;
                            wrznDVW wrzndvw;
                            w3fDSVV w3fdsvv;
                            List arrayList5;
                            int ABtCvv = P70L5.ABtCvv(1);
                            GLRender_JSgGb7 jSgGb72 = GLRender_JSgGb7.this;
                            Map map5 = map;
                            Map map6 = map3;
                            Map map7 = map2;
                            List list4 = list;
                            float f5 = f;
                            float f6 = f2;
                            wrznDVW wrzndvw2 = (wrznDVW) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            iSrlW8ZYG<Xke4AdRM> isrlw8zyg = iSrlW8ZYG.ADIKda;
                            wrzndvw2.getClass();
                            BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                            if (upkbnef == null || (guo9vfan = upkbnef.f6rOkeW) == null) {
                                return null;
                            }
                            PoseTrack_gUo9vfan pKfbhz1 = jSgGb72.pKfbhz1(wrzndvw2, guo9vfan);
                            H2ruV whjgU = (guo9vfan.rj2oTU != null ? guo9vfan : pKfbhz1).ul9uLJUM.whjgU();
                            m9fuUr m9fuur = (m9fuUr) map5.get(wrzndvw2.f6rOkeW);
                            if (m9fuur == null) {
                                m9fuur = wrzndvw2.l844Z;
                            }
                            H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe(whjgU, m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
                            List list5 = (List) map6.get(wrzndvw2.f6rOkeW);
                            if (list5 == null) {
                                list5 = isrlw8zyg;
                            }
                            DSuqhX dSuqhX = (DSuqhX) map7.get(wrzndvw2.f6rOkeW);
                            xuhRWx0Hg xuhrwx0hg = ((GLRender_qcMlACWN) jSgGb72.ETXmI.ADIKda).ezDzCv6;
                            if ((dSuqhX != null ? Integer.valueOf(dSuqhX.ul9uLJUM) : null) == null || dSuqhX.ul9uLJUM == 0) {
                                xuhrwx0hg.getClass();
                                str = xuhRWx0Hg.UgSSdblux(list5) ? "generator has Ads_no model surface depth" : xuhRWx0Hg.VqSO4Lt(list5) ? "effect reads an intervening backdrop" : null;
                            } else {
                                str = "matte rewrites the backdrop";
                            }
                            if (str == null) {
                                float[] wZgCypW = DepthMeshTextureRenderer.wZgCypW(f5, f6, jSgGb72.ezDzCv6.whjgU, 8);
                                GLRender_qv0 qv0Var = jSgGb72.ETXmI;
                                list4.getClass();
                                GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) qv0Var.ADIKda;
                                xuhRWx0Hg xuhrwx0hg2 = qcmlacwn2.ezDzCv6;
                                long j2 = xuhrwx0hg2.Je7HgT;
                                Map map8 = xuhrwx0hg2.rj2oTU;
                                String str2 = wrzndvw2.f6rOkeW;
                                if (map8.containsKey(str2) && MotionBlurLayerManager.getLayerShutterForRenderer(qcmlacwn2, str2) > TimelineKeyframeEngine.ezDzCv6) {
                                    xuhRWx0Hg xuhrwx0hg3 = qcmlacwn2.ezDzCv6;
                                    if (xuhrwx0hg3.jaf6vzc1U == 0) {
                                        DataModel_yluye yluyeVar = xuhrwx0hg3.O6GpiiET;
                                        if (yluyeVar != null) {
                                            qcmlacwn = qcmlacwn2;
                                            long longValue = ((Number) yluyeVar.ADIKda).longValue();
                                            long longValue2 = ((Number) yluyeVar.AAWjF6fH).longValue();
                                            if (longValue2 <= longValue) {
                                                list2 = list4;
                                                arrayList5 = isrlw8zyg;
                                            } else {
                                                arrayList5 = new ArrayList(8);
                                                list2 = list4;
                                                int Ads_i8 = 0;
                                                for (int UI_i9 = 8; Ads_i8 < UI_i9; UI_i9 = 8) {
                                                    float UI_f7 = (Ads_i8 + 0.5f) / 8.0f;
                                                    int i10 = Ads_i8;
                                                    Map map9 = map5;
                                                    long j3 = j2;
                                                    long j4 = longValue;
                                                    long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((UI_f7 * (longValue2 - j4)) + longValue);
                                                    if (RJNeFuOXC < 0) {
                                                        RJNeFuOXC = 0;
                                                    }
                                                    arrayList5.add(new s7imT48h(RJNeFuOXC, UI_f7));
                                                    Ads_i8 = i10 + 1;
                                                    map5 = map9;
                                                    longValue = j4;
                                                    j2 = j3;
                                                }
                                            }
                                            map4 = map5;
                                            j = j2;
                                            List scaleMotionBlurSamples = MotionBlurLayerManager.scaleMotionBlurSamples(qcmlacwn, wrzndvw2.f6rOkeW, arrayList5, longValue, longValue2);
                                            r3 = new ArrayList(vughN.nRQYckxJL(scaleMotionBlurSamples, 10));
                                            Iterator it = scaleMotionBlurSamples.iterator();
                                            while (it.hasNext()) {
                                                r3.add(Long.valueOf(((s7imT48h) it.next()).f6rOkeW));
                                            }
                                        } else {
                                            qcmlacwn = qcmlacwn2;
                                            list2 = list4;
                                            map4 = map5;
                                            j = j2;
                                            r3 = 0;
                                        }
                                    }
                                }
                                qcmlacwn = qcmlacwn2;
                                list2 = list4;
                                map4 = map5;
                                j = j2;
                                r3 = isrlw8zyg;
                                long j5 = wrzndvw2.pCMOplmOO;
                                GLRender_qcMlACWN qcmlacwn3 = qcmlacwn;
                                int i11 = qcmlacwn3.ezDzCv6.f6rOkeW.ezDzCv6;
                                List list6 = (List) map6.get(wrzndvw2.f6rOkeW);
                                if (list6 == null) {
                                    list6 = isrlw8zyg;
                                }
                                long ezDzCv6 = wrzndvw2.ezDzCv6(qcmlacwn3.ezDzCv6.oi1me3gJ);
                                Map map10 = map7;
                                List list7 = list2;
                                List list8 = list6;
                                Map map11 = map4;
                                Graphics_In05yeQw in05yeQw = new Graphics_In05yeQw(qcmlacwn3, wrzndvw2, list7, map11, map10, map6);
                                GLRender_qcMlACWN qcmlacwn4 = qcmlacwn3;
                                Long[] lArr = {Long.valueOf(j)};
                                LinkedHashSet linkedHashSet = new LinkedHashSet(ABtCvv);
                                vgE25n5N.ofb4fG(lArr, linkedHashSet);
                                HashSet hashSet = new HashSet();
                                DataModel_yluye[] yluyeVarArr = {new DataModel_yluye(Long.valueOf(j), list8)};
                                HashMap hashMap = new HashMap(ABtCvv);
                                P70L5.tGbU5au(hashMap, yluyeVarArr);
                                Timeline_lEaEuxc.w1oFEcp8(hashSet, hashMap, in05yeQw, list8, j5, i11, ezDzCv6, linkedHashSet, j, list8.size(), 0);
                                List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(BVWVeKmIb.UwABhz(BVWVeKmIb.ChGta(linkedHashSet), r3)));
                                ArrayList arrayList6 = new ArrayList();
                                Iterator it2 = ChGta.iterator();
                                while (it2.hasNext()) {
                                    long longValue3 = ((Number) it2.next()).longValue();
                                    Map map12 = qcmlacwn4.ezDzCv6.QsFrG;
                                    Iterator it3 = it2;
                                    long j6 = qcmlacwn4.ezDzCv6.oi1me3gJ;
                                    List list9 = list7;
                                    H2ruV h2ruV2 = ICM9sxe;
                                    Map map13 = map10;
                                    wrznDVW wrzndvw3 = wrzndvw2;
                                    int i12 = intValue;
                                    PoseTrack_gUo9vfan guo9vfan2 = pKfbhz1;
                                    Map map14 = map11;
                                    qcmlacwn4 = qcmlacwn4;
                                    MmdAG0h6 u7AVZt5 = qcmlacwn4.u7AVZt5(longValue3, j6, wrzndvw3, list9, map14, map12, map13, map6);
                                    wrzndvw2 = wrzndvw3;
                                    map10 = map13;
                                    Iterator it4 = u7AVZt5.f6rOkeW.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            list3 = ChGta;
                                            wrzndvw = 0;
                                            break;
                                        }
                                        wrzndvw = it4.next();
                                        list3 = ChGta;
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) wrzndvw).f6rOkeW, wrzndvw2.f6rOkeW)) {
                                            break;
                                        }
                                        ChGta = list3;
                                    }
                                    wrznDVW wrzndvw4 = wrzndvw;
                                    if (wrzndvw4 == null) {
                                        wrzndvw4 = wrzndvw2;
                                    }
                                    xuhRWx0Hg xuhrwx0hg4 = qcmlacwn4.ezDzCv6;
                                    long j7 = xuhrwx0hg4.Je7HgT;
                                    xuhrwx0hg4.Je7HgT = longValue3;
                                    try {
                                        PoseTrack_gUo9vfan Nz1TwXGk = qcmlacwn4.Nz1TwXGk(wrzndvw4, guo9vfan2);
                                        xuhrwx0hg4.Je7HgT = j7;
                                        cGMDuv8 QsFrG = qcmlacwn4.QsFrG(wrzndvw4, Nz1TwXGk, longValue3);
                                        if (QsFrG == null || (w3fdsvv = QsFrG.ul9uLJUM) == null) {
                                            w3fdsvv = Nz1TwXGk.ETXmI.HFMOOd6dn;
                                        }
                                        ArrayList f6rOkeW = Timeline_xc1.HyZdy(Nz1TwXGk.ul9uLJUM, w3fdsvv).f6rOkeW();
                                        ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(f6rOkeW, 10));
                                        int size2 = f6rOkeW.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj4 = f6rOkeW.get(i13);
                                            i13++;
                                            H2ruV h2ruV3 = (H2ruV) obj4;
                                            m9fuUr m9fuur2 = (m9fuUr) u7AVZt5.whjgU.get(wrzndvw2.f6rOkeW);
                                            if (m9fuur2 == null) {
                                                m9fuur2 = wrzndvw2.l844Z;
                                            }
                                            arrayList7.add(EffectDef_vg0.ICM9sxe(h2ruV3, m9fuur2, guo9vfan2.HFMOOd6dn, guo9vfan2.pCMOplmOO));
                                            f6rOkeW = f6rOkeW;
                                        }
                                        kD6XDyk.rinpGNjq6(arrayList7, arrayList6);
                                        pKfbhz1 = guo9vfan2;
                                        ICM9sxe = h2ruV2;
                                        intValue = i12;
                                        ChGta = list3;
                                        list7 = list9;
                                        map11 = map14;
                                        it2 = it3;
                                    } catch (Throwable th) {
                                        xuhrwx0hg4.Je7HgT = j7;
                                        throw th;
                                    }
                                }
                                i5 = intValue;
                                h2ruV = ICM9sxe;
                                if (ChGta.size() != 1) {
                                    arrayList6 = EffectDef_IbZHUkiv.EdgpIq(arrayList6).f6rOkeW();
                                }
                                ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                                int size3 = arrayList6.size();
                                int i14 = 0;
                                while (i14 < size3) {
                                    Object obj5 = arrayList6.get(i14);
                                    i14++;
                                    H2ruV h2ruV4 = (H2ruV) obj5;
                                    arrayList8.add(new float[]{h2ruV4.f6rOkeW, h2ruV4.whjgU, h2ruV4.ezDzCv6});
                                }
                                i6 = 3;
                                b70gUx b70gux = new b70gUx(qcmlacwn4, 11, wrzndvw2);
                                Set jFnKp = Timeline_vOY1MgJ.jFnKp(qcmlacwn4.JDp16.YjE2wtb2, qcmlacwn4.ezDzCv6.VqSO4Lt);
                                String str3 = wrzndvw2.f6rOkeW;
                                if (!jFnKp.contains(str3) || MotionBlurLayerManager.getLayerShutterForRenderer(qcmlacwn4, str3) <= TimelineKeyframeEngine.ezDzCv6) {
                                    ?? r32 = (List) map6.get(wrzndvw2.f6rOkeW);
                                    if (r32 != 0) {
                                        isrlw8zyg = r32;
                                    }
                                    if (!isrlw8zyg.isEmpty()) {
                                        for (Xke4AdRM xke4AdRM : isrlw8zyg) {
                                            List list10 = EffectDef_X5eGk7w.f6rOkeW;
                                            ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                                            if ((whjgU2 != null ? whjgU2.qLct9R1Ik : null) == rNQUL1DZ.TEMPORAL) {
                                            }
                                        }
                                    }
                                    i7 = 3;
                                    hbE13TyMD = new HbE13TyMD(arrayList8, wZgCypW, b70gux, i7);
                                }
                                i7 = 2;
                                hbE13TyMD = new HbE13TyMD(arrayList8, wZgCypW, b70gux, i7);
                            } else {
                                i5 = intValue;
                                i6 = 3;
                                h2ruV = ICM9sxe;
                                String str4 = wrzndvw2.f6rOkeW;
                                GLRender_qv0 qv0Var2 = jSgGb72.ETXmI;
                                str4.getClass();
                                ((GLRender_qcMlACWN) qv0Var2.ADIKda).y5Wb1RRUB(str4, str);
                                hbE13TyMD = null;
                            }
                            String str5 = wrzndvw2.f6rOkeW;
                            float f8 = h2ruV.f6rOkeW;
                            float Ads_f9 = h2ruV.whjgU;
                            float f10 = h2ruV.ezDzCv6;
                            float[] fArr4 = new float[i6];
                            fArr4[0] = f8;
                            fArr4[1] = Ads_f9;
                            fArr4[2] = f10;
                            return new k2fALI6(str5, i5, fArr4, hbE13TyMD);
                        }
                    };
                    GLRender_qv0 qv0Var = jSgGb7.ETXmI;
                    map2.getClass();
                    map3.getClass();
                    GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) qv0Var.ADIKda;
                    xuhRWx0Hg xuhrwx0hg = qcmlacwn.ezDzCv6;
                    int i5 = xuhrwx0hg.UgSSdblux;
                    if (i5 < 1) {
                        i5 = 1;
                    }
                    int i6 = xuhrwx0hg.HFMOOd6dn;
                    if (i6 < 1) {
                        i6 = 1;
                    }
                    float[] fArr4 = fArr3;
                    Throwable th = null;
                    long j = ((rQxAQQ) qcmlacwn.UhKhm3qDn.getValue()).HFMOOd6dn / 2;
                    if (i5 < 1) {
                        i5 = 1;
                    }
                    long j2 = i5;
                    if (i6 < 1) {
                        i6 = 1;
                    }
                    GLRender_lv1 lv1Var2 = new GLRender_lv1(15, new f1nT5(4, qcmlacwn, map2, map3), new GLRender_SUeOQ7x((int) EffectDef_p54LN8d.BeCsUfuE(j / ((j2 * i6) * 8), 0L, 4L), i2), new eGjgeh4(qcmlacwn, i4));
                    final GLRender_JSgGb7 jSgGb72 = jSgGb7;
                    HZG6iE9 hZG6iE93 = new HZG6iE9() { // from class: WOJcbYoF
                        /* JADX WARN: Removed duplicated region for block: B:56:0x01b7  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
                        /* JADX WARN: Removed duplicated region for block: B:61:0x0202  */
                        /* JADX WARN: Removed duplicated region for block: B:63:0x01be  */
                        @Override // defpackage.HZG6iE9
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj2, Object obj3) {
                            boolean Ads_z;
                            float[] i7GiwZz;
                            char c;
                            float[] fArr5;
                            char c2;
                            boolean z2;
                            GLRender_JSgGb7 jSgGb73 = jSgGb72;
                            xuhRWx0Hg xuhrwx0hg2 = jSgGb73.ezDzCv6;
                            wrznDVW wrzndvw = (wrznDVW) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            wrzndvw.getClass();
                            String str = wrzndvw.f6rOkeW;
                            Map map4 = map;
                            m9fuUr m9fuur = (m9fuUr) map4.get(str);
                            if (m9fuur == null) {
                                m9fuur = wrzndvw.l844Z;
                            }
                            m9fuUr m9fuur2 = m9fuur;
                            if (pE6DD.VqSO4Lt(wrzndvw) || pE6DD.UgSSdblux(wrzndvw)) {
                                return null;
                            }
                            boolean z3 = wrzndvw.ul9uLJUM instanceof WqvhZ9;
                            Map map5 = map2;
                            if (z3) {
                                ArrayList arrayList5 = new ArrayList();
                                List list2 = list;
                                for (Object obj4 : list2) {
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj4).AAWjF6fH, str)) {
                                        arrayList5.add(obj4);
                                    }
                                }
                                float[] y5Wb1RRUB = jSgGb73.y5Wb1RRUB(new lfRFENUDn(arrayList5), map4, list2, map5, false);
                                float f5 = f / 2.0f;
                                float AAWjF6fH = pE6DD.AAWjF6fH(wrzndvw, y5Wb1RRUB, f5);
                                float f6 = f2 / 2.0f;
                                float QVd7WzeM = pE6DD.QVd7WzeM(wrzndvw, y5Wb1RRUB, f6);
                                if (EffectDef_VVuLd.wDcZsq(wrzndvw)) {
                                    c = 5;
                                    float[] i7GiwZz2 = jSgGb73.i7GiwZz(wrzndvw, xuhrwx0hg2.Je7HgT);
                                    float[] fArr6 = i7GiwZz2 != null ? new float[]{i7GiwZz2[0] - f5, i7GiwZz2[1] - f6, i7GiwZz2[2] - f5, i7GiwZz2[3] - f6} : null;
                                    y5Wb1RRUB = y5Wb1RRUB == null ? fArr6 != null ? Arrays.copyOf(fArr6, fArr6.length) : null : fArr6 == null ? Arrays.copyOf(y5Wb1RRUB, y5Wb1RRUB.length) : new float[]{Math.min(y5Wb1RRUB[0], fArr6[0]), Math.min(y5Wb1RRUB[1], fArr6[1]), Math.max(y5Wb1RRUB[2], fArr6[2]), Math.max(y5Wb1RRUB[3], fArr6[3])};
                                } else {
                                    c = 5;
                                }
                                if (y5Wb1RRUB != null) {
                                    fArr5 = new float[8];
                                    fArr5[0] = y5Wb1RRUB[0];
                                    fArr5[1] = y5Wb1RRUB[1];
                                    fArr5[2] = y5Wb1RRUB[2];
                                    fArr5[3] = y5Wb1RRUB[1];
                                    fArr5[4] = y5Wb1RRUB[2];
                                    float UI_f7 = y5Wb1RRUB[3];
                                    fArr5[c] = UI_f7;
                                    fArr5[6] = y5Wb1RRUB[0];
                                    fArr5[7] = UI_f7;
                                } else {
                                    fArr5 = new float[8];
                                    fArr5[0] = AAWjF6fH;
                                    fArr5[1] = QVd7WzeM;
                                    fArr5[2] = AAWjF6fH;
                                    fArr5[3] = QVd7WzeM;
                                    fArr5[4] = AAWjF6fH;
                                    fArr5[c] = QVd7WzeM;
                                    fArr5[6] = AAWjF6fH;
                                    fArr5[7] = QVd7WzeM;
                                }
                                float[] fArr7 = fArr5;
                                if (y5Wb1RRUB == null || i >= jSgGb73.JDp16) {
                                    c2 = 2;
                                    z2 = false;
                                } else {
                                    c2 = 2;
                                    z2 = true;
                                }
                                str.getClass();
                                m9fuur2.getClass();
                                float f8 = m9fuur2.ezDzCv6;
                                float Ads_f9 = m9fuur2.ul9uLJUM;
                                float[] rinpGNjq6 = EffectDef_IbZHUkiv.rinpGNjq6(m9fuur2, (-f8) * AAWjF6fH, (-Ads_f9) * QVd7WzeM);
                                float f10 = m9fuur2.f6rOkeW + AAWjF6fH + rinpGNjq6[0];
                                float f11 = m9fuur2.whjgU + QVd7WzeM + rinpGNjq6[1];
                                float f12 = (-m9fuur2.ADIKda) + rinpGNjq6[c2];
                                float[] fArr8 = new float[3];
                                fArr8[0] = f10;
                                fArr8[1] = f11;
                                fArr8[c2] = f12;
                                return new Uyu850x6(str, intValue, fArr8, EffectDef_IbZHUkiv.rinpGNjq6(m9fuur2, f8, TimelineKeyframeEngine.ezDzCv6), EffectDef_IbZHUkiv.rinpGNjq6(m9fuur2, TimelineKeyframeEngine.ezDzCv6, Ads_f9), fArr7, z2);
                            }
                            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
                            if (!xuhRWx0Hg.UgSSdblux((List) map3.get(str))) {
                                DSuqhX dSuqhX = (DSuqhX) map5.get(str);
                                if ((dSuqhX != null ? dSuqhX.ul9uLJUM : 0) == 0) {
                                    Ads_z = true;
                                    i7GiwZz = !UI_s6jImW7A.LyrUgTu(wrzndvw) ? jSgGb73.i7GiwZz(wrzndvw, xuhrwx0hg2.Je7HgT) : null;
                                    String str2 = wrzndvw.f6rOkeW;
                                    if (i7GiwZz != null) {
                                        return EffectDef_IbZHUkiv.oi1me3gJ(str2, intValue, m9fuur2, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), Ads_z);
                                    }
                                    float whjgU = f6rOkeW.whjgU();
                                    float f6rOkeW2 = f6rOkeW.f6rOkeW();
                                    float f13 = i7GiwZz[0];
                                    float f14 = i7GiwZz[1];
                                    float f15 = i7GiwZz[2] - f13;
                                    float f16 = i7GiwZz[3] - f14;
                                    str2.getClass();
                                    m9fuur2.getClass();
                                    float f17 = f15 + f13;
                                    float f18 = f16 + f14;
                                    return EffectDef_IbZHUkiv.CaRhJh1(str2, intValue, m9fuur2, m9fuur2.HFMOOd6dn * whjgU, m9fuur2.pCMOplmOO * f6rOkeW2, new float[]{f13, f14, f17, f14, f17, f18, f13, f18}, Ads_z);
                                }
                            }
                            Ads_z = false;
                            if (!UI_s6jImW7A.LyrUgTu(wrzndvw)) {
                            }
                            String str22 = wrzndvw.f6rOkeW;
                            if (i7GiwZz != null) {
                            }
                        }
                    };
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList.size();
                    int i7 = 0;
                    int Ads_i8 = 0;
                    while (Ads_i8 < size2) {
                        Object obj2 = arrayList.get(Ads_i8);
                        Ads_i8++;
                        int UI_i9 = i7 + 1;
                        if (i7 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        k2fALI6 k2fali6 = (k2fALI6) hZG6iE92.invoke((wrznDVW) obj2, Integer.valueOf(i7));
                        if (k2fali6 != null) {
                            arrayList5.add(k2fali6);
                        }
                        i7 = UI_i9;
                    }
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList5, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                    int size3 = arrayList5.size();
                    int i10 = 0;
                    while (i10 < size3) {
                        Object obj3 = arrayList5.get(i10);
                        i10++;
                        linkedHashMap.put(((k2fALI6) obj3).f6rOkeW, obj3);
                    }
                    if (linkedHashMap.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            int size4 = arrayList.size();
                            int i11 = 0;
                            while (i11 < size4) {
                                Object obj4 = arrayList.get(i11);
                                i11++;
                                if (((wrznDVW) obj4).ETXmI) {
                                    ArrayList arrayList6 = new ArrayList(arrayList.size());
                                    ArrayList arrayList7 = new ArrayList();
                                    int size5 = arrayList.size();
                                    int i12 = 0;
                                    while (i12 < size5) {
                                        Object obj5 = arrayList.get(i12);
                                        i12++;
                                        int i13 = i2 + 1;
                                        if (i2 < 0) {
                                            Throwable th2 = th;
                                            oq9Xze3p.Je7HgT();
                                            throw th2;
                                        }
                                        wrznDVW wrzndvw = (wrznDVW) obj5;
                                        Object obj6 = wrzndvw.ETXmI ? (Uyu850x6) hZG6iE93.invoke(wrzndvw, Integer.valueOf(i2)) : th;
                                        if (obj6 != null) {
                                            arrayList7.add(new DataModel_yluye(wrzndvw, obj6));
                                            fArr2 = fArr4;
                                            r11 = th;
                                        } else {
                                            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                                            if ((bR5hKZl9 instanceof hXQHzPE1) || (bR5hKZl9 instanceof Qcmk62) || (bR5hKZl9 instanceof p1HJVeMJ1) || EffectDef_kpF3wsvz.efpUr(bR5hKZl9, xnxlp)) {
                                                r11 = th;
                                                arrayList6.add(new NNs2qiH1(wrzndvw, (List) r11, (jled6n) r11, 12));
                                                fArr2 = fArr4;
                                            } else {
                                                fArr2 = fArr4;
                                                r11 = th;
                                                EffectDef_r20.IexGxNR(arrayList7, arrayList6, fArr2);
                                                arrayList6.add(new NNs2qiH1(wrzndvw, (List) r11, (jled6n) r11, 12));
                                            }
                                        }
                                        i2 = i13;
                                        fArr4 = fArr2;
                                        th = r11;
                                    }
                                    EffectDef_r20.IexGxNR(arrayList7, arrayList6, fArr4);
                                    return arrayList6;
                                }
                                th = null;
                            }
                        }
                        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                        int size6 = arrayList.size();
                        while (i2 < size6) {
                            Object obj7 = arrayList.get(i2);
                            i2++;
                            arrayList8.add(new NNs2qiH1((wrznDVW) obj7, (List) null, (jled6n) (false ? 1 : 0), 12));
                        }
                        return arrayList8;
                    }
                    float[] fArr5 = fArr4;
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    int size7 = arrayList.size();
                    int i14 = 0;
                    HZG6iE9 hZG6iE94 = hZG6iE93;
                    while (i14 < size7) {
                        Object obj8 = arrayList.get(i14);
                        i14++;
                        int i15 = i2 + 1;
                        if (i2 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        wrznDVW wrzndvw2 = (wrznDVW) obj8;
                        k2fALI6 k2fali62 = (k2fALI6) linkedHashMap.get(wrzndvw2.f6rOkeW);
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        Uyu850x6 uyu850x6 = (k2fali62 == null && wrzndvw2.ETXmI) ? (Uyu850x6) hZG6iE94.invoke(wrzndvw2, Integer.valueOf(i2)) : null;
                        if (k2fali62 != null) {
                            hZG6iE9 = hZG6iE94;
                            if (!EffectDef_kpF3wsvz.efpUr(k2fali62.f6rOkeW, wrzndvw2.f6rOkeW) || k2fali62.whjgU != i2) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            arrayList10.add(wrzndvw2);
                            arrayList12.add(k2fali62);
                        } else {
                            hZG6iE9 = hZG6iE94;
                            if (uyu850x6 != null) {
                                arrayList10.add(wrzndvw2);
                                arrayList11.add(uyu850x6);
                                hZG6iE9 = hZG6iE9;
                            } else {
                                BR5hKZl9 bR5hKZl92 = wrzndvw2.ul9uLJUM;
                                if ((bR5hKZl92 instanceof hXQHzPE1) || (bR5hKZl92 instanceof Qcmk62) || (bR5hKZl92 instanceof p1HJVeMJ1) || EffectDef_kpF3wsvz.efpUr(bR5hKZl92, xnxlp)) {
                                    arrayList9.add(new NNs2qiH1(wrzndvw2, (List) null, (jled6n) (false ? 1 : 0), 12));
                                    arrayList2 = arrayList9;
                                    arrayList3 = arrayList11;
                                    arrayList4 = arrayList12;
                                    fArr = fArr5;
                                    lv1Var = lv1Var2;
                                } else {
                                    ArrayList arrayList13 = arrayList9;
                                    arrayList3 = arrayList11;
                                    arrayList4 = arrayList12;
                                    fArr = fArr5;
                                    lv1Var = lv1Var2;
                                    EffectDef_r20.BeCsUfuE(arrayList10, lv1Var, arrayList4, arrayList3, fArr, OOSfM96gc, arrayList13);
                                    arrayList2 = arrayList13;
                                    arrayList2.add(new NNs2qiH1(wrzndvw2, (List) null, (jled6n) (false ? 1 : 0), 12));
                                }
                                linkedHashMap = linkedHashMap2;
                                arrayList9 = arrayList2;
                                i2 = i15;
                                lv1Var2 = lv1Var;
                                arrayList12 = arrayList4;
                                arrayList11 = arrayList3;
                                fArr5 = fArr;
                                hZG6iE94 = hZG6iE9;
                            }
                        }
                        arrayList2 = arrayList9;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        fArr = fArr5;
                        lv1Var = lv1Var2;
                        linkedHashMap = linkedHashMap2;
                        arrayList9 = arrayList2;
                        i2 = i15;
                        lv1Var2 = lv1Var;
                        arrayList12 = arrayList4;
                        arrayList11 = arrayList3;
                        fArr5 = fArr;
                        hZG6iE94 = hZG6iE9;
                    }
                    ArrayList arrayList14 = arrayList9;
                    EffectDef_r20.BeCsUfuE(arrayList10, lv1Var2, arrayList12, arrayList11, fArr5, OOSfM96gc, arrayList14);
                    return arrayList14;
                }
                jSgGb7 = this;
            }
        }
        ArrayList arrayList15 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size8 = arrayList.size();
        while (i2 < size8) {
            Object obj9 = arrayList.get(i2);
            i2++;
            arrayList15.add(new NNs2qiH1((wrznDVW) obj9, (List) null, (jled6n) (false ? 1 : 0), 12));
        }
        return arrayList15;
    }

    public final float[] NUNRJ(float[] fArr) {
        return this.l844Z.ADIKda(fArr);
    }

    public final boolean NrZbcH(List list, List list2, Map map, long j) {
        MfuBd mfuBd;
        RBMrQ CaRhJh1;
        List list3;
        lfMxK lfEweIeJ;
        long j2 = j;
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.ETXmI.ADIKda;
        list2.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            loop0: while (it.hasNext()) {
                wrznDVW wrzndvw = (wrznDVW) it.next();
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                String str = wrzndvw.f6rOkeW;
                if ((!(bR5hKZl9 instanceof uPkbNEF) || (lfEweIeJ = qcmlacwn.lfEweIeJ(wrzndvw, j2)) == null || !lfEweIeJ.whjgU) && !(bR5hKZl9 instanceof FLGIkr)) {
                    if ((bR5hKZl9 instanceof yNf4kkN) && ((list3 = ((yNf4kkN) bR5hKZl9).LyrUgTu) == null || !list3.isEmpty())) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (((Timeline_xsf5Ve8AE) it2.next()).ul9uLJUM) {
                                break loop0;
                            }
                        }
                    }
                    if (!xuhRWx0Hg.l844Z((List) map.get(str))) {
                        Collection<Xke4AdRM> collection = (List) map.get(str);
                        if (collection == null) {
                            collection = iSrlW8ZYG.ADIKda;
                        }
                        if (!collection.isEmpty()) {
                            for (Xke4AdRM xke4AdRM : collection) {
                                List list4 = EffectDef_X5eGk7w.f6rOkeW;
                                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                                if (whjgU == null || whjgU.JDp16 || whjgU.rDKpR1 || whjgU.qLct9R1Ik != rNQUL1DZ.SHADER) {
                                    break loop0;
                                }
                                List list5 = whjgU.K9OlLG;
                                if (list5 == null || !list5.isEmpty()) {
                                    Iterator it3 = list5.iterator();
                                    while (it3.hasNext()) {
                                        if (((kGSD9xLP) it3.next()).ul9uLJUM == k2pIL3F2.VISUAL) {
                                            break loop0;
                                        }
                                    }
                                }
                            }
                        }
                        if (bR5hKZl9 instanceof WqvhZ9) {
                            S3jQSesO s3jQSesO = ((WqvhZ9) bR5hKZl9).l844Z;
                            if (s3jQSesO == null || (mfuBd = s3jQSesO.l844Z) == null || !mfuBd.f6rOkeW || (CaRhJh1 = qcmlacwn.CaRhJh1(j2, false)) == null || !((Boolean) CaRhJh1.QVd7WzeM.getValue()).booleanValue()) {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : list2) {
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, str)) {
                                        arrayList.add(obj);
                                    }
                                }
                                if (NrZbcH(arrayList, list2, map, j2)) {
                                }
                            }
                        }
                        j2 = j;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void NypfFTf(wrznDVW wrzndvw, jled6n jled6nVar, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        wrzndvw.getClass();
        jled6nVar.getClass();
        fArr.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        ((GLRender_qcMlACWN) this.ETXmI.ADIKda).ADIKda(wrzndvw, jled6nVar, fArr, j, j2, list, map, map2, map3, map4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Nz1TwXGk(wrznDVW wrzndvw, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        iSrlW8ZYG isrlw8zyg;
        fArr.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        String str = wrzndvw.f6rOkeW;
        str.getClass();
        List HFMOOd6dn = EffectDef_sZJ9jWcP.HFMOOd6dn(str, list);
        boolean isEmpty = HFMOOd6dn.isEmpty();
        iSrlW8ZYG isrlw8zyg2 = iSrlW8ZYG.ADIKda;
        if (isEmpty) {
            isrlw8zyg = isrlw8zyg2;
        } else {
            HashSet hashSet = new HashSet();
            Iterator it = HFMOOd6dn.iterator();
            while (it.hasNext()) {
                hashSet.add(((wrznDVW) it.next()).f6rOkeW);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((wrznDVW) obj).AAWjF6fH != null) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                String str2 = ((wrznDVW) obj2).AAWjF6fH;
                Object obj3 = linkedHashMap.get(str2);
                if (obj3 == null) {
                    obj3 = lwH0w.rj2oTU(str2, linkedHashMap);
                }
                ((List) obj3).add(obj2);
            }
            HashSet hashSet2 = new HashSet(hashSet);
            JAvXTOIr7 jAvXTOIr7 = new JAvXTOIr7(hashSet);
            while (!jAvXTOIr7.isEmpty()) {
                List<wrznDVW> list2 = (List) linkedHashMap.get(jAvXTOIr7.removeFirst());
                if (list2 == null) {
                    list2 = isrlw8zyg2;
                }
                for (wrznDVW wrzndvw2 : list2) {
                    if (hashSet2.add(wrzndvw2.f6rOkeW)) {
                        jAvXTOIr7.addLast(wrzndvw2.f6rOkeW);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : list) {
                if (hashSet2.contains(((wrznDVW) obj4).f6rOkeW)) {
                    arrayList2.add(obj4);
                }
            }
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj5 = arrayList2.get(i);
                i++;
                wrznDVW wrzndvw3 = (wrznDVW) obj5;
                if (hashSet.contains(wrzndvw3.f6rOkeW)) {
                    wrzndvw3 = wrznDVW.whjgU(wrzndvw3, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2096639);
                }
                arrayList3.add(wrzndvw3);
            }
            isrlw8zyg = arrayList3;
        }
        if (isrlw8zyg.isEmpty()) {
            return;
        }
        iSrlW8ZYG isrlw8zyg3 = isrlw8zyg;
        iSrlW8ZYG isrlw8zyg4 = isrlw8zyg3;
        for (NNs2qiH1 nNs2qiH1 : sUIDbO(j, j2, isrlw8zyg3, map, map2, map3, map4)) {
            if (nNs2qiH1.ul9uLJUM == null || nNs2qiH1.f6rOkeW()) {
                if (nNs2qiH1.f6rOkeW()) {
                    List list3 = nNs2qiH1.ul9uLJUM;
                    list3.getClass();
                    this.ETXmI.LyrUgTu(list3, fArr, j, j2, isrlw8zyg4, map, map2, map3, map4);
                } else {
                    wrznDVW wrzndvw4 = nNs2qiH1.f6rOkeW;
                    boolean Ads_z = wrzndvw4.ul9uLJUM instanceof WqvhZ9;
                    List list4 = nNs2qiH1.whjgU;
                    if (Ads_z) {
                        iSrlW8ZYG isrlw8zyg5 = isrlw8zyg4;
                        IexGxNR(wrzndvw4, 0, fArr, j, j2, isrlw8zyg5, map, map2, map3, map4, list4);
                        isrlw8zyg4 = isrlw8zyg5;
                    } else {
                        nRQYckxJL(wrzndvw4, fArr, j, j2, isrlw8zyg4, map, map2, map3, -1L, -1, map4, list4, nNs2qiH1.ezDzCv6);
                    }
                }
            }
        }
    }

    public final void O6GpiiET() {
        GLRender_GX4rmNf gX4rmNf;
        HashMap hashMap = this.nxY6Wnl;
        Collection values = hashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            gX4rmNf = this.l844Z;
            if (!hasNext) {
                break;
            } else {
                gX4rmNf.whjgU(1, new int[]{((KZP45) it.next()).f6rOkeW});
            }
        }
        hashMap.clear();
        this.vnhhF08tq.clear();
        this.udFZ2CUi.clear();
        HashMap hashMap2 = this.w1oFEcp8;
        Collection values2 = hashMap2.values();
        values2.getClass();
        Iterator it2 = values2.iterator();
        while (it2.hasNext()) {
            gX4rmNf.whjgU(1, new int[]{((HXViayZ) it2.next()).f6rOkeW});
        }
        hashMap2.clear();
        this.UhKhm3qDn.clear();
        this.EdgpIq.clear();
    }

    public final void OJjKHmD(float f) {
        this.UgSSdblux.yzolvGg = f;
    }

    public final boolean OOSfM96gc(List list) {
        return xuhRWx0Hg.l844Z(list);
    }

    public final ixiNe OR3ZV9Ue() {
        return this.ezDzCv6.whjgU;
    }

    public final void PnSrZ3uQZ() {
        this.BeCsUfuE.ezDzCv6();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.lfEweIeJ;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((Number) obj).intValue() != 0) {
                arrayList.add(obj);
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        GLRender_GX4rmNf gX4rmNf = this.l844Z;
        if (!isEmpty) {
            gX4rmNf.whjgU(arrayList.size(), BVWVeKmIb.VlVBNV4cW(arrayList));
        }
        ArrayList arrayList3 = this.rDKpR1;
        if (!arrayList3.isEmpty()) {
            GLES20.glDeleteFramebuffers(arrayList3.size(), BVWVeKmIb.VlVBNV4cW(arrayList3), 0);
        }
        arrayList3.clear();
        arrayList2.clear();
        this.j8bBm6Bc.clear();
        HashMap hashMap = this.jFnKp;
        Collection values = hashMap.values();
        values.getClass();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : values) {
            Integer num = (Integer) obj2;
            if (num == null || num.intValue() != 0) {
                arrayList4.add(obj2);
            }
        }
        if (!arrayList4.isEmpty()) {
            gX4rmNf.whjgU(arrayList4.size(), BVWVeKmIb.VlVBNV4cW(arrayList4));
        }
        hashMap.clear();
        this.HyZdy.clear();
    }

    public final int QsFrG() {
        Float f = this.ezDzCv6.hnbcH;
        float floatValue = f != null ? f.floatValue() : eqTAAq9U7(this.ezDzCv6.f6rOkeW);
        if (floatValue < 0.05f) {
            floatValue = 0.05f;
        }
        return (int) Math.ceil(2.0f / floatValue);
    }

    public final boolean R1vdR7EM7(wrznDVW wrzndvw, wrznDVW wrzndvw2, long j, long j2, Map map, Map map2) {
        wrzndvw.getClass();
        map.getClass();
        return ((GLRender_qcMlACWN) this.ETXmI.ADIKda).vm8bbaTX(wrzndvw, wrzndvw2, j, j2, map, map2);
    }

    public final WorkMgr_w0 RB9Whqf(wrznDVW wrzndvw, List list, boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4, boolean z5, m9fuUr m9fuur, float f, float f2, float[] fArr, float f3, float f4, float f5, float f6, float[] fArr2, int i, int i2, long j, long j2, List list2, Map map, Map map2, Map map3, Map map4) {
        GLRender_lntaN lntan;
        Map map5;
        UOvncf nxY6Wnl;
        GLRender_lntaN lntan2 = this.UgSSdblux;
        wrzndvw.getClass();
        fArr.getClass();
        fArr2.getClass();
        list2.getClass();
        map.getClass();
        map2.getClass();
        float UI_f7 = lntan2.ezDzCv6.f6rOkeW.f6rOkeW;
        float f8 = lntan2.ezDzCv6.f6rOkeW.whjgU;
        int i3 = 0;
        if (Ads_z) {
            return new WorkMgr_w0(0, lntan2.ADIKda(wrzndvw, map, list, list2, j, j2, map2, map3, map4), (float[]) null);
        }
        if (!z2 || z3 || Ads_z4) {
            if (!z5 || z2 || fArr.length < 4) {
                return GLRender_lntaN.wDcZsq(lntan2, wrzndvw, list2, map, j, j2, map2, map3, map4);
            }
            float Ads_f9 = (fArr[0] * f5) + f3;
            float f10 = (fArr[2] * f5) + f3;
            float whjgU = v9PYFr2V.whjgU(1.0f, fArr[3], f6, f4);
            float whjgU2 = v9PYFr2V.whjgU(1.0f, fArr[1], f6, f4);
            ixiNe ixine = lntan2.ezDzCv6.whjgU;
            ixine.getClass();
            float[] j8bBm6Bc = EffectDef_rFNUJbAal.j8bBm6Bc(EffectDef_rFNUJbAal.nccOKIk2y(m9fuur, Ads_f9, whjgU, f10, whjgU2, f, f2), ixine, f8);
            float tan = (f8 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
            Float valueOf = Float.valueOf(tan);
            if (tan <= TimelineKeyframeEngine.ezDzCv6) {
                valueOf = null;
            }
            float floatValue = valueOf != null ? valueOf.floatValue() : 1.0f;
            float[] fArr3 = {j8bBm6Bc[0] / floatValue, j8bBm6Bc[1] / floatValue, j8bBm6Bc[2] / floatValue};
            ixiNe ixine2 = lntan2.ezDzCv6.whjgU;
            ixine2.getClass();
            float[] CaRhJh1 = lntan2.CaRhJh1(wrzndvw, EffectDef_rFNUJbAal.udFZ2CUi(EffectDef_rFNUJbAal.nccOKIk2y(m9fuur, Ads_f9, whjgU, f10, whjgU2, f, f2), ixine2, UI_f7, f8), fArr3, list2, map, j, j2, map2, map3, map4);
            return new WorkMgr_w0(0, new float[]{fArr3[0], fArr3[1], fArr3[2], CaRhJh1[0], CaRhJh1[1], TimelineKeyframeEngine.ezDzCv6}, (float[]) null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, wrzndvw.f6rOkeW)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            GLRender_lntaN.UgSSdblux(hashSet, map2, j, j2, lntan2, map, map3, arrayList2, list2, (wrznDVW) obj2);
        }
        lfRFENUDn lfrfenudn = new lfRFENUDn(arrayList2);
        if (lfrfenudn.isEmpty()) {
            lntan = lntan2;
            nxY6Wnl = null;
            map5 = map;
        } else {
            SV58ewmf sV58ewmf = new SV58ewmf(lntan2, fArr2, j, j2, list2, map, map2, map3, map4, 2);
            lntan = lntan2;
            map5 = map;
            nxY6Wnl = lntan.nxY6Wnl(i, i2, new UI_ktUO5n5xH(lfrfenudn, map5, fArr2, sV58ewmf));
        }
        return nxY6Wnl != null ? new WorkMgr_w0(nxY6Wnl.whjgU, (float[]) null, nxY6Wnl.f6rOkeW) : GLRender_lntaN.wDcZsq(lntan, wrzndvw, list2, map5, j, j2, map2, map3, map4);
    }

    public final int RJNeFuOXC() {
        return this.ezDzCv6.HFMOOd6dn;
    }

    public final boolean SVzd8(wrznDVW wrzndvw, List list, Map map, Map map2) {
        if (veVFw0SX((List) map.get(wrzndvw.f6rOkeW))) {
            return true;
        }
        return (wrzndvw.ul9uLJUM instanceof WqvhZ9) && !rGxYDgGQl(wrzndvw.f6rOkeW, list, map, map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0277  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Voy7nJ UJwlhs(wrznDVW wrzndvw, long j) {
        String str;
        double[] dArr;
        String str2;
        String str3;
        int i;
        int[] iArr;
        s9ewBbTa s9ewbbta;
        vbD72x vbd72x;
        Tx97RK8 tx97RK8 = null;
        if (!xuhRWx0Hg.pCMOplmOO(wrzndvw) || this.qLct9R1Ik.contains(wrzndvw.f6rOkeW)) {
            return null;
        }
        a1eFj kYyJL6z = this.ezDzCv6.kYyJL6z(wrzndvw, j);
        ib3rYY ib3ryy = wrzndvw.K9OlLG;
        if (ib3ryy == null || !ib3ryy.ezDzCv6()) {
            return jtb1B(wrzndvw, j, kYyJL6z);
        }
        ib3rYY K9OlLG = this.ezDzCv6.K9OlLG(wrzndvw, j);
        if (K9OlLG != null && K9OlLG.ezDzCv6() && (str = K9OlLG.whjgU) != null) {
            utsFAYc UgSSdblux = EffectDef_QiFiuoIc.UgSSdblux(str);
            if (UgSSdblux == null) {
                if (this.AAWjF6fH.wG8XtF) {
                    throw new UbWvtI5("Puppet mesh file Net_is missing or corrupt: ".concat(str), null);
                }
                this.qLct9R1Ik.add(wrzndvw.f6rOkeW);
                return null;
            }
            ArrayList O6GpiiET = DepthMeshTextureRenderer.O6GpiiET(K9OlLG);
            if (O6GpiiET.isEmpty()) {
                return jtb1B(wrzndvw, j, kYyJL6z);
            }
            ArrayList YjE2wtb2 = DepthMeshTextureRenderer.YjE2wtb2(K9OlLG);
            String ETXmI = HnToppe.ETXmI(str, O6GpiiET);
            gUgBW1mY gugbw1my = HnToppe.ul9uLJUM;
            gugbw1my.DeqBrqJkz();
            try {
                LinkedHashMap linkedHashMap = HnToppe.l844Z;
                cOQBi coqbi = (cOQBi) linkedHashMap.remove(ETXmI);
                if (coqbi == null) {
                    gugbw1my.A05T2PMh();
                    coqbi = null;
                } else {
                    linkedHashMap.put(ETXmI, coqbi);
                }
                if (coqbi == null) {
                    if (!this.AAWjF6fH.wG8XtF) {
                        this.VqSO4Lt.f6rOkeW(str, UgSSdblux, O6GpiiET, YjE2wtb2);
                        this.AAWjF6fH.jFnKp(wrzndvw, "puppet not ready");
                        return null;
                    }
                    coqbi = EffectDef_bapWYK.ADIKda(str, UgSSdblux, O6GpiiET);
                }
                if (!YjE2wtb2.isEmpty()) {
                    String whjgU = U0IYZoP.whjgU(str, YjE2wtb2);
                    gUgBW1mY gugbw1my2 = U0IYZoP.f6rOkeW;
                    gugbw1my2.DeqBrqJkz();
                    try {
                        LinkedHashMap linkedHashMap2 = U0IYZoP.whjgU;
                        tx97RK8 = (Tx97RK8) linkedHashMap2.remove(whjgU);
                        if (tx97RK8 == null) {
                            gugbw1my2.A05T2PMh();
                            tx97RK8 = null;
                        } else {
                            linkedHashMap2.put(whjgU, tx97RK8);
                        }
                        if (tx97RK8 == null) {
                            if (this.AAWjF6fH.wG8XtF) {
                                tx97RK8 = EffectDef_uz.efpUr(str, UgSSdblux, YjE2wtb2);
                            } else {
                                this.VqSO4Lt.f6rOkeW(str, UgSSdblux, O6GpiiET, YjE2wtb2);
                                this.AAWjF6fH.jFnKp(wrzndvw, "puppet not ready");
                                tx97RK8 = null;
                            }
                        }
                    } finally {
                        gugbw1my2.A05T2PMh();
                    }
                }
                igY21M igy21m = this.VqSO4Lt;
                String str4 = wrzndvw.f6rOkeW;
                LinkedHashMap linkedHashMap3 = igy21m.whjgU;
                str4.getClass();
                utsFAYc utsfayc = coqbi.f6rOkeW;
                String str5 = str4 + "@" + j;
                int size = coqbi.whjgU.size() * 4;
                int size2 = (tx97RK8 == null || tx97RK8.f6rOkeW != utsfayc) ? 0 : tx97RK8.whjgU.size();
                double[] dArr2 = igy21m.l844Z;
                int i2 = size + size2;
                if (dArr2.length < i2) {
                    igy21m.l844Z = new double[Math.max(i2, dArr2.length * 2)];
                }
                DepthMeshTextureRenderer.VIhQS3(K9OlLG, coqbi, igy21m.l844Z);
                if (size2 > 0) {
                    double[] dArr3 = new double[size2];
                    tx97RK8.getClass();
                    DepthMeshTextureRenderer.wG8XtF(K9OlLG, tx97RK8, dArr3);
                    for (int i3 = 0; i3 < size2; i3++) {
                        igy21m.l844Z[size + i3] = dArr3[i3];
                    }
                }
                int length = igy21m.l844Z.length;
                int i4 = i2;
                while (true) {
                    dArr = igy21m.l844Z;
                    if (i4 >= length) {
                        break;
                    }
                    dArr[i4] = 0.0d;
                    i4++;
                }
                double[] copyOf = Arrays.copyOf(dArr, i2);
                long j2 = -3750763034362895579L;
                for (double d : copyOf) {
                    j2 = (j2 ^ Double.doubleToRawLongBits(d)) * 1099511628211L;
                }
                vbD72x vbd72x2 = (vbD72x) linkedHashMap3.remove(str5);
                if (vbd72x2 != null && vbd72x2.ezDzCv6 == coqbi && vbd72x2.ul9uLJUM == tx97RK8) {
                    str2 = str5;
                    if (vbd72x2.l844Z == j2) {
                        linkedHashMap3.put(str2, vbd72x2);
                        str3 = "@";
                        if (kYyJL6z != null) {
                            utsFAYc utsfayc2 = coqbi.f6rOkeW;
                            int[] iArr2 = vbd72x2.UgSSdblux;
                            if (iArr2 == null) {
                                cOQBi coqbi2 = vbd72x2.ezDzCv6;
                                coqbi2.getClass();
                                iArr2 = coqbi2.l844Z;
                            }
                            return new Voy7nJ(utsfayc2, iArr2, vbd72x2.f6rOkeW, vbd72x2.whjgU);
                        }
                        gUgBW1mY gugbw1my3 = lTTMnZxqa.f6rOkeW;
                        utsFAYc utsfayc3 = coqbi.f6rOkeW;
                        LinkedHashMap linkedHashMap4 = lTTMnZxqa.whjgU;
                        utsfayc3.getClass();
                        gUgBW1mY gugbw1my4 = lTTMnZxqa.f6rOkeW;
                        gugbw1my4.DeqBrqJkz();
                        try {
                            s9ewBbTa s9ewbbta2 = (s9ewBbTa) linkedHashMap4.remove(utsfayc3);
                            if (s9ewbbta2 != null) {
                                linkedHashMap4.put(utsfayc3, s9ewbbta2);
                            } else {
                                int ceil = utsfayc3.ADIKda > 5.0f ? (int) Math.ceil(Math.log(r5 / 5.0f) / Math.log(2.0d)) : 0;
                                ArrayList arrayList = new ArrayList();
                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ceil, 0, 2);
                                utsFAYc utsfayc4 = utsfayc3;
                                for (int i5 = 0; i5 < Nz1TwXGk; i5++) {
                                    UUmx3J whjgU2 = lTTMnZxqa.whjgU(utsfayc4);
                                    if (whjgU2 != null) {
                                        arrayList.add(whjgU2);
                                        utsfayc4 = whjgU2.f6rOkeW;
                                    }
                                }
                                s9ewbbta2 = new s9ewBbTa(utsfayc3, arrayList);
                                linkedHashMap4.put(utsfayc3, s9ewbbta2);
                                while (linkedHashMap4.size() > 16) {
                                    Set keySet = linkedHashMap4.keySet();
                                    keySet.getClass();
                                    linkedHashMap4.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                }
                            }
                            gugbw1my4.A05T2PMh();
                            igY21M igy21m2 = this.VqSO4Lt;
                            String str6 = wrzndvw.f6rOkeW;
                            float[] fArr = vbd72x2.f6rOkeW;
                            long j3 = vbd72x2.l844Z;
                            str6.getClass();
                            UUmx3J uUmx3J = (UUmx3J) BVWVeKmIb.NrZbcH(s9ewbbta2.whjgU);
                            utsFAYc utsfayc5 = uUmx3J != null ? uUmx3J.f6rOkeW : s9ewbbta2.f6rOkeW;
                            String str7 = str6 + str3 + j;
                            long f6rOkeW = kYyJL6z.f6rOkeW();
                            int whjgU3 = utsfayc5.whjgU() * 2;
                            LinkedHashMap linkedHashMap5 = igy21m2.HFMOOd6dn;
                            LorlY lorlY = (LorlY) linkedHashMap5.remove(str7);
                            if (lorlY != null && lorlY.ezDzCv6 == utsfayc5 && lorlY.ul9uLJUM == coqbi && lorlY.l844Z == j3 && lorlY.UgSSdblux == f6rOkeW && lorlY.f6rOkeW.length == whjgU3) {
                                linkedHashMap5.put(str7, lorlY);
                                s9ewbbta = s9ewbbta2;
                                vbd72x = vbd72x2;
                            } else {
                                if (lorlY == null || lorlY.f6rOkeW.length != whjgU3) {
                                    lorlY = new LorlY(utsfayc5.whjgU());
                                }
                                float[] fArr2 = lorlY.f6rOkeW;
                                ArrayList arrayList2 = s9ewbbta2.whjgU;
                                if (arrayList2.isEmpty()) {
                                    vgE25n5N.A05T2PMh(fArr, fArr2, 0, 0, Math.min(fArr.length, fArr2.length));
                                } else {
                                    Iterator it = arrayList2.iterator();
                                    int i6 = 0;
                                    while (it.hasNext()) {
                                        int i7 = i6 + 1;
                                        ArrayList arrayList3 = arrayList2;
                                        UUmx3J uUmx3J2 = (UUmx3J) it.next();
                                        Iterator it2 = it;
                                        float[] fArr3 = i6 == arrayList3.size() + (-1) ? fArr2 : new float[uUmx3J2.f6rOkeW.whjgU() * 2];
                                        int Ads_i8 = uUmx3J2.whjgU;
                                        int[] iArr3 = uUmx3J2.ezDzCv6;
                                        vbD72x vbd72x3 = vbd72x2;
                                        s9ewBbTa s9ewbbta3 = s9ewbbta2;
                                        int UI_i9 = 0;
                                        vgE25n5N.A05T2PMh(fArr, fArr3, 0, 0, Ads_i8 * 2);
                                        int length2 = iArr3.length;
                                        while (UI_i9 < length2) {
                                            int i10 = iArr3[UI_i9] * 2;
                                            float[] fArr4 = fArr;
                                            int i11 = uUmx3J2.ul9uLJUM[UI_i9] * 2;
                                            int i12 = (uUmx3J2.whjgU + UI_i9) * 2;
                                            fArr3[i12] = (fArr4[i10] + fArr4[i11]) * 0.5f;
                                            fArr3[i12 + 1] = (fArr4[i10 + 1] + fArr4[i11 + 1]) * 0.5f;
                                            UI_i9++;
                                            fArr = fArr4;
                                        }
                                        fArr = fArr3;
                                        i6 = i7;
                                        s9ewbbta2 = s9ewbbta3;
                                        arrayList2 = arrayList3;
                                        vbd72x2 = vbd72x3;
                                        it = it2;
                                    }
                                }
                                s9ewbbta = s9ewbbta2;
                                vbd72x = vbd72x2;
                                int i13 = 0;
                                while (true) {
                                    int i14 = i13 + 1;
                                    if (i14 >= fArr2.length) {
                                        break;
                                    }
                                    kYyJL6z.whjgU(fArr2[i13], fArr2[i14], i13, fArr2);
                                    i13 += 2;
                                }
                                EffectDef_ts0.udFZ2CUi(fArr2, lorlY.whjgU);
                                lorlY.ezDzCv6 = utsfayc5;
                                lorlY.ul9uLJUM = coqbi;
                                lorlY.l844Z = j3;
                                lorlY.UgSSdblux = f6rOkeW;
                                linkedHashMap5.put(str7, lorlY);
                                while (linkedHashMap5.size() > 256) {
                                    Set keySet2 = linkedHashMap5.keySet();
                                    keySet2.getClass();
                                    linkedHashMap5.remove(BVWVeKmIb.vMWSEP5G(keySet2));
                                }
                            }
                            s9ewBbTa s9ewbbta4 = s9ewbbta;
                            UUmx3J uUmx3J3 = (UUmx3J) BVWVeKmIb.NrZbcH(s9ewbbta4.whjgU);
                            utsFAYc utsfayc6 = uUmx3J3 != null ? uUmx3J3.f6rOkeW : s9ewbbta4.f6rOkeW;
                            vbD72x vbd72x4 = vbd72x;
                            int[] iArr4 = vbd72x4.UgSSdblux;
                            if (iArr4 == null) {
                                cOQBi coqbi3 = vbd72x4.ezDzCv6;
                                coqbi3.getClass();
                                iArr4 = coqbi3.l844Z;
                            }
                            ArrayList arrayList4 = s9ewbbta4.whjgU;
                            if (!arrayList4.isEmpty()) {
                                if (iArr4 == s9ewbbta4.ezDzCv6) {
                                    iArr4 = s9ewbbta4.ul9uLJUM;
                                } else {
                                    int size3 = arrayList4.size();
                                    int[] iArr5 = iArr4;
                                    int i15 = 0;
                                    while (i15 < size3) {
                                        int[] iArr6 = new int[iArr5.length * 4];
                                        int length3 = iArr5.length;
                                        for (int i16 = 0; i16 < length3; i16++) {
                                            int i17 = iArr5[i16] * 4;
                                            int i18 = i16 * 4;
                                            iArr6[i18] = i17;
                                            iArr6[i18 + 1] = i17 + 1;
                                            iArr6[i18 + 2] = i17 + 2;
                                            iArr6[i18 + 3] = i17 + 3;
                                        }
                                        i15++;
                                        iArr5 = iArr6;
                                    }
                                    s9ewbbta4.ezDzCv6 = iArr4;
                                    s9ewbbta4.ul9uLJUM = iArr5;
                                    iArr4 = iArr5;
                                }
                            }
                            return new Voy7nJ(utsfayc6, iArr4, lorlY.f6rOkeW, lorlY.whjgU);
                        } catch (Throwable th) {
                            gugbw1my4.A05T2PMh();
                            throw th;
                        }
                    }
                } else {
                    str2 = str5;
                }
                if (vbd72x2 == null || vbd72x2.f6rOkeW.length != utsfayc.whjgU() * 2) {
                    vbd72x2 = new vbD72x(utsfayc.whjgU());
                }
                float[] fArr5 = vbd72x2.f6rOkeW;
                if (igy21m.ezDzCv6 != coqbi) {
                    i = size2;
                    str3 = "@";
                    igy21m.ul9uLJUM = new senvlkI(coqbi.ul9uLJUM, coqbi.whjgU.size());
                    igy21m.ezDzCv6 = coqbi;
                } else {
                    str3 = "@";
                    i = size2;
                }
                double[] dArr4 = igy21m.l844Z;
                senvlkI senvlki = igy21m.ul9uLJUM;
                senvlki.getClass();
                coqbi.whjgU(dArr4, senvlki, fArr5);
                EffectDef_ts0.udFZ2CUi(fArr5, vbd72x2.whjgU);
                if (i > 0) {
                    tx97RK8.getClass();
                    int length4 = tx97RK8.ezDzCv6.length;
                    if (igy21m.UgSSdblux.length < length4) {
                        igy21m.UgSSdblux = new long[length4];
                    }
                    int[] iArr7 = vbd72x2.UgSSdblux;
                    if (iArr7 != null) {
                        int[] iArr8 = iArr7.length == length4 ? iArr7 : null;
                        if (iArr8 != null) {
                            iArr = iArr8;
                            double[] dArr5 = igy21m.l844Z;
                            dArr5.getClass();
                            EffectDef_rFNUJbAal.rj2oTU(i2, dArr5.length);
                            double[] copyOfRange = Arrays.copyOfRange(dArr5, size, i2);
                            copyOfRange.getClass();
                            tx97RK8.whjgU(copyOfRange, igy21m.UgSSdblux, iArr);
                            vbd72x2.UgSSdblux = iArr;
                        }
                    }
                    iArr = new int[length4];
                    double[] dArr52 = igy21m.l844Z;
                    dArr52.getClass();
                    EffectDef_rFNUJbAal.rj2oTU(i2, dArr52.length);
                    double[] copyOfRange2 = Arrays.copyOfRange(dArr52, size, i2);
                    copyOfRange2.getClass();
                    tx97RK8.whjgU(copyOfRange2, igy21m.UgSSdblux, iArr);
                    vbd72x2.UgSSdblux = iArr;
                } else {
                    vbd72x2.UgSSdblux = null;
                }
                vbd72x2.ezDzCv6 = coqbi;
                vbd72x2.ul9uLJUM = tx97RK8;
                vbd72x2.l844Z = j2;
                linkedHashMap3.put(str2, vbd72x2);
                while (linkedHashMap3.size() > 256) {
                    Set keySet3 = linkedHashMap3.keySet();
                    keySet3.getClass();
                    linkedHashMap3.remove(BVWVeKmIb.vMWSEP5G(keySet3));
                }
                if (kYyJL6z != null) {
                }
            } finally {
                gugbw1my.A05T2PMh();
            }
        }
        return jtb1B(wrzndvw, j, kYyJL6z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:12|(1:14)(1:230)|15|(1:17)|18|(14:19|20|21|22|23|(3:212|213|(5:215|216|(1:218)(1:221)|219|220))|25|26|27|28|29|30|32|33)|(10:(5:35|36|37|(1:39)(1:198)|(22:41|42|(1:44)(1:195)|(1:46)|(11:175|176|177|178|179|180|181|182|183|184|185)(1:49)|(1:174)(2:52|53)|(1:173)(13:56|57|58|59|60|61|62|(3:(1:65)(1:166)|66|67)(1:167)|68|69|70|71|72)|73|74|(1:76)(6:(2:142|143)(1:151)|144|145|146|147|148)|(2:139|140)|(1:79)|80|81|82|(1:84)|85|99|(1:101)(1:(3:115|116|(9:118|119|120|121|122|123|124|103|(2:105|106)(2:107|108)))(1:114))|102|103|(0)(0)))(1:201)|81|82|(0)|85|99|(0)(0)|102|103|(0)(0))|197|42|(0)(0)|(0)|(0)(0)|(0)|174|(0)|173|73|74|(0)(0)|(0)|(0)|80) */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03e5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03e6, code lost:
    
        r3 = r14;
        r1 = r15;
        r33 = 1;
        r28 = r22;
        r29 = r27;
        r27 = r4;
        r4 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x032e A[Catch: all -> 0x0334, TRY_ENTER, TryCatch #13 {all -> 0x0334, blocks: (B:101:0x032e, B:110:0x0342, B:112:0x0348, B:114:0x034e, B:120:0x0377), top: B:99:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x014e A[Catch: all -> 0x03f3, TRY_LEAVE, TryCatch #12 {all -> 0x03f3, blocks: (B:33:0x0102, B:42:0x0140, B:195:0x014e), top: B:32:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0156 A[Catch: all -> 0x015a, TRY_ENTER, TRY_LEAVE, TryCatch #20 {all -> 0x015a, blocks: (B:37:0x0119, B:41:0x0127, B:46:0x0156), top: B:36:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x027f A[Catch: all -> 0x026b, TRY_ENTER, TryCatch #8 {all -> 0x026b, blocks: (B:72:0x024e, B:76:0x027f, B:142:0x029b, B:158:0x0265, B:159:0x026a, B:69:0x0235), top: B:68:0x0235, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f3 A[Catch: all -> 0x02e5, TryCatch #4 {all -> 0x02e5, blocks: (B:140:0x02e0, B:79:0x02f3, B:80:0x0306, B:84:0x031f, B:85:0x0327), top: B:139:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x031f A[Catch: all -> 0x02e5, TRY_ENTER, TryCatch #4 {all -> 0x02e5, blocks: (B:140:0x02e0, B:79:0x02f3, B:80:0x0306, B:84:0x031f, B:85:0x0327), top: B:139:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0451  */
    /* JADX WARN: Type inference failed for: r27v10 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v24 */
    /* JADX WARN: Type inference failed for: r27v35 */
    /* JADX WARN: Type inference failed for: r27v36 */
    /* JADX WARN: Type inference failed for: r27v37 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void UhKhm3qDn(List list, ynJCihk5 ynjcihk5, DSuqhX dSuqhX, float[] fArr, int i, FvZMtrYmJ fvZMtrYmJ, U8KyugD u8KyugD, boolean Ads_z, Float f, boolean z2, V0kqJS v0kqJS, List list2, float[] fArr2, float[] fArr3, String str, WDlSSn wDlSSn, dLG4I dlg4i) {
        int[] iArr;
        char c;
        int[] iArr2;
        float[] fArr4;
        int i2;
        int i3;
        char c2;
        char c3;
        ?? r27;
        char c4;
        char c5;
        char UI_c6;
        int i4;
        char c7;
        char c8;
        DSuqhX dSuqhX2;
        int f8UnRI8;
        int[] iArr3;
        int[] iArr4;
        int i5;
        int[] UgSSdblux;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        char Ads_c9;
        WDlSSn wDlSSn2;
        int i10;
        float[] fArr5;
        int i11;
        char Ads_c10;
        float f2;
        char UI_c11;
        int i12;
        int i13;
        int Rp8Yo;
        GLRender_JSgGb7 jSgGb7;
        GLRender_JSgGb7 jSgGb72;
        GLRender_JSgGb7 jSgGb73 = this;
        dLG4I dlg4i2 = dlg4i;
        int[] iArr5 = new int[4];
        jSgGb73.whjgU.getClass();
        GLES20.glGetIntegerv(2978, iArr5, 0);
        int i14 = iArr5[2];
        int i15 = iArr5[3];
        if (i14 <= 0 || i15 <= 0) {
            if (z2) {
                jSgGb73.AAWjF6fH.jFnKp(null, "model effect viewport");
                return;
            } else {
                if (i == 0) {
                    dlg4i2.invoke(dSuqhX);
                    return;
                }
                return;
            }
        }
        int[] iArr6 = new int[1];
        jSgGb73.whjgU.getClass();
        GLES20.glGetIntegerv(36006, iArr6, 0);
        jSgGb73.UgSSdblux.O6GpiiET(i14, i15);
        xuhRWx0Hg xuhrwx0hg = jSgGb73.ezDzCv6;
        if (xuhrwx0hg.wG8XtF == 0 || xuhrwx0hg.YjE2wtb2 == 0 || xuhrwx0hg.wDcZsq == 0 || xuhrwx0hg.JDp16 == 0) {
            if (z2) {
                jSgGb73.AAWjF6fH.jFnKp(null, "model effect target");
                return;
            } else {
                if (i == 0) {
                    dlg4i2.invoke(dSuqhX);
                    return;
                }
                return;
            }
        }
        int HFMOOd6dn = xuhRWx0Hg.VqSO4Lt(list) ? jSgGb73.UgSSdblux.HFMOOd6dn(iArr6[0], iArr5) : 0;
        jSgGb73.whjgU.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        if (glIsEnabled) {
            jSgGb73.whjgU.getClass();
            GLES20.glDisable(3089);
        }
        xuhRWx0Hg xuhrwx0hg2 = jSgGb73.ezDzCv6;
        int i16 = xuhrwx0hg2.UgSSdblux;
        int i17 = xuhrwx0hg2.HFMOOd6dn;
        float[] fArr6 = xuhrwx0hg2.pCMOplmOO;
        jSgGb73.whjgU.getClass();
        try {
            try {
                GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, jSgGb73.ezDzCv6.wG8XtF);
                GLRender_iAknp.wZgCypW(jSgGb73.whjgU, jSgGb73.ezDzCv6.YjE2wtb2);
                if (z2) {
                    try {
                        jSgGb73.whjgU.getClass();
                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                            jSgGb73.AAWjF6fH.jFnKp(null, "model effect framebuffer");
                            xuhRWx0Hg xuhrwx0hg3 = jSgGb73.ezDzCv6;
                            xuhrwx0hg3.UgSSdblux = i16;
                            xuhrwx0hg3.HFMOOd6dn = i17;
                            xuhrwx0hg3.pCMOplmOO = fArr6;
                            GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr6[0]);
                            GLRender_iAknp iaknp = jSgGb73.whjgU;
                            int i18 = iArr5[0];
                            int i19 = iArr5[1];
                            int i20 = iArr5[2];
                            int DataModel_i21 = iArr5[3];
                            iaknp.getClass();
                            GLES20.glViewport(i18, i19, i20, DataModel_i21);
                            GLRender_iAknp iaknp2 = jSgGb73.whjgU;
                            if (glIsEnabled) {
                                iaknp2.getClass();
                                GLES20.glEnable(3089);
                            } else {
                                iaknp2.getClass();
                                GLES20.glDisable(3089);
                            }
                            jSgGb73.whjgU.getClass();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        iArr = iArr5;
                        iArr2 = iArr6;
                        fArr4 = fArr6;
                        i2 = i16;
                        i3 = i17;
                        c4 = 1;
                        c3 = 1;
                        r27 = 0;
                        xuhRWx0Hg xuhrwx0hg4 = jSgGb73.ezDzCv6;
                        xuhrwx0hg4.UgSSdblux = i2;
                        xuhrwx0hg4.HFMOOd6dn = i3;
                        xuhrwx0hg4.pCMOplmOO = fArr4;
                        GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                        GLRender_iAknp iaknp3 = jSgGb73.whjgU;
                        int i22 = iArr[r27];
                        int i23 = iArr[c3];
                        int i24 = iArr[2];
                        int i25 = iArr[3];
                        iaknp3.getClass();
                        GLES20.glViewport(i22, i23, i24, i25);
                        GLRender_iAknp iaknp4 = jSgGb73.whjgU;
                        if (glIsEnabled) {
                        }
                        if (c4 != 0) {
                        }
                        throw th;
                    }
                }
                try {
                    jSgGb73.whjgU.getClass();
                    try {
                        GLES20.glViewport(0, 0, i14, i15);
                        try {
                            jSgGb73.whjgU.getClass();
                            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                            jSgGb73.whjgU.getClass();
                            GLES20.glClear(16384);
                        } catch (Throwable th2) {
                            th = th2;
                            iArr = iArr5;
                            iArr2 = iArr6;
                            fArr4 = fArr6;
                            i2 = i16;
                            i3 = i17;
                            c2 = 1;
                            c5 = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        UI_c6 = 0;
                        iArr = iArr5;
                        c = UI_c6;
                        iArr2 = iArr6;
                        fArr4 = fArr6;
                        i2 = i16;
                        i3 = i17;
                        c2 = 1;
                        c5 = c;
                        c4 = c2;
                        r27 = c5;
                        c3 = c2;
                        xuhRWx0Hg xuhrwx0hg42 = jSgGb73.ezDzCv6;
                        xuhrwx0hg42.UgSSdblux = i2;
                        xuhrwx0hg42.HFMOOd6dn = i3;
                        xuhrwx0hg42.pCMOplmOO = fArr4;
                        GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                        GLRender_iAknp iaknp32 = jSgGb73.whjgU;
                        int i222 = iArr[r27];
                        int i232 = iArr[c3];
                        int i242 = iArr[2];
                        int i252 = iArr[3];
                        iaknp32.getClass();
                        GLES20.glViewport(i222, i232, i242, i252);
                        GLRender_iAknp iaknp42 = jSgGb73.whjgU;
                        if (glIsEnabled) {
                            iaknp42.getClass();
                            GLES20.glDisable(3089);
                        } else {
                            iaknp42.getClass();
                            GLES20.glEnable(3089);
                        }
                        if (c4 != 0) {
                            jSgGb73.whjgU.getClass();
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    UI_c6 = 0;
                }
            } catch (Throwable th5) {
                th = th5;
                iArr = iArr5;
                iArr2 = iArr6;
                fArr4 = fArr6;
                i2 = i16;
                i3 = i17;
                c2 = 1;
                c5 = 0;
            }
        } catch (Throwable th6) {
            th = th6;
            iArr = iArr5;
            c = 0;
        }
        try {
            try {
                if (dSuqhX != null) {
                    i4 = 16384;
                    try {
                        DSuqhX dSuqhX3 = dSuqhX.whjgU < 0.999f ? dSuqhX : null;
                        if (dSuqhX3 != null) {
                            dSuqhX2 = DSuqhX.f6rOkeW(dSuqhX3, 10);
                            xuhRWx0Hg xuhrwx0hg5 = jSgGb73.ezDzCv6;
                            xuhrwx0hg5.UgSSdblux = i14;
                            xuhrwx0hg5.HFMOOd6dn = i15;
                            f8UnRI8 = !z2 ? -1 : jSgGb73.f8UnRI8(i14, list, i15);
                            if (f8UnRI8 < 0) {
                                dlg4i2.invoke(dSuqhX2);
                            }
                            if (u8KyugD == null) {
                                try {
                                    Set set = Zuh1Rq.f6rOkeW;
                                    float[] ezDzCv6 = Zuh1Rq.ezDzCv6(i14, i15, u8KyugD.ul9uLJUM);
                                    iArr3 = iArr5;
                                    try {
                                        float f3 = u8KyugD.l844Z + 1.0f + u8KyugD.HFMOOd6dn;
                                        float f4 = u8KyugD.UgSSdblux + 1.0f + u8KyugD.pCMOplmOO;
                                        try {
                                            float f5 = u8KyugD.whjgU * f3;
                                            float f6 = u8KyugD.ezDzCv6 * f4;
                                            float UI_f7 = ezDzCv6[0] * f3;
                                            float f8 = u8KyugD.AAWjF6fH;
                                            iArr4 = iArr6;
                                            i5 = HFMOOd6dn;
                                            try {
                                                UgSSdblux = Zuh1Rq.UgSSdblux(f5, f6, UI_f7 * f8, ezDzCv6[1] * f4 * f8, i14 * i15);
                                            } catch (Throwable th7) {
                                                th = th7;
                                                fArr4 = fArr6;
                                                i2 = i16;
                                                i3 = i17;
                                                c7 = 1;
                                                c8 = 1;
                                                iArr = iArr3;
                                                iArr2 = iArr4;
                                                r27 = 0;
                                                c4 = c7;
                                                c3 = c8;
                                                xuhRWx0Hg xuhrwx0hg422 = jSgGb73.ezDzCv6;
                                                xuhrwx0hg422.UgSSdblux = i2;
                                                xuhrwx0hg422.HFMOOd6dn = i3;
                                                xuhrwx0hg422.pCMOplmOO = fArr4;
                                                GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                                GLRender_iAknp iaknp322 = jSgGb73.whjgU;
                                                int i2222 = iArr[r27];
                                                int i2322 = iArr[c3];
                                                int i2422 = iArr[2];
                                                int i2522 = iArr[3];
                                                iaknp322.getClass();
                                                GLES20.glViewport(i2222, i2322, i2422, i2522);
                                                GLRender_iAknp iaknp422 = jSgGb73.whjgU;
                                                if (glIsEnabled) {
                                                }
                                                if (c4 != 0) {
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            iArr4 = iArr6;
                                            fArr4 = fArr6;
                                            i2 = i16;
                                            i3 = i17;
                                            c7 = 1;
                                            c8 = 1;
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            r27 = 0;
                                            c4 = c7;
                                            c3 = c8;
                                            xuhRWx0Hg xuhrwx0hg4222 = jSgGb73.ezDzCv6;
                                            xuhrwx0hg4222.UgSSdblux = i2;
                                            xuhrwx0hg4222.HFMOOd6dn = i3;
                                            xuhrwx0hg4222.pCMOplmOO = fArr4;
                                            GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                            GLRender_iAknp iaknp3222 = jSgGb73.whjgU;
                                            int i22222 = iArr[r27];
                                            int i23222 = iArr[c3];
                                            int i24222 = iArr[2];
                                            int i25222 = iArr[3];
                                            iaknp3222.getClass();
                                            GLES20.glViewport(i22222, i23222, i24222, i25222);
                                            GLRender_iAknp iaknp4222 = jSgGb73.whjgU;
                                            if (glIsEnabled) {
                                            }
                                            if (c4 != 0) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    iArr3 = iArr5;
                                }
                            } else {
                                iArr3 = iArr5;
                                iArr4 = iArr6;
                                i5 = HFMOOd6dn;
                                UgSSdblux = null;
                            }
                            if (u8KyugD != null || UgSSdblux == null) {
                                i6 = 0;
                                i7 = 0;
                                Ads_i8 = 0;
                            } else {
                                Ads_i8 = UgSSdblux[0];
                                i6 = UgSSdblux[1];
                                i7 = jSgGb73.UgSSdblux.LjzdkTaiR(Ads_i8, i6, "wide#src", false);
                            }
                            if (u8KyugD != null || i7 == 0) {
                                UI_i9 = i6;
                                Ads_c9 = 0;
                            } else {
                                try {
                                    GLRender_iAknp.wZgCypW(jSgGb73.whjgU, i7);
                                    jSgGb73.whjgU.getClass();
                                    try {
                                        GLES20.glViewport(0, 0, Ads_i8, i6);
                                        jSgGb73.whjgU.getClass();
                                        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                        jSgGb73.whjgU.getClass();
                                        GLES20.glClear(i4);
                                        xuhRWx0Hg xuhrwx0hg6 = jSgGb73.ezDzCv6;
                                        xuhrwx0hg6.UgSSdblux = Ads_i8;
                                        xuhrwx0hg6.HFMOOd6dn = i6;
                                        xuhrwx0hg6.pCMOplmOO = u8KyugD.f6rOkeW;
                                        Float Ads_f9 = xuhrwx0hg6.hnbcH;
                                        if (u8KyugD.AAWjF6fH > 1.05f) {
                                            UI_i9 = i6;
                                            jSgGb73.ezDzCv6.hnbcH = Float.valueOf((Ads_f9 != null ? Ads_f9.floatValue() : jSgGb73.eqTAAq9U7(jSgGb73.ezDzCv6.f6rOkeW)) * u8KyugD.AAWjF6fH);
                                        } else {
                                            UI_i9 = i6;
                                        }
                                        try {
                                            try {
                                                dlg4i2.invoke(dSuqhX2);
                                                jSgGb73.ezDzCv6.hnbcH = Ads_f9;
                                                xuhRWx0Hg xuhrwx0hg7 = jSgGb73.ezDzCv6;
                                                xuhrwx0hg7.pCMOplmOO = null;
                                                GLRender_iAknp.wZgCypW(jSgGb73.whjgU, xuhrwx0hg7.YjE2wtb2);
                                                jSgGb73.whjgU.getClass();
                                                Ads_c9 = 0;
                                                GLES20.glViewport(0, 0, i14, i15);
                                            } catch (Throwable th11) {
                                                jSgGb73.ezDzCv6.hnbcH = Ads_f9;
                                                throw th11;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            i2 = i16;
                                            i3 = i17;
                                            c4 = 1;
                                            c3 = 1;
                                            iArr = iArr3;
                                            iArr2 = iArr4;
                                            r27 = dlg4i2;
                                            fArr4 = fArr6;
                                            xuhRWx0Hg xuhrwx0hg42222 = jSgGb73.ezDzCv6;
                                            xuhrwx0hg42222.UgSSdblux = i2;
                                            xuhrwx0hg42222.HFMOOd6dn = i3;
                                            xuhrwx0hg42222.pCMOplmOO = fArr4;
                                            GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                            GLRender_iAknp iaknp32222 = jSgGb73.whjgU;
                                            int i222222 = iArr[r27];
                                            int i232222 = iArr[c3];
                                            int i242222 = iArr[2];
                                            int i252222 = iArr[3];
                                            iaknp32222.getClass();
                                            GLES20.glViewport(i222222, i232222, i242222, i252222);
                                            GLRender_iAknp iaknp42222 = jSgGb73.whjgU;
                                            if (glIsEnabled) {
                                            }
                                            if (c4 != 0) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        dlg4i2 = null;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    dlg4i2 = null;
                                }
                            }
                            xuhRWx0Hg xuhrwx0hg8 = jSgGb73.ezDzCv6;
                            xuhrwx0hg8.UgSSdblux = i16;
                            xuhrwx0hg8.HFMOOd6dn = i17;
                            if (list.isEmpty()) {
                                float[] fArr7 = u8KyugD != null ? u8KyugD.ADIKda : null;
                                int i26 = f8UnRI8;
                                wDlSSn2 = wDlSSn;
                                i10 = i16;
                                int i27 = Ads_i8;
                                fArr5 = fArr6;
                                i11 = i17;
                                Ads_c10 = 1;
                                int i28 = UI_i9;
                                iArr2 = iArr4;
                                int i29 = i5;
                                f2 = TimelineKeyframeEngine.ezDzCv6;
                                UI_c11 = Ads_c9;
                                iArr = iArr3;
                                i12 = i14;
                                i13 = i15;
                                try {
                                    Rp8Yo = Rp8Yo(jSgGb73, list, fArr, i12, i13, fvZMtrYmJ, i7, i27, i28, fArr7, i29, Ads_z, i26, f, v0kqJS, fArr2, fArr3, 0, null, str, 395264);
                                    jSgGb7 = jSgGb73;
                                    UI_c11 = UI_c11;
                                    Ads_c10 = Ads_c10;
                                } catch (Throwable th15) {
                                    th = th15;
                                    i2 = i10;
                                    i3 = i11;
                                    fArr4 = fArr5;
                                    c5 = UI_c11;
                                    c2 = Ads_c10;
                                    c4 = c2;
                                    r27 = c5;
                                    c3 = c2;
                                    xuhRWx0Hg xuhrwx0hg422222 = jSgGb73.ezDzCv6;
                                    xuhrwx0hg422222.UgSSdblux = i2;
                                    xuhrwx0hg422222.HFMOOd6dn = i3;
                                    xuhrwx0hg422222.pCMOplmOO = fArr4;
                                    GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                    GLRender_iAknp iaknp322222 = jSgGb73.whjgU;
                                    int i2222222 = iArr[r27];
                                    int i2322222 = iArr[c3];
                                    int i2422222 = iArr[2];
                                    int i2522222 = iArr[3];
                                    iaknp322222.getClass();
                                    GLES20.glViewport(i2222222, i2322222, i2422222, i2522222);
                                    GLRender_iAknp iaknp422222 = jSgGb73.whjgU;
                                    if (glIsEnabled) {
                                    }
                                    if (c4 != 0) {
                                    }
                                    throw th;
                                }
                            } else {
                                Rp8Yo = jSgGb73.ezDzCv6.YjE2wtb2;
                                wDlSSn2 = wDlSSn;
                                jSgGb7 = jSgGb73;
                                i12 = i14;
                                i13 = i15;
                                fArr5 = fArr6;
                                i10 = i16;
                                i11 = i17;
                                Ads_c10 = 1;
                                iArr = iArr3;
                                iArr2 = iArr4;
                                f2 = TimelineKeyframeEngine.ezDzCv6;
                                UI_c11 = Ads_c9;
                            }
                            if (wDlSSn2 != null) {
                                try {
                                    Rp8Yo = jSgGb7.JN3AEsbZ(Rp8Yo, i12, i13, wDlSSn2);
                                } catch (Throwable th16) {
                                    th = th16;
                                    jSgGb73 = jSgGb7;
                                    i2 = i10;
                                    i3 = i11;
                                    fArr4 = fArr5;
                                    c5 = UI_c11;
                                    c2 = Ads_c10;
                                    c4 = c2;
                                    r27 = c5;
                                    c3 = c2;
                                    xuhRWx0Hg xuhrwx0hg4222222 = jSgGb73.ezDzCv6;
                                    xuhrwx0hg4222222.UgSSdblux = i2;
                                    xuhrwx0hg4222222.HFMOOd6dn = i3;
                                    xuhrwx0hg4222222.pCMOplmOO = fArr4;
                                    GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                    GLRender_iAknp iaknp3222222 = jSgGb73.whjgU;
                                    int i22222222 = iArr[r27];
                                    int i23222222 = iArr[c3];
                                    int i24222222 = iArr[2];
                                    int i25222222 = iArr[3];
                                    iaknp3222222.getClass();
                                    GLES20.glViewport(i22222222, i23222222, i24222222, i25222222);
                                    GLRender_iAknp iaknp4222222 = jSgGb73.whjgU;
                                    if (glIsEnabled) {
                                    }
                                    if (c4 != 0) {
                                    }
                                    throw th;
                                }
                            }
                            if (ynjcihk5 != null) {
                                Rp8Yo = jSgGb7.UgSSdblux.nRQYckxJL(Rp8Yo, i12, i13, ynjcihk5, 0);
                            }
                            GLRender_iAknp.ul9uLJUM(jSgGb7.whjgU, iArr2[UI_c11 == true ? 1 : 0]);
                            GLRender_iAknp iaknp5 = jSgGb7.whjgU;
                            int i30 = iArr[UI_c11 == true ? 1 : 0];
                            int i31 = iArr[Ads_c10];
                            int i32 = iArr[2];
                            int i33 = iArr[3];
                            iaknp5.getClass();
                            GLES20.glViewport(i30, i31, i32, i33);
                            if (glIsEnabled) {
                                jSgGb7.whjgU.getClass();
                                GLES20.glEnable(3089);
                            }
                            jSgGb7.whjgU.getClass();
                            if (i == 0) {
                                jSgGb7.wZgCypW(Rp8Yo, i);
                            } else if (dSuqhX == null || dSuqhX.f6rOkeW == 0 || dSuqhX.ezDzCv6 <= f2) {
                                try {
                                    GLRender_DoSOwRon doSOwRon = jSgGb7.ul9uLJUM.UgSSdblux;
                                    if (doSOwRon != null) {
                                        try {
                                            GLRender_JSgGb7 jSgGb74 = jSgGb7;
                                            try {
                                                lfEweIeJ(jSgGb74, doSOwRon, Rp8Yo, jSgGb7.ezDzCv6.nccOKIk2y, jSgGb7.l844Z.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, list2, 256);
                                                jSgGb72 = jSgGb74;
                                                xuhRWx0Hg xuhrwx0hg9 = jSgGb72.ezDzCv6;
                                                xuhrwx0hg9.UgSSdblux = i10;
                                                xuhrwx0hg9.HFMOOd6dn = i11;
                                                xuhrwx0hg9.pCMOplmOO = fArr5;
                                                GLRender_iAknp.ul9uLJUM(jSgGb72.whjgU, iArr2[UI_c11 == true ? 1 : 0]);
                                                GLRender_iAknp iaknp6 = jSgGb72.whjgU;
                                                int i34 = iArr[UI_c11 == true ? 1 : 0];
                                                int i35 = iArr[Ads_c10];
                                                int i36 = iArr[2];
                                                int i37 = iArr[3];
                                                iaknp6.getClass();
                                                GLES20.glViewport(i34, i35, i36, i37);
                                                GLRender_iAknp iaknp7 = jSgGb72.whjgU;
                                                if (glIsEnabled) {
                                                    iaknp7.getClass();
                                                    GLES20.glEnable(3089);
                                                    return;
                                                } else {
                                                    iaknp7.getClass();
                                                    GLES20.glDisable(3089);
                                                    return;
                                                }
                                            } catch (Throwable th17) {
                                                th = th17;
                                                jSgGb73 = jSgGb74;
                                                c4 = UI_c11 == true ? 1 : 0;
                                                i2 = i10;
                                                i3 = i11;
                                                fArr4 = fArr5;
                                                r27 = UI_c11;
                                                c3 = Ads_c10;
                                                xuhRWx0Hg xuhrwx0hg42222222 = jSgGb73.ezDzCv6;
                                                xuhrwx0hg42222222.UgSSdblux = i2;
                                                xuhrwx0hg42222222.HFMOOd6dn = i3;
                                                xuhrwx0hg42222222.pCMOplmOO = fArr4;
                                                GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                                GLRender_iAknp iaknp32222222 = jSgGb73.whjgU;
                                                int i222222222 = iArr[r27];
                                                int i232222222 = iArr[c3];
                                                int i242222222 = iArr[2];
                                                int i252222222 = iArr[3];
                                                iaknp32222222.getClass();
                                                GLES20.glViewport(i222222222, i232222222, i242222222, i252222222);
                                                GLRender_iAknp iaknp42222222 = jSgGb73.whjgU;
                                                if (glIsEnabled) {
                                                }
                                                if (c4 != 0) {
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th18) {
                                            th = th18;
                                            jSgGb73 = jSgGb7;
                                            c4 = UI_c11 == true ? 1 : 0;
                                            i2 = i10;
                                            i3 = i11;
                                            fArr4 = fArr5;
                                            r27 = UI_c11;
                                            c3 = Ads_c10;
                                            xuhRWx0Hg xuhrwx0hg422222222 = jSgGb73.ezDzCv6;
                                            xuhrwx0hg422222222.UgSSdblux = i2;
                                            xuhrwx0hg422222222.HFMOOd6dn = i3;
                                            xuhrwx0hg422222222.pCMOplmOO = fArr4;
                                            GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                            GLRender_iAknp iaknp322222222 = jSgGb73.whjgU;
                                            int i2222222222 = iArr[r27];
                                            int i2322222222 = iArr[c3];
                                            int i2422222222 = iArr[2];
                                            int i2522222222 = iArr[3];
                                            iaknp322222222.getClass();
                                            GLES20.glViewport(i2222222222, i2322222222, i2422222222, i2522222222);
                                            GLRender_iAknp iaknp422222222 = jSgGb73.whjgU;
                                            if (glIsEnabled) {
                                            }
                                            if (c4 != 0) {
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th19) {
                                    th = th19;
                                    jSgGb73 = jSgGb7;
                                    i2 = i10;
                                    i3 = i11;
                                    fArr4 = fArr5;
                                    c4 = UI_c11 == true ? 1 : 0;
                                    r27 = UI_c11;
                                    c3 = Ads_c10;
                                    xuhRWx0Hg xuhrwx0hg4222222222 = jSgGb73.ezDzCv6;
                                    xuhrwx0hg4222222222.UgSSdblux = i2;
                                    xuhrwx0hg4222222222.HFMOOd6dn = i3;
                                    xuhrwx0hg4222222222.pCMOplmOO = fArr4;
                                    GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                                    GLRender_iAknp iaknp3222222222 = jSgGb73.whjgU;
                                    int i22222222222 = iArr[r27];
                                    int i23222222222 = iArr[c3];
                                    int i24222222222 = iArr[2];
                                    int i25222222222 = iArr[3];
                                    iaknp3222222222.getClass();
                                    GLES20.glViewport(i22222222222, i23222222222, i24222222222, i25222222222);
                                    GLRender_iAknp iaknp4222222222 = jSgGb73.whjgU;
                                    if (glIsEnabled) {
                                    }
                                    if (c4 != 0) {
                                    }
                                    throw th;
                                }
                            } else {
                                GLRender_DoSOwRon doSOwRon2 = jSgGb7.ul9uLJUM.rj2oTU;
                                float[] fArr8 = jSgGb7.ezDzCv6.nccOKIk2y;
                                GLRender_GX4rmNf gX4rmNf = jSgGb7.l844Z;
                                gX4rmNf.ul9uLJUM(doSOwRon2, 3553, Rp8Yo, fArr8, gX4rmNf.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, dSuqhX, list2, 0);
                            }
                            jSgGb72 = jSgGb7;
                            xuhRWx0Hg xuhrwx0hg92 = jSgGb72.ezDzCv6;
                            xuhrwx0hg92.UgSSdblux = i10;
                            xuhrwx0hg92.HFMOOd6dn = i11;
                            xuhrwx0hg92.pCMOplmOO = fArr5;
                            GLRender_iAknp.ul9uLJUM(jSgGb72.whjgU, iArr2[UI_c11 == true ? 1 : 0]);
                            GLRender_iAknp iaknp62 = jSgGb72.whjgU;
                            int i342 = iArr[UI_c11 == true ? 1 : 0];
                            int i352 = iArr[Ads_c10];
                            int i362 = iArr[2];
                            int i372 = iArr[3];
                            iaknp62.getClass();
                            GLES20.glViewport(i342, i352, i362, i372);
                            GLRender_iAknp iaknp72 = jSgGb72.whjgU;
                            if (glIsEnabled) {
                            }
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        iArr = iArr5;
                        iArr2 = iArr6;
                        fArr4 = fArr6;
                        i2 = i16;
                        i3 = i17;
                        c7 = 1;
                        c8 = 1;
                        r27 = 0;
                        c4 = c7;
                        c3 = c8;
                        xuhRWx0Hg xuhrwx0hg42222222222 = jSgGb73.ezDzCv6;
                        xuhrwx0hg42222222222.UgSSdblux = i2;
                        xuhrwx0hg42222222222.HFMOOd6dn = i3;
                        xuhrwx0hg42222222222.pCMOplmOO = fArr4;
                        GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
                        GLRender_iAknp iaknp32222222222 = jSgGb73.whjgU;
                        int i222222222222 = iArr[r27];
                        int i232222222222 = iArr[c3];
                        int i242222222222 = iArr[2];
                        int i252222222222 = iArr[3];
                        iaknp32222222222.getClass();
                        GLES20.glViewport(i222222222222, i232222222222, i242222222222, i252222222222);
                        GLRender_iAknp iaknp42222222222 = jSgGb73.whjgU;
                        if (glIsEnabled) {
                        }
                        if (c4 != 0) {
                        }
                        throw th;
                    }
                } else {
                    i4 = 16384;
                }
                if (i == 0) {
                }
                jSgGb72 = jSgGb7;
                xuhRWx0Hg xuhrwx0hg922 = jSgGb72.ezDzCv6;
                xuhrwx0hg922.UgSSdblux = i10;
                xuhrwx0hg922.HFMOOd6dn = i11;
                xuhrwx0hg922.pCMOplmOO = fArr5;
                GLRender_iAknp.ul9uLJUM(jSgGb72.whjgU, iArr2[UI_c11 == true ? 1 : 0]);
                GLRender_iAknp iaknp622 = jSgGb72.whjgU;
                int i3422 = iArr[UI_c11 == true ? 1 : 0];
                int i3522 = iArr[Ads_c10];
                int i3622 = iArr[2];
                int i3722 = iArr[3];
                iaknp622.getClass();
                GLES20.glViewport(i3422, i3522, i3622, i3722);
                GLRender_iAknp iaknp722 = jSgGb72.whjgU;
                if (glIsEnabled) {
                }
            } catch (Throwable th21) {
                th = th21;
            }
            iaknp5.getClass();
            GLES20.glViewport(i30, i31, i32, i33);
            if (glIsEnabled) {
            }
            jSgGb7.whjgU.getClass();
        } catch (Throwable th22) {
            th = th22;
            jSgGb73 = jSgGb7;
            i2 = i10;
            i3 = i11;
            fArr4 = fArr5;
            c5 = UI_c11;
            c2 = Ads_c10;
            c4 = c2;
            r27 = c5;
            c3 = c2;
            xuhRWx0Hg xuhrwx0hg422222222222 = jSgGb73.ezDzCv6;
            xuhrwx0hg422222222222.UgSSdblux = i2;
            xuhrwx0hg422222222222.HFMOOd6dn = i3;
            xuhrwx0hg422222222222.pCMOplmOO = fArr4;
            GLRender_iAknp.ul9uLJUM(jSgGb73.whjgU, iArr2[r27]);
            GLRender_iAknp iaknp322222222222 = jSgGb73.whjgU;
            int i2222222222222 = iArr[r27];
            int i2322222222222 = iArr[c3];
            int i2422222222222 = iArr[2];
            int i2522222222222 = iArr[3];
            iaknp322222222222.getClass();
            GLES20.glViewport(i2222222222222, i2322222222222, i2422222222222, i2522222222222);
            GLRender_iAknp iaknp422222222222 = jSgGb73.whjgU;
            if (glIsEnabled) {
            }
            if (c4 != 0) {
            }
            throw th;
        }
        dSuqhX2 = null;
        xuhRWx0Hg xuhrwx0hg52 = jSgGb73.ezDzCv6;
        xuhrwx0hg52.UgSSdblux = i14;
        xuhrwx0hg52.HFMOOd6dn = i15;
        if (!z2) {
        }
        if (f8UnRI8 < 0) {
        }
        if (u8KyugD == null) {
        }
        if (u8KyugD != null) {
        }
        i6 = 0;
        i7 = 0;
        Ads_i8 = 0;
        if (u8KyugD != null) {
        }
        UI_i9 = i6;
        Ads_c9 = 0;
        xuhRWx0Hg xuhrwx0hg82 = jSgGb73.ezDzCv6;
        xuhrwx0hg82.UgSSdblux = i16;
        xuhrwx0hg82.HFMOOd6dn = i17;
        if (list.isEmpty()) {
        }
        if (wDlSSn2 != null) {
        }
        if (ynjcihk5 != null) {
        }
        GLRender_iAknp.ul9uLJUM(jSgGb7.whjgU, iArr2[UI_c11 == true ? 1 : 0]);
        GLRender_iAknp iaknp52 = jSgGb7.whjgU;
        int i302 = iArr[UI_c11 == true ? 1 : 0];
        int i312 = iArr[Ads_c10];
        int i322 = iArr[2];
        int i332 = iArr[3];
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x02d7, code lost:
    
        if (r8 == null) goto L151;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int UwABhz(wrznDVW wrzndvw, m9fuUr m9fuur, long j, final float f, final float f2, float f3, float f4) {
        int i;
        int i2;
        int whjgU;
        Long l;
        ArrayList arrayList;
        String str;
        List list;
        Object obj;
        int i3;
        int i4;
        final bCrQ6rI8 bcrq6ri8;
        Object obj2;
        gUgBW1mY gugbw1my;
        DataModel_yluye yluyeVar;
        boolean Ads_z;
        aWBiY7R6 awbiy7r6;
        byte[] bArr;
        aWBiY7R6 awbiy7r62;
        float f5;
        int i5;
        final float f6 = f3;
        final float UI_f7 = f4;
        wrzndvw.getClass();
        m9fuur.getClass();
        if (wrzndvw.wZgCypW.isEmpty()) {
            return 0;
        }
        List<l7wYZH> LyrUgTu = this.ezDzCv6.LyrUgTu(wrzndvw, j);
        if (LyrUgTu != null && LyrUgTu.isEmpty()) {
            return 0;
        }
        Iterator it = LyrUgTu.iterator();
        while (it.hasNext()) {
            if (((l7wYZH) it.next()).ezDzCv6()) {
                boolean z2 = this.ezDzCv6.ABtCvv;
                String str2 = wrzndvw.f6rOkeW;
                if (z2) {
                    str2 = v9PYFr2V.AAWjF6fH(str2, "#pre");
                }
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                BC2Y2x bC2Y2x = (bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null) != null ? new BC2Y2x(this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU, this.ezDzCv6.l844Z) : null;
                this.ezDzCv6.f6rOkeW.getClass();
                k2Ltq k2ltq = wrzndvw.ul9uLJUM instanceof uPkbNEF ? new k2Ltq(r7.f6rOkeW, r7.whjgU) : wrzndvw.f6rOkeW();
                BR5hKZl9 bR5hKZl92 = wrzndvw.ul9uLJUM;
                FLGIkr fLGIkr = bR5hKZl92 instanceof FLGIkr ? (FLGIkr) bR5hKZl92 : null;
                HashMap hashMap = new HashMap();
                if (!LyrUgTu.isEmpty()) {
                    for (l7wYZH l7wyzh : LyrUgTu) {
                        if (l7wyzh.pCMOplmOO != null && l7wyzh.ezDzCv6()) {
                            Long valueOf = fLGIkr != null ? Long.valueOf(this.ezDzCv6.rGxYDgGQl(wrzndvw, fLGIkr, j)) : null;
                            i = 0;
                            for (l7wYZH l7wyzh2 : LyrUgTu) {
                                EXaioM eXaioM = l7wyzh2.pCMOplmOO;
                                if (eXaioM == null || valueOf == null || !l7wyzh2.ezDzCv6()) {
                                    l = valueOf;
                                } else {
                                    gUgBW1mY gugbw1my2 = S2zNE.f6rOkeW;
                                    ePIJk3pl ul9uLJUM = S2zNE.ul9uLJUM(S2zNE.whjgU(wrzndvw.f6rOkeW, l7wyzh2.f6rOkeW), eXaioM.whjgU);
                                    if (ul9uLJUM != null && (whjgU = ul9uLJUM.whjgU(valueOf.longValue())) >= 0) {
                                        l = valueOf;
                                        hashMap.put(l7wyzh2.f6rOkeW, new DataModel_yluye(ul9uLJUM, Integer.valueOf(whjgU)));
                                        i = ((System.identityHashCode(ul9uLJUM) + (i * 31)) * 31) + whjgU;
                                    } else {
                                        l = valueOf;
                                    }
                                }
                                valueOf = l;
                            }
                            i2 = 31;
                            arrayList = new ArrayList();
                            for (Object obj3 : LyrUgTu) {
                                l7wYZH l7wyzh3 = (l7wYZH) obj3;
                                if (l7wyzh3.ezDzCv6() && (l7wyzh3.pCMOplmOO == null || hashMap.containsKey(l7wyzh3.f6rOkeW))) {
                                    arrayList.add(obj3);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                return 0;
                            }
                            l7wYZH l7wyzh4 = (l7wYZH) BVWVeKmIb.mGCpGuKJ(arrayList);
                            if ((l7wyzh4 != null ? l7wyzh4.pCMOplmOO : null) != null && f == TimelineKeyframeEngine.ezDzCv6 && f2 == TimelineKeyframeEngine.ezDzCv6 && f6 == k2ltq.whjgU() && UI_f7 == k2ltq.f6rOkeW() && Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.FEATHER) == TimelineKeyframeEngine.ezDzCv6 && Timeline_xc1.jFnKp(l7wyzh4, VYOb3qYYf.EXPANSION) == TimelineKeyframeEngine.ezDzCv6) {
                                DataModel_yluye yluyeVar2 = (DataModel_yluye) P70L5.EdgpIq(l7wyzh4.f6rOkeW, hashMap);
                                ePIJk3pl epijk3pl = (ePIJk3pl) yluyeVar2.ADIKda;
                                int intValue = ((Number) yluyeVar2.AAWjF6fH).intValue();
                                GLRender_OJUnVTXYQ oJUnVTXYQ = this.K9OlLG;
                                str2.getClass();
                                epijk3pl.getClass();
                                VYOb3qYYf vYOb3qYYf = VYOb3qYYf.OPACITY;
                                vYOb3qYYf.getClass();
                                Float f8 = (Float) l7wyzh4.HFMOOd6dn.get(vYOb3qYYf.getId());
                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f8 != null ? f8.floatValue() : vYOb3qYYf.f6rOkeW(), vYOb3qYYf.ul9uLJUM(), vYOb3qYYf.ezDzCv6()) / 100.0f;
                                int hashCode = Float.hashCode(j8bBm6Bc) + cJndfciT.yzolvGg((l7wyzh4.l844Z.hashCode() + (((System.identityHashCode(epijk3pl) * 31) + intValue) * 31)) * 31, i2, l7wyzh4.UgSSdblux);
                                HashMap hashMap2 = (HashMap) oJUnVTXYQ.yzolvGg;
                                Object obj4 = hashMap2.get(str2);
                                if (obj4 == null) {
                                    obj4 = new bCrQ6rI8();
                                    hashMap2.put(str2, obj4);
                                }
                                bCrQ6rI8 bcrq6ri82 = (bCrQ6rI8) obj4;
                                if (bcrq6ri82.ezDzCv6 != hashCode || (i5 = bcrq6ri82.ul9uLJUM) == 0) {
                                    byte[] f6rOkeW = epijk3pl.f6rOkeW(intValue, bcrq6ri82.pCMOplmOO);
                                    if (f6rOkeW == null) {
                                        awbiy7r62 = (aWBiY7R6) oJUnVTXYQ.LyrUgTu;
                                    } else {
                                        bcrq6ri82.pCMOplmOO = f6rOkeW;
                                        jKjpnh jkjpnh = l7wyzh4.l844Z;
                                        int i6 = jkjpnh == null ? -1 : XlJxtH.f6rOkeW[jkjpnh.ordinal()];
                                        float Ads_f9 = (i6 == 1 || i6 == 2 || i6 == 3) ? 1.0f : 0.0f;
                                        byte[] bArr2 = new byte[256];
                                        int i7 = 0;
                                        for (int Ads_i8 = 256; i7 < Ads_i8; Ads_i8 = 256) {
                                            float f10 = i7 / 255.0f;
                                            if (l7wyzh4.UgSSdblux) {
                                                f10 = 1.0f - f10;
                                            }
                                            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, 1.0f) * EffectDef_p54LN8d.j8bBm6Bc(f10, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                            jKjpnh jkjpnh2 = l7wyzh4.l844Z;
                                            jkjpnh2.getClass();
                                            switch (XlJxtH.f6rOkeW[jkjpnh2.ordinal()]) {
                                                case 1:
                                                    f5 = Ads_f9 - j8bBm6Bc2;
                                                    if (f5 < TimelineKeyframeEngine.ezDzCv6) {
                                                        f5 = 0.0f;
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                case 2:
                                                    f5 = Ads_f9 * j8bBm6Bc2;
                                                    break;
                                                case 3:
                                                    f5 = Math.min(Ads_f9, j8bBm6Bc2);
                                                    break;
                                                case 4:
                                                    f5 = Ads_f9;
                                                    break;
                                                case 5:
                                                    f5 = Ads_f9 + j8bBm6Bc2;
                                                    if (f5 > 1.0f) {
                                                        f5 = 1.0f;
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                case 6:
                                                    f5 = Math.max(Ads_f9, j8bBm6Bc2);
                                                    break;
                                                case 7:
                                                    f5 = Math.abs(Ads_f9 - j8bBm6Bc2);
                                                    break;
                                                default:
                                                    Analytics_hLre3N.ADIKda();
                                                    return 0;
                                            }
                                            bArr2[i7] = (byte) ((EffectDef_p54LN8d.j8bBm6Bc(f5, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f) + 0.5f);
                                            i7++;
                                        }
                                        byte[] bArr3 = bcrq6ri82.ADIKda;
                                        if (bArr3 != null) {
                                            bArr = bArr3.length == f6rOkeW.length ? bArr3 : null;
                                        }
                                        bArr = new byte[f6rOkeW.length];
                                        bcrq6ri82.ADIKda = bArr;
                                        int length = f6rOkeW.length;
                                        for (int UI_i9 = 0; UI_i9 < length; UI_i9++) {
                                            bArr[UI_i9] = bArr2[f6rOkeW[UI_i9] & 255];
                                        }
                                        oJUnVTXYQ.AAWjF6fH(bcrq6ri82, new b8uCqkl(bArr, epijk3pl.f6rOkeW, epijk3pl.whjgU));
                                        bcrq6ri82.whjgU = hashCode;
                                        bcrq6ri82.ezDzCv6 = hashCode;
                                        bcrq6ri82.HFMOOd6dn = false;
                                        awbiy7r62 = new aWBiY7R6(bcrq6ri82.ul9uLJUM, true, false);
                                    }
                                } else {
                                    awbiy7r62 = new aWBiY7R6(i5, true, false);
                                }
                                if (!awbiy7r62.ezDzCv6) {
                                    return awbiy7r62.f6rOkeW;
                                }
                            } else {
                                Float f11 = this.ezDzCv6.hnbcH;
                                float floatValue = f11 != null ? f11.floatValue() : eqTAAq9U7(this.ezDzCv6.f6rOkeW);
                                float QsFrG = bC2Y2x != null ? 1.0f : Graphics_yhKfRoIU.QsFrG(m9fuur, k2ltq.whjgU(), k2ltq.f6rOkeW(), wrzndvw.ETXmI, this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU, this.ezDzCv6.whjgU);
                                float NypfFTf = EffectDef_b22.NypfFTf(floatValue, QsFrG, f6, UI_f7);
                                try {
                                    if (this.AAWjF6fH.wG8XtF) {
                                        float f12 = this.ezDzCv6.NypfFTf;
                                        if (f12 > 1.0f) {
                                            float NypfFTf2 = EffectDef_b22.NypfFTf(floatValue * f12, QsFrG, f6, UI_f7);
                                            int ceil = (int) Math.ceil(f6);
                                            int ceil2 = (int) Math.ceil(UI_f7);
                                            int YjE2wtb2 = this.UgSSdblux.YjE2wtb2();
                                            if (ceil <= 0 || ceil2 <= 0) {
                                                str = str2;
                                                list = LyrUgTu;
                                                NypfFTf = Math.max(NypfFTf, NypfFTf2);
                                            } else {
                                                float min = Math.min(4096, YjE2wtb2);
                                                str = str2;
                                                list = LyrUgTu;
                                                float min2 = Math.min(min / ceil, Math.min(min / ceil2, (float) Math.sqrt(4000000.0d / (ceil2 * ceil))));
                                                if (Math.abs(NypfFTf2) <= Float.MAX_VALUE && !Float.isNaN(min2)) {
                                                    NypfFTf = Math.max(NypfFTf, Math.min(NypfFTf2, min2));
                                                }
                                            }
                                            HashMap hashMap3 = new HashMap(hashMap);
                                            final GLRender_OJUnVTXYQ oJUnVTXYQ2 = this.K9OlLG;
                                            final GLRender_D8woYK d8woYK = new GLRender_D8woYK(hashMap3, 1);
                                            final float whjgU2 = k2ltq.whjgU();
                                            final float f6rOkeW2 = k2ltq.f6rOkeW();
                                            str.getClass();
                                            final DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                                            int hashCode2 = list.hashCode();
                                            xfipftt.ADIKda = hashCode2;
                                            int hashCode3 = Float.hashCode(f) + (hashCode2 * 31);
                                            xfipftt.ADIKda = hashCode3;
                                            int hashCode4 = Float.hashCode(f2) + (hashCode3 * 31);
                                            xfipftt.ADIKda = hashCode4;
                                            int hashCode5 = Float.hashCode(f6) + (hashCode4 * 31);
                                            xfipftt.ADIKda = hashCode5;
                                            xfipftt.ADIKda = x81uH1X.u7AVZt5(lwH0w.whjgU(UI_f7, hashCode5 * 31, 31), (int) (1000.0f * NypfFTf), 31, i);
                                            HashMap hashMap4 = (HashMap) oJUnVTXYQ2.yzolvGg;
                                            String str3 = str;
                                            obj = hashMap4.get(str3);
                                            if (obj == null) {
                                                obj = new bCrQ6rI8();
                                                hashMap4.put(str3, obj);
                                            }
                                            bCrQ6rI8 bcrq6ri83 = (bCrQ6rI8) obj;
                                            i3 = bcrq6ri83.whjgU;
                                            i4 = xfipftt.ADIKda;
                                            if (i3 == i4) {
                                                bcrq6ri83.whjgU = i4;
                                                final List list2 = list;
                                                final float f13 = NypfFTf;
                                                bcrq6ri8 = bcrq6ri83;
                                                obj2 = null;
                                                ((zwBsJ4Ra) oJUnVTXYQ2.AAWjF6fH).invoke(new Runnable() { // from class: zjPXT
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Object qTFpCLH;
                                                        GLRender_OJUnVTXYQ oJUnVTXYQ3 = GLRender_OJUnVTXYQ.this;
                                                        bCrQ6rI8 bcrq6ri84 = bcrq6ri8;
                                                        DataModel_xFIPftT xfipftt2 = xfipftt;
                                                        List list3 = list2;
                                                        float f14 = f;
                                                        float f15 = f2;
                                                        float f16 = f6;
                                                        float f17 = UI_f7;
                                                        float f18 = f13;
                                                        GLRender_D8woYK d8woYK2 = d8woYK;
                                                        float f19 = whjgU2;
                                                        float f20 = f6rOkeW2;
                                                        if (((Boolean) ((HPZQsUh) oJUnVTXYQ3.ETXmI).f6rOkeW()).booleanValue() || bcrq6ri84.whjgU != xfipftt2.ADIKda) {
                                                            return;
                                                        }
                                                        try {
                                                            qTFpCLH = EffectDef_b22.BeCsUfuE(list3, f14, f15, f16, f17, f18, d8woYK2, f19, f20);
                                                        } catch (Throwable th) {
                                                            qTFpCLH = new DataModel_QTFpCLH(th);
                                                        }
                                                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                            qTFpCLH = null;
                                                        }
                                                        v01 v01Var = bcrq6ri84.f6rOkeW;
                                                        DataModel_yluye yluyeVar3 = new DataModel_yluye((b8uCqkl) qTFpCLH, Integer.valueOf(xfipftt2.ADIKda));
                                                        gUgBW1mY gugbw1my3 = (gUgBW1mY) v01Var.AAWjF6fH;
                                                        gugbw1my3.DeqBrqJkz();
                                                        try {
                                                            v01Var.QVd7WzeM = yluyeVar3;
                                                            gugbw1my3.A05T2PMh();
                                                            ((HPZQsUh) oJUnVTXYQ3.QVd7WzeM).f6rOkeW();
                                                        } catch (Throwable th2) {
                                                            gugbw1my3.A05T2PMh();
                                                            throw th2;
                                                        }
                                                    }
                                                });
                                            } else {
                                                bcrq6ri8 = bcrq6ri83;
                                                obj2 = null;
                                            }
                                            v01 v01Var = bcrq6ri8.f6rOkeW;
                                            gugbw1my = (gUgBW1mY) v01Var.AAWjF6fH;
                                            gugbw1my.DeqBrqJkz();
                                            yluyeVar = (DataModel_yluye) v01Var.QVd7WzeM;
                                            v01Var.QVd7WzeM = obj2;
                                            if (yluyeVar != null) {
                                                b8uCqkl b8ucqkl = (b8uCqkl) yluyeVar.ADIKda;
                                                int intValue2 = ((Number) yluyeVar.AAWjF6fH).intValue();
                                                if (b8ucqkl == null) {
                                                    bcrq6ri8.HFMOOd6dn = true;
                                                } else {
                                                    bcrq6ri8.HFMOOd6dn = false;
                                                    oJUnVTXYQ2.AAWjF6fH(bcrq6ri8, b8ucqkl);
                                                }
                                                bcrq6ri8.ezDzCv6 = intValue2;
                                            }
                                            Ads_z = bcrq6ri8.ezDzCv6 != xfipftt.ADIKda;
                                            if (bcrq6ri8.HFMOOd6dn || !Ads_z) {
                                                int i10 = bcrq6ri8.ul9uLJUM;
                                                awbiy7r6 = i10 != 0 ? new aWBiY7R6(0, false, true) : new aWBiY7R6(i10, Ads_z, false);
                                            } else {
                                                awbiy7r6 = (aWBiY7R6) oJUnVTXYQ2.LyrUgTu;
                                            }
                                            if (!awbiy7r6.whjgU) {
                                                this.AAWjF6fH.jFnKp(wrzndvw, "mask");
                                            }
                                            if (!awbiy7r6.ezDzCv6) {
                                                return awbiy7r6.f6rOkeW;
                                            }
                                        }
                                    }
                                    yluyeVar = (DataModel_yluye) v01Var.QVd7WzeM;
                                    v01Var.QVd7WzeM = obj2;
                                    if (yluyeVar != null) {
                                    }
                                    if (bcrq6ri8.ezDzCv6 != xfipftt.ADIKda) {
                                    }
                                    if (bcrq6ri8.HFMOOd6dn) {
                                    }
                                    int i102 = bcrq6ri8.ul9uLJUM;
                                    if (i102 != 0) {
                                    }
                                    if (!awbiy7r6.whjgU) {
                                    }
                                    if (!awbiy7r6.ezDzCv6) {
                                    }
                                } finally {
                                    gugbw1my.A05T2PMh();
                                }
                                str = str2;
                                list = LyrUgTu;
                                HashMap hashMap32 = new HashMap(hashMap);
                                final GLRender_OJUnVTXYQ oJUnVTXYQ22 = this.K9OlLG;
                                final GLRender_D8woYK d8woYK2 = new GLRender_D8woYK(hashMap32, 1);
                                final float whjgU22 = k2ltq.whjgU();
                                final float f6rOkeW22 = k2ltq.f6rOkeW();
                                str.getClass();
                                final DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
                                int hashCode22 = list.hashCode();
                                xfipftt2.ADIKda = hashCode22;
                                int hashCode32 = Float.hashCode(f) + (hashCode22 * 31);
                                xfipftt2.ADIKda = hashCode32;
                                int hashCode42 = Float.hashCode(f2) + (hashCode32 * 31);
                                xfipftt2.ADIKda = hashCode42;
                                int hashCode52 = Float.hashCode(f6) + (hashCode42 * 31);
                                xfipftt2.ADIKda = hashCode52;
                                xfipftt2.ADIKda = x81uH1X.u7AVZt5(lwH0w.whjgU(UI_f7, hashCode52 * 31, 31), (int) (1000.0f * NypfFTf), 31, i);
                                HashMap hashMap42 = (HashMap) oJUnVTXYQ22.yzolvGg;
                                String str32 = str;
                                obj = hashMap42.get(str32);
                                if (obj == null) {
                                }
                                bCrQ6rI8 bcrq6ri832 = (bCrQ6rI8) obj;
                                i3 = bcrq6ri832.whjgU;
                                i4 = xfipftt2.ADIKda;
                                if (i3 == i4) {
                                }
                                v01 v01Var2 = bcrq6ri8.f6rOkeW;
                                gugbw1my = (gUgBW1mY) v01Var2.AAWjF6fH;
                                gugbw1my.DeqBrqJkz();
                            }
                            return -1;
                        }
                    }
                }
                i2 = 31;
                i = 0;
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                }
                if (!arrayList.isEmpty()) {
                }
            } else {
                f6 = f3;
                UI_f7 = f4;
            }
        }
        return 0;
    }

    public final void VIhQS3(wrznDVW wrzndvw, S3jQSesO s3jQSesO, List list, List list2, Map map, Map map2, long j, float f, qZUxm6b qzuxm6b, boolean Ads_z) {
        wrzndvw.getClass();
        list2.getClass();
        map.getClass();
        ((GLRender_qcMlACWN) this.ETXmI.ADIKda).LyrUgTu(wrzndvw, s3jQSesO, list, list2, map, map2, j, f, qzuxm6b, Ads_z);
    }

    public final int VlVBNV4cW(wrznDVW wrzndvw, int i, int i2) {
        Float valueOf;
        Float valueOf2;
        wrzndvw.getClass();
        int max = (4096 - Math.max(i, i2)) / 2;
        if (max < 0) {
            max = 0;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        dqe5KkZ dqe5kkz = bR5hKZl9 instanceof dqe5KkZ ? (dqe5KkZ) bR5hKZl9 : null;
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (dqe5kkz != null) {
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
                f = (f2 / 2.0f) + 1.0f;
            }
            int QsFrG = QsFrG() + ((int) Math.ceil(f));
            if (QsFrG <= max) {
                return QsFrG;
            }
        } else {
            if ((bR5hKZl9 instanceof I3SCFW ? (I3SCFW) bR5hKZl9 : null) != null) {
                int QsFrG2 = QsFrG() + ((int) Math.ceil(EffectDef_lpDEzQ097.wG8XtF(r2)));
                if (QsFrG2 <= max) {
                    return QsFrG2;
                }
            } else {
                yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                if (ynf4kkn == null) {
                    return 0;
                }
                boolean Ads_z = false;
                float f3 = 0.0f;
                for (Timeline_xsf5Ve8AE xsf5ve8ae : ynf4kkn.LyrUgTu) {
                    if (xsf5ve8ae.ul9uLJUM) {
                        float abs = Math.abs(xsf5ve8ae.wZgCypW);
                        float abs2 = Math.abs(xsf5ve8ae.K9OlLG);
                        Iterator it = xsf5ve8ae.lfEweIeJ.iterator();
                        if (it.hasNext()) {
                            float abs3 = Math.abs(((AXn6vn2N) it.next()).QVd7WzeM);
                            while (it.hasNext()) {
                                abs3 = Math.max(abs3, Math.abs(((AXn6vn2N) it.next()).QVd7WzeM));
                            }
                            valueOf = Float.valueOf(abs3);
                        } else {
                            valueOf = null;
                        }
                        float floatValue = valueOf != null ? valueOf.floatValue() : 0.0f;
                        Iterator it2 = xsf5ve8ae.j8bBm6Bc.iterator();
                        if (it2.hasNext()) {
                            float abs4 = Math.abs(((AXn6vn2N) it2.next()).QVd7WzeM);
                            while (it2.hasNext()) {
                                abs4 = Math.max(abs4, Math.abs(((AXn6vn2N) it2.next()).QVd7WzeM));
                            }
                            valueOf2 = Float.valueOf(abs4);
                        } else {
                            valueOf2 = null;
                        }
                        Ads_z = true;
                        f3 = Timeline_vOY1MgJ.IexGxNR(f3, abs, abs2, floatValue, valueOf2 != null ? valueOf2.floatValue() : 0.0f);
                    }
                }
                float udFZ2CUi = EffectDef_lr.udFZ2CUi(ynf4kkn, this.ezDzCv6.nRQYckxJL);
                int kYyJL6z = (int) (Ads_z ? x81uH1X.kYyJL6z(f3, 1.4f, 64.0f, udFZ2CUi) : (float) Math.ceil(udFZ2CUi));
                if (Graphics_k91.vnhhF08tq(wrzndvw, this.ezDzCv6.nRQYckxJL, ynf4kkn.K9OlLG != null ? Graphics_IEu2ot.yzolvGg.u7AVZt5(ynf4kkn) : null) > TimelineKeyframeEngine.ezDzCv6) {
                    int ceil = (int) Math.ceil(r12 + kYyJL6z);
                    if (max < 0) {
                        max = 0;
                    }
                    return EffectDef_p54LN8d.Nz1TwXGk(ceil, 0, max);
                }
                if (kYyJL6z <= max) {
                    return kYyJL6z;
                }
            }
        }
        return max;
    }

    public final void VqSO4Lt(int i) {
        ((GLRender_qcMlACWN) this.ETXmI.ADIKda).ezDzCv6(1.0f, i);
    }

    public final Integer VyNX2(float[] fArr, List list, int i) {
        xuhRWx0Hg xuhrwx0hg = this.HFMOOd6dn.whjgU;
        fArr.getClass();
        if (list != null || i >= 0 || xuhrwx0hg.Nz1TwXGk > 0) {
            return null;
        }
        return Integer.valueOf((Arrays.hashCode(fArr) * 31) + xuhrwx0hg.w1oFEcp8);
    }

    public final z47OdpLL4 WfEYtijf(bGT0H10G bgt0h10g, List list, Map map) {
        float f;
        Object obj;
        z47OdpLL4 z47odpll4 = null;
        r0 = null;
        Float f2 = null;
        z47odpll4 = null;
        if (bgt0h10g != null && this.ezDzCv6.M2b6zB == null) {
            float f3 = this.ezDzCv6.f6rOkeW.whjgU;
            String str = bgt0h10g.whjgU;
            if (str != null) {
                Iterator it = list.iterator();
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
                if (wrzndvw != null) {
                    BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                    uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                    m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                    if (m9fuur == null) {
                        m9fuur = wrzndvw.l844Z;
                    }
                    xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
                    ixiNe ixine = xuhrwx0hg.whjgU;
                    int i = xuhrwx0hg.f6rOkeW.f6rOkeW;
                    f2 = EffectDef_IbZHUkiv.IexGxNR(wrzndvw, m9fuur, ixine, this.ezDzCv6.f6rOkeW.whjgU, upkbnef != null ? this.UgSSdblux.rDKpR1(wrzndvw, upkbnef.f6rOkeW) : null);
                }
            }
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f2 != null ? f2.floatValue() : EffectDef_p54LN8d.j8bBm6Bc(((f3 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) + bgt0h10g.ezDzCv6, 1.0f, 100000.0f), 1.0f, 100000.0f);
            float f4 = this.ezDzCv6.whjgU.HFMOOd6dn;
            String str2 = hcXHY.f6rOkeW;
            int i2 = bgt0h10g.l844Z;
            if (i2 <= 0) {
                f = 0.0f;
            } else {
                int i3 = i2 + 2;
                if (i3 > 16) {
                    i3 = 16;
                }
                f = i3;
            }
            z47odpll4 = new z47OdpLL4(bgt0h10g, j8bBm6Bc, f4, new BC2Y2x(f, (float) ((bgt0h10g.UgSSdblux / 180.0d) * 3.141592653589793d), EffectDef_p54LN8d.j8bBm6Bc(bgt0h10g.HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(bgt0h10g.pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, 1.0f)));
        }
        return z47odpll4;
    }

    public final boolean Wfzx5PyIL(wrznDVW wrzndvw, Map map, Map map2) {
        return xuhRWx0Hg.HFMOOd6dn(wrzndvw, map, map2);
    }

    public final float[] XONlhL95(xIoW1C xiow1c) {
        return this.ezDzCv6.v1apS(xiow1c);
    }

    public final ixiNe YOD5Gbn6z(List list, Map map, long j, long j2, Map map2) {
        map2.getClass();
        if (!Timeline_vOY1MgJ.LyrUgTu(list)) {
            return null;
        }
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        if (xuhrwx0hg.w1oFEcp8 == 0) {
            return xuhrwx0hg.ul9uLJUM(list, map, j, j2, map2);
        }
        return null;
    }

    public final V0kqJS ZcicS(wrznDVW wrzndvw, List list, float[] fArr, Map map, float[] fArr2, List list2, long j, Map map2) {
        Float vMWSEP5G;
        wrzndvw.getClass();
        fArr.getClass();
        map.getClass();
        fArr2.getClass();
        list2.getClass();
        if (!l2o9aG.ul9uLJUM(list) || (vMWSEP5G = vgE25n5N.vMWSEP5G(22, fArr)) == null) {
            return null;
        }
        float floatValue = vMWSEP5G.floatValue();
        Float vMWSEP5G2 = vgE25n5N.vMWSEP5G(23, fArr);
        if (vMWSEP5G2 == null) {
            return null;
        }
        float floatValue2 = vMWSEP5G2.floatValue();
        if (floatValue <= TimelineKeyframeEngine.ezDzCv6 || floatValue2 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        return new V0kqJS(wrzndvw, floatValue, floatValue2, floatValue / 2.0f, floatValue2 / 2.0f, TimelineKeyframeEngine.ezDzCv6, fArr2, map, list2, j, false, map2);
    }

    public final int bZnQgG() {
        return this.ezDzCv6.JDp16;
    }

    public final float[] efpUr() {
        float f = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float f2 = this.ezDzCv6.f6rOkeW.whjgU;
        float[] fArr = new float[16];
        fArr[0] = 2.0f / f;
        fArr[5] = (-2.0f) / f2;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
        return fArr;
    }

    public final float eqTAAq9U7(xIoW1C xiow1c) {
        xiow1c.getClass();
        float rj2oTU = rj2oTU(xiow1c);
        int min = Math.min(xiow1c.f6rOkeW, xiow1c.whjgU);
        if (min < 1) {
            min = 1;
        }
        return EffectDef_p54LN8d.j8bBm6Bc(rj2oTU / min, 0.05f, 1.0f);
    }

    public final boolean f14kZkD(List list) {
        return xuhRWx0Hg.VqSO4Lt(list);
    }

    public final int f8UnRI8(int i, List list, int i2) {
        kcU0z kcu0z;
        int size;
        GLRender_co48WC co48wc = this.HFMOOd6dn;
        if (!co48wc.ADIKda.isEmpty() && (kcu0z = co48wc.whjgU.j8bBm6Bc) != null && kcu0z.l844Z != null) {
            List list2 = OGAqC.f6rOkeW;
            if (!co48wc.HFMOOd6dn.whjgU("posterize_time") && list.size() - 1 >= 0) {
                do {
                    int i3 = size;
                    size = i3 - 1;
                    Xke4AdRM xke4AdRM = (Xke4AdRM) list.get(i3);
                    if (EffectDef_kpF3wsvz.efpUr(xke4AdRM.f6rOkeW, "posterize_time")) {
                        Float f = (Float) xke4AdRM.whjgU.get("frameRate");
                        float floatValue = f != null ? f.floatValue() : 24.0f;
                        long UgSSdblux = OGAqC.UgSSdblux(kcu0z.f6rOkeW, kcu0z.whjgU, floatValue, co48wc.whjgU.f6rOkeW.ezDzCv6);
                        long j = kcu0z.f6rOkeW;
                        if (UgSSdblux != j && co48wc.pCMOplmOO(GLRender_co48WC.AAWjF6fH(kcu0z, i3, OGAqC.ezDzCv6(j, kcu0z.whjgU, floatValue, co48wc.whjgU.f6rOkeW.ezDzCv6), i, i2)) != 0) {
                            return i3;
                        }
                    }
                } while (size >= 0);
            }
        }
        return -1;
    }

    public final float[] fOimT(List list, final Map map, final List list2, final Map map2, final Map map3, final float[] fArr, final boolean Ads_z) {
        final float f = this.ezDzCv6.f6rOkeW.f6rOkeW;
        final float f2 = this.ezDzCv6.f6rOkeW.whjgU;
        final float[] fArr2 = new float[4];
        return EffectDef_q6Jrxn.wG8XtF(list, new xj3g72Mus(this, map3, 2), new dLG4I() { // from class: baRkBi
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                float[] LjzdkTaiR;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                boolean z2 = Ads_z;
                GLRender_JSgGb7 jSgGb7 = this;
                List list3 = list2;
                Map map4 = map2;
                Map map5 = map3;
                Map map6 = map;
                float f3 = f;
                float f4 = f2;
                float[] fArr3 = fArr;
                float[] fArr4 = fArr2;
                if (z2 || !jSgGb7.SVzd8(wrzndvw, list3, map4, map5)) {
                    return GLRender_JSgGb7.rhcemTaC(map6, jSgGb7, f3, f4, list3, map4, map5, fArr3, fArr4, wrzndvw, z2);
                }
                float[] rhcemTaC = GLRender_JSgGb7.rhcemTaC(map6, jSgGb7, f3, f4, list3, map4, map5, fArr3, fArr4, wrzndvw, true);
                if (rhcemTaC == null || (LjzdkTaiR = EffectDef_AzTh91e.LjzdkTaiR(f3, f4, rhcemTaC)) == null) {
                    return null;
                }
                float f5 = LjzdkTaiR[0];
                float f6 = LjzdkTaiR[1];
                return new float[]{((-f3) / 2.0f) + f5, ((-f4) / 2.0f) + f6, (f3 / 2.0f) + f5, (f4 / 2.0f) + f6};
            }
        });
    }

    public final int gXH4ys8L(wrznDVW wrzndvw, S3jQSesO s3jQSesO, long j, List list, Map map, Map map2) {
        wrzndvw.getClass();
        list.getClass();
        map.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.ETXmI.ADIKda;
        int hashCode = Arrays.hashCode(qcmlacwn.tGbU5au(wrzndvw, j, list, map, map2)) + (s3jQSesO.hashCode() * 31);
        if (!s3jQSesO.l844Z.f6rOkeW) {
            return hashCode;
        }
        int i = hashCode * 31;
        RBMrQ CaRhJh1 = qcmlacwn.CaRhJh1(j, false);
        return i + (CaRhJh1 != null ? ((Number) CaRhJh1.ETXmI.getValue()).intValue() : 0);
    }

    public final float[] hRCPsn(float[] fArr, float[] fArr2) {
        int i = 0;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = 1.0f;
        float f6 = 1.0f - f4;
        float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
        float[] fArr3 = {f, f6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        float[] fArr4 = {f3, f6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        float f8 = 1.0f - f2;
        float[][] fArr5 = {fArr3, fArr4, new float[]{f, f8, TimelineKeyframeEngine.ezDzCv6, 1.0f}, new float[]{f3, f8, TimelineKeyframeEngine.ezDzCv6, 1.0f}};
        float[] fArr6 = new float[4];
        float[][] fArr7 = new float[4][];
        for (int i2 = 0; i2 < 4; i2++) {
            fArr7[i2] = new float[2];
        }
        float Ads_f9 = -3.4028235E38f;
        int i3 = 0;
        float f10 = Float.MAX_VALUE;
        float f11 = Float.MAX_VALUE;
        int i4 = 0;
        float f12 = -3.4028235E38f;
        while (i4 < 4) {
            float[] fArr8 = fArr5[i4];
            int i5 = i3 + 1;
            fArr2.getClass();
            fArr8.getClass();
            float[] fArr9 = fArr6;
            Matrix.multiplyMV(fArr9, 0, fArr2, 0, fArr8, 0);
            float f13 = fArr9[3];
            if (f13 == UI_f7) {
                f13 = f5;
            }
            float ezDzCv6 = H6OWkXZ5h.ezDzCv6(fArr9[i], f13, 0.5f, 0.5f);
            int i6 = i;
            float ezDzCv62 = H6OWkXZ5h.ezDzCv6(fArr9[1], f13, 0.5f, 0.5f);
            float[] fArr10 = fArr7[i3];
            fArr10[i6] = ezDzCv6;
            fArr10[1] = ezDzCv62;
            if (ezDzCv6 < f10) {
                f10 = ezDzCv6;
            }
            if (ezDzCv6 > Ads_f9) {
                Ads_f9 = ezDzCv6;
            }
            if (ezDzCv62 < f11) {
                f11 = ezDzCv62;
            }
            if (ezDzCv62 > f12) {
                f12 = ezDzCv62;
            }
            i4++;
            fArr6 = fArr9;
            i = i6;
            i3 = i5;
            f5 = 1.0f;
            UI_f7 = TimelineKeyframeEngine.ezDzCv6;
        }
        int i7 = i;
        float[] fArr11 = new float[24];
        Float vMWSEP5G = vgE25n5N.vMWSEP5G(22, fArr);
        fArr11[22] = vMWSEP5G != null ? vMWSEP5G.floatValue() : this.ezDzCv6.f6rOkeW.f6rOkeW * (f3 - f);
        Float vMWSEP5G2 = vgE25n5N.vMWSEP5G(23, fArr);
        fArr11[23] = vMWSEP5G2 != null ? vMWSEP5G2.floatValue() : this.ezDzCv6.f6rOkeW.whjgU * (f4 - f2);
        fArr11[i7] = f10;
        fArr11[1] = f11;
        fArr11[2] = Ads_f9;
        fArr11[3] = f12;
        vgE25n5N.A05T2PMh(EffectDef_kkE67MZZm.efpUr(fArr7[i7], fArr7[1], fArr7[2], fArr7[3]), fArr11, 4, i7, 9);
        vgE25n5N.A05T2PMh(EffectDef_kkE67MZZm.rGxYDgGQl(fArr7[i7], fArr7[1], fArr7[2], fArr7[3]), fArr11, 13, i7, 9);
        return fArr11;
    }

    public final float[] i7GiwZz(wrznDVW wrzndvw, long j) {
        wrzndvw.getClass();
        Voy7nJ yAWRFT8N = yAWRFT8N(wrzndvw, j);
        if (yAWRFT8N != null) {
            return yAWRFT8N.ul9uLJUM;
        }
        return null;
    }

    public final boolean iOwM6EM(S3jQSesO s3jQSesO) {
        return s3jQSesO.whjgU.f6rOkeW || s3jQSesO.ul9uLJUM.f6rOkeW || s3jQSesO.l844Z.f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x040c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0319  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j8bBm6Bc(wrznDVW wrzndvw, yNf4kkN ynf4kkn, Map map, long j, float[] fArr, DataModel_yluye yluyeVar, boolean Ads_z, List list, DataModel_yluye yluyeVar2) {
        ixiNe ixine;
        xuhRWx0Hg xuhrwx0hg;
        int i;
        wrznDVW wrzndvw2;
        ixiNe ixine2;
        float f;
        int[] iArr;
        float f2;
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        yNf4kkN ynf4kkn2;
        float[] fArr2;
        List list2;
        HashMap hashMap;
        long j3;
        DataModel_yluye yluyeVar3;
        GLRender_JSgGb7 jSgGb7;
        ynJCihk5 mGCpGuKJ;
        ynJCihk5 ynjcihk5;
        int i6;
        int i7;
        int Ads_i8;
        boolean z2;
        xuhRWx0Hg xuhrwx0hg2;
        int UI_i9;
        ixiNe ixine3;
        ixiNe ixine4;
        int i10;
        float ChGta;
        float ChGta2;
        long j4 = j;
        DataModel_yluye yluyeVar4 = yluyeVar2;
        GLRender_QLRQuka qLRQuka = this.pCMOplmOO;
        wrzndvw.getClass();
        ynf4kkn.getClass();
        map.getClass();
        fArr.getClass();
        int[] iArr2 = new int[4];
        qLRQuka.whjgU.getClass();
        GLES20.glGetIntegerv(2978, iArr2, 0);
        int i11 = iArr2[2];
        int i12 = iArr2[3];
        GLRender_DoSOwRon doSOwRon = qLRQuka.ul9uLJUM.UgSSdblux;
        float f3 = ((qLRQuka.ezDzCv6.qLct9R1Ik / 360.0f) * r7.v1apS) / 2.0f;
        if (i11 <= 0 || i12 <= 0 || doSOwRon == null || f3 <= TimelineKeyframeEngine.ezDzCv6) {
            qLRQuka.ezDzCv6(wrzndvw, ynf4kkn, map, j, fArr, -1L, -1, list, Float.NaN, Float.NaN);
            return;
        }
        int[] iArr3 = new int[1];
        qLRQuka.whjgU.getClass();
        GLES20.glGetIntegerv(36006, iArr3, 0);
        qLRQuka.UgSSdblux.O6GpiiET(i11, i12);
        xuhRWx0Hg xuhrwx0hg3 = qLRQuka.ezDzCv6;
        if (xuhrwx0hg3.wG8XtF == 0 || xuhrwx0hg3.YjE2wtb2 == 0 || xuhrwx0hg3.wDcZsq == 0) {
            qLRQuka.ezDzCv6(wrzndvw, ynf4kkn, map, j, fArr, -1L, -1, list, Float.NaN, Float.NaN);
            return;
        }
        qLRQuka.whjgU.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        if (glIsEnabled) {
            qLRQuka.whjgU.getClass();
            GLES20.glDisable(3089);
        }
        qLRQuka.whjgU.getClass();
        int i13 = qLRQuka.pCMOplmOO.wG8XtF ? 12 : 5;
        float f4 = i13;
        float f5 = 1.0f / f4;
        xuhRWx0Hg xuhrwx0hg4 = qLRQuka.ezDzCv6;
        int i14 = xuhrwx0hg4.UgSSdblux;
        int i15 = xuhrwx0hg4.HFMOOd6dn;
        xuhrwx0hg4.UgSSdblux = i11;
        xuhrwx0hg4.HFMOOd6dn = i12;
        int i16 = i14;
        GLRender_iAknp.ul9uLJUM(qLRQuka.whjgU, xuhrwx0hg4.wG8XtF);
        float f6 = 0.5f / f4;
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        int i17 = 0;
        float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
        float f8 = TimelineKeyframeEngine.ezDzCv6;
        while (i17 < i13) {
            k2Ltq k2ltq = f6rOkeW;
            GLRender_DoSOwRon doSOwRon2 = doSOwRon;
            int i18 = i17;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((qLRQuka.ADIKda(i17, j4) + i17) / f4, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            m9fuUr wZgCypW = PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar.ADIKda, (m9fuUr) yluyeVar.AAWjF6fH, j8bBm6Bc);
            if (yluyeVar4 != null) {
                ixiNe ixine5 = ixiNe.ADIKda;
                ixine4 = EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar4.ADIKda, (ixiNe) yluyeVar4.AAWjF6fH, j8bBm6Bc);
            } else {
                ixine4 = null;
            }
            xuhrwx0hg = qLRQuka.ezDzCv6;
            if (ixine4 == null || ixine4.equals(xuhrwx0hg.whjgU)) {
                i10 = i15;
                int whjgU = (int) k2ltq.whjgU();
                int f6rOkeW2 = (int) k2ltq.f6rOkeW();
                float Ads_f9 = qLRQuka.ezDzCv6.NypfFTf;
                GLRender_JSgGb7 jSgGb72 = qLRQuka.ADIKda;
                if (jSgGb72 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("layerHost");
                    throw null;
                }
                ChGta = jSgGb72.ChGta(wrzndvw, wZgCypW, whjgU, f6rOkeW2, 0, Ads_f9);
            } else {
                ixine3 = xuhrwx0hg.whjgU;
                xuhrwx0hg.whjgU = ixine4;
                i10 = i15;
                try {
                    int whjgU2 = (int) k2ltq.whjgU();
                    int f6rOkeW3 = (int) k2ltq.f6rOkeW();
                    float f10 = qLRQuka.ezDzCv6.NypfFTf;
                    GLRender_JSgGb7 jSgGb73 = qLRQuka.ADIKda;
                    if (jSgGb73 == null) {
                        EffectDef_kpF3wsvz.IlzY9q("layerHost");
                        throw null;
                    }
                    ChGta = jSgGb73.ChGta(wrzndvw, wZgCypW, whjgU2, f6rOkeW3, 0, f10);
                } finally {
                }
            }
            UI_f7 = Math.max(UI_f7, ChGta);
            if (qLRQuka.pCMOplmOO.wG8XtF) {
                xuhrwx0hg = qLRQuka.ezDzCv6;
                if (xuhrwx0hg.NypfFTf <= 1.0f) {
                    continue;
                } else {
                    if (ixine4 == null || ixine4.equals(xuhrwx0hg.whjgU)) {
                        int whjgU3 = (int) k2ltq.whjgU();
                        int f6rOkeW4 = (int) k2ltq.f6rOkeW();
                        GLRender_JSgGb7 jSgGb74 = qLRQuka.ADIKda;
                        if (jSgGb74 == null) {
                            EffectDef_kpF3wsvz.IlzY9q("layerHost");
                            throw null;
                        }
                        ChGta2 = jSgGb74.ChGta(wrzndvw, wZgCypW, whjgU3, f6rOkeW4, 0, 1.0f);
                    } else {
                        ixine3 = xuhrwx0hg.whjgU;
                        xuhrwx0hg.whjgU = ixine4;
                        try {
                            int whjgU4 = (int) k2ltq.whjgU();
                            int f6rOkeW5 = (int) k2ltq.f6rOkeW();
                            GLRender_JSgGb7 jSgGb75 = qLRQuka.ADIKda;
                            if (jSgGb75 == null) {
                                EffectDef_kpF3wsvz.IlzY9q("layerHost");
                                throw null;
                            }
                            ChGta2 = jSgGb75.ChGta(wrzndvw, wZgCypW, whjgU4, f6rOkeW5, 0, 1.0f);
                        } finally {
                        }
                    }
                    f8 = Math.max(f8, ChGta2);
                }
            }
            i17 = i18 + 1;
            f6rOkeW = k2ltq;
            doSOwRon = doSOwRon2;
            i15 = i10;
        }
        GLRender_DoSOwRon doSOwRon3 = doSOwRon;
        int i19 = i15;
        int i20 = 0;
        while (i20 < i13) {
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc((qLRQuka.ADIKda(i20, j4) + i20) / f4, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            float f11 = f3;
            long round = Math.round(v9PYFr2V.wG8XtF(f3, 2.0f, j8bBm6Bc2, j4 - f3));
            if (round < 0) {
                round = 0;
            }
            m9fuUr wZgCypW2 = PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar.ADIKda, (m9fuUr) yluyeVar.AAWjF6fH, j8bBm6Bc2);
            HashMap hashMap2 = new HashMap(map);
            long j5 = round;
            hashMap2.put(wrzndvw.f6rOkeW, wZgCypW2);
            if (yluyeVar4 != null) {
                ixiNe ixine6 = ixiNe.ADIKda;
                ixine = EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar4.ADIKda, (ixiNe) yluyeVar4.AAWjF6fH, j8bBm6Bc2);
            } else {
                ixine = null;
            }
            GLRender_iAknp.wZgCypW(qLRQuka.whjgU, qLRQuka.ezDzCv6.wDcZsq);
            qLRQuka.whjgU.getClass();
            GLES20.glViewport(0, 0, i11, i12);
            qLRQuka.whjgU.getClass();
            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            qLRQuka.whjgU.getClass();
            GLES20.glClear(16384);
            qLRQuka.whjgU.getClass();
            GLES20.glBlendFunc(1, 771);
            xuhrwx0hg = qLRQuka.ezDzCv6;
            if (ixine == null) {
                i = i11;
                wrzndvw2 = wrzndvw;
                ixine2 = ixine;
                f = j8bBm6Bc2;
                iArr = iArr2;
                f2 = f11;
                j2 = j5;
                i2 = i19;
                i3 = i12;
                i4 = i16;
                i5 = i13;
                ynf4kkn2 = ynf4kkn;
                fArr2 = fArr;
                list2 = list;
                hashMap = hashMap2;
                j3 = j;
            } else if (ixine.equals(xuhrwx0hg.whjgU)) {
                i = i11;
                wrzndvw2 = wrzndvw;
                ynf4kkn2 = ynf4kkn;
                ixine2 = ixine;
                f = j8bBm6Bc2;
                iArr = iArr2;
                f2 = f11;
                j2 = j5;
                i2 = i19;
                fArr2 = fArr;
                i3 = i12;
                hashMap = hashMap2;
                i4 = i16;
                j3 = j;
                i5 = i13;
                list2 = list;
            } else {
                ixine3 = xuhrwx0hg.whjgU;
                xuhrwx0hg.whjgU = ixine;
                i = i11;
                ixine2 = ixine;
                f = j8bBm6Bc2;
                iArr = iArr2;
                f2 = f11;
                i2 = i19;
                i3 = i12;
                i4 = i16;
                i5 = i13;
                try {
                    qLRQuka.ezDzCv6(wrzndvw, ynf4kkn, hashMap2, j, fArr, j5, i20, list, UI_f7, f8);
                    float f12 = f - f6;
                    float f13 = f + f6;
                    DataModel_yluye yluyeVar5 = new DataModel_yluye(PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar.ADIKda, (m9fuUr) yluyeVar.AAWjF6fH, f12), PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar.ADIKda, (m9fuUr) yluyeVar.AAWjF6fH, f13));
                    if (yluyeVar2 == null) {
                        ixiNe ixine7 = ixiNe.ADIKda;
                        yluyeVar4 = yluyeVar2;
                        yluyeVar3 = new DataModel_yluye(EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar4.ADIKda, (ixiNe) yluyeVar4.AAWjF6fH, f12), EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar4.ADIKda, (ixiNe) yluyeVar4.AAWjF6fH, f13));
                    } else {
                        yluyeVar4 = yluyeVar2;
                        yluyeVar3 = null;
                    }
                    xuhrwx0hg = qLRQuka.ezDzCv6;
                    if (ixine2 != null) {
                        ixiNe ixine8 = ixine2;
                        if (!ixine8.equals(xuhrwx0hg.whjgU)) {
                            ixine3 = xuhrwx0hg.whjgU;
                            xuhrwx0hg.whjgU = ixine8;
                            try {
                                GLRender_JSgGb7 jSgGb76 = qLRQuka.ADIKda;
                                if (jSgGb76 == null) {
                                    EffectDef_kpF3wsvz.IlzY9q("layerHost");
                                    throw null;
                                }
                                mGCpGuKJ = jSgGb76.mGCpGuKJ(wrzndvw, yluyeVar5, wZgCypW2, fArr, yluyeVar3, null);
                                ynjcihk5 = mGCpGuKJ;
                                if (ynjcihk5 != null || (UI_i9 = (xuhrwx0hg2 = qLRQuka.ezDzCv6).JDp16) == 0) {
                                    i6 = i;
                                    i7 = i3;
                                    Ads_i8 = qLRQuka.ezDzCv6.wDcZsq;
                                } else {
                                    int DataModel_i21 = i;
                                    int i22 = i3;
                                    Ads_i8 = qLRQuka.UgSSdblux.nRQYckxJL(xuhrwx0hg2.wDcZsq, DataModel_i21, i22, ynjcihk5, UI_i9);
                                    i6 = DataModel_i21;
                                    i7 = i22;
                                }
                                int i23 = Ads_i8;
                                GLRender_iAknp.wZgCypW(qLRQuka.whjgU, qLRQuka.ezDzCv6.YjE2wtb2);
                                qLRQuka.whjgU.getClass();
                                GLES20.glViewport(0, 0, i6, i7);
                                if (i20 != 0) {
                                    qLRQuka.whjgU.getClass();
                                    z2 = false;
                                    GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                                    qLRQuka.whjgU.getClass();
                                    GLES20.glClear(16384);
                                } else {
                                    z2 = false;
                                }
                                qLRQuka.whjgU.getClass();
                                GLES20.glBlendFunc(1, 1);
                                GLRender_QLRQuka.whjgU(qLRQuka, doSOwRon3, i23, qLRQuka.ezDzCv6.nccOKIk2y, qLRQuka.l844Z.AAWjF6fH, f5, yd76zTXPk.whjgU, null, 384);
                                i20++;
                                i11 = i6;
                                i12 = i7;
                                f3 = f2;
                                i13 = i5;
                                iArr2 = iArr;
                                i16 = i4;
                                i19 = i2;
                                j4 = j;
                            } finally {
                            }
                        }
                    }
                    jSgGb7 = qLRQuka.ADIKda;
                    if (jSgGb7 != null) {
                        EffectDef_kpF3wsvz.IlzY9q("layerHost");
                        throw null;
                    }
                    mGCpGuKJ = jSgGb7.mGCpGuKJ(wrzndvw, yluyeVar5, wZgCypW2, fArr, yluyeVar3, null);
                    ynjcihk5 = mGCpGuKJ;
                    if (ynjcihk5 != null) {
                    }
                    i6 = i;
                    i7 = i3;
                    Ads_i8 = qLRQuka.ezDzCv6.wDcZsq;
                    int i232 = Ads_i8;
                    GLRender_iAknp.wZgCypW(qLRQuka.whjgU, qLRQuka.ezDzCv6.YjE2wtb2);
                    qLRQuka.whjgU.getClass();
                    GLES20.glViewport(0, 0, i6, i7);
                    if (i20 != 0) {
                    }
                    qLRQuka.whjgU.getClass();
                    GLES20.glBlendFunc(1, 1);
                    GLRender_QLRQuka.whjgU(qLRQuka, doSOwRon3, i232, qLRQuka.ezDzCv6.nccOKIk2y, qLRQuka.l844Z.AAWjF6fH, f5, yd76zTXPk.whjgU, null, 384);
                    i20++;
                    i11 = i6;
                    i12 = i7;
                    f3 = f2;
                    i13 = i5;
                    iArr2 = iArr;
                    i16 = i4;
                    i19 = i2;
                    j4 = j;
                } finally {
                }
            }
            qLRQuka.ezDzCv6(wrzndvw2, ynf4kkn2, hashMap, j3, fArr2, j2, i20, list2, UI_f7, f8);
            float f122 = f - f6;
            float f132 = f + f6;
            DataModel_yluye yluyeVar52 = new DataModel_yluye(PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar.ADIKda, (m9fuUr) yluyeVar.AAWjF6fH, f122), PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar.ADIKda, (m9fuUr) yluyeVar.AAWjF6fH, f132));
            if (yluyeVar2 == null) {
            }
            xuhrwx0hg = qLRQuka.ezDzCv6;
            if (ixine2 != null) {
            }
            jSgGb7 = qLRQuka.ADIKda;
            if (jSgGb7 != null) {
            }
        }
        int[] iArr4 = iArr2;
        qLRQuka.whjgU.getClass();
        GLES20.glBlendFunc(1, 771);
        xuhRWx0Hg xuhrwx0hg5 = qLRQuka.ezDzCv6;
        xuhrwx0hg5.UgSSdblux = i16;
        xuhrwx0hg5.HFMOOd6dn = i19;
        if (glIsEnabled) {
            qLRQuka.whjgU.getClass();
            GLES20.glEnable(3089);
        }
        GLRender_iAknp iaknp = qLRQuka.whjgU;
        if (!Ads_z) {
            iaknp.getClass();
            return;
        }
        GLRender_iAknp.ul9uLJUM(iaknp, iArr3[0]);
        GLRender_iAknp iaknp2 = qLRQuka.whjgU;
        int i24 = iArr4[0];
        int i25 = iArr4[1];
        int i26 = iArr4[2];
        int i27 = iArr4[3];
        iaknp2.getClass();
        GLES20.glViewport(i24, i25, i26, i27);
        qLRQuka.whjgU.getClass();
        xuhRWx0Hg xuhrwx0hg6 = qLRQuka.ezDzCv6;
        GLRender_QLRQuka.whjgU(qLRQuka, doSOwRon3, xuhrwx0hg6.YjE2wtb2, xuhrwx0hg6.nccOKIk2y, qLRQuka.l844Z.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 384);
    }

    public final boolean jaf6vzc1U(wrznDVW wrzndvw, long j) {
        wrzndvw.getClass();
        if (wrzndvw.wZgCypW.isEmpty()) {
            return false;
        }
        List LyrUgTu = this.ezDzCv6.LyrUgTu(wrzndvw, j);
        if (LyrUgTu != null && LyrUgTu.isEmpty()) {
            return false;
        }
        Iterator it = LyrUgTu.iterator();
        while (it.hasNext()) {
            if (((l7wYZH) it.next()).ezDzCv6()) {
                return true;
            }
        }
        return false;
    }

    public final void jdqpC(int i, int i2, int i3, int i4, String str) {
        GLRender_JSgGb7 jSgGb7;
        int i5;
        Object next;
        Integer num = (Integer) this.vnhhF08tq.put(str, Integer.valueOf(i));
        if (num == null || num.intValue() != i) {
            this.udFZ2CUi.put(str, Long.valueOf(this.v1apS));
            return;
        }
        if (this.AAWjF6fH.wG8XtF) {
            Long l = (Long) this.udFZ2CUi.get(str);
            long j = this.v1apS;
            if (l != null && l.longValue() == j) {
                return;
            }
        }
        KZP45 kzp45 = (KZP45) this.nxY6Wnl.get(str);
        if (kzp45 == null || kzp45.whjgU != i) {
            KZP45 kzp452 = (KZP45) this.nxY6Wnl.remove(str);
            if (kzp452 != null) {
                this.l844Z.whjgU(1, new int[]{kzp452.f6rOkeW});
            }
            while (this.nxY6Wnl.size() >= 4) {
                Set entrySet = this.nxY6Wnl.entrySet();
                entrySet.getClass();
                Iterator it = entrySet.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j2 = ((KZP45) ((Map.Entry) next).getValue()).ezDzCv6;
                        do {
                            Object next2 = it.next();
                            long j3 = ((KZP45) ((Map.Entry) next2).getValue()).ezDzCv6;
                            if (j2 > j3) {
                                next = next2;
                                j2 = j3;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry == null) {
                    break;
                }
                this.l844Z.whjgU(1, new int[]{((KZP45) entry.getValue()).f6rOkeW});
                this.nxY6Wnl.remove(entry.getKey());
            }
            int pCMOplmOO = this.l844Z.pCMOplmOO(i3, i4, null, "groupCache");
            if (pCMOplmOO == 0) {
                return;
            }
            GLRender_iAknp.wZgCypW(this.whjgU, pCMOplmOO);
            this.whjgU.getClass();
            GLES20.glViewport(0, 0, i3, i4);
            this.whjgU.getClass();
            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            this.whjgU.getClass();
            GLES20.glClear(16384);
            this.whjgU.getClass();
            GLES20.glDisable(3042);
            GLRender_DoSOwRon doSOwRon = this.ul9uLJUM.UgSSdblux;
            if (doSOwRon != null) {
                jSgGb7 = this;
                i5 = i2;
                lfEweIeJ(jSgGb7, doSOwRon, i5, this.ezDzCv6.nccOKIk2y, this.l844Z.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 384);
            } else {
                jSgGb7 = this;
                i5 = i2;
            }
            jSgGb7.whjgU.getClass();
            GLES20.glEnable(3042);
            GLRender_iAknp.wZgCypW(jSgGb7.whjgU, i5);
            HashMap hashMap = jSgGb7.nxY6Wnl;
            long j4 = jSgGb7.NypfFTf + 1;
            jSgGb7.NypfFTf = j4;
            hashMap.put(str, new KZP45(j4, pCMOplmOO, i));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0359, code lost:
    
        r0 = r4.whjgU;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Voy7nJ jtb1B(wrznDVW wrzndvw, long j, a1eFj a1efj) {
        sV0X9q sv0x9q;
        float[] fArr;
        float[] fArr2;
        int i;
        utsFAYc utsfayc;
        int i2;
        int[] iArr;
        if (a1efj != null && (sv0x9q = wrzndvw.rj2oTU) != null) {
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            if (bR5hKZl9 instanceof WqvhZ9) {
                fArr = new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU};
            } else {
                if (bR5hKZl9 instanceof bDB2c) {
                    bDB2c bdb2c = (bDB2c) bR5hKZl9;
                    fArr2 = new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, bdb2c.ezDzCv6, bdb2c.ul9uLJUM};
                } else if (bR5hKZl9 instanceof FLGIkr) {
                    FLGIkr fLGIkr = (FLGIkr) bR5hKZl9;
                    fArr2 = new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fLGIkr.ezDzCv6, fLGIkr.ul9uLJUM};
                } else {
                    if (xuhRWx0Hg.ADIKda(bR5hKZl9)) {
                        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
                        int eV98xC0 = eV98xC0(f6rOkeW.whjgU());
                        int eV98xC02 = eV98xC0(f6rOkeW.f6rOkeW());
                        if (eV98xC0 > 0 && eV98xC02 > 0) {
                            float VlVBNV4cW = VlVBNV4cW(wrzndvw, eV98xC0, eV98xC02);
                            float f = -VlVBNV4cW;
                            fArr = new float[]{f, f, eV98xC0 + VlVBNV4cW, eV98xC02 + VlVBNV4cW};
                        }
                    }
                    fArr = null;
                }
                fArr = fArr2;
            }
            if (fArr != null) {
                float f2 = fArr[0];
                float f3 = fArr[1];
                float f4 = fArr[2];
                float f5 = fArr[3];
                LinkedHashMap linkedHashMap = QThMi1U.whjgU;
                float min = Math.min(f2, f4);
                float max = Math.max(f2, f4);
                float min2 = Math.min(f3, f5);
                float max2 = Math.max(f3, f5);
                float f6 = sv0x9q.l844Z;
                float UI_f7 = sv0x9q.HFMOOd6dn;
                float min3 = Math.min(f6, UI_f7);
                float max3 = Math.max(f6, UI_f7);
                float f8 = sv0x9q.UgSSdblux;
                float Ads_f9 = sv0x9q.pCMOplmOO;
                float min4 = Math.min(f8, Ads_f9);
                float max4 = Math.max(f8, Ads_f9);
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(sv0x9q.whjgU, 1, 8);
                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(sv0x9q.ezDzCv6, 1, 8);
                int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk(32, 1, Token.CATCH);
                KK3UV kk3uv = new KK3UV(min, min2, max, max2, min3, min4, max3, max4, Nz1TwXGk, Nz1TwXGk2, Nz1TwXGk3);
                gUgBW1mY gugbw1my = QThMi1U.f6rOkeW;
                gugbw1my.DeqBrqJkz();
                try {
                    mHmUw81WV mhmuw81wv = (mHmUw81WV) linkedHashMap.remove(kk3uv);
                    if (mhmuw81wv != null) {
                        linkedHashMap.put(kk3uv, mhmuw81wv);
                        utsfayc = mhmuw81wv.f6rOkeW;
                        gugbw1my.A05T2PMh();
                        i = 0;
                    } else {
                        gugbw1my.A05T2PMh();
                        float f10 = max - min;
                        i = 0;
                        float f11 = max2 - min2;
                        int[] f6rOkeW2 = QThMi1U.f6rOkeW(f10, f11, 16);
                        int[] f6rOkeW3 = QThMi1U.f6rOkeW(max3 - min3, max4 - min4, Nz1TwXGk3);
                        int ceil = (int) Math.ceil(f6rOkeW3[0] / Nz1TwXGk);
                        int i3 = Nz1TwXGk * (ceil < 1 ? 1 : ceil);
                        int ceil2 = (int) Math.ceil(f6rOkeW3[1] / Nz1TwXGk2);
                        int i4 = ceil2 < 1 ? 1 : ceil2;
                        float[] whjgU = QThMi1U.whjgU(min, max, min3, max3, f6rOkeW2[0], i3);
                        float[] whjgU2 = QThMi1U.whjgU(min2, max2, min4, max4, f6rOkeW2[1], Nz1TwXGk2 * i4);
                        int length = whjgU.length;
                        int length2 = whjgU2.length;
                        float[] fArr3 = new float[length * 2 * length2];
                        for (int i5 = 0; i5 < length2; i5++) {
                            int i6 = 0;
                            while (true) {
                                float[] fArr4 = whjgU2;
                                if (i6 < length) {
                                    int ul9uLJUM = lwH0w.ul9uLJUM(i5, length, i6, 2);
                                    fArr3[ul9uLJUM] = whjgU[i6];
                                    fArr3[ul9uLJUM + 1] = fArr4[i5];
                                    i6++;
                                    whjgU2 = fArr4;
                                }
                            }
                        }
                        float[] fArr5 = whjgU2;
                        int i7 = length - 1;
                        int Ads_i8 = length2 - 1;
                        int UI_i9 = i7 * Ads_i8;
                        int[] iArr2 = new int[UI_i9 * 6];
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < Ads_i8) {
                            int i12 = i10;
                            for (int i13 = 0; i13 < i7; i13++) {
                                int i14 = (i12 * length) + i13;
                                int i15 = i14 + length;
                                int i16 = i15 + 1;
                                iArr2[i11] = i14;
                                iArr2[i11 + 1] = i14 + 1;
                                iArr2[i11 + 2] = i16;
                                iArr2[i11 + 3] = i14;
                                int i17 = i11 + 5;
                                iArr2[i11 + 4] = i16;
                                i11 += 6;
                                iArr2[i17] = i15;
                            }
                            i10 = i12 + 1;
                        }
                        int i18 = 0;
                        float f12 = Float.MAX_VALUE;
                        while (i18 < i7) {
                            int i19 = i18 + 1;
                            f12 = Math.min(f12, whjgU[i19] - whjgU[i18]);
                            i18 = i19;
                        }
                        int i20 = 0;
                        while (i20 < Ads_i8) {
                            int DataModel_i21 = i20 + 1;
                            f12 = Math.min(f12, fArr5[DataModel_i21] - fArr5[i20]);
                            i20 = DataModel_i21;
                        }
                        if (f12 <= TimelineKeyframeEngine.ezDzCv6 || Math.abs(f12) > Float.MAX_VALUE) {
                            f12 = 1.0f;
                        }
                        utsFAYc utsfayc2 = new utsFAYc(fArr3, iArr2, new int[UI_i9 * 2], 1, min, min2, f10, f11, f12);
                        gugbw1my.DeqBrqJkz();
                        try {
                            mHmUw81WV mhmuw81wv2 = (mHmUw81WV) linkedHashMap.get(kk3uv);
                            if (mhmuw81wv2 != null) {
                                utsfayc = mhmuw81wv2.f6rOkeW;
                                gugbw1my.A05T2PMh();
                            } else {
                                linkedHashMap.put(kk3uv, new mHmUw81WV(utsfayc2));
                                while (linkedHashMap.size() > 24) {
                                    Set keySet = linkedHashMap.keySet();
                                    keySet.getClass();
                                    linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                }
                                gugbw1my.A05T2PMh();
                                utsfayc = utsfayc2;
                            }
                        } finally {
                        }
                    }
                    igY21M igy21m = this.VqSO4Lt;
                    String str = wrzndvw.f6rOkeW;
                    float[] fArr6 = utsfayc.f6rOkeW;
                    str.getClass();
                    String str2 = str + "@" + j;
                    long f6rOkeW4 = a1efj.f6rOkeW();
                    int whjgU3 = utsfayc.whjgU() * 2;
                    LinkedHashMap linkedHashMap2 = igy21m.HFMOOd6dn;
                    LorlY lorlY = (LorlY) linkedHashMap2.remove(str2);
                    if (lorlY != null && lorlY.ezDzCv6 == utsfayc && lorlY.ul9uLJUM == utsfayc && lorlY.l844Z == 0 && lorlY.UgSSdblux == f6rOkeW4 && lorlY.f6rOkeW.length == whjgU3) {
                        linkedHashMap2.put(str2, lorlY);
                        i2 = i;
                    } else {
                        if (lorlY == null || lorlY.f6rOkeW.length != whjgU3) {
                            lorlY = new LorlY(utsfayc.whjgU());
                        }
                        float[] fArr7 = lorlY.f6rOkeW;
                        i2 = i;
                        vgE25n5N.A05T2PMh(fArr6, fArr7, i2, i2, Math.min(fArr6.length, fArr7.length));
                        int i22 = i2;
                        while (true) {
                            int i23 = i22 + 1;
                            if (i23 >= fArr7.length) {
                                break;
                            }
                            a1efj.whjgU(fArr7[i22], fArr7[i23], i22, fArr7);
                            i22 += 2;
                        }
                        EffectDef_ts0.udFZ2CUi(fArr7, lorlY.whjgU);
                        lorlY.ezDzCv6 = utsfayc;
                        lorlY.ul9uLJUM = utsfayc;
                        lorlY.l844Z = 0L;
                        lorlY.UgSSdblux = f6rOkeW4;
                        linkedHashMap2.put(str2, lorlY);
                        while (linkedHashMap2.size() > 256) {
                            Set keySet2 = linkedHashMap2.keySet();
                            keySet2.getClass();
                            linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(keySet2));
                        }
                    }
                    gugbw1my = QThMi1U.f6rOkeW;
                    gugbw1my.DeqBrqJkz();
                    try {
                        Iterator it = QThMi1U.whjgU.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                next.getClass();
                                mHmUw81WV mhmuw81wv3 = (mHmUw81WV) next;
                                if (mhmuw81wv3.f6rOkeW == utsfayc) {
                                    break;
                                }
                            } else {
                                gugbw1my.A05T2PMh();
                                int f6rOkeW5 = utsfayc.f6rOkeW();
                                int[] iArr3 = new int[f6rOkeW5];
                                while (i2 < f6rOkeW5) {
                                    iArr3[i2] = i2;
                                    i2++;
                                }
                                iArr = iArr3;
                            }
                        }
                        return new Voy7nJ(utsfayc, iArr, lorlY.f6rOkeW, lorlY.whjgU, iSrlW8ZYG.ADIKda);
                    } finally {
                    }
                } finally {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x02dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Analytics_xm kYyJL6z(long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        CHcog cHcog;
        Analytics_xm xmVar;
        HashSet hashSet;
        GLRender_JSgGb7 jSgGb7 = this;
        map2.getClass();
        map3.getClass();
        map4.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (pE6DD.UgSSdblux((wrznDVW) it.next())) {
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (EffectDef_s4NUsDJA4.ETXmI((wrznDVW) it2.next())) {
                                Graphics_LOUczobE lOUczobE = new Graphics_LOUczobE(new HashMap(), 29, jSgGb7.DVehOvVpO(list, map, map3));
                                Analytics_xm Je7HgT = Timeline_vOY1MgJ.Je7HgT(list, map, lOUczobE);
                                List<wrznDVW> list2 = (List) Je7HgT.AAWjF6fH;
                                list2.getClass();
                                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) jSgGb7.ETXmI.ADIKda;
                                int i = 2;
                                HashMap hashMap = new HashMap(list2.size() * 2);
                                for (wrznDVW wrzndvw : list2) {
                                    hashMap.put(wrzndvw.f6rOkeW, wrzndvw);
                                }
                                HashMap hashMap2 = new HashMap(list.size() * 2);
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    wrznDVW wrzndvw2 = (wrznDVW) it3.next();
                                    hashMap2.put(wrzndvw2.f6rOkeW, Boolean.valueOf(wrzndvw2.ETXmI));
                                }
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    wrznDVW wrzndvw3 = (wrznDVW) it4.next();
                                    if (EffectDef_s4NUsDJA4.ETXmI(wrzndvw3) && pE6DD.UgSSdblux(wrzndvw3)) {
                                        ArrayList arrayList = new ArrayList(i);
                                        wrznDVW wrzndvw4 = wrzndvw3;
                                        int i2 = 0;
                                        while (wrzndvw4 != null) {
                                            String str = wrzndvw4.f6rOkeW;
                                            int i3 = i2 + 1;
                                            if (i2 >= 32 || !pE6DD.UgSSdblux(wrzndvw4)) {
                                                break;
                                            }
                                            m9fuUr m9fuur = (m9fuUr) map.get(str);
                                            if (m9fuur == null) {
                                                m9fuur = wrzndvw4.l844Z;
                                            }
                                            Analytics_xm xmVar2 = Je7HgT;
                                            if (EffectDef_kpF3wsvz.efpUr(hashMap2.get(str), Boolean.FALSE) && wrzndvw4.ETXmI) {
                                                m9fuur.getClass();
                                                if (m9fuur.ADIKda != TimelineKeyframeEngine.ezDzCv6 || m9fuur.AAWjF6fH != TimelineKeyframeEngine.ezDzCv6 || m9fuur.QVd7WzeM != TimelineKeyframeEngine.ezDzCv6) {
                                                    m9fuur = m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255);
                                                }
                                            } else {
                                                m9fuur = m9fuur;
                                            }
                                            DataModel_yluye yluyeVar = (DataModel_yluye) lOUczobE.invoke(wrzndvw4);
                                            arrayList.add(Graphics_lc1.wZgCypW(m9fuur, ((Number) yluyeVar.ADIKda).floatValue(), ((Number) yluyeVar.AAWjF6fH).floatValue()));
                                            String str2 = wrzndvw4.AAWjF6fH;
                                            wrzndvw4 = (str2 == null || str2.equals(str)) ? null : (wrznDVW) hashMap.get(str2);
                                            i2 = i3;
                                            Je7HgT = xmVar2;
                                        }
                                        Analytics_xm xmVar3 = Je7HgT;
                                        g6 g6Var = qcmlacwn.ezDzCv6.Wfzx5PyIL;
                                        String str3 = wrzndvw3.f6rOkeW;
                                        float[] fArr = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
                                        int size = arrayList.size();
                                        int i4 = 0;
                                        while (i4 < size) {
                                            Object obj = arrayList.get(i4);
                                            i4++;
                                            float[] fArr2 = (float[]) obj;
                                            fArr2.getClass();
                                            Iterator it5 = it4;
                                            if (fArr2.length != 16 || fArr.length != 16) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return null;
                                            }
                                            float[] fArr3 = new float[16];
                                            int i5 = 0;
                                            while (true) {
                                                int i6 = 4;
                                                if (i5 < 4) {
                                                    int i7 = i5;
                                                    int Ads_i8 = 0;
                                                    while (Ads_i8 < i6) {
                                                        int UI_i9 = Ads_i8;
                                                        Graphics_LOUczobE lOUczobE2 = lOUczobE;
                                                        double d = 0.0d;
                                                        GLRender_qcMlACWN qcmlacwn2 = qcmlacwn;
                                                        int i10 = 0;
                                                        while (i10 < i6) {
                                                            d += fArr[(i7 * 4) + r27] * fArr2[(i10 * 4) + UI_i9];
                                                            i10++;
                                                            hashMap = hashMap;
                                                            i6 = 4;
                                                        }
                                                        fArr3[(i7 * 4) + UI_i9] = (float) d;
                                                        Ads_i8 = UI_i9 + 1;
                                                        qcmlacwn = qcmlacwn2;
                                                        lOUczobE = lOUczobE2;
                                                        i6 = 4;
                                                    }
                                                    i5 = i7 + 1;
                                                }
                                            }
                                            it4 = it5;
                                            fArr = fArr3;
                                        }
                                        Iterator it6 = it4;
                                        Graphics_LOUczobE lOUczobE3 = lOUczobE;
                                        GLRender_qcMlACWN qcmlacwn3 = qcmlacwn;
                                        HashMap hashMap3 = hashMap;
                                        g6Var.getClass();
                                        str3.getClass();
                                        HashMap hashMap4 = (HashMap) g6Var.AAWjF6fH;
                                        Object obj2 = hashMap4.get(str3);
                                        if (obj2 == null) {
                                            obj2 = new LinkedHashMap();
                                            hashMap4.put(str3, obj2);
                                        }
                                        LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
                                        linkedHashMap.put(Long.valueOf(j), fArr);
                                        while (linkedHashMap.size() > 64) {
                                            Iterator it7 = linkedHashMap.keySet().iterator();
                                            it7.next();
                                            Object next = it7.next();
                                            next.getClass();
                                            linkedHashMap.remove(Long.valueOf(((Number) next).longValue()));
                                        }
                                        it4 = it6;
                                        qcmlacwn = qcmlacwn3;
                                        hashMap = hashMap3;
                                        lOUczobE = lOUczobE3;
                                        Je7HgT = xmVar3;
                                        i = 2;
                                    }
                                }
                                cHcog = null;
                                xmVar = Je7HgT;
                                Analytics_xm xmVar4 = xmVar;
                                UI_vCrHxP vcrhxp = new UI_vCrHxP(jSgGb7, xmVar4, map3, map4, new xTCUf4aI(new Billing_d7QC5z58(list, 6, map4)));
                                z5lAflaR z5laflar = new z5lAflaR(map2, j, j2, 1);
                                Graphics_LOUczobE lOUczobE4 = new Graphics_LOUczobE(xmVar4, 28, map3);
                                List<wrznDVW> list3 = (List) xmVar4.AAWjF6fH;
                                hashSet = new HashSet();
                                for (wrznDVW wrzndvw5 : list3) {
                                    if (pE6DD.UgSSdblux(wrzndvw5) && ((Boolean) vcrhxp.invoke(wrzndvw5)).booleanValue()) {
                                        hashSet.add(wrzndvw5.f6rOkeW);
                                    }
                                }
                                if (!hashSet.isEmpty()) {
                                    return xmVar4;
                                }
                                HashMap hashMap5 = new HashMap();
                                for (wrznDVW wrzndvw6 : list3) {
                                    String str4 = wrzndvw6.AAWjF6fH;
                                    if (str4 != null) {
                                        Object obj3 = hashMap5.get(str4);
                                        if (obj3 == null) {
                                            obj3 = new ArrayList();
                                            hashMap5.put(str4, obj3);
                                        }
                                        ((ArrayList) obj3).add(wrzndvw6);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(list3.size());
                                HashMap hashMap6 = new HashMap((Map) xmVar4.QVd7WzeM);
                                HashSet hashSet2 = new HashSet();
                                for (wrznDVW wrzndvw7 : list3) {
                                    if (BVWVeKmIb.IlzY9q(hashSet, wrzndvw7.AAWjF6fH)) {
                                        hashSet = hashSet;
                                        hashMap5 = hashMap5;
                                        lOUczobE4 = lOUczobE4;
                                    } else {
                                        Timeline_vOY1MgJ.K9OlLG(hashSet2, hashSet, z5laflar, lOUczobE4, hashMap5, arrayList2, xmVar4, hashMap6, wrzndvw7, wrzndvw7.AAWjF6fH, 1.0f, 0);
                                    }
                                }
                                HashMap hashMap7 = hashMap5;
                                HashSet hashSet3 = hashSet;
                                int size2 = arrayList2.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    BR5hKZl9 bR5hKZl9 = ((wrznDVW) arrayList2.get(i11)).ul9uLJUM;
                                    CHcog cHcog2 = bR5hKZl9 instanceof CHcog ? (CHcog) bR5hKZl9 : cHcog;
                                    if (cHcog2 != null) {
                                        boolean Ads_z = cHcog2.f6rOkeW;
                                        List list4 = cHcog2.whjgU;
                                        if (!Ads_z && (list4 == null || !list4.isEmpty())) {
                                            Iterator it8 = list4.iterator();
                                            while (it8.hasNext()) {
                                                if (hashSet3.contains((String) it8.next())) {
                                                    arrayList2.set(i11, wrznDVW.whjgU((wrznDVW) arrayList2.get(i11), null, null, null, new CHcog(Timeline_vOY1MgJ.VqSO4Lt(hashSet3, hashMap7, list4, 0), Ads_z), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                                return new Analytics_xm(arrayList2, hashMap6);
                            }
                        }
                    }
                    cHcog = null;
                    xmVar = Timeline_vOY1MgJ.Je7HgT(list, map, jSgGb7.DVehOvVpO(list, map, map3));
                    Analytics_xm xmVar42 = xmVar;
                    UI_vCrHxP vcrhxp2 = new UI_vCrHxP(jSgGb7, xmVar42, map3, map4, new xTCUf4aI(new Billing_d7QC5z58(list, 6, map4)));
                    z5lAflaR z5laflar2 = new z5lAflaR(map2, j, j2, 1);
                    Graphics_LOUczobE lOUczobE42 = new Graphics_LOUczobE(xmVar42, 28, map3);
                    List<wrznDVW> list32 = (List) xmVar42.AAWjF6fH;
                    hashSet = new HashSet();
                    while (r5.hasNext()) {
                    }
                    if (!hashSet.isEmpty()) {
                    }
                } else {
                    jSgGb7 = this;
                }
            }
        }
        return new Analytics_xm(list, map);
    }

    public final ynJCihk5 kpJ6UDC(DataModel_yluye yluyeVar, m9fuUr m9fuur, DataModel_yluye yluyeVar2, boolean Ads_z, GLRender_lv1 lv1Var, HZG6iE9 hZG6iE9) {
        ixiNe ixine;
        ixiNe ixine2;
        float[][] CaRhJh1;
        float[][] CaRhJh12;
        float[][] CaRhJh13;
        m9fuur.getClass();
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        float[] fArr = (float[]) hZG6iE9.invoke(m9fuur, xuhrwx0hg.whjgU);
        Object obj = yluyeVar.ADIKda;
        if (yluyeVar2 == null || (ixine = (ixiNe) yluyeVar2.ADIKda) == null) {
            ixine = xuhrwx0hg.whjgU;
        }
        float[] fArr2 = (float[]) hZG6iE9.invoke(obj, ixine);
        Object obj2 = yluyeVar.AAWjF6fH;
        if (yluyeVar2 == null || (ixine2 = (ixiNe) yluyeVar2.AAWjF6fH) == null) {
            ixine2 = xuhrwx0hg.whjgU;
        }
        float[] fArr3 = (float[]) hZG6iE9.invoke(obj2, ixine2);
        fArr.getClass();
        fArr2.getClass();
        fArr3.getClass();
        float min = Math.min(EffectDef_mkhcLAB.rinpGNjq6(fArr), Math.min(EffectDef_mkhcLAB.rinpGNjq6(fArr2), EffectDef_mkhcLAB.rinpGNjq6(fArr3)));
        nYuGu4 nyugu4 = (min < 0.02f || (CaRhJh1 = EffectDef_mkhcLAB.CaRhJh1(min, fArr)) == null || (CaRhJh12 = EffectDef_mkhcLAB.CaRhJh1(min, fArr2)) == null || (CaRhJh13 = EffectDef_mkhcLAB.CaRhJh1(min, fArr3)) == null) ? null : new nYuGu4(min, CaRhJh1, CaRhJh12, CaRhJh13);
        if (nyugu4 == null) {
            return null;
        }
        float[][] fArr4 = nyugu4.whjgU;
        float[][] fArr5 = Ads_z ? xuhRWx0Hg.jdqpC : fArr4;
        float[] fArr6 = fArr4[4];
        float[] wZgCypW = xuhRWx0Hg.wZgCypW(nyugu4, nyugu4.ezDzCv6, Ads_z);
        float[] fArr7 = lv1Var != null ? (float[]) lv1Var.QVd7WzeM : null;
        char c = 1;
        if (fArr7 != null) {
            lv1Var.getClass();
            wZgCypW = EffectDef_kkE67MZZm.v1apS(fArr6[0], fArr6[1], EffectDef_kkE67MZZm.QVd7WzeM(fArr7, EffectDef_kkE67MZZm.QVd7WzeM(wZgCypW, (float[]) lv1Var.AAWjF6fH)));
        }
        float[] wZgCypW2 = xuhRWx0Hg.wZgCypW(nyugu4, nyugu4.ul9uLJUM, Ads_z);
        float[] fArr8 = lv1Var != null ? (float[]) lv1Var.ETXmI : null;
        if (fArr8 != null) {
            lv1Var.getClass();
            wZgCypW2 = EffectDef_kkE67MZZm.v1apS(fArr6[0], fArr6[1], EffectDef_kkE67MZZm.QVd7WzeM(fArr8, EffectDef_kkE67MZZm.QVd7WzeM(wZgCypW2, (float[]) lv1Var.AAWjF6fH)));
        }
        float f = xuhrwx0hg.UgSSdblux;
        float f2 = xuhrwx0hg.HFMOOd6dn;
        float[] fArr9 = new float[2];
        float[] fArr10 = new float[2];
        int length = fArr5.length;
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        int i = 0;
        while (i < length) {
            float[] fArr11 = fArr5[i];
            if (xuhRWx0Hg.f6rOkeW(wZgCypW, fArr11, fArr9) && xuhRWx0Hg.f6rOkeW(wZgCypW2, fArr11, fArr10)) {
                f3 = Math.max(f3, (float) Math.hypot((fArr10[0] - fArr9[0]) * f, (fArr10[c] - fArr9[c]) * f2));
            }
            i++;
            c = 1;
        }
        if (Math.abs(f3) > Float.MAX_VALUE || f3 < xuhrwx0hg.ETXmI) {
            return null;
        }
        float min2 = Math.min(f3, Math.max(f, f2) * xuhrwx0hg.yzolvGg);
        return new ynJCihk5(wZgCypW, wZgCypW2, EffectDef_p54LN8d.Nz1TwXGk(Math.round(min2 / xuhrwx0hg.ADIKda), xuhrwx0hg.AAWjF6fH, xuhrwx0hg.QVd7WzeM), min2);
    }

    public final int krCyMP() {
        return this.ezDzCv6.UgSSdblux;
    }

    public final n7Kbf mEMVIKn1G(wrznDVW wrzndvw, m9fuUr m9fuur, int i, int i2, long j, int i3) {
        wrznDVW whjgU;
        BR5hKZl9 bR5hKZl9;
        int i4;
        int i5;
        wrznDVW wrzndvw2;
        wrznDVW wrzndvw3;
        float f;
        wrzndvw.getClass();
        m9fuur.getClass();
        BR5hKZl9 whjgU2 = this.ezDzCv6.whjgU(wrzndvw, j);
        if (EffectDef_kpF3wsvz.efpUr(whjgU2, wrzndvw.ul9uLJUM)) {
            whjgU = wrzndvw;
            i4 = i;
            i5 = i2;
            bR5hKZl9 = whjgU2;
        } else {
            whjgU = wrznDVW.whjgU(wrzndvw, null, null, null, whjgU2, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
            bR5hKZl9 = whjgU2;
            i4 = i;
            i5 = i2;
        }
        int VlVBNV4cW = VlVBNV4cW(whjgU, i4, i5);
        float ChGta = ChGta(wrzndvw, m9fuur, i4, i5, VlVBNV4cW, this.ezDzCv6.NypfFTf);
        if (!this.AAWjF6fH.wG8XtF || this.ezDzCv6.NypfFTf <= 1.0f) {
            wrzndvw2 = wrzndvw;
            wrzndvw3 = whjgU;
            f = ChGta;
        } else {
            wrzndvw2 = wrzndvw;
            wrzndvw3 = whjgU;
            f = ChGta;
            ChGta = ChGta(wrzndvw2, m9fuur, i, i2, VlVBNV4cW, 1.0f);
        }
        int i6 = VlVBNV4cW * 2;
        int hashCode = (bR5hKZl9.hashCode() * 31) + (((i2 + i6) * 19349663) ^ ((i + i6) * 73856093));
        if ((bR5hKZl9 instanceof yNf4kkN) && ((yNf4kkN) bR5hKZl9).K9OlLG != null) {
            hashCode = (hashCode * 31) + wrzndvw2.wZgCypW.hashCode();
        }
        wrznDVW wrzndvw4 = wrzndvw3;
        return new n7Kbf(x81uH1X.u7AVZt5(hashCode * 31, (int) (1000.0f * f), 31, i3), wrzndvw4, i, i2, VlVBNV4cW, j, f, ChGta, new SkK71T(wrzndvw4, i, i2, VlVBNV4cW, m9fuur));
    }

    public final ynJCihk5 mGCpGuKJ(wrznDVW wrzndvw, DataModel_yluye yluyeVar, m9fuUr m9fuur, float[] fArr, DataModel_yluye yluyeVar2, GLRender_lv1 lv1Var) {
        wrzndvw.getClass();
        m9fuur.getClass();
        fArr.getClass();
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        float whjgU = f6rOkeW.whjgU();
        float f6rOkeW2 = f6rOkeW.f6rOkeW();
        if (whjgU <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        return kpJ6UDC(yluyeVar, m9fuur, yluyeVar2, false, lv1Var, new trZQqfuuO(wrzndvw, this, whjgU, f6rOkeW2, fArr));
    }

    public final float nATouEU(wrznDVW wrzndvw, long j) {
        return this.UgSSdblux.nccOKIk2y(wrzndvw, j, -1L);
    }

    public final void nRQYckxJL(wrznDVW wrzndvw, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, long j3, int i, Map map4, List list2, jled6n jled6nVar) {
        kcU0z kcu0z;
        wrznDVW wrzndvw2;
        long j4;
        prEQb preqb;
        long j5;
        String str;
        wrznDVW wrzndvw3;
        long j6;
        prEQb preqb2;
        long j7;
        wrzndvw.getClass();
        String str2 = wrzndvw.f6rOkeW;
        fArr.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        boolean f6rOkeW = tw5kSC8X.f6rOkeW();
        Integer num = null;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        if (!f6rOkeW) {
            if (jled6nVar != null) {
                NypfFTf(wrzndvw, jled6nVar, fArr, j, j2, list, map, map2, map3, map4);
                return;
            }
            kcu0z = xuhrwx0hg.j8bBm6Bc;
            Integer VyNX2 = VyNX2(fArr, list2, i);
            boolean ofb4fG = ofb4fG((List) map4.get(str2));
            if (!ofb4fG || i >= 0) {
                wrzndvw2 = wrzndvw;
                j4 = j2;
                preqb = null;
            } else {
                wrzndvw2 = wrzndvw;
                j4 = j2;
                preqb = new prEQb(this, wrzndvw2, j, j4, map4);
            }
            long j8 = wrzndvw2.pCMOplmOO;
            long ezDzCv6 = wrzndvw2.ezDzCv6(j4);
            String str3 = wrzndvw2.f6rOkeW;
            if (!ofb4fG || VyNX2 == null) {
                j5 = j8;
            } else {
                j5 = j8;
                num = Integer.valueOf(LFT4GofUr(VyNX2.intValue(), wrzndvw2, map, map2, map3, map4, j4));
            }
            xuhrwx0hg.j8bBm6Bc = new kcU0z(j, j5, ezDzCv6, str3, VyNX2, num, preqb, 0, new os5Kw8sq(list, this, wrzndvw, map4, j2, map, map2, map3, fArr, list2), Token.CATCH);
            try {
                vm8bbaTX(wrzndvw, fArr, j, j2, list, map, map2, map3, j3, i, map4, list2);
                return;
            } finally {
            }
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
        if (ynf4kkn == null || (str = ynf4kkn.f6rOkeW) == null) {
            str = wrzndvw.whjgU;
        }
        int hashCode = str2.hashCode();
        EffectDef_ahYTF0COw.u7AVZt5(16);
        Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:layer:" + EffectDef_sZJ9jWcP.kYyJL6z(16, hashCode & 4294967295L) + ":" + wrzndvw.ezDzCv6 + ":" + str));
        try {
            if (jled6nVar != null) {
                NypfFTf(wrzndvw, jled6nVar, fArr, j, j2, list, map, map2, map3, map4);
            } else {
                kcu0z = xuhrwx0hg.j8bBm6Bc;
                Integer VyNX22 = VyNX2(fArr, list2, i);
                boolean ofb4fG2 = ofb4fG((List) map4.get(str2));
                if (!ofb4fG2 || i >= 0) {
                    wrzndvw3 = wrzndvw;
                    j6 = j2;
                    preqb2 = null;
                } else {
                    wrzndvw3 = wrzndvw;
                    j6 = j2;
                    preqb2 = new prEQb(this, wrzndvw3, j, j6, map4);
                }
                long j9 = wrzndvw3.pCMOplmOO;
                long ezDzCv62 = wrzndvw3.ezDzCv6(j6);
                String str4 = wrzndvw3.f6rOkeW;
                if (!ofb4fG2 || VyNX22 == null) {
                    j7 = j9;
                } else {
                    j7 = j9;
                    num = Integer.valueOf(LFT4GofUr(VyNX22.intValue(), wrzndvw3, map, map2, map3, map4, j6));
                }
                xuhrwx0hg.j8bBm6Bc = new kcU0z(j, j7, ezDzCv62, str4, VyNX22, num, preqb2, 0, new os5Kw8sq(list, this, wrzndvw, map4, j2, map, map2, map3, fArr, list2), Token.CATCH);
                try {
                    vm8bbaTX(wrzndvw, fArr, j, j2, list, map, map2, map3, j3, i, map4, list2);
                } finally {
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final float[] nccOKIk2y(float f, float f2, float[] fArr) {
        return new float[]{(fArr[0] - 0.5f) * f, (0.5f - fArr[3]) * f2, (fArr[2] - 0.5f) * f, (0.5f - fArr[1]) * f2};
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x000e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ofb4fG(List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        loop0: while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            String str = xke4AdRM.f6rOkeW;
            Map map = xke4AdRM.whjgU;
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(str);
            if ((whjgU != null ? whjgU.qLct9R1Ik : null) != rNQUL1DZ.TEMPORAL) {
                if (str.equals("twitch")) {
                    List list3 = rU4Rk7QB.f6rOkeW;
                    if (rU4Rk7QB.AAWjF6fH(map)) {
                    }
                }
                if (str.equals("repeater")) {
                    Float f = (Float) map.get("timeOffset");
                    if ((f != null ? f.floatValue() : 0.0f) != TimelineKeyframeEngine.ezDzCv6) {
                    }
                }
                if (str.equals("repeater_data")) {
                    Iterable yll1s = new yLL1s(1, 4, 1);
                    if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
                        Iterator it2 = yll1s.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar = (vga4y9f) it2;
                            if (vga4y9fVar.QVd7WzeM) {
                                int nextInt = vga4y9fVar.nextInt();
                                Float f2 = (Float) map.get("m" + nextInt + "Target");
                                if (((int) (f2 != null ? f2.floatValue() : -1.0f)) == 8) {
                                    Float f3 = (Float) map.get("m" + nextInt + "Column");
                                    if ((f3 != null ? f3.floatValue() : 0.0f) >= 1.0f) {
                                        break loop0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int oths3(int i, int i2, int i3, int i4, int i5) {
        Long l;
        if (i4 > 0 && i5 > 0) {
            int i6 = (this.ezDzCv6.Nz1TwXGk * 16) + i;
            long j = (i4 << 32) | i5;
            Integer valueOf = Integer.valueOf(i6);
            HashMap hashMap = this.jFnKp;
            Integer num = (Integer) hashMap.get(valueOf);
            int intValue = num != null ? num.intValue() : 0;
            GLRender_GX4rmNf gX4rmNf = this.l844Z;
            HashMap hashMap2 = this.HyZdy;
            if (intValue != 0 && ((l = (Long) hashMap2.get(Integer.valueOf(i6))) == null || l.longValue() != j)) {
                gX4rmNf.whjgU(1, new int[]{intValue});
                intValue = 0;
            }
            if (intValue == 0) {
                intValue = gX4rmNf.pCMOplmOO(i4, i5, null, "clipBase");
                if (intValue != 0) {
                    hashMap.put(Integer.valueOf(i6), Integer.valueOf(intValue));
                    hashMap2.put(Integer.valueOf(i6), Long.valueOf(j));
                }
            }
            GLRender_iAknp iaknp = this.whjgU;
            GLRender_iAknp.ul9uLJUM(iaknp, i2);
            GLRender_iAknp.wZgCypW(iaknp, i3);
            iaknp.getClass();
            GLES20.glViewport(0, 0, i4, i5);
            iaknp.f6rOkeW(0);
            iaknp.getClass();
            GLES20.glBindTexture(3553, intValue);
            iaknp.HFMOOd6dn(0, 0, i4, i5);
            return intValue;
        }
        return 0;
    }

    public final PoseTrack_gUo9vfan pKfbhz1(wrznDVW wrzndvw, PoseTrack_gUo9vfan guo9vfan) {
        wrzndvw.getClass();
        guo9vfan.getClass();
        return ((GLRender_qcMlACWN) this.ETXmI.ADIKda).Nz1TwXGk(wrzndvw, guo9vfan);
    }

    public final void pyd8GKq(float f) {
        this.UgSSdblux.K9OlLG = f;
    }

    public final int qKXwb9(List list, List list2, Map map, Map map2, Map map3, Map map4, long j, long j2, int i, int i2, boolean Ads_z) {
        list.getClass();
        list2.getClass();
        map.getClass();
        map2.getClass();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = 1;
        hnbcH(xfipftt, this, map, map3, map4, j, list2, map2, j2, list);
        int i3 = (((xfipftt.ADIKda * 31) + i) * 31) + i2;
        xfipftt.ADIKda = i3;
        if (Ads_z) {
            xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
            int hashCode = (xuhrwx0hg.whjgU.hashCode() + (i3 * 31)) * 31;
            z47OdpLL4 z47odpll4 = xuhrwx0hg.WfEYtijf;
            xfipftt.ADIKda = hashCode + (z47odpll4 != null ? z47odpll4.l844Z : 0);
        }
        return xfipftt.ADIKda;
    }

    public final GLRender_Cttwo rDKpR1() {
        GLRender_Cttwo cttwo = this.DeqBrqJkz;
        if (cttwo != null) {
            return cttwo;
        }
        int i = 2;
        GLRender_Cttwo cttwo2 = new GLRender_Cttwo(this.f6rOkeW, this.ADIKda, new PoseTrack_YaAnWTbN(6, this), new TgrhhHzO4(this, i), new GLRender_c5QDGXyih(this, i));
        this.DeqBrqJkz = cttwo2;
        return cttwo2;
    }

    public final boolean rGxYDgGQl(String str, List list, Map map, Map map2) {
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw = (wrznDVW) it.next();
            String str2 = wrzndvw.AAWjF6fH;
            String str3 = wrzndvw.f6rOkeW;
            if (EffectDef_kpF3wsvz.efpUr(str2, str)) {
                if (!xuhRWx0Hg.VqSO4Lt((List) map.get(str3))) {
                    if (!pE6DD.VqSO4Lt(wrzndvw)) {
                        DSuqhX dSuqhX = (DSuqhX) map2.get(str3);
                        if ((dSuqhX != null ? dSuqhX.ul9uLJUM : 0) == 0) {
                            continue;
                        }
                    }
                    if (veVFw0SX((List) map.get(str3))) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final DataModel_yluye rinpGNjq6(int i, int i2, int i3, boolean Ads_z) {
        boolean z2;
        Long l;
        Integer num;
        Object obj;
        if (i2 > 0 && i3 > 0) {
            if (this.ezDzCv6.Nz1TwXGk == 0 && i == 0 && !Ads_z && (this.Nz1TwXGk != i2 || this.IexGxNR != i3)) {
                O6GpiiET();
                this.Nz1TwXGk = i2;
                this.IexGxNR = i3;
            }
            int i4 = (((this.ezDzCv6.Nz1TwXGk * 16) + i) * 2) + (Ads_z ? 1 : 0);
            while (true) {
                z2 = false;
                if (this.rDKpR1.size() > i4) {
                    break;
                }
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                this.rDKpR1.add(Integer.valueOf(iArr[0]));
                this.lfEweIeJ.add(0);
                this.j8bBm6Bc.add(0L);
            }
            long j = (i2 << 32) | i3;
            Integer num2 = (Integer) this.lfEweIeJ.get(i4);
            if ((num2 != null && num2.intValue() == 0) || (l = (Long) this.j8bBm6Bc.get(i4)) == null || l.longValue() != j) {
                if (this.AAWjF6fH.wG8XtF && this.ezDzCv6.Nz1TwXGk == 0 && this.UgSSdblux.VqSO4Lt == 0) {
                    z2 = true;
                }
                if (z2) {
                    uJBfz2bD ujbfz2bd = this.BeCsUfuE;
                    jIEQ0dm jieq0dm = (jIEQ0dm) ((LinkedHashMap) ujbfz2bd.ETXmI).remove(Long.valueOf(j));
                    if (jieq0dm != null) {
                        ujbfz2bd.AAWjF6fH -= jieq0dm.whjgU;
                        obj = jieq0dm.f6rOkeW;
                    } else {
                        obj = null;
                    }
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                Integer num3 = (Integer) this.lfEweIeJ.get(i4);
                if (num3 == null || num3.intValue() != 0) {
                    int longValue = (int) (((Number) this.j8bBm6Bc.get(i4)).longValue() >>> 32);
                    int longValue2 = (int) ((Number) this.j8bBm6Bc.get(i4)).longValue();
                    if (z2) {
                        uJBfz2bD ujbfz2bd2 = this.BeCsUfuE;
                        Object obj2 = this.lfEweIeJ.get(i4);
                        obj2.getClass();
                        ujbfz2bd2.AAWjF6fH(longValue, longValue2, longValue * longValue2 * 4, obj2);
                    } else {
                        Object obj3 = this.lfEweIeJ.get(i4);
                        obj3.getClass();
                        this.l844Z.whjgU(1, new int[]{((Number) obj3).intValue()});
                    }
                }
                this.lfEweIeJ.set(i4, Integer.valueOf(num != null ? num.intValue() : this.l844Z.pCMOplmOO(i2, i3, null, "group")));
                this.j8bBm6Bc.set(i4, Long.valueOf(j));
            }
            Integer num4 = (Integer) this.lfEweIeJ.get(i4);
            if (num4 == null || num4.intValue() != 0) {
                Object obj4 = this.rDKpR1.get(i4);
                obj4.getClass();
                return new DataModel_yluye(obj4, this.lfEweIeJ.get(i4));
            }
        }
        return null;
    }

    public final int rj2oTU(xIoW1C xiow1c) {
        int i;
        int[] iArr;
        int i2;
        int i3;
        xiow1c.getClass();
        GLRender_GX4rmNf gX4rmNf = this.l844Z;
        int i4 = gX4rmNf.QVd7WzeM;
        if (i4 <= 0 || (i = gX4rmNf.ETXmI) <= 0) {
            return 540;
        }
        float f6rOkeW = xiow1c.f6rOkeW();
        if (i4 <= 0 || i <= 0) {
            iArr = new int[]{0, 0, i4, i};
        } else {
            float f = i4;
            float f2 = i;
            if (f / f2 > f6rOkeW) {
                i3 = (int) (f2 * f6rOkeW);
                i2 = i;
            } else {
                i2 = (int) (f / f6rOkeW);
                i3 = i4;
            }
            iArr = new int[]{(i4 - i3) / 2, (i - i2) / 2, i3, i2};
        }
        return EffectDef_p54LN8d.Nz1TwXGk(Math.min(iArr[2], iArr[3]), 540, 1080);
    }

    public final boolean s58UT5AXy(wrznDVW wrzndvw, long j, long j2, Map map, Map map2, Map map3, Map map4) {
        return xuhRWx0Hg.AAWjF6fH(wrzndvw, j, j2, map, map2, map3, map4);
    }

    public final List sUIDbO(long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        int i;
        int size;
        list.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        List list2 = list;
        lfRFENUDn lfrfenudn = new lfRFENUDn(list2);
        ArrayList arrayList = new ArrayList();
        Iterator it = lfrfenudn.iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it).AAWjF6fH;
            r9 = false;
            r9 = false;
            boolean Ads_z = false;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            wrznDVW wrzndvw = (wrznDVW) previous;
            if (wrzndvw.AAWjF6fH == null) {
                if (!(wrzndvw.ul9uLJUM instanceof WqvhZ9)) {
                    Ads_z = xuhRWx0Hg.AAWjF6fH(wrzndvw, j, j2, map2, map, map3, map4);
                } else if (!EffectDef_kpF3wsvz.efpUr(map2.get(wrzndvw.f6rOkeW), Boolean.FALSE) && pE6DD.pCMOplmOO(list2, wrzndvw.f6rOkeW, j, j2, u3kuG.ADIKda)) {
                    if (!xuhRWx0Hg.HFMOOd6dn(wrzndvw, map, map3)) {
                        Ads_z = true;
                    }
                }
            }
            if (Ads_z) {
                arrayList.add(previous);
            }
            list2 = list;
        }
        ArrayList MknLd6D = MknLd6D(arrayList, map, map3, list, map4, 0);
        HashSet hashSet = new HashSet();
        int size2 = MknLd6D.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = MknLd6D.get(i2);
            i2++;
            NNs2qiH1 nNs2qiH1 = (NNs2qiH1) obj;
            if (nNs2qiH1.whjgU != null || nNs2qiH1.ezDzCv6 != null || nNs2qiH1.ul9uLJUM != null) {
                hashSet.add(nNs2qiH1.f6rOkeW.f6rOkeW);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(MknLd6D, 10));
        int size3 = MknLd6D.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj2 = MknLd6D.get(i3);
            i3++;
            arrayList2.add(((NNs2qiH1) obj2).f6rOkeW);
        }
        QdmiphM qdmiphM = new QdmiphM(hashSet, this, map, map3, map4, 8);
        if (arrayList2.size() >= 2 && arrayList2.size() - 1 >= 0) {
            while (true) {
                int i4 = size - 1;
                if (size == 0) {
                    break;
                }
                if (((Boolean) qdmiphM.invoke(arrayList2.get(size))).booleanValue()) {
                    break;
                }
                if (i4 < 0) {
                    break;
                }
                size = i4;
            }
        }
        size = 0;
        if (size == 0) {
            return MknLd6D;
        }
        for (i = 0; i < size; i++) {
            String str = ((NNs2qiH1) MknLd6D.get(i)).f6rOkeW.f6rOkeW;
            str.getClass();
            GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.QVd7WzeM.AAWjF6fH;
            wd8jH wd8jh = (wd8jH) qcmlacwn.rDKpR1.get(str);
            if (wd8jh != null) {
                wd8jh.wZgCypW = qcmlacwn.Nz1TwXGk;
            }
        }
        return MknLd6D.subList(size, MknLd6D.size());
    }

    public final void soZGydHlB(final VPc94yT vPc94yT, final n7Kbf n7kbf, final boolean Ads_z) {
        final uuCIKQ uucikq = this.ezDzCv6.A05T2PMh;
        if (uucikq == null) {
            return;
        }
        final int i = n7kbf.f6rOkeW;
        final int i2 = this.ezDzCv6.f6rOkeW.ezDzCv6;
        vPc94yT.ezDzCv6 = i;
        LEYyc0cf lEYyc0cf = Ads_z ? this.yzolvGg : this.wZgCypW;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        final GLRender_OJUnVTXYQ oJUnVTXYQ = Ads_z ? xuhrwx0hg.vMWSEP5G : xuhrwx0hg.y5Wb1RRUB;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        lEYyc0cf.ETXmI(new OeH2scV0n() { // from class: vqVEI
            /* JADX WARN: Removed duplicated region for block: B:22:0x01cf  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x01db  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x01d4  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00b8 A[Catch: all -> 0x0117, TryCatch #2 {all -> 0x0117, blocks: (B:14:0x005f, B:36:0x00ad, B:39:0x00b4, B:41:0x00b8, B:45:0x00a7, B:17:0x00e6), top: B:13:0x005f }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
            @Override // defpackage.OeH2scV0n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object f6rOkeW() {
                GLRender_OJUnVTXYQ oJUnVTXYQ2;
                long j;
                Object qTFpCLH;
                Bitmap bitmap;
                Bitmap bitmap2;
                Bitmap bitmap3;
                Object qTFpCLH2;
                GLRender_JSgGb7 jSgGb7 = GLRender_JSgGb7.this;
                VPc94yT vPc94yT2 = vPc94yT;
                int i3 = i;
                GLRender_OJUnVTXYQ oJUnVTXYQ3 = oJUnVTXYQ;
                long j2 = elapsedRealtime;
                n7Kbf n7kbf2 = n7kbf;
                boolean z2 = Ads_z;
                uuCIKQ uucikq2 = uucikq;
                int i4 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (!jSgGb7.ezDzCv6.UhKhm3qDn) {
                    if (vPc94yT2.ezDzCv6 != i3) {
                        ((MLInfer_zvu5c) oJUnVTXYQ3.AAWjF6fH).ezDzCv6();
                        return rHta768t;
                    }
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (tw5kSC8X.f6rOkeW()) {
                        String str = z2 ? "text" : "shape";
                        Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, "kf:raster:" + str + ":" + n7kbf2.whjgU.whjgU));
                        try {
                            Bitmap bitmap4 = (Bitmap) vPc94yT2.whjgU.HFMOOd6dn(null);
                            float f = n7kbf2.HFMOOd6dn;
                            float f2 = n7kbf2.pCMOplmOO;
                            wrznDVW wrzndvw = n7kbf2.whjgU;
                            int i5 = n7kbf2.ezDzCv6;
                            if (f > f2) {
                                try {
                                    oJUnVTXYQ2 = oJUnVTXYQ3;
                                    j = j2;
                                    try {
                                        qTFpCLH2 = (Bitmap) uucikq2.AAWjF6fH(wrzndvw, Integer.valueOf(i5), Integer.valueOf(n7kbf2.ul9uLJUM), Long.valueOf(n7kbf2.UgSSdblux), Integer.valueOf(n7kbf2.l844Z), Float.valueOf(n7kbf2.HFMOOd6dn), bitmap4, Integer.valueOf(i4));
                                    } catch (Throwable th) {
                                        th = th;
                                        qTFpCLH2 = new DataModel_QTFpCLH(th);
                                        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                        }
                                        bitmap = (Bitmap) r9;
                                        if (bitmap == null) {
                                        }
                                        bitmap3 = bitmap;
                                        oJUnVTXYQ2.HFMOOd6dn(elapsedRealtime2 - j, SystemClock.elapsedRealtime() - elapsedRealtime2, bitmap3 == null);
                                        if (bitmap3 != null) {
                                        }
                                        return rHta768t;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    oJUnVTXYQ2 = oJUnVTXYQ3;
                                    j = j2;
                                }
                                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                    r9 = qTFpCLH2;
                                }
                                bitmap = (Bitmap) r9;
                                if (bitmap == null) {
                                    bitmap = (Bitmap) uucikq2.AAWjF6fH(n7kbf2.whjgU, Integer.valueOf(n7kbf2.ezDzCv6), Integer.valueOf(n7kbf2.ul9uLJUM), Long.valueOf(n7kbf2.UgSSdblux), Integer.valueOf(n7kbf2.l844Z), Float.valueOf(n7kbf2.pCMOplmOO), null, Integer.valueOf(i4));
                                }
                            } else {
                                oJUnVTXYQ2 = oJUnVTXYQ3;
                                j = j2;
                                bitmap = (Bitmap) uucikq2.AAWjF6fH(wrzndvw, Integer.valueOf(i5), Integer.valueOf(n7kbf2.ul9uLJUM), Long.valueOf(n7kbf2.UgSSdblux), Integer.valueOf(n7kbf2.l844Z), Float.valueOf(n7kbf2.HFMOOd6dn), bitmap4, Integer.valueOf(i4));
                            }
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        oJUnVTXYQ2 = oJUnVTXYQ3;
                        j = j2;
                        Bitmap bitmap5 = (Bitmap) vPc94yT2.whjgU.HFMOOd6dn(null);
                        float f3 = n7kbf2.HFMOOd6dn;
                        float f4 = n7kbf2.pCMOplmOO;
                        wrznDVW wrzndvw2 = n7kbf2.whjgU;
                        int i6 = n7kbf2.ezDzCv6;
                        if (f3 > f4) {
                            try {
                                qTFpCLH = (Bitmap) uucikq2.AAWjF6fH(wrzndvw2, Integer.valueOf(i6), Integer.valueOf(n7kbf2.ul9uLJUM), Long.valueOf(n7kbf2.UgSSdblux), Integer.valueOf(n7kbf2.l844Z), Float.valueOf(n7kbf2.HFMOOd6dn), bitmap5, Integer.valueOf(i4));
                            } catch (Throwable th3) {
                                qTFpCLH = new DataModel_QTFpCLH(th3);
                            }
                            bitmap = (Bitmap) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                            if (bitmap == null) {
                                bitmap2 = (Bitmap) uucikq2.AAWjF6fH(n7kbf2.whjgU, Integer.valueOf(n7kbf2.ezDzCv6), Integer.valueOf(n7kbf2.ul9uLJUM), Long.valueOf(n7kbf2.UgSSdblux), Integer.valueOf(n7kbf2.l844Z), Float.valueOf(n7kbf2.pCMOplmOO), null, Integer.valueOf(i4));
                            }
                        } else {
                            bitmap2 = (Bitmap) uucikq2.AAWjF6fH(wrzndvw2, Integer.valueOf(i6), Integer.valueOf(n7kbf2.ul9uLJUM), Long.valueOf(n7kbf2.UgSSdblux), Integer.valueOf(n7kbf2.l844Z), Float.valueOf(n7kbf2.HFMOOd6dn), bitmap5, Integer.valueOf(i4));
                        }
                        bitmap = bitmap2;
                    }
                    bitmap3 = bitmap;
                    oJUnVTXYQ2.HFMOOd6dn(elapsedRealtime2 - j, SystemClock.elapsedRealtime() - elapsedRealtime2, bitmap3 == null);
                    if (bitmap3 != null) {
                        Graphics_GjWhc0k gjWhc0k = (Graphics_GjWhc0k) vPc94yT2.f6rOkeW.HFMOOd6dn(new Graphics_GjWhc0k(bitmap3, i3, n7kbf2.ADIKda));
                        if (gjWhc0k != null) {
                            gjWhc0k.f6rOkeW.recycle();
                        }
                        jSgGb7.ADIKda.ul9uLJUM();
                    }
                }
                return rHta768t;
            }
        });
    }

    public final GLRender_J9W19SVh tDwmhV29() {
        return new GLRender_J9W19SVh(this.f6rOkeW, this.ADIKda, new Graphics_CemLrv(15, this), new TgrhhHzO4(this, 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0450, code lost:
    
        if (r4.UgSSdblux >= (r37 != null ? r37.UgSSdblux : r39)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x018f, code lost:
    
        r10 = 64.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01a6, code lost:
    
        r3 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01a3, code lost:
    
        if (r10 > 64.0f) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qZUxm6b tGbU5au(wrznDVW wrzndvw, qZUxm6b qzuxm6b, int i, int i2, m9fuUr m9fuur, boolean Ads_z, float f, float f2, ArrayList arrayList, Map map, Map map2, int i3) {
        boolean z2;
        float f3;
        boolean z3;
        float[] fArr;
        float f4;
        float f5;
        int i4;
        float f6;
        float UI_f7;
        float max;
        int i5;
        qZUxm6b qzuxm6b2;
        long longValue;
        float f8 = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float Ads_f9 = this.ezDzCv6.f6rOkeW.whjgU;
        qZUxm6b qzuxm6b3 = qzuxm6b == null ? this.ezDzCv6.l844Z : qzuxm6b;
        int i6 = 3;
        if (qzuxm6b3 != null) {
            f3 = 2.0f;
            float f10 = qzuxm6b3.f6rOkeW;
            z3 = 1;
            float f11 = qzuxm6b3.whjgU;
            z2 = 0;
            fArr = new float[]{f10, f11, f10 + qzuxm6b3.ezDzCv6, f11 + qzuxm6b3.ul9uLJUM};
        } else {
            z2 = 0;
            f3 = 2.0f;
            z3 = 1;
            fArr = new float[]{(-f8) / 2.0f, (-Ads_f9) / 2.0f, f8 / 2.0f, Ads_f9 / 2.0f};
        }
        if (pE6DD.UgSSdblux(wrzndvw)) {
            f4 = f8;
            f5 = Ads_f9;
            i4 = 2;
            max = 1.0f;
            f6 = Float.MAX_VALUE;
            UI_f7 = 64.0f;
        } else if (Ads_z) {
            f6 = Float.MAX_VALUE;
            float[] Je7HgT = Graphics_yhKfRoIU.Je7HgT(f, f2, m9fuur, Graphics_yhKfRoIU.vMWSEP5G(f8, Ads_f9, this.ezDzCv6.whjgU));
            float f12 = fArr[z2];
            float f13 = fArr[2];
            i4 = 2;
            float[] fArr2 = new float[3];
            fArr2[z2] = f12;
            fArr2[z3] = (f12 + f13) / f3;
            fArr2[2] = f13;
            float f14 = fArr[z3];
            float f15 = fArr[3];
            UI_f7 = 64.0f;
            float[] fArr3 = new float[3];
            fArr3[z2] = f14;
            fArr3[z3] = (f14 + f15) / f3;
            fArr3[2] = f15;
            int i7 = z2;
            float f16 = 1.0f;
            loop4: while (i7 < i6) {
                float f17 = fArr2[i7];
                int Ads_i8 = z2;
                while (Ads_i8 < i6) {
                    float f18 = fArr3[Ads_i8];
                    float f19 = (Je7HgT[4] * f18) + (Je7HgT[z2] * f17) + Je7HgT[12];
                    float f20 = (Je7HgT[5] * f18) + (Je7HgT[z3] * f17) + Je7HgT[13];
                    float f21 = (Je7HgT[7] * f18) + (Je7HgT[i6] * f17) + Je7HgT[15];
                    if (Math.abs(f21) > Float.MAX_VALUE || f21 <= 1.0E-4f) {
                        f4 = f8;
                        f5 = Ads_f9;
                        break loop4;
                    }
                    float f22 = Je7HgT[z2] * f21;
                    float f23 = Je7HgT[i6];
                    float f24 = f21 * f21;
                    float f25 = (((f22 - (f19 * f23)) / f24) * f8) / f3;
                    float f26 = ((((Je7HgT[z3] * f21) - (f23 * f20)) / f24) * Ads_f9) / f3;
                    float f27 = Je7HgT[4] * f21;
                    float f28 = Je7HgT[7];
                    float f29 = (((f27 - (f19 * f28)) / f24) * f8) / f3;
                    float f30 = ((((Je7HgT[5] * f21) - (f20 * f28)) / f24) * Ads_f9) / f3;
                    float f31 = (f26 * f26) + (f25 * f25);
                    float f32 = (f30 * f30) + (f29 * f29);
                    float f33 = (f26 * f30) + (f25 * f29);
                    float f34 = f31 + f32;
                    int UI_i9 = i7;
                    float f35 = f8;
                    double d = f31 - f32;
                    float f36 = Ads_f9;
                    float sqrt = (float) Math.sqrt((f34 + ((float) Math.hypot(d, f33 * f3))) / f3);
                    f16 = Math.max(f16, Math.abs(sqrt) <= Float.MAX_VALUE ? Math.abs(sqrt) : 64.0f);
                    Ads_i8++;
                    f8 = f35;
                    i7 = UI_i9;
                    Ads_f9 = f36;
                    i6 = 3;
                }
                i7++;
                i6 = 3;
            }
            f4 = f8;
            f5 = Ads_f9;
        } else {
            f4 = f8;
            f5 = Ads_f9;
            i4 = 2;
            f6 = Float.MAX_VALUE;
            UI_f7 = 64.0f;
            max = Math.max(Math.abs(m9fuur.ezDzCv6), Math.abs(m9fuur.ul9uLJUM));
        }
        float pow = (float) Math.pow(2.0d, Math.ceil(((Math.log(Float.isNaN(max) ? 1.0f : EffectDef_p54LN8d.j8bBm6Bc(max, 1.0f, UI_f7)) / DExLHK.f6rOkeW) * 2.0d) - 1.0E-5d) / 2.0d);
        if (pow > 1.0f) {
            int i10 = qzuxm6b != null ? qzuxm6b.wZgCypW : z2;
            Azd2OKIa azd2OKIa = (Azd2OKIa) this.kYyJL6z.get(wrzndvw.f6rOkeW);
            if (azd2OKIa == null || azd2OKIa.f6rOkeW != this.v1apS || azd2OKIa.whjgU != i10) {
                xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
                qZUxm6b qzuxm6b4 = xuhrwx0hg.l844Z;
                int i11 = qzuxm6b4 != null ? qzuxm6b4.ADIKda : i;
                int i12 = qzuxm6b4 != null ? qzuxm6b4.AAWjF6fH : i2;
                int min = Math.min(this.lfEweIeJ.size(), (this.ezDzCv6.Nz1TwXGk + 1) * 32);
                GLRender_GX4rmNf gX4rmNf = this.l844Z;
                Long l = (Long) gX4rmNf.K9OlLG.get(Integer.valueOf(gX4rmNf.yzolvGg));
                long longValue2 = l != null ? l.longValue() : 0L;
                for (int ul9uLJUM = lwH0w.ul9uLJUM(xuhrwx0hg.Nz1TwXGk, 16, i3, i4); ul9uLJUM < min; ul9uLJUM++) {
                    Long l2 = (Long) this.l844Z.K9OlLG.get(this.lfEweIeJ.get(ul9uLJUM));
                    longValue2 += l2 != null ? l2.longValue() : 0L;
                }
                float M2b6zB = M2b6zB(arrayList, map, map2, z2);
                int i13 = i10;
                long M2b6zB2 = (long) (i * i2 * 4.0d * M2b6zB(Timeline_xc1.LjzdkTaiR(wrzndvw), map, map2, z3));
                boolean booleanValue = ((Boolean) this.u7AVZt5.getValue()).booleanValue();
                Set<Map.Entry> entrySet = this.l844Z.K9OlLG.entrySet();
                entrySet.getClass();
                long j = 0;
                for (Map.Entry entry : entrySet) {
                    Integer num = (Integer) entry.getKey();
                    float f37 = pow;
                    int i14 = this.ezDzCv6.NrZbcH;
                    long j2 = M2b6zB2;
                    if (num != null && num.intValue() == i14) {
                        longValue = 0;
                    } else {
                        Object value = entry.getValue();
                        value.getClass();
                        longValue = ((Number) value).longValue();
                    }
                    j += longValue;
                    pow = f37;
                    M2b6zB2 = j2;
                }
                float f38 = pow;
                long j3 = M2b6zB2;
                GLRender_lntaN lntan = this.UgSSdblux;
                long j4 = ((j - lntan.qLct9R1Ik.AAWjF6fH) - this.BeCsUfuE.AAWjF6fH) - longValue2;
                GLRender_GX4rmNf gX4rmNf2 = lntan.l844Z;
                xuhRWx0Hg xuhrwx0hg2 = lntan.ezDzCv6;
                Iterator it = oq9Xze3p.w1oFEcp8(Integer.valueOf(xuhrwx0hg2.YjE2wtb2), Integer.valueOf(xuhrwx0hg2.wDcZsq), Integer.valueOf(xuhrwx0hg2.JDp16)).iterator();
                long j5 = 0;
                while (it.hasNext()) {
                    Iterator it2 = it;
                    long j6 = j5;
                    Long l3 = (Long) gX4rmNf2.K9OlLG.get(Integer.valueOf(((Number) it.next()).intValue()));
                    j5 = j6 + (l3 != null ? l3.longValue() : 0L);
                    it = it2;
                }
                long j7 = j5;
                Collection values = lntan.rj2oTU.values();
                values.getClass();
                Iterator it3 = values.iterator();
                long j8 = 0;
                while (it3.hasNext()) {
                    Iterator it4 = it3;
                    Long l4 = (Long) gX4rmNf2.K9OlLG.get(Integer.valueOf(((GptDWXF64) it3.next()).f6rOkeW));
                    j8 += l4 != null ? l4.longValue() : 0L;
                    it3 = it4;
                }
                long j9 = j7 + j8;
                if (M2b6zB <= TimelineKeyframeEngine.ezDzCv6 && j3 <= 0) {
                    j9 = 0;
                }
                long j10 = (booleanValue ? 64L : 128L) * 1048576;
                long j11 = j4 - j9;
                if (j11 < 0) {
                    j11 = 0;
                }
                long j12 = j10 - j11;
                long j13 = j12 < 0 ? 0L : j12;
                long j14 = ((booleanValue ? 64L : 128L) * 1048576) / 2;
                long j15 = (long) (j13 / (M2b6zB + 1.0d));
                long j16 = j13 - j3;
                if (j16 < 0) {
                    j16 = 0;
                }
                long min2 = Math.min(j14, Math.min(j15, j16)) / 4;
                int intValue = ((Number) this.nccOKIk2y.getValue()).intValue();
                if (pow <= 1.0f || Math.abs(f38) > f6) {
                    i5 = i13;
                } else {
                    i5 = i13;
                    qzuxm6b2 = EffectDef_AzTh91e.vnhhF08tq(f4, f5, fArr, null, fArr, false, i11, i12, min2, intValue, f38, true);
                    if (qzuxm6b2 != null) {
                        int i15 = qzuxm6b2.ADIKda;
                        if (qzuxm6b != null) {
                            i11 = qzuxm6b.ADIKda;
                        }
                        if (i15 > i11) {
                            int i16 = qzuxm6b2.AAWjF6fH;
                            if (qzuxm6b != null) {
                                i12 = qzuxm6b.AAWjF6fH;
                            }
                            if (i16 > i12) {
                                if (qzuxm6b2.l844Z >= (qzuxm6b != null ? qzuxm6b.l844Z : i)) {
                                }
                            }
                        }
                    }
                }
                qzuxm6b2 = qzuxm6b;
                this.kYyJL6z.put(wrzndvw.f6rOkeW, new Azd2OKIa(this.v1apS, i5, qzuxm6b2 != qzuxm6b ? qzuxm6b2 : null));
                if (qzuxm6b2 == qzuxm6b) {
                    this.LjzdkTaiR.add(wrzndvw.f6rOkeW);
                }
                return qzuxm6b2;
            }
            qZUxm6b qzuxm6b5 = azd2OKIa.ezDzCv6;
            if (qzuxm6b5 != null) {
                return qzuxm6b5;
            }
        }
        return qzuxm6b;
    }

    public final GLRender_DoSOwRon tbvUv() {
        return this.ul9uLJUM.rj2oTU;
    }

    public final Map u7AVZt5(Map map, long j, Map map2, Map map3, Map map4, long j2) {
        List list = this.YjE2wtb2;
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (pE6DD.UgSSdblux((wrznDVW) it.next())) {
                    return (Map) kYyJL6z(j, j2, PoseTrack_hIZMnwM.u7AVZt5(list, j, this.ezDzCv6.wZgCypW), map, map2, map3, map4).QVd7WzeM;
                }
            }
        }
        return map;
    }

    public final void ubMtR(ixiNe ixine) {
        this.ezDzCv6.qLct9R1Ik(ixine);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void udFZ2CUi(wrznDVW wrzndvw, final bDB2c bdb2c, Map map, long j, float[] fArr, DSuqhX dSuqhX, List list) {
        Integer num;
        int max;
        int i;
        Object obj;
        v02Ru v02ru;
        int i2;
        long j2;
        Object obj2;
        int i3;
        long j3;
        int i4;
        v02Ru v02ru2;
        GLRender_DoSOwRon doSOwRon;
        ArrayList arrayList;
        v02Ru v02ru3;
        int i5;
        m9fuUr m9fuur;
        int UwABhz;
        float[] bZnQgG;
        ArrayList arrayList2;
        GLRender_JSgGb7 jSgGb7;
        float[] fArr2;
        float f;
        v02Ru v02ru4;
        DSuqhX dSuqhX2;
        GLRender_DoSOwRon doSOwRon2;
        int i6;
        GLRender_JSgGb7 jSgGb72 = this;
        GLRender_DoSOwRon doSOwRon3 = jSgGb72.ul9uLJUM.UgSSdblux;
        if (doSOwRon3 == null) {
            return;
        }
        String str = wrzndvw.f6rOkeW;
        boolean Ads_z = jSgGb72.AAWjF6fH.wG8XtF;
        xuhRWx0Hg xuhrwx0hg = jSgGb72.ezDzCv6;
        if (Ads_z) {
            float f2 = xuhrwx0hg.NypfFTf;
            int i7 = xuhrwx0hg.RB9Whqf;
            if (f2 > 1.0f) {
                i7 = Math.max(i7, Math.min((int) (jSgGb72.ezDzCv6.RB9Whqf * jSgGb72.ezDzCv6.NypfFTf), Math.min(jSgGb72.UgSSdblux.YjE2wtb2(), 4096)));
            }
            max = i7;
            i = 1;
        } else {
            int Ads_i8 = xuhrwx0hg.f6rOkeW.f6rOkeW;
            int UI_i9 = jSgGb72.ezDzCv6.f6rOkeW.whjgU;
            int rj2oTU = jSgGb72.rj2oTU(jSgGb72.ezDzCv6.f6rOkeW);
            int[] iArr = EffectDef_r20.ADIKda;
            int i10 = 0;
            while (true) {
                if (i10 >= 3) {
                    num = null;
                    break;
                }
                int i11 = iArr[i10];
                if (i11 >= rj2oTU) {
                    num = Integer.valueOf(i11);
                    break;
                }
                i10++;
            }
            int intValue = num != null ? num.intValue() : vgE25n5N.RB9Whqf(iArr);
            max = Math.max(Ads_i8, UI_i9);
            if (max < 1) {
                max = 1;
            }
            int min = Math.min(Ads_i8, UI_i9);
            if (min < 1) {
                min = 1;
            }
            if (min <= intValue) {
                i = 1;
            } else {
                i = 1;
                int i12 = (int) ((max * intValue) / min);
                max = i12 < 2 ? 2 : i12;
            }
            int YjE2wtb2 = jSgGb72.UgSSdblux.YjE2wtb2();
            if (max > YjE2wtb2) {
                max = YjE2wtb2;
            }
        }
        Z75PQZ z75pqz = jSgGb72.efpUr;
        String str2 = bdb2c.whjgU;
        z75pqz.getClass();
        str.getClass();
        str2.getClass();
        XiJKITb xiJKITb = (XiJKITb) z75pqz.f6rOkeW.get(str);
        if (xiJKITb != null) {
            if (!EffectDef_kpF3wsvz.efpUr(xiJKITb.f6rOkeW, str2) || xiJKITb.whjgU < max) {
                xiJKITb = null;
            }
            if (xiJKITb != null) {
                obj = xiJKITb.ezDzCv6;
                v02ru = (v02Ru) obj;
                if (v02ru == null) {
                    v02ru3 = v02ru;
                } else {
                    if (jSgGb72.AAWjF6fH.wG8XtF) {
                        xuhRWx0Hg xuhrwx0hg2 = jSgGb72.ezDzCv6;
                        if (xuhrwx0hg2.NypfFTf > 1.0f && max > xuhrwx0hg2.RB9Whqf) {
                            i2 = Math.min(jSgGb72.UgSSdblux.YjE2wtb2(), 4096);
                            if (i2 != 0) {
                                j2 = 0;
                            } else {
                                j2 = (((((Boolean) jSgGb72.u7AVZt5.getValue()).booleanValue() ? 64L : 128L) * 1048576) / 2) / 4;
                            }
                            final int i13 = jSgGb72.ezDzCv6.RB9Whqf;
                            Z75PQZ z75pqz2 = jSgGb72.efpUr;
                            String str3 = bdb2c.whjgU;
                            z75pqz2.getClass();
                            str3.getClass();
                            Object f6rOkeW = z75pqz2.f6rOkeW(str);
                            int i14 = i;
                            HashMap hashMap = z75pqz2.whjgU;
                            kDlWBE kdlwbe = new kDlWBE(str3, max);
                            obj2 = hashMap.get(kdlwbe);
                            if (obj2 != null) {
                                i3 = i2;
                                j3 = j2;
                                XiJKITb xiJKITb2 = new XiJKITb(new v02Ru(bdb2c.whjgU), str3, max);
                                hashMap.put(kdlwbe, xiJKITb2);
                                obj2 = xiJKITb2;
                                i4 = i14;
                            } else {
                                i3 = i2;
                                j3 = j2;
                                i4 = 0;
                            }
                            XiJKITb xiJKITb3 = (XiJKITb) obj2;
                            xiJKITb3.ul9uLJUM++;
                            z75pqz2.f6rOkeW.put(str, xiJKITb3);
                            Object obj3 = xiJKITb3.ezDzCv6;
                            v02ru2 = (v02Ru) f6rOkeW;
                            if (v02ru2 != null) {
                                v02ru2.f6rOkeW.ezDzCv6();
                                if (v02ru2.ezDzCv6 && (i5 = v02ru2.whjgU) != 0) {
                                    jSgGb72.l844Z.whjgU(i14, new int[]{i5});
                                    final v02Ru v02ru5 = (v02Ru) obj3;
                                    if (i4 != 0) {
                                        final int i15 = max;
                                        final long elapsedRealtime = SystemClock.elapsedRealtime();
                                        doSOwRon = doSOwRon3;
                                        final int i16 = i3;
                                        final long j4 = j3;
                                        arrayList = null;
                                        jSgGb72 = this;
                                        jSgGb72.LyrUgTu.ETXmI(new OeH2scV0n() { // from class: qqH4TO2
                                            /* JADX WARN: Code restructure failed: missing block: B:36:0x00c3, code lost:
                                            
                                                r4 = r17;
                                             */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Removed duplicated region for block: B:42:0x0110  */
                                            /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
                                            /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
                                            /* JADX WARN: Removed duplicated region for block: B:50:0x015c  */
                                            /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
                                            /* JADX WARN: Removed duplicated region for block: B:59:0x0174  */
                                            /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
                                            /* JADX WARN: Removed duplicated region for block: B:61:0x0122 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                            /* JADX WARN: Removed duplicated region for block: B:73:0x011a  */
                                            @Override // defpackage.OeH2scV0n
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final Object f6rOkeW() {
                                                tw5kSC8X tw5ksc8x;
                                                long j5;
                                                int i17;
                                                Bitmap JDp16;
                                                Object qTFpCLH;
                                                int intValue2;
                                                Object qTFpCLH2;
                                                int i18;
                                                int i19 = i13;
                                                GLRender_JSgGb7 jSgGb73 = GLRender_JSgGb7.this;
                                                tw5kSC8X tw5ksc8x2 = jSgGb73.ADIKda;
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                int i20 = i16;
                                                bDB2c bdb2c2 = bdb2c;
                                                int DataModel_i21 = i15;
                                                int i22 = 1;
                                                if (i20 > 0) {
                                                    String str4 = bdb2c2.whjgU;
                                                    try {
                                                        str4.getClass();
                                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                                        options.inJustDecodeBounds = true;
                                                        try {
                                                            BitmapFactory.decodeFile(str4, options);
                                                        } catch (Throwable unused) {
                                                        }
                                                        int i23 = options.outWidth;
                                                        DataModel_yluye yluyeVar = (i23 <= 0 || options.outHeight <= 0) ? null : new DataModel_yluye(Integer.valueOf(i23), Integer.valueOf(options.outHeight));
                                                        if (yluyeVar != null) {
                                                            int intValue3 = ((Number) yluyeVar.ADIKda).intValue();
                                                            int intValue4 = ((Number) yluyeVar.AAWjF6fH).intValue();
                                                            int max2 = Math.max(intValue3, intValue4);
                                                            if (i19 <= 0) {
                                                                i17 = 1;
                                                            } else {
                                                                i17 = 1;
                                                                int i24 = max2;
                                                                while (true) {
                                                                    try {
                                                                        int i25 = i24 / 2;
                                                                        if (i25 < i19 || i22 >= 268435456) {
                                                                            break;
                                                                        }
                                                                        i22 *= 2;
                                                                        i24 = i25;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        tw5ksc8x = tw5ksc8x2;
                                                                        j5 = elapsedRealtime2;
                                                                        qTFpCLH = new DataModel_QTFpCLH(th);
                                                                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                        }
                                                                        Integer num2 = (Integer) qTFpCLH;
                                                                        if (num2 == null) {
                                                                        }
                                                                        if (intValue2 != i19) {
                                                                        }
                                                                        jSgGb73.ezDzCv6.K54fJgGL.HFMOOd6dn(j5 - elapsedRealtime, SystemClock.elapsedRealtime() - j5, JDp16 == null ? i17 : 0);
                                                                        if (JDp16 != null) {
                                                                        }
                                                                        return RHta768t.f6rOkeW;
                                                                    }
                                                                }
                                                            }
                                                            int max3 = Math.max(i19, DataModel_i21);
                                                            if (max3 <= 0) {
                                                                tw5ksc8x = tw5ksc8x2;
                                                                i18 = i17;
                                                            } else {
                                                                tw5ksc8x = tw5ksc8x2;
                                                                int i26 = max2;
                                                                i18 = i17;
                                                                while (true) {
                                                                    try {
                                                                        i26 /= 2;
                                                                        if (i26 >= max3 && i18 < 268435456) {
                                                                            i18 *= 2;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j5 = elapsedRealtime2;
                                                                        qTFpCLH = new DataModel_QTFpCLH(th);
                                                                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                        }
                                                                        Integer num22 = (Integer) qTFpCLH;
                                                                        if (num22 == null) {
                                                                        }
                                                                        if (intValue2 != i19) {
                                                                        }
                                                                        jSgGb73.ezDzCv6.K54fJgGL.HFMOOd6dn(j5 - elapsedRealtime, SystemClock.elapsedRealtime() - j5, JDp16 == null ? i17 : 0);
                                                                        if (JDp16 != null) {
                                                                        }
                                                                        return RHta768t.f6rOkeW;
                                                                    }
                                                                }
                                                            }
                                                            while (true) {
                                                                if (i22 <= i18) {
                                                                    j5 = elapsedRealtime2;
                                                                    break;
                                                                }
                                                                int i27 = i22 / 2;
                                                                j5 = elapsedRealtime2;
                                                                int i28 = i18;
                                                                double d = i27;
                                                                try {
                                                                    long ceil = (long) Math.ceil(intValue3 / d);
                                                                    long ceil2 = (long) Math.ceil(intValue4 / d);
                                                                    long j6 = i20;
                                                                    if (ceil > j6 || ceil2 > j6 || ceil * ceil2 > j4) {
                                                                        break;
                                                                    }
                                                                    i18 = i28;
                                                                    i22 = i27;
                                                                    elapsedRealtime2 = j5;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    qTFpCLH = new DataModel_QTFpCLH(th);
                                                                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                                    }
                                                                    Integer num222 = (Integer) qTFpCLH;
                                                                    if (num222 == null) {
                                                                    }
                                                                    if (intValue2 != i19) {
                                                                    }
                                                                    jSgGb73.ezDzCv6.K54fJgGL.HFMOOd6dn(j5 - elapsedRealtime, SystemClock.elapsedRealtime() - j5, JDp16 == null ? i17 : 0);
                                                                    if (JDp16 != null) {
                                                                    }
                                                                    return RHta768t.f6rOkeW;
                                                                }
                                                            }
                                                            int i29 = max2;
                                                            int i30 = i17;
                                                            while (true) {
                                                                i29 /= 2;
                                                                if (i29 < i19 || i30 >= 268435456) {
                                                                    break;
                                                                }
                                                                i30 *= 2;
                                                            }
                                                            int max4 = i22 == i30 ? i19 : Math.max(i19, (max2 / (i22 * 2)) + 1);
                                                            double d2 = i22;
                                                            Math.ceil(intValue3 / d2);
                                                            Math.ceil(intValue4 / d2);
                                                            qTFpCLH = Integer.valueOf(max4);
                                                        } else {
                                                            tw5ksc8x = tw5ksc8x2;
                                                            j5 = elapsedRealtime2;
                                                            i17 = 1;
                                                            qTFpCLH = null;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        tw5ksc8x = tw5ksc8x2;
                                                        j5 = elapsedRealtime2;
                                                        i17 = 1;
                                                    }
                                                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                                        qTFpCLH = null;
                                                    }
                                                    Integer num2222 = (Integer) qTFpCLH;
                                                    intValue2 = num2222 == null ? num2222.intValue() : i19;
                                                    if (intValue2 != i19) {
                                                        JDp16 = jSgGb73.JDp16(i19, str4);
                                                    } else {
                                                        try {
                                                            qTFpCLH2 = jSgGb73.JDp16(intValue2, str4);
                                                        } catch (Throwable th5) {
                                                            qTFpCLH2 = new DataModel_QTFpCLH(th5);
                                                        }
                                                        JDp16 = (Bitmap) (qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2);
                                                        if (JDp16 == null) {
                                                            JDp16 = jSgGb73.JDp16(i19, str4);
                                                        }
                                                    }
                                                } else {
                                                    tw5ksc8x = tw5ksc8x2;
                                                    j5 = elapsedRealtime2;
                                                    i17 = 1;
                                                    JDp16 = jSgGb73.JDp16(DataModel_i21, bdb2c2.whjgU);
                                                }
                                                jSgGb73.ezDzCv6.K54fJgGL.HFMOOd6dn(j5 - elapsedRealtime, SystemClock.elapsedRealtime() - j5, JDp16 == null ? i17 : 0);
                                                if (JDp16 != null) {
                                                    String str5 = bdb2c2.whjgU;
                                                } else if (v02ru5.f6rOkeW.HFMOOd6dn(JDp16)) {
                                                    tw5ksc8x.ul9uLJUM();
                                                }
                                                return RHta768t.f6rOkeW;
                                            }
                                        });
                                        v02ru3 = v02ru5;
                                        if (!v02ru3.ezDzCv6) {
                                            dFMsijD dfmsijd = v02ru3.f6rOkeW;
                                            gUgBW1mY gugbw1my = (gUgBW1mY) dfmsijd.ETXmI;
                                            gugbw1my.DeqBrqJkz();
                                            try {
                                                Object obj4 = dfmsijd.QVd7WzeM;
                                                dfmsijd.QVd7WzeM = arrayList;
                                                gugbw1my.A05T2PMh();
                                                Bitmap bitmap = (Bitmap) obj4;
                                                if (bitmap == null) {
                                                    jSgGb72.AAWjF6fH.jFnKp(wrzndvw, "image decoding");
                                                    return;
                                                }
                                                try {
                                                    v02ru3.whjgU = jSgGb72.l844Z.QVd7WzeM(bitmap, true);
                                                    bitmap.recycle();
                                                    v02ru3.ezDzCv6 = true;
                                                } catch (RuntimeException e) {
                                                    v02ru3.f6rOkeW.HFMOOd6dn(bitmap);
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                gugbw1my.A05T2PMh();
                                                throw th;
                                            }
                                        }
                                        m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                                        if (m9fuur == null) {
                                            m9fuur = wrzndvw.l844Z;
                                        }
                                        m9fuUr m9fuur2 = m9fuur;
                                        float f3 = bdb2c.ezDzCv6;
                                        float f4 = bdb2c.ul9uLJUM;
                                        UwABhz = jSgGb72.UwABhz(wrzndvw, m9fuur2, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f4);
                                        if (UwABhz < 0) {
                                            return;
                                        }
                                        if (wrzndvw.ETXmI) {
                                            bZnQgG = Graphics_yhKfRoIU.krCyMP(jSgGb72.ezDzCv6.v1apS(jSgGb72.ezDzCv6.f6rOkeW), m9fuur2, f3, f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f4);
                                        } else {
                                            fArr.getClass();
                                            bZnQgG = Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur2, f3, f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f4);
                                        }
                                        float f5 = m9fuur2.UgSSdblux * (dSuqhX != null ? dSuqhX.whjgU : 1.0f);
                                        if (list != null) {
                                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(((J9QzZ) it.next()).whjgU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f4));
                                            }
                                            arrayList2 = arrayList3;
                                        } else {
                                            arrayList2 = arrayList;
                                        }
                                        Voy7nJ yAWRFT8N = jSgGb72.yAWRFT8N(wrzndvw, j);
                                        if (yAWRFT8N != null) {
                                            GLRender_DoSOwRon doSOwRon4 = doSOwRon;
                                            i6 = UwABhz;
                                            fArr2 = bZnQgG;
                                            v02ru4 = v02ru3;
                                            jSgGb7 = jSgGb72;
                                            doSOwRon2 = doSOwRon4;
                                            f = 0.0f;
                                            boolean EdgpIq = jSgGb7.EdgpIq(yAWRFT8N, wrzndvw, m9fuur2, f3, f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f4, 3553, v02ru3.whjgU, jSgGb72.l844Z.AAWjF6fH, yd76zTXPk.whjgU, 1.0f, i6, null, fArr, f5, dSuqhX, list);
                                            dSuqhX2 = dSuqhX;
                                            if (EdgpIq) {
                                                return;
                                            }
                                        } else {
                                            jSgGb7 = jSgGb72;
                                            fArr2 = bZnQgG;
                                            f = 0.0f;
                                            v02ru4 = v02ru3;
                                            dSuqhX2 = dSuqhX;
                                            doSOwRon2 = doSOwRon;
                                            i6 = UwABhz;
                                        }
                                        if (dSuqhX2 == null || dSuqhX2.f6rOkeW == 0 || dSuqhX2.ezDzCv6 <= f) {
                                            int i17 = v02ru4.whjgU;
                                            GLRender_GX4rmNf gX4rmNf = jSgGb7.l844Z;
                                            gX4rmNf.ezDzCv6(doSOwRon2, 3553, i17, fArr2, gX4rmNf.AAWjF6fH, f5, yd76zTXPk.whjgU, arrayList2, i6);
                                            return;
                                        } else {
                                            GLRender_DoSOwRon doSOwRon5 = jSgGb7.ul9uLJUM.rj2oTU;
                                            int i18 = v02ru4.whjgU;
                                            GLRender_GX4rmNf gX4rmNf2 = jSgGb7.l844Z;
                                            gX4rmNf2.ul9uLJUM(doSOwRon5, 3553, i18, fArr2, gX4rmNf2.AAWjF6fH, f5, yd76zTXPk.whjgU, dSuqhX2, arrayList2, i6);
                                            return;
                                        }
                                    }
                                    v02ru3 = v02ru5;
                                }
                            }
                            final v02Ru v02ru52 = (v02Ru) obj3;
                            if (i4 != 0) {
                            }
                        }
                    }
                    i2 = 0;
                    if (i2 != 0) {
                    }
                    final int i132 = jSgGb72.ezDzCv6.RB9Whqf;
                    Z75PQZ z75pqz22 = jSgGb72.efpUr;
                    String str32 = bdb2c.whjgU;
                    z75pqz22.getClass();
                    str32.getClass();
                    Object f6rOkeW2 = z75pqz22.f6rOkeW(str);
                    int i142 = i;
                    HashMap hashMap2 = z75pqz22.whjgU;
                    kDlWBE kdlwbe2 = new kDlWBE(str32, max);
                    obj2 = hashMap2.get(kdlwbe2);
                    if (obj2 != null) {
                    }
                    XiJKITb xiJKITb32 = (XiJKITb) obj2;
                    xiJKITb32.ul9uLJUM++;
                    z75pqz22.f6rOkeW.put(str, xiJKITb32);
                    Object obj32 = xiJKITb32.ezDzCv6;
                    v02ru2 = (v02Ru) f6rOkeW2;
                    if (v02ru2 != null) {
                    }
                    final v02Ru v02ru522 = (v02Ru) obj32;
                    if (i4 != 0) {
                    }
                }
                doSOwRon = doSOwRon3;
                arrayList = null;
                if (!v02ru3.ezDzCv6) {
                }
                m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                if (m9fuur == null) {
                }
                m9fuUr m9fuur22 = m9fuur;
                float f32 = bdb2c.ezDzCv6;
                float f42 = bdb2c.ul9uLJUM;
                UwABhz = jSgGb72.UwABhz(wrzndvw, m9fuur22, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f32, f42);
                if (UwABhz < 0) {
                }
            }
        }
        obj = null;
        v02ru = (v02Ru) obj;
        if (v02ru == null) {
        }
        doSOwRon = doSOwRon3;
        arrayList = null;
        if (!v02ru3.ezDzCv6) {
        }
        m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
        }
        m9fuUr m9fuur222 = m9fuur;
        float f322 = bdb2c.ezDzCv6;
        float f422 = bdb2c.ul9uLJUM;
        UwABhz = jSgGb72.UwABhz(wrzndvw, m9fuur222, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f322, f422);
        if (UwABhz < 0) {
        }
    }

    public final S3jQSesO uvZhFkX(wrznDVW wrzndvw, long j) {
        wrzndvw.getClass();
        return ((GLRender_qcMlACWN) this.ETXmI.ADIKda).rinpGNjq6(wrzndvw, j);
    }

    public final int vMWSEP5G(int i, String str) {
        KZP45 kzp45 = (KZP45) this.nxY6Wnl.get(str);
        if (kzp45 == null || kzp45.whjgU != i) {
            return 0;
        }
        long j = this.NypfFTf + 1;
        this.NypfFTf = j;
        kzp45.ezDzCv6 = j;
        return kzp45.f6rOkeW;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:356|(1:358)(1:448)|359|(1:361)(1:447)|(5:(4:365|(3:373|(2:374|(2:376|(1:379)(1:378))(2:443|444))|(4:381|(2:383|(1:389)(0))|393|(20:395|396|(1:398)|399|400|(1:402)(1:439)|403|(2:405|(3:411|(1:413)|414))|415|416|417|418|419|420|421|422|423|424|425|426)(1:442))(0))(0)|445|(0)(0))|423|424|425|426)|446|396|(0)|399|400|(0)(0)|403|(0)|415|416|417|418|419|420|421|422) */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0645, code lost:
    
        if (defpackage.Graphics_k91.JDp16(r63) == false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x064b, code lost:
    
        if (jaf6vzc1U(r63, r65) != false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0651, code lost:
    
        if (defpackage.UI_s6jImW7A.LyrUgTu(r63) != false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0653, code lost:
    
        r8 = (defpackage.DataModel_yluye) r62.ezDzCv6.rj2oTU.get(r63.f6rOkeW);
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0e00, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0e01, code lost:
    
        r1 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0e03, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0e04, code lost:
    
        r1 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0d94, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0d95, code lost:
    
        r2 = r1;
        r1 = r62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x061f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0665 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0912 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0bdd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0c0e  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0c7f  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0c8f  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0d11  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0d5b  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0d63  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0d6c A[Catch: all -> 0x0d94, TryCatch #2 {all -> 0x0d94, blocks: (B:400:0x0d5f, B:403:0x0d66, B:405:0x0d6c, B:407:0x0d72, B:409:0x0d76, B:411:0x0d7a, B:414:0x0d8e, B:415:0x0d99), top: B:399:0x0d5f }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0d64  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0d50  */
    /* JADX WARN: Removed duplicated region for block: B:449:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0c88  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0b97  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0b9e  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0297  */
    /* JADX WARN: Type inference failed for: r0v150, types: [UI_ktUO5n5xH] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void vm8bbaTX(final wrznDVW wrzndvw, final float[] fArr, final long j, final long j2, final List list, final Map map, final Map map2, final Map map3, final long j3, final int i, final Map map4, List list2) {
        Float f;
        Object obj;
        o4BJX o4bjx;
        float f2;
        boolean Ads_z;
        char c;
        DSuqhX dSuqhX;
        J9QzZ j9QzZ;
        int i2;
        char c2;
        int i3;
        int i4;
        WDlSSn wDlSSn;
        int i5;
        BR5hKZl9 bR5hKZl9;
        yNf4kkN ynf4kkn;
        DataModel_yluye yluyeVar;
        yNf4kkN ynf4kkn2;
        final DataModel_yluye yluyeVar2;
        BR5hKZl9 bR5hKZl92;
        V0kqJS udFZ2CUi;
        float[] ETXmI;
        float[] i7GiwZz;
        m9fuUr m9fuur;
        float[] bZnQgG;
        int i6;
        int i7;
        float[] fArr2;
        yNf4kkN ynf4kkn3;
        final ?? r13;
        float[] fArr3;
        wrznDVW wrzndvw2;
        GLRender_JSgGb7 jSgGb7;
        List list3;
        long j4;
        BR5hKZl9 bR5hKZl93;
        float[] fArr4;
        ynJCihk5 ynjcihk5;
        float f3;
        float f4;
        float f5;
        float[] fArr5;
        int Ads_i8;
        U8KyugD u8KyugD;
        List list4;
        int UI_i9;
        List list5;
        float[] fArr6;
        String str;
        GLRender_JSgGb7 jSgGb72;
        nyPG7 nypg7;
        ObpsH whjgU;
        k2Ltq f6rOkeW;
        List Nz1TwXGk;
        float f6;
        vga4y9f vga4y9fVar;
        char c3;
        float UI_f7;
        float f8;
        float Ads_f9;
        k2Ltq k2ltq;
        float f10;
        float f11;
        float f12;
        float f13;
        float[] fArr7;
        U8KyugD u8KyugD2;
        Xke4AdRM xke4AdRM;
        Float f14;
        Object qTFpCLH;
        float j8bBm6Bc;
        ynJCihk5 mGCpGuKJ;
        DSuqhX dSuqhX2;
        List list6;
        Iterator it;
        List list7;
        wrznDVW wrzndvw3;
        List list8;
        ynJCihk5 ynjcihk52;
        List list9;
        wrznDVW wrzndvw4;
        DSuqhX dSuqhX3;
        boolean z2;
        GLRender_JSgGb7 jSgGb73;
        List list10;
        ArrayList arrayList;
        float[] fArr8;
        Map map5;
        boolean z3;
        Object obj2;
        ynJCihk5 kpJ6UDC;
        J9QzZ j9QzZ2 = EffectDef_rFNUJbAal.l844Z;
        List list11 = iSrlW8ZYG.ADIKda;
        List list12 = (List) map4.get(wrzndvw.f6rOkeW);
        List appendLayerStyleEffects = LayerStyleManager.appendLayerStyleEffects(wrzndvw, list12 == null ? list11 : list12, j);
        int[] iArr = uu5WoZy3j.f6rOkeW;
        Iterator it2 = appendLayerStyleEffects.iterator();
        while (true) {
            f = null;
            if (it2.hasNext()) {
                obj = it2.next();
                if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) obj).f6rOkeW, "pixel_motion_blur")) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Xke4AdRM xke4AdRM2 = (Xke4AdRM) obj;
        if (xke4AdRM2 == null) {
            o4bjx = null;
            f2 = 1.0f;
            Ads_z = true;
        } else {
            Map map6 = xke4AdRM2.whjgU;
            map6.getClass();
            int round = Math.round(uu5WoZy3j.whjgU("quality", map6));
            int[] iArr2 = uu5WoZy3j.f6rOkeW;
            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(round, 0, iArr2.length - 1);
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(uu5WoZy3j.whjgU("blurAmount", map6), TimelineKeyframeEngine.ezDzCv6, 2.0f);
            f2 = 1.0f;
            float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(uu5WoZy3j.whjgU("motionSensitivity", map6), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            int i10 = iArr2[Nz1TwXGk2];
            Ads_z = true;
            o4bjx = new o4BJX(j8bBm6Bc2, j8bBm6Bc3, i10, Math.round(uu5WoZy3j.whjgU("view", map6)) == 1);
        }
        this.ezDzCv6.efpUr = o4bjx;
        float f15 = f2;
        this.UgSSdblux.yzolvGg = this.UgSSdblux.nccOKIk2y(wrzndvw, j, j3);
        long ezDzCv6 = wrzndvw.ezDzCv6(j2) - wrzndvw.pCMOplmOO;
        if (ezDzCv6 < 0) {
            ezDzCv6 = 0;
        }
        this.UgSSdblux.K9OlLG = ezDzCv6 / 1000.0f;
        int i11 = -1;
        if (pE6DD.VqSO4Lt(wrzndvw)) {
            if (l2o9aG.ezDzCv6(appendLayerStyleEffects)) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : appendLayerStyleEffects) {
                    JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                    if (!JmgJQgjg.HFMOOd6dn(((Xke4AdRM) obj3).f6rOkeW)) {
                        arrayList2.add(obj3);
                    }
                }
                list7 = arrayList2;
            } else {
                list7 = appendLayerStyleEffects;
            }
            if (list7.isEmpty()) {
                return;
            }
            DSuqhX dSuqhX4 = (DSuqhX) map3.get(wrzndvw.f6rOkeW);
            int i12 = dSuqhX4 != null ? dSuqhX4.f6rOkeW : 0;
            m9fuUr m9fuur2 = (m9fuUr) map.get(wrzndvw.f6rOkeW);
            if (m9fuur2 == null) {
                m9fuur2 = wrzndvw.l844Z;
            }
            float f16 = m9fuur2.UgSSdblux * (dSuqhX4 != null ? dSuqhX4.whjgU : f15);
            int i13 = 0;
            DSuqhX dSuqhX5 = new DSuqhX(f16, dSuqhX4 != null ? dSuqhX4.ezDzCv6 : f15, i12, 0);
            if (f16 <= 0.002f) {
                return;
            }
            List list13 = list7;
            FvZMtrYmJ GzHHoVv = GzHHoVv(wrzndvw, list13, map, j, j3, null);
            Map map7 = map;
            if (this.ezDzCv6.rj2oTU.containsKey(wrzndvw.f6rOkeW) && GzHHoVv == null) {
                GLRender_lv1 xBmcM = xBmcM(wrzndvw, list13, j, xuhRWx0Hg.xBmcM);
                wrzndvw3 = wrzndvw;
                list8 = list13;
                if (xBmcM == null) {
                    kpJ6UDC = null;
                } else {
                    m9fuUr m9fuur3 = m9fuUr.ETXmI;
                    kpJ6UDC = kpJ6UDC(new DataModel_yluye(m9fuur3, m9fuur3), m9fuur3, null, false, xBmcM, new UKQCA0Nk(this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU, i13, fArr));
                }
                ynjcihk52 = kpJ6UDC;
            } else {
                wrzndvw3 = wrzndvw;
                list8 = list13;
                ynjcihk52 = null;
            }
            list.getClass();
            map2.getClass();
            BR5hKZl9 bR5hKZl94 = wrzndvw3.ul9uLJUM;
            CHcog cHcog = bR5hKZl94 instanceof CHcog ? (CHcog) bR5hKZl94 : null;
            if (cHcog == null || cHcog.f6rOkeW) {
                list9 = list;
                wrzndvw4 = wrzndvw3;
                dSuqhX3 = dSuqhX5;
                list10 = null;
            } else {
                Set veVFw0SX = BVWVeKmIb.veVFw0SX(cHcog.whjgU);
                if (!veVFw0SX.isEmpty()) {
                    Iterator it3 = list.iterator();
                    int i14 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i14 = -1;
                            break;
                        } else if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) it3.next()).f6rOkeW, wrzndvw3.f6rOkeW)) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    if (i14 >= 0) {
                        ArrayList arrayList3 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        list9 = list;
                        List ICM9sxe = BVWVeKmIb.ICM9sxe(list9, i14 + 1);
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : ICM9sxe) {
                            wrznDVW wrzndvw5 = (wrznDVW) obj4;
                            HashSet hashSet2 = hashSet;
                            if (EffectDef_kpF3wsvz.efpUr(wrzndvw5.AAWjF6fH, wrzndvw3.AAWjF6fH) && veVFw0SX.contains(wrzndvw5.f6rOkeW)) {
                                arrayList4.add(obj4);
                            }
                            hashSet = hashSet2;
                        }
                        HashSet hashSet3 = hashSet;
                        int size = arrayList4.size();
                        int i15 = 0;
                        while (i15 < size) {
                            int i16 = i15 + 1;
                            wrznDVW wrzndvw6 = (wrznDVW) arrayList4.get(i15);
                            HashSet hashSet4 = hashSet3;
                            List list14 = list9;
                            AAWjF6fH(hashSet4, map2, j, j2, arrayList3, list14, wrzndvw6);
                            size = size;
                            hashSet3 = hashSet4;
                            list9 = list14;
                            wrzndvw3 = wrzndvw3;
                            i15 = i16;
                            arrayList4 = arrayList4;
                            dSuqhX5 = dSuqhX5;
                        }
                        wrzndvw4 = wrzndvw3;
                        dSuqhX3 = dSuqhX5;
                        z2 = true;
                        jSgGb73 = this;
                        list10 = arrayList3;
                        if (!(list10 == null && list10.isEmpty() == z2) && xuhRWx0Hg.l844Z(list8)) {
                            GLRender_lntaN lntan = jSgGb73.UgSSdblux;
                            String str2 = wrzndvw4.AAWjF6fH;
                            if (list10 == null) {
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj5 : list10) {
                                    wrznDVW wrzndvw7 = (wrznDVW) obj5;
                                    if (GLRender_lntaN.Nz1TwXGk(wrzndvw7) && GLRender_lntaN.j8bBm6Bc(wrzndvw7, map7, map3)) {
                                        String str3 = wrzndvw7.AAWjF6fH;
                                        HashSet hashSet5 = new HashSet();
                                        while (str3 != null && !str3.equals(str2) && hashSet5.add(str3)) {
                                            Iterator it4 = list9.iterator();
                                            while (true) {
                                                if (!it4.hasNext()) {
                                                    z3 = z2;
                                                    obj2 = null;
                                                    break;
                                                } else {
                                                    obj2 = it4.next();
                                                    z3 = z2;
                                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str3)) {
                                                        break;
                                                    } else {
                                                        z2 = z3;
                                                    }
                                                }
                                            }
                                            wrznDVW wrzndvw8 = (wrznDVW) obj2;
                                            if (wrzndvw8 == null) {
                                                break;
                                            }
                                            if (!GLRender_lntaN.j8bBm6Bc(wrzndvw8, map7, map3)) {
                                                break;
                                            }
                                            str3 = wrzndvw8.AAWjF6fH;
                                            z2 = z3;
                                        }
                                        z3 = z2;
                                        arrayList5.add(obj5);
                                    } else {
                                        z3 = z2;
                                    }
                                    z2 = z3;
                                }
                                arrayList = arrayList5;
                            } else {
                                boolean Ads_z4 = z2;
                                Iterator it5 = list9.iterator();
                                int i17 = 0;
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) it5.next()).f6rOkeW, wrzndvw4.f6rOkeW)) {
                                        i11 = i17;
                                        break;
                                    }
                                    i17++;
                                }
                                if (i11 < 0) {
                                    final GLRender_JSgGb7 jSgGb74 = jSgGb73;
                                    fArr8 = fArr;
                                    map5 = map;
                                    f = new UI_ktUO5n5xH(list11, map5, fArr8, new dLG4I() { // from class: TNcPT
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj6) {
                                            wrznDVW wrzndvw9 = (wrznDVW) obj6;
                                            wrzndvw9.getClass();
                                            GLRender_JSgGb7.this.UgSSdblux.yzolvGg(wrzndvw9, fArr, j, j2, list, map, map2, map3, map4, j3, i);
                                            return RHta768t.f6rOkeW;
                                        }
                                    });
                                } else {
                                    List ICM9sxe2 = BVWVeKmIb.ICM9sxe(list9, i11 + 1);
                                    ArrayList arrayList6 = new ArrayList();
                                    for (Object obj6 : ICM9sxe2) {
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj6).AAWjF6fH, str2)) {
                                            arrayList6.add(obj6);
                                        }
                                    }
                                    ArrayList arrayList7 = new ArrayList();
                                    HashSet hashSet6 = new HashSet();
                                    int size2 = arrayList6.size();
                                    int i18 = 0;
                                    while (i18 < size2) {
                                        Object obj7 = arrayList6.get(i18);
                                        i18++;
                                        boolean z5 = Ads_z4;
                                        GLRender_lntaN lntan2 = lntan;
                                        GLRender_lntaN.UgSSdblux(hashSet6, map2, j, j2, lntan2, map7, map3, arrayList7, list9, (wrznDVW) obj7);
                                        list9 = list;
                                        map7 = map;
                                        lntan = lntan2;
                                        Ads_z4 = z5;
                                    }
                                    arrayList = arrayList7;
                                }
                            }
                            list11 = new lfRFENUDn(arrayList);
                            final GLRender_JSgGb7 jSgGb742 = jSgGb73;
                            fArr8 = fArr;
                            map5 = map;
                            f = new UI_ktUO5n5xH(list11, map5, fArr8, new dLG4I() { // from class: TNcPT
                                @Override // defpackage.dLG4I
                                public final Object invoke(Object obj62) {
                                    wrznDVW wrzndvw9 = (wrznDVW) obj62;
                                    wrzndvw9.getClass();
                                    GLRender_JSgGb7.this.UgSSdblux.yzolvGg(wrzndvw9, fArr, j, j2, list, map, map2, map3, map4, j3, i);
                                    return RHta768t.f6rOkeW;
                                }
                            });
                        } else {
                            fArr8 = fArr;
                            map5 = map7;
                        }
                        if (list10 != null) {
                            LyrUgTu(list8, dSuqhX3, GzHHoVv, ynjcihk52, wrzndvw.AAWjF6fH == null, f, wrzndvw.f6rOkeW, null);
                            return;
                        }
                        UI_ktUO5n5xH ktuo5n5xh = f;
                        ynJCihk5 ynjcihk53 = ynjcihk52;
                        if (list10.isEmpty()) {
                            return;
                        }
                        LyrUgTu(list8, dSuqhX3, GzHHoVv, ynjcihk53, wrzndvw.AAWjF6fH == null, ktuo5n5xh, wrzndvw.f6rOkeW, new xSpp1(this, list10, list, map5, map2, map3, map4, j, j2, fArr8, j3, i));
                        return;
                    }
                }
                list9 = list;
                wrzndvw4 = wrzndvw3;
                dSuqhX3 = dSuqhX5;
                list10 = list11;
            }
            z2 = true;
            jSgGb73 = this;
            if (list10 == null) {
            }
            GLRender_lntaN lntan3 = jSgGb73.UgSSdblux;
            String str22 = wrzndvw4.AAWjF6fH;
            if (list10 == null) {
            }
            list11 = new lfRFENUDn(arrayList);
            final GLRender_JSgGb7 jSgGb7422 = jSgGb73;
            fArr8 = fArr;
            map5 = map;
            f = new UI_ktUO5n5xH(list11, map5, fArr8, new dLG4I() { // from class: TNcPT
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj62) {
                    wrznDVW wrzndvw9 = (wrznDVW) obj62;
                    wrzndvw9.getClass();
                    GLRender_JSgGb7.this.UgSSdblux.yzolvGg(wrzndvw9, fArr, j, j2, list, map, map2, map3, map4, j3, i);
                    return RHta768t.f6rOkeW;
                }
            });
            if (list10 != null) {
            }
        } else {
            DSuqhX dSuqhX6 = (DSuqhX) map3.get(wrzndvw.f6rOkeW);
            DSuqhX dSuqhX7 = (dSuqhX6 == null || dSuqhX6.ul9uLJUM()) ? null : dSuqhX6;
            int i19 = dSuqhX7 != null ? dSuqhX7.ul9uLJUM : 0;
            DSuqhX f6rOkeW2 = i19 == 0 ? dSuqhX7 : dSuqhX7 != null ? DSuqhX.f6rOkeW(dSuqhX7, 10) : null;
            BR5hKZl9 bR5hKZl95 = wrzndvw.ul9uLJUM;
            z47OdpLL4 z47odpll4 = this.ezDzCv6.WfEYtijf;
            if (z47odpll4 == null || pE6DD.VqSO4Lt(wrzndvw)) {
                dSuqhX = dSuqhX7;
                j9QzZ = j9QzZ2;
                i2 = i19;
                wDlSSn = null;
                c2 = 3;
                i3 = 1;
                c = 0;
            } else {
                c = 0;
                BR5hKZl9 bR5hKZl96 = wrzndvw.ul9uLJUM;
                if ((bR5hKZl96 instanceof WqvhZ9) || (bR5hKZl96 instanceof Qcmk62) || (bR5hKZl96 instanceof p1HJVeMJ1) || (bR5hKZl96 instanceof hXQHzPE1) || EffectDef_kpF3wsvz.efpUr(bR5hKZl96, xnXlp.f6rOkeW)) {
                    dSuqhX = dSuqhX7;
                    j9QzZ = j9QzZ2;
                    i2 = i19;
                    c2 = 3;
                    i3 = 1;
                    i4 = 0;
                } else {
                    BR5hKZl9 bR5hKZl97 = wrzndvw.ul9uLJUM;
                    uPkbNEF upkbnef = bR5hKZl97 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl97 : null;
                    if (upkbnef != null || wrzndvw.ETXmI) {
                        int[] iArr3 = new int[4];
                        this.whjgU.getClass();
                        GLES20.glGetIntegerv(2978, iArr3, 0);
                        int i20 = iArr3[3];
                        i4 = 0;
                        qZUxm6b qzuxm6b = this.ezDzCv6.l844Z;
                        float f17 = qzuxm6b != null ? qzuxm6b.ul9uLJUM : r15.f6rOkeW.whjgU;
                        float f18 = f17 > TimelineKeyframeEngine.ezDzCv6 ? i20 / f17 : 0.0f;
                        float f19 = this.ezDzCv6.f6rOkeW.whjgU;
                        if (upkbnef != null) {
                            dSuqhX = dSuqhX7;
                            H2ruV rDKpR1 = this.UgSSdblux.rDKpR1(wrzndvw, upkbnef.f6rOkeW);
                            m9fuUr m9fuur4 = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                            if (m9fuur4 == null) {
                                m9fuur4 = wrzndvw.l844Z;
                            }
                            PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
                            i2 = i19;
                            float f20 = guo9vfan.HFMOOd6dn;
                            float f21 = guo9vfan.pCMOplmOO;
                            j9QzZ = j9QzZ2;
                            ixiNe ixine = this.ezDzCv6.whjgU;
                            m9fuur4.getClass();
                            ixine.getClass();
                            H2ruV ICM9sxe3 = EffectDef_vg0.ICM9sxe(rDKpR1, m9fuur4, f20, f21);
                            i3 = 1;
                            float f22 = new float[]{Graphics_yhKfRoIU.kYyJL6z(ixine, f19, ICM9sxe3.f6rOkeW, ICM9sxe3.whjgU, -ICM9sxe3.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6}[0];
                            float f23 = z47odpll4.whjgU;
                            float M2b6zB = EffectDef_IbZHUkiv.M2b6zB(z47odpll4.f6rOkeW.ul9uLJUM, z47odpll4.ezDzCv6, f18);
                            float f24 = 0.12f * f19 * f18;
                            if (M2b6zB <= TimelineKeyframeEngine.ezDzCv6 || f24 <= TimelineKeyframeEngine.ezDzCv6) {
                                c2 = 3;
                            } else {
                                float OR3ZV9Ue = EffectDef_IbZHUkiv.OR3ZV9Ue(f23, f19);
                                c2 = 3;
                                float[] fArr9 = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, EffectDef_IbZHUkiv.OR3ZV9Ue(f22, f19)};
                                float tGbU5au = EffectDef_IbZHUkiv.tGbU5au(fArr9[2], OR3ZV9Ue, M2b6zB, f24);
                                if (tGbU5au >= 0.5f) {
                                    wDlSSn = new WDlSSn(fArr9, OR3ZV9Ue, M2b6zB, f24, tGbU5au);
                                }
                            }
                        } else {
                            dSuqhX = dSuqhX7;
                            j9QzZ = j9QzZ2;
                            i2 = i19;
                            c2 = 3;
                            i3 = 1;
                            k2Ltq f6rOkeW3 = wrzndvw.f6rOkeW();
                            if (f6rOkeW3.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW3.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                                wDlSSn = EffectDef_IbZHUkiv.nRQYckxJL(this.l844Z.ADIKda(this.ezDzCv6.QVd7WzeM(wrzndvw, map, fArr)), z47odpll4.whjgU, z47odpll4.f6rOkeW.ul9uLJUM, z47odpll4.ezDzCv6, f19, f18);
                            }
                        }
                        i5 = ((wrzndvw.ul9uLJUM instanceof uPkbNEF) && this.ezDzCv6.rj2oTU.containsKey(wrzndvw.f6rOkeW)) ? i3 : i4;
                        if (bR5hKZl95 instanceof yNf4kkN) {
                            bR5hKZl9 = bR5hKZl95;
                            ynf4kkn = (yNf4kkN) bR5hKZl95;
                        } else {
                            bR5hKZl9 = bR5hKZl95;
                            ynf4kkn = null;
                        }
                        if (i5 != 0 && this.ezDzCv6.udFZ2CUi != null) {
                            if (f6rOkeW2 != null) {
                                DSuqhX dSuqhX8 = f6rOkeW2.whjgU < 0.999f ? f6rOkeW2 : null;
                                if (dSuqhX8 != null) {
                                    dSuqhX2 = DSuqhX.f6rOkeW(dSuqhX8, 10);
                                    if (dSuqhX2 == null && ynf4kkn != null) {
                                        list6 = ynf4kkn.LyrUgTu;
                                        if (list6 != null || !list6.isEmpty()) {
                                            it = list6.iterator();
                                            while (it.hasNext()) {
                                                if (((Timeline_xsf5Ve8AE) it.next()).ul9uLJUM) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            dSuqhX2 = null;
                            if (dSuqhX2 == null) {
                                list6 = ynf4kkn.LyrUgTu;
                                if (list6 != null) {
                                }
                                it = list6.iterator();
                                while (it.hasNext()) {
                                }
                            }
                        }
                        yluyeVar = null;
                        if (yluyeVar == null && ynf4kkn != null && appendLayerStyleEffects.isEmpty() && f6rOkeW2 == null && i2 == 0 && wDlSSn == null) {
                            Trace.beginSection("kf:textMb");
                            try {
                                j8bBm6Bc(wrzndvw, ynf4kkn, map, j, fArr, yluyeVar, true, list2, this.ezDzCv6.rGxYDgGQl);
                                return;
                            } finally {
                                Trace.endSection();
                            }
                        }
                        ynf4kkn2 = ynf4kkn;
                        yluyeVar2 = yluyeVar;
                        int DataModel_i21 = i3;
                        bR5hKZl92 = bR5hKZl9;
                        char c4 = c2;
                        FvZMtrYmJ GzHHoVv2 = GzHHoVv(wrzndvw, appendLayerStyleEffects, map, j, j3, dSuqhX);
                        if (!this.UgSSdblux.IexGxNR.isEmpty()) {
                            this.UgSSdblux.IexGxNR.remove(wrzndvw.f6rOkeW);
                        }
                        DSuqhX dSuqhX9 = f6rOkeW2;
                        udFZ2CUi = this.UgSSdblux.udFZ2CUi(wrzndvw, appendLayerStyleEffects, map, fArr, list, j, j3, map4);
                        if (appendLayerStyleEffects.isEmpty() || i2 != 0) {
                            ETXmI = this.ezDzCv6.ETXmI(wrzndvw, map, fArr);
                            if (UI_s6jImW7A.LyrUgTu(wrzndvw) && ETXmI.length >= 4 && (i7GiwZz = i7GiwZz(wrzndvw, j)) != null) {
                                k2Ltq f6rOkeW4 = wrzndvw.f6rOkeW();
                                m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                                if (m9fuur == null) {
                                    m9fuur = wrzndvw.l844Z;
                                }
                                m9fuUr m9fuur5 = m9fuur;
                                if (wrzndvw.ETXmI) {
                                    float whjgU2 = f6rOkeW4.whjgU();
                                    float f6rOkeW5 = f6rOkeW4.f6rOkeW();
                                    float f25 = i7GiwZz[i4];
                                    float f26 = i7GiwZz[DataModel_i21];
                                    bZnQgG = Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur5, whjgU2, f6rOkeW5, f25, f26, i7GiwZz[2] - f25, i7GiwZz[c4] - f26);
                                } else {
                                    float[] v1apS = this.ezDzCv6.v1apS(this.ezDzCv6.f6rOkeW);
                                    float whjgU3 = f6rOkeW4.whjgU();
                                    float f6rOkeW6 = f6rOkeW4.f6rOkeW();
                                    float f27 = i7GiwZz[i4];
                                    float f28 = i7GiwZz[DataModel_i21];
                                    bZnQgG = Graphics_yhKfRoIU.krCyMP(v1apS, m9fuur5, whjgU3, f6rOkeW6, f27, f28, i7GiwZz[2] - f27, i7GiwZz[c4] - f28);
                                }
                                float[] fArr10 = bZnQgG;
                                ETXmI = Arrays.copyOf(ETXmI, ETXmI.length);
                                float[] fArr11 = new float[4];
                                float[][] fArr12 = xuhRWx0Hg.Iae6nVod2;
                                i7 = i4;
                                for (i6 = 4; i7 < i6; i6 = 4) {
                                    float[] fArr13 = fArr12[i7];
                                    fArr13.getClass();
                                    float[] fArr14 = fArr11;
                                    Matrix.multiplyMV(fArr14, 0, fArr10, 0, fArr13, 0);
                                    float f29 = fArr14[c4];
                                    if (f29 == TimelineKeyframeEngine.ezDzCv6) {
                                        f29 = 1.0f;
                                    }
                                    float ezDzCv62 = H6OWkXZ5h.ezDzCv6(fArr14[i4], f29, 0.5f, 0.5f);
                                    float ezDzCv63 = H6OWkXZ5h.ezDzCv6(fArr14[DataModel_i21], f29, 0.5f, 0.5f);
                                    if (Math.abs(ezDzCv62) <= Float.MAX_VALUE && Math.abs(ezDzCv63) <= Float.MAX_VALUE) {
                                        if (ezDzCv62 < ETXmI[i4]) {
                                            ETXmI[i4] = ezDzCv62;
                                        }
                                        if (ezDzCv62 > ETXmI[2]) {
                                            ETXmI[2] = ezDzCv62;
                                        }
                                        if (ezDzCv63 < ETXmI[DataModel_i21]) {
                                            ETXmI[DataModel_i21] = ezDzCv63;
                                        }
                                        if (ezDzCv63 > ETXmI[c4]) {
                                            ETXmI[c4] = ezDzCv63;
                                        }
                                    }
                                    i7++;
                                    fArr11 = fArr14;
                                }
                            }
                        } else {
                            ETXmI = xuhRWx0Hg.xBmcM;
                        }
                        fArr2 = ETXmI;
                        if (yluyeVar2 != null || appendLayerStyleEffects.isEmpty()) {
                            ynf4kkn3 = ynf4kkn2;
                            r13 = i4;
                        } else {
                            ynf4kkn3 = ynf4kkn2;
                            r13 = DataModel_i21;
                        }
                        if (i5 == 0 && GzHHoVv2 == null && (yluyeVar2 == null || r13 != 0)) {
                            wrzndvw2 = wrzndvw;
                            jSgGb7 = this;
                            GLRender_lv1 xBmcM2 = jSgGb7.xBmcM(wrzndvw2, appendLayerStyleEffects, j, fArr2);
                            list3 = appendLayerStyleEffects;
                            j4 = j;
                            fArr3 = fArr2;
                            DataModel_yluye yluyeVar3 = (DataModel_yluye) jSgGb7.ezDzCv6.rj2oTU.get(wrzndvw2.f6rOkeW);
                            if (yluyeVar3 == null) {
                                bR5hKZl93 = bR5hKZl92;
                                mGCpGuKJ = null;
                                fArr4 = fArr;
                            } else {
                                m9fuUr m9fuur6 = (m9fuUr) map.get(wrzndvw2.f6rOkeW);
                                if (m9fuur6 == null) {
                                    m9fuur6 = wrzndvw2.l844Z;
                                }
                                mGCpGuKJ = jSgGb7.mGCpGuKJ(wrzndvw2, yluyeVar3, m9fuur6, fArr, jSgGb7.ezDzCv6.rGxYDgGQl, xBmcM2);
                                bR5hKZl93 = bR5hKZl92;
                                fArr4 = fArr;
                            }
                            ynjcihk5 = mGCpGuKJ;
                        } else {
                            fArr3 = fArr2;
                            wrzndvw2 = wrzndvw;
                            jSgGb7 = this;
                            list3 = appendLayerStyleEffects;
                            j4 = j;
                            bR5hKZl93 = bR5hKZl92;
                            fArr4 = fArr;
                            ynjcihk5 = null;
                        }
                        GLRender_lntaN lntan4 = jSgGb7.UgSSdblux;
                        fArr3.getClass();
                        if (udFZ2CUi != null && fArr3.length >= 22 && (xke4AdRM = (Xke4AdRM) BVWVeKmIb.Jtx7w0m(list3)) != null && EffectDef_kpF3wsvz.efpUr(xke4AdRM.f6rOkeW, "repeater")) {
                            f14 = (Float) xke4AdRM.whjgU.get("sharp");
                            if ((f14 == null ? f14.floatValue() : 0.0f) >= 0.5f) {
                                int i22 = i4;
                                l9Yak HFMOOd6dn = l2o9aG.HFMOOd6dn(list3, i22);
                                try {
                                    qTFpCLH = BitmapEffectRenderer_Merged.efpUr(list3.subList(i22, HFMOOd6dn != null ? HFMOOd6dn.whjgU : DataModel_i21), lntan4.w1oFEcp8(udFZ2CUi, fArr3, lntan4.NypfFTf()));
                                } catch (Throwable th) {
                                    qTFpCLH = new DataModel_QTFpCLH(th);
                                }
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                    qTFpCLH = null;
                                }
                                gy9h6v4x gy9h6v4xVar = (gy9h6v4x) qTFpCLH;
                                if (gy9h6v4xVar != null) {
                                    List<FLai6z> list15 = gy9h6v4xVar.f6rOkeW;
                                    if (!list15.isEmpty()) {
                                        Iterator it6 = list15.iterator();
                                        while (it6.hasNext()) {
                                            if (((FLai6z) it6.next()).rj2oTU == TimelineKeyframeEngine.ezDzCv6) {
                                            }
                                        }
                                    }
                                    float f30 = 1.0f;
                                    for (FLai6z fLai6z : list15) {
                                        if (fLai6z.HFMOOd6dn > TimelineKeyframeEngine.ezDzCv6) {
                                            float abs = Math.abs((fLai6z.f6rOkeW * fLai6z.ul9uLJUM) - (fLai6z.whjgU * fLai6z.ezDzCv6));
                                            if (Math.abs(abs) <= Float.MAX_VALUE) {
                                                f30 = Math.max(f30, (float) Math.sqrt(abs));
                                            }
                                        }
                                    }
                                    float f31 = lntan4.HyZdy;
                                    f3 = 1.0f;
                                    j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f30, 1.0f, f31);
                                    f4 = j8bBm6Bc;
                                    if (xuhRWx0Hg.VqSO4Lt(list3) && yluyeVar2 == null) {
                                        int i23 = 4;
                                        if (fArr3.length < 4) {
                                            f6 = f3;
                                        } else {
                                            f6 = f3;
                                            float f32 = 0.0f;
                                            int i24 = 0;
                                            while (true) {
                                                if (i24 < i23) {
                                                    float abs2 = Math.abs(fArr3[i24] - 0.5f);
                                                    if (Math.abs(abs2) > Float.MAX_VALUE) {
                                                        break;
                                                    }
                                                    if (abs2 > f32) {
                                                        f32 = abs2;
                                                    }
                                                    i24++;
                                                    i23 = 4;
                                                } else if (f32 > 0.5025f) {
                                                    Set set = Zuh1Rq.f6rOkeW;
                                                    ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                                    Iterator it7 = list3.iterator();
                                                    while (it7.hasNext()) {
                                                        arrayList8.add(((Xke4AdRM) it7.next()).f6rOkeW);
                                                    }
                                                    Iterable udFZ2CUi2 = oq9Xze3p.udFZ2CUi(arrayList8);
                                                    if (!(udFZ2CUi2 instanceof Collection) || !((Collection) udFZ2CUi2).isEmpty()) {
                                                        Iterator it8 = udFZ2CUi2.iterator();
                                                        do {
                                                            vga4y9fVar = (vga4y9f) it8;
                                                            c3 = '\t';
                                                            if (vga4y9fVar.QVd7WzeM) {
                                                            }
                                                        } while (!Zuh1Rq.f6rOkeW(vga4y9fVar.nextInt(), arrayList8));
                                                    }
                                                }
                                            }
                                        }
                                        c3 = '\t';
                                        if (f4 <= 1.05f) {
                                            fArr5 = fArr3;
                                            f5 = f6;
                                        }
                                        xuhRWx0Hg xuhrwx0hg = jSgGb7.ezDzCv6;
                                        wrzndvw2.getClass();
                                        map.getClass();
                                        fArr4.getClass();
                                        if (!(wrzndvw2.ul9uLJUM instanceof uPkbNEF) && fArr3.length >= 22) {
                                            k2Ltq f6rOkeW7 = wrzndvw2.f6rOkeW();
                                            if (f6rOkeW7.whjgU() >= f6 && f6rOkeW7.f6rOkeW() >= f6) {
                                                float VlVBNV4cW = jSgGb7.VlVBNV4cW(wrzndvw2, (int) f6rOkeW7.whjgU(), (int) f6rOkeW7.f6rOkeW());
                                                float whjgU4 = VlVBNV4cW / f6rOkeW7.whjgU();
                                                float f6rOkeW8 = VlVBNV4cW / f6rOkeW7.f6rOkeW();
                                                float[][] fArr15 = xuhRWx0Hg.Iae6nVod2;
                                                float[] i7GiwZz2 = UI_s6jImW7A.LyrUgTu(wrzndvw2) ? jSgGb7.i7GiwZz(wrzndvw2, j4) : null;
                                                if (i7GiwZz2 != null) {
                                                    Ads_i8 = 6;
                                                    UI_f7 = Math.max(whjgU4, (-i7GiwZz2[0]) / f6rOkeW7.whjgU());
                                                    float max = Math.max(f6rOkeW8, (-i7GiwZz2[DataModel_i21]) / f6rOkeW7.f6rOkeW());
                                                    float max2 = Math.max(whjgU4, (i7GiwZz2[2] - f6rOkeW7.whjgU()) / f6rOkeW7.whjgU());
                                                    f6rOkeW8 = Math.max(f6rOkeW8, (i7GiwZz2[c4] - f6rOkeW7.f6rOkeW()) / f6rOkeW7.f6rOkeW());
                                                    f8 = max2;
                                                    Ads_f9 = max;
                                                } else {
                                                    Ads_i8 = 6;
                                                    UI_f7 = whjgU4;
                                                    f8 = UI_f7;
                                                    Ads_f9 = f6rOkeW8;
                                                }
                                                Set set2 = Zuh1Rq.f6rOkeW;
                                                float[] QVd7WzeM = xuhrwx0hg.QVd7WzeM(wrzndvw2, map, fArr4);
                                                if (QVd7WzeM.length >= 16 && UI_f7 >= TimelineKeyframeEngine.ezDzCv6 && Ads_f9 >= TimelineKeyframeEngine.ezDzCv6 && f8 >= TimelineKeyframeEngine.ezDzCv6 && f6rOkeW8 >= TimelineKeyframeEngine.ezDzCv6 && Math.abs(UI_f7) <= Float.MAX_VALUE && Math.abs(Ads_f9) <= Float.MAX_VALUE && Math.abs(f8) <= Float.MAX_VALUE && Math.abs(f6rOkeW8) <= Float.MAX_VALUE) {
                                                    float f33 = f6 / ((UI_f7 + f6) + f8);
                                                    float f34 = f6 / ((Ads_f9 + f6) + f6rOkeW8);
                                                    float f35 = ((UI_f7 * 2.0f) * f33) - f6;
                                                    float f36 = f6 - ((Ads_f9 * 2.0f) * f34);
                                                    float f37 = QVd7WzeM[0];
                                                    float f38 = QVd7WzeM[4];
                                                    float f39 = QVd7WzeM[12];
                                                    float f40 = QVd7WzeM[DataModel_i21];
                                                    k2ltq = f6rOkeW7;
                                                    float f41 = QVd7WzeM[5];
                                                    f10 = f6rOkeW8;
                                                    float f42 = QVd7WzeM[13];
                                                    f11 = UI_f7;
                                                    float f43 = QVd7WzeM[c4];
                                                    f12 = Ads_f9;
                                                    float f44 = QVd7WzeM[7];
                                                    f13 = f8;
                                                    float f45 = QVd7WzeM[15];
                                                    float f46 = (f41 * f45) - (f42 * f44);
                                                    float f47 = f40 * f45;
                                                    float f48 = f42 * f43;
                                                    float f49 = (f40 * f44) - (f41 * f43);
                                                    float f50 = (f39 * f49) + ((f37 * f46) - ((f47 - f48) * f38));
                                                    if (Math.abs(f50) <= Float.MAX_VALUE && f50 != TimelineKeyframeEngine.ezDzCv6) {
                                                        float f51 = f6 / f50;
                                                        float whjgU5 = x81uH1X.whjgU(f38, f45, f39 * f44, f51);
                                                        float whjgU6 = x81uH1X.whjgU(f39, f41, f38 * f42, f51);
                                                        float whjgU7 = x81uH1X.whjgU(f39, f43, f37 * f45, f51);
                                                        float whjgU8 = x81uH1X.whjgU(f37, f42, f39 * f40, f51);
                                                        float f52 = f49 * f51;
                                                        float whjgU9 = x81uH1X.whjgU(f37, f44, f43 * f38, f51);
                                                        float whjgU10 = x81uH1X.whjgU(f38, f40, f37 * f41, f51);
                                                        float f53 = f33 * 2.0f;
                                                        float f54 = (f35 * f52) + (f46 * f51 * f53);
                                                        float f55 = f34 * (-2.0f);
                                                        float f56 = (f35 * whjgU9) + (whjgU5 * f53);
                                                        float f57 = (f35 * whjgU10) + (f53 * whjgU6);
                                                        float[] fArr16 = new float[16];
                                                        fArr16[0] = f54;
                                                        fArr16[DataModel_i21] = (f36 * f52) + ((f48 - f47) * f51 * f55);
                                                        fArr16[2] = 0.0f;
                                                        fArr16[c4] = f52;
                                                        fArr16[4] = f56;
                                                        fArr16[5] = (f36 * whjgU9) + (whjgU7 * f55);
                                                        fArr16[Ads_i8] = 0.0f;
                                                        fArr16[7] = whjgU9;
                                                        fArr16[8] = 0.0f;
                                                        fArr16[c3] = 0.0f;
                                                        fArr16[10] = 0.0f;
                                                        fArr16[11] = 0.0f;
                                                        fArr16[12] = f57;
                                                        fArr16[13] = (f36 * whjgU10) + (f55 * whjgU8);
                                                        fArr16[14] = 0.0f;
                                                        fArr16[15] = whjgU10;
                                                        for (int i25 = 0; i25 < 16; i25++) {
                                                            if (Math.abs(fArr16[i25]) <= Float.MAX_VALUE) {
                                                            }
                                                        }
                                                        fArr7 = fArr16;
                                                        if (fArr7 != null) {
                                                            fArr5 = fArr3;
                                                            f5 = f6;
                                                            u8KyugD2 = null;
                                                            if (u8KyugD2 != null) {
                                                                u8KyugD2.AAWjF6fH = f4;
                                                                u8KyugD = u8KyugD2;
                                                                if (!list3.isEmpty() && ynjcihk5 == null && i2 == 0 && yluyeVar2 == null && wDlSSn == null) {
                                                                    w1oFEcp8(i, j, j3, wrzndvw, dSuqhX9, list2, map, fArr);
                                                                    return;
                                                                }
                                                                BR5hKZl9 bR5hKZl98 = bR5hKZl93;
                                                                int i26 = Ads_i8;
                                                                if (list2 != null && !(wrzndvw.ul9uLJUM instanceof uPkbNEF)) {
                                                                    f6rOkeW = wrzndvw.f6rOkeW();
                                                                    if (f6rOkeW.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                                                                        Nz1TwXGk = EffectDef_rFNUJbAal.Nz1TwXGk(list2, this.l844Z.ADIKda(this.ezDzCv6.QVd7WzeM(wrzndvw, map, fArr)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW());
                                                                        if (Nz1TwXGk == null) {
                                                                            if (!list2.isEmpty()) {
                                                                                Iterator it9 = list2.iterator();
                                                                                while (it9.hasNext()) {
                                                                                    if (((J9QzZ) it9.next()).f6rOkeW(f6rOkeW.whjgU() / 2.0f, f6rOkeW.f6rOkeW() / 2.0f) < TimelineKeyframeEngine.ezDzCv6) {
                                                                                        Nz1TwXGk = Timeline_xc1.LjzdkTaiR(j9QzZ);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        list4 = Nz1TwXGk;
                                                                        if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                                                            return;
                                                                        }
                                                                        List list16 = bR5hKZl98 instanceof uPkbNEF ? list2 : null;
                                                                        FLGIkr fLGIkr = bR5hKZl98 instanceof FLGIkr ? (FLGIkr) bR5hKZl98 : null;
                                                                        try {
                                                                            if (fLGIkr != null && (nypg7 = fLGIkr.ADIKda) != null) {
                                                                                if (nypg7.whjgU() && nypg7.whjgU() && nypg7.UgSSdblux == qcxform.SHOW_EDGES && !UI_s6jImW7A.LyrUgTu(wrzndvw)) {
                                                                                    Iterator it10 = list3.iterator();
                                                                                    int i27 = 0;
                                                                                    while (true) {
                                                                                        if (!it10.hasNext()) {
                                                                                            i27 = -1;
                                                                                            break;
                                                                                        } else if (EffectDef_kpF3wsvz.efpUr(((Xke4AdRM) it10.next()).f6rOkeW, EffectDef_X5eGk7w.HFMOOd6dn.f6rOkeW)) {
                                                                                            break;
                                                                                        } else {
                                                                                            i27++;
                                                                                        }
                                                                                    }
                                                                                    if (i27 >= 0) {
                                                                                        int i28 = 0;
                                                                                        while (i28 < i27) {
                                                                                            String str4 = ((Xke4AdRM) list3.get(i28)).f6rOkeW;
                                                                                            JmgJQgjg jmgJQgjg2 = JmgJQgjg.f6rOkeW;
                                                                                            if (!JmgJQgjg.HFMOOd6dn(str4) && (whjgU = EffectDef_X5eGk7w.whjgU(str4)) != null && whjgU.whjgU() == DataModel_i21) {
                                                                                                i28++;
                                                                                                DataModel_i21 = 1;
                                                                                            }
                                                                                        }
                                                                                        if (nypg7 == null) {
                                                                                            float[] fArr17 = new float[i26];
                                                                                            nypg7.ul9uLJUM().f6rOkeW(this.ezDzCv6.rGxYDgGQl(wrzndvw, (FLGIkr) bR5hKZl98, j), fArr17);
                                                                                            UI_i9 = 0;
                                                                                            float f58 = fArr17[0];
                                                                                            float f59 = fArr17[c4];
                                                                                            DataModel_i21 = 1;
                                                                                            float f60 = fArr17[1];
                                                                                            float f61 = fArr17[4];
                                                                                            float f62 = fArr17[2];
                                                                                            float f63 = fArr17[5];
                                                                                            float[] fArr18 = new float[9];
                                                                                            fArr18[0] = f58;
                                                                                            fArr18[1] = f59;
                                                                                            fArr18[2] = 0.0f;
                                                                                            fArr18[c4] = f60;
                                                                                            fArr18[4] = f61;
                                                                                            fArr18[5] = 0.0f;
                                                                                            fArr18[i26] = f62;
                                                                                            fArr18[7] = f63;
                                                                                            fArr18[8] = f5;
                                                                                            list5 = list3;
                                                                                            fArr6 = fArr18;
                                                                                            str = this.wDcZsq;
                                                                                            if (fArr6 != null) {
                                                                                                this.wDcZsq = wrzndvw.f6rOkeW;
                                                                                            }
                                                                                            if (wrzndvw.AAWjF6fH == null) {
                                                                                                DataModel_i21 = UI_i9;
                                                                                            }
                                                                                            if (!pE6DD.VqSO4Lt(wrzndvw)) {
                                                                                                BR5hKZl9 bR5hKZl99 = wrzndvw.ul9uLJUM;
                                                                                                if ((bR5hKZl99 instanceof FLGIkr) || (bR5hKZl99 instanceof bDB2c) || (bR5hKZl99 instanceof osrqzj57)) {
                                                                                                    k2Ltq f6rOkeW9 = wrzndvw.f6rOkeW();
                                                                                                    float whjgU11 = f6rOkeW9.whjgU();
                                                                                                    float f6rOkeW10 = f6rOkeW9.f6rOkeW();
                                                                                                    if (f6rOkeW10 < 0.001f) {
                                                                                                        f6rOkeW10 = 0.001f;
                                                                                                    }
                                                                                                    f = Float.valueOf(whjgU11 / f6rOkeW10);
                                                                                                }
                                                                                            }
                                                                                            boolean z6 = bR5hKZl98 instanceof uPkbNEF;
                                                                                            final List list17 = list16;
                                                                                            final yNf4kkN ynf4kkn4 = ynf4kkn3;
                                                                                            jSgGb72 = this;
                                                                                            jSgGb72.UhKhm3qDn(list5, ynjcihk5, dSuqhX9, fArr5, i2, GzHHoVv2, u8KyugD, DataModel_i21, f, z6, udFZ2CUi, list4, fArr6, this.UgSSdblux.ADIKda(wrzndvw, map, list5, list, j, j2, map2, map3, map4), wrzndvw.f6rOkeW, wDlSSn, new dLG4I() { // from class: ueDnRI
                                                                                                @Override // defpackage.dLG4I
                                                                                                public final Object invoke(Object obj8) {
                                                                                                    DataModel_yluye yluyeVar4 = DataModel_yluye.this;
                                                                                                    yNf4kkN ynf4kkn5 = ynf4kkn4;
                                                                                                    Map map8 = map;
                                                                                                    wrznDVW wrzndvw9 = wrzndvw;
                                                                                                    GLRender_JSgGb7 jSgGb75 = this;
                                                                                                    float[] fArr19 = fArr;
                                                                                                    long j5 = j;
                                                                                                    long j6 = j3;
                                                                                                    int i29 = i;
                                                                                                    List list18 = list17;
                                                                                                    boolean z7 = r13;
                                                                                                    DSuqhX dSuqhX10 = (DSuqhX) obj8;
                                                                                                    if (yluyeVar4 == null || ynf4kkn5 == null) {
                                                                                                        jSgGb75.w1oFEcp8(i29, j5, j6, wrzndvw9, dSuqhX10, list18, map8, fArr19);
                                                                                                    } else {
                                                                                                        m9fuUr m9fuur7 = (m9fuUr) map8.get(wrzndvw9.f6rOkeW);
                                                                                                        if (m9fuur7 == null) {
                                                                                                            m9fuur7 = wrzndvw9.l844Z;
                                                                                                        }
                                                                                                        Trace.beginSection("kf:textMb");
                                                                                                        if (z7) {
                                                                                                            try {
                                                                                                                yluyeVar4 = new DataModel_yluye(m9fuur7, m9fuur7);
                                                                                                            } finally {
                                                                                                                Trace.endSection();
                                                                                                            }
                                                                                                        }
                                                                                                        jSgGb75.j8bBm6Bc(wrzndvw9, ynf4kkn5, map8, j5, fArr19, yluyeVar4, false, list18, z7 ? null : jSgGb75.ezDzCv6.rGxYDgGQl);
                                                                                                    }
                                                                                                    return RHta768t.f6rOkeW;
                                                                                                }
                                                                                            });
                                                                                            jSgGb72.wDcZsq = str;
                                                                                            return;
                                                                                        }
                                                                                        DataModel_i21 = 1;
                                                                                    }
                                                                                }
                                                                                nypg7 = null;
                                                                                if (nypg7 == null) {
                                                                                }
                                                                            }
                                                                            jSgGb72.UhKhm3qDn(list5, ynjcihk5, dSuqhX9, fArr5, i2, GzHHoVv2, u8KyugD, DataModel_i21, f, z6, udFZ2CUi, list4, fArr6, this.UgSSdblux.ADIKda(wrzndvw, map, list5, list, j, j2, map2, map3, map4), wrzndvw.f6rOkeW, wDlSSn, new dLG4I() { // from class: ueDnRI
                                                                                @Override // defpackage.dLG4I
                                                                                public final Object invoke(Object obj8) {
                                                                                    DataModel_yluye yluyeVar4 = DataModel_yluye.this;
                                                                                    yNf4kkN ynf4kkn5 = ynf4kkn4;
                                                                                    Map map8 = map;
                                                                                    wrznDVW wrzndvw9 = wrzndvw;
                                                                                    GLRender_JSgGb7 jSgGb75 = this;
                                                                                    float[] fArr19 = fArr;
                                                                                    long j5 = j;
                                                                                    long j6 = j3;
                                                                                    int i29 = i;
                                                                                    List list18 = list17;
                                                                                    boolean z7 = r13;
                                                                                    DSuqhX dSuqhX10 = (DSuqhX) obj8;
                                                                                    if (yluyeVar4 == null || ynf4kkn5 == null) {
                                                                                        jSgGb75.w1oFEcp8(i29, j5, j6, wrzndvw9, dSuqhX10, list18, map8, fArr19);
                                                                                    } else {
                                                                                        m9fuUr m9fuur7 = (m9fuUr) map8.get(wrzndvw9.f6rOkeW);
                                                                                        if (m9fuur7 == null) {
                                                                                            m9fuur7 = wrzndvw9.l844Z;
                                                                                        }
                                                                                        Trace.beginSection("kf:textMb");
                                                                                        if (z7) {
                                                                                            try {
                                                                                                yluyeVar4 = new DataModel_yluye(m9fuur7, m9fuur7);
                                                                                            } finally {
                                                                                                Trace.endSection();
                                                                                            }
                                                                                        }
                                                                                        jSgGb75.j8bBm6Bc(wrzndvw9, ynf4kkn5, map8, j5, fArr19, yluyeVar4, false, list18, z7 ? null : jSgGb75.ezDzCv6.rGxYDgGQl);
                                                                                    }
                                                                                    return RHta768t.f6rOkeW;
                                                                                }
                                                                            });
                                                                            jSgGb72.wDcZsq = str;
                                                                            return;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            String str5 = str;
                                                                            jSgGb72.wDcZsq = str5;
                                                                            throw th;
                                                                        }
                                                                        UI_i9 = 0;
                                                                        list5 = list3;
                                                                        fArr6 = null;
                                                                        str = this.wDcZsq;
                                                                        if (fArr6 != null) {
                                                                        }
                                                                        if (wrzndvw.AAWjF6fH == null) {
                                                                        }
                                                                        if (!pE6DD.VqSO4Lt(wrzndvw)) {
                                                                        }
                                                                        boolean z62 = bR5hKZl98 instanceof uPkbNEF;
                                                                        final List list172 = list16;
                                                                        final yNf4kkN ynf4kkn42 = ynf4kkn3;
                                                                        jSgGb72 = this;
                                                                    }
                                                                }
                                                                list4 = null;
                                                                if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                                                }
                                                            }
                                                            u8KyugD = null;
                                                            if (!list3.isEmpty()) {
                                                            }
                                                            BR5hKZl9 bR5hKZl982 = bR5hKZl93;
                                                            int i262 = Ads_i8;
                                                            if (list2 != null) {
                                                                f6rOkeW = wrzndvw.f6rOkeW();
                                                                if (f6rOkeW.whjgU() > TimelineKeyframeEngine.ezDzCv6) {
                                                                    Nz1TwXGk = EffectDef_rFNUJbAal.Nz1TwXGk(list2, this.l844Z.ADIKda(this.ezDzCv6.QVd7WzeM(wrzndvw, map, fArr)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW());
                                                                    if (Nz1TwXGk == null) {
                                                                    }
                                                                    list4 = Nz1TwXGk;
                                                                    if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                                                    }
                                                                }
                                                            }
                                                            list4 = null;
                                                            if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                                            }
                                                        } else {
                                                            float[] fArr19 = fArr3;
                                                            f5 = f6;
                                                            u8KyugD2 = new U8KyugD(fArr7, k2ltq.whjgU(), k2ltq.f6rOkeW(), fArr19, f11, f12, f13, f10);
                                                            fArr5 = fArr19;
                                                            if (u8KyugD2 != null) {
                                                            }
                                                            u8KyugD = null;
                                                            if (!list3.isEmpty()) {
                                                            }
                                                            BR5hKZl9 bR5hKZl9822 = bR5hKZl93;
                                                            int i2622 = Ads_i8;
                                                            if (list2 != null) {
                                                            }
                                                            list4 = null;
                                                            if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    k2ltq = f6rOkeW7;
                                                    f10 = f6rOkeW8;
                                                    f11 = UI_f7;
                                                    f12 = Ads_f9;
                                                    f13 = f8;
                                                }
                                                fArr7 = null;
                                                if (fArr7 != null) {
                                                }
                                            }
                                        }
                                        fArr5 = fArr3;
                                        f5 = f6;
                                        Ads_i8 = 6;
                                        u8KyugD2 = null;
                                        if (u8KyugD2 != null) {
                                        }
                                        u8KyugD = null;
                                        if (!list3.isEmpty()) {
                                        }
                                        BR5hKZl9 bR5hKZl98222 = bR5hKZl93;
                                        int i26222 = Ads_i8;
                                        if (list2 != null) {
                                        }
                                        list4 = null;
                                        if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                        }
                                    } else {
                                        f5 = f3;
                                        fArr5 = fArr3;
                                    }
                                    Ads_i8 = 6;
                                    u8KyugD = null;
                                    if (!list3.isEmpty()) {
                                    }
                                    BR5hKZl9 bR5hKZl982222 = bR5hKZl93;
                                    int i262222 = Ads_i8;
                                    if (list2 != null) {
                                    }
                                    list4 = null;
                                    if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                    }
                                }
                                f3 = 1.0f;
                                j8bBm6Bc = 1.0f;
                                f4 = j8bBm6Bc;
                                if (xuhRWx0Hg.VqSO4Lt(list3)) {
                                }
                                f5 = f3;
                                fArr5 = fArr3;
                                Ads_i8 = 6;
                                u8KyugD = null;
                                if (!list3.isEmpty()) {
                                }
                                BR5hKZl9 bR5hKZl9822222 = bR5hKZl93;
                                int i2622222 = Ads_i8;
                                if (list2 != null) {
                                }
                                list4 = null;
                                if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                                }
                            }
                        }
                        f3 = 1.0f;
                        f4 = 1.0f;
                        if (xuhRWx0Hg.VqSO4Lt(list3)) {
                        }
                        f5 = f3;
                        fArr5 = fArr3;
                        Ads_i8 = 6;
                        u8KyugD = null;
                        if (!list3.isEmpty()) {
                        }
                        BR5hKZl9 bR5hKZl98222222 = bR5hKZl93;
                        int i26222222 = Ads_i8;
                        if (list2 != null) {
                        }
                        list4 = null;
                        if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                        }
                    } else {
                        dSuqhX = dSuqhX7;
                        j9QzZ = j9QzZ2;
                        i2 = i19;
                        wDlSSn = null;
                        c2 = 3;
                        i3 = 1;
                    }
                }
                wDlSSn = null;
                if (wrzndvw.ul9uLJUM instanceof uPkbNEF) {
                }
                if (bR5hKZl95 instanceof yNf4kkN) {
                }
                if (i5 != 0) {
                    if (f6rOkeW2 != null) {
                    }
                    dSuqhX2 = null;
                    if (dSuqhX2 == null) {
                    }
                }
                yluyeVar = null;
                if (yluyeVar == null) {
                }
                ynf4kkn2 = ynf4kkn;
                yluyeVar2 = yluyeVar;
                int i212 = i3;
                bR5hKZl92 = bR5hKZl9;
                char c42 = c2;
                FvZMtrYmJ GzHHoVv22 = GzHHoVv(wrzndvw, appendLayerStyleEffects, map, j, j3, dSuqhX);
                if (!this.UgSSdblux.IexGxNR.isEmpty()) {
                }
                DSuqhX dSuqhX92 = f6rOkeW2;
                udFZ2CUi = this.UgSSdblux.udFZ2CUi(wrzndvw, appendLayerStyleEffects, map, fArr, list, j, j3, map4);
                if (appendLayerStyleEffects.isEmpty()) {
                }
                ETXmI = this.ezDzCv6.ETXmI(wrzndvw, map, fArr);
                if (UI_s6jImW7A.LyrUgTu(wrzndvw)) {
                    k2Ltq f6rOkeW42 = wrzndvw.f6rOkeW();
                    m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                    if (m9fuur == null) {
                    }
                    m9fuUr m9fuur52 = m9fuur;
                    if (wrzndvw.ETXmI) {
                    }
                    float[] fArr102 = bZnQgG;
                    ETXmI = Arrays.copyOf(ETXmI, ETXmI.length);
                    float[] fArr112 = new float[4];
                    float[][] fArr122 = xuhRWx0Hg.Iae6nVod2;
                    i7 = i4;
                    while (i7 < i6) {
                    }
                }
                fArr2 = ETXmI;
                if (yluyeVar2 != null) {
                }
                ynf4kkn3 = ynf4kkn2;
                r13 = i4;
                if (i5 == 0) {
                }
                fArr3 = fArr2;
                wrzndvw2 = wrzndvw;
                jSgGb7 = this;
                list3 = appendLayerStyleEffects;
                j4 = j;
                bR5hKZl93 = bR5hKZl92;
                fArr4 = fArr;
                ynjcihk5 = null;
                GLRender_lntaN lntan42 = jSgGb7.UgSSdblux;
                fArr3.getClass();
                if (udFZ2CUi != null) {
                    f14 = (Float) xke4AdRM.whjgU.get("sharp");
                    if ((f14 == null ? f14.floatValue() : 0.0f) >= 0.5f) {
                    }
                }
                f3 = 1.0f;
                f4 = 1.0f;
                if (xuhRWx0Hg.VqSO4Lt(list3)) {
                }
                f5 = f3;
                fArr5 = fArr3;
                Ads_i8 = 6;
                u8KyugD = null;
                if (!list3.isEmpty()) {
                }
                BR5hKZl9 bR5hKZl982222222 = bR5hKZl93;
                int i262222222 = Ads_i8;
                if (list2 != null) {
                }
                list4 = null;
                if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
                }
            }
            i4 = 0;
            if (wrzndvw.ul9uLJUM instanceof uPkbNEF) {
            }
            if (bR5hKZl95 instanceof yNf4kkN) {
            }
            if (i5 != 0) {
            }
            yluyeVar = null;
            if (yluyeVar == null) {
            }
            ynf4kkn2 = ynf4kkn;
            yluyeVar2 = yluyeVar;
            int i2122 = i3;
            bR5hKZl92 = bR5hKZl9;
            char c422 = c2;
            FvZMtrYmJ GzHHoVv222 = GzHHoVv(wrzndvw, appendLayerStyleEffects, map, j, j3, dSuqhX);
            if (!this.UgSSdblux.IexGxNR.isEmpty()) {
            }
            DSuqhX dSuqhX922 = f6rOkeW2;
            udFZ2CUi = this.UgSSdblux.udFZ2CUi(wrzndvw, appendLayerStyleEffects, map, fArr, list, j, j3, map4);
            if (appendLayerStyleEffects.isEmpty()) {
            }
            ETXmI = this.ezDzCv6.ETXmI(wrzndvw, map, fArr);
            if (UI_s6jImW7A.LyrUgTu(wrzndvw)) {
            }
            fArr2 = ETXmI;
            if (yluyeVar2 != null) {
            }
            ynf4kkn3 = ynf4kkn2;
            r13 = i4;
            if (i5 == 0) {
            }
            fArr3 = fArr2;
            wrzndvw2 = wrzndvw;
            jSgGb7 = this;
            list3 = appendLayerStyleEffects;
            j4 = j;
            bR5hKZl93 = bR5hKZl92;
            fArr4 = fArr;
            ynjcihk5 = null;
            GLRender_lntaN lntan422 = jSgGb7.UgSSdblux;
            fArr3.getClass();
            if (udFZ2CUi != null) {
            }
            f3 = 1.0f;
            f4 = 1.0f;
            if (xuhRWx0Hg.VqSO4Lt(list3)) {
            }
            f5 = f3;
            fArr5 = fArr3;
            Ads_i8 = 6;
            u8KyugD = null;
            if (!list3.isEmpty()) {
            }
            BR5hKZl9 bR5hKZl9822222222 = bR5hKZl93;
            int i2622222222 = Ads_i8;
            if (list2 != null) {
            }
            list4 = null;
            if ((list4 != null ? (J9QzZ) BVWVeKmIb.mGCpGuKJ(list4) : null) == j9QzZ) {
            }
        }
    }

    public final boolean vw9q9qHLp(String str, Map map) {
        Object obj;
        List list = (List) map.get(str);
        if (list == null) {
            return false;
        }
        Iterator it = this.ezDzCv6.K9OlLG.iterator();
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
        if (wrzndvw == null || (wrzndvw.ul9uLJUM instanceof xnXlp)) {
            return false;
        }
        pE6DD.VqSO4Lt(wrzndvw);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (Timeline_vOY1MgJ.JDp16((Xke4AdRM) obj2)) {
                arrayList.add(obj2);
            }
        }
        return !arrayList.isEmpty();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:203|(2:206|(19:208|(1:210)(2:275|(1:277)(1:(1:279)(1:280)))|211|(1:213)(1:274)|214|(1:216)(1:273)|217|(10:219|(1:221)|222|(1:224)|225|(1:227)|228|(1:230)|231|(1:233))(1:272)|234|(1:236)|237|(6:239|(1:241)|242|(1:244)|245|(1:247))|248|249|250|526|(1:260)(1:265)|(1:262)(1:264)|263))|281|(0)(0)|211|(0)(0)|214|(0)(0)|217|(0)(0)|234|(0)|237|(0)|248|249|250|526) */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0676, code lost:
    
        r2.ul9uLJUM.ADIKda(UI_r6.UgSSdblux(r2, r59, r4, r55, r8), new defpackage.ADtrlR9(25));
        r3 = r59;
        r1 = UI_r6;
        r0 = r25;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x088f, code lost:
    
        if (r9 == 0) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x05f8, code lost:
    
        if (r5 < r8) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:643:0x0c55, code lost:
    
        if (defpackage.Graphics_k91.JDp16(r59) != false) goto L597;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x0c57, code lost:
    
        if (UI_r60 != null) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x0c5d, code lost:
    
        if (r53.ezDzCv6.udFZ2CUi == null) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x0c63, code lost:
    
        if (jaf6vzc1U(r59, r55) != false) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x0c69, code lost:
    
        if (defpackage.UI_s6jImW7A.LyrUgTu(r59) != false) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x0c6b, code lost:
    
        r53.pCMOplmOO.ezDzCv6(r59, r2, r62, r55, r63, r57, r54, r61, Float.NaN, Float.NaN);
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x0c80, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x0c81, code lost:
    
        ABtCvv(r54, r55, r57, r59, UI_r60, r61, r62, r63);
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0c84, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0527 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0b5f  */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0909  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0603  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w1oFEcp8(int i, long j, long j2, wrznDVW wrzndvw, DSuqhX dSuqhX, List list, Map map, float[] fArr) {
        o4BJX o4bjx;
        long j3;
        int i2;
        int i3;
        int i4;
        GLRender_DoSOwRon doSOwRon;
        GLRender_qcMlACWN qcmlacwn;
        wrznDVW wrzndvw2;
        boolean Ads_z;
        wd8jH wd8jh;
        boolean z2;
        int i5;
        long j4;
        float[] fArr2;
        long j5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        boolean z3;
        long j6;
        o4BJX o4bjx2;
        wrznDVW wrzndvw3;
        int i10;
        char c;
        char c2;
        int WfEYtijf;
        GLRender_qcMlACWN qcmlacwn2;
        wd8jH wd8jh2;
        FLGIkr fLGIkr;
        m9fuUr m9fuur;
        int UwABhz;
        float f;
        float[] bZnQgG;
        ArrayList arrayList;
        m9fuUr m9fuur2;
        float f2;
        float f3;
        FloatBuffer floatBuffer;
        ArrayList arrayList2;
        Voy7nJ yAWRFT8N;
        int i11;
        ArrayList arrayList3;
        GLRender_DoSOwRon doSOwRon2;
        int i12;
        GLRender_qcMlACWN qcmlacwn3;
        wd8jH wd8jh3;
        DSuqhX dSuqhX2;
        float f4;
        float f5;
        ArrayList arrayList4;
        int i13;
        FloatBuffer floatBuffer2;
        boolean EdgpIq;
        FloatBuffer floatBuffer3;
        ArrayList arrayList5;
        GLRender_hcmnrU0q hcmnru0q;
        boolean Ads_z4;
        String str;
        UK0x5 uK0x5;
        boolean z5;
        HashSet hashSet;
        boolean z6;
        int i14;
        m9fuUr m9fuur3;
        LPY1tlpd u7AVZt5;
        DataModel_yluye yluyeVar;
        DataModel_yluye yluyeVar2;
        PoseTrack_gUo9vfan guo9vfan;
        ixiNe ixine;
        wrzndvw.getClass();
        fArr.getClass();
        map.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        List list2 = null;
        if (bR5hKZl9 instanceof uPkbNEF) {
            uPkbNEF upkbnef = (uPkbNEF) bR5hKZl9;
            GLRender_qcMlACWN qcmlacwn4 = (GLRender_qcMlACWN) this.ETXmI.ADIKda;
            m9fuUr m9fuur4 = (m9fuUr) map.get(wrzndvw.f6rOkeW);
            if (m9fuur4 == null) {
                m9fuur4 = wrzndvw.l844Z;
            }
            m9fuUr m9fuur5 = m9fuur4;
            float f6 = qcmlacwn4.ezDzCv6.f6rOkeW.f6rOkeW;
            float UI_f7 = qcmlacwn4.ezDzCv6.f6rOkeW.whjgU;
            lfMxK lfEweIeJ = qcmlacwn4.lfEweIeJ(wrzndvw, j);
            if (lfEweIeJ == null) {
                lfEweIeJ = new lfMxK(upkbnef.f6rOkeW, false, 30);
            }
            if (lfEweIeJ.l844Z != null) {
                qcmlacwn4.wZgCypW.jFnKp(wrzndvw, "shape source unsupported");
                if (qcmlacwn4.wZgCypW.wG8XtF || qcmlacwn4.ezDzCv6.ABtCvv || qcmlacwn4.ezDzCv6.s58UT5AXy) {
                    throw new j1bB5(lfEweIeJ.l844Z, 0);
                }
                UI_l9NrQ9 l9nrq9 = qcmlacwn4.LjzdkTaiR;
                if (l9nrq9 != null) {
                    l9nrq9.f6rOkeW();
                    return;
                }
                return;
            }
            if (!lfEweIeJ.ezDzCv6) {
                qcmlacwn4.wZgCypW.jFnKp(wrzndvw, "shape source loading");
                if (qcmlacwn4.wZgCypW.wG8XtF || qcmlacwn4.ezDzCv6.ABtCvv || qcmlacwn4.ezDzCv6.s58UT5AXy) {
                    return;
                }
            }
            PoseTrack_gUo9vfan guo9vfan2 = lfEweIeJ.f6rOkeW;
            BC2Y2x bC2Y2x = new BC2Y2x(f6, UI_f7, qcmlacwn4.ezDzCv6.l844Z);
            int UwABhz2 = qcmlacwn4.JDp16.UwABhz(wrzndvw, m9fuUr.ETXmI, j, (f6 / 2.0f) + bC2Y2x.whjgU, (UI_f7 / 2.0f) + bC2Y2x.ezDzCv6, bC2Y2x.ul9uLJUM, bC2Y2x.l844Z);
            if (UwABhz2 < 0) {
                return;
            }
            GLRender_qcMlACWN qcmlacwn5 = qcmlacwn4;
            DPBdyMu JDp16 = qcmlacwn5.JDp16(wrzndvw, guo9vfan2, m9fuur5, qcmlacwn4.ezDzCv6.whjgU, j);
            wrznDVW wrzndvw4 = wrzndvw;
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            Map map2 = qcmlacwn5.ezDzCv6.rj2oTU;
            String str2 = wrzndvw4.f6rOkeW;
            boolean containsKey = map2.containsKey(str2);
            float layerShutterForRenderer = MotionBlurLayerManager.getLayerShutterForRenderer(qcmlacwn5, str2);
            xuhRWx0Hg xuhrwx0hg = qcmlacwn5.ezDzCv6;
            boolean z7 = xuhrwx0hg.jaf6vzc1U > 0;
            if (!containsKey || layerShutterForRenderer <= TimelineKeyframeEngine.ezDzCv6 || z7 || (yluyeVar = (DataModel_yluye) xuhrwx0hg.rj2oTU.get(wrzndvw4.f6rOkeW)) == null || (yluyeVar2 = qcmlacwn5.ezDzCv6.O6GpiiET) == null) {
                m9fuur3 = m9fuur5;
            } else {
                xuhRWx0Hg xuhrwx0hg2 = qcmlacwn5.ezDzCv6;
                DataModel_yluye yluyeVar3 = xuhrwx0hg2.w1oFEcp8 == 0 ? xuhrwx0hg2.rGxYDgGQl : null;
                m9fuur3 = m9fuur5;
                List<s7imT48h> IlzY9q = EffectDef_IbZHUkiv.IlzY9q(((Number) yluyeVar2.ADIKda).longValue(), ((Number) yluyeVar2.AAWjF6fH).longValue(), qcmlacwn5.wZgCypW.wG8XtF || qcmlacwn5.ezDzCv6.ABtCvv || qcmlacwn5.ezDzCv6.s58UT5AXy);
                ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(IlzY9q, 10));
                for (s7imT48h s7imt48h : IlzY9q) {
                    lfMxK lfEweIeJ2 = qcmlacwn5.lfEweIeJ(wrzndvw4, s7imt48h.f6rOkeW);
                    if (lfEweIeJ2 != null && !lfEweIeJ2.ezDzCv6) {
                        qcmlacwn5.wZgCypW.jFnKp(wrzndvw4, "shape shutter source loading");
                    }
                    if (lfEweIeJ2 == null || (guo9vfan = lfEweIeJ2.f6rOkeW) == null) {
                        BR5hKZl9 bR5hKZl92 = wrzndvw4.ul9uLJUM;
                        bR5hKZl92.getClass();
                        guo9vfan = ((uPkbNEF) bR5hKZl92).f6rOkeW;
                    }
                    if (yluyeVar3 != null) {
                        ixiNe ixine2 = ixiNe.ADIKda;
                        ixine = EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar3.ADIKda, (ixiNe) yluyeVar3.AAWjF6fH, MotionBlurLayerManager.unscaleSampleFrac(qcmlacwn5, wrzndvw4, s7imt48h.whjgU));
                    } else {
                        ixine = qcmlacwn5.ezDzCv6.whjgU;
                    }
                    m9fuUr m9fuur6 = (m9fuUr) yluyeVar.ADIKda;
                    m9fuUr m9fuur7 = (m9fuUr) yluyeVar.AAWjF6fH;
                    float f8 = s7imt48h.whjgU;
                    m9fuur6.getClass();
                    m9fuur7.getClass();
                    DataModel_yluye yluyeVar4 = yluyeVar3;
                    wrznDVW wrzndvw5 = wrzndvw4;
                    qcmlacwn5 = qcmlacwn5;
                    wrzndvw4 = wrzndvw5;
                    arrayList6.add(qcmlacwn5.JDp16(wrzndvw5, guo9vfan, PoseTrack_fr1.wZgCypW(m9fuur6, m9fuur7, f8), ixine, s7imt48h.f6rOkeW));
                    yluyeVar3 = yluyeVar4;
                }
                isrlw8zyg = arrayList6;
            }
            qcmlacwn5.ETXmI.getClass();
            if (isrlw8zyg.isEmpty()) {
                GLRender_q04aYW rDKpR1 = qcmlacwn5.rDKpR1();
                float[] fArr3 = JDp16.whjgU;
                xuhRWx0Hg xuhrwx0hg3 = qcmlacwn5.ezDzCv6;
                int i15 = xuhrwx0hg3.UgSSdblux;
                int i16 = i15 < 1 ? 1 : i15;
                int i17 = xuhrwx0hg3.HFMOOd6dn;
                u7AVZt5 = GLRender_q04aYW.LjzdkTaiR(rDKpR1, guo9vfan2, fArr3, i16, i17 < 1 ? 1 : i17, bC2Y2x.whjgU, bC2Y2x.ezDzCv6, bC2Y2x.ul9uLJUM, bC2Y2x.l844Z, JDp16.ul9uLJUM, qcmlacwn5.AAWjF6fH, qcmlacwn5.wZgCypW.wG8XtF || qcmlacwn5.ezDzCv6.ABtCvv || qcmlacwn5.ezDzCv6.s58UT5AXy, JDp16.ezDzCv6, JDp16.l844Z, JDp16.UgSSdblux, 0, null, false, 114688);
            } else {
                GLRender_q04aYW rDKpR12 = qcmlacwn5.rDKpR1();
                xuhRWx0Hg xuhrwx0hg4 = qcmlacwn5.ezDzCv6;
                int i18 = xuhrwx0hg4.UgSSdblux;
                int i19 = i18 < 1 ? 1 : i18;
                int i20 = xuhrwx0hg4.HFMOOd6dn;
                u7AVZt5 = rDKpR12.u7AVZt5(JDp16, isrlw8zyg, i19, i20 < 1 ? 1 : i20, bC2Y2x, qcmlacwn5.AAWjF6fH, qcmlacwn5.wZgCypW.wG8XtF || qcmlacwn5.ezDzCv6.ABtCvv || qcmlacwn5.ezDzCv6.s58UT5AXy);
            }
            if (u7AVZt5 == null) {
                qcmlacwn5.wZgCypW.jFnKp(wrzndvw4, "model loading");
                return;
            }
            float Ads_f9 = m9fuur3.UgSSdblux * (dSuqhX != null ? dSuqhX.whjgU : 1.0f);
            gRCyGQy grcygqy = qcmlacwn5.K9OlLG;
            GLRender_DoSOwRon doSOwRon3 = grcygqy.UgSSdblux;
            if (doSOwRon3 == null) {
                return;
            }
            if (dSuqhX == null || dSuqhX.f6rOkeW == 0 || dSuqhX.ezDzCv6 <= TimelineKeyframeEngine.ezDzCv6) {
                GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn5, doSOwRon3, u7AVZt5.f6rOkeW, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn5.VqSO4Lt.AAWjF6fH, Ads_f9, GLRender_yePm35I.ezDzCv6, UwABhz2, Token.CATCH);
                return;
            }
            GLRender_DoSOwRon doSOwRon4 = grcygqy.rj2oTU;
            int DataModel_i21 = u7AVZt5.f6rOkeW;
            float[] fArr4 = {2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f};
            GLRender_GX4rmNf gX4rmNf = qcmlacwn5.VqSO4Lt;
            gX4rmNf.ul9uLJUM(doSOwRon4, 3553, DataModel_i21, fArr4, gX4rmNf.AAWjF6fH, Ads_f9, GLRender_yePm35I.ezDzCv6, dSuqhX, null, UwABhz2);
            return;
        }
        if (!(bR5hKZl9 instanceof FLGIkr)) {
            if (bR5hKZl9 instanceof bDB2c) {
                udFZ2CUi(wrzndvw, (bDB2c) bR5hKZl9, map, j, fArr, dSuqhX, list);
                return;
            }
            if (!(bR5hKZl9 instanceof yNf4kkN)) {
                if (xuhRWx0Hg.ADIKda(bR5hKZl9)) {
                    ABtCvv(i, j, j2, wrzndvw, dSuqhX, list, map, fArr);
                    return;
                }
                return;
            }
            yNf4kkN ynf4kkn = (yNf4kkN) bR5hKZl9;
            List list3 = ynf4kkn.LyrUgTu;
            if (list3 == null || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (((Timeline_xsf5Ve8AE) it.next()).ul9uLJUM) {
                        break;
                    }
                }
            }
        } else {
            FLGIkr fLGIkr2 = (FLGIkr) bR5hKZl9;
            GLRender_qcMlACWN qcmlacwn6 = (GLRender_qcMlACWN) this.QVd7WzeM.AAWjF6fH;
            GLRender_DoSOwRon doSOwRon5 = qcmlacwn6.K9OlLG.wZgCypW;
            if (doSOwRon5 == null) {
                return;
            }
            wd8jH VqSO4Lt = qcmlacwn6.VqSO4Lt(qcmlacwn6.ezDzCv6.ABtCvv ? qcmlacwn6.j8bBm6Bc : qcmlacwn6.rDKpR1, wrzndvw.f6rOkeW, fLGIkr2);
            boolean z8 = VqSO4Lt.ul9uLJUM.nccOKIk2y;
            xuhRWx0Hg xuhrwx0hg5 = qcmlacwn6.ezDzCv6;
            if (z8) {
                if (!xuhrwx0hg5.ABtCvv) {
                    String str3 = wrzndvw.f6rOkeW;
                    if (VqSO4Lt.ul9uLJUM.efpUr) {
                        HashMap hashMap = qcmlacwn6.rDKpR1;
                        if (hashMap.isEmpty()) {
                            i14 = 0;
                        } else {
                            int i22 = 0;
                            for (Map.Entry entry : hashMap.entrySet()) {
                                if (!((wd8jH) entry.getValue()).ul9uLJUM.nccOKIk2y && !((wd8jH) entry.getValue()).ul9uLJUM.ul9uLJUM) {
                                    i22++;
                                }
                            }
                            i14 = i22;
                        }
                        if (i14 < 1) {
                            i14 = 1;
                        }
                        if (i14 < qcmlacwn6.BeCsUfuE) {
                            qcmlacwn6.BeCsUfuE = i14;
                            qcmlacwn6.HyZdy.clear();
                        }
                        Integer num = (Integer) qcmlacwn6.HyZdy.get(str3);
                        int intValue = (num != null ? num.intValue() : 0) + 1;
                        if (intValue <= 4) {
                            qcmlacwn6.HyZdy.put(str3, Integer.valueOf(intValue));
                            qcmlacwn6.jFnKp.add(str3);
                            qcmlacwn6.whjgU.f6rOkeW();
                            qcmlacwn6.wZgCypW.jFnKp(wrzndvw, "video session refused");
                            qcmlacwn6.wZgCypW.WfEYtijf = true;
                            return;
                        }
                    }
                }
                if (qcmlacwn6.ezDzCv6.ABtCvv || !qcmlacwn6.wZgCypW.wG8XtF) {
                    return;
                }
                String str4 = wrzndvw.f6rOkeW;
                if (qcmlacwn6.nxY6Wnl.contains(str4)) {
                    z5 = false;
                } else if (VqSO4Lt.ul9uLJUM.ul9uLJUM || !qcmlacwn6.DeqBrqJkz.contains(str4)) {
                    ibygrU ibygru = VqSO4Lt.ul9uLJUM.wG8XtF;
                    if (!VqSO4Lt.ul9uLJUM.ul9uLJUM && ibygru != null) {
                        List list4 = MediaCodec_DL0F56nYJ.f6rOkeW;
                        if (!MediaCodec_DL0F56nYJ.whjgU(ibygru.whjgU, ibygru.ezDzCv6, ibygru.f6rOkeW).isEmpty()) {
                            Ads_z4 = true;
                            String str5 = !Ads_z4 ? "reopening in software" : VqSO4Lt.ul9uLJUM.ul9uLJUM ? "drawn as nothing" : ibygru == null ? "drawn as nothing (Ads_no readable video track)" : "drawn as nothing (Ads_no software decoder)";
                            str = VqSO4Lt.ul9uLJUM.YjE2wtb2;
                            uK0x5 = VqSO4Lt.ul9uLJUM.wDcZsq;
                            boolean z9 = VqSO4Lt.ul9uLJUM.ul9uLJUM;
                            StringBuilder sb = new StringBuilder();
                            sb.append(uK0x5 == null ? uK0x5.f6rOkeW : "?");
                            sb.append(" failed");
                            sb.append(!z9 ? " [software retry]" : " [default decoder]");
                            if (ibygru == null) {
                                sb.append(' ');
                                sb.append(ibygru.f6rOkeW);
                                sb.append(' ');
                                sb.append(ibygru.whjgU);
                                sb.append('x');
                                sb.append(ibygru.ezDzCv6);
                                Float f10 = ibygru.ul9uLJUM;
                                if (f10 != null) {
                                    float floatValue = f10.floatValue();
                                    sb.append(" @");
                                    sb.append(Math.round(floatValue * 100.0f) / 100.0d);
                                }
                                Integer num2 = ibygru.l844Z;
                                if (num2 != null) {
                                    int intValue2 = num2.intValue();
                                    sb.append(" profile=");
                                    sb.append(intValue2);
                                }
                                Integer num3 = ibygru.UgSSdblux;
                                if (num3 != null) {
                                    int intValue3 = num3.intValue();
                                    sb.append(" level=");
                                    sb.append(intValue3);
                                }
                                Integer num4 = ibygru.HFMOOd6dn;
                                if (num4 != null) {
                                    int intValue4 = num4.intValue();
                                    sb.append(" transfer=");
                                    sb.append(intValue4);
                                }
                                Integer num5 = ibygru.pCMOplmOO;
                                if (num5 != null) {
                                    int intValue5 = num5.intValue();
                                    sb.append(" standard=");
                                    sb.append(intValue5);
                                }
                            } else {
                                sb.append(" (Ads_no video track read)");
                            }
                            sb.append(" decoder=");
                            if (str == null) {
                                str = "none opened";
                            }
                            sb.append(str);
                            if (uK0x5 != null) {
                                sb.append(' ');
                                sb.append(uK0x5.whjgU);
                                Integer num6 = uK0x5.ezDzCv6;
                                if (num6 != null) {
                                    int intValue6 = num6.intValue();
                                    sb.append(" code=");
                                    sb.append(intValue6);
                                }
                                String str6 = uK0x5.ul9uLJUM;
                                if (str6 != null) {
                                    sb.append(" diag=");
                                    sb.append(FrFCZD.DVehOvVpO(80, str6));
                                }
                                if (uK0x5.l844Z) {
                                    sb.append(" (Ads_no codec instance)");
                                }
                            }
                            sb.append(" -> ");
                            sb.append(str5);
                            String DVehOvVpO = FrFCZD.DVehOvVpO(400, sb.toString());
                            HashSet hashSet2 = jsGAsd.f6rOkeW;
                            hashSet = jsGAsd.ul9uLJUM;
                            synchronized (hashSet) {
                                if (hashSet.size() < 6) {
                                    z6 = hashSet.add(DVehOvVpO);
                                }
                            }
                            if (z6) {
                                p2R7XI.f6rOkeW().whjgU(new GWv0u(DVehOvVpO, 0));
                            }
                            if (Ads_z4) {
                                qcmlacwn6.DeqBrqJkz.add(str4);
                                qcmlacwn6.whjgU.f6rOkeW();
                            } else {
                                qcmlacwn6.nxY6Wnl.add(str4);
                                qcmlacwn6.udFZ2CUi.remove(str4);
                            }
                            z5 = Ads_z4;
                        }
                    }
                    Ads_z4 = false;
                    if (!Ads_z4) {
                    }
                    str = VqSO4Lt.ul9uLJUM.YjE2wtb2;
                    uK0x5 = VqSO4Lt.ul9uLJUM.wDcZsq;
                    boolean z92 = VqSO4Lt.ul9uLJUM.ul9uLJUM;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(uK0x5 == null ? uK0x5.f6rOkeW : "?");
                    sb2.append(" failed");
                    sb2.append(!z92 ? " [software retry]" : " [default decoder]");
                    if (ibygru == null) {
                    }
                    sb2.append(" decoder=");
                    if (str == null) {
                    }
                    sb2.append(str);
                    if (uK0x5 != null) {
                    }
                    sb2.append(" -> ");
                    sb2.append(str5);
                    String DVehOvVpO2 = FrFCZD.DVehOvVpO(400, sb2.toString());
                    HashSet hashSet22 = jsGAsd.f6rOkeW;
                    hashSet = jsGAsd.ul9uLJUM;
                    synchronized (hashSet) {
                    }
                } else {
                    z5 = true;
                }
                if (z5) {
                    qcmlacwn6.wZgCypW.jFnKp(wrzndvw, "video decoder failed, reopening in software");
                    qcmlacwn6.wZgCypW.WfEYtijf = true;
                    return;
                }
                return;
            }
            long rGxYDgGQl = xuhrwx0hg5.rGxYDgGQl(wrzndvw, fLGIkr2, j);
            xuhRWx0Hg xuhrwx0hg6 = qcmlacwn6.ezDzCv6;
            o4BJX o4bjx3 = xuhrwx0hg6.efpUr;
            if (o4bjx3 == null || (o4bjx3.f6rOkeW <= TimelineKeyframeEngine.ezDzCv6 && !o4bjx3.ul9uLJUM)) {
                o4bjx3 = null;
            }
            VqSO4Lt.qLct9R1Ik = o4bjx3 != null;
            if (xuhrwx0hg6.Nz1TwXGk > 0) {
                o4bjx = o4bjx3;
                VqSO4Lt.efpUr = qcmlacwn6.rj2oTU.wZgCypW;
            } else {
                o4bjx = o4bjx3;
            }
            Trace.beginSection("kf:reverseRing");
            wd8jH wd8jh4 = VqSO4Lt;
            try {
                int Je7HgT = qcmlacwn6.Je7HgT(wd8jh4, wrzndvw, fLGIkr2, j, rGxYDgGQl);
                if (Je7HgT != 0 || qcmlacwn6.ezDzCv6.Nz1TwXGk <= 0 || fLGIkr2.AAWjF6fH != pbcfT.NONE || (hcmnru0q = wd8jh4.nccOKIk2y) == null) {
                    j3 = 0;
                    i2 = 0;
                } else {
                    long[] jArr = (long[]) hcmnru0q.l844Z;
                    long[] jArr2 = (long[]) hcmnru0q.UgSSdblux;
                    int length = jArr.length;
                    int i23 = -1;
                    j3 = 0;
                    for (int i24 = 0; i24 < length; i24++) {
                        long j7 = jArr[i24];
                        if (j7 >= 0 && j7 >= rGxYDgGQl && (i23 < 0 || j7 < jArr[i23])) {
                            i23 = i24;
                        }
                    }
                    if (i23 >= 0) {
                        if (jArr[i23] != rGxYDgGQl) {
                            long j8 = jArr2[i23];
                            if (j8 >= 0) {
                            }
                        }
                        i2 = i23 < 0 ? ((int[]) hcmnru0q.ul9uLJUM)[i23] : 0;
                    }
                    i23 = -1;
                    i2 = i23 < 0 ? ((int[]) hcmnru0q.ul9uLJUM)[i23] : 0;
                }
                if (Je7HgT != 0) {
                    doSOwRon = doSOwRon5;
                    i5 = Je7HgT;
                    i3 = i5;
                    i4 = i2;
                } else {
                    if (i2 == 0) {
                        i3 = Je7HgT;
                        i4 = i2;
                        wd8jh4.ul9uLJUM.ADIKda(qcmlacwn6.UgSSdblux(wd8jh4, wrzndvw, fLGIkr2, j, rGxYDgGQl), new ADtrlR9(24));
                        if (qcmlacwn6.ezDzCv6.Nz1TwXGk > 0) {
                            long uptimeMillis = 100 + SystemClock.uptimeMillis();
                            wrznDVW wrzndvw6 = wrzndvw;
                            while (!qcmlacwn6.tbvUv(wd8jh4, wrzndvw6, fLGIkr2, j, rGxYDgGQl) && !wd8jh4.ul9uLJUM.nccOKIk2y && SystemClock.uptimeMillis() < uptimeMillis) {
                                qcmlacwn6.wG8XtF(wd8jh4);
                                if (qcmlacwn6.tbvUv(wd8jh4, wrzndvw, fLGIkr2, j, rGxYDgGQl)) {
                                    break;
                                }
                                synchronized (wd8jh4.QVd7WzeM) {
                                    try {
                                        doSOwRon = doSOwRon5;
                                        qcmlacwn = qcmlacwn6;
                                    } catch (InterruptedException unused) {
                                        doSOwRon = doSOwRon5;
                                        qcmlacwn = qcmlacwn6;
                                    }
                                    try {
                                        wd8jh4.QVd7WzeM.wait(5L);
                                    } catch (InterruptedException unused2) {
                                        wrzndvw2 = wrzndvw;
                                        if (i <= 0) {
                                        }
                                        if (wd8jh4.ul9uLJUM.HFMOOd6dn) {
                                        }
                                        wrznDVW wrzndvw7 = wrzndvw2;
                                        GLRender_qcMlACWN qcmlacwn7 = qcmlacwn;
                                        qcmlacwn7.wZgCypW.jFnKp(wrzndvw7, "video Ads_no frame");
                                        qcmlacwn7.wZgCypW.WfEYtijf = true;
                                        return;
                                    }
                                }
                                if (i <= 0) {
                                    qcmlacwn.wG8XtF(wd8jh4);
                                }
                                if (wd8jh4.ul9uLJUM.HFMOOd6dn || wd8jh4.AAWjF6fH.get() == 0) {
                                    wrznDVW wrzndvw72 = wrzndvw2;
                                    GLRender_qcMlACWN qcmlacwn72 = qcmlacwn;
                                    qcmlacwn72.wZgCypW.jFnKp(wrzndvw72, "video Ads_no frame");
                                    qcmlacwn72.wZgCypW.WfEYtijf = true;
                                    return;
                                }
                                if (!qcmlacwn.HyZdy.isEmpty()) {
                                    qcmlacwn.HyZdy.remove(wrzndvw2.f6rOkeW);
                                }
                                boolean ICM9sxe = GLRender_qcMlACWN.ICM9sxe(wd8jh4, rGxYDgGQl);
                                if (ICM9sxe && fLGIkr2.AAWjF6fH == pbcfT.NONE && i <= 0 && wd8jh4.yzolvGg >= j3 && qcmlacwn.lfEweIeJ != null) {
                                    long j9 = wd8jh4.efpUr;
                                    if (j9 != Long.MIN_VALUE && qcmlacwn.rj2oTU.wZgCypW - j9 <= 2) {
                                        GLRender_hcmnrU0q hcmnru0q2 = wd8jh4.nccOKIk2y;
                                        if (hcmnru0q2 == null) {
                                            Collection values = qcmlacwn.rDKpR1.values();
                                            values.getClass();
                                            Collection collection = values;
                                            if (collection.isEmpty()) {
                                                Ads_i8 = 0;
                                            } else {
                                                Iterator it2 = collection.iterator();
                                                Ads_i8 = 0;
                                                while (it2.hasNext()) {
                                                    if (((wd8jH) it2.next()).nccOKIk2y != null && (Ads_i8 = Ads_i8 + 1) < 0) {
                                                        oq9Xze3p.VIhQS3();
                                                        throw null;
                                                    }
                                                }
                                            }
                                            Collection values2 = qcmlacwn.j8bBm6Bc.values();
                                            values2.getClass();
                                            Collection collection2 = values2;
                                            if (collection2.isEmpty()) {
                                                UI_i9 = 0;
                                            } else {
                                                Iterator it3 = collection2.iterator();
                                                UI_i9 = 0;
                                                while (it3.hasNext()) {
                                                    if (((wd8jH) it3.next()).nccOKIk2y != null && (UI_i9 = UI_i9 + 1) < 0) {
                                                        oq9Xze3p.VIhQS3();
                                                        throw null;
                                                    }
                                                }
                                            }
                                            int i25 = Ads_i8 + UI_i9;
                                            int i26 = wd8jh4.l844Z;
                                            int i27 = wd8jh4.UgSSdblux;
                                            long j10 = i27 * i26 * 4;
                                            GLRender_hcmnrU0q hcmnru0q3 = new GLRender_hcmnrU0q(wd8jh4.l844Z, i27, j10 <= j3 ? 2 : (int) EffectDef_p54LN8d.BeCsUfuE((qcmlacwn.yzolvGg.l844Z() / (i25 + 1)) / j10, 2L, 34L));
                                            wd8jh4.nccOKIk2y = hcmnru0q3;
                                            hcmnru0q2 = hcmnru0q3;
                                        }
                                        if (qcmlacwn.ezDzCv6.Nz1TwXGk == 0) {
                                            j4 = -1;
                                            long j11 = wd8jh4.yzolvGg;
                                            long[] jArr3 = (long[]) hcmnru0q2.l844Z;
                                            Ads_z = ICM9sxe;
                                            yLL1s yll1s = new yLL1s(0, jArr3.length - 1, 1);
                                            ArrayList arrayList7 = new ArrayList();
                                            Iterator it4 = yll1s.iterator();
                                            while (true) {
                                                vga4y9f vga4y9fVar = (vga4y9f) it4;
                                                if (!vga4y9fVar.QVd7WzeM) {
                                                    break;
                                                }
                                                Object next = vga4y9fVar.next();
                                                long j12 = jArr3[((Number) next).intValue()];
                                                if (j12 >= j3 && j12 > j11) {
                                                    arrayList7.add(next);
                                                }
                                            }
                                            for (int i28 : BVWVeKmIb.VlVBNV4cW(arrayList7)) {
                                                jArr3[i28] = -1;
                                                ((long[]) hcmnru0q2.UgSSdblux)[i28] = -1;
                                            }
                                        } else {
                                            Ads_z = ICM9sxe;
                                            j4 = -1;
                                        }
                                        GLRender_sjskmuBh sjskmubh = qcmlacwn.lfEweIeJ;
                                        sjskmubh.getClass();
                                        int i29 = wd8jh4.f6rOkeW;
                                        float[] fArr5 = wd8jh4.ETXmI;
                                        long j13 = wd8jh4.yzolvGg;
                                        long pCMOplmOO = wd8jh4.ul9uLJUM.pCMOplmOO(j13);
                                        int[] iArr = (int[]) hcmnru0q2.ul9uLJUM;
                                        long[] jArr4 = (long[]) hcmnru0q2.UgSSdblux;
                                        long[] jArr5 = (long[]) hcmnru0q2.l844Z;
                                        fArr5.getClass();
                                        if (j13 >= j3) {
                                            if (j13 < j3) {
                                                fArr2 = fArr5;
                                                j5 = j13;
                                            } else {
                                                fArr2 = fArr5;
                                                int length2 = jArr5.length;
                                                j5 = j13;
                                                i6 = 0;
                                                while (i6 < length2) {
                                                    if (jArr5[i6] == j5) {
                                                        break;
                                                    } else {
                                                        i6++;
                                                    }
                                                }
                                            }
                                            i6 = -1;
                                            if (i6 < 0) {
                                                if (j13 >= j3) {
                                                    int length3 = jArr5.length;
                                                    i7 = 0;
                                                    int i30 = -1;
                                                    while (true) {
                                                        if (i7 < length3) {
                                                            long j14 = jArr5[i7];
                                                            if (j14 < j3) {
                                                                break;
                                                            }
                                                            if (i30 < 0 || j14 < jArr5[i30]) {
                                                                i30 = i7;
                                                            }
                                                            i7++;
                                                        } else if (i30 >= 0 && jArr5[i30] < j5) {
                                                            i7 = i30;
                                                        }
                                                    }
                                                    if (i7 >= 0) {
                                                        if (iArr[i7] == 0) {
                                                            int qLct9R1Ik = sjskmubh.qLct9R1Ik(hcmnru0q2.f6rOkeW, hcmnru0q2.whjgU);
                                                            iArr[i7] = qLct9R1Ik;
                                                        }
                                                        jArr5[i7] = j4;
                                                        jArr4[i7] = j4;
                                                        if (sjskmubh.UgSSdblux(iArr[i7], hcmnru0q2.f6rOkeW, hcmnru0q2.whjgU, i29, fArr2)) {
                                                            jArr5[i7] = j5;
                                                            jArr4[i7] = pCMOplmOO;
                                                        }
                                                    }
                                                }
                                                i7 = -1;
                                                if (i7 >= 0) {
                                                }
                                            } else if (jArr4[i6] == j4 && pCMOplmOO >= j3) {
                                                jArr4[i6] = pCMOplmOO;
                                            }
                                        }
                                        if (Ads_z) {
                                            long j15 = wd8jh4.yzolvGg;
                                            wd8jh = wd8jh4;
                                            long j16 = wd8jh4.ul9uLJUM.UgSSdblux;
                                            StringBuilder VqSO4Lt2 = x81uH1X.VqSO4Lt(rGxYDgGQl, "video not exact (want ", ", latched ");
                                            VqSO4Lt2.append(j15);
                                            qcmlacwn.wZgCypW.jFnKp(wrzndvw2, v9PYFr2V.wZgCypW(VqSO4Lt2, ", pushed ", j16, ")"));
                                            z2 = true;
                                            qcmlacwn.wZgCypW.WfEYtijf = true;
                                        } else {
                                            wd8jh = wd8jh4;
                                            z2 = true;
                                        }
                                        if (Ads_z || fLGIkr2.AAWjF6fH == pbcfT.NONE) {
                                            wd8jh4 = wd8jh;
                                            qcmlacwn6 = qcmlacwn;
                                            i5 = 0;
                                        } else {
                                            Trace.beginSection("kf:interpFrame");
                                            wrznDVW wrzndvw8 = wrzndvw2;
                                            wd8jh4 = wd8jh;
                                            qcmlacwn6 = qcmlacwn;
                                            try {
                                                i5 = qcmlacwn6.v1apS(wd8jh4, wrzndvw8, fLGIkr2, j, rGxYDgGQl);
                                            } finally {
                                            }
                                        }
                                        if (o4bjx == null) {
                                            wrzndvw3 = wrzndvw;
                                            WfEYtijf = i5;
                                            qcmlacwn2 = qcmlacwn6;
                                            wd8jh2 = wd8jh4;
                                            fLGIkr = fLGIkr2;
                                            c = 4;
                                            c2 = '\n';
                                        } else {
                                            Trace.beginSection("kf:sourceMb");
                                            boolean z10 = i3 != 0 ? z2 : false;
                                            if (i4 != 0) {
                                                z3 = z2;
                                                j6 = j;
                                                o4bjx2 = o4bjx;
                                                wrzndvw3 = wrzndvw;
                                                c2 = '\n';
                                                i10 = i5;
                                                c = 4;
                                            } else {
                                                z3 = false;
                                                j6 = j;
                                                o4bjx2 = o4bjx;
                                                wrzndvw3 = wrzndvw;
                                                i10 = i5;
                                                c = 4;
                                                c2 = '\n';
                                            }
                                            try {
                                                WfEYtijf = qcmlacwn6.WfEYtijf(wd8jh4, wrzndvw3, fLGIkr2, j6, rGxYDgGQl, i10, z10, z3, o4bjx2);
                                                qcmlacwn2 = qcmlacwn6;
                                                wd8jh2 = wd8jh4;
                                                fLGIkr = fLGIkr2;
                                            } finally {
                                            }
                                        }
                                        if (wd8jh2.ul9uLJUM.ul9uLJUM) {
                                            qcmlacwn2.udFZ2CUi.remove(wrzndvw3.f6rOkeW);
                                            qcmlacwn2.vnhhF08tq.add(wrzndvw3.f6rOkeW);
                                        }
                                        m9fuur = (m9fuUr) map.get(wrzndvw3.f6rOkeW);
                                        if (m9fuur == null) {
                                            m9fuur = wrzndvw3.l844Z;
                                        }
                                        m9fuUr m9fuur8 = m9fuur;
                                        float f11 = fLGIkr.ezDzCv6;
                                        float f12 = fLGIkr.ul9uLJUM;
                                        wrznDVW wrzndvw9 = wrzndvw3;
                                        UwABhz = qcmlacwn2.JDp16.UwABhz(wrzndvw9, m9fuur8, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f11, f12);
                                        if (UwABhz < 0) {
                                            return;
                                        }
                                        if (wrzndvw9.ETXmI) {
                                            f = f12;
                                            bZnQgG = Graphics_yhKfRoIU.krCyMP(qcmlacwn2.ezDzCv6.v1apS(qcmlacwn2.ezDzCv6.f6rOkeW), m9fuur8, f11, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f11, f12);
                                        } else {
                                            f = f12;
                                            bZnQgG = Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur8, f11, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f11, f12);
                                        }
                                        m9fuUr m9fuur9 = m9fuur8;
                                        float f13 = f;
                                        float f14 = m9fuur9.UgSSdblux * (dSuqhX != null ? dSuqhX.whjgU : 1.0f);
                                        if (list != null) {
                                            arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                                            Iterator it5 = list.iterator();
                                            while (it5.hasNext()) {
                                                arrayList.add(((J9QzZ) it5.next()).whjgU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f11, f13));
                                                UwABhz = UwABhz;
                                                bZnQgG = bZnQgG;
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                        int i31 = UwABhz;
                                        float[] fArr6 = bZnQgG;
                                        FloatBuffer floatBuffer4 = GLRender_yePm35I.ezDzCv6;
                                        nyPG7 nypg7 = fLGIkr.ADIKda;
                                        if (nypg7 != null) {
                                            if (!nypg7.ezDzCv6() || EffectDef_kpF3wsvz.efpUr(wrzndvw9.f6rOkeW, qcmlacwn2.JDp16.wDcZsq)) {
                                                nypg7 = null;
                                            }
                                            if (nypg7 != null) {
                                                f2 = f11;
                                                f3 = f13;
                                                nypg7.ul9uLJUM().f6rOkeW(rGxYDgGQl, qcmlacwn2.tbvUv);
                                                float[] fArr7 = qcmlacwn2.tbvUv;
                                                FloatBuffer floatBuffer5 = qcmlacwn2.y5Wb1RRUB;
                                                int i32 = 0;
                                                while (i32 < 4) {
                                                    float f15 = i32 & 1;
                                                    float f16 = i32 >> 1;
                                                    float[] fArr8 = fArr7;
                                                    int i33 = i32 * 2;
                                                    floatBuffer5.put(i33, (fArr8[1] * f16) + (fArr8[0] * f15) + fArr8[2]);
                                                    floatBuffer5.put(i33 + 1, 1.0f - (((fArr8[4] * f16) + (fArr8[3] * f15)) + fArr8[5]));
                                                    i32++;
                                                    fArr7 = fArr8;
                                                    m9fuur9 = m9fuur9;
                                                }
                                                m9fuur2 = m9fuur9;
                                                floatBuffer5.position(0);
                                                if (nypg7.whjgU() && nypg7.UgSSdblux == qcxform.SHOW_EDGES) {
                                                    float[] fArr9 = qcmlacwn2.tbvUv;
                                                    fArr9.getClass();
                                                    float f17 = fArr9[0];
                                                    float f18 = fArr9[1];
                                                    float f19 = fArr9[2];
                                                    J9QzZ j9QzZ = new J9QzZ(f17, f18, f19);
                                                    J9QzZ j9QzZ2 = new J9QzZ(-f17, -f18, 1.0f - f19);
                                                    float f20 = fArr9[3];
                                                    float f21 = fArr9[4];
                                                    float f22 = fArr9[5];
                                                    floatBuffer3 = floatBuffer5;
                                                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(j9QzZ, j9QzZ2, new J9QzZ(f20, f21, f22), new J9QzZ(-f20, -f21, 1.0f - f22));
                                                    List list5 = arrayList;
                                                    if (arrayList == null) {
                                                        list5 = iSrlW8ZYG.ADIKda;
                                                    }
                                                    list2 = w1oFEcp8;
                                                    arrayList5 = BVWVeKmIb.UwABhz(w1oFEcp8, list5);
                                                } else {
                                                    floatBuffer3 = floatBuffer5;
                                                    arrayList5 = arrayList;
                                                }
                                                floatBuffer = floatBuffer3;
                                                arrayList2 = arrayList5;
                                                ArrayList arrayList8 = arrayList2;
                                                List list6 = list2;
                                                GLRender_DoSOwRon doSOwRon6 = qcmlacwn2.K9OlLG.UgSSdblux;
                                                yAWRFT8N = qcmlacwn2.JDp16.yAWRFT8N(wrzndvw9, j);
                                                if (yAWRFT8N == null) {
                                                    if (WfEYtijf != 0) {
                                                        float[] fArr10 = qcmlacwn2.VqSO4Lt.AAWjF6fH;
                                                        int i34 = WfEYtijf;
                                                        i13 = i31;
                                                        arrayList3 = arrayList8;
                                                        doSOwRon2 = doSOwRon6;
                                                        wd8jh3 = wd8jh2;
                                                        qcmlacwn3 = qcmlacwn2;
                                                        f5 = TimelineKeyframeEngine.ezDzCv6;
                                                        floatBuffer2 = floatBuffer;
                                                        EdgpIq = qcmlacwn2.JDp16.EdgpIq(yAWRFT8N, wrzndvw, m9fuur2, f2, f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2, f3, 3553, i34, fArr10, floatBuffer2, 1.0f, i13, list6, fArr, f14, dSuqhX, list);
                                                        i12 = i34;
                                                        dSuqhX2 = dSuqhX;
                                                    } else {
                                                        arrayList3 = arrayList8;
                                                        doSOwRon2 = doSOwRon6;
                                                        i12 = WfEYtijf;
                                                        qcmlacwn3 = qcmlacwn2;
                                                        wd8jh3 = wd8jh2;
                                                        f5 = TimelineKeyframeEngine.ezDzCv6;
                                                        i13 = i31;
                                                        floatBuffer2 = floatBuffer;
                                                        EdgpIq = qcmlacwn3.JDp16.EdgpIq(yAWRFT8N, wrzndvw, m9fuur2, f2, f3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2, f3, 36197, wd8jh3.f6rOkeW, wd8jh3.ETXmI, floatBuffer2, 1.0f, i13, list6, fArr, f14, dSuqhX, list);
                                                        dSuqhX2 = dSuqhX;
                                                    }
                                                    floatBuffer = floatBuffer2;
                                                    i11 = i13;
                                                    f4 = f14;
                                                    if (EdgpIq) {
                                                        return;
                                                    }
                                                } else {
                                                    i11 = i31;
                                                    arrayList3 = arrayList8;
                                                    doSOwRon2 = doSOwRon6;
                                                    i12 = WfEYtijf;
                                                    qcmlacwn3 = qcmlacwn2;
                                                    wd8jh3 = wd8jh2;
                                                    dSuqhX2 = dSuqhX;
                                                    f4 = f14;
                                                    f5 = TimelineKeyframeEngine.ezDzCv6;
                                                }
                                                if (i12 != 0 || doSOwRon2 == null) {
                                                    arrayList4 = arrayList3;
                                                    if (dSuqhX2 != null || dSuqhX2.f6rOkeW == 0 || dSuqhX2.ezDzCv6 <= f5) {
                                                        qcmlacwn3.VqSO4Lt.ezDzCv6(doSOwRon, 36197, wd8jh3.f6rOkeW, fArr6, wd8jh3.ETXmI, f4, floatBuffer, arrayList4, i11);
                                                        return;
                                                    } else {
                                                        qcmlacwn3.VqSO4Lt.ul9uLJUM(qcmlacwn3.K9OlLG.qLct9R1Ik, 36197, wd8jh3.f6rOkeW, fArr6, wd8jh3.ETXmI, f4, floatBuffer, dSuqhX2, arrayList4, i11);
                                                        return;
                                                    }
                                                }
                                                if (dSuqhX2 == null || dSuqhX2.f6rOkeW == 0 || dSuqhX2.ezDzCv6 <= f5) {
                                                    GLRender_GX4rmNf gX4rmNf2 = qcmlacwn3.VqSO4Lt;
                                                    gX4rmNf2.ezDzCv6(doSOwRon2, 3553, i12, fArr6, gX4rmNf2.AAWjF6fH, f4, floatBuffer, arrayList3, i11);
                                                    return;
                                                } else {
                                                    GLRender_DoSOwRon doSOwRon7 = qcmlacwn3.K9OlLG.rj2oTU;
                                                    GLRender_GX4rmNf gX4rmNf3 = qcmlacwn3.VqSO4Lt;
                                                    gX4rmNf3.ul9uLJUM(doSOwRon7, 3553, i12, fArr6, gX4rmNf3.AAWjF6fH, f4, floatBuffer, dSuqhX2, arrayList3, i11);
                                                    return;
                                                }
                                            }
                                        }
                                        m9fuur2 = m9fuur9;
                                        f2 = f11;
                                        f3 = f13;
                                        floatBuffer = floatBuffer4;
                                        arrayList2 = arrayList;
                                        ArrayList arrayList82 = arrayList2;
                                        List list62 = list2;
                                        GLRender_DoSOwRon doSOwRon62 = qcmlacwn2.K9OlLG.UgSSdblux;
                                        yAWRFT8N = qcmlacwn2.JDp16.yAWRFT8N(wrzndvw9, j);
                                        if (yAWRFT8N == null) {
                                        }
                                        if (i12 != 0) {
                                        }
                                        arrayList4 = arrayList3;
                                        if (dSuqhX2 != null) {
                                        }
                                        qcmlacwn3.VqSO4Lt.ezDzCv6(doSOwRon, 36197, wd8jh3.f6rOkeW, fArr6, wd8jh3.ETXmI, f4, floatBuffer, arrayList4, i11);
                                        return;
                                    }
                                }
                                Ads_z = ICM9sxe;
                                if (Ads_z) {
                                }
                                if (Ads_z) {
                                }
                                wd8jh4 = wd8jh;
                                qcmlacwn6 = qcmlacwn;
                                i5 = 0;
                                if (o4bjx == null) {
                                }
                                if (wd8jh2.ul9uLJUM.ul9uLJUM) {
                                }
                                m9fuur = (m9fuUr) map.get(wrzndvw3.f6rOkeW);
                                if (m9fuur == null) {
                                }
                                m9fuUr m9fuur82 = m9fuur;
                                float f112 = fLGIkr.ezDzCv6;
                                float f122 = fLGIkr.ul9uLJUM;
                                wrznDVW wrzndvw92 = wrzndvw3;
                                UwABhz = qcmlacwn2.JDp16.UwABhz(wrzndvw92, m9fuur82, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f112, f122);
                                if (UwABhz < 0) {
                                }
                            }
                        }
                        doSOwRon = doSOwRon5;
                        qcmlacwn = qcmlacwn6;
                        wrzndvw2 = wrzndvw;
                        if (i <= 0) {
                        }
                        if (wd8jh4.ul9uLJUM.HFMOOd6dn) {
                        }
                        wrznDVW wrzndvw722 = wrzndvw2;
                        GLRender_qcMlACWN qcmlacwn722 = qcmlacwn;
                        qcmlacwn722.wZgCypW.jFnKp(wrzndvw722, "video Ads_no frame");
                        qcmlacwn722.wZgCypW.WfEYtijf = true;
                        return;
                    }
                    doSOwRon = doSOwRon5;
                    i3 = Je7HgT;
                    i5 = i2;
                    i4 = i5;
                }
                z2 = true;
                if (o4bjx == null) {
                }
                if (wd8jh2.ul9uLJUM.ul9uLJUM) {
                }
                m9fuur = (m9fuUr) map.get(wrzndvw3.f6rOkeW);
                if (m9fuur == null) {
                }
                m9fuUr m9fuur822 = m9fuur;
                float f1122 = fLGIkr.ezDzCv6;
                float f1222 = fLGIkr.ul9uLJUM;
                wrznDVW wrzndvw922 = wrzndvw3;
                UwABhz = qcmlacwn2.JDp16.UwABhz(wrzndvw922, m9fuur822, j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f1122, f1222);
                if (UwABhz < 0) {
                }
            } finally {
            }
        }
    }

    public final int wDcZsq(int i, int[] iArr) {
        return this.UgSSdblux.HFMOOd6dn(i, iArr);
    }

    public final ynJCihk5 wG8XtF(wrznDVW wrzndvw, Map map, final float[] fArr, final float f, final float f2, final boolean Ads_z, float[] fArr2, boolean z2, GLRender_lv1 lv1Var) {
        DataModel_yluye yluyeVar = (DataModel_yluye) this.ezDzCv6.rj2oTU.get(wrzndvw.f6rOkeW);
        if (yluyeVar == null) {
            return null;
        }
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        final float f3 = fArr2[0];
        final float f4 = fArr2[1];
        final float f5 = fArr2[2];
        final float f6 = fArr2[3];
        return kpJ6UDC(yluyeVar, m9fuur, this.ezDzCv6.rGxYDgGQl, z2, lv1Var, new HZG6iE9() { // from class: esEeDwM9
            @Override // defpackage.HZG6iE9
            public final Object invoke(Object obj, Object obj2) {
                boolean z3 = Ads_z;
                GLRender_JSgGb7 jSgGb7 = this;
                float UI_f7 = f3;
                float f8 = f4;
                float Ads_f9 = f5;
                float f10 = f6;
                float f11 = f;
                float f12 = f2;
                float[] fArr3 = fArr;
                m9fuUr m9fuur2 = (m9fuUr) obj;
                ixiNe ixine = (ixiNe) obj2;
                m9fuur2.getClass();
                ixine.getClass();
                if (!z3) {
                    return Graphics_yhKfRoIU.IlzY9q(fArr3, m9fuur2, UI_f7, f8, Ads_f9, f10, f11, f12);
                }
                return Graphics_yhKfRoIU.RJNeFuOXC(jSgGb7.ezDzCv6.LjzdkTaiR(jSgGb7.ezDzCv6.f6rOkeW, ixine), m9fuur2, UI_f7, f8, Ads_f9, f10, f11, f12);
            }
        });
    }

    public final void wZgCypW(int i, int i2) {
        int i3;
        GLRender_GX4rmNf gX4rmNf = this.l844Z;
        xuhRWx0Hg xuhrwx0hg = gX4rmNf.ezDzCv6;
        GLRender_iAknp iaknp = gX4rmNf.whjgU;
        GLRender_XYqayj xYqayj = gX4rmNf.ul9uLJUM.HFMOOd6dn;
        if (xYqayj == null) {
            return;
        }
        int i4 = xYqayj.whjgU;
        int i5 = xYqayj.ezDzCv6;
        int i6 = xuhrwx0hg.UgSSdblux;
        if (i6 <= 0 || (i3 = xuhrwx0hg.HFMOOd6dn) <= 0) {
            return;
        }
        gX4rmNf.UgSSdblux(i6, i3);
        if (gX4rmNf.yzolvGg == 0) {
            return;
        }
        iaknp.f6rOkeW(1);
        GLES20.glBindTexture(3553, gX4rmNf.yzolvGg);
        iaknp.HFMOOd6dn(0, 0, xuhrwx0hg.UgSSdblux, xuhrwx0hg.HFMOOd6dn);
        GLES20.glDisable(3042);
        GLES20.glUseProgram(xYqayj.f6rOkeW);
        GLES20.glUniform1i(xYqayj.l844Z, 1);
        GLES20.glUniform1i(xYqayj.HFMOOd6dn, i2);
        GLES20.glUniform2f(xYqayj.UgSSdblux, xuhrwx0hg.UgSSdblux, xuhrwx0hg.HFMOOd6dn);
        iaknp.f6rOkeW(0);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(xYqayj.ul9uLJUM, 0);
        GLES20.glEnableVertexAttribArray(i4);
        GLRender_iAknp.whjgU(iaknp, i4, yd76zTXPk.f6rOkeW);
        GLES20.glEnableVertexAttribArray(i5);
        GLRender_iAknp.whjgU(iaknp, i5, yd76zTXPk.whjgU);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(i4);
        GLES20.glDisableVertexAttribArray(i5);
        GLES20.glEnable(3042);
    }

    public final void x54gS(String str) {
        VPc94yT vPc94yT = (VPc94yT) this.wG8XtF.remove(str);
        if (vPc94yT == null) {
            return;
        }
        vPc94yT.ezDzCv6 = Integer.MIN_VALUE;
        Graphics_GjWhc0k gjWhc0k = (Graphics_GjWhc0k) vPc94yT.f6rOkeW.HFMOOd6dn(null);
        if (gjWhc0k != null) {
            gjWhc0k.f6rOkeW.recycle();
        }
        Bitmap bitmap = (Bitmap) vPc94yT.whjgU.HFMOOd6dn(null);
        if (bitmap != null) {
            bitmap.recycle();
        }
        int i = vPc94yT.HFMOOd6dn;
        if (i != 0) {
            this.l844Z.whjgU(1, new int[]{i});
        }
    }

    public final GLRender_lv1 xBmcM(wrznDVW wrzndvw, List list, long j, float[] fArr) {
        boolean Ads_z;
        ArrayList VIhQS3;
        DataModel_yluye yluyeVar;
        float f;
        List list2;
        List list3;
        if (wrzndvw.ul9uLJUM instanceof xnXlp) {
            return null;
        }
        if (!pE6DD.VqSO4Lt(wrzndvw)) {
            BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
            if ((bR5hKZl9 instanceof FLGIkr) || (bR5hKZl9 instanceof bDB2c) || (bR5hKZl9 instanceof osrqzj57)) {
                Ads_z = true;
                VIhQS3 = Timeline_vOY1MgJ.VIhQS3(l2o9aG.f6rOkeW(list), Ads_z);
                if (!VIhQS3.isEmpty() || (yluyeVar = this.ezDzCv6.O6GpiiET) == null) {
                    return null;
                }
                long longValue = ((Number) yluyeVar.ADIKda).longValue();
                long longValue2 = ((Number) yluyeVar.AAWjF6fH).longValue();
                Map map = this.ezDzCv6.fOimT;
                ArrayList VIhQS32 = (map != null || (list3 = (List) map.get(wrzndvw.f6rOkeW)) == null) ? VIhQS3 : Timeline_vOY1MgJ.VIhQS3(l2o9aG.f6rOkeW(list3), Ads_z);
                Map map2 = this.ezDzCv6.Jtx7w0m;
                ArrayList VIhQS33 = (map2 != null || (list2 = (List) map2.get(wrzndvw.f6rOkeW)) == null) ? VIhQS3 : Timeline_vOY1MgJ.VIhQS3(l2o9aG.f6rOkeW(list2), Ads_z);
                f = this.ezDzCv6.f6rOkeW.f6rOkeW / this.ezDzCv6.f6rOkeW.whjgU;
                if (Math.abs(f) > Float.MAX_VALUE && f > TimelineKeyframeEngine.ezDzCv6) {
                    return new GLRender_lv1(6, Timeline_vOY1MgJ.YjE2wtb2(WAs82OgJ(wrzndvw, f, fArr, this, VIhQS3, j), f), Timeline_vOY1MgJ.O6GpiiET(WAs82OgJ(wrzndvw, f, fArr, this, VIhQS32, longValue), f), Timeline_vOY1MgJ.O6GpiiET(WAs82OgJ(wrzndvw, f, fArr, this, VIhQS33, longValue2), f));
                }
            }
        }
        Ads_z = false;
        VIhQS3 = Timeline_vOY1MgJ.VIhQS3(l2o9aG.f6rOkeW(list), Ads_z);
        if (!VIhQS3.isEmpty()) {
            return null;
        }
        long longValue3 = ((Number) yluyeVar.ADIKda).longValue();
        long longValue22 = ((Number) yluyeVar.AAWjF6fH).longValue();
        Map map3 = this.ezDzCv6.fOimT;
        if (map3 != null) {
        }
        Map map22 = this.ezDzCv6.Jtx7w0m;
        if (map22 != null) {
        }
        f = this.ezDzCv6.f6rOkeW.f6rOkeW / this.ezDzCv6.f6rOkeW.whjgU;
        return Math.abs(f) > Float.MAX_VALUE ? null : null;
    }

    public final boolean xiLTFQbO(wrznDVW wrzndvw, List list) {
        wrzndvw.getClass();
        return ((GLRender_qcMlACWN) this.ETXmI.ADIKda).nRQYckxJL(wrzndvw, list);
    }

    public final float[] y5Wb1RRUB(List list, Map map, List list2, Map map2, boolean Ads_z) {
        map.getClass();
        list2.getClass();
        map2.getClass();
        return EffectDef_q6Jrxn.wG8XtF(list, new xj3g72Mus(this, map2, 1), new RFi0NoM(this, list2, map, map2, Ads_z, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e3  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Voy7nJ yAWRFT8N(wrznDVW wrzndvw, long j) {
        ?? r18;
        DataModel_yluye yluyeVar;
        wrzndvw.getClass();
        Voy7nJ UJwlhs = UJwlhs(wrzndvw, j);
        if (UJwlhs == null) {
            return null;
        }
        iSrlW8ZYG<Voy7nJ> isrlw8zyg = iSrlW8ZYG.ADIKda;
        ib3rYY ib3ryy = wrzndvw.K9OlLG;
        boolean Ads_z = true;
        if (ib3ryy != null && ib3ryy.ezDzCv6()) {
            Map map = this.ezDzCv6.rj2oTU;
            String str = wrzndvw.f6rOkeW;
            if (map.containsKey(str) && MotionBlurLayerManager.getLayerShutterForRenderer(this, str) > TimelineKeyframeEngine.ezDzCv6 && (yluyeVar = this.ezDzCv6.O6GpiiET) != null) {
                long longValue = ((Number) yluyeVar.ADIKda).longValue();
                long longValue2 = ((Number) yluyeVar.AAWjF6fH).longValue();
                if (longValue2 > longValue && j >= longValue && j <= longValue2) {
                    int i = (this.AAWjF6fH.wG8XtF || this.ezDzCv6.ABtCvv || this.ezDzCv6.s58UT5AXy) ? 12 : 5;
                    ?? arrayList = new ArrayList(i);
                    long j2 = Long.MIN_VALUE;
                    int i2 = 0;
                    while (i2 < i) {
                        boolean z2 = Ads_z;
                        long j3 = ((((i2 * 2) + 1) * (longValue2 - longValue)) / (i * 2)) + longValue;
                        if (j3 != j2) {
                            Voy7nJ UJwlhs2 = UJwlhs(wrzndvw, j3);
                            if (UJwlhs2 != null && UJwlhs2.f6rOkeW == UJwlhs.f6rOkeW) {
                                arrayList.add(UJwlhs2);
                            }
                            j2 = j3;
                        }
                        i2++;
                        Ads_z = z2;
                    }
                    r18 = Ads_z;
                    if (arrayList.size() >= 2 && !arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            Object obj = arrayList.get(i3);
                            i3++;
                            if (!Arrays.equals(((Voy7nJ) obj).ezDzCv6, ((Voy7nJ) arrayList.get(0)).ezDzCv6)) {
                                isrlw8zyg = arrayList;
                                break;
                            }
                        }
                    }
                    if (!isrlw8zyg.isEmpty()) {
                        return UJwlhs;
                    }
                    float[] fArr = UJwlhs.ul9uLJUM;
                    float[] copyOf = Arrays.copyOf(fArr, fArr.length);
                    for (Voy7nJ voy7nJ : isrlw8zyg) {
                        copyOf[0] = Math.min(copyOf[0], voy7nJ.ul9uLJUM[0]);
                        copyOf[r18] = Math.min(copyOf[r18], voy7nJ.ul9uLJUM[r18]);
                        copyOf[2] = Math.max(copyOf[2], voy7nJ.ul9uLJUM[2]);
                        copyOf[3] = Math.max(copyOf[3], voy7nJ.ul9uLJUM[3]);
                    }
                    utsFAYc utsfayc = UJwlhs.f6rOkeW;
                    int[] iArr = UJwlhs.whjgU;
                    float[] fArr2 = UJwlhs.ezDzCv6;
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(isrlw8zyg, 10));
                    for (Voy7nJ voy7nJ2 : isrlw8zyg) {
                        arrayList2.add(new DataModel_yluye(voy7nJ2.whjgU, voy7nJ2.ezDzCv6));
                    }
                    return new Voy7nJ(utsfayc, iArr, fArr2, copyOf, arrayList2);
                }
            }
        }
        r18 = 1;
        if (!isrlw8zyg.isEmpty()) {
        }
    }

    public final boolean yzolvGg(ArrayList arrayList, List list, Map map, Map map2) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wrznDVW wrzndvw = (wrznDVW) obj;
                if (SVzd8(wrzndvw, list, map, map2)) {
                    return true;
                }
                if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).AAWjF6fH, wrzndvw.f6rOkeW)) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (yzolvGg(arrayList2, list, map, map2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
