package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class c81 implements h2YQEP {
    public static final c81 AAWjF6fH = new c81(null);
    public static final JUo6Fsb QVd7WzeM = new JUo6Fsb(3, c81.class);
    public final Object ADIKda;

    public c81(Object obj) {
        this.ADIKda = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean Ads_z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.ADIKda;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // defpackage.h2YQEP
    public final void l844Z(Runnable runnable, Executor executor) {
        PoseTrack_ATPsxy9L.tGbU5au(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger whjgU = QVd7WzeM.whjgU();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            whjgU.logp(level, "com.google.common.util.concurrent.ImmediateFuture", "addListener", x81uH1X.wZgCypW(new StringBuilder(valueOf.length() + 57 + valueOf2.length()), "RuntimeException while executing runnable ", valueOf, " with executor ", valueOf2), (Throwable) e);
        }
    }

    public final String toString() {
        String obj = super.toString();
        String valueOf = String.valueOf(this.ADIKda);
        return x81uH1X.wZgCypW(new StringBuilder(String.valueOf(obj).length() + 25 + valueOf.length() + 2), obj, "[status=SUCCESS, result=[", valueOf, "]]");
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.ADIKda;
    }
}
