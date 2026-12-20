package defpackage;

/* loaded from: classes2.dex */
public final class mt implements Runnable {
    public final /* synthetic */ Graphics_st AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ mt(Graphics_st stVar, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = stVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Graphics_st stVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                super/*android.webkit.WebView*/.destroy();
                break;
            default:
                stVar.vnhhF08tq();
                break;
        }
    }
}
