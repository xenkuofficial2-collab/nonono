package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class BiWD0 {
    public final jAL4kp1Rj f6rOkeW;

    public BiWD0(Map map) {
        map.getClass();
        this.f6rOkeW = new jAL4kp1Rj();
        OymPr oymPr = hdYbi.wG8XtF;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        while (bkdhlj.hasNext()) {
            whjgU(((hdYbi) bkdhlj.next()).ADIKda);
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            whjgU(str).putAll((Map) entry.getValue());
        }
    }

    public final List ADIKda(String str, String str2) {
        List list;
        str.getClass();
        str2.getClass();
        jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) this.f6rOkeW.get(str2);
        return (jal4kp1rj == null || (list = (List) jal4kp1rj.get(str)) == null) ? iSrlW8ZYG.ADIKda : list;
    }

    public final HashMap HFMOOd6dn() {
        HashMap hashMap = new HashMap();
        Iterator it = ((xKK5J) this.f6rOkeW.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) entry.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = ((xKK5J) jal4kp1rj.entrySet()).iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                if (!((List) entry2.getValue()).isEmpty()) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                hashMap.put(str, linkedHashMap);
            }
        }
        return hashMap;
    }

    public final void UgSSdblux(String str, String str2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        whjgU(str2).put(str, list);
    }

    public final void ezDzCv6(String str) {
        str.getClass();
        Iterator it = this.f6rOkeW.ETXmI.iterator();
        while (((U10BZj5mp) it).hasNext()) {
            ((jAL4kp1Rj) ((U10BZj5mp) it).next()).put(str, iSrlW8ZYG.ADIKda);
        }
    }

    public final jAL4kp1Rj f6rOkeW(hdYbi hdybi) {
        hdybi.getClass();
        return whjgU(hdybi.ADIKda);
    }

    public final void l844Z(String str, hdYbi hdybi, List list) {
        str.getClass();
        hdybi.getClass();
        UgSSdblux(str, hdybi.ADIKda, list);
    }

    public final List pCMOplmOO(String str, hdYbi hdybi) {
        str.getClass();
        hdybi.getClass();
        return ADIKda(str, hdybi.ADIKda);
    }

    public final void ul9uLJUM(long j, long j2, String str, String str2) {
        str.getClass();
        for (jAL4kp1Rj jal4kp1rj : str2 != null ? Timeline_xc1.LjzdkTaiR(whjgU(str2)) : this.f6rOkeW.ETXmI) {
            List list = (List) jal4kp1rj.get(str);
            if (list != null) {
                jal4kp1rj.put(str, EffectDef_mkhcLAB.nRQYckxJL(j, j2, list));
            }
        }
    }

    public final jAL4kp1Rj whjgU(String str) {
        jAL4kp1Rj jal4kp1rj = this.f6rOkeW;
        Object obj = jal4kp1rj.get(str);
        if (obj == null) {
            obj = new jAL4kp1Rj();
            jal4kp1rj.put(str, obj);
        }
        return (jAL4kp1Rj) obj;
    }
}
