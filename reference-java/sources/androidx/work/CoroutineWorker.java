package androidx.work;

import android.content.Context;
import defpackage.AW1fgN;
import defpackage.AkL4EL2G4;
import defpackage.EZX81a;
import defpackage.EkjNyEuO;
import defpackage.MI3qQ;
import defpackage.NYQxJsd;
import defpackage.OfzvRP;
import defpackage.P7QN3tBz;
import defpackage.Skjdi;
import defpackage.VVuLd;
import defpackage.ZArS6CTfJ;
import defpackage.c3510L;
import defpackage.gFtJR2g0;
import defpackage.h2YQEP;
import defpackage.kpF3wsvz;
import defpackage.lLZOWzJQI;
import defpackage.takxJWGp5;

/* loaded from: classes.dex */
public abstract class CoroutineWorker extends MI3qQ {
    public final takxJWGp5 LyrUgTu;
    public final NYQxJsd wZgCypW;
    public final ZArS6CTfJ yzolvGg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.yzolvGg = gFtJR2g0.AAWjF6fH();
        takxJWGp5 takxjwgp5 = new takxJWGp5();
        this.LyrUgTu = takxjwgp5;
        takxjwgp5.l844Z(new lLZOWzJQI(12, this), ((OfzvRP) getTaskExecutor()).f6rOkeW);
        this.wZgCypW = c3510L.f6rOkeW;
    }

    @Override // defpackage.MI3qQ
    public final h2YQEP getForegroundInfoAsync() {
        ZArS6CTfJ AAWjF6fH = gFtJR2g0.AAWjF6fH();
        NYQxJsd nYQxJsd = this.wZgCypW;
        nYQxJsd.getClass();
        AW1fgN whjgU = VVuLd.whjgU(P7QN3tBz.IexGxNR(nYQxJsd, AAWjF6fH));
        EkjNyEuO ekjNyEuO = new EkjNyEuO(AAWjF6fH);
        kpF3wsvz.udFZ2CUi(whjgU, null, null, new AkL4EL2G4(ekjNyEuO, this, null, 9), 3);
        return ekjNyEuO;
    }

    @Override // defpackage.MI3qQ
    public final void onStopped() {
        super.onStopped();
        this.LyrUgTu.cancel(false);
    }

    @Override // defpackage.MI3qQ
    public final h2YQEP startWork() {
        NYQxJsd nYQxJsd = this.wZgCypW;
        nYQxJsd.getClass();
        kpF3wsvz.udFZ2CUi(VVuLd.whjgU(P7QN3tBz.IexGxNR(nYQxJsd, this.yzolvGg)), null, null, new EZX81a(this, (Skjdi) null, 1), 3);
        return this.LyrUgTu;
    }

    public abstract Object whjgU();
}
