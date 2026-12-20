package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class WorkMgr_feZA0 {
    public final xTCUf4aI ezDzCv6;
    public final WorkDatabase f6rOkeW;
    public final AtomicBoolean whjgU;

    public WorkMgr_feZA0(WorkDatabase workDatabase) {
        workDatabase.getClass();
        this.f6rOkeW = workDatabase;
        this.whjgU = new AtomicBoolean(false);
        this.ezDzCv6 = new xTCUf4aI(new UI_XLz1l(17, this));
    }

    public final void ezDzCv6(iIivHb iiivhb) {
        iiivhb.getClass();
        if (iiivhb == ((iIivHb) this.ezDzCv6.getValue())) {
            this.whjgU.set(false);
        }
    }

    public final iIivHb f6rOkeW() {
        WorkDatabase workDatabase = this.f6rOkeW;
        workDatabase.f6rOkeW();
        if (this.whjgU.compareAndSet(false, true)) {
            return (iIivHb) this.ezDzCv6.getValue();
        }
        String whjgU = whjgU();
        workDatabase.getClass();
        workDatabase.f6rOkeW();
        workDatabase.whjgU();
        return workDatabase.pCMOplmOO().K9OlLG().ezDzCv6(whjgU);
    }

    public abstract String whjgU();
}
