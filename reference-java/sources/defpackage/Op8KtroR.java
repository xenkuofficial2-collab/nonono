package defpackage;

/* loaded from: classes.dex */
public final class Op8KtroR {
    public HCC68jVF ezDzCv6;
    public final QM13DLl5f f6rOkeW;
    public HCC68jVF whjgU = null;

    public Op8KtroR(QM13DLl5f qM13DLl5f, HCC68jVF hCC68jVF) {
        this.f6rOkeW = qM13DLl5f;
        this.ezDzCv6 = hCC68jVF;
    }

    public final boolean ezDzCv6(long j) {
        long ul9uLJUM = ul9uLJUM(f6rOkeW(j));
        float intBitsToFloat = Float.intBitsToFloat((int) (4294967295L & ul9uLJUM));
        QM13DLl5f qM13DLl5f = this.f6rOkeW;
        int l844Z = qM13DLl5f.whjgU.l844Z(intBitsToFloat);
        int i = (int) (ul9uLJUM >> 32);
        return Float.intBitsToFloat(i) >= qM13DLl5f.l844Z(l844Z) && Float.intBitsToFloat(i) <= qM13DLl5f.UgSSdblux(l844Z);
    }

    public final long f6rOkeW(long j) {
        G47j96X g47j96X;
        HCC68jVF hCC68jVF = this.whjgU;
        G47j96X g47j96X2 = G47j96X.l844Z;
        if (hCC68jVF != null) {
            if (hCC68jVF.ADIKda()) {
                HCC68jVF hCC68jVF2 = this.ezDzCv6;
                g47j96X = hCC68jVF2 != null ? hCC68jVF2.NypfFTf(hCC68jVF, true) : null;
            } else {
                g47j96X = g47j96X2;
            }
            if (g47j96X != null) {
                g47j96X2 = g47j96X;
            }
        }
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i);
        float f = g47j96X2.f6rOkeW;
        if (intBitsToFloat >= f) {
            float intBitsToFloat2 = Float.intBitsToFloat(i);
            f = g47j96X2.ezDzCv6;
            if (intBitsToFloat2 <= f) {
                f = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i2);
        float f2 = g47j96X2.whjgU;
        if (intBitsToFloat3 >= f2) {
            float intBitsToFloat4 = Float.intBitsToFloat(i2);
            f2 = g47j96X2.ul9uLJUM;
            if (intBitsToFloat4 <= f2) {
                f2 = Float.intBitsToFloat(i2);
            }
        }
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    public final long l844Z(long j) {
        HCC68jVF hCC68jVF;
        HCC68jVF hCC68jVF2 = this.whjgU;
        if (hCC68jVF2 != null) {
            if (!hCC68jVF2.ADIKda()) {
                hCC68jVF2 = null;
            }
            if (hCC68jVF2 != null && (hCC68jVF = this.ezDzCv6) != null) {
                HCC68jVF hCC68jVF3 = hCC68jVF.ADIKda() ? hCC68jVF : null;
                if (hCC68jVF3 != null) {
                    return hCC68jVF3.HyZdy(hCC68jVF2, j);
                }
            }
        }
        return j;
    }

    public final long ul9uLJUM(long j) {
        HCC68jVF hCC68jVF;
        HCC68jVF hCC68jVF2 = this.whjgU;
        if (hCC68jVF2 != null) {
            if (!hCC68jVF2.ADIKda()) {
                hCC68jVF2 = null;
            }
            if (hCC68jVF2 != null && (hCC68jVF = this.ezDzCv6) != null) {
                HCC68jVF hCC68jVF3 = hCC68jVF.ADIKda() ? hCC68jVF : null;
                if (hCC68jVF3 != null) {
                    return hCC68jVF2.HyZdy(hCC68jVF3, j);
                }
            }
        }
        return j;
    }

    public final int whjgU(long j, boolean Ads_z) {
        if (Ads_z) {
            j = f6rOkeW(j);
        }
        return this.f6rOkeW.whjgU.HFMOOd6dn(ul9uLJUM(j));
    }
}
