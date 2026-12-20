package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class qpxUfI3Y extends KZyfnzK {
    public int ADIKda = Integer.MAX_VALUE;
    public final int HFMOOd6dn;
    public int UgSSdblux;
    public final byte[] ezDzCv6;
    public int l844Z;
    public int pCMOplmOO;
    public int ul9uLJUM;

    public qpxUfI3Y(byte[] bArr, int i, int i2, boolean Ads_z) {
        this.ezDzCv6 = bArr;
        this.ul9uLJUM = i2 + i;
        this.UgSSdblux = i;
        this.HFMOOd6dn = i;
    }

    @Override // defpackage.KZyfnzK
    public final void AAWjF6fH(int i) {
        this.ADIKda = i;
        HyZdy();
    }

    public final long BeCsUfuE() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.UgSSdblux;
        int i2 = this.ul9uLJUM;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.ezDzCv6;
            byte Ads_b = bArr[i];
            if (Ads_b >= 0) {
                this.UgSSdblux = i3;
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
                this.UgSSdblux = i4;
                return j;
            }
        }
        return jFnKp();
    }

    public final void DeqBrqJkz(int i) {
        if (i >= 0) {
            int i2 = this.ul9uLJUM;
            int i3 = this.UgSSdblux;
            if (i <= i2 - i3) {
                this.UgSSdblux = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw Fjel5.HFMOOd6dn();
        }
        throw Fjel5.l844Z();
    }

    @Override // defpackage.KZyfnzK
    public final boolean ETXmI() {
        return BeCsUfuE() != 0;
    }

    @Override // defpackage.KZyfnzK
    public final boolean HFMOOd6dn() {
        return this.UgSSdblux == this.ul9uLJUM;
    }

    public final void HyZdy() {
        int i = this.ul9uLJUM + this.l844Z;
        this.ul9uLJUM = i;
        int i2 = i - this.HFMOOd6dn;
        int i3 = this.ADIKda;
        if (i2 <= i3) {
            this.l844Z = 0;
            return;
        }
        int i4 = i2 - i3;
        this.l844Z = i4;
        this.ul9uLJUM = i - i4;
    }

    public final long IexGxNR() {
        int i = this.UgSSdblux;
        if (this.ul9uLJUM - i < 8) {
            throw Fjel5.HFMOOd6dn();
        }
        this.UgSSdblux = i + 8;
        byte[] bArr = this.ezDzCv6;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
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
        return Nz1TwXGk();
    }

    @Override // defpackage.KZyfnzK
    public final int LjzdkTaiR() {
        int i;
        int i2 = this.UgSSdblux;
        int i3 = this.ul9uLJUM;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.ezDzCv6;
            byte Ads_b = bArr[i2];
            if (Ads_b >= 0) {
                this.UgSSdblux = i4;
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
                this.UgSSdblux = i5;
                return i;
            }
        }
        return (int) jFnKp();
    }

    @Override // defpackage.KZyfnzK
    public final double LyrUgTu() {
        return Double.longBitsToDouble(IexGxNR());
    }

    public final int Nz1TwXGk() {
        int i = this.UgSSdblux;
        if (this.ul9uLJUM - i < 4) {
            throw Fjel5.HFMOOd6dn();
        }
        this.UgSSdblux = i + 4;
        byte[] bArr = this.ezDzCv6;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    @Override // defpackage.KZyfnzK
    public final long O6GpiiET() {
        return BeCsUfuE();
    }

    @Override // defpackage.KZyfnzK
    public final int QVd7WzeM(int i) {
        if (i < 0) {
            throw Fjel5.l844Z();
        }
        int UgSSdblux = UgSSdblux() + i;
        if (UgSSdblux < 0) {
            throw Fjel5.UgSSdblux();
        }
        int i2 = this.ADIKda;
        if (UgSSdblux > i2) {
            throw Fjel5.HFMOOd6dn();
        }
        this.ADIKda = UgSSdblux;
        HyZdy();
        return i2;
    }

    @Override // defpackage.KZyfnzK
    public final int UgSSdblux() {
        return this.UgSSdblux - this.HFMOOd6dn;
    }

    @Override // defpackage.KZyfnzK
    public final long VqSO4Lt() {
        return IexGxNR();
    }

    @Override // defpackage.KZyfnzK
    public final String YjE2wtb2() {
        int LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR > 0) {
            int i = this.ul9uLJUM;
            int i2 = this.UgSSdblux;
            if (LjzdkTaiR <= i - i2) {
                String str = new String(this.ezDzCv6, i2, LjzdkTaiR, piv5era.f6rOkeW);
                this.UgSSdblux += LjzdkTaiR;
                return str;
            }
        }
        if (LjzdkTaiR == 0) {
            return "";
        }
        if (LjzdkTaiR < 0) {
            throw Fjel5.l844Z();
        }
        throw Fjel5.HFMOOd6dn();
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
            int i4 = this.ul9uLJUM - this.UgSSdblux;
            byte[] bArr = this.ezDzCv6;
            if (i4 >= 10) {
                while (i3 < 10) {
                    int i5 = this.UgSSdblux;
                    this.UgSSdblux = i5 + 1;
                    if (bArr[i5] < 0) {
                        i3++;
                    }
                }
                throw Fjel5.ul9uLJUM();
            }
            while (i3 < 10) {
                int i6 = this.UgSSdblux;
                if (i6 == this.ul9uLJUM) {
                    throw Fjel5.HFMOOd6dn();
                }
                this.UgSSdblux = i6 + 1;
                if (bArr[i6] < 0) {
                    i3++;
                }
            }
            throw Fjel5.ul9uLJUM();
            return true;
        }
        if (i2 == 1) {
            DeqBrqJkz(8);
            return true;
        }
        if (i2 == 2) {
            DeqBrqJkz(LjzdkTaiR());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw Fjel5.ezDzCv6();
            }
            DeqBrqJkz(4);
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

    public final long jFnKp() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.UgSSdblux;
            if (i2 == this.ul9uLJUM) {
                throw Fjel5.HFMOOd6dn();
            }
            this.UgSSdblux = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.ezDzCv6[i2] & 128) == 0) {
                return j;
            }
        }
        throw Fjel5.ul9uLJUM();
    }

    @Override // defpackage.KZyfnzK
    public final int l844Z() {
        int i = this.ADIKda;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - UgSSdblux();
    }

    @Override // defpackage.KZyfnzK
    public final long lfEweIeJ() {
        return BeCsUfuE();
    }

    @Override // defpackage.KZyfnzK
    public final long nccOKIk2y() {
        return IexGxNR();
    }

    @Override // defpackage.KZyfnzK
    public final float qLct9R1Ik() {
        return Float.intBitsToFloat(Nz1TwXGk());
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
        return Nz1TwXGk();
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

    @Override // defpackage.KZyfnzK
    public final String wDcZsq() {
        int LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR > 0) {
            int i = this.ul9uLJUM;
            int i2 = this.UgSSdblux;
            if (LjzdkTaiR <= i - i2) {
                String l844Z = eGC1Ws.f6rOkeW.l844Z(this.ezDzCv6, i2, LjzdkTaiR);
                this.UgSSdblux += LjzdkTaiR;
                return l844Z;
            }
        }
        if (LjzdkTaiR == 0) {
            return "";
        }
        if (LjzdkTaiR <= 0) {
            throw Fjel5.l844Z();
        }
        throw Fjel5.HFMOOd6dn();
    }

    @Override // defpackage.KZyfnzK
    public final long wG8XtF() {
        return KZyfnzK.ul9uLJUM(BeCsUfuE());
    }

    @Override // defpackage.KZyfnzK
    public final int wZgCypW() {
        return LjzdkTaiR();
    }

    @Override // defpackage.KZyfnzK
    public final UG6npKp5 yzolvGg() {
        byte[] bArr;
        int LjzdkTaiR = LjzdkTaiR();
        byte[] bArr2 = this.ezDzCv6;
        if (LjzdkTaiR > 0) {
            int i = this.ul9uLJUM;
            int i2 = this.UgSSdblux;
            if (LjzdkTaiR <= i - i2) {
                UG6npKp5 pCMOplmOO = OHcOk.pCMOplmOO(bArr2, i2, LjzdkTaiR);
                this.UgSSdblux += LjzdkTaiR;
                return pCMOplmOO;
            }
        }
        if (LjzdkTaiR == 0) {
            return OHcOk.AAWjF6fH;
        }
        if (LjzdkTaiR > 0) {
            int i3 = this.ul9uLJUM;
            int i4 = this.UgSSdblux;
            if (LjzdkTaiR <= i3 - i4) {
                int i5 = LjzdkTaiR + i4;
                this.UgSSdblux = i5;
                bArr = Arrays.copyOfRange(bArr2, i4, i5);
                UG6npKp5 uG6npKp5 = OHcOk.AAWjF6fH;
                return new UG6npKp5(bArr);
            }
        }
        if (LjzdkTaiR > 0) {
            throw Fjel5.HFMOOd6dn();
        }
        if (LjzdkTaiR != 0) {
            throw Fjel5.l844Z();
        }
        bArr = piv5era.whjgU;
        UG6npKp5 uG6npKp52 = OHcOk.AAWjF6fH;
        return new UG6npKp5(bArr);
    }
}
