package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes2.dex */
public final class o81 extends u71 implements RunnableFuture {
    public volatile e81 K9OlLG;

    public o81(Callable callable) {
        this.K9OlLG = new n81(this, callable);
    }

    @Override // defpackage.z61
    public final void HFMOOd6dn() {
        e81 e81Var;
        if (yzolvGg() && (e81Var = this.K9OlLG) != null) {
            e81Var.HFMOOd6dn();
        }
        this.K9OlLG = null;
    }

    @Override // defpackage.z61
    public final String pCMOplmOO() {
        e81 e81Var = this.K9OlLG;
        if (e81Var == null) {
            return super.pCMOplmOO();
        }
        String e81Var2 = e81Var.toString();
        return lwH0w.LyrUgTu("task=[", e81Var2, "]", new StringBuilder(e81Var2.length() + 7));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        e81 e81Var = this.K9OlLG;
        if (e81Var != null) {
            e81Var.run();
        }
        this.K9OlLG = null;
    }
}
