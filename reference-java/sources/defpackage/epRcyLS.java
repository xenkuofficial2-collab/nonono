package defpackage;

/* loaded from: classes.dex */
public final class epRcyLS {
    public final long UgSSdblux;
    public final long ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final float l844Z;
    public final long ul9uLJUM;
    public final yuVIJjIt whjgU;

    public epRcyLS(yuVIJjIt yuvijjit, long j, long j2, xIoW1C xiow1c, float f, long j3, int i) {
        this.f6rOkeW = i;
        switch (i) {
            case 1:
                yuvijjit.getClass();
                xiow1c.getClass();
                this.whjgU = yuvijjit;
                this.ezDzCv6 = j;
                this.ul9uLJUM = j3;
                int i2 = (int) (j2 >> 32);
                int i3 = (int) (j2 & 4294967295L);
                this.l844Z = Math.min(Float.intBitsToFloat(i2) / xiow1c.f6rOkeW, Float.intBitsToFloat(i3) / xiow1c.whjgU) * f;
                float intBitsToFloat = Float.intBitsToFloat(i2) / 2.0f;
                float intBitsToFloat2 = Float.intBitsToFloat(i3) / 2.0f;
                this.UgSSdblux = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
                break;
            default:
                yuvijjit.getClass();
                xiow1c.getClass();
                this.whjgU = yuvijjit;
                this.ezDzCv6 = j;
                this.ul9uLJUM = j3;
                int i4 = (int) (j2 >> 32);
                int i5 = (int) (j2 & 4294967295L);
                this.l844Z = Math.min(Float.intBitsToFloat(i4) / xiow1c.f6rOkeW, Float.intBitsToFloat(i5) / xiow1c.whjgU) * f;
                float intBitsToFloat3 = Float.intBitsToFloat(i4) / 2.0f;
                float intBitsToFloat4 = Float.intBitsToFloat(i5) / 2.0f;
                this.UgSSdblux = (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32);
                break;
        }
    }

    public final GXIrryl0 f6rOkeW(long j) {
        int i = this.f6rOkeW;
        yuVIJjIt yuvijjit = this.whjgU;
        float f = this.l844Z;
        long j2 = this.ul9uLJUM;
        long j3 = this.UgSSdblux;
        long j4 = this.ezDzCv6;
        switch (i) {
            case 0:
                GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX(GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(GXIrryl0.HFMOOd6dn(j, j3), j2), f), yuvijjit.whjgU);
                if (vm8bbaTX == null) {
                    return null;
                }
                long j5 = vm8bbaTX.f6rOkeW;
                float intBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) * Float.intBitsToFloat((int) (j5 >> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L)) * Float.intBitsToFloat((int) (j5 & 4294967295L));
                return new GXIrryl0((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
            default:
                GXIrryl0 vm8bbaTX2 = EffectDef_gFtJR2g0.vm8bbaTX(GXIrryl0.ezDzCv6(GXIrryl0.HFMOOd6dn(GXIrryl0.HFMOOd6dn(j, j3), j2), f), yuvijjit.whjgU);
                if (vm8bbaTX2 == null) {
                    return null;
                }
                long j6 = vm8bbaTX2.f6rOkeW;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32)) * Float.intBitsToFloat((int) (j6 >> 32));
                float intBitsToFloat4 = Float.intBitsToFloat((int) (j4 & 4294967295L)) * Float.intBitsToFloat((int) (j6 & 4294967295L));
                return new GXIrryl0((Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32));
        }
    }

    public final GXIrryl0 whjgU(float f, float f2) {
        int i = this.f6rOkeW;
        long j = this.ul9uLJUM;
        long j2 = this.UgSSdblux;
        float f3 = this.l844Z;
        long j3 = this.ezDzCv6;
        yuVIJjIt yuvijjit = this.whjgU;
        switch (i) {
            case 0:
                float intBitsToFloat = f / Float.intBitsToFloat((int) (j3 >> 32));
                float intBitsToFloat2 = f2 / Float.intBitsToFloat((int) (j3 & 4294967295L));
                GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((4294967295L & Float.floatToRawIntBits(intBitsToFloat2)) | (Float.floatToRawIntBits(intBitsToFloat) << 32), yuvijjit.f6rOkeW);
                if (vm8bbaTX != null) {
                    return new GXIrryl0(GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(GXIrryl0.ADIKda(vm8bbaTX.f6rOkeW, f3), j2), j));
                }
                return null;
            default:
                float intBitsToFloat3 = f / Float.intBitsToFloat((int) (j3 >> 32));
                float intBitsToFloat4 = f2 / Float.intBitsToFloat((int) (j3 & 4294967295L));
                GXIrryl0 vm8bbaTX2 = EffectDef_gFtJR2g0.vm8bbaTX((4294967295L & Float.floatToRawIntBits(intBitsToFloat4)) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), yuvijjit.f6rOkeW);
                if (vm8bbaTX2 != null) {
                    return new GXIrryl0(GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(GXIrryl0.ADIKda(vm8bbaTX2.f6rOkeW, f3), j2), j));
                }
                return null;
        }
    }
}
