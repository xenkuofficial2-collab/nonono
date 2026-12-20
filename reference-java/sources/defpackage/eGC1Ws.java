package defpackage;

/* loaded from: classes2.dex */
public abstract class eGC1Ws {
    public static final EffectDef_bapWYK f6rOkeW;

    static {
        f6rOkeW = (tZL2OfSd.l844Z && tZL2OfSd.ul9uLJUM && !Y4MgIugk.f6rOkeW()) ? new EffectDef_bapWYK(1) : new EffectDef_bapWYK(0);
    }

    public static int ezDzCv6(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static int f6rOkeW(byte[] bArr, int i, int i2) {
        byte Ads_b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (Ads_b > -12) {
                return -1;
            }
            return Ads_b;
        }
        if (i3 == 1) {
            return ezDzCv6(Ads_b, bArr[i]);
        }
        if (i3 == 2) {
            return ul9uLJUM(Ads_b, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    public static int ul9uLJUM(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static int whjgU(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = str.charAt(i);
            if (charAt < 2048) {
                i2 += (127 - charAt) >>> 31;
                i++;
            } else {
                int length2 = str.length();
                int i3 = 0;
                while (i < length2) {
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 2048) {
                        i3 += (127 - charAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i) < 65536) {
                                throw new brBkDarTk(i, length2);
                            }
                            i++;
                        }
                    }
                    i++;
                }
                i2 += i3;
            }
        }
        if (i2 >= length) {
            return i2;
        }
        Analytics_BvM6dqV.l844Z(i2 + 4294967296L);
        return 0;
    }
}
