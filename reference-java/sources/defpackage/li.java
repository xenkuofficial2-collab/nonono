package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class li implements Runnable {
    public final /* synthetic */ oi AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String QVd7WzeM;

    public /* synthetic */ li(oi oiVar, String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = oiVar;
        this.QVd7WzeM = str;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        int i = this.ADIKda;
        String str = this.QVd7WzeM;
        oi oiVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_zs zsVar = oiVar.ADIKda;
                if (zsVar != null) {
                    zsVar.loadData(str, "text/html", "UTF-8");
                    break;
                }
                break;
            case 1:
                UI_zs zsVar2 = oiVar.ADIKda;
                if (zsVar2 != null) {
                    zsVar2.loadUrl(str);
                    break;
                }
                break;
            default:
                UI_zs zsVar3 = oiVar.ADIKda;
                if (zsVar3 != null) {
                    zsVar3.rj2oTU(str);
                    break;
                }
                break;
        }
    }
}
