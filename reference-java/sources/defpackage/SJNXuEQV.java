package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SJNXuEQV implements L8xKr52 {
    public static final DSOzra ezDzCv6;
    public static final SJNXuEQV f6rOkeW = new SJNXuEQV();
    public static final DSOzra whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        whjgU = new DSOzra("logSource", Collections.unmodifiableMap(new HashMap(hashMap)));
        Analytics_LANlYUB lANlYUB2 = new Analytics_LANlYUB(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(O1etbvy.class, lANlYUB2);
        ezDzCv6 = new DSOzra("logEventDropped", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // defpackage.yEYTkR
    public final void f6rOkeW(Object obj, Object obj2) {
        sGbP7FpVy sgbp7fpvy = (sGbP7FpVy) obj;
        QxAZNNuy qxAZNNuy = (QxAZNNuy) obj2;
        qxAZNNuy.f6rOkeW(whjgU, sgbp7fpvy.f6rOkeW);
        qxAZNNuy.f6rOkeW(ezDzCv6, sgbp7fpvy.whjgU);
    }
}
