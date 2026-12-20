package defpackage;

/* loaded from: classes.dex */
public final class dr1Hx5QF implements B0awcJt {
    public final LZbDahwo4 f6rOkeW;

    public dr1Hx5QF(LZbDahwo4 lZbDahwo4) {
        this.f6rOkeW = lZbDahwo4;
    }

    @Override // defpackage.B0awcJt
    public final int ezDzCv6() {
        int i;
        LZbDahwo4 lZbDahwo4 = this.f6rOkeW;
        if (lZbDahwo4.yzolvGg().f6rOkeW.size() == 0) {
            return 0;
        }
        DFY8Tr9 yzolvGg = lZbDahwo4.yzolvGg();
        int l844Z = (int) (yzolvGg.l844Z == m2OfPOg7.ADIKda ? yzolvGg.l844Z() & 4294967295L : yzolvGg.l844Z() >> 32);
        int i2 = lZbDahwo4.yzolvGg().whjgU + lZbDahwo4.yzolvGg().ezDzCv6;
        if (i2 != 0 && (i = l844Z / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.B0awcJt
    public final int f6rOkeW() {
        return this.f6rOkeW.LyrUgTu();
    }

    @Override // defpackage.B0awcJt
    public final int l844Z() {
        return Math.max(0, this.f6rOkeW.l844Z);
    }

    @Override // defpackage.B0awcJt
    public final boolean ul9uLJUM() {
        return !this.f6rOkeW.yzolvGg().f6rOkeW.isEmpty();
    }

    @Override // defpackage.B0awcJt
    public final int whjgU() {
        return Math.min(r1.LyrUgTu() - 1, ((trJvN1QP) BVWVeKmIb.Kw4VCW3(this.f6rOkeW.yzolvGg().f6rOkeW)).f6rOkeW);
    }
}
