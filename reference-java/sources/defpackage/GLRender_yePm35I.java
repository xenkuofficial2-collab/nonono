package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes2.dex */
public final class GLRender_yePm35I {
    public static final FloatBuffer f6rOkeW = ezDzCv6(new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, 1.0f});
    public static final FloatBuffer whjgU = ezDzCv6(new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, 1.0f});
    public static final FloatBuffer ezDzCv6 = ezDzCv6(new float[]{TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6});

    public static FloatBuffer ezDzCv6(float[] fArr) {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static int f6rOkeW(int i, String str) {
        str.getClass();
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        MLInfer_w0AmcI.QVd7WzeM(lwH0w.ETXmI("Shader compile failed: ", glGetShaderInfoLog));
        return 0;
    }

    public static int ul9uLJUM(String str, String str2) {
        str.getClass();
        str2.getClass();
        int f6rOkeW2 = f6rOkeW(35633, str);
        int f6rOkeW3 = f6rOkeW(35632, str2);
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, f6rOkeW2);
        GLES20.glAttachShader(glCreateProgram, f6rOkeW3);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        GLES20.glDeleteShader(f6rOkeW2);
        GLES20.glDeleteShader(f6rOkeW3);
        if (iArr[0] != 0) {
            return glCreateProgram;
        }
        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
        GLES20.glDeleteProgram(glCreateProgram);
        MLInfer_w0AmcI.QVd7WzeM(lwH0w.ETXmI("Program link failed: ", glGetProgramInfoLog));
        return 0;
    }

    public static MediaCodec_khwFzL whjgU(EGLDisplay eGLDisplay, int[] iArr) {
        EGLConfig eGLConfig;
        eGLDisplay.getClass();
        int[] iArr2 = {3, 2};
        for (int i = 0; i < 2; i++) {
            int i2 = iArr2[i];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr3 = new int[1];
            if (EGL14.eglChooseConfig(eGLDisplay, vgE25n5N.KGq6Kc274(vgE25n5N.KGq6Kc274(new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, i2 == 3 ? 64 : 4}, iArr), new int[]{12344}), 0, eGLConfigArr, 0, 1, iArr3, 0) && iArr3[0] != 0 && (eGLConfig = eGLConfigArr[0]) != null) {
                EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, i2, 12344}, 0);
                if (eglCreateContext != null && !eglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
                    return new MediaCodec_khwFzL(eGLConfig, 5, eglCreateContext);
                }
                while (EGL14.eglGetError() != 12288) {
                }
            }
        }
        return null;
    }
}
