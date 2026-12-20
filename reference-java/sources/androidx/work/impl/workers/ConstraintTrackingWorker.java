package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import defpackage.BRJ3OYtB;
import defpackage.JfxwV;
import defpackage.MI3qQ;
import defpackage.MxOrvpb7;
import defpackage.Pfw1zVquz;
import defpackage.a8lKkRI;
import defpackage.f4633;
import defpackage.h2YQEP;
import defpackage.lLZOWzJQI;
import defpackage.takxJWGp5;

/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends MI3qQ implements Pfw1zVquz {
    public final takxJWGp5 K9OlLG;
    public final Object LyrUgTu;
    public MI3qQ VqSO4Lt;
    public volatile boolean wZgCypW;
    public final WorkerParameters yzolvGg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.yzolvGg = workerParameters;
        this.LyrUgTu = new Object();
        this.K9OlLG = new takxJWGp5();
    }

    @Override // defpackage.Pfw1zVquz
    public final void f6rOkeW(JfxwV jfxwV, BRJ3OYtB bRJ3OYtB) {
        bRJ3OYtB.getClass();
        MxOrvpb7 wDcZsq = MxOrvpb7.wDcZsq();
        int i = a8lKkRI.f6rOkeW;
        jfxwV.toString();
        wDcZsq.getClass();
        if (bRJ3OYtB instanceof f4633) {
            synchronized (this.LyrUgTu) {
                this.wZgCypW = true;
            }
        }
    }

    @Override // defpackage.MI3qQ
    public final void onStopped() {
        super.onStopped();
        MI3qQ mI3qQ = this.VqSO4Lt;
        if (mI3qQ == null || mI3qQ.isStopped()) {
            return;
        }
        mI3qQ.stop(Build.VERSION.SDK_INT >= 31 ? getStopReason() : 0);
    }

    @Override // defpackage.MI3qQ
    public final h2YQEP startWork() {
        getBackgroundExecutor().execute(new lLZOWzJQI(10, this));
        takxJWGp5 takxjwgp5 = this.K9OlLG;
        takxjwgp5.getClass();
        return takxjwgp5;
    }
}
