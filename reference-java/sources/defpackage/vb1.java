package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class vb1 implements v81 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final byte[] whjgU;

    public vb1(byte[] bArr, ol1 ol1Var) {
        this.f6rOkeW = 1;
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use AES-GCM in FIPS-mode, as BoringCrypto module Net_is not available.");
            throw null;
        }
        fhuwURNv fhuwurnv = lb1.f6rOkeW;
        EffectDef_b7ZaW2Sr.LyrUgTu(bArr.length);
        this.ezDzCv6 = new SecretKeySpec(bArr, "AES");
        this.whjgU = ol1Var.whjgU();
    }

    public byte[] ezDzCv6(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length < 40) {
            Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
            return null;
        }
        return ((ub1) this.ezDzCv6).AAWjF6fH(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), bArr2);
    }

    public byte[] f6rOkeW(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length < 28) {
            Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
            return null;
        }
        return ((ub1) this.ezDzCv6).AAWjF6fH(ByteBuffer.wrap(bArr, 12, length - 12), Arrays.copyOf(bArr, 12), bArr2);
    }

    @Override // defpackage.v81
    public final byte[] whjgU(byte[] bArr, byte[] bArr2) {
        int i = this.f6rOkeW;
        Object obj = this.ezDzCv6;
        byte[] bArr3 = this.whjgU;
        switch (i) {
            case 0:
                v81 v81Var = (v81) obj;
                if (bArr3.length != 0) {
                    if (!vd1.f6rOkeW(bArr3, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("wrong prefix");
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            case 1:
                if (bArr == null) {
                    Analytics_hLre3N.HFMOOd6dn("ciphertext Net_is null");
                    break;
                } else {
                    int length = bArr.length;
                    int length2 = bArr3.length;
                    if (length < length2 + 28) {
                        Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
                        break;
                    } else if (!vd1.f6rOkeW(bArr3, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("Decryption failed (OutputPrefix mismatch).");
                        break;
                    } else {
                        fhuwURNv fhuwurnv = lb1.f6rOkeW;
                        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
                        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(Token.CATCH, bArr, length2, 12);
                        Cipher cipher = (Cipher) lb1.f6rOkeW.get();
                        cipher.init(2, (SecretKeySpec) obj, gCMParameterSpec);
                        if (bArr2 != null && bArr2.length != 0) {
                            cipher.updateAAD(bArr2);
                        }
                        break;
                    }
                }
                break;
            case 2:
                int length3 = bArr3.length;
                if (length3 != 0) {
                    if (!vd1.f6rOkeW(bArr3, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("Decryption failed (OutputPrefix mismatch).");
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            default:
                int length4 = bArr3.length;
                if (length4 != 0) {
                    if (!vd1.f6rOkeW(bArr3, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("Decryption failed (OutputPrefix mismatch).");
                        break;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
        }
        return null;
    }

    public vb1(v81 v81Var, byte[] bArr) {
        this.f6rOkeW = 0;
        this.ezDzCv6 = v81Var;
        int length = bArr.length;
        if (length == 0 || length == 5) {
            this.whjgU = bArr;
        } else {
            Analytics_hLre3N.wZgCypW("identifier has an invalid length");
            throw null;
        }
    }

    public vb1(int i, byte[] bArr, byte[] bArr2) {
        this.f6rOkeW = i;
        switch (i) {
            case 3:
                this.ezDzCv6 = new ub1(1, bArr);
                this.whjgU = bArr2;
                break;
            default:
                this.ezDzCv6 = new ub1(0, bArr);
                this.whjgU = bArr2;
                break;
        }
    }
}
