package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GLRender_x70 implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static final int[] wZgCypW = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    public final int[] AAWjF6fH = new int[1];
    public final Handler ADIKda;
    public EGLContext ETXmI;
    public SurfaceTexture LyrUgTu;
    public EGLDisplay QVd7WzeM;
    public EGLSurface yzolvGg;

    public GLRender_x70(Handler handler) {
        this.ADIKda = handler;
    }

    public final void f6rOkeW(int i) {
        EGLSurface eglCreatePbufferSurface;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        PoseTrack_WFQv2VwP.Nz1TwXGk("eglGetDisplay failed", eglGetDisplay != null);
        int[] iArr = new int[2];
        PoseTrack_WFQv2VwP.Nz1TwXGk("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr, 0, iArr, 1));
        this.QVd7WzeM = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr2 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, wZgCypW, 0, eGLConfigArr, 0, 1, iArr2, 0);
        boolean Ads_z = eglChooseConfig && iArr2[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr2[0]), eGLConfigArr[0]};
        String str = to0.f6rOkeW;
        PoseTrack_WFQv2VwP.Nz1TwXGk(String.format(Locale.US, "eglChooseConfig failed: success=%Ads_b, numConfigs[0]=%d, configs[0]=%s", objArr), Ads_z);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.QVd7WzeM, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        PoseTrack_WFQv2VwP.Nz1TwXGk("eglCreateContext failed", eglCreateContext != null);
        this.ETXmI = eglCreateContext;
        EGLDisplay eGLDisplay = this.QVd7WzeM;
        if (i == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            PoseTrack_WFQv2VwP.Nz1TwXGk("eglCreatePbufferSurface failed", eglCreatePbufferSurface != null);
        }
        PoseTrack_WFQv2VwP.Nz1TwXGk("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
        this.yzolvGg = eglCreatePbufferSurface;
        int[] iArr3 = this.AAWjF6fH;
        GLES20.glGenTextures(1, iArr3, 0);
        StringBuilder sb = new StringBuilder();
        PoseTrack_WFQv2VwP.rDKpR1(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z2) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x".concat(String.valueOf(Integer.toHexString(glGetError)));
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            Integer valueOf = Integer.valueOf(glGetError);
            int length = objArr2.length;
            int i3 = i2 + 1;
            int ul9uLJUM = a41.ul9uLJUM(length, i3);
            if (ul9uLJUM > length) {
                objArr2 = Arrays.copyOf(objArr2, ul9uLJUM);
            }
            objArr2[i2] = valueOf;
            i2 = i3;
            z2 = true;
        }
        if (z2) {
            throw new j80(sb.toString(), h41.LjzdkTaiR(i2, objArr2));
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr3[0]);
        this.LyrUgTu = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.ADIKda.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.LyrUgTu;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public final void whjgU() {
        this.ADIKda.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.LyrUgTu;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.AAWjF6fH, 0);
            }
            EGLDisplay eGLDisplay = this.QVd7WzeM;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.QVd7WzeM;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.yzolvGg;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.QVd7WzeM, this.yzolvGg);
            }
            EGLContext eGLContext = this.ETXmI;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.QVd7WzeM, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.QVd7WzeM;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.QVd7WzeM);
            }
            this.QVd7WzeM = null;
            this.ETXmI = null;
            this.yzolvGg = null;
            this.LyrUgTu = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay4 = this.QVd7WzeM;
            if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay5 = this.QVd7WzeM;
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface4 = this.yzolvGg;
            if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.QVd7WzeM, this.yzolvGg);
            }
            EGLContext eGLContext2 = this.ETXmI;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.QVd7WzeM, eGLContext2);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay6 = this.QVd7WzeM;
            if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.QVd7WzeM);
            }
            this.QVd7WzeM = null;
            this.ETXmI = null;
            this.yzolvGg = null;
            this.LyrUgTu = null;
            throw th;
        }
    }
}
