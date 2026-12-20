package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final /* synthetic */ class d1MN1 implements OeH2scV0n {
    public final /* synthetic */ DataModel_ku1nCC8J AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ de0C1i K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ NVU1I76T QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ d1MN1(long j, DataModel_ku1nCC8J ku1ncc8j, DataModel_ku1nCC8J ku1ncc8j2, BiWD0 biWD0, NVU1I76T nvu1i76t, bcOBOeMNL bcoboemnl, DataModel_ku1nCC8J ku1ncc8j3) {
        this.ETXmI = j;
        this.AAWjF6fH = ku1ncc8j;
        this.yzolvGg = ku1ncc8j2;
        this.wZgCypW = biWD0;
        this.QVd7WzeM = nvu1i76t;
        this.K9OlLG = bcoboemnl;
        this.LyrUgTu = ku1ncc8j3;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        RandomAccess nxY6Wnl;
        Object obj;
        DataModel_ku1nCC8J ku1ncc8j;
        BR5hKZl9 bR5hKZl9;
        Object obj2;
        int i = this.ADIKda;
        de0C1i de0c1i = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        NVU1I76T nvu1i76t = this.QVd7WzeM;
        switch (i) {
            case 0:
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj5;
                BiWD0 biWD0 = (BiWD0) obj3;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) de0c1i;
                DataModel_ku1nCC8J ku1ncc8j3 = (DataModel_ku1nCC8J) obj4;
                HashSet hashSet = new HashSet();
                long j = 0;
                hashSet.add(0L);
                long j2 = this.ETXmI;
                hashSet.add(Long.valueOf(j2));
                ListIterator listIterator = this.AAWjF6fH.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        List<String> UhKhm3qDn = !ku1ncc8j2.isEmpty() ? ModelVideoImportPipeline.w1oFEcp8(ku1ncc8j2).ezDzCv6 : oq9Xze3p.UhKhm3qDn((String) bcoboemnl.getValue());
                        for (String str : UhKhm3qDn) {
                            ListIterator listIterator2 = ku1ncc8j3.listIterator();
                            while (true) {
                                l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                if (l3yuamda62.hasNext()) {
                                    Object next = l3yuamda62.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next).f6rOkeW, str)) {
                                        obj2 = next;
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            wrznDVW wrzndvw = (wrznDVW) obj2;
                            if (wrzndvw != null) {
                                hashSet.add(Long.valueOf(wrzndvw.pCMOplmOO));
                                hashSet.add(Long.valueOf(wrzndvw.ezDzCv6(j2)));
                            }
                        }
                        xKK5J xkk5j = biWD0.f6rOkeW.ETXmI;
                        xkk5j.getClass();
                        if (UhKhm3qDn.isEmpty()) {
                            nxY6Wnl = iSrlW8ZYG.ADIKda;
                        } else {
                            HashSet hashSet2 = new HashSet();
                            Iterator it = xkk5j.iterator();
                            while (((U10BZj5mp) it).hasNext()) {
                                Map map = (Map) ((U10BZj5mp) it).next();
                                Iterator it2 = UhKhm3qDn.iterator();
                                while (it2.hasNext()) {
                                    List list = (List) map.get((String) it2.next());
                                    if (list != null) {
                                        Iterator it3 = list.iterator();
                                        while (it3.hasNext()) {
                                            hashSet2.add(Long.valueOf(((AXn6vn2N) it3.next()).AAWjF6fH));
                                        }
                                    }
                                }
                            }
                            for (String str2 : UhKhm3qDn) {
                                str2.getClass();
                                ListIterator listIterator3 = ku1ncc8j3.listIterator();
                                while (true) {
                                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                    if (l3yuamda63.hasNext()) {
                                        obj = l3yuamda63.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str2)) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                wrznDVW wrzndvw2 = (wrznDVW) obj;
                                List rGxYDgGQl = (wrzndvw2 == null || (bR5hKZl9 = wrzndvw2.ul9uLJUM) == null) ? null : EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                                if (rGxYDgGQl != null) {
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it4 = rGxYDgGQl.iterator();
                                    while (it4.hasNext()) {
                                        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) it4.next();
                                        Da39ps f6rOkeW = ixQaRVkBD.f6rOkeW();
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator<E> it5 = f6rOkeW.iterator();
                                        while (it5.hasNext()) {
                                            List UgSSdblux = xsf5ve8ae.UgSSdblux((ixQaRVkBD) it5.next());
                                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
                                            Iterator it6 = UgSSdblux.iterator();
                                            while (it6.hasNext()) {
                                                arrayList3.add(Long.valueOf(((AXn6vn2N) it6.next()).AAWjF6fH));
                                                ku1ncc8j3 = ku1ncc8j3;
                                                it4 = it4;
                                            }
                                            kD6XDyk.rinpGNjq6(arrayList3, arrayList2);
                                        }
                                        kD6XDyk.rinpGNjq6(arrayList2, arrayList);
                                    }
                                    ku1ncc8j = ku1ncc8j3;
                                    hashSet2.addAll(BVWVeKmIb.veVFw0SX(BVWVeKmIb.kpJ6UDC(arrayList)));
                                } else {
                                    ku1ncc8j = ku1ncc8j3;
                                }
                                ku1ncc8j3 = ku1ncc8j;
                                j = 0;
                            }
                            nxY6Wnl = EffectDef_wUzRf.nxY6Wnl(hashSet2, j);
                        }
                        hashSet.addAll(nxY6Wnl);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it7 = hashSet.iterator();
                        while (it7.hasNext()) {
                            Object next2 = it7.next();
                            long longValue = ((Number) next2).longValue();
                            if (0 <= longValue && longValue <= j2) {
                                arrayList4.add(next2);
                            }
                        }
                        if (UhKhm3qDn.isEmpty()) {
                            return BVWVeKmIb.kpJ6UDC(arrayList4);
                        }
                        int intValue = ((Number) nvu1i76t.whjgU.getValue()).intValue();
                        if (intValue < 1) {
                            intValue = 1;
                        }
                        long j3 = 500 / intValue;
                        if (j3 < 1) {
                            j3 = 1;
                        }
                        return EffectDef_wUzRf.nxY6Wnl(arrayList4, j3);
                    }
                    hashSet.add(Long.valueOf(((xG1gGP) l3yuamda6.next()).f6rOkeW));
                }
                break;
            default:
                return EffectDef_p54LN8d.nRQYckxJL(this.AAWjF6fH, (Map) de0c1i.getValue(), nvu1i76t.HFMOOd6dn(), this.ETXmI, (jAL4kp1Rj) obj5, (HZG6iE9) obj4, (HZG6iE9) obj3);
        }
    }

    public /* synthetic */ d1MN1(DataModel_ku1nCC8J ku1ncc8j, NVU1I76T nvu1i76t, long j, jAL4kp1Rj jal4kp1rj, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, de0C1i de0c1i) {
        this.AAWjF6fH = ku1ncc8j;
        this.QVd7WzeM = nvu1i76t;
        this.ETXmI = j;
        this.yzolvGg = jal4kp1rj;
        this.LyrUgTu = hZG6iE9;
        this.wZgCypW = hZG6iE92;
        this.K9OlLG = de0c1i;
    }
}
