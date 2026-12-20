package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class hu implements ThreadFactory {
    public final AtomicInteger f6rOkeW = new AtomicInteger(1);
    public final int whjgU;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int andIncrement = this.f6rOkeW.getAndIncrement();
        return new em(this, runnable, H6OWkXZ5h.wZgCypW("AdWorker(WebViewStartup) #", andIncrement, new StringBuilder(String.valueOf(andIncrement).length() + 26)), runnable);
    }
}
