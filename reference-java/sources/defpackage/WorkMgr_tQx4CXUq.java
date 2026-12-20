package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class WorkMgr_tQx4CXUq implements Runnable {
    public final H0pt5S AAWjF6fH;
    public final Wb0Ld2SK ADIKda;

    static {
        DepthMeshTextureRenderer.A05T2PMh("EnqueueRunnable");
    }

    public WorkMgr_tQx4CXUq(Wb0Ld2SK wb0Ld2SK) {
        H0pt5S h0pt5S = new H0pt5S();
        this.ADIKda = wb0Ld2SK;
        this.AAWjF6fH = h0pt5S;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f6rOkeW(Wb0Ld2SK wb0Ld2SK) {
        boolean Ads_z;
        boolean z2;
        boolean z3;
        List<RHzaV3u> list;
        Throwable th;
        WorkDatabase workDatabase;
        boolean Ads_z4;
        boolean z5;
        WorkDatabase workDatabase2;
        boolean z6;
        wb0Ld2SK.getClass();
        HashSet f6rOkeW = Wb0Ld2SK.f6rOkeW(wb0Ld2SK);
        WorkMgr_w6epFAJOX w6epfajox = wb0Ld2SK.f6rOkeW;
        List list2 = wb0Ld2SK.whjgU;
        String[] strArr = (String[]) f6rOkeW.toArray(new String[0]);
        w6epfajox.whjgU.ezDzCv6.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabase3 = w6epfajox.ezDzCv6;
        boolean z7 = strArr != null && strArr.length > 0;
        if (z7) {
            z2 = false;
            z3 = false;
            Ads_z = true;
            for (String str : strArr) {
                WorkMgr_JfxwV LyrUgTu = workDatabase3.rGxYDgGQl().LyrUgTu(str);
                if (LyrUgTu == null) {
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    z5 = false;
                    break;
                }
                int i = LyrUgTu.whjgU;
                Ads_z &= i == 3;
                if (i == 4) {
                    z3 = true;
                } else if (i == 6) {
                    z2 = true;
                }
            }
        } else {
            Ads_z = true;
            z2 = false;
            z3 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(null);
        if (isEmpty || z7) {
            list = list2;
            th = null;
        } else {
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) workDatabase3.rGxYDgGQl().f6rOkeW;
            th = null;
            ef6Xt5S3 ezDzCv6 = ef6Xt5S3.ezDzCv6(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
            ezDzCv6.rj2oTU(1);
            workDatabase_Impl.whjgU();
            Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv6);
            try {
                ArrayList arrayList = new ArrayList(yzolvGg.getCount());
                while (yzolvGg.moveToNext()) {
                    String string = yzolvGg.isNull(0) ? null : yzolvGg.getString(0);
                    int j8bBm6Bc = BitmapEffectRenderer_Merged.j8bBm6Bc(yzolvGg.getInt(1));
                    string.getClass();
                    vXkXn3LY vxkxn3ly = new vXkXn3LY();
                    List list3 = list2;
                    vxkxn3ly.f6rOkeW = string;
                    vxkxn3ly.whjgU = j8bBm6Bc;
                    arrayList.add(vxkxn3ly);
                    list2 = list3;
                }
                list = list2;
                yzolvGg.close();
                ezDzCv6.ul9uLJUM();
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        int i3 = ((vXkXn3LY) obj).whjgU;
                        if (i3 == 1 || i3 == 2) {
                            z6 = true;
                            z5 = false;
                            break;
                        }
                    }
                    new WorkMgr_pIgol(w6epfajox, 1).run();
                    WorkMgr_xPpWBp rGxYDgGQl = workDatabase3.rGxYDgGQl();
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        String str2 = ((vXkXn3LY) obj2).f6rOkeW;
                        WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) rGxYDgGQl.f6rOkeW;
                        workDatabase_Impl2.whjgU();
                        int i5 = size2;
                        WorkMgr_yEzJerM yezjerm = (WorkMgr_yEzJerM) rGxYDgGQl.ezDzCv6;
                        WorkMgr_xPpWBp xppwbp = rGxYDgGQl;
                        iIivHb f6rOkeW2 = yezjerm.f6rOkeW();
                        if (str2 == null) {
                            workDatabase2 = workDatabase3;
                            f6rOkeW2.rj2oTU(1);
                        } else {
                            workDatabase2 = workDatabase3;
                            f6rOkeW2.l844Z(1, str2);
                        }
                        workDatabase_Impl2.ezDzCv6();
                        try {
                            f6rOkeW2.f6rOkeW();
                            workDatabase_Impl2.wZgCypW();
                            workDatabase_Impl2.QVd7WzeM();
                            yezjerm.ezDzCv6(f6rOkeW2);
                            size2 = i5;
                            rGxYDgGQl = xppwbp;
                            workDatabase3 = workDatabase2;
                        } catch (Throwable th2) {
                            workDatabase_Impl2.QVd7WzeM();
                            yezjerm.ezDzCv6(f6rOkeW2);
                            throw th2;
                        }
                    }
                    workDatabase = workDatabase3;
                    Ads_z4 = true;
                    for (RHzaV3u rHzaV3u : list) {
                        WorkMgr_JfxwV jfxwV = rHzaV3u.whjgU;
                        UUID uuid = rHzaV3u.f6rOkeW;
                        if (!z7 || Ads_z) {
                            jfxwV.LyrUgTu = currentTimeMillis;
                        } else if (z3) {
                            jfxwV.whjgU = 4;
                        } else if (z2) {
                            jfxwV.whjgU = 6;
                        } else {
                            jfxwV.whjgU = 5;
                        }
                        if (jfxwV.whjgU == 1) {
                            Ads_z4 = true;
                        }
                        WorkMgr_xPpWBp rGxYDgGQl2 = workDatabase.rGxYDgGQl();
                        w6epfajox.l844Z.getClass();
                        WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) rGxYDgGQl2.f6rOkeW;
                        workDatabase_Impl3.whjgU();
                        workDatabase_Impl3.ezDzCv6();
                        try {
                            ((WorkMgr_SxV8nZO) rGxYDgGQl2.whjgU).l844Z(jfxwV);
                            workDatabase_Impl3.wZgCypW();
                            if (z7) {
                                int length = strArr.length;
                                int i6 = 0;
                                while (i6 < length) {
                                    String str3 = strArr[i6];
                                    String[] strArr2 = strArr;
                                    WorkMgr_w6epFAJOX w6epfajox2 = w6epfajox;
                                    String uuid2 = uuid.toString();
                                    uuid2.getClass();
                                    y1R9E8N y1r9e8n = new y1R9E8N(uuid2, str3);
                                    WorkMgr_kKz4q UgSSdblux = workDatabase.UgSSdblux();
                                    workDatabase_Impl3 = (WorkDatabase_Impl) UgSSdblux.AAWjF6fH;
                                    workDatabase_Impl3.whjgU();
                                    workDatabase_Impl3.ezDzCv6();
                                    try {
                                        ((WorkMgr_SxV8nZO) UgSSdblux.QVd7WzeM).l844Z(y1r9e8n);
                                        workDatabase_Impl3.wZgCypW();
                                        workDatabase_Impl3.QVd7WzeM();
                                        i6++;
                                        strArr = strArr2;
                                        w6epfajox = w6epfajox2;
                                    } finally {
                                    }
                                }
                            }
                            String[] strArr3 = strArr;
                            WorkMgr_w6epFAJOX w6epfajox3 = w6epfajox;
                            AssetMgmt_rZXh6A5 O6GpiiET = workDatabase.O6GpiiET();
                            String uuid3 = uuid.toString();
                            uuid3.getClass();
                            Set set = rHzaV3u.ezDzCv6;
                            O6GpiiET.getClass();
                            set.getClass();
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                CzvzkT czvzkT = new CzvzkT((String) it.next(), uuid3);
                                workDatabase_Impl3 = (WorkDatabase_Impl) O6GpiiET.ADIKda;
                                workDatabase_Impl3.whjgU();
                                workDatabase_Impl3.ezDzCv6();
                                try {
                                    ((WorkMgr_SxV8nZO) O6GpiiET.AAWjF6fH).l844Z(czvzkT);
                                    workDatabase_Impl3.wZgCypW();
                                } finally {
                                }
                            }
                            if (!isEmpty) {
                                workDatabase.qLct9R1Ik();
                                uuid.toString().getClass();
                                throw th;
                            }
                            strArr = strArr3;
                            w6epfajox = w6epfajox3;
                        } finally {
                        }
                    }
                    z5 = Ads_z4;
                    z6 = true;
                    wb0Ld2SK.l844Z = z6;
                    return z5;
                }
            } catch (Throwable th3) {
                yzolvGg.close();
                ezDzCv6.ul9uLJUM();
                throw th3;
            }
        }
        workDatabase = workDatabase3;
        Ads_z4 = false;
        while (r4.hasNext()) {
        }
        z5 = Ads_z4;
        z6 = true;
        wb0Ld2SK.l844Z = z6;
        return z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean Ads_z;
        H0pt5S h0pt5S = this.AAWjF6fH;
        Wb0Ld2SK wb0Ld2SK = this.ADIKda;
        try {
            wb0Ld2SK.getClass();
            WorkMgr_w6epFAJOX w6epfajox = wb0Ld2SK.f6rOkeW;
            HashSet hashSet = new HashSet();
            hashSet.addAll(wb0Ld2SK.ezDzCv6);
            HashSet f6rOkeW = Wb0Ld2SK.f6rOkeW(wb0Ld2SK);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(wb0Ld2SK.ezDzCv6);
                    Ads_z = false;
                    break;
                } else if (f6rOkeW.contains((String) it.next())) {
                    Ads_z = true;
                    break;
                }
            }
            if (Ads_z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + wb0Ld2SK + ")");
            }
            WorkDatabase workDatabase = w6epfajox.ezDzCv6;
            workDatabase.ezDzCv6();
            try {
                EffectDef_wUzRf.K9OlLG(workDatabase, w6epfajox.whjgU, wb0Ld2SK);
                boolean f6rOkeW2 = f6rOkeW(wb0Ld2SK);
                workDatabase.wZgCypW();
                if (f6rOkeW2) {
                    SqeX2.f6rOkeW(w6epfajox.f6rOkeW, RescheduleReceiver.class, true);
                    WorkMgr_bwZjasqjM.whjgU(w6epfajox.whjgU, w6epfajox.ezDzCv6, w6epfajox.l844Z);
                }
                h0pt5S.f6rOkeW(H0pt5S.ezDzCv6);
            } finally {
                workDatabase.QVd7WzeM();
            }
        } catch (Throwable th) {
            h0pt5S.f6rOkeW(new TKLeNi(th));
        }
    }
}
