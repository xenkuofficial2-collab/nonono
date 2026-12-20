package defpackage;

/* loaded from: classes.dex */
public abstract class IfHYK extends HmzFimK {
    public static Integer JDp16(String str) {
        str.getClass();
        return wDcZsq(10, str);
    }

    public static Long lfEweIeJ(String str) {
        str.getClass();
        return rDKpR1(10, str);
    }

    public static Long rDKpR1(int i, String str) {
        boolean Ads_z;
        str.getClass();
        EffectDef_ahYTF0COw.u7AVZt5(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (EffectDef_kpF3wsvz.rDKpR1(charAt, 48) < 0) {
            Ads_z = true;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                Ads_z = false;
                i2 = 1;
            } else {
                if (charAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i2 = 1;
            }
        } else {
            Ads_z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i2 < length) {
            int digit = Character.digit((int) str.charAt(i2), i);
            if (digit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / i;
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * i;
            long j5 = digit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i2++;
        }
        return Ads_z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }

    public static Integer wDcZsq(int i, String str) {
        boolean Ads_z;
        int i2;
        int i3;
        str.getClass();
        EffectDef_ahYTF0COw.u7AVZt5(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char charAt = str.charAt(0);
        int i5 = -2147483647;
        if (EffectDef_kpF3wsvz.rDKpR1(charAt, 48) < 0) {
            i2 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                Ads_z = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i5 = Integer.MIN_VALUE;
                Ads_z = true;
            }
        } else {
            Ads_z = false;
            i2 = 0;
        }
        int i6 = -59652323;
        while (i2 < length) {
            int digit = Character.digit((int) str.charAt(i2), i);
            if (digit < 0) {
                return null;
            }
            if ((i4 < i6 && (i6 != -59652323 || i4 < (i6 = i5 / i))) || (i3 = i4 * i) < i5 + digit) {
                return null;
            }
            i4 = i3 - digit;
            i2++;
        }
        return Ads_z ? Integer.valueOf(i4) : Integer.valueOf(-i4);
    }
}
