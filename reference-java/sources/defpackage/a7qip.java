package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class a7qip implements L8xKr52 {
    public static final DSOzra ezDzCv6;
    public static final a7qip f6rOkeW = new a7qip();
    public static final DSOzra whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        whjgU = new DSOzra("currentCacheSizeBytes", Collections.unmodifiableMap(new HashMap(hashMap)));
        Analytics_LANlYUB lANlYUB2 = new Analytics_LANlYUB(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(O1etbvy.class, lANlYUB2);
        ezDzCv6 = new DSOzra("maxCacheSizeBytes", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // defpackage.yEYTkR
    public final void f6rOkeW(Object obj, Object obj2) {
        ailclD ailcld = (ailclD) obj;
        QxAZNNuy qxAZNNuy = (QxAZNNuy) obj2;
        qxAZNNuy.HFMOOd6dn(whjgU, ailcld.f6rOkeW);
        qxAZNNuy.HFMOOd6dn(ezDzCv6, ailcld.whjgU);
    }
}
