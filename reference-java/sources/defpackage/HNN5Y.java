package defpackage;

/* loaded from: classes.dex */
public final class HNN5Y {
    public final float HFMOOd6dn;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final float pCMOplmOO;
    public final float ul9uLJUM;
    public final float whjgU;

    public HNN5Y(float f, float f2, float f3, float f4, float f5, float f6, float UI_f7, float f8) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        this.HFMOOd6dn = UI_f7;
        this.pCMOplmOO = f8;
    }

    public static final float whjgU(float f, float f2, float f3, float f4) {
        float f5 = f + f4;
        return ((EffectDef_p54LN8d.j8bBm6Bc(Math.abs(((f5 - ((float) Math.floor(f5))) * 6.0f) - 3.0f) - 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f) * f3) + (1.0f - f3)) * f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HNN5Y)) {
            return false;
        }
        HNN5Y hnn5y = (HNN5Y) obj;
        return Float.compare(this.f6rOkeW, hnn5y.f6rOkeW) == 0 && Float.compare(this.whjgU, hnn5y.whjgU) == 0 && Float.compare(this.ezDzCv6, hnn5y.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, hnn5y.ul9uLJUM) == 0 && Float.compare(this.l844Z, hnn5y.l844Z) == 0 && Float.compare(this.UgSSdblux, hnn5y.UgSSdblux) == 0 && Float.compare(this.HFMOOd6dn, hnn5y.HFMOOd6dn) == 0 && Float.compare(this.pCMOplmOO, hnn5y.pCMOplmOO) == 0;
    }

    public final boolean ezDzCv6() {
        return (this.l844Z == TimelineKeyframeEngine.ezDzCv6 && this.UgSSdblux == TimelineKeyframeEngine.ezDzCv6 && this.HFMOOd6dn == TimelineKeyframeEngine.ezDzCv6) ? false : true;
    }

    public final void f6rOkeW(float f, float f2, float f3, float[] fArr) {
        float f4 = this.f6rOkeW - f;
        float f5 = this.ul9uLJUM;
        float f6 = (f4 * f5) + f;
        float whjgU = v9PYFr2V.whjgU(this.whjgU, f2, f5, f2);
        float whjgU2 = v9PYFr2V.whjgU(this.ezDzCv6, f3, f5, f3);
        float UI_f7 = this.l844Z;
        float f8 = this.HFMOOd6dn;
        float Ads_f9 = this.UgSSdblux;
        if (UI_f7 == TimelineKeyframeEngine.ezDzCv6 && Ads_f9 == TimelineKeyframeEngine.ezDzCv6 && f8 == TimelineKeyframeEngine.ezDzCv6) {
            fArr[0] = f6;
            fArr[1] = whjgU;
            fArr[2] = whjgU2;
            return;
        }
        float max = Math.max(f6, Math.max(whjgU, whjgU2));
        float min = max - Math.min(f6, Math.min(whjgU, whjgU2));
        float f10 = (UI_f7 / 360.0f) + (min == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : max == f6 ? ((whjgU - whjgU2) / min) / 6.0f : max == whjgU ? (((whjgU2 - f6) / min) + 2.0f) / 6.0f : (((f6 - whjgU) / min) + 4.0f) / 6.0f);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((max == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : min / max) + Ads_f9, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(max + f8, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        fArr[0] = whjgU(f10, j8bBm6Bc2, j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6);
        fArr[1] = whjgU(f10, j8bBm6Bc2, j8bBm6Bc, 0.6666667f);
        fArr[2] = whjgU(f10, j8bBm6Bc2, j8bBm6Bc, 0.33333334f);
    }

    public final int hashCode() {
        return Float.hashCode(this.pCMOplmOO) + lwH0w.whjgU(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "TextColorOp(r=", ", g=", ", Ads_b=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.ezDzCv6, ", mix=", this.ul9uLJUM, ", hue=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.l844Z, ", saturation=", this.UgSSdblux, ", brightness=");
        return lwH0w.wZgCypW(LjzdkTaiR, this.HFMOOd6dn, ", alpha=", this.pCMOplmOO, ")");
    }

    public final HNN5Y ul9uLJUM(HNN5Y hnn5y) {
        float efpUr;
        float efpUr2;
        float f = hnn5y.ul9uLJUM;
        float f2 = this.ul9uLJUM;
        float f3 = (f2 + f) - (f2 * f);
        float f4 = (1.0f - f) * f2;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        if (f3 == TimelineKeyframeEngine.ezDzCv6) {
            efpUr = 0.0f;
        } else {
            efpUr = x81uH1X.efpUr(hnn5y.f6rOkeW, f, this.f6rOkeW * f4, f3);
        }
        if (f3 == TimelineKeyframeEngine.ezDzCv6) {
            efpUr2 = 0.0f;
        } else {
            efpUr2 = x81uH1X.efpUr(hnn5y.whjgU, f, this.whjgU * f4, f3);
        }
        if (f3 != TimelineKeyframeEngine.ezDzCv6) {
            f5 = x81uH1X.efpUr(hnn5y.ezDzCv6, f, this.ezDzCv6 * f4, f3);
        }
        return new HNN5Y(efpUr, efpUr2, f5, f3, this.l844Z + hnn5y.l844Z, this.UgSSdblux + hnn5y.UgSSdblux, this.HFMOOd6dn + hnn5y.HFMOOd6dn, this.pCMOplmOO * hnn5y.pCMOplmOO);
    }
}
