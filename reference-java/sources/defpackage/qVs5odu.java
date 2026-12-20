package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class qVs5odu implements BrWb7v {
    public final nLLrn971 f6rOkeW;
    public final boolean whjgU;

    public qVs5odu(nLLrn971 nllrn971, boolean Ads_z) {
        this.f6rOkeW = nllrn971;
        this.whjgU = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qVs5odu)) {
            return false;
        }
        qVs5odu qvs5odu = (qVs5odu) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, qvs5odu.f6rOkeW) && this.whjgU == qvs5odu.whjgU;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.whjgU) + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f6rOkeW + ", propagateMinConstraints=" + this.whjgU + ')';
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(final FcxfHPJn fcxfHPJn, List list, long j) {
        final uOT3x3828 efpUr;
        final int i;
        final int i2;
        boolean isEmpty = list.isEmpty();
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        if (isEmpty) {
            return fcxfHPJn.Kw4VCW3(uj7tU9.AAWjF6fH(j), uj7tU9.ADIKda(j), lQieKsISC, new PoseTrack_ySJ5HDW(1));
        }
        long j2 = this.whjgU ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final udNi3OR udni3or = (udNi3OR) list.get(0);
            Object wDcZsq = udni3or.wDcZsq();
            mTXe9LKpI mtxe9lkpi = wDcZsq instanceof mTXe9LKpI ? (mTXe9LKpI) wDcZsq : null;
            if (mtxe9lkpi != null ? mtxe9lkpi.kYyJL6z : false) {
                int AAWjF6fH = uj7tU9.AAWjF6fH(j);
                int ADIKda = uj7tU9.ADIKda(j);
                int AAWjF6fH2 = uj7tU9.AAWjF6fH(j);
                int ADIKda2 = uj7tU9.ADIKda(j);
                if (!((ADIKda2 >= 0) & (AAWjF6fH2 >= 0))) {
                    Fdx0M1wO.f6rOkeW("width and height must be >= 0");
                }
                efpUr = udni3or.efpUr(WbezOwy.pCMOplmOO(AAWjF6fH2, AAWjF6fH2, ADIKda2, ADIKda2));
                i = ADIKda;
                i2 = AAWjF6fH;
            } else {
                uOT3x3828 efpUr2 = udni3or.efpUr(j2);
                int max = Math.max(uj7tU9.AAWjF6fH(j), efpUr2.ADIKda);
                i = Math.max(uj7tU9.ADIKda(j), efpUr2.AAWjF6fH);
                i2 = max;
                efpUr = efpUr2;
            }
            return fcxfHPJn.Kw4VCW3(i2, i, lQieKsISC, new dLG4I() { // from class: mNqQM93
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj) {
                    wu3fxQOM.whjgU((z8QOJ) obj, uOT3x3828.this, udni3or, fcxfHPJn.getLayoutDirection(), i2, i, this.f6rOkeW);
                    return RHta768t.f6rOkeW;
                }
            });
        }
        uOT3x3828[] uot3x3828Arr = new uOT3x3828[list.size()];
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = uj7tU9.AAWjF6fH(j);
        DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
        xfipftt2.ADIKda = uj7tU9.ADIKda(j);
        int size = list.size();
        boolean Ads_z = false;
        for (int i3 = 0; i3 < size; i3++) {
            udNi3OR udni3or2 = (udNi3OR) list.get(i3);
            Object wDcZsq2 = udni3or2.wDcZsq();
            mTXe9LKpI mtxe9lkpi2 = wDcZsq2 instanceof mTXe9LKpI ? (mTXe9LKpI) wDcZsq2 : null;
            if (mtxe9lkpi2 != null ? mtxe9lkpi2.kYyJL6z : false) {
                Ads_z = true;
            } else {
                uOT3x3828 efpUr3 = udni3or2.efpUr(j2);
                uot3x3828Arr[i3] = efpUr3;
                xfipftt.ADIKda = Math.max(xfipftt.ADIKda, efpUr3.ADIKda);
                xfipftt2.ADIKda = Math.max(xfipftt2.ADIKda, efpUr3.AAWjF6fH);
            }
        }
        if (Ads_z) {
            int i4 = xfipftt.ADIKda;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = xfipftt2.ADIKda;
            long f6rOkeW = WbezOwy.f6rOkeW(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                udNi3OR udni3or3 = (udNi3OR) list.get(i7);
                Object wDcZsq3 = udni3or3.wDcZsq();
                mTXe9LKpI mtxe9lkpi3 = wDcZsq3 instanceof mTXe9LKpI ? (mTXe9LKpI) wDcZsq3 : null;
                if (mtxe9lkpi3 != null ? mtxe9lkpi3.kYyJL6z : false) {
                    uot3x3828Arr[i7] = udni3or3.efpUr(f6rOkeW);
                }
            }
        }
        return fcxfHPJn.Kw4VCW3(xfipftt.ADIKda, xfipftt2.ADIKda, lQieKsISC, new Graphics_In05yeQw(uot3x3828Arr, list, fcxfHPJn, xfipftt, xfipftt2, this, 0));
    }
}
