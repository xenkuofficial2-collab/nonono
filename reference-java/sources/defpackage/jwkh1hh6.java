package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class jwkh1hh6 {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        MediaCodec_L8WylxF6.v1apS("amount", "speed", "easeInFrames", "easeOutFrames", "randomizeMin", "slideAmount", "slideTwitches", "slideDirection", "slideSpread", "slideTendency", "slideMotionBlur", "slideSeed");
    }

    public static boolean ezDzCv6(Map map) {
        map.getClass();
        Float f = (Float) map.get("motionMode");
        return ModelVideoImportPipeline.JYycKj(f != null ? f.floatValue() : TimelineKeyframeEngine.ezDzCv6) == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0124 A[LOOP:0: B:9:0x004b->B:26:0x0124, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f6rOkeW(RC02H rc02h, double d, double[] dArr) {
        long j;
        double d2;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        double d3 = rc02h.f6rOkeW;
        double d4 = rc02h.ezDzCv6;
        double d5 = rc02h.whjgU;
        double d6 = rc02h.ADIKda;
        if (d3 <= 0.0d) {
            return false;
        }
        double max = Math.max(d, 0.0d);
        long floor = (long) Math.floor((max + d5) / d3);
        long j2 = floor + 1;
        Object[] objArr = true;
        long max2 = Math.max(((long) Math.floor((max - d4) / d3)) - 1, floor - 255);
        if (max2 > j2) {
            return false;
        }
        boolean Ads_z = false;
        while (true) {
            double d7 = max2;
            Object[] objArr2 = objArr;
            boolean z2 = Ads_z;
            double whjgU = (whjgU(d7, d6 + 1.0d) + d7) * d3;
            if (max >= whjgU - d5 && max <= whjgU + d4) {
                if (max <= whjgU) {
                    if (d5 > 0.0d) {
                        double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ(((max - whjgU) + d5) / d5, 0.0d, 1.0d);
                        d2 = lwH0w.f6rOkeW(lfEweIeJ, 2.0d, 3.0d, lfEweIeJ * lfEweIeJ);
                    } else {
                        d2 = 1.0d;
                    }
                } else if (d4 > 0.0d) {
                    double lfEweIeJ2 = EffectDef_p54LN8d.lfEweIeJ((max - whjgU) / d4, 0.0d, 1.0d);
                    d2 = 1.0d - ((3.0d - (lfEweIeJ2 * 2.0d)) * (lfEweIeJ2 * lfEweIeJ2));
                } else {
                    d2 = 0.0d;
                }
                if (d2 > 0.0d) {
                    j = max2;
                    double d8 = rc02h.ul9uLJUM;
                    double Ads_d9 = rc02h.l844Z;
                    double whjgU2 = ((whjgU(d7, d6 + 2.0d) * (1.0d - Ads_d9)) + Ads_d9) * d8;
                    double whjgU3 = (rc02h.HFMOOd6dn * (whjgU(d7, d6 + 3.0d) - 0.5d) * 2.0d * 3.141592653589793d) + rc02h.UgSSdblux;
                    double Graphics_d10 = whjgU(d7, d6 + 4.0d) > (rc02h.pCMOplmOO + 1.0d) / 2.0d ? whjgU3 + 3.141592653589793d : whjgU3;
                    dArr[0] = (Math.cos(Graphics_d10) * whjgU2 * d2) + dArr[0];
                    dArr[objArr2 == true ? 1 : 0] = (Math.sin(Graphics_d10) * whjgU2 * d2) + dArr[objArr2 == true ? 1 : 0];
                    Ads_z = objArr2 == true ? 1 : 0;
                    if (j != j2) {
                        return Ads_z;
                    }
                    max2 = j + 1;
                    objArr = objArr2 == true ? 1 : 0;
                }
            }
            j = max2;
            Ads_z = z2;
            if (j != j2) {
            }
        }
    }

    public static axyRfDbMm l844Z(Map map, float f, int i, int i2, int i3) {
        double d;
        int i4;
        boolean Ads_z;
        int i5;
        double d2;
        map.getClass();
        RC02H ul9uLJUM = ul9uLJUM(i, map);
        double d3 = ul9uLJUM.AAWjF6fH;
        int i6 = 1;
        int i7 = i2;
        if (i7 < 1) {
            i7 = 1;
        }
        double d4 = i7;
        int Ads_i8 = i3;
        if (Ads_i8 < 1) {
            Ads_i8 = 1;
        }
        double d5 = Ads_i8;
        double min = Math.min(d4, d5);
        double d6 = min / d4;
        double d7 = min / d5;
        double d8 = f;
        double[] dArr = new double[2];
        float[] fArr = new float[64];
        double Ads_d9 = 0.0d;
        if (d3 > 0.0d) {
            double Graphics_d10 = 0.0d;
            double UI_d11 = 0.0d;
            int UI_i9 = 0;
            Ads_z = false;
            while (true) {
                d = d3;
                if (f6rOkeW(ul9uLJUM, ((UI_i9 * d) / 32.0d) + (d8 - (d3 / 2.0d)), dArr)) {
                    Ads_z = true;
                }
                double d12 = dArr[0] * d6 * d4;
                double d13 = dArr[1] * d7 * d5;
                if (UI_i9 > 0) {
                    double d14 = d12 - Graphics_d10;
                    double d15 = d13 - UI_d11;
                    Ads_d9 = Math.sqrt((d15 * d15) + (d14 * d14)) + Ads_d9;
                }
                if (UI_i9 == 32) {
                    break;
                }
                UI_i9++;
                Graphics_d10 = d12;
                UI_d11 = d13;
                d3 = d;
            }
            i6 = 1;
            i4 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(Ads_d9 / 2.0d), 1, 32);
        } else {
            d = d3;
            i4 = 1;
            Ads_z = false;
        }
        boolean z2 = Ads_z;
        for (int i10 = 0; i10 < i4; i10 = i5 + 1) {
            if (i4 == i6) {
                i5 = i10;
                d2 = d8;
            } else {
                i5 = i10;
                d2 = (((i10 + 0.5d) * d) / i4) + (d8 - (d / 2.0d));
            }
            if (f6rOkeW(ul9uLJUM, d2, dArr)) {
                z2 = true;
            }
            int i11 = i5 * 2;
            fArr[i11] = (float) (dArr[0] * d6);
            i6 = 1;
            fArr[i11 + 1] = (float) (dArr[1] * d7);
        }
        return new axyRfDbMm(i4, z2, fArr);
    }

    public static RC02H ul9uLJUM(int i, Map map) {
        double d = 1.0d / (i >= 1 ? i : 1);
        map.getClass();
        Float f = (Float) map.get("speed");
        float floatValue = f != null ? f.floatValue() : 41.0f;
        if (floatValue < TimelineKeyframeEngine.ezDzCv6) {
            floatValue = 0.0f;
        }
        float f2 = floatValue / 5.0f;
        Float f3 = (Float) map.get("slideTwitches");
        float floatValue2 = f3 != null ? f3.floatValue() : 1.0f;
        if (floatValue2 < TimelineKeyframeEngine.ezDzCv6) {
            floatValue2 = 0.0f;
        }
        float f4 = f2 * floatValue2;
        if (f4 > 240.0f) {
            f4 = 240.0f;
        }
        double d2 = f4;
        double d3 = d2 > 0.0d ? 1.0d / d2 : 0.0d;
        Float f5 = (Float) map.get("easeInFrames");
        float floatValue3 = f5 != null ? f5.floatValue() : 1.0f;
        if (floatValue3 < TimelineKeyframeEngine.ezDzCv6) {
            floatValue3 = 0.0f;
        }
        double d4 = floatValue3 * d;
        Float f6 = (Float) map.get("easeOutFrames");
        float floatValue4 = f6 != null ? f6.floatValue() : 1.0f;
        if (floatValue4 < TimelineKeyframeEngine.ezDzCv6) {
            floatValue4 = 0.0f;
        }
        double d5 = floatValue4 * d;
        Float UI_f7 = (Float) map.get("amount");
        float floatValue5 = UI_f7 != null ? UI_f7.floatValue() : 1.0f;
        if (floatValue5 < TimelineKeyframeEngine.ezDzCv6) {
            floatValue5 = 0.0f;
        }
        double d6 = floatValue5;
        Float f8 = (Float) map.get("slideAmount");
        float floatValue6 = f8 != null ? f8.floatValue() : 50.0f;
        if (floatValue6 < TimelineKeyframeEngine.ezDzCv6) {
            floatValue6 = 0.0f;
        }
        double d7 = d6 * floatValue6 * 0.003000000026077032d;
        Float Ads_f9 = (Float) map.get("randomizeMin");
        double j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Ads_f9 != null ? Ads_f9.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        double floatValue7 = ((((Float) map.get("slideDirection")) != null ? r5.floatValue() : 0.0f) * 3.141592653589793d) / 180.0d;
        Float f10 = (Float) map.get("slideSpread");
        double j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f10 != null ? f10.floatValue() : 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Float f11 = (Float) map.get("slideTendency");
        return new RC02H(d3, d4, d5, d7, j8bBm6Bc, floatValue7, j8bBm6Bc2, EffectDef_p54LN8d.j8bBm6Bc(f11 != null ? f11.floatValue() : 0.0f, -1.0f, 1.0f), ((((Float) map.get("slideSeed")) != null ? r5.floatValue() : TimelineKeyframeEngine.ezDzCv6) * 7001.0d) + ((((Float) map.get("seed")) != null ? r5.floatValue() : 0.0f) * 7.0d), (EffectDef_p54LN8d.j8bBm6Bc(((Float) map.get("slideMotionBlur")) != null ? r0.floatValue() : 100.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0d) * d);
    }

    public static double whjgU(double d, double d2) {
        double d3 = d * 0.1031d;
        double floor = d3 - Math.floor(d3);
        double d4 = d2 * 0.1031d;
        double floor2 = d4 - Math.floor(d4);
        double d5 = 33.33d + floor;
        double d6 = floor2 * d5;
        double d7 = (d5 * floor) + d6 + ((floor2 + 33.33d) * floor);
        double d8 = floor + d7;
        double Ads_d9 = (floor2 + d7 + d8) * d8;
        return Ads_d9 - Math.floor(Ads_d9);
    }
}
