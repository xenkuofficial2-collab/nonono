package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class wf0ukyY implements BrWb7v, hIcGqvI {
    public final pTHZBN5D f6rOkeW;
    public final Rn7KVJ whjgU;

    public wf0ukyY(pTHZBN5D pthzbn5d, Rn7KVJ rn7KVJ) {
        this.f6rOkeW = pthzbn5d;
        this.whjgU = rn7KVJ;
    }

    @Override // defpackage.hIcGqvI
    public final int AAWjF6fH(uOT3x3828 uot3x3828) {
        return uot3x3828.ADIKda;
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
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
                int min2 = Math.min(udni3or.qLct9R1Ik(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, udni3or.ABtCvv(min2));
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
                i2 = Math.max(i2, udni3or2.ABtCvv(round != Integer.MAX_VALUE ? Math.round(round * pCMOplmOO2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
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
                int min2 = Math.min(udni3or.qLct9R1Ik(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i2 = Math.max(i2, udni3or.ezDzCv6(min2));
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
                i2 = Math.max(i2, udni3or2.ezDzCv6(round != Integer.MAX_VALUE ? Math.round(round * pCMOplmOO2) : Integer.MAX_VALUE));
            }
        }
        return i2;
    }

    @Override // defpackage.hIcGqvI
    public final KxXy8CJtq UgSSdblux(uOT3x3828[] uot3x3828Arr, FcxfHPJn fcxfHPJn, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return fcxfHPJn.Kw4VCW3(i, i2, LQieKsISC.ADIKda, new fnXdGT(uot3x3828Arr, this, i2, iArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf0ukyY)) {
            return false;
        }
        wf0ukyY wf0ukyy = (wf0ukyY) obj;
        return this.f6rOkeW.equals(wf0ukyy.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, wf0ukyy.whjgU);
    }

    @Override // defpackage.hIcGqvI
    public final long ezDzCv6(int i, int i2, int i3, boolean Ads_z) {
        return !Ads_z ? WbezOwy.f6rOkeW(i, i2, 0, i3) : EffectDef_t4.ADIKda(i, i2, 0, i3);
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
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
            int qLct9R1Ik = udni3or.qLct9R1Ik(i);
            if (pCMOplmOO == TimelineKeyframeEngine.ezDzCv6) {
                i3 += qLct9R1Ik;
            } else if (pCMOplmOO > TimelineKeyframeEngine.ezDzCv6) {
                f += pCMOplmOO;
                i2 = Math.max(i2, Math.round(qLct9R1Ik / pCMOplmOO));
            }
        }
        return ((list.size() - 1) * tbvUv) + Math.round(i2 * f) + i3;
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
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            udNi3OR udni3or = (udNi3OR) list.get(i4);
            float pCMOplmOO = EffectShapeDefinitions.pCMOplmOO(EffectShapeDefinitions.UgSSdblux(udni3or));
            int VqSO4Lt = udni3or.VqSO4Lt(i);
            if (pCMOplmOO == TimelineKeyframeEngine.ezDzCv6) {
                i3 += VqSO4Lt;
            } else if (pCMOplmOO > TimelineKeyframeEngine.ezDzCv6) {
                f += pCMOplmOO;
                i2 = Math.max(i2, Math.round(VqSO4Lt / pCMOplmOO));
            }
        }
        return ((list.size() - 1) * tbvUv) + Math.round(i2 * f) + i3;
    }

    @Override // defpackage.hIcGqvI
    public final int pCMOplmOO(uOT3x3828 uot3x3828) {
        return uot3x3828.AAWjF6fH;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f6rOkeW + ", verticalAlignment=" + this.whjgU + ')';
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        return EffectDef_b7.nccOKIk2y(this, uj7tU9.AAWjF6fH(j), uj7tU9.ADIKda(j), uj7tU9.pCMOplmOO(j), uj7tU9.HFMOOd6dn(j), fcxfHPJn.tbvUv(this.f6rOkeW.ezDzCv6()), fcxfHPJn, list, new uOT3x3828[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.hIcGqvI
    public final void whjgU(int i, int[] iArr, int[] iArr2, FcxfHPJn fcxfHPJn) {
        this.f6rOkeW.UgSSdblux(fcxfHPJn, i, iArr, fcxfHPJn.getLayoutDirection(), iArr2);
    }
}
