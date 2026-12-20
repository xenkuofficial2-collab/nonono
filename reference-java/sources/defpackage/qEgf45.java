package defpackage;

/* loaded from: classes.dex */
public final class qEgf45 extends WPeoRG implements iYGErAw52 {
    public float LjzdkTaiR;
    public boolean efpUr;
    public float kYyJL6z;
    public float nccOKIk2y;
    public float u7AVZt5;

    @Override // defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        long SVzd8 = SVzd8(v9ecn1gai);
        if (uj7tU9.l844Z(SVzd8)) {
            return uj7tU9.HFMOOd6dn(SVzd8);
        }
        if (!this.efpUr) {
            i = WbezOwy.HFMOOd6dn(i, SVzd8);
        }
        return WbezOwy.UgSSdblux(udni3or.ezDzCv6(i), SVzd8);
    }

    @Override // defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        long SVzd8 = SVzd8(v9ecn1gai);
        if (uj7tU9.l844Z(SVzd8)) {
            return uj7tU9.HFMOOd6dn(SVzd8);
        }
        if (!this.efpUr) {
            i = WbezOwy.HFMOOd6dn(i, SVzd8);
        }
        return WbezOwy.UgSSdblux(udni3or.ABtCvv(i), SVzd8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (r4 != Integer.MAX_VALUE) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long SVzd8(FcxfHPJn fcxfHPJn) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (Float.isNaN(this.u7AVZt5)) {
            i = Integer.MAX_VALUE;
        } else {
            i = fcxfHPJn.tbvUv(this.u7AVZt5);
            if (i < 0) {
                i = 0;
            }
        }
        if (Float.isNaN(this.nccOKIk2y)) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = fcxfHPJn.tbvUv(this.nccOKIk2y);
            if (i2 < 0) {
                i2 = 0;
            }
        }
        if (!Float.isNaN(this.LjzdkTaiR)) {
            i3 = fcxfHPJn.tbvUv(this.LjzdkTaiR);
            if (i3 < 0) {
                i3 = 0;
            }
            if (i3 > i) {
                i3 = i;
            }
        }
        i3 = 0;
        if (!Float.isNaN(this.kYyJL6z)) {
            int tbvUv = fcxfHPJn.tbvUv(this.kYyJL6z);
            if (tbvUv < 0) {
                tbvUv = 0;
            }
            if (tbvUv > i2) {
                tbvUv = i2;
            }
            if (tbvUv != Integer.MAX_VALUE) {
                i4 = tbvUv;
            }
        }
        return WbezOwy.f6rOkeW(i3, i, i4, i2);
    }

    @Override // defpackage.iYGErAw52
    public final int UgSSdblux(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        long SVzd8 = SVzd8(v9ecn1gai);
        if (uj7tU9.UgSSdblux(SVzd8)) {
            return uj7tU9.pCMOplmOO(SVzd8);
        }
        if (!this.efpUr) {
            i = WbezOwy.UgSSdblux(i, SVzd8);
        }
        return WbezOwy.HFMOOd6dn(udni3or.qLct9R1Ik(i), SVzd8);
    }

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        int AAWjF6fH;
        int pCMOplmOO;
        int ADIKda;
        int HFMOOd6dn;
        long f6rOkeW;
        long SVzd8 = SVzd8(fcxfHPJn);
        if (this.efpUr) {
            f6rOkeW = WbezOwy.l844Z(j, SVzd8);
        } else {
            if (Float.isNaN(this.LjzdkTaiR)) {
                AAWjF6fH = uj7tU9.AAWjF6fH(j);
                int pCMOplmOO2 = uj7tU9.pCMOplmOO(SVzd8);
                if (AAWjF6fH > pCMOplmOO2) {
                    AAWjF6fH = pCMOplmOO2;
                }
            } else {
                AAWjF6fH = uj7tU9.AAWjF6fH(SVzd8);
            }
            if (Float.isNaN(this.u7AVZt5)) {
                pCMOplmOO = uj7tU9.pCMOplmOO(j);
                int AAWjF6fH2 = uj7tU9.AAWjF6fH(SVzd8);
                if (pCMOplmOO < AAWjF6fH2) {
                    pCMOplmOO = AAWjF6fH2;
                }
            } else {
                pCMOplmOO = uj7tU9.pCMOplmOO(SVzd8);
            }
            if (Float.isNaN(this.kYyJL6z)) {
                ADIKda = uj7tU9.ADIKda(j);
                int HFMOOd6dn2 = uj7tU9.HFMOOd6dn(SVzd8);
                if (ADIKda > HFMOOd6dn2) {
                    ADIKda = HFMOOd6dn2;
                }
            } else {
                ADIKda = uj7tU9.ADIKda(SVzd8);
            }
            if (Float.isNaN(this.nccOKIk2y)) {
                HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
                int ADIKda2 = uj7tU9.ADIKda(SVzd8);
                if (HFMOOd6dn < ADIKda2) {
                    HFMOOd6dn = ADIKda2;
                }
            } else {
                HFMOOd6dn = uj7tU9.HFMOOd6dn(SVzd8);
            }
            f6rOkeW = WbezOwy.f6rOkeW(AAWjF6fH, pCMOplmOO, ADIKda, HFMOOd6dn);
        }
        uOT3x3828 efpUr = udni3or.efpUr(f6rOkeW);
        return fcxfHPJn.Kw4VCW3(efpUr.ADIKda, efpUr.AAWjF6fH, LQieKsISC.ADIKda, new KkLmx(efpUr, 5));
    }

    @Override // defpackage.iYGErAw52
    public final int y5Wb1RRUB(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        long SVzd8 = SVzd8(v9ecn1gai);
        if (uj7tU9.UgSSdblux(SVzd8)) {
            return uj7tU9.pCMOplmOO(SVzd8);
        }
        if (!this.efpUr) {
            i = WbezOwy.UgSSdblux(i, SVzd8);
        }
        return WbezOwy.HFMOOd6dn(udni3or.VqSO4Lt(i), SVzd8);
    }
}
