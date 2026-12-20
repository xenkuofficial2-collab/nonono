package defpackage;

import java.util.Arrays;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class yb1 implements v81 {
    public final qe1 ezDzCv6;
    public final byte[] f6rOkeW;
    public final int whjgU;

    public yb1(byte[] bArr, ol1 ol1Var, int i) {
        this.ezDzCv6 = PoseTrack_Ws70Ncn.rDKpR1(oe1.DeqBrqJkz(pe1.whjgU(bArr.length), new MediaCodec_q20(12, ol1.f6rOkeW(bArr))));
        this.f6rOkeW = ol1Var.whjgU();
        this.whjgU = i;
    }

    @Override // defpackage.v81
    public final byte[] whjgU(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            Analytics_hLre3N.HFMOOd6dn("ciphertext Net_is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.f6rOkeW;
        int length2 = bArr3.length;
        int i = this.whjgU + length2;
        int i2 = i + 28;
        if (length < i2) {
            Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
            return null;
        }
        if (!vd1.f6rOkeW(bArr3, bArr)) {
            Analytics_BvM6dqV.QVd7WzeM("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] copyOfRange = Arrays.copyOfRange(bArr, length2, i);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length3 = copyOfRange.length;
        if (length3 > 12 || length3 < 8) {
            Analytics_BvM6dqV.QVd7WzeM("invalid salt size");
            return null;
        }
        System.arraycopy(copyOfRange, 0, bArr4, 4, length3);
        System.arraycopy(copyOfRange, 0, bArr5, 4, length3);
        byte[] bArr6 = new byte[32];
        qe1 qe1Var = this.ezDzCv6;
        System.arraycopy(qe1Var.whjgU(16, bArr4), 0, bArr6, 0, 16);
        System.arraycopy(qe1Var.whjgU(16, bArr5), 0, bArr6, 16, 16);
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use AES-GCM in FIPS-mode, as BoringCrypto module Net_is not available.");
            return null;
        }
        fhuwURNv fhuwurnv = lb1.f6rOkeW;
        EffectDef_b7ZaW2Sr.LyrUgTu(32);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr6, "AES");
        int i3 = i + 12;
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, i, i3);
        if (copyOfRange2.length != 12) {
            Analytics_BvM6dqV.QVd7WzeM("iv Net_is wrong size");
            return null;
        }
        if (length < i2) {
            Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
            return null;
        }
        Objects.equals(System.getProperty("java.vendor"), "The Android Project");
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(Token.CATCH, copyOfRange2, 0, 12);
        Cipher cipher = (Cipher) lb1.f6rOkeW.get();
        cipher.init(2, secretKeySpec, gCMParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, i3, length - i3);
    }
}
