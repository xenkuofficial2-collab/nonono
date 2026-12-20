package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class k71 extends EffectDef_naDfNLY {
    public static final AtomicReferenceFieldUpdater ezDzCv6 = AtomicReferenceFieldUpdater.newUpdater(m71.class, Set.class, "K9OlLG");
    public static final AtomicIntegerFieldUpdater ul9uLJUM = AtomicIntegerFieldUpdater.newUpdater(m71.class, "VqSO4Lt");

    @Override // defpackage.EffectDef_naDfNLY
    public final void HyZdy(j71 j71Var, Set set) {
        v9PYFr2V.u7AVZt5(ezDzCv6, j71Var, null, set);
    }

    @Override // defpackage.EffectDef_naDfNLY
    public final int nxY6Wnl(j71 j71Var) {
        return ul9uLJUM.decrementAndGet(j71Var);
    }
}
