package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class NhVRr7lb extends Q6dbp9cJf {
    @Override // defpackage.Q6dbp9cJf
    public final List ezDzCv6(long j, Object obj) {
        ySi0j ysi0j = (ySi0j) tZL2OfSd.ezDzCv6.QVd7WzeM(j, obj);
        if (((bJD8g) ysi0j).ADIKda) {
            return ysi0j;
        }
        int size = ysi0j.size();
        ySi0j HFMOOd6dn = ysi0j.HFMOOd6dn(size == 0 ? 10 : size * 2);
        tZL2OfSd.K9OlLG(obj, j, HFMOOd6dn);
        return HFMOOd6dn;
    }

    @Override // defpackage.Q6dbp9cJf
    public final void f6rOkeW(long j, Object obj) {
        bJD8g bjd8g = (bJD8g) ((ySi0j) tZL2OfSd.ezDzCv6.QVd7WzeM(j, obj));
        if (bjd8g.ADIKda) {
            bjd8g.ADIKda = false;
        }
    }

    @Override // defpackage.Q6dbp9cJf
    public final void whjgU(Object obj, long j, Object obj2) {
        kafUJK kafujk = tZL2OfSd.ezDzCv6;
        ySi0j ysi0j = (ySi0j) kafujk.QVd7WzeM(j, obj);
        ySi0j ysi0j2 = (ySi0j) kafujk.QVd7WzeM(j, obj2);
        int size = ysi0j.size();
        int size2 = ysi0j2.size();
        if (size > 0 && size2 > 0) {
            if (!((bJD8g) ysi0j).ADIKda) {
                ysi0j = ysi0j.HFMOOd6dn(size2 + size);
            }
            ysi0j.addAll(ysi0j2);
        }
        if (size > 0) {
            ysi0j2 = ysi0j;
        }
        tZL2OfSd.K9OlLG(obj, j, ysi0j2);
    }
}
