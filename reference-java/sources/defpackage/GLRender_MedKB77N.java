package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class GLRender_MedKB77N {
    public final FloatBuffer HFMOOd6dn;
    public final FloatBuffer UgSSdblux;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final int ul9uLJUM;
    public final int whjgU;

    public GLRender_MedKB77N() {
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer.position(0);
        this.UgSSdblux = asFloatBuffer;
        float[] fArr = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f, 1.0f};
        FloatBuffer asFloatBuffer2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer2.put(fArr);
        asFloatBuffer2.position(0);
        this.HFMOOd6dn = asFloatBuffer2;
        FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
        int ul9uLJUM = GLRender_yePm35I.ul9uLJUM("attribute vec4 aPos;\nattribute vec4 aTex;\nuniform mat4 uSt;\nvarying vec2 vTex;\nvoid main() { gl_Position = aPos; vTex = (uSt * aTex).xy; }", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTex;\nuniform samplerExternalOES uTex;\nvoid main() { gl_FragColor = texture2D(uTex, vTex); }");
        this.whjgU = ul9uLJUM;
        this.ezDzCv6 = GLES20.glGetAttribLocation(ul9uLJUM, "aPos");
        this.ul9uLJUM = GLES20.glGetAttribLocation(ul9uLJUM, "aTex");
        this.l844Z = GLES20.glGetUniformLocation(ul9uLJUM, "uSt");
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        this.f6rOkeW = i;
        GLES20.glBindTexture(36197, i);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
    }

    public final void f6rOkeW(int i, int i2, float[] fArr) {
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glUseProgram(this.whjgU);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.f6rOkeW);
        GLES20.glUniformMatrix4fv(this.l844Z, 1, false, fArr, 0);
        GLES20.glEnableVertexAttribArray(this.ezDzCv6);
        GLES20.glVertexAttribPointer(this.ezDzCv6, 2, 5126, false, 0, (Buffer) this.UgSSdblux);
        GLES20.glEnableVertexAttribArray(this.ul9uLJUM);
        GLES20.glVertexAttribPointer(this.ul9uLJUM, 2, 5126, false, 0, (Buffer) this.HFMOOd6dn);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void whjgU() {
        GLES20.glDeleteTextures(1, new int[]{this.f6rOkeW}, 0);
        GLES20.glDeleteProgram(this.whjgU);
    }
}
