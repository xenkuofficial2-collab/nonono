package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public final class k9 extends DRR6J {
    public MessageDigest ul9uLJUM;

    public final byte[] VqSO4Lt(String str) {
        byte[] bArr;
        byte[] bArr2;
        String[] split = str.split(" ");
        int length = split.length;
        int i = 4;
        if (length == 1) {
            int jFnKp = EffectDef_BglaSBzKQ.jFnKp(split[0]);
            ByteBuffer allocate = ByteBuffer.allocate(4);
            allocate.order(ByteOrder.LITTLE_ENDIAN);
            allocate.putInt(jFnKp);
            bArr2 = allocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i2 = 0; i2 < split.length; i2++) {
                    int jFnKp2 = EffectDef_BglaSBzKQ.jFnKp(split[i2]);
                    int i3 = (jFnKp2 >> 16) ^ ((char) jFnKp2);
                    byte Ads_b = (byte) i3;
                    byte b2 = (byte) (i3 >> 8);
                    int i4 = i2 + i2;
                    bArr[i4] = new byte[]{Ads_b, b2}[0];
                    bArr[i4 + 1] = b2;
                }
            } else {
                bArr = new byte[length];
                for (int i5 = 0; i5 < split.length; i5++) {
                    int jFnKp3 = EffectDef_BglaSBzKQ.jFnKp(split[i5]);
                    bArr[i5] = (byte) ((jFnKp3 >> 24) ^ (((jFnKp3 & 255) ^ ((jFnKp3 >> 8) & 255)) ^ ((jFnKp3 >> 16) & 255)));
                }
            }
            bArr2 = bArr;
        }
        this.ul9uLJUM = ADIKda();
        synchronized (this.ezDzCv6) {
            try {
                MessageDigest messageDigest = this.ul9uLJUM;
                if (messageDigest == null) {
                    return new byte[0];
                }
                messageDigest.reset();
                this.ul9uLJUM.update(bArr2);
                byte[] digest = this.ul9uLJUM.digest();
                int length2 = digest.length;
                if (length2 <= 4) {
                    i = length2;
                }
                byte[] bArr3 = new byte[i];
                System.arraycopy(digest, 0, bArr3, 0, i);
                return bArr3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
