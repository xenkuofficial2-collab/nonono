package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;

/* loaded from: classes.dex */
public final class Graphics_JD64LV implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ PoseTrack_fPHcPXCO f6rOkeW;
    public final /* synthetic */ Bitmap whjgU;

    public Graphics_JD64LV(PoseTrack_fPHcPXCO fphcpxco, Bitmap bitmap) {
        this.f6rOkeW = fphcpxco;
        this.whjgU = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        PoseTrack_fPHcPXCO fphcpxco = this.f6rOkeW;
        if (i == 0) {
            fphcpxco.resumeWith(new Graphics_d1CbL(this.whjgU));
        } else {
            fphcpxco.resumeWith(null);
        }
    }
}
