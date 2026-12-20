package defpackage;

import android.database.Cursor;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class YSPW6i {
    public final Set ezDzCv6;
    public final String f6rOkeW;
    public final Set ul9uLJUM;
    public final Map whjgU;

    public YSPW6i(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.f6rOkeW = str;
        this.whjgU = map;
        this.ezDzCv6 = abstractSet;
        this.ul9uLJUM = abstractSet2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x01c9, code lost:
    
        r8 = defpackage.MediaCodec_L8WylxF6.ezDzCv6(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01cd, code lost:
    
        r2.close();
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final YSPW6i f6rOkeW(bY81JwVKU by81jwvku, String str) {
        Map whjgU;
        Cursor QVd7WzeM = by81jwvku.QVd7WzeM(new ka1(H6OWkXZ5h.VqSO4Lt("PRAGMA table_info(`", str, "`)"), 2));
        try {
            if (QVd7WzeM.getColumnCount() <= 0) {
                whjgU = LQieKsISC.ADIKda;
                QVd7WzeM.close();
            } else {
                int columnIndex = QVd7WzeM.getColumnIndex("name");
                int columnIndex2 = QVd7WzeM.getColumnIndex("type");
                int columnIndex3 = QVd7WzeM.getColumnIndex("notnull");
                int columnIndex4 = QVd7WzeM.getColumnIndex("pk");
                int columnIndex5 = QVd7WzeM.getColumnIndex("dflt_value");
                CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
                while (QVd7WzeM.moveToNext()) {
                    String string = QVd7WzeM.getString(columnIndex);
                    String string2 = QVd7WzeM.getString(columnIndex2);
                    boolean Ads_z = QVd7WzeM.getInt(columnIndex3) != 0;
                    int i = QVd7WzeM.getInt(columnIndex4);
                    String string3 = QVd7WzeM.getString(columnIndex5);
                    string.getClass();
                    string2.getClass();
                    cg2ol92z7.put(string, new x0erTkFc(string, string2, i, string3, 2, Ads_z));
                }
                whjgU = cg2ol92z7.whjgU();
                QVd7WzeM.close();
            }
            QVd7WzeM = by81jwvku.QVd7WzeM(new ka1(H6OWkXZ5h.VqSO4Lt("PRAGMA foreign_key_list(`", str, "`)"), 2));
            try {
                int columnIndex6 = QVd7WzeM.getColumnIndex("id");
                int columnIndex7 = QVd7WzeM.getColumnIndex("seq");
                int columnIndex8 = QVd7WzeM.getColumnIndex("table");
                int columnIndex9 = QVd7WzeM.getColumnIndex("on_delete");
                int columnIndex10 = QVd7WzeM.getColumnIndex("on_update");
                List u7AVZt5 = PoseTrack_m6rBuRHqC.u7AVZt5(QVd7WzeM);
                QVd7WzeM.moveToPosition(-1);
                DataModel_WJqja wJqja = new DataModel_WJqja();
                while (QVd7WzeM.moveToNext()) {
                    if (QVd7WzeM.getInt(columnIndex7) == 0) {
                        int i2 = QVd7WzeM.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i3 = columnIndex6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : u7AVZt5) {
                            int i4 = columnIndex7;
                            List list = u7AVZt5;
                            if (((GbrZj2n) obj).ADIKda == i2) {
                                arrayList3.add(obj);
                            }
                            columnIndex7 = i4;
                            u7AVZt5 = list;
                        }
                        int i5 = columnIndex7;
                        List list2 = u7AVZt5;
                        int i6 = 0;
                        for (int size = arrayList3.size(); i6 < size; size = size) {
                            Object obj2 = arrayList3.get(i6);
                            i6++;
                            GbrZj2n gbrZj2n = (GbrZj2n) obj2;
                            arrayList.add(gbrZj2n.QVd7WzeM);
                            arrayList2.add(gbrZj2n.ETXmI);
                        }
                        String string4 = QVd7WzeM.getString(columnIndex8);
                        string4.getClass();
                        String string5 = QVd7WzeM.getString(columnIndex9);
                        string5.getClass();
                        String string6 = QVd7WzeM.getString(columnIndex10);
                        string6.getClass();
                        wJqja.add(new flQE0OxO(string4, string5, string6, arrayList, arrayList2));
                        columnIndex6 = i3;
                        columnIndex7 = i5;
                        u7AVZt5 = list2;
                    }
                }
                DataModel_WJqja ezDzCv6 = MediaCodec_L8WylxF6.ezDzCv6(wJqja);
                QVd7WzeM.close();
                QVd7WzeM = by81jwvku.QVd7WzeM(new ka1("PRAGMA index_list(`" + str + "`)", 2));
                try {
                    int columnIndex11 = QVd7WzeM.getColumnIndex("name");
                    int columnIndex12 = QVd7WzeM.getColumnIndex("origin");
                    int columnIndex13 = QVd7WzeM.getColumnIndex("unique");
                    DataModel_WJqja wJqja2 = null;
                    if (columnIndex11 != -1 && columnIndex12 != -1 && columnIndex13 != -1) {
                        DataModel_WJqja wJqja3 = new DataModel_WJqja();
                        while (true) {
                            if (!QVd7WzeM.moveToNext()) {
                                break;
                            }
                            if ("c".equals(QVd7WzeM.getString(columnIndex12))) {
                                String string7 = QVd7WzeM.getString(columnIndex11);
                                boolean z2 = QVd7WzeM.getInt(columnIndex13) == 1;
                                string7.getClass();
                                BHy6AwzFX nccOKIk2y = PoseTrack_m6rBuRHqC.nccOKIk2y(by81jwvku, string7, z2);
                                if (nccOKIk2y == null) {
                                    QVd7WzeM.close();
                                    break;
                                }
                                wJqja3.add(nccOKIk2y);
                            }
                        }
                        return new YSPW6i(str, whjgU, ezDzCv6, wJqja2);
                    }
                    QVd7WzeM.close();
                    return new YSPW6i(str, whjgU, ezDzCv6, wJqja2);
                } finally {
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YSPW6i)) {
            return false;
        }
        YSPW6i ySPW6i = (YSPW6i) obj;
        if (!this.f6rOkeW.equals(ySPW6i.f6rOkeW) || !this.whjgU.equals(ySPW6i.whjgU) || !EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, ySPW6i.ezDzCv6)) {
            return false;
        }
        Set set2 = this.ul9uLJUM;
        if (set2 == null || (set = ySPW6i.ul9uLJUM) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.ezDzCv6.hashCode() + cJndfciT.LyrUgTu(this.whjgU, this.f6rOkeW.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f6rOkeW + "', columns=" + this.whjgU + ", foreignKeys=" + this.ezDzCv6 + ", indices=" + this.ul9uLJUM + '}';
    }
}
