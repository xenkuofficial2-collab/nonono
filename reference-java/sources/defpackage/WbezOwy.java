package defpackage;

/* loaded from: classes.dex */
public abstract class WbezOwy {
    public static /* synthetic */ long AAWjF6fH(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return ADIKda(j, i, i2);
    }

    public static final long ADIKda(long j, int i, int i2) {
        int AAWjF6fH = uj7tU9.AAWjF6fH(j) + i;
        if (AAWjF6fH < 0) {
            AAWjF6fH = 0;
        }
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        if (pCMOplmOO != Integer.MAX_VALUE && (pCMOplmOO = pCMOplmOO + i) < 0) {
            pCMOplmOO = 0;
        }
        int ADIKda = uj7tU9.ADIKda(j) + i2;
        if (ADIKda < 0) {
            ADIKda = 0;
        }
        int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
        return f6rOkeW(AAWjF6fH, pCMOplmOO, ADIKda, (HFMOOd6dn == Integer.MAX_VALUE || (HFMOOd6dn = HFMOOd6dn + i2) >= 0) ? HFMOOd6dn : 0);
    }

    public static final Void ETXmI(int i) {
        throw new IllegalArgumentException(lwH0w.ADIKda(i, "Can't represent a size Ads_of ", " in Constraints"));
    }

    public static final int HFMOOd6dn(int i, long j) {
        int AAWjF6fH = uj7tU9.AAWjF6fH(j);
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        if (i < AAWjF6fH) {
            i = AAWjF6fH;
        }
        return i > pCMOplmOO ? pCMOplmOO : i;
    }

    public static final void QVd7WzeM(int i, int i2) {
        throw new IllegalArgumentException(lwH0w.yzolvGg("Can't represent a width Ads_of ", " and height Ads_of ", i, " in Constraints", i2));
    }

    public static final int UgSSdblux(int i, long j) {
        int ADIKda = uj7tU9.ADIKda(j);
        int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
        if (i < ADIKda) {
            i = ADIKda;
        }
        return i > HFMOOd6dn ? HFMOOd6dn : i;
    }

    public static final int ezDzCv6(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    public static final long f6rOkeW(int i, int i2, int i3, int i4) {
        if (!((i3 >= 0) & (i2 >= i) & (i4 >= i3) & (i >= 0))) {
            Fdx0M1wO.f6rOkeW("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return pCMOplmOO(i, i2, i3, i4);
    }

    public static final long l844Z(long j, long j2) {
        int AAWjF6fH = uj7tU9.AAWjF6fH(j);
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        int ADIKda = uj7tU9.ADIKda(j);
        int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
        int AAWjF6fH2 = uj7tU9.AAWjF6fH(j2);
        if (AAWjF6fH2 < AAWjF6fH) {
            AAWjF6fH2 = AAWjF6fH;
        }
        if (AAWjF6fH2 > pCMOplmOO) {
            AAWjF6fH2 = pCMOplmOO;
        }
        int pCMOplmOO2 = uj7tU9.pCMOplmOO(j2);
        if (pCMOplmOO2 >= AAWjF6fH) {
            AAWjF6fH = pCMOplmOO2;
        }
        if (AAWjF6fH <= pCMOplmOO) {
            pCMOplmOO = AAWjF6fH;
        }
        int ADIKda2 = uj7tU9.ADIKda(j2);
        if (ADIKda2 < ADIKda) {
            ADIKda2 = ADIKda;
        }
        if (ADIKda2 > HFMOOd6dn) {
            ADIKda2 = HFMOOd6dn;
        }
        int HFMOOd6dn2 = uj7tU9.HFMOOd6dn(j2);
        if (HFMOOd6dn2 >= ADIKda) {
            ADIKda = HFMOOd6dn2;
        }
        if (ADIKda <= HFMOOd6dn) {
            HFMOOd6dn = ADIKda;
        }
        return f6rOkeW(AAWjF6fH2, pCMOplmOO, ADIKda2, HFMOOd6dn);
    }

    public static final long pCMOplmOO(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int ezDzCv6 = ezDzCv6(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int ezDzCv62 = ezDzCv6(i6);
        if (ezDzCv6 + ezDzCv62 > 31) {
            QVd7WzeM(i6, i5);
        }
        int i7 = i2 + 1;
        int Ads_i8 = i4 + 1;
        int UI_i9 = ezDzCv62 - 13;
        return ((i7 & (~(i7 >> 31))) << 33) | ((UI_i9 >> 1) + (UI_i9 & 1)) | (i << 2) | (i3 << (ezDzCv62 + 2)) | ((Ads_i8 & (~(Ads_i8 >> 31))) << (ezDzCv62 + 33));
    }

    public static final long ul9uLJUM(long j, long j2) {
        int i = (int) (j2 >> 32);
        int AAWjF6fH = uj7tU9.AAWjF6fH(j);
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        if (i < AAWjF6fH) {
            i = AAWjF6fH;
        }
        if (i <= pCMOplmOO) {
            pCMOplmOO = i;
        }
        int i2 = (int) (j2 & 4294967295L);
        int ADIKda = uj7tU9.ADIKda(j);
        int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
        if (i2 < ADIKda) {
            i2 = ADIKda;
        }
        if (i2 <= HFMOOd6dn) {
            HFMOOd6dn = i2;
        }
        return (pCMOplmOO << 32) | (HFMOOd6dn & 4294967295L);
    }

    public static /* synthetic */ long whjgU(int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return f6rOkeW(i, i2, 0, i3);
    }
}
