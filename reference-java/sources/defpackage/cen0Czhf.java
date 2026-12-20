package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public final class cen0Czhf extends Dt3zE4z {
    public static final /* synthetic */ AtomicIntegerFieldUpdater VqSO4Lt = AtomicIntegerFieldUpdater.newUpdater(cen0Czhf.class, "_invoked$volatile");
    public final SLua6ZE K9OlLG;
    private volatile /* synthetic */ int _invoked$volatile = 0;

    public cen0Czhf(SLua6ZE sLua6ZE) {
        this.K9OlLG = sLua6ZE;
    }

    @Override // defpackage.Dt3zE4z
    public final boolean VqSO4Lt() {
        return true;
    }

    @Override // defpackage.Dt3zE4z
    public final void qLct9R1Ik(Throwable th) {
        if (VqSO4Lt.compareAndSet(this, 0, 1)) {
            this.K9OlLG.invoke(th);
        }
    }
}
