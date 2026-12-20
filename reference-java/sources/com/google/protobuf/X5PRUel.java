package com.google.protobuf;

import defpackage.DF2obX7;
import defpackage.Fjel5;
import defpackage.HR4BK;
import defpackage.HRz2F9a;
import defpackage.KZyfnzK;
import defpackage.OHcOk;
import defpackage.W9I6SzU;
import defpackage.ZHhoZw;
import defpackage.cfsmx7;
import defpackage.oEssMy;
import defpackage.piv5era;
import defpackage.qV83AYDN7;
import defpackage.ySi0j;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class X5PRUel {
    public static int AAWjF6fH(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        HR4BK hr4bk = (HR4BK) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            hr4bk.UgSSdblux(ezDzCv6(qLct9R1Ik, bArr));
            qLct9R1Ik += 8;
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int ADIKda(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        cfsmx7 cfsmx7Var = (cfsmx7) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            cfsmx7Var.UgSSdblux(whjgU(qLct9R1Ik, bArr));
            qLct9R1Ik += 4;
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int ETXmI(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        cfsmx7 cfsmx7Var = (cfsmx7) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            qLct9R1Ik = qLct9R1Ik(bArr, qLct9R1Ik, hRz2F9a);
            cfsmx7Var.UgSSdblux(KZyfnzK.ezDzCv6(hRz2F9a.ADIKda));
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int HFMOOd6dn(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        DF2obX7 dF2obX7 = (DF2obX7) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            qLct9R1Ik = rGxYDgGQl(bArr, qLct9R1Ik, hRz2F9a);
            dF2obX7.UgSSdblux(hRz2F9a.AAWjF6fH != 0);
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int K9OlLG(int i, byte[] bArr, int i2, int i3, oEssMy oessmy, HRz2F9a hRz2F9a) {
        if ((i >>> 3) == 0) {
            throw Fjel5.f6rOkeW();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int rGxYDgGQl = rGxYDgGQl(bArr, i2, hRz2F9a);
            oessmy.UgSSdblux(i, Long.valueOf(hRz2F9a.AAWjF6fH));
            return rGxYDgGQl;
        }
        if (i4 == 1) {
            oessmy.UgSSdblux(i, Long.valueOf(ezDzCv6(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int qLct9R1Ik = qLct9R1Ik(bArr, i2, hRz2F9a);
            int i5 = hRz2F9a.ADIKda;
            if (i5 < 0) {
                throw Fjel5.l844Z();
            }
            if (i5 > bArr.length - qLct9R1Ik) {
                throw Fjel5.HFMOOd6dn();
            }
            if (i5 == 0) {
                oessmy.UgSSdblux(i, OHcOk.AAWjF6fH);
            } else {
                oessmy.UgSSdblux(i, OHcOk.pCMOplmOO(bArr, qLct9R1Ik, i5));
            }
            return qLct9R1Ik + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw Fjel5.f6rOkeW();
            }
            oessmy.UgSSdblux(i, Integer.valueOf(whjgU(i2, bArr)));
            return i2 + 4;
        }
        oEssMy oessmy2 = new oEssMy();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int qLct9R1Ik2 = qLct9R1Ik(bArr, i2, hRz2F9a);
            i7 = hRz2F9a.ADIKda;
            if (i7 == i6) {
                i2 = qLct9R1Ik2;
                break;
            }
            i2 = K9OlLG(i7, bArr, qLct9R1Ik2, i3, oessmy2, hRz2F9a);
        }
        if (i2 > i3 || i7 != i6) {
            throw Fjel5.UgSSdblux();
        }
        oessmy.UgSSdblux(i, oessmy2);
        return i2;
    }

    public static int LjzdkTaiR(int i, byte[] bArr, int i2, int i3, HRz2F9a hRz2F9a) {
        if ((i >>> 3) == 0) {
            throw Fjel5.f6rOkeW();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return rGxYDgGQl(bArr, i2, hRz2F9a);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return qLct9R1Ik(bArr, i2, hRz2F9a) + hRz2F9a.ADIKda;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw Fjel5.f6rOkeW();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = qLct9R1Ik(bArr, i2, hRz2F9a);
            i6 = hRz2F9a.ADIKda;
            if (i6 == i5) {
                break;
            }
            i2 = LjzdkTaiR(i6, bArr, i2, i3, hRz2F9a);
        }
        if (i2 > i3 || i6 != i5) {
            throw Fjel5.UgSSdblux();
        }
        return i2;
    }

    public static int LyrUgTu(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        cfsmx7 cfsmx7Var = (cfsmx7) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            qLct9R1Ik = qLct9R1Ik(bArr, qLct9R1Ik, hRz2F9a);
            cfsmx7Var.UgSSdblux(hRz2F9a.ADIKda);
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int O6GpiiET(Object obj, W9I6SzU w9I6SzU, byte[] bArr, int i, int i2, int i3, HRz2F9a hRz2F9a) {
        int j8bBm6Bc = ((teM5N) w9I6SzU).j8bBm6Bc(obj, bArr, i, i2, i3, hRz2F9a);
        hRz2F9a.QVd7WzeM = obj;
        return j8bBm6Bc;
    }

    public static int QVd7WzeM(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        qV83AYDN7 qv83aydn7 = (qV83AYDN7) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            qv83aydn7.UgSSdblux(Float.intBitsToFloat(whjgU(qLct9R1Ik, bArr)));
            qLct9R1Ik += 4;
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int UgSSdblux(W9I6SzU w9I6SzU, int i, byte[] bArr, int i2, int i3, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        int l844Z = l844Z(w9I6SzU, bArr, i2, i3, hRz2F9a);
        ysi0j.add(hRz2F9a.QVd7WzeM);
        while (l844Z < i3) {
            int qLct9R1Ik = qLct9R1Ik(bArr, l844Z, hRz2F9a);
            if (i != hRz2F9a.ADIKda) {
                break;
            }
            l844Z = l844Z(w9I6SzU, bArr, qLct9R1Ik, i3, hRz2F9a);
            ysi0j.add(hRz2F9a.QVd7WzeM);
        }
        return l844Z;
    }

    public static int VqSO4Lt(int i, byte[] bArr, int i2, HRz2F9a hRz2F9a) {
        int i3 = i & Token.WITH;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            hRz2F9a.ADIKda = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            hRz2F9a.ADIKda = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            hRz2F9a.ADIKda = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            hRz2F9a.ADIKda = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                hRz2F9a.ADIKda = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static long ezDzCv6(int i, byte[] bArr) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static int f6rOkeW(byte[] bArr, int i, HRz2F9a hRz2F9a) {
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda;
        if (i2 < 0) {
            throw Fjel5.l844Z();
        }
        if (i2 > bArr.length - qLct9R1Ik) {
            throw Fjel5.HFMOOd6dn();
        }
        if (i2 == 0) {
            hRz2F9a.QVd7WzeM = OHcOk.AAWjF6fH;
            return qLct9R1Ik;
        }
        hRz2F9a.QVd7WzeM = OHcOk.pCMOplmOO(bArr, qLct9R1Ik, i2);
        return qLct9R1Ik + i2;
    }

    public static int l844Z(W9I6SzU w9I6SzU, byte[] bArr, int i, int i2, HRz2F9a hRz2F9a) {
        Object ul9uLJUM = w9I6SzU.ul9uLJUM();
        int v1apS = v1apS(ul9uLJUM, w9I6SzU, bArr, i, i2, hRz2F9a);
        w9I6SzU.whjgU(ul9uLJUM);
        hRz2F9a.QVd7WzeM = ul9uLJUM;
        return v1apS;
    }

    public static int pCMOplmOO(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        ZHhoZw zHhoZw = (ZHhoZw) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            zHhoZw.UgSSdblux(Double.longBitsToDouble(ezDzCv6(qLct9R1Ik, bArr)));
            qLct9R1Ik += 8;
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }

    public static int qLct9R1Ik(byte[] bArr, int i, HRz2F9a hRz2F9a) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return VqSO4Lt(b, bArr, i2, hRz2F9a);
        }
        hRz2F9a.ADIKda = b;
        return i2;
    }

    public static int rGxYDgGQl(byte[] bArr, int i, HRz2F9a hRz2F9a) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            hRz2F9a.AAWjF6fH = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        hRz2F9a.AAWjF6fH = j2;
        return i3;
    }

    public static int rj2oTU(int i, byte[] bArr, int i2, int i3, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        cfsmx7 cfsmx7Var = (cfsmx7) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i2, hRz2F9a);
        cfsmx7Var.UgSSdblux(hRz2F9a.ADIKda);
        while (qLct9R1Ik < i3) {
            int qLct9R1Ik2 = qLct9R1Ik(bArr, qLct9R1Ik, hRz2F9a);
            if (i != hRz2F9a.ADIKda) {
                break;
            }
            qLct9R1Ik = qLct9R1Ik(bArr, qLct9R1Ik2, hRz2F9a);
            cfsmx7Var.UgSSdblux(hRz2F9a.ADIKda);
        }
        return qLct9R1Ik;
    }

    public static int ul9uLJUM(W9I6SzU w9I6SzU, byte[] bArr, int i, int i2, int i3, HRz2F9a hRz2F9a) {
        Object ul9uLJUM = w9I6SzU.ul9uLJUM();
        int O6GpiiET = O6GpiiET(ul9uLJUM, w9I6SzU, bArr, i, i2, i3, hRz2F9a);
        w9I6SzU.whjgU(ul9uLJUM);
        hRz2F9a.QVd7WzeM = ul9uLJUM;
        return O6GpiiET;
    }

    public static int v1apS(Object obj, W9I6SzU w9I6SzU, byte[] bArr, int i, int i2, HRz2F9a hRz2F9a) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = VqSO4Lt(i4, bArr, i3, hRz2F9a);
            i4 = hRz2F9a.ADIKda;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw Fjel5.HFMOOd6dn();
        }
        int i6 = i5 + i4;
        w9I6SzU.ADIKda(obj, bArr, i5, i6, hRz2F9a);
        hRz2F9a.QVd7WzeM = obj;
        return i6;
    }

    public static int wZgCypW(byte[] bArr, int i, HRz2F9a hRz2F9a) {
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda;
        if (i2 < 0) {
            throw Fjel5.l844Z();
        }
        if (i2 == 0) {
            hRz2F9a.QVd7WzeM = "";
            return qLct9R1Ik;
        }
        hRz2F9a.QVd7WzeM = new String(bArr, qLct9R1Ik, i2, piv5era.f6rOkeW);
        return qLct9R1Ik + i2;
    }

    public static int whjgU(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int yzolvGg(byte[] bArr, int i, ySi0j ysi0j, HRz2F9a hRz2F9a) {
        HR4BK hr4bk = (HR4BK) ysi0j;
        int qLct9R1Ik = qLct9R1Ik(bArr, i, hRz2F9a);
        int i2 = hRz2F9a.ADIKda + qLct9R1Ik;
        while (qLct9R1Ik < i2) {
            qLct9R1Ik = rGxYDgGQl(bArr, qLct9R1Ik, hRz2F9a);
            hr4bk.UgSSdblux(KZyfnzK.ul9uLJUM(hRz2F9a.AAWjF6fH));
        }
        if (qLct9R1Ik == i2) {
            return qLct9R1Ik;
        }
        throw Fjel5.HFMOOd6dn();
    }
}
