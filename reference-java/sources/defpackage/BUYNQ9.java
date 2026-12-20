package defpackage;

/* loaded from: classes.dex */
public final class BUYNQ9 extends WPeoRG implements iYGErAw52 {
    public xX1vbm LjzdkTaiR;
    public float kYyJL6z;

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        int AAWjF6fH;
        int pCMOplmOO;
        int i;
        int i2;
        if (!uj7tU9.ul9uLJUM(j) || this.LjzdkTaiR == xX1vbm.ADIKda) {
            AAWjF6fH = uj7tU9.AAWjF6fH(j);
            pCMOplmOO = uj7tU9.pCMOplmOO(j);
        } else {
            int round = Math.round(uj7tU9.pCMOplmOO(j) * this.kYyJL6z);
            int AAWjF6fH2 = uj7tU9.AAWjF6fH(j);
            AAWjF6fH = uj7tU9.pCMOplmOO(j);
            if (round < AAWjF6fH2) {
                round = AAWjF6fH2;
            }
            if (round <= AAWjF6fH) {
                AAWjF6fH = round;
            }
            pCMOplmOO = AAWjF6fH;
        }
        if (!uj7tU9.ezDzCv6(j) || this.LjzdkTaiR == xX1vbm.AAWjF6fH) {
            int ADIKda = uj7tU9.ADIKda(j);
            int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
            i = ADIKda;
            i2 = HFMOOd6dn;
        } else {
            int round2 = Math.round(uj7tU9.HFMOOd6dn(j) * this.kYyJL6z);
            int ADIKda2 = uj7tU9.ADIKda(j);
            i = uj7tU9.HFMOOd6dn(j);
            if (round2 < ADIKda2) {
                round2 = ADIKda2;
            }
            if (round2 <= i) {
                i = round2;
            }
            i2 = i;
        }
        uOT3x3828 efpUr = udni3or.efpUr(WbezOwy.f6rOkeW(AAWjF6fH, pCMOplmOO, i, i2));
        return fcxfHPJn.Kw4VCW3(efpUr.ADIKda, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new KkLmx(efpUr, 2));
    }
}
