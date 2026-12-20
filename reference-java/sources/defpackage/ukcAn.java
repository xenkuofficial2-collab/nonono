package defpackage;

/* loaded from: classes.dex */
public abstract class ukcAn {
    public static final Graphics_ucfY3hUbt f6rOkeW;

    static {
        f6rOkeW = (HXfQI.l844Z && HXfQI.ul9uLJUM && !A3ZunM1Ae.f6rOkeW()) ? new Graphics_ucfY3hUbt(1) : new Graphics_ucfY3hUbt(0);
    }

    public static int f6rOkeW(String str) {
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
                                throw new tyKLEWny(i, length2);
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
