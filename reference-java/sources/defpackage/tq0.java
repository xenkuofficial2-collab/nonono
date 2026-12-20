package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class tq0 implements Runnable {
    public final /* synthetic */ vq0 AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Ads_yq0 ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ tq0(vq0 vq0Var, int i, Ads_yq0 yq0Var) {
        this.AAWjF6fH = vq0Var;
        this.QVd7WzeM = i;
        this.ETXmI = yq0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        Ads_yq0 yq0Var = this.ETXmI;
        int i2 = this.QVd7WzeM;
        vq0 vq0Var = this.AAWjF6fH;
        switch (i) {
            case 0:
                vq0Var.wZgCypW(yq0Var, i2);
                break;
            default:
                if (i2 > 0) {
                    vq0Var.wZgCypW(yq0Var, i2);
                }
                vq0Var.ETXmI(0L);
                break;
        }
    }

    public /* synthetic */ tq0(vq0 vq0Var, Ads_yq0 yq0Var, int i) {
        this.AAWjF6fH = vq0Var;
        this.ETXmI = yq0Var;
        this.QVd7WzeM = i;
    }
}
