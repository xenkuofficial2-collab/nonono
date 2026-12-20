package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class xw implements Runnable {
    public final /* synthetic */ UI_hx AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ xw(UI_hx hxVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = hxVar;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        UI_hx hxVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                hxVar.AAWjF6fH.execute(new xw(hxVar, 1));
                break;
            default:
                hxVar.rj2oTU();
                break;
        }
    }
}
