package defpackage;

import java.math.RoundingMode;

/* loaded from: classes2.dex */
public final class v implements q9tsaq {
    public final long ezDzCv6;
    public final u f6rOkeW;
    public final long l844Z;
    public final long ul9uLJUM;
    public final int whjgU;

    public v(u uVar, int i, long j, long j2) {
        this.f6rOkeW = uVar;
        this.whjgU = i;
        this.ezDzCv6 = j;
        long j3 = (j2 - j) / uVar.ezDzCv6;
        this.ul9uLJUM = j3;
        this.l844Z = l844Z(j3);
    }

    @Override // defpackage.q9tsaq
    public final long f6rOkeW() {
        return this.l844Z;
    }

    public final long l844Z(long j) {
        return to0.LjzdkTaiR(j * this.whjgU, 1000000L, this.f6rOkeW.whjgU, RoundingMode.DOWN);
    }

    @Override // defpackage.q9tsaq
    public final boolean ul9uLJUM() {
        return true;
    }

    @Override // defpackage.q9tsaq
    public final SpmWKlq whjgU(long j) {
        long j2 = this.whjgU;
        u uVar = this.f6rOkeW;
        long j3 = (uVar.whjgU * j) / (j2 * 1000000);
        String str = to0.f6rOkeW;
        long j4 = this.ul9uLJUM - 1;
        long max = Math.max(0L, Math.min(j3, j4));
        long j5 = uVar.ezDzCv6;
        long l844Z = l844Z(max);
        long j6 = this.ezDzCv6;
        kxLVIrq kxlvirq = new kxLVIrq(l844Z, (max * j5) + j6);
        if (l844Z >= j || max == j4) {
            return new SpmWKlq(kxlvirq, kxlvirq);
        }
        long j7 = max + 1;
        return new SpmWKlq(kxlvirq, new kxLVIrq(l844Z(j7), (j5 * j7) + j6));
    }
}
