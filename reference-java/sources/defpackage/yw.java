package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class yw implements Runnable {
    public final /* synthetic */ UI_hx AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ yw(UI_hx hxVar, int i, int i2, int i3) {
        this.ADIKda = i3;
        this.AAWjF6fH = hxVar;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        int i2 = this.ETXmI;
        int i3 = this.QVd7WzeM;
        UI_hx hxVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                hxVar.AAWjF6fH.execute(new yw(hxVar, i3, i2, 1));
                break;
            default:
                hxVar.wZgCypW(i3 - 1, i2);
                break;
        }
    }
}
