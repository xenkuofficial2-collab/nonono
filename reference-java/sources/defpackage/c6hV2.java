package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class c6hV2 implements L8xKr52 {
    public static final DSOzra ezDzCv6;
    public static final c6hV2 f6rOkeW = new c6hV2();
    public static final DSOzra whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        whjgU = new DSOzra("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(hashMap)));
        Analytics_LANlYUB lANlYUB2 = new Analytics_LANlYUB(3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(O1etbvy.class, lANlYUB2);
        ezDzCv6 = new DSOzra("reason", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // defpackage.yEYTkR
    public final void f6rOkeW(Object obj, Object obj2) {
        InUyqu inUyqu = (InUyqu) obj;
        QxAZNNuy qxAZNNuy = (QxAZNNuy) obj2;
        qxAZNNuy.HFMOOd6dn(whjgU, inUyqu.f6rOkeW);
        qxAZNNuy.f6rOkeW(ezDzCv6, inUyqu.whjgU);
    }
}
