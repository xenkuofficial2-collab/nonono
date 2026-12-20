package defpackage;

import java.Ads_io.InputStream;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class CHRkWaY extends KZyfnzK {
    public int AAWjF6fH = Integer.MAX_VALUE;
    public int ADIKda;
    public int HFMOOd6dn;
    public int UgSSdblux;
    public final InputStream ezDzCv6;
    public int l844Z;
    public int pCMOplmOO;
    public final byte[] ul9uLJUM;

    public CHRkWaY(InputStream inputStream) {
        piv5era.f6rOkeW(inputStream, "input");
        this.ezDzCv6 = inputStream;
        this.ul9uLJUM = new byte[4096];
        this.l844Z = 0;
        this.HFMOOd6dn = 0;
        this.ADIKda = 0;
    }

    @Override // defpackage.KZyfnzK
    public final void AAWjF6fH(int i) {
        this.AAWjF6fH = i;
        vnhhF08tq();
    }

    public final ArrayList BeCsUfuE(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.ezDzCv6.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw Fjel5.HFMOOd6dn();
                }
                this.ADIKda += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long DeqBrqJkz() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.HFMOOd6dn;
        int i2 = this.l844Z;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.ul9uLJUM;
            byte Ads_b = bArr[i];
            if (Ads_b >= 0) {
                this.HFMOOd6dn = i3;
                return Ads_b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ Ads_b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int Ads_i8 = i + 4;
                        int UI_i9 = i7 ^ (bArr[i6] << 21);
                        if (UI_i9 < 0) {
                            j4 = (-2080896) ^ UI_i9;
                        } else {
                            long j5 = UI_i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (bArr[Ads_i8] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                Ads_i8 = i + 6;
                                long j7 = j6 ^ (bArr[i4] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (bArr[Ads_i8] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        Ads_i8 = i + 8;
                                        j7 = j6 ^ (bArr[i4] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (bArr[Ads_i8] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = Ads_i8;
                        j = j4;
                    }
                }
                this.HFMOOd6dn = i4;
                return j;
            }
        }
        return nxY6Wnl();
    }

    @Override // defpackage.KZyfnzK
    public final boolean ETXmI() {
        return DeqBrqJkz() != 0;
    }

    @Override // defpackage.KZyfnzK
    public final boolean HFMOOd6dn() {
        return this.HFMOOd6dn == this.l844Z && !w1oFEcp8(1);
    }

    public final long HyZdy() {
        int i = this.HFMOOd6dn;
        if (this.l844Z - i < 8) {
            udFZ2CUi(8);
            i = this.HFMOOd6dn;
        }
        this.HFMOOd6dn = i + 8;
        byte[] bArr = this.ul9uLJUM;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public final byte[] IexGxNR(int i) {
        if (i == 0) {
            return piv5era.whjgU;
        }
        if (i < 0) {
            throw Fjel5.l844Z();
        }
        int i2 = this.ADIKda;
        int i3 = this.HFMOOd6dn;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new Fjel5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.AAWjF6fH;
        if (i4 > i5) {
            NypfFTf((i5 - i2) - i3);
            throw Fjel5.HFMOOd6dn();
        }
        int i6 = this.l844Z - i3;
        int i7 = i - i6;
        InputStream inputStream = this.ezDzCv6;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (Fjel5 e) {
                e.ADIKda = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.ul9uLJUM, this.HFMOOd6dn, bArr, 0, i6);
        this.ADIKda += this.l844Z;
        this.HFMOOd6dn = 0;
        this.l844Z = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw Fjel5.HFMOOd6dn();
                }
                this.ADIKda += read;
                i6 += read;
            } catch (Fjel5 e2) {
                e2.ADIKda = true;
                throw e2;
            }
        }
        return bArr;
    }

    @Override // defpackage.KZyfnzK
    public final int JDp16() {
        if (HFMOOd6dn()) {
            this.pCMOplmOO = 0;
            return 0;
        }
        int LjzdkTaiR = LjzdkTaiR();
        this.pCMOplmOO = LjzdkTaiR;
        if ((LjzdkTaiR >>> 3) != 0) {
            return LjzdkTaiR;
        }
        throw Fjel5.f6rOkeW();
    }

    @Override // defpackage.KZyfnzK
    public final int K9OlLG() {
        return jFnKp();
    }

    @Override // defpackage.KZyfnzK
    public final int LjzdkTaiR() {
        int i;
        int i2 = this.HFMOOd6dn;
        int i3 = this.l844Z;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.ul9uLJUM;
            byte Ads_b = bArr[i2];
            if (Ads_b >= 0) {
                this.HFMOOd6dn = i4;
                return Ads_b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ Ads_b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int Ads_i8 = (bArr[i5] << 14) ^ i6;
                    if (Ads_i8 >= 0) {
                        i = Ads_i8 ^ 16256;
                    } else {
                        int UI_i9 = i2 + 4;
                        int i10 = Ads_i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[UI_i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                UI_i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[UI_i9] < 0) {
                                        UI_i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[UI_i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = UI_i9;
                    }
                    i5 = i7;
                }
                this.HFMOOd6dn = i5;
                return i;
            }
        }
        return (int) nxY6Wnl();
    }

    @Override // defpackage.KZyfnzK
    public final double LyrUgTu() {
        return Double.longBitsToDouble(HyZdy());
    }

    public final void NypfFTf(int i) {
        int i2 = this.l844Z;
        int i3 = this.HFMOOd6dn;
        if (i <= i2 - i3 && i >= 0) {
            this.HFMOOd6dn = i3 + i;
            return;
        }
        InputStream inputStream = this.ezDzCv6;
        if (i < 0) {
            throw Fjel5.l844Z();
        }
        int i4 = this.ADIKda;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.AAWjF6fH;
        if (i6 > i7) {
            NypfFTf((i7 - i4) - i3);
            throw Fjel5.HFMOOd6dn();
        }
        this.ADIKda = i5;
        int Ads_i8 = i2 - i3;
        this.l844Z = 0;
        this.HFMOOd6dn = 0;
        while (Ads_i8 < i) {
            long j = i - Ads_i8;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation Net_is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        Ads_i8 += (int) skip;
                    }
                } catch (Fjel5 e) {
                    e.ADIKda = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.ADIKda += Ads_i8;
                vnhhF08tq();
                throw th;
            }
        }
        this.ADIKda += Ads_i8;
        vnhhF08tq();
        if (Ads_i8 >= i) {
            return;
        }
        int UI_i9 = this.l844Z;
        int i10 = UI_i9 - this.HFMOOd6dn;
        this.HFMOOd6dn = UI_i9;
        udFZ2CUi(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.l844Z;
            if (i11 <= i12) {
                this.HFMOOd6dn = i11;
                return;
            } else {
                i10 += i12;
                this.HFMOOd6dn = i12;
                udFZ2CUi(1);
            }
        }
    }

    public final byte[] Nz1TwXGk(int i) {
        byte[] IexGxNR = IexGxNR(i);
        if (IexGxNR != null) {
            return IexGxNR;
        }
        int i2 = this.HFMOOd6dn;
        int i3 = this.l844Z;
        int i4 = i3 - i2;
        this.ADIKda += i3;
        this.HFMOOd6dn = 0;
        this.l844Z = 0;
        ArrayList BeCsUfuE = BeCsUfuE(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.ul9uLJUM, i2, bArr, 0, i4);
        int size = BeCsUfuE.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = BeCsUfuE.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    @Override // defpackage.KZyfnzK
    public final long O6GpiiET() {
        return DeqBrqJkz();
    }

    @Override // defpackage.KZyfnzK
    public final int QVd7WzeM(int i) {
        if (i < 0) {
            throw Fjel5.l844Z();
        }
        int i2 = this.ADIKda + this.HFMOOd6dn + i;
        int i3 = this.AAWjF6fH;
        if (i2 > i3) {
            throw Fjel5.HFMOOd6dn();
        }
        this.AAWjF6fH = i2;
        vnhhF08tq();
        return i3;
    }

    @Override // defpackage.KZyfnzK
    public final int UgSSdblux() {
        return this.ADIKda + this.HFMOOd6dn;
    }

    @Override // defpackage.KZyfnzK
    public final long VqSO4Lt() {
        return HyZdy();
    }

    @Override // defpackage.KZyfnzK
    public final String YjE2wtb2() {
        int LjzdkTaiR = LjzdkTaiR();
        byte[] bArr = this.ul9uLJUM;
        if (LjzdkTaiR > 0) {
            int i = this.l844Z;
            int i2 = this.HFMOOd6dn;
            if (LjzdkTaiR <= i - i2) {
                String str = new String(bArr, i2, LjzdkTaiR, piv5era.f6rOkeW);
                this.HFMOOd6dn += LjzdkTaiR;
                return str;
            }
        }
        if (LjzdkTaiR == 0) {
            return "";
        }
        if (LjzdkTaiR > this.l844Z) {
            return new String(Nz1TwXGk(LjzdkTaiR), piv5era.f6rOkeW);
        }
        udFZ2CUi(LjzdkTaiR);
        String str2 = new String(bArr, this.HFMOOd6dn, LjzdkTaiR, piv5era.f6rOkeW);
        this.HFMOOd6dn += LjzdkTaiR;
        return str2;
    }

    @Override // defpackage.KZyfnzK
    public final int efpUr() {
        return KZyfnzK.ezDzCv6(LjzdkTaiR());
    }

    @Override // defpackage.KZyfnzK
    public final void f6rOkeW(int i) {
        if (this.pCMOplmOO != i) {
            throw new Fjel5("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.KZyfnzK
    public final boolean j8bBm6Bc(int i) {
        int JDp16;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            int i4 = this.l844Z - this.HFMOOd6dn;
            byte[] bArr = this.ul9uLJUM;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.HFMOOd6dn;
                    this.HFMOOd6dn = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw Fjel5.ul9uLJUM();
            }
            while (i3 < 10) {
                if (this.HFMOOd6dn == this.l844Z) {
                    udFZ2CUi(1);
                }
                int i6 = this.HFMOOd6dn;
                this.HFMOOd6dn = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw Fjel5.ul9uLJUM();
            return true;
        }
        if (i2 == 1) {
            NypfFTf(8);
            return true;
        }
        if (i2 == 2) {
            NypfFTf(LjzdkTaiR());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw Fjel5.ezDzCv6();
            }
            NypfFTf(4);
            return true;
        }
        do {
            JDp16 = JDp16();
            if (JDp16 == 0) {
                break;
            }
        } while (j8bBm6Bc(JDp16));
        f6rOkeW(((i >>> 3) << 3) | 4);
        return true;
    }

    public final int jFnKp() {
        int i = this.HFMOOd6dn;
        if (this.l844Z - i < 4) {
            udFZ2CUi(4);
            i = this.HFMOOd6dn;
        }
        this.HFMOOd6dn = i + 4;
        byte[] bArr = this.ul9uLJUM;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    @Override // defpackage.KZyfnzK
    public final int l844Z() {
        int i = this.AAWjF6fH;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.ADIKda + this.HFMOOd6dn);
    }

    @Override // defpackage.KZyfnzK
    public final long lfEweIeJ() {
        return DeqBrqJkz();
    }

    @Override // defpackage.KZyfnzK
    public final long nccOKIk2y() {
        return HyZdy();
    }

    public final long nxY6Wnl() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.HFMOOd6dn == this.l844Z) {
                udFZ2CUi(1);
            }
            int i2 = this.HFMOOd6dn;
            this.HFMOOd6dn = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.ul9uLJUM[i2] & 128) == 0) {
                return j;
            }
        }
        throw Fjel5.ul9uLJUM();
    }

    @Override // defpackage.KZyfnzK
    public final float qLct9R1Ik() {
        return Float.intBitsToFloat(jFnKp());
    }

    @Override // defpackage.KZyfnzK
    public final int rDKpR1() {
        return LjzdkTaiR();
    }

    @Override // defpackage.KZyfnzK
    public final int rGxYDgGQl() {
        return LjzdkTaiR();
    }

    @Override // defpackage.KZyfnzK
    public final void rj2oTU(int i, iCCvwEy iccvwey, MKhzAcm mKhzAcm) {
        whjgU();
        this.f6rOkeW++;
        iccvwey.mergeFrom(this, mKhzAcm);
        f6rOkeW((i << 3) | 4);
        this.f6rOkeW--;
    }

    @Override // defpackage.KZyfnzK
    public final int u7AVZt5() {
        return jFnKp();
    }

    public final void udFZ2CUi(int i) {
        if (w1oFEcp8(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.ADIKda) - this.HFMOOd6dn) {
            throw Fjel5.HFMOOd6dn();
        }
        throw new Fjel5("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    @Override // defpackage.KZyfnzK
    public final void v1apS(iCCvwEy iccvwey, MKhzAcm mKhzAcm) {
        int LjzdkTaiR = LjzdkTaiR();
        whjgU();
        int QVd7WzeM = QVd7WzeM(LjzdkTaiR);
        this.f6rOkeW++;
        iccvwey.mergeFrom(this, mKhzAcm);
        f6rOkeW(0);
        this.f6rOkeW--;
        if (l844Z() != 0) {
            throw Fjel5.HFMOOd6dn();
        }
        AAWjF6fH(QVd7WzeM);
    }

    public final void vnhhF08tq() {
        int i = this.l844Z + this.UgSSdblux;
        this.l844Z = i;
        int i2 = this.ADIKda + i;
        int i3 = this.AAWjF6fH;
        if (i2 <= i3) {
            this.UgSSdblux = 0;
            return;
        }
        int i4 = i2 - i3;
        this.UgSSdblux = i4;
        this.l844Z = i - i4;
    }

    public final boolean w1oFEcp8(int i) {
        InputStream inputStream = this.ezDzCv6;
        int i2 = this.HFMOOd6dn;
        int i3 = i2 + i;
        int i4 = this.l844Z;
        if (i3 <= i4) {
            Analytics_xd5R7wH.UgSSdblux(lwH0w.ADIKda(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.ADIKda;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.AAWjF6fH) {
            byte[] bArr = this.ul9uLJUM;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.ADIKda += i2;
                this.l844Z -= i2;
                this.HFMOOd6dn = 0;
            }
            int i6 = this.l844Z;
            try {
                int read = inputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.ADIKda) - i6));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation Net_is buggy.");
                }
                if (read > 0) {
                    this.l844Z += read;
                    vnhhF08tq();
                    if (this.l844Z >= i) {
                        return true;
                    }
                    return w1oFEcp8(i);
                }
            } catch (Fjel5 e) {
                e.ADIKda = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.KZyfnzK
    public final String wDcZsq() {
        int LjzdkTaiR = LjzdkTaiR();
        int i = this.HFMOOd6dn;
        int i2 = this.l844Z;
        int i3 = i2 - i;
        byte[] bArr = this.ul9uLJUM;
        if (LjzdkTaiR <= i3 && LjzdkTaiR > 0) {
            this.HFMOOd6dn = i + LjzdkTaiR;
        } else {
            if (LjzdkTaiR == 0) {
                return "";
            }
            i = 0;
            if (LjzdkTaiR <= i2) {
                udFZ2CUi(LjzdkTaiR);
                this.HFMOOd6dn = LjzdkTaiR;
            } else {
                bArr = Nz1TwXGk(LjzdkTaiR);
            }
        }
        return eGC1Ws.f6rOkeW.l844Z(bArr, i, LjzdkTaiR);
    }

    @Override // defpackage.KZyfnzK
    public final long wG8XtF() {
        return KZyfnzK.ul9uLJUM(DeqBrqJkz());
    }

    @Override // defpackage.KZyfnzK
    public final int wZgCypW() {
        return LjzdkTaiR();
    }

    @Override // defpackage.KZyfnzK
    public final UG6npKp5 yzolvGg() {
        int LjzdkTaiR = LjzdkTaiR();
        int i = this.l844Z;
        int i2 = this.HFMOOd6dn;
        int i3 = i - i2;
        byte[] bArr = this.ul9uLJUM;
        if (LjzdkTaiR <= i3 && LjzdkTaiR > 0) {
            UG6npKp5 pCMOplmOO = OHcOk.pCMOplmOO(bArr, i2, LjzdkTaiR);
            this.HFMOOd6dn += LjzdkTaiR;
            return pCMOplmOO;
        }
        if (LjzdkTaiR == 0) {
            return OHcOk.AAWjF6fH;
        }
        byte[] IexGxNR = IexGxNR(LjzdkTaiR);
        if (IexGxNR != null) {
            return OHcOk.pCMOplmOO(IexGxNR, 0, IexGxNR.length);
        }
        int i4 = this.HFMOOd6dn;
        int i5 = this.l844Z;
        int i6 = i5 - i4;
        this.ADIKda += i5;
        this.HFMOOd6dn = 0;
        this.l844Z = 0;
        ArrayList BeCsUfuE = BeCsUfuE(LjzdkTaiR - i6);
        byte[] bArr2 = new byte[LjzdkTaiR];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        int size = BeCsUfuE.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = BeCsUfuE.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
            i6 += bArr3.length;
        }
        UG6npKp5 uG6npKp5 = OHcOk.AAWjF6fH;
        return new UG6npKp5(bArr2);
    }
}
