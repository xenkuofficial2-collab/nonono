package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class mRYsLmT {
    public final Timeline_DK9QFO ezDzCv6;
    public final psoBTDn f6rOkeW;
    public final hykPaUvU whjgU;

    public mRYsLmT(psoBTDn psobtdn, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo) {
        psobtdn.getClass();
        hykpauvu.getClass();
        this.f6rOkeW = psobtdn;
        this.whjgU = hykpauvu;
        this.ezDzCv6 = dk9qfo;
    }

    public final Map f6rOkeW(String str, Collection collection, long j) {
        psoBTDn psobtdn;
        str.getClass();
        if (collection.isEmpty()) {
            return LQieKsISC.ADIKda;
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(collection);
        ArrayList arrayList = new ArrayList();
        Iterator it = veVFw0SX.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            psobtdn = this.f6rOkeW;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            if (!EffectDef_kpF3wsvz.efpUr(str2, str) && psobtdn.UgSSdblux(str2) != null) {
                arrayList.add(next);
            }
        }
        if (psobtdn.UgSSdblux(str) == null || arrayList.isEmpty()) {
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(veVFw0SX, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv >= 16 ? ABtCvv : 16);
            for (Object obj : veVFw0SX) {
                linkedHashMap.put(obj, null);
            }
            return linkedHashMap;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str3 = str; str3 != null && linkedHashSet.add(str3); str3 = psobtdn.HFMOOd6dn(str3)) {
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            for (String str4 = (String) obj2; str4 != null && linkedHashSet.add(str4); str4 = psobtdn.HFMOOd6dn(str4)) {
            }
        }
        HashMap ETXmI = this.f6rOkeW.ETXmI(this.whjgU, j, this.ezDzCv6, BVWVeKmIb.ChGta(linkedHashSet));
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(veVFw0SX, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2 >= 16 ? ABtCvv2 : 16);
        for (Object obj3 : veVFw0SX) {
            linkedHashMap2.put(obj3, AudioDecodeAAC_Merged.vnhhF08tq(psobtdn, ETXmI, str, (String) obj3));
        }
        return linkedHashMap2;
    }
}
