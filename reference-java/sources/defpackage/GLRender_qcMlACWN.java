package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.style.LayerStyleManager;
import java.Ads_io.File;
import java.nio.ByteBuffer;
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
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class GLRender_qcMlACWN implements GLSurfaceView.Renderer {
    public static final /* synthetic */ int hnbcH = 0;
    public DataModel_yluye A05T2PMh;
    public final HashMap AAWjF6fH;
    public final HashSet ABtCvv;
    public final HashMap ADIKda;
    public int BeCsUfuE;
    public volatile int CaRhJh1;
    public final HashSet DeqBrqJkz;
    public final GLRender_iAknp ETXmI;
    public GLRender_DoSOwRon EdgpIq;
    public final HashSet HFMOOd6dn;
    public final HashMap HyZdy;
    public final HashMap ICM9sxe;
    public volatile int IexGxNR;
    public int IlzY9q;
    public final GLRender_JSgGb7 JDp16;
    public ByteBuffer JYycKj;
    public PquFic3D Je7HgT;
    public final HPZQsUh Jtx7w0m;
    public int K54fJgGL;
    public final gRCyGQy K9OlLG;
    public volatile UI_l9NrQ9 LjzdkTaiR;
    public final igY21M LyrUgTu;
    public int M2b6zB;
    public volatile boolean NypfFTf;
    public long Nz1TwXGk;
    public final GLRender_OJUnVTXYQ O6GpiiET;
    public final ByteBuffer[] OR3ZV9Ue;
    public final GLRender_eiF65DCY QVd7WzeM;
    public final HashSet QsFrG;
    public final byte[][] RJNeFuOXC;
    public final HashMap UgSSdblux;
    public final xTCUf4aI UhKhm3qDn;
    public boolean VIhQS3;
    public final GLRender_GX4rmNf VqSO4Lt;
    public final int[] WfEYtijf;
    public final Handler YjE2wtb2;
    public FloatBuffer bZnQgG;
    public final Handler efpUr;
    public final xuhRWx0Hg ezDzCv6;
    public final Context f6rOkeW;
    public final AtomicInteger fOimT;
    public final HashMap j8bBm6Bc;
    public final HashSet jFnKp;
    public final HandlerThread kYyJL6z;
    public int krCyMP;
    public final HashMap l844Z;
    public GLRender_sjskmuBh lfEweIeJ;
    public int nATouEU;
    public final HashMap nRQYckxJL;
    public final HandlerThread nccOKIk2y;
    public final HashSet nxY6Wnl;
    public boolean oi1me3gJ;
    public final HashMap pCMOplmOO;
    public int qKXwb9;
    public final GLRender_lntaN qLct9R1Ik;
    public final HashMap rDKpR1;
    public final GLRender_QLRQuka rGxYDgGQl;
    public final ConcurrentLinkedQueue rhcemTaC;
    public long rinpGNjq6;
    public final GLRender_co48WC rj2oTU;
    public GLRender_bc9lbTAx tGbU5au;
    public final float[] tbvUv;
    public final Handler u7AVZt5;
    public final HashMap udFZ2CUi;
    public volatile HZG6iE9 ul9uLJUM;
    public GLRender_q04aYW v1apS;
    public List vMWSEP5G;
    public int vm8bbaTX;
    public final HashSet vnhhF08tq;
    public PquFic3D w1oFEcp8;
    public final Handler wDcZsq;
    public final HandlerThread wG8XtF;
    public final GLRender_Yh9SB1 wZgCypW;
    public final OeH2scV0n whjgU;
    public final FloatBuffer y5Wb1RRUB;
    public final tw5kSC8X yzolvGg;

    static {
        float[][] fArr = xuhRWx0Hg.Iae6nVod2;
        float[][] fArr2 = xuhRWx0Hg.Iae6nVod2;
    }

    public GLRender_qcMlACWN(Context context, OeH2scV0n oeH2scV0n) {
        this.f6rOkeW = context;
        this.whjgU = oeH2scV0n;
        xuhRWx0Hg xuhrwx0hg = new xuhRWx0Hg();
        this.ezDzCv6 = xuhrwx0hg;
        this.l844Z = new HashMap();
        this.UgSSdblux = new HashMap();
        this.HFMOOd6dn = new HashSet();
        this.pCMOplmOO = new HashMap();
        this.ADIKda = new HashMap();
        HashMap hashMap = new HashMap();
        this.AAWjF6fH = hashMap;
        GLRender_eiF65DCY eif65dcy = new GLRender_eiF65DCY(hashMap);
        this.QVd7WzeM = eif65dcy;
        GLRender_iAknp iaknp = eif65dcy.f6rOkeW;
        this.ETXmI = iaknp;
        tw5kSC8X tw5ksc8x = new tw5kSC8X(context, oeH2scV0n);
        this.yzolvGg = tw5ksc8x;
        int i = 0;
        xPgZWIjS xpgzwijs = new xPgZWIjS(context, i);
        igY21M igy21m = new igY21M(tw5ksc8x, new HPZQsUh(this, i));
        this.LyrUgTu = igy21m;
        GLRender_Yh9SB1 yh9SB1 = new GLRender_Yh9SB1(eif65dcy, iaknp, xuhrwx0hg, tw5ksc8x, xpgzwijs);
        this.wZgCypW = yh9SB1;
        gRCyGQy grcygqy = new gRCyGQy(eif65dcy, iaknp, xpgzwijs, tw5ksc8x, yh9SB1);
        this.K9OlLG = grcygqy;
        GLRender_GX4rmNf gX4rmNf = new GLRender_GX4rmNf(eif65dcy, iaknp, xuhrwx0hg, grcygqy, tw5ksc8x, yh9SB1);
        this.VqSO4Lt = gX4rmNf;
        UI_uv0 uv0Var = new UI_uv0(4, this);
        GLRender_lntaN lntan = new GLRender_lntaN(eif65dcy, iaknp, xuhrwx0hg, grcygqy, gX4rmNf, tw5ksc8x, xpgzwijs, yh9SB1, uv0Var);
        this.qLct9R1Ik = lntan;
        GLRender_co48WC co48wc = new GLRender_co48WC(eif65dcy, iaknp, xuhrwx0hg, grcygqy, gX4rmNf, lntan, tw5ksc8x, xpgzwijs, yh9SB1);
        lntan.AAWjF6fH = co48wc;
        this.rj2oTU = co48wc;
        GLRender_QLRQuka qLRQuka = new GLRender_QLRQuka(eif65dcy, iaknp, xuhrwx0hg, grcygqy, gX4rmNf, lntan, tw5ksc8x, yh9SB1);
        this.rGxYDgGQl = qLRQuka;
        zwBsJ4Ra zwbsj4ra = new zwBsJ4Ra(this, i);
        HPZQsUh hPZQsUh = new HPZQsUh(this, 1);
        HPZQsUh hPZQsUh2 = new HPZQsUh(this, 2);
        GLRender_OJUnVTXYQ oJUnVTXYQ = new GLRender_OJUnVTXYQ();
        oJUnVTXYQ.ADIKda = eif65dcy;
        oJUnVTXYQ.AAWjF6fH = zwbsj4ra;
        oJUnVTXYQ.QVd7WzeM = hPZQsUh;
        oJUnVTXYQ.ETXmI = hPZQsUh2;
        oJUnVTXYQ.yzolvGg = new HashMap();
        oJUnVTXYQ.LyrUgTu = new aWBiY7R6(0, true, false);
        this.O6GpiiET = oJUnVTXYQ;
        HandlerThread handlerThread = new HandlerThread("Graphics_st-callback");
        handlerThread.start();
        this.kYyJL6z = handlerThread;
        this.u7AVZt5 = new Handler(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("gl-image-loader");
        handlerThread2.start();
        this.nccOKIk2y = handlerThread2;
        this.efpUr = new Handler(handlerThread2.getLooper());
        HandlerThread handlerThread3 = new HandlerThread("gl-shape-raster");
        handlerThread3.start();
        this.wG8XtF = handlerThread3;
        this.YjE2wtb2 = new Handler(handlerThread3.getLooper());
        this.wDcZsq = new Handler(Looper.getMainLooper());
        GLRender_qv0 qv0Var = new GLRender_qv0(this);
        UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(6, this);
        int i2 = 4;
        GLRender_JSgGb7 jSgGb7 = new GLRender_JSgGb7(eif65dcy, iaknp, xuhrwx0hg, grcygqy, gX4rmNf, lntan, co48wc, qLRQuka, tw5ksc8x, xpgzwijs, yh9SB1, ld9agrp2i, qv0Var, new Ads_rg0(i2, this), new g6(i2, this), new UI_UCRH6ME(6, this), oJUnVTXYQ, igy21m);
        lntan.QVd7WzeM = jSgGb7;
        qLRQuka.ADIKda = jSgGb7;
        yh9SB1.ul9uLJUM = grcygqy;
        yh9SB1.l844Z = gX4rmNf;
        yh9SB1.UgSSdblux = lntan;
        yh9SB1.HFMOOd6dn = co48wc;
        yh9SB1.pCMOplmOO = qLRQuka;
        yh9SB1.ADIKda = jSgGb7;
        yh9SB1.AAWjF6fH = ld9agrp2i;
        yh9SB1.QVd7WzeM = qv0Var;
        yh9SB1.ETXmI = uv0Var;
        yh9SB1.yzolvGg = igy21m;
        yh9SB1.LyrUgTu = oJUnVTXYQ;
        this.JDp16 = jSgGb7;
        this.rDKpR1 = new HashMap();
        this.j8bBm6Bc = new HashMap();
        this.Nz1TwXGk = 1L;
        this.IexGxNR = 8;
        this.BeCsUfuE = Integer.MAX_VALUE;
        this.jFnKp = new HashSet();
        this.HyZdy = new HashMap();
        this.DeqBrqJkz = new HashSet();
        this.nxY6Wnl = new HashSet();
        this.vnhhF08tq = new HashSet();
        this.udFZ2CUi = new HashMap();
        this.NypfFTf = true;
        this.UhKhm3qDn = new xTCUf4aI(new HPZQsUh(this, 3));
        this.ABtCvv = new HashSet();
        this.nRQYckxJL = new HashMap();
        this.QsFrG = new HashSet();
        this.WfEYtijf = new int[2];
        this.OR3ZV9Ue = new ByteBuffer[2];
        this.RJNeFuOXC = new byte[2][];
        this.ICM9sxe = new HashMap();
        this.tbvUv = new float[6];
        FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
        this.y5Wb1RRUB = GLRender_yePm35I.ezDzCv6(new float[8]);
        this.fOimT = new AtomicInteger();
        this.Jtx7w0m = new HPZQsUh(this, 4);
        this.rhcemTaC = new ConcurrentLinkedQueue();
    }

    public static final H2ruV ETXmI(m9fuUr m9fuur, PoseTrack_gUo9vfan guo9vfan, float[] fArr, H2ruV h2ruV) {
        H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe(h2ruV, m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
        float f = ICM9sxe.f6rOkeW;
        float f2 = ICM9sxe.whjgU;
        float f3 = ICM9sxe.ezDzCv6;
        return new H2ruV((fArr[8] * f3) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12], (fArr[9] * f3) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13], (fArr[10] * f3) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14]);
    }

    public static void HFMOOd6dn(GLRender_qcMlACWN qcmlacwn, GLRender_DoSOwRon doSOwRon, int i, float[] fArr, float[] fArr2, float f, FloatBuffer floatBuffer, int i2, int i3) {
        qcmlacwn.VqSO4Lt.ezDzCv6(doSOwRon, 3553, i, fArr, fArr2, f, floatBuffer, null, (i3 & 256) != 0 ? 0 : i2);
    }

    public static boolean ICM9sxe(wd8jH wd8jh, long j) {
        MediaCodec_KRZW7r8 kRZW7r8 = wd8jh.ul9uLJUM;
        if (!kRZW7r8.HFMOOd6dn) {
            return false;
        }
        if ((kRZW7r8.UgSSdblux < j && !kRZW7r8.JDp16) || !wd8jh.ul9uLJUM.AAWjF6fH(j)) {
            return false;
        }
        if (wd8jh.yzolvGg < 0) {
            return wd8jh.AAWjF6fH.get() > 3;
        }
        long j2 = wd8jh.ul9uLJUM.UgSSdblux;
        return wd8jh.yzolvGg >= Math.min(j, j2) && wd8jh.yzolvGg <= j2;
    }

    public static final void JYycKj(GLRender_qcMlACWN qcmlacwn, float f, GLRender_DoSOwRon doSOwRon, GLRender_Ua1erJ78 ua1erJ78, GLRender_Ua1erJ78 ua1erJ782, float f2, float f3) {
        GLRender_iAknp iaknp = qcmlacwn.ETXmI;
        int i = doSOwRon.f6rOkeW;
        iaknp.getClass();
        GLES20.glUseProgram(i);
        GLRender_eiF65DCY eif65dcy = qcmlacwn.QVd7WzeM;
        int i2 = doSOwRon.f6rOkeW;
        eif65dcy.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i2, "uAxis");
        iaknp.getClass();
        GLES20.glUniform2f(glGetUniformLocation, f2, f3);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(i2, "uRadius"), f);
        ua1erJ782.f6rOkeW(new GLRender_Liogb(6, qcmlacwn, doSOwRon, ua1erJ78), true);
    }

    public static void K9OlLG(GLRender_qcMlACWN qcmlacwn, wrznDVW wrzndvw, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        qcmlacwn.JDp16.nRQYckxJL(wrzndvw, fArr, j, j2, list, map, map2, map3, -1L, -1, map4, null, null);
    }

    public static long M2b6zB(wd8jH wd8jh) {
        long j;
        long pCMOplmOO;
        int whjgU;
        if (wd8jh.qLct9R1Ik) {
            long j2 = wd8jh.yzolvGg;
            if (j2 >= 0) {
                Uj9Bsd uj9Bsd = wd8jh.VqSO4Lt;
                if (uj9Bsd != null && (whjgU = uj9Bsd.whjgU(j2)) >= 0) {
                    int i = 1 - whjgU;
                    if (uj9Bsd.ezDzCv6[i] != 0) {
                        j = uj9Bsd.ul9uLJUM[i];
                        if (j >= 0 || Math.abs(j - j2) > 250) {
                            pCMOplmOO = wd8jh.ul9uLJUM.pCMOplmOO(j2);
                            if (pCMOplmOO < 0 && j2 - pCMOplmOO <= 250) {
                                return pCMOplmOO;
                            }
                        }
                    }
                }
                j = -1;
                if (j >= 0) {
                }
                pCMOplmOO = wd8jh.ul9uLJUM.pCMOplmOO(j2);
                if (pCMOplmOO < 0) {
                }
            }
        }
        return -1L;
    }

    public static boolean RJNeFuOXC(byte[] bArr) {
        int i = 0;
        for (int i2 = 3; i2 < bArr.length; i2 += 4) {
            if ((bArr[i2] & 255) > 2) {
                i++;
            }
        }
        return i * 100 >= bArr.length / 4;
    }

    public static final void jFnKp(GLRender_qcMlACWN qcmlacwn, wrznDVW wrzndvw, FLGIkr fLGIkr, long j) {
        wd8jH VqSO4Lt = qcmlacwn.VqSO4Lt(qcmlacwn.rDKpR1, wrzndvw.f6rOkeW, fLGIkr);
        if (VqSO4Lt.ul9uLJUM.nccOKIk2y) {
            return;
        }
        VqSO4Lt.ul9uLJUM.ADIKda(qcmlacwn.ezDzCv6.rGxYDgGQl(wrzndvw, fLGIkr, j), new ADtrlR9(20));
    }

    public static final void l844Z(DSuqhX dSuqhX, GLRender_qcMlACWN qcmlacwn, GLRender_DoSOwRon doSOwRon, int i) {
        if (dSuqhX == null || dSuqhX.f6rOkeW == 0 || dSuqhX.ezDzCv6 <= TimelineKeyframeEngine.ezDzCv6) {
            HFMOOd6dn(qcmlacwn, doSOwRon, i, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.ezDzCv6, 0, 384);
            return;
        }
        GLRender_DoSOwRon doSOwRon2 = qcmlacwn.K9OlLG.rj2oTU;
        float[] fArr = {2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        GLRender_GX4rmNf gX4rmNf = qcmlacwn.VqSO4Lt;
        gX4rmNf.ul9uLJUM(doSOwRon2, 3553, i, fArr, gX4rmNf.AAWjF6fH, 1.0f, GLRender_yePm35I.ezDzCv6, dSuqhX, null, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r7 == 0) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean qLct9R1Ik(GLRender_qcMlACWN qcmlacwn, wd8jH wd8jh, long[] jArr, ohuv88Ti ohuv88ti, GLRender_sjskmuBh sjskmubh, DataModel_xFIPftT xfipftt) {
        int i;
        qcmlacwn.wG8XtF(wd8jh);
        long j = wd8jh.yzolvGg;
        if (j < 0 || Arrays.binarySearch(jArr, 0, jArr.length, j) < 0) {
            return true;
        }
        if (!ohuv88ti.f6rOkeW(j)) {
            int i2 = wd8jh.f6rOkeW;
            float[] fArr = wd8jh.ETXmI;
            long[] jArr2 = ohuv88ti.UgSSdblux;
            long[] jArr3 = ohuv88ti.l844Z;
            int[] iArr = ohuv88ti.ul9uLJUM;
            sjskmubh.getClass();
            fArr.getClass();
            if (j >= 0) {
                if (ohuv88ti.f6rOkeW(j)) {
                    ohuv88ti.ul9uLJUM(j);
                } else {
                    int i3 = ohuv88ti.ezDzCv6;
                    int i4 = 0;
                    for (int i5 = 0; i5 < i3; i5++) {
                        if (iArr[i5] == 0 || jArr3[i5] < 0) {
                            i = i5;
                            break;
                        }
                        if (jArr2[i5] < jArr2[i4]) {
                            i4 = i5;
                        }
                    }
                    i = i4;
                    if (iArr[i] == 0) {
                        int qLct9R1Ik = sjskmubh.qLct9R1Ik(ohuv88ti.f6rOkeW, ohuv88ti.whjgU);
                        iArr[i] = qLct9R1Ik;
                    }
                    jArr3[i] = -1;
                    if (sjskmubh.UgSSdblux(iArr[i], ohuv88ti.f6rOkeW, ohuv88ti.whjgU, i2, fArr)) {
                        jArr3[i] = j;
                        long j2 = ohuv88ti.HFMOOd6dn + 1;
                        ohuv88ti.HFMOOd6dn = j2;
                        jArr2[i] = j2;
                    }
                }
                xfipftt.ADIKda++;
            }
            return false;
        }
        MediaCodec_KRZW7r8 kRZW7r8 = wd8jh.ul9uLJUM;
        synchronized (kRZW7r8.rGxYDgGQl) {
            if (j != kRZW7r8.O6GpiiET) {
                return true;
            }
            kRZW7r8.v1apS = j;
            kRZW7r8.rGxYDgGQl.notifyAll();
            return true;
        }
    }

    public static final float[] whjgU(float[] fArr, int i, int i2, float f, float f2) {
        float f3 = (fArr[16] * f2) + (fArr[13] * f) + fArr[19];
        float f4 = (fArr[17] * f2) + (fArr[14] * f) + fArr[20];
        float f5 = (fArr[18] * f2) + (fArr[15] * f) + fArr[21];
        float f6 = Math.abs(f5) < 1.0E-9f ? TimelineKeyframeEngine.ezDzCv6 : 1.0f / f5;
        return new float[]{f3 * f6 * i, f4 * f6 * i2};
    }

    public static final void yzolvGg(ArrayList arrayList, GLRender_qcMlACWN qcmlacwn, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        Iterator it = BVWVeKmIb.pKfbhz1(BVWVeKmIb.PnSrZ3uQZ(arrayList), Timeline_vOY1MgJ.ETXmI(new PoseTrack_ySJ5HDW(12), new PoseTrack_ySJ5HDW(14))).iterator();
        while (it.hasNext()) {
            K9OlLG(qcmlacwn, ((gu2Afv) ((K0nzAmpx) it.next()).whjgU).f6rOkeW, fArr, j, j2, list, map, map2, map3, map4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:506:0x04da, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0acd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0ce6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0c75  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0c78  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0c90  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0688 A[Catch: all -> 0x0673, TryCatch #1 {all -> 0x0673, blocks: (B:341:0x05e3, B:343:0x05e9, B:346:0x05f6, B:349:0x05fb, B:350:0x0602, B:355:0x063e, B:358:0x064f, B:362:0x0658, B:365:0x065e, B:367:0x066a, B:370:0x067e, B:372:0x0688, B:373:0x068f, B:376:0x0676, B:377:0x06cd, B:389:0x06f4, B:391:0x06fa, B:393:0x06fd), top: B:340:0x05e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:375:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0713  */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v27, types: [PHJ6sLngz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A05T2PMh(wrznDVW wrzndvw, S3jQSesO s3jQSesO, List list, List list2, Map map, Map map2, long j, int i, int i2) {
        float f;
        boolean Ads_z;
        ArrayList arrayList;
        float f2;
        boolean z2;
        Map map3;
        int i3;
        List list3;
        Map map4;
        long j2;
        wrznDVW wrzndvw2;
        YhinQsE yhinQsE;
        float[] fArr;
        boolean z3;
        GLRender_qcMlACWN qcmlacwn;
        ArrayList arrayList2;
        float f3;
        float[] fArr2;
        float[] fArr3;
        BC2Y2x bC2Y2x;
        BC2Y2x bC2Y2x2;
        float[] fArr4;
        float[] fArr5;
        GLRender_qcMlACWN qcmlacwn2;
        float f4;
        char c;
        final List list4;
        final GLRender_q04aYW q04ayw;
        yWXPk ywxpk;
        char c2;
        float f5;
        char c3;
        int i4;
        yWXPk wDcZsq;
        char c4;
        char c5;
        final DataModel_TXEfk3 tXEfk3;
        final DataModel_TXEfk3 tXEfk32;
        List list5;
        boolean ul9uLJUM;
        yWXPk ywxpk2;
        char UI_c6;
        char c7;
        yWXPk ywxpk3;
        char c8;
        BC2Y2x bC2Y2x3;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float f10;
        float f11;
        List list6;
        int i5;
        int i6;
        float f12;
        float f13;
        PHJ6sLngz pHJ6sLngz;
        GLRender_bc9lbTAx bc9lbtax;
        final DataModel_xFIPftT xfipftt;
        final DataModel_xFIPftT xfipftt2;
        final YPJkN yPJkN;
        final GLRender_bc9lbTAx bc9lbtax2;
        IIWYE iiwye;
        MfuBd mfuBd;
        K6fzuJ k6fzuJ;
        Throwable th;
        String str;
        GLRender_JSgGb7 jSgGb7;
        int i7;
        final NAQmzX nAQmzX;
        PHJ6sLngz pHJ6sLngz2;
        boolean Ads_z4;
        char Ads_c9;
        NA1dT nA1dT;
        Object obj;
        List list7;
        List list8;
        List<s7imT48h> Iae6nVod2;
        int nextInt;
        ixiNe ixine;
        DataModel_yluye yluyeVar;
        ArrayList arrayList3;
        m9fuUr m9fuur;
        int Ads_i8;
        PoseTrack_gUo9vfan guo9vfan;
        PoseTrack_gUo9vfan guo9vfan2;
        float j8bBm6Bc;
        s7imT48h s7imt48h;
        BC2Y2x bC2Y2x4;
        float[] fArr6;
        float[] fArr7;
        DataModel_yluye yluyeVar2;
        GLRender_qcMlACWN qcmlacwn3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        TeyuR teyuR;
        ixiNe ixine2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList6;
        lfMxK lfmxk;
        wrznDVW wrzndvw3 = wrzndvw;
        Map map5 = map;
        long j3 = j;
        List list9 = iSrlW8ZYG.ADIKda;
        float f14 = this.ezDzCv6.f6rOkeW.f6rOkeW;
        float f15 = this.ezDzCv6.f6rOkeW.whjgU;
        boolean z5 = this.wZgCypW.wG8XtF || this.ezDzCv6.ABtCvv || this.ezDzCv6.s58UT5AXy;
        ArrayList arrayList7 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wrznDVW wrzndvw4 = (wrznDVW) it.next();
            BR5hKZl9 bR5hKZl9 = wrzndvw4.ul9uLJUM;
            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
            if (upkbnef != null) {
                m9fuUr m9fuur2 = (m9fuUr) map5.get(wrzndvw4.f6rOkeW);
                if (m9fuur2 == null) {
                    m9fuur2 = wrzndvw4.l844Z;
                }
                lfMxK lfEweIeJ = lfEweIeJ(wrzndvw4, j3);
                if (lfEweIeJ == null) {
                    arrayList6 = arrayList7;
                    lfmxk = new lfMxK(upkbnef.f6rOkeW, false, 30);
                } else {
                    arrayList6 = arrayList7;
                    lfmxk = lfEweIeJ;
                }
                if (lfmxk.l844Z != null) {
                    this.wZgCypW.jFnKp(wrzndvw4, "shape source unsupported");
                    if (z5) {
                        throw new j1bB5(lfmxk.l844Z, 0);
                    }
                    UI_l9NrQ9 l9nrq9 = this.LjzdkTaiR;
                    if (l9nrq9 != null) {
                        l9nrq9.f6rOkeW();
                    }
                } else {
                    if (!lfmxk.ezDzCv6) {
                        this.wZgCypW.jFnKp(wrzndvw4, "shape source loading");
                        if (z5) {
                        }
                    }
                    float f16 = m9fuur2.UgSSdblux;
                    DSuqhX dSuqhX = (DSuqhX) map2.get(wrzndvw4.f6rOkeW);
                    float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f16 * (dSuqhX != null ? dSuqhX.whjgU : 1.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    if (j8bBm6Bc2 > TimelineKeyframeEngine.ezDzCv6 || oi1me3gJ(wrzndvw3, list, wrzndvw4, map2)) {
                        List list10 = list9;
                        ArrayList arrayList8 = arrayList6;
                        j3 = j;
                        arrayList8.add(new TeyuR(wrzndvw4.f6rOkeW, JDp16(wrzndvw4, lfmxk.f6rOkeW, m9fuur2, this.ezDzCv6.whjgU, j3), j8bBm6Bc2));
                        wrzndvw3 = wrzndvw;
                        map5 = map;
                        arrayList7 = arrayList8;
                        list9 = list10;
                    }
                }
                j3 = j;
                arrayList7 = arrayList6;
            }
        }
        List list11 = list9;
        ArrayList arrayList9 = arrayList7;
        if (arrayList9.isEmpty() && !lZYtqcA.ezDzCv6(s3jQSesO)) {
            return 0;
        }
        BC2Y2x bC2Y2x5 = new BC2Y2x(f14, f15, this.ezDzCv6.l844Z);
        float[] wZgCypW = DepthMeshTextureRenderer.wZgCypW(f14, f15, this.ezDzCv6.whjgU, 8);
        qZUxm6b qzuxm6b = this.ezDzCv6.l844Z;
        if (qzuxm6b != null) {
            wZgCypW = qzuxm6b.whjgU(wZgCypW);
        }
        float[] fArr8 = wZgCypW;
        float[] jdqpC = EffectDef_wMIEmhTEE.jdqpC(this.ezDzCv6.whjgU, f15);
        MfuBd mfuBd2 = s3jQSesO.l844Z;
        if (mfuBd2.f6rOkeW) {
            float f17 = mfuBd2.whjgU;
            f = TimelineKeyframeEngine.ezDzCv6;
            if (f17 > TimelineKeyframeEngine.ezDzCv6) {
                Ads_z = true;
                int UI_i9 = i >= 1 ? 1 : i;
                if (i2 >= 1) {
                    float f18 = f;
                    arrayList = arrayList9;
                    f2 = f18;
                    z2 = true;
                    map3 = map2;
                    i3 = 1;
                    wrzndvw2 = wrzndvw;
                    list3 = list2;
                    map4 = map;
                    j2 = j;
                } else {
                    float f19 = f;
                    arrayList = arrayList9;
                    f2 = f19;
                    z2 = true;
                    map3 = map2;
                    i3 = i2;
                    list3 = list2;
                    map4 = map;
                    j2 = j;
                    wrzndvw2 = wrzndvw;
                }
                float[] tGbU5au = tGbU5au(wrzndvw2, j2, list3, map4, map3);
                HashMap hashMap = this.AAWjF6fH;
                yhinQsE = s3jQSesO.ezDzCv6;
                if ((yhinQsE.f6rOkeW || yhinQsE.l844Z <= f2) && !Ads_z && this.ezDzCv6.WfEYtijf == null) {
                    fArr = fArr8;
                    z3 = false;
                } else {
                    fArr = fArr8;
                    z3 = z2;
                }
                qcmlacwn = this;
                int i10 = i3;
                boolean z6 = z5;
                arrayList2 = arrayList;
                float f20 = f14;
                f3 = f15;
                Map map6 = map;
                gBIdZl gbidzl = new gBIdZl(arrayList2, s3jQSesO, UI_i9, i10, bC2Y2x5, fArr, jdqpC, tGbU5au, hashMap, z6, z3);
                fArr2 = fArr;
                fArr3 = jdqpC;
                bC2Y2x = bC2Y2x5;
                if (arrayList2.isEmpty() && qcmlacwn.nRQYckxJL(wrzndvw, list)) {
                    DataModel_yluye yluyeVar3 = qcmlacwn.ezDzCv6.O6GpiiET;
                    if (yluyeVar3 != null) {
                        boolean z7 = qcmlacwn.wZgCypW.wG8XtF || qcmlacwn.ezDzCv6.ABtCvv || qcmlacwn.ezDzCv6.s58UT5AXy;
                        long longValue = ((Number) yluyeVar3.ADIKda).longValue();
                        long longValue2 = ((Number) yluyeVar3.AAWjF6fH).longValue();
                        if (longValue2 <= longValue) {
                            list8 = list11;
                        } else {
                            int i11 = z7 ? 8 : 4;
                            int i12 = 0;
                            ArrayList arrayList10 = new ArrayList(i11);
                            while (i12 < i11) {
                                float f21 = (i12 + 0.5f) / i11;
                                ArrayList arrayList11 = arrayList10;
                                long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC((f21 * (longValue2 - longValue)) + longValue);
                                if (RJNeFuOXC < 0) {
                                    RJNeFuOXC = 0;
                                }
                                arrayList11.add(new s7imT48h(RJNeFuOXC, f21));
                                i12++;
                                arrayList10 = arrayList11;
                            }
                            list8 = arrayList10;
                        }
                        List scaleMotionBlurSamples = MotionBlurLayerManager.scaleMotionBlurSamples(this, wrzndvw.f6rOkeW, list8, longValue, longValue2);
                        if (scaleMotionBlurSamples.size() < 2) {
                            Iae6nVod2 = list11;
                        } else {
                            int size = scaleMotionBlurSamples.size() / 2;
                            ArrayList arrayList12 = new ArrayList();
                            int i13 = 0;
                            for (Object obj2 : scaleMotionBlurSamples) {
                                int i14 = i13 + 1;
                                if (i13 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                if (i13 != size) {
                                    arrayList12.add(obj2);
                                }
                                i13 = i14;
                            }
                            Iae6nVod2 = BVWVeKmIb.Iae6nVod2(arrayList12, scaleMotionBlurSamples.get(size));
                        }
                        if (!Iae6nVod2.isEmpty()) {
                            xuhRWx0Hg xuhrwx0hg = qcmlacwn.ezDzCv6;
                            DataModel_yluye yluyeVar4 = xuhrwx0hg.w1oFEcp8 == 0 ? xuhrwx0hg.rGxYDgGQl : null;
                            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
                            if (ABtCvv < 16) {
                                ABtCvv = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
                            for (Object obj3 : list) {
                                linkedHashMap2.put(((wrznDVW) obj3).f6rOkeW, obj3);
                            }
                            char Ads_c10 = '\n';
                            ArrayList arrayList13 = new ArrayList(vughN.nRQYckxJL(Iae6nVod2, 10));
                            for (s7imT48h s7imt48h2 : Iae6nVod2) {
                                if (yluyeVar4 != null) {
                                    ixiNe ixine3 = ixiNe.ADIKda;
                                    ixine = EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar4.ADIKda, (ixiNe) yluyeVar4.AAWjF6fH, MotionBlurLayerManager.unscaleSampleFrac(qcmlacwn, wrzndvw, s7imt48h2.whjgU));
                                } else {
                                    ixine = qcmlacwn.ezDzCv6.whjgU;
                                }
                                ArrayList arrayList14 = gbidzl.f6rOkeW;
                                ArrayList arrayList15 = new ArrayList();
                                int size2 = arrayList14.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    int i16 = i15 + 1;
                                    TeyuR teyuR2 = (TeyuR) arrayList14.get(i15);
                                    ixiNe ixine4 = ixine;
                                    wrznDVW wrzndvw5 = (wrznDVW) linkedHashMap2.get(teyuR2.f6rOkeW);
                                    if (wrzndvw5 == null) {
                                        s7imt48h = s7imt48h2;
                                        arrayList3 = arrayList14;
                                        Ads_i8 = size2;
                                        bC2Y2x4 = bC2Y2x;
                                        fArr6 = fArr2;
                                        fArr7 = fArr3;
                                        yluyeVar2 = yluyeVar4;
                                        qcmlacwn3 = qcmlacwn;
                                        teyuR = null;
                                        ixine2 = ixine4;
                                        arrayList4 = arrayList15;
                                        arrayList5 = arrayList13;
                                        linkedHashMap = linkedHashMap2;
                                    } else {
                                        ArrayList arrayList16 = arrayList13;
                                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                        DataModel_yluye yluyeVar5 = (DataModel_yluye) qcmlacwn.ezDzCv6.rj2oTU.get(wrzndvw5.f6rOkeW);
                                        if (yluyeVar5 != null) {
                                            m9fuUr m9fuur3 = (m9fuUr) yluyeVar5.ADIKda;
                                            arrayList3 = arrayList14;
                                            m9fuUr m9fuur4 = (m9fuUr) yluyeVar5.AAWjF6fH;
                                            yluyeVar = yluyeVar5;
                                            float f22 = s7imt48h2.whjgU;
                                            m9fuur3.getClass();
                                            m9fuur4.getClass();
                                            m9fuur = PoseTrack_fr1.wZgCypW(m9fuur3, m9fuur4, f22);
                                        } else {
                                            yluyeVar = yluyeVar5;
                                            arrayList3 = arrayList14;
                                            m9fuur = (m9fuUr) map6.get(wrzndvw5.f6rOkeW);
                                            if (m9fuur == null) {
                                                m9fuur = wrzndvw5.l844Z;
                                            }
                                        }
                                        m9fuUr m9fuur5 = m9fuur;
                                        int i17 = size2;
                                        lfMxK lfEweIeJ2 = qcmlacwn.lfEweIeJ(wrzndvw5, s7imt48h2.f6rOkeW);
                                        if (lfEweIeJ2 == null || lfEweIeJ2.ezDzCv6) {
                                            Ads_i8 = i17;
                                        } else {
                                            Ads_i8 = i17;
                                            qcmlacwn.wZgCypW.jFnKp(wrzndvw5, "scene shutter source loading");
                                        }
                                        if (lfEweIeJ2 == null || (guo9vfan = lfEweIeJ2.f6rOkeW) == null) {
                                            BR5hKZl9 bR5hKZl92 = wrzndvw5.ul9uLJUM;
                                            bR5hKZl92.getClass();
                                            guo9vfan = ((uPkbNEF) bR5hKZl92).f6rOkeW;
                                        }
                                        if (yluyeVar == null) {
                                            j8bBm6Bc = teyuR2.ezDzCv6;
                                            guo9vfan2 = guo9vfan;
                                        } else {
                                            float f23 = m9fuur5.UgSSdblux;
                                            DSuqhX dSuqhX2 = (DSuqhX) map2.get(wrzndvw5.f6rOkeW);
                                            guo9vfan2 = guo9vfan;
                                            j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f23 * (dSuqhX2 != null ? dSuqhX2.whjgU : 1.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                        }
                                        String str2 = wrzndvw5.f6rOkeW;
                                        long j4 = s7imt48h2.f6rOkeW;
                                        s7imt48h = s7imt48h2;
                                        bC2Y2x4 = bC2Y2x;
                                        fArr6 = fArr2;
                                        fArr7 = fArr3;
                                        yluyeVar2 = yluyeVar4;
                                        qcmlacwn3 = qcmlacwn;
                                        arrayList4 = arrayList15;
                                        arrayList5 = arrayList16;
                                        float f24 = j8bBm6Bc;
                                        ixine2 = ixine4;
                                        linkedHashMap = linkedHashMap3;
                                        teyuR = new TeyuR(str2, qcmlacwn3.JDp16(wrzndvw5, guo9vfan2, m9fuur5, ixine2, j4), f24);
                                    }
                                    if (teyuR != null) {
                                        arrayList4.add(teyuR);
                                    }
                                    map6 = map;
                                    ixine = ixine2;
                                    arrayList15 = arrayList4;
                                    arrayList13 = arrayList5;
                                    linkedHashMap2 = linkedHashMap;
                                    fArr2 = fArr6;
                                    i15 = i16;
                                    arrayList14 = arrayList3;
                                    size2 = Ads_i8;
                                    fArr3 = fArr7;
                                    yluyeVar4 = yluyeVar2;
                                    bC2Y2x = bC2Y2x4;
                                    qcmlacwn = qcmlacwn3;
                                    s7imt48h2 = s7imt48h;
                                }
                                ixiNe ixine5 = ixine;
                                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                                BC2Y2x bC2Y2x6 = bC2Y2x;
                                float[] fArr9 = fArr2;
                                float[] fArr10 = fArr3;
                                DataModel_yluye yluyeVar6 = yluyeVar4;
                                GLRender_qcMlACWN qcmlacwn4 = qcmlacwn;
                                float f25 = f20;
                                float f26 = f3;
                                ArrayList arrayList17 = arrayList15;
                                ArrayList arrayList18 = arrayList13;
                                float[] wZgCypW2 = DepthMeshTextureRenderer.wZgCypW(f25, f26, ixine5, 8);
                                S3jQSesO s3jQSesO2 = gbidzl.whjgU;
                                int i18 = gbidzl.ezDzCv6;
                                int i19 = gbidzl.ul9uLJUM;
                                BC2Y2x bC2Y2x7 = gbidzl.l844Z;
                                qZUxm6b qzuxm6b2 = qcmlacwn4.ezDzCv6.l844Z;
                                if (qzuxm6b2 != null) {
                                    wZgCypW2 = qzuxm6b2.whjgU(wZgCypW2);
                                }
                                arrayList18.add(new gBIdZl(arrayList17, s3jQSesO2, i18, i19, bC2Y2x7, wZgCypW2, EffectDef_wMIEmhTEE.jdqpC(ixine5, f26), gbidzl.pCMOplmOO, gbidzl.ADIKda, gbidzl.AAWjF6fH, gbidzl.QVd7WzeM));
                                map6 = map;
                                f20 = f25;
                                f3 = f26;
                                arrayList13 = arrayList18;
                                linkedHashMap2 = linkedHashMap4;
                                fArr2 = fArr9;
                                fArr3 = fArr10;
                                yluyeVar4 = yluyeVar6;
                                Ads_c10 = '\n';
                                bC2Y2x = bC2Y2x6;
                                qcmlacwn = qcmlacwn4;
                            }
                            c = Ads_c10;
                            bC2Y2x2 = bC2Y2x;
                            fArr4 = fArr2;
                            fArr5 = fArr3;
                            qcmlacwn2 = qcmlacwn;
                            f4 = f3;
                            ArrayList arrayList19 = arrayList13;
                            gBIdZl gbidzl2 = (gBIdZl) BVWVeKmIb.K54fJgGL(arrayList19);
                            if (!arrayList19.isEmpty()) {
                                int size3 = arrayList19.size();
                                int i20 = 0;
                                loop7: while (i20 < size3) {
                                    Object obj4 = arrayList19.get(i20);
                                    i20++;
                                    gBIdZl gbidzl3 = (gBIdZl) obj4;
                                    if (Arrays.equals(gbidzl3.UgSSdblux, gbidzl2.UgSSdblux) && gbidzl3.f6rOkeW.size() == gbidzl2.f6rOkeW.size()) {
                                        Iterable udFZ2CUi = oq9Xze3p.udFZ2CUi(gbidzl3.f6rOkeW);
                                        if (!(udFZ2CUi instanceof Collection) || !((Collection) udFZ2CUi).isEmpty()) {
                                            Iterator it2 = udFZ2CUi.iterator();
                                            do {
                                                vga4y9f vga4y9fVar = (vga4y9f) it2;
                                                if (vga4y9fVar.QVd7WzeM) {
                                                    nextInt = vga4y9fVar.nextInt();
                                                    if (((TeyuR) gbidzl3.f6rOkeW.get(nextInt)).ezDzCv6 != ((TeyuR) gbidzl2.f6rOkeW.get(nextInt)).ezDzCv6) {
                                                        break loop7;
                                                    }
                                                }
                                            } while (EffectDef_kpF3wsvz.efpUr(((TeyuR) gbidzl3.f6rOkeW.get(nextInt)).whjgU.HFMOOd6dn, ((TeyuR) gbidzl2.f6rOkeW.get(nextInt)).whjgU.HFMOOd6dn));
                                        }
                                    }
                                    list4 = arrayList19;
                                    break;
                                }
                            }
                        }
                    }
                    bC2Y2x2 = bC2Y2x;
                    fArr4 = fArr2;
                    fArr5 = fArr3;
                    qcmlacwn2 = qcmlacwn;
                    f4 = f3;
                    list4 = list11;
                    c = '\n';
                    qcmlacwn2.ETXmI.getClass();
                    if (list4.isEmpty()) {
                        ywxpk3 = qcmlacwn2.rDKpR1().efpUr(gbidzl, qcmlacwn2.nRQYckxJL(wrzndvw, list), true);
                        c8 = 5;
                        f5 = f4;
                    } else {
                        GLRender_q04aYW rDKpR1 = qcmlacwn2.rDKpR1();
                        GLRender_y6W7x y6w7x = rDKpR1.HyZdy;
                        UI_un0 un0Var = rDKpR1.DeqBrqJkz;
                        GLRender_NOXDWhz nOXDWhz = rDKpR1.rj2oTU;
                        if (list4.size() < 2) {
                            gBIdZl gbidzl4 = (gBIdZl) BVWVeKmIb.Jtx7w0m(list4);
                            if (gbidzl4 != null) {
                                wDcZsq = rDKpR1.efpUr(gbidzl4, true, true);
                                c7 = 5;
                                f5 = f4;
                            }
                            UI_c6 = 5;
                            f5 = f4;
                            wDcZsq = null;
                            c7 = UI_c6;
                        } else {
                            Map map7 = ((gBIdZl) BVWVeKmIb.K54fJgGL(list4)).ADIKda;
                            ArrayList ezDzCv6 = rDKpR1.ezDzCv6(map7, false, false);
                            System.nanoTime();
                            final DataModel_TXEfk3 tXEfk33 = new DataModel_TXEfk3();
                            final DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                            final DataModel_xFIPftT xfipftt3 = new DataModel_xFIPftT();
                            xfipftt3.ADIKda = -1;
                            try {
                                final yWXPk YjE2wtb2 = GLRender_q04aYW.YjE2wtb2(rDKpR1, list4, eyVXRY, xfipftt3, tXEfk33, 0);
                                q04ayw = rDKpR1;
                                if (YjE2wtb2 == null) {
                                    nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                    UI_c6 = 5;
                                    f5 = f4;
                                    wDcZsq = null;
                                    c7 = UI_c6;
                                } else {
                                    try {
                                        LPY1tlpd lPY1tlpd = YjE2wtb2.f6rOkeW;
                                        final int DataModel_i21 = lPY1tlpd.whjgU;
                                        final int i22 = lPY1tlpd.ezDzCv6;
                                        try {
                                            nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                            c5 = 5;
                                        } catch (Exception unused) {
                                            ywxpk = YjE2wtb2;
                                            c2 = 5;
                                        }
                                        try {
                                            try {
                                                Graphics_k91.RJNeFuOXC(y6w7x, BVWVeKmIb.tDwmhV29(ezDzCv6, 5), 1, new GLRender_rCug6mX1(q04ayw, DataModel_i21, i22, 0));
                                                q04ayw.EdgpIq.whjgU();
                                                tXEfk3 = new DataModel_TXEfk3();
                                                tXEfk32 = new DataModel_TXEfk3();
                                                yLL1s udFZ2CUi2 = oq9Xze3p.udFZ2CUi(list4);
                                                DZhHX dZhHX = new DZhHX(q04ayw, ezDzCv6, 0);
                                                try {
                                                    dLG4I dlg4i = new dLG4I() { // from class: pJYG6T
                                                        @Override // defpackage.dLG4I
                                                        public final Object invoke(Object obj5) {
                                                            int intValue = ((Integer) obj5).intValue();
                                                            yWXPk YjE2wtb22 = intValue == 0 ? yWXPk.this : GLRender_q04aYW.YjE2wtb2(q04ayw, list4, eyVXRY, xfipftt3, tXEfk33, intValue);
                                                            if (YjE2wtb22 == null) {
                                                                tXEfk32.ADIKda = true;
                                                                return null;
                                                            }
                                                            LPY1tlpd lPY1tlpd2 = YjE2wtb22.f6rOkeW;
                                                            if (lPY1tlpd2.whjgU == DataModel_i21 && lPY1tlpd2.ezDzCv6 == i22) {
                                                                return Integer.valueOf(lPY1tlpd2.f6rOkeW);
                                                            }
                                                            tXEfk3.ADIKda = true;
                                                            return null;
                                                        }
                                                    };
                                                    f5 = f4;
                                                    q04ayw = q04ayw;
                                                    list5 = list4;
                                                    ul9uLJUM = un0Var.ul9uLJUM(udFZ2CUi2, dZhHX, dlg4i);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    q04ayw = q04ayw;
                                                    nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                                    throw th;
                                                }
                                            } catch (Exception unused2) {
                                                f5 = f4;
                                                ywxpk = YjE2wtb2;
                                                c3 = c5;
                                                List list12 = list4;
                                                for (i4 = 0; i4 < 16 && GLES20.glGetError() != 0; i4++) {
                                                }
                                                wDcZsq = GLRender_q04aYW.wDcZsq(xfipftt3, list12, q04ayw, ywxpk);
                                                c4 = c3;
                                                nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                                c7 = c4;
                                                ywxpk3 = wDcZsq;
                                                c8 = c7;
                                                if (ywxpk3 == null) {
                                                }
                                            }
                                        } catch (Exception unused3) {
                                            ywxpk = YjE2wtb2;
                                            c2 = c5;
                                            f5 = f4;
                                            c3 = c2;
                                            List list122 = list4;
                                            while (i4 < 16) {
                                            }
                                            wDcZsq = GLRender_q04aYW.wDcZsq(xfipftt3, list122, q04ayw, ywxpk);
                                            c4 = c3;
                                            nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                            c7 = c4;
                                            ywxpk3 = wDcZsq;
                                            c8 = c7;
                                            if (ywxpk3 == null) {
                                            }
                                        }
                                        if (!tXEfk32.ADIKda && (ywxpk2 = (yWXPk) eyVXRY.ADIKda) != null) {
                                            if (ul9uLJUM && !tXEfk3.ADIKda) {
                                                long j5 = q04ayw.RJNeFuOXC + 1;
                                                q04ayw.RJNeFuOXC = j5;
                                                if (j5 != 1) {
                                                    if (j5 % 120 == 0) {
                                                    }
                                                    WfefWIz4 wfefWIz4 = (WfefWIz4) un0Var.ETXmI;
                                                    int i23 = wfefWIz4 == null ? wfefWIz4.ezDzCv6 : 0;
                                                    float f27 = lPY1tlpd.ul9uLJUM;
                                                    float f28 = lPY1tlpd.l844Z;
                                                    float f29 = lPY1tlpd.UgSSdblux;
                                                    float f30 = lPY1tlpd.HFMOOd6dn;
                                                    long j6 = q04ayw.LjzdkTaiR + 1;
                                                    q04ayw.LjzdkTaiR = j6;
                                                    yWXPk ywxpk4 = new yWXPk(new LPY1tlpd(i23, DataModel_i21, i22, f27, f28, f29, f30, j6), ywxpk2.whjgU, ywxpk2.ezDzCv6, ywxpk2.ul9uLJUM, tXEfk33.ADIKda);
                                                    nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                                    wDcZsq = ywxpk4;
                                                    c7 = c5;
                                                }
                                                list5.size();
                                                boolean z8 = y6w7x.AAWjF6fH;
                                                System.nanoTime();
                                                WfefWIz4 wfefWIz42 = (WfefWIz4) un0Var.ETXmI;
                                                if (wfefWIz42 == null) {
                                                }
                                                float f272 = lPY1tlpd.ul9uLJUM;
                                                float f282 = lPY1tlpd.l844Z;
                                                float f292 = lPY1tlpd.UgSSdblux;
                                                float f302 = lPY1tlpd.HFMOOd6dn;
                                                long j62 = q04ayw.LjzdkTaiR + 1;
                                                q04ayw.LjzdkTaiR = j62;
                                                yWXPk ywxpk42 = new yWXPk(new LPY1tlpd(i23, DataModel_i21, i22, f272, f282, f292, f302, j62), ywxpk2.whjgU, ywxpk2.ezDzCv6, ywxpk2.ul9uLJUM, tXEfk33.ADIKda);
                                                nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                                wDcZsq = ywxpk42;
                                                c7 = c5;
                                            }
                                            wDcZsq = GLRender_q04aYW.wDcZsq(xfipftt3, list5, q04ayw, ywxpk2);
                                            c4 = c5;
                                            nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                            c7 = c4;
                                        }
                                        nOXDWhz.AAWjF6fH(ezDzCv6, q04ayw.ADIKda(ezDzCv6, map7));
                                        UI_c6 = c5;
                                        wDcZsq = null;
                                        c7 = UI_c6;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                q04ayw = rDKpR1;
                            }
                        }
                        ywxpk3 = wDcZsq;
                        c8 = c7;
                    }
                    if (ywxpk3 == null) {
                        this.wZgCypW.jFnKp(wrzndvw, "scene loading");
                        return 0;
                    }
                    wrznDVW wrzndvw6 = wrzndvw;
                    if (ywxpk3.l844Z) {
                        this.wZgCypW.jFnKp(wrzndvw6, "scene member loading");
                    }
                    LPY1tlpd lPY1tlpd2 = ywxpk3.f6rOkeW;
                    final z47OdpLL4 z47odpll4 = this.ezDzCv6.WfEYtijf;
                    if (!lZYtqcA.f6rOkeW(s3jQSesO) && z47odpll4 == null) {
                        return lPY1tlpd2.f6rOkeW;
                    }
                    final int i24 = lPY1tlpd2.whjgU;
                    final int i25 = lPY1tlpd2.ezDzCv6;
                    float f31 = lPY1tlpd2.UgSSdblux;
                    if (f31 > TimelineKeyframeEngine.ezDzCv6) {
                        f6 = f31;
                        bC2Y2x3 = bC2Y2x2;
                    } else {
                        bC2Y2x3 = bC2Y2x2;
                        f6 = bC2Y2x3.ul9uLJUM;
                    }
                    float f32 = lPY1tlpd2.HFMOOd6dn;
                    if (f32 <= TimelineKeyframeEngine.ezDzCv6) {
                        f32 = bC2Y2x3.l844Z;
                    }
                    float f33 = f31 > TimelineKeyframeEngine.ezDzCv6 ? lPY1tlpd2.ul9uLJUM : bC2Y2x3.whjgU;
                    float f34 = f32 > TimelineKeyframeEngine.ezDzCv6 ? lPY1tlpd2.l844Z : bC2Y2x3.ezDzCv6;
                    if (Ads_z) {
                        float f35 = ywxpk3.ezDzCv6;
                        float f36 = ywxpk3.ul9uLJUM;
                        f11 = 2.0f;
                        RBMrQ CaRhJh1 = CaRhJh1(j, true);
                        if (CaRhJh1 == null) {
                            UI_f7 = f34;
                            f8 = f33;
                            Ads_f9 = f6;
                            f10 = f32;
                            list7 = list11;
                        } else {
                            wrznDVW wrzndvw7 = (wrznDVW) BVWVeKmIb.Jtx7w0m(list);
                            if (wrzndvw7 == null) {
                                Iterator it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        UI_f7 = f34;
                                        f8 = f33;
                                        obj = null;
                                        break;
                                    }
                                    obj = it3.next();
                                    UI_f7 = f34;
                                    f8 = f33;
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, wrzndvw6.f6rOkeW)) {
                                        break;
                                    }
                                    f34 = UI_f7;
                                    f33 = f8;
                                }
                                wrznDVW wrzndvw8 = (wrznDVW) obj;
                                if (wrzndvw8 != null) {
                                    wrzndvw6 = wrzndvw8;
                                }
                            } else {
                                UI_f7 = f34;
                                f8 = f33;
                                wrzndvw6 = wrzndvw7;
                            }
                            ?? arrayList20 = new ArrayList();
                            wrznDVW ul9uLJUM2 = CaRhJh1.ul9uLJUM(wrzndvw6.f6rOkeW);
                            if (ul9uLJUM2 != null) {
                                wrzndvw6 = ul9uLJUM2;
                            }
                            Iterator it4 = CaRhJh1.f6rOkeW(wrzndvw6).iterator();
                            while (it4.hasNext()) {
                                wrznDVW wrzndvw9 = (wrznDVW) it4.next();
                                if (arrayList20.size() >= 8) {
                                    break;
                                }
                                BR5hKZl9 bR5hKZl93 = wrzndvw9.ul9uLJUM;
                                p1HJVeMJ1 p1hjvemj1 = bR5hKZl93 instanceof p1HJVeMJ1 ? (p1HJVeMJ1) bR5hKZl93 : null;
                                if (p1hjvemj1 != null) {
                                    float f37 = p1hjvemj1.whjgU;
                                    Iterator it5 = it4;
                                    gfavR902F gfavr902f = p1hjvemj1.f6rOkeW;
                                    float f38 = f6;
                                    if (gfavr902f != gfavR902F.ETXmI && f37 > TimelineKeyframeEngine.ezDzCv6) {
                                        float f39 = f32;
                                        m9fuUr m9fuur6 = (m9fuUr) CaRhJh1.whjgU.get(wrzndvw9.f6rOkeW);
                                        if (m9fuur6 == null) {
                                            m9fuur6 = wrzndvw9.l844Z;
                                        }
                                        List list13 = lZYtqcA.f6rOkeW;
                                        boolean z9 = gfavr902f == gfavR902F.ADIKda;
                                        H2ruV ETXmI = MediaCodec_L8WylxF6.ETXmI(m9fuur6);
                                        H2ruV kYyJL6z = MediaCodec_L8WylxF6.kYyJL6z(m9fuur6);
                                        H2ruV h2ruV = p1hjvemj1.ezDzCv6;
                                        h2ruV.getClass();
                                        if (z9) {
                                            float f40 = fArr5[12];
                                            float f41 = fArr5[13];
                                            float f42 = fArr5[14];
                                            Ads_c9 = '\t';
                                            float f43 = -((fArr5[2] * f42) + (fArr5[1] * f41) + (fArr5[0] * f40));
                                            Ads_z4 = z9;
                                            float f44 = -((fArr5[6] * f42) + (fArr5[c8] * f41) + (fArr5[4] * f40));
                                            float f45 = -((fArr5[c] * f42) + (fArr5[9] * f41) + (fArr5[8] * f40));
                                            if (Math.abs(f43) > Float.MAX_VALUE || Math.abs(f44) > Float.MAX_VALUE || Math.abs(f45) > Float.MAX_VALUE) {
                                                Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                                                return 0;
                                            }
                                            float max = Math.max(f35, 1.0f) * 1000.0f;
                                            ETXmI = new H2ruV((kYyJL6z.f6rOkeW * max) + f43, (kYyJL6z.whjgU * max) + f44, (kYyJL6z.ezDzCv6 * max) + f45);
                                        } else {
                                            Ads_z4 = z9;
                                            Ads_c9 = '\t';
                                        }
                                        float f46 = ETXmI.ezDzCv6;
                                        float f47 = ETXmI.whjgU;
                                        float f48 = ETXmI.f6rOkeW;
                                        float f49 = (fArr4[8] * f46) + (fArr4[4] * f47) + (fArr4[0] * f48) + fArr4[12];
                                        float f50 = (fArr4[Ads_c9] * f46) + (fArr4[c8] * f47) + (fArr4[1] * f48) + fArr4[13];
                                        float f51 = (fArr4[11] * f46) + (fArr4[7] * f47) + (fArr4[3] * f48) + fArr4[15];
                                        if (f51 > 1.0E-4f) {
                                            float f52 = f49 / f51;
                                            float f53 = f50 / f51;
                                            if (Math.abs(f52) > Float.MAX_VALUE || Math.abs(f53) > Float.MAX_VALUE) {
                                                nA1dT = null;
                                            } else {
                                                float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc((Math.max(Math.abs(f52), Math.abs(f53)) - 0.9f) / 0.39999998f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                float f54 = 1.0f - ((3.0f - (j8bBm6Bc3 * 2.0f)) * (j8bBm6Bc3 * j8bBm6Bc3));
                                                if (f54 > TimelineKeyframeEngine.ezDzCv6) {
                                                    float f55 = 0.9989f;
                                                    if (!Ads_z4) {
                                                        f55 = Math.min(lZYtqcA.whjgU(-((fArr5[c] * f46) + (fArr5[6] * f47) + (fArr5[2] * f48) + fArr5[14]), f35, f36), 0.9989f);
                                                    }
                                                    float f56 = f55;
                                                    float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc(f37, TimelineKeyframeEngine.ezDzCv6, 4.0f);
                                                    nA1dT = new NA1dT((f52 + 1.0f) / 2.0f, (f53 + 1.0f) / 2.0f, f56, f54, h2ruV.f6rOkeW * j8bBm6Bc4, h2ruV.whjgU * j8bBm6Bc4, h2ruV.ezDzCv6 * j8bBm6Bc4);
                                                }
                                            }
                                            if (nA1dT != null) {
                                                arrayList20.add(nA1dT);
                                            }
                                            it4 = it5;
                                            f6 = f38;
                                            f32 = f39;
                                        }
                                        nA1dT = null;
                                        if (nA1dT != null) {
                                        }
                                        it4 = it5;
                                        f6 = f38;
                                        f32 = f39;
                                    }
                                    it4 = it5;
                                    f6 = f38;
                                }
                            }
                            Ads_f9 = f6;
                            f10 = f32;
                            list7 = arrayList20;
                        }
                        list6 = list7;
                    } else {
                        UI_f7 = f34;
                        f8 = f33;
                        Ads_f9 = f6;
                        f10 = f32;
                        f11 = 2.0f;
                        list6 = list11;
                    }
                    GLRender_bc9lbTAx bc9lbtax3 = this.tGbU5au;
                    if (bc9lbtax3 == null) {
                        bc9lbtax3 = new GLRender_bc9lbTAx(this.QVd7WzeM, this.yzolvGg, new eGjgeh4(this, 0), new zwBsJ4Ra(this, 1));
                        this.tGbU5au = bc9lbtax3;
                    }
                    final GLRender_bc9lbTAx bc9lbtax4 = bc9lbtax3;
                    int i26 = lPY1tlpd2.f6rOkeW;
                    int i27 = ywxpk3.whjgU;
                    float f57 = ywxpk3.ezDzCv6;
                    float f58 = ywxpk3.ul9uLJUM;
                    float f59 = i24;
                    float f60 = f59 / Ads_f9;
                    float f61 = ((TimelineKeyframeEngine.ezDzCv6 - f8) / Ads_f9) * f59;
                    float f62 = (1.0f - ((TimelineKeyframeEngine.ezDzCv6 - UI_f7) / f10)) * i25;
                    if (z47odpll4 != null) {
                        GLRender_JSgGb7 jSgGb72 = this.JDp16;
                        jSgGb72.getClass();
                        float f63 = jSgGb72.ezDzCv6.f6rOkeW.whjgU;
                        float f64 = z47odpll4.whjgU;
                        i5 = i26;
                        float M2b6zB = EffectDef_IbZHUkiv.M2b6zB(z47odpll4.f6rOkeW.ul9uLJUM, z47odpll4.ezDzCv6, f60);
                        float f65 = 0.12f * f63 * f60;
                        f13 = TimelineKeyframeEngine.ezDzCv6;
                        if (M2b6zB <= TimelineKeyframeEngine.ezDzCv6) {
                            i6 = i27;
                            f12 = f57;
                            jSgGb7 = jSgGb72;
                            i7 = i24;
                        } else if (f65 <= TimelineKeyframeEngine.ezDzCv6 || f58 <= f57) {
                            i6 = i27;
                            f12 = f57;
                            jSgGb7 = jSgGb72;
                            i7 = i24;
                            f13 = TimelineKeyframeEngine.ezDzCv6;
                        } else {
                            float OR3ZV9Ue = EffectDef_IbZHUkiv.OR3ZV9Ue(f64, f63);
                            jSgGb7 = jSgGb72;
                            i7 = i24;
                            float tan = (f63 / f11) / ((float) Math.tan(Math.toRadians(20.0d)));
                            float tGbU5au2 = EffectDef_IbZHUkiv.tGbU5au(EffectDef_IbZHUkiv.OR3ZV9Ue(Math.max(f57, 0.001f), f63), OR3ZV9Ue, M2b6zB, f65);
                            i6 = i27;
                            float tGbU5au3 = EffectDef_IbZHUkiv.tGbU5au(EffectDef_IbZHUkiv.OR3ZV9Ue(f58, f63), OR3ZV9Ue, M2b6zB, f65);
                            float OR3ZV9Ue2 = (EffectDef_IbZHUkiv.OR3ZV9Ue(f58, f63) - OR3ZV9Ue) * (EffectDef_IbZHUkiv.OR3ZV9Ue(Math.max(f57, 0.001f), f63) - OR3ZV9Ue);
                            f13 = TimelineKeyframeEngine.ezDzCv6;
                            if (OR3ZV9Ue2 >= TimelineKeyframeEngine.ezDzCv6 && Math.max(tGbU5au2, tGbU5au3) < 0.5f) {
                                f12 = f57;
                            } else {
                                f12 = f57;
                                nAQmzX = new NAQmzX(f12, f58 - f57, tan, OR3ZV9Ue, M2b6zB, f65);
                                if (nAQmzX != null) {
                                    pHJ6sLngz2 = null;
                                    i24 = i7;
                                } else {
                                    i24 = i7;
                                    final GLRender_JSgGb7 jSgGb73 = jSgGb7;
                                    pHJ6sLngz2 = new GDlMcAC() { // from class: PHJ6sLngz
                                        @Override // defpackage.GDlMcAC
                                        public final Object whjgU(Object obj5, Object obj6, Object obj7) {
                                            int i28 = i24;
                                            int i29 = i25;
                                            NAQmzX nAQmzX2 = nAQmzX;
                                            z47OdpLL4 z47odpll42 = z47odpll4;
                                            int intValue = ((Integer) obj5).intValue();
                                            int intValue2 = ((Integer) obj6).intValue();
                                            int intValue3 = ((Integer) obj7).intValue();
                                            GLRender_JSgGb7 jSgGb74 = GLRender_JSgGb7.this;
                                            tw5kSC8X tw5ksc8x = jSgGb74.ADIKda;
                                            Trace.beginSection("kf:dof");
                                            try {
                                                return Boolean.valueOf(jSgGb74.rDKpR1().K9OlLG(intValue, intValue2, i28, i29, nAQmzX2, z47odpll42.ul9uLJUM, intValue3) != 0);
                                            } finally {
                                                Trace.endSection();
                                            }
                                        }
                                    };
                                }
                                pHJ6sLngz = pHJ6sLngz2;
                            }
                        }
                        nAQmzX = null;
                        if (nAQmzX != null) {
                        }
                        pHJ6sLngz = pHJ6sLngz2;
                    } else {
                        i5 = i26;
                        i6 = i27;
                        f12 = f57;
                        f13 = TimelineKeyframeEngine.ezDzCv6;
                        pHJ6sLngz = null;
                    }
                    int i28 = i24;
                    int i29 = i6;
                    int i30 = i5;
                    final YPJkN yPJkN2 = new YPJkN(i30, i28, i25, i29, f12, f58, s3jQSesO, f60, f5, f61, f62, list6, pHJ6sLngz);
                    GLRender_eiF65DCY eif65dcy = bc9lbtax4.f6rOkeW;
                    GLRender_iAknp iaknp = bc9lbtax4.l844Z;
                    if ((lZYtqcA.f6rOkeW(s3jQSesO) || pHJ6sLngz != null) && i28 > 0 && i25 > 0) {
                        ArrayList arrayList21 = new ArrayList(0);
                        bc9lbtax4.ul9uLJUM();
                        bc9lbtax4.wZgCypW = null;
                        WorkMgr_w0 w0Var = bc9lbtax4.ADIKda;
                        if (bc9lbtax4.pCMOplmOO == 0) {
                            int[] iArr = new int[1];
                            eif65dcy.getClass();
                            GLES20.glGenFramebuffers(1, iArr, 0);
                            int i31 = iArr[0];
                            bc9lbtax4.pCMOplmOO = i31;
                            if (i31 == 0) {
                                bc9lbtax4.UgSSdblux("fbo", "scene post: Ads_no framebuffer");
                                bc9lbtax = bc9lbtax4;
                                str = bc9lbtax.wZgCypW;
                                if (str == null) {
                                    str = lwH0w.yzolvGg("Ads_no ", "x", i28, " targets", i25);
                                }
                                arrayList21.add("all stages: ".concat(str));
                                bc9lbtax.ul9uLJUM();
                                k6fzuJ = new K6fzuJ(i30, BVWVeKmIb.RB9Whqf(arrayList21, "; ", null, null, null, 62));
                                th = null;
                            }
                        }
                        bc9lbtax4.AAWjF6fH = null;
                        Object K9OlLG = w0Var.K9OlLG(new DataModel_yluye(Integer.valueOf(i28), Integer.valueOf(i25)), new t8uXYFVy(8));
                        if (K9OlLG == null) {
                            Analytics_xd5R7wH.UgSSdblux("Required value was null.");
                            return 0;
                        }
                        XsqtT4 xsqtT4 = (XsqtT4) K9OlLG;
                        int[] iArr2 = xsqtT4.f6rOkeW;
                        try {
                            if (iArr2[0] == 0 || iArr2[1] == 0) {
                                int f6rOkeW = bc9lbtax4.f6rOkeW(i28, i25);
                                int f6rOkeW2 = f6rOkeW != 0 ? bc9lbtax4.f6rOkeW(i28, i25) : 0;
                                if (f6rOkeW == 0 || f6rOkeW2 == 0) {
                                    bc9lbtax = bc9lbtax4;
                                    if (f6rOkeW != 0) {
                                        bc9lbtax.ul9uLJUM.invoke(Integer.valueOf(f6rOkeW));
                                    }
                                    oKNEx8s4 oknex8s4 = (oKNEx8s4) ((LinkedHashMap) w0Var.ETXmI).remove(new DataModel_yluye(Integer.valueOf(i28), Integer.valueOf(i25)));
                                    if (oknex8s4 != null) {
                                        ((dLG4I) w0Var.QVd7WzeM).invoke(oknex8s4.f6rOkeW);
                                    }
                                    bc9lbtax.UgSSdblux(lwH0w.AAWjF6fH("full:", i28, "x", i25), lwH0w.yzolvGg("scene post: Ads_no ", "x", i28, " targets; post skipped", i25));
                                    str = bc9lbtax.wZgCypW;
                                    if (str == null) {
                                    }
                                    arrayList21.add("all stages: ".concat(str));
                                    bc9lbtax.ul9uLJUM();
                                    k6fzuJ = new K6fzuJ(i30, BVWVeKmIb.RB9Whqf(arrayList21, "; ", null, null, null, 62));
                                    th = null;
                                } else {
                                    iArr2[0] = f6rOkeW;
                                    iArr2[1] = f6rOkeW2;
                                    bc9lbtax4.AAWjF6fH = xsqtT4;
                                }
                            } else {
                                bc9lbtax4.AAWjF6fH = xsqtT4;
                            }
                            YhinQsE yhinQsE2 = s3jQSesO.ezDzCv6;
                            if (yhinQsE2.f6rOkeW && yhinQsE2.l844Z > f13) {
                                if (i29 == 0) {
                                    bc9lbtax4.QVd7WzeM("fog-depth", "scene fog skipped: the scene pass produced Ads_no depth");
                                    arrayList21.add("fog: the scene pass produced Ads_no depth");
                                } else {
                                    final int i32 = 1;
                                    GLRender_bc9lbTAx.ADIKda(bc9lbtax4, xfipftt, arrayList21, "fog", new dLG4I() { // from class: NfXUaf
                                        /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
                                        
                                            return null;
                                         */
                                        @Override // defpackage.dLG4I
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object invoke(Object obj5) {
                                            boolean z10;
                                            String str3;
                                            GLRender_jHcWGXEij jhcwgxeij;
                                            boolean z11;
                                            boolean z12;
                                            float f66;
                                            float f67;
                                            String str4;
                                            int i33;
                                            int i34;
                                            int i35;
                                            int i36;
                                            int i37 = i32;
                                            DataModel_xFIPftT xfipftt4 = xfipftt;
                                            YPJkN yPJkN3 = yPJkN2;
                                            GLRender_bc9lbTAx bc9lbtax5 = bc9lbtax4;
                                            switch (i37) {
                                                case 0:
                                                    int intValue = ((Integer) obj5).intValue();
                                                    int i38 = xfipftt4.ADIKda;
                                                    float[] fArr11 = bc9lbtax5.LyrUgTu;
                                                    float[] fArr12 = bc9lbtax5.ETXmI;
                                                    GLRender_eiF65DCY eif65dcy2 = bc9lbtax5.f6rOkeW;
                                                    float[] fArr13 = bc9lbtax5.yzolvGg;
                                                    GLRender_iAknp iaknp2 = bc9lbtax5.l844Z;
                                                    GLRender_jHcWGXEij AAWjF6fH = bc9lbtax5.AAWjF6fH(new t8uXYFVy(7), "visibility");
                                                    if (AAWjF6fH != null) {
                                                        int i39 = AAWjF6fH.whjgU;
                                                        int i40 = AAWjF6fH.f6rOkeW;
                                                        GLRender_jHcWGXEij AAWjF6fH2 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(9), "flare");
                                                        if (AAWjF6fH2 != null) {
                                                            int i41 = AAWjF6fH2.whjgU;
                                                            int i42 = AAWjF6fH2.f6rOkeW;
                                                            if (bc9lbtax5.QVd7WzeM == 0) {
                                                                str3 = "x";
                                                                jhcwgxeij = AAWjF6fH2;
                                                                int f6rOkeW3 = bc9lbtax5.f6rOkeW(8, 1);
                                                                bc9lbtax5.QVd7WzeM = f6rOkeW3;
                                                                if (f6rOkeW3 == 0) {
                                                                    bc9lbtax5.UgSSdblux("vis", "scene flare skipped: Ads_no visibility target");
                                                                } else {
                                                                    iaknp2.getClass();
                                                                    GLES20.glBindTexture(3553, f6rOkeW3);
                                                                    eif65dcy2.getClass();
                                                                    GLES20.glTexParameteri(3553, 10241, 9728);
                                                                    GLES20.glTexParameteri(3553, 10240, 9728);
                                                                }
                                                            } else {
                                                                str3 = "x";
                                                                jhcwgxeij = AAWjF6fH2;
                                                            }
                                                            S3jQSesO s3jQSesO3 = yPJkN3.UgSSdblux;
                                                            int i43 = yPJkN3.ezDzCv6;
                                                            float f68 = yPJkN3.HFMOOd6dn;
                                                            float f69 = yPJkN3.pCMOplmOO;
                                                            int i44 = yPJkN3.whjgU;
                                                            int i45 = yPJkN3.f6rOkeW;
                                                            MfuBd mfuBd3 = s3jQSesO3.l844Z;
                                                            List tDwmhV29 = BVWVeKmIb.tDwmhV29(yPJkN3.QVd7WzeM, 8);
                                                            vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr12);
                                                            vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr13);
                                                            vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr11);
                                                            Iterator it6 = tDwmhV29.iterator();
                                                            int i46 = 0;
                                                            while (true) {
                                                                Iterator it7 = it6;
                                                                if (it6.hasNext()) {
                                                                    Object next = it7.next();
                                                                    int i47 = i46 + 1;
                                                                    if (i46 < 0) {
                                                                        oq9Xze3p.Je7HgT();
                                                                        throw null;
                                                                    }
                                                                    NA1dT nA1dT2 = (NA1dT) next;
                                                                    int i48 = i46 * 4;
                                                                    int i49 = i46;
                                                                    float f70 = nA1dT2.f6rOkeW;
                                                                    fArr12[i48] = f70;
                                                                    int i50 = i48 + 1;
                                                                    float f71 = nA1dT2.whjgU;
                                                                    fArr12[i50] = f71;
                                                                    int DataModel_i51 = i48 + 2;
                                                                    fArr12[DataModel_i51] = nA1dT2.ezDzCv6;
                                                                    int UI_i52 = i48 + 3;
                                                                    fArr12[UI_i52] = 1.0f;
                                                                    fArr13[i48] = i45 * f70;
                                                                    fArr13[i50] = i44 * f71;
                                                                    float[] fArr14 = fArr11;
                                                                    fArr13[DataModel_i51] = EffectDef_p54LN8d.j8bBm6Bc(mfuBd3.whjgU, TimelineKeyframeEngine.ezDzCv6, 4.0f) * nA1dT2.ul9uLJUM;
                                                                    fArr13[UI_i52] = 1.0f;
                                                                    int i53 = i49 * 3;
                                                                    fArr14[i53] = nA1dT2.l844Z;
                                                                    fArr14[i53 + 1] = nA1dT2.UgSSdblux;
                                                                    fArr14[i53 + 2] = nA1dT2.HFMOOd6dn;
                                                                    it6 = it7;
                                                                    i46 = i47;
                                                                    mfuBd3 = mfuBd3;
                                                                    fArr11 = fArr14;
                                                                } else {
                                                                    MfuBd mfuBd4 = mfuBd3;
                                                                    float[] fArr15 = fArr11;
                                                                    float f72 = 0.012f * f69 * f68;
                                                                    GLRender_iAknp.wZgCypW(iaknp2, bc9lbtax5.QVd7WzeM);
                                                                    iaknp2.getClass();
                                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                        bc9lbtax5.UgSSdblux("fbo:8x1", "scene post target 8x1 incomplete; stage skipped");
                                                                    } else {
                                                                        GLES20.glViewport(0, 0, 8, 1);
                                                                        GLES20.glUseProgram(i40);
                                                                        bc9lbtax5.whjgU(AAWjF6fH, "uDepth", 0, i43);
                                                                        int f6rOkeW4 = AAWjF6fH.f6rOkeW("uLight");
                                                                        fArr12.getClass();
                                                                        GLES20.glUniform4fv(f6rOkeW4, 8, fArr12, 0);
                                                                        float f73 = i45;
                                                                        float f74 = i44;
                                                                        GLES20.glUniform2f(AAWjF6fH.f6rOkeW("uTapRadius"), f72 / f73, f72 / f74);
                                                                        GLES20.glUniform1f(AAWjF6fH.f6rOkeW("uHasDepth"), i43 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                                                        if (i39 < 0) {
                                                                            bc9lbtax5.UgSSdblux("apos:" + i40, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                        } else {
                                                                            GLES20.glEnableVertexAttribArray(i39);
                                                                            GLRender_iAknp.whjgU(iaknp2, i39, yd76zTXPk.f6rOkeW);
                                                                            GLES20.glDrawArrays(5, 0, 4);
                                                                            GLES20.glDisableVertexAttribArray(i39);
                                                                            for (int i54 = 1; -1 < i54; i54--) {
                                                                                iaknp2.f6rOkeW(i54);
                                                                                GLES20.glBindTexture(3553, 0);
                                                                            }
                                                                            GLRender_iAknp.wZgCypW(iaknp2, intValue);
                                                                            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                String str5 = str3;
                                                                                bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i45, str5, i44), lwH0w.yzolvGg("scene post target ", str5, i45, " incomplete; stage skipped", i44));
                                                                                z10 = false;
                                                                            } else {
                                                                                GLES20.glViewport(0, 0, i45, i44);
                                                                                GLES20.glUseProgram(i42);
                                                                                GLRender_jHcWGXEij jhcwgxeij2 = jhcwgxeij;
                                                                                bc9lbtax5.whjgU(jhcwgxeij2, "uColor", 0, i38);
                                                                                bc9lbtax5.whjgU(jhcwgxeij2, "uVis", 1, bc9lbtax5.QVd7WzeM);
                                                                                int f6rOkeW5 = jhcwgxeij2.f6rOkeW("uFlare");
                                                                                fArr13.getClass();
                                                                                GLES20.glUniform4fv(f6rOkeW5, 8, fArr13, 0);
                                                                                int f6rOkeW6 = jhcwgxeij2.f6rOkeW("uFlareColor");
                                                                                fArr15.getClass();
                                                                                GLES20.glUniform3fv(f6rOkeW6, 8, fArr15, 0);
                                                                                GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uCentre"), yPJkN3.ADIKda, yPJkN3.AAWjF6fH);
                                                                                GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uSize"), f73, f74);
                                                                                GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uUnit"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ezDzCv6, 0.1f, 4.0f) * f69 * f68);
                                                                                GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uHaze"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uStreaks"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                if (i41 < 0) {
                                                                                    bc9lbtax5.UgSSdblux("apos:" + i42, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                                } else {
                                                                                    GLES20.glEnableVertexAttribArray(i41);
                                                                                    GLRender_iAknp.whjgU(iaknp2, i41, yd76zTXPk.f6rOkeW);
                                                                                    GLES20.glDrawArrays(5, 0, 4);
                                                                                    GLES20.glDisableVertexAttribArray(i41);
                                                                                    for (int i55 = 1; -1 < i55; i55--) {
                                                                                        iaknp2.f6rOkeW(i55);
                                                                                        GLES20.glBindTexture(3553, 0);
                                                                                    }
                                                                                    z10 = true;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z10 = false;
                                                    return Boolean.valueOf(z10);
                                                case 1:
                                                    int intValue2 = ((Integer) obj5).intValue();
                                                    int i56 = xfipftt4.ADIKda;
                                                    GLRender_iAknp iaknp3 = bc9lbtax5.l844Z;
                                                    GLRender_jHcWGXEij AAWjF6fH3 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(10), "fog");
                                                    if (AAWjF6fH3 != null) {
                                                        int i57 = AAWjF6fH3.whjgU;
                                                        int i58 = AAWjF6fH3.f6rOkeW;
                                                        S3jQSesO s3jQSesO4 = yPJkN3.UgSSdblux;
                                                        float f75 = yPJkN3.l844Z;
                                                        float f76 = yPJkN3.ul9uLJUM;
                                                        int i59 = yPJkN3.whjgU;
                                                        int i60 = yPJkN3.f6rOkeW;
                                                        YhinQsE yhinQsE3 = s3jQSesO4.ezDzCv6;
                                                        List list14 = lZYtqcA.f6rOkeW;
                                                        int i61 = yhinQsE3.whjgU;
                                                        float[] fArr16 = {((i61 >> 16) & 255) / 255.0f, ((i61 >> 8) & 255) / 255.0f, (i61 & 255) / 255.0f};
                                                        GLRender_iAknp.wZgCypW(iaknp3, intValue2);
                                                        iaknp3.getClass();
                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i60, "x", i59), lwH0w.yzolvGg("scene post target ", "x", i60, " incomplete; stage skipped", i59));
                                                            z11 = false;
                                                        } else {
                                                            GLES20.glViewport(0, 0, i60, i59);
                                                            GLES20.glUseProgram(i58);
                                                            bc9lbtax5.whjgU(AAWjF6fH3, "uColor", 0, i56);
                                                            bc9lbtax5.whjgU(AAWjF6fH3, "uDepth", 1, yPJkN3.ezDzCv6);
                                                            GLES20.glUniform2f(AAWjF6fH3.f6rOkeW("uTexel"), 1.0f / i60, 1.0f / i59);
                                                            GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFog"), lZYtqcA.whjgU(yhinQsE3.ezDzCv6, f76, f75), lZYtqcA.whjgU(yhinQsE3.ul9uLJUM, f76, f75), EffectDef_p54LN8d.j8bBm6Bc(yhinQsE3.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                            GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFogColor"), fArr16[0], fArr16[1], fArr16[2]);
                                                            if (i57 < 0) {
                                                                bc9lbtax5.UgSSdblux("apos:" + i58, "scene post program has Ads_no aPos attribute; stage skipped");
                                                            } else {
                                                                GLES20.glEnableVertexAttribArray(i57);
                                                                GLRender_iAknp.whjgU(iaknp3, i57, yd76zTXPk.f6rOkeW);
                                                                int i62 = 0;
                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                GLES20.glDisableVertexAttribArray(i57);
                                                                int i63 = 1;
                                                                while (-1 < i63) {
                                                                    iaknp3.f6rOkeW(i63);
                                                                    GLES20.glBindTexture(3553, i62);
                                                                    i63--;
                                                                    i62 = 0;
                                                                }
                                                                z11 = true;
                                                            }
                                                        }
                                                        return Boolean.valueOf(z11);
                                                    }
                                                    z11 = false;
                                                    return Boolean.valueOf(z11);
                                                default:
                                                    int intValue3 = ((Integer) obj5).intValue();
                                                    int i64 = xfipftt4.ADIKda;
                                                    GLRender_iAknp iaknp4 = bc9lbtax5.l844Z;
                                                    GLRender_jHcWGXEij AAWjF6fH4 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(11), "bloomBright");
                                                    if (AAWjF6fH4 != null) {
                                                        int i65 = AAWjF6fH4.whjgU;
                                                        int i66 = AAWjF6fH4.f6rOkeW;
                                                        GLRender_jHcWGXEij AAWjF6fH5 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(12), "bloomDown");
                                                        if (AAWjF6fH5 != null) {
                                                            int i67 = AAWjF6fH5.whjgU;
                                                            int i68 = AAWjF6fH5.f6rOkeW;
                                                            GLRender_jHcWGXEij jhcwgxeij3 = AAWjF6fH5;
                                                            GLRender_jHcWGXEij AAWjF6fH6 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(13), "bloomUp");
                                                            if (AAWjF6fH6 != null) {
                                                                int i69 = AAWjF6fH6.whjgU;
                                                                int i70 = AAWjF6fH6.f6rOkeW;
                                                                GLRender_jHcWGXEij jhcwgxeij4 = AAWjF6fH6;
                                                                GLRender_jHcWGXEij AAWjF6fH7 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(14), "bloomComposite");
                                                                if (AAWjF6fH7 != null) {
                                                                    int i71 = AAWjF6fH7.whjgU;
                                                                    int i72 = AAWjF6fH7.f6rOkeW;
                                                                    IIWYE iiwye2 = yPJkN3.UgSSdblux.ul9uLJUM;
                                                                    int i73 = yPJkN3.f6rOkeW;
                                                                    int i74 = yPJkN3.whjgU;
                                                                    List list15 = lZYtqcA.f6rOkeW;
                                                                    float f77 = iiwye2.ul9uLJUM;
                                                                    float f78 = yPJkN3.HFMOOd6dn;
                                                                    float max2 = Math.max(EffectDef_p54LN8d.j8bBm6Bc(f77, 1.0f, 200.0f) * (f78 >= 0.01f ? f78 : 0.01f), 1.0f);
                                                                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(ModelVideoImportPipeline.vm8bbaTX(Math.max(max2, 2.0f))) - 1, 1, Math.min(7, Math.max(1, ((int) ModelVideoImportPipeline.vm8bbaTX(Math.max(Math.min(i73, i74), 4) / 2.0f)) - 1)));
                                                                    int i75 = Nz1TwXGk + 1;
                                                                    float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(max2 / ((float) Math.pow(2.0d, i75)), 0.5f, 2.0f);
                                                                    String str6 = "Required value was null.";
                                                                    int i76 = 1;
                                                                    if (1 <= i75) {
                                                                        f67 = 0.5f;
                                                                        int i77 = 1;
                                                                        while (true) {
                                                                            int[] HFMOOd6dn = bc9lbtax5.HFMOOd6dn();
                                                                            f66 = j8bBm6Bc5;
                                                                            XsqtT4 xsqtT42 = bc9lbtax5.AAWjF6fH;
                                                                            if (xsqtT42 == null) {
                                                                                Analytics_xd5R7wH.UgSSdblux(str6);
                                                                                break;
                                                                            } else {
                                                                                str4 = str6;
                                                                                if (bc9lbtax5.l844Z(HFMOOd6dn, xsqtT42.ezDzCv6, i77, EffectDef_b7ZaW2Sr.ADIKda(i77, i73, i74))) {
                                                                                    if (i77 != i75) {
                                                                                        i77++;
                                                                                        j8bBm6Bc5 = f66;
                                                                                        str6 = str4;
                                                                                    } else {
                                                                                        i76 = 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        f66 = j8bBm6Bc5;
                                                                        f67 = 0.5f;
                                                                        str4 = "Required value was null.";
                                                                    }
                                                                    if (i76 <= Nz1TwXGk) {
                                                                        int i78 = 1;
                                                                        while (true) {
                                                                            int[] pCMOplmOO = bc9lbtax5.pCMOplmOO();
                                                                            XsqtT4 xsqtT43 = bc9lbtax5.AAWjF6fH;
                                                                            if (xsqtT43 == null) {
                                                                                Analytics_xd5R7wH.UgSSdblux(str4);
                                                                                break;
                                                                            } else if (bc9lbtax5.l844Z(pCMOplmOO, xsqtT43.l844Z, i78, EffectDef_b7ZaW2Sr.ADIKda(i78, i73, i74))) {
                                                                                if (i78 != Nz1TwXGk) {
                                                                                    i78++;
                                                                                } else {
                                                                                    i76 = 1;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    DataModel_yluye ADIKda = EffectDef_b7ZaW2Sr.ADIKda(i76, i73, i74);
                                                                    int intValue4 = ((Number) ADIKda.ADIKda).intValue();
                                                                    int intValue5 = ((Number) ADIKda.AAWjF6fH).intValue();
                                                                    GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i76]);
                                                                    iaknp4.getClass();
                                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                        bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue4, "x", intValue5), lwH0w.yzolvGg("scene post target ", "x", intValue4, " incomplete; stage skipped", intValue5));
                                                                    } else {
                                                                        GLES20.glViewport(0, 0, intValue4, intValue5);
                                                                        GLES20.glUseProgram(i66);
                                                                        int i79 = i64;
                                                                        bc9lbtax5.whjgU(AAWjF6fH4, "uColor", 0, i79);
                                                                        GLES20.glUniform2f(AAWjF6fH4.f6rOkeW("uSrcTexel"), 1.0f / i73, 1.0f / i74);
                                                                        GLES20.glUniform1f(AAWjF6fH4.f6rOkeW("uThreshold"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                        if (i65 < 0) {
                                                                            bc9lbtax5.UgSSdblux("apos:" + i66, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                        } else {
                                                                            String str7 = "scene post program has Ads_no aPos attribute; stage skipped";
                                                                            GLES20.glEnableVertexAttribArray(i65);
                                                                            GLRender_iAknp.whjgU(iaknp4, i65, yd76zTXPk.f6rOkeW);
                                                                            int i80 = 0;
                                                                            GLES20.glDrawArrays(5, 0, 4);
                                                                            GLES20.glDisableVertexAttribArray(i65);
                                                                            int i81 = 1;
                                                                            while (-1 < i81) {
                                                                                iaknp4.f6rOkeW(i81);
                                                                                GLES20.glBindTexture(3553, i80);
                                                                                i81--;
                                                                                i80 = 0;
                                                                            }
                                                                            if (1 <= Nz1TwXGk) {
                                                                                int i82 = 1;
                                                                                while (true) {
                                                                                    DataModel_yluye ADIKda2 = EffectDef_b7ZaW2Sr.ADIKda(i82, i73, i74);
                                                                                    i34 = i79;
                                                                                    int intValue6 = ((Number) ADIKda2.ADIKda).intValue();
                                                                                    int intValue7 = ((Number) ADIKda2.AAWjF6fH).intValue();
                                                                                    int i83 = Nz1TwXGk;
                                                                                    int i84 = i82 + 1;
                                                                                    int i85 = i82;
                                                                                    DataModel_yluye ADIKda3 = EffectDef_b7ZaW2Sr.ADIKda(i84, i73, i74);
                                                                                    int intValue8 = ((Number) ADIKda3.ADIKda).intValue();
                                                                                    int intValue9 = ((Number) ADIKda3.AAWjF6fH).intValue();
                                                                                    i33 = i73;
                                                                                    GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i84]);
                                                                                    i36 = i74;
                                                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                        bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue8, "x", intValue9), lwH0w.yzolvGg("scene post target ", "x", intValue8, " incomplete; stage skipped", intValue9));
                                                                                    } else {
                                                                                        GLES20.glViewport(0, 0, intValue8, intValue9);
                                                                                        GLES20.glUseProgram(i68);
                                                                                        GLRender_jHcWGXEij jhcwgxeij5 = jhcwgxeij3;
                                                                                        bc9lbtax5.whjgU(jhcwgxeij5, "uColor", 0, bc9lbtax5.HFMOOd6dn()[i85]);
                                                                                        float f79 = f66 * f67;
                                                                                        GLES20.glUniform2f(jhcwgxeij5.f6rOkeW("uHalf"), f79 / intValue6, f79 / intValue7);
                                                                                        if (i67 < 0) {
                                                                                            bc9lbtax5.UgSSdblux("apos:" + i68, str7);
                                                                                        } else {
                                                                                            int i86 = i68;
                                                                                            GLES20.glEnableVertexAttribArray(i67);
                                                                                            int i87 = i67;
                                                                                            GLRender_iAknp.whjgU(iaknp4, i87, yd76zTXPk.f6rOkeW);
                                                                                            int i88 = 0;
                                                                                            GLES20.glDrawArrays(5, 0, 4);
                                                                                            GLES20.glDisableVertexAttribArray(i87);
                                                                                            int i89 = 1;
                                                                                            while (-1 < i89) {
                                                                                                iaknp4.f6rOkeW(i89);
                                                                                                GLES20.glBindTexture(3553, i88);
                                                                                                i89--;
                                                                                                i88 = 0;
                                                                                            }
                                                                                            i35 = i83;
                                                                                            if (i85 != i35) {
                                                                                                i68 = i86;
                                                                                                i67 = i87;
                                                                                                jhcwgxeij3 = jhcwgxeij5;
                                                                                                i82 = i84;
                                                                                                i74 = i36;
                                                                                                i79 = i34;
                                                                                                Nz1TwXGk = i35;
                                                                                                i73 = i33;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                i33 = i73;
                                                                                i34 = i79;
                                                                                i35 = Nz1TwXGk;
                                                                                i36 = i74;
                                                                            }
                                                                            int i90 = i35;
                                                                            while (true) {
                                                                                if (i90 > 0) {
                                                                                    int i91 = i90 == i35 ? bc9lbtax5.HFMOOd6dn()[i90 + 1] : bc9lbtax5.pCMOplmOO()[i90 + 1];
                                                                                    int i92 = i36;
                                                                                    int i93 = i33;
                                                                                    DataModel_yluye ADIKda4 = EffectDef_b7ZaW2Sr.ADIKda(i90 + 1, i93, i92);
                                                                                    int i94 = i35;
                                                                                    int intValue10 = ((Number) ADIKda4.ADIKda).intValue();
                                                                                    int intValue11 = ((Number) ADIKda4.AAWjF6fH).intValue();
                                                                                    String str8 = str7;
                                                                                    DataModel_yluye ADIKda5 = EffectDef_b7ZaW2Sr.ADIKda(i90, i93, i92);
                                                                                    int i95 = i90;
                                                                                    int intValue12 = ((Number) ADIKda5.ADIKda).intValue();
                                                                                    int intValue13 = ((Number) ADIKda5.AAWjF6fH).intValue();
                                                                                    GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.pCMOplmOO()[i95]);
                                                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                        bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue12, "x", intValue13), lwH0w.yzolvGg("scene post target ", "x", intValue12, " incomplete; stage skipped", intValue13));
                                                                                    } else {
                                                                                        GLES20.glViewport(0, 0, intValue12, intValue13);
                                                                                        GLES20.glUseProgram(i70);
                                                                                        GLRender_jHcWGXEij jhcwgxeij6 = jhcwgxeij4;
                                                                                        bc9lbtax5.whjgU(jhcwgxeij6, "uColor", 0, i91);
                                                                                        float f80 = f66 * f67;
                                                                                        GLES20.glUniform2f(jhcwgxeij6.f6rOkeW("uHalf"), f80 / intValue10, f80 / intValue11);
                                                                                        if (i69 < 0) {
                                                                                            bc9lbtax5.UgSSdblux("apos:" + i70, str8);
                                                                                        } else {
                                                                                            int i96 = i70;
                                                                                            str7 = str8;
                                                                                            GLES20.glEnableVertexAttribArray(i69);
                                                                                            int i97 = i69;
                                                                                            GLRender_iAknp.whjgU(iaknp4, i97, yd76zTXPk.f6rOkeW);
                                                                                            int i98 = 0;
                                                                                            GLES20.glDrawArrays(5, 0, 4);
                                                                                            GLES20.glDisableVertexAttribArray(i97);
                                                                                            int i99 = 1;
                                                                                            while (-1 < i99) {
                                                                                                iaknp4.f6rOkeW(i99);
                                                                                                GLES20.glBindTexture(3553, i98);
                                                                                                i99--;
                                                                                                i98 = 0;
                                                                                            }
                                                                                            jhcwgxeij4 = jhcwgxeij6;
                                                                                            i70 = i96;
                                                                                            i69 = i97;
                                                                                            i90 = i95 - 1;
                                                                                            i35 = i94;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    GLRender_iAknp.wZgCypW(iaknp4, intValue3);
                                                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                        int i100 = i36;
                                                                                        int i101 = i33;
                                                                                        bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i101, "x", i100), lwH0w.yzolvGg("scene post target ", "x", i101, " incomplete; stage skipped", i100));
                                                                                    } else {
                                                                                        GLES20.glViewport(0, 0, i33, i36);
                                                                                        GLES20.glUseProgram(i72);
                                                                                        bc9lbtax5.whjgU(AAWjF6fH7, "uColor", 0, i34);
                                                                                        bc9lbtax5.whjgU(AAWjF6fH7, "uGlow", 1, bc9lbtax5.pCMOplmOO()[1]);
                                                                                        GLES20.glUniform1f(AAWjF6fH7.f6rOkeW("uIntensity"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f));
                                                                                        if (i71 < 0) {
                                                                                            bc9lbtax5.UgSSdblux("apos:" + i72, str7);
                                                                                        } else {
                                                                                            GLES20.glEnableVertexAttribArray(i71);
                                                                                            GLRender_iAknp.whjgU(iaknp4, i71, yd76zTXPk.f6rOkeW);
                                                                                            int i102 = 0;
                                                                                            GLES20.glDrawArrays(5, 0, 4);
                                                                                            GLES20.glDisableVertexAttribArray(i71);
                                                                                            int i103 = 1;
                                                                                            while (-1 < i103) {
                                                                                                iaknp4.f6rOkeW(i103);
                                                                                                GLES20.glBindTexture(3553, i102);
                                                                                                i103--;
                                                                                                i102 = 0;
                                                                                            }
                                                                                            z12 = true;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z12 = false;
                                                    return Boolean.valueOf(z12);
                                            }
                                        }
                                    });
                                }
                            }
                            if (pHJ6sLngz != null) {
                                if (i29 == 0) {
                                    bc9lbtax4.QVd7WzeM("dof-depth", "scene depth Ads_of field skipped: the scene pass produced Ads_no depth");
                                    arrayList21.add("depth Ads_of field: the scene pass produced Ads_no depth");
                                } else {
                                    GLRender_wD1oe4 wd1oe4 = new GLRender_wD1oe4(pHJ6sLngz, xfipftt, yPJkN2, bc9lbtax4, 18);
                                    xfipftt2 = xfipftt;
                                    yPJkN = yPJkN2;
                                    bc9lbtax2 = bc9lbtax4;
                                    GLRender_bc9lbTAx.ADIKda(bc9lbtax2, xfipftt2, arrayList21, "dof", wd1oe4);
                                    iiwye = s3jQSesO.ul9uLJUM;
                                    if (iiwye.f6rOkeW && iiwye.ezDzCv6 > f13) {
                                        final int i33 = 2;
                                        GLRender_bc9lbTAx.ADIKda(bc9lbtax2, xfipftt2, arrayList21, "bloom", new dLG4I() { // from class: NfXUaf
                                            /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
                                            
                                                return null;
                                             */
                                            @Override // defpackage.dLG4I
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final Object invoke(Object obj5) {
                                                boolean z10;
                                                String str3;
                                                GLRender_jHcWGXEij jhcwgxeij;
                                                boolean z11;
                                                boolean z12;
                                                float f66;
                                                float f67;
                                                String str4;
                                                int i332;
                                                int i34;
                                                int i35;
                                                int i36;
                                                int i37 = i33;
                                                DataModel_xFIPftT xfipftt4 = xfipftt2;
                                                YPJkN yPJkN3 = yPJkN;
                                                GLRender_bc9lbTAx bc9lbtax5 = bc9lbtax2;
                                                switch (i37) {
                                                    case 0:
                                                        int intValue = ((Integer) obj5).intValue();
                                                        int i38 = xfipftt4.ADIKda;
                                                        float[] fArr11 = bc9lbtax5.LyrUgTu;
                                                        float[] fArr12 = bc9lbtax5.ETXmI;
                                                        GLRender_eiF65DCY eif65dcy2 = bc9lbtax5.f6rOkeW;
                                                        float[] fArr13 = bc9lbtax5.yzolvGg;
                                                        GLRender_iAknp iaknp2 = bc9lbtax5.l844Z;
                                                        GLRender_jHcWGXEij AAWjF6fH = bc9lbtax5.AAWjF6fH(new t8uXYFVy(7), "visibility");
                                                        if (AAWjF6fH != null) {
                                                            int i39 = AAWjF6fH.whjgU;
                                                            int i40 = AAWjF6fH.f6rOkeW;
                                                            GLRender_jHcWGXEij AAWjF6fH2 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(9), "flare");
                                                            if (AAWjF6fH2 != null) {
                                                                int i41 = AAWjF6fH2.whjgU;
                                                                int i42 = AAWjF6fH2.f6rOkeW;
                                                                if (bc9lbtax5.QVd7WzeM == 0) {
                                                                    str3 = "x";
                                                                    jhcwgxeij = AAWjF6fH2;
                                                                    int f6rOkeW3 = bc9lbtax5.f6rOkeW(8, 1);
                                                                    bc9lbtax5.QVd7WzeM = f6rOkeW3;
                                                                    if (f6rOkeW3 == 0) {
                                                                        bc9lbtax5.UgSSdblux("vis", "scene flare skipped: Ads_no visibility target");
                                                                    } else {
                                                                        iaknp2.getClass();
                                                                        GLES20.glBindTexture(3553, f6rOkeW3);
                                                                        eif65dcy2.getClass();
                                                                        GLES20.glTexParameteri(3553, 10241, 9728);
                                                                        GLES20.glTexParameteri(3553, 10240, 9728);
                                                                    }
                                                                } else {
                                                                    str3 = "x";
                                                                    jhcwgxeij = AAWjF6fH2;
                                                                }
                                                                S3jQSesO s3jQSesO3 = yPJkN3.UgSSdblux;
                                                                int i43 = yPJkN3.ezDzCv6;
                                                                float f68 = yPJkN3.HFMOOd6dn;
                                                                float f69 = yPJkN3.pCMOplmOO;
                                                                int i44 = yPJkN3.whjgU;
                                                                int i45 = yPJkN3.f6rOkeW;
                                                                MfuBd mfuBd3 = s3jQSesO3.l844Z;
                                                                List tDwmhV29 = BVWVeKmIb.tDwmhV29(yPJkN3.QVd7WzeM, 8);
                                                                vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr12);
                                                                vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr13);
                                                                vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr11);
                                                                Iterator it6 = tDwmhV29.iterator();
                                                                int i46 = 0;
                                                                while (true) {
                                                                    Iterator it7 = it6;
                                                                    if (it6.hasNext()) {
                                                                        Object next = it7.next();
                                                                        int i47 = i46 + 1;
                                                                        if (i46 < 0) {
                                                                            oq9Xze3p.Je7HgT();
                                                                            throw null;
                                                                        }
                                                                        NA1dT nA1dT2 = (NA1dT) next;
                                                                        int i48 = i46 * 4;
                                                                        int i49 = i46;
                                                                        float f70 = nA1dT2.f6rOkeW;
                                                                        fArr12[i48] = f70;
                                                                        int i50 = i48 + 1;
                                                                        float f71 = nA1dT2.whjgU;
                                                                        fArr12[i50] = f71;
                                                                        int DataModel_i51 = i48 + 2;
                                                                        fArr12[DataModel_i51] = nA1dT2.ezDzCv6;
                                                                        int UI_i52 = i48 + 3;
                                                                        fArr12[UI_i52] = 1.0f;
                                                                        fArr13[i48] = i45 * f70;
                                                                        fArr13[i50] = i44 * f71;
                                                                        float[] fArr14 = fArr11;
                                                                        fArr13[DataModel_i51] = EffectDef_p54LN8d.j8bBm6Bc(mfuBd3.whjgU, TimelineKeyframeEngine.ezDzCv6, 4.0f) * nA1dT2.ul9uLJUM;
                                                                        fArr13[UI_i52] = 1.0f;
                                                                        int i53 = i49 * 3;
                                                                        fArr14[i53] = nA1dT2.l844Z;
                                                                        fArr14[i53 + 1] = nA1dT2.UgSSdblux;
                                                                        fArr14[i53 + 2] = nA1dT2.HFMOOd6dn;
                                                                        it6 = it7;
                                                                        i46 = i47;
                                                                        mfuBd3 = mfuBd3;
                                                                        fArr11 = fArr14;
                                                                    } else {
                                                                        MfuBd mfuBd4 = mfuBd3;
                                                                        float[] fArr15 = fArr11;
                                                                        float f72 = 0.012f * f69 * f68;
                                                                        GLRender_iAknp.wZgCypW(iaknp2, bc9lbtax5.QVd7WzeM);
                                                                        iaknp2.getClass();
                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                            bc9lbtax5.UgSSdblux("fbo:8x1", "scene post target 8x1 incomplete; stage skipped");
                                                                        } else {
                                                                            GLES20.glViewport(0, 0, 8, 1);
                                                                            GLES20.glUseProgram(i40);
                                                                            bc9lbtax5.whjgU(AAWjF6fH, "uDepth", 0, i43);
                                                                            int f6rOkeW4 = AAWjF6fH.f6rOkeW("uLight");
                                                                            fArr12.getClass();
                                                                            GLES20.glUniform4fv(f6rOkeW4, 8, fArr12, 0);
                                                                            float f73 = i45;
                                                                            float f74 = i44;
                                                                            GLES20.glUniform2f(AAWjF6fH.f6rOkeW("uTapRadius"), f72 / f73, f72 / f74);
                                                                            GLES20.glUniform1f(AAWjF6fH.f6rOkeW("uHasDepth"), i43 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                                                            if (i39 < 0) {
                                                                                bc9lbtax5.UgSSdblux("apos:" + i40, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                            } else {
                                                                                GLES20.glEnableVertexAttribArray(i39);
                                                                                GLRender_iAknp.whjgU(iaknp2, i39, yd76zTXPk.f6rOkeW);
                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                GLES20.glDisableVertexAttribArray(i39);
                                                                                for (int i54 = 1; -1 < i54; i54--) {
                                                                                    iaknp2.f6rOkeW(i54);
                                                                                    GLES20.glBindTexture(3553, 0);
                                                                                }
                                                                                GLRender_iAknp.wZgCypW(iaknp2, intValue);
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    String str5 = str3;
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i45, str5, i44), lwH0w.yzolvGg("scene post target ", str5, i45, " incomplete; stage skipped", i44));
                                                                                    z10 = false;
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, i45, i44);
                                                                                    GLES20.glUseProgram(i42);
                                                                                    GLRender_jHcWGXEij jhcwgxeij2 = jhcwgxeij;
                                                                                    bc9lbtax5.whjgU(jhcwgxeij2, "uColor", 0, i38);
                                                                                    bc9lbtax5.whjgU(jhcwgxeij2, "uVis", 1, bc9lbtax5.QVd7WzeM);
                                                                                    int f6rOkeW5 = jhcwgxeij2.f6rOkeW("uFlare");
                                                                                    fArr13.getClass();
                                                                                    GLES20.glUniform4fv(f6rOkeW5, 8, fArr13, 0);
                                                                                    int f6rOkeW6 = jhcwgxeij2.f6rOkeW("uFlareColor");
                                                                                    fArr15.getClass();
                                                                                    GLES20.glUniform3fv(f6rOkeW6, 8, fArr15, 0);
                                                                                    GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uCentre"), yPJkN3.ADIKda, yPJkN3.AAWjF6fH);
                                                                                    GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uSize"), f73, f74);
                                                                                    GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uUnit"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ezDzCv6, 0.1f, 4.0f) * f69 * f68);
                                                                                    GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uHaze"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uStreaks"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    if (i41 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i42, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                                    } else {
                                                                                        GLES20.glEnableVertexAttribArray(i41);
                                                                                        GLRender_iAknp.whjgU(iaknp2, i41, yd76zTXPk.f6rOkeW);
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i41);
                                                                                        for (int i55 = 1; -1 < i55; i55--) {
                                                                                            iaknp2.f6rOkeW(i55);
                                                                                            GLES20.glBindTexture(3553, 0);
                                                                                        }
                                                                                        z10 = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z10 = false;
                                                        return Boolean.valueOf(z10);
                                                    case 1:
                                                        int intValue2 = ((Integer) obj5).intValue();
                                                        int i56 = xfipftt4.ADIKda;
                                                        GLRender_iAknp iaknp3 = bc9lbtax5.l844Z;
                                                        GLRender_jHcWGXEij AAWjF6fH3 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(10), "fog");
                                                        if (AAWjF6fH3 != null) {
                                                            int i57 = AAWjF6fH3.whjgU;
                                                            int i58 = AAWjF6fH3.f6rOkeW;
                                                            S3jQSesO s3jQSesO4 = yPJkN3.UgSSdblux;
                                                            float f75 = yPJkN3.l844Z;
                                                            float f76 = yPJkN3.ul9uLJUM;
                                                            int i59 = yPJkN3.whjgU;
                                                            int i60 = yPJkN3.f6rOkeW;
                                                            YhinQsE yhinQsE3 = s3jQSesO4.ezDzCv6;
                                                            List list14 = lZYtqcA.f6rOkeW;
                                                            int i61 = yhinQsE3.whjgU;
                                                            float[] fArr16 = {((i61 >> 16) & 255) / 255.0f, ((i61 >> 8) & 255) / 255.0f, (i61 & 255) / 255.0f};
                                                            GLRender_iAknp.wZgCypW(iaknp3, intValue2);
                                                            iaknp3.getClass();
                                                            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i60, "x", i59), lwH0w.yzolvGg("scene post target ", "x", i60, " incomplete; stage skipped", i59));
                                                                z11 = false;
                                                            } else {
                                                                GLES20.glViewport(0, 0, i60, i59);
                                                                GLES20.glUseProgram(i58);
                                                                bc9lbtax5.whjgU(AAWjF6fH3, "uColor", 0, i56);
                                                                bc9lbtax5.whjgU(AAWjF6fH3, "uDepth", 1, yPJkN3.ezDzCv6);
                                                                GLES20.glUniform2f(AAWjF6fH3.f6rOkeW("uTexel"), 1.0f / i60, 1.0f / i59);
                                                                GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFog"), lZYtqcA.whjgU(yhinQsE3.ezDzCv6, f76, f75), lZYtqcA.whjgU(yhinQsE3.ul9uLJUM, f76, f75), EffectDef_p54LN8d.j8bBm6Bc(yhinQsE3.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFogColor"), fArr16[0], fArr16[1], fArr16[2]);
                                                                if (i57 < 0) {
                                                                    bc9lbtax5.UgSSdblux("apos:" + i58, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                } else {
                                                                    GLES20.glEnableVertexAttribArray(i57);
                                                                    GLRender_iAknp.whjgU(iaknp3, i57, yd76zTXPk.f6rOkeW);
                                                                    int i62 = 0;
                                                                    GLES20.glDrawArrays(5, 0, 4);
                                                                    GLES20.glDisableVertexAttribArray(i57);
                                                                    int i63 = 1;
                                                                    while (-1 < i63) {
                                                                        iaknp3.f6rOkeW(i63);
                                                                        GLES20.glBindTexture(3553, i62);
                                                                        i63--;
                                                                        i62 = 0;
                                                                    }
                                                                    z11 = true;
                                                                }
                                                            }
                                                            return Boolean.valueOf(z11);
                                                        }
                                                        z11 = false;
                                                        return Boolean.valueOf(z11);
                                                    default:
                                                        int intValue3 = ((Integer) obj5).intValue();
                                                        int i64 = xfipftt4.ADIKda;
                                                        GLRender_iAknp iaknp4 = bc9lbtax5.l844Z;
                                                        GLRender_jHcWGXEij AAWjF6fH4 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(11), "bloomBright");
                                                        if (AAWjF6fH4 != null) {
                                                            int i65 = AAWjF6fH4.whjgU;
                                                            int i66 = AAWjF6fH4.f6rOkeW;
                                                            GLRender_jHcWGXEij AAWjF6fH5 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(12), "bloomDown");
                                                            if (AAWjF6fH5 != null) {
                                                                int i67 = AAWjF6fH5.whjgU;
                                                                int i68 = AAWjF6fH5.f6rOkeW;
                                                                GLRender_jHcWGXEij jhcwgxeij3 = AAWjF6fH5;
                                                                GLRender_jHcWGXEij AAWjF6fH6 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(13), "bloomUp");
                                                                if (AAWjF6fH6 != null) {
                                                                    int i69 = AAWjF6fH6.whjgU;
                                                                    int i70 = AAWjF6fH6.f6rOkeW;
                                                                    GLRender_jHcWGXEij jhcwgxeij4 = AAWjF6fH6;
                                                                    GLRender_jHcWGXEij AAWjF6fH7 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(14), "bloomComposite");
                                                                    if (AAWjF6fH7 != null) {
                                                                        int i71 = AAWjF6fH7.whjgU;
                                                                        int i72 = AAWjF6fH7.f6rOkeW;
                                                                        IIWYE iiwye2 = yPJkN3.UgSSdblux.ul9uLJUM;
                                                                        int i73 = yPJkN3.f6rOkeW;
                                                                        int i74 = yPJkN3.whjgU;
                                                                        List list15 = lZYtqcA.f6rOkeW;
                                                                        float f77 = iiwye2.ul9uLJUM;
                                                                        float f78 = yPJkN3.HFMOOd6dn;
                                                                        float max2 = Math.max(EffectDef_p54LN8d.j8bBm6Bc(f77, 1.0f, 200.0f) * (f78 >= 0.01f ? f78 : 0.01f), 1.0f);
                                                                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(ModelVideoImportPipeline.vm8bbaTX(Math.max(max2, 2.0f))) - 1, 1, Math.min(7, Math.max(1, ((int) ModelVideoImportPipeline.vm8bbaTX(Math.max(Math.min(i73, i74), 4) / 2.0f)) - 1)));
                                                                        int i75 = Nz1TwXGk + 1;
                                                                        float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(max2 / ((float) Math.pow(2.0d, i75)), 0.5f, 2.0f);
                                                                        String str6 = "Required value was null.";
                                                                        int i76 = 1;
                                                                        if (1 <= i75) {
                                                                            f67 = 0.5f;
                                                                            int i77 = 1;
                                                                            while (true) {
                                                                                int[] HFMOOd6dn = bc9lbtax5.HFMOOd6dn();
                                                                                f66 = j8bBm6Bc5;
                                                                                XsqtT4 xsqtT42 = bc9lbtax5.AAWjF6fH;
                                                                                if (xsqtT42 == null) {
                                                                                    Analytics_xd5R7wH.UgSSdblux(str6);
                                                                                    break;
                                                                                } else {
                                                                                    str4 = str6;
                                                                                    if (bc9lbtax5.l844Z(HFMOOd6dn, xsqtT42.ezDzCv6, i77, EffectDef_b7ZaW2Sr.ADIKda(i77, i73, i74))) {
                                                                                        if (i77 != i75) {
                                                                                            i77++;
                                                                                            j8bBm6Bc5 = f66;
                                                                                            str6 = str4;
                                                                                        } else {
                                                                                            i76 = 1;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            f66 = j8bBm6Bc5;
                                                                            f67 = 0.5f;
                                                                            str4 = "Required value was null.";
                                                                        }
                                                                        if (i76 <= Nz1TwXGk) {
                                                                            int i78 = 1;
                                                                            while (true) {
                                                                                int[] pCMOplmOO = bc9lbtax5.pCMOplmOO();
                                                                                XsqtT4 xsqtT43 = bc9lbtax5.AAWjF6fH;
                                                                                if (xsqtT43 == null) {
                                                                                    Analytics_xd5R7wH.UgSSdblux(str4);
                                                                                    break;
                                                                                } else if (bc9lbtax5.l844Z(pCMOplmOO, xsqtT43.l844Z, i78, EffectDef_b7ZaW2Sr.ADIKda(i78, i73, i74))) {
                                                                                    if (i78 != Nz1TwXGk) {
                                                                                        i78++;
                                                                                    } else {
                                                                                        i76 = 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        DataModel_yluye ADIKda = EffectDef_b7ZaW2Sr.ADIKda(i76, i73, i74);
                                                                        int intValue4 = ((Number) ADIKda.ADIKda).intValue();
                                                                        int intValue5 = ((Number) ADIKda.AAWjF6fH).intValue();
                                                                        GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i76]);
                                                                        iaknp4.getClass();
                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue4, "x", intValue5), lwH0w.yzolvGg("scene post target ", "x", intValue4, " incomplete; stage skipped", intValue5));
                                                                        } else {
                                                                            GLES20.glViewport(0, 0, intValue4, intValue5);
                                                                            GLES20.glUseProgram(i66);
                                                                            int i79 = i64;
                                                                            bc9lbtax5.whjgU(AAWjF6fH4, "uColor", 0, i79);
                                                                            GLES20.glUniform2f(AAWjF6fH4.f6rOkeW("uSrcTexel"), 1.0f / i73, 1.0f / i74);
                                                                            GLES20.glUniform1f(AAWjF6fH4.f6rOkeW("uThreshold"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                            if (i65 < 0) {
                                                                                bc9lbtax5.UgSSdblux("apos:" + i66, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                            } else {
                                                                                String str7 = "scene post program has Ads_no aPos attribute; stage skipped";
                                                                                GLES20.glEnableVertexAttribArray(i65);
                                                                                GLRender_iAknp.whjgU(iaknp4, i65, yd76zTXPk.f6rOkeW);
                                                                                int i80 = 0;
                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                GLES20.glDisableVertexAttribArray(i65);
                                                                                int i81 = 1;
                                                                                while (-1 < i81) {
                                                                                    iaknp4.f6rOkeW(i81);
                                                                                    GLES20.glBindTexture(3553, i80);
                                                                                    i81--;
                                                                                    i80 = 0;
                                                                                }
                                                                                if (1 <= Nz1TwXGk) {
                                                                                    int i82 = 1;
                                                                                    while (true) {
                                                                                        DataModel_yluye ADIKda2 = EffectDef_b7ZaW2Sr.ADIKda(i82, i73, i74);
                                                                                        i34 = i79;
                                                                                        int intValue6 = ((Number) ADIKda2.ADIKda).intValue();
                                                                                        int intValue7 = ((Number) ADIKda2.AAWjF6fH).intValue();
                                                                                        int i83 = Nz1TwXGk;
                                                                                        int i84 = i82 + 1;
                                                                                        int i85 = i82;
                                                                                        DataModel_yluye ADIKda3 = EffectDef_b7ZaW2Sr.ADIKda(i84, i73, i74);
                                                                                        int intValue8 = ((Number) ADIKda3.ADIKda).intValue();
                                                                                        int intValue9 = ((Number) ADIKda3.AAWjF6fH).intValue();
                                                                                        i332 = i73;
                                                                                        GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i84]);
                                                                                        i36 = i74;
                                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue8, "x", intValue9), lwH0w.yzolvGg("scene post target ", "x", intValue8, " incomplete; stage skipped", intValue9));
                                                                                        } else {
                                                                                            GLES20.glViewport(0, 0, intValue8, intValue9);
                                                                                            GLES20.glUseProgram(i68);
                                                                                            GLRender_jHcWGXEij jhcwgxeij5 = jhcwgxeij3;
                                                                                            bc9lbtax5.whjgU(jhcwgxeij5, "uColor", 0, bc9lbtax5.HFMOOd6dn()[i85]);
                                                                                            float f79 = f66 * f67;
                                                                                            GLES20.glUniform2f(jhcwgxeij5.f6rOkeW("uHalf"), f79 / intValue6, f79 / intValue7);
                                                                                            if (i67 < 0) {
                                                                                                bc9lbtax5.UgSSdblux("apos:" + i68, str7);
                                                                                            } else {
                                                                                                int i86 = i68;
                                                                                                GLES20.glEnableVertexAttribArray(i67);
                                                                                                int i87 = i67;
                                                                                                GLRender_iAknp.whjgU(iaknp4, i87, yd76zTXPk.f6rOkeW);
                                                                                                int i88 = 0;
                                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                                GLES20.glDisableVertexAttribArray(i87);
                                                                                                int i89 = 1;
                                                                                                while (-1 < i89) {
                                                                                                    iaknp4.f6rOkeW(i89);
                                                                                                    GLES20.glBindTexture(3553, i88);
                                                                                                    i89--;
                                                                                                    i88 = 0;
                                                                                                }
                                                                                                i35 = i83;
                                                                                                if (i85 != i35) {
                                                                                                    i68 = i86;
                                                                                                    i67 = i87;
                                                                                                    jhcwgxeij3 = jhcwgxeij5;
                                                                                                    i82 = i84;
                                                                                                    i74 = i36;
                                                                                                    i79 = i34;
                                                                                                    Nz1TwXGk = i35;
                                                                                                    i73 = i332;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    i332 = i73;
                                                                                    i34 = i79;
                                                                                    i35 = Nz1TwXGk;
                                                                                    i36 = i74;
                                                                                }
                                                                                int i90 = i35;
                                                                                while (true) {
                                                                                    if (i90 > 0) {
                                                                                        int i91 = i90 == i35 ? bc9lbtax5.HFMOOd6dn()[i90 + 1] : bc9lbtax5.pCMOplmOO()[i90 + 1];
                                                                                        int i92 = i36;
                                                                                        int i93 = i332;
                                                                                        DataModel_yluye ADIKda4 = EffectDef_b7ZaW2Sr.ADIKda(i90 + 1, i93, i92);
                                                                                        int i94 = i35;
                                                                                        int intValue10 = ((Number) ADIKda4.ADIKda).intValue();
                                                                                        int intValue11 = ((Number) ADIKda4.AAWjF6fH).intValue();
                                                                                        String str8 = str7;
                                                                                        DataModel_yluye ADIKda5 = EffectDef_b7ZaW2Sr.ADIKda(i90, i93, i92);
                                                                                        int i95 = i90;
                                                                                        int intValue12 = ((Number) ADIKda5.ADIKda).intValue();
                                                                                        int intValue13 = ((Number) ADIKda5.AAWjF6fH).intValue();
                                                                                        GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.pCMOplmOO()[i95]);
                                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue12, "x", intValue13), lwH0w.yzolvGg("scene post target ", "x", intValue12, " incomplete; stage skipped", intValue13));
                                                                                        } else {
                                                                                            GLES20.glViewport(0, 0, intValue12, intValue13);
                                                                                            GLES20.glUseProgram(i70);
                                                                                            GLRender_jHcWGXEij jhcwgxeij6 = jhcwgxeij4;
                                                                                            bc9lbtax5.whjgU(jhcwgxeij6, "uColor", 0, i91);
                                                                                            float f80 = f66 * f67;
                                                                                            GLES20.glUniform2f(jhcwgxeij6.f6rOkeW("uHalf"), f80 / intValue10, f80 / intValue11);
                                                                                            if (i69 < 0) {
                                                                                                bc9lbtax5.UgSSdblux("apos:" + i70, str8);
                                                                                            } else {
                                                                                                int i96 = i70;
                                                                                                str7 = str8;
                                                                                                GLES20.glEnableVertexAttribArray(i69);
                                                                                                int i97 = i69;
                                                                                                GLRender_iAknp.whjgU(iaknp4, i97, yd76zTXPk.f6rOkeW);
                                                                                                int i98 = 0;
                                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                                GLES20.glDisableVertexAttribArray(i97);
                                                                                                int i99 = 1;
                                                                                                while (-1 < i99) {
                                                                                                    iaknp4.f6rOkeW(i99);
                                                                                                    GLES20.glBindTexture(3553, i98);
                                                                                                    i99--;
                                                                                                    i98 = 0;
                                                                                                }
                                                                                                jhcwgxeij4 = jhcwgxeij6;
                                                                                                i70 = i96;
                                                                                                i69 = i97;
                                                                                                i90 = i95 - 1;
                                                                                                i35 = i94;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        GLRender_iAknp.wZgCypW(iaknp4, intValue3);
                                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                            int i100 = i36;
                                                                                            int i101 = i332;
                                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i101, "x", i100), lwH0w.yzolvGg("scene post target ", "x", i101, " incomplete; stage skipped", i100));
                                                                                        } else {
                                                                                            GLES20.glViewport(0, 0, i332, i36);
                                                                                            GLES20.glUseProgram(i72);
                                                                                            bc9lbtax5.whjgU(AAWjF6fH7, "uColor", 0, i34);
                                                                                            bc9lbtax5.whjgU(AAWjF6fH7, "uGlow", 1, bc9lbtax5.pCMOplmOO()[1]);
                                                                                            GLES20.glUniform1f(AAWjF6fH7.f6rOkeW("uIntensity"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f));
                                                                                            if (i71 < 0) {
                                                                                                bc9lbtax5.UgSSdblux("apos:" + i72, str7);
                                                                                            } else {
                                                                                                GLES20.glEnableVertexAttribArray(i71);
                                                                                                GLRender_iAknp.whjgU(iaknp4, i71, yd76zTXPk.f6rOkeW);
                                                                                                int i102 = 0;
                                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                                GLES20.glDisableVertexAttribArray(i71);
                                                                                                int i103 = 1;
                                                                                                while (-1 < i103) {
                                                                                                    iaknp4.f6rOkeW(i103);
                                                                                                    GLES20.glBindTexture(3553, i102);
                                                                                                    i103--;
                                                                                                    i102 = 0;
                                                                                                }
                                                                                                z12 = true;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z12 = false;
                                                        return Boolean.valueOf(z12);
                                                }
                                            }
                                        });
                                    }
                                    mfuBd = s3jQSesO.l844Z;
                                    if (mfuBd.f6rOkeW && mfuBd.whjgU > f13 && !list6.isEmpty()) {
                                        final int i34 = 0;
                                        GLRender_bc9lbTAx.ADIKda(bc9lbtax2, xfipftt2, arrayList21, "flare", new dLG4I() { // from class: NfXUaf
                                            /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
                                            
                                                return null;
                                             */
                                            @Override // defpackage.dLG4I
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final Object invoke(Object obj5) {
                                                boolean z10;
                                                String str3;
                                                GLRender_jHcWGXEij jhcwgxeij;
                                                boolean z11;
                                                boolean z12;
                                                float f66;
                                                float f67;
                                                String str4;
                                                int i332;
                                                int i342;
                                                int i35;
                                                int i36;
                                                int i37 = i34;
                                                DataModel_xFIPftT xfipftt4 = xfipftt2;
                                                YPJkN yPJkN3 = yPJkN;
                                                GLRender_bc9lbTAx bc9lbtax5 = bc9lbtax2;
                                                switch (i37) {
                                                    case 0:
                                                        int intValue = ((Integer) obj5).intValue();
                                                        int i38 = xfipftt4.ADIKda;
                                                        float[] fArr11 = bc9lbtax5.LyrUgTu;
                                                        float[] fArr12 = bc9lbtax5.ETXmI;
                                                        GLRender_eiF65DCY eif65dcy2 = bc9lbtax5.f6rOkeW;
                                                        float[] fArr13 = bc9lbtax5.yzolvGg;
                                                        GLRender_iAknp iaknp2 = bc9lbtax5.l844Z;
                                                        GLRender_jHcWGXEij AAWjF6fH = bc9lbtax5.AAWjF6fH(new t8uXYFVy(7), "visibility");
                                                        if (AAWjF6fH != null) {
                                                            int i39 = AAWjF6fH.whjgU;
                                                            int i40 = AAWjF6fH.f6rOkeW;
                                                            GLRender_jHcWGXEij AAWjF6fH2 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(9), "flare");
                                                            if (AAWjF6fH2 != null) {
                                                                int i41 = AAWjF6fH2.whjgU;
                                                                int i42 = AAWjF6fH2.f6rOkeW;
                                                                if (bc9lbtax5.QVd7WzeM == 0) {
                                                                    str3 = "x";
                                                                    jhcwgxeij = AAWjF6fH2;
                                                                    int f6rOkeW3 = bc9lbtax5.f6rOkeW(8, 1);
                                                                    bc9lbtax5.QVd7WzeM = f6rOkeW3;
                                                                    if (f6rOkeW3 == 0) {
                                                                        bc9lbtax5.UgSSdblux("vis", "scene flare skipped: Ads_no visibility target");
                                                                    } else {
                                                                        iaknp2.getClass();
                                                                        GLES20.glBindTexture(3553, f6rOkeW3);
                                                                        eif65dcy2.getClass();
                                                                        GLES20.glTexParameteri(3553, 10241, 9728);
                                                                        GLES20.glTexParameteri(3553, 10240, 9728);
                                                                    }
                                                                } else {
                                                                    str3 = "x";
                                                                    jhcwgxeij = AAWjF6fH2;
                                                                }
                                                                S3jQSesO s3jQSesO3 = yPJkN3.UgSSdblux;
                                                                int i43 = yPJkN3.ezDzCv6;
                                                                float f68 = yPJkN3.HFMOOd6dn;
                                                                float f69 = yPJkN3.pCMOplmOO;
                                                                int i44 = yPJkN3.whjgU;
                                                                int i45 = yPJkN3.f6rOkeW;
                                                                MfuBd mfuBd3 = s3jQSesO3.l844Z;
                                                                List tDwmhV29 = BVWVeKmIb.tDwmhV29(yPJkN3.QVd7WzeM, 8);
                                                                vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr12);
                                                                vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr13);
                                                                vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr11);
                                                                Iterator it6 = tDwmhV29.iterator();
                                                                int i46 = 0;
                                                                while (true) {
                                                                    Iterator it7 = it6;
                                                                    if (it6.hasNext()) {
                                                                        Object next = it7.next();
                                                                        int i47 = i46 + 1;
                                                                        if (i46 < 0) {
                                                                            oq9Xze3p.Je7HgT();
                                                                            throw null;
                                                                        }
                                                                        NA1dT nA1dT2 = (NA1dT) next;
                                                                        int i48 = i46 * 4;
                                                                        int i49 = i46;
                                                                        float f70 = nA1dT2.f6rOkeW;
                                                                        fArr12[i48] = f70;
                                                                        int i50 = i48 + 1;
                                                                        float f71 = nA1dT2.whjgU;
                                                                        fArr12[i50] = f71;
                                                                        int DataModel_i51 = i48 + 2;
                                                                        fArr12[DataModel_i51] = nA1dT2.ezDzCv6;
                                                                        int UI_i52 = i48 + 3;
                                                                        fArr12[UI_i52] = 1.0f;
                                                                        fArr13[i48] = i45 * f70;
                                                                        fArr13[i50] = i44 * f71;
                                                                        float[] fArr14 = fArr11;
                                                                        fArr13[DataModel_i51] = EffectDef_p54LN8d.j8bBm6Bc(mfuBd3.whjgU, TimelineKeyframeEngine.ezDzCv6, 4.0f) * nA1dT2.ul9uLJUM;
                                                                        fArr13[UI_i52] = 1.0f;
                                                                        int i53 = i49 * 3;
                                                                        fArr14[i53] = nA1dT2.l844Z;
                                                                        fArr14[i53 + 1] = nA1dT2.UgSSdblux;
                                                                        fArr14[i53 + 2] = nA1dT2.HFMOOd6dn;
                                                                        it6 = it7;
                                                                        i46 = i47;
                                                                        mfuBd3 = mfuBd3;
                                                                        fArr11 = fArr14;
                                                                    } else {
                                                                        MfuBd mfuBd4 = mfuBd3;
                                                                        float[] fArr15 = fArr11;
                                                                        float f72 = 0.012f * f69 * f68;
                                                                        GLRender_iAknp.wZgCypW(iaknp2, bc9lbtax5.QVd7WzeM);
                                                                        iaknp2.getClass();
                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                            bc9lbtax5.UgSSdblux("fbo:8x1", "scene post target 8x1 incomplete; stage skipped");
                                                                        } else {
                                                                            GLES20.glViewport(0, 0, 8, 1);
                                                                            GLES20.glUseProgram(i40);
                                                                            bc9lbtax5.whjgU(AAWjF6fH, "uDepth", 0, i43);
                                                                            int f6rOkeW4 = AAWjF6fH.f6rOkeW("uLight");
                                                                            fArr12.getClass();
                                                                            GLES20.glUniform4fv(f6rOkeW4, 8, fArr12, 0);
                                                                            float f73 = i45;
                                                                            float f74 = i44;
                                                                            GLES20.glUniform2f(AAWjF6fH.f6rOkeW("uTapRadius"), f72 / f73, f72 / f74);
                                                                            GLES20.glUniform1f(AAWjF6fH.f6rOkeW("uHasDepth"), i43 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                                                            if (i39 < 0) {
                                                                                bc9lbtax5.UgSSdblux("apos:" + i40, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                            } else {
                                                                                GLES20.glEnableVertexAttribArray(i39);
                                                                                GLRender_iAknp.whjgU(iaknp2, i39, yd76zTXPk.f6rOkeW);
                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                GLES20.glDisableVertexAttribArray(i39);
                                                                                for (int i54 = 1; -1 < i54; i54--) {
                                                                                    iaknp2.f6rOkeW(i54);
                                                                                    GLES20.glBindTexture(3553, 0);
                                                                                }
                                                                                GLRender_iAknp.wZgCypW(iaknp2, intValue);
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    String str5 = str3;
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i45, str5, i44), lwH0w.yzolvGg("scene post target ", str5, i45, " incomplete; stage skipped", i44));
                                                                                    z10 = false;
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, i45, i44);
                                                                                    GLES20.glUseProgram(i42);
                                                                                    GLRender_jHcWGXEij jhcwgxeij2 = jhcwgxeij;
                                                                                    bc9lbtax5.whjgU(jhcwgxeij2, "uColor", 0, i38);
                                                                                    bc9lbtax5.whjgU(jhcwgxeij2, "uVis", 1, bc9lbtax5.QVd7WzeM);
                                                                                    int f6rOkeW5 = jhcwgxeij2.f6rOkeW("uFlare");
                                                                                    fArr13.getClass();
                                                                                    GLES20.glUniform4fv(f6rOkeW5, 8, fArr13, 0);
                                                                                    int f6rOkeW6 = jhcwgxeij2.f6rOkeW("uFlareColor");
                                                                                    fArr15.getClass();
                                                                                    GLES20.glUniform3fv(f6rOkeW6, 8, fArr15, 0);
                                                                                    GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uCentre"), yPJkN3.ADIKda, yPJkN3.AAWjF6fH);
                                                                                    GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uSize"), f73, f74);
                                                                                    GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uUnit"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ezDzCv6, 0.1f, 4.0f) * f69 * f68);
                                                                                    GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uHaze"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uStreaks"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                                    if (i41 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i42, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                                    } else {
                                                                                        GLES20.glEnableVertexAttribArray(i41);
                                                                                        GLRender_iAknp.whjgU(iaknp2, i41, yd76zTXPk.f6rOkeW);
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i41);
                                                                                        for (int i55 = 1; -1 < i55; i55--) {
                                                                                            iaknp2.f6rOkeW(i55);
                                                                                            GLES20.glBindTexture(3553, 0);
                                                                                        }
                                                                                        z10 = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z10 = false;
                                                        return Boolean.valueOf(z10);
                                                    case 1:
                                                        int intValue2 = ((Integer) obj5).intValue();
                                                        int i56 = xfipftt4.ADIKda;
                                                        GLRender_iAknp iaknp3 = bc9lbtax5.l844Z;
                                                        GLRender_jHcWGXEij AAWjF6fH3 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(10), "fog");
                                                        if (AAWjF6fH3 != null) {
                                                            int i57 = AAWjF6fH3.whjgU;
                                                            int i58 = AAWjF6fH3.f6rOkeW;
                                                            S3jQSesO s3jQSesO4 = yPJkN3.UgSSdblux;
                                                            float f75 = yPJkN3.l844Z;
                                                            float f76 = yPJkN3.ul9uLJUM;
                                                            int i59 = yPJkN3.whjgU;
                                                            int i60 = yPJkN3.f6rOkeW;
                                                            YhinQsE yhinQsE3 = s3jQSesO4.ezDzCv6;
                                                            List list14 = lZYtqcA.f6rOkeW;
                                                            int i61 = yhinQsE3.whjgU;
                                                            float[] fArr16 = {((i61 >> 16) & 255) / 255.0f, ((i61 >> 8) & 255) / 255.0f, (i61 & 255) / 255.0f};
                                                            GLRender_iAknp.wZgCypW(iaknp3, intValue2);
                                                            iaknp3.getClass();
                                                            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i60, "x", i59), lwH0w.yzolvGg("scene post target ", "x", i60, " incomplete; stage skipped", i59));
                                                                z11 = false;
                                                            } else {
                                                                GLES20.glViewport(0, 0, i60, i59);
                                                                GLES20.glUseProgram(i58);
                                                                bc9lbtax5.whjgU(AAWjF6fH3, "uColor", 0, i56);
                                                                bc9lbtax5.whjgU(AAWjF6fH3, "uDepth", 1, yPJkN3.ezDzCv6);
                                                                GLES20.glUniform2f(AAWjF6fH3.f6rOkeW("uTexel"), 1.0f / i60, 1.0f / i59);
                                                                GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFog"), lZYtqcA.whjgU(yhinQsE3.ezDzCv6, f76, f75), lZYtqcA.whjgU(yhinQsE3.ul9uLJUM, f76, f75), EffectDef_p54LN8d.j8bBm6Bc(yhinQsE3.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFogColor"), fArr16[0], fArr16[1], fArr16[2]);
                                                                if (i57 < 0) {
                                                                    bc9lbtax5.UgSSdblux("apos:" + i58, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                } else {
                                                                    GLES20.glEnableVertexAttribArray(i57);
                                                                    GLRender_iAknp.whjgU(iaknp3, i57, yd76zTXPk.f6rOkeW);
                                                                    int i62 = 0;
                                                                    GLES20.glDrawArrays(5, 0, 4);
                                                                    GLES20.glDisableVertexAttribArray(i57);
                                                                    int i63 = 1;
                                                                    while (-1 < i63) {
                                                                        iaknp3.f6rOkeW(i63);
                                                                        GLES20.glBindTexture(3553, i62);
                                                                        i63--;
                                                                        i62 = 0;
                                                                    }
                                                                    z11 = true;
                                                                }
                                                            }
                                                            return Boolean.valueOf(z11);
                                                        }
                                                        z11 = false;
                                                        return Boolean.valueOf(z11);
                                                    default:
                                                        int intValue3 = ((Integer) obj5).intValue();
                                                        int i64 = xfipftt4.ADIKda;
                                                        GLRender_iAknp iaknp4 = bc9lbtax5.l844Z;
                                                        GLRender_jHcWGXEij AAWjF6fH4 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(11), "bloomBright");
                                                        if (AAWjF6fH4 != null) {
                                                            int i65 = AAWjF6fH4.whjgU;
                                                            int i66 = AAWjF6fH4.f6rOkeW;
                                                            GLRender_jHcWGXEij AAWjF6fH5 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(12), "bloomDown");
                                                            if (AAWjF6fH5 != null) {
                                                                int i67 = AAWjF6fH5.whjgU;
                                                                int i68 = AAWjF6fH5.f6rOkeW;
                                                                GLRender_jHcWGXEij jhcwgxeij3 = AAWjF6fH5;
                                                                GLRender_jHcWGXEij AAWjF6fH6 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(13), "bloomUp");
                                                                if (AAWjF6fH6 != null) {
                                                                    int i69 = AAWjF6fH6.whjgU;
                                                                    int i70 = AAWjF6fH6.f6rOkeW;
                                                                    GLRender_jHcWGXEij jhcwgxeij4 = AAWjF6fH6;
                                                                    GLRender_jHcWGXEij AAWjF6fH7 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(14), "bloomComposite");
                                                                    if (AAWjF6fH7 != null) {
                                                                        int i71 = AAWjF6fH7.whjgU;
                                                                        int i72 = AAWjF6fH7.f6rOkeW;
                                                                        IIWYE iiwye2 = yPJkN3.UgSSdblux.ul9uLJUM;
                                                                        int i73 = yPJkN3.f6rOkeW;
                                                                        int i74 = yPJkN3.whjgU;
                                                                        List list15 = lZYtqcA.f6rOkeW;
                                                                        float f77 = iiwye2.ul9uLJUM;
                                                                        float f78 = yPJkN3.HFMOOd6dn;
                                                                        float max2 = Math.max(EffectDef_p54LN8d.j8bBm6Bc(f77, 1.0f, 200.0f) * (f78 >= 0.01f ? f78 : 0.01f), 1.0f);
                                                                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(ModelVideoImportPipeline.vm8bbaTX(Math.max(max2, 2.0f))) - 1, 1, Math.min(7, Math.max(1, ((int) ModelVideoImportPipeline.vm8bbaTX(Math.max(Math.min(i73, i74), 4) / 2.0f)) - 1)));
                                                                        int i75 = Nz1TwXGk + 1;
                                                                        float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(max2 / ((float) Math.pow(2.0d, i75)), 0.5f, 2.0f);
                                                                        String str6 = "Required value was null.";
                                                                        int i76 = 1;
                                                                        if (1 <= i75) {
                                                                            f67 = 0.5f;
                                                                            int i77 = 1;
                                                                            while (true) {
                                                                                int[] HFMOOd6dn = bc9lbtax5.HFMOOd6dn();
                                                                                f66 = j8bBm6Bc5;
                                                                                XsqtT4 xsqtT42 = bc9lbtax5.AAWjF6fH;
                                                                                if (xsqtT42 == null) {
                                                                                    Analytics_xd5R7wH.UgSSdblux(str6);
                                                                                    break;
                                                                                } else {
                                                                                    str4 = str6;
                                                                                    if (bc9lbtax5.l844Z(HFMOOd6dn, xsqtT42.ezDzCv6, i77, EffectDef_b7ZaW2Sr.ADIKda(i77, i73, i74))) {
                                                                                        if (i77 != i75) {
                                                                                            i77++;
                                                                                            j8bBm6Bc5 = f66;
                                                                                            str6 = str4;
                                                                                        } else {
                                                                                            i76 = 1;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            f66 = j8bBm6Bc5;
                                                                            f67 = 0.5f;
                                                                            str4 = "Required value was null.";
                                                                        }
                                                                        if (i76 <= Nz1TwXGk) {
                                                                            int i78 = 1;
                                                                            while (true) {
                                                                                int[] pCMOplmOO = bc9lbtax5.pCMOplmOO();
                                                                                XsqtT4 xsqtT43 = bc9lbtax5.AAWjF6fH;
                                                                                if (xsqtT43 == null) {
                                                                                    Analytics_xd5R7wH.UgSSdblux(str4);
                                                                                    break;
                                                                                } else if (bc9lbtax5.l844Z(pCMOplmOO, xsqtT43.l844Z, i78, EffectDef_b7ZaW2Sr.ADIKda(i78, i73, i74))) {
                                                                                    if (i78 != Nz1TwXGk) {
                                                                                        i78++;
                                                                                    } else {
                                                                                        i76 = 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        DataModel_yluye ADIKda = EffectDef_b7ZaW2Sr.ADIKda(i76, i73, i74);
                                                                        int intValue4 = ((Number) ADIKda.ADIKda).intValue();
                                                                        int intValue5 = ((Number) ADIKda.AAWjF6fH).intValue();
                                                                        GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i76]);
                                                                        iaknp4.getClass();
                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue4, "x", intValue5), lwH0w.yzolvGg("scene post target ", "x", intValue4, " incomplete; stage skipped", intValue5));
                                                                        } else {
                                                                            GLES20.glViewport(0, 0, intValue4, intValue5);
                                                                            GLES20.glUseProgram(i66);
                                                                            int i79 = i64;
                                                                            bc9lbtax5.whjgU(AAWjF6fH4, "uColor", 0, i79);
                                                                            GLES20.glUniform2f(AAWjF6fH4.f6rOkeW("uSrcTexel"), 1.0f / i73, 1.0f / i74);
                                                                            GLES20.glUniform1f(AAWjF6fH4.f6rOkeW("uThreshold"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                            if (i65 < 0) {
                                                                                bc9lbtax5.UgSSdblux("apos:" + i66, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                            } else {
                                                                                String str7 = "scene post program has Ads_no aPos attribute; stage skipped";
                                                                                GLES20.glEnableVertexAttribArray(i65);
                                                                                GLRender_iAknp.whjgU(iaknp4, i65, yd76zTXPk.f6rOkeW);
                                                                                int i80 = 0;
                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                GLES20.glDisableVertexAttribArray(i65);
                                                                                int i81 = 1;
                                                                                while (-1 < i81) {
                                                                                    iaknp4.f6rOkeW(i81);
                                                                                    GLES20.glBindTexture(3553, i80);
                                                                                    i81--;
                                                                                    i80 = 0;
                                                                                }
                                                                                if (1 <= Nz1TwXGk) {
                                                                                    int i82 = 1;
                                                                                    while (true) {
                                                                                        DataModel_yluye ADIKda2 = EffectDef_b7ZaW2Sr.ADIKda(i82, i73, i74);
                                                                                        i342 = i79;
                                                                                        int intValue6 = ((Number) ADIKda2.ADIKda).intValue();
                                                                                        int intValue7 = ((Number) ADIKda2.AAWjF6fH).intValue();
                                                                                        int i83 = Nz1TwXGk;
                                                                                        int i84 = i82 + 1;
                                                                                        int i85 = i82;
                                                                                        DataModel_yluye ADIKda3 = EffectDef_b7ZaW2Sr.ADIKda(i84, i73, i74);
                                                                                        int intValue8 = ((Number) ADIKda3.ADIKda).intValue();
                                                                                        int intValue9 = ((Number) ADIKda3.AAWjF6fH).intValue();
                                                                                        i332 = i73;
                                                                                        GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i84]);
                                                                                        i36 = i74;
                                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue8, "x", intValue9), lwH0w.yzolvGg("scene post target ", "x", intValue8, " incomplete; stage skipped", intValue9));
                                                                                        } else {
                                                                                            GLES20.glViewport(0, 0, intValue8, intValue9);
                                                                                            GLES20.glUseProgram(i68);
                                                                                            GLRender_jHcWGXEij jhcwgxeij5 = jhcwgxeij3;
                                                                                            bc9lbtax5.whjgU(jhcwgxeij5, "uColor", 0, bc9lbtax5.HFMOOd6dn()[i85]);
                                                                                            float f79 = f66 * f67;
                                                                                            GLES20.glUniform2f(jhcwgxeij5.f6rOkeW("uHalf"), f79 / intValue6, f79 / intValue7);
                                                                                            if (i67 < 0) {
                                                                                                bc9lbtax5.UgSSdblux("apos:" + i68, str7);
                                                                                            } else {
                                                                                                int i86 = i68;
                                                                                                GLES20.glEnableVertexAttribArray(i67);
                                                                                                int i87 = i67;
                                                                                                GLRender_iAknp.whjgU(iaknp4, i87, yd76zTXPk.f6rOkeW);
                                                                                                int i88 = 0;
                                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                                GLES20.glDisableVertexAttribArray(i87);
                                                                                                int i89 = 1;
                                                                                                while (-1 < i89) {
                                                                                                    iaknp4.f6rOkeW(i89);
                                                                                                    GLES20.glBindTexture(3553, i88);
                                                                                                    i89--;
                                                                                                    i88 = 0;
                                                                                                }
                                                                                                i35 = i83;
                                                                                                if (i85 != i35) {
                                                                                                    i68 = i86;
                                                                                                    i67 = i87;
                                                                                                    jhcwgxeij3 = jhcwgxeij5;
                                                                                                    i82 = i84;
                                                                                                    i74 = i36;
                                                                                                    i79 = i342;
                                                                                                    Nz1TwXGk = i35;
                                                                                                    i73 = i332;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    i332 = i73;
                                                                                    i342 = i79;
                                                                                    i35 = Nz1TwXGk;
                                                                                    i36 = i74;
                                                                                }
                                                                                int i90 = i35;
                                                                                while (true) {
                                                                                    if (i90 > 0) {
                                                                                        int i91 = i90 == i35 ? bc9lbtax5.HFMOOd6dn()[i90 + 1] : bc9lbtax5.pCMOplmOO()[i90 + 1];
                                                                                        int i92 = i36;
                                                                                        int i93 = i332;
                                                                                        DataModel_yluye ADIKda4 = EffectDef_b7ZaW2Sr.ADIKda(i90 + 1, i93, i92);
                                                                                        int i94 = i35;
                                                                                        int intValue10 = ((Number) ADIKda4.ADIKda).intValue();
                                                                                        int intValue11 = ((Number) ADIKda4.AAWjF6fH).intValue();
                                                                                        String str8 = str7;
                                                                                        DataModel_yluye ADIKda5 = EffectDef_b7ZaW2Sr.ADIKda(i90, i93, i92);
                                                                                        int i95 = i90;
                                                                                        int intValue12 = ((Number) ADIKda5.ADIKda).intValue();
                                                                                        int intValue13 = ((Number) ADIKda5.AAWjF6fH).intValue();
                                                                                        GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.pCMOplmOO()[i95]);
                                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue12, "x", intValue13), lwH0w.yzolvGg("scene post target ", "x", intValue12, " incomplete; stage skipped", intValue13));
                                                                                        } else {
                                                                                            GLES20.glViewport(0, 0, intValue12, intValue13);
                                                                                            GLES20.glUseProgram(i70);
                                                                                            GLRender_jHcWGXEij jhcwgxeij6 = jhcwgxeij4;
                                                                                            bc9lbtax5.whjgU(jhcwgxeij6, "uColor", 0, i91);
                                                                                            float f80 = f66 * f67;
                                                                                            GLES20.glUniform2f(jhcwgxeij6.f6rOkeW("uHalf"), f80 / intValue10, f80 / intValue11);
                                                                                            if (i69 < 0) {
                                                                                                bc9lbtax5.UgSSdblux("apos:" + i70, str8);
                                                                                            } else {
                                                                                                int i96 = i70;
                                                                                                str7 = str8;
                                                                                                GLES20.glEnableVertexAttribArray(i69);
                                                                                                int i97 = i69;
                                                                                                GLRender_iAknp.whjgU(iaknp4, i97, yd76zTXPk.f6rOkeW);
                                                                                                int i98 = 0;
                                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                                GLES20.glDisableVertexAttribArray(i97);
                                                                                                int i99 = 1;
                                                                                                while (-1 < i99) {
                                                                                                    iaknp4.f6rOkeW(i99);
                                                                                                    GLES20.glBindTexture(3553, i98);
                                                                                                    i99--;
                                                                                                    i98 = 0;
                                                                                                }
                                                                                                jhcwgxeij4 = jhcwgxeij6;
                                                                                                i70 = i96;
                                                                                                i69 = i97;
                                                                                                i90 = i95 - 1;
                                                                                                i35 = i94;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        GLRender_iAknp.wZgCypW(iaknp4, intValue3);
                                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                            int i100 = i36;
                                                                                            int i101 = i332;
                                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i101, "x", i100), lwH0w.yzolvGg("scene post target ", "x", i101, " incomplete; stage skipped", i100));
                                                                                        } else {
                                                                                            GLES20.glViewport(0, 0, i332, i36);
                                                                                            GLES20.glUseProgram(i72);
                                                                                            bc9lbtax5.whjgU(AAWjF6fH7, "uColor", 0, i342);
                                                                                            bc9lbtax5.whjgU(AAWjF6fH7, "uGlow", 1, bc9lbtax5.pCMOplmOO()[1]);
                                                                                            GLES20.glUniform1f(AAWjF6fH7.f6rOkeW("uIntensity"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f));
                                                                                            if (i71 < 0) {
                                                                                                bc9lbtax5.UgSSdblux("apos:" + i72, str7);
                                                                                            } else {
                                                                                                GLES20.glEnableVertexAttribArray(i71);
                                                                                                GLRender_iAknp.whjgU(iaknp4, i71, yd76zTXPk.f6rOkeW);
                                                                                                int i102 = 0;
                                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                                GLES20.glDisableVertexAttribArray(i71);
                                                                                                int i103 = 1;
                                                                                                while (-1 < i103) {
                                                                                                    iaknp4.f6rOkeW(i103);
                                                                                                    GLES20.glBindTexture(3553, i102);
                                                                                                    i103--;
                                                                                                    i102 = 0;
                                                                                                }
                                                                                                z12 = true;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z12 = false;
                                                        return Boolean.valueOf(z12);
                                                }
                                            }
                                        });
                                    }
                                    iaknp.f6rOkeW(0);
                                    GLES20.glEnable(3042);
                                    GLES20.glBlendFunc(1, 771);
                                    bc9lbtax2.ul9uLJUM();
                                    int i35 = xfipftt2.ADIKda;
                                    if (arrayList21.isEmpty()) {
                                        arrayList21 = null;
                                    }
                                    k6fzuJ = new K6fzuJ(i35, arrayList21 == null ? BVWVeKmIb.RB9Whqf(arrayList21, "; ", null, null, null, 62) : null);
                                    th = null;
                                }
                            }
                            xfipftt2 = xfipftt;
                            yPJkN = yPJkN2;
                            bc9lbtax2 = bc9lbtax4;
                            iiwye = s3jQSesO.ul9uLJUM;
                            if (iiwye.f6rOkeW) {
                                final int i332 = 2;
                                GLRender_bc9lbTAx.ADIKda(bc9lbtax2, xfipftt2, arrayList21, "bloom", new dLG4I() { // from class: NfXUaf
                                    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
                                    
                                        return null;
                                     */
                                    @Override // defpackage.dLG4I
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final Object invoke(Object obj5) {
                                        boolean z10;
                                        String str3;
                                        GLRender_jHcWGXEij jhcwgxeij;
                                        boolean z11;
                                        boolean z12;
                                        float f66;
                                        float f67;
                                        String str4;
                                        int i3322;
                                        int i342;
                                        int i352;
                                        int i36;
                                        int i37 = i332;
                                        DataModel_xFIPftT xfipftt4 = xfipftt2;
                                        YPJkN yPJkN3 = yPJkN;
                                        GLRender_bc9lbTAx bc9lbtax5 = bc9lbtax2;
                                        switch (i37) {
                                            case 0:
                                                int intValue = ((Integer) obj5).intValue();
                                                int i38 = xfipftt4.ADIKda;
                                                float[] fArr11 = bc9lbtax5.LyrUgTu;
                                                float[] fArr12 = bc9lbtax5.ETXmI;
                                                GLRender_eiF65DCY eif65dcy2 = bc9lbtax5.f6rOkeW;
                                                float[] fArr13 = bc9lbtax5.yzolvGg;
                                                GLRender_iAknp iaknp2 = bc9lbtax5.l844Z;
                                                GLRender_jHcWGXEij AAWjF6fH = bc9lbtax5.AAWjF6fH(new t8uXYFVy(7), "visibility");
                                                if (AAWjF6fH != null) {
                                                    int i39 = AAWjF6fH.whjgU;
                                                    int i40 = AAWjF6fH.f6rOkeW;
                                                    GLRender_jHcWGXEij AAWjF6fH2 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(9), "flare");
                                                    if (AAWjF6fH2 != null) {
                                                        int i41 = AAWjF6fH2.whjgU;
                                                        int i42 = AAWjF6fH2.f6rOkeW;
                                                        if (bc9lbtax5.QVd7WzeM == 0) {
                                                            str3 = "x";
                                                            jhcwgxeij = AAWjF6fH2;
                                                            int f6rOkeW3 = bc9lbtax5.f6rOkeW(8, 1);
                                                            bc9lbtax5.QVd7WzeM = f6rOkeW3;
                                                            if (f6rOkeW3 == 0) {
                                                                bc9lbtax5.UgSSdblux("vis", "scene flare skipped: Ads_no visibility target");
                                                            } else {
                                                                iaknp2.getClass();
                                                                GLES20.glBindTexture(3553, f6rOkeW3);
                                                                eif65dcy2.getClass();
                                                                GLES20.glTexParameteri(3553, 10241, 9728);
                                                                GLES20.glTexParameteri(3553, 10240, 9728);
                                                            }
                                                        } else {
                                                            str3 = "x";
                                                            jhcwgxeij = AAWjF6fH2;
                                                        }
                                                        S3jQSesO s3jQSesO3 = yPJkN3.UgSSdblux;
                                                        int i43 = yPJkN3.ezDzCv6;
                                                        float f68 = yPJkN3.HFMOOd6dn;
                                                        float f69 = yPJkN3.pCMOplmOO;
                                                        int i44 = yPJkN3.whjgU;
                                                        int i45 = yPJkN3.f6rOkeW;
                                                        MfuBd mfuBd3 = s3jQSesO3.l844Z;
                                                        List tDwmhV29 = BVWVeKmIb.tDwmhV29(yPJkN3.QVd7WzeM, 8);
                                                        vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr12);
                                                        vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr13);
                                                        vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr11);
                                                        Iterator it6 = tDwmhV29.iterator();
                                                        int i46 = 0;
                                                        while (true) {
                                                            Iterator it7 = it6;
                                                            if (it6.hasNext()) {
                                                                Object next = it7.next();
                                                                int i47 = i46 + 1;
                                                                if (i46 < 0) {
                                                                    oq9Xze3p.Je7HgT();
                                                                    throw null;
                                                                }
                                                                NA1dT nA1dT2 = (NA1dT) next;
                                                                int i48 = i46 * 4;
                                                                int i49 = i46;
                                                                float f70 = nA1dT2.f6rOkeW;
                                                                fArr12[i48] = f70;
                                                                int i50 = i48 + 1;
                                                                float f71 = nA1dT2.whjgU;
                                                                fArr12[i50] = f71;
                                                                int DataModel_i51 = i48 + 2;
                                                                fArr12[DataModel_i51] = nA1dT2.ezDzCv6;
                                                                int UI_i52 = i48 + 3;
                                                                fArr12[UI_i52] = 1.0f;
                                                                fArr13[i48] = i45 * f70;
                                                                fArr13[i50] = i44 * f71;
                                                                float[] fArr14 = fArr11;
                                                                fArr13[DataModel_i51] = EffectDef_p54LN8d.j8bBm6Bc(mfuBd3.whjgU, TimelineKeyframeEngine.ezDzCv6, 4.0f) * nA1dT2.ul9uLJUM;
                                                                fArr13[UI_i52] = 1.0f;
                                                                int i53 = i49 * 3;
                                                                fArr14[i53] = nA1dT2.l844Z;
                                                                fArr14[i53 + 1] = nA1dT2.UgSSdblux;
                                                                fArr14[i53 + 2] = nA1dT2.HFMOOd6dn;
                                                                it6 = it7;
                                                                i46 = i47;
                                                                mfuBd3 = mfuBd3;
                                                                fArr11 = fArr14;
                                                            } else {
                                                                MfuBd mfuBd4 = mfuBd3;
                                                                float[] fArr15 = fArr11;
                                                                float f72 = 0.012f * f69 * f68;
                                                                GLRender_iAknp.wZgCypW(iaknp2, bc9lbtax5.QVd7WzeM);
                                                                iaknp2.getClass();
                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                    bc9lbtax5.UgSSdblux("fbo:8x1", "scene post target 8x1 incomplete; stage skipped");
                                                                } else {
                                                                    GLES20.glViewport(0, 0, 8, 1);
                                                                    GLES20.glUseProgram(i40);
                                                                    bc9lbtax5.whjgU(AAWjF6fH, "uDepth", 0, i43);
                                                                    int f6rOkeW4 = AAWjF6fH.f6rOkeW("uLight");
                                                                    fArr12.getClass();
                                                                    GLES20.glUniform4fv(f6rOkeW4, 8, fArr12, 0);
                                                                    float f73 = i45;
                                                                    float f74 = i44;
                                                                    GLES20.glUniform2f(AAWjF6fH.f6rOkeW("uTapRadius"), f72 / f73, f72 / f74);
                                                                    GLES20.glUniform1f(AAWjF6fH.f6rOkeW("uHasDepth"), i43 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                                                    if (i39 < 0) {
                                                                        bc9lbtax5.UgSSdblux("apos:" + i40, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                    } else {
                                                                        GLES20.glEnableVertexAttribArray(i39);
                                                                        GLRender_iAknp.whjgU(iaknp2, i39, yd76zTXPk.f6rOkeW);
                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                        GLES20.glDisableVertexAttribArray(i39);
                                                                        for (int i54 = 1; -1 < i54; i54--) {
                                                                            iaknp2.f6rOkeW(i54);
                                                                            GLES20.glBindTexture(3553, 0);
                                                                        }
                                                                        GLRender_iAknp.wZgCypW(iaknp2, intValue);
                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                            String str5 = str3;
                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i45, str5, i44), lwH0w.yzolvGg("scene post target ", str5, i45, " incomplete; stage skipped", i44));
                                                                            z10 = false;
                                                                        } else {
                                                                            GLES20.glViewport(0, 0, i45, i44);
                                                                            GLES20.glUseProgram(i42);
                                                                            GLRender_jHcWGXEij jhcwgxeij2 = jhcwgxeij;
                                                                            bc9lbtax5.whjgU(jhcwgxeij2, "uColor", 0, i38);
                                                                            bc9lbtax5.whjgU(jhcwgxeij2, "uVis", 1, bc9lbtax5.QVd7WzeM);
                                                                            int f6rOkeW5 = jhcwgxeij2.f6rOkeW("uFlare");
                                                                            fArr13.getClass();
                                                                            GLES20.glUniform4fv(f6rOkeW5, 8, fArr13, 0);
                                                                            int f6rOkeW6 = jhcwgxeij2.f6rOkeW("uFlareColor");
                                                                            fArr15.getClass();
                                                                            GLES20.glUniform3fv(f6rOkeW6, 8, fArr15, 0);
                                                                            GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uCentre"), yPJkN3.ADIKda, yPJkN3.AAWjF6fH);
                                                                            GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uSize"), f73, f74);
                                                                            GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uUnit"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ezDzCv6, 0.1f, 4.0f) * f69 * f68);
                                                                            GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uHaze"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                            GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uStreaks"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                            if (i41 < 0) {
                                                                                bc9lbtax5.UgSSdblux("apos:" + i42, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                            } else {
                                                                                GLES20.glEnableVertexAttribArray(i41);
                                                                                GLRender_iAknp.whjgU(iaknp2, i41, yd76zTXPk.f6rOkeW);
                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                GLES20.glDisableVertexAttribArray(i41);
                                                                                for (int i55 = 1; -1 < i55; i55--) {
                                                                                    iaknp2.f6rOkeW(i55);
                                                                                    GLES20.glBindTexture(3553, 0);
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                z10 = false;
                                                return Boolean.valueOf(z10);
                                            case 1:
                                                int intValue2 = ((Integer) obj5).intValue();
                                                int i56 = xfipftt4.ADIKda;
                                                GLRender_iAknp iaknp3 = bc9lbtax5.l844Z;
                                                GLRender_jHcWGXEij AAWjF6fH3 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(10), "fog");
                                                if (AAWjF6fH3 != null) {
                                                    int i57 = AAWjF6fH3.whjgU;
                                                    int i58 = AAWjF6fH3.f6rOkeW;
                                                    S3jQSesO s3jQSesO4 = yPJkN3.UgSSdblux;
                                                    float f75 = yPJkN3.l844Z;
                                                    float f76 = yPJkN3.ul9uLJUM;
                                                    int i59 = yPJkN3.whjgU;
                                                    int i60 = yPJkN3.f6rOkeW;
                                                    YhinQsE yhinQsE3 = s3jQSesO4.ezDzCv6;
                                                    List list14 = lZYtqcA.f6rOkeW;
                                                    int i61 = yhinQsE3.whjgU;
                                                    float[] fArr16 = {((i61 >> 16) & 255) / 255.0f, ((i61 >> 8) & 255) / 255.0f, (i61 & 255) / 255.0f};
                                                    GLRender_iAknp.wZgCypW(iaknp3, intValue2);
                                                    iaknp3.getClass();
                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                        bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i60, "x", i59), lwH0w.yzolvGg("scene post target ", "x", i60, " incomplete; stage skipped", i59));
                                                        z11 = false;
                                                    } else {
                                                        GLES20.glViewport(0, 0, i60, i59);
                                                        GLES20.glUseProgram(i58);
                                                        bc9lbtax5.whjgU(AAWjF6fH3, "uColor", 0, i56);
                                                        bc9lbtax5.whjgU(AAWjF6fH3, "uDepth", 1, yPJkN3.ezDzCv6);
                                                        GLES20.glUniform2f(AAWjF6fH3.f6rOkeW("uTexel"), 1.0f / i60, 1.0f / i59);
                                                        GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFog"), lZYtqcA.whjgU(yhinQsE3.ezDzCv6, f76, f75), lZYtqcA.whjgU(yhinQsE3.ul9uLJUM, f76, f75), EffectDef_p54LN8d.j8bBm6Bc(yhinQsE3.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                        GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFogColor"), fArr16[0], fArr16[1], fArr16[2]);
                                                        if (i57 < 0) {
                                                            bc9lbtax5.UgSSdblux("apos:" + i58, "scene post program has Ads_no aPos attribute; stage skipped");
                                                        } else {
                                                            GLES20.glEnableVertexAttribArray(i57);
                                                            GLRender_iAknp.whjgU(iaknp3, i57, yd76zTXPk.f6rOkeW);
                                                            int i62 = 0;
                                                            GLES20.glDrawArrays(5, 0, 4);
                                                            GLES20.glDisableVertexAttribArray(i57);
                                                            int i63 = 1;
                                                            while (-1 < i63) {
                                                                iaknp3.f6rOkeW(i63);
                                                                GLES20.glBindTexture(3553, i62);
                                                                i63--;
                                                                i62 = 0;
                                                            }
                                                            z11 = true;
                                                        }
                                                    }
                                                    return Boolean.valueOf(z11);
                                                }
                                                z11 = false;
                                                return Boolean.valueOf(z11);
                                            default:
                                                int intValue3 = ((Integer) obj5).intValue();
                                                int i64 = xfipftt4.ADIKda;
                                                GLRender_iAknp iaknp4 = bc9lbtax5.l844Z;
                                                GLRender_jHcWGXEij AAWjF6fH4 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(11), "bloomBright");
                                                if (AAWjF6fH4 != null) {
                                                    int i65 = AAWjF6fH4.whjgU;
                                                    int i66 = AAWjF6fH4.f6rOkeW;
                                                    GLRender_jHcWGXEij AAWjF6fH5 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(12), "bloomDown");
                                                    if (AAWjF6fH5 != null) {
                                                        int i67 = AAWjF6fH5.whjgU;
                                                        int i68 = AAWjF6fH5.f6rOkeW;
                                                        GLRender_jHcWGXEij jhcwgxeij3 = AAWjF6fH5;
                                                        GLRender_jHcWGXEij AAWjF6fH6 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(13), "bloomUp");
                                                        if (AAWjF6fH6 != null) {
                                                            int i69 = AAWjF6fH6.whjgU;
                                                            int i70 = AAWjF6fH6.f6rOkeW;
                                                            GLRender_jHcWGXEij jhcwgxeij4 = AAWjF6fH6;
                                                            GLRender_jHcWGXEij AAWjF6fH7 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(14), "bloomComposite");
                                                            if (AAWjF6fH7 != null) {
                                                                int i71 = AAWjF6fH7.whjgU;
                                                                int i72 = AAWjF6fH7.f6rOkeW;
                                                                IIWYE iiwye2 = yPJkN3.UgSSdblux.ul9uLJUM;
                                                                int i73 = yPJkN3.f6rOkeW;
                                                                int i74 = yPJkN3.whjgU;
                                                                List list15 = lZYtqcA.f6rOkeW;
                                                                float f77 = iiwye2.ul9uLJUM;
                                                                float f78 = yPJkN3.HFMOOd6dn;
                                                                float max2 = Math.max(EffectDef_p54LN8d.j8bBm6Bc(f77, 1.0f, 200.0f) * (f78 >= 0.01f ? f78 : 0.01f), 1.0f);
                                                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(ModelVideoImportPipeline.vm8bbaTX(Math.max(max2, 2.0f))) - 1, 1, Math.min(7, Math.max(1, ((int) ModelVideoImportPipeline.vm8bbaTX(Math.max(Math.min(i73, i74), 4) / 2.0f)) - 1)));
                                                                int i75 = Nz1TwXGk + 1;
                                                                float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(max2 / ((float) Math.pow(2.0d, i75)), 0.5f, 2.0f);
                                                                String str6 = "Required value was null.";
                                                                int i76 = 1;
                                                                if (1 <= i75) {
                                                                    f67 = 0.5f;
                                                                    int i77 = 1;
                                                                    while (true) {
                                                                        int[] HFMOOd6dn = bc9lbtax5.HFMOOd6dn();
                                                                        f66 = j8bBm6Bc5;
                                                                        XsqtT4 xsqtT42 = bc9lbtax5.AAWjF6fH;
                                                                        if (xsqtT42 == null) {
                                                                            Analytics_xd5R7wH.UgSSdblux(str6);
                                                                            break;
                                                                        } else {
                                                                            str4 = str6;
                                                                            if (bc9lbtax5.l844Z(HFMOOd6dn, xsqtT42.ezDzCv6, i77, EffectDef_b7ZaW2Sr.ADIKda(i77, i73, i74))) {
                                                                                if (i77 != i75) {
                                                                                    i77++;
                                                                                    j8bBm6Bc5 = f66;
                                                                                    str6 = str4;
                                                                                } else {
                                                                                    i76 = 1;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    f66 = j8bBm6Bc5;
                                                                    f67 = 0.5f;
                                                                    str4 = "Required value was null.";
                                                                }
                                                                if (i76 <= Nz1TwXGk) {
                                                                    int i78 = 1;
                                                                    while (true) {
                                                                        int[] pCMOplmOO = bc9lbtax5.pCMOplmOO();
                                                                        XsqtT4 xsqtT43 = bc9lbtax5.AAWjF6fH;
                                                                        if (xsqtT43 == null) {
                                                                            Analytics_xd5R7wH.UgSSdblux(str4);
                                                                            break;
                                                                        } else if (bc9lbtax5.l844Z(pCMOplmOO, xsqtT43.l844Z, i78, EffectDef_b7ZaW2Sr.ADIKda(i78, i73, i74))) {
                                                                            if (i78 != Nz1TwXGk) {
                                                                                i78++;
                                                                            } else {
                                                                                i76 = 1;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                DataModel_yluye ADIKda = EffectDef_b7ZaW2Sr.ADIKda(i76, i73, i74);
                                                                int intValue4 = ((Number) ADIKda.ADIKda).intValue();
                                                                int intValue5 = ((Number) ADIKda.AAWjF6fH).intValue();
                                                                GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i76]);
                                                                iaknp4.getClass();
                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue4, "x", intValue5), lwH0w.yzolvGg("scene post target ", "x", intValue4, " incomplete; stage skipped", intValue5));
                                                                } else {
                                                                    GLES20.glViewport(0, 0, intValue4, intValue5);
                                                                    GLES20.glUseProgram(i66);
                                                                    int i79 = i64;
                                                                    bc9lbtax5.whjgU(AAWjF6fH4, "uColor", 0, i79);
                                                                    GLES20.glUniform2f(AAWjF6fH4.f6rOkeW("uSrcTexel"), 1.0f / i73, 1.0f / i74);
                                                                    GLES20.glUniform1f(AAWjF6fH4.f6rOkeW("uThreshold"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                    if (i65 < 0) {
                                                                        bc9lbtax5.UgSSdblux("apos:" + i66, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                    } else {
                                                                        String str7 = "scene post program has Ads_no aPos attribute; stage skipped";
                                                                        GLES20.glEnableVertexAttribArray(i65);
                                                                        GLRender_iAknp.whjgU(iaknp4, i65, yd76zTXPk.f6rOkeW);
                                                                        int i80 = 0;
                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                        GLES20.glDisableVertexAttribArray(i65);
                                                                        int i81 = 1;
                                                                        while (-1 < i81) {
                                                                            iaknp4.f6rOkeW(i81);
                                                                            GLES20.glBindTexture(3553, i80);
                                                                            i81--;
                                                                            i80 = 0;
                                                                        }
                                                                        if (1 <= Nz1TwXGk) {
                                                                            int i82 = 1;
                                                                            while (true) {
                                                                                DataModel_yluye ADIKda2 = EffectDef_b7ZaW2Sr.ADIKda(i82, i73, i74);
                                                                                i342 = i79;
                                                                                int intValue6 = ((Number) ADIKda2.ADIKda).intValue();
                                                                                int intValue7 = ((Number) ADIKda2.AAWjF6fH).intValue();
                                                                                int i83 = Nz1TwXGk;
                                                                                int i84 = i82 + 1;
                                                                                int i85 = i82;
                                                                                DataModel_yluye ADIKda3 = EffectDef_b7ZaW2Sr.ADIKda(i84, i73, i74);
                                                                                int intValue8 = ((Number) ADIKda3.ADIKda).intValue();
                                                                                int intValue9 = ((Number) ADIKda3.AAWjF6fH).intValue();
                                                                                i3322 = i73;
                                                                                GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i84]);
                                                                                i36 = i74;
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue8, "x", intValue9), lwH0w.yzolvGg("scene post target ", "x", intValue8, " incomplete; stage skipped", intValue9));
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, intValue8, intValue9);
                                                                                    GLES20.glUseProgram(i68);
                                                                                    GLRender_jHcWGXEij jhcwgxeij5 = jhcwgxeij3;
                                                                                    bc9lbtax5.whjgU(jhcwgxeij5, "uColor", 0, bc9lbtax5.HFMOOd6dn()[i85]);
                                                                                    float f79 = f66 * f67;
                                                                                    GLES20.glUniform2f(jhcwgxeij5.f6rOkeW("uHalf"), f79 / intValue6, f79 / intValue7);
                                                                                    if (i67 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i68, str7);
                                                                                    } else {
                                                                                        int i86 = i68;
                                                                                        GLES20.glEnableVertexAttribArray(i67);
                                                                                        int i87 = i67;
                                                                                        GLRender_iAknp.whjgU(iaknp4, i87, yd76zTXPk.f6rOkeW);
                                                                                        int i88 = 0;
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i87);
                                                                                        int i89 = 1;
                                                                                        while (-1 < i89) {
                                                                                            iaknp4.f6rOkeW(i89);
                                                                                            GLES20.glBindTexture(3553, i88);
                                                                                            i89--;
                                                                                            i88 = 0;
                                                                                        }
                                                                                        i352 = i83;
                                                                                        if (i85 != i352) {
                                                                                            i68 = i86;
                                                                                            i67 = i87;
                                                                                            jhcwgxeij3 = jhcwgxeij5;
                                                                                            i82 = i84;
                                                                                            i74 = i36;
                                                                                            i79 = i342;
                                                                                            Nz1TwXGk = i352;
                                                                                            i73 = i3322;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i3322 = i73;
                                                                            i342 = i79;
                                                                            i352 = Nz1TwXGk;
                                                                            i36 = i74;
                                                                        }
                                                                        int i90 = i352;
                                                                        while (true) {
                                                                            if (i90 > 0) {
                                                                                int i91 = i90 == i352 ? bc9lbtax5.HFMOOd6dn()[i90 + 1] : bc9lbtax5.pCMOplmOO()[i90 + 1];
                                                                                int i92 = i36;
                                                                                int i93 = i3322;
                                                                                DataModel_yluye ADIKda4 = EffectDef_b7ZaW2Sr.ADIKda(i90 + 1, i93, i92);
                                                                                int i94 = i352;
                                                                                int intValue10 = ((Number) ADIKda4.ADIKda).intValue();
                                                                                int intValue11 = ((Number) ADIKda4.AAWjF6fH).intValue();
                                                                                String str8 = str7;
                                                                                DataModel_yluye ADIKda5 = EffectDef_b7ZaW2Sr.ADIKda(i90, i93, i92);
                                                                                int i95 = i90;
                                                                                int intValue12 = ((Number) ADIKda5.ADIKda).intValue();
                                                                                int intValue13 = ((Number) ADIKda5.AAWjF6fH).intValue();
                                                                                GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.pCMOplmOO()[i95]);
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue12, "x", intValue13), lwH0w.yzolvGg("scene post target ", "x", intValue12, " incomplete; stage skipped", intValue13));
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, intValue12, intValue13);
                                                                                    GLES20.glUseProgram(i70);
                                                                                    GLRender_jHcWGXEij jhcwgxeij6 = jhcwgxeij4;
                                                                                    bc9lbtax5.whjgU(jhcwgxeij6, "uColor", 0, i91);
                                                                                    float f80 = f66 * f67;
                                                                                    GLES20.glUniform2f(jhcwgxeij6.f6rOkeW("uHalf"), f80 / intValue10, f80 / intValue11);
                                                                                    if (i69 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i70, str8);
                                                                                    } else {
                                                                                        int i96 = i70;
                                                                                        str7 = str8;
                                                                                        GLES20.glEnableVertexAttribArray(i69);
                                                                                        int i97 = i69;
                                                                                        GLRender_iAknp.whjgU(iaknp4, i97, yd76zTXPk.f6rOkeW);
                                                                                        int i98 = 0;
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i97);
                                                                                        int i99 = 1;
                                                                                        while (-1 < i99) {
                                                                                            iaknp4.f6rOkeW(i99);
                                                                                            GLES20.glBindTexture(3553, i98);
                                                                                            i99--;
                                                                                            i98 = 0;
                                                                                        }
                                                                                        jhcwgxeij4 = jhcwgxeij6;
                                                                                        i70 = i96;
                                                                                        i69 = i97;
                                                                                        i90 = i95 - 1;
                                                                                        i352 = i94;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                GLRender_iAknp.wZgCypW(iaknp4, intValue3);
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    int i100 = i36;
                                                                                    int i101 = i3322;
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i101, "x", i100), lwH0w.yzolvGg("scene post target ", "x", i101, " incomplete; stage skipped", i100));
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, i3322, i36);
                                                                                    GLES20.glUseProgram(i72);
                                                                                    bc9lbtax5.whjgU(AAWjF6fH7, "uColor", 0, i342);
                                                                                    bc9lbtax5.whjgU(AAWjF6fH7, "uGlow", 1, bc9lbtax5.pCMOplmOO()[1]);
                                                                                    GLES20.glUniform1f(AAWjF6fH7.f6rOkeW("uIntensity"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f));
                                                                                    if (i71 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i72, str7);
                                                                                    } else {
                                                                                        GLES20.glEnableVertexAttribArray(i71);
                                                                                        GLRender_iAknp.whjgU(iaknp4, i71, yd76zTXPk.f6rOkeW);
                                                                                        int i102 = 0;
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i71);
                                                                                        int i103 = 1;
                                                                                        while (-1 < i103) {
                                                                                            iaknp4.f6rOkeW(i103);
                                                                                            GLES20.glBindTexture(3553, i102);
                                                                                            i103--;
                                                                                            i102 = 0;
                                                                                        }
                                                                                        z12 = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                z12 = false;
                                                return Boolean.valueOf(z12);
                                        }
                                    }
                                });
                            }
                            mfuBd = s3jQSesO.l844Z;
                            if (mfuBd.f6rOkeW) {
                                final int i342 = 0;
                                GLRender_bc9lbTAx.ADIKda(bc9lbtax2, xfipftt2, arrayList21, "flare", new dLG4I() { // from class: NfXUaf
                                    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
                                    
                                        return null;
                                     */
                                    @Override // defpackage.dLG4I
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final Object invoke(Object obj5) {
                                        boolean z10;
                                        String str3;
                                        GLRender_jHcWGXEij jhcwgxeij;
                                        boolean z11;
                                        boolean z12;
                                        float f66;
                                        float f67;
                                        String str4;
                                        int i3322;
                                        int i3422;
                                        int i352;
                                        int i36;
                                        int i37 = i342;
                                        DataModel_xFIPftT xfipftt4 = xfipftt2;
                                        YPJkN yPJkN3 = yPJkN;
                                        GLRender_bc9lbTAx bc9lbtax5 = bc9lbtax2;
                                        switch (i37) {
                                            case 0:
                                                int intValue = ((Integer) obj5).intValue();
                                                int i38 = xfipftt4.ADIKda;
                                                float[] fArr11 = bc9lbtax5.LyrUgTu;
                                                float[] fArr12 = bc9lbtax5.ETXmI;
                                                GLRender_eiF65DCY eif65dcy2 = bc9lbtax5.f6rOkeW;
                                                float[] fArr13 = bc9lbtax5.yzolvGg;
                                                GLRender_iAknp iaknp2 = bc9lbtax5.l844Z;
                                                GLRender_jHcWGXEij AAWjF6fH = bc9lbtax5.AAWjF6fH(new t8uXYFVy(7), "visibility");
                                                if (AAWjF6fH != null) {
                                                    int i39 = AAWjF6fH.whjgU;
                                                    int i40 = AAWjF6fH.f6rOkeW;
                                                    GLRender_jHcWGXEij AAWjF6fH2 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(9), "flare");
                                                    if (AAWjF6fH2 != null) {
                                                        int i41 = AAWjF6fH2.whjgU;
                                                        int i42 = AAWjF6fH2.f6rOkeW;
                                                        if (bc9lbtax5.QVd7WzeM == 0) {
                                                            str3 = "x";
                                                            jhcwgxeij = AAWjF6fH2;
                                                            int f6rOkeW3 = bc9lbtax5.f6rOkeW(8, 1);
                                                            bc9lbtax5.QVd7WzeM = f6rOkeW3;
                                                            if (f6rOkeW3 == 0) {
                                                                bc9lbtax5.UgSSdblux("vis", "scene flare skipped: Ads_no visibility target");
                                                            } else {
                                                                iaknp2.getClass();
                                                                GLES20.glBindTexture(3553, f6rOkeW3);
                                                                eif65dcy2.getClass();
                                                                GLES20.glTexParameteri(3553, 10241, 9728);
                                                                GLES20.glTexParameteri(3553, 10240, 9728);
                                                            }
                                                        } else {
                                                            str3 = "x";
                                                            jhcwgxeij = AAWjF6fH2;
                                                        }
                                                        S3jQSesO s3jQSesO3 = yPJkN3.UgSSdblux;
                                                        int i43 = yPJkN3.ezDzCv6;
                                                        float f68 = yPJkN3.HFMOOd6dn;
                                                        float f69 = yPJkN3.pCMOplmOO;
                                                        int i44 = yPJkN3.whjgU;
                                                        int i45 = yPJkN3.f6rOkeW;
                                                        MfuBd mfuBd3 = s3jQSesO3.l844Z;
                                                        List tDwmhV29 = BVWVeKmIb.tDwmhV29(yPJkN3.QVd7WzeM, 8);
                                                        vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr12);
                                                        vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr13);
                                                        vgE25n5N.nATouEU(TimelineKeyframeEngine.ezDzCv6, fArr11);
                                                        Iterator it6 = tDwmhV29.iterator();
                                                        int i46 = 0;
                                                        while (true) {
                                                            Iterator it7 = it6;
                                                            if (it6.hasNext()) {
                                                                Object next = it7.next();
                                                                int i47 = i46 + 1;
                                                                if (i46 < 0) {
                                                                    oq9Xze3p.Je7HgT();
                                                                    throw null;
                                                                }
                                                                NA1dT nA1dT2 = (NA1dT) next;
                                                                int i48 = i46 * 4;
                                                                int i49 = i46;
                                                                float f70 = nA1dT2.f6rOkeW;
                                                                fArr12[i48] = f70;
                                                                int i50 = i48 + 1;
                                                                float f71 = nA1dT2.whjgU;
                                                                fArr12[i50] = f71;
                                                                int DataModel_i51 = i48 + 2;
                                                                fArr12[DataModel_i51] = nA1dT2.ezDzCv6;
                                                                int UI_i52 = i48 + 3;
                                                                fArr12[UI_i52] = 1.0f;
                                                                fArr13[i48] = i45 * f70;
                                                                fArr13[i50] = i44 * f71;
                                                                float[] fArr14 = fArr11;
                                                                fArr13[DataModel_i51] = EffectDef_p54LN8d.j8bBm6Bc(mfuBd3.whjgU, TimelineKeyframeEngine.ezDzCv6, 4.0f) * nA1dT2.ul9uLJUM;
                                                                fArr13[UI_i52] = 1.0f;
                                                                int i53 = i49 * 3;
                                                                fArr14[i53] = nA1dT2.l844Z;
                                                                fArr14[i53 + 1] = nA1dT2.UgSSdblux;
                                                                fArr14[i53 + 2] = nA1dT2.HFMOOd6dn;
                                                                it6 = it7;
                                                                i46 = i47;
                                                                mfuBd3 = mfuBd3;
                                                                fArr11 = fArr14;
                                                            } else {
                                                                MfuBd mfuBd4 = mfuBd3;
                                                                float[] fArr15 = fArr11;
                                                                float f72 = 0.012f * f69 * f68;
                                                                GLRender_iAknp.wZgCypW(iaknp2, bc9lbtax5.QVd7WzeM);
                                                                iaknp2.getClass();
                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                    bc9lbtax5.UgSSdblux("fbo:8x1", "scene post target 8x1 incomplete; stage skipped");
                                                                } else {
                                                                    GLES20.glViewport(0, 0, 8, 1);
                                                                    GLES20.glUseProgram(i40);
                                                                    bc9lbtax5.whjgU(AAWjF6fH, "uDepth", 0, i43);
                                                                    int f6rOkeW4 = AAWjF6fH.f6rOkeW("uLight");
                                                                    fArr12.getClass();
                                                                    GLES20.glUniform4fv(f6rOkeW4, 8, fArr12, 0);
                                                                    float f73 = i45;
                                                                    float f74 = i44;
                                                                    GLES20.glUniform2f(AAWjF6fH.f6rOkeW("uTapRadius"), f72 / f73, f72 / f74);
                                                                    GLES20.glUniform1f(AAWjF6fH.f6rOkeW("uHasDepth"), i43 != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                                                    if (i39 < 0) {
                                                                        bc9lbtax5.UgSSdblux("apos:" + i40, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                    } else {
                                                                        GLES20.glEnableVertexAttribArray(i39);
                                                                        GLRender_iAknp.whjgU(iaknp2, i39, yd76zTXPk.f6rOkeW);
                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                        GLES20.glDisableVertexAttribArray(i39);
                                                                        for (int i54 = 1; -1 < i54; i54--) {
                                                                            iaknp2.f6rOkeW(i54);
                                                                            GLES20.glBindTexture(3553, 0);
                                                                        }
                                                                        GLRender_iAknp.wZgCypW(iaknp2, intValue);
                                                                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                            String str5 = str3;
                                                                            bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i45, str5, i44), lwH0w.yzolvGg("scene post target ", str5, i45, " incomplete; stage skipped", i44));
                                                                            z10 = false;
                                                                        } else {
                                                                            GLES20.glViewport(0, 0, i45, i44);
                                                                            GLES20.glUseProgram(i42);
                                                                            GLRender_jHcWGXEij jhcwgxeij2 = jhcwgxeij;
                                                                            bc9lbtax5.whjgU(jhcwgxeij2, "uColor", 0, i38);
                                                                            bc9lbtax5.whjgU(jhcwgxeij2, "uVis", 1, bc9lbtax5.QVd7WzeM);
                                                                            int f6rOkeW5 = jhcwgxeij2.f6rOkeW("uFlare");
                                                                            fArr13.getClass();
                                                                            GLES20.glUniform4fv(f6rOkeW5, 8, fArr13, 0);
                                                                            int f6rOkeW6 = jhcwgxeij2.f6rOkeW("uFlareColor");
                                                                            fArr15.getClass();
                                                                            GLES20.glUniform3fv(f6rOkeW6, 8, fArr15, 0);
                                                                            GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uCentre"), yPJkN3.ADIKda, yPJkN3.AAWjF6fH);
                                                                            GLES20.glUniform2f(jhcwgxeij2.f6rOkeW("uSize"), f73, f74);
                                                                            GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uUnit"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ezDzCv6, 0.1f, 4.0f) * f69 * f68);
                                                                            GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uHaze"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                            GLES20.glUniform1f(jhcwgxeij2.f6rOkeW("uStreaks"), EffectDef_p54LN8d.j8bBm6Bc(mfuBd4.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                            if (i41 < 0) {
                                                                                bc9lbtax5.UgSSdblux("apos:" + i42, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                            } else {
                                                                                GLES20.glEnableVertexAttribArray(i41);
                                                                                GLRender_iAknp.whjgU(iaknp2, i41, yd76zTXPk.f6rOkeW);
                                                                                GLES20.glDrawArrays(5, 0, 4);
                                                                                GLES20.glDisableVertexAttribArray(i41);
                                                                                for (int i55 = 1; -1 < i55; i55--) {
                                                                                    iaknp2.f6rOkeW(i55);
                                                                                    GLES20.glBindTexture(3553, 0);
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                z10 = false;
                                                return Boolean.valueOf(z10);
                                            case 1:
                                                int intValue2 = ((Integer) obj5).intValue();
                                                int i56 = xfipftt4.ADIKda;
                                                GLRender_iAknp iaknp3 = bc9lbtax5.l844Z;
                                                GLRender_jHcWGXEij AAWjF6fH3 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(10), "fog");
                                                if (AAWjF6fH3 != null) {
                                                    int i57 = AAWjF6fH3.whjgU;
                                                    int i58 = AAWjF6fH3.f6rOkeW;
                                                    S3jQSesO s3jQSesO4 = yPJkN3.UgSSdblux;
                                                    float f75 = yPJkN3.l844Z;
                                                    float f76 = yPJkN3.ul9uLJUM;
                                                    int i59 = yPJkN3.whjgU;
                                                    int i60 = yPJkN3.f6rOkeW;
                                                    YhinQsE yhinQsE3 = s3jQSesO4.ezDzCv6;
                                                    List list14 = lZYtqcA.f6rOkeW;
                                                    int i61 = yhinQsE3.whjgU;
                                                    float[] fArr16 = {((i61 >> 16) & 255) / 255.0f, ((i61 >> 8) & 255) / 255.0f, (i61 & 255) / 255.0f};
                                                    GLRender_iAknp.wZgCypW(iaknp3, intValue2);
                                                    iaknp3.getClass();
                                                    if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                        bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i60, "x", i59), lwH0w.yzolvGg("scene post target ", "x", i60, " incomplete; stage skipped", i59));
                                                        z11 = false;
                                                    } else {
                                                        GLES20.glViewport(0, 0, i60, i59);
                                                        GLES20.glUseProgram(i58);
                                                        bc9lbtax5.whjgU(AAWjF6fH3, "uColor", 0, i56);
                                                        bc9lbtax5.whjgU(AAWjF6fH3, "uDepth", 1, yPJkN3.ezDzCv6);
                                                        GLES20.glUniform2f(AAWjF6fH3.f6rOkeW("uTexel"), 1.0f / i60, 1.0f / i59);
                                                        GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFog"), lZYtqcA.whjgU(yhinQsE3.ezDzCv6, f76, f75), lZYtqcA.whjgU(yhinQsE3.ul9uLJUM, f76, f75), EffectDef_p54LN8d.j8bBm6Bc(yhinQsE3.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                        GLES20.glUniform3f(AAWjF6fH3.f6rOkeW("uFogColor"), fArr16[0], fArr16[1], fArr16[2]);
                                                        if (i57 < 0) {
                                                            bc9lbtax5.UgSSdblux("apos:" + i58, "scene post program has Ads_no aPos attribute; stage skipped");
                                                        } else {
                                                            GLES20.glEnableVertexAttribArray(i57);
                                                            GLRender_iAknp.whjgU(iaknp3, i57, yd76zTXPk.f6rOkeW);
                                                            int i62 = 0;
                                                            GLES20.glDrawArrays(5, 0, 4);
                                                            GLES20.glDisableVertexAttribArray(i57);
                                                            int i63 = 1;
                                                            while (-1 < i63) {
                                                                iaknp3.f6rOkeW(i63);
                                                                GLES20.glBindTexture(3553, i62);
                                                                i63--;
                                                                i62 = 0;
                                                            }
                                                            z11 = true;
                                                        }
                                                    }
                                                    return Boolean.valueOf(z11);
                                                }
                                                z11 = false;
                                                return Boolean.valueOf(z11);
                                            default:
                                                int intValue3 = ((Integer) obj5).intValue();
                                                int i64 = xfipftt4.ADIKda;
                                                GLRender_iAknp iaknp4 = bc9lbtax5.l844Z;
                                                GLRender_jHcWGXEij AAWjF6fH4 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(11), "bloomBright");
                                                if (AAWjF6fH4 != null) {
                                                    int i65 = AAWjF6fH4.whjgU;
                                                    int i66 = AAWjF6fH4.f6rOkeW;
                                                    GLRender_jHcWGXEij AAWjF6fH5 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(12), "bloomDown");
                                                    if (AAWjF6fH5 != null) {
                                                        int i67 = AAWjF6fH5.whjgU;
                                                        int i68 = AAWjF6fH5.f6rOkeW;
                                                        GLRender_jHcWGXEij jhcwgxeij3 = AAWjF6fH5;
                                                        GLRender_jHcWGXEij AAWjF6fH6 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(13), "bloomUp");
                                                        if (AAWjF6fH6 != null) {
                                                            int i69 = AAWjF6fH6.whjgU;
                                                            int i70 = AAWjF6fH6.f6rOkeW;
                                                            GLRender_jHcWGXEij jhcwgxeij4 = AAWjF6fH6;
                                                            GLRender_jHcWGXEij AAWjF6fH7 = bc9lbtax5.AAWjF6fH(new t8uXYFVy(14), "bloomComposite");
                                                            if (AAWjF6fH7 != null) {
                                                                int i71 = AAWjF6fH7.whjgU;
                                                                int i72 = AAWjF6fH7.f6rOkeW;
                                                                IIWYE iiwye2 = yPJkN3.UgSSdblux.ul9uLJUM;
                                                                int i73 = yPJkN3.f6rOkeW;
                                                                int i74 = yPJkN3.whjgU;
                                                                List list15 = lZYtqcA.f6rOkeW;
                                                                float f77 = iiwye2.ul9uLJUM;
                                                                float f78 = yPJkN3.HFMOOd6dn;
                                                                float max2 = Math.max(EffectDef_p54LN8d.j8bBm6Bc(f77, 1.0f, 200.0f) * (f78 >= 0.01f ? f78 : 0.01f), 1.0f);
                                                                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(ModelVideoImportPipeline.vm8bbaTX(Math.max(max2, 2.0f))) - 1, 1, Math.min(7, Math.max(1, ((int) ModelVideoImportPipeline.vm8bbaTX(Math.max(Math.min(i73, i74), 4) / 2.0f)) - 1)));
                                                                int i75 = Nz1TwXGk + 1;
                                                                float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(max2 / ((float) Math.pow(2.0d, i75)), 0.5f, 2.0f);
                                                                String str6 = "Required value was null.";
                                                                int i76 = 1;
                                                                if (1 <= i75) {
                                                                    f67 = 0.5f;
                                                                    int i77 = 1;
                                                                    while (true) {
                                                                        int[] HFMOOd6dn = bc9lbtax5.HFMOOd6dn();
                                                                        f66 = j8bBm6Bc5;
                                                                        XsqtT4 xsqtT42 = bc9lbtax5.AAWjF6fH;
                                                                        if (xsqtT42 == null) {
                                                                            Analytics_xd5R7wH.UgSSdblux(str6);
                                                                            break;
                                                                        } else {
                                                                            str4 = str6;
                                                                            if (bc9lbtax5.l844Z(HFMOOd6dn, xsqtT42.ezDzCv6, i77, EffectDef_b7ZaW2Sr.ADIKda(i77, i73, i74))) {
                                                                                if (i77 != i75) {
                                                                                    i77++;
                                                                                    j8bBm6Bc5 = f66;
                                                                                    str6 = str4;
                                                                                } else {
                                                                                    i76 = 1;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    f66 = j8bBm6Bc5;
                                                                    f67 = 0.5f;
                                                                    str4 = "Required value was null.";
                                                                }
                                                                if (i76 <= Nz1TwXGk) {
                                                                    int i78 = 1;
                                                                    while (true) {
                                                                        int[] pCMOplmOO = bc9lbtax5.pCMOplmOO();
                                                                        XsqtT4 xsqtT43 = bc9lbtax5.AAWjF6fH;
                                                                        if (xsqtT43 == null) {
                                                                            Analytics_xd5R7wH.UgSSdblux(str4);
                                                                            break;
                                                                        } else if (bc9lbtax5.l844Z(pCMOplmOO, xsqtT43.l844Z, i78, EffectDef_b7ZaW2Sr.ADIKda(i78, i73, i74))) {
                                                                            if (i78 != Nz1TwXGk) {
                                                                                i78++;
                                                                            } else {
                                                                                i76 = 1;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                DataModel_yluye ADIKda = EffectDef_b7ZaW2Sr.ADIKda(i76, i73, i74);
                                                                int intValue4 = ((Number) ADIKda.ADIKda).intValue();
                                                                int intValue5 = ((Number) ADIKda.AAWjF6fH).intValue();
                                                                GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i76]);
                                                                iaknp4.getClass();
                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue4, "x", intValue5), lwH0w.yzolvGg("scene post target ", "x", intValue4, " incomplete; stage skipped", intValue5));
                                                                } else {
                                                                    GLES20.glViewport(0, 0, intValue4, intValue5);
                                                                    GLES20.glUseProgram(i66);
                                                                    int i79 = i64;
                                                                    bc9lbtax5.whjgU(AAWjF6fH4, "uColor", 0, i79);
                                                                    GLES20.glUniform2f(AAWjF6fH4.f6rOkeW("uSrcTexel"), 1.0f / i73, 1.0f / i74);
                                                                    GLES20.glUniform1f(AAWjF6fH4.f6rOkeW("uThreshold"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                                                    if (i65 < 0) {
                                                                        bc9lbtax5.UgSSdblux("apos:" + i66, "scene post program has Ads_no aPos attribute; stage skipped");
                                                                    } else {
                                                                        String str7 = "scene post program has Ads_no aPos attribute; stage skipped";
                                                                        GLES20.glEnableVertexAttribArray(i65);
                                                                        GLRender_iAknp.whjgU(iaknp4, i65, yd76zTXPk.f6rOkeW);
                                                                        int i80 = 0;
                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                        GLES20.glDisableVertexAttribArray(i65);
                                                                        int i81 = 1;
                                                                        while (-1 < i81) {
                                                                            iaknp4.f6rOkeW(i81);
                                                                            GLES20.glBindTexture(3553, i80);
                                                                            i81--;
                                                                            i80 = 0;
                                                                        }
                                                                        if (1 <= Nz1TwXGk) {
                                                                            int i82 = 1;
                                                                            while (true) {
                                                                                DataModel_yluye ADIKda2 = EffectDef_b7ZaW2Sr.ADIKda(i82, i73, i74);
                                                                                i3422 = i79;
                                                                                int intValue6 = ((Number) ADIKda2.ADIKda).intValue();
                                                                                int intValue7 = ((Number) ADIKda2.AAWjF6fH).intValue();
                                                                                int i83 = Nz1TwXGk;
                                                                                int i84 = i82 + 1;
                                                                                int i85 = i82;
                                                                                DataModel_yluye ADIKda3 = EffectDef_b7ZaW2Sr.ADIKda(i84, i73, i74);
                                                                                int intValue8 = ((Number) ADIKda3.ADIKda).intValue();
                                                                                int intValue9 = ((Number) ADIKda3.AAWjF6fH).intValue();
                                                                                i3322 = i73;
                                                                                GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.HFMOOd6dn()[i84]);
                                                                                i36 = i74;
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue8, "x", intValue9), lwH0w.yzolvGg("scene post target ", "x", intValue8, " incomplete; stage skipped", intValue9));
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, intValue8, intValue9);
                                                                                    GLES20.glUseProgram(i68);
                                                                                    GLRender_jHcWGXEij jhcwgxeij5 = jhcwgxeij3;
                                                                                    bc9lbtax5.whjgU(jhcwgxeij5, "uColor", 0, bc9lbtax5.HFMOOd6dn()[i85]);
                                                                                    float f79 = f66 * f67;
                                                                                    GLES20.glUniform2f(jhcwgxeij5.f6rOkeW("uHalf"), f79 / intValue6, f79 / intValue7);
                                                                                    if (i67 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i68, str7);
                                                                                    } else {
                                                                                        int i86 = i68;
                                                                                        GLES20.glEnableVertexAttribArray(i67);
                                                                                        int i87 = i67;
                                                                                        GLRender_iAknp.whjgU(iaknp4, i87, yd76zTXPk.f6rOkeW);
                                                                                        int i88 = 0;
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i87);
                                                                                        int i89 = 1;
                                                                                        while (-1 < i89) {
                                                                                            iaknp4.f6rOkeW(i89);
                                                                                            GLES20.glBindTexture(3553, i88);
                                                                                            i89--;
                                                                                            i88 = 0;
                                                                                        }
                                                                                        i352 = i83;
                                                                                        if (i85 != i352) {
                                                                                            i68 = i86;
                                                                                            i67 = i87;
                                                                                            jhcwgxeij3 = jhcwgxeij5;
                                                                                            i82 = i84;
                                                                                            i74 = i36;
                                                                                            i79 = i3422;
                                                                                            Nz1TwXGk = i352;
                                                                                            i73 = i3322;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i3322 = i73;
                                                                            i3422 = i79;
                                                                            i352 = Nz1TwXGk;
                                                                            i36 = i74;
                                                                        }
                                                                        int i90 = i352;
                                                                        while (true) {
                                                                            if (i90 > 0) {
                                                                                int i91 = i90 == i352 ? bc9lbtax5.HFMOOd6dn()[i90 + 1] : bc9lbtax5.pCMOplmOO()[i90 + 1];
                                                                                int i92 = i36;
                                                                                int i93 = i3322;
                                                                                DataModel_yluye ADIKda4 = EffectDef_b7ZaW2Sr.ADIKda(i90 + 1, i93, i92);
                                                                                int i94 = i352;
                                                                                int intValue10 = ((Number) ADIKda4.ADIKda).intValue();
                                                                                int intValue11 = ((Number) ADIKda4.AAWjF6fH).intValue();
                                                                                String str8 = str7;
                                                                                DataModel_yluye ADIKda5 = EffectDef_b7ZaW2Sr.ADIKda(i90, i93, i92);
                                                                                int i95 = i90;
                                                                                int intValue12 = ((Number) ADIKda5.ADIKda).intValue();
                                                                                int intValue13 = ((Number) ADIKda5.AAWjF6fH).intValue();
                                                                                GLRender_iAknp.wZgCypW(iaknp4, bc9lbtax5.pCMOplmOO()[i95]);
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", intValue12, "x", intValue13), lwH0w.yzolvGg("scene post target ", "x", intValue12, " incomplete; stage skipped", intValue13));
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, intValue12, intValue13);
                                                                                    GLES20.glUseProgram(i70);
                                                                                    GLRender_jHcWGXEij jhcwgxeij6 = jhcwgxeij4;
                                                                                    bc9lbtax5.whjgU(jhcwgxeij6, "uColor", 0, i91);
                                                                                    float f80 = f66 * f67;
                                                                                    GLES20.glUniform2f(jhcwgxeij6.f6rOkeW("uHalf"), f80 / intValue10, f80 / intValue11);
                                                                                    if (i69 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i70, str8);
                                                                                    } else {
                                                                                        int i96 = i70;
                                                                                        str7 = str8;
                                                                                        GLES20.glEnableVertexAttribArray(i69);
                                                                                        int i97 = i69;
                                                                                        GLRender_iAknp.whjgU(iaknp4, i97, yd76zTXPk.f6rOkeW);
                                                                                        int i98 = 0;
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i97);
                                                                                        int i99 = 1;
                                                                                        while (-1 < i99) {
                                                                                            iaknp4.f6rOkeW(i99);
                                                                                            GLES20.glBindTexture(3553, i98);
                                                                                            i99--;
                                                                                            i98 = 0;
                                                                                        }
                                                                                        jhcwgxeij4 = jhcwgxeij6;
                                                                                        i70 = i96;
                                                                                        i69 = i97;
                                                                                        i90 = i95 - 1;
                                                                                        i352 = i94;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                GLRender_iAknp.wZgCypW(iaknp4, intValue3);
                                                                                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                                                                                    int i100 = i36;
                                                                                    int i101 = i3322;
                                                                                    bc9lbtax5.UgSSdblux(lwH0w.AAWjF6fH("fbo:", i101, "x", i100), lwH0w.yzolvGg("scene post target ", "x", i101, " incomplete; stage skipped", i100));
                                                                                } else {
                                                                                    GLES20.glViewport(0, 0, i3322, i36);
                                                                                    GLES20.glUseProgram(i72);
                                                                                    bc9lbtax5.whjgU(AAWjF6fH7, "uColor", 0, i3422);
                                                                                    bc9lbtax5.whjgU(AAWjF6fH7, "uGlow", 1, bc9lbtax5.pCMOplmOO()[1]);
                                                                                    GLES20.glUniform1f(AAWjF6fH7.f6rOkeW("uIntensity"), EffectDef_p54LN8d.j8bBm6Bc(iiwye2.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f));
                                                                                    if (i71 < 0) {
                                                                                        bc9lbtax5.UgSSdblux("apos:" + i72, str7);
                                                                                    } else {
                                                                                        GLES20.glEnableVertexAttribArray(i71);
                                                                                        GLRender_iAknp.whjgU(iaknp4, i71, yd76zTXPk.f6rOkeW);
                                                                                        int i102 = 0;
                                                                                        GLES20.glDrawArrays(5, 0, 4);
                                                                                        GLES20.glDisableVertexAttribArray(i71);
                                                                                        int i103 = 1;
                                                                                        while (-1 < i103) {
                                                                                            iaknp4.f6rOkeW(i103);
                                                                                            GLES20.glBindTexture(3553, i102);
                                                                                            i103--;
                                                                                            i102 = 0;
                                                                                        }
                                                                                        z12 = true;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                z12 = false;
                                                return Boolean.valueOf(z12);
                                        }
                                    }
                                });
                            }
                            iaknp.f6rOkeW(0);
                            GLES20.glEnable(3042);
                            GLES20.glBlendFunc(1, 771);
                            bc9lbtax2.ul9uLJUM();
                            int i352 = xfipftt2.ADIKda;
                            if (arrayList21.isEmpty()) {
                            }
                            k6fzuJ = new K6fzuJ(i352, arrayList21 == null ? BVWVeKmIb.RB9Whqf(arrayList21, "; ", null, null, null, 62) : null);
                            th = null;
                        } catch (Throwable th5) {
                            iaknp.f6rOkeW(0);
                            GLES20.glEnable(3042);
                            GLES20.glBlendFunc(1, 771);
                            throw th5;
                        }
                        iaknp.getClass();
                        GLES20.glDisable(3042);
                        GLES20.glDisable(2929);
                        GLES20.glDisable(3089);
                        GLES20.glDisable(2884);
                        GLES20.glBindBuffer(34962, 0);
                        GLRender_iAknp.ul9uLJUM(iaknp, bc9lbtax4.pCMOplmOO);
                        if (i29 != 0) {
                            iaknp.f6rOkeW(0);
                            GLES20.glBindTexture(3553, i29);
                            eif65dcy.getClass();
                            GLES20.glTexParameteri(3553, 10241, 9728);
                            GLES20.glTexParameteri(3553, 10240, 9728);
                        }
                        xfipftt = new DataModel_xFIPftT();
                        xfipftt.ADIKda = i30;
                    } else {
                        th = null;
                        k6fzuJ = new K6fzuJ(i30, (String) (false ? 1 : 0));
                    }
                    String str3 = k6fzuJ.whjgU;
                    if (str3 == null || !z6) {
                        return k6fzuJ.f6rOkeW;
                    }
                    throw new j1bB5("3D scene effects failed: ".concat(str3), th);
                }
                bC2Y2x2 = bC2Y2x;
                fArr4 = fArr2;
                fArr5 = fArr3;
                qcmlacwn2 = qcmlacwn;
                f4 = f3;
                c = '\n';
                list4 = list11;
                qcmlacwn2.ETXmI.getClass();
                if (list4.isEmpty()) {
                }
                if (ywxpk3 == null) {
                }
            }
        } else {
            f = TimelineKeyframeEngine.ezDzCv6;
        }
        Ads_z = false;
        if (i >= 1) {
        }
        if (i2 >= 1) {
        }
        float[] tGbU5au4 = tGbU5au(wrzndvw2, j2, list3, map4, map3);
        HashMap hashMap2 = this.AAWjF6fH;
        yhinQsE = s3jQSesO.ezDzCv6;
        if (yhinQsE.f6rOkeW) {
        }
        fArr = fArr8;
        z3 = false;
        qcmlacwn = this;
        int i102 = i3;
        boolean z62 = z5;
        arrayList2 = arrayList;
        float f202 = f14;
        f3 = f15;
        Map map62 = map;
        gBIdZl gbidzl5 = new gBIdZl(arrayList2, s3jQSesO, UI_i9, i102, bC2Y2x5, fArr, jdqpC, tGbU5au4, hashMap2, z62, z3);
        fArr2 = fArr;
        fArr3 = jdqpC;
        bC2Y2x = bC2Y2x5;
        if (arrayList2.isEmpty()) {
        }
        bC2Y2x2 = bC2Y2x;
        fArr4 = fArr2;
        fArr5 = fArr3;
        qcmlacwn2 = qcmlacwn;
        f4 = f3;
        c = '\n';
        list4 = list11;
        qcmlacwn2.ETXmI.getClass();
        if (list4.isEmpty()) {
        }
        if (ywxpk3 == null) {
        }
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" Net_is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public final void AAWjF6fH(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r39v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" Net_is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public final boolean ABtCvv(int i, int i2, xIoW1C xiow1c, long j, long j2, List list, Map map, Map map2, Map map3, int i3, List list2, Set set, Map map4, long j3, float f, int i4) {
        int i5 = i;
        long j4 = j;
        xiow1c.getClass();
        list.getClass();
        map2.getClass();
        map3.getClass();
        list2.getClass();
        set.getClass();
        map4.getClass();
        GLRender_Yh9SB1 yh9SB1 = this.wZgCypW;
        yh9SB1.getClass();
        yh9SB1.LjzdkTaiR().ADIKda = j3;
        yh9SB1.nccOKIk2y().v1apS = j4;
        MLInfer_zvu5c zvu5cVar = yh9SB1.whjgU.RJNeFuOXC;
        if (j4 != zvu5cVar.ADIKda) {
            ((LinkedHashMap) zvu5cVar.AAWjF6fH).clear();
            zvu5cVar.ADIKda = j4;
        }
        xuhRWx0Hg xuhrwx0hg = yh9SB1.whjgU;
        List list3 = list;
        xuhrwx0hg.IlzY9q = list3;
        Map map5 = map2;
        xuhrwx0hg.bZnQgG = map5;
        Map map6 = map3;
        xuhrwx0hg.ICM9sxe = map6;
        Map map7 = map4;
        xuhrwx0hg.tbvUv = map7;
        yh9SB1.Nz1TwXGk();
        yh9SB1.whjgU.IexGxNR = yh9SB1.K9OlLG;
        yh9SB1.ezDzCv6();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) yh9SB1.efpUr().ADIKda;
        qcmlacwn.pCMOplmOO.clear();
        qcmlacwn.ADIKda.clear();
        qcmlacwn.l844Z.clear();
        qcmlacwn.UgSSdblux.clear();
        yh9SB1.whjgU.f6rOkeW = xiow1c;
        yh9SB1.whjgU.VqSO4Lt = set;
        yh9SB1.whjgU.qLct9R1Ik = MotionBlurLayerManager.beginPreviewFrameShutter(this, f, set, j);
        long j5 = 1000 / (i3 < 1 ? 1 : i3);
        long j6 = j5 >= 1 ? j5 : 1L;
        xuhRWx0Hg xuhrwx0hg2 = yh9SB1.whjgU;
        xuhrwx0hg2.v1apS = j6;
        yh9SB1.rDKpR1 = i3;
        long j7 = j2;
        xuhrwx0hg2.Kw4VCW3 = j7;
        GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) yh9SB1.JDp16().AAWjF6fH;
        while (true) {
            wd8jH wd8jh = (wd8jH) qcmlacwn2.rhcemTaC.poll();
            if (wd8jh == null) {
                break;
            }
            GLRender_Yh9SB1 yh9SB12 = yh9SB1;
            qcmlacwn2.rj2oTU(wd8jh, wd8jh.ADIKda == qcmlacwn2.qKXwb9);
            j4 = j;
            j7 = j2;
            list3 = list;
            map5 = map2;
            map6 = map3;
            map7 = map4;
            yh9SB1 = yh9SB12;
        }
        GLRender_Yh9SB1 yh9SB13 = yh9SB1;
        yh9SB13.pCMOplmOO(j4, j7, list3);
        yh9SB13.whjgU.LjzdkTaiR = false;
        yh9SB13.tGbU5au.clear();
        yh9SB13.M2b6zB.clear();
        yh9SB13.WfEYtijf = false;
        xuhRWx0Hg xuhrwx0hg3 = yh9SB13.whjgU;
        xuhrwx0hg3.kYyJL6z = false;
        yh9SB13.nATouEU = false;
        float f2 = xiow1c.f6rOkeW;
        float f3 = xiow1c.whjgU;
        float[] fArr = new float[16];
        fArr[0] = 2.0f / f2;
        fArr[5] = (-2.0f) / f3;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
        int i6 = xuhrwx0hg3.NrZbcH;
        if (i6 == 0 || xuhrwx0hg3.DVehOvVpO != i5 || xuhrwx0hg3.KGq6Kc274 != i2) {
            if (i6 != 0) {
                yh9SB13.QVd7WzeM(new int[]{i6});
            }
            xuhrwx0hg3.NrZbcH = yh9SB13.LjzdkTaiR().pCMOplmOO(i5, i2, null, "accum");
            xuhrwx0hg3.DVehOvVpO = i5;
            xuhrwx0hg3.KGq6Kc274 = i2;
        }
        yh9SB13.whjgU.rj2oTU = MotionBlurLayerManager.filterAndScaleVelocityMap(this, yh9SB13.K9OlLG(list2, list, map5, j2), map, list);
        GLRender_iAknp.ul9uLJUM(yh9SB13.f6rOkeW, yh9SB13.whjgU.hRCPsn);
        GLRender_iAknp.wZgCypW(yh9SB13.f6rOkeW, yh9SB13.whjgU.NrZbcH);
        yh9SB13.f6rOkeW.getClass();
        GLES20.glViewport(0, 0, i5, i2);
        xuhRWx0Hg xuhrwx0hg4 = yh9SB13.whjgU;
        xuhrwx0hg4.UgSSdblux = i5;
        xuhrwx0hg4.HFMOOd6dn = i2;
        yh9SB13.f6rOkeW.getClass();
        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        yh9SB13.f6rOkeW.getClass();
        GLES20.glClear(16384);
        GLRender_Yh9SB1.ETXmI(yh9SB13, fArr, j, j2, list, map, map2, map6, map7);
        GLRender_iAknp.ul9uLJUM(yh9SB13.f6rOkeW, 0);
        boolean Ads_z = EffectDef_merbN6e.DeqBrqJkz(i4) % org.mozilla.javascript.Context.VERSION_1_8 != 0;
        int i7 = Ads_z ? i2 : i5;
        if (!Ads_z) {
            i5 = i2;
        }
        yh9SB13.f6rOkeW.getClass();
        GLES20.glViewport(0, 0, i7, i5);
        xuhRWx0Hg xuhrwx0hg5 = yh9SB13.whjgU;
        xuhrwx0hg5.UgSSdblux = i7;
        xuhrwx0hg5.HFMOOd6dn = i5;
        float[] fArr2 = xuhrwx0hg5.nccOKIk2y;
        fArr2.getClass();
        DataModel_yluye kYyJL6z = EffectDef_merbN6e.kYyJL6z(i4);
        int intValue = ((Number) kYyJL6z.ADIKda).intValue();
        int intValue2 = ((Number) kYyJL6z.AAWjF6fH).intValue();
        if (intValue != 1) {
            float[] copyOf = Arrays.copyOf(fArr2, fArr2.length);
            for (int Ads_i8 = 0; Ads_i8 < 4; Ads_i8++) {
                int UI_i9 = Ads_i8 * 4;
                float f4 = fArr2[UI_i9];
                int i10 = UI_i9 + 1;
                float f5 = fArr2[i10];
                float f6 = intValue;
                float UI_f7 = intValue2;
                copyOf[UI_i9] = (f6 * f4) - (UI_f7 * f5);
                copyOf[i10] = (f6 * f5) + (UI_f7 * f4);
            }
            fArr2 = copyOf;
        }
        yh9SB13.LjzdkTaiR().HFMOOd6dn(fArr2);
        GLRender_DoSOwRon doSOwRon = yh9SB13.YjE2wtb2().UgSSdblux;
        if (doSOwRon != null) {
            yh9SB13.LjzdkTaiR().ezDzCv6(doSOwRon, 3553, yh9SB13.whjgU.NrZbcH, fArr2, yh9SB13.LjzdkTaiR().AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 0);
        }
        if (yh9SB13.whjgU.LjzdkTaiR) {
            yh9SB13.nccOKIk2y++;
            yh9SB13.kYyJL6z();
        }
        return !yh9SB13.whjgU.LjzdkTaiR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0286  */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [GLRender_qcMlACWN] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [jled6n] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ADIKda(wrznDVW wrzndvw, jled6n jled6nVar, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        GLRender_qcMlACWN qcmlacwn;
        jled6n jled6nVar2;
        GLRender_qcMlACWN qcmlacwn2;
        jled6n jled6nVar3;
        Collection values;
        Collection values2;
        Collection values3;
        ?? hasNext;
        Collection values4;
        try {
            try {
                List list2 = (List) map4.get(wrzndvw.f6rOkeW);
                if (list2 == null) {
                    list2 = iSrlW8ZYG.ADIKda;
                }
                Iterator it = LayerStyleManager.appendLayerStyleEffects(wrzndvw, list2, j2).iterator();
                ?? r1 = 0;
                while (true) {
                    hasNext = it.hasNext();
                    if (hasNext == 0) {
                        r1 = -1;
                        break;
                    }
                    Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
                    List list3 = EffectDef_X5eGk7w.f6rOkeW;
                    ObpsH whjgU = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
                    hasNext = whjgU != null ? whjgU.qLct9R1Ik : 0;
                    if (hasNext == rNQUL1DZ.TEMPORAL) {
                        break;
                    } else {
                        r1++;
                    }
                }
                int i = r1;
                try {
                    if (i >= 0) {
                        GLRender_qcMlACWN qcmlacwn3 = this;
                        jled6n jled6nVar4 = jled6nVar;
                        qcmlacwn3.QVd7WzeM(wrzndvw, jled6nVar4, fArr, j, j2, list, map, map2, map3, map4, i);
                        r1 = qcmlacwn3;
                        hasNext = jled6nVar4;
                    } else {
                        r1 = this;
                        hasNext = jled6nVar;
                        AAWjF6fH(wrzndvw, jled6nVar, fArr, j, j2, list, map, map2, map3, map4);
                    }
                    if (r1.ezDzCv6.Nz1TwXGk == 0) {
                        jled6n jled6nVar5 = (jled6n) BVWVeKmIb.NrZbcH(hasNext.f6rOkeW.ul9uLJUM);
                        if (EffectDef_kpF3wsvz.efpUr(jled6nVar5 != null ? jled6nVar5.whjgU : null, hasNext.whjgU)) {
                            Set keySet = r1.ezDzCv6.vw9q9qHLp.keySet();
                            keySet.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : keySet) {
                                List list4 = (List) obj;
                                list4.getClass();
                                if (BVWVeKmIb.Jtx7w0m(list4) == hasNext.f6rOkeW) {
                                    arrayList.add(obj);
                                }
                            }
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                Map map5 = (Map) r1.ezDzCv6.vw9q9qHLp.remove((List) obj2);
                                if (map5 != null && (values4 = map5.values()) != null) {
                                    Iterator it2 = values4.iterator();
                                    while (it2.hasNext()) {
                                        r1.kYyJL6z().pCMOplmOO((GLRender_Ua1erJ78) it2.next());
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    qcmlacwn2 = r1;
                    jled6nVar3 = hasNext;
                    qcmlacwn2.y5Wb1RRUB(wrzndvw.f6rOkeW, "render failure: " + e.getMessage());
                    qcmlacwn2.wZgCypW.jFnKp(wrzndvw, "model intersection target");
                    if (!qcmlacwn2.wZgCypW.wG8XtF && !qcmlacwn2.ezDzCv6.ABtCvv) {
                        xuhRWx0Hg xuhrwx0hg = qcmlacwn2.ezDzCv6;
                        if (!xuhrwx0hg.s58UT5AXy) {
                            if (xuhrwx0hg.Nz1TwXGk == 0) {
                                jled6n jled6nVar6 = (jled6n) BVWVeKmIb.NrZbcH(jled6nVar3.f6rOkeW.ul9uLJUM);
                                if (EffectDef_kpF3wsvz.efpUr(jled6nVar6 != null ? jled6nVar6.whjgU : null, jled6nVar3.whjgU)) {
                                    Set keySet2 = qcmlacwn2.ezDzCv6.vw9q9qHLp.keySet();
                                    keySet2.getClass();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj3 : keySet2) {
                                        List list5 = (List) obj3;
                                        list5.getClass();
                                        if (BVWVeKmIb.Jtx7w0m(list5) == jled6nVar3.f6rOkeW) {
                                            arrayList2.add(obj3);
                                        }
                                    }
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        Object obj4 = arrayList2.get(i3);
                                        i3++;
                                        Map map6 = (Map) qcmlacwn2.ezDzCv6.vw9q9qHLp.remove((List) obj4);
                                        if (map6 != null && (values3 = map6.values()) != null) {
                                            Iterator it3 = values3.iterator();
                                            while (it3.hasNext()) {
                                                qcmlacwn2.kYyJL6z().pCMOplmOO((GLRender_Ua1erJ78) it3.next());
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    throw new j1bB5("3D intersection could not be rendered", e);
                } catch (OutOfMemoryError e2) {
                    e = e2;
                    qcmlacwn = r1;
                    jled6nVar2 = hasNext;
                    qcmlacwn.y5Wb1RRUB(wrzndvw.f6rOkeW, "render memory failure");
                    qcmlacwn.wZgCypW.jFnKp(wrzndvw, "model intersection memory");
                    if (!qcmlacwn.wZgCypW.wG8XtF && !qcmlacwn.ezDzCv6.ABtCvv) {
                        xuhRWx0Hg xuhrwx0hg2 = qcmlacwn.ezDzCv6;
                        if (!xuhrwx0hg2.s58UT5AXy) {
                            if (xuhrwx0hg2.Nz1TwXGk == 0) {
                                jled6n jled6nVar7 = (jled6n) BVWVeKmIb.NrZbcH(jled6nVar2.f6rOkeW.ul9uLJUM);
                                if (EffectDef_kpF3wsvz.efpUr(jled6nVar7 != null ? jled6nVar7.whjgU : null, jled6nVar2.whjgU)) {
                                    Set keySet3 = qcmlacwn.ezDzCv6.vw9q9qHLp.keySet();
                                    keySet3.getClass();
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj5 : keySet3) {
                                        List list6 = (List) obj5;
                                        list6.getClass();
                                        if (BVWVeKmIb.Jtx7w0m(list6) == jled6nVar2.f6rOkeW) {
                                            arrayList3.add(obj5);
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i4 = 0;
                                    while (i4 < size3) {
                                        Object obj6 = arrayList3.get(i4);
                                        i4++;
                                        Map map7 = (Map) qcmlacwn.ezDzCv6.vw9q9qHLp.remove((List) obj6);
                                        if (map7 != null && (values2 = map7.values()) != null) {
                                            Iterator it4 = values2.iterator();
                                            while (it4.hasNext()) {
                                                qcmlacwn.kYyJL6z().pCMOplmOO((GLRender_Ua1erJ78) it4.next());
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    throw new j1bB5("3D intersection ran out Ads_of memory", e);
                }
            } catch (Throwable th) {
                th = th;
                if (this.ezDzCv6.Nz1TwXGk == 0) {
                    jled6n jled6nVar8 = (jled6n) BVWVeKmIb.NrZbcH(jled6nVar.f6rOkeW.ul9uLJUM);
                    if (EffectDef_kpF3wsvz.efpUr(jled6nVar8 != null ? jled6nVar8.whjgU : null, jled6nVar.whjgU)) {
                        Set keySet4 = this.ezDzCv6.vw9q9qHLp.keySet();
                        keySet4.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj7 : keySet4) {
                            List list7 = (List) obj7;
                            list7.getClass();
                            if (BVWVeKmIb.Jtx7w0m(list7) == jled6nVar.f6rOkeW) {
                                arrayList4.add(obj7);
                            }
                        }
                        int size4 = arrayList4.size();
                        int i5 = 0;
                        while (i5 < size4) {
                            Object obj8 = arrayList4.get(i5);
                            i5++;
                            Map map8 = (Map) this.ezDzCv6.vw9q9qHLp.remove((List) obj8);
                            if (map8 != null && (values = map8.values()) != null) {
                                Iterator it5 = values.iterator();
                                while (it5.hasNext()) {
                                    kYyJL6z().pCMOplmOO((GLRender_Ua1erJ78) it5.next());
                                }
                            }
                        }
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            qcmlacwn2 = this;
            jled6nVar3 = jled6nVar;
        } catch (OutOfMemoryError e4) {
            e = e4;
            qcmlacwn = this;
            jled6nVar2 = jled6nVar;
        } catch (Throwable th2) {
            th = th2;
            if (this.ezDzCv6.Nz1TwXGk == 0) {
            }
            throw th;
        }
    }

    public final void BeCsUfuE(long j) {
        Map map;
        long j2;
        Analytics_xm kYyJL6z;
        long j3;
        Map map2;
        VPc94yT vPc94yT;
        Iterator it;
        xuhRWx0Hg xuhrwx0hg;
        float f;
        ixiNe ixine;
        Analytics_xm xmVar;
        float f2;
        if (!this.wZgCypW.wG8XtF || this.ezDzCv6.UhKhm3qDn || this.ezDzCv6.A05T2PMh == null) {
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ezDzCv6.RJNeFuOXC.AAWjF6fH;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
        if (xuhrwx0hg2.RJNeFuOXC.ADIKda == j) {
            return;
        }
        long j4 = xuhrwx0hg2.Kw4VCW3;
        Map map3 = xuhrwx0hg2.bZnQgG;
        List u7AVZt5 = PoseTrack_hIZMnwM.u7AVZt5(xuhrwx0hg2.IlzY9q, j, xuhrwx0hg2.wZgCypW);
        dLG4I dlg4i = this.ezDzCv6.LyrUgTu;
        if (dlg4i == null || (map = (Map) dlg4i.invoke(Long.valueOf(j))) == null) {
            return;
        }
        ixiNe ul9uLJUM = this.ezDzCv6.ul9uLJUM(u7AVZt5, map, j, j4, map3);
        xuhRWx0Hg xuhrwx0hg3 = this.ezDzCv6;
        if (ul9uLJUM.equals(xuhrwx0hg3.whjgU)) {
            xuhRWx0Hg xuhrwx0hg4 = this.ezDzCv6;
            j2 = j;
            kYyJL6z = this.JDp16.kYyJL6z(j2, j4, u7AVZt5, map, map3, xuhrwx0hg4.ICM9sxe, xuhrwx0hg4.tbvUv);
            j3 = j4;
            map2 = map3;
        } else {
            ixiNe ixine2 = xuhrwx0hg3.whjgU;
            xuhrwx0hg3.whjgU = ul9uLJUM;
            try {
                xuhRWx0Hg xuhrwx0hg5 = this.ezDzCv6;
                j2 = j;
                kYyJL6z = this.JDp16.kYyJL6z(j2, j4, u7AVZt5, map, map3, xuhrwx0hg5.ICM9sxe, xuhrwx0hg5.tbvUv);
                j3 = j4;
                map2 = map3;
            } finally {
                xuhrwx0hg3.qLct9R1Ik(ixine2);
            }
        }
        Analytics_xm xmVar2 = kYyJL6z;
        HashMap hashMap = new HashMap(((List) xmVar2.AAWjF6fH).size() * 2);
        for (wrznDVW wrzndvw : (List) xmVar2.AAWjF6fH) {
            hashMap.put(wrzndvw.f6rOkeW, wrzndvw);
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            String str = (String) entry.getKey();
            kwvNyeB kwvnyeb = (kwvNyeB) entry.getValue();
            wrznDVW wrzndvw2 = (wrznDVW) hashMap.get(str);
            if (wrzndvw2 != null) {
                BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                if (!(bR5hKZl9 instanceof yNf4kkN)) {
                    this.ezDzCv6.getClass();
                    if (!xuhRWx0Hg.ADIKda(bR5hKZl9)) {
                        continue;
                    } else if (!EffectDef_kpF3wsvz.efpUr(map2.get(str), Boolean.FALSE)) {
                        if (wrzndvw2.K9OlLG(j2, j3) && (vPc94yT = (VPc94yT) this.JDp16.wG8XtF.get(str)) != null) {
                            k2Ltq f6rOkeW = wrzndvw2.f6rOkeW();
                            float whjgU = f6rOkeW.whjgU();
                            this.JDp16.getClass();
                            int eV98xC0 = GLRender_JSgGb7.eV98xC0(whjgU);
                            float f6rOkeW2 = f6rOkeW.f6rOkeW();
                            this.JDp16.getClass();
                            int eV98xC02 = GLRender_JSgGb7.eV98xC0(f6rOkeW2);
                            if (eV98xC0 > 0) {
                                if (eV98xC02 > 0) {
                                    m9fuUr m9fuur = (m9fuUr) ((Map) xmVar2.QVd7WzeM).get(str);
                                    if (m9fuur == null) {
                                        m9fuur = wrzndvw2.l844Z;
                                    }
                                    ixiNe ixine3 = ixiNe.ADIKda;
                                    kwvnyeb.getClass();
                                    m9fuUr m9fuur2 = m9fuur;
                                    if (kwvnyeb.whjgU) {
                                        ixine3 = ul9uLJUM;
                                    }
                                    xuhRWx0Hg xuhrwx0hg6 = this.ezDzCv6;
                                    long j5 = j3;
                                    if (ixine3.equals(xuhrwx0hg6.whjgU)) {
                                        float f3 = kwvnyeb.f6rOkeW;
                                        GLRender_JSgGb7 jSgGb7 = this.JDp16;
                                        xuhRWx0Hg xuhrwx0hg7 = jSgGb7.ezDzCv6;
                                        float f4 = xuhrwx0hg7.NypfFTf;
                                        xuhrwx0hg7.NypfFTf = f3;
                                        try {
                                            it = it2;
                                            f2 = f4;
                                        } catch (Throwable th) {
                                            th = th;
                                            f2 = f4;
                                        }
                                        try {
                                            n7Kbf mEMVIKn1G = this.JDp16.mEMVIKn1G(wrzndvw2, m9fuur2, eV98xC0, eV98xC02, j2, jSgGb7.Dvw0y(wrzndvw2, j2));
                                            if (vPc94yT.ezDzCv6 != mEMVIKn1G.f6rOkeW) {
                                                this.JDp16.soZGydHlB(vPc94yT, mEMVIKn1G, false);
                                                vPc94yT.l844Z = mEMVIKn1G.f6rOkeW;
                                                this.ezDzCv6.nATouEU++;
                                            }
                                            jSgGb7.ezDzCv6.NypfFTf = f2;
                                            ixine = ul9uLJUM;
                                            xmVar = xmVar2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            jSgGb7.ezDzCv6.NypfFTf = f2;
                                            throw th;
                                        }
                                    } else {
                                        it = it2;
                                        ixiNe ixine4 = xuhrwx0hg6.whjgU;
                                        xuhrwx0hg6.whjgU = ixine3;
                                        try {
                                            float f5 = kwvnyeb.f6rOkeW;
                                            GLRender_JSgGb7 jSgGb72 = this.JDp16;
                                            xuhRWx0Hg xuhrwx0hg8 = jSgGb72.ezDzCv6;
                                            float f6 = xuhrwx0hg8.NypfFTf;
                                            xuhrwx0hg8.NypfFTf = f5;
                                            try {
                                                try {
                                                    ixine = ul9uLJUM;
                                                    xuhrwx0hg = xuhrwx0hg6;
                                                    xmVar = xmVar2;
                                                    f = f6;
                                                    try {
                                                        n7Kbf mEMVIKn1G2 = this.JDp16.mEMVIKn1G(wrzndvw2, m9fuur2, eV98xC0, eV98xC02, j2, jSgGb72.Dvw0y(wrzndvw2, j2));
                                                        if (vPc94yT.ezDzCv6 != mEMVIKn1G2.f6rOkeW) {
                                                            this.JDp16.soZGydHlB(vPc94yT, mEMVIKn1G2, false);
                                                            vPc94yT.l844Z = mEMVIKn1G2.f6rOkeW;
                                                            this.ezDzCv6.nATouEU++;
                                                        }
                                                        try {
                                                            jSgGb72.ezDzCv6.NypfFTf = f;
                                                            xuhrwx0hg.qLct9R1Ik(ixine4);
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            xuhrwx0hg.qLct9R1Ik(ixine4);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        jSgGb72.ezDzCv6.NypfFTf = f;
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    xuhrwx0hg = xuhrwx0hg6;
                                                    f = f6;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                f = f6;
                                                xuhrwx0hg = xuhrwx0hg6;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            xuhrwx0hg = xuhrwx0hg6;
                                        }
                                    }
                                    j2 = j;
                                    it2 = it;
                                    xmVar2 = xmVar;
                                    j3 = j5;
                                    ul9uLJUM = ixine;
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
                j2 = j;
            }
        }
    }

    public final RBMrQ CaRhJh1(long j, boolean Ads_z) {
        dLG4I dlg4i = this.ezDzCv6.UwABhz;
        if (dlg4i == null) {
            return null;
        }
        if (this.l844Z.size() >= 128 && !this.l844Z.containsKey(Long.valueOf(j))) {
            this.l844Z.clear();
            this.UgSSdblux.clear();
        }
        HashMap hashMap = this.l844Z;
        Long valueOf = Long.valueOf(j);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = (RBMrQ) dlg4i.invoke(Long.valueOf(j));
            hashMap.put(valueOf, obj);
        }
        RBMrQ rBMrQ = (RBMrQ) obj;
        if (!Ads_z || !Timeline_vOY1MgJ.ADIKda(rBMrQ.f6rOkeW)) {
            return rBMrQ;
        }
        HashMap hashMap2 = this.UgSSdblux;
        Long valueOf2 = Long.valueOf(j);
        Object obj2 = hashMap2.get(valueOf2);
        if (obj2 == null) {
            dLG4I dlg4i2 = this.ezDzCv6.f8UnRI8;
            Map map = dlg4i2 != null ? (Map) dlg4i2.invoke(Long.valueOf(j)) : null;
            if (map == null) {
                map = LQieKsISC.ADIKda;
            }
            xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
            long j2 = xuhrwx0hg.Je7HgT;
            xuhrwx0hg.Je7HgT = j;
            try {
                List list = rBMrQ.f6rOkeW;
                Map map2 = rBMrQ.whjgU;
                RBMrQ whjgU = RBMrQ.whjgU(rBMrQ, (Map) Timeline_vOY1MgJ.Je7HgT(list, map2, this.JDp16.DVehOvVpO(list, map2, map)).QVd7WzeM);
                xuhrwx0hg.Je7HgT = j2;
                hashMap2.put(valueOf2, whjgU);
                obj2 = whjgU;
            } catch (Throwable th) {
                xuhrwx0hg.Je7HgT = j2;
                throw th;
            }
        }
        return (RBMrQ) obj2;
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [GLRender_DoSOwRon, GLRender_J9W19SVh, GLRender_JUQkkHuCG, GLRender_RzDZM, GLRender_V420hsL1o, java.lang.Boolean, GLRender_rvaodXcE] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    public final void DeqBrqJkz() {
        GLRender_sjskmuBh sjskmubh;
        int i;
        int i2;
        GLRender_bc9lbTAx bc9lbtax = this.tGbU5au;
        if (bc9lbtax != null) {
            bc9lbtax.ezDzCv6();
        }
        ?? r1 = 0;
        this.tGbU5au = null;
        this.JDp16.LjzdkTaiR();
        this.ETXmI.getClass();
        GLRender_q04aYW q04ayw = this.v1apS;
        if (q04ayw != null) {
            q04ayw.close();
        }
        PquFic3D pquFic3D = this.w1oFEcp8;
        if (pquFic3D != null) {
            pquFic3D.ezDzCv6();
        }
        this.w1oFEcp8 = null;
        ?? r2 = 0;
        udFZ2CUi(false);
        GLRender_DoSOwRon doSOwRon = this.EdgpIq;
        if (doSOwRon != null) {
            GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
            int i3 = doSOwRon.f6rOkeW;
            eif65dcy.getClass();
            GLES20.glDeleteProgram(i3);
        }
        w1oFEcp8(true);
        this.EdgpIq = null;
        this.v1apS = null;
        this.ezDzCv6.UhKhm3qDn = true;
        int i4 = this.wZgCypW.lfEweIeJ;
        while (true) {
            wd8jH wd8jh = (wd8jH) this.rhcemTaC.poll();
            if (wd8jh == null) {
                break;
            }
            boolean Ads_z = r2;
            Object obj = r1;
            rj2oTU(wd8jh, wd8jh.ADIKda == this.qKXwb9 ? true : Ads_z);
            r2 = Ads_z;
            r1 = obj;
        }
        NypfFTf();
        Set keySet = this.rDKpR1.keySet();
        keySet.getClass();
        for (String str : BVWVeKmIb.ChGta(keySet)) {
            str.getClass();
            UhKhm3qDn(str);
        }
        Set keySet2 = this.JDp16.efpUr.f6rOkeW.keySet();
        keySet2.getClass();
        for (String str2 : BVWVeKmIb.ChGta(keySet2)) {
            GLRender_JSgGb7 jSgGb7 = this.JDp16;
            jSgGb7.getClass();
            str2.getClass();
            v02Ru v02ru = (v02Ru) jSgGb7.efpUr.f6rOkeW(str2);
            if (v02ru != null) {
                v02ru.f6rOkeW.ezDzCv6();
                if (v02ru.ezDzCv6 && (i2 = v02ru.whjgU) != 0) {
                    jSgGb7.l844Z.whjgU(1, new int[]{i2});
                }
            }
        }
        Set keySet3 = this.JDp16.wG8XtF.keySet();
        keySet3.getClass();
        for (String str3 : BVWVeKmIb.ChGta(keySet3)) {
            str3.getClass();
            this.JDp16.x54gS(str3);
        }
        Set keySet4 = this.rGxYDgGQl.AAWjF6fH.keySet();
        keySet4.getClass();
        for (String str4 : BVWVeKmIb.ChGta(keySet4)) {
            str4.getClass();
            vnhhF08tq(str4);
        }
        HashMap hashMap = (HashMap) this.O6GpiiET.yzolvGg;
        Collection values = hashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            int i5 = ((bCrQ6rI8) it.next()).ul9uLJUM;
            if (i5 != 0) {
                GLES20.glDeleteTextures(1, new int[]{i5}, r2);
            }
        }
        hashMap.clear();
        this.wZgCypW.ADIKda();
        this.JDp16.O6GpiiET();
        this.JDp16.PnSrZ3uQZ();
        GLRender_GX4rmNf gX4rmNf = this.VqSO4Lt;
        int i6 = gX4rmNf.yzolvGg;
        if (i6 != 0) {
            gX4rmNf.whjgU(1, new int[]{i6});
            this.VqSO4Lt.yzolvGg = r2;
        }
        GLRender_GX4rmNf gX4rmNf2 = this.VqSO4Lt;
        int i7 = gX4rmNf2.rj2oTU;
        if (i7 != 0) {
            gX4rmNf2.whjgU(1, new int[]{i7});
            this.VqSO4Lt.rj2oTU = r2;
        }
        int Ads_i8 = this.wZgCypW.IlzY9q;
        if (Ads_i8 != 0) {
            this.VqSO4Lt.whjgU(1, new int[]{Ads_i8});
            this.wZgCypW.IlzY9q = r2;
        }
        int UI_i9 = this.ezDzCv6.NrZbcH;
        if (UI_i9 != 0) {
            this.VqSO4Lt.whjgU(1, new int[]{UI_i9});
            this.ezDzCv6.NrZbcH = r2;
        }
        this.qLct9R1Ik.qLct9R1Ik.ezDzCv6();
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        int i10 = xuhrwx0hg.YjE2wtb2;
        if (i10 != 0) {
            this.VqSO4Lt.whjgU(3, new int[]{i10, xuhrwx0hg.wDcZsq, xuhrwx0hg.JDp16});
            xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
            xuhrwx0hg2.YjE2wtb2 = r2;
            xuhrwx0hg2.wDcZsq = r2;
            xuhrwx0hg2.JDp16 = r2;
        }
        nxY6Wnl(true);
        this.qLct9R1Ik.HyZdy();
        GLRender_lntaN lntan = this.qLct9R1Ik;
        HashMap hashMap2 = lntan.kYyJL6z;
        if (!hashMap2.isEmpty()) {
            int size = hashMap2.size();
            Collection values2 = hashMap2.values();
            values2.getClass();
            Collection collection = values2;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((CjpEe) it2.next()).f6rOkeW));
            }
            lntan.l844Z.whjgU(size, BVWVeKmIb.VlVBNV4cW(arrayList));
            hashMap2.clear();
        }
        GLRender_lntaN lntan2 = this.qLct9R1Ik;
        HashMap hashMap3 = lntan2.u7AVZt5;
        if (!hashMap3.isEmpty()) {
            int size2 = hashMap3.size();
            Collection values3 = hashMap3.values();
            values3.getClass();
            Collection collection2 = values3;
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(collection2, 10));
            Iterator it3 = collection2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Integer.valueOf(((cK7rb51) it3.next()).f6rOkeW));
            }
            lntan2.l844Z.whjgU(size2, BVWVeKmIb.VlVBNV4cW(arrayList2));
            hashMap3.clear();
        }
        this.rj2oTU.ETXmI();
        this.rj2oTU.yzolvGg();
        this.rj2oTU.QVd7WzeM.clear();
        this.rj2oTU.LyrUgTu();
        int i11 = this.rj2oTU.VqSO4Lt;
        if (i11 != 0) {
            this.QVd7WzeM.getClass();
            GLES20.glDeleteFramebuffers(1, new int[]{i11}, r2);
            this.rj2oTU.VqSO4Lt = r2;
        }
        this.qLct9R1Ik.DeqBrqJkz();
        int i12 = this.ezDzCv6.wG8XtF;
        if (i12 != 0) {
            this.QVd7WzeM.getClass();
            GLES20.glDeleteFramebuffers(1, new int[]{i12}, r2);
            this.ezDzCv6.wG8XtF = r2;
        }
        GLRender_J9W19SVh j9W19SVh = this.JDp16.rj2oTU;
        if (j9W19SVh != null) {
            j9W19SVh.UgSSdblux();
            int i13 = j9W19SVh.pCMOplmOO;
            if (i13 != 0) {
                GLES20.glDeleteFramebuffers(1, new int[]{i13}, r2);
                j9W19SVh.pCMOplmOO = r2;
            }
            GLRender_rvaodXcE rvaodxce = j9W19SVh.l844Z;
            if (rvaodxce != null) {
                GLES20.glDeleteProgram(rvaodxce.f6rOkeW);
            }
            GLRender_rvaodXcE rvaodxce2 = j9W19SVh.UgSSdblux;
            if (rvaodxce2 != null) {
                GLES20.glDeleteProgram(rvaodxce2.f6rOkeW);
            }
            j9W19SVh.l844Z = r1;
            j9W19SVh.UgSSdblux = r1;
        }
        this.JDp16.rj2oTU = r1;
        igY21M igy21m = this.LyrUgTu;
        ((ExecutorService) igy21m.AAWjF6fH.AAWjF6fH).shutdownNow();
        igy21m.whjgU.clear();
        igy21m.HFMOOd6dn.clear();
        Collection<GLRender_MQETX> values4 = this.K9OlLG.pCMOplmOO.values();
        values4.getClass();
        for (GLRender_MQETX mqetx : values4) {
            if (mqetx != null) {
                GLRender_eiF65DCY eif65dcy2 = this.QVd7WzeM;
                int i14 = mqetx.f6rOkeW;
                eif65dcy2.getClass();
                GLES20.glDeleteProgram(i14);
            }
        }
        this.K9OlLG.pCMOplmOO.clear();
        this.K9OlLG.ADIKda.clear();
        Collection<prCs5> values5 = this.K9OlLG.QVd7WzeM.values();
        values5.getClass();
        for (prCs5 prcs5 : values5) {
            GLRender_eiF65DCY eif65dcy3 = this.QVd7WzeM;
            prcs5.getClass();
            eif65dcy3.getClass();
            FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
            GLES20.glDeleteProgram(prcs5.f6rOkeW);
            GLES20.glDeleteShader(prcs5.whjgU);
            GLES20.glDeleteShader(prcs5.ezDzCv6);
        }
        this.K9OlLG.QVd7WzeM.clear();
        this.K9OlLG.ETXmI.clear();
        this.K9OlLG.yzolvGg.clear();
        GLRender_DoSOwRon doSOwRon2 = this.K9OlLG.K9OlLG;
        if (doSOwRon2 != null) {
            GLRender_eiF65DCY eif65dcy4 = this.QVd7WzeM;
            int i15 = doSOwRon2.f6rOkeW;
            eif65dcy4.getClass();
            GLES20.glDeleteProgram(i15);
        }
        gRCyGQy grcygqy = this.K9OlLG;
        grcygqy.K9OlLG = r1;
        grcygqy.VqSO4Lt.clear();
        GLRender_V420hsL1o v420hsL1o = this.qLct9R1Ik.YjE2wtb2;
        if (v420hsL1o != null) {
            GLRender_eiF65DCY eif65dcy5 = v420hsL1o.f6rOkeW;
            int i16 = v420hsL1o.ezDzCv6;
            if (i16 != 0) {
                eif65dcy5.getClass();
                GLES20.glDeleteProgram(i16);
            }
            int i17 = v420hsL1o.l844Z;
            if (i17 != 0) {
                eif65dcy5.getClass();
                GLES20.glDeleteBuffers(1, new int[]{i17}, r2);
            }
            v420hsL1o.ezDzCv6 = r2;
            v420hsL1o.l844Z = r2;
            v420hsL1o.HFMOOd6dn.clear();
            v420hsL1o.ul9uLJUM = r2;
        }
        GLRender_lntaN lntan3 = this.qLct9R1Ik;
        lntan3.YjE2wtb2 = r1;
        Collection values6 = lntan3.wDcZsq.values();
        values6.getClass();
        Iterator it4 = values6.iterator();
        while (it4.hasNext()) {
            ((XsWV7) it4.next()).release();
        }
        this.qLct9R1Ik.wDcZsq.clear();
        GLRender_lntaN lntan4 = this.qLct9R1Ik;
        GLRender_JUQkkHuCG jUQkkHuCG = lntan4.JDp16;
        if (jUQkkHuCG != null) {
            jUQkkHuCG.l844Z();
            int i18 = jUQkkHuCG.AAWjF6fH;
            if (i18 != 0) {
                GLES20.glDeleteProgram(i18);
            }
            jUQkkHuCG.AAWjF6fH = r2;
            jUQkkHuCG.LyrUgTu = r2;
            jUQkkHuCG.ADIKda = r1;
        }
        lntan4.JDp16 = r1;
        GLRender_RzDZM rzDZM = this.qLct9R1Ik.j8bBm6Bc;
        if (rzDZM != null) {
            int i19 = rzDZM.ezDzCv6;
            if (i19 != 0) {
                GLES20.glDeleteProgram(i19);
            }
            int i20 = rzDZM.l844Z;
            if (i20 != 0) {
                GLES20.glDeleteBuffers(1, new int[]{i20}, r2);
            }
            rzDZM.ezDzCv6 = r2;
            rzDZM.l844Z = r2;
            rzDZM.ul9uLJUM = r2;
        }
        GLRender_lntaN lntan5 = this.qLct9R1Ik;
        lntan5.j8bBm6Bc = r1;
        UI_gvdXcGa4 gvdxcga4 = lntan5.Nz1TwXGk;
        ((LinkedHashMap) gvdxcga4.ul9uLJUM).clear();
        ((HashSet) gvdxcga4.l844Z).clear();
        gvdxcga4.whjgU = Integer.MIN_VALUE;
        this.qLct9R1Ik.rDKpR1.clear();
        this.qLct9R1Ik.lfEweIeJ = Integer.MIN_VALUE;
        GLRender_sjskmuBh sjskmubh2 = this.lfEweIeJ;
        if (sjskmubh2 != null) {
            GLRender_eiF65DCY eif65dcy6 = sjskmubh2.f6rOkeW;
            sjskmubh2.LjzdkTaiR();
            int[] iArr = sjskmubh2.u7AVZt5;
            sjskmubh2.HFMOOd6dn(Arrays.copyOf(iArr, iArr.length));
            vgE25n5N.OR3ZV9Ue(r2, sjskmubh2.u7AVZt5);
            int DataModel_i21 = sjskmubh2.LjzdkTaiR;
            if (DataModel_i21 != 0) {
                eif65dcy6.getClass();
                GLES20.glDeleteFramebuffers(1, new int[]{DataModel_i21}, r2);
                sjskmubh2.LjzdkTaiR = r2;
            }
            for (GLRender_lbda5 lbda5Var : oq9Xze3p.w1oFEcp8(sjskmubh2.ul9uLJUM, sjskmubh2.l844Z, sjskmubh2.UgSSdblux, sjskmubh2.HFMOOd6dn, sjskmubh2.pCMOplmOO, sjskmubh2.ADIKda, sjskmubh2.AAWjF6fH, sjskmubh2.QVd7WzeM, sjskmubh2.ETXmI, sjskmubh2.yzolvGg, sjskmubh2.LyrUgTu, sjskmubh2.wZgCypW, sjskmubh2.K9OlLG, sjskmubh2.VqSO4Lt, sjskmubh2.qLct9R1Ik, sjskmubh2.rj2oTU, sjskmubh2.rGxYDgGQl, sjskmubh2.O6GpiiET)) {
                if (lbda5Var != null) {
                    int i22 = lbda5Var.f6rOkeW;
                    eif65dcy6.getClass();
                    GLES20.glDeleteProgram(i22);
                }
            }
            sjskmubh = null;
            sjskmubh2.ul9uLJUM = null;
            sjskmubh2.l844Z = null;
            sjskmubh2.UgSSdblux = null;
            sjskmubh2.HFMOOd6dn = null;
            sjskmubh2.pCMOplmOO = null;
            sjskmubh2.ADIKda = null;
            sjskmubh2.AAWjF6fH = null;
            sjskmubh2.QVd7WzeM = null;
            sjskmubh2.ETXmI = null;
            sjskmubh2.yzolvGg = null;
            sjskmubh2.LyrUgTu = null;
            sjskmubh2.wZgCypW = null;
            sjskmubh2.K9OlLG = null;
            sjskmubh2.VqSO4Lt = null;
            sjskmubh2.qLct9R1Ik = null;
            sjskmubh2.rj2oTU = null;
            sjskmubh2.rGxYDgGQl = null;
            sjskmubh2.O6GpiiET = null;
            i = 0;
            sjskmubh2.ezDzCv6 = false;
        } else {
            int i23 = r2;
            sjskmubh = r1;
            i = i23;
        }
        this.lfEweIeJ = sjskmubh;
        int i24 = this.ezDzCv6.hRCPsn;
        if (i24 != 0) {
            this.QVd7WzeM.getClass();
            GLES20.glDeleteFramebuffers(1, new int[]{i24}, i);
            this.ezDzCv6.hRCPsn = i;
        }
        this.kYyJL6z.quitSafely();
        this.nccOKIk2y.quitSafely();
        this.wG8XtF.quitSafely();
    }

    public final void EdgpIq(String str, HashMap hashMap) {
        Object qTFpCLH;
        wd8jH wd8jh = (wd8jH) hashMap.remove(str);
        if (wd8jh == null) {
            return;
        }
        boolean Ads_z = this.ezDzCv6.UhKhm3qDn;
        MediaCodec_KRZW7r8 kRZW7r8 = wd8jh.ul9uLJUM;
        int i = 26;
        if (Ads_z) {
            try {
                if (!kRZW7r8.u7AVZt5) {
                    kRZW7r8.u7AVZt5 = true;
                    kRZW7r8.ETXmI.post(new Graphics_gSRIzyH7(kRZW7r8, i, (Object) null));
                    kRZW7r8.QVd7WzeM.quitSafely();
                }
            } catch (Throwable unused) {
            }
            rj2oTU(wd8jh, true);
            return;
        }
        try {
            b70gUx b70gux = new b70gUx(this, 12, wd8jh);
            if (!kRZW7r8.u7AVZt5) {
                kRZW7r8.u7AVZt5 = true;
                kRZW7r8.ETXmI.post(new Graphics_gSRIzyH7(kRZW7r8, i, b70gux));
                kRZW7r8.QVd7WzeM.quitSafely();
            }
            qTFpCLH = RHta768t.f6rOkeW;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            rj2oTU(wd8jh, true);
        }
    }

    public final DataModel_ghIqyIBc HyZdy() {
        int i;
        GLRender_Yh9SB1 yh9SB1 = this.wZgCypW;
        xuhRWx0Hg xuhrwx0hg = yh9SB1.whjgU;
        GLRender_iAknp iaknp = yh9SB1.f6rOkeW;
        int i2 = xuhrwx0hg.NrZbcH;
        int i3 = xuhrwx0hg.DVehOvVpO;
        int i4 = xuhrwx0hg.KGq6Kc274;
        if (i2 == 0 || (i = xuhrwx0hg.hRCPsn) == 0 || i3 <= 0 || i4 <= 0) {
            return null;
        }
        GLRender_iAknp.ul9uLJUM(iaknp, i);
        GLRender_iAknp.wZgCypW(iaknp, i2);
        int i5 = i3 * i4 * 4;
        ByteBuffer w1oFEcp8 = EffectDef_vg0.w1oFEcp8(i5);
        iaknp.getClass();
        GLES20.glReadPixels(0, 0, i3, i4, 6408, 5121, w1oFEcp8);
        GLRender_iAknp.ul9uLJUM(iaknp, 0);
        byte[] bArr = new byte[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i6] = w1oFEcp8.get(i6);
        }
        return new DataModel_ghIqyIBc(bArr, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    public final long IexGxNR(int i, long j) {
        int i2 = this.ezDzCv6.ABtCvv ? this.ezDzCv6.f6rOkeW.ezDzCv6 : this.wZgCypW.rDKpR1;
        if (i2 < 1) {
            i2 = 1;
        }
        return (long) Math.floor((((Math.round((j * i2) / 1000.0d) + i) * 1000.0d) / (i2 >= 1 ? i2 : 1)) + 0.5d);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataModel_yluye IlzY9q(FLGIkr fLGIkr) {
        float f;
        int i;
        int i2;
        int bZnQgG;
        int max;
        ezUq655 ul9uLJUM;
        nyPG7 nypg7 = fLGIkr.ADIKda;
        Float f2 = null;
        if (nypg7 != null) {
            if (!nypg7.whjgU() || nypg7.UgSSdblux != qcxform.CROP) {
                nypg7 = null;
            }
            if (nypg7 != null && (ul9uLJUM = nypg7.ul9uLJUM()) != null) {
                f = ul9uLJUM.l844Z;
                i = fLGIkr.ezDzCv6;
                i2 = fLGIkr.ul9uLJUM;
                bZnQgG = bZnQgG();
                float[] fArr = EffectDef_r20.AAWjF6fH;
                if (f > 1.0f) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= 4) {
                            break;
                        }
                        float f3 = fArr[i3];
                        if (f3 >= f - 0.001f) {
                            f2 = Float.valueOf(f3);
                            break;
                        }
                        i3++;
                    }
                    bZnQgG = (int) (bZnQgG * (f2 != null ? f2.floatValue() : vgE25n5N.hnbcH(fArr)));
                }
                if (i < 1) {
                    i = 1;
                }
                if (i2 < 1) {
                    i2 = 1;
                }
                max = Math.max(i, i2);
                if (max > bZnQgG) {
                    return new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(i2));
                }
                float f4 = bZnQgG / max;
                int i4 = (int) (i * f4);
                if (i4 < 2) {
                    i4 = 2;
                }
                int i5 = (int) (i2 * f4);
                return new DataModel_yluye(Integer.valueOf(i4), Integer.valueOf(i5 >= 2 ? i5 : 2));
            }
        }
        f = 1.0f;
        i = fLGIkr.ezDzCv6;
        i2 = fLGIkr.ul9uLJUM;
        bZnQgG = bZnQgG();
        float[] fArr2 = EffectDef_r20.AAWjF6fH;
        if (f > 1.0f) {
        }
        if (i < 1) {
        }
        if (i2 < 1) {
        }
        max = Math.max(i, i2);
        if (max > bZnQgG) {
        }
    }

    public final DPBdyMu JDp16(wrznDVW wrzndvw, PoseTrack_gUo9vfan guo9vfan, m9fuUr m9fuur, ixiNe ixine, long j) {
        Float f;
        float f2 = this.ezDzCv6.f6rOkeW.whjgU;
        float[] wZgCypW = DepthMeshTextureRenderer.wZgCypW(this.ezDzCv6.f6rOkeW.f6rOkeW, f2, ixine, 8);
        qZUxm6b qzuxm6b = this.ezDzCv6.l844Z;
        if (qzuxm6b != null) {
            wZgCypW = qzuxm6b.whjgU(wZgCypW);
        }
        guo9vfan.getClass();
        wrzndvw.getClass();
        long j2 = wrzndvw.pCMOplmOO;
        R7ZJN QVd7WzeM = EffectDef_lr.QVd7WzeM(guo9vfan);
        if (QVd7WzeM != null) {
            HsZSY hsZSY = guo9vfan.qLct9R1Ik;
            Float f3 = hsZSY.l844Z;
            float f4 = QVd7WzeM.ezDzCv6;
            f = Float.valueOf(f3 != null ? EffectDef_lr.rDKpR1(hsZSY, f3.floatValue() / 1000.0f, f4) : EffectDef_lr.rDKpR1(hsZSY, ((Math.max(0L, j - j2) / 1000.0f) * hsZSY.whjgU) + hsZSY.ul9uLJUM, f4));
        } else {
            f = null;
        }
        iBO9FsVB j8bBm6Bc = j8bBm6Bc(wrzndvw, guo9vfan, j);
        m9fuur.getClass();
        ixine.getClass();
        float[] HyZdy = EffectDef_vg0.HyZdy(m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(wZgCypW, HyZdy);
        JPznM1 CaRhJh1 = EffectDef_a21.CaRhJh1(HyZdy, ixine, f2, guo9vfan.ETXmI, null);
        boolean Ads_z = m9fuur.ezDzCv6 * m9fuur.ul9uLJUM < TimelineKeyframeEngine.ezDzCv6;
        Float f5 = f;
        DPBdyMu dPBdyMu = new DPBdyMu(guo9vfan, BeCsUfuE, CaRhJh1, Ads_z, f5, j8bBm6Bc);
        cGMDuv8 QsFrG = QsFrG(wrzndvw, guo9vfan, j);
        return QsFrG == null ? dPBdyMu : new DPBdyMu(guo9vfan, BeCsUfuE, JPznM1.f6rOkeW(CaRhJh1, null, null, EffectDef_wMIEmhTEE.Jtx7w0m(QsFrG, EffectDef_wMIEmhTEE.jdqpC(ixine, f2)), TimelineKeyframeEngine.ezDzCv6, null, null, 59), Ads_z, f5, j8bBm6Bc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0265, code lost:
    
        if (r1.nATouEU(r44, r45, r46, r48) > 250) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x040e, code lost:
    
        r1 = MediaCodec_r42;
        r0 = r45;
        r2 = r8;
        r28 = r11;
        r7 = r48;
        r11 = r5;
        r5 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0420, code lost:
    
        if (qLct9R1Ik(r1, r2, r3, r22, r5, UI_r6) == false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0422, code lost:
    
        r1 = r2.ul9uLJUM;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x042a, code lost:
    
        if (r1.qLct9R1Ik.get() != null) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x042e, code lost:
    
        if (r1.rj2oTU == false) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0437, code lost:
    
        r1 = MediaCodec_r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0439, code lost:
    
        r3 = qLct9R1Ik(r1, r2, r3, r22, r5, UI_r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x043d, code lost:
    
        r5 = r22;
        r4 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0430, code lost:
    
        r1 = MediaCodec_r42;
        r36 = r5;
        r5 = r22;
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0445, code lost:
    
        r30 = android.os.SystemClock.uptimeMillis();
        r12 = r3;
        r2 = r4.ul9uLJUM.kYyJL6z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0450, code lost:
    
        if (r2 == r24) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0452, code lost:
    
        r24 = r2;
        r26 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0458, code lost:
    
        if (r2 != r28) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x045a, code lost:
    
        r2 = 5000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x045c, code lost:
    
        r39 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0466, code lost:
    
        if (r4.ul9uLJUM.nccOKIk2y != false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x046c, code lost:
    
        if ((r30 - r26) > r39) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0474, code lost:
    
        if ((r30 - r32) > 15000) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0476, code lost:
    
        r2 = r1.ezDzCv6.ABtCvv;
        r3 = r1.wZgCypW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x047c, code lost:
    
        if (r2 == false) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0480, code lost:
    
        if (r3.w1oFEcp8 != null) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0483, code lost:
    
        r2 = r3.JDp16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0485, code lost:
    
        if (r2 == null) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0492, code lost:
    
        if (((java.lang.Boolean) r2.f6rOkeW()).booleanValue() != true) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0495, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x045f, code lost:
    
        r2 = 1500;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x049f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0543, code lost:
    
        r4.ul9uLJUM.f6rOkeW();
        r10.getClass();
        r4.K9OlLG = r10;
        r4.qLct9R1Ik = r11;
        r2 = r1.wZgCypW;
        r2.lfEweIeJ++;
        r2.j8bBm6Bc += UI_r6.ADIKda;
        r1.wZgCypW.Nz1TwXGk = (android.os.SystemClock.uptimeMillis() - r32) + r2.Nz1TwXGk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x056d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x04a2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x04a3, code lost:
    
        r1 = MediaCodec_r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0442, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x04a6, code lost:
    
        r1 = MediaCodec_r42;
        r5 = r22;
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0441, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x052e A[LOOP:3: B:97:0x01c5->B:114:0x052e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x057a A[EDGE_INSN: B:115:0x057a->B:116:0x057a BREAK  A[LOOP:3: B:97:0x01c5->B:114:0x052e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0391 A[LOOP:8: B:171:0x038f->B:172:0x0391, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0380  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Je7HgT(wd8jH wd8jh, wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2) {
        boolean Ads_z;
        GLRender_sjskmuBh sjskmubh;
        GLRender_qcMlACWN qcmlacwn;
        long j3;
        dQ28VL dq28vl;
        ohuv88Ti ohuv88ti;
        long j4;
        GLRender_sjskmuBh sjskmubh2;
        FLGIkr fLGIkr2;
        long j5;
        int i;
        wd8jH wd8jh2;
        long[] jArr;
        GLRender_qcMlACWN qcmlacwn2;
        long j6;
        FLGIkr fLGIkr3;
        long j7;
        int i2;
        GLRender_sjskmuBh sjskmubh3;
        GLRender_qcMlACWN qcmlacwn3;
        wrznDVW wrzndvw2;
        int i3;
        GLRender_sjskmuBh sjskmubh4;
        int i4;
        long j8;
        int i5;
        long[] jArr2;
        long[] eV98xC0;
        boolean z2;
        boolean z3;
        int i6;
        long j9;
        long[] jArr3;
        int i7;
        long longValue;
        long j10;
        int Ads_i8;
        int UI_i9;
        wd8jH wd8jh3 = wd8jh;
        if (!this.ezDzCv6.ABtCvv ? !(!this.wZgCypW.wG8XtF || this.wZgCypW.rDKpR1 <= 0) : !(!this.ezDzCv6.s58UT5AXy || !this.NypfFTf)) {
            GLRender_sjskmuBh sjskmubh5 = this.lfEweIeJ;
            if (sjskmubh5 != null && !wd8jh3.ul9uLJUM.nccOKIk2y) {
                ohuv88Ti ohuv88ti2 = wd8jh3.v1apS;
                boolean Ads_z4 = this.ezDzCv6.rGxYDgGQl(wrzndvw, fLGIkr, IexGxNR(1, j)) < j2;
                if (ohuv88ti2 != null || Ads_z4) {
                    MediaCodec_khwFzL khwfzl = wd8jh3.LjzdkTaiR;
                    if (khwfzl == null) {
                        if (!wd8jh3.kYyJL6z) {
                            wd8jh3.kYyJL6z = true;
                            Trace.beginSection("kf:ringIndex");
                            try {
                                khwfzl = PoseTrack_fr1.AAWjF6fH(wd8jh3.pCMOplmOO);
                                if (khwfzl != null) {
                                    wd8jh3.LjzdkTaiR = khwfzl;
                                }
                            } finally {
                                Trace.endSection();
                            }
                        }
                    }
                    long LyrUgTu = khwfzl.LyrUgTu(j2);
                    if (LyrUgTu >= 0) {
                        int i10 = 0;
                        boolean z5 = fLGIkr.AAWjF6fH != pbcfT.NONE;
                        if (z5) {
                            long rj2oTU = khwfzl.rj2oTU(LyrUgTu);
                            Ads_z = z5;
                            sjskmubh = sjskmubh5;
                            long nATouEU = nATouEU(wrzndvw, fLGIkr, j, j2);
                            qcmlacwn = this;
                            dQ28VL dq28vl2 = E3Wlt.f6rOkeW;
                            if (LyrUgTu >= 0 && rj2oTU >= 0 && rj2oTU < LyrUgTu && j2 < LyrUgTu && j2 > rj2oTU) {
                                float f = LyrUgTu - rj2oTU;
                                if (nATouEU * 1.1f < f) {
                                    dq28vl2 = new MTNPpkg(EffectDef_p54LN8d.j8bBm6Bc((j2 - rj2oTU) / f, TimelineKeyframeEngine.ezDzCv6, 1.0f), rj2oTU, LyrUgTu);
                                    j3 = LyrUgTu;
                                    dq28vl = dq28vl2;
                                }
                            }
                            j3 = LyrUgTu;
                            dq28vl = dq28vl2;
                        } else {
                            qcmlacwn = this;
                            Ads_z = z5;
                            sjskmubh = sjskmubh5;
                            j3 = LyrUgTu;
                            dq28vl = E3Wlt.f6rOkeW;
                        }
                        boolean z6 = dq28vl instanceof MTNPpkg;
                        MTNPpkg mTNPpkg = z6 ? (MTNPpkg) dq28vl : null;
                        long[] jArr4 = mTNPpkg != null ? new long[]{mTNPpkg.f6rOkeW, mTNPpkg.whjgU} : new long[]{j3};
                        if (ohuv88ti2 == null) {
                            Collection values = qcmlacwn.rDKpR1.values();
                            values.getClass();
                            Collection collection = values;
                            if (collection.isEmpty()) {
                                Ads_i8 = 0;
                            } else {
                                Iterator it = collection.iterator();
                                Ads_i8 = 0;
                                while (it.hasNext()) {
                                    if (((wd8jH) it.next()).v1apS != null && (Ads_i8 = Ads_i8 + 1) < 0) {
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
                                Iterator it2 = collection2.iterator();
                                UI_i9 = 0;
                                while (it2.hasNext()) {
                                    if (((wd8jH) it2.next()).v1apS != null && (UI_i9 = UI_i9 + 1) < 0) {
                                        oq9Xze3p.VIhQS3();
                                        throw null;
                                    }
                                }
                            }
                            int i11 = Ads_i8 + UI_i9;
                            int i12 = wd8jh3.l844Z;
                            int i13 = wd8jh3.UgSSdblux;
                            long j11 = i12 * i13 * 4;
                            ohuv88Ti ohuv88ti3 = new ohuv88Ti(wd8jh3.l844Z, i13, j11 <= 0 ? 2 : (int) EffectDef_p54LN8d.BeCsUfuE((qcmlacwn.yzolvGg.l844Z() / (i11 + 1)) / j11, 2L, 32L));
                            wd8jh3.v1apS = ohuv88ti3;
                            ohuv88ti2 = ohuv88ti3;
                        }
                        int length = jArr4.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                ohuv88ti = ohuv88ti2;
                                j4 = j3;
                                sjskmubh2 = sjskmubh;
                                fLGIkr2 = fLGIkr;
                                break;
                            }
                            if (ohuv88ti2.f6rOkeW(jArr4[i14])) {
                                i14++;
                                qcmlacwn = qcmlacwn;
                                wd8jh3 = wd8jh3;
                                ohuv88ti2 = ohuv88ti2;
                                jArr4 = jArr4;
                                j3 = j3;
                                i10 = 0;
                            } else if (Ads_z4) {
                                if (wd8jh3.u7AVZt5 == j2) {
                                    return i10;
                                }
                                int i15 = i10;
                                int i16 = 2;
                                while (i15 < i16) {
                                    ArrayList arrayList = new ArrayList();
                                    int length2 = jArr4.length;
                                    int i17 = i10;
                                    while (i17 < length2) {
                                        ArrayList arrayList2 = arrayList;
                                        long j12 = jArr4[i17];
                                        if (!ohuv88ti2.f6rOkeW(j12)) {
                                            arrayList2.add(Long.valueOf(j12));
                                        }
                                        i17++;
                                        arrayList = arrayList2;
                                    }
                                    Long l = (Long) BVWVeKmIb.DVehOvVpO(arrayList);
                                    if (l == null) {
                                        break;
                                    }
                                    long longValue2 = l.longValue();
                                    GLRender_sjskmuBh sjskmubh6 = qcmlacwn.lfEweIeJ;
                                    if (sjskmubh6 == null) {
                                        ohuv88ti = ohuv88ti2;
                                        wd8jh2 = wd8jh3;
                                        j4 = j3;
                                        sjskmubh2 = sjskmubh;
                                        i4 = i15;
                                        i7 = i10;
                                        i2 = 2;
                                        fLGIkr2 = fLGIkr;
                                        jArr = jArr4;
                                        qcmlacwn2 = qcmlacwn;
                                    } else {
                                        long uptimeMillis = SystemClock.uptimeMillis();
                                        int length3 = jArr4.length;
                                        for (int i18 = i10; i18 < length3; i18++) {
                                            ohuv88ti2.ul9uLJUM(jArr4[i18]);
                                        }
                                        int length4 = jArr4.length;
                                        int i19 = i10;
                                        int i20 = i19;
                                        while (i19 < length4) {
                                            GLRender_sjskmuBh sjskmubh7 = sjskmubh6;
                                            int DataModel_i21 = length4;
                                            long j13 = jArr4[i19];
                                            if (j13 != longValue2 && ohuv88ti2.f6rOkeW(j13)) {
                                                i20++;
                                            }
                                            i19++;
                                            sjskmubh6 = sjskmubh7;
                                            length4 = DataModel_i21;
                                        }
                                        GLRender_sjskmuBh sjskmubh8 = sjskmubh6;
                                        int i22 = ohuv88ti2.ezDzCv6 - i20;
                                        int i23 = i22 < 1 ? 1 : i22;
                                        if (Ads_z) {
                                            fLGIkr3 = fLGIkr;
                                            j7 = j;
                                            j4 = j3;
                                            i2 = 2;
                                            jArr = jArr4;
                                            sjskmubh3 = sjskmubh8;
                                            qcmlacwn3 = qcmlacwn;
                                            wrzndvw2 = wrzndvw;
                                        } else {
                                            if (wd8jh3.qLct9R1Ik) {
                                                j4 = j3;
                                                i2 = 2;
                                                jArr = jArr4;
                                                sjskmubh3 = sjskmubh8;
                                                qcmlacwn3 = qcmlacwn;
                                                wrzndvw2 = wrzndvw;
                                                fLGIkr3 = fLGIkr;
                                                j7 = j;
                                            } else {
                                                fLGIkr3 = fLGIkr;
                                                j7 = j;
                                                j4 = j3;
                                                i2 = 2;
                                                jArr = jArr4;
                                                sjskmubh3 = sjskmubh8;
                                                qcmlacwn3 = qcmlacwn;
                                                wrzndvw2 = wrzndvw;
                                            }
                                            i3 = i10;
                                            if (longValue2 >= 0) {
                                                sjskmubh4 = sjskmubh3;
                                                sjskmubh2 = sjskmubh;
                                                i4 = i15;
                                                j8 = longValue2;
                                                i5 = i10;
                                            } else if (i23 <= 0) {
                                                sjskmubh4 = sjskmubh3;
                                                sjskmubh2 = sjskmubh;
                                                i4 = i15;
                                                i5 = i10;
                                                j8 = longValue2;
                                            } else {
                                                long[] jArr5 = (long[]) khwfzl.QVd7WzeM;
                                                long j14 = longValue2 + 1;
                                                int i24 = i3;
                                                int length5 = jArr5.length;
                                                int i25 = i10;
                                                while (i25 < length5) {
                                                    int i26 = (i25 + length5) >>> 1;
                                                    if (jArr5[i26] < j14) {
                                                        i25 = i26 + 1;
                                                    } else {
                                                        length5 = i26;
                                                    }
                                                }
                                                int i27 = i25 - 1;
                                                if (i27 >= 0) {
                                                    longValue = jArr5[i27];
                                                } else {
                                                    long[] jArr6 = (long[]) khwfzl.AAWjF6fH;
                                                    Long valueOf = jArr6.length == 0 ? null : Long.valueOf(jArr6[i10]);
                                                    longValue = valueOf != null ? valueOf.longValue() : -1L;
                                                }
                                                long j15 = longValue;
                                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                EffectDef_naDfNLY.v1apS(j15, longValue2, linkedHashSet, i23, longValue2);
                                                if (i24 != 0) {
                                                    long rj2oTU2 = khwfzl.rj2oTU(longValue2);
                                                    j10 = longValue2;
                                                    EffectDef_naDfNLY.v1apS(j15, j10, linkedHashSet, i23, rj2oTU2);
                                                } else {
                                                    j10 = longValue2;
                                                }
                                                int i28 = i23;
                                                int i29 = i28 * 12;
                                                sjskmubh4 = sjskmubh3;
                                                if (i29 > 600) {
                                                    i29 = 600;
                                                }
                                                if (1 <= i29) {
                                                    long j16 = j2;
                                                    sjskmubh2 = sjskmubh;
                                                    int i30 = 1;
                                                    while (true) {
                                                        i4 = i15;
                                                        if (linkedHashSet.size() >= i28) {
                                                            break;
                                                        }
                                                        long IexGxNR = qcmlacwn3.IexGxNR(i30, j7);
                                                        boolean z7 = qcmlacwn3.ezDzCv6.ABtCvv;
                                                        xuhRWx0Hg xuhrwx0hg = qcmlacwn3.ezDzCv6;
                                                        long j17 = z7 ? xuhrwx0hg.oi1me3gJ : xuhrwx0hg.Kw4VCW3;
                                                        Long valueOf2 = (IexGxNR > j17 || !wrzndvw2.K9OlLG(IexGxNR, j17)) ? null : Long.valueOf(qcmlacwn3.ezDzCv6.rGxYDgGQl(wrzndvw2, fLGIkr3, IexGxNR));
                                                        if (valueOf2 == null) {
                                                            break;
                                                        }
                                                        long longValue3 = valueOf2.longValue();
                                                        if (longValue3 > j16) {
                                                            break;
                                                        }
                                                        long LyrUgTu2 = khwfzl.LyrUgTu(longValue3);
                                                        if (LyrUgTu2 < j15) {
                                                            break;
                                                        }
                                                        int i31 = i28;
                                                        EffectDef_naDfNLY.v1apS(j15, j10, linkedHashSet, i31, LyrUgTu2);
                                                        if (i24 != 0) {
                                                            EffectDef_naDfNLY.v1apS(j15, j10, linkedHashSet, i31, khwfzl.rj2oTU(LyrUgTu2));
                                                        }
                                                        j8 = j10;
                                                        if (i30 == i29) {
                                                            break;
                                                        }
                                                        i30++;
                                                        j10 = j8;
                                                        i28 = i31;
                                                        i15 = i4;
                                                        j16 = longValue3;
                                                        j7 = j;
                                                    }
                                                } else {
                                                    sjskmubh2 = sjskmubh;
                                                    i4 = i15;
                                                }
                                                j8 = j10;
                                                jArr2 = BVWVeKmIb.eV98xC0(linkedHashSet);
                                                vgE25n5N.ZcicS(jArr2);
                                                for (long j18 : jArr2) {
                                                    ohuv88ti2.ul9uLJUM(j18);
                                                }
                                                ArrayList arrayList3 = new ArrayList();
                                                for (long j19 : jArr2) {
                                                    if (!ohuv88ti2.f6rOkeW(j19)) {
                                                        arrayList3.add(Long.valueOf(j19));
                                                    }
                                                }
                                                eV98xC0 = BVWVeKmIb.eV98xC0(arrayList3);
                                                if (eV98xC0.length == 0) {
                                                    qcmlacwn2 = this;
                                                    ohuv88ti = ohuv88ti2;
                                                    wd8jh2 = wd8jh3;
                                                    i7 = 1;
                                                    fLGIkr2 = fLGIkr;
                                                } else {
                                                    pbcfT pbcft = wd8jh3.K9OlLG;
                                                    boolean z8 = wd8jh3.qLct9R1Ik;
                                                    pbcfT pbcft2 = pbcfT.NONE;
                                                    pbcft2.getClass();
                                                    wd8jh3.K9OlLG = pbcft2;
                                                    wd8jh3.qLct9R1Ik = false;
                                                    DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                                                    try {
                                                        MediaCodec_KRZW7r8 kRZW7r8 = wd8jh3.ul9uLJUM;
                                                        if (!kRZW7r8.u7AVZt5 && !kRZW7r8.nccOKIk2y && eV98xC0.length != 0) {
                                                            kRZW7r8.qLct9R1Ik.set(new mhKpKc(j8, eV98xC0));
                                                            kRZW7r8.VqSO4Lt = j8;
                                                            kRZW7r8.QVd7WzeM();
                                                        }
                                                        long j20 = wd8jh3.ul9uLJUM.kYyJL6z;
                                                        long DataModel_j21 = j20;
                                                        long j22 = uptimeMillis;
                                                        while (true) {
                                                            synchronized (wd8jh3.QVd7WzeM) {
                                                                try {
                                                                    ohuv88Ti ohuv88ti4 = ohuv88ti2;
                                                                    boolean z9 = z8;
                                                                    try {
                                                                        wd8jh3.QVd7WzeM.wait(5L);
                                                                        try {
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            qcmlacwn2 = this;
                                                                            z2 = z9;
                                                                            wd8jh2 = wd8jh3;
                                                                        }
                                                                    } catch (InterruptedException unused) {
                                                                        z3 = z9;
                                                                        ohuv88ti = ohuv88ti4;
                                                                        qcmlacwn2 = this;
                                                                        fLGIkr2 = fLGIkr;
                                                                        wd8jh2 = wd8jh3;
                                                                        j6 = j2;
                                                                        wd8jh2.ul9uLJUM.f6rOkeW();
                                                                        pbcft.getClass();
                                                                        wd8jh2.K9OlLG = pbcft;
                                                                        wd8jh2.qLct9R1Ik = z3;
                                                                        GLRender_Yh9SB1 yh9SB1 = qcmlacwn2.wZgCypW;
                                                                        yh9SB1.lfEweIeJ++;
                                                                        yh9SB1.j8bBm6Bc += xfipftt.ADIKda;
                                                                        qcmlacwn2.wZgCypW.Nz1TwXGk = (SystemClock.uptimeMillis() - uptimeMillis) + yh9SB1.Nz1TwXGk;
                                                                        i6 = 0;
                                                                        if (i6 == 0) {
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        z2 = z9;
                                                                        qcmlacwn2 = this;
                                                                        wd8jh2 = wd8jh3;
                                                                    }
                                                                } catch (InterruptedException unused2) {
                                                                    ohuv88ti = ohuv88ti2;
                                                                    z3 = z8;
                                                                    wd8jh2 = wd8jh3;
                                                                    qcmlacwn2 = this;
                                                                    fLGIkr2 = fLGIkr;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    z2 = z8;
                                                                    wd8jh2 = wd8jh3;
                                                                    qcmlacwn2 = this;
                                                                }
                                                            }
                                                            throw th;
                                                            wd8jh3 = wd8jh2;
                                                            ohuv88ti2 = ohuv88ti;
                                                            z8 = z2;
                                                            eV98xC0 = jArr3;
                                                            j20 = j9;
                                                        }
                                                        int i32 = 0;
                                                        if (i32 == 0) {
                                                            wd8jh2.ul9uLJUM.f6rOkeW();
                                                        }
                                                        pbcft.getClass();
                                                        wd8jh2.K9OlLG = pbcft;
                                                        wd8jh2.qLct9R1Ik = z2;
                                                        GLRender_Yh9SB1 yh9SB12 = qcmlacwn2.wZgCypW;
                                                        yh9SB12.lfEweIeJ++;
                                                        yh9SB12.j8bBm6Bc += xfipftt.ADIKda;
                                                        qcmlacwn2.wZgCypW.Nz1TwXGk = (SystemClock.uptimeMillis() - uptimeMillis) + yh9SB12.Nz1TwXGk;
                                                        i6 = i32;
                                                        if (i6 == 0) {
                                                            break;
                                                        }
                                                        i15 = i4 + 1;
                                                        qcmlacwn = qcmlacwn2;
                                                        wd8jh3 = wd8jh2;
                                                        ohuv88ti2 = ohuv88ti;
                                                        jArr4 = jArr;
                                                        i16 = i2;
                                                        j3 = j4;
                                                        sjskmubh = sjskmubh2;
                                                        i10 = 0;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        z2 = z8;
                                                        wd8jh2 = wd8jh3;
                                                        qcmlacwn2 = this;
                                                    }
                                                }
                                            }
                                            jArr2 = new long[i5];
                                            while (r5 < r4) {
                                            }
                                            ArrayList arrayList32 = new ArrayList();
                                            while (r4 < r2) {
                                            }
                                            eV98xC0 = BVWVeKmIb.eV98xC0(arrayList32);
                                            if (eV98xC0.length == 0) {
                                            }
                                        }
                                        i3 = 1;
                                        if (longValue2 >= 0) {
                                        }
                                        jArr2 = new long[i5];
                                        while (r5 < r4) {
                                        }
                                        ArrayList arrayList322 = new ArrayList();
                                        while (r4 < r2) {
                                        }
                                        eV98xC0 = BVWVeKmIb.eV98xC0(arrayList322);
                                        if (eV98xC0.length == 0) {
                                        }
                                    }
                                    j6 = j2;
                                    i6 = i7;
                                    if (i6 == 0) {
                                    }
                                }
                                ohuv88ti = ohuv88ti2;
                                wd8jh2 = wd8jh3;
                                j4 = j3;
                                sjskmubh2 = sjskmubh;
                                fLGIkr2 = fLGIkr;
                                jArr = jArr4;
                                qcmlacwn2 = qcmlacwn;
                                j6 = j2;
                                for (long j23 : jArr) {
                                    if (!ohuv88ti.f6rOkeW(j23)) {
                                        wd8jh2.u7AVZt5 = j6;
                                        qcmlacwn2.wZgCypW.IexGxNR++;
                                        return 0;
                                    }
                                }
                            }
                        }
                        if (z6) {
                            MTNPpkg mTNPpkg2 = (MTNPpkg) dq28vl;
                            long j24 = mTNPpkg2.f6rOkeW;
                            long j25 = mTNPpkg2.whjgU;
                            float f2 = mTNPpkg2.ezDzCv6;
                            pbcfT pbcft3 = fLGIkr2.AAWjF6fH;
                            pbcft3.getClass();
                            int ezDzCv6 = ohuv88ti.ezDzCv6(j24);
                            int ezDzCv62 = ohuv88ti.ezDzCv6(j25);
                            if (ezDzCv6 == 0 || ezDzCv62 == 0) {
                                j5 = j4;
                                i = 0;
                            } else {
                                Uj9Bsd uj9Bsd = ohuv88ti.pCMOplmOO;
                                if (uj9Bsd == null) {
                                    uj9Bsd = new Uj9Bsd(ohuv88ti.f6rOkeW, ohuv88ti.whjgU);
                                    ohuv88ti.pCMOplmOO = uj9Bsd;
                                }
                                j5 = j4;
                                i = sjskmubh2.kYyJL6z(uj9Bsd, ezDzCv6, j24, ezDzCv62, j25, f2, pbcft3, 768);
                            }
                            if (i != 0) {
                                return i;
                            }
                        } else {
                            j5 = j4;
                        }
                        return ohuv88ti.ezDzCv6(j5);
                    }
                }
            }
        }
        return 0;
    }

    public final jled6n LjzdkTaiR(jled6n jled6nVar, MmdAG0h6 mmdAG0h6, Map map) {
        Uyu850x6 uyu850x6;
        ixiNe ixine = mmdAG0h6.ul9uLJUM;
        float[] fArr = {ixine.f6rOkeW, ixine.whjgU, ((this.ezDzCv6.f6rOkeW.whjgU / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)))) - mmdAG0h6.ul9uLJUM.ezDzCv6};
        f1nT5 f1nt5 = new f1nT5(3, mmdAG0h6, this, map);
        jled6nVar.getClass();
        cXT2gRp cxt2grp = jled6nVar.f6rOkeW;
        List<R0EH4gGPy> list = jled6nVar.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (R0EH4gGPy r0EH4gGPy : list) {
            String str = r0EH4gGPy.ezDzCv6;
            if (str != null && (uyu850x6 = (Uyu850x6) f1nt5.invoke(str)) != null) {
                float[] fArr2 = uyu850x6.pCMOplmOO;
                mrI7fr mri7fr = new mrI7fr(fArr2[0], fArr2[1], fArr2[2], uyu850x6.ADIKda);
                boolean Ads_z = r0EH4gGPy.f6rOkeW.f6rOkeW(cxt2grp.ezDzCv6) >= TimelineKeyframeEngine.ezDzCv6;
                boolean z2 = mri7fr.f6rOkeW(fArr) >= TimelineKeyframeEngine.ezDzCv6;
                boolean z3 = r0EH4gGPy.whjgU;
                if (Ads_z != z2) {
                    z3 = !z3;
                }
                r0EH4gGPy = new R0EH4gGPy(mri7fr, z3, r0EH4gGPy.ezDzCv6);
            }
            arrayList.add(r0EH4gGPy);
        }
        return new jled6n(cxt2grp, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [DataModel_yluye] */
    /* JADX WARN: Type inference failed for: r13v6, types: [DataModel_yluye] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [z47OdpLL4] */
    /* JADX WARN: Type inference failed for: r15v6, types: [z47OdpLL4] */
    public final void LyrUgTu(wrznDVW wrzndvw, S3jQSesO s3jQSesO, List list, List list2, Map map, Map map2, long j, float f, qZUxm6b qzuxm6b, boolean Ads_z) {
        qZUxm6b qzuxm6b2;
        xuhRWx0Hg xuhrwx0hg;
        int i;
        char c;
        int wZgCypW;
        char c2;
        int[] iArr;
        int[] iArr2;
        ixiNe ixine;
        ?? r13;
        ?? r15;
        int i2;
        int i3;
        char c3;
        ?? r12 = 1;
        r12 = 1;
        r12 = 1;
        int[] iArr3 = new int[1];
        this.ETXmI.getClass();
        GLRender_JSgGb7 jSgGb7 = null;
        GLES20.glGetIntegerv(36006, iArr3, 0);
        int[] iArr4 = new int[4];
        this.ETXmI.getClass();
        GLES20.glGetIntegerv(2978, iArr4, 0);
        this.ETXmI.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        this.ETXmI.getClass();
        try {
            GLRender_JSgGb7 jSgGb72 = this.JDp16;
            xuhRWx0Hg xuhrwx0hg2 = jSgGb72.ezDzCv6;
            qZUxm6b qzuxm6b3 = xuhrwx0hg2.l844Z;
            xuhrwx0hg2.l844Z = qzuxm6b;
            try {
                try {
                    if (Ads_z) {
                        try {
                            xuhrwx0hg = this.ezDzCv6;
                            int i4 = xuhrwx0hg.UgSSdblux;
                            i = i4 < 1 ? 1 : i4;
                        } catch (Throwable th) {
                            th = th;
                            qzuxm6b2 = qzuxm6b3;
                            jSgGb7 = jSgGb72;
                            qzuxm6b3 = qzuxm6b2;
                            jSgGb7.ezDzCv6.l844Z = qzuxm6b3;
                            throw th;
                        }
                        try {
                            int i5 = xuhrwx0hg.HFMOOd6dn;
                            qzuxm6b2 = qzuxm6b3;
                            c = 0;
                            jSgGb7 = jSgGb72;
                            wZgCypW = wZgCypW(wrzndvw, s3jQSesO, list, list2, map, map2, j, i, i5 < 1 ? 1 : i5);
                            c2 = 1;
                            iArr = iArr3;
                            iArr2 = iArr4;
                            iArr3 = iArr3;
                            iArr4 = iArr4;
                        } catch (Throwable th2) {
                            th = th2;
                            jSgGb7 = jSgGb72;
                            jSgGb7.ezDzCv6.l844Z = qzuxm6b3;
                            throw th;
                        }
                    } else {
                        qzuxm6b2 = qzuxm6b3;
                        c = 0;
                        jSgGb7 = jSgGb72;
                        ixiNe ixine2 = xuhrwx0hg2.whjgU;
                        DataModel_yluye yluyeVar = xuhrwx0hg2.rGxYDgGQl;
                        xuhRWx0Hg xuhrwx0hg3 = jSgGb7.ezDzCv6;
                        z47OdpLL4 z47odpll4 = xuhrwx0hg3.WfEYtijf;
                        xuhrwx0hg3.qLct9R1Ik(ixiNe.ADIKda);
                        jSgGb7.ezDzCv6.rGxYDgGQl = null;
                        xuhRWx0Hg xuhrwx0hg4 = jSgGb7.ezDzCv6;
                        xuhrwx0hg4.WfEYtijf = null;
                        xuhrwx0hg4.w1oFEcp8++;
                        try {
                            xuhRWx0Hg xuhrwx0hg5 = this.ezDzCv6;
                            int i6 = xuhrwx0hg5.UgSSdblux;
                            i2 = i6 < 1 ? 1 : i6;
                            int i7 = xuhrwx0hg5.HFMOOd6dn;
                            if (i7 < 1) {
                                i3 = 1;
                                c3 = 1;
                            } else {
                                i3 = i7;
                                c3 = 1;
                            }
                            iArr = iArr3;
                            iArr2 = iArr4;
                            ixine = ixine2;
                            r13 = yluyeVar;
                            r15 = z47odpll4;
                        } catch (Throwable th3) {
                            th = th3;
                            ixine = ixine2;
                            r13 = yluyeVar;
                            r15 = z47odpll4;
                        }
                        try {
                            wZgCypW = wZgCypW(wrzndvw, s3jQSesO, list, list2, map, map2, j, i2, i3);
                            try {
                                xuhRWx0Hg xuhrwx0hg6 = jSgGb7.ezDzCv6;
                                xuhrwx0hg6.w1oFEcp8--;
                                jSgGb7.ubMtR(ixine);
                                jSgGb7.ezDzCv6.rGxYDgGQl = r13;
                                jSgGb7.ezDzCv6.WfEYtijf = r15;
                                r12 = ixine;
                                iArr3 = r13;
                                jSgGb7 = jSgGb7;
                                iArr4 = r15;
                                c2 = c3;
                            } catch (Throwable th4) {
                                th = th4;
                                qzuxm6b3 = qzuxm6b2;
                                jSgGb7.ezDzCv6.l844Z = qzuxm6b3;
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            qzuxm6b3 = qzuxm6b2;
                            try {
                                xuhRWx0Hg xuhrwx0hg7 = jSgGb7.ezDzCv6;
                                xuhrwx0hg7.w1oFEcp8--;
                                jSgGb7.ubMtR(ixine);
                                jSgGb7.ezDzCv6.rGxYDgGQl = r13;
                                jSgGb7.ezDzCv6.WfEYtijf = r15;
                                throw th;
                            } catch (Throwable th6) {
                                th = th6;
                                jSgGb7.ezDzCv6.l844Z = qzuxm6b3;
                                throw th;
                            }
                        }
                    }
                    jSgGb7.ezDzCv6.l844Z = qzuxm6b2;
                    GLRender_iAknp.ul9uLJUM(this.ETXmI, iArr[c]);
                    GLRender_iAknp iaknp = this.ETXmI;
                    int Ads_i8 = iArr2[c];
                    int UI_i9 = iArr2[c2];
                    int i10 = iArr2[2];
                    int i11 = iArr2[3];
                    iaknp.getClass();
                    GLES20.glViewport(Ads_i8, UI_i9, i10, i11);
                    if (glIsEnabled) {
                        this.ETXmI.getClass();
                        GLES20.glEnable(3089);
                    }
                    this.ETXmI.getClass();
                    if (wZgCypW != 0) {
                        ezDzCv6(EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f), wZgCypW);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    GLRender_iAknp.ul9uLJUM(this.ETXmI, iArr3[0]);
                    GLRender_iAknp iaknp2 = this.ETXmI;
                    int i12 = iArr4[0];
                    int i13 = iArr4[1];
                    int i14 = iArr4[2];
                    int i15 = iArr4[3];
                    iaknp2.getClass();
                    GLES20.glViewport(i12, i13, i14, i15);
                    if (glIsEnabled) {
                        this.ETXmI.getClass();
                        GLES20.glEnable(3089);
                    }
                    this.ETXmI.getClass();
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public final void NypfFTf() {
        HashMap hashMap = this.j8bBm6Bc;
        if (hashMap.isEmpty()) {
            return;
        }
        Set keySet = hashMap.keySet();
        keySet.getClass();
        for (String str : BVWVeKmIb.ChGta(keySet)) {
            str.getClass();
            EdgpIq(str, hashMap);
        }
        this.wZgCypW.vMWSEP5G = Long.MIN_VALUE;
    }

    public final PoseTrack_gUo9vfan Nz1TwXGk(wrznDVW wrzndvw, PoseTrack_gUo9vfan guo9vfan) {
        Float f;
        PoseTrack_gUo9vfan guo9vfan2;
        PoseTrack_gUo9vfan guo9vfan3;
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        if (bNCXrIt != null) {
            lfMxK lfEweIeJ = lfEweIeJ(wrzndvw, xuhrwx0hg.Je7HgT);
            PoseTrack_gUo9vfan guo9vfan4 = (lfEweIeJ == null || (guo9vfan3 = lfEweIeJ.f6rOkeW) == null) ? guo9vfan : guo9vfan3;
            iBO9FsVB j8bBm6Bc = j8bBm6Bc(wrzndvw, guo9vfan4, xuhrwx0hg.Je7HgT);
            return j8bBm6Bc != null ? PoseTrack_gUo9vfan.f6rOkeW(guo9vfan4, j8bBm6Bc.whjgU, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217719) : guo9vfan4;
        }
        lfMxK lfEweIeJ2 = lfEweIeJ(wrzndvw, xuhrwx0hg.Je7HgT);
        PoseTrack_gUo9vfan guo9vfan5 = (lfEweIeJ2 == null || (guo9vfan2 = lfEweIeJ2.f6rOkeW) == null) ? guo9vfan : guo9vfan2;
        GLRender_q04aYW rDKpR1 = rDKpR1();
        long j = xuhrwx0hg.Je7HgT;
        wrzndvw.getClass();
        long j2 = wrzndvw.pCMOplmOO;
        R7ZJN QVd7WzeM = EffectDef_lr.QVd7WzeM(guo9vfan5);
        x2H0KUDb1 x2h0kudb1 = null;
        if (QVd7WzeM != null) {
            HsZSY hsZSY = guo9vfan5.qLct9R1Ik;
            Float f2 = hsZSY.l844Z;
            float f3 = QVd7WzeM.ezDzCv6;
            f = Float.valueOf(f2 != null ? EffectDef_lr.rDKpR1(hsZSY, f2.floatValue() / 1000.0f, f3) : EffectDef_lr.rDKpR1(hsZSY, ((Math.max(0L, j - j2) / 1000.0f) * hsZSY.whjgU) + hsZSY.ul9uLJUM, f3));
        } else {
            f = null;
        }
        PoseTrack_gUo9vfan rj2oTU = EffectDef_P7QN3tBz.rj2oTU(guo9vfan5, f);
        if ((EffectDef_P7QN3tBz.DeqBrqJkz(rj2oTU) || (EffectDef_kpF3wsvz.efpUr(rj2oTU.ezDzCv6, "glb") && !rj2oTU.LjzdkTaiR.isEmpty())) && ((VJErO4) rDKpR1.JYycKj.getValue()).f6rOkeW == e1tzrtY.ADIKda) {
            NUDm3ByB nUDm3ByB = rDKpR1.VqSO4Lt;
            PoseTrack_WS0kg rDKpR12 = rDKpR1.rDKpR1(rj2oTU);
            LinkedHashMap linkedHashMap = nUDm3ByB.f6rOkeW;
            Object remove = linkedHashMap.remove(rDKpR12);
            if (remove != null) {
                linkedHashMap.put(rDKpR12, remove);
            } else {
                remove = null;
            }
            uIPuN uipun = (uIPuN) remove;
            if (uipun != null && uipun.ETXmI != null && !uipun.QVd7WzeM) {
                GLRender_q04aYW.BeCsUfuE(uipun, EffectDef_P7QN3tBz.nxY6Wnl(rj2oTU, f), QZ1oqTZB.AAWjF6fH(guo9vfan5));
                x2h0kudb1 = GLRender_q04aYW.JDp16(uipun, guo9vfan5);
            }
        }
        x2H0KUDb1 x2h0kudb12 = x2h0kudb1;
        return x2h0kudb12 == null ? guo9vfan5 : PoseTrack_gUo9vfan.f6rOkeW(guo9vfan5, x2h0kudb12, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217719);
    }

    public final dQ28VL O6GpiiET(wd8jH wd8jh, wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2) {
        if (fLGIkr.AAWjF6fH != pbcfT.NONE) {
            long j3 = wd8jh.yzolvGg;
            if (j3 >= 0) {
                long pCMOplmOO = wd8jh.ul9uLJUM.pCMOplmOO(j3);
                long nATouEU = nATouEU(wrzndvw, fLGIkr, j, j2);
                if (j3 >= 0 && pCMOplmOO >= 0 && pCMOplmOO < j3 && j2 < j3 && j2 > pCMOplmOO) {
                    float f = j3 - pCMOplmOO;
                    if (nATouEU * 1.1f < f) {
                        return new MTNPpkg(EffectDef_p54LN8d.j8bBm6Bc((j2 - pCMOplmOO) / f, TimelineKeyframeEngine.ezDzCv6, 1.0f), pCMOplmOO, j3);
                    }
                }
            }
        }
        return E3Wlt.f6rOkeW;
    }

    public final void OR3ZV9Ue(GLRender_Ua1erJ78 ua1erJ78) {
        float f;
        int i = ua1erJ78.AAWjF6fH;
        gRCyGQy grcygqy = this.K9OlLG;
        GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
        if (this.VIhQS3) {
            return;
        }
        DataModel_yluye yluyeVar = this.A05T2PMh;
        int i2 = 1;
        if (yluyeVar == null) {
            int i3 = 0;
            try {
                i3 = eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", ugHPD.f6rOkeW);
                DataModel_yluye yluyeVar2 = new DataModel_yluye(new GLRender_DoSOwRon(grcygqy, i3), new GLRender_DoSOwRon(grcygqy, eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", ugHPD.whjgU)));
                this.A05T2PMh = yluyeVar2;
                yluyeVar = yluyeVar2;
            } catch (RuntimeException e) {
                if (i3 != 0) {
                    eif65dcy.getClass();
                    GLES20.glDeleteProgram(i3);
                }
                this.VIhQS3 = true;
                y5Wb1RRUB("spill", "spill program: " + e.getMessage());
                return;
            }
        }
        PquFic3D kYyJL6z = kYyJL6z();
        try {
            int i4 = ua1erJ78.QVd7WzeM;
            GLRender_Ua1erJ78 f6rOkeW = kYyJL6z.f6rOkeW(i, i4);
            this.ETXmI.getClass();
            boolean glIsEnabled = GLES20.glIsEnabled(3042);
            try {
                GLES20.glDisable(3042);
                String str = ugHPD.f6rOkeW;
                if (i4 >= 1) {
                    i2 = i4;
                }
                f = i2 * 0.12f;
            } catch (Throwable th) {
                th = th;
            }
            try {
                JYycKj(this, f, (GLRender_DoSOwRon) yluyeVar.ADIKda, ua1erJ78, f6rOkeW, 1.0f / i, TimelineKeyframeEngine.ezDzCv6);
                f6rOkeW = f6rOkeW;
                JYycKj(this, f, (GLRender_DoSOwRon) yluyeVar.AAWjF6fH, f6rOkeW, ua1erJ78, TimelineKeyframeEngine.ezDzCv6, 1.0f / i4);
                if (glIsEnabled) {
                    GLES20.glEnable(3042);
                }
                kYyJL6z.pCMOplmOO(f6rOkeW);
            } catch (Throwable th2) {
                th = th2;
                f6rOkeW = f6rOkeW;
                Throwable th3 = th;
                if (glIsEnabled) {
                    GLES20.glEnable(3042);
                }
                kYyJL6z.pCMOplmOO(f6rOkeW);
                throw th3;
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void QVd7WzeM(final wrznDVW wrzndvw, final jled6n jled6nVar, final float[] fArr, final long j, final long j2, final List list, final Map map, final Map map2, final Map map3, final Map map4, final int i) {
        kcU0z kcu0z;
        String str = wrzndvw.f6rOkeW;
        List list2 = (List) map4.get(str);
        if (list2 == null) {
            list2 = iSrlW8ZYG.ADIKda;
        }
        final List appendLayerStyleEffects = LayerStyleManager.appendLayerStyleEffects(wrzndvw, list2, j2);
        DSuqhX dSuqhX = (DSuqhX) map3.get(str);
        if (dSuqhX == null) {
            dSuqhX = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
        }
        final Map rinpGNjq6 = P70L5.rinpGNjq6(map3, new DataModel_yluye(str, DSuqhX.f6rOkeW(dSuqhX, 2)));
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        kcU0z kcu0z2 = xuhrwx0hg.j8bBm6Bc;
        xuhRWx0Hg xuhrwx0hg2 = xuhrwx0hg;
        xuhrwx0hg2.j8bBm6Bc = new kcU0z(j, wrzndvw.pCMOplmOO, wrzndvw.ezDzCv6(j2), wrzndvw.f6rOkeW, null, null, null, i, new HZG6iE9() { // from class: G3JSI0Qu
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r12v3 */
            /* JADX WARN: Type inference failed for: r12v4 */
            /* JADX WARN: Type inference failed for: r15v0, types: [xuhRWx0Hg] */
            /* JADX WARN: Type inference failed for: r1v12 */
            /* JADX WARN: Type inference failed for: r1v13, types: [ixiNe] */
            /* JADX WARN: Type inference failed for: r1v14, types: [long] */
            @Override // defpackage.HZG6iE9
            public final Object invoke(Object obj, Object obj2) {
                wrznDVW wrzndvw2;
                long j3;
                ?? r1;
                long j4;
                long longValue = ((Long) obj).longValue();
                int intValue = ((Integer) obj2).intValue();
                GLRender_qcMlACWN qcmlacwn = GLRender_qcMlACWN.this;
                long j5 = j2;
                wrznDVW wrzndvw3 = wrzndvw;
                List list3 = list;
                Map map5 = map;
                Map map6 = map2;
                MmdAG0h6 u7AVZt5 = qcmlacwn.u7AVZt5(longValue, j5, wrzndvw3, list3, map5, map6, map3, map4);
                ?? r15 = qcmlacwn.ezDzCv6;
                String str2 = wrzndvw3.f6rOkeW;
                Iterator it = u7AVZt5.f6rOkeW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        wrzndvw2 = 0;
                        break;
                    }
                    wrzndvw2 = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) wrzndvw2).f6rOkeW, str2)) {
                        break;
                    }
                }
                wrznDVW wrzndvw4 = wrzndvw2;
                if (wrzndvw4 != null) {
                    wrzndvw3 = wrzndvw4;
                }
                Map map7 = u7AVZt5.ezDzCv6;
                Iterable iterable = (List) map7.get(str2);
                if (iterable == null) {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                Map rinpGNjq62 = P70L5.rinpGNjq6(map7, new DataModel_yluye(str2, BVWVeKmIb.tDwmhV29(iterable, i + intValue)));
                ixiNe ixine = u7AVZt5.ul9uLJUM;
                jled6n jled6nVar2 = jled6nVar;
                float[] fArr2 = fArr;
                Map map8 = rinpGNjq6;
                if (ixine == null || ixine.equals(r15.whjgU)) {
                    long j6 = r15.Je7HgT;
                    r15.Je7HgT = longValue;
                    try {
                    } catch (Throwable th) {
                        th = th;
                        j3 = j6;
                    }
                    try {
                        qcmlacwn.ADIKda(wrzndvw3, jled6nVar2, fArr2, longValue, j5, u7AVZt5.f6rOkeW, u7AVZt5.whjgU, map6, map8, rinpGNjq62);
                        r15.Je7HgT = j6;
                    } catch (Throwable th2) {
                        th = th2;
                        j3 = j6;
                        r15.Je7HgT = j3;
                        throw th;
                    }
                } else {
                    ixiNe ixine2 = r15.whjgU;
                    r15.whjgU = ixine;
                    try {
                        r1 = r15.Je7HgT;
                        r15.Je7HgT = longValue;
                    } catch (Throwable th3) {
                        th = th3;
                        r1 = ixine2;
                    }
                    try {
                        try {
                        } catch (Throwable th4) {
                            th = th4;
                            j4 = r1;
                        }
                        try {
                            qcmlacwn.ADIKda(wrzndvw3, jled6nVar2, fArr2, longValue, j5, u7AVZt5.f6rOkeW, u7AVZt5.whjgU, map6, map8, rinpGNjq62);
                            r15.Je7HgT = r1;
                            r15.qLct9R1Ik(ixine2);
                        } catch (Throwable th5) {
                            th = th5;
                            j4 = r1;
                            r15.Je7HgT = j4;
                            throw th;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r15.qLct9R1Ik(r1);
                        throw th;
                    }
                }
                return RHta768t.f6rOkeW;
            }
        }, 96);
        float nccOKIk2y = this.qLct9R1Ik.nccOKIk2y(wrzndvw, j, -1L);
        GLRender_lntaN lntan = this.qLct9R1Ik;
        lntan.yzolvGg = nccOKIk2y;
        long ezDzCv6 = wrzndvw.ezDzCv6(j2) - wrzndvw.pCMOplmOO;
        if (ezDzCv6 < 0) {
            ezDzCv6 = 0;
        }
        lntan.K9OlLG = ezDzCv6 / 1000.0f;
        try {
            try {
                this.JDp16.UhKhm3qDn(BVWVeKmIb.ICM9sxe(appendLayerStyleEffects, i), null, (DSuqhX) map3.get(str), xuhrwx0hg2.ETXmI(wrzndvw, map, fArr), 0, null, null, wrzndvw.AAWjF6fH == null, null, true, this.qLct9R1Ik.udFZ2CUi(wrzndvw, BVWVeKmIb.ICM9sxe(appendLayerStyleEffects, i), map, fArr, list, j, -1L, map4), null, null, this.qLct9R1Ik.ADIKda(wrzndvw, map, appendLayerStyleEffects, list, j, j2, map2, map3, map4), wrzndvw.f6rOkeW, null, new dLG4I() { // from class: FaFE9r8
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        wrznDVW wrzndvw2 = wrzndvw;
                        GLRender_qcMlACWN.this.AAWjF6fH(wrzndvw2, jled6nVar, fArr, j, j2, list, map, map2, rinpGNjq6, P70L5.rinpGNjq6(map4, new DataModel_yluye(wrzndvw2.f6rOkeW, BVWVeKmIb.tDwmhV29(appendLayerStyleEffects, i))));
                        return RHta768t.f6rOkeW;
                    }
                });
                xuhrwx0hg2.j8bBm6Bc = kcu0z2;
            } catch (Throwable th) {
                th = th;
                kcu0z = kcu0z2;
                xuhrwx0hg2 = xuhrwx0hg2;
                xuhrwx0hg2.j8bBm6Bc = kcu0z;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kcu0z = kcu0z2;
        }
    }

    public final cGMDuv8 QsFrG(wrznDVW wrzndvw, PoseTrack_gUo9vfan guo9vfan, long j) {
        RBMrQ CaRhJh1 = CaRhJh1(j, true);
        if (CaRhJh1 == null) {
            return null;
        }
        wrznDVW ul9uLJUM = CaRhJh1.ul9uLJUM(wrzndvw.f6rOkeW);
        if (ul9uLJUM != null) {
            wrzndvw = ul9uLJUM;
        }
        EwNZG9xA j8bBm6Bc = EffectDef_BglaSBzKQ.j8bBm6Bc(wrzndvw, guo9vfan.ETXmI, CaRhJh1);
        String l844Z = CaRhJh1.l844Z(wrzndvw);
        if (j8bBm6Bc.f6rOkeW && j8bBm6Bc.l844Z > 0) {
            this.HFMOOd6dn.add(l844Z);
        }
        return EffectDef_BglaSBzKQ.JDp16(wrzndvw, guo9vfan.ETXmI, CaRhJh1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x007e, code lost:
    
        if (r7.f6rOkeW(r9) == true) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
    
        if (r9 < 0) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long UgSSdblux(wd8jH wd8jh, wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2) {
        long M2b6zB;
        Uj9Bsd uj9Bsd;
        pbcfT pbcft = fLGIkr.AAWjF6fH;
        pbcft.getClass();
        wd8jh.K9OlLG = pbcft;
        pbcfT pbcft2 = fLGIkr.AAWjF6fH;
        pbcfT pbcft3 = pbcfT.NONE;
        if (pbcft2 == pbcft3 && !wd8jh.qLct9R1Ik && (uj9Bsd = wd8jh.VqSO4Lt) != null) {
            GLRender_sjskmuBh sjskmubh = this.lfEweIeJ;
            if (sjskmubh != null) {
                sjskmubh.v1apS(uj9Bsd);
            }
            wd8jh.VqSO4Lt = null;
        }
        if ((pbcft2 == pbcft3 && !wd8jh.qLct9R1Ik) || !rGxYDgGQl()) {
            wd8jh.rj2oTU = Long.MIN_VALUE;
            return j2;
        }
        long j3 = wd8jh.rj2oTU;
        if (j3 != Long.MIN_VALUE) {
            if (j3 == j2) {
                Uj9Bsd uj9Bsd2 = wd8jh.VqSO4Lt;
                if (uj9Bsd2 != null && uj9Bsd2.f6rOkeW(wd8jh.rGxYDgGQl)) {
                    wd8jh.rj2oTU = Long.MIN_VALUE;
                    return j2;
                }
                long j4 = wd8jh.yzolvGg;
                long j5 = wd8jh.rGxYDgGQl;
                if (j4 != j5) {
                    return j5;
                }
                wd8jh.rj2oTU = Long.MIN_VALUE;
                wd8jh.O6GpiiET = j2;
                return j2;
            }
            wd8jh.rj2oTU = Long.MIN_VALUE;
        }
        if (wd8jh.O6GpiiET != j2 && ICM9sxe(wd8jh, j2)) {
            dQ28VL O6GpiiET = O6GpiiET(wd8jh, wrzndvw, fLGIkr, j, j2);
            MTNPpkg mTNPpkg = O6GpiiET instanceof MTNPpkg ? (MTNPpkg) O6GpiiET : null;
            if (mTNPpkg != null) {
                M2b6zB = mTNPpkg.f6rOkeW;
                Uj9Bsd uj9Bsd3 = wd8jh.VqSO4Lt;
                if (uj9Bsd3 != null) {
                }
                wd8jh.rj2oTU = j2;
                wd8jh.rGxYDgGQl = M2b6zB;
                return M2b6zB;
            }
            M2b6zB = M2b6zB(wd8jh);
        }
        return j2;
    }

    public final void UhKhm3qDn(String str) {
        EdgpIq(str, this.rDKpR1);
    }

    public final void VIhQS3(boolean Ads_z, boolean z2) {
        GLRender_Yh9SB1 yh9SB1 = this.wZgCypW;
        yh9SB1.efpUr();
        PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
        PoseTrack_enhMgvW.f6rOkeW();
        gUgBW1mY gugbw1my = HnToppe.ul9uLJUM;
        gugbw1my.DeqBrqJkz();
        try {
            HnToppe.AAWjF6fH(6291456L);
            gugbw1my.A05T2PMh();
            gUgBW1mY gugbw1my2 = U0IYZoP.f6rOkeW;
            gugbw1my2.DeqBrqJkz();
            try {
                U0IYZoP.f6rOkeW(2097152L);
                gugbw1my2.A05T2PMh();
                gUgBW1mY gugbw1my3 = HnToppe.f6rOkeW;
                gugbw1my3.DeqBrqJkz();
                try {
                    HnToppe.ADIKda(4194304L);
                    rji1AGQ3U rji1agq3u = Ads_z ? rji1AGQ3U.ETXmI : z2 ? rji1AGQ3U.AAWjF6fH : rji1AGQ3U.QVd7WzeM;
                    if (rji1agq3u.compareTo(yh9SB1.DeqBrqJkz) > 0) {
                        yh9SB1.DeqBrqJkz = rji1agq3u;
                    }
                    yh9SB1.ezDzCv6.ul9uLJUM();
                } finally {
                    gugbw1my3.A05T2PMh();
                }
            } catch (Throwable th) {
                gugbw1my2.A05T2PMh();
                throw th;
            }
        } catch (Throwable th2) {
            gugbw1my.A05T2PMh();
            throw th2;
        }
    }

    public final wd8jH VqSO4Lt(HashMap hashMap, String str, FLGIkr fLGIkr) {
        String str2;
        if (this.wZgCypW.wG8XtF) {
            str2 = fLGIkr.whjgU;
        } else {
            GLRender_GX4rmNf gX4rmNf = this.VqSO4Lt;
            if (gX4rmNf.QVd7WzeM > 0 && gX4rmNf.ETXmI > 0) {
                File file = VideoFileProbe.f6rOkeW;
                VideoFileProbe.UgSSdblux(bZnQgG(), fLGIkr.whjgU);
            }
            File file2 = VideoFileProbe.f6rOkeW;
            String str3 = fLGIkr.whjgU;
            str3.getClass();
            str2 = (String) VideoFileProbe.whjgU.get(str3);
            if (str2 == null) {
                str2 = fLGIkr.whjgU;
            }
        }
        String str4 = str2;
        boolean Ads_z = this.wZgCypW.wG8XtF && this.DeqBrqJkz.contains(str);
        wd8jH wd8jh = (wd8jH) hashMap.get(str);
        if (wd8jh != null) {
            if (EffectDef_kpF3wsvz.efpUr(wd8jh.HFMOOd6dn, fLGIkr.whjgU) && wd8jh.ul9uLJUM.ul9uLJUM == Ads_z && (wd8jh.pCMOplmOO.equals(str4) || this.ezDzCv6.tGbU5au)) {
                wd8jh.wZgCypW = this.Nz1TwXGk;
                return wd8jh;
            }
            EdgpIq(str, hashMap);
        }
        int VqSO4Lt = EffectDef_uz.VqSO4Lt(this.QVd7WzeM, 36197, 9729, 9729, 33071, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(VqSO4Lt);
        DataModel_yluye IlzY9q = IlzY9q(fLGIkr);
        int intValue = ((Number) IlzY9q.ADIKda).intValue();
        int intValue2 = ((Number) IlzY9q.AAWjF6fH).intValue();
        surfaceTexture.setDefaultBufferSize(intValue, intValue2);
        Surface surface = new Surface(surfaceTexture);
        MediaCodec_KRZW7r8 kRZW7r8 = new MediaCodec_KRZW7r8(str4, surface, this.wZgCypW.YjE2wtb2, Ads_z, this.Jtx7w0m);
        if (Ads_z) {
            this.udFZ2CUi.put(str, Long.valueOf(SystemClock.uptimeMillis()));
        }
        wd8jH wd8jh2 = new wd8jH(VqSO4Lt, surfaceTexture, surface, kRZW7r8, intValue, intValue2, fLGIkr.whjgU, str4, this.qKXwb9);
        wd8jh2.wZgCypW = this.Nz1TwXGk;
        surfaceTexture.setOnFrameAvailableListener(new q6ZrAfs(wd8jh2, 0, this), this.u7AVZt5);
        hashMap.put(str, wd8jh2);
        return wd8jh2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x029d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int WfEYtijf(wd8jH wd8jh, wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2, int i, boolean Ads_z, boolean z2, o4BJX o4bjx) {
        long j3;
        long j4;
        long abs;
        MediaCodec_khwFzL khwfzl;
        dQ28VL dq28vl;
        float f;
        dQ28VL dq28vl2;
        MTNPpkg mTNPpkg;
        long j5;
        long longValue;
        float f2;
        long j6;
        int i2;
        GLRender_sjskmuBh sjskmubh = this.lfEweIeJ;
        if (sjskmubh != null && !z2) {
            pbcfT pbcft = fLGIkr.AAWjF6fH;
            boolean z3 = pbcft != pbcfT.NONE;
            boolean Ads_z4 = pbcft == pbcfT.OPTICAL_FLOW;
            int i3 = (z3 && this.wZgCypW.wG8XtF) ? 768 : z3 ? 448 : this.wZgCypW.wG8XtF ? 512 : 320;
            long nATouEU = nATouEU(wrzndvw, fLGIkr, j, j2);
            if (Ads_z) {
                ohuv88Ti ohuv88ti = wd8jh.v1apS;
                if (ohuv88ti != null && (khwfzl = wd8jh.LjzdkTaiR) != null) {
                    long LyrUgTu = khwfzl.LyrUgTu(j2);
                    if (LyrUgTu >= 0) {
                        if (z3) {
                            long rj2oTU = khwfzl.rj2oTU(LyrUgTu);
                            dQ28VL dq28vl3 = E3Wlt.f6rOkeW;
                            if (LyrUgTu < 0 || rj2oTU < 0 || rj2oTU >= LyrUgTu || j2 >= LyrUgTu || j2 <= rj2oTU) {
                                dq28vl = dq28vl3;
                                f = 1.0f;
                            } else {
                                float f3 = LyrUgTu - rj2oTU;
                                if (nATouEU * 1.1f >= f3) {
                                    dq28vl2 = dq28vl3;
                                    f = 1.0f;
                                    mTNPpkg = !(dq28vl2 instanceof MTNPpkg) ? (MTNPpkg) dq28vl2 : null;
                                } else {
                                    f = 1.0f;
                                    dq28vl = new MTNPpkg(EffectDef_p54LN8d.j8bBm6Bc((j2 - rj2oTU) / f3, TimelineKeyframeEngine.ezDzCv6, 1.0f), rj2oTU, LyrUgTu);
                                }
                            }
                            dq28vl2 = dq28vl;
                            if (!(dq28vl2 instanceof MTNPpkg)) {
                            }
                        } else {
                            mTNPpkg = null;
                            f = 1.0f;
                        }
                        if (mTNPpkg != null) {
                            long j7 = mTNPpkg.f6rOkeW;
                            long j8 = mTNPpkg.whjgU;
                            f2 = mTNPpkg.ezDzCv6;
                            longValue = j7;
                            j6 = j8;
                        } else {
                            int i4 = ohuv88ti.ezDzCv6;
                            long[] jArr = new long[i4];
                            for (int i5 = 0; i5 < i4; i5++) {
                                jArr[i5] = ohuv88ti.ul9uLJUM[i5] != 0 ? ohuv88ti.l844Z[i5] : -1L;
                            }
                            if (LyrUgTu < 0) {
                                j5 = -1;
                            } else {
                                long j9 = Long.MAX_VALUE;
                                long j10 = -1;
                                for (int i6 = 0; i6 < i4; i6++) {
                                    long j11 = jArr[i6];
                                    if (j11 >= 0 && j11 != LyrUgTu) {
                                        long j12 = j11 > LyrUgTu ? j11 - LyrUgTu : LyrUgTu - j11;
                                        if (j12 <= 250 && (j12 < j9 || (j12 == j9 && j11 < j10))) {
                                            j10 = j11;
                                            j9 = j12;
                                        }
                                    }
                                }
                                j5 = j10;
                            }
                            Long valueOf = j5 >= 0 ? Long.valueOf(j5) : null;
                            if (valueOf != null) {
                                longValue = valueOf.longValue();
                                f2 = f;
                                j6 = LyrUgTu;
                            }
                        }
                        float f4 = f2;
                        long abs2 = Math.abs(j6 - longValue);
                        if (abs2 != 0 && abs2 <= 250) {
                            float f5 = (o4bjx.f6rOkeW * nATouEU) / abs2;
                            int ezDzCv6 = ohuv88ti.ezDzCv6(longValue);
                            int ezDzCv62 = ohuv88ti.ezDzCv6(j6);
                            if (ezDzCv6 == 0 || ezDzCv62 == 0) {
                                i2 = 0;
                            } else {
                                Uj9Bsd uj9Bsd = ohuv88ti.pCMOplmOO;
                                if (uj9Bsd == null) {
                                    uj9Bsd = new Uj9Bsd(ohuv88ti.f6rOkeW, ohuv88ti.whjgU);
                                    ohuv88ti.pCMOplmOO = uj9Bsd;
                                }
                                i2 = sjskmubh.VqSO4Lt(uj9Bsd, ezDzCv6, longValue, ezDzCv62, j6, i, f4, f5, o4bjx, i3, Ads_z4);
                            }
                            if (i2 != 0) {
                                return i2;
                            }
                        }
                    }
                }
            } else if (ICM9sxe(wd8jh, j2)) {
                long j13 = wd8jh.yzolvGg;
                if (j13 >= 0) {
                    dQ28VL O6GpiiET = O6GpiiET(wd8jh, wrzndvw, fLGIkr, j, j2);
                    MTNPpkg mTNPpkg2 = O6GpiiET instanceof MTNPpkg ? (MTNPpkg) O6GpiiET : null;
                    if (mTNPpkg2 == null) {
                        Uj9Bsd uj9Bsd2 = wd8jh.VqSO4Lt;
                        if (uj9Bsd2 == null || !uj9Bsd2.f6rOkeW(j13)) {
                            efpUr(wd8jh);
                        }
                        Uj9Bsd uj9Bsd3 = wd8jh.VqSO4Lt;
                        if (uj9Bsd3 != null) {
                            int whjgU = uj9Bsd3.whjgU(j13);
                            int i7 = whjgU < 0 ? 0 : uj9Bsd3.ezDzCv6[whjgU];
                            if (i7 != 0) {
                                int whjgU2 = uj9Bsd3.whjgU(j13);
                                if (whjgU2 >= 0) {
                                    int Ads_i8 = 1 - whjgU2;
                                    if (uj9Bsd3.ezDzCv6[Ads_i8] != 0) {
                                        j3 = uj9Bsd3.ul9uLJUM[Ads_i8];
                                        if (j3 >= 0) {
                                            j4 = j13;
                                            abs = Long.MAX_VALUE;
                                        } else {
                                            j4 = j13;
                                            abs = Math.abs(j3 - j13);
                                        }
                                        if (abs != 0 || abs > 250) {
                                            if (wd8jh.O6GpiiET != j2 && M2b6zB(wd8jh) >= 0) {
                                                this.wZgCypW.jFnKp(wrzndvw, "video source blur pair");
                                                this.wZgCypW.WfEYtijf = true;
                                            }
                                            if (i != 0) {
                                                return i7;
                                            }
                                        } else {
                                            int whjgU3 = uj9Bsd3.whjgU(j3);
                                            int UI_i9 = whjgU3 < 0 ? 0 : uj9Bsd3.ezDzCv6[whjgU3];
                                            int i10 = i7;
                                            if (i != 0) {
                                                i7 = i;
                                            }
                                            int VqSO4Lt = sjskmubh.VqSO4Lt(uj9Bsd3, UI_i9, j3, i10, j4, i7, 1.0f, (o4bjx.f6rOkeW * nATouEU) / abs, o4bjx, i3, Ads_z4);
                                            if (VqSO4Lt != 0) {
                                                return VqSO4Lt;
                                            }
                                        }
                                    }
                                }
                                j3 = -1;
                                if (j3 >= 0) {
                                }
                                if (abs != 0) {
                                }
                                if (wd8jh.O6GpiiET != j2) {
                                    this.wZgCypW.jFnKp(wrzndvw, "video source blur pair");
                                    this.wZgCypW.WfEYtijf = true;
                                }
                                if (i != 0) {
                                }
                            }
                        }
                    } else {
                        if (i == 0) {
                            return 0;
                        }
                        Uj9Bsd uj9Bsd4 = wd8jh.VqSO4Lt;
                        if (uj9Bsd4 != null) {
                            long abs3 = Math.abs(mTNPpkg2.whjgU - mTNPpkg2.f6rOkeW);
                            if (abs3 != 0) {
                                int whjgU4 = uj9Bsd4.whjgU(mTNPpkg2.f6rOkeW);
                                int i11 = whjgU4 < 0 ? 0 : uj9Bsd4.ezDzCv6[whjgU4];
                                long j14 = mTNPpkg2.f6rOkeW;
                                int whjgU5 = uj9Bsd4.whjgU(mTNPpkg2.whjgU);
                                int VqSO4Lt2 = sjskmubh.VqSO4Lt(uj9Bsd4, i11, j14, whjgU5 < 0 ? 0 : uj9Bsd4.ezDzCv6[whjgU5], mTNPpkg2.whjgU, i, mTNPpkg2.ezDzCv6, (o4bjx.f6rOkeW * nATouEU) / abs3, o4bjx, i3, Ads_z4);
                                if (VqSO4Lt2 != 0) {
                                    return VqSO4Lt2;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    public final void YjE2wtb2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i, int i2) {
        int i3;
        int i4;
        int size = arrayList.size();
        Integer valueOf = Integer.valueOf(size);
        HashMap hashMap = this.nRQYckxJL;
        Object obj = hashMap.get(valueOf);
        GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
        if (obj == null) {
            if (2 > size || size >= 5) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return;
            }
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(1, size);
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            Iterator it = rinpGNjq6.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                Iterator it2 = it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                arrayList4.add("uniform sampler2D uColor" + vga4y9fVar.nextInt() + ";");
                it = it2;
            }
            yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, size);
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
            Iterator it3 = rinpGNjq62.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                if (!vga4y9fVar2.QVd7WzeM) {
                    break;
                }
                arrayList5.add("uniform sampler2D uDepth" + vga4y9fVar2.nextInt() + ";");
                it3 = it3;
            }
            String RB9Whqf = BVWVeKmIb.RB9Whqf(BVWVeKmIb.UwABhz(arrayList5, arrayList4), "\n", null, null, null, 62);
            String RB9Whqf2 = BVWVeKmIb.RB9Whqf(EffectDef_p54LN8d.rinpGNjq6(0, size), "\n", null, null, new qvLrDS(18), 30);
            String RB9Whqf3 = BVWVeKmIb.RB9Whqf(size != 2 ? size != 3 ? oq9Xze3p.w1oFEcp8(new DataModel_yluye(0, 1), new DataModel_yluye(2, 3), new DataModel_yluye(0, 2), new DataModel_yluye(1, 3), new DataModel_yluye(1, 2)) : oq9Xze3p.w1oFEcp8(new DataModel_yluye(0, 1), new DataModel_yluye(1, 2), new DataModel_yluye(0, 1)) : Timeline_xc1.LjzdkTaiR(new DataModel_yluye(0, 1)), "\n", null, null, new qvLrDS(19), 30);
            String RB9Whqf4 = BVWVeKmIb.RB9Whqf(EffectDef_p54LN8d.rinpGNjq6(1, size), "\n", null, null, new qvLrDS(20), 30);
            StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("\n            varying vec2 vTex;\n            uniform sampler2D uTexture;\n            uniform float uAlpha;\n            ", RB9Whqf, "\n            uniform vec4 uFallback;    // per member: packed high byte Ads_of its centre depth\n            uniform vec4 uFallbackLow; // per member: packed low byte\n            uniform vec2 uTexel;       // 1 / target size\n            // Lexicographic (high, low, -stack): true when a Net_is nearer than Ads_b.\n            bool nearer(vec3 a, vec3 Ads_b) {\n                if (a.x != Ads_b.x) return a.x < Ads_b.x;\n                if (a.y != Ads_b.y) return a.y < Ads_b.y;\n                return a.Ads_z < Ads_b.Ads_z;\n            }\n            vec2 closer(vec2 best, vec4 t) {\n                if (t.a < 0.5) return best;\n                if (t.r < best.x || (t.r == best.x && t.g < best.y)) return t.UI_rg;\n                return best;\n            }\n            vec2 surface(sampler2D d, vec2 fallback) {\n                vec4 own = texture2D(d, vTex);\n                vec4 e = texture2D(d, vTex + vec2(uTexel.x, 0.0));\n                vec4 w = texture2D(d, vTex - vec2(uTexel.x, 0.0));\n                vec4 s = texture2D(d, vTex + vec2(0.0, uTexel.y));\n                vec4 m = texture2D(d, vTex - vec2(0.0, uTexel.y));\n                if (own.a > 0.5) return own.UI_rg;\n                vec2 best = closer(closer(closer(closer(vec2(2.0), e), w), s), m);\n                return best.x > 1.5 ? fallback : best;\n            }\n            void order(inout vec4 Ads_ca, inout vec3 ka, inout vec4 cb, inout vec3 kb) {\n                if (nearer(kb, ka)) {\n                    vec4 c = Ads_ca; Ads_ca = cb; cb = c;\n                    vec3 k = ka; ka = kb; kb = k;\n                }\n            }\n            void main() {\n            ", RB9Whqf2, "\n            ");
            kYyJL6z.append(RB9Whqf3);
            kYyJL6z.append("\n                vec4 o = c0;\n            ");
            kYyJL6z.append(RB9Whqf4);
            kYyJL6z.append("\n                gl_FragColor = o * uAlpha;\n            }\n        ");
            obj = new GLRender_DoSOwRon(this.K9OlLG, eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\n".concat(ziIvO.nccOKIk2y(kYyJL6z.toString()))));
            hashMap.put(valueOf, obj);
        }
        GLRender_DoSOwRon doSOwRon = (GLRender_DoSOwRon) obj;
        int i5 = doSOwRon.f6rOkeW;
        GLRender_iAknp iaknp = this.ETXmI;
        iaknp.getClass();
        GLES20.glUseProgram(i5);
        List ICM9sxe = BVWVeKmIb.ICM9sxe(arrayList, 1);
        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(ICM9sxe, 10));
        int i6 = 0;
        for (Object obj2 : ICM9sxe) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            arrayList6.add(new DataModel_yluye(lwH0w.pCMOplmOO(i7, "uColor"), Integer.valueOf(((GLRender_Ua1erJ78) obj2).yzolvGg)));
            i6 = i7;
        }
        ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size2 = arrayList2.size();
        int Ads_i8 = 0;
        int UI_i9 = 0;
        while (UI_i9 < size2) {
            Object obj3 = arrayList2.get(UI_i9);
            UI_i9++;
            int i10 = Ads_i8 + 1;
            if (Ads_i8 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            arrayList7.add(new DataModel_yluye(lwH0w.pCMOplmOO(Ads_i8, "uDepth"), Integer.valueOf(((GLRender_Ua1erJ78) obj3).yzolvGg)));
            Ads_i8 = i10;
        }
        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList7, arrayList6);
        int size3 = UwABhz.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size3) {
            Object obj4 = UwABhz.get(i12);
            i12++;
            int i13 = i11 + 1;
            if (i11 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            DataModel_yluye yluyeVar = (DataModel_yluye) obj4;
            String str = (String) yluyeVar.ADIKda;
            int intValue = ((Number) yluyeVar.AAWjF6fH).intValue();
            iaknp.f6rOkeW(i13);
            GLES20.glBindTexture(3553, intValue);
            GLES20.glUniform1i(eif65dcy.l844Z(i5, str), i13);
            i11 = i13;
        }
        eif65dcy.getClass();
        int glGetUniformLocation = GLES20.glGetUniformLocation(i5, "uFallback");
        DataModel_yluye yluyeVar2 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 0);
        float f = TimelineKeyframeEngine.ezDzCv6;
        float floatValue = yluyeVar2 != null ? ((Number) yluyeVar2.ADIKda).floatValue() : 0.0f;
        DataModel_yluye yluyeVar3 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 1);
        float floatValue2 = yluyeVar3 != null ? ((Number) yluyeVar3.ADIKda).floatValue() : 0.0f;
        DataModel_yluye yluyeVar4 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 2);
        float floatValue3 = yluyeVar4 != null ? ((Number) yluyeVar4.ADIKda).floatValue() : 0.0f;
        DataModel_yluye yluyeVar5 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 3);
        float floatValue4 = yluyeVar5 != null ? ((Number) yluyeVar5.ADIKda).floatValue() : 0.0f;
        iaknp.getClass();
        GLES20.glUniform4f(glGetUniformLocation, floatValue, floatValue2, floatValue3, floatValue4);
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(i5, "uFallbackLow");
        DataModel_yluye yluyeVar6 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 0);
        float floatValue5 = yluyeVar6 != null ? ((Number) yluyeVar6.AAWjF6fH).floatValue() : 0.0f;
        DataModel_yluye yluyeVar7 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 1);
        float floatValue6 = yluyeVar7 != null ? ((Number) yluyeVar7.AAWjF6fH).floatValue() : 0.0f;
        DataModel_yluye yluyeVar8 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 2);
        float floatValue7 = yluyeVar8 != null ? ((Number) yluyeVar8.AAWjF6fH).floatValue() : 0.0f;
        DataModel_yluye yluyeVar9 = (DataModel_yluye) BVWVeKmIb.rhcemTaC(arrayList3, 3);
        if (yluyeVar9 != null) {
            f = ((Number) yluyeVar9.AAWjF6fH).floatValue();
        }
        iaknp.getClass();
        GLES20.glUniform4f(glGetUniformLocation2, floatValue5, floatValue6, floatValue7, f);
        GLES20.glUniform2f(GLES20.glGetUniformLocation(i5, "uTexel"), 1.0f / i, 1.0f / i2);
        try {
            HFMOOd6dn(this, doSOwRon, ((GLRender_Ua1erJ78) arrayList.get(0)).yzolvGg, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, this.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.ezDzCv6, 0, 384);
            int size4 = UwABhz.size() - 1;
            if (size4 >= 0) {
                while (true) {
                    int i14 = size4 - 1;
                    iaknp.f6rOkeW(size4 + 1);
                    i4 = 0;
                    GLES20.glBindTexture(3553, 0);
                    if (i14 < 0) {
                        break;
                    } else {
                        size4 = i14;
                    }
                }
            } else {
                i4 = 0;
            }
            iaknp.f6rOkeW(i4);
        } catch (Throwable th) {
            int size5 = UwABhz.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i15 = size5 - 1;
                    iaknp.f6rOkeW(size5 + 1);
                    i3 = 0;
                    GLES20.glBindTexture(3553, 0);
                    if (i15 < 0) {
                        break;
                    } else {
                        size5 = i15;
                    }
                }
            } else {
                i3 = 0;
            }
            iaknp.f6rOkeW(i3);
            throw th;
        }
    }

    public final int bZnQgG() {
        Integer num;
        boolean Ads_z = this.wZgCypW.wG8XtF;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        if (Ads_z) {
            int max = Math.max(xuhrwx0hg.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU);
            if (max < 1) {
                return 1;
            }
            return max;
        }
        int i = xuhrwx0hg.f6rOkeW.f6rOkeW;
        int i2 = this.ezDzCv6.f6rOkeW.whjgU;
        int rj2oTU = this.JDp16.rj2oTU(this.ezDzCv6.f6rOkeW);
        int[] iArr = EffectDef_r20.ADIKda;
        int i3 = 0;
        while (true) {
            if (i3 >= 3) {
                num = null;
                break;
            }
            int i4 = iArr[i3];
            if (i4 >= rj2oTU) {
                num = Integer.valueOf(i4);
                break;
            }
            i3++;
        }
        int intValue = num != null ? num.intValue() : vgE25n5N.RB9Whqf(iArr);
        int max2 = Math.max(i, i2);
        if (max2 < 1) {
            max2 = 1;
        }
        int min = Math.min(i, i2);
        int i5 = min >= 1 ? min : 1;
        if (i5 <= intValue) {
            return max2;
        }
        int i6 = (int) ((max2 * intValue) / i5);
        if (i6 < 2) {
            return 2;
        }
        return i6;
    }

    public final void efpUr(wd8jH wd8jh) {
        GLRender_sjskmuBh sjskmubh;
        long j = wd8jh.yzolvGg;
        if (j < 0 || !wd8jh.ul9uLJUM.HFMOOd6dn || (sjskmubh = this.lfEweIeJ) == null) {
            return;
        }
        Uj9Bsd uj9Bsd = wd8jh.VqSO4Lt;
        if (uj9Bsd == null) {
            uj9Bsd = new Uj9Bsd(wd8jh.l844Z, wd8jh.UgSSdblux);
            wd8jh.VqSO4Lt = uj9Bsd;
        }
        Uj9Bsd uj9Bsd2 = uj9Bsd;
        Trace.beginSection("kf:interpKeep");
        try {
            sjskmubh.l844Z(uj9Bsd2, wd8jh.f6rOkeW, wd8jh.ETXmI, j);
        } finally {
            Trace.endSection();
        }
    }

    public final void ezDzCv6(float f, int i) {
        GLRender_DoSOwRon doSOwRon = this.K9OlLG.UgSSdblux;
        if (doSOwRon == null) {
            return;
        }
        HFMOOd6dn(this, doSOwRon, i, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, this.VqSO4Lt.AAWjF6fH, f, GLRender_yePm35I.ezDzCv6, 0, 384);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a5 A[Catch: all -> 0x028b, TryCatch #7 {all -> 0x028b, blocks: (B:137:0x027b, B:139:0x0286, B:142:0x0299, B:144:0x02a5, B:145:0x02a7, B:148:0x02ba, B:151:0x02df, B:153:0x02f1, B:154:0x02f3, B:166:0x0356, B:168:0x035f, B:172:0x0371, B:201:0x0290), top: B:136:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f1 A[Catch: all -> 0x028b, TryCatch #7 {all -> 0x028b, blocks: (B:137:0x027b, B:139:0x0286, B:142:0x0299, B:144:0x02a5, B:145:0x02a7, B:148:0x02ba, B:151:0x02df, B:153:0x02f1, B:154:0x02f3, B:166:0x0356, B:168:0x035f, B:172:0x0371, B:201:0x0290), top: B:136:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0356 A[Catch: all -> 0x028b, TRY_ENTER, TryCatch #7 {all -> 0x028b, blocks: (B:137:0x027b, B:139:0x0286, B:142:0x0299, B:144:0x02a5, B:145:0x02a7, B:148:0x02ba, B:151:0x02df, B:153:0x02f1, B:154:0x02f3, B:166:0x0356, B:168:0x035f, B:172:0x0371, B:201:0x0290), top: B:136:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x035f A[Catch: all -> 0x028b, TRY_LEAVE, TryCatch #7 {all -> 0x028b, blocks: (B:137:0x027b, B:139:0x0286, B:142:0x0299, B:144:0x02a5, B:145:0x02a7, B:148:0x02ba, B:151:0x02df, B:153:0x02f1, B:154:0x02f3, B:166:0x0356, B:168:0x035f, B:172:0x0371, B:201:0x0290), top: B:136:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105 A[Catch: all -> 0x00e7, TryCatch #5 {all -> 0x00e7, blocks: (B:36:0x00d7, B:38:0x00e2, B:41:0x00f9, B:43:0x0105, B:44:0x0107, B:47:0x011a, B:50:0x013f, B:52:0x0151, B:53:0x0153, B:65:0x01b7, B:78:0x01c5, B:82:0x01d7, B:118:0x00f0), top: B:35:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0151 A[Catch: all -> 0x00e7, TryCatch #5 {all -> 0x00e7, blocks: (B:36:0x00d7, B:38:0x00e2, B:41:0x00f9, B:43:0x0105, B:44:0x0107, B:47:0x011a, B:50:0x013f, B:52:0x0151, B:53:0x0153, B:65:0x01b7, B:78:0x01c5, B:82:0x01d7, B:118:0x00f0), top: B:35:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b7 A[Catch: all -> 0x00e7, TRY_ENTER, TryCatch #5 {all -> 0x00e7, blocks: (B:36:0x00d7, B:38:0x00e2, B:41:0x00f9, B:43:0x0105, B:44:0x0107, B:47:0x011a, B:50:0x013f, B:52:0x0151, B:53:0x0153, B:65:0x01b7, B:78:0x01c5, B:82:0x01d7, B:118:0x00f0), top: B:35:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c5 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #5 {all -> 0x00e7, blocks: (B:36:0x00d7, B:38:0x00e2, B:41:0x00f9, B:43:0x0105, B:44:0x0107, B:47:0x011a, B:50:0x013f, B:52:0x0151, B:53:0x0153, B:65:0x01b7, B:78:0x01c5, B:82:0x01d7, B:118:0x00f0), top: B:35:0x00d7 }] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r2v18, types: [wrznDVW] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24, types: [x2H0KUDb1] */
    /* JADX WARN: Type inference failed for: r2v26, types: [H2ruV] */
    /* JADX WARN: Type inference failed for: r3v33, types: [PoseTrack_gUo9vfan] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v38, types: [GLRender_iAknp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v40, types: [int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final GLRender_Ua1erJ78 f6rOkeW(wrznDVW wrzndvw, jled6n jled6nVar, float[] fArr, long j, Map map, Map map2, Map map3, J5JQN j5jqn, List list, ArrayList arrayList) {
        GLRender_Ua1erJ78 ua1erJ78;
        PoseTrack_gUo9vfan guo9vfan;
        m9fuUr m9fuur;
        m9fuUr m9fuur2;
        boolean Ads_z;
        LPY1tlpd nccOKIk2y;
        boolean z2;
        GLRender_Ua1erJ78 ua1erJ782;
        xuhRWx0Hg xuhrwx0hg;
        ixiNe ixine;
        ?? r3;
        m9fuUr m9fuur3;
        m9fuUr m9fuur4;
        boolean z3;
        LPY1tlpd nccOKIk2y2;
        boolean Ads_z4;
        GLRender_qcMlACWN qcmlacwn = this;
        Map map4 = map3;
        J5JQN j5jqn2 = j5jqn;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        GLRender_Ua1erJ78 f6rOkeW = qcmlacwn.kYyJL6z().f6rOkeW(j5jqn2.f6rOkeW, j5jqn2.whjgU);
        try {
            f6rOkeW.f6rOkeW(new ADtrlR9(26), true);
            int i = 0;
            GLRender_qcMlACWN qcmlacwn2 = qcmlacwn;
            for (Object obj : list) {
                int i2 = i + 1;
                Object obj2 = null;
                if (i < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                long longValue = ((Number) obj).longValue();
                MmdAG0h6 mmdAG0h6 = (MmdAG0h6) arrayList.get(i);
                Iterator it = mmdAG0h6.f6rOkeW.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, wrzndvw.f6rOkeW)) {
                        obj2 = next;
                        break;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj2;
                if (wrzndvw2 == null) {
                    wrzndvw2 = wrzndvw;
                }
                ixiNe ixine2 = mmdAG0h6.ul9uLJUM;
                xuhRWx0Hg xuhrwx0hg2 = qcmlacwn2.ezDzCv6;
                if (ixine2 == null || ixine2.equals(xuhrwx0hg2.whjgU)) {
                    GLRender_Ua1erJ78 ua1erJ783 = f6rOkeW;
                    wrznDVW wrzndvw3 = wrzndvw2;
                    List list2 = (List) map3.get(wrzndvw.f6rOkeW);
                    if (list2 == null) {
                        list2 = isrlw8zyg;
                    }
                    int size = list2.size();
                    List list3 = (List) mmdAG0h6.ezDzCv6.get(wrzndvw.f6rOkeW);
                    if (list3 == null) {
                        list3 = (List) map3.get(wrzndvw.f6rOkeW);
                    }
                    if (list3 == null) {
                        list3 = isrlw8zyg;
                    }
                    ua1erJ78 = this;
                    try {
                        GLRender_Ua1erJ78 nccOKIk2y3 = ua1erJ78.nccOKIk2y(wrzndvw3, jled6nVar, fArr, longValue, j, mmdAG0h6, map, map2, BVWVeKmIb.tDwmhV29(list3, size), j5jqn2);
                        lfMxK lfEweIeJ = ua1erJ78.lfEweIeJ(wrzndvw3, longValue);
                        try {
                            try {
                                try {
                                    if (lfEweIeJ != null) {
                                        guo9vfan = lfEweIeJ.f6rOkeW;
                                        if (guo9vfan == null) {
                                        }
                                        m9fuur = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                                        if (m9fuur == null) {
                                            m9fuur = wrzndvw.l844Z;
                                        }
                                        DPBdyMu JDp16 = ua1erJ78.JDp16(wrzndvw3, guo9vfan, m9fuur, mmdAG0h6.ul9uLJUM, longValue);
                                        xuhRWx0Hg xuhrwx0hg3 = ua1erJ78.ezDzCv6;
                                        long j2 = xuhrwx0hg3.Je7HgT;
                                        xuhrwx0hg3.Je7HgT = longValue;
                                        jled6n LjzdkTaiR = ua1erJ78.LjzdkTaiR(jled6nVar, mmdAG0h6, map2);
                                        xuhrwx0hg3.Je7HgT = j2;
                                        BC2Y2x bC2Y2x = new BC2Y2x(ua1erJ78.ezDzCv6.f6rOkeW.f6rOkeW, ua1erJ78.ezDzCv6.f6rOkeW.whjgU, ua1erJ78.ezDzCv6.l844Z);
                                        xuhRWx0Hg xuhrwx0hg4 = ua1erJ78.ezDzCv6;
                                        long j3 = xuhrwx0hg4.Je7HgT;
                                        xuhrwx0hg4.Je7HgT = longValue;
                                        x2H0KUDb1 x2h0kudb1 = ua1erJ78.Nz1TwXGk(wrzndvw3, guo9vfan).ul9uLJUM;
                                        xuhrwx0hg4.Je7HgT = j3;
                                        H2ruV whjgU = x2h0kudb1.whjgU();
                                        m9fuur2 = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                                        if (m9fuur2 == null) {
                                            m9fuur2 = wrzndvw.l844Z;
                                        }
                                        H2ruV ICM9sxe = EffectDef_vg0.ICM9sxe(whjgU, m9fuur2, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
                                        ua1erJ78.ETXmI.getClass();
                                        GLRender_q04aYW rDKpR1 = ua1erJ78.rDKpR1();
                                        j5jqn2 = j5jqn;
                                        int i3 = j5jqn2.ezDzCv6;
                                        int i4 = j5jqn2.ul9uLJUM;
                                        HashMap hashMap = ua1erJ78.AAWjF6fH;
                                        if (!ua1erJ78.wZgCypW.wG8XtF && !ua1erJ78.ezDzCv6.ABtCvv && !ua1erJ78.ezDzCv6.s58UT5AXy) {
                                            Ads_z = false;
                                            nccOKIk2y = rDKpR1.nccOKIk2y(JDp16, i3, i4, bC2Y2x, hashMap, Ads_z, LjzdkTaiR, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, ua1erJ78.ezDzCv6.f6rOkeW.whjgU), new float[]{ICM9sxe.f6rOkeW, ICM9sxe.whjgU, ICM9sxe.ezDzCv6});
                                            if (nccOKIk2y != null) {
                                                ua1erJ78.wZgCypW.jFnKp(wrzndvw, "model intersection sample loading");
                                            } else {
                                                GLRender_Ua1erJ78 f6rOkeW2 = ua1erJ78.kYyJL6z().f6rOkeW(j5jqn2.ezDzCv6, j5jqn2.ul9uLJUM);
                                                try {
                                                    GLRender_DoSOwRon doSOwRon = ua1erJ78.K9OlLG.UgSSdblux;
                                                    if (doSOwRon == null) {
                                                        ua1erJ78.kYyJL6z().pCMOplmOO(f6rOkeW2);
                                                    } else {
                                                        z2 = true;
                                                        f6rOkeW2.f6rOkeW(new GLRender_Liogb(5, ua1erJ78, doSOwRon, nccOKIk2y), true);
                                                        ua1erJ78.OR3ZV9Ue(f6rOkeW2);
                                                        GLRender_S7kOENk s7kOENk = new GLRender_S7kOENk(ua1erJ78, doSOwRon, nccOKIk2y3, list, f6rOkeW2);
                                                        ua1erJ782 = ua1erJ783;
                                                        try {
                                                            ua1erJ782.f6rOkeW(s7kOENk, false);
                                                            kYyJL6z().pCMOplmOO(f6rOkeW2);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            kYyJL6z().pCMOplmOO(f6rOkeW2);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                            ua1erJ782 = ua1erJ783;
                                            z2 = true;
                                        }
                                        Ads_z = true;
                                        nccOKIk2y = rDKpR1.nccOKIk2y(JDp16, i3, i4, bC2Y2x, hashMap, Ads_z, LjzdkTaiR, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, ua1erJ78.ezDzCv6.f6rOkeW.whjgU), new float[]{ICM9sxe.f6rOkeW, ICM9sxe.whjgU, ICM9sxe.ezDzCv6});
                                        if (nccOKIk2y != null) {
                                        }
                                        ua1erJ782 = ua1erJ783;
                                        z2 = true;
                                    }
                                    GLRender_q04aYW rDKpR12 = ua1erJ78.rDKpR1();
                                    j5jqn2 = j5jqn;
                                    int i32 = j5jqn2.ezDzCv6;
                                    int i42 = j5jqn2.ul9uLJUM;
                                    HashMap hashMap2 = ua1erJ78.AAWjF6fH;
                                    if (!ua1erJ78.wZgCypW.wG8XtF) {
                                        Ads_z = false;
                                        nccOKIk2y = rDKpR12.nccOKIk2y(JDp16, i32, i42, bC2Y2x, hashMap2, Ads_z, LjzdkTaiR, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, ua1erJ78.ezDzCv6.f6rOkeW.whjgU), new float[]{ICM9sxe.f6rOkeW, ICM9sxe.whjgU, ICM9sxe.ezDzCv6});
                                        if (nccOKIk2y != null) {
                                        }
                                        ua1erJ782 = ua1erJ783;
                                        z2 = true;
                                    }
                                    Ads_z = true;
                                    nccOKIk2y = rDKpR12.nccOKIk2y(JDp16, i32, i42, bC2Y2x, hashMap2, Ads_z, LjzdkTaiR, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, ua1erJ78.ezDzCv6.f6rOkeW.whjgU), new float[]{ICM9sxe.f6rOkeW, ICM9sxe.whjgU, ICM9sxe.ezDzCv6});
                                    if (nccOKIk2y != null) {
                                    }
                                    ua1erJ782 = ua1erJ783;
                                    z2 = true;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                                x2H0KUDb1 x2h0kudb12 = ua1erJ78.Nz1TwXGk(wrzndvw3, guo9vfan).ul9uLJUM;
                                xuhrwx0hg4.Je7HgT = j3;
                                H2ruV whjgU2 = x2h0kudb12.whjgU();
                                m9fuur2 = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                                if (m9fuur2 == null) {
                                }
                                H2ruV ICM9sxe2 = EffectDef_vg0.ICM9sxe(whjgU2, m9fuur2, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO);
                                ua1erJ78.ETXmI.getClass();
                            } finally {
                            }
                            jled6n LjzdkTaiR2 = ua1erJ78.LjzdkTaiR(jled6nVar, mmdAG0h6, map2);
                            xuhrwx0hg3.Je7HgT = j2;
                            BC2Y2x bC2Y2x2 = new BC2Y2x(ua1erJ78.ezDzCv6.f6rOkeW.f6rOkeW, ua1erJ78.ezDzCv6.f6rOkeW.whjgU, ua1erJ78.ezDzCv6.l844Z);
                            xuhRWx0Hg xuhrwx0hg42 = ua1erJ78.ezDzCv6;
                            long j32 = xuhrwx0hg42.Je7HgT;
                            xuhrwx0hg42.Je7HgT = longValue;
                        } finally {
                        }
                        BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                        bR5hKZl9.getClass();
                        guo9vfan = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                        m9fuur = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                        if (m9fuur == null) {
                        }
                        DPBdyMu JDp162 = ua1erJ78.JDp16(wrzndvw3, guo9vfan, m9fuur, mmdAG0h6.ul9uLJUM, longValue);
                        xuhRWx0Hg xuhrwx0hg32 = ua1erJ78.ezDzCv6;
                        long j22 = xuhrwx0hg32.Je7HgT;
                        xuhrwx0hg32.Je7HgT = longValue;
                    } catch (Throwable th4) {
                        th = th4;
                        ua1erJ78 = ua1erJ783;
                        kYyJL6z().pCMOplmOO(ua1erJ78);
                        throw th;
                    }
                } else {
                    ixiNe ixine3 = xuhrwx0hg2.whjgU;
                    xuhrwx0hg2.whjgU = ixine2;
                    try {
                        List list4 = (List) map4.get(wrzndvw.f6rOkeW);
                        if (list4 == null) {
                            list4 = isrlw8zyg;
                        }
                        int size2 = list4.size();
                        List list5 = (List) mmdAG0h6.ezDzCv6.get(wrzndvw.f6rOkeW);
                        if (list5 == null) {
                            list5 = (List) map4.get(wrzndvw.f6rOkeW);
                        }
                        if (list5 == null) {
                            list5 = isrlw8zyg;
                        }
                        GLRender_Ua1erJ78 ua1erJ784 = f6rOkeW;
                        ?? r2 = wrzndvw2;
                        try {
                            GLRender_Ua1erJ78 nccOKIk2y4 = qcmlacwn2.nccOKIk2y(r2, jled6nVar, fArr, longValue, j, mmdAG0h6, map, map2, BVWVeKmIb.tDwmhV29(list5, size2), j5jqn2);
                            lfMxK lfEweIeJ2 = qcmlacwn2.lfEweIeJ(r2, longValue);
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (lfEweIeJ2 != null) {
                                                    PoseTrack_gUo9vfan guo9vfan2 = lfEweIeJ2.f6rOkeW;
                                                    r3 = guo9vfan2;
                                                    if (guo9vfan2 == null) {
                                                    }
                                                    m9fuur3 = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                                                    if (m9fuur3 == null) {
                                                        m9fuur3 = wrzndvw.l844Z;
                                                    }
                                                    DPBdyMu JDp163 = qcmlacwn2.JDp16(r2, r3, m9fuur3, mmdAG0h6.ul9uLJUM, longValue);
                                                    xuhRWx0Hg xuhrwx0hg5 = qcmlacwn2.ezDzCv6;
                                                    long j4 = xuhrwx0hg5.Je7HgT;
                                                    xuhrwx0hg5.Je7HgT = longValue;
                                                    jled6n LjzdkTaiR3 = qcmlacwn2.LjzdkTaiR(jled6nVar, mmdAG0h6, map2);
                                                    xuhrwx0hg5.Je7HgT = j4;
                                                    BC2Y2x bC2Y2x3 = new BC2Y2x(qcmlacwn2.ezDzCv6.f6rOkeW.f6rOkeW, qcmlacwn2.ezDzCv6.f6rOkeW.whjgU, qcmlacwn2.ezDzCv6.l844Z);
                                                    xuhRWx0Hg xuhrwx0hg6 = qcmlacwn2.ezDzCv6;
                                                    long j5 = xuhrwx0hg6.Je7HgT;
                                                    xuhrwx0hg6.Je7HgT = longValue;
                                                    r2 = qcmlacwn2.Nz1TwXGk(r2, r3).ul9uLJUM;
                                                    xuhrwx0hg6.Je7HgT = j5;
                                                    H2ruV whjgU3 = r2.whjgU();
                                                    m9fuur4 = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                                                    if (m9fuur4 == null) {
                                                        m9fuur4 = wrzndvw.l844Z;
                                                    }
                                                    r2 = EffectDef_vg0.ICM9sxe(whjgU3, m9fuur4, r3.HFMOOd6dn, r3.pCMOplmOO);
                                                    r3 = qcmlacwn2.ETXmI;
                                                    r3.getClass();
                                                    GLRender_q04aYW rDKpR13 = qcmlacwn2.rDKpR1();
                                                    j5jqn2 = j5jqn;
                                                    r3 = j5jqn2.ezDzCv6;
                                                    int i5 = j5jqn2.ul9uLJUM;
                                                    HashMap hashMap3 = qcmlacwn2.AAWjF6fH;
                                                    if (!qcmlacwn2.wZgCypW.wG8XtF && !qcmlacwn2.ezDzCv6.ABtCvv && !qcmlacwn2.ezDzCv6.s58UT5AXy) {
                                                        z3 = false;
                                                        nccOKIk2y2 = rDKpR13.nccOKIk2y(JDp163, r3, i5, bC2Y2x3, hashMap3, z3, LjzdkTaiR3, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, qcmlacwn2.ezDzCv6.f6rOkeW.whjgU), new float[]{r2.f6rOkeW, r2.whjgU, r2.ezDzCv6});
                                                        if (nccOKIk2y2 != null) {
                                                            qcmlacwn2.wZgCypW.jFnKp(wrzndvw, "model intersection sample loading");
                                                        } else {
                                                            GLRender_Ua1erJ78 f6rOkeW3 = qcmlacwn2.kYyJL6z().f6rOkeW(j5jqn2.ezDzCv6, j5jqn2.ul9uLJUM);
                                                            try {
                                                                GLRender_DoSOwRon doSOwRon2 = qcmlacwn2.K9OlLG.UgSSdblux;
                                                                if (doSOwRon2 == null) {
                                                                    qcmlacwn2.kYyJL6z().pCMOplmOO(f6rOkeW3);
                                                                } else {
                                                                    f6rOkeW3.f6rOkeW(new GLRender_Liogb(5, qcmlacwn2, doSOwRon2, nccOKIk2y2), true);
                                                                    qcmlacwn2.OR3ZV9Ue(f6rOkeW3);
                                                                    Ads_z4 = false;
                                                                    GLRender_S7kOENk s7kOENk2 = new GLRender_S7kOENk(qcmlacwn2, doSOwRon2, nccOKIk2y4, list, f6rOkeW3);
                                                                    GLRender_Ua1erJ78 ua1erJ785 = ua1erJ784;
                                                                    try {
                                                                        ua1erJ785.f6rOkeW(s7kOENk2, false);
                                                                        try {
                                                                            kYyJL6z().pCMOplmOO(f6rOkeW3);
                                                                            ua1erJ78 = ua1erJ785;
                                                                            xuhrwx0hg2.qLct9R1Ik(ixine3);
                                                                            ua1erJ782 = ua1erJ78;
                                                                            z2 = true;
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            xuhrwx0hg = xuhrwx0hg2;
                                                                            ixine = ixine3;
                                                                            xuhrwx0hg.qLct9R1Ik(ixine);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        kYyJL6z().pCMOplmOO(f6rOkeW3);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                            }
                                                        }
                                                        Ads_z4 = false;
                                                        ua1erJ78 = ua1erJ784;
                                                        xuhrwx0hg2.qLct9R1Ik(ixine3);
                                                        ua1erJ782 = ua1erJ78;
                                                        z2 = true;
                                                    }
                                                    z3 = true;
                                                    nccOKIk2y2 = rDKpR13.nccOKIk2y(JDp163, r3, i5, bC2Y2x3, hashMap3, z3, LjzdkTaiR3, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, qcmlacwn2.ezDzCv6.f6rOkeW.whjgU), new float[]{r2.f6rOkeW, r2.whjgU, r2.ezDzCv6});
                                                    if (nccOKIk2y2 != null) {
                                                    }
                                                    Ads_z4 = false;
                                                    ua1erJ78 = ua1erJ784;
                                                    xuhrwx0hg2.qLct9R1Ik(ixine3);
                                                    ua1erJ782 = ua1erJ78;
                                                    z2 = true;
                                                }
                                                if (!qcmlacwn2.wZgCypW.wG8XtF) {
                                                    z3 = false;
                                                    nccOKIk2y2 = rDKpR13.nccOKIk2y(JDp163, r3, i5, bC2Y2x3, hashMap3, z3, LjzdkTaiR3, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, qcmlacwn2.ezDzCv6.f6rOkeW.whjgU), new float[]{r2.f6rOkeW, r2.whjgU, r2.ezDzCv6});
                                                    if (nccOKIk2y2 != null) {
                                                    }
                                                    Ads_z4 = false;
                                                    ua1erJ78 = ua1erJ784;
                                                    xuhrwx0hg2.qLct9R1Ik(ixine3);
                                                    ua1erJ782 = ua1erJ78;
                                                    z2 = true;
                                                }
                                                xuhrwx0hg2.qLct9R1Ik(ixine3);
                                                ua1erJ782 = ua1erJ78;
                                                z2 = true;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                kYyJL6z().pCMOplmOO(ua1erJ78);
                                                throw th;
                                            }
                                            GLRender_q04aYW rDKpR132 = qcmlacwn2.rDKpR1();
                                            j5jqn2 = j5jqn;
                                            r3 = j5jqn2.ezDzCv6;
                                            int UI_i52 = j5jqn2.ul9uLJUM;
                                            HashMap hashMap32 = qcmlacwn2.AAWjF6fH;
                                            z3 = true;
                                            nccOKIk2y2 = rDKpR132.nccOKIk2y(JDp163, r3, UI_i52, bC2Y2x3, hashMap32, z3, LjzdkTaiR3, EffectDef_wMIEmhTEE.jdqpC(mmdAG0h6.ul9uLJUM, qcmlacwn2.ezDzCv6.f6rOkeW.whjgU), new float[]{r2.f6rOkeW, r2.whjgU, r2.ezDzCv6});
                                            if (nccOKIk2y2 != null) {
                                            }
                                            Ads_z4 = false;
                                            ua1erJ78 = ua1erJ784;
                                        } catch (Throwable th9) {
                                            th = th9;
                                            xuhrwx0hg = r2;
                                            ixine = r3;
                                            xuhrwx0hg.qLct9R1Ik(ixine);
                                            throw th;
                                        }
                                    } catch (Throwable th10) {
                                        throw th10;
                                    }
                                    r2 = qcmlacwn2.Nz1TwXGk(r2, r3).ul9uLJUM;
                                    xuhrwx0hg6.Je7HgT = j5;
                                    H2ruV whjgU32 = r2.whjgU();
                                    m9fuur4 = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                                    if (m9fuur4 == null) {
                                    }
                                    r2 = EffectDef_vg0.ICM9sxe(whjgU32, m9fuur4, r3.HFMOOd6dn, r3.pCMOplmOO);
                                    r3 = qcmlacwn2.ETXmI;
                                    r3.getClass();
                                } finally {
                                }
                                jled6n LjzdkTaiR32 = qcmlacwn2.LjzdkTaiR(jled6nVar, mmdAG0h6, map2);
                                xuhrwx0hg5.Je7HgT = j4;
                                BC2Y2x bC2Y2x32 = new BC2Y2x(qcmlacwn2.ezDzCv6.f6rOkeW.f6rOkeW, qcmlacwn2.ezDzCv6.f6rOkeW.whjgU, qcmlacwn2.ezDzCv6.l844Z);
                                xuhRWx0Hg xuhrwx0hg62 = qcmlacwn2.ezDzCv6;
                                long j52 = xuhrwx0hg62.Je7HgT;
                                xuhrwx0hg62.Je7HgT = longValue;
                            } finally {
                            }
                            BR5hKZl9 bR5hKZl92 = r2.ul9uLJUM;
                            bR5hKZl92.getClass();
                            r3 = ((uPkbNEF) bR5hKZl92).f6rOkeW;
                            m9fuur3 = (m9fuUr) mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW);
                            if (m9fuur3 == null) {
                            }
                            DPBdyMu JDp1632 = qcmlacwn2.JDp16(r2, r3, m9fuur3, mmdAG0h6.ul9uLJUM, longValue);
                            xuhRWx0Hg xuhrwx0hg52 = qcmlacwn2.ezDzCv6;
                            long j42 = xuhrwx0hg52.Je7HgT;
                            xuhrwx0hg52.Je7HgT = longValue;
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        xuhrwx0hg = xuhrwx0hg2;
                        ixine = ixine3;
                    }
                }
                map4 = map3;
                f6rOkeW = ua1erJ782;
                i = i2;
                qcmlacwn2 = this;
            }
            return f6rOkeW;
        } catch (Throwable th13) {
            th = th13;
            ua1erJ78 = f6rOkeW;
        }
    }

    public final iBO9FsVB j8bBm6Bc(wrznDVW wrzndvw, PoseTrack_gUo9vfan guo9vfan, long j) {
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        iBO9FsVB ibo9fsvb = null;
        if (bNCXrIt == null) {
            return null;
        }
        DataModel_yluye yluyeVar = new DataModel_yluye(wrzndvw, Long.valueOf(j));
        if (this.ADIKda.containsKey(yluyeVar)) {
            return (iBO9FsVB) this.ADIKda.get(yluyeVar);
        }
        BR5hKZl9 whjgU = this.ezDzCv6.whjgU(wrzndvw, j);
        uPkbNEF upkbnef = whjgU instanceof uPkbNEF ? (uPkbNEF) whjgU : null;
        List list = upkbnef != null ? upkbnef.whjgU : null;
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Timeline_xsf5Ve8AE) it.next()).ul9uLJUM) {
                    Tk7Rnue tk7Rnue = Tk7Rnue.f6rOkeW;
                    GJCoMO1Io f6rOkeW = Tk7Rnue.f6rOkeW(bNCXrIt);
                    if (f6rOkeW != null) {
                        long j2 = wrzndvw.pCMOplmOO;
                        long j3 = j - j2;
                        ibo9fsvb = EffectDef_kpF3wsvz.OR3ZV9Ue(bNCXrIt, f6rOkeW, list2, j3 < 0 ? 0L : j3, j2, this.ezDzCv6.f6rOkeW.ezDzCv6);
                    }
                }
            }
        }
        if (this.ADIKda.size() >= 128) {
            this.ADIKda.clear();
        }
        this.ADIKda.put(yluyeVar, ibo9fsvb);
        return ibo9fsvb;
    }

    public final PquFic3D kYyJL6z() {
        PquFic3D pquFic3D = this.w1oFEcp8;
        if (pquFic3D != null) {
            return pquFic3D;
        }
        PquFic3D pquFic3D2 = new PquFic3D(this.QVd7WzeM, ((rQxAQQ) this.UhKhm3qDn.getValue()).HFMOOd6dn / 2);
        this.w1oFEcp8 = pquFic3D2;
        return pquFic3D2;
    }

    public final void krCyMP(ylHYmb ylhymb, long j, vZoLCyL9 vzolcyl9, EQ6FBnnl eQ6FBnnl) {
        int i = ylhymb.f6rOkeW;
        GLRender_iAknp iaknp = this.ETXmI;
        GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
        if (i == 0) {
            int[] iArr = new int[1];
            eif65dcy.getClass();
            GLES20.glGenTextures(1, iArr, 0);
            int i2 = iArr[0];
            ylhymb.f6rOkeW = i2;
            iaknp.getClass();
            GLES20.glBindTexture(3553, i2);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            ylhymb.whjgU = false;
        }
        ylhymb.ul9uLJUM = eQ6FBnnl;
        if (ylhymb.whjgU && ylhymb.ezDzCv6 == j) {
            return;
        }
        int i3 = ylhymb.f6rOkeW;
        iaknp.getClass();
        GLES20.glBindTexture(3553, i3);
        eif65dcy.getClass();
        GLES20.glPixelStorei(3317, 1);
        this.QVd7WzeM.ul9uLJUM(6409, vzolcyl9.f6rOkeW, vzolcyl9.whjgU, 6409, 5121, ByteBuffer.wrap(vzolcyl9.ezDzCv6));
        GLES20.glPixelStorei(3317, 4);
        ylhymb.whjgU = true;
        ylhymb.ezDzCv6 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lfMxK lfEweIeJ(wrznDVW wrzndvw, long j) {
        lfMxK lfmxk;
        RBMrQ CaRhJh1;
        List list;
        PoseTrack_gUo9vfan guo9vfan;
        PoseTrack_gUo9vfan guo9vfan2;
        vIMA6 vima6;
        wrznDVW wrzndvw2 = wrzndvw;
        DataModel_yluye yluyeVar = new DataModel_yluye(wrzndvw2, Long.valueOf(j));
        if (this.pCMOplmOO.containsKey(yluyeVar)) {
            return (lfMxK) this.pCMOplmOO.get(yluyeVar);
        }
        BR5hKZl9 whjgU = this.ezDzCv6.whjgU(wrzndvw2, j);
        lfMxK lfmxk2 = null;
        uPkbNEF upkbnef = whjgU instanceof uPkbNEF ? (uPkbNEF) whjgU : null;
        HZG6iE9 hZG6iE9 = this.ul9uLJUM;
        lfMxK lfmxk3 = hZG6iE9 != null ? (lfMxK) hZG6iE9.invoke(wrzndvw2, Long.valueOf(j)) : null;
        if (upkbnef != null && (guo9vfan2 = upkbnef.f6rOkeW) != null && (vima6 = guo9vfan2.v1apS) != null && vima6.AAWjF6fH && lfmxk3 == null) {
            throw new j1bB5("Shape source provider Net_is not installed", (Throwable) null);
        }
        if (lfmxk3 != null) {
            lfmxk = lfmxk3;
        } else if (upkbnef != null) {
            List list2 = Model3D_mH4x0fxI.f6rOkeW;
            PoseTrack_gUo9vfan guo9vfan3 = upkbnef.f6rOkeW;
            BNCXrIt bNCXrIt = guo9vfan3.rj2oTU;
            if (bNCXrIt != null) {
                List list3 = Model3D_kWqxv.f6rOkeW;
                guo9vfan3 = Model3D_kWqxv.pCMOplmOO(guo9vfan3, bNCXrIt.HFMOOd6dn);
            }
            lfmxk = new lfMxK(Model3D_mH4x0fxI.HFMOOd6dn(guo9vfan3, LQieKsISC.ADIKda), false, 30);
        } else {
            lfmxk = null;
        }
        if (((upkbnef == null || (guo9vfan = upkbnef.f6rOkeW) == null) ? null : guo9vfan.rj2oTU) != null && ((list = upkbnef.whjgU) == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Timeline_xsf5Ve8AE) it.next()).ul9uLJUM) {
                    break;
                }
            }
        }
        if (lfmxk != null && (CaRhJh1 = CaRhJh1(j, false)) != null) {
            wrznDVW ul9uLJUM = CaRhJh1.ul9uLJUM(wrzndvw2.f6rOkeW);
            if (ul9uLJUM != null) {
                wrzndvw2 = ul9uLJUM;
            }
            AT7YH2do aT7YH2do = lfmxk.f6rOkeW.ETXmI;
            aT7YH2do.getClass();
            if (aT7YH2do.pCMOplmOO && (wrzndvw2.ul9uLJUM instanceof uPkbNEF)) {
                Collection collection = (List) ((Map) CaRhJh1.AAWjF6fH.getValue()).get(CaRhJh1.l844Z(wrzndvw2));
                if (collection == null) {
                    collection = iSrlW8ZYG.ADIKda;
                }
                if (!collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        if (CaRhJh1.UgSSdblux.contains(((wrznDVW) it2.next()).f6rOkeW)) {
                            if (lfmxk != null) {
                                lfmxk2 = lfMxK.f6rOkeW(lfmxk, null, false, null, null, 29);
                            }
                            if (this.pCMOplmOO.size() >= 128) {
                                this.pCMOplmOO.clear();
                            }
                            this.pCMOplmOO.put(yluyeVar, lfmxk2);
                            return lfmxk2;
                        }
                    }
                }
            }
        }
        lfmxk2 = lfmxk;
        if (this.pCMOplmOO.size() >= 128) {
        }
        this.pCMOplmOO.put(yluyeVar, lfmxk2);
        return lfmxk2;
    }

    public final long nATouEU(wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2) {
        int i = this.ezDzCv6.f6rOkeW.ezDzCv6;
        if (i < 1) {
            i = 1;
        }
        long j3 = 1000 / i;
        if (j3 < 1) {
            j3 = 1;
        }
        return Math.abs(this.ezDzCv6.rGxYDgGQl(wrzndvw, fLGIkr, j + j3) - j2);
    }

    public final boolean nRQYckxJL(wrznDVW wrzndvw, List list) {
        Set set = this.ezDzCv6.VqSO4Lt;
        String str = wrzndvw.f6rOkeW;
        boolean contains = set.contains(str);
        float layerShutterForRenderer = MotionBlurLayerManager.getLayerShutterForRenderer(this, str);
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        boolean Ads_z = xuhrwx0hg.jaf6vzc1U > 0;
        if (contains && layerShutterForRenderer > TimelineKeyframeEngine.ezDzCv6 && !Ads_z && xuhrwx0hg.O6GpiiET != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (this.ezDzCv6.rj2oTU.containsKey(((wrznDVW) it.next()).f6rOkeW)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final GLRender_Ua1erJ78 nccOKIk2y(wrznDVW wrzndvw, jled6n jled6nVar, float[] fArr, long j, long j2, MmdAG0h6 mmdAG0h6, Map map, Map map2, List list, J5JQN j5jqn) {
        float f;
        float f2;
        int i;
        int i2;
        long j3;
        long j4;
        BC2Y2x bC2Y2x = new BC2Y2x(this.ezDzCv6.f6rOkeW.f6rOkeW, this.ezDzCv6.f6rOkeW.whjgU, this.ezDzCv6.l844Z);
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(jled6nVar.f6rOkeW, wrzndvw, Long.valueOf(j), mmdAG0h6.whjgU.get(wrzndvw.f6rOkeW), mmdAG0h6.ul9uLJUM, list, map2.get(wrzndvw.f6rOkeW), Float.valueOf(bC2Y2x.whjgU), Float.valueOf(bC2Y2x.ezDzCv6), Float.valueOf(bC2Y2x.ul9uLJUM), Float.valueOf(bC2Y2x.l844Z), Integer.valueOf(j5jqn.f6rOkeW), Integer.valueOf(j5jqn.whjgU));
        GLRender_Ua1erJ78 ua1erJ78 = (GLRender_Ua1erJ78) this.ezDzCv6.ZcicS.get(w1oFEcp8);
        if (ua1erJ78 != null) {
            return ua1erJ78;
        }
        while (this.ezDzCv6.ZcicS.size() >= j5jqn.l844Z) {
            Set entrySet = this.ezDzCv6.ZcicS.entrySet();
            entrySet.getClass();
            Object vMWSEP5G = BVWVeKmIb.vMWSEP5G(entrySet);
            vMWSEP5G.getClass();
            Map.Entry entry = (Map.Entry) vMWSEP5G;
            this.ezDzCv6.ZcicS.remove(entry.getKey());
            PquFic3D kYyJL6z = kYyJL6z();
            Object value = entry.getValue();
            value.getClass();
            kYyJL6z.pCMOplmOO((GLRender_Ua1erJ78) value);
        }
        GLRender_Ua1erJ78 f6rOkeW = kYyJL6z().f6rOkeW(j5jqn.f6rOkeW, j5jqn.whjgU);
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        int i3 = xuhrwx0hg.u7AVZt5;
        int i4 = xuhrwx0hg.UgSSdblux;
        int i5 = xuhrwx0hg.HFMOOd6dn;
        GLRender_lntaN lntan = this.qLct9R1Ik;
        float f3 = lntan.yzolvGg;
        float f4 = lntan.K9OlLG;
        try {
            j3 = xuhrwx0hg.Je7HgT;
            xuhrwx0hg.Je7HgT = j;
            try {
            } catch (Throwable th) {
                th = th;
                i = i4;
                i2 = i5;
                j4 = j3;
                f = f4;
                f2 = f3;
            }
        } catch (Throwable th2) {
            th = th2;
            f = f4;
            f2 = f3;
            i = i4;
            i2 = i5;
        }
        try {
            vMWSEP5G(new oqSJ1UyFc(f6rOkeW, this, map2, wrzndvw, mmdAG0h6, list, fArr, j, j2, map));
            try {
                xuhrwx0hg.Je7HgT = j3;
                this.ezDzCv6.ZcicS.put(w1oFEcp8, f6rOkeW);
                xuhRWx0Hg xuhrwx0hg2 = this.ezDzCv6;
                xuhrwx0hg2.u7AVZt5 = i3;
                xuhrwx0hg2.UgSSdblux = i4;
                xuhrwx0hg2.HFMOOd6dn = i5;
                GLRender_lntaN lntan2 = this.qLct9R1Ik;
                lntan2.yzolvGg = f3;
                lntan2.K9OlLG = f4;
                return f6rOkeW;
            } catch (Throwable th3) {
                th = th3;
                i = i4;
                i2 = i5;
                f2 = f3;
                f = f4;
                try {
                    kYyJL6z().pCMOplmOO(f6rOkeW);
                    throw th;
                } catch (Throwable th4) {
                    xuhRWx0Hg xuhrwx0hg3 = this.ezDzCv6;
                    xuhrwx0hg3.u7AVZt5 = i3;
                    xuhrwx0hg3.UgSSdblux = i;
                    xuhrwx0hg3.HFMOOd6dn = i2;
                    GLRender_lntaN lntan3 = this.qLct9R1Ik;
                    lntan3.yzolvGg = f2;
                    lntan3.K9OlLG = f;
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            i = i4;
            i2 = i5;
            f2 = f3;
            f = f4;
            j4 = j3;
            try {
                xuhrwx0hg.Je7HgT = j4;
                throw th;
            } catch (Throwable th6) {
                th = th6;
                kYyJL6z().pCMOplmOO(f6rOkeW);
                throw th;
            }
        }
    }

    public final void nxY6Wnl(boolean Ads_z) {
        int[] iArr = this.WfEYtijf;
        HashMap hashMap = this.ICM9sxe;
        if (Ads_z) {
            Collection values = hashMap.values();
            values.getClass();
            Collection collection = values;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((ylHYmb) it.next()).f6rOkeW));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((Number) obj).intValue() != 0) {
                    arrayList2.add(obj);
                }
            }
            int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList2);
            int length = VlVBNV4cW.length;
            GLRender_GX4rmNf gX4rmNf = this.VqSO4Lt;
            if (length != 0) {
                gX4rmNf.whjgU(VlVBNV4cW.length, VlVBNV4cW);
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i2 : iArr) {
                if (i2 != 0) {
                    arrayList3.add(Integer.valueOf(i2));
                }
            }
            int[] VlVBNV4cW2 = BVWVeKmIb.VlVBNV4cW(arrayList3);
            if (VlVBNV4cW2.length != 0) {
                gX4rmNf.whjgU(VlVBNV4cW2.length, VlVBNV4cW2);
            }
            int i3 = this.nATouEU;
            if (i3 != 0) {
                gX4rmNf.whjgU(1, new int[]{i3});
            }
            int i4 = this.M2b6zB;
            GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
            if (i4 != 0) {
                eif65dcy.getClass();
                GLES20.glDeleteFramebuffers(1, new int[]{i4}, 0);
            }
            int i5 = this.krCyMP;
            if (i5 != 0) {
                eif65dcy.getClass();
                GLES20.glDeleteProgram(i5);
            }
            int i6 = this.IlzY9q;
            if (i6 != 0) {
                eif65dcy.getClass();
                GLES20.glDeleteProgram(i6);
            }
        }
        hashMap.clear();
        vgE25n5N.OR3ZV9Ue(0, iArr);
        this.nATouEU = 0;
        this.M2b6zB = 0;
        this.krCyMP = 0;
        this.IlzY9q = 0;
    }

    public final boolean oi1me3gJ(wrznDVW wrzndvw, List list, wrznDVW wrzndvw2, Map map) {
        DataModel_yluye yluyeVar = (DataModel_yluye) this.ezDzCv6.rj2oTU.get(wrzndvw2.f6rOkeW);
        if (yluyeVar == null || !nRQYckxJL(wrzndvw, list)) {
            return false;
        }
        float f = ((m9fuUr) yluyeVar.ADIKda).UgSSdblux;
        float f2 = ((m9fuUr) yluyeVar.AAWjF6fH).UgSSdblux;
        DSuqhX dSuqhX = (DSuqhX) map.get(wrzndvw2.f6rOkeW);
        return Math.max(f, f2) * (dSuqhX != null ? dSuqhX.whjgU : 1.0f) > TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        String str;
        ObpsH whjgU;
        List list;
        Rq51cP rq51cP;
        Object qTFpCLH;
        Object qTFpCLH2;
        List list2;
        Rq51cP rq51cP2;
        List list3;
        Trace.beginSection("kf:draw");
        try {
            R09Vmb.f6rOkeW();
            GLRender_Yh9SB1 yh9SB1 = this.wZgCypW;
            GLRender_iAknp iaknp = yh9SB1.f6rOkeW;
            yh9SB1.LjzdkTaiR();
            yh9SB1.LjzdkTaiR();
            iaknp.getClass();
            yh9SB1.yzolvGg();
            Trace.endSection();
            GLRender_Yh9SB1 yh9SB12 = this.wZgCypW;
            if (!yh9SB12.wG8XtF && !yh9SB12.whjgU.tGbU5au) {
                GLRender_JSgGb7 nccOKIk2y = yh9SB12.nccOKIk2y();
                if (nccOKIk2y.rj2oTU == null && ((list3 = nccOKIk2y.ezDzCv6.K9OlLG) == null || !list3.isEmpty())) {
                    Iterator it = list3.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (xuhRWx0Hg.pCMOplmOO((wrznDVW) it.next())) {
                            GLRender_J9W19SVh tDwmhV29 = nccOKIk2y.tDwmhV29();
                            tDwmhV29.l844Z();
                            nccOKIk2y.rj2oTU = tDwmhV29;
                            break;
                        }
                    }
                }
            }
            if (yh9SB12.wG8XtF || yh9SB12.whjgU.tGbU5au) {
                return;
            }
            gRCyGQy YjE2wtb2 = yh9SB12.YjE2wtb2();
            xPgZWIjS xpgzwijs = YjE2wtb2.ezDzCv6;
            HashMap hashMap = YjE2wtb2.QVd7WzeM;
            tw5kSC8X tw5ksc8x = YjE2wtb2.ul9uLJUM;
            JAvXTOIr7 jAvXTOIr7 = YjE2wtb2.ETXmI;
            if (jAvXTOIr7.isEmpty()) {
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            Trace.beginSection("kf:fxPrewarm");
            while (!jAvXTOIr7.isEmpty() && SystemClock.uptimeMillis() - uptimeMillis < 4) {
                try {
                    rsBWdx rsbwdx = (rsBWdx) jAvXTOIr7.removeFirst();
                    String str2 = rsbwdx.f6rOkeW;
                    int i = rsbwdx.whjgU;
                    ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(str2);
                    if (whjgU2 == null || (list2 = whjgU2.l844Z) == null || (rq51cP2 = (Rq51cP) BVWVeKmIb.rhcemTaC(list2, i)) == null || (str = rq51cP2.f6rOkeW) == null) {
                        str = "";
                    }
                    String wG8XtF = EffectDef_merbN6e.wG8XtF(str2, str, i, rsbwdx.ezDzCv6);
                    if (!YjE2wtb2.pCMOplmOO.containsKey(wG8XtF) && !hashMap.containsKey(wG8XtF) && !xpgzwijs.whjgU(rsbwdx.f6rOkeW) && (whjgU = EffectDef_X5eGk7w.whjgU(rsbwdx.f6rOkeW)) != null && (list = whjgU.l844Z) != null && (rq51cP = (Rq51cP) BVWVeKmIb.rhcemTaC(list, rsbwdx.whjgU)) != null) {
                        String ezDzCv6 = xpgzwijs.ezDzCv6(rsbwdx.whjgU, rsbwdx.f6rOkeW, rq51cP.f6rOkeW);
                        if (ezDzCv6 != null) {
                            List list4 = rsbwdx.ul9uLJUM;
                            if (list4 != null) {
                                try {
                                    qTFpCLH2 = Graphics_lc1.u7AVZt5(ezDzCv6, list4);
                                } catch (Throwable th) {
                                    qTFpCLH2 = new DataModel_QTFpCLH(th);
                                }
                                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                                    qTFpCLH2 = null;
                                }
                                ezDzCv6 = (String) qTFpCLH2;
                                if (ezDzCv6 == null) {
                                }
                            }
                            try {
                                String nccOKIk2y2 = ziIvO.nccOKIk2y(ezDzCv6);
                                FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
                                int glCreateShader = GLES20.glCreateShader(35633);
                                GLES20.glShaderSource(glCreateShader, "\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ");
                                GLES20.glCompileShader(glCreateShader);
                                int glCreateShader2 = GLES20.glCreateShader(35632);
                                GLES20.glShaderSource(glCreateShader2, nccOKIk2y2);
                                GLES20.glCompileShader(glCreateShader2);
                                int glCreateProgram = GLES20.glCreateProgram();
                                GLES20.glAttachShader(glCreateProgram, glCreateShader);
                                GLES20.glAttachShader(glCreateProgram, glCreateShader2);
                                GLES20.glLinkProgram(glCreateProgram);
                                qTFpCLH = new prCs5(glCreateProgram, glCreateShader, glCreateShader2);
                            } catch (Throwable th2) {
                                qTFpCLH = new DataModel_QTFpCLH(th2);
                            }
                            if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
                                hashMap.put(wG8XtF, (prCs5) qTFpCLH);
                            }
                        }
                    }
                } finally {
                }
            }
            Trace.endSection();
            if (jAvXTOIr7.isEmpty()) {
                return;
            }
            tw5ksc8x.ul9uLJUM();
        } finally {
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLRender_Yh9SB1 yh9SB1 = this.wZgCypW;
        yh9SB1.LjzdkTaiR().QVd7WzeM = i;
        yh9SB1.LjzdkTaiR().ETXmI = i2;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        Object qTFpCLH4;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        SharedPreferences.Editor putString2;
        SharedPreferences.Editor putString3;
        GLRender_Yh9SB1 yh9SB1 = this.wZgCypW;
        GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
        yh9SB1.getClass();
        eif65dcy.getClass();
        GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) yh9SB1.efpUr().ADIKda;
        GLRender_bc9lbTAx bc9lbtax = qcmlacwn.tGbU5au;
        if (bc9lbtax != null) {
            bc9lbtax.AAWjF6fH = null;
            ((LinkedHashMap) bc9lbtax.ADIKda.ETXmI).clear();
            bc9lbtax.QVd7WzeM = 0;
            bc9lbtax.pCMOplmOO = 0;
            bc9lbtax.UgSSdblux.clear();
        }
        qcmlacwn.tGbU5au = null;
        GLRender_JSgGb7 jSgGb7 = qcmlacwn.JDp16;
        GLRender_Cttwo cttwo = jSgGb7.DeqBrqJkz;
        if (cttwo != null) {
            ArrayList jdqpC = BVWVeKmIb.jdqpC(BVWVeKmIb.jdqpC(oq9Xze3p.w1oFEcp8((qaX8s2) cttwo.VqSO4Lt, (qaX8s2) cttwo.qLct9R1Ik), (qaX8s2[]) cttwo.rj2oTU), (qaX8s2[]) cttwo.rGxYDgGQl);
            int size = jdqpC.size();
            int i = 0;
            while (i < size) {
                Object obj = jdqpC.get(i);
                i++;
                qaX8s2 qax8s2 = (qaX8s2) obj;
                qax8s2.f6rOkeW = 0;
                qax8s2.whjgU = 0;
                qax8s2.ezDzCv6 = 0;
            }
            cttwo.ADIKda = 0;
            ((HashMap) cttwo.wZgCypW).clear();
        }
        jSgGb7.DeqBrqJkz = null;
        GLRender_q04aYW q04ayw = qcmlacwn.v1apS;
        if (q04ayw != null) {
            NUDm3ByB nUDm3ByB = q04ayw.VqSO4Lt;
            if (!q04ayw.kYyJL6z) {
                q04ayw.kYyJL6z = true;
                EffectDef_VVuLd.pCMOplmOO(q04ayw.wZgCypW, null);
                HashMap hashMap = (HashMap) q04ayw.K9OlLG.ETXmI;
                Collection<hCqrQxGr> values = hashMap.values();
                values.getClass();
                for (hCqrQxGr hcqrqxgr : values) {
                    gmEdy1 gmedy1 = hcqrqxgr.whjgU;
                    if (gmedy1 != null) {
                        gmedy1.f6rOkeW(null);
                    }
                    hcqrqxgr.f6rOkeW.K9OlLG();
                }
                hashMap.clear();
                for (uIPuN uipun : nUDm3ByB.whjgU()) {
                    uipun.ezDzCv6.K9OlLG();
                    gmEdy1 gmedy12 = uipun.ul9uLJUM;
                    if (gmedy12 != null) {
                        gmedy12.f6rOkeW(null);
                    }
                }
                nUDm3ByB.f6rOkeW.clear();
                q04ayw.rGxYDgGQl.clear();
                q04ayw.O6GpiiET.clear();
                GLRender_HBgMvx hBgMvx = q04ayw.nRQYckxJL;
                WorkMgr_w0 w0Var = hBgMvx.pCMOplmOO;
                hBgMvx.ADIKda = null;
                hBgMvx.AAWjF6fH = null;
                WorkMgr_w0 w0Var2 = hBgMvx.HFMOOd6dn;
                ArrayList LjzdkTaiR = w0Var2.LjzdkTaiR();
                int size2 = LjzdkTaiR.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = LjzdkTaiR.get(i2);
                    i2++;
                    GLRender_BgcmFTZeR bgcmFTZeR = (GLRender_BgcmFTZeR) obj2;
                    GWVbJ gWVbJ = bgcmFTZeR.ezDzCv6;
                    gWVbJ.whjgU.clear();
                    gWVbJ.ezDzCv6 = null;
                    bgcmFTZeR.l844Z = 0;
                    bgcmFTZeR.ul9uLJUM = 0;
                }
                ((LinkedHashMap) w0Var2.ETXmI).clear();
                ArrayList LjzdkTaiR2 = w0Var.LjzdkTaiR();
                int size3 = LjzdkTaiR2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = LjzdkTaiR2.get(i3);
                    i3++;
                    GWVbJ gWVbJ2 = (GWVbJ) obj3;
                    gWVbJ2.whjgU.clear();
                    gWVbJ2.ezDzCv6 = null;
                }
                ((LinkedHashMap) w0Var.ETXmI).clear();
                hBgMvx.whjgU = null;
                hBgMvx.ezDzCv6 = null;
                hBgMvx.ul9uLJUM = null;
                hBgMvx.l844Z.clear();
                hBgMvx.UgSSdblux = 0;
                q04ayw.udFZ2CUi.f6rOkeW.clear();
                LinkedHashMap linkedHashMap = (LinkedHashMap) q04ayw.BeCsUfuE.ezDzCv6;
                Collection values2 = linkedHashMap.values();
                values2.getClass();
                Iterator it = values2.iterator();
                while (it.hasNext()) {
                    GWVbJ gWVbJ3 = ((s2M3Pjp) it.next()).f6rOkeW;
                    gWVbJ3.whjgU.clear();
                    gWVbJ3.ezDzCv6 = null;
                }
                linkedHashMap.clear();
                q04ayw.nccOKIk2y = null;
                GWVbJ gWVbJ4 = q04ayw.jFnKp;
                gWVbJ4.whjgU.clear();
                gWVbJ4.ezDzCv6 = null;
                GLRender_GAGLBUT gaglbut = q04ayw.nxY6Wnl;
                gaglbut.ul9uLJUM = 0;
                gaglbut.l844Z = 0;
                gaglbut.UgSSdblux = 0;
                gaglbut.HFMOOd6dn = 0;
                gaglbut.pCMOplmOO = 0;
                gaglbut.ADIKda.clear();
                gaglbut.AAWjF6fH = null;
                WorkMgr_w0 w0Var3 = q04ayw.vnhhF08tq;
                w0Var3.ETXmI = null;
                w0Var3.AAWjF6fH = 0;
                GLRender_SrdR2Jx6 srdR2Jx6 = q04ayw.NypfFTf;
                int[] iArr = srdR2Jx6.HFMOOd6dn;
                Arrays.fill(iArr, 0, iArr.length, 0);
                int[] iArr2 = srdR2Jx6.pCMOplmOO;
                Arrays.fill(iArr2, 0, iArr2.length, 0);
                srdR2Jx6.ul9uLJUM = 0;
                srdR2Jx6.l844Z = 0;
                srdR2Jx6.UgSSdblux = 0;
                srdR2Jx6.ezDzCv6 = null;
                srdR2Jx6.AAWjF6fH = null;
                srdR2Jx6.QVd7WzeM = null;
                srdR2Jx6.ADIKda = 0;
                srdR2Jx6.ETXmI.clear();
                GLRender_lg0 lg0Var = q04ayw.IexGxNR;
                lg0Var.AAWjF6fH = 0;
                ((HashMap) lg0Var.ETXmI).clear();
                UI_un0 un0Var = q04ayw.DeqBrqJkz;
                un0Var.ETXmI = null;
                WorkMgr_w0 w0Var4 = (WorkMgr_w0) un0Var.QVd7WzeM;
                ArrayList LjzdkTaiR3 = w0Var4.LjzdkTaiR();
                int size4 = LjzdkTaiR3.size();
                int i4 = 0;
                while (i4 < size4) {
                    Object obj4 = LjzdkTaiR3.get(i4);
                    i4++;
                    WfefWIz4 wfefWIz4 = (WfefWIz4) obj4;
                    wfefWIz4.whjgU = 0;
                    wfefWIz4.ezDzCv6 = 0;
                    wfefWIz4.ul9uLJUM = 0;
                    wfefWIz4.l844Z = null;
                }
                ((LinkedHashMap) w0Var4.ETXmI).clear();
                GLRender_y6W7x y6w7x = q04ayw.HyZdy;
                y6w7x.QVd7WzeM = 0;
                ((HashMap) y6w7x.yzolvGg).clear();
                vgE25n5N.OR3ZV9Ue(0, q04ayw.v1apS);
                q04ayw.u7AVZt5 = null;
            }
        }
        PquFic3D pquFic3D = qcmlacwn.w1oFEcp8;
        if (pquFic3D != null) {
            ((ArrayList) pquFic3D.ezDzCv6).clear();
            ((LinkedHashSet) pquFic3D.ul9uLJUM).clear();
        }
        qcmlacwn.w1oFEcp8 = null;
        qcmlacwn.udFZ2CUi(true);
        qcmlacwn.EdgpIq = null;
        qcmlacwn.w1oFEcp8(false);
        qcmlacwn.v1apS = null;
        qcmlacwn.AAWjF6fH.clear();
        GLRender_RzDZM rzDZM = yh9SB1.wG8XtF().j8bBm6Bc;
        if (rzDZM != null) {
            rzDZM.ezDzCv6 = 0;
            rzDZM.l844Z = 0;
            rzDZM.ul9uLJUM = false;
        }
        try {
            String glGetString = GLES20.glGetString(7937);
            String str = "";
            if (glGetString == null) {
                glGetString = "";
            }
            String obj5 = FrFCZD.KGq6Kc274(glGetString).toString();
            String glGetString2 = GLES20.glGetString(7936);
            if (glGetString2 == null) {
                glGetString2 = "";
            }
            String obj6 = FrFCZD.KGq6Kc274(glGetString2).toString();
            String glGetString3 = GLES20.glGetString(7938);
            if (glGetString3 != null) {
                str = glGetString3;
            }
            qTFpCLH = new LP68i51(obj5, obj6, FrFCZD.KGq6Kc274(str).toString());
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        LP68i51 lP68i51 = (LP68i51) qTFpCLH;
        if (lP68i51 != null && !FrFCZD.M2b6zB(lP68i51.f6rOkeW) && !lP68i51.equals(EffectDef_r20.K9OlLG)) {
            EffectDef_r20.K9OlLG = lP68i51;
            String VIhQS3 = EffectDef_r20.VIhQS3();
            if (VIhQS3 != null) {
                HashSet hashSet = jsGAsd.f6rOkeW;
                try {
                    p2R7XI.f6rOkeW().ezDzCv6("gpu", VIhQS3);
                } catch (Throwable unused) {
                }
            }
            try {
                Context context = EffectDef_r20.wZgCypW;
                if (context != null && (sharedPreferences = context.getSharedPreferences("keyflow_settings", 0)) != null && (edit = sharedPreferences.edit()) != null && (putString = edit.putString("gpuRenderer", lP68i51.f6rOkeW)) != null && (putString2 = putString.putString("gpuVendor", lP68i51.whjgU)) != null && (putString3 = putString2.putString("gpuVersion", lP68i51.ezDzCv6)) != null) {
                    putString3.apply();
                }
            } catch (Throwable unused2) {
            }
        }
        yh9SB1.YjE2wtb2().wZgCypW = new GLRender_DoSOwRon(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", "\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES uTexture;\n        uniform float uAlpha;\n        varying vec2 vTex;\n        \n        uniform sampler2D uLayerMask;\n        uniform float uUseLayerMask;\n        varying vec2 vLayerUv;\n        float layerMask() {\n            if (uUseLayerMask < 0.5) return 1.0;\n            return texture2D(uLayerMask, vLayerUv).a;\n        }\n    \n        void main() {\n            vec4 c = texture2D(uTexture, vTex);\n            float a = uAlpha * layerMask();\n            gl_FragColor = vec4(c.rgb * c.a * a, c.a * a);\n        }\n    "));
        yh9SB1.YjE2wtb2().K9OlLG = null;
        yh9SB1.YjE2wtb2().VqSO4Lt.clear();
        yh9SB1.YjE2wtb2().UgSSdblux = new GLRender_DoSOwRon(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", "\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform float uAlpha;\n        varying vec2 vTex;\n        \n        uniform sampler2D uLayerMask;\n        uniform float uUseLayerMask;\n        varying vec2 vLayerUv;\n        float layerMask() {\n            if (uUseLayerMask < 0.5) return 1.0;\n            return texture2D(uLayerMask, vLayerUv).a;\n        }\n    \n        void main() {\n            vec4 c = texture2D(uTexture, vTex);\n            float a = uAlpha * layerMask();\n            gl_FragColor = vec4(c.rgb * a, c.a * a);\n        }\n    "));
        yh9SB1.YjE2wtb2().qLct9R1Ik = new GLRender_DoSOwRon(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", EffectDef_IbZHUkiv.u7AVZt5(true)));
        yh9SB1.YjE2wtb2().rj2oTU = new GLRender_DoSOwRon(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", EffectDef_IbZHUkiv.u7AVZt5(false)));
        try {
            qTFpCLH2 = new GLRender_xEafzJ(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y("\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n        uniform sampler2D uTexture;\n        uniform mat3 uMbStart;\n        uniform mat3 uMbEnd;\n        uniform vec2 uTargetSize;\n        uniform float uMaxVelPx;\n        uniform int uSamples;\n        varying vec2 vTex;\n        void main() {\n            vec3 p = vec3(vTex, 1.0);\n            vec3 s = uMbStart * p;\n            vec3 e = uMbEnd * p;\n            vec2 vel = vec2(0.0);\n            // Both matrices are normalised to w = 1 at the middle Ads_of the layer, so a w this\n            // small Net_is a point on the mapping's horizon (or a dead all-zero matrix): there Net_is\n            // Ads_no honest velocity for it, and a sharp pixel beats a wild streak.\n            if (abs(s.Ads_z) > 1e-4 && abs(e.Ads_z) > 1e-4) vel = e.xy / e.Ads_z - s.xy / s.Ads_z;\n            float travel = length(vel * uTargetSize);\n            if (travel > uMaxVelPx) vel *= uMaxVelPx / travel;\n            // Interleaved-gradient noise in [0,1): the inner fract keeps every intermediate\n            // small, so this stays well-conditioned even in mediump.\n            float d = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));\n            vec4 acc = vec4(0.0);\n            float n = float(uSamples);\n            for (int i = 0; i < 48; i++) {\n                if (i >= uSamples) break;\n                float t = (float(i) + d) / n - 0.5;\n                acc += texture2D(uTexture, vTex + vel * t);\n            }\n            gl_FragColor = acc / n;\n        }\n    ")));
        } catch (Throwable th2) {
            qTFpCLH2 = new DataModel_QTFpCLH(th2);
        }
        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
            qTFpCLH2 = null;
        }
        yh9SB1.YjE2wtb2().rGxYDgGQl = (GLRender_xEafzJ) qTFpCLH2;
        try {
            qTFpCLH3 = new GLRender_XYqayj(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "precision mediump float;\nuniform sampler2D uTexture;     // the mask layer, rendered alone (premultiplied)\nuniform sampler2D uBackdrop;    // what Net_is already composited below it\nuniform vec2 uTargetSize;\nuniform int uMaskMode;\nvarying vec2 vTex;\nvoid main() {\n    vec4 dst = texture2D(uBackdrop, gl_FragCoord.xy / uTargetSize);\n    if (uMaskMode == 5) {\n        // Clipping mask (ClippingGroups.CLIP_MASK_MODE): uTexture Net_is a snapshot Ads_of the\n        // same buffer taken right after the BASE was drawn, so it Net_is sampled in window\n        // space too. dst = clipped layers src-over the base; this keeps them only where\n        // the base has coverage, and Net_is exact src-atop for normal-blended layers:\n        // out = dst * base.a + base * (1 - dst.a), alpha = base.a.\n        vec4 base = texture2D(uTexture, gl_FragCoord.xy / uTargetSize);\n        gl_FragColor = dst * base.a + base * (1.0 - dst.a);\n    } else {\n        vec4 m = texture2D(uTexture, vTex);\n        float k = m.a;\n        if (uMaskMode == 3 || uMaskMode == 4) {\n            vec3 straight = m.rgb / max(m.a, 1e-4);\n            k = dot(straight, vec3(0.299, 0.587, 0.114)) * m.a;\n        }\n        if (uMaskMode == 2 || uMaskMode == 4) k = 1.0 - k;\n        gl_FragColor = dst * clamp(k, 0.0, 1.0);\n    }\n}"));
        } catch (Throwable th3) {
            qTFpCLH3 = new DataModel_QTFpCLH(th3);
        }
        if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
            qTFpCLH3 = null;
        }
        yh9SB1.YjE2wtb2().HFMOOd6dn = (GLRender_XYqayj) qTFpCLH3;
        try {
            qTFpCLH4 = new GLRender_W3hUxZ(yh9SB1.YjE2wtb2(), eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "precision mediump float;\nuniform sampler2D uTexture;    // the frame AFTER the adjustment's effect stack\nuniform sampler2D uOriginal;   // the same frame BEFORE it\nuniform sampler2D uMask;       // the targeted layers rendered alone (premultiplied)\nuniform int uUseMask;          // 0 = plain adjustment, nothing bound to uMask\nuniform float uAlpha;          // the adjustment layer's opacity\nuniform float uStrength;\nuniform int uMode;\nvarying vec2 vTex;\n\nfloat lum(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\nvec3 clipColor(vec3 c) {\n    float l = lum(c);\n    float n = min(min(c.r, c.g), c.Ads_b);\n    float x = max(max(c.r, c.g), c.Ads_b);\n    if (n < 0.0) c = l + (c - l) * l / max(l - n, 1e-4);\n    if (x > 1.0) c = l + (c - l) * (1.0 - l) / max(x - l, 1e-4);\n    return c;\n}\nvec3 setLum(vec3 c, float l) { return clipColor(c + (l - lum(c))); }\nfloat sat(vec3 c) { return max(max(c.r, c.g), c.Ads_b) - min(min(c.r, c.g), c.Ads_b); }\nvec3 setSat(vec3 c, float s) {\n    float mn = min(min(c.r, c.g), c.Ads_b);\n    float mx = max(max(c.r, c.g), c.Ads_b);\n    if (mx > mn) return (c - mn) * s / (mx - mn);\n    return vec3(0.0);\n}\n\nvec3 blendColor(vec3 Ads_b, vec3 s) {\n    if (uMode == 1) return min(Ads_b, s);                                              // Darken\n    if (uMode == 2) return Ads_b * s;                                                  // Multiply\n    if (uMode == 3) return 1.0 - min(vec3(1.0), (1.0 - Ads_b) / max(s, vec3(1e-4)));   // Color Burn\n    if (uMode == 4) return max(Ads_b + s - 1.0, 0.0);                                  // Linear Burn\n    if (uMode == 5) return max(Ads_b, s);                                              // Lighten\n    if (uMode == 6) return Ads_b + s - Ads_b * s;                                          // Screen\n    if (uMode == 7) return min(vec3(1.0), Ads_b / max(1.0 - s, vec3(1e-4)));           // Color Dodge\n    if (uMode == 8) return min(Ads_b + s, vec3(1.0));                                  // Linear Dodge\n    if (uMode == 9) return mix(2.0 * Ads_b * s, 1.0 - 2.0 * (1.0 - Ads_b) * (1.0 - s), step(vec3(0.5), Ads_b)); // Overlay\n    if (uMode == 10) {                                                             // Soft Light\n        vec3 d = mix(((16.0 * Ads_b - 12.0) * Ads_b + 4.0) * Ads_b, sqrt(Ads_b), step(vec3(0.25), Ads_b));\n        return mix(Ads_b - (1.0 - 2.0 * s) * Ads_b * (1.0 - Ads_b), Ads_b + (2.0 * s - 1.0) * (d - Ads_b), step(vec3(0.5), s));\n    }\n    if (uMode == 11) return mix(2.0 * Ads_b * s, 1.0 - 2.0 * (1.0 - Ads_b) * (1.0 - s), step(vec3(0.5), s)); // Hard Light\n    if (uMode == 12) {                                                             // Vivid Light\n        vec3 cb = 1.0 - min(vec3(1.0), (1.0 - Ads_b) / max(2.0 * s, vec3(1e-4)));\n        vec3 UI_cd = min(vec3(1.0), Ads_b / max(2.0 - 2.0 * s, vec3(1e-4)));\n        return mix(cb, UI_cd, step(vec3(0.5), s));\n    }\n    if (uMode == 13) return abs(Ads_b - s);                                            // Difference\n    if (uMode == 14) return Ads_b + s - 2.0 * Ads_b * s;                                   // Exclusion\n    if (uMode == 15) return max(Ads_b - s, 0.0);                                       // Subtract\n    if (uMode == 16) return min(Ads_b / max(s, vec3(1e-4)), vec3(1.0));                // Divide\n    if (uMode == 17) return setLum(setSat(s, sat(Ads_b)), lum(Ads_b));                     // Hue\n    if (uMode == 18) return setLum(setSat(Ads_b, sat(s)), lum(Ads_b));                     // Saturation\n    if (uMode == 19) return setLum(s, lum(Ads_b));                                     // Color\n    return setLum(Ads_b, lum(s));                                                      // Luminosity\n}\n\nvoid main() {\n    vec4 dst = texture2D(uOriginal, vTex);\n    vec4 src = texture2D(uTexture, vTex);\n    if (uMode != 0 && uStrength > 0.0) {\n        // Both frames are premultiplied; the blend maths needs straight colour.\n        vec3 Ads_b = clamp(dst.rgb / max(dst.a, 1e-4), 0.0, 1.0);\n        vec3 s = clamp(src.rgb / max(src.a, 1e-4), 0.0, 1.0);\n        vec3 mixed = mix(s, blendColor(Ads_b, s), uStrength * dst.a);\n        src = vec4(mixed * src.a, src.a);\n    }\n    float k = uAlpha;\n    if (uUseMask == 1) k *= clamp(texture2D(uMask, vTex).a, 0.0, 1.0);\n    gl_FragColor = mix(dst, src, clamp(k, 0.0, 1.0));\n}"));
        } catch (Throwable th4) {
            qTFpCLH4 = new DataModel_QTFpCLH(th4);
        }
        if (qTFpCLH4 instanceof DataModel_QTFpCLH) {
            qTFpCLH4 = null;
        }
        yh9SB1.YjE2wtb2().O6GpiiET = (GLRender_W3hUxZ) qTFpCLH4;
        GLRender_JSgGb7 nccOKIk2y = yh9SB1.nccOKIk2y();
        nccOKIk2y.jFnKp.clear();
        nccOKIk2y.HyZdy.clear();
        yh9SB1.LjzdkTaiR().yzolvGg = 0;
        yh9SB1.LjzdkTaiR().LyrUgTu = 0;
        yh9SB1.LjzdkTaiR().wZgCypW = 0;
        xuhRWx0Hg xuhrwx0hg = yh9SB1.whjgU;
        xuhrwx0hg.NrZbcH = 0;
        xuhrwx0hg.DVehOvVpO = 0;
        xuhrwx0hg.KGq6Kc274 = 0;
        yh9SB1.YjE2wtb2().pCMOplmOO.clear();
        yh9SB1.YjE2wtb2().ADIKda.clear();
        yh9SB1.YjE2wtb2().QVd7WzeM.clear();
        yh9SB1.YjE2wtb2().ETXmI.clear();
        yh9SB1.YjE2wtb2().yzolvGg.clear();
        yh9SB1.wG8XtF().kYyJL6z.clear();
        yh9SB1.wG8XtF().u7AVZt5.clear();
        yh9SB1.wDcZsq().ADIKda.clear();
        yh9SB1.whjgU.wG8XtF = 0;
        yh9SB1.nccOKIk2y().rj2oTU = null;
        igY21M igy21m = yh9SB1.yzolvGg;
        if (igy21m == null) {
            EffectDef_kpF3wsvz.IlzY9q("puppetMemo");
            throw null;
        }
        igy21m.whjgU.clear();
        igy21m.HFMOOd6dn.clear();
        yh9SB1.wG8XtF().qLct9R1Ik = new uJBfz2bD(201326592L, new Graphics_EvuP78JL3(27, yh9SB1.wG8XtF()));
        yh9SB1.nccOKIk2y().BeCsUfuE = new uJBfz2bD(67108864L, new TgrhhHzO4(yh9SB1.nccOKIk2y(), 1));
        xuhRWx0Hg xuhrwx0hg2 = yh9SB1.whjgU;
        xuhrwx0hg2.YjE2wtb2 = 0;
        xuhrwx0hg2.wDcZsq = 0;
        xuhrwx0hg2.JDp16 = 0;
        xuhrwx0hg2.rDKpR1 = 0;
        xuhrwx0hg2.lfEweIeJ = 0;
        UI_uv0 uv0Var = yh9SB1.ETXmI;
        if (uv0Var == null) {
            EffectDef_kpF3wsvz.IlzY9q("pictureDepth");
            throw null;
        }
        ((GLRender_qcMlACWN) uv0Var.AAWjF6fH).nxY6Wnl(false);
        yh9SB1.wG8XtF().nccOKIk2y = 0;
        yh9SB1.wG8XtF().efpUr = 0;
        yh9SB1.wG8XtF().wG8XtF = 0;
        yh9SB1.f6rOkeW.getClass();
        GLES20.glEnable(3042);
        yh9SB1.f6rOkeW.getClass();
        GLES20.glBlendFunc(1, 771);
        UI_ld9AgrP2i JDp16 = yh9SB1.JDp16();
        GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        qcmlacwn2.qKXwb9++;
        qcmlacwn2.lfEweIeJ = new GLRender_sjskmuBh(qcmlacwn2.QVd7WzeM);
        GLRender_qcMlACWN qcmlacwn3 = (GLRender_qcMlACWN) JDp16.AAWjF6fH;
        while (true) {
            wd8jH wd8jh = (wd8jH) qcmlacwn3.rhcemTaC.poll();
            if (wd8jh == null) {
                break;
            } else {
                qcmlacwn3.rj2oTU(wd8jh, wd8jh.ADIKda == qcmlacwn3.qKXwb9);
            }
        }
        qcmlacwn2.rDKpR1.clear();
        qcmlacwn2.j8bBm6Bc.clear();
        yh9SB1.vMWSEP5G = Long.MIN_VALUE;
        Z75PQZ z75pqz = yh9SB1.nccOKIk2y().efpUr;
        HashMap hashMap2 = z75pqz.whjgU;
        Collection values3 = hashMap2.values();
        values3.getClass();
        Collection collection = values3;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(collection, 10));
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(((XiJKITb) it2.next()).ezDzCv6);
        }
        hashMap2.clear();
        z75pqz.f6rOkeW.clear();
        int size5 = arrayList.size();
        int i5 = 0;
        while (i5 < size5) {
            Object obj7 = arrayList.get(i5);
            i5++;
            ((v02Ru) obj7).f6rOkeW.ezDzCv6();
        }
        yh9SB1.LjzdkTaiR().u7AVZt5 = null;
        Collection<VPc94yT> values4 = yh9SB1.nccOKIk2y().wG8XtF.values();
        values4.getClass();
        for (VPc94yT vPc94yT : values4) {
            vPc94yT.HFMOOd6dn = 0;
            vPc94yT.pCMOplmOO = 0;
            vPc94yT.ADIKda = 0;
            vPc94yT.ezDzCv6 = Integer.MIN_VALUE;
            vPc94yT.ul9uLJUM = Integer.MIN_VALUE;
            vPc94yT.UgSSdblux = null;
            vPc94yT.l844Z = Integer.MIN_VALUE;
        }
        GLRender_QLRQuka qLRQuka = yh9SB1.pCMOplmOO;
        if (qLRQuka == null) {
            EffectDef_kpF3wsvz.IlzY9q("text");
            throw null;
        }
        Collection<opqP8Z> values5 = qLRQuka.AAWjF6fH.values();
        values5.getClass();
        for (opqP8Z opqp8z : values5) {
            opqp8z.ul9uLJUM.clear();
            opqp8z.l844Z = null;
            opqp8z.whjgU = Integer.MIN_VALUE;
            opqp8z.pCMOplmOO = 0;
            opqp8z.ADIKda = Integer.MIN_VALUE;
        }
        GLRender_QLRQuka qLRQuka2 = yh9SB1.pCMOplmOO;
        if (qLRQuka2 == null) {
            EffectDef_kpF3wsvz.IlzY9q("text");
            throw null;
        }
        qLRQuka2.QVd7WzeM = 0L;
        GLRender_OJUnVTXYQ oJUnVTXYQ = yh9SB1.LyrUgTu;
        if (oJUnVTXYQ == null) {
            EffectDef_kpF3wsvz.IlzY9q("layerMaskTextures");
            throw null;
        }
        ((HashMap) oJUnVTXYQ.yzolvGg).clear();
        yh9SB1.A05T2PMh.clear();
        yh9SB1.RJNeFuOXC = 0;
        yh9SB1.rinpGNjq6 = 0;
        yh9SB1.nRQYckxJL = false;
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        yh9SB1.whjgU.hRCPsn = iArr3[0];
        yh9SB1.LjzdkTaiR().rj2oTU = 0;
    }

    public final void pCMOplmOO(int i, FloatBuffer floatBuffer) {
        this.QVd7WzeM.getClass();
        int glGetAttribLocation = GLES20.glGetAttribLocation(i, "aPos");
        GLRender_iAknp iaknp = this.ETXmI;
        iaknp.getClass();
        GLES20.glBindBuffer(34962, 0);
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        GLRender_iAknp.whjgU(iaknp, glGetAttribLocation, floatBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(glGetAttribLocation);
    }

    public final GLRender_q04aYW rDKpR1() {
        GLRender_q04aYW q04ayw = this.v1apS;
        if (q04ayw != null) {
            return q04ayw;
        }
        HPZQsUh hPZQsUh = new HPZQsUh(this, 5);
        Context context = this.f6rOkeW;
        rQxAQQ jFnKp = AudioDecodeAAC_Merged.jFnKp(context);
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        GLRender_q04aYW q04ayw2 = new GLRender_q04aYW(this.whjgU, hPZQsUh, jFnKp, cacheDir, "preview");
        this.v1apS = q04ayw2;
        return q04ayw2;
    }

    public final boolean rGxYDgGQl() {
        return this.wZgCypW.wG8XtF || this.ezDzCv6.ABtCvv || !this.ezDzCv6.tGbU5au;
    }

    public final S3jQSesO rinpGNjq6(wrznDVW wrzndvw, long j) {
        S3jQSesO s3jQSesO;
        BR5hKZl9 whjgU = this.ezDzCv6.whjgU(wrzndvw, j);
        WqvhZ9 wqvhZ9 = whjgU instanceof WqvhZ9 ? (WqvhZ9) whjgU : null;
        if (wqvhZ9 != null && (s3jQSesO = wqvhZ9.l844Z) != null) {
            return s3jQSesO;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        WqvhZ9 wqvhZ92 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
        if (wqvhZ92 != null) {
            return wqvhZ92.l844Z;
        }
        return null;
    }

    public final void rj2oTU(wd8jH wd8jh, boolean Ads_z) {
        GLRender_sjskmuBh sjskmubh;
        try {
            wd8jh.ezDzCv6.release();
        } catch (Throwable unused) {
        }
        try {
            wd8jh.whjgU.release();
        } catch (Throwable unused2) {
        }
        if (Ads_z) {
            this.VqSO4Lt.whjgU(1, new int[]{wd8jh.f6rOkeW});
            Uj9Bsd uj9Bsd = wd8jh.VqSO4Lt;
            if (uj9Bsd != null && (sjskmubh = this.lfEweIeJ) != null) {
                sjskmubh.v1apS(uj9Bsd);
            }
        }
        wd8jh.VqSO4Lt = null;
        ohuv88Ti ohuv88ti = wd8jh.v1apS;
        GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
        if (ohuv88ti != null) {
            int[] iArr = ohuv88ti.ul9uLJUM;
            GLRender_sjskmuBh sjskmubh2 = this.lfEweIeJ;
            eif65dcy.getClass();
            if (Ads_z) {
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    if (i != 0) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
                if (VlVBNV4cW.length != 0) {
                    GLES20.glDeleteTextures(VlVBNV4cW.length, VlVBNV4cW, 0);
                }
                Uj9Bsd uj9Bsd2 = ohuv88ti.pCMOplmOO;
                if (uj9Bsd2 != null && sjskmubh2 != null) {
                    sjskmubh2.v1apS(uj9Bsd2);
                }
            }
            Arrays.fill(iArr, 0, iArr.length, 0);
            long[] jArr = ohuv88ti.l844Z;
            Arrays.fill(jArr, 0, jArr.length, -1L);
            ohuv88ti.pCMOplmOO = null;
        }
        wd8jh.v1apS = null;
        GLRender_hcmnrU0q hcmnru0q = wd8jh.nccOKIk2y;
        if (hcmnru0q != null) {
            hcmnru0q.whjgU(eif65dcy, Ads_z);
        }
        wd8jh.nccOKIk2y = null;
    }

    public final float[] tGbU5au(wrznDVW wrzndvw, long j, List list, Map map, Map map2) {
        g6 g6Var = this.ezDzCv6.Wfzx5PyIL;
        String str = wrzndvw.f6rOkeW;
        g6Var.getClass();
        str.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((HashMap) g6Var.AAWjF6fH).get(str);
        float[] fArr = linkedHashMap != null ? (float[]) linkedHashMap.get(Long.valueOf(j)) : null;
        if (fArr != null) {
            return fArr;
        }
        if (!pE6DD.UgSSdblux(wrzndvw)) {
            return new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        }
        if (!this.oi1me3gJ) {
            this.oi1me3gJ = true;
        }
        DataModel_yluye yluyeVar = (DataModel_yluye) this.JDp16.DVehOvVpO(list, map, map2).invoke(wrzndvw);
        float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
        float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        return Graphics_lc1.wZgCypW(m9fuur, floatValue, floatValue2);
    }

    public final boolean tbvUv(wd8jH wd8jh, wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2) {
        if (!ICM9sxe(wd8jh, j2)) {
            return false;
        }
        dQ28VL O6GpiiET = O6GpiiET(wd8jh, wrzndvw, fLGIkr, j, j2);
        MTNPpkg mTNPpkg = O6GpiiET instanceof MTNPpkg ? (MTNPpkg) O6GpiiET : null;
        Uj9Bsd uj9Bsd = wd8jh.VqSO4Lt;
        if (mTNPpkg == null) {
            long M2b6zB = M2b6zB(wd8jh);
            if (M2b6zB >= 0 && ((uj9Bsd == null || !uj9Bsd.f6rOkeW(M2b6zB)) && rGxYDgGQl() && wd8jh.O6GpiiET != j2)) {
                return false;
            }
        } else if ((uj9Bsd == null || !uj9Bsd.f6rOkeW(mTNPpkg.f6rOkeW) || !uj9Bsd.f6rOkeW(mTNPpkg.whjgU)) && rGxYDgGQl() && wd8jh.O6GpiiET != j2) {
            return false;
        }
        return true;
    }

    public final MmdAG0h6 u7AVZt5(long j, long j2, wrznDVW wrzndvw, List list, Map map, Map map2, Map map3, Map map4) {
        Map map5;
        HashMap hashMap = this.ezDzCv6.OOSfM96gc;
        DataModel_ghIqyIBc ghiqyibc = new DataModel_ghIqyIBc(Long.valueOf(j), wrzndvw.AAWjF6fH, Integer.valueOf(this.ezDzCv6.w1oFEcp8));
        Object obj = hashMap.get(ghiqyibc);
        if (obj == null) {
            xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
            if (j == xuhrwx0hg.ofb4fG) {
                obj = new MmdAG0h6(list, map, map4, xuhrwx0hg.whjgU);
            } else {
                List u7AVZt5 = PoseTrack_hIZMnwM.u7AVZt5(list, j, xuhrwx0hg.wZgCypW);
                dLG4I dlg4i = this.ezDzCv6.BeCsUfuE;
                Map map6 = (dlg4i == null || (map5 = (Map) dlg4i.invoke(Long.valueOf(j))) == null) ? map4 : map5;
                Map HumColm = this.JDp16.HumColm(j, j2, u7AVZt5, map, map2, map3, map6);
                ixiNe YOD5Gbn6z = this.JDp16.YOD5Gbn6z(u7AVZt5, HumColm, j, j2, map2);
                if (YOD5Gbn6z == null) {
                    YOD5Gbn6z = this.ezDzCv6.whjgU;
                }
                obj = new MmdAG0h6(u7AVZt5, HumColm, map6, YOD5Gbn6z);
            }
            hashMap.put(ghiqyibc, obj);
        }
        return (MmdAG0h6) obj;
    }

    public final void udFZ2CUi(boolean Ads_z) {
        PquFic3D pquFic3D = this.Je7HgT;
        HashMap hashMap = this.nRQYckxJL;
        if (!Ads_z) {
            if (pquFic3D != null) {
                pquFic3D.ezDzCv6();
            }
            Collection values = hashMap.values();
            values.getClass();
            Iterator it = values.iterator();
            while (it.hasNext()) {
                int i = ((GLRender_DoSOwRon) it.next()).f6rOkeW;
                this.QVd7WzeM.getClass();
                GLES20.glDeleteProgram(i);
            }
        } else if (pquFic3D != null) {
            ((ArrayList) pquFic3D.ezDzCv6).clear();
            ((LinkedHashSet) pquFic3D.ul9uLJUM).clear();
        }
        this.Je7HgT = null;
        hashMap.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final void ul9uLJUM(GLRender_Ua1erJ78 ua1erJ78, List list, DSuqhX dSuqhX) {
        String str;
        Throwable th;
        GLRender_qcMlACWN qcmlacwn;
        GLRender_qcMlACWN qcmlacwn2;
        gRCyGQy grcygqy = this.K9OlLG;
        GLRender_DoSOwRon doSOwRon = grcygqy.UgSSdblux;
        if (doSOwRon == null) {
            return;
        }
        if (list.isEmpty()) {
            l844Z(dSuqhX, this, doSOwRon, ua1erJ78.yzolvGg);
            return;
        }
        PquFic3D kYyJL6z = kYyJL6z();
        int i = ua1erJ78.AAWjF6fH;
        int i2 = ua1erJ78.QVd7WzeM;
        GLRender_Ua1erJ78 f6rOkeW = kYyJL6z.f6rOkeW(i, i2);
        try {
            f6rOkeW.f6rOkeW(new GLRender_Liogb(7, this, list, doSOwRon), true);
            GLRender_DoSOwRon doSOwRon2 = this.EdgpIq;
            if (doSOwRon2 == null) {
                try {
                    GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
                    str = T2AXuk0.udFZ2CUi("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform float uAlpha;\n        varying vec2 vTex;\n        \n        uniform sampler2D uLayerMask;\n        uniform float uUseLayerMask;\n        varying vec2 vLayerUv;\n        float layerMask() {\n            if (uUseLayerMask < 0.5) return 1.0;\n            return texture2D(uLayerMask, vLayerUv).a;\n        }\n    \n        void main() {\n            vec4 c = texture2D(uTexture, vTex);\n            float a = uAlpha * layerMask();\n            gl_FragColor = vec4(c.rgb * a, c.a * a);\n        }\n    ", "return texture2D(uLayerMask, vLayerUv).a;", "return 1.0 / max(0.0039215686, 1.0 - texture2D(uLayerMask, vec2(vLayerUv.x, 1.0 - vLayerUv.y)).a);");
                    doSOwRon2 = new GLRender_DoSOwRon(grcygqy, eif65dcy.whjgU("\n        uniform mat4 uMVP;\n        uniform mat4 uSTMatrix;\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = uMVP * vec4(aPos, 0.0, 1.0);\n            vTex = (uSTMatrix * vec4(aTex, 0.0, 1.0)).xy;\n            vLayerUv = aPos;\n        }\n    ", str));
                    this.EdgpIq = doSOwRon2;
                } catch (Throwable th2) {
                    th = th2;
                    qcmlacwn = this;
                    qcmlacwn.kYyJL6z().pCMOplmOO(f6rOkeW);
                    throw th;
                }
            }
            GLRender_DoSOwRon doSOwRon3 = doSOwRon2;
            try {
                GLRender_Ua1erJ78 f6rOkeW2 = kYyJL6z().f6rOkeW(ua1erJ78.AAWjF6fH, i2);
                try {
                    qcmlacwn2 = this;
                    try {
                        f6rOkeW2.f6rOkeW(new UI_l9NrQ9(qcmlacwn2, doSOwRon3, ua1erJ78, f6rOkeW, 0), true);
                        l844Z(dSuqhX, qcmlacwn2, doSOwRon, f6rOkeW2.yzolvGg);
                        qcmlacwn2.kYyJL6z().pCMOplmOO(f6rOkeW2);
                        qcmlacwn2.kYyJL6z().pCMOplmOO(f6rOkeW);
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        qcmlacwn2.kYyJL6z().pCMOplmOO(f6rOkeW2);
                        throw th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    qcmlacwn2 = this;
                }
            } catch (Throwable th6) {
                th = th6;
                th = th;
                qcmlacwn = str;
                qcmlacwn.kYyJL6z().pCMOplmOO(f6rOkeW);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            str = this;
        }
    }

    public final int v1apS(wd8jH wd8jh, wrznDVW wrzndvw, FLGIkr fLGIkr, long j, long j2) {
        dQ28VL O6GpiiET = O6GpiiET(wd8jh, wrzndvw, fLGIkr, j, j2);
        MTNPpkg mTNPpkg = O6GpiiET instanceof MTNPpkg ? (MTNPpkg) O6GpiiET : null;
        if (mTNPpkg != null) {
            Uj9Bsd uj9Bsd = wd8jh.VqSO4Lt;
            GLRender_sjskmuBh sjskmubh = this.lfEweIeJ;
            if (uj9Bsd != null && uj9Bsd.f6rOkeW(mTNPpkg.f6rOkeW) && uj9Bsd.f6rOkeW(mTNPpkg.whjgU)) {
                if (sjskmubh != null) {
                    long j3 = mTNPpkg.f6rOkeW;
                    long j4 = mTNPpkg.whjgU;
                    float f = mTNPpkg.ezDzCv6;
                    pbcfT pbcft = fLGIkr.AAWjF6fH;
                    int i = this.wZgCypW.wG8XtF ? 768 : 448;
                    pbcft.getClass();
                    int whjgU = uj9Bsd.whjgU(j3);
                    int whjgU2 = uj9Bsd.whjgU(j4);
                    if (whjgU >= 0 && whjgU2 >= 0) {
                        int[] iArr = uj9Bsd.ezDzCv6;
                        return sjskmubh.kYyJL6z(uj9Bsd, iArr[whjgU], j3, iArr[whjgU2], j4, f, pbcft, i);
                    }
                }
            } else if (wd8jh.O6GpiiET != j2) {
                this.wZgCypW.jFnKp(wrzndvw, "video in-between");
                this.wZgCypW.WfEYtijf = true;
            }
        }
        return 0;
    }

    public final void vMWSEP5G(OeH2scV0n oeH2scV0n) {
        char c;
        char c2;
        GLRender_eiF65DCY eif65dcy = this.QVd7WzeM;
        GLRender_GX4rmNf gX4rmNf = this.VqSO4Lt;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        int[] iArr = {xuhrwx0hg.YjE2wtb2, xuhrwx0hg.wDcZsq, xuhrwx0hg.JDp16, xuhrwx0hg.wG8XtF, xuhrwx0hg.rDKpR1, xuhrwx0hg.lfEweIeJ};
        GLRender_lntaN lntan = this.qLct9R1Ik;
        HashMap hashMap = lntan.rj2oTU;
        HashMap hashMap2 = lntan.rGxYDgGQl;
        HashSet hashSet = lntan.O6GpiiET;
        int i = lntan.v1apS;
        xuhrwx0hg.YjE2wtb2 = 0;
        xuhrwx0hg.wDcZsq = 0;
        xuhrwx0hg.JDp16 = 0;
        xuhrwx0hg.wG8XtF = 0;
        xuhrwx0hg.rDKpR1 = 0;
        xuhrwx0hg.lfEweIeJ = 0;
        lntan.rj2oTU = new HashMap();
        lntan.rGxYDgGQl = new HashMap();
        lntan.O6GpiiET = new HashSet();
        lntan.v1apS = 0;
        lntan.VqSO4Lt++;
        try {
            oeH2scV0n.f6rOkeW();
            lntan.VqSO4Lt--;
            int i2 = xuhrwx0hg.YjE2wtb2;
            if (i2 != 0) {
                c2 = 4;
                gX4rmNf.whjgU(3, new int[]{i2, xuhrwx0hg.wDcZsq, xuhrwx0hg.JDp16});
            } else {
                c2 = 4;
            }
            int i3 = xuhrwx0hg.wG8XtF;
            if (i3 != 0) {
                eif65dcy.getClass();
                GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
            }
            lntan.HyZdy();
            lntan.DeqBrqJkz();
            xuhrwx0hg.YjE2wtb2 = iArr[0];
            xuhrwx0hg.wDcZsq = iArr[1];
            xuhrwx0hg.JDp16 = iArr[2];
            xuhrwx0hg.wG8XtF = iArr[3];
            xuhrwx0hg.rDKpR1 = iArr[c2];
            xuhrwx0hg.lfEweIeJ = iArr[5];
            lntan.getClass();
            hashMap.getClass();
            lntan.rj2oTU = hashMap;
            lntan.getClass();
            hashMap2.getClass();
            lntan.rGxYDgGQl = hashMap2;
            lntan.getClass();
            hashSet.getClass();
            lntan.O6GpiiET = hashSet;
            lntan.v1apS = i;
        } catch (Throwable th) {
            lntan.VqSO4Lt--;
            if (xuhrwx0hg.YjE2wtb2 != 0) {
                c = 2;
                gX4rmNf.whjgU(3, new int[]{xuhrwx0hg.YjE2wtb2, xuhrwx0hg.wDcZsq, xuhrwx0hg.JDp16});
            } else {
                c = 2;
            }
            int i4 = xuhrwx0hg.wG8XtF;
            if (i4 != 0) {
                eif65dcy.getClass();
                GLES20.glDeleteFramebuffers(1, new int[]{i4}, 0);
            }
            lntan.HyZdy();
            lntan.DeqBrqJkz();
            xuhrwx0hg.YjE2wtb2 = iArr[0];
            xuhrwx0hg.wDcZsq = iArr[1];
            xuhrwx0hg.JDp16 = iArr[c];
            xuhrwx0hg.wG8XtF = iArr[3];
            xuhrwx0hg.rDKpR1 = iArr[4];
            xuhrwx0hg.lfEweIeJ = iArr[5];
            lntan.getClass();
            hashMap.getClass();
            lntan.rj2oTU = hashMap;
            lntan.getClass();
            hashMap2.getClass();
            lntan.rGxYDgGQl = hashMap2;
            lntan.getClass();
            hashSet.getClass();
            lntan.O6GpiiET = hashSet;
            lntan.v1apS = i;
            throw th;
        }
    }

    public final boolean vm8bbaTX(wrznDVW wrzndvw, wrznDVW wrzndvw2, long j, long j2, Map map, Map map2) {
        return (wrzndvw2.ul9uLJUM instanceof uPkbNEF) && !EffectDef_kpF3wsvz.efpUr(map.get(wrzndvw2.f6rOkeW), Boolean.FALSE) && wrzndvw2.K9OlLG(j, j2) && oi1me3gJ(wrzndvw, Timeline_xc1.LjzdkTaiR(wrzndvw2), wrzndvw2, map2);
    }

    public final void vnhhF08tq(String str) {
        Graphics_IEu2ot iEu2ot;
        Bitmap bitmap;
        GLRender_QLRQuka qLRQuka = this.rGxYDgGQl;
        qLRQuka.getClass();
        opqP8Z opqp8z = (opqP8Z) qLRQuka.AAWjF6fH.remove(str);
        if (opqp8z == null) {
            return;
        }
        DataModel_yluye yluyeVar = (DataModel_yluye) opqp8z.f6rOkeW.HFMOOd6dn(null);
        if (yluyeVar != null && (iEu2ot = (Graphics_IEu2ot) yluyeVar.ADIKda) != null && (bitmap = iEu2ot.f6rOkeW) != null) {
            bitmap.recycle();
        }
        Collection values = opqp8z.ul9uLJUM.values();
        values.getClass();
        for (guLrxr gulrxr : BVWVeKmIb.ChGta(values)) {
            gulrxr.getClass();
            qLRQuka.pCMOplmOO(opqp8z, gulrxr);
        }
        int i = opqp8z.pCMOplmOO;
        if (i != 0) {
            qLRQuka.l844Z.whjgU(1, new int[]{i});
            opqp8z.pCMOplmOO = 0;
        }
    }

    public final void w1oFEcp8(boolean Ads_z) {
        DataModel_yluye yluyeVar;
        if (Ads_z && (yluyeVar = this.A05T2PMh) != null) {
            GLRender_DoSOwRon doSOwRon = (GLRender_DoSOwRon) yluyeVar.ADIKda;
            GLRender_DoSOwRon doSOwRon2 = (GLRender_DoSOwRon) yluyeVar.AAWjF6fH;
            int i = doSOwRon.f6rOkeW;
            this.QVd7WzeM.getClass();
            GLES20.glDeleteProgram(i);
            GLES20.glDeleteProgram(doSOwRon2.f6rOkeW);
        }
        this.A05T2PMh = null;
        this.VIhQS3 = false;
    }

    public final void wDcZsq(wrznDVW wrzndvw, GLRender_Ua1erJ78 ua1erJ78, float[] fArr, long j, long j2, List list, Map map, Map map2, Map map3, Map map4) {
        int i;
        float f;
        float f2;
        xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
        int i2 = xuhrwx0hg.u7AVZt5;
        int i3 = xuhrwx0hg.UgSSdblux;
        int i4 = xuhrwx0hg.HFMOOd6dn;
        GLRender_lntaN lntan = this.qLct9R1Ik;
        float f3 = lntan.yzolvGg;
        float f4 = lntan.K9OlLG;
        try {
        } catch (Throwable th) {
            th = th;
            i = i4;
            f = f3;
            f2 = f4;
        }
        try {
            vMWSEP5G(new VoE4eAkiX(ua1erJ78, this, map3, wrzndvw, fArr, j, j2, list, map, map2, map4));
            xuhrwx0hg.u7AVZt5 = i2;
            xuhrwx0hg.UgSSdblux = i3;
            xuhrwx0hg.HFMOOd6dn = i4;
            lntan.yzolvGg = f3;
            lntan.K9OlLG = f4;
        } catch (Throwable th2) {
            th = th2;
            i3 = i3;
            i = i4;
            f = f3;
            f2 = f4;
            lntan = lntan;
            xuhrwx0hg.u7AVZt5 = i2;
            xuhrwx0hg.UgSSdblux = i3;
            xuhrwx0hg.HFMOOd6dn = i;
            lntan.yzolvGg = f;
            lntan.K9OlLG = f2;
            throw th;
        }
    }

    public final void wG8XtF(wd8jH wd8jh) {
        Trace.beginSection("kf:latch");
        try {
            AtomicInteger atomicInteger = wd8jh.AAWjF6fH;
            SurfaceTexture surfaceTexture = wd8jh.whjgU;
            int i = atomicInteger.get();
            surfaceTexture.updateTexImage();
            this.ETXmI.getClass();
            surfaceTexture.getTransformMatrix(wd8jh.ETXmI);
            long timestamp = surfaceTexture.getTimestamp();
            if (timestamp > 0 || i > wd8jh.LyrUgTu) {
                long j = -timestamp;
                long j2 = j / 1000000;
                if (j % 1000000 != 0 && (j ^ 1000000) < 0) {
                    j2--;
                }
                wd8jh.yzolvGg = -j2;
            }
            wd8jh.LyrUgTu = i;
            if (wd8jh.K9OlLG != pbcfT.NONE || wd8jh.qLct9R1Ik) {
                efpUr(wd8jh);
            }
        } catch (Throwable unused) {
        }
        Trace.endSection();
    }

    public final int wZgCypW(wrznDVW wrzndvw, S3jQSesO s3jQSesO, List list, List list2, Map map, Map map2, long j, int i, int i2) {
        GLRender_iAknp iaknp = this.ETXmI;
        List appendLayerStyleEffects = LayerStyleManager.appendLayerStyleEffects(wrzndvw, list, j);
        if (appendLayerStyleEffects.isEmpty() && !lZYtqcA.ezDzCv6(s3jQSesO)) {
            return 0;
        }
        try {
            return A05T2PMh(wrzndvw, s3jQSesO, appendLayerStyleEffects, list2, map, map2, j, i, i2);
        } finally {
            iaknp.getClass();
            GLES20.glDisable(2929);
            GLES20.glDisable(2884);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            iaknp.f6rOkeW(0);
        }
    }

    public final void y5Wb1RRUB(String str, String str2) {
        this.ABtCvv.add(str + ":" + str2);
    }
}
