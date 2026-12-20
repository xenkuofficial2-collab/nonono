package defpackage;

/* loaded from: classes2.dex */
public final class gLNyYS implements satMbpofb {
    public final /* synthetic */ int ADIKda = 1;

    @Override // defpackage.satMbpofb
    public final void QVd7WzeM(RIs4oPKOG rIs4oPKOG, int i, int[] iArr, int[] iArr2) {
        int i2 = 0;
        switch (this.ADIKda) {
            case 0:
                int i3 = 0;
                for (int i4 : iArr) {
                    i3 += i4;
                }
                int length = iArr.length;
                int i5 = i - i3;
                int i6 = 0;
                while (i2 < length) {
                    int i7 = iArr[i2];
                    iArr2[i6] = i5;
                    i5 += i7;
                    i2++;
                    i6++;
                }
                break;
            default:
                int length2 = iArr.length;
                int Ads_i8 = 0;
                int UI_i9 = 0;
                while (i2 < length2) {
                    int i10 = iArr[i2];
                    iArr2[Ads_i8] = UI_i9;
                    UI_i9 += i10;
                    i2++;
                    Ads_i8++;
                }
                break;
        }
    }

    public final String toString() {
        switch (this.ADIKda) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
