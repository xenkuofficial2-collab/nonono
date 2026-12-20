package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class WorkMgr_pIgol extends WorkMgr_oNs2ozoXF {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ WorkMgr_w6epFAJOX QVd7WzeM;

    public /* synthetic */ WorkMgr_pIgol(WorkMgr_w6epFAJOX w6epfajox, int i) {
        this.AAWjF6fH = i;
        this.QVd7WzeM = w6epfajox;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.WorkMgr_oNs2ozoXF
    public final void whjgU() {
        int i = this.AAWjF6fH;
        int i2 = 0;
        WorkMgr_w6epFAJOX w6epfajox = this.QVd7WzeM;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = w6epfajox.ezDzCv6;
                workDatabase.ezDzCv6();
                try {
                    ArrayList yzolvGg = workDatabase.rGxYDgGQl().yzolvGg();
                    int size = yzolvGg.size();
                    while (i2 < size) {
                        Object obj = yzolvGg.get(i2);
                        i2++;
                        WorkMgr_oNs2ozoXF.f6rOkeW(w6epfajox, (String) obj);
                    }
                    workDatabase.wZgCypW();
                    workDatabase.QVd7WzeM();
                    WorkMgr_bwZjasqjM.whjgU(w6epfajox.whjgU, workDatabase, w6epfajox.l844Z);
                    return;
                } catch (Throwable th) {
                    workDatabase.QVd7WzeM();
                    throw th;
                }
            default:
                WorkDatabase workDatabase2 = w6epfajox.ezDzCv6;
                workDatabase2.ezDzCv6();
                try {
                    ArrayList ETXmI = workDatabase2.rGxYDgGQl().ETXmI();
                    int size2 = ETXmI.size();
                    while (i2 < size2) {
                        Object obj2 = ETXmI.get(i2);
                        i2++;
                        WorkMgr_oNs2ozoXF.f6rOkeW(w6epfajox, (String) obj2);
                    }
                    workDatabase2.wZgCypW();
                    workDatabase2.QVd7WzeM();
                    return;
                } catch (Throwable th2) {
                    workDatabase2.QVd7WzeM();
                    throw th2;
                }
        }
    }
}
