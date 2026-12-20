package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class t71 implements Executor {
    public static final /* synthetic */ t71[] AAWjF6fH;
    public static final t71 ADIKda;

    static {
        t71 t71Var = new t71("INSTANCE", 0);
        ADIKda = t71Var;
        AAWjF6fH = new t71[]{t71Var};
    }

    public static t71[] values() {
        return (t71[]) AAWjF6fH.clone();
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
