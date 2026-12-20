package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class zr1 {
    public static final zr1 UgSSdblux = new zr1(0, new int[0], new Object[0], false);
    public Object[] ezDzCv6;
    public int f6rOkeW;
    public boolean l844Z;
    public int ul9uLJUM = -1;
    public int[] whjgU;

    public zr1(int i, int[] iArr, Object[] objArr, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = iArr;
        this.ezDzCv6 = objArr;
        this.l844Z = Ads_z;
    }

    public static zr1 whjgU() {
        return new zr1(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof zr1)) {
            zr1 zr1Var = (zr1) obj;
            int i = this.f6rOkeW;
            if (i == zr1Var.f6rOkeW) {
                int[] iArr = this.whjgU;
                int[] iArr2 = zr1Var.whjgU;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.ezDzCv6;
                        Object[] objArr2 = zr1Var.ezDzCv6;
                        int i3 = this.f6rOkeW;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (objArr[i4].equals(objArr2[i4])) {
                            }
                        }
                        return true;
                    }
                    if (iArr[i2] != iArr2[i2]) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return false;
    }

    public final void ezDzCv6(int i, Object obj) {
        if (!this.l844Z) {
            Analytics_xd5R7wH.whjgU();
            return;
        }
        l844Z(this.f6rOkeW + 1);
        int[] iArr = this.whjgU;
        int i2 = this.f6rOkeW;
        iArr[i2] = i;
        this.ezDzCv6[i2] = obj;
        this.f6rOkeW = i2 + 1;
    }

    public final int f6rOkeW() {
        int lfEweIeJ;
        int j8bBm6Bc;
        int lfEweIeJ2;
        int i = this.ul9uLJUM;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6rOkeW; i3++) {
            int i4 = this.whjgU[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.ezDzCv6[i3]).getClass();
                    lfEweIeJ2 = UI_gvdXcGa4.lfEweIeJ(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    gn0 gn0Var = (gn0) this.ezDzCv6[i3];
                    int lfEweIeJ3 = UI_gvdXcGa4.lfEweIeJ(i7);
                    int pCMOplmOO = gn0Var.pCMOplmOO();
                    i2 = np0.l844Z(pCMOplmOO, pCMOplmOO, lfEweIeJ3, i2);
                } else if (i6 == 3) {
                    int lfEweIeJ4 = UI_gvdXcGa4.lfEweIeJ(i5 << 3);
                    lfEweIeJ = lfEweIeJ4 + lfEweIeJ4;
                    j8bBm6Bc = ((zr1) this.ezDzCv6[i3]).f6rOkeW();
                } else {
                    if (i6 != 5) {
                        Analytics_BvM6dqV.ADIKda(new e51());
                        return 0;
                    }
                    ((Integer) this.ezDzCv6[i3]).getClass();
                    lfEweIeJ2 = UI_gvdXcGa4.lfEweIeJ(i5 << 3) + 4;
                }
                i2 = lfEweIeJ2 + i2;
            } else {
                int Ads_i8 = i5 << 3;
                long longValue = ((Long) this.ezDzCv6[i3]).longValue();
                lfEweIeJ = UI_gvdXcGa4.lfEweIeJ(Ads_i8);
                j8bBm6Bc = UI_gvdXcGa4.j8bBm6Bc(longValue);
            }
            i2 = j8bBm6Bc + lfEweIeJ + i2;
        }
        this.ul9uLJUM = i2;
        return i2;
    }

    public final int hashCode() {
        int i = this.f6rOkeW;
        int i2 = i + 527;
        int[] iArr = this.whjgU;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int ul9uLJUM = lwH0w.ul9uLJUM(i2, 31, i4, 31);
        Object[] objArr = this.ezDzCv6;
        int i6 = this.f6rOkeW;
        for (int i7 = 0; i7 < i6; i7++) {
            i3 = (i3 * 31) + objArr[i7].hashCode();
        }
        return ul9uLJUM + i3;
    }

    public final void l844Z(int i) {
        int[] iArr = this.whjgU;
        if (i > iArr.length) {
            int i2 = this.f6rOkeW;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.whjgU = Arrays.copyOf(iArr, i);
            this.ezDzCv6 = Arrays.copyOf(this.ezDzCv6, i);
        }
    }

    public final void ul9uLJUM(zk zkVar) {
        UI_gvdXcGa4 gvdxcga4 = (UI_gvdXcGa4) zkVar.AAWjF6fH;
        if (this.f6rOkeW != 0) {
            for (int i = 0; i < this.f6rOkeW; i++) {
                int i2 = this.whjgU[i];
                Object obj = this.ezDzCv6[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    gvdxcga4.JDp16(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    gvdxcga4.kYyJL6z(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    gn0 gn0Var = (gn0) obj;
                    gvdxcga4.wDcZsq((i3 << 3) | 2);
                    gvdxcga4.wDcZsq(gn0Var.pCMOplmOO());
                    gn0Var.LyrUgTu(gvdxcga4);
                } else if (i4 == 3) {
                    gvdxcga4.wG8XtF(i3, 3);
                    ((zr1) obj).ul9uLJUM(zkVar);
                    gvdxcga4.wG8XtF(i3, 4);
                } else {
                    if (i4 != 5) {
                        MLInfer_w0AmcI.wZgCypW(new e51());
                        return;
                    }
                    gvdxcga4.v1apS(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
