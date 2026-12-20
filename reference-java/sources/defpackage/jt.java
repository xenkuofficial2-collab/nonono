package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class jt implements Runnable {
    public final /* synthetic */ UI_zs AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ jt(UI_zs zsVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = zsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        UI_zs zsVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                zsVar.destroy();
                break;
            case 1:
                zsVar.destroy();
                break;
            case 2:
                zsVar.onPause();
                break;
            case 3:
                zsVar.onResume();
                break;
            case 4:
                zsVar.destroy();
                break;
            case 5:
                zsVar.ezDzCv6("onSdkImpression", new KSuEbfVb(0));
                break;
            case 6:
                zsVar.destroy();
                break;
            default:
                zsVar.CaRhJh1();
                break;
        }
    }
}
