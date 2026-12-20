package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class Mw1GEbyG extends O7tD5fvr implements Executor {
    public static final FNuV1kd ETXmI;
    public static final Mw1GEbyG QVd7WzeM = new Mw1GEbyG();

    static {
        whtgY whtgy = whtgY.QVd7WzeM;
        int i = Xjz9ZC.f6rOkeW;
        if (64 >= i) {
            i = 64;
        }
        ETXmI = whtgy.efpUr(EffectDef_FnJjO.qLct9R1Ik(i, 12, "kotlinx.coroutines.Ads_io.parallelism"));
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // defpackage.FNuV1kd
    public final FNuV1kd efpUr(int i) {
        return whtgY.QVd7WzeM.efpUr(i);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        kYyJL6z(eNIMli.ADIKda, runnable);
    }

    @Override // defpackage.FNuV1kd
    public final void kYyJL6z(URTwCe9Pt uRTwCe9Pt, Runnable runnable) {
        ETXmI.kYyJL6z(uRTwCe9Pt, runnable);
    }

    @Override // defpackage.FNuV1kd
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.FNuV1kd
    public final void u7AVZt5(URTwCe9Pt uRTwCe9Pt, Runnable runnable) {
        ETXmI.u7AVZt5(uRTwCe9Pt, runnable);
    }
}
