package defpackage;

import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class sk1 implements j91 {
    public final byte[] ezDzCv6;
    public final RSAPublicKey f6rOkeW;
    public final Provider l844Z;
    public final byte[] ul9uLJUM;
    public final String whjgU;
    public static final byte[] UgSSdblux = new byte[0];
    public static final byte[] HFMOOd6dn = {0};

    public sk1(RSAPublicKey rSAPublicKey, oj1 oj1Var, byte[] bArr, byte[] bArr2, Provider provider) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module Net_is not available.");
            throw null;
        }
        EffectDef_b7ZaW2Sr.rj2oTU(rSAPublicKey.getModulus().bitLength());
        EffectDef_b7ZaW2Sr.O6GpiiET(rSAPublicKey.getPublicExponent());
        this.f6rOkeW = rSAPublicKey;
        this.whjgU = f6rOkeW(oj1Var);
        this.ezDzCv6 = bArr;
        this.ul9uLJUM = bArr2;
        this.l844Z = provider;
    }

    public static sk1 ezDzCv6(rj1 rj1Var, Provider provider) {
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", provider);
        BigInteger bigInteger = rj1Var.LyrUgTu;
        pj1 pj1Var = rj1Var.yzolvGg;
        return new sk1((RSAPublicKey) keyFactory.generatePublic(new RSAPublicKeySpec(bigInteger, pj1Var.whjgU)), pj1Var.ul9uLJUM, rj1Var.wZgCypW.whjgU(), pj1Var.ezDzCv6.equals(x91.qLct9R1Ik) ? HFMOOd6dn : UgSSdblux, provider);
    }

    public static String f6rOkeW(oj1 oj1Var) {
        if (oj1Var == oj1.whjgU) {
            return "SHA256withRSA";
        }
        if (oj1Var == oj1.ezDzCv6) {
            return "SHA384withRSA";
        }
        if (oj1Var == oj1.ul9uLJUM) {
            return "SHA512withRSA";
        }
        Analytics_BvM6dqV.QVd7WzeM("unknown hash type");
        return null;
    }

    @Override // defpackage.j91
    public final void whjgU(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.ezDzCv6;
        if (!vd1.f6rOkeW(bArr3, bArr)) {
            Analytics_BvM6dqV.QVd7WzeM("Invalid signature (output prefix mismatch)");
            return;
        }
        Signature signature = Signature.getInstance(this.whjgU, this.l844Z);
        signature.initVerify(this.f6rOkeW);
        signature.update(bArr2);
        byte[] bArr4 = this.ul9uLJUM;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        try {
            if (signature.verify(Arrays.copyOfRange(bArr, bArr3.length, bArr.length))) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        Analytics_BvM6dqV.QVd7WzeM("Invalid signature");
    }
}
