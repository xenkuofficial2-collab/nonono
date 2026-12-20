package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public abstract class WorkMgr_oNs2ozoXF implements Runnable {
    public final H0pt5S ADIKda = new H0pt5S();

    public static void f6rOkeW(WorkMgr_w6epFAJOX w6epfajox, String str) {
        WorkMgr_vCFGrxQ whjgU;
        WorkDatabase workDatabase = w6epfajox.ezDzCv6;
        WorkMgr_xPpWBp rGxYDgGQl = workDatabase.rGxYDgGQl();
        WorkMgr_kKz4q UgSSdblux = workDatabase.UgSSdblux();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int QVd7WzeM = rGxYDgGQl.QVd7WzeM(str2);
            if (QVd7WzeM != 3 && QVd7WzeM != 4) {
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rGxYDgGQl.f6rOkeW;
                workDatabase_Impl.whjgU();
                WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) rGxYDgGQl.l844Z;
                iIivHb f6rOkeW = yezjerm.f6rOkeW();
                if (str2 == null) {
                    f6rOkeW.rj2oTU(1);
                } else {
                    f6rOkeW.l844Z(1, str2);
                }
                workDatabase_Impl.ezDzCv6();
                try {
                    f6rOkeW.f6rOkeW();
                    workDatabase_Impl.wZgCypW();
                } finally {
                    workDatabase_Impl.QVd7WzeM();
                    yezjerm.ezDzCv6(f6rOkeW);
                }
            }
            linkedList.addAll(UgSSdblux.QVd7WzeM(str2));
        }
        WorkMgr_QuMH90fp quMH90fp = w6epfajox.UgSSdblux;
        synchronized (quMH90fp.QVd7WzeM) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            quMH90fp.ADIKda.add(str);
            whjgU = quMH90fp.whjgU(str);
        }
        WorkMgr_QuMH90fp.ul9uLJUM(whjgU, 1);
        Iterator it = w6epfajox.l844Z.iterator();
        while (it.hasNext()) {
            ((Kd08E8H2) it.next()).ul9uLJUM(str);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        H0pt5S h0pt5S = this.ADIKda;
        try {
            whjgU();
            h0pt5S.f6rOkeW(H0pt5S.ezDzCv6);
        } catch (Throwable th) {
            h0pt5S.f6rOkeW(new TKLeNi(th));
        }
    }

    public abstract void whjgU();
}
