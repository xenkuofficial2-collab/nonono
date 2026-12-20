package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class xi0 {
    public int ezDzCv6;
    public byte[] f6rOkeW;
    public int whjgU;
    public static final char[] ul9uLJUM = {'\r', '\n'};
    public static final char[] l844Z = {'\n'};
    public static final n41 UgSSdblux = n41.O6GpiiET(5, StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    public static final AtomicReference HFMOOd6dn = new AtomicReference();

    public xi0(int i) {
        this.f6rOkeW = new byte[i];
        this.ezDzCv6 = i;
    }

    public static boolean LjzdkTaiR(byte Ads_b) {
        return (Ads_b & 192) == 128;
    }

    public static int O6GpiiET(Charset charset) {
        PoseTrack_ATPsxy9L.Je7HgT(UgSSdblux.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    public static int kYyJL6z(int i, int i2, int i3, int i4) {
        return ((UI_s6jImW7A.v1apS(((i & 7) << 2) | ((i2 & 48) >> 4)) & 255) << 16) | ((UI_s6jImW7A.v1apS(((i2 & 15) << 4) | ((i3 & 60) >> 2)) & 255) << 8) | (UI_s6jImW7A.v1apS(((i3 & 3) << 6) | (i4 & 63)) & 255);
    }

    public final long AAWjF6fH() {
        long ul9uLJUM2 = ul9uLJUM();
        if (ul9uLJUM2 >= 0) {
            return ul9uLJUM2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(ul9uLJUM2).length() + 18);
        sb.append("Top bit not zero: ");
        sb.append(ul9uLJUM2);
        throw new IllegalStateException(sb.toString());
    }

    public final int ADIKda() {
        int ezDzCv6 = ezDzCv6();
        if (ezDzCv6 >= 0) {
            return ezDzCv6;
        }
        Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.wZgCypW("Top bit not zero: ", ezDzCv6, new StringBuilder(String.valueOf(ezDzCv6).length() + 18)));
        return 0;
    }

    public final int BeCsUfuE() {
        v1apS(1, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        this.whjgU = i + 1;
        return bArr[i] & 255;
    }

    public final short DeqBrqJkz() {
        v1apS(2, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        this.whjgU = i + 2;
        return (short) ((bArr[i2] & 255) | (i3 << 8));
    }

    public final String ETXmI(int i) {
        v1apS(i, xUr1Qlpx.LyrUgTu);
        if (i == 0) {
            return "";
        }
        int i2 = this.whjgU;
        int i3 = (i2 + i) - 1;
        int i4 = (i3 >= this.ezDzCv6 || this.f6rOkeW[i3] != 0) ? i : i - 1;
        byte[] bArr = this.f6rOkeW;
        String str = to0.f6rOkeW;
        String str2 = new String(bArr, i2, i4, StandardCharsets.UTF_8);
        this.whjgU += i;
        return str2;
    }

    public final int HFMOOd6dn() {
        return BeCsUfuE() | (BeCsUfuE() << 21) | (BeCsUfuE() << 14) | (BeCsUfuE() << 7);
    }

    public final int HyZdy() {
        v1apS(2, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        this.whjgU = i + 2;
        return ((bArr[i2] & 255) << 8) | i3;
    }

    public final int IexGxNR() {
        if (wG8XtF() >= 4) {
            this.whjgU -= 4;
            return whjgU();
        }
        int i = this.whjgU;
        int i2 = this.ezDzCv6;
        Analytics_xd5R7wH.pCMOplmOO(x81uH1X.pCMOplmOO(i, i2, "position=", ", limit=", new StringBuilder(String.valueOf(i).length() + 17 + String.valueOf(i2).length())));
        return 0;
    }

    public final void JDp16(int i) {
        boolean Ads_z = false;
        if (i >= 0 && i <= this.ezDzCv6) {
            Ads_z = true;
        }
        PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
        this.whjgU = i;
    }

    public final long K9OlLG() {
        long j = 0;
        for (int i = 0; i < 9; i++) {
            if (this.whjgU == this.ezDzCv6) {
                Analytics_xd5R7wH.UgSSdblux("Attempting to read a byte over the limit.");
                return 0L;
            }
            long BeCsUfuE = BeCsUfuE();
            j |= (127 & BeCsUfuE) << (i * 7);
            if ((BeCsUfuE & 128) == 0) {
                return j;
            }
        }
        return j;
    }

    public final String LyrUgTu(Charset charset) {
        PoseTrack_ATPsxy9L.Je7HgT(UgSSdblux.contains(charset), "Unsupported charset: %s", charset);
        if (wG8XtF() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            VqSO4Lt();
        }
        int i = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                Analytics_hLre3N.wZgCypW("Unsupported charset: ".concat(String.valueOf(charset)));
                return null;
            }
        }
        int i2 = this.whjgU;
        while (true) {
            int i3 = this.ezDzCv6;
            if (i2 >= i3 - (i - 1)) {
                i2 = i3;
                break;
            }
            if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
                byte Ads_b = this.f6rOkeW[i2];
                String str = to0.f6rOkeW;
                if (Ads_b != 10) {
                    if (Ads_b == 13) {
                        break;
                    }
                } else {
                    break;
                }
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr = this.f6rOkeW;
                if (bArr[i2] == 0) {
                    byte b2 = bArr[i2 + 1];
                    String str2 = to0.f6rOkeW;
                    if (b2 != 10) {
                        if (b2 == 13) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (charset.equals(StandardCharsets.UTF_16LE)) {
                byte[] bArr2 = this.f6rOkeW;
                if (bArr2[i2 + 1] == 0) {
                    byte b3 = bArr2[i2];
                    String str3 = to0.f6rOkeW;
                    if (b3 == 10 || b3 == 13) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i2 += i;
        }
        String QVd7WzeM = QVd7WzeM(i2 - this.whjgU, charset);
        if (this.whjgU != this.ezDzCv6 && rj2oTU(charset, ul9uLJUM) == '\r') {
            rj2oTU(charset, l844Z);
        }
        return QVd7WzeM;
    }

    public final int Nz1TwXGk() {
        v1apS(1, xUr1Qlpx.yzolvGg);
        return this.f6rOkeW[this.whjgU] & 255;
    }

    public final String QVd7WzeM(int i, Charset charset) {
        v1apS(i, xUr1Qlpx.wZgCypW);
        byte[] bArr = this.f6rOkeW;
        int i2 = this.whjgU;
        String str = new String(bArr, i2, i, charset);
        this.whjgU = i2 + i;
        return str;
    }

    public final int UgSSdblux() {
        v1apS(4, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        this.whjgU = i + 2;
        int i4 = bArr[i2] & 255;
        this.whjgU = i + 4;
        return (i3 << 8) | i4;
    }

    public final Charset VqSO4Lt() {
        if (wG8XtF() >= 3) {
            byte[] bArr = this.f6rOkeW;
            int i = this.whjgU;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.whjgU = i + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (wG8XtF() < 2) {
            return null;
        }
        byte[] bArr2 = this.f6rOkeW;
        int i2 = this.whjgU;
        byte Ads_b = bArr2[i2];
        if (Ads_b == -2) {
            if (bArr2[i2 + 1] != -1) {
                return null;
            }
            this.whjgU = i2 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (Ads_b != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.whjgU = i2 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void YjE2wtb2(int i) {
        boolean Ads_z = false;
        if (i >= 0 && i <= this.f6rOkeW.length) {
            Ads_z = true;
        }
        PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
        this.ezDzCv6 = i;
    }

    public final void efpUr(int i) {
        byte[] bArr = this.f6rOkeW;
        if (i > bArr.length) {
            this.f6rOkeW = Arrays.copyOf(bArr, i);
        }
    }

    public final int ezDzCv6() {
        v1apS(4, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.whjgU = i4;
        int i5 = bArr[i2] & 255;
        int i6 = i + 3;
        this.whjgU = i6;
        int i7 = bArr[i4] & 255;
        this.whjgU = i + 4;
        return ((bArr[i6] & 255) << 24) | (i5 << 8) | i3 | (i7 << 16);
    }

    public final long f6rOkeW() {
        v1apS(4, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.whjgU = i3;
        long j2 = bArr[i2];
        this.whjgU = i + 3;
        long j3 = bArr[i3];
        this.whjgU = i + 4;
        return ((bArr[r3] & 255) << 24) | (255 & j) | ((j2 & 255) << 8) | ((j3 & 255) << 16);
    }

    public final void j8bBm6Bc(byte[] bArr, int i, int i2) {
        v1apS(i2, xUr1Qlpx.yzolvGg);
        System.arraycopy(this.f6rOkeW, this.whjgU, bArr, i, i2);
        this.whjgU += i2;
    }

    public final int jFnKp() {
        v1apS(2, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        this.whjgU = i + 2;
        return (bArr[i2] & 255) | (i3 << 8);
    }

    public final long l844Z() {
        v1apS(8, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.whjgU = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.whjgU = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.whjgU = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.whjgU = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.whjgU = i7;
        long j6 = bArr[i6];
        this.whjgU = i + 7;
        long j7 = bArr[i7];
        this.whjgU = i + 8;
        return ((j7 & 255) << 48) | (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((j6 & 255) << 40) | ((bArr[r4] & 255) << 56);
    }

    public final void lfEweIeJ(int i) {
        JDp16(this.whjgU + i);
    }

    public final void nccOKIk2y(int i, byte[] bArr) {
        this.f6rOkeW = bArr;
        this.ezDzCv6 = i;
        this.whjgU = 0;
    }

    public final int nxY6Wnl() {
        v1apS(3, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.whjgU = i4;
        int i5 = bArr[i2] & 255;
        this.whjgU = i + 3;
        return (bArr[i4] & 255) | (i3 << 16) | (i5 << 8);
    }

    public final int pCMOplmOO() {
        int whjgU = whjgU();
        if (whjgU >= 0) {
            return whjgU;
        }
        Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.wZgCypW("Top bit not zero: ", whjgU, new StringBuilder(String.valueOf(whjgU).length() + 18)));
        return 0;
    }

    public final char qLct9R1Ik(int i, ByteOrder byteOrder) {
        byte Ads_b;
        byte b2;
        v1apS(2, xUr1Qlpx.yzolvGg);
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        byte[] bArr = this.f6rOkeW;
        int i2 = this.whjgU;
        if (byteOrder == byteOrder2) {
            int i3 = i2 + i;
            Ads_b = bArr[i3];
            b2 = bArr[i3 + 1];
        } else {
            int i4 = i2 + i;
            Ads_b = bArr[i4 + 1];
            b2 = bArr[i4];
        }
        return (char) ((b2 & 255) | (Ads_b << 8));
    }

    public final byte[] rDKpR1() {
        return this.f6rOkeW;
    }

    public final int rGxYDgGQl(Charset charset) {
        int i;
        int i2;
        PoseTrack_ATPsxy9L.Je7HgT(UgSSdblux.contains(charset), "Unsupported charset: %s", charset);
        if (wG8XtF() < O6GpiiET(charset)) {
            int i3 = this.whjgU;
            int i4 = this.ezDzCv6;
            Analytics_xd5R7wH.pCMOplmOO(x81uH1X.pCMOplmOO(i3, i4, "position=", ", limit=", new StringBuilder(String.valueOf(i3).length() + 17 + String.valueOf(i4).length())));
            return 0;
        }
        int i5 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte Ads_b = this.f6rOkeW[this.whjgU];
            if ((Ads_b & 128) == 0) {
                i = Byte.toUnsignedInt(Ads_b);
                return (i << 8) | i5;
            }
            return 0;
        }
        if (charset.equals(StandardCharsets.UTF_8)) {
            byte b2 = this.f6rOkeW[this.whjgU];
            if ((b2 & 128) == 0) {
                i2 = 1;
            } else if ((b2 & 224) == 192 && wG8XtF() >= 2 && LjzdkTaiR(this.f6rOkeW[this.whjgU + 1])) {
                i2 = 2;
            } else {
                if ((this.f6rOkeW[this.whjgU] & 240) == 224 && wG8XtF() >= 3) {
                    byte[] bArr = this.f6rOkeW;
                    int i6 = this.whjgU;
                    if (LjzdkTaiR(bArr[i6 + 1]) && LjzdkTaiR(bArr[i6 + 2])) {
                        i2 = 3;
                    }
                }
                if ((this.f6rOkeW[this.whjgU] & 248) == 240 && wG8XtF() >= 4) {
                    byte[] bArr2 = this.f6rOkeW;
                    int i7 = this.whjgU;
                    if (LjzdkTaiR(bArr2[i7 + 1]) && LjzdkTaiR(bArr2[i7 + 2]) && LjzdkTaiR(bArr2[i7 + 3])) {
                        i2 = 4;
                    }
                }
                i2 = 0;
            }
            if (i2 == 1) {
                i = Byte.toUnsignedInt(this.f6rOkeW[this.whjgU]);
            } else if (i2 == 2) {
                byte[] bArr3 = this.f6rOkeW;
                int Ads_i8 = this.whjgU;
                i = kYyJL6z(0, 0, bArr3[Ads_i8], bArr3[Ads_i8 + 1]);
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        byte[] bArr4 = this.f6rOkeW;
                        int UI_i9 = this.whjgU;
                        i = kYyJL6z(bArr4[UI_i9], bArr4[UI_i9 + 1], bArr4[UI_i9 + 2], bArr4[UI_i9 + 3]);
                    }
                    return 0;
                }
                byte[] bArr5 = this.f6rOkeW;
                int i10 = this.whjgU;
                i = kYyJL6z(0, bArr5[i10] & 15, bArr5[i10 + 1], bArr5[i10 + 2]);
            }
            i5 = i2;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char qLct9R1Ik = qLct9R1Ik(0, byteOrder);
            if (!Character.isHighSurrogate(qLct9R1Ik) || wG8XtF() < 4) {
                i = qLct9R1Ik;
                i5 = 2;
            } else {
                i = Character.toCodePoint(qLct9R1Ik, qLct9R1Ik(2, byteOrder));
                i5 = 4;
            }
        }
        return (i << 8) | i5;
    }

    public final char rj2oTU(Charset charset, char[] cArr) {
        int rGxYDgGQl;
        if (wG8XtF() >= O6GpiiET(charset) && (rGxYDgGQl = rGxYDgGQl(charset)) != 0) {
            if (!Character.isSupplementaryCodePoint(r0)) {
                long j = r0;
                char c = (char) j;
                PoseTrack_ATPsxy9L.ABtCvv(j, "Out Ads_of range: %s", ((long) c) == j);
                for (char c2 : cArr) {
                    if (c2 == c) {
                        this.whjgU = EffectDef_QiFiuoIc.AAWjF6fH(rGxYDgGQl & 255) + this.whjgU;
                        return c;
                    }
                }
            }
        }
        return (char) 0;
    }

    public final void u7AVZt5(int i) {
        byte[] bArr = this.f6rOkeW;
        if (bArr.length < i) {
            bArr = new byte[i];
        }
        nccOKIk2y(i, bArr);
    }

    public final long ul9uLJUM() {
        v1apS(8, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.whjgU = i3;
        long j2 = bArr[i2];
        int i4 = i + 3;
        this.whjgU = i4;
        long j3 = bArr[i3];
        int i5 = i + 4;
        this.whjgU = i5;
        long j4 = bArr[i4];
        int i6 = i + 5;
        this.whjgU = i6;
        long j5 = bArr[i5];
        int i7 = i + 6;
        this.whjgU = i7;
        long j6 = bArr[i6];
        this.whjgU = i + 7;
        long j7 = bArr[i7];
        this.whjgU = i + 8;
        return ((j7 & 255) << 8) | ((j & 255) << 56) | ((j2 & 255) << 48) | ((j3 & 255) << 40) | ((j4 & 255) << 32) | ((j5 & 255) << 24) | ((j6 & 255) << 16) | (bArr[r4] & 255);
    }

    public final void v1apS(int i, h21 h21Var) {
        Boolean bool = (Boolean) HFMOOd6dn.get();
        if (!(bool != null ? bool.booleanValue() : nh0.f6rOkeW) || wG8XtF() >= i) {
            return;
        }
        int wG8XtF = wG8XtF();
        throw ((RuntimeException) h21Var.apply(x81uH1X.pCMOplmOO(i, wG8XtF, "bytesNeeded= ", ", bytesLeft=", new StringBuilder(String.valueOf(i).length() + 25 + String.valueOf(wG8XtF).length()))));
    }

    public final long vnhhF08tq() {
        v1apS(4, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        long j = bArr[i];
        int i3 = i + 2;
        this.whjgU = i3;
        long j2 = bArr[i2];
        this.whjgU = i + 3;
        long j3 = bArr[i3];
        this.whjgU = i + 4;
        return (bArr[r3] & 255) | ((j & 255) << 24) | ((j2 & 255) << 16) | ((j3 & 255) << 8);
    }

    public final int wDcZsq() {
        return this.whjgU;
    }

    public final int wG8XtF() {
        return Math.max(this.ezDzCv6 - this.whjgU, 0);
    }

    public final long wZgCypW() {
        int i;
        xUr1Qlpx xur1qlpx = xUr1Qlpx.yzolvGg;
        v1apS(1, xur1qlpx);
        long j = this.f6rOkeW[this.whjgU];
        int i2 = 7;
        while (true) {
            i = 0;
            if (i2 < 0) {
                break;
            }
            if (((1 << i2) & j) != 0) {
                i2--;
            } else if (i2 < 6) {
                j &= r8 - 1;
                i = 7 - i2;
            } else if (i2 == 7) {
                i = 1;
            }
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("Invalid UTF-8 sequence first byte: ");
            sb.append(j);
            throw new NumberFormatException(sb.toString());
        }
        v1apS(i, xur1qlpx);
        for (int i3 = 1; i3 < i; i3++) {
            if ((this.f6rOkeW[this.whjgU + i3] & 192) != 128) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 42);
                sb2.append("Invalid UTF-8 sequence continuation byte: ");
                sb2.append(j);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 6) | (r0 & 63);
        }
        this.whjgU += i;
        return j;
    }

    public final int whjgU() {
        v1apS(4, xUr1Qlpx.yzolvGg);
        byte[] bArr = this.f6rOkeW;
        int i = this.whjgU;
        int i2 = i + 1;
        this.whjgU = i2;
        int i3 = bArr[i] & 255;
        int i4 = i + 2;
        this.whjgU = i4;
        int i5 = bArr[i2] & 255;
        int i6 = i + 3;
        this.whjgU = i6;
        int i7 = bArr[i4] & 255;
        this.whjgU = i + 4;
        return (bArr[i6] & 255) | (i3 << 24) | (i5 << 16) | (i7 << 8);
    }

    public final String yzolvGg() {
        if (wG8XtF() == 0) {
            return null;
        }
        int i = this.whjgU;
        while (i < this.ezDzCv6 && this.f6rOkeW[i] != 0) {
            i++;
        }
        byte[] bArr = this.f6rOkeW;
        int i2 = this.whjgU;
        String str = to0.f6rOkeW;
        String str2 = new String(bArr, i2, i - i2, StandardCharsets.UTF_8);
        this.whjgU = i;
        if (i < this.ezDzCv6) {
            this.whjgU = i + 1;
        }
        return str2;
    }

    public xi0() {
        this.f6rOkeW = to0.whjgU;
    }

    public xi0(int i, byte[] bArr) {
        this.f6rOkeW = bArr;
        this.ezDzCv6 = i;
    }

    public xi0(byte[] bArr) {
        this.f6rOkeW = bArr;
        this.ezDzCv6 = bArr.length;
    }
}
