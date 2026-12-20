package defpackage;

/* loaded from: classes2.dex */
public final class vq implements Runnable {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ xq ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ vq(xq xqVar, int i, int i2, int i3) {
        this.ADIKda = i3;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = xqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        int i2 = this.QVd7WzeM;
        int i3 = this.AAWjF6fH;
        xq xqVar = this.ETXmI;
        switch (i) {
            case 0:
                Graphics_cr crVar = ((UI_wq) xqVar).u7AVZt5;
                if (crVar != null) {
                    crVar.AAWjF6fH(i3, i2);
                    break;
                }
                break;
            default:
                Graphics_cr crVar2 = ((UI_pr) xqVar).wZgCypW;
                if (crVar2 != null) {
                    crVar2.AAWjF6fH(i3, i2);
                    break;
                }
                break;
        }
    }
}
