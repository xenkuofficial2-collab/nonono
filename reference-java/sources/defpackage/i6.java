package defpackage;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public final class i6 {
    public static final Charset f6rOkeW = StandardCharsets.UTF_8;
    public static Cipher whjgU = null;
    public static final Object ezDzCv6 = new Object();
    public static final Object ul9uLJUM = new Object();

    public static final Cipher ezDzCv6() {
        Cipher cipher;
        synchronized (ul9uLJUM) {
            try {
                if (whjgU == null) {
                    whjgU = Cipher.getInstance("AES/CBC/PKCS5Padding");
                }
                cipher = whjgU;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    public static String f6rOkeW(byte[] bArr, byte[] bArr2) {
        byte[] doFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (ezDzCv6) {
                ezDzCv6().init(1, secretKeySpec, (SecureRandom) null);
                doFinal = ezDzCv6().doFinal(bArr2);
                iv = ezDzCv6().getIV();
            }
            int length2 = doFinal.length + iv.length;
            ByteBuffer allocate = ByteBuffer.allocate(length2);
            allocate.put(iv).put(doFinal);
            allocate.flip();
            byte[] bArr3 = new byte[length2];
            allocate.get(bArr3);
            return Base64.encodeToString(bArr3, 2);
        } catch (InvalidKeyException e) {
            throw new h6(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new h6(e2);
        } catch (BadPaddingException e3) {
            throw new h6(e3);
        } catch (IllegalBlockSizeException e4) {
            throw new h6(e4);
        } catch (NoSuchPaddingException e5) {
            throw new h6(e5);
        }
    }

    public static byte[] whjgU(String str, byte[] bArr) {
        byte[] doFinal;
        int length = bArr.length;
        try {
            byte[] decode = Base64.decode(str, 2);
            if (decode.length == 0 && str.length() > 0) {
                throw new IllegalArgumentException("Unable to decode ".concat(str));
            }
            int length2 = decode.length;
            if (length2 <= 16) {
                throw new h6();
            }
            ByteBuffer allocate = ByteBuffer.allocate(length2);
            allocate.put(decode);
            allocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            allocate.get(bArr2);
            allocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (ezDzCv6) {
                ezDzCv6().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                doFinal = ezDzCv6().doFinal(bArr3);
            }
            return doFinal;
        } catch (IllegalArgumentException e) {
            throw new h6(e);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new h6(e2);
        } catch (InvalidKeyException e3) {
            throw new h6(e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new h6(e4);
        } catch (BadPaddingException e5) {
            throw new h6(e5);
        } catch (IllegalBlockSizeException PoseTrack_e6) {
            throw new h6(PoseTrack_e6);
        } catch (NoSuchPaddingException e7) {
            throw new h6(e7);
        }
    }
}
