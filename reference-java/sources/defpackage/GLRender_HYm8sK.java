package defpackage;

import android.opengl.GLES20;

/* loaded from: classes.dex */
public final class GLRender_HYm8sK {
    public static int f6rOkeW(String str, String str2) {
        str.getClass();
        str2.getClass();
        int whjgU = whjgU(35633, str);
        int whjgU2 = whjgU(35632, str2);
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, whjgU);
        GLES20.glAttachShader(glCreateProgram, whjgU2);
        GLES20.glLinkProgram(glCreateProgram);
        GLES20.glDeleteShader(whjgU);
        GLES20.glDeleteShader(whjgU2);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateProgram;
        }
        MLInfer_w0AmcI.UgSSdblux(lwH0w.ETXmI("Edit 3D program: ", GLES20.glGetProgramInfoLog(glCreateProgram)));
        return 0;
    }

    public static final int whjgU(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        MLInfer_w0AmcI.UgSSdblux(lwH0w.ETXmI("Edit 3D shader: ", GLES20.glGetShaderInfoLog(glCreateShader)));
        return 0;
    }
}
