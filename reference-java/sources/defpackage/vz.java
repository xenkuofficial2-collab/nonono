package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class vz implements Executor {
    public static final /* synthetic */ vz[] AAWjF6fH;
    public static final vz ADIKda;

    static {
        vz vzVar = new vz("INSTANCE", 0);
        ADIKda = vzVar;
        AAWjF6fH = new vz[]{vzVar};
    }

    public static vz[] values() {
        return (vz[]) AAWjF6fH.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
