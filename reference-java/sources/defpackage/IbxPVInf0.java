package defpackage;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class IbxPVInf0 implements Executor {
    public final /* synthetic */ Choreographer ADIKda;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.ADIKda.postFrameCallback(new JgN65q(1, runnable));
    }
}
