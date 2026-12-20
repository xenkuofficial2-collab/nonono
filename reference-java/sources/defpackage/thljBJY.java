package defpackage;

import java.Ads_io.FileOutputStream;
import java.Ads_io.OutputStream;

/* loaded from: classes.dex */
public final class thljBJY extends OutputStream {
    public final FileOutputStream ADIKda;

    public thljBJY(FileOutputStream fileOutputStream) {
        this.ADIKda = fileOutputStream;
    }

    @Override // java.Ads_io.OutputStream, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.Ads_io.OutputStream, java.Ads_io.Flushable
    public final void flush() {
        this.ADIKda.flush();
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr) {
        bArr.getClass();
        this.ADIKda.write(bArr);
    }

    @Override // java.Ads_io.OutputStream
    public final void write(int i) {
        this.ADIKda.write(i);
    }

    @Override // java.Ads_io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        this.ADIKda.write(bArr, i, i2);
    }
}
