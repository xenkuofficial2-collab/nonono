package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class obTvKK6 extends jzU7eHT {
    public final /* synthetic */ PoseTrack_A9wpCYS HFMOOd6dn;
    public final boolean ezDzCv6;
    public final long f6rOkeW;
    public HashSet ul9uLJUM;
    public final boolean whjgU;
    public final LinkedHashSet l844Z = new LinkedHashSet();
    public final DataModel_V5wTnZ UgSSdblux = new DataModel_V5wTnZ(SLvc5Mh.LyrUgTu, Timeline_t78RT.rj2oTU);

    public obTvKK6(PoseTrack_A9wpCYS a9wpCYS, long j, boolean Ads_z, boolean z2, WorkMgr_ODfsaj oDfsaj) {
        this.HFMOOd6dn = a9wpCYS;
        this.f6rOkeW = j;
        this.whjgU = Ads_z;
        this.ezDzCv6 = z2;
    }

    @Override // defpackage.jzU7eHT
    public final URTwCe9Pt AAWjF6fH() {
        return this.HFMOOd6dn.whjgU.AAWjF6fH();
    }

    @Override // defpackage.jzU7eHT
    public final SLvc5Mh ADIKda() {
        return (SLvc5Mh) this.UgSSdblux.getValue();
    }

    @Override // defpackage.jzU7eHT
    public final u3nOIClR ETXmI(duCqq6jce ducqq6jce) {
        return this.HFMOOd6dn.whjgU.ETXmI(ducqq6jce);
    }

    @Override // defpackage.jzU7eHT
    public final long HFMOOd6dn() {
        return this.f6rOkeW;
    }

    @Override // defpackage.jzU7eHT
    public final void K9OlLG(d1j8kzvbl d1j8kzvblVar) {
        this.HFMOOd6dn.whjgU.K9OlLG(d1j8kzvblVar);
    }

    @Override // defpackage.jzU7eHT
    public final void LyrUgTu(Set set) {
        HashSet hashSet = this.ul9uLJUM;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.ul9uLJUM = hashSet;
        }
        hashSet.add(set);
    }

    public final void O6GpiiET() {
        LinkedHashSet<PoseTrack_A9wpCYS> linkedHashSet = this.l844Z;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.ul9uLJUM;
        if (hashSet != null) {
            for (PoseTrack_A9wpCYS a9wpCYS : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(a9wpCYS.ezDzCv6);
                }
            }
        }
        linkedHashSet.clear();
    }

    @Override // defpackage.jzU7eHT
    public final void QVd7WzeM(PoseTrack_tjtcvTYgF tjtcvtygf) {
        PoseTrack_A9wpCYS a9wpCYS = this.HFMOOd6dn;
        a9wpCYS.whjgU.QVd7WzeM(a9wpCYS.pCMOplmOO);
        a9wpCYS.whjgU.QVd7WzeM(tjtcvtygf);
    }

    @Override // defpackage.jzU7eHT
    public final boolean UgSSdblux() {
        return this.ezDzCv6;
    }

    @Override // defpackage.jzU7eHT
    public final void VqSO4Lt(PoseTrack_tjtcvTYgF tjtcvtygf) {
        this.HFMOOd6dn.whjgU.VqSO4Lt(tjtcvtygf);
    }

    @Override // defpackage.jzU7eHT
    public final void ezDzCv6() {
        PoseTrack_A9wpCYS a9wpCYS = this.HFMOOd6dn;
        a9wpCYS.efpUr--;
    }

    @Override // defpackage.jzU7eHT
    public final void f6rOkeW(PoseTrack_tjtcvTYgF tjtcvtygf, HZG6iE9 hZG6iE9) {
        this.HFMOOd6dn.whjgU.f6rOkeW(tjtcvtygf, hZG6iE9);
    }

    @Override // defpackage.jzU7eHT
    public final boolean l844Z() {
        return this.whjgU;
    }

    @Override // defpackage.jzU7eHT
    public final CNz0M pCMOplmOO() {
        return this.HFMOOd6dn.pCMOplmOO;
    }

    @Override // defpackage.jzU7eHT
    public final void qLct9R1Ik() {
        this.HFMOOd6dn.efpUr++;
    }

    @Override // defpackage.jzU7eHT
    public final void rGxYDgGQl(PoseTrack_tjtcvTYgF tjtcvtygf) {
        this.HFMOOd6dn.whjgU.rGxYDgGQl(tjtcvtygf);
    }

    @Override // defpackage.jzU7eHT
    public final void rj2oTU(PoseTrack_A9wpCYS a9wpCYS) {
        HashSet hashSet = this.ul9uLJUM;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                a9wpCYS.getClass();
                set.remove(a9wpCYS.ezDzCv6);
            }
        }
        LinkedHashSet linkedHashSet = this.l844Z;
        GLRender_Nah0nt.ADIKda(linkedHashSet);
        linkedHashSet.remove(a9wpCYS);
    }

    @Override // defpackage.jzU7eHT
    public final boolean ul9uLJUM() {
        return this.HFMOOd6dn.whjgU.ul9uLJUM();
    }

    @Override // defpackage.jzU7eHT
    public final void wZgCypW(PoseTrack_A9wpCYS a9wpCYS) {
        this.l844Z.add(a9wpCYS);
    }

    @Override // defpackage.jzU7eHT
    public final Kbp5XgXS7 whjgU(PoseTrack_tjtcvTYgF tjtcvtygf, Analytics_hLre3N hlre3n, HZG6iE9 hZG6iE9) {
        return this.HFMOOd6dn.whjgU.whjgU(tjtcvtygf, hlre3n, hZG6iE9);
    }

    @Override // defpackage.jzU7eHT
    public final Kbp5XgXS7 yzolvGg(PoseTrack_tjtcvTYgF tjtcvtygf, Analytics_hLre3N hlre3n, Kbp5XgXS7 kbp5XgXS7) {
        return this.HFMOOd6dn.whjgU.yzolvGg(tjtcvtygf, hlre3n, kbp5XgXS7);
    }
}
