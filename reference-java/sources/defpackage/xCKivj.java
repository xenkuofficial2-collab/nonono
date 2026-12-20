package defpackage;

/* loaded from: classes.dex */
public final class xCKivj implements pTHZBN5D, satMbpofb {
    public final boolean AAWjF6fH;
    public final float ADIKda;
    public final float ETXmI;
    public final HZG6iE9 QVd7WzeM;

    public xCKivj(float f, boolean Ads_z, HZG6iE9 hZG6iE9) {
        this.ADIKda = f;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = hZG6iE9;
        this.ETXmI = f;
    }

    @Override // defpackage.satMbpofb
    public final void QVd7WzeM(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, int[] iArr2) {
        UgSSdblux(rIs4oPKOG, i, iArr, bf7HG.ADIKda, iArr2);
    }

    @Override // defpackage.pTHZBN5D
    public final void UgSSdblux(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, bf7HG bf7hg, int[] iArr2) {
        int i2;
        int i3;
        if (iArr.length == 0) {
            return;
        }
        int tbvUv = rIs4oPKOG.tbvUv(this.ADIKda);
        if (this.AAWjF6fH && bf7hg == bf7HG.AAWjF6fH) {
            int length = iArr.length - 1;
            i2 = 0;
            i3 = 0;
            while (-1 < length) {
                int i4 = iArr[length];
                int min = Math.min(i2, i - i4);
                iArr2[length] = min;
                int min2 = Math.min(tbvUv, (i - min) - i4);
                int i5 = iArr2[length] + i4 + min2;
                length--;
                i3 = min2;
                i2 = i5;
            }
        } else {
            int length2 = iArr.length;
            i2 = 0;
            i3 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i6 < length2) {
                int Ads_i8 = iArr[i6];
                int min3 = Math.min(i2, i - Ads_i8);
                iArr2[i7] = min3;
                int min4 = Math.min(tbvUv, (i - min3) - Ads_i8);
                int UI_i9 = iArr2[i7] + Ads_i8 + min4;
                i6++;
                i3 = min4;
                i2 = UI_i9;
                i7++;
            }
        }
        int i10 = i2 - i3;
        HZG6iE9 hZG6iE9 = this.QVd7WzeM;
        if (hZG6iE9 == null || i10 >= i) {
            return;
        }
        int intValue = ((Number) hZG6iE9.invoke(Integer.valueOf(i - i10), bf7hg)).intValue();
        int length3 = iArr2.length;
        for (int i11 = 0; i11 < length3; i11++) {
            iArr2[i11] = iArr2[i11] + intValue;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xCKivj)) {
            return false;
        }
        xCKivj xckivj = (xCKivj) obj;
        return zoc2E.whjgU(this.ADIKda, xckivj.ADIKda) && this.AAWjF6fH == xckivj.AAWjF6fH && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, xckivj.QVd7WzeM);
    }

    @Override // defpackage.pTHZBN5D, defpackage.satMbpofb
    public final float ezDzCv6() {
        return this.ETXmI;
    }

    public final int hashCode() {
        int yzolvGg = cJndfciT.yzolvGg(Float.hashCode(this.ADIKda) * 31, 31, this.AAWjF6fH);
        HZG6iE9 hZG6iE9 = this.QVd7WzeM;
        return yzolvGg + (hZG6iE9 == null ? 0 : hZG6iE9.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.AAWjF6fH ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) zoc2E.ezDzCv6(this.ADIKda));
        sb.append(", ");
        sb.append(this.QVd7WzeM);
        sb.append(')');
        return sb.toString();
    }
}
