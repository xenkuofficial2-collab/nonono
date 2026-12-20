package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class wCoRN implements INDktqpx {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public Object ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public Object VqSO4Lt;
    public Object qLct9R1Ik;
    public Object rj2oTU;
    public Object wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, wCoRN] */
    public wCoRN(ArrayList arrayList, ArrayList arrayList2, int[] iArr, Map map, ArrayList arrayList3, Set set) {
        ?? obj = new Object();
        obj.AAWjF6fH = iArr;
        obj.QVd7WzeM = map;
        obj.ETXmI = BVWVeKmIb.VlVBNV4cW(arrayList2);
        int i = 10;
        obj.yzolvGg = new float[arrayList.size() * 10];
        obj.LyrUgTu = new float[arrayList.size() * 16];
        obj.wZgCypW = new float[arrayList.size() * 16];
        int size = arrayList3.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Number) ((DataModel_yluye) arrayList3.get(i2)).ADIKda).intValue();
        }
        obj.K9OlLG = iArr2;
        obj.VqSO4Lt = new float[arrayList3.size() * 16];
        int size2 = arrayList.size();
        String[] strArr = new String[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            strArr[i3] = set.contains(Integer.valueOf(i3)) ? String.valueOf(i3) : null;
        }
        obj.qLct9R1Ik = strArr;
        int size3 = arrayList.size();
        boolean[] zArr = new boolean[size3];
        for (int i4 = 0; i4 < size3; i4++) {
            zArr[i4] = ((Gs0LuPN) arrayList.get(i4)).f6rOkeW.containsKey("matrix");
        }
        obj.rj2oTU = zArr;
        int[] iArr3 = (int[]) obj.ETXmI;
        int length = iArr3.length;
        int i5 = 0;
        wCoRN wcorn = obj;
        while (i5 < length) {
            int i6 = iArr3[i5];
            Gs0LuPN gs0LuPN = (Gs0LuPN) arrayList.get(i6);
            int i7 = i6 * 10;
            ((float[]) wcorn.yzolvGg)[i7 + 6] = 1.0f;
            for (int Ads_i8 = 7; Ads_i8 < i; Ads_i8++) {
                ((float[]) wcorn.yzolvGg)[i7 + Ads_i8] = 1.0f;
            }
            f6rOkeW(gs0LuPN, wcorn, i6, "translation", 0, 3);
            wCoRN wcorn2 = this;
            f6rOkeW(gs0LuPN, wcorn2, i6, "rotation", 3, 4);
            f6rOkeW(gs0LuPN, wcorn2, i6, "scale", 7, 3);
            int UI_i9 = i6 * 16;
            vgE25n5N.vm8bbaTX(UI_i9, 12, Timeline_t78RT.vnhhF08tq(gs0LuPN, LQieKsISC.ADIKda), (float[]) wcorn2.LyrUgTu);
            int i10 = ((int[]) wcorn2.AAWjF6fH)[i6];
            if (i10 >= 0) {
                float[] fArr = (float[]) wcorn2.wZgCypW;
                int i11 = i10 * 16;
                float[] fArr2 = (float[]) wcorn2.LyrUgTu;
                fArr.getClass();
                fArr2.getClass();
                int i12 = 0;
                while (true) {
                    int i13 = 4;
                    if (i12 >= 4) {
                        break;
                    }
                    int i14 = 0;
                    while (i14 < i13) {
                        float[] fArr3 = fArr;
                        double d = 0.0d;
                        int i15 = 0;
                        while (i15 < i13) {
                            d += fArr3[H6OWkXZ5h.l844Z(i15, i13, i11, i14)] * fArr2[H6OWkXZ5h.l844Z(i12, i13, UI_i9, i15)];
                            i15++;
                            fArr2 = fArr2;
                            i13 = 4;
                        }
                        fArr3[H6OWkXZ5h.l844Z(i12, i13, UI_i9, i14)] = (float) d;
                        i14++;
                        fArr2 = fArr2;
                        fArr = fArr3;
                    }
                    i12++;
                }
            } else {
                vgE25n5N.A05T2PMh((float[]) wcorn2.LyrUgTu, (float[]) wcorn2.wZgCypW, UI_i9, UI_i9, UI_i9 + 16);
            }
            i5++;
            i = 10;
            wcorn = wcorn2;
        }
        int size4 = arrayList3.size();
        int i16 = 0;
        int i17 = 0;
        while (i16 < size4) {
            Object obj2 = arrayList3.get(i16);
            i16++;
            int i18 = i17 + 1;
            if (i17 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            vgE25n5N.vm8bbaTX(i17 * 16, 12, (float[]) ((DataModel_yluye) obj2).AAWjF6fH, (float[]) wcorn.VqSO4Lt);
            i17 = i18;
        }
        Iterator it = ((Map) wcorn.QVd7WzeM).values().iterator();
        while (it.hasNext()) {
            for (tjYvOs tjyvos : (List) it.next()) {
                int size5 = arrayList.size();
                int i19 = tjyvos.f6rOkeW;
                if (i19 < 0 || i19 >= size5 || ((Gs0LuPN) arrayList.get(i19)).f6rOkeW.containsKey("matrix")) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    throw null;
                }
            }
        }
    }

    public static void ETXmI(ZKvxV zKvxV, ZKvxV zKvxV2, WPeoRG wPeoRG) {
        if ((zKvxV instanceof pGtTvCWjs) && (zKvxV2 instanceof pGtTvCWjs)) {
            wPeoRG.getClass();
            ((pGtTvCWjs) zKvxV2).ADIKda(wPeoRG);
            if (wPeoRG.v1apS) {
                t4i8nQeR.ezDzCv6(wPeoRG);
                return;
            } else {
                wPeoRG.qLct9R1Ik = true;
                return;
            }
        }
        if (!(wPeoRG instanceof Kz49Qj5EW)) {
            C7CkTP.whjgU("Unknown Modifier.Node type");
            return;
        }
        Kz49Qj5EW kz49Qj5EW = (Kz49Qj5EW) wPeoRG;
        if (kz49Qj5EW.v1apS) {
            kz49Qj5EW.tDwmhV29();
        }
        kz49Qj5EW.LjzdkTaiR = zKvxV2;
        kz49Qj5EW.QVd7WzeM = t4i8nQeR.ul9uLJUM(zKvxV2);
        if (kz49Qj5EW.v1apS) {
            kz49Qj5EW.SVzd8(false);
        }
        if (wPeoRG.v1apS) {
            t4i8nQeR.ezDzCv6(wPeoRG);
        } else {
            wPeoRG.qLct9R1Ik = true;
        }
    }

    public static WPeoRG HFMOOd6dn(WPeoRG wPeoRG) {
        boolean Ads_z = wPeoRG.v1apS;
        if (Ads_z) {
            MnV6U717 mnV6U717 = t4i8nQeR.f6rOkeW;
            if (!Ads_z) {
                C7CkTP.whjgU("autoInvalidateRemovedNode called on unattached node");
            }
            t4i8nQeR.f6rOkeW(wPeoRG, -1, 2);
            wPeoRG.mGCpGuKJ();
            wPeoRG.f8UnRI8();
        }
        WPeoRG wPeoRG2 = wPeoRG.LyrUgTu;
        WPeoRG wPeoRG3 = wPeoRG.yzolvGg;
        if (wPeoRG2 != null) {
            wPeoRG2.yzolvGg = wPeoRG3;
            wPeoRG.LyrUgTu = null;
        }
        if (wPeoRG3 != null) {
            wPeoRG3.LyrUgTu = wPeoRG2;
            wPeoRG.yzolvGg = null;
        }
        wPeoRG3.getClass();
        return wPeoRG3;
    }

    public static WPeoRG UgSSdblux(ZKvxV zKvxV, WPeoRG wPeoRG) {
        WPeoRG wPeoRG2;
        if (zKvxV instanceof pGtTvCWjs) {
            wPeoRG2 = ((pGtTvCWjs) zKvxV).pCMOplmOO();
            wPeoRG2.QVd7WzeM = t4i8nQeR.UgSSdblux(wPeoRG2);
        } else {
            Kz49Qj5EW kz49Qj5EW = new Kz49Qj5EW();
            kz49Qj5EW.QVd7WzeM = t4i8nQeR.ul9uLJUM(zKvxV);
            kz49Qj5EW.LjzdkTaiR = zKvxV;
            kz49Qj5EW.u7AVZt5 = new HashSet();
            wPeoRG2 = kz49Qj5EW;
        }
        if (wPeoRG2.v1apS) {
            C7CkTP.whjgU("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        wPeoRG2.VqSO4Lt = true;
        WPeoRG wPeoRG3 = wPeoRG.LyrUgTu;
        if (wPeoRG3 != null) {
            wPeoRG3.yzolvGg = wPeoRG2;
            wPeoRG2.LyrUgTu = wPeoRG3;
        }
        wPeoRG.LyrUgTu = wPeoRG2;
        wPeoRG2.yzolvGg = wPeoRG;
        return wPeoRG2;
    }

    public static final void f6rOkeW(Gs0LuPN gs0LuPN, wCoRN wcorn, int i, String str, int i2, int i3) {
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu(str);
        if (LyrUgTu == null) {
            return;
        }
        if (LyrUgTu.f6rOkeW.size() != i3) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            ((float[]) wcorn.yzolvGg)[H6OWkXZ5h.l844Z(i, 10, i2, i4)] = (float) LyrUgTu.whjgU(i4);
        }
    }

    public static final void whjgU(wCoRN wcorn, WPeoRG wPeoRG, S5IhT s5IhT) {
        for (WPeoRG wPeoRG2 = wPeoRG.yzolvGg; wPeoRG2 != null; wPeoRG2 = wPeoRG2.yzolvGg) {
            if (wPeoRG2 == ((SbqFAGDbQ) wcorn.QVd7WzeM)) {
                MKA2OqNGg O6GpiiET = ((MKA2OqNGg) wcorn.AAWjF6fH).O6GpiiET();
                s5IhT.u7AVZt5 = O6GpiiET != null ? (EK2o2) O6GpiiET.HyZdy.ETXmI : null;
                wcorn.yzolvGg = s5IhT;
                return;
            } else {
                if ((wPeoRG2.QVd7WzeM & 2) != 0) {
                    return;
                }
                wPeoRG2.pKfbhz1(s5IhT);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0193, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0198, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01a2, code lost:
    
        if (r14 <= r7) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a4, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a6, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b2, code lost:
    
        if (r0.ul9uLJUM(r14 - 1, r27 - 1) == false) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b4, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01bf, code lost:
    
        EffectDef_r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01c3, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c5, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c7, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c9, code lost:
    
        if (r11 > r3) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01cf, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d1, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0266, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01bb, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0196, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x018f, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x017d, code lost:
    
        r11 = EffectDef_r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0170, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x017b, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x026c, code lost:
    
        r3 = r3 + 1;
        r12 = EffectDef_r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0156, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d2, code lost:
    
        if (r16[(r11 + 1) + r17] > r16[(r25 - 1) + r17]) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014c, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0152, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0154, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0158, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0159, code lost:
    
        if (r13 > r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x015b, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x015d, code lost:
    
        if (r13 == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015f, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x016d, code lost:
    
        if (EffectDef_r20[(r13 + 1) + r17] >= EffectDef_r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0172, code lost:
    
        r11 = EffectDef_r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0184, code lost:
    
        r22 = r10 - ((UI_r6 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018a, code lost:
    
        if (r3 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018c, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0191, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AAWjF6fH(int i, vu2EyTO vu2eyto, vu2EyTO vu2eyto2, WPeoRG wPeoRG, boolean Ads_z) {
        int i2;
        vu2EyTO vu2eyto3;
        vu2EyTO vu2eyto4;
        int i3;
        int[] iArr;
        int[] iArr2;
        char c;
        char c2;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        MediaCodec_y3BpuEPd y3bpuepd = (MediaCodec_y3BpuEPd) this.rj2oTU;
        if (y3bpuepd == null) {
            i2 = i;
            vu2eyto3 = vu2eyto;
            vu2eyto4 = vu2eyto2;
            y3bpuepd = new MediaCodec_y3BpuEPd(this, wPeoRG, i2, vu2eyto3, vu2eyto4, Ads_z);
            this.rj2oTU = y3bpuepd;
        } else {
            i2 = i;
            vu2eyto3 = vu2eyto;
            vu2eyto4 = vu2eyto2;
            y3bpuepd.QVd7WzeM = wPeoRG;
            y3bpuepd.AAWjF6fH = i2;
            y3bpuepd.ETXmI = vu2eyto3;
            y3bpuepd.yzolvGg = vu2eyto4;
            y3bpuepd.ADIKda = Ads_z;
        }
        wCoRN wcorn = (wCoRN) y3bpuepd.LyrUgTu;
        int UI_i9 = vu2eyto3.QVd7WzeM - i2;
        int i10 = vu2eyto4.QVd7WzeM - i2;
        char c3 = 2;
        int i11 = ((UI_i9 + i10) + 1) / 2;
        lPmhInb lpmhinb = new lPmhInb(i11 * 3);
        lPmhInb lpmhinb2 = new lPmhInb(i11 * 4);
        int i12 = 0;
        lpmhinb2.UgSSdblux(0, UI_i9, 0, i10);
        int i13 = (i11 * 2) + 1;
        int[] iArr3 = new int[i13];
        int[] iArr4 = new int[i13];
        int[] iArr5 = new int[5];
        while (true) {
            int i14 = lpmhinb2.ezDzCv6;
            if (i14 == 0) {
                break;
            }
            char c4 = c3;
            int[] iArr6 = lpmhinb2.whjgU;
            int i15 = i12;
            int i16 = i14 - 1;
            lpmhinb2.ezDzCv6 = i16;
            int i17 = iArr6[i16];
            int i18 = i14 - 2;
            lpmhinb2.ezDzCv6 = i18;
            int i19 = iArr6[i18];
            int i20 = i14 - 3;
            lpmhinb2.ezDzCv6 = i20;
            int DataModel_i21 = iArr6[i20];
            int i22 = i14 - 4;
            lpmhinb2.ezDzCv6 = i22;
            int i23 = iArr6[i22];
            int i24 = DataModel_i21 - i23;
            int i25 = i13;
            int i26 = i17 - i19;
            int[] iArr7 = iArr3;
            if (i24 >= 1 && i26 >= 1) {
                int i27 = 1;
                int i28 = ((i24 + i26) + 1) / 2;
                int i29 = i25 / 2;
                int i30 = i29 + 1;
                iArr7[i30] = i23;
                iArr4[i30] = DataModel_i21;
                int i31 = i15;
                while (i31 < i28) {
                    int i32 = i24 - i26;
                    int i33 = i28;
                    iArr = iArr4;
                    int i34 = -i31;
                    int i35 = (Math.abs(i32) & 1) == i27 ? 1 : i15;
                    int i36 = i34;
                    while (true) {
                        if (i36 > i31) {
                            break;
                        }
                        if (i36 != i34) {
                            if (i36 != i31) {
                                i4 = i36;
                                iArr2 = iArr5;
                            } else {
                                i4 = i36;
                                iArr2 = iArr5;
                            }
                            i5 = iArr7[(i4 - 1) + i29];
                            i6 = i5 + 1;
                            int i37 = ((i6 - i23) + i19) - i4;
                            int i38 = i37 - ((i31 == 0 ? 1 : i15) & (i6 != i5 ? 1 : i15));
                            int i39 = i5;
                            i7 = i37;
                            while (i6 < DataModel_i21 && i7 < i17 && y3bpuepd.ul9uLJUM(i6, i7)) {
                                i6++;
                                i7++;
                            }
                            iArr7[i29 + i4] = i6;
                            if (i35 == 0) {
                                int i40 = i7;
                                int i41 = i32 - i4;
                                Ads_i8 = i24;
                                if (i41 >= i34 + 1 && i41 <= i31 - 1 && iArr[i29 + i41] <= i6) {
                                    iArr2[i15] = i39;
                                    iArr2[1] = i38;
                                    iArr2[c4] = i6;
                                    iArr2[3] = i40;
                                    iArr2[4] = i15;
                                    c = 1;
                                    break;
                                }
                            } else {
                                Ads_i8 = i24;
                            }
                            i36 = i4 + 2;
                            iArr5 = iArr2;
                            i24 = Ads_i8;
                        } else {
                            i4 = i36;
                            iArr2 = iArr5;
                        }
                        i5 = iArr7[i4 + 1 + i29];
                        i6 = i5;
                        int i372 = ((i6 - i23) + i19) - i4;
                        int i382 = i372 - ((i31 == 0 ? 1 : i15) & (i6 != i5 ? 1 : i15));
                        int i392 = i5;
                        i7 = i372;
                        while (i6 < DataModel_i21) {
                            i6++;
                            i7++;
                        }
                        iArr7[i29 + i4] = i6;
                        if (i35 == 0) {
                        }
                        i36 = i4 + 2;
                        iArr5 = iArr2;
                        i24 = Ads_i8;
                    }
                    if (Math.min(iArr2[c4] - iArr2[i15], iArr2[3] - iArr2[c]) > 0) {
                        int i42 = iArr2[i15];
                        int i43 = iArr2[c];
                        int i44 = iArr2[3] - i43;
                        int i45 = iArr2[c4] - i42;
                        if (i44 != i45) {
                            i45 = Math.min(i45, i44);
                            int i46 = iArr2[4];
                            int i47 = i46 != 0 ? 1 : i15;
                            int i48 = iArr2[3];
                            c2 = 1;
                            int i49 = iArr2[1];
                            int i50 = i48 - i49;
                            int DataModel_i51 = iArr2[c4];
                            int UI_i52 = iArr2[i15];
                            int i53 = i42 + (((i50 > DataModel_i51 - UI_i52 ? 1 : i15) | i47) ^ 1);
                            i43 += (((i48 - i49 > DataModel_i51 - UI_i52 ? 1 : i15) ^ 1) | (i46 != 0 ? 1 : i15)) ^ 1;
                            i42 = i53;
                        } else {
                            c2 = 1;
                        }
                        lpmhinb.l844Z(i42, i43, i45);
                    } else {
                        c2 = c;
                    }
                    lpmhinb2.UgSSdblux(i23, iArr2[i15], i19, iArr2[c2]);
                    lpmhinb2.UgSSdblux(iArr2[c4], DataModel_i21, iArr2[3], i17);
                    c3 = c4;
                    i12 = i15;
                    i13 = i25;
                    iArr3 = iArr7;
                    iArr4 = iArr;
                    iArr5 = iArr2;
                }
            }
            iArr = iArr4;
            iArr2 = iArr5;
            c3 = c4;
            i12 = i15;
            i13 = i25;
            iArr3 = iArr7;
            iArr4 = iArr;
            iArr5 = iArr2;
        }
        int i54 = i12;
        int i55 = lpmhinb.ezDzCv6;
        if (i55 % 3 != 0) {
            C7CkTP.whjgU("Array size not a multiple Ads_of 3");
        }
        if (i55 > 3) {
            i3 = i54;
            lpmhinb.HFMOOd6dn(i3, i55 - 3);
        } else {
            i3 = i54;
        }
        lpmhinb.l844Z(UI_i9, i10, i3);
        int i56 = i3;
        int i57 = i56;
        int i58 = i57;
        while (i56 < lpmhinb.ezDzCv6) {
            int[] iArr8 = lpmhinb.whjgU;
            int i59 = iArr8[i56];
            int i60 = iArr8[i56 + 2];
            int i61 = i59 - i60;
            int i62 = iArr8[i56 + 1] - i60;
            i56 += 3;
            while (i57 < i61) {
                WPeoRG wPeoRG2 = ((WPeoRG) y3bpuepd.QVd7WzeM).LyrUgTu;
                wPeoRG2.getClass();
                if ((wPeoRG2.QVd7WzeM & 2) != 0) {
                    S5IhT s5IhT = wPeoRG2.K9OlLG;
                    s5IhT.getClass();
                    S5IhT s5IhT2 = s5IhT.u7AVZt5;
                    S5IhT s5IhT3 = s5IhT.kYyJL6z;
                    s5IhT3.getClass();
                    if (s5IhT2 != null) {
                        s5IhT2.kYyJL6z = s5IhT3;
                    }
                    s5IhT3.u7AVZt5 = s5IhT2;
                    whjgU(wcorn, (WPeoRG) y3bpuepd.QVd7WzeM, s5IhT3);
                }
                y3bpuepd.QVd7WzeM = HFMOOd6dn(wPeoRG2);
                i57++;
            }
            while (i58 < i62) {
                WPeoRG UgSSdblux = UgSSdblux((ZKvxV) ((vu2EyTO) y3bpuepd.yzolvGg).ADIKda[y3bpuepd.AAWjF6fH + i58], (WPeoRG) y3bpuepd.QVd7WzeM);
                y3bpuepd.QVd7WzeM = UgSSdblux;
                if (y3bpuepd.ADIKda) {
                    WPeoRG wPeoRG3 = UgSSdblux.LyrUgTu;
                    wPeoRG3.getClass();
                    S5IhT s5IhT4 = wPeoRG3.K9OlLG;
                    s5IhT4.getClass();
                    iYGErAw52 BeCsUfuE = EffectDef_ts0.BeCsUfuE((WPeoRG) y3bpuepd.QVd7WzeM);
                    if (BeCsUfuE != null) {
                        dp4u2xsIm dp4u2xsim = new dp4u2xsIm((MKA2OqNGg) wcorn.AAWjF6fH, BeCsUfuE);
                        ((WPeoRG) y3bpuepd.QVd7WzeM).pKfbhz1(dp4u2xsim);
                        whjgU(wcorn, (WPeoRG) y3bpuepd.QVd7WzeM, dp4u2xsim);
                        dp4u2xsim.u7AVZt5 = s5IhT4.u7AVZt5;
                        dp4u2xsim.kYyJL6z = s5IhT4;
                        s5IhT4.u7AVZt5 = dp4u2xsim;
                    } else {
                        ((WPeoRG) y3bpuepd.QVd7WzeM).pKfbhz1(s5IhT4);
                    }
                    ((WPeoRG) y3bpuepd.QVd7WzeM).s58UT5AXy();
                    ((WPeoRG) y3bpuepd.QVd7WzeM).WAs82OgJ();
                    WPeoRG wPeoRG4 = (WPeoRG) y3bpuepd.QVd7WzeM;
                    MnV6U717 mnV6U717 = t4i8nQeR.f6rOkeW;
                    if (!wPeoRG4.v1apS) {
                        C7CkTP.whjgU("autoInvalidateInsertedNode called on unattached node");
                    }
                    t4i8nQeR.f6rOkeW(wPeoRG4, -1, 1);
                } else {
                    UgSSdblux.VqSO4Lt = true;
                }
                i58++;
            }
            while (true) {
                int i63 = i60 - 1;
                if (i60 > 0) {
                    WPeoRG wPeoRG5 = ((WPeoRG) y3bpuepd.QVd7WzeM).LyrUgTu;
                    wPeoRG5.getClass();
                    y3bpuepd.QVd7WzeM = wPeoRG5;
                    vu2EyTO vu2eyto5 = (vu2EyTO) y3bpuepd.ETXmI;
                    int i64 = y3bpuepd.AAWjF6fH;
                    ZKvxV zKvxV = (ZKvxV) vu2eyto5.ADIKda[i64 + i57];
                    ZKvxV zKvxV2 = (ZKvxV) ((vu2EyTO) y3bpuepd.yzolvGg).ADIKda[i64 + i58];
                    if (!EffectDef_kpF3wsvz.efpUr(zKvxV, zKvxV2)) {
                        ETXmI(zKvxV, zKvxV2, (WPeoRG) y3bpuepd.QVd7WzeM);
                    }
                    i57++;
                    i58++;
                    i60 = i63;
                }
            }
        }
        int i65 = i3;
        for (WPeoRG wPeoRG6 = ((ZIqgK) this.LyrUgTu).yzolvGg; wPeoRG6 != null && wPeoRG6 != ((SbqFAGDbQ) this.QVd7WzeM); wPeoRG6 = wPeoRG6.yzolvGg) {
            i65 |= wPeoRG6.QVd7WzeM;
            wPeoRG6.ETXmI = i65;
        }
    }

    public void ADIKda() {
        for (WPeoRG wPeoRG = (WPeoRG) this.wZgCypW; wPeoRG != null; wPeoRG = wPeoRG.LyrUgTu) {
            wPeoRG.WAs82OgJ();
            if (wPeoRG.VqSO4Lt) {
                MnV6U717 mnV6U717 = t4i8nQeR.f6rOkeW;
                if (!wPeoRG.v1apS) {
                    C7CkTP.whjgU("autoInvalidateInsertedNode called on unattached node");
                }
                t4i8nQeR.f6rOkeW(wPeoRG, -1, 1);
            }
            if (wPeoRG.qLct9R1Ik) {
                t4i8nQeR.ezDzCv6(wPeoRG);
            }
            wPeoRG.VqSO4Lt = false;
            wPeoRG.qLct9R1Ik = false;
        }
    }

    public void QVd7WzeM() {
        dp4u2xsIm dp4u2xsim;
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) this.AAWjF6fH;
        S5IhT s5IhT = (EK2o2) this.ETXmI;
        for (WPeoRG wPeoRG = ((ZIqgK) this.LyrUgTu).yzolvGg; wPeoRG != null; wPeoRG = wPeoRG.yzolvGg) {
            iYGErAw52 BeCsUfuE = EffectDef_ts0.BeCsUfuE(wPeoRG);
            if (BeCsUfuE != null) {
                S5IhT s5IhT2 = wPeoRG.K9OlLG;
                if (s5IhT2 != null) {
                    dp4u2xsIm dp4u2xsim2 = (dp4u2xsIm) s5IhT2;
                    iYGErAw52 iygeraw52 = dp4u2xsim2.A05T2PMh;
                    dp4u2xsim2.XONlhL95(BeCsUfuE);
                    dp4u2xsim = dp4u2xsim2;
                    if (iygeraw52 != wPeoRG) {
                        BRiN4vv bRiN4vv = dp4u2xsim2.udFZ2CUi;
                        dp4u2xsim = dp4u2xsim2;
                        if (bRiN4vv != null) {
                            ((c4e4WJvLo) bRiN4vv).ezDzCv6();
                            dp4u2xsim = dp4u2xsim2;
                        }
                    }
                } else {
                    dp4u2xsIm dp4u2xsim3 = new dp4u2xsIm(mKA2OqNGg, BeCsUfuE);
                    wPeoRG.pKfbhz1(dp4u2xsim3);
                    dp4u2xsim = dp4u2xsim3;
                }
                s5IhT.u7AVZt5 = dp4u2xsim;
                dp4u2xsim.kYyJL6z = s5IhT;
                s5IhT = dp4u2xsim;
            } else {
                wPeoRG.pKfbhz1(s5IhT);
            }
        }
        MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
        s5IhT.u7AVZt5 = O6GpiiET != null ? (EK2o2) O6GpiiET.HyZdy.ETXmI : null;
        this.yzolvGg = s5IhT;
    }

    @Override // defpackage.INDktqpx
    public Object ezDzCv6() {
        Object ezDzCv6 = ((VEpzW) this.AAWjF6fH).ezDzCv6();
        int i = 18;
        VEpzW vEpzW = new VEpzW(new Ads_rg0(i, (N8df0) this.QVd7WzeM));
        Object ezDzCv62 = ((VEpzW) this.ETXmI).ezDzCv6();
        Object ezDzCv63 = ((VEpzW) this.yzolvGg).ezDzCv6();
        N25g76bub n25g76bub = (N25g76bub) ((VEpzW) this.LyrUgTu).ezDzCv6();
        Object ezDzCv64 = ((VEpzW) this.wZgCypW).ezDzCv6();
        Object ezDzCv65 = ((VEpzW) this.K9OlLG).ezDzCv6();
        Object ezDzCv66 = ((VEpzW) this.VqSO4Lt).ezDzCv6();
        yNOWUvCA ynowuvca = (yNOWUvCA) ezDzCv63;
        return new cqCa4kJ((l9r0jK) ezDzCv6, vEpzW, (gqQv0) ezDzCv62, ynowuvca, n25g76bub, (SKWcI1I) ezDzCv65, new VEpzW(new Ads_rg0(i, (VEpzW) this.qLct9R1Ik)), (NmlOR8) ((VEpzW) this.rj2oTU).ezDzCv6());
    }

    public kaS2GEz l844Z() {
        String str = ((String) this.AAWjF6fH) == null ? " transportName" : "";
        if (((ArnLv) this.LyrUgTu) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.wZgCypW) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.K9OlLG) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.VqSO4Lt) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new kaS2GEz((String) this.AAWjF6fH, (Integer) this.ETXmI, (ArnLv) this.LyrUgTu, ((Long) this.wZgCypW).longValue(), ((Long) this.K9OlLG).longValue(), (HashMap) this.VqSO4Lt, (Integer) this.yzolvGg, (String) this.QVd7WzeM, (byte[]) this.qLct9R1Ik, (byte[]) this.rj2oTU);
        }
        Analytics_xd5R7wH.UgSSdblux("Missing required properties:".concat(str));
        return null;
    }

    public boolean pCMOplmOO(int i) {
        return (((WPeoRG) this.wZgCypW).ETXmI & i) != 0;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 2:
                StringBuilder sb = new StringBuilder("[");
                WPeoRG wPeoRG = (WPeoRG) this.wZgCypW;
                ZIqgK zIqgK = (ZIqgK) this.LyrUgTu;
                if (wPeoRG == zIqgK) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (wPeoRG != null && wPeoRG != zIqgK) {
                            sb.append(String.valueOf(wPeoRG));
                            if (wPeoRG.LyrUgTu == zIqgK) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                wPeoRG = wPeoRG.LyrUgTu;
                            }
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void ul9uLJUM(String str, String str2) {
        HashMap hashMap = (HashMap) this.VqSO4Lt;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            Analytics_xd5R7wH.UgSSdblux("Property \"autoMetadata\" has not been set");
        }
    }

    public wCoRN(VEpzW vEpzW, N8df0 n8df0, VEpzW vEpzW2, VEpzW vEpzW3, VEpzW vEpzW4, VEpzW vEpzW5, VEpzW vEpzW6, VEpzW vEpzW7, VEpzW vEpzW8, VEpzW vEpzW9) {
        this.AAWjF6fH = vEpzW;
        this.QVd7WzeM = n8df0;
        this.ETXmI = vEpzW2;
        this.yzolvGg = vEpzW3;
        this.LyrUgTu = vEpzW4;
        this.wZgCypW = vEpzW5;
        this.K9OlLG = vEpzW6;
        this.VqSO4Lt = vEpzW7;
        this.qLct9R1Ik = vEpzW8;
        this.rj2oTU = vEpzW9;
    }

    public wCoRN(Ads_cv cvVar, pv pvVar) {
        this.QVd7WzeM = cvVar;
        this.AAWjF6fH = pvVar;
        kl0 kl0Var = new kl0(pvVar, 0);
        this.ETXmI = new v5(22, kl0Var);
        or1 or1Var = cvVar.ul9uLJUM;
        pu puVar = cvVar.HFMOOd6dn;
        int i = 10;
        this.yzolvGg = new jy(or1Var, puVar, i);
        kl0 kl0Var2 = new kl0(pvVar, 1);
        kl0 kl0Var3 = new kl0(pvVar, 2);
        kl0 kl0Var4 = new kl0(pvVar, 3);
        this.LyrUgTu = new ei6MKI(puVar, or1Var, kl0Var2, kl0Var3, kl0Var4, 15);
        this.wZgCypW = new kj0(puVar, 9);
        or1 or1Var2 = cvVar.rDKpR1;
        this.K9OlLG = new fp(kl0Var, or1Var2, or1Var, 28);
        this.VqSO4Lt = new ei6MKI((tr1) or1Var2, (tr1) kl0Var4, (tr1) kl0Var, (tr1) or1Var, (tr1) new kl0(pvVar, 5), 16);
        this.qLct9R1Ik = or1.f6rOkeW(new kj0(cvVar.kYyJL6z, 13));
        kl0 kl0Var5 = new kl0(pvVar, 4);
        or1 f6rOkeW = or1.f6rOkeW(EffectDef_AzTh91e.LjzdkTaiR);
        or1 f6rOkeW2 = or1.f6rOkeW(EffectDef_kg2B870dM.UgSSdblux);
        or1 f6rOkeW3 = or1.f6rOkeW(Timeline_vOY1MgJ.LyrUgTu);
        or1 f6rOkeW4 = or1.f6rOkeW(EffectDef_VVuLd.v1apS);
        int i2 = rr1.whjgU;
        LinkedHashMap v1apS = EffectDef_bapWYK.v1apS(4);
        v1apS.put(wo0.GMS_SIGNALS, f6rOkeW);
        v1apS.put(wo0.BUILD_URL, f6rOkeW2);
        v1apS.put(wo0.HTTP, f6rOkeW3);
        v1apS.put(wo0.PRE_PROCESS, f6rOkeW4);
        or1 f6rOkeW5 = or1.f6rOkeW(new fp(kl0Var5, cvVar.HFMOOd6dn, new rr1(v1apS), i));
        int i3 = ur1.ezDzCv6;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(f6rOkeW5);
        this.rj2oTU = or1.f6rOkeW(new ij0(cvVar.ul9uLJUM, new g10(new ur1(list, arrayList), 25)));
    }

    public /* synthetic */ wCoRN() {
    }

    public wCoRN(MKA2OqNGg mKA2OqNGg) {
        this.AAWjF6fH = mKA2OqNGg;
        SbqFAGDbQ sbqFAGDbQ = new SbqFAGDbQ();
        sbqFAGDbQ.ETXmI = -1;
        this.QVd7WzeM = sbqFAGDbQ;
        EK2o2 eK2o2 = new EK2o2(mKA2OqNGg);
        this.ETXmI = eK2o2;
        this.yzolvGg = eK2o2;
        ZIqgK zIqgK = eK2o2.A05T2PMh;
        this.LyrUgTu = zIqgK;
        this.wZgCypW = zIqgK;
        this.qLct9R1Ik = new vu2EyTO(new xxxBs8[16]);
    }
}
