package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class vU1T2Hrpr implements hIcGqvI {
    public final hR6TjM2ba UgSSdblux;
    public final float ezDzCv6;
    public final pTHZBN5D f6rOkeW;
    public final float l844Z;
    public final ruXOOo ul9uLJUM;
    public final satMbpofb whjgU;

    public vU1T2Hrpr(pTHZBN5D pthzbn5d, satMbpofb satmbpofb, float f, ruXOOo ruxooo, float f2, hR6TjM2ba hr6tjm2ba) {
        this.f6rOkeW = pthzbn5d;
        this.whjgU = satmbpofb;
        this.ezDzCv6 = f;
        this.ul9uLJUM = ruxooo;
        this.l844Z = f2;
        this.UgSSdblux = hr6tjm2ba;
    }

    public static int f6rOkeW(List list, int i, int i2, int i3, hR6TjM2ba hr6tjm2ba) {
        boolean Ads_z;
        boolean z2;
        long f6rOkeW = TF5CnYalv.f6rOkeW(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            SX7xt7 sX7xt7 = new SX7xt7(hr6tjm2ba, WbezOwy.f6rOkeW(0, i, 0, Integer.MAX_VALUE), i2, i3);
            udNi3OR udni3or = (udNi3OR) BVWVeKmIb.rhcemTaC(list, 0);
            int ABtCvv = udni3or != null ? udni3or.ABtCvv(i) : 0;
            int VqSO4Lt = udni3or != null ? udni3or.VqSO4Lt(ABtCvv) : 0;
            boolean z3 = true;
            if (list.size() > 1) {
                Ads_z = true;
            } else {
                Ads_z = true;
                z3 = false;
            }
            int i5 = 0;
            if (sX7xt7.whjgU(z3, 0, TF5CnYalv.f6rOkeW(i, Integer.MAX_VALUE), udni3or == null ? null : new TF5CnYalv(TF5CnYalv.f6rOkeW(VqSO4Lt, ABtCvv)), 0, 0, 0, false, false).whjgU) {
                hr6tjm2ba.getClass();
                f6rOkeW = f6rOkeW;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int Ads_i8 = 0;
                int UI_i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (UI_i9 >= size) {
                        break;
                    }
                    int i12 = i6 - VqSO4Lt;
                    int i13 = UI_i9 + 1;
                    int max = Math.max(Ads_i8, ABtCvv);
                    udNi3OR udni3or2 = (udNi3OR) BVWVeKmIb.rhcemTaC(list, i13);
                    ABtCvv = udni3or2 != null ? udni3or2.ABtCvv(i) : 0;
                    int VqSO4Lt2 = udni3or2 != null ? udni3or2.VqSO4Lt(ABtCvv) + i2 : 0;
                    if (UI_i9 + 2 < list.size()) {
                        UI_i9 = i13;
                        z2 = Ads_z;
                    } else {
                        UI_i9 = i13;
                        z2 = false;
                    }
                    int i14 = UI_i9 - i11;
                    int i15 = i7;
                    int i16 = VqSO4Lt2;
                    xMmxpE9 whjgU = sX7xt7.whjgU(z2, i14, TF5CnYalv.f6rOkeW(i12, i4), udni3or2 == null ? null : new TF5CnYalv(TF5CnYalv.f6rOkeW(VqSO4Lt2, ABtCvv)), i15, i5, max, false, false);
                    if (whjgU.f6rOkeW) {
                        int i17 = max + i3 + i5;
                        sX7xt7.f6rOkeW(whjgU, udni3or2 != null, i15, i17, i12, i14);
                        int i18 = i16 - i2;
                        i7 = i15 + 1;
                        if (whjgU.whjgU) {
                            i10 = UI_i9;
                            i5 = i17;
                            break;
                        }
                        i6 = i;
                        i11 = UI_i9;
                        VqSO4Lt = i18;
                        i5 = i17;
                        Ads_i8 = 0;
                    } else {
                        VqSO4Lt = i16;
                        i6 = i12;
                        i7 = i15;
                        Ads_i8 = max;
                    }
                    i10 = UI_i9;
                    i4 = Integer.MAX_VALUE;
                    Ads_z = true;
                }
                f6rOkeW = TF5CnYalv.f6rOkeW(i5 - i3, i10);
            }
        }
        return (int) (f6rOkeW >> 32);
    }

    @Override // defpackage.hIcGqvI
    public final int AAWjF6fH(uOT3x3828 uot3x3828) {
        return uot3x3828.WfEYtijf();
    }

    @Override // defpackage.hIcGqvI
    public final KxXy8CJtq UgSSdblux(final uOT3x3828[] uot3x3828Arr, FcxfHPJn fcxfHPJn, final int[] iArr, int i, final int i2, final int[] iArr2, final int i3, final int i4, final int i5) {
        final bf7HG bf7hg = bf7HG.ADIKda;
        return fcxfHPJn.Kw4VCW3(i, i2, LQieKsISC.ADIKda, new dLG4I() { // from class: SS0tFAbNc
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                EffectDef_ZbzY8 zbzY8;
                z8QOJ z8qoj = (z8QOJ) obj;
                int[] iArr3 = iArr2;
                int i6 = iArr3 != null ? iArr3[i3] : 0;
                int i7 = i4;
                for (int Ads_i8 = i7; Ads_i8 < i5; Ads_i8++) {
                    uOT3x3828 uot3x3828 = uot3x3828Arr[Ads_i8];
                    uot3x3828.getClass();
                    Object wDcZsq = uot3x3828.wDcZsq();
                    m6hN6x m6hn6x = wDcZsq instanceof m6hN6x ? (m6hN6x) wDcZsq : null;
                    if (m6hn6x == null || (zbzY8 = m6hn6x.ezDzCv6) == null) {
                        zbzY8 = this.ul9uLJUM;
                    }
                    z8QOJ.pCMOplmOO(z8qoj, uot3x3828, iArr[Ads_i8 - i7], zbzY8.UgSSdblux(i2 - uot3x3828.CaRhJh1(), bf7hg) + i6);
                }
                return RHta768t.f6rOkeW;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vU1T2Hrpr)) {
            return false;
        }
        vU1T2Hrpr vu1t2hrpr = (vU1T2Hrpr) obj;
        return this.f6rOkeW.equals(vu1t2hrpr.f6rOkeW) && this.whjgU.equals(vu1t2hrpr.whjgU) && zoc2E.whjgU(this.ezDzCv6, vu1t2hrpr.ezDzCv6) && this.ul9uLJUM.equals(vu1t2hrpr.ul9uLJUM) && zoc2E.whjgU(this.l844Z, vu1t2hrpr.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, vu1t2hrpr.UgSSdblux);
    }

    @Override // defpackage.hIcGqvI
    public final long ezDzCv6(int i, int i2, int i3, boolean Ads_z) {
        wf0ukyY wf0ukyy = CLSlJ9DB.f6rOkeW;
        return !Ads_z ? WbezOwy.f6rOkeW(i, i2, 0, i3) : EffectDef_t4.ADIKda(i, i2, 0, i3);
    }

    public final int hashCode() {
        return this.UgSSdblux.hashCode() + lwH0w.ezDzCv6(Integer.MAX_VALUE, lwH0w.ezDzCv6(Integer.MAX_VALUE, lwH0w.whjgU(this.l844Z, (this.ul9uLJUM.hashCode() + lwH0w.whjgU(this.ezDzCv6, (this.whjgU.hashCode() + ((this.f6rOkeW.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // defpackage.hIcGqvI
    public final int pCMOplmOO(uOT3x3828 uot3x3828) {
        return uot3x3828.CaRhJh1();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f6rOkeW + ", verticalArrangement=" + this.whjgU + ", mainAxisSpacing=" + ((Object) zoc2E.ezDzCv6(this.ezDzCv6)) + ", crossAxisAlignment=" + this.ul9uLJUM + ", crossAxisArrangementSpacing=" + ((Object) zoc2E.ezDzCv6(this.l844Z)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.UgSSdblux + ')';
    }

    @Override // defpackage.hIcGqvI
    public final void whjgU(int i, int[] iArr, int[] iArr2, FcxfHPJn fcxfHPJn) {
        this.f6rOkeW.UgSSdblux(fcxfHPJn, i, iArr, fcxfHPJn.getLayoutDirection(), iArr2);
    }
}
