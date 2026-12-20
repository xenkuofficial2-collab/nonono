package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Timeline_OFsoWC1J7 extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt = 1;
    public final /* synthetic */ long qLct9R1Ik;
    public final /* synthetic */ Object rGxYDgGQl;
    public final /* synthetic */ List rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_OFsoWC1J7(DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, long j) {
        super(1, EffectDef_VVuLd.class, "retimeLaneKeyframes", "EditorScreenContent$retimeLaneKeyframes(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/angkin/keyflow/engine/KeyframeStore;JLjava/util/List;)Z", 0);
        this.rj2oTU = ku1ncc8j;
        this.rGxYDgGQl = biWD0;
        this.qLct9R1Ik = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0262, code lost:
    
        r8 = false;
     */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        BR5hKZl9 bR5hKZl9;
        Object obj2;
        Timeline_xsf5Ve8AE ADIKda;
        List UgSSdblux;
        List list;
        boolean Ads_z;
        int i = this.VqSO4Lt;
        Object obj3 = this.rGxYDgGQl;
        List list2 = this.rj2oTU;
        switch (i) {
            case 0:
                List<DataModel_yluye> list3 = (List) obj;
                list3.getClass();
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) list2;
                BiWD0 biWD0 = (BiWD0) obj3;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list3) {
                    if (EffectDef_kpF3wsvz.efpUr(((xb1SeqG) ((DataModel_yluye) obj4).ADIKda).whjgU, "time:remap")) {
                        arrayList.add(obj4);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj5 = arrayList.get(i2);
                    i2++;
                    String str = ((xb1SeqG) ((DataModel_yluye) obj5).ADIKda).f6rOkeW;
                    Object obj6 = linkedHashMap.get(str);
                    if (obj6 == null) {
                        obj6 = lwH0w.rj2oTU(str, linkedHashMap);
                    }
                    ((List) obj6).add(obj5);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    String str2 = (String) entry.getKey();
                    List list4 = (List) entry.getValue();
                    List ADIKda2 = biWD0.ADIKda(str2, "time:remap");
                    if (list4 == null || !list4.isEmpty()) {
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            xb1SeqG xb1seqg = (xb1SeqG) ((DataModel_yluye) it.next()).ADIKda;
                            AXn6vn2N aXn6vn2N = (AXn6vn2N) BVWVeKmIb.Jtx7w0m(ADIKda2);
                            if (aXn6vn2N != null) {
                                list = ADIKda2;
                                if (xb1seqg.ezDzCv6 == aXn6vn2N.AAWjF6fH) {
                                    Ads_z = true;
                                    linkedHashMap2.put(key, Boolean.valueOf(Ads_z));
                                }
                            } else {
                                list = ADIKda2;
                            }
                            AXn6vn2N aXn6vn2N2 = (AXn6vn2N) BVWVeKmIb.NrZbcH(list);
                            if (aXn6vn2N2 == null || xb1seqg.ezDzCv6 != aXn6vn2N2.AAWjF6fH) {
                                ADIKda2 = list;
                            } else {
                                Ads_z = true;
                                linkedHashMap2.put(key, Boolean.valueOf(Ads_z));
                            }
                        }
                    }
                    Ads_z = false;
                    linkedHashMap2.put(key, Boolean.valueOf(Ads_z));
                }
                if (!list3.isEmpty()) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    for (DataModel_yluye yluyeVar : list3) {
                        xb1SeqG xb1seqg2 = (xb1SeqG) yluyeVar.ADIKda;
                        long longValue = ((Number) yluyeVar.AAWjF6fH).longValue();
                        String str3 = xb1seqg2.whjgU;
                        long j = xb1seqg2.ezDzCv6;
                        String str4 = xb1seqg2.f6rOkeW;
                        DataModel_yluye DeqBrqJkz = DepthMeshTextureRenderer.DeqBrqJkz(str3);
                        if (DeqBrqJkz != null) {
                            DataModel_ghIqyIBc ghiqyibc = new DataModel_ghIqyIBc(str4, (String) DeqBrqJkz.AAWjF6fH, (ixQaRVkBD) DeqBrqJkz.ADIKda);
                            Object obj7 = linkedHashMap4.get(ghiqyibc);
                            if (obj7 == null) {
                                obj7 = new HashMap();
                                linkedHashMap4.put(ghiqyibc, obj7);
                            }
                            ((Map) obj7).put(Long.valueOf(j), Long.valueOf(longValue));
                        } else {
                            String str5 = xb1seqg2.whjgU;
                            str5.getClass();
                            hdYbi.QVd7WzeM.getClass();
                            List rj2oTU = Model3D_ts1.rj2oTU(str5);
                            if (rj2oTU == null) {
                                rj2oTU = Timeline_xc1.LjzdkTaiR(str5);
                            }
                            Iterator it2 = rj2oTU.iterator();
                            while (it2.hasNext()) {
                                DataModel_yluye yluyeVar2 = new DataModel_yluye(str4, (String) it2.next());
                                Object obj8 = linkedHashMap3.get(yluyeVar2);
                                if (obj8 == null) {
                                    obj8 = new HashMap();
                                    linkedHashMap3.put(yluyeVar2, obj8);
                                }
                                ((Map) obj8).put(Long.valueOf(j), Long.valueOf(longValue));
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap3.size()));
                    Iterator it3 = linkedHashMap3.entrySet().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it3.next();
                            Object key2 = entry2.getKey();
                            DataModel_yluye yluyeVar3 = (DataModel_yluye) entry2.getKey();
                            List rDKpR1 = Timeline_xc1.rDKpR1(biWD0.ADIKda((String) yluyeVar3.ADIKda, (String) yluyeVar3.AAWjF6fH), (Map) entry2.getValue());
                            if (rDKpR1 == null) {
                                break;
                            } else {
                                linkedHashMap5.put(key2, rDKpR1);
                            }
                        } else {
                            HashMap hashMap = new HashMap();
                            for (Map.Entry entry3 : linkedHashMap4.entrySet()) {
                                DataModel_ghIqyIBc ghiqyibc2 = (DataModel_ghIqyIBc) entry3.getKey();
                                Map map = (Map) entry3.getValue();
                                ListIterator listIterator = ku1ncc8j.listIterator();
                                while (true) {
                                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                                    if (l3yuamda6.hasNext()) {
                                        obj2 = l3yuamda6.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, ghiqyibc2.ADIKda)) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                wrznDVW wrzndvw = (wrznDVW) obj2;
                                if (wrzndvw != null && (ADIKda = Timeline_xc1.ADIKda(wrzndvw, (String) ghiqyibc2.AAWjF6fH)) != null && (UgSSdblux = ADIKda.UgSSdblux((ixQaRVkBD) ghiqyibc2.QVd7WzeM)) != null) {
                                    List rDKpR12 = Timeline_xc1.rDKpR1(UgSSdblux, map);
                                    if (rDKpR12 == null) {
                                        break;
                                    } else {
                                        hashMap.put(ghiqyibc2, rDKpR12);
                                    }
                                }
                            }
                            for (Map.Entry entry4 : linkedHashMap5.entrySet()) {
                                DataModel_yluye yluyeVar4 = (DataModel_yluye) entry4.getKey();
                                List list5 = (List) entry4.getValue();
                                Object obj9 = yluyeVar4.ADIKda;
                                String str6 = (String) yluyeVar4.AAWjF6fH;
                                if (!EffectDef_kpF3wsvz.efpUr(list5, biWD0.ADIKda((String) obj9, str6))) {
                                    biWD0.UgSSdblux((String) yluyeVar4.ADIKda, str6, list5);
                                }
                            }
                            for (Map.Entry entry5 : hashMap.entrySet()) {
                                DataModel_ghIqyIBc ghiqyibc3 = (DataModel_ghIqyIBc) entry5.getKey();
                                List list6 = (List) entry5.getValue();
                                String str7 = (String) ghiqyibc3.ADIKda;
                                String str8 = (String) ghiqyibc3.AAWjF6fH;
                                ListIterator listIterator2 = ku1ncc8j.listIterator();
                                int i3 = 0;
                                while (true) {
                                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                    if (!l3yuamda62.hasNext()) {
                                        i3 = -1;
                                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str7)) {
                                        i3++;
                                    }
                                }
                                wrznDVW wrzndvw2 = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i3);
                                if (wrzndvw2 != null && (bR5hKZl9 = wrzndvw2.ul9uLJUM) != null) {
                                    List<Timeline_xsf5Ve8AE> rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                                    List list7 = iSrlW8ZYG.ADIKda;
                                    if (rGxYDgGQl == null) {
                                        rGxYDgGQl = list7;
                                    }
                                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rGxYDgGQl, 10));
                                    for (Timeline_xsf5Ve8AE xsf5ve8ae : rGxYDgGQl) {
                                        if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae.f6rOkeW, str8)) {
                                            xsf5ve8ae = xsf5ve8ae.AAWjF6fH((ixQaRVkBD) ghiqyibc3.QVd7WzeM, list6);
                                        }
                                        arrayList2.add(xsf5ve8ae);
                                    }
                                    List rGxYDgGQl2 = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9);
                                    if (rGxYDgGQl2 != null) {
                                        list7 = rGxYDgGQl2;
                                    }
                                    if (!arrayList2.equals(list7)) {
                                        ku1ncc8j.set(i3, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i3), null, null, null, EffectDef_kg2B870dM.udFZ2CUi(bR5hKZl9, arrayList2), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                                    }
                                }
                            }
                        }
                    }
                }
                for (Map.Entry entry6 : linkedHashMap2.entrySet()) {
                    Timeline_G5BExk.IeSHm(ku1ncc8j, biWD0, this.qLct9R1Ik, (String) entry6.getKey(), ((Boolean) entry6.getValue()).booleanValue());
                }
                boolean z2 = true;
                return Boolean.valueOf(z2);
            default:
                long longValue2 = ((Number) obj).longValue();
                return Float.valueOf(DepthMeshTextureRenderer.lfEweIeJ(list2, longValue2, Timeline_an1.DeqBrqJkz((HsZSY) obj3, this.qLct9R1Ik, longValue2)));
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_OFsoWC1J7(List list, HsZSY hsZSY, long j) {
        super(1, EffectDef_VVuLd.class, "keyed", "rawMs$keyed(Ljava/util/List;Lcom/angkin/keyflow/model3d/ModelAnimationSettings;JJ)F", 0);
        this.rj2oTU = list;
        this.rGxYDgGQl = hsZSY;
        this.qLct9R1Ik = j;
    }
}
