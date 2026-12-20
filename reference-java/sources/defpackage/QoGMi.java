package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class QoGMi {
    public final boolean ezDzCv6;
    public final List f6rOkeW;
    public final xTCUf4aI ul9uLJUM;
    public final LinkedHashMap whjgU;

    static {
        new QoGMi(iSrlW8ZYG.ADIKda);
    }

    public QoGMi(List list) {
        list.getClass();
        this.f6rOkeW = list;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        this.whjgU = linkedHashMap;
        List list2 = this.f6rOkeW;
        int i = 0;
        boolean Ads_z = true;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                FibivntCh fibivntCh = ((wrznDVW) it.next()).qLct9R1Ik;
                if (fibivntCh != null && !fibivntCh.whjgU()) {
                    Ads_z = false;
                    break;
                }
            }
        }
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = new xTCUf4aI(new ljFK2(this, i));
    }
}
