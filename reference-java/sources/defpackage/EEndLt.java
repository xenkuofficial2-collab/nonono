package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class EEndLt extends TMPE42aQ7 {
    public final Map whjgU;

    public EEndLt(EffectDef_merbN6e merbn6e) {
        nWkrPF nwkrpf = nWkrPF.vnhhF08tq;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l844Z(linkedHashMap, nwkrpf);
        l844Z(linkedHashMap, merbn6e);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((N1Z5V) entry.getKey()).ezDzCv6) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.whjgU = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void l844Z(LinkedHashMap linkedHashMap, EffectDef_merbN6e merbn6e) {
        for (int i = 0; i < merbn6e.VIhQS3(); i++) {
            N1Z5V JDp16 = merbn6e.JDp16(i);
            Object obj = linkedHashMap.get(JDp16);
            boolean Ads_z = JDp16.ezDzCv6;
            Class cls = JDp16.whjgU;
            if (Ads_z) {
                List list = (List) obj;
                if (list == null) {
                    list = new ArrayList();
                    linkedHashMap.put(JDp16, list);
                }
                list.add(cls.cast(merbn6e.j8bBm6Bc(i)));
            } else {
                linkedHashMap.put(JDp16, cls.cast(merbn6e.j8bBm6Bc(i)));
            }
        }
    }

    @Override // defpackage.TMPE42aQ7
    public final Set ezDzCv6() {
        return this.whjgU.keySet();
    }

    @Override // defpackage.TMPE42aQ7
    public final Object f6rOkeW(N1Z5V n1z5v) {
        if (n1z5v.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("key must be single valued");
            return null;
        }
        Object obj = this.whjgU.get(n1z5v);
        if (obj != null) {
            return obj;
        }
        return null;
    }

    @Override // defpackage.TMPE42aQ7
    public final void ul9uLJUM(PoseTrack_BwRocq bwRocq, pEvXpIS1 pevxpis1) {
        for (Map.Entry entry : this.whjgU.entrySet()) {
            N1Z5V n1z5v = (N1Z5V) entry.getKey();
            Object value = entry.getValue();
            if (n1z5v.ezDzCv6) {
                bwRocq.pCMOplmOO(n1z5v, ((List) value).iterator(), pevxpis1);
            } else {
                bwRocq.HFMOOd6dn(n1z5v, value, pevxpis1);
            }
        }
    }

    @Override // defpackage.TMPE42aQ7
    public final int whjgU() {
        return this.whjgU.size();
    }
}
