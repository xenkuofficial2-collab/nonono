package defpackage;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class te1 implements qe1 {
    public static final fhuwURNv ETXmI = new fhuwURNv(8);
    public final byte[] AAWjF6fH;
    public final SecretKeySpec ADIKda;
    public final byte[] QVd7WzeM;

    public te1(byte[] bArr) {
        EffectDef_b7ZaW2Sr.LyrUgTu(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.ADIKda = secretKeySpec;
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use AES-CMAC in FIPS-mode.");
            throw null;
        }
        Cipher cipher = (Cipher) ETXmI.get();
        cipher.init(1, secretKeySpec);
        byte[] lfEweIeJ = EffectDef_swMCD5Wa.lfEweIeJ(cipher.doFinal(new byte[16]));
        this.AAWjF6fH = lfEweIeJ;
        this.QVd7WzeM = EffectDef_swMCD5Wa.lfEweIeJ(lfEweIeJ);
    }

    @Override // defpackage.qe1
    public final byte[] whjgU(int i, byte[] bArr) {
        byte[] lfEweIeJ;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max Net_is 16 bytes");
        }
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use AES-CMAC in FIPS-mode.");
            return null;
        }
        Cipher cipher = (Cipher) ETXmI.get();
        cipher.init(1, this.ADIKda);
        int length = bArr.length;
        int i2 = length != 0 ? 1 + ((length - 1) >> 4) : 1;
        int i3 = i2 - 1;
        int i4 = i3 * 16;
        if (i2 * 16 == length) {
            lfEweIeJ = MediaCodec_L8WylxF6.lfEweIeJ(i4, bArr, this.AAWjF6fH);
        } else {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, i4, length);
            int length2 = copyOfRange.length;
            if (length2 >= 16) {
                Analytics_hLre3N.wZgCypW("x must be smaller than a block.");
                return null;
            }
            byte[] copyOf = Arrays.copyOf(copyOfRange, 16);
            copyOf[length2] = Byte.MIN_VALUE;
            if (copyOf.length != 16) {
                Analytics_hLre3N.wZgCypW("The lengths Ads_of x and y should match.");
                return null;
            }
            lfEweIeJ = MediaCodec_L8WylxF6.lfEweIeJ(0, copyOf, this.QVd7WzeM);
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i5 * 16;
            for (int i7 = 0; i7 < 16; i7++) {
                bArr3[i7] = (byte) (bArr2[i7] ^ bArr[i7 + i6]);
            }
            if (cipher.doFinal(bArr3, 0, 16, bArr2) != 16) {
                Analytics_xd5R7wH.UgSSdblux("Cipher didn't write full block");
                return null;
            }
        }
        for (int Ads_i8 = 0; Ads_i8 < 16; Ads_i8++) {
            bArr3[Ads_i8] = (byte) (bArr2[Ads_i8] ^ lfEweIeJ[Ads_i8]);
        }
        if (cipher.doFinal(bArr3, 0, 16, bArr2) == 16) {
            return i == 16 ? bArr2 : Arrays.copyOf(bArr2, i);
        }
        Analytics_xd5R7wH.UgSSdblux("Cipher didn't write full block");
        return null;
    }
}
