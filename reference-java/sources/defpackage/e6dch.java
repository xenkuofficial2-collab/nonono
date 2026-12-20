package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e6dch {
    public static final float[] ADIKda;
    public static final float[] pCMOplmOO;
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final xTCUf4aI ul9uLJUM = new xTCUf4aI(new t8uXYFVy(3));
    public final int whjgU;
    public static final int[] l844Z = {1, -1, 0, 0, 1, -1, 1, -1};
    public static final int[] UgSSdblux = {0, 0, 1, -1, 1, 1, -1, -1};
    public static final float[] HFMOOd6dn = {1.0f, 1.0f, 1.0f, 1.0f, 0.7071f, 0.7071f, 0.7071f, 0.7071f};

    static {
        float[] fArr = new float[1025];
        for (int i = 0; i < 1025; i++) {
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(i / 1024.0f, 0.02f, 0.98f);
            fArr[i] = (float) Math.log(j8bBm6Bc / (1.0f - j8bBm6Bc));
        }
        pCMOplmOO = fArr;
        float[] fArr2 = new float[1025];
        for (int i2 = 0; i2 < 1025; i2++) {
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(i2 / 1024.0f, 0.04f, 0.96f);
            fArr2[i2] = (float) Math.log(j8bBm6Bc2 / (1.0f - j8bBm6Bc2));
        }
        ADIKda = fArr2;
    }

    public e6dch(int i, int i2) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i * i2;
    }

    public static int UgSSdblux(int i, boolean Ads_z, boolean[] zArr, boolean[] zArr2, int[] iArr, int i2) {
        if (zArr2[i] || zArr[i] != Ads_z) {
            return i2;
        }
        zArr2[i] = true;
        iArr[i2] = i;
        return i2 + 1;
    }

    public static float l844Z(float[] fArr, int i, int i2, int i3, int i4, float f, float f2) {
        float f3 = fArr[i];
        float whjgU = v9PYFr2V.whjgU(fArr[i2], f3, f, f3);
        float f4 = fArr[i3];
        return (((((fArr[i4] - f4) * f) + f4) - whjgU) * f2) + whjgU;
    }

    public static float pCMOplmOO(Graphics_Hew5naon hew5naon, int i) {
        float f = ((float[]) hew5naon.QVd7WzeM)[i];
        float f2 = ((float[]) hew5naon.ETXmI)[i];
        return (f2 * f2) + (f * f);
    }

    public final byte[] ADIKda(XaeDjnlqw xaeDjnlqw, XaeDjnlqw xaeDjnlqw2, boolean[] zArr, float[] fArr, float f, byte[] bArr, Graphics_Hew5naon hew5naon, float f2, byte[] bArr2, PoseTrack_BwRocq bwRocq) {
        float f3;
        int i;
        int i2;
        float f4;
        int[] iArr;
        float f6rOkeW;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float f10;
        byte[] bArr3 = bArr;
        xaeDjnlqw2.getClass();
        int[] iArr2 = xaeDjnlqw2.ezDzCv6;
        int i3 = xaeDjnlqw2.whjgU;
        int i4 = xaeDjnlqw2.f6rOkeW;
        int j8bBm6Bc = (int) (((EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0f) * 4.0f) + 1.0f);
        ESWhE7 eSWhE7 = (ESWhE7) bwRocq.AAWjF6fH;
        float[] fArr2 = (float[]) bwRocq.QVd7WzeM;
        float[] fArr3 = (float[]) bwRocq.ETXmI;
        if (bArr3 == null || bArr3.length != i4 * i3 || hew5naon == null) {
            f3 = f2;
            bArr3 = null;
        } else {
            f3 = f2;
        }
        float j8bBm6Bc2 = ((EffectDef_p54LN8d.j8bBm6Bc(f3, TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0f) * 0.19999999f) + 0.7f;
        float f11 = i4;
        int i5 = this.f6rOkeW;
        float f12 = 1.0f;
        float f13 = i5;
        float f14 = f11 / f13;
        float f15 = i3;
        byte[] bArr4 = bArr3;
        int i6 = this.whjgU;
        float f16 = i6;
        float f17 = f15 / f16;
        float[] fArr4 = new float[this.ezDzCv6];
        f6rOkeW(zArr, fArr4);
        byte[] bArr5 = new byte[i4 * i3];
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        float[] fArr5 = new float[i4];
        int[] iArr5 = new int[i4];
        int i7 = 0;
        while (i7 < i4) {
            int Ads_i8 = i7;
            float[] fArr6 = fArr4;
            float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc((((i7 + 0.5f) * f13) / f11) - 0.5f, TimelineKeyframeEngine.ezDzCv6, f13 - 1.0f);
            int UI_i9 = (int) j8bBm6Bc3;
            iArr3[Ads_i8] = UI_i9;
            int i10 = i5 - 1;
            iArr4[Ads_i8] = Math.min(UI_i9 + 1, i10);
            fArr5[Ads_i8] = j8bBm6Bc3 - iArr3[Ads_i8];
            int i11 = (int) (j8bBm6Bc3 + 0.5f);
            if (i11 <= i10) {
                i10 = i11;
            }
            iArr5[Ads_i8] = i10;
            i7 = Ads_i8 + 1;
            fArr4 = fArr6;
        }
        float[] fArr7 = fArr4;
        int i12 = 0;
        while (i12 < i3) {
            float f18 = i12;
            float j8bBm6Bc4 = EffectDef_p54LN8d.j8bBm6Bc((((f18 + 0.5f) * f16) / f15) - 0.5f, TimelineKeyframeEngine.ezDzCv6, f16 - f12);
            int i13 = (int) j8bBm6Bc4;
            int i14 = i13 * i5;
            int i15 = i12;
            int i16 = i6 - 1;
            int min = Math.min(i13 + 1, i16) * i5;
            float f19 = j8bBm6Bc4 - i13;
            int i17 = (int) (j8bBm6Bc4 + 0.5f);
            if (i17 <= i16) {
                i16 = i17;
            }
            int i18 = i16 * i5;
            int i19 = 0;
            while (i19 < i4) {
                int i20 = (i15 * i4) + i19;
                int DataModel_i21 = i18 + iArr5[i19];
                int i22 = min;
                if (fArr7[DataModel_i21] > (j8bBm6Bc * 2) + 1) {
                    bArr5[i20] = zArr[DataModel_i21] ? (byte) -1 : (byte) 0;
                    i = i4;
                    i2 = i18;
                    f4 = f16;
                    iArr = iArr2;
                    f6 = f19;
                    UI_f7 = f12;
                } else {
                    int i23 = iArr3[i19];
                    int i24 = i14 + i23;
                    int i25 = iArr4[i19];
                    int i26 = i14 + i25;
                    int i27 = i22 + i23;
                    int i28 = i22 + i25;
                    float f20 = fArr5[i19];
                    i = i4;
                    float f21 = fArr2[i24];
                    i2 = i18;
                    float whjgU = v9PYFr2V.whjgU(fArr2[i26], f21, f20, f21);
                    float f22 = fArr2[i27];
                    float whjgU2 = v9PYFr2V.whjgU(fArr2[i28], f22, f20, f22);
                    float f23 = fArr3[i24];
                    float whjgU3 = v9PYFr2V.whjgU(fArr3[i26], f23, f20, f23);
                    float f24 = fArr3[i27];
                    f4 = f16;
                    float whjgU4 = v9PYFr2V.whjgU(fArr3[i28], f24, f20, f24);
                    if (bArr4 != null) {
                        int i29 = -1;
                        float f25 = TimelineKeyframeEngine.ezDzCv6;
                        while (i29 < 2) {
                            int i30 = i29;
                            int[] iArr6 = iArr2;
                            int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i15 + i29, 0, i3 - 1) * i;
                            float f26 = i30 == 0 ? 2.0f : f12;
                            int i31 = -1;
                            while (i31 < 2) {
                                f25 = (eSWhE7.f6rOkeW(iArr6[EffectDef_p54LN8d.Nz1TwXGk(i19 + i31, 0, i - 1) + Nz1TwXGk]) * (i31 == 0 ? 2.0f : f12) * f26) + f25;
                                i31++;
                                f26 = f26;
                            }
                            i29 = i30 + 1;
                            iArr2 = iArr6;
                        }
                        iArr = iArr2;
                        f6rOkeW = f25 * 0.0625f;
                    } else {
                        iArr = iArr2;
                        f6rOkeW = eSWhE7.f6rOkeW(iArr[i20]);
                    }
                    float j8bBm6Bc5 = EffectDef_p54LN8d.j8bBm6Bc(v9PYFr2V.whjgU(whjgU4, whjgU3, f19, ((((whjgU2 - whjgU) * f19) + whjgU) * f6rOkeW) + whjgU3), TimelineKeyframeEngine.ezDzCv6, f12);
                    if (bArr4 == null || !(bArr2 == null || bArr2[DataModel_i21] == 0)) {
                        f5 = j8bBm6Bc5;
                        f6 = f19;
                        UI_f7 = 1.0f;
                        f8 = 255.0f;
                    } else {
                        hew5naon.getClass();
                        f6 = f19;
                        float l844Z2 = l844Z((float[]) hew5naon.QVd7WzeM, i24, i26, i27, i28, f20, f6);
                        float l844Z3 = l844Z((float[]) hew5naon.ETXmI, i24, i26, i27, i28, f20, f6);
                        float f27 = i19;
                        float f28 = l844Z2 * f14;
                        if (Math.abs(f28) >= 0.35f || Math.abs(l844Z3 * f17) >= 0.35f) {
                            f27 += f28;
                            f10 = (l844Z3 * f17) + f18;
                        } else {
                            f10 = f18;
                        }
                        int i32 = i - 1;
                        f8 = 255.0f;
                        float j8bBm6Bc6 = EffectDef_p54LN8d.j8bBm6Bc(f27, TimelineKeyframeEngine.ezDzCv6, i32);
                        int i33 = i3 - 1;
                        f5 = j8bBm6Bc5;
                        float j8bBm6Bc7 = EffectDef_p54LN8d.j8bBm6Bc(f10, TimelineKeyframeEngine.ezDzCv6, i33);
                        int i34 = (int) j8bBm6Bc6;
                        if (i34 > i32) {
                            i34 = i32;
                        }
                        int i35 = (int) j8bBm6Bc7;
                        if (i35 > i33) {
                            i35 = i33;
                        }
                        int min2 = Math.min(i34 + 1, i32);
                        int min3 = Math.min(i35 + 1, i33);
                        float f29 = j8bBm6Bc6 - i34;
                        float f30 = j8bBm6Bc7 - i35;
                        int i36 = i35 * i;
                        int i37 = bArr4[i36 + i34] & 255;
                        int i38 = bArr4[i36 + min2] & 255;
                        int i39 = min3 * i;
                        int i40 = bArr4[i34 + i39] & 255;
                        int i41 = bArr4[i39 + min2] & 255;
                        float f31 = ((i38 - i37) * f29) + i37;
                        float f32 = (((((((i41 - i40) * f29) + i40) - f31) * f30) + f31) / 255.0f) - f5;
                        if (Math.abs(f32) <= 0.35f) {
                            UI_f7 = 1.0f;
                            Ads_f9 = (((l844Z((float[]) hew5naon.yzolvGg, i24, i26, i27, i28, f20, f6) * j8bBm6Bc2) / (Timeline_vOY1MgJ.IexGxNR(pCMOplmOO(hew5naon, i24), pCMOplmOO(hew5naon, i26), pCMOplmOO(hew5naon, i27), pCMOplmOO(hew5naon, i28)) + 1.0f)) * f32) + f5;
                            bArr5[i20] = (byte) ((Ads_f9 * f8) + 0.5f);
                        } else {
                            UI_f7 = 1.0f;
                        }
                    }
                    Ads_f9 = f5;
                    bArr5[i20] = (byte) ((Ads_f9 * f8) + 0.5f);
                }
                i19++;
                f12 = UI_f7;
                f19 = f6;
                min = i22;
                i4 = i;
                i18 = i2;
                f16 = f4;
                iArr2 = iArr;
            }
            i12 = i15 + 1;
            i4 = i4;
        }
        return bArr5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:293:0x0a91, code lost:
    
        if (((java.lang.Boolean) r8.get(r11)).booleanValue() != false) goto L506;
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0911 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x08f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0aa6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final GLRender_lv1 HFMOOd6dn(UJelvtPo uJelvtPo) {
        float f;
        HxsXtpw4 hxsXtpw4;
        float[] fArr;
        boolean[] zArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int whjgU;
        int whjgU2;
        int i6;
        int[] iArr;
        float f2;
        xTCUf4aI xtcuf4ai;
        int i7;
        int Ads_i8;
        float f3;
        float f4;
        int UI_i9;
        int i10;
        ESWhE7 eSWhE7;
        float f5;
        float f6;
        PoseTrack_BwRocq ul9uLJUM;
        float UI_f7;
        int i11;
        ArrayList arrayList;
        boolean Ads_z;
        Object next;
        int[] iArr2;
        boolean[] zArr2;
        boolean z2;
        int i12;
        boolean[] zArr3;
        boolean[] zArr4;
        boolean z3;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean Ads_z4;
        int i17;
        boolean[] zArr5;
        boolean[] zArr6;
        boolean z5;
        int[] iArr3;
        int i18;
        float[] fArr2;
        byte[] bArr;
        float f8;
        float Ads_f9;
        float f10;
        HxsXtpw4 hxsXtpw42 = uJelvtPo.HFMOOd6dn;
        float[] fArr3 = uJelvtPo.ADIKda;
        XaeDjnlqw xaeDjnlqw = uJelvtPo.f6rOkeW;
        int[] iArr4 = xaeDjnlqw.ezDzCv6;
        int i19 = this.ezDzCv6;
        float[] fArr4 = new float[i19];
        byte[] bArr2 = uJelvtPo.whjgU;
        float[] fArr5 = uJelvtPo.l844Z;
        float[] fArr6 = uJelvtPo.ezDzCv6;
        float[] whjgU3 = fArr6 != null ? whjgU(3, whjgU(3, fArr6)) : null;
        if (fArr5 != null) {
            int i20 = 0;
            while (i20 < i19) {
                fArr4[i20] = (PoseTrack_SidGeT8.ezDzCv6(fArr5[i20], pCMOplmOO) * uJelvtPo.UgSSdblux) + fArr4[i20];
                i20++;
                fArr3 = fArr3;
            }
        }
        float[] fArr7 = fArr3;
        float f11 = 0.5f;
        if (whjgU3 != null) {
            int DataModel_i21 = 0;
            while (DataModel_i21 < i19) {
                float f12 = whjgU3[DataModel_i21];
                float[] fArr8 = ADIKda;
                float ezDzCv6 = PoseTrack_SidGeT8.ezDzCv6(f12, fArr8);
                if (Math.abs(fArr7 != null ? fArr7[DataModel_i21] : TimelineKeyframeEngine.ezDzCv6) > f11) {
                    Ads_f9 = f11;
                } else {
                    Ads_f9 = f11;
                    float[] fArr9 = uJelvtPo.AAWjF6fH;
                    if (fArr9 != null) {
                        f10 = fArr9[DataModel_i21];
                        fArr6.getClass();
                        fArr4[DataModel_i21] = ((((PoseTrack_SidGeT8.ezDzCv6(fArr6[DataModel_i21], fArr8) - ezDzCv6) * f10 * 0.85f) + ezDzCv6) * uJelvtPo.ul9uLJUM) + fArr4[DataModel_i21];
                        DataModel_i21++;
                        f11 = Ads_f9;
                    }
                }
                f10 = TimelineKeyframeEngine.ezDzCv6;
                fArr6.getClass();
                fArr4[DataModel_i21] = ((((PoseTrack_SidGeT8.ezDzCv6(fArr6[DataModel_i21], fArr8) - ezDzCv6) * f10 * 0.85f) + ezDzCv6) * uJelvtPo.ul9uLJUM) + fArr4[DataModel_i21];
                DataModel_i21++;
                f11 = Ads_f9;
            }
        }
        float f13 = f11;
        float f14 = 2.0f;
        int i22 = this.whjgU;
        int i23 = this.f6rOkeW;
        if (fArr5 == null && whjgU3 == null && bArr2 != null) {
            float[] fArr10 = new float[i19];
            for (int i24 = 0; i24 < i19; i24++) {
                fArr10[i24] = bArr2[i24] == 1 ? 0.0f : 1.0E9f;
            }
            ezDzCv6(fArr10);
            float sqrt = ((float) Math.sqrt((i22 * i22) + (i23 * i23))) * 0.18f;
            int i25 = 0;
            while (i25 < i19) {
                fArr4[i25] = (2.5f - (Math.min(fArr10[i25] / sqrt, 2.0f) * 5.0f)) + fArr4[i25];
                i25++;
                iArr4 = iArr4;
            }
        }
        int[] iArr5 = iArr4;
        byte Ads_b = 2;
        if (hxsXtpw42 == null) {
            hxsXtpw4 = new HxsXtpw4();
            int i26 = 0;
            while (i26 < i19) {
                byte b2 = bArr2 != null ? bArr2[i26] : (byte) 0;
                if (b2 == 1) {
                    hxsXtpw4.f6rOkeW(2.0f, iArr5[i26], true);
                } else if (b2 == Ads_b) {
                    hxsXtpw4.f6rOkeW(2.0f, iArr5[i26], false);
                } else {
                    float f15 = fArr4[i26];
                    if (f15 > 2.0f) {
                        hxsXtpw4.f6rOkeW(1.0f, iArr5[i26], true);
                    } else if (f15 < -2.0f) {
                        hxsXtpw4.f6rOkeW(1.0f, iArr5[i26], false);
                        i26++;
                        Ads_b = 2;
                    }
                    i26++;
                    Ads_b = 2;
                }
                i26++;
                Ads_b = 2;
            }
            boolean z6 = false;
            float f16 = 1.0f;
            if (hxsXtpw4.ezDzCv6()) {
                for (int i27 = 0; i27 < i23; i27++) {
                    hxsXtpw4.f6rOkeW(1.0f, iArr5[i27], false);
                    hxsXtpw4.f6rOkeW(1.0f, iArr5[((i22 - 1) * i23) + i27], false);
                }
                int i28 = 0;
                while (i28 < i22) {
                    hxsXtpw4.f6rOkeW(f16, iArr5[i28 * i23], z6);
                    hxsXtpw4.f6rOkeW(f16, iArr5[(r14 + i23) - 1], z6);
                    i28++;
                    f14 = f14;
                    z6 = false;
                    f16 = 1.0f;
                }
            }
            f = f14;
        } else {
            f = 2.0f;
            hxsXtpw4 = hxsXtpw42;
        }
        int i29 = 4096;
        if (!hxsXtpw4.ezDzCv6()) {
            int i30 = 0;
            while (i30 < i19) {
                float f17 = fArr4[i30];
                int i31 = iArr5[i30];
                if (hxsXtpw4.ezDzCv6()) {
                    i18 = i30;
                    fArr2 = fArr4;
                    bArr = bArr2;
                    f8 = 0.0f;
                } else {
                    float[] fArr11 = hxsXtpw4.l844Z;
                    if (fArr11 == null) {
                        fArr11 = new float[i29];
                        i18 = i30;
                        int i32 = 0;
                        while (i32 < i29) {
                            int i33 = i32;
                            fArr11[i33] = EffectDef_p54LN8d.j8bBm6Bc((float) Math.log(((hxsXtpw4.ezDzCv6[i32] + f13) / (hxsXtpw4.f6rOkeW + 2048.0f)) / ((hxsXtpw4.ul9uLJUM[i33] + f13) / (hxsXtpw4.whjgU + 2048.0f))), -3.0f, 3.0f);
                            fArr4 = fArr4;
                            i32 = i33 + 1;
                            bArr2 = bArr2;
                            i29 = 4096;
                        }
                        fArr2 = fArr4;
                        bArr = bArr2;
                        hxsXtpw4.l844Z = fArr11;
                    } else {
                        i18 = i30;
                        fArr2 = fArr4;
                        bArr = bArr2;
                    }
                    f8 = fArr11[(((i31 >> 20) & 15) << 8) | (((i31 >> 12) & 15) << 4) | ((i31 >> 4) & 15)];
                }
                fArr2[i18] = (0.7f * f8) + f17;
                fArr4 = fArr2;
                i30 = i18 + 1;
                bArr2 = bArr;
                i29 = 4096;
            }
        }
        float[] fArr12 = fArr4;
        byte[] bArr3 = bArr2;
        int i34 = 8;
        if (fArr7 != null) {
            for (int i35 = 0; i35 < i19; i35++) {
                fArr12[i35] = fArr12[i35] + fArr7[i35];
            }
        }
        boolean[] zArr7 = new boolean[i19];
        for (int i36 = 0; i36 < i19; i36++) {
            zArr7[i36] = fArr12[i36] > TimelineKeyframeEngine.ezDzCv6;
        }
        if (bArr3 != null) {
            for (int i37 = 0; i37 < i19; i37++) {
                byte b3 = bArr3[i37];
                if (b3 == 1) {
                    zArr7[i37] = true;
                } else if (b3 == 2) {
                    zArr7[i37] = false;
                }
            }
        }
        float[] fArr13 = new float[i19];
        f6rOkeW(zArr7, fArr13);
        int[] iArr6 = new int[i19];
        for (int i38 = 0; i38 < i19; i38++) {
            iArr6[i38] = -1;
        }
        int i39 = 0;
        for (int i40 = 0; i40 < i19; i40++) {
            if ((bArr3 == null || bArr3[i40] == 0) && (Math.abs(fArr12[i40]) < 3.5f || fArr13[i40] <= 4.0f)) {
                iArr6[i40] = i39;
                i39++;
            }
        }
        if (i39 == 0) {
            fArr = fArr12;
            zArr = zArr7;
            i = 2;
        } else {
            double d = 0.0d;
            int i41 = 0;
            int i42 = 0;
            while (i41 < i22 - 1) {
                int i43 = 0;
                while (i43 < i23 - 1) {
                    int i44 = (i41 * i23) + i43;
                    d += PoseTrack_SidGeT8.pCMOplmOO(iArr5[i44], iArr5[i44 + i23]) + PoseTrack_SidGeT8.pCMOplmOO(iArr5[i44], iArr5[i44 + 1]);
                    i42 += 2;
                    i43 += 2;
                    iArr6 = iArr6;
                    i41 = i41;
                    fArr12 = fArr12;
                    zArr7 = zArr7;
                }
                i41 += 2;
                fArr12 = fArr12;
            }
            fArr = fArr12;
            zArr = zArr7;
            int[] iArr7 = iArr6;
            double d2 = i42 != 0 ? d / i42 : 0.0d;
            float f18 = d2 <= 1.0E-6d ? 0.0f : (float) (1.0d / (d2 * 2.0d));
            xTCUf4aI xtcuf4ai2 = this.ul9uLJUM;
            DJLFbEDR dJLFbEDR = (DJLFbEDR) xtcuf4ai2.getValue();
            if (i39 > dJLFbEDR.ul9uLJUM.length) {
                dJLFbEDR.ul9uLJUM = new int[i39];
                dJLFbEDR.l844Z = new int[i39];
                dJLFbEDR.UgSSdblux = new boolean[i39];
                dJLFbEDR.HFMOOd6dn = new int[i39];
                dJLFbEDR.pCMOplmOO = new int[i39];
                dJLFbEDR.ADIKda = new int[i39];
                dJLFbEDR.AAWjF6fH = new boolean[i39];
                int i45 = i39 + 1;
                dJLFbEDR.LyrUgTu = new int[i45];
                dJLFbEDR.VqSO4Lt = new int[i45];
            }
            int i46 = i39 * 8;
            if (i46 > dJLFbEDR.QVd7WzeM.length) {
                dJLFbEDR.QVd7WzeM = new int[i46];
                dJLFbEDR.ETXmI = new int[i46];
                dJLFbEDR.yzolvGg = new int[i46];
            }
            dJLFbEDR.f6rOkeW = i39;
            dJLFbEDR.whjgU = 0;
            int[] iArr8 = dJLFbEDR.ul9uLJUM;
            iArr8.getClass();
            Arrays.fill(iArr8, 0, i39, -1);
            int[] iArr9 = dJLFbEDR.HFMOOd6dn;
            iArr9.getClass();
            Arrays.fill(iArr9, 0, i39, 0);
            int i47 = 0;
            while (i47 < i22) {
                int i48 = 0;
                while (i48 < i23) {
                    int i49 = (i47 * i23) + i48;
                    int i50 = iArr7[i49];
                    if (i50 >= 0) {
                        iArr = iArr7;
                        xtcuf4ai = xtcuf4ai2;
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(fArr[i49], -8.0f, 8.0f);
                        float v1apS = PoseTrack_SidGeT8.v1apS(-j8bBm6Bc);
                        float v1apS2 = PoseTrack_SidGeT8.v1apS(j8bBm6Bc);
                        int DataModel_i51 = 0;
                        while (true) {
                            f3 = v1apS2;
                            if (DataModel_i51 >= i34) {
                                break;
                            }
                            int UI_i52 = i48 + l844Z[DataModel_i51];
                            float f19 = v1apS;
                            int i53 = i47 + UgSSdblux[DataModel_i51];
                            if (UI_i52 < 0 || i53 < 0 || UI_i52 >= i23 || i53 >= i22) {
                                f4 = f18;
                                UI_i9 = i47;
                                i10 = i48;
                            } else {
                                int i54 = (i53 * i23) + UI_i52;
                                f4 = f18;
                                float pCMOplmOO2 = PoseTrack_SidGeT8.pCMOplmOO(iArr5[i49], iArr5[i54]) * (-f18);
                                int i55 = i47;
                                i10 = i48;
                                float exp = ((float) Math.exp(pCMOplmOO2)) * 2.2f * HFMOOd6dn[DataModel_i51];
                                int i56 = iArr[i54];
                                if (i56 >= 0) {
                                    if (i54 > i49) {
                                        DJLFbEDR dJLFbEDR2 = (DJLFbEDR) xtcuf4ai.getValue();
                                        int i57 = (int) (exp * 256.0f);
                                        if (i57 <= 0) {
                                            dJLFbEDR2.getClass();
                                        } else {
                                            int i58 = dJLFbEDR2.whjgU + 2;
                                            int[] iArr10 = dJLFbEDR2.QVd7WzeM;
                                            UI_i9 = i55;
                                            if (i58 > iArr10.length) {
                                                int length = iArr10.length * 2;
                                                dJLFbEDR2.QVd7WzeM = Arrays.copyOf(iArr10, length);
                                                dJLFbEDR2.ETXmI = Arrays.copyOf(dJLFbEDR2.ETXmI, length);
                                                dJLFbEDR2.yzolvGg = Arrays.copyOf(dJLFbEDR2.yzolvGg, length);
                                            }
                                            int i59 = dJLFbEDR2.whjgU;
                                            int i60 = i59 + 1;
                                            dJLFbEDR2.whjgU = i59 + 2;
                                            int[] iArr11 = dJLFbEDR2.QVd7WzeM;
                                            iArr11[i59] = i56;
                                            int[] iArr12 = dJLFbEDR2.yzolvGg;
                                            iArr12[i59] = i57;
                                            int[] iArr13 = dJLFbEDR2.ETXmI;
                                            int[] iArr14 = dJLFbEDR2.ul9uLJUM;
                                            iArr13[i59] = iArr14[i50];
                                            iArr14[i50] = i59;
                                            iArr11[i60] = i50;
                                            iArr12[i60] = i57;
                                            iArr13[i60] = iArr14[i56];
                                            iArr14[i56] = i60;
                                            v1apS2 = f3;
                                            v1apS = f19;
                                            DataModel_i51++;
                                            i48 = i10;
                                            f18 = f4;
                                            i47 = UI_i9;
                                            i34 = 8;
                                        }
                                    }
                                    UI_i9 = i55;
                                } else {
                                    UI_i9 = i55;
                                    if (zArr[i54]) {
                                        v1apS2 = f3 + exp;
                                        v1apS = f19;
                                        DataModel_i51++;
                                        i48 = i10;
                                        f18 = f4;
                                        i47 = UI_i9;
                                        i34 = 8;
                                    } else {
                                        v1apS = f19 + exp;
                                        v1apS2 = f3;
                                        DataModel_i51++;
                                        i48 = i10;
                                        f18 = f4;
                                        i47 = UI_i9;
                                        i34 = 8;
                                    }
                                }
                            }
                            v1apS2 = f3;
                            v1apS = f19;
                            DataModel_i51++;
                            i48 = i10;
                            f18 = f4;
                            i47 = UI_i9;
                            i34 = 8;
                        }
                        f2 = f18;
                        i7 = i47;
                        Ads_i8 = i48;
                        int i61 = (int) (v1apS * 256.0f);
                        int i62 = (int) (f3 * 256.0f);
                        int[] iArr15 = ((DJLFbEDR) xtcuf4ai.getValue()).HFMOOd6dn;
                        iArr15[i50] = iArr15[i50] + (i62 - i61);
                        Math.min(i61, i62);
                    } else {
                        iArr = iArr7;
                        f2 = f18;
                        xtcuf4ai = xtcuf4ai2;
                        i7 = i47;
                        Ads_i8 = i48;
                    }
                    i48 = Ads_i8 + 1;
                    iArr7 = iArr;
                    xtcuf4ai2 = xtcuf4ai;
                    f18 = f2;
                    i47 = i7;
                    i34 = 8;
                }
                i47++;
                i34 = 8;
            }
            int[] iArr16 = iArr7;
            xTCUf4aI xtcuf4ai3 = xtcuf4ai2;
            i = 2;
            DJLFbEDR dJLFbEDR3 = (DJLFbEDR) xtcuf4ai3.getValue();
            boolean z7 = false;
            dJLFbEDR3.wZgCypW = 0;
            dJLFbEDR3.K9OlLG = 0;
            dJLFbEDR3.qLct9R1Ik = 0;
            dJLFbEDR3.rj2oTU = 0;
            dJLFbEDR3.ezDzCv6 = 0;
            int i63 = dJLFbEDR3.f6rOkeW;
            int i64 = 0;
            while (i64 < i63) {
                dJLFbEDR3.AAWjF6fH[i64] = z7;
                dJLFbEDR3.pCMOplmOO[i64] = z7 ? 1 : 0;
                int i65 = dJLFbEDR3.HFMOOd6dn[i64];
                if (i65 > 0) {
                    dJLFbEDR3.UgSSdblux[i64] = z7;
                    dJLFbEDR3.l844Z[i64] = -2;
                    dJLFbEDR3.ADIKda[i64] = 1;
                    dJLFbEDR3.f6rOkeW(i64);
                } else if (i65 < 0) {
                    dJLFbEDR3.UgSSdblux[i64] = true;
                    dJLFbEDR3.l844Z[i64] = -2;
                    dJLFbEDR3.ADIKda[i64] = 1;
                    dJLFbEDR3.f6rOkeW(i64);
                } else {
                    dJLFbEDR3.l844Z[i64] = -1;
                    i64++;
                    z7 = false;
                }
                i64++;
                z7 = false;
            }
            int i66 = -1;
            int i67 = -1;
            while (true) {
                if (i67 < 0 || dJLFbEDR3.l844Z[i67] == i66) {
                    while (true) {
                        int i68 = dJLFbEDR3.wZgCypW;
                        if (i68 == dJLFbEDR3.K9OlLG) {
                            i2 = -1;
                            break;
                        }
                        int[] iArr17 = dJLFbEDR3.LyrUgTu;
                        i2 = iArr17[i68];
                        dJLFbEDR3.wZgCypW = (i68 + 1) % iArr17.length;
                        dJLFbEDR3.AAWjF6fH[i2] = false;
                        if (dJLFbEDR3.l844Z[i2] != -1) {
                            break;
                        }
                    }
                    if (i2 < 0) {
                        break;
                    }
                    i67 = i2;
                }
                boolean z8 = dJLFbEDR3.UgSSdblux[i67];
                int[] iArr18 = dJLFbEDR3.ul9uLJUM;
                if (z8) {
                    i3 = i67;
                    int i69 = iArr18[i3];
                    while (i69 >= 0) {
                        int i70 = i69 ^ 1;
                        if (dJLFbEDR3.yzolvGg[i70] > 0) {
                            int i71 = dJLFbEDR3.QVd7WzeM[i69];
                            int[] iArr19 = dJLFbEDR3.l844Z;
                            int i72 = iArr19[i71];
                            boolean[] zArr8 = dJLFbEDR3.UgSSdblux;
                            if (i72 == -1) {
                                zArr8[i71] = true;
                                iArr19[i71] = i70;
                                int[] iArr20 = dJLFbEDR3.pCMOplmOO;
                                iArr20[i71] = iArr20[i3];
                                int[] iArr21 = dJLFbEDR3.ADIKda;
                                iArr21[i71] = iArr21[i3] + 1;
                                dJLFbEDR3.f6rOkeW(i71);
                            } else {
                                if (!zArr8[i71]) {
                                    i5 = i70;
                                    break;
                                }
                                int[] iArr22 = dJLFbEDR3.pCMOplmOO;
                                if (iArr22[i71] <= iArr22[i3]) {
                                    int[] iArr23 = dJLFbEDR3.ADIKda;
                                    i4 = i69;
                                    if (iArr23[i71] > iArr23[i3]) {
                                        iArr19[i71] = i70;
                                        iArr22[i71] = iArr22[i3];
                                        iArr23[i71] = iArr23[i3] + 1;
                                    }
                                    i69 = dJLFbEDR3.ETXmI[i4];
                                }
                            }
                        }
                        i4 = i69;
                        i69 = dJLFbEDR3.ETXmI[i4];
                    }
                    i5 = -1;
                } else {
                    i5 = iArr18[i67];
                    while (i5 >= 0) {
                        if (dJLFbEDR3.yzolvGg[i5] > 0) {
                            int i73 = dJLFbEDR3.QVd7WzeM[i5];
                            int[] iArr24 = dJLFbEDR3.l844Z;
                            int i74 = iArr24[i73];
                            boolean[] zArr9 = dJLFbEDR3.UgSSdblux;
                            if (i74 == -1) {
                                zArr9[i73] = false;
                                iArr24[i73] = i5 ^ 1;
                                int[] iArr25 = dJLFbEDR3.pCMOplmOO;
                                iArr25[i73] = iArr25[i67];
                                int[] iArr26 = dJLFbEDR3.ADIKda;
                                iArr26[i73] = iArr26[i67] + 1;
                                dJLFbEDR3.f6rOkeW(i73);
                            } else {
                                if (zArr9[i73]) {
                                    i3 = i67;
                                    break;
                                }
                                int[] iArr27 = dJLFbEDR3.pCMOplmOO;
                                if (iArr27[i73] <= iArr27[i67]) {
                                    int[] iArr28 = dJLFbEDR3.ADIKda;
                                    i6 = i67;
                                    if (iArr28[i73] > iArr28[i6]) {
                                        iArr24[i73] = i5 ^ 1;
                                        iArr27[i73] = iArr27[i6];
                                        iArr28[i73] = iArr28[i6] + 1;
                                    }
                                    i5 = dJLFbEDR3.ETXmI[i5];
                                    i67 = i6;
                                }
                            }
                        }
                        i6 = i67;
                        i5 = dJLFbEDR3.ETXmI[i5];
                        i67 = i6;
                    }
                    i3 = i67;
                    i5 = -1;
                }
                dJLFbEDR3.ezDzCv6++;
                if (i5 >= 0) {
                    int i75 = dJLFbEDR3.yzolvGg[i5];
                    int i76 = i5 ^ 1;
                    int i77 = dJLFbEDR3.QVd7WzeM[i76];
                    while (true) {
                        int i78 = dJLFbEDR3.l844Z[i77];
                        if (i78 == -2) {
                            break;
                        }
                        i75 = Math.min(i75, dJLFbEDR3.yzolvGg[i78 ^ 1]);
                        i77 = dJLFbEDR3.QVd7WzeM[i78];
                    }
                    int min = Math.min(i75, dJLFbEDR3.HFMOOd6dn[i77]);
                    int i79 = dJLFbEDR3.QVd7WzeM[i5];
                    while (true) {
                        int i80 = dJLFbEDR3.l844Z[i79];
                        if (i80 == -2) {
                            break;
                        }
                        min = Math.min(min, dJLFbEDR3.yzolvGg[i80]);
                        i79 = dJLFbEDR3.QVd7WzeM[i80];
                    }
                    int min2 = Math.min(min, -dJLFbEDR3.HFMOOd6dn[i79]);
                    int[] iArr29 = dJLFbEDR3.yzolvGg;
                    iArr29[i76] = iArr29[i76] + min2;
                    iArr29[i5] = iArr29[i5] - min2;
                    int i81 = dJLFbEDR3.QVd7WzeM[i76];
                    while (true) {
                        int i82 = dJLFbEDR3.l844Z[i81];
                        if (i82 == -2) {
                            break;
                        }
                        int[] iArr30 = dJLFbEDR3.yzolvGg;
                        iArr30[i82] = iArr30[i82] + min2;
                        int i83 = i82 ^ 1;
                        int i84 = iArr30[i83] - min2;
                        iArr30[i83] = i84;
                        if (i84 == 0) {
                            dJLFbEDR3.ezDzCv6(i81);
                        }
                        i81 = dJLFbEDR3.QVd7WzeM[i82];
                    }
                    int[] iArr31 = dJLFbEDR3.HFMOOd6dn;
                    int i85 = iArr31[i81] - min2;
                    iArr31[i81] = i85;
                    if (i85 == 0) {
                        dJLFbEDR3.ezDzCv6(i81);
                    }
                    int i86 = dJLFbEDR3.QVd7WzeM[i5];
                    while (true) {
                        int i87 = dJLFbEDR3.l844Z[i86];
                        if (i87 == -2) {
                            break;
                        }
                        int[] iArr32 = dJLFbEDR3.yzolvGg;
                        int i88 = i87 ^ 1;
                        iArr32[i88] = iArr32[i88] + min2;
                        int i89 = iArr32[i87] - min2;
                        iArr32[i87] = i89;
                        if (i89 == 0) {
                            dJLFbEDR3.ezDzCv6(i86);
                        }
                        i86 = dJLFbEDR3.QVd7WzeM[i87];
                    }
                    int[] iArr33 = dJLFbEDR3.HFMOOd6dn;
                    int i90 = iArr33[i86] + min2;
                    iArr33[i86] = i90;
                    if (i90 == 0) {
                        dJLFbEDR3.ezDzCv6(i86);
                    }
                    while (true) {
                        int i91 = dJLFbEDR3.qLct9R1Ik;
                        if (i91 == dJLFbEDR3.rj2oTU) {
                            break;
                        }
                        int[] iArr34 = dJLFbEDR3.VqSO4Lt;
                        int i92 = iArr34[i91];
                        dJLFbEDR3.qLct9R1Ik = (i91 + 1) % iArr34.length;
                        boolean z9 = dJLFbEDR3.UgSSdblux[i92];
                        int[] iArr35 = dJLFbEDR3.ul9uLJUM;
                        int i93 = Integer.MAX_VALUE;
                        if (z9) {
                            int i94 = -1;
                            for (int i95 = iArr35[i92]; i95 >= 0; i95 = dJLFbEDR3.ETXmI[i95]) {
                                if (dJLFbEDR3.yzolvGg[i95] > 0) {
                                    int i96 = dJLFbEDR3.QVd7WzeM[i95];
                                    if (dJLFbEDR3.UgSSdblux[i96] && dJLFbEDR3.l844Z[i96] != -1 && (whjgU = dJLFbEDR3.whjgU(i96)) < i93) {
                                        i94 = i95;
                                        i93 = whjgU;
                                    }
                                }
                            }
                            dJLFbEDR3.l844Z[i92] = i94;
                            if (i94 != -1) {
                                dJLFbEDR3.pCMOplmOO[i92] = dJLFbEDR3.ezDzCv6;
                                dJLFbEDR3.ADIKda[i92] = i93 + 1;
                            } else {
                                for (int i97 = dJLFbEDR3.ul9uLJUM[i92]; i97 >= 0; i97 = dJLFbEDR3.ETXmI[i97]) {
                                    int i98 = dJLFbEDR3.QVd7WzeM[i97];
                                    int i99 = dJLFbEDR3.l844Z[i98];
                                    if (dJLFbEDR3.UgSSdblux[i98] && i99 != -1) {
                                        if (dJLFbEDR3.yzolvGg[i97] > 0) {
                                            dJLFbEDR3.f6rOkeW(i98);
                                        }
                                        if (i99 != -2 && i99 != -3 && dJLFbEDR3.QVd7WzeM[i99] == i92) {
                                            dJLFbEDR3.ezDzCv6(i98);
                                        }
                                    }
                                }
                            }
                        } else {
                            int i100 = -1;
                            for (int i101 = iArr35[i92]; i101 >= 0; i101 = dJLFbEDR3.ETXmI[i101]) {
                                if (dJLFbEDR3.yzolvGg[i101 ^ 1] > 0) {
                                    int i102 = dJLFbEDR3.QVd7WzeM[i101];
                                    if (!dJLFbEDR3.UgSSdblux[i102] && dJLFbEDR3.l844Z[i102] != -1 && (whjgU2 = dJLFbEDR3.whjgU(i102)) < i93) {
                                        i100 = i101;
                                        i93 = whjgU2;
                                    }
                                }
                            }
                            dJLFbEDR3.l844Z[i92] = i100;
                            if (i100 != -1) {
                                dJLFbEDR3.pCMOplmOO[i92] = dJLFbEDR3.ezDzCv6;
                                dJLFbEDR3.ADIKda[i92] = i93 + 1;
                            } else {
                                for (int i103 = dJLFbEDR3.ul9uLJUM[i92]; i103 >= 0; i103 = dJLFbEDR3.ETXmI[i103]) {
                                    int i104 = dJLFbEDR3.QVd7WzeM[i103];
                                    int i105 = dJLFbEDR3.l844Z[i104];
                                    if (!dJLFbEDR3.UgSSdblux[i104] && i105 != -1) {
                                        if (dJLFbEDR3.yzolvGg[i103 ^ 1] > 0) {
                                            dJLFbEDR3.f6rOkeW(i104);
                                        }
                                        if (i105 != -2 && i105 != -3 && dJLFbEDR3.QVd7WzeM[i105] == i92) {
                                            dJLFbEDR3.ezDzCv6(i104);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i67 = i3;
                } else {
                    i67 = -1;
                }
                i66 = -1;
            }
            for (int i106 = 0; i106 < i19; i106++) {
                int i107 = iArr16[i106];
                if (i107 >= 0) {
                    DJLFbEDR dJLFbEDR4 = (DJLFbEDR) xtcuf4ai3.getValue();
                    zArr[i106] = (dJLFbEDR4.l844Z[i107] == -1 || dJLFbEDR4.UgSSdblux[i107]) ? false : true;
                }
            }
        }
        int[] iArr36 = new int[i19];
        for (int i108 = 0; i108 < i19; i108++) {
            iArr36[i108] = -1;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        boolean[] zArr10 = new boolean[i19];
        int[] iArr37 = new int[i19];
        int[] iArr38 = new int[i19];
        Iterator it = oq9Xze3p.w1oFEcp8(Boolean.TRUE, Boolean.FALSE).iterator();
        int i109 = 0;
        while (it.hasNext()) {
            Iterator it2 = it;
            boolean booleanValue = ((Boolean) it.next()).booleanValue();
            int i110 = i22;
            int i111 = 0;
            Arrays.fill(zArr10, 0, i19, false);
            while (i111 < i19) {
                if (zArr10[i111]) {
                    boolean[] zArr11 = zArr;
                    iArr2 = iArr37;
                    zArr2 = zArr11;
                    z2 = booleanValue;
                    i12 = i111;
                } else {
                    i12 = i111;
                    if (zArr[i12] != booleanValue) {
                        boolean[] zArr12 = zArr;
                        iArr2 = iArr37;
                        zArr2 = zArr12;
                        z2 = booleanValue;
                    } else {
                        iArr37[0] = i12;
                        zArr10[i12] = true;
                        int i112 = 0;
                        int i113 = 0;
                        int i114 = 0;
                        boolean z10 = false;
                        boolean z11 = false;
                        int i115 = 1;
                        while (i115 > 0) {
                            int i116 = i115 - 1;
                            int i117 = iArr37[i116];
                            int i118 = i112 + 1;
                            iArr38[i112] = i117;
                            if (bArr3 != null) {
                                zArr4 = zArr10;
                                if (bArr3[i117] == ((byte) (booleanValue ? 1 : i))) {
                                    z3 = true;
                                    if (fArr6 != null) {
                                        if ((fArr6[i117] >= f13) == booleanValue) {
                                            i113++;
                                        }
                                    }
                                    i13 = i113;
                                    if (booleanValue ? fArr[i117] < -5.0f : fArr[i117] > f) {
                                    }
                                    boolean z12 = booleanValue;
                                    int i119 = i114;
                                    i14 = i117 % i23;
                                    boolean z13 = z3;
                                    i15 = i117 / i23;
                                    if (i14 != 0 || i15 == 0) {
                                        i16 = i13;
                                    } else {
                                        i16 = i13;
                                        if (i14 != i23 - 1 && i15 != i110 - 1) {
                                            Ads_z4 = z10;
                                            if (i14 > 0) {
                                                zArr5 = zArr;
                                                zArr6 = zArr4;
                                                z5 = z12;
                                                iArr3 = iArr37;
                                                i17 = UgSSdblux(i117 - 1, z5, zArr5, zArr6, iArr3, i116);
                                            } else {
                                                i17 = i116;
                                                zArr5 = zArr;
                                                zArr6 = zArr4;
                                                z5 = z12;
                                                iArr3 = iArr37;
                                            }
                                            if (i14 < i23 - 1) {
                                                i17 = UgSSdblux(i117 + 1, z5, zArr5, zArr6, iArr3, i17);
                                            }
                                            if (i15 > 0) {
                                                i17 = UgSSdblux(i117 - i23, z5, zArr5, zArr6, iArr3, i17);
                                            }
                                            if (i15 < i110 - 1) {
                                                int UgSSdblux2 = UgSSdblux(i117 + i23, z5, zArr5, zArr6, iArr3, i17);
                                                boolean[] zArr13 = zArr6;
                                                z10 = Ads_z4;
                                                zArr10 = zArr13;
                                                iArr37 = iArr3;
                                                i112 = i118;
                                                z11 = z13;
                                                i113 = i16;
                                                zArr = zArr5;
                                                i115 = UgSSdblux2;
                                                booleanValue = z5;
                                                i114 = i119;
                                            } else {
                                                boolean[] zArr14 = zArr6;
                                                z10 = Ads_z4;
                                                zArr10 = zArr14;
                                                booleanValue = z5;
                                                iArr37 = iArr3;
                                                i112 = i118;
                                                i114 = i119;
                                                i113 = i16;
                                                zArr = zArr5;
                                                i115 = i17;
                                                z11 = z13;
                                            }
                                        }
                                    }
                                    Ads_z4 = true;
                                    if (i14 > 0) {
                                    }
                                    if (i14 < i23 - 1) {
                                    }
                                    if (i15 > 0) {
                                    }
                                    if (i15 < i110 - 1) {
                                    }
                                }
                            } else {
                                zArr4 = zArr10;
                            }
                            z3 = z11;
                            if (fArr6 != null) {
                            }
                            i13 = i113;
                            i114 = booleanValue ? i114 + 1 : i114 + 1;
                            boolean z122 = booleanValue;
                            int i1192 = i114;
                            i14 = i117 % i23;
                            boolean z132 = z3;
                            i15 = i117 / i23;
                            if (i14 != 0) {
                            }
                            i16 = i13;
                            Ads_z4 = true;
                            if (i14 > 0) {
                            }
                            if (i14 < i23 - 1) {
                            }
                            if (i15 > 0) {
                            }
                            if (i15 < i110 - 1) {
                            }
                        }
                        boolean[] zArr15 = zArr;
                        iArr2 = iArr37;
                        zArr2 = zArr15;
                        z2 = booleanValue;
                        zArr3 = zArr10;
                        if (z2) {
                            int size = arrayList2.size();
                            for (int i120 = 0; i120 < i112; i120++) {
                                iArr36[iArr38[i120]] = size;
                            }
                            arrayList2.add(Integer.valueOf(i112));
                            arrayList3.add(Boolean.valueOf(z11 || (fArr6 != null && i113 * 2 >= i112)));
                            arrayList4.add(Boolean.valueOf(i114 * 2 >= i112));
                            arrayList5.add(Integer.valueOf(i113));
                        } else if (!z10 && !z11 && i112 <= i109 * 0.02f && ((fArr6 == null || i113 * 2 < i112) && i114 * 2 < i112)) {
                            for (int i121 = 0; i121 < i112; i121++) {
                                zArr2[iArr38[i121]] = true;
                            }
                        }
                        i111 = i12 + 1;
                        int[] iArr39 = iArr2;
                        zArr = zArr2;
                        iArr37 = iArr39;
                        zArr10 = zArr3;
                        booleanValue = z2;
                    }
                }
                zArr3 = zArr10;
                i111 = i12 + 1;
                int[] iArr392 = iArr2;
                zArr = zArr2;
                iArr37 = iArr392;
                zArr10 = zArr3;
                booleanValue = z2;
            }
            boolean[] zArr16 = zArr;
            int[] iArr40 = iArr37;
            boolean[] zArr17 = zArr10;
            if (booleanValue) {
                if (fArr6 != null) {
                    vga4y9f vga4y9fVar = (vga4y9f) oq9Xze3p.udFZ2CUi(arrayList5).iterator();
                    if (vga4y9fVar.QVd7WzeM) {
                        next = vga4y9fVar.next();
                        if (vga4y9fVar.QVd7WzeM) {
                            Object obj = arrayList5.get(((Number) next).intValue());
                            obj.getClass();
                            int intValue = ((Number) obj).intValue();
                            while (true) {
                                Object next2 = vga4y9fVar.next();
                                i11 = i109;
                                Object obj2 = arrayList5.get(((Number) next2).intValue());
                                obj2.getClass();
                                int intValue2 = ((Number) obj2).intValue();
                                if (intValue < intValue2) {
                                    intValue = intValue2;
                                    next = next2;
                                }
                                if (!vga4y9fVar.QVd7WzeM) {
                                    break;
                                }
                                i109 = i11;
                            }
                        } else {
                            i11 = i109;
                        }
                    } else {
                        i11 = i109;
                        next = null;
                    }
                    Integer num = (Integer) next;
                    if (num != null && ((Number) arrayList5.get(num.intValue())).intValue() > 0) {
                        arrayList3.set(num.intValue(), Boolean.TRUE);
                    }
                } else {
                    i11 = i109;
                }
                Integer num2 = (Integer) BVWVeKmIb.DVehOvVpO(arrayList2);
                int intValue3 = num2 != null ? num2.intValue() : 0;
                int i122 = 0;
                while (i122 < i19) {
                    if (zArr16[i122]) {
                        int i123 = iArr36[i122];
                        if (!((Boolean) arrayList3.get(i123)).booleanValue()) {
                            if (fArr6 == null) {
                                Integer num3 = (Integer) arrayList2.get(i123);
                                if (num3 == null || num3.intValue() != intValue3) {
                                    arrayList = arrayList2;
                                    if (((Number) arrayList2.get(i123)).intValue() >= intValue3 * 0.15f) {
                                    }
                                }
                            } else {
                                arrayList = arrayList2;
                            }
                            Ads_z = false;
                            zArr16[i122] = Ads_z;
                            if (!Ads_z) {
                                i11++;
                            }
                        }
                        arrayList = arrayList2;
                        Ads_z = true;
                        zArr16[i122] = Ads_z;
                        if (!Ads_z) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    i122++;
                    arrayList2 = arrayList;
                }
                zArr = zArr16;
                iArr37 = iArr40;
                i22 = i110;
                i109 = i11;
            } else {
                zArr = zArr16;
                iArr37 = iArr40;
                i22 = i110;
            }
            it = it2;
            zArr10 = zArr17;
        }
        boolean[] zArr18 = zArr;
        float f20 = uJelvtPo.pCMOplmOO;
        float[] fArr14 = new float[i19];
        for (int i124 = 0; i124 < i19; i124++) {
            fArr14[i124] = zArr18[i124] ? 1.0f : 0.0f;
        }
        int[] iArr41 = xaeDjnlqw.ezDzCv6;
        int i125 = 0;
        int i126 = 0;
        int i127 = 0;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = 0.0f;
        float f25 = 0.0f;
        float f26 = 0.0f;
        while (i127 < i19) {
            int i128 = iArr41[i127];
            int i129 = i127;
            float f27 = ((i128 >> 16) & 255) / 255.0f;
            float f28 = ((i128 >> 8) & 255) / 255.0f;
            float f29 = (i128 & 255) / 255.0f;
            if (zArr18[i129]) {
                f24 += f27;
                f25 += f28;
                f26 += f29;
                i125++;
                UI_f7 = f21;
            } else {
                UI_f7 = f21 + f27;
                f22 += f28;
                f23 += f29;
                i126++;
            }
            i127 = i129 + 1;
            f21 = UI_f7;
        }
        float f30 = (i125 <= 0 || i126 <= 0) ? 0.0f : (f24 / i125) - (f21 / i126);
        float f31 = (i125 <= 0 || i126 <= 0) ? 0.0f : (f25 / i125) - (f22 / i126);
        float f32 = (i125 <= 0 || i126 <= 0) ? 0.0f : (f26 / i125) - (f23 / i126);
        float sqrt2 = (float) Math.sqrt((f32 * f32) + (f31 * f31) + (f30 * f30));
        if (sqrt2 < 0.04f) {
            eSWhE7 = new ESWhE7(0.299f, 0.587f, 0.114f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        } else {
            float f33 = f30 / sqrt2;
            float f34 = f31 / sqrt2;
            float f35 = f32 / sqrt2;
            float f36 = -3.4028235E38f;
            float f37 = Float.MAX_VALUE;
            int i130 = 0;
            for (int length2 = iArr41.length; i130 < length2; length2 = length2) {
                int i131 = iArr41[i130];
                int[] iArr42 = iArr41;
                float efpUr = x81uH1X.efpUr(f35, i131 & 255, (((i131 >> 8) & 255) * f34) + (((i131 >> 16) & 255) * f33), 255.0f);
                f37 = Math.min(f37, efpUr);
                f36 = Math.max(f36, efpUr);
                i130++;
                iArr41 = iArr42;
            }
            float f38 = f36 - f37;
            if (f38 < 1.0E-4f) {
                f5 = f37;
                f6 = 1.0E-4f;
            } else {
                f5 = f37;
                f6 = f38;
            }
            eSWhE7 = new ESWhE7(f33, f34, f35, f5, f6);
        }
        if (f20 <= TimelineKeyframeEngine.ezDzCv6) {
            float[] whjgU4 = whjgU(1, fArr14);
            ul9uLJUM = new PoseTrack_BwRocq(whjgU4, eSWhE7, new float[i19], Arrays.copyOf(whjgU4, whjgU4.length));
        } else {
            ul9uLJUM = ul9uLJUM(xaeDjnlqw, fArr14, f20, eSWhE7);
        }
        HxsXtpw4 hxsXtpw43 = new HxsXtpw4();
        int i132 = xaeDjnlqw.f6rOkeW * xaeDjnlqw.whjgU;
        for (int i133 = 0; i133 < i132; i133 += 2) {
            hxsXtpw43.f6rOkeW(1.0f, iArr5[i133], zArr18[i133]);
        }
        if (hxsXtpw42 != null) {
            HxsXtpw4 hxsXtpw44 = new HxsXtpw4();
            for (int i134 = 0; i134 < 4096; i134++) {
                hxsXtpw44.ezDzCv6[i134] = (hxsXtpw43.ezDzCv6[i134] * 0.39999998f) + (hxsXtpw42.ezDzCv6[i134] * 0.6f);
                hxsXtpw44.ul9uLJUM[i134] = (hxsXtpw43.ul9uLJUM[i134] * 0.39999998f) + (hxsXtpw42.ul9uLJUM[i134] * 0.6f);
            }
            hxsXtpw44.f6rOkeW = (hxsXtpw43.f6rOkeW * 0.39999998f) + (hxsXtpw42.f6rOkeW * 0.6f);
            hxsXtpw44.whjgU = (hxsXtpw43.whjgU * 0.39999998f) + (hxsXtpw42.whjgU * 0.6f);
            hxsXtpw43 = hxsXtpw44;
        }
        return new GLRender_lv1((float[]) ul9uLJUM.ADIKda, zArr18, hxsXtpw43, ul9uLJUM);
    }

    public final void ezDzCv6(float[] fArr) {
        int i;
        int i2;
        int i3 = 0;
        while (true) {
            i = this.f6rOkeW;
            i2 = this.whjgU;
            if (i3 >= i2) {
                break;
            }
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = (i3 * i) + i4;
                float f = fArr[i5];
                if (i4 > 0) {
                    f = Math.min(f, fArr[i5 - 1] + 1.0f);
                }
                if (i3 > 0) {
                    int i6 = i5 - i;
                    f = Math.min(f, fArr[i6] + 1.0f);
                    if (i4 > 0) {
                        f = Math.min(f, fArr[i6 - 1] + 1.4142f);
                    }
                    if (i4 < i - 1) {
                        f = Math.min(f, fArr[i6 + 1] + 1.4142f);
                    }
                }
                fArr[i5] = f;
            }
            i3++;
        }
        int i7 = i2 - 1;
        for (int Ads_i8 = i7; -1 < Ads_i8; Ads_i8--) {
            int UI_i9 = i - 1;
            for (int i10 = UI_i9; -1 < i10; i10--) {
                int i11 = (Ads_i8 * i) + i10;
                float f2 = fArr[i11];
                if (i10 < UI_i9) {
                    f2 = Math.min(f2, fArr[i11 + 1] + 1.0f);
                }
                if (Ads_i8 < i7) {
                    int i12 = i11 + i;
                    f2 = Math.min(f2, fArr[i12] + 1.0f);
                    if (i10 < UI_i9) {
                        f2 = Math.min(f2, fArr[i12 + 1] + 1.4142f);
                    }
                    if (i10 > 0) {
                        f2 = Math.min(f2, fArr[i12 - 1] + 1.4142f);
                    }
                }
                fArr[i11] = f2;
            }
        }
    }

    public final void f6rOkeW(boolean[] zArr, float[] fArr) {
        int i = 0;
        while (true) {
            int i2 = this.whjgU;
            if (i >= i2) {
                ezDzCv6(fArr);
                return;
            }
            int i3 = 0;
            while (true) {
                int i4 = this.f6rOkeW;
                if (i3 < i4) {
                    int i5 = (i * i4) + i3;
                    boolean Ads_z = zArr[i5];
                    fArr[i5] = ((i3 <= 0 || zArr[i5 + (-1)] == Ads_z) && (i3 >= i4 + (-1) || zArr[i5 + 1] == Ads_z) && ((i <= 0 || zArr[i5 - i4] == Ads_z) && (i >= i2 + (-1) || zArr[i4 + i5] == Ads_z))) ? 1.0E9f : TimelineKeyframeEngine.ezDzCv6;
                    i3++;
                }
            }
            i++;
        }
    }

    public final PoseTrack_BwRocq ul9uLJUM(XaeDjnlqw xaeDjnlqw, float[] fArr, float f, ESWhE7 eSWhE7) {
        int j8bBm6Bc = (int) (((EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 100.0f) / 100.0f) * 4.0f) + 1.0f);
        int i = this.ezDzCv6;
        float[] fArr2 = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr2[i2] = eSWhE7.f6rOkeW(xaeDjnlqw.ezDzCv6[i2]);
        }
        float[] whjgU = whjgU(j8bBm6Bc, fArr2);
        float[] whjgU2 = whjgU(j8bBm6Bc, fArr);
        float[] fArr3 = new float[i];
        for (int i3 = 0; i3 < i; i3++) {
            fArr3[i3] = fArr2[i3] * fArr[i3];
        }
        float[] whjgU3 = whjgU(j8bBm6Bc, fArr3);
        float[] fArr4 = new float[i];
        for (int i4 = 0; i4 < i; i4++) {
            float f2 = fArr2[i4];
            fArr4[i4] = f2 * f2;
        }
        float[] whjgU4 = whjgU(j8bBm6Bc, fArr4);
        float[] fArr5 = new float[i];
        float[] fArr6 = new float[i];
        for (int i5 = 0; i5 < i; i5++) {
            float f3 = whjgU3[i5];
            float f4 = whjgU[i5];
            float f5 = (f3 - (whjgU2[i5] * f4)) / ((whjgU4[i5] - (f4 * f4)) + 0.004f);
            fArr5[i5] = f5;
            fArr6[i5] = whjgU2[i5] - (f5 * whjgU[i5]);
        }
        float[] whjgU5 = whjgU(j8bBm6Bc, fArr5);
        float[] whjgU6 = whjgU(j8bBm6Bc, fArr6);
        float[] fArr7 = new float[i];
        for (int i6 = 0; i6 < i; i6++) {
            fArr7[i6] = EffectDef_p54LN8d.j8bBm6Bc((whjgU5[i6] * fArr2[i6]) + whjgU6[i6], TimelineKeyframeEngine.ezDzCv6, 1.0f);
        }
        return new PoseTrack_BwRocq(fArr7, eSWhE7, whjgU5, whjgU6);
    }

    public final float[] whjgU(int i, float[] fArr) {
        int i2;
        int i3;
        fArr.getClass();
        int i4 = this.ezDzCv6;
        float[] fArr2 = new float[i4];
        float[] fArr3 = new float[i4];
        float f = 1.0f / ((i * 2) + 1);
        int i5 = 0;
        while (true) {
            float f2 = TimelineKeyframeEngine.ezDzCv6;
            i2 = this.f6rOkeW;
            i3 = this.whjgU;
            if (i5 >= i3) {
                break;
            }
            int i6 = i5 * i2;
            int i7 = -i;
            if (i7 <= i) {
                while (true) {
                    f2 += fArr[EffectDef_p54LN8d.Nz1TwXGk(i7, 0, i2 - 1) + i6];
                    if (i7 == i) {
                        break;
                    }
                    i7++;
                }
            }
            for (int Ads_i8 = 0; Ads_i8 < i2; Ads_i8++) {
                fArr2[i6 + Ads_i8] = f2 * f;
                int UI_i9 = Ads_i8 + i + 1;
                int i10 = i2 - 1;
                if (UI_i9 > i10) {
                    UI_i9 = i10;
                }
                float f3 = fArr[UI_i9 + i6];
                int i11 = Ads_i8 - i;
                if (i11 < 0) {
                    i11 = 0;
                }
                f2 += f3 - fArr[i11 + i6];
            }
            i5++;
        }
        for (int i12 = 0; i12 < i2; i12++) {
            int i13 = -i;
            float f4 = 0.0f;
            if (i13 <= i) {
                while (true) {
                    f4 += fArr2[(EffectDef_p54LN8d.Nz1TwXGk(i13, 0, i3 - 1) * i2) + i12];
                    if (i13 == i) {
                        break;
                    }
                    i13++;
                }
            }
            for (int i14 = 0; i14 < i3; i14++) {
                fArr3[(i14 * i2) + i12] = f4 * f;
                int i15 = i14 + i + 1;
                int i16 = i3 - 1;
                if (i15 > i16) {
                    i15 = i16;
                }
                float f5 = fArr2[(i15 * i2) + i12];
                int i17 = i14 - i;
                if (i17 < 0) {
                    i17 = 0;
                }
                f4 += f5 - fArr2[(i17 * i2) + i12];
            }
        }
        return fArr3;
    }
}
