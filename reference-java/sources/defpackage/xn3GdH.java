package defpackage;

/* loaded from: classes.dex */
public final class xn3GdH extends S3wmxV {
    public jD8sJNj kYyJL6z;
    public boolean u7AVZt5;

    @Override // defpackage.S3wmxV, defpackage.iYGErAw52
    public final int CaRhJh1(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return this.kYyJL6z == jD8sJNj.ADIKda ? udni3or.ABtCvv(i) : udni3or.ezDzCv6(i);
    }

    @Override // defpackage.S3wmxV, defpackage.iYGErAw52
    public final int RJNeFuOXC(v9ecn1GaI v9ecn1gai, udNi3OR udni3or, int i) {
        return this.kYyJL6z == jD8sJNj.ADIKda ? udni3or.ABtCvv(i) : udni3or.ezDzCv6(i);
    }

    @Override // defpackage.S3wmxV
    public final long SVzd8(udNi3OR udni3or, long j) {
        int ABtCvv = this.kYyJL6z == jD8sJNj.ADIKda ? udni3or.ABtCvv(uj7tU9.pCMOplmOO(j)) : udni3or.ezDzCv6(uj7tU9.pCMOplmOO(j));
        if (ABtCvv < 0) {
            ABtCvv = 0;
        }
        if (ABtCvv < 0) {
            Fdx0M1wO.f6rOkeW("height must be >= 0");
        }
        return WbezOwy.pCMOplmOO(0, Integer.MAX_VALUE, ABtCvv, ABtCvv);
    }

    @Override // defpackage.S3wmxV
    public final boolean tDwmhV29() {
        return this.u7AVZt5;
    }
}
