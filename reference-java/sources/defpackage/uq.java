package defpackage;

/* loaded from: classes2.dex */
public final class uq implements Runnable {
    public final /* synthetic */ UI_wq AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ uq(UI_wq wqVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = wqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        UI_wq wqVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                Graphics_cr crVar = wqVar.u7AVZt5;
                if (crVar != null) {
                    crVar.pCMOplmOO();
                    break;
                }
                break;
            case 1:
                Graphics_cr crVar2 = wqVar.u7AVZt5;
                if (crVar2 != null) {
                    br brVar = crVar2.yzolvGg;
                    brVar.QVd7WzeM = false;
                    oj0 oj0Var = UI_d22.ETXmI;
                    oj0Var.removeCallbacks(brVar);
                    oj0Var.postDelayed(brVar, 250L);
                    oj0Var.post(new UI_yq(crVar2, 0));
                    break;
                }
                break;
            case 2:
                Graphics_cr crVar3 = wqVar.u7AVZt5;
                if (crVar3 != null) {
                    crVar3.HFMOOd6dn();
                    wqVar.u7AVZt5.ADIKda();
                    break;
                }
                break;
            case 3:
                Graphics_cr crVar4 = wqVar.u7AVZt5;
                if (crVar4 != null) {
                    if (!wqVar.nccOKIk2y) {
                        crVar4.QVd7WzeM();
                        wqVar.nccOKIk2y = true;
                    }
                    wqVar.u7AVZt5.UgSSdblux();
                    break;
                }
                break;
            default:
                Graphics_cr crVar5 = wqVar.u7AVZt5;
                if (crVar5 != null) {
                    crVar5.HFMOOd6dn();
                    break;
                }
                break;
        }
    }
}
