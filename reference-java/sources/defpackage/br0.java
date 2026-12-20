package defpackage;

/* loaded from: classes2.dex */
public final class br0 extends Ads_oc {
    public Analytics_xm AAWjF6fH;
    public kh0 ADIKda;
    public String QVd7WzeM;

    @Override // defpackage.yc
    public final void oJkJtN(Ads_q90 q90Var) {
        Analytics_xm xmVar = this.AAWjF6fH;
        if (this.ADIKda == null || xmVar == null) {
            return;
        }
        String o2U4fKawy = q90Var.whjgU().toString();
        String str = this.QVd7WzeM;
        StringBuilder sb = new StringBuilder(o2U4fKawy.length() + 57 + String.valueOf(str).length());
        sb.append("Failed to load interstitial ad with error: ");
        sb.append(o2U4fKawy);
        sb.append(" for ad unit: ");
        sb.append(str);
        s90.HFMOOd6dn(sb.toString());
        ((Ads_yq0) xmVar.QVd7WzeM).ezDzCv6(q90Var);
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
    }

    @Override // defpackage.yc
    public final void wZgCypW() {
        Analytics_xm xmVar = this.AAWjF6fH;
        kh0 kh0Var = this.ADIKda;
        if (kh0Var == null || xmVar == null) {
            return;
        }
        ((l81) xmVar.AAWjF6fH).ezDzCv6(kh0Var);
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
    }
}
