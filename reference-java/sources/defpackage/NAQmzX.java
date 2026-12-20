package defpackage;

import android.graphics.Color;

/* loaded from: classes.dex */
public final class NAQmzX {
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final float whjgU;

    public /* synthetic */ NAQmzX(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
    }

    public static NAQmzX ezDzCv6(int i) {
        BVTLqjNS bVTLqjNS = BVTLqjNS.QVd7WzeM;
        float nRQYckxJL = ModelVideoImportPipeline.nRQYckxJL(Color.red(i));
        float nRQYckxJL2 = ModelVideoImportPipeline.nRQYckxJL(Color.green(i));
        float nRQYckxJL3 = ModelVideoImportPipeline.nRQYckxJL(Color.blue(i));
        float[][] fArr = ModelVideoImportPipeline.ul9uLJUM;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * nRQYckxJL3) + (fArr2[1] * nRQYckxJL2) + (fArr2[0] * nRQYckxJL);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * nRQYckxJL3) + (fArr3[1] * nRQYckxJL2) + (fArr3[0] * nRQYckxJL);
        float[] fArr4 = fArr[2];
        float f3 = (nRQYckxJL3 * fArr4[2]) + (nRQYckxJL2 * fArr4[1]) + (nRQYckxJL * fArr4[0]);
        float[][] fArr5 = ModelVideoImportPipeline.f6rOkeW;
        float[] fArr6 = fArr5[0];
        float f4 = (fArr6[2] * f3) + (fArr6[1] * f2) + (fArr6[0] * f);
        float[] fArr7 = fArr5[1];
        float f5 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr5[2];
        float f6 = (f3 * fArr8[2]) + (f2 * fArr8[1]) + (f * fArr8[0]);
        float[] fArr9 = bVTLqjNS.HFMOOd6dn;
        float UI_f7 = bVTLqjNS.ADIKda;
        float f8 = bVTLqjNS.ul9uLJUM;
        float Ads_f9 = bVTLqjNS.f6rOkeW;
        float f10 = fArr9[0] * f4;
        float f11 = fArr9[1] * f5;
        float f12 = fArr9[2] * f6;
        float f13 = bVTLqjNS.pCMOplmOO;
        float pow = (float) Math.pow((Math.abs(f10) * f13) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f11) * f13) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f12) * f13) / 100.0d, 0.42d);
        float signum = ((Math.signum(f10) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f11) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f12) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d = signum3;
        float f14 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) ((signum + signum2) - (d * 2.0d))) / 9.0f;
        float f16 = signum2 * 20.0f;
        float efpUr = x81uH1X.efpUr(signum3, 21.0f, (signum * 20.0f) + f16, 20.0f);
        float f17 = (((signum * 40.0f) + f16) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (atan2 < TimelineKeyframeEngine.ezDzCv6) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f18 = (3.1415927f * atan2) / 180.0f;
        float pow4 = ((float) Math.pow((f17 * bVTLqjNS.whjgU) / Ads_f9, bVTLqjNS.AAWjF6fH * f8)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f19 = Ads_f9 + 4.0f;
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, bVTLqjNS.UgSSdblux), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) atan2) < 20.14d ? atan2 + 360.0f : atan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * bVTLqjNS.l844Z) * bVTLqjNS.ezDzCv6) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (efpUr + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        Math.sqrt((r0 * f8) / f19);
        float f20 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((UI_f7 * pow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f18;
        return new NAQmzX(atan2, pow5, pow4, f20, log * ((float) Math.cos(d2)), log * ((float) Math.sin(d2)));
    }

    public static NAQmzX ul9uLJUM(float f, float f2, float f3) {
        BVTLqjNS bVTLqjNS = BVTLqjNS.QVd7WzeM;
        float f4 = bVTLqjNS.ul9uLJUM;
        Math.sqrt(f / 100.0d);
        float f5 = bVTLqjNS.f6rOkeW + 4.0f;
        float f6 = bVTLqjNS.ADIKda * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(r1))) * bVTLqjNS.ul9uLJUM) / f5);
        float UI_f7 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float log = ((float) Math.log((f6 * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new NAQmzX(f3, f2, f, UI_f7, log * ((float) Math.cos(d)), log * ((float) Math.sin(d)));
    }

    public int HFMOOd6dn(BVTLqjNS bVTLqjNS) {
        float f;
        float f2 = this.whjgU;
        double d = f2;
        float f3 = this.ezDzCv6;
        if (d != 0.0d) {
            double d2 = f3;
            if (d2 != 0.0d) {
                f = f2 / ((float) Math.sqrt(d2 / 100.0d));
                float f4 = bVTLqjNS.UgSSdblux;
                float f5 = bVTLqjNS.pCMOplmOO;
                float pow = (float) Math.pow(f / Math.pow(1.64d - Math.pow(0.29d, f4), 0.73d), 1.1111111111111112d);
                double d3 = (this.f6rOkeW * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
                float pow2 = bVTLqjNS.f6rOkeW * ((float) Math.pow(f3 / 100.0d, (1.0d / bVTLqjNS.ul9uLJUM) / bVTLqjNS.AAWjF6fH));
                float f6 = cos * 3846.1538f * bVTLqjNS.l844Z * bVTLqjNS.ezDzCv6;
                float UI_f7 = pow2 / bVTLqjNS.whjgU;
                float sin = (float) Math.sin(d3);
                float cos2 = (float) Math.cos(d3);
                float wG8XtF = (((0.305f + UI_f7) * 23.0f) * pow) / (((pow * 108.0f) * sin) + v9PYFr2V.wG8XtF(pow, 11.0f, cos2, f6 * 23.0f));
                float f8 = cos2 * wG8XtF;
                float Ads_f9 = wG8XtF * sin;
                float f10 = UI_f7 * 460.0f;
                float efpUr = x81uH1X.efpUr(Ads_f9, 288.0f, (451.0f * f8) + f10, 1403.0f);
                float YjE2wtb2 = H6OWkXZ5h.YjE2wtb2(Ads_f9, 261.0f, f10 - (891.0f * f8), 1403.0f);
                float YjE2wtb22 = H6OWkXZ5h.YjE2wtb2(Ads_f9, 6300.0f, f10 - (f8 * 220.0f), 1403.0f);
                float f11 = 100.0f / f5;
                float signum = Math.signum(efpUr) * f11 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(efpUr) * 27.13d) / (400.0d - Math.abs(efpUr))), 2.380952380952381d));
                float signum2 = Math.signum(YjE2wtb2) * f11 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(YjE2wtb2) * 27.13d) / (400.0d - Math.abs(YjE2wtb2))), 2.380952380952381d));
                float signum3 = Math.signum(YjE2wtb22) * f11 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(YjE2wtb22) * 27.13d) / (400.0d - Math.abs(YjE2wtb22))), 2.380952380952381d));
                float[] fArr = bVTLqjNS.HFMOOd6dn;
                float f12 = signum / fArr[0];
                float f13 = signum2 / fArr[1];
                float f14 = signum3 / fArr[2];
                float[][] fArr2 = ModelVideoImportPipeline.whjgU;
                float[] fArr3 = fArr2[0];
                float f15 = (fArr3[2] * f14) + (fArr3[1] * f13) + (fArr3[0] * f12);
                float[] fArr4 = fArr2[1];
                float f16 = (fArr4[2] * f14) + (fArr4[1] * f13) + (fArr4[0] * f12);
                float[] fArr5 = fArr2[2];
                return BV1igo.f6rOkeW(f15, f16, (f14 * fArr5[2]) + (f13 * fArr5[1]) + (f12 * fArr5[0]));
            }
        }
        f = TimelineKeyframeEngine.ezDzCv6;
        float f42 = bVTLqjNS.UgSSdblux;
        float f52 = bVTLqjNS.pCMOplmOO;
        float pow3 = (float) Math.pow(f / Math.pow(1.64d - Math.pow(0.29d, f42), 0.73d), 1.1111111111111112d);
        double d32 = (this.f6rOkeW * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d32) + 3.8d)) * 0.25f;
        float pow22 = bVTLqjNS.f6rOkeW * ((float) Math.pow(f3 / 100.0d, (1.0d / bVTLqjNS.ul9uLJUM) / bVTLqjNS.AAWjF6fH));
        float f62 = cos3 * 3846.1538f * bVTLqjNS.l844Z * bVTLqjNS.ezDzCv6;
        float f72 = pow22 / bVTLqjNS.whjgU;
        float sin2 = (float) Math.sin(d32);
        float cos22 = (float) Math.cos(d32);
        float wG8XtF2 = (((0.305f + f72) * 23.0f) * pow3) / (((pow3 * 108.0f) * sin2) + v9PYFr2V.wG8XtF(pow3, 11.0f, cos22, f62 * 23.0f));
        float f82 = cos22 * wG8XtF2;
        float f92 = wG8XtF2 * sin2;
        float f102 = f72 * 460.0f;
        float efpUr2 = x81uH1X.efpUr(f92, 288.0f, (451.0f * f82) + f102, 1403.0f);
        float YjE2wtb23 = H6OWkXZ5h.YjE2wtb2(f92, 261.0f, f102 - (891.0f * f82), 1403.0f);
        float YjE2wtb222 = H6OWkXZ5h.YjE2wtb2(f92, 6300.0f, f102 - (f82 * 220.0f), 1403.0f);
        float f112 = 100.0f / f52;
        float signum4 = Math.signum(efpUr2) * f112 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(efpUr2) * 27.13d) / (400.0d - Math.abs(efpUr2))), 2.380952380952381d));
        float signum22 = Math.signum(YjE2wtb23) * f112 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(YjE2wtb23) * 27.13d) / (400.0d - Math.abs(YjE2wtb23))), 2.380952380952381d));
        float signum32 = Math.signum(YjE2wtb222) * f112 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(YjE2wtb222) * 27.13d) / (400.0d - Math.abs(YjE2wtb222))), 2.380952380952381d));
        float[] fArr6 = bVTLqjNS.HFMOOd6dn;
        float f122 = signum4 / fArr6[0];
        float f132 = signum22 / fArr6[1];
        float f142 = signum32 / fArr6[2];
        float[][] fArr22 = ModelVideoImportPipeline.whjgU;
        float[] fArr32 = fArr22[0];
        float f152 = (fArr32[2] * f142) + (fArr32[1] * f132) + (fArr32[0] * f122);
        float[] fArr42 = fArr22[1];
        float f162 = (fArr42[2] * f142) + (fArr42[1] * f132) + (fArr42[0] * f122);
        float[] fArr52 = fArr22[2];
        return BV1igo.f6rOkeW(f152, f162, (f142 * fArr52[2]) + (f132 * fArr52[1]) + (f122 * fArr52[0]));
    }

    public float UgSSdblux(float f) {
        return 1.0f - (((f - (this.whjgU / 2.0f)) - this.ul9uLJUM) / this.UgSSdblux);
    }

    public float f6rOkeW(float f) {
        return (this.f6rOkeW / 2.0f) + (f * this.l844Z) + this.ezDzCv6;
    }

    public float l844Z(float f) {
        return ((f - (this.f6rOkeW / 2.0f)) - this.ezDzCv6) / this.l844Z;
    }

    public float whjgU(float f) {
        return (this.whjgU / 2.0f) + ((1.0f - f) * this.UgSSdblux) + this.ul9uLJUM;
    }
}
