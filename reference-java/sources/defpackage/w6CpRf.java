package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class w6CpRf extends oCnYhsj {
    public static final MLInfer_w0AmcI qLct9R1Ik = new MLInfer_w0AmcI(13);
    public final float[] AAWjF6fH;
    public final float[] ADIKda;
    public final mTbjY2eC ETXmI;
    public final ZRG8Gs HFMOOd6dn;
    public final ZehwG K9OlLG;
    public final HbP7FgoA LyrUgTu;
    public final HbP7FgoA QVd7WzeM;
    public final float UgSSdblux;
    public final boolean VqSO4Lt;
    public final float l844Z;
    public final float[] pCMOplmOO;
    public final uWihpkBN ul9uLJUM;
    public final mTbjY2eC wZgCypW;
    public final ZehwG yzolvGg;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x01dc, code lost:
    
        if ((((r24 - r11) * r3) - ((r1 - r14) * r10)) >= defpackage.TimelineKeyframeEngine.ezDzCv6) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v2 */
    /* JADX WARN: Type inference failed for: r44v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w6CpRf(String str, float[] fArr, uWihpkBN uwihpkbn, float[] fArr2, HbP7FgoA hbP7FgoA, HbP7FgoA hbP7FgoA2, float f, float f2, ZRG8Gs zRG8Gs, int i) {
        super(i, 12884901888L, str);
        ?? r44;
        ?? r26;
        float f3;
        float f4;
        boolean Ads_z;
        this.ul9uLJUM = uwihpkbn;
        this.l844Z = f;
        this.UgSSdblux = f2;
        this.HFMOOd6dn = zRG8Gs;
        this.QVd7WzeM = hbP7FgoA;
        int i2 = 1;
        this.ETXmI = new mTbjY2eC(this, i2);
        int i3 = 0;
        this.yzolvGg = new ZehwG(this, i3);
        this.LyrUgTu = hbP7FgoA2;
        this.wZgCypW = new mTbjY2eC(this, i3);
        this.K9OlLG = new ZehwG(this, i2);
        if (fArr.length != 6 && fArr.length != 9) {
            Analytics_hLre3N.wZgCypW("The color space's primaries must be defined as an array Ads_of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float UI_f7 = f5 + f6 + fArr[2];
            fArr3[0] = f5 / UI_f7;
            fArr3[1] = f6 / UI_f7;
            float f8 = fArr[3];
            float Ads_f9 = fArr[4];
            float f10 = f8 + Ads_f9 + fArr[5];
            fArr3[2] = f8 / f10;
            fArr3[3] = Ads_f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr3[4] = f11 / f13;
            fArr3[5] = f12 / f13;
        } else {
            vgE25n5N.vm8bbaTX(0, 6, fArr, fArr3);
        }
        this.pCMOplmOO = fArr3;
        if (fArr2 == null) {
            float f14 = fArr3[0];
            float f15 = fArr3[1];
            float f16 = fArr3[2];
            float f17 = fArr3[3];
            float f18 = fArr3[4];
            float f19 = fArr3[5];
            f3 = 1.0f;
            float f20 = uwihpkbn.f6rOkeW;
            r44 = 1;
            float f21 = uwihpkbn.whjgU;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = f20 / f21;
            float f29 = (f16 / f17) - f27;
            float f30 = f28 - f27;
            float f31 = (f24 / f17) - f23;
            float f32 = ((f26 - f23) * f29) - (f30 * f31);
            float f33 = ((f25 / f19) - f23) * f29;
            r26 = 0;
            float f34 = (f18 / f19) - f27;
            float f35 = f32 / (f33 - (f31 * f34));
            float YjE2wtb2 = H6OWkXZ5h.YjE2wtb2(f35, f34, f30, f29);
            float f36 = (1.0f - YjE2wtb2) - f35;
            float f37 = f36 / f15;
            float f38 = YjE2wtb2 / f17;
            float f39 = f35 / f19;
            this.ADIKda = new float[]{f14 * f37, f36, (f22 - f15) * f37, f16 * f38, YjE2wtb2, (f24 - f17) * f38, f18 * f39, f35, (f25 - f19) * f39};
        } else {
            r44 = 1;
            r26 = 0;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.ADIKda = fArr2;
        }
        this.AAWjF6fH = EffectDef_P7QN3tBz.wG8XtF(this.ADIKda);
        float HFMOOd6dn = Graphics_ucfY3hUbt.HFMOOd6dn(fArr3);
        float[] fArr4 = JUCKfGo.f6rOkeW;
        if (HFMOOd6dn / Graphics_ucfY3hUbt.HFMOOd6dn(JUCKfGo.whjgU) > 0.9f) {
            float[] fArr5 = JUCKfGo.f6rOkeW;
            float f40 = fArr3[r26];
            float f41 = fArr5[r26];
            float f42 = fArr3[r44];
            float f43 = fArr5[r44];
            float f44 = fArr3[2];
            float f45 = fArr5[2];
            float f46 = fArr3[3];
            float f47 = fArr5[3];
            float f48 = fArr3[4];
            float f49 = fArr5[4];
            float f50 = fArr3[5];
            float f51 = fArr5[5];
            f4 = TimelineKeyframeEngine.ezDzCv6;
            float[] fArr6 = new float[6];
            fArr6[r26] = f40 - f41;
            fArr6[r44] = f42 - f43;
            fArr6[2] = f44 - f45;
            fArr6[3] = f46 - f47;
            fArr6[4] = f48 - f49;
            fArr6[5] = f50 - f51;
            float f52 = fArr6[r26];
            float f53 = fArr6[r44];
            if (((f43 - f51) * f52) - ((f41 - f49) * f53) >= TimelineKeyframeEngine.ezDzCv6 && ((f41 - f45) * f53) - ((f43 - f47) * f52) >= TimelineKeyframeEngine.ezDzCv6) {
                float f54 = fArr6[2];
                float f55 = fArr6[3];
                if (((f47 - f43) * f54) - ((f45 - f41) * f55) >= TimelineKeyframeEngine.ezDzCv6 && ((f45 - f49) * f55) - ((f47 - f51) * f54) >= TimelineKeyframeEngine.ezDzCv6) {
                    float f56 = fArr6[4];
                    float f57 = fArr6[5];
                    if (((f51 - f47) * f56) - ((f49 - f45) * f57) >= TimelineKeyframeEngine.ezDzCv6) {
                    }
                }
            }
        } else {
            f4 = TimelineKeyframeEngine.ezDzCv6;
        }
        int i4 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i != 0) {
            float[] fArr7 = JUCKfGo.f6rOkeW;
            if (fArr3 != fArr7) {
                for (int i5 = r26; i5 < 6; i5++) {
                    if (Float.compare(fArr3[i5], fArr7[i5]) != 0 && Math.abs(fArr3[i5] - fArr7[i5]) > 0.001f) {
                        break;
                    }
                }
            }
            if (EffectDef_P7QN3tBz.wZgCypW(uwihpkbn, EffectDef_r20.UgSSdblux) && f == f4 && f2 == f3) {
                float[] fArr8 = JUCKfGo.f6rOkeW;
                w6CpRf w6cprf = JUCKfGo.l844Z;
                for (double d = 0.0d; d <= 1.0d; d += 0.00392156862745098d) {
                    if (Math.abs(hbP7FgoA.l844Z(d) - w6cprf.QVd7WzeM.l844Z(d)) <= 0.001d && Math.abs(hbP7FgoA2.l844Z(d) - w6cprf.LyrUgTu.l844Z(d)) <= 0.001d) {
                    }
                }
            }
            Ads_z = r26;
            this.VqSO4Lt = Ads_z;
        }
        Ads_z = r44;
        this.VqSO4Lt = Ads_z;
    }

    @Override // defpackage.oCnYhsj
    public final long UgSSdblux(float f, float f2, float f3, float f4, oCnYhsj ocnyhsj) {
        float[] fArr = this.AAWjF6fH;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float UI_f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        ZehwG zehwG = this.yzolvGg;
        return Timeline_an1.f6rOkeW((float) zehwG.l844Z(f5), (float) zehwG.l844Z(f6), (float) zehwG.l844Z(UI_f7), f4, ocnyhsj);
    }

    @Override // defpackage.oCnYhsj
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w6CpRf.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        w6CpRf w6cprf = (w6CpRf) obj;
        if (Float.compare(w6cprf.l844Z, this.l844Z) != 0 || Float.compare(w6cprf.UgSSdblux, this.UgSSdblux) != 0 || !EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, w6cprf.ul9uLJUM) || !Arrays.equals(this.pCMOplmOO, w6cprf.pCMOplmOO)) {
            return false;
        }
        ZRG8Gs zRG8Gs = w6cprf.HFMOOd6dn;
        ZRG8Gs zRG8Gs2 = this.HFMOOd6dn;
        if (zRG8Gs2 != null) {
            return EffectDef_kpF3wsvz.efpUr(zRG8Gs2, zRG8Gs);
        }
        if (zRG8Gs == null) {
            return true;
        }
        if (EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, w6cprf.QVd7WzeM)) {
            return EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, w6cprf.LyrUgTu);
        }
        return false;
    }

    @Override // defpackage.oCnYhsj
    public final boolean ezDzCv6() {
        return this.VqSO4Lt;
    }

    @Override // defpackage.oCnYhsj
    public final float f6rOkeW(int i) {
        return this.UgSSdblux;
    }

    @Override // defpackage.oCnYhsj
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.pCMOplmOO) + ((this.ul9uLJUM.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.l844Z;
        int floatToIntBits = (hashCode + (f == TimelineKeyframeEngine.ezDzCv6 ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.UgSSdblux;
        int floatToIntBits2 = (floatToIntBits + (f2 == TimelineKeyframeEngine.ezDzCv6 ? 0 : Float.floatToIntBits(f2))) * 31;
        ZRG8Gs zRG8Gs = this.HFMOOd6dn;
        int hashCode2 = floatToIntBits2 + (zRG8Gs != null ? zRG8Gs.hashCode() : 0);
        if (zRG8Gs != null) {
            return hashCode2;
        }
        return this.LyrUgTu.hashCode() + ((this.QVd7WzeM.hashCode() + (hashCode2 * 31)) * 31);
    }

    @Override // defpackage.oCnYhsj
    public final float l844Z(float f, float f2, float f3) {
        double d = f;
        ZehwG zehwG = this.K9OlLG;
        float l844Z = (float) zehwG.l844Z(d);
        float l844Z2 = (float) zehwG.l844Z(f2);
        float l844Z3 = (float) zehwG.l844Z(f3);
        float[] fArr = this.ADIKda;
        return (fArr[8] * l844Z3) + (fArr[5] * l844Z2) + (fArr[2] * l844Z);
    }

    @Override // defpackage.oCnYhsj
    public final long ul9uLJUM(float f, float f2, float f3) {
        double d = f;
        ZehwG zehwG = this.K9OlLG;
        float l844Z = (float) zehwG.l844Z(d);
        float l844Z2 = (float) zehwG.l844Z(f2);
        float l844Z3 = (float) zehwG.l844Z(f3);
        float[] fArr = this.ADIKda;
        if (fArr.length < 9) {
            return 0L;
        }
        float f4 = (fArr[6] * l844Z3) + (fArr[3] * l844Z2) + (fArr[0] * l844Z);
        float f5 = (fArr[7] * l844Z3) + (fArr[4] * l844Z2) + (fArr[1] * l844Z);
        return (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
    }

    @Override // defpackage.oCnYhsj
    public final float whjgU(int i) {
        return this.l844Z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w6CpRf(String str, float[] fArr, uWihpkBN uwihpkbn, final ZRG8Gs zRG8Gs, int i) {
        this(str, fArr, uwihpkbn, null, r4, r0, TimelineKeyframeEngine.ezDzCv6, 1.0f, zRG8Gs, i);
        double d;
        HbP7FgoA hbP7FgoA;
        HbP7FgoA hbP7FgoA2;
        double d2 = zRG8Gs.f6rOkeW;
        final int i2 = 0;
        final int i3 = 1;
        boolean Ads_z = d2 == -3.0d;
        double d3 = zRG8Gs.HFMOOd6dn;
        double d4 = zRG8Gs.UgSSdblux;
        if (Ads_z) {
            d = -3.0d;
            final int i4 = 4;
            hbP7FgoA = new HbP7FgoA() { // from class: yXcGTC7
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d5) {
                    int i5 = i4;
                    ZRG8Gs zRG8Gs2 = zRG8Gs;
                    switch (i5) {
                        case 0:
                            float[] fArr2 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                        case 1:
                            float[] fArr3 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                        case 2:
                            double d6 = zRG8Gs2.whjgU;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                        case 3:
                            double d7 = zRG8Gs2.whjgU;
                            double d8 = zRG8Gs2.ezDzCv6;
                            double Ads_d9 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                        case 4:
                            float[] fArr4 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.whjgU(zRG8Gs2, d5);
                        case 5:
                            float[] fArr5 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                        case 6:
                            double Graphics_d10 = zRG8Gs2.whjgU;
                            double UI_d11 = zRG8Gs2.ezDzCv6;
                            double d12 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                        default:
                            double d13 = zRG8Gs2.whjgU;
                            double d14 = zRG8Gs2.ezDzCv6;
                            double d15 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final int i5 = 5;
                hbP7FgoA = new HbP7FgoA() { // from class: yXcGTC7
                    @Override // defpackage.HbP7FgoA
                    public final double l844Z(double d5) {
                        int UI_i52 = i5;
                        ZRG8Gs zRG8Gs2 = zRG8Gs;
                        switch (UI_i52) {
                            case 0:
                                float[] fArr2 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                            case 1:
                                float[] fArr3 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                            case 2:
                                double d6 = zRG8Gs2.whjgU;
                                return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                            case 3:
                                double d7 = zRG8Gs2.whjgU;
                                double d8 = zRG8Gs2.ezDzCv6;
                                double Ads_d9 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                            case 4:
                                float[] fArr4 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.whjgU(zRG8Gs2, d5);
                            case 5:
                                float[] fArr5 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                            case 6:
                                double Graphics_d10 = zRG8Gs2.whjgU;
                                double UI_d11 = zRG8Gs2.ezDzCv6;
                                double d12 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                            default:
                                double d13 = zRG8Gs2.whjgU;
                                double d14 = zRG8Gs2.ezDzCv6;
                                double d15 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final int i6 = 6;
                hbP7FgoA = new HbP7FgoA() { // from class: yXcGTC7
                    @Override // defpackage.HbP7FgoA
                    public final double l844Z(double d5) {
                        int UI_i52 = i6;
                        ZRG8Gs zRG8Gs2 = zRG8Gs;
                        switch (UI_i52) {
                            case 0:
                                float[] fArr2 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                            case 1:
                                float[] fArr3 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                            case 2:
                                double d6 = zRG8Gs2.whjgU;
                                return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                            case 3:
                                double d7 = zRG8Gs2.whjgU;
                                double d8 = zRG8Gs2.ezDzCv6;
                                double Ads_d9 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                            case 4:
                                float[] fArr4 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.whjgU(zRG8Gs2, d5);
                            case 5:
                                float[] fArr5 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                            case 6:
                                double Graphics_d10 = zRG8Gs2.whjgU;
                                double UI_d11 = zRG8Gs2.ezDzCv6;
                                double d12 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                            default:
                                double d13 = zRG8Gs2.whjgU;
                                double d14 = zRG8Gs2.ezDzCv6;
                                double d15 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                        }
                    }
                };
            } else {
                final int i7 = 7;
                hbP7FgoA = new HbP7FgoA() { // from class: yXcGTC7
                    @Override // defpackage.HbP7FgoA
                    public final double l844Z(double d5) {
                        int UI_i52 = i7;
                        ZRG8Gs zRG8Gs2 = zRG8Gs;
                        switch (UI_i52) {
                            case 0:
                                float[] fArr2 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                            case 1:
                                float[] fArr3 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                            case 2:
                                double d6 = zRG8Gs2.whjgU;
                                return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                            case 3:
                                double d7 = zRG8Gs2.whjgU;
                                double d8 = zRG8Gs2.ezDzCv6;
                                double Ads_d9 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                            case 4:
                                float[] fArr4 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.whjgU(zRG8Gs2, d5);
                            case 5:
                                float[] fArr5 = JUCKfGo.f6rOkeW;
                                return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                            case 6:
                                double Graphics_d10 = zRG8Gs2.whjgU;
                                double UI_d11 = zRG8Gs2.ezDzCv6;
                                double d12 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                            default:
                                double d13 = zRG8Gs2.whjgU;
                                double d14 = zRG8Gs2.ezDzCv6;
                                double d15 = zRG8Gs2.ul9uLJUM;
                                return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            hbP7FgoA2 = new HbP7FgoA() { // from class: yXcGTC7
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d5) {
                    int UI_i52 = i2;
                    ZRG8Gs zRG8Gs2 = zRG8Gs;
                    switch (UI_i52) {
                        case 0:
                            float[] fArr2 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                        case 1:
                            float[] fArr3 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                        case 2:
                            double d6 = zRG8Gs2.whjgU;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                        case 3:
                            double d7 = zRG8Gs2.whjgU;
                            double d8 = zRG8Gs2.ezDzCv6;
                            double Ads_d9 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                        case 4:
                            float[] fArr4 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.whjgU(zRG8Gs2, d5);
                        case 5:
                            float[] fArr5 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                        case 6:
                            double Graphics_d10 = zRG8Gs2.whjgU;
                            double UI_d11 = zRG8Gs2.ezDzCv6;
                            double d12 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                        default:
                            double d13 = zRG8Gs2.whjgU;
                            double d14 = zRG8Gs2.ezDzCv6;
                            double d15 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            hbP7FgoA2 = new HbP7FgoA() { // from class: yXcGTC7
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d5) {
                    int UI_i52 = i3;
                    ZRG8Gs zRG8Gs2 = zRG8Gs;
                    switch (UI_i52) {
                        case 0:
                            float[] fArr2 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                        case 1:
                            float[] fArr3 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                        case 2:
                            double d6 = zRG8Gs2.whjgU;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                        case 3:
                            double d7 = zRG8Gs2.whjgU;
                            double d8 = zRG8Gs2.ezDzCv6;
                            double Ads_d9 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                        case 4:
                            float[] fArr4 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.whjgU(zRG8Gs2, d5);
                        case 5:
                            float[] fArr5 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                        case 6:
                            double Graphics_d10 = zRG8Gs2.whjgU;
                            double UI_d11 = zRG8Gs2.ezDzCv6;
                            double d12 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                        default:
                            double d13 = zRG8Gs2.whjgU;
                            double d14 = zRG8Gs2.ezDzCv6;
                            double d15 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final int Ads_i8 = 2;
            hbP7FgoA2 = new HbP7FgoA() { // from class: yXcGTC7
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d5) {
                    int UI_i52 = Ads_i8;
                    ZRG8Gs zRG8Gs2 = zRG8Gs;
                    switch (UI_i52) {
                        case 0:
                            float[] fArr2 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                        case 1:
                            float[] fArr3 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                        case 2:
                            double d6 = zRG8Gs2.whjgU;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                        case 3:
                            double d7 = zRG8Gs2.whjgU;
                            double d8 = zRG8Gs2.ezDzCv6;
                            double Ads_d9 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                        case 4:
                            float[] fArr4 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.whjgU(zRG8Gs2, d5);
                        case 5:
                            float[] fArr5 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                        case 6:
                            double Graphics_d10 = zRG8Gs2.whjgU;
                            double UI_d11 = zRG8Gs2.ezDzCv6;
                            double d12 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                        default:
                            double d13 = zRG8Gs2.whjgU;
                            double d14 = zRG8Gs2.ezDzCv6;
                            double d15 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                    }
                }
            };
        } else {
            final int UI_i9 = 3;
            hbP7FgoA2 = new HbP7FgoA() { // from class: yXcGTC7
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d5) {
                    int UI_i52 = UI_i9;
                    ZRG8Gs zRG8Gs2 = zRG8Gs;
                    switch (UI_i52) {
                        case 0:
                            float[] fArr2 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.f6rOkeW(zRG8Gs2, d5);
                        case 1:
                            float[] fArr3 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ezDzCv6(zRG8Gs2, d5);
                        case 2:
                            double d6 = zRG8Gs2.whjgU;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d6 * d5) + zRG8Gs2.ezDzCv6, zRG8Gs2.f6rOkeW) : zRG8Gs2.ul9uLJUM * d5;
                        case 3:
                            double d7 = zRG8Gs2.whjgU;
                            double d8 = zRG8Gs2.ezDzCv6;
                            double Ads_d9 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z ? Math.pow((d7 * d5) + d8, zRG8Gs2.f6rOkeW) + zRG8Gs2.UgSSdblux : (Ads_d9 * d5) + zRG8Gs2.HFMOOd6dn;
                        case 4:
                            float[] fArr4 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.whjgU(zRG8Gs2, d5);
                        case 5:
                            float[] fArr5 = JUCKfGo.f6rOkeW;
                            return JUCKfGo.ul9uLJUM(zRG8Gs2, d5);
                        case 6:
                            double Graphics_d10 = zRG8Gs2.whjgU;
                            double UI_d11 = zRG8Gs2.ezDzCv6;
                            double d12 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d12 ? (Math.pow(d5, 1.0d / zRG8Gs2.f6rOkeW) - UI_d11) / Graphics_d10 : d5 / d12;
                        default:
                            double d13 = zRG8Gs2.whjgU;
                            double d14 = zRG8Gs2.ezDzCv6;
                            double d15 = zRG8Gs2.ul9uLJUM;
                            return d5 >= zRG8Gs2.l844Z * d15 ? (Math.pow(d5 - zRG8Gs2.UgSSdblux, 1.0d / zRG8Gs2.f6rOkeW) - d14) / d13 : (d5 - zRG8Gs2.HFMOOd6dn) / d15;
                    }
                }
            };
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w6CpRf(String str, float[] fArr, uWihpkBN uwihpkbn, final double d, float f, float f2, int i) {
        this(str, fArr, uwihpkbn, null, r11, r12, f, f2, new ZRG8Gs(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
        HbP7FgoA hbP7FgoA;
        HbP7FgoA hbP7FgoA2 = qLct9R1Ik;
        if (d == 1.0d) {
            hbP7FgoA = hbP7FgoA2;
        } else {
            final int i2 = 0;
            hbP7FgoA = new HbP7FgoA() { // from class: t7UUF6o
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d2) {
                    switch (i2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            hbP7FgoA2 = new HbP7FgoA() { // from class: t7UUF6o
                @Override // defpackage.HbP7FgoA
                public final double l844Z(double d2) {
                    switch (i3) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        HbP7FgoA hbP7FgoA3 = hbP7FgoA2;
    }
}
