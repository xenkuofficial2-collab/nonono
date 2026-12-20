package defpackage;

/* loaded from: classes2.dex */
public class jv67WtL implements q9tsaq {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final long whjgU;

    public jv67WtL(long j, long j2) {
        this.f6rOkeW = 1;
        this.whjgU = j;
        kxLVIrq kxlvirq = j2 == 0 ? kxLVIrq.ezDzCv6 : new kxLVIrq(0L, j2);
        this.ezDzCv6 = new SpmWKlq(kxlvirq, kxlvirq);
    }

    @Override // defpackage.q9tsaq
    public final long f6rOkeW() {
        switch (this.f6rOkeW) {
        }
        return this.whjgU;
    }

    @Override // defpackage.q9tsaq
    public final boolean ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // defpackage.q9tsaq
    public final SpmWKlq whjgU(long j) {
        int i = this.f6rOkeW;
        int i2 = 1;
        Object obj = this.ezDzCv6;
        switch (i) {
            case 0:
                mezNKc meznkc = (mezNKc) obj;
                AssetMgmt_rZXh6A5 rzxh6a5 = meznkc.QVd7WzeM;
                rzxh6a5.getClass();
                String str = to0.f6rOkeW;
                long max = Math.max(0L, Math.min((meznkc.l844Z * j) / 1000000, meznkc.AAWjF6fH - 1));
                long[] jArr = (long[]) rzxh6a5.ADIKda;
                int rj2oTU = to0.rj2oTU(jArr, max, false);
                long j2 = rj2oTU == -1 ? 0L : jArr[rj2oTU];
                long[] jArr2 = (long[]) rzxh6a5.AAWjF6fH;
                long j3 = rj2oTU != -1 ? jArr2[rj2oTU] : 0L;
                int i3 = meznkc.l844Z;
                long j4 = (j2 * 1000000) / i3;
                long j5 = this.whjgU;
                kxLVIrq kxlvirq = new kxLVIrq(j4, j3 + j5);
                if (j4 == j || rj2oTU == jArr.length - 1) {
                    return new SpmWKlq(kxlvirq, kxlvirq);
                }
                int i4 = rj2oTU + 1;
                return new SpmWKlq(kxlvirq, new kxLVIrq((jArr[i4] * 1000000) / i3, j5 + jArr2[i4]));
            case 1:
                return (SpmWKlq) obj;
            default:
                b03SXMW b03sxmw = (b03SXMW) obj;
                SpmWKlq f6rOkeW = b03sxmw.ADIKda[0].f6rOkeW(j);
                while (true) {
                    txDMM36d[] txdmm36dArr = b03sxmw.ADIKda;
                    if (i2 >= txdmm36dArr.length) {
                        return f6rOkeW;
                    }
                    SpmWKlq f6rOkeW2 = txdmm36dArr[i2].f6rOkeW(j);
                    if (f6rOkeW2.f6rOkeW.whjgU < f6rOkeW.f6rOkeW.whjgU) {
                        f6rOkeW = f6rOkeW2;
                    }
                    i2++;
                }
        }
    }

    public /* synthetic */ jv67WtL(Object obj, long j, int i) {
        this.f6rOkeW = i;
        this.ezDzCv6 = obj;
        this.whjgU = j;
    }
}
