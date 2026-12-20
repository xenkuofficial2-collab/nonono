package defpackage;

import android.opengl.GLES20;

/* loaded from: classes.dex */
public final class GLRender_DoSOwRon {
    public final int AAWjF6fH;
    public final int ADIKda;
    public final int ETXmI;
    public final int HFMOOd6dn;
    public final int QVd7WzeM;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final int whjgU;

    public GLRender_DoSOwRon(gRCyGQy grcygqy, int i) {
        this.f6rOkeW = i;
        GLRender_eiF65DCY eif65dcy = grcygqy.f6rOkeW;
        GLRender_iAknp iaknp = grcygqy.whjgU;
        this.whjgU = GLES20.glGetAttribLocation(i, "aPos");
        this.ezDzCv6 = GLES20.glGetAttribLocation(i, "aTex");
        this.ul9uLJUM = GLES20.glGetUniformLocation(i, "uMVP");
        this.l844Z = GLES20.glGetUniformLocation(i, "uSTMatrix");
        this.UgSSdblux = GLES20.glGetUniformLocation(i, "uTexture");
        this.HFMOOd6dn = GLES20.glGetUniformLocation(i, "uAlpha");
        this.pCMOplmOO = GLES20.glGetUniformLocation(i, "uBackdrop");
        this.ADIKda = GLES20.glGetUniformLocation(i, "uMode");
        this.AAWjF6fH = GLES20.glGetUniformLocation(i, "uStrength");
        this.QVd7WzeM = GLES20.glGetUniformLocation(i, "uTargetSize");
        int glGetUniformLocation = GLES20.glGetUniformLocation(i, "uLayerMask");
        this.ETXmI = GLES20.glGetUniformLocation(i, "uUseLayerMask");
        if (glGetUniformLocation >= 0) {
            iaknp.getClass();
            GLES20.glUseProgram(i);
            iaknp.getClass();
            GLES20.glUniform1i(glGetUniformLocation, 2);
        }
    }
}
