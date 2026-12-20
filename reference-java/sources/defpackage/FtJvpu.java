package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class FtJvpu implements OeH2scV0n {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ FtJvpu(long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 3;
        this.AAWjF6fH = j;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = bcoboemnl2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        String str;
        Object obj;
        HyAptSK hyAptSK;
        Object obj2;
        int i = this.ADIKda;
        boolean Ads_z = true;
        int i2 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        long j = this.AAWjF6fH;
        Object obj3 = this.ETXmI;
        Object obj4 = this.QVd7WzeM;
        switch (i) {
            case 0:
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj3;
                ArrayList arrayList = ((NXTPZLloP) obj4).f6rOkeW;
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj5 = arrayList.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    FNAX0rFvI fNAX0rFvI = (FNAX0rFvI) obj5;
                    DzgBfVgY dzgBfVgY = fNAX0rFvI.ezDzCv6;
                    if (dzgBfVgY != null) {
                        dzgBfVgY.f6rOkeW(0, j);
                    } else {
                        zL6kD zl6kd = zL6kD.f6rOkeW;
                        YQP01l5q f6rOkeW = zL6kD.f6rOkeW(i3);
                        fNAX0rFvI.f6rOkeW.f6rOkeW(Math.round(f6rOkeW.f6rOkeW * 255.0f), j);
                        fNAX0rFvI.whjgU.f6rOkeW(Math.round(f6rOkeW.whjgU * 255.0f), j);
                    }
                    i3 = i5;
                }
                rdgezzxe.ADIKda(-1);
                return rHta768t;
            case 1:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj4;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(ku1ncc8j, 10));
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        return arrayList2;
                    }
                    wrznDVW wrzndvw = (wrznDVW) l3yuamda6.next();
                    String str2 = wrzndvw.f6rOkeW;
                    String str3 = wrzndvw.O6GpiiET;
                    String ul9uLJUM = pE6DD.ul9uLJUM(wrzndvw);
                    FLGa5 f6rOkeW2 = OtnpdvDRR.f6rOkeW(str3);
                    long LUtSgM = f6rOkeW2 != null ? f6rOkeW2.f6rOkeW : Timeline_G5BExk.LUtSgM(wrzndvw);
                    boolean z2 = OtnpdvDRR.f6rOkeW(str3) != null ? Ads_z : i2;
                    long j2 = wrzndvw.pCMOplmOO;
                    long ezDzCv6 = wrzndvw.ezDzCv6(j);
                    wGMl1V HFMOOd6dn = pE6DD.HFMOOd6dn(ku1ncc8j, wrzndvw, j, (String) bcoboemnl.getValue());
                    BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                    boolean z3 = bR5hKZl9 instanceof hXQHzPE1;
                    hXQHzPE1 hxqhzpe1 = z3 ? (hXQHzPE1) bR5hKZl9 : null;
                    String str4 = hxqhzpe1 != null ? hxqhzpe1.whjgU : null;
                    hXQHzPE1 hxqhzpe12 = z3 ? (hXQHzPE1) bR5hKZl9 : null;
                    long j3 = hxqhzpe12 != null ? hxqhzpe12.l844Z : 0L;
                    hXQHzPE1 hxqhzpe13 = z3 ? (hXQHzPE1) bR5hKZl9 : null;
                    long j4 = hxqhzpe13 != null ? hxqhzpe13.ezDzCv6 : 0L;
                    boolean Ads_z4 = bR5hKZl9 instanceof FLGIkr;
                    FLGIkr fLGIkr = Ads_z4 ? (FLGIkr) bR5hKZl9 : null;
                    String str5 = fLGIkr != null ? fLGIkr.whjgU : null;
                    FLGIkr fLGIkr2 = Ads_z4 ? (FLGIkr) bR5hKZl9 : null;
                    long j5 = fLGIkr2 != null ? fLGIkr2.UgSSdblux : 0L;
                    FLGIkr fLGIkr3 = Ads_z4 ? (FLGIkr) bR5hKZl9 : null;
                    long j6 = fLGIkr3 != null ? fLGIkr3.l844Z : 0L;
                    bDB2c bdb2c = bR5hKZl9 instanceof bDB2c ? (bDB2c) bR5hKZl9 : null;
                    arrayList2.add(new MnRVUi(str2, ul9uLJUM, LUtSgM, j2, ezDzCv6, str4, j3, j4, str5, j5, j6, (bdb2c == null || (str = bdb2c.whjgU) == null || FrFCZD.M2b6zB(str)) ? null : str, wrzndvw.ezDzCv6, wrzndvw.AAWjF6fH, HFMOOd6dn, EffectDef_s4NUsDJA4.ETXmI(wrzndvw), z2));
                    Ads_z = true;
                    i2 = 0;
                }
                break;
            case 2:
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj4;
                NVU1I76T nvu1i76t = (NVU1I76T) obj3;
                ListIterator listIterator2 = ku1ncc8j2.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        Object next = l3yuamda62.next();
                        if (Math.abs(((xG1gGP) next).f6rOkeW - nvu1i76t.HFMOOd6dn()) <= j) {
                            obj = next;
                        }
                    } else {
                        obj = null;
                    }
                }
                xG1gGP xg1ggp = (xG1gGP) obj;
                if (xg1ggp != null) {
                    ku1ncc8j2.remove(xg1ggp);
                } else {
                    ku1ncc8j2.add(new xG1gGP(nvu1i76t.HFMOOd6dn()));
                    if (ku1ncc8j2.size() > 1) {
                        ZX2rm3VDs.CaRhJh1(ku1ncc8j2, new Z7Ehm3(29));
                    }
                }
                return rHta768t;
            case 3:
                ((bcOBOeMNL) obj4).setValue(0L);
                ((bcOBOeMNL) obj3).setValue(Long.valueOf(j));
                return rHta768t;
            case 4:
                HyAptSK hyAptSK2 = (HyAptSK) obj4;
                List list = (List) obj3;
                List list2 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
                whjgU.getClass();
                List list3 = whjgU.ul9uLJUM;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj6 : list3) {
                    if (!EffectDef_kpF3wsvz.efpUr(((uPO8W) obj6).f6rOkeW, "stops")) {
                        arrayList3.add(obj6);
                    }
                }
                int size2 = arrayList3.size();
                while (i2 < size2) {
                    Object obj7 = arrayList3.get(i2);
                    i2++;
                    uPO8W upo8w = (uPO8W) obj7;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            Object key = ((DzgBfVgY) obj2).getKey();
                            String str6 = hyAptSK2.f6rOkeW;
                            String str7 = upo8w.f6rOkeW;
                            hyAptSK = hyAptSK2;
                            StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str6, str7, "fx:", str6, ":");
                            VqSO4Lt.append(str7);
                            if (!EffectDef_kpF3wsvz.efpUr(key, VqSO4Lt.toString())) {
                                hyAptSK2 = hyAptSK;
                            }
                        } else {
                            hyAptSK = hyAptSK2;
                            obj2 = null;
                        }
                    }
                    DzgBfVgY dzgBfVgY2 = (DzgBfVgY) obj2;
                    if (dzgBfVgY2 != null) {
                        dzgBfVgY2.f6rOkeW(Math.round(whjgU.UgSSdblux(upo8w) * upo8w.UgSSdblux), j);
                    }
                    hyAptSK2 = hyAptSK;
                }
                return rHta768t;
            default:
                Iterator it2 = ((Iterable) ((ArrayList) obj4).get(((Number) ((bcOBOeMNL) obj3).getValue()).intValue())).iterator();
                while (it2.hasNext()) {
                    ((DzgBfVgY) it2.next()).f6rOkeW(0, j);
                }
                return rHta768t;
        }
    }

    public /* synthetic */ FtJvpu(Object obj, long j, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = j;
        this.ETXmI = bcoboemnl;
    }

    public /* synthetic */ FtJvpu(Object obj, Object obj2, long j, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = j;
    }
}
