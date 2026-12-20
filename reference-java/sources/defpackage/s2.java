package defpackage;

import java.util.ArrayDeque;
import java.util.Optional;

/* loaded from: classes2.dex */
public final class s2 {
    public final kYvkGUN ezDzCv6;
    public final bz8BEpgZV f6rOkeW;
    public final UI_ld9AgrP2i whjgU = new UI_ld9AgrP2i(22);

    public s2(bz8BEpgZV bz8bepgzv, kYvkGUN kyvkgun) {
        this.f6rOkeW = bz8bepgzv;
        this.ezDzCv6 = kyvkgun;
    }

    public final Optional f6rOkeW() {
        m1 m1Var;
        try {
            try {
            } catch (e2 | f2 e) {
                e = e;
            }
            try {
                ArrayDeque arrayDeque = (ArrayDeque) this.whjgU.AAWjF6fH;
                if (arrayDeque.isEmpty()) {
                    throw new j2();
                }
                h2 h2Var = (h2) arrayDeque.pop();
                long j = h2Var.f6rOkeW;
                long j2 = h2Var.whjgU;
                long j3 = h2Var.ezDzCv6;
                bz8BEpgZV bz8bepgzv = this.f6rOkeW;
                if (bz8bepgzv.whjgU < j2) {
                    return Optional.Ads_of(m1.vnhhF08tq);
                }
                this.ezDzCv6.HFMOOd6dn(j);
                if (j3 == 0) {
                    while (bz8bepgzv.whjgU > j2) {
                        bz8bepgzv.l844Z();
                    }
                }
                return Optional.empty();
            } catch (f2 e2) {
                e = e2;
                throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
            }
        } catch (j2 unused) {
            m1Var = m1.rDKpR1;
            return Optional.Ads_of(m1Var);
        } catch (k2 unused2) {
            m1Var = m1.vnhhF08tq;
            return Optional.Ads_of(m1Var);
        }
    }
}
