package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class dHJSh extends KZyfnzK {
    public int AAWjF6fH = Integer.MAX_VALUE;
    public int ADIKda;
    public final long HFMOOd6dn;
    public long UgSSdblux;
    public final ByteBuffer ezDzCv6;
    public long l844Z;
    public int pCMOplmOO;
    public final long ul9uLJUM;

    public dHJSh(ByteBuffer byteBuffer, boolean Ads_z) {
        this.ezDzCv6 = byteBuffer;
        long AAWjF6fH = tZL2OfSd.ezDzCv6.AAWjF6fH(tZL2OfSd.HFMOOd6dn, byteBuffer);
        this.ul9uLJUM = AAWjF6fH;
        this.l844Z = byteBuffer.limit() + AAWjF6fH;
        long position = AAWjF6fH + byteBuffer.position();
        this.UgSSdblux = position;
        this.HFMOOd6dn = position;
    }

    @Override // defpackage.KZyfnzK
    public final void AAWjF6fH(int i) {
        this.AAWjF6fH = i;
        HyZdy();
    }

    public final long BeCsUfuE() {
        long j;
        long j2;
        long j3;
        int i;
        long j4 = this.UgSSdblux;
        if (this.l844Z != j4) {
            long j5 = 1 + j4;
            kafUJK kafujk = tZL2OfSd.ezDzCv6;
            byte l844Z = kafujk.l844Z(j4);
            if (l844Z >= 0) {
                this.UgSSdblux = j5;
                return l844Z;
            }
            if (this.l844Z - j5 >= 9) {
                long j6 = 2 + j4;
                int l844Z2 = (kafujk.l844Z(j5) << 7) ^ l844Z;
                if (l844Z2 >= 0) {
                    long j7 = 3 + j4;
                    int l844Z3 = l844Z2 ^ (kafujk.l844Z(j6) << 14);
                    if (l844Z3 >= 0) {
                        j = l844Z3 ^ 16256;
                    } else {
                        j6 = j4 + 4;
                        int l844Z4 = l844Z3 ^ (kafujk.l844Z(j7) << 21);
                        if (l844Z4 < 0) {
                            i = (-2080896) ^ l844Z4;
                        } else {
                            j7 = 5 + j4;
                            long l844Z5 = l844Z4 ^ (kafujk.l844Z(j6) << 28);
                            if (l844Z5 < 0) {
                                long j8 = 6 + j4;
                                long l844Z6 = l844Z5 ^ (kafujk.l844Z(j7) << 35);
                                if (l844Z6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = 7 + j4;
                                    l844Z5 = l844Z6 ^ (kafujk.l844Z(j8) << 42);
                                    if (l844Z5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j8 = 8 + j4;
                                        l844Z6 = l844Z5 ^ (kafujk.l844Z(j7) << 49);
                                        if (l844Z6 >= 0) {
                                            long j9 = j4 + 9;
                                            long l844Z7 = (l844Z6 ^ (kafujk.l844Z(j8) << 56)) ^ 71499008037633920L;
                                            if (l844Z7 < 0) {
                                                long j10 = j4 + 10;
                                                if (kafujk.l844Z(j9) >= 0) {
                                                    j6 = j10;
                                                    j = l844Z7;
                                                }
                                            } else {
                                                j = l844Z7;
                                                j6 = j9;
                                            }
                                            this.UgSSdblux = j6;
                                            return j;
                                        }
                                        j2 = -558586000294016L;
                                    }
                                }
                                j = j2 ^ l844Z6;
                                j6 = j8;
                                this.UgSSdblux = j6;
                                return j;
                            }
                            j3 = 266354560;
                            j = j3 ^ l844Z5;
                        }
                    }
                    j6 = j7;
                    this.UgSSdblux = j6;
                    return j;
                }
                i = l844Z2 ^ (-128);
                j = i;
                this.UgSSdblux = j6;
                return j;
            }
        }
        return jFnKp();
    }

    public final void DeqBrqJkz(int i) {
        if (i >= 0) {
            long j = this.l844Z;
            long j2 = this.UgSSdblux;
            if (i <= ((int) (j - j2))) {
                this.UgSSdblux = j2 + i;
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
        return this.UgSSdblux == this.l844Z;
    }

    public final void HyZdy() {
        long j = this.l844Z + this.pCMOplmOO;
        this.l844Z = j;
        int i = (int) (j - this.HFMOOd6dn);
        int i2 = this.AAWjF6fH;
        if (i <= i2) {
            this.pCMOplmOO = 0;
            return;
        }
        int i3 = i - i2;
        this.pCMOplmOO = i3;
        this.l844Z = j - i3;
    }

    public final long IexGxNR() {
        long j = this.UgSSdblux;
        if (this.l844Z - j < 8) {
            throw Fjel5.HFMOOd6dn();
        }
        this.UgSSdblux = 8 + j;
        kafUJK kafujk = tZL2OfSd.ezDzCv6;
        return ((kafujk.l844Z(j + 7) & 255) << 56) | (kafujk.l844Z(j) & 255) | ((kafujk.l844Z(1 + j) & 255) << 8) | ((kafujk.l844Z(2 + j) & 255) << 16) | ((kafujk.l844Z(3 + j) & 255) << 24) | ((kafujk.l844Z(4 + j) & 255) << 32) | ((kafujk.l844Z(5 + j) & 255) << 40) | ((kafujk.l844Z(6 + j) & 255) << 48);
    }

    @Override // defpackage.KZyfnzK
    public final int JDp16() {
        if (HFMOOd6dn()) {
            this.ADIKda = 0;
            return 0;
        }
        int LjzdkTaiR = LjzdkTaiR();
        this.ADIKda = LjzdkTaiR;
        if ((LjzdkTaiR >>> 3) != 0) {
            return LjzdkTaiR;
        }
        throw Fjel5.f6rOkeW();
    }

    @Override // defpackage.KZyfnzK
    public final int K9OlLG() {
        return Nz1TwXGk();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.l844Z(r8) < 0) goto L34;
     */
    @Override // defpackage.KZyfnzK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int LjzdkTaiR() {
        int i;
        long j = this.UgSSdblux;
        if (this.l844Z != j) {
            long j2 = 1 + j;
            kafUJK kafujk = tZL2OfSd.ezDzCv6;
            byte l844Z = kafujk.l844Z(j);
            if (l844Z >= 0) {
                this.UgSSdblux = j2;
                return l844Z;
            }
            if (this.l844Z - j2 >= 9) {
                long j3 = 2 + j;
                int l844Z2 = (kafujk.l844Z(j2) << 7) ^ l844Z;
                if (l844Z2 < 0) {
                    i = l844Z2 ^ (-128);
                } else {
                    long j4 = 3 + j;
                    int l844Z3 = l844Z2 ^ (kafujk.l844Z(j3) << 14);
                    if (l844Z3 >= 0) {
                        i = l844Z3 ^ 16256;
                    } else {
                        j3 = j + 4;
                        int l844Z4 = l844Z3 ^ (kafujk.l844Z(j4) << 21);
                        if (l844Z4 < 0) {
                            i = (-2080896) ^ l844Z4;
                        } else {
                            j4 = 5 + j;
                            byte l844Z5 = kafujk.l844Z(j3);
                            int i2 = (l844Z4 ^ (l844Z5 << 28)) ^ 266354560;
                            if (l844Z5 < 0) {
                                j3 = j + 6;
                                if (kafujk.l844Z(j4) < 0) {
                                    j4 = 7 + j;
                                    if (kafujk.l844Z(j3) < 0) {
                                        j3 = j + 8;
                                        if (kafujk.l844Z(j4) < 0) {
                                            long j5 = 9 + j;
                                            if (kafujk.l844Z(j3) < 0) {
                                                j3 = j + 10;
                                            } else {
                                                i = i2;
                                                j3 = j5;
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            i = i2;
                        }
                    }
                    j3 = j4;
                }
                this.UgSSdblux = j3;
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
        long j = this.UgSSdblux;
        if (this.l844Z - j < 4) {
            throw Fjel5.HFMOOd6dn();
        }
        this.UgSSdblux = 4 + j;
        kafUJK kafujk = tZL2OfSd.ezDzCv6;
        return ((kafujk.l844Z(j + 3) & 255) << 24) | (kafujk.l844Z(j) & 255) | ((kafujk.l844Z(1 + j) & 255) << 8) | ((kafujk.l844Z(2 + j) & 255) << 16);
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
        int i2 = this.AAWjF6fH;
        if (UgSSdblux > i2) {
            throw Fjel5.HFMOOd6dn();
        }
        this.AAWjF6fH = UgSSdblux;
        HyZdy();
        return i2;
    }

    @Override // defpackage.KZyfnzK
    public final int UgSSdblux() {
        return (int) (this.UgSSdblux - this.HFMOOd6dn);
    }

    @Override // defpackage.KZyfnzK
    public final long VqSO4Lt() {
        return IexGxNR();
    }

    @Override // defpackage.KZyfnzK
    public final String YjE2wtb2() {
        int LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR > 0) {
            long j = this.l844Z;
            long j2 = this.UgSSdblux;
            if (LjzdkTaiR <= ((int) (j - j2))) {
                byte[] bArr = new byte[LjzdkTaiR];
                long j3 = LjzdkTaiR;
                tZL2OfSd.ezDzCv6.ezDzCv6(j2, bArr, j3);
                String str = new String(bArr, piv5era.f6rOkeW);
                this.UgSSdblux += j3;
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
        if (this.ADIKda != i) {
            throw new Fjel5("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.KZyfnzK
    public final boolean j8bBm6Bc(int i) {
        int JDp16;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (((int) (this.l844Z - this.UgSSdblux)) >= 10) {
                while (i3 < 10) {
                    long j = this.UgSSdblux;
                    this.UgSSdblux = j + 1;
                    if (tZL2OfSd.ezDzCv6.l844Z(j) < 0) {
                        i3++;
                    }
                }
                throw Fjel5.ul9uLJUM();
            }
            while (i3 < 10) {
                long j2 = this.UgSSdblux;
                if (j2 == this.l844Z) {
                    throw Fjel5.HFMOOd6dn();
                }
                this.UgSSdblux = j2 + 1;
                if (tZL2OfSd.ezDzCv6.l844Z(j2) < 0) {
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
            long j2 = this.UgSSdblux;
            if (j2 == this.l844Z) {
                throw Fjel5.HFMOOd6dn();
            }
            this.UgSSdblux = 1 + j2;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((tZL2OfSd.ezDzCv6.l844Z(j2) & 128) == 0) {
                return j;
            }
        }
        throw Fjel5.ul9uLJUM();
    }

    @Override // defpackage.KZyfnzK
    public final int l844Z() {
        int i = this.AAWjF6fH;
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
        String UgSSdblux;
        long j;
        byte l844Z;
        byte l844Z2;
        int LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR > 0) {
            long j2 = this.l844Z;
            long j3 = this.UgSSdblux;
            if (LjzdkTaiR <= ((int) (j2 - j3))) {
                int i = (int) (j3 - this.ul9uLJUM);
                EffectDef_bapWYK bapwyk = eGC1Ws.f6rOkeW;
                bapwyk.getClass();
                ByteBuffer byteBuffer = this.ezDzCv6;
                if (byteBuffer.hasArray()) {
                    UgSSdblux = bapwyk.l844Z(byteBuffer.array(), byteBuffer.arrayOffset() + i, LjzdkTaiR);
                } else if (byteBuffer.isDirect()) {
                    switch (bapwyk.f6rOkeW) {
                        case 0:
                            UgSSdblux = EffectDef_bapWYK.UgSSdblux(byteBuffer, i, LjzdkTaiR);
                            break;
                        default:
                            if ((i | LjzdkTaiR | ((byteBuffer.limit() - i) - LjzdkTaiR)) < 0) {
                                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(LjzdkTaiR)));
                            }
                            long AAWjF6fH = tZL2OfSd.ezDzCv6.AAWjF6fH(tZL2OfSd.HFMOOd6dn, byteBuffer) + i;
                            long j4 = LjzdkTaiR + AAWjF6fH;
                            char[] cArr = new char[LjzdkTaiR];
                            int i2 = 0;
                            while (true) {
                                j = 1;
                                if (AAWjF6fH < j4 && (l844Z2 = tZL2OfSd.ezDzCv6.l844Z(AAWjF6fH)) >= 0) {
                                    AAWjF6fH++;
                                    cArr[i2] = (char) l844Z2;
                                    i2++;
                                }
                            }
                            int i3 = i2;
                            while (AAWjF6fH < j4) {
                                long j5 = AAWjF6fH + j;
                                kafUJK kafujk = tZL2OfSd.ezDzCv6;
                                byte l844Z3 = kafujk.l844Z(AAWjF6fH);
                                if (l844Z3 >= 0) {
                                    int i4 = i3 + 1;
                                    cArr[i3] = (char) l844Z3;
                                    while (j5 < j4 && (l844Z = tZL2OfSd.ezDzCv6.l844Z(j5)) >= 0) {
                                        j5 += j;
                                        cArr[i4] = (char) l844Z;
                                        i4++;
                                    }
                                    i3 = i4;
                                } else if (l844Z3 < -32) {
                                    if (j5 >= j4) {
                                        throw Fjel5.whjgU();
                                    }
                                    EffectDef_naDfNLY.ul9uLJUM(l844Z3, kafujk.l844Z(j5), cArr, i3);
                                    i3++;
                                    j5 = AAWjF6fH + 2;
                                } else if (l844Z3 < -16) {
                                    if (j5 >= j4 - j) {
                                        throw Fjel5.whjgU();
                                    }
                                    EffectDef_naDfNLY.l844Z(l844Z3, kafujk.l844Z(j5), kafujk.l844Z(AAWjF6fH + 2), cArr, i3);
                                    j5 = AAWjF6fH + 3;
                                    i3++;
                                } else {
                                    if (j5 >= j4 - 2) {
                                        throw Fjel5.whjgU();
                                    }
                                    long j6 = AAWjF6fH;
                                    EffectDef_naDfNLY.ezDzCv6(l844Z3, kafujk.l844Z(j5), kafujk.l844Z(AAWjF6fH + 2), kafujk.l844Z(j6 + 3), cArr, i3);
                                    i3 += 2;
                                    j5 = 4 + j6;
                                }
                                AAWjF6fH = j5;
                                j = 1;
                            }
                            UgSSdblux = new String(cArr, 0, i3);
                            break;
                    }
                } else {
                    UgSSdblux = EffectDef_bapWYK.UgSSdblux(byteBuffer, i, LjzdkTaiR);
                }
                this.UgSSdblux += LjzdkTaiR;
                return UgSSdblux;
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
        int LjzdkTaiR = LjzdkTaiR();
        if (LjzdkTaiR > 0) {
            long j = this.l844Z;
            long j2 = this.UgSSdblux;
            if (LjzdkTaiR <= ((int) (j - j2))) {
                byte[] bArr = new byte[LjzdkTaiR];
                long j3 = LjzdkTaiR;
                tZL2OfSd.ezDzCv6.ezDzCv6(j2, bArr, j3);
                this.UgSSdblux += j3;
                UG6npKp5 uG6npKp5 = OHcOk.AAWjF6fH;
                return new UG6npKp5(bArr);
            }
        }
        if (LjzdkTaiR == 0) {
            return OHcOk.AAWjF6fH;
        }
        if (LjzdkTaiR < 0) {
            throw Fjel5.l844Z();
        }
        throw Fjel5.HFMOOd6dn();
    }
}
