package defpackage;

/* loaded from: classes2.dex */
public final class K9gLWkJGB extends JGLz4 {
    public final Runnable QVd7WzeM;

    public K9gLWkJGB(Runnable runnable, long j, boolean Ads_z) {
        super(j, Ads_z);
        this.QVd7WzeM = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.QVd7WzeM.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.QVd7WzeM;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(EffectDef_AzTh91e.JDp16(runnable));
        sb.append(", ");
        sb.append(this.ADIKda);
        sb.append(", ");
        return lwH0w.K9OlLG(sb, this.AAWjF6fH ? "Blocking" : "Non-blocking", ']');
    }
}
