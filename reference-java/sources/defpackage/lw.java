package defpackage;

/* loaded from: classes2.dex */
public final class lw implements Runnable {
    public final i30 AAWjF6fH;
    public final s40 ADIKda;

    public lw(s40 s40Var, i30 i30Var) {
        this.ADIKda = s40Var;
        this.AAWjF6fH = i30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.ADIKda.ADIKda != this) {
            return;
        }
        i30 i30Var = this.AAWjF6fH;
        if (fx.wZgCypW.jFnKp(this.ADIKda, this, s40.pCMOplmOO(i30Var))) {
            s40.AAWjF6fH(this.ADIKda);
        }
    }
}
