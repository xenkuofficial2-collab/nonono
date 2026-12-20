package defpackage;

/* loaded from: classes2.dex */
public final class O07ck5m {
    public final double ezDzCv6;
    public final int[] f6rOkeW;
    public final double ul9uLJUM;
    public final double whjgU;

    public O07ck5m(int[] iArr, q6SFg92 q6sfg92) {
        this.f6rOkeW = iArr;
        this.whjgU = (Math.pow(f6rOkeW(q6sfg92.LyrUgTu), 1.5d) * 0.3d) + 0.005d;
        double pow = ((Math.pow(f6rOkeW(q6sfg92.yzolvGg), 1.5d) * 3.6d) + 0.4d) * 6.283185307179586d;
        double d = p8Rgwf.ezDzCv6;
        double d2 = pow * d;
        this.ezDzCv6 = d2 * d2;
        double d3 = d * 15.707963267948966d;
        this.ul9uLJUM = d3 * d3 * f6rOkeW(q6sfg92.wZgCypW);
    }

    public static double f6rOkeW(float f) {
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return EffectDef_p54LN8d.lfEweIeJ(f / 100.0d, 0.0d, 1.0d);
        }
        return 0.0d;
    }
}
