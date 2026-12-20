package defpackage;

/* loaded from: classes.dex */
public final class uj7tU9 {
    public final long f6rOkeW;

    public /* synthetic */ uj7tU9(long j) {
        this.f6rOkeW = j;
    }

    public static final int AAWjF6fH(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> 2)) & ((1 << H6OWkXZ5h.l844Z((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1);
    }

    public static final int ADIKda(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return ((int) (j >> (i2 + 15))) & ((1 << (18 - i2)) - 1);
    }

    public static final int HFMOOd6dn(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = ((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1);
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    public static String QVd7WzeM(long j) {
        int pCMOplmOO = pCMOplmOO(j);
        String valueOf = pCMOplmOO == Integer.MAX_VALUE ? "Infinity" : String.valueOf(pCMOplmOO);
        int HFMOOd6dn = HFMOOd6dn(j);
        String valueOf2 = HFMOOd6dn != Integer.MAX_VALUE ? String.valueOf(HFMOOd6dn) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(AAWjF6fH(j));
        sb.append(", maxWidth = ");
        sb.append(valueOf);
        sb.append(", minHeight = ");
        sb.append(ADIKda(j));
        sb.append(", maxHeight = ");
        return lwH0w.K9OlLG(sb, valueOf2, ')');
    }

    public static final boolean UgSSdblux(long j) {
        int i = (int) (3 & j);
        int l844Z = (1 << H6OWkXZ5h.l844Z((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1;
        int i2 = ((int) (j >> 2)) & l844Z;
        int i3 = ((int) (j >> 33)) & l844Z;
        return i2 == (i3 == 0 ? Integer.MAX_VALUE : i3 - 1);
    }

    public static final boolean ezDzCv6(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        return (((int) (j >> (i2 + 46))) & ((1 << (18 - i2)) - 1)) != 0;
    }

    public static long f6rOkeW(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = AAWjF6fH(j);
        }
        if ((i5 & 2) != 0) {
            i2 = pCMOplmOO(j);
        }
        if ((i5 & 4) != 0) {
            i3 = ADIKda(j);
        }
        if ((i5 & 8) != 0) {
            i4 = HFMOOd6dn(j);
        }
        if (i2 < i || i4 < i3 || i < 0 || i3 < 0) {
            Fdx0M1wO.f6rOkeW("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return WbezOwy.pCMOplmOO(i, i2, i3, i4);
    }

    public static final boolean l844Z(long j) {
        int i = (int) (3 & j);
        int i2 = (((i & 2) >> 1) * 3) + ((i & 1) << 1);
        int i3 = (1 << (18 - i2)) - 1;
        int i4 = ((int) (j >> (i2 + 15))) & i3;
        int i5 = ((int) (j >> (i2 + 46))) & i3;
        return i4 == (i5 == 0 ? Integer.MAX_VALUE : i5 - 1);
    }

    public static final int pCMOplmOO(long j) {
        int i = (int) (3 & j);
        int i2 = (int) (j >> 33);
        int l844Z = i2 & ((1 << H6OWkXZ5h.l844Z((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1);
        if (l844Z == 0) {
            return Integer.MAX_VALUE;
        }
        return l844Z - 1;
    }

    public static final boolean ul9uLJUM(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> 33)) & ((1 << H6OWkXZ5h.l844Z((i & 2) >> 1, 3, (i & 1) << 1, 13)) - 1)) != 0;
    }

    public static final boolean whjgU(long j, long j2) {
        return j == j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uj7tU9) {
            return this.f6rOkeW == ((uj7tU9) obj).f6rOkeW;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        return QVd7WzeM(this.f6rOkeW);
    }
}
