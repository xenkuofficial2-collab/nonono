package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class ksW7aw {
    public int ezDzCv6;
    public sGIX2ZGR2 f6rOkeW;
    public final HashMap whjgU = new HashMap();
    public long ul9uLJUM = 4;
    public final ArrayList l844Z = new ArrayList(4);

    public final void f6rOkeW(Q33UId q33UId) {
        float[] fArr = q33UId.whjgU;
        long j = q33UId.f6rOkeW;
        if (j % this.ul9uLJUM == 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.whjgU;
            if (hashMap.containsKey(valueOf)) {
                return;
            }
            int length = fArr.length * 2;
            while (this.ezDzCv6 + length > 2097152 && hashMap.size() > 1) {
                this.ul9uLJUM *= 2;
                Set keySet = hashMap.keySet();
                keySet.getClass();
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    l.getClass();
                    if (l.longValue() % this.ul9uLJUM != 0) {
                        it.remove();
                    }
                }
                Collection values = hashMap.values();
                values.getClass();
                Iterator it2 = values.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    i += ((Q33UId) it2.next()).whjgU.length * 2;
                }
                this.ezDzCv6 = i;
                if (q33UId.f6rOkeW % this.ul9uLJUM != 0) {
                    return;
                }
            }
            if (this.ezDzCv6 + length > 2097152) {
                return;
            }
            Long valueOf2 = Long.valueOf(q33UId.f6rOkeW);
            long j2 = q33UId.f6rOkeW;
            float[] copyOf = Arrays.copyOf(fArr, fArr.length);
            float[] fArr2 = q33UId.ezDzCv6;
            hashMap.put(valueOf2, new Q33UId(j2, copyOf, Arrays.copyOf(fArr2, fArr2.length)));
            this.ezDzCv6 += length;
        }
    }
}
