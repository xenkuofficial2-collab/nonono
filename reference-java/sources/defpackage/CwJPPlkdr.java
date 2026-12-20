package defpackage;

/* loaded from: classes2.dex */
public abstract class CwJPPlkdr {
    public static final long f6rOkeW = XcKdE5p6S.efpUr;
    public static final /* synthetic */ int whjgU = 0;

    public static final GXIrryl0 f6rOkeW(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float sqrt = (float) Math.sqrt(v9PYFr2V.ezDzCv6(Float.intBitsToFloat(i2), Float.intBitsToFloat(i) * Float.intBitsToFloat(i), i2));
        if (Math.abs(sqrt) > Float.MAX_VALUE || sqrt <= 1.0E-4f) {
            return null;
        }
        float intBitsToFloat = Float.intBitsToFloat(i) / sqrt;
        float intBitsToFloat2 = Float.intBitsToFloat(i2) / sqrt;
        return new GXIrryl0((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
    }
}
