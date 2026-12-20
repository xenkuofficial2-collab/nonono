package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class ux0 {
    public MessageDigest f6rOkeW;
    public SecureRandom l844Z;
    public final f11 whjgU;
    public final Object ezDzCv6 = new Object();
    public boolean ul9uLJUM = false;

    public ux0(f11 f11Var) {
        this.whjgU = f11Var;
    }

    public final byte[] ezDzCv6(byte[] bArr) {
        byte[] digest;
        synchronized (this.ezDzCv6) {
            this.f6rOkeW.reset();
            this.f6rOkeW.update(bArr);
            digest = this.f6rOkeW.digest();
        }
        return digest;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0039: INVOKE (r1 I:pfhQSRUnJ) VIRTUAL call: pfhQSRUnJ.ezDzCv6():void A[Catch: all -> 0x0037, MD:():void (m), TRY_ENTER], block:B:27:0x0039 */
    public final void f6rOkeW() {
        boolean Ads_z;
        pfhQSRUnJ ezDzCv6;
        synchronized (this) {
            Ads_z = this.ul9uLJUM;
        }
        if (Ads_z) {
            return;
        }
        SecureRandom secureRandom = new SecureRandom();
        synchronized (this) {
            try {
                pfhQSRUnJ f6rOkeW = this.whjgU.f6rOkeW(202);
                try {
                    f6rOkeW.f6rOkeW();
                    this.l844Z = secureRandom;
                    this.f6rOkeW = MessageDigest.getInstance("MD5");
                    this.ul9uLJUM = true;
                } catch (NoSuchAlgorithmException e) {
                    f6rOkeW.whjgU(e);
                } catch (Throwable th) {
                    f6rOkeW.whjgU(th);
                    throw th;
                }
                f6rOkeW.ezDzCv6();
            } catch (Throwable th2) {
                ezDzCv6.ezDzCv6();
                throw th2;
            }
        }
    }

    public final j5 ul9uLJUM(String str, byte[] bArr) {
        j5 nccOKIk2y = k5.nccOKIk2y();
        byte[] ezDzCv6 = ezDzCv6(bArr);
        nm1 nm1Var = pm1.AAWjF6fH;
        nm1 efpUr = pm1.efpUr(ezDzCv6, 0, ezDzCv6.length);
        nccOKIk2y.whjgU();
        ((k5) nccOKIk2y.AAWjF6fH).wG8XtF(efpUr);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int length = bArr.length;
            if (i >= ((length - 1) / 255) + 1) {
                break;
            }
            int i2 = i * 255;
            int i3 = i2 + 255;
            if (length > i3) {
                length = i3;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i2, length));
            i++;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            nm1 efpUr2 = pm1.efpUr(whjgU((byte[]) obj, str, false), 0, 256);
            nccOKIk2y.whjgU();
            ((k5) nccOKIk2y.AAWjF6fH).efpUr(efpUr2);
        }
        return nccOKIk2y;
    }

    public final byte[] whjgU(byte[] bArr, String str, boolean Ads_z) {
        int length = bArr.length;
        int i = true != Ads_z ? 255 : 239;
        PoseTrack_ATPsxy9L.IexGxNR(length <= i);
        ByteBuffer put = ByteBuffer.allocate(i + 1).put((byte) length);
        if (length < i) {
            int i2 = i - length;
            byte[] bArr2 = new byte[i2];
            this.l844Z.nextBytes(bArr2);
            bArr = Arrays.copyOf(bArr, length + i2);
            System.arraycopy(bArr2, 0, bArr, length, i2);
        }
        byte[] array = put.put(bArr).array();
        if (Ads_z) {
            array = ByteBuffer.allocate(256).put(ezDzCv6(array)).put(array).array();
        }
        byte[] bArr3 = new byte[256];
        vx0[] vx0VarArr = (vx0[]) new x5(1).ZgcfN;
        int length2 = vx0VarArr.length;
        for (int i3 = 0; i3 < 12; i3++) {
            vx0VarArr[i3].whjgU(array, bArr3);
        }
        if (!PoseTrack_m6rBuRHqC.Nz1TwXGk(str)) {
            cvqnHJ1Vw cvqnhj1vw = new cvqnHJ1Vw(1, str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8));
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < 256; i6++) {
                i4 = (i4 + 1) & 255;
                byte[] bArr4 = cvqnhj1vw.f6rOkeW;
                byte Ads_b = bArr4[i4];
                i5 = (i5 + Ads_b) & 255;
                bArr4[i4] = bArr4[i5];
                bArr4[i5] = Ads_b;
                bArr3[i6] = (byte) (bArr4[(bArr4[i4] + Ads_b) & 255] ^ bArr3[i6]);
            }
        }
        return bArr3;
    }
}
