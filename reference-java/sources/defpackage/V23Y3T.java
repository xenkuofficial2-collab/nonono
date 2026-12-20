package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class V23Y3T {
    public final boolean AAWjF6fH;
    public final long ADIKda;
    public final int[] HFMOOd6dn;
    public final long[] UgSSdblux;
    public final long[] ezDzCv6;
    public final VlUIBYft f6rOkeW;
    public final int l844Z;
    public final int[] pCMOplmOO;
    public final int[] ul9uLJUM;
    public final int whjgU;

    public V23Y3T(VlUIBYft vlUIBYft, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, int[] iArr3, boolean Ads_z, long j, int i2) {
        int length = iArr.length;
        int length2 = jArr2.length;
        PoseTrack_ATPsxy9L.IexGxNR(length == length2);
        PoseTrack_ATPsxy9L.IexGxNR(jArr.length == length2);
        int length3 = iArr2.length;
        PoseTrack_ATPsxy9L.IexGxNR(length3 == length2);
        this.f6rOkeW = vlUIBYft;
        this.ezDzCv6 = jArr;
        this.ul9uLJUM = iArr;
        this.l844Z = i;
        this.UgSSdblux = jArr2;
        this.HFMOOd6dn = iArr2;
        this.pCMOplmOO = iArr3;
        this.AAWjF6fH = Ads_z;
        this.ADIKda = j;
        this.whjgU = i2;
        if (length3 > 0) {
            int i3 = length3 - 1;
            iArr2[i3] = iArr2[i3] | 536870912;
        }
    }

    public final int f6rOkeW(long j) {
        long[] jArr = this.UgSSdblux;
        if (jArr.length > 0) {
            int i = 0;
            if (this.AAWjF6fH) {
                return to0.rj2oTU(jArr, j, false);
            }
            int[] iArr = this.pCMOplmOO;
            int length = iArr.length - 1;
            int i2 = -1;
            while (i <= length) {
                int i3 = ((length - i) / 2) + i;
                if (jArr[iArr[i3]] <= j) {
                    i = i3 + 1;
                    i2 = i3;
                } else {
                    length = i3 - 1;
                }
            }
            if (i2 != -1) {
                long j2 = jArr[iArr[i2]];
                if (j2 == j) {
                    while (i2 > 0) {
                        int i4 = i2 - 1;
                        if (jArr[iArr[i4]] != j2) {
                            break;
                        }
                        i2 = i4;
                    }
                }
                return iArr[i2];
            }
        }
        return -1;
    }

    public final int whjgU(long j) {
        long[] jArr = this.UgSSdblux;
        if (jArr.length > 0) {
            if (this.AAWjF6fH) {
                String str = to0.f6rOkeW;
                int binarySearch = Arrays.binarySearch(jArr, j);
                if (binarySearch < 0) {
                    return ~binarySearch;
                }
                while (true) {
                    int i = binarySearch + 1;
                    if (i >= jArr.length || jArr[i] != j) {
                        break;
                    }
                    binarySearch = i;
                }
                return binarySearch;
            }
            int[] iArr = this.pCMOplmOO;
            int length = iArr.length - 1;
            int i2 = 0;
            int i3 = -1;
            while (i2 <= length) {
                int i4 = ((length - i2) / 2) + i2;
                if (jArr[iArr[i4]] >= j) {
                    length = i4 - 1;
                    i3 = i4;
                } else {
                    i2 = i4 + 1;
                }
            }
            if (i3 != -1) {
                long j2 = jArr[iArr[i3]];
                if (j2 == j) {
                    while (i3 < iArr.length - 1) {
                        int i5 = i3 + 1;
                        if (jArr[iArr[i5]] != j2) {
                            break;
                        }
                        i3 = i5;
                    }
                }
                return iArr[i3];
            }
        }
        return -1;
    }
}
