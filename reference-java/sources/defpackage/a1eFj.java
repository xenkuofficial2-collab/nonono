package defpackage;

/* loaded from: classes.dex */
public final class a1eFj {
    public final float[] AAWjF6fH;
    public final int ADIKda;
    public final float HFMOOd6dn;
    public final float UgSSdblux;
    public final boolean ezDzCv6;
    public final int f6rOkeW;
    public final float l844Z;
    public final float[] pCMOplmOO;
    public final float ul9uLJUM;
    public final int whjgU;

    public a1eFj(int i, int i2, boolean Ads_z, float f, float f2, float f3, float f4, float[] fArr) {
        float[] fArr2;
        int i3;
        float[] fArr3 = fArr;
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = f;
        this.l844Z = f2;
        this.UgSSdblux = f3;
        this.HFMOOd6dn = f4;
        this.pCMOplmOO = fArr3;
        int i4 = i + 3;
        this.ADIKda = i4;
        int i5 = i2 + 3;
        int i6 = 1;
        if (i < 1 || i2 < 1) {
            fArr2 = new float[0];
        } else {
            int i7 = i4 * 2;
            fArr2 = new float[i5 * i7];
            int Ads_i8 = i + 1;
            int UI_i9 = 2;
            if (i2 >= 0) {
                int i10 = 0;
                while (true) {
                    if (i >= 0) {
                        int i11 = 0;
                        while (true) {
                            int i12 = i11 + 1;
                            int i13 = (((i10 + 1) * i4) + i12) * UI_i9;
                            int i14 = ((i10 * Ads_i8) + i11) * UI_i9;
                            int i15 = i14 + 1;
                            if (i15 < fArr3.length) {
                                float f5 = fArr3[i14];
                                float f6 = this.ul9uLJUM;
                                i3 = i6;
                                float UI_f7 = f5 - ((((this.UgSSdblux - f6) * i11) / this.f6rOkeW) + f6);
                                float f8 = fArr[i15];
                                float Ads_f9 = this.l844Z;
                                float f10 = f8 - ((((this.HFMOOd6dn - Ads_f9) * i10) / this.whjgU) + Ads_f9);
                                fArr2[i13] = Math.abs(UI_f7) > Float.MAX_VALUE ? 0.0f : UI_f7;
                                fArr2[i13 + 1] = Math.abs(f10) > Float.MAX_VALUE ? 0.0f : f10;
                            } else {
                                i3 = i6;
                            }
                            if (i11 == i) {
                                break;
                            }
                            i6 = i3;
                            fArr3 = fArr;
                            i11 = i12;
                            UI_i9 = 2;
                        }
                    } else {
                        i3 = i6;
                    }
                    if (i10 == i2) {
                        break;
                    }
                    i10++;
                    i6 = i3;
                    fArr3 = fArr;
                    UI_i9 = 2;
                }
            } else {
                i3 = 1;
            }
            int i16 = i2 + 1;
            int i17 = i3;
            if (i17 <= i16) {
                int i18 = i17;
                while (true) {
                    int i19 = i18 * i4;
                    for (int i20 = 0; i20 < 2; i20++) {
                        fArr2[(i19 * 2) + i20] = (fArr2[x81uH1X.u7AVZt5(i19, i17, 2, i20)] * 2.0f) - fArr2[x81uH1X.u7AVZt5(i19, 2, 2, i20)];
                        int DataModel_i21 = i19 + i;
                        fArr2[x81uH1X.u7AVZt5(DataModel_i21, 2, 2, i20)] = (fArr2[x81uH1X.u7AVZt5(DataModel_i21, i17, 2, i20)] * 2.0f) - fArr2[(DataModel_i21 * 2) + i20];
                    }
                    if (i18 == i16) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            for (int i22 = 0; i22 < i4; i22++) {
                for (int i23 = 0; i23 < 2; i23++) {
                    fArr2[(i22 * 2) + i23] = (fArr2[x81uH1X.u7AVZt5(i4, i22, 2, i23)] * 2.0f) - fArr2[x81uH1X.u7AVZt5(i7, i22, 2, i23)];
                    fArr2[((((i2 + 2) * i4) + i22) * 2) + i23] = (fArr2[(((i16 * i4) + i22) * 2) + i23] * 2.0f) - fArr2[(((i2 * i4) + i22) * 2) + i23];
                }
            }
        }
        this.AAWjF6fH = fArr2;
    }

    public final long f6rOkeW() {
        long floatToRawIntBits = (((((((((((((this.f6rOkeW ^ (-3750763034362895579L)) * 1099511628211L) ^ this.whjgU) * 1099511628211L) ^ (this.ezDzCv6 ? 1L : 0L)) * 1099511628211L) ^ Float.floatToRawIntBits(this.ul9uLJUM)) * 1099511628211L) ^ Float.floatToRawIntBits(this.l844Z)) * 1099511628211L) ^ Float.floatToRawIntBits(this.UgSSdblux)) * 1099511628211L) ^ Float.floatToRawIntBits(this.HFMOOd6dn)) * 1099511628211L;
        for (int i = 0; i < this.pCMOplmOO.length; i++) {
            floatToRawIntBits = (floatToRawIntBits ^ Float.floatToRawIntBits(r8[i])) * 1099511628211L;
        }
        return floatToRawIntBits;
    }

    public final void whjgU(float f, float f2, int i, float[] fArr) {
        float f3;
        float f4;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        int i2;
        float Ads_f9;
        float f10 = this.UgSSdblux;
        float f11 = this.ul9uLJUM;
        float f12 = f10 - f11;
        float f13 = this.HFMOOd6dn;
        float f14 = this.l844Z;
        float f15 = f13 - f14;
        float[] fArr2 = this.AAWjF6fH;
        int i3 = 1;
        if (fArr2.length == 0 || Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE) {
            fArr[i] = f;
            fArr[i + 1] = f2;
            return;
        }
        float f16 = TimelineKeyframeEngine.ezDzCv6;
        int i4 = this.f6rOkeW;
        float f17 = f12 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : ((f - f11) / f12) * i4;
        int i5 = this.whjgU;
        float f18 = f15 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : ((f2 - f14) / f15) * i5;
        if (Math.abs(f17) > Float.MAX_VALUE || Math.abs(f18) > Float.MAX_VALUE) {
            fArr[i] = f;
            fArr[i + 1] = f2;
            return;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(f17), 0, i4 - 1);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(f18), 0, i5 - 1);
        float f19 = f17 - Nz1TwXGk;
        float f20 = f18 - Nz1TwXGk2;
        float f21 = 1.0f;
        boolean Ads_z = this.ezDzCv6;
        if (!Ads_z) {
            f5 = 0.0f;
            f6 = 1.0f - f19;
            f4 = 4.0f;
            f3 = 0.0f;
        } else if (f19 < TimelineKeyframeEngine.ezDzCv6) {
            float f22 = f19 * (-0.5f);
            f19 *= 0.5f;
            f6 = 1.0f;
            f5 = f22;
            f4 = 4.0f;
            f3 = 0.0f;
        } else if (f19 > 1.0f) {
            float f23 = f19 - 1.0f;
            f5 = 0.0f;
            f6 = f23 * (-0.5f);
            f4 = 4.0f;
            f16 = f23 * 0.5f;
            f3 = 0.0f;
            f19 = 1.0f;
        } else {
            f3 = 0.0f;
            float f24 = f19 * f19;
            float f25 = f24 * f19;
            f4 = 4.0f;
            f5 = (((f24 * 2.0f) + (-f19)) - f25) * 0.5f;
            float f26 = f25 * 3.0f;
            f6 = ((2.0f - (f24 * 5.0f)) + f26) * 0.5f;
            f19 = (((f24 * 4.0f) + f19) - f26) * 0.5f;
            f16 = ((-f24) + f25) * 0.5f;
        }
        if (!Ads_z) {
            f21 = 1.0f - f20;
            UI_f7 = f3;
            f8 = UI_f7;
        } else if (f20 < f3) {
            f8 = (-0.5f) * f20;
            f20 *= 0.5f;
            UI_f7 = f3;
        } else if (f20 > 1.0f) {
            float f27 = f20 - 1.0f;
            float f28 = (-0.5f) * f27;
            UI_f7 = f27 * 0.5f;
            f20 = 1.0f;
            f21 = f28;
            f8 = f3;
        } else {
            float f29 = f20 * f20;
            float f30 = f29 * f20;
            float f31 = (((f29 * 2.0f) + (-f20)) - f30) * 0.5f;
            float f32 = 3.0f * f30;
            float f33 = ((2.0f - (5.0f * f29)) + f32) * 0.5f;
            f20 = (((f29 * f4) + f20) - f32) * 0.5f;
            UI_f7 = ((-f29) + f30) * 0.5f;
            f8 = f31;
            f21 = f33;
        }
        float f34 = f3;
        float f35 = f34;
        int i6 = 0;
        while (i6 < 4) {
            float f36 = i6 != 0 ? i6 != i3 ? i6 != 2 ? UI_f7 : f20 : f21 : f8;
            if (f36 == f3) {
                Ads_f9 = f20;
                i2 = i3;
            } else {
                i2 = i3;
                Ads_f9 = f20;
                int ul9uLJUM = lwH0w.ul9uLJUM(Nz1TwXGk2 + i6, this.ADIKda, Nz1TwXGk, 2);
                f34 += ((fArr2[ul9uLJUM + 6] * f16) + (fArr2[ul9uLJUM + 4] * f19) + (fArr2[ul9uLJUM + 2] * f6) + (fArr2[ul9uLJUM] * f5)) * f36;
                f35 = (f36 * ((fArr2[ul9uLJUM + 7] * f16) + (fArr2[ul9uLJUM + 5] * f19) + (fArr2[ul9uLJUM + 3] * f6) + (fArr2[ul9uLJUM + 1] * f5))) + f35;
            }
            i6++;
            i3 = i2;
            f20 = Ads_f9;
        }
        fArr[i] = f + f34;
        fArr[i + 1] = f2 + f35;
    }
}
