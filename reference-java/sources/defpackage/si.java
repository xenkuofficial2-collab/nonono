package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class si implements Runnable {
    public final /* synthetic */ oi AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ si(oi oiVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = oiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        oi oiVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_zs zsVar = oiVar.ADIKda;
                if (zsVar != null) {
                    zsVar.destroy();
                    oiVar.ADIKda = null;
                    break;
                }
                break;
            case 1:
                UI_zs zsVar2 = oiVar.ADIKda;
                if (zsVar2 != null) {
                    zsVar2.destroy();
                    oiVar.ADIKda = null;
                    break;
                }
                break;
            default:
                s90.f6rOkeW("maybeDestroy > Destroying engine.");
                oiVar.l844Z("/result", xg.AAWjF6fH);
                UI_zs zsVar3 = oiVar.ADIKda;
                if (zsVar3 != null) {
                    zsVar3.destroy();
                    oiVar.ADIKda = null;
                    break;
                }
                break;
        }
    }
}
