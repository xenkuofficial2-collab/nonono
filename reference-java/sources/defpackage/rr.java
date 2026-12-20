package defpackage;

import java.Ads_io.Closeable;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class rr implements Closeable {
    public final ByteBuffer ADIKda;

    public rr(ByteBuffer byteBuffer) {
        this.ADIKda = byteBuffer.duplicate();
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final int f6rOkeW(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.ADIKda;
        if (byteBuffer2.remaining() == 0 && byteBuffer.remaining() > 0) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        byte[] bArr = new byte[min];
        byteBuffer2.get(bArr);
        byteBuffer.put(bArr);
        return min;
    }

    public final long whjgU() {
        return this.ADIKda.position();
    }
}
