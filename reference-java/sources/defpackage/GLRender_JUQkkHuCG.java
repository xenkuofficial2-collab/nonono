package defpackage;

import android.opengl.GLES20;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_JUQkkHuCG {
    public int AAWjF6fH;
    public Boolean ADIKda;
    public int HFMOOd6dn;
    public boolean LyrUgTu;
    public int UgSSdblux;
    public final GLRender_iAknp ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public int l844Z;
    public boolean pCMOplmOO;
    public int ul9uLJUM;
    public final FloatBuffer wZgCypW;
    public final Graphics_CemLrv whjgU;
    public int QVd7WzeM = -1;
    public int ETXmI = -1;
    public int yzolvGg = -1;

    public GLRender_JUQkkHuCG(GLRender_eiF65DCY eif65dcy, Graphics_CemLrv cemLrv) {
        this.f6rOkeW = eif65dcy;
        this.whjgU = cemLrv;
        this.ezDzCv6 = eif65dcy.f6rOkeW;
        FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
        this.wZgCypW = GLRender_yePm35I.ezDzCv6(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    }

    public final void ezDzCv6(float f, int i) {
        int i2 = this.AAWjF6fH;
        GLRender_iAknp iaknp = this.ezDzCv6;
        iaknp.getClass();
        GLES20.glUseProgram(i2);
        int i3 = this.QVd7WzeM;
        iaknp.getClass();
        GLES20.glUniform1f(i3, f);
        iaknp.f6rOkeW(0);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i);
        int i4 = this.ETXmI;
        iaknp.getClass();
        GLES20.glUniform1i(i4, 0);
        iaknp.getClass();
        GLES20.glBindBuffer(34962, 0);
        int i5 = this.yzolvGg;
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i5);
        FloatBuffer floatBuffer = this.wZgCypW;
        EffectDef_vg0.vnhhF08tq(floatBuffer);
        GLRender_iAknp.ezDzCv6(iaknp, this.yzolvGg, floatBuffer);
        iaknp.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        int i6 = this.yzolvGg;
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e0, code lost:
    
        if (r16.l844Z != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0041, code lost:
    
        if (r4 >= 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f6rOkeW(int i, int i2, int i3, int i4, nBiOh nbioh) {
        boolean Ads_z;
        if (!this.LyrUgTu && i4 > 0) {
            if (this.AAWjF6fH == 0) {
                int intValue = ((Number) this.whjgU.invoke("\nattribute vec2 aPosition;\nvarying vec2 vUv;\nvoid main() { gl_Position = vec4(aPosition, 0.0, 1.0); vUv = aPosition * 0.5 + 0.5; }\n", "\nprecision mediump float;\nuniform sampler2D uTexture;\nuniform float uWeight;\nvarying vec2 vUv;\nvoid main() { gl_FragColor = texture2D(uTexture, vUv) * uWeight; }\n")).intValue();
                if (intValue != 0) {
                    this.AAWjF6fH = intValue;
                    this.QVd7WzeM = GLES20.glGetUniformLocation(intValue, "uWeight");
                    this.ETXmI = GLES20.glGetUniformLocation(intValue, "uTexture");
                    int glGetAttribLocation = GLES20.glGetAttribLocation(intValue, "aPosition");
                    this.yzolvGg = glGetAttribLocation;
                }
                this.LyrUgTu = true;
                return false;
            }
            if (this.ADIKda == null) {
                String glGetString = GLES20.glGetString(7938);
                if (glGetString == null) {
                    glGetString = "";
                }
                if (FrFCZD.UhKhm3qDn(glGetString, "OpenGL ES 3", false)) {
                    String glGetString2 = GLES20.glGetString(7939);
                    List<String> vMWSEP5G = FrFCZD.vMWSEP5G(glGetString2 != null ? glGetString2 : "", new char[]{' '});
                    if (!vMWSEP5G.isEmpty()) {
                        for (String str : vMWSEP5G) {
                            if (EffectDef_kpF3wsvz.efpUr(str, "GL_EXT_color_buffer_half_float") || EffectDef_kpF3wsvz.efpUr(str, "GL_EXT_color_buffer_float")) {
                                Ads_z = true;
                                break;
                            }
                        }
                    }
                }
                Ads_z = false;
                this.ADIKda = Boolean.valueOf(Ads_z);
            }
            boolean efpUr = EffectDef_kpF3wsvz.efpUr(this.ADIKda, Boolean.TRUE);
            int i5 = this.ul9uLJUM;
            GLRender_iAknp iaknp = this.ezDzCv6;
            if (i5 == 0 || this.UgSSdblux != i2 || this.HFMOOd6dn != i3 || this.pCMOplmOO != efpUr) {
                l844Z();
                this.ul9uLJUM = ul9uLJUM(i2, i3, false);
                this.l844Z = ul9uLJUM(i2, i3, efpUr);
                this.pCMOplmOO = efpUr;
                this.UgSSdblux = i2;
                this.HFMOOd6dn = i3;
                iaknp.getClass();
                GLES20.glBindTexture(3553, 0);
                if (this.ul9uLJUM != 0) {
                }
            }
            float f = 1.0f / i4;
            whjgU(this.l844Z);
            iaknp.getClass();
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                if (!this.pCMOplmOO) {
                    whjgU(i);
                    return false;
                }
                this.ADIKda = Boolean.FALSE;
                l844Z();
                return f6rOkeW(i, i2, i3, i4, nbioh);
            }
            iaknp.getClass();
            GLES20.glViewport(0, 0, i2, i3);
            iaknp.getClass();
            GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            iaknp.getClass();
            GLES20.glClear(16384);
            boolean z2 = false;
            for (int i6 = 0; i6 < i4; i6++) {
                whjgU(this.ul9uLJUM);
                iaknp.getClass();
                GLES20.glViewport(0, 0, i2, i3);
                iaknp.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                iaknp.getClass();
                GLES20.glClear(16384);
                iaknp.getClass();
                GLES20.glEnable(3042);
                iaknp.getClass();
                GLES20.glBlendFunc(1, 771);
                if (((Boolean) nbioh.invoke(Integer.valueOf(i6))).booleanValue()) {
                    whjgU(this.l844Z);
                    iaknp.getClass();
                    GLES20.glViewport(0, 0, i2, i3);
                    iaknp.getClass();
                    GLES20.glEnable(3042);
                    iaknp.getClass();
                    GLES20.glBlendFunc(1, 1);
                    ezDzCv6(f, this.ul9uLJUM);
                    z2 = true;
                } else if (!z2) {
                    whjgU(i);
                    return false;
                }
            }
            whjgU(i);
            iaknp.getClass();
            GLES20.glViewport(0, 0, i2, i3);
            iaknp.getClass();
            GLES20.glDisable(3042);
            ezDzCv6(1.0f, this.l844Z);
            iaknp.getClass();
            GLES20.glEnable(3042);
            iaknp.getClass();
            GLES20.glBlendFunc(1, 771);
            return z2;
        }
        return false;
    }

    public final void l844Z() {
        int[] iArr = {this.ul9uLJUM, this.l844Z};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        if (!arrayList.isEmpty()) {
            GLES20.glDeleteTextures(arrayList.size(), BVWVeKmIb.VlVBNV4cW(arrayList), 0);
        }
        this.ul9uLJUM = 0;
        this.l844Z = 0;
        this.UgSSdblux = 0;
        this.HFMOOd6dn = 0;
    }

    public final int ul9uLJUM(int i, int i2, boolean Ads_z) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i3 = iArr[0];
        this.ezDzCv6.getClass();
        GLES20.glBindTexture(3553, i3);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLRender_eiF65DCY eif65dcy = this.f6rOkeW;
        if (Ads_z) {
            eif65dcy.ul9uLJUM(34842, i, i2, 6408, 5131, null);
        } else {
            eif65dcy.ul9uLJUM(6408, i, i2, 6408, 5121, null);
        }
        return iArr[0];
    }

    public final void whjgU(int i) {
        GLRender_iAknp.wZgCypW(this.ezDzCv6, i);
    }
}
