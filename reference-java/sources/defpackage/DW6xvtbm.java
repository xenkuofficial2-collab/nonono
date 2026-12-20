package defpackage;

/* loaded from: classes.dex */
public final class DW6xvtbm implements F40XL5Fw {
    public final float f6rOkeW;
    public final k6Rgi whjgU;

    public DW6xvtbm(float f, float f2, float f3) {
        this.f6rOkeW = f3;
        k6Rgi k6rgi = new k6Rgi();
        k6rgi.f6rOkeW = 1.0f;
        k6rgi.whjgU = Math.sqrt(50.0d);
        k6rgi.ezDzCv6 = 1.0f;
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            YuuPs32.f6rOkeW("Damping ratio must be non-negative");
        }
        k6rgi.ezDzCv6 = f;
        double d = k6rgi.whjgU;
        if (((float) (d * d)) <= TimelineKeyframeEngine.ezDzCv6) {
            YuuPs32.f6rOkeW("Spring stiffness constant must be positive.");
        }
        k6rgi.whjgU = Math.sqrt(f2);
        this.whjgU = k6rgi;
    }

    @Override // defpackage.F40XL5Fw
    public final float ezDzCv6(float f, float f2, float f3, long j) {
        k6Rgi k6rgi = this.whjgU;
        k6rgi.f6rOkeW = f2;
        return Float.intBitsToFloat((int) (k6rgi.f6rOkeW(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // defpackage.F40XL5Fw
    public final float l844Z(float f, float f2, float f3, long j) {
        k6Rgi k6rgi = this.whjgU;
        k6rgi.f6rOkeW = f2;
        return Float.intBitsToFloat((int) (k6rgi.f6rOkeW(f, f3, j / 1000000) >> 32));
    }

    @Override // defpackage.F40XL5Fw
    public final float ul9uLJUM(float f, float f2, float f3) {
        return TimelineKeyframeEngine.ezDzCv6;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0136  */
    @Override // defpackage.F40XL5Fw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long whjgU(float f, float f2, float f3) {
        double d;
        double d2;
        int i;
        long j;
        double d3;
        double d4;
        k6Rgi k6rgi = this.whjgU;
        double d5 = k6rgi.whjgU;
        float f4 = (float) (d5 * d5);
        float f5 = k6rgi.ezDzCv6;
        float f6 = this.f6rOkeW;
        float UI_f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == TimelineKeyframeEngine.ezDzCv6) {
            j = 9223372036854L;
        } else {
            double d6 = f4;
            double d7 = f5;
            double d8 = f8;
            double Ads_d9 = UI_f7;
            double sqrt = Math.sqrt(d6) * d7 * 2.0d;
            double Graphics_d10 = (sqrt * sqrt) - (d6 * 4.0d);
            double sqrt2 = Graphics_d10 < 0.0d ? 0.0d : Math.sqrt(Graphics_d10);
            double UI_d11 = -sqrt;
            double d12 = (UI_d11 + sqrt2) * 0.5d;
            double sqrt3 = (Graphics_d10 < 0.0d ? Math.sqrt(Math.abs(Graphics_d10)) : 0.0d) * 0.5d;
            double d13 = (UI_d11 - sqrt2) * 0.5d;
            if (Ads_d9 == 0.0d && d8 == 0.0d) {
                j = 0;
            } else {
                if (Ads_d9 < 0.0d) {
                    d8 = -d8;
                }
                double d14 = d8;
                double abs = Math.abs(Ads_d9);
                double d15 = Double.MAX_VALUE;
                if (d7 > 1.0d) {
                    double d16 = d12 - d13;
                    double d17 = ((d12 * abs) - d14) / d16;
                    double d18 = abs - d17;
                    d2 = Math.log(Math.abs(1.0d / d18)) / d12;
                    double log = Math.log(Math.abs(1.0d / d17)) / d13;
                    if ((Double.doubleToRawLongBits(d2) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        d2 = log;
                    } else if ((Double.doubleToRawLongBits(log) & Long.MAX_VALUE) < 9218868437227405312L) {
                        d2 = Math.max(d2, log);
                    }
                    double d19 = d18 * d12;
                    double log2 = Math.log(d19 / ((-d17) * d13)) / (d13 - d12);
                    if (!Double.isNaN(log2) && log2 > 0.0d) {
                        if (log2 > 0.0d) {
                            if ((-((Math.exp(log2 * d13) * d17) + (Math.exp(d12 * log2) * d18))) < 1.0d) {
                                if (d17 > 0.0d && d18 < 0.0d) {
                                    d2 = 0.0d;
                                }
                            }
                        }
                        d2 = Math.log((-((d17 * d13) * d13)) / (d19 * d12)) / d16;
                        d3 = 1.0d;
                        d4 = d17 * d13;
                        if (Math.abs((Math.exp(d13 * d2) * d4) + (Math.exp(d12 * d2) * d19)) >= 1.0E-4d) {
                            int i2 = 0;
                            while (d15 > 0.001d && i2 < 100) {
                                i2++;
                                double d20 = d12 * d2;
                                double d21 = d13 * d2;
                                double exp = d2 - ((((Math.exp(d21) * d17) + (Math.exp(d20) * d18)) + d3) / ((Math.exp(d21) * d4) + (Math.exp(d20) * d19)));
                                d15 = Math.abs(d2 - exp);
                                d2 = exp;
                            }
                        }
                    }
                    d3 = -1.0d;
                    d4 = d17 * d13;
                    if (Math.abs((Math.exp(d13 * d2) * d4) + (Math.exp(d12 * d2) * d19)) >= 1.0E-4d) {
                    }
                } else if (d7 < 1.0d) {
                    double whjgU = H6OWkXZ5h.whjgU(d12, abs, d14, sqrt3);
                    d2 = Math.log(1.0d / Math.sqrt((whjgU * whjgU) + (abs * abs))) / d12;
                } else {
                    double UI_d22 = d12 * abs;
                    double d23 = d14 - UI_d22;
                    double log3 = Math.log(Math.abs(1.0d / abs)) / d12;
                    double log4 = Math.log(Math.abs(1.0d / d23));
                    double d24 = log4;
                    for (int i3 = 0; i3 < 6; i3++) {
                        d24 = log4 - Math.log(Math.abs(d24 / d12));
                    }
                    double d25 = d24 / d12;
                    if ((Double.doubleToRawLongBits(log3) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        log3 = d25;
                    } else if ((Double.doubleToRawLongBits(d25) & Long.MAX_VALUE) < 9218868437227405312L) {
                        log3 = Math.max(log3, d25);
                    }
                    double d26 = (-(UI_d22 + d23)) / (d12 * d23);
                    double d27 = d12 * d26;
                    double exp2 = (Math.exp(d27) * d23 * d26) + (Math.exp(d27) * abs);
                    if (!Double.isNaN(d26) && d26 > 0.0d) {
                        if (d26 <= 0.0d || (-exp2) >= 1.0d) {
                            log3 = (-(2.0d / d12)) - (abs / d23);
                            d = 1.0d;
                            d2 = log3;
                            i = 0;
                            while (d15 > 0.001d && i < 100) {
                                i++;
                                double d28 = d12 * d2;
                                double exp3 = d2 - (((Math.exp(d28) * ((d23 * d2) + abs)) + d) / (Math.exp(d28) * (((d28 + 1.0d) * d23) + UI_d22)));
                                d15 = Math.abs(d2 - exp3);
                                d2 = exp3;
                            }
                        } else {
                            log3 = (d23 >= 0.0d || abs <= 0.0d) ? log3 : 0.0d;
                        }
                    }
                    d = -1.0d;
                    d2 = log3;
                    i = 0;
                    while (d15 > 0.001d) {
                        i++;
                        double d282 = d12 * d2;
                        double exp32 = d2 - (((Math.exp(d282) * ((d23 * d2) + abs)) + d) / (Math.exp(d282) * (((d282 + 1.0d) * d23) + UI_d22)));
                        d15 = Math.abs(d2 - exp32);
                        d2 = exp32;
                    }
                }
                j = (long) (d2 * 1000.0d);
            }
        }
        return j * 1000000;
    }
}
