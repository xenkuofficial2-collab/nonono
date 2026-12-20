package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class m15lEu2c1 {
    public final HashMap ezDzCv6;
    public final HashMap f6rOkeW;
    public final ArrayList ul9uLJUM;
    public final LinkedHashMap whjgU;

    public m15lEu2c1(HashMap hashMap, Map map, psoBTDn psobtdn, LinkedHashMap linkedHashMap, HashMap hashMap2) {
        map.getClass();
        psobtdn.getClass();
        this.f6rOkeW = hashMap;
        this.whjgU = linkedHashMap;
        this.ezDzCv6 = hashMap2;
        Da39ps ezDzCv6 = PiPCnBQ.ezDzCv6();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(ezDzCv6, 10));
        Iterator<E> it = ezDzCv6.iterator();
        while (it.hasNext()) {
            arrayList.add(new NJmgZU2sJ(this, ((PiPCnBQ) it.next()).ordinal()));
        }
        this.ul9uLJUM = arrayList;
    }

    public final Map f6rOkeW(PiPCnBQ piPCnBQ) {
        piPCnBQ.getClass();
        return (Map) this.ul9uLJUM.get(piPCnBQ.ordinal());
    }
}
