package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class WorkMgr_GvDwFeCSK {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        DepthMeshTextureRenderer.A05T2PMh("DiagnosticsWrkr");
    }

    public static final void f6rOkeW(WorkMgr_ODfsaj oDfsaj, AssetMgmt_rZXh6A5 rzxh6a5, UI_ktUO5n5xH ktuo5n5xh, ArrayList arrayList) {
        String str;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) obj;
            eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(jfxwV);
            String str2 = jfxwV.f6rOkeW;
            zMrbncyEP ezDzCv6 = ktuo5n5xh.ezDzCv6(VqSO4Lt);
            Integer valueOf = ezDzCv6 != null ? Integer.valueOf(ezDzCv6.ezDzCv6) : null;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) oDfsaj.AAWjF6fH;
            ef6Xt5S3 ezDzCv62 = ef6Xt5S3.ezDzCv6(1, "SELECT name FROM workname WHERE work_spec_id=?");
            if (str2 == null) {
                ezDzCv62.rj2oTU(1);
            } else {
                ezDzCv62.l844Z(1, str2);
            }
            workDatabase_Impl.whjgU();
            Cursor yzolvGg = workDatabase_Impl.yzolvGg(ezDzCv62);
            try {
                ArrayList arrayList2 = new ArrayList(yzolvGg.getCount());
                while (yzolvGg.moveToNext()) {
                    arrayList2.add(yzolvGg.isNull(0) ? null : yzolvGg.getString(0));
                }
                yzolvGg.close();
                ezDzCv62.ul9uLJUM();
                String RB9Whqf = BVWVeKmIb.RB9Whqf(arrayList2, ",", null, null, null, 62);
                String RB9Whqf2 = BVWVeKmIb.RB9Whqf(rzxh6a5.QVd7WzeM(str2), ",", null, null, null, 62);
                StringBuilder sb = new StringBuilder("\n");
                sb.append(str2);
                sb.append("\t ");
                sb.append(jfxwV.ezDzCv6);
                sb.append("\t ");
                sb.append(valueOf);
                sb.append("\t ");
                switch (jfxwV.whjgU) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sb.append(str);
                sb.append("\t ");
                sb.append(RB9Whqf);
                sb.append("\t ");
                sb.append(RB9Whqf2);
                sb.append('\t');
            } catch (Throwable th) {
                yzolvGg.close();
                ezDzCv62.ul9uLJUM();
                throw th;
            }
        }
    }
}
