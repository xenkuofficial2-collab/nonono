package defpackage;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes2.dex */
public final class GLRender_Dvbr4 {
    public boolean HFMOOd6dn;
    public int UgSSdblux;
    public int ezDzCv6;
    public final FloatBuffer f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public int whjgU;

    public GLRender_Dvbr4(int i) {
        float[] fArr = new float[16];
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        fArr[2] = 0.0f;
        fArr[3] = 1.0f;
        fArr[4] = 1.0f;
        fArr[5] = -1.0f;
        fArr[6] = 1.0f;
        fArr[7] = 1.0f;
        fArr[8] = -1.0f;
        fArr[9] = 1.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 1.0f;
        fArr[14] = 1.0f;
        fArr[15] = 0.0f;
        int efpUr = EffectDef_P7QN3tBz.efpUr(0, 15, 4);
        if (efpUr >= 0) {
            int i2 = 0;
            while (true) {
                float f = fArr[i2];
                int i3 = i2 + 1;
                float f2 = fArr[i3];
                DataModel_yluye kYyJL6z = EffectDef_merbN6e.kYyJL6z(i);
                float intValue = ((Number) kYyJL6z.ADIKda).intValue();
                float intValue2 = ((Number) kYyJL6z.AAWjF6fH).intValue();
                Float valueOf = Float.valueOf((intValue * f) - (intValue2 * f2));
                Float valueOf2 = Float.valueOf((intValue * f2) + (intValue2 * f));
                float floatValue = valueOf.floatValue();
                float floatValue2 = valueOf2.floatValue();
                fArr[i2] = floatValue;
                fArr[i3] = floatValue2;
                if (i2 == efpUr) {
                    break;
                } else {
                    i2 += 4;
                }
            }
        }
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        this.f6rOkeW = asFloatBuffer;
    }

    public static int f6rOkeW(int i, String str) {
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
        MLInfer_w0AmcI.QVd7WzeM(lwH0w.ETXmI("GL shader compile failed: ", glGetShaderInfoLog));
        return 0;
    }
}
