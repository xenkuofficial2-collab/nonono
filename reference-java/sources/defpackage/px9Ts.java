package defpackage;

/* loaded from: classes.dex */
public abstract class px9Ts {
    public static final long f6rOkeW = EffectDef_swMCD5Wa.kYyJL6z(14);

    public static final long f6rOkeW(long j, long j2) {
        if (!zqRE0.ul9uLJUM(j2)) {
            throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) zqRE0.l844Z(j2)) + '.');
        }
        if (zqRE0.ul9uLJUM(j)) {
            throw new IllegalStateException("Cannot convert Em to Px when style.fontSize Net_is Em (" + ((Object) zqRE0.l844Z(j2)) + "). Please declare the style.fontSize with Sp units instead.");
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float ezDzCv6 = zqRE0.ezDzCv6(j2);
            EffectDef_swMCD5Wa.rj2oTU(j);
            return EffectDef_swMCD5Wa.efpUr(j3, zqRE0.ezDzCv6(j) * ezDzCv6);
        }
        float ezDzCv62 = zqRE0.ezDzCv6(j2);
        long j4 = f6rOkeW;
        EffectDef_swMCD5Wa.rj2oTU(j4);
        return EffectDef_swMCD5Wa.efpUr(1095216660480L & j4, zqRE0.ezDzCv6(j4) * ezDzCv62);
    }
}
