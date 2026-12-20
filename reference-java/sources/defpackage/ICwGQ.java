package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class ICwGQ {
    public static final float f6rOkeW = (float) Math.cos(0.5235987755982988d);

    public static final float ezDzCv6(DataModel_xFIPftT xfipftt, String str) {
        String whjgU = whjgU(xfipftt, str);
        Float YjE2wtb2 = whjgU != null ? HmzFimK.YjE2wtb2(whjgU) : null;
        if (YjE2wtb2 != null) {
            return YjE2wtb2.floatValue();
        }
        Analytics_hLre3N.wZgCypW("Bad STL number");
        return TimelineKeyframeEngine.ezDzCv6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x054a, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("STL facet must have three vertices");
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x04ad, code lost:
    
        if (r13.equals("endsolid") == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x04eb, code lost:
    
        if (r5.ADIKda >= r3.length()) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x04f5, code lost:
    
        if (r3.charAt(r5.ADIKda) == '\n') goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x04f7, code lost:
    
        r5.ADIKda++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x04da, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("STL facet must have three vertices");
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x04e2, code lost:
    
        if (r13.equals("solid") == false) goto L181;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oc864eBag f6rOkeW(byte[] bArr, rQxAQQ rqxaqq, Yuw8yeiD yuw8yeiD) {
        UOvncf uOvncf;
        int[] iArr;
        H2ruV h2ruV;
        int i;
        int[] iArr2;
        int i2;
        float[] fArr;
        float[] fArr2;
        int i3;
        int i4;
        int i5;
        int[] iArr3;
        boolean w1oFEcp8;
        int i6;
        rQxAQQ rqxaqq2 = rqxaqq;
        rqxaqq2.getClass();
        int i7 = rqxaqq2.whjgU;
        rQxAQQ.f6rOkeW(bArr.length, rqxaqq2.l844Z, "file bytes");
        long ul9uLJUM = bArr.length >= 84 ? (ul9uLJUM(80, bArr) * 50) + 84 : Long.MAX_VALUE;
        int Ads_i8 = 1;
        int UI_i9 = 3;
        int i10 = 0;
        if (ul9uLJUM == bArr.length || (!(w1oFEcp8 = T2AXuk0.w1oFEcp8(FrFCZD.vw9q9qHLp(T2AXuk0.Nz1TwXGk(0, Math.min(bArr.length, 512), 4, bArr)).toString(), "solid")) && ul9uLJUM <= bArr.length)) {
            long ul9uLJUM2 = ul9uLJUM(80, bArr);
            rQxAQQ.f6rOkeW(ul9uLJUM2, i7, "triangles");
            int i11 = (int) ul9uLJUM2;
            uOvncf = new UOvncf(i11 * 9);
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 % 4096 == 0) {
                    yuw8yeiD.f6rOkeW();
                }
                int i13 = (i12 * 50) + 96;
                for (int i14 = 0; i14 < 3; i14++) {
                    int i15 = (i14 * 12) + i13;
                    uOvncf.f6rOkeW(Float.intBitsToFloat((int) ul9uLJUM(i15, bArr)), Float.intBitsToFloat((int) ul9uLJUM(i15 + 4, bArr)), Float.intBitsToFloat((int) ul9uLJUM(i15 + 8, bArr)));
                }
            }
        } else {
            if (!w1oFEcp8) {
                Analytics_hLre3N.wZgCypW("Not an STL file");
                return null;
            }
            String str = new String(bArr, ePEtAg9.f6rOkeW);
            UOvncf uOvncf2 = new UOvncf(1024);
            DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
            boolean Ads_z = false;
            int i16 = 0;
            while (true) {
                String whjgU = whjgU(xfipftt, str);
                if (whjgU != null) {
                    switch (whjgU.hashCode()) {
                        case -819940956:
                            i6 = 1;
                            if (!whjgU.equals("vertex")) {
                                rqxaqq2 = rqxaqq;
                                Ads_i8 = i6;
                                UI_i9 = 3;
                                i10 = 0;
                            } else if (Ads_z && i16 < 3) {
                                uOvncf2.f6rOkeW(ezDzCv6(xfipftt, str), ezDzCv6(xfipftt, str), ezDzCv6(xfipftt, str));
                                i16++;
                                UI_i9 = 3;
                                Ads_i8 = 1;
                                i10 = 0;
                                rqxaqq2 = rqxaqq;
                            }
                            break;
                        case 97187255:
                            i6 = 1;
                            if (whjgU.equals("facet")) {
                                if (Ads_z) {
                                    Analytics_hLre3N.wZgCypW("Nested STL facet");
                                    break;
                                } else {
                                    rqxaqq2 = rqxaqq;
                                    Ads_z = true;
                                    Ads_i8 = 1;
                                    i16 = 0;
                                    UI_i9 = 3;
                                    i10 = 0;
                                }
                            }
                            rqxaqq2 = rqxaqq;
                            Ads_i8 = i6;
                            UI_i9 = 3;
                            i10 = 0;
                        case 109618859:
                            break;
                        case 1731444156:
                            if (whjgU.equals("endfacet")) {
                                if (Ads_z && i16 == 3) {
                                    if ((uOvncf2.whjgU / 9) % 4096 == 0) {
                                        yuw8yeiD.f6rOkeW();
                                    }
                                    rQxAQQ.f6rOkeW(uOvncf2.whjgU / 9, i7, "triangles");
                                    rqxaqq2 = rqxaqq;
                                    Ads_z = false;
                                    Ads_i8 = 1;
                                    UI_i9 = 3;
                                    i10 = 0;
                                }
                            }
                            i6 = 1;
                            rqxaqq2 = rqxaqq;
                            Ads_i8 = i6;
                            UI_i9 = 3;
                            i10 = 0;
                            break;
                        case 1743875760:
                            break;
                        default:
                            i6 = 1;
                            rqxaqq2 = rqxaqq;
                            Ads_i8 = i6;
                            UI_i9 = 3;
                            i10 = 0;
                    }
                    return null;
                }
                if (Ads_z) {
                    Analytics_hLre3N.wZgCypW("Truncated STL facet");
                    return null;
                }
                uOvncf = uOvncf2;
            }
        }
        float[] fArr3 = uOvncf.f6rOkeW;
        int i17 = uOvncf.whjgU / 9;
        int i18 = i17 * 3;
        float[] fArr4 = new float[i18];
        float[] fArr5 = new float[i18];
        int[] iArr4 = new int[i17];
        int i19 = i10;
        int i20 = i19;
        while (true) {
            float f = 1.0E-12f;
            float f2 = Float.MAX_VALUE;
            if (i19 >= i17) {
                float[] fArr6 = fArr4;
                if (i20 <= 0) {
                    Analytics_hLre3N.wZgCypW("STL has Ads_no triangles");
                    return null;
                }
                int DataModel_i21 = i20 * 3;
                int[] iArr5 = new int[DataModel_i21];
                kYvkGUN kyvkgun = new kYvkGUN(i20 / 2, fArr3);
                int i22 = i10;
                while (i22 < i20) {
                    if (i22 % 4096 == 0) {
                        yuw8yeiD.f6rOkeW();
                    }
                    int i23 = i10;
                    while (i23 < UI_i9) {
                        int i24 = (i22 * 3) + i23;
                        int i25 = (i23 * 3) + (iArr4[i22] * 9);
                        float f3 = f;
                        int length = ((int[]) kyvkgun.ETXmI).length - Ads_i8;
                        int ezDzCv6 = kyvkgun.ezDzCv6(i25) & length;
                        float f4 = f2;
                        while (true) {
                            int i26 = ((int[]) kyvkgun.ETXmI)[ezDzCv6];
                            if (i26 != 0) {
                                i4 = i26 - 1;
                                int i27 = ((int[]) kyvkgun.yzolvGg)[i4];
                                i3 = Ads_i8;
                                float[] fArr7 = (float[]) kyvkgun.QVd7WzeM;
                                fArr = fArr3;
                                fArr2 = fArr5;
                                if (Float.floatToIntBits(fArr7[i27]) != Float.floatToIntBits(fArr7[i25]) || Float.floatToIntBits(fArr7[i27 + 1]) != Float.floatToIntBits(fArr7[i25 + 1]) || Float.floatToIntBits(fArr7[i27 + 2]) != Float.floatToIntBits(fArr7[i25 + 2])) {
                                    ezDzCv6 = (ezDzCv6 + 1) & length;
                                    Ads_i8 = i3;
                                    fArr3 = fArr;
                                    fArr5 = fArr2;
                                }
                            } else {
                                fArr = fArr3;
                                fArr2 = fArr5;
                                i3 = Ads_i8;
                                i4 = kyvkgun.AAWjF6fH;
                                int i28 = i4 + 1;
                                kyvkgun.AAWjF6fH = i28;
                                int[] iArr6 = (int[]) kyvkgun.yzolvGg;
                                if (i4 == iArr6.length) {
                                    kyvkgun.yzolvGg = Arrays.copyOf(iArr6, i4 * 2);
                                }
                                ((int[]) kyvkgun.yzolvGg)[i4] = i25;
                                int i29 = kyvkgun.AAWjF6fH;
                                int i30 = i29 * 2;
                                int[] iArr7 = (int[]) kyvkgun.ETXmI;
                                if (i30 > iArr7.length) {
                                    int length2 = iArr7.length * 2;
                                    kyvkgun.ETXmI = new int[length2];
                                    int i31 = length2 - 1;
                                    int i32 = i29 - 1;
                                    int i33 = 0;
                                    while (i33 < i32) {
                                        int ezDzCv62 = kyvkgun.ezDzCv6(((int[]) kyvkgun.yzolvGg)[i33]) & i31;
                                        int i34 = i28;
                                        while (true) {
                                            iArr3 = (int[]) kyvkgun.ETXmI;
                                            if (iArr3[ezDzCv62] != 0) {
                                                ezDzCv62 = (ezDzCv62 + 1) & i31;
                                            }
                                        }
                                        i33++;
                                        iArr3[ezDzCv62] = i33;
                                        i28 = i34;
                                    }
                                    i5 = i28;
                                    int length3 = ((int[]) kyvkgun.ETXmI).length - 1;
                                    ezDzCv6 = kyvkgun.ezDzCv6(i25) & length3;
                                    while (((int[]) kyvkgun.ETXmI)[ezDzCv6] != 0) {
                                        ezDzCv6 = (ezDzCv6 + 1) & length3;
                                    }
                                } else {
                                    i5 = i28;
                                }
                                ((int[]) kyvkgun.ETXmI)[ezDzCv6] = i5;
                            }
                        }
                        iArr5[i24] = i4;
                        i23++;
                        f = f3;
                        f2 = f4;
                        Ads_i8 = i3;
                        fArr3 = fArr;
                        fArr5 = fArr2;
                        UI_i9 = 3;
                    }
                    i22++;
                    UI_i9 = 3;
                    i10 = 0;
                }
                float[] fArr8 = fArr3;
                float[] fArr9 = fArr5;
                int i35 = Ads_i8;
                float f5 = f;
                float f6 = f2;
                int i36 = kyvkgun.AAWjF6fH;
                int[] iArr8 = new int[i36 + 1];
                for (int i37 = 0; i37 < DataModel_i21; i37++) {
                    int i38 = iArr5[i37] + 1;
                    iArr8[i38] = iArr8[i38] + 1;
                }
                if (i35 <= i36) {
                    int i39 = 1;
                    while (true) {
                        iArr8[i39] = iArr8[i39] + iArr8[i39 - 1];
                        if (i39 != i36) {
                            i39++;
                        }
                    }
                }
                int[] iArr9 = new int[DataModel_i21];
                int[] copyOf = Arrays.copyOf(iArr8, i36);
                for (int i40 = 0; i40 < DataModel_i21; i40++) {
                    int i41 = iArr5[i40];
                    int i42 = copyOf[i41];
                    copyOf[i41] = i42 + 1;
                    iArr9[i42] = i40 / 3;
                }
                ArrayList arrayList = new ArrayList(i36);
                int[] iArr10 = new int[DataModel_i21];
                int[] iArr11 = new int[i36];
                for (int i43 = 0; i43 < i36; i43++) {
                    iArr11[i43] = -1;
                }
                int[] iArr12 = new int[i36];
                int i44 = 0;
                while (i44 < i20) {
                    if (i44 % 1024 == 0) {
                        yuw8yeiD.f6rOkeW();
                    }
                    int i45 = 0;
                    while (i45 < 3) {
                        int i46 = i44 * 3;
                        int i47 = i46 + i45;
                        int i48 = iArr5[i47];
                        int i49 = iArr8[i48];
                        int[] iArr13 = iArr8;
                        int i50 = iArr13[i48 + 1];
                        float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                        float f8 = 0.0f;
                        float Ads_f9 = 0.0f;
                        while (i49 < i50) {
                            int DataModel_i51 = i50;
                            int UI_i52 = iArr9[i49];
                            int i53 = UI_i52 * 3;
                            int i54 = i53 + 1;
                            int i55 = i53 + 2;
                            float f10 = (fArr9[i46 + 2] * fArr9[i55]) + (fArr9[i46 + 1] * fArr9[i54]) + (fArr9[i46] * fArr9[i53]);
                            if (UI_i52 == i44 || f10 >= f6rOkeW) {
                                UI_f7 += fArr6[i53];
                                f8 += fArr6[i54];
                                Ads_f9 += fArr6[i55];
                            }
                            i49++;
                            i50 = DataModel_i51;
                        }
                        if (Math.abs(UI_f7) > f6 || Math.abs(f8) > f6 || Math.abs(Ads_f9) > f6) {
                            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                            return null;
                        }
                        int[] iArr14 = iArr5;
                        double d = (Ads_f9 * Ads_f9) + (f8 * f8) + (UI_f7 * UI_f7);
                        if (((float) Math.sqrt(d)) > f5) {
                            float sqrt = (float) Math.sqrt(d);
                            if (Math.abs(sqrt) > f6 || sqrt <= f5) {
                                Analytics_hLre3N.wZgCypW("Degenerate model normal");
                                return null;
                            }
                            float f11 = 1.0f / sqrt;
                            float f12 = UI_f7 * f11;
                            float f13 = f8 * f11;
                            iArr = iArr9;
                            h2ruV = new H2ruV(f12, f13, Ads_f9 * f11);
                        } else {
                            iArr = iArr9;
                            h2ruV = new H2ruV(fArr9[i46], fArr9[i46 + 1], fArr9[i46 + 2]);
                        }
                        int i56 = iArr11[i48];
                        while (true) {
                            if (i56 >= 0) {
                                H2ruV h2ruV2 = ((bLo1z0) arrayList.get(i56)).whjgU;
                                i = i56;
                                if (Float.floatToIntBits(h2ruV2.f6rOkeW) != Float.floatToIntBits(h2ruV.f6rOkeW) || Float.floatToIntBits(h2ruV2.whjgU) != Float.floatToIntBits(h2ruV.whjgU) || Float.floatToIntBits(h2ruV2.ezDzCv6) != Float.floatToIntBits(h2ruV.ezDzCv6)) {
                                    i56 = iArr12[i];
                                }
                            } else {
                                i = i56;
                            }
                        }
                        if (i < 0) {
                            int i57 = (i45 * 3) + (iArr4[i44] * 9);
                            arrayList.add(new bLo1z0(new H2ruV(fArr8[i57], fArr8[i57 + 1], fArr8[i57 + 2]), h2ruV, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 16380));
                            iArr2 = iArr4;
                            rQxAQQ.f6rOkeW(arrayList.size(), rqxaqq2.ezDzCv6, "vertices");
                            i2 = arrayList.size() - 1;
                            if (i2 == iArr12.length) {
                                iArr12 = Arrays.copyOf(iArr12, Math.max(16, i2 * 2));
                            }
                            iArr12[i2] = iArr11[i48];
                            iArr11[i48] = i2;
                        } else {
                            iArr2 = iArr4;
                            i2 = i;
                        }
                        iArr10[i47] = i2;
                        i45++;
                        rqxaqq2 = rqxaqq;
                        iArr4 = iArr2;
                        iArr5 = iArr14;
                        iArr8 = iArr13;
                        iArr9 = iArr;
                    }
                    i44++;
                    rqxaqq2 = rqxaqq;
                }
                return new oc864eBag(arrayList, iArr10);
            }
            if (i19 % 4096 == 0) {
                yuw8yeiD.f6rOkeW();
            }
            int i58 = i19 * 9;
            float f14 = fArr3[i58 + 3];
            float f15 = fArr3[i58];
            float f16 = f14 - f15;
            float f17 = fArr3[i58 + 4];
            float f18 = fArr3[i58 + 1];
            float f19 = f17 - f18;
            float f20 = fArr3[i58 + 5];
            float f21 = fArr3[i58 + 2];
            float f22 = f20 - f21;
            float f23 = fArr3[i58 + 6] - f15;
            float f24 = fArr3[i58 + 7] - f18;
            float f25 = fArr3[i58 + 8] - f21;
            float f26 = (f19 * f25) - (f22 * f24);
            float f27 = (f22 * f23) - (f25 * f16);
            float f28 = (f16 * f24) - (f19 * f23);
            float[] fArr10 = fArr4;
            float sqrt2 = (float) Math.sqrt((f28 * f28) + (f27 * f27) + (f26 * f26));
            if (Math.abs(sqrt2) <= Float.MAX_VALUE && sqrt2 > 1.0E-12f) {
                int i59 = i20 + 1;
                iArr4[i20] = i19;
                int i60 = i20 * 3;
                fArr10[i60] = f26;
                int i61 = i60 + 1;
                fArr10[i61] = f27;
                int i62 = i60 + 2;
                fArr10[i62] = f28;
                fArr5[i60] = f26 / sqrt2;
                fArr5[i61] = f27 / sqrt2;
                fArr5[i62] = f28 / sqrt2;
                i20 = i59;
            }
            i19++;
            fArr4 = fArr10;
        }
    }

    public static long ul9uLJUM(int i, byte[] bArr) {
        Iterator it = new yLL1s(0, 3, 1).iterator();
        long j = 0;
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return j;
            }
            j |= (bArr[i + r3] & 255) << (vga4y9fVar.nextInt() * 8);
        }
    }

    public static final String whjgU(DataModel_xFIPftT xfipftt, String str) {
        while (xfipftt.ADIKda < str.length() && EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(xfipftt.ADIKda))) {
            xfipftt.ADIKda++;
        }
        if (xfipftt.ADIKda >= str.length()) {
            return null;
        }
        int i = xfipftt.ADIKda;
        while (xfipftt.ADIKda < str.length() && !EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(xfipftt.ADIKda))) {
            xfipftt.ADIKda++;
        }
        return str.substring(i, xfipftt.ADIKda);
    }
}
