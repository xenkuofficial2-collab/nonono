package defpackage;

/* loaded from: classes.dex */
public final class o6297 implements f3Wps {
    public final float AAWjF6fH;
    public final float ADIKda;
    public final float ETXmI;
    public final float LyrUgTu;
    public final float QVd7WzeM;
    public final float yzolvGg;

    public o6297(float f, float f2, float f3, float f4) {
        int i;
        this.ADIKda = f;
        this.AAWjF6fH = f2;
        this.QVd7WzeM = f3;
        this.ETXmI = f4;
        if (!((Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) ? false : true)) {
            StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(f, f2, "Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ", ", ", ", ");
            LjzdkTaiR.append(f3);
            LjzdkTaiR.append(", ");
            LjzdkTaiR.append(f4);
            LjzdkTaiR.append('.');
            YuuPs32.f6rOkeW(LjzdkTaiR.toString());
        }
        float[] fArr = new float[5];
        float f5 = (f2 - TimelineKeyframeEngine.ezDzCv6) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float UI_f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = UI_f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            i = d2 == d3 ? 0 : EffectDef_t4.jFnKp((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int jFnKp = EffectDef_t4.jFnKp((float) ((-(d6 + d7)) / d5), fArr, 0);
            int jFnKp2 = EffectDef_t4.jFnKp((float) ((d6 - d7) / d5), fArr, jFnKp) + jFnKp;
            if (jFnKp2 > 1) {
                float f8 = fArr[0];
                float Ads_f9 = fArr[1];
                if (f8 > Ads_f9) {
                    fArr[0] = Ads_f9;
                    fArr[1] = f8;
                } else if (f8 == Ads_f9) {
                    i = jFnKp2 - 1;
                }
            }
            i = jFnKp2;
        }
        float f10 = (f6 - f5) * 2.0f;
        int jFnKp3 = EffectDef_t4.jFnKp((-f10) / (((UI_f7 - f6) * 2.0f) - f10), fArr, i) + i;
        float min = Math.min(TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, 1.0f);
        for (int i2 = 0; i2 < jFnKp3; i2++) {
            float f11 = fArr[i2];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - TimelineKeyframeEngine.ezDzCv6) * f11) + (((f4 - (f2 * 2.0f)) + TimelineKeyframeEngine.ezDzCv6) * 3.0f)) * f11) + f5) * f11) + TimelineKeyframeEngine.ezDzCv6;
            min = Math.min(min, f12);
            max = Math.max(max, f12);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        this.yzolvGg = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        this.LyrUgTu = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o6297)) {
            return false;
        }
        o6297 o6297Var = (o6297) obj;
        return this.ADIKda == o6297Var.ADIKda && this.AAWjF6fH == o6297Var.AAWjF6fH && this.QVd7WzeM == o6297Var.QVd7WzeM && this.ETXmI == o6297Var.ETXmI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0206, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0236, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0092, code lost:
    
        r15 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e5, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bb, code lost:
    
        if (java.lang.Math.abs(r3 - r2) > 1.05E-6f) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0261  */
    @Override // defpackage.f3Wps
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float f6rOkeW(float f) {
        float f2;
        boolean isNaN;
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f >= 1.0f) {
            return f;
        }
        float max = Math.max(f, 1.1920929E-7f);
        float f3 = TimelineKeyframeEngine.ezDzCv6 - max;
        float f4 = this.ADIKda;
        float f5 = this.QVd7WzeM;
        float f6 = f5 - max;
        double d = f3;
        float UI_f7 = 0.0f;
        double d2 = ((d - ((f4 - max) * 2.0d)) + f6) * 3.0d;
        double d3 = (r7 - f3) * 3.0d;
        double d4 = ((r7 - f6) * 3.0d) + (-f3) + (1.0f - max);
        float f8 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = d / d4;
            double whjgU = H6OWkXZ5h.whjgU(d5, d5, d6 * 3.0d, 9.0d);
            double d8 = ((d7 * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((d5 * 9.0d) * d6))) / 54.0d;
            double Ads_d9 = whjgU * whjgU * whjgU;
            double Graphics_d10 = (d8 * d8) + Ads_d9;
            double UI_d11 = d5 / 3.0d;
            if (Graphics_d10 < 0.0d) {
                double sqrt = Math.sqrt(-Ads_d9);
                double d12 = (-d8) / sqrt;
                if (d12 < -1.0d) {
                    d12 = -1.0d;
                }
                if (d12 > 1.0d) {
                    d12 = 1.0d;
                }
                double acos = Math.acos(d12);
                double rGxYDgGQl = AudioDecodeAAC_Merged.rGxYDgGQl((float) sqrt) * 2.0f;
                float cos = (float) ((Math.cos(acos / 3.0d) * rGxYDgGQl) - UI_d11);
                float Ads_f9 = cos < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : cos;
                if (Ads_f9 > 1.0f) {
                    Ads_f9 = 1.0f;
                }
                if (Math.abs(Ads_f9 - cos) > 1.05E-6f) {
                    Ads_f9 = Float.NaN;
                }
                if (Float.isNaN(Ads_f9)) {
                    float cos2 = (float) ((Math.cos((6.283185307179586d + acos) / 3.0d) * rGxYDgGQl) - UI_d11);
                    Ads_f9 = cos2 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : cos2;
                    if (Ads_f9 > 1.0f) {
                        Ads_f9 = 1.0f;
                    }
                    if (Math.abs(Ads_f9 - cos2) > 1.05E-6f) {
                        Ads_f9 = Float.NaN;
                    }
                    if (Float.isNaN(Ads_f9)) {
                        float cos3 = (float) ((Math.cos((acos + 12.566370614359172d) / 3.0d) * rGxYDgGQl) - UI_d11);
                        if (cos3 >= TimelineKeyframeEngine.ezDzCv6) {
                            UI_f7 = cos3;
                        }
                        f2 = UI_f7 > 1.0f ? 1.0f : UI_f7;
                    }
                }
                f8 = Ads_f9;
                isNaN = Float.isNaN(f8);
                float f10 = this.ETXmI;
                float f11 = this.AAWjF6fH;
                if (!isNaN) {
                }
            } else if (Graphics_d10 == 0.0d) {
                float f12 = -AudioDecodeAAC_Merged.rGxYDgGQl((float) d8);
                float f13 = (float) UI_d11;
                float f14 = (f12 * 2.0f) - f13;
                float f15 = f14 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f14;
                if (f15 > 1.0f) {
                    f15 = 1.0f;
                }
                if (Math.abs(f15 - f14) > 1.05E-6f) {
                    f15 = Float.NaN;
                }
                if (Float.isNaN(f15)) {
                    float f16 = (-f12) - f13;
                    if (f16 >= TimelineKeyframeEngine.ezDzCv6) {
                        UI_f7 = f16;
                    }
                    f2 = UI_f7 > 1.0f ? 1.0f : UI_f7;
                } else {
                    f8 = f15;
                }
                isNaN = Float.isNaN(f8);
                float f102 = this.ETXmI;
                float f112 = this.AAWjF6fH;
                if (!isNaN) {
                }
            } else {
                double sqrt2 = Math.sqrt(Graphics_d10);
                float rGxYDgGQl2 = (float) ((AudioDecodeAAC_Merged.rGxYDgGQl((float) ((-d8) + sqrt2)) - AudioDecodeAAC_Merged.rGxYDgGQl((float) (d8 + sqrt2))) - UI_d11);
                if (rGxYDgGQl2 >= TimelineKeyframeEngine.ezDzCv6) {
                    UI_f7 = rGxYDgGQl2;
                }
                f2 = UI_f7 > 1.0f ? 1.0f : UI_f7;
            }
        } else {
            if (Math.abs(d2 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
                    float f17 = (float) ((-d) / d3);
                    if (f17 >= TimelineKeyframeEngine.ezDzCv6) {
                        UI_f7 = f17;
                    }
                    f2 = UI_f7 > 1.0f ? 1.0f : UI_f7;
                }
                isNaN = Float.isNaN(f8);
                float f1022 = this.ETXmI;
                float f1122 = this.AAWjF6fH;
                if (!isNaN) {
                    StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(f4, f1122, "The cubic curve with parameters (", ", ", ", ");
                    H6OWkXZ5h.wG8XtF(LjzdkTaiR, f5, ", ", f1022, ") has Ads_no solution at ");
                    LjzdkTaiR.append(f);
                    throw new IllegalArgumentException(LjzdkTaiR.toString());
                }
                float f18 = ((((((f1122 - f1022) + 0.33333334f) * f8) + (f1022 - (2.0f * f1122))) * f8) + f1122) * 3.0f * f8;
                float f19 = this.yzolvGg;
                if (f18 < f19) {
                    f18 = f19;
                }
                float f20 = this.LyrUgTu;
                return f18 > f20 ? f20 : f18;
            }
            double sqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d13 = d2 * 2.0d;
            float f21 = (float) ((sqrt3 - d3) / d13);
            float f22 = f21 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f21;
            if (f22 > 1.0f) {
                f22 = 1.0f;
            }
            if (Math.abs(f22 - f21) > 1.05E-6f) {
                f22 = Float.NaN;
            }
            if (Float.isNaN(f22)) {
                float f23 = (float) (((-d3) - sqrt3) / d13);
                if (f23 >= TimelineKeyframeEngine.ezDzCv6) {
                    UI_f7 = f23;
                }
                f2 = UI_f7 > 1.0f ? 1.0f : UI_f7;
            } else {
                f8 = f22;
            }
            isNaN = Float.isNaN(f8);
            float f10222 = this.ETXmI;
            float f11222 = this.AAWjF6fH;
            if (!isNaN) {
            }
        }
    }

    public final int hashCode() {
        return Float.hashCode(this.ETXmI) + lwH0w.whjgU(this.QVd7WzeM, lwH0w.whjgU(this.AAWjF6fH, Float.hashCode(this.ADIKda) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.ADIKda);
        sb.append(", Ads_b=");
        sb.append(this.AAWjF6fH);
        sb.append(", c=");
        sb.append(this.QVd7WzeM);
        sb.append(", d=");
        return v9PYFr2V.yzolvGg(sb, this.ETXmI, ')');
    }
}
