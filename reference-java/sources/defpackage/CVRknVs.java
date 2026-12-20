package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class CVRknVs extends Q6dbp9cJf {
    public static final Class ezDzCv6 = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List ul9uLJUM(long j, Object obj, int i) {
        List list = (List) tZL2OfSd.ezDzCv6.QVd7WzeM(j, obj);
        if (list.isEmpty()) {
            List gMoDUTlM = list instanceof n6fEPxr ? new GMoDUTlM(i) : ((list instanceof jfAzlXYk) && (list instanceof ySi0j)) ? ((ySi0j) list).HFMOOd6dn(i) : new ArrayList(i);
            tZL2OfSd.K9OlLG(obj, j, gMoDUTlM);
            return gMoDUTlM;
        }
        if (ezDzCv6.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            tZL2OfSd.K9OlLG(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof H0tdUpm) {
            H0tdUpm h0tdUpm = (H0tdUpm) list;
            GMoDUTlM gMoDUTlM2 = new GMoDUTlM(h0tdUpm.size() + i);
            gMoDUTlM2.addAll(h0tdUpm);
            tZL2OfSd.K9OlLG(obj, j, gMoDUTlM2);
            return gMoDUTlM2;
        }
        if ((list instanceof jfAzlXYk) && (list instanceof ySi0j)) {
            ySi0j ysi0j = (ySi0j) list;
            if (!((bJD8g) ysi0j).ADIKda) {
                ySi0j HFMOOd6dn = ysi0j.HFMOOd6dn(list.size() + i);
                tZL2OfSd.K9OlLG(obj, j, HFMOOd6dn);
                return HFMOOd6dn;
            }
        }
        return list;
    }

    @Override // defpackage.Q6dbp9cJf
    public final List ezDzCv6(long j, Object obj) {
        return ul9uLJUM(j, obj, 10);
    }

    @Override // defpackage.Q6dbp9cJf
    public final void f6rOkeW(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) tZL2OfSd.ezDzCv6.QVd7WzeM(j, obj);
        if (list instanceof n6fEPxr) {
            unmodifiableList = ((n6fEPxr) list).AAWjF6fH();
        } else {
            if (ezDzCv6.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof jfAzlXYk) && (list instanceof ySi0j)) {
                bJD8g bjd8g = (bJD8g) ((ySi0j) list);
                boolean Ads_z = bjd8g.ADIKda;
                if (Ads_z && Ads_z) {
                    bjd8g.ADIKda = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        tZL2OfSd.K9OlLG(obj, j, unmodifiableList);
    }

    @Override // defpackage.Q6dbp9cJf
    public final void whjgU(Object obj, long j, Object obj2) {
        List list = (List) tZL2OfSd.ezDzCv6.QVd7WzeM(j, obj2);
        List ul9uLJUM = ul9uLJUM(j, obj, list.size());
        int size = ul9uLJUM.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            ul9uLJUM.addAll(list);
        }
        if (size > 0) {
            list = ul9uLJUM;
        }
        tZL2OfSd.K9OlLG(obj, j, list);
    }
}
