package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Hrtx1WMYh implements L8xKr52 {
    public static final DSOzra ezDzCv6;
    public static final Hrtx1WMYh f6rOkeW = new Hrtx1WMYh();
    public static final DSOzra l844Z;
    public static final DSOzra ul9uLJUM;
    public static final DSOzra whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        whjgU = new DSOzra("window", Collections.unmodifiableMap(new HashMap(hashMap)));
        Analytics_LANlYUB lANlYUB2 = new Analytics_LANlYUB(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(O1etbvy.class, lANlYUB2);
        ezDzCv6 = new DSOzra("logSourceMetrics", Collections.unmodifiableMap(new HashMap(hashMap2)));
        Analytics_LANlYUB lANlYUB3 = new Analytics_LANlYUB(3);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(O1etbvy.class, lANlYUB3);
        ul9uLJUM = new DSOzra("globalMetrics", Collections.unmodifiableMap(new HashMap(hashMap3)));
        Analytics_LANlYUB lANlYUB4 = new Analytics_LANlYUB(4);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(O1etbvy.class, lANlYUB4);
        l844Z = new DSOzra("appNamespace", Collections.unmodifiableMap(new HashMap(hashMap4)));
    }

    @Override // defpackage.yEYTkR
    public final void f6rOkeW(Object obj, Object obj2) {
        TinHsmT tinHsmT = (TinHsmT) obj;
        QxAZNNuy qxAZNNuy = (QxAZNNuy) obj2;
        qxAZNNuy.f6rOkeW(whjgU, tinHsmT.f6rOkeW);
        qxAZNNuy.f6rOkeW(ezDzCv6, tinHsmT.whjgU);
        qxAZNNuy.f6rOkeW(ul9uLJUM, tinHsmT.ezDzCv6);
        qxAZNNuy.f6rOkeW(l844Z, tinHsmT.ul9uLJUM);
    }
}
