package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* loaded from: classes.dex */
public final class WorkMgr_xj0x3 extends WorkMgr_oNs2ozoXF {
    public final /* synthetic */ WorkMgr_w6epFAJOX AAWjF6fH;
    public final /* synthetic */ UUID QVd7WzeM;

    public WorkMgr_xj0x3(WorkMgr_w6epFAJOX w6epfajox, UUID uuid) {
        this.AAWjF6fH = w6epfajox;
        this.QVd7WzeM = uuid;
    }

    @Override // defpackage.WorkMgr_oNs2ozoXF
    public final void whjgU() {
        WorkMgr_w6epFAJOX w6epfajox = this.AAWjF6fH;
        WorkDatabase workDatabase = w6epfajox.ezDzCv6;
        workDatabase.ezDzCv6();
        try {
            WorkMgr_oNs2ozoXF.f6rOkeW(w6epfajox, this.QVd7WzeM.toString());
            workDatabase.wZgCypW();
            workDatabase.QVd7WzeM();
            WorkMgr_bwZjasqjM.whjgU(w6epfajox.whjgU, w6epfajox.ezDzCv6, w6epfajox.l844Z);
        } catch (Throwable th) {
            workDatabase.QVd7WzeM();
            throw th;
        }
    }
}
