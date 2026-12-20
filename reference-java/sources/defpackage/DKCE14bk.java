package defpackage;

/* loaded from: classes2.dex */
public final class DKCE14bk implements nLLrn971 {
    public final float f6rOkeW;

    public DKCE14bk(float f) {
        this.f6rOkeW = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DKCE14bk) && Float.compare(this.f6rOkeW, ((DKCE14bk) obj).f6rOkeW) == 0 && Float.compare(-1.0f, -1.0f) == 0;
    }

    @Override // defpackage.nLLrn971
    public final long f6rOkeW(long j, long j2, bf7HG bf7hg) {
        long j3 = ((((int) (j2 >> 32)) - ((int) (j >> 32))) << 32) | ((((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) & 4294967295L);
        float f = (1.0f + this.f6rOkeW) * (((int) (j3 >> 32)) / 2.0f);
        float f2 = (((int) (j3 & 4294967295L)) / 2.0f) * TimelineKeyframeEngine.ezDzCv6;
        return (Math.round(f2) & 4294967295L) | (Math.round(f) << 32);
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f6rOkeW) * 31);
    }

    public final String toString() {
        return H6OWkXZ5h.v1apS(new StringBuilder("BiasAbsoluteAlignment(horizontalBias="), this.f6rOkeW, ", verticalBias=-1.0)");
    }
}
