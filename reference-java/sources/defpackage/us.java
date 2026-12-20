package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class us implements Runnable {
    public final /* synthetic */ UI_vs AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ us(UI_vs vsVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = vsVar;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        UI_vs vsVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                Graphics_cr crVar = vsVar.yzolvGg;
                if (crVar != null) {
                    if (!vsVar.LyrUgTu) {
                        crVar.QVd7WzeM();
                        vsVar.LyrUgTu = true;
                    }
                    vsVar.yzolvGg.UgSSdblux();
                    break;
                }
                break;
            case 1:
                Graphics_cr crVar2 = vsVar.yzolvGg;
                if (crVar2 != null) {
                    crVar2.HFMOOd6dn();
                    break;
                }
                break;
            default:
                Graphics_cr crVar3 = vsVar.yzolvGg;
                if (crVar3 != null) {
                    crVar3.l844Z();
                    break;
                }
                break;
        }
    }
}
