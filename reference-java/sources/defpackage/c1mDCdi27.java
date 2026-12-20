package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class c1mDCdi27 implements GDlMcAC {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ VflyhM ADIKda;

    public /* synthetic */ c1mDCdi27(VflyhM vflyhM, int i) {
        this.ADIKda = vflyhM;
        this.AAWjF6fH = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0707, code lost:
    
        if (r7.isEmpty() == false) goto L226;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:195:0x08f1 A[LOOP:8: B:180:0x0866->B:195:0x08f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x08c8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r22v2, types: [java.lang.Object, java.lang.Throwable] */
    @Override // defpackage.GDlMcAC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        yNf4kkN ynf4kkn;
        ArrayList arrayList;
        VflyhM vflyhM;
        FvyDl fvyDl;
        String str;
        String str2;
        ?? r22;
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        Path path;
        float f5;
        float f6;
        int i2;
        float UI_f7;
        float f8;
        List<TIe1hOChq> list;
        ArrayList arrayList2;
        float Ads_f9;
        int i3;
        Paint paint;
        int[] iArr;
        String str3;
        float f10;
        int i4;
        QM13DLl5f qM13DLl5f;
        float f11;
        float f12;
        char charAt;
        G47j96X f6rOkeW;
        float f13;
        float f14;
        float f15;
        float f16;
        CxyMMlU cxyMMlU;
        boolean ezDzCv6;
        float f17;
        float f18;
        float f19;
        float f20;
        CxyMMlU cxyMMlU2;
        ArrayList arrayList3;
        List list2;
        int i5;
        QM13DLl5f qM13DLl5f2;
        float[] fArr;
        Path path2;
        bVWC7MU bvwc7mu;
        Paint paint2;
        Path path3;
        Matrix matrix;
        int i6;
        String str4;
        float f21;
        wrznDVW wrzndvw = (wrznDVW) obj;
        yNf4kkN ynf4kkn2 = (yNf4kkN) obj2;
        long longValue = ((Long) obj3).longValue();
        wrzndvw.getClass();
        ynf4kkn2.getClass();
        VflyhM vflyhM2 = this.ADIKda;
        vflyhM2.getClass();
        yNf4kkN whjgU = ynf4kkn2.whjgU();
        FvyDl fvyDl2 = whjgU.HFMOOd6dn;
        String str5 = whjgU.f6rOkeW;
        if (FrFCZD.M2b6zB(str5)) {
            return null;
        }
        List list3 = whjgU.LyrUgTu;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list3) {
            if (((Timeline_xsf5Ve8AE) obj4).ul9uLJUM) {
                arrayList4.add(obj4);
            }
        }
        if (wrzndvw.ul9uLJUM == whjgU) {
            fvyDl = fvyDl2;
            vflyhM = vflyhM2;
            str = str5;
            str2 = null;
            arrayList = arrayList4;
            ynf4kkn = whjgU;
        } else {
            ynf4kkn = whjgU;
            arrayList = arrayList4;
            vflyhM = vflyhM2;
            fvyDl = fvyDl2;
            str = str5;
            str2 = null;
            wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, ynf4kkn, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
        }
        long j = wrzndvw.pCMOplmOO;
        TIe1hOChq LjzdkTaiR = Graphics_k91.LjzdkTaiR(wrzndvw, ynf4kkn);
        int i7 = 1;
        boolean Ads_z = (arrayList.isEmpty() && LjzdkTaiR == null) ? false : true;
        yNf4kkN ynf4kkn3 = ynf4kkn;
        long j2 = FLGa5.whjgU;
        QM13DLl5f rinpGNjq6 = Graphics_yhKfRoIU.rinpGNjq6(vflyhM, ynf4kkn3, j2, Ads_z, null, 16);
        k7lr2I k7lr2i = rinpGNjq6.whjgU;
        int Ads_i8 = k7lr2i.UgSSdblux;
        Paint nccOKIk2y = Timeline_t78RT.nccOKIk2y(ynf4kkn3, j2, 2.75f);
        if (!Ads_z) {
            nccOKIk2y.setFontFeatureSettings(str2);
        }
        long j3 = rinpGNjq6.ezDzCv6;
        r22 = str2;
        wrznDVW wrzndvw2 = wrzndvw;
        float f22 = (int) (j3 >> 32);
        float f23 = (int) (j3 & 4294967295L);
        float f24 = ynf4kkn3.pCMOplmOO;
        if (Ads_z) {
            int UI_i9 = (int) f24;
            if (UI_i9 < 1) {
                UI_i9 = 1;
            }
            f24 = UI_i9;
        }
        fvyDl.getClass();
        switch (mVQWyj.f6rOkeW[fvyDl.ordinal()]) {
            case 1:
            case 2:
            case 3:
                f = TimelineKeyframeEngine.ezDzCv6;
                break;
            case 4:
            case 5:
                f = f24 - f22;
                break;
            case 6:
                f = (f24 - f22) / 2.0f;
                break;
            default:
                Analytics_hLre3N.ADIKda();
                return r22;
        }
        float O6GpiiET = Graphics_yhKfRoIU.O6GpiiET(ynf4kkn3, ynf4kkn3.ADIKda, f23);
        Path path4 = new Path();
        i = 5;
        if (Ads_z) {
            int length = str.length();
            long j4 = longValue - j;
            if (j4 < 0) {
                j4 = 0;
            }
            pv pvVar = ccO9W.f6rOkeW;
            if (Ads_i8 <= 1) {
                f2 = f22;
                paint = nccOKIk2y;
                iArr = r22;
                str3 = str;
                i2 = 6;
            } else {
                String str6 = rinpGNjq6.f6rOkeW.f6rOkeW.AAWjF6fH;
                ArrayList arrayList5 = r22;
                while (i7 < Ads_i8) {
                    int HFMOOd6dn = rinpGNjq6.HFMOOd6dn(i7);
                    if (HFMOOd6dn <= 0 || HFMOOd6dn > str6.length()) {
                        f10 = f22;
                    } else {
                        f10 = f22;
                        if (str6.charAt(HFMOOd6dn - 1) != '\n') {
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            ArrayList arrayList6 = arrayList5;
                            arrayList6.add(Integer.valueOf(HFMOOd6dn));
                            arrayList5 = arrayList6;
                        }
                    }
                    i7++;
                    f22 = f10;
                }
                f2 = f22;
                i2 = 6;
                if (arrayList5 != null) {
                    iArr = BVWVeKmIb.VlVBNV4cW(arrayList5);
                    paint = nccOKIk2y;
                } else {
                    paint = nccOKIk2y;
                    iArr = r22;
                }
                str3 = str;
            }
            bVWC7MU ADIKda = ccO9W.ADIKda(str3, iArr);
            kYvkGUN kyvkgun = ADIKda.whjgU;
            ArrayList HFMOOd6dn2 = ccO9W.HFMOOd6dn(arrayList);
            long j5 = wrzndvw2.pCMOplmOO;
            float AAWjF6fH = ccO9W.AAWjF6fH(fvyDl);
            int i10 = this.AAWjF6fH;
            float f25 = f;
            int i11 = length;
            float f26 = O6GpiiET;
            long j6 = j4;
            ArrayList arrayList7 = arrayList;
            Path path5 = path4;
            f5 = 2.75f;
            f6 = TimelineKeyframeEngine.ezDzCv6;
            Paint paint3 = paint;
            f3 = f23;
            CxyMMlU[] UgSSdblux = ccO9W.UgSSdblux(str3, arrayList7, ADIKda, HFMOOd6dn2, j6, j5, AAWjF6fH, i10);
            String str7 = str3;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            float[] fArr6 = new float[i11];
            float[] fArr7 = new float[i11];
            boolean[] zArr = new boolean[i11];
            float[] fArr8 = ccO9W.yzolvGg(arrayList7) ? new float[i11] : r22;
            int i12 = 0;
            int i13 = 0;
            while (i12 < str7.length()) {
                char charAt2 = str7.charAt(i12);
                int i14 = i13 + 1;
                if (kyvkgun.ul9uLJUM(i13)) {
                    i6 = i12;
                    try {
                        G47j96X f6rOkeW2 = wycap.f6rOkeW(rinpGNjq6, i13, ((int[]) kyvkgun.ETXmI)[i13]);
                        str4 = str7;
                        float f27 = f6rOkeW2.ul9uLJUM;
                        float f28 = f6rOkeW2.ezDzCv6;
                        float f29 = f6rOkeW2.f6rOkeW;
                        fArr4[i13] = f29;
                        fArr5[i13] = f6rOkeW2.whjgU;
                        fArr6[i13] = f28;
                        fArr7[i13] = f27;
                        zArr[i13] = !EffectDef_ahYTF0COw.nxY6Wnl(charAt2) && f28 - f29 >= 0.1f;
                        if (fArr8 != null) {
                            try {
                                f21 = XVlhE5l1x.f6rOkeW(rinpGNjq6, k7lr2i.ul9uLJUM(i13));
                            } catch (Exception unused) {
                                f21 = f27;
                            }
                            fArr8[i13] = f21;
                        }
                    } catch (Exception unused2) {
                    }
                    i12 = i6 + 1;
                    str7 = str4;
                    i13 = i14;
                } else {
                    i6 = i12;
                }
                str4 = str7;
                i12 = i6 + 1;
                str7 = str4;
                i13 = i14;
            }
            String str8 = str7;
            float[] fArr9 = new float[i11];
            float[] fArr10 = new float[i11];
            pv pvVar2 = ccO9W.f6rOkeW;
            ccO9W.ETXmI(ADIKda, ccO9W.ul9uLJUM(arrayList7), fArr4, fArr5, fArr6, fArr7, zArr, fArr2, fArr3, fArr8, fArr9, fArr10);
            DataModel_yluye f6rOkeW3 = ccO9W.f6rOkeW(arrayList7, j + j6);
            float floatValue = ((Number) f6rOkeW3.ADIKda).floatValue();
            float floatValue2 = ((Number) f6rOkeW3.AAWjF6fH).floatValue();
            if (floatValue != TimelineKeyframeEngine.ezDzCv6 || floatValue2 != TimelineKeyframeEngine.ezDzCv6) {
                for (int i15 = 0; i15 < i11; i15++) {
                    fArr2[i15] = (fArr9[i15] * floatValue) + fArr2[i15];
                    fArr3[i15] = (fArr10[i15] * floatValue2) + fArr3[i15];
                }
            }
            float[] fArr11 = new float[8];
            float[] fArr12 = new float[8];
            Matrix matrix2 = new Matrix();
            Path path6 = new Path();
            if (LjzdkTaiR != null) {
                LRzXLP lRzXLP = ynf4kkn3.K9OlLG;
                if (lRzXLP == null) {
                    f4 = f25;
                    UI_f7 = f26;
                    path = path5;
                } else {
                    CxyMMlU[] bZnQgG = Graphics_k91.bZnQgG(str8, arrayList7, ADIKda, j6, wrzndvw2.pCMOplmOO, ynf4kkn3.HFMOOd6dn, i10);
                    String str9 = str8;
                    bVWC7MU bvwc7mu2 = ADIKda;
                    yLL1s vm8bbaTX = FrFCZD.vm8bbaTX(str9);
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it = vm8bbaTX.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (vga4y9fVar.QVd7WzeM) {
                            Object next = vga4y9fVar.next();
                            int intValue = ((Number) next).intValue();
                            if (kyvkgun.ul9uLJUM(intValue) && str9.charAt(intValue) != '\n' && str9.charAt(intValue) != '\r') {
                                arrayList8.add(next);
                            }
                        } else {
                            ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayList8, 10));
                            int size = arrayList8.size();
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj5 = arrayList8.get(i16);
                                i16++;
                                int intValue2 = ((Number) obj5).intValue();
                                arrayList9.add(wycap.f6rOkeW(rinpGNjq6, intValue2, ((int[]) kyvkgun.ETXmI)[intValue2]));
                            }
                            ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(arrayList8, 10));
                            int size2 = arrayList8.size();
                            int i17 = 0;
                            int i18 = 0;
                            while (i18 < size2) {
                                Object obj6 = arrayList8.get(i18);
                                int i19 = i18 + 1;
                                int i20 = i17 + 1;
                                if (i17 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw r22;
                                }
                                int intValue3 = ((Number) obj6).intValue();
                                int DataModel_i21 = size2;
                                bVWC7MU bvwc7mu3 = bvwc7mu2;
                                arrayList10.add(new sAD3B3i(((G47j96X) arrayList9.get(i17)).f6rOkeW, ((G47j96X) arrayList9.get(i17)).ezDzCv6, XVlhE5l1x.f6rOkeW(rinpGNjq6, k7lr2i.ul9uLJUM(intValue3)), bZnQgG == null ? 0.0f : UgSSdblux[intValue3].whjgU - bZnQgG[intValue3].whjgU));
                                size2 = DataModel_i21;
                                i17 = i20;
                                i18 = i19;
                                bvwc7mu2 = bvwc7mu3;
                            }
                            bVWC7MU bvwc7mu4 = bvwc7mu2;
                            List udFZ2CUi = Graphics_k91.udFZ2CUi(LjzdkTaiR, lRzXLP, fvyDl, arrayList10, Float.valueOf(rinpGNjq6.ul9uLJUM));
                            int size3 = arrayList8.size();
                            int i22 = 0;
                            int i23 = 0;
                            while (i23 < size3) {
                                Object obj7 = arrayList8.get(i23);
                                int i24 = i23 + 1;
                                int i25 = i22 + 1;
                                if (i22 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw r22;
                                }
                                int intValue4 = ((Number) obj7).intValue();
                                G47j96X g47j96X = (G47j96X) arrayList9.get(i22);
                                if (bZnQgG == null || (cxyMMlU2 = bZnQgG[intValue4]) == null) {
                                    cxyMMlU2 = UgSSdblux[intValue4];
                                }
                                if (EffectDef_ahYTF0COw.nxY6Wnl(str9.charAt(intValue4))) {
                                    arrayList3 = arrayList9;
                                } else {
                                    float f30 = g47j96X.ezDzCv6;
                                    float f31 = g47j96X.whjgU;
                                    arrayList3 = arrayList9;
                                    float f32 = g47j96X.ul9uLJUM;
                                    float f33 = g47j96X.f6rOkeW;
                                    float f34 = f30 - f33;
                                    if (f34 >= 0.1f) {
                                        float f35 = cxyMMlU2.f6rOkeW;
                                        float f36 = cxyMMlU2.ezDzCv6;
                                        i5 = size3;
                                        float f37 = cxyMMlU2.whjgU;
                                        if (f35 < 0.5f || cxyMMlU2.ul9uLJUM < 0.01f || cxyMMlU2.pCMOplmOO < 0.01f) {
                                            list2 = udFZ2CUi;
                                            qM13DLl5f2 = rinpGNjq6;
                                            fArr = fArr11;
                                            path3 = path6;
                                            paint2 = paint3;
                                            matrix = matrix2;
                                            bvwc7mu = bvwc7mu4;
                                            path2 = path5;
                                            arrayList9 = arrayList3;
                                            size3 = i5;
                                            matrix2 = matrix;
                                            rinpGNjq6 = qM13DLl5f2;
                                            path6 = path3;
                                            paint3 = paint2;
                                            bvwc7mu4 = bvwc7mu;
                                            path5 = path2;
                                            i23 = i24;
                                            i22 = i25;
                                            udFZ2CUi = list2;
                                            fArr11 = fArr;
                                        } else {
                                            pv pvVar3 = ccO9W.f6rOkeW;
                                            String str10 = str9;
                                            fArr = fArr11;
                                            if (ccO9W.l844Z(cxyMMlU2, f34, f32 - f31, fArr2[intValue4] + f37, fArr3[intValue4] + f36, fArr, Float.intBitsToFloat((int) (g47j96X.whjgU() >> 32)) - fArr2[intValue4], Float.intBitsToFloat((int) (g47j96X.whjgU() & 4294967295L)) - fArr3[intValue4])) {
                                                SW62Fp7sx sW62Fp7sx = (SW62Fp7sx) udFZ2CUi.get(i22);
                                                int i26 = 0;
                                                int i27 = 4;
                                                while (i26 < i27) {
                                                    int i28 = i26 * 2;
                                                    int i29 = i27;
                                                    float f38 = fArr[i28];
                                                    int i30 = i28 + 1;
                                                    List list4 = udFZ2CUi;
                                                    float f39 = fArr[i30];
                                                    QM13DLl5f qM13DLl5f3 = rinpGNjq6;
                                                    float f40 = sW62Fp7sx.f6rOkeW;
                                                    int i31 = i26;
                                                    float f41 = sW62Fp7sx.UgSSdblux;
                                                    float f42 = sW62Fp7sx.ul9uLJUM;
                                                    String str11 = str10;
                                                    float f43 = sW62Fp7sx.l844Z;
                                                    int i32 = intValue4;
                                                    float f44 = sW62Fp7sx.ezDzCv6;
                                                    fArr[i28] = sW62Fp7sx.f6rOkeW(f37, f36) + (v9PYFr2V.whjgU(f38, f43, f44, f40) - ((f39 - f41) * f42));
                                                    fArr[i30] = sW62Fp7sx.whjgU(f37, f36) + v9PYFr2V.whjgU(f39, f41, f44, v9PYFr2V.whjgU(f38, f43, f42, sW62Fp7sx.whjgU));
                                                    i26 = i31 + 1;
                                                    udFZ2CUi = list4;
                                                    rinpGNjq6 = qM13DLl5f3;
                                                    str10 = str11;
                                                    intValue4 = i32;
                                                    i27 = i29;
                                                }
                                                list2 = udFZ2CUi;
                                                QM13DLl5f qM13DLl5f4 = rinpGNjq6;
                                                String str12 = str10;
                                                int i33 = intValue4;
                                                fArr12[0] = f33;
                                                fArr12[1] = f31;
                                                float f45 = g47j96X.ezDzCv6;
                                                fArr12[2] = f45;
                                                fArr12[3] = f31;
                                                fArr12[i27] = f45;
                                                fArr12[5] = f32;
                                                fArr12[i2] = f33;
                                                fArr12[7] = f32;
                                                matrix = matrix2;
                                                if (matrix2.setPolyToPoly(fArr12, 0, fArr, 0, 4)) {
                                                    float f46 = g47j96X.f6rOkeW;
                                                    path3 = path6;
                                                    paint2 = paint3;
                                                    bvwc7mu = bvwc7mu4;
                                                    qM13DLl5f2 = qM13DLl5f4;
                                                    str9 = str12;
                                                    if (EffectDef_p54LN8d.kYyJL6z(qM13DLl5f2, path3, paint2, str9, bvwc7mu, i33, f46)) {
                                                        path3.transform(matrix);
                                                        path2 = path5;
                                                        path2.addPath(path3);
                                                    } else {
                                                        path2 = path5;
                                                    }
                                                } else {
                                                    path3 = path6;
                                                    paint2 = paint3;
                                                    bvwc7mu = bvwc7mu4;
                                                    qM13DLl5f2 = qM13DLl5f4;
                                                    str9 = str12;
                                                    path2 = path5;
                                                }
                                                arrayList9 = arrayList3;
                                                size3 = i5;
                                                matrix2 = matrix;
                                                rinpGNjq6 = qM13DLl5f2;
                                                path6 = path3;
                                                paint3 = paint2;
                                                bvwc7mu4 = bvwc7mu;
                                                path5 = path2;
                                                i23 = i24;
                                                i22 = i25;
                                                udFZ2CUi = list2;
                                                fArr11 = fArr;
                                            } else {
                                                list2 = udFZ2CUi;
                                                qM13DLl5f2 = rinpGNjq6;
                                                str9 = str10;
                                                path3 = path6;
                                                paint2 = paint3;
                                                matrix = matrix2;
                                                bvwc7mu = bvwc7mu4;
                                                path2 = path5;
                                                arrayList9 = arrayList3;
                                                size3 = i5;
                                                matrix2 = matrix;
                                                rinpGNjq6 = qM13DLl5f2;
                                                path6 = path3;
                                                paint3 = paint2;
                                                bvwc7mu4 = bvwc7mu;
                                                path5 = path2;
                                                i23 = i24;
                                                i22 = i25;
                                                udFZ2CUi = list2;
                                                fArr11 = fArr;
                                            }
                                        }
                                    }
                                }
                                list2 = udFZ2CUi;
                                i5 = size3;
                                qM13DLl5f2 = rinpGNjq6;
                                fArr = fArr11;
                                path3 = path6;
                                paint2 = paint3;
                                matrix = matrix2;
                                bvwc7mu = bvwc7mu4;
                                path2 = path5;
                                arrayList9 = arrayList3;
                                size3 = i5;
                                matrix2 = matrix;
                                rinpGNjq6 = qM13DLl5f2;
                                path6 = path3;
                                paint3 = paint2;
                                bvwc7mu4 = bvwc7mu;
                                path5 = path2;
                                i23 = i24;
                                i22 = i25;
                                udFZ2CUi = list2;
                                fArr11 = fArr;
                            }
                            path = path5;
                        }
                    }
                }
            } else {
                char c = '\r';
                Matrix matrix3 = matrix2;
                path = path5;
                QM13DLl5f qM13DLl5f5 = rinpGNjq6;
                int i34 = 0;
                while (i34 < i11) {
                    if (kyvkgun.ul9uLJUM(i34) && (charAt = str8.charAt(i34)) != '\n' && charAt != c && !EffectDef_ahYTF0COw.nxY6Wnl(charAt)) {
                        try {
                            f6rOkeW = wycap.f6rOkeW(qM13DLl5f5, i34, ((int[]) kyvkgun.ETXmI)[i34]);
                            f13 = f6rOkeW.ul9uLJUM;
                            f14 = f6rOkeW.whjgU;
                            f15 = f6rOkeW.f6rOkeW;
                            f16 = f6rOkeW.ezDzCv6;
                            cxyMMlU = UgSSdblux[i34];
                            ezDzCv6 = cxyMMlU.ezDzCv6();
                            i4 = i11;
                            f17 = cxyMMlU.ezDzCv6;
                            f18 = cxyMMlU.whjgU;
                            f19 = cxyMMlU.pCMOplmOO;
                            f20 = cxyMMlU.ul9uLJUM;
                        } catch (Exception unused3) {
                        }
                        if (ezDzCv6) {
                            Matrix matrix4 = matrix3;
                            f11 = f25;
                            f12 = f26;
                            if (cxyMMlU.f6rOkeW >= 0.5f && f20 >= 0.01f && f19 >= 0.01f) {
                                float f47 = f16 - f15;
                                if (f47 >= 0.1f) {
                                    float f48 = (f47 / 2.0f) + f15;
                                    float f49 = f13 - f14;
                                    float f50 = (f49 / 2.0f) + f14;
                                    if (cxyMMlU.whjgU()) {
                                        pv pvVar4 = ccO9W.f6rOkeW;
                                        float f51 = fArr2[i34];
                                        float f52 = fArr3[i34];
                                        if (ccO9W.l844Z(cxyMMlU, f47, f49, f11 + f51 + f18, f12 + f52 + f17, fArr11, f48 - f51, f50 - f52)) {
                                            fArr12[0] = f15;
                                            fArr12[1] = f14;
                                            fArr12[2] = f16;
                                            fArr12[3] = f14;
                                            fArr12[4] = f16;
                                            fArr12[5] = f13;
                                            fArr12[i2] = f15;
                                            fArr12[7] = f13;
                                            matrix3 = matrix4;
                                            if (matrix4.setPolyToPoly(fArr12, 0, fArr11, 0, 4) && EffectDef_p54LN8d.kYyJL6z(qM13DLl5f5, path6, paint3, str8, ADIKda, i34, f6rOkeW.f6rOkeW)) {
                                                path6.transform(matrix3);
                                                path.addPath(path6);
                                            }
                                        } else {
                                            matrix3 = matrix4;
                                        }
                                    } else {
                                        matrix3 = matrix4;
                                        matrix3.setTranslate(-fArr2[i34], -fArr3[i34]);
                                        matrix3.postScale(f20 / 100.0f, f19 / 100.0f);
                                        matrix3.postRotate(cxyMMlU.l844Z);
                                        matrix3.postTranslate(fArr2[i34] + f11 + f18, fArr3[i34] + f12 + f17);
                                        qM13DLl5f = qM13DLl5f5;
                                        if (EffectDef_p54LN8d.kYyJL6z(qM13DLl5f5, path6, paint3, str8, ADIKda, i34, f6rOkeW.f6rOkeW)) {
                                            path6.transform(matrix3);
                                            path.addPath(path6);
                                        }
                                        i34++;
                                        f25 = f11;
                                        f26 = f12;
                                        qM13DLl5f5 = qM13DLl5f;
                                        i11 = i4;
                                        c = '\r';
                                    }
                                }
                            }
                            qM13DLl5f = qM13DLl5f5;
                            matrix3 = matrix4;
                            i34++;
                            f25 = f11;
                            f26 = f12;
                            qM13DLl5f5 = qM13DLl5f;
                            i11 = i4;
                            c = '\r';
                        } else {
                            f11 = f25;
                            f12 = f26;
                            matrix3.setTranslate(f11, f12);
                            if (EffectDef_p54LN8d.kYyJL6z(qM13DLl5f5, path6, paint3, str8, ADIKda, i34, f6rOkeW.f6rOkeW)) {
                                path6.transform(matrix3);
                                path.addPath(path6);
                            }
                        }
                        qM13DLl5f = qM13DLl5f5;
                        i34++;
                        f25 = f11;
                        f26 = f12;
                        qM13DLl5f5 = qM13DLl5f;
                        i11 = i4;
                        c = '\r';
                    }
                    i4 = i11;
                    qM13DLl5f = qM13DLl5f5;
                    f11 = f25;
                    f12 = f26;
                    i34++;
                    f25 = f11;
                    f26 = f12;
                    qM13DLl5f5 = qM13DLl5f;
                    i11 = i4;
                    c = '\r';
                }
            }
            f4 = f25;
            UI_f7 = f26;
        } else {
            f2 = f22;
            f3 = f23;
            Paint paint4 = nccOKIk2y;
            f4 = f;
            path = path4;
            boolean z2 = true;
            String str13 = str;
            f5 = 2.75f;
            f6 = TimelineKeyframeEngine.ezDzCv6;
            i2 = 6;
            UI_f7 = O6GpiiET;
            Path path7 = new Path();
            int i35 = 0;
            while (i35 < Ads_i8) {
                Paint paint5 = paint4;
                int HFMOOd6dn3 = rinpGNjq6.HFMOOd6dn(i35);
                String str14 = str13;
                int ezDzCv62 = k7lr2i.ezDzCv6(i35, z2);
                if (ezDzCv62 > HFMOOd6dn3) {
                    path7.rewind();
                    paint5.getTextPath(str14, HFMOOd6dn3, ezDzCv62, rinpGNjq6.l844Z(i35) + f4, XVlhE5l1x.f6rOkeW(rinpGNjq6, i35) + UI_f7, path7);
                    paint4 = paint5;
                    str13 = str14;
                    path.addPath(path7);
                } else {
                    paint4 = paint5;
                    str13 = str14;
                }
                i35++;
                z2 = true;
            }
        }
        if (!path.isEmpty()) {
            f8 = ynf4kkn3.whjgU * f5;
            try {
                list = GLRender_Nah0nt.wDcZsq(new OEaAD(path)).f6rOkeW;
            } catch (Throwable unused4) {
            }
        }
        return r22;
        list = r22;
        if (list != null) {
            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f8 / 400.0f, 0.1f, 1.5f);
            arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
            for (TIe1hOChq tIe1hOChq : list) {
                tIe1hOChq.getClass();
                List list5 = tIe1hOChq.f6rOkeW;
                int size4 = list5.size();
                if (tIe1hOChq.whjgU) {
                    i3 = i;
                    if (size4 >= i3 && j8bBm6Bc > f6) {
                        if (!list5.isEmpty()) {
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                if (((VlqFMIt) it2.next()).HFMOOd6dn != null) {
                                    break;
                                }
                            }
                        }
                        int whjgU2 = tIe1hOChq.whjgU();
                        ArrayList arrayList11 = new ArrayList(whjgU2);
                        for (int i36 = 0; i36 < whjgU2; i36++) {
                            arrayList11.add(EffectDef_mkhcLAB.JDp16(tIe1hOChq, i36));
                        }
                        float[] fArr13 = new float[arrayList11.size() * 12];
                        int size5 = arrayList11.size();
                        int i37 = 0;
                        int i38 = 0;
                        while (i38 < size5) {
                            Object obj8 = arrayList11.get(i38);
                            i38++;
                            SEssj sEssj = (SEssj) obj8;
                            int i39 = 0;
                            int i40 = i2;
                            while (i39 < i40) {
                                float f53 = i39 / 6.0f;
                                int i41 = i37 + 1;
                                fArr13[i37] = sEssj.HFMOOd6dn(f53);
                                i37 += 2;
                                fArr13[i41] = sEssj.pCMOplmOO(f53);
                                i39++;
                                i40 = 6;
                            }
                            i2 = i40;
                        }
                        List<SEssj> nxY6Wnl = Graphics_yhKfRoIU.nxY6Wnl(j8bBm6Bc, fArr13);
                        if (!nxY6Wnl.isEmpty() && nxY6Wnl.size() < size4) {
                            if (!nxY6Wnl.isEmpty()) {
                                for (SEssj sEssj2 : nxY6Wnl) {
                                    if (Math.abs(sEssj2.f6rOkeW) <= Float.MAX_VALUE && Math.abs(sEssj2.whjgU) <= Float.MAX_VALUE && Math.abs(sEssj2.ezDzCv6) <= Float.MAX_VALUE && Math.abs(sEssj2.ul9uLJUM) <= Float.MAX_VALUE && Math.abs(sEssj2.l844Z) <= Float.MAX_VALUE && Math.abs(sEssj2.UgSSdblux) <= Float.MAX_VALUE && Math.abs(sEssj2.HFMOOd6dn) <= Float.MAX_VALUE && Math.abs(sEssj2.pCMOplmOO) <= Float.MAX_VALUE) {
                                    }
                                }
                            }
                            tIe1hOChq = EffectDef_mkhcLAB.BeCsUfuE(nxY6Wnl, true);
                        }
                    }
                } else {
                    i3 = i;
                }
                arrayList2.add(tIe1hOChq);
                i = i3;
                i2 = 6;
            }
        } else {
            float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f8 / 500.0f, 0.05f, 1.0f);
            arrayList2 = new ArrayList();
            PathMeasure pathMeasure = new PathMeasure(path, false);
            Path path8 = new Path();
            while (true) {
                float length2 = pathMeasure.getLength();
                if (length2 > f6) {
                    path8.rewind();
                    Ads_f9 = f6;
                    if (pathMeasure.getSegment(Ads_f9, length2, path8, true)) {
                        float[] approximate = path8.approximate(j8bBm6Bc2 / 4.0f);
                        approximate.getClass();
                        int length3 = (approximate.length / 3) * 2;
                        float[] fArr14 = new float[length3];
                        int length4 = approximate.length / 3;
                        for (int i42 = 0; i42 < length4; i42++) {
                            int i43 = i42 * 2;
                            int i44 = i42 * 3;
                            fArr14[i43] = approximate[i44 + 1];
                            fArr14[i43 + 1] = approximate[i44 + 2];
                        }
                        if (length3 >= 6) {
                            List nxY6Wnl2 = Graphics_yhKfRoIU.nxY6Wnl(j8bBm6Bc2, fArr14);
                            if (!nxY6Wnl2.isEmpty()) {
                                arrayList2.add(EffectDef_mkhcLAB.BeCsUfuE(nxY6Wnl2, true));
                            }
                        }
                        if (!pathMeasure.nextContour()) {
                            f6 = Ads_f9;
                        }
                    }
                } else {
                    Ads_f9 = f6;
                }
                if (!pathMeasure.nextContour()) {
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new HpA4EkJv((List) arrayList2, etFoia.NON_ZERO, true, oq9Xze3p.w1oFEcp8(Float.valueOf(f4), Float.valueOf(UI_f7), Float.valueOf(f2), Float.valueOf(f3)));
        }
        return r22;
    }
}
