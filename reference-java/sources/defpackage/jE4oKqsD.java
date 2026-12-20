package defpackage;

/* loaded from: classes2.dex */
public final class jE4oKqsD implements yVQjpX, q9tsaq {
    public final long ADIKda;
    public final boolean HFMOOd6dn;
    public final long UgSSdblux;
    public final int ezDzCv6;
    public final long f6rOkeW;
    public final int l844Z;
    public final long pCMOplmOO;
    public final long ul9uLJUM;
    public final long whjgU;

    public jE4oKqsD(long j, long j2, int i, int i2, boolean Ads_z, long j3) {
        long max;
        this.f6rOkeW = j;
        this.whjgU = j2;
        this.ezDzCv6 = i2 == -1 ? 1 : i2;
        this.l844Z = i;
        this.HFMOOd6dn = Ads_z;
        if (j == -1) {
            this.ul9uLJUM = -1L;
            max = -9223372036854775807L;
        } else {
            long j4 = j - j2;
            this.ul9uLJUM = j4;
            max = (Math.max(0L, j4) * 8000000) / i;
        }
        this.UgSSdblux = max;
        this.pCMOplmOO = j3;
        this.ADIKda = j == -1 ? -1L : j;
    }

    @Override // defpackage.yVQjpX
    public final int ADIKda() {
        return this.l844Z;
    }

    @Override // defpackage.yVQjpX
    public final long ezDzCv6(long j) {
        return (Math.max(0L, j - this.whjgU) * 8000000) / this.l844Z;
    }

    @Override // defpackage.q9tsaq
    public final long f6rOkeW() {
        long j = this.pCMOplmOO;
        return j != -9223372036854775807L ? j : this.UgSSdblux;
    }

    @Override // defpackage.yVQjpX
    public final long pCMOplmOO() {
        return this.ADIKda;
    }

    @Override // defpackage.q9tsaq
    public final boolean ul9uLJUM() {
        return this.ul9uLJUM != -1;
    }

    @Override // defpackage.q9tsaq
    public final SpmWKlq whjgU(long j) {
        long j2 = this.pCMOplmOO;
        int i = this.l844Z;
        int i2 = this.ezDzCv6;
        long j3 = this.whjgU;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j4 = this.ADIKda;
            if (j4 != -1) {
                long j5 = i2;
                kxLVIrq kxlvirq = new kxLVIrq(Math.max(0L, j2 - ((Math.max(0L, (j5 + j3) - j3) * 8000000) / i)), Math.max(j3, j4 - j5));
                return new SpmWKlq(kxlvirq, kxlvirq);
            }
        }
        long j6 = this.ul9uLJUM;
        if (j6 == -1) {
            kxLVIrq kxlvirq2 = new kxLVIrq(0L, j3);
            return new SpmWKlq(kxlvirq2, kxlvirq2);
        }
        long j7 = i2;
        long j8 = (((i * j) / 8000000) / j7) * j7;
        if (j6 != -1) {
            j8 = Math.min(j8, j6 - j7);
        }
        long max = Math.max(j8, 0L) + j3;
        long max2 = (Math.max(0L, max - j3) * 8000000) / i;
        kxLVIrq kxlvirq3 = new kxLVIrq(max2, max);
        if (j6 != -1 && max2 < j) {
            long j9 = max + j7;
            if (j9 < this.f6rOkeW) {
                return new SpmWKlq(kxlvirq3, new kxLVIrq((Math.max(0L, j9 - j3) * 8000000) / i, j9));
            }
        }
        return new SpmWKlq(kxlvirq3, kxlvirq3);
    }

    @Override // defpackage.q9tsaq
    public final boolean yzolvGg() {
        return this.HFMOOd6dn;
    }
}
