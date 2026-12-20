package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class AWlPVa7dD {
    public final int ezDzCv6;
    public gUgBW1mY f6rOkeW;
    public final thljBJY l844Z;
    public int ul9uLJUM;
    public final byte[] whjgU;
    public static final Logger UgSSdblux = Logger.getLogger(AWlPVa7dD.class.getName());
    public static final boolean HFMOOd6dn = HXfQI.l844Z;

    public AWlPVa7dD(thljBJY thljbjy, int i) {
        if (i < 0) {
            Analytics_hLre3N.wZgCypW("bufferSize must be >= 0");
            throw null;
        }
        int max = Math.max(i, 20);
        this.whjgU = new byte[max];
        this.ezDzCv6 = max;
        this.l844Z = thljbjy;
    }

    public static int AAWjF6fH(long j) {
        return H6OWkXZ5h.UgSSdblux(j, 9, 640) >>> 6;
    }

    public static int ADIKda(int i) {
        return H6OWkXZ5h.ul9uLJUM(i, 9, 352) >>> 6;
    }

    public static int HFMOOd6dn(String str) {
        int length;
        try {
            length = ukcAn.f6rOkeW(str);
        } catch (tyKLEWny unused) {
            length = str.getBytes(rrq6Us.f6rOkeW).length;
        }
        return ADIKda(length) + length;
    }

    public static int UgSSdblux(int i, T7GWHzI t7GWHzI) {
        int pCMOplmOO = pCMOplmOO(i);
        int size = t7GWHzI.size();
        return ADIKda(size) + size + pCMOplmOO;
    }

    public static int pCMOplmOO(int i) {
        return ADIKda(i << 3);
    }

    public final void ETXmI(int i) {
        if (this.ezDzCv6 - this.ul9uLJUM < i) {
            QVd7WzeM();
        }
    }

    public final void JDp16(int i, long j) {
        ETXmI(20);
        ezDzCv6(i, 0);
        l844Z(j);
    }

    public final void K9OlLG(int i, T7GWHzI t7GWHzI) {
        wG8XtF(i, 2);
        VqSO4Lt(t7GWHzI);
    }

    public final void LjzdkTaiR(int i) {
        if (i >= 0) {
            wDcZsq(i);
        } else {
            rDKpR1(i);
        }
    }

    public final void LyrUgTu(byte[] bArr, int i, int i2) {
        int i3 = this.ul9uLJUM;
        int i4 = this.ezDzCv6;
        int i5 = i4 - i3;
        byte[] bArr2 = this.whjgU;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.ul9uLJUM += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.ul9uLJUM = i4;
        QVd7WzeM();
        if (i7 > i4) {
            this.l844Z.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.ul9uLJUM = i7;
        }
    }

    public final void O6GpiiET(long j) {
        ETXmI(8);
        whjgU(j);
    }

    public final void QVd7WzeM() {
        this.l844Z.write(this.whjgU, 0, this.ul9uLJUM);
        this.ul9uLJUM = 0;
    }

    public final void VqSO4Lt(T7GWHzI t7GWHzI) {
        wDcZsq(t7GWHzI.size());
        kYyJL6z(t7GWHzI.AAWjF6fH, t7GWHzI.yzolvGg(), t7GWHzI.size());
    }

    public final void YjE2wtb2(int i, int i2) {
        ETXmI(20);
        ezDzCv6(i, 0);
        ul9uLJUM(i2);
    }

    public final void efpUr(String str) {
        try {
            int length = str.length() * 3;
            int ADIKda = ADIKda(length);
            int i = ADIKda + length;
            int i2 = this.ezDzCv6;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int rGxYDgGQl = ukcAn.f6rOkeW.rGxYDgGQl(str, bArr, 0, length);
                wDcZsq(rGxYDgGQl);
                LyrUgTu(bArr, 0, rGxYDgGQl);
                return;
            }
            if (i > i2 - this.ul9uLJUM) {
                QVd7WzeM();
            }
            int ADIKda2 = ADIKda(str.length());
            int i3 = this.ul9uLJUM;
            byte[] bArr2 = this.whjgU;
            try {
                try {
                    if (ADIKda2 == ADIKda) {
                        int i4 = i3 + ADIKda2;
                        this.ul9uLJUM = i4;
                        int rGxYDgGQl2 = ukcAn.f6rOkeW.rGxYDgGQl(str, bArr2, i4, i2 - i4);
                        this.ul9uLJUM = i3;
                        ul9uLJUM((rGxYDgGQl2 - i3) - ADIKda2);
                        this.ul9uLJUM = rGxYDgGQl2;
                    } else {
                        int f6rOkeW = ukcAn.f6rOkeW(str);
                        ul9uLJUM(f6rOkeW);
                        this.ul9uLJUM = ukcAn.f6rOkeW.rGxYDgGQl(str, bArr2, this.ul9uLJUM, f6rOkeW);
                    }
                } catch (tyKLEWny e) {
                    this.ul9uLJUM = i3;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new orx3nr(e2);
            }
        } catch (tyKLEWny e3) {
            UgSSdblux.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(rrq6Us.f6rOkeW);
            try {
                wDcZsq(bytes.length);
                kYyJL6z(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new orx3nr(e4);
            }
        }
    }

    public final void ezDzCv6(int i, int i2) {
        ul9uLJUM((i << 3) | i2);
    }

    public final void f6rOkeW(int i) {
        int i2 = this.ul9uLJUM;
        int i3 = i2 + 1;
        this.ul9uLJUM = i3;
        byte[] bArr = this.whjgU;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.ul9uLJUM = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.ul9uLJUM = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.ul9uLJUM = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void kYyJL6z(byte[] bArr, int i, int i2) {
        LyrUgTu(bArr, i, i2);
    }

    public final void l844Z(long j) {
        boolean Ads_z = HFMOOd6dn;
        byte[] bArr = this.whjgU;
        if (Ads_z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.ul9uLJUM;
                if (j2 == 0) {
                    this.ul9uLJUM = i + 1;
                    HXfQI.AAWjF6fH(bArr, i, (byte) j);
                    return;
                } else {
                    this.ul9uLJUM = i + 1;
                    HXfQI.AAWjF6fH(bArr, i, (byte) ((((int) j) | Token.CATCH) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.ul9uLJUM;
                if (j3 == 0) {
                    this.ul9uLJUM = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.ul9uLJUM = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | Token.CATCH) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    public final void nccOKIk2y(int i, String str) {
        wG8XtF(i, 2);
        efpUr(str);
    }

    public final void qLct9R1Ik(int i, int i2) {
        ETXmI(14);
        ezDzCv6(i, 5);
        f6rOkeW(i2);
    }

    public final void rDKpR1(long j) {
        ETXmI(10);
        l844Z(j);
    }

    public final void rGxYDgGQl(int i, long j) {
        ETXmI(18);
        ezDzCv6(i, 1);
        whjgU(j);
    }

    public final void rj2oTU(int i) {
        ETXmI(4);
        f6rOkeW(i);
    }

    public final void u7AVZt5(int i, AXBD2JJD axbd2jjd, XLjnt xLjnt) {
        wG8XtF(i, 2);
        wDcZsq(axbd2jjd.f6rOkeW(xLjnt));
        xLjnt.UgSSdblux(axbd2jjd, this.f6rOkeW);
    }

    public final void ul9uLJUM(int i) {
        boolean Ads_z = HFMOOd6dn;
        byte[] bArr = this.whjgU;
        if (Ads_z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.ul9uLJUM;
                if (i2 == 0) {
                    this.ul9uLJUM = i3 + 1;
                    HXfQI.AAWjF6fH(bArr, i3, (byte) i);
                    return;
                } else {
                    this.ul9uLJUM = i3 + 1;
                    HXfQI.AAWjF6fH(bArr, i3, (byte) ((i | Token.CATCH) & 255));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.ul9uLJUM;
                if (i4 == 0) {
                    this.ul9uLJUM = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.ul9uLJUM = i5 + 1;
                    bArr[i5] = (byte) ((i | Token.CATCH) & 255);
                    i >>>= 7;
                }
            }
        }
    }

    public final void v1apS(int i, int i2) {
        ETXmI(20);
        ezDzCv6(i, 0);
        if (i2 >= 0) {
            ul9uLJUM(i2);
        } else {
            l844Z(i2);
        }
    }

    public final void wDcZsq(int i) {
        ETXmI(5);
        ul9uLJUM(i);
    }

    public final void wG8XtF(int i, int i2) {
        wDcZsq((i << 3) | i2);
    }

    public final void wZgCypW(int i, boolean Ads_z) {
        ETXmI(11);
        ezDzCv6(i, 0);
        byte Ads_b = Ads_z ? (byte) 1 : (byte) 0;
        int i2 = this.ul9uLJUM;
        this.ul9uLJUM = i2 + 1;
        this.whjgU[i2] = Ads_b;
    }

    public final void whjgU(long j) {
        int i = this.ul9uLJUM;
        int i2 = i + 1;
        this.ul9uLJUM = i2;
        byte[] bArr = this.whjgU;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.ul9uLJUM = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.ul9uLJUM = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.ul9uLJUM = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.ul9uLJUM = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.ul9uLJUM = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int Ads_i8 = i + 7;
        this.ul9uLJUM = Ads_i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.ul9uLJUM = i + 8;
        bArr[Ads_i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void yzolvGg(byte Ads_b) {
        if (this.ul9uLJUM == this.ezDzCv6) {
            QVd7WzeM();
        }
        int i = this.ul9uLJUM;
        this.ul9uLJUM = i + 1;
        this.whjgU[i] = Ads_b;
    }
}
