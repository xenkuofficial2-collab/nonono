package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class WorkMgr_vCFGrxQ implements Runnable {
    public static final /* synthetic */ int efpUr = 0;
    public final String AAWjF6fH;
    public final Context ADIKda;
    public final WorkMgr_JfxwV ETXmI;
    public final NUGcc17J K9OlLG;
    public String LjzdkTaiR;
    public final OfzvRP LyrUgTu;
    public final WorkMgr_kKz4q O6GpiiET;
    public final UI_un0 QVd7WzeM;
    public final PoseTrack_SidGeT8 VqSO4Lt;
    public final WorkMgr_QuMH90fp qLct9R1Ik;
    public final WorkMgr_xPpWBp rGxYDgGQl;
    public final WorkDatabase rj2oTU;
    public final ArrayList v1apS;
    public WorkMgr_MI3qQ yzolvGg;
    public Vrbos wZgCypW = new KZiv2iC9();
    public final takxJWGp5 kYyJL6z = new takxJWGp5();
    public final takxJWGp5 u7AVZt5 = new takxJWGp5();
    public volatile int nccOKIk2y = -256;

    static {
        DepthMeshTextureRenderer.A05T2PMh("WorkerWrapper");
    }

    public WorkMgr_vCFGrxQ(Net_bTOPMZH btopmzh) {
        this.ADIKda = (Context) btopmzh.ADIKda;
        this.LyrUgTu = (OfzvRP) btopmzh.QVd7WzeM;
        this.qLct9R1Ik = (WorkMgr_QuMH90fp) btopmzh.AAWjF6fH;
        WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) btopmzh.LyrUgTu;
        this.ETXmI = jfxwV;
        this.AAWjF6fH = jfxwV.f6rOkeW;
        this.QVd7WzeM = (UI_un0) btopmzh.K9OlLG;
        this.yzolvGg = null;
        NUGcc17J nUGcc17J = (NUGcc17J) btopmzh.ETXmI;
        this.K9OlLG = nUGcc17J;
        this.VqSO4Lt = nUGcc17J.ezDzCv6;
        WorkDatabase workDatabase = (WorkDatabase) btopmzh.yzolvGg;
        this.rj2oTU = workDatabase;
        this.rGxYDgGQl = workDatabase.rGxYDgGQl();
        this.O6GpiiET = workDatabase.UgSSdblux();
        this.v1apS = (ArrayList) btopmzh.wZgCypW;
    }

    public final void HFMOOd6dn() {
        String str = this.AAWjF6fH;
        WorkDatabase workDatabase = this.rj2oTU;
        workDatabase.ezDzCv6();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean isEmpty = linkedList.isEmpty();
                WorkMgr_xPpWBp xppwbp = this.rGxYDgGQl;
                if (isEmpty) {
                    z3SpmYI z3spmyi = ((KZiv2iC9) this.wZgCypW).f6rOkeW;
                    xppwbp.qLct9R1Ik(this.ETXmI.v1apS, str);
                    xppwbp.v1apS(str, z3spmyi);
                    workDatabase.wZgCypW();
                    return;
                }
                String str2 = (String) linkedList.remove();
                if (xppwbp.QVd7WzeM(str2) != 6) {
                    xppwbp.LjzdkTaiR(4, str2);
                }
                linkedList.addAll(this.O6GpiiET.QVd7WzeM(str2));
            }
        } finally {
            workDatabase.QVd7WzeM();
            l844Z(false);
        }
    }

    public final void UgSSdblux() {
        if (this.rGxYDgGQl.QVd7WzeM(this.AAWjF6fH) == 2) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            l844Z(true);
        } else {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            l844Z(false);
        }
    }

    public final void ezDzCv6() {
        String str = this.AAWjF6fH;
        WorkMgr_xPpWBp xppwbp = this.rGxYDgGQl;
        WorkDatabase workDatabase = this.rj2oTU;
        workDatabase.ezDzCv6();
        try {
            xppwbp.LjzdkTaiR(1, str);
            this.VqSO4Lt.getClass();
            xppwbp.O6GpiiET(System.currentTimeMillis(), str);
            xppwbp.qLct9R1Ik(this.ETXmI.v1apS, str);
            xppwbp.wZgCypW(-1L, str);
            workDatabase.wZgCypW();
        } finally {
            workDatabase.QVd7WzeM();
            l844Z(true);
        }
    }

    public final void f6rOkeW(Vrbos vrbos) {
        boolean Ads_z = vrbos instanceof qY5ToOl;
        WorkMgr_JfxwV jfxwV = this.ETXmI;
        if (!Ads_z) {
            if (vrbos instanceof mLE4kSA) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                ezDzCv6();
                return;
            }
            DepthMeshTextureRenderer.wDcZsq().getClass();
            if (jfxwV.ezDzCv6()) {
                ul9uLJUM();
                return;
            } else {
                HFMOOd6dn();
                return;
            }
        }
        DepthMeshTextureRenderer.wDcZsq().getClass();
        if (jfxwV.ezDzCv6()) {
            ul9uLJUM();
            return;
        }
        WorkMgr_kKz4q kkz4q = this.O6GpiiET;
        String str = this.AAWjF6fH;
        WorkMgr_xPpWBp xppwbp = this.rGxYDgGQl;
        WorkDatabase workDatabase = this.rj2oTU;
        workDatabase.ezDzCv6();
        try {
            xppwbp.LjzdkTaiR(3, str);
            xppwbp.v1apS(str, ((qY5ToOl) this.wZgCypW).f6rOkeW);
            this.VqSO4Lt.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList QVd7WzeM = kkz4q.QVd7WzeM(str);
            int size = QVd7WzeM.size();
            int i = 0;
            while (i < size) {
                Object obj = QVd7WzeM.get(i);
                i++;
                String str2 = (String) obj;
                if (xppwbp.QVd7WzeM(str2) == 5) {
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) kkz4q.AAWjF6fH;
                    ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str2 == null) {
                        ezDzCv6.rj2oTU(1);
                    } else {
                        ezDzCv6.l844Z(1, str2);
                    }
                    workDatabase_Impl.whjgU();
                    Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
                    try {
                        if (yzolvGg.moveToFirst() && yzolvGg.getInt(0) != 0) {
                            DepthMeshTextureRenderer.wDcZsq().getClass();
                            xppwbp.LjzdkTaiR(1, str2);
                            xppwbp.O6GpiiET(currentTimeMillis, str2);
                        }
                    } finally {
                        yzolvGg.close();
                        ezDzCv6.ul9uLJUM();
                    }
                }
            }
            workDatabase.wZgCypW();
            workDatabase.QVd7WzeM();
            l844Z(false);
        } catch (Throwable th) {
            workDatabase.QVd7WzeM();
            l844Z(false);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:10:0x0032, B:12:0x003a, B:14:0x0046, B:15:0x005f, B:22:0x0073, B:23:0x0079, B:5:0x0020, B:7:0x0027), top: B:2:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:10:0x0032, B:12:0x003a, B:14:0x0046, B:15:0x005f, B:22:0x0073, B:23:0x0079, B:5:0x0020, B:7:0x0027), top: B:2:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l844Z(boolean Ads_z) {
        boolean z2;
        this.rj2oTU.ezDzCv6();
        try {
            WorkMgr_xPpWBp rGxYDgGQl = this.rj2oTU.rGxYDgGQl();
            rGxYDgGQl.getClass();
            ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rGxYDgGQl.f6rOkeW;
            workDatabase_Impl.whjgU();
            Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
            try {
                if (yzolvGg.moveToFirst()) {
                    if (yzolvGg.getInt(0) != 0) {
                        z2 = true;
                        if (!z2) {
                            SqeX2.f6rOkeW(this.ADIKda, RescheduleReceiver.class, false);
                        }
                        if (Ads_z) {
                            this.rGxYDgGQl.LjzdkTaiR(1, this.AAWjF6fH);
                            this.rGxYDgGQl.kYyJL6z(this.nccOKIk2y, this.AAWjF6fH);
                            this.rGxYDgGQl.wZgCypW(-1L, this.AAWjF6fH);
                        }
                        this.rj2oTU.wZgCypW();
                        this.rj2oTU.QVd7WzeM();
                        this.kYyJL6z.AAWjF6fH(Boolean.valueOf(Ads_z));
                    }
                }
                z2 = false;
                if (!z2) {
                }
                if (Ads_z) {
                }
                this.rj2oTU.wZgCypW();
                this.rj2oTU.QVd7WzeM();
                this.kYyJL6z.AAWjF6fH(Boolean.valueOf(Ads_z));
            } finally {
                yzolvGg.close();
                ezDzCv6.ul9uLJUM();
            }
        } catch (Throwable th) {
            this.rj2oTU.QVd7WzeM();
            throw th;
        }
    }

    public final boolean pCMOplmOO() {
        if (this.nccOKIk2y == -256) {
            return false;
        }
        DepthMeshTextureRenderer.wDcZsq().getClass();
        if (this.rGxYDgGQl.QVd7WzeM(this.AAWjF6fH) == 0) {
            l844Z(false);
            return true;
        }
        l844Z(!cJndfciT.whjgU(r0));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if ((r1.whjgU == 1 && r8 > 0) != false) goto L29;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Ca41iXcC1 ca41iXcC1;
        z3SpmYI f6rOkeW;
        boolean Ads_z;
        StringBuilder sb = new StringBuilder("Work [ id=");
        String str = this.AAWjF6fH;
        sb.append(str);
        sb.append(", tags={ ");
        ArrayList arrayList = this.v1apS;
        int size = arrayList.size();
        int i = 0;
        boolean z2 = true;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (z2) {
                z2 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str2);
        }
        sb.append(" } ]");
        this.LjzdkTaiR = sb.toString();
        WorkMgr_JfxwV jfxwV = this.ETXmI;
        if (pCMOplmOO()) {
            return;
        }
        WorkDatabase workDatabase = this.rj2oTU;
        workDatabase.ezDzCv6();
        try {
            int i2 = jfxwV.whjgU;
            int i3 = jfxwV.QVd7WzeM;
            if (i2 != 1) {
                UgSSdblux();
                workDatabase.wZgCypW();
                DepthMeshTextureRenderer.wDcZsq().getClass();
                return;
            }
            if (!jfxwV.ezDzCv6()) {
            }
            this.VqSO4Lt.getClass();
            if (System.currentTimeMillis() < jfxwV.f6rOkeW()) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                l844Z(true);
                workDatabase.wZgCypW();
                return;
            }
            workDatabase.wZgCypW();
            workDatabase.QVd7WzeM();
            boolean ezDzCv6 = jfxwV.ezDzCv6();
            WorkMgr_xPpWBp xppwbp = this.rGxYDgGQl;
            NUGcc17J nUGcc17J = this.K9OlLG;
            if (ezDzCv6) {
                f6rOkeW = jfxwV.l844Z;
            } else {
                Timeline_t78RT t78rt = nUGcc17J.l844Z;
                String str3 = jfxwV.ul9uLJUM;
                t78rt.getClass();
                str3.getClass();
                int i4 = X9riqR.f6rOkeW;
                try {
                    Object newInstance = Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    newInstance.getClass();
                    ca41iXcC1 = (Ca41iXcC1) newInstance;
                } catch (Exception unused) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    ca41iXcC1 = null;
                }
                if (ca41iXcC1 == null) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    HFMOOd6dn();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(jfxwV.l844Z);
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) xppwbp.f6rOkeW;
                ef6Xt5S3 ezDzCv62 = ef6Xt5S3.ezDzCv6(1, "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)");
                if (str == null) {
                    ezDzCv62.rj2oTU(1);
                } else {
                    ezDzCv62.l844Z(1, str);
                }
                workDatabase_Impl.whjgU();
                Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv62);
                try {
                    ArrayList arrayList3 = new ArrayList(yzolvGg.getCount());
                    while (yzolvGg.moveToNext()) {
                        arrayList3.add(z3SpmYI.f6rOkeW(yzolvGg.isNull(0) ? null : yzolvGg.getBlob(0)));
                    }
                    yzolvGg.close();
                    ezDzCv62.ul9uLJUM();
                    arrayList2.addAll(arrayList3);
                    f6rOkeW = ca41iXcC1.f6rOkeW(arrayList2);
                } catch (Throwable th) {
                    yzolvGg.close();
                    ezDzCv62.ul9uLJUM();
                    throw th;
                }
            }
            UUID fromString = UUID.fromString(str);
            ExecutorService executorService = nUGcc17J.f6rOkeW;
            c7XlsOM c7xlsom = nUGcc17J.ul9uLJUM;
            OfzvRP ofzvRP = this.LyrUgTu;
            WorkMgr_uLNew ulnew = new WorkMgr_uLNew(workDatabase, ofzvRP);
            WorkMgr_vahYiNtn vahyintn = new WorkMgr_vahYiNtn(workDatabase, this.qLct9R1Ik, ofzvRP);
            WorkerParameters workerParameters = new WorkerParameters();
            workerParameters.f6rOkeW = fromString;
            workerParameters.whjgU = f6rOkeW;
            workerParameters.ezDzCv6 = new HashSet(arrayList);
            workerParameters.ul9uLJUM = this.QVd7WzeM;
            workerParameters.l844Z = i3;
            workerParameters.UgSSdblux = executorService;
            workerParameters.HFMOOd6dn = ofzvRP;
            workerParameters.pCMOplmOO = c7xlsom;
            workerParameters.ADIKda = ulnew;
            workerParameters.AAWjF6fH = vahyintn;
            if (this.yzolvGg == null) {
                this.yzolvGg = c7xlsom.f6rOkeW(this.ADIKda, jfxwV.ezDzCv6, workerParameters);
            }
            WorkMgr_MI3qQ mI3qQ = this.yzolvGg;
            if (mI3qQ == null) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                HFMOOd6dn();
                return;
            }
            if (mI3qQ.isUsed()) {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                HFMOOd6dn();
                return;
            }
            this.yzolvGg.setUsed();
            workDatabase.ezDzCv6();
            try {
                if (xppwbp.QVd7WzeM(str) == 1) {
                    xppwbp.LjzdkTaiR(2, str);
                    WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) xppwbp.f6rOkeW;
                    workDatabase_Impl2.whjgU();
                    WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) xppwbp.ADIKda;
                    iIivHb f6rOkeW2 = yezjerm.f6rOkeW();
                    if (str == null) {
                        f6rOkeW2.rj2oTU(1);
                    } else {
                        f6rOkeW2.l844Z(1, str);
                    }
                    workDatabase_Impl2.ezDzCv6();
                    try {
                        f6rOkeW2.f6rOkeW();
                        workDatabase_Impl2.wZgCypW();
                        workDatabase_Impl2.QVd7WzeM();
                        yezjerm.ezDzCv6(f6rOkeW2);
                        xppwbp.kYyJL6z(-256, str);
                        Ads_z = true;
                    } catch (Throwable th2) {
                        workDatabase_Impl2.QVd7WzeM();
                        yezjerm.ezDzCv6(f6rOkeW2);
                        throw th2;
                    }
                } else {
                    Ads_z = false;
                }
                workDatabase.wZgCypW();
                if (!Ads_z) {
                    UgSSdblux();
                    return;
                }
                if (pCMOplmOO()) {
                    return;
                }
                BS7ZrDz bS7ZrDz = new BS7ZrDz(this.ADIKda, this.ETXmI, this.yzolvGg, vahyintn, this.LyrUgTu);
                ofzvRP.ul9uLJUM.execute(bS7ZrDz);
                takxJWGp5 takxjwgp5 = bS7ZrDz.ADIKda;
                Graphics_gSRIzyH7 gsrizyh7 = new Graphics_gSRIzyH7(this, 29, takxjwgp5);
                YX9p0MOML yX9p0MOML = new YX9p0MOML(1);
                takxJWGp5 takxjwgp52 = this.u7AVZt5;
                takxjwgp52.l844Z(gsrizyh7, yX9p0MOML);
                takxjwgp5.l844Z(new Graphics_d10(this, takxjwgp5, false, 7), ofzvRP.ul9uLJUM);
                takxjwgp52.l844Z(new UI_Q0IZm(this, this.LjzdkTaiR), ofzvRP.f6rOkeW);
            } catch (Throwable th3) {
                throw th3;
            }
        } finally {
            workDatabase.QVd7WzeM();
        }
    }

    public final void ul9uLJUM() {
        String str = this.AAWjF6fH;
        WorkMgr_xPpWBp xppwbp = this.rGxYDgGQl;
        WorkDatabase workDatabase = this.rj2oTU;
        workDatabase.ezDzCv6();
        try {
            this.VqSO4Lt.getClass();
            xppwbp.O6GpiiET(System.currentTimeMillis(), str);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) xppwbp.f6rOkeW;
            xppwbp.LjzdkTaiR(1, str);
            workDatabase_Impl.whjgU();
            WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) xppwbp.AAWjF6fH;
            iIivHb f6rOkeW = yezjerm.f6rOkeW();
            if (str == null) {
                f6rOkeW.rj2oTU(1);
            } else {
                f6rOkeW.l844Z(1, str);
            }
            workDatabase_Impl.ezDzCv6();
            try {
                f6rOkeW.f6rOkeW();
                workDatabase_Impl.wZgCypW();
                workDatabase_Impl.QVd7WzeM();
                yezjerm.ezDzCv6(f6rOkeW);
                xppwbp.qLct9R1Ik(this.ETXmI.v1apS, str);
                workDatabase_Impl.whjgU();
                yezjerm = (WorkMgr_yEzJerM) xppwbp.UgSSdblux;
                f6rOkeW = yezjerm.f6rOkeW();
                if (str == null) {
                    f6rOkeW.rj2oTU(1);
                } else {
                    f6rOkeW.l844Z(1, str);
                }
                workDatabase_Impl.ezDzCv6();
                try {
                    f6rOkeW.f6rOkeW();
                    workDatabase_Impl.wZgCypW();
                    workDatabase_Impl.QVd7WzeM();
                    yezjerm.ezDzCv6(f6rOkeW);
                    xppwbp.wZgCypW(-1L, str);
                    workDatabase.wZgCypW();
                } finally {
                }
            } finally {
            }
        } finally {
            workDatabase.QVd7WzeM();
            l844Z(false);
        }
    }

    public final void whjgU() {
        if (pCMOplmOO()) {
            return;
        }
        this.rj2oTU.ezDzCv6();
        try {
            int QVd7WzeM = this.rGxYDgGQl.QVd7WzeM(this.AAWjF6fH);
            PoseTrack_BwRocq rj2oTU = this.rj2oTU.rj2oTU();
            String str = this.AAWjF6fH;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rj2oTU.ADIKda;
            workDatabase_Impl.whjgU();
            WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) rj2oTU.QVd7WzeM;
            iIivHb f6rOkeW = yezjerm.f6rOkeW();
            if (str == null) {
                f6rOkeW.rj2oTU(1);
            } else {
                f6rOkeW.l844Z(1, str);
            }
            workDatabase_Impl.ezDzCv6();
            try {
                f6rOkeW.f6rOkeW();
                workDatabase_Impl.wZgCypW();
                if (QVd7WzeM == 0) {
                    l844Z(false);
                } else if (QVd7WzeM == 2) {
                    f6rOkeW(this.wZgCypW);
                } else if (!cJndfciT.whjgU(QVd7WzeM)) {
                    this.nccOKIk2y = -512;
                    ezDzCv6();
                }
                this.rj2oTU.wZgCypW();
                this.rj2oTU.QVd7WzeM();
            } finally {
                workDatabase_Impl.QVd7WzeM();
                yezjerm.ezDzCv6(f6rOkeW);
            }
        } catch (Throwable th) {
            this.rj2oTU.QVd7WzeM();
            throw th;
        }
    }
}
