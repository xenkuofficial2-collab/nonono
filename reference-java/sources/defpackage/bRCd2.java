package defpackage;

/* loaded from: classes.dex */
public final class bRCd2 extends WPeoRG implements iYGErAw52 {
    public float LjzdkTaiR;
    public float kYyJL6z;

    @Override // defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        int ezDzCv6 = udni3or.ezDzCv6(i);
        int tbvUv = !Float.isNaN(this.kYyJL6z) ? v9ecn1gai.tbvUv(this.kYyJL6z) : 0;
        return ezDzCv6 < tbvUv ? tbvUv : ezDzCv6;
    }

    @Override // defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        int ABtCvv = udni3or.ABtCvv(i);
        int tbvUv = !Float.isNaN(this.kYyJL6z) ? v9ecn1gai.tbvUv(this.kYyJL6z) : 0;
        return ABtCvv < tbvUv ? tbvUv : ABtCvv;
    }

    @Override // defpackage.iYGErAw52
    public final int UgSSdblux(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        int qLct9R1Ik = udni3or.qLct9R1Ik(i);
        int tbvUv = !Float.isNaN(this.LjzdkTaiR) ? v9ecn1gai.tbvUv(this.LjzdkTaiR) : 0;
        return qLct9R1Ik < tbvUv ? tbvUv : qLct9R1Ik;
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        int AAWjF6fH;
        int ADIKda;
        if (Float.isNaN(this.LjzdkTaiR) || uj7tU9.AAWjF6fH(j) != 0) {
            AAWjF6fH = uj7tU9.AAWjF6fH(j);
        } else {
            int tbvUv = fcxfHPJn.tbvUv(this.LjzdkTaiR);
            AAWjF6fH = uj7tU9.pCMOplmOO(j);
            if (tbvUv < 0) {
                tbvUv = 0;
            }
            if (tbvUv <= AAWjF6fH) {
                AAWjF6fH = tbvUv;
            }
        }
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        if (Float.isNaN(this.kYyJL6z) || uj7tU9.ADIKda(j) != 0) {
            ADIKda = uj7tU9.ADIKda(j);
        } else {
            int tbvUv2 = fcxfHPJn.tbvUv(this.kYyJL6z);
            ADIKda = uj7tU9.HFMOOd6dn(j);
            int i = tbvUv2 >= 0 ? tbvUv2 : 0;
            if (i <= ADIKda) {
                ADIKda = i;
            }
        }
        uOT3x3828 efpUr = udni3or.efpUr(WbezOwy.f6rOkeW(AAWjF6fH, pCMOplmOO, ADIKda, uj7tU9.HFMOOd6dn(j)));
        return fcxfHPJn.Kw4VCW3(efpUr.ADIKda, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new KkLmx(efpUr, 11));
    }

    @Override // defpackage.iYGErAw52
    public final int y5Wb1RRUB(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        int VqSO4Lt = udni3or.VqSO4Lt(i);
        int tbvUv = !Float.isNaN(this.LjzdkTaiR) ? v9ecn1gai.tbvUv(this.LjzdkTaiR) : 0;
        return VqSO4Lt < tbvUv ? tbvUv : VqSO4Lt;
    }
}
