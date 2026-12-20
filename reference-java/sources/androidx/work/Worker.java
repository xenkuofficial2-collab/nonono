package androidx.work;

import android.content.Context;
import defpackage.MI3qQ;
import defpackage.Q0IZm;
import defpackage.Vrbos;
import defpackage.bNDn8;
import defpackage.h2YQEP;
import defpackage.takxJWGp5;
import defpackage.z71;

/* loaded from: classes2.dex */
public abstract class Worker extends MI3qQ {
    public takxJWGp5 yzolvGg;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract Vrbos doWork();

    public bNDn8 getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // defpackage.MI3qQ
    public h2YQEP getForegroundInfoAsync() {
        takxJWGp5 takxjwgp5 = new takxJWGp5();
        getBackgroundExecutor().execute(new z71(this, takxjwgp5, false, 6));
        return takxjwgp5;
    }

    @Override // defpackage.MI3qQ
    public final h2YQEP startWork() {
        this.yzolvGg = new takxJWGp5();
        getBackgroundExecutor().execute(new Q0IZm(8, this));
        return this.yzolvGg;
    }
}
