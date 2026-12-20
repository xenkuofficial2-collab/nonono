package defpackage;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class GLRender_V420hsL1o {
    public static final float[][] ADIKda = {new float[]{-1.0f, -1.0f}, new float[]{1.0f, -1.0f}, new float[]{-1.0f, 1.0f}, new float[]{-1.0f, 1.0f}, new float[]{1.0f, -1.0f}, new float[]{1.0f, 1.0f}};
    public final HashMap HFMOOd6dn;
    public int UgSSdblux;
    public int ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public int l844Z;
    public final float[] pCMOplmOO;
    public boolean ul9uLJUM;
    public final GLRender_iAknp whjgU;

    public GLRender_V420hsL1o(GLRender_eiF65DCY eif65dcy, tw5kSC8X tw5ksc8x) {
        eif65dcy.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = eif65dcy.f6rOkeW;
        this.UgSSdblux = -1;
        this.HFMOOd6dn = new HashMap();
        this.pCMOplmOO = new float[16];
    }

    public static final float whjgU(Map map, ObpsH obpsH, String str) {
        Float f = (Float) map.get(str);
        if (f != null) {
            return f.floatValue();
        }
        uPO8W l844Z = obpsH.l844Z(str);
        Float valueOf = l844Z != null ? Float.valueOf(l844Z.ezDzCv6) : null;
        return valueOf != null ? valueOf.floatValue() : TimelineKeyframeEngine.ezDzCv6;
    }

    public final int ezDzCv6(String str) {
        HashMap hashMap = this.HFMOOd6dn;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = Integer.valueOf(this.f6rOkeW.l844Z(this.ezDzCv6, str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x02b4, code lost:
    
        if (r0 < 1) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(float[] fArr, ixiNe ixine, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr2, float UI_f7, float f8, float Ads_f9, float f10, ObpsH obpsH, Map map, xPgZWIjS xpgzwijs, YdMsRNTMb ydMsRNTMb, aqA7R aqa7r) {
        int i;
        int i2;
        Object qTFpCLH;
        int Nz1TwXGk;
        boolean Ads_z;
        ixine.getClass();
        obpsH.getClass();
        map.getClass();
        int i3 = this.ezDzCv6;
        int i4 = 52000;
        GLRender_iAknp iaknp = this.whjgU;
        int i5 = 1;
        if (i3 == 0 || this.l844Z == 0) {
            if (!this.ul9uLJUM) {
                GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
                if (i3 == 0) {
                    String ezDzCv6 = xpgzwijs.ezDzCv6(0, "particular", "");
                    String ezDzCv62 = xpgzwijs.ezDzCv6(1, "particular", "");
                    if (ezDzCv6 == null || ezDzCv6.length() == 0 || ezDzCv62 == null || ezDzCv62.length() == 0) {
                        this.ul9uLJUM = true;
                        return false;
                    }
                    try {
                        qTFpCLH = Integer.valueOf(eif65dcy.whjgU(ezDzCv6, ezDzCv62));
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = 0;
                    }
                    int intValue = ((Number) qTFpCLH).intValue();
                    this.ezDzCv6 = intValue;
                    if (intValue == 0) {
                        this.ul9uLJUM = true;
                    } else {
                        eif65dcy.getClass();
                        int glGetAttribLocation = GLES20.glGetAttribLocation(intValue, "aParticle");
                        this.UgSSdblux = glGetAttribLocation;
                        if (glGetAttribLocation < 0) {
                            this.ul9uLJUM = true;
                        }
                    }
                }
                FloatBuffer udFZ2CUi = EffectDef_vg0.udFZ2CUi(936000);
                int i6 = 0;
                while (i6 < i4) {
                    float f11 = i6;
                    int i7 = i4;
                    int Ads_i8 = 0;
                    while (Ads_i8 < 6) {
                        float[] fArr3 = ADIKda[Ads_i8];
                        udFZ2CUi.put(f11);
                        int UI_i9 = i5;
                        udFZ2CUi.put(fArr3[0]);
                        udFZ2CUi.put(fArr3[UI_i9]);
                        Ads_i8++;
                        i5 = UI_i9;
                    }
                    i6++;
                    i4 = i7;
                }
                i = i4;
                int i10 = i5;
                udFZ2CUi.position(0);
                int[] iArr = new int[i10];
                eif65dcy.getClass();
                GLES20.glGenBuffers(i10, iArr, 0);
                int i11 = iArr[0];
                if (i11 == 0) {
                    i2 = 0;
                } else {
                    iaknp.getClass();
                    GLES20.glBindBuffer(34962, i11);
                    GLES20.glBufferData(34962, 3744000, udFZ2CUi, 35044);
                    GLES20.glBindBuffer(34962, 0);
                    i2 = iArr[0];
                }
                this.l844Z = i2;
                if (i2 == 0) {
                    this.ul9uLJUM = true;
                }
            }
            return false;
        }
        i = 52000;
        if ((whjgU(map, obpsH, "preRoll") / 1000.0f) + f6 >= TimelineKeyframeEngine.ezDzCv6 && whjgU(map, obpsH, "rate") > TimelineKeyframeEngine.ezDzCv6) {
            ObpsH obpsH2 = BP6Nf4N4.f6rOkeW;
            float whjgU = whjgU(map, obpsH, "rate");
            float j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(whjgU(map, obpsH, "lifeRandom"), TimelineKeyframeEngine.ezDzCv6, 1.0f) + 1.0f) * (whjgU(map, obpsH, "life") / 1000.0f) * 1.05f;
            if (j8bBm6Bc < 0.001f) {
                j8bBm6Bc = 0.001f;
            }
            uPO8W l844Z = BP6Nf4N4.f6rOkeW.l844Z("rate");
            float min = Math.min(l844Z != null ? l844Z.l844Z : whjgU, 4000.0f / j8bBm6Bc);
            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(j8bBm6Bc * min), 1, 4000);
            float min2 = Math.min(whjgU, min);
            int i12 = this.ezDzCv6;
            iaknp.getClass();
            GLES20.glUseProgram(i12);
            float[] fArr4 = this.pCMOplmOO;
            fArr4.getClass();
            Matrix.setIdentityM(fArr4, 0);
            Matrix.rotateM(fArr4, 0, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            Matrix.rotateM(fArr4, 0, ixine.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
            Matrix.rotateM(fArr4, 0, ixine.ul9uLJUM, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            for (uPO8W upo8w : obpsH.ul9uLJUM) {
                int ezDzCv63 = ezDzCv6(upo8w.K9OlLG);
                if (ezDzCv63 >= 0) {
                    Float f12 = (Float) map.get(upo8w.f6rOkeW);
                    float floatValue = f12 != null ? f12.floatValue() : upo8w.ezDzCv6;
                    iaknp.getClass();
                    GLES20.glUniform1f(ezDzCv63, floatValue);
                }
            }
            int ezDzCv64 = ezDzCv6("uVP");
            iaknp.getClass();
            GLES20.glUniformMatrix4fv(ezDzCv64, 1, false, fArr, 0);
            int ezDzCv65 = ezDzCv6("uCamRight");
            float f13 = fArr4[0];
            float f14 = fArr4[1];
            float f15 = fArr4[2];
            iaknp.getClass();
            GLES20.glUniform3f(ezDzCv65, f13, f14, f15);
            int ezDzCv66 = ezDzCv6("uCamUp");
            float f16 = fArr4[4];
            float f17 = fArr4[5];
            float f18 = fArr4[6];
            iaknp.getClass();
            GLES20.glUniform3f(ezDzCv66, f16, f17, f18);
            int ezDzCv67 = ezDzCv6("uOrigin");
            iaknp.getClass();
            GLES20.glUniform3f(ezDzCv67, f, f2, f3);
            int ezDzCv68 = ezDzCv6("uVPPrev");
            iaknp.getClass();
            GLES20.glUniformMatrix4fv(ezDzCv68, 1, false, fArr2, 0);
            int ezDzCv69 = ezDzCv6("uOriginPrev");
            iaknp.getClass();
            GLES20.glUniform3f(ezDzCv69, UI_f7, f8, Ads_f9);
            int ezDzCv610 = ezDzCv6("uShutter");
            iaknp.getClass();
            GLES20.glUniform1f(ezDzCv610, f10);
            int ezDzCv611 = ezDzCv6("uComp");
            iaknp.getClass();
            GLES20.glUniform2f(ezDzCv611, f4, f5);
            int ezDzCv612 = ezDzCv6("uTime");
            iaknp.getClass();
            GLES20.glUniform1f(ezDzCv612, f6);
            iaknp.getClass();
            GLES20.glUniform1f(ezDzCv6("uPool"), Nz1TwXGk2);
            int ezDzCv613 = ezDzCv6("uLattice");
            iaknp.getClass();
            GLES20.glUniform1f(ezDzCv613, min);
            int ezDzCv614 = ezDzCv6("uRate");
            iaknp.getClass();
            GLES20.glUniform1f(ezDzCv614, min2);
            ObpsH obpsH3 = BP6Nf4N4.f6rOkeW;
            float whjgU2 = whjgU(map, obpsH, "tailLength");
            float whjgU3 = whjgU(map, obpsH, "tailSegments");
            if (whjgU2 > TimelineKeyframeEngine.ezDzCv6) {
                Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.rint(whjgU3), 1, 12) + 1;
                int i13 = i / (Nz1TwXGk2 < 1 ? 1 : Nz1TwXGk2);
                if (Nz1TwXGk > i13) {
                    Nz1TwXGk = i13;
                }
            }
            Nz1TwXGk = 1;
            iaknp.getClass();
            GLES20.glUniform1f(ezDzCv6("uSegCount"), Nz1TwXGk);
            int min3 = aqa7r == null ? 0 : Math.min(48, Math.min(48, 48));
            int ezDzCv615 = ezDzCv6("uHistCount");
            if (ezDzCv615 >= 0) {
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv615, min3);
            }
            if (aqa7r != null && min3 > 0) {
                int ezDzCv616 = ezDzCv6("uHist[0]");
                if (ezDzCv616 >= 0) {
                    float[] fArr5 = (float[]) aqa7r.f6rOkeW;
                    iaknp.getClass();
                    GLES20.glUniform3fv(ezDzCv616, min3, fArr5, 0);
                }
                int ezDzCv617 = ezDzCv6("uHistStart");
                if (ezDzCv617 >= 0) {
                    float f19 = aqa7r.whjgU;
                    iaknp.getClass();
                    GLES20.glUniform1f(ezDzCv617, f19);
                }
                int ezDzCv618 = ezDzCv6("uHistStep");
                if (ezDzCv618 >= 0) {
                    float f20 = aqa7r.ezDzCv6;
                    iaknp.getClass();
                    GLES20.glUniform1f(ezDzCv618, f20);
                }
            }
            int ezDzCv619 = ezDzCv6("uSprite");
            if (ezDzCv619 >= 0) {
                iaknp.getClass();
                GLES20.glUniform1i(ezDzCv619, 1);
            }
            boolean z2 = (ydMsRNTMb == null || ydMsRNTMb.f6rOkeW == 0) ? false : true;
            int ezDzCv620 = ezDzCv6("uSpriteOn");
            if (ezDzCv620 >= 0) {
                float f21 = z2 ? 1.0f : 0.0f;
                iaknp.getClass();
                GLES20.glUniform1f(ezDzCv620, f21);
            }
            if (!z2 || ydMsRNTMb == null) {
                Ads_z = false;
            } else {
                int ezDzCv621 = ezDzCv6("uSpriteRect");
                if (ezDzCv621 >= 0) {
                    float f22 = ydMsRNTMb.whjgU;
                    float f23 = ydMsRNTMb.ezDzCv6;
                    float f24 = ydMsRNTMb.ul9uLJUM;
                    float f25 = ydMsRNTMb.l844Z;
                    iaknp.getClass();
                    GLES20.glUniform4f(ezDzCv621, f22, f23, f24, f25);
                }
                int ezDzCv622 = ezDzCv6("uSpriteAspect");
                if (ezDzCv622 >= 0) {
                    float f26 = ydMsRNTMb.UgSSdblux;
                    iaknp.getClass();
                    GLES20.glUniform1f(ezDzCv622, f26);
                }
                iaknp.f6rOkeW(1);
                GLES20.glBindTexture(3553, ydMsRNTMb.f6rOkeW);
                iaknp.f6rOkeW(0);
                Ads_z = true;
            }
            int i14 = this.l844Z;
            iaknp.getClass();
            GLES20.glBindBuffer(34962, i14);
            int i15 = this.UgSSdblux;
            iaknp.getClass();
            GLES20.glEnableVertexAttribArray(i15);
            int i16 = this.UgSSdblux;
            iaknp.getClass();
            GLES20.glVertexAttribPointer(i16, 3, 5126, false, 0, 0);
            iaknp.getClass();
            GLES20.glDrawArrays(4, 0, Nz1TwXGk2 * Nz1TwXGk * 6);
            EffectDef_uz.O6GpiiET(iaknp, this.UgSSdblux);
            if (Ads_z) {
                iaknp.f6rOkeW(1);
                GLES20.glBindTexture(3553, 0);
                iaknp.f6rOkeW(0);
                return true;
            }
        }
        return true;
    }
}
