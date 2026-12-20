package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class G6YF8r implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ G6YF8r(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x039b  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        OeH2scV0n oeH2scV0n;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        boolean Ads_z;
        double d;
        int i;
        double[] dArr;
        double d2;
        char c;
        Integer num;
        double[][] dArr2;
        Integer num2;
        double[][] dArr3;
        double d3;
        double[] dArr4;
        double[] dArr5;
        double[][] dArr6;
        double d4;
        double d5;
        boolean z2;
        double[] dArr7;
        boolean z3;
        double d6;
        double d7;
        double d8;
        double Ads_d9;
        double Graphics_d10;
        double max;
        int i2;
        int i3;
        int i4;
        int i5;
        double UI_d11;
        double d12;
        double d13;
        double d14;
        double[] dArr8;
        double d15;
        double d16;
        double d17;
        int i6;
        double d18;
        int i7 = this.ADIKda;
        int Ads_i8 = 0;
        Object obj = this.AAWjF6fH;
        switch (i7) {
            case 0:
                jQluvKfRB jqluvkfrb = (jQluvKfRB) obj;
                if (!((Boolean) jqluvkfrb.LyrUgTu.getValue()).booleanValue() && (oeH2scV0n = jqluvkfrb.whjgU) != null) {
                    oeH2scV0n.f6rOkeW();
                }
                return RHta768t.f6rOkeW;
            case 1:
                PoseTrack_fPHcPXCO fphcpxco = ((xwLV3Abo9) obj).whjgU;
                if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                    fphcpxco.resumeWith(lrIgohtC.ADIKda);
                }
                return Boolean.TRUE;
            case 2:
                PoseTrack_wEPXO wepxo = (PoseTrack_wEPXO) obj;
                do {
                    synchronized (wepxo.HFMOOd6dn) {
                        try {
                            if (!wepxo.ezDzCv6) {
                                wepxo.ezDzCv6 = true;
                                try {
                                    vu2EyTO vu2eyto = wepxo.UgSSdblux;
                                    Object[] objArr = vu2eyto.ADIKda;
                                    int UI_i9 = vu2eyto.QVd7WzeM;
                                    for (int i10 = 0; i10 < UI_i9; i10++) {
                                        rKDzJOU rkdzjou = (rKDzJOU) objArr[i10];
                                        Kbp5XgXS7 kbp5XgXS7 = rkdzjou.HFMOOd6dn;
                                        dLG4I dlg4i = rkdzjou.f6rOkeW;
                                        Object[] objArr2 = kbp5XgXS7.whjgU;
                                        long[] jArr = kbp5XgXS7.f6rOkeW;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i11 = 0;
                                            while (true) {
                                                long j = jArr[i11];
                                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                                                    long j2 = j;
                                                    for (int i13 = 0; i13 < i12; i13++) {
                                                        if ((j2 & 255) < 128) {
                                                            dlg4i.invoke(objArr2[(i11 << 3) + i13]);
                                                        }
                                                        j2 >>= 8;
                                                    }
                                                    if (i12 != 8) {
                                                    }
                                                }
                                                if (i11 != length) {
                                                    i11++;
                                                }
                                            }
                                        }
                                        kbp5XgXS7.whjgU();
                                    }
                                    wepxo.ezDzCv6 = false;
                                } catch (Throwable th) {
                                    wepxo.ezDzCv6 = false;
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } while (wepxo.whjgU());
                return RHta768t.f6rOkeW;
            case 3:
                return Long.valueOf(((GLRender_co48WC) obj).UgSSdblux.l844Z());
            case 4:
                CfLoI5QLQ cfLoI5QLQ = (CfLoI5QLQ) obj;
                cfLoI5QLQ.jFnKp = null;
                PoseTrack_uoUWWh.QVd7WzeM(cfLoI5QLQ);
                EffectDef_q6Jrxn.kYyJL6z(cfLoI5QLQ);
                EffectDef_ZbzY8.O6GpiiET(cfLoI5QLQ);
                return Boolean.TRUE;
            case 5:
                PendingIntent actionIntent = ((RemoteAction) obj).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                        actionIntent.send(pendingIntentBackgroundActivityStartMode.toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        Objects.toString(actionIntent);
                        e.toString();
                    }
                } else {
                    actionIntent.send();
                }
                return RHta768t.f6rOkeW;
            case 6:
                JdR6a jdR6a = (JdR6a) obj;
                return jdR6a.v1apS ? PoseTrack_qaKvrPKX.UgSSdblux(jdR6a) : x1eZIHhAu.whjgU;
            case 7:
                return new Lk9JHt1hY(((ulLZ5hwB) obj).ezDzCv6());
            case 8:
                dIu78hX diu78hx = (dIu78hX) obj;
                diu78hx.lfEweIeJ = null;
                PoseTrack_uoUWWh.QVd7WzeM(diu78hx);
                EffectDef_q6Jrxn.kYyJL6z(diu78hx);
                EffectDef_ZbzY8.O6GpiiET(diu78hx);
                return Boolean.TRUE;
            case 9:
                ((mI6SK) obj).EdgpIq.invoke(Boolean.valueOf(!r0.UhKhm3qDn));
                return RHta768t.f6rOkeW;
            case 10:
                return (S0HUl) obj;
            case 11:
                return (mRYsLmT) obj;
            case 12:
                ((DiUbf) obj).ADIKda.setValue(Boolean.valueOf(!((Boolean) r0.ADIKda.getValue()).booleanValue()));
                return RHta768t.f6rOkeW;
            default:
                nyPG7 nypg7 = (nyPG7) obj;
                iJZPcrYwG ijzpcrywg = nypg7.ezDzCv6;
                LQRhjGo lQRhjGo = nypg7.pCMOplmOO;
                dXgw8gEq dxgw8geq = nypg7.f6rOkeW;
                long[] jArr2 = dxgw8geq.ezDzCv6;
                float[] fArr = dxgw8geq.HFMOOd6dn;
                float[] fArr2 = dxgw8geq.l844Z;
                int i14 = dxgw8geq.whjgU;
                float[] fArr3 = dxgw8geq.ul9uLJUM;
                int i15 = dxgw8geq.f6rOkeW;
                float[] fArr4 = dxgw8geq.UgSSdblux;
                int length2 = jArr2.length;
                if (length2 == 0) {
                    return new ezUq655(i15, i14, new long[0], new float[0], 1.0f, false, 1.0f);
                }
                long j3 = jArr2[0];
                double[] dArr9 = new double[length2];
                int i16 = 0;
                while (Ads_i8 < length2) {
                    double[] dArr10 = dArr9;
                    dArr10[Ads_i8] = (jArr2[Ads_i8] - j3) / 1000000.0d;
                    Ads_i8++;
                    dArr9 = dArr10;
                }
                double[] dArr11 = dArr9;
                boolean Ads_z4 = nypg7.l844Z == bCU4c2.SIMILARITY;
                if (Ads_z4 || lQRhjGo == null) {
                    Ads_z = Ads_z4;
                    d = 0.5d;
                    i = 1;
                    dArr = null;
                } else {
                    d = 0.5d;
                    long j4 = lQRhjGo.f6rOkeW;
                    i = 1;
                    int length3 = jArr2.length;
                    Ads_z = Ads_z4;
                    int i17 = 0;
                    for (int i18 = 0; i18 < length3; i18++) {
                        if (Math.abs(jArr2[i18] - j4) < Math.abs(jArr2[i17] - j4)) {
                            i17 = i18;
                        }
                    }
                    double d19 = ((lQRhjGo.whjgU - 0.5d) * i15) - fArr3[i17];
                    double d20 = ((lQRhjGo.ezDzCv6 - 0.5d) * i14) - fArr2[i17];
                    double exp = Math.exp(-fArr[i17]);
                    double cos = Math.cos(-fArr4[i17]);
                    double sin = Math.sin(-fArr4[i17]);
                    dArr = new double[]{lwH0w.f6rOkeW(sin, d20, cos * d19, exp), ((cos * d20) + (sin * d19)) * exp};
                }
                double[] dArr12 = new double[length2];
                for (int i19 = 0; i19 < length2; i19++) {
                    dArr12[i19] = fArr3[i19] + (dArr != null ? PoseTrack_Ws70Ncn.O6GpiiET(dxgw8geq, i19, dArr)[0] : 0.0d);
                }
                double[] dArr13 = new double[length2];
                for (int i20 = 0; i20 < length2; i20++) {
                    dArr13[i20] = fArr2[i20] + (dArr != null ? PoseTrack_Ws70Ncn.O6GpiiET(dxgw8geq, i20, dArr)[i] : 0.0d);
                }
                double[] dArr14 = new double[length2];
                for (int DataModel_i21 = 0; DataModel_i21 < length2; DataModel_i21++) {
                    dArr14[DataModel_i21] = Ads_z ? fArr4[DataModel_i21] : 0.0d;
                }
                double[] dArr15 = new double[length2];
                int i22 = 0;
                while (i22 < length2) {
                    if (Ads_z) {
                        i6 = i22;
                        d18 = fArr[i22];
                    } else {
                        i6 = i22;
                        d18 = 0.0d;
                    }
                    dArr15[i6] = d18;
                    i22 = i6 + 1;
                }
                double[][] dArr16 = {dArr12, dArr13, dArr14, dArr15};
                double j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(nypg7.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                double d21 = j8bBm6Bc * j8bBm6Bc * 2.0d;
                int i23 = q6A2gdUd.f6rOkeW[ijzpcrywg.ordinal()];
                if (i23 == i) {
                    d2 = d21;
                    c = 3;
                    if (lQRhjGo != null) {
                        long j5 = lQRhjGo.f6rOkeW;
                        int length4 = jArr2.length;
                        int i24 = 0;
                        for (int i25 = 0; i25 < length4; i25++) {
                            if (Math.abs(jArr2[i25] - j5) < Math.abs(jArr2[i24] - j5)) {
                                i24 = i25;
                            }
                        }
                        num = Integer.valueOf(i24);
                    } else {
                        num = null;
                    }
                    dArr2 = new double[4][];
                    int i26 = 0;
                    for (int i27 = 4; i26 < i27; i27 = 4) {
                        double[] dArr17 = new double[length2];
                        if (num != null) {
                            d3 = dArr16[i26][num.intValue()];
                            num2 = num;
                            dArr3 = dArr2;
                        } else {
                            double[] dArr18 = dArr16[i26];
                            int length5 = dArr18.length;
                            double UI_d22 = Double.POSITIVE_INFINITY;
                            num2 = num;
                            double d23 = Double.NEGATIVE_INFINITY;
                            int i28 = 0;
                            while (i28 < length5) {
                                double[][] dArr19 = dArr2;
                                int i29 = i28;
                                double d24 = dArr18[i29];
                                UI_d22 = Math.min(UI_d22, d24);
                                d23 = Math.max(d23, d24);
                                i28 = i29 + 1;
                                dArr2 = dArr19;
                            }
                            dArr3 = dArr2;
                            d3 = (UI_d22 + d23) / 2.0d;
                        }
                        Arrays.fill(dArr17, 0, length2, d3);
                        dArr3[i26] = dArr17;
                        i26++;
                        num = num2;
                        dArr2 = dArr3;
                    }
                } else {
                    if (i23 != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    if (d21 < 0.001d || length2 < 3) {
                        d2 = d21;
                        c = 3;
                        dArr2 = new double[4][];
                        int i30 = 0;
                        for (int i31 = 4; i30 < i31; i31 = 4) {
                            double[] dArr20 = dArr16[i30];
                            dArr2[i30] = Arrays.copyOf(dArr20, dArr20.length);
                            i30++;
                        }
                    } else {
                        double d25 = 3.0d * d21;
                        double d26 = 1.0d / ((d21 * 2.0d) * d21);
                        dArr2 = new double[4][];
                        c = 3;
                        for (int i32 = 0; i32 < 4; i32++) {
                            dArr2[i32] = new double[length2];
                        }
                        double[] dArr21 = new double[4];
                        double[] dArr22 = new double[4];
                        int i33 = 0;
                        int i34 = 0;
                        int i35 = 0;
                        while (i34 < length2) {
                            int i36 = i35;
                            while (dArr11[i34] - dArr11[i36] > d25) {
                                i36++;
                            }
                            if (i33 < i34) {
                                i33 = i34;
                            }
                            while (true) {
                                d14 = d26;
                                int i37 = i33 + 1;
                                if (i37 < length2 && dArr11[i37] - dArr11[i34] <= d25) {
                                    i33 = i37;
                                    d26 = d14;
                                }
                            }
                            double d27 = d21;
                            int i38 = i16;
                            Arrays.fill(dArr21, i38, 4, 0.0d);
                            Arrays.fill(dArr22, i38, 4, 0.0d);
                            if (i36 <= i33) {
                                int i39 = i36;
                                double d28 = 0.0d;
                                d16 = 0.0d;
                                double d29 = 0.0d;
                                while (true) {
                                    dArr8 = dArr21;
                                    double d30 = dArr11[i39] - dArr11[i34];
                                    double d31 = d28;
                                    double exp2 = Math.exp((-d30) * d30 * d14);
                                    d29 += exp2;
                                    double d32 = exp2 * d30;
                                    double d33 = d31 + d32;
                                    d16 = (d30 * d32) + d16;
                                    for (int i40 = 0; i40 < 4; i40++) {
                                        double d34 = dArr16[i40][i39];
                                        dArr8[i40] = (exp2 * d34) + dArr8[i40];
                                        dArr22[i40] = (d34 * d32) + dArr22[i40];
                                    }
                                    if (i39 != i33) {
                                        i39++;
                                        dArr21 = dArr8;
                                        d28 = d33;
                                    } else {
                                        d15 = d29;
                                        d17 = d33;
                                    }
                                }
                            } else {
                                dArr8 = dArr21;
                                d15 = 0.0d;
                                d16 = 0.0d;
                                d17 = 0.0d;
                            }
                            double d35 = (d15 * d16) - (d17 * d17);
                            boolean z5 = d35 > (1.0E-9d * d15) * d16;
                            for (int i41 = 0; i41 < 4; i41++) {
                                dArr2[i41][i34] = z5 ? H6OWkXZ5h.whjgU(d17, dArr22[i41], d16 * dArr8[i41], d35) : dArr8[i41] / d15;
                            }
                            i34++;
                            dArr21 = dArr8;
                            d26 = d14;
                            d21 = d27;
                            i16 = 0;
                            i35 = i36;
                        }
                        d2 = d21;
                    }
                }
                double d36 = i15 / 2.0d;
                double d37 = i14 / 2.0d;
                double[] dArr23 = new double[4];
                double[] dArr24 = new double[length2];
                for (int i42 = 0; i42 < length2; i42++) {
                    dArr24[i42] = 1.0d;
                }
                if (nypg7.UgSSdblux == qcxform.CROP) {
                    double j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(nypg7.HFMOOd6dn, 1.0f, 2.0f);
                    double d38 = 1.0d;
                    int i43 = 0;
                    boolean z6 = false;
                    while (i43 < length2) {
                        int i44 = i43;
                        double[] dArr25 = dArr23;
                        double[][] dArr26 = dArr2;
                        PoseTrack_Ws70Ncn.ADIKda(dArr16, dArr26, i44, 1.0d, dArr25);
                        double[] dArr27 = dArr24;
                        boolean z7 = z6;
                        double[] dArr28 = dArr25;
                        double LjzdkTaiR = PoseTrack_Ws70Ncn.LjzdkTaiR(d36, d37, dArr28);
                        d38 = Math.max(d38, LjzdkTaiR);
                        if (LjzdkTaiR > j8bBm6Bc2) {
                            double d39 = 1.0d;
                            double d40 = 0.0d;
                            int i45 = 0;
                            while (true) {
                                double[] dArr29 = dArr28;
                                if (i45 < 18) {
                                    double d41 = (d40 + d39) / 2.0d;
                                    PoseTrack_Ws70Ncn.ADIKda(dArr16, dArr26, i44, d41, dArr29);
                                    dArr28 = dArr29;
                                    if (PoseTrack_Ws70Ncn.LjzdkTaiR(d36, d37, dArr28) <= j8bBm6Bc2) {
                                        d40 = d41;
                                    } else {
                                        d39 = d41;
                                    }
                                    i45++;
                                } else {
                                    dArr28 = dArr29;
                                    dArr27[i44] = d40;
                                    z6 = true;
                                }
                            }
                        } else {
                            z6 = z7;
                        }
                        dArr23 = dArr28;
                        i43 = i44 + 1;
                        dArr24 = dArr27;
                        dArr2 = dArr26;
                    }
                    double[] dArr30 = dArr23;
                    double[] dArr31 = dArr24;
                    dArr6 = dArr2;
                    boolean z8 = z6;
                    if (z8) {
                        if (length2 > 1) {
                            int i46 = length2 - 1;
                            double d42 = dArr11[i46];
                            d8 = 0.0d;
                            if (d42 > 0.0d) {
                                Ads_d9 = i46 / d42;
                                dArr7 = dArr30;
                                if (ijzpcrywg != iJZPcrYwG.NO_MOTION) {
                                    max = d;
                                    Graphics_d10 = Ads_d9;
                                } else {
                                    Graphics_d10 = Ads_d9;
                                    max = Math.max(d2, 0.1d);
                                }
                                int max2 = Math.max(1, (int) Math.ceil(max * 2.0d * Graphics_d10));
                                double[] dArr32 = new double[length2];
                                i2 = 0;
                                while (i2 < length2) {
                                    double[] dArr33 = dArr32;
                                    int max3 = Math.max(0, i2 - max2);
                                    double[] dArr34 = dArr31;
                                    int min = Math.min(length2 - 1, i2 + max2);
                                    boolean z9 = z8;
                                    double d43 = j8bBm6Bc2;
                                    double d44 = d38;
                                    double d45 = 1.0d;
                                    if (max3 <= min) {
                                        while (true) {
                                            d45 = Math.min(d45, dArr34[max3]);
                                            if (max3 != min) {
                                                max3++;
                                            }
                                        }
                                    }
                                    dArr33[i2] = d45;
                                    i2++;
                                    z8 = z9;
                                    dArr32 = dArr33;
                                    j8bBm6Bc2 = d43;
                                    d38 = d44;
                                    dArr31 = dArr34;
                                }
                                double[] dArr35 = dArr32;
                                dArr5 = dArr31;
                                z3 = z8;
                                d6 = j8bBm6Bc2;
                                d7 = d38;
                                double d46 = max2 / 2.0d;
                                double d47 = 1.0d / ((d46 * 2.0d) * d46);
                                i3 = 0;
                                while (i3 < length2) {
                                    int max4 = Math.max(0, i3 - max2);
                                    int min2 = Math.min(length2 - 1, i3 + max2);
                                    if (max4 <= min2) {
                                        d12 = d8;
                                        d13 = d12;
                                        while (true) {
                                            i4 = max2;
                                            i5 = i3;
                                            double d48 = max4 - i3;
                                            UI_d11 = d47;
                                            double exp3 = Math.exp((-d48) * d48 * UI_d11);
                                            d12 += exp3;
                                            d13 = (exp3 * dArr35[max4]) + d13;
                                            if (max4 != min2) {
                                                max4++;
                                                max2 = i4;
                                                i3 = i5;
                                                d47 = UI_d11;
                                            }
                                        }
                                    } else {
                                        i4 = max2;
                                        i5 = i3;
                                        UI_d11 = d47;
                                        d12 = d8;
                                        d13 = d12;
                                    }
                                    dArr5[i5] = Math.min(dArr5[i5], d13 / d12);
                                    i3 = i5 + 1;
                                    max2 = i4;
                                    d47 = UI_d11;
                                }
                            }
                        } else {
                            d8 = 0.0d;
                        }
                        Ads_d9 = 30.0d;
                        dArr7 = dArr30;
                        if (ijzpcrywg != iJZPcrYwG.NO_MOTION) {
                        }
                        int max22 = Math.max(1, (int) Math.ceil(max * 2.0d * Graphics_d10));
                        double[] dArr322 = new double[length2];
                        i2 = 0;
                        while (i2 < length2) {
                        }
                        double[] dArr352 = dArr322;
                        dArr5 = dArr31;
                        z3 = z8;
                        d6 = j8bBm6Bc2;
                        d7 = d38;
                        double d462 = max22 / 2.0d;
                        double d472 = 1.0d / ((d462 * 2.0d) * d462);
                        i3 = 0;
                        while (i3 < length2) {
                        }
                    } else {
                        dArr7 = dArr30;
                        dArr5 = dArr31;
                        z3 = z8;
                        d6 = j8bBm6Bc2;
                        d7 = d38;
                    }
                    d5 = 1.0d;
                    int i47 = 0;
                    while (i47 < length2) {
                        int i48 = i47;
                        PoseTrack_Ws70Ncn.ADIKda(dArr16, dArr6, i48, dArr5[i47], dArr7);
                        d5 = Math.max(d5, PoseTrack_Ws70Ncn.LjzdkTaiR(d36, d37, dArr7));
                        i47 = i48 + 1;
                    }
                    dArr4 = dArr7;
                    z2 = z3;
                    if (Math.abs(d5) > Double.MAX_VALUE) {
                        d5 = d6;
                    }
                    d4 = d7;
                } else {
                    dArr4 = dArr23;
                    dArr5 = dArr24;
                    dArr6 = dArr2;
                    d4 = 1.0d;
                    d5 = 1.0d;
                    z2 = false;
                }
                float[] fArr5 = new float[length2 * 4];
                int i49 = 0;
                while (i49 < length2) {
                    double[] dArr36 = dArr4;
                    int i50 = i49;
                    PoseTrack_Ws70Ncn.ADIKda(dArr16, dArr6, i50, dArr5[i49], dArr36);
                    double d49 = dArr36[0];
                    double UI_d50 = dArr36[1];
                    double d51 = dArr36[2];
                    double MediaCodec_d52 = dArr36[c];
                    double d53 = (UI_d50 * UI_d50) + (d49 * d49);
                    double d54 = d49 / d53;
                    double d55 = (-UI_d50) / d53;
                    int DataModel_i51 = i50 * 4;
                    float[] fArr6 = fArr5;
                    fArr6[DataModel_i51] = (float) (d54 / d5);
                    fArr6[DataModel_i51 + 1] = (float) (d55 / d5);
                    fArr6[DataModel_i51 + 2] = (float) (-((d51 * d54) - (MediaCodec_d52 * d55)));
                    fArr6[DataModel_i51 + 3] = (float) (-((MediaCodec_d52 * d54) + (d51 * d55)));
                    i49 = i50 + 1;
                    dArr4 = dArr36;
                    fArr5 = fArr6;
                }
                return new ezUq655(dxgw8geq.f6rOkeW, dxgw8geq.whjgU, dxgw8geq.ezDzCv6, fArr5, (float) d5, z2, (float) d4);
        }
    }
}
