package defpackage;

/* loaded from: classes.dex */
public final class qHB1ilMGT {
    public final OYFP5 UgSSdblux;
    public final float ezDzCv6;
    public final long f6rOkeW;
    public final OYFP5 l844Z;
    public final BpwpezWGZ ul9uLJUM;
    public final long whjgU;

    public qHB1ilMGT(m9fuUr m9fuur, float f, float f2, long j, long j2, float f3, BpwpezWGZ bpwpezWGZ) {
        m9fuur.getClass();
        this.f6rOkeW = j;
        this.whjgU = j2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = bpwpezWGZ;
        OYFP5 oyfp5 = new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur, f, f2));
        this.l844Z = oyfp5;
        this.UgSSdblux = oyfp5.f6rOkeW();
    }

    public final long ezDzCv6(float f, float f2) {
        BpwpezWGZ bpwpezWGZ = this.ul9uLJUM;
        return bpwpezWGZ != null ? bpwpezWGZ.f6rOkeW(f, f2) : this.l844Z.whjgU(f, f2);
    }

    public final GXIrryl0 f6rOkeW(long j) {
        BpwpezWGZ bpwpezWGZ = this.ul9uLJUM;
        if (bpwpezWGZ == null) {
            OYFP5 oyfp5 = this.UgSSdblux;
            if (oyfp5 != null) {
                return new GXIrryl0(oyfp5.whjgU(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))));
            }
            return null;
        }
        GXIrryl0 whjgU = BpwpezWGZ.whjgU(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), bpwpezWGZ.ul9uLJUM);
        if (whjgU == null) {
            return null;
        }
        long j2 = whjgU.f6rOkeW;
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * bpwpezWGZ.f6rOkeW;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * bpwpezWGZ.whjgU;
        return new GXIrryl0((Float.floatToRawIntBits(intBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat2)));
    }

    public final long l844Z(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        long j2 = this.f6rOkeW;
        float intBitsToFloat2 = intBitsToFloat - Float.intBitsToFloat((int) (j2 >> 32));
        long j3 = this.whjgU;
        float intBitsToFloat3 = intBitsToFloat2 - Float.intBitsToFloat((int) (j3 >> 32));
        float f = this.ezDzCv6;
        float intBitsToFloat4 = ((Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L))) - Float.intBitsToFloat((int) (j3 & 4294967295L))) / f;
        return (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 / f) << 32);
    }

    public final long ul9uLJUM(float f, float f2) {
        return whjgU(ezDzCv6(f, f2));
    }

    public final long whjgU(long j) {
        long j2 = this.f6rOkeW;
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        long j3 = this.whjgU;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 >> 32)) + intBitsToFloat;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float f = this.ezDzCv6;
        float intBitsToFloat4 = (Float.intBitsToFloat((int) (j & 4294967295L)) * f) + Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits((intBitsToFloat3 * f) + intBitsToFloat2) << 32);
    }
}
