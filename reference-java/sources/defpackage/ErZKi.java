package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ErZKi {
    public static final float[] f6rOkeW;
    public static final float[] whjgU;

    static {
        float[] fArr = new float[16384];
        for (int i = 0; i < 16384; i++) {
            fArr[i] = (float) Math.cos((i * 6.283185307179586d) / 32768.0d);
        }
        f6rOkeW = fArr;
        float[] fArr2 = new float[16384];
        for (int i2 = 0; i2 < 16384; i2++) {
            fArr2[i2] = -((float) Math.sin((i2 * 6.283185307179586d) / 32768.0d));
        }
        whjgU = fArr2;
    }

    public static float[] f6rOkeW(WM98S7JRC wm98s7jrc, double d, fMqRtYF0 fmqrtyf0, MediaCodec_khwFzL khwfzl) {
        double d2;
        double d3;
        short[] sArr = wm98s7jrc.whjgU;
        float f = fmqrtyf0.whjgU;
        float f2 = fmqrtyf0.f6rOkeW;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(fmqrtyf0.ezDzCv6, 1, 256);
        float[] fArr = new float[Nz1TwXGk];
        int i = wm98s7jrc.f6rOkeW;
        if (i > 0 && sArr.length != 0) {
            int i2 = 32768;
            int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj((fmqrtyf0.ul9uLJUM / 1000.0f) * i), 64, 32768);
            int i3 = 1;
            while (i3 < Nz1TwXGk2 && i3 < 32768) {
                i3 <<= 1;
            }
            float[] fArr2 = (float[]) khwfzl.AAWjF6fH;
            float[] fArr3 = (float[]) khwfzl.QVd7WzeM;
            double d4 = i;
            int OR3ZV9Ue = ModelVideoImportPipeline.OR3ZV9Ue(((d + fmqrtyf0.l844Z) / 1000.0d) * d4) - (Nz1TwXGk2 / 2);
            int i4 = 0;
            boolean Ads_z = false;
            while (i4 < Nz1TwXGk2) {
                int i5 = i2;
                int i6 = OR3ZV9Ue + i4;
                if (i6 < 0 || i6 >= sArr.length) {
                    d3 = d4;
                    fArr2[i4] = 0.0f;
                    fArr3[i4] = 0.0f;
                } else {
                    short s = sArr[i6];
                    if (s != 0) {
                        Ads_z = true;
                    }
                    d3 = d4;
                    fArr2[i4] = (s / 32768.0f) * (0.5f - (((float) Math.cos((i4 * 6.283185307179586d) / Nz1TwXGk2)) * 0.5f));
                    fArr3[i4] = 0.0f;
                }
                i4++;
                i2 = i5;
                d4 = d3;
            }
            double d5 = d4;
            int i7 = i2;
            if (Ads_z) {
                Arrays.fill(fArr2, Nz1TwXGk2, i3, TimelineKeyframeEngine.ezDzCv6);
                Arrays.fill(fArr3, Nz1TwXGk2, i3, TimelineKeyframeEngine.ezDzCv6);
                int Ads_i8 = 0;
                for (int UI_i9 = 1; UI_i9 < i3; UI_i9++) {
                    int i10 = i3 >> 1;
                    while ((Ads_i8 & i10) != 0) {
                        Ads_i8 ^= i10;
                        i10 >>= 1;
                    }
                    Ads_i8 |= i10;
                    if (UI_i9 < Ads_i8) {
                        float f3 = fArr2[UI_i9];
                        fArr2[UI_i9] = fArr2[Ads_i8];
                        fArr2[Ads_i8] = f3;
                        float f4 = fArr3[UI_i9];
                        fArr3[UI_i9] = fArr3[Ads_i8];
                        fArr3[Ads_i8] = f4;
                    }
                }
                for (int i11 = 2; i11 <= i3; i11 <<= 1) {
                    int i12 = i11 >> 1;
                    int i13 = i7 / i11;
                    for (int i14 = 0; i14 < i3; i14 += i11) {
                        for (int i15 = 0; i15 < i12; i15++) {
                            int i16 = i15 * i13;
                            float f5 = f6rOkeW[i16];
                            float f6 = whjgU[i16];
                            int i17 = i14 + i15;
                            int i18 = i17 + i12;
                            float UI_f7 = fArr2[i18];
                            float f8 = fArr3[i18];
                            float Ads_f9 = (UI_f7 * f5) - (f8 * f6);
                            float f10 = (f8 * f5) + (UI_f7 * f6);
                            fArr2[i18] = fArr2[i17] - Ads_f9;
                            fArr3[i18] = fArr3[i17] - f10;
                            fArr2[i17] = fArr2[i17] + Ads_f9;
                            fArr3[i17] = fArr3[i17] + f10;
                        }
                    }
                }
                double d6 = i3;
                double d7 = 0.5d;
                double d8 = d6 * 0.5d * 0.375d * Nz1TwXGk2 * 0.5d;
                double Ads_d9 = d5 / d6;
                double max = Math.max(TimelineKeyframeEngine.ezDzCv6, Math.min(f2, f));
                double max2 = Math.max(Math.max(f2, f) - max, 0.001d);
                int i19 = i3 / 2;
                int i20 = 0;
                while (i20 < Nz1TwXGk) {
                    double Graphics_d10 = Ads_d9;
                    double UI_d11 = Nz1TwXGk;
                    int DataModel_i21 = i20 + 1;
                    double d12 = (((i20 * max2) / UI_d11) + max) / Graphics_d10;
                    double d13 = (((DataModel_i21 * max2) / UI_d11) + max) / Graphics_d10;
                    float[] fArr4 = fArr3;
                    double d14 = max2;
                    int floor = ((int) Math.floor(d12 + d7)) - 1;
                    if (floor < 0) {
                        floor = 0;
                    }
                    int min = Math.min(((int) Math.floor(d13 + d7)) + 1, i19);
                    double d15 = 0.0d;
                    int i22 = i20;
                    if (floor <= min) {
                        while (true) {
                            double d16 = floor;
                            double max3 = Math.max(d12, d16 - d7);
                            double min2 = Math.min(d13, d16 + d7);
                            if (min2 > max3) {
                                d2 = d13;
                                double d17 = fArr2[floor];
                                double d18 = fArr4[floor];
                                d15 = (((d18 * d18) + (d17 * d17)) * (min2 - max3)) + d15;
                            } else {
                                d2 = d13;
                            }
                            if (floor != min) {
                                floor++;
                                d13 = d2;
                                d7 = 0.5d;
                            }
                        }
                    }
                    fArr[i22] = EffectDef_p54LN8d.j8bBm6Bc((float) (Math.sqrt(d15 / d8) * 2.0d), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    d7 = 0.5d;
                    fArr3 = fArr4;
                    Ads_d9 = Graphics_d10;
                    i20 = DataModel_i21;
                    max2 = d14;
                }
            }
        }
        return fArr;
    }
}
