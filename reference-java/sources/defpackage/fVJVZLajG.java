package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class fVJVZLajG implements BrWb7v {
    public final vU1T2Hrpr f6rOkeW;

    public fVJVZLajG(vU1T2Hrpr vu1t2hrpr) {
        this.f6rOkeW = vu1t2hrpr;
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        ArrayList LjzdkTaiR = Timeline_vOY1MgJ.LjzdkTaiR(g31en);
        vU1T2Hrpr vu1t2hrpr = this.f6rOkeW;
        hR6TjM2ba hr6tjm2ba = vu1t2hrpr.UgSSdblux;
        List list2 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 1);
        udNi3OR udni3or = list2 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list2) : null;
        List list3 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 2);
        hr6tjm2ba.f6rOkeW(udni3or, list3 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list3) : null, WbezOwy.whjgU(0, i, 0, 13));
        List list4 = (List) BVWVeKmIb.Jtx7w0m(LjzdkTaiR);
        if (list4 == null) {
            list4 = iSrlW8ZYG.ADIKda;
        }
        return vU1T2Hrpr.f6rOkeW(list4, i, g31en.tbvUv(vu1t2hrpr.ezDzCv6), g31en.tbvUv(vu1t2hrpr.l844Z), vu1t2hrpr.UgSSdblux);
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        ArrayList LjzdkTaiR = Timeline_vOY1MgJ.LjzdkTaiR(g31en);
        vU1T2Hrpr vu1t2hrpr = this.f6rOkeW;
        hR6TjM2ba hr6tjm2ba = vu1t2hrpr.UgSSdblux;
        List list2 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 1);
        udNi3OR udni3or = list2 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list2) : null;
        List list3 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 2);
        hr6tjm2ba.f6rOkeW(udni3or, list3 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list3) : null, WbezOwy.whjgU(0, i, 0, 13));
        List list4 = (List) BVWVeKmIb.Jtx7w0m(LjzdkTaiR);
        if (list4 == null) {
            list4 = iSrlW8ZYG.ADIKda;
        }
        return vU1T2Hrpr.f6rOkeW(list4, i, g31en.tbvUv(vu1t2hrpr.ezDzCv6), g31en.tbvUv(vu1t2hrpr.l844Z), vu1t2hrpr.UgSSdblux);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fVJVZLajG) && EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((fVJVZLajG) obj).f6rOkeW);
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
        ArrayList LjzdkTaiR = Timeline_vOY1MgJ.LjzdkTaiR(g31en);
        vU1T2Hrpr vu1t2hrpr = this.f6rOkeW;
        hR6TjM2ba hr6tjm2ba = vu1t2hrpr.UgSSdblux;
        List list2 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 1);
        udNi3OR udni3or = list2 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list2) : null;
        List list3 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 2);
        hr6tjm2ba.f6rOkeW(udni3or, list3 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list3) : null, WbezOwy.whjgU(0, 0, i, 7));
        List list4 = (List) BVWVeKmIb.Jtx7w0m(LjzdkTaiR);
        if (list4 == null) {
            list4 = iSrlW8ZYG.ADIKda;
        }
        int tbvUv = g31en.tbvUv(vu1t2hrpr.ezDzCv6);
        int size = list4.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < size) {
            int qLct9R1Ik = ((udNi3OR) list4.get(i2)).qLct9R1Ik(i) + tbvUv;
            int i6 = i2 + 1;
            if (i6 - i4 == Integer.MAX_VALUE || i6 == list4.size()) {
                i3 = Math.max(i3, (i5 + qLct9R1Ik) - tbvUv);
                i4 = i2;
                i5 = 0;
            } else {
                i5 += qLct9R1Ik;
            }
            i2 = i6;
        }
        return i3;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0218 A[SYNTHETIC] */
    @Override // defpackage.BrWb7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int l844Z(g31EN g31en, List list, int i) {
        int[] iArr;
        long j;
        List list2;
        long f6rOkeW;
        udNi3OR udni3or;
        int i2;
        TF5CnYalv tF5CnYalv;
        ArrayList LjzdkTaiR = Timeline_vOY1MgJ.LjzdkTaiR(g31en);
        vU1T2Hrpr vu1t2hrpr = this.f6rOkeW;
        hR6TjM2ba hr6tjm2ba = vu1t2hrpr.UgSSdblux;
        int i3 = 1;
        List list3 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 1);
        udNi3OR udni3or2 = list3 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list3) : null;
        List list4 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 2);
        hr6tjm2ba.f6rOkeW(udni3or2, list4 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list4) : null, WbezOwy.whjgU(0, 0, i, 7));
        List list5 = (List) BVWVeKmIb.Jtx7w0m(LjzdkTaiR);
        if (list5 == null) {
            list5 = iSrlW8ZYG.ADIKda;
        }
        int tbvUv = g31en.tbvUv(vu1t2hrpr.ezDzCv6);
        int tbvUv2 = g31en.tbvUv(vu1t2hrpr.l844Z);
        hR6TjM2ba hr6tjm2ba2 = vu1t2hrpr.UgSSdblux;
        long f6rOkeW2 = TF5CnYalv.f6rOkeW(0, 0);
        if (list5.isEmpty()) {
            return 0;
        }
        int size = list5.size();
        int[] iArr2 = new int[size];
        int size2 = list5.size();
        int[] iArr3 = new int[size2];
        int size3 = list5.size();
        for (int i4 = 0; i4 < size3; i4++) {
            udNi3OR udni3or3 = (udNi3OR) list5.get(i4);
            int VqSO4Lt = udni3or3.VqSO4Lt(i);
            iArr2[i4] = VqSO4Lt;
            iArr3[i4] = udni3or3.ABtCvv(VqSO4Lt);
        }
        int i5 = Integer.MAX_VALUE;
        if (Integer.MAX_VALUE < list5.size()) {
            hr6tjm2ba2.getClass();
        }
        if (Integer.MAX_VALUE >= list5.size()) {
            hr6tjm2ba2.getClass();
        }
        int min = Math.min(Integer.MAX_VALUE, list5.size());
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            i6 += iArr2[i7];
        }
        int size4 = ((list5.size() - 1) * tbvUv) + i6;
        if (size2 == 0) {
            Analytics_hLre3N.yzolvGg();
            return 0;
        }
        int Ads_i8 = iArr3[0];
        int UI_i9 = size2 - 1;
        int i10 = 0;
        if (1 <= UI_i9) {
            int i11 = 1;
            while (true) {
                int i12 = iArr3[i11];
                if (Ads_i8 < i12) {
                    Ads_i8 = i12;
                }
                if (i11 == UI_i9) {
                    break;
                }
                i11++;
            }
        }
        if (size == 0) {
            Analytics_hLre3N.yzolvGg();
            return 0;
        }
        int i13 = iArr2[0];
        int i14 = size - 1;
        if (1 <= i14) {
            int i15 = 1;
            while (true) {
                int i16 = iArr2[i15];
                if (i13 < i16) {
                    i13 = i16;
                }
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        }
        int i17 = size4;
        while (i13 <= i17 && Ads_i8 != i) {
            int i18 = (i13 + i17) / 2;
            if (list5.isEmpty()) {
                list2 = list5;
                j = f6rOkeW2;
                iArr = iArr2;
            } else {
                int i19 = i10;
                SX7xt7 sX7xt7 = new SX7xt7(hr6tjm2ba2, WbezOwy.f6rOkeW(i19, i18, i19, i5), tbvUv, tbvUv2);
                udNi3OR udni3or4 = (udNi3OR) BVWVeKmIb.rhcemTaC(list5, i19);
                int i20 = udni3or4 != null ? iArr3[i19] : i19;
                int DataModel_i21 = udni3or4 != null ? iArr2[i19] : 0;
                iArr = iArr2;
                int i22 = 0;
                if (sX7xt7.whjgU(list5.size() > i3 ? i3 : 0, 0, TF5CnYalv.f6rOkeW(i18, Integer.MAX_VALUE), udni3or4 == null ? null : new TF5CnYalv(TF5CnYalv.f6rOkeW(DataModel_i21, i20)), 0, 0, 0, false, false).whjgU) {
                    hr6tjm2ba2.getClass();
                    list2 = list5;
                    j = f6rOkeW2;
                } else {
                    int size5 = list5.size();
                    j = f6rOkeW2;
                    int i23 = i18;
                    int i24 = DataModel_i21;
                    int i25 = i20;
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    int i30 = 0;
                    while (true) {
                        if (i28 >= size5) {
                            list2 = list5;
                            break;
                        }
                        int i31 = i23 - i24;
                        i30 = i28 + 1;
                        int max = Math.max(i27, i25);
                        udNi3OR udni3or5 = (udNi3OR) BVWVeKmIb.rhcemTaC(list5, i30);
                        i25 = udni3or5 != null ? iArr3[i30] : 0;
                        i24 = udni3or5 != null ? iArr[i30] + tbvUv : 0;
                        list2 = list5;
                        boolean Ads_z = i28 + 2 < list2.size();
                        int i32 = i30 - i29;
                        int i33 = i26;
                        long f6rOkeW3 = TF5CnYalv.f6rOkeW(i31, Integer.MAX_VALUE);
                        if (udni3or5 == null) {
                            udni3or = udni3or5;
                            i2 = i31;
                            tF5CnYalv = null;
                        } else {
                            udni3or = udni3or5;
                            i2 = i31;
                            tF5CnYalv = new TF5CnYalv(TF5CnYalv.f6rOkeW(i24, i25));
                        }
                        xMmxpE9 whjgU = sX7xt7.whjgU(Ads_z, i32, f6rOkeW3, tF5CnYalv, i33, i22, max, false, false);
                        if (whjgU.f6rOkeW) {
                            int i34 = max + tbvUv2 + i22;
                            sX7xt7.f6rOkeW(whjgU, udni3or != null, i33, i34, i2, i32);
                            i24 -= tbvUv;
                            i26 = i33 + 1;
                            if (whjgU.whjgU) {
                                i22 = i34;
                                break;
                            }
                            i23 = i18;
                            i29 = i30;
                            i22 = i34;
                            i27 = 0;
                        } else {
                            i26 = i33;
                            i27 = max;
                            i23 = i2;
                        }
                        i28 = i30;
                        list5 = list2;
                    }
                    f6rOkeW = TF5CnYalv.f6rOkeW(i22 - tbvUv2, i30);
                    Ads_i8 = (int) (f6rOkeW >> 32);
                    int i35 = (int) (f6rOkeW & 4294967295L);
                    if (Ads_i8 <= i || i35 < min) {
                        i13 = i18 + 1;
                        if (i13 <= i17) {
                            return i13;
                        }
                    } else {
                        if (Ads_i8 >= i) {
                            return i18;
                        }
                        i17 = i18 - 1;
                    }
                    size4 = i18;
                    iArr2 = iArr;
                    f6rOkeW2 = j;
                    list5 = list2;
                    i3 = 1;
                    i5 = Integer.MAX_VALUE;
                    i10 = 0;
                }
            }
            f6rOkeW = j;
            Ads_i8 = (int) (f6rOkeW >> 32);
            int i352 = (int) (f6rOkeW & 4294967295L);
            if (Ads_i8 <= i) {
            }
            i13 = i18 + 1;
            if (i13 <= i17) {
            }
        }
        return size4;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f6rOkeW + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0277  */
    @Override // defpackage.BrWb7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        udNi3OR udni3or;
        hR6TjM2ba hr6tjm2ba;
        udNi3OR udni3or2;
        udNi3OR udni3or3;
        vu2EyTO vu2eyto;
        Iterator it;
        uOT3x3828 uot3x3828;
        TF5CnYalv tF5CnYalv;
        xMmxpE9 xmmxpe9;
        int i;
        char c;
        int i2;
        udNi3OR udni3or4;
        udNi3OR udni3or5;
        TF5CnYalv tF5CnYalv2;
        uOT3x3828 uot3x38282;
        TF5CnYalv tF5CnYalv3;
        uOT3x3828 uot3x38283;
        int i3;
        TF5CnYalv tF5CnYalv4;
        xMmxpE9 whjgU;
        xMmxpE9 xmmxpe92;
        long f6rOkeW;
        long f6rOkeW2;
        uOT3x3828 uot3x38284;
        ArrayList LjzdkTaiR = Timeline_vOY1MgJ.LjzdkTaiR(fcxfHPJn);
        final vU1T2Hrpr vu1t2hrpr = this.f6rOkeW;
        final hR6TjM2ba hr6tjm2ba2 = vu1t2hrpr.UgSSdblux;
        boolean isEmpty = LjzdkTaiR.isEmpty();
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        final int i4 = 0;
        if (!isEmpty) {
            if (uj7tU9.HFMOOd6dn(j) != 0) {
                List list2 = (List) BVWVeKmIb.K54fJgGL(LjzdkTaiR);
                if (list2.isEmpty()) {
                    return fcxfHPJn.Kw4VCW3(0, 0, lQieKsISC, new KdoVZ(20));
                }
                final int i5 = 1;
                List list3 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 1);
                udNi3OR udni3or6 = list3 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list3) : null;
                List list4 = (List) BVWVeKmIb.rhcemTaC(LjzdkTaiR, 2);
                udNi3OR udni3or7 = list4 != null ? (udNi3OR) BVWVeKmIb.Jtx7w0m(list4) : null;
                list2.size();
                hr6tjm2ba2.getClass();
                ivc5u0u ivc5u0uVar = ivc5u0u.ADIKda;
                long jaf6vzc1U = EffectDef_wMIEmhTEE.jaf6vzc1U(EffectDef_wMIEmhTEE.krCyMP(10, EffectDef_wMIEmhTEE.RJNeFuOXC(j, ivc5u0uVar)));
                if (udni3or6 != null) {
                    GLRender_Nah0nt.jFnKp(udni3or6, vu1t2hrpr, jaf6vzc1U, new dLG4I() { // from class: QovKgT
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj) {
                            int i6;
                            int i7;
                            int Ads_i8 = i4;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int UI_i9 = 0;
                            vU1T2Hrpr vu1t2hrpr2 = vu1t2hrpr;
                            hR6TjM2ba hr6tjm2ba3 = hr6tjm2ba2;
                            uOT3x3828 uot3x38285 = (uOT3x3828) obj;
                            switch (Ads_i8) {
                                case 0:
                                    if (uot3x38285 != null) {
                                        vu1t2hrpr2.getClass();
                                        UI_i9 = uot3x38285.WfEYtijf();
                                        i6 = uot3x38285.CaRhJh1();
                                    } else {
                                        i6 = 0;
                                    }
                                    new TF5CnYalv(TF5CnYalv.f6rOkeW(UI_i9, i6));
                                    hr6tjm2ba3.getClass();
                                    break;
                                default:
                                    if (uot3x38285 != null) {
                                        vu1t2hrpr2.getClass();
                                        UI_i9 = uot3x38285.WfEYtijf();
                                        i7 = uot3x38285.CaRhJh1();
                                    } else {
                                        i7 = 0;
                                    }
                                    new TF5CnYalv(TF5CnYalv.f6rOkeW(UI_i9, i7));
                                    hr6tjm2ba3.getClass();
                                    break;
                            }
                            return rHta768t;
                        }
                    });
                }
                if (udni3or7 != null) {
                    GLRender_Nah0nt.jFnKp(udni3or7, vu1t2hrpr, jaf6vzc1U, new dLG4I() { // from class: QovKgT
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj) {
                            int i6;
                            int i7;
                            int Ads_i8 = i5;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            int UI_i9 = 0;
                            vU1T2Hrpr vu1t2hrpr2 = vu1t2hrpr;
                            hR6TjM2ba hr6tjm2ba3 = hr6tjm2ba2;
                            uOT3x3828 uot3x38285 = (uOT3x3828) obj;
                            switch (Ads_i8) {
                                case 0:
                                    if (uot3x38285 != null) {
                                        vu1t2hrpr2.getClass();
                                        UI_i9 = uot3x38285.WfEYtijf();
                                        i6 = uot3x38285.CaRhJh1();
                                    } else {
                                        i6 = 0;
                                    }
                                    new TF5CnYalv(TF5CnYalv.f6rOkeW(UI_i9, i6));
                                    hr6tjm2ba3.getClass();
                                    break;
                                default:
                                    if (uot3x38285 != null) {
                                        vu1t2hrpr2.getClass();
                                        UI_i9 = uot3x38285.WfEYtijf();
                                        i7 = uot3x38285.CaRhJh1();
                                    } else {
                                        i7 = 0;
                                    }
                                    new TF5CnYalv(TF5CnYalv.f6rOkeW(UI_i9, i7));
                                    hr6tjm2ba3.getClass();
                                    break;
                            }
                            return rHta768t;
                        }
                    });
                }
                Iterator it2 = list2.iterator();
                float f = vu1t2hrpr.ezDzCv6;
                float f2 = vu1t2hrpr.l844Z;
                long RJNeFuOXC = EffectDef_wMIEmhTEE.RJNeFuOXC(j, ivc5u0uVar);
                hR6TjM2ba hr6tjm2ba3 = vu1t2hrpr.UgSSdblux;
                vu2EyTO vu2eyto2 = new vu2EyTO(new KxXy8CJtq[16]);
                int pCMOplmOO = uj7tU9.pCMOplmOO(RJNeFuOXC);
                int AAWjF6fH = uj7tU9.AAWjF6fH(RJNeFuOXC);
                int HFMOOd6dn = uj7tU9.HFMOOd6dn(RJNeFuOXC);
                Gd97N gd97N = hr146OA9.f6rOkeW;
                Gd97N gd97N2 = new Gd97N();
                ArrayList arrayList = new ArrayList();
                int ceil = (int) Math.ceil(fcxfHPJn.JYycKj(f));
                int ceil2 = (int) Math.ceil(fcxfHPJn.JYycKj(f2));
                long f6rOkeW3 = WbezOwy.f6rOkeW(0, pCMOplmOO, 0, HFMOOd6dn);
                long jaf6vzc1U2 = EffectDef_wMIEmhTEE.jaf6vzc1U(EffectDef_wMIEmhTEE.krCyMP(14, f6rOkeW3));
                if (it2.hasNext()) {
                    try {
                        udni3or = (udNi3OR) it2.next();
                    } catch (IndexOutOfBoundsException unused) {
                        udni3or = null;
                    }
                    hr6tjm2ba = hr6tjm2ba3;
                    udni3or2 = udni3or;
                } else {
                    hr6tjm2ba = hr6tjm2ba3;
                    udni3or2 = null;
                }
                if (udni3or2 != null) {
                    if (EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or2)) == TimelineKeyframeEngine.ezDzCv6) {
                        EffectShapeDefinitions.UgSSdblux(udni3or2);
                        uot3x38284 = udni3or2.efpUr(jaf6vzc1U2);
                        vu2eyto = vu2eyto2;
                        f6rOkeW2 = TF5CnYalv.f6rOkeW(uot3x38284.WfEYtijf(), uot3x38284.CaRhJh1());
                    } else {
                        vu2eyto = vu2eyto2;
                        int VqSO4Lt = udni3or2.VqSO4Lt(Integer.MAX_VALUE);
                        f6rOkeW2 = TF5CnYalv.f6rOkeW(VqSO4Lt, udni3or2.ABtCvv(VqSO4Lt));
                        uot3x38284 = null;
                    }
                    udni3or3 = udni3or2;
                    it = it2;
                    tF5CnYalv = new TF5CnYalv(f6rOkeW2);
                    uot3x3828 = uot3x38284;
                } else {
                    udni3or3 = udni3or2;
                    vu2eyto = vu2eyto2;
                    it = it2;
                    uot3x3828 = null;
                    tF5CnYalv = null;
                }
                uOT3x3828 uot3x38285 = uot3x3828;
                Integer valueOf = tF5CnYalv != null ? Integer.valueOf((int) (tF5CnYalv.f6rOkeW >> 32)) : null;
                Integer valueOf2 = tF5CnYalv != null ? Integer.valueOf((int) (tF5CnYalv.f6rOkeW & 4294967295L)) : null;
                int[] iArr = new int[16];
                int[] iArr2 = new int[16];
                udNi3OR udni3or8 = udni3or3;
                eQ19LYR eq19lyr = new eQ19LYR();
                SX7xt7 sX7xt7 = new SX7xt7(hr6tjm2ba, RJNeFuOXC, ceil, ceil2);
                TF5CnYalv tF5CnYalv5 = tF5CnYalv;
                xMmxpE9 whjgU2 = sX7xt7.whjgU(it.hasNext(), 0, TF5CnYalv.f6rOkeW(pCMOplmOO, HFMOOd6dn), tF5CnYalv5, 0, 0, 0, false, false);
                if (whjgU2.whjgU) {
                    xmmxpe9 = whjgU2;
                    sX7xt7.f6rOkeW(xmmxpe9, tF5CnYalv5 != null, -1, 0, pCMOplmOO, 0);
                } else {
                    xmmxpe9 = whjgU2;
                }
                int i6 = pCMOplmOO;
                int i7 = HFMOOd6dn;
                uOT3x3828 uot3x38286 = uot3x38285;
                udNi3OR udni3or9 = udni3or8;
                int Ads_i8 = 0;
                int UI_i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = AAWjF6fH;
                int[] iArr3 = iArr;
                int i15 = 0;
                vU1T2Hrpr vu1t2hrpr2 = vu1t2hrpr;
                xMmxpE9 xmmxpe93 = xmmxpe9;
                int i16 = 0;
                while (!xmmxpe93.whjgU && udni3or9 != null) {
                    valueOf.getClass();
                    int intValue = valueOf.intValue();
                    valueOf2.getClass();
                    int intValue2 = valueOf2.intValue();
                    eQ19LYR eq19lyr2 = eq19lyr;
                    int i17 = i16 + intValue;
                    int max = Math.max(i15, intValue2);
                    int i18 = i6 - intValue;
                    int i19 = Ads_i8 + 1;
                    hr6tjm2ba.getClass();
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(udni3or9);
                    gd97N2.pCMOplmOO(Ads_i8, uot3x38286);
                    udni3or9.wDcZsq();
                    int i20 = i19 - i11;
                    if (it.hasNext()) {
                        try {
                            udni3or4 = (udNi3OR) it.next();
                        } catch (IndexOutOfBoundsException unused2) {
                        }
                        if (udni3or4 == null) {
                            if (EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or4)) == TimelineKeyframeEngine.ezDzCv6) {
                                EffectShapeDefinitions.UgSSdblux(udni3or4);
                                uOT3x3828 efpUr = udni3or4.efpUr(jaf6vzc1U2);
                                f6rOkeW = TF5CnYalv.f6rOkeW(efpUr.WfEYtijf(), efpUr.CaRhJh1());
                                uot3x38282 = efpUr;
                            } else {
                                int VqSO4Lt2 = udni3or4.VqSO4Lt(Integer.MAX_VALUE);
                                f6rOkeW = TF5CnYalv.f6rOkeW(VqSO4Lt2, udni3or4.ABtCvv(VqSO4Lt2));
                                uot3x38282 = null;
                            }
                            udni3or5 = udni3or4;
                            arrayList = arrayList2;
                            tF5CnYalv2 = new TF5CnYalv(f6rOkeW);
                        } else {
                            udni3or5 = udni3or4;
                            arrayList = arrayList2;
                            tF5CnYalv2 = null;
                            uot3x38282 = null;
                        }
                        Integer valueOf3 = tF5CnYalv2 == null ? Integer.valueOf(((int) (tF5CnYalv2.f6rOkeW >> 32)) + ceil) : null;
                        Integer valueOf4 = tF5CnYalv2 == null ? Integer.valueOf((int) (tF5CnYalv2.f6rOkeW & 4294967295L)) : null;
                        boolean hasNext = it.hasNext();
                        long f6rOkeW4 = TF5CnYalv.f6rOkeW(i18, i7);
                        if (tF5CnYalv2 != null) {
                            tF5CnYalv3 = tF5CnYalv2;
                            uot3x38283 = uot3x38282;
                            i3 = i18;
                            tF5CnYalv4 = null;
                        } else {
                            valueOf3.getClass();
                            int intValue3 = valueOf3.intValue();
                            valueOf4.getClass();
                            tF5CnYalv3 = tF5CnYalv2;
                            uot3x38283 = uot3x38282;
                            i3 = i18;
                            tF5CnYalv4 = new TF5CnYalv(TF5CnYalv.f6rOkeW(intValue3, valueOf4.intValue()));
                        }
                        whjgU = sX7xt7.whjgU(hasNext, i20, f6rOkeW4, tF5CnYalv4, i12, i13, max, false, false);
                        if (whjgU.f6rOkeW) {
                            xmmxpe92 = whjgU;
                            i6 = i3;
                            valueOf = valueOf3;
                        } else {
                            int min = Math.min(Math.max(i14, i17), pCMOplmOO);
                            int DataModel_i21 = i13 + max;
                            boolean Ads_z = tF5CnYalv3 != null;
                            xmmxpe92 = whjgU;
                            SX7xt7 sX7xt72 = sX7xt7;
                            int i22 = i12;
                            sX7xt72.f6rOkeW(xmmxpe92, Ads_z, i22, DataModel_i21, i3, i20);
                            sX7xt7 = sX7xt72;
                            int i23 = i10 + 1;
                            if (iArr2.length < i23) {
                                iArr2 = Arrays.copyOf(iArr2, Math.max(i23, (iArr2.length * 3) / 2));
                            }
                            iArr2[i10] = max;
                            i10++;
                            i7 = (i7 - DataModel_i21) - ceil2;
                            int i24 = UI_i9 + 1;
                            if (iArr3.length < i24) {
                                iArr3 = Arrays.copyOf(iArr3, Math.max(i24, (iArr3.length * 3) / 2));
                            }
                            iArr3[UI_i9] = i19;
                            UI_i9++;
                            i12 = i22 + 1;
                            i13 = DataModel_i21 + ceil2;
                            valueOf = valueOf3 != null ? Integer.valueOf(valueOf3.intValue() - ceil) : null;
                            i14 = min;
                            i6 = pCMOplmOO;
                            i11 = i19;
                            i17 = 0;
                            max = 0;
                        }
                        xmmxpe93 = xmmxpe92;
                        Ads_i8 = i19;
                        udni3or9 = udni3or5;
                        uot3x38286 = uot3x38283;
                        i16 = i17;
                        eq19lyr = eq19lyr2;
                        valueOf2 = valueOf4;
                        i15 = max;
                    }
                    udni3or4 = null;
                    if (udni3or4 == null) {
                    }
                    Integer valueOf32 = tF5CnYalv2 == null ? Integer.valueOf(((int) (tF5CnYalv2.f6rOkeW >> 32)) + ceil) : null;
                    if (tF5CnYalv2 == null) {
                    }
                    boolean hasNext2 = it.hasNext();
                    long f6rOkeW42 = TF5CnYalv.f6rOkeW(i18, i7);
                    if (tF5CnYalv2 != null) {
                    }
                    whjgU = sX7xt7.whjgU(hasNext2, i20, f6rOkeW42, tF5CnYalv4, i12, i13, max, false, false);
                    if (whjgU.f6rOkeW) {
                    }
                    xmmxpe93 = xmmxpe92;
                    Ads_i8 = i19;
                    udni3or9 = udni3or5;
                    uot3x38286 = uot3x38283;
                    i16 = i17;
                    eq19lyr = eq19lyr2;
                    valueOf2 = valueOf4;
                    i15 = max;
                }
                eQ19LYR eq19lyr3 = eq19lyr;
                int size = arrayList.size();
                uOT3x3828[] uot3x3828Arr = new uOT3x3828[size];
                for (int i25 = 0; i25 < size; i25++) {
                    uot3x3828Arr[i25] = gd97N2.whjgU(i25);
                }
                int[] iArr4 = new int[UI_i9];
                int[] iArr5 = new int[UI_i9];
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                uOT3x3828[] uot3x3828Arr2 = uot3x3828Arr;
                while (i27 < UI_i9) {
                    int[] iArr6 = iArr3;
                    int i29 = iArr6[i27];
                    if (i27 < 0 || i27 >= i10) {
                        Analytics_xd5R7wH.pCMOplmOO("Index must be between 0 and size");
                        return null;
                    }
                    int i30 = iArr2[i27];
                    eQ19LYR eq19lyr4 = eq19lyr3;
                    if (eq19lyr4.whjgU(i27)) {
                        i2 = UI_i9;
                        c = 65535;
                    } else {
                        c = 65535;
                        i30 = uj7tU9.HFMOOd6dn(f6rOkeW3) == Integer.MAX_VALUE ? Integer.MAX_VALUE : uj7tU9.HFMOOd6dn(f6rOkeW3) - i28;
                        i2 = UI_i9;
                    }
                    uOT3x3828[] uot3x3828Arr3 = uot3x3828Arr2;
                    int[] iArr7 = iArr2;
                    int i31 = i14;
                    int i32 = i10;
                    eq19lyr3 = eq19lyr4;
                    int[] iArr8 = iArr4;
                    vU1T2Hrpr vu1t2hrpr3 = vu1t2hrpr2;
                    int i33 = i2;
                    ArrayList arrayList3 = arrayList;
                    KxXy8CJtq nccOKIk2y = EffectDef_b7.nccOKIk2y(vu1t2hrpr3, i31, uj7tU9.ADIKda(f6rOkeW3), uj7tU9.pCMOplmOO(f6rOkeW3), i30, ceil, fcxfHPJn, arrayList3, uot3x3828Arr3, i26, i29, iArr8, i27);
                    int width = nccOKIk2y.getWidth();
                    int height = nccOKIk2y.getHeight();
                    iArr5[i27] = height;
                    int max2 = Math.max(i31, width);
                    vu2eyto.ezDzCv6(nccOKIk2y);
                    i27++;
                    arrayList = arrayList3;
                    uot3x3828Arr2 = uot3x3828Arr3;
                    i26 = i29;
                    UI_i9 = i33;
                    iArr3 = iArr6;
                    vu1t2hrpr2 = vu1t2hrpr3;
                    i28 += height;
                    iArr4 = iArr8;
                    i10 = i32;
                    i14 = max2;
                    iArr2 = iArr7;
                }
                int[] iArr9 = iArr4;
                int i34 = i14;
                int i35 = i28;
                vU1T2Hrpr vu1t2hrpr4 = vu1t2hrpr2;
                vu2EyTO vu2eyto3 = vu2eyto;
                if (vu2eyto3.QVd7WzeM == 0) {
                    i34 = 0;
                    i = 0;
                } else {
                    i = i35;
                }
                satMbpofb satmbpofb = vu1t2hrpr4.whjgU;
                int tbvUv = ((vu2eyto3.QVd7WzeM - 1) * fcxfHPJn.tbvUv(satmbpofb.ezDzCv6())) + i;
                int ADIKda = uj7tU9.ADIKda(RJNeFuOXC);
                int HFMOOd6dn2 = uj7tU9.HFMOOd6dn(RJNeFuOXC);
                if (tbvUv < ADIKda) {
                    tbvUv = ADIKda;
                }
                if (tbvUv <= HFMOOd6dn2) {
                    HFMOOd6dn2 = tbvUv;
                }
                satmbpofb.QVd7WzeM(fcxfHPJn, HFMOOd6dn2, iArr5, iArr9);
                int AAWjF6fH2 = uj7tU9.AAWjF6fH(RJNeFuOXC);
                int pCMOplmOO2 = uj7tU9.pCMOplmOO(RJNeFuOXC);
                if (i34 < AAWjF6fH2) {
                    i34 = AAWjF6fH2;
                }
                if (i34 <= pCMOplmOO2) {
                    pCMOplmOO2 = i34;
                }
                return fcxfHPJn.Kw4VCW3(pCMOplmOO2, HFMOOd6dn2, lQieKsISC, new knpFlr2(3, vu2eyto3));
            }
            hr6tjm2ba2.getClass();
        }
        return fcxfHPJn.Kw4VCW3(0, 0, lQieKsISC, new KdoVZ(19));
    }
}
