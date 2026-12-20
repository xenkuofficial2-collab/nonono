package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class no1 {
    public static final no1 UgSSdblux = new no1(0, new int[0], new Object[0], false);
    public Object[] ezDzCv6;
    public int f6rOkeW;
    public boolean l844Z;
    public int ul9uLJUM = -1;
    public int[] whjgU;

    public no1(int i, int[] iArr, Object[] objArr, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = iArr;
        this.ezDzCv6 = objArr;
        this.l844Z = Ads_z;
    }

    public static no1 f6rOkeW() {
        return new no1(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof no1)) {
            return false;
        }
        no1 no1Var = (no1) obj;
        int i = this.f6rOkeW;
        if (i == no1Var.f6rOkeW) {
            int[] iArr = this.whjgU;
            int[] iArr2 = no1Var.whjgU;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.ezDzCv6;
                    Object[] objArr2 = no1Var.ezDzCv6;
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

    public final int ezDzCv6() {
        int numberOfLeadingZeros;
        int i = this.ul9uLJUM;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6rOkeW; i3++) {
            int i4 = this.whjgU[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                numberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + ((640 - (Long.numberOfLeadingZeros(((Long) this.ezDzCv6[i3]).longValue()) * 9)) >>> 6);
            } else if (i6 == 1) {
                ((Long) this.ezDzCv6[i3]).getClass();
                numberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 8;
            } else if (i6 == 2) {
                int i7 = i5 << 3;
                pm1 pm1Var = (pm1) this.ezDzCv6[i3];
                int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i7) * 9;
                int yzolvGg = pm1Var.yzolvGg();
                numberOfLeadingZeros = ((352 - numberOfLeadingZeros2) >>> 6) + (H6OWkXZ5h.ul9uLJUM(yzolvGg, 9, 352) >>> 6) + yzolvGg;
            } else if (i6 == 3) {
                int numberOfLeadingZeros3 = (352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6;
                i2 = v9PYFr2V.ul9uLJUM(numberOfLeadingZeros3, numberOfLeadingZeros3, ((no1) this.ezDzCv6[i3]).ezDzCv6(), i2);
            } else {
                if (i6 != 5) {
                    Analytics_BvM6dqV.ADIKda(new on1());
                    return 0;
                }
                ((Integer) this.ezDzCv6[i3]).getClass();
                numberOfLeadingZeros = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 4;
            }
            i2 = numberOfLeadingZeros + i2;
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

    public final void ul9uLJUM(int i, Object obj) {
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

    public final void whjgU(Billing_jm jmVar) {
        UI_wm1 wm1Var = (UI_wm1) jmVar.AAWjF6fH;
        if (this.f6rOkeW != 0) {
            for (int i = 0; i < this.f6rOkeW; i++) {
                int i2 = this.whjgU[i];
                Object obj = this.ezDzCv6[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    wm1Var.sUIDbO(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    wm1Var.XONlhL95(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    wm1Var.oJkJtN(i3, (pm1) obj);
                } else if (i4 == 3) {
                    wm1Var.oths3(i3, 3);
                    ((no1) obj).whjgU(jmVar);
                    wm1Var.oths3(i3, 4);
                } else {
                    if (i4 != 5) {
                        MLInfer_w0AmcI.wZgCypW(new on1());
                        return;
                    }
                    wm1Var.LFT4GofUr(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
