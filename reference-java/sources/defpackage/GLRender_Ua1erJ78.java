package defpackage;

import android.opengl.GLES20;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class GLRender_Ua1erJ78 implements AutoCloseable {
    public final int AAWjF6fH;
    public final GLRender_eiF65DCY ADIKda;
    public final GLRender_iAknp ETXmI;
    public int LyrUgTu;
    public final int QVd7WzeM;
    public final boolean wZgCypW;
    public int yzolvGg;

    public GLRender_Ua1erJ78(GLRender_eiF65DCY eif65dcy, int i, int i2) {
        eif65dcy.getClass();
        this.ADIKda = eif65dcy;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        GLRender_iAknp iaknp = eif65dcy.f6rOkeW;
        this.ETXmI = iaknp;
        String glGetString = GLES20.glGetString(7938);
        this.wZgCypW = glGetString != null && FrFCZD.UhKhm3qDn(glGetString, "OpenGL ES 3.", false);
        iaknp.getClass();
        GLES20.glGetIntegerv(34016, new int[1], 0);
        iaknp.f6rOkeW(0);
        GLES20.glGetIntegerv(32873, new int[1], 0);
        int[] iArr = new int[1];
        try {
            GLES20.glGenTextures(1, iArr, 0);
            int i3 = iArr[0];
            this.yzolvGg = i3;
            if (i3 == 0) {
                throw new IllegalStateException("Check failed.");
            }
            GLES20.glBindTexture(3553, i3);
            eif65dcy.ul9uLJUM(6408, i, i2, 6408, 5121, null);
            Iterator it = oq9Xze3p.w1oFEcp8(10241, 10240).iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                this.ADIKda.getClass();
                GLES20.glTexParameteri(3553, intValue, 9728);
            }
            Iterator it2 = oq9Xze3p.w1oFEcp8(10242, 10243).iterator();
            while (it2.hasNext()) {
                int intValue2 = ((Number) it2.next()).intValue();
                this.ADIKda.getClass();
                GLES20.glTexParameteri(3553, intValue2, 33071);
            }
            this.ADIKda.getClass();
            GLES20.glGenFramebuffers(1, iArr, 0);
            int i4 = iArr[0];
            this.LyrUgTu = i4;
            if (i4 == 0) {
                throw new IllegalStateException("Check failed.");
            }
        } finally {
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        int i = this.yzolvGg;
        GLRender_eiF65DCY eif65dcy = this.ADIKda;
        if (i != 0) {
            eif65dcy.getClass();
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
        int i2 = this.LyrUgTu;
        if (i2 != 0) {
            eif65dcy.getClass();
            GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
        }
        this.yzolvGg = 0;
        this.LyrUgTu = 0;
    }

    public final void f6rOkeW(OeH2scV0n oeH2scV0n, boolean Ads_z) {
        int[] iArr;
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[4];
        float[] fArr = new float[4];
        int[] iArr4 = new int[4];
        boolean z2 = this.wZgCypW;
        GLRender_iAknp iaknp = this.ETXmI;
        if (z2) {
            iArr = new int[1];
            iaknp.getClass();
            GLES20.glGetIntegerv(36010, iArr, 0);
        } else {
            iArr = null;
        }
        iaknp.getClass();
        GLES20.glGetIntegerv(36006, iArr2, 0);
        iaknp.getClass();
        GLES20.glGetIntegerv(2978, iArr3, 0);
        iaknp.getClass();
        GLES20.glGetFloatv(3106, fArr, 0);
        iaknp.getClass();
        GLES20.glGetIntegerv(3088, iArr4, 0);
        iaknp.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3089);
        iaknp.getClass();
        try {
            GLES20.glDisable(3089);
            GLRender_iAknp.ul9uLJUM(iaknp, this.LyrUgTu);
            GLRender_iAknp.wZgCypW(iaknp, this.yzolvGg);
            if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                throw new IllegalStateException("Model intersection target incomplete");
            }
            GLES20.glViewport(0, 0, this.AAWjF6fH, this.QVd7WzeM);
            if (Ads_z) {
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                GLES20.glClear(16384);
            }
            oeH2scV0n.f6rOkeW();
            GLRender_iAknp.ul9uLJUM(iaknp, iArr2[0]);
            if (iArr != null) {
                GLES20.glBindFramebuffer(36008, iArr[0]);
            }
            GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            GLES20.glClearColor(fArr[0], fArr[1], fArr[2], fArr[3]);
            GLES20.glScissor(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
            if (glIsEnabled) {
                GLES20.glEnable(3089);
            } else {
                GLES20.glDisable(3089);
            }
        } catch (Throwable th) {
            GLRender_iAknp.ul9uLJUM(iaknp, iArr2[0]);
            if (iArr != null) {
                GLES20.glBindFramebuffer(36008, iArr[0]);
            }
            GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
            GLES20.glClearColor(fArr[0], fArr[1], fArr[2], fArr[3]);
            GLES20.glScissor(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
            if (glIsEnabled) {
                GLES20.glEnable(3089);
            } else {
                GLES20.glDisable(3089);
            }
            throw th;
        }
    }
}
