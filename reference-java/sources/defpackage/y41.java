package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class y41 implements b02, m6fd1, B1IL0ID, fj0NI {
    public final Executor AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object ETXmI;
    public final Object QVd7WzeM;

    public y41(Executor executor, fj0NI fj0ni) {
        this.ADIKda = 0;
        this.QVd7WzeM = new Object();
        this.AAWjF6fH = executor;
        this.ETXmI = fj0ni;
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        ((w42) this.ETXmI).ETXmI(obj);
    }

    @Override // defpackage.b02
    public final void f6rOkeW(w42 w42Var) {
        switch (this.ADIKda) {
            case 0:
                if (w42Var.ul9uLJUM) {
                    synchronized (this.QVd7WzeM) {
                        try {
                            if (((fj0NI) this.ETXmI) != null) {
                                this.AAWjF6fH.execute(new Net_rs0(3, this));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            case 1:
                synchronized (this.QVd7WzeM) {
                }
                this.AAWjF6fH.execute(new UI_ut(this, w42Var, 28));
                return;
            case 2:
                if (w42Var.AAWjF6fH() || w42Var.ul9uLJUM) {
                    return;
                }
                synchronized (this.QVd7WzeM) {
                    try {
                        if (((B1IL0ID) this.ETXmI) != null) {
                            this.AAWjF6fH.execute(new wt1(this, w42Var, 0));
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                if (w42Var.AAWjF6fH()) {
                    synchronized (this.QVd7WzeM) {
                        try {
                            if (((m6fd1) this.ETXmI) != null) {
                                this.AAWjF6fH.execute(new c51(this, w42Var));
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                this.AAWjF6fH.execute(new wt1(this, w42Var, 2));
                return;
        }
    }

    @Override // defpackage.B1IL0ID
    public void onFailure(Exception exc) {
        ((w42) this.ETXmI).LyrUgTu(exc);
    }

    @Override // defpackage.fj0NI
    public void rj2oTU() {
        ((w42) this.ETXmI).wZgCypW();
    }

    public y41(Executor executor, F9alLhgA f9alLhgA) {
        this.ADIKda = 1;
        this.QVd7WzeM = new Object();
        this.AAWjF6fH = executor;
        this.ETXmI = f9alLhgA;
    }

    public y41(Executor executor, B1IL0ID b1il0id) {
        this.ADIKda = 2;
        this.QVd7WzeM = new Object();
        this.AAWjF6fH = executor;
        this.ETXmI = b1il0id;
    }

    public y41(Executor executor, m6fd1 m6fd1Var) {
        this.ADIKda = 3;
        this.QVd7WzeM = new Object();
        this.AAWjF6fH = executor;
        this.ETXmI = m6fd1Var;
    }

    public y41(Executor executor, Ko0TMs ko0TMs, w42 w42Var) {
        this.ADIKda = 4;
        this.AAWjF6fH = executor;
        this.QVd7WzeM = ko0TMs;
        this.ETXmI = w42Var;
    }
}
