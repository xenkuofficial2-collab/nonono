package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ZygrigKW {
    public final float[] AAWjF6fH;
    public final float[] ADIKda;
    public final int[] ETXmI;
    public final int HFMOOd6dn;
    public final int[] LyrUgTu;
    public final int[] QVd7WzeM;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final oc864eBag f6rOkeW;
    public final double[] l844Z;
    public final float[] pCMOplmOO;
    public final float[] ul9uLJUM;
    public final int whjgU;
    public final int[] yzolvGg;

    public ZygrigKW(oc864eBag oc864ebag, float[] fArr, int i, int i2, OeH2scV0n oeH2scV0n) {
        int i3;
        int[] iArr;
        int f6rOkeW;
        int f6rOkeW2;
        int i4;
        int f6rOkeW3;
        int f6rOkeW4;
        int f6rOkeW5;
        int f6rOkeW6;
        int i5;
        int f6rOkeW7;
        int f6rOkeW8;
        oc864ebag.getClass();
        ArrayList arrayList = oc864ebag.f6rOkeW;
        fArr.getClass();
        oeH2scV0n.getClass();
        this.f6rOkeW = oc864ebag;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        this.ul9uLJUM = copyOf;
        double[] JDp16 = EffectDef_uz.JDp16(copyOf);
        if (JDp16 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            throw null;
        }
        this.l844Z = JDp16;
        this.pCMOplmOO = new float[arrayList.size()];
        this.ADIKda = new float[arrayList.size()];
        int size = arrayList.size();
        float[] fArr2 = new float[size];
        for (int i6 = 0; i6 < size; i6++) {
            fArr2[i6] = Float.NaN;
        }
        this.AAWjF6fH = fArr2;
        int size2 = this.f6rOkeW.f6rOkeW.size();
        int[] iArr2 = new int[size2];
        for (int i7 = 0; i7 < size2; i7++) {
            iArr2[i7] = -1;
        }
        this.ETXmI = iArr2;
        int Ads_i8 = this.whjgU;
        if (1 > Ads_i8 || Ads_i8 >= 8193 || 1 > (i3 = this.ezDzCv6) || i3 >= 8193) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        int UI_i9 = (Ads_i8 + 7) / 8;
        this.UgSSdblux = UI_i9;
        int i10 = (i3 + 7) / 8;
        this.HFMOOd6dn = i10;
        int i11 = UI_i9 * i10;
        int[] iArr3 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr3[i12] = -1;
        }
        this.QVd7WzeM = iArr3;
        int size3 = this.f6rOkeW.f6rOkeW.size();
        for (int i13 = 0; i13 < size3; i13++) {
            if (i13 % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            float[] fArr3 = this.ul9uLJUM;
            H2ruV h2ruV = ((bLo1z0) this.f6rOkeW.f6rOkeW.get(i13)).f6rOkeW;
            fArr3.getClass();
            h2ruV.getClass();
            float[] fArr4 = new float[4];
            for (int i14 = 0; i14 < 4; i14++) {
                fArr4[i14] = (fArr3[i14 + 8] * h2ruV.ezDzCv6) + (fArr3[i14 + 4] * h2ruV.whjgU) + (fArr3[i14] * h2ruV.f6rOkeW) + fArr3[i14 + 12];
            }
            float f = fArr4[3];
            if (f > 1.0E-8f) {
                float[] fArr5 = this.pCMOplmOO;
                float f2 = (fArr4[0] / f) + 1.0f;
                float f3 = this.whjgU;
                fArr5[i13] = f2 * f3 * 0.5f;
                float[] fArr6 = this.ADIKda;
                float f4 = 1.0f - (fArr4[1] / fArr4[3]);
                float f5 = this.ezDzCv6;
                fArr6[i13] = f4 * f5 * 0.5f;
                float[] fArr7 = this.AAWjF6fH;
                float f6 = fArr4[2] / fArr4[3];
                fArr7[i13] = f6;
                float UI_f7 = fArr5[i13];
                if (TimelineKeyframeEngine.ezDzCv6 <= UI_f7 && UI_f7 <= f3) {
                    float f8 = fArr6[i13];
                    if (TimelineKeyframeEngine.ezDzCv6 <= f8 && f8 <= f5 && -1.0f <= f6 && f6 <= 1.0f) {
                        int f6rOkeW9 = f6rOkeW(UI_f7, f8);
                        int[] iArr4 = this.ETXmI;
                        int[] iArr5 = this.QVd7WzeM;
                        iArr4[i13] = iArr5[f6rOkeW9];
                        iArr5[f6rOkeW9] = i13;
                    }
                }
            }
        }
        this.yzolvGg = new int[this.QVd7WzeM.length + 1];
        int length = this.f6rOkeW.whjgU.length / 3;
        for (int i15 = 0; i15 < length; i15++) {
            if (i15 % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            int[] iArr6 = this.f6rOkeW.whjgU;
            int i16 = i15 * 3;
            int i17 = iArr6[i16];
            int i18 = iArr6[i16 + 1];
            int i19 = iArr6[i16 + 2];
            if (Math.abs(this.AAWjF6fH[i17]) <= Float.MAX_VALUE && Math.abs(this.AAWjF6fH[i18]) <= Float.MAX_VALUE && Math.abs(this.AAWjF6fH[i19]) <= Float.MAX_VALUE) {
                float[] fArr8 = this.pCMOplmOO;
                float min = Math.min(fArr8[i17], Math.min(fArr8[i18], fArr8[i19]));
                float[] fArr9 = this.pCMOplmOO;
                float max = Math.max(fArr9[i17], Math.max(fArr9[i18], fArr9[i19]));
                float[] fArr10 = this.ADIKda;
                float min2 = Math.min(fArr10[i17], Math.min(fArr10[i18], fArr10[i19]));
                float[] fArr11 = this.ADIKda;
                float max2 = Math.max(fArr11[i17], Math.max(fArr11[i18], fArr11[i19]));
                if (max >= TimelineKeyframeEngine.ezDzCv6 && max2 >= TimelineKeyframeEngine.ezDzCv6 && min <= this.whjgU && min2 <= this.ezDzCv6 && (f6rOkeW7 = (f6rOkeW5 = f6rOkeW(min, min2)) / (i5 = this.UgSSdblux)) <= (f6rOkeW8 = (f6rOkeW6 = f6rOkeW(max, max2)) / i5)) {
                    while (true) {
                        int i20 = this.UgSSdblux;
                        int DataModel_i21 = f6rOkeW5 % i20;
                        int i22 = f6rOkeW6 % i20;
                        if (DataModel_i21 <= i22) {
                            while (true) {
                                int i23 = (this.UgSSdblux * f6rOkeW7) + DataModel_i21;
                                int[] iArr7 = this.yzolvGg;
                                int i24 = i23 + 1;
                                iArr7[i24] = iArr7[i24] + 1;
                                if (DataModel_i21 == i22) {
                                    break;
                                } else {
                                    DataModel_i21++;
                                }
                            }
                        }
                        f6rOkeW7 = f6rOkeW7 != f6rOkeW8 ? f6rOkeW7 + 1 : f6rOkeW7;
                    }
                }
            }
        }
        int length2 = this.QVd7WzeM.length;
        int i25 = 0;
        while (true) {
            iArr = this.yzolvGg;
            if (i25 >= length2) {
                break;
            }
            int i26 = i25 + 1;
            iArr[i26] = iArr[i26] + iArr[i25];
            i25 = i26;
        }
        this.LyrUgTu = new int[vgE25n5N.RB9Whqf(iArr)];
        int[] iArr8 = this.yzolvGg;
        int[] copyOf2 = Arrays.copyOf(iArr8, iArr8.length);
        int length3 = this.f6rOkeW.whjgU.length / 3;
        for (int i27 = 0; i27 < length3; i27++) {
            if (i27 % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            int[] iArr9 = this.f6rOkeW.whjgU;
            int i28 = i27 * 3;
            int i29 = iArr9[i28];
            int i30 = iArr9[i28 + 1];
            int i31 = iArr9[i28 + 2];
            if (Math.abs(this.AAWjF6fH[i29]) <= Float.MAX_VALUE && Math.abs(this.AAWjF6fH[i30]) <= Float.MAX_VALUE && Math.abs(this.AAWjF6fH[i31]) <= Float.MAX_VALUE) {
                float[] fArr12 = this.pCMOplmOO;
                float min3 = Math.min(fArr12[i29], Math.min(fArr12[i30], fArr12[i31]));
                float[] fArr13 = this.pCMOplmOO;
                float max3 = Math.max(fArr13[i29], Math.max(fArr13[i30], fArr13[i31]));
                float[] fArr14 = this.ADIKda;
                float min4 = Math.min(fArr14[i29], Math.min(fArr14[i30], fArr14[i31]));
                float[] fArr15 = this.ADIKda;
                float max4 = Math.max(fArr15[i29], Math.max(fArr15[i30], fArr15[i31]));
                if (max3 >= TimelineKeyframeEngine.ezDzCv6 && max4 >= TimelineKeyframeEngine.ezDzCv6 && min3 <= this.whjgU && min4 <= this.ezDzCv6 && (f6rOkeW3 = (f6rOkeW = f6rOkeW(min3, min4)) / (i4 = this.UgSSdblux)) <= (f6rOkeW4 = (f6rOkeW2 = f6rOkeW(max3, max4)) / i4)) {
                    while (true) {
                        int i32 = this.UgSSdblux;
                        int i33 = f6rOkeW % i32;
                        int i34 = f6rOkeW2 % i32;
                        if (i33 <= i34) {
                            while (true) {
                                int i35 = (this.UgSSdblux * f6rOkeW3) + i33;
                                int[] iArr10 = this.LyrUgTu;
                                int i36 = copyOf2[i35];
                                copyOf2[i35] = i36 + 1;
                                iArr10[i36] = i27;
                                if (i33 == i34) {
                                    break;
                                } else {
                                    i33++;
                                }
                            }
                        }
                        f6rOkeW3 = f6rOkeW3 != f6rOkeW4 ? f6rOkeW3 + 1 : f6rOkeW3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        if (r3 <= 1.0f) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataModel_yluye ezDzCv6(float f, float f2) {
        int i;
        Float f3;
        if (TimelineKeyframeEngine.ezDzCv6 > f || f > this.whjgU || TimelineKeyframeEngine.ezDzCv6 > f2 || f2 > this.ezDzCv6) {
            return null;
        }
        int f6rOkeW = f6rOkeW(f, f2);
        int[] iArr = this.yzolvGg;
        int i2 = iArr[f6rOkeW];
        int i3 = iArr[f6rOkeW + 1];
        float f4 = Float.POSITIVE_INFINITY;
        int i4 = -1;
        while (i2 < i3) {
            int i5 = this.LyrUgTu[i2];
            int[] iArr2 = this.f6rOkeW.whjgU;
            int i6 = i5 * 3;
            int i7 = iArr2[i6];
            int Ads_i8 = iArr2[i6 + 1];
            int UI_i9 = iArr2[i6 + 2];
            float[] fArr = this.ADIKda;
            float f5 = fArr[Ads_i8];
            float f6 = fArr[UI_i9];
            float[] fArr2 = this.pCMOplmOO;
            float UI_f7 = fArr2[i7];
            float f8 = fArr2[UI_i9];
            float whjgU = v9PYFr2V.whjgU(fArr[i7], f6, f8 - fArr2[Ads_i8], (UI_f7 - f8) * (f5 - f6));
            if (Math.abs(whjgU) < 1.0E-10f) {
                i = i3;
                f3 = null;
            } else {
                float Ads_f9 = fArr[Ads_i8];
                float f10 = fArr[UI_i9];
                float f11 = fArr2[UI_i9];
                float f12 = f - f11;
                i = i3;
                float f13 = f2 - f10;
                float efpUr = x81uH1X.efpUr(f13, f11 - fArr2[Ads_i8], (Ads_f9 - f10) * f12, whjgU);
                float f14 = (((fArr2[i7] - f11) * f13) + ((f10 - fArr[i7]) * f12)) / whjgU;
                if (efpUr >= -1.0E-5f && f14 >= -1.0E-5f && efpUr + f14 <= 1.00001f) {
                    float[] fArr3 = this.AAWjF6fH;
                    float f15 = (((1.0f - efpUr) - f14) * fArr3[UI_i9]) + (fArr3[Ads_i8] * f14) + (fArr3[i7] * efpUr);
                    f3 = Float.valueOf(f15);
                    if (-1.0f <= f15) {
                    }
                }
                f3 = null;
            }
            if (f3 != null) {
                float floatValue = f3.floatValue();
                if (floatValue < f4) {
                    f4 = floatValue;
                    i4 = i5;
                }
            }
            i2++;
            i3 = i;
        }
        if (i4 < 0) {
            return null;
        }
        return new DataModel_yluye(Integer.valueOf(i4), Float.valueOf(f4));
    }

    public final int f6rOkeW(float f, float f2) {
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(f2 / 8.0f), 0, this.HFMOOd6dn - 1);
        int i = this.UgSSdblux;
        return EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(f / 8.0f), 0, i - 1) + (Nz1TwXGk * i);
    }

    public final H2ruV ul9uLJUM(float f, float f2, float f3) {
        double d = ((f * 2.0d) / this.whjgU) - 1.0d;
        double d2 = 1.0d - ((f2 * 2.0d) / this.ezDzCv6);
        double[] dArr = this.l844Z;
        double d3 = f3;
        double d4 = (dArr[11] * d3) + (dArr[7] * d2) + (dArr[3] * d) + dArr[15];
        return new H2ruV((float) ((((dArr[8] * d3) + ((dArr[4] * d2) + (dArr[0] * d))) + dArr[12]) / d4), (float) ((((dArr[9] * d3) + ((dArr[5] * d2) + (dArr[1] * d))) + dArr[13]) / d4), (float) ((((dArr[10] * d3) + ((dArr[6] * d2) + (dArr[2] * d))) + dArr[14]) / d4));
    }

    public final X6awm781 whjgU(float f, float f2, float f3) {
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE || f3 <= TimelineKeyframeEngine.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        DataModel_yluye ezDzCv6 = ezDzCv6(f, f2);
        if (ezDzCv6 == null) {
            return null;
        }
        int intValue = ((Number) ezDzCv6.ADIKda).intValue();
        float floatValue = ((Number) ezDzCv6.AAWjF6fH).floatValue();
        H2ruV ul9uLJUM = ul9uLJUM(f, f2, floatValue);
        H2ruV ezDzCv62 = ul9uLJUM(f + f3, f2, floatValue).ezDzCv6(ul9uLJUM);
        for (WZGFILxZ1 wZGFILxZ1 : this.f6rOkeW.ezDzCv6) {
            int i = wZGFILxZ1.f6rOkeW;
            int i2 = wZGFILxZ1.whjgU + i;
            int i3 = intValue * 3;
            if (i <= i3 && i3 < i2) {
                zqLCQF zqlcqf = new zqLCQF(ul9uLJUM, wZGFILxZ1.ezDzCv6, intValue);
                float f4 = ezDzCv62.f6rOkeW;
                float f5 = ezDzCv62.whjgU;
                float f6 = (f5 * f5) + (f4 * f4);
                float UI_f7 = ezDzCv62.ezDzCv6;
                return new X6awm781(zqlcqf, (float) Math.sqrt((UI_f7 * UI_f7) + f6));
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }
}
