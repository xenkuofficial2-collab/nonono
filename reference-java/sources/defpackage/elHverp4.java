package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class elHverp4 implements Executor {
    public static final /* synthetic */ elHverp4[] AAWjF6fH;
    public static final elHverp4 ADIKda;

    static {
        elHverp4 elhverp4 = new elHverp4("INSTANCE", 0);
        ADIKda = elhverp4;
        AAWjF6fH = new elHverp4[]{elhverp4};
    }

    public static elHverp4 valueOf(String str) {
        return (elHverp4) Enum.valueOf(elHverp4.class, str);
    }

    public static elHverp4[] values() {
        return (elHverp4[]) AAWjF6fH.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
