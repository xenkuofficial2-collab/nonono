package defpackage;

/* loaded from: classes.dex */
public final class vg3Te implements IMuYOR86 {
    public final int f6rOkeW;
    public final int whjgU;

    public vg3Te(int i, int i2) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        ZI9iNdU.f6rOkeW("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg3Te)) {
            return false;
        }
        vg3Te vg3te = (vg3Te) obj;
        return this.f6rOkeW == vg3te.f6rOkeW && this.whjgU == vg3te.whjgU;
    }

    @Override // defpackage.IMuYOR86
    public final void f6rOkeW(MediaCodec_CMVPZf8S cMVPZf8S) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.f6rOkeW) {
                int i4 = i3 + 1;
                int i5 = cMVPZf8S.AAWjF6fH;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(cMVPZf8S.HFMOOd6dn((i5 - i4) + (-1))) && Character.isLowSurrogate(cMVPZf8S.HFMOOd6dn(cMVPZf8S.AAWjF6fH - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int i6 = 0;
        while (true) {
            if (i >= this.whjgU) {
                break;
            }
            int i7 = i6 + 1;
            int Ads_i8 = cMVPZf8S.QVd7WzeM;
            UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) cMVPZf8S.LyrUgTu;
            if (Ads_i8 + i7 >= gvdxcga4.ezDzCv6()) {
                i6 = gvdxcga4.ezDzCv6() - cMVPZf8S.QVd7WzeM;
                break;
            } else {
                i6 = (Character.isHighSurrogate(cMVPZf8S.HFMOOd6dn((cMVPZf8S.QVd7WzeM + i7) + (-1))) && Character.isLowSurrogate(cMVPZf8S.HFMOOd6dn(cMVPZf8S.QVd7WzeM + i7))) ? i6 + 2 : i7;
                i++;
            }
        }
        int UI_i9 = cMVPZf8S.QVd7WzeM;
        cMVPZf8S.ezDzCv6(UI_i9, i6 + UI_i9);
        int i10 = cMVPZf8S.AAWjF6fH;
        cMVPZf8S.ezDzCv6(i10 - i3, i10);
    }

    public final int hashCode() {
        return (this.f6rOkeW * 31) + this.whjgU;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f6rOkeW);
        sb.append(", lengthAfterCursor=");
        return v9PYFr2V.LyrUgTu(sb, this.whjgU, ')');
    }
}
