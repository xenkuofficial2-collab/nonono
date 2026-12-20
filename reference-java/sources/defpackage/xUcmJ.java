package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class xUcmJ {
    public final HashMap f6rOkeW = new HashMap();
    public long whjgU = 8;
    public final ArrayList ezDzCv6 = new ArrayList(4);

    public final void f6rOkeW(KezeJwhXs kezeJwhXs) {
        long j = kezeJwhXs.f6rOkeW;
        if (j % this.whjgU == 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.f6rOkeW;
            if (hashMap.containsKey(valueOf)) {
                return;
            }
            if (hashMap.size() >= 4096) {
                this.whjgU *= 2;
                Set keySet = hashMap.keySet();
                keySet.getClass();
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    l.getClass();
                    if (l.longValue() % this.whjgU != 0) {
                        it.remove();
                    }
                }
                if (kezeJwhXs.f6rOkeW % this.whjgU != 0) {
                    return;
                }
            }
            hashMap.put(Long.valueOf(kezeJwhXs.f6rOkeW), new KezeJwhXs(kezeJwhXs.f6rOkeW, kezeJwhXs.whjgU, kezeJwhXs.ezDzCv6, kezeJwhXs.ul9uLJUM, kezeJwhXs.l844Z, kezeJwhXs.UgSSdblux));
        }
    }
}
