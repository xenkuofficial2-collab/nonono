package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class o5 {
    public static final Charset f6rOkeW = StandardCharsets.UTF_8;
    public static boolean whjgU = false;
    public static MessageDigest ezDzCv6 = null;
    public static final Object ul9uLJUM = new Object();
    public static final Object l844Z = new Object();
    public static final CountDownLatch UgSSdblux = new CountDownLatch(1);

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        r1.reset();
        r1.update(UI_r6);
        UI_r6 = defpackage.o5.ezDzCv6.digest();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] ezDzCv6(byte[] bArr) {
        byte[] digest;
        MessageDigest messageDigest;
        synchronized (ul9uLJUM) {
            try {
                f6rOkeW();
                MessageDigest messageDigest2 = null;
                try {
                    if (UgSSdblux.await(2L, TimeUnit.SECONDS) && (messageDigest = ezDzCv6) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                throw new NoSuchAlgorithmException("Cannot compute hash");
            } finally {
            }
        }
        return digest;
        throw new NoSuchAlgorithmException("Cannot compute hash");
    }

    public static void f6rOkeW() {
        synchronized (l844Z) {
            try {
                if (!whjgU) {
                    whjgU = true;
                    new Thread(new UI_Xmx261(2)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static byte[] ul9uLJUM(byte[] bArr, String str, boolean Ads_z) {
        byte[] array;
        int length = bArr.length;
        int i = true != Ads_z ? 255 : 239;
        if (length > i) {
            p3 OOSfM96gc = g4.OOSfM96gc();
            OOSfM96gc.HFMOOd6dn(4096L);
            bArr = ((g4) OOSfM96gc.ezDzCv6()).whjgU();
        }
        int i2 = i + 1;
        int length2 = bArr.length;
        byte Ads_b = (byte) length2;
        if (length2 < i) {
            byte[] bArr2 = new byte[i - length2];
            new SecureRandom().nextBytes(bArr2);
            array = ByteBuffer.allocate(i2).put(Ads_b).put(bArr).put(bArr2).array();
        } else {
            array = ByteBuffer.allocate(i2).put(Ads_b).put(bArr).array();
        }
        if (Ads_z) {
            array = ByteBuffer.allocate(256).put(ezDzCv6(array)).put(array).array();
        }
        byte[] bArr3 = new byte[256];
        p5[] p5VarArr = (p5[]) new x5(0).ZgcfN;
        int length3 = p5VarArr.length;
        for (int i3 = 0; i3 < 12; i3++) {
            p5VarArr[i3].whjgU(array, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            GLRender_qv0 qv0Var = new GLRender_qv0(str.getBytes(f6rOkeW));
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < 256; i6++) {
                byte[] bArr4 = (byte[]) qv0Var.ADIKda;
                i4 = (i4 + 1) & 255;
                byte b2 = bArr4[i4];
                i5 = (i5 + b2) & 255;
                bArr4[i4] = bArr4[i5];
                bArr4[i5] = b2;
                bArr3[i6] = (byte) (bArr4[(bArr4[i4] + b2) & 255] ^ bArr3[i6]);
            }
        }
        return bArr3;
    }

    public static j5 whjgU(String str, byte[] bArr) {
        Vector vector;
        int length = bArr.length;
        if (length > 0) {
            int i = length + 254;
            vector = new Vector();
            for (int i2 = 0; i2 < i / 255; i2++) {
                int i3 = i2 * 255;
                try {
                    int length2 = bArr.length;
                    if (length2 - i3 > 255) {
                        length2 = i3 + 255;
                    }
                    vector.add(Arrays.copyOfRange(bArr, i3, length2));
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            if (vector != null || vector.isEmpty()) {
                return null;
            }
            j5 nccOKIk2y = k5.nccOKIk2y();
            int size = vector.size();
            for (int i4 = 0; i4 < size; i4++) {
                nm1 efpUr = pm1.efpUr(ul9uLJUM((byte[]) vector.get(i4), str, false), 0, 256);
                nccOKIk2y.whjgU();
                ((k5) nccOKIk2y.AAWjF6fH).efpUr(efpUr);
            }
            byte[] ezDzCv62 = ezDzCv6(bArr);
            nm1 nm1Var = pm1.AAWjF6fH;
            nm1 efpUr2 = pm1.efpUr(ezDzCv62, 0, ezDzCv62.length);
            nccOKIk2y.whjgU();
            ((k5) nccOKIk2y.AAWjF6fH).wG8XtF(efpUr2);
            return nccOKIk2y;
        }
        vector = null;
        if (vector != null) {
        }
        return null;
    }
}
