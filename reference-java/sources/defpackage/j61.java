package defpackage;

import java.math.RoundingMode;

/* loaded from: classes2.dex */
public abstract class j61 {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean ezDzCv6(double d) {
        if (PoseTrack_qaKvrPKX.Nz1TwXGk(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(PoseTrack_qaKvrPKX.wG8XtF(d)) <= Math.getExponent(d);
        }
        return false;
    }

    public static boolean f6rOkeW(double d) {
        if (d > 0.0d && PoseTrack_qaKvrPKX.Nz1TwXGk(d)) {
            long wG8XtF = PoseTrack_qaKvrPKX.wG8XtF(d);
            if ((wG8XtF & ((-1) + wG8XtF)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int whjgU(double d) {
        boolean f6rOkeW2;
        RoundingMode roundingMode = RoundingMode.CEILING;
        PoseTrack_ATPsxy9L.HyZdy("x must be positive and finite", d > 0.0d && PoseTrack_qaKvrPKX.Nz1TwXGk(d));
        int exponent = Math.getExponent(d);
        if (Math.getExponent(d) < -1022) {
            return whjgU(d * 4.503599627370496E15d) - 52;
        }
        switch (i61.f6rOkeW[roundingMode.ordinal()]) {
            case 1:
                EffectDef_b7.IexGxNR(f6rOkeW(d));
                return exponent;
            case 2:
                return exponent;
            case 3:
                r2 = !f6rOkeW(d);
                return !r2 ? exponent + 1 : exponent;
            case 4:
                r2 = exponent < 0;
                f6rOkeW2 = f6rOkeW(d);
                r2 &= !f6rOkeW2;
                if (!r2) {
                }
                break;
            case 5:
                r2 = exponent >= 0;
                f6rOkeW2 = f6rOkeW(d);
                r2 &= !f6rOkeW2;
                if (!r2) {
                }
                break;
            case 6:
            case 7:
            case 8:
                double longBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
                if (longBitsToDouble * longBitsToDouble > 2.0d) {
                    r2 = true;
                }
                if (!r2) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }
}
