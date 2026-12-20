package defpackage;

import android.opengl.GLES20;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class GLRender_lbda5 {
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final /* synthetic */ GLRender_sjskmuBh l844Z;
    public final HashMap ul9uLJUM;
    public final int whjgU;

    public GLRender_lbda5(GLRender_sjskmuBh sjskmubh, int i) {
        this.l844Z = sjskmubh;
        this.f6rOkeW = i;
        GLRender_eiF65DCY eif65dcy = sjskmubh.f6rOkeW;
        eif65dcy.getClass();
        this.whjgU = GLES20.glGetAttribLocation(i, "aPos");
        eif65dcy.getClass();
        this.ezDzCv6 = GLES20.glGetAttribLocation(i, "aTex");
        this.ul9uLJUM = new HashMap();
    }

    public final int f6rOkeW(String str) {
        HashMap hashMap = this.ul9uLJUM;
        Object obj = hashMap.get(str);
        if (obj == null) {
            this.l844Z.f6rOkeW.getClass();
            obj = Integer.valueOf(GLES20.glGetUniformLocation(this.f6rOkeW, str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }
}
