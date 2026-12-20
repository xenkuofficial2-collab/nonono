package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class TDnsw9b implements L8xKr52 {
    public static final DSOzra ezDzCv6;
    public static final TDnsw9b f6rOkeW = new TDnsw9b();
    public static final DSOzra whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        whjgU = new DSOzra("startMs", Collections.unmodifiableMap(new HashMap(hashMap)));
        Analytics_LANlYUB lANlYUB2 = new Analytics_LANlYUB(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(O1etbvy.class, lANlYUB2);
        ezDzCv6 = new DSOzra("endMs", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // defpackage.yEYTkR
    public final void f6rOkeW(Object obj, Object obj2) {
        lP2rfLuF lp2rfluf = (lP2rfLuF) obj;
        QxAZNNuy qxAZNNuy = (QxAZNNuy) obj2;
        qxAZNNuy.HFMOOd6dn(whjgU, lp2rfluf.f6rOkeW);
        qxAZNNuy.HFMOOd6dn(ezDzCv6, lp2rfluf.whjgU);
    }
}
