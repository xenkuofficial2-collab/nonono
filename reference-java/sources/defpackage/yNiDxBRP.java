package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class yNiDxBRP extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public float ETXmI;
    public final /* synthetic */ bcOBOeMNL JDp16;
    public int K9OlLG;
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public int LyrUgTu;
    public final /* synthetic */ float O6GpiiET;
    public DataModel_EyVXRY QVd7WzeM;
    public /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL YjE2wtb2;
    public final /* synthetic */ bcOBOeMNL efpUr;
    public final /* synthetic */ bcOBOeMNL kYyJL6z;
    public final /* synthetic */ bcOBOeMNL nccOKIk2y;
    public final /* synthetic */ float qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rDKpR1;
    public final /* synthetic */ float rGxYDgGQl;
    public final /* synthetic */ float rj2oTU;
    public final /* synthetic */ bcOBOeMNL u7AVZt5;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public final /* synthetic */ bcOBOeMNL wDcZsq;
    public final /* synthetic */ bcOBOeMNL wG8XtF;
    public int wZgCypW;
    public boolean yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public yNiDxBRP(float f, float f2, float f3, float f4, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, bcOBOeMNL bcoboemnl11, Skjdi skjdi) {
        super(2, skjdi);
        this.qLct9R1Ik = f;
        this.rj2oTU = f2;
        this.rGxYDgGQl = f3;
        this.O6GpiiET = f4;
        this.v1apS = bcoboemnl;
        this.LjzdkTaiR = bcoboemnl2;
        this.kYyJL6z = bcoboemnl3;
        this.u7AVZt5 = bcoboemnl4;
        this.nccOKIk2y = bcoboemnl5;
        this.efpUr = bcoboemnl6;
        this.wG8XtF = bcoboemnl7;
        this.YjE2wtb2 = bcoboemnl8;
        this.wDcZsq = bcoboemnl9;
        this.JDp16 = bcoboemnl10;
        this.rDKpR1 = bcoboemnl11;
    }

    public static final long ETXmI(float f, IGCTEN igcten, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, long j) {
        float floatValue = ((Number) bcoboemnl.getValue()).floatValue() * f;
        float intBitsToFloat = ((Float.intBitsToFloat((int) (j >> 32)) - (((int) (igcten.LyrUgTu.lfEweIeJ >> 32)) / 2.0f)) - Float.intBitsToFloat((int) (((GXIrryl0) bcoboemnl2.getValue()).f6rOkeW >> 32))) / floatValue;
        float intBitsToFloat2 = ((Float.intBitsToFloat((int) (j & 4294967295L)) - (((int) (igcten.LyrUgTu.lfEweIeJ & 4294967295L)) / 2.0f)) - Float.intBitsToFloat((int) (((GXIrryl0) bcoboemnl2.getValue()).f6rOkeW & 4294967295L))) / floatValue;
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(float f, float f2, float f3, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, IGCTEN igcten, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, long j) {
        char c;
        JHD6Z5iL jHD6Z5iL;
        double[] dArr;
        double d;
        HfMmKyQb hfMmKyQb;
        DataModel_yluye yluyeVar;
        int[] iArr;
        double[] dArr2;
        char c2;
        double[] dArr3;
        int i;
        double[] dArr4;
        rb3uIK f6rOkeW;
        U1246QOy6 u1246QOy6 = (U1246QOy6) bcoboemnl.getValue();
        MDcxrTNI mDcxrTNI = (MDcxrTNI) bcoboemnl2.getValue();
        ixiNe ixine = (ixiNe) bcoboemnl3.getValue();
        long ETXmI = ETXmI(f3, igcten, bcoboemnl4, bcoboemnl5, j);
        float floatValue = f2 / (((Number) bcoboemnl4.getValue()).floatValue() * f3);
        int[] iArr2 = mDcxrTNI.f6rOkeW;
        yLL1s tbvUv = vgE25n5N.tbvUv(iArr2);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(tbvUv, 10));
        Iterator it = tbvUv.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            c = ' ';
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            arrayList.add(new DataModel_yluye(Integer.valueOf(vga4y9fVar.nextInt()), Float.valueOf((float) Math.hypot(mDcxrTNI.whjgU[r11] - Float.intBitsToFloat((int) (ETXmI >> 32)), mDcxrTNI.ezDzCv6[r11] - Float.intBitsToFloat((int) (ETXmI & 4294967295L))))));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((Number) ((DataModel_yluye) obj).AAWjF6fH).floatValue() <= floatValue) {
                arrayList2.add(obj);
            }
        }
        List tDwmhV29 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(arrayList2, new sYPHYbc(24)), 8);
        if (tDwmhV29.size() >= 3) {
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(tDwmhV29, 10));
            Iterator it2 = tDwmhV29.iterator();
            while (it2.hasNext()) {
                IT7vTij4 iT7vTij4 = (IT7vTij4) u1246QOy6.ezDzCv6.get(iArr2[((Number) ((DataModel_yluye) it2.next()).ADIKda).intValue()]);
                arrayList3.add(new double[]{iT7vTij4.f6rOkeW, iT7vTij4.whjgU, iT7vTij4.ezDzCv6});
                c = c;
                it2 = it2;
                ETXmI = ETXmI;
            }
            long j2 = ETXmI;
            char c3 = c;
            int i3 = 0;
            ixine.getClass();
            double[] dArr5 = {ixine.f6rOkeW, ixine.whjgU, ixine.ezDzCv6 - ((f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))))};
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(tDwmhV29, 10));
            Iterator it3 = tDwmhV29.iterator();
            while (it3.hasNext()) {
                arrayList4.add(Double.valueOf(mDcxrTNI.ul9uLJUM[((Number) ((DataModel_yluye) it3.next()).ADIKda).intValue()]));
            }
            double doubleValue = ((Number) BVWVeKmIb.kpJ6UDC(arrayList4).get(tDwmhV29.size() / 2)).doubleValue() * 0.04d;
            if (arrayList3.size() < 3) {
                dArr = dArr5;
                yluyeVar = null;
                d = 0.0d;
            } else {
                int size2 = arrayList3.size();
                int i4 = 1;
                int[] iArr3 = null;
                double d2 = 0.0d;
                while (i4 < size2) {
                    int i5 = i4 + 1;
                    int size3 = arrayList3.size();
                    int i6 = i5;
                    while (i6 < size3) {
                        int i7 = i3;
                        double[] dArr6 = (double[]) arrayList3.get(i7);
                        double[] dArr7 = (double[]) arrayList3.get(i4);
                        double[] dArr8 = (double[]) arrayList3.get(i6);
                        double d3 = dArr7[i7];
                        double d4 = dArr6[i7];
                        double d5 = dArr7[1];
                        double d6 = dArr6[1];
                        double d7 = dArr7[2];
                        double d8 = dArr6[2];
                        double[] dArr9 = dArr5;
                        double[] dArr10 = new double[3];
                        dArr10[i3] = d3 - d4;
                        dArr10[1] = d5 - d6;
                        dArr10[2] = d7 - d8;
                        double Ads_d9 = dArr8[i3] - d4;
                        double Graphics_d10 = dArr8[1] - d6;
                        double UI_d11 = dArr8[2] - d8;
                        int Ads_i8 = size2;
                        double[] dArr11 = new double[3];
                        dArr11[i3] = Ads_d9;
                        dArr11[1] = Graphics_d10;
                        dArr11[2] = UI_d11;
                        double[] j8bBm6Bc = EffectDef_kpF3wsvz.j8bBm6Bc(dArr10, dArr11);
                        double sqrt = Math.sqrt(EffectDef_kpF3wsvz.BeCsUfuE(j8bBm6Bc, j8bBm6Bc));
                        if (sqrt >= 1.0E-9d) {
                            double d12 = j8bBm6Bc[i3] / sqrt;
                            double d13 = j8bBm6Bc[1] / sqrt;
                            double d14 = j8bBm6Bc[2] / sqrt;
                            double[] dArr12 = new double[3];
                            dArr12[i3] = d12;
                            dArr12[1] = d13;
                            dArr12[2] = d14;
                            yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList3);
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it4 = udFZ2CUi.iterator();
                            while (true) {
                                vga4y9f vga4y9fVar2 = (vga4y9f) it4;
                                Iterator it5 = it4;
                                if (!vga4y9fVar2.QVd7WzeM) {
                                    break;
                                }
                                Object next = vga4y9fVar2.next();
                                double[] dArr13 = (double[]) arrayList3.get(((Number) next).intValue());
                                if (Math.abs(x81uH1X.LjzdkTaiR(dArr13[2], dArr6[2], dArr12[2], x81uH1X.LjzdkTaiR(dArr13[1], dArr6[1], dArr12[1], (dArr13[0] - dArr6[0]) * dArr12[0]))) <= doubleValue) {
                                    arrayList5.add(next);
                                }
                                it4 = it5;
                            }
                            int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList5);
                            if (iArr3 == null || VlVBNV4cW.length > iArr3.length || (VlVBNV4cW.length == iArr3.length && sqrt > d2)) {
                                iArr3 = VlVBNV4cW;
                                d2 = sqrt;
                            }
                        }
                        i6++;
                        size2 = Ads_i8;
                        dArr5 = dArr9;
                        i3 = 0;
                    }
                    i4 = i5;
                    i3 = 0;
                }
                dArr = dArr5;
                d = 0.0d;
                if (iArr3 != null && iArr3.length >= 3) {
                    ArrayList arrayList6 = new ArrayList(iArr3.length);
                    for (int UI_i9 : iArr3) {
                        arrayList6.add((double[]) arrayList3.get(UI_i9));
                    }
                    if (arrayList6.size() >= 3) {
                        int size4 = arrayList6.size();
                        double[] dArr14 = new double[3];
                        int i10 = 0;
                        for (int i11 = 3; i10 < i11; i11 = 3) {
                            int size5 = arrayList6.size();
                            double d15 = 0.0d;
                            int i12 = 0;
                            while (i12 < size5) {
                                Object obj2 = arrayList6.get(i12);
                                i12++;
                                d15 += ((double[]) obj2)[i10];
                            }
                            dArr14[i10] = d15 / size4;
                            i10++;
                        }
                        double[] dArr15 = new double[9];
                        int size6 = arrayList6.size();
                        int i13 = 0;
                        while (i13 < size6) {
                            Object obj3 = arrayList6.get(i13);
                            i13++;
                            double[] dArr16 = (double[]) obj3;
                            int i14 = 0;
                            while (true) {
                                if (i14 < 3) {
                                    int i15 = 0;
                                    for (int i16 = 3; i15 < i16; i16 = 3) {
                                        int i17 = (i14 * 3) + i15;
                                        dArr15[i17] = x81uH1X.LjzdkTaiR(dArr16[i15], dArr14[i15], dArr16[i14] - dArr14[i14], dArr15[i17]);
                                        i15++;
                                    }
                                    i14++;
                                }
                            }
                        }
                        WorkMgr_w0 krCyMP = EffectDef_kpF3wsvz.krCyMP(dArr15, 3);
                        double[] dArr17 = (double[]) krCyMP.QVd7WzeM;
                        double d16 = dArr17[1];
                        double d17 = dArr17[2];
                        if (d17 < 1.0E-300d) {
                            d17 = 1.0E-300d;
                        }
                        if (d16 > d17 * 1.0E-9d) {
                            int i18 = krCyMP.AAWjF6fH;
                            double[] dArr18 = new double[i18];
                            for (int i19 = 0; i19 < i18; i19++) {
                                dArr18[i19] = ((double[]) krCyMP.ETXmI)[i19 * i18];
                            }
                            if (EffectDef_kpF3wsvz.BeCsUfuE(dArr18, new double[]{dArr14[0] - dArr[0], dArr14[1] - dArr[1], dArr14[2] - dArr[2]}) < 0.0d) {
                                dArr18 = new double[]{-dArr18[0], -dArr18[1], -dArr18[2]};
                            }
                            hfMmKyQb = new HfMmKyQb(dArr14, EffectDef_kpF3wsvz.nRQYckxJL(dArr18));
                            if (hfMmKyQb != null) {
                                yluyeVar = new DataModel_yluye(hfMmKyQb, iArr3);
                            }
                        }
                    }
                    hfMmKyQb = null;
                    if (hfMmKyQb != null) {
                    }
                }
                yluyeVar = null;
            }
            if (yluyeVar != null) {
                HfMmKyQb hfMmKyQb2 = (HfMmKyQb) yluyeVar.ADIKda;
                int[] iArr4 = (int[]) yluyeVar.AAWjF6fH;
                double[] AAWjF6fH = EffectDef_kkE67MZZm.AAWjF6fH(ixine);
                double LyrUgTu = EffectDef_kkE67MZZm.LyrUgTu(ixine, f);
                double intBitsToFloat = Float.intBitsToFloat((int) (j2 >> c3));
                double intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                rb3uIK rb3uik = ixine.pCMOplmOO;
                if (rb3uik == null || (f6rOkeW = rb3uik.f6rOkeW()) == null) {
                    iArr = iArr2;
                    dArr2 = AAWjF6fH;
                    c2 = 0;
                    dArr3 = new double[]{intBitsToFloat, intBitsToFloat2};
                } else {
                    iArr = iArr2;
                    dArr2 = AAWjF6fH;
                    c2 = 0;
                    dArr3 = new double[]{(f6rOkeW.whjgU * intBitsToFloat2) + (f6rOkeW.f6rOkeW * intBitsToFloat) + f6rOkeW.ezDzCv6, (f6rOkeW.l844Z * intBitsToFloat2) + (f6rOkeW.ul9uLJUM * intBitsToFloat) + f6rOkeW.UgSSdblux};
                }
                double[] nRQYckxJL = EffectDef_kpF3wsvz.nRQYckxJL(EffectDef_kpF3wsvz.VIhQS3(dArr2, dArr3[c2] / LyrUgTu, dArr3[1] / LyrUgTu, 1.0d));
                hfMmKyQb2.getClass();
                double[] dArr19 = hfMmKyQb2.whjgU;
                double d18 = (dArr19[2] * nRQYckxJL[2]) + (dArr19[1] * nRQYckxJL[1]) + (dArr19[c2] * nRQYckxJL[c2]);
                if (Math.abs(d18) >= 1.0E-6d) {
                    double[] dArr20 = hfMmKyQb2.f6rOkeW;
                    double d19 = dArr20[0];
                    double d20 = dArr[0];
                    double d21 = dArr20[1];
                    double UI_d22 = dArr[1];
                    double d23 = dArr20[2];
                    double d24 = dArr[2];
                    double[] dArr21 = {d19 - d20, d21 - UI_d22, d23 - d24};
                    double d25 = ((dArr19[2] * dArr21[2]) + ((dArr19[1] * dArr21[1]) + (dArr19[0] * dArr21[0]))) / d18;
                    if (d25 > d) {
                        i = 0;
                        dArr4 = new double[]{(nRQYckxJL[0] * d25) + d20, (nRQYckxJL[1] * d25) + UI_d22, (nRQYckxJL[2] * d25) + d24};
                        if (dArr4 != null) {
                            double d26 = dArr4[i] - dArr[i];
                            double d27 = dArr4[1] - dArr[1];
                            double d28 = (d27 * d27) + (d26 * d26);
                            double d29 = dArr4[2] - dArr[2];
                            double sqrt2 = ((f * 0.07d) * Math.sqrt((d29 * d29) + d28)) / LyrUgTu;
                            ArrayList arrayList7 = new ArrayList(iArr4.length);
                            int length = iArr4.length;
                            for (int i20 = i; i20 < length; i20++) {
                                arrayList7.add(Integer.valueOf(iArr[((Number) ((DataModel_yluye) tDwmhV29.get(iArr4[i20])).ADIKda).intValue()]));
                            }
                            jHD6Z5iL = new JHD6Z5iL(dArr4, dArr19, sqrt2, BVWVeKmIb.VlVBNV4cW(arrayList7));
                            if (jHD6Z5iL == null) {
                                ((dLG4I) bcoboemnl6.getValue()).invoke(jHD6Z5iL);
                                return;
                            }
                            return;
                        }
                    }
                }
                dArr4 = null;
                i = 0;
                if (dArr4 != null) {
                }
            }
        }
        jHD6Z5iL = null;
        if (jHD6Z5iL == null) {
        }
    }

    public static final ArrayList yzolvGg(float f, IGCTEN igcten, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, long j, float f2) {
        long ETXmI = ETXmI(f, igcten, bcoboemnl, bcoboemnl2, j);
        float floatValue = f2 / (((Number) bcoboemnl.getValue()).floatValue() * f);
        MDcxrTNI mDcxrTNI = (MDcxrTNI) bcoboemnl3.getValue();
        yLL1s tbvUv = vgE25n5N.tbvUv(mDcxrTNI.f6rOkeW);
        ArrayList arrayList = new ArrayList();
        Iterator it = tbvUv.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            int nextInt = vga4y9fVar.nextInt();
            float hypot = (float) Math.hypot(mDcxrTNI.whjgU[nextInt] - Float.intBitsToFloat((int) (ETXmI >> 32)), mDcxrTNI.ezDzCv6[nextInt] - Float.intBitsToFloat((int) (4294967295L & ETXmI)));
            int i = ((IT7vTij4) ((U1246QOy6) bcoboemnl4.getValue()).ezDzCv6.get(mDcxrTNI.f6rOkeW[nextInt])).HFMOOd6dn;
            DataModel_yluye yluyeVar = (hypot > floatValue || i < 0) ? null : new DataModel_yluye(Integer.valueOf(i), Float.valueOf(hypot));
            if (yluyeVar != null) {
                arrayList.add(yluyeVar);
            }
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        yNiDxBRP ynidxbrp = new yNiDxBRP(this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, skjdi);
        ynidxbrp.VqSO4Lt = obj;
        return ynidxbrp;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((yNiDxBRP) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00dc -> B:6:0x0041). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yNiDxBRP.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
