package defpackage;

import java.lang.Thread;

/* loaded from: classes2.dex */
public final class zm implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ bn ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Thread.UncaughtExceptionHandler whjgU;

    public /* synthetic */ zm(bn bnVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, int i) {
        this.f6rOkeW = i;
        this.whjgU = uncaughtExceptionHandler;
        this.ezDzCv6 = bnVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        int i = this.f6rOkeW;
        bn bnVar = this.ezDzCv6;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.whjgU;
        switch (i) {
            case 0:
                try {
                    try {
                        bnVar.LyrUgTu(th);
                    } catch (Throwable unused) {
                        s90.ul9uLJUM("AdMob exception reporter failed reporting the exception.");
                    }
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                        return;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        bnVar.LyrUgTu(th);
                    } finally {
                    }
                } catch (Throwable unused2) {
                    s90.ul9uLJUM("AdMob exception reporter failed reporting the exception.");
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    return;
                }
                return;
        }
    }
}
