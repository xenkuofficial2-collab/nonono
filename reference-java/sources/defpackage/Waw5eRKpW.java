package defpackage;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class Waw5eRKpW implements Thread.UncaughtExceptionHandler {
    public final Thread.UncaughtExceptionHandler ezDzCv6;
    public final g6 f6rOkeW;
    public final AtomicBoolean l844Z = new AtomicBoolean(false);
    public final QbB3Yj ul9uLJUM;
    public final MLInfer_uJAF4F whjgU;

    public Waw5eRKpW(g6 g6Var, MLInfer_uJAF4F ujaf4f, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, QbB3Yj qbB3Yj) {
        this.f6rOkeW = g6Var;
        this.whjgU = ujaf4f;
        this.ezDzCv6 = uncaughtExceptionHandler;
        this.ul9uLJUM = qbB3Yj;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void uncaughtException(Thread thread, Throwable th) {
        AtomicBoolean atomicBoolean = this.l844Z;
        atomicBoolean.set(true);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.ezDzCv6;
        if (thread != null && th != null) {
            try {
                if (!this.ul9uLJUM.whjgU()) {
                    this.f6rOkeW.yzolvGg(this.whjgU, thread, th);
                    if (uncaughtExceptionHandler == null) {
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    } else {
                        Log.isLoggable("FirebaseCrashlytics", 3);
                        System.exit(1);
                    }
                    atomicBoolean.set(false);
                }
                Log.isLoggable("FirebaseCrashlytics", 3);
            } catch (Exception unused) {
                if (uncaughtExceptionHandler != null) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } else {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    System.exit(1);
                }
                atomicBoolean.set(false);
                return;
            } catch (Throwable th2) {
                if (uncaughtExceptionHandler != null) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } else {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    System.exit(1);
                }
                atomicBoolean.set(false);
                throw th2;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        if (uncaughtExceptionHandler == null) {
        }
        atomicBoolean.set(false);
    }
}
