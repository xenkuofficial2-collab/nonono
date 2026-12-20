package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class XCDBAfzn {
    public float UgSSdblux;
    public float ezDzCv6;
    public float l844Z;
    public float ul9uLJUM;
    public final ArrayList f6rOkeW = new ArrayList();
    public final ArrayList whjgU = new ArrayList();

    public final void HFMOOd6dn(float f, float f2, float f3, float f4) {
        f6rOkeW((f + f3) / 2.0f, (f2 + f4) / 2.0f, (f3 - f) / 2.0f, (f4 - f2) / 2.0f, -1.5707963267948966d, 6.283185307179586d, true);
        whjgU();
    }

    public final void UgSSdblux(float f, float f2) {
        ul9uLJUM(false);
        this.ezDzCv6 = f;
        this.ul9uLJUM = f2;
        this.l844Z = f;
        this.UgSSdblux = f2;
    }

    public final void ezDzCv6(float f, float f2, float f3, float f4, float f5, float f6) {
        float UI_f7 = f5 - this.l844Z;
        float f8 = f6 - this.UgSSdblux;
        if ((f8 * f8) + (UI_f7 * UI_f7) < 1.0000001E-6f) {
            float Ads_f9 = f - this.l844Z;
            float f10 = f2 - this.UgSSdblux;
            if ((f10 * f10) + (Ads_f9 * Ads_f9) < 1.0000001E-6f) {
                float f11 = f3 - this.l844Z;
                float f12 = f4 - this.UgSSdblux;
                if ((f12 * f12) + (f11 * f11) < 1.0000001E-6f) {
                    return;
                }
            }
        }
        this.whjgU.add(new SEssj(this.l844Z, this.UgSSdblux, f, f2, f3, f4, f5, f6));
        this.l844Z = f5;
        this.UgSSdblux = f6;
    }

    public final void f6rOkeW(float f, float f2, float f3, float f4, double d, double d2, boolean Ads_z) {
        float cos = (((float) Math.cos(d)) * f3) + f;
        float sin = (((float) Math.sin(d)) * f4) + f2;
        if (Ads_z) {
            UgSSdblux(cos, sin);
        } else {
            l844Z(cos, sin);
        }
        if (Math.abs(d2) < 1.0E-9d) {
            return;
        }
        int ceil = (int) Math.ceil((Math.abs(d2) / 1.5707963267948966d) - 1.0E-6d);
        int i = ceil < 1 ? 1 : ceil;
        double d3 = d2 / i;
        double tan = Math.tan(d3 / 4.0d) * 1.3333333333333333d;
        for (int i2 = 0; i2 < i; i2++) {
            double d4 = (i2 * d3) + d;
            double d5 = d4 + d3;
            double cos2 = Math.cos(d4);
            double sin2 = Math.sin(d4);
            double cos3 = Math.cos(d5);
            double sin3 = Math.sin(d5);
            ezDzCv6((((float) (cos2 - (tan * sin2))) * f3) + f, (((float) ((cos2 * tan) + sin2)) * f4) + f2, (((float) ((tan * sin3) + cos3)) * f3) + f, (((float) (sin3 - (tan * cos3))) * f4) + f2, (((float) cos3) * f3) + f, (((float) sin3) * f4) + f2);
        }
    }

    public final void l844Z(float f, float f2) {
        float f3 = f - this.l844Z;
        float f4 = f2 - this.UgSSdblux;
        if ((f4 * f4) + (f3 * f3) < 1.0000001E-6f) {
            return;
        }
        float f5 = this.l844Z;
        float f6 = this.UgSSdblux;
        this.whjgU.add(new SEssj(f5, f6, f5, f6, f, f2, f, f2));
        this.l844Z = f;
        this.UgSSdblux = f2;
    }

    public final void pCMOplmOO(float f, float f2, float f3, float f4) {
        float f5 = this.l844Z;
        float whjgU = v9PYFr2V.whjgU(f, f5, 0.6666667f, f5);
        float f6 = this.UgSSdblux;
        ezDzCv6(whjgU, v9PYFr2V.whjgU(f2, f6, 0.6666667f, f6), v9PYFr2V.whjgU(f, f3, 0.6666667f, f3), v9PYFr2V.whjgU(f2, f4, 0.6666667f, f4), f3, f4);
    }

    public final void ul9uLJUM(boolean Ads_z) {
        SEssj whjgU;
        ArrayList arrayList = this.whjgU;
        if (arrayList.isEmpty()) {
            return;
        }
        if (Ads_z) {
            SEssj sEssj = (SEssj) BVWVeKmIb.Kw4VCW3(arrayList);
            float f = sEssj.HFMOOd6dn;
            float f2 = sEssj.pCMOplmOO;
            float f3 = this.ezDzCv6;
            float f4 = this.ul9uLJUM;
            float f5 = f3 - f;
            float f6 = f4 - f2;
            if ((f6 * f6) + (f5 * f5) >= 1.0000001E-6f) {
                arrayList.add(new SEssj(f, f2, f, f2, f3, f4, f3, f4));
            } else if (f != f3 || f2 != f4) {
                int size = arrayList.size() - 1;
                if (sEssj.ezDzCv6()) {
                    float UI_f7 = sEssj.f6rOkeW;
                    float f8 = sEssj.whjgU;
                    float Ads_f9 = this.ezDzCv6;
                    float f10 = this.ul9uLJUM;
                    whjgU = new SEssj(UI_f7, f8, UI_f7, f8, Ads_f9, f10, Ads_f9, f10);
                } else {
                    whjgU = SEssj.whjgU(sEssj, this.ezDzCv6, this.ul9uLJUM, 63);
                }
                arrayList.set(size, whjgU);
            }
        }
        this.f6rOkeW.add(EffectDef_mkhcLAB.BeCsUfuE(BVWVeKmIb.ChGta(arrayList), Ads_z));
        arrayList.clear();
    }

    public final void whjgU() {
        ul9uLJUM(true);
        this.l844Z = this.ezDzCv6;
        this.UgSSdblux = this.ul9uLJUM;
    }
}
