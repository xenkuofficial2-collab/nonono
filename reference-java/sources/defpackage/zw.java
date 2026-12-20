package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class zw extends EffectDef_kkE67MZZm {
    public static final AtomicReferenceFieldUpdater QVd7WzeM = AtomicReferenceFieldUpdater.newUpdater(cx.class, Thread.class, "f6rOkeW");
    public static final AtomicReferenceFieldUpdater ETXmI = AtomicReferenceFieldUpdater.newUpdater(cx.class, cx.class, "whjgU");
    public static final AtomicReferenceFieldUpdater yzolvGg = AtomicReferenceFieldUpdater.newUpdater(fx.class, cx.class, "QVd7WzeM");
    public static final AtomicReferenceFieldUpdater LyrUgTu = AtomicReferenceFieldUpdater.newUpdater(fx.class, nw.class, "AAWjF6fH");
    public static final AtomicReferenceFieldUpdater wZgCypW = AtomicReferenceFieldUpdater.newUpdater(fx.class, Object.class, "ADIKda");

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean BeCsUfuE(s40 s40Var, nw nwVar, nw nwVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = LyrUgTu;
            if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, s40Var, nwVar, nwVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s40Var) == nwVar);
        return false;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean HyZdy(fx fxVar, cx cxVar, cx cxVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = yzolvGg;
            if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, fxVar, cxVar, cxVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(fxVar) == cxVar);
        return false;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final void Nz1TwXGk(cx cxVar, Thread thread) {
        QVd7WzeM.lazySet(cxVar, thread);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final void j8bBm6Bc(cx cxVar, cx cxVar2) {
        ETXmI.lazySet(cxVar, cxVar2);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean jFnKp(fx fxVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = wZgCypW;
            if (v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, fxVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(fxVar) == obj);
        return false;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final cx lfEweIeJ(s40 s40Var) {
        return (cx) yzolvGg.getAndSet(s40Var, cx.ezDzCv6);
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final nw rDKpR1(s40 s40Var) {
        return (nw) LyrUgTu.getAndSet(s40Var, nw.ul9uLJUM);
    }
}
