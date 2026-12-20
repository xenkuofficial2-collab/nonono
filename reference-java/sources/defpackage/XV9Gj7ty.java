package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class XV9Gj7ty {
    public static final gUgBW1mY f6rOkeW = new gUgBW1mY(7);
    public static final LinkedHashMap whjgU = new LinkedHashMap();

    public static void f6rOkeW(PoseTrack_gUo9vfan guo9vfan, rQxAQQ rqxaqq, a9JyKR a9jykr) {
        LinkedHashMap linkedHashMap = whjgU;
        guo9vfan.getClass();
        rqxaqq.getClass();
        vIMA6 vima6 = guo9vfan.v1apS;
        if (vima6 == null) {
            return;
        }
        gUgBW1mY gugbw1my = f6rOkeW;
        gugbw1my.DeqBrqJkz();
        try {
            vIMA6 ezDzCv6 = vima6.ezDzCv6();
            int i = rqxaqq.whjgU;
            S73FsUb4e s73FsUb4e = new S73FsUb4e(ezDzCv6, i <= 100000 ? Token.CATCH : i <= 300000 ? 256 : i <= 1000000 ? 384 : 512);
            linkedHashMap.remove(s73FsUb4e);
            linkedHashMap.put(s73FsUb4e, a9jykr);
            while (linkedHashMap.size() > 16) {
                Set keySet = linkedHashMap.keySet();
                keySet.getClass();
                linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
            }
        } finally {
            gugbw1my.A05T2PMh();
        }
    }
}
