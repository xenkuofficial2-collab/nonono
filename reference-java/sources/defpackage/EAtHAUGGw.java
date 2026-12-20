package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class EAtHAUGGw extends Thread {
    public final Object AAWjF6fH;
    public final Context ADIKda;
    public int ETXmI;
    public boolean K9OlLG;
    public volatile w3ntnzMd LjzdkTaiR;
    public boolean LyrUgTu;
    public volatile float O6GpiiET;
    public SurfaceTexture QVd7WzeM;
    public boolean VqSO4Lt;
    public volatile boolean kYyJL6z;
    public final Handler nccOKIk2y;
    public volatile PoseTrack_gUo9vfan qLct9R1Ik;
    public volatile PoseTrack_GLtgT5Hin rGxYDgGQl;
    public volatile Rm7UYhg rj2oTU;
    public volatile boolean u7AVZt5;
    public volatile dLG4I v1apS;
    public boolean wZgCypW;
    public int yzolvGg;

    public EAtHAUGGw(Context context) {
        super("edit3d-gl");
        this.ADIKda = context;
        this.AAWjF6fH = new Object();
        this.wZgCypW = true;
        this.rj2oTU = new Rm7UYhg();
        this.rGxYDgGQl = new PoseTrack_GLtgT5Hin();
        this.O6GpiiET = 1.0f;
        this.LjzdkTaiR = w3ntnzMd.ADIKda;
        this.nccOKIk2y = new Handler(Looper.getMainLooper());
    }

    public static final void ezDzCv6(DataModel_EyVXRY eyVXRY, DataModel_EyVXRY eyVXRY2, DataModel_EyVXRY eyVXRY3, DataModel_EyVXRY eyVXRY4, EAtHAUGGw eAtHAUGGw) {
        if (!EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_SURFACE)) {
            EGLDisplay eGLDisplay = (EGLDisplay) eyVXRY2.ADIKda;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface((EGLDisplay) eyVXRY2.ADIKda, (EGLSurface) eyVXRY.ADIKda);
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            eGLSurface2.getClass();
            eyVXRY.ADIKda = eGLSurface2;
        }
        Surface surface = (Surface) eyVXRY3.ADIKda;
        if (surface != null) {
            surface.release();
        }
        eyVXRY3.ADIKda = null;
        eyVXRY4.ADIKda = null;
        synchronized (eAtHAUGGw.AAWjF6fH) {
            eAtHAUGGw.wZgCypW = true;
            eAtHAUGGw.AAWjF6fH.notifyAll();
        }
    }

    public final void f6rOkeW(w3ntnzMd w3ntnzmd) {
        if (this.LjzdkTaiR == w3ntnzmd) {
            return;
        }
        this.LjzdkTaiR = w3ntnzmd;
        this.nccOKIk2y.post(new Graphics_gSRIzyH7(this, 11, w3ntnzmd));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:2|3)|(2:8|(6:10|(1:12)|13|(1:15)|16|(2:18|19)(1:21))(12:22|23|(4:24|25|9d|(6:(1:40)|(2:46|(3:48|(2:53|(1:55)(4:56|124|61|(14:(2:66|67)(1:153)|68|69|(3:71|72|73)(1:147)|74|75|76|77|(1:79)(2:85|(1:87)(1:88))|80|(1:82)|83|84|45)))|158)(3:159|(1:161)|(14:(0)(0)|68|69|(0)(0)|74|75|76|77|(0)(0)|80|(0)|83|84|45)))|42|43|44|45)(1:162))|163|(1:165)|(1:167)|169|(1:171)|172|(1:174)|103|104))|187|188|(1:190)|192|(1:194)|195|(1:197)|103|104|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb A[Catch: Exception -> 0x02ce, TryCatch #0 {Exception -> 0x02ce, blocks: (B:109:0x02b1, B:111:0x02bb, B:113:0x02cb), top: B:108:0x02b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02cb A[Catch: Exception -> 0x02ce, TRY_LEAVE, TryCatch #0 {Exception -> 0x02ce, blocks: (B:109:0x02b1, B:111:0x02bb, B:113:0x02cb), top: B:108:0x02b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027e A[Catch: Exception -> 0x0291, TryCatch #9 {Exception -> 0x0291, blocks: (B:125:0x0274, B:127:0x027e, B:129:0x028e), top: B:124:0x0274 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028e A[Catch: Exception -> 0x0291, TRY_LEAVE, TryCatch #9 {Exception -> 0x0291, blocks: (B:125:0x0274, B:127:0x027e, B:129:0x028e), top: B:124:0x0274 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014c A[Catch: all -> 0x00c8, Exception -> 0x00ce, InterruptedException -> 0x00d3, TRY_LEAVE, TryCatch #18 {InterruptedException -> 0x00d3, Exception -> 0x00ce, all -> 0x00c8, blocks: (B:25:0x009b, B:26:0x009d, B:35:0x00bb, B:38:0x00c0, B:40:0x00c4, B:46:0x00df, B:48:0x00e9, B:50:0x00fe, B:53:0x0107, B:55:0x0111, B:56:0x011c, B:57:0x0124, B:60:0x0127, B:66:0x014c, B:156:0x012a, B:157:0x012b, B:158:0x012c, B:159:0x0130, B:161:0x0141, B:180:0x0237, B:181:0x0238), top: B:24:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ba A[Catch: all -> 0x01bd, Exception -> 0x01c3, InterruptedException -> 0x01c8, TryCatch #15 {InterruptedException -> 0x01c8, Exception -> 0x01c3, all -> 0x01bd, blocks: (B:77:0x01b4, B:79:0x01ba, B:80:0x01d6, B:82:0x01e7, B:85:0x01cd, B:87:0x01d1, B:88:0x01d4), top: B:76:0x01b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e7 A[Catch: all -> 0x01bd, Exception -> 0x01c3, InterruptedException -> 0x01c8, TRY_LEAVE, TryCatch #15 {InterruptedException -> 0x01c8, Exception -> 0x01c3, all -> 0x01bd, blocks: (B:77:0x01b4, B:79:0x01ba, B:80:0x01d6, B:82:0x01e7, B:85:0x01cd, B:87:0x01d1, B:88:0x01d4), top: B:76:0x01b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cd A[Catch: all -> 0x01bd, Exception -> 0x01c3, InterruptedException -> 0x01c8, TryCatch #15 {InterruptedException -> 0x01c8, Exception -> 0x01c3, all -> 0x01bd, blocks: (B:77:0x01b4, B:79:0x01ba, B:80:0x01d6, B:82:0x01e7, B:85:0x01cd, B:87:0x01d1, B:88:0x01d4), top: B:76:0x01b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02f5 A[Catch: Exception -> 0x0308, TryCatch #15 {Exception -> 0x0308, blocks: (B:92:0x02eb, B:94:0x02f5, B:96:0x0305), top: B:91:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0305 A[Catch: Exception -> 0x0308, TRY_LEAVE, TryCatch #15 {Exception -> 0x0308, blocks: (B:92:0x02eb, B:94:0x02f5, B:96:0x0305), top: B:91:0x02eb }] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EGLDisplay eglGetDisplay;
        int[] iArr;
        boolean Ads_z;
        boolean z2;
        SurfaceTexture surfaceTexture;
        int i;
        int i2;
        int i3;
        int i4;
        EGLConfig eGLConfig;
        boolean z3;
        GLRender_A1FpYw3H5 a1FpYw3H5;
        boolean Ads_z4;
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        eGLDisplay.getClass();
        eyVXRY.ADIKda = eGLDisplay;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        eGLContext.getClass();
        DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        eGLSurface.getClass();
        eyVXRY2.ADIKda = eGLSurface;
        DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
        DataModel_EyVXRY eyVXRY4 = new DataModel_EyVXRY();
        boolean z5 = 0;
        GLRender_A1FpYw3H5 a1FpYw3H52 = null;
        try {
            eglGetDisplay = EGL14.eglGetDisplay(0);
            eglGetDisplay.getClass();
            eyVXRY.ADIKda = eglGetDisplay;
            iArr = new int[2];
        } catch (InterruptedException unused) {
        } catch (Exception unused2) {
        } catch (Throwable th) {
            th = th;
        }
        if (!eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY) && EGL14.eglInitialize((EGLDisplay) eyVXRY.ADIKda, iArr, 0, iArr, 1)) {
            FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
            MediaCodec_khwFzL whjgU = GLRender_yePm35I.whjgU((EGLDisplay) eyVXRY.ADIKda, new int[0]);
            if (whjgU == null) {
                if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                    EGLDisplay eGLDisplay2 = (EGLDisplay) eyVXRY.ADIKda;
                    EGLSurface eGLSurface2 = (EGLSurface) eyVXRY2.ADIKda;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface2, eGLSurface2, eGLContext);
                }
                ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                    EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                }
                if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                    return;
                }
                EGL14.eglReleaseThread();
                return;
            }
            EGLConfig eGLConfig2 = (EGLConfig) whjgU.AAWjF6fH;
            EGLContext eGLContext2 = (EGLContext) whjgU.QVd7WzeM;
            GLRender_A1FpYw3H5 a1FpYw3H53 = null;
            while (true) {
                try {
                    synchronized (this.AAWjF6fH) {
                        while (true) {
                            try {
                                Ads_z = this.VqSO4Lt;
                                if (Ads_z || this.K9OlLG) {
                                    break;
                                } else {
                                    this.AAWjF6fH.wait();
                                }
                            } finally {
                            }
                        }
                        this.K9OlLG = z5;
                        z2 = this.LyrUgTu;
                        this.LyrUgTu = z5;
                        surfaceTexture = this.QVd7WzeM;
                        i = this.ETXmI;
                        i2 = this.yzolvGg;
                    }
                    if (Ads_z) {
                        try {
                            break;
                        } catch (Exception unused3) {
                        }
                    } else {
                        if (z2 && eyVXRY4.ADIKda != surfaceTexture) {
                            ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                        }
                        if (surfaceTexture != null) {
                            if (EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                Surface surface = new Surface(surfaceTexture);
                                EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface((EGLDisplay) eyVXRY.ADIKda, eGLConfig2, surface, new int[]{12344}, z5);
                                if (eglCreateWindowSurface != null && !eglCreateWindowSurface.equals(EGL14.EGL_NO_SURFACE)) {
                                    if (EGL14.eglMakeCurrent((EGLDisplay) eyVXRY.ADIKda, eglCreateWindowSurface, eglCreateWindowSurface, eGLContext2)) {
                                        eyVXRY3.ADIKda = surface;
                                        eyVXRY2.ADIKda = eglCreateWindowSurface;
                                        eyVXRY4.ADIKda = surfaceTexture;
                                        synchronized (this.AAWjF6fH) {
                                            this.wZgCypW = z5;
                                        }
                                        if (i > 0 && i2 > 0) {
                                            if (a1FpYw3H53 != null) {
                                                i3 = i;
                                                eGLConfig = eGLConfig2;
                                                i4 = i2;
                                                a1FpYw3H52 = new GLRender_A1FpYw3H5(this.ADIKda, new UI_PxYfQ(0, this, EAtHAUGGw.class, "requestRender", "requestRender()V", 0, 0, 2), new GLRender_Bf9bOH(14, this));
                                            } else {
                                                i3 = i;
                                                i4 = i2;
                                                eGLConfig = eGLConfig2;
                                                a1FpYw3H52 = a1FpYw3H53;
                                            }
                                            try {
                                                if (this.u7AVZt5) {
                                                    z3 = false;
                                                } else {
                                                    z3 = false;
                                                    try {
                                                        this.u7AVZt5 = false;
                                                        this.kYyJL6z = false;
                                                        a1FpYw3H52.f6rOkeW.Nz1TwXGk();
                                                    } catch (InterruptedException unused4) {
                                                        eGLContext = eGLContext2;
                                                        try {
                                                            if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                                            }
                                                            if (a1FpYw3H52 != null) {
                                                            }
                                                        } catch (Exception unused5) {
                                                        }
                                                        ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                                        }
                                                        if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                                        }
                                                        EGL14.eglReleaseThread();
                                                    } catch (Exception unused6) {
                                                        eGLContext = eGLContext2;
                                                        try {
                                                            if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                                            }
                                                            if (a1FpYw3H52 != null) {
                                                            }
                                                        } catch (Exception unused7) {
                                                        }
                                                        ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                                        }
                                                        if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                                        }
                                                        EGL14.eglReleaseThread();
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        eGLContext = eGLContext2;
                                                        try {
                                                            if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                                            }
                                                            if (a1FpYw3H52 != null) {
                                                            }
                                                        } catch (Exception unused8) {
                                                        }
                                                        ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                                        }
                                                        if (!EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                                        }
                                                    }
                                                }
                                                a1FpYw3H5 = a1FpYw3H52;
                                                try {
                                                    f6rOkeW(!a1FpYw3H5.f6rOkeW(i3, i4, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET) ? w3ntnzMd.AAWjF6fH : this.kYyJL6z ? w3ntnzMd.QVd7WzeM : w3ntnzMd.ADIKda);
                                                    if (!EGL14.eglSwapBuffers((EGLDisplay) eyVXRY.ADIKda, (EGLSurface) eyVXRY2.ADIKda)) {
                                                        ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                    }
                                                    Ads_z4 = z3;
                                                    a1FpYw3H53 = a1FpYw3H5;
                                                    eGLConfig2 = eGLConfig;
                                                    z5 = Ads_z4;
                                                } catch (InterruptedException unused9) {
                                                    eGLContext = eGLContext2;
                                                    a1FpYw3H52 = a1FpYw3H5;
                                                    if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                                        EGLDisplay eGLDisplay3 = (EGLDisplay) eyVXRY.ADIKda;
                                                        Object obj = eyVXRY2.ADIKda;
                                                        EGL14.eglMakeCurrent(eGLDisplay3, (EGLSurface) obj, (EGLSurface) obj, eGLContext);
                                                    }
                                                    if (a1FpYw3H52 != null) {
                                                        a1FpYw3H52.whjgU();
                                                    }
                                                    ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                    if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                                        EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                                                    }
                                                    if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                                        return;
                                                    }
                                                    EGL14.eglReleaseThread();
                                                } catch (Exception unused10) {
                                                    eGLContext = eGLContext2;
                                                    a1FpYw3H52 = a1FpYw3H5;
                                                    if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                                        EGLDisplay eGLDisplay4 = (EGLDisplay) eyVXRY.ADIKda;
                                                        Object obj2 = eyVXRY2.ADIKda;
                                                        EGL14.eglMakeCurrent(eGLDisplay4, (EGLSurface) obj2, (EGLSurface) obj2, eGLContext);
                                                    }
                                                    if (a1FpYw3H52 != null) {
                                                        a1FpYw3H52.whjgU();
                                                    }
                                                    ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                    if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                                        EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                                                    }
                                                    if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                                        return;
                                                    }
                                                    EGL14.eglReleaseThread();
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    eGLContext = eGLContext2;
                                                    a1FpYw3H52 = a1FpYw3H5;
                                                    if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                                        EGLDisplay eGLDisplay5 = (EGLDisplay) eyVXRY.ADIKda;
                                                        Object obj3 = eyVXRY2.ADIKda;
                                                        EGL14.eglMakeCurrent(eGLDisplay5, (EGLSurface) obj3, (EGLSurface) obj3, eGLContext);
                                                    }
                                                    if (a1FpYw3H52 != null) {
                                                        a1FpYw3H52.whjgU();
                                                    }
                                                    ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                                    if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                                        EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                                                    }
                                                    if (!EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                                        throw th;
                                                    }
                                                    EGL14.eglReleaseThread();
                                                    throw th;
                                                }
                                            } catch (InterruptedException unused11) {
                                            } catch (Exception unused12) {
                                            } catch (Throwable th4) {
                                                th = th4;
                                            }
                                        }
                                    } else {
                                        EGL14.eglDestroySurface((EGLDisplay) eyVXRY.ADIKda, eglCreateWindowSurface);
                                        surface.release();
                                    }
                                }
                                surface.release();
                            } else {
                                EGLDisplay eGLDisplay6 = (EGLDisplay) eyVXRY.ADIKda;
                                Object obj4 = eyVXRY2.ADIKda;
                                if (!EGL14.eglMakeCurrent(eGLDisplay6, (EGLSurface) obj4, (EGLSurface) obj4, eGLContext2)) {
                                    ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
                                }
                                if (i > 0) {
                                    if (a1FpYw3H53 != null) {
                                    }
                                    if (this.u7AVZt5) {
                                    }
                                    a1FpYw3H5 = a1FpYw3H52;
                                    f6rOkeW(!a1FpYw3H5.f6rOkeW(i3, i4, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET) ? w3ntnzMd.AAWjF6fH : this.kYyJL6z ? w3ntnzMd.QVd7WzeM : w3ntnzMd.ADIKda);
                                    if (!EGL14.eglSwapBuffers((EGLDisplay) eyVXRY.ADIKda, (EGLSurface) eyVXRY2.ADIKda)) {
                                    }
                                    Ads_z4 = z3;
                                    a1FpYw3H53 = a1FpYw3H5;
                                    eGLConfig2 = eGLConfig;
                                    z5 = Ads_z4;
                                }
                            }
                        }
                        eGLConfig = eGLConfig2;
                        Ads_z4 = z5;
                        eGLConfig2 = eGLConfig;
                        z5 = Ads_z4;
                    }
                } catch (InterruptedException unused13) {
                    eGLContext = eGLContext2;
                    a1FpYw3H52 = a1FpYw3H53;
                } catch (Exception unused14) {
                    eGLContext = eGLContext2;
                    a1FpYw3H52 = a1FpYw3H53;
                } catch (Throwable th5) {
                    th = th5;
                    eGLContext = eGLContext2;
                    a1FpYw3H52 = a1FpYw3H53;
                }
            }
            if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                EGLDisplay eGLDisplay7 = (EGLDisplay) eyVXRY.ADIKda;
                Object obj5 = eyVXRY2.ADIKda;
                EGL14.eglMakeCurrent(eGLDisplay7, (EGLSurface) obj5, (EGLSurface) obj5, eGLContext2);
            }
            if (a1FpYw3H53 != null) {
                a1FpYw3H53.whjgU();
            }
            ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
            if (!eGLContext2.equals(EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext2);
            }
            if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                return;
            }
            EGL14.eglReleaseThread();
        }
        if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
            EGLDisplay eGLDisplay8 = (EGLDisplay) eyVXRY.ADIKda;
            Object obj6 = eyVXRY2.ADIKda;
            EGL14.eglMakeCurrent(eGLDisplay8, (EGLSurface) obj6, (EGLSurface) obj6, eGLContext);
        }
        ezDzCv6(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4, this);
        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
        }
        if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGL14.eglReleaseThread();
    }

    public final void whjgU() {
        synchronized (this.AAWjF6fH) {
            this.K9OlLG = true;
            this.AAWjF6fH.notifyAll();
        }
    }
}
