package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.SystemClock;
import android.view.Surface;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class DPWBoTDMT extends Thread {
    public final Q4tmNhX AAWjF6fH;
    public final GLRender_qcMlACWN ADIKda;
    public SurfaceTexture ETXmI;
    public boolean K9OlLG;
    public int LyrUgTu;
    public final Object QVd7WzeM;
    public boolean VqSO4Lt;
    public boolean qLct9R1Ik;
    public int rGxYDgGQl;
    public final ArrayList rj2oTU;
    public boolean wZgCypW;
    public int yzolvGg;

    public DPWBoTDMT(GLRender_qcMlACWN qcmlacwn, Q4tmNhX q4tmNhX) {
        super("gl-preview");
        this.ADIKda = qcmlacwn;
        this.AAWjF6fH = q4tmNhX;
        this.QVd7WzeM = new Object();
        this.rj2oTU = new ArrayList();
    }

    public static final void whjgU(DataModel_EyVXRY eyVXRY, DataModel_EyVXRY eyVXRY2, DataModel_EyVXRY eyVXRY3, DataModel_EyVXRY eyVXRY4) {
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
    }

    public final boolean ezDzCv6(RuntimeException runtimeException) {
        this.rGxYDgGQl++;
        HashSet hashSet = jsGAsd.f6rOkeW;
        jsGAsd.f6rOkeW(runtimeException);
        if (this.rGxYDgGQl >= 8) {
            return false;
        }
        try {
            this.ADIKda.wZgCypW.UhKhm3qDn();
            int i = this.rGxYDgGQl;
            if (i > 3) {
                return true;
            }
            try {
                Thread.sleep(i * 16);
            } catch (InterruptedException unused) {
            }
            synchronized (this.QVd7WzeM) {
                this.wZgCypW = true;
            }
            return true;
        } catch (RuntimeException unused2) {
            return false;
        }
    }

    public final void f6rOkeW(SurfaceTexture surfaceTexture) {
        ArrayList arrayList;
        int i;
        synchronized (this.QVd7WzeM) {
            try {
                ArrayList arrayList2 = this.rj2oTU;
                arrayList = new ArrayList();
                int size = arrayList2.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    if (((SurfaceTexture) obj) != surfaceTexture) {
                        arrayList.add(obj);
                    }
                }
                this.rj2oTU.removeAll(BVWVeKmIb.veVFw0SX(arrayList));
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            try {
                ((SurfaceTexture) obj2).release();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:0|1|(2:2|3)|(4:8|(13:10|11|12|14|15|(1:17)|18|19|8d|24|(1:26)|27|(1:32))(3:39|40|(4:41|42|d0|(6:(1:57)|58|(2:121|122)(3:60|(3:62|(2:66|(2:107|108)(8:68|69|(1:71)|72|73|(1:106)(11:(10:79|80|81|82|83|84|(1:86)|87|88|(3:90|91|92))|105|80|81|82|83|84|(0)|87|88|(0))|95|96))|113)(2:115|(2:119|120)(7:117|118|73|(0)|106|95|96))|97)|109|110|97)(10:123|124|(1:126)|127|128|1fd|134|(1:136)|137|(1:139))))|29|30)|229|230|231|232|233|(1:235)|236|237|259|243|(1:245)|246|(1:248)|29|30|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b9 A[Catch: all -> 0x00fb, Exception -> 0x00ff, InterruptedException -> 0x0103, TryCatch #3 {InterruptedException -> 0x0103, blocks: (B:42:0x00ce, B:43:0x00d0, B:52:0x00ee, B:55:0x00f3, B:57:0x00f7, B:58:0x0106, B:60:0x0113, B:62:0x011d, B:64:0x0135, B:66:0x013e, B:108:0x0148, B:69:0x0153, B:71:0x015b, B:80:0x019f, B:82:0x01a3, B:84:0x01a9, B:86:0x01b9, B:87:0x01bc, B:101:0x01ce, B:104:0x01da, B:105:0x0197, B:113:0x0166, B:115:0x016a, B:120:0x017d, B:149:0x0224, B:150:0x0225), top: B:41:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c7  */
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
        boolean z3;
        GL10 gl10;
        long uptimeMillis;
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
        boolean Ads_z4 = false;
        try {
            try {
                eglGetDisplay = EGL14.eglGetDisplay(0);
                eglGetDisplay.getClass();
                eyVXRY.ADIKda = eglGetDisplay;
                iArr = new int[2];
            } catch (Throwable th) {
                th = th;
            }
        } catch (InterruptedException unused) {
        } catch (Exception e) {
            e = e;
        }
        if (!eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY) && EGL14.eglInitialize((EGLDisplay) eyVXRY.ADIKda, iArr, 0, iArr, 1)) {
            FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
            MediaCodec_khwFzL whjgU = GLRender_yePm35I.whjgU((EGLDisplay) eyVXRY.ADIKda, new int[0]);
            if (whjgU == null) {
                HashSet hashSet = jsGAsd.f6rOkeW;
                jsGAsd.f6rOkeW(new IllegalStateException("Ads_no usable EGL config/context"));
                try {
                    this.AAWjF6fH.f6rOkeW();
                } catch (Throwable unused2) {
                }
                try {
                    if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                        EGLDisplay eGLDisplay2 = (EGLDisplay) eyVXRY.ADIKda;
                        Object obj = eyVXRY2.ADIKda;
                        EGL14.eglMakeCurrent(eGLDisplay2, (EGLSurface) obj, (EGLSurface) obj, eGLContext);
                    }
                    this.ADIKda.DeqBrqJkz();
                } catch (Exception unused3) {
                }
                whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                synchronized (this.QVd7WzeM) {
                    this.qLct9R1Ik = true;
                }
                f6rOkeW(null);
                if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                    EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                }
                if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                    return;
                }
            } else {
                EGLConfig eGLConfig = (EGLConfig) whjgU.AAWjF6fH;
                EGLContext eGLContext2 = (EGLContext) whjgU.QVd7WzeM;
                boolean z5 = false;
                int i4 = -1;
                int i5 = -1;
                while (true) {
                    try {
                        try {
                            synchronized (this.QVd7WzeM) {
                                while (true) {
                                    try {
                                        Ads_z = this.K9OlLG;
                                        if (Ads_z || this.wZgCypW) {
                                            break;
                                        } else {
                                            this.QVd7WzeM.wait();
                                        }
                                    } finally {
                                    }
                                }
                                this.wZgCypW = Ads_z4;
                                z2 = this.VqSO4Lt;
                                this.VqSO4Lt = Ads_z4;
                                surfaceTexture = this.ETXmI;
                                i = this.yzolvGg;
                                i2 = this.LyrUgTu;
                            }
                            if (Ads_z) {
                                try {
                                    if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                        EGLDisplay eGLDisplay3 = (EGLDisplay) eyVXRY.ADIKda;
                                        Object obj2 = eyVXRY2.ADIKda;
                                        EGL14.eglMakeCurrent(eGLDisplay3, (EGLSurface) obj2, (EGLSurface) obj2, eGLContext2);
                                    }
                                    this.ADIKda.DeqBrqJkz();
                                } catch (Exception unused4) {
                                }
                                whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                                synchronized (this.QVd7WzeM) {
                                    this.qLct9R1Ik = true;
                                }
                                f6rOkeW(null);
                                if (!eGLContext2.equals(EGL14.EGL_NO_CONTEXT)) {
                                    EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext2);
                                }
                                if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                    return;
                                }
                            } else {
                                if (z2 && eyVXRY4.ADIKda != surfaceTexture) {
                                    whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                                }
                                f6rOkeW((SurfaceTexture) eyVXRY4.ADIKda);
                                if (surfaceTexture == null) {
                                    i3 = i4;
                                } else if (EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                    Surface surface = new Surface(surfaceTexture);
                                    i3 = i4;
                                    EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface((EGLDisplay) eyVXRY.ADIKda, eGLConfig, surface, new int[]{12344}, 0);
                                    if (eglCreateWindowSurface != null && !eglCreateWindowSurface.equals(EGL14.EGL_NO_SURFACE)) {
                                        if (EGL14.eglMakeCurrent((EGLDisplay) eyVXRY.ADIKda, eglCreateWindowSurface, eglCreateWindowSurface, eGLContext2)) {
                                            eyVXRY3.ADIKda = surface;
                                            eyVXRY2.ADIKda = eglCreateWindowSurface;
                                            eyVXRY4.ADIKda = surfaceTexture;
                                            if (!z5) {
                                                this.ADIKda.onSurfaceCreated(null, null);
                                                z5 = true;
                                            }
                                            i4 = -1;
                                            i5 = -1;
                                            boolean z6 = z5;
                                            if (i > 0 || i2 <= 0) {
                                                z3 = false;
                                            } else {
                                                try {
                                                    if (i == i4 && i2 == i5) {
                                                        gl10 = null;
                                                        long uptimeMillis2 = SystemClock.uptimeMillis();
                                                        this.ADIKda.onDrawFrame(gl10);
                                                        z3 = false;
                                                        this.rGxYDgGQl = 0;
                                                        if (!EGL14.eglSwapBuffers((EGLDisplay) eyVXRY.ADIKda, (EGLSurface) eyVXRY2.ADIKda)) {
                                                            whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                                                        }
                                                        uptimeMillis = SystemClock.uptimeMillis() - uptimeMillis2;
                                                        if (uptimeMillis < 16) {
                                                            try {
                                                                Thread.sleep(16 - uptimeMillis);
                                                            } catch (InterruptedException unused5) {
                                                            }
                                                        }
                                                    }
                                                    this.ADIKda.onDrawFrame(gl10);
                                                    z3 = false;
                                                    this.rGxYDgGQl = 0;
                                                    if (!EGL14.eglSwapBuffers((EGLDisplay) eyVXRY.ADIKda, (EGLSurface) eyVXRY2.ADIKda)) {
                                                    }
                                                    uptimeMillis = SystemClock.uptimeMillis() - uptimeMillis2;
                                                    if (uptimeMillis < 16) {
                                                    }
                                                } catch (RuntimeException e2) {
                                                    z3 = false;
                                                    if (!ezDzCv6(e2)) {
                                                        throw e2;
                                                    }
                                                }
                                                gl10 = null;
                                                this.ADIKda.onSurfaceChanged(null, i, i2);
                                                i4 = i;
                                                i5 = i2;
                                                long uptimeMillis22 = SystemClock.uptimeMillis();
                                            }
                                            z5 = z6;
                                            Ads_z4 = z3;
                                        } else {
                                            EGL14.eglDestroySurface((EGLDisplay) eyVXRY.ADIKda, eglCreateWindowSurface);
                                            surface.release();
                                        }
                                    }
                                    surface.release();
                                } else {
                                    i3 = i4;
                                    EGLDisplay eGLDisplay4 = (EGLDisplay) eyVXRY.ADIKda;
                                    Object obj3 = eyVXRY2.ADIKda;
                                    if (EGL14.eglMakeCurrent(eGLDisplay4, (EGLSurface) obj3, (EGLSurface) obj3, eGLContext2)) {
                                        i4 = i3;
                                        boolean z62 = z5;
                                        if (i > 0) {
                                        }
                                        z3 = false;
                                        z5 = z62;
                                        Ads_z4 = z3;
                                    } else {
                                        whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                                    }
                                }
                                i4 = i3;
                                Ads_z4 = false;
                            }
                        } catch (InterruptedException unused6) {
                            eGLContext = eGLContext2;
                            try {
                                if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                    EGLDisplay eGLDisplay5 = (EGLDisplay) eyVXRY.ADIKda;
                                    Object obj4 = eyVXRY2.ADIKda;
                                    EGL14.eglMakeCurrent(eGLDisplay5, (EGLSurface) obj4, (EGLSurface) obj4, eGLContext);
                                }
                                this.ADIKda.DeqBrqJkz();
                            } catch (Exception unused7) {
                            }
                            whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                            synchronized (this.QVd7WzeM) {
                                this.qLct9R1Ik = true;
                            }
                            f6rOkeW(null);
                            if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                                EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                            }
                            if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                                return;
                            }
                            EGL14.eglReleaseThread();
                            EGL14.eglTerminate((EGLDisplay) eyVXRY.ADIKda);
                        }
                    } catch (Exception e3) {
                        e = e3;
                        eGLContext = eGLContext2;
                        jsGAsd.f6rOkeW(e);
                        try {
                            this.AAWjF6fH.f6rOkeW();
                        } catch (Throwable unused8) {
                        }
                        try {
                            if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                EGLDisplay eGLDisplay6 = (EGLDisplay) eyVXRY.ADIKda;
                                Object obj5 = eyVXRY2.ADIKda;
                                EGL14.eglMakeCurrent(eGLDisplay6, (EGLSurface) obj5, (EGLSurface) obj5, eGLContext);
                            }
                            this.ADIKda.DeqBrqJkz();
                        } catch (Exception unused9) {
                        }
                        whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                        synchronized (this.QVd7WzeM) {
                            this.qLct9R1Ik = true;
                        }
                        f6rOkeW(null);
                        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                            EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                        }
                        if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                            return;
                        }
                        EGL14.eglReleaseThread();
                        EGL14.eglTerminate((EGLDisplay) eyVXRY.ADIKda);
                    } catch (Throwable th2) {
                        th = th2;
                        eGLContext = eGLContext2;
                        try {
                            if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
                                EGLDisplay eGLDisplay7 = (EGLDisplay) eyVXRY.ADIKda;
                                Object obj6 = eyVXRY2.ADIKda;
                                EGL14.eglMakeCurrent(eGLDisplay7, (EGLSurface) obj6, (EGLSurface) obj6, eGLContext);
                            }
                            this.ADIKda.DeqBrqJkz();
                        } catch (Exception unused10) {
                        }
                        whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
                        synchronized (this.QVd7WzeM) {
                            this.qLct9R1Ik = true;
                        }
                        f6rOkeW(null);
                        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
                            EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
                        }
                        if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
                            throw th;
                        }
                        EGL14.eglReleaseThread();
                        EGL14.eglTerminate((EGLDisplay) eyVXRY.ADIKda);
                        throw th;
                    }
                }
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) eyVXRY.ADIKda);
        }
        HashSet hashSet2 = jsGAsd.f6rOkeW;
        jsGAsd.f6rOkeW(new IllegalStateException("eglInitialize failed"));
        this.AAWjF6fH.f6rOkeW();
        if (!EffectDef_kpF3wsvz.efpUr(eyVXRY2.ADIKda, EGL14.EGL_NO_SURFACE)) {
            EGLDisplay eGLDisplay8 = (EGLDisplay) eyVXRY.ADIKda;
            Object obj7 = eyVXRY2.ADIKda;
            EGL14.eglMakeCurrent(eGLDisplay8, (EGLSurface) obj7, (EGLSurface) obj7, eGLContext);
        }
        this.ADIKda.DeqBrqJkz();
        whjgU(eyVXRY2, eyVXRY, eyVXRY3, eyVXRY4);
        synchronized (this.QVd7WzeM) {
            this.qLct9R1Ik = true;
        }
        f6rOkeW(null);
        if (!eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext((EGLDisplay) eyVXRY.ADIKda, eGLContext);
        }
        if (EffectDef_kpF3wsvz.efpUr(eyVXRY.ADIKda, EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGL14.eglReleaseThread();
        EGL14.eglTerminate((EGLDisplay) eyVXRY.ADIKda);
    }
}
