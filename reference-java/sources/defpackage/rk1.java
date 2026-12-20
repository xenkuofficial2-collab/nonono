package defpackage;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;

/* loaded from: classes2.dex */
public final class rk1 implements i91 {
    public final Provider UgSSdblux;
    public final byte[] ezDzCv6;
    public final RSAPrivateCrtKey f6rOkeW;
    public final j91 l844Z;
    public final byte[] ul9uLJUM;
    public final String whjgU;
    public static final byte[] HFMOOd6dn = new byte[0];
    public static final byte[] pCMOplmOO = {0};
    public static final byte[] ADIKda = {1, 2, 3};

    public rk1(RSAPrivateCrtKey rSAPrivateCrtKey, oj1 oj1Var, byte[] bArr, byte[] bArr2, j91 j91Var, Provider provider) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module Net_is not available.");
            throw null;
        }
        if (oj1Var != oj1.whjgU && oj1Var != oj1.ezDzCv6 && oj1Var != oj1.ul9uLJUM) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(oj1Var)));
        }
        EffectDef_b7ZaW2Sr.rj2oTU(rSAPrivateCrtKey.getModulus().bitLength());
        EffectDef_b7ZaW2Sr.O6GpiiET(rSAPrivateCrtKey.getPublicExponent());
        this.f6rOkeW = rSAPrivateCrtKey;
        this.whjgU = sk1.f6rOkeW(oj1Var);
        this.ezDzCv6 = bArr;
        this.ul9uLJUM = bArr2;
        this.l844Z = j91Var;
        this.UgSSdblux = provider;
    }
}
