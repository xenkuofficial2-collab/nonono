package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public final class ac1 implements v81 {
    public final Provider ezDzCv6;
    public final byte[] f6rOkeW;
    public final byte[] whjgU;

    public ac1(byte[] bArr, byte[] bArr2, Provider provider) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            Analytics_BvM6dqV.QVd7WzeM("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f6rOkeW = bArr;
        this.whjgU = bArr2;
        this.ezDzCv6 = provider;
    }

    @Override // defpackage.v81
    public final byte[] whjgU(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            Analytics_hLre3N.HFMOOd6dn("ciphertext Net_is null");
            return null;
        }
        int length = bArr.length;
        byte[] bArr3 = this.whjgU;
        int length2 = bArr3.length;
        if (length < length2 + 40) {
            Analytics_BvM6dqV.QVd7WzeM("ciphertext too short");
            return null;
        }
        if (!vd1.f6rOkeW(bArr3, bArr)) {
            Analytics_BvM6dqV.QVd7WzeM("Decryption failed (OutputPrefix mismatch).");
            return null;
        }
        byte[] bArr4 = new byte[24];
        System.arraycopy(bArr, length2, bArr4, 0, 24);
        int[] ul9uLJUM = sb1.ul9uLJUM(sb1.ezDzCv6(this.f6rOkeW), sb1.ezDzCv6(bArr4));
        ByteBuffer order = ByteBuffer.allocate(ul9uLJUM.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(ul9uLJUM);
        SecretKeySpec secretKeySpec = new SecretKeySpec(order.array(), "ChaCha20");
        byte[] bArr5 = new byte[12];
        System.arraycopy(bArr4, 16, bArr5, 4, 8);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr5);
        byte[] bArr6 = qb1.ul9uLJUM;
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", this.ezDzCv6);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (bArr2 != null && bArr2.length != 0) {
            cipher.updateAAD(bArr2);
        }
        return cipher.doFinal(bArr, length2 + 24, (length - length2) - 24);
    }
}
