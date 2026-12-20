package defpackage;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_GX4rmNf {
    public final float[] AAWjF6fH;
    public volatile long ADIKda;
    public int ETXmI;
    public volatile float HFMOOd6dn;
    public final HashMap K9OlLG;
    public final FloatBuffer LjzdkTaiR;
    public int LyrUgTu;
    public final float[] O6GpiiET;
    public int QVd7WzeM;
    public volatile float UgSSdblux;
    public final HashMap VqSO4Lt;
    public final xuhRWx0Hg ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public final HashMap kYyJL6z;
    public final GLRender_Yh9SB1 l844Z;
    public volatile float pCMOplmOO;
    public final HashMap qLct9R1Ik;
    public long rGxYDgGQl;
    public int rj2oTU;
    public Boolean u7AVZt5;
    public final gRCyGQy ul9uLJUM;
    public final FloatBuffer v1apS;
    public int wZgCypW;
    public final GLRender_iAknp whjgU;
    public int yzolvGg;

    public GLRender_GX4rmNf(GLRender_eiF65DCY eif65dcy, GLRender_iAknp iaknp, xuhRWx0Hg xuhrwx0hg, gRCyGQy grcygqy, tw5kSC8X tw5ksc8x, GLRender_Yh9SB1 yh9SB1) {
        iaknp.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = iaknp;
        this.ezDzCv6 = xuhrwx0hg;
        this.ul9uLJUM = grcygqy;
        this.l844Z = yh9SB1;
        this.UgSSdblux = 1.0f;
        this.ADIKda = 4279900701L;
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.AAWjF6fH = fArr;
        this.K9OlLG = new HashMap();
        this.VqSO4Lt = new HashMap();
        this.qLct9R1Ik = new HashMap();
        this.rGxYDgGQl = -1L;
        this.O6GpiiET = new float[16];
        FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
        this.v1apS = GLRender_yePm35I.ezDzCv6(new float[64]);
        this.LjzdkTaiR = GLRender_yePm35I.ezDzCv6(new float[64]);
        this.kYyJL6z = new HashMap();
    }

    public final void AAWjF6fH(GLRender_DoSOwRon doSOwRon) {
        int i = doSOwRon.ETXmI;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUniform1f(i, TimelineKeyframeEngine.ezDzCv6);
        iaknp.f6rOkeW(2);
        iaknp.getClass();
        GLES20.glBindTexture(3553, 0);
        iaknp.f6rOkeW(0);
    }

    public final float[] ADIKda(float[] fArr) {
        fArr.getClass();
        float[] fArr2 = this.ezDzCv6.pCMOplmOO;
        if (fArr2 == null || fArr.length < 16) {
            return fArr;
        }
        float[] fArr3 = this.O6GpiiET;
        fArr3.getClass();
        Matrix.multiplyMM(fArr3, 0, fArr2, 0, fArr, 0);
        return fArr3;
    }

    public final void HFMOOd6dn(float[] fArr) {
        GLRender_DoSOwRon doSOwRon = this.ul9uLJUM.UgSSdblux;
        if (doSOwRon == null) {
            return;
        }
        this.whjgU.getClass();
        GLES20.glDisable(3042);
        if (this.rj2oTU == 0) {
            this.rj2oTU = EffectDef_uz.VqSO4Lt(this.f6rOkeW, 3553, 9728, 9728, 0, 0);
            this.rGxYDgGQl = -1L;
        }
        if (this.rGxYDgGQl != this.ADIKda) {
            long j = this.ADIKda;
            ByteBuffer w1oFEcp8 = EffectDef_vg0.w1oFEcp8(4);
            EffectDef_vg0.LjzdkTaiR(w1oFEcp8, new byte[]{(byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255), (byte) ((j >> 24) & 255)}, 4);
            GLRender_iAknp iaknp = this.whjgU;
            int i = this.rj2oTU;
            iaknp.getClass();
            GLES20.glBindTexture(3553, i);
            this.f6rOkeW.ul9uLJUM(6408, 1, 1, 6408, 5121, w1oFEcp8);
            this.rGxYDgGQl = this.ADIKda;
        }
        ezDzCv6(doSOwRon, 3553, this.rj2oTU, fArr, this.AAWjF6fH, 1.0f, yd76zTXPk.whjgU, null, 0);
        this.whjgU.getClass();
        GLES20.glEnable(3042);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0060, code lost:
    
        if (r3 != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int QVd7WzeM(Bitmap bitmap, boolean Ads_z) {
        boolean z2;
        boolean z3;
        bitmap.getClass();
        if (Ads_z) {
            Boolean bool = this.u7AVZt5;
            z2 = true;
            if (bool != null) {
                z3 = bool.booleanValue();
            } else {
                FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
                int[] iArr = new int[1];
                GLES20.glGetIntegerv(32873, iArr, 0);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                GLES20.glBindTexture(3553, iArr2[0]);
                GLES20.glTexImage2D(3553, 0, 6408, 6, 10, 0, 6408, 5121, null);
                while (GLES20.glGetError() != 0) {
                }
                GLES20.glGenerateMipmap(3553);
                boolean Ads_z4 = GLES20.glGetError() == 0;
                GLES20.glBindTexture(3553, iArr[0]);
                GLES20.glDeleteTextures(1, iArr2, 0);
                while (GLES20.glGetError() != 0) {
                }
                this.u7AVZt5 = Boolean.valueOf(Ads_z4);
                z3 = Ads_z4;
            }
        }
        z2 = false;
        int VqSO4Lt = EffectDef_uz.VqSO4Lt(this.f6rOkeW, 3553, z2 ? 9987 : 9729, 9729, 33071, 33071);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        if (z2) {
            GLES20.glGenerateMipmap(3553);
        }
        return VqSO4Lt;
    }

    public final void UgSSdblux(int i, int i2) {
        int i3;
        int i4;
        int i5 = this.yzolvGg;
        if (i5 != 0 && this.LyrUgTu == i && this.wZgCypW == i2) {
            return;
        }
        if (i5 == 0) {
            this.yzolvGg = pCMOplmOO(i, i2, null, "backdrop");
            i3 = i;
            i4 = i2;
        } else {
            this.whjgU.getClass();
            GLES20.glBindTexture(3553, i5);
            i3 = i;
            i4 = i2;
            this.f6rOkeW.ul9uLJUM(6408, i3, i4, 6408, 5121, null);
        }
        if (this.l844Z.wG8XtF) {
            this.K9OlLG.put(Integer.valueOf(this.yzolvGg), Long.valueOf(i3 * i4 * 4));
        }
        this.LyrUgTu = i3;
        this.wZgCypW = i4;
    }

    public final void ezDzCv6(GLRender_DoSOwRon doSOwRon, int i, int i2, float[] fArr, float[] fArr2, float f, FloatBuffer floatBuffer, List list, int i3) {
        float[] nATouEU;
        doSOwRon.getClass();
        fArr.getClass();
        fArr2.getClass();
        floatBuffer.getClass();
        if (list == null) {
            nATouEU = null;
        } else {
            nATouEU = EffectDef_wMIEmhTEE.nATouEU(list, EffectDef_wMIEmhTEE.f6rOkeW);
            if (nATouEU.length == 0) {
                return;
            }
        }
        int i4 = doSOwRon.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i4);
        int i5 = doSOwRon.ul9uLJUM;
        float[] ADIKda = ADIKda(fArr);
        iaknp.getClass();
        GLES20.glUniformMatrix4fv(i5, 1, false, ADIKda, 0);
        int i6 = doSOwRon.l844Z;
        iaknp.getClass();
        GLES20.glUniformMatrix4fv(i6, 1, false, fArr2, 0);
        int i7 = doSOwRon.HFMOOd6dn;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        iaknp.getClass();
        GLES20.glUniform1f(i7, j8bBm6Bc);
        boolean f6rOkeW = f6rOkeW(doSOwRon, i3);
        iaknp.f6rOkeW(0);
        iaknp.getClass();
        GLES20.glBindTexture(i, i2);
        int Ads_i8 = doSOwRon.UgSSdblux;
        iaknp.getClass();
        GLES20.glUniform1i(Ads_i8, 0);
        l844Z(doSOwRon.whjgU, doSOwRon.ezDzCv6, floatBuffer, nATouEU);
        if (f6rOkeW) {
            AAWjF6fH(doSOwRon);
        }
    }

    public final boolean f6rOkeW(GLRender_DoSOwRon doSOwRon, int i) {
        if (i == 0 || doSOwRon.ETXmI < 0) {
            return false;
        }
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.f6rOkeW(2);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i);
        int i2 = doSOwRon.ETXmI;
        iaknp.getClass();
        GLES20.glUniform1f(i2, 1.0f);
        return true;
    }

    public final void l844Z(int i, int i2, FloatBuffer floatBuffer, float[] fArr) {
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i);
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i2);
        int i3 = 0;
        if (fArr == null) {
            GLRender_iAknp.whjgU(iaknp, i, yd76zTXPk.f6rOkeW);
            GLRender_iAknp.whjgU(iaknp, i2, floatBuffer);
            iaknp.getClass();
            GLES20.glDrawArrays(5, 0, 4);
        } else {
            int min = Math.min(fArr.length / 2, 32);
            floatBuffer.getClass();
            float f = floatBuffer.get(0);
            float f2 = floatBuffer.get(1);
            float f3 = floatBuffer.get(2);
            float f4 = floatBuffer.get(3);
            float f5 = floatBuffer.get(4);
            float f6 = floatBuffer.get(5);
            float UI_f7 = floatBuffer.get(6);
            float f8 = floatBuffer.get(7);
            FloatBuffer floatBuffer2 = this.v1apS;
            floatBuffer2.getClass();
            floatBuffer2.clear();
            FloatBuffer floatBuffer3 = this.LjzdkTaiR;
            floatBuffer3.getClass();
            floatBuffer3.clear();
            while (i3 < min) {
                int i4 = i3 * 2;
                float Ads_f9 = fArr[i4];
                float f10 = f8;
                float f11 = fArr[i4 + 1];
                floatBuffer2.put(Ads_f9);
                floatBuffer2.put(f11);
                float f12 = 1.0f - Ads_f9;
                float f13 = 1.0f - f11;
                float f14 = f12 * f13;
                float f15 = f13 * Ads_f9;
                float f16 = f12 * f11;
                float f17 = Ads_f9 * f11;
                floatBuffer3.put((UI_f7 * f17) + (f5 * f16) + (f3 * f15) + (f * f14));
                float f18 = f16 * f6;
                float f19 = f10 * f17;
                floatBuffer3.put(f19 + f18 + (f15 * f4) + (f14 * f2));
                i3++;
                f8 = f10;
            }
            floatBuffer2.flip();
            floatBuffer3.flip();
            GLRender_iAknp.whjgU(iaknp, i, floatBuffer2);
            GLRender_iAknp.whjgU(iaknp, i2, floatBuffer3);
            iaknp.getClass();
            GLES20.glDrawArrays(6, 0, min);
        }
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i2);
    }

    public final int pCMOplmOO(int i, int i2, int[] iArr, String str) {
        str.getClass();
        if (!tw5kSC8X.f6rOkeW()) {
            long j = i * i2 * (iArr == null ? 4L : 8L);
            int K9OlLG = EffectDef_uz.K9OlLG(this.f6rOkeW, i, i2, iArr != null ? iArr[0] : 6408, iArr != null ? iArr[1] : 5121);
            if (this.l844Z.wG8XtF) {
                this.K9OlLG.put(Integer.valueOf(K9OlLG), Long.valueOf(j));
                this.VqSO4Lt.put(Integer.valueOf(K9OlLG), str);
                HashMap hashMap = this.qLct9R1Ik;
                Long l = (Long) hashMap.get(str);
                hashMap.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + j));
                this.l844Z.Nz1TwXGk();
            }
            return K9OlLG;
        }
        String str2 = iArr == null ? "rgba8" : "float";
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("kf:allocateTarget:", "x", i, ":", i2);
        qLct9R1Ik.append(str2);
        Trace.beginSection(FrFCZD.DVehOvVpO(Token.WITH, qLct9R1Ik.toString()));
        long j2 = i * i2 * (iArr == null ? 4L : 8L);
        try {
            int K9OlLG2 = EffectDef_uz.K9OlLG(this.f6rOkeW, i, i2, iArr != null ? iArr[0] : 6408, iArr != null ? iArr[1] : 5121);
            if (this.l844Z.wG8XtF) {
                this.K9OlLG.put(Integer.valueOf(K9OlLG2), Long.valueOf(j2));
                this.VqSO4Lt.put(Integer.valueOf(K9OlLG2), str);
                HashMap hashMap2 = this.qLct9R1Ik;
                Long l2 = (Long) hashMap2.get(str);
                hashMap2.put(str, Long.valueOf((l2 != null ? l2.longValue() : 0L) + j2));
                this.l844Z.Nz1TwXGk();
            }
            return K9OlLG2;
        } finally {
            Trace.endSection();
        }
    }

    public final void ul9uLJUM(GLRender_DoSOwRon doSOwRon, int i, int i2, float[] fArr, float[] fArr2, float f, FloatBuffer floatBuffer, DSuqhX dSuqhX, List list, int i3) {
        float[] nATouEU;
        fArr.getClass();
        fArr2.getClass();
        floatBuffer.getClass();
        dSuqhX.getClass();
        if (doSOwRon != null) {
            xuhRWx0Hg xuhrwx0hg = this.ezDzCv6;
            if (xuhrwx0hg.UgSSdblux <= 0 || xuhrwx0hg.HFMOOd6dn <= 0) {
                return;
            }
            if (list == null) {
                nATouEU = null;
            } else {
                nATouEU = EffectDef_wMIEmhTEE.nATouEU(list, EffectDef_wMIEmhTEE.f6rOkeW);
                if (nATouEU.length == 0) {
                    return;
                }
            }
            UgSSdblux(xuhrwx0hg.UgSSdblux, xuhrwx0hg.HFMOOd6dn);
            if (this.yzolvGg == 0) {
                return;
            }
            GLRender_iAknp iaknp = this.whjgU;
            iaknp.f6rOkeW(1);
            int i4 = this.yzolvGg;
            iaknp.getClass();
            GLES20.glBindTexture(3553, i4);
            iaknp.HFMOOd6dn(0, 0, xuhrwx0hg.UgSSdblux, xuhrwx0hg.HFMOOd6dn);
            iaknp.getClass();
            GLES20.glDisable(3042);
            int i5 = doSOwRon.f6rOkeW;
            iaknp.getClass();
            GLES20.glUseProgram(i5);
            int i6 = doSOwRon.ul9uLJUM;
            float[] ADIKda = ADIKda(fArr);
            iaknp.getClass();
            GLES20.glUniformMatrix4fv(i6, 1, false, ADIKda, 0);
            int i7 = doSOwRon.l844Z;
            iaknp.getClass();
            GLES20.glUniformMatrix4fv(i7, 1, false, fArr2, 0);
            int Ads_i8 = doSOwRon.HFMOOd6dn;
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            iaknp.getClass();
            GLES20.glUniform1f(Ads_i8, j8bBm6Bc);
            int UI_i9 = doSOwRon.ADIKda;
            int i10 = dSuqhX.f6rOkeW;
            iaknp.getClass();
            GLES20.glUniform1i(UI_i9, i10);
            int i11 = doSOwRon.AAWjF6fH;
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(dSuqhX.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            iaknp.getClass();
            GLES20.glUniform1f(i11, j8bBm6Bc2);
            int i12 = doSOwRon.QVd7WzeM;
            float f2 = xuhrwx0hg.UgSSdblux;
            float f3 = xuhrwx0hg.HFMOOd6dn;
            iaknp.getClass();
            GLES20.glUniform2f(i12, f2, f3);
            int i13 = doSOwRon.pCMOplmOO;
            iaknp.getClass();
            GLES20.glUniform1i(i13, 1);
            boolean f6rOkeW = f6rOkeW(doSOwRon, i3);
            iaknp.f6rOkeW(0);
            iaknp.getClass();
            GLES20.glBindTexture(i, i2);
            int i14 = doSOwRon.UgSSdblux;
            iaknp.getClass();
            GLES20.glUniform1i(i14, 0);
            l844Z(doSOwRon.whjgU, doSOwRon.ezDzCv6, floatBuffer, nATouEU);
            if (f6rOkeW) {
                AAWjF6fH(doSOwRon);
            }
            iaknp.getClass();
            GLES20.glEnable(3042);
        }
    }

    public final void whjgU(int i, int[] iArr) {
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            Long l = (Long) this.K9OlLG.remove(Integer.valueOf(iArr[i2]));
            if (l != null) {
                long longValue = l.longValue();
                String str = (String) this.VqSO4Lt.remove(Integer.valueOf(iArr[i2]));
                if (str != null) {
                    HashMap hashMap = this.kYyJL6z;
                    Long l2 = (Long) hashMap.get(str);
                    hashMap.put(str, Long.valueOf((l2 != null ? l2.longValue() : 0L) + longValue));
                }
            }
        }
        GLES20.glDeleteTextures(i, iArr, 0);
    }
}
