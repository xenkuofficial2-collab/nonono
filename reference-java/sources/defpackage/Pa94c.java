package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class Pa94c extends CancellationException {
    public Pa94c(long j) {
        super("Timed out waiting for " + j + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(EffectDef_IbZHUkiv.l844Z);
        return this;
    }
}
