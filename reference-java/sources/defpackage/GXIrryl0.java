package defpackage;

/* loaded from: classes.dex */
public final class GXIrryl0 {
    public final long f6rOkeW;

    public /* synthetic */ GXIrryl0(long j) {
        this.f6rOkeW = j;
    }

    public static String AAWjF6fH(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            return "Offset.Unspecified";
        }
        return "Offset(" + EffectDef_q6Jrxn.YjE2wtb2(Float.intBitsToFloat((int) (j >> 32))) + ", " + EffectDef_q6Jrxn.YjE2wtb2(Float.intBitsToFloat((int) (j & 4294967295L))) + ')';
    }

    public static final long ADIKda(long j, float f) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) * f;
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final long HFMOOd6dn(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final float UgSSdblux(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat);
    }

    public static final long ezDzCv6(long j, float f) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / f;
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final /* synthetic */ GXIrryl0 f6rOkeW(long j) {
        return new GXIrryl0(j);
    }

    public static final float l844Z(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (float) Math.sqrt((intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat));
    }

    public static final long pCMOplmOO(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final boolean ul9uLJUM(long j, long j2) {
        return j == j2;
    }

    public static long whjgU(float f, long j, int i) {
        float intBitsToFloat = (i & 1) != 0 ? Float.intBitsToFloat((int) (j >> 32)) : TimelineKeyframeEngine.ezDzCv6;
        if ((i & 2) != 0) {
            f = Float.intBitsToFloat((int) (j & 4294967295L));
        }
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
    }

    public final /* synthetic */ long QVd7WzeM() {
        return this.f6rOkeW;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GXIrryl0) {
            return this.f6rOkeW == ((GXIrryl0) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        return AAWjF6fH(this.f6rOkeW);
    }
}
