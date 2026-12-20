package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Timeline_DK9QFO {
    public final HashMap AAWjF6fH;
    public final gUgBW1mY ADIKda;
    public final UI_UCRH6ME ETXmI;
    public final vcdmTr HFMOOd6dn;
    public final gUgBW1mY QVd7WzeM;
    public final nmrKhv7X2 UgSSdblux;
    public final OeH2scV0n ezDzCv6;
    public final int f6rOkeW;
    public final OeH2scV0n l844Z;
    public final pv pCMOplmOO;
    public final dLG4I ul9uLJUM;
    public final HZG6iE9 whjgU;
    public final UI_UCRH6ME yzolvGg;
    public static final DataModel_eQlr9C LyrUgTu = new DataModel_eQlr9C("\\Ads_b(thisComp|thisLayer|comp|parent|transform|effect|pin|param|position|scale|anchorPoint|rotation|rotationX|rotationY|opacity|inPoint|outPoint|xPosition|yPosition|zPosition)\\Ads_b");
    public static final ConcurrentHashMap wZgCypW = new ConcurrentHashMap();
    public static final xTCUf4aI K9OlLG = new xTCUf4aI(new Ovbvbxug(3));

    public Timeline_DK9QFO(int i, HZG6iE9 hZG6iE9, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, ZEjVpLdAB zEjVpLdAB, int i2) {
        Graphics_e2XuJ e2xuj = new Graphics_e2XuJ(4, oeH2scV0n);
        nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) K9OlLG.getValue();
        vcdmTr u2vq1 = (i2 & 64) != 0 ? new u2VQ1(1) : zEjVpLdAB;
        nmrkhv7x2.getClass();
        this.f6rOkeW = i;
        this.whjgU = hZG6iE9;
        this.ezDzCv6 = oeH2scV0n;
        this.ul9uLJUM = e2xuj;
        this.l844Z = oeH2scV0n2;
        this.UgSSdblux = nmrkhv7x2;
        this.HFMOOd6dn = u2vq1;
        this.pCMOplmOO = new pv(512, 3);
        this.ADIKda = new gUgBW1mY(7);
        this.AAWjF6fH = new HashMap();
        this.QVd7WzeM = new gUgBW1mY(7);
        this.ETXmI = new UI_UCRH6ME(new Ovbvbxug(1));
        this.yzolvGg = new UI_UCRH6ME(new Ovbvbxug(2));
    }

    public static final ArrayList UgSSdblux(List list, trZQqfuuO trzqqfuuo, long j) {
        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(list);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
        Iterator it = udFZ2CUi.iterator();
        while (true) {
            if (!((vga4y9f) it).QVd7WzeM) {
                return arrayList;
            }
            arrayList.add(Double.valueOf(((Number) trzqqfuuo.invoke(Integer.valueOf(r1.nextInt()), Long.valueOf(j))).floatValue()));
        }
    }

    public static ArrayList ezDzCv6(hykPaUvU hykpauvu, String str, BeBZNROm beBZNROm, long j) {
        List<PiPCnBQ> list = beBZNROm.QVd7WzeM;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (PiPCnBQ piPCnBQ : list) {
            Set set = w2wWJv6Pl.f6rOkeW;
            hykPaUvU hykpauvu2 = hykpauvu;
            String str2 = str;
            long j2 = j;
            float tGbU5au = Timeline_t78RT.tGbU5au(hykpauvu2, str2, piPCnBQ, j2, null);
            arrayList.add(Double.valueOf(w2wWJv6Pl.f6rOkeW.contains(piPCnBQ) ? tGbU5au * 100.0d : tGbU5au));
            hykpauvu = hykpauvu2;
            str = str2;
            j = j2;
        }
        return arrayList;
    }

    public static ArrayList pCMOplmOO(hykPaUvU hykpauvu, String str, BeBZNROm beBZNROm) {
        ArrayList arrayList = new ArrayList();
        List<PiPCnBQ> list = beBZNROm.QVd7WzeM;
        ArrayList arrayList2 = new ArrayList();
        for (PiPCnBQ piPCnBQ : list) {
            hdYbi.QVd7WzeM.getClass();
            arrayList2.add(Model3D_ts1.yzolvGg(piPCnBQ));
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.addAll(hykpauvu.l844Z(str, (hdYbi) obj));
        }
        if (arrayList.size() > 1) {
            ZX2rm3VDs.CaRhJh1(arrayList, new hmdnWs(10));
        }
        return arrayList;
    }

    public final List HFMOOd6dn(hykPaUvU hykpauvu, String str, BeBZNROm beBZNROm, long j) {
        hykpauvu.getClass();
        str.getClass();
        String str2 = beBZNROm.ADIKda;
        z55NQeg z55nqeg = (z55NQeg) this.whjgU.invoke(str, str2);
        if (z55nqeg != null) {
            z55NQeg z55nqeg2 = z55nqeg.ezDzCv6() ? z55nqeg : null;
            if (z55nqeg2 != null) {
                return whjgU(hykpauvu, str, str2, z55nqeg2, j, ezDzCv6(hykpauvu, str, beBZNROm, j), pCMOplmOO(hykpauvu, str, beBZNROm), new M6ZM7EjC(this, hykpauvu, str, beBZNROm));
            }
        }
        return null;
    }

    public final boolean f6rOkeW(String str, String str2) {
        str.getClass();
        str2.getClass();
        z55NQeg z55nqeg = (z55NQeg) this.whjgU.invoke(str, str2);
        return z55nqeg != null && z55nqeg.ezDzCv6();
    }

    public final Float l844Z(hykPaUvU hykpauvu, String str, String str2, long j, dLG4I dlg4i) {
        Double d;
        hykpauvu.getClass();
        str.getClass();
        str2.getClass();
        z55NQeg z55nqeg = (z55NQeg) this.whjgU.invoke(str, str2);
        if (z55nqeg != null) {
            if (!z55nqeg.ezDzCv6()) {
                z55nqeg = null;
            }
            if (z55nqeg != null) {
                List whjgU = whjgU(hykpauvu, str, str2, z55nqeg, j, Timeline_xc1.LjzdkTaiR(Double.valueOf(((Number) dlg4i.invoke(Long.valueOf(j))).floatValue())), BVWVeKmIb.pKfbhz1(hykpauvu.UgSSdblux(str, str2), new hmdnWs(7)), new iQi7puyI(dlg4i, 6));
                if (whjgU != null && (d = (Double) BVWVeKmIb.Jtx7w0m(whjgU)) != null) {
                    return Float.valueOf((float) d.doubleValue());
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(String str, String str2, String str3, String str4, long j) {
        Rut7PPgZ rut7PPgZ;
        HashMap hashMap = this.AAWjF6fH;
        String ETXmI = v9PYFr2V.ETXmI(str, "/", str2);
        gUgBW1mY gugbw1my = this.QVd7WzeM;
        gugbw1my.DeqBrqJkz();
        try {
            Rut7PPgZ rut7PPgZ2 = (Rut7PPgZ) hashMap.get(ETXmI);
            if (str4 != null) {
                if (rut7PPgZ2 == null || !EffectDef_kpF3wsvz.efpUr(rut7PPgZ2.f6rOkeW, str3) || !EffectDef_kpF3wsvz.efpUr(rut7PPgZ2.whjgU, str4)) {
                    rut7PPgZ = new Rut7PPgZ(j, str3, str4);
                    if (rut7PPgZ != rut7PPgZ2) {
                        gugbw1my.A05T2PMh();
                        return;
                    }
                    if (rut7PPgZ == null) {
                        hashMap.remove(ETXmI);
                    } else {
                        hashMap.put(ETXmI, rut7PPgZ);
                    }
                    gugbw1my.A05T2PMh();
                    String str5 = rut7PPgZ != null ? rut7PPgZ.whjgU : null;
                    if (rut7PPgZ != null) {
                        j = rut7PPgZ.ezDzCv6;
                    }
                    this.HFMOOd6dn.l844Z(str, str2, str5, Long.valueOf(j));
                    return;
                }
                rut7PPgZ = rut7PPgZ2;
                if (rut7PPgZ != rut7PPgZ2) {
                }
            } else {
                if (rut7PPgZ2 == null) {
                    gugbw1my.A05T2PMh();
                    return;
                }
                if (!EffectDef_kpF3wsvz.efpUr(rut7PPgZ2.f6rOkeW, str3) || rut7PPgZ2.ezDzCv6 == j) {
                    rut7PPgZ = null;
                    if (rut7PPgZ != rut7PPgZ2) {
                    }
                }
                rut7PPgZ = rut7PPgZ2;
                if (rut7PPgZ != rut7PPgZ2) {
                }
            }
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    public final List whjgU(hykPaUvU hykpauvu, String str, String str2, z55NQeg z55nqeg, long j, List list, List list2, dLG4I dlg4i) {
        String str3 = z55nqeg.f6rOkeW;
        String ETXmI = v9PYFr2V.ETXmI(str, "/", str2);
        HashSet hashSet = (HashSet) ((ThreadLocal) this.ETXmI.AAWjF6fH).get();
        boolean contains = hashSet.contains(ETXmI);
        UI_UCRH6ME ucrh6me = this.yzolvGg;
        if (contains || hashSet.size() >= 12) {
            ((ThreadLocal) ucrh6me.AAWjF6fH).set(Boolean.TRUE);
            return null;
        }
        List list3 = (List) this.l844Z.f6rOkeW();
        ConcurrentHashMap concurrentHashMap = wZgCypW;
        Object obj = concurrentHashMap.get(str3);
        if (obj == null) {
            obj = Boolean.valueOf(LyrUgTu.f6rOkeW(str3));
            concurrentHashMap.put(str3, obj);
        }
        dHSLpd dhslpd = ((Boolean) obj).booleanValue() ? null : new dHSLpd(str, str2, j, z55nqeg.f6rOkeW, list, list2, list3);
        pv pvVar = this.pCMOplmOO;
        gUgBW1mY gugbw1my = this.ADIKda;
        if (dhslpd != null) {
            gugbw1my.DeqBrqJkz();
            try {
                List list4 = (List) pvVar.ul9uLJUM(dhslpd);
                if (list4 != null) {
                    ul9uLJUM(str, str2, z55nqeg.f6rOkeW, null, j);
                    return list4;
                }
            } finally {
            }
        }
        boolean isEmpty = hashSet.isEmpty();
        if (isEmpty) {
            ((ThreadLocal) ucrh6me.AAWjF6fH).set(Boolean.FALSE);
        }
        double d = j / 1000.0d;
        dHSLpd dhslpd2 = dhslpd;
        long j2 = (this.f6rOkeW * j) / 1000;
        int intValue = ((Number) this.ul9uLJUM.invoke(str)).intValue();
        str.getClass();
        str2.getClass();
        long hashCode = ((str.hashCode() * 31) + str2.hashCode()) - 7046029254386353131L;
        long j3 = (hashCode ^ (hashCode >>> 30)) * (-4658895280553007687L);
        long j4 = (j3 ^ (j3 >>> 27)) * (-7723592293110705685L);
        long j5 = j4 ^ (j4 >>> 31);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
            arrayList.add(Long.valueOf(((AXn6vn2N) it.next()).AAWjF6fH));
        }
        List ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList));
        S0HUl s0HUl = (S0HUl) this.ezDzCv6.f6rOkeW();
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5();
        hykpauvu.getClass();
        rzxh6a5.AAWjF6fH = this;
        rzxh6a5.ADIKda = hykpauvu;
        mahuQU2fQ mahuqu2fq = new mahuQU2fQ(list, d, j, j2, intValue, j5, str2, this.f6rOkeW, ChGta, dlg4i, list3, s0HUl, str, rzxh6a5, null, 16384);
        hashSet.add(ETXmI);
        try {
            o3CWQvii UgSSdblux = this.UgSSdblux.UgSSdblux(str3, mahuqu2fq);
            hashSet.remove(ETXmI);
            if (!(UgSSdblux instanceof u6EvGvD)) {
                if (UgSSdblux instanceof DmxohrdXO) {
                    ul9uLJUM(str, str2, z55nqeg.f6rOkeW, ((DmxohrdXO) UgSSdblux).f6rOkeW, j);
                    return null;
                }
                Analytics_hLre3N.ADIKda();
                return null;
            }
            ul9uLJUM(str, str2, z55nqeg.f6rOkeW, isEmpty && ((Boolean) ((ThreadLocal) ucrh6me.AAWjF6fH).get()).booleanValue() ? "circular reference — the property it points back at used its keyframed value" : null, j);
            if (dhslpd2 != null) {
                gugbw1my.DeqBrqJkz();
                try {
                    pvVar.UgSSdblux(dhslpd2, ((u6EvGvD) UgSSdblux).f6rOkeW);
                } finally {
                }
            }
            return ((u6EvGvD) UgSSdblux).f6rOkeW;
        } catch (Throwable th) {
            hashSet.remove(ETXmI);
            throw th;
        }
    }
}
