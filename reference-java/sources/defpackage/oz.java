package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class oz implements b02, m6fd1, B1IL0ID, fj0NI {
    public final Executor AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final w42 ETXmI;
    public final zMWLs QVd7WzeM;

    public /* synthetic */ oz(Executor executor, zMWLs zmwls, w42 w42Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = executor;
        this.QVd7WzeM = zmwls;
        this.ETXmI = w42Var;
    }

    @Override // defpackage.m6fd1
    public void UgSSdblux(Object obj) {
        this.ETXmI.ETXmI(obj);
    }

    @Override // defpackage.b02
    public final void f6rOkeW(w42 w42Var) {
        switch (this.ADIKda) {
            case 0:
                this.AAWjF6fH.execute(new Graphics_d10(this, w42Var, false, 26));
                break;
            default:
                this.AAWjF6fH.execute(new UI_ut(this, w42Var, 9));
                break;
        }
    }

    @Override // defpackage.B1IL0ID
    public void onFailure(Exception exc) {
        this.ETXmI.LyrUgTu(exc);
    }

    @Override // defpackage.fj0NI
    public void rj2oTU() {
        this.ETXmI.wZgCypW();
    }
}
