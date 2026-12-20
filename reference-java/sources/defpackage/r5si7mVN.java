package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class r5si7mVN {
    public float AAWjF6fH;
    public float ADIKda;
    public float ETXmI;
    public float HFMOOd6dn;
    public int LjzdkTaiR;
    public float O6GpiiET;
    public float QVd7WzeM;
    public float UgSSdblux;
    public float[] YjE2wtb2;
    public float efpUr;
    public float ezDzCv6;
    public final int f6rOkeW;
    public float kYyJL6z;
    public float pCMOplmOO;
    public float qLct9R1Ik;
    public float rGxYDgGQl;
    public int rj2oTU;
    public float ul9uLJUM;
    public float v1apS;
    public float[] wDcZsq;
    public float wG8XtF;
    public float whjgU = 1.0f;
    public float l844Z = 1.0f;
    public float yzolvGg = 1.0f;
    public float LyrUgTu = 1.0f;
    public float wZgCypW = 1.0f;
    public float K9OlLG = 1.0f;
    public float VqSO4Lt = 1.0f;
    public float u7AVZt5 = 1.0f;
    public float nccOKIk2y = 1.0f;

    public r5si7mVN(int i) {
        this.f6rOkeW = i;
    }

    public final void HFMOOd6dn(float[] fArr) {
        float[] copyOf;
        float[] fArr2 = this.YjE2wtb2;
        if (fArr2 != null) {
            copyOf = new float[9];
            for (int i = 0; i < 9; i++) {
                int i2 = i % 3;
                int i3 = (i / 3) * 3;
                copyOf[i] = (fArr2[i3 + 2] * fArr[i2 + 6]) + (fArr2[i3 + 1] * fArr[i2 + 3]) + (fArr2[i3] * fArr[i2]);
            }
        } else {
            copyOf = Arrays.copyOf(fArr, fArr.length);
        }
        this.YjE2wtb2 = copyOf;
    }

    public final void UgSSdblux(float f, float f2, float f3, float f4) {
        this.whjgU = 1.0f;
        this.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
        this.ul9uLJUM = TimelineKeyframeEngine.ezDzCv6;
        this.l844Z = 1.0f;
        this.UgSSdblux = f - f3;
        this.HFMOOd6dn = f2 - f4;
    }

    public final float ezDzCv6() {
        return this.ADIKda + this.QVd7WzeM;
    }

    public final void f6rOkeW(float f, float f2) {
        this.pCMOplmOO = (this.ul9uLJUM * f2) + (this.whjgU * f) + this.UgSSdblux;
        this.ADIKda = (this.l844Z * f2) + (this.ezDzCv6 * f) + this.HFMOOd6dn;
    }

    public final FLai6z l844Z(float f, float f2) {
        float f3;
        float f4;
        float f5;
        float[] fArr;
        FLai6z fLai6z;
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, this.yzolvGg);
        float cos = (float) Math.cos(this.ETXmI * 0.017453292f);
        float sin = (float) Math.sin(this.ETXmI * 0.017453292f);
        float f6 = cos * max;
        float UI_f7 = this.u7AVZt5;
        float f8 = f6 * UI_f7;
        float Ads_f9 = this.nccOKIk2y;
        float f10 = (-sin) * max * Ads_f9;
        float f11 = sin * max * UI_f7;
        float f12 = f6 * Ads_f9;
        float f13 = this.whjgU;
        float f14 = this.ezDzCv6;
        float f15 = (f10 * f14) + (f8 * f13);
        float f16 = (f14 * f12) + (f13 * f11);
        float f17 = this.ul9uLJUM;
        float f18 = this.l844Z;
        float f19 = (f10 * f18) + (f8 * f17);
        float f20 = (f18 * f12) + (f17 * f11);
        float f21 = this.UgSSdblux - this.pCMOplmOO;
        float f22 = this.HFMOOd6dn - this.ADIKda;
        float f23 = (f22 * f10) + (f21 * f8);
        float f24 = (f22 * f12) + (f21 * f11);
        float whjgU = whjgU();
        float ezDzCv6 = ezDzCv6();
        float[] fArr2 = this.YjE2wtb2;
        float f25 = this.efpUr + this.wG8XtF;
        float[] fArr3 = this.wDcZsq;
        if (fArr3 != null) {
            f3 = f11;
            f4 = f8;
            f5 = 1.0f;
            fArr = fArr3;
        } else if (fArr2 == null && f25 == TimelineKeyframeEngine.ezDzCv6) {
            fArr = null;
            f3 = f11;
            f4 = f8;
            f5 = 1.0f;
        } else {
            if (fArr2 == null) {
                fArr2 = Timeline_lw0.ezDzCv6;
            }
            f5 = 1.0f;
            float f26 = fArr2[0] * f15;
            float f27 = fArr2[3] * f15;
            float f28 = fArr2[6];
            float f29 = fArr2[7];
            float f30 = fArr2[0];
            float f31 = fArr2[1];
            float f32 = fArr2[3];
            f3 = f11;
            float f33 = fArr2[4];
            f4 = f8;
            fArr = new float[]{(fArr2[1] * f16) + f26, (fArr2[4] * f16) + f27, (f29 * f16) + (f28 * f15), TimelineKeyframeEngine.ezDzCv6, (f31 * f20) + (f30 * f19), (f33 * f20) + (f32 * f19), (f29 * f20) + (f28 * f19), TimelineKeyframeEngine.ezDzCv6, fArr2[2] * max, fArr2[5] * max, fArr2[8] * max, TimelineKeyframeEngine.ezDzCv6, x81uH1X.kYyJL6z(f31, f24, f30 * f23, whjgU), x81uH1X.kYyJL6z(f33, f24, f32 * f23, ezDzCv6), x81uH1X.kYyJL6z(fArr2[7], f24, fArr2[6] * f23, f25), 1.0f};
        }
        if (fArr == null && this.u7AVZt5 == f5 && this.nccOKIk2y == f5) {
            float f34 = this.whjgU;
            float f35 = this.ezDzCv6;
            float f36 = (f10 * f35) + (f4 * f34);
            float f37 = (f35 * f12) + (f3 * f34);
            float f38 = this.ul9uLJUM;
            float f39 = this.l844Z;
            float f40 = (f10 * f39) + (f4 * f38);
            float f41 = (f39 * f12) + (f3 * f38);
            float f42 = this.UgSSdblux;
            float f43 = this.HFMOOd6dn;
            float kYyJL6z = x81uH1X.kYyJL6z(f10, f43, f4 * f42, whjgU);
            float f44 = this.pCMOplmOO;
            float f45 = this.ADIKda;
            fLai6z = new FLai6z(f36, f37, f40, f41, kYyJL6z - ((f10 * f45) + (f4 * f44)), x81uH1X.kYyJL6z(f12, f43, f3 * f42, ezDzCv6) - ((f12 * f45) + (f3 * f44)), null, TimelineKeyframeEngine.ezDzCv6, 1048448);
        } else {
            fLai6z = fArr == null ? new FLai6z(f15, f16, f19, f20, f23 + whjgU, f24 + ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, 1048448) : new FLai6z(fArr[0], fArr[1], fArr[4], fArr[5], fArr[12], fArr[13], fArr, (fArr[6] * f2) + (fArr[2] * f) + fArr[14], 655232);
        }
        fLai6z.HFMOOd6dn = EffectDef_p54LN8d.j8bBm6Bc(this.LyrUgTu, TimelineKeyframeEngine.ezDzCv6, f5);
        fLai6z.pCMOplmOO = this.wZgCypW;
        fLai6z.ADIKda = this.K9OlLG;
        fLai6z.AAWjF6fH = this.VqSO4Lt;
        fLai6z.QVd7WzeM = this.qLct9R1Ik;
        fLai6z.ETXmI = this.rj2oTU;
        fLai6z.yzolvGg = EffectDef_p54LN8d.j8bBm6Bc(this.rGxYDgGQl, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        fLai6z.LyrUgTu = this.O6GpiiET;
        fLai6z.wZgCypW = this.v1apS;
        fLai6z.K9OlLG = this.LjzdkTaiR;
        fLai6z.rj2oTU = this.kYyJL6z;
        return fLai6z;
    }

    public final void pCMOplmOO(float f, float f2, float f3, float f4, int i) {
        if (f4 <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        if (this.qLct9R1Ik <= TimelineKeyframeEngine.ezDzCv6) {
            this.wZgCypW = f;
            this.K9OlLG = f2;
            this.VqSO4Lt = f3;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            this.qLct9R1Ik = f4;
            this.rj2oTU = i;
            return;
        }
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f4, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float f5 = this.wZgCypW;
        this.wZgCypW = v9PYFr2V.whjgU(f, f5, j8bBm6Bc, f5);
        float f6 = this.K9OlLG;
        this.K9OlLG = v9PYFr2V.whjgU(f2, f6, j8bBm6Bc, f6);
        float UI_f7 = this.VqSO4Lt;
        this.VqSO4Lt = v9PYFr2V.whjgU(f3, UI_f7, j8bBm6Bc, UI_f7);
        this.qLct9R1Ik = 1.0f - ((1.0f - j8bBm6Bc) * (1.0f - this.qLct9R1Ik));
        this.rj2oTU = i;
    }

    public final void ul9uLJUM(float f, float f2, float f3, float f4, float f5) {
        double d = f3 * 0.017453292f;
        float cos = ((float) Math.cos(d)) * 1.0f;
        float sin = ((float) Math.sin(d)) * 1.0f;
        this.whjgU = cos;
        this.ezDzCv6 = sin;
        this.ul9uLJUM = -sin;
        this.l844Z = cos;
        this.UgSSdblux = f - ((cos * f4) - (sin * f5));
        this.HFMOOd6dn = f2 - ((cos * f5) + (sin * f4));
    }

    public final float whjgU() {
        return this.pCMOplmOO + this.AAWjF6fH;
    }
}
