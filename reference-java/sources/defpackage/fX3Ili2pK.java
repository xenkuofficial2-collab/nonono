package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class fX3Ili2pK implements OeH2scV0n {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ String QVd7WzeM;

    public /* synthetic */ fX3Ili2pK(boolean Ads_z, String str, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = str;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        String str = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                if (Ads_z) {
                    str = "";
                }
                bcoboemnl.setValue(str);
                break;
            case 1:
                if (Ads_z) {
                    str = null;
                }
                bcoboemnl.setValue(str);
                break;
            default:
                bcoboemnl.setValue(Ads_z ? MediaCodec_L8WylxF6.UgSSdblux((Set) bcoboemnl.getValue(), str) : MediaCodec_L8WylxF6.QVd7WzeM((Set) bcoboemnl.getValue(), str));
                break;
        }
        return rHta768t;
    }
}
