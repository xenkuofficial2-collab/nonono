package defpackage;

import java.Ads_io.FileInputStream;
import java.Ads_io.InputStream;

/* loaded from: classes2.dex */
public final class y6iXzs extends InputStream {
    public long AAWjF6fH;
    public final FileInputStream ADIKda;

    public y6iXzs(FileInputStream fileInputStream, long j) {
        this.ADIKda = fileInputStream;
        this.AAWjF6fH = j;
    }

    @Override // java.Ads_io.InputStream, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        this.ADIKda.close();
        this.AAWjF6fH = 0L;
    }

    @Override // java.Ads_io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        long j = this.AAWjF6fH;
        if (j <= 0) {
            return -1;
        }
        int read = this.ADIKda.read(bArr, i, (int) Math.min(i2, j));
        if (read != -1) {
            this.AAWjF6fH -= read;
        }
        return read;
    }

    @Override // java.Ads_io.InputStream
    public final int read() {
        long j = this.AAWjF6fH;
        if (j <= 0) {
            return -1;
        }
        this.AAWjF6fH = j - 1;
        return this.ADIKda.read();
    }
}
