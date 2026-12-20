package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class tjYvOs {
    public final float[] HFMOOd6dn;
    public final boolean UgSSdblux;
    public final float[] ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final int pCMOplmOO;
    public final String ul9uLJUM;
    public final String whjgU;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r7.equals("translation") != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tjYvOs(int i, String str, float[] fArr, ArrayList arrayList, String str2) {
        this.f6rOkeW = i;
        this.whjgU = str;
        this.ezDzCv6 = fArr;
        this.ul9uLJUM = str2;
        int length = ((float[]) BVWVeKmIb.K54fJgGL(arrayList)).length;
        this.l844Z = length;
        this.UgSSdblux = str2.equals("CUBICSPLINE");
        float[] fArr2 = new float[arrayList.size() * length];
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            float[] fArr3 = (float[]) obj;
            int length2 = fArr3.length;
            int i6 = this.l844Z;
            if (length2 != i6) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
            vgE25n5N.vm8bbaTX(i3 * i6, 12, fArr3, fArr2);
            i3 = i5;
        }
        this.HFMOOd6dn = fArr2;
        String str3 = this.whjgU;
        switch (str3.hashCode()) {
            case -1840647503:
                break;
            case -40300674:
                if (str3.equals("rotation")) {
                    i2 = 3;
                    this.pCMOplmOO = i2;
                    return;
                }
                Analytics_xd5R7wH.UgSSdblux("Invalid TRS path");
                throw null;
            case 109250890:
                if (str3.equals("scale")) {
                    i2 = 7;
                    this.pCMOplmOO = i2;
                    return;
                }
                Analytics_xd5R7wH.UgSSdblux("Invalid TRS path");
                throw null;
            case 1230441723:
                if (str3.equals("weights")) {
                    i2 = -1;
                    this.pCMOplmOO = i2;
                    return;
                }
                Analytics_xd5R7wH.UgSSdblux("Invalid TRS path");
                throw null;
            default:
                Analytics_xd5R7wH.UgSSdblux("Invalid TRS path");
                throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(float f, float[] fArr, int i) {
        int i2;
        float f2;
        float f3;
        int i3;
        int i4;
        int i5;
        String str;
        float[] fArr2;
        int i6;
        fArr.getClass();
        float[] fArr3 = this.ezDzCv6;
        if (f <= fArr3[0]) {
            i2 = 0;
        } else {
            if (f < vgE25n5N.hnbcH(fArr3)) {
                int length = fArr3.length - 1;
                i3 = 1;
                while (i3 < length) {
                    int i7 = (i3 + length) >>> 1;
                    if (fArr3[i7] > f) {
                        length = i7;
                    } else {
                        i3 = i7 + 1;
                    }
                }
                int Ads_i8 = i3 - 1;
                float f4 = fArr3[i3];
                float f5 = fArr3[Ads_i8];
                f2 = f4 - f5;
                f3 = (f - f5) / f2;
                i2 = Ads_i8;
                boolean Ads_z = this.UgSSdblux;
                int UI_i9 = !Ads_z ? (i2 * 3) + 1 : i2;
                i4 = this.l844Z;
                i5 = UI_i9 * i4;
                int i10 = (!Ads_z ? (i3 * 3) + 1 : i3) * i4;
                str = this.whjgU;
                fArr2 = this.HFMOOd6dn;
                if (i2 != i3 || this.ul9uLJUM.equals("STEP")) {
                    vgE25n5N.A05T2PMh(fArr2, fArr, i, i5, i5 + i4);
                } else if (Ads_z) {
                    float f6 = f3 * f3;
                    float UI_f7 = f6 * f3;
                    for (int i11 = 0; i11 < i4; i11++) {
                        float f8 = 3.0f * f6;
                        fArr[i + i11] = ((UI_f7 - f6) * f2 * fArr2[(i10 - i4) + i11]) + ((((-2.0f) * UI_f7) + f8) * fArr2[i10 + i11]) + (((UI_f7 - (2.0f * f6)) + f3) * f2 * fArr2[i5 + i4 + i11]) + ((((2.0f * UI_f7) - f8) + 1.0f) * fArr2[i5 + i11]);
                    }
                } else if (str.equals("rotation")) {
                    int i12 = 0;
                    double d = 0.0d;
                    for (int i13 = 4; i12 < i13; i13 = 4) {
                        d += fArr2[i5 + i12] * fArr2[i10 + i12];
                        i12++;
                        fArr2 = fArr2;
                    }
                    float[] fArr4 = fArr2;
                    float Ads_f9 = (float) d;
                    float f10 = Ads_f9 < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : 1.0f;
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Math.abs(Ads_f9), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    if (j8bBm6Bc > 0.9995f) {
                        for (int i14 = 0; i14 < 4; i14++) {
                            fArr[i + i14] = v9PYFr2V.wG8XtF(fArr4[i10 + i14], f10, f3, (1.0f - f3) * fArr4[i5 + i14]);
                        }
                    } else {
                        float sin = (float) Math.sin((float) Math.acos(j8bBm6Bc));
                        float sin2 = (float) Math.sin((1.0f - f3) * r3);
                        float sin3 = (float) Math.sin(f3 * r3);
                        for (int i15 = 0; i15 < 4; i15++) {
                            fArr[i + i15] = (((fArr4[i10 + i15] * f10) * sin3) + (fArr4[i5 + i15] * sin2)) / sin;
                        }
                    }
                } else {
                    for (int i16 = 0; i16 < i4; i16++) {
                        fArr[i + i16] = (fArr2[i10 + i16] * f3) + ((1.0f - f3) * fArr2[i5 + i16]);
                    }
                }
                if (str.equals("rotation")) {
                    double d2 = 0.0d;
                    for (int i17 = 0; i17 < 4; i17++) {
                        double d3 = fArr[i + i17];
                        d2 += d3 * d3;
                    }
                    float sqrt = (float) Math.sqrt((float) d2);
                    if (sqrt <= 1.0E-12f) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                    for (int i18 = 0; i18 < 4; i18++) {
                        int i19 = i + i18;
                        fArr[i19] = fArr[i19] / sqrt;
                    }
                }
                for (i6 = 0; i6 < i4; i6++) {
                    if (Math.abs(fArr[i + i6]) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                }
            }
            i2 = fArr3.length - 1;
        }
        i3 = i2;
        f3 = 0.0f;
        f2 = 0.0f;
        boolean z2 = this.UgSSdblux;
        if (!z2) {
        }
        i4 = this.l844Z;
        i5 = UI_i9 * i4;
        int i102 = (!z2 ? (i3 * 3) + 1 : i3) * i4;
        str = this.whjgU;
        fArr2 = this.HFMOOd6dn;
        if (i2 != i3) {
        }
        vgE25n5N.A05T2PMh(fArr2, fArr, i, i5, i5 + i4);
        if (str.equals("rotation")) {
        }
        while (i6 < i4) {
        }
    }
}
