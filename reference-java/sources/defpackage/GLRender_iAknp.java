package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_iAknp {
    public final HashMap f6rOkeW;

    public GLRender_iAknp() {
        this.f6rOkeW = new HashMap();
    }

    public static void ezDzCv6(GLRender_iAknp iaknp, int i, FloatBuffer floatBuffer) {
        iaknp.getClass();
        floatBuffer.getClass();
        GLES20.glVertexAttribPointer(i, 2, 5126, false, 0, (Buffer) floatBuffer);
    }

    public static void ul9uLJUM(GLRender_iAknp iaknp, int i) {
        iaknp.getClass();
        GLES20.glBindFramebuffer(36160, i);
    }

    public static void wZgCypW(GLRender_iAknp iaknp, int i) {
        iaknp.getClass();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
    }

    public static void whjgU(GLRender_iAknp iaknp, int i, FloatBuffer floatBuffer) {
        iaknp.getClass();
        floatBuffer.getClass();
        iaknp.f6rOkeW.put(Integer.valueOf(i), floatBuffer);
        GLES20.glVertexAttribPointer(i, 2, 5126, false, 0, (Buffer) floatBuffer);
    }

    public void AAWjF6fH(int i) {
        GLES20.glEnable(i);
    }

    public void ADIKda(int i) {
        GLES20.glDisableVertexAttribArray(i);
    }

    public boolean ETXmI(int i) {
        return GLES20.glIsEnabled(i);
    }

    public void HFMOOd6dn(int i, int i2, int i3, int i4) {
        GLES20.glCopyTexSubImage2D(3553, 0, 0, 0, i, i2, i3, i4);
    }

    public void K9OlLG(float f, int i) {
        GLES20.glUniform1f(i, f);
    }

    public void LyrUgTu(int[] iArr, int i, int i2) {
        iArr.getClass();
        GLES20.glGetIntegerv(i, iArr, i2);
    }

    public void QVd7WzeM(int i) {
        GLES20.glEnableVertexAttribArray(i);
    }

    public void UgSSdblux(float f, float f2, float f3, float f4) {
        GLES20.glClearColor(f, f2, f3, f4);
    }

    public void VqSO4Lt(int i, int i2, float[] fArr) {
        fArr.getClass();
        GLES20.glUniformMatrix3fv(i, 1, false, fArr, i2);
    }

    public void f6rOkeW(int i) {
        GLES20.glActiveTexture(i + 33984);
    }

    public void l844Z(int i) {
        GLES20.glClear(i);
    }

    public void pCMOplmOO(int i) {
        GLES20.glDisable(i);
    }

    public void qLct9R1Ik(int i, int i2, int i3, int i4) {
        GLES20.glViewport(i, i2, i3, i4);
    }

    public edw6U7 yzolvGg(boolean Ads_z) {
        Boolean valueOf = Boolean.valueOf(Ads_z);
        HashMap hashMap = this.f6rOkeW;
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            sMwJ4Pnp smwj4pnp = new sMwJ4Pnp("unlit", false, true, false, true, Token.ASSIGN_MOD);
            int glCreateShader = GLES20.glCreateShader(35633);
            int glCreateShader2 = GLES20.glCreateShader(35632);
            int glCreateProgram = GLES20.glCreateProgram();
            try {
                Iterator it = oq9Xze3p.w1oFEcp8(new DataModel_yluye(Integer.valueOf(glCreateShader), ZPrliLyIL.ezDzCv6(smwj4pnp)), new DataModel_yluye(Integer.valueOf(glCreateShader2), Gz2WjOltY.whjgU(Ads_z))).iterator();
                while (true) {
                    int i = 0;
                    if (it.hasNext()) {
                        DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
                        int intValue = ((Number) yluyeVar.ADIKda).intValue();
                        GLES20.glShaderSource(intValue, (String) yluyeVar.AAWjF6fH);
                        GLES20.glCompileShader(intValue);
                        int[] iArr = new int[1];
                        GLES20.glGetShaderiv(intValue, 35713, iArr, 0);
                        if (iArr[0] == 0) {
                            String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(intValue);
                            glGetShaderInfoLog.getClass();
                            throw new IllegalStateException(glGetShaderInfoLog.toString());
                        }
                        GLES20.glAttachShader(glCreateProgram, intValue);
                    } else {
                        int i2 = 0;
                        for (Object obj2 : oq9Xze3p.w1oFEcp8("aPosition", "aColor", "aUv", "aNormal", "aTangent", "aJoints", "aWeights", "aMorphRow")) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            GLES20.glBindAttribLocation(glCreateProgram, i2, (String) obj2);
                            i2 = i3;
                        }
                        GLES20.glLinkProgram(glCreateProgram);
                        int[] iArr2 = new int[1];
                        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
                        if (iArr2[0] == 0) {
                            String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
                            glGetProgramInfoLog.getClass();
                            throw new IllegalStateException(glGetProgramInfoLog.toString());
                        }
                        ArrayList UwABhz = BVWVeKmIb.UwABhz(r99vT6sc.f6rOkeW, BVWVeKmIb.UwABhz(ZPrliLyIL.ezDzCv6, BVWVeKmIb.UwABhz(ZPrliLyIL.whjgU, BVWVeKmIb.UwABhz(ZPrliLyIL.ul9uLJUM, ZPrliLyIL.f6rOkeW))));
                        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(UwABhz, 10));
                        if (ABtCvv < 16) {
                            ABtCvv = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                        int size = UwABhz.size();
                        while (i < size) {
                            Object obj3 = UwABhz.get(i);
                            i++;
                            linkedHashMap.put(obj3, Integer.valueOf(GLES20.glGetUniformLocation(glCreateProgram, (String) obj3)));
                        }
                        edw6U7 edw6u7 = new edw6U7(glCreateProgram, linkedHashMap);
                        GLES20.glDeleteShader(glCreateShader);
                        GLES20.glDeleteShader(glCreateShader2);
                        hashMap.put(valueOf, edw6u7);
                        obj = edw6u7;
                    }
                }
            } finally {
            }
        }
        return (edw6U7) obj;
    }

    public GLRender_iAknp(HashMap hashMap) {
        this.f6rOkeW = hashMap;
    }
}
