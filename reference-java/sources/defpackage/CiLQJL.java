package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class CiLQJL implements SSp79 {
    public final HJNK3PWbq ezDzCv6;
    public final Set f6rOkeW;
    public final nq7dCf whjgU;

    public CiLQJL(Set set, nq7dCf nq7dcf, HJNK3PWbq hJNK3PWbq) {
        this.f6rOkeW = set;
        this.whjgU = nq7dcf;
        this.ezDzCv6 = hJNK3PWbq;
    }

    public final Graphics_VfGLH9F f6rOkeW(String str, kXHpHa kxhpha, HdeySEA1b hdeySEA1b) {
        Set set = this.f6rOkeW;
        if (set.contains(kxhpha)) {
            return new Graphics_VfGLH9F(this.whjgU, str, kxhpha, hdeySEA1b, this.ezDzCv6, 9);
        }
        Analytics_hLre3N.pCMOplmOO("%s Net_is not supported byt this factory. Supported encodings are: %s.", new Object[]{kxhpha, set});
        return null;
    }
}
