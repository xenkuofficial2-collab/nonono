package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class ydZglyZfz extends CancellationException {
    public ydZglyZfz() {
        super("Anchored drag finished");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(EffectDef_wMIEmhTEE.ezDzCv6);
        return this;
    }
}
