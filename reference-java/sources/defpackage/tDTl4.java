package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class tDTl4 implements L8xKr52 {
    public static final tDTl4 f6rOkeW = new tDTl4();
    public static final DSOzra whjgU;

    static {
        Analytics_LANlYUB lANlYUB = new Analytics_LANlYUB(1);
        HashMap hashMap = new HashMap();
        hashMap.put(O1etbvy.class, lANlYUB);
        whjgU = new DSOzra("storageMetrics", Collections.unmodifiableMap(new HashMap(hashMap)));
    }

    @Override // defpackage.yEYTkR
    public final void f6rOkeW(Object obj, Object obj2) {
        ((QxAZNNuy) obj2).f6rOkeW(whjgU, ((oEKP0CDTp) obj).f6rOkeW);
    }
}
