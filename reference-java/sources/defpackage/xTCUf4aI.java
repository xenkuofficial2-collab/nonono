package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class xTCUf4aI implements DAfRLw, Serializable {
    public volatile Object AAWjF6fH;
    public OeH2scV0n ADIKda;
    public final Object QVd7WzeM;

    public xTCUf4aI(OeH2scV0n oeH2scV0n) {
        oeH2scV0n.getClass();
        this.ADIKda = oeH2scV0n;
        this.AAWjF6fH = DepthMeshTextureRenderer.A05T2PMh;
        this.QVd7WzeM = this;
    }

    public final boolean f6rOkeW() {
        return this.AAWjF6fH != DepthMeshTextureRenderer.A05T2PMh;
    }

    @Override // defpackage.DAfRLw
    public final Object getValue() {
        Object obj;
        Object obj2 = this.AAWjF6fH;
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.A05T2PMh;
        if (obj2 != mxOrvpb7) {
            return obj2;
        }
        synchronized (this.QVd7WzeM) {
            obj = this.AAWjF6fH;
            if (obj == mxOrvpb7) {
                OeH2scV0n oeH2scV0n = this.ADIKda;
                oeH2scV0n.getClass();
                obj = oeH2scV0n.f6rOkeW();
                this.AAWjF6fH = obj;
                this.ADIKda = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return f6rOkeW() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
