package defpackage;

import android.view.Choreographer;

/* loaded from: classes.dex */
public final class lKyJKk implements Choreographer.FrameCallback {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ PoseTrack_fPHcPXCO ADIKda;

    public lKyJKk(PoseTrack_fPHcPXCO fphcpxco, lcJCxw9yq lcjcxw9yq, dLG4I dlg4i) {
        this.ADIKda = fphcpxco;
        this.AAWjF6fH = dlg4i;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object qTFpCLH;
        try {
            qTFpCLH = this.AAWjF6fH.invoke(Long.valueOf(j));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        this.ADIKda.resumeWith(qTFpCLH);
    }
}
