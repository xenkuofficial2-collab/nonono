package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class WorkMgr_UindB6 implements ThreadFactory {
    public final AtomicInteger f6rOkeW = new AtomicInteger(0);
    public final /* synthetic */ boolean whjgU;

    public WorkMgr_UindB6(boolean Ads_z) {
        this.whjgU = Ads_z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        runnable.getClass();
        return new Thread(runnable, (this.whjgU ? "WM.task-" : "androidx.work-") + this.f6rOkeW.incrementAndGet());
    }
}
