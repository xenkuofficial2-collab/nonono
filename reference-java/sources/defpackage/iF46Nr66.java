package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class iF46Nr66 implements XKOUBzeFB {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ iF46Nr66(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.XKOUBzeFB
    public final void ezDzCv6(fQrfCTWK fqrfctwk, uWFZd8 uwfzd8) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj;
                if (uwfzd8 == uWFZd8.ON_STOP) {
                    ((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW();
                    break;
                }
                break;
            default:
                UI_FuAjQFs3g fuAjQFs3g = (UI_FuAjQFs3g) obj;
                if (uwfzd8 != uWFZd8.ON_START) {
                    if (uwfzd8 == uWFZd8.ON_STOP) {
                        fuAjQFs3g.ezDzCv6 = false;
                        break;
                    }
                } else {
                    fuAjQFs3g.ezDzCv6 = true;
                    break;
                }
                break;
        }
    }
}
