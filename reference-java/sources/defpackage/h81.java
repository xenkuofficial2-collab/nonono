package defpackage;

/* loaded from: classes2.dex */
public final class h81 extends y61 implements Runnable {
    public final Runnable K9OlLG;

    public h81(Runnable runnable) {
        runnable.getClass();
        this.K9OlLG = runnable;
    }

    @Override // defpackage.z61
    public final String pCMOplmOO() {
        String obj = this.K9OlLG.toString();
        return lwH0w.LyrUgTu("task=[", obj, "]", new StringBuilder(obj.length() + 7));
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.K9OlLG.run();
        } catch (Throwable th) {
            ul9uLJUM(th);
            throw th;
        }
    }
}
