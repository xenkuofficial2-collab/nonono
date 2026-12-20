package defpackage;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class QMBjA {
    public final Set ezDzCv6;
    public final zB4Pml1Uz f6rOkeW;
    public volatile JFQRMx ul9uLJUM;
    public final HObstNi whjgU;

    public QMBjA(zB4Pml1Uz zb4pml1uz, int i, HObstNi hObstNi, int i2) {
        Set set;
        SecureRandom secureRandom = new SecureRandom();
        hObstNi = (i2 & 8) != 0 ? null : hObstNi;
        this.f6rOkeW = zb4pml1uz;
        this.whjgU = hObstNi;
        if (i <= 3) {
            set = BVWVeKmIb.veVFw0SX(EffectDef_p54LN8d.rinpGNjq6(0, i < 0 ? 0 : i));
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (linkedHashSet.size() < 3) {
                linkedHashSet.add(Integer.valueOf(secureRandom.nextInt(i)));
            }
            set = linkedHashSet;
        }
        this.ezDzCv6 = set;
    }

    /* JADX WARN: Unreachable blocks removed: 14, instructions: 21 */
    public final boolean ezDzCv6(dLG4I dlg4i) {
        return true;
    }

    public final void f6rOkeW(int i, Timeline_CIEeezFy cIEeezFy, Map map) {
        ARK7g aRK7g;
        if (this.ezDzCv6.contains(Integer.valueOf(i))) {
            JFQRMx jFQRMx = this.ul9uLJUM;
            HashSet hashSet = new HashSet();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList j8bBm6Bc = Timeline_xc1.j8bBm6Bc(cIEeezFy, map);
            int size = j8bBm6Bc.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = j8bBm6Bc.get(i2);
                i2++;
                Iterable<Xke4AdRM> iterable = (List) map.get(((wrznDVW) obj).f6rOkeW);
                if (iterable == null) {
                    iterable = iSrlW8ZYG.ADIKda;
                }
                for (Xke4AdRM xke4AdRM : iterable) {
                    Set set = f60d5.f6rOkeW;
                    String str = xke4AdRM.f6rOkeW;
                    if (f60d5.f6rOkeW(str)) {
                        hashSet.add(str);
                    } else {
                        t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                        if (t1wxl4g.ezDzCv6(str)) {
                            if (jFQRMx != null) {
                                if (((ObpsH) ((HashMap) jFQRMx.QVd7WzeM).get(str)) != null) {
                                    aRK7g = (ARK7g) ((HashMap) jFQRMx.ETXmI).get(str);
                                    if (aRK7g != ARK7g.ADIKda && aRK7g != ARK7g.QVd7WzeM) {
                                        linkedHashSet.add(str);
                                    }
                                }
                            } else if (t1wxl4g.pCMOplmOO(str) != null) {
                                FwjSc l844Z = t1wxl4g.l844Z(str);
                                aRK7g = l844Z != null ? l844Z.pCMOplmOO : null;
                                if (aRK7g != ARK7g.ADIKda) {
                                    linkedHashSet.add(str);
                                }
                            }
                        }
                    }
                }
            }
            ArrayList O6GpiiET = Timeline_xc1.O6GpiiET(hashSet, linkedHashSet, false, false);
            if (!O6GpiiET.isEmpty() && !ezDzCv6(new KdoVZ(7))) {
                throw new wNMyfhe2(3, O6GpiiET);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.lang.Throwable] */
    public final void whjgU(Timeline_CIEeezFy cIEeezFy) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ARK7g aRK7g;
        JFQRMx jFQRMx = this.ul9uLJUM;
        Map map = cIEeezFy.efpUr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(map.size()));
        Iterator it = map.entrySet().iterator();
        while (true) {
            arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (((HyAptSK) obj).ezDzCv6) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList3.get(i);
                i++;
                HyAptSK hyAptSK = (HyAptSK) obj2;
                arrayList4.add(new Xke4AdRM(hyAptSK.whjgU, null, LQieKsISC.ADIKda, hyAptSK.l844Z));
            }
            linkedHashMap.put(key, arrayList4);
        }
        ArrayList j8bBm6Bc = Timeline_xc1.j8bBm6Bc(cIEeezFy, linkedHashMap);
        HashSet hashSet = new HashSet();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size2 = j8bBm6Bc.size();
        boolean Ads_z = false;
        boolean z2 = false;
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = j8bBm6Bc.get(i2);
            i2++;
            wrznDVW wrzndvw = (wrznDVW) obj3;
            List<HyAptSK> list2 = (List) map.get(wrzndvw.f6rOkeW);
            if (list2 == null) {
                list2 = iSrlW8ZYG.ADIKda;
            }
            if (!list2.isEmpty()) {
                for (HyAptSK hyAptSK2 : list2) {
                    JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                    if (JmgJQgjg.ADIKda(hyAptSK2.whjgU)) {
                        arrayList2 = EffectShapeDefinitions.wZgCypW(list2);
                        break;
                    }
                }
            }
            arrayList2 = arrayList;
            int i3 = 0;
            for (Object obj4 : list2) {
                int i4 = i3 + 1;
                ?? r18 = arrayList;
                if (i3 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw r18;
                }
                HyAptSK hyAptSK3 = (HyAptSK) obj4;
                boolean z3 = hyAptSK3.ezDzCv6;
                String str = hyAptSK3.whjgU;
                if (z3) {
                    if ((arrayList2 != null ? (IVy471p) arrayList2.get(i3) : r18) != IVy471p.QVd7WzeM) {
                        if (f60d5.f6rOkeW(str)) {
                            hashSet.add(str);
                        } else {
                            t1WXl4G t1wxl4g = t1WXl4G.whjgU;
                            if (t1wxl4g.ezDzCv6(str)) {
                                if (jFQRMx != null) {
                                    if (((ObpsH) ((HashMap) jFQRMx.QVd7WzeM).get(str)) != null) {
                                        aRK7g = (ARK7g) ((HashMap) jFQRMx.ETXmI).get(str);
                                        if (aRK7g != ARK7g.ADIKda && aRK7g != ARK7g.QVd7WzeM) {
                                            linkedHashSet.add(str);
                                        }
                                    }
                                } else if (t1wxl4g.pCMOplmOO(str) != null) {
                                    FwjSc l844Z = t1wxl4g.l844Z(str);
                                    aRK7g = l844Z != null ? l844Z.pCMOplmOO : r18;
                                    if (aRK7g != ARK7g.ADIKda) {
                                        linkedHashSet.add(str);
                                    }
                                }
                            }
                        }
                    }
                }
                i3 = i4;
                arrayList = r18;
            }
            ArrayList arrayList5 = arrayList;
            DataModel_eQlr9C eqlr9c = pE6DD.f6rOkeW;
            if (wrzndvw.ul9uLJUM instanceof Qcmk62) {
                Ads_z = true;
            }
            if (EffectDef_VVuLd.rDKpR1(wrzndvw)) {
                z2 = true;
            }
            arrayList = arrayList5;
        }
        ArrayList O6GpiiET = Timeline_xc1.O6GpiiET(hashSet, linkedHashSet, Ads_z, z2);
        if (!O6GpiiET.isEmpty() && !ezDzCv6(new KdoVZ(8))) {
            throw new wNMyfhe2(2, O6GpiiET);
        }
    }
}
