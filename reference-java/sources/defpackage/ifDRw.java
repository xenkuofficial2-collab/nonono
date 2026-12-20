package defpackage;

import java.Ads_io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class ifDRw implements DAfRLw, Serializable {
    public static final AtomicReferenceFieldUpdater QVd7WzeM = AtomicReferenceFieldUpdater.newUpdater(ifDRw.class, Object.class, "AAWjF6fH");
    public volatile Object AAWjF6fH;
    public volatile OeH2scV0n ADIKda;

    @Override // defpackage.DAfRLw
    public final Object getValue() {
        Object obj = this.AAWjF6fH;
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.A05T2PMh;
        if (obj != mxOrvpb7) {
            return obj;
        }
        OeH2scV0n oeH2scV0n = this.ADIKda;
        if (oeH2scV0n != null) {
            Object f6rOkeW = oeH2scV0n.f6rOkeW();
            if (v9PYFr2V.u7AVZt5(QVd7WzeM, this, mxOrvpb7, f6rOkeW)) {
                this.ADIKda = null;
                return f6rOkeW;
            }
        }
        return this.AAWjF6fH;
    }

    public final String toString() {
        return this.AAWjF6fH != DepthMeshTextureRenderer.A05T2PMh ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
