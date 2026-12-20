package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class im72muif {
    public final GLRender_qv0 f6rOkeW;
    public final HashMap whjgU = new HashMap();
    public final HashMap ezDzCv6 = new HashMap();
    public final Object ul9uLJUM = new Object();

    static {
        DepthMeshTextureRenderer.A05T2PMh("WorkTimer");
    }

    public im72muif(GLRender_qv0 qv0Var) {
        this.f6rOkeW = qv0Var;
    }

    public final void f6rOkeW(eXpGV3HnN expgv3hnn) {
        synchronized (this.ul9uLJUM) {
            try {
                if (((sZxvKnj) this.whjgU.remove(expgv3hnn)) != null) {
                    DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                    Objects.toString(expgv3hnn);
                    wDcZsq.getClass();
                    this.ezDzCv6.remove(expgv3hnn);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
