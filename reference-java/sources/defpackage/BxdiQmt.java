package defpackage;

/* loaded from: classes.dex */
public final class BxdiQmt {
    public final float UgSSdblux;
    public final OYFP5 ezDzCv6;
    public final long f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final OYFP5 whjgU;

    public BxdiQmt(m9fuUr m9fuur, float f, float f2, float f3, float f4, long j, float f5, xIoW1C xiow1c) {
        m9fuur.getClass();
        this.f6rOkeW = j;
        OYFP5 oyfp5 = new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur, f, f2));
        this.whjgU = oyfp5;
        this.ezDzCv6 = oyfp5.f6rOkeW();
        this.ul9uLJUM = EffectDef_a21.vnhhF08tq((int) f3, (int) f4, xiow1c) * f5;
        this.l844Z = f3 / 2.0f;
        this.UgSSdblux = f4 / 2.0f;
    }

    public final GXIrryl0 ezDzCv6(long j) {
        OYFP5 oyfp5 = this.ezDzCv6;
        if (oyfp5 == null) {
            return null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - this.l844Z;
        long j2 = this.f6rOkeW;
        float intBitsToFloat2 = intBitsToFloat - Float.intBitsToFloat((int) (j2 >> 32));
        float f = this.ul9uLJUM;
        return new GXIrryl0(oyfp5.whjgU(intBitsToFloat2 / f, ((Float.intBitsToFloat((int) (j & 4294967295L)) - this.UgSSdblux) - Float.intBitsToFloat((int) (j2 & 4294967295L))) / f));
    }

    public final long f6rOkeW(long j) {
        long whjgU = this.whjgU.whjgU(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        long j2 = this.f6rOkeW;
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) + this.l844Z;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (whjgU >> 32));
        float f = this.ul9uLJUM;
        float f2 = (intBitsToFloat2 * f) + intBitsToFloat;
        float intBitsToFloat3 = (Float.intBitsToFloat((int) (whjgU & 4294967295L)) * f) + Float.intBitsToFloat((int) (j2 & 4294967295L)) + this.UgSSdblux;
        return (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
    }

    public final float whjgU() {
        long f6rOkeW = f6rOkeW(0L);
        float max = Math.max(GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(f6rOkeW((Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), f6rOkeW)), GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(f6rOkeW((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L)), f6rOkeW)));
        if (max < 1.0E-4f) {
            return 1.0E-4f;
        }
        return max;
    }
}
