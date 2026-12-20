package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class FXFHf implements OeH2scV0n {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ FXFHf(int i, dLG4I dlg4i, boolean Ads_z) {
        this.ADIKda = 2;
        this.AAWjF6fH = Ads_z;
        this.ETXmI = dlg4i;
        this.QVd7WzeM = i;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.QVd7WzeM;
        Object obj = this.ETXmI;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                ((bcOBOeMNL) obj).setValue(Ads_z ? null : Integer.valueOf(i2));
                break;
            case 1:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj;
                if (Ads_z) {
                    i2 = -1;
                }
                bcoboemnl.setValue(Integer.valueOf(i2));
                break;
            default:
                dLG4I dlg4i = (dLG4I) obj;
                if (!Ads_z) {
                    dlg4i.invoke(Integer.valueOf(i2));
                    break;
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ FXFHf(boolean Ads_z, int i, bcOBOeMNL bcoboemnl, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = i;
        this.ETXmI = bcoboemnl;
    }
}
