package defpackage;

import java.Ads_io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class KwDtno extends IkXwYNXjC {
    public final byte[] ETXmI;
    public int K9OlLG;
    public int LyrUgTu;
    public final FileInputStream QVd7WzeM;
    public int VqSO4Lt;
    public int qLct9R1Ik = Integer.MAX_VALUE;
    public int wZgCypW;
    public int yzolvGg;

    public KwDtno(FileInputStream fileInputStream) {
        Charset charset = rrq6Us.f6rOkeW;
        this.QVd7WzeM = fileInputStream;
        this.ETXmI = new byte[4096];
        this.yzolvGg = 0;
        this.wZgCypW = 0;
        this.VqSO4Lt = 0;
    }

    @Override // defpackage.IkXwYNXjC
    public final void AAWjF6fH(int i) {
        this.qLct9R1Ik = i;
        udFZ2CUi();
    }

    public final ArrayList BeCsUfuE(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.QVd7WzeM.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw aQyFXlK.l844Z();
                }
                this.VqSO4Lt += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int DeqBrqJkz() {
        int i;
        int i2 = this.wZgCypW;
        int i3 = this.yzolvGg;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.ETXmI;
            byte Ads_b = bArr[i2];
            if (Ads_b >= 0) {
                this.wZgCypW = i4;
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
                this.wZgCypW = i5;
                return i;
            }
        }
        return (int) vnhhF08tq();
    }

    @Override // defpackage.IkXwYNXjC
    public final boolean ETXmI() {
        return nxY6Wnl() != 0;
    }

    public final long HyZdy() {
        int i = this.wZgCypW;
        if (this.yzolvGg - i < 8) {
            NypfFTf(8);
            i = this.wZgCypW;
        }
        this.wZgCypW = i + 8;
        byte[] bArr = this.ETXmI;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public final byte[] IexGxNR(int i) {
        if (i == 0) {
            return rrq6Us.whjgU;
        }
        if (i < 0) {
            throw aQyFXlK.ul9uLJUM();
        }
        int i2 = this.VqSO4Lt;
        int i3 = this.wZgCypW;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new aQyFXlK("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.qLct9R1Ik;
        if (i4 > i5) {
            w1oFEcp8((i5 - i2) - i3);
            throw aQyFXlK.l844Z();
        }
        int i6 = this.yzolvGg - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.QVd7WzeM;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (aQyFXlK e) {
                e.ADIKda = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.ETXmI, this.wZgCypW, bArr, 0, i6);
        this.VqSO4Lt += this.yzolvGg;
        this.wZgCypW = 0;
        this.yzolvGg = 0;
        while (i6 < i) {
            try {
                int read = fileInputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw aQyFXlK.l844Z();
                }
                this.VqSO4Lt += read;
                i6 += read;
            } catch (aQyFXlK e2) {
                e2.ADIKda = true;
                throw e2;
            }
        }
        return bArr;
    }

    @Override // defpackage.IkXwYNXjC
    public final int K9OlLG() {
        return jFnKp();
    }

    @Override // defpackage.IkXwYNXjC
    public final int LjzdkTaiR() {
        int DeqBrqJkz = DeqBrqJkz();
        return (-(DeqBrqJkz & 1)) ^ (DeqBrqJkz >>> 1);
    }

    @Override // defpackage.IkXwYNXjC
    public final double LyrUgTu() {
        return Double.longBitsToDouble(HyZdy());
    }

    public final void NypfFTf(int i) {
        if (UhKhm3qDn(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.VqSO4Lt) - this.wZgCypW) {
            throw aQyFXlK.l844Z();
        }
        throw new aQyFXlK("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final byte[] Nz1TwXGk(int i) {
        byte[] IexGxNR = IexGxNR(i);
        if (IexGxNR != null) {
            return IexGxNR;
        }
        int i2 = this.wZgCypW;
        int i3 = this.yzolvGg;
        int i4 = i3 - i2;
        this.VqSO4Lt += i3;
        this.wZgCypW = 0;
        this.yzolvGg = 0;
        ArrayList BeCsUfuE = BeCsUfuE(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.ETXmI, i2, bArr, 0, i4);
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

    @Override // defpackage.IkXwYNXjC
    public final int O6GpiiET() {
        return jFnKp();
    }

    @Override // defpackage.IkXwYNXjC
    public final int QVd7WzeM(int i) {
        if (i < 0) {
            throw aQyFXlK.ul9uLJUM();
        }
        int i2 = this.VqSO4Lt + this.wZgCypW + i;
        if (i2 < 0) {
            throw new aQyFXlK("Failed to parse the message.");
        }
        int i3 = this.qLct9R1Ik;
        if (i2 > i3) {
            throw aQyFXlK.l844Z();
        }
        this.qLct9R1Ik = i2;
        udFZ2CUi();
        return i3;
    }

    public final boolean UhKhm3qDn(int i) {
        FileInputStream fileInputStream = this.QVd7WzeM;
        int i2 = this.wZgCypW;
        int i3 = i2 + i;
        int i4 = this.yzolvGg;
        if (i3 <= i4) {
            Analytics_xd5R7wH.UgSSdblux(lwH0w.ADIKda(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.VqSO4Lt;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.qLct9R1Ik) {
            byte[] bArr = this.ETXmI;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.VqSO4Lt += i2;
                this.yzolvGg -= i2;
                this.wZgCypW = 0;
            }
            int i6 = this.yzolvGg;
            try {
                int read = fileInputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.VqSO4Lt) - i6));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation Net_is buggy.");
                }
                if (read > 0) {
                    this.yzolvGg += read;
                    udFZ2CUi();
                    if (this.yzolvGg >= i) {
                        return true;
                    }
                    return UhKhm3qDn(i);
                }
            } catch (aQyFXlK e) {
                e.ADIKda = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.IkXwYNXjC
    public final long VqSO4Lt() {
        return HyZdy();
    }

    @Override // defpackage.IkXwYNXjC
    public final long YjE2wtb2() {
        return nxY6Wnl();
    }

    @Override // defpackage.IkXwYNXjC
    public final int efpUr() {
        if (ul9uLJUM()) {
            this.K9OlLG = 0;
            return 0;
        }
        int DeqBrqJkz = DeqBrqJkz();
        this.K9OlLG = DeqBrqJkz;
        if ((DeqBrqJkz >>> 3) != 0) {
            return DeqBrqJkz;
        }
        throw new aQyFXlK("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.IkXwYNXjC
    public final int ezDzCv6() {
        return this.VqSO4Lt + this.wZgCypW;
    }

    public final int jFnKp() {
        int i = this.wZgCypW;
        if (this.yzolvGg - i < 4) {
            NypfFTf(4);
            i = this.wZgCypW;
        }
        this.wZgCypW = i + 4;
        byte[] bArr = this.ETXmI;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    @Override // defpackage.IkXwYNXjC
    public final long kYyJL6z() {
        long nxY6Wnl = nxY6Wnl();
        return (-(nxY6Wnl & 1)) ^ (nxY6Wnl >>> 1);
    }

    @Override // defpackage.IkXwYNXjC
    public final String nccOKIk2y() {
        int DeqBrqJkz = DeqBrqJkz();
        int i = this.wZgCypW;
        int i2 = this.yzolvGg;
        int i3 = i2 - i;
        byte[] bArr = this.ETXmI;
        if (DeqBrqJkz <= i3 && DeqBrqJkz > 0) {
            this.wZgCypW = i + DeqBrqJkz;
        } else {
            if (DeqBrqJkz == 0) {
                return "";
            }
            if (DeqBrqJkz < 0) {
                throw aQyFXlK.ul9uLJUM();
            }
            i = 0;
            if (DeqBrqJkz <= i2) {
                NypfFTf(DeqBrqJkz);
                this.wZgCypW = DeqBrqJkz;
            } else {
                bArr = Nz1TwXGk(DeqBrqJkz);
            }
        }
        return ukcAn.f6rOkeW.VqSO4Lt(bArr, i, DeqBrqJkz);
    }

    public final long nxY6Wnl() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.wZgCypW;
        int i2 = this.yzolvGg;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.ETXmI;
            byte Ads_b = bArr[i];
            if (Ads_b >= 0) {
                this.wZgCypW = i3;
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
                this.wZgCypW = i4;
                return j;
            }
        }
        return vnhhF08tq();
    }

    @Override // defpackage.IkXwYNXjC
    public final float qLct9R1Ik() {
        return Float.intBitsToFloat(jFnKp());
    }

    @Override // defpackage.IkXwYNXjC
    public final long rGxYDgGQl() {
        return nxY6Wnl();
    }

    @Override // defpackage.IkXwYNXjC
    public final int rj2oTU() {
        return DeqBrqJkz();
    }

    @Override // defpackage.IkXwYNXjC
    public final String u7AVZt5() {
        int DeqBrqJkz = DeqBrqJkz();
        byte[] bArr = this.ETXmI;
        if (DeqBrqJkz > 0) {
            int i = this.yzolvGg;
            int i2 = this.wZgCypW;
            if (DeqBrqJkz <= i - i2) {
                String str = new String(bArr, i2, DeqBrqJkz, rrq6Us.f6rOkeW);
                this.wZgCypW += DeqBrqJkz;
                return str;
            }
        }
        if (DeqBrqJkz == 0) {
            return "";
        }
        if (DeqBrqJkz < 0) {
            throw aQyFXlK.ul9uLJUM();
        }
        if (DeqBrqJkz > this.yzolvGg) {
            return new String(Nz1TwXGk(DeqBrqJkz), rrq6Us.f6rOkeW);
        }
        NypfFTf(DeqBrqJkz);
        String str2 = new String(bArr, this.wZgCypW, DeqBrqJkz, rrq6Us.f6rOkeW);
        this.wZgCypW += DeqBrqJkz;
        return str2;
    }

    public final void udFZ2CUi() {
        int i = this.yzolvGg + this.LyrUgTu;
        this.yzolvGg = i;
        int i2 = this.VqSO4Lt + i;
        int i3 = this.qLct9R1Ik;
        if (i2 <= i3) {
            this.LyrUgTu = 0;
            return;
        }
        int i4 = i2 - i3;
        this.LyrUgTu = i4;
        this.yzolvGg = i - i4;
    }

    @Override // defpackage.IkXwYNXjC
    public final boolean ul9uLJUM() {
        return this.wZgCypW == this.yzolvGg && !UhKhm3qDn(1);
    }

    @Override // defpackage.IkXwYNXjC
    public final long v1apS() {
        return HyZdy();
    }

    public final long vnhhF08tq() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.wZgCypW == this.yzolvGg) {
                NypfFTf(1);
            }
            int i2 = this.wZgCypW;
            this.wZgCypW = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.ETXmI[i2] & 128) == 0) {
                return j;
            }
        }
        throw aQyFXlK.ezDzCv6();
    }

    public final void w1oFEcp8(int i) {
        int i2 = this.yzolvGg;
        int i3 = this.wZgCypW;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.wZgCypW = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.QVd7WzeM;
        if (i < 0) {
            throw aQyFXlK.ul9uLJUM();
        }
        int i5 = this.VqSO4Lt;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int Ads_i8 = this.qLct9R1Ik;
        if (i7 > Ads_i8) {
            w1oFEcp8((Ads_i8 - i5) - i3);
            throw aQyFXlK.l844Z();
        }
        this.VqSO4Lt = i6;
        this.yzolvGg = 0;
        this.wZgCypW = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long skip = fileInputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation Net_is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i4 += (int) skip;
                    }
                } catch (aQyFXlK e) {
                    e.ADIKda = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.VqSO4Lt += i4;
                udFZ2CUi();
                throw th;
            }
        }
        this.VqSO4Lt += i4;
        udFZ2CUi();
        if (i4 >= i) {
            return;
        }
        int UI_i9 = this.yzolvGg;
        int i10 = UI_i9 - this.wZgCypW;
        this.wZgCypW = UI_i9;
        NypfFTf(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.yzolvGg;
            if (i11 <= i12) {
                this.wZgCypW = i11;
                return;
            } else {
                i10 += i12;
                this.wZgCypW = i12;
                NypfFTf(1);
            }
        }
    }

    @Override // defpackage.IkXwYNXjC
    public final boolean wDcZsq(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                w1oFEcp8(8);
                return true;
            }
            if (i2 == 2) {
                w1oFEcp8(DeqBrqJkz());
                return true;
            }
            if (i2 == 3) {
                JDp16();
                whjgU(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw aQyFXlK.whjgU();
            }
            w1oFEcp8(4);
            return true;
        }
        int i4 = this.yzolvGg - this.wZgCypW;
        byte[] bArr = this.ETXmI;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.wZgCypW;
                this.wZgCypW = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw aQyFXlK.ezDzCv6();
        }
        while (i3 < 10) {
            if (this.wZgCypW == this.yzolvGg) {
                NypfFTf(1);
            }
            int i6 = this.wZgCypW;
            this.wZgCypW = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw aQyFXlK.ezDzCv6();
        return true;
    }

    @Override // defpackage.IkXwYNXjC
    public final int wG8XtF() {
        return DeqBrqJkz();
    }

    @Override // defpackage.IkXwYNXjC
    public final int wZgCypW() {
        return DeqBrqJkz();
    }

    @Override // defpackage.IkXwYNXjC
    public final void whjgU(int i) {
        if (this.K9OlLG != i) {
            throw new aQyFXlK("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.IkXwYNXjC
    public final T7GWHzI yzolvGg() {
        int DeqBrqJkz = DeqBrqJkz();
        int i = this.yzolvGg;
        int i2 = this.wZgCypW;
        int i3 = i - i2;
        byte[] bArr = this.ETXmI;
        if (DeqBrqJkz <= i3 && DeqBrqJkz > 0) {
            T7GWHzI pCMOplmOO = T7GWHzI.pCMOplmOO(bArr, i2, DeqBrqJkz);
            this.wZgCypW += DeqBrqJkz;
            return pCMOplmOO;
        }
        if (DeqBrqJkz == 0) {
            return T7GWHzI.QVd7WzeM;
        }
        if (DeqBrqJkz < 0) {
            throw aQyFXlK.ul9uLJUM();
        }
        byte[] IexGxNR = IexGxNR(DeqBrqJkz);
        if (IexGxNR != null) {
            return T7GWHzI.pCMOplmOO(IexGxNR, 0, IexGxNR.length);
        }
        int i4 = this.wZgCypW;
        int i5 = this.yzolvGg;
        int i6 = i5 - i4;
        this.VqSO4Lt += i5;
        this.wZgCypW = 0;
        this.yzolvGg = 0;
        ArrayList BeCsUfuE = BeCsUfuE(DeqBrqJkz - i6);
        byte[] bArr2 = new byte[DeqBrqJkz];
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
        T7GWHzI t7GWHzI = T7GWHzI.QVd7WzeM;
        return new T7GWHzI(bArr2);
    }
}
