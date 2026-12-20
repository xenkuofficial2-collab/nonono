package defpackage;

/* loaded from: classes.dex */
public class HjC7Qbc8R {
    public final oCnYhsj ezDzCv6;
    public final oCnYhsj f6rOkeW;
    public final float[] ul9uLJUM;
    public final oCnYhsj whjgU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HjC7Qbc8R(oCnYhsj ocnyhsj, oCnYhsj ocnyhsj2, int i) {
        this(ocnyhsj2, r0, r1, r4);
        float[] fArr;
        oCnYhsj pCMOplmOO = EffectDef_wUzRf.u7AVZt5(ocnyhsj.whjgU, 12884901888L) ? EffectDef_P7QN3tBz.pCMOplmOO(ocnyhsj) : ocnyhsj;
        oCnYhsj pCMOplmOO2 = EffectDef_wUzRf.u7AVZt5(ocnyhsj2.whjgU, 12884901888L) ? EffectDef_P7QN3tBz.pCMOplmOO(ocnyhsj2) : ocnyhsj2;
        float[] fArr2 = EffectDef_r20.HFMOOd6dn;
        if (i == 3) {
            boolean u7AVZt5 = EffectDef_wUzRf.u7AVZt5(ocnyhsj.whjgU, 12884901888L);
            boolean u7AVZt52 = EffectDef_wUzRf.u7AVZt5(ocnyhsj2.whjgU, 12884901888L);
            if ((!u7AVZt5 || !u7AVZt52) && (u7AVZt5 || u7AVZt52)) {
                uWihpkBN uwihpkbn = ((w6CpRf) (u7AVZt5 ? ocnyhsj : ocnyhsj2)).ul9uLJUM;
                float[] f6rOkeW = u7AVZt5 ? uwihpkbn.f6rOkeW() : fArr2;
                fArr2 = u7AVZt52 ? uwihpkbn.f6rOkeW() : fArr2;
                fArr = new float[]{f6rOkeW[0] / fArr2[0], f6rOkeW[1] / fArr2[1], f6rOkeW[2] / fArr2[2]};
            }
        }
        fArr = null;
    }

    public long f6rOkeW(long j) {
        float ADIKda = FLGa5.ADIKda(j);
        float pCMOplmOO = FLGa5.pCMOplmOO(j);
        float UgSSdblux = FLGa5.UgSSdblux(j);
        float l844Z = FLGa5.l844Z(j);
        oCnYhsj ocnyhsj = this.whjgU;
        long ul9uLJUM = ocnyhsj.ul9uLJUM(ADIKda, pCMOplmOO, UgSSdblux);
        float intBitsToFloat = Float.intBitsToFloat((int) (ul9uLJUM >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (ul9uLJUM & 4294967295L));
        float l844Z2 = ocnyhsj.l844Z(ADIKda, pCMOplmOO, UgSSdblux);
        float[] fArr = this.ul9uLJUM;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            l844Z2 *= fArr[2];
        }
        float f = intBitsToFloat;
        float f2 = intBitsToFloat2;
        return this.ezDzCv6.UgSSdblux(f, f2, l844Z2, l844Z, this.f6rOkeW);
    }

    public HjC7Qbc8R(oCnYhsj ocnyhsj, oCnYhsj ocnyhsj2, oCnYhsj ocnyhsj3, float[] fArr) {
        this.f6rOkeW = ocnyhsj;
        this.whjgU = ocnyhsj2;
        this.ezDzCv6 = ocnyhsj3;
        this.ul9uLJUM = fArr;
    }
}
