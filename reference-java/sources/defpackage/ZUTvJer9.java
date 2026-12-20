package defpackage;

import android.os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ZUTvJer9 extends AtomicBoolean implements OutcomeReceiver {
    public final PoseTrack_fPHcPXCO ADIKda;

    public ZUTvJer9(PoseTrack_fPHcPXCO fphcpxco) {
        super(false);
        this.ADIKda = fphcpxco;
    }

    public final void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            this.ADIKda.resumeWith(UI_s6jImW7A.QVd7WzeM(th));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.ADIKda.resumeWith(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
