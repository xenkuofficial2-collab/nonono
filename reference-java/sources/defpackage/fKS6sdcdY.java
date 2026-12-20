package defpackage;

/* loaded from: classes.dex */
public abstract class fKS6sdcdY {
    public static final y2rNGlqb f6rOkeW = new y2rNGlqb("SelectionHandleInfo");

    public static final long f6rOkeW(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - 1.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }
}
