package defpackage;

import java.math.RoundingMode;
import java.util.Arrays;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class z51 {
    public final boolean ADIKda;
    public final byte[] HFMOOd6dn;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final int l844Z;
    public final boolean[] pCMOplmOO;
    public final int ul9uLJUM;
    public final char[] whjgU;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067 A[LOOP:0: B:13:0x0063->B:15:0x0067, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z51(String str, char[] cArr, byte[] bArr, boolean Ads_z) {
        int numberOfLeadingZeros;
        this.f6rOkeW = str;
        cArr.getClass();
        this.whjgU = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length <= 0) {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
            switch (k61.f6rOkeW[roundingMode.ordinal()]) {
                case 1:
                    EffectDef_b7.IexGxNR(((length + (-1)) & length) == 0);
                case 2:
                case 3:
                    numberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                    this.ul9uLJUM = numberOfLeadingZeros;
                    int numberOfTrailingZeros = Integer.numberOfTrailingZeros(numberOfLeadingZeros);
                    int i = 1 << (3 - numberOfTrailingZeros);
                    this.l844Z = i;
                    this.UgSSdblux = numberOfLeadingZeros >> numberOfTrailingZeros;
                    this.ezDzCv6 = length - 1;
                    this.HFMOOd6dn = bArr;
                    boolean[] zArr = new boolean[i];
                    for (int i2 = 0; i2 < this.UgSSdblux; i2++) {
                        int i3 = this.ul9uLJUM;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[EffectDef_s4NUsDJA4.O6GpiiET(i2 * 8, i3)] = true;
                    }
                    this.pCMOplmOO = zArr;
                    this.ADIKda = Ads_z;
                    return;
                case 4:
                case 5:
                    numberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                    this.ul9uLJUM = numberOfLeadingZeros;
                    int numberOfTrailingZeros2 = Integer.numberOfTrailingZeros(numberOfLeadingZeros);
                    int i4 = 1 << (3 - numberOfTrailingZeros2);
                    this.l844Z = i4;
                    this.UgSSdblux = numberOfLeadingZeros >> numberOfTrailingZeros2;
                    this.ezDzCv6 = length - 1;
                    this.HFMOOd6dn = bArr;
                    boolean[] zArr2 = new boolean[i4];
                    while (i2 < this.UgSSdblux) {
                    }
                    this.pCMOplmOO = zArr2;
                    this.ADIKda = Ads_z;
                    return;
                case 6:
                case 7:
                case 8:
                    int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                    numberOfLeadingZeros = (31 - numberOfLeadingZeros2) + ((((-1257966797) >>> numberOfLeadingZeros2) - length) >>> 31);
                    this.ul9uLJUM = numberOfLeadingZeros;
                    int numberOfTrailingZeros22 = Integer.numberOfTrailingZeros(numberOfLeadingZeros);
                    int i42 = 1 << (3 - numberOfTrailingZeros22);
                    this.l844Z = i42;
                    this.UgSSdblux = numberOfLeadingZeros >> numberOfTrailingZeros22;
                    this.ezDzCv6 = length - 1;
                    this.HFMOOd6dn = bArr;
                    boolean[] zArr22 = new boolean[i42];
                    while (i2 < this.UgSSdblux) {
                    }
                    this.pCMOplmOO = zArr22;
                    this.ADIKda = Ads_z;
                    return;
                default:
                    throw new AssertionError();
            }
        } catch (ArithmeticException e) {
            int length2 = cArr.length;
            throw new IllegalArgumentException(H6OWkXZ5h.wZgCypW("Illegal alphabet length ", length2, new StringBuilder(String.valueOf(length2).length() + 24)), e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z51)) {
            return false;
        }
        z51 z51Var = (z51) obj;
        return this.ADIKda == z51Var.ADIKda && Arrays.equals(this.whjgU, z51Var.whjgU);
    }

    public final int f6rOkeW(char c) {
        if (c > 127) {
            throw new c61("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        byte Ads_b = this.HFMOOd6dn[c];
        if (Ads_b != -1) {
            return Ads_b;
        }
        if (c <= ' ' || c == 127) {
            throw new c61("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        throw new c61(lwH0w.K9OlLG(new StringBuilder(String.valueOf(c).length() + 24), "Unrecognized character: ", c));
    }

    public final int hashCode() {
        return Arrays.hashCode(this.whjgU) + (true != this.ADIKda ? 1237 : 1231);
    }

    public final String toString() {
        return this.f6rOkeW;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z51(String str, char[] cArr) {
        this(str, cArr, r1, false);
        byte[] bArr = new byte[Token.CATCH];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 128) {
                if (bArr[c] == -1) {
                    bArr[c] = (byte) i;
                } else {
                    Analytics_hLre3N.wZgCypW(PoseTrack_uoUWWh.LjzdkTaiR("Duplicate character: %s", Character.valueOf(c)));
                    throw null;
                }
            } else {
                Analytics_hLre3N.wZgCypW(PoseTrack_uoUWWh.LjzdkTaiR("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
        }
    }
}
