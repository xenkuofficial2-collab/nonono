package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class uTZMx implements BrWb7v, hIcGqvI {
    public final satMbpofb f6rOkeW;
    public final NcUaWNd whjgU;

    public uTZMx(satMbpofb satmbpofb, NcUaWNd ncUaWNd) {
        this.f6rOkeW = satmbpofb;
        this.whjgU = ncUaWNd;
    }

    @Override // defpackage.hIcGqvI
    public final int AAWjF6fH(uOT3x3828 uot3x3828) {
        return uot3x3828.AAWjF6fH;
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        int tbvUv = g31en.tbvUv(this.f6rOkeW.ezDzCv6());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            udNi3OR udni3or = (udNi3OR) list.get(i4);
            float pCMOplmOO = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or));
            int ABtCvv = udni3or.ABtCvv(i);
            if (pCMOplmOO == TimelineKeyframeEngine.ezDzCv6) {
                i3 += ABtCvv;
            } else if (pCMOplmOO > TimelineKeyframeEngine.ezDzCv6) {
                f += pCMOplmOO;
                i2 = Math.max(i2, Math.round(ABtCvv / pCMOplmOO));
            }
        }
        return ((list.size() - 1) * tbvUv) + Math.round(i2 * f) + i3;
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        int tbvUv = g31en.tbvUv(this.f6rOkeW.ezDzCv6());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            udNi3OR udni3or = (udNi3OR) list.get(i4);
            float pCMOplmOO = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or));
            int ezDzCv6 = udni3or.ezDzCv6(i);
            if (pCMOplmOO == TimelineKeyframeEngine.ezDzCv6) {
                i3 += ezDzCv6;
            } else if (pCMOplmOO > TimelineKeyframeEngine.ezDzCv6) {
                f += pCMOplmOO;
                i2 = Math.max(i2, Math.round(ezDzCv6 / pCMOplmOO));
            }
        }
        return ((list.size() - 1) * tbvUv) + Math.round(i2 * f) + i3;
    }

    @Override // defpackage.hIcGqvI
    public final KxXy8CJtq UgSSdblux(final uOT3x3828[] uot3x3828Arr, final FcxfHPJn fcxfHPJn, final int[] iArr, int i, final int i2, int[] iArr2, int i3, int i4, int i5) {
        return fcxfHPJn.Kw4VCW3(i2, i, LQieKsISC.ADIKda, new dLG4I() { // from class: eddnxfOk
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                z8QOJ z8qoj = (z8QOJ) obj;
                uOT3x3828[] uot3x3828Arr2 = uot3x3828Arr;
                int length = uot3x3828Arr2.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length) {
                    uOT3x3828 uot3x3828 = uot3x3828Arr2[i6];
                    int Ads_i8 = i7 + 1;
                    uot3x3828.getClass();
                    Object wDcZsq = uot3x3828.wDcZsq();
                    m6hN6x m6hn6x = wDcZsq instanceof m6hN6x ? (m6hN6x) wDcZsq : null;
                    bf7HG layoutDirection = fcxfHPJn.getLayoutDirection();
                    EffectDef_ZbzY8 zbzY8 = m6hn6x != null ? m6hn6x.ezDzCv6 : null;
                    int UI_i9 = i2;
                    z8QOJ.pCMOplmOO(z8qoj, uot3x3828, zbzY8 != null ? zbzY8.UgSSdblux(UI_i9 - uot3x3828.ADIKda, layoutDirection) : this.whjgU.f6rOkeW(0, UI_i9 - uot3x3828.ADIKda, layoutDirection), iArr[i7]);
                    i6++;
                    i7 = Ads_i8;
                }
                return RHta768t.f6rOkeW;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uTZMx)) {
            return false;
        }
        uTZMx utzmx = (uTZMx) obj;
        return this.f6rOkeW.equals(utzmx.f6rOkeW) && this.whjgU.equals(utzmx.whjgU);
    }

    @Override // defpackage.hIcGqvI
    public final long ezDzCv6(int i, int i2, int i3, boolean Ads_z) {
        return !Ads_z ? WbezOwy.f6rOkeW(0, i3, i, i2) : EffectDef_t4.pCMOplmOO(0, i3, i, i2);
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
        int tbvUv = g31en.tbvUv(this.f6rOkeW.ezDzCv6());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * tbvUv, i);
        int size = list.size();
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            udNi3OR udni3or = (udNi3OR) list.get(i3);
            float pCMOplmOO = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or));
            if (pCMOplmOO == TimelineKeyframeEngine.ezDzCv6) {
                int min2 = Math.min(udni3or.ezDzCv6(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, udni3or.qLct9R1Ik(min2));
            } else if (pCMOplmOO > TimelineKeyframeEngine.ezDzCv6) {
                f += pCMOplmOO;
            }
        }
        int round = f == TimelineKeyframeEngine.ezDzCv6 ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            udNi3OR udni3or2 = (udNi3OR) list.get(i4);
            float pCMOplmOO2 = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or2));
            if (pCMOplmOO2 > TimelineKeyframeEngine.ezDzCv6) {
                i2 = Math.max(i2, udni3or2.qLct9R1Ik(round != Integer.MAX_VALUE ? Math.round(round * pCMOplmOO2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    public final int hashCode() {
        return Float.hashCode(this.whjgU.f6rOkeW) + (this.f6rOkeW.hashCode() * 31);
    }

    @Override // defpackage.BrWb7v
    public final int l844Z(g31EN g31en, List list, int i) {
        int tbvUv = g31en.tbvUv(this.f6rOkeW.ezDzCv6());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * tbvUv, i);
        int size = list.size();
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            udNi3OR udni3or = (udNi3OR) list.get(i3);
            float pCMOplmOO = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or));
            if (pCMOplmOO == TimelineKeyframeEngine.ezDzCv6) {
                int min2 = Math.min(udni3or.ezDzCv6(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, udni3or.VqSO4Lt(min2));
            } else if (pCMOplmOO > TimelineKeyframeEngine.ezDzCv6) {
                f += pCMOplmOO;
            }
        }
        int round = f == TimelineKeyframeEngine.ezDzCv6 ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            udNi3OR udni3or2 = (udNi3OR) list.get(i4);
            float pCMOplmOO2 = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or2));
            if (pCMOplmOO2 > TimelineKeyframeEngine.ezDzCv6) {
                i2 = Math.max(i2, udni3or2.VqSO4Lt(round != Integer.MAX_VALUE ? Math.round(round * pCMOplmOO2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // defpackage.hIcGqvI
    public final int pCMOplmOO(uOT3x3828 uot3x3828) {
        return uot3x3828.ADIKda;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f6rOkeW + ", horizontalAlignment=" + this.whjgU + ')';
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        return EffectDef_b7.nccOKIk2y(this, uj7tU9.ADIKda(j), uj7tU9.AAWjF6fH(j), uj7tU9.HFMOOd6dn(j), uj7tU9.pCMOplmOO(j), fcxfHPJn.tbvUv(this.f6rOkeW.ezDzCv6()), fcxfHPJn, list, new uOT3x3828[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.hIcGqvI
    public final void whjgU(int i, int[] iArr, int[] iArr2, FcxfHPJn fcxfHPJn) {
        this.f6rOkeW.QVd7WzeM(fcxfHPJn, i, iArr, iArr2);
    }
}
