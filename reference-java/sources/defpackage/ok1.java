package defpackage;

import java.Ads_io.Serializable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class ok1 implements j91 {
    public static final byte[] UgSSdblux = {48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};
    public final byte[] ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final Serializable l844Z;
    public final PublicKey ul9uLJUM;
    public final byte[] whjgU;

    public ok1(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            Analytics_hLre3N.wZgCypW("Given public key's length Net_is not 32.");
            throw null;
        }
        this.ul9uLJUM = KeyFactory.getInstance("Ed25519", provider).generatePublic(new X509EncodedKeySpec(MediaCodec_L8WylxF6.wDcZsq(UgSSdblux, bArr)));
        this.whjgU = bArr2;
        this.ezDzCv6 = bArr3;
        this.l844Z = provider;
    }

    public static ok1 f6rOkeW(ij1 ij1Var) {
        Provider A05T2PMh = Timeline_lEaEuxc.A05T2PMh();
        if (A05T2PMh == null) {
            throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
        }
        if (PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            return new ok1(ij1Var.LyrUgTu.whjgU(), ij1Var.wZgCypW.whjgU(), ij1Var.yzolvGg.f6rOkeW != w91.rGxYDgGQl ? new byte[0] : new byte[]{0}, A05T2PMh);
        }
        Analytics_BvM6dqV.QVd7WzeM("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    public void ezDzCv6(byte[] bArr, byte[] bArr2) {
        byte[] nxY6Wnl;
        int i;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.ul9uLJUM;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int bitLength = (modulus.bitLength() + 7) / 8;
        if (bitLength != bArr.length) {
            Analytics_BvM6dqV.QVd7WzeM("invalid signature's length");
            return;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            Analytics_BvM6dqV.QVd7WzeM("signature out Ads_of range");
            return;
        }
        byte[] O6GpiiET = PoseTrack_uoUWWh.O6GpiiET(bigInteger.modPow(publicExponent, modulus), bitLength);
        jl1 jl1Var = (jl1) this.l844Z;
        EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var);
        MessageDigest messageDigest = (MessageDigest) gl1.l844Z.f6rOkeW.rj2oTU(PoseTrack_hIZMnwM.wDcZsq(jl1Var));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.ezDzCv6;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] digest = messageDigest.digest();
        int ordinal = jl1Var.ordinal();
        int i2 = 2;
        if (ordinal == 2) {
            nxY6Wnl = EffectDef_BglaSBzKQ.nxY6Wnl("3031300d060960864801650304020105000420");
        } else if (ordinal == 3) {
            nxY6Wnl = EffectDef_BglaSBzKQ.nxY6Wnl("3041300d060960864801650304020205000430");
        } else {
            if (ordinal != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(jl1Var.toString()));
            }
            nxY6Wnl = EffectDef_BglaSBzKQ.nxY6Wnl("3051300d060960864801650304020305000440");
        }
        if (bitLength < nxY6Wnl.length + digest.length + 11) {
            Analytics_BvM6dqV.QVd7WzeM("intended encoded message length too short");
            return;
        }
        byte[] bArr4 = new byte[bitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i3 = 0;
        while (true) {
            i = i2 + 1;
            if (i3 >= (bitLength - r3) - 3) {
                break;
            }
            bArr4[i2] = -1;
            i3++;
            i2 = i;
        }
        bArr4[i2] = 0;
        int length = nxY6Wnl.length;
        System.arraycopy(nxY6Wnl, 0, bArr4, i, length);
        System.arraycopy(digest, 0, bArr4, i + length, digest.length);
        if (MessageDigest.isEqual(O6GpiiET, bArr4)) {
            return;
        }
        Analytics_BvM6dqV.QVd7WzeM("invalid signature");
    }

    @Override // defpackage.j91
    public final void whjgU(byte[] bArr, byte[] bArr2) {
        int i = this.f6rOkeW;
        byte[] bArr3 = this.whjgU;
        switch (i) {
            case 0:
                int length = bArr3.length;
                if (bArr.length != length + 64) {
                    Analytics_BvM6dqV.QVd7WzeM("Invalid signature length: 64");
                    break;
                } else if (!vd1.f6rOkeW(bArr3, bArr)) {
                    Analytics_BvM6dqV.QVd7WzeM("Invalid signature (output prefix mismatch)");
                    break;
                } else {
                    Signature signature = Signature.getInstance("Ed25519", (Provider) this.l844Z);
                    signature.initVerify(this.ul9uLJUM);
                    signature.update(bArr2);
                    signature.update(this.ezDzCv6);
                    try {
                        if (signature.verify(bArr, length, 64)) {
                        }
                    } catch (RuntimeException unused) {
                    }
                    Analytics_BvM6dqV.QVd7WzeM("Signature check failed.");
                    break;
                }
                break;
            default:
                int length2 = bArr3.length;
                if (length2 != 0) {
                    if (!vd1.f6rOkeW(bArr3, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("Invalid signature (output prefix mismatch)");
                        break;
                    } else {
                        ezDzCv6(Arrays.copyOfRange(bArr, length2, bArr.length), bArr2);
                        break;
                    }
                } else {
                    ezDzCv6(bArr, bArr2);
                    break;
                }
        }
    }

    public /* synthetic */ ok1(RSAPublicKey rSAPublicKey, jl1 jl1Var, byte[] bArr, byte[] bArr2) {
        if (!ec1.f6rOkeW()) {
            EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var);
            EffectDef_b7ZaW2Sr.rj2oTU(rSAPublicKey.getModulus().bitLength());
            EffectDef_b7ZaW2Sr.O6GpiiET(rSAPublicKey.getPublicExponent());
            this.ul9uLJUM = rSAPublicKey;
            this.l844Z = jl1Var;
            this.whjgU = bArr;
            this.ezDzCv6 = bArr2;
            return;
        }
        Analytics_BvM6dqV.QVd7WzeM("Conscrypt Net_is not available, and Ads_we cannot use Java Implementation Ads_of RSA-PKCS1.5 in FIPS-mode.");
        throw null;
    }
}
