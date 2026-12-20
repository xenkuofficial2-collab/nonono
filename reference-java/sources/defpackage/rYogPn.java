package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class rYogPn {
    public static final rYogPn UgSSdblux = new rYogPn(0, new int[0], new Object[0], false);
    public Object[] ezDzCv6;
    public int f6rOkeW;
    public boolean l844Z;
    public int ul9uLJUM = -1;
    public int[] whjgU;

    public rYogPn(int i, int[] iArr, Object[] objArr, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = iArr;
        this.ezDzCv6 = objArr;
        this.l844Z = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof rYogPn)) {
            return false;
        }
        rYogPn ryogpn = (rYogPn) obj;
        int i = this.f6rOkeW;
        if (i == ryogpn.f6rOkeW) {
            int[] iArr = this.whjgU;
            int[] iArr2 = ryogpn.whjgU;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.ezDzCv6;
                    Object[] objArr2 = ryogpn.ezDzCv6;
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
        return false;
    }

    public final void ezDzCv6(int i, Object obj) {
        if (!this.l844Z) {
            Analytics_xd5R7wH.whjgU();
            return;
        }
        f6rOkeW(this.f6rOkeW + 1);
        int[] iArr = this.whjgU;
        int i2 = this.f6rOkeW;
        iArr[i2] = i;
        this.ezDzCv6[i2] = obj;
        this.f6rOkeW = i2 + 1;
    }

    public final void f6rOkeW(int i) {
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

    public final int hashCode() {
        int i = this.f6rOkeW;
        int i2 = (527 + i) * 31;
        int[] iArr = this.whjgU;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.ezDzCv6;
        int i7 = this.f6rOkeW;
        for (int Ads_i8 = 0; Ads_i8 < i7; Ads_i8++) {
            i3 = (i3 * 31) + objArr[Ads_i8].hashCode();
        }
        return i6 + i3;
    }

    public final void ul9uLJUM(gUgBW1mY gugbw1my) {
        if (this.f6rOkeW == 0) {
            return;
        }
        gugbw1my.getClass();
        AWlPVa7dD aWlPVa7dD = (AWlPVa7dD) gugbw1my.AAWjF6fH;
        for (int i = 0; i < this.f6rOkeW; i++) {
            int i2 = this.whjgU[i];
            Object obj = this.ezDzCv6[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                aWlPVa7dD.JDp16(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                aWlPVa7dD.rGxYDgGQl(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                aWlPVa7dD.K9OlLG(i3, (T7GWHzI) obj);
            } else if (i4 == 3) {
                aWlPVa7dD.wG8XtF(i3, 3);
                ((rYogPn) obj).ul9uLJUM(gugbw1my);
                aWlPVa7dD.wG8XtF(i3, 4);
            } else {
                if (i4 != 5) {
                    MLInfer_w0AmcI.wZgCypW(aQyFXlK.whjgU());
                    return;
                }
                aWlPVa7dD.qLct9R1Ik(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final int whjgU() {
        int pCMOplmOO;
        int AAWjF6fH;
        int pCMOplmOO2;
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
                    pCMOplmOO2 = AWlPVa7dD.pCMOplmOO(i5) + 8;
                } else if (i6 == 2) {
                    pCMOplmOO2 = AWlPVa7dD.UgSSdblux(i5, (T7GWHzI) this.ezDzCv6[i3]);
                } else if (i6 == 3) {
                    pCMOplmOO = AWlPVa7dD.pCMOplmOO(i5) * 2;
                    AAWjF6fH = ((rYogPn) this.ezDzCv6[i3]).whjgU();
                } else {
                    if (i6 != 5) {
                        Analytics_BvM6dqV.ADIKda(aQyFXlK.whjgU());
                        return 0;
                    }
                    ((Integer) this.ezDzCv6[i3]).getClass();
                    pCMOplmOO2 = AWlPVa7dD.pCMOplmOO(i5) + 4;
                }
                i2 = pCMOplmOO2 + i2;
            } else {
                long longValue = ((Long) this.ezDzCv6[i3]).longValue();
                pCMOplmOO = AWlPVa7dD.pCMOplmOO(i5);
                AAWjF6fH = AWlPVa7dD.AAWjF6fH(longValue);
            }
            i2 = AAWjF6fH + pCMOplmOO + i2;
        }
        this.ul9uLJUM = i2;
        return i2;
    }
}
