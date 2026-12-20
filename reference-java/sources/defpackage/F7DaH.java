package defpackage;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class F7DaH extends wSDr76aBL {
    public final Thread LyrUgTu;
    public final w72Vm wZgCypW;

    public F7DaH(URTwCe9Pt uRTwCe9Pt, Thread thread, w72Vm w72vm) {
        super(uRTwCe9Pt, true);
        this.LyrUgTu = thread;
        this.wZgCypW = w72vm;
    }

    @Override // defpackage.GrnGlHY1B
    public final void kYyJL6z(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.LyrUgTu;
        if (EffectDef_kpF3wsvz.efpUr(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
