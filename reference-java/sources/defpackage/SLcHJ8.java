package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class SLcHJ8 implements OeH2scV0n {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ SLcHJ8(bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bcoboemnl;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((OeH2scV0n) bcoboemnl.getValue()).f6rOkeW();
                break;
            case 1:
                break;
            case 2:
                bcoboemnl.setValue(Boolean.valueOf(!((Boolean) bcoboemnl.getValue()).booleanValue()));
                break;
            case 3:
                bcoboemnl.setValue(Boolean.FALSE);
                break;
            case 4:
                bcoboemnl.setValue(Boolean.TRUE);
                break;
            case 5:
                bcoboemnl.setValue(Boolean.FALSE);
                break;
            case 6:
                bcoboemnl.setValue(Boolean.TRUE);
                break;
            default:
                bcoboemnl.setValue(Boolean.FALSE);
                break;
        }
        return rHta768t;
    }
}
