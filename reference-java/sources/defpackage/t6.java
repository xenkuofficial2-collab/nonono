package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class t6 implements ThreadFactory {
    public final /* synthetic */ int f6rOkeW = 0;
    public final ThreadFactory whjgU = Executors.defaultThreadFactory();
    public final AtomicInteger ezDzCv6 = new AtomicInteger(1);

    public t6() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = this.f6rOkeW;
        ThreadFactory threadFactory = this.whjgU;
        AtomicInteger atomicInteger = this.ezDzCv6;
        switch (i) {
            case 0:
                Thread newThread = threadFactory.newThread(runnable);
                int andIncrement = atomicInteger.getAndIncrement();
                StringBuilder sb = new StringBuilder(String.valueOf(andIncrement).length() + 5);
                sb.append("gads-");
                sb.append(andIncrement);
                newThread.setName(sb.toString());
                return newThread;
            default:
                Thread newThread2 = threadFactory.newThread(runnable);
                newThread2.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
                return newThread2;
        }
    }

    public t6(Billing_rcvRrKq rcvrrkq) {
    }
}
