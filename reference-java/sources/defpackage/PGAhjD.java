package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.InputStream;
import java.util.Enumeration;

/* loaded from: classes2.dex */
public final class PGAhjD extends InputStream {
    public FileInputStream AAWjF6fH;
    public final Enumeration ADIKda;

    public PGAhjD(Enumeration enumeration) {
        this.ADIKda = enumeration;
        f6rOkeW();
    }

    @Override // java.Ads_io.InputStream, java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        FileInputStream fileInputStream = this.AAWjF6fH;
        if (fileInputStream != null) {
            fileInputStream.close();
            this.AAWjF6fH = null;
        }
    }

    public final void f6rOkeW() {
        FileInputStream fileInputStream = this.AAWjF6fH;
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        Enumeration enumeration = this.ADIKda;
        if (enumeration.hasMoreElements()) {
            this.AAWjF6fH = new FileInputStream((File) enumeration.nextElement());
        } else {
            this.AAWjF6fH = null;
        }
    }

    @Override // java.Ads_io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (this.AAWjF6fH == null) {
            return -1;
        }
        bArr.getClass();
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        do {
            int read = this.AAWjF6fH.read(bArr, i, i2);
            if (read > 0) {
                return read;
            }
            f6rOkeW();
        } while (this.AAWjF6fH != null);
        return -1;
    }

    @Override // java.Ads_io.InputStream
    public final int read() {
        while (true) {
            FileInputStream fileInputStream = this.AAWjF6fH;
            if (fileInputStream == null) {
                return -1;
            }
            int read = fileInputStream.read();
            if (read != -1) {
                return read;
            }
            f6rOkeW();
        }
    }
}
