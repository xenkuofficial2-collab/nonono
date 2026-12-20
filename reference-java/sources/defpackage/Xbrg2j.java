package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Xbrg2j extends igZqu implements dLG4I {
    public static final Xbrg2j VqSO4Lt = new Xbrg2j(1, EffectDef_VVuLd.class, "weighUndoState", "EditorScreenContent$weighUndoState(Lcom/angkin/keyflow/ui/screens/editor/EditorUndoState;)J", 0);

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        List list;
        long j;
        long j2;
        long j3;
        PoseTrack_gUo9vfan guo9vfan;
        Zd3i3HDas zd3i3HDas = (Zd3i3HDas) obj;
        zd3i3HDas.getClass();
        List list2 = Timeline_G5BExk.f6rOkeW;
        Timeline_CIEeezFy cIEeezFy = zd3i3HDas.f6rOkeW;
        List list3 = cIEeezFy.f6rOkeW;
        long j4 = 512;
        long size = list3.size() * 512;
        Iterator it = list3.iterator();
        long j5 = 0;
        while (true) {
            long j6 = 256;
            if (!it.hasNext()) {
                break;
            }
            BR5hKZl9 bR5hKZl9 = ((wrznDVW) it.next()).ul9uLJUM;
            uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
            if (upkbnef == null || (guo9vfan = upkbnef.f6rOkeW) == null) {
                list = list3;
                j = size;
                j2 = j4;
                j3 = 0;
            } else {
                AT7YH2do aT7YH2do = guo9vfan.ETXmI;
                j2 = j4;
                long length = ((guo9vfan.f6rOkeW.length() + guo9vfan.QVd7WzeM.length() + guo9vfan.whjgU.length()) * 2) + j2;
                long j7 = 0;
                for (Map.Entry entry : guo9vfan.AAWjF6fH.entrySet()) {
                    j7 = H6OWkXZ5h.HFMOOd6dn(((String) entry.getValue()).length() + ((String) entry.getKey()).length(), 2L, 96L, j7);
                }
                long j8 = 96;
                long j9 = length + j7;
                Iterator it2 = guo9vfan.ADIKda.iterator();
                long j10 = 0;
                while (it2.hasNext()) {
                    long j11 = j8;
                    long size2 = (r15.ul9uLJUM.size() * j11) + j6;
                    Iterator it3 = ((kwxop) it2.next()).l844Z.values().iterator();
                    long j12 = 0;
                    while (it3.hasNext()) {
                        j12 = H6OWkXZ5h.HFMOOd6dn(((tvAmOQAiJ) it3.next()).f6rOkeW.length(), 2L, 192L, j12);
                        j6 = j6;
                    }
                    j10 = size2 + j12 + j10;
                    j8 = j11;
                }
                long j13 = j8;
                long j14 = j6;
                long j15 = 192;
                long size3 = (aT7YH2do.UgSSdblux.size() * j13) + j9 + j10 + (aT7YH2do.l844Z != null ? (r4.f6rOkeW.length() * 2) + 128 : 0L);
                Iterator it4 = guo9vfan.VqSO4Lt.iterator();
                long j16 = 0;
                while (it4.hasNext()) {
                    j16 = H6OWkXZ5h.HFMOOd6dn(((R7ZJN) it4.next()).whjgU.length(), 2L, 64L, j16);
                }
                long size4 = (guo9vfan.LjzdkTaiR.size() * 64) + (guo9vfan.rGxYDgGQl.size() * 64) + size3 + j16 + (guo9vfan.rj2oTU != null ? (r4.f6rOkeW.length() * 2) + 128 : 0L) + (guo9vfan.v1apS != null ? (r7.K9OlLG.size() * 32) + (r7.VqSO4Lt * 8) + j14 : 0L);
                Iterator it5 = guo9vfan.kYyJL6z.iterator();
                long j17 = 0;
                while (it5.hasNext()) {
                    long j18 = j15;
                    long length2 = (r5.whjgU.length() * 2) + 128;
                    Iterator it6 = ((PoseTrack_YF7Lw) it5.next()).UgSSdblux.iterator();
                    long j19 = 0;
                    while (it6.hasNext()) {
                        j19 = H6OWkXZ5h.HFMOOd6dn(((PoseTrack_Xt3f2) it6.next()).whjgU.size(), 64L, 32L, j19);
                        list3 = list3;
                        size = size;
                    }
                    j17 += length2 + j19;
                    j15 = j18;
                }
                list = list3;
                j = size;
                long j20 = j15;
                long DataModel_j21 = size4 + j17;
                long j22 = 0;
                for (ziZyFV zizyfv : guo9vfan.u7AVZt5) {
                    j22 = H6OWkXZ5h.HFMOOd6dn(zizyfv.ul9uLJUM.size(), 16L, (zizyfv.whjgU.length() * 2) + j14, j22);
                }
                long j23 = DataModel_j21 + j22;
                long j24 = 0;
                for (Z0ijdx5D z0ijdx5D : guo9vfan.nccOKIk2y) {
                    j24 = H6OWkXZ5h.HFMOOd6dn(z0ijdx5D.ezDzCv6.size(), 24L, (z0ijdx5D.whjgU.length() * 2) + j20, j24);
                }
                j3 = (guo9vfan.efpUr.size() * j13) + j23 + j24;
            }
            j5 += j3;
            j4 = j2;
            list3 = list;
            size = j;
        }
        List list4 = list3;
        long j25 = size + j5;
        Iterator it7 = cIEeezFy.u7AVZt5.values().iterator();
        long j26 = 0;
        while (it7.hasNext()) {
            long j27 = 0;
            while (((Map) it7.next()).values().iterator().hasNext()) {
                j27 += ((List) UI_r6.next()).size();
            }
            j26 += j27;
        }
        long j28 = (j26 * 48) + j25;
        long j29 = 0;
        while (cIEeezFy.efpUr.values().iterator().hasNext()) {
            j29 += ((List) r1.next()).size();
        }
        long j30 = (j29 * 256) + j28;
        long j31 = 0;
        while (cIEeezFy.nccOKIk2y.values().iterator().hasNext()) {
            j31 += ((Map) r0.next()).size();
        }
        return Long.valueOf((list4.size() * 960) + (j31 * 256) + j30);
    }
}
