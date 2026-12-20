package defpackage;

/* loaded from: classes.dex */
public final class vwu0TyV {
    public long AAWjF6fH;
    public long ADIKda;
    public long ETXmI;
    public boolean HFMOOd6dn;
    public String QVd7WzeM;
    public w05LRU5 UgSSdblux;
    public final long ezDzCv6;
    public final KXPxCb4jI f6rOkeW;
    public final double l844Z;
    public int pCMOplmOO;
    public final long ul9uLJUM;
    public final aCfaIW whjgU;
    public float yzolvGg;

    public vwu0TyV(KXPxCb4jI kXPxCb4jI, long j, aCfaIW acfaiw) {
        kXPxCb4jI.getClass();
        this.f6rOkeW = kXPxCb4jI;
        this.whjgU = acfaiw;
        long j2 = (kXPxCb4jI.whjgU * 48000) / 1000;
        this.ezDzCv6 = j2 < 0 ? 0L : j2;
        long j3 = (kXPxCb4jI.ezDzCv6 * 48000) / 1000;
        this.ul9uLJUM = j3 <= j ? j3 : j;
        this.l844Z = 0.020833333333333332d;
        this.ETXmI = Long.MIN_VALUE;
        this.yzolvGg = kXPxCb4jI.l844Z;
    }

    public final void ezDzCv6(long j, String str, boolean Ads_z) {
        int i = this.pCMOplmOO;
        int i2 = i + 1;
        this.pCMOplmOO = i2;
        this.QVd7WzeM = str;
        if (i2 >= 9) {
            this.HFMOOd6dn = true;
            return;
        }
        if (!Ads_z) {
            j += 1 << EffectDef_p54LN8d.Nz1TwXGk(i, 0, 6);
        }
        this.ADIKda = j;
    }

    public final void f6rOkeW() {
        w05LRU5 w05lru5 = this.UgSSdblux;
        if (w05lru5 != null) {
            try {
                w05lru5.close();
            } catch (Throwable unused) {
            }
        }
        this.UgSSdblux = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean whjgU(float[] fArr, long j, int i, long j2, MediaCodec_HyCS97 hyCS97, Xf9BNCqkM xf9BNCqkM, float[] fArr2) {
        long j3 = i + j;
        long j4 = this.ul9uLJUM;
        if (j4 <= j) {
            f6rOkeW();
            return false;
        }
        long j5 = this.ezDzCv6;
        if (j5 >= j3 || this.HFMOOd6dn) {
            return false;
        }
        long max = Math.max(j5, j);
        long min = Math.min(j4, j3);
        w05LRU5 w05lru5 = this.UgSSdblux;
        boolean Ads_z = true;
        if (w05lru5 != null && w05lru5.ADIKda()) {
            f6rOkeW();
            ezDzCv6(j2, "decoder failed mid-clip", true);
        }
        w05LRU5 w05lru52 = this.UgSSdblux;
        KXPxCb4jI kXPxCb4jI = this.f6rOkeW;
        if (w05lru52 == null) {
            if (j2 >= this.ADIKda) {
                try {
                    w05lru52 = (w05LRU5) hyCS97.invoke(kXPxCb4jI.f6rOkeW);
                } catch (BFYLDn e) {
                    if (((Number) xf9BNCqkM.invoke(this)).intValue() == 0) {
                        ezDzCv6(j2, e.getMessage(), false);
                    } else {
                        try {
                            w05lru52 = (w05LRU5) hyCS97.invoke(kXPxCb4jI.f6rOkeW);
                        } catch (BFYLDn e2) {
                            ezDzCv6(j2, e2.getMessage(), false);
                        }
                    }
                }
                if (w05lru52 == null) {
                    this.HFMOOd6dn = true;
                } else {
                    this.UgSSdblux = w05lru52;
                    if (w05lru52 == null) {
                        if (!this.HFMOOd6dn || this.pCMOplmOO > 0) {
                            this.AAWjF6fH = (min - max) + this.AAWjF6fH;
                        }
                        return false;
                    }
                }
            }
            w05lru52 = null;
            if (w05lru52 == null) {
            }
        }
        long j6 = max;
        boolean z2 = false;
        while (j6 < min) {
            boolean z3 = Ads_z;
            KXPxCb4jI kXPxCb4jI2 = kXPxCb4jI;
            double d = j6 * this.l844Z;
            long j7 = (long) d;
            long j8 = j6;
            if (j7 != this.ETXmI) {
                this.ETXmI = j7;
                dLG4I dlg4i = kXPxCb4jI2.UgSSdblux;
                this.yzolvGg = dlg4i != null ? ((Number) dlg4i.invoke(Long.valueOf(j7))).floatValue() : kXPxCb4jI2.l844Z;
            }
            dLG4I dlg4i2 = kXPxCb4jI2.HFMOOd6dn;
            if (w05lru52.pCMOplmOO(dlg4i2 != null ? ((Number) dlg4i2.invoke(Double.valueOf(d))).doubleValue() : (d - kXPxCb4jI2.whjgU) + kXPxCb4jI2.ul9uLJUM, fArr2)) {
                int i2 = (int) ((j8 - j) * 2);
                float f = fArr[i2];
                float f2 = fArr2[0];
                float f3 = this.yzolvGg;
                fArr[i2] = (f2 * f3) + f;
                int i3 = i2 + 1;
                fArr[i3] = (fArr2[z3 ? 1 : 0] * f3) + fArr[i3];
                z2 = z3 ? 1 : 0;
            }
            j6 = j8 + 1;
            Ads_z = z3 ? 1 : 0;
            kXPxCb4jI = kXPxCb4jI2;
        }
        return z2;
    }
}
