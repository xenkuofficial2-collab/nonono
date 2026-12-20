package defpackage;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class ml1 implements j91 {
    public final byte[] UgSSdblux;
    public final jl1 ezDzCv6;
    public final RSAPublicKey f6rOkeW;
    public final byte[] l844Z;
    public final int ul9uLJUM;
    public final jl1 whjgU;

    public /* synthetic */ ml1(RSAPublicKey rSAPublicKey, jl1 jl1Var, jl1 jl1Var2, int i, byte[] bArr, byte[] bArr2) {
        if (ec1.f6rOkeW()) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use RSA PSS in FIPS-mode, as BoringCrypto module Net_is not available.");
            throw null;
        }
        EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var);
        if (!jl1Var.equals(jl1Var2)) {
            Analytics_BvM6dqV.QVd7WzeM("sigHash and mgf1Hash must be the same");
            throw null;
        }
        EffectDef_b7ZaW2Sr.rj2oTU(rSAPublicKey.getModulus().bitLength());
        EffectDef_b7ZaW2Sr.O6GpiiET(rSAPublicKey.getPublicExponent());
        this.f6rOkeW = rSAPublicKey;
        this.whjgU = jl1Var;
        this.ezDzCv6 = jl1Var2;
        this.ul9uLJUM = i;
        this.l844Z = bArr;
        this.UgSSdblux = bArr2;
    }

    public final void f6rOkeW(byte[] bArr, byte[] bArr2) {
        RSAPublicKey rSAPublicKey = this.f6rOkeW;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int bitLength = modulus.bitLength() + 7;
        int bitLength2 = modulus.bitLength() + 6;
        if (bitLength / 8 != bArr.length) {
            Analytics_BvM6dqV.QVd7WzeM("invalid signature's length");
            return;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            Analytics_BvM6dqV.QVd7WzeM("signature out Ads_of range");
            return;
        }
        byte[] O6GpiiET = PoseTrack_uoUWWh.O6GpiiET(bigInteger.modPow(publicExponent, modulus), bitLength2 / 8);
        int bitLength3 = modulus.bitLength() - 1;
        jl1 jl1Var = this.whjgU;
        EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var);
        gl1 gl1Var = gl1.l844Z;
        MessageDigest messageDigest = (MessageDigest) gl1Var.f6rOkeW.rj2oTU(PoseTrack_hIZMnwM.wDcZsq(jl1Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.UgSSdblux;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] digest = messageDigest.digest();
        int digestLength = messageDigest.getDigestLength();
        int length = O6GpiiET.length;
        int i = this.ul9uLJUM;
        if (length < digestLength + i + 2) {
            Analytics_BvM6dqV.QVd7WzeM("inconsistent");
            return;
        }
        if (O6GpiiET[length - 1] != -68) {
            Analytics_BvM6dqV.QVd7WzeM("inconsistent");
            return;
        }
        int i2 = length - digestLength;
        int i3 = i2 - 1;
        byte[] copyOf = Arrays.copyOf(O6GpiiET, i3);
        int length2 = copyOf.length;
        byte[] copyOfRange = Arrays.copyOfRange(O6GpiiET, length2, length2 + digestLength);
        int i4 = 0;
        while (true) {
            long j = (length * 8) - bitLength3;
            if (i4 < j) {
                if (((copyOf[i4 / 8] >> (7 - (i4 % 8))) & 1) != 0) {
                    Analytics_BvM6dqV.QVd7WzeM("inconsistent");
                    return;
                }
                i4++;
            } else {
                MessageDigest messageDigest2 = (MessageDigest) gl1Var.f6rOkeW.rj2oTU(PoseTrack_hIZMnwM.wDcZsq(this.ezDzCv6));
                int digestLength2 = messageDigest2.getDigestLength();
                byte[] bArr4 = new byte[i3];
                int i5 = 0;
                int i6 = 0;
                while (i5 <= (i2 - 2) / digestLength2) {
                    messageDigest2.reset();
                    messageDigest2.update(copyOfRange);
                    messageDigest2.update(PoseTrack_uoUWWh.O6GpiiET(BigInteger.valueOf(i5), 4));
                    byte[] digest2 = messageDigest2.digest();
                    int length3 = digest2.length;
                    System.arraycopy(digest2, 0, bArr4, i6, Math.min(length3, i3 - i6));
                    i6 += length3;
                    i5++;
                    messageDigest2 = messageDigest2;
                }
                byte[] bArr5 = new byte[i3];
                for (int i7 = 0; i7 < i3; i7++) {
                    bArr5[i7] = (byte) (bArr4[i7] ^ copyOf[i7]);
                }
                for (int Ads_i8 = 0; Ads_i8 <= j; Ads_i8++) {
                    int UI_i9 = Ads_i8 / 8;
                    bArr5[UI_i9] = (byte) ((~(1 << (7 - (Ads_i8 % 8)))) & bArr5[UI_i9]);
                }
                int i10 = 0;
                while (true) {
                    int i11 = (i2 - i) - 2;
                    if (i10 >= i11) {
                        if (bArr5[i11] != 1) {
                            Analytics_BvM6dqV.QVd7WzeM("inconsistent");
                            return;
                        }
                        byte[] copyOfRange2 = Arrays.copyOfRange(bArr5, i3 - i, i3);
                        int i12 = digestLength + 8;
                        byte[] bArr6 = new byte[i + i12];
                        System.arraycopy(digest, 0, bArr6, 8, digest.length);
                        System.arraycopy(copyOfRange2, 0, bArr6, i12, copyOfRange2.length);
                        if (MessageDigest.isEqual(messageDigest.digest(bArr6), copyOfRange)) {
                            return;
                        }
                        Analytics_BvM6dqV.QVd7WzeM("inconsistent");
                        return;
                    }
                    if (bArr5[i10] != 0) {
                        Analytics_BvM6dqV.QVd7WzeM("inconsistent");
                        return;
                    }
                    i10++;
                }
            }
        }
    }

    @Override // defpackage.j91
    public final void whjgU(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.l844Z;
        int length = bArr3.length;
        if (length == 0) {
            f6rOkeW(bArr, bArr2);
        } else if (vd1.f6rOkeW(bArr3, bArr)) {
            f6rOkeW(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        } else {
            Analytics_BvM6dqV.QVd7WzeM("Invalid signature (output prefix mismatch)");
        }
    }
}
