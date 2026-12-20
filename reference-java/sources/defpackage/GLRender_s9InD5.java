package defpackage;

import android.opengl.GLES20;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class GLRender_s9InD5 {
    public final HashMap ezDzCv6 = new HashMap();
    public final int f6rOkeW;
    public final int whjgU;

    public GLRender_s9InD5(GLRender_Cttwo cttwo, int i) {
        this.f6rOkeW = i;
        this.whjgU = GLES20.glGetAttribLocation(i, "aPos");
    }

    public final int f6rOkeW(String str) {
        HashMap hashMap = this.ezDzCv6;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = Integer.valueOf(GLES20.glGetUniformLocation(this.f6rOkeW, str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }
}
