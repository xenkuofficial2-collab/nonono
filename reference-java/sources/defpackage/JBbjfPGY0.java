package defpackage;

/* loaded from: classes2.dex */
public abstract class JBbjfPGY0 {
    public static final RqOq5ph ADIKda;

    static {
        Integer num = MMpbka7.f6rOkeW;
        ADIKda = (num == null || num.intValue() >= 34) ? new q4IDdh() : new cUAVh();
    }

    public int ezDzCv6(int i, int i2) {
        int whjgU;
        int i3;
        int i4;
        if (i2 <= i) {
            throw new IllegalArgumentException(("Random range Net_is empty: [" + Integer.valueOf(i) + ", " + Integer.valueOf(i2) + ").").toString());
        }
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i4 = f6rOkeW(31 - Integer.numberOfLeadingZeros(i5));
            } else {
                do {
                    whjgU = whjgU() >>> 1;
                    i3 = whjgU % i5;
                } while ((i5 - 1) + (whjgU - i3) < 0);
                i4 = i3;
            }
            return i + i4;
        }
        while (true) {
            int whjgU2 = whjgU();
            if (i <= whjgU2 && whjgU2 < i2) {
                return whjgU2;
            }
        }
    }

    public abstract int f6rOkeW(int i);

    public abstract int whjgU();
}
