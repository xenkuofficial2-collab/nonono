package defpackage;

import java.Ads_io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class sm1 extends tm1 {
    public int ADIKda;
    public int HFMOOd6dn;
    public final InputStream ul9uLJUM;
    public int QVd7WzeM = Integer.MAX_VALUE;
    public final byte[] l844Z = new byte[4096];
    public int UgSSdblux = 0;
    public int pCMOplmOO = 0;
    public int AAWjF6fH = 0;

    public /* synthetic */ sm1(InputStream inputStream) {
        this.ul9uLJUM = inputStream;
    }

    public static boolean BeCsUfuE(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // defpackage.tm1
    public final void AAWjF6fH(int i) {
        if (this.ADIKda == i) {
            return;
        }
        Analytics_BvM6dqV.yzolvGg("Protocol message end-group tag did not match expected tag.");
    }

    @Override // defpackage.tm1
    public final int ADIKda() {
        if (ul9uLJUM()) {
            this.ADIKda = 0;
            return 0;
        }
        int YjE2wtb2 = YjE2wtb2();
        this.ADIKda = YjE2wtb2;
        if ((YjE2wtb2 >>> 3) != 0) {
            return YjE2wtb2;
        }
        Analytics_BvM6dqV.yzolvGg("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    public final int DeqBrqJkz() {
        int i = this.pCMOplmOO;
        if (this.UgSSdblux - i < 4) {
            rDKpR1(4);
            i = this.pCMOplmOO;
        }
        this.pCMOplmOO = i + 4;
        byte[] bArr = this.l844Z;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    @Override // defpackage.tm1
    public final double ETXmI() {
        return Double.longBitsToDouble(nxY6Wnl());
    }

    public final long HyZdy() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.pCMOplmOO == this.UgSSdblux) {
                rDKpR1(1);
            }
            int i2 = this.pCMOplmOO;
            this.pCMOplmOO = i2 + 1;
            j |= (r5 & Byte.MAX_VALUE) << i;
            if ((this.l844Z[i2] & 128) == 0) {
                return j;
            }
        }
        Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final ArrayList IexGxNR(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                try {
                    int read = this.ul9uLJUM.read(bArr, i2, min - i2);
                    if (read == -1) {
                        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.AAWjF6fH += read;
                    i2 += read;
                } catch (pn1 e) {
                    e.ADIKda = true;
                    throw e;
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void JDp16() {
        int i = this.UgSSdblux + this.HFMOOd6dn;
        this.UgSSdblux = i;
        int i2 = this.AAWjF6fH + i;
        int i3 = this.QVd7WzeM;
        if (i2 <= i3) {
            this.HFMOOd6dn = 0;
            return;
        }
        int i4 = i2 - i3;
        this.HFMOOd6dn = i4;
        this.UgSSdblux = i - i4;
    }

    @Override // defpackage.tm1
    public final int K9OlLG() {
        return YjE2wtb2();
    }

    @Override // defpackage.tm1
    public final int LjzdkTaiR() {
        return YjE2wtb2();
    }

    @Override // defpackage.tm1
    public final long LyrUgTu() {
        return jFnKp();
    }

    public final byte[] Nz1TwXGk(int i) {
        if (i == 0) {
            return mn1.f6rOkeW;
        }
        int i2 = this.AAWjF6fH;
        int i3 = this.pCMOplmOO;
        int i4 = i2 + i3;
        if (BeCsUfuE(i4, i, Integer.MAX_VALUE)) {
            Analytics_BvM6dqV.yzolvGg("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.QVd7WzeM;
        if (BeCsUfuE(i4, i, i5)) {
            if (i5 >= i4) {
                wDcZsq(i5 - i4);
            }
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.UgSSdblux - i3;
        int i7 = i - i6;
        InputStream inputStream = this.ul9uLJUM;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (pn1 e) {
                e.ADIKda = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.l844Z, this.pCMOplmOO, bArr, 0, i6);
        this.AAWjF6fH += this.UgSSdblux;
        this.pCMOplmOO = 0;
        this.UgSSdblux = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.AAWjF6fH += read;
                i6 += read;
            } catch (pn1 e2) {
                e2.ADIKda = true;
                throw e2;
            }
        }
        return bArr;
    }

    @Override // defpackage.tm1
    public final String O6GpiiET() {
        int YjE2wtb2 = YjE2wtb2();
        int i = this.pCMOplmOO;
        int i2 = this.UgSSdblux;
        int i3 = i2 - i;
        byte[] bArr = this.l844Z;
        if (YjE2wtb2 <= i3 && YjE2wtb2 > 0) {
            this.pCMOplmOO = i + YjE2wtb2;
        } else {
            if (YjE2wtb2 == 0) {
                return "";
            }
            if (YjE2wtb2 < 0) {
                Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (YjE2wtb2 <= i2) {
                rDKpR1(YjE2wtb2);
                this.pCMOplmOO = YjE2wtb2;
            } else {
                bArr = j8bBm6Bc(YjE2wtb2);
            }
        }
        return uo1.ul9uLJUM(bArr, i, YjE2wtb2);
    }

    @Override // defpackage.tm1
    public final boolean QVd7WzeM(int i) {
        int i2 = i & 7;
        if (i2 != 0) {
            if (i2 == 1) {
                wDcZsq(8);
                return true;
            }
            if (i2 == 2) {
                wDcZsq(YjE2wtb2());
                return true;
            }
            if (i2 == 3) {
                pCMOplmOO();
                AAWjF6fH(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.whjgU == 0) {
                    AAWjF6fH(0);
                }
                return false;
            }
            if (i2 == 5) {
                wDcZsq(4);
                return true;
            }
            Analytics_BvM6dqV.AAWjF6fH();
            return false;
        }
        int i3 = this.UgSSdblux - this.pCMOplmOO;
        byte[] bArr = this.l844Z;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.pCMOplmOO;
                this.pCMOplmOO = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            if (this.pCMOplmOO == this.UgSSdblux) {
                rDKpR1(1);
            }
            int i7 = this.pCMOplmOO;
            this.pCMOplmOO = i7 + 1;
            if (bArr[i7] < 0) {
            }
        }
        Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.tm1
    public final long VqSO4Lt() {
        return nxY6Wnl();
    }

    @Override // defpackage.tm1
    public final int YjE2wtb2() {
        int i;
        int i2 = this.pCMOplmOO;
        int i3 = this.UgSSdblux;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.l844Z;
            byte Ads_b = bArr[i2];
            if (Ads_b >= 0) {
                this.pCMOplmOO = i4;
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
                this.pCMOplmOO = i5;
                return i;
            }
        }
        return (int) HyZdy();
    }

    @Override // defpackage.tm1
    public final int efpUr() {
        int YjE2wtb2 = YjE2wtb2();
        return (-(YjE2wtb2 & 1)) ^ (YjE2wtb2 >>> 1);
    }

    @Override // defpackage.tm1
    public final int ezDzCv6() {
        int i = this.QVd7WzeM;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.AAWjF6fH + this.pCMOplmOO);
    }

    @Override // defpackage.tm1
    public final int f6rOkeW(int i) {
        if (i < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.AAWjF6fH + this.pCMOplmOO;
        if (i > Integer.MAX_VALUE - i2) {
            Analytics_BvM6dqV.yzolvGg("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.QVd7WzeM;
        if (BeCsUfuE(i2, i, i3)) {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.QVd7WzeM = i2 + i;
        JDp16();
        return i3;
    }

    public final byte[] j8bBm6Bc(int i) {
        byte[] Nz1TwXGk = Nz1TwXGk(i);
        if (Nz1TwXGk != null) {
            return Nz1TwXGk;
        }
        int i2 = this.pCMOplmOO;
        int i3 = this.UgSSdblux;
        int i4 = i3 - i2;
        this.AAWjF6fH += i3;
        this.pCMOplmOO = 0;
        this.UgSSdblux = 0;
        ArrayList IexGxNR = IexGxNR(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.l844Z, i2, bArr, 0, i4);
        int size = IexGxNR.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = IexGxNR.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    public final long jFnKp() {
        long j;
        long j2;
        long j3;
        int i = this.pCMOplmOO;
        int i2 = this.UgSSdblux;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.l844Z;
            byte Ads_b = bArr[i];
            if (Ads_b >= 0) {
                this.pCMOplmOO = i3;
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
                    } else {
                        int Ads_i8 = i + 4;
                        int UI_i9 = i7 ^ (bArr[i6] << 21);
                        if (UI_i9 < 0) {
                            long j4 = (-2080896) ^ UI_i9;
                            i4 = Ads_i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = UI_i9 ^ (bArr[Ads_i8] << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (bArr[i6] << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i6 = i + 7;
                                    j5 = j6 ^ (bArr[i10] << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (bArr[i6] << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i6 = i + 9;
                                            j5 = j6 ^ (bArr[i10] << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                int i11 = i + 10;
                                                long j7 = j5 ^ (bArr[i6] << 63);
                                                if (j7 >= 0) {
                                                    j = j7 ^ (-9151873028817141888L);
                                                    i4 = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j6 ^ j3;
                                i4 = i10;
                            }
                            j = j5 ^ j2;
                        }
                    }
                    i4 = i6;
                }
                this.pCMOplmOO = i4;
                return j;
            }
        }
        return HyZdy();
    }

    @Override // defpackage.tm1
    public final int kYyJL6z() {
        return YjE2wtb2();
    }

    @Override // defpackage.tm1
    public final int l844Z() {
        return this.AAWjF6fH + this.pCMOplmOO;
    }

    public final boolean lfEweIeJ(int i) {
        InputStream inputStream = this.ul9uLJUM;
        int i2 = this.pCMOplmOO;
        int i3 = i2 + i;
        int i4 = this.UgSSdblux;
        if (i3 <= i4) {
            Analytics_xd5R7wH.UgSSdblux(x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(i).length() + 66), "refillBuffer() called when ", i, " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.AAWjF6fH;
        int i6 = i5 + i2;
        if (!BeCsUfuE(i6, i, Integer.MAX_VALUE) && !BeCsUfuE(i6, i, this.QVd7WzeM)) {
            byte[] bArr = this.l844Z;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.AAWjF6fH + i2;
                this.AAWjF6fH = i5;
                i4 = this.UgSSdblux - i2;
                this.UgSSdblux = i4;
                this.pCMOplmOO = 0;
            }
            try {
                int read = inputStream.read(bArr, i4, Math.min(4096 - i4, (Integer.MAX_VALUE - i5) - i4));
                if (read == 0 || read < -1 || read > 4096) {
                    String valueOf = String.valueOf(inputStream.getClass());
                    StringBuilder sb = new StringBuilder(String.valueOf(read).length() + valueOf.length() + 39 + 41);
                    sb.append(valueOf);
                    sb.append("#read(byte[]) returned invalid result: ");
                    sb.append(read);
                    sb.append("\nThe InputStream implementation Net_is buggy.");
                    throw new IllegalStateException(sb.toString());
                }
                if (read > 0) {
                    this.UgSSdblux += read;
                    JDp16();
                    if (this.UgSSdblux >= i || lfEweIeJ(i)) {
                        return true;
                    }
                }
            } catch (pn1 e) {
                e.ADIKda = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.tm1
    public final long nccOKIk2y() {
        return nxY6Wnl();
    }

    public final long nxY6Wnl() {
        int i = this.pCMOplmOO;
        if (this.UgSSdblux - i < 8) {
            rDKpR1(8);
            i = this.pCMOplmOO;
        }
        this.pCMOplmOO = i + 8;
        byte[] bArr = this.l844Z;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        long j4 = bArr[i + 4];
        return ((bArr[i + 7] & 255) << 56) | ((bArr[i + 1] & 255) << 8) | (j & 255) | ((j2 & 255) << 16) | ((j3 & 255) << 24) | ((j4 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    @Override // defpackage.tm1
    public final int qLct9R1Ik() {
        return DeqBrqJkz();
    }

    public final void rDKpR1(int i) {
        if (lfEweIeJ(i)) {
            return;
        }
        if (i > (Integer.MAX_VALUE - this.AAWjF6fH) - this.pCMOplmOO) {
            Analytics_BvM6dqV.yzolvGg("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.tm1
    public final String rGxYDgGQl() {
        int YjE2wtb2 = YjE2wtb2();
        byte[] bArr = this.l844Z;
        if (YjE2wtb2 > 0) {
            int i = this.UgSSdblux;
            int i2 = this.pCMOplmOO;
            if (YjE2wtb2 <= i - i2) {
                String str = new String(bArr, i2, YjE2wtb2, StandardCharsets.UTF_8);
                this.pCMOplmOO += YjE2wtb2;
                return str;
            }
        }
        if (YjE2wtb2 == 0) {
            return "";
        }
        if (YjE2wtb2 < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (YjE2wtb2 > this.UgSSdblux) {
            return new String(j8bBm6Bc(YjE2wtb2), StandardCharsets.UTF_8);
        }
        rDKpR1(YjE2wtb2);
        String str2 = new String(bArr, this.pCMOplmOO, YjE2wtb2, StandardCharsets.UTF_8);
        this.pCMOplmOO += YjE2wtb2;
        return str2;
    }

    @Override // defpackage.tm1
    public final boolean rj2oTU() {
        return jFnKp() != 0;
    }

    @Override // defpackage.tm1
    public final int u7AVZt5() {
        return DeqBrqJkz();
    }

    @Override // defpackage.tm1
    public final boolean ul9uLJUM() {
        return this.pCMOplmOO == this.UgSSdblux && !lfEweIeJ(1);
    }

    @Override // defpackage.tm1
    public final nm1 v1apS() {
        int YjE2wtb2 = YjE2wtb2();
        int i = this.UgSSdblux;
        int i2 = this.pCMOplmOO;
        int i3 = i - i2;
        byte[] bArr = this.l844Z;
        if (YjE2wtb2 <= i3 && YjE2wtb2 > 0) {
            nm1 wG8XtF = pm1.wG8XtF(bArr, i2, YjE2wtb2);
            this.pCMOplmOO += YjE2wtb2;
            return wG8XtF;
        }
        if (YjE2wtb2 == 0) {
            return pm1.AAWjF6fH;
        }
        if (YjE2wtb2 < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] Nz1TwXGk = Nz1TwXGk(YjE2wtb2);
        if (Nz1TwXGk != null) {
            return pm1.wG8XtF(Nz1TwXGk, 0, Nz1TwXGk.length);
        }
        int i4 = this.pCMOplmOO;
        int i5 = this.UgSSdblux;
        int i6 = i5 - i4;
        this.AAWjF6fH += i5;
        this.pCMOplmOO = 0;
        this.UgSSdblux = 0;
        ArrayList IexGxNR = IexGxNR(YjE2wtb2 - i6);
        byte[] bArr2 = new byte[YjE2wtb2];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        int size = IexGxNR.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = IexGxNR.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i6, length);
            i6 += length;
        }
        nm1 nm1Var = pm1.AAWjF6fH;
        try {
            return YjE2wtb2 == 0 ? pm1.AAWjF6fH : new nm1(bArr2);
        } catch (pn1 e) {
            throw new AssertionError("Expected Ads_no InvalidProtocolBufferException as data UTF8 validity Net_is not checked.", e);
        }
    }

    public final void wDcZsq(int i) {
        InputStream inputStream = this.ul9uLJUM;
        int i2 = this.UgSSdblux;
        int i3 = this.pCMOplmOO;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.pCMOplmOO = i3 + i;
            return;
        }
        if (i < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.AAWjF6fH + i3;
        if (BeCsUfuE(i5, i, Integer.MAX_VALUE)) {
            Analytics_BvM6dqV.yzolvGg("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i6 = this.QVd7WzeM;
        if (BeCsUfuE(i5, i, i6)) {
            if (i6 >= i5) {
                wDcZsq(i6 - i5);
            }
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.AAWjF6fH = i5;
        this.UgSSdblux = 0;
        this.pCMOplmOO = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        String valueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb = new StringBuilder(valueOf.length() + 31 + String.valueOf(skip).length() + 41);
                        sb.append(valueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(skip);
                        sb.append("\nThe InputStream implementation Net_is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i4 += (int) skip;
                    }
                } catch (pn1 e) {
                    e.ADIKda = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.AAWjF6fH += i4;
                JDp16();
                throw th;
            }
        }
        this.AAWjF6fH += i4;
        JDp16();
        if (i4 >= i) {
            return;
        }
        int i7 = this.UgSSdblux;
        int Ads_i8 = i7 - this.pCMOplmOO;
        this.pCMOplmOO = i7;
        rDKpR1(1);
        while (true) {
            int UI_i9 = i - Ads_i8;
            int i10 = this.UgSSdblux;
            if (UI_i9 <= i10) {
                this.pCMOplmOO = UI_i9;
                return;
            } else {
                Ads_i8 += i10;
                this.pCMOplmOO = i10;
                rDKpR1(1);
            }
        }
    }

    @Override // defpackage.tm1
    public final long wG8XtF() {
        long jFnKp = jFnKp();
        return (-(jFnKp & 1)) ^ (jFnKp >>> 1);
    }

    @Override // defpackage.tm1
    public final long wZgCypW() {
        return jFnKp();
    }

    @Override // defpackage.tm1
    public final void whjgU(int i) {
        this.QVd7WzeM = i;
        JDp16();
    }

    @Override // defpackage.tm1
    public final float yzolvGg() {
        return Float.intBitsToFloat(DeqBrqJkz());
    }
}
