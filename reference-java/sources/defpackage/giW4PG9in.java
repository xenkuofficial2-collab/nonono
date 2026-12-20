package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class giW4PG9in implements OeH2scV0n {
    public final /* synthetic */ DataModel_ku1nCC8J AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ giW4PG9in(DataModel_ku1nCC8J ku1ncc8j, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ku1ncc8j;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x015a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb A[SYNTHETIC] */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        DataModel_yluye yluyeVar;
        DataModel_yluye yluyeVar2;
        int i = this.ADIKda;
        DataModel_ku1nCC8J ku1ncc8j = this.AAWjF6fH;
        switch (i) {
            case 0:
                return BVWVeKmIb.veVFw0SX(ku1ncc8j);
            case 1:
                return ku1ncc8j;
            case 2:
                ku1ncc8j.getClass();
                return ModelVideoImportPipeline.w1oFEcp8(ku1ncc8j).ezDzCv6;
            case 3:
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ku1ncc8j, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                Iterator it = ku1ncc8j.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    linkedHashMap.put(((wrznDVW) next).f6rOkeW, next);
                }
                return linkedHashMap;
            case 4:
                return BVWVeKmIb.veVFw0SX(ku1ncc8j);
            case 5:
                ku1ncc8j.getClass();
                return ModelVideoImportPipeline.w1oFEcp8(ku1ncc8j).ezDzCv6;
            case 6:
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        return P70L5.M2b6zB(arrayList);
                    }
                    wrznDVW wrzndvw = (wrznDVW) l3yuamda6.next();
                    List<Timeline_xsf5Ve8AE> rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(wrzndvw.ul9uLJUM);
                    if (rGxYDgGQl != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Timeline_xsf5Ve8AE xsf5ve8ae : rGxYDgGQl) {
                            Da39ps f6rOkeW = ixQaRVkBD.f6rOkeW();
                            ArrayList arrayList3 = new ArrayList();
                            Iterator<E> it2 = f6rOkeW.iterator();
                            while (it2.hasNext()) {
                                kD6XDyk.rinpGNjq6(xsf5ve8ae.UgSSdblux((ixQaRVkBD) it2.next()), arrayList3);
                            }
                            kD6XDyk.rinpGNjq6(arrayList3, arrayList2);
                        }
                        if (!arrayList2.isEmpty()) {
                            yluyeVar = new DataModel_yluye(wrzndvw.f6rOkeW, BVWVeKmIb.pKfbhz1(arrayList2, new hmdnWs(0)));
                            if (yluyeVar == null) {
                                arrayList.add(yluyeVar);
                            }
                        }
                    }
                    yluyeVar = null;
                    if (yluyeVar == null) {
                    }
                }
            default:
                ArrayList arrayList4 = new ArrayList();
                ListIterator listIterator2 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (!l3yuamda62.hasNext()) {
                        return P70L5.M2b6zB(arrayList4);
                    }
                    wrznDVW wrzndvw2 = (wrznDVW) l3yuamda62.next();
                    List rGxYDgGQl2 = EffectDef_kg2B870dM.rGxYDgGQl(wrzndvw2.ul9uLJUM);
                    if (rGxYDgGQl2 == null) {
                        yluyeVar2 = null;
                    } else {
                        ArrayList arrayList5 = new ArrayList();
                        int i2 = 0;
                        for (Object obj : rGxYDgGQl2) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) obj;
                            for (ixQaRVkBD ixqarvkbd : ixQaRVkBD.f6rOkeW()) {
                                List UgSSdblux = xsf5ve8ae2.UgSSdblux(ixqarvkbd);
                                if (!UgSSdblux.isEmpty()) {
                                    String str = xsf5ve8ae2.f6rOkeW;
                                    String K9OlLG = H6OWkXZ5h.K9OlLG(ixqarvkbd.ezDzCv6(), " ", i3);
                                    String str2 = xsf5ve8ae2.f6rOkeW;
                                    str2.getClass();
                                    String ETXmI = v9PYFr2V.ETXmI(ixqarvkbd.ul9uLJUM(), "@", str2);
                                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
                                    Iterator it3 = UgSSdblux.iterator();
                                    while (it3.hasNext()) {
                                        arrayList6.add(Long.valueOf(((AXn6vn2N) it3.next()).AAWjF6fH));
                                    }
                                    arrayList5.add(new UZ4YvC7S4(str, ixqarvkbd, K9OlLG, ETXmI, BVWVeKmIb.kpJ6UDC(arrayList6)));
                                }
                            }
                            i2 = i3;
                        }
                        yluyeVar2 = arrayList5.isEmpty() ? null : new DataModel_yluye(wrzndvw2.f6rOkeW, arrayList5);
                    }
                    if (yluyeVar2 != null) {
                        arrayList4.add(yluyeVar2);
                    }
                }
        }
    }
}
