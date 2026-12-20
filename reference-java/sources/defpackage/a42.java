package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/* loaded from: classes2.dex */
public final class a42 {
    public int ezDzCv6;
    public ByteBuffer f6rOkeW;
    public int whjgU;
    public static final byte[] ul9uLJUM = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, Byte.MIN_VALUE, -69, 0, 0, 0, 0, 0};
    public static final byte[] l844Z = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    public static final void whjgU(ByteBuffer byteBuffer, long j, int i, int i2, boolean Ads_z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(true != Ads_z ? (byte) 0 : (byte) 2);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(UI_s6jImW7A.v1apS(i2));
    }

    public void f6rOkeW(xs1 xs1Var, List list) {
        int i;
        ByteBuffer byteBuffer;
        int i2;
        ByteBuffer byteBuffer2 = xs1Var.ul9uLJUM;
        byteBuffer2.getClass();
        if (byteBuffer2.limit() - xs1Var.ul9uLJUM.position() == 0) {
            return;
        }
        byte[] bArr = null;
        if (this.whjgU == 2 && (list.size() == 1 || list.size() == 3)) {
            bArr = (byte[]) list.get(0);
        }
        ByteBuffer byteBuffer3 = xs1Var.ul9uLJUM;
        int position = byteBuffer3.position();
        int limit = byteBuffer3.limit();
        int i3 = limit - position;
        int i4 = (i3 + 255) / 255;
        int i5 = i4 + 27 + i3;
        if (this.whjgU == 2) {
            i = bArr != null ? bArr.length + 28 : 47;
            i5 += i + 44;
        } else {
            i = 0;
        }
        if (this.f6rOkeW.capacity() < i5) {
            this.f6rOkeW = ByteBuffer.allocate(i5).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            this.f6rOkeW.clear();
        }
        ByteBuffer byteBuffer4 = this.f6rOkeW;
        if (this.whjgU == 2) {
            if (bArr != null) {
                byteBuffer = byteBuffer4;
                i2 = 22;
                whjgU(byteBuffer, 0L, 0, 1, true);
                int length = bArr.length;
                byteBuffer.put(UI_s6jImW7A.v1apS(length));
                byteBuffer.put(bArr);
                int i6 = length + 28;
                byteBuffer.putInt(22, to0.pCMOplmOO(byteBuffer.arrayOffset(), i6, 0, byteBuffer.array()));
                byteBuffer.position(i6);
            } else {
                byteBuffer = byteBuffer4;
                i2 = 22;
                byteBuffer.put(ul9uLJUM);
            }
            byteBuffer.put(l844Z);
        } else {
            byteBuffer = byteBuffer4;
            i2 = 22;
        }
        int IexGxNR = this.ezDzCv6 + ((int) ((Graphics_lc1.IexGxNR(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
        this.ezDzCv6 = IexGxNR;
        int i7 = i2;
        ByteBuffer byteBuffer5 = byteBuffer;
        whjgU(byteBuffer5, IexGxNR, this.whjgU, i4, false);
        for (int Ads_i8 = 0; Ads_i8 < i4; Ads_i8++) {
            if (i3 >= 255) {
                byteBuffer5.put((byte) -1);
                i3 -= 255;
            } else {
                byteBuffer5.put((byte) i3);
                i3 = 0;
            }
        }
        while (position < limit) {
            byteBuffer5.put(byteBuffer3.get(position));
            position++;
        }
        byteBuffer3.position(byteBuffer3.limit());
        byteBuffer5.flip();
        if (this.whjgU == 2) {
            byteBuffer5.putInt(i + 66, to0.pCMOplmOO(byteBuffer5.arrayOffset() + i + 44, byteBuffer5.limit() - byteBuffer5.position(), 0, byteBuffer5.array()));
        } else {
            byteBuffer5.putInt(i7, to0.pCMOplmOO(byteBuffer5.arrayOffset(), byteBuffer5.limit() - byteBuffer5.position(), 0, byteBuffer5.array()));
        }
        this.whjgU++;
        this.f6rOkeW = byteBuffer5;
        xs1Var.f6rOkeW();
        xs1Var.ul9uLJUM(this.f6rOkeW.remaining());
        xs1Var.ul9uLJUM.put(this.f6rOkeW);
        xs1Var.UgSSdblux();
    }
}
