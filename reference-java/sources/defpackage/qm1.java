package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class qm1 extends tm1 {
    public int AAWjF6fH = Integer.MAX_VALUE;
    public int ADIKda;
    public int HFMOOd6dn;
    public int UgSSdblux;
    public final int l844Z;
    public final int pCMOplmOO;
    public final byte[] ul9uLJUM;

    public /* synthetic */ qm1(byte[] bArr, int i, int i2) {
        this.ul9uLJUM = bArr;
        int i3 = i2 + i;
        this.l844Z = i3;
        this.UgSSdblux = i3;
        this.HFMOOd6dn = i;
        this.pCMOplmOO = i;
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
        int rDKpR1 = rDKpR1();
        this.ADIKda = rDKpR1;
        if ((rDKpR1 >>> 3) != 0) {
            return rDKpR1;
        }
        Analytics_BvM6dqV.yzolvGg("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.tm1
    public final double ETXmI() {
        return Double.longBitsToDouble(wDcZsq());
    }

    public final void JDp16(int i) {
        if (i >= 0) {
            int i2 = this.UgSSdblux;
            int i3 = this.HFMOOd6dn;
            if (i <= i2 - i3) {
                this.HFMOOd6dn = i3 + i;
                return;
            }
        }
        if (i < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.tm1
    public final int K9OlLG() {
        return rDKpR1();
    }

    @Override // defpackage.tm1
    public final int LjzdkTaiR() {
        return rDKpR1();
    }

    @Override // defpackage.tm1
    public final long LyrUgTu() {
        return lfEweIeJ();
    }

    @Override // defpackage.tm1
    public final String O6GpiiET() {
        int rDKpR1 = rDKpR1();
        if (rDKpR1 > 0) {
            int i = this.UgSSdblux;
            int i2 = this.HFMOOd6dn;
            if (rDKpR1 <= i - i2) {
                String ul9uLJUM = uo1.ul9uLJUM(this.ul9uLJUM, i2, rDKpR1);
                this.HFMOOd6dn += rDKpR1;
                return ul9uLJUM;
            }
        }
        if (rDKpR1 == 0) {
            return "";
        }
        if (rDKpR1 <= 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.tm1
    public final boolean QVd7WzeM(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                JDp16(8);
                return true;
            }
            if (i2 == 2) {
                JDp16(rDKpR1());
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
                JDp16(4);
                return true;
            }
            Analytics_BvM6dqV.AAWjF6fH();
            return false;
        }
        int i4 = this.UgSSdblux - this.HFMOOd6dn;
        byte[] bArr = this.ul9uLJUM;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.HFMOOd6dn;
                this.HFMOOd6dn = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered a malformed varint.");
            return false;
        }
        while (i3 < 10) {
            int i6 = this.HFMOOd6dn;
            if (i6 == this.UgSSdblux) {
                Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return false;
            }
            this.HFMOOd6dn = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.tm1
    public final long VqSO4Lt() {
        return wDcZsq();
    }

    @Override // defpackage.tm1
    public final int YjE2wtb2() {
        return rDKpR1();
    }

    @Override // defpackage.tm1
    public final int efpUr() {
        int rDKpR1 = rDKpR1();
        return (-(rDKpR1 & 1)) ^ (rDKpR1 >>> 1);
    }

    @Override // defpackage.tm1
    public final int ezDzCv6() {
        int i = this.AAWjF6fH;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.HFMOOd6dn;
    }

    @Override // defpackage.tm1
    public final int f6rOkeW(int i) {
        if (i < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.HFMOOd6dn;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - (i2 - this.pCMOplmOO)) {
                Analytics_BvM6dqV.yzolvGg("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
                return 0;
            }
        }
        int i4 = this.AAWjF6fH;
        if (i3 > i4) {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.AAWjF6fH = i3;
        int i5 = this.l844Z;
        if (i3 > i5) {
            i3 = i5;
        }
        this.UgSSdblux = i3;
        return i4;
    }

    public final int j8bBm6Bc() {
        int i = this.HFMOOd6dn;
        if (this.UgSSdblux - i < 4) {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.HFMOOd6dn = i + 4;
        byte[] bArr = this.ul9uLJUM;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    @Override // defpackage.tm1
    public final int kYyJL6z() {
        return rDKpR1();
    }

    @Override // defpackage.tm1
    public final int l844Z() {
        return this.HFMOOd6dn - this.pCMOplmOO;
    }

    public final long lfEweIeJ() {
        long j;
        long j2;
        long j3;
        int i = this.HFMOOd6dn;
        int i2 = this.UgSSdblux;
        byte[] bArr = this.ul9uLJUM;
        if (i2 != i) {
            int i3 = i + 1;
            byte Ads_b = bArr[i];
            if (Ads_b >= 0) {
                this.HFMOOd6dn = i3;
                return Ads_b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ Ads_b;
                if (i5 < 0) {
                    j3 = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j3 = i7 ^ 16256;
                    } else {
                        int Ads_i8 = i + 4;
                        int UI_i9 = i7 ^ (bArr[i6] << 21);
                        if (UI_i9 < 0) {
                            j3 = (-2080896) ^ UI_i9;
                            i4 = Ads_i8;
                        } else {
                            i6 = i + 5;
                            long j4 = (bArr[Ads_i8] << 28) ^ UI_i9;
                            if (j4 >= 0) {
                                j3 = j4 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j5 = (bArr[i6] << 35) ^ j4;
                                if (j5 < 0) {
                                    j = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j6 = j5 ^ (bArr[i4] << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j5 = j6 ^ (bArr[i10] << 49);
                                        if (j5 < 0) {
                                            j = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j6 = j5 ^ (bArr[i4] << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                i4 = i + 10;
                                                j5 = j6 ^ (bArr[i10] << 63);
                                                if (j5 >= 0) {
                                                    j = -9151873028817141888L;
                                                }
                                            }
                                        }
                                    }
                                    j3 = j6 ^ j2;
                                    i4 = i10;
                                }
                                j3 = j ^ j5;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.HFMOOd6dn = i4;
                return j3;
            }
        }
        long j7 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            int i12 = this.HFMOOd6dn;
            if (i12 == this.UgSSdblux) {
                Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.HFMOOd6dn = i12 + 1;
            j7 |= (r1 & Byte.MAX_VALUE) << i11;
            if ((bArr[i12] & 128) == 0) {
                return j7;
            }
        }
        Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // defpackage.tm1
    public final long nccOKIk2y() {
        return wDcZsq();
    }

    @Override // defpackage.tm1
    public final int qLct9R1Ik() {
        return j8bBm6Bc();
    }

    public final int rDKpR1() {
        try {
            int i = this.HFMOOd6dn;
            byte[] bArr = this.ul9uLJUM;
            int i2 = i + 1;
            int i3 = bArr[i];
            if (i3 < 0) {
                int i4 = i + 2;
                int i5 = (bArr[i2] << 7) ^ i3;
                if (i5 < 0) {
                    i3 = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = i5 ^ (bArr[i4] << 14);
                    if (i7 >= 0) {
                        int Ads_i8 = i7 ^ 16256;
                        i2 = i6;
                        i3 = Ads_i8;
                    } else {
                        i4 = i + 4;
                        int UI_i9 = i7 ^ (bArr[i6] << 21);
                        if (UI_i9 < 0) {
                            i3 = UI_i9 ^ (-2080896);
                        } else {
                            int i10 = i + 5;
                            int i11 = bArr[i4];
                            int i12 = (UI_i9 ^ (i11 << 28)) ^ 266354560;
                            if (i11 < 0) {
                                i4 = i + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i + 7;
                                    if (bArr[i4] < 0) {
                                        i4 = i + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i + 9;
                                            if (bArr[i4] < 0) {
                                                int i13 = i + 10;
                                                if (bArr[i10] < 0) {
                                                    throw new pn1("CodedInputStream encountered a malformed varint.");
                                                }
                                                i3 = i12;
                                                i2 = i13;
                                            }
                                        }
                                    }
                                }
                                i3 = i12;
                            }
                            int i14 = i10;
                            i3 = i12;
                            i2 = i14;
                        }
                    }
                }
                i2 = i4;
            }
            this.HFMOOd6dn = i2;
            if (i2 <= this.UgSSdblux) {
                return i3;
            }
            throw new pn1("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IndexOutOfBoundsException unused) {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        } catch (pn1 e) {
            if (this.HFMOOd6dn <= this.UgSSdblux) {
                throw e;
            }
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
    }

    @Override // defpackage.tm1
    public final String rGxYDgGQl() {
        int rDKpR1 = rDKpR1();
        if (rDKpR1 > 0) {
            int i = this.UgSSdblux;
            int i2 = this.HFMOOd6dn;
            if (rDKpR1 <= i - i2) {
                String str = new String(this.ul9uLJUM, i2, rDKpR1, StandardCharsets.UTF_8);
                this.HFMOOd6dn += rDKpR1;
                return str;
            }
        }
        if (rDKpR1 == 0) {
            return "";
        }
        if (rDKpR1 < 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.tm1
    public final boolean rj2oTU() {
        return lfEweIeJ() != 0;
    }

    @Override // defpackage.tm1
    public final int u7AVZt5() {
        return j8bBm6Bc();
    }

    @Override // defpackage.tm1
    public final boolean ul9uLJUM() {
        return this.HFMOOd6dn == this.UgSSdblux;
    }

    @Override // defpackage.tm1
    public final nm1 v1apS() {
        int rDKpR1 = rDKpR1();
        byte[] bArr = this.ul9uLJUM;
        if (rDKpR1 > 0) {
            int i = this.UgSSdblux;
            int i2 = this.HFMOOd6dn;
            if (rDKpR1 <= i - i2) {
                nm1 wG8XtF = pm1.wG8XtF(bArr, i2, rDKpR1);
                this.HFMOOd6dn += rDKpR1;
                return wG8XtF;
            }
        }
        if (rDKpR1 == 0) {
            return pm1.AAWjF6fH;
        }
        if (rDKpR1 > 0) {
            int i3 = this.UgSSdblux;
            int i4 = this.HFMOOd6dn;
            if (rDKpR1 <= i3 - i4) {
                int i5 = rDKpR1 + i4;
                this.HFMOOd6dn = i5;
                byte[] copyOfRange = Arrays.copyOfRange(bArr, i4, i5);
                nm1 nm1Var = pm1.AAWjF6fH;
                return copyOfRange.length == 0 ? pm1.AAWjF6fH : new nm1(copyOfRange);
            }
        }
        if (rDKpR1 <= 0) {
            Analytics_BvM6dqV.yzolvGg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    public final long wDcZsq() {
        int i = this.HFMOOd6dn;
        if (this.UgSSdblux - i < 8) {
            Analytics_BvM6dqV.yzolvGg("While parsing a protocol message, the input ended unexpectedly in the middle Ads_of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.HFMOOd6dn = i + 8;
        byte[] bArr = this.ul9uLJUM;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        long j4 = bArr[i + 4];
        return ((bArr[i + 7] & 255) << 56) | ((bArr[i + 1] & 255) << 8) | (j & 255) | ((j2 & 255) << 16) | ((j3 & 255) << 24) | ((j4 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    @Override // defpackage.tm1
    public final long wG8XtF() {
        long lfEweIeJ = lfEweIeJ();
        return (-(lfEweIeJ & 1)) ^ (lfEweIeJ >>> 1);
    }

    @Override // defpackage.tm1
    public final long wZgCypW() {
        return lfEweIeJ();
    }

    @Override // defpackage.tm1
    public final void whjgU(int i) {
        this.AAWjF6fH = i;
        int i2 = this.l844Z;
        if (i > i2) {
            i = i2;
        }
        this.UgSSdblux = i;
    }

    @Override // defpackage.tm1
    public final float yzolvGg() {
        return Float.intBitsToFloat(j8bBm6Bc());
    }
}
