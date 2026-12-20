package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class KHgslc extends IAoDe4mBc implements IjP03kicu {
    public static final KHgslc ETXmI;
    public final Object AAWjF6fH;
    public final Object ADIKda;
    public final XlxuYhds9 QVd7WzeM;

    static {
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.wG8XtF;
        ETXmI = new KHgslc(mxOrvpb7, mxOrvpb7, XlxuYhds9.yzolvGg);
    }

    public KHgslc(Object obj, Object obj2, XlxuYhds9 xlxuYhds9) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = xlxuYhds9;
    }

    @Override // defpackage.q9MYrp, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.QVd7WzeM.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new W4jPN9(this.ADIKda, this.QVd7WzeM);
    }

    @Override // defpackage.q9MYrp
    public final int l844Z() {
        return this.QVd7WzeM.ETXmI;
    }
}
