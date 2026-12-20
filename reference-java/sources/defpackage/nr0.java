package defpackage;

/* loaded from: classes2.dex */
public final class nr0 extends Ads_po {
    public Analytics_xm AAWjF6fH;
    public wm0 ADIKda;
    public String QVd7WzeM;

    @Override // defpackage.qo
    public final void rGxYDgGQl(Ads_q90 q90Var) {
        Analytics_xm xmVar = this.AAWjF6fH;
        if (this.ADIKda == null || xmVar == null) {
            return;
        }
        String o2U4fKawy = q90Var.whjgU().toString();
        String str = this.QVd7WzeM;
        StringBuilder sb = new StringBuilder(String.valueOf(o2U4fKawy).length() + 51 + String.valueOf(str).length());
        sb.append("Failed to load rewarded ad with error: ");
        sb.append(o2U4fKawy);
        sb.append(", adUnitId: ");
        sb.append(str);
        s90.HFMOOd6dn(sb.toString());
        ((Ads_yq0) xmVar.QVd7WzeM).ezDzCv6(q90Var);
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
    }

    @Override // defpackage.qo
    public final void v1apS(int i) {
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
    }

    @Override // defpackage.qo
    public final void whjgU() {
        Analytics_xm xmVar = this.AAWjF6fH;
        wm0 wm0Var = this.ADIKda;
        if (wm0Var == null || xmVar == null) {
            return;
        }
        ((l81) xmVar.AAWjF6fH).ezDzCv6(wm0Var);
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
    }
}
