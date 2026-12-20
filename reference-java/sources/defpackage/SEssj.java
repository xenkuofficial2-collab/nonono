package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class SEssj {
    public final float HFMOOd6dn;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final float pCMOplmOO;
    public final float ul9uLJUM;
    public final float whjgU;

    public SEssj(float f, float f2, float f3, float f4, float f5, float f6, float UI_f7, float f8) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        this.HFMOOd6dn = UI_f7;
        this.pCMOplmOO = f8;
    }

    public static float UgSSdblux(float f, float[] fArr) {
        fArr.getClass();
        float hnbcH = vgE25n5N.hnbcH(fArr);
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        if (hnbcH <= TimelineKeyframeEngine.ezDzCv6 || f <= TimelineKeyframeEngine.ezDzCv6) {
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (f >= hnbcH) {
            return 1.0f;
        }
        int i = 1;
        int length = fArr.length - 1;
        while (i < length && fArr[i] < f) {
            i++;
        }
        int i2 = i - 1;
        float f3 = fArr[i2];
        float f4 = fArr[i];
        if (f4 > f3) {
            f2 = (f - f3) / (f4 - f3);
        }
        return (i2 + f2) / length;
    }

    public static SEssj whjgU(SEssj sEssj, float f, float f2, int i) {
        int i2 = i & 1;
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        float f4 = i2 != 0 ? sEssj.f6rOkeW : 0.0f;
        if ((i & 2) != 0) {
            f3 = sEssj.whjgU;
        }
        float f5 = f3;
        float f6 = sEssj.ezDzCv6;
        float UI_f7 = sEssj.ul9uLJUM;
        float f8 = sEssj.l844Z;
        float Ads_f9 = sEssj.UgSSdblux;
        if ((i & 64) != 0) {
            f = sEssj.HFMOOd6dn;
        }
        float f10 = f;
        if ((i & Token.CATCH) != 0) {
            f2 = sEssj.pCMOplmOO;
        }
        sEssj.getClass();
        return new SEssj(f4, f5, f6, UI_f7, f8, Ads_f9, f10, f2);
    }

    public final float HFMOOd6dn(float f) {
        boolean ezDzCv6 = ezDzCv6();
        float f2 = this.HFMOOd6dn;
        float f3 = this.f6rOkeW;
        return ezDzCv6 ? v9PYFr2V.whjgU(f2, f3, f, f3) : Analytics_js1.yzolvGg(f3, this.ezDzCv6, this.l844Z, f2, f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SEssj)) {
            return false;
        }
        SEssj sEssj = (SEssj) obj;
        return Float.compare(this.f6rOkeW, sEssj.f6rOkeW) == 0 && Float.compare(this.whjgU, sEssj.whjgU) == 0 && Float.compare(this.ezDzCv6, sEssj.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, sEssj.ul9uLJUM) == 0 && Float.compare(this.l844Z, sEssj.l844Z) == 0 && Float.compare(this.UgSSdblux, sEssj.UgSSdblux) == 0 && Float.compare(this.HFMOOd6dn, sEssj.HFMOOd6dn) == 0 && Float.compare(this.pCMOplmOO, sEssj.pCMOplmOO) == 0;
    }

    public final boolean ezDzCv6() {
        return this.ezDzCv6 == this.f6rOkeW && this.ul9uLJUM == this.whjgU && this.l844Z == this.HFMOOd6dn && this.UgSSdblux == this.pCMOplmOO;
    }

    public final float f6rOkeW(float f, float f2) {
        boolean ezDzCv6 = ezDzCv6();
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        if (ezDzCv6) {
            float f4 = this.HFMOOd6dn;
            float f5 = this.f6rOkeW;
            float f6 = f4 - f5;
            float UI_f7 = this.pCMOplmOO;
            float f8 = this.whjgU;
            float Ads_f9 = UI_f7 - f8;
            float f10 = (Ads_f9 * Ads_f9) + (f6 * f6);
            if (f10 <= 1.0E-9f) {
                return TimelineKeyframeEngine.ezDzCv6;
            }
            return EffectDef_p54LN8d.j8bBm6Bc((((f2 - f8) * Ads_f9) + ((f - f5) * f6)) / f10, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        }
        float f11 = Float.MAX_VALUE;
        int i = 0;
        int i2 = 0;
        while (true) {
            float f12 = i / 16.0f;
            float HFMOOd6dn = f - HFMOOd6dn(f12);
            float pCMOplmOO = f2 - pCMOplmOO(f12);
            float f13 = (pCMOplmOO * pCMOplmOO) + (HFMOOd6dn * HFMOOd6dn);
            if (f13 < f11) {
                i2 = i;
                f11 = f13;
            }
            if (i == 16) {
                break;
            }
            i++;
        }
        float f14 = (i2 - 1) / 16.0f;
        if (f14 >= TimelineKeyframeEngine.ezDzCv6) {
            f3 = f14;
        }
        float f15 = (i2 + 1) / 16.0f;
        float f16 = f15 <= 1.0f ? f15 : 1.0f;
        for (int i3 = 0; i3 < 20; i3++) {
            float f17 = f16 - f3;
            float f18 = (0.382f * f17) + f3;
            float f19 = (f17 * 0.618f) + f3;
            float HFMOOd6dn2 = f - HFMOOd6dn(f18);
            float pCMOplmOO2 = f2 - pCMOplmOO(f18);
            float f20 = (pCMOplmOO2 * pCMOplmOO2) + (HFMOOd6dn2 * HFMOOd6dn2);
            float HFMOOd6dn3 = f - HFMOOd6dn(f19);
            float pCMOplmOO3 = f2 - pCMOplmOO(f19);
            if (f20 < (pCMOplmOO3 * pCMOplmOO3) + (HFMOOd6dn3 * HFMOOd6dn3)) {
                f16 = f19;
            } else {
                f3 = f18;
            }
        }
        return (f3 + f16) / 2.0f;
    }

    public final int hashCode() {
        return Float.hashCode(this.pCMOplmOO) + lwH0w.whjgU(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final DataModel_yluye l844Z(float f) {
        boolean ezDzCv6 = ezDzCv6();
        float f2 = this.f6rOkeW;
        if (ezDzCv6) {
            float HFMOOd6dn = HFMOOd6dn(f);
            float pCMOplmOO = pCMOplmOO(f);
            float f3 = this.whjgU;
            SEssj sEssj = new SEssj(f2, f3, f2, f3, HFMOOd6dn, pCMOplmOO, HFMOOd6dn, pCMOplmOO);
            float f4 = this.HFMOOd6dn;
            float f5 = this.pCMOplmOO;
            return new DataModel_yluye(sEssj, new SEssj(HFMOOd6dn, pCMOplmOO, HFMOOd6dn, pCMOplmOO, f4, f5, f4, f5));
        }
        float f6 = this.ezDzCv6;
        float whjgU = v9PYFr2V.whjgU(f6, f2, f, f2);
        float UI_f7 = this.ul9uLJUM;
        float f8 = this.whjgU;
        float whjgU2 = v9PYFr2V.whjgU(UI_f7, f8, f, f8);
        float Ads_f9 = this.l844Z;
        float whjgU3 = v9PYFr2V.whjgU(Ads_f9, f6, f, f6);
        float f10 = this.UgSSdblux;
        float whjgU4 = v9PYFr2V.whjgU(f10, UI_f7, f, UI_f7);
        float f11 = this.HFMOOd6dn;
        float whjgU5 = v9PYFr2V.whjgU(f11, Ads_f9, f, Ads_f9);
        float f12 = this.pCMOplmOO;
        float whjgU6 = v9PYFr2V.whjgU(f12, f10, f, f10);
        float whjgU7 = v9PYFr2V.whjgU(whjgU3, whjgU, f, whjgU);
        float whjgU8 = v9PYFr2V.whjgU(whjgU4, whjgU2, f, whjgU2);
        float whjgU9 = v9PYFr2V.whjgU(whjgU5, whjgU3, f, whjgU3);
        float whjgU10 = v9PYFr2V.whjgU(whjgU6, whjgU4, f, whjgU4);
        float whjgU11 = v9PYFr2V.whjgU(whjgU9, whjgU7, f, whjgU7);
        float whjgU12 = v9PYFr2V.whjgU(whjgU10, whjgU8, f, whjgU8);
        return new DataModel_yluye(new SEssj(f2, f8, whjgU, whjgU2, whjgU7, whjgU8, whjgU11, whjgU12), new SEssj(whjgU11, whjgU12, whjgU9, whjgU10, whjgU5, whjgU6, f11, f12));
    }

    public final float pCMOplmOO(float f) {
        boolean ezDzCv6 = ezDzCv6();
        float f2 = this.pCMOplmOO;
        float f3 = this.whjgU;
        return ezDzCv6 ? v9PYFr2V.whjgU(f2, f3, f, f3) : Analytics_js1.yzolvGg(f3, this.ul9uLJUM, this.UgSSdblux, f2, f);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "Cubic(x0=", ", y0=", ", x1=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.ezDzCv6, ", y1=", this.ul9uLJUM, ", x2=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.l844Z, ", y2=", this.UgSSdblux, ", x3=");
        return lwH0w.wZgCypW(LjzdkTaiR, this.HFMOOd6dn, ", y3=", this.pCMOplmOO, ")");
    }

    public final float[] ul9uLJUM() {
        float[] fArr = new float[25];
        boolean ezDzCv6 = ezDzCv6();
        float f = this.whjgU;
        float f2 = this.f6rOkeW;
        if (!ezDzCv6) {
            int i = 1;
            float f3 = TimelineKeyframeEngine.ezDzCv6;
            while (true) {
                float f4 = i / 24.0f;
                float HFMOOd6dn = HFMOOd6dn(f4);
                float pCMOplmOO = pCMOplmOO(f4);
                float f5 = HFMOOd6dn - f2;
                float f6 = pCMOplmOO - f;
                f3 += (float) Math.sqrt((f6 * f6) + (f5 * f5));
                fArr[i] = f3;
                if (i == 24) {
                    break;
                }
                i++;
                f = pCMOplmOO;
                f2 = HFMOOd6dn;
            }
        } else {
            float UI_f7 = this.HFMOOd6dn - f2;
            float f8 = this.pCMOplmOO - f;
            float sqrt = (float) Math.sqrt((f8 * f8) + (UI_f7 * UI_f7));
            int i2 = 0;
            while (true) {
                fArr[i2] = (i2 * sqrt) / 24.0f;
                if (i2 == 24) {
                    break;
                }
                i2++;
            }
        }
        return fArr;
    }
}
