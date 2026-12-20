package defpackage;

import android.opengl.GLES20;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class GLRender_jHcWGXEij {
    public final HashMap ezDzCv6;
    public final int f6rOkeW;
    public final /* synthetic */ GLRender_bc9lbTAx ul9uLJUM;
    public final int whjgU;

    public GLRender_jHcWGXEij(GLRender_bc9lbTAx bc9lbtax, int i) {
        this.ul9uLJUM = bc9lbtax;
        this.f6rOkeW = i;
        bc9lbtax.f6rOkeW.getClass();
        this.whjgU = GLES20.glGetAttribLocation(i, "aPos");
        this.ezDzCv6 = new HashMap();
    }

    public final int f6rOkeW(String str) {
        HashMap hashMap = this.ezDzCv6;
        Object obj = hashMap.get(str);
        if (obj == null) {
            this.ul9uLJUM.f6rOkeW.getClass();
            obj = Integer.valueOf(GLES20.glGetUniformLocation(this.f6rOkeW, str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }
}
