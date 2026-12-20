package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class WorkMgr_bwZjasqjM {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        DepthMeshTextureRenderer.A05T2PMh("Schedulers");
    }

    public static void f6rOkeW(WorkMgr_xPpWBp xppwbp, PoseTrack_SidGeT8 sidGeT8, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            sidGeT8.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xppwbp.wZgCypW(currentTimeMillis, ((WorkMgr_JfxwV) obj).f6rOkeW);
            }
        }
    }

    public static void whjgU(NUGcc17J nUGcc17J, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        WorkMgr_xPpWBp rGxYDgGQl = workDatabase.rGxYDgGQl();
        workDatabase.ezDzCv6();
        try {
            ArrayList pCMOplmOO = rGxYDgGQl.pCMOplmOO();
            f6rOkeW(rGxYDgGQl, nUGcc17J.ezDzCv6, pCMOplmOO);
            ArrayList HFMOOd6dn = rGxYDgGQl.HFMOOd6dn(nUGcc17J.ADIKda);
            f6rOkeW(rGxYDgGQl, nUGcc17J.ezDzCv6, HFMOOd6dn);
            HFMOOd6dn.addAll(pCMOplmOO);
            ArrayList l844Z = rGxYDgGQl.l844Z();
            workDatabase.wZgCypW();
            workDatabase.QVd7WzeM();
            if (HFMOOd6dn.size() > 0) {
                WorkMgr_JfxwV[] jfxwVArr = (WorkMgr_JfxwV[]) HFMOOd6dn.toArray(new WorkMgr_JfxwV[HFMOOd6dn.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Kd08E8H2 kd08E8H2 = (Kd08E8H2) it.next();
                    if (kd08E8H2.ezDzCv6()) {
                        kd08E8H2.l844Z(jfxwVArr);
                    }
                }
            }
            if (l844Z.size() > 0) {
                WorkMgr_JfxwV[] jfxwVArr2 = (WorkMgr_JfxwV[]) l844Z.toArray(new WorkMgr_JfxwV[l844Z.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Kd08E8H2 kd08E8H22 = (Kd08E8H2) it2.next();
                    if (!kd08E8H22.ezDzCv6()) {
                        kd08E8H22.l844Z(jfxwVArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.QVd7WzeM();
            throw th;
        }
    }
}
