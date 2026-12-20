package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.Ads_io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_A1FpYw3H5 {
    public static final GLRender_HYm8sK ETXmI = new GLRender_HYm8sK();
    public static final float[] yzolvGg = {2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, -1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public final GLRender_hvyN5 AAWjF6fH;
    public final int ADIKda;
    public final int HFMOOd6dn;
    public final HashMap QVd7WzeM;
    public final int UgSSdblux;
    public final UI_PxYfQ ezDzCv6;
    public final GLRender_q04aYW f6rOkeW;
    public final int l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final GLRender_K1OeN2 whjgU;

    public GLRender_A1FpYw3H5(Context context, UI_PxYfQ pxYfQ, GLRender_Bf9bOH bf9bOH) {
        context.getClass();
        rQxAQQ jFnKp = AudioDecodeAAC_Merged.jFnKp(context);
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        this.f6rOkeW = new GLRender_q04aYW(pxYfQ, bf9bOH, jFnKp, cacheDir, "edit3d");
        this.whjgU = new GLRender_K1OeN2(new Ww9PdhNP(2, ETXmI, GLRender_HYm8sK.class, "linkProgram", "linkProgram(Ljava/lang/String;Ljava/lang/String;)I", 0, 0, 0));
        this.ezDzCv6 = pxYfQ;
        gUgBW1mY gugbw1my = I07yPI.f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            I07yPI.l844Z = pxYfQ;
            gugbw1my.A05T2PMh();
            int f6rOkeW = GLRender_HYm8sK.f6rOkeW("\n            attribute vec2 aPos;\n            attribute vec2 aTex;\n            uniform mat4 uMvp;\n            varying vec2 vTex;\n            void main() {\n                gl_Position = uMvp * vec4(aPos, 0.0, 1.0);\n                vTex = aTex;\n            }\n        ", "\n            precision mediump float;\n            uniform sampler2D uTex;\n            uniform float uAlpha;\n            varying vec2 vTex;\n            void main() {\n                gl_FragColor = texture2D(uTex, vTex) * uAlpha;\n            }\n        ");
            this.ul9uLJUM = f6rOkeW;
            this.l844Z = GLES20.glGetAttribLocation(f6rOkeW, "aPos");
            this.UgSSdblux = GLES20.glGetAttribLocation(f6rOkeW, "aTex");
            this.HFMOOd6dn = GLES20.glGetUniformLocation(f6rOkeW, "uMvp");
            this.pCMOplmOO = GLES20.glGetUniformLocation(f6rOkeW, "uTex");
            this.ADIKda = GLES20.glGetUniformLocation(f6rOkeW, "uAlpha");
            this.AAWjF6fH = new GLRender_hvyN5(new EffectDef_XjXER(23));
            this.QVd7WzeM = new HashMap();
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03d9  */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(int i, int i2, PoseTrack_gUo9vfan guo9vfan, Rm7UYhg rm7UYhg, PoseTrack_GLtgT5Hin gLtgT5Hin, float f) {
        float f2;
        Float f3;
        PoseTrack_gUo9vfan guo9vfan2;
        PoseTrack_gUo9vfan guo9vfan3;
        float[] fArr;
        ixiNe ixine;
        PacQlE7b pacQlE7b;
        DataModel_yluye yluyeVar;
        int i3;
        char c;
        int i4;
        int i5;
        int i6;
        float f4;
        boolean Ads_z;
        char c2;
        int i7;
        Integer valueOf;
        int Ads_i8;
        int UI_i9;
        int i10;
        ?? r1;
        int i11;
        int intValue;
        float f5;
        float f6;
        rm7UYhg.getClass();
        gLtgT5Hin.getClass();
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i, i2);
        Float valueOf2 = Float.valueOf(1.0f);
        GLES20.glClearColor(0.11f, 0.11f, 0.12f, 1.0f);
        GLES20.glClear(16384);
        if (guo9vfan == null) {
            return false;
        }
        String str = gLtgT5Hin.ezDzCv6;
        if (str != null) {
            List<kwxop> list = guo9vfan.ADIKda;
            float UI_f7 = 0.12f;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            for (kwxop kwxopVar : list) {
                if (EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, str)) {
                    kwxopVar = kwxop.f6rOkeW(kwxopVar, null, null, null, P70L5.QsFrG(kwxopVar.ul9uLJUM, P70L5.VIhQS3(new DataModel_yluye("emissiveFactor.r", Float.valueOf(UI_f7)), new DataModel_yluye("emissiveFactor.g", Float.valueOf(0.36f)), new DataModel_yluye("emissiveFactor.Ads_b", Float.valueOf(0.9f)), new DataModel_yluye("emissiveStrength", valueOf2))), null, null, false, Token.CASE);
                }
                arrayList.add(kwxopVar);
                UI_f7 = 0.12f;
            }
            f3 = valueOf2;
            f2 = 1.0f;
            guo9vfan2 = PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, arrayList, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217471);
        } else {
            f2 = 1.0f;
            f3 = valueOf2;
            guo9vfan2 = guo9vfan;
        }
        float f8 = guo9vfan2.pCMOplmOO;
        float Ads_f9 = guo9vfan2.HFMOOd6dn;
        this.f6rOkeW.j8bBm6Bc(MediaCodec_L8WylxF6.O6GpiiET(guo9vfan2));
        float f10 = f < f2 ? f2 : f;
        float f11 = (i * f10) / (i2 < 1 ? 1 : i2);
        float[] ul9uLJUM = rm7UYhg.ul9uLJUM(Ads_f9, f8, f10);
        ixiNe f6rOkeW = rm7UYhg.f6rOkeW(f10);
        boolean z2 = gLtgT5Hin.f6rOkeW;
        HashMap hashMap = this.QVd7WzeM;
        if (z2) {
            float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.LyrUgTu(f11, f10, f6rOkeW, rm7UYhg.whjgU(f10, Math.max(Ads_f9, f8) * 4.0f)), ul9uLJUM);
            GLRender_hvyN5 hvyn5 = this.AAWjF6fH;
            int i12 = hvyn5.ul9uLJUM;
            int i13 = hvyn5.whjgU;
            hashMap.getClass();
            Float valueOf3 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
            guo9vfan3 = guo9vfan2;
            if (!EffectDef_kpF3wsvz.efpUr(hvyn5.l844Z, new DataModel_yluye(Float.valueOf(Ads_f9), Float.valueOf(f8)))) {
                hvyn5.l844Z = new DataModel_yluye(Float.valueOf(Ads_f9), Float.valueOf(f8));
                float max = Math.max(Ads_f9, f8);
                if (max < f2) {
                    max = f2;
                }
                float f12 = max / 6.0f;
                fArr = ul9uLJUM;
                ixine = f6rOkeW;
                double d = f12;
                if (d < 1.0E-6d) {
                    d = 1.0E-6d;
                }
                f5 = 0.75f;
                float pow = (float) Math.pow(10.0d, Math.floor(Math.log10(d)));
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(f3, Float.valueOf(2.0f), Float.valueOf(5.0f), Float.valueOf(10.0f));
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                Iterator it = w1oFEcp8.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Float.valueOf(((Number) it.next()).floatValue() * pow));
                }
                int size = arrayList2.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj = arrayList2.get(i14);
                    i14++;
                    Number number = (Number) obj;
                    if (number.floatValue() >= f12 * 0.75f) {
                        float floatValue = number.floatValue();
                        float Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (((max * 4.0f) / 2.0f) / floatValue), 2, 60) * floatValue;
                        float f13 = Ads_f9 / 2.0f;
                        ArrayList arrayList3 = new ArrayList();
                        float f14 = -Nz1TwXGk;
                        float f15 = f14;
                        while (true) {
                            float f16 = floatValue / 2.0f;
                            if (f15 > Nz1TwXGk + f16) {
                                break;
                            }
                            if (Math.abs(f15) > f16) {
                                float f17 = f13 + f15;
                                f6 = Nz1TwXGk;
                                kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(Float.valueOf(f17), Float.valueOf(f8), Float.valueOf(f14), Float.valueOf(f17), Float.valueOf(f8), Float.valueOf(Nz1TwXGk)), arrayList3);
                                kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(Float.valueOf(f13 - f6), Float.valueOf(f8), Float.valueOf(f15), Float.valueOf(f13 + f6), Float.valueOf(f8), Float.valueOf(f15)), arrayList3);
                            } else {
                                f6 = Nz1TwXGk;
                            }
                            f15 += floatValue;
                            Nz1TwXGk = f6;
                        }
                        float f18 = Nz1TwXGk;
                        hvyn5.UgSSdblux = as1.l844Z(arrayList3);
                        hvyn5.HFMOOd6dn = arrayList3.size() / 3;
                        hvyn5.pCMOplmOO = as1.l844Z(oq9Xze3p.w1oFEcp8(Float.valueOf(f13 - f18), Float.valueOf(f8), valueOf3, Float.valueOf(f13 + f18), Float.valueOf(f8), valueOf3, Float.valueOf(f13), Float.valueOf(f8), Float.valueOf(f14), Float.valueOf(f13), Float.valueOf(f8), Float.valueOf(f18)));
                    } else {
                        f2 = 1.0f;
                    }
                }
                MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                return false;
            }
            fArr = ul9uLJUM;
            ixine = f6rOkeW;
            f5 = 0.75f;
            GLES20.glUseProgram(hvyn5.f6rOkeW);
            GLES20.glUniformMatrix4fv(hvyn5.ezDzCv6, 1, false, BeCsUfuE, 0);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            GLES20.glEnableVertexAttribArray(i13);
            FloatBuffer floatBuffer = hvyn5.UgSSdblux;
            if (floatBuffer != null) {
                GLES20.glVertexAttribPointer(hvyn5.whjgU, 3, 5126, false, 0, (Buffer) floatBuffer);
                hashMap.put(Integer.valueOf(i13), floatBuffer);
                float f19 = f2;
                GLES20.glUniform4f(i12, f19, f19, f19, 0.13f);
                GLES20.glDrawArrays(1, 0, hvyn5.HFMOOd6dn);
            }
            FloatBuffer floatBuffer2 = hvyn5.pCMOplmOO;
            if (floatBuffer2 != null) {
                GLES20.glVertexAttribPointer(hvyn5.whjgU, 3, 5126, false, 0, (Buffer) floatBuffer2);
                hashMap.put(Integer.valueOf(i13), floatBuffer2);
                float f20 = f5;
                GLES20.glUniform4f(i12, 0.92f, 0.3f, 0.34f, f20);
                GLES20.glDrawArrays(1, 0, 2);
                GLES20.glUniform4f(i12, 0.32f, 0.52f, 0.96f, f20);
                GLES20.glDrawArrays(1, 2, 2);
            }
            GLES20.glDisableVertexAttribArray(i13);
            GLES20.glDisable(3042);
        } else {
            guo9vfan3 = guo9vfan2;
            fArr = ul9uLJUM;
            ixine = f6rOkeW;
        }
        ixiNe ixine2 = ixine;
        float[] BeCsUfuE2 = DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.LyrUgTu(f11, f10, ixine2, rm7UYhg.whjgU(f10, Math.max(Ads_f9, f8))), fArr);
        GLRender_K1OeN2 k1OeN2 = this.whjgU;
        int[] iArr = k1OeN2.ul9uLJUM;
        gUgBW1mY gugbw1my = I07yPI.f6rOkeW;
        PacQlE7b pacQlE7b2 = k1OeN2.whjgU;
        gUgBW1mY gugbw1my2 = I07yPI.f6rOkeW;
        gugbw1my2.DeqBrqJkz();
        try {
            PoseTrack_gUo9vfan guo9vfan4 = guo9vfan3;
            if (EffectDef_kpF3wsvz.efpUr(I07yPI.ezDzCv6, new DataModel_yluye(guo9vfan4.whjgU, guo9vfan4.O6GpiiET)) && (pacQlE7b = I07yPI.ul9uLJUM) != null) {
                if (pacQlE7b != pacQlE7b2) {
                    pacQlE7b.HFMOOd6dn = true;
                }
                yluyeVar = new DataModel_yluye(pacQlE7b, pacQlE7b.whjgU());
                if (yluyeVar != null) {
                    if (k1OeN2.whjgU != null) {
                        k1OeN2.whjgU();
                    }
                    i5 = i2;
                    valueOf = null;
                    i7 = 36160;
                    Ads_z = false;
                    c2 = 34962;
                    f4 = 1.0f;
                } else {
                    PacQlE7b pacQlE7b3 = (PacQlE7b) yluyeVar.ADIKda;
                    List<C0H48ggj> list2 = (List) yluyeVar.AAWjF6fH;
                    if (k1OeN2.ezDzCv6 == 0) {
                        i3 = 4;
                        k1OeN2.ezDzCv6 = ((Number) k1OeN2.f6rOkeW.invoke("\n        attribute vec3 aPosition;\n        attribute float aWeight;\n        uniform mat4 uMvp;\n        varying float vWeight;\n        void main() {\n            gl_Position = uMvp * vec4(aPosition, 1.0);\n            vWeight = aWeight;\n        }\n    ", "\n        precision mediump float;\n        varying float vWeight;\n        void main() {\n            float w = clamp(vWeight, 0.0, 1.0) * 3.0;\n            vec3 blue = vec3(0.0, 0.0, 1.0);\n            vec3 green = vec3(0.0, 1.0, 0.0);\n            vec3 yellow = vec3(1.0, 1.0, 0.0);\n            vec3 red = vec3(1.0, 0.0, 0.0);\n            vec3 color = w < 1.0 ? mix(blue, green, w) :\n                (w < 2.0 ? mix(green, yellow, w - 1.0) : mix(yellow, red, w - 2.0));\n            gl_FragColor = vec4(color, 1.0);\n        }\n    ")).intValue();
                    } else {
                        i3 = 4;
                    }
                    if (k1OeN2.whjgU != pacQlE7b3) {
                        if (iArr[0] != 0) {
                            Ads_i8 = 2;
                            GLES20.glDeleteBuffers(2, iArr, 0);
                        } else {
                            Ads_i8 = 2;
                        }
                        GLES20.glGenBuffers(Ads_i8, iArr, 0);
                        GLES20.glBindBuffer(34962, iArr[0]);
                        float[] fArr2 = pacQlE7b3.whjgU;
                        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(fArr2.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
                        asFloatBuffer.put(fArr2);
                        asFloatBuffer.position(0);
                        i4 = 34962;
                        GLES20.glBufferData(34962, fArr2.length * 4, asFloatBuffer, 35044);
                        GLES20.glBindBuffer(34962, iArr[1]);
                        c = 1;
                        GLES20.glBufferData(34962, pacQlE7b3.f6rOkeW.whjgU.length * 4, null, 35048);
                        k1OeN2.whjgU = pacQlE7b3;
                    } else {
                        c = 1;
                        i4 = 34962;
                    }
                    GLES20.glBindBuffer(i4, iArr[c]);
                    for (C0H48ggj c0H48ggj : list2) {
                        int i15 = c0H48ggj.f6rOkeW;
                        float[] fArr3 = c0H48ggj.whjgU;
                        int length = fArr3.length * 4;
                        int[] iArr2 = iArr;
                        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(fArr3.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
                        asFloatBuffer2.put(fArr3);
                        asFloatBuffer2.position(0);
                        GLES20.glBufferSubData(34962, i15 * 4, length, asFloatBuffer2);
                        iArr = iArr2;
                    }
                    int[] iArr3 = iArr;
                    i5 = i2;
                    DataModel_yluye VIhQS3 = EffectDef_AzTh91e.VIhQS3(33554432L, i, i5);
                    int intValue2 = ((Number) VIhQS3.ADIKda).intValue();
                    int intValue3 = ((Number) VIhQS3.AAWjF6fH).intValue();
                    if (k1OeN2.pCMOplmOO == intValue2 && k1OeN2.ADIKda == intValue3 && k1OeN2.l844Z != 0) {
                        i6 = 36160;
                    } else {
                        k1OeN2.f6rOkeW();
                        k1OeN2.pCMOplmOO = intValue2;
                        k1OeN2.ADIKda = intValue3;
                        int[] iArr4 = new int[1];
                        GLES20.glGenTextures(1, iArr4, 0);
                        int i16 = iArr4[0];
                        k1OeN2.UgSSdblux = i16;
                        GLES20.glBindTexture(3553, i16);
                        GLES20.glTexParameteri(3553, 10241, 9729);
                        GLES20.glTexParameteri(3553, 10240, 9729);
                        GLES20.glTexParameteri(3553, 10242, 33071);
                        GLES20.glTexParameteri(3553, 10243, 33071);
                        GLES20.glTexImage2D(3553, 0, 6408, intValue2, intValue3, 0, 6408, 5121, null);
                        GLES20.glGenRenderbuffers(1, iArr4, 0);
                        int i17 = iArr4[0];
                        k1OeN2.HFMOOd6dn = i17;
                        GLES20.glBindRenderbuffer(36161, i17);
                        GLES20.glRenderbufferStorage(36161, 33189, intValue2, intValue3);
                        GLES20.glGenFramebuffers(1, iArr4, 0);
                        int i18 = iArr4[0];
                        k1OeN2.l844Z = i18;
                        i6 = 36160;
                        GLES20.glBindFramebuffer(36160, i18);
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, k1OeN2.UgSSdblux, 0);
                        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, k1OeN2.HFMOOd6dn);
                        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                            Analytics_xd5R7wH.UgSSdblux("Check failed.");
                            return false;
                        }
                    }
                    GLES20.glBindFramebuffer(i6, k1OeN2.l844Z);
                    GLES20.glViewport(0, 0, k1OeN2.pCMOplmOO, k1OeN2.ADIKda);
                    GLES20.glDisable(3042);
                    GLES20.glDisable(2884);
                    GLES20.glDisable(3089);
                    GLES20.glEnable(2929);
                    GLES20.glDepthFunc(515);
                    GLES20.glDepthMask(true);
                    GLES20.glColorMask(true, true, true, true);
                    GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    f4 = 1.0f;
                    GLES20.glClearDepthf(1.0f);
                    GLES20.glClear(16640);
                    GLES20.glUseProgram(k1OeN2.ezDzCv6);
                    GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(k1OeN2.ezDzCv6, "uMvp"), 1, false, BeCsUfuE2, 0);
                    int glGetAttribLocation = GLES20.glGetAttribLocation(k1OeN2.ezDzCv6, "aPosition");
                    int glGetAttribLocation2 = GLES20.glGetAttribLocation(k1OeN2.ezDzCv6, "aWeight");
                    GLES20.glBindBuffer(34962, iArr3[0]);
                    GLES20.glEnableVertexAttribArray(glGetAttribLocation);
                    GLES20.glVertexAttribPointer(glGetAttribLocation, 3, 5126, false, 12, 0);
                    GLES20.glBindBuffer(34962, iArr3[1]);
                    GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
                    GLES20.glVertexAttribPointer(glGetAttribLocation2, 1, 5126, false, 4, 0);
                    Ads_z = false;
                    GLES20.glBindBuffer(34963, 0);
                    GLES20.glDrawArrays(i3, 0, pacQlE7b3.f6rOkeW.whjgU.length);
                    GLES20.glDisableVertexAttribArray(glGetAttribLocation);
                    GLES20.glDisableVertexAttribArray(glGetAttribLocation2);
                    c2 = 34962;
                    GLES20.glBindBuffer(34962, 0);
                    GLES20.glDisable(2929);
                    GLES20.glDepthMask(false);
                    i7 = 36160;
                    GLES20.glBindFramebuffer(36160, 0);
                    valueOf = Integer.valueOf(k1OeN2.UgSSdblux);
                }
                if (valueOf == null) {
                    intValue = valueOf.intValue();
                    i11 = i7;
                    r1 = Ads_z;
                    i10 = i5;
                    UI_i9 = i;
                } else {
                    UI_i9 = i;
                    i10 = i2;
                    r1 = 0;
                    i11 = 36160;
                    LPY1tlpd LjzdkTaiR = GLRender_q04aYW.LjzdkTaiR(this.f6rOkeW, guo9vfan4, BeCsUfuE2, UI_i9, i10, (-f11) / 2.0f, (-f10) / 2.0f, f11, f10, false, hashMap, false, EffectDef_a21.CaRhJh1(fArr, ixine2, f10, AT7YH2do.f6rOkeW(guo9vfan4.ETXmI, "world", TimelineKeyframeEngine.ezDzCv6, null, null, null, null, false, null, null, 1022), fArr), gLtgT5Hin.ul9uLJUM, gLtgT5Hin.UgSSdblux, 0, null, false, 115712);
                    Integer valueOf4 = LjzdkTaiR != null ? Integer.valueOf(LjzdkTaiR.f6rOkeW) : null;
                    if (valueOf4 == null) {
                        return false;
                    }
                    intValue = valueOf4.intValue();
                }
                GLES20.glBindFramebuffer(i11, r1);
                GLES20.glViewport(r1, r1, UI_i9, i10);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 771);
                GLES20.glUseProgram(this.ul9uLJUM);
                GLES20.glUniformMatrix4fv(this.HFMOOd6dn, 1, r1, yzolvGg, r1);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, intValue);
                GLES20.glUniform1i(this.pCMOplmOO, r1);
                GLES20.glUniform1f(this.ADIKda, !gLtgT5Hin.whjgU ? 0.45f : f4);
                GLES20.glBindBuffer(34962, r1);
                int i19 = this.l844Z;
                GLES20.glEnableVertexAttribArray(i19);
                FloatBuffer floatBuffer3 = GLRender_yePm35I.f6rOkeW;
                GLES20.glVertexAttribPointer(this.l844Z, 2, 5126, false, 0, (Buffer) floatBuffer3);
                int i20 = this.UgSSdblux;
                GLES20.glEnableVertexAttribArray(i20);
                FloatBuffer floatBuffer4 = GLRender_yePm35I.whjgU;
                GLES20.glVertexAttribPointer(this.UgSSdblux, 2, 5126, false, 0, (Buffer) floatBuffer4);
                hashMap.put(Integer.valueOf(i19), floatBuffer3);
                hashMap.put(Integer.valueOf(i20), floatBuffer4);
                GLES20.glDrawArrays(5, r1, 4);
                GLES20.glDisableVertexAttribArray(i19);
                GLES20.glDisableVertexAttribArray(i20);
                GLES20.glDisable(3042);
                return true;
            }
            yluyeVar = null;
            if (yluyeVar != null) {
            }
            if (valueOf == null) {
            }
            GLES20.glBindFramebuffer(i11, r1);
            GLES20.glViewport(r1, r1, UI_i9, i10);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
            GLES20.glUseProgram(this.ul9uLJUM);
            GLES20.glUniformMatrix4fv(this.HFMOOd6dn, 1, r1, yzolvGg, r1);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, intValue);
            GLES20.glUniform1i(this.pCMOplmOO, r1);
            GLES20.glUniform1f(this.ADIKda, !gLtgT5Hin.whjgU ? 0.45f : f4);
            GLES20.glBindBuffer(34962, r1);
            int i192 = this.l844Z;
            GLES20.glEnableVertexAttribArray(i192);
            FloatBuffer floatBuffer32 = GLRender_yePm35I.f6rOkeW;
            GLES20.glVertexAttribPointer(this.l844Z, 2, 5126, false, 0, (Buffer) floatBuffer32);
            int i202 = this.UgSSdblux;
            GLES20.glEnableVertexAttribArray(i202);
            FloatBuffer floatBuffer42 = GLRender_yePm35I.whjgU;
            GLES20.glVertexAttribPointer(this.UgSSdblux, 2, 5126, false, 0, (Buffer) floatBuffer42);
            hashMap.put(Integer.valueOf(i192), floatBuffer32);
            hashMap.put(Integer.valueOf(i202), floatBuffer42);
            GLES20.glDrawArrays(5, r1, 4);
            GLES20.glDisableVertexAttribArray(i192);
            GLES20.glDisableVertexAttribArray(i202);
            GLES20.glDisable(3042);
            return true;
        } finally {
            gugbw1my2.A05T2PMh();
        }
    }

    public final void whjgU() {
        if (I07yPI.ezDzCv6() == this.ezDzCv6) {
            gUgBW1mY gugbw1my = I07yPI.f6rOkeW;
            gugbw1my.DeqBrqJkz();
            try {
                I07yPI.l844Z = null;
            } finally {
                gugbw1my.A05T2PMh();
            }
        }
        this.whjgU.whjgU();
        this.f6rOkeW.close();
        GLES20.glDeleteProgram(this.AAWjF6fH.f6rOkeW);
        GLES20.glDeleteProgram(this.ul9uLJUM);
    }
}
