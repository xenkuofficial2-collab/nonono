package defpackage;

/* loaded from: classes2.dex */
public abstract class ZoQjxgQI extends NiMjmtpSR {
    private final URTwCe9Pt _context;
    private transient Skjdi intercepted;

    public ZoQjxgQI(Skjdi skjdi) {
        this(skjdi, skjdi != null ? skjdi.getContext() : null);
    }

    @Override // defpackage.Skjdi
    public URTwCe9Pt getContext() {
        URTwCe9Pt uRTwCe9Pt = this._context;
        uRTwCe9Pt.getClass();
        return uRTwCe9Pt;
    }

    public final Skjdi intercepted() {
        Skjdi skjdi = this.intercepted;
        if (skjdi != null) {
            return skjdi;
        }
        FNuV1kd fNuV1kd = (FNuV1kd) getContext().O6GpiiET(DepthMeshTextureRenderer.nccOKIk2y);
        Skjdi lpWftIoY = fNuV1kd != null ? new LpWftIoY(fNuV1kd, this) : this;
        this.intercepted = lpWftIoY;
        return lpWftIoY;
    }

    @Override // defpackage.NiMjmtpSR
    public void releaseIntercepted() {
        Skjdi skjdi = this.intercepted;
        if (skjdi != null && skjdi != this) {
            qXZ6b O6GpiiET = getContext().O6GpiiET(DepthMeshTextureRenderer.nccOKIk2y);
            O6GpiiET.getClass();
            LpWftIoY lpWftIoY = (LpWftIoY) skjdi;
            lpWftIoY.ADIKda();
            PoseTrack_fPHcPXCO QVd7WzeM = lpWftIoY.QVd7WzeM();
            if (QVd7WzeM != null) {
                QVd7WzeM.ETXmI();
            }
        }
        this.intercepted = xqwaVrdD.AAWjF6fH;
    }

    public ZoQjxgQI(Skjdi skjdi, URTwCe9Pt uRTwCe9Pt) {
        super(skjdi);
        this._context = uRTwCe9Pt;
    }
}
