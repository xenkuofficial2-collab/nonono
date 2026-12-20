package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class MediaCodec_rgehlSVK {
    public Object UgSSdblux;
    public Object ezDzCv6;
    public long f6rOkeW;
    public Object l844Z;
    public Object ul9uLJUM;
    public Object whjgU;

    public static uJBfz2bD UgSSdblux(uJBfz2bD ujbfz2bd, long j, byte[] bArr, int i) {
        while (j >= ujbfz2bd.AAWjF6fH) {
            ujbfz2bd = (uJBfz2bD) ujbfz2bd.ETXmI;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (ujbfz2bd.AAWjF6fH - j));
            uvAWn uvawn = (uvAWn) ujbfz2bd.QVd7WzeM;
            byte[] bArr2 = uvawn.f6rOkeW;
            long j2 = j - ujbfz2bd.ADIKda;
            uvawn.getClass();
            System.arraycopy(bArr2, (int) j2, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == ujbfz2bd.AAWjF6fH) {
                ujbfz2bd = (uJBfz2bD) ujbfz2bd.ETXmI;
            }
        }
        return ujbfz2bd;
    }

    public static uJBfz2bD l844Z(uJBfz2bD ujbfz2bd, long j, ByteBuffer byteBuffer, int i) {
        while (j >= ujbfz2bd.AAWjF6fH) {
            ujbfz2bd = (uJBfz2bD) ujbfz2bd.ETXmI;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (ujbfz2bd.AAWjF6fH - j));
            uvAWn uvawn = (uvAWn) ujbfz2bd.QVd7WzeM;
            byte[] bArr = uvawn.f6rOkeW;
            long j2 = j - ujbfz2bd.ADIKda;
            uvawn.getClass();
            byteBuffer.put(bArr, (int) j2, min);
            i -= min;
            j += min;
            if (j == ujbfz2bd.AAWjF6fH) {
                ujbfz2bd = (uJBfz2bD) ujbfz2bd.ETXmI;
            }
        }
        return ujbfz2bd;
    }

    public static uJBfz2bD ul9uLJUM(uJBfz2bD ujbfz2bd, xs1 xs1Var, Graphics_dVNAZ1rfE dvnaz1rfe, xi0 xi0Var) {
        if (xs1Var.ezDzCv6(1073741824)) {
            long j = dvnaz1rfe.AAWjF6fH;
            int i = 1;
            xi0Var.u7AVZt5(1);
            uJBfz2bD UgSSdblux = UgSSdblux(ujbfz2bd, j, xi0Var.f6rOkeW, 1);
            long j2 = j + 1;
            byte Ads_b = xi0Var.f6rOkeW[0];
            int i2 = Ads_b & 128;
            int i3 = Ads_b & Byte.MAX_VALUE;
            MediaCodec_ks1 ks1Var = xs1Var.ezDzCv6;
            byte[] bArr = ks1Var.f6rOkeW;
            if (bArr == null) {
                ks1Var.f6rOkeW = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean Ads_z = i2 != 0;
            ujbfz2bd = UgSSdblux(UgSSdblux, j2, ks1Var.f6rOkeW, i3);
            long j3 = j2 + i3;
            if (Ads_z) {
                xi0Var.u7AVZt5(2);
                ujbfz2bd = UgSSdblux(ujbfz2bd, j3, xi0Var.f6rOkeW, 2);
                j3 += 2;
                i = xi0Var.jFnKp();
            }
            int[] iArr = ks1Var.ul9uLJUM;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = ks1Var.l844Z;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (Ads_z) {
                int i4 = i * 6;
                xi0Var.u7AVZt5(i4);
                ujbfz2bd = UgSSdblux(ujbfz2bd, j3, xi0Var.f6rOkeW, i4);
                j3 += i4;
                xi0Var.JDp16(0);
                for (int i5 = 0; i5 < i; i5++) {
                    iArr[i5] = xi0Var.jFnKp();
                    iArr2[i5] = xi0Var.pCMOplmOO();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = dvnaz1rfe.QVd7WzeM - ((int) (j3 - dvnaz1rfe.AAWjF6fH));
            }
            tBANy tbany = (tBANy) dvnaz1rfe.ETXmI;
            String str = to0.f6rOkeW;
            byte[] bArr2 = tbany.whjgU;
            byte[] bArr3 = ks1Var.f6rOkeW;
            int i6 = tbany.f6rOkeW;
            int i7 = tbany.ezDzCv6;
            int Ads_i8 = tbany.ul9uLJUM;
            ks1Var.UgSSdblux = i;
            ks1Var.ul9uLJUM = iArr;
            ks1Var.l844Z = iArr2;
            ks1Var.whjgU = bArr2;
            ks1Var.f6rOkeW = bArr3;
            ks1Var.ezDzCv6 = i6;
            ks1Var.HFMOOd6dn = i7;
            ks1Var.pCMOplmOO = Ads_i8;
            MediaCodec.CryptoInfo cryptoInfo = ks1Var.ADIKda;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i6;
            MediaCodec_y40 y40Var = ks1Var.AAWjF6fH;
            MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) y40Var.QVd7WzeM;
            pattern.set(i7, Ads_i8);
            ((MediaCodec.CryptoInfo) y40Var.AAWjF6fH).setPattern(pattern);
            long j4 = dvnaz1rfe.AAWjF6fH;
            int UI_i9 = (int) (j3 - j4);
            dvnaz1rfe.AAWjF6fH = j4 + UI_i9;
            dvnaz1rfe.QVd7WzeM -= UI_i9;
        }
        if (!xs1Var.ezDzCv6(268435456)) {
            xs1Var.ul9uLJUM(dvnaz1rfe.QVd7WzeM);
            return l844Z(ujbfz2bd, dvnaz1rfe.AAWjF6fH, xs1Var.ul9uLJUM, dvnaz1rfe.QVd7WzeM);
        }
        xi0Var.u7AVZt5(4);
        uJBfz2bD UgSSdblux2 = UgSSdblux(ujbfz2bd, dvnaz1rfe.AAWjF6fH, xi0Var.f6rOkeW, 4);
        int pCMOplmOO = xi0Var.pCMOplmOO();
        dvnaz1rfe.AAWjF6fH += 4;
        dvnaz1rfe.QVd7WzeM -= 4;
        xs1Var.ul9uLJUM(pCMOplmOO);
        uJBfz2bD l844Z = l844Z(UgSSdblux2, dvnaz1rfe.AAWjF6fH, xs1Var.ul9uLJUM, pCMOplmOO);
        dvnaz1rfe.AAWjF6fH += pCMOplmOO;
        int i10 = dvnaz1rfe.QVd7WzeM - pCMOplmOO;
        dvnaz1rfe.QVd7WzeM = i10;
        ByteBuffer byteBuffer = xs1Var.UgSSdblux;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            xs1Var.UgSSdblux = ByteBuffer.allocate(i10);
        } else {
            xs1Var.UgSSdblux.clear();
        }
        return l844Z(l844Z, dvnaz1rfe.AAWjF6fH, xs1Var.UgSSdblux, dvnaz1rfe.QVd7WzeM);
    }

    public int ezDzCv6(int i) {
        uJBfz2bD ujbfz2bd = (uJBfz2bD) this.UgSSdblux;
        if (((uvAWn) ujbfz2bd.QVd7WzeM) == null) {
            uvAWn mo3f6rOkeW = ((mbcmDHmU) this.whjgU).mo3f6rOkeW();
            uJBfz2bD ujbfz2bd2 = new uJBfz2bD(((uJBfz2bD) this.UgSSdblux).AAWjF6fH);
            ujbfz2bd.QVd7WzeM = mo3f6rOkeW;
            ujbfz2bd.ETXmI = ujbfz2bd2;
        }
        return Math.min(i, (int) (((uJBfz2bD) this.UgSSdblux).AAWjF6fH - this.f6rOkeW));
    }

    public ilvUW61U f6rOkeW() {
        return new ilvUW61U((JSONObject) this.whjgU, (Date) this.ul9uLJUM, (JSONArray) this.l844Z, (JSONObject) this.ezDzCv6, this.f6rOkeW, (JSONArray) this.UgSSdblux);
    }

    public void whjgU(long j) {
        uJBfz2bD ujbfz2bd;
        if (j != -1) {
            while (true) {
                ujbfz2bd = (uJBfz2bD) this.ul9uLJUM;
                if (j < ujbfz2bd.AAWjF6fH) {
                    break;
                }
                ((mbcmDHmU) this.whjgU).yzolvGg((uvAWn) ujbfz2bd.QVd7WzeM);
                uJBfz2bD ujbfz2bd2 = (uJBfz2bD) this.ul9uLJUM;
                ujbfz2bd2.QVd7WzeM = null;
                uJBfz2bD ujbfz2bd3 = (uJBfz2bD) ujbfz2bd2.ETXmI;
                ujbfz2bd2.ETXmI = null;
                this.ul9uLJUM = ujbfz2bd3;
            }
            if (((uJBfz2bD) this.l844Z).ADIKda < ujbfz2bd.ADIKda) {
                this.l844Z = ujbfz2bd;
            }
        }
    }
}
