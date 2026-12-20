package defpackage;

import java.math.BigInteger;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class kk1 implements j91 {
    public static final Analytics_xm AAWjF6fH;
    public static final Analytics_xm ADIKda;
    public static final Analytics_xm QVd7WzeM;
    public final Provider UgSSdblux;
    public final dl1 ezDzCv6;
    public final ECPublicKey f6rOkeW;
    public final byte[] l844Z;
    public final byte[] ul9uLJUM;
    public final String whjgU;
    public static final byte[] HFMOOd6dn = new byte[0];
    public static final byte[] pCMOplmOO = {0};

    static {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        z81 z81Var = z81.ADIKda;
        jl1 jl1Var = jl1.ADIKda;
        hashMap.put(jl1Var, z81Var);
        hashMap2.put(z81Var, jl1Var);
        z81 z81Var2 = z81.AAWjF6fH;
        jl1 jl1Var2 = jl1.AAWjF6fH;
        hashMap.put(jl1Var2, z81Var2);
        hashMap2.put(z81Var2, jl1Var2);
        z81 z81Var3 = z81.QVd7WzeM;
        jl1 jl1Var3 = jl1.QVd7WzeM;
        hashMap.put(jl1Var3, z81Var3);
        hashMap2.put(z81Var3, jl1Var3);
        int i = 28;
        ADIKda = new Analytics_xm(Collections.unmodifiableMap(hashMap), i, Collections.unmodifiableMap(hashMap2));
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        f91 f91Var = f91.qLct9R1Ik;
        dl1 dl1Var = dl1.ADIKda;
        hashMap3.put(dl1Var, f91Var);
        hashMap4.put(f91Var, dl1Var);
        f91 f91Var2 = f91.rj2oTU;
        dl1 dl1Var2 = dl1.AAWjF6fH;
        hashMap3.put(dl1Var2, f91Var2);
        hashMap4.put(f91Var2, dl1Var2);
        AAWjF6fH = new Analytics_xm(Collections.unmodifiableMap(hashMap3), i, Collections.unmodifiableMap(hashMap4));
        HashMap hashMap5 = new HashMap();
        HashMap hashMap6 = new HashMap();
        zi1 zi1Var = zi1.ezDzCv6;
        cl1 cl1Var = cl1.ADIKda;
        hashMap5.put(cl1Var, zi1Var);
        hashMap6.put(zi1Var, cl1Var);
        zi1 zi1Var2 = zi1.ul9uLJUM;
        cl1 cl1Var2 = cl1.AAWjF6fH;
        hashMap5.put(cl1Var2, zi1Var2);
        hashMap6.put(zi1Var2, cl1Var2);
        zi1 zi1Var3 = zi1.l844Z;
        cl1 cl1Var3 = cl1.QVd7WzeM;
        hashMap5.put(cl1Var3, zi1Var3);
        hashMap6.put(zi1Var3, cl1Var3);
        QVd7WzeM = new Analytics_xm(Collections.unmodifiableMap(hashMap5), i, Collections.unmodifiableMap(hashMap6));
    }

    public kk1(ECPublicKey eCPublicKey, jl1 jl1Var, dl1 dl1Var, byte[] bArr, byte[] bArr2, Provider provider) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use ECDSA in FIPS-mode, as BoringCrypto Net_is not available.");
            throw null;
        }
        EffectDef_b7ZaW2Sr.VqSO4Lt(jl1Var);
        this.whjgU = jl1Var.toString().concat("withECDSA");
        this.f6rOkeW = eCPublicKey;
        this.ezDzCv6 = dl1Var;
        this.ul9uLJUM = bArr;
        this.l844Z = bArr2;
        this.UgSSdblux = provider;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(byte[] bArr, byte[] bArr2) {
        int i;
        byte[] bArr3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte Ads_b;
        int i7;
        byte b2;
        Signature signature;
        byte[] bArr4;
        int Ads_i8;
        dl1 dl1Var = this.ezDzCv6;
        dl1 dl1Var2 = dl1.ADIKda;
        ECPublicKey eCPublicKey = this.f6rOkeW;
        if (dl1Var == dl1Var2) {
            EllipticCurve curve = eCPublicKey.getParams().getCurve();
            int length = bArr.length;
            int bitLength = (kc1.ezDzCv6(curve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
            if (length != bitLength + bitLength) {
                Analytics_BvM6dqV.QVd7WzeM("Invalid signature");
                return;
            }
            int length2 = bArr.length;
            if ((length2 & 1) != 0 || length2 == 0 || length2 > 132) {
                Analytics_BvM6dqV.QVd7WzeM("Invalid IEEE_P1363 encoding");
                return;
            }
            int UI_i9 = length2 >> 1;
            byte[] nxY6Wnl = EffectDef_SzY3wFc.nxY6Wnl(Arrays.copyOf(bArr, UI_i9));
            byte[] nxY6Wnl2 = EffectDef_SzY3wFc.nxY6Wnl(Arrays.copyOfRange(bArr, UI_i9, length2));
            int length3 = nxY6Wnl.length;
            int length4 = nxY6Wnl2.length;
            int i10 = length3 + 4 + length4;
            if (i10 >= 128) {
                bArr3 = new byte[i10 + 3];
                bArr3[0] = 48;
                bArr3[1] = -127;
                bArr3[2] = (byte) i10;
                Ads_i8 = 3;
            } else {
                bArr3 = new byte[i10 + 2];
                bArr3[0] = 48;
                bArr3[1] = (byte) i10;
                Ads_i8 = 2;
            }
            int i11 = Ads_i8 + 1;
            bArr3[Ads_i8] = 2;
            int i12 = Ads_i8 + 2;
            i = 1;
            bArr3[i11] = (byte) length3;
            System.arraycopy(nxY6Wnl, 0, bArr3, i12, length3);
            int i13 = i12 + length3;
            bArr3[i13] = 2;
            bArr3[i13 + 1] = (byte) length4;
            System.arraycopy(nxY6Wnl2, 0, bArr3, i13 + 2, length4);
        } else {
            i = 1;
            bArr3 = bArr;
        }
        int length5 = bArr3.length;
        if (length5 >= 8 && bArr3[0] == 48) {
            int i14 = bArr3[i] & 255;
            if (i14 == 129) {
                i14 = bArr3[2] & 255;
                if (i14 >= 128) {
                    i2 = 2;
                    if (i14 == (length5 - 1) - i2 && bArr3[i2 + 1] == 2 && (i6 = (i5 = (i4 = i2 + 3) + (i3 = bArr3[i2 + 2] & 255)) + 1) < length5 && i3 != 0) {
                        Ads_b = bArr3[i4];
                        if ((Ads_b & 255) < 128 && ((i3 <= i || Ads_b != 0 || (bArr3[i2 + 4] & 255) >= 128) && bArr3[i5] == 2)) {
                            i7 = bArr3[i6] & 255;
                            if (i5 + 2 + i7 == length5 && i7 != 0) {
                                b2 = bArr3[i2 + 5 + i3];
                                if ((b2 & 255) < 128 && (i7 <= 1 || b2 != 0 || (bArr3[i2 + 6 + i3] & 255) >= 128)) {
                                    String str = this.whjgU;
                                    Provider provider = this.UgSSdblux;
                                    signature = provider == null ? Signature.getInstance(str, provider) : (Signature) gl1.ul9uLJUM.f6rOkeW.rj2oTU(str);
                                    signature.initVerify(eCPublicKey);
                                    signature.update(bArr2);
                                    bArr4 = this.l844Z;
                                    if (bArr4.length > 0) {
                                        signature.update(bArr4);
                                    }
                                    try {
                                        if (signature.verify(bArr3)) {
                                            return;
                                        }
                                    } catch (RuntimeException unused) {
                                    }
                                    Analytics_BvM6dqV.QVd7WzeM("Invalid signature");
                                    return;
                                }
                            }
                        }
                    }
                }
            } else if (i14 != 128 && i14 <= 129) {
                i2 = i;
                if (i14 == (length5 - 1) - i2) {
                    Ads_b = bArr3[i4];
                    if ((Ads_b & 255) < 128) {
                        i7 = bArr3[i6] & 255;
                        if (i5 + 2 + i7 == length5) {
                            b2 = bArr3[i2 + 5 + i3];
                            if ((b2 & 255) < 128) {
                                String str2 = this.whjgU;
                                Provider provider2 = this.UgSSdblux;
                                if (provider2 == null) {
                                }
                                signature.initVerify(eCPublicKey);
                                signature.update(bArr2);
                                bArr4 = this.l844Z;
                                if (bArr4.length > 0) {
                                }
                                if (signature.verify(bArr3)) {
                                }
                                Analytics_BvM6dqV.QVd7WzeM("Invalid signature");
                                return;
                            }
                        }
                    }
                }
            }
        }
        Analytics_BvM6dqV.QVd7WzeM("Invalid signature");
    }

    @Override // defpackage.j91
    public final void whjgU(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.ul9uLJUM;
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
