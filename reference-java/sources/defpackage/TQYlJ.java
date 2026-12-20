package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class TQYlJ implements HZG6iE9 {
    public final /* synthetic */ HZG6iE9 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ TQYlJ(int i, HZG6iE9 hZG6iE9) {
        this.ADIKda = 0;
        this.AAWjF6fH = hZG6iE9;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        DPe15PS dPe15PS;
        BR5hKZl9 bR5hKZl9;
        PoseTrack_gUo9vfan guo9vfan;
        List list;
        int i = this.ADIKda;
        r1 = false;
        r1 = false;
        boolean Ads_z = false;
        Object obj3 = null;
        HZG6iE9 hZG6iE9 = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                EffectDef_mkhcLAB.LyrUgTu(hZG6iE9, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return RHta768t.f6rOkeW;
            case 1:
                na0xY48 na0xy48 = (na0xY48) obj;
                List list2 = (List) hZG6iE9.invoke(na0xy48, obj2);
                int size = list2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj4 = list2.get(i2);
                    if (obj4 != null && (dPe15PS = na0xy48.AAWjF6fH) != null && !dPe15PS.ezDzCv6(obj4)) {
                        throw new IllegalArgumentException(("item at index " + i2 + " can't be saved: " + obj4).toString());
                    }
                }
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
            default:
                wrznDVW wrzndvw = (wrznDVW) obj;
                Object obj5 = (Long) obj2;
                obj5.getClass();
                wrzndvw.getClass();
                if (hZG6iE9 == null || (bR5hKZl9 = (BR5hKZl9) hZG6iE9.invoke(wrzndvw, obj5)) == null) {
                    bR5hKZl9 = wrzndvw.ul9uLJUM;
                }
                uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                if (upkbnef == null) {
                    return null;
                }
                PoseTrack_gUo9vfan guo9vfan2 = upkbnef.f6rOkeW;
                List list3 = Model3D_mH4x0fxI.f6rOkeW;
                BNCXrIt bNCXrIt = guo9vfan2.rj2oTU;
                if (bNCXrIt != null) {
                    List list4 = Model3D_kWqxv.f6rOkeW;
                    guo9vfan = Model3D_kWqxv.pCMOplmOO(guo9vfan2, bNCXrIt.HFMOOd6dn);
                } else {
                    guo9vfan = guo9vfan2;
                }
                PoseTrack_gUo9vfan HFMOOd6dn = Model3D_mH4x0fxI.HFMOOd6dn(guo9vfan, LQieKsISC.ADIKda);
                Integer num = guo9vfan2.qLct9R1Ik.f6rOkeW;
                if (num != null) {
                    int intValue = num.intValue();
                    Iterator it = guo9vfan2.VqSO4Lt.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (((R7ZJN) next).f6rOkeW == intValue) {
                                obj3 = next;
                            }
                        }
                    }
                    obj3 = (R7ZJN) obj3;
                }
                if (obj3 == null) {
                    if (guo9vfan2.rj2oTU != null && ((list = upkbnef.whjgU) == null || !list.isEmpty())) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((Timeline_xsf5Ve8AE) it2.next()).ul9uLJUM) {
                            }
                        }
                    }
                    return new lfMxK(HFMOOd6dn, Ads_z, 28);
                }
                Ads_z = true;
                return new lfMxK(HFMOOd6dn, Ads_z, 28);
        }
    }

    public /* synthetic */ TQYlJ(HZG6iE9 hZG6iE9, int i, byte Ads_b) {
        this.ADIKda = i;
        this.AAWjF6fH = hZG6iE9;
    }
}
