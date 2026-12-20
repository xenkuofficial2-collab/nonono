package defpackage;

/* loaded from: classes2.dex */
public final class aUnD7T4 implements q9tsaq {
    public final int ezDzCv6;
    public final long f6rOkeW;
    public final f8MnZ[] whjgU;

    public aUnD7T4(long j, f8MnZ[] f8mnzArr, int i) {
        this.f6rOkeW = j;
        this.whjgU = f8mnzArr;
        this.ezDzCv6 = i;
    }

    @Override // defpackage.q9tsaq
    public final long f6rOkeW() {
        return this.f6rOkeW;
    }

    @Override // defpackage.q9tsaq
    public final boolean ul9uLJUM() {
        return true;
    }

    @Override // defpackage.q9tsaq
    public final SpmWKlq whjgU(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int whjgU;
        long j7 = j;
        f8MnZ[] f8mnzArr = this.whjgU;
        int length = f8mnzArr.length;
        kxLVIrq kxlvirq = kxLVIrq.ezDzCv6;
        if (length == 0) {
            return new SpmWKlq(kxlvirq, kxlvirq);
        }
        int i = this.ezDzCv6;
        if (i != -1) {
            V23Y3T v23y3t = f8mnzArr[i].whjgU;
            int f6rOkeW = v23y3t.f6rOkeW(j7);
            if (f6rOkeW == -1) {
                f6rOkeW = v23y3t.whjgU(j7);
            }
            if (f6rOkeW == -1) {
                return new SpmWKlq(kxlvirq, kxlvirq);
            }
            long[] jArr = v23y3t.UgSSdblux;
            long j8 = jArr[f6rOkeW];
            long[] jArr2 = v23y3t.ezDzCv6;
            j2 = jArr2[f6rOkeW];
            if (j8 >= j7 || f6rOkeW >= v23y3t.whjgU - 1 || (whjgU = v23y3t.whjgU(j7)) == -1 || whjgU == f6rOkeW) {
                j5 = -9223372036854775807L;
                j6 = -1;
            } else {
                long j9 = jArr[whjgU];
                j6 = jArr2[whjgU];
                j5 = j9;
            }
            j4 = j6;
            j3 = j5;
            j7 = j8;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -9223372036854775807L;
            j4 = -1;
        }
        long j10 = j2;
        long j11 = j4;
        for (int i2 = 0; i2 < f8mnzArr.length; i2++) {
            if (i2 != i) {
                V23Y3T v23y3t2 = f8mnzArr[i2].whjgU;
                long[] jArr3 = v23y3t2.ezDzCv6;
                int f6rOkeW2 = v23y3t2.f6rOkeW(j7);
                if (f6rOkeW2 == -1) {
                    f6rOkeW2 = v23y3t2.whjgU(j7);
                }
                if (f6rOkeW2 != -1) {
                    j10 = Math.min(jArr3[f6rOkeW2], j10);
                }
                if (j3 != -9223372036854775807L) {
                    int f6rOkeW3 = v23y3t2.f6rOkeW(j3);
                    if (f6rOkeW3 == -1) {
                        f6rOkeW3 = v23y3t2.whjgU(j3);
                    }
                    if (f6rOkeW3 != -1) {
                        j11 = Math.min(jArr3[f6rOkeW3], j11);
                    }
                }
            }
        }
        kxLVIrq kxlvirq2 = new kxLVIrq(j7, j10);
        return j3 == -9223372036854775807L ? new SpmWKlq(kxlvirq2, kxlvirq2) : new SpmWKlq(kxlvirq2, new kxLVIrq(j3, j11));
    }
}
