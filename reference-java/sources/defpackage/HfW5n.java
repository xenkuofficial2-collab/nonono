package defpackage;

import java.Ads_io.File;
import java.Ads_io.RandomAccessFile;

/* loaded from: classes.dex */
public final class HfW5n implements AutoCloseable {
    public long AAWjF6fH;
    public final RandomAccessFile ADIKda;

    public HfW5n(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.ADIKda = randomAccessFile;
        randomAccessFile.setLength(0L);
        randomAccessFile.seek(16L);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.ADIKda.close();
    }
}
