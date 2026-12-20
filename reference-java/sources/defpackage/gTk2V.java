package defpackage;

import android.view.Choreographer;

/* loaded from: classes2.dex */
public final class gTk2V extends K1Vd47E implements Choreographer.FrameCallback {
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.QVd7WzeM = j;
        Choreographer choreographer = this.ADIKda;
        choreographer.removeFrameCallback(this);
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // defpackage.K1Vd47E
    public final void f6rOkeW() {
        long j;
        this.AAWjF6fH.registerDisplayListener(this, to0.K9OlLG());
        Choreographer choreographer = this.ADIKda;
        choreographer.removeFrameCallback(this);
        choreographer.postFrameCallback(this);
        if (this.AAWjF6fH.getDisplay(0) != null) {
            j = (long) (1.0E9d / r0.getRefreshRate());
        } else {
            EffectDef_ZbzY8.EdgpIq("Unable to query display refresh rate");
            j = -9223372036854775807L;
        }
        this.ETXmI = j;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        long j;
        if (i == 0) {
            Choreographer choreographer = this.ADIKda;
            choreographer.removeFrameCallback(this);
            choreographer.postFrameCallback(this);
            if (this.AAWjF6fH.getDisplay(0) != null) {
                j = (long) (1.0E9d / r5.getRefreshRate());
            } else {
                EffectDef_ZbzY8.EdgpIq("Unable to query display refresh rate");
                j = -9223372036854775807L;
            }
            this.ETXmI = j;
        }
    }

    @Override // defpackage.K1Vd47E
    public final void whjgU() {
        this.AAWjF6fH.unregisterDisplayListener(this);
        this.ADIKda.removeFrameCallback(this);
        this.QVd7WzeM = -9223372036854775807L;
        this.ETXmI = -9223372036854775807L;
    }
}
